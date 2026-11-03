package cinema;

import java.math.BigDecimal;
import java.util.UUID;

public final class VnPayGateway implements PaymentGateway {
    @Override
    public PaymentResult pay(String reservationId, BigDecimal amount) {
        return new PaymentResult(true, "VNPAY-" + UUID.randomUUID(), "VNPay payment simulated");
    }
}
