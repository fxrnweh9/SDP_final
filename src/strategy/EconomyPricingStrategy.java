package strategy;

public class EconomyPricingStrategy implements PricingStrategy{
    @Override
    public double calculatePrice(double basePrice) {
        return basePrice; // No change
    }

    @Override
    public String getName() {
        return "Economy";
    }
}
