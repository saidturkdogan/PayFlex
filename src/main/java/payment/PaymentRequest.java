package payment;

import java.math.BigDecimal;
import java.util.Objects;

public final class PaymentRequest {

    private final BigDecimal amount;
    private final String currency;
    private final String reference;

    public PaymentRequest(BigDecimal amount, String currency, String reference) {
        this.amount = Objects.requireNonNull(amount, "amount");
        this.currency = Objects.requireNonNull(currency, "currency");
        this.reference = reference != null ? reference : "";
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("amount must be positive");
        }
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getReference() {
        return reference;
    }
}
