public class ExcelDocument implements Document {

    @Override
    public void open() {
        System.out.println("[Excel] Opening Excel Document (.xlsx)");
    }

    @Override
    public void close() {
        System.out.println("[Excel] Closing Excel Document.");
    }

    @Override
    public void save() {
        System.out.println("[Excel] Saving as .xlsx format.");
    }

    @Override
    public String getType() {
        return "Excel Document";
    }

    @Override
    public void printDesignPrinciples() {
        System.out.println("See WordDocument.printDesignPrinciples() for full details.");
    }
}
