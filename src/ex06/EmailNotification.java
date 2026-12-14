package ex06;

public class EmailNotification implements Notification {

    @Override
    public void sendMessage(String message) {
        System.out.println("EMAIL: " + message);
    }
}