package Record;

import java.util.Random;

// Factory class for creating different types of tickets
public class TicketFactory {
    private static final Random random = new Random();
    
    // Factory method to create tickets based on type
    public static Ticket createTicket(String type, PassengerRecord passenger) {
        String ticketId = generateTicketId();
        
        return switch (type.toLowerCase()) {
            case "bus" -> new BusTicket(ticketId, passenger, 25.50, "BUS" + random.nextInt(100));
            case "train" -> new TrainTicket(ticketId, passenger, 75.00, "TR" + random.nextInt(1000), "Economy");
            case "flight" -> new FlightTicket(ticketId, passenger, 250.00, "FL" + random.nextInt(9999), "SkyAir");
            default -> throw new IllegalArgumentException("Unknown ticket type: " + type);
        };
    }
    
    // Overloaded method with custom parameters
    public static BusTicket createBusTicket(PassengerRecord passenger, String busNumber, double price) {
        return new BusTicket(generateTicketId(), passenger, price, busNumber);
    }
    
    public static TrainTicket createTrainTicket(PassengerRecord passenger, String trainNumber, String seatClass, double price) {
        return new TrainTicket(generateTicketId(), passenger, price, trainNumber, seatClass);
    }
    
    public static FlightTicket createFlightTicket(PassengerRecord passenger, String flightNumber, String airline, double price) {
        return new FlightTicket(generateTicketId(), passenger, price, flightNumber, airline);
    }
    
    // Helper method to generate unique ticket IDs
    private static String generateTicketId() {
        return "TKT" + System.currentTimeMillis() % 100000;
    }
    
    // Method to create passenger record
    public static PassengerRecord createPassenger(String name, int age, String destination) {
        return new PassengerRecord(name, age, destination);
    }
}