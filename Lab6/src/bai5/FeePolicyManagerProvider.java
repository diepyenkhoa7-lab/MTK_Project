package bai5;

public final class FeePolicyManagerProvider implements FeePolicyProvider {
    @Override public FeePolicy currentPolicy() {
        return FeePolicyManager.INSTANCE.getCurrentPolicy();
    }
}
