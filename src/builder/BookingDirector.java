package builder;

import factory.Ticket;

public class BookingDirector {

    public Ticket constructPremiumPlaneTicket(TicketBuilder builder) {
        return builder.selectSeat("A1-Window")
                .addInsurance()
                .build();
    }

    public Ticket constructBasicBusTicket(TicketBuilder builder) {
        return builder.selectSeat("Last Row")
                .applyDiscount()
                .build();
    }
}
