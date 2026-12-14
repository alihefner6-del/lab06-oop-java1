package ex05;

public class BiometricAuthentication implements Authentication {
    // Succeeds when credential equals "fingerprint-ok"
    private static final String VALID_TOKEN = "fingerprint-ok";

    @Override
    public boolean login(String credential) {
        return VALID_TOKEN.equals(credential);
    }
}