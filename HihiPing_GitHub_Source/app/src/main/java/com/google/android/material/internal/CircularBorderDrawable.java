package com.google.android.material.internal;

// Decompiled from: Lcom/google/android/material/internal/CircularBorderDrawable;
public class CircularBorderDrawable extends android.graphics.drawable.Drawable {

    // --- Static Fields ---
    private static final float DRAW_STROKE_WIDTH_MULTIPLE;

    // --- Instance Fields ---
    private android.content.res.ColorStateList borderTint;
     float borderWidth;
    private int bottomInnerStrokeColor;
    private int bottomOuterStrokeColor;
    private int currentBorderTintColor;
    private boolean invalidateShader;
    final android.graphics.Paint paint;
    final android.graphics.Rect rect;
    final android.graphics.RectF rectF;
    private float rotation;
    final com.google.android.material.internal.CircularBorderDrawable$CircularBorderState state;
    private int topInnerStrokeColor;
    private int topOuterStrokeColor;

    public void CircularBorderDrawable() {
        v2 = this;
        v2 = /* new android.graphics.drawable.Drawable(); */ android.graphics.drawable.Drawable.<init>(v2);
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v2.rect = v0; // android.graphics.Rect
        v0 = new android.graphics.RectF();
        v0 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v0);
        v2.rectF = v0; // android.graphics.RectF
        v0 = new com.google.android.material.internal.CircularBorderDrawable$CircularBorderState();
        v1 = 0;
        v0 = /* new com.google.android.material.internal.CircularBorderDrawable$CircularBorderState(v2, v1); */ com.google.android.material.internal.CircularBorderDrawable$CircularBorderState.<init>(v0, v2, v1);
        v2.state = v0; // com.google.android.material.internal.CircularBorderDrawable$CircularBorderState
        v0 = 1;
        v2.invalidateShader = v0; // boolean
        v1 = new android.graphics.Paint();
        v1 = /* new android.graphics.Paint(v0); */ android.graphics.Paint.<init>(v1, v0);
        v2.paint = v1; // android.graphics.Paint
        v0 = android.graphics.Paint$Style.STROKE; // static android.graphics.Paint$Style
        android.graphics.Paint.setStyle(v1, v0);
        return;
    }

    private android.graphics.Shader createGradientShader() {
        v13 = this;
        v0 = v13.rect; // android.graphics.Rect
        com.google.android.material.internal.CircularBorderDrawable.copyBounds(v13, v0);
        v1 = v13.borderWidth; // float
        // virtual: android.graphics.Rect.height -> int
        result = android.graphics.Rect.height(v0);
        v2 = result;
        v2 = (float) v2;
        v1 /= v2;
        v2 = 6;
        v11 = new int[v2];
        v3 = v13.topOuterStrokeColor; // int
        v4 = v13.currentBorderTintColor; // int
        // static: androidx.core.graphics.ColorUtils.compositeColors -> int
        result = androidx.core.graphics.ColorUtils.compositeColors(v3, v4);
        v3 = result;
        v4 = 0;
        v0[v11] = v3;
        v3 = v13.topInnerStrokeColor; // int
        v5 = v13.currentBorderTintColor; // int
        // static: androidx.core.graphics.ColorUtils.compositeColors -> int
        result = androidx.core.graphics.ColorUtils.compositeColors(v3, v5);
        v3 = result;
        v5 = 1;
        v0[v11] = v3;
        v3 = v13.topInnerStrokeColor; // int
        // static: androidx.core.graphics.ColorUtils.setAlphaComponent -> int
        result = androidx.core.graphics.ColorUtils.setAlphaComponent(v3, v4);
        v3 = result;
        v6 = v13.currentBorderTintColor; // int
        // static: androidx.core.graphics.ColorUtils.compositeColors -> int
        result = androidx.core.graphics.ColorUtils.compositeColors(v3, v6);
        v3 = result;
        v6 = 2;
        v0[v11] = v3;
        v3 = v13.bottomInnerStrokeColor; // int
        // static: androidx.core.graphics.ColorUtils.setAlphaComponent -> int
        result = androidx.core.graphics.ColorUtils.setAlphaComponent(v3, v4);
        v3 = result;
        v7 = v13.currentBorderTintColor; // int
        // static: androidx.core.graphics.ColorUtils.compositeColors -> int
        result = androidx.core.graphics.ColorUtils.compositeColors(v3, v7);
        v3 = result;
        v7 = 3;
        v0[v11] = v3;
        v3 = v13.bottomInnerStrokeColor; // int
        v8 = v13.currentBorderTintColor; // int
        // static: androidx.core.graphics.ColorUtils.compositeColors -> int
        result = androidx.core.graphics.ColorUtils.compositeColors(v3, v8);
        v3 = result;
        v8 = 4;
        v0[v11] = v3;
        v3 = v13.bottomOuterStrokeColor; // int
        v9 = v13.currentBorderTintColor; // int
        // static: androidx.core.graphics.ColorUtils.compositeColors -> int
        result = androidx.core.graphics.ColorUtils.compositeColors(v3, v9);
        v3 = result;
        v9 = 5;
        v0[v11] = v3;
        v2 = new float[v2];
        v3 = 0;
        v0[v2] = v3;
        v0[v2] = v1;
        v3 = 0.5f; // 0x3f000000
        v0[v2] = v3;
        v0[v2] = v3;
        v3 = 1.0f; // 0x3f800000
        v4 = v3 - v1;
        v0[v2] = v4;
        v0[v2] = v3;
        v12 = new android.graphics.LinearGradient();
        v3 = v0.top; // int
        v5 = (float) v3;
        v3 = v0.bottom; // int
        v7 = (float) v3;
        v10 = android.graphics.Shader$TileMode.CLAMP; // static android.graphics.Shader$TileMode
        v4 = 0;
        v6 = 0;
        v3 = v12;
        v8 = v11;
        v9 = v2;
        android.graphics.LinearGradient.<init>(v3, v4, v5, v6, v7, v8, v9, v10);
        return v12;
    }

    public void method_40611() {
        v5 = this;
        v6 = v11;
        v0 = v5.invalidateShader; // boolean
        if (v0 == null) goto L_0028;
        v0 = v5.paint; // android.graphics.Paint
        // direct: com.google.android.material.internal.CircularBorderDrawable.createGradientShader -> android.graphics.Shader
        result = com.google.android.material.internal.CircularBorderDrawable.createGradientShader(v5);
        v1 = result;
        // virtual: android.graphics.Paint.setShader -> android.graphics.Shader
        result = android.graphics.Paint.setShader(v0, v1);
        v0 = 0;
        v5.invalidateShader = v0; // boolean
        v0 = v5.paint; // android.graphics.Paint
        // virtual: android.graphics.Paint.getStrokeWidth -> float
        result = android.graphics.Paint.getStrokeWidth(v0);
        v0 = result;
        v1 = 2.0f; // 0x40000000
        v0 /= v1;
        v1 = v5.rectF; // android.graphics.RectF
        v2 = v5.rect; // android.graphics.Rect
        com.google.android.material.internal.CircularBorderDrawable.copyBounds(v5, v2);
        v2 = v5.rect; // android.graphics.Rect
        android.graphics.RectF.set(v1, v2);
        v2 = v1.left; // float
        v2 += v0;
        v1.left = v2; // float
        v2 = v1.top; // float
        v2 += v0;
        v1.top = v2; // float
        v2 = v1.right; // float
        v2 -= v0;
        v1.right = v2; // float
        v2 = v1.bottom; // float
        v2 -= v0;
        v1.bottom = v2; // float
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v6);
        v2 = v5.rotation; // float
        // virtual: android.graphics.RectF.centerX -> float
        result = android.graphics.RectF.centerX(v1);
        v3 = result;
        // virtual: android.graphics.RectF.centerY -> float
        result = android.graphics.RectF.centerY(v1);
        v4 = result;
        android.graphics.Canvas.rotate(v6, v2, v3, v4);
        v2 = v5.paint; // android.graphics.Paint
        android.graphics.Canvas.drawOval(v6, v1, v2);
        android.graphics.Canvas.restore(v6);
        return;
    }

    public void method_40612() {
        v1 = this;
        v0 = v1.state; // com.google.android.material.internal.CircularBorderDrawable$CircularBorderState
        return v0;
    }

    public void method_40613() {
        v2 = this;
        v0 = v2.borderWidth; // float
        v1 = 0;
        v0 = cmpl-float(v0, v1);
        if (v0 <= 0) goto L_0018;
        v0 = -3;
        goto L_001a;
        v0 = -2;
        return v0;
    }

    public void method_40614() {
        v2 = this;
        v3 = v8;
        v0 = v2.borderWidth; // float
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v0);
        v0 = result;
        android.graphics.Rect.set(v3, v0, v0, v0, v0);
        v1 = 1;
        return v1;
    }

    public void method_40617() {
        v1 = this;
        v0 = v1.borderTint; // android.content.res.ColorStateList
        if (v0 == null) goto L_0018;
        // virtual: android.content.res.ColorStateList.isStateful -> boolean
        result = android.content.res.ColorStateList.isStateful(v0);
        v0 = result;
        if (v0 != null) goto L_0024;
        // super: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v1);
        v0 = result;
        if (v0 == null) goto L_002a;
        v0 = 1;
        goto L_002c;
        v0 = 0;
        return v0;
    }

    protected void method_40618() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        v1.invalidateShader = v0; // boolean
        return;
    }

    protected void method_40619() {
        v2 = this;
        v3 = v8;
        v0 = v2.borderTint; // android.content.res.ColorStateList
        if (v0 == null) goto L_002e;
        v1 = v2.currentBorderTintColor; // int
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v0, v3, v1);
        v0 = result;
        v1 = v2.currentBorderTintColor; // int
        if (v0 == v1) goto L_002e;
        v1 = 1;
        v2.invalidateShader = v1; // boolean
        v2.currentBorderTintColor = v0; // int
        v0 = v2.invalidateShader; // boolean
        if (v0 == null) goto L_003c;
        com.google.android.material.internal.CircularBorderDrawable.invalidateSelf(v2);
        v0 = v2.invalidateShader; // boolean
        return v0;
    }

    public void method_40620() {
        v1 = this;
        v2 = v7;
        v0 = v1.paint; // android.graphics.Paint
        android.graphics.Paint.setAlpha(v0, v2);
        com.google.android.material.internal.CircularBorderDrawable.invalidateSelf(v1);
        return;
    }

    public void method_40621() {
        v2 = this;
        v3 = v8;
        if (v3 == null) goto L_0024;
        // virtual: com.google.android.material.internal.CircularBorderDrawable.getState -> int[]
        result = com.google.android.material.internal.CircularBorderDrawable.getState(v2);
        v0 = result;
        v1 = v2.currentBorderTintColor; // int
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v3, v0, v1);
        v0 = result;
        v2.currentBorderTintColor = v0; // int
        v2.borderTint = v3; // android.content.res.ColorStateList
        v0 = 1;
        v2.invalidateShader = v0; // boolean
        com.google.android.material.internal.CircularBorderDrawable.invalidateSelf(v2);
        return;
    }

    public void method_40622() {
        v2 = this;
        v3 = v8;
        v0 = v2.borderWidth; // float
        v0 = cmpl-float(v0, v3);
        if (v0 == null) goto L_0038;
        v2.borderWidth = v3; // float
        v0 = v2.paint; // android.graphics.Paint
        v1 = 1068149139;
        v1 = v1 * v3;
        android.graphics.Paint.setStrokeWidth(v0, v1);
        v0 = 1;
        v2.invalidateShader = v0; // boolean
        com.google.android.material.internal.CircularBorderDrawable.invalidateSelf(v2);
        return;
    }

    public void method_40623() {
        v1 = this;
        v2 = v7;
        v0 = v1.paint; // android.graphics.Paint
        // virtual: android.graphics.Paint.setColorFilter -> android.graphics.ColorFilter
        result = android.graphics.Paint.setColorFilter(v0, v2);
        com.google.android.material.internal.CircularBorderDrawable.invalidateSelf(v1);
        return;
    }

    public void method_40624() {
        v0 = this;
        v1 = v9;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v0.topOuterStrokeColor = v1; // int
        v0.topInnerStrokeColor = v2; // int
        v0.bottomOuterStrokeColor = v3; // int
        v0.bottomInnerStrokeColor = v4; // int
        return;
    }

    public final void method_40625() {
        v1 = this;
        v2 = v7;
        v0 = v1.rotation; // float
        v0 = cmpl-float(v2, v0);
        if (v0 == null) goto L_001e;
        v1.rotation = v2; // float
        com.google.android.material.internal.CircularBorderDrawable.invalidateSelf(v1);
        return;
    }

}
