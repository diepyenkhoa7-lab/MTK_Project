package Baitapvandung;
public class PaidState implements OrderState {
    @Override
    public void payOrder(Order order) {
        System.out.println("Lỗi: Đơn hàng này đã được thanh toán trước đó!");
    }

    @Override
    public void cancelOrder(Order order) {
        System.out.println("Hủy đơn hàng thành công và sẽ hoàn tiền! Chuyển trạng thái sang Đã hủy (CancelledState).");
        order.setState(new CancelledState());
    }

    @Override
    public void shipOrder(Order order) {
        System.out.println("Bắt đầu giao hàng! Chuyển trạng thái sang Đang giao hàng (ShippingState).");
        order.setState(new ShippingState());
    }
}