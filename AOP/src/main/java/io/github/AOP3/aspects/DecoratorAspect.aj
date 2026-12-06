package io.github.AOP3.aspects;

import io.github.AOP3.punic.BaseWarrior;

public aspect DecoratorAspect {

    private int BaseWarrior.shieldPoints;

    public void BaseWarrior.setShieldPoints(int points) {
        this.shieldPoints = Math.max(0, points);
    }

    void around(BaseWarrior warrior, int damage):
        execution(void BaseWarrior.takeDamage(int))
        && this(warrior)
        && args(damage) {

        int absorbed = Math.min(warrior.shieldPoints, damage);

        warrior.shieldPoints -= absorbed;

        int remainingDamage = damage - absorbed;

        System.out.println(
            "Shield absorbed " + absorbed + " damage."
        );

        if (remainingDamage > 0) {
            proceed(warrior, remainingDamage);
        }
    }

    after(BaseWarrior warrior):
        execution(void BaseWarrior+.info())
        && this(warrior) {

        System.out.println("Shield: " + warrior.shieldPoints);
    }
}