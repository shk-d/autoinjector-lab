package org.example.injector;

import org.example.app.MyApplication;
import org.example.services.Printer;
import org.example.services.Greeter;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InjectorTest {

    @Test
    void testInjection() {
        Injector injector = new Injector();
        MyApplication app = injector.inject(new MyApplication());

        assertNotNull(app);
        assertDoesNotThrow(app::run);
    }

    @Test
    void testFieldsAreInjected() {
        Injector injector = new Injector();
        MyApplication app = injector.inject(new MyApplication());

        try {
            var printerField = app.getClass().getDeclaredField("printer");
            var greeterField = app.getClass().getDeclaredField("greeter");

            printerField.setAccessible(true);
            greeterField.setAccessible(true);

            Object printer = printerField.get(app);
            Object greeter = greeterField.get(app);

            assertNotNull(printer);
            assertNotNull(greeter);
            assertTrue(printer instanceof Printer);
            assertTrue(greeter instanceof Greeter);

        } catch (Exception e) {
            fail("Reflection failed: " + e.getMessage());
        }
    }
}
