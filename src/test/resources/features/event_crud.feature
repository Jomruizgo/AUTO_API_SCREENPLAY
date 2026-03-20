Feature: Event lifecycle management

  Scenario Outline: Complete CRUD cycle for an event
    Given the event service is available
    When the consumer registers an event named "<initialName>"
    Then the system confirms the creation and returns a unique identifier

    When the consumer queries the event by its identifier
    Then the event name matches "<initialName>"

    When the consumer updates the event name to "<updatedName>"
    Then the event name matches "<updatedName>"

    When the consumer deletes the event by its identifier
    Then the system confirms the deletion was successful

    Examples:
      | initialName          | updatedName          |
      | Automated Test Event | Updated Test Event   |
