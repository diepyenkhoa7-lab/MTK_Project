package bai1;

import java.util.Objects;

public class VNPayAdapter implements PaymentProcessor {
    private final VNPayGateway gateway;

    public VNPayAdapter(VNPayGateway gateway) {
        this.gateway = Objects.requireNonNull(gateway, "gateway must not be null");
    }

    @Override
    public boolean processPayment(double amount) {
        validateAmount(amount);
        return gateway.createPayment(amount);
    }

    private static void validateAmount(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be a positive finite number");
        }
    }
}
