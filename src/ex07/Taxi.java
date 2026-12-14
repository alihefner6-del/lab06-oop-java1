package ex07;

public class Taxi extends Transport {
    private static final double BASE_FARE = 3.00;
    private static final double RATE_PER_KM = 1.20;

    public Taxi(String name) {
        super(name);
    }

    @Override
    public double fare(double distanceKm) {
        return BASE_FARE + RATE_PER_KM * distanceKm;
    }
}