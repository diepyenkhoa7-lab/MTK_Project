package order;

import java.math.BigDecimal;

public interface OrderRepository {
    void save(Order order, BigDecimal tax);
}
