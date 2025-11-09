package factory;

// Factory pattern: Product interface

public interface Ticket {
    void book();
    void cancel();
    double getPrice();
    String getDescription();
}
