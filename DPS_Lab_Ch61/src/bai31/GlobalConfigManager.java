package bai31;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** A lazy Singleton implemented with double-checked locking. */
public final class GlobalConfigManager {
    private static volatile GlobalConfigManager instance;
    private final Map<String, Object> configs = new ConcurrentHashMap<>();

    private GlobalConfigManager() {
    }

    public static GlobalConfigManager getInstance() {
        GlobalConfigManager result = instance;

        if (result == null) {
            synchronized (GlobalConfigManager.class) {
                result = instance;
                if (result == null) {
                    result = new GlobalConfigManager();
                    instance = result;
                }
            }
        }

        return result;
    }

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
