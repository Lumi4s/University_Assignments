package io.github.lab10.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Сущность «Бригада».
 *
 * АНТИПАТТЕРН #13: Anemic Domain Model (Анемичная модель предметной области).
 * Почему плохо: сущность — это просто «мешок с данными» (поля + геттеры/сеттеры) без доменного поведения,
 * вся логика вынесена в God Object (SuperManager).
 *
 * АНТИПАТТЕРН #10: Circular Dependency (Циклическая зависимость).
 * Почему плохо: Sample ссылается на Brigade, а Brigade ссылается обратно на List<Sample>.
 * Двусторонняя связь усложняет сериализацию, кэширование, equals/hashCode и может вызвать StackOverflowError.
 *
 * АНТИПАТТЕРН #36: EAGER Fetching Abuse (Злоупотребление FetchType.EAGER).
 * Почему плохо: при загрузке одной бригады Hibernate жадно тянет из БД ВСЕ связанные с ней пробы,
 * даже когда они не нужны. Это перегружает память и создаёт лишние SQL-запросы.
 */
@Entity
@Table(name = "brigade")
@NamedQuery(name = "brigade.getAll", query = "SELECT b FROM Brigade b")
public class Brigade extends AbstractDomainEntity {

    // АНТИПАТТЕРН #24: Poor Naming / Inconsistent Naming (Плохое / непоследовательное именование).
    // Почему плохо: в Java-полях используется snake_case (id_brigade) вперемешку с camelCase в остальных методах.
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id_brigade")
    public int id_brigade; // также #22: публичное изменяемое поле

    // АНТИПАТТЕРН #10 (Circular Dependency) + #36 (FetchType.EAGER на @OneToMany).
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
        // Осторожно: не включаем samples, чтобы не словить StackOverflowError при реальном запуске,
        // но сама циклическая связь #10 присутствует в модели и вызывает проблемы при сериализации (JSON и т.п.).
        return "Brigade{name='" + name + "', id_brigade=" + id_brigade + "}";
    }
}
