package io.github.ControlWork1;

public class ControlDocumentMemento {
    private final String filename;
    private final String content;
    private final int version;

    public ControlDocumentMemento(ControlDocument document) {
        this.filename = document.getFilename();
        this.content = document.getContent();
        this.version = document.getVersion();
    }

    public String getContent() {
        return content;
    }

    public int getVersion() {
        return version;
    }
}