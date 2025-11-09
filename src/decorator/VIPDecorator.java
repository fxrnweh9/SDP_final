package decorator;

import factory.Ticket;

public class VIPDecorator extends TicketDecorator{

    public VIPDecorator(Ticket ticket) {
        super(ticket);
        this.addedCost = 50.0;
    }

    @Override
    public String getDescription() {
        return wrappedTicket.getDescription() + ", with VIP Access";
    }

    @Override
    public double getPrice() {
        return wrappedTicket.getPrice() + addedCost;
    }
}
