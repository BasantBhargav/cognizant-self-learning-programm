public class LinearSearch {

    public static Product searchById(Product[] products, int targetId) {
        for (int i = 0; i < products.length; i++) {
            if (products[i].getProductId() == targetId) {
                System.out.println("  Linear Search: Found at index " + i +
                                   " after " + (i + 1) + " comparison(s).");
                return products[i];
            }
        }
        System.out.println("  Linear Search: Product NOT found (scanned all " +
                           products.length + " elements).");
        return null;
    }

    public static Product searchByName(Product[] products, String targetName) {
        for (int i = 0; i < products.length; i++) {
            if (products[i].getProductName().equalsIgnoreCase(targetName)) {
                System.out.println("  Linear Search: Found at index " + i +
                                   " after " + (i + 1) + " comparison(s).");
                return products[i];
            }
        }
        System.out.println("  Linear Search: Product NOT found.");
        return null;
    }
}
