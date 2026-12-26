package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/NetworkLog;
final class NetworkLog {

    // --- Static Fields ---
    private static final java.lang.Object LOCK;
    private static final int MAX_LINES;
    private static java.lang.String TAG;
    private static final java.util.concurrent.ConcurrentHashMap announcedFlows;
    private static final java.util.concurrent.atomic.AtomicLong downBytes;
    private static final java.util.concurrent.atomic.AtomicLong errors;
    private static volatile long lastSummary;
    private static final java.util.ArrayDeque lines;
    private static final java.util.concurrent.CopyOnWriteArrayList listeners;
    private static final java.util.concurrent.atomic.AtomicLong tcpDownPackets;
    private static final java.util.concurrent.atomic.AtomicLong tcpUpPackets;
    private static final java.util.concurrent.atomic.AtomicLong tunBytes;
    private static final java.util.concurrent.atomic.AtomicLong tunPackets;
    private static final java.util.concurrent.atomic.AtomicLong udpDownPackets;
    private static final java.util.concurrent.atomic.AtomicLong udpUpPackets;
    private static final java.util.concurrent.atomic.AtomicLong upBytes;

    static {
        v0 = "09Team-Net";
        com.hihidev.dev.NetworkLog.TAG = v0; // static java.lang.String
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        com.hihidev.dev.NetworkLog.LOCK = v0; // static java.lang.Object
        v0 = new java.util.ArrayDeque();
        v1 = 500;
        v0 = /* new java.util.ArrayDeque(v1); */ java.util.ArrayDeque.<init>(v0, v1);
        com.hihidev.dev.NetworkLog.lines = v0; // static java.util.ArrayDeque
        v0 = new java.util.concurrent.CopyOnWriteArrayList();
        v0 = /* new java.util.concurrent.CopyOnWriteArrayList(); */ java.util.concurrent.CopyOnWriteArrayList.<init>(v0);
        com.hihidev.dev.NetworkLog.listeners = v0; // static java.util.concurrent.CopyOnWriteArrayList
        v0 = new java.util.concurrent.atomic.AtomicLong();
        v0 = /* new java.util.concurrent.atomic.AtomicLong(); */ java.util.concurrent.atomic.AtomicLong.<init>(v0);
        com.hihidev.dev.NetworkLog.tunPackets = v0; // static java.util.concurrent.atomic.AtomicLong
        v0 = new java.util.concurrent.atomic.AtomicLong();
        v0 = /* new java.util.concurrent.atomic.AtomicLong(); */ java.util.concurrent.atomic.AtomicLong.<init>(v0);
        com.hihidev.dev.NetworkLog.tunBytes = v0; // static java.util.concurrent.atomic.AtomicLong
        v0 = new java.util.concurrent.atomic.AtomicLong();
        v0 = /* new java.util.concurrent.atomic.AtomicLong(); */ java.util.concurrent.atomic.AtomicLong.<init>(v0);
        com.hihidev.dev.NetworkLog.udpUpPackets = v0; // static java.util.concurrent.atomic.AtomicLong
        v0 = new java.util.concurrent.atomic.AtomicLong();
        v0 = /* new java.util.concurrent.atomic.AtomicLong(); */ java.util.concurrent.atomic.AtomicLong.<init>(v0);
        com.hihidev.dev.NetworkLog.udpDownPackets = v0; // static java.util.concurrent.atomic.AtomicLong
        v0 = new java.util.concurrent.atomic.AtomicLong();
        v0 = /* new java.util.concurrent.atomic.AtomicLong(); */ java.util.concurrent.atomic.AtomicLong.<init>(v0);
        com.hihidev.dev.NetworkLog.tcpUpPackets = v0; // static java.util.concurrent.atomic.AtomicLong
        v0 = new java.util.concurrent.atomic.AtomicLong();
        v0 = /* new java.util.concurrent.atomic.AtomicLong(); */ java.util.concurrent.atomic.AtomicLong.<init>(v0);
        com.hihidev.dev.NetworkLog.tcpDownPackets = v0; // static java.util.concurrent.atomic.AtomicLong
        v0 = new java.util.concurrent.atomic.AtomicLong();
        v0 = /* new java.util.concurrent.atomic.AtomicLong(); */ java.util.concurrent.atomic.AtomicLong.<init>(v0);
        com.hihidev.dev.NetworkLog.upBytes = v0; // static java.util.concurrent.atomic.AtomicLong
        v0 = new java.util.concurrent.atomic.AtomicLong();
        v0 = /* new java.util.concurrent.atomic.AtomicLong(); */ java.util.concurrent.atomic.AtomicLong.<init>(v0);
        com.hihidev.dev.NetworkLog.downBytes = v0; // static java.util.concurrent.atomic.AtomicLong
        v0 = new java.util.concurrent.atomic.AtomicLong();
        v0 = /* new java.util.concurrent.atomic.AtomicLong(); */ java.util.concurrent.atomic.AtomicLong.<init>(v0);
        com.hihidev.dev.NetworkLog.errors = v0; // static java.util.concurrent.atomic.AtomicLong
        v0 = new java.util.concurrent.ConcurrentHashMap();
        v0 = /* new java.util.concurrent.ConcurrentHashMap(); */ java.util.concurrent.ConcurrentHashMap.<init>(v0);
        com.hihidev.dev.NetworkLog.announcedFlows = v0; // static java.util.concurrent.ConcurrentHashMap
        return;
    }

