package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/NativeBridge;
public final class NativeBridge {

    // --- Static Fields ---
    public static final int ESP_MOCO;
    public static final int FREEZE;
    public static final int FREEZE_AUTO;
    public static final int FREEZE_FIRING;
    public static final int FREEZE_SCOPE;
    public static final int HEADSHOT;
    public static final int ICEWALL;
    public static final int MARKER_TYPE;
    private static java.lang.String TAG;
    private static volatile java.lang.String error;
    private static boolean nativeAvailable;
    private static volatile java.lang.String version;

    static {
        v0 = "09Team-Native";
        com.hihidev.dev.NativeBridge.TAG = v0; // static java.lang.String
        v0 = 0;
        com.hihidev.dev.NativeBridge.nativeAvailable = v0; // static boolean
        v1 = "Yiru";
        java.lang.System.loadLibrary(v1);
        v1 = 1;
        com.hihidev.dev.NativeBridge.nativeAvailable = v1; // static boolean
        goto L_002c;
        v1 = exception;
        com.hihidev.dev.NativeBridge.nativeAvailable = v0; // static boolean
        v0 = "unavailable";
        com.hihidev.dev.NativeBridge.version = v0; // static java.lang.String
        v0 = 0;
        com.hihidev.dev.NativeBridge.error = v0; // static java.lang.String
        return;
    }

