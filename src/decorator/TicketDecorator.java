package decorator;

import factory.Ticket;

// Decorator pattern: Base Decorator class that implements Component interface
public class TicketDecorator implements Ticket {

    protected Ticket wrappedTicket; //  Reference to wrapped component
    protected double addedCost; // Additional state/behavior

    // Constructor that wraps a component
    public TicketDecorator(Ticket ticket) {
        this.wrappedTicket = ticket; // Stores reference to wrapped object
    }

    @Override
    public void book() {
        wrappedTicket.book(); // Delegates to wrapped component
    }

    @Override
    public void cancel() {
        wrappedTicket.cancel(); // Delegates to wrapped component
    }

    @Override
    public double getPrice() {
        return wrappedTicket.getPrice() + addedCost; //  Adds additional behavior
    }

    @Override
    public String getDescription() {
        return ""; //  To be overridden by concrete decorators
    }
}