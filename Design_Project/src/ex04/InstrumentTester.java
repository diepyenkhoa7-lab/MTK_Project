package ex04;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InstrumentTester {
    public static void main(String[] args) {
        runDemo();
    }

    public static void runDemo() {
        System.out.println("=== Demo Instrument Spec with Map ===");
        InstrumentInventory inventory = new InstrumentInventory();

        Map<String, Object> mandolinProperties = new HashMap<>();
        mandolinProperties.put("builder", "MARTIN");
        mandolinProperties.put("model", "A-Style");
        mandolinProperties.put("type", "MANDOLIN");
        mandolinProperties.put("style", "A");
        inventory.addInstrument(new Mandolin("M-100", 1499.00, new InstrumentSpec(mandolinProperties)));

        Map<String, Object> banjoProperties = new HashMap<>();
        banjoProperties.put("builder", "GIBSON");
        banjoProperties.put("model", "TB-3");
        banjoProperties.put("type", "BANJO");
        banjoProperties.put("style", "Open Back");
        inventory.addInstrument(new Banjo("B-200", 1299.00, new InstrumentSpec(banjoProperties)));

        Map<String, Object> searchSpec = new HashMap<>();
        searchSpec.put("builder", "MARTIN");
        searchSpec.put("type", "MANDOLIN");

        List<Instrument> matches = inventory.search(new InstrumentSpec(searchSpec));
        System.out.println("Kết quả tìm kiếm nhạc cụ:");
        for (Instrument instrument : matches) {
            System.out.println("- " + instrument.getClass().getSimpleName()
                    + " / serial: " + instrument.getSerialNumber()
                    + " / price: $" + instrument.getPrice());
        }
    }
}
