package androidx.core.app;

// Decompiled from: Landroidx/core/app/NotificationManagerCompat;
public final class NotificationManagerCompat {

    // --- Static Fields ---
    public static java.lang.String ACTION_BIND_SIDE_CHANNEL;
    private static java.lang.String CHECK_OP_NO_THROW;
    public static java.lang.String EXTRA_USE_SIDE_CHANNEL;
    public static final int IMPORTANCE_DEFAULT;
    public static final int IMPORTANCE_HIGH;
    public static final int IMPORTANCE_LOW;
    public static final int IMPORTANCE_MAX;
    public static final int IMPORTANCE_MIN;
    public static final int IMPORTANCE_NONE;
    public static final int IMPORTANCE_UNSPECIFIED;
    static final int MAX_SIDE_CHANNEL_SDK_VERSION;
    private static java.lang.String OP_POST_NOTIFICATION;
    private static java.lang.String SETTING_ENABLED_NOTIFICATION_LISTENERS;
    private static final int SIDE_CHANNEL_RETRY_BASE_INTERVAL_MS;
    private static final int SIDE_CHANNEL_RETRY_MAX_COUNT;
    private static java.lang.String TAG;
    private static java.util.Set sEnabledNotificationListenerPackages;
    private static java.lang.String sEnabledNotificationListeners;
    private static final java.lang.Object sEnabledNotificationListenersLock;
    private static final java.lang.Object sLock;
    private static androidx.core.app.NotificationManagerCompat$SideChannelManager sSideChannelManager;

    // --- Instance Fields ---
    private final android.content.Context mContext;
    private final android.app.NotificationManager mNotificationManager;

    static {
        v0 = "android.support.BIND_NOTIFICATION_SIDE_CHANNEL";
        androidx.core.app.NotificationManagerCompat.ACTION_BIND_SIDE_CHANNEL = v0; // static java.lang.String
        v0 = "checkOpNoThrow";
        androidx.core.app.NotificationManagerCompat.CHECK_OP_NO_THROW = v0; // static java.lang.String
        v0 = "android.support.useSideChannel";
        androidx.core.app.NotificationManagerCompat.EXTRA_USE_SIDE_CHANNEL = v0; // static java.lang.String
        v0 = "OP_POST_NOTIFICATION";
        androidx.core.app.NotificationManagerCompat.OP_POST_NOTIFICATION = v0; // static java.lang.String
        v0 = "enabled_notification_listeners";
        androidx.core.app.NotificationManagerCompat.SETTING_ENABLED_NOTIFICATION_LISTENERS = v0; // static java.lang.String
        v0 = "NotifManCompat";
        androidx.core.app.NotificationManagerCompat.TAG = v0; // static java.lang.String
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        androidx.core.app.NotificationManagerCompat.sEnabledNotificationListenersLock = v0; // static java.lang.Object
        v0 = new java.util.HashSet();
        v0 = /* new java.util.HashSet(); */ java.util.HashSet.<init>(v0);
        androidx.core.app.NotificationManagerCompat.sEnabledNotificationListenerPackages = v0; // static java.util.Set
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        androidx.core.app.NotificationManagerCompat.sLock = v0; // static java.lang.Object
        return;
    }

