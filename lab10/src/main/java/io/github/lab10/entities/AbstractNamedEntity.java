package io.github.lab10.entities;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;

/**
 * Ещё один уровень иерархии для #11 (Yo-Yo Problem).
 */
@MappedSuperclass
public abstract class AbstractNamedEntity extends AbstractIdEntity {

    // АНТИПАТТЕРН #22: Public Mutable Fields / Broken Encapsulation (Публичное изменяемое поле).
    // Почему плохо: любой код в программе может напрямую перезаписать поле name в обход валидации и сеттеров.
    @Column(name = "name")
    public String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
