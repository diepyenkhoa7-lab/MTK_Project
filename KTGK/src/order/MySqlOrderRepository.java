package order;

import java.math.BigDecimal;

public final class MySqlOrderRepository implements OrderRepository {
    @Override
    public void save(Order order, BigDecimal tax) {
        System.out.println("Lưu đơn " + order.getId() + " và thuế " + tax + " vào MySQL (adapter minh họa)");
    }
}
