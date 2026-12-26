package com.google.android.material.shadow;

// Decompiled from: Lcom/google/android/material/shadow/ShadowDrawableWrapper;
public class ShadowDrawableWrapper extends androidx.appcompat.graphics.drawable.DrawableWrapper {

    // --- Static Fields ---
    static final double COS_45;
    static final float SHADOW_BOTTOM_SCALE;
    static final float SHADOW_HORIZ_SCALE;
    static final float SHADOW_MULTIPLIER;
    static final float SHADOW_TOP_SCALE;

    // --- Instance Fields ---
    private boolean addPaddingForCorners;
    final android.graphics.RectF contentBounds;
     float cornerRadius;
    final android.graphics.Paint cornerShadowPaint;
     android.graphics.Path cornerShadowPath;
    private boolean dirty;
    final android.graphics.Paint edgeShadowPaint;
     float maxShadowSize;
    private boolean printedShadowClipWarning;
     float rawMaxShadowSize;
     float rawShadowSize;
    private float rotation;
    private final int shadowEndColor;
    private final int shadowMiddleColor;
     float shadowSize;
    private final int shadowStartColor;

    static {
        v0 = 4631530004285489152L;
        // static: java.lang.Math.toRadians -> double
        result = java.lang.Math.toRadians(v0, v1);
        v0 = result;
        // static: java.lang.Math.cos -> double
        result = java.lang.Math.cos(v0, v1);
        v0 = result;
        com.google.android.material.shadow.ShadowDrawableWrapper.COS_45 = v0; // static double
        return;
    }

