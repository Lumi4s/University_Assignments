package io.github.lab10.unused;

import java.util.HashMap;
import java.util.Map;

/**
 * АНТИПАТТЕРН #6: Boat Anchor (Якорь) + #5: Lava Flow (Поток лавы).
 * Почему плохо: класс реализует ненужную заглушку кэша «на вырост», которая никогда не подключается,
 * а старый код внутри никто не удаляет из-за страха сломать что-нибудь невидимое.
 */
public class UnusedFutureCacheAdapter implements IReservedExtensionPoint {

    private final Map<String, Object> storage = new HashMap<>();

    @Override
    public void onBeforeFutureEvent(Object payload) {
        storage.put(String.valueOf(System.nanoTime()), payload);
    }

    @Override
    public Object transformFutureResult(Object input, int mode) {
        // Старая закомментированная логика (Lava Flow)
        // if (mode == 99) return ((String) input).trim().toLowerCase();
        return input;
    }

    @Override
    public boolean isEnterpriseFeatureEnabled() {
        return false;
    }
}
