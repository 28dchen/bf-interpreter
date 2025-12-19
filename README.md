## Brainfuck Interpreter
This is a Java based interpreter for standard Brainfuck and 3D Brainfuck extension.
This project have two parts:
 - Standard brainfuck Interpreter: Executes traditional Brainfuck programs with a 1D memory tape.
 - 3D Brainfuck interpreter: Executes Brainfuck programs with a 3D memory tape.
Standard Brainfuck Commands
 - <: Move pointer to the left
 - >: Move pointer to the right
 - +: Increment current cell value by one
 - -: Decrement current cell value by one
 - ,: Input one character to the current cell
 - .: Output current cell as ASCII character
 - [: Jump forward past matching ] if current cell is 0
 - ]: Jump back to matching [ if current cell is not 0
Brainfuck 3D Commands
 - <: Move pointer to the left
 - >: Move pointer to the right
 - +: Increment current cell value by one
 - -: Decrement current cell value by one
 - ,: Input one character to the current cell
 - .: Output current cell as ASCII character
 - [: Jump forward past matching ] if current cell is 0
 - ]: Jump back to matching [ if current cell is not 0
 - ^ Y+
 - v Y-
 - / Z+
 - \ Z-
Differences:
Standard brainfuck:
 - Full support for all 8 Brainfuck commands
 - 300,000 cell memory tape
 - Loop matching with error detection
3D Brainfuck
 - All standard Brainfuck commands
 - Additional 3D navigation commands
 - HashMap based 3D memory structure (300,000^3 spaces)

How to run:
Running Programs:
The interpreter automatically detects the file type based on its extension. For standard Brainfuck program, use .bf extension. For 3D Brainfuck extension, use .bf3d extension
```
java Main program.bf // run standard brainfuck program
java Main program.bf3d // run 3d brainfuck extension

```
Playground:
For quick testing without using file I/O. Directly edit Playground.java to test programs from BrainfuckPrograms.java
Example Programs:
The program comes with some example programs that is located in BrainfuckPrograms folder. (The folder not the java file.)

Have fun with Brainfuck!