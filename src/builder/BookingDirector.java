package builder;

import factory.Ticket;

// Builder pattern: Director class that defines construction sequences
public class BookingDirector {

    // Director method that defines premium construction sequence
    public Ticket constructPremiumPlaneTicket(TicketBuilder builder) {
        return builder.selectSeat("A1-Window")
                .addInsurance()
                .build(); // Uses fluent interface to construct complex object
    }

    // Director method that defines basic construction sequence
    public Ticket constructBasicBusTicket(TicketBuilder builder) {
        return builder.selectSeat("Last Row")
                .applyDiscount()
                .build(); // Uses fluent interface to construct complex object
    }
}