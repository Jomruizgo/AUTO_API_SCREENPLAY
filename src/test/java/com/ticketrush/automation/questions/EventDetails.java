package com.ticketrush.automation.questions;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class EventDetails implements Question<String> {

    private final String field;

    public EventDetails(String field) {
        this.field = field;
    }

    public static EventDetails field(String field) {
        return new EventDetails(field);
    }

    @Override
    public String answeredBy(Actor actor) {
        return SerenityRest.lastResponse().jsonPath().getString(field);
    }
}
