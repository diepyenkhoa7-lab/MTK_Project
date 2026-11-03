import ex01.FindGuitarTester;
import ex02.DuckSimulator;
import ex03.WeatherStation;
import ex04.InstrumentTester;

public class App {
    public static void main(String[] args) {
        System.out.println("===== EX01: Rick's Guitar =====");
        FindGuitarTester.runDemo();
        System.out.println();

        System.out.println("===== EX02: Duck =====");
        DuckSimulator.runDemo();
        System.out.println();

        System.out.println("===== EX03: Observer =====");
        WeatherStation.runDemo();
        System.out.println();

        System.out.println("===== EX04: Instrument Inventory =====");
        InstrumentTester.runDemo();
    }
}
