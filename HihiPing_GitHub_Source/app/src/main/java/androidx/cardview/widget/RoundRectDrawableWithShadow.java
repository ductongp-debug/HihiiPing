package androidx.cardview.widget;

// Decompiled from: Landroidx/cardview/widget/RoundRectDrawableWithShadow;
 class RoundRectDrawableWithShadow extends android.graphics.drawable.Drawable {

    // --- Static Fields ---
    private static final double COS_45;
    private static final float SHADOW_MULTIPLIER;
    static androidx.cardview.widget.RoundRectDrawableWithShadow$RoundRectHelper sRoundRectHelper;

    // --- Instance Fields ---
    private boolean mAddPaddingForCorners;
    private android.content.res.ColorStateList mBackground;
    private final android.graphics.RectF mCardBounds;
    private float mCornerRadius;
    private android.graphics.Paint mCornerShadowPaint;
    private android.graphics.Path mCornerShadowPath;
    private boolean mDirty;
    private android.graphics.Paint mEdgeShadowPaint;
    private final int mInsetShadow;
    private android.graphics.Paint mPaint;
    private boolean mPrintedShadowClipWarning;
    private float mRawMaxShadowSize;
    private float mRawShadowSize;
    private final int mShadowEndColor;
    private float mShadowSize;
    private final int mShadowStartColor;

    static {
        v0 = 4631530004285489152L;
        // static: java.lang.Math.toRadians -> double
        result = java.lang.Math.toRadians(v0, v1);
        v0 = result;
        // static: java.lang.Math.cos -> double
        result = java.lang.Math.cos(v0, v1);
        v0 = result;
        androidx.cardview.widget.RoundRectDrawableWithShadow.COS_45 = v0; // static double
        return;
    }

     void RoundRectDrawableWithShadow(android.content.res.Resources p0, android.content.res.ColorStateList p1, float p2, float p3, float p4) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v8 = p4;
        v3 = /* new android.graphics.drawable.Drawable(); */ android.graphics.drawable.Drawable.<init>(v3);
        v0 = 1;
        v3.mDirty = v0; // boolean
        v3.mAddPaddingForCorners = v0; // boolean
        v0 = 0;
        v3.mPrintedShadowClipWarning = v0; // boolean
        v1 = androidx.cardview.R$color.cardview_shadow_start_color; // static int
        // virtual: android.content.res.Resources.getColor -> int
        result = android.content.res.Resources.getColor(v4, v1);
        v1 = result;
        v3.mShadowStartColor = v1; // int
        v1 = androidx.cardview.R$color.cardview_shadow_end_color; // static int
        // virtual: android.content.res.Resources.getColor -> int
        result = android.content.res.Resources.getColor(v4, v1);
        v1 = result;
        v3.mShadowEndColor = v1; // int
        v1 = androidx.cardview.R$dimen.cardview_compat_inset_shadow; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v4, v1);
        v1 = result;
        v3.mInsetShadow = v1; // int
        v1 = new android.graphics.Paint();
        v2 = 5;
        v1 = /* new android.graphics.Paint(v2); */ android.graphics.Paint.<init>(v1, v2);
        v3.mPaint = v1; // android.graphics.Paint
        androidx.cardview.widget.RoundRectDrawableWithShadow.setBackground(v3, v5);
        v1 = new android.graphics.Paint();
        v1 = /* new android.graphics.Paint(v2); */ android.graphics.Paint.<init>(v1, v2);
        v3.mCornerShadowPaint = v1; // android.graphics.Paint
        v2 = android.graphics.Paint$Style.FILL; // static android.graphics.Paint$Style
        android.graphics.Paint.setStyle(v1, v2);
        v1 = 0.5f; // 0x3f000000
        v1 += v6;
        v1 = (int) v1;
        v1 = (float) v1;
        v3.mCornerRadius = v1; // float
        v1 = new android.graphics.RectF();
        v1 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v1);
        v3.mCardBounds = v1; // android.graphics.RectF
        v1 = new android.graphics.Paint();
        v2 = v3.mCornerShadowPaint; // android.graphics.Paint
        v1 = /* new android.graphics.Paint(v2); */ android.graphics.Paint.<init>(v1, v2);
        v3.mEdgeShadowPaint = v1; // android.graphics.Paint
        android.graphics.Paint.setAntiAlias(v1, v0);
        androidx.cardview.widget.RoundRectDrawableWithShadow.setShadowSize(v3, v7, v8);
        return;
    }

    private void buildComponents(android.graphics.Rect p0) {
        v6 = this;
        v7 = p0;
        v0 = v6.mRawMaxShadowSize; // float
        v1 = 1.5f; // 0x3fc00000
        v0 = v0 * v1;
        v1 = v6.mCardBounds; // android.graphics.RectF
        v2 = v7.left; // int
        v2 = (float) v2;
        v3 = v6.mRawMaxShadowSize; // float
        v2 += v3;
        v3 = v7.top; // int
        v3 = (float) v3;
        v3 += v0;
        v4 = v7.right; // int
        v4 = (float) v4;
        v5 = v6.mRawMaxShadowSize; // float
        v4 -= v5;
        v5 = v7.bottom; // int
        v5 = (float) v5;
        v5 -= v0;
        android.graphics.RectF.set(v1, v2, v3, v4, v5);
        androidx.cardview.widget.RoundRectDrawableWithShadow.buildShadowCorners(v6);
        return;
    }

    private void buildShadowCorners() {
        v26 = this;
        v0 = v26;
        v1 = new android.graphics.RectF();
        v2 = v0.mCornerRadius; // float
        v3 = -v2;
        v4 = -v2;
        v1 = /* new android.graphics.RectF(v3, v4, v2, v2); */ android.graphics.RectF.<init>(v1, v3, v4, v2, v2);
        v2 = new android.graphics.RectF();
        v2 = /* new android.graphics.RectF(v1); */ android.graphics.RectF.<init>(v2, v1);
        v3 = v0.mShadowSize; // float
        v4 = -v3;
        v3 = -v3;
        android.graphics.RectF.inset(v2, v4, v3);
        v3 = v0.mCornerShadowPath; // android.graphics.Path
        if (v3 != null) goto L_004a;
        v3 = new android.graphics.Path();
        v3 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v3);
        v0.mCornerShadowPath = v3; // android.graphics.Path
        goto L_0050;
        android.graphics.Path.reset(v3);
        v3 = v0.mCornerShadowPath; // android.graphics.Path
        v4 = android.graphics.Path$FillType.EVEN_ODD; // static android.graphics.Path$FillType
        android.graphics.Path.setFillType(v3, v4);
        v3 = v0.mCornerShadowPath; // android.graphics.Path
        v4 = v0.mCornerRadius; // float
        v4 = -v4;
        v5 = 0;
        android.graphics.Path.moveTo(v3, v4, v5);
        v3 = v0.mCornerShadowPath; // android.graphics.Path
        v4 = v0.mShadowSize; // float
        v4 = -v4;
        android.graphics.Path.rLineTo(v3, v4, v5);
        v3 = v0.mCornerShadowPath; // android.graphics.Path
        v4 = 180.0f; // 0x43340000
        v6 = 90.0f; // 0x42b40000
        v7 = 0;
        android.graphics.Path.arcTo(v3, v2, v4, v6, v7);
        v3 = v0.mCornerShadowPath; // android.graphics.Path
        v4 = 270.0f; // 0x43870000
        v6 = -90.0f; // 0xc2b40000
        android.graphics.Path.arcTo(v3, v1, v4, v6, v7);
        v3 = v0.mCornerShadowPath; // android.graphics.Path
        android.graphics.Path.close(v3);
        v3 = v0.mCornerRadius; // float
        v4 = v0.mShadowSize; // float
        v4 += v3;
        v3 /= v4;
        v4 = v0.mCornerShadowPaint; // android.graphics.Paint
        v6 = new android.graphics.RadialGradient();
        v9 = 0;
        v10 = 0;
        v8 = v0.mCornerRadius; // float
        v11 = v0.mShadowSize; // float
        v11 += v8;
        v15 = 3;
        v12 = new int[v15];
        v8 = v0.mShadowStartColor; // int
        v0[v12] = v8;
        v16 = 1;
        v0[v12] = v8;
        v8 = v0.mShadowEndColor; // int
        v17 = 2;
        v0[v12] = v8;
        v13 = new float[v15];
        v0[v13] = v5;
        v0[v13] = v3;
        v5 = 1.0f; // 0x3f800000
        v0[v13] = v5;
        v14 = android.graphics.Shader$TileMode.CLAMP; // static android.graphics.Shader$TileMode
        v8 = v6;
        android.graphics.RadialGradient.<init>(v8, v9, v10, v11, v12, v13, v14);
        // virtual: android.graphics.Paint.setShader -> android.graphics.Shader
        result = android.graphics.Paint.setShader(v4, v6);
        v4 = v0.mEdgeShadowPaint; // android.graphics.Paint
        v5 = new android.graphics.LinearGradient();
        v19 = 0;
        v6 = v0.mCornerRadius; // float
        v8 = -v6;
        v9 = v0.mShadowSize; // float
        v20 = v8 + v9;
        v21 = 0;
        v6 = -v6;
        v22 = v6 - v9;
        v6 = new int[v15];
        v8 = v0.mShadowStartColor; // int
        v0[v6] = v8;
        v0[v6] = v8;
        v8 = v0.mShadowEndColor; // int
        v0[v6] = v8;
        v8 = new float[v15];
        // fill-array-data v8
        v25 = android.graphics.Shader$TileMode.CLAMP; // static android.graphics.Shader$TileMode
        v18 = v5;
        v23 = v6;
        v24 = v8;
        android.graphics.LinearGradient.<init>(v18, v19, v20, v21, v22, v23, v24, v25);
        // virtual: android.graphics.Paint.setShader -> android.graphics.Shader
        result = android.graphics.Paint.setShader(v4, v5);
        v4 = v0.mEdgeShadowPaint; // android.graphics.Paint
        android.graphics.Paint.setAntiAlias(v4, v7);
        return;
        v0 = v0;
        v0 = v0;
        v15 = -v3;
    }

    static float calculateHorizontalPadding(float p0, float p1, boolean p2) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        if (v8 == null) goto L_0028;
        v0 = (double) v6;
        v2 = 4607182418800017408L;
        v4 = androidx.cardview.widget.RoundRectDrawableWithShadow.COS_45; // static double
        v2 -= v4;
        v4 = (double) v7;
        v2 = v2 * v4;
        v0 += v2;
        v0 = (float) v0;
        return v0;
        return v6;
    }

    static float calculateVerticalPadding(float p0, float p1, boolean p2) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v0 = 1.5f; // 0x3fc00000
        if (v8 == null) goto L_0030;
        v0 = v0 * v6;
        v0 = (double) v0;
        v2 = 4607182418800017408L;
        v4 = androidx.cardview.widget.RoundRectDrawableWithShadow.COS_45; // static double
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
        v12 = this;
        v13 = p0;
        v0 = v12.mCornerRadius; // float
        v1 = -v0;
        v2 = v12.mShadowSize; // float
        v1 -= v2;
        v2 = v12.mInsetShadow; // int
        v2 = (float) v2;
        v0 += v2;
        v2 = v12.mRawShadowSize; // float
        v9 = 2.0f; // 0x40000000
        v2 /= v9;
        v0 += v2;
        v2 = v12.mCardBounds; // android.graphics.RectF
        // virtual: android.graphics.RectF.width -> float
        result = android.graphics.RectF.width(v2);
        v2 = result;
        v3 = v0 * v9;
        v2 -= v3;
        v3 = 1;
        v4 = 0;
        v5 = 0;
        v2 = cmpl-float(v2, v5);
        if (v2 <= 0) goto L_004c;
        v2 = 1;
        goto L_004e;
        v2 = 0;
        v6 = v12.mCardBounds; // android.graphics.RectF
        // virtual: android.graphics.RectF.height -> float
        result = android.graphics.RectF.height(v6);
        v6 = result;
        v7 = v0 * v9;
        v6 -= v7;
        v5 = cmpl-float(v6, v5);
        if (v5 <= 0) goto L_006a;
        goto L_006c;
        v3 = 0;
        v10 = v3;
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v13);
        v11 = result;
        v3 = v12.mCardBounds; // android.graphics.RectF
        v3 = v3.left; // float
        v3 += v0;
        v4 = v12.mCardBounds; // android.graphics.RectF
        v4 = v4.top; // float
        v4 += v0;
        android.graphics.Canvas.translate(v13, v3, v4);
        v3 = v12.mCornerShadowPath; // android.graphics.Path
        v4 = v12.mCornerShadowPaint; // android.graphics.Paint
        android.graphics.Canvas.drawPath(v13, v3, v4);
        if (v2 == null) goto L_00cc;
        v4 = 0;
        v3 = v12.mCardBounds; // android.graphics.RectF
        // virtual: android.graphics.RectF.width -> float
        result = android.graphics.RectF.width(v3);
        v3 = result;
        v5 = v0 * v9;
        v6 = v3 - v5;
        v3 = v12.mCornerRadius; // float
        v7 = -v3;
        v8 = v12.mEdgeShadowPaint; // android.graphics.Paint
        v3 = v13;
        v5 = v1;
        android.graphics.Canvas.drawRect(v3, v4, v5, v6, v7, v8);
        android.graphics.Canvas.restoreToCount(v13, v11);
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v13);
        v11 = result;
        v3 = v12.mCardBounds; // android.graphics.RectF
        v3 = v3.right; // float
        v3 -= v0;
        v4 = v12.mCardBounds; // android.graphics.RectF
        v4 = v4.bottom; // float
        v4 -= v0;
        android.graphics.Canvas.translate(v13, v3, v4);
        v3 = 180.0f; // 0x43340000
        android.graphics.Canvas.rotate(v13, v3);
        v3 = v12.mCornerShadowPath; // android.graphics.Path
        v4 = v12.mCornerShadowPaint; // android.graphics.Paint
        android.graphics.Canvas.drawPath(v13, v3, v4);
        if (v2 == null) goto L_0142;
        v4 = 0;
        v3 = v12.mCardBounds; // android.graphics.RectF
        // virtual: android.graphics.RectF.width -> float
        result = android.graphics.RectF.width(v3);
        v3 = result;
        v5 = v0 * v9;
        v6 = v3 - v5;
        v3 = v12.mCornerRadius; // float
        v3 = -v3;
        v5 = v12.mShadowSize; // float
        v7 = v3 + v5;
        v8 = v12.mEdgeShadowPaint; // android.graphics.Paint
        v3 = v13;
        v5 = v1;
        android.graphics.Canvas.drawRect(v3, v4, v5, v6, v7, v8);
        android.graphics.Canvas.restoreToCount(v13, v11);
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v13);
        v11 = result;
        v3 = v12.mCardBounds; // android.graphics.RectF
        v3 = v3.left; // float
        v3 += v0;
        v4 = v12.mCardBounds; // android.graphics.RectF
        v4 = v4.bottom; // float
        v4 -= v0;
        android.graphics.Canvas.translate(v13, v3, v4);
        v3 = 270.0f; // 0x43870000
        android.graphics.Canvas.rotate(v13, v3);
        v3 = v12.mCornerShadowPath; // android.graphics.Path
        v4 = v12.mCornerShadowPaint; // android.graphics.Paint
        android.graphics.Canvas.drawPath(v13, v3, v4);
        if (v10 == null) goto L_01b0;
        v4 = 0;
        v3 = v12.mCardBounds; // android.graphics.RectF
        // virtual: android.graphics.RectF.height -> float
        result = android.graphics.RectF.height(v3);
        v3 = result;
        v5 = v0 * v9;
        v6 = v3 - v5;
        v3 = v12.mCornerRadius; // float
        v7 = -v3;
        v8 = v12.mEdgeShadowPaint; // android.graphics.Paint
        v3 = v13;
        v5 = v1;
        android.graphics.Canvas.drawRect(v3, v4, v5, v6, v7, v8);
        android.graphics.Canvas.restoreToCount(v13, v11);
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v13);
        v11 = result;
        v3 = v12.mCardBounds; // android.graphics.RectF
        v3 = v3.right; // float
        v3 -= v0;
        v4 = v12.mCardBounds; // android.graphics.RectF
        v4 = v4.top; // float
        v4 += v0;
        android.graphics.Canvas.translate(v13, v3, v4);
        v3 = 90.0f; // 0x42b40000
        android.graphics.Canvas.rotate(v13, v3);
        v3 = v12.mCornerShadowPath; // android.graphics.Path
        v4 = v12.mCornerShadowPaint; // android.graphics.Paint
        android.graphics.Canvas.drawPath(v13, v3, v4);
        if (v10 == null) goto L_021e;
        v4 = 0;
        v3 = v12.mCardBounds; // android.graphics.RectF
        // virtual: android.graphics.RectF.height -> float
        result = android.graphics.RectF.height(v3);
        v3 = result;
        v9 = v9 * v0;
        v6 = v3 - v9;
        v3 = v12.mCornerRadius; // float
        v7 = -v3;
        v8 = v12.mEdgeShadowPaint; // android.graphics.Paint
        v3 = v13;
        v5 = v1;
        android.graphics.Canvas.drawRect(v3, v4, v5, v6, v7, v8);
        android.graphics.Canvas.restoreToCount(v13, v11);
        return;
    }

    private void setBackground(android.content.res.ColorStateList p0) {
        v4 = this;
        v5 = p0;
        if (v5 != null) goto L_0018;
        v0 = 0;
        // static: android.content.res.ColorStateList.valueOf -> android.content.res.ColorStateList
        result = android.content.res.ColorStateList.valueOf(v0);
        v0 = result;
        goto L_001a;
        v0 = v5;
        v4.mBackground = v0; // android.content.res.ColorStateList
        v1 = v4.mPaint; // android.graphics.Paint
        // virtual: androidx.cardview.widget.RoundRectDrawableWithShadow.getState -> int[]
        result = androidx.cardview.widget.RoundRectDrawableWithShadow.getState(v4);
        v2 = result;
        v3 = v4.mBackground; // android.content.res.ColorStateList
        // virtual: android.content.res.ColorStateList.getDefaultColor -> int
        result = android.content.res.ColorStateList.getDefaultColor(v3);
        v3 = result;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v0, v2, v3);
        v0 = result;
        android.graphics.Paint.setColor(v1, v0);
        return;
    }

    private void setShadowSize(float p0, float p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v0 = ". Must be >= 0";
        v1 = 0;
        v2 = cmpg-float(v5, v1);
        if (v2 < 0) goto L_00d2;
        v1 = cmpg-float(v6, v1);
        if (v1 < 0) goto L_009c;
        // direct: androidx.cardview.widget.RoundRectDrawableWithShadow.toEven -> int
        result = androidx.cardview.widget.RoundRectDrawableWithShadow.toEven(v4, v5);
        v0 = result;
        v5 = (float) v0;
        // direct: androidx.cardview.widget.RoundRectDrawableWithShadow.toEven -> int
        result = androidx.cardview.widget.RoundRectDrawableWithShadow.toEven(v4, v6);
        v0 = result;
        v6 = (float) v0;
        v0 = 1;
        v1 = cmpl-float(v5, v6);
        if (v1 <= 0) goto L_0050;
        v5 = v6;
        v1 = v4.mPrintedShadowClipWarning; // boolean
        if (v1 != null) goto L_0050;
        v4.mPrintedShadowClipWarning = v0; // boolean
        v1 = v4.mRawShadowSize; // float
        v1 = cmpl-float(v1, v5);
        if (v1 != null) goto L_006a;
        v1 = v4.mRawMaxShadowSize; // float
        v1 = cmpl-float(v1, v6);
        if (v1 != null) goto L_006a;
        return;
        v4.mRawShadowSize = v5; // float
        v4.mRawMaxShadowSize = v6; // float
        v1 = 1.5f; // 0x3fc00000
        v1 = v1 * v5;
        v2 = v4.mInsetShadow; // int
        v2 = (float) v2;
        v1 += v2;
        v2 = 0.5f; // 0x3f000000
        v1 += v2;
        v1 = (int) v1;
        v1 = (float) v1;
        v4.mShadowSize = v1; // float
        v4.mDirty = v0; // boolean
        androidx.cardview.widget.RoundRectDrawableWithShadow.invalidateSelf(v4);
        return;
        v1 = new java.lang.IllegalArgumentException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Invalid max shadow size ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v0 = result;
        v1 = /* new java.lang.IllegalArgumentException(v0); */ java.lang.IllegalArgumentException.<init>(v1, v0);
        throw v1;
        v1 = new java.lang.IllegalArgumentException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Invalid shadow size ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v0 = result;
        v1 = /* new java.lang.IllegalArgumentException(v0); */ java.lang.IllegalArgumentException.<init>(v1, v0);
        throw v1;
    }

    private int toEven(float p0) {
        v3 = this;
        v4 = p0;
        v0 = 0.5f; // 0x3f000000
        v0 += v4;
        v0 = (int) v0;
        v1 = v0 % 2;
        v2 = 1;
        if (v1 != v2) goto L_0020;
        v1 = v0 + -1;
        return v1;
        return v0;
    }

    public void RoundRectDrawableWithShadow(android.view.ViewGroup p0) {
        v4 = this;
        v5 = p0;
        v0 = v4.mDirty; // boolean
        if (v0 == null) goto L_0024;
        // virtual: androidx.cardview.widget.RoundRectDrawableWithShadow.getBounds -> android.graphics.Rect
        result = androidx.cardview.widget.RoundRectDrawableWithShadow.getBounds(v4);
        v0 = result;
        androidx.cardview.widget.RoundRectDrawableWithShadow.buildComponents(v4, v0);
        v0 = 0;
        v4.mDirty = v0; // boolean
        v0 = v4.mRawShadowSize; // float
        v1 = 2.0f; // 0x40000000
        v0 /= v1;
        v2 = 0;
        android.graphics.Canvas.translate(v5, v2, v0);
        androidx.cardview.widget.RoundRectDrawableWithShadow.drawShadow(v4, v5);
        v0 = v4.mRawShadowSize; // float
        v0 = -v0;
        v0 /= v1;
        android.graphics.Canvas.translate(v5, v2, v0);
        v0 = androidx.cardview.widget.RoundRectDrawableWithShadow.sRoundRectHelper; // static androidx.cardview.widget.RoundRectDrawableWithShadow$RoundRectHelper
        v1 = v4.mCardBounds; // android.graphics.RectF
        v2 = v4.mCornerRadius; // float
        v3 = v4.mPaint; // android.graphics.Paint
        androidx.cardview.widget.RoundRectDrawableWithShadow$RoundRectHelper.drawRoundRect(v0, v5, v1, v2, v3);
        return;
    }

     void enter() {
        v1 = this;
        v0 = v1.mBackground; // android.content.res.ColorStateList
        return v0;
    }

     void exit() {
        v1 = this;
        v0 = v1.mCornerRadius; // float
        return v0;
    }

     androidx.transition.Scene getCurrentScene(android.view.View p0) {
        v0 = this;
        v1 = p0;
        // virtual: androidx.cardview.widget.RoundRectDrawableWithShadow.getPadding -> boolean
        result = androidx.cardview.widget.RoundRectDrawableWithShadow.getPadding(v0, v1);
        return;
    }

     androidx.transition.Scene getSceneForLayout(android.view.ViewGroup p0, int p1, android.content.Context p2) {
        v1 = this;
        v0 = v1.mRawMaxShadowSize; // float
        return v0;
    }

     android.view.ViewGroup getSceneRoot() {
        v5 = this;
        v0 = v5.mRawMaxShadowSize; // float
        v1 = v5.mCornerRadius; // float
        v2 = v5.mInsetShadow; // int
        v2 = (float) v2;
        v1 += v2;
        v2 = 1.5f; // 0x3fc00000
        v3 = v0 * v2;
        v4 = 2.0f; // 0x40000000
        v3 /= v4;
        v1 += v3;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v0, v1);
        v0 = result;
        v0 = v0 * v4;
        v1 = v5.mRawMaxShadowSize; // float
        v1 = v1 * v2;
        v2 = v5.mInsetShadow; // int
        v2 = (float) v2;
        v1 += v2;
        v1 = v1 * v4;
        v1 += v0;
        return v1;
    }

     boolean isCreatedFromLayoutResource() {
        v4 = this;
        v0 = v4.mRawMaxShadowSize; // float
        v1 = v4.mCornerRadius; // float
        v2 = v4.mInsetShadow; // int
        v2 = (float) v2;
        v1 += v2;
        v2 = 2.0f; // 0x40000000
        v3 = v0 / v2;
        v1 += v3;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v0, v1);
        v0 = result;
        v0 = v0 * v2;
        v1 = v4.mRawMaxShadowSize; // float
        v3 = v4.mInsetShadow; // int
        v3 = (float) v3;
        v1 += v3;
        v1 = v1 * v2;
        v1 += v0;
        return v1;
    }

    public void setCurrentScene(android.view.View p0, androidx.transition.Scene p1) {
        v1 = this;
        v0 = -3;
        return v0;
    }

    public void setEnterAction(java.lang.Runnable p0) {
        v4 = this;
        v5 = p0;
        v0 = v4.mRawMaxShadowSize; // float
        v1 = v4.mCornerRadius; // float
        v2 = v4.mAddPaddingForCorners; // boolean
        // static: androidx.cardview.widget.RoundRectDrawableWithShadow.calculateVerticalPadding -> float
        result = androidx.cardview.widget.RoundRectDrawableWithShadow.calculateVerticalPadding(v0, v1, v2);
        v0 = result;
        v0 = (double) v0;
        // static: java.lang.Math.ceil -> double
        result = java.lang.Math.ceil(v0, v1);
        v0 = result;
        v0 = (int) v0;
        v1 = v4.mRawMaxShadowSize; // float
        v2 = v4.mCornerRadius; // float
        v3 = v4.mAddPaddingForCorners; // boolean
        // static: androidx.cardview.widget.RoundRectDrawableWithShadow.calculateHorizontalPadding -> float
        result = androidx.cardview.widget.RoundRectDrawableWithShadow.calculateHorizontalPadding(v1, v2, v3);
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

     void setExitAction(java.lang.Runnable p0) {
        v1 = this;
        v0 = v1.mRawShadowSize; // float
        return v0;
    }

    public int getMaxDistance(android.view.ViewGroup p0) {
        v1 = this;
        v0 = v1.mBackground; // android.content.res.ColorStateList
        if (v0 == null) goto L_0018;
        // virtual: android.content.res.ColorStateList.isStateful -> boolean
        result = android.content.res.ColorStateList.isStateful(v0);
        v0 = result;
        if (v0 != null) goto L_0024;
        // super: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v1);
        v0 = result;
        if (v0 == null) goto L_0028;
        v0 = 1;
        goto L_002a;
        v0 = 0;
        return v0;
    }

    protected long getStartDelay(android.view.ViewGroup p0, androidx.transition.Transition p1, androidx.transition.TransitionValues p2, androidx.transition.TransitionValues p3) {
        v1 = this;
        v2 = p0;
        android.graphics.drawable.Drawable.onBoundsChange(v1, v2);
        v0 = 1;
        v1.mDirty = v0; // boolean
        return;
    }

    protected int getViewVisibility(androidx.transition.TransitionValues p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mBackground; // android.content.res.ColorStateList
        // virtual: android.content.res.ColorStateList.getDefaultColor -> int
        result = android.content.res.ColorStateList.getDefaultColor(v0);
        v1 = result;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v0, v3, v1);
        v0 = result;
        v1 = v2.mPaint; // android.graphics.Paint
        // virtual: android.graphics.Paint.getColor -> int
        result = android.graphics.Paint.getColor(v1);
        v1 = result;
        if (v1 != v0) goto L_0030;
        v1 = 0;
        return v1;
        v1 = v2.mPaint; // android.graphics.Paint
        android.graphics.Paint.setColor(v1, v0);
        v1 = 1;
        v2.mDirty = v1; // boolean
        androidx.cardview.widget.RoundRectDrawableWithShadow.invalidateSelf(v2);
        return v1;
    }

     int getViewX(androidx.transition.TransitionValues p0) {
        v0 = this;
        v1 = p0;
        v0.mAddPaddingForCorners = v1; // boolean
        androidx.cardview.widget.RoundRectDrawableWithShadow.invalidateSelf(v0);
        return;
    }

    public int getViewY(androidx.transition.TransitionValues p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mPaint; // android.graphics.Paint
        android.graphics.Paint.setAlpha(v0, v2);
        v0 = v1.mCornerShadowPaint; // android.graphics.Paint
        android.graphics.Paint.setAlpha(v0, v2);
        v0 = v1.mEdgeShadowPaint; // android.graphics.Paint
        android.graphics.Paint.setAlpha(v0, v2);
        return;
    }

     void setSide(int p0) {
        v0 = this;
        v1 = p0;
        androidx.cardview.widget.RoundRectDrawableWithShadow.setBackground(v0, v1);
        androidx.cardview.widget.RoundRectDrawableWithShadow.invalidateSelf(v0);
        return;
    }

    public void RoundRectDrawableWithShadow() {
        v1 = this;
        v2 = v7;
        v0 = v1.mPaint; // android.graphics.Paint
        // virtual: android.graphics.Paint.setColorFilter -> android.graphics.ColorFilter
        result = android.graphics.Paint.setColorFilter(v0, v2);
        return;
    }

     float getGoneX(android.view.ViewGroup p0, android.view.View p1) {
        v3 = this;
        v4 = p0;
        v0 = 0;
        v0 = cmpg-float(v4, v0);
        if (v0 < 0) goto L_003c;
        v0 = 0.5f; // 0x3f000000
        v0 += v4;
        v0 = (int) v0;
        v4 = (float) v0;
        v0 = v3.mCornerRadius; // float
        v0 = cmpl-float(v0, v4);
        if (v0 != null) goto L_002a;
        return;
        v3.mCornerRadius = v4; // float
        v0 = 1;
        v3.mDirty = v0; // boolean
        androidx.cardview.widget.RoundRectDrawableWithShadow.invalidateSelf(v3);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Invalid radius ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v2 = ". Must be >= 0";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

     void RoundRectDrawableWithShadow() {
        v1 = this;
        v2 = v7;
        v0 = v1.mRawShadowSize; // float
        androidx.cardview.widget.RoundRectDrawableWithShadow.setShadowSize(v1, v0, v2);
        return;
    }

     float getGoneX(android.view.ViewGroup p0, android.view.View p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mRawMaxShadowSize; // float
        androidx.cardview.widget.RoundRectDrawableWithShadow.setShadowSize(v1, v2, v0);
        return;
    }

}
