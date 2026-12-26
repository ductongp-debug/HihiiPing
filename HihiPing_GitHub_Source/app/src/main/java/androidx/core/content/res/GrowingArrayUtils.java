package androidx.core.content.res;

// Decompiled from: Landroidx/core/content/res/GrowingArrayUtils;
final class GrowingArrayUtils {

    // --- Static Fields ---
    static final boolean $assertionsDisabled;

    static {
        return;
    }

    private void GrowingArrayUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static int[] append(int[] p0, int p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = v2.length;
        if (v3 > v0) goto L_0038;
        v0 = v3 + 1;
        v1 = v2.length;
        if (v0 <= v1) goto L_0032;
        // static: androidx.core.content.res.GrowingArrayUtils.growSize -> int
        result = androidx.core.content.res.GrowingArrayUtils.growSize(v3);
        v0 = result;
        v0 = new int[v0];
        v1 = 0;
        java.lang.System.arraycopy(v2, v1, v0, v1, v3);
        v2 = v0;
        v0[v2] = v4;
        return v2;
        v0 = new java.lang.AssertionError();
        v0 = /* new java.lang.AssertionError(); */ java.lang.AssertionError.<init>(v0);
        throw v0;
    }

    public static long[] append(long[] p0, int p1, long p2) {
        v2 = p0;
        v3 = p1;
        v4 = v0;
        v0 = v2.length;
        if (v3 > v0) goto L_0038;
        v0 = v3 + 1;
        v1 = v2.length;
        if (v0 <= v1) goto L_0032;
        // static: androidx.core.content.res.GrowingArrayUtils.growSize -> int
        result = androidx.core.content.res.GrowingArrayUtils.growSize(v3);
        v0 = result;
        v0 = new long[v0];
        v1 = 0;
        java.lang.System.arraycopy(v2, v1, v0, v1, v3);
        v2 = v0;
        v0[v2] = v4;
        return v2;
        v0 = new java.lang.AssertionError();
        v0 = /* new java.lang.AssertionError(); */ java.lang.AssertionError.<init>(v0);
        throw v0;
    }

