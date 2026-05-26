package com.saucedemo.tasks;

import com.saucedemo.interactions.Pause;
import com.saucedemo.interactions.SafeClick;

import com.saucedemo.userinterfaces.InventoryPage;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class OpenCart implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(

                Pause.forSeconds(1),

                SafeClick.on(InventoryPage.CART_BUTTON),

                Pause.forSeconds(2)
        );
    }

    public static OpenCart now() {
        return Tasks.instrumented(OpenCart.class);
    }
}