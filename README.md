# Trip — OOP Puzzle Game (Java, Gradle, JavaFX)

**Trip** is a 2D puzzle game inspired by *Road Trip FRVR*, where players must connect road tiles creatively to allow a car to travel from the start point to the finish.  
The project demonstrates object-oriented design, MVC architecture, and graphical interface development with **JavaFX**.

## Game Overview
The game is structured around square boards of increasing size and difficulty.  
Each level is defined in a configuration file specifying board size, difficulty, and layout. Tiles include:

- **Static tiles**: mountains, rivers, start, and finish cells (cannot be moved).
- **Movable tiles**: roads and grass (can be swapped with others).
- **Rotatable tiles**: special road fragments that rotate 90° clockwise when selected.

Gameplay rules:
- Each board must contain one **start** (bottom row) and one **finish** (top row).
- The level is completed when a continuous, valid road connects start to finish.
- Illegal configurations (e.g., no start, no finish, or no roads) trigger custom exceptions.

Players can interact through:
- **Console mode**: play via text-based input (row + column coordinates).
- **GUI mode**: play with a graphical interface using JavaFX.

## Features
- **Levels**
  - Configurable via external files (rows, columns, difficulty, and board layout).
  - Supports difficulties: STARTER, JUNIOR, EXPERT, MASTER, WIZARD.
- **Tiles**
  - Unicode and image representations.
  - Movable, rotatable, and static behaviors.
- **Mechanics**
  - Swap movable tiles, rotate rotatable ones.
  - Count and track moves.
  - Detect victory (path between start and finish).
- **Architecture**
  - MVC pattern (Model–View–Controller).
  - Object-oriented design with interfaces (`Movable`, `Rotatable`) and enums (`Direction`, `CellType`, `LevelDifficulty`).
- **Interface**
  - JavaFX GUI.
  - Command-line version.
- **Testing & Quality**
  - JUnit tests.
  - Checkstyle for Java code standards.
  - Javadoc documentation.

## Project Structure
config/checkstyle/        — Checkstyle rules  
docs/assignments/         — PR1.pdf, PR2.pdf (statements)  
docs/screenshots/         — Game screenshots (PNG/JPG)  
gradle/wrapper/           — Gradle wrapper  
src/main/java/            — Game source (e.g., edu/uoc/trip/…)  
src/main/resources/       — GUI assets (FXML, images, CSS)  
src/test/java/            — Unit tests  
README.md  
build.gradle  
settings.gradle  
gradlew, gradlew.bat

## Requirements
- JDK 17 (LTS)
- Gradle Wrapper (use: ./gradlew …)
- JavaFX 17 (controls + fxml). Ensure your IDE/Gradle run configuration includes JavaFX on the classpath/module path as appropriate for your setup.

## Build, Run & Test (CLI)
From the project root:
- Clean & build (compiles + runs tests)  
  $ ./gradlew clean build
- Run tests only  
  $ ./gradlew test
- Run the GUI (JavaFX)  
  $ ./gradlew run
- Checkstyle  
  $ ./gradlew checkstyleMain
- Javadoc (output: build/docs/javadoc)  
  $ ./gradlew javadoc

## Build, Run & Test (IntelliJ IDEA)
- Open the project and let Gradle import.
- Ensure Gradle JVM is set to JDK 17 (Settings → Build Tools → Gradle).
- To run tests: Gradle tool window → Tasks → verification → test.
- To run the game: Gradle tool window → Tasks → application → run.
- If you see “Module javafx.controls not found”, verify JavaFX 17 is configured in your run settings.

## Screenshots
![Trip — Screenshot 1](docs/screenshots/screen-1.png)
![Trip — Screenshot 2](docs/screenshots/screen-2.png)
