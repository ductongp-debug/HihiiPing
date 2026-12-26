package com.google.android.material.internal;

// Decompiled from: Lcom/google/android/material/internal/CollapsingTextHelper;
public final class CollapsingTextHelper {

    // --- Static Fields ---
    private static final boolean DEBUG_DRAW;
    private static final android.graphics.Paint DEBUG_DRAW_PAINT;
    private static final boolean USE_SCALING_TEXTURE;

    // --- Instance Fields ---
    private boolean boundsChanged;
    private final android.graphics.Rect collapsedBounds;
    private float collapsedDrawX;
    private float collapsedDrawY;
    private int collapsedShadowColor;
    private float collapsedShadowDx;
    private float collapsedShadowDy;
    private float collapsedShadowRadius;
    private android.content.res.ColorStateList collapsedTextColor;
    private int collapsedTextGravity;
    private float collapsedTextSize;
    private android.graphics.Typeface collapsedTypeface;
    private final android.graphics.RectF currentBounds;
    private float currentDrawX;
    private float currentDrawY;
    private float currentTextSize;
    private android.graphics.Typeface currentTypeface;
    private boolean drawTitle;
    private final android.graphics.Rect expandedBounds;
    private float expandedDrawX;
    private float expandedDrawY;
    private float expandedFraction;
    private int expandedShadowColor;
    private float expandedShadowDx;
    private float expandedShadowDy;
    private float expandedShadowRadius;
    private android.content.res.ColorStateList expandedTextColor;
    private int expandedTextGravity;
    private float expandedTextSize;
    private android.graphics.Bitmap expandedTitleTexture;
    private android.graphics.Typeface expandedTypeface;
    private boolean isRtl;
    private android.animation.TimeInterpolator positionInterpolator;
    private float scale;
    private int[] state;
    private java.lang.CharSequence text;
    private final android.text.TextPaint textPaint;
    private android.animation.TimeInterpolator textSizeInterpolator;
    private java.lang.CharSequence textToDraw;
    private float textureAscent;
    private float textureDescent;
    private android.graphics.Paint texturePaint;
    private final android.text.TextPaint tmpPaint;
    private boolean useTexture;
    private final android.view.View view;

