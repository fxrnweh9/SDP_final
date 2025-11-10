package builder;

import factory.Ticket;
import factory.TicketFactory;
import strategy.EconomyPricingStrategy;
import strategy.PricingStrategy;

// BUILDER PATTERN: Concrete Builder

public class TicketBuilder {

    private Ticket ticket;
    private PricingStrategy pricingStrategy = new EconomyPricingStrategy();

    //Constructor that initializes the product
    public TicketBuilder(String type, String details) {
        this.ticket = TicketFactory.createTicket(type, details); // Uses FACTORY to create product
        if (this.ticket == null) {
            throw new RuntimeException("Could not create base ticket.");
        }
    }

    // Fluent interface method for step-by-step construction
    public TicketBuilder selectSeat(String seatDetails) {
        System.out.println("Building: Selected place/seat: " + seatDetails);
        return this; // Returns self for method chaining
    }

    // Fluent interface method for adding features
    public TicketBuilder addInsurance() {
        System.out.println("Building: Added travel insurance (will be wrapped by Decorator later)");
        return this; // Returns self for method chaining
    }

    // Fluent interface method for applying discounts
    public TicketBuilder applyDiscount() {
        System.out.println("Building: Applied seasonal discount.");
        return this; // Returns self for method chaining
    }

    // Fluent interface method for strategy configuration
    public TicketBuilder setPricingStrategy(PricingStrategy strategy) {
        this.pricingStrategy = strategy;
        System.out.println("Building: Set pricing strategy to: " + strategy.getClass().getSimpleName());
        return this; // BUILDER: Returns self for method chaining
    }

    // build() method that returns the final product
    public Ticket build() {
        System.out.println("Building: Finalizing base ticket construction.");
        return this.ticket; // BUILDER: Returns the constructed product
    }
}