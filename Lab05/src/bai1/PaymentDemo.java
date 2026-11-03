package bai1;

public class PaymentDemo {
    private PaymentDemo() {
    }

    public static void main(String[] args) {
        runDemo();
    }

    public static void runDemo() {
        OrderCheckoutService vnPayCheckout =
                new OrderCheckoutService(new VNPayAdapter(new VNPayGateway()));
        OrderCheckoutService payPalCheckout =
                new OrderCheckoutService(new PayPalAdapter(new PayPalGateway()));

        System.out.println("Thanh toán đơn hàng qua VNPay:");
        vnPayCheckout.checkout(250000);

        System.out.println("Thanh toán đơn hàng qua PayPal:");
        payPalCheckout.checkout(49.99);
    }
}
