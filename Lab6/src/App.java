import bai1.AbstractFactoryDemo;
import bai2.FactoryMethodDemo;
import bai3.PrototypeDemo;
import bai4.BuilderDemo;
import bai5.SingletonDemo;

public class App {
    private App() { }

    public static void main(String[] args) {
        AbstractFactoryDemo.run();
        FactoryMethodDemo.run();
        PrototypeDemo.run();
        BuilderDemo.run();
        SingletonDemo.run();
    }
}
