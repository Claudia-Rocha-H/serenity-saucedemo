package com.saucedemo.questions;

import com.saucedemo.ui.CheckoutCompletePage;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class OrderConfirmationQuestion implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {

        String header = CheckoutCompletePage.COMPLETE_HEADER
                .resolveFor(actor)
            .getText();

        String details = CheckoutCompletePage.COMPLETE_TEXT
            .resolveFor(actor)
            .getText();

        String normalizedHeader = header == null ? "" : header.trim().toLowerCase();
        String normalizedDetails = details == null ? "" : details.trim().toLowerCase();

        boolean hasConfirmationHeader = normalizedHeader.contains("thank you");
        boolean hasDispatchDetails = normalizedDetails.contains("dispatch")
            || normalizedDetails.contains("arrive")
            || normalizedDetails.contains("pony");

        return hasConfirmationHeader && hasDispatchDetails;
    }

    public static OrderConfirmationQuestion displayed() {
        return new OrderConfirmationQuestion();
    }
}
