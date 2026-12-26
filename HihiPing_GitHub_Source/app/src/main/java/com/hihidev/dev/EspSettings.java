package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/EspSettings;
public class EspSettings {

    // --- Static Fields ---
    private static java.lang.String KEY_AIM_LAG;
    private static java.lang.String KEY_AIM_MAGNET;
    private static java.lang.String KEY_AUTO_FREEZE;
    private static java.lang.String KEY_ESP_ENABLED;
    private static java.lang.String KEY_MOCO_ESP;
    private static java.lang.String KEY_SCOPE_FREEZE;
    private static java.lang.String KEY_SHOW_BOX;
    private static java.lang.String KEY_SHOW_LINE;
    private static java.lang.String KEY_SHOW_SKELETON;
    private static java.lang.String PREFS_NAME;

    static {
        v0 = "key_aim_lag";
        com.hihidev.dev.EspSettings.KEY_AIM_LAG = v0; // static java.lang.String
        v0 = "key_aim_magnet";
        com.hihidev.dev.EspSettings.KEY_AIM_MAGNET = v0; // static java.lang.String
        v0 = "key_auto_freeze";
        com.hihidev.dev.EspSettings.KEY_AUTO_FREEZE = v0; // static java.lang.String
        v0 = "key_esp_enabled";
        com.hihidev.dev.EspSettings.KEY_ESP_ENABLED = v0; // static java.lang.String
        v0 = "key_moco_esp";
        com.hihidev.dev.EspSettings.KEY_MOCO_ESP = v0; // static java.lang.String
        v0 = "key_scope_freeze";
        com.hihidev.dev.EspSettings.KEY_SCOPE_FREEZE = v0; // static java.lang.String
        v0 = "key_show_box";
        com.hihidev.dev.EspSettings.KEY_SHOW_BOX = v0; // static java.lang.String
        v0 = "key_show_line";
        com.hihidev.dev.EspSettings.KEY_SHOW_LINE = v0; // static java.lang.String
        v0 = "key_show_skeleton";
        com.hihidev.dev.EspSettings.KEY_SHOW_SKELETON = v0; // static java.lang.String
        v0 = "EspSettingsPrefs";
        com.hihidev.dev.EspSettings.PREFS_NAME = v0; // static java.lang.String
        return;
    }

