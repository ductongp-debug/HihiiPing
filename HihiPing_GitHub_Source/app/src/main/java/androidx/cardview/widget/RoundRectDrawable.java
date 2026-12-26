package androidx.cardview.widget;

// Decompiled from: Landroidx/cardview/widget/RoundRectDrawable;
 class RoundRectDrawable extends android.graphics.drawable.Drawable {


    // --- Instance Fields ---
    private android.content.res.ColorStateList mBackground;
    private final android.graphics.RectF mBoundsF;
    private final android.graphics.Rect mBoundsI;
    private boolean mInsetForPadding;
    private boolean mInsetForRadius;
    private float mPadding;
    private final android.graphics.Paint mPaint;
    private float mRadius;
    private android.content.res.ColorStateList mTint;
    private android.graphics.PorterDuffColorFilter mTintFilter;
    private android.graphics.PorterDuff$Mode mTintMode;

     void RoundRectDrawable(android.content.res.ColorStateList p0, float p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v2 = /* new android.graphics.drawable.Drawable(); */ android.graphics.drawable.Drawable.<init>(v2);
        v0 = 0;
        v2.mInsetForPadding = v0; // boolean
        v0 = 1;
        v2.mInsetForRadius = v0; // boolean
        v0 = android.graphics.PorterDuff$Mode.SRC_IN; // static android.graphics.PorterDuff$Mode
        v2.mTintMode = v0; // android.graphics.PorterDuff$Mode
        v2.mRadius = v4; // float
        v0 = new android.graphics.Paint();
        v1 = 5;
        v0 = /* new android.graphics.Paint(v1); */ android.graphics.Paint.<init>(v0, v1);
        v2.mPaint = v0; // android.graphics.Paint
        androidx.cardview.widget.RoundRectDrawable.setBackground(v2, v3);
        v0 = new android.graphics.RectF();
        v0 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v0);
        v2.mBoundsF = v0; // android.graphics.RectF
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v2.mBoundsI = v0; // android.graphics.Rect
        return;
    }

    private android.graphics.PorterDuffColorFilter createTintFilter(android.content.res.ColorStateList p0, android.graphics.PorterDuff$Mode p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        if (v3 == null) goto L_0034;
        if (v4 != null) goto L_0016;
        goto L_0034;
        // virtual: androidx.cardview.widget.RoundRectDrawable.getState -> int[]
        result = androidx.cardview.widget.RoundRectDrawable.getState(v2);
        v0 = result;
        v1 = 0;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v3, v0, v1);
        v0 = result;
        v1 = new android.graphics.PorterDuffColorFilter();
        v1 = /* new android.graphics.PorterDuffColorFilter(v0, v4); */ android.graphics.PorterDuffColorFilter.<init>(v1, v0, v4);
        return v1;
        v0 = 0;
        return v0;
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
        // virtual: androidx.cardview.widget.RoundRectDrawable.getState -> int[]
        result = androidx.cardview.widget.RoundRectDrawable.getState(v4);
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

    private void updateBounds(android.graphics.Rect p0) {
        v6 = this;
        v7 = p0;
        if (v7 != null) goto L_0014;
        // virtual: androidx.cardview.widget.RoundRectDrawable.getBounds -> android.graphics.Rect
        result = androidx.cardview.widget.RoundRectDrawable.getBounds(v6);
        v7 = result;
        v0 = v6.mBoundsF; // android.graphics.RectF
        v1 = v7.left; // int
        v1 = (float) v1;
        v2 = v7.top; // int
        v2 = (float) v2;
        v3 = v7.right; // int
        v3 = (float) v3;
        v4 = v7.bottom; // int
        v4 = (float) v4;
        android.graphics.RectF.set(v0, v1, v2, v3, v4);
        v0 = v6.mBoundsI; // android.graphics.Rect
        android.graphics.Rect.set(v0, v7);
        v0 = v6.mInsetForPadding; // boolean
        if (v0 == null) goto L_00a0;
        v0 = v6.mPadding; // float
        v1 = v6.mRadius; // float
        v2 = v6.mInsetForRadius; // boolean
        // static: androidx.cardview.widget.RoundRectDrawableWithShadow.calculateVerticalPadding -> float
        result = androidx.cardview.widget.RoundRectDrawableWithShadow.calculateVerticalPadding(v0, v1, v2);
        v0 = result;
        v1 = v6.mPadding; // float
        v2 = v6.mRadius; // float
        v3 = v6.mInsetForRadius; // boolean
        // static: androidx.cardview.widget.RoundRectDrawableWithShadow.calculateHorizontalPadding -> float
        result = androidx.cardview.widget.RoundRectDrawableWithShadow.calculateHorizontalPadding(v1, v2, v3);
        v1 = result;
        v2 = v6.mBoundsI; // android.graphics.Rect
        v3 = (double) v1;
        // static: java.lang.Math.ceil -> double
        result = java.lang.Math.ceil(v3, v4);
        v3 = result;
        v3 = (int) v3;
        v4 = (double) v0;
        // static: java.lang.Math.ceil -> double
        result = java.lang.Math.ceil(v4, v5);
        v4 = result;
        v4 = (int) v4;
        android.graphics.Rect.inset(v2, v3, v4);
        v2 = v6.mBoundsF; // android.graphics.RectF
        v3 = v6.mBoundsI; // android.graphics.Rect
        android.graphics.RectF.set(v2, v3);
        return;
    }

    public boolean postSkew(float p0, float p1, float p2, float p3) {
        v4 = this;
        v5 = p0;
        v0 = v4.mPaint; // android.graphics.Paint
        v1 = v4.mTintFilter; // android.graphics.PorterDuffColorFilter
        if (v1 == null) goto L_002e;
        // virtual: android.graphics.Paint.getColorFilter -> android.graphics.ColorFilter
        result = android.graphics.Paint.getColorFilter(v0);
        v1 = result;
        if (v1 != null) goto L_002e;
        v1 = v4.mTintFilter; // android.graphics.PorterDuffColorFilter
        // virtual: android.graphics.Paint.setColorFilter -> android.graphics.ColorFilter
        result = android.graphics.Paint.setColorFilter(v0, v1);
        v1 = 1;
        goto L_0030;
        v1 = 0;
        v2 = v4.mBoundsF; // android.graphics.RectF
        v3 = v4.mRadius; // float
        android.graphics.Canvas.drawRoundRect(v5, v2, v3, v3, v0);
        if (v1 == null) goto L_004a;
        v2 = 0;
        // virtual: android.graphics.Paint.setColorFilter -> android.graphics.ColorFilter
        result = android.graphics.Paint.setColorFilter(v0, v2);
        return;
    }

    public boolean preConcat(android.graphics.Matrix p0) {
        v1 = this;
        v0 = v1.mBackground; // android.content.res.ColorStateList
        return v0;
    }

    public boolean preRotate(float p0) {
        v1 = this;
        v0 = -3;
        return v0;
    }

    public boolean preRotate(float p0, float p1, float p2) {
        v2 = this;
        v3 = p0;
        v0 = v2.mBoundsI; // android.graphics.Rect
        v1 = v2.mRadius; // float
        android.graphics.Outline.setRoundRect(v3, v0, v1);
        return;
    }

     boolean preScale(float p0, float p1) {
        v1 = this;
        v0 = v1.mPadding; // float
        return v0;
    }

    public boolean preScale(float p0, float p1, float p2, float p3) {
        v1 = this;
        v0 = v1.mRadius; // float
        return v0;
    }

    public boolean preTranslate(float p0, float p1) {
        v1 = this;
        v0 = v1.mTint; // android.content.res.ColorStateList
        if (v0 == null) goto L_0018;
        // virtual: android.content.res.ColorStateList.isStateful -> boolean
        result = android.content.res.ColorStateList.isStateful(v0);
        v0 = result;
        if (v0 != null) goto L_0038;
        v0 = v1.mBackground; // android.content.res.ColorStateList
        if (v0 == null) goto L_002c;
        // virtual: android.content.res.ColorStateList.isStateful -> boolean
        result = android.content.res.ColorStateList.isStateful(v0);
        v0 = result;
        if (v0 != null) goto L_0038;
        // super: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v1);
        v0 = result;
        if (v0 == null) goto L_003c;
        v0 = 1;
        goto L_003e;
        v0 = 0;
        return v0;
    }

    protected void reset() {
        v0 = this;
        v1 = v6;
        android.graphics.drawable.Drawable.onBoundsChange(v0, v1);
        androidx.cardview.widget.RoundRectDrawable.updateBounds(v0, v1);
        return;
    }

    protected void set(android.graphics.Matrix p0) {
        v5 = this;
        v6 = p0;
        v0 = v5.mBackground; // android.content.res.ColorStateList
        // virtual: android.content.res.ColorStateList.getDefaultColor -> int
        result = android.content.res.ColorStateList.getDefaultColor(v0);
        v1 = result;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v0, v6, v1);
        v0 = result;
        v1 = v5.mPaint; // android.graphics.Paint
        // virtual: android.graphics.Paint.getColor -> int
        result = android.graphics.Paint.getColor(v1);
        v1 = result;
        v2 = 1;
        if (v0 == v1) goto L_0032;
        v1 = 1;
        goto L_0034;
        v1 = 0;
        if (v1 == null) goto L_0042;
        v3 = v5.mPaint; // android.graphics.Paint
        android.graphics.Paint.setColor(v3, v0);
        v3 = v5.mTint; // android.content.res.ColorStateList
        if (v3 == null) goto L_0060;
        v4 = v5.mTintMode; // android.graphics.PorterDuff$Mode
        if (v4 == null) goto L_0060;
        // direct: androidx.cardview.widget.RoundRectDrawable.createTintFilter -> android.graphics.PorterDuffColorFilter
        result = androidx.cardview.widget.RoundRectDrawable.createTintFilter(v5, v3, v4);
        v3 = result;
        v5.mTintFilter = v3; // android.graphics.PorterDuffColorFilter
        return v2;
        return v1;
    }

    public boolean setConcat(android.graphics.Matrix p0, android.graphics.Matrix p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mPaint; // android.graphics.Paint
        android.graphics.Paint.setAlpha(v0, v2);
        return;
    }

    public boolean setRectToRect(android.graphics.RectF p0, android.graphics.RectF p1, android.graphics.Matrix$ScaleToFit p2) {
        v0 = this;
        v1 = p0;
        androidx.cardview.widget.RoundRectDrawable.setBackground(v0, v1);
        androidx.cardview.widget.RoundRectDrawable.invalidateSelf(v0);
        return;
    }

    public void setRotate(float p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mPaint; // android.graphics.Paint
        // virtual: android.graphics.Paint.setColorFilter -> android.graphics.ColorFilter
        result = android.graphics.Paint.setColorFilter(v0, v2);
        return;
    }

     void setRotate(float p0, float p1, float p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = v1.mPadding; // float
        v0 = cmpl-float(v2, v0);
        if (v0 != null) goto L_002e;
        v0 = v1.mInsetForPadding; // boolean
        if (v0 != v3) goto L_002e;
        v0 = v1.mInsetForRadius; // boolean
        if (v0 != v4) goto L_002e;
        return;
        v1.mPadding = v2; // float
        v1.mInsetForPadding = v3; // boolean
        v1.mInsetForRadius = v4; // boolean
        v0 = 0;
        androidx.cardview.widget.RoundRectDrawable.updateBounds(v1, v0);
        androidx.cardview.widget.RoundRectDrawable.invalidateSelf(v1);
        return;
    }

     void setScale(float p0, float p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mRadius; // float
        v0 = cmpl-float(v2, v0);
        if (v0 != null) goto L_0016;
        return;
        v1.mRadius = v2; // float
        v0 = 0;
        androidx.cardview.widget.RoundRectDrawable.updateBounds(v1, v0);
        androidx.cardview.widget.RoundRectDrawable.invalidateSelf(v1);
        return;
    }

    public void setScale(float p0, float p1, float p2, float p3) {
        v1 = this;
        v2 = p0;
        v1.mTint = v2; // android.content.res.ColorStateList
        v0 = v1.mTintMode; // android.graphics.PorterDuff$Mode
        // direct: androidx.cardview.widget.RoundRectDrawable.createTintFilter -> android.graphics.PorterDuffColorFilter
        result = androidx.cardview.widget.RoundRectDrawable.createTintFilter(v1, v2, v0);
        v0 = result;
        v1.mTintFilter = v0; // android.graphics.PorterDuffColorFilter
        androidx.cardview.widget.RoundRectDrawable.invalidateSelf(v1);
        return;
    }

    public void setSinCos(float p0, float p1) {
        v1 = this;
        v2 = p0;
        v1.mTintMode = v2; // android.graphics.PorterDuff$Mode
        v0 = v1.mTint; // android.content.res.ColorStateList
        // direct: androidx.cardview.widget.RoundRectDrawable.createTintFilter -> android.graphics.PorterDuffColorFilter
        result = androidx.cardview.widget.RoundRectDrawable.createTintFilter(v1, v0, v2);
        v0 = result;
        v1.mTintFilter = v0; // android.graphics.PorterDuffColorFilter
        androidx.cardview.widget.RoundRectDrawable.invalidateSelf(v1);
        return;
    }

}
