package org.example.impl;

import org.example.services.Printer;

public class ConsolePrinter implements Printer {
    @Override
    public void print(String message) {
        System.out.println("Console: " + message);
    }
}
