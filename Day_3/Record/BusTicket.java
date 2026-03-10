package Record;

// Bus ticket implementation
public final class BusTicket extends Ticket {
    private final String busNumber;
    
    public BusTicket(String ticketId, PassengerRecord passenger, double price, String busNumber) {
        super(ticketId, passenger, price);
        this.busNumber = busNumber;
    }
    
    @Override
    public String getTicketType() {
        return "Bus Ticket";
    }
    
    @Override
    public void bookTicket() {
        System.out.println("Bus ticket booked for " + getPassenger().name() + " on bus " + busNumber);
    }
    
    @Override
    public String getTicketDetails() {
        return String.format("%s - %s, Bus: %s, Price: $%.2f", 
                getTicketType(), getPassenger().getPassengerInfo(), busNumber, getPrice());
    }
    
    public String getBusNumber() {
        return busNumber;
    }
}