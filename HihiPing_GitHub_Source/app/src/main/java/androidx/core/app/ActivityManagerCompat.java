package androidx.core.app;

// Decompiled from: Landroidx/core/app/ActivityManagerCompat;
public final class ActivityManagerCompat {


    private void ActivityManagerCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static boolean isLowRamDevice(android.app.ActivityManager p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001a;
        // virtual: android.app.ActivityManager.isLowRamDevice -> boolean
        result = android.app.ActivityManager.isLowRamDevice(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

}
