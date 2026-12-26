package com.google.android.material.bottomnavigation;

// Decompiled from: Lcom/google/android/material/bottomnavigation/BottomNavigationItemView;
public class BottomNavigationItemView extends android.widget.FrameLayout implements androidx.appcompat.view.menu.MenuView$ItemView {

    // --- Static Fields ---
    private static final int[] CHECKED_STATE_SET;
    public static final int INVALID_ITEM_POSITION;

    // --- Instance Fields ---
    private final int defaultMargin;
    private android.widget.ImageView icon;
    private android.content.res.ColorStateList iconTint;
    private boolean isShifting;
    private androidx.appcompat.view.menu.MenuItemImpl itemData;
    private int itemPosition;
    private int labelVisibilityMode;
    private final android.widget.TextView largeLabel;
    private float scaleDownFactor;
    private float scaleUpFactor;
    private float shiftAmount;
    private final android.widget.TextView smallLabel;

    static {
        v0 = 1;
        v0 = new int[v0];
        v1 = 0;
        v2 = 16842912;
        v0[v0] = v2;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.CHECKED_STATE_SET = v0; // static int[]
        return;
    }

    public void BottomNavigationItemView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.bottomnavigation.BottomNavigationItemView(v2, v0); */ com.google.android.material.bottomnavigation.BottomNavigationItemView.<init>(v1, v2, v0);
        return;
    }

    public void BottomNavigationItemView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new com.google.android.material.bottomnavigation.BottomNavigationItemView(v2, v3, v0); */ com.google.android.material.bottomnavigation.BottomNavigationItemView.<init>(v1, v2, v3, v0);
        return;
    }

    public void BottomNavigationItemView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v5 = /* new android.widget.FrameLayout(v6, v7, v8); */ android.widget.FrameLayout.<init>(v5, v6, v7, v8);
        v0 = -1;
        v5.itemPosition = v0; // int
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationItemView.getResources -> android.content.res.Resources
        result = com.google.android.material.bottomnavigation.BottomNavigationItemView.getResources(v5);
        v0 = result;
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v6);
        v1 = result;
        v2 = com.google.android.material.R$layout.design_bottom_navigation_item; // static int
        v3 = 1;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v1, v2, v5, v3);
        v1 = com.google.android.material.R$drawable.design_bottom_navigation_item_background; // static int
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setBackgroundResource(v5, v1);
        v1 = com.google.android.material.R$dimen.design_bottom_navigation_margin; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v0, v1);
        v1 = result;
        v5.defaultMargin = v1; // int
        v1 = com.google.android.material.R$id.icon; // static int
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationItemView.findViewById -> android.view.View
        result = com.google.android.material.bottomnavigation.BottomNavigationItemView.findViewById(v5, v1);
        v1 = result;
        v1 = (android.widget.ImageView) v0;
        v5.icon = v1; // android.widget.ImageView
        v1 = com.google.android.material.R$id.smallLabel; // static int
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationItemView.findViewById -> android.view.View
        result = com.google.android.material.bottomnavigation.BottomNavigationItemView.findViewById(v5, v1);
        v1 = result;
        v1 = (android.widget.TextView) v0;
        v5.smallLabel = v1; // android.widget.TextView
        v2 = com.google.android.material.R$id.largeLabel; // static int
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationItemView.findViewById -> android.view.View
        result = com.google.android.material.bottomnavigation.BottomNavigationItemView.findViewById(v5, v2);
        v2 = result;
        v2 = (android.widget.TextView) v0;
        v5.largeLabel = v2; // android.widget.TextView
        v4 = 2;
        androidx.core.view.ViewCompat.setImportantForAccessibility(v1, v4);
        androidx.core.view.ViewCompat.setImportantForAccessibility(v2, v4);
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setFocusable(v5, v3);
        // virtual: android.widget.TextView.getTextSize -> float
        result = android.widget.TextView.getTextSize(v1);
        v1 = result;
        // virtual: android.widget.TextView.getTextSize -> float
        result = android.widget.TextView.getTextSize(v2);
        v2 = result;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.calculateTextScaleFactors(v5, v1, v2);
        return;
    }

    private void calculateTextScaleFactors(float p0, float p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = v3 - v4;
        v2.shiftAmount = v0; // float
        v0 = 1.0f; // 0x3f800000
        v1 = v4 * v0;
        v1 /= v3;
        v2.scaleUpFactor = v1; // float
        v0 = v0 * v3;
        v0 /= v4;
        v2.scaleDownFactor = v0; // float
        return;
    }

    private void setViewLayoutParams(android.view.View p0, int p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v0 = result;
        v0 = (android.widget.FrameLayout$LayoutParams) v0;
        v0.topMargin = v3; // int
        v0.gravity = v4; // int
        android.view.View.setLayoutParams(v2, v0);
        return;
    }

    private void setViewValues(android.view.View p0, float p1, float p2, int p3) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        android.view.View.setScaleX(v1, v2);
        android.view.View.setScaleY(v1, v3);
        android.view.View.setVisibility(v1, v4);
        return;
    }

    public void method_38105() {
        v1 = this;
        v0 = v1.itemData; // androidx.appcompat.view.menu.MenuItemImpl
        return v0;
    }

    public void method_38106() {
        v1 = this;
        v0 = v1.itemPosition; // int
        return v0;
    }

    public void method_38108() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v1.itemData = v2; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isCheckable -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isCheckable(v2);
        v0 = result;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setCheckable(v1, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isChecked -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isChecked(v2);
        v0 = result;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setChecked(v1, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isEnabled -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isEnabled(v2);
        v0 = result;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setEnabled(v1, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getIcon -> android.graphics.drawable.Drawable
        result = androidx.appcompat.view.menu.MenuItemImpl.getIcon(v2);
        v0 = result;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setIcon(v1, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getTitle -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.MenuItemImpl.getTitle(v2);
        v0 = result;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setTitle(v1, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getItemId -> int
        result = androidx.appcompat.view.menu.MenuItemImpl.getItemId(v2);
        v0 = result;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setId(v1, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getContentDescription -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.MenuItemImpl.getContentDescription(v2);
        v0 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_0086;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getContentDescription -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.MenuItemImpl.getContentDescription(v2);
        v0 = result;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setContentDescription(v1, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getTooltipText -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.MenuItemImpl.getTooltipText(v2);
        v0 = result;
        androidx.appcompat.widget.TooltipCompat.setTooltipText(v1, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isVisible -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isVisible(v2);
        v0 = result;
        if (v0 == null) goto L_00a6;
        v0 = 0;
        goto L_00aa;
        v0 = 8;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setVisibility(v1, v0);
        return;
    }

    public void method_38110() {
        v2 = this;
        v3 = v8;
        v0 = v3 + 1;
        // super: android.widget.FrameLayout.onCreateDrawableState -> int[]
        result = android.widget.FrameLayout.onCreateDrawableState(v2, v0);
        v0 = result;
        v1 = v2.itemData; // androidx.appcompat.view.menu.MenuItemImpl
        if (v1 == null) goto L_0042;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isCheckable -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isCheckable(v1);
        v1 = result;
        if (v1 == null) goto L_0042;
        v1 = v2.itemData; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isChecked -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isChecked(v1);
        v1 = result;
        if (v1 == null) goto L_0042;
        v1 = com.google.android.material.bottomnavigation.BottomNavigationItemView.CHECKED_STATE_SET; // static int[]
        // static: com.google.android.material.bottomnavigation.BottomNavigationItemView.mergeDrawableStates -> int[]
        result = com.google.android.material.bottomnavigation.BottomNavigationItemView.mergeDrawableStates(v0, v1);
        return v0;
    }

    public void method_38111() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void method_38114() {
        v0 = this;
        v1 = v6;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.refreshDrawableState(v0);
        return;
    }

    public void method_38115() {
        v7 = this;
        v8 = v13;
        v0 = v7.largeLabel; // android.widget.TextView
        // virtual: android.widget.TextView.getWidth -> int
        result = android.widget.TextView.getWidth(v0);
        v1 = result;
        v1 = v1 / 2;
        v1 = (float) v1;
        android.widget.TextView.setPivotX(v0, v1);
        v0 = v7.largeLabel; // android.widget.TextView
        // virtual: android.widget.TextView.getBaseline -> int
        result = android.widget.TextView.getBaseline(v0);
        v1 = result;
        v1 = (float) v1;
        android.widget.TextView.setPivotY(v0, v1);
        v0 = v7.smallLabel; // android.widget.TextView
        // virtual: android.widget.TextView.getWidth -> int
        result = android.widget.TextView.getWidth(v0);
        v1 = result;
        v1 = v1 / 2;
        v1 = (float) v1;
        android.widget.TextView.setPivotX(v0, v1);
        v0 = v7.smallLabel; // android.widget.TextView
        // virtual: android.widget.TextView.getBaseline -> int
        result = android.widget.TextView.getBaseline(v0);
        v1 = result;
        v1 = (float) v1;
        android.widget.TextView.setPivotY(v0, v1);
        v0 = v7.labelVisibilityMode; // int
        v1 = 17;
        v2 = 0.5f; // 0x3f000000
        v3 = 0;
        v4 = 49;
        v5 = 4;
        v6 = 1.0f; // 0x3f800000
        switch (v0) { /* packed/sparse-switch */ }
        goto L_0202;
        v0 = v7.icon; // android.widget.ImageView
        v2 = v7.defaultMargin; // int
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setViewLayoutParams(v7, v0, v2, v1);
        v0 = v7.largeLabel; // android.widget.TextView
        v1 = 8;
        android.widget.TextView.setVisibility(v0, v1);
        v0 = v7.smallLabel; // android.widget.TextView
        android.widget.TextView.setVisibility(v0, v1);
        goto L_0202;
        if (v8 == null) goto L_00e4;
        v0 = v7.icon; // android.widget.ImageView
        v1 = v7.defaultMargin; // int
        v1 = (float) v1;
        v2 = v7.shiftAmount; // float
        v1 += v2;
        v1 = (int) v1;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setViewLayoutParams(v7, v0, v1, v4);
        v0 = v7.largeLabel; // android.widget.TextView
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setViewValues(v7, v0, v6, v6, v3);
        v0 = v7.smallLabel; // android.widget.TextView
        v1 = v7.scaleUpFactor; // float
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setViewValues(v7, v0, v1, v1, v5);
        goto L_0202;
        v0 = v7.icon; // android.widget.ImageView
        v1 = v7.defaultMargin; // int
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setViewLayoutParams(v7, v0, v1, v4);
        v0 = v7.largeLabel; // android.widget.TextView
        v1 = v7.scaleDownFactor; // float
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setViewValues(v7, v0, v1, v1, v5);
        v0 = v7.smallLabel; // android.widget.TextView
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setViewValues(v7, v0, v6, v6, v3);
        goto L_0202;
        if (v8 == null) goto L_012e;
        v0 = v7.icon; // android.widget.ImageView
        v1 = v7.defaultMargin; // int
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setViewLayoutParams(v7, v0, v1, v4);
        v0 = v7.largeLabel; // android.widget.TextView
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setViewValues(v7, v0, v6, v6, v3);
        goto L_0146;
        v0 = v7.icon; // android.widget.ImageView
        v3 = v7.defaultMargin; // int
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setViewLayoutParams(v7, v0, v3, v1);
        v0 = v7.largeLabel; // android.widget.TextView
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setViewValues(v7, v0, v2, v2, v5);
        v0 = v7.smallLabel; // android.widget.TextView
        android.widget.TextView.setVisibility(v0, v5);
        goto L_0202;
        v0 = v7.isShifting; // boolean
        if (v0 == null) goto L_01a2;
        if (v8 == null) goto L_017c;
        v0 = v7.icon; // android.widget.ImageView
        v1 = v7.defaultMargin; // int
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setViewLayoutParams(v7, v0, v1, v4);
        v0 = v7.largeLabel; // android.widget.TextView
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setViewValues(v7, v0, v6, v6, v3);
        goto L_0194;
        v0 = v7.icon; // android.widget.ImageView
        v3 = v7.defaultMargin; // int
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setViewLayoutParams(v7, v0, v3, v1);
        v0 = v7.largeLabel; // android.widget.TextView
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setViewValues(v7, v0, v2, v2, v5);
        v0 = v7.smallLabel; // android.widget.TextView
        android.widget.TextView.setVisibility(v0, v5);
        goto L_0202;
        if (v8 == null) goto L_01da;
        v0 = v7.icon; // android.widget.ImageView
        v1 = v7.defaultMargin; // int
        v1 = (float) v1;
        v2 = v7.shiftAmount; // float
        v1 += v2;
        v1 = (int) v1;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setViewLayoutParams(v7, v0, v1, v4);
        v0 = v7.largeLabel; // android.widget.TextView
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setViewValues(v7, v0, v6, v6, v3);
        v0 = v7.smallLabel; // android.widget.TextView
        v1 = v7.scaleUpFactor; // float
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setViewValues(v7, v0, v1, v1, v5);
        goto L_0202;
        v0 = v7.icon; // android.widget.ImageView
        v1 = v7.defaultMargin; // int
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setViewLayoutParams(v7, v0, v1, v4);
        v0 = v7.largeLabel; // android.widget.TextView
        v1 = v7.scaleDownFactor; // float
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setViewValues(v7, v0, v1, v1, v5);
        v0 = v7.smallLabel; // android.widget.TextView
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setViewValues(v7, v0, v6, v6, v3);
        com.google.android.material.bottomnavigation.BottomNavigationItemView.refreshDrawableState(v7);
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setSelected(v7, v8);
        return;
        v0 = v0;
        // op_0xff
        // op_0xff
        // virtual: android.accessibilityservice.AccessibilityServiceInfo.getCanRetrieveWindowContent -> boolean
        result = android.accessibilityservice.AccessibilityServiceInfo.getCanRetrieveWindowContent();
        v0 = "";
        v0 = v0;
    }

    public void method_38117() {
        v2 = this;
        v3 = v8;
        android.widget.FrameLayout.setEnabled(v2, v3);
        v0 = v2.smallLabel; // android.widget.TextView
        android.widget.TextView.setEnabled(v0, v3);
        v0 = v2.largeLabel; // android.widget.TextView
        android.widget.TextView.setEnabled(v0, v3);
        v0 = v2.icon; // android.widget.ImageView
        android.widget.ImageView.setEnabled(v0, v3);
        if (v3 == null) goto L_0050;
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationItemView.getContext -> android.content.Context
        result = com.google.android.material.bottomnavigation.BottomNavigationItemView.getContext(v2);
        v0 = result;
        v1 = 1002;
        // static: androidx.core.view.PointerIconCompat.getSystemIcon -> androidx.core.view.PointerIconCompat
        result = androidx.core.view.PointerIconCompat.getSystemIcon(v0, v1);
        v0 = result;
        androidx.core.view.ViewCompat.setPointerIcon(v2, v0);
        goto L_0058;
        v0 = 0;
        androidx.core.view.ViewCompat.setPointerIcon(v2, v0);
        return;
    }

    public void method_38119() {
        v2 = this;
        v3 = v8;
        if (v3 == null) goto L_0040;
        // virtual: android.graphics.drawable.Drawable.getConstantState -> android.graphics.drawable.Drawable$ConstantState
        result = android.graphics.drawable.Drawable.getConstantState(v3);
        v0 = result;
        if (v0 != null) goto L_001e;
        v1 = v3;
        goto L_0026;
        // virtual: android.graphics.drawable.Drawable$ConstantState.newDrawable -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable$ConstantState.newDrawable(v0);
        v1 = result;
        // static: androidx.core.graphics.drawable.DrawableCompat.wrap -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.DrawableCompat.wrap(v1);
        v1 = result;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v1);
        v3 = result;
        v1 = v2.iconTint; // android.content.res.ColorStateList
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v3, v1);
        v0 = v2.icon; // android.widget.ImageView
        android.widget.ImageView.setImageDrawable(v0, v3);
        return;
    }

    public void method_38120() {
        v2 = this;
        v3 = v8;
        v0 = v2.icon; // android.widget.ImageView
        // virtual: android.widget.ImageView.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.widget.ImageView.getLayoutParams(v0);
        v0 = result;
        v0 = (android.widget.FrameLayout$LayoutParams) v0;
        v0.width = v3; // int
        v0.height = v3; // int
        v1 = v2.icon; // android.widget.ImageView
        android.widget.ImageView.setLayoutParams(v1, v0);
        return;
    }

    public void method_38121() {
        v1 = this;
        v2 = v7;
        v1.iconTint = v2; // android.content.res.ColorStateList
        v0 = v1.itemData; // androidx.appcompat.view.menu.MenuItemImpl
        if (v0 == null) goto L_0022;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getIcon -> android.graphics.drawable.Drawable
        result = androidx.appcompat.view.menu.MenuItemImpl.getIcon(v0);
        v0 = result;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setIcon(v1, v0);
        return;
    }

    public void method_38123() {
        v1 = this;
        v2 = v7;
        if (v2 != null) goto L_0012;
        v0 = 0;
        goto L_0022;
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationItemView.getContext -> android.content.Context
        result = com.google.android.material.bottomnavigation.BottomNavigationItemView.getContext(v1);
        v0 = result;
        // static: androidx.core.content.ContextCompat.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.content.ContextCompat.getDrawable(v0, v2);
        v0 = result;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setItemBackground(v1, v0);
        return;
    }

    public void method_38124() {
        v0 = this;
        v1 = v6;
        androidx.core.view.ViewCompat.setBackground(v0, v1);
        return;
    }

    public void method_38125() {
        v0 = this;
        v1 = v6;
        v0.itemPosition = v1; // int
        return;
    }

    public void method_38126() {
        v2 = this;
        v3 = v8;
        v0 = v2.labelVisibilityMode; // int
        if (v0 == v3) goto L_0036;
        v2.labelVisibilityMode = v3; // int
        v0 = v2.itemData; // androidx.appcompat.view.menu.MenuItemImpl
        if (v0 == null) goto L_0022;
        v1 = 1;
        goto L_0024;
        v1 = 0;
        if (v1 == null) goto L_0036;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isChecked -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isChecked(v0);
        v0 = result;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setChecked(v2, v0);
        return;
    }

    public void method_38129() {
        v2 = this;
        v3 = v8;
        v0 = v2.isShifting; // boolean
        if (v0 == v3) goto L_0036;
        v2.isShifting = v3; // boolean
        v0 = v2.itemData; // androidx.appcompat.view.menu.MenuItemImpl
        if (v0 == null) goto L_0022;
        v1 = 1;
        goto L_0024;
        v1 = 0;
        if (v1 == null) goto L_0036;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isChecked -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isChecked(v0);
        v0 = result;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setChecked(v2, v0);
        return;
    }

    public void method_38130() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        return;
    }

    public void method_38131() {
        v2 = this;
        v3 = v8;
        v0 = v2.largeLabel; // android.widget.TextView
        androidx.core.widget.TextViewCompat.setTextAppearance(v0, v3);
        v0 = v2.smallLabel; // android.widget.TextView
        // virtual: android.widget.TextView.getTextSize -> float
        result = android.widget.TextView.getTextSize(v0);
        v0 = result;
        v1 = v2.largeLabel; // android.widget.TextView
        // virtual: android.widget.TextView.getTextSize -> float
        result = android.widget.TextView.getTextSize(v1);
        v1 = result;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.calculateTextScaleFactors(v2, v0, v1);
        return;
    }

    public void method_38132() {
        v2 = this;
        v3 = v8;
        v0 = v2.smallLabel; // android.widget.TextView
        androidx.core.widget.TextViewCompat.setTextAppearance(v0, v3);
        v0 = v2.smallLabel; // android.widget.TextView
        // virtual: android.widget.TextView.getTextSize -> float
        result = android.widget.TextView.getTextSize(v0);
        v0 = result;
        v1 = v2.largeLabel; // android.widget.TextView
        // virtual: android.widget.TextView.getTextSize -> float
        result = android.widget.TextView.getTextSize(v1);
        v1 = result;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.calculateTextScaleFactors(v2, v0, v1);
        return;
    }

    public void method_38133() {
        v1 = this;
        v2 = v7;
        if (v2 == null) goto L_0020;
        v0 = v1.smallLabel; // android.widget.TextView
        android.widget.TextView.setTextColor(v0, v2);
        v0 = v1.largeLabel; // android.widget.TextView
        android.widget.TextView.setTextColor(v0, v2);
        return;
    }

    public void method_38134() {
        v1 = this;
        v2 = v7;
        v0 = v1.smallLabel; // android.widget.TextView
        android.widget.TextView.setText(v0, v2);
        v0 = v1.largeLabel; // android.widget.TextView
        android.widget.TextView.setText(v0, v2);
        v0 = v1.itemData; // androidx.appcompat.view.menu.MenuItemImpl
        if (v0 == null) goto L_0038;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getContentDescription -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.MenuItemImpl.getContentDescription(v0);
        v0 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_003e;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setContentDescription(v1, v2);
        return;
    }

    public void method_38138() {
        v1 = this;
        v0 = 1;
        return v0;
    }

}
