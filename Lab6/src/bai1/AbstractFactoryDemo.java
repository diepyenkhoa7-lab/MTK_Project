package bai1;

public final class AbstractFactoryDemo {
    private AbstractFactoryDemo() { }

    public static void run() {
        System.out.println("=== Bài 1: Abstract Factory ===");
        new IotSimulator(new SmartHomeDeviceFactory()).run();
        new IotSimulator(new SmartFarmDeviceFactory()).run();
    }
}
