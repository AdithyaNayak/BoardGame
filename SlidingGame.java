import java.util.Scanner;

public class SlidingGame {
    private SlidingBoard board;
    private Scanner scanner;

    public SlidingGame(Scanner sc) {
        this.scanner = sc;
    }

    public void start() {
        System.out.println("=== Sliding Puzzle ===");
        System.out.print("Enter board size: ");
        int n = scanner.nextInt(); scanner.nextLine();
        board = new SlidingBoard(n);

        while (true) {
            board.printBoard();
            System.out.print("Move (w/a/s/d or q to quit): ");
            String move = scanner.nextLine();
            if (move.equals("q")) break;
            // apply move...
        }
    }
}
