import java.util.Scanner;

public class VoiceAssistantDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Choose your system: 1. Windows  2. Linux");
        String systemChoice = sc.nextLine();
        ComputerSystem computer = systemChoice.equals("2") ? new LinuxComputer() : new WindowsComputer();

        VoiceAssistantAdapter assistant = new VoiceAssistantAdapter(computer);

        String command = "";
        do {
            System.out.println("\nAvailable commands: Play music | Open browser | Shutdown | Exit");
            System.out.print("Say command: ");
            command = sc.nextLine().trim();

            if (!command.equalsIgnoreCase("Exit")) {
                assistant.processUserCommand(command);
            } else {
                System.out.println("Goodbye!");
            }
        } while (!command.equalsIgnoreCase("Exit"));

        sc.close();
    }
}
