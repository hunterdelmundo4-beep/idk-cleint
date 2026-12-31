# NOXA CLIENT — Minecraft 26.3

A client-side Fabric visual mod with a monochrome interface.

## Included in this starter build
- Right Shift opens the NOXA control screen.
- Animated slide-in control panel.
- FPS and coordinates HUD.
- Minimal custom crosshair.
- Target name panel when an entity is under the crosshair.
- Short on-screen notifications.
- Four accent themes: Monochrome, Ice, Rose, Mint.
- GitHub Actions build workflow.

## Build
This project targets Minecraft 26.3, Java 25, Fabric Loader 0.20.1,
Fabric API 0.170.0+26.3, Loom 1.18.2, and Gradle 9.6.0.

Run `gradle build` with Java 25 installed. The mod jar will be in `build/libs/`.

## Important notes
This is a client-side mod, not a standalone launcher or a full replacement game client.
The custom NOXA control center is opened in-game with Right Shift. It does not replace
the vanilla title screen in this starter build. HUD positions are currently fixed, and
the menu's HUD controls are basic toggles rather than a full drag-and-drop editor.

The source has been assembled for the 26.3 API generation but has not been compiled
inside this file-generation environment. Use the GitHub Actions result as the build
verification; if it fails, share the first `What went wrong` section and the first
Java compiler error so the project can be corrected.
