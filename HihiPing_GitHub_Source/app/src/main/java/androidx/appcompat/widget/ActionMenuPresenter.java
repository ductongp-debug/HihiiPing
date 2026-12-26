package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/ActionMenuPresenter;
 class ActionMenuPresenter extends androidx.appcompat.view.menu.BaseMenuPresenter implements androidx.core.view.ActionProvider$SubUiVisibilityListener {

    // --- Static Fields ---
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private final android.util.SparseBooleanArray mActionButtonGroups;
     androidx.appcompat.widget.ActionMenuPresenter$ActionButtonSubmenu mActionButtonPopup;
    private int mActionItemWidthLimit;
    private boolean mExpandedActionViewsExclusive;
    private int mMaxItems;
    private boolean mMaxItemsSet;
    private int mMinCellSize;
     int mOpenSubMenuId;
     androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton mOverflowButton;
     androidx.appcompat.widget.ActionMenuPresenter$OverflowPopup mOverflowPopup;
    private android.graphics.drawable.Drawable mPendingOverflowIcon;
    private boolean mPendingOverflowIconSet;
    private androidx.appcompat.widget.ActionMenuPresenter$ActionMenuPopupCallback mPopupCallback;
    final androidx.appcompat.widget.ActionMenuPresenter$PopupPresenterCallback mPopupPresenterCallback;
     androidx.appcompat.widget.ActionMenuPresenter$OpenOverflowRunnable mPostedOpenRunnable;
    private boolean mReserveOverflow;
    private boolean mReserveOverflowSet;
    private android.view.View mScrapActionButtonView;
    private boolean mStrictWidthLimit;
    private int mWidthLimit;
    private boolean mWidthLimitSet;

    static {
        v0 = "ActionMenuPresenter";
        androidx.appcompat.widget.ActionMenuPresenter.TAG = v0; // static java.lang.String
        return;
    }

    public void ActionMenuPresenter(android.content.Context p0) {
        v2 = this;
        v3 = p0;
        v0 = androidx.appcompat.R$layout.abc_action_menu_layout; // static int
        v1 = androidx.appcompat.R$layout.abc_action_menu_item_layout; // static int
        v2 = /* new androidx.appcompat.view.menu.BaseMenuPresenter(v3, v0, v1); */ androidx.appcompat.view.menu.BaseMenuPresenter.<init>(v2, v3, v0, v1);
        v0 = new android.util.SparseBooleanArray();
        v0 = /* new android.util.SparseBooleanArray(); */ android.util.SparseBooleanArray.<init>(v0);
        v2.mActionButtonGroups = v0; // android.util.SparseBooleanArray
        v0 = new androidx.appcompat.widget.ActionMenuPresenter$PopupPresenterCallback();
        v0 = /* new androidx.appcompat.widget.ActionMenuPresenter$PopupPresenterCallback(v2); */ androidx.appcompat.widget.ActionMenuPresenter$PopupPresenterCallback.<init>(v0, v2);
        v2.mPopupPresenterCallback = v0; // androidx.appcompat.widget.ActionMenuPresenter$PopupPresenterCallback
        return;
    }

    static androidx.appcompat.view.menu.MenuBuilder access$000(androidx.appcompat.widget.ActionMenuPresenter p0) {
        v1 = p0;
        v0 = v1.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        return v0;
    }

    static androidx.appcompat.view.menu.MenuBuilder access$100(androidx.appcompat.widget.ActionMenuPresenter p0) {
        v1 = p0;
        v0 = v1.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        return v0;
    }

    static androidx.appcompat.view.menu.MenuView access$200(androidx.appcompat.widget.ActionMenuPresenter p0) {
        v1 = p0;
        v0 = v1.mMenuView; // androidx.appcompat.view.menu.MenuView
        return v0;
    }

    static androidx.appcompat.view.menu.MenuBuilder access$300(androidx.appcompat.widget.ActionMenuPresenter p0) {
        v1 = p0;
        v0 = v1.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        return v0;
    }

    static androidx.appcompat.view.menu.MenuBuilder access$400(androidx.appcompat.widget.ActionMenuPresenter p0) {
        v1 = p0;
        v0 = v1.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        return v0;
    }

    static androidx.appcompat.view.menu.MenuView access$500(androidx.appcompat.widget.ActionMenuPresenter p0) {
        v1 = p0;
        v0 = v1.mMenuView; // androidx.appcompat.view.menu.MenuView
        return v0;
    }

    private android.view.View findViewForItem(android.view.MenuItem p0) {
        v6 = this;
        v7 = p0;
        v0 = v6.mMenuView; // androidx.appcompat.view.menu.MenuView
        v0 = (android.view.ViewGroup) v0;
        v1 = 0;
        if (v0 != null) goto L_0018;
        return v1;
        // virtual: android.view.ViewGroup.getChildCount -> int
        result = android.view.ViewGroup.getChildCount(v0);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_0050;
        // virtual: android.view.ViewGroup.getChildAt -> android.view.View
        result = android.view.ViewGroup.getChildAt(v0, v3);
        v4 = result;
        v5 = (v4 instanceof androidx.appcompat.view.menu.MenuView$ItemView) ? 1 : 0;
        if (v5 == null) goto L_004a;
        v5 = v4;
        v5 = (androidx.appcompat.view.menu.MenuView$ItemView) v0;
        // interface: androidx.appcompat.view.menu.MenuView$ItemView.getItemData -> androidx.appcompat.view.menu.MenuItemImpl
        result = androidx.appcompat.view.menu.MenuView$ItemView.getItemData(v5);
        v5 = result;
        if (v5 != v7) goto L_004a;
        return v4;
        v3 = v3 + 1;
        goto L_0022;
        return v1;
    }

    public void onPopulateNodeForHost(androidx.core.view.accessibility.AccessibilityNodeInfoCompat p0) {
        v3 = this;
        v4 = p0;
        v5 = v11;
        v0 = 0;
        androidx.appcompat.view.menu.MenuView$ItemView.initialize(v5, v4, v0);
        v0 = v3.mMenuView; // androidx.appcompat.view.menu.MenuView
        v0 = (androidx.appcompat.widget.ActionMenuView) v0;
        v1 = v5;
        v1 = (androidx.appcompat.view.menu.ActionMenuItemView) v0;
        androidx.appcompat.view.menu.ActionMenuItemView.setItemInvoker(v1, v0);
        v2 = v3.mPopupCallback; // androidx.appcompat.widget.ActionMenuPresenter$ActionMenuPopupCallback
        if (v2 != null) goto L_003e;
        v2 = new androidx.appcompat.widget.ActionMenuPresenter$ActionMenuPopupCallback();
        v2 = /* new androidx.appcompat.widget.ActionMenuPresenter$ActionMenuPopupCallback(v3); */ androidx.appcompat.widget.ActionMenuPresenter$ActionMenuPopupCallback.<init>(v2, v3);
        v3.mPopupCallback = v2; // androidx.appcompat.widget.ActionMenuPresenter$ActionMenuPopupCallback
        v2 = v3.mPopupCallback; // androidx.appcompat.widget.ActionMenuPresenter$ActionMenuPopupCallback
        androidx.appcompat.view.menu.ActionMenuItemView.setPopupCallback(v1, v2);
        return;
    }

    public void onPopulateNodeForVirtualView(int p0, androidx.core.view.accessibility.AccessibilityNodeInfoCompat p1) {
        v2 = this;
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.hideOverflowMenu -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.hideOverflowMenu(v2);
        v0 = result;
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.hideSubMenus -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.hideSubMenus(v2);
        v1 = result;
        v0 |= v1;
        return v0;
    }

    public void onVirtualViewKeyboardFocusChanged(int p0, boolean p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        // virtual: android.view.ViewGroup.getChildAt -> android.view.View
        result = android.view.ViewGroup.getChildAt(v3, v4);
        v0 = result;
        v1 = v2.mOverflowButton; // androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton
        if (v0 != v1) goto L_0020;
        v0 = 0;
        return v0;
        // super: androidx.appcompat.view.menu.BaseMenuPresenter.filterLeftoverView -> boolean
        result = androidx.appcompat.view.menu.BaseMenuPresenter.filterLeftoverView(v2, v3, v4);
        v0 = result;
        return v0;
    }

    public boolean performActionForChild(int p0, int p1, android.os.Bundle p2) {
        v24 = this;
        v0 = v24;
        v1 = v0.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        if (v1 == null) goto L_0026;
        v1 = v0.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getVisibleItems -> java.util.ArrayList
        result = androidx.appcompat.view.menu.MenuBuilder.getVisibleItems(v1);
        v1 = result;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v2 = result;
        goto L_002a;
        v1 = 0;
        v2 = 0;
        v3 = v0.mMaxItems; // int
        v4 = v0.mActionItemWidthLimit; // int
        v5 = 0;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v5, v5);
        v6 = result;
        v7 = v0.mMenuView; // androidx.appcompat.view.menu.MenuView
        v7 = (android.view.ViewGroup) v0;
        v8 = 0;
        v9 = 0;
        v10 = 0;
        v11 = 0;
        v12 = 0;
        if (v12 >= v2) goto L_00a0;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v12);
        v13 = result;
        v13 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.requiresActionButton -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.requiresActionButton(v13);
        v14 = result;
        if (v14 == null) goto L_0070;
        v8 = v8 + 1;
        goto L_0084;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.requestsActionButton -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.requestsActionButton(v13);
        v14 = result;
        if (v14 == null) goto L_0082;
        v9 = v9 + 1;
        goto L_0084;
        v11 = 1;
        v14 = v0.mExpandedActionViewsExclusive; // boolean
        if (v14 == null) goto L_009a;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isActionViewExpanded -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isActionViewExpanded(v13);
        v14 = result;
        if (v14 == null) goto L_009a;
        v3 = 0;
        v12 = v12 + 1;
        goto L_004e;
        v12 = v0.mReserveOverflow; // boolean
        if (v12 == null) goto L_00b8;
        if (v11 != null) goto L_00b4;
        v12 = v8 + v9;
        if (v12 <= v3) goto L_00b8;
        v3 = v3 + -1;
        v3 -= v8;
        v12 = v0.mActionButtonGroups; // android.util.SparseBooleanArray
        android.util.SparseBooleanArray.clear(v12);
        v13 = 0;
        v14 = 0;
        v15 = v0.mStrictWidthLimit; // boolean
        if (v15 == null) goto L_00e4;
        v15 = v0.mMinCellSize; // int
        v14 = v4 / v15;
        v16 = v4 % v15;
        v17 = v16 / v14;
        v13 = v15 + v17;
        v15 = 0;
        if (v15 >= v2) goto L_0336;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v15);
        v17 = result;
        v5 = v17;
        v5 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.requiresActionButton -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.requiresActionButton(v5);
        v17 = result;
        if (v17 == null) goto L_0190;
        v17 = v2;
        v2 = v0.mScrapActionButtonView; // android.view.View
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.getItemView -> android.view.View
        result = androidx.appcompat.widget.ActionMenuPresenter.getItemView(v0, v5, v2, v7);
        v2 = result;
        v19 = v8;
        v8 = v0.mScrapActionButtonView; // android.view.View
        if (v8 != null) goto L_0126;
        v0.mScrapActionButtonView = v2; // android.view.View
        v8 = v0.mStrictWidthLimit; // boolean
        if (v8 == null) goto L_013e;
        v8 = 0;
        // static: androidx.appcompat.widget.ActionMenuView.measureChildForCells -> int
        result = androidx.appcompat.widget.ActionMenuView.measureChildForCells(v2, v13, v14, v6, v8);
        v20 = result;
        v14 = v14 - v20;
        goto L_0144;
        android.view.View.measure(v2, v6, v6);
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v2);
        v8 = result;
        v4 -= v8;
        if (v10 != null) goto L_0154;
        v10 = v8;
        v20 = v2;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getGroupId -> int
        result = androidx.appcompat.view.menu.MenuItemImpl.getGroupId(v5);
        v2 = result;
        if (v2 == null) goto L_0172;
        v21 = v4;
        v4 = 1;
        android.util.SparseBooleanArray.put(v12, v2, v4);
        goto L_0178;
        v21 = v4;
        v4 = 1;
        androidx.appcompat.view.menu.MenuItemImpl.setIsActionButton(v5, v4);
        v22 = v7;
        v4 = v21;
        v0 = 0;
        v21 = v1;
        goto L_0318;
        v17 = v2;
        v19 = v8;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.requestsActionButton -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.requestsActionButton(v5);
        v2 = result;
        if (v2 == null) goto L_0304;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getGroupId -> int
        result = androidx.appcompat.view.menu.MenuItemImpl.getGroupId(v5);
        v2 = result;
        // virtual: android.util.SparseBooleanArray.get -> boolean
        result = android.util.SparseBooleanArray.get(v12, v2);
        v8 = result;
        if (v3 > 0) goto L_01c4;
        if (v8 == null) goto L_01be;
        goto L_01c4;
        v20 = v3;
        goto L_01e0;
        if (v4 <= 0) goto L_01dc;
        v20 = v3;
        v3 = v0.mStrictWidthLimit; // boolean
        if (v3 == null) goto L_01d8;
        if (v14 <= 0) goto L_01e0;
        v3 = 1;
        goto L_01e2;
        v20 = v3;
        v3 = 0;
        if (v3 == null) goto L_026e;
        v21 = v3;
        v3 = v0.mScrapActionButtonView; // android.view.View
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.getItemView -> android.view.View
        result = androidx.appcompat.widget.ActionMenuPresenter.getItemView(v0, v5, v3, v7);
        v3 = result;
        v22 = v7;
        v7 = v0.mScrapActionButtonView; // android.view.View
        if (v7 != null) goto L_0206;
        v0.mScrapActionButtonView = v3; // android.view.View
        v7 = v0.mStrictWidthLimit; // boolean
        if (v7 == null) goto L_0228;
        v7 = 0;
        // static: androidx.appcompat.widget.ActionMenuView.measureChildForCells -> int
        result = androidx.appcompat.widget.ActionMenuView.measureChildForCells(v3, v13, v14, v6, v7);
        v23 = result;
        v14 = v14 - v23;
        if (v23 != null) goto L_0226;
        v7 = 0;
        v21 = v7;
        goto L_022e;
        android.view.View.measure(v3, v6, v6);
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v3);
        v7 = result;
        v4 -= v7;
        if (v10 != null) goto L_023e;
        v10 = v7;
        v23 = v3;
        v3 = v0.mStrictWidthLimit; // boolean
        if (v3 == null) goto L_025a;
        if (v4 < 0) goto L_0252;
        v3 = 1;
        goto L_0254;
        v3 = 0;
        v3 = v21 & v3;
        goto L_0276;
        v3 = v4 + v10;
        if (v3 <= 0) goto L_0266;
        v3 = 1;
        goto L_0268;
        v3 = 0;
        v3 = v21 & v3;
        goto L_0276;
        v21 = v3;
        v22 = v7;
        if (v3 == null) goto L_028c;
        if (v2 == null) goto L_028c;
        v7 = 1;
        android.util.SparseBooleanArray.put(v12, v2, v7);
        v21 = v1;
        goto L_02ee;
        if (v8 == null) goto L_02ea;
        v7 = 0;
        android.util.SparseBooleanArray.put(v12, v2, v7);
        v7 = 0;
        if (v7 >= v15) goto L_02e4;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v7);
        v18 = result;
        v0 = v18;
        v0 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        v21 = v1;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getGroupId -> int
        result = androidx.appcompat.view.menu.MenuItemImpl.getGroupId(v0);
        v1 = result;
        if (v1 != v2) goto L_02d6;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isActionButton -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isActionButton(v0);
        v1 = result;
        if (v1 == null) goto L_02ce;
        v20 = v20 + 1;
        v1 = 0;
        androidx.appcompat.view.menu.MenuItemImpl.setIsActionButton(v0, v1);
        v7 = v7 + 1;
        v0 = v24;
        v1 = v21;
        goto L_029a;
        v21 = v1;
        goto L_02ee;
        v21 = v1;
        if (v3 == null) goto L_02f6;
        v20 = v20 + -1;
        androidx.appcompat.view.menu.MenuItemImpl.setIsActionButton(v5, v3);
        v3 = v20;
        v0 = 0;
        goto L_0318;
        v21 = v1;
        v20 = v3;
        v22 = v7;
        v0 = 0;
        androidx.appcompat.view.menu.MenuItemImpl.setIsActionButton(v5, v0);
        v15 = v15 + 1;
        v0 = v24;
        v2 = v17;
        v8 = v19;
        v1 = v21;
        v7 = v22;
        v5 = 0;
        goto L_00e6;
        v0 = 1;
        return v0;
    }

    public boolean requestAccessibilityFocus(int p0) {
        v4 = this;
        v5 = p0;
        v6 = v13;
        v7 = v14;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getActionView -> android.view.View
        result = androidx.appcompat.view.menu.MenuItemImpl.getActionView(v5);
        v0 = result;
        if (v0 == null) goto L_0028;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.hasCollapsibleActionView -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.hasCollapsibleActionView(v5);
        v1 = result;
        if (v1 == null) goto L_0030;
        // super: androidx.appcompat.view.menu.BaseMenuPresenter.getItemView -> android.view.View
        result = androidx.appcompat.view.menu.BaseMenuPresenter.getItemView(v4, v5, v6, v7);
        v0 = result;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isActionViewExpanded -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isActionViewExpanded(v5);
        v1 = result;
        if (v1 == null) goto L_0042;
        v1 = 8;
        goto L_0044;
        v1 = 0;
        android.view.View.setVisibility(v0, v1);
        v1 = v7;
        v1 = (androidx.appcompat.widget.ActionMenuView) v0;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v0);
        v2 = result;
        // virtual: androidx.appcompat.widget.ActionMenuView.checkLayoutParams -> boolean
        result = androidx.appcompat.widget.ActionMenuView.checkLayoutParams(v1, v2);
        v3 = result;
        if (v3 != null) goto L_0072;
        // virtual: androidx.appcompat.widget.ActionMenuView.generateLayoutParams -> androidx.appcompat.widget.ActionMenuView$LayoutParams
        result = androidx.appcompat.widget.ActionMenuView.generateLayoutParams(v1, v2);
        v3 = result;
        android.view.View.setLayoutParams(v0, v3);
        return v0;
    }

    public boolean requestKeyboardFocusForVirtualView(int p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mMenuView; // androidx.appcompat.view.menu.MenuView
        // super: androidx.appcompat.view.menu.BaseMenuPresenter.getMenuView -> androidx.appcompat.view.menu.MenuView
        result = androidx.appcompat.view.menu.BaseMenuPresenter.getMenuView(v3, v4);
        v1 = result;
        if (v0 == v1) goto L_0024;
        v2 = v1;
        v2 = (androidx.appcompat.widget.ActionMenuView) v0;
        androidx.appcompat.widget.ActionMenuView.setPresenter(v2, v3);
        return v1;
    }

    public boolean sendEventForVirtualView(int p0, int p1) {
        v1 = this;
        v0 = v1.mOverflowButton; // androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton.getDrawable(v0);
        v0 = result;
        return v0;
        v0 = v1.mPendingOverflowIconSet; // boolean
        if (v0 == null) goto L_0024;
        v0 = v1.mPendingOverflowIcon; // android.graphics.drawable.Drawable
        return v0;
        v0 = 0;
        return v0;
    }

    public void updateHoveredVirtualView(int p0) {
        v3 = this;
        v0 = v3.mPostedOpenRunnable; // androidx.appcompat.widget.ActionMenuPresenter$OpenOverflowRunnable
        v1 = 1;
        if (v0 == null) goto L_0030;
        v0 = v3.mMenuView; // androidx.appcompat.view.menu.MenuView
        if (v0 == null) goto L_0030;
        v0 = v3.mMenuView; // androidx.appcompat.view.menu.MenuView
        v0 = (android.view.View) v0;
        v2 = v3.mPostedOpenRunnable; // androidx.appcompat.widget.ActionMenuPresenter$OpenOverflowRunnable
        // virtual: android.view.View.removeCallbacks -> boolean
        result = android.view.View.removeCallbacks(v0, v2);
        v0 = 0;
        v3.mPostedOpenRunnable = v0; // androidx.appcompat.widget.ActionMenuPresenter$OpenOverflowRunnable
        return v1;
        v0 = v3.mOverflowPopup; // androidx.appcompat.widget.ActionMenuPresenter$OverflowPopup
        if (v0 == null) goto L_0040;
        androidx.appcompat.view.menu.MenuPopupHelper.dismiss(v0);
        return v1;
        v1 = 0;
        return v1;
    }

    public void obtainBounds(java.lang.Object p0, android.graphics.Rect p1) {
        v1 = this;
        v0 = v1.mActionButtonPopup; // androidx.appcompat.widget.ActionMenuPresenter$ActionButtonSubmenu
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.ActionMenuPresenter$ActionButtonSubmenu.dismiss(v0);
        v0 = 1;
        return v0;
        v0 = 0;
        return v0;
    }

    public java.lang.Object get(java.lang.Object p0, int p1) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        androidx.appcompat.view.menu.BaseMenuPresenter.initForMenu(v7, v8, v9);
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v8);
        v0 = result;
        // static: androidx.appcompat.view.ActionBarPolicy.get -> androidx.appcompat.view.ActionBarPolicy
        result = androidx.appcompat.view.ActionBarPolicy.get(v8);
        v1 = result;
        v2 = v7.mReserveOverflowSet; // boolean
        if (v2 != null) goto L_0036;
        // virtual: androidx.appcompat.view.ActionBarPolicy.showsOverflowMenuButton -> boolean
        result = androidx.appcompat.view.ActionBarPolicy.showsOverflowMenuButton(v1);
        v2 = result;
        v7.mReserveOverflow = v2; // boolean
        v2 = v7.mWidthLimitSet; // boolean
        if (v2 != null) goto L_004a;
        // virtual: androidx.appcompat.view.ActionBarPolicy.getEmbeddedMenuWidthLimit -> int
        result = androidx.appcompat.view.ActionBarPolicy.getEmbeddedMenuWidthLimit(v1);
        v2 = result;
        v7.mWidthLimit = v2; // int
        v2 = v7.mMaxItemsSet; // boolean
        if (v2 != null) goto L_005e;
        // virtual: androidx.appcompat.view.ActionBarPolicy.getMaxActionButtons -> int
        result = androidx.appcompat.view.ActionBarPolicy.getMaxActionButtons(v1);
        v2 = result;
        v7.mMaxItems = v2; // int
        v2 = v7.mWidthLimit; // int
        v3 = v7.mReserveOverflow; // boolean
        v4 = 0;
        if (v3 == null) goto L_00c4;
        v3 = v7.mOverflowButton; // androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton
        if (v3 != null) goto L_00b4;
        v3 = new androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton();
        v5 = v7.mSystemContext; // android.content.Context
        v3 = /* new androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton(v7, v5); */ androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton.<init>(v3, v7, v5);
        v7.mOverflowButton = v3; // androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton
        v5 = v7.mPendingOverflowIconSet; // boolean
        v6 = 0;
        if (v5 == null) goto L_00a2;
        v5 = v7.mPendingOverflowIcon; // android.graphics.drawable.Drawable
        androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton.setImageDrawable(v3, v5);
        v7.mPendingOverflowIcon = v4; // android.graphics.drawable.Drawable
        v7.mPendingOverflowIconSet = v6; // boolean
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v6, v6);
        v3 = result;
        v5 = v7.mOverflowButton; // androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton
        androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton.measure(v5, v3, v3);
        v3 = v7.mOverflowButton; // androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton
        // virtual: androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton.getMeasuredWidth -> int
        result = androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton.getMeasuredWidth(v3);
        v3 = result;
        v2 -= v3;
        goto L_00c8;
        v7.mOverflowButton = v4; // androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton
        v7.mActionItemWidthLimit = v2; // int
        v3 = 56.0f; // 0x42600000
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v5 = result;
        v5 = v5.density; // float
        v5 = v5 * v3;
        v3 = (int) v5;
        v7.mMinCellSize = v3; // int
        v7.mScrapActionButtonView = v4; // android.view.View
        return;
    }

    public int size(java.lang.Object p0) {
        v1 = this;
        v0 = v1.mPostedOpenRunnable; // androidx.appcompat.widget.ActionMenuPresenter$OpenOverflowRunnable
        if (v0 != null) goto L_001e;
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.isOverflowMenuShowing -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.isOverflowMenuShowing(v1);
        v0 = result;
        if (v0 == null) goto L_001a;
        goto L_001e;
        v0 = 0;
        goto L_0020;
        v0 = 1;
        return v0;
    }

    public void ActionMenuPresenter(boolean p0, androidx.customview.widget.FocusStrategy$BoundsAdapter p1) {
        v1 = this;
        v0 = v1.mOverflowPopup; // androidx.appcompat.widget.ActionMenuPresenter$OverflowPopup
        if (v0 == null) goto L_001c;
        // virtual: androidx.appcompat.widget.ActionMenuPresenter$OverflowPopup.isShowing -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter$OverflowPopup.isShowing(v0);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

    public int compare(java.lang.Object p0, java.lang.Object p1) {
        v1 = this;
        v0 = v1.mReserveOverflow; // boolean
        return v0;
    }

    public void ActionMenuPresenter() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.dismissPopupMenus -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.dismissPopupMenus(v0);
        androidx.appcompat.view.menu.BaseMenuPresenter.onCloseMenu(v0, v1, v2);
        return;
    }

    public boolean beamBeats(int p0, android.graphics.Rect p1, android.graphics.Rect p2, android.graphics.Rect p3) {
        v2 = this;
        v3 = p0;
        v0 = v2.mMaxItemsSet; // boolean
        if (v0 != null) goto L_0028;
        v0 = v2.mContext; // android.content.Context
        // static: androidx.appcompat.view.ActionBarPolicy.get -> androidx.appcompat.view.ActionBarPolicy
        result = androidx.appcompat.view.ActionBarPolicy.get(v0);
        v0 = result;
        // virtual: androidx.appcompat.view.ActionBarPolicy.getMaxActionButtons -> int
        result = androidx.appcompat.view.ActionBarPolicy.getMaxActionButtons(v0);
        v0 = result;
        v2.mMaxItems = v0; // int
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        if (v0 == null) goto L_003c;
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = 1;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v0, v1);
        return;
    }

    public boolean beamsOverlap(int p0, android.graphics.Rect p1, android.graphics.Rect p2) {
        v3 = this;
        v4 = p0;
        v0 = (v4 instanceof androidx.appcompat.widget.ActionMenuPresenter$SavedState) ? 1 : 0;
        if (v0 != null) goto L_0012;
        return;
        v0 = v4;
        v0 = (androidx.appcompat.widget.ActionMenuPresenter$SavedState) v0;
        v1 = v0.openSubMenuId; // int
        if (v1 <= 0) goto L_0046;
        v1 = v3.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v2 = v0.openSubMenuId; // int
        // virtual: androidx.appcompat.view.menu.MenuBuilder.findItem -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuBuilder.findItem(v1, v2);
        v1 = result;
        if (v1 == null) goto L_0046;
        // interface: android.view.MenuItem.getSubMenu -> android.view.SubMenu
        result = android.view.MenuItem.getSubMenu(v1);
        v2 = result;
        v2 = (androidx.appcompat.view.menu.SubMenuBuilder) v0;
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.onSubMenuSelected -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.onSubMenuSelected(v3, v2);
        return;
    }

    public java.lang.Object findNextFocusInAbsoluteDirection(java.lang.Object p0, androidx.customview.widget.FocusStrategy$CollectionAdapter p1, androidx.customview.widget.FocusStrategy$BoundsAdapter p2, java.lang.Object p3, android.graphics.Rect p4, int p5) {
        v2 = this;
        v0 = new androidx.appcompat.widget.ActionMenuPresenter$SavedState();
        v0 = /* new androidx.appcompat.widget.ActionMenuPresenter$SavedState(); */ androidx.appcompat.widget.ActionMenuPresenter$SavedState.<init>(v0);
        v1 = v2.mOpenSubMenuId; // int
        v0.openSubMenuId = v1; // int
        return v0;
    }

    public java.lang.Object findNextFocusInRelativeDirection(java.lang.Object p0, androidx.customview.widget.FocusStrategy$CollectionAdapter p1, androidx.customview.widget.FocusStrategy$BoundsAdapter p2, java.lang.Object p3, int p4, boolean p5, boolean p6) {
        v7 = this;
        v8 = p0;
        // virtual: androidx.appcompat.view.menu.SubMenuBuilder.hasVisibleItems -> boolean
        result = androidx.appcompat.view.menu.SubMenuBuilder.hasVisibleItems(v8);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0018;
        return v1;
        v0 = v8;
        // virtual: androidx.appcompat.view.menu.SubMenuBuilder.getParentMenu -> android.view.Menu
        result = androidx.appcompat.view.menu.SubMenuBuilder.getParentMenu(v0);
        v2 = result;
        v3 = v7.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        if (v2 == v3) goto L_003a;
        // virtual: androidx.appcompat.view.menu.SubMenuBuilder.getParentMenu -> android.view.Menu
        result = androidx.appcompat.view.menu.SubMenuBuilder.getParentMenu(v0);
        v2 = result;
        v0 = v2;
        v0 = (androidx.appcompat.view.menu.SubMenuBuilder) v0;
        goto L_001a;
        // virtual: androidx.appcompat.view.menu.SubMenuBuilder.getItem -> android.view.MenuItem
        result = androidx.appcompat.view.menu.SubMenuBuilder.getItem(v0);
        v2 = result;
        // direct: androidx.appcompat.widget.ActionMenuPresenter.findViewForItem -> android.view.View
        result = androidx.appcompat.widget.ActionMenuPresenter.findViewForItem(v7, v2);
        v2 = result;
        if (v2 != null) goto L_0050;
        return v1;
        // virtual: androidx.appcompat.view.menu.SubMenuBuilder.getItem -> android.view.MenuItem
        result = androidx.appcompat.view.menu.SubMenuBuilder.getItem(v8);
        v1 = result;
        // interface: android.view.MenuItem.getItemId -> int
        result = android.view.MenuItem.getItemId(v1);
        v1 = result;
        v7.mOpenSubMenuId = v1; // int
        v1 = 0;
        // virtual: androidx.appcompat.view.menu.SubMenuBuilder.size -> int
        result = androidx.appcompat.view.menu.SubMenuBuilder.size(v8);
        v3 = result;
        v4 = 0;
        if (v4 >= v3) goto L_009e;
        // virtual: androidx.appcompat.view.menu.SubMenuBuilder.getItem -> android.view.MenuItem
        result = androidx.appcompat.view.menu.SubMenuBuilder.getItem(v8, v4);
        v5 = result;
        // interface: android.view.MenuItem.isVisible -> boolean
        result = android.view.MenuItem.isVisible(v5);
        v6 = result;
        if (v6 == null) goto L_0098;
        // interface: android.view.MenuItem.getIcon -> android.graphics.drawable.Drawable
        result = android.view.MenuItem.getIcon(v5);
        v6 = result;
        if (v6 == null) goto L_0098;
        v1 = 1;
        goto L_009e;
        v4 = v4 + 1;
        goto L_0070;
        v4 = new androidx.appcompat.widget.ActionMenuPresenter$ActionButtonSubmenu();
        v5 = v7.mContext; // android.content.Context
        v4 = /* new androidx.appcompat.widget.ActionMenuPresenter$ActionButtonSubmenu(v7, v5, v8, v2); */ androidx.appcompat.widget.ActionMenuPresenter$ActionButtonSubmenu.<init>(v4, v7, v5, v8, v2);
        v7.mActionButtonPopup = v4; // androidx.appcompat.widget.ActionMenuPresenter$ActionButtonSubmenu
        androidx.appcompat.widget.ActionMenuPresenter$ActionButtonSubmenu.setForceShowIcon(v4, v1);
        v4 = v7.mActionButtonPopup; // androidx.appcompat.widget.ActionMenuPresenter$ActionButtonSubmenu
        androidx.appcompat.widget.ActionMenuPresenter$ActionButtonSubmenu.show(v4);
        // super: androidx.appcompat.view.menu.BaseMenuPresenter.onSubMenuSelected -> boolean
        result = androidx.appcompat.view.menu.BaseMenuPresenter.onSubMenuSelected(v7, v8);
        v4 = 1;
        return v4;
    }

    public java.lang.Object getNextFocusable(java.lang.Object p0, java.util.ArrayList p1, boolean p2) {
        v2 = this;
        v3 = p0;
        if (v3 == null) goto L_0016;
        v0 = 0;
        // super: androidx.appcompat.view.menu.BaseMenuPresenter.onSubMenuSelected -> boolean
        result = androidx.appcompat.view.menu.BaseMenuPresenter.onSubMenuSelected(v2, v0);
        goto L_002a;
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        if (v0 == null) goto L_002a;
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = 0;
        androidx.appcompat.view.menu.MenuBuilder.close(v0, v1);
        return;
    }

    public int getWeightedDistanceFor(int p0, int p1) {
        v0 = this;
        v1 = p0;
        v0.mExpandedActionViewsExclusive = v1; // boolean
        return;
    }

    public boolean isCandidate(android.graphics.Rect p0, android.graphics.Rect p1, int p2) {
        v1 = this;
        v2 = p0;
        v1.mMaxItems = v2; // int
        v0 = 1;
        v1.mMaxItemsSet = v0; // boolean
        return;
    }

    public boolean isToDirectionOf(int p0, android.graphics.Rect p1, android.graphics.Rect p2) {
        v1 = this;
        v2 = p0;
        v1.mMenuView = v2; // androidx.appcompat.view.menu.MenuView
        v0 = v1.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.widget.ActionMenuView.initialize(v2, v0);
        return;
    }

    public int majorAxisDistance(int p0, android.graphics.Rect p1, android.graphics.Rect p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mOverflowButton; // androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton
        if (v0 == null) goto L_0018;
        androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton.setImageDrawable(v0, v2);
        goto L_0022;
        v0 = 1;
        v1.mPendingOverflowIconSet = v0; // boolean
        v1.mPendingOverflowIcon = v2; // android.graphics.drawable.Drawable
        return;
    }

    public int majorAxisDistanceRaw(int p0, android.graphics.Rect p1, android.graphics.Rect p2) {
        v1 = this;
        v2 = p0;
        v1.mReserveOverflow = v2; // boolean
        v0 = 1;
        v1.mReserveOverflowSet = v0; // boolean
        return;
    }

    public int majorAxisDistanceToFarEdge(int p0, android.graphics.Rect p1, android.graphics.Rect p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1.mWidthLimit = v2; // int
        v1.mStrictWidthLimit = v3; // boolean
        v0 = 1;
        v1.mWidthLimitSet = v0; // boolean
        return;
    }

    public int majorAxisDistanceToFarEdgeRaw(int p0, android.graphics.Rect p1, android.graphics.Rect p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isActionButton -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isActionButton(v3);
        v0 = result;
        return v0;
    }

    public int minorAxisDistance(int p0, android.graphics.Rect p1, android.graphics.Rect p2) {
        v7 = this;
        v0 = v7.mReserveOverflow; // boolean
        if (v0 == null) goto L_0090;
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.isOverflowMenuShowing -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.isOverflowMenuShowing(v7);
        v0 = result;
        if (v0 != null) goto L_0090;
        v0 = v7.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        if (v0 == null) goto L_0090;
        v0 = v7.mMenuView; // androidx.appcompat.view.menu.MenuView
        if (v0 == null) goto L_0090;
        v0 = v7.mPostedOpenRunnable; // androidx.appcompat.widget.ActionMenuPresenter$OpenOverflowRunnable
        if (v0 != null) goto L_0090;
        v0 = v7.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getNonActionItems -> java.util.ArrayList
        result = androidx.appcompat.view.menu.MenuBuilder.getNonActionItems(v0);
        v0 = result;
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_0090;
        v0 = new androidx.appcompat.widget.ActionMenuPresenter$OverflowPopup();
        v3 = v7.mContext; // android.content.Context
        v4 = v7.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v5 = v7.mOverflowButton; // androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton
        v6 = 1;
        v1 = v0;
        v2 = v7;
        androidx.appcompat.widget.ActionMenuPresenter$OverflowPopup.<init>(v1, v2, v3, v4, v5, v6);
        v1 = new androidx.appcompat.widget.ActionMenuPresenter$OpenOverflowRunnable();
        v1 = /* new androidx.appcompat.widget.ActionMenuPresenter$OpenOverflowRunnable(v7, v0); */ androidx.appcompat.widget.ActionMenuPresenter$OpenOverflowRunnable.<init>(v1, v7, v0);
        v7.mPostedOpenRunnable = v1; // androidx.appcompat.widget.ActionMenuPresenter$OpenOverflowRunnable
        v1 = v7.mMenuView; // androidx.appcompat.view.menu.MenuView
        v1 = (android.view.View) v0;
        v2 = v7.mPostedOpenRunnable; // androidx.appcompat.widget.ActionMenuPresenter$OpenOverflowRunnable
        // virtual: android.view.View.post -> boolean
        result = android.view.View.post(v1, v2);
        v1 = 0;
        // super: androidx.appcompat.view.menu.BaseMenuPresenter.onSubMenuSelected -> boolean
        result = androidx.appcompat.view.menu.BaseMenuPresenter.onSubMenuSelected(v7, v1);
        v1 = 1;
        return v1;
        v0 = 0;
        return v0;
    }

    public void ActionMenuPresenter() {
        v6 = this;
        v7 = v12;
        androidx.appcompat.view.menu.BaseMenuPresenter.updateMenuView(v6, v7);
        v0 = v6.mMenuView; // androidx.appcompat.view.menu.MenuView
        v0 = (android.view.View) v0;
        android.view.View.requestLayout(v0);
        v0 = v6.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        if (v0 == null) goto L_0062;
        v0 = v6.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getActionItems -> java.util.ArrayList
        result = androidx.appcompat.view.menu.MenuBuilder.getActionItems(v0);
        v0 = result;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_0062;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v2);
        v3 = result;
        v3 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getSupportActionProvider -> androidx.core.view.ActionProvider
        result = androidx.appcompat.view.menu.MenuItemImpl.getSupportActionProvider(v3);
        v3 = result;
        if (v3 == null) goto L_005c;
        androidx.core.view.ActionProvider.setSubUiVisibilityListener(v3, v6);
        v2 = v2 + 1;
        goto L_003a;
        v0 = v6.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        if (v0 == null) goto L_0078;
        v0 = v6.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getNonActionItems -> java.util.ArrayList
        result = androidx.appcompat.view.menu.MenuBuilder.getNonActionItems(v0);
        v0 = result;
        goto L_007a;
        v0 = 0;
        v1 = 0;
        v2 = v6.mReserveOverflow; // boolean
        if (v2 == null) goto L_00ba;
        if (v0 == null) goto L_00ba;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v2 = result;
        v3 = 0;
        v4 = 1;
        if (v2 != v4) goto L_00b2;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v3);
        v3 = result;
        v3 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isActionViewExpanded -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isActionViewExpanded(v3);
        v3 = result;
        v3 ^= v4;
        v1 = v3;
        goto L_00ba;
        if (v2 <= 0) goto L_00b8;
        v3 = 1;
        v1 = v3;
        if (v1 == null) goto L_011a;
        v2 = v6.mOverflowButton; // androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton
        if (v2 != null) goto L_00d8;
        v2 = new androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton();
        v3 = v6.mSystemContext; // android.content.Context
        v2 = /* new androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton(v6, v3); */ androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton.<init>(v2, v6, v3);
        v6.mOverflowButton = v2; // androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton
        v2 = v6.mOverflowButton; // androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton
        // virtual: androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton.getParent -> android.view.ViewParent
        result = androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton.getParent(v2);
        v2 = result;
        v2 = (android.view.ViewGroup) v0;
        v3 = v6.mMenuView; // androidx.appcompat.view.menu.MenuView
        if (v2 == v3) goto L_0146;
        if (v2 == null) goto L_00fe;
        v3 = v6.mOverflowButton; // androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton
        android.view.ViewGroup.removeView(v2, v3);
        v3 = v6.mMenuView; // androidx.appcompat.view.menu.MenuView
        v3 = (androidx.appcompat.widget.ActionMenuView) v0;
        v4 = v6.mOverflowButton; // androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton
        // virtual: androidx.appcompat.widget.ActionMenuView.generateOverflowButtonLayoutParams -> androidx.appcompat.widget.ActionMenuView$LayoutParams
        result = androidx.appcompat.widget.ActionMenuView.generateOverflowButtonLayoutParams(v3);
        v5 = result;
        androidx.appcompat.widget.ActionMenuView.addView(v3, v4, v5);
        goto L_0146;
        v2 = v6.mOverflowButton; // androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton
        if (v2 == null) goto L_0146;
        // virtual: androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton.getParent -> android.view.ViewParent
        result = androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton.getParent(v2);
        v2 = result;
        v3 = v6.mMenuView; // androidx.appcompat.view.menu.MenuView
        if (v2 != v3) goto L_0146;
        v2 = v6.mMenuView; // androidx.appcompat.view.menu.MenuView
        v2 = (android.view.ViewGroup) v0;
        v3 = v6.mOverflowButton; // androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton
        android.view.ViewGroup.removeView(v2, v3);
        goto L_0148;
        v2 = v6.mMenuView; // androidx.appcompat.view.menu.MenuView
        v2 = (androidx.appcompat.widget.ActionMenuView) v0;
        v3 = v6.mReserveOverflow; // boolean
        androidx.appcompat.widget.ActionMenuView.setOverflowReserved(v2, v3);
        return;
    }

}
