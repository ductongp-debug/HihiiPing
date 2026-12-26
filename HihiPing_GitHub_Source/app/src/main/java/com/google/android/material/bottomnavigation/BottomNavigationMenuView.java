package com.google.android.material.bottomnavigation;

// Decompiled from: Lcom/google/android/material/bottomnavigation/BottomNavigationMenuView;
public class BottomNavigationMenuView extends android.view.ViewGroup implements androidx.appcompat.view.menu.MenuView {

    // --- Static Fields ---
    private static final long ACTIVE_ANIMATION_DURATION_MS;
    private static final int[] CHECKED_STATE_SET;
    private static final int[] DISABLED_STATE_SET;

    // --- Instance Fields ---
    private final int activeItemMaxWidth;
    private final int activeItemMinWidth;
    private com.google.android.material.bottomnavigation.BottomNavigationItemView[] buttons;
    private final int inactiveItemMaxWidth;
    private final int inactiveItemMinWidth;
    private android.graphics.drawable.Drawable itemBackground;
    private int itemBackgroundRes;
    private final int itemHeight;
    private boolean itemHorizontalTranslationEnabled;
    private int itemIconSize;
    private android.content.res.ColorStateList itemIconTint;
    private final androidx.core.util.Pools$Pool itemPool;
    private int itemTextAppearanceActive;
    private int itemTextAppearanceInactive;
    private final android.content.res.ColorStateList itemTextColorDefault;
    private android.content.res.ColorStateList itemTextColorFromUser;
    private int labelVisibilityMode;
    private androidx.appcompat.view.menu.MenuBuilder menu;
    private final android.view.View$OnClickListener onClickListener;
    private com.google.android.material.bottomnavigation.BottomNavigationPresenter presenter;
    private int selectedItemId;
    private int selectedItemPosition;
    private final androidx.transition.TransitionSet set;
    private int[] tempChildWidths;

    static {
        v0 = 1;
        v1 = new int[v0];
        v2 = 16842912;
        v3 = 0;
        v0[v1] = v2;
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.CHECKED_STATE_SET = v1; // static int[]
        v0 = new int[v0];
        v1 = -16842910;
        v0[v0] = v1;
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.DISABLED_STATE_SET = v0; // static int[]
        return;
    }