    private void NotificationManagerCompat(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v1.mContext = v2; // android.content.Context
        v0 = "notification";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v2, v0);
        v0 = result;
        v0 = (android.app.NotificationManager) v0;
        v1.mNotificationManager = v0; // android.app.NotificationManager
        return;
    }

    public static androidx.core.app.NotificationManagerCompat from(android.content.Context p0) {
        v1 = p0;
        v0 = new androidx.core.app.NotificationManagerCompat();
        v0 = /* new androidx.core.app.NotificationManagerCompat(v1); */ androidx.core.app.NotificationManagerCompat.<init>(v0, v1);
        return v0;
    }

    public static java.util.Set getEnabledListenerPackages(android.content.Context p0) {
        v9 = p0;
        // virtual: android.content.Context.getContentResolver -> android.content.ContentResolver
        result = android.content.Context.getContentResolver(v9);
        v0 = result;
        v1 = "enabled_notification_listeners";
        // static: android.provider.Settings$Secure.getString -> java.lang.String
        result = android.provider.Settings$Secure.getString(v0, v1);
        v0 = result;
        v1 = androidx.core.app.NotificationManagerCompat.sEnabledNotificationListenersLock; // static java.lang.Object
        synchronized (v1) {
        if (v0 == null) goto L_0086;
        v2 = androidx.core.app.NotificationManagerCompat.sEnabledNotificationListeners; // static java.lang.String
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v2);
        v2 = result;
        if (v2 != null) goto L_0086;
        v2 = ":";
        v3 = -1;
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v0, v2, v3);
        v2 = result;
        v3 = new java.util.HashSet();
        v4 = v2.length;
        v3 = /* new java.util.HashSet(v4); */ java.util.HashSet.<init>(v3, v4);
        v4 = v2.length;
        v5 = 0;
        if (v5 >= v4) goto L_007e;
        v6 = v0[v2];
        // static: android.content.ComponentName.unflattenFromString -> android.content.ComponentName
        result = android.content.ComponentName.unflattenFromString(v6);
        v7 = result;
        if (v7 == null) goto L_0078;
        // virtual: android.content.ComponentName.getPackageName -> java.lang.String
        result = android.content.ComponentName.getPackageName(v7);
        v8 = result;
        // interface: java.util.Set.add -> boolean
        result = java.util.Set.add(v3, v8);
        v5 = v5 + 1;
        goto L_0056;
        androidx.core.app.NotificationManagerCompat.sEnabledNotificationListenerPackages = v3; // static java.util.Set
        androidx.core.app.NotificationManagerCompat.sEnabledNotificationListeners = v0; // static java.lang.String
        v2 = androidx.core.app.NotificationManagerCompat.sEnabledNotificationListenerPackages; // static java.util.Set
        } // end synchronized v1
        return v2;
        v2 = exception;
        } // end synchronized v1
        throw v2;
    }

    private void pushSideChannelQueue(androidx.core.app.NotificationManagerCompat$Task p0) {
        v3 = this;
        v4 = p0;
        v0 = androidx.core.app.NotificationManagerCompat.sLock; // static java.lang.Object
        synchronized (v0) {
        v1 = androidx.core.app.NotificationManagerCompat.sSideChannelManager; // static androidx.core.app.NotificationManagerCompat$SideChannelManager
        if (v1 != null) goto L_0030;
        v1 = new androidx.core.app.NotificationManagerCompat$SideChannelManager();
        v2 = v3.mContext; // android.content.Context
        // virtual: android.content.Context.getApplicationContext -> android.content.Context
        result = android.content.Context.getApplicationContext(v2);
        v2 = result;
        v1 = /* new androidx.core.app.NotificationManagerCompat$SideChannelManager(v2); */ androidx.core.app.NotificationManagerCompat$SideChannelManager.<init>(v1, v2);
        androidx.core.app.NotificationManagerCompat.sSideChannelManager = v1; // static androidx.core.app.NotificationManagerCompat$SideChannelManager
        v1 = androidx.core.app.NotificationManagerCompat.sSideChannelManager; // static androidx.core.app.NotificationManagerCompat$SideChannelManager
        androidx.core.app.NotificationManagerCompat$SideChannelManager.queueTask(v1, v4);
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    private static boolean useSideChannelForNotification(android.app.Notification p0) {
        v2 = p0;
        // static: androidx.core.app.NotificationCompat.getExtras -> android.os.Bundle
        result = androidx.core.app.NotificationCompat.getExtras(v2);
        v0 = result;
        if (v0 == null) goto L_0026;
        v1 = "android.support.useSideChannel";
        // virtual: android.os.Bundle.getBoolean -> boolean
        result = android.os.Bundle.getBoolean(v0, v1);
        v1 = result;
        if (v1 == null) goto L_0026;
        v1 = 1;
        goto L_0028;
        v1 = 0;
        return v1;
    }

    public void NotificationManagerCompat(android.content.Context p0) {
        v13 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_001e;
        v0 = v13.mNotificationManager; // android.app.NotificationManager
        // virtual: android.app.NotificationManager.areNotificationsEnabled -> boolean
        result = android.app.NotificationManager.areNotificationsEnabled(v0);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        v2 = 1;
        if (v0 < v1) goto L_0126;
        v0 = v13.mContext; // android.content.Context
        v1 = "appops";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v0, v1);
        v0 = result;
        v0 = (android.app.AppOpsManager) v0;
        v1 = v13.mContext; // android.content.Context
        // virtual: android.content.Context.getApplicationInfo -> android.content.pm.ApplicationInfo
        result = android.content.Context.getApplicationInfo(v1);
        v1 = result;
        v3 = v13.mContext; // android.content.Context
        // virtual: android.content.Context.getApplicationContext -> android.content.Context
        result = android.content.Context.getApplicationContext(v3);
        v3 = result;
        // virtual: android.content.Context.getPackageName -> java.lang.String
        result = android.content.Context.getPackageName(v3);
        v3 = result;
        v4 = v1.uid; // int
        v5 = android.app.AppOpsManager.class;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v5);
        v5 = result;
        // static: java.lang.Class.forName -> java.lang.Class
        result = java.lang.Class.forName(v5);
        v5 = result;
        v6 = "checkOpNoThrow";
        v7 = 3;
        v8 = new java.lang.Class[v7];
        v9 = java.lang.Integer.TYPE; // static java.lang.Class
        v10 = 0;
        v0[v8] = v9;
        v9 = java.lang.Integer.TYPE; // static java.lang.Class
        v0[v8] = v9;
        v9 = java.lang.String.class;
        v11 = 2;
        v0[v8] = v9;
        // virtual: java.lang.Class.getMethod -> java.lang.reflect.Method
        result = java.lang.Class.getMethod(v5, v6, v8);
        v6 = result;
        v8 = "OP_POST_NOTIFICATION";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v5, v8);
        v8 = result;
        v9 = java.lang.Integer.class;
        // virtual: java.lang.reflect.Field.get -> java.lang.Object
        result = java.lang.reflect.Field.get(v8, v9);
        v9 = result;
        v9 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v9);
        v9 = result;
        v7 = new java.lang.Object[v7];
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v9);
        v12 = result;
        v0[v7] = v12;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v4);
        v12 = result;
        v0[v7] = v12;
        v0[v7] = v3;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v6, v0, v7);
        v7 = result;
        v7 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v7);
        v7 = result;
        if (v7 != null) goto L_010a;
        goto L_010c;
        v2 = 0;
        return v2;
        v5 = exception;
        goto L_0124;
        v5 = exception;
        goto L_0124;
        v5 = exception;
        goto L_0124;
        v5 = exception;
        goto L_0124;
        v5 = exception;
        goto L_0124;
        v5 = exception;
        return v2;
        return v2;
    }

    public void NotificationManagerCompat(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        androidx.core.app.NotificationManagerCompat.cancel(v1, v0, v2);
        return;
    }

    public void NotificationManagerCompat(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = v2.mNotificationManager; // android.app.NotificationManager
        android.app.NotificationManager.cancel(v0, v3, v4);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 > v1) goto L_003e;
        v0 = new androidx.core.app.NotificationManagerCompat$CancelTask();
        v1 = v2.mContext; // android.content.Context
        // virtual: android.content.Context.getPackageName -> java.lang.String
        result = android.content.Context.getPackageName(v1);
        v1 = result;
        v0 = /* new androidx.core.app.NotificationManagerCompat$CancelTask(v1, v4, v3); */ androidx.core.app.NotificationManagerCompat$CancelTask.<init>(v0, v1, v4, v3);
        androidx.core.app.NotificationManagerCompat.pushSideChannelQueue(v2, v0);
        return;
    }

    public com.google.android.material.chip.ChipDrawable access$000(com.google.android.material.chip.Chip p0) {
        v2 = this;
        v0 = v2.mNotificationManager; // android.app.NotificationManager
        android.app.NotificationManager.cancelAll(v0);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 > v1) goto L_0036;
        v0 = new androidx.core.app.NotificationManagerCompat$CancelTask();
        v1 = v2.mContext; // android.content.Context
        // virtual: android.content.Context.getPackageName -> java.lang.String
        result = android.content.Context.getPackageName(v1);
        v1 = result;
        v0 = /* new androidx.core.app.NotificationManagerCompat$CancelTask(v1); */ androidx.core.app.NotificationManagerCompat$CancelTask.<init>(v0, v1);
        androidx.core.app.NotificationManagerCompat.pushSideChannelQueue(v2, v0);
        return;
    }

    public android.graphics.Rect access$300(com.google.android.material.chip.Chip p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_001e;
        v0 = v2.mNotificationManager; // android.app.NotificationManager
        // virtual: android.app.NotificationManager.getImportance -> int
        result = android.app.NotificationManager.getImportance(v0);
        v0 = result;
        return v0;
        v0 = -1000;
        return v0;
    }

    public android.graphics.Rect access$400() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        androidx.core.app.NotificationManagerCompat.notify(v1, v0, v2, v3);
        return;
    }

    public void applyChipDrawable(com.google.android.material.chip.ChipDrawable p0) {
        v2 = this;
        v3 = p0;
        v4 = v11;
        v5 = v12;
        // static: androidx.core.app.NotificationManagerCompat.useSideChannelForNotification -> boolean
        result = androidx.core.app.NotificationManagerCompat.useSideChannelForNotification(v5);
        v0 = result;
        if (v0 == null) goto L_0044;
        v0 = new androidx.core.app.NotificationManagerCompat$NotifyTask();
        v1 = v2.mContext; // android.content.Context
        // virtual: android.content.Context.getPackageName -> java.lang.String
        result = android.content.Context.getPackageName(v1);
        v1 = result;
        v0 = /* new androidx.core.app.NotificationManagerCompat$NotifyTask(v1, v4, v3, v5); */ androidx.core.app.NotificationManagerCompat$NotifyTask.<init>(v0, v1, v4, v3, v5);
        androidx.core.app.NotificationManagerCompat.pushSideChannelQueue(v2, v0);
        v0 = v2.mNotificationManager; // android.app.NotificationManager
        android.app.NotificationManager.cancel(v0, v3, v4);
        goto L_004e;
        v0 = v2.mNotificationManager; // android.app.NotificationManager
        android.app.NotificationManager.notify(v0, v3, v4, v5);
        return;
    }

}
