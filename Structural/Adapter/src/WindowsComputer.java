public class WindowsComputer implements ComputerSystem {
    @Override
    public void executeCommand(String command) {
        System.out.println("Windows executing: " + command);
    }
}