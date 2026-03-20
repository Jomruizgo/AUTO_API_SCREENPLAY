package com.ticketrush.automation.models;

public class EventPayload {

    private final String name;
    private final String startsAt;

    public EventPayload(String name, String startsAt) {
        this.name = name;
        this.startsAt = startsAt;
    }

    public String getName() {
        return name;
    }

    public String getStartsAt() {
        return startsAt;
    }
}
