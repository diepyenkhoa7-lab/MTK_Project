package ex04;

import java.util.HashMap;
import java.util.Map;

public class InstrumentSpec {
    private final Map<String, Object> properties;

    public InstrumentSpec(Map<String, Object> properties) {
        this.properties = new HashMap<>();
        if (properties != null) {
            this.properties.putAll(properties);
        }
    }

    public Object getProperty(String key) {
        return properties.get(key);
    }

    public Map<String, Object> getProperties() {
        return new HashMap<>(properties);
    }

    public boolean matches(InstrumentSpec otherSpec) {
        if (otherSpec == null) {
            return false;
        }

        for (Map.Entry<String, Object> entry : otherSpec.properties.entrySet()) {
            String key = entry.getKey();
            Object expectedValue = entry.getValue();
            Object actualValue = properties.get(key);

            if (expectedValue == null || actualValue == null) {
                if (expectedValue != actualValue) {
                    return false;
                }
            } else if (!expectedValue.equals(actualValue)) {
                return false;
            }
        }
        return true;
    }
}
