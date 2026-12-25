# Blocks Visuals

Client-side Fabric mod project for Minecraft 1.21.11 (Java 21).

## Controls
- Press **Right Shift** to open the visual settings menu.
- The first menu option toggles the texture setting.
- The second option cycles texture strength from 0% to 100% in 10% steps.

## Build
Run `gradle clean build` with Java 21 and Gradle 9.2.1 or newer compatible with Fabric Loom.
The GitHub Actions workflow builds the mod automatically and uploads the JAR as an artifact.

## Note
This is a clean starter rebuild of the project. The texture controls currently provide the menu/settings UI; actual world-texture replacement is a later implementation step.
