# Sudoku Game in Java

This project is an experimental game created to practice Java language concepts.

The current version provides a Command Line Interface for entering values on the game board.

Have fun!

## Project Structure

```
sudoku/
├── src/
│   └── com/
│       └── ricardocanedo/
│           └── sudoku/
│               ├── App.java           # Main class
│               ├── model/             # Data models (Board, Cell)
│               ├── service/           # Business logic (SudokuValidator)
│               ├── util/              # Utilities (InputHandler)
│               └── exception/         # Custom exceptions
├── test/
│   └── com/
│       └── ricardocanedo/
│           └── sudoku/                # Tests mirror src structure
├── resources/                         # Config files, assets
├── docs/                              # Additional documentation
├── bin/                               # Compiled artifacts (git-ignored)
├── lib/                               # External libraries (optional)
├── .vscode/                           # Editor settings
├── .gitignore
└── README.md
```

## Prerequisites

- Java JDK 8 or higher installed
- JAVA_HOME environment variable configured

## Building

```bash
# Compile all files in the package
javac -d bin $(find src -name "*.java")

# Or using wildcard (if the shell supports it)
javac -d bin -sourcepath src src/com/ricardocanedo/sudoku/**/*.java
```

## Running

```bash
java -cp bin com.ricardocanedo.sudoku.App
```

## Package Structure

- `com.ricardocanedo.sudoku` - Root package
- `com.ricardocanedo.sudoku.model` - Domain/entity classes
- `com.ricardocanedo.sudoku.service` - Business logic
- `com.ricardocanedo.sudoku.util` - Utilities and helpers
- `com.ricardocanedo.sudoku.exception` - Custom exceptions

## Next Steps (Professional Project)

### Build Automation
- **Maven**: Dependency management and build
  ```xml
  <!-- pom.xml at project root -->
  ```
- **Gradle**: Alternative to Maven
  ```groovy
  // build.gradle
  ```

### Testing
- JUnit 5 for unit tests
- Mockito for mocks
- Code coverage with JaCoCo

### Code Quality
- Checkstyle for code style
- SpotBugs for static analysis
- SonarQube for metrics

### CI/CD
- GitHub Actions / GitLab CI
- Automated tests on each commit
- Automatic deployment

### Documentation
- Javadoc to document APIs
- Detailed README
- UML diagrams (optional)

## License

[MIT](LICENSE) - specify the project license