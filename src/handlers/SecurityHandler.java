package handlers;

import core.Event;

public class SecurityHandler extends EventHandlerTemplate {
    protected void handleSpecific(Event e) {
        System.out.println("[SECURITY] extra analysis for " + e.getId());
        System.out.println("[SecurityMonitor] alert for " + e.getId());
    }
}
