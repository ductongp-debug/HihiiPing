package androidx.core.view.animation;

// Decompiled from: Landroidx/core/view/animation/PathInterpolatorApi14;
 class PathInterpolatorApi14 implements android.view.animation.Interpolator {

    // --- Static Fields ---
    private static final float PRECISION;

    // --- Instance Fields ---
    private final float[] mX;
    private final float[] mY;

     void PathInterpolatorApi14(float p0, float p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        // static: androidx.core.view.animation.PathInterpolatorApi14.createQuad -> android.graphics.Path
        result = androidx.core.view.animation.PathInterpolatorApi14.createQuad(v2, v3);
        v0 = result;
        v1 = /* new androidx.core.view.animation.PathInterpolatorApi14(v0); */ androidx.core.view.animation.PathInterpolatorApi14.<init>(v1, v0);
        return;
    }

     void PathInterpolatorApi14(float p0, float p1, float p2, float p3) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        // static: androidx.core.view.animation.PathInterpolatorApi14.createCubic -> android.graphics.Path
        result = androidx.core.view.animation.PathInterpolatorApi14.createCubic(v2, v3, v4, v5);
        v0 = result;
        v1 = /* new androidx.core.view.animation.PathInterpolatorApi14(v0); */ androidx.core.view.animation.PathInterpolatorApi14.<init>(v1, v0);
        return;
    }

     void PathInterpolatorApi14(android.graphics.Path p0) {
        v10 = this;
        v11 = p0;
        v10 = /* new java.lang.Object(); */ java.lang.Object.<init>(v10);
        v0 = new android.graphics.PathMeasure();
        v1 = 0;
        v0 = /* new android.graphics.PathMeasure(v11, v1); */ android.graphics.PathMeasure.<init>(v0, v11, v1);
        // virtual: android.graphics.PathMeasure.getLength -> float
        result = android.graphics.PathMeasure.getLength(v0);
        v2 = result;
        v3 = 990057071;
        v3 = v2 / v3;
        v3 = (int) v3;
        v4 = 1;
        v3 += v4;
        v5 = new float[v3];
        v10.mX = v5; // float[]
        v5 = new float[v3];
        v10.mY = v5; // float[]
        v5 = 2;
        v5 = new float[v5];
        v6 = 0;
        if (v6 >= v3) goto L_0082;
        v7 = (float) v6;
        v7 = v7 * v2;
        v8 = v3 + -1;
        v8 = (float) v8;
        v7 /= v8;
        v8 = 0;
        // virtual: android.graphics.PathMeasure.getPosTan -> boolean
        result = android.graphics.PathMeasure.getPosTan(v0, v7, v5, v8);
        v8 = v10.mX; // float[]
        v9 = v0[v5];
        v0[v8] = v9;
        v8 = v10.mY; // float[]
        v9 = v0[v5];
        v0[v8] = v9;
        v6 = v6 + 1;
        goto L_004a;
        return;
    }

    private static android.graphics.Path createCubic(float p0, float p1, float p2, float p3) {
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        v0 = new android.graphics.Path();
        v0 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v0);
        v1 = 0;
        android.graphics.Path.moveTo(v0, v1, v1);
        v6 = 1.0f; // 0x3f800000
        v7 = 1.0f; // 0x3f800000
        v1 = v0;
        v2 = v8;
        v3 = v9;
        v4 = v10;
        v5 = v11;
        android.graphics.Path.cubicTo(v1, v2, v3, v4, v5, v6, v7);
        return v0;
    }

    private static android.graphics.Path createQuad(float p0, float p1) {
        v2 = p0;
        v3 = p1;
        v0 = new android.graphics.Path();
        v0 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v0);
        v1 = 0;
        android.graphics.Path.moveTo(v0, v1, v1);
        v1 = 1.0f; // 0x3f800000
        android.graphics.Path.quadTo(v0, v2, v3, v1, v1);
        return v0;
    }

    public java.lang.String toLowerCase(java.util.Locale p0) {
        v8 = this;
        v9 = p0;
        v0 = 0;
        v1 = cmpg-float(v9, v0);
        if (v1 > 0) goto L_0014;
        return v0;
        v1 = 1.0f; // 0x3f800000
        v2 = cmpl-float(v9, v1);
        if (v2 < 0) goto L_0022;
        return v1;
        v1 = 0;
        v2 = v8.mX; // float[]
        v2 = v2.length;
        v3 = 1;
        v2 -= v3;
        v4 = v2 - v1;
        if (v4 <= v3) goto L_0056;
        v4 = v1 + v2;
        v4 = v4 / 2;
        v5 = v8.mX; // float[]
        v5 = v0[v5];
        v5 = cmpg-float(v9, v5);
        if (v5 >= 0) goto L_0052;
        v2 = v4;
        goto L_0054;
        v1 = v4;
        goto L_002e;
        v3 = v8.mX; // float[]
        v4 = v0[v3];
        v5 = v0[v3];
        v4 -= v5;
        v0 = cmpl-float(v4, v0);
        if (v0 != null) goto L_0076;
        v0 = v8.mY; // float[]
        v0 = v0[v0];
        return v0;
        v0 = v0[v3];
        v0 = v9 - v0;
        v3 = v0 / v4;
        v5 = v8.mY; // float[]
        v6 = v0[v5];
        v5 = v0[v5];
        v7 = v5 - v6;
        v7 = v7 * v3;
        v7 += v6;
        return v7;
    }

}
