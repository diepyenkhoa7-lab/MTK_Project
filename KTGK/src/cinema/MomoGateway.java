package cinema;

import java.math.BigDecimal;
import java.util.UUID;

public final class MomoGateway implements PaymentGateway {
    @Override
    public PaymentResult pay(String reservationId, BigDecimal amount) {
        return new PaymentResult(true, "MOMO-" + UUID.randomUUID(), "Momo payment simulated");
    }
}
