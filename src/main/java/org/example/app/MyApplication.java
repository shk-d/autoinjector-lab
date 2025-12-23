package org.example.app;

import org.example.injector.AutoInjectable;
import org.example.services.Printer;
import org.example.services.Greeter;

public class MyApplication {

    @AutoInjectable
    private Printer printer;

    @AutoInjectable
    private Greeter greeter;

    public void run() {
        printer.print("Starting application...");
        greeter.greet();
    }
}
