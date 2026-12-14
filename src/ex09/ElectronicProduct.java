package ex09;

public class ElectronicProduct extends Product {
    // 15% tax on electronics (price * 1.15)
    private static final double TAX_RATE = 0.15;

    public ElectronicProduct(String name, double price) {
        super(name, price);
    }

    @Override
    public double calculateFinalPrice() {
        return getPrice() * (1.0 + TAX_RATE);
    }
}