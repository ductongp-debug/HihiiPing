package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/a;
public final class a {

    // --- Static Fields ---
    private static volatile java.lang.String lastError;

    static {
        v0 = "STATUS_UNAVAILABLE";
        com.hihidev.dev.a.lastError = v0; // static java.lang.String
        return;
    }

    private void a() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static com.hihidev.dev.a$c g() {
        v0 = 409;
        result = noxid.fox.sckit.VMPPBridge.s__L(v0); // java.lang.Object
        v0 = result;
        v0 = (com.hihidev.dev.a$c) v0;
        return v0;
    }

    public static java.lang.String getLastError() {
        v0 = com.hihidev.dev.a.lastError; // static java.lang.String
        return v0;
    }

    private static int parseInt(java.lang.String p0) {
        v2 = p0;
        if (v2 != null) goto L_0018;
        v0 = "0";
        goto L_001a;
        v0 = exception;
        goto L_0024;
        v0 = v2;
        // static: java.lang.Integer.parseInt -> int
        result = java.lang.Integer.parseInt(v0);
        v0 = result;
        return v0;
        v1 = 0;
        return v1;
    }

    private static java.lang.String value(java.lang.String p0) {
        v1 = p0;
        if (v1 != null) goto L_0010;
        v0 = "";
        goto L_0012;
        v0 = v1;
        return v0;
    }

}
