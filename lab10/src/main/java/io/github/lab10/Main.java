package io.github.lab10;

import io.github.lab10.unused.SamplePrinterHelperProxy;

/**
 * Лабораторная работа №10: реализация модуля JPA_Work с максимальным количеством РАЗНЫХ антипаттернов
 * при полном сохранении исходного поведения (вывод той же таблицы Sample + Brigade из PostgreSQL).
 *
 * ПОЛНЫЙ СПИСОК АНТИПАТТЕРНОВ В МОДУЛЕ (36 штук):
 *
 * --- Архитектурные и проектные ---
 *  1. God Object (Божественный объект)                     — SuperManager
 *  2. Blob / Monolithic Class (Монолит)                    — SuperManager
 *  3. Spaghetti Code (Спагетти-код)                        — SuperManager.step2_load()
 *  4. Golden Hammer (Золотой молоток)                      — Object[] / HashMap везде в SuperManager
 *  5. Lava Flow (Поток лавы)                               — BaseRootEntity, UnusedFutureCacheAdapter, SuperManager.oldQueryMethod()
 *  6. Boat Anchor (Якорь)                                  — IReservedExtensionPoint, UnusedFutureCacheAdapter
 *  7. Overengineering / Speculative Generality             — AbstractGenericUniversalEntityWrapperFactory<T, K, R>
 *  8. Singleton Abuse / Global Mutable State               — SuperManager.INSTANCE
 *  9. Sequential / Temporal Coupling (Временна́я связанность) — step1_init -> step2_load -> step3_buildTable -> step4_printTable
 * 10. Circular Dependency (Циклическая зависимость)        — Sample <-> Brigade
 * 11. Yo-Yo Problem (Проблема Йо-Йо)                       — BaseRootEntity -> AbstractIdEntity -> AbstractNamedEntity -> AbstractDomainEntity -> Sample/Brigade
 * 12. Poltergeist (Полтергейст)                            — SamplePrinterHelperProxy
 * 13. Anemic Domain Model (Анемичная модель)               — Sample, Brigade
 * 14. Tight Coupling / Hardcoded Dependency                — Persistence.createEntityManagerFactory внутри SuperManager
 * 15. Gas Factory (Чрезмерная косвенность)                 — AbstractIdEntity.extractRawId(), resolveBrigadeNameLevel1/2/3()
 *
 * --- Уровень кода и ООП ---
 * 16. Magic Numbers & Magic Strings                        — "lab10_pu", "Нет бригады", ширины 3/25/20/25, разделитель
 * 17. Copy-Paste Programming (Копипаста)                   — дублированные CRUD для Sample и Brigade в SuperManager
 * 18. Primitive Obsession (Одержимость примитивами)        — Object[] и примитивы вместо DTO (SampleRowDTO)
 * 19. Long Method (Длинный метод)                          — SuperManager.step3_buildTable()
 * 20. Long Parameter List (Длинный список параметров)      — SuperManager.formatRowAndAppend() (12 параметров)
 * 21. Deep Nesting / Arrow Anti-Pattern                    — вложенные if в SuperManager.step2_load()
 * 22. Public Mutable Fields / Broken Encapsulation         — публичные поля в SuperManager, AbstractNamedEntity, Sample, Brigade
 * 23. Dead Code (Мёртвый код)                              — AbstractDomainEntity.unusedAuditSummary(), if (false), oldQueryMethod()
 * 24. Poor / Inconsistent Naming (Плохое именование)       — id_sample/id_brigade (snake_case), x1/x2/a/b/tmp
 * 25. Hardcoded Credentials & Configuration                — DB_URL/DB_USER/DB_PASS в SuperManager и persistence.xml
 * 26. Boolean Blindness / Flag Arguments                   — SuperManager.step2_load(true, false, true)
 * 27. Feature Envy (Зависть к чужим данным)                — SuperManager напрямую разбирает поля Sample/Brigade
 * 28. String Concatenation in Loop                         — out = out + ... в цикле в step3_buildTable()
 *
 * --- Обработка ошибок и ресурсы ---
 * 29. Swallowing Exceptions (Проглатывание исключений)     — catch (Exception e) { lastError = e.getMessage(); }
 * 30. Catching Generic Exception                           — перехват Exception вместо конкретных исключений JPA
 * 31. Resource Leak (Утечка ресурсов)                      — EntityManagerFactory и EntityManager никогда не закрываются
 * 32. Exceptions for Control Flow                          — перехват NullPointerException вместо if (b != null)
 *
 * --- Базы данных и JPA ---
 * 33. N+1 Queries Problem                                  — SELECT всех Sample + em.find(Brigade) в цикле
 * 34. Long-lived EntityManager & Missing Rollback          — один em на всю жизнь и begin()/commit() без rollback()
 * 35. Selecting Raw Object[] (Нет DTO-проекций)            — List<Object[]> rawRows
 * 36. EAGER Fetching Abuse                                 — FetchType.EAGER на @ManyToOne и @OneToMany
 */
public class Main {

    public static void main(String[] args) {
        // Вызов строго по порядку (#9: Temporal Coupling)
        SuperManager.INSTANCE.step1_init();

        // Нечитаемые булевы флаги (#26: Boolean Blindness)
        SuperManager.INSTANCE.step2_load(true, false, true);

        SuperManager.INSTANCE.step3_buildTable();

        // Вывод делегирован бессмысленному классу-прокладке (#12: Poltergeist)
        SamplePrinterHelperProxy proxy = new SamplePrinterHelperProxy();
        proxy.doPrint();
    }
}
