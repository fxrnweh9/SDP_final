package decorator;

import factory.Ticket;

public class InsuranceDecorator extends TicketDecorator{

    public InsuranceDecorator(Ticket ticket) {
        super(ticket);
        this.addedCost = 25.0;
    }

    @Override
    public String getDescription() {
        return wrappedTicket.getDescription() + ", with Travel Insurance";
    }

    @Override
    public double getPrice() {
        return wrappedTicket.getPrice() + addedCost;
    }
}
