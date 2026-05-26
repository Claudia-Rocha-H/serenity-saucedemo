package com.saucedemo.tasks;

import com.saucedemo.interactions.Pause;
import com.saucedemo.interactions.SafeClick;

import com.saucedemo.userinterfaces.CartPage;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class RemoveProduct implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(

                Pause.forSeconds(1),

                SafeClick.on(CartPage.REMOVE_BIKE_LIGHT),

                Pause.forSeconds(2)
        );
    }

    public static RemoveProduct fromCart() {
        return Tasks.instrumented(RemoveProduct.class);
    }
}