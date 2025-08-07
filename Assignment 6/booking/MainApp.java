package booking;

import booking.User;

public class MainApp{
    public static void main(String[] args){
        User user1 = new User("Karthik", 23);
        user1.bookTicket(1001, "Coimbatore", 500.00);
    }
}
