package io.github.lab10.unused;

import io.github.lab10.SuperManager;

// poltergeist - класс нужен только чтобы перенаправить вызов в SuperManager
public class SamplePrinterHelperProxy {

    public void doPrint() {
        SuperManager.INSTANCE.step4_printTable();
    }
}
