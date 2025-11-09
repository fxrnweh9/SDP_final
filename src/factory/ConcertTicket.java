package factory;

public class ConcertTicket implements Ticket{
    private String zone;
    private double basePrice = 120.0;

    public ConcertTicket(String zone) {
        this.zone = zone;
    }

    @Override
    public void book() {
        System.out.println("Concert Ticket booked: Zone " + zone + " for $" + getPrice());
    }

    @Override
    public void cancel() {
        System.out.println("Concert Ticket for zone " + zone + " cancelled.");
    }

    @Override
    public double getPrice() {
        return basePrice;
    }

    @Override
    public String getDescription() {
        return "Concert Ticket (Zone: " + zone + ")";
    }
}
