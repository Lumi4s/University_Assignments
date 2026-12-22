package io.github.lab10.entities;

import jakarta.persistence.MappedSuperclass;
import java.io.Serializable;

// yo-yo problem - слишком глубокая иерархия из 5 уровней ради двух простых сущностей
@MappedSuperclass
public abstract class BaseRootEntity implements Serializable {
    // lava flow - старое поле, оставленное на всякий случай
    @Deprecated
    public static int legacySchemaVersion = 1;
}
