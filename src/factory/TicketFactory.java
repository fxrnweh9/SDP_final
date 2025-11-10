package factory;

// FACTORY PATTERN: Factory Class
public class TicketFactory {

    // FACTORY PATTERN: Factory Method that creates Concrete Products
    public static Ticket createTicket(String type, String details) {
        switch (type.toUpperCase()) {
            case "PLANE":
                return new PlaneTicket(details); // Concrete Product
            case "CONCERT":
                return new ConcertTicket(details); // Concrete Product
            case "BUS":
                try {
                    return new BusTicket(Integer.parseInt(details)); // Concrete Product
                } catch (NumberFormatException e) {
                    System.err.println("Invalid coach number for Bus Ticket.");
                    return null;
                }
            default:
                throw new IllegalArgumentException("Unknown ticket type: " + type);
        }
    }
}