package com.google.android.material.internal;

// Decompiled from: Lcom/google/android/material/internal/ScrimInsetsFrameLayout;
public class ScrimInsetsFrameLayout extends android.widget.FrameLayout {


    // --- Instance Fields ---
     android.graphics.drawable.Drawable insetForeground;
     android.graphics.Rect insets;
    private android.graphics.Rect tempRect;

    public void ScrimInsetsFrameLayout(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.internal.ScrimInsetsFrameLayout(v2, v0); */ com.google.android.material.internal.ScrimInsetsFrameLayout.<init>(v1, v2, v0);
        return;
    }

    public void ScrimInsetsFrameLayout(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new com.google.android.material.internal.ScrimInsetsFrameLayout(v2, v3, v0); */ com.google.android.material.internal.ScrimInsetsFrameLayout.<init>(v1, v2, v3, v0);
        return;
    }

    public void ScrimInsetsFrameLayout(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v7 = /* new android.widget.FrameLayout(v8, v9, v10); */ android.widget.FrameLayout.<init>(v7, v8, v9, v10);
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v7.tempRect = v0; // android.graphics.Rect
        v3 = com.google.android.material.R$styleable.ScrimInsetsFrameLayout; // static int[]
        v5 = com.google.android.material.R$style.Widget_Design_ScrimInsetsFrameLayout; // static int
        v0 = 0;
        v6 = new int[v0];
        v1 = v8;
        v2 = v9;
        v4 = v10;
        result = com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(v1, v2, v3, v4, v5, v6); // android.content.res.TypedArray
        v0 = result;
        v1 = com.google.android.material.R$styleable.ScrimInsetsFrameLayout_insetForeground; // static int
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v0, v1);
        v1 = result;
        v7.insetForeground = v1; // android.graphics.drawable.Drawable
        android.content.res.TypedArray.recycle(v0);
        v1 = 1;
        com.google.android.material.internal.ScrimInsetsFrameLayout.setWillNotDraw(v7, v1);
        v1 = new com.google.android.material.internal.ScrimInsetsFrameLayout$1();
        v1 = /* new com.google.android.material.internal.ScrimInsetsFrameLayout$1(v7); */ com.google.android.material.internal.ScrimInsetsFrameLayout$1.<init>(v1, v7);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(v7, v1);
        return;
    }

    public void method_41181() {
        v8 = this;
        v9 = v14;
        android.widget.FrameLayout.draw(v8, v9);
        // virtual: com.google.android.material.internal.ScrimInsetsFrameLayout.getWidth -> int
        result = com.google.android.material.internal.ScrimInsetsFrameLayout.getWidth(v8);
        v0 = result;
        // virtual: com.google.android.material.internal.ScrimInsetsFrameLayout.getHeight -> int
        result = com.google.android.material.internal.ScrimInsetsFrameLayout.getHeight(v8);
        v1 = result;
        v2 = v8.insets; // android.graphics.Rect
        if (v2 == null) goto L_0130;
        v2 = v8.insetForeground; // android.graphics.drawable.Drawable
        if (v2 == null) goto L_0130;
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v9);
        v2 = result;
        // virtual: com.google.android.material.internal.ScrimInsetsFrameLayout.getScrollX -> int
        result = com.google.android.material.internal.ScrimInsetsFrameLayout.getScrollX(v8);
        v3 = result;
        v3 = (float) v3;
        // virtual: com.google.android.material.internal.ScrimInsetsFrameLayout.getScrollY -> int
        result = com.google.android.material.internal.ScrimInsetsFrameLayout.getScrollY(v8);
        v4 = result;
        v4 = (float) v4;
        android.graphics.Canvas.translate(v9, v3, v4);
        v3 = v8.tempRect; // android.graphics.Rect
        v4 = v8.insets; // android.graphics.Rect
        v4 = v4.top; // int
        v5 = 0;
        android.graphics.Rect.set(v3, v5, v5, v0, v4);
        v3 = v8.insetForeground; // android.graphics.drawable.Drawable
        v4 = v8.tempRect; // android.graphics.Rect
        android.graphics.drawable.Drawable.setBounds(v3, v4);
        v3 = v8.insetForeground; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v3, v9);
        v3 = v8.tempRect; // android.graphics.Rect
        v4 = v8.insets; // android.graphics.Rect
        v4 = v4.bottom; // int
        v4 = v1 - v4;
        android.graphics.Rect.set(v3, v5, v4, v0, v1);
        v3 = v8.insetForeground; // android.graphics.drawable.Drawable
        v4 = v8.tempRect; // android.graphics.Rect
        android.graphics.drawable.Drawable.setBounds(v3, v4);
        v3 = v8.insetForeground; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v3, v9);
        v3 = v8.tempRect; // android.graphics.Rect
        v4 = v8.insets; // android.graphics.Rect
        v4 = v4.top; // int
        v6 = v8.insets; // android.graphics.Rect
        v6 = v6.left; // int
        v7 = v8.insets; // android.graphics.Rect
        v7 = v7.bottom; // int
        v7 = v1 - v7;
        android.graphics.Rect.set(v3, v5, v4, v6, v7);
        v3 = v8.insetForeground; // android.graphics.drawable.Drawable
        v4 = v8.tempRect; // android.graphics.Rect
        android.graphics.drawable.Drawable.setBounds(v3, v4);
        v3 = v8.insetForeground; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v3, v9);
        v3 = v8.tempRect; // android.graphics.Rect
        v4 = v8.insets; // android.graphics.Rect
        v4 = v4.right; // int
        v4 = v0 - v4;
        v5 = v8.insets; // android.graphics.Rect
        v5 = v5.top; // int
        v6 = v8.insets; // android.graphics.Rect
        v6 = v6.bottom; // int
        v6 = v1 - v6;
        android.graphics.Rect.set(v3, v4, v5, v0, v6);
        v3 = v8.insetForeground; // android.graphics.drawable.Drawable
        v4 = v8.tempRect; // android.graphics.Rect
        android.graphics.drawable.Drawable.setBounds(v3, v4);
        v3 = v8.insetForeground; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v3, v9);
        android.graphics.Canvas.restoreToCount(v9, v2);
        return;
    }

    protected void method_41186() {
        v1 = this;
        android.widget.FrameLayout.onAttachedToWindow(v1);
        v0 = v1.insetForeground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0018;
        android.graphics.drawable.Drawable.setCallback(v0, v1);
        return;
    }

    protected void method_41187() {
        v2 = this;
        android.widget.FrameLayout.onDetachedFromWindow(v2);
        v0 = v2.insetForeground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        v1 = 0;
        android.graphics.drawable.Drawable.setCallback(v0, v1);
        return;
    }

    protected void method_41188() {
        v0 = this;
        v1 = v6;
        return;
    }

}
