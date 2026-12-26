package com.google.android.material.floatingactionbutton;

// Decompiled from: Lcom/google/android/material/floatingactionbutton/FloatingActionButton;
public class FloatingActionButton extends com.google.android.material.internal.VisibilityAwareImageButton implements androidx.core.view.TintableBackgroundView, androidx.core.widget.TintableImageSourceView, com.google.android.material.expandable.ExpandableTransformationWidget {

    // --- Static Fields ---
    private static final int AUTO_MINI_LARGEST_SCREEN_WIDTH;
    private static java.lang.String EXPANDABLE_WIDGET_HELPER_KEY;
    private static java.lang.String LOG_TAG;
    public static final int NO_CUSTOM_SIZE;
    public static final int SIZE_AUTO;
    public static final int SIZE_MINI;
    public static final int SIZE_NORMAL;

    // --- Instance Fields ---
    private android.content.res.ColorStateList backgroundTint;
    private android.graphics.PorterDuff$Mode backgroundTintMode;
    private int borderWidth;
     boolean compatPadding;
    private int customSize;
    private final com.google.android.material.expandable.ExpandableWidgetHelper expandableWidgetHelper;
    private final androidx.appcompat.widget.AppCompatImageHelper imageHelper;
    private android.graphics.PorterDuff$Mode imageMode;
    private int imagePadding;
    private android.content.res.ColorStateList imageTint;
    private com.google.android.material.floatingactionbutton.FloatingActionButtonImpl impl;
    private int maxImageSize;
    private android.content.res.ColorStateList rippleColor;
    final android.graphics.Rect shadowPadding;
    private int size;
    private final android.graphics.Rect touchArea;

    static {
        v0 = "expandableWidgetHelper";
        com.google.android.material.floatingactionbutton.FloatingActionButton.EXPANDABLE_WIDGET_HELPER_KEY = v0; // static java.lang.String
        v0 = "FloatingActionButton";
        com.google.android.material.floatingactionbutton.FloatingActionButton.LOG_TAG = v0; // static java.lang.String
        return;
    }

    public void FloatingActionButton(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.floatingactionbutton.FloatingActionButton(v2, v0); */ com.google.android.material.floatingactionbutton.FloatingActionButton.<init>(v1, v2, v0);
        return;
    }

    public void FloatingActionButton(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = com.google.android.material.R$attr.floatingActionButtonStyle; // static int
        v1 = /* new com.google.android.material.floatingactionbutton.FloatingActionButton(v2, v3, v0); */ com.google.android.material.floatingactionbutton.FloatingActionButton.<init>(v1, v2, v3, v0);
        return;
    }

