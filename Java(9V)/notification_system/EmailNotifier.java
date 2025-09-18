package notification_system;

public class EmailNotifier implements Notifier {

    @Override
    public void send(String message) {
        System.out.println("Sending Email: " + message);
        logNotification(message);
    }
}
