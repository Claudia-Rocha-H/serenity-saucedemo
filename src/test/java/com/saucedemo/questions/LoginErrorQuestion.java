package com.saucedemo.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import com.saucedemo.ui.LoginPage;

public class LoginErrorQuestion implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {

        return LoginPage.ERROR_MESSAGE
                .resolveFor(actor)
                .getText();
    }

    public static LoginErrorQuestion text() {
        return new LoginErrorQuestion();
    }
}