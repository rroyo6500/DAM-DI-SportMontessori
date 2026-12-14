package net.rroyo.sportmontessori.events;

import net.rroyo.sportmontessori.interfaces.SportEventListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EventHandler {

    private static final Map<Class<? extends Event>, List<SportEventListener>> listeners = new HashMap<>();

    private EventHandler() {}

    public static void registerEventType(Class<? extends Event> eventType) {
        listeners.put(eventType, new ArrayList<>());
    }

    public static void subscribe(Class<? extends Event> eventClass, SportEventListener listener) {
        List<SportEventListener> eventListeners = listeners.get(eventClass);
        if (eventListeners != null) {
            eventListeners.add(listener);
        }
    }

    public static void subscribe(Class<? extends Event> eventClass, String eventType, SportEventListener listener) {
        subscribe(eventClass, e -> {
            if (e.getEventType().equals(eventType)) {
                listener.onEvent(e);
            }
        });
    }

    public static void send(Event event) {
        List<SportEventListener> eventListeners = listeners.get(event.getClass());
        if (eventListeners != null) {
            for (SportEventListener listener : eventListeners) {
                listener.onEvent(event);
            }
        }
    }

}