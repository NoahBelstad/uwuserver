package com.noahbelstad.uwuserver.config;

public final class UwuServerConfig {
    private static volatile boolean enabled = true;

    private UwuServerConfig() {
    }

    public static boolean isEnabled() {
        return enabled;
    }

    public static void setEnabled(boolean value) {
        enabled = value;
    }
}
