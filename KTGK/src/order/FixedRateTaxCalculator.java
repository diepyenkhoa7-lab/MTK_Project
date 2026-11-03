package order;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class FixedRateTaxCalculator implements TaxCalculator {
    private static final BigDecimal RATE = new BigDecimal("0.10");

    @Override
    public BigDecimal calculate(BigDecimal amount) {
        return amount.multiply(RATE).setScale(2, RoundingMode.HALF_UP);
    }
}
