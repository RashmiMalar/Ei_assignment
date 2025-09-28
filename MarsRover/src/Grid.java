import java.util.HashSet;
import java.util.Set;

public class Grid {
    private int width;
    private int height;
    private Set<Position> obstacles = new HashSet<>();

    public Grid(int width, int height) {
        if (width <= 0 || height <= 0) throw new IllegalArgumentException("Invalid grid size.");
        this.width = width;
        this.height = height;
    }

    public void addObstacle(int x, int y) {
        obstacles.add(new Position(x, y));
    }

    public boolean isWithinBounds(Position p) {
        return p.getX() >= 0 && p.getX() < width && p.getY() >= 0 && p.getY() < height;
    }

    public boolean hasObstacle(Position p) {
        return obstacles.contains(p);
    }
}
