import java.util.Scanner;

public class WordFacadeDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        WordFacade wordApp = new WordFacade();
        String choice = "";

        do {
            System.out.println("\n===== Microsoft Word (Facade Simulation) =====");
            System.out.println("1. Write Text");
            System.out.println("2. Apply Formatting");
            System.out.println("3. Spell Check");
            System.out.println("4. Save as DOCX");
            System.out.println("5. Export as PDF");
            System.out.println("6. Print Document");
            System.out.println("X. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter text to write: ");
                    String text = sc.nextLine();
                    wordApp.writeText(text);
                    break;

                case "2":
                    System.out.print("Enter formatting style (e.g., Bold, Italic, Underline): ");
                    String style = sc.nextLine();
                    wordApp.applyFormatting(style);
                    break;

                case "3":
                    System.out.print("Enter text to check spelling: ");
                    String spellText = sc.nextLine();
                    wordApp.checkSpelling(spellText);
                    break;

                case "4":
                    System.out.print("Enter filename (without extension): ");
                    String docName = sc.nextLine();
                    wordApp.saveDocument(docName);
                    break;

                case "5":
                    System.out.print("Enter filename (without extension): ");
                    String pdfName = sc.nextLine();
                    wordApp.exportPDF(pdfName);
                    break;

                case "6":
                    System.out.print("Enter filename to print: ");
                    String printName = sc.nextLine();
                    wordApp.printDocument(printName);
                    break;

                case "X":
                case "x":
                    System.out.println("Exiting Word Application.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (!choice.equalsIgnoreCase("X"));

        sc.close();
    }
}
