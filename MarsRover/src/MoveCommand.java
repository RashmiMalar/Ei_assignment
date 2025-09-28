public class MoveCommand implements Command {
    @Override
    public void execute(Rover rover) throws Exception {
        rover.move();
    }
}