package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/FreezeController;
public final class FreezeController {

    // --- Static Fields ---
    private static volatile int CMD_FIRE_START;
    private static volatile int CMD_FIRE_STOP;
    private static volatile int CMD_RESET;
    private static volatile int CMD_SCOPE_START;
    private static volatile int CMD_SCOPE_STOP;
    private static final long FIRE_HOLD_MS;
    private static final long MAX_FIRE_BURST_MS;
    private static final long SCOPE_HOLD_MS;
    private static volatile boolean aimLag;
    private static volatile boolean autoFreeze;
    private static final java.util.concurrent.ConcurrentHashMap candidateLogs;
    private static volatile long firePulseUntil;
    private static volatile boolean firing;
    private static volatile long lastCandidateLog;
    private static volatile long lastFeedLog;
    private static volatile long lastFireStart;
    private static volatile long lastFreezeLog;
    private static volatile long lastPoseSeenLog;
    private static volatile long lastScopeStart;
    private static volatile boolean lastStateActive;
    private static volatile boolean manualFreeze;
    private static volatile long rewrittenPoses;
    private static volatile boolean scopeFreeze;
    private static volatile long scopePulseUntil;
    private static volatile boolean scoping;

    static {
        v0 = 0;
        com.hihidev.dev.FreezeController.aimLag = v0; // static boolean
        com.hihidev.dev.FreezeController.autoFreeze = v0; // static boolean
        com.hihidev.dev.FreezeController.scopeFreeze = v0; // static boolean
        com.hihidev.dev.FreezeController.manualFreeze = v0; // static boolean
        com.hihidev.dev.FreezeController.firing = v0; // static boolean
        com.hihidev.dev.FreezeController.scoping = v0; // static boolean
        v1 = 0L;
        com.hihidev.dev.FreezeController.lastFireStart = v1; // static long
        com.hihidev.dev.FreezeController.lastScopeStart = v1; // static long
        com.hihidev.dev.FreezeController.firePulseUntil = v1; // static long
        com.hihidev.dev.FreezeController.scopePulseUntil = v1; // static long
        com.hihidev.dev.FreezeController.lastFreezeLog = v1; // static long
        com.hihidev.dev.FreezeController.lastPoseSeenLog = v1; // static long
        com.hihidev.dev.FreezeController.lastCandidateLog = v1; // static long
        com.hihidev.dev.FreezeController.lastFeedLog = v1; // static long
        com.hihidev.dev.FreezeController.rewrittenPoses = v1; // static long
        v1 = new java.util.concurrent.ConcurrentHashMap();
        v1 = /* new java.util.concurrent.ConcurrentHashMap(); */ java.util.concurrent.ConcurrentHashMap.<init>(v1);
        com.hihidev.dev.FreezeController.candidateLogs = v1; // static java.util.concurrent.ConcurrentHashMap
        v1 = 99;
        com.hihidev.dev.FreezeController.CMD_FIRE_START = v1; // static int
        v1 = 195;
        com.hihidev.dev.FreezeController.CMD_FIRE_STOP = v1; // static int
        v1 = 103;
        com.hihidev.dev.FreezeController.CMD_RESET = v1; // static int
        v1 = 187;
        com.hihidev.dev.FreezeController.CMD_SCOPE_START = v1; // static int
        v1 = 168;
        com.hihidev.dev.FreezeController.CMD_SCOPE_STOP = v1; // static int
        com.hihidev.dev.FreezeController.lastStateActive = v0; // static boolean
        return;
    }

    private void FreezeController() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static java.lang.String dumpCmdIds() {
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "CMD_IDs: fire=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = com.hihidev.dev.FreezeController.CMD_FIRE_START; // static int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = " fireStop=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = com.hihidev.dev.FreezeController.CMD_FIRE_STOP; // static int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = " reset=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = com.hihidev.dev.FreezeController.CMD_RESET; // static int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = " scope=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = com.hihidev.dev.FreezeController.CMD_SCOPE_START; // static int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = " scopeStop=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = com.hihidev.dev.FreezeController.CMD_SCOPE_STOP; // static int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        return v0;
    }

