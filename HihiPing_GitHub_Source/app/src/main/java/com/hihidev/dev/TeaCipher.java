package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/TeaCipher;
public final class TeaCipher {

    // --- Static Fields ---
    private static final int DELTA;

    private void TeaCipher() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static void decryptBlock(int[] p0, byte[] p1, byte[] p2) {
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v0 = 0;
        // static: com.hihidev.dev.TeaCipher.readIntLe -> int
        result = com.hihidev.dev.TeaCipher.readIntLe(v10, v0);
        v1 = result;
        v2 = 4;
        // static: com.hihidev.dev.TeaCipher.readIntLe -> int
        result = com.hihidev.dev.TeaCipher.readIntLe(v10, v2);
        v3 = result;
        v4 = -478700656;
        v5 = 0;
        v6 = 16;
        if (v5 >= v6) goto L_0082;
        v6 = v1 << 4;
        v7 = 2;
        v7 = v0[v9];
        v6 += v7;
        v7 = v1 + v4;
        v6 ^= v7;
        v7 = v1 >>> 5;
        v8 = 3;
        v8 = v0[v9];
        v7 += v8;
        v6 ^= v7;
        v3 -= v6;
        v6 = v3 << 4;
        v7 = v0[v9];
        v6 += v7;
        v7 = v3 + v4;
        v6 ^= v7;
        v7 = v3 >>> 5;
        v8 = 1;
        v8 = v0[v9];
        v7 += v8;
        v6 ^= v7;
        v1 -= v6;
        v6 = 1640531527;
        v4 += v6;
        v5 = v5 + 1;
        goto L_0028;
        com.hihidev.dev.TeaCipher.writeIntLe(v11, v0, v1);
        com.hihidev.dev.TeaCipher.writeIntLe(v11, v2, v3);
        return;
    }

    public static byte[] decryptCbc(byte[] p0, byte[] p1) {
        v0 = 333;
        result = noxid.fox.sckit.VMPPBridge.s_LL_L(v0, p0, p1); // java.lang.Object
        v0 = result;
        v0 = (byte[]) v0;
        return v0;
    }

    private static void encryptBlock(int[] p0, byte[] p1, byte[] p2) {
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v0 = 0;
        // static: com.hihidev.dev.TeaCipher.readIntLe -> int
        result = com.hihidev.dev.TeaCipher.readIntLe(v10, v0);
        v1 = result;
        v2 = 4;
        // static: com.hihidev.dev.TeaCipher.readIntLe -> int
        result = com.hihidev.dev.TeaCipher.readIntLe(v10, v2);
        v3 = result;
        v4 = 0;
        v5 = 0;
        v6 = 16;
        if (v5 >= v6) goto L_007e;
        v6 = 1640531527;
        v4 -= v6;
        v6 = v3 << 4;
        v7 = v0[v9];
        v6 += v7;
        v7 = v3 + v4;
        v6 ^= v7;
        v7 = v3 >>> 5;
        v8 = 1;
        v8 = v0[v9];
        v7 += v8;
        v6 ^= v7;
        v1 += v6;
        v6 = v1 << 4;
        v7 = 2;
        v7 = v0[v9];
        v6 += v7;
        v7 = v1 + v4;
        v6 ^= v7;
        v7 = v1 >>> 5;
        v8 = 3;
        v8 = v0[v9];
        v7 += v8;
        v6 ^= v7;
        v3 += v6;
        v5 = v5 + 1;
        goto L_0024;
        com.hihidev.dev.TeaCipher.writeIntLe(v11, v0, v1);
        com.hihidev.dev.TeaCipher.writeIntLe(v11, v2, v3);
        return;
    }

    public static byte[] encryptCbc(byte[] p0, byte[] p1) {
        v18 = p0;
        v19 = p1;
        v0 = v18;
        v1 = v19;
        if (v0 == null) goto L_011a;
        if (v1 == null) goto L_011a;
        v2 = v1.length;
        v3 = 16;
        if (v2 >= v3) goto L_0026;
        goto L_011a;
        v2 = v0.length;
        v2 = v2 + 10;
        v3 = 8;
        v2 %= v3;
        v2 = v2 - 8;
        v2 %= v3;
        v4 = v0.length;
        v4 += v2;
        v5 = v4 + 10;
        v6 = 4;
        v7 = new int[v6];
        v8 = 0;
        if (v8 >= v6) goto L_0064;
        v9 = v8 * 4;
        // static: com.hihidev.dev.TeaCipher.readIntLe -> int
        result = com.hihidev.dev.TeaCipher.readIntLe(v1, v9);
        v9 = result;
        v0[v7] = v9;
        v8 = v8 + 1;
        goto L_0048;
        v6 = new byte[v5];
        v8 = v2 & 7;
        v8 = (byte) v8;
        v9 = 0;
        v0[v6] = v8;
        v8 = v2 + 3;
        v10 = v0.length;
        java.lang.System.arraycopy(v0, v9, v6, v8, v10);
        v8 = v4 + 3;
        java.util.Arrays.fill(v6, v8, v5, v9);
        v8 = new byte[v5];
        v10 = new byte[v3];
        v11 = new byte[v3];
        v12 = new byte[v3];
        v13 = new byte[v3];
        v14 = 0;
        if (v14 >= v5) goto L_0118;
        v15 = 0;
        if (v15 >= v3) goto L_00ca;
        v16 = v14 + v15;
        v0 = v1[v6];
        v1 = v1[v11];
        v9 = v16 ^ v17;
        v9 = (byte) v9;
        v0[v12] = v9;
        v15 = v15 + 1;
        v9 = 0;
        goto L_00a6;
        com.hihidev.dev.TeaCipher.encryptBlock(v7, v12, v13);
        v9 = 0;
        if (v9 >= v3) goto L_00f8;
        v15 = v14 + v9;
        v0 = v1[v13];
        v1 = v1[v10];
        v3 = v16 ^ v17;
        v3 = (byte) v3;
        v0[v8] = v3;
        v9 = v9 + 1;
        v3 = 8;
        goto L_00d2;
        v3 = 0;
        v9 = 8;
        java.lang.System.arraycopy(v12, v3, v10, v3, v9);
        java.lang.System.arraycopy(v8, v14, v11, v3, v9);
        v14 = v14 + 8;
        v3 = 8;
        v9 = 0;
        goto L_00a0;
        return v8;
        v2 = 0;
        return v2;
    }

    private static int readIntLe(byte[] p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = v3 + 3;
        v0 = v0[v2];
        v0 = v0 & 255;
        v0 = v0 << 24;
        v1 = v0[v2];
        v1 = v1 & 255;
        v0 |= v1;
        v1 = v3 + 1;
        v1 = v0[v2];
        v1 = v1 & 255;
        v1 = v1 << 8;
        v0 |= v1;
        v1 = v3 + 2;
        v1 = v0[v2];
        v1 = v1 & 255;
        v1 = v1 << 16;
        v0 |= v1;
        return v0;
    }

    private static void writeIntLe(byte[] p0, int p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = (byte) v4;
        v0[v2] = v0;
        v0 = v3 + 1;
        v1 = v4 >>> 8;
        v1 = (byte) v1;
        v0[v2] = v1;
        v0 = v3 + 2;
        v1 = v4 >>> 16;
        v1 = (byte) v1;
        v0[v2] = v1;
        v0 = v3 + 3;
        v1 = v4 >>> 24;
        v1 = (byte) v1;
        v0[v2] = v1;
        return;
    }

}
