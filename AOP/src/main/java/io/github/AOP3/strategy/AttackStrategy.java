package io.github.AOP3.strategy;

import io.github.AOP3.punic.Warrior;

public interface AttackStrategy {
    void attack(Warrior attacker, Warrior target);
}
