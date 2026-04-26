package observer;

public class NotificationService implements Observer {
    private String name;

    public NotificationService(String name) {
        this.name = name;
    }

    public void update(String message) {
        System.out.println(name + " notified: " + message);
    }
}