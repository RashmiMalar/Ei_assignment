import java.util.Stack;
public class GameCaretaker {
    private Stack<GameMemento> history = new Stack<>();

    public void saveCheckpoint(GameMemento memento) {
        history.push(memento);
    }

    public GameMemento undo() {
        if (!history.isEmpty()) {
            return history.pop();
        }
        return null;
    }
}
