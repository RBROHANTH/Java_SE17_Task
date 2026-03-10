// Implementation Classes demonstrating Interface usage

// 1. Single Interface Implementation
class Car implements Vehicle {
    private String model;
    private int maxSpeed;
    private boolean isRunning;
    
    public Car(String model, int maxSpeed) {
        this.model = model;
        this.maxSpeed = maxSpeed;
        this.isRunning = false;
    }
    
    // Must implement all abstract methods from Vehicle interface
    @Override
    public void start() {
        isRunning = true;
        System.out.println(model + " car started!");
    }
    
    @Override
    public void stop() {
        isRunning = false;
        System.out.println(model + " car stopped!");
    }
    
    @Override
    public int getMaxSpeed() {
        return maxSpeed;
    }
    
    // Can override default method if needed
    @Override
    public void displayInfo() {
        System.out.println("Car Model: " + model + " | Max Speed: " + maxSpeed + " km/h | Running: " + isRunning);
    }
}

// 2. Multiple Interface Implementation
class Motorcycle implements Vehicle, Maintainable {
    private String brand;
    private int maxSpeed;
    private boolean isRunning;
    private int lastMaintenanceMonth;
    
    public Motorcycle(String brand, int maxSpeed) {
        this.brand = brand;
        this.maxSpeed = maxSpeed;
        this.isRunning = false;
        this.lastMaintenanceMonth = 0;
    }
    
    // Vehicle interface methods
    @Override
    public void start() {
        isRunning = true;
        System.out.println(brand + " motorcycle started with a roar!");
    }
    
    @Override
    public void stop() {
        isRunning = false;
        System.out.println(brand + " motorcycle stopped");
    }
    
    @Override
    public int getMaxSpeed() {
        return maxSpeed;
    }
    
    // Maintainable interface methods
    @Override
    public void performMaintenance() {
        lastMaintenanceMonth = getCurrentMonth(); // simulated
        System.out.println(brand + " motorcycle maintenance completed!");
    }
    
    private int getCurrentMonth() {
        return 12; // simulated current month
    }
    
    public boolean needsMaintenance() {
        return (getCurrentMonth() - lastMaintenanceMonth) >= getMaintenanceInterval();
    }
}

// 3. Interface Inheritance Implementation
class Tesla implements ElectricVehicle, Maintainable {
    private String model;
    private int maxSpeed;
    private boolean isRunning;
    private int batteryLevel;
    
    public Tesla(String model, int maxSpeed) {
        this.model = model;
        this.maxSpeed = maxSpeed;
        this.isRunning = false;
        this.batteryLevel = 100;
    }
    
    // Vehicle interface methods
    @Override
    public void start() {
        if (batteryLevel > 10) {
            isRunning = true;
            System.out.println("Tesla " + model + " started silently!");
        } else {
            System.out.println("Cannot start - battery too low!");
        }
    }
    
    @Override
    public void stop() {
        isRunning = false;
        System.out.println("Tesla " + model + " stopped");
    }
    
    @Override
    public int getMaxSpeed() {
        return maxSpeed;
    }
    
    // ElectricVehicle interface methods
    @Override
    public void chargeBattery() {
        batteryLevel = 100;
        System.out.println("Tesla " + model + " battery fully charged!");
    }
    
    @Override
    public int getBatteryLevel() {
        return batteryLevel;
    }
    
    // Maintainable interface method
    @Override
    public void performMaintenance() {
        System.out.println("Tesla " + model + " software updated and maintenance completed!");
    }
    
    @Override
    public void displayInfo() {
        System.out.println("Tesla Model: " + model + " | Max Speed: " + maxSpeed + 
                         " km/h | Battery: " + batteryLevel + "% | Running: " + isRunning);
    }
}