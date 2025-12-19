# Brainfuck Interpreter

This is a Java-based interpreter for standard Brainfuck and the 3D Brainfuck extension. This project has two parts:

- **Standard Brainfuck Interpreter**: Executes traditional Brainfuck programs with a 1D memory tape.
- **3D Brainfuck Interpreter**: Executes Brainfuck programs with a 3D memory tape.

## Standard Brainfuck Commands

- `<`: Move pointer to the left
- `>`: Move pointer to the right
- `+`: Increment current cell value by one
- `-`: Decrement current cell value by one
- `,`: Input one character to the current cell
- `.`: Output current cell as ASCII character
- `[`: Jump forward past matching `]` if current cell is 0
- `]`: Jump back to matching `[` if current cell is not 0

## Brainfuck 3D Commands

- `<`: Move pointer to the left
- `>`: Move pointer to the right
- `+`: Increment current cell value by one
- `-`: Decrement current cell value by one
- `,`: Input one character to the current cell
- `.`: Output current cell as ASCII character
- `[`: Jump forward past matching `]` if current cell is 0
- `]`: Jump back to matching `[` if current cell is not 0
- `^`: Y+
- `v`: Y-
- `/`: Z+
- `\`: Z-

## Differences

**Standard Brainfuck**:
- Full support for all 8 Brainfuck commands
- 300,000 cell memory tape
- Loop matching with error detection

**3D Brainfuck**:
- All standard Brainfuck commands
- Additional 3D navigation commands
- HashMap-based 3D memory structure (300,000^3 spaces)

## How to Run

### Running Programs

The interpreter automatically detects the file type based on its extension. For standard Brainfuck programs, use the `.bf` extension. For the 3D Brainfuck extension, use the `.bf3d` extension.

```
java Main program.bf   // run standard Brainfuck program
java Main program.bf3d // run 3D Brainfuck extension
```

### Playground

For quick testing without using file I/O, directly edit `Playground.java` to test programs from `BrainfuckPrograms.java`.

### Example Programs

The program comes with some example programs that are located in the `BrainfuckPrograms` folder. (The folder, not the Java file.)

Have fun with Brainfuck!