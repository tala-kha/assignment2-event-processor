package utils;

import core.Event;

public class Logger implements EventListener {
    public void onEvent(Event e) {
        System.out.println("[LOG] Processed event " + e.getId() + " type " + e.getType());
    }
}
