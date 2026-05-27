package com.saucedemo.tasks;

import com.saucedemo.interactions.Pause;
import com.saucedemo.interactions.SafeClick;
import com.saucedemo.userinterfaces.CheckoutPage;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;

public class FillCheckoutForm implements Task {

    private final String firstName;
    private final String lastName;
    private final String postalCode;

    public FillCheckoutForm(String firstName, String lastName, String postalCode) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.postalCode = postalCode;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Enter.theValue(firstName).into(CheckoutPage.FIRST_NAME),
                Enter.theValue(lastName).into(CheckoutPage.LAST_NAME),
                Enter.theValue(postalCode).into(CheckoutPage.POSTAL_CODE),
                Pause.forSeconds(1),
                SafeClick.on(CheckoutPage.CONTINUE_BUTTON),
                Pause.forSeconds(1)
        );
    }

    public static FillCheckoutForm withValidData() {
        return Tasks.instrumented(FillCheckoutForm.class, "Juan", "Perez", "12345");
    }

    public static FillCheckoutForm withInvalidData() {
        return Tasks.instrumented(FillCheckoutForm.class, "", "", "");
    }
}
