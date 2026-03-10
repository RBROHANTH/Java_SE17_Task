// Basic Interface Example - Vehicle Management System

// 1. Basic Interface Definition
interface Vehicle {
    // Abstract methods (implicitly public and abstract)
    void start();
    void stop();
    int getMaxSpeed();
    
    // Default method (Java 8+)
    default void displayInfo() {
        System.out.println("This is a vehicle with max speed: " + getMaxSpeed() + " km/h");
    }
    
    // Static method (Java 8+)
    static void compareVehicles(Vehicle v1, Vehicle v2) {
        System.out.println("Vehicle 1 max speed: " + v1.getMaxSpeed());
        System.out.println("Vehicle 2 max speed: " + v2.getMaxSpeed());
        System.out.println("Faster vehicle has max speed: " + Math.max(v1.getMaxSpeed(), v2.getMaxSpeed()));
    }
}

// 2. Additional Interface for Multiple Inheritance
interface Maintainable {
    void performMaintenance();
    
    default int getMaintenanceInterval() {
        return 6; // months
    }
}

// 3. Interface Inheritance
interface ElectricVehicle extends Vehicle {
    void chargeBattery();
    int getBatteryLevel();
}