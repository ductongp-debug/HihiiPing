package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/MenuPopupHelper;
public class MenuPopupHelper implements androidx.appcompat.view.menu.MenuHelper {

    // --- Static Fields ---
    private static final int TOUCH_EPICENTER_SIZE_DP;

    // --- Instance Fields ---
    private android.view.View mAnchorView;
    private final android.content.Context mContext;
    private int mDropDownGravity;
    private boolean mForceShowIcon;
    private final android.widget.PopupWindow$OnDismissListener mInternalOnDismissListener;
    private final androidx.appcompat.view.menu.MenuBuilder mMenu;
    private android.widget.PopupWindow$OnDismissListener mOnDismissListener;
    private final boolean mOverflowOnly;
    private androidx.appcompat.view.menu.MenuPopup mPopup;
    private final int mPopupStyleAttr;
    private final int mPopupStyleRes;
    private androidx.appcompat.view.menu.MenuPresenter$Callback mPresenterCallback;

    public void MenuPopupHelper(android.content.Context p0, androidx.appcompat.view.menu.MenuBuilder p1) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v5 = androidx.appcompat.R$attr.popupMenuStyle; // static int
        v3 = 0;
        v4 = 0;
        v6 = 0;
        v0 = v7;
        v1 = v8;
        v2 = v9;
        androidx.appcompat.view.menu.MenuPopupHelper.<init>(v0, v1, v2, v3, v4, v5, v6);
        return;
    }

    public void MenuPopupHelper(android.content.Context p0, androidx.appcompat.view.menu.MenuBuilder p1, android.view.View p2) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v5 = androidx.appcompat.R$attr.popupMenuStyle; // static int
        v4 = 0;
        v6 = 0;
        v0 = v7;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        androidx.appcompat.view.menu.MenuPopupHelper.<init>(v0, v1, v2, v3, v4, v5, v6);
        return;
    }

    public void MenuPopupHelper(android.content.Context p0, androidx.appcompat.view.menu.MenuBuilder p1, android.view.View p2, boolean p3, int p4) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        v12 = p4;
        v6 = 0;
        v0 = v7;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        androidx.appcompat.view.menu.MenuPopupHelper.<init>(v0, v1, v2, v3, v4, v5, v6);
        return;
    }

    public void MenuPopupHelper(android.content.Context p0, androidx.appcompat.view.menu.MenuBuilder p1, android.view.View p2, boolean p3, int p4, int p5) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v7 = p5;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = 8388611;
        v1.mDropDownGravity = v0; // int
        v0 = new androidx.appcompat.view.menu.MenuPopupHelper$1();
        v0 = /* new androidx.appcompat.view.menu.MenuPopupHelper$1(v1); */ androidx.appcompat.view.menu.MenuPopupHelper$1.<init>(v0, v1);
        v1.mInternalOnDismissListener = v0; // android.widget.PopupWindow$OnDismissListener
        v1.mContext = v2; // android.content.Context
        v1.mMenu = v3; // androidx.appcompat.view.menu.MenuBuilder
        v1.mAnchorView = v4; // android.view.View
        v1.mOverflowOnly = v5; // boolean
        v1.mPopupStyleAttr = v6; // int
        v1.mPopupStyleRes = v7; // int
        return;
    }

    private androidx.appcompat.view.menu.MenuPopup createPopup() {
        v14 = this;
        v0 = v14.mContext; // android.content.Context
        v1 = "window";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v0, v1);
        v0 = result;
        v0 = (android.view.WindowManager) v0;
        // interface: android.view.WindowManager.getDefaultDisplay -> android.view.Display
        result = android.view.WindowManager.getDefaultDisplay(v0);
        v1 = result;
        v2 = new android.graphics.Point();
        v2 = /* new android.graphics.Point(); */ android.graphics.Point.<init>(v2);
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        v4 = 17;
        if (v3 < v4) goto L_0040;
        android.view.Display.getRealSize(v1, v2);
        goto L_0046;
        android.view.Display.getSize(v1, v2);
        v3 = v2.x; // int
        v4 = v2.y; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v3, v4);
        v3 = result;
        v4 = v14.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v4);
        v4 = result;
        v5 = androidx.appcompat.R$dimen.abc_cascading_menus_min_smallest_width; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v4, v5);
        v4 = result;
        if (v3 < v4) goto L_0076;
        v5 = 1;
        goto L_0078;
        v5 = 0;
        if (v5 == null) goto L_009e;
        v12 = new androidx.appcompat.view.menu.CascadingMenuPopup();
        v7 = v14.mContext; // android.content.Context
        v8 = v14.mAnchorView; // android.view.View
        v9 = v14.mPopupStyleAttr; // int
        v10 = v14.mPopupStyleRes; // int
        v11 = v14.mOverflowOnly; // boolean
        v6 = v12;
        androidx.appcompat.view.menu.CascadingMenuPopup.<init>(v6, v7, v8, v9, v10, v11);
        goto L_00c2;
        v6 = new androidx.appcompat.view.menu.StandardMenuPopup();
        v8 = v14.mContext; // android.content.Context
        v9 = v14.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v10 = v14.mAnchorView; // android.view.View
        v11 = v14.mPopupStyleAttr; // int
        v12 = v14.mPopupStyleRes; // int
        v13 = v14.mOverflowOnly; // boolean
        v7 = v6;
        androidx.appcompat.view.menu.StandardMenuPopup.<init>(v7, v8, v9, v10, v11, v12, v13);
        v7 = v14.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuPopup.addMenu(v6, v7);
        v7 = v14.mInternalOnDismissListener; // android.widget.PopupWindow$OnDismissListener
        androidx.appcompat.view.menu.MenuPopup.setOnDismissListener(v6, v7);
        v7 = v14.mAnchorView; // android.view.View
        androidx.appcompat.view.menu.MenuPopup.setAnchorView(v6, v7);
        v7 = v14.mPresenterCallback; // androidx.appcompat.view.menu.MenuPresenter$Callback
        androidx.appcompat.view.menu.MenuPopup.setCallback(v6, v7);
        v7 = v14.mForceShowIcon; // boolean
        androidx.appcompat.view.menu.MenuPopup.setForceShowIcon(v6, v7);
        v7 = v14.mDropDownGravity; // int
        androidx.appcompat.view.menu.MenuPopup.setGravity(v6, v7);
        return v6;
    }

    private void showPopup(int p0, int p1, boolean p2, boolean p3) {
        v9 = this;
        v10 = p0;
        v11 = p1;
        v12 = p2;
        v13 = p3;
        // virtual: androidx.appcompat.view.menu.MenuPopupHelper.getPopup -> androidx.appcompat.view.menu.MenuPopup
        result = androidx.appcompat.view.menu.MenuPopupHelper.getPopup(v9);
        v0 = result;
        androidx.appcompat.view.menu.MenuPopup.setShowTitle(v0, v13);
        if (v12 == null) goto L_00aa;
        v1 = v9.mDropDownGravity; // int
        v2 = v9.mAnchorView; // android.view.View
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v2);
        v2 = result;
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v1, v2);
        v1 = result;
        v1 = v1 & 7;
        v2 = 5;
        if (v1 != v2) goto L_0056;
        v2 = v9.mAnchorView; // android.view.View
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v2);
        v2 = result;
        v10 -= v2;
        androidx.appcompat.view.menu.MenuPopup.setHorizontalOffset(v0, v10);
        androidx.appcompat.view.menu.MenuPopup.setVerticalOffset(v0, v11);
        v2 = v9.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v2);
        v2 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v2);
        v2 = result;
        v2 = v2.density; // float
        v3 = 48.0f; // 0x42400000
        v3 = v3 * v2;
        v4 = 2.0f; // 0x40000000
        v3 /= v4;
        v3 = (int) v3;
        v4 = new android.graphics.Rect();
        v5 = v10 - v3;
        v6 = v11 - v3;
        v7 = v10 + v3;
        v8 = v11 + v3;
        v4 = /* new android.graphics.Rect(v5, v6, v7, v8); */ android.graphics.Rect.<init>(v4, v5, v6, v7, v8);
        androidx.appcompat.view.menu.MenuPopup.setEpicenterBounds(v0, v4);
        androidx.appcompat.view.menu.MenuPopup.show(v0);
        return;
    }

    static {
        v1 = v5;
        // virtual: androidx.appcompat.view.menu.MenuPopupHelper.isShowing -> boolean
        result = androidx.appcompat.view.menu.MenuPopupHelper.isShowing(v1);
        v0 = result;
        if (v0 == null) goto L_001a;
        v0 = v1.mPopup; // androidx.appcompat.view.menu.MenuPopup
        androidx.appcompat.view.menu.MenuPopup.dismiss(v0);
        return;
    }

    public void MenuPopupHelper() {
        v1 = this;
        v0 = v1.mDropDownGravity; // int
        return v0;
    }

    public float getLegacyScrollFactor(android.view.ViewConfiguration p0, android.content.Context p1) {
        v1 = this;
        // virtual: androidx.appcompat.view.menu.MenuPopupHelper.getPopup -> androidx.appcompat.view.menu.MenuPopup
        result = androidx.appcompat.view.menu.MenuPopupHelper.getPopup(v1);
        v0 = result;
        // virtual: androidx.appcompat.view.menu.MenuPopup.getListView -> android.widget.ListView
        result = androidx.appcompat.view.menu.MenuPopup.getListView(v0);
        v0 = result;
        return v0;
    }

    public float getScaledHorizontalScrollFactor(android.view.ViewConfiguration p0, android.content.Context p1) {
        v1 = this;
        v0 = v1.mPopup; // androidx.appcompat.view.menu.MenuPopup
        if (v0 != null) goto L_0018;
        // direct: androidx.appcompat.view.menu.MenuPopupHelper.createPopup -> androidx.appcompat.view.menu.MenuPopup
        result = androidx.appcompat.view.menu.MenuPopupHelper.createPopup(v1);
        v0 = result;
        v1.mPopup = v0; // androidx.appcompat.view.menu.MenuPopup
        v0 = v1.mPopup; // androidx.appcompat.view.menu.MenuPopup
        return v0;
    }

    public int getScaledHoverSlop(android.view.ViewConfiguration p0) {
        v1 = this;
        v0 = v1.mPopup; // androidx.appcompat.view.menu.MenuPopup
        if (v0 == null) goto L_001c;
        // virtual: androidx.appcompat.view.menu.MenuPopup.isShowing -> boolean
        result = androidx.appcompat.view.menu.MenuPopup.isShowing(v0);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

    protected int getScaledPagingTouchSlop(android.view.ViewConfiguration p0) {
        v1 = this;
        v0 = 0;
        v1.mPopup = v0; // androidx.appcompat.view.menu.MenuPopup
        v0 = v1.mOnDismissListener; // android.widget.PopupWindow$OnDismissListener
        if (v0 == null) goto L_0018;
        android.widget.PopupWindow$OnDismissListener.onDismiss(v0);
        return;
    }

    public float getScaledVerticalScrollFactor(android.view.ViewConfiguration p0, android.content.Context p1) {
        v0 = this;
        v1 = p0;
        v0.mAnchorView = v1; // android.view.View
        return;
    }

    public boolean hasPermanentMenuKey(android.view.ViewConfiguration p0) {
        v1 = this;
        v2 = p0;
        v1.mForceShowIcon = v2; // boolean
        v0 = v1.mPopup; // androidx.appcompat.view.menu.MenuPopup
        if (v0 == null) goto L_001a;
        androidx.appcompat.view.menu.MenuPopup.setForceShowIcon(v0, v2);
        return;
    }

    public boolean shouldShowMenuShortcutsWhenKeyboardPresent(android.view.ViewConfiguration p0, android.content.Context p1) {
        v0 = this;
        v1 = p0;
        v0.mDropDownGravity = v1; // int
        return;
    }

    public void MenuPopupHelper() {
        v0 = this;
        v1 = v6;
        v0.mOnDismissListener = v1; // android.widget.PopupWindow$OnDismissListener
        return;
    }

    public int getLayoutMode(android.view.ViewGroup p0) {
        v1 = this;
        v2 = p0;
        v1.mPresenterCallback = v2; // androidx.appcompat.view.menu.MenuPresenter$Callback
        v0 = v1.mPopup; // androidx.appcompat.view.menu.MenuPopup
        if (v0 == null) goto L_001a;
        androidx.appcompat.view.menu.MenuPopup.setCallback(v0, v2);
        return;
    }

    public int getNestedScrollAxes(android.view.ViewGroup p0) {
        v2 = this;
        // virtual: androidx.appcompat.view.menu.MenuPopupHelper.tryShow -> boolean
        result = androidx.appcompat.view.menu.MenuPopupHelper.tryShow(v2);
        v0 = result;
        if (v0 == null) goto L_0012;
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "MenuPopupHelper cannot be used without an anchor";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public boolean isTransitionGroup(android.view.ViewGroup p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        // virtual: androidx.appcompat.view.menu.MenuPopupHelper.tryShow -> boolean
        result = androidx.appcompat.view.menu.MenuPopupHelper.tryShow(v2, v3, v4);
        v0 = result;
        if (v0 == null) goto L_001a;
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "MenuPopupHelper cannot be used without an anchor";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void setLayoutMode(android.view.ViewGroup p0, int p1) {
        v3 = this;
        // virtual: androidx.appcompat.view.menu.MenuPopupHelper.isShowing -> boolean
        result = androidx.appcompat.view.menu.MenuPopupHelper.isShowing(v3);
        v0 = result;
        v1 = 1;
        if (v0 == null) goto L_0014;
        return v1;
        v0 = v3.mAnchorView; // android.view.View
        v2 = 0;
        if (v0 != null) goto L_0020;
        return v2;
        androidx.appcompat.view.menu.MenuPopupHelper.showPopup(v3, v2, v2, v2, v2);
        return v1;
    }

    public void setMotionEventSplittingEnabled(android.view.ViewGroup p0, boolean p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        // virtual: androidx.appcompat.view.menu.MenuPopupHelper.isShowing -> boolean
        result = androidx.appcompat.view.menu.MenuPopupHelper.isShowing(v2);
        v0 = result;
        v1 = 1;
        if (v0 == null) goto L_001c;
        return v1;
        v0 = v2.mAnchorView; // android.view.View
        if (v0 != null) goto L_0028;
        v0 = 0;
        return v0;
        androidx.appcompat.view.menu.MenuPopupHelper.showPopup(v2, v3, v4, v1, v1);
        return v1;
    }

}
