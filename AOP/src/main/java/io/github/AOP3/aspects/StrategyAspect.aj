package io.github.AOP3.aspects;

import io.github.AOP3.punic.*;
import io.github.AOP3.strategy.AttackStrategy;

public aspect StrategyAspect {

    private AttackStrategy BaseWarrior.attackStrategy;

    public void BaseWarrior.setAttackStrategy(
            AttackStrategy strategy) {

        this.attackStrategy = strategy;
    }

    public void BaseWarrior.attack(Warrior target) {

        if (attackStrategy == null) {
            System.out.println(
                getName() + " have no weapon or strategy to attack!"
            );

            return;
        }

        attackStrategy.attack(this, target);
    }
}