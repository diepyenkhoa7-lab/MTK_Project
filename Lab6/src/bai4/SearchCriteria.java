package bai4;

import java.util.Objects;

public final class SearchCriteria {
    private final String location;
    private final Long minPrice;
    private final Long maxPrice;
    private final Integer minArea;
    private final Integer bedrooms;
    private final String propertyType;
    private final Boolean hasParking;
    private final Boolean nearPublicTransport;

    private SearchCriteria(Builder b) {
        location = b.location;
        minPrice = b.minPrice;
        maxPrice = b.maxPrice;
        minArea = b.minArea;
        bedrooms = b.bedrooms;
        propertyType = b.propertyType;
        hasParking = b.hasParking;
        nearPublicTransport = b.nearPublicTransport;
    }

    public static Builder builder() { return new Builder(); }
    public String getLocation() { return location; }
    public Long getMinPrice() { return minPrice; }
    public Long getMaxPrice() { return maxPrice; }
    public Integer getMinArea() { return minArea; }
    public Integer getBedrooms() { return bedrooms; }
    public String getPropertyType() { return propertyType; }
    public Boolean hasParking() { return hasParking; }
    public Boolean nearPublicTransport() { return nearPublicTransport; }

    @Override public String toString() {
        return "SearchCriteria{location='" + location + "', minPrice=" + minPrice
                + ", maxPrice=" + maxPrice + ", minArea=" + minArea
                + ", bedrooms=" + bedrooms + ", propertyType='" + propertyType
                + "', hasParking=" + hasParking
                + ", nearPublicTransport=" + nearPublicTransport + "}";
    }

    public static final class Builder {
        private String location;
        private Long minPrice;
        private Long maxPrice;
        private Integer minArea;
        private Integer bedrooms;
        private String propertyType;
        private Boolean hasParking;
        private Boolean nearPublicTransport;

        public Builder location(String v) { location = v; return this; }
        public Builder minPrice(Long v) { minPrice = v; return this; }
        public Builder maxPrice(Long v) { maxPrice = v; return this; }
        public Builder minArea(Integer v) { minArea = v; return this; }
        public Builder bedrooms(Integer v) { bedrooms = v; return this; }
        public Builder propertyType(String v) { propertyType = v; return this; }
        public Builder hasParking(Boolean v) { hasParking = v; return this; }
        public Builder nearPublicTransport(Boolean v) { nearPublicTransport = v; return this; }

        public SearchCriteria build() {
            if (location == null || location.isBlank()) {
                throw new IllegalStateException("Khu vực không được để trống.");
            }
            if (minPrice != null && maxPrice != null && minPrice > maxPrice) {
                throw new IllegalStateException("Giá tối thiểu không được lớn hơn giá tối đa.");
            }
            if (minArea != null && minArea <= 0) {
                throw new IllegalStateException("Diện tích tối thiểu phải lớn hơn 0.");
            }
            if (bedrooms != null && bedrooms < 0) {
                throw new IllegalStateException("Số phòng ngủ không được âm.");
            }
            Objects.requireNonNull(location);
            return new SearchCriteria(this);
        }
    }
}
