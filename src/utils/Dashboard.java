package utils;

import core.Event;

public class Dashboard implements EventListener {
    public void onEvent(Event e) {
        System.out.println("[Dashboard] metrics updated for " + e.getId() + ", payload: " + e.getPayload());
    }
}
