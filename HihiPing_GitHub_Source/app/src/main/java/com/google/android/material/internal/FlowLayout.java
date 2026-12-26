package com.google.android.material.internal;

// Decompiled from: Lcom/google/android/material/internal/FlowLayout;
public class FlowLayout extends android.view.ViewGroup {


    // --- Instance Fields ---
    private int itemSpacing;
    private int lineSpacing;
    private boolean singleLine;

    public void FlowLayout(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.internal.FlowLayout(v2, v0); */ com.google.android.material.internal.FlowLayout.<init>(v1, v2, v0);
        return;
    }

    public void FlowLayout(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new com.google.android.material.internal.FlowLayout(v2, v3, v0); */ com.google.android.material.internal.FlowLayout.<init>(v1, v2, v3, v0);
        return;
    }

    public void FlowLayout(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v1 = /* new android.view.ViewGroup(v2, v3, v4); */ android.view.ViewGroup.<init>(v1, v2, v3, v4);
        v0 = 0;
        v1.singleLine = v0; // boolean
        com.google.android.material.internal.FlowLayout.loadFromAttributes(v1, v2, v3);
        return;
    }

    public void FlowLayout(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v1 = /* new android.view.ViewGroup(v2, v3, v4, v5); */ android.view.ViewGroup.<init>(v1, v2, v3, v4, v5);
        v0 = 0;
        v1.singleLine = v0; // boolean
        com.google.android.material.internal.FlowLayout.loadFromAttributes(v1, v2, v3);
        return;
    }

