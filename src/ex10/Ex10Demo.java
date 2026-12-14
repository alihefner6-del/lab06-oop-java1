package ex10;

import java.util.ArrayList;
import java.util.List;

public class Ex10Demo {
    public static void main(String[] args) {
        List<User> users = new ArrayList<>();
        users.add(new Student("Ada", "S101"));
        users.add(new Teacher("Lin", "Computer Science"));
        users.add(new Administrator("Sam", "Admin-01"));

        for (User user : users) {
            System.out.println(user.getName() + " (" + user.role() + ")");

            Loggable logger = user;
            Notifiable notifier = user;

            if (user instanceof Student) {
                logger.log("checked grades");
                notifier.notify("exam tomorrow");
            } else if (user instanceof Teacher) {
                logger.log("submitted marks");
                notifier.notify("meeting at 15:00");
            } else if (user instanceof Administrator) {
                logger.log("updated roster");
                notifier.notify("system maintenance");
            }
        }
    }
}