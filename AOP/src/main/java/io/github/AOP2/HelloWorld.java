package io.github.AOP2;

public class HelloWorld {
    private String Name;
    private String FamilyName;


    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getFamilyName() {
        return FamilyName;
    }

    public void setFamilyName(String familyName) {
        FamilyName = familyName;
    }

    public void Say(String message) {
        System.out.println(message);
    }

    public void SayToPerson(String message, String name) {
        System.out.println(name + ", " + message);
    }
}
