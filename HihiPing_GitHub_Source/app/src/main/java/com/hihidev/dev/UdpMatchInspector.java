package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/UdpMatchInspector;
public class UdpMatchInspector {

    // --- Static Fields ---
    private static int activeMatchPort;
    public static float currentPps;
    private static final java.util.ArrayList detectedPlayers;
    public static volatile java.lang.String lastPacketDump;
    public static long lastPacketTime;
    public static volatile int lastParsedCount;
    private static long lastSecTime;
    private static long lastValidMatchPortTime;
    private static com.hihidev.dev.UdpMatchInspector$PlayerEntity localPlayer;
    private static int localPlayerId;
    private static int packetsInCurrentSec;
    public static long totalPacketsReceived;

    static {
        v0 = -1;
        com.hihidev.dev.UdpMatchInspector.activeMatchPort = v0; // static int
        v1 = 0L;
        com.hihidev.dev.UdpMatchInspector.lastValidMatchPortTime = v1; // static long
        v3 = new java.util.ArrayList();
        v3 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v3);
        com.hihidev.dev.UdpMatchInspector.detectedPlayers = v3; // static java.util.ArrayList
        v3 = 0;
        com.hihidev.dev.UdpMatchInspector.localPlayer = v3; // static com.hihidev.dev.UdpMatchInspector$PlayerEntity
        com.hihidev.dev.UdpMatchInspector.localPlayerId = v0; // static int
        com.hihidev.dev.UdpMatchInspector.totalPacketsReceived = v1; // static long
        com.hihidev.dev.UdpMatchInspector.lastPacketTime = v1; // static long
        v0 = 0;
        com.hihidev.dev.UdpMatchInspector.packetsInCurrentSec = v0; // static int
        com.hihidev.dev.UdpMatchInspector.lastSecTime = v1; // static long
        v1 = 0;
        com.hihidev.dev.UdpMatchInspector.currentPps = v1; // static float
        v1 = "�";
        com.hihidev.dev.UdpMatchInspector.lastPacketDump = v1; // static java.lang.String
        com.hihidev.dev.UdpMatchInspector.lastParsedCount = v0; // static int
        return;
    }

    public void UdpMatchInspector() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static int getActiveMatchPort() {
        // static: java.lang.System.currentTimeMillis -> long
        result = java.lang.System.currentTimeMillis();
        v0 = result;
        v2 = com.hihidev.dev.UdpMatchInspector.lastValidMatchPortTime; // static long
        v0 -= v2;
        v2 = 4000L;
        v4 = cmp-long(v0, v2);
        if (v4 <= 0) goto L_0020;
        v0 = -1;
        com.hihidev.dev.UdpMatchInspector.activeMatchPort = v0; // static int
        v0 = com.hihidev.dev.UdpMatchInspector.activeMatchPort; // static int
        return v0;
    }

    public static java.util.ArrayList getDetectedPlayers() {
        v0 = com.hihidev.dev.UdpMatchInspector.detectedPlayers; // static java.util.ArrayList
        synchronized (v0) {
        // static: java.lang.System.currentTimeMillis -> long
        result = java.lang.System.currentTimeMillis();
        v1 = result;
        v3 = new java.util.ArrayList();
        v3 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v3);
        // virtual: java.util.ArrayList.iterator -> java.util.Iterator
        result = java.util.ArrayList.iterator(v0);
        v4 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v4);
        v5 = result;
        if (v5 == null) goto L_0056;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v4);
        v5 = result;
        v5 = (com.hihidev.dev.UdpMatchInspector$PlayerEntity) v0;
        v6 = v5.lastSeen; // long
        v6 = v1 - v6;
        v8 = 5000L;
        v10 = cmp-long(v6, v8);
        if (v10 > 0) goto L_0052;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v3, v5);
        goto L_0020;
        } // end synchronized v0
        return v3;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public static com.hihidev.dev.UdpMatchInspector$PlayerEntity getLocalPlayer() {
        v0 = com.hihidev.dev.UdpMatchInspector.localPlayer; // static com.hihidev.dev.UdpMatchInspector$PlayerEntity
        return v0;
    }

    public static int getLocalPlayerId() {
        v0 = com.hihidev.dev.UdpMatchInspector.localPlayerId; // static int
        return v0;
    }

    public static int getMovingPlayerCount() {
        v0 = com.hihidev.dev.UdpMatchInspector.detectedPlayers; // static java.util.ArrayList
        synchronized (v0) {
        v1 = 0;
        // static: java.lang.System.currentTimeMillis -> long
        result = java.lang.System.currentTimeMillis();
        v2 = result;
        // virtual: java.util.ArrayList.iterator -> java.util.Iterator
        result = java.util.ArrayList.iterator(v0);
        v4 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v4);
        v5 = result;
        if (v5 == null) goto L_005c;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v4);
        v5 = result;
        v5 = (com.hihidev.dev.UdpMatchInspector$PlayerEntity) v0;
        v6 = v5.lastSeen; // long
        v6 = v2 - v6;
        v8 = 5000L;
        v10 = cmp-long(v6, v8);
        if (v10 > 0) goto L_0058;
        v6 = v5.isMoving; // boolean
        if (v6 == null) goto L_0058;
        v6 = v5.isLocalPlayer; // boolean
        if (v6 != null) goto L_0058;
        v1 = v1 + 1;
        goto L_0018;
        } // end synchronized v0
        return v1;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public static void inspectUdpPacket(android.content.Context p0, int p1, byte[] p2, int p3) {
        v0 = 942;
        noxid.fox.sckit.VMPPBridge.s_LILI_V(v0, p0, p1, p2, p3);
        return;
    }

    public static void setLocalPlayerId(int p0) {
        v0 = p0;
        com.hihidev.dev.UdpMatchInspector.localPlayerId = v0; // static int
        return;
    }

    private static void updatePlayerList(com.hihidev.dev.UdpMatchInspector$PlayerEntity p0) {
        v0 = 1090;
        noxid.fox.sckit.VMPPBridge.s_L_V(v0, p0);
        return;
    }

}
