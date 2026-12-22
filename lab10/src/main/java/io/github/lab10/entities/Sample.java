package io.github.lab10.entities;

import jakarta.persistence.*;

// anemic domain model - только поля и геттеры/сеттеры
// circular dependency - двусторонняя ссылка Sample <-> Brigade
@Entity
@Table(name = "sample")
@NamedQuery(name = "sample.getAll", query = "SELECT s FROM Sample s")
public class Sample extends AbstractDomainEntity {

    // poor naming (snake_case) и public mutable field
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id_sample")
    public int id_sample;

    @Column(name = "substance")
    public String substance;

    // eager fetching abuse - бригада всегда грузится сразу, даже если не нужна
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
