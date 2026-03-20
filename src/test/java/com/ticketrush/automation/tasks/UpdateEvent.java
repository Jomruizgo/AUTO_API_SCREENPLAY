package com.ticketrush.automation.tasks;

import com.ticketrush.automation.models.EventPayload;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Put;

public class UpdateEvent implements Task {

    private final String eventId;
    private final EventPayload payload;

    public UpdateEvent(String eventId, EventPayload payload) {
        this.eventId = eventId;
        this.payload = payload;
    }

    public static Performable withIdAndData(String eventId, EventPayload payload) {
        return new UpdateEvent(eventId, payload);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Put.to("/api/events/{id}")
                        .with(request -> request
                                .pathParam("id", eventId)
                                .header("Content-Type", "application/json")
                                .body(payload))
        );
    }
}
