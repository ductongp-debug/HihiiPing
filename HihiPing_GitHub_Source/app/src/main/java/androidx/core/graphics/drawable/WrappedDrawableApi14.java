package androidx.core.graphics.drawable;

// Decompiled from: Landroidx/core/graphics/drawable/WrappedDrawableApi14;
 class WrappedDrawableApi14 extends android.graphics.drawable.Drawable implements android.graphics.drawable.Drawable$Callback, androidx.core.graphics.drawable.WrappedDrawable, androidx.core.graphics.drawable.TintAwareDrawable {

    // --- Static Fields ---
    static final android.graphics.PorterDuff$Mode DEFAULT_TINT_MODE;

    // --- Instance Fields ---
    private boolean mColorFilterSet;
    private int mCurrentColor;
    private android.graphics.PorterDuff$Mode mCurrentMode;
     android.graphics.drawable.Drawable mDrawable;
    private boolean mMutated;
     androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState mState;

    static {
        v0 = android.graphics.PorterDuff$Mode.SRC_IN; // static android.graphics.PorterDuff$Mode
        androidx.core.graphics.drawable.WrappedDrawableApi14.DEFAULT_TINT_MODE = v0; // static android.graphics.PorterDuff$Mode
        return;
    }

     void WrappedDrawableApi14(android.graphics.drawable.Drawable p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new android.graphics.drawable.Drawable(); */ android.graphics.drawable.Drawable.<init>(v1);
        // virtual: androidx.core.graphics.drawable.WrappedDrawableApi14.mutateConstantState -> androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState
        result = androidx.core.graphics.drawable.WrappedDrawableApi14.mutateConstantState(v1);
        v0 = result;
        v1.mState = v0; // androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState
        androidx.core.graphics.drawable.WrappedDrawableApi14.setWrappedDrawable(v1, v2);
        return;
    }

     void WrappedDrawableApi14(androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState p0, android.content.res.Resources p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new android.graphics.drawable.Drawable(); */ android.graphics.drawable.Drawable.<init>(v0);
        v0.mState = v1; // androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState
        androidx.core.graphics.drawable.WrappedDrawableApi14.updateLocalState(v0, v2);
        return;
    }

    private void updateLocalState(android.content.res.Resources p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mState; // androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState
        if (v0 == null) goto L_002e;
        v0 = v0.mDrawableState; // android.graphics.drawable.Drawable$ConstantState
        if (v0 == null) goto L_002e;
        v0 = v1.mState; // androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState
        v0 = v0.mDrawableState; // android.graphics.drawable.Drawable$ConstantState
        // virtual: android.graphics.drawable.Drawable$ConstantState.newDrawable -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable$ConstantState.newDrawable(v0, v2);
        v0 = result;
        androidx.core.graphics.drawable.WrappedDrawableApi14.setWrappedDrawable(v1, v0);
        return;
    }

    private boolean updateTint(int[] p0) {
        v5 = this;
        v6 = p0;
        // virtual: androidx.core.graphics.drawable.WrappedDrawableApi14.isCompatTintEnabled -> boolean
        result = androidx.core.graphics.drawable.WrappedDrawableApi14.isCompatTintEnabled(v5);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0018;
        return v1;
        v0 = v5.mState; // androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState
        v0 = v0.mTint; // android.content.res.ColorStateList
        v2 = v5.mState; // androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState
        v2 = v2.mTintMode; // android.graphics.PorterDuff$Mode
        if (v0 == null) goto L_0072;
        if (v2 == null) goto L_0072;
        // virtual: android.content.res.ColorStateList.getDefaultColor -> int
        result = android.content.res.ColorStateList.getDefaultColor(v0);
        v3 = result;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v0, v6, v3);
        v3 = result;
        v4 = v5.mColorFilterSet; // boolean
        if (v4 == null) goto L_005c;
        v4 = v5.mCurrentColor; // int
        if (v3 != v4) goto L_005c;
        v4 = v5.mCurrentMode; // android.graphics.PorterDuff$Mode
        if (v2 == v4) goto L_005a;
        goto L_005c;
        goto L_007c;
        androidx.core.graphics.drawable.WrappedDrawableApi14.setColorFilter(v5, v3, v2);
        v5.mCurrentColor = v3; // int
        v5.mCurrentMode = v2; // android.graphics.PorterDuff$Mode
        v1 = 1;
        v5.mColorFilterSet = v1; // boolean
        return v1;
        v5.mColorFilterSet = v1; // boolean
        androidx.core.graphics.drawable.WrappedDrawableApi14.clearColorFilter(v5);
        return v1;
    }

    public void setItemBackground(android.graphics.drawable.Drawable p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v0, v2);
        return;
    }

    public void setItemBackgroundResource(int p0) {
        v2 = this;
        // super: android.graphics.drawable.Drawable.getChangingConfigurations -> int
        result = android.graphics.drawable.Drawable.getChangingConfigurations(v2);
        v0 = result;
        v1 = v2.mState; // androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState
        if (v1 == null) goto L_001e;
        // virtual: androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState.getChangingConfigurations -> int
        result = androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState.getChangingConfigurations(v1);
        v1 = result;
        goto L_0020;
        v1 = 0;
        v0 |= v1;
        v1 = v2.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getChangingConfigurations -> int
        result = android.graphics.drawable.Drawable.getChangingConfigurations(v1);
        v1 = result;
        v0 |= v1;
        return v0;
    }

    public void setItemHorizontalPadding(int p0) {
        v2 = this;
        v0 = v2.mState; // androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState
        if (v0 == null) goto L_002e;
        // virtual: androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState.canConstantState -> boolean
        result = androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState.canConstantState(v0);
        v0 = result;
        if (v0 == null) goto L_002e;
        v0 = v2.mState; // androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState
        // virtual: androidx.core.graphics.drawable.WrappedDrawableApi14.getChangingConfigurations -> int
        result = androidx.core.graphics.drawable.WrappedDrawableApi14.getChangingConfigurations(v2);
        v1 = result;
        v0.mChangingConfigurations = v1; // int
        v0 = v2.mState; // androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState
        return v0;
        v0 = 0;
        return v0;
    }

    public void setItemHorizontalPaddingResource(int p0) {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getCurrent -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.getCurrent(v0);
        v0 = result;
        return v0;
    }

    public void setItemIconPadding(int p0) {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v0);
        v0 = result;
        return v0;
    }

    public void setItemIconPaddingResource(int p0) {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v0);
        v0 = result;
        return v0;
    }

    public void setItemIconTintList(android.content.res.ColorStateList p0) {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getMinimumHeight -> int
        result = android.graphics.drawable.Drawable.getMinimumHeight(v0);
        v0 = result;
        return v0;
    }

    public void setItemTextAppearance(int p0) {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getMinimumWidth -> int
        result = android.graphics.drawable.Drawable.getMinimumWidth(v0);
        v0 = result;
        return v0;
    }

    public void setItemTextColor(android.content.res.ColorStateList p0) {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getOpacity -> int
        result = android.graphics.drawable.Drawable.getOpacity(v0);
        v0 = result;
        return v0;
    }

    public void setNavigationItemSelectedListener(com.google.android.material.navigation.NavigationView$OnNavigationItemSelectedListener p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getPadding -> boolean
        result = android.graphics.drawable.Drawable.getPadding(v0, v2);
        v0 = result;
        return v0;
    }

    public void WrappedDrawableApi14() {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getState -> int[]
        result = android.graphics.drawable.Drawable.getState(v0);
        v0 = result;
        return v0;
    }

    public android.content.res.ColorStateList getColorStateList(android.content.Context p0, android.content.res.TypedArray p1, int p2) {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getTransparentRegion -> android.graphics.Region
        result = android.graphics.drawable.Drawable.getTransparentRegion(v0);
        v0 = result;
        return v0;
    }

    public final android.graphics.drawable.Drawable getDrawable(android.content.Context p0, android.content.res.TypedArray p1, int p2) {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        return v0;
    }

    public int getIndexWithValue(android.content.res.TypedArray p0, int p1, int p2) {
        v0 = this;
        v1 = p0;
        androidx.core.graphics.drawable.WrappedDrawableApi14.invalidateSelf(v0);
        return;
    }

    public void WrappedDrawableApi14(com.google.android.material.resources.TextAppearance p0, android.text.TextPaint p1, androidx.core.content.res.ResourcesCompat$FontCallback p2) {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.isAutoMirrored -> boolean
        result = android.graphics.drawable.Drawable.isAutoMirrored(v0);
        v0 = result;
        return v0;
    }

    protected void onFontRetrievalFailed(int p0) {
        v1 = this;
        v0 = 1;
        return v0;
    }

    public void onFontRetrieved(android.graphics.Typeface p0) {
        v2 = this;
        // virtual: androidx.core.graphics.drawable.WrappedDrawableApi14.isCompatTintEnabled -> boolean
        result = androidx.core.graphics.drawable.WrappedDrawableApi14.isCompatTintEnabled(v2);
        v0 = result;
        if (v0 == null) goto L_001e;
        v0 = v2.mState; // androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState
        if (v0 == null) goto L_001e;
        v0 = v0.mTint; // android.content.res.ColorStateList
        goto L_0020;
        v0 = 0;
        if (v0 == null) goto L_0030;
        // virtual: android.content.res.ColorStateList.isStateful -> boolean
        result = android.content.res.ColorStateList.isStateful(v0);
        v1 = result;
        if (v1 != null) goto L_0040;
        v1 = v2.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v1);
        v1 = result;
        if (v1 == null) goto L_0044;
        v1 = 1;
        goto L_0046;
        v1 = 0;
        return v1;
    }

    static {
        v1 = v5;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.jumpToCurrentState(v0);
        return;
    }

    public void WrappedDrawableApi14(android.content.Context p0, int p1) {
        v2 = this;
        v0 = v2.mMutated; // boolean
        if (v0 != null) goto L_0058;
        // super: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v2);
        v0 = result;
        if (v0 != v2) goto L_0058;
        // virtual: androidx.core.graphics.drawable.WrappedDrawableApi14.mutateConstantState -> androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState
        result = androidx.core.graphics.drawable.WrappedDrawableApi14.mutateConstantState(v2);
        v0 = result;
        v2.mState = v0; // androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState
        v0 = v2.mDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0032;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v0);
        v0 = v2.mState; // androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState
        if (v0 == null) goto L_0052;
        v1 = v2.mDrawable; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_004c;
        // virtual: android.graphics.drawable.Drawable.getConstantState -> android.graphics.drawable.Drawable$ConstantState
        result = android.graphics.drawable.Drawable.getConstantState(v1);
        v1 = result;
        goto L_004e;
        v1 = 0;
        v0.mDrawableState = v1; // android.graphics.drawable.Drawable$ConstantState
        v0 = 1;
        v2.mMutated = v0; // boolean
        return v2;
    }

     android.graphics.Typeface access$002(com.google.android.material.resources.TextAppearance p0, android.graphics.Typeface p1) {
        v3 = this;
        v0 = new androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperStateBase();
        v1 = v3.mState; // androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState
        v2 = 0;
        v0 = /* new androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperStateBase(v1, v2); */ androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperStateBase.<init>(v0, v1, v2);
        return v0;
    }

    protected boolean access$102(com.google.android.material.resources.TextAppearance p0, boolean p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0016;
        android.graphics.drawable.Drawable.setBounds(v0, v2);
        return;
    }

    protected void access$200(com.google.android.material.resources.TextAppearance p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setLevel -> boolean
        result = android.graphics.drawable.Drawable.setLevel(v0, v2);
        v0 = result;
        return v0;
    }

    public void createFallbackTypeface() {
        v0 = this;
        v1 = v9;
        v2 = v10;
        v3 = v0;
        androidx.core.graphics.drawable.WrappedDrawableApi14.scheduleSelf(v0, v2, v3, v4);
        return;
    }

    public void getFontAsync(android.content.Context p0, android.text.TextPaint p1, androidx.core.content.res.ResourcesCompat$FontCallback p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setAlpha(v0, v2);
        return;
    }

    public void updateDrawState(android.content.Context p0, android.text.TextPaint p1, androidx.core.content.res.ResourcesCompat$FontCallback p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setAutoMirrored(v0, v2);
        return;
    }

    public void updateTextPaintMeasureState(android.text.TextPaint p0, android.graphics.Typeface p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setChangingConfigurations(v0, v2);
        return;
    }

    public void setShouldLoadFontSynchronously(boolean p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setColorFilter(v0, v2);
        return;
    }

    public boolean shouldLoadFontSynchronously() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setDither(v0, v2);
        return;
    }

    static {
        v1 = v6;
        v2 = v7;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setFilterBitmap(v0, v2);
        return;
    }

    public android.content.res.ColorStateList convertToRippleDrawableColor(android.content.res.ColorStateList p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v3);
        v0 = result;
        // direct: androidx.core.graphics.drawable.WrappedDrawableApi14.updateTint -> boolean
        result = androidx.core.graphics.drawable.WrappedDrawableApi14.updateTint(v2, v3);
        v1 = result;
        if (v1 != null) goto L_002a;
        if (v0 == null) goto L_0026;
        goto L_002a;
        v1 = 0;
        goto L_002c;
        v1 = 1;
        v0 = v1;
        return v0;
    }

    public int doubleAlpha(int p0) {
        v1 = this;
        v2 = p0;
        // static: android.content.res.ColorStateList.valueOf -> android.content.res.ColorStateList
        result = android.content.res.ColorStateList.valueOf(v2);
        v0 = result;
        androidx.core.graphics.drawable.WrappedDrawableApi14.setTintList(v1, v0);
        return;
    }

    public int getColorForState(android.content.res.ColorStateList p0, int[] p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mState; // androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState
        v0.mTint = v2; // android.content.res.ColorStateList
        // virtual: androidx.core.graphics.drawable.WrappedDrawableApi14.getState -> int[]
        result = androidx.core.graphics.drawable.WrappedDrawableApi14.getState(v1);
        v0 = result;
        // direct: androidx.core.graphics.drawable.WrappedDrawableApi14.updateTint -> boolean
        result = androidx.core.graphics.drawable.WrappedDrawableApi14.updateTint(v1, v0);
        return;
    }

    static {
        v1 = v6;
        v2 = v7;
        v0 = v1.mState; // androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState
        v0.mTintMode = v2; // android.graphics.PorterDuff$Mode
        // virtual: androidx.core.graphics.drawable.WrappedDrawableApi14.getState -> int[]
        result = androidx.core.graphics.drawable.WrappedDrawableApi14.getState(v1);
        v0 = result;
        // direct: androidx.core.graphics.drawable.WrappedDrawableApi14.updateTint -> boolean
        result = androidx.core.graphics.drawable.WrappedDrawableApi14.updateTint(v1, v0);
        return;
    }

    public void WrappedDrawableApi14(android.content.Context p0, android.graphics.drawable.Drawable p1, float p2, float p3, float p4) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        // super: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v1, v2, v3);
        v0 = result;
        if (v0 != null) goto L_002e;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v0, v2, v3);
        v0 = result;
        if (v0 == null) goto L_002a;
        goto L_002e;
        v0 = 0;
        goto L_0030;
        v0 = 1;
        return v0;
    }

    public final void buildComponents(android.graphics.Rect p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0018;
        v1 = 0;
        android.graphics.drawable.Drawable.setCallback(v0, v1);
        v2.mDrawable = v3; // android.graphics.drawable.Drawable
        if (v3 == null) goto L_0074;
        android.graphics.drawable.Drawable.setCallback(v3, v2);
        // virtual: android.graphics.drawable.Drawable.isVisible -> boolean
        result = android.graphics.drawable.Drawable.isVisible(v3);
        v0 = result;
        v1 = 1;
        // virtual: androidx.core.graphics.drawable.WrappedDrawableApi14.setVisible -> boolean
        result = androidx.core.graphics.drawable.WrappedDrawableApi14.setVisible(v2, v0, v1);
        // virtual: android.graphics.drawable.Drawable.getState -> int[]
        result = android.graphics.drawable.Drawable.getState(v3);
        v0 = result;
        // virtual: androidx.core.graphics.drawable.WrappedDrawableApi14.setState -> boolean
        result = androidx.core.graphics.drawable.WrappedDrawableApi14.setState(v2, v0);
        // virtual: android.graphics.drawable.Drawable.getLevel -> int
        result = android.graphics.drawable.Drawable.getLevel(v3);
        v0 = result;
        // virtual: androidx.core.graphics.drawable.WrappedDrawableApi14.setLevel -> boolean
        result = androidx.core.graphics.drawable.WrappedDrawableApi14.setLevel(v2, v0);
        // virtual: android.graphics.drawable.Drawable.getBounds -> android.graphics.Rect
        result = android.graphics.drawable.Drawable.getBounds(v3);
        v0 = result;
        androidx.core.graphics.drawable.WrappedDrawableApi14.setBounds(v2, v0);
        v0 = v2.mState; // androidx.core.graphics.drawable.WrappedDrawableApi14$DrawableWrapperState
        if (v0 == null) goto L_0074;
        // virtual: android.graphics.drawable.Drawable.getConstantState -> android.graphics.drawable.Drawable$ConstantState
        result = android.graphics.drawable.Drawable.getConstantState(v3);
        v1 = result;
        v0.mDrawableState = v1; // android.graphics.drawable.Drawable$ConstantState
        androidx.core.graphics.drawable.WrappedDrawableApi14.invalidateSelf(v2);
        return;
    }

    public void buildShadowCorners() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.core.graphics.drawable.WrappedDrawableApi14.unscheduleSelf(v0, v2);
        return;
    }

}
