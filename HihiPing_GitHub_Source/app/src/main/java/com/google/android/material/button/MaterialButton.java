package com.google.android.material.button;

// Decompiled from: Lcom/google/android/material/button/MaterialButton;
public class MaterialButton extends androidx.appcompat.widget.AppCompatButton {

    // --- Static Fields ---
    public static final int ICON_GRAVITY_START;
    public static final int ICON_GRAVITY_TEXT_START;
    private static java.lang.String LOG_TAG;

    // --- Instance Fields ---
    private android.graphics.drawable.Drawable icon;
    private int iconGravity;
    private int iconLeft;
    private int iconPadding;
    private int iconSize;
    private android.content.res.ColorStateList iconTint;
    private android.graphics.PorterDuff$Mode iconTintMode;
    private final com.google.android.material.button.MaterialButtonHelper materialButtonHelper;

    static {
        v0 = "MaterialButton";
        com.google.android.material.button.MaterialButton.LOG_TAG = v0; // static java.lang.String
        return;
    }

    public void MaterialButton(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.button.MaterialButton(v2, v0); */ com.google.android.material.button.MaterialButton.<init>(v1, v2, v0);
        return;
    }

    public void MaterialButton(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = com.google.android.material.R$attr.materialButtonStyle; // static int
        v1 = /* new com.google.android.material.button.MaterialButton(v2, v3, v0); */ com.google.android.material.button.MaterialButton.<init>(v1, v2, v3, v0);
        return;
    }

