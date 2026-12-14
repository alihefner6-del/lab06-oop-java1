package ex10;

public abstract class User implements Loggable, Notifiable {
    private final String name;

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract String role();

    @Override
    public void log(String event) {
        System.out.println("log: " + name + " " + event);
    }

    @Override
    public void notify(String message) {
        System.out.println("notify: " + name + ": " + message);
    }
}