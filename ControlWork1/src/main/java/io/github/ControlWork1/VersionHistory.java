// Memento + observer

package io.github.ControlWork1;

import java.util.ArrayList;
import java.util.List;

public class VersionHistory {
    private final List<ControlDocumentMemento> versions = new ArrayList<>();

    public void save(ControlDocumentMemento memento) {
        versions.add(memento);
    }

    public List<ControlDocumentMemento> getVersions() {
        return versions;
    }
}