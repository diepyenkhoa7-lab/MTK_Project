package Baitapvandung;

public interface OrderState {
    void payOrder(Order order);
    void cancelOrder(Order order);
    void shipOrder(Order order);
}