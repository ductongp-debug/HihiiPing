package androidx.core.app;

// Decompiled from: Landroidx/core/app/NavUtils;
public final class NavUtils {

    // --- Static Fields ---
    public static java.lang.String PARENT_ACTIVITY;
    private static java.lang.String TAG;

    static {
        v0 = "android.support.PARENT_ACTIVITY";
        androidx.core.app.NavUtils.PARENT_ACTIVITY = v0; // static java.lang.String
        v0 = "NavUtils";
        androidx.core.app.NavUtils.TAG = v0; // static java.lang.String
        return;
    }

    private void NavUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.content.Intent getParentActivityIntent(android.app.Activity p0) {
        v6 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001e;
        // virtual: android.app.Activity.getParentActivityIntent -> android.content.Intent
        result = android.app.Activity.getParentActivityIntent(v6);
        v0 = result;
        if (v0 == null) goto L_001e;
        return v0;
        // static: androidx.core.app.NavUtils.getParentActivityName -> java.lang.String
        result = androidx.core.app.NavUtils.getParentActivityName(v6);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_002e;
        return v1;
        v2 = new android.content.ComponentName();
        v2 = /* new android.content.ComponentName(v6, v0); */ android.content.ComponentName.<init>(v2, v6, v0);
        // static: androidx.core.app.NavUtils.getParentActivityName -> java.lang.String
        result = androidx.core.app.NavUtils.getParentActivityName(v6, v2);
        v3 = result;
        if (v3 != null) goto L_004e;
        // static: android.content.Intent.makeMainActivity -> android.content.Intent
        result = android.content.Intent.makeMainActivity(v2);
        v1 = result;
        goto L_0060;
        v4 = new android.content.Intent();
        v4 = /* new android.content.Intent(); */ android.content.Intent.<init>(v4);
        // virtual: android.content.Intent.setComponent -> android.content.Intent
        result = android.content.Intent.setComponent(v4, v2);
        v1 = result;
        return v1;
        v3 = exception;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "getParentActivityIntent: bad parentActivityName '";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v0);
        v5 = "' in manifest";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v5 = "NavUtils";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v5, v4);
        return v1;
    }

    public static android.content.Intent getParentActivityIntent(android.content.Context p0, android.content.ComponentName p1) {
        v4 = p0;
        v5 = p1;
        // static: androidx.core.app.NavUtils.getParentActivityName -> java.lang.String
        result = androidx.core.app.NavUtils.getParentActivityName(v4, v5);
        v0 = result;
        if (v0 != null) goto L_0018;
        v1 = 0;
        return v1;
        v1 = new android.content.ComponentName();
        // virtual: android.content.ComponentName.getPackageName -> java.lang.String
        result = android.content.ComponentName.getPackageName(v5);
        v2 = result;
        v1 = /* new android.content.ComponentName(v2, v0); */ android.content.ComponentName.<init>(v1, v2, v0);
        // static: androidx.core.app.NavUtils.getParentActivityName -> java.lang.String
        result = androidx.core.app.NavUtils.getParentActivityName(v4, v1);
        v2 = result;
        if (v2 != null) goto L_0040;
        // static: android.content.Intent.makeMainActivity -> android.content.Intent
        result = android.content.Intent.makeMainActivity(v1);
        v3 = result;
        goto L_0052;
        v3 = new android.content.Intent();
        v3 = /* new android.content.Intent(); */ android.content.Intent.<init>(v3);
        // virtual: android.content.Intent.setComponent -> android.content.Intent
        result = android.content.Intent.setComponent(v3, v1);
        v3 = result;
        return v3;
    }

    public static android.content.Intent getParentActivityIntent(android.content.Context p0, java.lang.Class p1) {
        v4 = p0;
        v5 = p1;
        v0 = new android.content.ComponentName();
        v0 = /* new android.content.ComponentName(v4, v5); */ android.content.ComponentName.<init>(v0, v4, v5);
        // static: androidx.core.app.NavUtils.getParentActivityName -> java.lang.String
        result = androidx.core.app.NavUtils.getParentActivityName(v4, v0);
        v0 = result;
        if (v0 != null) goto L_0022;
        v1 = 0;
        return v1;
        v1 = new android.content.ComponentName();
        v1 = /* new android.content.ComponentName(v4, v0); */ android.content.ComponentName.<init>(v1, v4, v0);
        // static: androidx.core.app.NavUtils.getParentActivityName -> java.lang.String
        result = androidx.core.app.NavUtils.getParentActivityName(v4, v1);
        v2 = result;
        if (v2 != null) goto L_0042;
        // static: android.content.Intent.makeMainActivity -> android.content.Intent
        result = android.content.Intent.makeMainActivity(v1);
        v3 = result;
        goto L_0054;
        v3 = new android.content.Intent();
        v3 = /* new android.content.Intent(); */ android.content.Intent.<init>(v3);
        // virtual: android.content.Intent.setComponent -> android.content.Intent
        result = android.content.Intent.setComponent(v3, v1);
        v3 = result;
        return v3;
    }

    public static java.lang.String getParentActivityName(android.app.Activity p0) {
        v2 = p0;
        // virtual: android.app.Activity.getComponentName -> android.content.ComponentName
        result = android.app.Activity.getComponentName(v2);
        v0 = result;
        // static: androidx.core.app.NavUtils.getParentActivityName -> java.lang.String
        result = androidx.core.app.NavUtils.getParentActivityName(v2, v0);
        v0 = result;
        return v0;
        v0 = exception;
        v1 = new java.lang.IllegalArgumentException();
        v1 = /* new java.lang.IllegalArgumentException(v0); */ java.lang.IllegalArgumentException.<init>(v1, v0);
        throw v1;
    }

    public static java.lang.String getParentActivityName(android.content.Context p0, android.content.ComponentName p1) {
        v5 = p0;
        v6 = p1;
        // virtual: android.content.Context.getPackageManager -> android.content.pm.PackageManager
        result = android.content.Context.getPackageManager(v5);
        v0 = result;
        v1 = 128;
        // virtual: android.content.pm.PackageManager.getActivityInfo -> android.content.pm.ActivityInfo
        result = android.content.pm.PackageManager.getActivityInfo(v0, v6, v1);
        v1 = result;
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 16;
        if (v2 < v3) goto L_0032;
        v2 = v1.parentActivityName; // java.lang.String
        if (v2 == null) goto L_0032;
        return v2;
        v2 = v1.metaData; // android.os.Bundle
        v3 = 0;
        if (v2 != null) goto L_003e;
        return v3;
        v2 = v1.metaData; // android.os.Bundle
        v4 = "android.support.PARENT_ACTIVITY";
        // virtual: android.os.Bundle.getString -> java.lang.String
        result = android.os.Bundle.getString(v2, v4);
        v2 = result;
        if (v2 != null) goto L_0056;
        return v3;
        v3 = 0;
        // virtual: java.lang.String.charAt -> char
        result = java.lang.String.charAt(v2, v3);
        v3 = result;
        v4 = 46;
        if (v3 != v4) goto L_008e;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        // virtual: android.content.Context.getPackageName -> java.lang.String
        result = android.content.Context.getPackageName(v5);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v2 = result;
        return v2;
    }

    public static void navigateUpFromSameTask(android.app.Activity p0) {
        v4 = p0;
        // static: androidx.core.app.NavUtils.getParentActivityIntent -> android.content.Intent
        result = androidx.core.app.NavUtils.getParentActivityIntent(v4);
        v0 = result;
        if (v0 == null) goto L_0018;
        androidx.core.app.NavUtils.navigateUpTo(v4, v0);
        return;
        v1 = new java.lang.IllegalArgumentException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Activity ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v4);
        v3 = result;
        // virtual: java.lang.Class.getSimpleName -> java.lang.String
        result = java.lang.Class.getSimpleName(v3);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = " does not have a parent activity name specified.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = " (Did you forget to add the android.support.PARENT_ACTIVITY <meta-data> ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = " element in your manifest?)";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
    }

    public static void navigateUpTo(android.app.Activity p0, android.content.Intent p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001c;
        // virtual: android.app.Activity.navigateUpTo -> boolean
        result = android.app.Activity.navigateUpTo(v2, v3);
        goto L_0032;
        v0 = 1.504632769052528e-36f; // 0x04000000
        // virtual: android.content.Intent.addFlags -> android.content.Intent
        result = android.content.Intent.addFlags(v3, v0);
        android.app.Activity.startActivity(v2, v3);
        android.app.Activity.finish(v2);
        return;
    }

    public static boolean shouldUpRecreateTask(android.app.Activity p0, android.content.Intent p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001e;
        // virtual: android.app.Activity.shouldUpRecreateTask -> boolean
        result = android.app.Activity.shouldUpRecreateTask(v2, v3);
        v0 = result;
        return v0;
        // virtual: android.app.Activity.getIntent -> android.content.Intent
        result = android.app.Activity.getIntent(v2);
        v0 = result;
        // virtual: android.content.Intent.getAction -> java.lang.String
        result = android.content.Intent.getAction(v0);
        v0 = result;
        if (v0 == null) goto L_0048;
        v1 = "android.intent.action.MAIN";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v1);
        v1 = result;
        if (v1 != null) goto L_0048;
        v1 = 1;
        goto L_004a;
        v1 = 0;
        return v1;
    }

}
