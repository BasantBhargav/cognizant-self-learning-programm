/*
 *  Test class for Singleton Pattern.
 *  Verifies that Logger.getInstance() always returns the SAME instance.
 */
public class SingletonTest {

    public static void main(String[] args) {

        System.out.println("======= SINGLETON IN ACTION =======");
        System.out.println();

        Logger logger1 = Logger.getInstance();
        logger1.log("Application started.");

        Logger logger2 = Logger.getInstance();
        logger2.info("User logged in successfully.");

        Logger logger3 = Logger.getInstance();
        logger3.warn("Memory usage is at 80%.");
        logger3.error("Failed to connect to database.");

        System.out.println();
        System.out.println("------- Instance Verification -------");
        System.out.println("logger1 == logger2 : " + (logger1 == logger2));
        System.out.println("logger2 == logger3 : " + (logger2 == logger3));
        System.out.println("logger1 == logger3 : " + (logger1 == logger3));
        System.out.println();
        System.out.println("All three point to the SAME instance: " +
                (logger1 == logger2 && logger2 == logger3));
    }
}
