abstract class Ticket{
    protected String passengerName;

    public Ticket(String passengerName){
        this.passengerName = passengerName;
    }

    public abstract void bookTicket();
}

class BusTicket extends Ticket{
    public BusTicket(String passengerName){
        super(passengerName);
    }

    @Override
    public void bookTicket(){
        System.out.println("Booking Bus Ticket for " + passengerName);
        System.out.println("Seat assigned: Window Seat");
        System.out.println("Bus departure at 9:00 AM\n");
    }
}

class TrainTicket extends Ticket{
    public TrainTicket(String passengerName){
        super(passengerName);
    }

    @Override
    public void bookTicket(){
        System.out.println("Booking Train Ticket for " + passengerName);
        System.out.println("Coach: Sleeper Class");
        System.out.println("Train departure at 6:30 PM\n");
    }
}

class FlightTicket extends Ticket{
    public FlightTicket(String passengerName){
        super(passengerName);
    }

    @Override
    public void bookTicket(){
        System.out.println("Booking Flight Ticket for " + passengerName);
        System.out.println("Class: Economy");
        System.out.println("Flight departure at 11:45 AM\n");
    }
}

public class TicketBookingSystem{
    public static void main(String[] args){
        Ticket ticket1 = new BusTicket("Alice");
        Ticket ticket2 = new TrainTicket("Bob");
        Ticket ticket3 = new FlightTicket("Charlie");

        ticket1.bookTicket();
        ticket2.bookTicket();
        ticket3.bookTicket();
    }
}
