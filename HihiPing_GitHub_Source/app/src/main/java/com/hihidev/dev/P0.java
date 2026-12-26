package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/P0;
public final class P0 {


    private void P0() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static long enc(long p0) {
        v4 = v0;
        v0 = 1;
        v0 = v4 << v0;
        v2 = 63;
        v2 = v4 >> v2;
        v0 ^= v2;
        return v0;
    }

    public static long[] magnet(long p0, long p1, long p2, long p3, long p4, float p5, float p6) {
        v2 = v2;
        v4 = v2;
        v6 = v2;
        v8 = v2;
        v10 = v2;
        v44 = p5;
        v45 = p6;
        v0 = v0;
        v2 = v0;
        v4 = v44;
        v5 = v45;
        v6 = (double) v4;
        v8 = (double) v4;
        v6 = v6 * v8;
        v8 = (double) v5;
        v10 = (double) v5;
        v8 = v8 * v10;
        v6 += v8;
        // static: java.lang.Double.isNaN -> boolean
        result = java.lang.Double.isNaN(v6, v7);
        v8 = result;
        if (v8 != null) goto L_0186;
        // static: java.lang.Double.isInfinite -> boolean
        result = java.lang.Double.isInfinite(v6, v7);
        v8 = result;
        if (v8 != null) goto L_0186;
        v10 = 4562254508917369340L;
        v8 = cmpg-double(v6, v10);
        if (v8 >= 0) goto L_0070;
        v6 = v1;
        goto L_018a;
        result = com.hihidev.dev.P0.zz(v34, v35); // long
        v10 = result;
        v10 = (double) v10;
        result = com.hihidev.dev.P0.zz(v38, v39); // long
        v12 = result;
        v12 = (double) v12;
        v14 = (double) v0;
        v14 = v10 - v14;
        v0 = v1;
        v9 = (double) v2;
        v9 = v12 - v9;
        v18 = v14 * v14;
        v20 = v9 * v9;
        v18 = v18 + v20;
        result = java.lang.Math.sqrt(v18, v19); // double
        v18 = result;
        v20 = 4647503709213818880L;
        v11 = cmpg-double(v18, v20);
        if (v11 >= 0) goto L_00be;
        v8 = 0;
        return v8;
        // static: java.lang.Math.sqrt -> double
        result = java.lang.Math.sqrt(v6, v7);
        v20 = result;
        v6 = v1;
        v6 = (double) v0;
        v0 = (double) v4;
        v0 = v0 / v20;
        v0 = v0 * v18;
        v6 += v0;
        v0 = (double) v5;
        v0 = v0 / v20;
        v0 = v0 * v18;
        v4 = (double) v2;
        v0 += v4;
        v4 = v6 - v16;
        v24 = v0 - v12;
        v26 = v4 * v4;
        v28 = v24 * v24;
        v26 = v26 + v28;
        result = java.lang.Math.sqrt(v26, v27); // double
        v26 = result;
        v28 = 4665518107723300864L;
        v8 = cmpl-double(v26, v28);
        if (v8 <= 0) goto L_0130;
        v30 = v24 * v28;
        v30 = v30 / v26;
        v0 = v30 + v12;
        v28 = v28 * v4;
        v28 = v28 / v26;
        v28 = v28 + v16;
        goto L_0134;
        v12 = v1;
        v8 = 3;
        v8 = new long[v8];
        v11 = 0;
        result = java.lang.Math.round(v28, v29); // long
        v30 = result;
        result = com.hihidev.dev.P0.enc(v30, v31); // long
        v30 = result;
        v1[v8] = v14;
        v11 = 1;
        result = com.hihidev.dev.P0.zz(v36, v37); // long
        v30 = result;
        v32 = 660L;
        v30 = v30 + v32;
        result = com.hihidev.dev.P0.enc(v30, v31); // long
        v30 = result;
        v1[v8] = v14;
        v11 = 2;
        // static: java.lang.Math.round -> long
        result = java.lang.Math.round(v0, v1);
        v30 = result;
        result = com.hihidev.dev.P0.enc(v30, v31); // long
        v30 = result;
        v1[v8] = v14;
        return v8;
        v6 = v1;
        v0 = 0;
        return v0;
    }

