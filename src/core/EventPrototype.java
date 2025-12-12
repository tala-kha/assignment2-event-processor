package core;

public class EventPrototype {
    private Event event;

    public EventPrototype(Event event) { this.event = event; }

    public Event cloneEvent() {
        Event copy = new Event(event.getType(), event.getPayload());
        copy.setEncrypt(event.isEncrypt());
        copy.setCompress(event.isCompress());
        copy.setAddMetadata(event.isAddMetadata());
        copy.setMetadata(event.getMetadata());
        return copy;
    }
}