    private static boolean fireActive(long p0) {
        v6 = v0;
        v0 = com.hihidev.dev.FreezeController.firing; // static boolean
        v1 = 0;
        if (v0 != null) goto L_001c;
        v2 = com.hihidev.dev.FreezeController.firePulseUntil; // static long
        v0 = cmp-long(v6, v2);
        if (v0 < 0) goto L_001c;
        return v1;
        v0 = com.hihidev.dev.FreezeController.firing; // static boolean
        if (v0 == null) goto L_003e;
        v2 = com.hihidev.dev.FreezeController.lastFireStart; // static long
        v2 = v6 - v2;
        v4 = 1200L;
        v0 = cmp-long(v2, v4);
        if (v0 <= 0) goto L_003e;
        com.hihidev.dev.FreezeController.firing = v1; // static boolean
        return v1;
        v0 = com.hihidev.dev.FreezeController.firing; // static boolean
        if (v0 != null) goto L_0052;
        v2 = com.hihidev.dev.FreezeController.firePulseUntil; // static long
        v0 = cmp-long(v6, v2);
        if (v0 >= 0) goto L_0054;
        v1 = 1;
        return v1;
    }

    public static int getFireCmd() {
        v0 = com.hihidev.dev.FreezeController.CMD_FIRE_START; // static int
        return v0;
    }

    public static int getFireStopCmd() {
        v0 = com.hihidev.dev.FreezeController.CMD_FIRE_STOP; // static int
        return v0;
    }

    public static int getScopeCmd() {
        v0 = com.hihidev.dev.FreezeController.CMD_SCOPE_START; // static int
        return v0;
    }

    public static int getScopeStopCmd() {
        v0 = com.hihidev.dev.FreezeController.CMD_SCOPE_STOP; // static int
        return v0;
    }

    public static boolean isAimLag() {
        v0 = com.hihidev.dev.FreezeController.aimLag; // static boolean
        return v0;
    }

    public static boolean isAutoFreeze() {
        v0 = com.hihidev.dev.FreezeController.autoFreeze; // static boolean
        return v0;
    }

    public static boolean isFireStart(int p0) {
        v1 = p0;
        v0 = com.hihidev.dev.FreezeController.CMD_FIRE_START; // static int
        if (v1 == v0) goto L_0026;
        v0 = 99;
        if (v1 == v0) goto L_0026;
        v0 = 104;
        if (v1 != v0) goto L_0020;
        goto L_0026;
        v0 = 0;
        goto L_0028;
        v0 = 1;
        return v0;
    }

    public static boolean isFireStop(int p0) {
        v1 = p0;
        v0 = com.hihidev.dev.FreezeController.CMD_FIRE_STOP; // static int
        if (v1 == v0) goto L_0036;
        v0 = 195;
        if (v1 == v0) goto L_0036;
        v0 = 105;
        if (v1 == v0) goto L_0036;
        v0 = com.hihidev.dev.FreezeController.CMD_RESET; // static int
        if (v1 == v0) goto L_0036;
        v0 = 103;
        if (v1 != v0) goto L_0030;
        goto L_0036;
        v0 = 0;
        goto L_0038;
        v0 = 1;
        return v0;
    }

