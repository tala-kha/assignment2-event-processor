package processing;

public class BasicEventData implements EventData {
    private String data;
    public BasicEventData(String data) { this.data = data; }
    public String getData() { return data; }
}
