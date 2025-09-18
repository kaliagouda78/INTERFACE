package notification_system;


public class AdvancedEmailNotifier implements Notifier, Schedulable {

    @Override
    public void send(String message) {
        System.out.println("Sending Advanced Email: " + message);
        logNotification(message);
    }
}