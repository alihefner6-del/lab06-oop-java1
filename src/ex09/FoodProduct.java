package ex09;

public class FoodProduct extends Product {
    // 10% discount on food items (price * 0.9)
    private static final double DISCOUNT_RATE = 0.10;

    public FoodProduct(String name, double price) {
        super(name, price);
    }

    @Override
    public double calculateFinalPrice() {
        return getPrice() * (1.0 - DISCOUNT_RATE);
    }
}