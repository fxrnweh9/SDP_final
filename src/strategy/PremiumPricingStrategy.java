package strategy;

public class PremiumPricingStrategy implements PricingStrategy{

    @Override
    public double calculatePrice(double basePrice) {
        return basePrice * 1.5; // 50% premium
    }

    @Override
    public String getName() {
        return "Premium";
    }
}