    public void MaterialButton(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v7 = /* new androidx.appcompat.widget.AppCompatButton(v8, v9, v10); */ androidx.appcompat.widget.AppCompatButton.<init>(v7, v8, v9, v10);
        v2 = com.google.android.material.R$styleable.MaterialButton; // static int[]
        v4 = com.google.android.material.R$style.Widget_MaterialComponents_Button; // static int
        v6 = 0;
        v5 = new int[v6];
        v0 = v8;
        v1 = v9;
        v3 = v10;
        result = com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(v0, v1, v2, v3, v4, v5); // android.content.res.TypedArray
        v0 = result;
        v1 = com.google.android.material.R$styleable.MaterialButton_iconPadding; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v0, v1, v6);
        v1 = result;
        v7.iconPadding = v1; // int
        v1 = com.google.android.material.R$styleable.MaterialButton_iconTintMode; // static int
        v2 = -1;
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v0, v1, v2);
        v1 = result;
        v2 = android.graphics.PorterDuff$Mode.SRC_IN; // static android.graphics.PorterDuff$Mode
        // static: com.google.android.material.internal.ViewUtils.parseTintMode -> android.graphics.PorterDuff$Mode
        result = com.google.android.material.internal.ViewUtils.parseTintMode(v1, v2);
        v1 = result;
        v7.iconTintMode = v1; // android.graphics.PorterDuff$Mode
        // virtual: com.google.android.material.button.MaterialButton.getContext -> android.content.Context
        result = com.google.android.material.button.MaterialButton.getContext(v7);
        v1 = result;
        v2 = com.google.android.material.R$styleable.MaterialButton_iconTint; // static int
        // static: com.google.android.material.resources.MaterialResources.getColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.resources.MaterialResources.getColorStateList(v1, v0, v2);
        v1 = result;
        v7.iconTint = v1; // android.content.res.ColorStateList
        // virtual: com.google.android.material.button.MaterialButton.getContext -> android.content.Context
        result = com.google.android.material.button.MaterialButton.getContext(v7);
        v1 = result;
        v2 = com.google.android.material.R$styleable.MaterialButton_icon; // static int
        // static: com.google.android.material.resources.MaterialResources.getDrawable -> android.graphics.drawable.Drawable
        result = com.google.android.material.resources.MaterialResources.getDrawable(v1, v0, v2);
        v1 = result;
        v7.icon = v1; // android.graphics.drawable.Drawable
        v1 = com.google.android.material.R$styleable.MaterialButton_iconGravity; // static int
        v2 = 1;
        // virtual: android.content.res.TypedArray.getInteger -> int
        result = android.content.res.TypedArray.getInteger(v0, v1, v2);
        v1 = result;
        v7.iconGravity = v1; // int
        v1 = com.google.android.material.R$styleable.MaterialButton_iconSize; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v0, v1, v6);
        v1 = result;
        v7.iconSize = v1; // int
        v1 = new com.google.android.material.button.MaterialButtonHelper();
        v1 = /* new com.google.android.material.button.MaterialButtonHelper(v7); */ com.google.android.material.button.MaterialButtonHelper.<init>(v1, v7);
        v7.materialButtonHelper = v1; // com.google.android.material.button.MaterialButtonHelper
        com.google.android.material.button.MaterialButtonHelper.loadFromAttributes(v1, v0);
        android.content.res.TypedArray.recycle(v0);
        v1 = v7.iconPadding; // int
        com.google.android.material.button.MaterialButton.setCompoundDrawablePadding(v7, v1);
        com.google.android.material.button.MaterialButton.updateIcon(v7);
        return;
    }

    private boolean isLayoutRTL() {
        v2 = this;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v2);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_0016;
        goto L_0018;
        v1 = 0;
        return v1;
    }

    private boolean isUsingOriginalBackground() {
        v1 = this;
        v0 = v1.materialButtonHelper; // com.google.android.material.button.MaterialButtonHelper
        if (v0 == null) goto L_001e;
        // virtual: com.google.android.material.button.MaterialButtonHelper.isBackgroundOverwritten -> boolean
        result = com.google.android.material.button.MaterialButtonHelper.isBackgroundOverwritten(v0);
        v0 = result;
        if (v0 != null) goto L_001e;
        v0 = 1;
        goto L_0020;
        v0 = 0;
        return v0;
    }

    private void updateIcon() {
        v6 = this;
        v0 = v6.icon; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0078;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v0);
        v0 = result;
        v6.icon = v0; // android.graphics.drawable.Drawable
        v1 = v6.iconTint; // android.content.res.ColorStateList
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v1);
        v0 = v6.iconTintMode; // android.graphics.PorterDuff$Mode
        if (v0 == null) goto L_0034;
        v1 = v6.icon; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(v1, v0);
        v0 = v6.iconSize; // int
        if (v0 == null) goto L_0040;
        goto L_004c;
        v0 = v6.icon; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v0);
        v0 = result;
        v1 = v6.iconSize; // int
        if (v1 == null) goto L_0058;
        goto L_0064;
        v1 = v6.icon; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v1);
        v1 = result;
        v2 = v6.icon; // android.graphics.drawable.Drawable
        v3 = v6.iconLeft; // int
        v4 = 0;
        v5 = v3 + v0;
        android.graphics.drawable.Drawable.setBounds(v2, v3, v4, v5, v1);
        v0 = v6.icon; // android.graphics.drawable.Drawable
        v1 = 0;
        androidx.core.widget.TextViewCompat.setCompoundDrawablesRelative(v6, v0, v1, v1, v1);
        return;
    }

    public void method_38666() {
        v1 = this;
        // virtual: com.google.android.material.button.MaterialButton.getSupportBackgroundTintList -> android.content.res.ColorStateList
        result = com.google.android.material.button.MaterialButton.getSupportBackgroundTintList(v1);
        v0 = result;
        return v0;
    }

    public void method_38667() {
        v1 = this;
        // virtual: com.google.android.material.button.MaterialButton.getSupportBackgroundTintMode -> android.graphics.PorterDuff$Mode
        result = com.google.android.material.button.MaterialButton.getSupportBackgroundTintMode(v1);
        v0 = result;
        return v0;
    }

    public void method_38669() {
        v1 = this;
        // direct: com.google.android.material.button.MaterialButton.isUsingOriginalBackground -> boolean
        result = com.google.android.material.button.MaterialButton.isUsingOriginalBackground(v1);
        v0 = result;
        if (v0 == null) goto L_0020;
        v0 = v1.materialButtonHelper; // com.google.android.material.button.MaterialButtonHelper
        // virtual: com.google.android.material.button.MaterialButtonHelper.getCornerRadius -> int
        result = com.google.android.material.button.MaterialButtonHelper.getCornerRadius(v0);
        v0 = result;
        goto L_0022;
        v0 = 0;
        return v0;
    }

    public void method_38671() {
        v1 = this;
        v0 = v1.icon; // android.graphics.drawable.Drawable
        return v0;
    }

    public void method_38672() {
        v1 = this;
        v0 = v1.iconGravity; // int
        return v0;
    }

    public void method_38673() {
        v1 = this;
        v0 = v1.iconPadding; // int
        return v0;
    }

    public void method_38674() {
        v1 = this;
        v0 = v1.iconSize; // int
        return v0;
    }

    public void method_38675() {
        v1 = this;
        v0 = v1.iconTint; // android.content.res.ColorStateList
        return v0;
    }

    public void method_38676() {
        v1 = this;
        v0 = v1.iconTintMode; // android.graphics.PorterDuff$Mode
        return v0;
    }

    public void method_38682() {
        v1 = this;
        // direct: com.google.android.material.button.MaterialButton.isUsingOriginalBackground -> boolean
        result = com.google.android.material.button.MaterialButton.isUsingOriginalBackground(v1);
        v0 = result;
        if (v0 == null) goto L_0020;
        v0 = v1.materialButtonHelper; // com.google.android.material.button.MaterialButtonHelper
        // virtual: com.google.android.material.button.MaterialButtonHelper.getRippleColor -> android.content.res.ColorStateList
        result = com.google.android.material.button.MaterialButtonHelper.getRippleColor(v0);
        v0 = result;
        goto L_0022;
        v0 = 0;
        return v0;
    }

    public void method_38683() {
        v1 = this;
        // direct: com.google.android.material.button.MaterialButton.isUsingOriginalBackground -> boolean
        result = com.google.android.material.button.MaterialButton.isUsingOriginalBackground(v1);
        v0 = result;
        if (v0 == null) goto L_0020;
        v0 = v1.materialButtonHelper; // com.google.android.material.button.MaterialButtonHelper
        // virtual: com.google.android.material.button.MaterialButtonHelper.getStrokeColor -> android.content.res.ColorStateList
        result = com.google.android.material.button.MaterialButtonHelper.getStrokeColor(v0);
        v0 = result;
        goto L_0022;
        v0 = 0;
        return v0;
    }

    public void method_38684() {
        v1 = this;
        // direct: com.google.android.material.button.MaterialButton.isUsingOriginalBackground -> boolean
        result = com.google.android.material.button.MaterialButton.isUsingOriginalBackground(v1);
        v0 = result;
        if (v0 == null) goto L_0020;
        v0 = v1.materialButtonHelper; // com.google.android.material.button.MaterialButtonHelper
        // virtual: com.google.android.material.button.MaterialButtonHelper.getStrokeWidth -> int
        result = com.google.android.material.button.MaterialButtonHelper.getStrokeWidth(v0);
        v0 = result;
        goto L_0022;
        v0 = 0;
        return v0;
    }

    public void method_38685() {
        v1 = this;
        // direct: com.google.android.material.button.MaterialButton.isUsingOriginalBackground -> boolean
        result = com.google.android.material.button.MaterialButton.isUsingOriginalBackground(v1);
        v0 = result;
        if (v0 == null) goto L_001e;
        v0 = v1.materialButtonHelper; // com.google.android.material.button.MaterialButtonHelper
        // virtual: com.google.android.material.button.MaterialButtonHelper.getSupportBackgroundTintList -> android.content.res.ColorStateList
        result = com.google.android.material.button.MaterialButtonHelper.getSupportBackgroundTintList(v0);
        v0 = result;
        return v0;
        // super: androidx.appcompat.widget.AppCompatButton.getSupportBackgroundTintList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.AppCompatButton.getSupportBackgroundTintList(v1);
        v0 = result;
        return v0;
    }

    public void method_38686() {
        v1 = this;
        // direct: com.google.android.material.button.MaterialButton.isUsingOriginalBackground -> boolean
        result = com.google.android.material.button.MaterialButton.isUsingOriginalBackground(v1);
        v0 = result;
        if (v0 == null) goto L_001e;
        v0 = v1.materialButtonHelper; // com.google.android.material.button.MaterialButtonHelper
        // virtual: com.google.android.material.button.MaterialButtonHelper.getSupportBackgroundTintMode -> android.graphics.PorterDuff$Mode
        result = com.google.android.material.button.MaterialButtonHelper.getSupportBackgroundTintMode(v0);
        v0 = result;
        return v0;
        // super: androidx.appcompat.widget.AppCompatButton.getSupportBackgroundTintMode -> android.graphics.PorterDuff$Mode
        result = androidx.appcompat.widget.AppCompatButton.getSupportBackgroundTintMode(v1);
        v0 = result;
        return v0;
    }

    protected void method_38691() {
        v2 = this;
        v3 = v8;
        androidx.appcompat.widget.AppCompatButton.onDraw(v2, v3);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 >= v1) goto L_0030;
        // direct: com.google.android.material.button.MaterialButton.isUsingOriginalBackground -> boolean
        result = com.google.android.material.button.MaterialButton.isUsingOriginalBackground(v2);
        v0 = result;
        if (v0 == null) goto L_0030;
        v0 = v2.materialButtonHelper; // com.google.android.material.button.MaterialButtonHelper
        com.google.android.material.button.MaterialButtonHelper.drawStroke(v0, v3);
        return;
    }

    protected void method_38692() {
        v3 = this;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v7 = v16;
        v8 = v17;
        androidx.appcompat.widget.AppCompatButton.onLayout(v3, v4, v5, v6, v7, v8);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 != v1) goto L_0040;
        v0 = v3.materialButtonHelper; // com.google.android.material.button.MaterialButtonHelper
        if (v0 == null) goto L_0040;
        v1 = v8 - v6;
        v2 = v7 - v5;
        com.google.android.material.button.MaterialButtonHelper.updateMaskBounds(v0, v1, v2);
        return;
    }

    protected void method_38693() {
        v6 = this;
        v7 = v13;
        v8 = v14;
        androidx.appcompat.widget.AppCompatButton.onMeasure(v6, v7, v8);
        v0 = v6.icon; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_00aa;
        v0 = v6.iconGravity; // int
        v1 = 2;
        if (v0 == v1) goto L_0028;
        goto L_00aa;
        // virtual: com.google.android.material.button.MaterialButton.getPaint -> android.text.TextPaint
        result = com.google.android.material.button.MaterialButton.getPaint(v6);
        v0 = result;
        // virtual: com.google.android.material.button.MaterialButton.getText -> java.lang.CharSequence
        result = com.google.android.material.button.MaterialButton.getText(v6);
        v2 = result;
        // interface: java.lang.CharSequence.toString -> java.lang.String
        result = java.lang.CharSequence.toString(v2);
        v2 = result;
        // virtual: android.graphics.Paint.measureText -> float
        result = android.graphics.Paint.measureText(v0, v2);
        v2 = result;
        v2 = (int) v2;
        v3 = v6.iconSize; // int
        if (v3 != null) goto L_005e;
        v3 = v6.icon; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v3);
        v3 = result;
        // virtual: com.google.android.material.button.MaterialButton.getMeasuredWidth -> int
        result = com.google.android.material.button.MaterialButton.getMeasuredWidth(v6);
        v4 = result;
        v4 -= v2;
        // static: androidx.core.view.ViewCompat.getPaddingEnd -> int
        result = androidx.core.view.ViewCompat.getPaddingEnd(v6);
        v5 = result;
        v4 -= v5;
        v4 -= v3;
        v5 = v6.iconPadding; // int
        v4 -= v5;
        // static: androidx.core.view.ViewCompat.getPaddingStart -> int
        result = androidx.core.view.ViewCompat.getPaddingStart(v6);
        v5 = result;
        v4 -= v5;
        v4 /= v1;
        // direct: com.google.android.material.button.MaterialButton.isLayoutRTL -> boolean
        result = com.google.android.material.button.MaterialButton.isLayoutRTL(v6);
        v1 = result;
        if (v1 == null) goto L_0096;
        v4 = -v4;
        v1 = v6.iconLeft; // int
        if (v1 == v4) goto L_00a8;
        v6.iconLeft = v4; // int
        com.google.android.material.button.MaterialButton.updateIcon(v6);
        return;
        return;
    }

    public void method_38694() {
        v0 = this;
        v1 = v6;
        com.google.android.material.button.MaterialButton.setBackgroundDrawable(v0, v1);
        return;
    }

    public void method_38695() {
        v1 = this;
        v2 = v7;
        // direct: com.google.android.material.button.MaterialButton.isUsingOriginalBackground -> boolean
        result = com.google.android.material.button.MaterialButton.isUsingOriginalBackground(v1);
        v0 = result;
        if (v0 == null) goto L_0022;
        v0 = v1.materialButtonHelper; // com.google.android.material.button.MaterialButtonHelper
        com.google.android.material.button.MaterialButtonHelper.setBackgroundColor(v0, v2);
        goto L_0028;
        androidx.appcompat.widget.AppCompatButton.setBackgroundColor(v1, v2);
        return;
    }

    public void method_38696() {
        v2 = this;
        v3 = v8;
        // direct: com.google.android.material.button.MaterialButton.isUsingOriginalBackground -> boolean
        result = com.google.android.material.button.MaterialButton.isUsingOriginalBackground(v2);
        v0 = result;
        if (v0 == null) goto L_0060;
        // virtual: com.google.android.material.button.MaterialButton.getBackground -> android.graphics.drawable.Drawable
        result = com.google.android.material.button.MaterialButton.getBackground(v2);
        v0 = result;
        if (v3 == v0) goto L_0046;
        v0 = "MaterialButton";
        v1 = "Setting a custom background is not supported.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v0, v1);
        v0 = v2.materialButtonHelper; // com.google.android.material.button.MaterialButtonHelper
        com.google.android.material.button.MaterialButtonHelper.setBackgroundOverwritten(v0);
        androidx.appcompat.widget.AppCompatButton.setBackgroundDrawable(v2, v3);
        goto L_0066;
        // virtual: com.google.android.material.button.MaterialButton.getBackground -> android.graphics.drawable.Drawable
        result = com.google.android.material.button.MaterialButton.getBackground(v2);
        v0 = result;
        // virtual: android.graphics.drawable.Drawable.getState -> int[]
        result = android.graphics.drawable.Drawable.getState(v3);
        v1 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v1);
        goto L_0066;
        androidx.appcompat.widget.AppCompatButton.setBackgroundDrawable(v2, v3);
        return;
    }

    public void method_38697() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        if (v3 == null) goto L_001e;
        // virtual: com.google.android.material.button.MaterialButton.getContext -> android.content.Context
        result = com.google.android.material.button.MaterialButton.getContext(v2);
        v1 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v1, v3);
        v0 = result;
        com.google.android.material.button.MaterialButton.setBackgroundDrawable(v2, v0);
        return;
    }

    public void method_38698() {
        v0 = this;
        v1 = v6;
        com.google.android.material.button.MaterialButton.setSupportBackgroundTintList(v0, v1);
        return;
    }

    public void method_38699() {
        v0 = this;
        v1 = v6;
        com.google.android.material.button.MaterialButton.setSupportBackgroundTintMode(v0, v1);
        return;
    }

    public void method_38701() {
        v1 = this;
        v2 = v7;
        // direct: com.google.android.material.button.MaterialButton.isUsingOriginalBackground -> boolean
        result = com.google.android.material.button.MaterialButton.isUsingOriginalBackground(v1);
        v0 = result;
        if (v0 == null) goto L_001e;
        v0 = v1.materialButtonHelper; // com.google.android.material.button.MaterialButtonHelper
        com.google.android.material.button.MaterialButtonHelper.setCornerRadius(v0, v2);
        return;
    }

    public void method_38702() {
        v1 = this;
        v2 = v7;
        // direct: com.google.android.material.button.MaterialButton.isUsingOriginalBackground -> boolean
        result = com.google.android.material.button.MaterialButton.isUsingOriginalBackground(v1);
        v0 = result;
        if (v0 == null) goto L_002a;
        // virtual: com.google.android.material.button.MaterialButton.getResources -> android.content.res.Resources
        result = com.google.android.material.button.MaterialButton.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v0, v2);
        v0 = result;
        com.google.android.material.button.MaterialButton.setCornerRadius(v1, v0);
        return;
    }

    public void method_38703() {
        v1 = this;
        v2 = v7;
        v0 = v1.icon; // android.graphics.drawable.Drawable
        if (v0 == v2) goto L_001a;
        v1.icon = v2; // android.graphics.drawable.Drawable
        com.google.android.material.button.MaterialButton.updateIcon(v1);
        return;
    }

    public void method_38704() {
        v0 = this;
        v1 = v6;
        v0.iconGravity = v1; // int
        return;
    }

    public void method_38705() {
        v1 = this;
        v2 = v7;
        v0 = v1.iconPadding; // int
        if (v0 == v2) goto L_001a;
        v1.iconPadding = v2; // int
        com.google.android.material.button.MaterialButton.setCompoundDrawablePadding(v1, v2);
        return;
    }

    public void method_38706() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        if (v3 == null) goto L_001e;
        // virtual: com.google.android.material.button.MaterialButton.getContext -> android.content.Context
        result = com.google.android.material.button.MaterialButton.getContext(v2);
        v1 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v1, v3);
        v0 = result;
        com.google.android.material.button.MaterialButton.setIcon(v2, v0);
        return;
    }

    public void method_38707() {
        v2 = this;
        v3 = v8;
        if (v3 < 0) goto L_0020;
        v0 = v2.iconSize; // int
        if (v0 == v3) goto L_001e;
        v2.iconSize = v3; // int
        com.google.android.material.button.MaterialButton.updateIcon(v2);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "iconSize cannot be less than 0";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_38708() {
        v1 = this;
        v2 = v7;
        v0 = v1.iconTint; // android.content.res.ColorStateList
        if (v0 == v2) goto L_001a;
        v1.iconTint = v2; // android.content.res.ColorStateList
        com.google.android.material.button.MaterialButton.updateIcon(v1);
        return;
    }

    public void method_38709() {
        v1 = this;
        v2 = v7;
        v0 = v1.iconTintMode; // android.graphics.PorterDuff$Mode
        if (v0 == v2) goto L_001a;
        v1.iconTintMode = v2; // android.graphics.PorterDuff$Mode
        com.google.android.material.button.MaterialButton.updateIcon(v1);
        return;
    }

    public void method_38710() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.button.MaterialButton.getContext -> android.content.Context
        result = com.google.android.material.button.MaterialButton.getContext(v1);
        v0 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.content.res.AppCompatResources.getColorStateList(v0, v2);
        v0 = result;
        com.google.android.material.button.MaterialButton.setIconTint(v1, v0);
        return;
    }

     void method_38711() {
        v0 = this;
        v1 = v6;
        androidx.appcompat.widget.AppCompatButton.setBackgroundDrawable(v0, v1);
        return;
    }

    public void method_38712() {
        v1 = this;
        v2 = v7;
        // direct: com.google.android.material.button.MaterialButton.isUsingOriginalBackground -> boolean
        result = com.google.android.material.button.MaterialButton.isUsingOriginalBackground(v1);
        v0 = result;
        if (v0 == null) goto L_001e;
        v0 = v1.materialButtonHelper; // com.google.android.material.button.MaterialButtonHelper
        com.google.android.material.button.MaterialButtonHelper.setRippleColor(v0, v2);
        return;
    }

    public void method_38713() {
        v1 = this;
        v2 = v7;
        // direct: com.google.android.material.button.MaterialButton.isUsingOriginalBackground -> boolean
        result = com.google.android.material.button.MaterialButton.isUsingOriginalBackground(v1);
        v0 = result;
        if (v0 == null) goto L_002a;
        // virtual: com.google.android.material.button.MaterialButton.getContext -> android.content.Context
        result = com.google.android.material.button.MaterialButton.getContext(v1);
        v0 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.content.res.AppCompatResources.getColorStateList(v0, v2);
        v0 = result;
        com.google.android.material.button.MaterialButton.setRippleColor(v1, v0);
        return;
    }

    public void method_38714() {
        v1 = this;
        v2 = v7;
        // direct: com.google.android.material.button.MaterialButton.isUsingOriginalBackground -> boolean
        result = com.google.android.material.button.MaterialButton.isUsingOriginalBackground(v1);
        v0 = result;
        if (v0 == null) goto L_001e;
        v0 = v1.materialButtonHelper; // com.google.android.material.button.MaterialButtonHelper
        com.google.android.material.button.MaterialButtonHelper.setStrokeColor(v0, v2);
        return;
    }

    public void method_38715() {
        v1 = this;
        v2 = v7;
        // direct: com.google.android.material.button.MaterialButton.isUsingOriginalBackground -> boolean
        result = com.google.android.material.button.MaterialButton.isUsingOriginalBackground(v1);
        v0 = result;
        if (v0 == null) goto L_002a;
        // virtual: com.google.android.material.button.MaterialButton.getContext -> android.content.Context
        result = com.google.android.material.button.MaterialButton.getContext(v1);
        v0 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.content.res.AppCompatResources.getColorStateList(v0, v2);
        v0 = result;
        com.google.android.material.button.MaterialButton.setStrokeColor(v1, v0);
        return;
    }

    public void method_38716() {
        v1 = this;
        v2 = v7;
        // direct: com.google.android.material.button.MaterialButton.isUsingOriginalBackground -> boolean
        result = com.google.android.material.button.MaterialButton.isUsingOriginalBackground(v1);
        v0 = result;
        if (v0 == null) goto L_001e;
        v0 = v1.materialButtonHelper; // com.google.android.material.button.MaterialButtonHelper
        com.google.android.material.button.MaterialButtonHelper.setStrokeWidth(v0, v2);
        return;
    }

    public void method_38717() {
        v1 = this;
        v2 = v7;
        // direct: com.google.android.material.button.MaterialButton.isUsingOriginalBackground -> boolean
        result = com.google.android.material.button.MaterialButton.isUsingOriginalBackground(v1);
        v0 = result;
        if (v0 == null) goto L_002a;
        // virtual: com.google.android.material.button.MaterialButton.getResources -> android.content.res.Resources
        result = com.google.android.material.button.MaterialButton.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v0, v2);
        v0 = result;
        com.google.android.material.button.MaterialButton.setStrokeWidth(v1, v0);
        return;
    }

    public void method_38718() {
        v1 = this;
        v2 = v7;
        // direct: com.google.android.material.button.MaterialButton.isUsingOriginalBackground -> boolean
        result = com.google.android.material.button.MaterialButton.isUsingOriginalBackground(v1);
        v0 = result;
        if (v0 == null) goto L_0022;
        v0 = v1.materialButtonHelper; // com.google.android.material.button.MaterialButtonHelper
        com.google.android.material.button.MaterialButtonHelper.setSupportBackgroundTintList(v0, v2);
        goto L_0030;
        v0 = v1.materialButtonHelper; // com.google.android.material.button.MaterialButtonHelper
        if (v0 == null) goto L_0030;
        androidx.appcompat.widget.AppCompatButton.setSupportBackgroundTintList(v1, v2);
        return;
    }

    public void method_38719() {
        v1 = this;
        v2 = v7;
        // direct: com.google.android.material.button.MaterialButton.isUsingOriginalBackground -> boolean
        result = com.google.android.material.button.MaterialButton.isUsingOriginalBackground(v1);
        v0 = result;
        if (v0 == null) goto L_0022;
        v0 = v1.materialButtonHelper; // com.google.android.material.button.MaterialButtonHelper
        com.google.android.material.button.MaterialButtonHelper.setSupportBackgroundTintMode(v0, v2);
        goto L_0030;
        v0 = v1.materialButtonHelper; // com.google.android.material.button.MaterialButtonHelper
        if (v0 == null) goto L_0030;
        androidx.appcompat.widget.AppCompatButton.setSupportBackgroundTintMode(v1, v2);
        return;
    }

}
