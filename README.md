# Trip — OOP Game (Java, Gradle, JavaFX)

Final project **“Trip”** for the course *Object-Oriented Design & Programming*.  
Java + Gradle + JavaFX. It includes the **final implementation (PR2)** and unit tests; PR1’s design is documented in the PDFs.

## Features
- Object-oriented design (domain model, services, GUI)
- JavaFX GUI (play the game) and unit tests (validate behavior)
- Gradle build, Checkstyle, Javadoc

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