package io.github.AOP3.aspects;

import io.github.AOP3.punic.*;
import io.github.AOP3.strategy.*;

public aspect BuilderAspect {

    pointcut warriorCreation():
        execution(* io.github.AOP3.builder.*Builder.build());

    after() returning(Warrior warrior): warriorCreation() {

        if (warrior instanceof Archer) {
            warrior.setAttackStrategy(new BowAttackStrategy());
        }

        else if (warrior instanceof Horseman) {
            warrior.setAttackStrategy(new ShieldBashStrategy());
        }

        else if (warrior instanceof Infantryman) {
            warrior.setAttackStrategy(new SlashAttackStrategy());
        }
    }
}