// Advanced Interface Concepts - Functional Interfaces and Lambda Expressions

// Functional Interface (only one abstract method)
@FunctionalInterface
interface VehicleFilter {
    boolean test(Vehicle vehicle);
    
    // Default methods are allowed in functional interfaces
    default VehicleFilter and(VehicleFilter other) {
        return vehicle -> this.test(vehicle) && other.test(vehicle);
    }
}

// Another functional interface
@FunctionalInterface
interface VehicleProcessor {
    void process(Vehicle vehicle);
}

class AdvancedInterfaceDemo {
    public static void main(String[] args) {
        System.out.println("=== ADVANCED INTERFACE CONCEPTS ===\n");
        
        // Create some vehicles for testing
        Vehicle[] vehicles = {
            new Car("Honda", 180),
            new Car("Ferrari", 350),
            new Motorcycle("Harley", 160),
            new Tesla("Model S", 250)
        };
        
        // 1. FUNCTIONAL INTERFACES WITH LAMBDA EXPRESSIONS
        System.out.println("1. Functional Interfaces with Lambda:");
        System.out.println("------------------------------------");
        
        // Lambda expressions for filtering
        VehicleFilter fastVehicles = vehicle -> vehicle.getMaxSpeed() > 200;
        VehicleFilter electricVehicles = vehicle -> vehicle instanceof ElectricVehicle;
        
        System.out.println("Fast vehicles (>200 km/h):");
        filterAndDisplay(vehicles, fastVehicles);
        
        System.out.println("\nElectric vehicles:");
        filterAndDisplay(vehicles, electricVehicles);
        
        // Combining filters using default method
        System.out.println("\nFast AND Electric vehicles:");
        filterAndDisplay(vehicles, fastVehicles.and(electricVehicles));
        
        // 2. METHOD REFERENCES
        System.out.println("\n2. Method References:");
        System.out.println("--------------------");
        
        // Method reference to instance method
        VehicleProcessor startProcessor = Vehicle::start;
        VehicleProcessor stopProcessor = Vehicle::stop;
        
        System.out.println("Starting all vehicles:");
        processVehicles(vehicles, startProcessor);
        
        System.out.println("\nStopping all vehicles:");
        processVehicles(vehicles, stopProcessor);
        
        // 3. BUILT-IN FUNCTIONAL INTERFACES
        System.out.println("\n3. Built-in Functional Interfaces:");
        System.out.println("---------------------------------");
        
        java.util.function.Predicate<Vehicle> superFast = v -> v.getMaxSpeed() > 300;
        java.util.function.Function<Vehicle, String> getVehicleType = v -> v.getClass().getSimpleName();
        java.util.function.Consumer<Vehicle> displayInfo = Vehicle::displayInfo;
        
        System.out.println("Super fast vehicles (>300 km/h):");
        for (Vehicle vehicle : vehicles) {
            if (superFast.test(vehicle)) {
                System.out.println("Type: " + getVehicleType.apply(vehicle));
                displayInfo.accept(vehicle);
            }
        }
        
        // 4. INTERFACE DEFAULT METHOD CONFLICTS
        System.out.println("\n4. Default Method Resolution:");
        System.out.println("----------------------------");
        
        MultipleDefaults demo = new MultipleDefaults();
        demo.commonMethod(); // Shows how conflicts are resolved
        
        System.out.println("\n=== KEY TAKEAWAYS ===");
        printAdvancedConcepts();
    }
    
    // Helper method using functional interface
    public static void filterAndDisplay(Vehicle[] vehicles, VehicleFilter filter) {
        for (Vehicle vehicle : vehicles) {
            if (filter.test(vehicle)) {
                System.out.println("- " + vehicle.getClass().getSimpleName() + 
                                 " (Max Speed: " + vehicle.getMaxSpeed() + " km/h)");
            }
        }
    }
    
    // Helper method for processing vehicles
    public static void processVehicles(Vehicle[] vehicles, VehicleProcessor processor) {
        for (Vehicle vehicle : vehicles) {
            processor.process(vehicle);
        }
    }
    
    public static void printAdvancedConcepts() {
        System.out.println("ADVANCED INTERFACE FEATURES:");
        System.out.println("• @FunctionalInterface - interfaces with exactly one abstract method");
        System.out.println("• Lambda expressions work with functional interfaces");
        System.out.println("• Method references (::) provide concise way to refer to methods");
        System.out.println("• Built-in functional interfaces in java.util.function package");
        System.out.println("• Default method conflicts resolved by class implementation");
        System.out.println("• Functional interfaces enable functional programming in Java");
    }
}

// Demonstrating default method conflicts
interface InterfaceA {
    default void commonMethod() {
        System.out.println("Default method from InterfaceA");
    }
}

interface InterfaceB {
    default void commonMethod() {
        System.out.println("Default method from InterfaceB");
    }
}

// Must override to resolve conflict
class MultipleDefaults implements InterfaceA, InterfaceB {
    @Override
    public void commonMethod() {
        System.out.println("Overridden method in MultipleDefaults class");
        // Can call specific interface methods if needed:
        // InterfaceA.super.commonMethod();
        // InterfaceB.super.commonMethod();
    }
}