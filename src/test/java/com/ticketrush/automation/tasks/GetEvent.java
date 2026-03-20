package com.ticketrush.automation.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;

public class GetEvent implements Task {

    private final String eventId;

    public GetEvent(String eventId) {
        this.eventId = eventId;
    }

    public static Performable withId(String eventId) {
        return new GetEvent(eventId);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Get.resource("/api/events/{id}")
                        .with(request -> request.pathParam("id", eventId))
        );
    }
}
