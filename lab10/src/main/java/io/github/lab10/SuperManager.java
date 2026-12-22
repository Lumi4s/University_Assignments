package io.github.lab10;

import io.github.lab10.entities.Brigade;
import io.github.lab10.entities.Sample;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * АНТИПАТТЕРН #1: God Object (Божественный объект).
 * АНТИПАТТЕРН #2: Blob / Monolithic Class (Монолитный класс / Капля).
 * Почему плохо: этот единственный класс берёт на себя ВСЁ сразу — инициализацию БД, конфигурацию JPA,
 * управление EntityManager, CRUD для Sample и Brigade, кэширование, форматирование, отрисовку таблицы,
 * логирование и обработку ошибок. Любое изменение в любой части системы заставляет править этот файл.
 */
public class SuperManager {

    // АНТИПАТТЕРН #8: Singleton Abuse / Global Mutable State (Злоупотребление синглтоном / Глобальное изменяемое состояние).
    // Почему плохо: глобальный статический объект с изменяемыми полями создаёт скрытые зависимости,
    // ломает многопоточность и делает модульное тестирование почти невозможным.
    public static SuperManager INSTANCE = new SuperManager();

    // АНТИПАТТЕРН #22: Public Mutable Fields / Broken Encapsulation (Публичные изменяемые поля).
    // Почему плохо: любой класс может в любой момент перетереть em, кэш или флаги состояния.
    public EntityManagerFactory emf;
    public EntityManager em;
    public List<Object[]> rawRows = new ArrayList<>();
    public String renderedOutput = "";
    public static String lastError = null;
    public boolean initialized = false;
    public boolean loaded = false;
    public boolean built = false;

    // АНТИПАТТЕРН #5: Lava Flow (Поток лавы) — старые неиспользуемые поля/флаги из прошлых версий.
    // Почему плохо: код остался от прошлых попыток реализации, никто не уверен, нужен ли он ещё.
    @Deprecated
    public boolean legacyTempFlag = false;
    public Map<String, Object> oldGlobalCache = new HashMap<>();

    // АНТИПАТТЕРН #25: Hardcoded Credentials & Configuration (Захардкоженные учётные данные).
    // Почему плохо: пароль и строка подключения вшиты прямо в исходный код вместо env-переменных или конфига.
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/chemistry";
    private static final String DB_USER = "postgres";
    private static final String DB_PASS = "postgres";

    // АНТИПАТТЕРН #9: Sequential Coupling / Temporal Coupling (Временна́я связанность).
    // Почему плохо: методы step1_init() -> step2_load() -> step3_buildTable() -> step4_printTable()
    // обязаны вызываться строго в этом порядке. Если перепутать порядок, программа выдаст пустой результат или упадёт.
    public void step1_init() {
        // АНТИПАТТЕРН #14: Tight Coupling / Hardcoded Dependency (Жёсткая связанность).
        // Почему плохо: SuperManager напрямую создаёт конкретный EntityManagerFactory вместо внедрения зависимостей (DI).
        Map<String, Object> props = new HashMap<>();
        props.put("jakarta.persistence.jdbc.url", DB_URL);
        props.put("jakarta.persistence.jdbc.user", DB_USER);
        props.put("jakarta.persistence.jdbc.password", DB_PASS);

        // АНТИПАТТЕРН #16: Magic Strings (Магические строки) — "lab10_pu" зашито прямо в коде.
        // АНТИПАТТЕРН #31: Resource Leak (Утечка ресурсов) — emf и em создаются здесь и НИКОГДА не закрываются (нет close()).
        emf = Persistence.createEntityManagerFactory("lab10_pu", props);
        em = emf.createEntityManager();
        initialized = true;
    }

