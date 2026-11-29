package net.doge.data.storage;

import lombok.Getter;
import net.doge.constant.StorageKey;

import java.util.HashMap;
import java.util.Map;

public class DataStorage {
    @Getter
    protected static Map<StorageKey, Long> storage = new HashMap<>();

    public static long get(StorageKey key) {
        return storage.getOrDefault(key, 0L);
    }

    public static void add(StorageKey key, long value) {
        long oldValue = get(key);
        long newValue = Math.max(0L, Math.addExact(oldValue, value));
        // 消耗金蘑菇
        if (key == StorageKey.ADVANCED_COIN_NUM && newValue < oldValue)
            add(StorageKey.ADVANCED_COIN_CONSUMED, oldValue - newValue);
        storage.put(key, newValue);
    }
}
