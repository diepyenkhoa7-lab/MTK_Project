package cinema;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface PricingPolicy {
    BigDecimal calculatePrice(Seat seat, LocalDateTime showTime);
}
