package Record;

// Train ticket implementation
public final class TrainTicket extends Ticket {
    private final String trainNumber;
    private final String seatClass;
    
    public TrainTicket(String ticketId, PassengerRecord passenger, double price, String trainNumber, String seatClass) {
        super(ticketId, passenger, price);
        this.trainNumber = trainNumber;
        this.seatClass = seatClass;
    }
    
    @Override
    public String getTicketType() {
        return "Train Ticket";
    }
    
    @Override
    public void bookTicket() {
        System.out.println("Train ticket booked for " + getPassenger().name() + " on train " + trainNumber + " in " + seatClass + " class");
    }
    
    @Override
    public String getTicketDetails() {
        return String.format("%s - %s, Train: %s, Class: %s, Price: $%.2f", 
                getTicketType(), getPassenger().getPassengerInfo(), trainNumber, seatClass, getPrice());
    }
    
    public String getTrainNumber() {
        return trainNumber;
    }
    
    public String getSeatClass() {
        return seatClass;
    }
}