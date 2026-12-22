package io.github.lab10.entities;

import jakarta.persistence.*;

/**
 * Сущность «Проба».
 *
 * АНТИПАТТЕРН #13: Anemic Domain Model (Анемичная модель предметной области) —
 * класс содержит только данные и тривиальные геттеры/сеттеры.
 *
 * АНТИПАТТЕРН #10: Circular Dependency (Циклическая зависимость) —
 * двусторонняя ссылка Sample <-> Brigade.
 */
@Entity
@Table(name = "sample")
@NamedQuery(name = "sample.getAll", query = "SELECT s FROM Sample s")
public class Sample extends AbstractDomainEntity {

    // АНТИПАТТЕРН #24: Inconsistent Naming (snake_case вместо camelCase в Java).
    // АНТИПАТТЕРН #22: Public Mutable Field (нарушение инкапсуляции).
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id_sample")
    public int id_sample;

    @Column(name = "substance")
    public String substance;

    // АНТИПАТТЕРН #36: EAGER Fetching Abuse (Злоупотребление FetchType.EAGER).
    // Почему плохо: даже когда нужна только сама проба, JPA всегда грузит бригаду.
    // При этом в SuperManager ниже всё равно дополнительно провоцируется #33 (N+1) через em.find().
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_brigade")
    public Brigade brigade;

    public Sample(int id_sample, String name, String substance) {
        this.id_sample = id_sample;
        this.name = name;
        this.substance = substance;
    }

    public Sample() {}

    @Override
    public int extractRawId() {
        return id_sample;
    }

    public int getId_sample() {
        return id_sample;
    }

    public void setId_sample(int id_sample) {
        this.id_sample = id_sample;
    }

    public String getSubstance() {
        return substance;
    }

    public void setSubstance(String substance) {
        this.substance = substance;
    }

    public Brigade getBrigade() {
        return brigade;
    }

    public void setBrigade(Brigade brigade) {
        this.brigade = brigade;
    }

    @Override
    public String toString() {
        return "Sample{id_sample=" + id_sample + ", name='" + name + "', substance='" + substance + "'}";
    }
}
