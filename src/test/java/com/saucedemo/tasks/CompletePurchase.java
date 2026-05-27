package com.saucedemo.tasks;

import com.saucedemo.interactions.SafeClick;
import com.saucedemo.userinterfaces.CheckoutOverviewPage;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class CompletePurchase implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                SafeClick.on(CheckoutOverviewPage.FINISH_BUTTON)
        );
    }

    public static CompletePurchase now() {
        return Tasks.instrumented(CompletePurchase.class);
    }
}
