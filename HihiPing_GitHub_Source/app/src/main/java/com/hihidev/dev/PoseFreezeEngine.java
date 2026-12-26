package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/PoseFreezeEngine;
final class PoseFreezeEngine {

    // --- Static Fields ---
    private static final java.util.concurrent.ConcurrentHashMap FLOWS;
    private static final java.util.concurrent.ConcurrentHashMap HELD_ENEMY_POSES;
    private static volatile boolean freezeWasActive;
    private static volatile long lastMissLog;

    static {
        v0 = new java.util.concurrent.ConcurrentHashMap();
        v0 = /* new java.util.concurrent.ConcurrentHashMap(); */ java.util.concurrent.ConcurrentHashMap.<init>(v0);
        com.hihidev.dev.PoseFreezeEngine.FLOWS = v0; // static java.util.concurrent.ConcurrentHashMap
        v0 = new java.util.concurrent.ConcurrentHashMap();
        v0 = /* new java.util.concurrent.ConcurrentHashMap(); */ java.util.concurrent.ConcurrentHashMap.<init>(v0);
        com.hihidev.dev.PoseFreezeEngine.HELD_ENEMY_POSES = v0; // static java.util.concurrent.ConcurrentHashMap
        v0 = 0;
        com.hihidev.dev.PoseFreezeEngine.freezeWasActive = v0; // static boolean
        return;
    }