    // АНТИПАТТЕРН #26: Boolean Blindness / Flag Arguments (Слепота булевых флагов).
    // Почему плохо: вызов step2_load(true, false, true) совершенно нечитаем без перехода к определению метода.
    public void step2_load(boolean f1, boolean f2, boolean f3) {
        if (!initialized) {
            return;
        }
        rawRows.clear();

        // АНТИПАТТЕРН #3: Spaghetti Code (Спагетти-код) + #30: Catching Generic Exception.
        try {
            // АНТИПАТТЕРН #4: Golden Hammer (Золотой молоток) — универсальный Object[] / HashMap для всего.
            // АНТИПАТТЕРН #35: Selecting Raw Object[] (Нетипизированные выборки вместо DTO-проекций).
            List<Sample> list = em.createQuery("SELECT s FROM Sample s", Sample.class).getResultList();

            // АНТИПАТТЕРН #33: N+1 Queries Problem (Проблема N+1 запросов).
            // Почему плохо: вместо одного JOIN FETCH запроса сначала загружается список из N проб,
            // а потом в цикле для каждой пробы отдельно выполняется поиск её бригады в БД через em.find().
            for (int i = 0; i < list.size(); i++) {
                Sample x1 = list.get(i); // АНТИПАТТЕРН #24: Poor Naming (бессмысленное имя x1)
                Brigade x2 = null;

                // АНТИПАТТЕРН #21: Deep Nesting / Arrow Anti-Pattern (Стрелочный антипаттерн / Глубокая вложенность).
                // Почему плохо: вложенные условия образуют «стрелку», резко ухудшая читаемость.
                if (f1) {
                    if (x1 != null) {
                        if (x1.getBrigade() != null) {
                            if (!f2) {
                                int tmpId = x1.getBrigade().getId_brigade();
                                if (tmpId > 0) {
                                    // Дополнительный запрос к БД в цикле (усугубляет N+1)
                                    x2 = em.find(Brigade.class, tmpId);
                                }
                            } else {
                                x2 = x1.getBrigade();
                            }
                        }
                    }
                }

                // АНТИПАТТЕРН #18: Primitive Obsession (Одержимость примитивами) —
                // вместо типизированного DTO (SampleRowDTO) упаковываем сущности в сырой Object[].
                Object[] arr = new Object[2];
                arr[0] = x1;
                arr[1] = x2;
                rawRows.add(arr);

                if (f3) {
                    oldGlobalCache.put("row_" + i, arr);
                }
            }

            // АНТИПАТТЕРН #23: Dead Code (Мёртвый код) — недостижимая ветка.
            if (false) {
                System.out.println("Этот код никогда не выполнится");
            }

            loaded = true;
        } catch (Exception e) {
            // АНТИПАТТЕРН #29: Swallowing Exceptions / Empty Catch (Проглатывание исключений).
            // Почему плохо: ошибка бесследно скрывается, программа продолжает работать в некорректном состоянии.
            lastError = e.getMessage();
        }
    }

    // АНТИПАТТЕРН #19: Long Method (Длинный метод) + #28: String Concatenation in Loop.
    // Почему плохо: метод смешивает сборку шапки, бизнес-логику fallback-имени, форматирование и склейку строк.
    public void step3_buildTable() {
        // АНТИПАТТЕРН #16: Magic Numbers & Magic Strings (разделитель и ширины 3, 25, 20, 25 зашиты литералами).
        String sep = "+-----+---------------------------+----------------------+---------------------------+";

        // АНТИПАТТЕРН #28: String Concatenation in Loop (Конкатенация строк через '+' в цикле).
        // Почему плохо: в Java строки неизменяемы, поэтому на каждой итерации создаётся новый объект String.
        String out = "";
        out = out + sep + System.lineSeparator();
        out = out + String.format("| %-3s | %-25s | %-20s | %-25s |%n", "ID", "Название", "Вещество", "Бригада");
        out = out + sep + System.lineSeparator();

        // АНТИПАТТЕРН #24: Shadowing (Затенение имён) — локальная переменная loaded перекрыла бы поле при желании;
        // здесь используем кривые имена a, b, tmp.
        for (int i = 0; i < rawRows.size(); i++) {
            Object[] row = rawRows.get(i);
            Sample a = (Sample) row[0];
            Brigade b = (Brigade) row[1];

            // АНТИПАТТЕРН #32: Exceptions for Control Flow (Исключения для управления потоком выполнения).
            // Почему плохо: вместо обычной проверки `if (b != null)` мы намеренно ловим NullPointerException.
            String tmp;
            try {
                // АНТИПАТТЕРН #27: Feature Envy (Зависть к чужим данным) —
                // SuperManager сам лезет внутрь сущностей за полями вместо делегирования поведения самой сущности.
                tmp = resolveBrigadeNameLevel1(b);
            } catch (NullPointerException npe) {
                tmp = "Нет бригады";
            }

            // Вызов метода с чрезмерно длинным списком параметров (#20)
            out = out + formatRowAndAppend(
                    a.getId_sample(),
                    a.getName(),
                    a.getSubstance(),
                    tmp,
                    3,
                    25,
                    20,
                    25,
                    "|",
                    " ",
                    false,
                    "Нет бригады"
            );
        }

        out = out + sep;
        renderedOutput = out;
        built = true;
    }

