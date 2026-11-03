package ex03;

public class WeatherStation {
    public static void main(String[] args) {
        runDemo();
    }

    public static void runDemo() {
        System.out.println("=== Demo Observer Pattern: Weather Station ===");
        WeatherData weatherData = new WeatherData();

        CurrentConditionsDisplay currentConditionsDisplay = new CurrentConditionsDisplay(weatherData);
        HeatIndexDisplay heatIndexDisplay = new HeatIndexDisplay(weatherData);

        weatherData.setMeasurements(80, 65, 30.4f);
        weatherData.setMeasurements(82, 70, 29.2f);
    }
}
