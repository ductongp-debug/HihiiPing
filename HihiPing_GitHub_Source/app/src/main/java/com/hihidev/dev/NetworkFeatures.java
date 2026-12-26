package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/NetworkFeatures;
public final class NetworkFeatures {

    // --- Static Fields ---
    private static long fireAt;
    private static long fireUntil;
    private static boolean firing;
    private static long ghostGeneration;
    private static final boolean[] ignored;
    private static volatile com.hihidev.dev.NetworkFeatures$Options options;
    private static long scopeAt;
    private static long scopeUntil;
    private static boolean scoping;
    private static long tpGeneration;
    private static int tpState;
    private static long underGeneration;
    private static long wallChangedAt;
    private static long wallGeneration;

    static {
        v7 = new com.hihidev.dev.NetworkFeatures$Options();
        v1 = 0;
        v2 = 0;
        v3 = 0;
        v4 = 0;
        v5 = 0;
        v6 = 3;
        v0 = v7;
        com.hihidev.dev.NetworkFeatures$Options.<init>(v0, v1, v2, v3, v4, v5, v6);
        com.hihidev.dev.NetworkFeatures.options = v7; // static com.hihidev.dev.NetworkFeatures$Options
        v0 = 256;
        v0 = new boolean[v0];
        com.hihidev.dev.NetworkFeatures.ignored = v0; // static boolean[]
        return;
    }

