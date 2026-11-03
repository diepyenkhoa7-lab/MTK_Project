package bai1;

import java.util.Objects;

public class OrderCheckoutService {
    private final PaymentProcessor paymentProcessor;

    public OrderCheckoutService(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = Objects.requireNonNull(
                paymentProcessor, "paymentProcessor must not be null");
    }

    public boolean checkout(double orderTotal) {
        return paymentProcessor.processPayment(orderTotal);
    }
}
