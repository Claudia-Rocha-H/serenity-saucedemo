package com.saucedemo.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;

public class Pause implements Interaction {

    private static final long MILLISECONDS_PER_SECOND = 150L;
    private static final long MINIMUM_DELAY_MS = 100L;
    private static final long MAXIMUM_DELAY_MS = 500L;

    private final int seconds;

    public Pause(int seconds) {
        this.seconds = seconds;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        try {
            long delay = seconds * MILLISECONDS_PER_SECOND;
            long boundedDelay = Math.max(MINIMUM_DELAY_MS, Math.min(delay, MAXIMUM_DELAY_MS));

            Thread.sleep(boundedDelay);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static Pause forSeconds(int seconds) {
        return Tasks.instrumented(Pause.class, seconds);
    }
}