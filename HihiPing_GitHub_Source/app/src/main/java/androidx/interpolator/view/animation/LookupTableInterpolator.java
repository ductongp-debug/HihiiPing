package androidx.interpolator.view.animation;

// Decompiled from: Landroidx/interpolator/view/animation/LookupTableInterpolator;
 abstract class LookupTableInterpolator implements android.view.animation.Interpolator {


    // --- Instance Fields ---
    private final float mStepSize;
    private final float[] mValues;

    protected void LookupTableInterpolator(float[] p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v2.mValues = v3; // float[]
        v0 = v3.length;
        v0 = v0 + -1;
        v0 = (float) v0;
        v1 = 1.0f; // 0x3f800000
        v1 /= v0;
        v2.mStepSize = v1; // float
        return;
    }

    public void method_27387() {
        v7 = this;
        v8 = v13;
        v0 = 1.0f; // 0x3f800000
        v1 = cmpl-float(v8, v0);
        if (v1 < 0) goto L_0016;
        return v0;
        v0 = 0;
        v1 = cmpg-float(v8, v0);
        if (v1 > 0) goto L_0022;
        return v0;
        v0 = v7.mValues; // float[]
        v1 = v0.length;
        v1 = v1 + -1;
        v1 = (float) v1;
        v1 = v1 * v8;
        v1 = (int) v1;
        v0 = v0.length;
        v0 = v0 + -2;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v1, v0);
        v0 = result;
        v1 = (float) v0;
        v2 = v7.mStepSize; // float
        v1 = v1 * v2;
        v3 = v8 - v1;
        v2 = v3 / v2;
        v4 = v7.mValues; // float[]
        v5 = v0[v4];
        v6 = v0 + 1;
        v6 = v0[v4];
        v4 = v0[v4];
        v6 -= v4;
        v6 = v6 * v2;
        v5 += v6;
        return v5;
    }

}
