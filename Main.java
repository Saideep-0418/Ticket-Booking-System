package TicketBookingSystem;

public class Main {

    public static void main(String[] args) {

        TicketBooking bookingSystem = new TicketBooking(10);

        UserThread user1 = new UserThread(bookingSystem, "Saideep", 7);
        UserThread user2 = new UserThread(bookingSystem, "Vishal", 2);
        UserThread user3 = new UserThread(bookingSystem, "Sanjeeva", 3);

        user1.start();
        user2.start();
        user3.start();
    }
}