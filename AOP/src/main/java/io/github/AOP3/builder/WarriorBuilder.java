package io.github.AOP3.builder;

import io.github.AOP3.punic.Warrior;

public interface WarriorBuilder {

    WarriorBuilder setName(String name);

    WarriorBuilder setHealth(int health);

    WarriorBuilder setDamage(int damage);

    WarriorBuilder setSpeed(int speed);

    WarriorBuilder setDefense(int defense);

    Warrior build();
}