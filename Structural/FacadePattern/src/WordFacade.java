public class WordFacade {
    private TextEditor editor;
    private SpellChecker spellChecker;
    private FileHandler fileHandler;
    private PrintManager printer;

    public WordFacade() {
        this.editor = new TextEditor();
        this.spellChecker = new SpellChecker();
        this.fileHandler = new FileHandler();
        this.printer = new PrintManager();
    }

    public void writeText(String text) {
        editor.write(text);
    }

    public void applyFormatting(String style) {
        editor.format(style);
    }

    public void checkSpelling(String text) {
        spellChecker.checkSpelling(text);
    }

    public void saveDocument(String filename) {
        fileHandler.saveAsDocx(filename);
    }

    public void exportPDF(String filename) {
        fileHandler.exportAsPDF(filename);
    }

    public void printDocument(String filename) {
        printer.print(filename);
    }
}
