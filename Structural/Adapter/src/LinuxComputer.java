public class LinuxComputer implements ComputerSystem {
    @Override
    public void executeCommand(String command) {
        System.out.println("Linux executing: " + command);
    }
}