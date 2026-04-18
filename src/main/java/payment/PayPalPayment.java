package payment;

import java.math.BigDecimal;
import java.util.UUID;

public final class PayPalPayment implements PaymentMethod {

    @Override
    public String getId() {
        return "PAYPAL";
    }

    @Override
    public String getDisplayName() {
        return "PayPal";
    }

    @Override
    public PaymentResult pay(PaymentRequest request) {
        BigDecimal amount = request.getAmount();
        String tx = "PP-" + UUID.randomUUID().toString().substring(0, 8);
        return PaymentResult.ok(
                "Charged " + amount + " " + request.getCurrency() + " via PayPal.",
                tx);
    }
}
