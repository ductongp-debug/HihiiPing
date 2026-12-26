package com.google.android.material.math;

// Decompiled from: Lcom/google/android/material/math/MathUtils;
public final class MathUtils {

    // --- Static Fields ---
    public static final float DEFAULT_EPSILON;

    private void MathUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static float dist(float p0, float p1, float p2, float p3) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        v0 = v8 - v6;
        v1 = v9 - v7;
        v2 = (double) v0;
        v4 = (double) v1;
        // static: java.lang.Math.hypot -> double
        result = java.lang.Math.hypot(v2, v3, v4, v5);
        v2 = result;
        v2 = (float) v2;
        return v2;
    }

    public static float distanceToFurthestCorner(float p0, float p1, float p2, float p3, float p4, float p5) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v8 = p4;
        v9 = p5;
        // static: com.google.android.material.math.MathUtils.dist -> float
        result = com.google.android.material.math.MathUtils.dist(v4, v5, v6, v7);
        v0 = result;
        // static: com.google.android.material.math.MathUtils.dist -> float
        result = com.google.android.material.math.MathUtils.dist(v4, v5, v8, v7);
        v1 = result;
        // static: com.google.android.material.math.MathUtils.dist -> float
        result = com.google.android.material.math.MathUtils.dist(v4, v5, v8, v9);
        v2 = result;
        // static: com.google.android.material.math.MathUtils.dist -> float
        result = com.google.android.material.math.MathUtils.dist(v4, v5, v6, v9);
        v3 = result;
        // static: com.google.android.material.math.MathUtils.max -> float
        result = com.google.android.material.math.MathUtils.max(v0, v1, v2, v3);
        v0 = result;
        return v0;
    }

    public static boolean geq(float p0, float p1, float p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = v1 + v3;
        v0 = cmpl-float(v0, v2);
        if (v0 < 0) goto L_001e;
        v0 = 1;
        goto L_0020;
        v0 = 0;
        return v0;
    }

    public static float lerp(float p0, float p1, float p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = 1.0f; // 0x3f800000
        v0 -= v4;
        v0 = v0 * v2;
        v1 = v4 * v3;
        v0 += v1;
        return v0;
    }

    private static float max(float p0, float p1, float p2, float p3) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v0 = cmpl-float(v1, v2);
        if (v0 <= 0) goto L_002e;
        v0 = cmpl-float(v1, v3);
        if (v0 <= 0) goto L_002e;
        v0 = cmpl-float(v1, v4);
        if (v0 <= 0) goto L_002e;
        v0 = v1;
        goto L_0054;
        v0 = cmpl-float(v2, v3);
        if (v0 <= 0) goto L_0044;
        v0 = cmpl-float(v2, v4);
        if (v0 <= 0) goto L_0044;
        v0 = v2;
        goto L_0054;
        v0 = cmpl-float(v3, v4);
        if (v0 <= 0) goto L_0052;
        v0 = v3;
        goto L_0054;
        v0 = v4;
        return v0;
    }

}
