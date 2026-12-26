package androidx.core.app;

// Decompiled from: Landroidx/core/app/AppOpsManagerCompat;
public final class AppOpsManagerCompat {

    // --- Static Fields ---
    public static final int MODE_ALLOWED;
    public static final int MODE_DEFAULT;
    public static final int MODE_ERRORED;
    public static final int MODE_IGNORED;

    private void AppOpsManagerCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static int noteOp(android.content.Context p0, java.lang.String p1, int p2, java.lang.String p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_003a;
        v0 = "appops";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v2, v0);
        v0 = result;
        v0 = (android.app.AppOpsManager) v0;
        // virtual: android.app.AppOpsManager.noteOp -> int
        result = android.app.AppOpsManager.noteOp(v0, v3, v4, v5);
        v1 = result;
        return v1;
        v0 = 1;
        return v0;
    }

    public static int noteOpNoThrow(android.content.Context p0, java.lang.String p1, int p2, java.lang.String p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_003a;
        v0 = "appops";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v2, v0);
        v0 = result;
        v0 = (android.app.AppOpsManager) v0;
        // virtual: android.app.AppOpsManager.noteOpNoThrow -> int
        result = android.app.AppOpsManager.noteOpNoThrow(v0, v3, v4, v5);
        v1 = result;
        return v1;
        v0 = 1;
        return v0;
    }

    public static int noteProxyOp(android.content.Context p0, java.lang.String p1, java.lang.String p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_0032;
        v0 = android.app.AppOpsManager.class;
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v2, v0);
        v0 = result;
        v0 = (android.app.AppOpsManager) v0;
        // virtual: android.app.AppOpsManager.noteProxyOp -> int
        result = android.app.AppOpsManager.noteProxyOp(v0, v3, v4);
        v1 = result;
        return v1;
        v0 = 1;
        return v0;
    }

    public static int noteProxyOpNoThrow(android.content.Context p0, java.lang.String p1, java.lang.String p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_0032;
        v0 = android.app.AppOpsManager.class;
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v2, v0);
        v0 = result;
        v0 = (android.app.AppOpsManager) v0;
        // virtual: android.app.AppOpsManager.noteProxyOpNoThrow -> int
        result = android.app.AppOpsManager.noteProxyOpNoThrow(v0, v3, v4);
        v1 = result;
        return v1;
        v0 = 1;
        return v0;
    }

    public static java.lang.String permissionToOp(java.lang.String p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001a;
        // static: android.app.AppOpsManager.permissionToOp -> java.lang.String
        result = android.app.AppOpsManager.permissionToOp(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

}
