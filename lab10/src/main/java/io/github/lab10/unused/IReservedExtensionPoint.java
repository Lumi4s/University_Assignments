package io.github.lab10.unused;

// boat anchor - интерфейс оставлен «на будущее», но нигде не используется
public interface IReservedExtensionPoint {
    void onBeforeFutureEvent(Object payload);
    Object transformFutureResult(Object input, int mode);
    boolean isEnterpriseFeatureEnabled();
}