    private void PoseFreezeEngine() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void clearHeld() {
        v0 = com.hihidev.dev.PoseFreezeEngine.HELD_ENEMY_POSES; // static java.util.concurrent.ConcurrentHashMap
        java.util.concurrent.ConcurrentHashMap.clear(v0);
        v0 = 0;
        com.hihidev.dev.PoseFreezeEngine.freezeWasActive = v0; // static boolean
        v1 = com.hihidev.dev.PoseFreezeEngine.FLOWS; // static java.util.concurrent.ConcurrentHashMap
        // virtual: java.util.concurrent.ConcurrentHashMap.values -> java.util.Collection
        result = java.util.concurrent.ConcurrentHashMap.values(v1);
        v1 = result;
        // interface: java.util.Collection.iterator -> java.util.Iterator
        result = java.util.Collection.iterator(v1);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_0058;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        v2 = (com.hihidev.dev.PoseFreezeEngine$FlowState) v0;
        synchronized (v2) {
        v3 = v2.held; // java.util.Map
        java.util.Map.clear(v3);
        v2.freezeActive = v0; // boolean
        } // end synchronized v2
        goto L_0024;
        v0 = exception;
        } // end synchronized v2
        throw v0;
        return;
    }

    private static com.hihidev.dev.PoseFreezeEngine$ParsedPacket decodePacket(java.lang.String p0, byte[] p1) {
        v8 = p0;
        v9 = p1;
        v0 = com.hihidev.dev.GameProtocolEngine.INSTANCE; // static com.hihidev.dev.GameProtocolEngine
        // virtual: com.hihidev.dev.GameProtocolEngine.parserForFlow -> com.hihidev.dev.UdpSessionParser
        result = com.hihidev.dev.GameProtocolEngine.parserForFlow(v0, v8);
        v1 = result;
        v2 = 0;
        v3 = 0;
        if (v1 == null) goto L_009c;
        v4 = 0;
        v5 = v9.length;
        // virtual: com.hihidev.dev.UdpSessionParser.parse -> com.hihidev.dev.GameCommandHeader
        result = com.hihidev.dev.UdpSessionParser.parse(v1, v9, v4, v5);
        v4 = result;
        v5 = v4;
        if (v4 == null) goto L_009c;
        v4 = v5.headerLength; // int
        v6 = v5.bodyLength; // int
        v4 += v6;
        v6 = v9.length;
        if (v4 > v6) goto L_009c;
        v4 = v5.headerLength; // int
        v6 = v5.headerLength; // int
        v7 = v5.bodyLength; // int
        v6 += v7;
        // static: java.util.Arrays.copyOfRange -> byte[]
        result = java.util.Arrays.copyOfRange(v9, v4, v6);
        v4 = result;
        v6 = v5.flags; // int
        v6 = v6 & 2;
        if (v6 != null) goto L_009c;
        // static: com.hihidev.dev.PoseFreezeEngine.isGzip -> boolean
        result = com.hihidev.dev.PoseFreezeEngine.isGzip(v4);
        v6 = result;
        if (v6 != null) goto L_009c;
        v6 = v5.flags; // int
        v6 = v6 & 1;
        if (v6 == null) goto L_0090;
        // virtual: com.hihidev.dev.GameProtocolEngine.getSessionKey -> byte[]
        result = com.hihidev.dev.GameProtocolEngine.getSessionKey(v0, v8);
        v6 = result;
        // static: com.hihidev.dev.TeaCipher.decryptCbc -> byte[]
        result = com.hihidev.dev.TeaCipher.decryptCbc(v4, v6);
        v4 = result;
        if (v4 != null) goto L_008e;
        return v3;
        v2 = v6;
        v3 = new com.hihidev.dev.PoseFreezeEngine$ParsedPacket();
        v3 = /* new com.hihidev.dev.PoseFreezeEngine$ParsedPacket(v1, v5, v4, v2); */ com.hihidev.dev.PoseFreezeEngine$ParsedPacket.<init>(v3, v1, v5, v4, v2);
        return v3;
        return v3;
    }

    private static byte[] encodeBody(com.hihidev.dev.PoseFreezeEngine$ParsedPacket p0, byte[] p1) {
        v1 = p0;
        v2 = p1;
        v0 = v1.header; // com.hihidev.dev.GameCommandHeader
        v0 = v0.flags; // int
        v0 = v0 & 1;
        if (v0 != null) goto L_001e;
        v0 = v2;
        goto L_002a;
        v0 = v1.key; // byte[]
        // static: com.hihidev.dev.TeaCipher.encryptCbc -> byte[]
        result = com.hihidev.dev.TeaCipher.encryptCbc(v2, v0);
        v0 = result;
        return v0;
    }

    private static com.hihidev.dev.PoseFreezeEngine$Pose heldPose(com.hihidev.dev.PoseFreezeEngine$FlowState p0, int p1, boolean p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = 0;
        if (v4 == null) goto L_006a;
        v1 = v2.localShortId; // int
        if (v1 <= 0) goto L_006a;
        v1 = v2.localShortId; // int
        if (v3 != v1) goto L_0026;
        goto L_006a;
        v1 = com.hihidev.dev.EspEntityStore.INSTANCE; // static com.hihidev.dev.EspEntityStore
        if (v1 == null) goto L_0050;
        v1 = com.hihidev.dev.EspEntityStore.INSTANCE; // static com.hihidev.dev.EspEntityStore
        // virtual: com.hihidev.dev.EspEntityStore.localEntityId -> int
        result = com.hihidev.dev.EspEntityStore.localEntityId(v1);
        v1 = result;
        if (v1 <= 0) goto L_0050;
        v1 = com.hihidev.dev.EspEntityStore.INSTANCE; // static com.hihidev.dev.EspEntityStore
        // virtual: com.hihidev.dev.EspEntityStore.localEntityId -> int
        result = com.hihidev.dev.EspEntityStore.localEntityId(v1);
        v1 = result;
        if (v3 != v1) goto L_0050;
        return v0;
        v0 = v2.held; // java.util.Map
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v3);
        v1 = result;
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v0, v1);
        v0 = result;
        v0 = (com.hihidev.dev.PoseFreezeEngine$Pose) v0;
        return v0;
        return v0;
    }

    private static java.lang.String hex(byte[] p0, int p1) {
        v5 = p0;
        v6 = p1;
        v0 = v5.length;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v0, v6);
        v0 = result;
        v1 = new java.lang.StringBuilder();
        v2 = v0 * 2;
        v2 = v2 + 3;
        v1 = /* new java.lang.StringBuilder(v2); */ java.lang.StringBuilder.<init>(v1, v2);
        v2 = 0;
        if (v2 >= v0) goto L_005a;
        v3 = v0[v5];
        v3 = v3 & 255;
        v4 = 16;
        if (v3 >= v4) goto L_0044;
        v4 = 48;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v3);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v2 = v2 + 1;
        goto L_0026;
        v2 = v5.length;
        if (v2 <= v0) goto L_006c;
        v2 = "...";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v2 = result;
        return v2;
    }

    private static boolean isGzip(byte[] p0) {
        v4 = p0;
        v0 = 1;
        v1 = 0;
        if (v4 == null) goto L_0038;
        v2 = v4.length;
        v3 = 2;
        if (v2 < v3) goto L_0038;
        v2 = v0[v4];
        v2 = v2 & 255;
        v3 = 31;
        if (v2 != v3) goto L_0038;
        v2 = v0[v4];
        v2 = v2 & 255;
        v3 = 139;
        if (v2 != v3) goto L_0038;
        goto L_003a;
        v0 = 0;
        return v0;
    }

    static com.hihidev.dev.PoseFreezeEngine$FlowState lambda$observeUplink$0(java.lang.String p0) {
        v2 = p0;
        v0 = new com.hihidev.dev.PoseFreezeEngine$FlowState();
        v1 = 0;
        v0 = /* new com.hihidev.dev.PoseFreezeEngine$FlowState(v1); */ com.hihidev.dev.PoseFreezeEngine$FlowState.<init>(v0, v1);
        return v0;
    }

    static com.hihidev.dev.PoseFreezeEngine$FlowState lambda$transformDownlink$1(java.lang.String p0) {
        v2 = p0;
        v0 = new com.hihidev.dev.PoseFreezeEngine$FlowState();
        v1 = 0;
        v0 = /* new com.hihidev.dev.PoseFreezeEngine$FlowState(v1); */ com.hihidev.dev.PoseFreezeEngine$FlowState.<init>(v0, v1);
        return v0;
    }

    private static void learnLocalShortId(com.hihidev.dev.PoseFreezeEngine$FlowState p0, int p1, com.hihidev.dev.PoseFreezeEngine$Pose p2) {
        v21 = p0;
        v22 = p1;
        v23 = p2;
        v0 = v21;
        v1 = v22;
        v2 = v23;
        v3 = v0.localPose; // com.hihidev.dev.PoseFreezeEngine$Pose
        if (v3 == null) goto L_00f6;
        if (v1 == null) goto L_00f6;
        v4 = 129;
        if (v1 < v4) goto L_0030;
        goto L_00f6;
        v4 = v3.x; // long
        // static: com.hihidev.dev.PoseFreezeEngine.zigZagLong -> long
        result = com.hihidev.dev.PoseFreezeEngine.zigZagLong(v4, v5);
        v4 = result;
        v6 = v3.y; // long
        // static: com.hihidev.dev.PoseFreezeEngine.zigZagLong -> long
        result = com.hihidev.dev.PoseFreezeEngine.zigZagLong(v6, v7);
        v6 = result;
        v8 = v3.z; // long
        // static: com.hihidev.dev.PoseFreezeEngine.zigZagLong -> long
        result = com.hihidev.dev.PoseFreezeEngine.zigZagLong(v8, v9);
        v8 = result;
        v10 = v2.x; // long
        // static: com.hihidev.dev.PoseFreezeEngine.zigZagLong -> long
        result = com.hihidev.dev.PoseFreezeEngine.zigZagLong(v10, v11);
        v10 = result;
        v12 = v2.y; // long
        // static: com.hihidev.dev.PoseFreezeEngine.zigZagLong -> long
        result = com.hihidev.dev.PoseFreezeEngine.zigZagLong(v12, v13);
        v12 = result;
        v14 = v2.z; // long
        // static: com.hihidev.dev.PoseFreezeEngine.zigZagLong -> long
        result = com.hihidev.dev.PoseFreezeEngine.zigZagLong(v14, v15);
        v14 = result;
        v16 = v4 - v10;
        result = java.lang.Math.abs(v16, v17); // long
        v16 = result;
        v18 = 999L;
        v20 = cmp-long(v16, v18);
        if (v20 > 0) goto L_00f4;
        v16 = v6 - v12;
        result = java.lang.Math.abs(v16, v17); // long
        v16 = result;
        v20 = cmp-long(v16, v18);
        if (v20 > 0) goto L_00f4;
        v16 = v8 - v14;
        result = java.lang.Math.abs(v16, v17); // long
        v16 = result;
        v20 = cmp-long(v16, v18);
        if (v20 > 0) goto L_00f4;
        v2 = v0.localShortId; // int
        if (v2 != v1) goto L_00c4;
        goto L_00f4;
        v0.localShortId = v1; // int
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v0 = "Freeze local ShortPlayerID=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v0 = result;
        com.hihidev.dev.NetworkLog.state(v0);
        return;
        return;
        return;
    }

    private static void logMiss(java.lang.String p0, int p1, byte[] p2) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v0 = result;
        v2 = com.hihidev.dev.PoseFreezeEngine.lastMissLog; // static long
        v2 = v0 - v2;
        v4 = 1000L;
        v6 = cmp-long(v2, v4);
        if (v6 >= 0) goto L_002a;
        return;
        com.hihidev.dev.PoseFreezeEngine.lastMissLog = v0; // static long
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Freeze S2C parse miss cmd=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v8);
        v3 = " body=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = v9.length;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = " ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v7);
        v3 = " hex=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = 96;
        // static: com.hihidev.dev.PoseFreezeEngine.hex -> java.lang.String
        result = com.hihidev.dev.PoseFreezeEngine.hex(v9, v3);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        com.hihidev.dev.NetworkLog.state(v2);
        return;
    }

    private static long lowerY(com.hihidev.dev.PoseFreezeEngine$FlowState p0, long p1) {
        v4 = p0;
        v5 = v0;
        // static: com.hihidev.dev.NetworkFeatures.underActive -> boolean
        result = com.hihidev.dev.NetworkFeatures.underActive();
        v0 = result;
        if (v0 != null) goto L_001c;
        v0 = 0;
        v4.anchor = v0; // boolean
        return v5;
        // static: com.hihidev.dev.P0.zz -> long
        result = com.hihidev.dev.P0.zz(v5, v6);
        v0 = result;
        // static: com.hihidev.dev.P0.zz -> long
        result = com.hihidev.dev.P0.zz(v0, v1);
        v2 = result;
        v4.lastY = v2; // long
        v2 = 1;
        v4.anchor = v2; // boolean
        return v0;
    }

    private static java.lang.String normalizeFlow(java.lang.String p0) {
        v1 = p0;
        if (v1 != null) goto L_000e;
        v0 = "";
        return v0;
        v0 = "C2S:";
        // virtual: java.lang.String.startsWith -> boolean
        result = java.lang.String.startsWith(v1, v0);
        v0 = result;
        if (v0 != null) goto L_0038;
        v0 = "S2C:";
        // virtual: java.lang.String.startsWith -> boolean
        result = java.lang.String.startsWith(v1, v0);
        v0 = result;
        if (v0 == null) goto L_0036;
        goto L_0038;
        return v1;
        v0 = 4;
        // virtual: java.lang.String.substring -> java.lang.String
        result = java.lang.String.substring(v1, v0);
        v0 = result;
        return v0;
    }

    static byte[] observeUplink(java.lang.String p0, byte[] p1, boolean p2) {
        v17 = p0;
        v18 = p1;
        v19 = p2;
        v1 = v18;
        if (v1 == null) goto L_0186;
        v0 = v1.length;
        v2 = 8;
        if (v0 < v2) goto L_0186;
        result = com.hihidev.dev.PoseFreezeEngine.decodePacket(v17, v18); // com.hihidev.dev.PoseFreezeEngine$ParsedPacket
        v0 = result;
        v2 = v0;
        if (v0 == null) goto L_017e;
        v0 = v2.header; // com.hihidev.dev.GameCommandHeader
        v0 = v0.commandId; // int
        v3 = 2001;
        if (v0 == v3) goto L_0044;
        v9 = v17;
        goto L_018a;
        v0 = v2.body; // byte[]
        v3 = 0;
        // static: com.hihidev.dev.PoseFreezeEngine.readVarint -> com.hihidev.dev.PoseFreezeEngine$Varint
        result = com.hihidev.dev.PoseFreezeEngine.readVarint(v0, v3);
        v3 = result;
        v0 = 0;
        if (v3 != null) goto L_005e;
        v4 = v0;
        goto L_006e;
        v4 = v2.body; // byte[]
        v5 = v3.end; // int
        // static: com.hihidev.dev.PoseFreezeEngine.readVarint -> com.hihidev.dev.PoseFreezeEngine$Varint
        result = com.hihidev.dev.PoseFreezeEngine.readVarint(v4, v5);
        v4 = result;
        if (v4 != null) goto L_0078;
        v5 = v0;
        goto L_0088;
        v5 = v2.body; // byte[]
        v6 = v4.end; // int
        // static: com.hihidev.dev.PoseFreezeEngine.readVarint -> com.hihidev.dev.PoseFreezeEngine$Varint
        result = com.hihidev.dev.PoseFreezeEngine.readVarint(v5, v6);
        v5 = result;
        if (v5 == null) goto L_009c;
        v0 = v2.body; // byte[]
        v6 = v5.end; // int
        // static: com.hihidev.dev.PoseFreezeEngine.readVarint -> com.hihidev.dev.PoseFreezeEngine$Varint
        result = com.hihidev.dev.PoseFreezeEngine.readVarint(v0, v6);
        v0 = result;
        v6 = v0;
        if (v6 != null) goto L_00a4;
        return v1;
        v0 = com.hihidev.dev.PoseFreezeEngine.FLOWS; // static java.util.concurrent.ConcurrentHashMap
        result = com.hihidev.dev.PoseFreezeEngine.normalizeFlow(v17); // java.lang.String
        v7 = result;
        v8 = new com.hihidev.dev.PoseFreezeEngine$1();
        v8 = /* new com.hihidev.dev.PoseFreezeEngine$1(); */ com.hihidev.dev.PoseFreezeEngine$1.<init>(v8);
        // virtual: java.util.concurrent.ConcurrentHashMap.computeIfAbsent -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.computeIfAbsent(v0, v7, v8);
        v0 = result;
        v7 = v0;
        v7 = (com.hihidev.dev.PoseFreezeEngine$FlowState) v0;
        synchronized (v7) {
        v8 = v3.value; // long
        v7.localPlayerId = v8; // long
        v0 = new com.hihidev.dev.PoseFreezeEngine$Pose();
        v11 = v4.value; // long
        v13 = v5.value; // long
        v8 = v6.value; // long
        v10 = v0;
        v15 = v8;
        com.hihidev.dev.PoseFreezeEngine$Pose.<init>(v10, v11, v12, v13, v14, v15, v16);
        v7.localPose = v0; // com.hihidev.dev.PoseFreezeEngine$Pose
        v8 = v3.value; // long
        v10 = 255L;
        v8 &= v10;
        v0 = (int) v8;
        if (v0 <= 0) goto L_0166;
        v8 = 129;
        if (v0 >= v8) goto L_0166;
        v7.localShortId = v0; // int
        v8 = new java.lang.StringBuilder();
        v8 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v8);
        v9 = "Freeze C2S local ShortPlayerID=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v0);
        v9 = " playerId=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9);
        v9 = v3.value; // long
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9, v10);
        v9 = " ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9);
        v9 = v17;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v8);
        v8 = result;
        com.hihidev.dev.NetworkLog.state(v8);
        goto L_016a;
        v9 = v17;
        } // end synchronized v7
        return v1;
        v0 = exception;
        v9 = v17;
        } // end synchronized v7
        throw v0;
        v0 = exception;
        goto L_0174;
        v9 = v17;
        goto L_018a;
        v9 = v17;
        return v1;
    }

    private static com.hihidev.dev.PoseFreezeEngine$RecordSpan parseRecord(byte[] p0, int p1, int p2) {
        v18 = p0;
        v19 = p1;
        v20 = p2;
        v0 = 6;
        v1 = new com.hihidev.dev.PoseFreezeEngine$Varint[v0];
        v2 = v19;
        v3 = 0;
        if (v3 >= v0) goto L_0040;
        v10 = v18;
        // static: com.hihidev.dev.PoseFreezeEngine.readVarint -> com.hihidev.dev.PoseFreezeEngine$Varint
        result = com.hihidev.dev.PoseFreezeEngine.readVarint(v10, v2);
        v4 = result;
        v0[v1] = v4;
        if (v4 != null) goto L_0034;
        v0 = 0;
        return v0;
        v2 = v4.end; // int
        v3 = v3 + 1;
        goto L_0018;
        v10 = v18;
        v0 = new com.hihidev.dev.PoseFreezeEngine$RecordSpan();
        v3 = 2;
        v4 = v0[v1];
        v7 = v4.end; // int
        v9 = new com.hihidev.dev.PoseFreezeEngine$Pose();
        v4 = 0;
        v4 = v0[v1];
        v12 = v4.value; // long
        v4 = 1;
        v4 = v0[v1];
        v14 = v4.value; // long
        v3 = v0[v1];
        v3 = v3.value; // long
        v11 = v9;
        v0 = v1;
        com.hihidev.dev.PoseFreezeEngine$Pose.<init>(v11, v12, v13, v14, v15, v16, v17);
        v4 = v0;
        v5 = v20;
        v6 = v19;
        v8 = v2;
        com.hihidev.dev.PoseFreezeEngine$RecordSpan.<init>(v4, v5, v6, v7, v8, v9);
        return v0;
    }

    private static long readVarint(byte[] p0, com.hihidev.dev.PoseFreezeEngine$Cursor p1, int p2) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v0 = 0L;
        v2 = 0;
        v3 = 63;
        if (v2 > v3) goto L_004e;
        v3 = v8.offset; // int
        if (v3 >= v9) goto L_004e;
        v3 = v8.offset; // int
        v4 = v3 + 1;
        v8.offset = v4; // int
        v4 = v0[v7];
        v5 = v4 & 127;
        v5 = (long) v5;
        v5 <<= v2;
        v0 |= v5;
        v5 = v4 & -128;
        if (v5 != null) goto L_0046;
        return v0;
        v2 = v2 + 7;
        goto L_0012;
        v8.offset = v9; // int
        v2 = -1L;
        return v2;
    }

    private static com.hihidev.dev.PoseFreezeEngine$Varint readVarint(byte[] p0, int p1) {
        v8 = p0;
        v9 = p1;
        if (v9 < 0) goto L_005a;
        v0 = v8.length;
        if (v9 >= v0) goto L_005a;
        v0 = 0L;
        v2 = 0;
        v3 = v8.length;
        if (v9 >= v3) goto L_005a;
        v3 = 63;
        if (v2 > v3) goto L_005a;
        v3 = v9 + 1;
        v4 = v0[v8];
        v5 = v4 & 255;
        v6 = v4 & 127;
        v6 = (long) v6;
        v6 <<= v2;
        v0 |= v6;
        v6 = 128;
        if (v5 >= v6) goto L_0050;
        v6 = new com.hihidev.dev.PoseFreezeEngine$Varint();
        v6 = /* new com.hihidev.dev.PoseFreezeEngine$Varint(v0, v1, v3); */ com.hihidev.dev.PoseFreezeEngine$Varint.<init>(v6, v0, v1, v3);
        return v6;
        v2 = v2 + 7;
        v9 = v3;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    private static byte[] rebuildPacket(com.hihidev.dev.UdpSessionParser p0, byte[] p1, com.hihidev.dev.GameCommandHeader p2, byte[] p3) {
        v0 = 1047;
        result = noxid.fox.sckit.VMPPBridge.s_LLLL_L(v0, p0, p1, p2, p3); // java.lang.Object
        v0 = result;
        v0 = (byte[]) v0;
        return v0;
    }

    private static byte[] replacePose(byte[] p0, com.hihidev.dev.PoseFreezeEngine$RecordSpan p1, com.hihidev.dev.PoseFreezeEngine$Pose p2) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v0 = new java.io.ByteArrayOutputStream();
        v1 = v4.length;
        v1 = v1 + 16;
        v0 = /* new java.io.ByteArrayOutputStream(v1); */ java.io.ByteArrayOutputStream.<init>(v0, v1);
        v1 = v5.poseStart; // int
        v2 = 0;
        java.io.ByteArrayOutputStream.write(v0, v4, v2, v1);
        v1 = v6.x; // long
        com.hihidev.dev.PoseFreezeEngine.writeVarint(v0, v1, v2);
        v1 = v6.y; // long
        com.hihidev.dev.PoseFreezeEngine.writeVarint(v0, v1, v2);
        v1 = v6.z; // long
        com.hihidev.dev.PoseFreezeEngine.writeVarint(v0, v1, v2);
        v1 = v5.poseEnd; // int
        v2 = v4.length;
        v3 = v5.poseEnd; // int
        v2 -= v3;
        java.io.ByteArrayOutputStream.write(v0, v4, v1, v2);
        // virtual: java.io.ByteArrayOutputStream.toByteArray -> byte[]
        result = java.io.ByteArrayOutputStream.toByteArray(v0);
        v1 = result;
        return v1;
    }

    static void reset() {
        com.hihidev.dev.PoseFreezeEngine.clearHeld();
        v0 = com.hihidev.dev.PoseFreezeEngine.FLOWS; // static java.util.concurrent.ConcurrentHashMap
        java.util.concurrent.ConcurrentHashMap.clear(v0);
        v0 = 0L;
        com.hihidev.dev.PoseFreezeEngine.lastMissLog = v0; // static long
        return;
    }

    private static com.hihidev.dev.PoseFreezeEngine$RewriteResult rewriteBatch(byte[] p0, com.hihidev.dev.PoseFreezeEngine$FlowState p1, boolean p2) {
        v0 = 1050;
        result = noxid.fox.sckit.VMPPBridge.s_LLZ_L(v0, p0, p1, p2); // java.lang.Object
        v0 = result;
        v0 = (com.hihidev.dev.PoseFreezeEngine$RewriteResult) v0;
        return v0;
    }

    private static com.hihidev.dev.PoseFreezeEngine$RewriteResult rewriteSingle(byte[] p0, com.hihidev.dev.PoseFreezeEngine$FlowState p1, boolean p2) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v0 = v7.length;
        v1 = 4;
        if (v0 < v1) goto L_00b8;
        v0 = 0;
        v1 = v0[v7];
        v1 = v1 & 255;
        if (v1 != null) goto L_00b8;
        v1 = 1;
        v2 = v0[v7];
        v2 = v2 & 255;
        v3 = 2;
        if (v2 != v3) goto L_00b8;
        v2 = 3;
        v3 = v0[v7];
        v3 = v3 & 255;
        v4 = v3;
        // static: com.hihidev.dev.PoseFreezeEngine.parseRecord -> com.hihidev.dev.PoseFreezeEngine$RecordSpan
        result = com.hihidev.dev.PoseFreezeEngine.parseRecord(v7, v2, v3);
        v2 = result;
        v3 = v2;
        if (v2 != null) goto L_0050;
        goto L_00b8;
        v2 = v3.pose; // com.hihidev.dev.PoseFreezeEngine$Pose
        com.hihidev.dev.PoseFreezeEngine.learnLocalShortId(v8, v4, v2);
        v2 = v8.live; // java.util.Map
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v4);
        v5 = result;
        v6 = v3.pose; // com.hihidev.dev.PoseFreezeEngine$Pose
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v2, v5, v6);
        v2 = v3.pose; // com.hihidev.dev.PoseFreezeEngine$Pose
        // static: com.hihidev.dev.PoseFreezeEngine.selectPose -> com.hihidev.dev.PoseFreezeEngine$Pose
        result = com.hihidev.dev.PoseFreezeEngine.selectPose(v8, v4, v2, v9);
        v2 = result;
        if (v2 == null) goto L_00aa;
        v5 = v3.pose; // com.hihidev.dev.PoseFreezeEngine$Pose
        // virtual: com.hihidev.dev.PoseFreezeEngine$Pose.equals -> boolean
        result = com.hihidev.dev.PoseFreezeEngine$Pose.equals(v2, v5);
        v5 = result;
        if (v5 == null) goto L_0094;
        goto L_00aa;
        v0 = new com.hihidev.dev.PoseFreezeEngine$RewriteResult();
        // static: com.hihidev.dev.PoseFreezeEngine.replacePose -> byte[]
        result = com.hihidev.dev.PoseFreezeEngine.replacePose(v7, v3, v2);
        v5 = result;
        v0 = /* new com.hihidev.dev.PoseFreezeEngine$RewriteResult(v5, v1, v1, v1); */ com.hihidev.dev.PoseFreezeEngine$RewriteResult.<init>(v0, v5, v1, v1, v1);
        goto L_00b6;
        v1 = new com.hihidev.dev.PoseFreezeEngine$RewriteResult();
        v1 = /* new com.hihidev.dev.PoseFreezeEngine$RewriteResult(v7, v0, v0); */ com.hihidev.dev.PoseFreezeEngine$RewriteResult.<init>(v1, v7, v0, v0);
        v0 = v1;
        return v0;
        v0 = 0;
        return v0;
    }

    private static byte[] rewriteVerifiedEntityFrame(byte[] p0, boolean p1) {
        v0 = 1064;
        result = noxid.fox.sckit.VMPPBridge.s_LZ_L(v0, p0, p1); // java.lang.Object
        v0 = result;
        v0 = (byte[]) v0;
        return v0;
    }

    private static com.hihidev.dev.PoseFreezeEngine$Pose selectPose(com.hihidev.dev.PoseFreezeEngine$FlowState p0, int p1, com.hihidev.dev.PoseFreezeEngine$Pose p2, boolean p3) {
        v20 = p0;
        v21 = p1;
        v22 = p2;
        v23 = p3;
        v0 = v20;
        v1 = v21;
        v2 = v22;
        v3 = v0.localShortId; // int
        if (v1 == v3) goto L_00ce;
        v3 = v23;
        // static: com.hihidev.dev.PoseFreezeEngine.heldPose -> com.hihidev.dev.PoseFreezeEngine$Pose
        result = com.hihidev.dev.PoseFreezeEngine.heldPose(v0, v1, v3);
        v4 = result;
        if (v4 == null) goto L_003a;
        v5 = v4;
        goto L_003c;
        v5 = v2;
        v6 = v0.localPose; // com.hihidev.dev.PoseFreezeEngine$Pose
        if (v6 == null) goto L_00c8;
        // static: com.hihidev.dev.NetworkFeatures.magnetActive -> boolean
        result = com.hihidev.dev.NetworkFeatures.magnetActive();
        v6 = result;
        if (v6 == null) goto L_00c8;
        result = com.hihidev.dev.NetworkFeatures.ignored(v21); // boolean
        v6 = result;
        if (v6 != null) goto L_00c8;
        v7 = v2.x; // long
        v9 = v2.y; // long
        v11 = v2.z; // long
        v6 = v0.localPose; // com.hihidev.dev.PoseFreezeEngine$Pose
        v13 = v6.x; // long
        // static: com.hihidev.dev.P0.zz -> long
        result = com.hihidev.dev.P0.zz(v13, v14);
        v13 = result;
        v6 = v0.localPose; // com.hihidev.dev.PoseFreezeEngine$Pose
        v19 = v4;
        v3 = v6.z; // long
        // static: com.hihidev.dev.P0.zz -> long
        result = com.hihidev.dev.P0.zz(v3, v4);
        v15 = result;
        v3 = v0.aimX; // float
        v4 = v0.aimZ; // float
        v17 = v3;
        v18 = v4;
        result = com.hihidev.dev.P0.magnet(v7, v8, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18); // long[]
        v3 = result;
        if (v3 == null) goto L_00cc;
        v4 = new com.hihidev.dev.PoseFreezeEngine$Pose();
        v6 = 0;
        v7 = v0[v3];
        v6 = 1;
        v9 = v0[v3];
        v6 = 2;
        v11 = v0[v3];
        v6 = v4;
        com.hihidev.dev.PoseFreezeEngine$Pose.<init>(v6, v7, v8, v9, v10, v11, v12);
        return v4;
        v19 = v4;
        return v5;
        // static: com.hihidev.dev.NetworkFeatures.options -> com.hihidev.dev.NetworkFeatures$Options
        result = com.hihidev.dev.NetworkFeatures.options();
        v3 = result;
        v4 = v3.ghost; // boolean
        if (v4 != null) goto L_010e;
        v4 = v3.under; // boolean
        if (v4 == null) goto L_010a;
        v4 = new com.hihidev.dev.PoseFreezeEngine$Pose();
        v6 = v2.x; // long
        v8 = v2.y; // long
        // static: com.hihidev.dev.PoseFreezeEngine.lowerY -> long
        result = com.hihidev.dev.PoseFreezeEngine.lowerY(v0, v8, v9);
        v8 = result;
        v10 = v2.z; // long
        v5 = v4;
        com.hihidev.dev.PoseFreezeEngine$Pose.<init>(v5, v6, v7, v8, v9, v10, v11);
        goto L_010c;
        v4 = v2;
        return v4;
        v4 = v0.pinnedLocal; // com.hihidev.dev.PoseFreezeEngine$Pose
        if (v4 != null) goto L_011a;
        v0.pinnedLocal = v2; // com.hihidev.dev.PoseFreezeEngine$Pose
        v4 = v0.pinnedLocal; // com.hihidev.dev.PoseFreezeEngine$Pose
        return v4;
    }

    private static boolean skipVarints(byte[] p0, com.hihidev.dev.PoseFreezeEngine$Cursor p1, int p2, int p3) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        v0 = 0;
        if (v0 >= v9) goto L_0036;
        // static: com.hihidev.dev.PoseFreezeEngine.readVarint -> long
        result = com.hihidev.dev.PoseFreezeEngine.readVarint(v6, v7, v8);
        v1 = result;
        v3 = 0L;
        v5 = cmp-long(v1, v3);
        if (v5 >= 0) goto L_002e;
        v1 = 0;
        return v1;
        v0 = v0 + 1;
        goto L_0012;
        v0 = 1;
        return v0;
    }

    private static void syncOptions(com.hihidev.dev.PoseFreezeEngine$FlowState p0) {
        v10 = p0;
        v0 = com.hihidev.dev.EspEntityStore.INSTANCE; // static com.hihidev.dev.EspEntityStore
        v1 = 0;
        if (v0 == null) goto L_0058;
        v0 = com.hihidev.dev.EspEntityStore.INSTANCE; // static com.hihidev.dev.EspEntityStore
        // virtual: com.hihidev.dev.EspEntityStore.directionVector -> float[]
        result = com.hihidev.dev.EspEntityStore.directionVector(v0);
        v0 = result;
        if (v0 == null) goto L_0058;
        v2 = v0.length;
        v3 = 3;
        if (v2 < v3) goto L_0058;
        v2 = v0[v0];
        // static: java.lang.Float.isNaN -> boolean
        result = java.lang.Float.isNaN(v2);
        v2 = result;
        if (v2 != null) goto L_0058;
        v2 = 2;
        v3 = v0[v0];
        // static: java.lang.Float.isNaN -> boolean
        result = java.lang.Float.isNaN(v3);
        v3 = result;
        if (v3 != null) goto L_0058;
        v3 = v0[v0];
        v10.aimX = v3; // float
        v2 = v0[v0];
        v10.aimZ = v2; // float
        // static: com.hihidev.dev.NetworkFeatures.ghostGeneration -> long
        result = com.hihidev.dev.NetworkFeatures.ghostGeneration();
        v2 = result;
        // static: com.hihidev.dev.NetworkFeatures.underGeneration -> long
        result = com.hihidev.dev.NetworkFeatures.underGeneration();
        v4 = result;
        // static: com.hihidev.dev.NetworkFeatures.wallGeneration -> long
        result = com.hihidev.dev.NetworkFeatures.wallGeneration();
        v6 = result;
        v8 = v10.ghostVersion; // long
        v0 = cmp-long(v8, v2);
        if (v0 == null) goto L_00d0;
        v10.ghostVersion = v2; // long
        // static: com.hihidev.dev.NetworkFeatures.options -> com.hihidev.dev.NetworkFeatures$Options
        result = com.hihidev.dev.NetworkFeatures.options();
        v0 = result;
        v0 = v0.ghost; // boolean
        v8 = 0;
        if (v0 == null) goto L_00b2;
        v0 = v10.live; // java.util.Map
        v9 = v10.localShortId; // int
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v9);
        v9 = result;
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v0, v9);
        v0 = result;
        v0 = (com.hihidev.dev.PoseFreezeEngine$Pose) v0;
        goto L_00b4;
        v0 = v8;
        v10.pinnedLocal = v0; // com.hihidev.dev.PoseFreezeEngine$Pose
        // static: com.hihidev.dev.NetworkFeatures.options -> com.hihidev.dev.NetworkFeatures$Options
        result = com.hihidev.dev.NetworkFeatures.options();
        v0 = result;
        v0 = v0.ghost; // boolean
        if (v0 == null) goto L_00cc;
        v8 = v10.localPose; // com.hihidev.dev.PoseFreezeEngine$Pose
        v10.heldUplink = v8; // com.hihidev.dev.PoseFreezeEngine$Pose
        v8 = v10.underVersion; // long
        v0 = cmp-long(v8, v4);
        if (v0 == null) goto L_00e4;
        v10.underVersion = v4; // long
        v10.anchor = v1; // boolean
        v8 = v10.wallVersion; // long
        v0 = cmp-long(v8, v6);
        if (v0 == null) goto L_0120;
        v10.wallVersion = v6; // long
        // static: com.hihidev.dev.NetworkFeatures.wallChangedAt -> long
        result = com.hihidev.dev.NetworkFeatures.wallChangedAt();
        v8 = result;
        v10.wallAt = v8; // long
        v0 = v10.wallOffset; // int
        v10.wallFrom = v0; // int
        // static: com.hihidev.dev.NetworkFeatures.options -> com.hihidev.dev.NetworkFeatures$Options
        result = com.hihidev.dev.NetworkFeatures.options();
        v0 = result;
        v0 = v0.wall; // boolean
        if (v0 == null) goto L_0120;
        v10.wallFrom = v1; // int
        v10.wallOffset = v1; // int
        return;
    }

    static byte[] transformDownlink(java.lang.String p0, byte[] p1) {
        v0 = 1070;
        result = noxid.fox.sckit.VMPPBridge.s_LL_L(v0, p0, p1); // java.lang.Object
        v0 = result;
        v0 = (byte[]) v0;
        return v0;
    }

    private static void writeVarint(java.io.ByteArrayOutputStream p0, long p1) {
        v5 = p0;
        v6 = v0;
        v0 = -128L;
        v0 &= v6;
        v2 = 0L;
        v4 = cmp-long(v0, v2);
        if (v4 == null) goto L_0036;
        v0 = 127L;
        v0 &= v6;
        v2 = 128L;
        v0 |= v2;
        v1 = (int) v0;
        java.io.ByteArrayOutputStream.write(v5, v1);
        v0 = 7;
        v6 >>>= v0;
        goto L_0008;
        v0 = (int) v6;
        java.io.ByteArrayOutputStream.write(v5, v0);
        return;
    }

    private static boolean writeVarintFixed(byte[] p0, int p1, int p2, long p3) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = v0;
        if (v8 <= 0) goto L_0098;
        v0 = v7 + v8;
        v1 = v6.length;
        if (v0 <= v1) goto L_0022;
        goto L_0098;
        v0 = 9;
        if (v8 < v0) goto L_0038;
        v0 = 9223372036854775807L;
        goto L_0048;
        v0 = v8 * 7;
        v1 = 1L;
        v3 = v1 << v0;
        v0 = v3 - v1;
        v2 = cmp-long(v9, v0);
        if (v2 <= 0) goto L_0052;
        v9 = v0;
        v2 = 0;
        if (v2 >= v8) goto L_0094;
        v3 = 127L;
        v3 &= v9;
        v4 = (int) v3;
        v3 = 7;
        v9 >>>= v3;
        v3 = v8 + -1;
        if (v2 >= v3) goto L_007e;
        v3 = v7 + v2;
        v5 = v4 | 128;
        v5 = (byte) v5;
        v0[v6] = v5;
        goto L_008c;
        v3 = v7 + v2;
        v5 = v4 & 127;
        v5 = (byte) v5;
        v0[v6] = v5;
        v2 = v2 + 1;
        goto L_0054;
        v2 = 1;
        return v2;
        v0 = 0;
        return v0;
    }

    private static long zigZagLong(long p0) {
        v4 = v0;
        v0 = 1;
        v0 = v4 >>> v0;
        v2 = 1L;
        v2 &= v4;
        v2 = -v2;
        v0 ^= v2;
        return v0;
    }

}
