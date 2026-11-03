package order;

import java.math.BigDecimal;
import java.util.Objects;

public final class Order {
    private final String id;
    private final BigDecimal amount;

    public Order(String id, BigDecimal amount) {
        this.id = Objects.requireNonNull(id, "id");
        this.amount = Objects.requireNonNull(amount, "amount");
        if (amount.signum() < 0) throw new IllegalArgumentException("amount must be non-negative");
    }

    public String getId() { return id; }
    public BigDecimal getAmount() { return amount; }
}
