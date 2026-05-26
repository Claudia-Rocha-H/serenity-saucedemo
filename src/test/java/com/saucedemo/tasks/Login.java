package com.saucedemo.tasks;

import com.saucedemo.interactions.Pause;
import com.saucedemo.interactions.SafeClick;
import com.saucedemo.interactions.WaitForVisibility;

import com.saucedemo.userinterfaces.LoginPage;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

import net.serenitybdd.screenplay.actions.Enter;

public class Login implements Task {

    private final String username;
    private final String password;

    public Login(String username, String password) {

        this.username = username;
        this.password = password;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(

                WaitForVisibility.of(LoginPage.USERNAME),

                Enter.theValue(username)
                        .into(LoginPage.USERNAME),

                Pause.forSeconds(1),

                Enter.theValue(password)
                        .into(LoginPage.PASSWORD),

                Pause.forSeconds(1),

                SafeClick.on(LoginPage.LOGIN_BUTTON),

                Pause.forSeconds(2)
        );
    }

    public static Login withCredentials(
            String username,
            String password
    ) {

        return Tasks.instrumented(
                Login.class,
                username,
                password
        );
    }
}