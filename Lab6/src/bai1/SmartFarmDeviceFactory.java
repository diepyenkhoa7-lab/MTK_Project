package bai1;

public class SmartFarmDeviceFactory implements DeviceFactory {
    @Override public Sensor createSensor() { return new SoilMoistureSensor(); }
    @Override public Controller createController() { return new PumpController(); }

    private static class SoilMoistureSensor implements Sensor {
        @Override public String read() { return "Độ ẩm đất: 42%"; }
    }
    private static class PumpController implements Controller {
        @Override public void execute() { System.out.println("Điều khiển máy bơm nông nghiệp."); }
    }
}
