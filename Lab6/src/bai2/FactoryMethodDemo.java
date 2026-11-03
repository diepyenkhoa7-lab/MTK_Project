package bai2;

public final class FactoryMethodDemo {
    private FactoryMethodDemo() { }

    public static void run() {
        System.out.println("=== Bài 2: Factory Method ===");
        System.out.println(new CsvProcessor().process("name,city\nAn,Hồ Chí Minh"));
        System.out.println(new JsonProcessor().process("{\"name\":\"An\"}"));
        System.out.println(new XmlProcessor().process("<person><name>An</name></person>"));
    }
}