    public void ShadowDrawableWrapper(android.content.Context p0, android.graphics.drawable.Drawable p1, float p2, float p3, float p4) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v8 = p4;
        v3 = /* new androidx.appcompat.graphics.drawable.DrawableWrapper(v5); */ androidx.appcompat.graphics.drawable.DrawableWrapper.<init>(v3, v5);
        v0 = 1;
        v3.dirty = v0; // boolean
        v3.addPaddingForCorners = v0; // boolean
        v0 = 0;
        v3.printedShadowClipWarning = v0; // boolean
        v1 = com.google.android.material.R$color.design_fab_shadow_start_color; // static int
        // static: androidx.core.content.ContextCompat.getColor -> int
        result = androidx.core.content.ContextCompat.getColor(v4, v1);
        v1 = result;
        v3.shadowStartColor = v1; // int
        v1 = com.google.android.material.R$color.design_fab_shadow_mid_color; // static int
        // static: androidx.core.content.ContextCompat.getColor -> int
        result = androidx.core.content.ContextCompat.getColor(v4, v1);
        v1 = result;
        v3.shadowMiddleColor = v1; // int
        v1 = com.google.android.material.R$color.design_fab_shadow_end_color; // static int
        // static: androidx.core.content.ContextCompat.getColor -> int
        result = androidx.core.content.ContextCompat.getColor(v4, v1);
        v1 = result;
        v3.shadowEndColor = v1; // int
        v1 = new android.graphics.Paint();
        v2 = 5;
        v1 = /* new android.graphics.Paint(v2); */ android.graphics.Paint.<init>(v1, v2);
        v3.cornerShadowPaint = v1; // android.graphics.Paint
        v2 = android.graphics.Paint$Style.FILL; // static android.graphics.Paint$Style
        android.graphics.Paint.setStyle(v1, v2);
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v6);
        v2 = result;
        v2 = (float) v2;
        v3.cornerRadius = v2; // float
        v2 = new android.graphics.RectF();
        v2 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v2);
        v3.contentBounds = v2; // android.graphics.RectF
        v2 = new android.graphics.Paint();
        v2 = /* new android.graphics.Paint(v1); */ android.graphics.Paint.<init>(v2, v1);
        v3.edgeShadowPaint = v2; // android.graphics.Paint
        android.graphics.Paint.setAntiAlias(v2, v0);
        com.google.android.material.shadow.ShadowDrawableWrapper.setShadowSize(v3, v7, v8);
        return;
    }

    private void buildComponents(android.graphics.Rect p0) {
        v6 = this;
        v7 = p0;
        v0 = v6.rawMaxShadowSize; // float
        v1 = 1.5f; // 0x3fc00000
        v0 = v0 * v1;
        v1 = v6.contentBounds; // android.graphics.RectF
        v2 = v7.left; // int
        v2 = (float) v2;
        v3 = v6.rawMaxShadowSize; // float
        v2 += v3;
        v3 = v7.top; // int
        v3 = (float) v3;
        v3 += v0;
        v4 = v7.right; // int
        v4 = (float) v4;
        v5 = v6.rawMaxShadowSize; // float
        v4 -= v5;
        v5 = v7.bottom; // int
        v5 = (float) v5;
        v5 -= v0;
        android.graphics.RectF.set(v1, v2, v3, v4, v5);
        // virtual: com.google.android.material.shadow.ShadowDrawableWrapper.getWrappedDrawable -> android.graphics.drawable.Drawable
        result = com.google.android.material.shadow.ShadowDrawableWrapper.getWrappedDrawable(v6);
        v1 = result;
        v2 = v6.contentBounds; // android.graphics.RectF
        v2 = v2.left; // float
        v2 = (int) v2;
        v3 = v6.contentBounds; // android.graphics.RectF
        v3 = v3.top; // float
        v3 = (int) v3;
        v4 = v6.contentBounds; // android.graphics.RectF
        v4 = v4.right; // float
        v4 = (int) v4;
        v5 = v6.contentBounds; // android.graphics.RectF
        v5 = v5.bottom; // float
        v5 = (int) v5;
        android.graphics.drawable.Drawable.setBounds(v1, v2, v3, v4, v5);
        com.google.android.material.shadow.ShadowDrawableWrapper.buildShadowCorners(v6);
        return;
    }

    private void buildShadowCorners() {
        v27 = this;
        v0 = v27;
        v1 = new android.graphics.RectF();
        v2 = v0.cornerRadius; // float
        v3 = -v2;
        v4 = -v2;
        v1 = /* new android.graphics.RectF(v3, v4, v2, v2); */ android.graphics.RectF.<init>(v1, v3, v4, v2, v2);
        v2 = new android.graphics.RectF();
        v2 = /* new android.graphics.RectF(v1); */ android.graphics.RectF.<init>(v2, v1);
        v3 = v0.shadowSize; // float
        v4 = -v3;
        v3 = -v3;
        android.graphics.RectF.inset(v2, v4, v3);
        v3 = v0.cornerShadowPath; // android.graphics.Path
        if (v3 != null) goto L_004c;
        v3 = new android.graphics.Path();
        v3 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v3);
        v0.cornerShadowPath = v3; // android.graphics.Path
        goto L_0052;
        android.graphics.Path.reset(v3);
        v3 = v0.cornerShadowPath; // android.graphics.Path
        v4 = android.graphics.Path$FillType.EVEN_ODD; // static android.graphics.Path$FillType
        android.graphics.Path.setFillType(v3, v4);
        v3 = v0.cornerShadowPath; // android.graphics.Path
        v4 = v0.cornerRadius; // float
        v4 = -v4;
        v5 = 0;
        android.graphics.Path.moveTo(v3, v4, v5);
        v3 = v0.cornerShadowPath; // android.graphics.Path
        v4 = v0.shadowSize; // float
        v4 = -v4;
        android.graphics.Path.rLineTo(v3, v4, v5);
        v3 = v0.cornerShadowPath; // android.graphics.Path
        v4 = 180.0f; // 0x43340000
        v6 = 90.0f; // 0x42b40000
        v7 = 0;
        android.graphics.Path.arcTo(v3, v2, v4, v6, v7);
        v3 = v0.cornerShadowPath; // android.graphics.Path
        v4 = 270.0f; // 0x43870000
        v6 = -90.0f; // 0xc2b40000
        android.graphics.Path.arcTo(v3, v1, v4, v6, v7);
        v3 = v0.cornerShadowPath; // android.graphics.Path
        android.graphics.Path.close(v3);
        v3 = v2.top; // float
        v3 = -v3;
        v4 = 2;
        v6 = 1;
        v15 = 3;
        v8 = cmpl-float(v3, v5);
        if (v8 <= 0) goto L_0144;
        v8 = v0.cornerRadius; // float
        v16 = v8 / v3;
        v8 = 1.0f; // 0x3f800000
        v9 = v8 - v16;
        v10 = 2.0f; // 0x40000000
        v9 /= v10;
        v17 = v16 + v9;
        v14 = v0.cornerShadowPaint; // android.graphics.Paint
        v13 = new android.graphics.RadialGradient();
        v9 = 0;
        v11 = 4;
        v12 = new int[v11];
        v0[v12] = v7;
        v10 = v0.shadowStartColor; // int
        v0[v12] = v10;
        v10 = v0.shadowMiddleColor; // int
        v0[v12] = v10;
        v10 = v0.shadowEndColor; // int
        v0[v12] = v10;
        v11 = new float[v11];
        v0[v11] = v5;
        v1[v11] = v0;
        v1[v11] = v1;
        v0[v11] = v8;
        v5 = android.graphics.Shader$TileMode.CLAMP; // static android.graphics.Shader$TileMode
        v8 = v13;
        v10 = 0;
        v18 = v11;
        v11 = v3;
        v4 = v13;
        v13 = v18;
        v6 = v14;
        v14 = v5;
        android.graphics.RadialGradient.<init>(v8, v9, v10, v11, v12, v13, v14);
        // virtual: android.graphics.Paint.setShader -> android.graphics.Shader
        result = android.graphics.Paint.setShader(v6, v4);
        v4 = v0.edgeShadowPaint; // android.graphics.Paint
        v5 = new android.graphics.LinearGradient();
        v20 = 0;
        v6 = v1.top; // float
        v22 = 0;
        v8 = v2.top; // float
        v9 = new int[v15];
        v10 = v0.shadowStartColor; // int
        v0[v9] = v10;
        v10 = v0.shadowMiddleColor; // int
        v11 = 1;
        v0[v9] = v10;
        v10 = v0.shadowEndColor; // int
        v11 = 2;
        v0[v9] = v10;
        v10 = new float[v15];
        // fill-array-data v10
        v26 = android.graphics.Shader$TileMode.CLAMP; // static android.graphics.Shader$TileMode
        v19 = v5;
        v21 = v6;
        v23 = v8;
        v24 = v9;
        v25 = v10;
        android.graphics.LinearGradient.<init>(v19, v20, v21, v22, v23, v24, v25, v26);
        // virtual: android.graphics.Paint.setShader -> android.graphics.Shader
        result = android.graphics.Paint.setShader(v4, v5);
        v4 = v0.edgeShadowPaint; // android.graphics.Paint
        android.graphics.Paint.setAntiAlias(v4, v7);
        return;
        v0 = v0;
        v0 = v0;
        v15 = -v3;
    }

    public static float calculateHorizontalPadding(float p0, float p1, boolean p2) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        if (v8 == null) goto L_0028;
        v0 = (double) v6;
        v2 = 4607182418800017408L;
        v4 = com.google.android.material.shadow.ShadowDrawableWrapper.COS_45; // static double
        v2 -= v4;
        v4 = (double) v7;
        v2 = v2 * v4;
        v0 += v2;
        v0 = (float) v0;
        return v0;
        return v6;
    }

    public static float calculateVerticalPadding(float p0, float p1, boolean p2) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v0 = 1.5f; // 0x3fc00000
        if (v8 == null) goto L_0030;
        v0 = v0 * v6;
        v0 = (double) v0;
        v2 = 4607182418800017408L;
        v4 = com.google.android.material.shadow.ShadowDrawableWrapper.COS_45; // static double
        v2 -= v4;
        v4 = (double) v7;
        v2 = v2 * v4;
        v0 += v2;
        v0 = (float) v0;
        return v0;
        v0 = v0 * v6;
        return v0;
    }

    private void drawShadow(android.graphics.Canvas p0) {
        v24 = this;
        v25 = p0;
        v0 = v24;
        v7 = v25;
        result = android.graphics.Canvas.save(v25); // int
        v8 = result;
        v1 = v0.rotation; // float
        v2 = v0.contentBounds; // android.graphics.RectF
        // virtual: android.graphics.RectF.centerX -> float
        result = android.graphics.RectF.centerX(v2);
        v2 = result;
        v3 = v0.contentBounds; // android.graphics.RectF
        // virtual: android.graphics.RectF.centerY -> float
        result = android.graphics.RectF.centerY(v3);
        v3 = result;
        android.graphics.Canvas.rotate(v7, v1, v2, v3);
        v1 = v0.cornerRadius; // float
        v1 = -v1;
        v2 = v0.shadowSize; // float
        v9 = v1 - v2;
        v10 = v0.cornerRadius; // float
        v1 = v0.contentBounds; // android.graphics.RectF
        // virtual: android.graphics.RectF.width -> float
        result = android.graphics.RectF.width(v1);
        v1 = result;
        v11 = 2.0f; // 0x40000000
        v2 = v10 * v11;
        v1 -= v2;
        v2 = 1;
        v3 = 0;
        v4 = 0;
        v1 = cmpl-float(v1, v4);
        if (v1 <= 0) goto L_0076;
        v1 = 1;
        goto L_0078;
        v1 = 0;
        v12 = v1;
        v1 = v0.contentBounds; // android.graphics.RectF
        // virtual: android.graphics.RectF.height -> float
        result = android.graphics.RectF.height(v1);
        v1 = result;
        v5 = v10 * v11;
        v1 -= v5;
        v1 = cmpl-float(v1, v4);
        if (v1 <= 0) goto L_0098;
        goto L_009a;
        v2 = 0;
        v13 = v2;
        v1 = v0.rawShadowSize; // float
        v2 = 0.25f; // 0x3e800000
        v2 = v2 * v1;
        v14 = v1 - v2;
        v2 = 0.5f; // 0x3f000000
        v2 = v2 * v1;
        v15 = v1 - v2;
        v6 = 1.0f; // 0x3f800000
        v2 = v1 * v6;
        v16 = v1 - v2;
        v1 = v10 + v15;
        v5 = v10 / v1;
        v1 = v10 + v14;
        v4 = v10 / v1;
        v1 = v10 + v16;
        v3 = v10 / v1;
        result = android.graphics.Canvas.save(v25); // int
        v2 = result;
        v1 = v0.contentBounds; // android.graphics.RectF
        v1 = v1.left; // float
        v1 += v10;
        v11 = v0.contentBounds; // android.graphics.RectF
        v11 = v11.top; // float
        v11 += v10;
        android.graphics.Canvas.translate(v7, v1, v11);
        android.graphics.Canvas.scale(v7, v5, v4);
        v1 = v0.cornerShadowPath; // android.graphics.Path
        v11 = v0.cornerShadowPaint; // android.graphics.Paint
        android.graphics.Canvas.drawPath(v7, v1, v11);
        if (v12 == null) goto L_017a;
        v1 = v6 / v5;
        android.graphics.Canvas.scale(v7, v1, v6);
        v11 = 0;
        v1 = v0.contentBounds; // android.graphics.RectF
        // virtual: android.graphics.RectF.width -> float
        result = android.graphics.RectF.width(v1);
        v1 = result;
        v17 = 2.0f; // 0x40000000
        v18 = v10 * v17;
        v18 = v1 - v18;
        v1 = v0.cornerRadius; // float
        v1 = -v1;
        v6 = v0.edgeShadowPaint; // android.graphics.Paint
        v20 = v1;
        v1 = v25;
        v21 = v14;
        v14 = v2;
        v2 = v11;
        v11 = v3;
        v3 = v9;
        v22 = v4;
        v4 = v18;
        v23 = v5;
        v5 = v20;
        v18 = v15;
        v15 = 1.0f; // 0x3f800000
        android.graphics.Canvas.drawRect(v1, v2, v3, v4, v5, v6);
        goto L_0192;
        v11 = v3;
        v22 = v4;
        v23 = v5;
        v21 = v14;
        v18 = v15;
        v15 = 1.0f; // 0x3f800000
        v14 = v2;
        android.graphics.Canvas.restoreToCount(v7, v14);
        result = android.graphics.Canvas.save(v25); // int
        v14 = result;
        v1 = v0.contentBounds; // android.graphics.RectF
        v1 = v1.right; // float
        v1 -= v10;
        v2 = v0.contentBounds; // android.graphics.RectF
        v2 = v2.bottom; // float
        v2 -= v10;
        android.graphics.Canvas.translate(v7, v1, v2);
        v6 = v23;
        android.graphics.Canvas.scale(v7, v6, v11);
        v1 = 180.0f; // 0x43340000
        android.graphics.Canvas.rotate(v7, v1);
        v1 = v0.cornerShadowPath; // android.graphics.Path
        v2 = v0.cornerShadowPaint; // android.graphics.Paint
        android.graphics.Canvas.drawPath(v7, v1, v2);
        if (v12 == null) goto L_0230;
        v1 = v15 / v6;
        android.graphics.Canvas.scale(v7, v1, v15);
        v2 = 0;
        v1 = v0.contentBounds; // android.graphics.RectF
        // virtual: android.graphics.RectF.width -> float
        result = android.graphics.RectF.width(v1);
        v1 = result;
        v3 = 2.0f; // 0x40000000
        v4 = v10 * v3;
        v4 = v1 - v4;
        v1 = v0.cornerRadius; // float
        v1 = -v1;
        v3 = v0.shadowSize; // float
        v5 = v1 + v3;
        v3 = v0.edgeShadowPaint; // android.graphics.Paint
        v1 = v25;
        v19 = v3;
        v3 = v9;
        v15 = v6;
        v6 = v19;
        android.graphics.Canvas.drawRect(v1, v2, v3, v4, v5, v6);
        goto L_0232;
        v15 = v6;
        android.graphics.Canvas.restoreToCount(v7, v14);
        result = android.graphics.Canvas.save(v25); // int
        v14 = result;
        v1 = v0.contentBounds; // android.graphics.RectF
        v1 = v1.left; // float
        v1 += v10;
        v2 = v0.contentBounds; // android.graphics.RectF
        v2 = v2.bottom; // float
        v2 -= v10;
        android.graphics.Canvas.translate(v7, v1, v2);
        android.graphics.Canvas.scale(v7, v15, v11);
        v1 = 270.0f; // 0x43870000
        android.graphics.Canvas.rotate(v7, v1);
        v1 = v0.cornerShadowPath; // android.graphics.Path
        v2 = v0.cornerShadowPaint; // android.graphics.Paint
        android.graphics.Canvas.drawPath(v7, v1, v2);
        if (v13 == null) goto L_02ba;
        v1 = 1.0f; // 0x3f800000
        v6 = v1 / v11;
        android.graphics.Canvas.scale(v7, v6, v1);
        v2 = 0;
        v1 = v0.contentBounds; // android.graphics.RectF
        // virtual: android.graphics.RectF.height -> float
        result = android.graphics.RectF.height(v1);
        v1 = result;
        v3 = 2.0f; // 0x40000000
        v4 = v10 * v3;
        v4 = v1 - v4;
        v1 = v0.cornerRadius; // float
        v5 = -v1;
        v6 = v0.edgeShadowPaint; // android.graphics.Paint
        v1 = v25;
        v3 = v9;
        android.graphics.Canvas.drawRect(v1, v2, v3, v4, v5, v6);
        android.graphics.Canvas.restoreToCount(v7, v14);
        result = android.graphics.Canvas.save(v25); // int
        v14 = result;
        v1 = v0.contentBounds; // android.graphics.RectF
        v1 = v1.right; // float
        v1 -= v10;
        v2 = v0.contentBounds; // android.graphics.RectF
        v2 = v2.top; // float
        v2 += v10;
        android.graphics.Canvas.translate(v7, v1, v2);
        v6 = v22;
        android.graphics.Canvas.scale(v7, v15, v6);
        v1 = 90.0f; // 0x42b40000
        android.graphics.Canvas.rotate(v7, v1);
        v1 = v0.cornerShadowPath; // android.graphics.Path
        v2 = v0.cornerShadowPaint; // android.graphics.Paint
        android.graphics.Canvas.drawPath(v7, v1, v2);
        if (v13 == null) goto L_0356;
        v1 = 1.0f; // 0x3f800000
        v2 = v1 / v6;
        android.graphics.Canvas.scale(v7, v2, v1);
        v2 = 0;
        v1 = v0.contentBounds; // android.graphics.RectF
        // virtual: android.graphics.RectF.height -> float
        result = android.graphics.RectF.height(v1);
        v1 = result;
        v3 = 2.0f; // 0x40000000
        v3 = v3 * v10;
        v4 = v1 - v3;
        v1 = v0.cornerRadius; // float
        v5 = -v1;
        v3 = v0.edgeShadowPaint; // android.graphics.Paint
        v1 = v25;
        v17 = v3;
        v3 = v9;
        v19 = v6;
        v6 = v17;
        android.graphics.Canvas.drawRect(v1, v2, v3, v4, v5, v6);
        goto L_035a;
        v19 = v6;
        android.graphics.Canvas.restoreToCount(v7, v14);
        android.graphics.Canvas.restoreToCount(v7, v8);
        return;
    }

    private static int toEven(float p0) {
        v3 = p0;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v3);
        v0 = result;
        v1 = v0 % 2;
        v2 = 1;
        if (v1 != v2) goto L_001e;
        v1 = v0 + -1;
        goto L_0020;
        v1 = v0;
        return v1;
    }

    public void method_41552() {
        v1 = this;
        v2 = v7;
        v0 = v1.dirty; // boolean
        if (v0 == null) goto L_0024;
        // virtual: com.google.android.material.shadow.ShadowDrawableWrapper.getBounds -> android.graphics.Rect
        result = com.google.android.material.shadow.ShadowDrawableWrapper.getBounds(v1);
        v0 = result;
        com.google.android.material.shadow.ShadowDrawableWrapper.buildComponents(v1, v0);
        v0 = 0;
        v1.dirty = v0; // boolean
        com.google.android.material.shadow.ShadowDrawableWrapper.drawShadow(v1, v2);
        androidx.appcompat.graphics.drawable.DrawableWrapper.draw(v1, v2);
        return;
    }

    public void method_41555() {
        v1 = this;
        v0 = v1.cornerRadius; // float
        return v0;
    }

    public void method_41556() {
        v1 = this;
        v0 = v1.rawMaxShadowSize; // float
        return v0;
    }

    public void method_41557() {
        v5 = this;
        v0 = v5.rawMaxShadowSize; // float
        v1 = v5.cornerRadius; // float
        v2 = 1.5f; // 0x3fc00000
        v3 = v0 * v2;
        v4 = 2.0f; // 0x40000000
        v3 /= v4;
        v1 += v3;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v0, v1);
        v0 = result;
        v0 = v0 * v4;
        v1 = v5.rawMaxShadowSize; // float
        v1 = v1 * v2;
        v1 = v1 * v4;
        v1 += v0;
        return v1;
    }

    public void method_41558() {
        v4 = this;
        v0 = v4.rawMaxShadowSize; // float
        v1 = v4.cornerRadius; // float
        v2 = 2.0f; // 0x40000000
        v3 = v0 / v2;
        v1 += v3;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v0, v1);
        v0 = result;
        v0 = v0 * v2;
        v1 = v4.rawMaxShadowSize; // float
        v1 = v1 * v2;
        v1 += v0;
        return v1;
    }

    public void method_41559() {
        v1 = this;
        v0 = -3;
        return v0;
    }

    public void method_41560() {
        v4 = this;
        v5 = v10;
        v0 = v4.rawMaxShadowSize; // float
        v1 = v4.cornerRadius; // float
        v2 = v4.addPaddingForCorners; // boolean
        // static: com.google.android.material.shadow.ShadowDrawableWrapper.calculateVerticalPadding -> float
        result = com.google.android.material.shadow.ShadowDrawableWrapper.calculateVerticalPadding(v0, v1, v2);
        v0 = result;
        v0 = (double) v0;
        // static: java.lang.Math.ceil -> double
        result = java.lang.Math.ceil(v0, v1);
        v0 = result;
        v0 = (int) v0;
        v1 = v4.rawMaxShadowSize; // float
        v2 = v4.cornerRadius; // float
        v3 = v4.addPaddingForCorners; // boolean
        // static: com.google.android.material.shadow.ShadowDrawableWrapper.calculateHorizontalPadding -> float
        result = com.google.android.material.shadow.ShadowDrawableWrapper.calculateHorizontalPadding(v1, v2, v3);
        v1 = result;
        v1 = (double) v1;
        // static: java.lang.Math.ceil -> double
        result = java.lang.Math.ceil(v1, v2);
        v1 = result;
        v1 = (int) v1;
        android.graphics.Rect.set(v5, v1, v0, v1, v0);
        v2 = 1;
        return v2;
    }

    public void method_41561() {
        v1 = this;
        v0 = v1.rawShadowSize; // float
        return v0;
    }

    protected void method_41564() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        v1.dirty = v0; // boolean
        return;
    }

    public void method_41565() {
        v0 = this;
        v1 = v6;
        v0.addPaddingForCorners = v1; // boolean
        com.google.android.material.shadow.ShadowDrawableWrapper.invalidateSelf(v0);
        return;
    }

    public void method_41566() {
        v1 = this;
        v2 = v7;
        androidx.appcompat.graphics.drawable.DrawableWrapper.setAlpha(v1, v2);
        v0 = v1.cornerShadowPaint; // android.graphics.Paint
        android.graphics.Paint.setAlpha(v0, v2);
        v0 = v1.edgeShadowPaint; // android.graphics.Paint
        android.graphics.Paint.setAlpha(v0, v2);
        return;
    }

    public void method_41567() {
        v1 = this;
        v2 = v7;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v2);
        v0 = result;
        v2 = (float) v0;
        v0 = v1.cornerRadius; // float
        v0 = cmpl-float(v0, v2);
        if (v0 != null) goto L_0020;
        return;
        v1.cornerRadius = v2; // float
        v0 = 1;
        v1.dirty = v0; // boolean
        com.google.android.material.shadow.ShadowDrawableWrapper.invalidateSelf(v1);
        return;
    }

    public void method_41568() {
        v1 = this;
        v2 = v7;
        v0 = v1.rawShadowSize; // float
        com.google.android.material.shadow.ShadowDrawableWrapper.setShadowSize(v1, v0, v2);
        return;
    }

    public final void method_41569() {
        v1 = this;
        v2 = v7;
        v0 = v1.rotation; // float
        v0 = cmpl-float(v0, v2);
        if (v0 == null) goto L_001e;
        v1.rotation = v2; // float
        com.google.android.material.shadow.ShadowDrawableWrapper.invalidateSelf(v1);
        return;
    }

    public void method_41570() {
        v1 = this;
        v2 = v7;
        v0 = v1.rawMaxShadowSize; // float
        com.google.android.material.shadow.ShadowDrawableWrapper.setShadowSize(v1, v2, v0);
        return;
    }

    public void method_41571() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = 0;
        v1 = cmpg-float(v3, v0);
        if (v1 < 0) goto L_0092;
        v0 = cmpg-float(v4, v0);
        if (v0 < 0) goto L_0092;
        // static: com.google.android.material.shadow.ShadowDrawableWrapper.toEven -> int
        result = com.google.android.material.shadow.ShadowDrawableWrapper.toEven(v3);
        v0 = result;
        v3 = (float) v0;
        // static: com.google.android.material.shadow.ShadowDrawableWrapper.toEven -> int
        result = com.google.android.material.shadow.ShadowDrawableWrapper.toEven(v4);
        v0 = result;
        v4 = (float) v0;
        v0 = 1;
        v1 = cmpl-float(v3, v4);
        if (v1 <= 0) goto L_004a;
        v3 = v4;
        v1 = v2.printedShadowClipWarning; // boolean
        if (v1 != null) goto L_004a;
        v2.printedShadowClipWarning = v0; // boolean
        v1 = v2.rawShadowSize; // float
        v1 = cmpl-float(v1, v3);
        if (v1 != null) goto L_0064;
        v1 = v2.rawMaxShadowSize; // float
        v1 = cmpl-float(v1, v4);
        if (v1 != null) goto L_0064;
        return;
        v2.rawShadowSize = v3; // float
        v2.rawMaxShadowSize = v4; // float
        v1 = 1.5f; // 0x3fc00000
        v1 = v1 * v3;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v1);
        v1 = result;
        v1 = (float) v1;
        v2.shadowSize = v1; // float
        v2.maxShadowSize = v4; // float
        v2.dirty = v0; // boolean
        com.google.android.material.shadow.ShadowDrawableWrapper.invalidateSelf(v2);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "invalid shadow size";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

}
