# Sudoku Game in Java

This project is an experimental interactive Sudoku game developed in Java with a command-line interface. This project was created to practice Java language concepts.

The current version provides a Command Line Interface for entering values on the game board.

Have fun!

## Features

- Intuitive command-line interface
- 9x9 game board with classic Sudoku rules
- Game menu system with playing instructions
- Real-time move validation
- Game completion detection
- Colorful interface with ANSI colors

## Project Structure

```
Sudoku/
├── src/
│   └── com/ricardocanedo/sudoku/
│       ├── App.java                    # Main entry point
│       ├── model/
│       │   ├── Game.java               # Main game logic
│       │   ├── Board.java              # Sudoku board
│       │   ├── Tile.java               # Individual cell
│       │   ├── GameMenu.java           # Game menu
│       │   ├── GameStatusEnum.java     # Game states
│       │   └── exception/              # Custom exceptions
│       └── util/
│           ├── AnsiColors.java         # Color formatting
│           ├── BoardTemplate.java      # Board template
│           └── MessageManager.java     # Message manager
├── bin/                                # Compiled classes
├── lib/                                # External libraries
├── .vscode/                            # Editor settings
├── .gitignore
└── README.md
```

## Prerequisites

- Java JDK 8 or higher
- `JAVA_HOME` environment variable configured
- Terminal/CMD with ANSI color support (recommended)

## Building

```bash
# Compile all Java files
javac -d bin $(find src -name "*.java")
```

## Running

```bash
# Run the game
java -cp bin com.ricardocanedo.sudoku.App
```

## How to Play

1. Run the application
2. The Sudoku board will be displayed in your terminal
3. Enter your moves in the format: `row, col, number`
   - Example: `1, 5, 7` (places number 7 at row 1, column 5)
4. Type `i`, `h` or `help` to see the instructions
5. Type `exit` or `quit` to exit the game
6. Complete the board to win!

## Package Structure

- **`com.ricardocanedo.sudoku`** - Root package
- **`com.ricardocanedo.sudoku.model`** - Game models and logic
- **`com.ricardocanedo.sudoku.util`** - Utilities and helpers
- **`com.ricardocanedo.sudoku.exception`** - Custom exceptions

## Future Enhancements

### Build Automation
- [ ] Migrate to Maven or Gradle
- [ ] Add dependency management configuration

### Testing
- [ ] Implement JUnit 5 tests
- [ ] Add code coverage

### Improvements
- [ ] Graphical interface (Swing/JavaFX)
- [ ] Multiple difficulty levels
- [ ] Scoring system
- [ ] Multiplayer mode

## License

MIT
