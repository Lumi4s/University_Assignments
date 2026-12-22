package io.github.lab10.entities;

import jakarta.persistence.MappedSuperclass;

// четвёртый уровень иерархии для yo-yo problem
@MappedSuperclass
public abstract class AbstractDomainEntity extends AbstractNamedEntity {

    // dead code - метод нигде не вызывается
    public String unusedAuditSummary() {
        return "AUDIT:" + extractRawId() + ":" + name;
    }
}
