package bai1;

public class IotSimulator {
    private final Sensor sensor;
    private final Controller controller;

    public IotSimulator(DeviceFactory factory) {
        this.sensor = factory.createSensor();
        this.controller = factory.createController();
    }

    public void run() {
        System.out.println(sensor.read());
        controller.execute();
    }
}
