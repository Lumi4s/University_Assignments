package io.github.ControlWork1;

import java.util.ArrayList;
import java.util.List;

public class ControlDocument {
    private String filename;
    private String content;
    private int version = 1;

    private final List<DocumentObserver> observers = new ArrayList<>();

    public ControlDocument(String filename, String content) {
        this.filename = filename;
        this.content = content;
    }

    public String getFilename() {
        return filename;
    }

    public String getContent() {
        return content;
    }

    public int getVersion() {
        return version;
    }

    public void setContent(String content) {
        this.content = content;
        version++;
        notifyObservers();
    }

    public void addObserver(DocumentObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(DocumentObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        for (DocumentObserver observer : observers) {
            observer.update(this);
        }
    }
}