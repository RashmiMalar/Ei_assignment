import java.util.Objects;

public class Position {
    private final int x;
    private final int y;

    public Position(int x, int y) {
        this.x = x; this.y = y;
    }

    public int getX() { return x; }
    public int getY() { return y; }

    public Position move(Direction d) {
        switch (d) {
            case N: return new Position(x, y+1);
            case S: return new Position(x, y-1);
            case E: return new Position(x+1, y);
            case W: return new Position(x-1, y);
            default: throw new IllegalStateException("Unknown direction");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Position)) return false;
        Position pos = (Position) o;
        return x == pos.x && y == pos.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
