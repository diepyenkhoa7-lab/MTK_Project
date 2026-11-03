package order;

public final class FastShipping implements ShippingStrategy {
    @Override
    public void arrangeDelivery(Order order) {
        System.out.println("Giao hàng nhanh GHN trong 24h: " + order.getId());
    }
}
