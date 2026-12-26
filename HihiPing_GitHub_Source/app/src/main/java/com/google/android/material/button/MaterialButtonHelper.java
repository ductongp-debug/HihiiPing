package com.google.android.material.button;

// Decompiled from: Lcom/google/android/material/button/MaterialButtonHelper;
 class MaterialButtonHelper {

    // --- Static Fields ---
    private static final float CORNER_RADIUS_ADJUSTMENT;
    private static final int DEFAULT_BACKGROUND_COLOR;
    private static final boolean IS_LOLLIPOP;

    // --- Instance Fields ---
    private android.graphics.drawable.GradientDrawable backgroundDrawableLollipop;
    private boolean backgroundOverwritten;
    private android.content.res.ColorStateList backgroundTint;
    private android.graphics.PorterDuff$Mode backgroundTintMode;
    private final android.graphics.Rect bounds;
    private final android.graphics.Paint buttonStrokePaint;
    private android.graphics.drawable.GradientDrawable colorableBackgroundDrawableCompat;
    private int cornerRadius;
    private int insetBottom;
    private int insetLeft;
    private int insetRight;
    private int insetTop;
    private android.graphics.drawable.GradientDrawable maskDrawableLollipop;
    private final com.google.android.material.button.MaterialButton materialButton;
    private final android.graphics.RectF rectF;
    private android.content.res.ColorStateList rippleColor;
    private android.graphics.drawable.GradientDrawable rippleDrawableCompat;
    private android.content.res.ColorStateList strokeColor;
    private android.graphics.drawable.GradientDrawable strokeDrawableLollipop;
    private int strokeWidth;
    private android.graphics.drawable.Drawable tintableBackgroundDrawableCompat;
    private android.graphics.drawable.Drawable tintableRippleDrawableCompat;

    static {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0012;
        v0 = 1;
        goto L_0014;
        v0 = 0;
        com.google.android.material.button.MaterialButtonHelper.IS_LOLLIPOP = v0; // static boolean
        return;
    }

    public void MaterialButtonHelper(com.google.android.material.button.MaterialButton p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = new android.graphics.Paint();
        v1 = 1;
        v0 = /* new android.graphics.Paint(v1); */ android.graphics.Paint.<init>(v0, v1);
        v2.buttonStrokePaint = v0; // android.graphics.Paint
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v2.bounds = v0; // android.graphics.Rect
        v0 = new android.graphics.RectF();
        v0 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v0);
        v2.rectF = v0; // android.graphics.RectF
        v0 = 0;
        v2.backgroundOverwritten = v0; // boolean
        v2.materialButton = v3; // com.google.android.material.button.MaterialButton
        return;
    }

    private android.graphics.drawable.Drawable createBackgroundCompat() {
        v4 = this;
        v0 = new android.graphics.drawable.GradientDrawable();
        v0 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v0);
        v4.colorableBackgroundDrawableCompat = v0; // android.graphics.drawable.GradientDrawable
        v1 = v4.cornerRadius; // int
        v1 = (float) v1;
        v2 = 925353388;
        v1 += v2;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v0, v1);
        v0 = v4.colorableBackgroundDrawableCompat; // android.graphics.drawable.GradientDrawable
        v1 = -1;
        android.graphics.drawable.GradientDrawable.setColor(v0, v1);
        v0 = v4.colorableBackgroundDrawableCompat; // android.graphics.drawable.GradientDrawable
        // static: androidx.core.graphics.drawable.DrawableCompat.wrap -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.DrawableCompat.wrap(v0);
        v0 = result;
        v4.tintableBackgroundDrawableCompat = v0; // android.graphics.drawable.Drawable
        v3 = v4.backgroundTint; // android.content.res.ColorStateList
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v3);
        v0 = v4.backgroundTintMode; // android.graphics.PorterDuff$Mode
        if (v0 == null) goto L_005e;
        v3 = v4.tintableBackgroundDrawableCompat; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(v3, v0);
        v0 = new android.graphics.drawable.GradientDrawable();
        v0 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v0);
        v4.rippleDrawableCompat = v0; // android.graphics.drawable.GradientDrawable
        v3 = v4.cornerRadius; // int
        v3 = (float) v3;
        v3 += v2;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v0, v3);
        v0 = v4.rippleDrawableCompat; // android.graphics.drawable.GradientDrawable
        android.graphics.drawable.GradientDrawable.setColor(v0, v1);
        v0 = v4.rippleDrawableCompat; // android.graphics.drawable.GradientDrawable
        // static: androidx.core.graphics.drawable.DrawableCompat.wrap -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.DrawableCompat.wrap(v0);
        v0 = result;
        v4.tintableRippleDrawableCompat = v0; // android.graphics.drawable.Drawable
        v1 = v4.rippleColor; // android.content.res.ColorStateList
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v1);
        v0 = new android.graphics.drawable.LayerDrawable();
        v1 = 2;
        v1 = new android.graphics.drawable.Drawable[v1];
        v2 = 0;
        v3 = v4.tintableBackgroundDrawableCompat; // android.graphics.drawable.Drawable
        v0[v1] = v3;
        v2 = 1;
        v3 = v4.tintableRippleDrawableCompat; // android.graphics.drawable.Drawable
        v0[v1] = v3;
        v0 = /* new android.graphics.drawable.LayerDrawable(v1); */ android.graphics.drawable.LayerDrawable.<init>(v0, v1);
        // direct: com.google.android.material.button.MaterialButtonHelper.wrapDrawableWithInset -> android.graphics.drawable.InsetDrawable
        result = com.google.android.material.button.MaterialButtonHelper.wrapDrawableWithInset(v4, v0);
        v0 = result;
        return v0;
    }

    private android.graphics.drawable.Drawable createBackgroundLollipop() {
        v6 = this;
        v0 = new android.graphics.drawable.GradientDrawable();
        v0 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v0);
        v6.backgroundDrawableLollipop = v0; // android.graphics.drawable.GradientDrawable
        v1 = v6.cornerRadius; // int
        v1 = (float) v1;
        v2 = 925353388;
        v1 += v2;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v0, v1);
        v0 = v6.backgroundDrawableLollipop; // android.graphics.drawable.GradientDrawable
        v1 = -1;
        android.graphics.drawable.GradientDrawable.setColor(v0, v1);
        com.google.android.material.button.MaterialButtonHelper.updateTintAndTintModeLollipop(v6);
        v0 = new android.graphics.drawable.GradientDrawable();
        v0 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v0);
        v6.strokeDrawableLollipop = v0; // android.graphics.drawable.GradientDrawable
        v3 = v6.cornerRadius; // int
        v3 = (float) v3;
        v3 += v2;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v0, v3);
        v0 = v6.strokeDrawableLollipop; // android.graphics.drawable.GradientDrawable
        v3 = 0;
        android.graphics.drawable.GradientDrawable.setColor(v0, v3);
        v0 = v6.strokeDrawableLollipop; // android.graphics.drawable.GradientDrawable
        v4 = v6.strokeWidth; // int
        v5 = v6.strokeColor; // android.content.res.ColorStateList
        android.graphics.drawable.GradientDrawable.setStroke(v0, v4, v5);
        v0 = new android.graphics.drawable.LayerDrawable();
        v4 = 2;
        v4 = new android.graphics.drawable.Drawable[v4];
        v5 = v6.backgroundDrawableLollipop; // android.graphics.drawable.GradientDrawable
        v0[v4] = v5;
        v3 = v6.strokeDrawableLollipop; // android.graphics.drawable.GradientDrawable
        v5 = 1;
        v0[v4] = v3;
        v0 = /* new android.graphics.drawable.LayerDrawable(v4); */ android.graphics.drawable.LayerDrawable.<init>(v0, v4);
        // direct: com.google.android.material.button.MaterialButtonHelper.wrapDrawableWithInset -> android.graphics.drawable.InsetDrawable
        result = com.google.android.material.button.MaterialButtonHelper.wrapDrawableWithInset(v6, v0);
        v3 = result;
        v4 = new android.graphics.drawable.GradientDrawable();
        v4 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v4);
        v6.maskDrawableLollipop = v4; // android.graphics.drawable.GradientDrawable
        v5 = v6.cornerRadius; // int
        v5 = (float) v5;
        v5 += v2;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v4, v5);
        v2 = v6.maskDrawableLollipop; // android.graphics.drawable.GradientDrawable
        android.graphics.drawable.GradientDrawable.setColor(v2, v1);
        v1 = new com.google.android.material.button.MaterialButtonBackgroundDrawable();
        v2 = v6.rippleColor; // android.content.res.ColorStateList
        // static: com.google.android.material.ripple.RippleUtils.convertToRippleDrawableColor -> android.content.res.ColorStateList
        result = com.google.android.material.ripple.RippleUtils.convertToRippleDrawableColor(v2);
        v2 = result;
        v4 = v6.maskDrawableLollipop; // android.graphics.drawable.GradientDrawable
        v1 = /* new com.google.android.material.button.MaterialButtonBackgroundDrawable(v2, v3, v4); */ com.google.android.material.button.MaterialButtonBackgroundDrawable.<init>(v1, v2, v3, v4);
        return v1;
    }

    private android.graphics.drawable.GradientDrawable unwrapBackgroundDrawable() {
        v4 = this;
        v0 = com.google.android.material.button.MaterialButtonHelper.IS_LOLLIPOP; // static boolean
        if (v0 == null) goto L_0054;
        v0 = v4.materialButton; // com.google.android.material.button.MaterialButton
        // virtual: com.google.android.material.button.MaterialButton.getBackground -> android.graphics.drawable.Drawable
        result = com.google.android.material.button.MaterialButton.getBackground(v0);
        v0 = result;
        if (v0 == null) goto L_0054;
        v0 = v4.materialButton; // com.google.android.material.button.MaterialButton
        // virtual: com.google.android.material.button.MaterialButton.getBackground -> android.graphics.drawable.Drawable
        result = com.google.android.material.button.MaterialButton.getBackground(v0);
        v0 = result;
        v0 = (android.graphics.drawable.RippleDrawable) v0;
        v1 = 0;
        // virtual: android.graphics.drawable.RippleDrawable.getDrawable -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.RippleDrawable.getDrawable(v0, v1);
        v2 = result;
        v2 = (android.graphics.drawable.InsetDrawable) v0;
        // virtual: android.graphics.drawable.InsetDrawable.getDrawable -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.InsetDrawable.getDrawable(v2);
        v3 = result;
        v3 = (android.graphics.drawable.LayerDrawable) v0;
        // virtual: android.graphics.drawable.LayerDrawable.getDrawable -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.LayerDrawable.getDrawable(v3, v1);
        v1 = result;
        v1 = (android.graphics.drawable.GradientDrawable) v0;
        return v1;
        v0 = 0;
        return v0;
    }

    private android.graphics.drawable.GradientDrawable unwrapStrokeDrawable() {
        v4 = this;
        v0 = com.google.android.material.button.MaterialButtonHelper.IS_LOLLIPOP; // static boolean
        if (v0 == null) goto L_0056;
        v0 = v4.materialButton; // com.google.android.material.button.MaterialButton
        // virtual: com.google.android.material.button.MaterialButton.getBackground -> android.graphics.drawable.Drawable
        result = com.google.android.material.button.MaterialButton.getBackground(v0);
        v0 = result;
        if (v0 == null) goto L_0056;
        v0 = v4.materialButton; // com.google.android.material.button.MaterialButton
        // virtual: com.google.android.material.button.MaterialButton.getBackground -> android.graphics.drawable.Drawable
        result = com.google.android.material.button.MaterialButton.getBackground(v0);
        v0 = result;
        v0 = (android.graphics.drawable.RippleDrawable) v0;
        v1 = 0;
        // virtual: android.graphics.drawable.RippleDrawable.getDrawable -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.RippleDrawable.getDrawable(v0, v1);
        v1 = result;
        v1 = (android.graphics.drawable.InsetDrawable) v0;
        // virtual: android.graphics.drawable.InsetDrawable.getDrawable -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.InsetDrawable.getDrawable(v1);
        v2 = result;
        v2 = (android.graphics.drawable.LayerDrawable) v0;
        v3 = 1;
        // virtual: android.graphics.drawable.LayerDrawable.getDrawable -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.LayerDrawable.getDrawable(v2, v3);
        v3 = result;
        v3 = (android.graphics.drawable.GradientDrawable) v0;
        return v3;
        v0 = 0;
        return v0;
    }

    private void updateStroke() {
        v2 = this;
        v0 = com.google.android.material.button.MaterialButtonHelper.IS_LOLLIPOP; // static boolean
        if (v0 == null) goto L_002a;
        v1 = v2.strokeDrawableLollipop; // android.graphics.drawable.GradientDrawable
        if (v1 == null) goto L_002a;
        v0 = v2.materialButton; // com.google.android.material.button.MaterialButton
        // direct: com.google.android.material.button.MaterialButtonHelper.createBackgroundLollipop -> android.graphics.drawable.Drawable
        result = com.google.android.material.button.MaterialButtonHelper.createBackgroundLollipop(v2);
        v1 = result;
        com.google.android.material.button.MaterialButton.setInternalBackground(v0, v1);
        goto L_0038;
        if (v0 != null) goto L_0038;
        v0 = v2.materialButton; // com.google.android.material.button.MaterialButton
        com.google.android.material.button.MaterialButton.invalidate(v0);
        return;
    }

    private void updateTintAndTintModeLollipop() {
        v2 = this;
        v0 = v2.backgroundDrawableLollipop; // android.graphics.drawable.GradientDrawable
        if (v0 == null) goto L_0028;
        v1 = v2.backgroundTint; // android.content.res.ColorStateList
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v1);
        v0 = v2.backgroundTintMode; // android.graphics.PorterDuff$Mode
        if (v0 == null) goto L_0028;
        v1 = v2.backgroundDrawableLollipop; // android.graphics.drawable.GradientDrawable
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(v1, v0);
        return;
    }

    private android.graphics.drawable.InsetDrawable wrapDrawableWithInset(android.graphics.drawable.Drawable p0) {
        v7 = this;
        v8 = p0;
        v6 = new android.graphics.drawable.InsetDrawable();
        v2 = v7.insetLeft; // int
        v3 = v7.insetTop; // int
        v4 = v7.insetRight; // int
        v5 = v7.insetBottom; // int
        v0 = v6;
        v1 = v8;
        android.graphics.drawable.InsetDrawable.<init>(v0, v1, v2, v3, v4, v5);
        return v6;
    }

     void method_38758() {
        v7 = this;
        v8 = v13;
        if (v8 == null) goto L_00d6;
        v0 = v7.strokeColor; // android.content.res.ColorStateList
        if (v0 == null) goto L_00d6;
        v0 = v7.strokeWidth; // int
        if (v0 <= 0) goto L_00d6;
        v0 = v7.bounds; // android.graphics.Rect
        v1 = v7.materialButton; // com.google.android.material.button.MaterialButton
        // virtual: com.google.android.material.button.MaterialButton.getBackground -> android.graphics.drawable.Drawable
        result = com.google.android.material.button.MaterialButton.getBackground(v1);
        v1 = result;
        // virtual: android.graphics.drawable.Drawable.getBounds -> android.graphics.Rect
        result = android.graphics.drawable.Drawable.getBounds(v1);
        v1 = result;
        android.graphics.Rect.set(v0, v1);
        v0 = v7.rectF; // android.graphics.RectF
        v1 = v7.bounds; // android.graphics.Rect
        v1 = v1.left; // int
        v1 = (float) v1;
        v2 = v7.strokeWidth; // int
        v2 = (float) v2;
        v3 = 2.0f; // 0x40000000
        v2 /= v3;
        v1 += v2;
        v2 = v7.insetLeft; // int
        v2 = (float) v2;
        v1 += v2;
        v2 = v7.bounds; // android.graphics.Rect
        v2 = v2.top; // int
        v2 = (float) v2;
        v4 = v7.strokeWidth; // int
        v4 = (float) v4;
        v4 /= v3;
        v2 += v4;
        v4 = v7.insetTop; // int
        v4 = (float) v4;
        v2 += v4;
        v4 = v7.bounds; // android.graphics.Rect
        v4 = v4.right; // int
        v4 = (float) v4;
        v5 = v7.strokeWidth; // int
        v5 = (float) v5;
        v5 /= v3;
        v4 -= v5;
        v5 = v7.insetRight; // int
        v5 = (float) v5;
        v4 -= v5;
        v5 = v7.bounds; // android.graphics.Rect
        v5 = v5.bottom; // int
        v5 = (float) v5;
        v6 = v7.strokeWidth; // int
        v6 = (float) v6;
        v6 /= v3;
        v5 -= v6;
        v6 = v7.insetBottom; // int
        v6 = (float) v6;
        v5 -= v6;
        android.graphics.RectF.set(v0, v1, v2, v4, v5);
        v0 = v7.cornerRadius; // int
        v0 = (float) v0;
        v1 = v7.strokeWidth; // int
        v1 = (float) v1;
        v1 /= v3;
        v0 -= v1;
        v1 = v7.rectF; // android.graphics.RectF
        v2 = v7.buttonStrokePaint; // android.graphics.Paint
        android.graphics.Canvas.drawRoundRect(v8, v1, v0, v0, v2);
        return;
    }

     void method_38759() {
        v1 = this;
        v0 = v1.cornerRadius; // int
        return v0;
    }

     void method_38760() {
        v1 = this;
        v0 = v1.rippleColor; // android.content.res.ColorStateList
        return v0;
    }

     void method_38761() {
        v1 = this;
        v0 = v1.strokeColor; // android.content.res.ColorStateList
        return v0;
    }

     void method_38762() {
        v1 = this;
        v0 = v1.strokeWidth; // int
        return v0;
    }

     void method_38763() {
        v1 = this;
        v0 = v1.backgroundTint; // android.content.res.ColorStateList
        return v0;
    }

     void method_38764() {
        v1 = this;
        v0 = v1.backgroundTintMode; // android.graphics.PorterDuff$Mode
        return v0;
    }

     void method_38765() {
        v1 = this;
        v0 = v1.backgroundOverwritten; // boolean
        return v0;
    }

    public void method_38766() {
        v9 = this;
        v10 = v15;
        v0 = com.google.android.material.R$styleable.MaterialButton_android_insetLeft; // static int
        v1 = 0;
        // virtual: android.content.res.TypedArray.getDimensionPixelOffset -> int
        result = android.content.res.TypedArray.getDimensionPixelOffset(v10, v0, v1);
        v0 = result;
        v9.insetLeft = v0; // int
        v0 = com.google.android.material.R$styleable.MaterialButton_android_insetRight; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelOffset -> int
        result = android.content.res.TypedArray.getDimensionPixelOffset(v10, v0, v1);
        v0 = result;
        v9.insetRight = v0; // int
        v0 = com.google.android.material.R$styleable.MaterialButton_android_insetTop; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelOffset -> int
        result = android.content.res.TypedArray.getDimensionPixelOffset(v10, v0, v1);
        v0 = result;
        v9.insetTop = v0; // int
        v0 = com.google.android.material.R$styleable.MaterialButton_android_insetBottom; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelOffset -> int
        result = android.content.res.TypedArray.getDimensionPixelOffset(v10, v0, v1);
        v0 = result;
        v9.insetBottom = v0; // int
        v0 = com.google.android.material.R$styleable.MaterialButton_cornerRadius; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v10, v0, v1);
        v0 = result;
        v9.cornerRadius = v0; // int
        v0 = com.google.android.material.R$styleable.MaterialButton_strokeWidth; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v10, v0, v1);
        v0 = result;
        v9.strokeWidth = v0; // int
        v0 = com.google.android.material.R$styleable.MaterialButton_backgroundTintMode; // static int
        v2 = -1;
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v10, v0, v2);
        v0 = result;
        v2 = android.graphics.PorterDuff$Mode.SRC_IN; // static android.graphics.PorterDuff$Mode
        // static: com.google.android.material.internal.ViewUtils.parseTintMode -> android.graphics.PorterDuff$Mode
        result = com.google.android.material.internal.ViewUtils.parseTintMode(v0, v2);
        v0 = result;
        v9.backgroundTintMode = v0; // android.graphics.PorterDuff$Mode
        v0 = v9.materialButton; // com.google.android.material.button.MaterialButton
        // virtual: com.google.android.material.button.MaterialButton.getContext -> android.content.Context
        result = com.google.android.material.button.MaterialButton.getContext(v0);
        v0 = result;
        v2 = com.google.android.material.R$styleable.MaterialButton_backgroundTint; // static int
        // static: com.google.android.material.resources.MaterialResources.getColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.resources.MaterialResources.getColorStateList(v0, v10, v2);
        v0 = result;
        v9.backgroundTint = v0; // android.content.res.ColorStateList
        v0 = v9.materialButton; // com.google.android.material.button.MaterialButton
        // virtual: com.google.android.material.button.MaterialButton.getContext -> android.content.Context
        result = com.google.android.material.button.MaterialButton.getContext(v0);
        v0 = result;
        v2 = com.google.android.material.R$styleable.MaterialButton_strokeColor; // static int
        // static: com.google.android.material.resources.MaterialResources.getColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.resources.MaterialResources.getColorStateList(v0, v10, v2);
        v0 = result;
        v9.strokeColor = v0; // android.content.res.ColorStateList
        v0 = v9.materialButton; // com.google.android.material.button.MaterialButton
        // virtual: com.google.android.material.button.MaterialButton.getContext -> android.content.Context
        result = com.google.android.material.button.MaterialButton.getContext(v0);
        v0 = result;
        v2 = com.google.android.material.R$styleable.MaterialButton_rippleColor; // static int
        // static: com.google.android.material.resources.MaterialResources.getColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.resources.MaterialResources.getColorStateList(v0, v10, v2);
        v0 = result;
        v9.rippleColor = v0; // android.content.res.ColorStateList
        v0 = v9.buttonStrokePaint; // android.graphics.Paint
        v2 = android.graphics.Paint$Style.STROKE; // static android.graphics.Paint$Style
        android.graphics.Paint.setStyle(v0, v2);
        v0 = v9.buttonStrokePaint; // android.graphics.Paint
        v2 = v9.strokeWidth; // int
        v2 = (float) v2;
        android.graphics.Paint.setStrokeWidth(v0, v2);
        v0 = v9.buttonStrokePaint; // android.graphics.Paint
        v2 = v9.strokeColor; // android.content.res.ColorStateList
        if (v2 == null) goto L_011e;
        v3 = v9.materialButton; // com.google.android.material.button.MaterialButton
        // virtual: com.google.android.material.button.MaterialButton.getDrawableState -> int[]
        result = com.google.android.material.button.MaterialButton.getDrawableState(v3);
        v3 = result;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v2, v3, v1);
        v1 = result;
        goto L_0120;
        android.graphics.Paint.setColor(v0, v1);
        v0 = v9.materialButton; // com.google.android.material.button.MaterialButton
        // static: androidx.core.view.ViewCompat.getPaddingStart -> int
        result = androidx.core.view.ViewCompat.getPaddingStart(v0);
        v0 = result;
        v1 = v9.materialButton; // com.google.android.material.button.MaterialButton
        // virtual: com.google.android.material.button.MaterialButton.getPaddingTop -> int
        result = com.google.android.material.button.MaterialButton.getPaddingTop(v1);
        v1 = result;
        v2 = v9.materialButton; // com.google.android.material.button.MaterialButton
        // static: androidx.core.view.ViewCompat.getPaddingEnd -> int
        result = androidx.core.view.ViewCompat.getPaddingEnd(v2);
        v2 = result;
        v3 = v9.materialButton; // com.google.android.material.button.MaterialButton
        // virtual: com.google.android.material.button.MaterialButton.getPaddingBottom -> int
        result = com.google.android.material.button.MaterialButton.getPaddingBottom(v3);
        v3 = result;
        v4 = v9.materialButton; // com.google.android.material.button.MaterialButton
        v5 = com.google.android.material.button.MaterialButtonHelper.IS_LOLLIPOP; // static boolean
        if (v5 == null) goto L_016e;
        // direct: com.google.android.material.button.MaterialButtonHelper.createBackgroundLollipop -> android.graphics.drawable.Drawable
        result = com.google.android.material.button.MaterialButtonHelper.createBackgroundLollipop(v9);
        v5 = result;
        goto L_0176;
        // direct: com.google.android.material.button.MaterialButtonHelper.createBackgroundCompat -> android.graphics.drawable.Drawable
        result = com.google.android.material.button.MaterialButtonHelper.createBackgroundCompat(v9);
        v5 = result;
        com.google.android.material.button.MaterialButton.setInternalBackground(v4, v5);
        v4 = v9.materialButton; // com.google.android.material.button.MaterialButton
        v5 = v9.insetLeft; // int
        v5 += v0;
        v6 = v9.insetTop; // int
        v6 += v1;
        v7 = v9.insetRight; // int
        v7 += v2;
        v8 = v9.insetBottom; // int
        v8 += v3;
        androidx.core.view.ViewCompat.setPaddingRelative(v4, v5, v6, v7, v8);
        return;
    }

     void method_38767() {
        v2 = this;
        v3 = v8;
        v0 = com.google.android.material.button.MaterialButtonHelper.IS_LOLLIPOP; // static boolean
        if (v0 == null) goto L_0022;
        v1 = v2.backgroundDrawableLollipop; // android.graphics.drawable.GradientDrawable
        if (v1 == null) goto L_0022;
        android.graphics.drawable.GradientDrawable.setColor(v1, v3);
        goto L_0034;
        if (v0 != null) goto L_0034;
        v0 = v2.colorableBackgroundDrawableCompat; // android.graphics.drawable.GradientDrawable
        if (v0 == null) goto L_0034;
        android.graphics.drawable.GradientDrawable.setColor(v0, v3);
        return;
    }

     void method_38768() {
        v2 = this;
        v0 = 1;
        v2.backgroundOverwritten = v0; // boolean
        v0 = v2.materialButton; // com.google.android.material.button.MaterialButton
        v1 = v2.backgroundTint; // android.content.res.ColorStateList
        com.google.android.material.button.MaterialButton.setSupportBackgroundTintList(v0, v1);
        v0 = v2.materialButton; // com.google.android.material.button.MaterialButton
        v1 = v2.backgroundTintMode; // android.graphics.PorterDuff$Mode
        com.google.android.material.button.MaterialButton.setSupportBackgroundTintMode(v0, v1);
        return;
    }

     void method_38769() {
        v3 = this;
        v4 = v9;
        v0 = v3.cornerRadius; // int
        if (v0 == v4) goto L_00ce;
        v3.cornerRadius = v4; // int
        v0 = com.google.android.material.button.MaterialButtonHelper.IS_LOLLIPOP; // static boolean
        v1 = 925353388;
        if (v0 == null) goto L_0098;
        v2 = v3.backgroundDrawableLollipop; // android.graphics.drawable.GradientDrawable
        if (v2 == null) goto L_0098;
        v2 = v3.strokeDrawableLollipop; // android.graphics.drawable.GradientDrawable
        if (v2 == null) goto L_0098;
        v2 = v3.maskDrawableLollipop; // android.graphics.drawable.GradientDrawable
        if (v2 == null) goto L_0098;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 21;
        if (v0 != v2) goto L_006a;
        // direct: com.google.android.material.button.MaterialButtonHelper.unwrapBackgroundDrawable -> android.graphics.drawable.GradientDrawable
        result = com.google.android.material.button.MaterialButtonHelper.unwrapBackgroundDrawable(v3);
        v0 = result;
        v2 = (float) v4;
        v2 += v1;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v0, v2);
        // direct: com.google.android.material.button.MaterialButtonHelper.unwrapStrokeDrawable -> android.graphics.drawable.GradientDrawable
        result = com.google.android.material.button.MaterialButtonHelper.unwrapStrokeDrawable(v3);
        v0 = result;
        v2 = (float) v4;
        v2 += v1;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v0, v2);
        v0 = v3.backgroundDrawableLollipop; // android.graphics.drawable.GradientDrawable
        v2 = (float) v4;
        v2 += v1;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v0, v2);
        v0 = v3.strokeDrawableLollipop; // android.graphics.drawable.GradientDrawable
        v2 = (float) v4;
        v2 += v1;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v0, v2);
        v0 = v3.maskDrawableLollipop; // android.graphics.drawable.GradientDrawable
        v2 = (float) v4;
        v2 += v1;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v0, v2);
        goto L_00ce;
        if (v0 != null) goto L_00ce;
        v0 = v3.colorableBackgroundDrawableCompat; // android.graphics.drawable.GradientDrawable
        if (v0 == null) goto L_00ce;
        v2 = v3.rippleDrawableCompat; // android.graphics.drawable.GradientDrawable
        if (v2 == null) goto L_00ce;
        v2 = (float) v4;
        v2 += v1;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v0, v2);
        v0 = v3.rippleDrawableCompat; // android.graphics.drawable.GradientDrawable
        v2 = (float) v4;
        v2 += v1;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v0, v2);
        v0 = v3.materialButton; // com.google.android.material.button.MaterialButton
        com.google.android.material.button.MaterialButton.invalidate(v0);
        return;
    }

     void method_38770() {
        v2 = this;
        v3 = v8;
        v0 = v2.rippleColor; // android.content.res.ColorStateList
        if (v0 == v3) goto L_005c;
        v2.rippleColor = v3; // android.content.res.ColorStateList
        v0 = com.google.android.material.button.MaterialButtonHelper.IS_LOLLIPOP; // static boolean
        if (v0 == null) goto L_004a;
        v1 = v2.materialButton; // com.google.android.material.button.MaterialButton
        // virtual: com.google.android.material.button.MaterialButton.getBackground -> android.graphics.drawable.Drawable
        result = com.google.android.material.button.MaterialButton.getBackground(v1);
        v1 = result;
        v1 = (v1 instanceof android.graphics.drawable.RippleDrawable) ? 1 : 0;
        if (v1 == null) goto L_004a;
        v0 = v2.materialButton; // com.google.android.material.button.MaterialButton
        // virtual: com.google.android.material.button.MaterialButton.getBackground -> android.graphics.drawable.Drawable
        result = com.google.android.material.button.MaterialButton.getBackground(v0);
        v0 = result;
        v0 = (android.graphics.drawable.RippleDrawable) v0;
        android.graphics.drawable.RippleDrawable.setColor(v0, v3);
        goto L_005c;
        if (v0 != null) goto L_005c;
        v0 = v2.tintableRippleDrawableCompat; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_005c;
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v3);
        return;
    }

     void method_38771() {
        v3 = this;
        v4 = v9;
        v0 = v3.strokeColor; // android.content.res.ColorStateList
        if (v0 == v4) goto L_0044;
        v3.strokeColor = v4; // android.content.res.ColorStateList
        v0 = v3.buttonStrokePaint; // android.graphics.Paint
        v1 = 0;
        if (v4 == null) goto L_0036;
        v2 = v3.materialButton; // com.google.android.material.button.MaterialButton
        // virtual: com.google.android.material.button.MaterialButton.getDrawableState -> int[]
        result = com.google.android.material.button.MaterialButton.getDrawableState(v2);
        v2 = result;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v4, v2, v1);
        v1 = result;
        goto L_0038;
        android.graphics.Paint.setColor(v0, v1);
        com.google.android.material.button.MaterialButtonHelper.updateStroke(v3);
        return;
    }

     void method_38772() {
        v2 = this;
        v3 = v8;
        v0 = v2.strokeWidth; // int
        if (v0 == v3) goto L_0026;
        v2.strokeWidth = v3; // int
        v0 = v2.buttonStrokePaint; // android.graphics.Paint
        v1 = (float) v3;
        android.graphics.Paint.setStrokeWidth(v0, v1);
        com.google.android.material.button.MaterialButtonHelper.updateStroke(v2);
        return;
    }

     void method_38773() {
        v1 = this;
        v2 = v7;
        v0 = v1.backgroundTint; // android.content.res.ColorStateList
        if (v0 == v2) goto L_0034;
        v1.backgroundTint = v2; // android.content.res.ColorStateList
        v0 = com.google.android.material.button.MaterialButtonHelper.IS_LOLLIPOP; // static boolean
        if (v0 == null) goto L_0026;
        com.google.android.material.button.MaterialButtonHelper.updateTintAndTintModeLollipop(v1);
        goto L_0034;
        v0 = v1.tintableBackgroundDrawableCompat; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0034;
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v2);
        return;
    }

     void method_38774() {
        v1 = this;
        v2 = v7;
        v0 = v1.backgroundTintMode; // android.graphics.PorterDuff$Mode
        if (v0 == v2) goto L_0038;
        v1.backgroundTintMode = v2; // android.graphics.PorterDuff$Mode
        v0 = com.google.android.material.button.MaterialButtonHelper.IS_LOLLIPOP; // static boolean
        if (v0 == null) goto L_0026;
        com.google.android.material.button.MaterialButtonHelper.updateTintAndTintModeLollipop(v1);
        goto L_0038;
        v0 = v1.tintableBackgroundDrawableCompat; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0038;
        if (v2 == null) goto L_0038;
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(v0, v2);
        return;
    }

     void method_38777() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = v5.maskDrawableLollipop; // android.graphics.drawable.GradientDrawable
        if (v0 == null) goto L_0032;
        v1 = v5.insetLeft; // int
        v2 = v5.insetTop; // int
        v3 = v5.insetRight; // int
        v3 = v7 - v3;
        v4 = v5.insetBottom; // int
        v4 = v6 - v4;
        android.graphics.drawable.GradientDrawable.setBounds(v0, v1, v2, v3, v4);
        return;
    }

}
