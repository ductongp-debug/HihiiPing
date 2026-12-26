package com.google.android.material.bottomnavigation;

// Decompiled from: Lcom/google/android/material/bottomnavigation/BottomNavigationView;
public class BottomNavigationView extends android.widget.FrameLayout {

    // --- Static Fields ---
    private static final int MENU_PRESENTER_ID;

    // --- Instance Fields ---
    private final androidx.appcompat.view.menu.MenuBuilder menu;
    private android.view.MenuInflater menuInflater;
    private final com.google.android.material.bottomnavigation.BottomNavigationMenuView menuView;
    private final com.google.android.material.bottomnavigation.BottomNavigationPresenter presenter;
    private com.google.android.material.bottomnavigation.BottomNavigationView$OnNavigationItemReselectedListener reselectedListener;
    private com.google.android.material.bottomnavigation.BottomNavigationView$OnNavigationItemSelectedListener selectedListener;

    public void BottomNavigationView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.bottomnavigation.BottomNavigationView(v2, v0); */ com.google.android.material.bottomnavigation.BottomNavigationView.<init>(v1, v2, v0);
        return;
    }

    public void BottomNavigationView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = com.google.android.material.R$attr.bottomNavigationStyle; // static int
        v1 = /* new com.google.android.material.bottomnavigation.BottomNavigationView(v2, v3, v0); */ com.google.android.material.bottomnavigation.BottomNavigationView.<init>(v1, v2, v3, v0);
        return;
    }

    public void BottomNavigationView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v12 = this;
        v13 = p0;
        v14 = p1;
        v15 = p2;
        v12 = /* new android.widget.FrameLayout(v13, v14, v15); */ android.widget.FrameLayout.<init>(v12, v13, v14, v15);
        v0 = new com.google.android.material.bottomnavigation.BottomNavigationPresenter();
        v0 = /* new com.google.android.material.bottomnavigation.BottomNavigationPresenter(); */ com.google.android.material.bottomnavigation.BottomNavigationPresenter.<init>(v0);
        v12.presenter = v0; // com.google.android.material.bottomnavigation.BottomNavigationPresenter
        v1 = new com.google.android.material.bottomnavigation.BottomNavigationMenu();
        v1 = /* new com.google.android.material.bottomnavigation.BottomNavigationMenu(v13); */ com.google.android.material.bottomnavigation.BottomNavigationMenu.<init>(v1, v13);
        v12.menu = v1; // androidx.appcompat.view.menu.MenuBuilder
        v2 = new com.google.android.material.bottomnavigation.BottomNavigationMenuView();
        v2 = /* new com.google.android.material.bottomnavigation.BottomNavigationMenuView(v13); */ com.google.android.material.bottomnavigation.BottomNavigationMenuView.<init>(v2, v13);
        v12.menuView = v2; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        v3 = new android.widget.FrameLayout$LayoutParams();
        v4 = -2;
        v3 = /* new android.widget.FrameLayout$LayoutParams(v4, v4); */ android.widget.FrameLayout$LayoutParams.<init>(v3, v4, v4);
        v4 = 17;
        v3.gravity = v4; // int
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.setLayoutParams(v2, v3);
        com.google.android.material.bottomnavigation.BottomNavigationPresenter.setBottomNavigationMenuView(v0, v2);
        v4 = 1;
        com.google.android.material.bottomnavigation.BottomNavigationPresenter.setId(v0, v4);
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.setPresenter(v2, v0);
        androidx.appcompat.view.menu.MenuBuilder.addMenuPresenter(v1, v0);
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationView.getContext -> android.content.Context
        result = com.google.android.material.bottomnavigation.BottomNavigationView.getContext(v12);
        v5 = result;
        com.google.android.material.bottomnavigation.BottomNavigationPresenter.initForMenu(v0, v5, v1);
        v8 = com.google.android.material.R$styleable.BottomNavigationView; // static int[]
        v10 = com.google.android.material.R$style.Widget_Design_BottomNavigationView; // static int
        v0 = 2;
        v11 = new int[v0];
        v0 = com.google.android.material.R$styleable.BottomNavigationView_itemTextAppearanceInactive; // static int
        v5 = 0;
        v0[v11] = v0;
        v0 = com.google.android.material.R$styleable.BottomNavigationView_itemTextAppearanceActive; // static int
        v0[v11] = v0;
        v6 = v13;
        v7 = v14;
        v9 = v15;
        result = com.google.android.material.internal.ThemeEnforcement.obtainTintedStyledAttributes(v6, v7, v8, v9, v10, v11); // androidx.appcompat.widget.TintTypedArray
        v0 = result;
        v6 = com.google.android.material.R$styleable.BottomNavigationView_itemIconTint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v6);
        v6 = result;
        if (v6 == null) goto L_00d6;
        v6 = com.google.android.material.R$styleable.BottomNavigationView_itemIconTint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.TintTypedArray.getColorStateList(v0, v6);
        v6 = result;
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.setIconTintList(v2, v6);
        goto L_00ea;
        v6 = 16842808;
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.createDefaultColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.createDefaultColorStateList(v2, v6);
        v6 = result;
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.setIconTintList(v2, v6);
        v6 = com.google.android.material.R$styleable.BottomNavigationView_itemIconSize; // static int
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationView.getResources -> android.content.res.Resources
        result = com.google.android.material.bottomnavigation.BottomNavigationView.getResources(v12);
        v7 = result;
        v8 = com.google.android.material.R$dimen.design_bottom_navigation_icon_size; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v7, v8);
        v7 = result;
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize(v0, v6, v7);
        v6 = result;
        com.google.android.material.bottomnavigation.BottomNavigationView.setItemIconSize(v12, v6);
        v6 = com.google.android.material.R$styleable.BottomNavigationView_itemTextAppearanceInactive; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v6);
        v6 = result;
        if (v6 == null) goto L_0132;
        v6 = com.google.android.material.R$styleable.BottomNavigationView_itemTextAppearanceInactive; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v0, v6, v5);
        v6 = result;
        com.google.android.material.bottomnavigation.BottomNavigationView.setItemTextAppearanceInactive(v12, v6);
        v6 = com.google.android.material.R$styleable.BottomNavigationView_itemTextAppearanceActive; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v6);
        v6 = result;
        if (v6 == null) goto L_0154;
        v6 = com.google.android.material.R$styleable.BottomNavigationView_itemTextAppearanceActive; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v0, v6, v5);
        v6 = result;
        com.google.android.material.bottomnavigation.BottomNavigationView.setItemTextAppearanceActive(v12, v6);
        v6 = com.google.android.material.R$styleable.BottomNavigationView_itemTextColor; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v6);
        v6 = result;
        if (v6 == null) goto L_0176;
        v6 = com.google.android.material.R$styleable.BottomNavigationView_itemTextColor; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.TintTypedArray.getColorStateList(v0, v6);
        v6 = result;
        com.google.android.material.bottomnavigation.BottomNavigationView.setItemTextColor(v12, v6);
        v6 = com.google.android.material.R$styleable.BottomNavigationView_elevation; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v6);
        v6 = result;
        if (v6 == null) goto L_019a;
        v6 = com.google.android.material.R$styleable.BottomNavigationView_elevation; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize(v0, v6, v5);
        v6 = result;
        v6 = (float) v6;
        androidx.core.view.ViewCompat.setElevation(v12, v6);
        v6 = com.google.android.material.R$styleable.BottomNavigationView_labelVisibilityMode; // static int
        v7 = -1;
        // virtual: androidx.appcompat.widget.TintTypedArray.getInteger -> int
        result = androidx.appcompat.widget.TintTypedArray.getInteger(v0, v6, v7);
        v6 = result;
        com.google.android.material.bottomnavigation.BottomNavigationView.setLabelVisibilityMode(v12, v6);
        v6 = com.google.android.material.R$styleable.BottomNavigationView_itemHorizontalTranslationEnabled; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getBoolean -> boolean
        result = androidx.appcompat.widget.TintTypedArray.getBoolean(v0, v6, v4);
        v4 = result;
        com.google.android.material.bottomnavigation.BottomNavigationView.setItemHorizontalTranslationEnabled(v12, v4);
        v4 = com.google.android.material.R$styleable.BottomNavigationView_itemBackground; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v0, v4, v5);
        v4 = result;
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.setItemBackgroundRes(v2, v4);
        v6 = com.google.android.material.R$styleable.BottomNavigationView_menu; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v6);
        v6 = result;
        if (v6 == null) goto L_01f4;
        v6 = com.google.android.material.R$styleable.BottomNavigationView_menu; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v0, v6, v5);
        v5 = result;
        com.google.android.material.bottomnavigation.BottomNavigationView.inflateMenu(v12, v5);
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        com.google.android.material.bottomnavigation.BottomNavigationView.addView(v12, v2, v3);
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v5 = 21;
        if (v2 >= v5) goto L_0212;
        com.google.android.material.bottomnavigation.BottomNavigationView.addCompatibilityTopDivider(v12, v13);
        v2 = new com.google.android.material.bottomnavigation.BottomNavigationView$1();
        v2 = /* new com.google.android.material.bottomnavigation.BottomNavigationView$1(v12); */ com.google.android.material.bottomnavigation.BottomNavigationView$1.<init>(v2, v12);
        androidx.appcompat.view.menu.MenuBuilder.setCallback(v1, v2);
        return;
    }

    static com.google.android.material.bottomnavigation.BottomNavigationView$OnNavigationItemReselectedListener access$000(com.google.android.material.bottomnavigation.BottomNavigationView p0) {
        v1 = p0;
        v0 = v1.reselectedListener; // com.google.android.material.bottomnavigation.BottomNavigationView$OnNavigationItemReselectedListener
        return v0;
    }

    static com.google.android.material.bottomnavigation.BottomNavigationView$OnNavigationItemSelectedListener access$100(com.google.android.material.bottomnavigation.BottomNavigationView p0) {
        v1 = p0;
        v0 = v1.selectedListener; // com.google.android.material.bottomnavigation.BottomNavigationView$OnNavigationItemSelectedListener
        return v0;
    }

    private void addCompatibilityTopDivider(android.content.Context p0) {
        v4 = this;
        v5 = p0;
        v0 = new android.view.View();
        v0 = /* new android.view.View(v5); */ android.view.View.<init>(v0, v5);
        v1 = com.google.android.material.R$color.design_bottom_navigation_shadow_color; // static int
        // static: androidx.core.content.ContextCompat.getColor -> int
        result = androidx.core.content.ContextCompat.getColor(v5, v1);
        v1 = result;
        android.view.View.setBackgroundColor(v0, v1);
        v1 = new android.widget.FrameLayout$LayoutParams();
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationView.getResources -> android.content.res.Resources
        result = com.google.android.material.bottomnavigation.BottomNavigationView.getResources(v4);
        v2 = result;
        v3 = com.google.android.material.R$dimen.design_bottom_navigation_shadow_height; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v2, v3);
        v2 = result;
        v3 = -1;
        v1 = /* new android.widget.FrameLayout$LayoutParams(v3, v2); */ android.widget.FrameLayout$LayoutParams.<init>(v1, v3, v2);
        android.view.View.setLayoutParams(v0, v1);
        com.google.android.material.bottomnavigation.BottomNavigationView.addView(v4, v0);
        return;
    }

    private android.view.MenuInflater getMenuInflater() {
        v2 = this;
        v0 = v2.menuInflater; // android.view.MenuInflater
        if (v0 != null) goto L_0022;
        v0 = new androidx.appcompat.view.SupportMenuInflater();
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationView.getContext -> android.content.Context
        result = com.google.android.material.bottomnavigation.BottomNavigationView.getContext(v2);
        v1 = result;
        v0 = /* new androidx.appcompat.view.SupportMenuInflater(v1); */ androidx.appcompat.view.SupportMenuInflater.<init>(v0, v1);
        v2.menuInflater = v0; // android.view.MenuInflater
        v0 = v2.menuInflater; // android.view.MenuInflater
        return v0;
    }

    public void method_38360() {
        v1 = this;
        v0 = v1.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getItemBackground -> android.graphics.drawable.Drawable
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getItemBackground(v0);
        v0 = result;
        return v0;
    }

    public void method_38361() {
        v1 = this;
        v0 = v1.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getItemBackgroundRes -> int
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getItemBackgroundRes(v0);
        v0 = result;
        return v0;
    }

    public void method_38362() {
        v1 = this;
        v0 = v1.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getItemIconSize -> int
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getItemIconSize(v0);
        v0 = result;
        return v0;
    }

    public void method_38363() {
        v1 = this;
        v0 = v1.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getIconTintList -> android.content.res.ColorStateList
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getIconTintList(v0);
        v0 = result;
        return v0;
    }

    public void method_38364() {
        v1 = this;
        v0 = v1.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getItemTextAppearanceActive -> int
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getItemTextAppearanceActive(v0);
        v0 = result;
        return v0;
    }

    public void method_38365() {
        v1 = this;
        v0 = v1.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getItemTextAppearanceInactive -> int
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getItemTextAppearanceInactive(v0);
        v0 = result;
        return v0;
    }

    public void method_38366() {
        v1 = this;
        v0 = v1.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getItemTextColor -> android.content.res.ColorStateList
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getItemTextColor(v0);
        v0 = result;
        return v0;
    }

    public void method_38367() {
        v1 = this;
        v0 = v1.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getLabelVisibilityMode -> int
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getLabelVisibilityMode(v0);
        v0 = result;
        return v0;
    }

    public void method_38368() {
        v1 = this;
        v0 = 5;
        return v0;
    }

    public void method_38369() {
        v1 = this;
        v0 = v1.menu; // androidx.appcompat.view.menu.MenuBuilder
        return v0;
    }

    public void method_38372() {
        v1 = this;
        v0 = v1.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getSelectedItemId -> int
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getSelectedItemId(v0);
        v0 = result;
        return v0;
    }

    public void method_38373() {
        v3 = this;
        v4 = v9;
        v0 = v3.presenter; // com.google.android.material.bottomnavigation.BottomNavigationPresenter
        v1 = 1;
        com.google.android.material.bottomnavigation.BottomNavigationPresenter.setUpdateSuspended(v0, v1);
        // direct: com.google.android.material.bottomnavigation.BottomNavigationView.getMenuInflater -> android.view.MenuInflater
        result = com.google.android.material.bottomnavigation.BottomNavigationView.getMenuInflater(v3);
        v0 = result;
        v2 = v3.menu; // androidx.appcompat.view.menu.MenuBuilder
        android.view.MenuInflater.inflate(v0, v4, v2);
        v0 = v3.presenter; // com.google.android.material.bottomnavigation.BottomNavigationPresenter
        v2 = 0;
        com.google.android.material.bottomnavigation.BottomNavigationPresenter.setUpdateSuspended(v0, v2);
        v0 = v3.presenter; // com.google.android.material.bottomnavigation.BottomNavigationPresenter
        com.google.android.material.bottomnavigation.BottomNavigationPresenter.updateMenuView(v0, v1);
        return;
    }

    public void method_38374() {
        v1 = this;
        v0 = v1.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.isItemHorizontalTranslationEnabled -> boolean
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.isItemHorizontalTranslationEnabled(v0);
        v0 = result;
        return v0;
    }

    protected void method_38375() {
        v3 = this;
        v4 = v9;
        v0 = (v4 instanceof com.google.android.material.bottomnavigation.BottomNavigationView$SavedState) ? 1 : 0;
        if (v0 != null) goto L_0018;
        android.widget.FrameLayout.onRestoreInstanceState(v3, v4);
        return;
        v0 = v4;
        v0 = (com.google.android.material.bottomnavigation.BottomNavigationView$SavedState) v0;
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationView$SavedState.getSuperState -> android.os.Parcelable
        result = com.google.android.material.bottomnavigation.BottomNavigationView$SavedState.getSuperState(v0);
        v1 = result;
        android.widget.FrameLayout.onRestoreInstanceState(v3, v1);
        v1 = v3.menu; // androidx.appcompat.view.menu.MenuBuilder
        v2 = v0.menuPresenterState; // android.os.Bundle
        androidx.appcompat.view.menu.MenuBuilder.restorePresenterStates(v1, v2);
        return;
    }

    protected void method_38376() {
        v4 = this;
        // super: android.widget.FrameLayout.onSaveInstanceState -> android.os.Parcelable
        result = android.widget.FrameLayout.onSaveInstanceState(v4);
        v0 = result;
        v1 = new com.google.android.material.bottomnavigation.BottomNavigationView$SavedState();
        v1 = /* new com.google.android.material.bottomnavigation.BottomNavigationView$SavedState(v0); */ com.google.android.material.bottomnavigation.BottomNavigationView$SavedState.<init>(v1, v0);
        v2 = new android.os.Bundle();
        v2 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v2);
        v1.menuPresenterState = v2; // android.os.Bundle
        v2 = v4.menu; // androidx.appcompat.view.menu.MenuBuilder
        v3 = v1.menuPresenterState; // android.os.Bundle
        androidx.appcompat.view.menu.MenuBuilder.savePresenterStates(v2, v3);
        return v1;
    }

    public void method_38377() {
        v1 = this;
        v2 = v7;
        v0 = v1.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.setItemBackground(v0, v2);
        return;
    }

    public void method_38378() {
        v1 = this;
        v2 = v7;
        v0 = v1.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.setItemBackgroundRes(v0, v2);
        return;
    }

    public void method_38379() {
        v2 = this;
        v3 = v8;
        v0 = v2.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.isItemHorizontalTranslationEnabled -> boolean
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.isItemHorizontalTranslationEnabled(v0);
        v0 = result;
        if (v0 == v3) goto L_002e;
        v0 = v2.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.setItemHorizontalTranslationEnabled(v0, v3);
        v0 = v2.presenter; // com.google.android.material.bottomnavigation.BottomNavigationPresenter
        v1 = 0;
        com.google.android.material.bottomnavigation.BottomNavigationPresenter.updateMenuView(v0, v1);
        return;
    }

    public void method_38380() {
        v1 = this;
        v2 = v7;
        v0 = v1.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.setItemIconSize(v0, v2);
        return;
    }

    public void method_38381() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationView.getResources -> android.content.res.Resources
        result = com.google.android.material.bottomnavigation.BottomNavigationView.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v0, v2);
        v0 = result;
        com.google.android.material.bottomnavigation.BottomNavigationView.setItemIconSize(v1, v0);
        return;
    }

    public void method_38382() {
        v1 = this;
        v2 = v7;
        v0 = v1.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.setIconTintList(v0, v2);
        return;
    }

    public void method_38383() {
        v1 = this;
        v2 = v7;
        v0 = v1.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.setItemTextAppearanceActive(v0, v2);
        return;
    }

    public void method_38384() {
        v1 = this;
        v2 = v7;
        v0 = v1.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.setItemTextAppearanceInactive(v0, v2);
        return;
    }

    public void method_38385() {
        v1 = this;
        v2 = v7;
        v0 = v1.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.setItemTextColor(v0, v2);
        return;
    }

    public void method_38386() {
        v2 = this;
        v3 = v8;
        v0 = v2.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getLabelVisibilityMode -> int
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getLabelVisibilityMode(v0);
        v0 = result;
        if (v0 == v3) goto L_002e;
        v0 = v2.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.setLabelVisibilityMode(v0, v3);
        v0 = v2.presenter; // com.google.android.material.bottomnavigation.BottomNavigationPresenter
        v1 = 0;
        com.google.android.material.bottomnavigation.BottomNavigationPresenter.updateMenuView(v0, v1);
        return;
    }

    public void method_38387() {
        v0 = this;
        v1 = v6;
        v0.reselectedListener = v1; // com.google.android.material.bottomnavigation.BottomNavigationView$OnNavigationItemReselectedListener
        return;
    }

    public void method_38388() {
        v0 = this;
        v1 = v6;
        v0.selectedListener = v1; // com.google.android.material.bottomnavigation.BottomNavigationView$OnNavigationItemSelectedListener
        return;
    }

    public void method_38389() {
        v4 = this;
        v5 = v10;
        v0 = v4.menu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.findItem -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuBuilder.findItem(v0, v5);
        v0 = result;
        if (v0 == null) goto L_0036;
        v1 = v4.menu; // androidx.appcompat.view.menu.MenuBuilder
        v2 = v4.presenter; // com.google.android.material.bottomnavigation.BottomNavigationPresenter
        v3 = 0;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.performItemAction -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.performItemAction(v1, v0, v2, v3);
        v1 = result;
        if (v1 != null) goto L_0036;
        v1 = 1;
        // interface: android.view.MenuItem.setChecked -> android.view.MenuItem
        result = android.view.MenuItem.setChecked(v0, v1);
        return;
    }

}
