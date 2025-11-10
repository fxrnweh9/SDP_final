package decorator;

import factory.Ticket;

// Decorator pattern: Concrete Decorator
public class InsuranceDecorator extends TicketDecorator{

    // Constructor that wraps a component
    public InsuranceDecorator(Ticket ticket) {
        super(ticket); // Calls parent constructor to wrap component
        this.addedCost = 25.0; // Adds specific state
    }

    @Override
    public String getDescription() {
        return wrappedTicket.getDescription() + ", with Travel Insurance"; // Modifies behavior
    }

    @Override
    public double getPrice() {
        return wrappedTicket.getPrice() + addedCost; //  Adds additional cost
    }
}