package com.hihidev.dev.security;

// Decompiled from: Lcom/hihidev/dev/security/SessionManager;
public final class SessionManager {

    // --- Static Fields ---
    public static final int FEATURE_ALL;
    public static final int FEATURE_FREEZE;
    public static final int FEATURE_GHOST;
    public static final int FEATURE_JITTER;
    public static final int FEATURE_TELE;
    private static final long HEARTBEAT_MS;
    private static final int MAX_HEARTBEAT_FAILS;
    private static final int MAX_REVERIFY_FAILS;
    private static final long REVERIFY_INTERVAL_MS;
    private static volatile com.hihidev.dev.security.SessionManager instance;

    // --- Instance Fields ---
    private volatile java.lang.String accessToken;
    private android.content.Context appCtx;
    private volatile byte[] capabilityTicket;
    private java.lang.String encryptedRulesB64;
    private volatile long expAtMs;
    private volatile int featureMask;
    private int heartbeatFailCount;
    private android.os.Handler heartbeatHandler;
    private java.lang.Runnable heartbeatRunnable;
    private android.os.HandlerThread heartbeatThread;
    private java.lang.String hwid;
    private volatile long installedAtMs;
    private volatile java.lang.String lastJti;
    private int reverifyFailCount;
    private android.os.Handler reverifyHandler;
    private java.lang.Runnable reverifyRunnable;
    private android.os.HandlerThread reverifyThread;
    private volatile int serverFeatureMask;
    private volatile long tokenHash;
    private java.lang.String userKey;

    private void SessionManager() {
        v4 = this;
        v4 = /* new java.lang.Object(); */ java.lang.Object.<init>(v4);
        v0 = 0;
        v4.accessToken = v0; // java.lang.String
        v1 = 0L;
        v4.expAtMs = v1; // long
        v3 = 0;
        v4.featureMask = v3; // int
        v4.installedAtMs = v1; // long
        v4.tokenHash = v1; // long
        v4.capabilityTicket = v0; // byte[]
        v4.lastJti = v0; // java.lang.String
        v4.serverFeatureMask = v3; // int
        v0 = "";
        v4.encryptedRulesB64 = v0; // java.lang.String
        v4.heartbeatFailCount = v3; // int
        v4.reverifyFailCount = v3; // int
        return;
    }

    static void access$000(com.hihidev.dev.security.SessionManager p0) {
        v0 = p0;
        com.hihidev.dev.security.SessionManager.doHeartbeat(v0);
        return;
    }

    static android.os.Handler access$100(com.hihidev.dev.security.SessionManager p0) {
        v1 = p0;
        v0 = v1.heartbeatHandler; // android.os.Handler
        return v0;
    }

    static boolean access$200(com.hihidev.dev.security.SessionManager p0) {
        v1 = p0;
        // direct: com.hihidev.dev.security.SessionManager.isSessionInstalled -> boolean
        result = com.hihidev.dev.security.SessionManager.isSessionInstalled(v1);
        v0 = result;
        return v0;
    }

    static int access$300(com.hihidev.dev.security.SessionManager p0) {
        v1 = p0;
        v0 = v1.reverifyFailCount; // int
        return v0;
    }

    static int access$302(com.hihidev.dev.security.SessionManager p0, int p1) {
        v0 = p0;
        v1 = p1;
        v0.reverifyFailCount = v1; // int
        return v1;
    }

    static int access$308(com.hihidev.dev.security.SessionManager p0) {
        v2 = p0;
        v0 = v2.reverifyFailCount; // int
        v1 = v0 + 1;
        v2.reverifyFailCount = v1; // int
        return v0;
    }

    static void access$400(com.hihidev.dev.security.SessionManager p0) {
        v0 = p0;
        com.hihidev.dev.security.SessionManager.clearInternal(v0);
        return;
    }

    static android.os.Handler access$500(com.hihidev.dev.security.SessionManager p0) {
        v1 = p0;
        v0 = v1.reverifyHandler; // android.os.Handler
        return v0;
    }

    static java.lang.Runnable access$600(com.hihidev.dev.security.SessionManager p0) {
        v1 = p0;
        v0 = v1.reverifyRunnable; // java.lang.Runnable
        return v0;
    }

    private void checkHeartbeatFails() {
        v2 = this;
        v0 = v2.heartbeatFailCount; // int
        v1 = 5;
        if (v0 < v1) goto L_0018;
        v0 = v2.appCtx; // android.content.Context
        com.hihidev.dev.security.SessionManager.clear(v2, v0);
        return;
    }

