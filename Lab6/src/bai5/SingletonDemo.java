package bai5;

import java.math.BigDecimal;

public final class SingletonDemo {
    private SingletonDemo() { }

    public static void run() {
        System.out.println("=== Bài 5: Singleton ===");
        FeePolicyManager manager = FeePolicyManager.INSTANCE;
        System.out.println("Chính sách hiện hành: " + manager.getCurrentPolicy());
        manager.updatePolicy(new FeePolicy("v2", new BigDecimal("0.03"), 150_000L, true));
        FeePolicyProvider provider = new FeePolicyManagerProvider();
        System.out.println("Phiên bản sau cập nhật: " + provider.currentPolicy().getVersion());
    }
}
