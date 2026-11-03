package bai5;

import java.math.BigDecimal;
import java.util.Objects;

public final class FeePolicy {
    private final String version;
    private final BigDecimal serviceRate;
    private final long freeThreshold;
    private final boolean enabled;

    public FeePolicy(String version, BigDecimal serviceRate, long freeThreshold, boolean enabled) {
        this.version = Objects.requireNonNull(version, "version");
        this.serviceRate = Objects.requireNonNull(serviceRate, "serviceRate");
        if (serviceRate.signum() < 0 || freeThreshold < 0) {
            throw new IllegalArgumentException("Tỷ lệ phí và ngưỡng miễn phí phải không âm.");
        }
        this.freeThreshold = freeThreshold;
        this.enabled = enabled;
    }

    public String getVersion() { return version; }
    public BigDecimal getServiceRate() { return serviceRate; }
    public long getFreeThreshold() { return freeThreshold; }
    public boolean isEnabled() { return enabled; }

    @Override public String toString() {
        return "FeePolicy{version='" + version + "', serviceRate=" + serviceRate
                + ", freeThreshold=" + freeThreshold + ", enabled=" + enabled + "}";
    }
}
