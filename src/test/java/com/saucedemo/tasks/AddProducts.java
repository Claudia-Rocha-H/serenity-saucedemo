package com.saucedemo.tasks;

import com.saucedemo.interactions.Pause;
import com.saucedemo.interactions.SafeClick;
import com.saucedemo.userinterfaces.InventoryPage;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class AddProducts implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(

                SafeClick.on(InventoryPage.ADD_BACKPACK),

                Pause.forSeconds(2),

                SafeClick.on(InventoryPage.ADD_BIKE_LIGHT),

                Pause.forSeconds(2)
        );
    }

    public static AddProducts toCart() {
        return Tasks.instrumented(AddProducts.class);
    }
}