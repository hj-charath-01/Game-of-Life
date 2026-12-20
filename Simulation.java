public class Simulation {
    public static final char ALIVE = '#';
    public static final char DEAD = ' ';

    int rows;
    int cols;

    private int[][] dirs = {{-1, -1}, {-1, 0}, {-1, 1}, // cells on the left
                            {0, -1}, {0, 1},            // cells above and below
                            {1, -1}, {1, 0}, {1, 1}};   // cells on the right

    public Simulation() {
    }

    public char[][] nextState(char[][] currState) {
        rows = currState.length;
        cols = currState[0].length;

        char[][] nextState = new char[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                nextState[i][j] = applyRules(currState, i, j);
            }
        }
        return nextState;
    }

    private char applyRules(char[][] currState, int r, int c) {
        int neighbors = getNeighborCount(currState, r, c);

        if (neighbors == 3) {
            return ALIVE;
        }
        if (neighbors == 2) {
            if (currState[r][c] == ALIVE) {
                return ALIVE;
            }
        }
        return DEAD;
    }

    private int getNeighborCount(char[][] currState, int r, int c) {
        int neighbors = 0;
        for (int[] dir : dirs) {
            if (inBounds(r + dir[0], c + dir[1])) {
                if (currState[r + dir[0]][c + dir[1]] == ALIVE) {
                    neighbors++;
                }
            }
        }

        return neighbors;
    }

    private boolean inBounds(int nr, int nc) {
        return (nr >= 0 && nr < rows && nc >= 0 && nc < cols);
    }
}

/* Rules
A live cell with 2 or 3 live neighbors survives to the next generation.
A dead cell with exactly 3 live neighbors becomes alive (is "born").
All other live cells die (from loneliness with 0–1 neighbors, or overpopulation with 4–8 neighbors), and all other dead cells remain dead.
*/