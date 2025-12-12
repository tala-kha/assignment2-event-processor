
package processing;

public class EncryptDecorator extends EventDataDecorator {
    public EncryptDecorator(EventData wrappee) { super(wrappee); }
    public String getData() { return "ENC(" + wrappee.getData() + ")"; }
}
