# Project Ellen

A Java 2D escape-room game using TUKE GameLib. The current entry point loads the Escape Room scene, where Ripley explores a tile map, collects items, manages energy, and encounters aliens.

## Features

- Keyboard movement with arrow keys or WASD.
- Collectible items and a backpack inventory.
- Nearby item interactions and weapons; Space fires when armed.
- Alien actors with movement behavior.
- Escape-room map and sprite assets.

## Technology

- Java 11
- Gradle Wrapper 6.6.1
- TUKE GameLib 2.6.0 with the LWJGL desktop backend
- Tiled TMX map assets

## Screenshot

![Project Ellen running in its escape-room scene](docs/screenshots/escape-room.jpg)

## Run

Requirements: JDK 11 and an internet connection for the first dependency resolution.

On Windows:

```powershell
./gradlew.bat run
```

On macOS or Linux:

```sh
./gradlew run
```

Press Escape to close the game window.

## Project context

Academic object-oriented programming project. The game uses TUKE GameLib; its framework and provided assets remain attributed to their respective owners. No open-source license is included in this repository.
