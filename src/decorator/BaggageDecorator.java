package decorator;

import factory.Ticket;

public class BaggageDecorator extends TicketDecorator{

    public BaggageDecorator(Ticket ticket) {
        super(ticket);
        this.addedCost = 30.0;
    }

    @Override
    public String getDescription() {
        return wrappedTicket.getDescription() + ", with Extra Baggage (+$" + addedCost + ")";
    }

    @Override
    public double getPrice() {
        return wrappedTicket.getPrice() + addedCost;
    }
}
