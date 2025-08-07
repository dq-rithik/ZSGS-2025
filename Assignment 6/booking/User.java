package booking;

import booking.Ticket;

public class User{
    private String name;
    private int age;

    public User(String name, int age){
        this.name = name;
        this.age = age;
    }

    public void bookTicket(int ticketId, String destination, double fare){
        System.out.println("Booking ticket for: " + name);
        Ticket ticket = new Ticket(ticketId, destination, fare);
        ticket.displayTicket();
    }
}
