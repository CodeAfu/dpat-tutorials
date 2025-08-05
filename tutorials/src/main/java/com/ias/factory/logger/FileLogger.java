package com.ias.factory.logger;

public class FileLogger implements Logger {

    @Override
    public void log(String message) {
        System.out.println("Logging to file...");
        System.out.println(message);
    }
}
