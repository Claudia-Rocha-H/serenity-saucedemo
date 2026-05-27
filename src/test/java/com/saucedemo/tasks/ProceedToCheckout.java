package com.saucedemo.tasks;

import com.saucedemo.interactions.SafeClick;
import com.saucedemo.userinterfaces.CartPage;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class ProceedToCheckout implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                SafeClick.on(CartPage.CHECKOUT_BUTTON)
        );
    }

    public static ProceedToCheckout now() {
        return Tasks.instrumented(ProceedToCheckout.class);
    }
}
