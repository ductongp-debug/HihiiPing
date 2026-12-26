package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/CascadingMenuPopup;
final class CascadingMenuPopup extends androidx.appcompat.view.menu.MenuPopup implements androidx.appcompat.view.menu.MenuPresenter, android.view.View$OnKeyListener, android.widget.PopupWindow$OnDismissListener {

    // --- Static Fields ---
    static final int HORIZ_POSITION_LEFT;
    static final int HORIZ_POSITION_RIGHT;
    private static final int ITEM_LAYOUT;
    static final int SUBMENU_TIMEOUT_MS;

    // --- Instance Fields ---
    private android.view.View mAnchorView;
    private final android.view.View$OnAttachStateChangeListener mAttachStateChangeListener;
    private final android.content.Context mContext;
    private int mDropDownGravity;
    private boolean mForceShowIcon;
    final android.view.ViewTreeObserver$OnGlobalLayoutListener mGlobalLayoutListener;
    private boolean mHasXOffset;
    private boolean mHasYOffset;
    private int mLastPosition;
    private final androidx.appcompat.widget.MenuItemHoverListener mMenuItemHoverListener;
    private final int mMenuMaxWidth;
    private android.widget.PopupWindow$OnDismissListener mOnDismissListener;
    private final boolean mOverflowOnly;
    private final java.util.List mPendingMenus;
    private final int mPopupStyleAttr;
    private final int mPopupStyleRes;
    private androidx.appcompat.view.menu.MenuPresenter$Callback mPresenterCallback;
    private int mRawDropDownGravity;
     boolean mShouldCloseImmediately;
    private boolean mShowTitle;
    final java.util.List mShowingMenus;
     android.view.View mShownAnchorView;
    final android.os.Handler mSubMenuHoverHandler;
     android.view.ViewTreeObserver mTreeObserver;
    private int mXOffset;
    private int mYOffset;

    static {
        v0 = androidx.appcompat.R$layout.abc_cascading_menu_item_layout; // static int
        androidx.appcompat.view.menu.CascadingMenuPopup.ITEM_LAYOUT = v0; // static int
        return;
    }

