package bai1;

public class SmartHomeDeviceFactory implements DeviceFactory {
    @Override public Sensor createSensor() { return new TemperatureSensor(); }
    @Override public Controller createController() { return new LightController(); }

    private static class TemperatureSensor implements Sensor {
        @Override public String read() { return "Nhiệt độ: 27°C"; }
    }
    private static class LightController implements Controller {
        @Override public void execute() { System.out.println("Điều khiển đèn nhà thông minh."); }
    }
}
