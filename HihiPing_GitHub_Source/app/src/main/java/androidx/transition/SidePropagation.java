package androidx.transition;

// Decompiled from: Landroidx/transition/SidePropagation;
public class SidePropagation extends androidx.transition.VisibilityPropagation {


    // --- Instance Fields ---
    private float mPropagationSpeed;
    private int mSide;

    public void SidePropagation() {
        v1 = this;
        v1 = /* new androidx.transition.VisibilityPropagation(); */ androidx.transition.VisibilityPropagation.<init>(v1);
        v0 = 3.0f; // 0x40400000
        v1.mPropagationSpeed = v0; // float
        v0 = 80;
        v1.mSide = v0; // int
        return;
    }

    private int distance(android.view.View p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v11 = p4;
        v12 = p5;
        v13 = p6;
        v14 = p7;
        v15 = p8;
        v0 = v6.mSide; // int
        v1 = 5;
        v2 = 3;
        v3 = 0;
        v4 = 1;
        v5 = 8388611;
        if (v0 != v5) goto L_005a;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v7);
        v0 = result;
        if (v0 != v4) goto L_004c;
        v3 = 1;
        v0 = v3;
        if (v0 == null) goto L_0054;
        goto L_0056;
        v1 = 3;
        v0 = v1;
        goto L_0082;
        v5 = 8388613;
        if (v0 != v5) goto L_007e;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v7);
        v0 = result;
        if (v0 != v4) goto L_0072;
        v3 = 1;
        v0 = v3;
        if (v0 == null) goto L_007a;
        v1 = 3;
        v0 = v1;
        goto L_0082;
        v0 = v6.mSide; // int
        v1 = 0;
        switch (v0) { /* packed/sparse-switch */ }
        goto L_00e4;
        v2 = v9 - v13;
        v3 = v10 - v8;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v3);
        v3 = result;
        v1 = v2 + v3;
        goto L_00e4;
        v2 = v15 - v9;
        v3 = v10 - v8;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v3);
        v3 = result;
        v1 = v2 + v3;
        goto L_00e4;
        v2 = v8 - v12;
        v3 = v11 - v9;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v3);
        v3 = result;
        v1 = v2 + v3;
        goto L_00e4;
        v2 = v14 - v8;
        v3 = v11 - v9;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v3);
        v3 = result;
        v1 = v2 + v3;
        return v1;
        v0 = v0;
        v0 = v5;
        v0 = cmpg-double(v0, v0);
        v0[v0] = v0;
        // filled-new-array/range byte()
        return v0;
        v0 = v0;
    }

    private int getMaxDistance(android.view.ViewGroup p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mSide; // int
        switch (v0) { /* packed/sparse-switch */ }
        // virtual: android.view.ViewGroup.getHeight -> int
        result = android.view.ViewGroup.getHeight(v2);
        v0 = result;
        return v0;
        // virtual: android.view.ViewGroup.getWidth -> int
        result = android.view.ViewGroup.getWidth(v2);
        v0 = result;
        return v0;
        v0 = v0;
        v0 = v5;
        v128 = v5;
        v0 = -v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
    }

    public void method_34305() {
        v26 = this;
        v27 = v35;
        v28 = v36;
        v29 = v37;
        v30 = v38;
        v10 = v26;
        v11 = v29;
        v12 = 0L;
        if (v11 != null) goto L_002a;
        if (v30 != null) goto L_002a;
        return v12;
        v0 = 1;
        result = androidx.transition.Transition.getEpicenter(v28); // android.graphics.Rect
        v14 = result;
        if (v30 == null) goto L_0050;
        // virtual: androidx.transition.SidePropagation.getViewVisibility -> int
        result = androidx.transition.SidePropagation.getViewVisibility(v10, v11);
        v1 = result;
        if (v1 != null) goto L_0046;
        goto L_0050;
        v1 = v30;
        v15 = v0;
        v9 = v1;
        goto L_005a;
        v1 = v29;
        v0 = -1;
        v15 = v0;
        v9 = v1;
        // virtual: androidx.transition.SidePropagation.getViewX -> int
        result = androidx.transition.SidePropagation.getViewX(v10, v9);
        v16 = result;
        // virtual: androidx.transition.SidePropagation.getViewY -> int
        result = androidx.transition.SidePropagation.getViewY(v10, v9);
        v17 = result;
        v0 = 2;
        v8 = new int[v0];
        v7 = v27;
        android.view.ViewGroup.getLocationOnScreen(v7, v8);
        v1 = 0;
        v1 = v0[v8];
        result = android.view.ViewGroup.getTranslationX(v27); // float
        v2 = result;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v2);
        v2 = result;
        v18 = v1 + v2;
        v1 = 1;
        v1 = v0[v8];
        result = android.view.ViewGroup.getTranslationY(v27); // float
        v2 = result;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v2);
        v2 = result;
        v19 = v1 + v2;
        result = android.view.ViewGroup.getWidth(v27); // int
        v1 = result;
        v20 = v18 + v1;
        result = android.view.ViewGroup.getHeight(v27); // int
        v1 = result;
        v21 = v19 + v1;
        if (v14 == null) goto L_00e4;
        // virtual: android.graphics.Rect.centerX -> int
        result = android.graphics.Rect.centerX(v14);
        v0 = result;
        // virtual: android.graphics.Rect.centerY -> int
        result = android.graphics.Rect.centerY(v14);
        v1 = result;
        v22 = v0;
        v23 = v1;
        goto L_00fa;
        v1 = v18 + v20;
        v1 /= v0;
        v2 = v19 + v21;
        v0 = v2 / 2;
        v23 = v0;
        v22 = v1;
        v0 = v26;
        v1 = v27;
        v2 = v16;
        v3 = v17;
        v4 = v22;
        v5 = v23;
        v6 = v18;
        v7 = v19;
        v24 = v8;
        v8 = v20;
        v25 = v9;
        v9 = v21;
        result = androidx.transition.SidePropagation.distance(v0, v1, v2, v3, v4, v5, v6, v7, v8, v9); // int
        v0 = result;
        v0 = (float) v0;
        result = androidx.transition.SidePropagation.getMaxDistance(v26, v27); // int
        v1 = result;
        v1 = (float) v1;
        v2 = v0 / v1;
        result = androidx.transition.Transition.getDuration(v28); // long
        v3 = result;
        v5 = cmp-long(v3, v12);
        if (v5 >= 0) goto L_0156;
        v3 = 300L;
        v5 = (long) v15;
        v5 = v5 * v3;
        v5 = (float) v5;
        v6 = v10.mPropagationSpeed; // float
        v5 /= v6;
        v5 = v5 * v2;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v5);
        v5 = result;
        v5 = (long) v5;
        return v5;
    }

    public void method_34309() {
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

    public void method_34310() {
        v0 = this;
        v1 = v6;
        v0.mSide = v1; // int
        return;
    }

}
