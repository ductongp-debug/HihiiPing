package androidx.core.graphics.drawable;

// Decompiled from: Landroidx/core/graphics/drawable/RoundedBitmapDrawable;
public abstract class RoundedBitmapDrawable extends android.graphics.drawable.Drawable {

    // --- Static Fields ---
    private static final int DEFAULT_PAINT_FLAGS;

    // --- Instance Fields ---
    private boolean mApplyGravity;
    final android.graphics.Bitmap mBitmap;
    private int mBitmapHeight;
    private final android.graphics.BitmapShader mBitmapShader;
    private int mBitmapWidth;
    private float mCornerRadius;
    final android.graphics.Rect mDstRect;
    private final android.graphics.RectF mDstRectF;
    private int mGravity;
    private boolean mIsCircular;
    private final android.graphics.Paint mPaint;
    private final android.graphics.Matrix mShaderMatrix;
    private int mTargetDensity;

     void RoundedBitmapDrawable(android.content.res.Resources p0, android.graphics.Bitmap p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v3 = /* new android.graphics.drawable.Drawable(); */ android.graphics.drawable.Drawable.<init>(v3);
        v0 = 160;
        v3.mTargetDensity = v0; // int
        v0 = 119;
        v3.mGravity = v0; // int
        v0 = new android.graphics.Paint();
        v1 = 3;
        v0 = /* new android.graphics.Paint(v1); */ android.graphics.Paint.<init>(v0, v1);
        v3.mPaint = v0; // android.graphics.Paint
        v0 = new android.graphics.Matrix();
        v0 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v0);
        v3.mShaderMatrix = v0; // android.graphics.Matrix
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v3.mDstRect = v0; // android.graphics.Rect
        v0 = new android.graphics.RectF();
        v0 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v0);
        v3.mDstRectF = v0; // android.graphics.RectF
        v0 = 1;
        v3.mApplyGravity = v0; // boolean
        if (v4 == null) goto L_0076;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v4);
        v0 = result;
        v0 = v0.densityDpi; // int
        v3.mTargetDensity = v0; // int
        v3.mBitmap = v5; // android.graphics.Bitmap
        if (v5 == null) goto L_009c;
        androidx.core.graphics.drawable.RoundedBitmapDrawable.computeBitmapSize(v3);
        v0 = new android.graphics.BitmapShader();
        v1 = android.graphics.Shader$TileMode.CLAMP; // static android.graphics.Shader$TileMode
        v2 = android.graphics.Shader$TileMode.CLAMP; // static android.graphics.Shader$TileMode
        v0 = /* new android.graphics.BitmapShader(v5, v1, v2); */ android.graphics.BitmapShader.<init>(v0, v5, v1, v2);
        v3.mBitmapShader = v0; // android.graphics.BitmapShader
        goto L_00ac;
        v0 = -1;
        v3.mBitmapHeight = v0; // int
        v3.mBitmapWidth = v0; // int
        v0 = 0;
        v3.mBitmapShader = v0; // android.graphics.BitmapShader
        return;
    }

    private void computeBitmapSize() {
        v2 = this;
        v0 = v2.mBitmap; // android.graphics.Bitmap
        v1 = v2.mTargetDensity; // int
        // virtual: android.graphics.Bitmap.getScaledWidth -> int
        result = android.graphics.Bitmap.getScaledWidth(v0, v1);
        v0 = result;
        v2.mBitmapWidth = v0; // int
        v0 = v2.mBitmap; // android.graphics.Bitmap
        v1 = v2.mTargetDensity; // int
        // virtual: android.graphics.Bitmap.getScaledHeight -> int
        result = android.graphics.Bitmap.getScaledHeight(v0, v1);
        v0 = result;
        v2.mBitmapHeight = v0; // int
        return;
    }

    private static boolean isGreaterThanZero(float p0) {
        v1 = p0;
        v0 = 1028443341;
        v0 = cmpl-float(v1, v0);
        if (v0 <= 0) goto L_0016;
        v0 = 1;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    private void updateCircularCornerRadius() {
        v2 = this;
        v0 = v2.mBitmapHeight; // int
        v1 = v2.mBitmapWidth; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v0, v1);
        v0 = result;
        v1 = v0 / 2;
        v1 = (float) v1;
        v2.mCornerRadius = v1; // float
        return;
    }

    public int getScrollY() {
        v4 = this;
        v5 = v10;
        v0 = v4.mBitmap; // android.graphics.Bitmap
        if (v0 != null) goto L_0012;
        return;
        androidx.core.graphics.drawable.RoundedBitmapDrawable.updateDstRect(v4);
        v1 = v4.mPaint; // android.graphics.Paint
        // virtual: android.graphics.Paint.getShader -> android.graphics.Shader
        result = android.graphics.Paint.getShader(v1);
        v1 = result;
        if (v1 != null) goto L_003a;
        v1 = 0;
        v2 = v4.mDstRect; // android.graphics.Rect
        v3 = v4.mPaint; // android.graphics.Paint
        android.graphics.Canvas.drawBitmap(v5, v0, v1, v2, v3);
        goto L_004c;
        v1 = v4.mDstRectF; // android.graphics.RectF
        v2 = v4.mCornerRadius; // float
        v3 = v4.mPaint; // android.graphics.Paint
        android.graphics.Canvas.drawRoundRect(v5, v1, v2, v2, v3);
        return;
    }

    public int getWidth() {
        v1 = this;
        v0 = v1.mPaint; // android.graphics.Paint
        // virtual: android.graphics.Paint.getAlpha -> int
        result = android.graphics.Paint.getAlpha(v0);
        v0 = result;
        return v0;
    }

    public final void onAttachedToWindow() {
        v1 = this;
        v0 = v1.mBitmap; // android.graphics.Bitmap
        return v0;
    }

    public void onInsetsChanged(androidx.core.view.WindowInsetsCompat p0) {
        v1 = this;
        v0 = v1.mPaint; // android.graphics.Paint
        // virtual: android.graphics.Paint.getColorFilter -> android.graphics.ColorFilter
        result = android.graphics.Paint.getColorFilter(v0);
        v0 = result;
        return v0;
    }

    public void onMeasure(int p0, int p1) {
        v1 = this;
        v0 = v1.mCornerRadius; // float
        return v0;
    }

    public void onRestoreInstanceState(android.os.Parcelable p0) {
        v1 = this;
        v0 = v1.mGravity; // int
        return v0;
    }

    public android.os.Parcelable onSaveInstanceState() {
        v1 = this;
        v0 = v1.mBitmapHeight; // int
        return v0;
    }

    public void setWillNotDraw(boolean p0) {
        v1 = this;
        v0 = v1.mBitmapWidth; // int
        return v0;
    }

    public void RoundedBitmapDrawable(com.google.android.material.internal.StateListAnimator p0) {
        v4 = this;
        v0 = v4.mGravity; // int
        v1 = -3;
        v2 = 119;
        if (v0 != v2) goto L_005e;
        v0 = v4.mIsCircular; // boolean
        if (v0 == null) goto L_001c;
        goto L_005e;
        v0 = v4.mBitmap; // android.graphics.Bitmap
        if (v0 == null) goto L_005a;
        // virtual: android.graphics.Bitmap.hasAlpha -> boolean
        result = android.graphics.Bitmap.hasAlpha(v0);
        v2 = result;
        if (v2 != null) goto L_005a;
        v2 = v4.mPaint; // android.graphics.Paint
        // virtual: android.graphics.Paint.getAlpha -> int
        result = android.graphics.Paint.getAlpha(v2);
        v2 = result;
        v3 = 255;
        if (v2 < v3) goto L_005a;
        v2 = v4.mCornerRadius; // float
        // static: androidx.core.graphics.drawable.RoundedBitmapDrawable.isGreaterThanZero -> boolean
        result = androidx.core.graphics.drawable.RoundedBitmapDrawable.isGreaterThanZero(v2);
        v2 = result;
        if (v2 == null) goto L_0056;
        goto L_005a;
        v1 = -1;
        goto L_005c;
        return v1;
        return v1;
    }

    public final void onAnimationEnd(android.animation.Animator p0) {
        v1 = this;
        v0 = v1.mPaint; // android.graphics.Paint
        return v0;
    }

     void RoundedBitmapDrawable(int[] p0, android.animation.ValueAnimator p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

    public void RoundedBitmapDrawable() {
        v1 = this;
        v0 = v1.mPaint; // android.graphics.Paint
        // virtual: android.graphics.Paint.isAntiAlias -> boolean
        result = android.graphics.Paint.isAntiAlias(v0);
        v0 = result;
        return v0;
    }

    public void addState(int[] p0, android.animation.ValueAnimator p1) {
        v1 = this;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

    public void jumpToCurrentState() {
        v1 = this;
        v0 = v1.mIsCircular; // boolean
        return v0;
    }

    protected void start(com.google.android.material.internal.StateListAnimator$Tuple p0) {
        v1 = this;
        v2 = p0;
        android.graphics.drawable.Drawable.onBoundsChange(v1, v2);
        v0 = v1.mIsCircular; // boolean
        if (v0 == null) goto L_001c;
        androidx.core.graphics.drawable.RoundedBitmapDrawable.updateCircularCornerRadius(v1);
        v0 = 1;
        v1.mApplyGravity = v0; // boolean
        return;
    }

    public void RoundedBitmapDrawable(com.google.android.material.internal.TextScale p0, android.widget.TextView p1) {
        v2 = this;
        v3 = p0;
        v0 = v2.mPaint; // android.graphics.Paint
        // virtual: android.graphics.Paint.getAlpha -> int
        result = android.graphics.Paint.getAlpha(v0);
        v0 = result;
        if (v3 == v0) goto L_0028;
        v1 = v2.mPaint; // android.graphics.Paint
        android.graphics.Paint.setAlpha(v1, v3);
        androidx.core.graphics.drawable.RoundedBitmapDrawable.invalidateSelf(v2);
        return;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mPaint; // android.graphics.Paint
        android.graphics.Paint.setAntiAlias(v0, v2);
        androidx.core.graphics.drawable.RoundedBitmapDrawable.invalidateSelf(v1);
        return;
    }

    static {
        v2 = v7;
        v3 = v8;
        v2.mIsCircular = v3; // boolean
        v0 = 1;
        v2.mApplyGravity = v0; // boolean
        if (v3 == null) goto L_0032;
        androidx.core.graphics.drawable.RoundedBitmapDrawable.updateCircularCornerRadius(v2);
        v0 = v2.mPaint; // android.graphics.Paint
        v1 = v2.mBitmapShader; // android.graphics.BitmapShader
        // virtual: android.graphics.Paint.setShader -> android.graphics.Shader
        result = android.graphics.Paint.setShader(v0, v1);
        androidx.core.graphics.drawable.RoundedBitmapDrawable.invalidateSelf(v2);
        goto L_003a;
        v0 = 0;
        androidx.core.graphics.drawable.RoundedBitmapDrawable.setCornerRadius(v2, v0);
        return;
    }

    public void RoundedBitmapDrawable() {
        v1 = this;
        v2 = v7;
        v0 = v1.mPaint; // android.graphics.Paint
        // virtual: android.graphics.Paint.setColorFilter -> android.graphics.ColorFilter
        result = android.graphics.Paint.setColorFilter(v0, v2);
        androidx.core.graphics.drawable.RoundedBitmapDrawable.invalidateSelf(v1);
        return;
    }

    public void captureEndValues(androidx.transition.TransitionValues p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mCornerRadius; // float
        v0 = cmpl-float(v0, v3);
        if (v0 != null) goto L_0016;
        return;
        v0 = 0;
        v2.mIsCircular = v0; // boolean
        // static: androidx.core.graphics.drawable.RoundedBitmapDrawable.isGreaterThanZero -> boolean
        result = androidx.core.graphics.drawable.RoundedBitmapDrawable.isGreaterThanZero(v3);
        v0 = result;
        if (v0 == null) goto L_0038;
        v0 = v2.mPaint; // android.graphics.Paint
        v1 = v2.mBitmapShader; // android.graphics.BitmapShader
        // virtual: android.graphics.Paint.setShader -> android.graphics.Shader
        result = android.graphics.Paint.setShader(v0, v1);
        goto L_0044;
        v0 = v2.mPaint; // android.graphics.Paint
        v1 = 0;
        // virtual: android.graphics.Paint.setShader -> android.graphics.Shader
        result = android.graphics.Paint.setShader(v0, v1);
        v2.mCornerRadius = v3; // float
        androidx.core.graphics.drawable.RoundedBitmapDrawable.invalidateSelf(v2);
        return;
    }

    public void captureStartValues(androidx.transition.TransitionValues p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mPaint; // android.graphics.Paint
        android.graphics.Paint.setDither(v0, v2);
        androidx.core.graphics.drawable.RoundedBitmapDrawable.invalidateSelf(v1);
        return;
    }

    public void captureValues(androidx.transition.TransitionValues p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mPaint; // android.graphics.Paint
        android.graphics.Paint.setFilterBitmap(v0, v2);
        androidx.core.graphics.drawable.RoundedBitmapDrawable.invalidateSelf(v1);
        return;
    }

    public android.animation.Animator createAnimator(android.view.ViewGroup p0, androidx.transition.TransitionValues p1, androidx.transition.TransitionValues p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mGravity; // int
        if (v0 == v2) goto L_0020;
        v1.mGravity = v2; // int
        v0 = 1;
        v1.mApplyGravity = v0; // boolean
        androidx.core.graphics.drawable.RoundedBitmapDrawable.invalidateSelf(v1);
        return;
    }

    static {
        v1 = v6;
        v2 = v7;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

    public void RoundedBitmapDrawable() {
        v1 = this;
        v2 = v7;
        v0 = v1.mTargetDensity; // int
        if (v0 == v2) goto L_0034;
        if (v2 != null) goto L_001a;
        v0 = 160;
        goto L_001c;
        v0 = v2;
        v1.mTargetDensity = v0; // int
        v0 = v1.mBitmap; // android.graphics.Bitmap
        if (v0 == null) goto L_002e;
        androidx.core.graphics.drawable.RoundedBitmapDrawable.computeBitmapSize(v1);
        androidx.core.graphics.drawable.RoundedBitmapDrawable.invalidateSelf(v1);
        return;
    }

    public void checkAppCompatTheme(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        // virtual: android.graphics.Canvas.getDensity -> int
        result = android.graphics.Canvas.getDensity(v2);
        v0 = result;
        androidx.core.graphics.drawable.RoundedBitmapDrawable.setTargetDensity(v1, v0);
        return;
    }

    public void checkCompatibleTheme(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3) {
        v1 = this;
        v2 = p0;
        v0 = v2.densityDpi; // int
        androidx.core.graphics.drawable.RoundedBitmapDrawable.setTargetDensity(v1, v0);
        return;
    }

     void checkTextAppearance(android.content.Context p0, android.util.AttributeSet p1, int[] p2, int p3, int p4, int[] p5) {
        v13 = this;
        v0 = v13.mApplyGravity; // boolean
        if (v0 == null) goto L_0162;
        v0 = v13.mIsCircular; // boolean
        v1 = 0;
        if (v0 == null) goto L_00b0;
        v0 = v13.mBitmapWidth; // int
        v2 = v13.mBitmapHeight; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v0, v2);
        v0 = result;
        v4 = v13.mGravity; // int
        // virtual: androidx.core.graphics.drawable.RoundedBitmapDrawable.getBounds -> android.graphics.Rect
        result = androidx.core.graphics.drawable.RoundedBitmapDrawable.getBounds(v13);
        v7 = result;
        v8 = v13.mDstRect; // android.graphics.Rect
        v3 = v13;
        v5 = v0;
        v6 = v0;
        androidx.core.graphics.drawable.RoundedBitmapDrawable.gravityCompatApply(v3, v4, v5, v6, v7, v8);
        v2 = v13.mDstRect; // android.graphics.Rect
        // virtual: android.graphics.Rect.width -> int
        result = android.graphics.Rect.width(v2);
        v2 = result;
        v3 = v13.mDstRect; // android.graphics.Rect
        // virtual: android.graphics.Rect.height -> int
        result = android.graphics.Rect.height(v3);
        v3 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v2, v3);
        v2 = result;
        v3 = v13.mDstRect; // android.graphics.Rect
        // virtual: android.graphics.Rect.width -> int
        result = android.graphics.Rect.width(v3);
        v3 = result;
        v3 -= v2;
        v3 = v3 / 2;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v3);
        v3 = result;
        v4 = v13.mDstRect; // android.graphics.Rect
        // virtual: android.graphics.Rect.height -> int
        result = android.graphics.Rect.height(v4);
        v4 = result;
        v4 -= v2;
        v4 = v4 / 2;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v4);
        v4 = result;
        v5 = v13.mDstRect; // android.graphics.Rect
        android.graphics.Rect.inset(v5, v3, v4);
        v5 = 0.5f; // 0x3f000000
        v6 = (float) v2;
        v6 = v6 * v5;
        v13.mCornerRadius = v6; // float
        goto L_00d0;
        v8 = v13.mGravity; // int
        v9 = v13.mBitmapWidth; // int
        v10 = v13.mBitmapHeight; // int
        // virtual: androidx.core.graphics.drawable.RoundedBitmapDrawable.getBounds -> android.graphics.Rect
        result = androidx.core.graphics.drawable.RoundedBitmapDrawable.getBounds(v13);
        v11 = result;
        v12 = v13.mDstRect; // android.graphics.Rect
        v7 = v13;
        androidx.core.graphics.drawable.RoundedBitmapDrawable.gravityCompatApply(v7, v8, v9, v10, v11, v12);
        v0 = v13.mDstRectF; // android.graphics.RectF
        v2 = v13.mDstRect; // android.graphics.Rect
        android.graphics.RectF.set(v0, v2);
        v0 = v13.mBitmapShader; // android.graphics.BitmapShader
        if (v0 == null) goto L_015e;
        v0 = v13.mShaderMatrix; // android.graphics.Matrix
        v2 = v13.mDstRectF; // android.graphics.RectF
        v2 = v2.left; // float
        v3 = v13.mDstRectF; // android.graphics.RectF
        v3 = v3.top; // float
        android.graphics.Matrix.setTranslate(v0, v2, v3);
        v0 = v13.mShaderMatrix; // android.graphics.Matrix
        v2 = v13.mDstRectF; // android.graphics.RectF
        // virtual: android.graphics.RectF.width -> float
        result = android.graphics.RectF.width(v2);
        v2 = result;
        v3 = v13.mBitmap; // android.graphics.Bitmap
        // virtual: android.graphics.Bitmap.getWidth -> int
        result = android.graphics.Bitmap.getWidth(v3);
        v3 = result;
        v3 = (float) v3;
        v2 /= v3;
        v3 = v13.mDstRectF; // android.graphics.RectF
        // virtual: android.graphics.RectF.height -> float
        result = android.graphics.RectF.height(v3);
        v3 = result;
        v4 = v13.mBitmap; // android.graphics.Bitmap
        // virtual: android.graphics.Bitmap.getHeight -> int
        result = android.graphics.Bitmap.getHeight(v4);
        v4 = result;
        v4 = (float) v4;
        v3 /= v4;
        // virtual: android.graphics.Matrix.preScale -> boolean
        result = android.graphics.Matrix.preScale(v0, v2, v3);
        v0 = v13.mBitmapShader; // android.graphics.BitmapShader
        v2 = v13.mShaderMatrix; // android.graphics.Matrix
        android.graphics.BitmapShader.setLocalMatrix(v0, v2);
        v0 = v13.mPaint; // android.graphics.Paint
        v2 = v13.mBitmapShader; // android.graphics.BitmapShader
        // virtual: android.graphics.Paint.setShader -> android.graphics.Shader
        result = android.graphics.Paint.setShader(v0, v2);
        v13.mApplyGravity = v1; // boolean
        return;
    }

}
