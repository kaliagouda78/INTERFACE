package notification_system;

public interface Schedulable {
    default void schedule(String message, int delay) {
        System.out.println("Scheduled notification: \"" + message + "\" will be sent after " + delay + " seconds...");
        if (this instanceof Notifier notifier) {
            notifier.send(message);
        }
    }
}
