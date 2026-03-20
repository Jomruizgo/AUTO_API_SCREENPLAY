Feature: Event lifecycle management

  Scenario: Complete CRUD cycle for an event
    Given the event service is available
    When the consumer registers an event named "Automated Test Event"
    Then the system confirms the creation and returns a unique identifier

    When the consumer queries the event by its identifier
    Then the event name matches "Automated Test Event"

    When the consumer updates the event name to "Updated Test Event"
    Then the system confirms the update and the name reflects the new value

    When the consumer deletes the event by its identifier
    Then the system confirms the deletion was successful
