package ex06;

import java.util.ArrayList;
import java.util.List;

public class Ex06Demo {
    public static void main(String[] args) {
        List<Notification> channels = new ArrayList<>();
        channels.add(new EmailNotification());
        channels.add(new SMSNotification());
        channels.add(new PushNotification());

        for (Notification channel : channels) {
            channel.sendMessage("Lab due Friday");
        }
    }
}