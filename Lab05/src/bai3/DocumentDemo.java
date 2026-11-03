package bai3;

import java.util.concurrent.atomic.AtomicInteger;

public class DocumentDemo {
    private DocumentDemo() {
    }

    public static void main(String[] args) {
        runDemo();
    }

    public static void runDemo() {
        AtomicInteger loadCount = new AtomicInteger();
        DocumentProxy document = new DocumentProxy("Báo cáo thiết kế", () -> {
            loadCount.incrementAndGet();
            return "Nội dung báo cáo được tải khi người dùng truy cập tài liệu.";
        });

        System.out.println("Tiêu đề: " + document.getTitle());
        System.out.println("Đã tải nội dung chưa? " + document.isLoaded());
        document.display();
        System.out.println("Đã tải nội dung chưa? " + document.isLoaded());
        System.out.println("Số lần tải nội dung: " + loadCount.get());
    }
}
