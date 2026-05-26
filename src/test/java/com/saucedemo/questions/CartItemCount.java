package com.saucedemo.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import com.saucedemo.userinterfaces.CartPage;

public class CartItemCount implements Question<Integer> {

    @Override
    public Integer answeredBy(Actor actor) {

        return CartPage.CART_ITEMS
                .resolveAllFor(actor)
                .size();
    }

    public static CartItemCount value() {
        return new CartItemCount();
    }
}