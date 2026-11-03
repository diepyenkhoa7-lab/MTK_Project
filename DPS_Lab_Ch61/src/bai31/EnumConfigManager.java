package bai31;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** A thread-safe Singleton represented by one enum constant. */
public enum EnumConfigManager {
    INSTANCE;

    private final Map<String, Object> configs = new ConcurrentHashMap<>();

    public Object get(String key) {
        return configs.get(key);
    }

    public void put(String key, Object value) {
        if (key == null || value == null) {
            throw new IllegalArgumentException("key and value must not be null");
        }
        configs.put(key, value);
    }
}
