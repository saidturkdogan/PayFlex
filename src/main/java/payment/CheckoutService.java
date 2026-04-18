package payment;

public final class CheckoutService {

    private final PaymentMethodRegistry registry;

    public CheckoutService(PaymentMethodRegistry registry) {
        this.registry = registry;
    }

    public PaymentResult pay(String methodId, PaymentRequest request) {
        PaymentMethod method = registry.find(methodId)
                .orElseThrow(() -> new IllegalArgumentException("Unknown payment method: " + methodId));
        return method.pay(request);
    }
}