    private void NativeBridge() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void applyFeatureSafe(java.lang.String p0, boolean p1) {
        v3 = p0;
        v4 = p1;
        if (v3 != null) goto L_000e;
        return;
        v0 = "radar";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v3);
        v0 = result;
        if (v0 == null) goto L_002a;
        com.hihidev.dev.EspOverlayManager.setRadarEnabled(v4);
        goto L_00ee;
        v0 = "esp";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v3);
        v0 = result;
        if (v0 == null) goto L_0046;
        com.hihidev.dev.EspOverlayManager.setEspEnabled(v4);
        goto L_00ee;
        v0 = "freeze";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v3);
        v0 = result;
        if (v0 == null) goto L_0062;
        com.hihidev.dev.FreezeOverlayManager.setEnabled(v4);
        goto L_00ee;
        v0 = "auto_freeze";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v3);
        v0 = result;
        if (v0 == null) goto L_0092;
        com.hihidev.dev.FreezeController.setAutoFreeze(v4);
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v0 == null) goto L_00ee;
        com.hihidev.dev.NativeBridge.nativeAimLagSetAutoFreeze(v4);
        goto L_00ee;
        v0 = exception;
        goto L_00ee;
        v0 = "aim_lag";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v3);
        v0 = result;
        if (v0 == null) goto L_00c2;
        com.hihidev.dev.FreezeController.setAimLag(v4);
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v0 == null) goto L_00ee;
        com.hihidev.dev.NativeBridge.nativeAimLagSetEnabled(v4);
        goto L_00ee;
        v0 = exception;
        goto L_00ee;
        v0 = "scope_freeze";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v3);
        v0 = result;
        if (v0 == null) goto L_00ee;
        com.hihidev.dev.FreezeController.setScopeFreeze(v4);
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v0 == null) goto L_00ee;
        com.hihidev.dev.NativeBridge.nativeAimLagSetScopeFreeze(v4);
        goto L_00ee;
        v0 = exception;
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v0 == null) goto L_0114;
        com.hihidev.dev.NativeBridge.nativeApplyFeature(v3, v4);
        goto L_0114;
        v0 = exception;
        v1 = "09Team-Native";
        v2 = "nativeApplyFeature unavailable";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v2, v0);
        return;
    }

    public static boolean authenticatedGate() {
        v0 = 1;
        return v0;
    }

    public static byte[][] buildInjectPacketsSafe(java.lang.String p0) {
        v3 = p0;
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v0 == null) goto L_0044;
        if (v3 == null) goto L_0044;
        v0 = 1;
        v0 = new byte[v0];
        // static: com.hihidev.dev.NativeBridge.serverGetInjectedPackets -> int
        result = com.hihidev.dev.NativeBridge.serverGetInjectedPackets(v3, v0);
        v1 = result;
        if (v1 <= 0) goto L_0028;
        v1 = v0;
        goto L_002e;
        v1 = 0;
        v1 = new byte[v1];
        return v1;
        v0 = exception;
        v1 = "09Team-Native";
        v2 = "Native packet injection unavailable";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v2, v0);
        v0 = 0;
        return v0;
    }

    public static void clearEntitiesSafe() {
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v0 != null) goto L_000a;
        return;
        com.hihidev.dev.NativeBridge.nativeClearEntities();
        goto L_0016;
        v0 = exception;
        return;
    }

    public static boolean detectFridaJni() {
        v0 = 0;
        return v0;
    }

    public static boolean gate() {
        v0 = 1;
        return v0;
    }

    public static java.lang.String getAuthStatusMessage() {
        v0 = "WSS OK";
        return v0;
    }

    public static java.lang.String getClosedReason() {
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        v1 = "Ứng dụng tạm thời ";
        if (v0 != null) goto L_0010;
        return v1;
        // static: com.hihidev.dev.NativeBridge.nativeGetClosedReason -> java.lang.String
        result = com.hihidev.dev.NativeBridge.nativeGetClosedReason();
        v0 = result;
        if (v0 == null) goto L_002a;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v0);
        v2 = result;
        if (v2 != null) goto L_002a;
        v1 = v0;
        return v1;
        v0 = exception;
        return v1;
    }

    public static java.lang.String getError() {
        v0 = com.hihidev.dev.NativeBridge.error; // static java.lang.String
        return v0;
    }

    public static int getEspRenderBufferSafe(float p0, float p1, float p2, float p3, float[] p4, int p5) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v7 = p5;
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        v1 = -1;
        if (v0 == null) goto L_0038;
        if (v6 != null) goto L_002a;
        goto L_0038;
        result = com.hihidev.dev.NativeBridge.serverGetEspRenderBuffer(v2, v3, v4, v5, v6, v7); // int
        v0 = result;
        return v0;
        v0 = exception;
        return v1;
        return v1;
    }

    public static float[] getEspSnapshotSafe() {
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        v1 = 0;
        if (v0 != null) goto L_000c;
        return v1;
        v0 = 389;
        v0 = new float[v0];
        v2 = 64;
        // static: com.hihidev.dev.NativeBridge.serverGetEspSnapshot -> int
        result = com.hihidev.dev.NativeBridge.serverGetEspSnapshot(v0, v2);
        v2 = result;
        if (v2 < 0) goto L_0026;
        return v0;
        return v1;
        v0 = exception;
        return v1;
    }

    public static java.lang.String getKeyUrl() {
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        v1 = "";
        if (v0 != null) goto L_000e;
        return v1;
        // static: com.hihidev.dev.NativeBridge.nativeGetKeyUrl -> java.lang.String
        result = com.hihidev.dev.NativeBridge.nativeGetKeyUrl();
        v0 = result;
        if (v0 == null) goto L_001c;
        v1 = v0;
        return v1;
        v0 = exception;
        return v1;
    }

    public static int getMocoId() {
        v0 = 7;
        return v0;
    }

    public static java.lang.String getServerFeaturesJson() {
        v0 = "[{\"id\":2,\"name\":\"ESP\",\"action\":\"esp\",\"children\":[]},{\"id\":3,\"name\":\"Freeze\",\"action\":\"freeze\",\"children\":[]}]";
        return v0;
    }

    public static java.lang.String getSessionToken() {
        v0 = "BYPASS-LOCAL-09TEAM";
        return v0;
    }

    public static java.lang.String getVersion() {
        v0 = com.hihidev.dev.NativeBridge.version; // static java.lang.String
        return v0;
    }

    public static java.lang.String getVpnDisabledReason() {
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        v1 = "Tính năng VPN tạm thời b";
        if (v0 != null) goto L_0010;
        return v1;
        // static: com.hihidev.dev.NativeBridge.nativeGetVpnDisabledReason -> java.lang.String
        result = com.hihidev.dev.NativeBridge.nativeGetVpnDisabledReason();
        v0 = result;
        if (v0 == null) goto L_002a;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v0);
        v2 = result;
        if (v2 != null) goto L_002a;
        v1 = v0;
        return v1;
        v0 = exception;
        return v1;
    }

    public static void initialize() {
        v0 = "09Team-Native";
        v1 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v1 == null) goto L_0032;
        com.hihidev.dev.NativeBridge.serverInit();
        v1 = "Native engine ready";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v0, v1);
        goto L_0032;
        v1 = exception;
        v2 = "Native state initialization failed";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v0, v2, v1);
        return;
    }

    public static boolean isAimLagActiveNative() {
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v0 != null) goto L_0012;
        // static: com.hihidev.dev.FreezeController.isAimLag -> boolean
        result = com.hihidev.dev.FreezeController.isAimLag();
        v0 = result;
        return v0;
        // static: com.hihidev.dev.NativeBridge.nativeAimLagIsActive -> boolean
        result = com.hihidev.dev.NativeBridge.nativeAimLagIsActive();
        v0 = result;
        return v0;
        v0 = exception;
        // static: com.hihidev.dev.FreezeController.isAimLag -> boolean
        result = com.hihidev.dev.FreezeController.isAimLag();
        v1 = result;
        return v1;
    }

    public static boolean isAvailable() {
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        return v0;
    }

    public static boolean isNativeAvailable() {
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        return v0;
    }

    public static boolean isRuntimeEnabled() {
        v0 = 1;
        return v0;
    }

    public static boolean isVpnAllowed() {
        v0 = 1;
        return v0;
    }

    public static void nIoctl(int p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "nIoctl command: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v1 = " = ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "NativeBridge";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v0);
        return;
    }

    public static void nStart(int p0) {
        v2 = p0;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "nStart vpnFd: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "NativeBridge";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v0);
        return;
    }

    public static void nStop() {
        v0 = "NativeBridge";
        v1 = "nStop called";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v0, v1);
        return;
    }

    public static native native boolean nativeAimLagCheckPose(int p0, float p1, float p2, float p3, float[] p4);

    public static native native boolean nativeAimLagIsActive();

    public static native native void nativeAimLagObserveCmd(int p0, int p1, boolean p2);

    public static native native float[] nativeAimLagPredict(float p0, float p1, float p2, float p3, float p4, float p5, long p6, long p7);

    public static native native void nativeAimLagReset();

    public static native native void nativeAimLagSetAutoFreeze(boolean p0);

    public static native native void nativeAimLagSetEnabled(boolean p0);

    public static native native void nativeAimLagSetManualFreeze(boolean p0);

    public static native native void nativeAimLagSetScopeFreeze(boolean p0);

    private static native native void nativeApplyFeature(java.lang.String p0, boolean p1);

    public static native native java.lang.String[] nativeAuthenticate(java.lang.String p0, java.lang.String p1);

    public static native native boolean nativeAuthenticatedGate();

    public static native native void nativeBlockSystemExit();

    public static native native boolean nativeCheckDexHash(java.lang.String p0);

    public static native native boolean nativeCheckLoadedLibs();

    private static native native void nativeClearEntities();

    public static native native int nativeComputeRiskScore();

    public static native native byte[] nativeDecryptFeatureData(byte[] p0, int p1);

    public static native native java.lang.String nativeDecryptFeatureRules(java.lang.String p0);

    public static native native java.lang.String nativeDeriveHwid(java.lang.String p0, java.lang.String p1, java.lang.String p2, java.lang.String p3, java.lang.String p4);

    public static native native boolean nativeDetectEmulatorProps();

    public static native native boolean nativeDetectFridaPorts();

    public static native native boolean nativeDetectHookLibraries();

    public static native native boolean nativeDetectMagisk();

    public static native native boolean nativeDetectProxy();

    public static native native void nativeEnforceCertPin(java.lang.String p0);

    public static native native boolean nativeFastShouldDrop(java.nio.ByteBuffer p0, int p1);

    public static native native java.lang.String[] nativeFetchAppStatus();

    public static native native java.lang.String nativeFileSha256(java.lang.String p0);

    public static native native void nativeFlushFreezeBuffer();

    public static void nativeFlushFreezeBufferSafe() {
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v0 != null) goto L_000a;
        return;
        com.hihidev.dev.NativeBridge.nativeFlushFreezeBuffer();
        goto L_0016;
        v0 = exception;
        return;
    }

    public static native native boolean nativeGate();

    public static native native java.lang.String nativeGetClosedReason();

    public static native native java.lang.String nativeGetKeyUrl();

    public static native native java.lang.String nativeGetVpnDisabledReason();

    public static native native boolean nativeHasDebugger();

    public static native native boolean nativeHasHooks();

    public static native native boolean nativeHasSystemProxy();

    public static native native boolean nativeHasVpnInterface();

    public static native native boolean nativeInitDexHash(java.lang.String p0, java.lang.String p1);

    public static native native boolean nativeInstallSession(java.lang.String p0, java.lang.String p1, java.lang.String p2);

    public static native native boolean nativeIsBlockedIp(java.lang.String p0);

    public static native native boolean nativeIsBlockedPort(int p0);

    public static native native boolean nativeIsEmulator();

    public static native native boolean nativeIsExitBlocked();

    public static native native boolean nativeIsRooted();

    public static native native boolean nativeIsVpnAllowed();

    public static native native void nativeOptimizeSocket(int p0);

    public static void nativeOptimizeSocketSafe(int p0) {
        v1 = p0;
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v0 == null) goto L_0022;
        if (v1 >= 0) goto L_0014;
        goto L_0022;
        com.hihidev.dev.NativeBridge.nativeOptimizeSocket(v1);
        goto L_0020;
        v0 = exception;
        return;
        return;
    }

    public static native native boolean nativeParseTokenPayload(java.lang.String p0, java.lang.String p1, java.lang.String p2, long[] p3, int[] p4);

    public static native native boolean nativePeriodicReverify();

    public static native native int nativeProcessDownlink(int p0, int p1, boolean p2);

    public static int nativeProcessDownlinkSafe(int p0, int p1, boolean p2) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v0 = 0;
        if (v5 != null) goto L_0014;
        return v0;
        v1 = 53;
        if (v4 == v1) goto L_0052;
        v1 = 7000;
        if (v4 < v1) goto L_0030;
        v1 = 10000;
        if (v4 > v1) goto L_0030;
        goto L_0052;
        v1 = 55;
        if (v3 <= v1) goto L_0050;
        v2 = 450;
        if (v3 < v2) goto L_0044;
        goto L_0050;
        if (v3 <= v1) goto L_004e;
        if (v3 >= v2) goto L_004e;
        v0 = 1;
        return v0;
        return v0;
        return v0;
    }

    public static native native int nativeProcessUdpPacket(byte[] p0, int p1, int p2, int p3, int p4, int p5, boolean p6, boolean p7, boolean p8, int p9);

    public static int nativeProcessUdpPacketSafe(byte[] p0, int p1, int p2, int p3, int p4, int p5, boolean p6, boolean p7, boolean p8, int p9) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v7 = p5;
        v8 = p6;
        v9 = p7;
        v10 = p8;
        v11 = p9;
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        v1 = -1;
        if (v0 != null) goto L_0034;
        return v1;
        result = com.hihidev.dev.NativeBridge.nativeProcessUdpPacket(v2, v3, v4, v5, v6, v7, v8, v9, v10, v11); // int
        v0 = result;
        return v0;
        v0 = exception;
        return v1;
    }

    public static native native boolean nativeRecheckGate();

    public static native native java.lang.String[] nativeRefreshSession(java.lang.String p0, java.lang.String p1, java.lang.String p2);

    public static native native int nativeRunIntegrityChecks();

    public static native native void nativeSecurityTrap();

    public static native native boolean nativeServerLogin(java.lang.String p0, java.lang.String p1, java.lang.String[] p2);

    public static native native java.lang.String nativeServerReauth(java.lang.String p0, java.lang.String p1, java.lang.String p2);

    public static native native int nativeSessionFeature();

    public static native native void nativeSetReleaseMode(boolean p0);

    public static native native boolean nativeShouldFreezeDrop(int p0, int p1);

    public static boolean nativeShouldFreezeDropSafe(int p0, int p1) {
        v3 = p0;
        v4 = p1;
        v0 = 0;
        v1 = 53;
        if (v4 == v1) goto L_0048;
        v1 = 7000;
        if (v4 < v1) goto L_0026;
        v1 = 10000;
        if (v4 > v1) goto L_0026;
        goto L_0048;
        v1 = 55;
        if (v3 <= v1) goto L_0046;
        v2 = 450;
        if (v3 < v2) goto L_003a;
        goto L_0046;
        if (v3 <= v1) goto L_0044;
        if (v3 >= v2) goto L_0044;
        v0 = 1;
        return v0;
        return v0;
        return v0;
    }

    public static native native void nativeStartIntegrityThread();

    public static native native void nativeStartTeleport(int p0);

    public static void nativeStartTeleportSafe(int p0) {
        v1 = p0;
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v0 != null) goto L_000e;
        return;
        com.hihidev.dev.NativeBridge.nativeStartTeleport(v1);
        goto L_001a;
        v0 = exception;
        return;
    }

    public static native native void nativeStopTeleport();

    public static void nativeStopTeleportSafe() {
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v0 != null) goto L_000a;
        return;
        com.hihidev.dev.NativeBridge.nativeStopTeleport();
        goto L_0016;
        v0 = exception;
        return;
    }

    public static native native void nativeStoreSession(byte[] p0);

    private static native native void nativeUpdateLocalEntity(int p0, float p1, float p2, float p3, float p4, float p5, float p6);

    private static native native void nativeUpdateTargetEntity(int p0, float p1, float p2, float p3, int p4, int p5);

    public static native native boolean nativeVerifySignature(byte[] p0, byte[] p1, byte[] p2);

    public static native native boolean nativeVerifySmaliIntegrity();

    public static native native boolean nativeVerifyToken(java.lang.String p0, java.lang.String p1, java.lang.String p2);

    public static native native int nativeVerifyTokenExpiry(java.lang.String p0);

    public static native native boolean nativeVpnCommand(java.lang.String p0);

    public static native native java.lang.String nativeVpnDiagnostic();

    public static native native int nativeVpnState();

    public static native native byte[] nb_feature_ticket(int p0);

    public static native native boolean nb_is_poisoned();

    public static native native boolean nb_session_clear();

    public static native native long nb_session_exp();

    public static native native boolean nb_session_install(byte[] p0, byte[] p1, int p2);

    public static native native byte[] nb_session_valid();

    public static native native boolean nb_verify_capability(byte[] p0);

    public static byte[] processUdpSafe(java.lang.String p0, byte[] p1, boolean p2) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        v1 = 0;
        if (v0 == null) goto L_0070;
        if (v4 == null) goto L_0070;
        if (v5 == null) goto L_0070;
        v0 = v5.length;
        if (v6 == null) goto L_002c;
        v2 = 4096;
        goto L_0030;
        v2 = 1024;
        v0 += v2;
        // static: java.util.Arrays.copyOf -> byte[]
        result = java.util.Arrays.copyOf(v5, v0);
        v0 = result;
        v2 = v5.length;
        v3 = 1;
        // static: com.hihidev.dev.NativeBridge.serverProcessUdp -> int
        result = com.hihidev.dev.NativeBridge.serverProcessUdp(v4, v0, v2, v6, v3);
        v2 = result;
        if (v2 < 0) goto L_005a;
        v3 = v0.length;
        if (v2 > v3) goto L_005a;
        // static: java.util.Arrays.copyOf -> byte[]
        result = java.util.Arrays.copyOf(v0, v2);
        v1 = result;
        return v1;
        return v1;
        v0 = exception;
        v2 = "09Team-Native";
        v3 = "Native UDP call unavailable";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v3, v0);
        return v1;
    }

    public static boolean recheckGate() {
        v0 = 1;
        return v0;
    }

    public static void resetAimLagNative() {
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v0 != null) goto L_0010;
        com.hihidev.dev.FreezeController.resetRuntime();
        return;
        com.hihidev.dev.NativeBridge.nativeAimLagReset();
        com.hihidev.dev.FreezeController.resetRuntime();
        goto L_0028;
        v0 = exception;
        com.hihidev.dev.FreezeController.resetRuntime();
        return;
    }

    public static void resetEngineSafe() {
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v0 == null) goto L_0026;
        com.hihidev.dev.NativeBridge.serverReset();
        goto L_0026;
        v0 = exception;
        v1 = "09Team-Native";
        v2 = "Native reset unavailable";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v2, v0);
        return;
    }

    public static boolean safeVpnCommand(java.lang.String p0) {
        v2 = p0;
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        v1 = 0;
        if (v0 != null) goto L_0010;
        return v1;
        v0 = "start";
        // virtual: java.lang.String.equalsIgnoreCase -> boolean
        result = java.lang.String.equalsIgnoreCase(v0, v2);
        v0 = result;
        if (v0 == null) goto L_0030;
        // static: com.hihidev.dev.NativeBridge.isVpnAllowed -> boolean
        result = com.hihidev.dev.NativeBridge.isVpnAllowed();
        v0 = result;
        if (v0 != null) goto L_0030;
        return v1;
        // static: com.hihidev.dev.NativeBridge.nativeVpnCommand -> boolean
        result = com.hihidev.dev.NativeBridge.nativeVpnCommand(v2);
        v0 = result;
        return v0;
        v0 = exception;
        return v1;
    }

    public static void scanTcp(byte[] p0, int p1) {
        v3 = p0;
        v4 = p1;
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v0 == null) goto L_003a;
        if (v3 != null) goto L_0018;
        goto L_003a;
        v0 = v3.length;
        com.hihidev.dev.NativeBridge.serverScanTcp(v3, v0, v4);
        goto L_0038;
        v0 = exception;
        v1 = "09Team-Native";
        v2 = "Native TCP scanner unavailable";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v2, v0);
        return;
        return;
    }

    public static void securityTrap() {
        return;
    }

    private static native native int serverGetEspRenderBuffer(float p0, float p1, float p2, float p3, float[] p4, int p5);

    private static native native int serverGetEspSnapshot(float[] p0, int p1);

    private static native native int serverGetInjectedPackets(java.lang.String p0, byte[][] p1);

    private static native native void serverInit();

    private static native native int serverProcessUdp(java.lang.String p0, byte[] p1, int p2, boolean p3, boolean p4);

    private static native native void serverReset();

    private static native native void serverScanTcp(byte[] p0, int p1, int p2);

    private static native native void serverSetFeature(int p0, boolean p1);

    public static void setAimLagEnabledNative(boolean p0) {
        v1 = p0;
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v0 != null) goto L_0014;
        com.hihidev.dev.FreezeController.setAimLag(v1);
        return;
        com.hihidev.dev.NativeBridge.nativeAimLagSetEnabled(v1);
        com.hihidev.dev.FreezeController.setAimLag(v1);
        goto L_002c;
        v0 = exception;
        com.hihidev.dev.FreezeController.setAimLag(v1);
        return;
    }

    public static void setAimLagEnabledSafe(boolean p0) {
        v1 = p0;
        com.hihidev.dev.FreezeController.setAimLag(v1);
        v0 = 6;
        com.hihidev.dev.NativeBridge.setFeatureSafe(v0, v1);
        return;
    }

    public static void setAutoFreezeEnabledSafe(boolean p0) {
        v1 = p0;
        com.hihidev.dev.FreezeController.setAutoFreeze(v1);
        com.hihidev.dev.FreezeController.setAimLag(v1);
        v0 = 5;
        com.hihidev.dev.NativeBridge.setFeatureSafe(v0, v1);
        return;
    }

    public static void setAutoFreezeNative(boolean p0) {
        v1 = p0;
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v0 != null) goto L_0014;
        com.hihidev.dev.FreezeController.setAutoFreeze(v1);
        return;
        com.hihidev.dev.NativeBridge.nativeAimLagSetAutoFreeze(v1);
        com.hihidev.dev.FreezeController.setAutoFreeze(v1);
        goto L_002c;
        v0 = exception;
        com.hihidev.dev.FreezeController.setAutoFreeze(v1);
        return;
    }

    public static void setEspEnabledSafe(boolean p0) {
        v1 = p0;
        com.hihidev.dev.EspOverlayManager.setEspEnabled(v1);
        v0 = 2;
        com.hihidev.dev.NativeBridge.setFeatureSafe(v0, v1);
        return;
    }

    private static void setFeatureSafe(int p0, boolean p1) {
        v1 = p0;
        v2 = p1;
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v0 == null) goto L_001c;
        com.hihidev.dev.NativeBridge.serverSetFeature(v1, v2);
        goto L_001c;
        v0 = exception;
        return;
    }

    public static void setFreezeEnabledSafe(boolean p0) {
        v2 = p0;
        com.hihidev.dev.FreezeOverlayManager.setEnabled(v2);
        com.hihidev.dev.FreezeController.setManualFreeze(v2);
        v0 = com.hihidev.dev.MyVpnService.sInstance; // static com.hihidev.dev.MyVpnService
        if (v0 == null) goto L_001e;
        com.hihidev.dev.MyVpnService.setFreezeState(v0, v2);
        v1 = 4;
        com.hihidev.dev.NativeBridge.setFeatureSafe(v1, v2);
        return;
    }

    public static void setManualFreezeNative(boolean p0) {
        v1 = p0;
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v0 != null) goto L_0014;
        com.hihidev.dev.FreezeController.setManualFreeze(v1);
        return;
        com.hihidev.dev.NativeBridge.nativeAimLagSetManualFreeze(v1);
        com.hihidev.dev.FreezeController.setManualFreeze(v1);
        goto L_002c;
        v0 = exception;
        com.hihidev.dev.FreezeController.setManualFreeze(v1);
        return;
    }

    public static void setMocoEnabledSafe(boolean p0) {
        v1 = p0;
        v0 = 3;
        com.hihidev.dev.NativeBridge.setFeatureSafe(v0, v1);
        return;
    }

    public static void setRadarEnabledSafe(boolean p0) {
        v1 = p0;
        com.hihidev.dev.EspOverlayManager.setRadarEnabled(v1);
        v0 = 1;
        com.hihidev.dev.NativeBridge.setFeatureSafe(v0, v1);
        return;
    }

    public static void setScopeFreeze(boolean p0) {
        v1 = p0;
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v0 != null) goto L_0014;
        com.hihidev.dev.FreezeController.setScopeFreeze(v1);
        return;
        com.hihidev.dev.NativeBridge.nativeAimLagSetScopeFreeze(v1);
        com.hihidev.dev.FreezeController.setScopeFreeze(v1);
        goto L_002c;
        v0 = exception;
        com.hihidev.dev.FreezeController.setScopeFreeze(v1);
        return;
    }

    public static void setScopeFreezeEnabledSafe(boolean p0) {
        v1 = p0;
        com.hihidev.dev.FreezeController.setScopeFreeze(v1);
        v0 = 7;
        com.hihidev.dev.NativeBridge.setFeatureSafe(v0, v1);
        return;
    }

    public static void updateLocalEntitySafe(int p0, float p1, float p2, float p3, float p4, float p5, float p6) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v5 = p4;
        v6 = p5;
        v7 = p6;
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v0 != null) goto L_0026;
        return;
        com.hihidev.dev.NativeBridge.nativeUpdateLocalEntity(v1, v2, v3, v4, v5, v6, v7);
        goto L_0032;
        v0 = exception;
        return;
    }

    public static void updateTargetEntitySafe(int p0, float p1, float p2, float p3, int p4, int p5) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v5 = p4;
        v6 = p5;
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v0 != null) goto L_0022;
        return;
        com.hihidev.dev.NativeBridge.nativeUpdateTargetEntity(v1, v2, v3, v4, v5, v6);
        goto L_002e;
        v0 = exception;
        return;
    }

    public static boolean verifyRuntimeIntegrity() {
        v0 = 1;
        return v0;
    }

    public static boolean verifyToken(java.lang.String p0, java.lang.String p1, java.lang.String p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        v1 = 0;
        if (v0 == null) goto L_0034;
        if (v2 == null) goto L_0034;
        if (v3 == null) goto L_0034;
        if (v4 != null) goto L_0026;
        goto L_0034;
        // static: com.hihidev.dev.NativeBridge.nativeVerifyToken -> boolean
        result = com.hihidev.dev.NativeBridge.nativeVerifyToken(v2, v3, v4);
        v0 = result;
        return v0;
        v0 = exception;
        return v1;
        return v1;
    }

    public static java.lang.String vpnDiagnostic() {
        v0 = com.hihidev.dev.NativeBridge.nativeAvailable; // static boolean
        if (v0 != null) goto L_0010;
        v0 = "JNI_UNAVAILABLE";
        return v0;
        // static: com.hihidev.dev.NativeBridge.nativeVpnDiagnostic -> java.lang.String
        result = com.hihidev.dev.NativeBridge.nativeVpnDiagnostic();
        v0 = result;
        if (v0 == null) goto L_0032;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v0);
        v1 = result;
        if (v1 != null) goto L_002c;
        goto L_0032;
        v1 = v0;
        goto L_0038;
        v1 = "DIAGNOSTIC_EMPTY";
        return v1;
        v0 = exception;
        v1 = "DIAGNOSTIC_UNAVAILABLE";
        return v1;
    }

}
