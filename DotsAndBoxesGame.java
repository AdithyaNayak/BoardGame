import java.util.Scanner;

public class DotsAndBoxesGame {
    private final Scanner scanner;
    private DotsAndBoxesBoard board;
    private Player p1;
    private Player p2;
    private int currentPlayer; // 1 or 2

    public DotsAndBoxesGame(Scanner scanner) {
        this.scanner = scanner;
    }

    public void start() {
        System.out.println("\n--- Dots & Boxes ---");
        System.out.print("Player 1 name: ");
        String name1 = scanner.nextLine().trim();
        System.out.print("Player 2 name: ");
        String name2 = scanner.nextLine().trim();

        p1 = new Player(name1.isEmpty() ? "Player1" : name1, 1);
        p2 = new Player(name2.isEmpty() ? "Player2" : name2, 2);

        System.out.print("Enter number of rows (boxes): ");
        int rows = readInt();
        System.out.print("Enter number of columns (boxes): ");
        int cols = readInt();

        board = new DotsAndBoxesBoard(rows, cols);
        currentPlayer = 1;

        play();
    }

    private int readInt() {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Please enter an integer: ");
            }
        }
    }

    private void play() {
        while (!board.isFull()) {
            board.printBoard();
            Player cp = currentPlayer == 1 ? p1 : p2;
            System.out.println("\n" + cp.getName() + "'s turn (Player " + cp.getId() + ")");
            System.out.print("Enter edge (format: H r c or V r c). Enter 'q' to quit: ");
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("q")) {
                System.out.println("Quitting to menu...");
                return;
            }
            String[] parts = line.split("\\s+");
            if (parts.length != 3) {
                System.out.println("Bad input. Example: H 0 1");
                continue;
            }
            char orient = parts[0].toUpperCase().charAt(0);
            int r, c;
            try {
                r = Integer.parseInt(parts[1]);
                c = Integer.parseInt(parts[2]);
            } catch (NumberFormatException e) {
                System.out.println("Row and column must be integers.");
                continue;
            }

            boolean scored = board.claimEdge(orient, r, c, cp.getId());
            if (!scored) {
                currentPlayer = (currentPlayer == 1) ? 2 : 1;
            } else {
                System.out.println("You completed a box! Go again.");
            }
        }

        // game finished
        board.printBoard();
        int s1 = board.countScore(1);
        int s2 = board.countScore(2);
        System.out.println("\nFinal scores:");
        System.out.println(p1.getName() + ": " + s1);
        System.out.println(p2.getName() + ": " + s2);
        if (s1 > s2) System.out.println("Winner: " + p1.getName());
        else if (s2 > s1) System.out.println("Winner: " + p2.getName());
        else System.out.println("It's a tie!");
    }
}
