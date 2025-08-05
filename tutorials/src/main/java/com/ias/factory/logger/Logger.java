package com.ias.factory.logger;

// a)
// The factory method design patter delegates the responsibility of creating the 
// appropriate logger implementation to a factory class method

public interface Logger {
    void log(String message);
}