    public void FloatingActionButton(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v11 = this;
        v12 = p0;
        v13 = p1;
        v14 = p2;
        v11 = /* new com.google.android.material.internal.VisibilityAwareImageButton(v12, v13, v14); */ com.google.android.material.internal.VisibilityAwareImageButton.<init>(v11, v12, v13, v14);
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v11.shadowPadding = v0; // android.graphics.Rect
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v11.touchArea = v0; // android.graphics.Rect
        v3 = com.google.android.material.R$styleable.FloatingActionButton; // static int[]
        v5 = com.google.android.material.R$style.Widget_Design_FloatingActionButton; // static int
        v0 = 0;
        v6 = new int[v0];
        v1 = v12;
        v2 = v13;
        v4 = v14;
        result = com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(v1, v2, v3, v4, v5, v6); // android.content.res.TypedArray
        v1 = result;
        v2 = com.google.android.material.R$styleable.FloatingActionButton_backgroundTint; // static int
        // static: com.google.android.material.resources.MaterialResources.getColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.resources.MaterialResources.getColorStateList(v12, v1, v2);
        v2 = result;
        v11.backgroundTint = v2; // android.content.res.ColorStateList
        v2 = com.google.android.material.R$styleable.FloatingActionButton_backgroundTintMode; // static int
        v3 = -1;
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v1, v2, v3);
        v2 = result;
        v4 = 0;
        // static: com.google.android.material.internal.ViewUtils.parseTintMode -> android.graphics.PorterDuff$Mode
        result = com.google.android.material.internal.ViewUtils.parseTintMode(v2, v4);
        v2 = result;
        v11.backgroundTintMode = v2; // android.graphics.PorterDuff$Mode
        v2 = com.google.android.material.R$styleable.FloatingActionButton_rippleColor; // static int
        // static: com.google.android.material.resources.MaterialResources.getColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.resources.MaterialResources.getColorStateList(v12, v1, v2);
        v2 = result;
        v11.rippleColor = v2; // android.content.res.ColorStateList
        v2 = com.google.android.material.R$styleable.FloatingActionButton_fabSize; // static int
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v1, v2, v3);
        v2 = result;
        v11.size = v2; // int
        v2 = com.google.android.material.R$styleable.FloatingActionButton_fabCustomSize; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v1, v2, v0);
        v2 = result;
        v11.customSize = v2; // int
        v2 = com.google.android.material.R$styleable.FloatingActionButton_borderWidth; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v1, v2, v0);
        v2 = result;
        v11.borderWidth = v2; // int
        v2 = com.google.android.material.R$styleable.FloatingActionButton_elevation; // static int
        v3 = 0;
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v1, v2, v3);
        v2 = result;
        v4 = com.google.android.material.R$styleable.FloatingActionButton_hoveredFocusedTranslationZ; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v1, v4, v3);
        v4 = result;
        v5 = com.google.android.material.R$styleable.FloatingActionButton_pressedTranslationZ; // static int
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v1, v5, v3);
        v3 = result;
        v5 = com.google.android.material.R$styleable.FloatingActionButton_useCompatPadding; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v1, v5, v0);
        v5 = result;
        v11.compatPadding = v5; // boolean
        v5 = com.google.android.material.R$styleable.FloatingActionButton_maxImageSize; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v1, v5, v0);
        v0 = result;
        v11.maxImageSize = v0; // int
        v0 = com.google.android.material.R$styleable.FloatingActionButton_showMotionSpec; // static int
        // static: com.google.android.material.animation.MotionSpec.createFromAttribute -> com.google.android.material.animation.MotionSpec
        result = com.google.android.material.animation.MotionSpec.createFromAttribute(v12, v1, v0);
        v0 = result;
        v5 = com.google.android.material.R$styleable.FloatingActionButton_hideMotionSpec; // static int
        // static: com.google.android.material.animation.MotionSpec.createFromAttribute -> com.google.android.material.animation.MotionSpec
        result = com.google.android.material.animation.MotionSpec.createFromAttribute(v12, v1, v5);
        v5 = result;
        android.content.res.TypedArray.recycle(v1);
        v6 = new androidx.appcompat.widget.AppCompatImageHelper();
        v6 = /* new androidx.appcompat.widget.AppCompatImageHelper(v11); */ androidx.appcompat.widget.AppCompatImageHelper.<init>(v6, v11);
        v11.imageHelper = v6; // androidx.appcompat.widget.AppCompatImageHelper
        androidx.appcompat.widget.AppCompatImageHelper.loadFromAttributes(v6, v13, v14);
        v6 = new com.google.android.material.expandable.ExpandableWidgetHelper();
        v6 = /* new com.google.android.material.expandable.ExpandableWidgetHelper(v11); */ com.google.android.material.expandable.ExpandableWidgetHelper.<init>(v6, v11);
        v11.expandableWidgetHelper = v6; // com.google.android.material.expandable.ExpandableWidgetHelper
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v11);
        v6 = result;
        v7 = v11.backgroundTint; // android.content.res.ColorStateList
        v8 = v11.backgroundTintMode; // android.graphics.PorterDuff$Mode
        v9 = v11.rippleColor; // android.content.res.ColorStateList
        v10 = v11.borderWidth; // int
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.setBackgroundDrawable(v6, v7, v8, v9, v10);
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v11);
        v6 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.setElevation(v6, v2);
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v11);
        v6 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.setHoveredFocusedTranslationZ(v6, v4);
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v11);
        v6 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.setPressedTranslationZ(v6, v3);
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v11);
        v6 = result;
        v7 = v11.maxImageSize; // int
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.setMaxImageSize(v6, v7);
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v11);
        v6 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.setShowMotionSpec(v6, v0);
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v11);
        v6 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.setHideMotionSpec(v6, v5);
        v6 = android.widget.ImageView$ScaleType.MATRIX; // static android.widget.ImageView$ScaleType
        com.google.android.material.floatingactionbutton.FloatingActionButton.setScaleType(v11, v6);
        return;
    }

    static int access$000(com.google.android.material.floatingactionbutton.FloatingActionButton p0) {
        v1 = p0;
        v0 = v1.imagePadding; // int
        return v0;
    }

    static void access$101(com.google.android.material.floatingactionbutton.FloatingActionButton p0, android.graphics.drawable.Drawable p1) {
        v0 = p0;
        v1 = p1;
        com.google.android.material.internal.VisibilityAwareImageButton.setBackgroundDrawable(v0, v1);
        return;
    }

    private com.google.android.material.floatingactionbutton.FloatingActionButtonImpl createImpl() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0026;
        v0 = new com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop();
        v1 = new com.google.android.material.floatingactionbutton.FloatingActionButton$ShadowDelegateImpl();
        v1 = /* new com.google.android.material.floatingactionbutton.FloatingActionButton$ShadowDelegateImpl(v2); */ com.google.android.material.floatingactionbutton.FloatingActionButton$ShadowDelegateImpl.<init>(v1, v2);
        v0 = /* new com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop(v2, v1); */ com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.<init>(v0, v2, v1);
        return v0;
        v0 = new com.google.android.material.floatingactionbutton.FloatingActionButtonImpl();
        v1 = new com.google.android.material.floatingactionbutton.FloatingActionButton$ShadowDelegateImpl();
        v1 = /* new com.google.android.material.floatingactionbutton.FloatingActionButton$ShadowDelegateImpl(v2); */ com.google.android.material.floatingactionbutton.FloatingActionButton$ShadowDelegateImpl.<init>(v1, v2);
        v0 = /* new com.google.android.material.floatingactionbutton.FloatingActionButtonImpl(v2, v1); */ com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.<init>(v0, v2, v1);
        return v0;
    }

    private com.google.android.material.floatingactionbutton.FloatingActionButtonImpl getImpl() {
        v1 = this;
        v0 = v1.impl; // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        if (v0 != null) goto L_0018;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.createImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.createImpl(v1);
        v0 = result;
        v1.impl = v0; // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        v0 = v1.impl; // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        return v0;
    }

    private int getSizeDimension(int p0) {
        v5 = this;
        v6 = p0;
        v0 = v5.customSize; // int
        if (v0 == null) goto L_0012;
        return v0;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getResources -> android.content.res.Resources
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getResources(v5);
        v0 = result;
        switch (v6) { /* packed/sparse-switch */ }
        v1 = com.google.android.material.R$dimen.design_fab_size_normal; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v0, v1);
        v1 = result;
        return v1;
        v1 = com.google.android.material.R$dimen.design_fab_size_mini; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v0, v1);
        v1 = result;
        return v1;
        // virtual: android.content.res.Resources.getConfiguration -> android.content.res.Configuration
        result = android.content.res.Resources.getConfiguration(v0);
        v1 = result;
        v1 = v1.screenWidthDp; // int
        // virtual: android.content.res.Resources.getConfiguration -> android.content.res.Configuration
        result = android.content.res.Resources.getConfiguration(v0);
        v2 = result;
        v2 = v2.screenHeightDp; // int
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v2);
        v3 = result;
        v4 = 470;
        if (v3 >= v4) goto L_0072;
        v3 = 1;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getSizeDimension -> int
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getSizeDimension(v5, v3);
        v3 = result;
        goto L_007c;
        v3 = 0;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getSizeDimension -> int
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getSizeDimension(v5, v3);
        v3 = result;
        return v3;
        v65535 = v65535;
        return v0;
        v0 = this;
    }

    private void offsetRectWithShadow(android.graphics.Rect p0) {
        v2 = this;
        v3 = p0;
        v0 = v3.left; // int
        v1 = v2.shadowPadding; // android.graphics.Rect
        v1 = v1.left; // int
        v0 += v1;
        v3.left = v0; // int
        v0 = v3.top; // int
        v1 = v2.shadowPadding; // android.graphics.Rect
        v1 = v1.top; // int
        v0 += v1;
        v3.top = v0; // int
        v0 = v3.right; // int
        v1 = v2.shadowPadding; // android.graphics.Rect
        v1 = v1.right; // int
        v0 -= v1;
        v3.right = v0; // int
        v0 = v3.bottom; // int
        v1 = v2.shadowPadding; // android.graphics.Rect
        v1 = v1.bottom; // int
        v0 -= v1;
        v3.bottom = v0; // int
        return;
    }

    private void onApplySupportImageTint() {
        v5 = this;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getDrawable -> android.graphics.drawable.Drawable
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getDrawable(v5);
        v0 = result;
        if (v0 != null) goto L_0012;
        return;
        v1 = v5.imageTint; // android.content.res.ColorStateList
        if (v1 != null) goto L_0022;
        androidx.core.graphics.drawable.DrawableCompat.clearColorFilter(v0);
        return;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getDrawableState -> int[]
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getDrawableState(v5);
        v2 = result;
        v3 = 0;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v1, v2, v3);
        v1 = result;
        v2 = v5.imageMode; // android.graphics.PorterDuff$Mode
        if (v2 != null) goto L_0040;
        v2 = android.graphics.PorterDuff$Mode.SRC_IN; // static android.graphics.PorterDuff$Mode
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v0);
        v3 = result;
        // static: androidx.appcompat.widget.AppCompatDrawableManager.getPorterDuffColorFilter -> android.graphics.PorterDuffColorFilter
        result = androidx.appcompat.widget.AppCompatDrawableManager.getPorterDuffColorFilter(v1, v2);
        v4 = result;
        android.graphics.drawable.Drawable.setColorFilter(v3, v4);
        return;
    }

    private static int resolveAdjustedSize(int p0, int p1) {
        v4 = p0;
        v5 = p1;
        v0 = v4;
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v5);
        v1 = result;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v5);
        v2 = result;
        switch (v1) { /* packed/sparse-switch */ }
        v3 = new java.lang.IllegalArgumentException();
        v3 = /* new java.lang.IllegalArgumentException(); */ java.lang.IllegalArgumentException.<init>(v3);
        throw v3;
        v0 = v2;
        goto L_0042;
        v0 = v4;
        goto L_0042;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v4, v2);
        v0 = result;
        return v0;
        v0 = v32768;
        return v0;
        v0 = result;
        v0 = v8;
    }

    private com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$InternalVisibilityChangedListener wrapOnVisibilityChangedListener(com.google.android.material.floatingactionbutton.FloatingActionButton$OnVisibilityChangedListener p0) {
        v1 = this;
        v2 = p0;
        if (v2 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = new com.google.android.material.floatingactionbutton.FloatingActionButton$1();
        v0 = /* new com.google.android.material.floatingactionbutton.FloatingActionButton$1(v1, v2); */ com.google.android.material.floatingactionbutton.FloatingActionButton$1.<init>(v0, v1, v2);
        return v0;
    }

    public void method_40230() {
        v1 = this;
        v2 = v7;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.addOnHideAnimationListener(v0, v2);
        return;
    }

    public void method_40231() {
        v1 = this;
        v2 = v7;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.addOnShowAnimationListener(v0, v2);
        return;
    }

    public void method_40234() {
        v1 = this;
        v0 = 0;
        com.google.android.material.floatingactionbutton.FloatingActionButton.setCustomSize(v1, v0);
        return;
    }

    protected void method_40236() {
        v2 = this;
        com.google.android.material.internal.VisibilityAwareImageButton.drawableStateChanged(v2);
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v2);
        v0 = result;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getDrawableState -> int[]
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getDrawableState(v2);
        v1 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.onDrawableStateChanged(v0, v1);
        return;
    }

    public void method_40237() {
        v1 = this;
        v0 = v1.backgroundTint; // android.content.res.ColorStateList
        return v0;
    }

    public void method_40238() {
        v1 = this;
        v0 = v1.backgroundTintMode; // android.graphics.PorterDuff$Mode
        return v0;
    }

    public void method_40240() {
        v1 = this;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.getElevation -> float
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.getElevation(v0);
        v0 = result;
        return v0;
    }

    public void method_40241() {
        v1 = this;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.getHoveredFocusedTranslationZ -> float
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.getHoveredFocusedTranslationZ(v0);
        v0 = result;
        return v0;
    }

    public void method_40242() {
        v1 = this;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.getPressedTranslationZ -> float
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.getPressedTranslationZ(v0);
        v0 = result;
        return v0;
    }

    public void method_40243() {
        v1 = this;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.getContentBackground -> android.graphics.drawable.Drawable
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.getContentBackground(v0);
        v0 = result;
        return v0;
    }

    public void method_40244() {
        v3 = this;
        v4 = v9;
        // static: androidx.core.view.ViewCompat.isLaidOut -> boolean
        result = androidx.core.view.ViewCompat.isLaidOut(v3);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_0036;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getWidth -> int
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getWidth(v3);
        v0 = result;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getHeight -> int
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getHeight(v3);
        v2 = result;
        android.graphics.Rect.set(v4, v1, v1, v0, v2);
        com.google.android.material.floatingactionbutton.FloatingActionButton.offsetRectWithShadow(v3, v4);
        v0 = 1;
        return v0;
        return v1;
    }

    public void method_40246() {
        v1 = this;
        v0 = v1.customSize; // int
        return v0;
    }

    public void method_40249() {
        v1 = this;
        v0 = v1.expandableWidgetHelper; // com.google.android.material.expandable.ExpandableWidgetHelper
        // virtual: com.google.android.material.expandable.ExpandableWidgetHelper.getExpandedComponentIdHint -> int
        result = com.google.android.material.expandable.ExpandableWidgetHelper.getExpandedComponentIdHint(v0);
        v0 = result;
        return v0;
    }

    public void method_40251() {
        v1 = this;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.getHideMotionSpec -> com.google.android.material.animation.MotionSpec
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.getHideMotionSpec(v0);
        v0 = result;
        return v0;
    }

    public void method_40255() {
        v3 = this;
        v4 = v9;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getMeasuredWidth -> int
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getMeasuredWidth(v3);
        v0 = result;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getMeasuredHeight -> int
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getMeasuredHeight(v3);
        v1 = result;
        v2 = 0;
        android.graphics.Rect.set(v4, v2, v2, v0, v1);
        com.google.android.material.floatingactionbutton.FloatingActionButton.offsetRectWithShadow(v3, v4);
        return;
    }

    public void method_40261() {
        v1 = this;
        v0 = v1.rippleColor; // android.content.res.ColorStateList
        if (v0 == null) goto L_0018;
        // virtual: android.content.res.ColorStateList.getDefaultColor -> int
        result = android.content.res.ColorStateList.getDefaultColor(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_40262() {
        v1 = this;
        v0 = v1.rippleColor; // android.content.res.ColorStateList
        return v0;
    }

    public void method_40263() {
        v1 = this;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.getShowMotionSpec -> com.google.android.material.animation.MotionSpec
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.getShowMotionSpec(v0);
        v0 = result;
        return v0;
    }

    public void method_40264() {
        v1 = this;
        v0 = v1.size; // int
        return v0;
    }

     void method_40265() {
        v1 = this;
        v0 = v1.size; // int
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getSizeDimension -> int
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getSizeDimension(v1, v0);
        v0 = result;
        return v0;
    }

    public void method_40267() {
        v1 = this;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getBackgroundTintList -> android.content.res.ColorStateList
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getBackgroundTintList(v1);
        v0 = result;
        return v0;
    }

    public void method_40268() {
        v1 = this;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getBackgroundTintMode -> android.graphics.PorterDuff$Mode
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getBackgroundTintMode(v1);
        v0 = result;
        return v0;
    }

    public void method_40269() {
        v1 = this;
        v0 = v1.imageTint; // android.content.res.ColorStateList
        return v0;
    }

    public void method_40270() {
        v1 = this;
        v0 = v1.imageMode; // android.graphics.PorterDuff$Mode
        return v0;
    }

    public void method_40272() {
        v1 = this;
        v0 = v1.compatPadding; // boolean
        return v0;
    }

    public void method_40275() {
        v1 = this;
        v0 = 0;
        com.google.android.material.floatingactionbutton.FloatingActionButton.hide(v1, v0);
        return;
    }

    public void method_40276() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        com.google.android.material.floatingactionbutton.FloatingActionButton.hide(v1, v2, v0);
        return;
    }

     void method_40277() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v2);
        v0 = result;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.wrapOnVisibilityChangedListener -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$InternalVisibilityChangedListener
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.wrapOnVisibilityChangedListener(v2, v3);
        v1 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.hide(v0, v1, v4);
        return;
    }

    public void method_40278() {
        v1 = this;
        v0 = v1.expandableWidgetHelper; // com.google.android.material.expandable.ExpandableWidgetHelper
        // virtual: com.google.android.material.expandable.ExpandableWidgetHelper.isExpanded -> boolean
        result = com.google.android.material.expandable.ExpandableWidgetHelper.isExpanded(v0);
        v0 = result;
        return v0;
    }

    public void method_40279() {
        v1 = this;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.isOrWillBeHidden -> boolean
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.isOrWillBeHidden(v0);
        v0 = result;
        return v0;
    }

    public void method_40280() {
        v1 = this;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.isOrWillBeShown -> boolean
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.isOrWillBeShown(v0);
        v0 = result;
        return v0;
    }

    public void method_40281() {
        v1 = this;
        com.google.android.material.internal.VisibilityAwareImageButton.jumpDrawablesToCurrentState(v1);
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.jumpDrawableToCurrentState(v0);
        return;
    }

    protected void method_40284() {
        v1 = this;
        com.google.android.material.internal.VisibilityAwareImageButton.onAttachedToWindow(v1);
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.onAttachedToWindow(v0);
        return;
    }

    protected void method_40285() {
        v1 = this;
        com.google.android.material.internal.VisibilityAwareImageButton.onDetachedFromWindow(v1);
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.onDetachedFromWindow(v0);
        return;
    }

    protected void method_40286() {
        v7 = this;
        v8 = v14;
        v9 = v15;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getSizeDimension -> int
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getSizeDimension(v7);
        v0 = result;
        v1 = v7.maxImageSize; // int
        v1 = v0 - v1;
        v1 = v1 / 2;
        v7.imagePadding = v1; // int
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v7);
        v1 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.updatePadding(v1);
        // static: com.google.android.material.floatingactionbutton.FloatingActionButton.resolveAdjustedSize -> int
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.resolveAdjustedSize(v0, v8);
        v1 = result;
        // static: com.google.android.material.floatingactionbutton.FloatingActionButton.resolveAdjustedSize -> int
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.resolveAdjustedSize(v0, v9);
        v2 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v1, v2);
        v3 = result;
        v4 = v7.shadowPadding; // android.graphics.Rect
        v4 = v4.left; // int
        v4 += v3;
        v5 = v7.shadowPadding; // android.graphics.Rect
        v5 = v5.right; // int
        v4 += v5;
        v5 = v7.shadowPadding; // android.graphics.Rect
        v5 = v5.top; // int
        v5 += v3;
        v6 = v7.shadowPadding; // android.graphics.Rect
        v6 = v6.bottom; // int
        v5 += v6;
        com.google.android.material.floatingactionbutton.FloatingActionButton.setMeasuredDimension(v7, v4, v5);
        return;
    }

    protected void method_40287() {
        v4 = this;
        v5 = v10;
        v0 = (v5 instanceof com.google.android.material.stateful.ExtendableSavedState) ? 1 : 0;
        if (v0 != null) goto L_0018;
        com.google.android.material.internal.VisibilityAwareImageButton.onRestoreInstanceState(v4, v5);
        return;
        v0 = v5;
        v0 = (com.google.android.material.stateful.ExtendableSavedState) v0;
        // virtual: com.google.android.material.stateful.ExtendableSavedState.getSuperState -> android.os.Parcelable
        result = com.google.android.material.stateful.ExtendableSavedState.getSuperState(v0);
        v1 = result;
        com.google.android.material.internal.VisibilityAwareImageButton.onRestoreInstanceState(v4, v1);
        v1 = v4.expandableWidgetHelper; // com.google.android.material.expandable.ExpandableWidgetHelper
        v2 = v0.extendableStates; // androidx.collection.SimpleArrayMap
        v3 = "expandableWidgetHelper";
        // virtual: androidx.collection.SimpleArrayMap.get -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.get(v2, v3);
        v2 = result;
        v2 = (android.os.Bundle) v0;
        com.google.android.material.expandable.ExpandableWidgetHelper.onRestoreInstanceState(v1, v2);
        return;
    }

    protected void method_40288() {
        v5 = this;
        // super: com.google.android.material.internal.VisibilityAwareImageButton.onSaveInstanceState -> android.os.Parcelable
        result = com.google.android.material.internal.VisibilityAwareImageButton.onSaveInstanceState(v5);
        v0 = result;
        v1 = new com.google.android.material.stateful.ExtendableSavedState();
        v1 = /* new com.google.android.material.stateful.ExtendableSavedState(v0); */ com.google.android.material.stateful.ExtendableSavedState.<init>(v1, v0);
        v2 = v1.extendableStates; // androidx.collection.SimpleArrayMap
        v3 = v5.expandableWidgetHelper; // com.google.android.material.expandable.ExpandableWidgetHelper
        // virtual: com.google.android.material.expandable.ExpandableWidgetHelper.onSaveInstanceState -> android.os.Bundle
        result = com.google.android.material.expandable.ExpandableWidgetHelper.onSaveInstanceState(v3);
        v3 = result;
        v4 = "expandableWidgetHelper";
        // virtual: androidx.collection.SimpleArrayMap.put -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.put(v2, v4, v3);
        return v1;
    }

    public void method_40289() {
        v3 = this;
        v4 = v9;
        // virtual: android.view.MotionEvent.getAction -> int
        result = android.view.MotionEvent.getAction(v4);
        v0 = result;
        if (v0 != null) goto L_004c;
        v0 = v3.touchArea; // android.graphics.Rect
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getContentRect -> boolean
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getContentRect(v3, v0);
        v0 = result;
        if (v0 == null) goto L_004c;
        v0 = v3.touchArea; // android.graphics.Rect
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v4);
        v1 = result;
        v1 = (int) v1;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v4);
        v2 = result;
        v2 = (int) v2;
        // virtual: android.graphics.Rect.contains -> boolean
        result = android.graphics.Rect.contains(v0, v1, v2);
        v0 = result;
        if (v0 != null) goto L_004c;
        v0 = 0;
        return v0;
        // super: com.google.android.material.internal.VisibilityAwareImageButton.onTouchEvent -> boolean
        result = com.google.android.material.internal.VisibilityAwareImageButton.onTouchEvent(v3, v4);
        v0 = result;
        return v0;
    }

    public void method_40290() {
        v1 = this;
        v2 = v7;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.removeOnHideAnimationListener(v0, v2);
        return;
    }

    public void method_40291() {
        v1 = this;
        v2 = v7;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.removeOnShowAnimationListener(v0, v2);
        return;
    }

    public void method_40294() {
        v2 = this;
        v3 = v8;
        v0 = "FloatingActionButton";
        v1 = "Setting a custom background is not supported.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v0, v1);
        return;
    }

    public void method_40295() {
        v2 = this;
        v3 = v8;
        v0 = "FloatingActionButton";
        v1 = "Setting a custom background is not supported.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v0, v1);
        return;
    }

    public void method_40296() {
        v2 = this;
        v3 = v8;
        v0 = "FloatingActionButton";
        v1 = "Setting a custom background is not supported.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v0, v1);
        return;
    }

    public void method_40297() {
        v1 = this;
        v2 = v7;
        v0 = v1.backgroundTint; // android.content.res.ColorStateList
        if (v0 == v2) goto L_0022;
        v1.backgroundTint = v2; // android.content.res.ColorStateList
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.setBackgroundTintList(v0, v2);
        return;
    }

    public void method_40298() {
        v1 = this;
        v2 = v7;
        v0 = v1.backgroundTintMode; // android.graphics.PorterDuff$Mode
        if (v0 == v2) goto L_0022;
        v1.backgroundTintMode = v2; // android.graphics.PorterDuff$Mode
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.setBackgroundTintMode(v0, v2);
        return;
    }

    public void method_40299() {
        v1 = this;
        v2 = v7;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.setElevation(v0, v2);
        return;
    }

    public void method_40300() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getResources -> android.content.res.Resources
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v0, v2);
        v0 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButton.setCompatElevation(v1, v0);
        return;
    }

    public void method_40301() {
        v1 = this;
        v2 = v7;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.setHoveredFocusedTranslationZ(v0, v2);
        return;
    }

    public void method_40302() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getResources -> android.content.res.Resources
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v0, v2);
        v0 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButton.setCompatHoveredFocusedTranslationZ(v1, v0);
        return;
    }

    public void method_40303() {
        v1 = this;
        v2 = v7;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.setPressedTranslationZ(v0, v2);
        return;
    }

    public void method_40304() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getResources -> android.content.res.Resources
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v0, v2);
        v0 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButton.setCompatPressedTranslationZ(v1, v0);
        return;
    }

    public void method_40305() {
        v2 = this;
        v3 = v8;
        if (v3 < 0) goto L_0012;
        v2.customSize = v3; // int
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Custom size must be non-negative";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_40306() {
        v1 = this;
        v2 = v7;
        v0 = v1.expandableWidgetHelper; // com.google.android.material.expandable.ExpandableWidgetHelper
        // virtual: com.google.android.material.expandable.ExpandableWidgetHelper.setExpanded -> boolean
        result = com.google.android.material.expandable.ExpandableWidgetHelper.setExpanded(v0, v2);
        v0 = result;
        return v0;
    }

    public void method_40307() {
        v1 = this;
        v2 = v7;
        v0 = v1.expandableWidgetHelper; // com.google.android.material.expandable.ExpandableWidgetHelper
        com.google.android.material.expandable.ExpandableWidgetHelper.setExpandedComponentIdHint(v0, v2);
        return;
    }

    public void method_40308() {
        v1 = this;
        v2 = v7;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.setHideMotionSpec(v0, v2);
        return;
    }

    public void method_40309() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getContext -> android.content.Context
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getContext(v1);
        v0 = result;
        // static: com.google.android.material.animation.MotionSpec.createFromResource -> com.google.android.material.animation.MotionSpec
        result = com.google.android.material.animation.MotionSpec.createFromResource(v0, v2);
        v0 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButton.setHideMotionSpec(v1, v0);
        return;
    }

    public void method_40310() {
        v1 = this;
        v2 = v7;
        com.google.android.material.internal.VisibilityAwareImageButton.setImageDrawable(v1, v2);
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.updateImageMatrixScale(v0);
        return;
    }

    public void method_40311() {
        v1 = this;
        v2 = v7;
        v0 = v1.imageHelper; // androidx.appcompat.widget.AppCompatImageHelper
        androidx.appcompat.widget.AppCompatImageHelper.setImageResource(v0, v2);
        return;
    }

    public void method_40314() {
        v1 = this;
        v2 = v7;
        // static: android.content.res.ColorStateList.valueOf -> android.content.res.ColorStateList
        result = android.content.res.ColorStateList.valueOf(v2);
        v0 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButton.setRippleColor(v1, v0);
        return;
    }

    public void method_40315() {
        v2 = this;
        v3 = v8;
        v0 = v2.rippleColor; // android.content.res.ColorStateList
        if (v0 == v3) goto L_0026;
        v2.rippleColor = v3; // android.content.res.ColorStateList
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v2);
        v0 = result;
        v1 = v2.rippleColor; // android.content.res.ColorStateList
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.setRippleColor(v0, v1);
        return;
    }

    public void method_40317() {
        v1 = this;
        v2 = v7;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.setShowMotionSpec(v0, v2);
        return;
    }

    public void method_40318() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getContext -> android.content.Context
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getContext(v1);
        v0 = result;
        // static: com.google.android.material.animation.MotionSpec.createFromResource -> com.google.android.material.animation.MotionSpec
        result = com.google.android.material.animation.MotionSpec.createFromResource(v0, v2);
        v0 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButton.setShowMotionSpec(v1, v0);
        return;
    }

    public void method_40319() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        v1.customSize = v0; // int
        v0 = v1.size; // int
        if (v2 == v0) goto L_0020;
        v1.size = v2; // int
        com.google.android.material.floatingactionbutton.FloatingActionButton.requestLayout(v1);
        return;
    }

    public void method_40320() {
        v0 = this;
        v1 = v6;
        com.google.android.material.floatingactionbutton.FloatingActionButton.setBackgroundTintList(v0, v1);
        return;
    }

    public void method_40321() {
        v0 = this;
        v1 = v6;
        com.google.android.material.floatingactionbutton.FloatingActionButton.setBackgroundTintMode(v0, v1);
        return;
    }

    public void method_40322() {
        v1 = this;
        v2 = v7;
        v0 = v1.imageTint; // android.content.res.ColorStateList
        if (v0 == v2) goto L_001a;
        v1.imageTint = v2; // android.content.res.ColorStateList
        com.google.android.material.floatingactionbutton.FloatingActionButton.onApplySupportImageTint(v1);
        return;
    }

    public void method_40323() {
        v1 = this;
        v2 = v7;
        v0 = v1.imageMode; // android.graphics.PorterDuff$Mode
        if (v0 == v2) goto L_001a;
        v1.imageMode = v2; // android.graphics.PorterDuff$Mode
        com.google.android.material.floatingactionbutton.FloatingActionButton.onApplySupportImageTint(v1);
        return;
    }

    public void method_40326() {
        v1 = this;
        v2 = v7;
        v0 = v1.compatPadding; // boolean
        if (v0 == v2) goto L_0022;
        v1.compatPadding = v2; // boolean
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v1);
        v0 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.onCompatShadowChanged(v0);
        return;
    }

    public void method_40327() {
        v1 = this;
        v0 = 0;
        com.google.android.material.floatingactionbutton.FloatingActionButton.show(v1, v0);
        return;
    }

    public void method_40328() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        com.google.android.material.floatingactionbutton.FloatingActionButton.show(v1, v2, v0);
        return;
    }

     void method_40329() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getImpl(v2);
        v0 = result;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButton.wrapOnVisibilityChangedListener -> com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$InternalVisibilityChangedListener
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.wrapOnVisibilityChangedListener(v2, v3);
        v1 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.show(v0, v1, v4);
        return;
    }

}
