package decorator;

import factory.Ticket;

//  Concrete Decorator
public class VIPDecorator extends TicketDecorator{

    //  Constructor that wraps a component
    public VIPDecorator(Ticket ticket) {
        super(ticket); // Calls parent constructor to wrap component
        this.addedCost = 50.0; //Adds specific state
    }

    @Override
    public String getDescription() {
        return wrappedTicket.getDescription() + ", with VIP Access"; // Modifies behavior
    }

    @Override
    public double getPrice() {
        return wrappedTicket.getPrice() + addedCost; // Adds additional cost
    }
}