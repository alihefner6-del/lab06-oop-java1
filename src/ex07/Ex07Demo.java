package ex07;

import java.util.ArrayList;
import java.util.List;

public class Ex07Demo {
    public static void main(String[] args) {
        double distanceKm = 10.0;

        List<Transport> transports = new ArrayList<>();
        transports.add(new Bus("City Bus 42"));
        transports.add(new Train("Regional Express"));
        transports.add(new Taxi("Yellow Cab"));

        for (Transport transport : transports) {
            System.out.printf("%s: %.2f for %.1f km%n",
                    transport.getName(), transport.fare(distanceKm), distanceKm);
        }
    }
}