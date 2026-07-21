public class EcommerceSearchTest {

    public static void main(String[] args) {

        System.out.println("==============================================");
        System.out.println("  Exercise 2: E-Commerce Platform Search");
        System.out.println("==============================================");

        Product[] products = {
            new Product(101, "Wireless Mouse",     "Electronics"),
            new Product(205, "Running Shoes",      "Footwear"),
            new Product(312, "Java Programming",   "Books"),
            new Product(408, "Coffee Maker",       "Appliances"),
            new Product(150, "Bluetooth Earbuds",  "Electronics"),
            new Product(533, "Yoga Mat",           "Fitness"),
            new Product(620, "Leather Wallet",     "Accessories"),
            new Product(718, "Desk Lamp",          "Furniture"),
            new Product(850, "Notebook Set",       "Stationery"),
            new Product(999, "Gaming Keyboard",    "Electronics")
        };

        Product[] sortedProducts = {
            new Product(101, "Wireless Mouse",     "Electronics"),
            new Product(150, "Bluetooth Earbuds",  "Electronics"),
            new Product(205, "Running Shoes",      "Footwear"),
            new Product(312, "Java Programming",   "Books"),
            new Product(408, "Coffee Maker",       "Appliances"),
            new Product(533, "Yoga Mat",           "Fitness"),
            new Product(620, "Leather Wallet",     "Accessories"),
            new Product(718, "Desk Lamp",          "Furniture"),
            new Product(850, "Notebook Set",       "Stationery"),
            new Product(999, "Gaming Keyboard",    "Electronics")
        };

        System.out.println();
        System.out.println("--- Searching for ProductId: 718 ---");

        System.out.println("Linear Search:");
        Product result1 = LinearSearch.searchById(products, 718);
        if (result1 != null) System.out.println("  Result -> " + result1);

        System.out.println("Binary Search:");
        Product result2 = BinarySearch.searchById(sortedProducts, 718);
        if (result2 != null) System.out.println("  Result -> " + result2);

        System.out.println();
        System.out.println("--- Searching for ProductId: 533 ---");

        System.out.println("Linear Search:");
        Product result3 = LinearSearch.searchById(products, 533);
        if (result3 != null) System.out.println("  Result -> " + result3);

        System.out.println("Binary Search:");
        Product result4 = BinarySearch.searchById(sortedProducts, 533);
        if (result4 != null) System.out.println("  Result -> " + result4);

        System.out.println();
        System.out.println("--- Searching by Name: 'Yoga Mat' ---");
        System.out.println("Linear Search:");
        Product result5 = LinearSearch.searchByName(products, "Yoga Mat");
        if (result5 != null) System.out.println("  Result -> " + result5);

        System.out.println();
        System.out.println("--- Searching for NON-EXISTENT ProductId: 999 (NOT in list) ---");
        System.out.println("Linear Search:");
        LinearSearch.searchById(products, 000);
    }
}
