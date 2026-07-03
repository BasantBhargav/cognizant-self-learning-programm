public class PdfDocument implements Document {

    @Override
    public void open() {
        System.out.println("[PDF] Opening PDF Document (.pdf)");
    }

    @Override
    public void close() {
        System.out.println("[PDF] Closing PDF Document.");
    }

    @Override
    public void save() {
        System.out.println("[PDF] Saving as .pdf format.");
    }

    @Override
    public String getType() {
        return "PDF Document";
    }

    @Override
    public void printDesignPrinciples() {
        System.out.println("See WordDocument.printDesignPrinciples() for full details.");
    }
}