    public static boolean isFreezeActive() {
        v0 = com.hihidev.dev.FreezeController.class;
        synchronized (v0) {
        // static: android.os.SystemClock.elapsedRealtime -> long
        result = android.os.SystemClock.elapsedRealtime();
        v1 = result;
        v3 = 0;
        v4 = com.hihidev.dev.FreezeController.manualFreeze; // static boolean
        if (v4 == null) goto L_001e;
        v3 = 1;
        goto L_0044;
        v4 = com.hihidev.dev.FreezeController.aimLag; // static boolean
        if (v4 != null) goto L_002e;
        v4 = com.hihidev.dev.FreezeController.autoFreeze; // static boolean
        if (v4 == null) goto L_0044;
        v4 = com.hihidev.dev.FreezeController.firing; // static boolean
        if (v4 != null) goto L_0042;
        v4 = com.hihidev.dev.FreezeController.firePulseUntil; // static long
        v6 = cmp-long(v1, v4);
        if (v6 >= 0) goto L_0044;
        v3 = 1;
        if (v3 != null) goto L_0066;
        v4 = com.hihidev.dev.FreezeController.scopeFreeze; // static boolean
        if (v4 == null) goto L_0066;
        v4 = com.hihidev.dev.FreezeController.scoping; // static boolean
        if (v4 != null) goto L_0064;
        v4 = com.hihidev.dev.FreezeController.scopePulseUntil; // static long
        v6 = cmp-long(v1, v4);
        if (v6 >= 0) goto L_0066;
        v3 = 1;
        v4 = com.hihidev.dev.FreezeController.lastStateActive; // static boolean
        if (v4 == null) goto L_0078;
        if (v3 != null) goto L_0078;
        com.hihidev.dev.FreezeController.onUnfreezeTriggered();
        com.hihidev.dev.FreezeController.lastStateActive = v3; // static boolean
        } // end synchronized v0
        return v3;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public static boolean isManualFreeze() {
        v0 = com.hihidev.dev.FreezeController.manualFreeze; // static boolean
        return v0;
    }

    public static boolean isScopeFreeze() {
        v0 = com.hihidev.dev.FreezeController.scopeFreeze; // static boolean
        return v0;
    }

    public static boolean isScopeStart(int p0) {
        v1 = p0;
        v0 = com.hihidev.dev.FreezeController.CMD_SCOPE_START; // static int
        if (v1 == v0) goto L_0026;
        v0 = 187;
        if (v1 == v0) goto L_0026;
        v0 = 137;
        if (v1 != v0) goto L_0020;
        goto L_0026;
        v0 = 0;
        goto L_0028;
        v0 = 1;
        return v0;
    }

    public static boolean isScopeStop(int p0) {
        v1 = p0;
        v0 = com.hihidev.dev.FreezeController.CMD_SCOPE_STOP; // static int
        if (v1 == v0) goto L_0036;
        v0 = 168;
        if (v1 == v0) goto L_0036;
        v0 = 138;
        if (v1 == v0) goto L_0036;
        v0 = com.hihidev.dev.FreezeController.CMD_RESET; // static int
        if (v1 == v0) goto L_0036;
        v0 = 103;
        if (v1 != v0) goto L_0030;
        goto L_0036;
        v0 = 0;
        goto L_0038;
        v0 = 1;
        return v0;
    }

    private static void logCandidate(int p0, int p1, boolean p2, long p3) {
        v0 = 305;
        noxid.fox.sckit.VMPPBridge.s_IIZJ_V(v0, p0, p1, p2, p3, v5);
        return;
    }

    public static void observeCommand(int p0, byte[] p1, boolean p2) {
        v0 = 309;
        noxid.fox.sckit.VMPPBridge.s_ILZ_V(v0, p0, p1, p2);
        return;
    }

    public static void observePoseCommand(java.lang.String p0, int p1) {
        v7 = p0;
        v8 = p1;
        // static: android.os.SystemClock.elapsedRealtime -> long
        result = android.os.SystemClock.elapsedRealtime();
        v0 = result;
        v2 = com.hihidev.dev.FreezeController.lastPoseSeenLog; // static long
        v2 = v0 - v2;
        v4 = 1000L;
        v6 = cmp-long(v2, v4);
        if (v6 >= 0) goto L_0026;
        return;
        com.hihidev.dev.FreezeController.lastPoseSeenLog = v0; // static long
        // static: com.hihidev.dev.FreezeController.fireActive -> boolean
        result = com.hihidev.dev.FreezeController.fireActive(v0, v1);
        v2 = result;
        // static: com.hihidev.dev.FreezeController.scopeActive -> boolean
        result = com.hihidev.dev.FreezeController.scopeActive(v0, v1);
        v3 = result;
        v4 = com.hihidev.dev.FreezeController.manualFreeze; // static boolean
        if (v4 != null) goto L_006c;
        v4 = com.hihidev.dev.FreezeController.aimLag; // static boolean
        if (v4 == null) goto L_0066;
        v4 = com.hihidev.dev.FreezeController.autoFreeze; // static boolean
        if (v4 == null) goto L_0056;
        if (v2 != null) goto L_006c;
        v4 = com.hihidev.dev.FreezeController.scopeFreeze; // static boolean
        if (v4 == null) goto L_0066;
        if (v3 == null) goto L_0066;
        goto L_006c;
        v4 = 0;
        goto L_006e;
        v4 = 1;
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "Lag pose C2S cmd=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v8);
        v6 = " freeze=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v4);
        v6 = " manual=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v6 = com.hihidev.dev.FreezeController.manualFreeze; // static boolean
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v6 = " aim=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v6 = com.hihidev.dev.FreezeController.aimLag; // static boolean
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v6 = " auto=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v6 = com.hihidev.dev.FreezeController.autoFreeze; // static boolean
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v6 = " fire=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v2);
        v6 = " scopeFlag=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v6 = com.hihidev.dev.FreezeController.scopeFreeze; // static boolean
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v6 = " scoping=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v3);
        v6 = " ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        com.hihidev.dev.NetworkLog.state(v5);
        return;
    }

    private static void onUnfreezeTriggered() {
        com.hihidev.dev.PoseFreezeEngine.clearHeld();
        com.hihidev.dev.NativeBridge.nativeFlushFreezeBufferSafe();
        v0 = com.hihidev.dev.MyVpnService.sInstance; // static com.hihidev.dev.MyVpnService
        if (v0 == null) goto L_0034;
        v0 = com.hihidev.dev.MyVpnService.sInstance; // static com.hihidev.dev.MyVpnService
        // static: java.lang.System.currentTimeMillis -> long
        result = java.lang.System.currentTimeMillis();
        v1 = result;
        v0.unfreeze = v1; // long
        v0 = com.hihidev.dev.MyVpnService.sInstance; // static com.hihidev.dev.MyVpnService
        com.hihidev.dev.MyVpnService._flushFreezeBuffer(v0);
        goto L_0034;
        v0 = exception;
        return;
    }

    public static void recordDownlinkFeed(java.lang.String p0, int p1, int p2, int p3, int p4, boolean p5) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v11 = p4;
        v12 = p5;
        if (v9 <= 0) goto L_0106;
        v0 = com.hihidev.dev.FreezeController.manualFreeze; // static boolean
        if (v0 != null) goto L_002c;
        v0 = com.hihidev.dev.FreezeController.aimLag; // static boolean
        if (v0 == null) goto L_0106;
        // static: android.os.SystemClock.elapsedRealtime -> long
        result = android.os.SystemClock.elapsedRealtime();
        v0 = result;
        v2 = com.hihidev.dev.FreezeController.lastFeedLog; // static long
        v2 = v0 - v2;
        v4 = 1000L;
        v6 = cmp-long(v2, v4);
        if (v6 >= 0) goto L_004a;
        return;
        com.hihidev.dev.FreezeController.lastFeedLog = v0; // static long
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Freeze feed S2C cmd=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v8);
        v3 = " entities=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v9);
        v3 = " live=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v10);
        v3 = " held=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v11);
        v3 = " active=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v12);
        v3 = " fire=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // static: com.hihidev.dev.FreezeController.fireActive -> boolean
        result = com.hihidev.dev.FreezeController.fireActive(v0, v1);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = " scope=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // static: com.hihidev.dev.FreezeController.scopeActive -> boolean
        result = com.hihidev.dev.FreezeController.scopeActive(v0, v1);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = " ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        com.hihidev.dev.NetworkLog.state(v2);
        return;
    }

    public static void recordDownlinkRewrite(java.lang.String p0, int p1, int p2) {
        v9 = p0;
        v10 = p1;
        v11 = p2;
        if (v11 > 0) goto L_0012;
        return;
        // static: android.os.SystemClock.elapsedRealtime -> long
        result = android.os.SystemClock.elapsedRealtime();
        v0 = result;
        v2 = com.hihidev.dev.FreezeController.rewrittenPoses; // static long
        v4 = 1L;
        v2 += v4;
        com.hihidev.dev.FreezeController.rewrittenPoses = v2; // static long
        v4 = com.hihidev.dev.FreezeController.lastFreezeLog; // static long
        v4 = v0 - v4;
        v6 = 1000L;
        v8 = cmp-long(v4, v6);
        if (v8 < 0) goto L_00a0;
        com.hihidev.dev.FreezeController.lastFreezeLog = v0; // static long
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "Freeze rewrite S2C cmd=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v10);
        v5 = " entities=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v11);
        v5 = " total=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v2, v3);
        v5 = " ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v9);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        com.hihidev.dev.NetworkLog.state(v4);
        return;
    }

    public static void resetRuntime() {
        v0 = 0;
        com.hihidev.dev.FreezeController.firing = v0; // static boolean
        com.hihidev.dev.FreezeController.scoping = v0; // static boolean
        v0 = 0L;
        com.hihidev.dev.FreezeController.firePulseUntil = v0; // static long
        com.hihidev.dev.FreezeController.scopePulseUntil = v0; // static long
        com.hihidev.dev.FreezeController.lastFreezeLog = v0; // static long
        com.hihidev.dev.FreezeController.lastPoseSeenLog = v0; // static long
        com.hihidev.dev.FreezeController.lastCandidateLog = v0; // static long
        com.hihidev.dev.FreezeController.lastFeedLog = v0; // static long
        com.hihidev.dev.FreezeController.rewrittenPoses = v0; // static long
        v0 = com.hihidev.dev.FreezeController.candidateLogs; // static java.util.concurrent.ConcurrentHashMap
        java.util.concurrent.ConcurrentHashMap.clear(v0);
        return;
    }

    private static boolean scopeActive(long p0) {
        v6 = v0;
        v0 = com.hihidev.dev.FreezeController.scoping; // static boolean
        v1 = 0;
        if (v0 != null) goto L_001c;
        v2 = com.hihidev.dev.FreezeController.scopePulseUntil; // static long
        v0 = cmp-long(v6, v2);
        if (v0 < 0) goto L_001c;
        return v1;
        v0 = com.hihidev.dev.FreezeController.scoping; // static boolean
        if (v0 == null) goto L_003e;
        v2 = com.hihidev.dev.FreezeController.lastScopeStart; // static long
        v2 = v6 - v2;
        v4 = 500L;
        v0 = cmp-long(v2, v4);
        if (v0 <= 0) goto L_003e;
        com.hihidev.dev.FreezeController.scoping = v1; // static boolean
        return v1;
        v0 = com.hihidev.dev.FreezeController.scoping; // static boolean
        if (v0 != null) goto L_0052;
        v2 = com.hihidev.dev.FreezeController.scopePulseUntil; // static long
        v0 = cmp-long(v6, v2);
        if (v0 >= 0) goto L_0054;
        v1 = 1;
        return v1;
    }

    public static void setAimLag(boolean p0) {
        v2 = p0;
        com.hihidev.dev.FreezeController.aimLag = v2; // static boolean
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "Aim Lag=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        com.hihidev.dev.NetworkLog.state(v0);
        return;
    }

    public static void setAutoFreeze(boolean p0) {
        v2 = p0;
        com.hihidev.dev.FreezeController.autoFreeze = v2; // static boolean
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "Auto Freeze=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        com.hihidev.dev.NetworkLog.state(v0);
        return;
    }

    public static void setManualFreeze(boolean p0) {
        v2 = p0;
        com.hihidev.dev.FreezeController.manualFreeze = v2; // static boolean
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "Freeze thủ cô";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        com.hihidev.dev.NetworkLog.state(v0);
        return;
    }

    public static void setScannedFireCmd(int p0) {
        v2 = p0;
        if (v2 <= 0) goto L_0036;
        com.hihidev.dev.FreezeController.CMD_FIRE_START = v2; // static int
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "FreezeController: Cập nhật FIRE CM";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        com.hihidev.dev.NetworkLog.state(v0);
        return;
    }

    public static void setScannedFireStopCmd(int p0) {
        v2 = p0;
        if (v2 <= 0) goto L_0036;
        com.hihidev.dev.FreezeController.CMD_FIRE_STOP = v2; // static int
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "FreezeController: Cập nhật FIRE STOP CM";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        com.hihidev.dev.NetworkLog.state(v0);
        return;
    }

    public static void setScannedScopeCmd(int p0) {
        v2 = p0;
        if (v2 <= 0) goto L_0036;
        com.hihidev.dev.FreezeController.CMD_SCOPE_START = v2; // static int
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "FreezeController: Cập nhật SCOPE CM";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        com.hihidev.dev.NetworkLog.state(v0);
        return;
    }

    public static void setScannedScopeStopCmd(int p0) {
        v2 = p0;
        if (v2 <= 0) goto L_0036;
        com.hihidev.dev.FreezeController.CMD_SCOPE_STOP = v2; // static int
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "FreezeController: Cập nhật SCOPE STOP CM";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        com.hihidev.dev.NetworkLog.state(v0);
        return;
    }

    public static void setScopeFreeze(boolean p0) {
        v2 = p0;
        com.hihidev.dev.FreezeController.scopeFreeze = v2; // static boolean
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "Scope Freeze=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        com.hihidev.dev.NetworkLog.state(v0);
        return;
    }

    private static boolean valid(int p0) {
        v1 = p0;
        if (v1 <= 0) goto L_0018;
        v0 = 65535;
        if (v1 > v0) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

}
