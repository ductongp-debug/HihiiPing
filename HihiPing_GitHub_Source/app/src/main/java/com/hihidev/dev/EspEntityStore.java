package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/EspEntityStore;
public final class EspEntityStore {

    // --- Static Fields ---
    private static final long ENTITY_TTL_MS;
    public static final com.hihidev.dev.EspEntityStore INSTANCE;
    private static final long LOCAL_TTL_MS;

    // --- Instance Fields ---
    private volatile float directionX;
    private volatile float directionY;
    private volatile float directionZ;
    private final java.util.concurrent.ConcurrentHashMap entities;
    private volatile com.hihidev.dev.EspEntityStore$Entity localPlayer;
    private volatile float yawRadians;

    static {
        v0 = new com.hihidev.dev.EspEntityStore();
        v0 = /* new com.hihidev.dev.EspEntityStore(); */ com.hihidev.dev.EspEntityStore.<init>(v0);
        com.hihidev.dev.EspEntityStore.INSTANCE = v0; // static com.hihidev.dev.EspEntityStore
        return;
    }

    private void EspEntityStore() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new java.util.concurrent.ConcurrentHashMap();
        v0 = /* new java.util.concurrent.ConcurrentHashMap(); */ java.util.concurrent.ConcurrentHashMap.<init>(v0);
        v1.entities = v0; // java.util.concurrent.ConcurrentHashMap
        v0 = nanf; // 0x7fc00000
        v1.yawRadians = v0; // float
        v1.directionX = v0; // float
        v1.directionY = v0; // float
        v1.directionZ = v0; // float
        return;
    }

    public static com.hihidev.dev.EspEntityStore$Snapshot fromNativeSnapshot(float[] p0) {
        v0 = 136;
        result = noxid.fox.sckit.VMPPBridge.s_L_L(v0, p0); // java.lang.Object
        v0 = result;
        v0 = (com.hihidev.dev.EspEntityStore$Snapshot) v0;
        return v0;
    }

    private static float horizontalDistance(float p0, float p1, float p2, float p3) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v0 = v6 - v4;
        v0 = (double) v0;
        v2 = v7 - v5;
        v2 = (double) v2;
        // static: java.lang.Math.hypot -> double
        result = java.lang.Math.hypot(v0, v1, v2, v3);
        v0 = result;
        v0 = (float) v0;
        return v0;
    }

    static com.hihidev.dev.EspEntityStore$Entity lambda$applyDamage$3(int p0, java.lang.Integer p1, com.hihidev.dev.EspEntityStore$Entity p2) {
        v20 = p0;
        v21 = p1;
        v22 = p2;
        v0 = v22;
        v1 = v0.health; // int
        v2 = 200;
        v3 = v20;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v2, v3);
        v4 = result;
        v1 -= v4;
        v4 = 0;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v4, v1);
        v1 = result;
        if (v1 != null) goto L_0036;
        v4 = 1;
        v19 = new com.hihidev.dev.EspEntityStore$Entity();
        v6 = v0.id; // int
        v7 = v0.x; // float
        v8 = v0.y; // float
        v9 = v0.z; // float
        v10 = v0.vx; // float
        v11 = v0.vy; // float
        v12 = v0.vz; // float
        v13 = v0.updatedAt; // long
        v15 = v0.name; // java.lang.String
        if (v4 == null) goto L_006a;
        v16 = 200;
        goto L_006e;
        v16 = v1;
        v2 = v0.team; // int
        v5 = v19;
        v17 = v2;
        v18 = v4;
        com.hihidev.dev.EspEntityStore$Entity.<init>(v5, v6, v7, v8, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18);
        return v3;
    }

    static com.hihidev.dev.EspEntityStore$Entity lambda$updateEntity$4(long p0, int p1, float p2, float p3, float p4, java.lang.Integer p5, com.hihidev.dev.EspEntityStore$Entity p6) {
        v14 = v1;
        v32 = p1;
        v33 = p2;
        v34 = p3;
        v35 = p4;
        v36 = p5;
        v37 = p6;
        v14 = v33;
        v15 = v35;
        v13 = v37;
        if (v13 == null) goto L_01f8;
        v0 = v13.updatedAt; // long
        v0 = v30 - v0;
        v2 = 1000L;
        v4 = cmp-long(v0, v2);
        if (v4 <= 0) goto L_0046;
        v15 = v13;
        goto L_01fa;
        v0 = v13.x; // float
        v1 = v13.z; // float
        // static: com.hihidev.dev.EspEntityStore.horizontalDistance -> float
        result = com.hihidev.dev.EspEntityStore.horizontalDistance(v0, v1, v14, v15);
        v0 = result;
        v1 = 12.0f; // 0x41400000
        v0 = cmpl-float(v0, v1);
        if (v0 <= 0) goto L_00a6;
        v16 = new com.hihidev.dev.EspEntityStore$Entity();
        v5 = 0;
        v6 = 0;
        v7 = 0;
        v10 = v13.name; // java.lang.String
        v11 = v13.health; // int
        v12 = v13.team; // int
        v8 = v13.dead; // boolean
        v0 = v16;
        v1 = v32;
        v2 = v33;
        v3 = v34;
        v4 = v35;
        v17 = v8;
        v8 = v0;
        v15 = v13;
        v13 = v17;
        com.hihidev.dev.EspEntityStore$Entity.<init>(v0, v1, v2, v3, v4, v5, v6, v7, v8, v9, v10, v11, v12, v13);
        return v0;
        v15 = v13;
        v0 = 8L;
        v2 = v15.updatedAt; // long
        v2 = v30 - v2;
        // static: java.lang.Math.max -> long
        result = java.lang.Math.max(v0, v1, v2, v3);
        v12 = result;
        v0 = (float) v12;
        v1 = 1000.0f; // 0x447a0000
        v16 = v0 / v1;
        v0 = 80L;
        v2 = 1.0f; // 0x3f800000
        v3 = cmp-long(v12, v0);
        if (v3 >= 0) goto L_00e0;
        v0 = 1061662228;
        goto L_00e4;
        v0 = 1.0f; // 0x3f800000
        v17 = v0;
        v18 = v2 - v17;
        v0 = v15.x; // float
        v0 = v14 - v0;
        v0 = v0 / v16;
        v0 = v0 * v17;
        v1 = v15.vx; // float
        v1 = v1 * v18;
        v11 = v0 + v1;
        v0 = v15.y; // float
        v0 = v34 - v0;
        v0 = v0 / v16;
        v0 = v0 * v17;
        v1 = v15.vy; // float
        v1 = v1 * v18;
        v0 += v1;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v0);
        v1 = result;
        v2 = 8.0f; // 0x41000000
        v1 = cmpl-float(v1, v2);
        if (v1 <= 0) goto L_0138;
        v0 = 0;
        v19 = v0;
        v0 = v15.z; // float
        v0 = v35 - v0;
        v0 = v0 / v16;
        v0 = v0 * v17;
        v1 = v15.vz; // float
        v1 = v1 * v18;
        v10 = v0 + v1;
        v0 = (double) v11;
        v2 = (double) v10;
        // static: java.lang.Math.hypot -> double
        result = java.lang.Math.hypot(v0, v1, v2, v3);
        v0 = result;
        v2 = 4626322717216342016L;
        v4 = cmpl-double(v0, v2);
        if (v4 <= 0) goto L_0180;
        v0 = 0;
        v1 = 0;
        v20 = v0;
        v21 = v1;
        goto L_018c;
        v1 = v10;
        v0 = v11;
        v20 = v0;
        v21 = v1;
        v22 = new com.hihidev.dev.EspEntityStore$Entity();
        v8 = v15.name; // java.lang.String
        v9 = v15.health; // int
        v7 = v15.team; // int
        v6 = v15.dead; // boolean
        v0 = v22;
        v1 = v32;
        v2 = v33;
        v3 = v34;
        v4 = v35;
        v5 = v20;
        v23 = v6;
        v6 = v19;
        v24 = v7;
        v7 = v21;
        v25 = v8;
        v26 = v9;
        v8 = v0;
        v27 = v10;
        v10 = v25;
        v25 = v11;
        v11 = v26;
        v12 = v1;
        v12 = v24;
        v13 = v23;
        com.hihidev.dev.EspEntityStore$Entity.<init>(v0, v1, v2, v3, v4, v5, v6, v7, v8, v9, v10, v11, v12, v13);
        return v6;
        v15 = v13;
        v16 = new com.hihidev.dev.EspEntityStore$Entity();
        v5 = 0;
        v6 = 0;
        v7 = 0;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "E";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v13 = v32;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v13);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v10 = result;
        v11 = 200;
        v12 = 0;
        v17 = 0;
        v0 = v16;
        v1 = v32;
        v2 = v33;
        v3 = v34;
        v4 = v35;
        v8 = v0;
        v13 = v17;
        com.hihidev.dev.EspEntityStore$Entity.<init>(v0, v1, v2, v3, v4, v5, v6, v7, v8, v9, v10, v11, v12, v13);
        return v0;
    }

    static boolean lambda$updateLocal$0(float p0, float p1, java.util.Map$Entry p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v4);
        v0 = result;
        v0 = (com.hihidev.dev.EspEntityStore$Entity) v0;
        v0 = v0.x; // float
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v4);
        v1 = result;
        v1 = (com.hihidev.dev.EspEntityStore$Entity) v0;
        v1 = v1.z; // float
        // static: com.hihidev.dev.EspEntityStore.horizontalDistance -> float
        result = com.hihidev.dev.EspEntityStore.horizontalDistance(v0, v1, v2, v3);
        v0 = result;
        v1 = 1051931443;
        v0 = cmpg-float(v0, v1);
        if (v0 >= 0) goto L_0048;
        v0 = 1;
        goto L_004a;
        v0 = 0;
        return v0;
    }

    static com.hihidev.dev.EspEntityStore$Entity lambda$updateName$1(java.lang.String p0, java.lang.Integer p1, com.hihidev.dev.EspEntityStore$Entity p2) {
        v16 = p0;
        v17 = p1;
        v18 = p2;
        v0 = v18;
        v15 = new com.hihidev.dev.EspEntityStore$Entity();
        v2 = v0.id; // int
        v3 = v0.x; // float
        v4 = v0.y; // float
        v5 = v0.z; // float
        v6 = v0.vx; // float
        v7 = v0.vy; // float
        v8 = v0.vz; // float
        v9 = v0.updatedAt; // long
        v12 = v0.health; // int
        v13 = v0.team; // int
        v14 = v0.dead; // boolean
        v1 = v15;
        v11 = v16;
        com.hihidev.dev.EspEntityStore$Entity.<init>(v1, v2, v3, v4, v5, v6, v7, v8, v9, v10, v11, v12, v13, v14);
        return v15;
    }

    static com.hihidev.dev.EspEntityStore$Entity lambda$updateTeam$2(int p0, java.lang.Integer p1, com.hihidev.dev.EspEntityStore$Entity p2) {
        v16 = p0;
        v17 = p1;
        v18 = p2;
        v0 = v18;
        v15 = new com.hihidev.dev.EspEntityStore$Entity();
        v2 = v0.id; // int
        v3 = v0.x; // float
        v4 = v0.y; // float
        v5 = v0.z; // float
        v6 = v0.vx; // float
        v7 = v0.vy; // float
        v8 = v0.vz; // float
        v9 = v0.updatedAt; // long
        v11 = v0.name; // java.lang.String
        v12 = v0.health; // int
        v14 = v0.dead; // boolean
        v1 = v15;
        v13 = v16;
        com.hihidev.dev.EspEntityStore$Entity.<init>(v1, v2, v3, v4, v5, v6, v7, v8, v9, v10, v11, v12, v13, v14);
        return v15;
    }

    private static float normalizeAngle(float p0) {
        v6 = p0;
        v0 = (double) v6;
        v2 = 4614256656552045848L;
        v4 = 1086918619;
        v5 = cmpl-double(v0, v2);
        if (v5 <= 0) goto L_0024;
        v6 -= v4;
        goto L_0004;
        v0 = (double) v6;
        v2 = -4609115380302729960L;
        v5 = cmpg-double(v0, v2);
        if (v5 >= 0) goto L_003e;
        v6 += v4;
        goto L_0024;
        return v6;
    }

    private static boolean validPosition(float p0, float p1, float p2) {
        v5 = p0;
        v6 = p1;
        v7 = p2;
        // static: com.hihidev.dev.EspEntityStore$$ExternalSyntheticBackport0.m -> boolean
        result = com.hihidev.dev.EspEntityStore$$ExternalSyntheticBackport0.m(v5);
        v0 = result;
        if (v0 == null) goto L_0090;
        // static: com.hihidev.dev.EspEntityStore$$ExternalSyntheticBackport0.m -> boolean
        result = com.hihidev.dev.EspEntityStore$$ExternalSyntheticBackport0.m(v6);
        v0 = result;
        if (v0 == null) goto L_0090;
        // static: com.hihidev.dev.EspEntityStore$$ExternalSyntheticBackport0.m -> boolean
        result = com.hihidev.dev.EspEntityStore$$ExternalSyntheticBackport0.m(v7);
        v0 = result;
        if (v0 == null) goto L_0090;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v5);
        v0 = result;
        v1 = 8000.0f; // 0x45fa0000
        v0 = cmpg-float(v0, v1);
        if (v0 > 0) goto L_0090;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v7);
        v0 = result;
        v0 = cmpg-float(v0, v1);
        if (v0 > 0) goto L_0090;
        v0 = -50.0f; // 0xc2480000
        v0 = cmpl-float(v6, v0);
        if (v0 < 0) goto L_0090;
        v0 = 500.0f; // 0x43fa0000
        v0 = cmpg-float(v6, v0);
        if (v0 > 0) goto L_0090;
        v0 = (double) v5;
        v2 = (double) v7;
        // static: java.lang.Math.hypot -> double
        result = java.lang.Math.hypot(v0, v1, v2, v3);
        v0 = result;
        v2 = 4599075939470750515L;
        v4 = cmpl-double(v0, v2);
        if (v4 < 0) goto L_0090;
        v0 = 1;
        goto L_0092;
        v0 = 0;
        return v0;
    }

    public void method_43446() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        if (v4 <= 0) goto L_0036;
        if (v5 > 0) goto L_0018;
        goto L_0036;
        v0 = v3.entities; // java.util.concurrent.ConcurrentHashMap
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v4);
        v1 = result;
        v2 = new com.hihidev.dev.EspEntityStore$1();
        v2 = /* new com.hihidev.dev.EspEntityStore$1(v3, v5); */ com.hihidev.dev.EspEntityStore$1.<init>(v2, v3, v5);
        // virtual: java.util.concurrent.ConcurrentHashMap.computeIfPresent -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.computeIfPresent(v0, v1, v2);
        return;
        return;
    }

    public void method_43447() {
        v3 = this;
        v0 = 3;
        v0 = new float[v0];
        v1 = v3.directionX; // float
        v2 = 0;
        v0[v0] = v1;
        v1 = v3.directionY; // float
        v2 = 1;
        v0[v0] = v1;
        v1 = v3.directionZ; // float
        v2 = 2;
        v0[v0] = v1;
        return v0;
    }

    public void method_43448() {
        v1 = this;
        // virtual: com.hihidev.dev.EspEntityStore.snapshot -> com.hihidev.dev.EspEntityStore$Snapshot
        result = com.hihidev.dev.EspEntityStore.snapshot(v1);
        v0 = result;
        v0 = v0.entities; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v0 = result;
        return v0;
    }

    public void method_43456() {
        v2 = this;
        v0 = v2.localPlayer; // com.hihidev.dev.EspEntityStore$Entity
        if (v0 != null) goto L_0010;
        v1 = -1;
        return v1;
        v1 = v0.id; // int
        return v1;
    }

    public void method_43458() {
        v1 = this;
        v0 = v1.entities; // java.util.concurrent.ConcurrentHashMap
        java.util.concurrent.ConcurrentHashMap.clear(v0);
        v0 = 0;
        v1.localPlayer = v0; // com.hihidev.dev.EspEntityStore$Entity
        v0 = nanf; // 0x7fc00000
        v1.yawRadians = v0; // float
        v1.directionX = v0; // float
        v1.directionY = v0; // float
        v1.directionZ = v0; // float
        com.hihidev.dev.NativeBridge.clearEntitiesSafe();
        return;
    }

    public void method_43459() {
        v12 = this;
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v0 = result;
        v2 = new java.util.ArrayList();
        v2 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v2);
        v3 = v12.entities; // java.util.concurrent.ConcurrentHashMap
        // virtual: java.util.concurrent.ConcurrentHashMap.entrySet -> java.util.Set
        result = java.util.concurrent.ConcurrentHashMap.entrySet(v3);
        v3 = result;
        // interface: java.util.Set.iterator -> java.util.Iterator
        result = java.util.Set.iterator(v3);
        v3 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v3);
        v4 = result;
        if (v4 == null) goto L_008a;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v3);
        v4 = result;
        v4 = (java.util.Map$Entry) v0;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v4);
        v5 = result;
        v5 = (com.hihidev.dev.EspEntityStore$Entity) v0;
        v6 = v5.updatedAt; // long
        v6 = v0 - v6;
        v8 = 2000L;
        v10 = cmp-long(v6, v8);
        if (v10 <= 0) goto L_0078;
        v6 = v12.entities; // java.util.concurrent.ConcurrentHashMap
        // interface: java.util.Map$Entry.getKey -> java.lang.Object
        result = java.util.Map$Entry.getKey(v4);
        v7 = result;
        // virtual: java.util.concurrent.ConcurrentHashMap.remove -> boolean
        result = java.util.concurrent.ConcurrentHashMap.remove(v6, v7, v5);
        goto L_0086;
        // virtual: com.hihidev.dev.EspEntityStore$Entity.predict -> com.hihidev.dev.EspEntityStore$Entity
        result = com.hihidev.dev.EspEntityStore$Entity.predict(v5, v0, v1);
        v6 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v6);
        goto L_002a;
        v3 = v12.localPlayer; // com.hihidev.dev.EspEntityStore$Entity
        if (v3 == null) goto L_00ae;
        v4 = v3.updatedAt; // long
        v4 = v0 - v4;
        v6 = 30000L;
        v8 = cmp-long(v4, v6);
        if (v8 <= 0) goto L_00ae;
        v3 = 0;
        v10 = v3;
        goto L_00b0;
        v10 = v3;
        v11 = new com.hihidev.dev.EspEntityStore$Snapshot();
        if (v10 == null) goto L_00c4;
        // virtual: com.hihidev.dev.EspEntityStore$Entity.predict -> com.hihidev.dev.EspEntityStore$Entity
        result = com.hihidev.dev.EspEntityStore$Entity.predict(v10, v0, v1);
        v3 = result;
        goto L_00c6;
        v3 = 0;
        v4 = v3;
        v6 = v12.yawRadians; // float
        v7 = v12.directionX; // float
        v8 = v12.directionY; // float
        v9 = v12.directionZ; // float
        v3 = v11;
        v5 = v2;
        com.hihidev.dev.EspEntityStore$Snapshot.<init>(v3, v4, v5, v6, v7, v8, v9);
        return v11;
    }

    public void method_43460() {
        v9 = this;
        v10 = v17;
        v11 = v18;
        v12 = v19;
        v0 = v10 * v10;
        v1 = v11 * v11;
        v0 += v1;
        v1 = v12 * v12;
        v0 += v1;
        v0 = (double) v0;
        // static: java.lang.Math.sqrt -> double
        result = java.lang.Math.sqrt(v0, v1);
        v0 = result;
        v0 = (float) v0;
        // static: com.hihidev.dev.EspEntityStore$$ExternalSyntheticBackport0.m -> boolean
        result = com.hihidev.dev.EspEntityStore$$ExternalSyntheticBackport0.m(v0);
        v1 = result;
        if (v1 == null) goto L_00b0;
        v1 = 953267991;
        v1 = cmpg-float(v0, v1);
        if (v1 >= 0) goto L_004a;
        goto L_00b0;
        v1 = v10 / v0;
        v9.directionX = v1; // float
        v1 = v11 / v0;
        v9.directionY = v1; // float
        v1 = v12 / v0;
        v9.directionZ = v1; // float
        v1 = v9.directionX; // float
        v1 = (double) v1;
        v3 = v9.directionZ; // float
        v3 = (double) v3;
        // static: java.lang.Math.atan2 -> double
        result = java.lang.Math.atan2(v1, v2, v3, v4);
        v1 = result;
        v1 = (float) v1;
        // static: com.hihidev.dev.EspEntityStore.normalizeAngle -> float
        result = com.hihidev.dev.EspEntityStore.normalizeAngle(v1);
        v1 = result;
        v9.yawRadians = v1; // float
        v1 = v9.localPlayer; // com.hihidev.dev.EspEntityStore$Entity
        if (v1 == null) goto L_00ae;
        v2 = v1.id; // int
        v3 = v1.x; // float
        v4 = v1.y; // float
        v5 = v1.z; // float
        v6 = v9.directionX; // float
        v7 = v9.directionY; // float
        v8 = v9.directionZ; // float
        com.hihidev.dev.NativeBridge.updateLocalEntitySafe(v2, v3, v4, v5, v6, v7, v8);
        return;
        return;
    }

    public void method_43461() {
        v17 = this;
        v18 = v26;
        v19 = v27;
        v20 = v28;
        v21 = v29;
        v8 = v17;
        v9 = v18;
        if (v9 <= 0) goto L_0120;
        v0 = 64;
        if (v9 > v0) goto L_0120;
        result = com.hihidev.dev.EspEntityStore.validPosition(v19, v20, v21); // boolean
        v0 = result;
        if (v0 != null) goto L_0040;
        v11 = v19;
        v12 = v21;
        goto L_0128;
        v10 = v8.localPlayer; // com.hihidev.dev.EspEntityStore$Entity
        if (v10 == null) goto L_007a;
        v0 = v10.x; // float
        v1 = v10.z; // float
        v11 = v19;
        v12 = v21;
        // static: com.hihidev.dev.EspEntityStore.horizontalDistance -> float
        result = com.hihidev.dev.EspEntityStore.horizontalDistance(v0, v1, v11, v12);
        v0 = result;
        v1 = 1051931443;
        v0 = cmpl-float(v0, v1);
        if (v0 < 0) goto L_0072;
        goto L_0082;
        v16 = v10;
        goto L_011e;
        v11 = v19;
        v12 = v21;
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v13 = result;
        v15 = v8.entities; // java.util.concurrent.ConcurrentHashMap
        result = java.lang.Integer.valueOf(v18); // java.lang.Integer
        v7 = result;
        v6 = new com.hihidev.dev.EspEntityStore$2();
        v0 = v6;
        v1 = v17;
        v2 = v13;
        v4 = v18;
        v5 = v19;
        v9 = v6;
        v6 = v20;
        v16 = v10;
        v10 = v7;
        v7 = v21;
        com.hihidev.dev.EspEntityStore$2.<init>(v0, v1, v2, v3, v4, v5, v6, v7);
        // virtual: java.util.concurrent.ConcurrentHashMap.compute -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.compute(v15, v10, v9);
        v0 = v8.entities; // java.util.concurrent.ConcurrentHashMap
        result = java.lang.Integer.valueOf(v18); // java.lang.Integer
        v1 = result;
        // virtual: java.util.concurrent.ConcurrentHashMap.get -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.get(v0, v1);
        v0 = result;
        v6 = v0;
        v6 = (com.hihidev.dev.EspEntityStore$Entity) v0;
        if (v6 == null) goto L_00ee;
        v0 = v6.health; // int
        v4 = v0;
        goto L_00f6;
        v0 = 200;
        v4 = 200;
        if (v6 == null) goto L_0104;
        v0 = v6.team; // int
        v5 = v0;
        goto L_0108;
        v0 = 0;
        v5 = 0;
        v0 = v18;
        v1 = v19;
        v2 = v20;
        v3 = v21;
        com.hihidev.dev.NativeBridge.updateTargetEntitySafe(v0, v1, v2, v3, v4, v5);
        return;
        v11 = v19;
        v12 = v21;
        return;
    }

    public void method_43462() {
        v25 = this;
        v26 = v34;
        v27 = v35;
        v28 = v36;
        v29 = v37;
        v0 = v25;
        v15 = v27;
        v14 = v29;
        result = com.hihidev.dev.EspEntityStore.validPosition(v27, v28, v29); // boolean
        v1 = result;
        if (v1 == null) goto L_0178;
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v16 = result;
        v13 = v0.localPlayer; // com.hihidev.dev.EspEntityStore$Entity
        if (v13 == null) goto L_00c2;
        v1 = v13.updatedAt; // long
        v1 = v16 - v1;
        v3 = v13.x; // float
        v4 = v13.z; // float
        // static: com.hihidev.dev.EspEntityStore.horizontalDistance -> float
        result = com.hihidev.dev.EspEntityStore.horizontalDistance(v3, v4, v15, v14);
        v3 = result;
        v4 = 0L;
        v6 = cmp-long(v1, v4);
        if (v6 <= 0) goto L_00ac;
        v4 = 600L;
        v6 = cmp-long(v1, v4);
        if (v6 > 0) goto L_00ac;
        v4 = 8.0f; // 0x41000000
        v4 = cmpl-float(v3, v4);
        if (v4 <= 0) goto L_007c;
        goto L_00ac;
        v4 = (float) v1;
        v5 = 1000.0f; // 0x447a0000
        v4 /= v5;
        v5 = v13.x; // float
        v5 = v15 - v5;
        v5 /= v4;
        v6 = v13.y; // float
        v6 = v28 - v6;
        v6 /= v4;
        v7 = v13.z; // float
        v7 = v14 - v7;
        v7 /= v4;
        v8 = v7;
        v9 = v5;
        v10 = v6;
        goto L_00b2;
        v9 = 0;
        v10 = 0;
        v8 = 0;
        v18 = v8;
        v19 = v9;
        v20 = v10;
        goto L_00d4;
        v9 = 0;
        v10 = 0;
        v8 = 0;
        v18 = v8;
        v19 = v9;
        v20 = v10;
        v12 = new com.hihidev.dev.EspEntityStore$Entity();
        v21 = 200;
        v22 = 0;
        v23 = 0;
        v11 = "YOU";
        v1 = v12;
        v2 = v26;
        v3 = v27;
        v4 = v28;
        v5 = v29;
        v6 = v19;
        v7 = v20;
        v8 = v18;
        v9 = v0;
        v24 = v12;
        v12 = v21;
        v21 = v13;
        v13 = v22;
        v15 = v14;
        v14 = v23;
        com.hihidev.dev.EspEntityStore$Entity.<init>(v1, v2, v3, v4, v5, v6, v7, v8, v9, v10, v11, v12, v13, v14);
        v1 = v24;
        v0.localPlayer = v1; // com.hihidev.dev.EspEntityStore$Entity
        v5 = v0.directionX; // float
        v6 = v0.directionY; // float
        v7 = v0.directionZ; // float
        v1 = v26;
        v2 = v27;
        v3 = v28;
        v4 = v29;
        com.hihidev.dev.NativeBridge.updateLocalEntitySafe(v1, v2, v3, v4, v5, v6, v7);
        v1 = v0.entities; // java.util.concurrent.ConcurrentHashMap
        // virtual: java.util.concurrent.ConcurrentHashMap.entrySet -> java.util.Set
        result = java.util.concurrent.ConcurrentHashMap.entrySet(v1);
        v1 = result;
        v2 = new com.hihidev.dev.EspEntityStore$3();
        v3 = v27;
        v4 = v15;
        v2 = /* new com.hihidev.dev.EspEntityStore$3(v0, v3, v4); */ com.hihidev.dev.EspEntityStore$3.<init>(v2, v0, v3, v4);
        // interface: java.util.Set.removeIf -> boolean
        result = java.util.Set.removeIf(v1, v2);
        goto L_017c;
        v4 = v14;
        v3 = v15;
        return;
    }

    public void method_43463() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        if (v4 <= 0) goto L_0042;
        if (v5 == null) goto L_0042;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v5);
        v0 = result;
        if (v0 != null) goto L_0024;
        goto L_0042;
        v0 = v3.entities; // java.util.concurrent.ConcurrentHashMap
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v4);
        v1 = result;
        v2 = new com.hihidev.dev.EspEntityStore$4();
        v2 = /* new com.hihidev.dev.EspEntityStore$4(v3, v5); */ com.hihidev.dev.EspEntityStore$4.<init>(v2, v3, v5);
        // virtual: java.util.concurrent.ConcurrentHashMap.computeIfPresent -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.computeIfPresent(v0, v1, v2);
        return;
        return;
    }

    public void method_43464() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        if (v4 > 0) goto L_0012;
        return;
        v0 = v3.entities; // java.util.concurrent.ConcurrentHashMap
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v4);
        v1 = result;
        v2 = new com.hihidev.dev.EspEntityStore$5();
        v2 = /* new com.hihidev.dev.EspEntityStore$5(v3, v5); */ com.hihidev.dev.EspEntityStore$5.<init>(v2, v3, v5);
        // virtual: java.util.concurrent.ConcurrentHashMap.computeIfPresent -> java.lang.Object
        result = java.util.concurrent.ConcurrentHashMap.computeIfPresent(v0, v1, v2);
        return;
    }

    public void method_43465() {
        v1 = this;
        v2 = v7;
        // static: com.hihidev.dev.EspEntityStore$$ExternalSyntheticBackport0.m -> boolean
        result = com.hihidev.dev.EspEntityStore$$ExternalSyntheticBackport0.m(v2);
        v0 = result;
        if (v0 == null) goto L_0020;
        // static: com.hihidev.dev.EspEntityStore.normalizeAngle -> float
        result = com.hihidev.dev.EspEntityStore.normalizeAngle(v2);
        v0 = result;
        v1.yawRadians = v0; // float
        return;
    }

}
