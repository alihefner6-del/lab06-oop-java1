package ex07;

public class Train extends Transport {
    private static final double BASE_FARE = 2.00;
    private static final double RATE_PER_KM = 0.25;

    public Train(String name) {
        super(name);
    }

    @Override
    public double fare(double distanceKm) {
        return BASE_FARE + RATE_PER_KM * distanceKm;
    }
}