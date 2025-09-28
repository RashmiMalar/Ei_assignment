import java.util.Scanner;

public class GameDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Game game = new Game(1, 100, 0);
        GameCaretaker caretaker = new GameCaretaker();

        String choice = "";

        do {
            System.out.println("\n==== Game Menu ====");
            System.out.println("1. Play Game");
            System.out.println("2. Save Checkpoint");
            System.out.println("3. Restore Last Checkpoint");
            System.out.println("X. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    game.play();
                    break;

                case "2":
                    caretaker.saveCheckpoint(game.save());
                    break;

                case "3":
                    GameMemento memento = caretaker.undo();
                    if (memento != null) {
                        game.restore(memento);
                    } else {
                        System.out.println("No saved checkpoints!");
                    }
                    break;

                case "X":
                case "x":
                    System.out.println("Exiting Game.");
                    break;

                default:
                    System.out.println("Invalid choice, try again.");
            }

        } while (!choice.equalsIgnoreCase("X"));

        sc.close();
    }
}
