package ex02;

public class DuckSimulator {
    public static void main(String[] args) {
        runDemo();
    }

    public static void runDemo() {
        System.out.println("=== Demo Strategy Pattern: Duck ===");
        ModelDuck modelDuck = new ModelDuck();
        modelDuck.display();
        modelDuck.performQuack();
        modelDuck.performFly();

        System.out.println("ModelDuck được gắn thêm động cơ tên lửa:");
        modelDuck.setFlyBehavior(new FlyRocketPowered());
        modelDuck.performFly();
    }
}
