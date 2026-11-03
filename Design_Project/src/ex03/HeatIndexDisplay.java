package ex03;

public class HeatIndexDisplay implements Observer, DisplayElement {
    private float heatIndex;

    public HeatIndexDisplay(Subject weatherData) {
        weatherData.registerObserver(this);
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        heatIndex = computeHeatIndex(temperature, humidity);
        display();
    }

    private float computeHeatIndex(float temperature, float humidity) {
        float c1 = -42.379f;
        float c2 = 2.04901523f;
        float c3 = 10.14333127f;
        float c4 = -0.22475541f;
        float c5 = -0.00683783f;
        float c6 = -0.05481717f;
        float c7 = 0.00122874f;
        float c8 = 0.00085282f;
        float c9 = -0.00000199f;

        return c1 + c2 * temperature + c3 * humidity + c4 * temperature * humidity
                + c5 * temperature * temperature + c6 * humidity * humidity
                + c7 * temperature * temperature * humidity + c8 * temperature * humidity * humidity
                + c9 * temperature * temperature * humidity * humidity;
    }

    @Override
    public void display() {
        System.out.println("Heat index: " + heatIndex + "C");
    }
}
