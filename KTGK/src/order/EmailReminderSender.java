package order;

public final class EmailReminderSender implements NotificationSender {
    @Override
    public void sendOrderReminder(Order order) {
        System.out.println("Gửi email nhắc nhở cho đơn " + order.getId());
    }
}
