package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/MocoMarkManager;
public final class MocoMarkManager {

    // --- Static Fields ---
    private static final byte[] CRC_TABLE;
    private static final java.lang.Object LOCK;
    private static volatile boolean clearPending;
    private static volatile boolean enabled;
    private static final java.util.LinkedHashSet entities;
    private static volatile long lastInjection;
    private static volatile long lastSkipLog;
    private static volatile long localPlayerId;
    private static final java.util.Map names;

    static {
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        com.hihidev.dev.MocoMarkManager.LOCK = v0; // static java.lang.Object
        v0 = new java.util.LinkedHashSet();
        v0 = /* new java.util.LinkedHashSet(); */ java.util.LinkedHashSet.<init>(v0);
        com.hihidev.dev.MocoMarkManager.entities = v0; // static java.util.LinkedHashSet
        v0 = new java.util.concurrent.ConcurrentHashMap();
        v0 = /* new java.util.concurrent.ConcurrentHashMap(); */ java.util.concurrent.ConcurrentHashMap.<init>(v0);
        com.hihidev.dev.MocoMarkManager.names = v0; // static java.util.Map
        // static: com.hihidev.dev.MocoMarkManager.buildCrcTable -> byte[]
        result = com.hihidev.dev.MocoMarkManager.buildCrcTable();
        v0 = result;
        com.hihidev.dev.MocoMarkManager.CRC_TABLE = v0; // static byte[]
        return;
    }

