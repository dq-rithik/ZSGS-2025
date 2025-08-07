public abstract class Ticket{
    double fare;
    String from;
    String destination;
    static int idCounter = 1;
    int ticketId;

    public Ticket(double fare, String from, String destination){
        this.fare = fare;
        this.from = from;
        this.destination = destination;
        this.ticketId = idCounter++;
    }

    public abstract void bookTicket();

    public static void main(String[] args){
        Ticket bus = new BusTicket(200, "Tenkasi", "Madurai");
        Ticket train = new TrainTicket(400, "Tirunelveli", "Chennai");
        Ticket flight = new FlightTicket(2000, "Tuticorin", "Chennai");

        bus.bookTicket();
        train.bookTicket();
        flight.bookTicket();
    }
}

class BusTicket extends Ticket{
    public BusTicket(double fare, String from, String destination){
        super(fare, from, destination);
    }

    @Override
    public void bookTicket(){
        System.out.println("Ticket ID: " + ticketId + " | Bus Ticket booked from " + from + " to " + destination + ". Fare: Rs." + fare);
    }
}

class TrainTicket extends Ticket{
    public TrainTicket(double fare, String from, String destination){
        super(fare, from, destination);
    }

    @Override
    public void bookTicket(){
        System.out.println("Ticket ID: " + ticketId + " | Train Ticket booked from " + from + " to " + destination + ". Fare: Rs." + fare);
    }
}

class FlightTicket extends Ticket{
    public FlightTicket(double fare, String from, String destination){
        super(fare, from, destination);
    }

    @Override
    public void bookTicket(){
        System.out.println("Ticket ID: " + ticketId + " | Flight Ticket booked from " + from + " to " + destination + ". Fare: Rs." + fare);
    }
}
