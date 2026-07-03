/*
 * ============================================================
 *  SINGLETON DESIGN PATTERN
 * ============================================================
 *
 *  Pattern Type  : Creational Design Pattern
 *
 *  Intent        : Ensure a class has only ONE instance
 *                  and provide a global point of access to it.
 *
 * ------------------------------------------------------------
 *  DESIGN PRINCIPLES APPLIED
 * ------------------------------------------------------------
 *
 *  1. Single Responsibility Principle (SRP)
 *     - Logger class has one job: to log messages.
 *     - It also controls its own instantiation lifecycle.
 *
 *  2. Encapsulation
 *     - Constructor is private.
 *     - Outside classes cannot do: new Logger()
 *     - Instance creation is fully controlled internally.
 *
 *  3. Lazy Initialization
 *     - Instance is created only when first requested,
 *       not at class loading time (saves memory).
 *
 *  4. Global Access Point
 *     - getInstance() provides a single controlled entry point
 *       without exposing object creation details.
 *
 *  5. Open / Closed Principle (OCP)
 *     - The Singleton is closed for modification but open
 *       for extension (e.g., thread-safe variant using
 *       synchronized or double-checked locking).
 *
 * ------------------------------------------------------------
 *  STRUCTURE
 * ------------------------------------------------------------
 *
 *  +-------------------+
 *  |      Logger       |
 *  +-------------------+
 *  | - instance:Logger |  <-- private static (single copy)
 *  +-------------------+
 *  | - Logger()        |  <-- private constructor
 *  | + getInstance()   |  <-- public static access method
 *  | + log(msg)        |
 *  | + info(msg)       |
 *  | + warn(msg)       |
 *  | + error(msg)      |
 *  +-------------------+
 *
 * ------------------------------------------------------------
 *  WHEN TO USE
 * ------------------------------------------------------------
 *  - Logging utility         (this example)
 *  - Database connection pool
 *  - Application configuration manager
 *  - Thread pool manager
 *  - Cache manager
 * ============================================================
 */
public class Logger {

    private static Logger instance;

    private Logger() {}

    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        System.out.println("[LOG]   : " + message);
    }

    public void info(String message) {
        System.out.println("[INFO]  : " + message);
    }

    public void warn(String message) {
        System.out.println("[WARN]  : " + message);
    }

    public void error(String message) {
        System.out.println("[ERROR] : " + message);
    }
}
