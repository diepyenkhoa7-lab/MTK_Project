package order;

public final class OrderProcessor {
    private final OrderRepository repository;
    private final NotificationSender notifications;
    private final ShippingStrategy shipping;
    private final TaxCalculator taxCalculator;

    public OrderProcessor(OrderRepository repository,
                          NotificationSender notifications,
                          ShippingStrategy shipping,
                          TaxCalculator taxCalculator) {
        this.repository = repository;
        this.notifications = notifications;
        this.shipping = shipping;
        this.taxCalculator = taxCalculator;
    }

    public void process(Order order) {
        repository.save(order, taxCalculator.calculate(order.getAmount()));
        shipping.arrangeDelivery(order);
        notifications.sendOrderReminder(order);
    }
}
