package com.ticketrush.automation.stepdefinitions;

import com.ticketrush.automation.models.EventPayload;
import com.ticketrush.automation.questions.EventDetails;
import com.ticketrush.automation.questions.ResponseCode;
import com.ticketrush.automation.tasks.CreateEvent;
import com.ticketrush.automation.tasks.DeleteEvent;
import com.ticketrush.automation.tasks.GetEvent;
import com.ticketrush.automation.tasks.UpdateEvent;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.assertj.core.api.Assertions.assertThat;

public class EventCrudStepDefinitions {

    private static final String BASE_URL = "http://localhost:8002";
    private static final String EVENT_ID = "eventId";
    private static final String STARTS_AT = "2099-12-31T20:00:00Z";

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("the event service is available")
    public void theEventServiceIsAvailable() {
        OnStage.theActorCalled("Consumer").whoCan(CallAnApi.at(BASE_URL));
    }

    @When("the consumer registers an event named {string}")
    public void theConsumerRegistersAnEventNamed(String eventName) {
        EventPayload payload = new EventPayload(eventName, STARTS_AT);
        theActorInTheSpotlight().attemptsTo(CreateEvent.withData(payload));
    }

    @Then("the system confirms the creation and returns a unique identifier")
    public void theSystemConfirmsTheCreationAndReturnsAUniqueIdentifier() {
        Actor actor = theActorInTheSpotlight();
        int statusCode = actor.asksFor(ResponseCode.returned());
        assertThat(statusCode).isBetween(200, 299);

        String id = actor.asksFor(EventDetails.field("id"));
        assertThat(id).isNotNull().isNotEmpty();
        actor.remember(EVENT_ID, id);
    }

    @When("the consumer queries the event by its identifier")
    public void theConsumerQueriesTheEventByItsIdentifier() {
        Actor actor = theActorInTheSpotlight();
        String id = actor.recall(EVENT_ID);
        actor.attemptsTo(GetEvent.withId(id));
    }

    @Then("the event name matches {string}")
    public void theEventNameMatches(String expectedName) {
        Actor actor = theActorInTheSpotlight();
        int statusCode = actor.asksFor(ResponseCode.returned());
        assertThat(statusCode).isBetween(200, 299);

        String actualName = actor.asksFor(EventDetails.field("name"));
        assertThat(actualName).isEqualTo(expectedName);
    }

    @When("the consumer updates the event name to {string}")
    public void theConsumerUpdatesTheEventNameTo(String newName) {
        Actor actor = theActorInTheSpotlight();
        String id = actor.recall(EVENT_ID);
        EventPayload payload = new EventPayload(newName, STARTS_AT);
        actor.attemptsTo(UpdateEvent.withIdAndData(id, payload));
    }

    @Then("the system confirms the update and the name reflects the new value")
    public void theSystemConfirmsTheUpdateAndTheNameReflectsTheNewValue() {
        Actor actor = theActorInTheSpotlight();
        int statusCode = actor.asksFor(ResponseCode.returned());
        assertThat(statusCode).isBetween(200, 299);

        String actualName = actor.asksFor(EventDetails.field("name"));
        assertThat(actualName).isEqualTo("Updated Test Event");
    }

    @When("the consumer deletes the event by its identifier")
    public void theConsumerDeletesTheEventByItsIdentifier() {
        Actor actor = theActorInTheSpotlight();
        String id = actor.recall(EVENT_ID);
        actor.attemptsTo(DeleteEvent.withId(id));
    }

    @Then("the system confirms the deletion was successful")
    public void theSystemConfirmsTheDeletionWasSuccessful() {
        int statusCode = theActorInTheSpotlight().asksFor(ResponseCode.returned());
        assertThat(statusCode).isBetween(200, 299);
    }
}
