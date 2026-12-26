package androidx.core.app;

// Decompiled from: Landroidx/core/app/BundleCompat;
public final class BundleCompat {


    private void BundleCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.os.IBinder getBinder(android.os.Bundle p0, java.lang.String p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_001e;
        // virtual: android.os.Bundle.getBinder -> android.os.IBinder
        result = android.os.Bundle.getBinder(v2, v3);
        v0 = result;
        return v0;
        // static: androidx.core.app.BundleCompat$BundleCompatBaseImpl.getBinder -> android.os.IBinder
        result = androidx.core.app.BundleCompat$BundleCompatBaseImpl.getBinder(v2, v3);
        v0 = result;
        return v0;
    }

    public static void putBinder(android.os.Bundle p0, java.lang.String p1, android.os.IBinder p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_0020;
        android.os.Bundle.putBinder(v2, v3, v4);
        goto L_0026;
        androidx.core.app.BundleCompat$BundleCompatBaseImpl.putBinder(v2, v3, v4);
        return;
    }

}
