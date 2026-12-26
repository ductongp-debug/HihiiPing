package com.hihidev.dev.security;

// Decompiled from: Lcom/hihidev/dev/security/KimQuynh;
public final class KimQuynh {


    private void KimQuynh() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static boolean checkFeature(android.content.Context p0, int p1) {
        v0 = 1;
        return v0;
    }

    public static boolean checkLogin(android.content.Context p0) {
        v0 = 1;
        return v0;
    }

    private static boolean javaBoundaryIntact(android.content.Context p0) {
        v5 = p0;
        v0 = 0;
        // virtual: android.content.Context.getPackageName -> java.lang.String
        result = android.content.Context.getPackageName(v5);
        v1 = result;
        v2 = "com.hihidev.dev";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v2, v1);
        v2 = result;
        if (v2 != null) goto L_0034;
        v2 = "com.kimquynh.dev";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v2, v1);
        v2 = result;
        if (v2 != null) goto L_0034;
        return v0;
        // virtual: android.content.Context.getApplicationInfo -> android.content.pm.ApplicationInfo
        result = android.content.Context.getApplicationInfo(v5);
        v2 = result;
        if (v2 == null) goto L_007c;
        v3 = v2.sourceDir; // java.lang.String
        if (v3 == null) goto L_007c;
        v3 = v2.sourceDir; // java.lang.String
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v3);
        v3 = result;
        if (v3 != null) goto L_005c;
        goto L_007c;
        v3 = new java.io.File();
        v4 = v2.sourceDir; // java.lang.String
        v3 = /* new java.io.File(v4); */ java.io.File.<init>(v3, v4);
        // virtual: java.io.File.isFile -> boolean
        result = java.io.File.isFile(v3);
        v3 = result;
        if (v3 != null) goto L_0078;
        return v0;
        v0 = 1;
        return v0;
        return v0;
        v1 = exception;
        return v0;
    }

    public static int nativeRisk(android.content.Context p0) {
        v2 = p0;
        v0 = 2147483647;
        if (v2 == null) goto L_003a;
        // static: com.hihidev.dev.NativeBridge.isNativeAvailable -> boolean
        result = com.hihidev.dev.NativeBridge.isNativeAvailable();
        v1 = result;
        if (v1 != null) goto L_001e;
        goto L_003a;
        // static: com.hihidev.dev.security.KimQuynh.checkLogin -> boolean
        result = com.hihidev.dev.security.KimQuynh.checkLogin(v2);
        v1 = result;
        if (v1 != null) goto L_002c;
        return v0;
        // static: com.hihidev.dev.NativeBridge.nativeComputeRiskScore -> int
        result = com.hihidev.dev.NativeBridge.nativeComputeRiskScore();
        v0 = result;
        return v0;
        v1 = exception;
        return v0;
        return v0;
    }

}
