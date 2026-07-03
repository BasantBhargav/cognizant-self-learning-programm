public class WordDocument implements Document {

    @Override
    public void open() {
        System.out.println("[Word] Opening Word Document (.docx)");
    }

    @Override
    public void close() {
        System.out.println("[Word] Closing Word Document.");
    }

    @Override
    public void save() {
        System.out.println("[Word] Saving as .docx format.");
    }

    @Override
    public String getType() {
        return "Word Document";
    }

    @Override
    public void printDesignPrinciples() {
        System.out.println("==========================================");
        System.out.println("  FACTORY METHOD PATTERN - Design Principles");
        System.out.println("==========================================");
        System.out.println();
        System.out.println("Pattern Type   : Creational Design Pattern");
        System.out.println();
        System.out.println("Intent         : Define an interface for creating an object,");
        System.out.println("                 but let subclasses decide which class to instantiate.");
        System.out.println("                 Factory Method lets a class defer instantiation");
        System.out.println("                 to its subclasses.");
        System.out.println();
        System.out.println("Design Principles Applied:");
        System.out.println();
        System.out.println("  1. Open/Closed Principle (OCP)");
        System.out.println("     Adding a new document type (e.g., PPT) only requires");
        System.out.println("     a new concrete class - no existing code is modified.");
        System.out.println();
        System.out.println("  2. Dependency Inversion Principle (DIP)");
        System.out.println("     High-level modules depend on the Document interface,");
        System.out.println("     not on concrete implementations like WordDocument.");
        System.out.println();
        System.out.println("  3. Single Responsibility Principle (SRP)");
        System.out.println("     Each factory class is responsible for creating");
        System.out.println("     only one type of document.");
        System.out.println();
        System.out.println("  4. Program to Interface, not Implementation");
        System.out.println("     Client code uses Document interface, not WordDocument");
        System.out.println("     or PdfDocument directly.");
        System.out.println();
        System.out.println("  5. Encapsulation of Object Creation");
        System.out.println("     The 'new' keyword is hidden inside factory classes.");
        System.out.println("     Client does not know which class is being instantiated.");
        System.out.println();
        System.out.println("Participants:");
        System.out.println("  - Document          -> Product Interface");
        System.out.println("  - WordDocument      -> Concrete Product");
        System.out.println("  - PdfDocument       -> Concrete Product");
        System.out.println("  - ExcelDocument     -> Concrete Product");
        System.out.println("  - DocumentFactory   -> Abstract Creator");
        System.out.println("  - WordDocumentFactory  -> Concrete Creator");
        System.out.println("  - PdfDocumentFactory   -> Concrete Creator");
        System.out.println("  - ExcelDocumentFactory -> Concrete Creator");
        System.out.println();
        System.out.println("When to Use:");
        System.out.println("  - Document management systems");
        System.out.println("  - UI component frameworks");
        System.out.println("  - Notification systems");
        System.out.println("  - Database driver selection");
        System.out.println("==========================================");
    }
}
