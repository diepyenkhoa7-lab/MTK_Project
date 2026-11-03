package cinema;

import java.math.BigDecimal;

public interface PaymentGateway {
    PaymentResult pay(String reservationId, BigDecimal amount);
}
