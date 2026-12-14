package ex07;

public abstract class Transport {
    private final String name;

    public Transport(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double fare(double distanceKm);
}