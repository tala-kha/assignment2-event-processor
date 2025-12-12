package handlers;

public class HandlerFactory {
    public static EventHandlerTemplate get(String type){
        switch(type){
            case "USER": return new UserHandler();
            case "SECURITY": return new SecurityHandler();
            case "SYSTEM": return new SystemHandler();
            default: return new SystemHandler();
        }
    }
}
