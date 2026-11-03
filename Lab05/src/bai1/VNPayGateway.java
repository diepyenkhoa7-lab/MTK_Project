package bai1;

public class VNPayGateway {
    public boolean createPayment(double amount) {
        System.out.printf("VNPay: đã tạo giao dịch với số tiền %.2f.%n", amount);
        return true;
    }
}