    public void EspSettings() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static boolean isAimLagEnabled(android.content.Context p0) {
        v3 = p0;
        v0 = 0;
        if (v3 != null) goto L_000c;
        return v0;
        v1 = "EspSettingsPrefs";
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(v3, v1, v0);
        v1 = result;
        v2 = "key_aim_lag";
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v1, v2, v0);
        v0 = result;
        return v0;
    }

    public static boolean isAutoFreeze(android.content.Context p0) {
        v3 = p0;
        v0 = 0;
        if (v3 != null) goto L_000c;
        return v0;
        v1 = "EspSettingsPrefs";
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(v3, v1, v0);
        v1 = result;
        v2 = "key_auto_freeze";
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v1, v2, v0);
        v0 = result;
        return v0;
    }

    public static boolean isEspEnabled(android.content.Context p0) {
        v3 = p0;
        v0 = 0;
        if (v3 != null) goto L_000c;
        return v0;
        v1 = "EspSettingsPrefs";
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(v3, v1, v0);
        v0 = result;
        v1 = 1;
        v2 = "key_esp_enabled";
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v0, v2, v1);
        v1 = result;
        return v1;
    }

    public static boolean isFreeze(android.content.Context p0) {
        v1 = p0;
        // static: com.hihidev.dev.FreezeController.isFreezeActive -> boolean
        result = com.hihidev.dev.FreezeController.isFreezeActive();
        v0 = result;
        return v0;
    }

    public static boolean isFreezeFiring(android.content.Context p0) {
        v1 = p0;
        // static: com.hihidev.dev.FreezeController.isFreezeActive -> boolean
        result = com.hihidev.dev.FreezeController.isFreezeActive();
        v0 = result;
        return v0;
    }

    public static boolean isMagnetEnabled(android.content.Context p0) {
        v3 = p0;
        v0 = 0;
        if (v3 != null) goto L_000c;
        return v0;
        v1 = "EspSettingsPrefs";
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(v3, v1, v0);
        v1 = result;
        v2 = "key_aim_magnet";
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v1, v2, v0);
        v0 = result;
        return v0;
    }

    public static boolean isMocoEsp(android.content.Context p0) {
        v3 = p0;
        v0 = 0;
        if (v3 != null) goto L_000c;
        return v0;
        v1 = "EspSettingsPrefs";
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(v3, v1, v0);
        v0 = result;
        v1 = 1;
        v2 = "key_moco_esp";
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v0, v2, v1);
        v1 = result;
        return v1;
    }

    public static boolean isScopeFreeze(android.content.Context p0) {
        v3 = p0;
        v0 = 0;
        if (v3 != null) goto L_000c;
        return v0;
        v1 = "EspSettingsPrefs";
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(v3, v1, v0);
        v1 = result;
        v2 = "key_scope_freeze";
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v1, v2, v0);
        v0 = result;
        return v0;
    }

    public static boolean isShowBox(android.content.Context p0) {
        v3 = p0;
        v0 = 0;
        if (v3 != null) goto L_000c;
        return v0;
        v1 = "EspSettingsPrefs";
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(v3, v1, v0);
        v0 = result;
        v1 = 1;
        v2 = "key_show_box";
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v0, v2, v1);
        v1 = result;
        return v1;
    }

    public static boolean isShowLine(android.content.Context p0) {
        v3 = p0;
        v0 = 0;
        if (v3 != null) goto L_000c;
        return v0;
        v1 = "EspSettingsPrefs";
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(v3, v1, v0);
        v0 = result;
        v1 = 1;
        v2 = "key_show_line";
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v0, v2, v1);
        v1 = result;
        return v1;
    }

    public static boolean isShowSkeleton(android.content.Context p0) {
        v3 = p0;
        v0 = 1;
        if (v3 != null) goto L_000c;
        return v0;
        v1 = 0;
        v2 = "EspSettingsPrefs";
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(v3, v2, v1);
        v1 = result;
        v2 = "key_show_skeleton";
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v1, v2, v0);
        v0 = result;
        return v0;
    }

    public static void setAimLagEnabled(android.content.Context p0, boolean p1) {
        v3 = p0;
        v4 = p1;
        if (v3 == null) goto L_0038;
        v0 = 0;
        v1 = "EspSettingsPrefs";
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(v3, v1, v0);
        v0 = result;
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(v0);
        v1 = result;
        v2 = "key_aim_lag";
        // interface: android.content.SharedPreferences$Editor.putBoolean -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putBoolean(v1, v2, v4);
        v1 = result;
        android.content.SharedPreferences$Editor.apply(v1);
        com.hihidev.dev.FreezeController.setAimLag(v4);
        com.hihidev.dev.NativeBridge.setAimLagEnabledNative(v4);
        return;
    }

    public static void setAutoFreeze(android.content.Context p0, boolean p1) {
        v3 = p0;
        v4 = p1;
        if (v3 == null) goto L_0038;
        v0 = 0;
        v1 = "EspSettingsPrefs";
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(v3, v1, v0);
        v0 = result;
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(v0);
        v1 = result;
        v2 = "key_auto_freeze";
        // interface: android.content.SharedPreferences$Editor.putBoolean -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putBoolean(v1, v2, v4);
        v1 = result;
        android.content.SharedPreferences$Editor.apply(v1);
        com.hihidev.dev.FreezeController.setAutoFreeze(v4);
        com.hihidev.dev.NativeBridge.setAutoFreezeNative(v4);
        return;
    }

    public static void setEspEnabled(android.content.Context p0, boolean p1) {
        v3 = p0;
        v4 = p1;
        if (v3 != null) goto L_000e;
        return;
        v0 = 0;
        v1 = "EspSettingsPrefs";
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(v3, v1, v0);
        v0 = result;
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(v0);
        v1 = result;
        v2 = "key_esp_enabled";
        // interface: android.content.SharedPreferences$Editor.putBoolean -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putBoolean(v1, v2, v4);
        v1 = result;
        android.content.SharedPreferences$Editor.apply(v1);
        return;
    }

    public static void setMagnetEnabled(android.content.Context p0, boolean p1) {
        v3 = p0;
        v4 = p1;
        if (v3 == null) goto L_0038;
        v0 = 0;
        v1 = "EspSettingsPrefs";
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(v3, v1, v0);
        v0 = result;
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(v0);
        v1 = result;
        v2 = "key_aim_magnet";
        // interface: android.content.SharedPreferences$Editor.putBoolean -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putBoolean(v1, v2, v4);
        v1 = result;
        android.content.SharedPreferences$Editor.apply(v1);
        com.hihidev.dev.NetworkFeatures.setMagnet(v4);
        return;
    }

    public static void setMocoEsp(android.content.Context p0, boolean p1) {
        v3 = p0;
        v4 = p1;
        if (v3 != null) goto L_000e;
        return;
        v0 = 0;
        v1 = "EspSettingsPrefs";
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(v3, v1, v0);
        v0 = result;
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(v0);
        v1 = result;
        v2 = "key_moco_esp";
        // interface: android.content.SharedPreferences$Editor.putBoolean -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putBoolean(v1, v2, v4);
        v1 = result;
        android.content.SharedPreferences$Editor.apply(v1);
        return;
    }

    public static void setScopeFreeze(android.content.Context p0, boolean p1) {
        v3 = p0;
        v4 = p1;
        if (v3 == null) goto L_0038;
        v0 = 0;
        v1 = "EspSettingsPrefs";
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(v3, v1, v0);
        v0 = result;
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(v0);
        v1 = result;
        v2 = "key_scope_freeze";
        // interface: android.content.SharedPreferences$Editor.putBoolean -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putBoolean(v1, v2, v4);
        v1 = result;
        android.content.SharedPreferences$Editor.apply(v1);
        com.hihidev.dev.FreezeController.setScopeFreeze(v4);
        com.hihidev.dev.NativeBridge.setScopeFreeze(v4);
        return;
    }

    public static void setShowBox(android.content.Context p0, boolean p1) {
        v3 = p0;
        v4 = p1;
        if (v3 != null) goto L_000e;
        return;
        v0 = 0;
        v1 = "EspSettingsPrefs";
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(v3, v1, v0);
        v0 = result;
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(v0);
        v1 = result;
        v2 = "key_show_box";
        // interface: android.content.SharedPreferences$Editor.putBoolean -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putBoolean(v1, v2, v4);
        v1 = result;
        android.content.SharedPreferences$Editor.apply(v1);
        return;
    }

    public static void setShowLine(android.content.Context p0, boolean p1) {
        v3 = p0;
        v4 = p1;
        if (v3 != null) goto L_000e;
        return;
        v0 = 0;
        v1 = "EspSettingsPrefs";
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(v3, v1, v0);
        v0 = result;
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(v0);
        v1 = result;
        v2 = "key_show_line";
        // interface: android.content.SharedPreferences$Editor.putBoolean -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putBoolean(v1, v2, v4);
        v1 = result;
        android.content.SharedPreferences$Editor.apply(v1);
        return;
    }

    public static void setShowSkeleton(android.content.Context p0, boolean p1) {
        v3 = p0;
        v4 = p1;
        if (v3 != null) goto L_000e;
        return;
        v0 = 0;
        v1 = "EspSettingsPrefs";
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(v3, v1, v0);
        v0 = result;
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(v0);
        v1 = result;
        v2 = "key_show_skeleton";
        // interface: android.content.SharedPreferences$Editor.putBoolean -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putBoolean(v1, v2, v4);
        v1 = result;
        android.content.SharedPreferences$Editor.apply(v1);
        return;
    }

}
