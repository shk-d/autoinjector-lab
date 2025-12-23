package org.example;

import org.example.app.MyApplication;
import org.example.injector.Injector;

public class Main {
    public static void main(String[] args) {
        MyApplication app = new Injector().inject(new MyApplication());
        app.run();
    }
}
