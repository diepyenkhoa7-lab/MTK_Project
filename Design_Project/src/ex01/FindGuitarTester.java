package ex01;

import java.util.List;

public class FindGuitarTester {
    public static void main(String[] args) {
        runDemo();
    }

    public static void runDemo() {
        Inventory inventory = new Inventory();

        inventory.addGuitar("11277", 3999.95,
                new GuitarSpec(Builder.FENDER, "Stratocaster", Type.ELECTRIC, Wood.ALDER, Wood.MAPLE));
        inventory.addGuitar("V95693", 1499.95,
                new GuitarSpec(Builder.FENDER, "Telecaster", Type.ELECTRIC, Wood.ALDER, Wood.MAPLE));
        inventory.addGuitar("V9512", 1549.95,
                new GuitarSpec(Builder.GIBSON, "Les Paul", Type.ELECTRIC, Wood.MAHOGANY, Wood.MAHOGANY));
        inventory.addGuitar("S1234", 1700.00,
                new GuitarSpec(Builder.MARTIN, "D-28", Type.ACOUSTIC, Wood.MAHOGANY, Wood.CEDAR));

        GuitarSpec whatErinLikes = new GuitarSpec(Builder.FENDER, "Stratocaster", Type.ELECTRIC, Wood.ALDER, Wood.MAPLE);
        List<Guitar> matches = inventory.search(whatErinLikes);

        System.out.println("Kết quả tìm kiếm đàn Guitar phù hợp:");
        if (matches.isEmpty()) {
            System.out.println("Không tìm thấy đàn nào phù hợp.");
        } else {
            for (Guitar guitar : matches) {
                System.out.println("- Serial: " + guitar.getSerialNumber()
                        + ", Price: $" + guitar.getPrice()
                        + ", Spec: " + guitar.getSpec().getBuilder() + " "
                        + guitar.getSpec().getModel());
            }
        }
    }
}
