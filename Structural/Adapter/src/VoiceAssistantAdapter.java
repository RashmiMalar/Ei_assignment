public class VoiceAssistantAdapter {
    private ComputerSystem computer;

    public VoiceAssistantAdapter(ComputerSystem computer) {
        this.computer = computer;
    }

    public void processUserCommand(String voiceCommand) {
        String translatedCommand = translateToSystemCommand(voiceCommand);
        computer.executeCommand(translatedCommand);
    }

    private String translateToSystemCommand(String voiceCommand) {
        return switch (voiceCommand.toLowerCase()) {
            case "play music" -> "open_media_player";
            case "open browser" -> "start_chrome";
            case "shutdown" -> "shutdown -s";
            default -> "echo Unknown Command";
        };
    }
}
