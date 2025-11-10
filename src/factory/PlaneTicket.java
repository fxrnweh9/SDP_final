package factory;

// Concrete Product
public class PlaneTicket implements Ticket{

    private String seat;
    private double basePrice = 500.0;

    public PlaneTicket(String seat) {
        this.seat = seat;
    }

    @Override
    public void book() {
        System.out.println("Plane Ticket booked: Seat " + seat + " for $" + getPrice());
    }

    @Override
    public void cancel() {
        System.out.println("Plane Ticket for seat " + seat + " cancelled.");
    }

    @Override
    public double getPrice() {
        return basePrice;    }

    @Override
    public String getDescription() {
        return "Plane Ticket to somewhere nice (Seat: " + seat + ")";    }
}
