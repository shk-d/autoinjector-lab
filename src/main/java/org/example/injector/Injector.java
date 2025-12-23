package org.example.injector;

import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.Properties;

public class Injector {

    private final Properties properties = new Properties();

    public Injector() {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("config.properties")) {
            if (is == null) throw new RuntimeException("config.properties not found");
            properties.load(is);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public <T> T inject(T obj) {
        for (Field field : obj.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(AutoInjectable.class)) {
                String interfaceName = field.getType().getName();
                String implName = properties.getProperty(interfaceName);
                if (implName == null) throw new RuntimeException("No implementation for " + interfaceName);

                try {
                    Object impl = Class.forName(implName).getDeclaredConstructor().newInstance();
                    field.setAccessible(true);
                    field.set(obj, impl);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return obj;
    }
}