    public static long[] read(byte[] p0, int p1) {
        v9 = p0;
        v10 = p1;
        v0 = 0;
        if (v9 == null) goto L_0086;
        if (v10 < 0) goto L_0086;
        v1 = v9.length;
        if (v10 < v1) goto L_001c;
        goto L_0086;
        v1 = 0L;
        v3 = 0;
        v4 = 10;
        if (v3 >= v4) goto L_0084;
        v4 = v9.length;
        if (v10 >= v4) goto L_0084;
        v4 = v10 + 1;
        v5 = v0[v9];
        v5 = v5 & 255;
        v6 = 9;
        if (v3 != v6) goto L_004e;
        v6 = v5 & 254;
        if (v6 == null) goto L_004e;
        return v0;
        v6 = v5 & 127;
        v6 = (long) v6;
        v8 = v3 * 7;
        v6 <<= v8;
        v1 |= v6;
        v6 = v5 & 128;
        if (v6 != null) goto L_007a;
        v0 = 2;
        v0 = new long[v0];
        v6 = 0;
        v0[v0] = v1;
        v6 = (long) v4;
        v8 = 1;
        v0[v0] = v6;
        return v0;
        v3 = v3 + 1;
        v10 = v4;
        goto L_0022;
        return v0;
        return v0;
    }

    public static byte[] replace(byte[] p0, int p1, int p2, long p3, long p4, long p5) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = v0;
        v9 = v0;
        v11 = v0;
        if (v4 == null) goto L_0086;
        if (v5 < 0) goto L_0086;
        if (v6 < v5) goto L_0086;
        v0 = v4.length;
        if (v6 <= v0) goto L_002e;
        goto L_0086;
        // static: com.hihidev.dev.P0.size -> int
        result = com.hihidev.dev.P0.size(v7, v8);
        v0 = result;
        // static: com.hihidev.dev.P0.size -> int
        result = com.hihidev.dev.P0.size(v9, v10);
        v1 = result;
        v0 += v1;
        // static: com.hihidev.dev.P0.size -> int
        result = com.hihidev.dev.P0.size(v11, v12);
        v1 = result;
        v0 += v1;
        v1 = v4.length;
        v2 = v6 - v5;
        v1 -= v2;
        v1 += v0;
        v1 = new byte[v1];
        v2 = 0;
        java.lang.System.arraycopy(v4, v2, v1, v2, v5);
        v2 = v5;
        // static: com.hihidev.dev.P0.writeVarint -> int
        result = com.hihidev.dev.P0.writeVarint(v1, v2, v7, v8);
        v2 = result;
        // static: com.hihidev.dev.P0.writeVarint -> int
        result = com.hihidev.dev.P0.writeVarint(v1, v2, v9, v10);
        v2 = result;
        // static: com.hihidev.dev.P0.writeVarint -> int
        result = com.hihidev.dev.P0.writeVarint(v1, v2, v11, v12);
        v2 = result;
        v3 = v4.length;
        v3 -= v6;
        java.lang.System.arraycopy(v4, v6, v1, v2, v3);
        return v1;
        v0 = 0;
        return v0;
    }

    public static int size(long p0) {
        v6 = v0;
        v0 = 1;
        v1 = -128L;
        v1 &= v6;
        v3 = 0L;
        v5 = cmp-long(v1, v3);
        if (v5 == null) goto L_0024;
        v0 = v0 + 1;
        v1 = 7;
        v6 >>>= v1;
        goto L_0006;
        return v0;
    }

    public static int writeVarint(byte[] p0, int p1, long p2) {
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
        v0 = (int) v7;
        v0 = (byte) v0;
        v0[v5] = v0;
        v0 = v6 + 1;
        return v0;
    }

    public static long zz(long p0) {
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
