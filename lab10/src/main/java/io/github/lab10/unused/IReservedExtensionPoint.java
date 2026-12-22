package io.github.lab10.unused;

/**
 * АНТИПАТТЕРН #6: Boat Anchor (Якорь).
 * Почему плохо: интерфейс оставлен в проекте «на будущее, вдруг понадобится расширяемость»,
 * но нигде реально не используется. Он только создаёт визуальный шум и нагрузку при поддержке.
 */
public interface IReservedExtensionPoint {
    void onBeforeFutureEvent(Object payload);
    Object transformFutureResult(Object input, int mode);
    boolean isEnterpriseFeatureEnabled();
}
