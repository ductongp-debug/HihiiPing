package com.google.android.material.internal;

// Decompiled from: Lcom/google/android/material/internal/BaselineLayout;
public class BaselineLayout extends android.view.ViewGroup {


    // --- Instance Fields ---
    private int baseline;

    public void BaselineLayout(android.content.Context p0) {
        v2 = this;
        v3 = p0;
        v0 = 0;
        v1 = 0;
        v2 = /* new android.view.ViewGroup(v3, v0, v1); */ android.view.ViewGroup.<init>(v2, v3, v0, v1);
        v0 = -1;
        v2.baseline = v0; // int
        return;
    }

    public void BaselineLayout(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new android.view.ViewGroup(v2, v3, v0); */ android.view.ViewGroup.<init>(v1, v2, v3, v0);
        v0 = -1;
        v1.baseline = v0; // int
        return;
    }

    public void BaselineLayout(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v1 = /* new android.view.ViewGroup(v2, v3, v4); */ android.view.ViewGroup.<init>(v1, v2, v3, v4);
        v0 = -1;
        v1.baseline = v0; // int
        return;
    }

    public void method_40525() {
        v1 = this;
        v0 = v1.baseline; // int
        return v0;
    }

    protected void method_40535() {
        v14 = this;
        v15 = v24;
        v16 = v25;
        v17 = v26;
        v18 = v27;
        v19 = v28;
        v0 = v14;
        // virtual: com.google.android.material.internal.BaselineLayout.getChildCount -> int
        result = com.google.android.material.internal.BaselineLayout.getChildCount(v14);
        v1 = result;
        // virtual: com.google.android.material.internal.BaselineLayout.getPaddingLeft -> int
        result = com.google.android.material.internal.BaselineLayout.getPaddingLeft(v14);
        v2 = result;
        v3 = v18 - v16;
        // virtual: com.google.android.material.internal.BaselineLayout.getPaddingRight -> int
        result = com.google.android.material.internal.BaselineLayout.getPaddingRight(v14);
        v4 = result;
        v3 -= v4;
        v4 = v3 - v2;
        // virtual: com.google.android.material.internal.BaselineLayout.getPaddingTop -> int
        result = com.google.android.material.internal.BaselineLayout.getPaddingTop(v14);
        v5 = result;
        v6 = 0;
        if (v6 >= v1) goto L_00c2;
        // virtual: com.google.android.material.internal.BaselineLayout.getChildAt -> android.view.View
        result = com.google.android.material.internal.BaselineLayout.getChildAt(v14, v6);
        v7 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v7);
        v8 = result;
        v9 = 8;
        if (v8 != v9) goto L_0066;
        goto L_00ba;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v7);
        v8 = result;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v7);
        v9 = result;
        v10 = v4 - v8;
        v10 = v10 / 2;
        v10 += v2;
        v11 = v0.baseline; // int
        v12 = -1;
        if (v11 == v12) goto L_00aa;
        // virtual: android.view.View.getBaseline -> int
        result = android.view.View.getBaseline(v7);
        v11 = result;
        if (v11 == v12) goto L_00aa;
        v11 = v0.baseline; // int
        v11 += v5;
        // virtual: android.view.View.getBaseline -> int
        result = android.view.View.getBaseline(v7);
        v12 = result;
        v11 -= v12;
        goto L_00ac;
        v11 = v5;
        v12 = v10 + v8;
        v13 = v11 + v9;
        android.view.View.layout(v7, v10, v11, v12, v13);
        v6 = v6 + 1;
        goto L_0046;
        return;
    }

    protected void method_40536() {
        v11 = this;
        v12 = v18;
        v13 = v19;
        // virtual: com.google.android.material.internal.BaselineLayout.getChildCount -> int
        result = com.google.android.material.internal.BaselineLayout.getChildCount(v11);
        v0 = result;
        v1 = 0;
        v2 = 0;
        v3 = -1;
        v4 = -1;
        v5 = 0;
        v6 = 0;
        v7 = -1;
        if (v6 >= v0) goto L_00a6;
        // virtual: com.google.android.material.internal.BaselineLayout.getChildAt -> android.view.View
        result = com.google.android.material.internal.BaselineLayout.getChildAt(v11, v6);
        v8 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v8);
        v9 = result;
        v10 = 8;
        if (v9 != v10) goto L_0042;
        goto L_009e;
        com.google.android.material.internal.BaselineLayout.measureChild(v11, v8, v12, v13);
        // virtual: android.view.View.getBaseline -> int
        result = android.view.View.getBaseline(v8);
        v9 = result;
        if (v9 == v7) goto L_006e;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v9);
        v3 = result;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v8);
        v7 = result;
        v7 -= v9;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v4, v7);
        v4 = result;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v8);
        v7 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v7);
        v1 = result;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v8);
        v7 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v7);
        v2 = result;
        // virtual: android.view.View.getMeasuredState -> int
        result = android.view.View.getMeasuredState(v8);
        v7 = result;
        // static: android.view.View.combineMeasuredStates -> int
        result = android.view.View.combineMeasuredStates(v5, v7);
        v5 = result;
        v6 = v6 + 1;
        goto L_0020;
        if (v3 == v7) goto L_00ca;
        // virtual: com.google.android.material.internal.BaselineLayout.getPaddingBottom -> int
        result = com.google.android.material.internal.BaselineLayout.getPaddingBottom(v11);
        v6 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v4, v6);
        v4 = result;
        v6 = v3 + v4;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v6);
        v2 = result;
        v11.baseline = v3; // int
        // virtual: com.google.android.material.internal.BaselineLayout.getSuggestedMinimumHeight -> int
        result = com.google.android.material.internal.BaselineLayout.getSuggestedMinimumHeight(v11);
        v6 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v6);
        v2 = result;
        // virtual: com.google.android.material.internal.BaselineLayout.getSuggestedMinimumWidth -> int
        result = com.google.android.material.internal.BaselineLayout.getSuggestedMinimumWidth(v11);
        v6 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v6);
        v1 = result;
        // static: android.view.View.resolveSizeAndState -> int
        result = android.view.View.resolveSizeAndState(v1, v12, v5);
        v6 = result;
        v7 = v5 << 16;
        // static: android.view.View.resolveSizeAndState -> int
        result = android.view.View.resolveSizeAndState(v2, v13, v7);
        v7 = result;
        com.google.android.material.internal.BaselineLayout.setMeasuredDimension(v11, v6, v7);
        return;
    }

}