    private void NetworkLog() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    static void addListener(com.hihidev.dev.NetworkLog$Listener p0) {
        v1 = p0;
        if (v1 == null) goto L_0018;
        v0 = com.hihidev.dev.NetworkLog.listeners; // static java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.addIfAbsent -> boolean
        result = java.util.concurrent.CopyOnWriteArrayList.addIfAbsent(v0, v1);
        com.hihidev.dev.NetworkLog$Listener.onNetworkLogChanged(v1);
        return;
    }

    static void clear() {
        v0 = com.hihidev.dev.NetworkLog.LOCK; // static java.lang.Object
        synchronized (v0) {
        v1 = com.hihidev.dev.NetworkLog.lines; // static java.util.ArrayDeque
        java.util.ArrayDeque.clear(v1);
        } // end synchronized v0
        com.hihidev.dev.NetworkLog.notifyListeners();
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    static void dropped(java.lang.String p0) {
        v2 = p0;
        v0 = com.hihidev.dev.NetworkLog.errors; // static java.util.concurrent.atomic.AtomicLong
        // virtual: java.util.concurrent.atomic.AtomicLong.incrementAndGet -> long
        result = java.util.concurrent.atomic.AtomicLong.incrementAndGet(v0);
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "DROP ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "W";
        com.hihidev.dev.NetworkLog.emit(v1, v0);
        return;
    }

    private static void emit(java.lang.String p0, java.lang.String p1) {
        v5 = p0;
        v6 = p1;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1, v2);
        v1 = " ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v5);
        v1 = " ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "D";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v1, v5);
        v1 = result;
        if (v1 == null) goto L_006e;
        v1 = "09Team-Net";
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v1, v6);
        goto L_00be;
        v1 = "W";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v1, v5);
        v1 = result;
        if (v1 == null) goto L_0090;
        v1 = "09Team-Net";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v6);
        goto L_00be;
        v1 = "E";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v1, v5);
        v1 = result;
        if (v1 == null) goto L_00b2;
        v1 = "09Team-Net";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v6);
        goto L_00be;
        v1 = "09Team-Net";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v6);
        v1 = com.hihidev.dev.NetworkLog.LOCK; // static java.lang.Object
        synchronized (v1) {
        v2 = com.hihidev.dev.NetworkLog.lines; // static java.util.ArrayDeque
        // virtual: java.util.ArrayDeque.size -> int
        result = java.util.ArrayDeque.size(v2);
        v3 = result;
        v4 = 500;
        if (v3 < v4) goto L_00de;
        // virtual: java.util.ArrayDeque.removeFirst -> java.lang.Object
        result = java.util.ArrayDeque.removeFirst(v2);
        java.util.ArrayDeque.addLast(v2, v0);
        } // end synchronized v1
        com.hihidev.dev.NetworkLog.notifyListeners();
        return;
        v2 = exception;
        } // end synchronized v1
        throw v2;
    }

    static void error(java.lang.String p0, java.lang.Throwable p1) {
        v3 = p0;
        v4 = p1;
        v0 = com.hihidev.dev.NetworkLog.errors; // static java.util.concurrent.atomic.AtomicLong
        // virtual: java.util.concurrent.atomic.AtomicLong.incrementAndGet -> long
        result = java.util.concurrent.atomic.AtomicLong.incrementAndGet(v0);
        v0 = "E";
        if (v4 != null) goto L_0026;
        com.hihidev.dev.NetworkLog.emit(v0, v3);
        goto L_00a0;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v2 = " (";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v4);
        v2 = result;
        // virtual: java.lang.Class.getSimpleName -> java.lang.String
        result = java.lang.Class.getSimpleName(v2);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = ": ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.Throwable.getMessage -> java.lang.String
        result = java.lang.Throwable.getMessage(v4);
        v2 = result;
        // static: java.lang.String.valueOf -> java.lang.String
        result = java.lang.String.valueOf(v2);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = ")";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        com.hihidev.dev.NetworkLog.emit(v0, v1);
        v0 = "09Team-Net";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v0, v3, v4);
        return;
    }

    static void flow(java.lang.String p0, java.lang.String p1, java.lang.String p2) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v0 = "open";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v4);
        v0 = result;
        v1 = ":";
        if (v0 == null) goto L_005c;
        v0 = com.hihidev.dev.NetworkLog.announcedFlows; // static java.util.concurrent.ConcurrentHashMap
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v3 = java.lang.Boolean.TRUE; // static java.lang.Boolean
        // virtual: java.util.concurrent.ConcurrentHashMap.putIfAbsent -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.putIfAbsent(v0, v2, v3);
        v0 = result;
        if (v0 != null) goto L_00de;
        v0 = "close";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v4);
        v0 = result;
        if (v0 == null) goto L_009c;
        v0 = com.hihidev.dev.NetworkLog.announcedFlows; // static java.util.concurrent.ConcurrentHashMap
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v1 = result;
        // virtual: java.util.concurrent.ConcurrentHashMap.remove -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.remove(v0, v1);
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v5);
        v1 = " ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "I";
        com.hihidev.dev.NetworkLog.emit(v1, v0);
        return;
    }

    private static void notifyListeners() {
        v0 = com.hihidev.dev.NetworkLog.listeners; // static java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.iterator -> java.util.Iterator
        result = java.util.concurrent.CopyOnWriteArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_0034;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (com.hihidev.dev.NetworkLog$Listener) v0;
        com.hihidev.dev.NetworkLog$Listener.onNetworkLogChanged(v1);
        goto L_0030;
        v1 = exception;
        goto L_000c;
        return;
    }

    static void packet(java.lang.String p0, int p1, java.lang.String p2, int p3) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v0 = "C2S";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v4);
        v0 = result;
        v1 = 17;
        if (v5 != v1) goto L_0040;
        if (v0 == null) goto L_0032;
        v1 = com.hihidev.dev.NetworkLog.udpUpPackets; // static java.util.concurrent.atomic.AtomicLong
        goto L_0036;
        v1 = com.hihidev.dev.NetworkLog.udpDownPackets; // static java.util.concurrent.atomic.AtomicLong
        // virtual: java.util.concurrent.atomic.AtomicLong.incrementAndGet -> long
        result = java.util.concurrent.atomic.AtomicLong.incrementAndGet(v1);
        goto L_005c;
        v1 = 6;
        if (v5 != v1) goto L_005c;
        if (v0 == null) goto L_0052;
        v1 = com.hihidev.dev.NetworkLog.tcpUpPackets; // static java.util.concurrent.atomic.AtomicLong
        goto L_0056;
        v1 = com.hihidev.dev.NetworkLog.tcpDownPackets; // static java.util.concurrent.atomic.AtomicLong
        // virtual: java.util.concurrent.atomic.AtomicLong.incrementAndGet -> long
        result = java.util.concurrent.atomic.AtomicLong.incrementAndGet(v1);
        if (v0 == null) goto L_0068;
        v1 = com.hihidev.dev.NetworkLog.upBytes; // static java.util.concurrent.atomic.AtomicLong
        goto L_006c;
        v1 = com.hihidev.dev.NetworkLog.downBytes; // static java.util.concurrent.atomic.AtomicLong
        v2 = 0;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v7);
        v2 = result;
        v2 = (long) v2;
        // virtual: java.util.concurrent.atomic.AtomicLong.addAndGet -> long
        result = java.util.concurrent.atomic.AtomicLong.addAndGet(v1, v2, v3);
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v2 = " ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // static: com.hihidev.dev.NetworkLog.protocolName -> java.lang.String
        result = com.hihidev.dev.NetworkLog.protocolName(v5);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v6);
        v2 = " len=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "D";
        com.hihidev.dev.NetworkLog.emit(v2, v1);
        return;
    }

    private static java.lang.String protocolName(int p0) {
        v1 = p0;
        v0 = 17;
        if (v1 != v0) goto L_0014;
        v0 = "UDP";
        return v0;
        v0 = 6;
        if (v1 != v0) goto L_0024;
        v0 = "TCP";
        goto L_002c;
        // static: java.lang.String.valueOf -> java.lang.String
        result = java.lang.String.valueOf(v1);
        v0 = result;
        return v0;
    }

    static void removeListener(com.hihidev.dev.NetworkLog$Listener p0) {
        v1 = p0;
        v0 = com.hihidev.dev.NetworkLog.listeners; // static java.util.concurrent.CopyOnWriteArrayList
        // virtual: java.util.concurrent.CopyOnWriteArrayList.remove -> boolean
        result = java.util.concurrent.CopyOnWriteArrayList.remove(v0, v1);
        return;
    }

    static java.lang.String snapshot() {
        v0 = com.hihidev.dev.NetworkLog.LOCK; // static java.lang.Object
        synchronized (v0) {
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = com.hihidev.dev.NetworkLog.lines; // static java.util.ArrayDeque
        // virtual: java.util.ArrayDeque.iterator -> java.util.Iterator
        result = java.util.ArrayDeque.iterator(v2);
        v2 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v2);
        v3 = result;
        if (v3 == null) goto L_0048;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v2);
        v3 = result;
        v3 = (java.lang.String) v0;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v3 = 10;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        goto L_001c;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v3 = result;
        v1 = v3;
        } // end synchronized v0
        return v1;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    static void state(java.lang.String p0) {
        v1 = p0;
        v0 = "I";
        com.hihidev.dev.NetworkLog.emit(v0, v1);
        return;
    }

    static void summary(int p0, int p1) {
        v7 = p0;
        v8 = p1;
        // static: android.os.SystemClock.elapsedRealtime -> long
        result = android.os.SystemClock.elapsedRealtime();
        v0 = result;
        v2 = com.hihidev.dev.NetworkLog.lastSummary; // static long
        v2 = v0 - v2;
        v4 = 5000L;
        v6 = cmp-long(v2, v4);
        if (v6 >= 0) goto L_0026;
        return;
        com.hihidev.dev.NetworkLog.lastSummary = v0; // static long
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "summary tun=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = com.hihidev.dev.NetworkLog.tunPackets; // static java.util.concurrent.atomic.AtomicLong
        // virtual: java.util.concurrent.atomic.AtomicLong.get -> long
        result = java.util.concurrent.atomic.AtomicLong.get(v3);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3, v4);
        v3 = "/";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v4 = com.hihidev.dev.NetworkLog.tunBytes; // static java.util.concurrent.atomic.AtomicLong
        // virtual: java.util.concurrent.atomic.AtomicLong.get -> long
        result = java.util.concurrent.atomic.AtomicLong.get(v4);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4, v5);
        v4 = " udp=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4);
        v4 = com.hihidev.dev.NetworkLog.udpUpPackets; // static java.util.concurrent.atomic.AtomicLong
        // virtual: java.util.concurrent.atomic.AtomicLong.get -> long
        result = java.util.concurrent.atomic.AtomicLong.get(v4);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v4 = com.hihidev.dev.NetworkLog.udpDownPackets; // static java.util.concurrent.atomic.AtomicLong
        // virtual: java.util.concurrent.atomic.AtomicLong.get -> long
        result = java.util.concurrent.atomic.AtomicLong.get(v4);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4, v5);
        v4 = " tcp=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4);
        v4 = com.hihidev.dev.NetworkLog.tcpUpPackets; // static java.util.concurrent.atomic.AtomicLong
        // virtual: java.util.concurrent.atomic.AtomicLong.get -> long
        result = java.util.concurrent.atomic.AtomicLong.get(v4);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v4 = com.hihidev.dev.NetworkLog.tcpDownPackets; // static java.util.concurrent.atomic.AtomicLong
        // virtual: java.util.concurrent.atomic.AtomicLong.get -> long
        result = java.util.concurrent.atomic.AtomicLong.get(v4);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4, v5);
        v4 = " bytes=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4);
        v4 = com.hihidev.dev.NetworkLog.upBytes; // static java.util.concurrent.atomic.AtomicLong
        // virtual: java.util.concurrent.atomic.AtomicLong.get -> long
        result = java.util.concurrent.atomic.AtomicLong.get(v4);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v4 = com.hihidev.dev.NetworkLog.downBytes; // static java.util.concurrent.atomic.AtomicLong
        // virtual: java.util.concurrent.atomic.AtomicLong.get -> long
        result = java.util.concurrent.atomic.AtomicLong.get(v4);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4, v5);
        v4 = " flows=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v8);
        v3 = " errors=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = com.hihidev.dev.NetworkLog.errors; // static java.util.concurrent.atomic.AtomicLong
        // virtual: java.util.concurrent.atomic.AtomicLong.get -> long
        result = java.util.concurrent.atomic.AtomicLong.get(v3);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v3 = "I";
        com.hihidev.dev.NetworkLog.emit(v3, v2);
        return;
    }

    static void tunIn(int p0) {
        v3 = p0;
        v0 = com.hihidev.dev.NetworkLog.tunPackets; // static java.util.concurrent.atomic.AtomicLong
        // virtual: java.util.concurrent.atomic.AtomicLong.incrementAndGet -> long
        result = java.util.concurrent.atomic.AtomicLong.incrementAndGet(v0);
        v0 = com.hihidev.dev.NetworkLog.tunBytes; // static java.util.concurrent.atomic.AtomicLong
        v1 = 0;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v3);
        v1 = result;
        v1 = (long) v1;
        // virtual: java.util.concurrent.atomic.AtomicLong.addAndGet -> long
        result = java.util.concurrent.atomic.AtomicLong.addAndGet(v0, v1, v2);
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "TUN in len=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "D";
        com.hihidev.dev.NetworkLog.emit(v1, v0);
        return;
    }

}
