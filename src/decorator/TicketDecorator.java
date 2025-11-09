package decorator;

import factory.Ticket;

public class TicketDecorator implements Ticket {

    protected Ticket wrappedTicket;
    protected double addedCost;


    public TicketDecorator(Ticket ticket) {
        this.wrappedTicket = ticket;
    }

    @Override
    public void book() {
        wrappedTicket.book();
    }

    @Override
    public void cancel() {
        wrappedTicket.cancel();
    }

    @Override
    public double getPrice() {
        return wrappedTicket.getPrice() + addedCost;
    }

    @Override
    public String getDescription() {
        return "";
    }
}
