package androidx.appcompat.graphics.drawable;

// Decompiled from: Landroidx/appcompat/graphics/drawable/DrawerArrowDrawable;
public class DrawerArrowDrawable extends android.graphics.drawable.Drawable {

    // --- Static Fields ---
    public static final int ARROW_DIRECTION_END;
    public static final int ARROW_DIRECTION_LEFT;
    public static final int ARROW_DIRECTION_RIGHT;
    public static final int ARROW_DIRECTION_START;
    private static final float ARROW_HEAD_ANGLE;

    // --- Instance Fields ---
    private float mArrowHeadLength;
    private float mArrowShaftLength;
    private float mBarGap;
    private float mBarLength;
    private int mDirection;
    private float mMaxCutForBarSize;
    private final android.graphics.Paint mPaint;
    private final android.graphics.Path mPath;
    private float mProgress;
    private final int mSize;
    private boolean mSpin;
    private boolean mVerticalMirror;

    static {
        v0 = 4631530004285489152L;
        // static: java.lang.Math.toRadians -> double
        result = java.lang.Math.toRadians(v0, v1);
        v0 = result;
        v0 = (float) v0;
        androidx.appcompat.graphics.drawable.DrawerArrowDrawable.ARROW_HEAD_ANGLE = v0; // static float
        return;
    }

