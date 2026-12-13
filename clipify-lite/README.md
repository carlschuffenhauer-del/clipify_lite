# Clipify Lite

Fabric client mod prototype for Minecraft 1.21.11.

## Keybinds
- F8: toggle replay mode (prototype state indicator)
- F9: save the last 15 seconds (not implemented yet)

## Build
Requires Java 21:
```bash
gradle build
```

The GitHub Actions workflow builds the project and uploads the JAR as an artifact.

## Important status
This is an initial buildable scaffold, **not a functioning replay recorder yet**. F8 toggles an on-screen status message. F9 deliberately reports that the replay buffer is not implemented. Minecraft-only frame capture, the 15-second ring buffer, and MP4 encoding still need implementation and compatibility testing with NoRisk Client on macOS.
