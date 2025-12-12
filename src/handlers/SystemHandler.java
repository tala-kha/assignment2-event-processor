package handlers;

import core.Event;

public class SystemHandler extends EventHandlerTemplate {
    protected void handleSpecific(Event e) {
        System.out.println("[SYSTEM] system audit log " + e.getId());
    }
}
