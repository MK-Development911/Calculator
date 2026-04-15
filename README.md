# Calculator

A simple calculator application built with Java Swing. Based on [ImKennyYip's tutorial](https://www.youtube.com/watch?v=jQo6n-i6wpo), with additional optimizations and features.

## Features

| Button | Function |
|--------|----------|
| `0`–`9` | Digit input |
| `.` | Decimal point |
| `+` `-` `×` `÷` | Basic arithmetic operations |
| `√` | Square root |
| `%` | Percentage (divides by 100) |
| `+/-` | Toggle sign (positive/negative) |
| `AC` | All Clear — resets the calculator |
| `=` | Evaluate the current expression |

- **Division by zero** is handled and displays `Error`.
- **Smart result clearing**: after a result is shown, typing a new number automatically clears the display instead of appending to the result.
- **Trailing `.0` removal**: whole-number results are displayed without unnecessary decimals (e.g. `4` instead of `4.0`).

## Requirements

- **Java 14+** (uses `switch` expressions with arrow syntax)

## Build & Run

```bash
# Compile
javac -d out src/Calculator.java src/App.java

# Run
java -cp out App
```

## Architecture

The calculator logic is split into focused handler methods for clarity:

| Method | Responsibility |
|--------|---------------|
| `handleButtonClick()` | Dispatches input to the correct handler |
| `handleOperator()` | Arithmetic operators (`+`, `-`, `×`, `÷`) and `=` |
| `handleTopSymbol()` | `AC`, `+/-`, `%` |
| `handleInput()` | Digits (`0`–`9`), `.`, `√` |
| `clearAll()` | Resets internal state |
| `removeZeroDecimal()` | Formats results (e.g. `4.0` → `4`) |

## Project Structure

```
Calculator/
├── src/
│   ├── App.java          # Entry point (launches UI via SwingUtilities)
│   └── Calculator.java   # UI setup + calculation logic
└── README.md
```

## Credits

Thanks to [ImKennyYip](https://www.youtube.com/KennyYipCoding) for the original tutorial.