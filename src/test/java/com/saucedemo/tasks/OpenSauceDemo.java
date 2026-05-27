package com.saucedemo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

public class OpenSauceDemo implements Task {

    private final String url = "https://www.saucedemo.com/";

    @Override
    public <T extends Actor> void performAs(T actor) {

        BrowseTheWeb.as(actor).getDriver().get(url);
    }

    public static OpenSauceDemo now() {
        return Tasks.instrumented(OpenSauceDemo.class);
    }
}
