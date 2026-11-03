package cinema;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Map;

public final class DynamicPricingPolicy implements PricingPolicy {
    private final Map<SeatCategory, BigDecimal> basePrices;
    private final BigDecimal peakMultiplier;
    private final LocalTime peakStart;
    private final LocalTime peakEnd;

    public DynamicPricingPolicy(Map<SeatCategory, BigDecimal> basePrices,
                                BigDecimal peakMultiplier, LocalTime peakStart, LocalTime peakEnd) {
        this.basePrices = Map.copyOf(basePrices);
        this.peakMultiplier = peakMultiplier;
        this.peakStart = peakStart;
        this.peakEnd = peakEnd;
    }

    @Override
    public BigDecimal calculatePrice(Seat seat, LocalDateTime showTime) {
        BigDecimal base = basePrices.get(seat.getCategory());
        if (base == null) throw new IllegalArgumentException("No price configured for " + seat.getCategory());
        LocalTime time = showTime.toLocalTime();
        boolean peak = !time.isBefore(peakStart) && time.isBefore(peakEnd);
        return peak ? base.multiply(peakMultiplier) : base;
    }
}