    private void clearInternal() {
        v4 = this;
        synchronized (v4) {
        v0 = 0;
        v4.accessToken = v0; // java.lang.String
        v1 = 0L;
        v4.expAtMs = v1; // long
        v3 = 0;
        v4.featureMask = v3; // int
        v4.serverFeatureMask = v3; // int
        v4.installedAtMs = v1; // long
        v4.tokenHash = v1; // long
        v4.capabilityTicket = v0; // byte[]
        v4.lastJti = v0; // java.lang.String
        } // end synchronized v4
        // static: com.hihidev.dev.NativeBridge.isNativeAvailable -> boolean
        result = com.hihidev.dev.NativeBridge.isNativeAvailable();
        v0 = result;
        if (v0 == null) goto L_0048;
        // static: com.hihidev.dev.NativeBridge.nb_session_clear -> boolean
        result = com.hihidev.dev.NativeBridge.nb_session_clear();
        goto L_0048;
        v0 = exception;
        return;
        v0 = exception;
        } // end synchronized v4
        throw v0;
    }

    public static byte[] decryptFeatureData(byte[] p0, int p1) {
        v2 = p0;
        v3 = p1;
        // static: com.hihidev.dev.NativeBridge.isNativeAvailable -> boolean
        result = com.hihidev.dev.NativeBridge.isNativeAvailable();
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0018;
        return v1;
        // static: com.hihidev.dev.NativeBridge.nativeDecryptFeatureData -> byte[]
        result = com.hihidev.dev.NativeBridge.nativeDecryptFeatureData(v2, v3);
        v0 = result;
        return v0;
        v0 = exception;
        return v1;
    }

    private void doHeartbeat() {
        v0 = 1173;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    private java.lang.String extractJti(java.lang.String p0) {
        v13 = this;
        v14 = p0;
        v0 = 0;
        if (v14 != null) goto L_0010;
        return v0;
        v1 = "\\.";
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v14, v1);
        v1 = result;
        v2 = v1.length;
        v3 = 2;
        if (v2 >= v3) goto L_0028;
        return v0;
        v2 = 0;
        v4 = v0[v1];
        v5 = 11;
        // static: android.util.Base64.decode -> byte[]
        result = android.util.Base64.decode(v4, v5);
        v4 = result;
        v5 = new java.lang.String();
        v6 = java.nio.charset.StandardCharsets.UTF_8; // static java.nio.charset.Charset
        v5 = /* new java.lang.String(v4, v6); */ java.lang.String.<init>(v5, v4, v6);
        v6 = "&";
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v5, v6);
        v6 = result;
        v7 = v6.length;
        v8 = 0;
        if (v8 >= v7) goto L_009c;
        v9 = v0[v6];
        v10 = "=";
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v9, v10, v3);
        v10 = result;
        v11 = v10.length;
        if (v11 != v3) goto L_0094;
        v11 = v0[v10];
        v12 = "jti";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v11, v12);
        v11 = result;
        if (v11 == null) goto L_0094;
        v2 = 1;
        v0 = v0[v10];
        return v0;
        v8 = v8 + 1;
        goto L_005a;
        goto L_00a2;
        v1 = exception;
        return v0;
    }

    private static long fnv64(java.lang.String p0) {
        v5 = p0;
        v0 = -3750763034362895579L;
        v2 = 0;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v5);
        v3 = result;
        if (v2 >= v3) goto L_003e;
        // virtual: java.lang.String.charAt -> char
        result = java.lang.String.charAt(v5, v2);
        v3 = result;
        v3 = (long) v3;
        v0 ^= v3;
        v3 = 1099511628211L;
        v0 = v0 * v3;
        v2 = v2 + 1;
        goto L_0010;
        return v0;
    }

    public static com.hihidev.dev.security.SessionManager get() {
        v0 = com.hihidev.dev.security.SessionManager.instance; // static com.hihidev.dev.security.SessionManager
        if (v0 != null) goto L_0030;
        v0 = com.hihidev.dev.security.SessionManager.class;
        synchronized (v0) {
        v1 = com.hihidev.dev.security.SessionManager.instance; // static com.hihidev.dev.security.SessionManager
        if (v1 != null) goto L_0024;
        v1 = new com.hihidev.dev.security.SessionManager();
        v1 = /* new com.hihidev.dev.security.SessionManager(); */ com.hihidev.dev.security.SessionManager.<init>(v1);
        com.hihidev.dev.security.SessionManager.instance = v1; // static com.hihidev.dev.security.SessionManager
        } // end synchronized v0
        goto L_0030;
        v1 = exception;
        } // end synchronized v0
        throw v1;
        v0 = com.hihidev.dev.security.SessionManager.instance; // static com.hihidev.dev.security.SessionManager
        return v0;
    }

    private boolean install(java.lang.String p0, java.lang.String p1, java.lang.String p2, long p3, int p4) {
        v0 = 1179;
        result = noxid.fox.sckit.VMPPBridge.i_LLLJI_Z(v0, this, p0, p1, p2, p3, v6, p4); // boolean
        v0 = result;
        return v0;
    }

    private boolean isSessionInstalled() {
        v0 = 1;
        return v0;
    }

    public static boolean nativeFeatureAllowed(int p0) {
        v0 = 1;
        return v0;
    }

    private void startHeartbeat() {
        return;
    }

    private void startReverify() {
        return;
    }

    private void stopHeartbeat() {
        v2 = this;
        v0 = v2.heartbeatHandler; // android.os.Handler
        if (v0 == null) goto L_001a;
        v1 = v2.heartbeatRunnable; // java.lang.Runnable
        if (v1 == null) goto L_001a;
        android.os.Handler.removeCallbacks(v0, v1);
        v0 = 0;
        v2.heartbeatRunnable = v0; // java.lang.Runnable
        v1 = v2.heartbeatThread; // android.os.HandlerThread
        if (v1 == null) goto L_0032;
        // virtual: android.os.HandlerThread.quitSafely -> boolean
        result = android.os.HandlerThread.quitSafely(v1);
        v2.heartbeatThread = v0; // android.os.HandlerThread
        v2.heartbeatHandler = v0; // android.os.Handler
        return;
    }

    private void stopReverify() {
        v2 = this;
        v0 = v2.reverifyHandler; // android.os.Handler
        if (v0 == null) goto L_001a;
        v1 = v2.reverifyRunnable; // java.lang.Runnable
        if (v1 == null) goto L_001a;
        android.os.Handler.removeCallbacks(v0, v1);
        v0 = 0;
        v2.reverifyRunnable = v0; // java.lang.Runnable
        v1 = v2.reverifyThread; // android.os.HandlerThread
        if (v1 == null) goto L_0032;
        // virtual: android.os.HandlerThread.quitSafely -> boolean
        result = android.os.HandlerThread.quitSafely(v1);
        v2.reverifyThread = v0; // android.os.HandlerThread
        v2.reverifyHandler = v0; // android.os.Handler
        return;
    }

    public void method_46625() {
        v1 = this;
        v2 = v7;
        com.hihidev.dev.security.SessionManager.stopHeartbeat(v1);
        com.hihidev.dev.security.SessionManager.stopReverify(v1);
        com.hihidev.dev.security.SessionManager.clearInternal(v1);
        if (v2 == null) goto L_0034;
        v0 = new com.hihidev.dev.security.SecurePreferences();
        v0 = /* new com.hihidev.dev.security.SecurePreferences(v2); */ com.hihidev.dev.security.SecurePreferences.<init>(v0, v2);
        com.hihidev.dev.security.SecurePreferences.clear(v0);
        goto L_0034;
        v0 = exception;
        return;
    }

    public void method_46629() {
        v0 = 9223372036854775807L;
        return v0;
    }

    public void method_46633() {
        v0 = "";
        return v0;
    }

    public void method_46634() {
        v1 = this;
        synchronized (v1) {
        v0 = v1.encryptedRulesB64; // java.lang.String
        } // end synchronized v1
        return v0;
        v0 = exception;
        } // end synchronized v1
        throw v0;
    }

    public void method_46635() {
        v3 = this;
        v4 = v9;
        // static: com.hihidev.dev.NativeBridge.isNativeAvailable -> boolean
        result = com.hihidev.dev.NativeBridge.isNativeAvailable();
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0018;
        return v1;
        // static: com.hihidev.dev.NativeBridge.nb_feature_ticket -> byte[]
        result = com.hihidev.dev.NativeBridge.nb_feature_ticket(v4);
        v0 = result;
        if (v0 == null) goto L_0032;
        v2 = v0.length;
        if (v2 <= 0) goto L_0032;
        v1 = v0[v0];
        return v1;
        v0 = exception;
        return v1;
    }

    public void method_46636() {
        v1 = this;
        synchronized (v1) {
        v0 = v1.hwid; // java.lang.String
        } // end synchronized v1
        return v0;
        v0 = exception;
        } // end synchronized v1
        throw v0;
    }

    public void method_46637() {
        v0 = "NO KEY";
        return v0;
    }

    public void method_46638() {
        v8 = this;
        v9 = v20;
        v10 = v21;
        v11 = v0;
        v13 = v24;
        v14 = v25;
        v15 = v26;
        v0 = v8;
        v1 = v10;
        v2 = v14;
        v3 = v15;
        v4 = v11;
        v6 = v13;
        result = com.hihidev.dev.security.SessionManager.install(v0, v1, v2, v3, v4, v5, v6); // boolean
        v0 = result;
        if (v0 == null) goto L_00e8;
        if (v9 == null) goto L_00e8;
        // virtual: android.content.Context.getApplicationContext -> android.content.Context
        result = android.content.Context.getApplicationContext(v9);
        v1 = result;
        v8.appCtx = v1; // android.content.Context
        v8.userKey = v14; // java.lang.String
        v8.hwid = v15; // java.lang.String
        v1 = new com.hihidev.dev.security.SecurePreferences();
        v1 = /* new com.hihidev.dev.security.SecurePreferences(v9); */ com.hihidev.dev.security.SecurePreferences.<init>(v1, v9);
        synchronized (v8) {
        v2 = v8.expAtMs; // long
        v4 = v8.featureMask; // int
        } // end synchronized v8
        v5 = "access_token";
        com.hihidev.dev.security.SecurePreferences.putString(v1, v5, v10);
        v5 = "token_exp";
        com.hihidev.dev.security.SecurePreferences.putLong(v1, v5, v2, v3);
        v5 = "login_time";
        // static: java.lang.System.currentTimeMillis -> long
        result = java.lang.System.currentTimeMillis();
        v6 = result;
        com.hihidev.dev.security.SecurePreferences.putLong(v1, v5, v6, v7);
        v5 = "feature_mask";
        v6 = (long) v4;
        com.hihidev.dev.security.SecurePreferences.putLong(v1, v5, v6, v7);
        v5 = "user_key";
        com.hihidev.dev.security.SecurePreferences.putString(v1, v5, v14);
        v5 = "hwid";
        com.hihidev.dev.security.SecurePreferences.putString(v1, v5, v15);
        synchronized (v8) {
        v5 = v8.encryptedRulesB64; // java.lang.String
        } // end synchronized v8
        v6 = "encrypted_rules";
        com.hihidev.dev.security.SecurePreferences.putString(v1, v6, v5);
        goto L_00da;
        v5 = exception;
        } // end synchronized v8
        throw v5;
        v2 = exception;
        } // end synchronized v8
        throw v2;
        v1 = exception;
        com.hihidev.dev.security.SessionManager.startHeartbeat(v8);
        com.hihidev.dev.security.SessionManager.startReverify(v8);
        return v0;
    }

    public void method_46640() {
        v0 = 1;
        return v0;
    }

    public void method_46642() {
        v0 = 1;
        return v0;
    }

    public void method_46644() {
        v0 = 0;
        return v0;
    }

    public void method_46645() {
        v0 = 1;
        return v0;
    }

    public void method_46646() {
        v2 = this;
        v3 = v8;
        if (v3 != null) goto L_0010;
        v3 = "";
        synchronized (v2) {
        v0 = v2.encryptedRulesB64; // java.lang.String
        v2.encryptedRulesB64 = v3; // java.lang.String
        } // end synchronized v2
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v3, v0);
        v1 = result;
        v1 = v1 ^ 1;
        return v1;
        v0 = exception;
        } // end synchronized v2
        throw v0;
    }

    public void method_46651() {
        v5 = this;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "SessionManager{valid=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: com.hihidev.dev.security.SessionManager.isValid -> boolean
        result = com.hihidev.dev.security.SessionManager.isValid(v5);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ", expIn=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: com.hihidev.dev.security.SessionManager.expiresInMs -> long
        result = com.hihidev.dev.security.SessionManager.expiresInMs(v5);
        v1 = result;
        v3 = 1000L;
        v1 /= v3;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1, v2);
        v1 = "s, features=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v5.featureMask; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = "}";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        return v0;
    }

}
