package Baitapvandung;

public class CancelledState implements OrderState {
    @Override
    public void payOrder(Order order) {
        System.out.println("Lỗi: Đơn hàng đã bị hủy, không thể thanh toán!");
    }

    @Override
    public void cancelOrder(Order order) {
        System.out.println("Lỗi: Đơn hàng đã bị hủy rồi!");
    }

    @Override
    public void shipOrder(Order order) {
        System.out.println("Lỗi: Đơn hàng đã bị hủy, không thể giao hàng!");
    }
}
