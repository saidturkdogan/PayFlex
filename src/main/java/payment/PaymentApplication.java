package payment;

import java.math.BigDecimal;
import java.util.Scanner;

public final class PaymentApplication {

    public static void main(String[] args) {
        PaymentMethodRegistry registry = new PaymentMethodRegistry();
        registry.register(new CreditCardPayment());
        registry.register(new PayPalPayment());

        CheckoutService checkout = new CheckoutService(registry);

        System.out.println("--- Payment ---");
        for (PaymentMethod m : registry.all()) {
            System.out.println("  " + m.getId() + " - " + m.getDisplayName());
        }

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Method ID (e.g. CREDIT_CARD or PAYPAL): ");
            String methodId = scanner.nextLine().trim().toUpperCase();

            System.out.print("Amount (e.g. 99.90): ");
            BigDecimal amount = new BigDecimal(scanner.nextLine().trim());

            PaymentRequest request = new PaymentRequest(amount, "TRY", "DEMO-ORDER-1");
            PaymentResult result = checkout.pay(methodId, request);

            if (result.success()) {
                System.out.println("Success: " + result.message());
                System.out.println("Transaction ID: " + result.transactionId());
            } else {
                System.out.println("Failed: " + result.message());
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }
}
