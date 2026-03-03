package TicketBookingSystem;

public class TicketBooking {

    private int availableTickets;

    public TicketBooking(int totalTickets) {
        this.availableTickets = totalTickets;
    }

    public synchronized void bookTicket(String userName, int numberOfTickets) {

        System.out.println(userName + " is trying to book " + numberOfTickets + " ticket(s).");

        if (numberOfTickets <= availableTickets) {

            System.out.println("Booking successful for " + userName);
            availableTickets -= numberOfTickets;

            System.out.println("Tickets remaining: " + availableTickets);
        } else {
            System.out.println("Booking failed for " + userName + " (Not enough tickets)");
        }

        System.out.println("-----------------------------------");
    }
}