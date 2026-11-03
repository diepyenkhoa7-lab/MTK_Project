package bai1;

import java.util.Objects;

public class PayPalAdapter implements PaymentProcessor {
    private final PayPalGateway gateway;

    public PayPalAdapter(PayPalGateway gateway) {
        this.gateway = Objects.requireNonNull(gateway, "gateway must not be null");
    }

    @Override
    public boolean processPayment(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be a positive finite number");
        }
        return gateway.sendPayment(amount);
    }
}
