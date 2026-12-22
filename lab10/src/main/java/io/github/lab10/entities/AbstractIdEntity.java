package io.github.lab10.entities;

import jakarta.persistence.MappedSuperclass;

// ещё один уровень для yo-yo problem
@MappedSuperclass
public abstract class AbstractIdEntity extends BaseRootEntity {

    // gas factory - лишняя абстракция над обычным int id
    public abstract int extractRawId();
}
