package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/StandardMenuPopup;
final class StandardMenuPopup extends androidx.appcompat.view.menu.MenuPopup implements android.widget.PopupWindow$OnDismissListener, android.widget.AdapterView$OnItemClickListener, androidx.appcompat.view.menu.MenuPresenter, android.view.View$OnKeyListener {

    // --- Static Fields ---
    private static final int ITEM_LAYOUT;

    // --- Instance Fields ---
    private final androidx.appcompat.view.menu.MenuAdapter mAdapter;
    private android.view.View mAnchorView;
    private final android.view.View$OnAttachStateChangeListener mAttachStateChangeListener;
    private int mContentWidth;
    private final android.content.Context mContext;
    private int mDropDownGravity;
    final android.view.ViewTreeObserver$OnGlobalLayoutListener mGlobalLayoutListener;
    private boolean mHasContentWidth;
    private final androidx.appcompat.view.menu.MenuBuilder mMenu;
    private android.widget.PopupWindow$OnDismissListener mOnDismissListener;
    private final boolean mOverflowOnly;
    final androidx.appcompat.widget.MenuPopupWindow mPopup;
    private final int mPopupMaxWidth;
    private final int mPopupStyleAttr;
    private final int mPopupStyleRes;
    private androidx.appcompat.view.menu.MenuPresenter$Callback mPresenterCallback;
    private boolean mShowTitle;
     android.view.View mShownAnchorView;
     android.view.ViewTreeObserver mTreeObserver;
    private boolean mWasDismissed;

    static {
        v0 = androidx.appcompat.R$layout.abc_popup_menu_item_layout; // static int
        androidx.appcompat.view.menu.StandardMenuPopup.ITEM_LAYOUT = v0; // static int
        return;
    }

