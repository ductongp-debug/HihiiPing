package com.google.android.material.appbar;

// Decompiled from: Lcom/google/android/material/appbar/HeaderScrollingViewBehavior;
 abstract class HeaderScrollingViewBehavior extends com.google.android.material.appbar.ViewOffsetBehavior {


    // --- Instance Fields ---
    private int overlayTop;
    final android.graphics.Rect tempRect1;
    final android.graphics.Rect tempRect2;
    private int verticalLayoutGap;

    public void HeaderScrollingViewBehavior() {
        v1 = this;
        v1 = /* new com.google.android.material.appbar.ViewOffsetBehavior(); */ com.google.android.material.appbar.ViewOffsetBehavior.<init>(v1);
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v1.tempRect1 = v0; // android.graphics.Rect
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v1.tempRect2 = v0; // android.graphics.Rect
        v0 = 0;
        v1.verticalLayoutGap = v0; // int
        return;
    }

    public void HeaderScrollingViewBehavior(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new com.google.android.material.appbar.ViewOffsetBehavior(v2, v3); */ com.google.android.material.appbar.ViewOffsetBehavior.<init>(v1, v2, v3);
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v1.tempRect1 = v0; // android.graphics.Rect
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v1.tempRect2 = v0; // android.graphics.Rect
        v0 = 0;
        v1.verticalLayoutGap = v0; // int
        return;
    }

    private static int resolveGravity(int p0) {
        v1 = p0;
        if (v1 != null) goto L_0012;
        v0 = 8388659;
        goto L_0014;
        v0 = v1;
        return v0;
    }

    abstract void method_37679();

    final void method_37681() {
        v4 = this;
        v5 = v10;
        v0 = v4.overlayTop; // int
        v1 = 0;
        if (v0 != null) goto L_0016;
        goto L_0032;
        // virtual: com.google.android.material.appbar.HeaderScrollingViewBehavior.getOverlapRatioForOffset -> float
        result = com.google.android.material.appbar.HeaderScrollingViewBehavior.getOverlapRatioForOffset(v4, v5);
        v0 = result;
        v2 = v4.overlayTop; // int
        v3 = (float) v2;
        v0 = v0 * v3;
        v0 = (int) v0;
        // static: androidx.core.math.MathUtils.clamp -> int
        result = androidx.core.math.MathUtils.clamp(v0, v1, v2);
        v1 = result;
        return v1;
    }

     void method_37682() {
        v1 = this;
        v2 = v7;
        v0 = 1.0f; // 0x3f800000
        return v0;
    }

    public final void method_37683() {
        v1 = this;
        v0 = v1.overlayTop; // int
        return v0;
    }

     void method_37684() {
        v1 = this;
        v2 = v7;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v2);
        v0 = result;
        return v0;
    }

    final void method_37686() {
        v1 = this;
        v0 = v1.verticalLayoutGap; // int
        return v0;
    }

    protected void method_37687() {
        v12 = this;
        v13 = v20;
        v14 = v21;
        v15 = v22;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getDependencies -> java.util.List
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getDependencies(v13, v14);
        v0 = result;
        // virtual: com.google.android.material.appbar.HeaderScrollingViewBehavior.findFirstDependency -> android.view.View
        result = com.google.android.material.appbar.HeaderScrollingViewBehavior.findFirstDependency(v12, v0);
        v1 = result;
        if (v1 == null) goto L_0140;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v14);
        v2 = result;
        v2 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        v9 = v12.tempRect1; // android.graphics.Rect
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingLeft -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingLeft(v13);
        v3 = result;
        v4 = v2.leftMargin; // int
        v3 += v4;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v1);
        v4 = result;
        v5 = v2.topMargin; // int
        v4 += v5;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getWidth -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getWidth(v13);
        v5 = result;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingRight -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingRight(v13);
        v6 = result;
        v5 -= v6;
        v6 = v2.rightMargin; // int
        v5 -= v6;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getHeight -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getHeight(v13);
        v6 = result;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v1);
        v7 = result;
        v6 += v7;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingBottom -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingBottom(v13);
        v7 = result;
        v6 -= v7;
        v7 = v2.bottomMargin; // int
        v6 -= v7;
        android.graphics.Rect.set(v9, v3, v4, v5, v6);
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getLastWindowInsets -> androidx.core.view.WindowInsetsCompat
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getLastWindowInsets(v13);
        v10 = result;
        if (v10 == null) goto L_00dc;
        // static: androidx.core.view.ViewCompat.getFitsSystemWindows -> boolean
        result = androidx.core.view.ViewCompat.getFitsSystemWindows(v13);
        v3 = result;
        if (v3 == null) goto L_00dc;
        // static: androidx.core.view.ViewCompat.getFitsSystemWindows -> boolean
        result = androidx.core.view.ViewCompat.getFitsSystemWindows(v14);
        v3 = result;
        if (v3 != null) goto L_00dc;
        v3 = v9.left; // int
        // virtual: androidx.core.view.WindowInsetsCompat.getSystemWindowInsetLeft -> int
        result = androidx.core.view.WindowInsetsCompat.getSystemWindowInsetLeft(v10);
        v4 = result;
        v3 += v4;
        v9.left = v3; // int
        v3 = v9.right; // int
        // virtual: androidx.core.view.WindowInsetsCompat.getSystemWindowInsetRight -> int
        result = androidx.core.view.WindowInsetsCompat.getSystemWindowInsetRight(v10);
        v4 = result;
        v3 -= v4;
        v9.right = v3; // int
        v11 = v12.tempRect2; // android.graphics.Rect
        v3 = v2.gravity; // int
        // static: com.google.android.material.appbar.HeaderScrollingViewBehavior.resolveGravity -> int
        result = com.google.android.material.appbar.HeaderScrollingViewBehavior.resolveGravity(v3);
        v3 = result;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v14);
        v4 = result;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v14);
        v5 = result;
        v6 = v9;
        v7 = v11;
        v8 = v15;
        androidx.core.view.GravityCompat.apply(v3, v4, v5, v6, v7, v8);
        // virtual: com.google.android.material.appbar.HeaderScrollingViewBehavior.getOverlapPixelsForOffset -> int
        result = com.google.android.material.appbar.HeaderScrollingViewBehavior.getOverlapPixelsForOffset(v12, v1);
        v3 = result;
        v4 = v11.left; // int
        v5 = v11.top; // int
        v5 -= v3;
        v6 = v11.right; // int
        v7 = v11.bottom; // int
        v7 -= v3;
        android.view.View.layout(v14, v4, v5, v6, v7);
        v4 = v11.top; // int
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v1);
        v5 = result;
        v4 -= v5;
        v12.verticalLayoutGap = v4; // int
        goto L_014c;
        com.google.android.material.appbar.ViewOffsetBehavior.layoutChild(v12, v13, v14, v15);
        v2 = 0;
        v12.verticalLayoutGap = v2; // int
        return;
    }

    public void method_37689() {
        v15 = this;
        v16 = v26;
        v17 = v27;
        v18 = v28;
        v19 = v29;
        v20 = v30;
        v21 = v31;
        v0 = v15;
        result = android.view.View.getLayoutParams(v17); // android.view.ViewGroup$LayoutParams
        v1 = result;
        v1 = v1.height; // int
        v2 = -1;
        if (v1 == v2) goto L_0042;
        v3 = -2;
        if (v1 != v3) goto L_003a;
        goto L_0042;
        v5 = v17;
        goto L_0100;
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getDependencies(v16, v17); // java.util.List
        v3 = result;
        // virtual: com.google.android.material.appbar.HeaderScrollingViewBehavior.findFirstDependency -> android.view.View
        result = com.google.android.material.appbar.HeaderScrollingViewBehavior.findFirstDependency(v15, v3);
        v4 = result;
        if (v4 == null) goto L_00fc;
        // static: androidx.core.view.ViewCompat.getFitsSystemWindows -> boolean
        result = androidx.core.view.ViewCompat.getFitsSystemWindows(v4);
        v5 = result;
        v6 = 1;
        if (v5 == null) goto L_008e;
        result = androidx.core.view.ViewCompat.getFitsSystemWindows(v17); // boolean
        v5 = result;
        if (v5 != null) goto L_008e;
        v5 = v17;
        androidx.core.view.ViewCompat.setFitsSystemWindows(v5, v6);
        result = androidx.core.view.ViewCompat.getFitsSystemWindows(v17); // boolean
        v7 = result;
        if (v7 == null) goto L_0092;
        android.view.View.requestLayout(v17);
        return v6;
        v5 = v17;
        result = android.view.View$MeasureSpec.getSize(v20); // int
        v7 = result;
        if (v7 != null) goto L_00ac;
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getHeight(v16); // int
        v7 = result;
        v13 = v7;
        goto L_00ae;
        v13 = v7;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v4);
        v7 = result;
        v7 = v13 - v7;
        // virtual: com.google.android.material.appbar.HeaderScrollingViewBehavior.getScrollRange -> int
        result = com.google.android.material.appbar.HeaderScrollingViewBehavior.getScrollRange(v15, v4);
        v8 = result;
        v14 = v7 + v8;
        if (v1 != v2) goto L_00d2;
        v2 = 2.0f; // 0x40000000
        goto L_00d6;
        v2 = -0.0f; // 0x80000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v14, v2);
        v2 = result;
        v7 = v16;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        v11 = v2;
        v12 = v21;
        androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasureChild(v7, v8, v9, v10, v11, v12);
        return v6;
        v5 = v17;
        v2 = 0;
        return v2;
    }

    public final void method_37692() {
        v0 = this;
        v1 = v6;
        v0.overlayTop = v1; // int
        return;
    }

}
