package handlers;

import core.Event;

public abstract class EventHandlerTemplate {
    public final void handleEvent(Event e) {
        preHandle(e);
        handleSpecific(e);
        postHandle(e);
    }
    private void preHandle(Event e) { /* shared steps */ }
    protected abstract void handleSpecific(Event e);
    private void postHandle(Event e) { /* cleanup if needed */ }
}
