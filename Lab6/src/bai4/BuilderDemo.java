package bai4;

public final class BuilderDemo {
    private BuilderDemo() { }

    public static void run() {
        System.out.println("=== Bài 4: Builder ===");
        SearchCriteria criteria = SearchCriteria.builder()
                .location("Thu Duc")
                .minPrice(2_000_000_000L)
                .maxPrice(5_000_000_000L)
                .minArea(60)
                .bedrooms(2)
                .propertyType("APARTMENT")
                .hasParking(true)
                .nearPublicTransport(true)
                .build();
        System.out.println(criteria);
    }
}
