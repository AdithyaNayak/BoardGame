import java.util.Scanner;

public class Game {
    private Scanner scanner;

    public Game() {
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            System.out.println("=== Choose a Game ===");
            System.out.println("1) Sliding Puzzle");
            System.out.println("2) Dots & Boxes");
            System.out.println("3) Quit");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                new SlidingGame(scanner).start();
            } else if (choice == 2) {
                new DotsAndBoxesGame(scanner).start();
            } else if (choice == 3) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }
    }
}