    // АНТИПАТТЕРН #15: Gas Factory (Чрезмерная косвенность).
    // Почему плохо: тривиальное получение имени бригады размазано по цепочке бесполезных методов-прокладок.
    private String resolveBrigadeNameLevel1(Brigade b) {
        return resolveBrigadeNameLevel2(b);
    }

    private String resolveBrigadeNameLevel2(Brigade b) {
        return resolveBrigadeNameLevel3(b);
    }

    private String resolveBrigadeNameLevel3(Brigade b) {
        // Специально вызываем b.getName() без проверки на null, чтобы сработал #32 (Exceptions for Control Flow).
        return b.getName();
    }

    // АНТИПАТТЕРН #20: Long Parameter List (Длинный список параметров — 12 штук).
    // Почему плохо: метод трудно читать, легко перепутать порядок аргументов и невозможно удобно поддерживать.
    public String formatRowAndAppend(
            int id,
            String name,
            String substance,
            String brigadeName,
            int idWidth,
            int nameWidth,
            int subWidth,
            int brigWidth,
            String border,
            String pad,
            boolean upperCase,
            String fallback
    ) {
        String n = name != null ? name : fallback;
        String s = substance != null ? substance : fallback;
        String br = brigadeName != null ? brigadeName : fallback;
        if (upperCase) {
            n = n.toUpperCase();
        }
        String fmt = border + pad + "%-" + idWidth + "d" + pad + border
                + pad + "%-" + nameWidth + "s" + pad + border
                + pad + "%-" + subWidth + "s" + pad + border
                + pad + "%-" + brigWidth + "s" + pad + border + "%n";
        return String.format(fmt, id, n, s, br);
    }

    public void step4_printTable() {
        if (!built) {
            return;
        }
        System.out.println(renderedOutput);
    }

    // =========================================================================
    // АНТИПАТТЕРН #17: Copy-Paste Programming (Программирование копированием и вставкой).
    // АНТИПАТТЕРН #34: Long-lived EntityManager & Missing Rollback (Транзакция без отката).
    // Почему плохо:
    //  1) CRUD-методы для Sample и Brigade полностью скопированы один в один вместо общего Repository/DAO.
    //  2) Один EntityManager живёт всё время работы приложения.
    //  3) При ошибке между begin() и commit() нет try/catch и em.getTransaction().rollback(),
    //     из-за чего транзакция зависает в сломанном состоянии.
    // =========================================================================

    public Sample addSample(Sample sample) {
        em.getTransaction().begin();
        Sample fromDB = em.merge(sample);
        em.getTransaction().commit();
        return fromDB;
    }

    public void deleteSample(int id) {
        em.getTransaction().begin();
        em.remove(getSample(id));
        em.getTransaction().commit();
    }

    public Sample getSample(int id) {
        return em.find(Sample.class, id);
    }

    public void updateSample(Sample sample) {
        em.getTransaction().begin();
        em.merge(sample);
        em.getTransaction().commit();
    }

    public List<Sample> getAllSamples() {
        TypedQuery<Sample> q = em.createNamedQuery("sample.getAll", Sample.class);
        return q.getResultList();
    }

    // --- Полная копипаста вышеупомянутых методов, но для Brigade ---

    public Brigade addBrigade(Brigade brigade) {
        em.getTransaction().begin();
        Brigade fromDB = em.merge(brigade);
        em.getTransaction().commit();
        return fromDB;
    }

    public void deleteBrigade(int id) {
        em.getTransaction().begin();
        em.remove(getBrigade(id));
        em.getTransaction().commit();
    }

    public Brigade getBrigade(int id) {
        return em.find(Brigade.class, id);
    }

    public void updateBrigade(Brigade brigade) {
        em.getTransaction().begin();
        em.merge(brigade);
        em.getTransaction().commit();
    }

    public List<Brigade> getAllBrigades() {
        TypedQuery<Brigade> q = em.createNamedQuery("brigade.getAll", Brigade.class);
        return q.getResultList();
    }

    // АНТИПАТТЕРН #5: Lava Flow (Поток лавы) + #23: Dead Code.
    @Deprecated
    public void oldQueryMethod() {
        // String sql = "SELECT * FROM sample"; // старый закомментированный JDBC-код
        int unused = 42;
        if (unused == 0) {
            System.out.println("never");
        }
    }
}
