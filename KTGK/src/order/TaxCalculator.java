package order;

import java.math.BigDecimal;

public interface TaxCalculator {
    BigDecimal calculate(BigDecimal amount);
}
