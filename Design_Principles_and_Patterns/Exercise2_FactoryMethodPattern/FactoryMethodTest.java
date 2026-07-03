public class FactoryMethodTest {

    public static void main(String[] args) {

        DocumentFactory wordFactory  = new WordDocumentFactory();
        DocumentFactory pdfFactory   = new PdfDocumentFactory();
        DocumentFactory excelFactory = new ExcelDocumentFactory();

        Document wordDoc = wordFactory.createDocument();
        wordDoc.printDesignPrinciples();

        System.out.println();
        System.out.println("======= FACTORY METHOD IN ACTION =======");
        System.out.println();

        System.out.println("--- Word Document ---");
        wordDoc.open();
        wordDoc.save();
        wordDoc.close();

        System.out.println();

        System.out.println("--- PDF Document ---");
        Document pdfDoc = pdfFactory.createDocument();
        pdfDoc.open();
        pdfDoc.save();
        pdfDoc.close();

        System.out.println();

        System.out.println("--- Excel Document ---");
        Document excelDoc = excelFactory.createDocument();
        excelDoc.open();
        excelDoc.save();
        excelDoc.close();

        System.out.println();

        System.out.println("--- Using openDocument() Template Method ---");
        wordFactory.openDocument();
        pdfFactory.openDocument();
        excelFactory.openDocument();
    }
}
