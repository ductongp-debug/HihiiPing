package com.google.android.material.shape;

// Decompiled from: Lcom/google/android/material/shape/InterpolateOnScrollPositionChangeHelper;
public class InterpolateOnScrollPositionChangeHelper {


    // --- Instance Fields ---
    private final int[] containerLocation;
    private android.widget.ScrollView containingScrollView;
    private com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable;
    private final android.view.ViewTreeObserver$OnScrollChangedListener scrollChangedListener;
    private final int[] scrollLocation;
    private android.view.View shapedView;

    public void InterpolateOnScrollPositionChangeHelper(android.view.View p0, com.google.android.material.shape.MaterialShapeDrawable p1, android.widget.ScrollView p2) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = 2;
        v1 = new int[v0];
        v2.scrollLocation = v1; // int[]
        v0 = new int[v0];
        v2.containerLocation = v0; // int[]
        v0 = new com.google.android.material.shape.InterpolateOnScrollPositionChangeHelper$1();
        v0 = /* new com.google.android.material.shape.InterpolateOnScrollPositionChangeHelper$1(v2); */ com.google.android.material.shape.InterpolateOnScrollPositionChangeHelper$1.<init>(v0, v2);
        v2.scrollChangedListener = v0; // android.view.ViewTreeObserver$OnScrollChangedListener
        v2.shapedView = v3; // android.view.View
        v2.materialShapeDrawable = v4; // com.google.android.material.shape.MaterialShapeDrawable
        v2.containingScrollView = v5; // android.widget.ScrollView
        return;
    }

    public void method_41599() {
        v0 = this;
        v1 = v6;
        v0.containingScrollView = v1; // android.widget.ScrollView
        return;
    }

    public void method_41600() {
        v0 = this;
        v1 = v6;
        v0.materialShapeDrawable = v1; // com.google.android.material.shape.MaterialShapeDrawable
        return;
    }

    public void method_41601() {
        v1 = this;
        v2 = v7;
        v0 = v1.scrollChangedListener; // android.view.ViewTreeObserver$OnScrollChangedListener
        android.view.ViewTreeObserver.addOnScrollChangedListener(v2, v0);
        return;
    }

    public void method_41602() {
        v1 = this;
        v2 = v7;
        v0 = v1.scrollChangedListener; // android.view.ViewTreeObserver$OnScrollChangedListener
        android.view.ViewTreeObserver.removeOnScrollChangedListener(v2, v0);
        return;
    }

    public void method_41603() {
        v9 = this;
        v0 = v9.containingScrollView; // android.widget.ScrollView
        if (v0 != null) goto L_000e;
        return;
        // virtual: android.widget.ScrollView.getChildCount -> int
        result = android.widget.ScrollView.getChildCount(v0);
        v0 = result;
        if (v0 == null) goto L_0124;
        v0 = v9.containingScrollView; // android.widget.ScrollView
        v1 = v9.scrollLocation; // int[]
        android.widget.ScrollView.getLocationInWindow(v0, v1);
        v0 = v9.containingScrollView; // android.widget.ScrollView
        v1 = 0;
        // virtual: android.widget.ScrollView.getChildAt -> android.view.View
        result = android.widget.ScrollView.getChildAt(v0, v1);
        v0 = result;
        v1 = v9.containerLocation; // int[]
        android.view.View.getLocationInWindow(v0, v1);
        v0 = v9.shapedView; // android.view.View
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v0);
        v0 = result;
        v1 = v9.scrollLocation; // int[]
        v2 = 1;
        v1 = v0[v1];
        v0 -= v1;
        v1 = v9.containerLocation; // int[]
        v1 = v0[v1];
        v0 += v1;
        v1 = v9.shapedView; // android.view.View
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v1);
        v1 = result;
        v2 = v9.containingScrollView; // android.widget.ScrollView
        // virtual: android.widget.ScrollView.getHeight -> int
        result = android.widget.ScrollView.getHeight(v2);
        v2 = result;
        v3 = 0;
        v4 = 1.0f; // 0x3f800000
        if (v0 >= 0) goto L_00b4;
        v5 = v9.materialShapeDrawable; // com.google.android.material.shape.MaterialShapeDrawable
        v6 = (float) v0;
        v7 = (float) v1;
        v6 /= v7;
        v6 += v4;
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v4, v6);
        v4 = result;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v3, v4);
        v3 = result;
        com.google.android.material.shape.MaterialShapeDrawable.setInterpolation(v5, v3);
        v3 = v9.shapedView; // android.view.View
        android.view.View.invalidate(v3);
        goto L_0122;
        v5 = v0 + v1;
        if (v5 <= v2) goto L_00f4;
        v5 = v0 + v1;
        v5 -= v2;
        v6 = v9.materialShapeDrawable; // com.google.android.material.shape.MaterialShapeDrawable
        v7 = (float) v5;
        v8 = (float) v1;
        v7 /= v8;
        v7 = v4 - v7;
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v4, v7);
        v4 = result;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v3, v4);
        v3 = result;
        com.google.android.material.shape.MaterialShapeDrawable.setInterpolation(v6, v3);
        v3 = v9.shapedView; // android.view.View
        android.view.View.invalidate(v3);
        goto L_0120;
        v3 = v9.materialShapeDrawable; // com.google.android.material.shape.MaterialShapeDrawable
        // virtual: com.google.android.material.shape.MaterialShapeDrawable.getInterpolation -> float
        result = com.google.android.material.shape.MaterialShapeDrawable.getInterpolation(v3);
        v3 = result;
        v3 = cmpl-float(v3, v4);
        if (v3 == null) goto L_0120;
        v3 = v9.materialShapeDrawable; // com.google.android.material.shape.MaterialShapeDrawable
        com.google.android.material.shape.MaterialShapeDrawable.setInterpolation(v3, v4);
        v3 = v9.shapedView; // android.view.View
        android.view.View.invalidate(v3);
        goto L_0122;
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "Scroll bar must contain a child to calculate interpolation.";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

}
