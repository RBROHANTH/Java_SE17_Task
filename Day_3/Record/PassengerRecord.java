package Record;

// Record class for passenger details - Java 17 feature
public record PassengerRecord(String name, int age, String destination) {
    
    // Compact constructor for validation
    public PassengerRecord {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("Age must be between 0 and 150");
        }
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Destination cannot be null or empty");
        }
    }
    
    // Additional method for the record
    public String getPassengerInfo() {
        return String.format("Passenger: %s, Age: %d, Destination: %s", name, age, destination);
    }
}