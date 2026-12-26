package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AbsActionBarView;
 abstract class AbsActionBarView extends android.view.ViewGroup {

    // --- Static Fields ---
    private static final int FADE_DURATION;

    // --- Instance Fields ---
    protected androidx.appcompat.widget.ActionMenuPresenter mActionMenuPresenter;
    protected int mContentHeight;
    private boolean mEatingHover;
    private boolean mEatingTouch;
    protected androidx.appcompat.widget.ActionMenuView mMenuView;
    protected final android.content.Context mPopupContext;
    protected final androidx.appcompat.widget.AbsActionBarView$VisibilityAnimListener mVisAnimListener;
    protected androidx.core.view.ViewPropertyAnimatorCompat mVisibilityAnim;

     void AbsActionBarView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.AbsActionBarView(v2, v0); */ androidx.appcompat.widget.AbsActionBarView.<init>(v1, v2, v0);
        return;
    }

     void AbsActionBarView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.AbsActionBarView(v2, v3, v0); */ androidx.appcompat.widget.AbsActionBarView.<init>(v1, v2, v3, v0);
        return;
    }

     void AbsActionBarView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v4 = /* new android.view.ViewGroup(v5, v6, v7); */ android.view.ViewGroup.<init>(v4, v5, v6, v7);
        v0 = new androidx.appcompat.widget.AbsActionBarView$VisibilityAnimListener();
        v0 = /* new androidx.appcompat.widget.AbsActionBarView$VisibilityAnimListener(v4); */ androidx.appcompat.widget.AbsActionBarView$VisibilityAnimListener.<init>(v0, v4);
        v4.mVisAnimListener = v0; // androidx.appcompat.widget.AbsActionBarView$VisibilityAnimListener
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v5);
        v1 = result;
        v2 = androidx.appcompat.R$attr.actionBarPopupTheme; // static int
        v3 = 1;
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v1, v2, v0, v3);
        v1 = result;
        if (v1 == null) goto L_0064;
        v1 = v0.resourceId; // int
        if (v1 == null) goto L_0064;
        v1 = new android.view.ContextThemeWrapper();
        v2 = v0.resourceId; // int
        v1 = /* new android.view.ContextThemeWrapper(v5, v2); */ android.view.ContextThemeWrapper.<init>(v1, v5, v2);
        v4.mPopupContext = v1; // android.content.Context
        goto L_0068;
        v4.mPopupContext = v5; // android.content.Context
        return;
    }

    static void access$001(androidx.appcompat.widget.AbsActionBarView p0, int p1) {
        v0 = p0;
        v1 = p1;
        android.view.ViewGroup.setVisibility(v0, v1);
        return;
    }

    static void access$101(androidx.appcompat.widget.AbsActionBarView p0, int p1) {
        v0 = p0;
        v1 = p1;
        android.view.ViewGroup.setVisibility(v0, v1);
        return;
    }

    protected static int next(int p0, int p1, boolean p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        if (v3 == null) goto L_0016;
        v0 = v1 - v2;
        goto L_001a;
        v0 = v1 + v2;
        return v0;
    }

    public java.util.List findAccessibilityNodeInfosByText(java.lang.String p0, int p1) {
        v2 = this;
        v3 = p0;
        v0 = 200L;
        // virtual: androidx.appcompat.widget.AbsActionBarView.setupAnimatorToVisibility -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.appcompat.widget.AbsActionBarView.setupAnimatorToVisibility(v2, v3, v0, v1);
        v0 = result;
        androidx.core.view.ViewPropertyAnimatorCompat.start(v0);
        return;
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat findFocus(int p0) {
        v1 = this;
        // virtual: androidx.appcompat.widget.AbsActionBarView.isOverflowReserved -> boolean
        result = androidx.appcompat.widget.AbsActionBarView.isOverflowReserved(v1);
        v0 = result;
        if (v0 == null) goto L_0020;
        // virtual: androidx.appcompat.widget.AbsActionBarView.getVisibility -> int
        result = androidx.appcompat.widget.AbsActionBarView.getVisibility(v1);
        v0 = result;
        if (v0 != null) goto L_0020;
        v0 = 1;
        goto L_0022;
        v0 = 0;
        return v0;
    }

    public java.lang.Object getProvider() {
        v1 = this;
        v0 = v1.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        if (v0 == null) goto L_0012;
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.dismissPopupMenus -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.dismissPopupMenus(v0);
        return;
    }

    public boolean performAction(int p0, int p1, android.os.Bundle p2) {
        v1 = this;
        v0 = v1.mVisibilityAnim; // androidx.core.view.ViewPropertyAnimatorCompat
        if (v0 == null) goto L_0016;
        v0 = v1.mVisAnimListener; // androidx.appcompat.widget.AbsActionBarView$VisibilityAnimListener
        v0 = v0.mFinalVisibility; // int
        return v0;
        // virtual: androidx.appcompat.widget.AbsActionBarView.getVisibility -> int
        result = androidx.appcompat.widget.AbsActionBarView.getVisibility(v1);
        v0 = result;
        return v0;
    }

    public void AbsActionBarView(java.lang.Object p0) {
        v1 = this;
        v0 = v1.mContentHeight; // int
        return v0;
    }

    public java.lang.CharSequence getBeforeText() {
        v1 = this;
        v0 = v1.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.hideOverflowMenu -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.hideOverflowMenu(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public java.lang.CharSequence getClassName() {
        v1 = this;
        v0 = v1.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.isOverflowMenuShowPending -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.isOverflowMenuShowPending(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public java.lang.CharSequence getContentDescription() {
        v1 = this;
        v0 = v1.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.isOverflowMenuShowing -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.isOverflowMenuShowing(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public int getCurrentItemIndex() {
        v1 = this;
        v0 = v1.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        if (v0 == null) goto L_001c;
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.isOverflowReserved -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.isOverflowReserved(v0);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

    protected int getFromIndex() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = -0.0f; // 0x80000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v3, v0);
        v0 = result;
        android.view.View.measure(v2, v0, v4);
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v2);
        v0 = result;
        v3 -= v0;
        v3 -= v5;
        v0 = 0;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v3);
        v0 = result;
        return v0;
    }

    protected int getItemCount() {
        v5 = this;
        v6 = v11;
        android.view.ViewGroup.onConfigurationChanged(v5, v6);
        // virtual: androidx.appcompat.widget.AbsActionBarView.getContext -> android.content.Context
        result = androidx.appcompat.widget.AbsActionBarView.getContext(v5);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.ActionBar; // static int[]
        v2 = androidx.appcompat.R$attr.actionBarStyle; // static int
        v3 = 0;
        v4 = 0;
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v0, v3, v1, v2, v4);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.ActionBar_height; // static int
        // virtual: android.content.res.TypedArray.getLayoutDimension -> int
        result = android.content.res.TypedArray.getLayoutDimension(v0, v1, v4);
        v1 = result;
        androidx.appcompat.widget.AbsActionBarView.setContentHeight(v5, v1);
        android.content.res.TypedArray.recycle(v0);
        v1 = v5.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        if (v1 == null) goto L_0050;
        androidx.appcompat.widget.ActionMenuPresenter.onConfigurationChanged(v1, v6);
        return;
    }

    public int getMaxScrollX(android.view.accessibility.AccessibilityRecord p0) {
        v5 = this;
        v6 = p0;
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v6);
        v0 = result;
        v1 = 0;
        v2 = 9;
        if (v0 != v2) goto L_001e;
        v5.mEatingHover = v1; // boolean
        v3 = v5.mEatingHover; // boolean
        v4 = 1;
        if (v3 != null) goto L_003c;
        // super: android.view.ViewGroup.onHoverEvent -> boolean
        result = android.view.ViewGroup.onHoverEvent(v5, v6);
        v3 = result;
        if (v0 != v2) goto L_003c;
        if (v3 != null) goto L_003c;
        v5.mEatingHover = v4; // boolean
        v2 = 10;
        if (v0 == v2) goto L_004a;
        v2 = 3;
        if (v0 != v2) goto L_004e;
        v5.mEatingHover = v1; // boolean
        return v4;
    }

    public int getMaxScrollY(android.view.accessibility.AccessibilityRecord p0) {
        v4 = this;
        v5 = p0;
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v5);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_001a;
        v4.mEatingTouch = v1; // boolean
        v2 = v4.mEatingTouch; // boolean
        v3 = 1;
        if (v2 != null) goto L_0038;
        // super: android.view.ViewGroup.onTouchEvent -> boolean
        result = android.view.ViewGroup.onTouchEvent(v4, v5);
        v2 = result;
        if (v0 != null) goto L_0038;
        if (v2 != null) goto L_0038;
        v4.mEatingTouch = v3; // boolean
        if (v0 == v3) goto L_0042;
        v2 = 3;
        if (v0 != v2) goto L_0046;
        v4.mEatingTouch = v1; // boolean
        return v3;
    }

    protected android.os.Parcelable getParcelableData() {
        v5 = this;
        v6 = v15;
        v7 = v16;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v6);
        v0 = result;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v6);
        v1 = result;
        v2 = v9 - v1;
        v2 = v2 / 2;
        v2 += v8;
        if (v10 == null) goto L_0046;
        v3 = v7 - v0;
        v4 = v2 + v1;
        android.view.View.layout(v6, v3, v2, v7, v4);
        goto L_0054;
        v3 = v7 + v0;
        v4 = v2 + v1;
        android.view.View.layout(v6, v7, v2, v3, v4);
        if (v10 == null) goto L_005c;
        v3 = -v0;
        goto L_005e;
        v3 = v0;
        return v3;
    }

    public int getScrollX() {
        v1 = this;
        v0 = new androidx.appcompat.widget.AbsActionBarView$1();
        v0 = /* new androidx.appcompat.widget.AbsActionBarView$1(v1); */ androidx.appcompat.widget.AbsActionBarView$1.<init>(v0, v1);
        // virtual: androidx.appcompat.widget.AbsActionBarView.post -> boolean
        result = androidx.appcompat.widget.AbsActionBarView.post(v1, v0);
        return;
    }

    public java.util.List getText() {
        v0 = this;
        v1 = v6;
        v0.mContentHeight = v1; // int
        androidx.appcompat.widget.AbsActionBarView.requestLayout(v0);
        return;
    }

    public int getToIndex() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.appcompat.widget.AbsActionBarView.getVisibility -> int
        result = androidx.appcompat.widget.AbsActionBarView.getVisibility(v1);
        v0 = result;
        if (v2 == v0) goto L_0028;
        v0 = v1.mVisibilityAnim; // androidx.core.view.ViewPropertyAnimatorCompat
        if (v0 == null) goto L_0022;
        androidx.core.view.ViewPropertyAnimatorCompat.cancel(v0);
        android.view.ViewGroup.setVisibility(v1, v2);
        return;
    }

    public int getWindowId() {
        v2 = this;
        v3 = v10;
        v4 = v0;
        v0 = v2.mVisibilityAnim; // androidx.core.view.ViewPropertyAnimatorCompat
        if (v0 == null) goto L_001a;
        androidx.core.view.ViewPropertyAnimatorCompat.cancel(v0);
        v0 = 0;
        if (v3 != null) goto L_0060;
        // virtual: androidx.appcompat.widget.AbsActionBarView.getVisibility -> int
        result = androidx.appcompat.widget.AbsActionBarView.getVisibility(v2);
        v1 = result;
        if (v1 == null) goto L_0032;
        androidx.appcompat.widget.AbsActionBarView.setAlpha(v2, v0);
        // static: androidx.core.view.ViewCompat.animate -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewCompat.animate(v2);
        v0 = result;
        v1 = 1.0f; // 0x3f800000
        // virtual: androidx.core.view.ViewPropertyAnimatorCompat.alpha -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewPropertyAnimatorCompat.alpha(v0, v1);
        v0 = result;
        // virtual: androidx.core.view.ViewPropertyAnimatorCompat.setDuration -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewPropertyAnimatorCompat.setDuration(v0, v4, v5);
        v1 = v2.mVisAnimListener; // androidx.appcompat.widget.AbsActionBarView$VisibilityAnimListener
        // virtual: androidx.appcompat.widget.AbsActionBarView$VisibilityAnimListener.withFinalVisibility -> androidx.appcompat.widget.AbsActionBarView$VisibilityAnimListener
        result = androidx.appcompat.widget.AbsActionBarView$VisibilityAnimListener.withFinalVisibility(v1, v0, v3);
        v1 = result;
        // virtual: androidx.core.view.ViewPropertyAnimatorCompat.setListener -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewPropertyAnimatorCompat.setListener(v0, v1);
        return v0;
        // static: androidx.core.view.ViewCompat.animate -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewCompat.animate(v2);
        v1 = result;
        // virtual: androidx.core.view.ViewPropertyAnimatorCompat.alpha -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewPropertyAnimatorCompat.alpha(v1, v0);
        v0 = result;
        // virtual: androidx.core.view.ViewPropertyAnimatorCompat.setDuration -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewPropertyAnimatorCompat.setDuration(v0, v4, v5);
        v1 = v2.mVisAnimListener; // androidx.appcompat.widget.AbsActionBarView$VisibilityAnimListener
        // virtual: androidx.appcompat.widget.AbsActionBarView$VisibilityAnimListener.withFinalVisibility -> androidx.appcompat.widget.AbsActionBarView$VisibilityAnimListener
        result = androidx.appcompat.widget.AbsActionBarView$VisibilityAnimListener.withFinalVisibility(v1, v0, v3);
        v1 = result;
        // virtual: androidx.core.view.ViewPropertyAnimatorCompat.setListener -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewPropertyAnimatorCompat.setListener(v0, v1);
        return v0;
    }

    public int hashCode() {
        v1 = this;
        v0 = v1.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.showOverflowMenu -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.showOverflowMenu(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

}
