package com.google.android.material.navigation;

// Decompiled from: Lcom/google/android/material/navigation/NavigationView;
public class NavigationView extends com.google.android.material.internal.ScrimInsetsFrameLayout {

    // --- Static Fields ---
    private static final int[] CHECKED_STATE_SET;
    private static final int[] DISABLED_STATE_SET;
    private static final int PRESENTER_NAVIGATION_VIEW_ID;

    // --- Instance Fields ---
     com.google.android.material.navigation.NavigationView$OnNavigationItemSelectedListener listener;
    private final int maxWidth;
    private final com.google.android.material.internal.NavigationMenu menu;
    private android.view.MenuInflater menuInflater;
    private final com.google.android.material.internal.NavigationMenuPresenter presenter;

    static {
        v0 = 1;
        v1 = new int[v0];
        v2 = 16842912;
        v3 = 0;
        v0[v1] = v2;
        com.google.android.material.navigation.NavigationView.CHECKED_STATE_SET = v1; // static int[]
        v0 = new int[v0];
        v1 = -16842910;
        v0[v0] = v1;
        com.google.android.material.navigation.NavigationView.DISABLED_STATE_SET = v0; // static int[]
        return;
    }

    public void NavigationView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.navigation.NavigationView(v2, v0); */ com.google.android.material.navigation.NavigationView.<init>(v1, v2, v0);
        return;
    }

    public void NavigationView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = com.google.android.material.R$attr.navigationViewStyle; // static int
        v1 = /* new com.google.android.material.navigation.NavigationView(v2, v3, v0); */ com.google.android.material.navigation.NavigationView.<init>(v1, v2, v3, v0);
        return;
    }

    public void NavigationView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v11 = this;
        v12 = p0;
        v13 = p1;
        v14 = p2;
        v11 = /* new com.google.android.material.internal.ScrimInsetsFrameLayout(v12, v13, v14); */ com.google.android.material.internal.ScrimInsetsFrameLayout.<init>(v11, v12, v13, v14);
        v0 = new com.google.android.material.internal.NavigationMenuPresenter();
        v0 = /* new com.google.android.material.internal.NavigationMenuPresenter(); */ com.google.android.material.internal.NavigationMenuPresenter.<init>(v0);
        v11.presenter = v0; // com.google.android.material.internal.NavigationMenuPresenter
        v1 = new com.google.android.material.internal.NavigationMenu();
        v1 = /* new com.google.android.material.internal.NavigationMenu(v12); */ com.google.android.material.internal.NavigationMenu.<init>(v1, v12);
        v11.menu = v1; // com.google.android.material.internal.NavigationMenu
        v4 = com.google.android.material.R$styleable.NavigationView; // static int[]
        v6 = com.google.android.material.R$style.Widget_Design_NavigationView; // static int
        v8 = 0;
        v7 = new int[v8];
        v2 = v12;
        v3 = v13;
        v5 = v14;
        result = com.google.android.material.internal.ThemeEnforcement.obtainTintedStyledAttributes(v2, v3, v4, v5, v6, v7); // androidx.appcompat.widget.TintTypedArray
        v2 = result;
        v3 = com.google.android.material.R$styleable.NavigationView_android_background; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v2, v3);
        v3 = result;
        androidx.core.view.ViewCompat.setBackground(v11, v3);
        v3 = com.google.android.material.R$styleable.NavigationView_elevation; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v2, v3);
        v3 = result;
        if (v3 == null) goto L_0084;
        v3 = com.google.android.material.R$styleable.NavigationView_elevation; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize(v2, v3, v8);
        v3 = result;
        v3 = (float) v3;
        androidx.core.view.ViewCompat.setElevation(v11, v3);
        v3 = com.google.android.material.R$styleable.NavigationView_android_fitsSystemWindows; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getBoolean -> boolean
        result = androidx.appcompat.widget.TintTypedArray.getBoolean(v2, v3, v8);
        v3 = result;
        androidx.core.view.ViewCompat.setFitsSystemWindows(v11, v3);
        v3 = com.google.android.material.R$styleable.NavigationView_android_maxWidth; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize(v2, v3, v8);
        v3 = result;
        v11.maxWidth = v3; // int
        v3 = com.google.android.material.R$styleable.NavigationView_itemIconTint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v2, v3);
        v3 = result;
        if (v3 == null) goto L_00c6;
        v3 = com.google.android.material.R$styleable.NavigationView_itemIconTint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.TintTypedArray.getColorStateList(v2, v3);
        v3 = result;
        goto L_00d4;
        v3 = 16842808;
        // direct: com.google.android.material.navigation.NavigationView.createDefaultColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.navigation.NavigationView.createDefaultColorStateList(v11, v3);
        v3 = result;
        v4 = 0;
        v5 = 0;
        v6 = com.google.android.material.R$styleable.NavigationView_itemTextAppearance; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v2, v6);
        v6 = result;
        if (v6 == null) goto L_00f6;
        v6 = com.google.android.material.R$styleable.NavigationView_itemTextAppearance; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v2, v6, v8);
        v5 = result;
        v4 = 1;
        v6 = 0;
        v7 = com.google.android.material.R$styleable.NavigationView_itemTextColor; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v2, v7);
        v7 = result;
        if (v7 == null) goto L_0114;
        v7 = com.google.android.material.R$styleable.NavigationView_itemTextColor; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.TintTypedArray.getColorStateList(v2, v7);
        v6 = result;
        if (v4 != null) goto L_012a;
        if (v6 != null) goto L_012a;
        v7 = 16842806;
        // direct: com.google.android.material.navigation.NavigationView.createDefaultColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.navigation.NavigationView.createDefaultColorStateList(v11, v7);
        v6 = result;
        v7 = com.google.android.material.R$styleable.NavigationView_itemBackground; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v2, v7);
        v7 = result;
        v9 = com.google.android.material.R$styleable.NavigationView_itemHorizontalPadding; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v2, v9);
        v9 = result;
        if (v9 == null) goto L_0158;
        v9 = com.google.android.material.R$styleable.NavigationView_itemHorizontalPadding; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize(v2, v9, v8);
        v9 = result;
        com.google.android.material.internal.NavigationMenuPresenter.setItemHorizontalPadding(v0, v9);
        v9 = com.google.android.material.R$styleable.NavigationView_itemIconPadding; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize(v2, v9, v8);
        v9 = result;
        v10 = new com.google.android.material.navigation.NavigationView$1();
        v10 = /* new com.google.android.material.navigation.NavigationView$1(v11); */ com.google.android.material.navigation.NavigationView$1.<init>(v10, v11);
        com.google.android.material.internal.NavigationMenu.setCallback(v1, v10);
        v10 = 1;
        com.google.android.material.internal.NavigationMenuPresenter.setId(v0, v10);
        com.google.android.material.internal.NavigationMenuPresenter.initForMenu(v0, v12, v1);
        com.google.android.material.internal.NavigationMenuPresenter.setItemIconTintList(v0, v3);
        if (v4 == null) goto L_0192;
        com.google.android.material.internal.NavigationMenuPresenter.setItemTextAppearance(v0, v5);
        com.google.android.material.internal.NavigationMenuPresenter.setItemTextColor(v0, v6);
        com.google.android.material.internal.NavigationMenuPresenter.setItemBackground(v0, v7);
        com.google.android.material.internal.NavigationMenuPresenter.setItemIconPadding(v0, v9);
        com.google.android.material.internal.NavigationMenu.addMenuPresenter(v1, v0);
        // virtual: com.google.android.material.internal.NavigationMenuPresenter.getMenuView -> androidx.appcompat.view.menu.MenuView
        result = com.google.android.material.internal.NavigationMenuPresenter.getMenuView(v0, v11);
        v0 = result;
        v0 = (android.view.View) v0;
        com.google.android.material.navigation.NavigationView.addView(v11, v0);
        v0 = com.google.android.material.R$styleable.NavigationView_menu; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v2, v0);
        v0 = result;
        if (v0 == null) goto L_01de;
        v0 = com.google.android.material.R$styleable.NavigationView_menu; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v2, v0, v8);
        v0 = result;
        com.google.android.material.navigation.NavigationView.inflateMenu(v11, v0);
        v0 = com.google.android.material.R$styleable.NavigationView_headerLayout; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v2, v0);
        v0 = result;
        if (v0 == null) goto L_0200;
        v0 = com.google.android.material.R$styleable.NavigationView_headerLayout; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v2, v0, v8);
        v0 = result;
        // virtual: com.google.android.material.navigation.NavigationView.inflateHeaderView -> android.view.View
        result = com.google.android.material.navigation.NavigationView.inflateHeaderView(v11, v0);
        androidx.appcompat.widget.TintTypedArray.recycle(v2);
        return;
    }

    private android.content.res.ColorStateList createDefaultColorStateList(int p0) {
        v12 = this;
        v13 = p0;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        // virtual: com.google.android.material.navigation.NavigationView.getContext -> android.content.Context
        result = com.google.android.material.navigation.NavigationView.getContext(v12);
        v1 = result;
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v1);
        v1 = result;
        v2 = 1;
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v1, v13, v0, v2);
        v1 = result;
        v3 = 0;
        if (v1 != null) goto L_0034;
        return v3;
        // virtual: com.google.android.material.navigation.NavigationView.getContext -> android.content.Context
        result = com.google.android.material.navigation.NavigationView.getContext(v12);
        v1 = result;
        v4 = v0.resourceId; // int
        // static: androidx.appcompat.content.res.AppCompatResources.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.content.res.AppCompatResources.getColorStateList(v1, v4);
        v1 = result;
        // virtual: com.google.android.material.navigation.NavigationView.getContext -> android.content.Context
        result = com.google.android.material.navigation.NavigationView.getContext(v12);
        v4 = result;
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v4);
        v4 = result;
        v5 = androidx.appcompat.R$attr.colorPrimary; // static int
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v4, v5, v0, v2);
        v4 = result;
        if (v4 != null) goto L_006a;
        return v3;
        v3 = v0.data; // int
        // virtual: android.content.res.ColorStateList.getDefaultColor -> int
        result = android.content.res.ColorStateList.getDefaultColor(v1);
        v4 = result;
        v5 = new android.content.res.ColorStateList();
        v6 = 3;
        v7 = new int[v6];
        v8 = com.google.android.material.navigation.NavigationView.DISABLED_STATE_SET; // static int[]
        v9 = 0;
        v0[v7] = v8;
        v10 = com.google.android.material.navigation.NavigationView.CHECKED_STATE_SET; // static int[]
        v0[v7] = v10;
        v10 = com.google.android.material.navigation.NavigationView.EMPTY_STATE_SET; // static int[]
        v11 = 2;
        v0[v7] = v10;
        v6 = new int[v6];
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v1, v8, v4);
        v8 = result;
        v0[v6] = v8;
        v0[v6] = v3;
        v0[v6] = v4;
        v5 = /* new android.content.res.ColorStateList(v7, v6); */ android.content.res.ColorStateList.<init>(v5, v7, v6);
        return v5;
    }

    private android.view.MenuInflater getMenuInflater() {
        v2 = this;
        v0 = v2.menuInflater; // android.view.MenuInflater
        if (v0 != null) goto L_0022;
        v0 = new androidx.appcompat.view.SupportMenuInflater();
        // virtual: com.google.android.material.navigation.NavigationView.getContext -> android.content.Context
        result = com.google.android.material.navigation.NavigationView.getContext(v2);
        v1 = result;
        v0 = /* new androidx.appcompat.view.SupportMenuInflater(v1); */ androidx.appcompat.view.SupportMenuInflater.<init>(v0, v1);
        v2.menuInflater = v0; // android.view.MenuInflater
        v0 = v2.menuInflater; // android.view.MenuInflater
        return v0;
    }

    public void method_41411() {
        v1 = this;
        v2 = v7;
        v0 = v1.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        com.google.android.material.internal.NavigationMenuPresenter.addHeaderView(v0, v2);
        return;
    }

    public void method_41414() {
        v1 = this;
        v0 = v1.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        // virtual: com.google.android.material.internal.NavigationMenuPresenter.getCheckedItem -> androidx.appcompat.view.menu.MenuItemImpl
        result = com.google.android.material.internal.NavigationMenuPresenter.getCheckedItem(v0);
        v0 = result;
        return v0;
    }

    public void method_41416() {
        v1 = this;
        v0 = v1.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        // virtual: com.google.android.material.internal.NavigationMenuPresenter.getHeaderCount -> int
        result = com.google.android.material.internal.NavigationMenuPresenter.getHeaderCount(v0);
        v0 = result;
        return v0;
    }

    public void method_41417() {
        v1 = this;
        v2 = v7;
        v0 = v1.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        // virtual: com.google.android.material.internal.NavigationMenuPresenter.getHeaderView -> android.view.View
        result = com.google.android.material.internal.NavigationMenuPresenter.getHeaderView(v0, v2);
        v0 = result;
        return v0;
    }

    public void method_41418() {
        v1 = this;
        v0 = v1.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        // virtual: com.google.android.material.internal.NavigationMenuPresenter.getItemBackground -> android.graphics.drawable.Drawable
        result = com.google.android.material.internal.NavigationMenuPresenter.getItemBackground(v0);
        v0 = result;
        return v0;
    }

    public void method_41419() {
        v1 = this;
        v0 = v1.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        // virtual: com.google.android.material.internal.NavigationMenuPresenter.getItemHorizontalPadding -> int
        result = com.google.android.material.internal.NavigationMenuPresenter.getItemHorizontalPadding(v0);
        v0 = result;
        return v0;
    }

    public void method_41420() {
        v1 = this;
        v0 = v1.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        // virtual: com.google.android.material.internal.NavigationMenuPresenter.getItemIconPadding -> int
        result = com.google.android.material.internal.NavigationMenuPresenter.getItemIconPadding(v0);
        v0 = result;
        return v0;
    }

    public void method_41421() {
        v1 = this;
        v0 = v1.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        // virtual: com.google.android.material.internal.NavigationMenuPresenter.getItemTintList -> android.content.res.ColorStateList
        result = com.google.android.material.internal.NavigationMenuPresenter.getItemTintList(v0);
        v0 = result;
        return v0;
    }

    public void method_41422() {
        v1 = this;
        v0 = v1.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        // virtual: com.google.android.material.internal.NavigationMenuPresenter.getItemTextColor -> android.content.res.ColorStateList
        result = com.google.android.material.internal.NavigationMenuPresenter.getItemTextColor(v0);
        v0 = result;
        return v0;
    }

    public void method_41423() {
        v1 = this;
        v0 = v1.menu; // com.google.android.material.internal.NavigationMenu
        return v0;
    }

    public void method_41426() {
        v1 = this;
        v2 = v7;
        v0 = v1.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        // virtual: com.google.android.material.internal.NavigationMenuPresenter.inflateHeaderView -> android.view.View
        result = com.google.android.material.internal.NavigationMenuPresenter.inflateHeaderView(v0, v2);
        v0 = result;
        return v0;
    }

    public void method_41427() {
        v2 = this;
        v3 = v8;
        v0 = v2.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        v1 = 1;
        com.google.android.material.internal.NavigationMenuPresenter.setUpdateSuspended(v0, v1);
        // direct: com.google.android.material.navigation.NavigationView.getMenuInflater -> android.view.MenuInflater
        result = com.google.android.material.navigation.NavigationView.getMenuInflater(v2);
        v0 = result;
        v1 = v2.menu; // com.google.android.material.internal.NavigationMenu
        android.view.MenuInflater.inflate(v0, v3, v1);
        v0 = v2.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        v1 = 0;
        com.google.android.material.internal.NavigationMenuPresenter.setUpdateSuspended(v0, v1);
        v0 = v2.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        com.google.android.material.internal.NavigationMenuPresenter.updateMenuView(v0, v1);
        return;
    }

    protected void method_41428() {
        v1 = this;
        v2 = v7;
        v0 = v1.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        com.google.android.material.internal.NavigationMenuPresenter.dispatchApplyWindowInsets(v0, v2);
        return;
    }

    protected void method_41429() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v4);
        v0 = result;
        v1 = 2.0f; // 0x40000000
        switch (v0) { /* packed/sparse-switch */ }
        goto L_0056;
        goto L_0056;
        v0 = v3.maxWidth; // int
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v0, v1);
        v4 = result;
        goto L_0056;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v4);
        v0 = result;
        v2 = v3.maxWidth; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v0, v2);
        v0 = result;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v0, v1);
        v4 = result;
        com.google.android.material.internal.ScrimInsetsFrameLayout.onMeasure(v3, v4, v5);
        return;
        v0 = v32768;
        return v0;
        v0 = v0;
        v0 = v0;
    }

    protected void method_41430() {
        v3 = this;
        v4 = v9;
        v0 = (v4 instanceof com.google.android.material.navigation.NavigationView$SavedState) ? 1 : 0;
        if (v0 != null) goto L_0018;
        com.google.android.material.internal.ScrimInsetsFrameLayout.onRestoreInstanceState(v3, v4);
        return;
        v0 = v4;
        v0 = (com.google.android.material.navigation.NavigationView$SavedState) v0;
        // virtual: com.google.android.material.navigation.NavigationView$SavedState.getSuperState -> android.os.Parcelable
        result = com.google.android.material.navigation.NavigationView$SavedState.getSuperState(v0);
        v1 = result;
        com.google.android.material.internal.ScrimInsetsFrameLayout.onRestoreInstanceState(v3, v1);
        v1 = v3.menu; // com.google.android.material.internal.NavigationMenu
        v2 = v0.menuState; // android.os.Bundle
        com.google.android.material.internal.NavigationMenu.restorePresenterStates(v1, v2);
        return;
    }

    protected void method_41431() {
        v4 = this;
        // super: com.google.android.material.internal.ScrimInsetsFrameLayout.onSaveInstanceState -> android.os.Parcelable
        result = com.google.android.material.internal.ScrimInsetsFrameLayout.onSaveInstanceState(v4);
        v0 = result;
        v1 = new com.google.android.material.navigation.NavigationView$SavedState();
        v1 = /* new com.google.android.material.navigation.NavigationView$SavedState(v0); */ com.google.android.material.navigation.NavigationView$SavedState.<init>(v1, v0);
        v2 = new android.os.Bundle();
        v2 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v2);
        v1.menuState = v2; // android.os.Bundle
        v2 = v4.menu; // com.google.android.material.internal.NavigationMenu
        v3 = v1.menuState; // android.os.Bundle
        com.google.android.material.internal.NavigationMenu.savePresenterStates(v2, v3);
        return v1;
    }

    public void method_41432() {
        v1 = this;
        v2 = v7;
        v0 = v1.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        com.google.android.material.internal.NavigationMenuPresenter.removeHeaderView(v0, v2);
        return;
    }

    public void method_41433() {
        v3 = this;
        v4 = v9;
        v0 = v3.menu; // com.google.android.material.internal.NavigationMenu
        // virtual: com.google.android.material.internal.NavigationMenu.findItem -> android.view.MenuItem
        result = com.google.android.material.internal.NavigationMenu.findItem(v0, v4);
        v0 = result;
        if (v0 == null) goto L_0028;
        v1 = v3.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        v2 = v0;
        v2 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        com.google.android.material.internal.NavigationMenuPresenter.setCheckedItem(v1, v2);
        return;
    }

    public void method_41434() {
        v3 = this;
        v4 = v9;
        v0 = v3.menu; // com.google.android.material.internal.NavigationMenu
        // interface: android.view.MenuItem.getItemId -> int
        result = android.view.MenuItem.getItemId(v4);
        v1 = result;
        // virtual: com.google.android.material.internal.NavigationMenu.findItem -> android.view.MenuItem
        result = com.google.android.material.internal.NavigationMenu.findItem(v0, v1);
        v0 = result;
        if (v0 == null) goto L_0032;
        v1 = v3.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        v2 = v0;
        v2 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        com.google.android.material.internal.NavigationMenuPresenter.setCheckedItem(v1, v2);
        return;
        v1 = new java.lang.IllegalArgumentException();
        v2 = "Called setCheckedItem(MenuItem) with an item that is not in the current menu.";
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
    }

    public void method_41435() {
        v1 = this;
        v2 = v7;
        v0 = v1.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        com.google.android.material.internal.NavigationMenuPresenter.setItemBackground(v0, v2);
        return;
    }

    public void method_41436() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.navigation.NavigationView.getContext -> android.content.Context
        result = com.google.android.material.navigation.NavigationView.getContext(v1);
        v0 = result;
        // static: androidx.core.content.ContextCompat.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.content.ContextCompat.getDrawable(v0, v2);
        v0 = result;
        com.google.android.material.navigation.NavigationView.setItemBackground(v1, v0);
        return;
    }

    public void method_41437() {
        v1 = this;
        v2 = v7;
        v0 = v1.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        com.google.android.material.internal.NavigationMenuPresenter.setItemHorizontalPadding(v0, v2);
        return;
    }

    public void method_41438() {
        v2 = this;
        v3 = v8;
        v0 = v2.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        // virtual: com.google.android.material.navigation.NavigationView.getResources -> android.content.res.Resources
        result = com.google.android.material.navigation.NavigationView.getResources(v2);
        v1 = result;
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v1, v3);
        v1 = result;
        com.google.android.material.internal.NavigationMenuPresenter.setItemHorizontalPadding(v0, v1);
        return;
    }

    public void method_41439() {
        v1 = this;
        v2 = v7;
        v0 = v1.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        com.google.android.material.internal.NavigationMenuPresenter.setItemIconPadding(v0, v2);
        return;
    }

    public void method_41440() {
        v2 = this;
        v3 = v8;
        v0 = v2.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        // virtual: com.google.android.material.navigation.NavigationView.getResources -> android.content.res.Resources
        result = com.google.android.material.navigation.NavigationView.getResources(v2);
        v1 = result;
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v1, v3);
        v1 = result;
        com.google.android.material.internal.NavigationMenuPresenter.setItemIconPadding(v0, v1);
        return;
    }

    public void method_41441() {
        v1 = this;
        v2 = v7;
        v0 = v1.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        com.google.android.material.internal.NavigationMenuPresenter.setItemIconTintList(v0, v2);
        return;
    }

    public void method_41442() {
        v1 = this;
        v2 = v7;
        v0 = v1.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        com.google.android.material.internal.NavigationMenuPresenter.setItemTextAppearance(v0, v2);
        return;
    }

    public void method_41443() {
        v1 = this;
        v2 = v7;
        v0 = v1.presenter; // com.google.android.material.internal.NavigationMenuPresenter
        com.google.android.material.internal.NavigationMenuPresenter.setItemTextColor(v0, v2);
        return;
    }

    public void method_41444() {
        v0 = this;
        v1 = v6;
        v0.listener = v1; // com.google.android.material.navigation.NavigationView$OnNavigationItemSelectedListener
        return;
    }

}
