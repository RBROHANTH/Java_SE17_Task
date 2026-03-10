package Logging;
import java.util.logging.*;
import java.io.IOException;
import java.time.LocalDateTime;

public class main {
    // Create a logger instance
    private static final Logger logger = Logger.getLogger(main.class.getName());
    
    public static void main(String[] args) {
        System.out.println("=== Java Logging Tutorial ===\n");
        
        // 1. Basic Logging Levels (from lowest to highest severity)
        demonstrateBasicLogging();
        
        // 2. Logging with different methods
        demonstrateLoggingMethods();
        
        // 3. Configure logging to file
        configureFileLogging();
        
        // 4. Demonstrate formatted logging
        demonstrateFormattedLogging();
        
        // 5. Exception logging
        demonstrateExceptionLogging();
    }
    
    // 1. Basic logging levels demonstration
    public static void demonstrateBasicLogging() {
        System.out.println("1. Basic Logging Levels:");
        System.out.println("------------------------");
        
        // Different log levels (in order of severity)
        logger.finest("FINEST: Very detailed tracing information");
        logger.finer("FINER: Fairly detailed tracing information");
        logger.fine("FINE: Tracing information");
        logger.config("CONFIG: Configuration messages");
        logger.info("INFO: General informational messages");
        logger.warning("WARNING: Potential problems");
        logger.severe("SEVERE: Serious failures");
        
        System.out.println("Note: By default, only INFO, WARNING, and SEVERE are shown\n");
    }
    
    // 2. Different logging methods
    public static void demonstrateLoggingMethods() {
        System.out.println("2. Different Logging Methods:");
        System.out.println("-----------------------------");
        
        // Method 1: Direct method calls
        logger.info("Method 1: Direct method call");
        
        // Method 2: Using log() method with Level
        logger.log(Level.INFO, "Method 2: Using log() with Level");
        
        // Method 3: Parameterized messages (recommended)
        String username = "john_doe";
        int attempts = 3;
        logger.log(Level.INFO, "User {0} has made {1} login attempts", 
                  new Object[]{username, attempts});
        
        // Method 4: Using suppliers (for expensive message creation)
        logger.info(() -> "Method 4: Expensive operation result: " + performExpensiveOperation());
        
        System.out.println();
    }
    
    // 3. Configure logging to write to a file
    public static void configureFileLogging() {
        System.out.println("3. File Logging Configuration:");
        System.out.println("------------------------------");
        
        try {
            // Create file handler
            FileHandler fileHandler = new FileHandler("application.log", true); // true = append
            
            // Create custom formatter
            SimpleFormatter formatter = new SimpleFormatter();
            fileHandler.setFormatter(formatter);
            
            // Add handler to logger
            logger.addHandler(fileHandler);
            
            // Log some messages to file
            logger.info("This message will also be written to application.log");
            logger.warning("File logging is now configured!");
            
            System.out.println("Check 'application.log' file for logged messages");
            
        } catch (IOException e) {
            System.err.println("Error configuring file logging: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // 4. Formatted logging with custom formatter
    public static void demonstrateFormattedLogging() {
        System.out.println("4. Custom Formatted Logging:");
        System.out.println("----------------------------");
        
        try {
            // Create console handler with custom formatting
            ConsoleHandler consoleHandler = new ConsoleHandler();
            consoleHandler.setFormatter(new Formatter() {
                @Override
                public String format(LogRecord record) {
                    return String.format("[%s] %s - %s: %s%n",
                        LocalDateTime.now().toString(),
                        record.getLevel(),
                        record.getSourceClassName(),
                        record.getMessage());
                }
            });
            
            // Create a new logger for demonstration
            Logger customLogger = Logger.getLogger("CustomFormatter");
            customLogger.setUseParentHandlers(false); // Don't use parent handlers
            customLogger.addHandler(consoleHandler);
            
            customLogger.info("This is a custom formatted message");
            customLogger.warning("Custom formatting applied!");
            
        } catch (Exception e) {
            System.err.println("Error with custom formatting: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // 5. Exception logging
    public static void demonstrateExceptionLogging() {
        System.out.println("5. Exception Logging:");
        System.out.println("--------------------");
        
        try {
            // Simulate an exception
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            // Log the exception with full stack trace
            logger.log(Level.SEVERE, "Mathematical error occurred", e);
            
            // Alternative: Log with custom message
            logger.severe("Division by zero error: " + e.getMessage());
        }
        
        // Logging method entry and exit (useful for debugging)
        logger.entering("main", "demonstrateExceptionLogging");
        // ... method body ...
        logger.exiting("main", "demonstrateExceptionLogging");
        
        System.out.println();
    }
    
    // Helper method for supplier demonstration
    private static String performExpensiveOperation() {
        // Simulate expensive operation
        try {
            Thread.sleep(1); // Small delay
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "Operation completed at " + LocalDateTime.now();
    }
    
    // Static block to configure logging levels
    static {
        // Set the logging level to show all messages
        Logger rootLogger = Logger.getLogger("");
        rootLogger.setLevel(Level.FINEST);
        
        // Configure console handler to show all levels
        for (Handler handler : rootLogger.getHandlers()) {
            handler.setLevel(Level.FINEST);
        }
    }
}