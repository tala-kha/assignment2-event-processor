package processing;

public class CompressDecorator extends EventDataDecorator {
    public CompressDecorator(EventData wrappee) { super(wrappee); }
    public String getData() { return "CMP(" + wrappee.getData() + ")"; }
}
