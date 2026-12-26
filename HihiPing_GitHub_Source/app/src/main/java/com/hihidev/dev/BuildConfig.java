package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/BuildConfig;
public final class BuildConfig {

    // --- Static Fields ---
    public static java.lang.String APPLICATION_ID;
    public static java.lang.String BUILD_GIT_HASH;
    public static final long BUILD_TIMESTAMP;
    public static java.lang.String BUILD_TYPE;
    public static java.lang.String CERT_PIN_SHA256;
    public static final boolean DEBUG;
    public static final boolean SECURE_RELEASE;
    public static java.lang.String STATUS_URL;
    public static final int VERSION_CODE;
    public static java.lang.String VERSION_NAME;

    static {
        v0 = "com.hihidev.dev";
        com.hihidev.dev.BuildConfig.APPLICATION_ID = v0; // static java.lang.String
        v0 = "";
        com.hihidev.dev.BuildConfig.BUILD_GIT_HASH = v0; // static java.lang.String
        v0 = "debug";
        com.hihidev.dev.BuildConfig.BUILD_TYPE = v0; // static java.lang.String
        v0 = "";
        com.hihidev.dev.BuildConfig.CERT_PIN_SHA256 = v0; // static java.lang.String
        v0 = "";
        com.hihidev.dev.BuildConfig.STATUS_URL = v0; // static java.lang.String
        v0 = "1.3";
        com.hihidev.dev.BuildConfig.VERSION_NAME = v0; // static java.lang.String
        v0 = "true";
        // static: java.lang.Boolean.parseBoolean -> boolean
        result = java.lang.Boolean.parseBoolean(v0);
        v0 = result;
        com.hihidev.dev.BuildConfig.DEBUG = v0; // static boolean
        return;
    }

    public void BuildConfig() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

}