    private void NetworkFeatures() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void configure(boolean p0, boolean p1, boolean p2, boolean p3, boolean p4, int p5) {
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v12 = p3;
        v13 = p4;
        v14 = p5;
        v0 = com.hihidev.dev.NetworkFeatures.class;
        synchronized (v0) {
        v1 = com.hihidev.dev.NetworkFeatures.options; // static com.hihidev.dev.NetworkFeatures$Options
        v1 = v1.ghost; // boolean
        v2 = 1L;
        if (v1 == v10) goto L_0038;
        v4 = com.hihidev.dev.NetworkFeatures.ghostGeneration; // static long
        v4 += v2;
        com.hihidev.dev.NetworkFeatures.ghostGeneration = v4; // static long
        v1 = com.hihidev.dev.NetworkFeatures.options; // static com.hihidev.dev.NetworkFeatures$Options
        v1 = v1.under; // boolean
        if (v1 == v11) goto L_004e;
        v4 = com.hihidev.dev.NetworkFeatures.underGeneration; // static long
        v4 += v2;
        com.hihidev.dev.NetworkFeatures.underGeneration = v4; // static long
        v1 = com.hihidev.dev.NetworkFeatures.options; // static com.hihidev.dev.NetworkFeatures$Options
        v1 = v1.wall; // boolean
        if (v1 == v12) goto L_0070;
        v4 = com.hihidev.dev.NetworkFeatures.wallGeneration; // static long
        v4 += v2;
        com.hihidev.dev.NetworkFeatures.wallGeneration = v4; // static long
        // static: android.os.SystemClock.elapsedRealtime -> long
        result = android.os.SystemClock.elapsedRealtime();
        v4 = result;
        com.hihidev.dev.NetworkFeatures.wallChangedAt = v4; // static long
        v1 = com.hihidev.dev.NetworkFeatures.options; // static com.hihidev.dev.NetworkFeatures$Options
        v1 = v1.teleport; // boolean
        if (v1 == null) goto L_0090;
        if (v13 != null) goto L_0090;
        v1 = 0;
        com.hihidev.dev.NetworkFeatures.tpState = v1; // static int
        v4 = com.hihidev.dev.NetworkFeatures.tpGeneration; // static long
        v4 += v2;
        com.hihidev.dev.NetworkFeatures.tpGeneration = v4; // static long
        v1 = new com.hihidev.dev.NetworkFeatures$Options();
        v2 = v1;
        v3 = v9;
        v4 = v10;
        v5 = v11;
        v6 = v12;
        v7 = v13;
        v8 = v14;
        com.hihidev.dev.NetworkFeatures$Options.<init>(v2, v3, v4, v5, v6, v7, v8);
        com.hihidev.dev.NetworkFeatures.options = v1; // static com.hihidev.dev.NetworkFeatures$Options
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public static long ghostGeneration() {
        v0 = com.hihidev.dev.NetworkFeatures.ghostGeneration; // static long
        return v0;
    }

    public static void ignore(int p0, boolean p1) {
        v2 = p0;
        v3 = p1;
        if (v2 < 0) goto L_001a;
        v0 = com.hihidev.dev.NetworkFeatures.ignored; // static boolean[]
        v1 = v0.length;
        if (v2 >= v1) goto L_001a;
        v0[v0] = v3;
        return;
    }

    public static boolean ignored(int p0) {
        v2 = p0;
        if (v2 < 0) goto L_001c;
        v0 = com.hihidev.dev.NetworkFeatures.ignored; // static boolean[]
        v1 = v0.length;
        if (v2 < v1) goto L_0016;
        goto L_001c;
        v0 = v0[v0];
        return v0;
        v0 = 0;
        return v0;
    }

    public static boolean magnetActive() {
        v0 = com.hihidev.dev.NetworkFeatures.class;
        synchronized (v0) {
        // static: android.os.SystemClock.elapsedRealtime -> long
        result = android.os.SystemClock.elapsedRealtime();
        v1 = result;
        v3 = com.hihidev.dev.NetworkFeatures.options; // static com.hihidev.dev.NetworkFeatures$Options
        v3 = v3.magnet; // boolean
        if (v3 == null) goto L_0054;
        v3 = com.hihidev.dev.NetworkFeatures.firing; // static boolean
        v4 = 5000L;
        if (v3 == null) goto L_0036;
        v6 = com.hihidev.dev.NetworkFeatures.fireAt; // static long
        v6 = v1 - v6;
        v3 = cmp-long(v6, v4);
        if (v3 <= 0) goto L_004e;
        v3 = com.hihidev.dev.NetworkFeatures.scoping; // static boolean
        if (v3 == null) goto L_0054;
        v6 = com.hihidev.dev.NetworkFeatures.scopeAt; // static long
        v6 = v1 - v6;
        v3 = cmp-long(v6, v4);
        if (v3 > 0) goto L_0054;
        v3 = 1;
        goto L_0056;
        v3 = 0;
        } // end synchronized v0
        return v3;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public static void observe(int p0, boolean p1) {
        v7 = p0;
        v8 = p1;
        v0 = com.hihidev.dev.NetworkFeatures.class;
        synchronized (v0) {
        if (v8 == null) goto L_0080;
        // static: android.os.SystemClock.elapsedRealtime -> long
        result = android.os.SystemClock.elapsedRealtime();
        v1 = result;
        v3 = 1;
        v4 = 0L;
        v6 = 0;
        switch (v7) { /* packed/sparse-switch */ }
        goto L_0080;
        com.hihidev.dev.NetworkFeatures.scoping = v6; // static boolean
        com.hihidev.dev.NetworkFeatures.scopeUntil = v4; // static long
        goto L_0080;
        com.hihidev.dev.NetworkFeatures.scoping = v3; // static boolean
        com.hihidev.dev.NetworkFeatures.scopeAt = v1; // static long
        v3 = 1800L;
        v3 += v1;
        com.hihidev.dev.NetworkFeatures.scopeUntil = v3; // static long
        goto L_0080;
        com.hihidev.dev.NetworkFeatures.firing = v6; // static boolean
        com.hihidev.dev.NetworkFeatures.fireUntil = v4; // static long
        goto L_0080;
        com.hihidev.dev.NetworkFeatures.scoping = v6; // static boolean
        com.hihidev.dev.NetworkFeatures.firing = v6; // static boolean
        com.hihidev.dev.NetworkFeatures.scopeUntil = v4; // static long
        com.hihidev.dev.NetworkFeatures.fireUntil = v4; // static long
        goto L_0080;
        com.hihidev.dev.NetworkFeatures.firing = v3; // static boolean
        com.hihidev.dev.NetworkFeatures.fireAt = v1; // static long
        v3 = 700L;
        v3 += v1;
        com.hihidev.dev.NetworkFeatures.fireUntil = v3; // static long
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
        v99 = v0;
        android.app.ActivityManager$MemoryInfo.availMem = v0; // static long
        android.app.ActivityManager$MemoryInfo.availMem = v0; // static long
        android.app.ActivityManager$MemoryInfo.availMem = v0; // static long
        v0 = (double) v0;
        v0 = (int) v0;
        v0 = v0 * v0;
        v0 += v0;
        v0 <<= v0;
        // fill-array-data v0
        // fill-array-data v0
        v0 = result;
        v0 = v0;
        v0 = v0;
        v0 = result;
        v0 = 0L;
    }

    public static com.hihidev.dev.NetworkFeatures$Options options() {
        v0 = com.hihidev.dev.NetworkFeatures.options; // static com.hihidev.dev.NetworkFeatures$Options
        return v0;
    }

    public static void resetRuntime() {
        v0 = com.hihidev.dev.NetworkFeatures.class;
        synchronized (v0) {
        v1 = 0;
        com.hihidev.dev.NetworkFeatures.scoping = v1; // static boolean
        com.hihidev.dev.NetworkFeatures.firing = v1; // static boolean
        v2 = 0L;
        com.hihidev.dev.NetworkFeatures.scopeUntil = v2; // static long
        com.hihidev.dev.NetworkFeatures.fireUntil = v2; // static long
        com.hihidev.dev.NetworkFeatures.tpState = v1; // static int
        v2 = com.hihidev.dev.NetworkFeatures.tpGeneration; // static long
        v4 = 1L;
        v2 += v4;
        com.hihidev.dev.NetworkFeatures.tpGeneration = v2; // static long
        v2 = com.hihidev.dev.NetworkFeatures.ghostGeneration; // static long
        v2 += v4;
        com.hihidev.dev.NetworkFeatures.ghostGeneration = v2; // static long
        v2 = com.hihidev.dev.NetworkFeatures.underGeneration; // static long
        v2 += v4;
        com.hihidev.dev.NetworkFeatures.underGeneration = v2; // static long
        v2 = com.hihidev.dev.NetworkFeatures.wallGeneration; // static long
        v2 += v4;
        com.hihidev.dev.NetworkFeatures.wallGeneration = v2; // static long
        // static: android.os.SystemClock.elapsedRealtime -> long
        result = android.os.SystemClock.elapsedRealtime();
        v2 = result;
        com.hihidev.dev.NetworkFeatures.wallChangedAt = v2; // static long
        v2 = 0;
        v3 = com.hihidev.dev.NetworkFeatures.ignored; // static boolean[]
        v4 = v3.length;
        if (v2 >= v4) goto L_0070;
        v0[v3] = v1;
        v2 = v2 + 1;
        goto L_005a;
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public static void setMagnet(boolean p0) {
        v9 = p0;
        v0 = com.hihidev.dev.NetworkFeatures.class;
        synchronized (v0) {
        v8 = new com.hihidev.dev.NetworkFeatures$Options();
        v1 = com.hihidev.dev.NetworkFeatures.options; // static com.hihidev.dev.NetworkFeatures$Options
        v3 = v1.ghost; // boolean
        v1 = com.hihidev.dev.NetworkFeatures.options; // static com.hihidev.dev.NetworkFeatures$Options
        v4 = v1.under; // boolean
        v1 = com.hihidev.dev.NetworkFeatures.options; // static com.hihidev.dev.NetworkFeatures$Options
        v5 = v1.wall; // boolean
        v1 = com.hihidev.dev.NetworkFeatures.options; // static com.hihidev.dev.NetworkFeatures$Options
        v6 = v1.teleport; // boolean
        v1 = com.hihidev.dev.NetworkFeatures.options; // static com.hihidev.dev.NetworkFeatures$Options
        v7 = v1.speed; // int
        v1 = v8;
        v2 = v9;
        com.hihidev.dev.NetworkFeatures$Options.<init>(v1, v2, v3, v4, v5, v6, v7);
        com.hihidev.dev.NetworkFeatures.options = v8; // static com.hihidev.dev.NetworkFeatures$Options
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public static boolean underActive() {
        v0 = com.hihidev.dev.NetworkFeatures.class;
        synchronized (v0) {
        // static: android.os.SystemClock.elapsedRealtime -> long
        result = android.os.SystemClock.elapsedRealtime();
        v1 = result;
        v3 = com.hihidev.dev.NetworkFeatures.options; // static com.hihidev.dev.NetworkFeatures$Options
        v3 = v3.under; // boolean
        if (v3 == null) goto L_0030;
        v3 = com.hihidev.dev.NetworkFeatures.firing; // static boolean
        if (v3 != null) goto L_0030;
        v3 = com.hihidev.dev.NetworkFeatures.scoping; // static boolean
        if (v3 != null) goto L_0030;
        v3 = 1;
        goto L_0032;
        v3 = 0;
        } // end synchronized v0
        return v3;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public static long underGeneration() {
        v0 = com.hihidev.dev.NetworkFeatures.underGeneration; // static long
        return v0;
    }

    public static long wallChangedAt() {
        v0 = com.hihidev.dev.NetworkFeatures.wallChangedAt; // static long
        return v0;
    }

    public static long wallGeneration() {
        v0 = com.hihidev.dev.NetworkFeatures.wallGeneration; // static long
        return v0;
    }

}
