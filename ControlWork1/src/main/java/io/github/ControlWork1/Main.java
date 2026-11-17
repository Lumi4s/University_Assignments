package io.github.ControlWork1;

public class Main {
    static void main() {
        ControlDocument document = new ControlDocument("test.txt", "Hello");

        NotificationListener listener = new NotificationListener();

        document.addObserver(listener);

        document.setContent("Hello World");
}}