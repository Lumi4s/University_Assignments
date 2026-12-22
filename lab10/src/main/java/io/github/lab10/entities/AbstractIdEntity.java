package io.github.lab10.entities;

import jakarta.persistence.MappedSuperclass;

/**
 * Промежуточный уровень в цепочке наследования — усиливает антипаттерн #11 (Yo-Yo Problem).
 * Также нарушает принцип YAGNI (You Aren't Gonna Need It).
 */
@MappedSuperclass
public abstract class AbstractIdEntity extends BaseRootEntity {

    // АНТИПАТТЕРН #15: Gas Factory (Чрезмерная косвенность) — лишняя абстракция над обычным int ID.
    // Почему плохо: усложняет чтение кода и заставляет каждую сущность переопределять тривиальный геттер.
    public abstract int extractRawId();
}
