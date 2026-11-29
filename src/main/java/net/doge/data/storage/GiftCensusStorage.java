package net.doge.data.storage;

import lombok.Getter;
import net.doge.constant.StorageKey;

import java.util.HashMap;
import java.util.Map;

public class GiftCensusStorage {
    @Getter
    protected static Map<StorageKey, Long> storage = new HashMap<>();

    public static long get(StorageKey key) {
        return storage.getOrDefault(key, 0L);
    }

    public static void add(StorageKey key, long value) {
        storage.put(key, Math.max(0L, Math.addExact(get(key), value)));
    }
}