    public void StandardMenuPopup(android.content.Context p0, androidx.appcompat.view.menu.MenuBuilder p1, android.view.View p2, int p3, int p4, boolean p5) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v8 = p3;
        v9 = p4;
        v10 = p5;
        v4 = /* new androidx.appcompat.view.menu.MenuPopup(); */ androidx.appcompat.view.menu.MenuPopup.<init>(v4);
        v0 = new androidx.appcompat.view.menu.StandardMenuPopup$1();
        v0 = /* new androidx.appcompat.view.menu.StandardMenuPopup$1(v4); */ androidx.appcompat.view.menu.StandardMenuPopup$1.<init>(v0, v4);
        v4.mGlobalLayoutListener = v0; // android.view.ViewTreeObserver$OnGlobalLayoutListener
        v0 = new androidx.appcompat.view.menu.StandardMenuPopup$2();
        v0 = /* new androidx.appcompat.view.menu.StandardMenuPopup$2(v4); */ androidx.appcompat.view.menu.StandardMenuPopup$2.<init>(v0, v4);
        v4.mAttachStateChangeListener = v0; // android.view.View$OnAttachStateChangeListener
        v0 = 0;
        v4.mDropDownGravity = v0; // int
        v4.mContext = v5; // android.content.Context
        v4.mMenu = v6; // androidx.appcompat.view.menu.MenuBuilder
        v4.mOverflowOnly = v10; // boolean
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v5);
        v0 = result;
        v1 = new androidx.appcompat.view.menu.MenuAdapter();
        v2 = androidx.appcompat.view.menu.StandardMenuPopup.ITEM_LAYOUT; // static int
        v1 = /* new androidx.appcompat.view.menu.MenuAdapter(v6, v0, v10, v2); */ androidx.appcompat.view.menu.MenuAdapter.<init>(v1, v6, v0, v10, v2);
        v4.mAdapter = v1; // androidx.appcompat.view.menu.MenuAdapter
        v4.mPopupStyleAttr = v8; // int
        v4.mPopupStyleRes = v9; // int
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v5);
        v1 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v1);
        v2 = result;
        v2 = v2.widthPixels; // int
        v2 = v2 / 2;
        v3 = androidx.appcompat.R$dimen.abc_config_prefDialogWidth; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v1, v3);
        v3 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v3);
        v2 = result;
        v4.mPopupMaxWidth = v2; // int
        v4.mAnchorView = v7; // android.view.View
        v2 = new androidx.appcompat.widget.MenuPopupWindow();
        v3 = 0;
        v2 = /* new androidx.appcompat.widget.MenuPopupWindow(v5, v3, v8, v9); */ androidx.appcompat.widget.MenuPopupWindow.<init>(v2, v5, v3, v8, v9);
        v4.mPopup = v2; // androidx.appcompat.widget.MenuPopupWindow
        androidx.appcompat.view.menu.MenuBuilder.addMenuPresenter(v6, v4, v5);
        return;
    }

    private boolean tryShow() {
        v9 = this;
        // virtual: androidx.appcompat.view.menu.StandardMenuPopup.isShowing -> boolean
        result = androidx.appcompat.view.menu.StandardMenuPopup.isShowing(v9);
        v0 = result;
        v1 = 1;
        if (v0 == null) goto L_0014;
        return v1;
        v0 = v9.mWasDismissed; // boolean
        v2 = 0;
        if (v0 != null) goto L_018a;
        v0 = v9.mAnchorView; // android.view.View
        if (v0 != null) goto L_002a;
        goto L_018a;
        v9.mShownAnchorView = v0; // android.view.View
        v0 = v9.mPopup; // androidx.appcompat.widget.MenuPopupWindow
        androidx.appcompat.widget.MenuPopupWindow.setOnDismissListener(v0, v9);
        v0 = v9.mPopup; // androidx.appcompat.widget.MenuPopupWindow
        androidx.appcompat.widget.MenuPopupWindow.setOnItemClickListener(v0, v9);
        v0 = v9.mPopup; // androidx.appcompat.widget.MenuPopupWindow
        androidx.appcompat.widget.MenuPopupWindow.setModal(v0, v1);
        v0 = v9.mShownAnchorView; // android.view.View
        v3 = v9.mTreeObserver; // android.view.ViewTreeObserver
        if (v3 != null) goto L_005c;
        v3 = 1;
        goto L_005e;
        v3 = 0;
        // virtual: android.view.View.getViewTreeObserver -> android.view.ViewTreeObserver
        result = android.view.View.getViewTreeObserver(v0);
        v4 = result;
        v9.mTreeObserver = v4; // android.view.ViewTreeObserver
        if (v3 == null) goto L_0078;
        v5 = v9.mGlobalLayoutListener; // android.view.ViewTreeObserver$OnGlobalLayoutListener
        android.view.ViewTreeObserver.addOnGlobalLayoutListener(v4, v5);
        v4 = v9.mAttachStateChangeListener; // android.view.View$OnAttachStateChangeListener
        android.view.View.addOnAttachStateChangeListener(v0, v4);
        v4 = v9.mPopup; // androidx.appcompat.widget.MenuPopupWindow
        androidx.appcompat.widget.MenuPopupWindow.setAnchorView(v4, v0);
        v4 = v9.mPopup; // androidx.appcompat.widget.MenuPopupWindow
        v5 = v9.mDropDownGravity; // int
        androidx.appcompat.widget.MenuPopupWindow.setDropDownGravity(v4, v5);
        v4 = v9.mHasContentWidth; // boolean
        v5 = 0;
        if (v4 != null) goto L_00c0;
        v4 = v9.mAdapter; // androidx.appcompat.view.menu.MenuAdapter
        v6 = v9.mContext; // android.content.Context
        v7 = v9.mPopupMaxWidth; // int
        // static: androidx.appcompat.view.menu.StandardMenuPopup.measureIndividualMenuWidth -> int
        result = androidx.appcompat.view.menu.StandardMenuPopup.measureIndividualMenuWidth(v4, v5, v6, v7);
        v4 = result;
        v9.mContentWidth = v4; // int
        v9.mHasContentWidth = v1; // boolean
        v4 = v9.mPopup; // androidx.appcompat.widget.MenuPopupWindow
        v6 = v9.mContentWidth; // int
        androidx.appcompat.widget.MenuPopupWindow.setContentWidth(v4, v6);
        v4 = v9.mPopup; // androidx.appcompat.widget.MenuPopupWindow
        v6 = 2;
        androidx.appcompat.widget.MenuPopupWindow.setInputMethodMode(v4, v6);
        v4 = v9.mPopup; // androidx.appcompat.widget.MenuPopupWindow
        // virtual: androidx.appcompat.view.menu.StandardMenuPopup.getEpicenterBounds -> android.graphics.Rect
        result = androidx.appcompat.view.menu.StandardMenuPopup.getEpicenterBounds(v9);
        v6 = result;
        androidx.appcompat.widget.MenuPopupWindow.setEpicenterBounds(v4, v6);
        v4 = v9.mPopup; // androidx.appcompat.widget.MenuPopupWindow
        androidx.appcompat.widget.MenuPopupWindow.show(v4);
        v4 = v9.mPopup; // androidx.appcompat.widget.MenuPopupWindow
        // virtual: androidx.appcompat.widget.MenuPopupWindow.getListView -> android.widget.ListView
        result = androidx.appcompat.widget.MenuPopupWindow.getListView(v4);
        v4 = result;
        android.widget.ListView.setOnKeyListener(v4, v9);
        v6 = v9.mShowTitle; // boolean
        if (v6 == null) goto L_0170;
        v6 = v9.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getHeaderTitle -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.MenuBuilder.getHeaderTitle(v6);
        v6 = result;
        if (v6 == null) goto L_0170;
        v6 = v9.mContext; // android.content.Context
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v6);
        v6 = result;
        v7 = androidx.appcompat.R$layout.abc_popup_menu_header_item_layout; // static int
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v6, v7, v4, v2);
        v6 = result;
        v6 = (android.widget.FrameLayout) v0;
        v7 = 16908310;
        // virtual: android.widget.FrameLayout.findViewById -> android.view.View
        result = android.widget.FrameLayout.findViewById(v6, v7);
        v7 = result;
        v7 = (android.widget.TextView) v0;
        if (v7 == null) goto L_0164;
        v8 = v9.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getHeaderTitle -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.MenuBuilder.getHeaderTitle(v8);
        v8 = result;
        android.widget.TextView.setText(v7, v8);
        android.widget.FrameLayout.setEnabled(v6, v2);
        android.widget.ListView.addHeaderView(v4, v6, v5, v2);
        v2 = v9.mPopup; // androidx.appcompat.widget.MenuPopupWindow
        v5 = v9.mAdapter; // androidx.appcompat.view.menu.MenuAdapter
        androidx.appcompat.widget.MenuPopupWindow.setAdapter(v2, v5);
        v2 = v9.mPopup; // androidx.appcompat.widget.MenuPopupWindow
        androidx.appcompat.widget.MenuPopupWindow.show(v2);
        return v1;
        return v2;
    }

    public boolean equals(java.lang.Object p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public java.util.List findAccessibilityNodeInfosByText(java.lang.String p0) {
        v1 = this;
        // virtual: androidx.appcompat.view.menu.StandardMenuPopup.isShowing -> boolean
        result = androidx.appcompat.view.menu.StandardMenuPopup.isShowing(v1);
        v0 = result;
        if (v0 == null) goto L_001a;
        v0 = v1.mPopup; // androidx.appcompat.widget.MenuPopupWindow
        androidx.appcompat.widget.MenuPopupWindow.dismiss(v0);
        return;
    }

    public java.util.List findAccessibilityNodeInfosByViewId(java.lang.String p0) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat focusSearch(int p0) {
        v1 = this;
        v0 = v1.mPopup; // androidx.appcompat.widget.MenuPopupWindow
        // virtual: androidx.appcompat.widget.MenuPopupWindow.getListView -> android.widget.ListView
        result = androidx.appcompat.widget.MenuPopupWindow.getListView(v0);
        v0 = result;
        return v0;
    }

    public java.util.List getActionList() {
        v1 = this;
        v0 = v1.mWasDismissed; // boolean
        if (v0 != null) goto L_0020;
        v0 = v1.mPopup; // androidx.appcompat.widget.MenuPopupWindow
        // virtual: androidx.appcompat.widget.MenuPopupWindow.isShowing -> boolean
        result = androidx.appcompat.widget.MenuPopupWindow.isShowing(v0);
        v0 = result;
        if (v0 == null) goto L_0020;
        v0 = 1;
        goto L_0022;
        v0 = 0;
        return v0;
    }

    public int getActions() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        if (v2 == v0) goto L_0016;
        return;
        androidx.appcompat.view.menu.StandardMenuPopup.dismiss(v1);
        v0 = v1.mPresenterCallback; // androidx.appcompat.view.menu.MenuPresenter$Callback
        if (v0 == null) goto L_002a;
        androidx.appcompat.view.menu.MenuPresenter$Callback.onCloseMenu(v0, v2, v3);
        return;
    }

    public boolean getBooleanProperty(int p0) {
        v2 = this;
        v0 = 1;
        v2.mWasDismissed = v0; // boolean
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.close(v0);
        v0 = v2.mTreeObserver; // android.view.ViewTreeObserver
        if (v0 == null) goto L_004c;
        // virtual: android.view.ViewTreeObserver.isAlive -> boolean
        result = android.view.ViewTreeObserver.isAlive(v0);
        v0 = result;
        if (v0 != null) goto L_0038;
        v0 = v2.mShownAnchorView; // android.view.View
        // virtual: android.view.View.getViewTreeObserver -> android.view.ViewTreeObserver
        result = android.view.View.getViewTreeObserver(v0);
        v0 = result;
        v2.mTreeObserver = v0; // android.view.ViewTreeObserver
        v0 = v2.mTreeObserver; // android.view.ViewTreeObserver
        v1 = v2.mGlobalLayoutListener; // android.view.ViewTreeObserver$OnGlobalLayoutListener
        android.view.ViewTreeObserver.removeGlobalOnLayoutListener(v0, v1);
        v0 = 0;
        v2.mTreeObserver = v0; // android.view.ViewTreeObserver
        v0 = v2.mShownAnchorView; // android.view.View
        v1 = v2.mAttachStateChangeListener; // android.view.View$OnAttachStateChangeListener
        android.view.View.removeOnAttachStateChangeListener(v0, v1);
        v0 = v2.mOnDismissListener; // android.widget.PopupWindow$OnDismissListener
        if (v0 == null) goto L_0068;
        android.widget.PopupWindow$OnDismissListener.onDismiss(v0);
        return;
    }

    public void getBoundsInParent(android.graphics.Rect p0) {
        v2 = this;
        v3 = p0;
        v4 = v11;
        v5 = v12;
        // virtual: android.view.KeyEvent.getAction -> int
        result = android.view.KeyEvent.getAction(v5);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_002e;
        v0 = 82;
        if (v4 != v0) goto L_002e;
        androidx.appcompat.view.menu.StandardMenuPopup.dismiss(v2);
        return v1;
        v0 = 0;
        return v0;
    }

    public void getBoundsInScreen(android.graphics.Rect p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat getChild(int p0) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public int getChildCount() {
        v9 = this;
        v10 = v15;
        // virtual: androidx.appcompat.view.menu.SubMenuBuilder.hasVisibleItems -> boolean
        result = androidx.appcompat.view.menu.SubMenuBuilder.hasVisibleItems(v10);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_00d0;
        v0 = new androidx.appcompat.view.menu.MenuPopupHelper();
        v3 = v9.mContext; // android.content.Context
        v5 = v9.mShownAnchorView; // android.view.View
        v6 = v9.mOverflowOnly; // boolean
        v7 = v9.mPopupStyleAttr; // int
        v8 = v9.mPopupStyleRes; // int
        v2 = v0;
        v4 = v10;
        androidx.appcompat.view.menu.MenuPopupHelper.<init>(v2, v3, v4, v5, v6, v7, v8);
        v2 = v9.mPresenterCallback; // androidx.appcompat.view.menu.MenuPresenter$Callback
        androidx.appcompat.view.menu.MenuPopupHelper.setPresenterCallback(v0, v2);
        // static: androidx.appcompat.view.menu.MenuPopup.shouldPreserveIconSpacing -> boolean
        result = androidx.appcompat.view.menu.MenuPopup.shouldPreserveIconSpacing(v10);
        v2 = result;
        androidx.appcompat.view.menu.MenuPopupHelper.setForceShowIcon(v0, v2);
        v2 = v9.mOnDismissListener; // android.widget.PopupWindow$OnDismissListener
        androidx.appcompat.view.menu.MenuPopupHelper.setOnDismissListener(v0, v2);
        v2 = 0;
        v9.mOnDismissListener = v2; // android.widget.PopupWindow$OnDismissListener
        v2 = v9.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.close(v2, v1);
        v2 = v9.mPopup; // androidx.appcompat.widget.MenuPopupWindow
        // virtual: androidx.appcompat.widget.MenuPopupWindow.getHorizontalOffset -> int
        result = androidx.appcompat.widget.MenuPopupWindow.getHorizontalOffset(v2);
        v2 = result;
        v3 = v9.mPopup; // androidx.appcompat.widget.MenuPopupWindow
        // virtual: androidx.appcompat.widget.MenuPopupWindow.getVerticalOffset -> int
        result = androidx.appcompat.widget.MenuPopupWindow.getVerticalOffset(v3);
        v3 = result;
        v4 = v9.mDropDownGravity; // int
        v5 = v9.mAnchorView; // android.view.View
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v5);
        v5 = result;
        // static: android.view.Gravity.getAbsoluteGravity -> int
        result = android.view.Gravity.getAbsoluteGravity(v4, v5);
        v4 = result;
        v4 = v4 & 7;
        v5 = 5;
        if (v4 != v5) goto L_00b2;
        v5 = v9.mAnchorView; // android.view.View
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v5);
        v5 = result;
        v2 += v5;
        // virtual: androidx.appcompat.view.menu.MenuPopupHelper.tryShow -> boolean
        result = androidx.appcompat.view.menu.MenuPopupHelper.tryShow(v0, v2, v3);
        v5 = result;
        if (v5 == null) goto L_00d0;
        v1 = v9.mPresenterCallback; // androidx.appcompat.view.menu.MenuPresenter$Callback
        if (v1 == null) goto L_00cc;
        // interface: androidx.appcompat.view.menu.MenuPresenter$Callback.onOpenSubMenu -> boolean
        result = androidx.appcompat.view.menu.MenuPresenter$Callback.onOpenSubMenu(v1, v10);
        v1 = 1;
        return v1;
        return v1;
    }

    public java.lang.CharSequence getClassName() {
        v0 = this;
        v1 = v6;
        v0.mAnchorView = v1; // android.view.View
        return;
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat getCollectionInfo() {
        v0 = this;
        v1 = v6;
        v0.mPresenterCallback = v1; // androidx.appcompat.view.menu.MenuPresenter$Callback
        return;
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat getCollectionItemInfo() {
        v1 = this;
        v2 = v7;
        v0 = v1.mAdapter; // androidx.appcompat.view.menu.MenuAdapter
        androidx.appcompat.view.menu.MenuAdapter.setForceShowIcon(v0, v2);
        return;
    }

    public java.lang.CharSequence getContentDescription() {
        v0 = this;
        v1 = v6;
        v0.mDropDownGravity = v1; // int
        return;
    }

    public int getDrawingOrder() {
        v1 = this;
        v2 = v7;
        v0 = v1.mPopup; // androidx.appcompat.widget.MenuPopupWindow
        androidx.appcompat.widget.MenuPopupWindow.setHorizontalOffset(v0, v2);
        return;
    }

    public java.lang.CharSequence getError() {
        v0 = this;
        v1 = v6;
        v0.mOnDismissListener = v1; // android.widget.PopupWindow$OnDismissListener
        return;
    }

    public android.os.Bundle getExtras() {
        v0 = this;
        v1 = v6;
        v0.mShowTitle = v1; // boolean
        return;
    }

    public java.lang.CharSequence getHintText() {
        v1 = this;
        v2 = v7;
        v0 = v1.mPopup; // androidx.appcompat.widget.MenuPopupWindow
        androidx.appcompat.widget.MenuPopupWindow.setVerticalOffset(v0, v2);
        return;
    }

    public java.lang.Object getInfo() {
        v2 = this;
        // direct: androidx.appcompat.view.menu.StandardMenuPopup.tryShow -> boolean
        result = androidx.appcompat.view.menu.StandardMenuPopup.tryShow(v2);
        v0 = result;
        if (v0 == null) goto L_0012;
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "StandardMenuPopup cannot be used without an anchor";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat getLabelFor() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        v1.mHasContentWidth = v0; // boolean
        v0 = v1.mAdapter; // androidx.appcompat.view.menu.MenuAdapter
        if (v0 == null) goto L_001c;
        androidx.appcompat.view.menu.MenuAdapter.notifyDataSetChanged(v0);
        return;
    }

}
