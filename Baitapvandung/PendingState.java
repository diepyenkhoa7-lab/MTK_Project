package Baitapvandung;

public class PendingState implements OrderState {
    @Override
    public void payOrder(Order order) {
        System.out.println("Thanh toán thành công! Chuyển trạng thái sang Đã thanh toán (PaidState).");
        order.setState(new PaidState());
    }

    @Override
    public void cancelOrder(Order order) {
        System.out.println("Hủy đơn hàng thành công! Chuyển trạng thái sang Đã hủy (CancelledState).");
        order.setState(new CancelledState());
    }

    @Override
    public void shipOrder(Order order) {
        System.out.println("Lỗi: Đơn hàng chưa được thanh toán, không thể giao hàng!");
    }
}