    public void BottomNavigationMenuView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.bottomnavigation.BottomNavigationMenuView(v2, v0); */ com.google.android.material.bottomnavigation.BottomNavigationMenuView.<init>(v1, v2, v0);
        return;
    }

    public void BottomNavigationMenuView(android.content.Context p0, android.util.AttributeSet p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v6 = /* new android.view.ViewGroup(v7, v8); */ android.view.ViewGroup.<init>(v6, v7, v8);
        v0 = new androidx.core.util.Pools$SynchronizedPool();
        v1 = 5;
        v0 = /* new androidx.core.util.Pools$SynchronizedPool(v1); */ androidx.core.util.Pools$SynchronizedPool.<init>(v0, v1);
        v6.itemPool = v0; // androidx.core.util.Pools$Pool
        v0 = 0;
        v6.selectedItemId = v0; // int
        v6.selectedItemPosition = v0; // int
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getResources -> android.content.res.Resources
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getResources(v6);
        v2 = result;
        v3 = com.google.android.material.R$dimen.design_bottom_navigation_item_max_width; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v2, v3);
        v3 = result;
        v6.inactiveItemMaxWidth = v3; // int
        v3 = com.google.android.material.R$dimen.design_bottom_navigation_item_min_width; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v2, v3);
        v3 = result;
        v6.inactiveItemMinWidth = v3; // int
        v3 = com.google.android.material.R$dimen.design_bottom_navigation_active_item_max_width; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v2, v3);
        v3 = result;
        v6.activeItemMaxWidth = v3; // int
        v3 = com.google.android.material.R$dimen.design_bottom_navigation_active_item_min_width; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v2, v3);
        v3 = result;
        v6.activeItemMinWidth = v3; // int
        v3 = com.google.android.material.R$dimen.design_bottom_navigation_height; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v2, v3);
        v3 = result;
        v6.itemHeight = v3; // int
        v3 = 16842808;
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.createDefaultColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.createDefaultColorStateList(v6, v3);
        v3 = result;
        v6.itemTextColorDefault = v3; // android.content.res.ColorStateList
        v3 = new androidx.transition.AutoTransition();
        v3 = /* new androidx.transition.AutoTransition(); */ androidx.transition.AutoTransition.<init>(v3);
        v6.set = v3; // androidx.transition.TransitionSet
        // virtual: androidx.transition.TransitionSet.setOrdering -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.setOrdering(v3, v0);
        v4 = 115L;
        // virtual: androidx.transition.TransitionSet.setDuration -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.setDuration(v3, v4, v5);
        v0 = new androidx.interpolator.view.animation.FastOutSlowInInterpolator();
        v0 = /* new androidx.interpolator.view.animation.FastOutSlowInInterpolator(); */ androidx.interpolator.view.animation.FastOutSlowInInterpolator.<init>(v0);
        // virtual: androidx.transition.TransitionSet.setInterpolator -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.setInterpolator(v3, v0);
        v0 = new com.google.android.material.internal.TextScale();
        v0 = /* new com.google.android.material.internal.TextScale(); */ com.google.android.material.internal.TextScale.<init>(v0);
        // virtual: androidx.transition.TransitionSet.addTransition -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.addTransition(v3, v0);
        v0 = new com.google.android.material.bottomnavigation.BottomNavigationMenuView$1();
        v0 = /* new com.google.android.material.bottomnavigation.BottomNavigationMenuView$1(v6); */ com.google.android.material.bottomnavigation.BottomNavigationMenuView$1.<init>(v0, v6);
        v6.onClickListener = v0; // android.view.View$OnClickListener
        v0 = new int[v1];
        v6.tempChildWidths = v0; // int[]
        return;
    }

    static com.google.android.material.bottomnavigation.BottomNavigationPresenter access$000(com.google.android.material.bottomnavigation.BottomNavigationMenuView p0) {
        v1 = p0;
        v0 = v1.presenter; // com.google.android.material.bottomnavigation.BottomNavigationPresenter
        return v0;
    }

    static androidx.appcompat.view.menu.MenuBuilder access$100(com.google.android.material.bottomnavigation.BottomNavigationMenuView p0) {
        v1 = p0;
        v0 = v1.menu; // androidx.appcompat.view.menu.MenuBuilder
        return v0;
    }

    private com.google.android.material.bottomnavigation.BottomNavigationItemView getNewItem() {
        v3 = this;
        v0 = v3.itemPool; // androidx.core.util.Pools$Pool
        // interface: androidx.core.util.Pools$Pool.acquire -> java.lang.Object
        result = androidx.core.util.Pools$Pool.acquire(v0);
        v0 = result;
        v0 = (com.google.android.material.bottomnavigation.BottomNavigationItemView) v0;
        if (v0 != null) goto L_002c;
        v1 = new com.google.android.material.bottomnavigation.BottomNavigationItemView();
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getContext -> android.content.Context
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getContext(v3);
        v2 = result;
        v1 = /* new com.google.android.material.bottomnavigation.BottomNavigationItemView(v2); */ com.google.android.material.bottomnavigation.BottomNavigationItemView.<init>(v1, v2);
        v0 = v1;
        return v0;
    }

    private boolean isShifting(int p0, int p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v0 = 1;
        v1 = 0;
        v2 = -1;
        if (v4 != v2) goto L_0020;
        v2 = 3;
        if (v5 <= v2) goto L_0028;
        goto L_0024;
        if (v4 != null) goto L_0028;
        goto L_002a;
        v0 = 0;
        return v0;
    }

    public void method_38189() {
        v6 = this;
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.removeAllViews(v6);
        v0 = v6.buttons; // com.google.android.material.bottomnavigation.BottomNavigationItemView[]
        v1 = 0;
        if (v0 == null) goto L_0036;
        v2 = v0.length;
        v3 = 0;
        if (v3 >= v2) goto L_0036;
        v4 = v0[v0];
        if (v4 == null) goto L_002e;
        v5 = v6.itemPool; // androidx.core.util.Pools$Pool
        // interface: androidx.core.util.Pools$Pool.release -> boolean
        result = androidx.core.util.Pools$Pool.release(v5, v4);
        v3 = v3 + 1;
        goto L_0018;
        v0 = v6.menu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.size -> int
        result = androidx.appcompat.view.menu.MenuBuilder.size(v0);
        v0 = result;
        if (v0 != null) goto L_0056;
        v6.selectedItemId = v1; // int
        v6.selectedItemPosition = v1; // int
        v0 = 0;
        v6.buttons = v0; // com.google.android.material.bottomnavigation.BottomNavigationItemView[]
        return;
        v0 = v6.menu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.size -> int
        result = androidx.appcompat.view.menu.MenuBuilder.size(v0);
        v0 = result;
        v0 = new com.google.android.material.bottomnavigation.BottomNavigationItemView[v0];
        v6.buttons = v0; // com.google.android.material.bottomnavigation.BottomNavigationItemView[]
        v0 = v6.labelVisibilityMode; // int
        v2 = v6.menu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getVisibleItems -> java.util.ArrayList
        result = androidx.appcompat.view.menu.MenuBuilder.getVisibleItems(v2);
        v2 = result;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        // direct: com.google.android.material.bottomnavigation.BottomNavigationMenuView.isShifting -> boolean
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.isShifting(v6, v0, v2);
        v0 = result;
        v2 = 0;
        v3 = v6.menu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.size -> int
        result = androidx.appcompat.view.menu.MenuBuilder.size(v3);
        v3 = result;
        v4 = 1;
        if (v2 >= v3) goto L_0170;
        v3 = v6.presenter; // com.google.android.material.bottomnavigation.BottomNavigationPresenter
        com.google.android.material.bottomnavigation.BottomNavigationPresenter.setUpdateSuspended(v3, v4);
        v3 = v6.menu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getItem -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuBuilder.getItem(v3, v2);
        v3 = result;
        // interface: android.view.MenuItem.setCheckable -> android.view.MenuItem
        result = android.view.MenuItem.setCheckable(v3, v4);
        v3 = v6.presenter; // com.google.android.material.bottomnavigation.BottomNavigationPresenter
        com.google.android.material.bottomnavigation.BottomNavigationPresenter.setUpdateSuspended(v3, v1);
        // direct: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getNewItem -> com.google.android.material.bottomnavigation.BottomNavigationItemView
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getNewItem(v6);
        v3 = result;
        v4 = v6.buttons; // com.google.android.material.bottomnavigation.BottomNavigationItemView[]
        v0[v4] = v3;
        v4 = v6.itemIconTint; // android.content.res.ColorStateList
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setIconTintList(v3, v4);
        v4 = v6.itemIconSize; // int
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setIconSize(v3, v4);
        v4 = v6.itemTextColorDefault; // android.content.res.ColorStateList
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setTextColor(v3, v4);
        v4 = v6.itemTextAppearanceInactive; // int
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setTextAppearanceInactive(v3, v4);
        v4 = v6.itemTextAppearanceActive; // int
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setTextAppearanceActive(v3, v4);
        v4 = v6.itemTextColorFromUser; // android.content.res.ColorStateList
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setTextColor(v3, v4);
        v4 = v6.itemBackground; // android.graphics.drawable.Drawable
        if (v4 == null) goto L_0122;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setItemBackground(v3, v4);
        goto L_012c;
        v4 = v6.itemBackgroundRes; // int
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setItemBackground(v3, v4);
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setShifting(v3, v0);
        v4 = v6.labelVisibilityMode; // int
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setLabelVisibilityMode(v3, v4);
        v4 = v6.menu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getItem -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuBuilder.getItem(v4, v2);
        v4 = result;
        v4 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.initialize(v3, v4, v1);
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setItemPosition(v3, v2);
        v4 = v6.onClickListener; // android.view.View$OnClickListener
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setOnClickListener(v3, v4);
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.addView(v6, v3);
        v2 = v2 + 1;
        goto L_008c;
        v1 = v6.menu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.size -> int
        result = androidx.appcompat.view.menu.MenuBuilder.size(v1);
        v1 = result;
        v1 -= v4;
        v2 = v6.selectedItemPosition; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v1, v2);
        v1 = result;
        v6.selectedItemPosition = v1; // int
        v2 = v6.menu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getItem -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuBuilder.getItem(v2, v1);
        v1 = result;
        // interface: android.view.MenuItem.setChecked -> android.view.MenuItem
        result = android.view.MenuItem.setChecked(v1, v4);
        return;
    }

    public void method_38190() {
        v12 = this;
        v13 = v18;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getContext -> android.content.Context
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getContext(v12);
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
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getContext -> android.content.Context
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getContext(v12);
        v1 = result;
        v4 = v0.resourceId; // int
        // static: androidx.appcompat.content.res.AppCompatResources.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.content.res.AppCompatResources.getColorStateList(v1, v4);
        v1 = result;
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getContext -> android.content.Context
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getContext(v12);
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
        v8 = com.google.android.material.bottomnavigation.BottomNavigationMenuView.DISABLED_STATE_SET; // static int[]
        v9 = 0;
        v0[v7] = v8;
        v10 = com.google.android.material.bottomnavigation.BottomNavigationMenuView.CHECKED_STATE_SET; // static int[]
        v0[v7] = v10;
        v10 = com.google.android.material.bottomnavigation.BottomNavigationMenuView.EMPTY_STATE_SET; // static int[]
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

    public void method_38194() {
        v1 = this;
        v0 = v1.itemIconTint; // android.content.res.ColorStateList
        return v0;
    }

    public void method_38195() {
        v2 = this;
        v0 = v2.buttons; // com.google.android.material.bottomnavigation.BottomNavigationItemView[]
        if (v0 == null) goto L_0022;
        v1 = v0.length;
        if (v1 <= 0) goto L_0022;
        v1 = 0;
        v0 = v0[v0];
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationItemView.getBackground -> android.graphics.drawable.Drawable
        result = com.google.android.material.bottomnavigation.BottomNavigationItemView.getBackground(v0);
        v0 = result;
        return v0;
        v0 = v2.itemBackground; // android.graphics.drawable.Drawable
        return v0;
    }

    public void method_38196() {
        v1 = this;
        v0 = v1.itemBackgroundRes; // int
        return v0;
    }

    public void method_38197() {
        v1 = this;
        v0 = v1.itemIconSize; // int
        return v0;
    }

    public void method_38198() {
        v1 = this;
        v0 = v1.itemTextAppearanceActive; // int
        return v0;
    }

    public void method_38199() {
        v1 = this;
        v0 = v1.itemTextAppearanceInactive; // int
        return v0;
    }

    public void method_38200() {
        v1 = this;
        v0 = v1.itemTextColorFromUser; // android.content.res.ColorStateList
        return v0;
    }

    public void method_38201() {
        v1 = this;
        v0 = v1.labelVisibilityMode; // int
        return v0;
    }

    public void method_38204() {
        v1 = this;
        v0 = v1.selectedItemId; // int
        return v0;
    }

    public void method_38205() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void method_38206() {
        v0 = this;
        v1 = v6;
        v0.menu = v1; // androidx.appcompat.view.menu.MenuBuilder
        return;
    }

    public void method_38207() {
        v1 = this;
        v0 = v1.itemHorizontalTranslationEnabled; // boolean
        return v0;
    }

    protected void method_38209() {
        v9 = this;
        v10 = v19;
        v11 = v20;
        v12 = v21;
        v13 = v22;
        v14 = v23;
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getChildCount -> int
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getChildCount(v9);
        v0 = result;
        v1 = v13 - v11;
        v2 = v14 - v12;
        v3 = 0;
        v4 = 0;
        if (v4 >= v0) goto L_009a;
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getChildAt -> android.view.View
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getChildAt(v9, v4);
        v5 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v5);
        v6 = result;
        v7 = 8;
        if (v6 != v7) goto L_004c;
        goto L_0092;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v9);
        v6 = result;
        v7 = 0;
        v8 = 1;
        if (v6 != v8) goto L_0078;
        v6 = v1 - v3;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v5);
        v8 = result;
        v6 -= v8;
        v8 = v1 - v3;
        android.view.View.layout(v5, v6, v7, v8, v2);
        goto L_0088;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v5);
        v6 = result;
        v6 += v3;
        android.view.View.layout(v5, v3, v7, v6, v2);
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v5);
        v6 = result;
        v3 += v6;
        v4 = v4 + 1;
        goto L_002c;
        return;
    }

    protected void method_38210() {
        v19 = this;
        v20 = v26;
        v21 = v27;
        v0 = v19;
        result = android.view.View$MeasureSpec.getSize(v20); // int
        v1 = result;
        v2 = v0.menu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getVisibleItems -> java.util.ArrayList
        result = androidx.appcompat.view.menu.MenuBuilder.getVisibleItems(v2);
        v2 = result;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getChildCount(v19); // int
        v3 = result;
        v4 = v0.itemHeight; // int
        v5 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v4, v5);
        v4 = result;
        v6 = v0.labelVisibilityMode; // int
        // direct: com.google.android.material.bottomnavigation.BottomNavigationMenuView.isShifting -> boolean
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.isShifting(v0, v6, v2);
        v6 = result;
        v8 = 8;
        v9 = 1;
        if (v6 == null) goto L_016e;
        v6 = v0.itemHorizontalTranslationEnabled; // boolean
        if (v6 == null) goto L_016e;
        v6 = v0.selectedItemPosition; // int
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getChildAt -> android.view.View
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getChildAt(v0, v6);
        v6 = result;
        v10 = v0.activeItemMinWidth; // int
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v6);
        v11 = result;
        if (v11 == v8) goto L_00a4;
        v11 = v0.activeItemMaxWidth; // int
        v12 = -0.0f; // 0x80000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v11, v12);
        v11 = result;
        android.view.View.measure(v6, v11, v4);
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v6);
        v11 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v10, v11);
        v10 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v6);
        v11 = result;
        if (v11 == v8) goto L_00b6;
        v11 = 1;
        goto L_00b8;
        v11 = 0;
        v11 = v2 - v11;
        v12 = v0.inactiveItemMinWidth; // int
        v12 = v12 * v11;
        v12 = v1 - v12;
        v13 = v0.activeItemMaxWidth; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v10, v13);
        v13 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v12, v13);
        v13 = result;
        v14 = v1 - v13;
        if (v11 != null) goto L_00ea;
        v15 = 1;
        goto L_00ec;
        v15 = v11;
        v14 /= v15;
        v15 = v0.inactiveItemMaxWidth; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v14, v15);
        v15 = result;
        v16 = v1 - v13;
        v17 = v15 * v11;
        v16 = v16 - v17;
        v17 = 0;
        v5 = v17;
        if (v5 >= v3) goto L_016a;
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getChildAt -> android.view.View
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getChildAt(v0, v5);
        v18 = result;
        result = android.view.View.getVisibility(v18); // int
        v7 = result;
        if (v7 == v8) goto L_0154;
        v7 = v0.tempChildWidths; // int[]
        v8 = v0.selectedItemPosition; // int
        if (v5 != v8) goto L_0138;
        v8 = v13;
        goto L_013a;
        v8 = v15;
        v0[v7] = v8;
        if (v16 <= 0) goto L_015e;
        v8 = v0[v7];
        v8 += v9;
        v0[v7] = v8;
        v16 = v16 + -1;
        goto L_015e;
        v7 = v0.tempChildWidths; // int[]
        v8 = 0;
        v0[v7] = v8;
        v5 = v5 + 1;
        v8 = 8;
        goto L_010e;
        goto L_01e0;
        if (v2 != null) goto L_0178;
        v5 = 1;
        goto L_017a;
        v5 = v2;
        v5 = v1 / v5;
        v6 = v0.activeItemMaxWidth; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v5, v6);
        v6 = result;
        v7 = v6 * v2;
        v7 = v1 - v7;
        v8 = 0;
        if (v8 >= v3) goto L_01e0;
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getChildAt -> android.view.View
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getChildAt(v0, v8);
        v10 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v10);
        v10 = result;
        v11 = 8;
        if (v10 == v11) goto L_01ce;
        v10 = v0.tempChildWidths; // int[]
        v0[v10] = v6;
        if (v7 <= 0) goto L_01d8;
        v11 = v0[v10];
        v11 += v9;
        v0[v10] = v11;
        v7 = v7 + -1;
        goto L_01d8;
        v10 = v0.tempChildWidths; // int[]
        v11 = 0;
        v0[v10] = v11;
        v8 = v8 + 1;
        goto L_0194;
        v5 = 0;
        v6 = 0;
        if (v6 >= v3) goto L_0244;
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getChildAt -> android.view.View
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getChildAt(v0, v6);
        v7 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v7);
        v8 = result;
        v9 = 8;
        if (v8 != v9) goto L_0204;
        goto L_023c;
        v8 = v0.tempChildWidths; // int[]
        v8 = v0[v8];
        v10 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v8, v10);
        v8 = result;
        android.view.View.measure(v7, v8, v4);
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v7);
        v8 = result;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v7);
        v10 = result;
        v8.width = v10; // int
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v7);
        v10 = result;
        v5 += v10;
        v6 = v6 + 1;
        goto L_01e4;
        v6 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v5, v6);
        v6 = result;
        v7 = 0;
        // static: android.view.View.resolveSizeAndState -> int
        result = android.view.View.resolveSizeAndState(v5, v6, v7);
        v6 = result;
        v8 = v0.itemHeight; // int
        // static: android.view.View.resolveSizeAndState -> int
        result = android.view.View.resolveSizeAndState(v8, v4, v7);
        v7 = result;
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.setMeasuredDimension(v0, v6, v7);
        return;
    }

    public void method_38212() {
        v4 = this;
        v5 = v10;
        v4.itemIconTint = v5; // android.content.res.ColorStateList
        v0 = v4.buttons; // com.google.android.material.bottomnavigation.BottomNavigationItemView[]
        if (v0 == null) goto L_002e;
        v1 = v0.length;
        v2 = 0;
        if (v2 >= v1) goto L_002e;
        v3 = v0[v0];
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setIconTintList(v3, v5);
        v2 = v2 + 1;
        goto L_0018;
        return;
    }

    public void method_38213() {
        v4 = this;
        v5 = v10;
        v4.itemBackground = v5; // android.graphics.drawable.Drawable
        v0 = v4.buttons; // com.google.android.material.bottomnavigation.BottomNavigationItemView[]
        if (v0 == null) goto L_002e;
        v1 = v0.length;
        v2 = 0;
        if (v2 >= v1) goto L_002e;
        v3 = v0[v0];
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setItemBackground(v3, v5);
        v2 = v2 + 1;
        goto L_0018;
        return;
    }

    public void method_38214() {
        v4 = this;
        v5 = v10;
        v4.itemBackgroundRes = v5; // int
        v0 = v4.buttons; // com.google.android.material.bottomnavigation.BottomNavigationItemView[]
        if (v0 == null) goto L_002e;
        v1 = v0.length;
        v2 = 0;
        if (v2 >= v1) goto L_002e;
        v3 = v0[v0];
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setItemBackground(v3, v5);
        v2 = v2 + 1;
        goto L_0018;
        return;
    }

    public void method_38215() {
        v0 = this;
        v1 = v6;
        v0.itemHorizontalTranslationEnabled = v1; // boolean
        return;
    }

    public void method_38216() {
        v4 = this;
        v5 = v10;
        v4.itemIconSize = v5; // int
        v0 = v4.buttons; // com.google.android.material.bottomnavigation.BottomNavigationItemView[]
        if (v0 == null) goto L_002e;
        v1 = v0.length;
        v2 = 0;
        if (v2 >= v1) goto L_002e;
        v3 = v0[v0];
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setIconSize(v3, v5);
        v2 = v2 + 1;
        goto L_0018;
        return;
    }

    public void method_38217() {
        v5 = this;
        v6 = v11;
        v5.itemTextAppearanceActive = v6; // int
        v0 = v5.buttons; // com.google.android.material.bottomnavigation.BottomNavigationItemView[]
        if (v0 == null) goto L_003c;
        v1 = v0.length;
        v2 = 0;
        if (v2 >= v1) goto L_003c;
        v3 = v0[v0];
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setTextAppearanceActive(v3, v6);
        v4 = v5.itemTextColorFromUser; // android.content.res.ColorStateList
        if (v4 == null) goto L_0034;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setTextColor(v3, v4);
        v2 = v2 + 1;
        goto L_0018;
        return;
    }

    public void method_38218() {
        v5 = this;
        v6 = v11;
        v5.itemTextAppearanceInactive = v6; // int
        v0 = v5.buttons; // com.google.android.material.bottomnavigation.BottomNavigationItemView[]
        if (v0 == null) goto L_003c;
        v1 = v0.length;
        v2 = 0;
        if (v2 >= v1) goto L_003c;
        v3 = v0[v0];
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setTextAppearanceInactive(v3, v6);
        v4 = v5.itemTextColorFromUser; // android.content.res.ColorStateList
        if (v4 == null) goto L_0034;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setTextColor(v3, v4);
        v2 = v2 + 1;
        goto L_0018;
        return;
    }

    public void method_38219() {
        v4 = this;
        v5 = v10;
        v4.itemTextColorFromUser = v5; // android.content.res.ColorStateList
        v0 = v4.buttons; // com.google.android.material.bottomnavigation.BottomNavigationItemView[]
        if (v0 == null) goto L_002e;
        v1 = v0.length;
        v2 = 0;
        if (v2 >= v1) goto L_002e;
        v3 = v0[v0];
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setTextColor(v3, v5);
        v2 = v2 + 1;
        goto L_0018;
        return;
    }

    public void method_38220() {
        v0 = this;
        v1 = v6;
        v0.labelVisibilityMode = v1; // int
        return;
    }

    public void method_38223() {
        v0 = this;
        v1 = v6;
        v0.presenter = v1; // com.google.android.material.bottomnavigation.BottomNavigationPresenter
        return;
    }

     void method_38224() {
        v4 = this;
        v5 = v10;
        v0 = v4.menu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.size -> int
        result = androidx.appcompat.view.menu.MenuBuilder.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_004e;
        v2 = v4.menu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getItem -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuBuilder.getItem(v2, v1);
        v2 = result;
        // interface: android.view.MenuItem.getItemId -> int
        result = android.view.MenuItem.getItemId(v2);
        v3 = result;
        if (v5 != v3) goto L_0046;
        v4.selectedItemId = v5; // int
        v4.selectedItemPosition = v1; // int
        v3 = 1;
        // interface: android.view.MenuItem.setChecked -> android.view.MenuItem
        result = android.view.MenuItem.setChecked(v2, v3);
        goto L_004e;
        v1 = v1 + 1;
        goto L_0016;
        return;
    }

    public void method_38225() {
        v7 = this;
        v0 = v7.menu; // androidx.appcompat.view.menu.MenuBuilder
        if (v0 == null) goto L_0104;
        v1 = v7.buttons; // com.google.android.material.bottomnavigation.BottomNavigationItemView[]
        if (v1 != null) goto L_0018;
        goto L_0104;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.size -> int
        result = androidx.appcompat.view.menu.MenuBuilder.size(v0);
        v0 = result;
        v1 = v7.buttons; // com.google.android.material.bottomnavigation.BottomNavigationItemView[]
        v1 = v1.length;
        if (v0 == v1) goto L_0032;
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.buildMenuView(v7);
        return;
        v1 = v7.selectedItemId; // int
        v2 = 0;
        if (v2 >= v0) goto L_006c;
        v3 = v7.menu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getItem -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuBuilder.getItem(v3, v2);
        v3 = result;
        // interface: android.view.MenuItem.isChecked -> boolean
        result = android.view.MenuItem.isChecked(v3);
        v4 = result;
        if (v4 == null) goto L_0064;
        // interface: android.view.MenuItem.getItemId -> int
        result = android.view.MenuItem.getItemId(v3);
        v4 = result;
        v7.selectedItemId = v4; // int
        v7.selectedItemPosition = v2; // int
        v2 = v2 + 1;
        goto L_0038;
        v2 = v7.selectedItemId; // int
        if (v1 == v2) goto L_007e;
        v2 = v7.set; // androidx.transition.TransitionSet
        androidx.transition.TransitionManager.beginDelayedTransition(v7, v2);
        v2 = v7.labelVisibilityMode; // int
        v3 = v7.menu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getVisibleItems -> java.util.ArrayList
        result = androidx.appcompat.view.menu.MenuBuilder.getVisibleItems(v3);
        v3 = result;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        // direct: com.google.android.material.bottomnavigation.BottomNavigationMenuView.isShifting -> boolean
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.isShifting(v7, v2, v3);
        v2 = result;
        v3 = 0;
        if (v3 >= v0) goto L_0102;
        v4 = v7.presenter; // com.google.android.material.bottomnavigation.BottomNavigationPresenter
        v5 = 1;
        com.google.android.material.bottomnavigation.BottomNavigationPresenter.setUpdateSuspended(v4, v5);
        v4 = v7.buttons; // com.google.android.material.bottomnavigation.BottomNavigationItemView[]
        v4 = v0[v4];
        v5 = v7.labelVisibilityMode; // int
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setLabelVisibilityMode(v4, v5);
        v4 = v7.buttons; // com.google.android.material.bottomnavigation.BottomNavigationItemView[]
        v4 = v0[v4];
        com.google.android.material.bottomnavigation.BottomNavigationItemView.setShifting(v4, v2);
        v4 = v7.buttons; // com.google.android.material.bottomnavigation.BottomNavigationItemView[]
        v4 = v0[v4];
        v5 = v7.menu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getItem -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuBuilder.getItem(v5, v3);
        v5 = result;
        v5 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        v6 = 0;
        com.google.android.material.bottomnavigation.BottomNavigationItemView.initialize(v4, v5, v6);
        v4 = v7.presenter; // com.google.android.material.bottomnavigation.BottomNavigationPresenter
        com.google.android.material.bottomnavigation.BottomNavigationPresenter.setUpdateSuspended(v4, v6);
        v3 = v3 + 1;
        goto L_00a0;
        return;
        return;
    }

}
