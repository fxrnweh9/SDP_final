package facade;

import builder.TicketBuilder;
import decorator.BaggageDecorator;
import decorator.InsuranceDecorator;
import decorator.VIPDecorator;
import factory.Ticket;
import observer.TicketObserver;
import observer.TicketSubject;
import strategy.PricingStrategy;

public class BookingFacade {
    private TicketSubject ticketNotifier = new TicketSubject();

    public void registerObserver(TicketObserver observer) {
        ticketNotifier.attach(observer);
    }


    public Ticket createComplexTicket(String type, String details, boolean withInsurance, boolean withVIP, PricingStrategy strategy) {
        System.out.println("\n--- Starting New Booking via Facade ---");

        TicketBuilder builder = new TicketBuilder(type, details);
        builder.setPricingStrategy(strategy);

        Ticket finalTicket = builder.build();

        if (withInsurance) {
            finalTicket = new InsuranceDecorator(finalTicket);
        }
        if (withVIP) {
            finalTicket = new VIPDecorator(finalTicket);
        }
        if (type.toUpperCase().equals("PLANE")) {
            finalTicket = new BaggageDecorator(finalTicket);
        }

        System.out.println("Complex Ticket created: " + finalTicket.getDescription() +
                ", Final Price: $" + finalTicket.getPrice());
        System.out.println("--- Booking Finished ---\n");

        return finalTicket;
    }

    public void notifyPriceChange(String message, double newPrice) {
        System.out.println("\n*** FACADE: Price/Status Change Alert ***");
        ticketNotifier.notifyObservers("ALERT: " + message + " New Price: $" + newPrice);
        System.out.println("******************************************\n");
    }

    public void cancelTicket(Ticket ticket) {
        System.out.println("\n--- Cancelling Ticket via Facade ---");
        ticket.cancel();
        System.out.println("--- Cancellation Finished ---");
    }
}