    private void MocoMarkManager() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static byte[] buildCrcTable() {
        v0 = 256;
        v0 = new byte[v0];
        // fill-array-data v0
        return v0;
        v0 = v0;
        v11 = 1;
        // filled-new-array java.lang.Object(v8, v4)
        v5.field_25964 = v3; // Object
        v7 = ~v7;
        v16 = 147211412819673088L;
        if (v52 <= 0) goto L_4c8a;
        v5[v67] = v8;
        Unknown.method_28263(v15154, v15155, v15156, v15157, v15158, v15159, v15160, v15161, v15162, v15163, v15164, v15165, v15166, v15167, v15168, v15169, v15170, v15171, v15172, v15173, v15174, v15175, v15176, v15177, v15178, v15179, v15180, v15181, v15182, v15183, v15184, v15185, v15186, v15187, v15188, v15189, v15190, v15191, v15192, v15193, v15194, v15195, v15196, v15197, v15198, v15199, v15200, v15201, v15202, v15203, v15204, v15205, v15206, v15207, v15208, v15209, v15210, v15211, v15212, v15213, v15214, v15215, v15216, v15217, v15218, v15219, v15220, v15221, v15222, v15223, v15224, v15225, v15226, v15227, v15228, v15229, v15230, v15231, v15232, v15233, v15234, v15235, v15236, v15237, v15238, v15239, v15240, v15241, v15242, v15243, v15244, v15245, v15246, v15247, v15248, v15249, v15250, v15251, v15252, v15253, v15254, v15255, v15256, v15257, v15258, v15259, v15260, v15261, v15262, v15263, v15264, v15265, v15266, v15267, v15268, v15269, v15270, v15271, v15272, v15273, v15274, v15275, v15276, v15277);
        v9 = (v2 instanceof java.lang.Object) ? 1 : 0;
        v13 = v0;
        // op_0x7a
        Unknown.field_22366 = v97; // static Object
        v4[v43] = v5;
        if (v48 != null) goto L_0c68;
        synchronized (v4) {
        v106 = Unknown.field_30833; // static Object
        v14 = v4[v85];
        v109 = Unknown.field_32630; // static Object
        // op_0x40
        v11 = v5.view; // android.view.View
        // op_0x3e
        v1 = v4890;
        v4 = -v7;
        com.google.android.material.internal.NavigationSubMenu.onItemsChanged(v11, v4, v2, v4, v6);
        if (v12 >= v3) goto L_5cbe;
        return v8;
        v24406 = v19780;
        Unknown.method_26976(v14, v1, v7, v1, v11);
        v5 = result;
        if (v51 < 0) goto L_42d4;
        v4[v93] = v6;
        Unknown.field_28793 = v98; // static Object
        v14 = v0;
        v28 = 1.4477308241112041e-13f; // 0x2a230000
        v56 = cmp-long(v65, v72);
        v10 = v5.field_27749; // Object
        result = android.animation.Animator.getDuration(v4635, v4636, v4637, v4638, v4639, v4640, v4641, v4642, v4643, v4644, v4645, v4646, v4647, v4648, v4649, v4650, v4651, v4652, v4653, v4654, v4655, v4656, v4657, v4658, v4659, v4660, v4661, v4662, v4663, v4664, v4665, v4666, v4667, v4668, v4669, v4670, v4671, v4672, v4673, v4674, v4675, v4676, v4677, v4678, v4679, v4680, v4681, v4682, v4683, v4684, v4685, v4686, v4687, v4688, v4689, v4690, v4691, v4692, v4693, v4694, v4695, v4696, v4697, v4698, v4699, v4700, v4701, v4702, v4703, v4704, v4705, v4706, v4707, v4708, v4709, v4710, v4711, v4712, v4713, v4714, v4715, v4716, v4717, v4718, v4719, v4720, v4721, v4722, v4723, v4724, v4725, v4726, v4727, v4728, v4729, v4730, v4731, v4732, v4733, v4734, v4735, v4736, v4737, v4738, v4739, v4740, v4741, v4742, v4743, v4744, v4745, v4746, v4747, v4748, v4749, v4750, v4751, v4752, v4753, v4754, v4755, v4756, v4757, v4758, v4759, v4760); // long
        v36 = cmpl-float(v63, v54);
        v1 = v5.ButtonBarLayout; // int[]
        v5 = ~v7;
        // virtual: androidx.appcompat.widget.AlertDialogLayout.hasDividerBeforeChildAt -> boolean
        result = androidx.appcompat.widget.AlertDialogLayout.hasDividerBeforeChildAt(v2, v0, v11, v0, v7);
        if (v13 < v3) goto L_5f00;
        // op_0x73
        v104 = Unknown.field_24151; // static Object
        v12 = v4[v59];
        goto L_2d00;
        v4 = exception;
        Unknown.field_29048 = v99; // static Object
        v4[v92] = v7;
        v43 = new java.lang.Object();
        v15 = v0;
        if (v14 <= v3) goto L_10dc;
        v26 = 25709;
        v6 = -v7;
        v0 = v4[v91];
        if (v53 > 0) goto L_4f44;
        v17 = 6435766353494541066L;
        // op_0x42
        v30 = 976423941L;
        v8 = v2.length;
        v5.MenuItem_android_title = v6; // int
        v2 = -v7;
        androidx.appcompat.R$styleable.Toolbar_logoDescription = v96; // static int
        v21 = java.lang.Object.class;
        if (v49 == null) goto L_9f9a;
        v13 = v5.field_27490; // Object
        // direct: android.accessibilityservice.AccessibilityServiceInfo.getDescription -> java.lang.String
        result = android.accessibilityservice.AccessibilityServiceInfo.getDescription(v1, v0, v0, v0, v9);
    }

    public static java.util.List buildPackets(java.lang.String p0) {
        v0 = 872;
        result = noxid.fox.sckit.VMPPBridge.s_L_L(v0, p0); // java.lang.Object
        v0 = result;
        v0 = (java.util.List) v0;
        return v0;
    }

    static byte[] crcTable() {
        v0 = com.hihidev.dev.MocoMarkManager.CRC_TABLE; // static byte[]
        return v0;
    }

    public static void handleGameCommand(int p0, byte[] p1, boolean p2) {
        v0 = 341;
        noxid.fox.sckit.VMPPBridge.s_ILZ_V(v0, p0, p1, p2);
        return;
    }

    private static boolean isEntityId(long p0) {
        v11 = v0;
        v0 = 0;
        v1 = 0L;
        v3 = cmp-long(v11, v1);
        if (v3 <= 0) goto L_0070;
        v3 = 2147483647L;
        v5 = cmp-long(v11, v3);
        if (v5 <= 0) goto L_0024;
        goto L_0070;
        v3 = 255L;
        v5 = v11 & v3;
        v6 = (int) v5;
        v5 = 24;
        v7 = v11 >>> v5;
        v3 &= v7;
        v4 = (int) v3;
        v3 = 1;
        if (v6 < v3) goto L_006e;
        v5 = 81;
        if (v6 >= v5) goto L_006e;
        if (v4 < v3) goto L_006e;
        v5 = 128;
        if (v4 >= v5) goto L_006e;
        v5 = 8;
        v7 = v11 >>> v5;
        v9 = 65535L;
        v7 &= v9;
        v5 = cmp-long(v7, v1);
        if (v5 != null) goto L_006e;
        v0 = 1;
        return v0;
        return v0;
    }

    private static com.hihidev.dev.Pair readVarint(byte[] p0, int p1) {
        v8 = p0;
        v9 = p1;
        v0 = 0L;
        v2 = 0;
        v3 = v8.length;
        if (v9 >= v3) goto L_005c;
        v3 = 63;
        if (v2 > v3) goto L_005c;
        v3 = v9 + 1;
        v4 = v0[v8];
        v5 = v4 & 127;
        v5 = (long) v5;
        v5 <<= v2;
        v0 |= v5;
        v5 = v4 & -128;
        if (v5 != null) goto L_0052;
        v5 = new com.hihidev.dev.Pair();
        // static: java.lang.Long.valueOf -> java.lang.Long
        result = java.lang.Long.valueOf(v0, v1);
        v6 = result;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v3);
        v7 = result;
        v5 = /* new com.hihidev.dev.Pair(v6, v7); */ com.hihidev.dev.Pair.<init>(v5, v6, v7);
        return v5;
        v2 = v2 + 7;
        v9 = v3;
        goto L_000e;
        v3 = 0;
        return v3;
    }

