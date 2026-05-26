package com.saucedemo.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class InventoryPage {

    public static final Target ADD_BACKPACK =
            Target.the("agregar backpack")
                    .located(By.id("add-to-cart-sauce-labs-backpack"));

    public static final Target ADD_BIKE_LIGHT =
            Target.the("agregar bike light")
                    .located(By.id("add-to-cart-sauce-labs-bike-light"));

    public static final Target CART_BUTTON =
            Target.the("botón carrito")
                    .located(By.className("shopping_cart_link"));
}