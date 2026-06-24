package com.interviewlab.backend.patterns;

public final class AppConfigSingleton {
    private static final AppConfigSingleton INSTANCE = new AppConfigSingleton();
    private final String appName = "Interview Lab";

    private AppConfigSingleton() {
    }

    public static AppConfigSingleton getInstance() {
        return INSTANCE;
    }

    public String appName() {
        return appName;
    }
}
