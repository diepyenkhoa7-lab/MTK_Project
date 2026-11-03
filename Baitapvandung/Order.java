package Baitapvandung;
public class Order {
    private OrderState currentState;

    public Order() {
        // Mặc định đơn hàng mới tạo sẽ ở trạng thái PendingState
        this.currentState = new PendingState();
    }

    public void setState(OrderState state) {
        this.currentState = state;
    }

    public OrderState getState() {
        return currentState;
    }

    // Ủy quyền các hành động cho currentState xử lý
    public void payOrder() {
        currentState.payOrder(this);
    }

    public void cancelOrder() {
        currentState.cancelOrder(this);
    }

    public void shipOrder() {
        currentState.shipOrder(this);
    }
}