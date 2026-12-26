package androidx.transition;

// Decompiled from: Landroidx/transition/CircularPropagation;
public class CircularPropagation extends androidx.transition.VisibilityPropagation {


    // --- Instance Fields ---
    private float mPropagationSpeed;

    public void CircularPropagation() {
        v1 = this;
        v1 = /* new androidx.transition.VisibilityPropagation(); */ androidx.transition.VisibilityPropagation.<init>(v1);
        v0 = 3.0f; // 0x40400000
        v1.mPropagationSpeed = v0; // float
        return;
    }

    private static float distance(float p0, float p1, float p2, float p3) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v0 = v6 - v4;
        v1 = v7 - v5;
        v2 = v0 * v0;
        v3 = v1 * v1;
        v2 += v3;
        v2 = (double) v2;
        // static: java.lang.Math.sqrt -> double
        result = java.lang.Math.sqrt(v2, v3);
        v2 = result;
        v2 = (float) v2;
        return v2;
    }

    public void method_33909() {
        v18 = this;
        v19 = v27;
        v20 = v28;
        v21 = v29;
        v22 = v30;
        v0 = v18;
        v1 = v21;
        v2 = 0L;
        if (v1 != null) goto L_002a;
        if (v22 != null) goto L_002a;
        return v2;
        v4 = 1;
        if (v22 == null) goto L_0044;
        // virtual: androidx.transition.CircularPropagation.getViewVisibility -> int
        result = androidx.transition.CircularPropagation.getViewVisibility(v0, v1);
        v5 = result;
        if (v5 != null) goto L_003e;
        goto L_0044;
        v5 = v22;
        goto L_004a;
        v5 = v21;
        v4 = -1;
        // virtual: androidx.transition.CircularPropagation.getViewX -> int
        result = androidx.transition.CircularPropagation.getViewX(v0, v5);
        v6 = result;
        // virtual: androidx.transition.CircularPropagation.getViewY -> int
        result = androidx.transition.CircularPropagation.getViewY(v0, v5);
        v7 = result;
        result = androidx.transition.Transition.getEpicenter(v20); // android.graphics.Rect
        v8 = result;
        if (v8 == null) goto L_007c;
        // virtual: android.graphics.Rect.centerX -> int
        result = android.graphics.Rect.centerX(v8);
        v9 = result;
        // virtual: android.graphics.Rect.centerY -> int
        result = android.graphics.Rect.centerY(v8);
        v10 = result;
        v11 = v19;
        goto L_00dc;
        v9 = 2;
        v10 = new int[v9];
        v11 = v19;
        android.view.ViewGroup.getLocationOnScreen(v11, v10);
        v12 = 0;
        v12 = v0[v10];
        result = android.view.ViewGroup.getWidth(v19); // int
        v13 = result;
        v13 /= v9;
        v12 += v13;
        v12 = (float) v12;
        result = android.view.ViewGroup.getTranslationX(v19); // float
        v13 = result;
        v12 += v13;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v12);
        v12 = result;
        v13 = 1;
        v13 = v0[v10];
        result = android.view.ViewGroup.getHeight(v19); // int
        v14 = result;
        v14 /= v9;
        v13 += v14;
        v9 = (float) v13;
        result = android.view.ViewGroup.getTranslationY(v19); // float
        v13 = result;
        v9 += v13;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v9);
        v9 = result;
        v10 = v9;
        v9 = v12;
        v12 = (float) v6;
        v13 = (float) v7;
        v14 = (float) v9;
        v15 = (float) v10;
        // static: androidx.transition.CircularPropagation.distance -> float
        result = androidx.transition.CircularPropagation.distance(v12, v13, v14, v15);
        v12 = result;
        result = android.view.ViewGroup.getWidth(v19); // int
        v13 = result;
        v13 = (float) v13;
        result = android.view.ViewGroup.getHeight(v19); // int
        v14 = result;
        v14 = (float) v14;
        v15 = 0;
        // static: androidx.transition.CircularPropagation.distance -> float
        result = androidx.transition.CircularPropagation.distance(v15, v15, v13, v14);
        v13 = result;
        v14 = v12 / v13;
        result = androidx.transition.Transition.getDuration(v20); // long
        v15 = result;
        v17 = cmp-long(v15, v2);
        if (v17 >= 0) goto L_0122;
        v15 = 300L;
        v2 = (long) v4;
        v2 = v2 * v15;
        v2 = (float) v2;
        v3 = v0.mPropagationSpeed; // float
        v2 /= v3;
        v2 = v2 * v14;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v2);
        v2 = result;
        v2 = (long) v2;
        return v2;
    }

    public void method_33913() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        v0 = cmpl-float(v3, v0);
        if (v0 == null) goto L_0018;
        v2.mPropagationSpeed = v3; // float
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "propagationSpeed may not be 0";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

}
