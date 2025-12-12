package main;

import core.Event;
import utils.Dashboard;
import utils.Logger;

public class App {
    public static void main(String[] args) {
        Dashboard dash = new Dashboard();
        Logger log = new Logger();
        EventProcessor processor = new EventProcessor(dash, log);

        Event e1 = new Event("USER", "User login event");
        e1.setEncrypt(true);
        e1.setCompress(true);
        processor.process(e1);

        Event e2 = new Event("SECURITY", "Unauthorized access attempt");
        e2.setAddMetadata(true);
        e2.setMetadata("IP:192.168.1.1");
        processor.process(e2);

        Event e3 = new Event("SYSTEM", "System reboot event");
        processor.process(e3);
    }
}