    private static int getMeasuredDimension(int p0, int p1, int p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        switch (v2) { /* packed/sparse-switch */ }
        return v3;
        return v1;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v3, v1);
        v0 = result;
        return v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
    }

    private void loadFromAttributes(android.content.Context p0, android.util.AttributeSet p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v4);
        v0 = result;
        v1 = com.google.android.material.R$styleable.FlowLayout; // static int[]
        v2 = 0;
        // virtual: android.content.res.Resources$Theme.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.res.Resources$Theme.obtainStyledAttributes(v0, v5, v1, v2, v2);
        v0 = result;
        v1 = com.google.android.material.R$styleable.FlowLayout_lineSpacing; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v0, v1, v2);
        v1 = result;
        v3.lineSpacing = v1; // int
        v1 = com.google.android.material.R$styleable.FlowLayout_itemSpacing; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v0, v1, v2);
        v1 = result;
        v3.itemSpacing = v1; // int
        android.content.res.TypedArray.recycle(v0);
        return;
    }

    protected void method_40799() {
        v1 = this;
        v0 = v1.itemSpacing; // int
        return v0;
    }

    protected void method_40800() {
        v1 = this;
        v0 = v1.lineSpacing; // int
        return v0;
    }

    protected void method_40805() {
        v1 = this;
        v0 = v1.singleLine; // boolean
        return v0;
    }

    protected void method_40809() {
        v16 = this;
        v17 = v26;
        v18 = v27;
        v19 = v28;
        v20 = v29;
        v21 = v30;
        v0 = v16;
        result = com.google.android.material.internal.FlowLayout.getChildCount(v16); // int
        v1 = result;
        if (v1 != null) goto L_002a;
        return;
        result = androidx.core.view.ViewCompat.getLayoutDirection(v16); // int
        v1 = result;
        v2 = 1;
        if (v1 != v2) goto L_003c;
        goto L_003e;
        v2 = 0;
        v1 = v2;
        if (v1 == null) goto L_0050;
        result = com.google.android.material.internal.FlowLayout.getPaddingRight(v16); // int
        v2 = result;
        goto L_0058;
        result = com.google.android.material.internal.FlowLayout.getPaddingLeft(v16); // int
        v2 = result;
        if (v1 == null) goto L_0068;
        result = com.google.android.material.internal.FlowLayout.getPaddingLeft(v16); // int
        v3 = result;
        goto L_0070;
        result = com.google.android.material.internal.FlowLayout.getPaddingRight(v16); // int
        v3 = result;
        v4 = v2;
        result = com.google.android.material.internal.FlowLayout.getPaddingTop(v16); // int
        v5 = result;
        v6 = v5;
        v7 = v20 - v18;
        v7 -= v3;
        v8 = 0;
        result = com.google.android.material.internal.FlowLayout.getChildCount(v16); // int
        v9 = result;
        if (v8 >= v9) goto L_0154;
        // virtual: com.google.android.material.internal.FlowLayout.getChildAt -> android.view.View
        result = com.google.android.material.internal.FlowLayout.getChildAt(v0, v8);
        v9 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v9);
        v10 = result;
        v11 = 8;
        if (v10 != v11) goto L_00ac;
        goto L_014c;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v9);
        v10 = result;
        v11 = 0;
        v12 = 0;
        v13 = (v10 instanceof android.view.ViewGroup$MarginLayoutParams) ? 1 : 0;
        if (v13 == null) goto L_00d6;
        v13 = v10;
        v13 = (android.view.ViewGroup$MarginLayoutParams) v0;
        // static: androidx.core.view.MarginLayoutParamsCompat.getMarginStart -> int
        result = androidx.core.view.MarginLayoutParamsCompat.getMarginStart(v13);
        v11 = result;
        // static: androidx.core.view.MarginLayoutParamsCompat.getMarginEnd -> int
        result = androidx.core.view.MarginLayoutParamsCompat.getMarginEnd(v13);
        v12 = result;
        v13 = v4 + v11;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v9);
        v14 = result;
        v13 += v14;
        v14 = v0.singleLine; // boolean
        if (v14 != null) goto L_00fa;
        if (v13 <= v7) goto L_00fa;
        v4 = v2;
        v14 = v0.lineSpacing; // int
        v5 = v6 + v14;
        v14 = v4 + v11;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v9);
        v15 = result;
        v14 += v15;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v9);
        v13 = result;
        v13 += v5;
        if (v1 == null) goto L_012a;
        v6 = v7 - v14;
        v15 = v7 - v4;
        v15 -= v11;
        android.view.View.layout(v9, v6, v5, v15, v13);
        goto L_0134;
        v6 = v4 + v11;
        android.view.View.layout(v9, v6, v5, v14, v13);
        v6 = v11 + v12;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v9);
        v15 = result;
        v6 += v15;
        v15 = v0.itemSpacing; // int
        v6 += v15;
        v4 += v6;
        v6 = v13;
        v8 = v8 + 1;
        goto L_0084;
        return;
    }

    protected void method_40810() {
        v21 = this;
        v22 = v28;
        v23 = v29;
        v0 = v21;
        result = android.view.View$MeasureSpec.getSize(v22); // int
        v1 = result;
        result = android.view.View$MeasureSpec.getMode(v22); // int
        v2 = result;
        result = android.view.View$MeasureSpec.getSize(v23); // int
        v3 = result;
        result = android.view.View$MeasureSpec.getMode(v23); // int
        v4 = result;
        v5 = -0.0f; // 0x80000000
        if (v2 == v5) goto L_004e;
        v5 = 2.0f; // 0x40000000
        if (v2 != v5) goto L_0044;
        goto L_004e;
        v5 = 2147483647;
        goto L_0050;
        v5 = v1;
        result = com.google.android.material.internal.FlowLayout.getPaddingLeft(v21); // int
        v6 = result;
        result = com.google.android.material.internal.FlowLayout.getPaddingTop(v21); // int
        v7 = result;
        v8 = v7;
        v9 = v6;
        v10 = 0;
        result = com.google.android.material.internal.FlowLayout.getPaddingRight(v21); // int
        v11 = result;
        v11 = v5 - v11;
        v12 = 0;
        result = com.google.android.material.internal.FlowLayout.getChildCount(v21); // int
        v13 = result;
        if (v12 >= v13) goto L_0178;
        // virtual: com.google.android.material.internal.FlowLayout.getChildAt -> android.view.View
        result = com.google.android.material.internal.FlowLayout.getChildAt(v0, v12);
        v13 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v13);
        v14 = result;
        v15 = 8;
        if (v14 != v15) goto L_00a8;
        v14 = v22;
        v15 = v23;
        v16 = v5;
        goto L_016c;
        v14 = v22;
        v15 = v23;
        com.google.android.material.internal.FlowLayout.measureChild(v0, v13, v14, v15);
        v16 = v5;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v13);
        v5 = result;
        v17 = 0;
        v18 = 0;
        v19 = v7;
        v7 = (v5 instanceof android.view.ViewGroup$MarginLayoutParams) ? 1 : 0;
        if (v7 == null) goto L_00f4;
        v7 = v5;
        v7 = (android.view.ViewGroup$MarginLayoutParams) v0;
        v20 = v5;
        v5 = v7.leftMargin; // int
        v17 = v17 + v5;
        v5 = v7.rightMargin; // int
        v18 = v18 + v5;
        goto L_00f8;
        v20 = v5;
        v5 = v6 + v17;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v13);
        v7 = result;
        v5 += v7;
        if (v5 <= v11) goto L_0128;
        result = com.google.android.material.internal.FlowLayout.isSingleLine(v21); // boolean
        v7 = result;
        if (v7 != null) goto L_0128;
        result = com.google.android.material.internal.FlowLayout.getPaddingLeft(v21); // int
        v6 = result;
        v7 = v0.lineSpacing; // int
        v7 += v8;
        goto L_012c;
        v7 = v19;
        v9 = v6 + v17;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v13);
        v19 = result;
        v9 = v9 + v19;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v13);
        v5 = result;
        v5 += v7;
        if (v9 <= v10) goto L_014c;
        v10 = v9;
        v8 = v17 + v18;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v13);
        v19 = result;
        v8 = v8 + v19;
        v19 = v5;
        v5 = v0.itemSpacing; // int
        v8 += v5;
        v6 += v8;
        v8 = v19;
        v12 = v12 + 1;
        v5 = v16;
        goto L_0074;
        v16 = v5;
        v19 = v7;
        // static: com.google.android.material.internal.FlowLayout.getMeasuredDimension -> int
        result = com.google.android.material.internal.FlowLayout.getMeasuredDimension(v1, v2, v10);
        v5 = result;
        // static: com.google.android.material.internal.FlowLayout.getMeasuredDimension -> int
        result = com.google.android.material.internal.FlowLayout.getMeasuredDimension(v3, v4, v8);
        v7 = result;
        com.google.android.material.internal.FlowLayout.setMeasuredDimension(v0, v5, v7);
        return;
    }

    protected void method_40811() {
        v0 = this;
        v1 = v6;
        v0.itemSpacing = v1; // int
        return;
    }

    protected void method_40812() {
        v0 = this;
        v1 = v6;
        v0.lineSpacing = v1; // int
        return;
    }

    public void method_40815() {
        v0 = this;
        v1 = v6;
        v0.singleLine = v1; // boolean
        return;
    }

}
