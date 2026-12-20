# Conway's Game of Life (Java, Terminal)

A terminal-based implementation of Conway's Game of Life on a 40x80 grid. The board is redrawn in place using ANSI escape codes, so you can watch the generations evolve without the screen scrolling.

## Features

- 40x80 grid (configurable in `Board`)
- In-place animation using ANSI escape codes (no scrolling, minimal flicker)
- Custom starting patterns entered as `x y` coordinate pairs
- Generation counter shown above the board

## Project Structure

| File | Purpose |
|------|---------|
| `Main.java` | Reads input, runs the simulation loop, and handles screen redrawing |
| `Board.java` | Holds the grid, fills the initial cells, and prints the board |
| `Simulation.java` | Computes the next generation by applying the Game of Life rules |

## Rules

1. A live cell with 2 or 3 live neighbors survives.
2. A dead cell with exactly 3 live neighbors becomes alive.
3. All other live cells die (loneliness or overpopulation), and all other dead cells stay dead.

Cells outside the board are treated as dead.

## Requirements

- Java 8 or newer
- A real terminal that supports ANSI escape codes (Linux/macOS terminal, Windows Terminal, or PowerShell)
- A terminal window large enough to show the whole board (see below)

> Most IDE consoles (IntelliJ, Eclipse, the VS Code Output tab) ignore ANSI codes, so the in-place effect will not work there. Use the terminal.

## Build and Run

```bash
javac Main.java Board.java Simulation.java
java Main
```

## Input Format

1. Enter the number of live cells.
2. Enter that many `x y` pairs, separated by spaces or newlines.

Coordinates are **(row, column)**, with both values from 0 to 99. The first number is the vertical position.

Example (a glider):

```
Enter number of lifeforms: 5
Enter the 5 positions: 5 6 6 7 7 5 7 6 7 7
```

The count must match the number of pairs exactly.

## Sample Patterns

**R-pentomino** (chaotic, runs for 1000+ generations)
```
5
10 11 10 12 11 10 11 11 12 11
```

**Glider** (travels diagonally)
```
5
5 6 6 7 7 5 7 6 7 7
```

**Acorn** (7 cells that grow for thousands of generations)
```
7
50 48 51 50 52 47 52 48 52 51 52 52 52 53
```

**Gosper glider gun** (keeps producing gliders)
```
36
5 1 5 2 6 1 6 2 5 11 6 11 7 11 4 12 8 12 3 13 9 13 3 14 9 14 6 15 4 16 8 16 5 17 6 17 7 17 6 18 3 21 4 21 5 21 3 22 4 22 5 22 2 23 6 23 1 25 2 25 6 25 7 25 3 35 4 35 3 36 4 36
```

**Pulsar** (period-3 oscillator, good for checking your rules)
```
48
10 14 10 15 10 16 10 20 10 21 10 22 12 12 12 17 12 19 12 24 13 12 13 17 13 19 13 24 14 12 14 17 14 19 14 24 15 14 15 15 15 16 15 20 15 21 15 22 17 14 17 15 17 16 17 20 17 21 17 22 18 12 18 17 18 19 18 24 19 12 19 17 19 19 19 24 20 12 20 17 20 19 20 24 22 14 22 15 22 16 22 20 22 21 22 22
```

Randomly scattered cells will mostly die in the first generation because isolated cells have too few neighbors. Use clustered patterns like the ones above.

## Terminal Size

A 40x80 board needs at least **42 rows and 80 columns** . Check your terminal size with:

- Linux/macOS: `stty size`
- Windows PowerShell: `$Host.UI.RawUI.WindowSize`
- Windows cmd: `mode con`

If it is too small, maximize the window and zoom out (Ctrl and minus, or Cmd and minus on macOS) until it fits. Alternatively, reduce `rows` and `cols` in `Board.java`.

## Configuration

| Setting | Location | Default |
|---------|----------|---------|
| Board size | `rows`, `cols` in `Board` constructor | 40 x 80 |
| Number of generations | loop bound in `Main.main` | 1000  |
| Frame delay | `Thread.sleep(...)` in `Main.main` | 500 ms  |
| Live / dead characters | `Board.ALIVE`, `Board.DEAD` | `#` and space |

`Simulation` should use the same `ALIVE` and `DEAD` constants as `Board`, and should read the grid size from the array it receives rather than a hardcoded value.

## How the In-Place Redraw Works

- `\033[H\033[2J` clears the screen once before the loop.
- `\033[H` moves the cursor to the top-left at the start of each frame, so the new frame overwrites the old one.
- `\033[K` at the end of each row clears leftover characters.
- Each frame is built in a `StringBuilder` and printed in a single write to reduce flicker.

## Possible Improvements

- Wraparound (toroidal) edges so gliders keep travelling instead of stopping at the border
- A viewport that shows only part of the grid, or one centered on the live cells
- Reading patterns from a file
- A graphical display using Swing or JavaFX for larger grids