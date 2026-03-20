package com.ticketrush.automation.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Delete;

public class DeleteEvent implements Task {

    private final String eventId;

    public DeleteEvent(String eventId) {
        this.eventId = eventId;
    }

    public static Performable withId(String eventId) {
        return new DeleteEvent(eventId);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Delete.from("/api/events/{id}")
                        .with(request -> request.pathParam("id", eventId))
        );
    }
}
