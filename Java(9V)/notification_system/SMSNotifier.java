package notification_system;

public class SMSNotifier implements Notifier {

    @Override
    public void send(String message) {
        System.out.println("Sending SMS: " + message);
        logNotification(message);
    }
}
