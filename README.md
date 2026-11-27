# AuraClient 1.0 — 139-module source prototype

**Target:** Minecraft Java 1.21.11 · Fabric · Java 21  
**Menu key:** Left Alt (press again or Esc to close)

## Catalog
The project includes 139 module entries arranged into the nine groups transcribed from the supplied Anubis reference:
- Render: 17
- Misc: 17
- Donut: 13
- Macro: 8
- Movement: 20
- Combat: 25
- Anubis Client: 7
- Base Finding: 11
- Visuals: 21

## Build
1. Install JDK 21 and Gradle.
2. Run `gradle build` in this folder.
3. The JAR should be created under `build/libs/`.
4. Install it in a Fabric 1.21.11 profile with a matching Fabric API.

## Important
This is a **139-entry source prototype**, not 139 fully implemented features. The working parts are the custom AuraClient menu, Alt shortcut, category navigation, text search, scrolling, toggle state and enabled-module HUD. The catalog entries are labels only until their individual behavior is implemented and tested. In particular, base-finding entries do not reveal unloaded chunks, hidden server data or protected locations; PvP entries do not automate attacks or bypass server protections.
