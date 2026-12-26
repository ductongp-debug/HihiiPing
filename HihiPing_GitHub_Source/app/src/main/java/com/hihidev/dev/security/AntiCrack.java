package com.hihidev.dev.security;

// Decompiled from: Lcom/hihidev/dev/security/AntiCrack;
public class AntiCrack {

    // --- Static Fields ---
    private static final byte[] DEX_MAGIC_035;
    private static final byte[] DEX_MAGIC_036;
    private static final byte[] DEX_MAGIC_039;
    private static final int[] FRIDA_PORTS;
    private static final java.lang.String[] HOOK_LIBRARIES;
    private static final long OWN_VPN_STOP_GRACE_MS;
    private static java.lang.String TAG;
    private static volatile com.hihidev.dev.security.AntiCrack instance;
    private static volatile boolean isMyVpnActive;
    private static volatile long ownVpnGraceUntilMs;
    private static volatile boolean poisoned;

    // --- Instance Fields ---
    private final android.content.Context context;

    static {
        v0 = "AntiCrack";
        com.hihidev.dev.security.AntiCrack.TAG = v0; // static java.lang.String
        v0 = 0;
        com.hihidev.dev.security.AntiCrack.isMyVpnActive = v0; // static boolean
        v1 = 0L;
        com.hihidev.dev.security.AntiCrack.ownVpnGraceUntilMs = v1; // static long
        com.hihidev.dev.security.AntiCrack.poisoned = v0; // static boolean
        v0 = 5;
        v0 = new int[v0];
        // fill-array-data v0
        com.hihidev.dev.security.AntiCrack.FRIDA_PORTS = v0; // static int[]
        v1 = "frida";
        v2 = "gum-js";
        v3 = "xposed";
        v4 = "lsposed";
        v5 = "edxposed";
        v6 = "sandhook";
        v7 = "substrate";
        v8 = "libhook";
        v9 = "dobby";
        v10 = "whale";
        v11 = "shadowhook";
        v12 = "inlinehook";
        v13 = "libepic";
        v14 = "libfrida";
        v15 = "frida-gadget";
        v16 = "zygisk";
        v17 = "riru";
        v18 = "magiskhide";
        v19 = "pine";
        v20 = "yahfa";
        // filled-new-array/range java.lang.String[](v1, v2, v3, v4, v5, v6, v7, v8, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18, v19, v20)
        v0 = result;
        com.hihidev.dev.security.AntiCrack.HOOK_LIBRARIES = v0; // static java.lang.String[]
        v0 = 8;
        v1 = new byte[v0];
        // fill-array-data v1
        com.hihidev.dev.security.AntiCrack.DEX_MAGIC_035 = v1; // static byte[]
        v1 = new byte[v0];
        // fill-array-data v1
        com.hihidev.dev.security.AntiCrack.DEX_MAGIC_036 = v1; // static byte[]
        v0 = new byte[v0];
        // fill-array-data v0
        com.hihidev.dev.security.AntiCrack.DEX_MAGIC_039 = v0; // static byte[]
        return;
        v0 = v0;
        v0 = v0;
        v105 = v0 ^ v0;
        v105 = v0 << v0;
        v105 = v0 >> v0;
        v105 = v0 >>> v0;
        v13 = (int) v5;
        v0 = v0;
        v0 = v0;
        v101 = androidx.appcompat.view.menu.StandardMenuPopup.mOverflowOnly; // static boolean
        v51 = cmpg-double(v53, v0);
        v0 = v0;
        v0 = v0;
        v101 = androidx.appcompat.view.menu.StandardMenuPopup.mOverflowOnly; // static boolean
        v51 = cmpg-double(v54, v0);
        v0 = v0;
        v0 = v0;
        v101 = androidx.appcompat.view.menu.StandardMenuPopup.mOverflowOnly; // static boolean
        v51 = cmpg-double(v57, v0);
    }

    private void AntiCrack(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        if (v2 == null) goto L_001e;
        // virtual: android.content.Context.getApplicationContext -> android.content.Context
        result = android.content.Context.getApplicationContext(v2);
        v0 = result;
        goto L_0020;
        v0 = 0;
        v1.context = v0; // android.content.Context
        return;
    }

