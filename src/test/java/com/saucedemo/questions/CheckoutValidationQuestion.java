package com.saucedemo.questions;

import com.saucedemo.userinterfaces.CheckoutPage;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class CheckoutValidationQuestion implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {

        return CheckoutPage.CONTINUE_BUTTON.resolveFor(actor).isVisible();
    }

    public static CheckoutValidationQuestion stillOnForm() {
        return new CheckoutValidationQuestion();
    }
}
