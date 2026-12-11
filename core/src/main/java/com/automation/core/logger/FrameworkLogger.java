package com.automation.core.logger;

import java.util.logging.Logger;

public final class FrameworkLogger {

    private static final Logger LOGGER =
            Logger.getLogger(FrameworkLogger.class.getName());

    private FrameworkLogger() {
    }

    public static void info(String message) {
        LOGGER.info(message);
    }

    public static void warning(String message) {
        LOGGER.warning(message);
    }

    public static void error(String message) {
        LOGGER.severe(message);
    }
}