    public static java.lang.Object[] append(java.lang.Object[] p0, int p1, java.lang.Object p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = v2.length;
        if (v3 > v0) goto L_0054;
        v0 = v3 + 1;
        v1 = v2.length;
        if (v0 <= v1) goto L_004e;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v2);
        v0 = result;
        // virtual: java.lang.Class.getComponentType -> java.lang.Class
        result = java.lang.Class.getComponentType(v0);
        v0 = result;
        // static: androidx.core.content.res.GrowingArrayUtils.growSize -> int
        result = androidx.core.content.res.GrowingArrayUtils.growSize(v3);
        v1 = result;
        // static: java.lang.reflect.Array.newInstance -> java.lang.Object
        result = java.lang.reflect.Array.newInstance(v0, v1);
        v0 = result;
        v0 = (java.lang.Object[]) v0;
        v0 = (java.lang.Object[]) v0;
        v1 = 0;
        java.lang.System.arraycopy(v2, v1, v0, v1, v3);
        v2 = v0;
        v0[v2] = v4;
        return v2;
        v0 = new java.lang.AssertionError();
        v0 = /* new java.lang.AssertionError(); */ java.lang.AssertionError.<init>(v0);
        throw v0;
    }

    public static boolean[] append(boolean[] p0, int p1, boolean p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = v2.length;
        if (v3 > v0) goto L_0038;
        v0 = v3 + 1;
        v1 = v2.length;
        if (v0 <= v1) goto L_0032;
        // static: androidx.core.content.res.GrowingArrayUtils.growSize -> int
        result = androidx.core.content.res.GrowingArrayUtils.growSize(v3);
        v0 = result;
        v0 = new boolean[v0];
        v1 = 0;
        java.lang.System.arraycopy(v2, v1, v0, v1, v3);
        v2 = v0;
        v0[v2] = v4;
        return v2;
        v0 = new java.lang.AssertionError();
        v0 = /* new java.lang.AssertionError(); */ java.lang.AssertionError.<init>(v0);
        throw v0;
    }

    public static int growSize(int p0) {
        v1 = p0;
        v0 = 4;
        if (v1 > v0) goto L_0010;
        v0 = 8;
        goto L_0014;
        v0 = v1 * 2;
        return v0;
    }

    public static int[] insert(int[] p0, int p1, int p2, int p3) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v0 = v3.length;
        if (v4 > v0) goto L_005c;
        v0 = v4 + 1;
        v1 = v3.length;
        if (v0 > v1) goto L_0034;
        v0 = v5 + 1;
        v1 = v4 - v5;
        java.lang.System.arraycopy(v3, v5, v3, v0, v1);
        v0[v3] = v6;
        return v3;
        // static: androidx.core.content.res.GrowingArrayUtils.growSize -> int
        result = androidx.core.content.res.GrowingArrayUtils.growSize(v4);
        v0 = result;
        v0 = new int[v0];
        v1 = 0;
        java.lang.System.arraycopy(v3, v1, v0, v1, v5);
        v0[v0] = v6;
        v1 = v5 + 1;
        v2 = v3.length;
        v2 -= v5;
        java.lang.System.arraycopy(v3, v5, v0, v1, v2);
        return v0;
        v0 = new java.lang.AssertionError();
        v0 = /* new java.lang.AssertionError(); */ java.lang.AssertionError.<init>(v0);
        throw v0;
    }

    public static long[] insert(long[] p0, int p1, int p2, long p3) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = v0;
        v0 = v3.length;
        if (v4 > v0) goto L_005c;
        v0 = v4 + 1;
        v1 = v3.length;
        if (v0 > v1) goto L_0034;
        v0 = v5 + 1;
        v1 = v4 - v5;
        java.lang.System.arraycopy(v3, v5, v3, v0, v1);
        v0[v3] = v6;
        return v3;
        // static: androidx.core.content.res.GrowingArrayUtils.growSize -> int
        result = androidx.core.content.res.GrowingArrayUtils.growSize(v4);
        v0 = result;
        v0 = new long[v0];
        v1 = 0;
        java.lang.System.arraycopy(v3, v1, v0, v1, v5);
        v0[v0] = v6;
        v1 = v5 + 1;
        v2 = v3.length;
        v2 -= v5;
        java.lang.System.arraycopy(v3, v5, v0, v1, v2);
        return v0;
        v0 = new java.lang.AssertionError();
        v0 = /* new java.lang.AssertionError(); */ java.lang.AssertionError.<init>(v0);
        throw v0;
    }

    public static java.lang.Object[] insert(java.lang.Object[] p0, int p1, int p2, java.lang.Object p3) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v0 = v3.length;
        if (v4 > v0) goto L_0078;
        v0 = v4 + 1;
        v1 = v3.length;
        if (v0 > v1) goto L_0034;
        v0 = v5 + 1;
        v1 = v4 - v5;
        java.lang.System.arraycopy(v3, v5, v3, v0, v1);
        v0[v3] = v6;
        return v3;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v3);
        v0 = result;
        // virtual: java.lang.Class.getComponentType -> java.lang.Class
        result = java.lang.Class.getComponentType(v0);
        v0 = result;
        // static: androidx.core.content.res.GrowingArrayUtils.growSize -> int
        result = androidx.core.content.res.GrowingArrayUtils.growSize(v4);
        v1 = result;
        // static: java.lang.reflect.Array.newInstance -> java.lang.Object
        result = java.lang.reflect.Array.newInstance(v0, v1);
        v0 = result;
        v0 = (java.lang.Object[]) v0;
        v0 = (java.lang.Object[]) v0;
        v1 = 0;
        java.lang.System.arraycopy(v3, v1, v0, v1, v5);
        v0[v0] = v6;
        v1 = v5 + 1;
        v2 = v3.length;
        v2 -= v5;
        java.lang.System.arraycopy(v3, v5, v0, v1, v2);
        return v0;
        v0 = new java.lang.AssertionError();
        v0 = /* new java.lang.AssertionError(); */ java.lang.AssertionError.<init>(v0);
        throw v0;
    }

    public static boolean[] insert(boolean[] p0, int p1, int p2, boolean p3) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v0 = v3.length;
        if (v4 > v0) goto L_005c;
        v0 = v4 + 1;
        v1 = v3.length;
        if (v0 > v1) goto L_0034;
        v0 = v5 + 1;
        v1 = v4 - v5;
        java.lang.System.arraycopy(v3, v5, v3, v0, v1);
        v0[v3] = v6;
        return v3;
        // static: androidx.core.content.res.GrowingArrayUtils.growSize -> int
        result = androidx.core.content.res.GrowingArrayUtils.growSize(v4);
        v0 = result;
        v0 = new boolean[v0];
        v1 = 0;
        java.lang.System.arraycopy(v3, v1, v0, v1, v5);
        v0[v0] = v6;
        v1 = v5 + 1;
        v2 = v3.length;
        v2 -= v5;
        java.lang.System.arraycopy(v3, v5, v0, v1, v2);
        return v0;
        v0 = new java.lang.AssertionError();
        v0 = /* new java.lang.AssertionError(); */ java.lang.AssertionError.<init>(v0);
        throw v0;
    }

}
