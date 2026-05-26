package com.saucedemo.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;

import net.serenitybdd.screenplay.targets.Target;

import net.serenitybdd.screenplay.actions.Click;

public class SafeClick implements Interaction {

    private final Target target;

    public SafeClick(Target target) {
        this.target = target;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(

                WaitForVisibility.of(target),

                Click.on(target)
        );
    }

    public static SafeClick on(Target target) {
        return Tasks.instrumented(
                SafeClick.class,
                target
        );
    }
}