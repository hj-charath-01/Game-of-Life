import java.util.*;

class Main {
    private static Board board = new Board();
    private static Simulation simulation = new Simulation();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of lifeforms: ");
        int lifeCount = sc.nextInt();

        int[][] startPositions = new int[lifeCount][2];
        System.out.print("Enter the " + lifeCount + " positions: ");
        for (int i = 0; i < lifeCount; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            startPositions[i] = new int[]{x, y};
        }
        sc.close();

        board.fillInitial(startPositions);

        clearScreen();                       // clear once, before the loop

        for (int gen = 0; gen < 1000; gen++) {
            moveCursorHome();                // redraw in place
            System.out.println("Generation: " + gen + "\033[K");
            board.display();
            System.out.flush();

            try {
                Thread.sleep(500);          // adjust speed here
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }

            board.setBoard(simulation.nextState(board.getBoard()));
        }
    }

    private static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private static void moveCursorHome() {
        System.out.print("\033[H");
    }
}