package io.github.AOP1;

public class Main {
    public static void main(String[] args) {
        HelloWorld hello = new HelloWorld();
        hello.Say("How do you do?");
        hello.setName("John");
        hello.setFamilyName("Jackson");
        hello.SayToPerson("How do you do?", hello.getName());
    }
}
