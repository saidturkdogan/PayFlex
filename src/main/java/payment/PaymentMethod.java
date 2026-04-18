package payment;

public interface PaymentMethod {

    String getId();

    String getDisplayName();

    PaymentResult pay(PaymentRequest request);
}
