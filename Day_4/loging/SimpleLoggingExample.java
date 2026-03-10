package Logging;
import java.util.logging.*;

/**
 * Simple Logging Examples - Most Common Patterns
 * Use this for everyday logging in your applications
 */
public class SimpleLoggingExample {
    // Best Practice: Create one logger per class
    private static final Logger logger = Logger.getLogger(SimpleLoggingExample.class.getName());
    
    public static void main(String[] args) {
        System.out.println("=== Simple Logging Patterns ===\n");
        
        // 1. Basic logging - most common usage
        basicLogging();
        
        // 2. Logging in methods
        String result = processUser("Alice", 25);
        logger.info("Processing completed: " + result);
        
        // 3. Conditional logging (performance optimization)
        conditionalLogging();
    }
    
    public static void basicLogging() {
        // INFO: General application flow
        logger.info("Application started");
        logger.info("Processing user data...");
        
        // WARNING: Something unusual but not an error
        logger.warning("User password expired, using default settings");
        
        // SEVERE: Serious problems
        logger.severe("Database connection failed!");
        
        System.out.println("Basic logging completed\n");
    }
    
    public static String processUser(String name, int age) {
        // Log method entry (useful for debugging)
        logger.fine("Entering processUser with name=" + name + ", age=" + age);
        
        try {
            // Simulate some processing
            if (age < 0) {
                logger.warning("Invalid age provided: " + age + " for user: " + name);
                return "Invalid user data";
            }
            
            if (age >= 65) {
                logger.info("Senior citizen processing for: " + name);
            }
            
            String result = "Processed user: " + name + " (age: " + age + ")";
            logger.info("User processing successful: " + name);
            return result;
            
        } catch (Exception e) {
            // Always log exceptions with full stack trace
            logger.log(Level.SEVERE, "Error processing user: " + name, e);
            return "Error occurred";
        } finally {
            // Log method exit
            logger.fine("Exiting processUser for: " + name);
        }
    }
    
    public static void conditionalLogging() {
        // For expensive log message creation, use conditional logging
        if (logger.isLoggable(Level.FINE)) {
            String expensiveData = performExpensiveCalculation();
            logger.fine("Debug info: " + expensiveData);
        }
        
        // Or use supplier (Java 8+) - even better!
        logger.fine(() -> "Expensive calculation: " + performExpensiveCalculation());
        
        System.out.println("Conditional logging completed\n");
    }
    
    private static String performExpensiveCalculation() {
        // Simulate expensive operation
        return "Complex calculation result: " + System.currentTimeMillis();
    }
}

/**
 * LOGGING BEST PRACTICES:
 * 
 * 1. Use appropriate log levels:
 *    - SEVERE: Errors that might cause the application to terminate
 *    - WARNING: Potential problems that don't prevent operation
 *    - INFO: General information about application flow
 *    - FINE/FINER/FINEST: Debug information (usually disabled in production)
 * 
 * 2. Include context in messages:
 *    - Bad:  logger.info("Processing started");
 *    - Good: logger.info("Processing started for user: " + userId);
 * 
 * 3. Use parameterized logging for performance:
 *    - logger.log(Level.INFO, "User {0} logged in at {1}", new Object[]{username, timestamp});
 * 
 * 4. Always log exceptions with stack traces:
 *    - logger.log(Level.SEVERE, "Database error", exception);
 * 
 * 5. Don't log sensitive information:
 *    - Passwords, credit cards, personal data
 * 
 * 6. Use suppliers for expensive message creation:
 *    - logger.fine(() -> "Debug: " + expensiveMethod());
 */