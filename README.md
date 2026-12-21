# Java Gradle Application

A Java application built from scratch using Gradle, demonstrating automated builds, centralized dependency management with Gradle Version Catalogs, unit testing with JUnit 5, and readiness for CI/CD integration.

## Project Structure

- `build.gradle` / `settings.gradle`: Gradle build and project configuration.
- `gradle/libs.versions.toml`: Centralized dependency and version management (Gson, SLF4J, JUnit 5).
- `src/main/java/com/devops/app/App.java`: Application entry point.
- `src/main/java/com/devops/app/model/TaskItem.java`: Task domain model.
- `src/main/java/com/devops/app/service/TaskService.java`: Task management and JSON reporting service.
- `src/test/java/com/devops/app/service/TaskServiceTest.java`: JUnit 5 unit tests.

## Gradle Commands

```bash
# Build, run tests, and package JAR
./gradlew clean build

# Run tests only
./gradlew test

# Run the application
./gradlew run

# Run with JSON output
./gradlew run --args="--json"
```

On Windows PowerShell, use `.\gradlew.bat` instead of `./gradlew`.
