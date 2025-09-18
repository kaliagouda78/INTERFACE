package notification_system;
import java.util.Scanner;

public class NotificationSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Notification System ===");
        System.out.println("Choose notification type:");
        System.out.println("1. Email");
        System.out.println("2. SMS");
        System.out.println("3. Push");
        System.out.println("4. Advanced Email (with Scheduling)");
        int choice = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        System.out.print("Enter your message: ");
        String message = sc.nextLine();

        Notifier notifier = null;

        switch (choice) {
            case 1:
                notifier = new EmailNotifier();
                break;
            case 2:
                notifier = new SMSNotifier();
                break;
            case 3:
                notifier = new PushNotifier();
                break;
            case 4:
                notifier = new AdvancedEmailNotifier();
                break;
            default:
                System.out.println("Invalid choice!");
                System.exit(0);
        }

        notifier.send(message);

        System.out.println("Notification sent at: " + Notifier.getTimestamp());

        if (notifier instanceof Schedulable schedulable) {
            System.out.println("Demonstrating scheduling...");
            schedulable.schedule(message, 5);
        }

        sc.close();
    }
}