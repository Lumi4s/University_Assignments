package io.github.AOP2;

public class Main {

    public static void main(String[] args) {

        DatabaseManager.initialize();

        HelloWorld hello = new HelloWorld();

        hello.Say("How do you do?");

        hello.setName("John");
        hello.setFamilyName("Jackson");

        hello.SayToPerson("How do you do?", hello.getName());
    }
}