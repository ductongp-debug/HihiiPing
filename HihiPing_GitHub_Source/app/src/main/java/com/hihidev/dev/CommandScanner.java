package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/CommandScanner;
public final class CommandScanner {

    // --- Static Fields ---
    private static final long BURST_WINDOW_MS;
    private static final int[] KNOWN_CMDS;
    private static final long SCAN_DURATION_MS;
    private static final long STEADY_WINDOW_MS;
    private static final java.util.concurrent.ConcurrentHashMap cmdBurstCount;
    private static final java.util.concurrent.ConcurrentHashMap cmdCount;
    private static final java.util.concurrent.ConcurrentHashMap cmdLastSeen;
    private static final java.util.concurrent.ConcurrentHashMap cmdSteadyCount;
    private static volatile long lastReportTime;
    private static volatile long scanStartTime;
    private static volatile boolean scanning;
    private static volatile int suggestedFireCmd;
    private static volatile int suggestedFireStopCmd;
    private static volatile int suggestedScopeCmd;
    private static volatile int suggestedScopeStopCmd;

    static {
        v0 = 0;
        com.hihidev.dev.CommandScanner.scanning = v0; // static boolean
        v0 = 0L;
        com.hihidev.dev.CommandScanner.scanStartTime = v0; // static long
        v2 = new java.util.concurrent.ConcurrentHashMap();
        v2 = /* new java.util.concurrent.ConcurrentHashMap(); */ java.util.concurrent.ConcurrentHashMap.<init>(v2);
        com.hihidev.dev.CommandScanner.cmdCount = v2; // static java.util.concurrent.ConcurrentHashMap
        v2 = new java.util.concurrent.ConcurrentHashMap();
        v2 = /* new java.util.concurrent.ConcurrentHashMap(); */ java.util.concurrent.ConcurrentHashMap.<init>(v2);
        com.hihidev.dev.CommandScanner.cmdLastSeen = v2; // static java.util.concurrent.ConcurrentHashMap
        v2 = new java.util.concurrent.ConcurrentHashMap();
        v2 = /* new java.util.concurrent.ConcurrentHashMap(); */ java.util.concurrent.ConcurrentHashMap.<init>(v2);
        com.hihidev.dev.CommandScanner.cmdBurstCount = v2; // static java.util.concurrent.ConcurrentHashMap
        v2 = new java.util.concurrent.ConcurrentHashMap();
        v2 = /* new java.util.concurrent.ConcurrentHashMap(); */ java.util.concurrent.ConcurrentHashMap.<init>(v2);
        com.hihidev.dev.CommandScanner.cmdSteadyCount = v2; // static java.util.concurrent.ConcurrentHashMap
        v2 = -1;
        com.hihidev.dev.CommandScanner.suggestedFireCmd = v2; // static int
        com.hihidev.dev.CommandScanner.suggestedFireStopCmd = v2; // static int
        com.hihidev.dev.CommandScanner.suggestedScopeCmd = v2; // static int
        com.hihidev.dev.CommandScanner.suggestedScopeStopCmd = v2; // static int
        com.hihidev.dev.CommandScanner.lastReportTime = v0; // static long
        v0 = 7;
        v0 = new int[v0];
        // fill-array-data v0
        com.hihidev.dev.CommandScanner.KNOWN_CMDS = v0; // static int[]
        return;
        v0 = v0;
        v0 = v0;
        android.app.ActivityManager$MemoryInfo.availMem = v0; // static long
        android.app.ActivityManager$MemoryInfo.availMem = v0; // static long
        android.app.ActivityManager$MemoryInfo.availMem = v0; // static long
        v0 = (double) v0;
        v0 = (int) v0;
        v7 = v0 - 0;
        v7 = v0 % 0;
    }

    private void CommandScanner() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static void analyze() {
        v0 = 9;
        noxid.fox.sckit.VMPPBridge.s__V(v0);
        return;
    }

