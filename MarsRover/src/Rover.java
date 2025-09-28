public class Rover {
    private Position position;
    private Direction direction;
    private Grid grid;

    public Rover(Position start, Direction dir, Grid grid) {
        if (!grid.isWithinBounds(start)) {
            throw new IllegalArgumentException("Starting position out of grid bounds.");
        }
        this.position = start;
        this.direction = dir;
        this.grid = grid;
    }

    public void move() throws Exception {
        Position newPos = position.move(direction);
        if (!grid.isWithinBounds(newPos)) {
            throw new Exception("Move blocked: Out of bounds.");
        }
        if (grid.hasObstacle(newPos)) {
            throw new Exception("Move blocked: Obstacle at " + newPos);
        }
        System.out.println("Moving from " + position + " to " + newPos);
        position = newPos;
    }

    public void turnLeft() {
        direction = direction.left();
        System.out.println("Turned Left, now facing " + direction);
    }

    public void turnRight() {
        direction = direction.right();
        System.out.println("Turned Right, now facing " + direction);
    }

    public String getStatus() {
        return "Rover at " + position + " facing " + direction;
    }
}
