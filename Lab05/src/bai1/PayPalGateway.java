package bai1;

public class PayPalGateway {
    public boolean sendPayment(double amount) {
        System.out.printf("PayPal: đã gửi thanh toán với số tiền %.2f.%n", amount);
        return true;
    }
}
