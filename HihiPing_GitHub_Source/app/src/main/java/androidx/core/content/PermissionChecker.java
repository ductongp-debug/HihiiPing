package androidx.core.content;

// Decompiled from: Landroidx/core/content/PermissionChecker;
public final class PermissionChecker {

    // --- Static Fields ---
    public static final int PERMISSION_DENIED;
    public static final int PERMISSION_DENIED_APP_OP;
    public static final int PERMISSION_GRANTED;

    private void PermissionChecker() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static int checkCallingOrSelfPermission(android.content.Context p0, java.lang.String p1) {
        v3 = p0;
        v4 = p1;
        // static: android.os.Binder.getCallingPid -> int
        result = android.os.Binder.getCallingPid();
        v0 = result;
        // static: android.os.Process.myPid -> int
        result = android.os.Process.myPid();
        v1 = result;
        if (v0 != v1) goto L_0026;
        // virtual: android.content.Context.getPackageName -> java.lang.String
        result = android.content.Context.getPackageName(v3);
        v0 = result;
        goto L_0028;
        v0 = 0;
        // static: android.os.Binder.getCallingPid -> int
        result = android.os.Binder.getCallingPid();
        v1 = result;
        // static: android.os.Binder.getCallingUid -> int
        result = android.os.Binder.getCallingUid();
        v2 = result;
        // static: androidx.core.content.PermissionChecker.checkPermission -> int
        result = androidx.core.content.PermissionChecker.checkPermission(v3, v4, v1, v2, v0);
        v1 = result;
        return v1;
    }

    public static int checkCallingPermission(android.content.Context p0, java.lang.String p1, java.lang.String p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // static: android.os.Binder.getCallingPid -> int
        result = android.os.Binder.getCallingPid();
        v0 = result;
        // static: android.os.Process.myPid -> int
        result = android.os.Process.myPid();
        v1 = result;
        if (v0 != v1) goto L_0024;
        v0 = -1;
        return v0;
        // static: android.os.Binder.getCallingPid -> int
        result = android.os.Binder.getCallingPid();
        v0 = result;
        // static: android.os.Binder.getCallingUid -> int
        result = android.os.Binder.getCallingUid();
        v1 = result;
        // static: androidx.core.content.PermissionChecker.checkPermission -> int
        result = androidx.core.content.PermissionChecker.checkPermission(v2, v3, v0, v1, v4);
        v0 = result;
        return v0;
    }

    public static int checkPermission(android.content.Context p0, java.lang.String p1, int p2, int p3, java.lang.String p4) {
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v8 = p3;
        v9 = p4;
        // virtual: android.content.Context.checkPermission -> int
        result = android.content.Context.checkPermission(v5, v6, v7, v8);
        v0 = result;
        v1 = -1;
        if (v0 != v1) goto L_0024;
        return v1;
        // static: androidx.core.app.AppOpsManagerCompat.permissionToOp -> java.lang.String
        result = androidx.core.app.AppOpsManagerCompat.permissionToOp(v6);
        v0 = result;
        v2 = 0;
        if (v0 != null) goto L_0034;
        return v2;
        if (v9 != null) goto L_005c;
        // virtual: android.content.Context.getPackageManager -> android.content.pm.PackageManager
        result = android.content.Context.getPackageManager(v5);
        v3 = result;
        // virtual: android.content.pm.PackageManager.getPackagesForUid -> java.lang.String[]
        result = android.content.pm.PackageManager.getPackagesForUid(v3, v8);
        v3 = result;
        if (v3 == null) goto L_005a;
        v4 = v3.length;
        if (v4 > 0) goto L_0054;
        goto L_005a;
        v9 = v0[v3];
        goto L_005c;
        return v1;
        // static: androidx.core.app.AppOpsManagerCompat.noteProxyOpNoThrow -> int
        result = androidx.core.app.AppOpsManagerCompat.noteProxyOpNoThrow(v5, v0, v9);
        v1 = result;
        if (v1 == null) goto L_006c;
        v1 = -2;
        return v1;
        return v2;
    }

    public static int checkSelfPermission(android.content.Context p0, java.lang.String p1) {
        v3 = p0;
        v4 = p1;
        // static: android.os.Process.myPid -> int
        result = android.os.Process.myPid();
        v0 = result;
        // static: android.os.Process.myUid -> int
        result = android.os.Process.myUid();
        v1 = result;
        // virtual: android.content.Context.getPackageName -> java.lang.String
        result = android.content.Context.getPackageName(v3);
        v2 = result;
        // static: androidx.core.content.PermissionChecker.checkPermission -> int
        result = androidx.core.content.PermissionChecker.checkPermission(v3, v4, v0, v1, v2);
        v0 = result;
        return v0;
    }

}
