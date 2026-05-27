package com.saucedemo.userinterfaces;

import org.openqa.selenium.By;

import net.serenitybdd.screenplay.targets.Target;

public class CheckoutCompletePage {

    public static final Target COMPLETE_HEADER =
            Target.the("mensaje de orden completada")
                    .located(By.className("complete-header"));
}
