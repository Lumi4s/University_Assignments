package io.github.lab10.entities;

import jakarta.persistence.MappedSuperclass;
import java.io.Serializable;

/**
 * АНТИПАТТЕРН #11: Yo-Yo Problem (Проблема Йо-Йо).
 * Почему плохо: ради двух простейших сущностей (Sample и Brigade) построена
 * глубокая цепочка наследования из 5 уровней:
 * BaseRootEntity -> AbstractIdEntity -> AbstractNamedEntity -> AbstractDomainEntity -> Sample/Brigade.
 * Чтобы понять, какие поля и методы есть у сущности, приходится постоянно «прыгать» вверх и вниз по иерархии.
 */
@MappedSuperclass
public abstract class BaseRootEntity implements Serializable {
    // АНТИПАТТЕРН #5: Lava Flow (Поток лавы) — устаревшее поле, оставленное «на всякий случай».
    // Почему плохо: никто не знает, используется ли оно, и все боятся его удалить.
    @Deprecated
    public static int legacySchemaVersion = 1;
}
