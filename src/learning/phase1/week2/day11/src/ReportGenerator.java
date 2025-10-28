package learning.phase1.week2.day11.src;

/**
 * Demonstrates implementing multiple interfaces in a single class.
 */
public class ReportGenerator {
    public static void main(String[] args) {
        Exportable report = new PdfReport();
        report.export("Quarterly Results");
    }
}

interface Exportable {
    void export(String content);
}

interface Printable {
    void printPreview(String content);
}

class PdfReport implements Exportable, Printable {
    @Override
    public void export(String content) {
        printPreview(content);
        System.out.println("Exported PDF with content: " + content);
    }

    @Override
    public void printPreview(String content) {
        System.out.println("Previewing PDF: " + content);
    }
}
