package com.google.android.material.internal;

// Decompiled from: Lcom/google/android/material/internal/ForegroundLinearLayout;
public class ForegroundLinearLayout extends androidx.appcompat.widget.LinearLayoutCompat {


    // --- Instance Fields ---
    private android.graphics.drawable.Drawable foreground;
     boolean foregroundBoundsChanged;
    private int foregroundGravity;
    protected boolean mForegroundInPadding;
    private final android.graphics.Rect overlayBounds;
    private final android.graphics.Rect selfBounds;

    public void ForegroundLinearLayout(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.internal.ForegroundLinearLayout(v2, v0); */ com.google.android.material.internal.ForegroundLinearLayout.<init>(v1, v2, v0);
        return;
    }

    public void ForegroundLinearLayout(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new com.google.android.material.internal.ForegroundLinearLayout(v2, v3, v0); */ com.google.android.material.internal.ForegroundLinearLayout.<init>(v1, v2, v3, v0);
        return;
    }

    public void ForegroundLinearLayout(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v8 = /* new androidx.appcompat.widget.LinearLayoutCompat(v9, v10, v11); */ androidx.appcompat.widget.LinearLayoutCompat.<init>(v8, v9, v10, v11);
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v8.selfBounds = v0; // android.graphics.Rect
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v8.overlayBounds = v0; // android.graphics.Rect
        v0 = 119;
        v8.foregroundGravity = v0; // int
        v0 = 1;
        v8.mForegroundInPadding = v0; // boolean
        v1 = 0;
        v8.foregroundBoundsChanged = v1; // boolean
        v4 = com.google.android.material.R$styleable.ForegroundLinearLayout; // static int[]
        v7 = new int[v1];
        v6 = 0;
        v2 = v9;
        v3 = v10;
        v5 = v11;
        result = com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(v2, v3, v4, v5, v6, v7); // android.content.res.TypedArray
        v1 = result;
        v2 = com.google.android.material.R$styleable.ForegroundLinearLayout_android_foregroundGravity; // static int
        v3 = v8.foregroundGravity; // int
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v1, v2, v3);
        v2 = result;
        v8.foregroundGravity = v2; // int
        v2 = com.google.android.material.R$styleable.ForegroundLinearLayout_android_foreground; // static int
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v1, v2);
        v2 = result;
        if (v2 == null) goto L_0088;
        com.google.android.material.internal.ForegroundLinearLayout.setForeground(v8, v2);
        v3 = com.google.android.material.R$styleable.ForegroundLinearLayout_foregroundInsidePadding; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v1, v3, v0);
        v0 = result;
        v8.mForegroundInPadding = v0; // boolean
        android.content.res.TypedArray.recycle(v1);
        return;
    }

    public void method_40831() {
        v9 = this;
        v10 = v15;
        androidx.appcompat.widget.LinearLayoutCompat.draw(v9, v10);
        v0 = v9.foreground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_00bc;
        v0 = v9.foreground; // android.graphics.drawable.Drawable
        v1 = v9.foregroundBoundsChanged; // boolean
        if (v1 == null) goto L_00b6;
        v1 = 0;
        v9.foregroundBoundsChanged = v1; // boolean
        v2 = v9.selfBounds; // android.graphics.Rect
        v3 = v9.overlayBounds; // android.graphics.Rect
        // virtual: com.google.android.material.internal.ForegroundLinearLayout.getRight -> int
        result = com.google.android.material.internal.ForegroundLinearLayout.getRight(v9);
        v4 = result;
        // virtual: com.google.android.material.internal.ForegroundLinearLayout.getLeft -> int
        result = com.google.android.material.internal.ForegroundLinearLayout.getLeft(v9);
        v5 = result;
        v4 -= v5;
        // virtual: com.google.android.material.internal.ForegroundLinearLayout.getBottom -> int
        result = com.google.android.material.internal.ForegroundLinearLayout.getBottom(v9);
        v5 = result;
        // virtual: com.google.android.material.internal.ForegroundLinearLayout.getTop -> int
        result = com.google.android.material.internal.ForegroundLinearLayout.getTop(v9);
        v6 = result;
        v5 -= v6;
        v6 = v9.mForegroundInPadding; // boolean
        if (v6 == null) goto L_0066;
        android.graphics.Rect.set(v2, v1, v1, v4, v5);
        goto L_0096;
        // virtual: com.google.android.material.internal.ForegroundLinearLayout.getPaddingLeft -> int
        result = com.google.android.material.internal.ForegroundLinearLayout.getPaddingLeft(v9);
        v1 = result;
        // virtual: com.google.android.material.internal.ForegroundLinearLayout.getPaddingTop -> int
        result = com.google.android.material.internal.ForegroundLinearLayout.getPaddingTop(v9);
        v6 = result;
        // virtual: com.google.android.material.internal.ForegroundLinearLayout.getPaddingRight -> int
        result = com.google.android.material.internal.ForegroundLinearLayout.getPaddingRight(v9);
        v7 = result;
        v7 = v4 - v7;
        // virtual: com.google.android.material.internal.ForegroundLinearLayout.getPaddingBottom -> int
        result = com.google.android.material.internal.ForegroundLinearLayout.getPaddingBottom(v9);
        v8 = result;
        v8 = v5 - v8;
        android.graphics.Rect.set(v2, v1, v6, v7, v8);
        v1 = v9.foregroundGravity; // int
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v0);
        v6 = result;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v0);
        v7 = result;
        android.view.Gravity.apply(v1, v6, v7, v2, v3);
        android.graphics.drawable.Drawable.setBounds(v0, v3);
        android.graphics.drawable.Drawable.draw(v0, v10);
        return;
    }

    public void method_40832() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        androidx.appcompat.widget.LinearLayoutCompat.drawableHotspotChanged(v1, v2, v3);
        v0 = v1.foreground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0020;
        android.graphics.drawable.Drawable.setHotspot(v0, v2, v3);
        return;
    }

    protected void method_40833() {
        v2 = this;
        androidx.appcompat.widget.LinearLayoutCompat.drawableStateChanged(v2);
        v0 = v2.foreground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0030;
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v0);
        v0 = result;
        if (v0 == null) goto L_0030;
        v0 = v2.foreground; // android.graphics.drawable.Drawable
        // virtual: com.google.android.material.internal.ForegroundLinearLayout.getDrawableState -> int[]
        result = com.google.android.material.internal.ForegroundLinearLayout.getDrawableState(v2);
        v1 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v1);
        return;
    }

    public void method_40836() {
        v1 = this;
        v0 = v1.foreground; // android.graphics.drawable.Drawable
        return v0;
    }

    public void method_40837() {
        v1 = this;
        v0 = v1.foregroundGravity; // int
        return v0;
    }

    public void method_40846() {
        v1 = this;
        androidx.appcompat.widget.LinearLayoutCompat.jumpDrawablesToCurrentState(v1);
        v0 = v1.foreground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0018;
        android.graphics.drawable.Drawable.jumpToCurrentState(v0);
        return;
    }

    protected void method_40848() {
        v1 = this;
        v2 = v11;
        v3 = v12;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        androidx.appcompat.widget.LinearLayoutCompat.onLayout(v1, v2, v3, v4, v5, v6);
        v0 = v1.foregroundBoundsChanged; // boolean
        v0 |= v2;
        v1.foregroundBoundsChanged = v0; // boolean
        return;
    }

    protected void method_40849() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        androidx.appcompat.widget.LinearLayoutCompat.onSizeChanged(v1, v2, v3, v4, v5);
        v0 = 1;
        v1.foregroundBoundsChanged = v0; // boolean
        return;
    }

    public void method_40851() {
        v2 = this;
        v3 = v8;
        v0 = v2.foreground; // android.graphics.drawable.Drawable
        if (v0 == v3) goto L_008a;
        if (v0 == null) goto L_0026;
        v1 = 0;
        android.graphics.drawable.Drawable.setCallback(v0, v1);
        v0 = v2.foreground; // android.graphics.drawable.Drawable
        com.google.android.material.internal.ForegroundLinearLayout.unscheduleDrawable(v2, v0);
        v2.foreground = v3; // android.graphics.drawable.Drawable
        if (v3 == null) goto L_0076;
        v0 = 0;
        com.google.android.material.internal.ForegroundLinearLayout.setWillNotDraw(v2, v0);
        android.graphics.drawable.Drawable.setCallback(v3, v2);
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v3);
        v0 = result;
        if (v0 == null) goto L_0056;
        // virtual: com.google.android.material.internal.ForegroundLinearLayout.getDrawableState -> int[]
        result = com.google.android.material.internal.ForegroundLinearLayout.getDrawableState(v2);
        v0 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v3, v0);
        v0 = v2.foregroundGravity; // int
        v1 = 119;
        if (v0 != v1) goto L_007e;
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        // virtual: android.graphics.drawable.Drawable.getPadding -> boolean
        result = android.graphics.drawable.Drawable.getPadding(v3, v0);
        goto L_007e;
        v0 = 1;
        com.google.android.material.internal.ForegroundLinearLayout.setWillNotDraw(v2, v0);
        com.google.android.material.internal.ForegroundLinearLayout.requestLayout(v2);
        com.google.android.material.internal.ForegroundLinearLayout.invalidate(v2);
        return;
    }

    public void method_40852() {
        v2 = this;
        v3 = v8;
        v0 = v2.foregroundGravity; // int
        if (v0 == v3) goto L_005e;
        v0 = 8388615;
        v0 &= v3;
        if (v0 != null) goto L_0024;
        v0 = 8388611;
        v3 |= v0;
        v0 = v3 & 112;
        if (v0 != null) goto L_0030;
        v3 = v3 | 48;
        v2.foregroundGravity = v3; // int
        v0 = 119;
        if (v3 != v0) goto L_0058;
        v0 = v2.foreground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0058;
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v1 = v2.foreground; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getPadding -> boolean
        result = android.graphics.drawable.Drawable.getPadding(v1, v0);
        com.google.android.material.internal.ForegroundLinearLayout.requestLayout(v2);
        return;
    }

    protected void method_40855() {
        v1 = this;
        v2 = v7;
        // super: androidx.appcompat.widget.LinearLayoutCompat.verifyDrawable -> boolean
        result = androidx.appcompat.widget.LinearLayoutCompat.verifyDrawable(v1, v2);
        v0 = result;
        if (v0 != null) goto L_0026;
        v0 = v1.foreground; // android.graphics.drawable.Drawable
        if (v2 != v0) goto L_0020;
        goto L_0026;
        v0 = 0;
        goto L_0028;
        v0 = 1;
        return v0;
    }

}
