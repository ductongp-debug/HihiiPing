package androidx.core.app;

// Decompiled from: Landroidx/core/app/AppLaunchChecker;
public class AppLaunchChecker {

    // --- Static Fields ---
    private static java.lang.String KEY_STARTED_FROM_LAUNCHER;
    private static java.lang.String SHARED_PREFS_NAME;

    static {
        v0 = "startedFromLauncher";
        androidx.core.app.AppLaunchChecker.KEY_STARTED_FROM_LAUNCHER = v0; // static java.lang.String
        v0 = "android.support.AppLaunchChecker";
        androidx.core.app.AppLaunchChecker.SHARED_PREFS_NAME = v0; // static java.lang.String
        return;
    }

    public void AppLaunchChecker() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static boolean hasStartedFromLauncher(android.content.Context p0) {
        v3 = p0;
        v0 = "android.support.AppLaunchChecker";
        v1 = 0;
        // virtual: android.content.Context.getSharedPreferences -> android.content.SharedPreferences
        result = android.content.Context.getSharedPreferences(v3, v0, v1);
        v0 = result;
        v2 = "startedFromLauncher";
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v0, v2, v1);
        v0 = result;
        return v0;
    }

    public static void onActivityCreate(android.app.Activity p0) {
        v5 = p0;
        v0 = "android.support.AppLaunchChecker";
        v1 = 0;
        // virtual: android.app.Activity.getSharedPreferences -> android.content.SharedPreferences
        result = android.app.Activity.getSharedPreferences(v5, v0, v1);
        v0 = result;
        v2 = "startedFromLauncher";
        // interface: android.content.SharedPreferences.getBoolean -> boolean
        result = android.content.SharedPreferences.getBoolean(v0, v2, v1);
        v1 = result;
        if (v1 == null) goto L_0028;
        return;
        // virtual: android.app.Activity.getIntent -> android.content.Intent
        result = android.app.Activity.getIntent(v5);
        v1 = result;
        if (v1 != null) goto L_0036;
        return;
        // virtual: android.content.Intent.getAction -> java.lang.String
        result = android.content.Intent.getAction(v1);
        v3 = result;
        v4 = "android.intent.action.MAIN";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v3);
        v3 = result;
        if (v3 == null) goto L_008c;
        v3 = "android.intent.category.LAUNCHER";
        // virtual: android.content.Intent.hasCategory -> boolean
        result = android.content.Intent.hasCategory(v1, v3);
        v3 = result;
        if (v3 != null) goto L_0074;
        v3 = "android.intent.category.LEANBACK_LAUNCHER";
        // virtual: android.content.Intent.hasCategory -> boolean
        result = android.content.Intent.hasCategory(v1, v3);
        v3 = result;
        if (v3 == null) goto L_008c;
        // interface: android.content.SharedPreferences.edit -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences.edit(v0);
        v3 = result;
        v4 = 1;
        // interface: android.content.SharedPreferences$Editor.putBoolean -> android.content.SharedPreferences$Editor
        result = android.content.SharedPreferences$Editor.putBoolean(v3, v2, v4);
        v2 = result;
        android.content.SharedPreferences$Editor.apply(v2);
        return;
    }

}