    public static void applyToFreezeController() {
        v0 = com.hihidev.dev.CommandScanner.suggestedFireCmd; // static int
        v1 = -1;
        if (v0 != v1) goto L_0018;
        v0 = "CommandScanner: Chưa có kết quả scan để";
        com.hihidev.dev.NetworkLog.state(v0);
        return;
        v0 = com.hihidev.dev.CommandScanner.suggestedFireCmd; // static int
        com.hihidev.dev.FreezeController.setScannedFireCmd(v0);
        v0 = com.hihidev.dev.CommandScanner.suggestedFireStopCmd; // static int
        com.hihidev.dev.FreezeController.setScannedFireStopCmd(v0);
        v0 = com.hihidev.dev.CommandScanner.suggestedScopeCmd; // static int
        com.hihidev.dev.FreezeController.setScannedScopeCmd(v0);
        v0 = com.hihidev.dev.CommandScanner.suggestedScopeStopCmd; // static int
        com.hihidev.dev.FreezeController.setScannedScopeStopCmd(v0);
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "CommandScanner: Đã áp dụng command mới vào FreezeCon";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // static: com.hihidev.dev.CommandScanner.getReport -> java.lang.String
        result = com.hihidev.dev.CommandScanner.getReport();
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        com.hihidev.dev.NetworkLog.state(v0);
        return;
    }