    public void DrawerArrowDrawable(android.content.Context p0) {
        v7 = this;
        v8 = p0;
        v7 = /* new android.graphics.drawable.Drawable(); */ android.graphics.drawable.Drawable.<init>(v7);
        v0 = new android.graphics.Paint();
        v0 = /* new android.graphics.Paint(); */ android.graphics.Paint.<init>(v0);
        v7.mPaint = v0; // android.graphics.Paint
        v1 = new android.graphics.Path();
        v1 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v1);
        v7.mPath = v1; // android.graphics.Path
        v1 = 0;
        v7.mVerticalMirror = v1; // boolean
        v2 = 2;
        v7.mDirection = v2; // int
        v2 = android.graphics.Paint$Style.STROKE; // static android.graphics.Paint$Style
        android.graphics.Paint.setStyle(v0, v2);
        v2 = android.graphics.Paint$Join.MITER; // static android.graphics.Paint$Join
        android.graphics.Paint.setStrokeJoin(v0, v2);
        v2 = android.graphics.Paint$Cap.BUTT; // static android.graphics.Paint$Cap
        android.graphics.Paint.setStrokeCap(v0, v2);
        v2 = 1;
        android.graphics.Paint.setAntiAlias(v0, v2);
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v8);
        v0 = result;
        v3 = androidx.appcompat.R$styleable.DrawerArrowToggle; // static int[]
        v4 = androidx.appcompat.R$attr.drawerArrowStyle; // static int
        v5 = androidx.appcompat.R$style.Base_Widget_AppCompat_DrawerArrowToggle; // static int
        v6 = 0;
        // virtual: android.content.res.Resources$Theme.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.res.Resources$Theme.obtainStyledAttributes(v0, v6, v3, v4, v5);
        v0 = result;
        v3 = androidx.appcompat.R$styleable.DrawerArrowToggle_color; // static int
        // virtual: android.content.res.TypedArray.getColor -> int
        result = android.content.res.TypedArray.getColor(v0, v3, v1);
        v3 = result;
        androidx.appcompat.graphics.drawable.DrawerArrowDrawable.setColor(v7, v3);
        v3 = androidx.appcompat.R$styleable.DrawerArrowToggle_thickness; // static int
        v4 = 0;
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v3, v4);
        v3 = result;
        androidx.appcompat.graphics.drawable.DrawerArrowDrawable.setBarThickness(v7, v3);
        v3 = androidx.appcompat.R$styleable.DrawerArrowToggle_spinBars; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v0, v3, v2);
        v2 = result;
        androidx.appcompat.graphics.drawable.DrawerArrowDrawable.setSpinEnabled(v7, v2);
        v2 = androidx.appcompat.R$styleable.DrawerArrowToggle_gapBetweenBars; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v2, v4);
        v2 = result;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v2);
        v2 = result;
        v2 = (float) v2;
        androidx.appcompat.graphics.drawable.DrawerArrowDrawable.setGapSize(v7, v2);
        v2 = androidx.appcompat.R$styleable.DrawerArrowToggle_drawableSize; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v0, v2, v1);
        v1 = result;
        v7.mSize = v1; // int
        v1 = androidx.appcompat.R$styleable.DrawerArrowToggle_barLength; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v1, v4);
        v1 = result;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v1);
        v1 = result;
        v1 = (float) v1;
        v7.mBarLength = v1; // float
        v1 = androidx.appcompat.R$styleable.DrawerArrowToggle_arrowHeadLength; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v1, v4);
        v1 = result;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v1);
        v1 = result;
        v1 = (float) v1;
        v7.mArrowHeadLength = v1; // float
        v1 = androidx.appcompat.R$styleable.DrawerArrowToggle_arrowShaftLength; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v1, v4);
        v1 = result;
        v7.mArrowShaftLength = v1; // float
        android.content.res.TypedArray.recycle(v0);
        return;
    }

    private static float lerp(float p0, float p1, float p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = v2 - v1;
        v0 = v0 * v3;
        v0 += v1;
        return v0;
    }

    public android.app.Person toAndroidPerson() {
        v18 = this;
        v19 = v24;
        v0 = v18;
        v1 = v19;
        result = androidx.appcompat.graphics.drawable.DrawerArrowDrawable.getBounds(v18); // android.graphics.Rect
        v2 = result;
        v3 = v0.mDirection; // int
        v4 = 0;
        v5 = 1;
        switch (v3) { /* packed/sparse-switch */ }
        result = androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(v18); // int
        v3 = result;
        if (v3 != v5) goto L_0050;
        v4 = 1;
        goto L_0050;
        result = androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(v18); // int
        v3 = result;
        if (v3 != null) goto L_0044;
        v4 = 1;
        v3 = v4;
        goto L_0052;
        v3 = 1;
        goto L_0052;
        v3 = 0;
        goto L_0052;
        v3 = v4;
        v4 = v0.mArrowHeadLength; // float
        v4 = v4 * v4;
        v6 = 2.0f; // 0x40000000
        v4 = v4 * v6;
        v7 = (double) v4;
        // static: java.lang.Math.sqrt -> double
        result = java.lang.Math.sqrt(v7, v8);
        v7 = result;
        v4 = (float) v7;
        v7 = v0.mBarLength; // float
        v8 = v0.mProgress; // float
        // static: androidx.appcompat.graphics.drawable.DrawerArrowDrawable.lerp -> float
        result = androidx.appcompat.graphics.drawable.DrawerArrowDrawable.lerp(v7, v4, v8);
        v4 = result;
        v7 = v0.mBarLength; // float
        v8 = v0.mArrowShaftLength; // float
        v9 = v0.mProgress; // float
        // static: androidx.appcompat.graphics.drawable.DrawerArrowDrawable.lerp -> float
        result = androidx.appcompat.graphics.drawable.DrawerArrowDrawable.lerp(v7, v8, v9);
        v7 = result;
        v8 = v0.mMaxCutForBarSize; // float
        v9 = v0.mProgress; // float
        v10 = 0;
        // static: androidx.appcompat.graphics.drawable.DrawerArrowDrawable.lerp -> float
        result = androidx.appcompat.graphics.drawable.DrawerArrowDrawable.lerp(v10, v8, v9);
        v8 = result;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v8);
        v8 = result;
        v8 = (float) v8;
        v9 = androidx.appcompat.graphics.drawable.DrawerArrowDrawable.ARROW_HEAD_ANGLE; // static float
        v11 = v0.mProgress; // float
        // static: androidx.appcompat.graphics.drawable.DrawerArrowDrawable.lerp -> float
        result = androidx.appcompat.graphics.drawable.DrawerArrowDrawable.lerp(v10, v9, v11);
        v9 = result;
        if (v3 == null) goto L_00c6;
        v11 = 0;
        goto L_00ca;
        v11 = -180.0f; // 0xc3340000
        if (v3 == null) goto L_00d4;
        v13 = 180.0f; // 0x43340000
        goto L_00d6;
        v13 = 0;
        v14 = v0.mProgress; // float
        // static: androidx.appcompat.graphics.drawable.DrawerArrowDrawable.lerp -> float
        result = androidx.appcompat.graphics.drawable.DrawerArrowDrawable.lerp(v11, v13, v14);
        v11 = result;
        v13 = (double) v4;
        v16 = v11;
        v10 = (double) v9;
        // static: java.lang.Math.cos -> double
        result = java.lang.Math.cos(v10, v11);
        v10 = result;
        v13 = v13 * v10;
        // static: java.lang.Math.round -> long
        result = java.lang.Math.round(v13, v14);
        v10 = result;
        v10 = (float) v10;
        v13 = (double) v4;
        v5 = (double) v9;
        // static: java.lang.Math.sin -> double
        result = java.lang.Math.sin(v5, v6);
        v5 = result;
        v13 = v13 * v5;
        // static: java.lang.Math.round -> long
        result = java.lang.Math.round(v13, v14);
        v5 = result;
        v5 = (float) v5;
        v6 = v0.mPath; // android.graphics.Path
        android.graphics.Path.rewind(v6);
        v6 = v0.mBarGap; // float
        v13 = v0.mPaint; // android.graphics.Paint
        // virtual: android.graphics.Paint.getStrokeWidth -> float
        result = android.graphics.Paint.getStrokeWidth(v13);
        v13 = result;
        v6 += v13;
        v13 = v0.mMaxCutForBarSize; // float
        v13 = -v13;
        v14 = v0.mProgress; // float
        // static: androidx.appcompat.graphics.drawable.DrawerArrowDrawable.lerp -> float
        result = androidx.appcompat.graphics.drawable.DrawerArrowDrawable.lerp(v6, v13, v14);
        v6 = result;
        v13 = -v7;
        v14 = 2.0f; // 0x40000000
        v13 /= v14;
        v11 = v0.mPath; // android.graphics.Path
        v15 = v13 + v8;
        v12 = 0;
        android.graphics.Path.moveTo(v11, v15, v12);
        v11 = v0.mPath; // android.graphics.Path
        v15 = v8 * v14;
        v14 = v7 - v15;
        android.graphics.Path.rLineTo(v11, v14, v12);
        v11 = v0.mPath; // android.graphics.Path
        android.graphics.Path.moveTo(v11, v13, v6);
        v11 = v0.mPath; // android.graphics.Path
        android.graphics.Path.rLineTo(v11, v10, v5);
        v11 = v0.mPath; // android.graphics.Path
        v12 = -v6;
        android.graphics.Path.moveTo(v11, v13, v12);
        v11 = v0.mPath; // android.graphics.Path
        v12 = -v5;
        android.graphics.Path.rLineTo(v11, v10, v12);
        v11 = v0.mPath; // android.graphics.Path
        android.graphics.Path.close(v11);
        result = android.graphics.Canvas.save(v19); // int
        v11 = v0.mPaint; // android.graphics.Paint
        // virtual: android.graphics.Paint.getStrokeWidth -> float
        result = android.graphics.Paint.getStrokeWidth(v11);
        v11 = result;
        // virtual: android.graphics.Rect.height -> int
        result = android.graphics.Rect.height(v2);
        v12 = result;
        v12 = (float) v12;
        v14 = 3.0f; // 0x40400000
        v14 = v14 * v11;
        v12 -= v14;
        v14 = v0.mBarGap; // float
        v15 = 2.0f; // 0x40000000
        v15 = v15 * v14;
        v12 -= v15;
        v12 = (int) v12;
        v15 = v12 / 4;
        v15 = v15 * 2;
        v15 = (float) v15;
        v17 = 1.5f; // 0x3fc00000
        v17 = v17 * v11;
        v17 = v17 + v14;
        v15 = v15 + v17;
        // virtual: android.graphics.Rect.centerX -> int
        result = android.graphics.Rect.centerX(v2);
        v14 = result;
        v14 = (float) v14;
        android.graphics.Canvas.translate(v1, v14, v15);
        v14 = v0.mSpin; // boolean
        if (v14 == null) goto L_022e;
        v14 = v0.mVerticalMirror; // boolean
        v14 ^= v3;
        if (v14 == null) goto L_021e;
        v14 = -1;
        goto L_0220;
        v14 = 1;
        v14 = (float) v14;
        v14 = v14 * v16;
        android.graphics.Canvas.rotate(v1, v14);
        goto L_023c;
        if (v3 == null) goto L_023c;
        v14 = 180.0f; // 0x43340000
        android.graphics.Canvas.rotate(v1, v14);
        v14 = v0.mPath; // android.graphics.Path
        v17 = v2;
        v2 = v0.mPaint; // android.graphics.Paint
        android.graphics.Canvas.drawPath(v1, v14, v2);
        android.graphics.Canvas.restore(v19);
        return;
        v0 = v0;
        v0 = 0L;
        v0 = 196608;
        v0 = result;
    }

    public androidx.core.app.Person$Builder toBuilder() {
        v1 = this;
        v0 = v1.mArrowHeadLength; // float
        return v0;
    }

    public android.os.Bundle toBundle() {
        v1 = this;
        v0 = v1.mArrowShaftLength; // float
        return v0;
    }

    public void DrawerArrowDrawable(java.lang.String p0) {
        v1 = this;
        v0 = v1.mBarLength; // float
        return v0;
    }

    public androidx.core.app.RemoteInput$Builder addExtras(android.os.Bundle p0) {
        v1 = this;
        v0 = v1.mPaint; // android.graphics.Paint
        // virtual: android.graphics.Paint.getStrokeWidth -> float
        result = android.graphics.Paint.getStrokeWidth(v0);
        v0 = result;
        return v0;
    }

    public android.os.Bundle getExtras() {
        v1 = this;
        v0 = v1.mPaint; // android.graphics.Paint
        // virtual: android.graphics.Paint.getColor -> int
        result = android.graphics.Paint.getColor(v0);
        v0 = result;
        return v0;
    }

    public androidx.core.app.RemoteInput$Builder setAllowDataType(java.lang.String p0, boolean p1) {
        v1 = this;
        v0 = v1.mDirection; // int
        return v0;
    }

    public androidx.core.app.RemoteInput$Builder setAllowFreeFormInput(boolean p0) {
        v1 = this;
        v0 = v1.mBarGap; // float
        return v0;
    }

    public androidx.core.app.RemoteInput$Builder setChoices(java.lang.CharSequence[] p0) {
        v1 = this;
        v0 = v1.mSize; // int
        return v0;
    }

    public androidx.core.app.RemoteInput$Builder setLabel(java.lang.CharSequence p0) {
        v1 = this;
        v0 = v1.mSize; // int
        return v0;
    }

    static {
        v1 = v5;
        v0 = -3;
        return v0;
    }

    public final void DrawerArrowDrawable(java.lang.String p0, java.lang.CharSequence p1, java.lang.CharSequence[] p2, boolean p3, android.os.Bundle p4, java.util.Set p5) {
        v1 = this;
        v0 = v1.mPaint; // android.graphics.Paint
        return v0;
    }

    public void addDataResultToIntent(androidx.core.app.RemoteInput p0, android.content.Intent p1, java.util.Map p2) {
        v1 = this;
        v0 = v1.mProgress; // float
        return v0;
    }

    public android.app.RemoteInput fromCompat(androidx.core.app.RemoteInput p0) {
        v1 = this;
        v0 = v1.mSpin; // boolean
        return v0;
    }

    public boolean getAllowFreeFormInput() {
        v1 = this;
        v2 = v7;
        v0 = v1.mPaint; // android.graphics.Paint
        // virtual: android.graphics.Paint.getAlpha -> int
        result = android.graphics.Paint.getAlpha(v0);
        v0 = result;
        if (v2 == v0) goto L_0028;
        v0 = v1.mPaint; // android.graphics.Paint
        android.graphics.Paint.setAlpha(v0, v2);
        androidx.appcompat.graphics.drawable.DrawerArrowDrawable.invalidateSelf(v1);
        return;
    }

    public java.util.Set getAllowedDataTypes() {
        v1 = this;
        v2 = v7;
        v0 = v1.mArrowHeadLength; // float
        v0 = cmpl-float(v0, v2);
        if (v0 == null) goto L_001e;
        v1.mArrowHeadLength = v2; // float
        androidx.appcompat.graphics.drawable.DrawerArrowDrawable.invalidateSelf(v1);
        return;
    }

    public java.lang.CharSequence[] getChoices() {
        v1 = this;
        v2 = v7;
        v0 = v1.mArrowShaftLength; // float
        v0 = cmpl-float(v0, v2);
        if (v0 == null) goto L_001e;
        v1.mArrowShaftLength = v2; // float
        androidx.appcompat.graphics.drawable.DrawerArrowDrawable.invalidateSelf(v1);
        return;
    }

    public android.content.Intent getClipDataIntentFromIntent(android.content.Intent p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mBarLength; // float
        v0 = cmpl-float(v0, v2);
        if (v0 == null) goto L_001e;
        v1.mBarLength = v2; // float
        androidx.appcompat.graphics.drawable.DrawerArrowDrawable.invalidateSelf(v1);
        return;
    }

    public java.util.Map getDataResultsFromIntent(android.content.Intent p0, java.lang.String p1) {
        v4 = this;
        v5 = p0;
        v0 = v4.mPaint; // android.graphics.Paint
        // virtual: android.graphics.Paint.getStrokeWidth -> float
        result = android.graphics.Paint.getStrokeWidth(v0);
        v0 = result;
        v0 = cmpl-float(v0, v5);
        if (v0 == null) goto L_004e;
        v0 = v4.mPaint; // android.graphics.Paint
        android.graphics.Paint.setStrokeWidth(v0, v5);
        v0 = 2.0f; // 0x40000000
        v0 = v5 / v0;
        v0 = (double) v0;
        v2 = androidx.appcompat.graphics.drawable.DrawerArrowDrawable.ARROW_HEAD_ANGLE; // static float
        v2 = (double) v2;
        // static: java.lang.Math.cos -> double
        result = java.lang.Math.cos(v2, v3);
        v2 = result;
        v0 = v0 * v2;
        v0 = (float) v0;
        v4.mMaxCutForBarSize = v0; // float
        androidx.appcompat.graphics.drawable.DrawerArrowDrawable.invalidateSelf(v4);
        return;
    }

    public java.lang.String getExtraResultsKeyForData(java.lang.String p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mPaint; // android.graphics.Paint
        // virtual: android.graphics.Paint.getColor -> int
        result = android.graphics.Paint.getColor(v0);
        v0 = result;
        if (v2 == v0) goto L_0028;
        v0 = v1.mPaint; // android.graphics.Paint
        android.graphics.Paint.setColor(v0, v2);
        androidx.appcompat.graphics.drawable.DrawerArrowDrawable.invalidateSelf(v1);
        return;
    }

    public android.os.Bundle getExtras() {
        v1 = this;
        v2 = v7;
        v0 = v1.mPaint; // android.graphics.Paint
        // virtual: android.graphics.Paint.setColorFilter -> android.graphics.ColorFilter
        result = android.graphics.Paint.setColorFilter(v0, v2);
        androidx.appcompat.graphics.drawable.DrawerArrowDrawable.invalidateSelf(v1);
        return;
    }

    public java.lang.CharSequence getLabel() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDirection; // int
        if (v2 == v0) goto L_001a;
        v1.mDirection = v2; // int
        androidx.appcompat.graphics.drawable.DrawerArrowDrawable.invalidateSelf(v1);
        return;
    }

    public java.lang.String getResultKey() {
        v1 = this;
        v2 = v7;
        v0 = v1.mBarGap; // float
        v0 = cmpl-float(v2, v0);
        if (v0 == null) goto L_001e;
        v1.mBarGap = v2; // float
        androidx.appcompat.graphics.drawable.DrawerArrowDrawable.invalidateSelf(v1);
        return;
    }

    public android.os.Bundle getResultsFromIntent(android.content.Intent p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mProgress; // float
        v0 = cmpl-float(v0, v2);
        if (v0 == null) goto L_001e;
        v1.mProgress = v2; // float
        androidx.appcompat.graphics.drawable.DrawerArrowDrawable.invalidateSelf(v1);
        return;
    }

    public boolean isDataOnly() {
        v1 = this;
        v2 = v7;
        v0 = v1.mSpin; // boolean
        if (v0 == v2) goto L_001a;
        v1.mSpin = v2; // boolean
        androidx.appcompat.graphics.drawable.DrawerArrowDrawable.invalidateSelf(v1);
        return;
    }

    public void DrawerArrowDrawable() {
        v1 = this;
        v2 = v7;
        v0 = v1.mVerticalMirror; // boolean
        if (v0 == v2) goto L_001a;
        v1.mVerticalMirror = v2; // boolean
        androidx.appcompat.graphics.drawable.DrawerArrowDrawable.invalidateSelf(v1);
        return;
    }

}
