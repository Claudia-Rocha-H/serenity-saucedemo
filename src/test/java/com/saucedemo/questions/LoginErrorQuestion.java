package com.saucedemo.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import com.saucedemo.userinterfaces.LoginPage;

public class LoginErrorQuestion implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {

        return LoginPage.ERROR_MESSAGE
                .resolveFor(actor)
                .isVisible();
    }

    public static LoginErrorQuestion displayed() {
        return new LoginErrorQuestion();
    }
}