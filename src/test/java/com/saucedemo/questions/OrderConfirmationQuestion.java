package com.saucedemo.questions;

import com.saucedemo.userinterfaces.CheckoutCompletePage;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class OrderConfirmationQuestion implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {

        return CheckoutCompletePage.COMPLETE_HEADER
                .resolveFor(actor)
                .isVisible();
    }

    public static OrderConfirmationQuestion displayed() {
        return new OrderConfirmationQuestion();
    }
}
