package com.ticketrush.automation.tasks;

import com.ticketrush.automation.models.EventPayload;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Post;

public class CreateEvent implements Task {

    private final EventPayload payload;

    public CreateEvent(EventPayload payload) {
        this.payload = payload;
    }

    public static Performable withData(EventPayload payload) {
        return new CreateEvent(payload);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Post.to("/api/events")
                        .with(request -> request
                                .header("Content-Type", "application/json")
                                .body(payload))
        );
    }
}
