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

// god object
public class SuperManager {

    // singleton abuse / global mutable state - глобальный объект с изменяемыми полями
    public static SuperManager INSTANCE = new SuperManager();

    // public mutable fields - нарушена инкапсуляция, поля доступны напрямую откуда угодно
    public EntityManagerFactory emf;
    public EntityManager em;
    public List<Object[]> rawRows = new ArrayList<>();
    public String renderedOutput = "";
    public static String lastError = null;
    public boolean initialized = false;
    public boolean loaded = false;
    public boolean built = false;

    // lava flow - старые поля, которые никто не убирает на всякий случай
    @Deprecated
    public boolean legacyTempFlag = false;
    public Map<String, Object> oldGlobalCache = new HashMap<>();

    // hardcoded credentials - настройки и пароль от БД зашиты прямо в коде
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/chemistry";
    private static final String DB_USER = "postgres";
    private static final String DB_PASS = "postgres";

    // temporal coupling - step1 -> step2 -> step3 -> step4 работают только в этом порядке
    public void step1_init() {
        // tight coupling - менеджер сам создаёт EntityManagerFactory вместо DI
        Map<String, Object> props = new HashMap<>();
        props.put("jakarta.persistence.jdbc.url", DB_URL);
        props.put("jakarta.persistence.jdbc.user", DB_USER);
        props.put("jakarta.persistence.jdbc.password", DB_PASS);

        // magic string ("lab10_pu") и resource leak (emf и em нигде не закрываются)
        // long-lived entity manager - один em живёт всю программу
        emf = Persistence.createEntityManagerFactory("lab10_pu", props);
        em = emf.createEntityManager();
        initialized = true;
    }

    // boolean blindness - флаги f1, f2, f3 нечитаемы при вызове
    public void step2_load(boolean f1, boolean f2, boolean f3) {
        if (!initialized) {
            return;
        }
        rawRows.clear();

        // spaghetti code - всё вперемешку в одном методе
        // catching generic exception - ловим общий Exception вместо конкретных ошибок JPA
        try {
            // golden hammer - дальше везде таскаем Object[] и HashMap вместо нормальных типов
            List<Sample> list = em.createQuery("SELECT s FROM Sample s", Sample.class).getResultList();

            // n+1 queries - после общего SELECT делаем отдельный em.find в цикле для каждой пробы
            for (int i = 0; i < list.size(); i++) {
                Sample x1 = list.get(i); // плохое именование (x1, x2)
                Brigade x2 = null;

                // deep nesting / arrow anti-pattern - слишком глубокая вложенность if
                if (f1) {
                    if (x1 != null) {
                        if (x1.getBrigade() != null) {
                            if (!f2) {
                                int tmpId = x1.getBrigade().getId_brigade();
                                if (tmpId > 0) {
                                    x2 = em.find(Brigade.class, tmpId);
                                }
                            } else {
                                x2 = x1.getBrigade();
                            }
                        }
                    }
                }

                // primitive obsession - упаковываем сущности в Object[] вместо DTO
                Object[] arr = new Object[2];
                arr[0] = x1;
                arr[1] = x2;
                rawRows.add(arr);

                if (f3) {
                    oldGlobalCache.put("row_" + i, arr);
                }
            }

            // dead code - ветка никогда не выполнится
            if (false) {
                System.out.println("Этот код никогда не выполнится");
            }

            loaded = true;
        } catch (Exception e) {
            // swallowing exceptions - ошибка просто теряется в lastError
            lastError = e.getMessage();
        }
    }

    // long method - метод смешивает сборку шапки, обработку null и форматирование таблицы
    public void step3_buildTable() {
        // magic numbers & magic strings - ширины 3/25/20/25 и разделитель захардкожены
        String sep = "+-----+---------------------------+----------------------+---------------------------+";

        // string concatenation in loop - склейка строк через '+' вместо StringBuilder
        String out = "";
        out = out + sep + System.lineSeparator();
        out = out + String.format("| %-3s | %-25s | %-20s | %-25s |%n", "ID", "Название", "Вещество", "Бригада");
        out = out + sep + System.lineSeparator();

        // плохие имена переменных a, b, tmp
        for (int i = 0; i < rawRows.size(); i++) {
            Object[] row = rawRows.get(i);
            Sample a = (Sample) row[0];
            Brigade b = (Brigade) row[1];

            // exceptions for control flow - ловим NPE вместо обычного if (b != null)
            String tmp;
            try {
                // feature envy - сами лезем за полями сущностей вместо метода внутри самой сущности
                tmp = resolveBrigadeNameLevel1(b);
            } catch (NullPointerException npe) {
                tmp = "Нет бригады";
            }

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

    // gas factory - лишняя цепочка методов-прокладок ради одного b.getName()
    private String resolveBrigadeNameLevel1(Brigade b) {
        return resolveBrigadeNameLevel2(b);
    }

    private String resolveBrigadeNameLevel2(Brigade b) {
        return resolveBrigadeNameLevel3(b);
    }

    private String resolveBrigadeNameLevel3(Brigade b) {
        // без проверки на null специально для exceptions for control flow
        return b.getName();
    }

    // long parameter list - 12 параметров, легко перепутать порядок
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

    // copy-paste programming - одинаковые CRUD для Sample и Brigade вместо общего сервиса
    // missing rollback - между begin() и commit() нет try/catch с rollback()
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

    // lava flow + dead code - старый неиспользуемый метод
    @Deprecated
    public void oldQueryMethod() {
        // String sql = "SELECT * FROM sample";
        int unused = 42;
        if (unused == 0) {
            System.out.println("never");
        }
    }
}
