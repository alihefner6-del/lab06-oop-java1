package ex05;

public class PasswordAuthentication implements Authentication {
    private final String expectedPassword;

    public PasswordAuthentication(String expectedPassword) {
        this.expectedPassword = expectedPassword;
    }

    @Override
    public boolean login(String credential) {
        return expectedPassword.equals(credential);
    }
}