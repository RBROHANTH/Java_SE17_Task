package Record;

// Sealed class for ticket types - Java 17 feature
public sealed abstract class Ticket permits BusTicket, TrainTicket, FlightTicket {
    private final String ticketId;
    private final PassengerRecord passenger;
    private final double price;
    
    public Ticket(String ticketId, PassengerRecord passenger, double price) {
        this.ticketId = ticketId;
        this.passenger = passenger;
        this.price = price;
    }
    
    public String getTicketId() {
        return ticketId;
    }
    
    public PassengerRecord getPassenger() {
        return passenger;
    }
    
    public double getPrice() {
        return price;
    }
    
    public abstract String getTicketType();
    public abstract void bookTicket();
    public abstract String getTicketDetails();
}