    public void CascadingMenuPopup(android.content.Context p0, android.view.View p1, int p2, int p3, boolean p4) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v8 = p4;
        v3 = /* new androidx.appcompat.view.menu.MenuPopup(); */ androidx.appcompat.view.menu.MenuPopup.<init>(v3);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v3.mPendingMenus = v0; // java.util.List
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v3.mShowingMenus = v0; // java.util.List
        v0 = new androidx.appcompat.view.menu.CascadingMenuPopup$1();
        v0 = /* new androidx.appcompat.view.menu.CascadingMenuPopup$1(v3); */ androidx.appcompat.view.menu.CascadingMenuPopup$1.<init>(v0, v3);
        v3.mGlobalLayoutListener = v0; // android.view.ViewTreeObserver$OnGlobalLayoutListener
        v0 = new androidx.appcompat.view.menu.CascadingMenuPopup$2();
        v0 = /* new androidx.appcompat.view.menu.CascadingMenuPopup$2(v3); */ androidx.appcompat.view.menu.CascadingMenuPopup$2.<init>(v0, v3);
        v3.mAttachStateChangeListener = v0; // android.view.View$OnAttachStateChangeListener
        v0 = new androidx.appcompat.view.menu.CascadingMenuPopup$3();
        v0 = /* new androidx.appcompat.view.menu.CascadingMenuPopup$3(v3); */ androidx.appcompat.view.menu.CascadingMenuPopup$3.<init>(v0, v3);
        v3.mMenuItemHoverListener = v0; // androidx.appcompat.widget.MenuItemHoverListener
        v0 = 0;
        v3.mRawDropDownGravity = v0; // int
        v3.mDropDownGravity = v0; // int
        v3.mContext = v4; // android.content.Context
        v3.mAnchorView = v5; // android.view.View
        v3.mPopupStyleAttr = v6; // int
        v3.mPopupStyleRes = v7; // int
        v3.mOverflowOnly = v8; // boolean
        v3.mForceShowIcon = v0; // boolean
        // direct: androidx.appcompat.view.menu.CascadingMenuPopup.getInitialMenuPosition -> int
        result = androidx.appcompat.view.menu.CascadingMenuPopup.getInitialMenuPosition(v3);
        v0 = result;
        v3.mLastPosition = v0; // int
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v4);
        v0 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v1 = result;
        v1 = v1.widthPixels; // int
        v1 = v1 / 2;
        v2 = androidx.appcompat.R$dimen.abc_config_prefDialogWidth; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v0, v2);
        v2 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v2);
        v1 = result;
        v3.mMenuMaxWidth = v1; // int
        v1 = new android.os.Handler();
        v1 = /* new android.os.Handler(); */ android.os.Handler.<init>(v1);
        v3.mSubMenuHoverHandler = v1; // android.os.Handler
        return;
    }

    private androidx.appcompat.widget.MenuPopupWindow createPopupWindow() {
        v5 = this;
        v0 = new androidx.appcompat.widget.MenuPopupWindow();
        v1 = v5.mContext; // android.content.Context
        v2 = v5.mPopupStyleAttr; // int
        v3 = v5.mPopupStyleRes; // int
        v4 = 0;
        v0 = /* new androidx.appcompat.widget.MenuPopupWindow(v1, v4, v2, v3); */ androidx.appcompat.widget.MenuPopupWindow.<init>(v0, v1, v4, v2, v3);
        v1 = v5.mMenuItemHoverListener; // androidx.appcompat.widget.MenuItemHoverListener
        androidx.appcompat.widget.MenuPopupWindow.setHoverListener(v0, v1);
        androidx.appcompat.widget.MenuPopupWindow.setOnItemClickListener(v0, v5);
        androidx.appcompat.widget.MenuPopupWindow.setOnDismissListener(v0, v5);
        v1 = v5.mAnchorView; // android.view.View
        androidx.appcompat.widget.MenuPopupWindow.setAnchorView(v0, v1);
        v1 = v5.mDropDownGravity; // int
        androidx.appcompat.widget.MenuPopupWindow.setDropDownGravity(v0, v1);
        v1 = 1;
        androidx.appcompat.widget.MenuPopupWindow.setModal(v0, v1);
        v1 = 2;
        androidx.appcompat.widget.MenuPopupWindow.setInputMethodMode(v0, v1);
        return v0;
    }

    private int findIndexOfAddedMenu(androidx.appcompat.view.menu.MenuBuilder p0) {
        v4 = this;
        v5 = p0;
        v0 = 0;
        v1 = v4.mShowingMenus; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_003a;
        v2 = v4.mShowingMenus; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v0);
        v2 = result;
        v2 = (androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) v0;
        v3 = v2.menu; // androidx.appcompat.view.menu.MenuBuilder
        if (v5 != v3) goto L_0034;
        return v0;
        v0 = v0 + 1;
        goto L_0016;
        v0 = -1;
        return v0;
    }

    private android.view.MenuItem findMenuItemForSubmenu(androidx.appcompat.view.menu.MenuBuilder p0, androidx.appcompat.view.menu.MenuBuilder p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v0 = 0;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.size -> int
        result = androidx.appcompat.view.menu.MenuBuilder.size(v5);
        v1 = result;
        if (v0 >= v1) goto L_0042;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getItem -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuBuilder.getItem(v5, v0);
        v2 = result;
        // interface: android.view.MenuItem.hasSubMenu -> boolean
        result = android.view.MenuItem.hasSubMenu(v2);
        v3 = result;
        if (v3 == null) goto L_003c;
        // interface: android.view.MenuItem.getSubMenu -> android.view.SubMenu
        result = android.view.MenuItem.getSubMenu(v2);
        v3 = result;
        if (v6 != v3) goto L_003c;
        return v2;
        v0 = v0 + 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    private android.view.View findParentViewForSubmenu(androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo p0, androidx.appcompat.view.menu.MenuBuilder p1) {
        v10 = this;
        v11 = p0;
        v12 = p1;
        v0 = v11.menu; // androidx.appcompat.view.menu.MenuBuilder
        // direct: androidx.appcompat.view.menu.CascadingMenuPopup.findMenuItemForSubmenu -> android.view.MenuItem
        result = androidx.appcompat.view.menu.CascadingMenuPopup.findMenuItemForSubmenu(v10, v0, v12);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0020;
        return v1;
        // virtual: androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.getListView -> android.widget.ListView
        result = androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.getListView(v11);
        v2 = result;
        // virtual: android.widget.ListView.getAdapter -> android.widget.ListAdapter
        result = android.widget.ListView.getAdapter(v2);
        v3 = result;
        v4 = (v3 instanceof android.widget.HeaderViewListAdapter) ? 1 : 0;
        if (v4 == null) goto L_0056;
        v4 = v3;
        v4 = (android.widget.HeaderViewListAdapter) v0;
        // virtual: android.widget.HeaderViewListAdapter.getHeadersCount -> int
        result = android.widget.HeaderViewListAdapter.getHeadersCount(v4);
        v5 = result;
        // virtual: android.widget.HeaderViewListAdapter.getWrappedAdapter -> android.widget.ListAdapter
        result = android.widget.HeaderViewListAdapter.getWrappedAdapter(v4);
        v6 = result;
        v4 = v6;
        v4 = (androidx.appcompat.view.menu.MenuAdapter) v0;
        goto L_005e;
        v5 = 0;
        v4 = v3;
        v4 = (androidx.appcompat.view.menu.MenuAdapter) v0;
        v6 = -1;
        v7 = 0;
        // virtual: androidx.appcompat.view.menu.MenuAdapter.getCount -> int
        result = androidx.appcompat.view.menu.MenuAdapter.getCount(v4);
        v8 = result;
        if (v7 >= v8) goto L_0084;
        // virtual: androidx.appcompat.view.menu.MenuAdapter.getItem -> androidx.appcompat.view.menu.MenuItemImpl
        result = androidx.appcompat.view.menu.MenuAdapter.getItem(v4, v7);
        v9 = result;
        if (v0 != v9) goto L_007e;
        v6 = v7;
        goto L_0084;
        v7 = v7 + 1;
        goto L_006a;
        v7 = -1;
        if (v6 != v7) goto L_008c;
        return v1;
        v6 += v5;
        // virtual: android.widget.ListView.getFirstVisiblePosition -> int
        result = android.widget.ListView.getFirstVisiblePosition(v2);
        v7 = result;
        v7 = v6 - v7;
        if (v7 < 0) goto L_00b6;
        // virtual: android.widget.ListView.getChildCount -> int
        result = android.widget.ListView.getChildCount(v2);
        v8 = result;
        if (v7 < v8) goto L_00ac;
        goto L_00b6;
        // virtual: android.widget.ListView.getChildAt -> android.view.View
        result = android.widget.ListView.getChildAt(v2, v7);
        v1 = result;
        return v1;
        return v1;
    }

    private int getInitialMenuPosition() {
        v2 = this;
        v0 = v2.mAnchorView; // android.view.View
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v0);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_0018;
        v1 = 0;
        return v1;
    }

    private int getNextMenuPosition(int p0) {
        v7 = this;
        v8 = p0;
        v0 = v7.mShowingMenus; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v1 = result;
        v2 = 1;
        v1 -= v2;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v0, v1);
        v0 = result;
        v0 = (androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) v0;
        // virtual: androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.getListView -> android.widget.ListView
        result = androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.getListView(v0);
        v0 = result;
        v1 = 2;
        v1 = new int[v1];
        android.widget.ListView.getLocationOnScreen(v0, v1);
        v3 = new android.graphics.Rect();
        v3 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v3);
        v4 = v7.mShownAnchorView; // android.view.View
        android.view.View.getWindowVisibleDisplayFrame(v4, v3);
        v4 = v7.mLastPosition; // int
        v5 = 0;
        if (v4 != v2) goto L_0072;
        v4 = v0[v1];
        // virtual: android.widget.ListView.getWidth -> int
        result = android.widget.ListView.getWidth(v0);
        v6 = result;
        v4 += v6;
        v4 += v8;
        v6 = v3.right; // int
        if (v4 <= v6) goto L_0070;
        return v5;
        return v2;
        v4 = v0[v1];
        v4 -= v8;
        if (v4 >= 0) goto L_007e;
        return v2;
        return v5;
    }

    private void showMenu(androidx.appcompat.view.menu.MenuBuilder p0) {
        v17 = this;
        v18 = p0;
        v0 = v17;
        v1 = v18;
        v2 = v0.mContext; // android.content.Context
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v2);
        v2 = result;
        v3 = new androidx.appcompat.view.menu.MenuAdapter();
        v4 = v0.mOverflowOnly; // boolean
        v5 = androidx.appcompat.view.menu.CascadingMenuPopup.ITEM_LAYOUT; // static int
        v3 = /* new androidx.appcompat.view.menu.MenuAdapter(v1, v2, v4, v5); */ androidx.appcompat.view.menu.MenuAdapter.<init>(v3, v1, v2, v4, v5);
        result = androidx.appcompat.view.menu.CascadingMenuPopup.isShowing(v17); // boolean
        v4 = result;
        v5 = 1;
        if (v4 != null) goto L_004c;
        v4 = v0.mForceShowIcon; // boolean
        if (v4 == null) goto L_004c;
        androidx.appcompat.view.menu.MenuAdapter.setForceShowIcon(v3, v5);
        goto L_0066;
        result = androidx.appcompat.view.menu.CascadingMenuPopup.isShowing(v17); // boolean
        v4 = result;
        if (v4 == null) goto L_0066;
        result = androidx.appcompat.view.menu.MenuPopup.shouldPreserveIconSpacing(v18); // boolean
        v4 = result;
        androidx.appcompat.view.menu.MenuAdapter.setForceShowIcon(v3, v4);
        v4 = v0.mContext; // android.content.Context
        v6 = v0.mMenuMaxWidth; // int
        v7 = 0;
        // static: androidx.appcompat.view.menu.CascadingMenuPopup.measureIndividualMenuWidth -> int
        result = androidx.appcompat.view.menu.CascadingMenuPopup.measureIndividualMenuWidth(v3, v7, v4, v6);
        v4 = result;
        result = androidx.appcompat.view.menu.CascadingMenuPopup.createPopupWindow(v17); // androidx.appcompat.widget.MenuPopupWindow
        v6 = result;
        androidx.appcompat.widget.MenuPopupWindow.setAdapter(v6, v3);
        androidx.appcompat.widget.MenuPopupWindow.setContentWidth(v6, v4);
        v8 = v0.mDropDownGravity; // int
        androidx.appcompat.widget.MenuPopupWindow.setDropDownGravity(v6, v8);
        v8 = v0.mShowingMenus; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v8);
        v8 = result;
        if (v8 <= 0) goto L_00ca;
        v8 = v0.mShowingMenus; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v8);
        v9 = result;
        v9 -= v5;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v8, v9);
        v8 = result;
        v8 = (androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) v0;
        // direct: androidx.appcompat.view.menu.CascadingMenuPopup.findParentViewForSubmenu -> android.view.View
        result = androidx.appcompat.view.menu.CascadingMenuPopup.findParentViewForSubmenu(v0, v8, v1);
        v9 = result;
        goto L_00ce;
        v8 = 0;
        v9 = 0;
        v10 = 0;
        if (v9 == null) goto L_01c2;
        androidx.appcompat.widget.MenuPopupWindow.setTouchModal(v6, v10);
        androidx.appcompat.widget.MenuPopupWindow.setEnterTransition(v6, v7);
        // direct: androidx.appcompat.view.menu.CascadingMenuPopup.getNextMenuPosition -> int
        result = androidx.appcompat.view.menu.CascadingMenuPopup.getNextMenuPosition(v0, v4);
        v11 = result;
        if (v11 != v5) goto L_00f0;
        v12 = 1;
        goto L_00f2;
        v12 = 0;
        v0.mLastPosition = v11; // int
        v13 = android.os.Build$VERSION.SDK_INT; // static int
        v14 = 26;
        v15 = 5;
        if (v13 < v14) goto L_0110;
        androidx.appcompat.widget.MenuPopupWindow.setAnchorView(v6, v9);
        v13 = 0;
        v14 = 0;
        goto L_0176;
        v13 = 2;
        v14 = new int[v13];
        v7 = v0.mAnchorView; // android.view.View
        android.view.View.getLocationOnScreen(v7, v14);
        v7 = new int[v13];
        android.view.View.getLocationOnScreen(v9, v7);
        v13 = v0.mDropDownGravity; // int
        v13 = v13 & 7;
        if (v13 != v15) goto L_015e;
        v13 = v0[v14];
        v15 = v0.mAnchorView; // android.view.View
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v15);
        v15 = result;
        v13 += v15;
        v0[v14] = v13;
        v13 = v0[v7];
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v9);
        v15 = result;
        v13 += v15;
        v0[v7] = v13;
        v13 = v0[v7];
        v15 = v0[v14];
        v13 -= v15;
        v15 = v0[v7];
        v0 = v1[v14];
        v15 = v15 - v16;
        v14 = v15;
        v7 = v0.mDropDownGravity; // int
        v15 = 5;
        v7 &= v15;
        if (v7 != v15) goto L_019a;
        if (v12 == null) goto L_018c;
        v7 = v13 + v4;
        goto L_01ae;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v9);
        v7 = result;
        v7 = v13 - v7;
        goto L_01ae;
        if (v12 == null) goto L_01aa;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v9);
        v7 = result;
        v7 += v13;
        goto L_01ae;
        v7 = v13 - v4;
        androidx.appcompat.widget.MenuPopupWindow.setHorizontalOffset(v6, v7);
        androidx.appcompat.widget.MenuPopupWindow.setOverlapAnchor(v6, v5);
        androidx.appcompat.widget.MenuPopupWindow.setVerticalOffset(v6, v14);
        goto L_01f4;
        v5 = v0.mHasXOffset; // boolean
        if (v5 == null) goto L_01d4;
        v5 = v0.mXOffset; // int
        androidx.appcompat.widget.MenuPopupWindow.setHorizontalOffset(v6, v5);
        v5 = v0.mHasYOffset; // boolean
        if (v5 == null) goto L_01e6;
        v5 = v0.mYOffset; // int
        androidx.appcompat.widget.MenuPopupWindow.setVerticalOffset(v6, v5);
        result = androidx.appcompat.view.menu.CascadingMenuPopup.getEpicenterBounds(v17); // android.graphics.Rect
        v5 = result;
        androidx.appcompat.widget.MenuPopupWindow.setEpicenterBounds(v6, v5);
        v5 = new androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo();
        v7 = v0.mLastPosition; // int
        v5 = /* new androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo(v6, v1, v7); */ androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.<init>(v5, v6, v1, v7);
        v7 = v0.mShowingMenus; // java.util.List
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v7, v5);
        androidx.appcompat.widget.MenuPopupWindow.show(v6);
        // virtual: androidx.appcompat.widget.MenuPopupWindow.getListView -> android.widget.ListView
        result = androidx.appcompat.widget.MenuPopupWindow.getListView(v6);
        v7 = result;
        android.widget.ListView.setOnKeyListener(v7, v0);
        if (v8 != null) goto L_027c;
        v11 = v0.mShowTitle; // boolean
        if (v11 == null) goto L_027c;
        result = androidx.appcompat.view.menu.MenuBuilder.getHeaderTitle(v18); // java.lang.CharSequence
        v11 = result;
        if (v11 == null) goto L_027c;
        v11 = androidx.appcompat.R$layout.abc_popup_menu_header_item_layout; // static int
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v2, v11, v7, v10);
        v11 = result;
        v11 = (android.widget.FrameLayout) v0;
        v12 = 16908310;
        // virtual: android.widget.FrameLayout.findViewById -> android.view.View
        result = android.widget.FrameLayout.findViewById(v11, v12);
        v12 = result;
        v12 = (android.widget.TextView) v0;
        android.widget.FrameLayout.setEnabled(v11, v10);
        result = androidx.appcompat.view.menu.MenuBuilder.getHeaderTitle(v18); // java.lang.CharSequence
        v13 = result;
        android.widget.TextView.setText(v12, v13);
        v13 = 0;
        android.widget.ListView.addHeaderView(v7, v11, v13, v10);
        androidx.appcompat.widget.MenuPopupWindow.show(v6);
        return;
    }

    public boolean isAtLeastQ() {
        v1 = this;
        v2 = v7;
        v0 = v1.mContext; // android.content.Context
        androidx.appcompat.view.menu.MenuBuilder.addMenuPresenter(v2, v1, v0);
        // virtual: androidx.appcompat.view.menu.CascadingMenuPopup.isShowing -> boolean
        result = androidx.appcompat.view.menu.CascadingMenuPopup.isShowing(v1);
        v0 = result;
        if (v0 == null) goto L_0026;
        androidx.appcompat.view.menu.CascadingMenuPopup.showMenu(v1, v2);
        goto L_0030;
        v0 = v1.mPendingMenus; // java.util.List
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v2);
        return;
    }

    protected void onCancel() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void cancel() {
        v5 = this;
        v0 = v5.mShowingMenus; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v0 = result;
        if (v0 <= 0) goto L_0054;
        v1 = v5.mShowingMenus; // java.util.List
        v2 = new androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo[v0];
        // interface: java.util.List.toArray -> java.lang.Object[]
        result = java.util.List.toArray(v1, v2);
        v1 = result;
        v1 = (androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo[]) v0;
        v2 = v0 + -1;
        if (v2 < 0) goto L_0054;
        v3 = v0[v1];
        v4 = v3.window; // androidx.appcompat.widget.MenuPopupWindow
        // virtual: androidx.appcompat.widget.MenuPopupWindow.isShowing -> boolean
        result = androidx.appcompat.widget.MenuPopupWindow.isShowing(v4);
        v4 = result;
        if (v4 == null) goto L_004e;
        v4 = v3.window; // androidx.appcompat.widget.MenuPopupWindow
        androidx.appcompat.widget.MenuPopupWindow.dismiss(v4);
        v2 = v2 + -1;
        goto L_002c;
        return;
    }

    public void throwIfCanceled() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public androidx.core.os.LocaleListCompat getLocales(android.content.res.Configuration p0) {
        v2 = this;
        v0 = v2.mShowingMenus; // java.util.List
        // interface: java.util.List.isEmpty -> boolean
        result = java.util.List.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_0018;
        v0 = 0;
        goto L_003c;
        v0 = v2.mShowingMenus; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v1 = result;
        v1 = v1 + -1;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v0, v1);
        v0 = result;
        v0 = (androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) v0;
        // virtual: androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.getListView -> android.widget.ListView
        result = androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.getListView(v0);
        v0 = result;
        return v0;
    }

    public void CascadingMenuPopup() {
        v2 = this;
        v0 = v2.mShowingMenus; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v0 = result;
        v1 = 0;
        if (v0 <= 0) goto L_0038;
        v0 = v2.mShowingMenus; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v0, v1);
        v0 = result;
        v0 = (androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) v0;
        v0 = v0.window; // androidx.appcompat.widget.MenuPopupWindow
        // virtual: androidx.appcompat.widget.MenuPopupWindow.isShowing -> boolean
        result = androidx.appcompat.widget.MenuPopupWindow.isShowing(v0);
        v0 = result;
        if (v0 == null) goto L_0038;
        v1 = 1;
        return v1;
    }

    public void CascadingMenuPopup() {
        v8 = this;
        v9 = v15;
        v10 = v16;
        // direct: androidx.appcompat.view.menu.CascadingMenuPopup.findIndexOfAddedMenu -> int
        result = androidx.appcompat.view.menu.CascadingMenuPopup.findIndexOfAddedMenu(v8, v9);
        v0 = result;
        if (v0 >= 0) goto L_001a;
        return;
        v1 = v0 + 1;
        v2 = v8.mShowingMenus; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v2);
        v2 = result;
        v3 = 0;
        if (v1 >= v2) goto L_004a;
        v2 = v8.mShowingMenus; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v1);
        v2 = result;
        v2 = (androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) v0;
        v4 = v2.menu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.close(v4, v3);
        v2 = v8.mShowingMenus; // java.util.List
        // interface: java.util.List.remove -> java.lang.Object
        result = java.util.List.remove(v2, v0);
        v2 = result;
        v2 = (androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) v0;
        v4 = v2.menu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.removeMenuPresenter(v4, v8);
        v4 = v8.mShouldCloseImmediately; // boolean
        v5 = 0;
        if (v4 == null) goto L_0082;
        v4 = v2.window; // androidx.appcompat.widget.MenuPopupWindow
        androidx.appcompat.widget.MenuPopupWindow.setExitTransition(v4, v5);
        v4 = v2.window; // androidx.appcompat.widget.MenuPopupWindow
        androidx.appcompat.widget.MenuPopupWindow.setAnimationStyle(v4, v3);
        v4 = v2.window; // androidx.appcompat.widget.MenuPopupWindow
        androidx.appcompat.widget.MenuPopupWindow.dismiss(v4);
        v4 = v8.mShowingMenus; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v4);
        v4 = result;
        if (v4 <= 0) goto L_00ba;
        v6 = v8.mShowingMenus; // java.util.List
        v7 = v4 + -1;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v6, v7);
        v6 = result;
        v6 = (androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) v0;
        v6 = v6.position; // int
        v8.mLastPosition = v6; // int
        goto L_00c6;
        // direct: androidx.appcompat.view.menu.CascadingMenuPopup.getInitialMenuPosition -> int
        result = androidx.appcompat.view.menu.CascadingMenuPopup.getInitialMenuPosition(v8);
        v6 = result;
        v8.mLastPosition = v6; // int
        if (v4 != null) goto L_0120;
        androidx.appcompat.view.menu.CascadingMenuPopup.dismiss(v8);
        v3 = v8.mPresenterCallback; // androidx.appcompat.view.menu.MenuPresenter$Callback
        if (v3 == null) goto L_00e0;
        v6 = 1;
        androidx.appcompat.view.menu.MenuPresenter$Callback.onCloseMenu(v3, v9, v6);
        v3 = v8.mTreeObserver; // android.view.ViewTreeObserver
        if (v3 == null) goto L_0106;
        // virtual: android.view.ViewTreeObserver.isAlive -> boolean
        result = android.view.ViewTreeObserver.isAlive(v3);
        v3 = result;
        if (v3 == null) goto L_0102;
        v3 = v8.mTreeObserver; // android.view.ViewTreeObserver
        v6 = v8.mGlobalLayoutListener; // android.view.ViewTreeObserver$OnGlobalLayoutListener
        android.view.ViewTreeObserver.removeGlobalOnLayoutListener(v3, v6);
        v8.mTreeObserver = v5; // android.view.ViewTreeObserver
        v3 = v8.mShownAnchorView; // android.view.View
        v5 = v8.mAttachStateChangeListener; // android.view.View$OnAttachStateChangeListener
        android.view.View.removeOnAttachStateChangeListener(v3, v5);
        v3 = v8.mOnDismissListener; // android.widget.PopupWindow$OnDismissListener
        android.widget.PopupWindow$OnDismissListener.onDismiss(v3);
        goto L_013e;
        if (v10 == null) goto L_013e;
        v5 = v8.mShowingMenus; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v5, v3);
        v5 = result;
        v5 = (androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) v0;
        v6 = v5.menu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.close(v6, v3);
        return;
    }

    public boolean postDelayed(android.os.Handler p0, java.lang.Runnable p1, java.lang.Object p2, long p3) {
        v5 = this;
        v0 = 0;
        v1 = 0;
        v2 = v5.mShowingMenus; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v2);
        v2 = result;
        if (v1 >= v2) goto L_0042;
        v3 = v5.mShowingMenus; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v3, v1);
        v3 = result;
        v3 = (androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) v0;
        v4 = v3.window; // androidx.appcompat.widget.MenuPopupWindow
        // virtual: androidx.appcompat.widget.MenuPopupWindow.isShowing -> boolean
        result = androidx.appcompat.widget.MenuPopupWindow.isShowing(v4);
        v4 = result;
        if (v4 != null) goto L_003c;
        v0 = v3;
        goto L_0042;
        v1 = v1 + 1;
        goto L_0014;
        if (v0 == null) goto L_0052;
        v1 = v0.menu; // androidx.appcompat.view.menu.MenuBuilder
        v2 = 0;
        androidx.appcompat.view.menu.MenuBuilder.close(v1, v2);
        return;
    }

    public void CascadingMenuPopup() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        // virtual: android.view.KeyEvent.getAction -> int
        result = android.view.KeyEvent.getAction(v5);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_002e;
        v0 = 82;
        if (v4 != v0) goto L_002e;
        androidx.appcompat.view.menu.CascadingMenuPopup.dismiss(v2);
        return v1;
        v0 = 0;
        return v0;
    }

    public java.util.Locale forLanguageTag(java.lang.String p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public java.lang.String toLanguageTag(java.util.Locale p0) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void CascadingMenuPopup() {
        v4 = this;
        v5 = v10;
        v0 = v4.mShowingMenus; // java.util.List
        // interface: java.util.List.iterator -> java.util.Iterator
        result = java.util.List.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        v2 = 1;
        if (v1 == null) goto L_0048;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) v0;
        v3 = v1.menu; // androidx.appcompat.view.menu.MenuBuilder
        if (v5 != v3) goto L_0046;
        // virtual: androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.getListView -> android.widget.ListView
        result = androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.getListView(v1);
        v0 = result;
        // virtual: android.widget.ListView.requestFocus -> boolean
        result = android.widget.ListView.requestFocus(v0);
        return v2;
        goto L_0014;
        // virtual: androidx.appcompat.view.menu.SubMenuBuilder.hasVisibleItems -> boolean
        result = androidx.appcompat.view.menu.SubMenuBuilder.hasVisibleItems(v5);
        v0 = result;
        if (v0 == null) goto L_006a;
        androidx.appcompat.view.menu.CascadingMenuPopup.addMenu(v4, v5);
        v0 = v4.mPresenterCallback; // androidx.appcompat.view.menu.MenuPresenter$Callback
        if (v0 == null) goto L_0068;
        // interface: androidx.appcompat.view.menu.MenuPresenter$Callback.onOpenSubMenu -> boolean
        result = androidx.appcompat.view.menu.MenuPresenter$Callback.onOpenSubMenu(v0, v5);
        return v2;
        v0 = 0;
        return v0;
    }

    public boolean equals(java.lang.Object p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mAnchorView; // android.view.View
        if (v0 == v3) goto L_002c;
        v2.mAnchorView = v3; // android.view.View
        v0 = v2.mRawDropDownGravity; // int
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v3);
        v1 = result;
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v0, v1);
        v0 = result;
        v2.mDropDownGravity = v0; // int
        return;
    }

    public java.util.Locale get(int p0) {
        v0 = this;
        v1 = p0;
        v0.mPresenterCallback = v1; // androidx.appcompat.view.menu.MenuPresenter$Callback
        return;
    }

    public java.util.Locale getFirstMatch(java.lang.String[] p0) {
        v0 = this;
        v1 = p0;
        v0.mForceShowIcon = v1; // boolean
        return;
    }

    public java.lang.Object getLocaleList() {
        v1 = this;
        v2 = v7;
        v0 = v1.mRawDropDownGravity; // int
        if (v0 == v2) goto L_002c;
        v1.mRawDropDownGravity = v2; // int
        v0 = v1.mAnchorView; // android.view.View
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v0);
        v0 = result;
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v2, v0);
        v0 = result;
        v1.mDropDownGravity = v0; // int
        return;
    }

    public int hashCode() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        v1.mHasXOffset = v0; // boolean
        v1.mXOffset = v2; // int
        return;
    }

    public int indexOf(java.util.Locale p0) {
        v0 = this;
        v1 = p0;
        v0.mOnDismissListener = v1; // android.widget.PopupWindow$OnDismissListener
        return;
    }

    public boolean isEmpty() {
        v0 = this;
        v1 = v6;
        v0.mShowTitle = v1; // boolean
        return;
    }

    public void setLocaleList(java.util.Locale[] p0) {
        v1 = this;
        v2 = p0;
        v0 = 1;
        v1.mHasYOffset = v0; // boolean
        v1.mYOffset = v2; // int
        return;
    }

    public int size() {
        v3 = this;
        // virtual: androidx.appcompat.view.menu.CascadingMenuPopup.isShowing -> boolean
        result = androidx.appcompat.view.menu.CascadingMenuPopup.isShowing(v3);
        v0 = result;
        if (v0 == null) goto L_0012;
        return;
        v0 = v3.mPendingMenus; // java.util.List
        // interface: java.util.List.iterator -> java.util.Iterator
        result = java.util.List.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_003e;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.appcompat.view.menu.MenuBuilder) v0;
        androidx.appcompat.view.menu.CascadingMenuPopup.showMenu(v3, v1);
        goto L_001e;
        v0 = v3.mPendingMenus; // java.util.List
        java.util.List.clear(v0);
        v0 = v3.mAnchorView; // android.view.View
        v3.mShownAnchorView = v0; // android.view.View
        if (v0 == null) goto L_008a;
        v1 = v3.mTreeObserver; // android.view.ViewTreeObserver
        if (v1 != null) goto L_0060;
        v1 = 1;
        goto L_0062;
        v1 = 0;
        // virtual: android.view.View.getViewTreeObserver -> android.view.ViewTreeObserver
        result = android.view.View.getViewTreeObserver(v0);
        v0 = result;
        v3.mTreeObserver = v0; // android.view.ViewTreeObserver
        if (v1 == null) goto L_007c;
        v2 = v3.mGlobalLayoutListener; // android.view.ViewTreeObserver$OnGlobalLayoutListener
        android.view.ViewTreeObserver.addOnGlobalLayoutListener(v0, v2);
        v0 = v3.mShownAnchorView; // android.view.View
        v2 = v3.mAttachStateChangeListener; // android.view.View$OnAttachStateChangeListener
        android.view.View.addOnAttachStateChangeListener(v0, v2);
        return;
    }

    public void CascadingMenuPopup() {
        v3 = this;
        v4 = v9;
        v0 = v3.mShowingMenus; // java.util.List
        // interface: java.util.List.iterator -> java.util.Iterator
        result = java.util.List.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_004c;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo) v0;
        // virtual: androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.getListView -> android.widget.ListView
        result = androidx.appcompat.view.menu.CascadingMenuPopup$CascadingMenuInfo.getListView(v1);
        v2 = result;
        // virtual: android.widget.ListView.getAdapter -> android.widget.ListAdapter
        result = android.widget.ListView.getAdapter(v2);
        v2 = result;
        // static: androidx.appcompat.view.menu.CascadingMenuPopup.toMenuAdapter -> androidx.appcompat.view.menu.MenuAdapter
        result = androidx.appcompat.view.menu.CascadingMenuPopup.toMenuAdapter(v2);
        v2 = result;
        androidx.appcompat.view.menu.MenuAdapter.notifyDataSetChanged(v2);
        goto L_0014;
        return;
    }

}