    private static void registerName(byte[] p0, int p1) {
        v10 = p0;
        v11 = p1;
        v0 = 0;
        v1 = 0;
        if (v1 >= v11) goto L_0036;
        // static: com.hihidev.dev.MocoMarkManager.readVarint -> com.hihidev.dev.Pair
        result = com.hihidev.dev.MocoMarkManager.readVarint(v10, v0);
        v2 = result;
        if (v2 != null) goto L_001e;
        return;
        v3 = v2.second; // java.lang.Object
        v3 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v3);
        v0 = result;
        v1 = v1 + 1;
        goto L_000c;
        // static: com.hihidev.dev.MocoMarkManager.readVarint -> com.hihidev.dev.Pair
        result = com.hihidev.dev.MocoMarkManager.readVarint(v10, v0);
        v1 = result;
        if (v1 == null) goto L_0134;
        v2 = v1.second; // java.lang.Object
        v2 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v2);
        v2 = result;
        // static: com.hihidev.dev.MocoMarkManager.readVarint -> com.hihidev.dev.Pair
        result = com.hihidev.dev.MocoMarkManager.readVarint(v10, v2);
        v2 = result;
        v3 = v2;
        if (v2 == null) goto L_0134;
        v2 = v3.first; // java.lang.Object
        v2 = (java.lang.Long) v0;
        // virtual: java.lang.Long.longValue -> long
        result = java.lang.Long.longValue(v2);
        v4 = result;
        v2 = 1;
        v4 >>>= v2;
        v6 = v3.first; // java.lang.Object
        v6 = (java.lang.Long) v0;
        // virtual: java.lang.Long.longValue -> long
        result = java.lang.Long.longValue(v6);
        v6 = result;
        v8 = 1L;
        v6 &= v8;
        v6 = -v6;
        v4 ^= v6;
        v5 = (int) v4;
        v4 = v5;
        if (v5 <= 0) goto L_0134;
        v5 = 64;
        if (v4 > v5) goto L_0134;
        v5 = v3.second; // java.lang.Object
        v5 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v5);
        v5 = result;
        v5 += v4;
        v6 = v10.length;
        if (v5 > v6) goto L_0134;
        v5 = new java.lang.String();
        v6 = v3.second; // java.lang.Object
        v6 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v6);
        v6 = result;
        v7 = java.nio.charset.StandardCharsets.UTF_8; // static java.nio.charset.Charset
        v5 = /* new java.lang.String(v10, v6, v4, v7); */ java.lang.String.<init>(v5, v10, v6, v4, v7);
        // virtual: java.lang.String.trim -> java.lang.String
        result = java.lang.String.trim(v5);
        v5 = result;
        v6 = v1.first; // java.lang.Object
        v6 = (java.lang.Long) v0;
        // virtual: java.lang.Long.longValue -> long
        result = java.lang.Long.longValue(v6);
        v6 = result;
        v8 = 16777215L;
        v6 &= v8;
        v7 = (int) v6;
        if (v7 < v2) goto L_0132;
        v2 = 127;
        if (v7 > v2) goto L_0132;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v5);
        v2 = result;
        if (v2 != null) goto L_0112;
        goto L_0132;
        v2 = com.hihidev.dev.MocoMarkManager.names; // static java.util.Map
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v7);
        v6 = result;
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v2, v6, v5);
        v2 = com.hihidev.dev.EspEntityStore.INSTANCE; // static com.hihidev.dev.EspEntityStore
        com.hihidev.dev.EspEntityStore.updateName(v2, v7, v5);
        goto L_0134;
        return;
        return;
    }

    public static void reset() {
        v0 = com.hihidev.dev.MocoMarkManager.LOCK; // static java.lang.Object
        synchronized (v0) {
        v1 = com.hihidev.dev.MocoMarkManager.entities; // static java.util.LinkedHashSet
        java.util.LinkedHashSet.clear(v1);
        v1 = com.hihidev.dev.MocoMarkManager.names; // static java.util.Map
        java.util.Map.clear(v1);
        } // end synchronized v0
        v0 = 0L;
        com.hihidev.dev.MocoMarkManager.localPlayerId = v0; // static long
        com.hihidev.dev.MocoMarkManager.lastInjection = v0; // static long
        com.hihidev.dev.MocoMarkManager.lastSkipLog = v0; // static long
        v0 = 0;
        com.hihidev.dev.MocoMarkManager.clearPending = v0; // static boolean
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public static void setEnabled(boolean p0) {
        v2 = p0;
        v0 = com.hihidev.dev.MocoMarkManager.enabled; // static boolean
        if (v0 == null) goto L_0016;
        if (v2 != null) goto L_0016;
        v0 = 1;
        com.hihidev.dev.MocoMarkManager.clearPending = v0; // static boolean
        com.hihidev.dev.MocoMarkManager.enabled = v2; // static boolean
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "Moco enabled=";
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

    private static void skip(java.lang.String p0) {
        v7 = p0;
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v0 = result;
        v2 = com.hihidev.dev.MocoMarkManager.lastSkipLog; // static long
        v2 = v0 - v2;
        v4 = 2000L;
        v6 = cmp-long(v2, v4);
        if (v6 < 0) goto L_004e;
        com.hihidev.dev.MocoMarkManager.lastSkipLog = v0; // static long
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Moco skip ";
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

    private static int writeVarint(byte[] p0, int p1, long p2) {
        v5 = p0;
        v6 = p1;
        v7 = v0;
        v0 = -128L;
        v0 &= v7;
        v2 = 0L;
        v4 = cmp-long(v0, v2);
        if (v4 == null) goto L_003e;
        v0 = 127L;
        v0 &= v7;
        v2 = 128L;
        v0 |= v2;
        v1 = (int) v0;
        v0 = (byte) v1;
        v0[v5] = v0;
        v0 = 7;
        v7 >>>= v0;
        v6 = v6 + 1;
        goto L_000c;
        v0 = v6 + 1;
        v1 = (int) v7;
        v1 = (byte) v1;
        v0[v5] = v1;
        return v0;
    }

}
