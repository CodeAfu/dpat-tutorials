package com.ias.factory.logger;

public class LoggerFactory {

    private Logger logger;

    public LoggerFactory() {}

    public LoggerFactory(boolean isFileLogger) {
        createLogger(isFileLogger);
    }
    
    public void createLogger(boolean isFileLogger) {
        if (isFileLogger) {
            logger = new FileLogger();
        } else {
            logger = new ConsoleLogger();
        }
    }

    public Logger getLogger() {
        return this.logger;
    }
}
