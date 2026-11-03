package Baitapvandung;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== KHỞI TẠO ĐƠN HÀNG MỚI ===");
        Order order = new Order(); // Đơn hàng tự động ở trạng thái PendingState

        System.out.println("\n--- Thử nghiệm 1: Giao hàng khi chưa thanh toán ---");
        order.shipOrder(); // Sẽ báo lỗi vì đang PendingState

        System.out.println("\n--- Thử nghiệm 2: Thực hiện thanh toán ---");
        order.payOrder(); // Thành công -> chuyển sang PaidState

        System.out.println("\n--- Thử nghiệm 3: Thanh toán lại lần nữa ---");
        order.payOrder(); // Sẽ báo lỗi vì đã PaidState

        System.out.println("\n--- Thử nghiệm 4: Bắt đầu giao hàng ---");
        order.shipOrder(); // Thành công -> chuyển sang ShippingState

        System.out.println("\n--- Thử nghiệm 5: Thử hủy đơn khi đang giao hàng ---");
        order.cancelOrder(); // Sẽ báo lỗi vì đang ShippingState không được hủy
    }
}
