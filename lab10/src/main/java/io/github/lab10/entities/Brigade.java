package io.github.lab10.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

// anemic domain model - только данные и геттеры/сеттеры без логики
// circular dependency - двусторонняя связь Sample <-> Brigade
@Entity
@Table(name = "brigade")
@NamedQuery(name = "brigade.getAll", query = "SELECT b FROM Brigade b")
public class Brigade extends AbstractDomainEntity {

    // poor naming - snake_case (id_brigade) вперемешку с camelCase
    // public mutable field - нарушена инкапсуляция
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id_brigade")
    public int id_brigade;

    // eager fetching abuse - при загрузке бригады сразу тянутся все её пробы
    @OneToMany(mappedBy = "brigade", fetch = FetchType.EAGER)
    public List<Sample> samples = new ArrayList<>();

    public Brigade(int id_brigade, String name) {
        this.id_brigade = id_brigade;
        this.name = name;
    }

    public Brigade() {}

    @Override
    public int extractRawId() {
        return id_brigade;
    }

    public int getId_brigade() {
        return id_brigade;
    }

    public void setId_brigade(int id_brigade) {
        this.id_brigade = id_brigade;
    }

    public List<Sample> getSamples() {
        return samples;
    }

    public void setSamples(List<Sample> samples) {
        this.samples = samples;
    }

    @Override
    public String toString() {
        return "Brigade{name='" + name + "', id_brigade=" + id_brigade + "}";
    }
}