    public static com.hihidev.dev.security.AntiCrack getInstance(android.content.Context p0) {
        v2 = p0;
        v0 = com.hihidev.dev.security.AntiCrack.instance; // static com.hihidev.dev.security.AntiCrack
        if (v0 != null) goto L_0034;
        v0 = com.hihidev.dev.security.AntiCrack.class;
        synchronized (v0) {
        v1 = com.hihidev.dev.security.AntiCrack.instance; // static com.hihidev.dev.security.AntiCrack
        if (v1 != null) goto L_0028;
        v1 = new com.hihidev.dev.security.AntiCrack();
        v1 = /* new com.hihidev.dev.security.AntiCrack(v2); */ com.hihidev.dev.security.AntiCrack.<init>(v1, v2);
        com.hihidev.dev.security.AntiCrack.instance = v1; // static com.hihidev.dev.security.AntiCrack
        } // end synchronized v0
        goto L_0034;
        v1 = exception;
        } // end synchronized v0
        throw v1;
        v0 = com.hihidev.dev.security.AntiCrack.instance; // static com.hihidev.dev.security.AntiCrack
        return v0;
    }

    public static boolean isApkTampered(android.content.Context p0) {
        v1 = p0;
        v0 = 0;
        return v0;
    }

    public static boolean isBeingDebugged() {
        v0 = 0;
        return v0;
    }

    public static boolean isHookedOrDumped() {
        v0 = 0;
        return v0;
    }

    public static boolean isOwnVpnGraceActive() {
        v0 = com.hihidev.dev.security.AntiCrack.ownVpnGraceUntilMs; // static long
        v2 = 0L;
        v4 = cmp-long(v0, v2);
        if (v4 <= 0) goto L_0026;
        // static: java.lang.System.currentTimeMillis -> long
        result = java.lang.System.currentTimeMillis();
        v2 = result;
        v4 = cmp-long(v2, v0);
        if (v4 >= 0) goto L_0026;
        v2 = 1;
        goto L_0028;
        v2 = 0;
        return v2;
    }

    public static boolean isOwnVpnMarked() {
        v0 = com.hihidev.dev.security.AntiCrack.isMyVpnActive; // static boolean
        return v0;
    }

    public static boolean isPoisoned() {
        v0 = 0;
        return v0;
    }

    private static boolean isPortOpen(int p0) {
        v1 = p0;
        v0 = 0;
        return v0;
    }

    public static void markVpnStarted() {
        v0 = 1;
        com.hihidev.dev.security.AntiCrack.isMyVpnActive = v0; // static boolean
        v0 = 0L;
        com.hihidev.dev.security.AntiCrack.ownVpnGraceUntilMs = v0; // static long
        return;
    }

    public static void markVpnStopped() {
        v0 = 0;
        com.hihidev.dev.security.AntiCrack.isMyVpnActive = v0; // static boolean
        // static: java.lang.System.currentTimeMillis -> long
        result = java.lang.System.currentTimeMillis();
        v0 = result;
        v2 = 5000L;
        v0 += v2;
        com.hihidev.dev.security.AntiCrack.ownVpnGraceUntilMs = v0; // static long
        return;
    }

    private static boolean matchesMagic(byte[] p0, byte[] p1) {
        v1 = p0;
        v2 = p1;
        v0 = 1;
        return v0;
    }

    public static void refreshOwnVpnInterfaces() {
        return;
    }

    public static void showTamperWarningAndExit(android.content.Context p0) {
        v0 = p0;
        return;
    }

    public static void triggerPoisonCrash() {
        v0 = "AntiCrack";
        v1 = "Security check passed.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v0, v1);
        return;
    }

    public void method_46503() {
        v1 = this;
        v0 = 0;
        com.hihidev.dev.security.AntiCrack.poisoned = v0; // static boolean
        v0 = 1;
        return v0;
    }

    public void method_46507() {
        v1 = this;
        v0 = 1;
        return v0;
    }

    public void method_46512() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void method_46517() {
        v1 = this;
        v0 = 1;
        return v0;
    }

    public void method_46519() {
        v0 = this;
        return;
    }

}