    static {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 >= v1) goto L_0012;
        v0 = 1;
        goto L_0014;
        v0 = 0;
        com.google.android.material.internal.CollapsingTextHelper.USE_SCALING_TEXTURE = v0; // static boolean
        v0 = 0;
        com.google.android.material.internal.CollapsingTextHelper.DEBUG_DRAW_PAINT = v0; // static android.graphics.Paint
        return;
    }

    public void CollapsingTextHelper(android.view.View p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = 16;
        v2.expandedTextGravity = v0; // int
        v2.collapsedTextGravity = v0; // int
        v0 = 15.0f; // 0x41700000
        v2.expandedTextSize = v0; // float
        v2.collapsedTextSize = v0; // float
        v2.view = v3; // android.view.View
        v0 = new android.text.TextPaint();
        v1 = 129;
        v0 = /* new android.text.TextPaint(v1); */ android.text.TextPaint.<init>(v0, v1);
        v2.textPaint = v0; // android.text.TextPaint
        v1 = new android.text.TextPaint();
        v1 = /* new android.text.TextPaint(v0); */ android.text.TextPaint.<init>(v1, v0);
        v2.tmpPaint = v1; // android.text.TextPaint
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v2.collapsedBounds = v0; // android.graphics.Rect
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v2.expandedBounds = v0; // android.graphics.Rect
        v0 = new android.graphics.RectF();
        v0 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v0);
        v2.currentBounds = v0; // android.graphics.RectF
        return;
    }

    private static int blendColors(int p0, int p1, float p2) {
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v0 = 1.0f; // 0x3f800000
        v0 -= v11;
        // static: android.graphics.Color.alpha -> int
        result = android.graphics.Color.alpha(v9);
        v1 = result;
        v1 = (float) v1;
        v1 = v1 * v0;
        // static: android.graphics.Color.alpha -> int
        result = android.graphics.Color.alpha(v10);
        v2 = result;
        v2 = (float) v2;
        v2 = v2 * v11;
        v1 += v2;
        // static: android.graphics.Color.red -> int
        result = android.graphics.Color.red(v9);
        v2 = result;
        v2 = (float) v2;
        v2 = v2 * v0;
        // static: android.graphics.Color.red -> int
        result = android.graphics.Color.red(v10);
        v3 = result;
        v3 = (float) v3;
        v3 = v3 * v11;
        v2 += v3;
        // static: android.graphics.Color.green -> int
        result = android.graphics.Color.green(v9);
        v3 = result;
        v3 = (float) v3;
        v3 = v3 * v0;
        // static: android.graphics.Color.green -> int
        result = android.graphics.Color.green(v10);
        v4 = result;
        v4 = (float) v4;
        v4 = v4 * v11;
        v3 += v4;
        // static: android.graphics.Color.blue -> int
        result = android.graphics.Color.blue(v9);
        v4 = result;
        v4 = (float) v4;
        v4 = v4 * v0;
        // static: android.graphics.Color.blue -> int
        result = android.graphics.Color.blue(v10);
        v5 = result;
        v5 = (float) v5;
        v5 = v5 * v11;
        v4 += v5;
        v5 = (int) v1;
        v6 = (int) v2;
        v7 = (int) v3;
        v8 = (int) v4;
        // static: android.graphics.Color.argb -> int
        result = android.graphics.Color.argb(v5, v6, v7, v8);
        v5 = result;
        return v5;
    }

    private void calculateBaseOffsets() {
        v9 = this;
        v0 = v9.currentTextSize; // float
        v1 = v9.collapsedTextSize; // float
        com.google.android.material.internal.CollapsingTextHelper.calculateUsingTextSize(v9, v1);
        v1 = v9.textToDraw; // java.lang.CharSequence
        v2 = 0;
        v3 = 0;
        if (v1 == null) goto L_0036;
        v4 = v9.textPaint; // android.text.TextPaint
        // interface: java.lang.CharSequence.length -> int
        result = java.lang.CharSequence.length(v1);
        v5 = result;
        // virtual: android.text.TextPaint.measureText -> float
        result = android.text.TextPaint.measureText(v4, v1, v2, v5);
        v1 = result;
        goto L_0038;
        v1 = 0;
        v4 = v9.collapsedTextGravity; // int
        v5 = v9.isRtl; // boolean
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v4, v5);
        v4 = result;
        v5 = v4 & 112;
        v6 = 2.0f; // 0x40000000
        switch (v5) { /* packed/sparse-switch */ }
        v5 = v9.textPaint; // android.text.TextPaint
        // virtual: android.text.TextPaint.descent -> float
        result = android.text.TextPaint.descent(v5);
        v5 = result;
        v7 = v9.textPaint; // android.text.TextPaint
        // virtual: android.text.TextPaint.ascent -> float
        result = android.text.TextPaint.ascent(v7);
        v7 = result;
        v5 -= v7;
        v7 = v5 / v6;
        v8 = v9.textPaint; // android.text.TextPaint
        // virtual: android.text.TextPaint.descent -> float
        result = android.text.TextPaint.descent(v8);
        v8 = result;
        v7 -= v8;
        v8 = v9.collapsedBounds; // android.graphics.Rect
        // virtual: android.graphics.Rect.centerY -> int
        result = android.graphics.Rect.centerY(v8);
        v8 = result;
        v8 = (float) v8;
        v8 += v7;
        v9.collapsedDrawY = v8; // float
        goto L_00ca;
        v5 = v9.collapsedBounds; // android.graphics.Rect
        v5 = v5.bottom; // int
        v5 = (float) v5;
        v9.collapsedDrawY = v5; // float
        goto L_00ca;
        v5 = v9.collapsedBounds; // android.graphics.Rect
        v5 = v5.top; // int
        v5 = (float) v5;
        v7 = v9.textPaint; // android.text.TextPaint
        // virtual: android.text.TextPaint.ascent -> float
        result = android.text.TextPaint.ascent(v7);
        v7 = result;
        v5 -= v7;
        v9.collapsedDrawY = v5; // float
        v5 = 8388615;
        v7 = v4 & v5;
        switch (v7) { /* packed/sparse-switch */ }
        v7 = v9.collapsedBounds; // android.graphics.Rect
        v7 = v7.left; // int
        v7 = (float) v7;
        v9.collapsedDrawX = v7; // float
        goto L_011a;
        v7 = v9.collapsedBounds; // android.graphics.Rect
        v7 = v7.right; // int
        v7 = (float) v7;
        v7 -= v1;
        v9.collapsedDrawX = v7; // float
        goto L_011a;
        v7 = v9.collapsedBounds; // android.graphics.Rect
        // virtual: android.graphics.Rect.centerX -> int
        result = android.graphics.Rect.centerX(v7);
        v7 = result;
        v7 = (float) v7;
        v8 = v1 / v6;
        v7 -= v8;
        v9.collapsedDrawX = v7; // float
        v7 = v9.expandedTextSize; // float
        com.google.android.material.internal.CollapsingTextHelper.calculateUsingTextSize(v9, v7);
        v7 = v9.textToDraw; // java.lang.CharSequence
        if (v7 == null) goto L_0140;
        v3 = v9.textPaint; // android.text.TextPaint
        // interface: java.lang.CharSequence.length -> int
        result = java.lang.CharSequence.length(v7);
        v8 = result;
        // virtual: android.text.TextPaint.measureText -> float
        result = android.text.TextPaint.measureText(v3, v7, v2, v8);
        v3 = result;
        v1 = v3;
        v2 = v9.expandedTextGravity; // int
        v3 = v9.isRtl; // boolean
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v2, v3);
        v2 = result;
        v3 = v2 & 112;
        switch (v3) { /* packed/sparse-switch */ }
        v3 = v9.textPaint; // android.text.TextPaint
        // virtual: android.text.TextPaint.descent -> float
        result = android.text.TextPaint.descent(v3);
        v3 = result;
        v7 = v9.textPaint; // android.text.TextPaint
        // virtual: android.text.TextPaint.ascent -> float
        result = android.text.TextPaint.ascent(v7);
        v7 = result;
        v3 -= v7;
        v7 = v3 / v6;
        v8 = v9.textPaint; // android.text.TextPaint
        // virtual: android.text.TextPaint.descent -> float
        result = android.text.TextPaint.descent(v8);
        v8 = result;
        v7 -= v8;
        v8 = v9.expandedBounds; // android.graphics.Rect
        // virtual: android.graphics.Rect.centerY -> int
        result = android.graphics.Rect.centerY(v8);
        v8 = result;
        v8 = (float) v8;
        v8 += v7;
        v9.expandedDrawY = v8; // float
        goto L_01d0;
        v3 = v9.expandedBounds; // android.graphics.Rect
        v3 = v3.bottom; // int
        v3 = (float) v3;
        v9.expandedDrawY = v3; // float
        goto L_01d0;
        v3 = v9.expandedBounds; // android.graphics.Rect
        v3 = v3.top; // int
        v3 = (float) v3;
        v7 = v9.textPaint; // android.text.TextPaint
        // virtual: android.text.TextPaint.ascent -> float
        result = android.text.TextPaint.ascent(v7);
        v7 = result;
        v3 -= v7;
        v9.expandedDrawY = v3; // float
        v3 = v2 & v5;
        switch (v3) { /* packed/sparse-switch */ }
        v3 = v9.expandedBounds; // android.graphics.Rect
        v3 = v3.left; // int
        v3 = (float) v3;
        v9.expandedDrawX = v3; // float
        goto L_021a;
        v3 = v9.expandedBounds; // android.graphics.Rect
        v3 = v3.right; // int
        v3 = (float) v3;
        v3 -= v1;
        v9.expandedDrawX = v3; // float
        goto L_021a;
        v3 = v9.expandedBounds; // android.graphics.Rect
        // virtual: android.graphics.Rect.centerX -> int
        result = android.graphics.Rect.centerX(v3);
        v3 = result;
        v3 = (float) v3;
        v5 = v1 / v6;
        v3 -= v5;
        v9.expandedDrawX = v3; // float
        com.google.android.material.internal.CollapsingTextHelper.clearTexture(v9);
        com.google.android.material.internal.CollapsingTextHelper.setInterpolatedTextSize(v9, v0);
        return;
        v0 = v48;
        v0[v0] = v0;
        v0 = cmpg-float(v0, v0);
        // filled-new-array/range byte()
        v0 = v1;
        v0 = v0;
        v0 = 0L;
        v0 = result;
        v0 = v48;
        v0[v0] = v0;
        v0 = cmpg-float(v0, v0);
        // filled-new-array/range byte()
        v0 = v1;
        v0 = v0;
        v0 = 0L;
        v0 = result;
    }

    private void calculateCurrentOffsets() {
        v1 = this;
        v0 = v1.expandedFraction; // float
        com.google.android.material.internal.CollapsingTextHelper.calculateOffsets(v1, v0);
        return;
    }

    private boolean calculateIsRtl(java.lang.CharSequence p0) {
        v4 = this;
        v5 = p0;
        v0 = v4.view; // android.view.View
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v0);
        v0 = result;
        v1 = 0;
        v2 = 1;
        if (v0 != v2) goto L_0020;
        goto L_0022;
        v2 = 0;
        v0 = v2;
        if (v0 == null) goto L_0030;
        v2 = androidx.core.text.TextDirectionHeuristicsCompat.FIRSTSTRONG_RTL; // static androidx.core.text.TextDirectionHeuristicCompat
        goto L_0034;
        v2 = androidx.core.text.TextDirectionHeuristicsCompat.FIRSTSTRONG_LTR; // static androidx.core.text.TextDirectionHeuristicCompat
        // interface: java.lang.CharSequence.length -> int
        result = java.lang.CharSequence.length(v5);
        v3 = result;
        // interface: androidx.core.text.TextDirectionHeuristicCompat.isRtl -> boolean
        result = androidx.core.text.TextDirectionHeuristicCompat.isRtl(v2, v5, v1, v3);
        v1 = result;
        return v1;
    }

    private void calculateOffsets(float p0) {
        v6 = this;
        v7 = p0;
        com.google.android.material.internal.CollapsingTextHelper.interpolateBounds(v6, v7);
        v0 = v6.expandedDrawX; // float
        v1 = v6.collapsedDrawX; // float
        v2 = v6.positionInterpolator; // android.animation.TimeInterpolator
        // static: com.google.android.material.internal.CollapsingTextHelper.lerp -> float
        result = com.google.android.material.internal.CollapsingTextHelper.lerp(v0, v1, v7, v2);
        v0 = result;
        v6.currentDrawX = v0; // float
        v0 = v6.expandedDrawY; // float
        v1 = v6.collapsedDrawY; // float
        v2 = v6.positionInterpolator; // android.animation.TimeInterpolator
        // static: com.google.android.material.internal.CollapsingTextHelper.lerp -> float
        result = com.google.android.material.internal.CollapsingTextHelper.lerp(v0, v1, v7, v2);
        v0 = result;
        v6.currentDrawY = v0; // float
        v0 = v6.expandedTextSize; // float
        v1 = v6.collapsedTextSize; // float
        v2 = v6.textSizeInterpolator; // android.animation.TimeInterpolator
        // static: com.google.android.material.internal.CollapsingTextHelper.lerp -> float
        result = com.google.android.material.internal.CollapsingTextHelper.lerp(v0, v1, v7, v2);
        v0 = result;
        com.google.android.material.internal.CollapsingTextHelper.setInterpolatedTextSize(v6, v0);
        v0 = v6.collapsedTextColor; // android.content.res.ColorStateList
        v1 = v6.expandedTextColor; // android.content.res.ColorStateList
        if (v0 == v1) goto L_008a;
        v0 = v6.textPaint; // android.text.TextPaint
        // direct: com.google.android.material.internal.CollapsingTextHelper.getCurrentExpandedTextColor -> int
        result = com.google.android.material.internal.CollapsingTextHelper.getCurrentExpandedTextColor(v6);
        v1 = result;
        // virtual: com.google.android.material.internal.CollapsingTextHelper.getCurrentCollapsedTextColor -> int
        result = com.google.android.material.internal.CollapsingTextHelper.getCurrentCollapsedTextColor(v6);
        v2 = result;
        // static: com.google.android.material.internal.CollapsingTextHelper.blendColors -> int
        result = com.google.android.material.internal.CollapsingTextHelper.blendColors(v1, v2, v7);
        v1 = result;
        android.text.TextPaint.setColor(v0, v1);
        goto L_009c;
        v0 = v6.textPaint; // android.text.TextPaint
        // virtual: com.google.android.material.internal.CollapsingTextHelper.getCurrentCollapsedTextColor -> int
        result = com.google.android.material.internal.CollapsingTextHelper.getCurrentCollapsedTextColor(v6);
        v1 = result;
        android.text.TextPaint.setColor(v0, v1);
        v0 = v6.textPaint; // android.text.TextPaint
        v1 = v6.expandedShadowRadius; // float
        v2 = v6.collapsedShadowRadius; // float
        v3 = 0;
        // static: com.google.android.material.internal.CollapsingTextHelper.lerp -> float
        result = com.google.android.material.internal.CollapsingTextHelper.lerp(v1, v2, v7, v3);
        v1 = result;
        v2 = v6.expandedShadowDx; // float
        v4 = v6.collapsedShadowDx; // float
        // static: com.google.android.material.internal.CollapsingTextHelper.lerp -> float
        result = com.google.android.material.internal.CollapsingTextHelper.lerp(v2, v4, v7, v3);
        v2 = result;
        v4 = v6.expandedShadowDy; // float
        v5 = v6.collapsedShadowDy; // float
        // static: com.google.android.material.internal.CollapsingTextHelper.lerp -> float
        result = com.google.android.material.internal.CollapsingTextHelper.lerp(v4, v5, v7, v3);
        v3 = result;
        v4 = v6.expandedShadowColor; // int
        v5 = v6.collapsedShadowColor; // int
        // static: com.google.android.material.internal.CollapsingTextHelper.blendColors -> int
        result = com.google.android.material.internal.CollapsingTextHelper.blendColors(v4, v5, v7);
        v4 = result;
        android.text.TextPaint.setShadowLayer(v0, v1, v2, v3, v4);
        v0 = v6.view; // android.view.View
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v0);
        return;
    }

    private void calculateUsingTextSize(float p0) {
        v10 = this;
        v11 = p0;
        v0 = v10.text; // java.lang.CharSequence
        if (v0 != null) goto L_0012;
        return;
        v0 = v10.collapsedBounds; // android.graphics.Rect
        // virtual: android.graphics.Rect.width -> int
        result = android.graphics.Rect.width(v0);
        v0 = result;
        v0 = (float) v0;
        v1 = v10.expandedBounds; // android.graphics.Rect
        // virtual: android.graphics.Rect.width -> int
        result = android.graphics.Rect.width(v1);
        v1 = result;
        v1 = (float) v1;
        v2 = 0;
        v3 = v10.collapsedTextSize; // float
        // static: com.google.android.material.internal.CollapsingTextHelper.isClose -> boolean
        result = com.google.android.material.internal.CollapsingTextHelper.isClose(v11, v3);
        v3 = result;
        v4 = 1.0f; // 0x3f800000
        if (v3 == null) goto L_0064;
        v3 = v10.collapsedTextSize; // float
        v10.scale = v4; // float
        v5 = v10.currentTypeface; // android.graphics.Typeface
        v6 = v10.collapsedTypeface; // android.graphics.Typeface
        if (v5 == v6) goto L_005e;
        v10.currentTypeface = v6; // android.graphics.Typeface
        v2 = 1;
        v5 = v0;
        goto L_00ca;
        v3 = v10.expandedTextSize; // float
        v5 = v10.currentTypeface; // android.graphics.Typeface
        v6 = v10.expandedTypeface; // android.graphics.Typeface
        if (v5 == v6) goto L_007a;
        v10.currentTypeface = v6; // android.graphics.Typeface
        v2 = 1;
        v5 = v10.expandedTextSize; // float
        // static: com.google.android.material.internal.CollapsingTextHelper.isClose -> boolean
        result = com.google.android.material.internal.CollapsingTextHelper.isClose(v11, v5);
        v5 = result;
        if (v5 == null) goto L_0092;
        v10.scale = v4; // float
        goto L_009e;
        v5 = v10.expandedTextSize; // float
        v5 = v11 / v5;
        v10.scale = v5; // float
        v5 = v10.collapsedTextSize; // float
        v6 = v10.expandedTextSize; // float
        v5 /= v6;
        v6 = v1 * v5;
        v7 = cmpl-float(v6, v0);
        if (v7 <= 0) goto L_00c6;
        v7 = v0 / v5;
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v7, v1);
        v7 = result;
        v5 = v7;
        goto L_00ca;
        v7 = v1;
        v5 = v7;
        v6 = 0;
        v7 = 1;
        v8 = 0;
        v6 = cmpl-float(v5, v6);
        if (v6 <= 0) goto L_0106;
        v6 = v10.currentTextSize; // float
        v6 = cmpl-float(v6, v3);
        if (v6 != null) goto L_00fa;
        v6 = v10.boundsChanged; // boolean
        if (v6 != null) goto L_00fa;
        if (v2 == null) goto L_00f4;
        goto L_00fa;
        v6 = 0;
        goto L_00fc;
        v6 = 1;
        v2 = v6;
        v10.currentTextSize = v3; // float
        v10.boundsChanged = v8; // boolean
        v6 = v10.textToDraw; // java.lang.CharSequence
        if (v6 == null) goto L_0112;
        if (v2 == null) goto L_017e;
        v6 = v10.textPaint; // android.text.TextPaint
        v9 = v10.currentTextSize; // float
        android.text.TextPaint.setTextSize(v6, v9);
        v6 = v10.textPaint; // android.text.TextPaint
        v9 = v10.currentTypeface; // android.graphics.Typeface
        // virtual: android.text.TextPaint.setTypeface -> android.graphics.Typeface
        result = android.text.TextPaint.setTypeface(v6, v9);
        v6 = v10.textPaint; // android.text.TextPaint
        v9 = v10.scale; // float
        v4 = cmpl-float(v9, v4);
        if (v4 == null) goto L_0142;
        goto L_0144;
        v7 = 0;
        android.text.TextPaint.setLinearText(v6, v7);
        v4 = v10.text; // java.lang.CharSequence
        v6 = v10.textPaint; // android.text.TextPaint
        v7 = android.text.TextUtils$TruncateAt.END; // static android.text.TextUtils$TruncateAt
        // static: android.text.TextUtils.ellipsize -> java.lang.CharSequence
        result = android.text.TextUtils.ellipsize(v4, v6, v5, v7);
        v4 = result;
        v6 = v10.textToDraw; // java.lang.CharSequence
        // static: android.text.TextUtils.equals -> boolean
        result = android.text.TextUtils.equals(v4, v6);
        v6 = result;
        if (v6 != null) goto L_017e;
        v10.textToDraw = v4; // java.lang.CharSequence
        // direct: com.google.android.material.internal.CollapsingTextHelper.calculateIsRtl -> boolean
        result = com.google.android.material.internal.CollapsingTextHelper.calculateIsRtl(v10, v4);
        v6 = result;
        v10.isRtl = v6; // boolean
        return;
    }

    private void clearTexture() {
        v1 = this;
        v0 = v1.expandedTitleTexture; // android.graphics.Bitmap
        if (v0 == null) goto L_0018;
        android.graphics.Bitmap.recycle(v0);
        v0 = 0;
        v1.expandedTitleTexture = v0; // android.graphics.Bitmap
        return;
    }

    private void ensureExpandedTexture() {
        v10 = this;
        v0 = v10.expandedTitleTexture; // android.graphics.Bitmap
        if (v0 != null) goto L_00fe;
        v0 = v10.expandedBounds; // android.graphics.Rect
        // virtual: android.graphics.Rect.isEmpty -> boolean
        result = android.graphics.Rect.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_00fe;
        v0 = v10.textToDraw; // java.lang.CharSequence
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_0030;
        goto L_00fe;
        v0 = 0;
        com.google.android.material.internal.CollapsingTextHelper.calculateOffsets(v10, v0);
        v0 = v10.textPaint; // android.text.TextPaint
        // virtual: android.text.TextPaint.ascent -> float
        result = android.text.TextPaint.ascent(v0);
        v0 = result;
        v10.textureAscent = v0; // float
        v0 = v10.textPaint; // android.text.TextPaint
        // virtual: android.text.TextPaint.descent -> float
        result = android.text.TextPaint.descent(v0);
        v0 = result;
        v10.textureDescent = v0; // float
        v0 = v10.textPaint; // android.text.TextPaint
        v1 = v10.textToDraw; // java.lang.CharSequence
        v2 = 0;
        // interface: java.lang.CharSequence.length -> int
        result = java.lang.CharSequence.length(v1);
        v3 = result;
        // virtual: android.text.TextPaint.measureText -> float
        result = android.text.TextPaint.measureText(v0, v1, v2, v3);
        v0 = result;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v0);
        v0 = result;
        v1 = v10.textureDescent; // float
        v2 = v10.textureAscent; // float
        v1 -= v2;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v1);
        v1 = result;
        if (v0 <= 0) goto L_00fc;
        if (v1 > 0) goto L_0098;
        goto L_00fc;
        v2 = android.graphics.Bitmap$Config.ARGB_8888; // static android.graphics.Bitmap$Config
        // static: android.graphics.Bitmap.createBitmap -> android.graphics.Bitmap
        result = android.graphics.Bitmap.createBitmap(v0, v1, v2);
        v2 = result;
        v10.expandedTitleTexture = v2; // android.graphics.Bitmap
        v3 = new android.graphics.Canvas();
        v2 = v10.expandedTitleTexture; // android.graphics.Bitmap
        v3 = /* new android.graphics.Canvas(v2); */ android.graphics.Canvas.<init>(v3, v2);
        v4 = v10.textToDraw; // java.lang.CharSequence
        v5 = 0;
        // interface: java.lang.CharSequence.length -> int
        result = java.lang.CharSequence.length(v4);
        v6 = result;
        v7 = 0;
        v2 = (float) v1;
        v8 = v10.textPaint; // android.text.TextPaint
        // virtual: android.text.TextPaint.descent -> float
        result = android.text.TextPaint.descent(v8);
        v8 = result;
        v8 = v2 - v8;
        v9 = v10.textPaint; // android.text.TextPaint
        android.graphics.Canvas.drawText(v3, v4, v5, v6, v7, v8, v9);
        v2 = v10.texturePaint; // android.graphics.Paint
        if (v2 != null) goto L_00fa;
        v2 = new android.graphics.Paint();
        v4 = 3;
        v2 = /* new android.graphics.Paint(v4); */ android.graphics.Paint.<init>(v2, v4);
        v10.texturePaint = v2; // android.graphics.Paint
        return;
        return;
        return;
    }

    private int getCurrentExpandedTextColor() {
        v3 = this;
        v0 = v3.state; // int[]
        if (v0 == null) goto L_001c;
        v1 = v3.expandedTextColor; // android.content.res.ColorStateList
        v2 = 0;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v1, v0, v2);
        v0 = result;
        return v0;
        v0 = v3.expandedTextColor; // android.content.res.ColorStateList
        // virtual: android.content.res.ColorStateList.getDefaultColor -> int
        result = android.content.res.ColorStateList.getDefaultColor(v0);
        v0 = result;
        return v0;
    }

    private void getTextPaintCollapsed(android.text.TextPaint p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.collapsedTextSize; // float
        android.text.TextPaint.setTextSize(v2, v0);
        v0 = v1.collapsedTypeface; // android.graphics.Typeface
        // virtual: android.text.TextPaint.setTypeface -> android.graphics.Typeface
        result = android.text.TextPaint.setTypeface(v2, v0);
        return;
    }

    private void interpolateBounds(float p0) {
        v4 = this;
        v5 = p0;
        v0 = v4.currentBounds; // android.graphics.RectF
        v1 = v4.expandedBounds; // android.graphics.Rect
        v1 = v1.left; // int
        v1 = (float) v1;
        v2 = v4.collapsedBounds; // android.graphics.Rect
        v2 = v2.left; // int
        v2 = (float) v2;
        v3 = v4.positionInterpolator; // android.animation.TimeInterpolator
        // static: com.google.android.material.internal.CollapsingTextHelper.lerp -> float
        result = com.google.android.material.internal.CollapsingTextHelper.lerp(v1, v2, v5, v3);
        v1 = result;
        v0.left = v1; // float
        v0 = v4.currentBounds; // android.graphics.RectF
        v1 = v4.expandedDrawY; // float
        v2 = v4.collapsedDrawY; // float
        v3 = v4.positionInterpolator; // android.animation.TimeInterpolator
        // static: com.google.android.material.internal.CollapsingTextHelper.lerp -> float
        result = com.google.android.material.internal.CollapsingTextHelper.lerp(v1, v2, v5, v3);
        v1 = result;
        v0.top = v1; // float
        v0 = v4.currentBounds; // android.graphics.RectF
        v1 = v4.expandedBounds; // android.graphics.Rect
        v1 = v1.right; // int
        v1 = (float) v1;
        v2 = v4.collapsedBounds; // android.graphics.Rect
        v2 = v2.right; // int
        v2 = (float) v2;
        v3 = v4.positionInterpolator; // android.animation.TimeInterpolator
        // static: com.google.android.material.internal.CollapsingTextHelper.lerp -> float
        result = com.google.android.material.internal.CollapsingTextHelper.lerp(v1, v2, v5, v3);
        v1 = result;
        v0.right = v1; // float
        v0 = v4.currentBounds; // android.graphics.RectF
        v1 = v4.expandedBounds; // android.graphics.Rect
        v1 = v1.bottom; // int
        v1 = (float) v1;
        v2 = v4.collapsedBounds; // android.graphics.Rect
        v2 = v2.bottom; // int
        v2 = (float) v2;
        v3 = v4.positionInterpolator; // android.animation.TimeInterpolator
        // static: com.google.android.material.internal.CollapsingTextHelper.lerp -> float
        result = com.google.android.material.internal.CollapsingTextHelper.lerp(v1, v2, v5, v3);
        v1 = result;
        v0.bottom = v1; // float
        return;
    }

    private static boolean isClose(float p0, float p1) {
        v2 = p0;
        v3 = p1;
        v0 = v2 - v3;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v0);
        v0 = result;
        v1 = 981668463;
        v0 = cmpg-float(v0, v1);
        if (v0 >= 0) goto L_0028;
        v0 = 1;
        goto L_002a;
        v0 = 0;
        return v0;
    }

    private static float lerp(float p0, float p1, float p2, android.animation.TimeInterpolator p3) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        if (v4 == null) goto L_001c;
        // interface: android.animation.TimeInterpolator.getInterpolation -> float
        result = android.animation.TimeInterpolator.getInterpolation(v4, v3);
        v3 = result;
        // static: com.google.android.material.animation.AnimationUtils.lerp -> float
        result = com.google.android.material.animation.AnimationUtils.lerp(v1, v2, v3);
        v0 = result;
        return v0;
    }

    private android.graphics.Typeface readFontFamilyTypeface(int p0) {
        v4 = this;
        v5 = p0;
        v0 = v4.view; // android.view.View
        // virtual: android.view.View.getContext -> android.content.Context
        result = android.view.View.getContext(v0);
        v0 = result;
        v1 = 1;
        v1 = new int[v1];
        v2 = 16843692;
        v3 = 0;
        v0[v1] = v2;
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v0, v5, v1);
        v0 = result;
        // virtual: android.content.res.TypedArray.getString -> java.lang.String
        result = android.content.res.TypedArray.getString(v0, v3);
        v1 = result;
        if (v1 == null) goto L_004a;
        // static: android.graphics.Typeface.create -> android.graphics.Typeface
        result = android.graphics.Typeface.create(v1, v3);
        v2 = result;
        android.content.res.TypedArray.recycle(v0);
        return v2;
        android.content.res.TypedArray.recycle(v0);
        v1 = 0;
        return v1;
        v1 = exception;
        android.content.res.TypedArray.recycle(v0);
        throw v1;
    }

    private static boolean rectEquals(android.graphics.Rect p0, int p1, int p2, int p3, int p4) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v5 = p4;
        v0 = v1.left; // int
        if (v0 != v2) goto L_003a;
        v0 = v1.top; // int
        if (v0 != v3) goto L_003a;
        v0 = v1.right; // int
        if (v0 != v4) goto L_003a;
        v0 = v1.bottom; // int
        if (v0 != v5) goto L_003a;
        v0 = 1;
        goto L_003c;
        v0 = 0;
        return v0;
    }

    private void setInterpolatedTextSize(float p0) {
        v2 = this;
        v3 = p0;
        com.google.android.material.internal.CollapsingTextHelper.calculateUsingTextSize(v2, v3);
        v0 = com.google.android.material.internal.CollapsingTextHelper.USE_SCALING_TEXTURE; // static boolean
        if (v0 == null) goto L_002c;
        v0 = v2.scale; // float
        v1 = 1.0f; // 0x3f800000
        v0 = cmpl-float(v0, v1);
        if (v0 == null) goto L_002c;
        v0 = 1;
        goto L_002e;
        v0 = 0;
        v2.useTexture = v0; // boolean
        if (v0 == null) goto L_003c;
        com.google.android.material.internal.CollapsingTextHelper.ensureExpandedTexture(v2);
        v0 = v2.view; // android.view.View
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v0);
        return;
    }

    public void method_40700() {
        v4 = this;
        v0 = v4.text; // java.lang.CharSequence
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = v4.tmpPaint; // android.text.TextPaint
        com.google.android.material.internal.CollapsingTextHelper.getTextPaintCollapsed(v4, v0);
        v0 = v4.tmpPaint; // android.text.TextPaint
        v1 = v4.text; // java.lang.CharSequence
        v2 = 0;
        // interface: java.lang.CharSequence.length -> int
        result = java.lang.CharSequence.length(v1);
        v3 = result;
        // virtual: android.text.TextPaint.measureText -> float
        result = android.text.TextPaint.measureText(v0, v1, v2, v3);
        v0 = result;
        return v0;
    }

    public void method_40706() {
        v13 = this;
        v14 = v19;
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v14);
        v0 = result;
        v1 = v13.textToDraw; // java.lang.CharSequence
        if (v1 == null) goto L_00e6;
        v1 = v13.drawTitle; // boolean
        if (v1 == null) goto L_00e6;
        v1 = v13.currentDrawX; // float
        v2 = v13.currentDrawY; // float
        v3 = v13.useTexture; // boolean
        if (v3 == null) goto L_003e;
        v3 = v13.expandedTitleTexture; // android.graphics.Bitmap
        if (v3 == null) goto L_003e;
        v3 = 1;
        goto L_0040;
        v3 = 0;
        v9 = v3;
        if (v9 == null) goto L_0062;
        v3 = v13.textureAscent; // float
        v4 = v13.scale; // float
        v3 = v3 * v4;
        v5 = v13.textureDescent; // float
        v5 = v5 * v4;
        v10 = v3;
        v11 = v5;
        goto L_008e;
        v3 = v13.textPaint; // android.text.TextPaint
        // virtual: android.text.TextPaint.ascent -> float
        result = android.text.TextPaint.ascent(v3);
        v3 = result;
        v4 = v13.scale; // float
        v3 = v3 * v4;
        v4 = v13.textPaint; // android.text.TextPaint
        // virtual: android.text.TextPaint.descent -> float
        result = android.text.TextPaint.descent(v4);
        v4 = result;
        v5 = v13.scale; // float
        v5 = v5 * v4;
        v10 = v3;
        v11 = v5;
        if (v9 == null) goto L_009a;
        v2 += v10;
        v12 = v2;
        goto L_009c;
        v12 = v2;
        v2 = v13.scale; // float
        v3 = 1.0f; // 0x3f800000
        v3 = cmpl-float(v2, v3);
        if (v3 == null) goto L_00b2;
        android.graphics.Canvas.scale(v14, v2, v2, v1, v12);
        if (v9 == null) goto L_00c8;
        v2 = v13.expandedTitleTexture; // android.graphics.Bitmap
        v3 = v13.texturePaint; // android.graphics.Paint
        android.graphics.Canvas.drawBitmap(v14, v2, v1, v12, v3);
        goto L_00e6;
        v3 = v13.textToDraw; // java.lang.CharSequence
        v4 = 0;
        // interface: java.lang.CharSequence.length -> int
        result = java.lang.CharSequence.length(v3);
        v5 = result;
        v8 = v13.textPaint; // android.text.TextPaint
        v2 = v14;
        v6 = v1;
        v7 = v12;
        android.graphics.Canvas.drawText(v2, v3, v4, v5, v6, v7, v8);
        android.graphics.Canvas.restoreToCount(v14, v0);
        return;
    }

    public void method_40708() {
        v3 = this;
        v4 = v9;
        v0 = v3.text; // java.lang.CharSequence
        // direct: com.google.android.material.internal.CollapsingTextHelper.calculateIsRtl -> boolean
        result = com.google.android.material.internal.CollapsingTextHelper.calculateIsRtl(v3, v0);
        v0 = result;
        v1 = v3.collapsedBounds; // android.graphics.Rect
        if (v0 != null) goto L_0026;
        v1 = v1.left; // int
        v1 = (float) v1;
        goto L_0036;
        v1 = v1.right; // int
        v1 = (float) v1;
        // virtual: com.google.android.material.internal.CollapsingTextHelper.calculateCollapsedTextWidth -> float
        result = com.google.android.material.internal.CollapsingTextHelper.calculateCollapsedTextWidth(v3);
        v2 = result;
        v1 -= v2;
        v4.left = v1; // float
        v1 = v3.collapsedBounds; // android.graphics.Rect
        v1 = v1.top; // int
        v1 = (float) v1;
        v4.top = v1; // float
        if (v0 != null) goto L_005e;
        v1 = v4.left; // float
        // virtual: com.google.android.material.internal.CollapsingTextHelper.calculateCollapsedTextWidth -> float
        result = com.google.android.material.internal.CollapsingTextHelper.calculateCollapsedTextWidth(v3);
        v2 = result;
        v1 += v2;
        goto L_0068;
        v1 = v3.collapsedBounds; // android.graphics.Rect
        v1 = v1.right; // int
        v1 = (float) v1;
        v4.right = v1; // float
        v1 = v3.collapsedBounds; // android.graphics.Rect
        v1 = v1.top; // int
        v1 = (float) v1;
        // virtual: com.google.android.material.internal.CollapsingTextHelper.getCollapsedTextHeight -> float
        result = com.google.android.material.internal.CollapsingTextHelper.getCollapsedTextHeight(v3);
        v2 = result;
        v1 += v2;
        v4.bottom = v1; // float
        return;
    }

    public void method_40709() {
        v1 = this;
        v0 = v1.collapsedTextColor; // android.content.res.ColorStateList
        return v0;
    }

    public void method_40710() {
        v1 = this;
        v0 = v1.collapsedTextGravity; // int
        return v0;
    }

    public void method_40711() {
        v1 = this;
        v0 = v1.tmpPaint; // android.text.TextPaint
        com.google.android.material.internal.CollapsingTextHelper.getTextPaintCollapsed(v1, v0);
        v0 = v1.tmpPaint; // android.text.TextPaint
        // virtual: android.text.TextPaint.ascent -> float
        result = android.text.TextPaint.ascent(v0);
        v0 = result;
        v0 = -v0;
        return v0;
    }

    public void method_40712() {
        v1 = this;
        v0 = v1.collapsedTextSize; // float
        return v0;
    }

    public void method_40713() {
        v1 = this;
        v0 = v1.collapsedTypeface; // android.graphics.Typeface
        if (v0 == null) goto L_0010;
        goto L_0014;
        v0 = android.graphics.Typeface.DEFAULT; // static android.graphics.Typeface
        return v0;
    }

    public void method_40714() {
        v3 = this;
        v0 = v3.state; // int[]
        if (v0 == null) goto L_001c;
        v1 = v3.collapsedTextColor; // android.content.res.ColorStateList
        v2 = 0;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v1, v0, v2);
        v0 = result;
        return v0;
        v0 = v3.collapsedTextColor; // android.content.res.ColorStateList
        // virtual: android.content.res.ColorStateList.getDefaultColor -> int
        result = android.content.res.ColorStateList.getDefaultColor(v0);
        v0 = result;
        return v0;
    }

    public void method_40716() {
        v1 = this;
        v0 = v1.expandedTextColor; // android.content.res.ColorStateList
        return v0;
    }

    public void method_40717() {
        v1 = this;
        v0 = v1.expandedTextGravity; // int
        return v0;
    }

    public void method_40718() {
        v1 = this;
        v0 = v1.expandedTextSize; // float
        return v0;
    }

    public void method_40719() {
        v1 = this;
        v0 = v1.expandedTypeface; // android.graphics.Typeface
        if (v0 == null) goto L_0010;
        goto L_0014;
        v0 = android.graphics.Typeface.DEFAULT; // static android.graphics.Typeface
        return v0;
    }

    public void method_40720() {
        v1 = this;
        v0 = v1.expandedFraction; // float
        return v0;
    }

    public void method_40721() {
        v1 = this;
        v0 = v1.text; // java.lang.CharSequence
        return v0;
    }

    public final void method_40725() {
        v1 = this;
        v0 = v1.collapsedTextColor; // android.content.res.ColorStateList
        if (v0 == null) goto L_0018;
        // virtual: android.content.res.ColorStateList.isStateful -> boolean
        result = android.content.res.ColorStateList.isStateful(v0);
        v0 = result;
        if (v0 != null) goto L_002c;
        v0 = v1.expandedTextColor; // android.content.res.ColorStateList
        if (v0 == null) goto L_0032;
        // virtual: android.content.res.ColorStateList.isStateful -> boolean
        result = android.content.res.ColorStateList.isStateful(v0);
        v0 = result;
        if (v0 == null) goto L_0032;
        v0 = 1;
        goto L_0034;
        v0 = 0;
        return v0;
    }

     void method_40727() {
        v1 = this;
        v0 = v1.collapsedBounds; // android.graphics.Rect
        // virtual: android.graphics.Rect.width -> int
        result = android.graphics.Rect.width(v0);
        v0 = result;
        if (v0 <= 0) goto L_004a;
        v0 = v1.collapsedBounds; // android.graphics.Rect
        // virtual: android.graphics.Rect.height -> int
        result = android.graphics.Rect.height(v0);
        v0 = result;
        if (v0 <= 0) goto L_004a;
        v0 = v1.expandedBounds; // android.graphics.Rect
        // virtual: android.graphics.Rect.width -> int
        result = android.graphics.Rect.width(v0);
        v0 = result;
        if (v0 <= 0) goto L_004a;
        v0 = v1.expandedBounds; // android.graphics.Rect
        // virtual: android.graphics.Rect.height -> int
        result = android.graphics.Rect.height(v0);
        v0 = result;
        if (v0 <= 0) goto L_004a;
        v0 = 1;
        goto L_004c;
        v0 = 0;
        v1.drawTitle = v0; // boolean
        return;
    }

    public void method_40729() {
        v1 = this;
        v0 = v1.view; // android.view.View
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v0);
        v0 = result;
        if (v0 <= 0) goto L_0030;
        v0 = v1.view; // android.view.View
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v0);
        v0 = result;
        if (v0 <= 0) goto L_0030;
        com.google.android.material.internal.CollapsingTextHelper.calculateBaseOffsets(v1);
        com.google.android.material.internal.CollapsingTextHelper.calculateCurrentOffsets(v1);
        return;
    }

    public void method_40731() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.collapsedBounds; // android.graphics.Rect
        // static: com.google.android.material.internal.CollapsingTextHelper.rectEquals -> boolean
        result = com.google.android.material.internal.CollapsingTextHelper.rectEquals(v0, v2, v3, v4, v5);
        v0 = result;
        if (v0 != null) goto L_003a;
        v0 = v1.collapsedBounds; // android.graphics.Rect
        android.graphics.Rect.set(v0, v2, v3, v4, v5);
        v0 = 1;
        v1.boundsChanged = v0; // boolean
        com.google.android.material.internal.CollapsingTextHelper.onBoundsChanged(v1);
        return;
    }

    public void method_40732() {
        v3 = this;
        v4 = v9;
        v0 = v3.view; // android.view.View
        // virtual: android.view.View.getContext -> android.content.Context
        result = android.view.View.getContext(v0);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.TextAppearance; // static int[]
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v0, v4, v1);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.TextAppearance_android_textColor; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v1);
        v1 = result;
        if (v1 == null) goto L_0040;
        v1 = androidx.appcompat.R$styleable.TextAppearance_android_textColor; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.TintTypedArray.getColorStateList(v0, v1);
        v1 = result;
        v3.collapsedTextColor = v1; // android.content.res.ColorStateList
        v1 = androidx.appcompat.R$styleable.TextAppearance_android_textSize; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v1);
        v1 = result;
        if (v1 == null) goto L_0068;
        v1 = androidx.appcompat.R$styleable.TextAppearance_android_textSize; // static int
        v2 = v3.collapsedTextSize; // float
        v2 = (int) v2;
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize(v0, v1, v2);
        v1 = result;
        v1 = (float) v1;
        v3.collapsedTextSize = v1; // float
        v1 = androidx.appcompat.R$styleable.TextAppearance_android_shadowColor; // static int
        v2 = 0;
        // virtual: androidx.appcompat.widget.TintTypedArray.getInt -> int
        result = androidx.appcompat.widget.TintTypedArray.getInt(v0, v1, v2);
        v1 = result;
        v3.collapsedShadowColor = v1; // int
        v1 = androidx.appcompat.R$styleable.TextAppearance_android_shadowDx; // static int
        v2 = 0;
        // virtual: androidx.appcompat.widget.TintTypedArray.getFloat -> float
        result = androidx.appcompat.widget.TintTypedArray.getFloat(v0, v1, v2);
        v1 = result;
        v3.collapsedShadowDx = v1; // float
        v1 = androidx.appcompat.R$styleable.TextAppearance_android_shadowDy; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getFloat -> float
        result = androidx.appcompat.widget.TintTypedArray.getFloat(v0, v1, v2);
        v1 = result;
        v3.collapsedShadowDy = v1; // float
        v1 = androidx.appcompat.R$styleable.TextAppearance_android_shadowRadius; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getFloat -> float
        result = androidx.appcompat.widget.TintTypedArray.getFloat(v0, v1, v2);
        v1 = result;
        v3.collapsedShadowRadius = v1; // float
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 16;
        if (v1 < v2) goto L_00ca;
        // direct: com.google.android.material.internal.CollapsingTextHelper.readFontFamilyTypeface -> android.graphics.Typeface
        result = com.google.android.material.internal.CollapsingTextHelper.readFontFamilyTypeface(v3, v4);
        v1 = result;
        v3.collapsedTypeface = v1; // android.graphics.Typeface
        com.google.android.material.internal.CollapsingTextHelper.recalculate(v3);
        return;
    }

    public void method_40733() {
        v1 = this;
        v2 = v7;
        v0 = v1.collapsedTextColor; // android.content.res.ColorStateList
        if (v0 == v2) goto L_001a;
        v1.collapsedTextColor = v2; // android.content.res.ColorStateList
        com.google.android.material.internal.CollapsingTextHelper.recalculate(v1);
        return;
    }

    public void method_40734() {
        v1 = this;
        v2 = v7;
        v0 = v1.collapsedTextGravity; // int
        if (v0 == v2) goto L_001a;
        v1.collapsedTextGravity = v2; // int
        com.google.android.material.internal.CollapsingTextHelper.recalculate(v1);
        return;
    }

    public void method_40735() {
        v1 = this;
        v2 = v7;
        v0 = v1.collapsedTextSize; // float
        v0 = cmpl-float(v0, v2);
        if (v0 == null) goto L_001e;
        v1.collapsedTextSize = v2; // float
        com.google.android.material.internal.CollapsingTextHelper.recalculate(v1);
        return;
    }

    public void method_40736() {
        v1 = this;
        v2 = v7;
        v0 = v1.collapsedTypeface; // android.graphics.Typeface
        if (v0 == v2) goto L_001a;
        v1.collapsedTypeface = v2; // android.graphics.Typeface
        com.google.android.material.internal.CollapsingTextHelper.recalculate(v1);
        return;
    }

    public void method_40737() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.expandedBounds; // android.graphics.Rect
        // static: com.google.android.material.internal.CollapsingTextHelper.rectEquals -> boolean
        result = com.google.android.material.internal.CollapsingTextHelper.rectEquals(v0, v2, v3, v4, v5);
        v0 = result;
        if (v0 != null) goto L_003a;
        v0 = v1.expandedBounds; // android.graphics.Rect
        android.graphics.Rect.set(v0, v2, v3, v4, v5);
        v0 = 1;
        v1.boundsChanged = v0; // boolean
        com.google.android.material.internal.CollapsingTextHelper.onBoundsChanged(v1);
        return;
    }

    public void method_40738() {
        v3 = this;
        v4 = v9;
        v0 = v3.view; // android.view.View
        // virtual: android.view.View.getContext -> android.content.Context
        result = android.view.View.getContext(v0);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.TextAppearance; // static int[]
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v0, v4, v1);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.TextAppearance_android_textColor; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v1);
        v1 = result;
        if (v1 == null) goto L_0040;
        v1 = androidx.appcompat.R$styleable.TextAppearance_android_textColor; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.TintTypedArray.getColorStateList(v0, v1);
        v1 = result;
        v3.expandedTextColor = v1; // android.content.res.ColorStateList
        v1 = androidx.appcompat.R$styleable.TextAppearance_android_textSize; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v1);
        v1 = result;
        if (v1 == null) goto L_0068;
        v1 = androidx.appcompat.R$styleable.TextAppearance_android_textSize; // static int
        v2 = v3.expandedTextSize; // float
        v2 = (int) v2;
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize(v0, v1, v2);
        v1 = result;
        v1 = (float) v1;
        v3.expandedTextSize = v1; // float
        v1 = androidx.appcompat.R$styleable.TextAppearance_android_shadowColor; // static int
        v2 = 0;
        // virtual: androidx.appcompat.widget.TintTypedArray.getInt -> int
        result = androidx.appcompat.widget.TintTypedArray.getInt(v0, v1, v2);
        v1 = result;
        v3.expandedShadowColor = v1; // int
        v1 = androidx.appcompat.R$styleable.TextAppearance_android_shadowDx; // static int
        v2 = 0;
        // virtual: androidx.appcompat.widget.TintTypedArray.getFloat -> float
        result = androidx.appcompat.widget.TintTypedArray.getFloat(v0, v1, v2);
        v1 = result;
        v3.expandedShadowDx = v1; // float
        v1 = androidx.appcompat.R$styleable.TextAppearance_android_shadowDy; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getFloat -> float
        result = androidx.appcompat.widget.TintTypedArray.getFloat(v0, v1, v2);
        v1 = result;
        v3.expandedShadowDy = v1; // float
        v1 = androidx.appcompat.R$styleable.TextAppearance_android_shadowRadius; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getFloat -> float
        result = androidx.appcompat.widget.TintTypedArray.getFloat(v0, v1, v2);
        v1 = result;
        v3.expandedShadowRadius = v1; // float
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 16;
        if (v1 < v2) goto L_00ca;
        // direct: com.google.android.material.internal.CollapsingTextHelper.readFontFamilyTypeface -> android.graphics.Typeface
        result = com.google.android.material.internal.CollapsingTextHelper.readFontFamilyTypeface(v3, v4);
        v1 = result;
        v3.expandedTypeface = v1; // android.graphics.Typeface
        com.google.android.material.internal.CollapsingTextHelper.recalculate(v3);
        return;
    }

    public void method_40739() {
        v1 = this;
        v2 = v7;
        v0 = v1.expandedTextColor; // android.content.res.ColorStateList
        if (v0 == v2) goto L_001a;
        v1.expandedTextColor = v2; // android.content.res.ColorStateList
        com.google.android.material.internal.CollapsingTextHelper.recalculate(v1);
        return;
    }

    public void method_40740() {
        v1 = this;
        v2 = v7;
        v0 = v1.expandedTextGravity; // int
        if (v0 == v2) goto L_001a;
        v1.expandedTextGravity = v2; // int
        com.google.android.material.internal.CollapsingTextHelper.recalculate(v1);
        return;
    }

    public void method_40741() {
        v1 = this;
        v2 = v7;
        v0 = v1.expandedTextSize; // float
        v0 = cmpl-float(v0, v2);
        if (v0 == null) goto L_001e;
        v1.expandedTextSize = v2; // float
        com.google.android.material.internal.CollapsingTextHelper.recalculate(v1);
        return;
    }

    public void method_40742() {
        v1 = this;
        v2 = v7;
        v0 = v1.expandedTypeface; // android.graphics.Typeface
        if (v0 == v2) goto L_001a;
        v1.expandedTypeface = v2; // android.graphics.Typeface
        com.google.android.material.internal.CollapsingTextHelper.recalculate(v1);
        return;
    }

    public void method_40743() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        v1 = 1.0f; // 0x3f800000
        // static: androidx.core.math.MathUtils.clamp -> float
        result = androidx.core.math.MathUtils.clamp(v3, v0, v1);
        v3 = result;
        v0 = v2.expandedFraction; // float
        v0 = cmpl-float(v3, v0);
        if (v0 == null) goto L_002c;
        v2.expandedFraction = v3; // float
        com.google.android.material.internal.CollapsingTextHelper.calculateCurrentOffsets(v2);
        return;
    }

    public void method_40745() {
        v0 = this;
        v1 = v6;
        v0.positionInterpolator = v1; // android.animation.TimeInterpolator
        com.google.android.material.internal.CollapsingTextHelper.recalculate(v0);
        return;
    }

    public final void method_40746() {
        v1 = this;
        v2 = v7;
        v1.state = v2; // int[]
        // virtual: com.google.android.material.internal.CollapsingTextHelper.isStateful -> boolean
        result = com.google.android.material.internal.CollapsingTextHelper.isStateful(v1);
        v0 = result;
        if (v0 == null) goto L_0022;
        com.google.android.material.internal.CollapsingTextHelper.recalculate(v1);
        v0 = 1;
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_40747() {
        v1 = this;
        v2 = v7;
        if (v2 == null) goto L_001c;
        v0 = v1.text; // java.lang.CharSequence
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v2, v0);
        v0 = result;
        if (v0 != null) goto L_0032;
        v1.text = v2; // java.lang.CharSequence
        v0 = 0;
        v1.textToDraw = v0; // java.lang.CharSequence
        com.google.android.material.internal.CollapsingTextHelper.clearTexture(v1);
        com.google.android.material.internal.CollapsingTextHelper.recalculate(v1);
        return;
    }

    public void method_40748() {
        v0 = this;
        v1 = v6;
        v0.textSizeInterpolator = v1; // android.animation.TimeInterpolator
        com.google.android.material.internal.CollapsingTextHelper.recalculate(v0);
        return;
    }

    public void method_40749() {
        v0 = this;
        v1 = v6;
        v0.expandedTypeface = v1; // android.graphics.Typeface
        v0.collapsedTypeface = v1; // android.graphics.Typeface
        com.google.android.material.internal.CollapsingTextHelper.recalculate(v0);
        return;
    }

}
