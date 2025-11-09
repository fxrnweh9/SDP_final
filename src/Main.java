import facade.BookingFacade;
import factory.Ticket;
import factory.TicketFactory;
import observer.UserObserver;
import strategy.PremiumPricingStrategy;

public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("Ticket Reservation System (6 Design Patterns)");
        System.out.println("==================================================");

        // OBSERVER SETUP
        System.out.println("\n[OBSERVER] Setting up user subscriptions...");
        BookingFacade facade = new BookingFacade();
        UserObserver user1 = new UserObserver("Alice");
        UserObserver user2 = new UserObserver("Bob");

        facade.registerObserver(user1);
        facade.registerObserver(user2);

        // FACADE & BUILDER & DECORATOR & STRATEGY
        System.out.println("\n[FACADE, BUILDER, DECORATOR, STRATEGY] Creating a complex Plane Ticket...");

        Ticket planeTicket = facade.createComplexTicket(
                "PLANE",
                "27C",
                true, // withInsurance
                true, // withVIP
                new PremiumPricingStrategy() // Strategy
        );

        planeTicket.book();

        System.out.println("\nDetails: " + planeTicket.getDescription());
        System.out.println("Calculated Price: $" + planeTicket.getPrice());

        // FACTORY
        System.out.println("\n[FACTORY] Simple Ticket creation...");
        Ticket concertTicket = TicketFactory.createTicket("CONCERT", "Standing Zone");

        System.out.println("Simple Ticket Price: $" + concertTicket.getPrice());
        concertTicket.book();

        // OBSERVER USAGE
        facade.notifyPriceChange("Plane Ticket (27C) price dropped!", 550.0);

        // FACADE & CANCELLATION
        facade.cancelTicket(planeTicket);
    }
}