package order;

public final class ExpressShipping implements ShippingStrategy {
    @Override
    public void arrangeDelivery(Order order) {
        System.out.println("Giao hàng hỏa tốc Grab: " + order.getId());
    }
}
