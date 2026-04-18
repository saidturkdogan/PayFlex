package payment;

import java.math.BigDecimal;
import java.util.UUID;

public final class CreditCardPayment implements PaymentMethod {

    @Override
    public String getId() {
        return "CREDIT_CARD";
    }

    @Override
    public String getDisplayName() {
        return "Credit card";
    }

    @Override
    public PaymentResult pay(PaymentRequest request) {
        BigDecimal amount = request.getAmount();
        String tx = "CC-" + UUID.randomUUID().toString().substring(0, 8);
        return PaymentResult.ok(
                "Charged " + amount + " " + request.getCurrency() + " via credit card.",
                tx);
    }
}
