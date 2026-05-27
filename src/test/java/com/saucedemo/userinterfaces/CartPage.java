package com.saucedemo.userinterfaces;

import org.openqa.selenium.By;

import net.serenitybdd.screenplay.targets.Target;

public class CartPage {

    public static final Target REMOVE_BIKE_LIGHT =
            Target.the("eliminar bike light")
                    .located(By.id("remove-sauce-labs-bike-light"));

    public static final Target CART_ITEMS =
            Target.the("productos del carrito")
                    .located(By.className("cart_item"));

    public static final Target CHECKOUT_BUTTON =
            Target.the("botón checkout")
                    .located(By.id("checkout"));
}