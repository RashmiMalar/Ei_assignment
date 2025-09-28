import java.util.*;

public class MarsRoverApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter grid width: ");
            int width = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter grid height: ");
            int height = Integer.parseInt(sc.nextLine().trim());

            Grid grid = new Grid(width, height);

            System.out.print("Enter number of obstacles: ");
            int obsCount = Integer.parseInt(sc.nextLine().trim());
            for (int i = 0; i < obsCount; i++) {
                System.out.print("Enter obstacle " + (i + 1) + " (x y): ");
                String[] parts = sc.nextLine().trim().split(" ");
                grid.addObstacle(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
            }

            System.out.print("Enter rover start position (x y): ");
            String[] startPos = sc.nextLine().trim().split(" ");
            System.out.print("Enter rover initial direction (N/E/S/W): ");
            Direction dir = Direction.valueOf(sc.nextLine().trim().toUpperCase());

            Rover rover = new Rover(new Position(
                    Integer.parseInt(startPos[0]),
                    Integer.parseInt(startPos[1])
            ), dir, grid);

            System.out.println("\n=== Mars Rover Control ===");
            String choice = "";

            do {
                System.out.println("\nMenu:");
                System.out.println("1. Move Forward (M)");
                System.out.println("2. Turn Left (L)");
                System.out.println("3. Turn Right (R)");
                System.out.println("4. Show Rover Status");
                System.out.println("X. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextLine().trim();

                Command cmd = null;

                switch (choice) {
                    case "1":
                        cmd = new MoveCommand();
                        break;
                    case "2":
                        cmd = new LeftCommand();
                        break;
                    case "3":
                        cmd = new RightCommand();
                        break;
                    case "4":
                        System.out.println(rover.getStatus());
                        break;
                    case "X":
                    case "x":
                        System.out.println("Exiting Mars Rover. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice, try again.");
                }

                if (cmd != null) {
                    try {
                        cmd.execute(rover);
                    } catch (Exception e) {
                        System.out.println("Command failed: " + e.getMessage());
                    }
                }

            } while (!choice.equalsIgnoreCase("X"));

        } catch (Exception ex) {
            System.out.println("Fatal Error: " + ex.getMessage());
        } finally {
            sc.close();
        }
    }
}
