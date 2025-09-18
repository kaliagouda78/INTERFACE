package notification_system;

public class PushNotifier implements Notifier {

    @Override
    public void send(String message) {
        System.out.println("Sending Push Notification: " + message);
        logNotification(message);
    }
}
