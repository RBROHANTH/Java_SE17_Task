package Record;

// Client class to demonstrate usage of Record, Sealed classes, and Factory
public class Client {
    public static void main(String[] args) {
        System.out.println("=== Java 17 Record and Sealed Class Demo ===");
        
        // Create passenger records using the factory
        PassengerRecord passenger1 = TicketFactory.createPassenger("John Doe", 30, "New York");
        PassengerRecord passenger2 = TicketFactory.createPassenger("Jane Smith", 25, "Los Angeles");
        PassengerRecord passenger3 = TicketFactory.createPassenger("Bob Johnson", 35, "Chicago");
        
        System.out.println("\n=== Passenger Records Created ===");
        System.out.println(passenger1.getPassengerInfo());
        System.out.println(passenger2.getPassengerInfo());
        System.out.println(passenger3.getPassengerInfo());
        
        // Create different types of tickets using factory
        System.out.println("\n=== Creating Tickets using Factory ===");
        
        Ticket busTicket = TicketFactory.createTicket("bus", passenger1);
        Ticket trainTicket = TicketFactory.createTicket("train", passenger2);
        Ticket flightTicket = TicketFactory.createTicket("flight", passenger3);
        
        // Display ticket details
        System.out.println("\n=== Ticket Details ===");
        System.out.println(busTicket.getTicketDetails());
        System.out.println(trainTicket.getTicketDetails());
        System.out.println(flightTicket.getTicketDetails());
        
        // Book the tickets
        System.out.println("\n=== Booking Tickets ===");
        busTicket.bookTicket();
        trainTicket.bookTicket();
        flightTicket.bookTicket();
        
        // Create custom tickets with specific parameters
        System.out.println("\n=== Creating Custom Tickets ===");
        
        BusTicket customBus = TicketFactory.createBusTicket(passenger1, "EXPRESS-101", 30.00);
        TrainTicket customTrain = TicketFactory.createTrainTicket(passenger2, "RAJDHANI-12951", "AC-1", 120.00);
        FlightTicket customFlight = TicketFactory.createFlightTicket(passenger3, "AI-101", "Air India", 350.00);
        
        System.out.println(customBus.getTicketDetails());
        System.out.println(customTrain.getTicketDetails());
        System.out.println(customFlight.getTicketDetails());
        
        // Demonstrate sealed class pattern matching (Java 17 feature)
        System.out.println("\n=== Pattern Matching with Sealed Classes ===");
        demonstratePatternMatching(busTicket);
        demonstratePatternMatching(trainTicket);
        demonstratePatternMatching(flightTicket);
    }
    
    // Method to demonstrate pattern matching with sealed classes
    private static void demonstratePatternMatching(Ticket ticket) {
        String message = switch (ticket) {
            case BusTicket bus -> "Ground transportation: Bus " + bus.getBusNumber();
            case TrainTicket train -> "Rail transportation: Train " + train.getTrainNumber() + " (" + train.getSeatClass() + ")";
            case FlightTicket flight -> "Air transportation: Flight " + flight.getFlightNumber() + " by " + flight.getAirline();
        };
        System.out.println(message);
    }
}