package org.example.impl;

import org.example.services.Greeter;

public class FriendlyGreeter implements Greeter {
    @Override
    public void greet() {
        System.out.println("Hello, friend!");
    }
}
