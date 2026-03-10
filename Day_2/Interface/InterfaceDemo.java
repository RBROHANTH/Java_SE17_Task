// Interface Demo - Practical Examples of Interface Usage in Java

class InterfaceDemo {
    public static void main(String[] args) {
        System.out.println("=== JAVA INTERFACE BASICS TUTORIAL ===\n");
        
        // 1. BASIC INTERFACE IMPLEMENTATION
        System.out.println("1. Basic Interface Implementation:");
        System.out.println("----------------------------------");
        
        Car honda = new Car("Honda Civic", 180);
        honda.start();
        honda.displayInfo();        // Uses overridden method
        honda.stop();
        System.out.println();
        
        // 2. MULTIPLE INTERFACE IMPLEMENTATION
        System.out.println("2. Multiple Interface Implementation:");
        System.out.println("------------------------------------");
        
        Motorcycle yamaha = new Motorcycle("Yamaha", 200);
        yamaha.start();
        yamaha.displayInfo();       // Uses default method from Vehicle
        yamaha.performMaintenance(); // From Maintainable interface
        System.out.println("Maintenance interval: " + yamaha.getMaintenanceInterval() + " months");
        yamaha.stop();
        System.out.println();
        
        // 3. INTERFACE INHERITANCE
        System.out.println("3. Interface Inheritance:");
        System.out.println("-------------------------");
        
        Tesla modelS = new Tesla("Model S", 250);
        modelS.start();
        modelS.displayInfo();       // Custom implementation
        modelS.chargeBattery();     // ElectricVehicle specific method
        System.out.println("Battery Level: " + modelS.getBatteryLevel() + "%");
        modelS.performMaintenance(); // Maintainable interface
        modelS.stop();
        System.out.println();
        
        // 4. STATIC METHODS IN INTERFACES
        System.out.println("4. Static Methods in Interfaces:");
        System.out.println("--------------------------------");
        
        Vehicle.compareVehicles(honda, yamaha); // Static method call
        Vehicle.compareVehicles(yamaha, modelS);
        System.out.println();
        
        // 5. POLYMORPHISM WITH INTERFACES
        System.out.println("5. Polymorphism with Interfaces:");
        System.out.println("--------------------------------");
        
        Vehicle[] vehicles = {honda, yamaha, modelS};
        
        for (Vehicle vehicle : vehicles) {
            vehicle.start();           // Polymorphic behavior
            vehicle.displayInfo();     // Different implementations
            vehicle.stop();
            System.out.println("Max Speed: " + vehicle.getMaxSpeed() + " km/h");
            System.out.println("---");
        }
        
        // 6. INTERFACE AS TYPE
        System.out.println("6. Using Interface as Reference Type:");
        System.out.println("------------------------------------");
        
        Vehicle anyVehicle = new Car("BMW", 220);
        processVehicle(anyVehicle);
        
        anyVehicle = new Tesla("Model 3", 200);
        processVehicle(anyVehicle);
        
        // 7. CHECKING INTERFACE IMPLEMENTATION
        System.out.println("7. Checking Interface Implementation:");
        System.out.println("------------------------------------");
        
        checkMaintenanceNeeds(honda);
        checkMaintenanceNeeds(yamaha);  // Implements Maintainable
        checkMaintenanceNeeds(modelS);  // Implements Maintainable
        
        System.out.println("\n=== INTERFACE CONCEPTS SUMMARY ===");
        printInterfaceConcepts();
    }
    
    // Method accepting interface as parameter
    public static void processVehicle(Vehicle vehicle) {
        System.out.println("Processing vehicle...");
        vehicle.start();
        System.out.println("Vehicle max speed: " + vehicle.getMaxSpeed() + " km/h");
        vehicle.stop();
        System.out.println();
    }
    
    // Demonstration of instanceof with interfaces
    public static void checkMaintenanceNeeds(Vehicle vehicle) {
        if (vehicle instanceof Maintainable) {
            Maintainable maintainableVehicle = (Maintainable) vehicle;
            System.out.println("Vehicle supports maintenance");
            System.out.println("Maintenance interval: " + maintainableVehicle.getMaintenanceInterval() + " months");
        } else {
            System.out.println("Vehicle does not support maintenance interface");
        }
        System.out.println();
    }
    
    public static void printInterfaceConcepts() {
        System.out.println("KEY INTERFACE CONCEPTS:");
        System.out.println("• Interfaces define contracts (what classes must implement)");
        System.out.println("• All methods are implicitly public and abstract (unless default/static)");
        System.out.println("• Classes can implement multiple interfaces");
        System.out.println("• Interfaces support inheritance (extends)");
        System.out.println("• Default methods provide implementation in interface");
        System.out.println("• Static methods belong to interface, not implementations");
        System.out.println("• Interfaces enable polymorphism and loose coupling");
        System.out.println("• Use 'instanceof' to check interface implementation");
    }
}