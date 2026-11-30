// Q5 — Ticket Booking Exception
// Create a custom exception TicketNotAvailableException.
// Create a TicketBooking class with availableTickets = 50.
// Create a bookTicket() method.
// If requested tickets are greater than available tickets, throw the custom exception.
// Otherwise, deduct the tickets.
// Handle the exception using try-catch.

class TicketNotAvailableException extends Exception {
    public TicketNotAvailableException(String message) {
        super(message);
    }
}

public class TicketBookingException {
    static int availableTickets = 50;

    static int bookTicket(int tickets) throws TicketNotAvailableException {
        if (tickets <= 0) {
            throw new IllegalArgumentException("Tickets must be greater than 0");
        }

        if (tickets > availableTickets) {
            throw new TicketNotAvailableException("Please enter valid ticket numbers");
        }

        availableTickets -= tickets;
        System.out.println("Tickets Booked: " + tickets);
        return availableTickets;
    }

    public static void main(String[] args) {
        try {
            int remainingTickets = bookTicket(0);
            System.out.println("Remaining Tickets: " + remainingTickets);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception: " + e.getMessage());
        } catch (TicketNotAvailableException e) {
            System.out.println("Exception: " + e.getMessage());

        }
    }
}

/*
 * output when tickets = 20
 * Tickets Booked: 20
 * Remaining Tickets: 30
 * 
 * output when tickets = 55
 * Exception: Please enter valid ticket numbers
 * 
 * output when tickets = 0
 * Exception: Tickets must be greater than 0
 */