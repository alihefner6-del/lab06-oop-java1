package ex06;

public class PushNotification implements Notification {

    @Override
    public void sendMessage(String message) {
        System.out.println("PUSH: " + message);
    }
}