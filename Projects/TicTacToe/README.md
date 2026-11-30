### Game preview

![Terminal Tic-Tac-Toe game showing human and computer moves](Images/Game-Overview-in-Terminal.png)

# Java Mini Projects

Small applications built during my independent study of Java programming fundamentals.

## Tic-Tac-Toe: Human vs. Computer

I developed this terminal-based game using the concepts I learned in Chapters 1–8 of Y. Daniel Liang’s *Introduction to Java Programming and Data Structures*, Comprehensive Version, 11th Edition.

The human plays **X**, and the computer plays **O**, choosing available squares randomly. Enter a row and column each turn to place your symbol. Match three symbols horizontally, vertically, or diagonally to win.

### Concepts applied

- Variables, data types, and user input with `Scanner`
- Conditionals, Boolean expressions, and loops
- Reusable methods and two-dimensional arrays
- Move validation, win detection, and draw detection

### Compile and run

From the repository’s main Java folder:

```bash
javac Projects/TicTacToe/TicTacToe.java
java Projects.TicTacToe.TicTacToe
```

These commands assume the source file declares `package Projects;`.

### Documentation

- [Development notes and planned improvements](DEVELOPMENT.md)
- [Manual testing checklist](TESTING.md)
- [Source code](TicTacToe.java)