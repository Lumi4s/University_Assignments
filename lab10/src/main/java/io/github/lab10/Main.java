package io.github.lab10;

import io.github.lab10.unused.SamplePrinterHelperProxy;

public class Main {

    public static void main(String[] args) {
        // temporal coupling - методы нужно вызывать строго по порядку
        SuperManager.INSTANCE.step1_init();

        // boolean blindness - непонятно что означают флаги при вызове
        SuperManager.INSTANCE.step2_load(true, false, true);

        SuperManager.INSTANCE.step3_buildTable();

        // poltergeist - лишний класс просто переадресует вызов в SuperManager
        SamplePrinterHelperProxy proxy = new SamplePrinterHelperProxy();
        proxy.doPrint();
    }
}
