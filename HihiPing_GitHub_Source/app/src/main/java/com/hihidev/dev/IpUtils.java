package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/IpUtils;
public final class IpUtils {


    private void IpUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static int addressSum(java.lang.String p0) {
        v3 = p0;
        v0 = "\\.";
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v3, v0);
        v0 = result;
        v1 = 0;
        v1 = v0[v0];
        // static: java.lang.Integer.parseInt -> int
        result = java.lang.Integer.parseInt(v1);
        v1 = result;
        v1 = v1 << 8;
        v2 = 1;
        v2 = v0[v0];
        // static: java.lang.Integer.parseInt -> int
        result = java.lang.Integer.parseInt(v2);
        v2 = result;
        v1 += v2;
        v2 = 2;
        v2 = v0[v0];
        // static: java.lang.Integer.parseInt -> int
        result = java.lang.Integer.parseInt(v2);
        v2 = result;
        v2 = v2 << 8;
        v1 += v2;
        v2 = 3;
        v2 = v0[v0];
        // static: java.lang.Integer.parseInt -> int
        result = java.lang.Integer.parseInt(v2);
        v2 = result;
        v1 += v2;
        return v1;
    }

    public static int checksum(byte[] p0, int p1, int p2, long p3) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = v0;
        v0 = v7 + v8;
        v1 = v7 + 1;
        if (v1 < v0) goto L_006c;
        v1 = v8 & 1;
        if (v1 == null) goto L_003a;
        v1 = v0 + -1;
        v1 = v0[v6];
        v1 = v1 & 255;
        v1 = v1 << 8;
        v1 = (long) v1;
        v9 += v1;
        v1 = 16;
        v1 = v9 >>> v1;
        v3 = 0L;
        v5 = cmp-long(v1, v3);
        if (v5 != null) goto L_005c;
        v3 = (int) v9;
        v3 = ~v3;
        v4 = 65535;
        v3 &= v4;
        return v3;
        v3 = 65535L;
        v3 &= v9;
        v9 = v3 + v1;
        goto L_003a;
        v2 = v0[v6];
        v2 = v2 & 255;
        v3 = v0[v6];
        v3 = v3 & 255;
        v3 = v3 << 8;
        v2 |= v3;
        v2 = (long) v2;
        v9 += v2;
        v7 = v7 + 2;
        goto L_0014;
    }

    public static int pseudoHeaderSum(java.lang.String p0, java.lang.String p1, int p2, int p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        // static: com.hihidev.dev.IpUtils.addressSum -> int
        result = com.hihidev.dev.IpUtils.addressSum(v2);
        v0 = result;
        // static: com.hihidev.dev.IpUtils.addressSum -> int
        result = com.hihidev.dev.IpUtils.addressSum(v3);
        v1 = result;
        v0 += v1;
        v0 += v4;
        v0 += v5;
        return v0;
    }

    public static java.lang.String readIpv4(byte[] p0, int p1) {
        v3 = p0;
        v4 = p1;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = v0[v3];
        v1 = v1 & 255;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ".";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v2 = v4 + 1;
        v2 = v0[v3];
        v2 = v2 & 255;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v2 = v4 + 2;
        v2 = v0[v3];
        v2 = v2 & 255;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v4 + 3;
        v1 = v0[v3];
        v1 = v1 & 255;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        return v0;
    }

    public static long readUnsignedInt(byte[] p0, int p1) {
        v5 = p0;
        v6 = p1;
        v0 = v6 + 3;
        v0 = v0[v5];
        v0 = (long) v0;
        v2 = 255L;
        v0 &= v2;
        v2 = v0[v5];
        v2 = v2 & 255;
        v2 = (long) v2;
        v4 = 24;
        v2 <<= v4;
        v0 |= v2;
        v2 = v6 + 1;
        v2 = v0[v5];
        v2 = v2 & 255;
        v2 = (long) v2;
        v4 = 16;
        v2 <<= v4;
        v0 |= v2;
        v2 = v6 + 2;
        v2 = v0[v5];
        v2 = v2 & 255;
        v2 = (long) v2;
        v4 = 8;
        v2 <<= v4;
        v0 |= v2;
        return v0;
    }

    public static int readUnsignedShort(byte[] p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = v3 + 1;
        v0 = v0[v2];
        v0 = v0 & 255;
        v1 = v0[v2];
        v1 = v1 & 255;
        v1 = v1 << 8;
        v0 |= v1;
        return v0;
    }

    public static void writeInt(byte[] p0, int p1, long p2) {
        v3 = p0;
        v4 = p1;
        v5 = v0;
        v0 = 24;
        v0 = v5 >>> v0;
        v1 = (int) v0;
        v0 = (byte) v1;
        v0[v3] = v0;
        v0 = v4 + 1;
        v1 = 16;
        v1 = v5 >>> v1;
        v2 = (int) v1;
        v1 = (byte) v2;
        v0[v3] = v1;
        v0 = v4 + 2;
        v1 = 8;
        v1 = v5 >>> v1;
        v2 = (int) v1;
        v1 = (byte) v2;
        v0[v3] = v1;
        v0 = v4 + 3;
        v1 = (int) v5;
        v1 = (byte) v1;
        v0[v3] = v1;
        return;
    }

    public static void writeIpv4(byte[] p0, int p1, java.lang.String p2) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v0 = "\\.";
        // virtual: java.lang.String.split -> java.lang.String[]
        result = java.lang.String.split(v8, v0);
        v0 = result;
        v1 = v0.length;
        v2 = 4;
        if (v1 != v2) goto L_0066;
        v1 = 0;
        if (v1 >= v2) goto L_0064;
        v3 = v0[v0];
        // static: java.lang.Integer.parseInt -> int
        result = java.lang.Integer.parseInt(v3);
        v3 = result;
        if (v3 < 0) goto L_0052;
        v4 = 255;
        if (v3 > v4) goto L_0052;
        v4 = v7 + v1;
        v5 = (byte) v3;
        v0[v6] = v5;
        v1 = v1 + 1;
        goto L_0024;
        v2 = new java.lang.IllegalArgumentException();
        v4 = "IPv4 không hợp";
        v2 = /* new java.lang.IllegalArgumentException(v4); */ java.lang.IllegalArgumentException.<init>(v2, v4);
        throw v2;
        return;
        v1 = new java.lang.IllegalArgumentException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "IPv4 không hợp l";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
    }

    public static void writeShort(byte[] p0, int p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = v4 >>> 8;
        v0 = (byte) v0;
        v0[v2] = v0;
        v0 = v3 + 1;
        v1 = (byte) v4;
        v0[v2] = v1;
        return;
    }

}
