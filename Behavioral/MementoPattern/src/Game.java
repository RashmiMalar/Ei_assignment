public class Game {
    private int level;
    private int health;
    private int score;

    public Game(int level, int health, int score) {
        this.level = level;
        this.health = health;
        this.score = score;
    }

    public void play() {
        level++;
        score += 100;
        health -= 10;
        System.out.println("Playing... Level: " + level + ", Health: " + health + ", Score: " + score);
    }

    public GameMemento save() {
        System.out.println("Saving game at Level " + level);
        return new GameMemento(level, health, score);
    }

    public void restore(GameMemento memento) {
        this.level = memento.getLevel();
        this.health = memento.getHealth();
        this.score = memento.getScore();
        System.out.println("Restored game to Level " + level + ", Health: " + health + ", Score: " + score);
    }
}