    public static java.lang.String getReport() {
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "\n========= COMMAND SCANNER REPORT =========\n";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = "������ Fire CMD    ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = com.hihidev.dev.CommandScanner.suggestedFireCmd; // static int
        v2 = "Chưa tìm th";
        v3 = -1;
        if (v1 != v3) goto L_0038;
        v1 = v2;
        goto L_0044;
        v1 = com.hihidev.dev.CommandScanner.suggestedFireCmd; // static int
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = "\n";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v4 = "������ Fire Stop CM";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v4);
        v4 = com.hihidev.dev.CommandScanner.suggestedFireStopCmd; // static int
        if (v4 != v3) goto L_0070;
        v4 = v2;
        goto L_007c;
        v4 = com.hihidev.dev.CommandScanner.suggestedFireStopCmd; // static int
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v4);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v4 = "������ Scope CMD   ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v4);
        v4 = com.hihidev.dev.CommandScanner.suggestedScopeCmd; // static int
        if (v4 != v3) goto L_00a2;
        v4 = v2;
        goto L_00ae;
        v4 = com.hihidev.dev.CommandScanner.suggestedScopeCmd; // static int
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v4);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v4 = "������ Scope Stop C";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v4);
        v4 = com.hihidev.dev.CommandScanner.suggestedScopeStopCmd; // static int
        if (v4 != v3) goto L_00d2;
        goto L_00de;
        v2 = com.hihidev.dev.CommandScanner.suggestedScopeStopCmd; // static int
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v2);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v2 = "\n--- Top C2S Commands (tổng lần gọi";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = new java.util.ArrayList();
        v3 = com.hihidev.dev.CommandScanner.cmdCount; // static java.util.concurrent.ConcurrentHashMap
        // virtual: java.util.concurrent.ConcurrentHashMap.entrySet -> java.util.Set
        result = java.util.concurrent.ConcurrentHashMap.entrySet(v3);
        v3 = result;
        v2 = /* new java.util.ArrayList(v3); */ java.util.ArrayList.<init>(v2, v3);
        v3 = com.hihidev.dev.CommandScanner$$ExternalSyntheticLambda2.INSTANCE; // static com.hihidev.dev.CommandScanner$$ExternalSyntheticLambda2
        java.util.Collections.sort(v2, v3);
        v3 = 10;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v2);
        v4 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v3, v4);
        v3 = result;
        v4 = 0;
        if (v4 >= v3) goto L_020e;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v4);
        v5 = result;
        v5 = (java.util.Map$Entry) v0;
        // interface: java.util.Map$Entry.getKey -> java.lang.Object
        result = java.util.Map$Entry.getKey(v5);
        v6 = result;
        v6 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v6);
        v6 = result;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v5);
        v7 = result;
        v7 = (java.util.concurrent.atomic.AtomicInteger) v0;
        // virtual: java.util.concurrent.atomic.AtomicInteger.get -> int
        result = java.util.concurrent.atomic.AtomicInteger.get(v7);
        v7 = result;
        v8 = com.hihidev.dev.CommandScanner.cmdBurstCount; // static java.util.concurrent.ConcurrentHashMap
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v6);
        v9 = result;
        // virtual: java.util.concurrent.ConcurrentHashMap.get -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.get(v8, v9);
        v8 = result;
        v8 = (java.util.concurrent.atomic.AtomicInteger) v0;
        v9 = com.hihidev.dev.CommandScanner.cmdSteadyCount; // static java.util.concurrent.ConcurrentHashMap
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v6);
        v10 = result;
        // virtual: java.util.concurrent.ConcurrentHashMap.get -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.get(v9, v10);
        v9 = result;
        v9 = (java.util.concurrent.atomic.AtomicInteger) v0;
        v10 = "  CMD ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v10);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v6);
        v10 = " | total=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v10);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v7);
        v10 = " | burst=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v10);
        v10 = 0;
        if (v8 != null) goto L_01d0;
        v11 = 0;
        goto L_01d8;
        // virtual: java.util.concurrent.atomic.AtomicInteger.get -> int
        result = java.util.concurrent.atomic.AtomicInteger.get(v8);
        v11 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v11);
        v11 = " | steady=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v11);
        if (v9 != null) goto L_01f2;
        goto L_01fa;
        // virtual: java.util.concurrent.atomic.AtomicInteger.get -> int
        result = java.util.concurrent.atomic.AtomicInteger.get(v9);
        v10 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v10);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v4 = v4 + 1;
        goto L_012c;
        v1 = "==========================================";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v1 = result;
        return v1;
    }

    public static int getSuggestedFireCmd() {
        v0 = com.hihidev.dev.CommandScanner.suggestedFireCmd; // static int
        return v0;
    }

    public static int getSuggestedScopeCmd() {
        v0 = com.hihidev.dev.CommandScanner.suggestedScopeCmd; // static int
        return v0;
    }

    private static boolean isKnown(int p0) {
        v5 = p0;
        v0 = com.hihidev.dev.CommandScanner.KNOWN_CMDS; // static int[]
        v1 = v0.length;
        v2 = 0;
        v3 = 0;
        if (v3 >= v1) goto L_0026;
        v4 = v0[v0];
        if (v5 != v4) goto L_001e;
        v0 = 1;
        return v0;
        v3 = v3 + 1;
        goto L_000e;
        return v2;
    }

    public static boolean isScanning() {
        v0 = com.hihidev.dev.CommandScanner.scanning; // static boolean
        return v0;
    }

    static int lambda$analyze$3(java.util.Map$Entry p0, java.util.Map$Entry p1) {
        v2 = p0;
        v3 = p1;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v3);
        v0 = result;
        v0 = (java.util.concurrent.atomic.AtomicInteger) v0;
        // virtual: java.util.concurrent.atomic.AtomicInteger.get -> int
        result = java.util.concurrent.atomic.AtomicInteger.get(v0);
        v0 = result;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v2);
        v1 = result;
        v1 = (java.util.concurrent.atomic.AtomicInteger) v0;
        // virtual: java.util.concurrent.atomic.AtomicInteger.get -> int
        result = java.util.concurrent.atomic.AtomicInteger.get(v1);
        v1 = result;
        v0 -= v1;
        return v0;
    }

    static int lambda$analyze$4(java.util.Map$Entry p0, java.util.Map$Entry p1) {
        v2 = p0;
        v3 = p1;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v3);
        v0 = result;
        v0 = (java.util.concurrent.atomic.AtomicInteger) v0;
        // virtual: java.util.concurrent.atomic.AtomicInteger.get -> int
        result = java.util.concurrent.atomic.AtomicInteger.get(v0);
        v0 = result;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v2);
        v1 = result;
        v1 = (java.util.concurrent.atomic.AtomicInteger) v0;
        // virtual: java.util.concurrent.atomic.AtomicInteger.get -> int
        result = java.util.concurrent.atomic.AtomicInteger.get(v1);
        v1 = result;
        v0 -= v1;
        return v0;
    }

    static int lambda$getReport$5(java.util.Map$Entry p0, java.util.Map$Entry p1) {
        v2 = p0;
        v3 = p1;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v3);
        v0 = result;
        v0 = (java.util.concurrent.atomic.AtomicInteger) v0;
        // virtual: java.util.concurrent.atomic.AtomicInteger.get -> int
        result = java.util.concurrent.atomic.AtomicInteger.get(v0);
        v0 = result;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v2);
        v1 = result;
        v1 = (java.util.concurrent.atomic.AtomicInteger) v0;
        // virtual: java.util.concurrent.atomic.AtomicInteger.get -> int
        result = java.util.concurrent.atomic.AtomicInteger.get(v1);
        v1 = result;
        v0 -= v1;
        return v0;
    }

    static java.util.concurrent.atomic.AtomicInteger lambda$recordCommand$0(java.lang.Integer p0) {
        v2 = p0;
        v0 = new java.util.concurrent.atomic.AtomicInteger();
        v1 = 0;
        v0 = /* new java.util.concurrent.atomic.AtomicInteger(v1); */ java.util.concurrent.atomic.AtomicInteger.<init>(v0, v1);
        return v0;
    }

    static java.util.concurrent.atomic.AtomicInteger lambda$recordCommand$1(java.lang.Integer p0) {
        v2 = p0;
        v0 = new java.util.concurrent.atomic.AtomicInteger();
        v1 = 0;
        v0 = /* new java.util.concurrent.atomic.AtomicInteger(v1); */ java.util.concurrent.atomic.AtomicInteger.<init>(v0, v1);
        return v0;
    }

    static java.util.concurrent.atomic.AtomicInteger lambda$recordCommand$2(java.lang.Integer p0) {
        v2 = p0;
        v0 = new java.util.concurrent.atomic.AtomicInteger();
        v1 = 0;
        v0 = /* new java.util.concurrent.atomic.AtomicInteger(v1); */ java.util.concurrent.atomic.AtomicInteger.<init>(v0, v1);
        return v0;
    }

    public static void recordCommand(int p0, int p1, boolean p2) {
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v0 = com.hihidev.dev.CommandScanner.scanning; // static boolean
        if (v0 != null) goto L_0016;
        return;
        if (v11 == null) goto L_001c;
        return;
        // static: com.hihidev.dev.CommandScanner.isKnown -> boolean
        result = com.hihidev.dev.CommandScanner.isKnown(v9);
        v0 = result;
        if (v0 == null) goto L_002a;
        return;
        // static: android.os.SystemClock.elapsedRealtime -> long
        result = android.os.SystemClock.elapsedRealtime();
        v0 = result;
        v2 = com.hihidev.dev.CommandScanner.cmdCount; // static java.util.concurrent.ConcurrentHashMap
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v9);
        v3 = result;
        v4 = com.hihidev.dev.CommandScanner$$ExternalSyntheticLambda3.INSTANCE; // static com.hihidev.dev.CommandScanner$$ExternalSyntheticLambda3
        // virtual: java.util.concurrent.ConcurrentHashMap.computeIfAbsent -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.computeIfAbsent(v2, v3, v4);
        v2 = result;
        v2 = (java.util.concurrent.atomic.AtomicInteger) v0;
        // virtual: java.util.concurrent.atomic.AtomicInteger.incrementAndGet -> int
        result = java.util.concurrent.atomic.AtomicInteger.incrementAndGet(v2);
        v2 = com.hihidev.dev.CommandScanner.cmdLastSeen; // static java.util.concurrent.ConcurrentHashMap
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v9);
        v3 = result;
        // virtual: java.util.concurrent.ConcurrentHashMap.get -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.get(v2, v3);
        v3 = result;
        v3 = (java.lang.Long) v0;
        if (v3 == null) goto L_00aa;
        // virtual: java.lang.Long.longValue -> long
        result = java.lang.Long.longValue(v3);
        v4 = result;
        v4 = v0 - v4;
        v6 = 500L;
        v8 = cmp-long(v4, v6);
        if (v8 >= 0) goto L_00aa;
        v4 = com.hihidev.dev.CommandScanner.cmdBurstCount; // static java.util.concurrent.ConcurrentHashMap
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v9);
        v5 = result;
        v6 = com.hihidev.dev.CommandScanner$$ExternalSyntheticLambda4.INSTANCE; // static com.hihidev.dev.CommandScanner$$ExternalSyntheticLambda4
        // virtual: java.util.concurrent.ConcurrentHashMap.computeIfAbsent -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.computeIfAbsent(v4, v5, v6);
        v4 = result;
        v4 = (java.util.concurrent.atomic.AtomicInteger) v0;
        // virtual: java.util.concurrent.atomic.AtomicInteger.incrementAndGet -> int
        result = java.util.concurrent.atomic.AtomicInteger.incrementAndGet(v4);
        if (v3 == null) goto L_00f4;
        // virtual: java.lang.Long.longValue -> long
        result = java.lang.Long.longValue(v3);
        v4 = result;
        v4 = v0 - v4;
        v6 = 80L;
        v8 = cmp-long(v4, v6);
        if (v8 < 0) goto L_00f4;
        v6 = 2000L;
        v8 = cmp-long(v4, v6);
        if (v8 > 0) goto L_00f4;
        v6 = com.hihidev.dev.CommandScanner.cmdSteadyCount; // static java.util.concurrent.ConcurrentHashMap
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v9);
        v7 = result;
        v8 = com.hihidev.dev.CommandScanner$$ExternalSyntheticLambda5.INSTANCE; // static com.hihidev.dev.CommandScanner$$ExternalSyntheticLambda5
        // virtual: java.util.concurrent.ConcurrentHashMap.computeIfAbsent -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.computeIfAbsent(v6, v7, v8);
        v6 = result;
        v6 = (java.util.concurrent.atomic.AtomicInteger) v0;
        // virtual: java.util.concurrent.atomic.AtomicInteger.incrementAndGet -> int
        result = java.util.concurrent.atomic.AtomicInteger.incrementAndGet(v6);
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v9);
        v4 = result;
        // static: java.lang.Long.valueOf -> java.lang.Long
        result = java.lang.Long.valueOf(v0, v1);
        v5 = result;
        // virtual: java.util.concurrent.ConcurrentHashMap.put -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.put(v2, v4, v5);
        v4 = com.hihidev.dev.CommandScanner.scanStartTime; // static long
        v4 = v0 - v4;
        v6 = 30000L;
        v2 = cmp-long(v4, v6);
        if (v2 < 0) goto L_0124;
        com.hihidev.dev.CommandScanner.stopScan();
        return;
    }

    public static void startScan() {
        v0 = com.hihidev.dev.CommandScanner.class;
        synchronized (v0) {
        v1 = com.hihidev.dev.CommandScanner.cmdCount; // static java.util.concurrent.ConcurrentHashMap
        java.util.concurrent.ConcurrentHashMap.clear(v1);
        v1 = com.hihidev.dev.CommandScanner.cmdLastSeen; // static java.util.concurrent.ConcurrentHashMap
        java.util.concurrent.ConcurrentHashMap.clear(v1);
        v1 = com.hihidev.dev.CommandScanner.cmdBurstCount; // static java.util.concurrent.ConcurrentHashMap
        java.util.concurrent.ConcurrentHashMap.clear(v1);
        v1 = com.hihidev.dev.CommandScanner.cmdSteadyCount; // static java.util.concurrent.ConcurrentHashMap
        java.util.concurrent.ConcurrentHashMap.clear(v1);
        v1 = -1;
        com.hihidev.dev.CommandScanner.suggestedFireCmd = v1; // static int
        com.hihidev.dev.CommandScanner.suggestedFireStopCmd = v1; // static int
        com.hihidev.dev.CommandScanner.suggestedScopeCmd = v1; // static int
        com.hihidev.dev.CommandScanner.suggestedScopeStopCmd = v1; // static int
        // static: android.os.SystemClock.elapsedRealtime -> long
        result = android.os.SystemClock.elapsedRealtime();
        v1 = result;
        com.hihidev.dev.CommandScanner.scanStartTime = v1; // static long
        v1 = 1;
        com.hihidev.dev.CommandScanner.scanning = v1; // static boolean
        v1 = "CommandScanner: BẮT ĐẦU SCAN - hãy bắn và ngắm ";
        com.hihidev.dev.NetworkLog.state(v1);
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public static void stopScan() {
        v0 = com.hihidev.dev.CommandScanner.class;
        synchronized (v0) {
        v1 = 0;
        com.hihidev.dev.CommandScanner.scanning = v1; // static boolean
        com.hihidev.dev.CommandScanner.analyze();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "CommandScanner: DỪNG SCAN ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // static: com.hihidev.dev.CommandScanner.getReport -> java.lang.String
        result = com.hihidev.dev.CommandScanner.getReport();
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        com.hihidev.dev.NetworkLog.state(v1);
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

}
