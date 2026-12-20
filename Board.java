import java.util.*;

public class Board {
    public static final char ALIVE = '#';
    public static final char DEAD = ' ';

    int rows;
    int cols;
    char[][] board;

    public Board() {
        this.rows = 40;      // must fit in your terminal window
        this.cols = 80;
        this.board = new char[rows][cols];
        clear();
    }

    public void display() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sb.append(board[i][j]);
            }
            sb.append("\033[K\n");          // clear leftovers, then newline
        }
        System.out.print(sb);               // one write per frame = less flicker
        System.out.flush();
    }

    public void clear() {
        for (int i = 0; i < rows; i++) {
            Arrays.fill(board[i], DEAD);
        }
    }

    public void fillInitial(int[][] startPositions) {
        clear();
        for (int[] p : startPositions) {
            if (p[0] >= 0 && p[0] < rows && p[1] >= 0 && p[1] < cols) {
                board[p[0]][p[1]] = ALIVE;
            }
        }
    }

    public char[][] getBoard() { return board; }
    public void setBoard(char[][] nextState) { this.board = nextState; }
    public int getRows() { return rows; }
    public int getCols() { return cols; }
}