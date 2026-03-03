package TicketBookingSystem;

public class UserThread extends Thread {

    private TicketBooking bookingSystem;
    private String userName;
    private int ticketsToBook;

    public UserThread(TicketBooking bookingSystem, String userName, int ticketsToBook) {
        this.bookingSystem = bookingSystem;
        this.userName = userName;
        this.ticketsToBook = ticketsToBook;
    }

    @Override
    public void run() { 
        bookingSystem.bookTicket(userName, ticketsToBook);
    }
}