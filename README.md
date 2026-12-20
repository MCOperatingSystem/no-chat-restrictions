# No Chat Restrictions (MC OS)

A client-side Fabric mod. Mojang can switch off the Multiplayer button, Realms and chat for an
account through its account settings ("Chat disabled due to account settings"). This mod makes
Minecraft ignore those account flags, so they work again.

What still counts: the launcher's own `--disableMultiplayer` / `--disableChat`, and chat you hide
yourself in Chat Settings.

Minecraft 1.21.11, 26.1, 26.1.1, 26.1.2, 26.2, 26.3 and 26.4. Requires Fabric API.

Both unlocks can be turned off in Mod Menu (saved in `config/no-chat-restrictions.properties`).

## Building

`./gradlew build` builds a jar for every Minecraft version into `versions/<mc>/build/libs`
(JDK 25). `./smoketest.sh 26.3 1.21.11` starts the game headless and runs an in-game check.
Every merge to `main` publishes a release with all jars and `builds.json`.

## License

GPL-3.0-or-later
