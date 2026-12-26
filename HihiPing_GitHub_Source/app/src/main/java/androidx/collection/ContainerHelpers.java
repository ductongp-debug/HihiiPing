package androidx.collection;

// Decompiled from: Landroidx/collection/ContainerHelpers;
 class ContainerHelpers {

    // --- Static Fields ---
    static final int[] EMPTY_INTS;
    static final long[] EMPTY_LONGS;
    static final java.lang.Object[] EMPTY_OBJECTS;

    static {
        v0 = 0;
        v1 = new int[v0];
        androidx.collection.ContainerHelpers.EMPTY_INTS = v1; // static int[]
        v1 = new long[v0];
        androidx.collection.ContainerHelpers.EMPTY_LONGS = v1; // static long[]
        v0 = new java.lang.Object[v0];
        androidx.collection.ContainerHelpers.EMPTY_OBJECTS = v0; // static java.lang.Object[]
        return;
    }

    private void ContainerHelpers() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    static int binarySearch(int[] p0, int p1, int p2) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v0 = 0;
        v1 = v5 + -1;
        if (v0 > v1) goto L_0038;
        v2 = v0 + v1;
        v2 = v2 >>> 1;
        v3 = v0[v4];
        if (v3 >= v6) goto L_002c;
        v0 = v2 + 1;
        goto L_0034;
        if (v3 <= v6) goto L_0036;
        v1 = v2 + -1;
        goto L_0012;
        return v2;
        v2 = ~v0;
        return v2;
    }

    static int binarySearch(long[] p0, int p1, long p2) {
        v6 = p0;
        v7 = p1;
        v8 = v0;
        v0 = 0;
        v1 = v7 + -1;
        if (v0 > v1) goto L_0040;
        v2 = v0 + v1;
        v2 = v2 >>> 1;
        v3 = v0[v6];
        v5 = cmp-long(v3, v8);
        if (v5 >= 0) goto L_0030;
        v0 = v2 + 1;
        goto L_003c;
        v5 = cmp-long(v3, v8);
        if (v5 <= 0) goto L_003e;
        v1 = v2 + -1;
        goto L_0012;
        return v2;
        v2 = ~v0;
        return v2;
    }

    public static boolean equal(java.lang.Object p0, java.lang.Object p1) {
        v1 = p0;
        v2 = p1;
        if (v1 == v2) goto L_0022;
        if (v1 == null) goto L_001e;
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v1, v2);
        v0 = result;
        if (v0 == null) goto L_001e;
        goto L_0022;
        v0 = 0;
        goto L_0024;
        v0 = 1;
        return v0;
    }

    public static int idealByteArraySize(int p0) {
        v3 = p0;
        v0 = 4;
        v1 = 32;
        if (v0 >= v1) goto L_002a;
        v1 = 1;
        v2 = v1 << v0;
        v2 = v2 + -12;
        if (v3 > v2) goto L_0024;
        v1 <<= v0;
        v1 = v1 + -12;
        return v1;
        v0 = v0 + 1;
        goto L_0006;
        return v3;
    }

    public static int idealIntArraySize(int p0) {
        v1 = p0;
        v0 = v1 * 4;
        // static: androidx.collection.ContainerHelpers.idealByteArraySize -> int
        result = androidx.collection.ContainerHelpers.idealByteArraySize(v0);
        v0 = result;
        v0 = v0 / 4;
        return v0;
    }

    public static int idealLongArraySize(int p0) {
        v1 = p0;
        v0 = v1 * 8;
        // static: androidx.collection.ContainerHelpers.idealByteArraySize -> int
        result = androidx.collection.ContainerHelpers.idealByteArraySize(v0);
        v0 = result;
        v0 = v0 / 8;
        return v0;
    }

}
