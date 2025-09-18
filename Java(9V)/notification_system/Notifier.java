package notification_system;
public interface Notifier {

    void send(String message);

    default void logNotification(String message) {
        String log = formatLog(message);
        System.out.println(log);
    }

    public static String getTimestamp() {
        return "" + System.currentTimeMillis();
    }

    private String formatLog(String message) {
        return "[LOG - " + getTimestamp() + "] " + message;
    }
}
