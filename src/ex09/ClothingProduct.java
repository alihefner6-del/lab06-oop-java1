package ex09;

public class ClothingProduct extends Product {
    // 20% seasonal discount on clothing (price * 0.8)
    private static final double SEASONAL_DISCOUNT = 0.20;

    public ClothingProduct(String name, double price) {
        super(name, price);
    }

    @Override
    public double calculateFinalPrice() {
        return getPrice() * (1.0 - SEASONAL_DISCOUNT);
    }
}