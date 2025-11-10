package decorator;

import factory.Ticket;

// Concrete Decorator
public class BaggageDecorator extends TicketDecorator{

    // Constructor that wraps a component
    public BaggageDecorator(Ticket ticket) {
        super(ticket); // Calls parent constructor to wrap component
        this.addedCost = 30.0; // Adds specific state
    }

    @Override
    public String getDescription() {
        return wrappedTicket.getDescription() + ", with Extra Baggage (+$" + addedCost + ")"; // Modifies behavior
    }

    @Override
    public double getPrice() {
        return wrappedTicket.getPrice() + addedCost; // Adds additional cost
    }
}