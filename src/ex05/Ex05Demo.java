package ex05;

public class Ex05Demo {
    public static void main(String[] args) {
        Authentication passwordAuth = new PasswordAuthentication("s3cr3t");
        Authentication pinAuth = new PinAuthentication("1234");
        Authentication biometricAuth = new BiometricAuthentication();

        System.out.println("password: " + (passwordAuth.login("s3cr3t") ? "login ok" : "login failed"));
        System.out.println("password: " + (passwordAuth.login("wrong") ? "login ok" : "login failed"));
        System.out.println("pin: " + (pinAuth.login("1234") ? "login ok" : "login failed"));
        System.out.println("biometric: " + (biometricAuth.login("fingerprint-ok") ? "login ok" : "login failed"));
    }
}