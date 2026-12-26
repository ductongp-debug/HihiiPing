package com.google.android.material.internal;

// Decompiled from: Lcom/google/android/material/internal/NavigationMenuPresenter;
public class NavigationMenuPresenter implements androidx.appcompat.view.menu.MenuPresenter {

    // --- Static Fields ---
    private static java.lang.String STATE_ADAPTER;
    private static java.lang.String STATE_HEADER;
    private static java.lang.String STATE_HIERARCHY;

    // --- Instance Fields ---
     com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter adapter;
    private androidx.appcompat.view.menu.MenuPresenter$Callback callback;
     android.widget.LinearLayout headerLayout;
     android.content.res.ColorStateList iconTintList;
    private int id;
     android.graphics.drawable.Drawable itemBackground;
     int itemHorizontalPadding;
     int itemIconPadding;
     android.view.LayoutInflater layoutInflater;
     androidx.appcompat.view.menu.MenuBuilder menu;
    private com.google.android.material.internal.NavigationMenuView menuView;
    final android.view.View$OnClickListener onClickListener;
     int paddingSeparator;
    private int paddingTopDefault;
     int textAppearance;
     boolean textAppearanceSet;
     android.content.res.ColorStateList textColor;

    static {
        v0 = "android:menu:adapter";
        com.google.android.material.internal.NavigationMenuPresenter.STATE_ADAPTER = v0; // static java.lang.String
        v0 = "android:menu:header";
        com.google.android.material.internal.NavigationMenuPresenter.STATE_HEADER = v0; // static java.lang.String
        v0 = "android:menu:list";
        com.google.android.material.internal.NavigationMenuPresenter.STATE_HIERARCHY = v0; // static java.lang.String
        return;
    }

