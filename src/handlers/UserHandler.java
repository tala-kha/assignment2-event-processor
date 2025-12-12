package handlers;

import core.Event;

public class UserHandler extends EventHandlerTemplate {
    protected void handleSpecific(Event e) {
        System.out.println("[USER] user-specific step for " + e.getId());
    }
}
