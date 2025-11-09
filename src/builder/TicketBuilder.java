package builder;

import factory.Ticket;
import factory.TicketFactory;
import strategy.EconomyPricingStrategy;
import strategy.PricingStrategy;

public class TicketBuilder {

    private Ticket ticket;
    private PricingStrategy pricingStrategy = new EconomyPricingStrategy();

    public TicketBuilder(String type, String details) {
        this.ticket = TicketFactory.createTicket(type, details);
        if (this.ticket == null) {
            throw new RuntimeException("Could not create base ticket.");
        }
    }

    public TicketBuilder selectSeat(String seatDetails) {
        System.out.println("Building: Selected place/seat: " + seatDetails);
        return this;
    }

    public TicketBuilder addInsurance() {
        System.out.println("Building: Added travel insurance (will be wrapped by Decorator later)");
        return this;
    }

    public TicketBuilder applyDiscount() {
        System.out.println("Building: Applied seasonal discount.");
        return this;
    }

    public TicketBuilder setPricingStrategy(PricingStrategy strategy) {
        this.pricingStrategy = strategy;
        System.out.println("Building: Set pricing strategy to: " + strategy.getClass().getSimpleName());
        return this;
    }

    public Ticket build() {
        System.out.println("Building: Finalizing base ticket construction.");
        return this.ticket;
    }
}
