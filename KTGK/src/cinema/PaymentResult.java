package cinema;

public record PaymentResult(boolean successful, String transactionId, String message) { }
