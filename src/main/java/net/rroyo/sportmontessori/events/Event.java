package net.rroyo.sportmontessori.events;

import javax.swing.*;

public abstract class Event {

    private final String eventType;

    private final JPanel sourcePanel;

    private final Object[] data;

    public Event(String eventType, JPanel sourcePanel, Object... data) {
        this.eventType = eventType;
        this.sourcePanel = sourcePanel;
        this.data = data;
    }

    public JPanel getSourcePanel() {
        return sourcePanel;
    }

    public Object[] getData() {
        return data;
    }

    public String getEventType() {
        return eventType;
    }
}
