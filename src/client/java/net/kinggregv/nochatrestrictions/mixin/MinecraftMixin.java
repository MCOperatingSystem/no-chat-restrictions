package net.kinggregv.nochatrestrictions.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.kinggregv.nochatrestrictions.NoChatRestrictions;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Minecraft asks the account's flags (from Mojang) whether it may show Multiplayer, Realms and
 * chat. Those answers are replaced with "yes". The launcher's own --disableMultiplayer and
 * --disableChat and the player's Chat Settings still count.
 */
@Mixin(Minecraft.class)
abstract class MinecraftMixin {
	@Shadow
	@Final
	private boolean allowsMultiplayer;

	@Inject(method = "allowsMultiplayer", at = @At("HEAD"), cancellable = true)
	private void ncrs$multiplayer(CallbackInfoReturnable<Boolean> cir) {
		if (NoChatRestrictions.multiplayer()) cir.setReturnValue(allowsMultiplayer);
	}

	@Inject(method = "allowsRealms", at = @At("HEAD"), cancellable = true)
	private void ncrs$realms(CallbackInfoReturnable<Boolean> cir) {
		if (NoChatRestrictions.multiplayer()) cir.setReturnValue(true);
	}

	// the CHAT_ALLOWED account flag, the only flag read there
	//? if >=26.1 {
	@ModifyExpressionValue(method = "computeChatAbilities", at = @At(value = "INVOKE",
		target = "Lcom/mojang/authlib/minecraft/UserApiService$UserProperties;flag(Lcom/mojang/authlib/minecraft/UserApiService$UserFlag;)Z"))
	//?} else {
	/*@ModifyExpressionValue(method = "getChatStatus", at = @At(value = "INVOKE",
		target = "Lcom/mojang/authlib/minecraft/UserApiService$UserProperties;flag(Lcom/mojang/authlib/minecraft/UserApiService$UserFlag;)Z"))
	*///?}
	private boolean ncrs$chat(boolean allowed) {
		return allowed || NoChatRestrictions.chat();
	}

	//? if >=26.2 {
	// the CHAT_FRIENDS_ONLY account flag: only friends' chat would be shown
	@Inject(method = "allowChatOnlyWithFriend", at = @At("HEAD"), cancellable = true)
	private void ncrs$friendsOnly(CallbackInfoReturnable<Boolean> cir) {
		if (NoChatRestrictions.chat()) cir.setReturnValue(false);
	}
	//?}
}
