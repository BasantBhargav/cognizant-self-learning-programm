public abstract class DocumentFactory {

    public abstract Document createDocument();

    public void openDocument() {
        Document doc = createDocument();
        System.out.println("Factory created: " + doc.getType());
        doc.open();
    }
}
