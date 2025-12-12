package processing;

import core.Event;

public class StrategyManager {
    private Event event;
    public StrategyManager(Event event) { this.event = event; }

    public String applyAll(String payload, Event event) {
        EventData data = new BasicEventData(payload);
        if(event.isEncrypt()) data = new EncryptDecorator(data);
        if(event.isCompress()) data = new CompressDecorator(data);
        if(event.isAddMetadata()) data = new MetadataDecorator(data, event.getMetadata());
        return data.getData();
    }
}
