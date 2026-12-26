package com.google.android.material.internal;

// Decompiled from: Lcom/google/android/material/internal/NavigationMenuItemView;
public class NavigationMenuItemView extends com.google.android.material.internal.ForegroundLinearLayout implements androidx.appcompat.view.menu.MenuView$ItemView {

    // --- Static Fields ---
    private static final int[] CHECKED_STATE_SET;

    // --- Instance Fields ---
    private final androidx.core.view.AccessibilityDelegateCompat accessibilityDelegate;
    private android.widget.FrameLayout actionArea;
     boolean checkable;
    private android.graphics.drawable.Drawable emptyDrawable;
    private boolean hasIconTintList;
    private final int iconSize;
    private android.content.res.ColorStateList iconTintList;
    private androidx.appcompat.view.menu.MenuItemImpl itemData;
    private boolean needsEmptyIcon;
    private final android.widget.CheckedTextView textView;

    static {
        v0 = 1;
        v0 = new int[v0];
        v1 = 0;
        v2 = 16842912;
        v0[v0] = v2;
        com.google.android.material.internal.NavigationMenuItemView.CHECKED_STATE_SET = v0; // static int[]
        return;
    }

    public void NavigationMenuItemView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.internal.NavigationMenuItemView(v2, v0); */ com.google.android.material.internal.NavigationMenuItemView.<init>(v1, v2, v0);
        return;
    }

    public void NavigationMenuItemView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new com.google.android.material.internal.NavigationMenuItemView(v2, v3, v0); */ com.google.android.material.internal.NavigationMenuItemView.<init>(v1, v2, v3, v0);
        return;
    }

    public void NavigationMenuItemView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v4 = /* new com.google.android.material.internal.ForegroundLinearLayout(v5, v6, v7); */ com.google.android.material.internal.ForegroundLinearLayout.<init>(v4, v5, v6, v7);
        v0 = new com.google.android.material.internal.NavigationMenuItemView$1();
        v0 = /* new com.google.android.material.internal.NavigationMenuItemView$1(v4); */ com.google.android.material.internal.NavigationMenuItemView$1.<init>(v0, v4);
        v4.accessibilityDelegate = v0; // androidx.core.view.AccessibilityDelegateCompat
        v1 = 0;
        com.google.android.material.internal.NavigationMenuItemView.setOrientation(v4, v1);
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v5);
        v1 = result;
        v2 = com.google.android.material.R$layout.design_navigation_menu_item; // static int
        v3 = 1;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v1, v2, v4, v3);
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v5);
        v1 = result;
        v2 = com.google.android.material.R$dimen.design_navigation_icon_size; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v1, v2);
        v1 = result;
        v4.iconSize = v1; // int
        v1 = com.google.android.material.R$id.design_menu_item_text; // static int
        // virtual: com.google.android.material.internal.NavigationMenuItemView.findViewById -> android.view.View
        result = com.google.android.material.internal.NavigationMenuItemView.findViewById(v4, v1);
        v1 = result;
        v1 = (android.widget.CheckedTextView) v0;
        v4.textView = v1; // android.widget.CheckedTextView
        android.widget.CheckedTextView.setDuplicateParentStateEnabled(v1, v3);
        androidx.core.view.ViewCompat.setAccessibilityDelegate(v1, v0);
        return;
    }

    private void adjustAppearance() {
        v2 = this;
        // direct: com.google.android.material.internal.NavigationMenuItemView.shouldExpandActionArea -> boolean
        result = com.google.android.material.internal.NavigationMenuItemView.shouldExpandActionArea(v2);
        v0 = result;
        if (v0 == null) goto L_0046;
        v0 = v2.textView; // android.widget.CheckedTextView
        v1 = 8;
        android.widget.CheckedTextView.setVisibility(v0, v1);
        v0 = v2.actionArea; // android.widget.FrameLayout
        if (v0 == null) goto L_0076;
        // virtual: android.widget.FrameLayout.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.widget.FrameLayout.getLayoutParams(v0);
        v0 = result;
        v0 = (androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) v0;
        v1 = -1;
        v0.width = v1; // int
        v1 = v2.actionArea; // android.widget.FrameLayout
        android.widget.FrameLayout.setLayoutParams(v1, v0);
        goto L_0076;
        v0 = v2.textView; // android.widget.CheckedTextView
        v1 = 0;
        android.widget.CheckedTextView.setVisibility(v0, v1);
        v0 = v2.actionArea; // android.widget.FrameLayout
        if (v0 == null) goto L_0076;
        // virtual: android.widget.FrameLayout.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.widget.FrameLayout.getLayoutParams(v0);
        v0 = result;
        v0 = (androidx.appcompat.widget.LinearLayoutCompat$LayoutParams) v0;
        v1 = -2;
        v0.width = v1; // int
        v1 = v2.actionArea; // android.widget.FrameLayout
        android.widget.FrameLayout.setLayoutParams(v1, v0);
        return;
    }

    private android.graphics.drawable.StateListDrawable createDefaultBackground() {
        v5 = this;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        // virtual: com.google.android.material.internal.NavigationMenuItemView.getContext -> android.content.Context
        result = com.google.android.material.internal.NavigationMenuItemView.getContext(v5);
        v1 = result;
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v1);
        v1 = result;
        v2 = androidx.appcompat.R$attr.colorControlHighlight; // static int
        v3 = 1;
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v1, v2, v0, v3);
        v1 = result;
        if (v1 == null) goto L_006a;
        v1 = new android.graphics.drawable.StateListDrawable();
        v1 = /* new android.graphics.drawable.StateListDrawable(); */ android.graphics.drawable.StateListDrawable.<init>(v1);
        v2 = com.google.android.material.internal.NavigationMenuItemView.CHECKED_STATE_SET; // static int[]
        v3 = new android.graphics.drawable.ColorDrawable();
        v4 = v0.data; // int
        v3 = /* new android.graphics.drawable.ColorDrawable(v4); */ android.graphics.drawable.ColorDrawable.<init>(v3, v4);
        android.graphics.drawable.StateListDrawable.addState(v1, v2, v3);
        v2 = com.google.android.material.internal.NavigationMenuItemView.EMPTY_STATE_SET; // static int[]
        v3 = new android.graphics.drawable.ColorDrawable();
        v4 = 0;
        v3 = /* new android.graphics.drawable.ColorDrawable(v4); */ android.graphics.drawable.ColorDrawable.<init>(v3, v4);
        android.graphics.drawable.StateListDrawable.addState(v1, v2, v3);
        return v1;
        v1 = 0;
        return v1;
    }

    private void setActionView(android.view.View p0) {
        v1 = this;
        v2 = p0;
        if (v2 == null) goto L_0048;
        v0 = v1.actionArea; // android.widget.FrameLayout
        if (v0 != null) goto L_0034;
        v0 = com.google.android.material.R$id.design_menu_item_action_area_stub; // static int
        // virtual: com.google.android.material.internal.NavigationMenuItemView.findViewById -> android.view.View
        result = com.google.android.material.internal.NavigationMenuItemView.findViewById(v1, v0);
        v0 = result;
        v0 = (android.view.ViewStub) v0;
        // virtual: android.view.ViewStub.inflate -> android.view.View
        result = android.view.ViewStub.inflate(v0);
        v0 = result;
        v0 = (android.widget.FrameLayout) v0;
        v1.actionArea = v0; // android.widget.FrameLayout
        v0 = v1.actionArea; // android.widget.FrameLayout
        android.widget.FrameLayout.removeAllViews(v0);
        v0 = v1.actionArea; // android.widget.FrameLayout
        android.widget.FrameLayout.addView(v0, v2);
        return;
    }

    private boolean shouldExpandActionArea() {
        v1 = this;
        v0 = v1.itemData; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getTitle -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.MenuItemImpl.getTitle(v0);
        v0 = result;
        if (v0 != null) goto L_003a;
        v0 = v1.itemData; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getIcon -> android.graphics.drawable.Drawable
        result = androidx.appcompat.view.menu.MenuItemImpl.getIcon(v0);
        v0 = result;
        if (v0 != null) goto L_003a;
        v0 = v1.itemData; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getActionView -> android.view.View
        result = androidx.appcompat.view.menu.MenuItemImpl.getActionView(v0);
        v0 = result;
        if (v0 == null) goto L_003a;
        v0 = 1;
        goto L_003c;
        v0 = 0;
        return v0;
    }

    public void method_40947() {
        v1 = this;
        v0 = v1.itemData; // androidx.appcompat.view.menu.MenuItemImpl
        return v0;
    }

    public void method_40949() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v1.itemData = v2; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isVisible -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isVisible(v2);
        v0 = result;
        if (v0 == null) goto L_0022;
        v0 = 0;
        goto L_0026;
        v0 = 8;
        com.google.android.material.internal.NavigationMenuItemView.setVisibility(v1, v0);
        // virtual: com.google.android.material.internal.NavigationMenuItemView.getBackground -> android.graphics.drawable.Drawable
        result = com.google.android.material.internal.NavigationMenuItemView.getBackground(v1);
        v0 = result;
        if (v0 != null) goto L_0046;
        // direct: com.google.android.material.internal.NavigationMenuItemView.createDefaultBackground -> android.graphics.drawable.StateListDrawable
        result = com.google.android.material.internal.NavigationMenuItemView.createDefaultBackground(v1);
        v0 = result;
        androidx.core.view.ViewCompat.setBackground(v1, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isCheckable -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isCheckable(v2);
        v0 = result;
        com.google.android.material.internal.NavigationMenuItemView.setCheckable(v1, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isChecked -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isChecked(v2);
        v0 = result;
        com.google.android.material.internal.NavigationMenuItemView.setChecked(v1, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isEnabled -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isEnabled(v2);
        v0 = result;
        com.google.android.material.internal.NavigationMenuItemView.setEnabled(v1, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getTitle -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.MenuItemImpl.getTitle(v2);
        v0 = result;
        com.google.android.material.internal.NavigationMenuItemView.setTitle(v1, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getIcon -> android.graphics.drawable.Drawable
        result = androidx.appcompat.view.menu.MenuItemImpl.getIcon(v2);
        v0 = result;
        com.google.android.material.internal.NavigationMenuItemView.setIcon(v1, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getActionView -> android.view.View
        result = androidx.appcompat.view.menu.MenuItemImpl.getActionView(v2);
        v0 = result;
        com.google.android.material.internal.NavigationMenuItemView.setActionView(v1, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getContentDescription -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.MenuItemImpl.getContentDescription(v2);
        v0 = result;
        com.google.android.material.internal.NavigationMenuItemView.setContentDescription(v1, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getTooltipText -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.MenuItemImpl.getTooltipText(v2);
        v0 = result;
        androidx.appcompat.widget.TooltipCompat.setTooltipText(v1, v0);
        com.google.android.material.internal.NavigationMenuItemView.adjustAppearance(v1);
        return;
    }

    protected void method_40951() {
        v2 = this;
        v3 = v8;
        v0 = v3 + 1;
        // super: com.google.android.material.internal.ForegroundLinearLayout.onCreateDrawableState -> int[]
        result = com.google.android.material.internal.ForegroundLinearLayout.onCreateDrawableState(v2, v0);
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
        v1 = com.google.android.material.internal.NavigationMenuItemView.CHECKED_STATE_SET; // static int[]
        // static: com.google.android.material.internal.NavigationMenuItemView.mergeDrawableStates -> int[]
        result = com.google.android.material.internal.NavigationMenuItemView.mergeDrawableStates(v0, v1);
        return v0;
    }

    public void method_40952() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void method_40953() {
        v2 = this;
        v0 = v2.actionArea; // android.widget.FrameLayout
        if (v0 == null) goto L_0012;
        android.widget.FrameLayout.removeAllViews(v0);
        v0 = v2.textView; // android.widget.CheckedTextView
        v1 = 0;
        android.widget.CheckedTextView.setCompoundDrawables(v0, v1, v1, v1, v1);
        return;
    }

    public void method_40956() {
        v3 = this;
        v4 = v9;
        com.google.android.material.internal.NavigationMenuItemView.refreshDrawableState(v3);
        v0 = v3.checkable; // boolean
        if (v0 == v4) goto L_002c;
        v3.checkable = v4; // boolean
        v0 = v3.accessibilityDelegate; // androidx.core.view.AccessibilityDelegateCompat
        v1 = v3.textView; // android.widget.CheckedTextView
        v2 = 2048;
        androidx.core.view.AccessibilityDelegateCompat.sendAccessibilityEvent(v0, v1, v2);
        return;
    }

    public void method_40957() {
        v1 = this;
        v2 = v7;
        com.google.android.material.internal.NavigationMenuItemView.refreshDrawableState(v1);
        v0 = v1.textView; // android.widget.CheckedTextView
        android.widget.CheckedTextView.setChecked(v0, v2);
        return;
    }

    public void method_40960() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        com.google.android.material.internal.NavigationMenuItemView.setPadding(v1, v2, v0, v2, v0);
        return;
    }

    public void method_40961() {
        v4 = this;
        v5 = v10;
        v0 = 0;
        if (v5 == null) goto L_0058;
        v1 = v4.hasIconTintList; // boolean
        if (v1 == null) goto L_004a;
        // virtual: android.graphics.drawable.Drawable.getConstantState -> android.graphics.drawable.Drawable$ConstantState
        result = android.graphics.drawable.Drawable.getConstantState(v5);
        v1 = result;
        if (v1 != null) goto L_0028;
        v2 = v5;
        goto L_0030;
        // virtual: android.graphics.drawable.Drawable$ConstantState.newDrawable -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable$ConstantState.newDrawable(v1);
        v2 = result;
        // static: androidx.core.graphics.drawable.DrawableCompat.wrap -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.DrawableCompat.wrap(v2);
        v2 = result;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v2);
        v5 = result;
        v2 = v4.iconTintList; // android.content.res.ColorStateList
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v5, v2);
        v1 = v4.iconSize; // int
        android.graphics.drawable.Drawable.setBounds(v5, v0, v0, v1, v1);
        goto L_00a4;
        v1 = v4.needsEmptyIcon; // boolean
        if (v1 == null) goto L_00a4;
        v1 = v4.emptyDrawable; // android.graphics.drawable.Drawable
        if (v1 != null) goto L_00a0;
        // virtual: com.google.android.material.internal.NavigationMenuItemView.getResources -> android.content.res.Resources
        result = com.google.android.material.internal.NavigationMenuItemView.getResources(v4);
        v1 = result;
        v2 = com.google.android.material.R$drawable.navigation_empty_icon; // static int
        // virtual: com.google.android.material.internal.NavigationMenuItemView.getContext -> android.content.Context
        result = com.google.android.material.internal.NavigationMenuItemView.getContext(v4);
        v3 = result;
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v3);
        v3 = result;
        // static: androidx.core.content.res.ResourcesCompat.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.content.res.ResourcesCompat.getDrawable(v1, v2, v3);
        v1 = result;
        v4.emptyDrawable = v1; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_00a0;
        v2 = v4.iconSize; // int
        android.graphics.drawable.Drawable.setBounds(v1, v0, v0, v2, v2);
        v5 = v4.emptyDrawable; // android.graphics.drawable.Drawable
        v0 = v4.textView; // android.widget.CheckedTextView
        v1 = 0;
        androidx.core.widget.TextViewCompat.setCompoundDrawablesRelative(v0, v5, v1, v1, v1);
        return;
    }

    public void method_40962() {
        v1 = this;
        v2 = v7;
        v0 = v1.textView; // android.widget.CheckedTextView
        android.widget.CheckedTextView.setCompoundDrawablePadding(v0, v2);
        return;
    }

     void method_40963() {
        v1 = this;
        v2 = v7;
        v1.iconTintList = v2; // android.content.res.ColorStateList
        if (v2 == null) goto L_0016;
        v0 = 1;
        goto L_0018;
        v0 = 0;
        v1.hasIconTintList = v0; // boolean
        v0 = v1.itemData; // androidx.appcompat.view.menu.MenuItemImpl
        if (v0 == null) goto L_0032;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getIcon -> android.graphics.drawable.Drawable
        result = androidx.appcompat.view.menu.MenuItemImpl.getIcon(v0);
        v0 = result;
        com.google.android.material.internal.NavigationMenuItemView.setIcon(v1, v0);
        return;
    }

    public void method_40964() {
        v0 = this;
        v1 = v6;
        v0.needsEmptyIcon = v1; // boolean
        return;
    }

    public void method_40967() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        return;
    }

    public void method_40968() {
        v1 = this;
        v2 = v7;
        v0 = v1.textView; // android.widget.CheckedTextView
        androidx.core.widget.TextViewCompat.setTextAppearance(v0, v2);
        return;
    }

    public void method_40969() {
        v1 = this;
        v2 = v7;
        v0 = v1.textView; // android.widget.CheckedTextView
        android.widget.CheckedTextView.setTextColor(v0, v2);
        return;
    }

    public void method_40970() {
        v1 = this;
        v2 = v7;
        v0 = v1.textView; // android.widget.CheckedTextView
        android.widget.CheckedTextView.setText(v0, v2);
        return;
    }

    public void method_40973() {
        v1 = this;
        v0 = 1;
        return v0;
    }

}
