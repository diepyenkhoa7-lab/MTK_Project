import bai1.PaymentDemo;
import bai2.FileSystemDemo;
import bai3.DocumentDemo;

public class App {
    public static void main(String[] args) {
        System.out.println("===== Bài 1: Adapter - Payment =====");
        PaymentDemo.runDemo();
        System.out.println();

        System.out.println("===== Bài 2: Composite - File system =====");
        FileSystemDemo.runDemo();
        System.out.println();

        System.out.println("===== Bài 3: Proxy - Document =====");
        DocumentDemo.runDemo();
    }
}
