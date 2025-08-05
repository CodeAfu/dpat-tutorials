package com.ias.factory;

import com.ias.factory.logger.Logger;
import com.ias.factory.logger.LoggerFactory;

public class LoggerTest {
    public static void run() {
        LoggerFactory loggerFactory = new LoggerFactory(false);
        Logger logger = loggerFactory.getLogger();
        logger.log("Test log");
    }
}
