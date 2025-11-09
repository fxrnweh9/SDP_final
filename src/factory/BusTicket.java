package factory;

public class BusTicket implements Ticket{

    private int coachNumber;
    private double basePrice = 45.0;

    public BusTicket(int coachNumber) {
        this.coachNumber = coachNumber;
    }

    @Override
    public void book() {
        System.out.println("Bus Ticket booked: Coach #" + coachNumber + " for $" + getPrice());
    }

    @Override
    public void cancel() {
        System.out.println("Bus Ticket for Coach #" + coachNumber + " cancelled.");
    }

    @Override
    public double getPrice() {
        return basePrice;
    }

    @Override
    public String getDescription() {
        return "Bus Ticket (Coach: " + coachNumber + ")";
    }
}
