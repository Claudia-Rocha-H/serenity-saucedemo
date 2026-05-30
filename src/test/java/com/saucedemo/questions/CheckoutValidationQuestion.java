package com.saucedemo.questions;

import com.saucedemo.ui.CheckoutPage;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class CheckoutValidationQuestion implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {

        return CheckoutPage.ERROR_MESSAGE
                .resolveFor(actor)
                .getText();
    }

    public static CheckoutValidationQuestion errorMessage() {
        return new CheckoutValidationQuestion();
    }
}