    public void NavigationMenuPresenter() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new com.google.android.material.internal.NavigationMenuPresenter$1();
        v0 = /* new com.google.android.material.internal.NavigationMenuPresenter$1(v1); */ com.google.android.material.internal.NavigationMenuPresenter$1.<init>(v0, v1);
        v1.onClickListener = v0; // android.view.View$OnClickListener
        return;
    }

    public void method_41045() {
        v3 = this;
        v4 = v9;
        v0 = v3.headerLayout; // android.widget.LinearLayout
        android.widget.LinearLayout.addView(v0, v4);
        v0 = v3.menuView; // com.google.android.material.internal.NavigationMenuView
        // virtual: com.google.android.material.internal.NavigationMenuView.getPaddingBottom -> int
        result = com.google.android.material.internal.NavigationMenuView.getPaddingBottom(v0);
        v1 = result;
        v2 = 0;
        com.google.android.material.internal.NavigationMenuView.setPadding(v0, v2, v2, v2, v1);
        return;
    }

    public void method_41046() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        return v0;
    }

    public void method_41047() {
        v5 = this;
        v6 = v11;
        // virtual: androidx.core.view.WindowInsetsCompat.getSystemWindowInsetTop -> int
        result = androidx.core.view.WindowInsetsCompat.getSystemWindowInsetTop(v6);
        v0 = result;
        v1 = v5.paddingTopDefault; // int
        if (v1 == v0) goto L_0044;
        v5.paddingTopDefault = v0; // int
        v1 = v5.headerLayout; // android.widget.LinearLayout
        // virtual: android.widget.LinearLayout.getChildCount -> int
        result = android.widget.LinearLayout.getChildCount(v1);
        v1 = result;
        if (v1 != null) goto L_0044;
        v1 = v5.menuView; // com.google.android.material.internal.NavigationMenuView
        v2 = v5.paddingTopDefault; // int
        // virtual: com.google.android.material.internal.NavigationMenuView.getPaddingBottom -> int
        result = com.google.android.material.internal.NavigationMenuView.getPaddingBottom(v1);
        v3 = result;
        v4 = 0;
        com.google.android.material.internal.NavigationMenuView.setPadding(v1, v4, v2, v4, v3);
        v1 = v5.headerLayout; // android.widget.LinearLayout
        // static: androidx.core.view.ViewCompat.dispatchApplyWindowInsets -> androidx.core.view.WindowInsetsCompat
        result = androidx.core.view.ViewCompat.dispatchApplyWindowInsets(v1, v6);
        return;
    }

    public void method_41048() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        return v0;
    }

    public void method_41049() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void method_41050() {
        v1 = this;
        v0 = v1.adapter; // com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter
        // virtual: com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter.getCheckedItem -> androidx.appcompat.view.menu.MenuItemImpl
        result = com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter.getCheckedItem(v0);
        v0 = result;
        return v0;
    }

    public void method_41051() {
        v1 = this;
        v0 = v1.headerLayout; // android.widget.LinearLayout
        // virtual: android.widget.LinearLayout.getChildCount -> int
        result = android.widget.LinearLayout.getChildCount(v0);
        v0 = result;
        return v0;
    }

    public void method_41052() {
        v1 = this;
        v2 = v7;
        v0 = v1.headerLayout; // android.widget.LinearLayout
        // virtual: android.widget.LinearLayout.getChildAt -> android.view.View
        result = android.widget.LinearLayout.getChildAt(v0, v2);
        v0 = result;
        return v0;
    }

    public void method_41053() {
        v1 = this;
        v0 = v1.id; // int
        return v0;
    }

    public void method_41054() {
        v1 = this;
        v0 = v1.itemBackground; // android.graphics.drawable.Drawable
        return v0;
    }

    public void method_41055() {
        v1 = this;
        v0 = v1.itemHorizontalPadding; // int
        return v0;
    }

    public void method_41056() {
        v1 = this;
        v0 = v1.itemIconPadding; // int
        return v0;
    }

    public void method_41057() {
        v1 = this;
        v0 = v1.textColor; // android.content.res.ColorStateList
        return v0;
    }

    public void method_41058() {
        v1 = this;
        v0 = v1.iconTintList; // android.content.res.ColorStateList
        return v0;
    }

    public void method_41059() {
        v4 = this;
        v5 = v10;
        v0 = v4.menuView; // com.google.android.material.internal.NavigationMenuView
        if (v0 != null) goto L_006a;
        v0 = v4.layoutInflater; // android.view.LayoutInflater
        v1 = com.google.android.material.R$layout.design_navigation_menu; // static int
        v2 = 0;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v0, v1, v5, v2);
        v0 = result;
        v0 = (com.google.android.material.internal.NavigationMenuView) v0;
        v4.menuView = v0; // com.google.android.material.internal.NavigationMenuView
        v0 = v4.adapter; // com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter
        if (v0 != null) goto L_0040;
        v0 = new com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter();
        v0 = /* new com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter(v4); */ com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter.<init>(v0, v4);
        v4.adapter = v0; // com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter
        v0 = v4.layoutInflater; // android.view.LayoutInflater
        v1 = com.google.android.material.R$layout.design_navigation_item_header; // static int
        v3 = v4.menuView; // com.google.android.material.internal.NavigationMenuView
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v0, v1, v3, v2);
        v0 = result;
        v0 = (android.widget.LinearLayout) v0;
        v4.headerLayout = v0; // android.widget.LinearLayout
        v0 = v4.menuView; // com.google.android.material.internal.NavigationMenuView
        v1 = v4.adapter; // com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter
        com.google.android.material.internal.NavigationMenuView.setAdapter(v0, v1);
        v0 = v4.menuView; // com.google.android.material.internal.NavigationMenuView
        return v0;
    }

    public void method_41060() {
        v3 = this;
        v4 = v9;
        v0 = v3.layoutInflater; // android.view.LayoutInflater
        v1 = v3.headerLayout; // android.widget.LinearLayout
        v2 = 0;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v0, v4, v1, v2);
        v0 = result;
        com.google.android.material.internal.NavigationMenuPresenter.addHeaderView(v3, v0);
        return v0;
    }

    public void method_41061() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v3);
        v0 = result;
        v2.layoutInflater = v0; // android.view.LayoutInflater
        v2.menu = v4; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v3);
        v0 = result;
        v1 = com.google.android.material.R$dimen.design_navigation_separator_vertical_padding; // static int
        // virtual: android.content.res.Resources.getDimensionPixelOffset -> int
        result = android.content.res.Resources.getDimensionPixelOffset(v0, v1);
        v1 = result;
        v2.paddingSeparator = v1; // int
        return;
    }

    public void method_41062() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.callback; // androidx.appcompat.view.menu.MenuPresenter$Callback
        if (v0 == null) goto L_001a;
        androidx.appcompat.view.menu.MenuPresenter$Callback.onCloseMenu(v0, v2, v3);
        return;
    }

    public void method_41063() {
        v5 = this;
        v6 = v11;
        v0 = (v6 instanceof android.os.Bundle) ? 1 : 0;
        if (v0 == null) goto L_006a;
        v0 = v6;
        v0 = (android.os.Bundle) v0;
        v1 = "android:menu:list";
        // virtual: android.os.Bundle.getSparseParcelableArray -> android.util.SparseArray
        result = android.os.Bundle.getSparseParcelableArray(v0, v1);
        v1 = result;
        if (v1 == null) goto L_0032;
        v2 = v5.menuView; // com.google.android.material.internal.NavigationMenuView
        com.google.android.material.internal.NavigationMenuView.restoreHierarchyState(v2, v1);
        v2 = "android:menu:adapter";
        // virtual: android.os.Bundle.getBundle -> android.os.Bundle
        result = android.os.Bundle.getBundle(v0, v2);
        v2 = result;
        if (v2 == null) goto L_004e;
        v3 = v5.adapter; // com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter
        com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter.restoreInstanceState(v3, v2);
        v3 = "android:menu:header";
        // virtual: android.os.Bundle.getSparseParcelableArray -> android.util.SparseArray
        result = android.os.Bundle.getSparseParcelableArray(v0, v3);
        v3 = result;
        if (v3 == null) goto L_006a;
        v4 = v5.headerLayout; // android.widget.LinearLayout
        android.widget.LinearLayout.restoreHierarchyState(v4, v3);
        return;
    }

    public void method_41064() {
        v3 = this;
        v0 = new android.os.Bundle();
        v0 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v0);
        v1 = v3.menuView; // com.google.android.material.internal.NavigationMenuView
        if (v1 == null) goto L_0036;
        v1 = new android.util.SparseArray();
        v1 = /* new android.util.SparseArray(); */ android.util.SparseArray.<init>(v1);
        v2 = v3.menuView; // com.google.android.material.internal.NavigationMenuView
        com.google.android.material.internal.NavigationMenuView.saveHierarchyState(v2, v1);
        v2 = "android:menu:list";
        android.os.Bundle.putSparseParcelableArray(v0, v2, v1);
        v1 = v3.adapter; // com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter
        if (v1 == null) goto L_0052;
        // virtual: com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter.createInstanceState -> android.os.Bundle
        result = com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter.createInstanceState(v1);
        v1 = result;
        v2 = "android:menu:adapter";
        android.os.Bundle.putBundle(v0, v2, v1);
        v1 = v3.headerLayout; // android.widget.LinearLayout
        if (v1 == null) goto L_007a;
        v1 = new android.util.SparseArray();
        v1 = /* new android.util.SparseArray(); */ android.util.SparseArray.<init>(v1);
        v2 = v3.headerLayout; // android.widget.LinearLayout
        android.widget.LinearLayout.saveHierarchyState(v2, v1);
        v2 = "android:menu:header";
        android.os.Bundle.putSparseParcelableArray(v0, v2, v1);
        return v0;
    }

    public void method_41065() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        return v0;
    }

    public void method_41066() {
        v4 = this;
        v5 = v10;
        v0 = v4.headerLayout; // android.widget.LinearLayout
        android.widget.LinearLayout.removeView(v0, v5);
        v0 = v4.headerLayout; // android.widget.LinearLayout
        // virtual: android.widget.LinearLayout.getChildCount -> int
        result = android.widget.LinearLayout.getChildCount(v0);
        v0 = result;
        if (v0 != null) goto L_003a;
        v0 = v4.menuView; // com.google.android.material.internal.NavigationMenuView
        v1 = v4.paddingTopDefault; // int
        // virtual: com.google.android.material.internal.NavigationMenuView.getPaddingBottom -> int
        result = com.google.android.material.internal.NavigationMenuView.getPaddingBottom(v0);
        v2 = result;
        v3 = 0;
        com.google.android.material.internal.NavigationMenuView.setPadding(v0, v3, v1, v3, v2);
        return;
    }

    public void method_41067() {
        v0 = this;
        v1 = v6;
        v0.callback = v1; // androidx.appcompat.view.menu.MenuPresenter$Callback
        return;
    }

    public void method_41068() {
        v1 = this;
        v2 = v7;
        v0 = v1.adapter; // com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter
        com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter.setCheckedItem(v0, v2);
        return;
    }

    public void method_41069() {
        v0 = this;
        v1 = v6;
        v0.id = v1; // int
        return;
    }

    public void method_41070() {
        v1 = this;
        v2 = v7;
        v1.itemBackground = v2; // android.graphics.drawable.Drawable
        v0 = 0;
        com.google.android.material.internal.NavigationMenuPresenter.updateMenuView(v1, v0);
        return;
    }

    public void method_41071() {
        v1 = this;
        v2 = v7;
        v1.itemHorizontalPadding = v2; // int
        v0 = 0;
        com.google.android.material.internal.NavigationMenuPresenter.updateMenuView(v1, v0);
        return;
    }

    public void method_41072() {
        v1 = this;
        v2 = v7;
        v1.itemIconPadding = v2; // int
        v0 = 0;
        com.google.android.material.internal.NavigationMenuPresenter.updateMenuView(v1, v0);
        return;
    }

    public void method_41073() {
        v1 = this;
        v2 = v7;
        v1.iconTintList = v2; // android.content.res.ColorStateList
        v0 = 0;
        com.google.android.material.internal.NavigationMenuPresenter.updateMenuView(v1, v0);
        return;
    }

    public void method_41074() {
        v1 = this;
        v2 = v7;
        v1.textAppearance = v2; // int
        v0 = 1;
        v1.textAppearanceSet = v0; // boolean
        v0 = 0;
        com.google.android.material.internal.NavigationMenuPresenter.updateMenuView(v1, v0);
        return;
    }

    public void method_41075() {
        v1 = this;
        v2 = v7;
        v1.textColor = v2; // android.content.res.ColorStateList
        v0 = 0;
        com.google.android.material.internal.NavigationMenuPresenter.updateMenuView(v1, v0);
        return;
    }

    public void method_41076() {
        v1 = this;
        v2 = v7;
        v0 = v1.adapter; // com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter
        if (v0 == null) goto L_0016;
        com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter.setUpdateSuspended(v0, v2);
        return;
    }

    public void method_41077() {
        v1 = this;
        v2 = v7;
        v0 = v1.adapter; // com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter
        if (v0 == null) goto L_0016;
        com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter.update(v0);
        return;
    }

}
