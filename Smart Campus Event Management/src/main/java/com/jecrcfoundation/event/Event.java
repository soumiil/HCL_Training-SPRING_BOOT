package com.jecrcfoundation.event;

public interface Event {

    default String getEventName() {
        return this.getClass().getSimpleName();
    }
}
