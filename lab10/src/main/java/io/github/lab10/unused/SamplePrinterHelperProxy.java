package io.github.lab10.unused;

import io.github.lab10.SuperManager;

/**
 * АНТИПАТТЕРН #12: Poltergeist (Полтергейст).
 * Почему плохо: класс-однодневка с единственной задачей — создать самого себя, пробросить вызов
 * в другой класс (SuperManager) и сразу исчезнуть. Он не несёт никакой собственной ответственности.
 */
public class SamplePrinterHelperProxy {

    public void doPrint() {
        // Полтергейст просто переадресует работу в God Object.
        SuperManager.INSTANCE.step4_printTable();
    }
}
