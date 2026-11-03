package Baitapvandung;

public class ShippingState implements OrderState {
    @Override
    public void payOrder(Order order) {
        System.out.println("Lỗi: Đơn hàng đang được giao, không thể thanh toán lại!");
    }

    @Override
    public void cancelOrder(Order order) {
        System.out.println("Lỗi: Đơn hàng đã chuyển sang giao hàng, không được phép hủy!");
    }

    @Override
    public void shipOrder(Order order) {
        System.out.println("Lỗi: Đơn hàng đang trong quá trình vận chuyển rồi!");
    }
}
