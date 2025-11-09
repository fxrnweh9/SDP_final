package factory;

public class TicketFactory {

    public static Ticket createTicket(String type, String details) {
        switch (type.toUpperCase()) {
            case "PLANE":
                return new PlaneTicket(details); // details is seat number
            case "CONCERT":
                return new ConcertTicket(details); // details is zone
            case "BUS":
                try {
                    return new BusTicket(Integer.parseInt(details)); // details is coach number
                } catch (NumberFormatException e) {
                    System.err.println("Invalid coach number for Bus Ticket.");
                    return null;
                }
            default:
                throw new IllegalArgumentException("Unknown ticket type: " + type);
        }
    }
}
