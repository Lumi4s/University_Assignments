package io.github.ControlWork1;

public class NotificationListener implements DocumentObserver {

    @Override
    public void update(ControlDocument document) {
        System.out.println(
                "Document " + document.getFilename() +
                        " was changed. New version: " + document.getVersion()
        );
    }
}