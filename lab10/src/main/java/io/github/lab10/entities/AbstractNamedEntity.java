package io.github.lab10.entities;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;

// промежуточный класс для yo-yo problem
@MappedSuperclass
public abstract class AbstractNamedEntity extends AbstractIdEntity {

    // public mutable field - поле можно менять в обход сеттера
    @Column(name = "name")
    public String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
