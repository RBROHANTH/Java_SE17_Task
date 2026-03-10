package Record;

// Flight ticket implementation
public final class FlightTicket extends Ticket {
    private final String flightNumber;
    private final String airline;
    
    public FlightTicket(String ticketId, PassengerRecord passenger, double price, String flightNumber, String airline) {
        super(ticketId, passenger, price);
        this.flightNumber = flightNumber;
        this.airline = airline;
    }
    
    @Override
    public String getTicketType() {
        return "Flight Ticket";
    }
    
    @Override
    public void bookTicket() {
        System.out.println("Flight ticket booked for " + getPassenger().name() + " on flight " + flightNumber + " with " + airline);
    }
    
    @Override
    public String getTicketDetails() {
        return String.format("%s - %s, Flight: %s, Airline: %s, Price: $%.2f", 
                getTicketType(), getPassenger().getPassengerInfo(), flightNumber, airline, getPrice());
    }
    
    public String getFlightNumber() {
        return flightNumber;
    }
    
    public String getAirline() {
        return airline;
    }
}