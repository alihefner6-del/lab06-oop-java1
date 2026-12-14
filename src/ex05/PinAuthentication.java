package ex05;

public class PinAuthentication implements Authentication {
    private final String expectedPin;

    public PinAuthentication(String expectedPin) {
        this.expectedPin = expectedPin;
    }

    @Override
    public boolean login(String credential) {
        return expectedPin.equals(credential);
    }
}