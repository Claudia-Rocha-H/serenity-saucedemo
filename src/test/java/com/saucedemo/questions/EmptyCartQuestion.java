package com.saucedemo.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class EmptyCartQuestion implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {

        return com.saucedemo.questions.CartItemCount.value()
                .answeredBy(actor) == 0;
    }

    public static EmptyCartQuestion isEmpty() {
        return new EmptyCartQuestion();
    }
}
