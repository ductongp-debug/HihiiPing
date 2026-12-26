package androidx.core.app;

// Decompiled from: Landroidx/core/app/ServiceCompat;
public final class ServiceCompat {

    // --- Static Fields ---
    public static final int START_STICKY;
    public static final int STOP_FOREGROUND_DETACH;
    public static final int STOP_FOREGROUND_REMOVE;

    private void ServiceCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void stopForeground(android.app.Service p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_001c;
        android.app.Service.stopForeground(v2, v3);
        goto L_0030;
        v0 = v3 & 1;
        if (v0 == null) goto L_0028;
        v0 = 1;
        goto L_002a;
        v0 = 0;
        android.app.Service.stopForeground(v2, v0);
        return;
    }

}
