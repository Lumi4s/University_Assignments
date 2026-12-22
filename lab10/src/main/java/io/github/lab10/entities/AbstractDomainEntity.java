package io.github.lab10.entities;

import jakarta.persistence.MappedSuperclass;

/**
 * Четвёртый уровень абстрактной иерархии для #11 (Yo-Yo Problem).
 * При этом в нём нет настоящей бизнес-логики (#13: Anemic Domain Model).
 */
@MappedSuperclass
public abstract class AbstractDomainEntity extends AbstractNamedEntity {

    // АНТИПАТТЕРН #23: Dead Code (Мёртвый код) — метод никогда не вызывается в реальном потоке выполнения.
    // Почему плохо: засоряет код, вводит в заблуждение при поддержке и увеличивает объём тестирования.
    public String unusedAuditSummary() {
        return "AUDIT:" + extractRawId() + ":" + name;
    }
}
