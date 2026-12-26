package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/VerifiedEspParser;
final class VerifiedEspParser {

    // --- Static Fields ---
    private static final int MAX_DIRECT_ENTITIES;
    private static final int MAX_ENTITY_ID;

    private void VerifiedEspParser() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static float nativeToMetres(long p0) {
        v2 = v0;
        v0 = (float) v2;
        v1 = 1000.0f; // 0x447a0000
        v0 /= v1;
        return v0;
    }

    static boolean parseDamageFrame(byte[] p0) {
        v8 = p0;
        v0 = 0;
        if (v8 == null) goto L_00a8;
        v1 = v8.length;
        v2 = 20;
        if (v1 < v2) goto L_00a8;
        v1 = v8.length;
        v2 = 40;
        if (v1 > v2) goto L_00a8;
        v1 = 8;
        v2 = v0[v8];
        v2 = v2 & 255;
        v3 = 128;
        if (v2 < v3) goto L_00a8;
        v2 = 9;
        v2 = v0[v8];
        v2 = v2 & 255;
        if (v2 != v3) goto L_00a8;
        v2 = 10;
        v2 = v0[v8];
        v2 = v2 & 255;
        if (v2 != v3) goto L_00a8;
        v2 = v8.length;
        // static: com.hihidev.dev.VerifiedEspParser.readRemainingVarints -> long[]
        result = com.hihidev.dev.VerifiedEspParser.readRemainingVarints(v8, v1, v2);
        v2 = result;
        v3 = v2;
        if (v2 == null) goto L_00a8;
        v2 = v3.length;
        if (v2 != v1) goto L_00a8;
        v1 = v0[v3];
        v4 = 16777215L;
        v1 &= v4;
        v2 = (int) v1;
        v4 = 200L;
        v1 = 5;
        v6 = v0[v3];
        // static: java.lang.Math.min -> long
        result = java.lang.Math.min(v4, v5, v6, v7);
        v4 = result;
        v1 = (int) v4;
        v4 = 1;
        if (v2 < v4) goto L_00a8;
        v5 = 127;
        if (v2 > v5) goto L_00a8;
        if (v1 <= 0) goto L_00a8;
        v0 = com.hihidev.dev.EspEntityStore.INSTANCE; // static com.hihidev.dev.EspEntityStore
        com.hihidev.dev.EspEntityStore.applyDamage(v0, v2, v1);
        return v4;
        return v0;
    }

    static int parseEntityFrame(byte[] p0) {
        v0 = 1100;
        result = noxid.fox.sckit.VMPPBridge.s_L_I(v0, p0); // int
        v0 = result;
        return v0;
    }

    private static int parseFallback(byte[] p0, int p1, int p2) {
        v0 = 1107;
        result = noxid.fox.sckit.VMPPBridge.s_LII_I(v0, p0, p1, p2); // int
        v0 = result;
        return v0;
    }

    static boolean parseLocalKeyframe(byte[] p0) {
        v0 = 1111;
        result = noxid.fox.sckit.VMPPBridge.s_L_Z(v0, p0); // boolean
        v0 = result;
        return v0;
    }

    static boolean parseTeamFrame(byte[] p0) {
        v10 = p0;
        v0 = 0;
        if (v10 == null) goto L_0078;
        v1 = v10.length;
        v2 = 14;
        if (v1 < v2) goto L_0078;
        v1 = v10.length;
        v2 = 20;
        if (v1 > v2) goto L_0078;
        v1 = 8;
        v2 = v10.length;
        // static: com.hihidev.dev.VerifiedEspParser.readRemainingVarints -> long[]
        result = com.hihidev.dev.VerifiedEspParser.readRemainingVarints(v10, v1, v2);
        v1 = result;
        v2 = v1;
        if (v1 == null) goto L_0078;
        v1 = v2.length;
        v3 = 1;
        if (v1 < v3) goto L_0078;
        v1 = v2.length;
        v4 = 4;
        if (v1 > v4) goto L_0078;
        v4 = v0[v2];
        v6 = 16777215L;
        v6 &= v4;
        v1 = (int) v6;
        v6 = 24;
        v6 = v4 >>> v6;
        v8 = 255L;
        v6 &= v8;
        v7 = (int) v6;
        if (v1 < v3) goto L_0078;
        v6 = 127;
        if (v1 > v6) goto L_0078;
        v0 = com.hihidev.dev.EspEntityStore.INSTANCE; // static com.hihidev.dev.EspEntityStore
        com.hihidev.dev.EspEntityStore.updateTeam(v0, v1, v7);
        return v3;
        return v0;
    }

    private static long[] readRemainingVarints(byte[] p0, int p1, int p2) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1 = new com.hihidev.dev.VerifiedEspParser$Cursor();
        v1 = /* new com.hihidev.dev.VerifiedEspParser$Cursor(v8); */ com.hihidev.dev.VerifiedEspParser$Cursor.<init>(v1, v8);
        v2 = v1.offset; // int
        if (v2 >= v9) goto L_0052;
        // static: com.hihidev.dev.VerifiedEspParser.readVarint -> long
        result = com.hihidev.dev.VerifiedEspParser.readVarint(v7, v1, v9);
        v2 = result;
        v4 = 0L;
        v6 = cmp-long(v2, v4);
        if (v6 >= 0) goto L_0040;
        v4 = 0;
        return v4;
        // static: java.lang.Long.valueOf -> java.lang.Long
        result = java.lang.Long.valueOf(v2, v3);
        v4 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v4);
        goto L_0020;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v2 = result;
        v3 = new long[v2];
        v4 = 0;
        if (v4 >= v2) goto L_0084;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v4);
        v5 = result;
        v5 = (java.lang.Long) v0;
        // virtual: java.lang.Long.longValue -> long
        result = java.lang.Long.longValue(v5);
        v5 = result;
        v0[v3] = v5;
        v4 = v4 + 1;
        goto L_0060;
        return v3;
    }

    private static long readVarint(byte[] p0, com.hihidev.dev.VerifiedEspParser$Cursor p1, int p2) {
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

    private static boolean skipVarints(byte[] p0, com.hihidev.dev.VerifiedEspParser$Cursor p1, int p2, int p3) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        v0 = 0;
        if (v0 >= v9) goto L_0036;
        // static: com.hihidev.dev.VerifiedEspParser.readVarint -> long
        result = com.hihidev.dev.VerifiedEspParser.readVarint(v6, v7, v8);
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

    private static long zigZag(long p0) {
        v4 = v0;
        v0 = 1L;
        v0 &= v4;
        v0 = -v0;
        v2 = 1;
        v2 = v4 >>> v2;
        v0 ^= v2;
        return v0;
    }

}
