package payment;

public record PaymentResult(boolean success, String message, String transactionId) {

    public static PaymentResult ok(String message, String transactionId) {
        return new PaymentResult(true, message, transactionId);
    }

    public static PaymentResult fail(String message) {
        return new PaymentResult(false, message, null);
    }
}
