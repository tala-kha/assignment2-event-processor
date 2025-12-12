package main;

import core.Event;
import core.EventPrototype;
import processing.StrategyManager;
import handlers.*;
import database.DatabaseProxy;
import utils.*;

import java.util.*; // Arrays, ArrayList

public class EventProcessor {

    private List<utils.EventListener> listeners = new ArrayList<>();
    private DatabaseProxy db = new DatabaseProxy();


    public EventProcessor(utils.EventListener... listeners) {
        this.listeners.addAll(Arrays.asList(listeners));
    }


    public void process(Event e){

        if(e.getPayload() == null || e.getPayload().isEmpty()){
            System.out.println("Invalid event");
            return;
        }


        EventPrototype proto = new EventPrototype(e);
        Event eventCopy = proto.cloneEvent();


        StrategyManager manager = new StrategyManager(eventCopy);
        String finalData = manager.applyAll(eventCopy.getPayload(), eventCopy);


        eventCopy.setId(System.currentTimeMillis() + "-" + finalData.hashCode());


        for(utils.EventListener listener : listeners) listener.onEvent(eventCopy);


        db.save(eventCopy.getId(), finalData);


        EventHandlerTemplate handler = HandlerFactory.get(eventCopy.getType());
        handler.handleEvent(eventCopy);
    }
}
