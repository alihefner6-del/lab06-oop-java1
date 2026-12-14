package ex07;

public class Bus extends Transport {
    private static final double FLAT_FARE = 1.50;

    public Bus(String name) {
        super(name);
    }

    @Override
    public double fare(double distanceKm) {
        return FLAT_FARE;
    }
}