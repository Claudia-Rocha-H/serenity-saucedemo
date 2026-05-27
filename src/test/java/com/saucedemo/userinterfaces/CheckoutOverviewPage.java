package com.saucedemo.userinterfaces;

import org.openqa.selenium.By;

import net.serenitybdd.screenplay.targets.Target;

public class CheckoutOverviewPage {

    public static final Target FINISH_BUTTON =
            Target.the("botón finalizar")
                    .located(By.id("finish"));
}
