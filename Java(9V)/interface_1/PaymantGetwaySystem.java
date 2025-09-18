package interface_1;
import java.util.Scanner;
interface Payment {
    double PLATFORM_FEE = 2.5;  
    double TAX_RATE = 18.0;     
    void processPayment(double amount);
    default void generateInvoice(String transactionId, double amount) {
        double finalAmount = applyPlatformFee(amount);
        System.out.println("\n========= INVOICE =========");
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Base Amount   : " + amount);
        System.out.println("Platform Fee  : " + PLATFORM_FEE + "%");
        System.out.println("Tax           : " + TAX_RATE + "%");
        System.out.println("Final Amount  : " + finalAmount);
        System.out.println("===========================\n");
    }
    static String generateTransactionId() {
        return "TXN" + System.currentTimeMillis();
    }
    private double applyPlatformFee(double amount) {
        double withFee = amount + (amount * PLATFORM_FEE / 100);
        double withTax = withFee + (withFee * TAX_RATE / 100);
        return withTax;
    }
}
class CreditCardPayment implements Payment {
    @Override
    public void processPayment(double amount) {
        String txnId = Payment.generateTransactionId();
        System.out.println("Processing Credit Card Payment of " + amount);
        generateInvoice(txnId, amount);
    }
}

class UpiPayment implements Payment {
    @Override
    public void processPayment(double amount) {
        String txnId = Payment.generateTransactionId();
        System.out.println("Processing UPI Payment of " + amount);
        generateInvoice(txnId, amount);
    }
}

class WalletPayment implements Payment {
    @Override
    public void processPayment(double amount) {
        String txnId = Payment.generateTransactionId();
        System.out.println("Processing Wallet Payment of " + amount);
        generateInvoice(txnId, amount);
    }
}
public class PaymantGetwaySystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("=== Welcome to Payment Gateway ===");
        System.out.println("Choose Payment Method:");
        System.out.println("1. Credit Card");
        System.out.println("2. UPI");
        System.out.println("3. Wallet");
        int choice = sc.nextInt();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        Payment payment = null;

        switch (choice) {
            case 1:
                payment = new CreditCardPayment();
                break;
            case 2:
                payment = new UpiPayment();
                break;
            case 3:
                payment = new WalletPayment();
                break;
            default:
                System.out.println("Invalid choice!");
                System.exit(0);
        }

        payment.processPayment(amount);

        sc.close();
    }
}

