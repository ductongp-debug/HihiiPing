package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/EspPacketParser;
public final class EspPacketParser {

    // --- Static Fields ---
    private static final java.lang.Object LOCK;
    private static java.lang.String activeFlow;
    private static long lastDownlinkMissLog;
    private static long lastEntityLog;
    private static long lastLocalLog;
    private static long lastPoseCandidateLog;
    private static long lastUplinkMissLog;

    static {
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        com.hihidev.dev.EspPacketParser.LOCK = v0; // static java.lang.Object
        v0 = "";
        com.hihidev.dev.EspPacketParser.activeFlow = v0; // static java.lang.String
        return;
    }

    private void EspPacketParser() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static boolean process(java.lang.String p0, byte[] p1, boolean p2) {
        v10 = p0;
        v11 = p1;
        v12 = p2;
        v0 = 0;
        if (v11 == null) goto L_012c;
        v1 = v11.length;
        v2 = 3;
        if (v1 >= v2) goto L_001e;
        goto L_012c;
        v1 = com.hihidev.dev.EspPacketParser.LOCK; // static java.lang.Object
        synchronized (v1) {
        com.hihidev.dev.EspPacketParser.activeFlow = v10; // static java.lang.String
        if (v12 == null) goto L_0038;
        // static: com.hihidev.dev.VerifiedEspParser.parseDamageFrame -> boolean
        result = com.hihidev.dev.VerifiedEspParser.parseDamageFrame(v11);
        // static: com.hihidev.dev.VerifiedEspParser.parseTeamFrame -> boolean
        result = com.hihidev.dev.VerifiedEspParser.parseTeamFrame(v11);
        if (v12 == null) goto L_0048;
        // static: com.hihidev.dev.VerifiedEspParser.parseEntityFrame -> int
        result = com.hihidev.dev.VerifiedEspParser.parseEntityFrame(v11);
        v2 = result;
        goto L_0050;
        // static: com.hihidev.dev.VerifiedEspParser.parseLocalKeyframe -> boolean
        result = com.hihidev.dev.VerifiedEspParser.parseLocalKeyframe(v11);
        v2 = result;
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v3 = result;
        v5 = 1000L;
        if (v12 == null) goto L_00d8;
        if (v2 <= 0) goto L_00d4;
        v7 = com.hihidev.dev.EspPacketParser.lastEntityLog; // static long
        v7 = v3 - v7;
        v9 = cmp-long(v7, v5);
        if (v9 < 0) goto L_00d4;
        com.hihidev.dev.EspPacketParser.lastEntityLog = v3; // static long
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "ESP targets hit=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v2);
        v6 = " total=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v6 = com.hihidev.dev.EspEntityStore.INSTANCE; // static com.hihidev.dev.EspEntityStore
        // virtual: com.hihidev.dev.EspEntityStore.entityCount -> int
        result = com.hihidev.dev.EspEntityStore.entityCount(v6);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v6 = " body=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v6 = v11.length;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        com.hihidev.dev.NetworkLog.state(v5);
        } // end synchronized v1
        return v0;
        if (v2 <= 0) goto L_00de;
        v0 = 1;
        if (v0 == null) goto L_0122;
        v7 = com.hihidev.dev.EspPacketParser.lastLocalLog; // static long
        v7 = v3 - v7;
        v9 = cmp-long(v7, v5);
        if (v9 < 0) goto L_0122;
        com.hihidev.dev.EspPacketParser.lastLocalLog = v3; // static long
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "ESP local hit body=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v6 = v11.length;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        com.hihidev.dev.NetworkLog.state(v5);
        } // end synchronized v1
        return v0;
        v0 = exception;
        } // end synchronized v1
        throw v0;
        return v0;
    }

    public static void reset() {
        v0 = com.hihidev.dev.EspPacketParser.LOCK; // static java.lang.Object
        synchronized (v0) {
        v1 = "";
        com.hihidev.dev.EspPacketParser.activeFlow = v1; // static java.lang.String
        v1 = 0L;
        com.hihidev.dev.EspPacketParser.lastLocalLog = v1; // static long
        com.hihidev.dev.EspPacketParser.lastEntityLog = v1; // static long
        com.hihidev.dev.EspPacketParser.lastUplinkMissLog = v1; // static long
        com.hihidev.dev.EspPacketParser.lastDownlinkMissLog = v1; // static long
        com.hihidev.dev.EspPacketParser.lastPoseCandidateLog = v1; // static long
        } // end synchronized v0
        v0 = com.hihidev.dev.EspEntityStore.INSTANCE; // static com.hihidev.dev.EspEntityStore
        com.hihidev.dev.EspEntityStore.reset(v0);
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

}
