package io.github.AOP3;

import io.github.AOP3.builder.*;
import io.github.AOP3.punic.BaseWarrior;
import io.github.AOP3.punic.Warrior;
import io.github.AOP3.strategy.DaggerAttackStrategy;
import io.github.AOP3.strategy.HeavyStrikeStrategy;

public class Main {

    static void main(String[] args) {

        System.out.println("BUILDER");

        WarriorBuilder archerBuilder = new ArcherBuilder();
        WarriorBuilder horsemanBuilder = new HorsemanBuilder();
        WarriorBuilder infantrymanBuilder = new InfantrymanBuilder();

        Barracks archerBarracks = new Barracks(archerBuilder);
        Barracks horsemanBarracks = new Barracks(horsemanBuilder);
        Barracks infantrymanBarracks = new Barracks(infantrymanBuilder);

        Warrior archer = archerBarracks.trainWarrior(
                "archer", 100, 10, 5, 2
        );

        Warrior horseman = horsemanBarracks.trainWarrior(
                "horseman", 120, 15, 10, 5
        );

        Warrior infantryman = infantrymanBarracks.trainWarrior(
                "infantryman", 150, 12, 4, 6
        );

        archer.info();
        horseman.info();
        infantryman.info();

        System.out.println("\nDECORATOR");

        ((BaseWarrior) archer).setShieldPoints(5);

        archer.info();

        archer.takeDamage(10);

        archer.info();


        System.out.println("\nSTRATEGY");

        archer.attack(horseman);

        archer.setAttackStrategy(new DaggerAttackStrategy());

        archer.attack(horseman);

        horseman.setAttackStrategy(new HeavyStrikeStrategy());
        horseman.attack(infantryman);
    }
}