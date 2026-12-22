package io.github.lab10.unused;

import java.util.HashMap;
import java.util.Map;

// boat anchor + lava flow - неиспользуемая заглушка кэша со старым кодом
public class UnusedFutureCacheAdapter implements IReservedExtensionPoint {

    private final Map<String, Object> storage = new HashMap<>();

    @Override
    public void onBeforeFutureEvent(Object payload) {
        storage.put(String.valueOf(System.nanoTime()), payload);
    }

    @Override
    public Object transformFutureResult(Object input, int mode) {
        // if (mode == 99) return ((String) input).trim().toLowerCase();
        return input;
    }

    @Override
    public boolean isEnterpriseFeatureEnabled() {
        return false;
    }
}
