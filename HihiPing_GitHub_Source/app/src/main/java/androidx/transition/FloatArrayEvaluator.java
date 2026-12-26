package androidx.transition;

// Decompiled from: Landroidx/transition/FloatArrayEvaluator;
 class FloatArrayEvaluator implements android.animation.TypeEvaluator {


    // --- Instance Fields ---
    private float[] mArray;

     void FloatArrayEvaluator(float[] p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mArray = v1; // float[]
        return;
    }

    public void method_33981() {
        v0 = this;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v2 = (float[]) v0;
        v3 = (float[]) v0;
        // virtual: androidx.transition.FloatArrayEvaluator.evaluate -> float[]
        result = androidx.transition.FloatArrayEvaluator.evaluate(v0, v1, v2, v3);
        v1 = result;
        return v1;
    }

    public void method_33982() {
        v5 = this;
        v6 = v13;
        v7 = v14;
        v8 = v15;
        v0 = v5.mArray; // float[]
        if (v0 != null) goto L_001e;
        v1 = v7.length;
        v0 = new float[v1];
        v1 = 0;
        v2 = v0.length;
        if (v1 >= v2) goto L_0042;
        v2 = v0[v7];
        v3 = v0[v8];
        v4 = v3 - v2;
        v4 = v4 * v6;
        v4 += v2;
        v0[v0] = v4;
        v1 = v1 + 1;
        goto L_0020;
        return v0;
    }

}
