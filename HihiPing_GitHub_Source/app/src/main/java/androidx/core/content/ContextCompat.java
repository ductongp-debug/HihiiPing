package androidx.core.content;

// Decompiled from: Landroidx/core/content/ContextCompat;
public class ContextCompat {

    // --- Static Fields ---
    private static java.lang.String TAG;
    private static final java.lang.Object sLock;
    private static android.util.TypedValue sTempValue;

    static {
        v0 = "ContextCompat";
        androidx.core.content.ContextCompat.TAG = v0; // static java.lang.String
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        androidx.core.content.ContextCompat.sLock = v0; // static java.lang.Object
        return;
    }

    protected void ContextCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static java.io.File buildPath(java.io.File p0, java.lang.String[] p1) {
        v5 = p0;
        v6 = p1;
        v0 = v5;
        v1 = v6.length;
        v2 = 0;
        if (v2 >= v1) goto L_003e;
        v3 = v0[v6];
        if (v0 != null) goto L_0028;
        v4 = new java.io.File();
        v4 = /* new java.io.File(v3); */ java.io.File.<init>(v4, v3);
        v0 = v4;
        goto L_0038;
        if (v3 == null) goto L_0038;
        v4 = new java.io.File();
        v4 = /* new java.io.File(v0, v3); */ java.io.File.<init>(v4, v0, v3);
        v0 = v4;
        v2 = v2 + 1;
        goto L_000e;
        return v0;
    }

