package bai5;

import java.math.BigDecimal;
import java.util.Objects;

public enum FeePolicyManager {
    INSTANCE;

    private volatile FeePolicy currentPolicy =
            new FeePolicy("v1", new BigDecimal("0.025"), 100_000L, true);

    public FeePolicy getCurrentPolicy() {
        return currentPolicy;
    }

    public String getPolicyVersion() {
        return currentPolicy.getVersion();
    }

    public synchronized void updatePolicy(FeePolicy newPolicy) {
        currentPolicy = Objects.requireNonNull(newPolicy, "newPolicy");
    }
}