    public static int checkSelfPermission(android.content.Context p0, java.lang.String p1) {
        v2 = p0;
        v3 = p1;
        if (v3 == null) goto L_0026;
        // static: android.os.Process.myPid -> int
        result = android.os.Process.myPid();
        v0 = result;
        // static: android.os.Process.myUid -> int
        result = android.os.Process.myUid();
        v1 = result;
        // virtual: android.content.Context.checkPermission -> int
        result = android.content.Context.checkPermission(v2, v3, v0, v1);
        v0 = result;
        return v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "permission is null";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public static android.content.Context createDeviceProtectedStorageContext(android.content.Context p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_001a;
        // virtual: android.content.Context.createDeviceProtectedStorageContext -> android.content.Context
        result = android.content.Context.createDeviceProtectedStorageContext(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    private static java.io.File createFilesDir(java.io.File p0) {
        v4 = p0;
        v0 = androidx.core.content.ContextCompat.class;
        synchronized (v0) {
        // virtual: java.io.File.exists -> boolean
        result = java.io.File.exists(v4);
        v1 = result;
        if (v1 != null) goto L_0070;
        // virtual: java.io.File.mkdirs -> boolean
        result = java.io.File.mkdirs(v4);
        v1 = result;
        if (v1 != null) goto L_0070;
        // virtual: java.io.File.exists -> boolean
        result = java.io.File.exists(v4);
        v1 = result;
        if (v1 == null) goto L_0032;
        } // end synchronized v0
        return v4;
        v1 = "ContextCompat";
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Unable to create files subdir ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.io.File.getPath -> java.lang.String
        result = java.io.File.getPath(v4);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2);
        v1 = 0;
        } // end synchronized v0
        return v1;
        } // end synchronized v0
        return v4;
        v4 = exception;
        } // end synchronized v0
        throw v4;
    }

    public static java.io.File getCodeCacheDir(android.content.Context p0) {
        v4 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        // virtual: android.content.Context.getCodeCacheDir -> java.io.File
        result = android.content.Context.getCodeCacheDir(v4);
        v0 = result;
        return v0;
        // virtual: android.content.Context.getApplicationInfo -> android.content.pm.ApplicationInfo
        result = android.content.Context.getApplicationInfo(v4);
        v0 = result;
        v1 = new java.io.File();
        v2 = v0.dataDir; // java.lang.String
        v3 = "code_cache";
        v1 = /* new java.io.File(v2, v3); */ java.io.File.<init>(v1, v2, v3);
        // static: androidx.core.content.ContextCompat.createFilesDir -> java.io.File
        result = androidx.core.content.ContextCompat.createFilesDir(v1);
        v1 = result;
        return v1;
    }

    public static int getColor(android.content.Context p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001e;
        // virtual: android.content.Context.getColor -> int
        result = android.content.Context.getColor(v2, v3);
        v0 = result;
        return v0;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v2);
        v0 = result;
        // virtual: android.content.res.Resources.getColor -> int
        result = android.content.res.Resources.getColor(v0, v3);
        v0 = result;
        return v0;
    }

    public static android.content.res.ColorStateList getColorStateList(android.content.Context p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001e;
        // virtual: android.content.Context.getColorStateList -> android.content.res.ColorStateList
        result = android.content.Context.getColorStateList(v2, v3);
        v0 = result;
        return v0;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v2);
        v0 = result;
        // virtual: android.content.res.Resources.getColorStateList -> android.content.res.ColorStateList
        result = android.content.res.Resources.getColorStateList(v0, v3);
        v0 = result;
        return v0;
    }

    public static java.io.File getDataDir(android.content.Context p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_001a;
        // virtual: android.content.Context.getDataDir -> java.io.File
        result = android.content.Context.getDataDir(v2);
        v0 = result;
        return v0;
        // virtual: android.content.Context.getApplicationInfo -> android.content.pm.ApplicationInfo
        result = android.content.Context.getApplicationInfo(v2);
        v0 = result;
        v0 = v0.dataDir; // java.lang.String
        if (v0 == null) goto L_0036;
        v1 = new java.io.File();
        v1 = /* new java.io.File(v0); */ java.io.File.<init>(v1, v0);
        goto L_0038;
        v1 = 0;
        return v1;
    }

    public static android.graphics.drawable.Drawable getDrawable(android.content.Context p0, int p1) {
        v5 = p0;
        v6 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001e;
        // virtual: android.content.Context.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.Context.getDrawable(v5, v6);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_003c;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v5);
        v0 = result;
        // virtual: android.content.res.Resources.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.Resources.getDrawable(v0, v6);
        v0 = result;
        return v0;
        v0 = androidx.core.content.ContextCompat.sLock; // static java.lang.Object
        synchronized (v0) {
        v1 = 0;
        v2 = androidx.core.content.ContextCompat.sTempValue; // static android.util.TypedValue
        if (v2 != null) goto L_005a;
        v2 = new android.util.TypedValue();
        v2 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v2);
        androidx.core.content.ContextCompat.sTempValue = v2; // static android.util.TypedValue
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v5);
        v2 = result;
        v3 = androidx.core.content.ContextCompat.sTempValue; // static android.util.TypedValue
        v4 = 1;
        android.content.res.Resources.getValue(v2, v6, v3, v4);
        v2 = androidx.core.content.ContextCompat.sTempValue; // static android.util.TypedValue
        v1 = v2.resourceId; // int
        } // end synchronized v0
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v5);
        v0 = result;
        // virtual: android.content.res.Resources.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.Resources.getDrawable(v0, v1);
        v0 = result;
        return v0;
        v2 = exception;
        } // end synchronized v0
        throw v2;
        v2 = exception;
        goto L_008c;
    }

    public static java.io.File[] getExternalCacheDirs(android.content.Context p0) {
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001a;
        // virtual: android.content.Context.getExternalCacheDirs -> java.io.File[]
        result = android.content.Context.getExternalCacheDirs(v3);
        v0 = result;
        return v0;
        v0 = 1;
        v0 = new java.io.File[v0];
        v1 = 0;
        // virtual: android.content.Context.getExternalCacheDir -> java.io.File
        result = android.content.Context.getExternalCacheDir(v3);
        v2 = result;
        v0[v0] = v2;
        return v0;
    }

    public static java.io.File[] getExternalFilesDirs(android.content.Context p0, java.lang.String p1) {
        v3 = p0;
        v4 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001e;
        // virtual: android.content.Context.getExternalFilesDirs -> java.io.File[]
        result = android.content.Context.getExternalFilesDirs(v3, v4);
        v0 = result;
        return v0;
        v0 = 1;
        v0 = new java.io.File[v0];
        v1 = 0;
        // virtual: android.content.Context.getExternalFilesDir -> java.io.File
        result = android.content.Context.getExternalFilesDir(v3, v4);
        v2 = result;
        v0[v0] = v2;
        return v0;
    }

    public static java.io.File getNoBackupFilesDir(android.content.Context p0) {
        v4 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        // virtual: android.content.Context.getNoBackupFilesDir -> java.io.File
        result = android.content.Context.getNoBackupFilesDir(v4);
        v0 = result;
        return v0;
        // virtual: android.content.Context.getApplicationInfo -> android.content.pm.ApplicationInfo
        result = android.content.Context.getApplicationInfo(v4);
        v0 = result;
        v1 = new java.io.File();
        v2 = v0.dataDir; // java.lang.String
        v3 = "no_backup";
        v1 = /* new java.io.File(v2, v3); */ java.io.File.<init>(v1, v2, v3);
        // static: androidx.core.content.ContextCompat.createFilesDir -> java.io.File
        result = androidx.core.content.ContextCompat.createFilesDir(v1);
        v1 = result;
        return v1;
    }

    public static java.io.File[] getObbDirs(android.content.Context p0) {
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001a;
        // virtual: android.content.Context.getObbDirs -> java.io.File[]
        result = android.content.Context.getObbDirs(v3);
        v0 = result;
        return v0;
        v0 = 1;
        v0 = new java.io.File[v0];
        v1 = 0;
        // virtual: android.content.Context.getObbDir -> java.io.File
        result = android.content.Context.getObbDir(v3);
        v2 = result;
        v0[v0] = v2;
        return v0;
    }

    public static java.lang.Object getSystemService(android.content.Context p0, java.lang.Class p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001e;
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v2, v3);
        v0 = result;
        return v0;
        // static: androidx.core.content.ContextCompat.getSystemServiceName -> java.lang.String
        result = androidx.core.content.ContextCompat.getSystemServiceName(v2, v3);
        v0 = result;
        if (v0 == null) goto L_0034;
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v2, v0);
        v1 = result;
        goto L_0036;
        v1 = 0;
        return v1;
    }

    public static java.lang.String getSystemServiceName(android.content.Context p0, java.lang.Class p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001e;
        // virtual: android.content.Context.getSystemServiceName -> java.lang.String
        result = android.content.Context.getSystemServiceName(v2, v3);
        v0 = result;
        return v0;
        v0 = androidx.core.content.ContextCompat$LegacyServiceMapHolder.SERVICES; // static java.util.HashMap
        // virtual: java.util.HashMap.get -> java.lang.Object
        result = java.util.HashMap.get(v0, v3);
        v0 = result;
        v0 = (java.lang.String) v0;
        return v0;
    }

    public static boolean isDeviceProtectedStorage(android.content.Context p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_001a;
        // virtual: android.content.Context.isDeviceProtectedStorage -> boolean
        result = android.content.Context.isDeviceProtectedStorage(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static boolean startActivities(android.content.Context p0, android.content.Intent[] p1) {
        v1 = p0;
        v2 = p1;
        v0 = 0;
        // static: androidx.core.content.ContextCompat.startActivities -> boolean
        result = androidx.core.content.ContextCompat.startActivities(v1, v2, v0);
        v0 = result;
        return v0;
    }

    public static boolean startActivities(android.content.Context p0, android.content.Intent[] p1, android.os.Bundle p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0020;
        android.content.Context.startActivities(v2, v3, v4);
        goto L_0026;
        android.content.Context.startActivities(v2, v3);
        v0 = 1;
        return v0;
    }

    public static void startActivity(android.content.Context p0, android.content.Intent p1, android.os.Bundle p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0020;
        android.content.Context.startActivity(v2, v3, v4);
        goto L_0026;
        android.content.Context.startActivity(v2, v3);
        return;
    }

    public static void startForegroundService(android.content.Context p0, android.content.Intent p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001c;
        // virtual: android.content.Context.startForegroundService -> android.content.ComponentName
        result = android.content.Context.startForegroundService(v2, v3);
        goto L_0022;
        // virtual: android.content.Context.startService -> android.content.ComponentName
        result = android.content.Context.startService(v2, v3);
        return;
    }

}

// --- Inner/Anonymous class: ContextCompat$LegacyServiceMapHolder ---
// Decompiled from: Landroidx/core/content/ContextCompat$LegacyServiceMapHolder;
final class ContextCompat$LegacyServiceMapHolder {

    // --- Static Fields ---
    static final java.util.HashMap SERVICES;

    static {
        v0 = new java.util.HashMap();
        v0 = /* new java.util.HashMap(); */ java.util.HashMap.<init>(v0);
        androidx.core.content.ContextCompat$LegacyServiceMapHolder.SERVICES = v0; // static java.util.HashMap
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 22;
        if (v1 <= v2) goto L_003a;
        v1 = android.telephony.SubscriptionManager.class;
        v2 = "telephony_subscription_service";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.app.usage.UsageStatsManager.class;
        v2 = "usagestats";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 21;
        if (v1 <= v2) goto L_00e6;
        v1 = android.appwidget.AppWidgetManager.class;
        v2 = "appwidget";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.os.BatteryManager.class;
        v2 = "batterymanager";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.hardware.camera2.CameraManager.class;
        v2 = "camera";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.app.job.JobScheduler.class;
        v2 = "jobscheduler";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.content.pm.LauncherApps.class;
        v2 = "launcherapps";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.media.projection.MediaProjectionManager.class;
        v2 = "media_projection";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.media.session.MediaSessionManager.class;
        v2 = "media_session";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.content.RestrictionsManager.class;
        v2 = "restrictions";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.telecom.TelecomManager.class;
        v2 = "telecom";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.media.tv.TvInputManager.class;
        v2 = "tv_input";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 19;
        if (v1 <= v2) goto L_0132;
        v1 = android.app.AppOpsManager.class;
        v2 = "appops";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.view.accessibility.CaptioningManager.class;
        v2 = "captioning";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.hardware.ConsumerIrManager.class;
        v2 = "consumer_ir";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.print.PrintManager.class;
        v2 = "print";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 18;
        if (v1 <= v2) goto L_014e;
        v1 = android.bluetooth.BluetoothManager.class;
        v2 = "bluetooth";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 17;
        if (v1 <= v2) goto L_017a;
        v1 = android.hardware.display.DisplayManager.class;
        v2 = "display";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.os.UserManager.class;
        v2 = "user";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 16;
        if (v1 <= v2) goto L_01b6;
        v1 = android.hardware.input.InputManager.class;
        v2 = "input";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.media.MediaRouter.class;
        v2 = "media_router";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.net.nsd.NsdManager.class;
        v2 = "servicediscovery";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.accessibilityservice.AccessibilityService.class;
        v2 = "accessibility";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.accounts.AccountManager.class;
        v2 = "account";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.app.ActivityManager.class;
        v2 = "activity";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.app.AlarmManager.class;
        v2 = "alarm";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.media.AudioManager.class;
        v2 = "audio";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.content.ClipboardManager.class;
        v2 = "clipboard";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.net.ConnectivityManager.class;
        v2 = "connectivity";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.app.admin.DevicePolicyManager.class;
        v2 = "device_policy";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.app.DownloadManager.class;
        v2 = "download";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.os.DropBoxManager.class;
        v2 = "dropbox";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.view.inputmethod.InputMethodManager.class;
        v2 = "input_method";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.app.KeyguardManager.class;
        v2 = "keyguard";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.view.LayoutInflater.class;
        v2 = "layout_inflater";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.location.LocationManager.class;
        v2 = "location";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.nfc.NfcManager.class;
        v2 = "nfc";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.app.NotificationManager.class;
        v2 = "notification";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.os.PowerManager.class;
        v2 = "power";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.app.SearchManager.class;
        v2 = "search";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.hardware.SensorManager.class;
        v2 = "sensor";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.os.storage.StorageManager.class;
        v2 = "storage";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.telephony.TelephonyManager.class;
        v2 = "phone";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.view.textservice.TextServicesManager.class;
        v2 = "textservices";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.app.UiModeManager.class;
        v2 = "uimode";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.hardware.usb.UsbManager.class;
        v2 = "usb";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.os.Vibrator.class;
        v2 = "vibrator";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.app.WallpaperManager.class;
        v2 = "wallpaper";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.net.wifi.p2p.WifiP2pManager.class;
        v2 = "wifip2p";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.net.wifi.WifiManager.class;
        v2 = "wifi";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        v1 = android.view.WindowManager.class;
        v2 = "window";
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v1, v2);
        return;
    }

    private void LegacyServiceMapHolder() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

}
