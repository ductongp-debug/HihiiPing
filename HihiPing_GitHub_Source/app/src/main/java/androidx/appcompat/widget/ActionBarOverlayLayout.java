package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/ActionBarOverlayLayout;
public class ActionBarOverlayLayout extends android.view.ViewGroup implements androidx.appcompat.widget.DecorContentParent, androidx.core.view.NestedScrollingParent {

    // --- Static Fields ---
    private static final int ACTION_BAR_ANIMATE_DELAY;
    static final int[] ATTRS;
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private int mActionBarHeight;
     androidx.appcompat.widget.ActionBarContainer mActionBarTop;
    private androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback mActionBarVisibilityCallback;
    private final java.lang.Runnable mAddActionBarHideOffset;
     boolean mAnimatingForFling;
    private final android.graphics.Rect mBaseContentInsets;
    private final android.graphics.Rect mBaseInnerInsets;
    private androidx.appcompat.widget.ContentFrameLayout mContent;
    private final android.graphics.Rect mContentInsets;
     android.view.ViewPropertyAnimator mCurrentActionBarTopAnimator;
    private androidx.appcompat.widget.DecorToolbar mDecorToolbar;
    private android.widget.OverScroller mFlingEstimator;
    private boolean mHasNonEmbeddedTabs;
    private boolean mHideOnContentScroll;
    private int mHideOnContentScrollReference;
    private boolean mIgnoreWindowContentOverlay;
    private final android.graphics.Rect mInnerInsets;
    private final android.graphics.Rect mLastBaseContentInsets;
    private final android.graphics.Rect mLastBaseInnerInsets;
    private final android.graphics.Rect mLastInnerInsets;
    private int mLastSystemUiVisibility;
    private boolean mOverlayMode;
    private final androidx.core.view.NestedScrollingParentHelper mParentHelper;
    private final java.lang.Runnable mRemoveActionBarHideOffset;
    final android.animation.AnimatorListenerAdapter mTopAnimatorListener;
    private android.graphics.drawable.Drawable mWindowContentOverlay;
    private int mWindowVisibility;

    static {
        v0 = "ActionBarOverlayLayout";
        androidx.appcompat.widget.ActionBarOverlayLayout.TAG = v0; // static java.lang.String
        v0 = 2;
        v0 = new int[v0];
        v1 = androidx.appcompat.R$attr.actionBarSize; // static int
        v2 = 0;
        v0[v0] = v1;
        v1 = 1;
        v2 = 16842841;
        v0[v0] = v2;
        androidx.appcompat.widget.ActionBarOverlayLayout.ATTRS = v0; // static int[]
        return;
    }

    public void ActionBarOverlayLayout(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.ActionBarOverlayLayout(v2, v0); */ androidx.appcompat.widget.ActionBarOverlayLayout.<init>(v1, v2, v0);
        return;
    }

    public void ActionBarOverlayLayout(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new android.view.ViewGroup(v2, v3); */ android.view.ViewGroup.<init>(v1, v2, v3);
        v0 = 0;
        v1.mWindowVisibility = v0; // int
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v1.mBaseContentInsets = v0; // android.graphics.Rect
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v1.mLastBaseContentInsets = v0; // android.graphics.Rect
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v1.mContentInsets = v0; // android.graphics.Rect
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v1.mBaseInnerInsets = v0; // android.graphics.Rect
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v1.mLastBaseInnerInsets = v0; // android.graphics.Rect
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v1.mInnerInsets = v0; // android.graphics.Rect
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v1.mLastInnerInsets = v0; // android.graphics.Rect
        v0 = new androidx.appcompat.widget.ActionBarOverlayLayout$1();
        v0 = /* new androidx.appcompat.widget.ActionBarOverlayLayout$1(v1); */ androidx.appcompat.widget.ActionBarOverlayLayout$1.<init>(v0, v1);
        v1.mTopAnimatorListener = v0; // android.animation.AnimatorListenerAdapter
        v0 = new androidx.appcompat.widget.ActionBarOverlayLayout$2();
        v0 = /* new androidx.appcompat.widget.ActionBarOverlayLayout$2(v1); */ androidx.appcompat.widget.ActionBarOverlayLayout$2.<init>(v0, v1);
        v1.mRemoveActionBarHideOffset = v0; // java.lang.Runnable
        v0 = new androidx.appcompat.widget.ActionBarOverlayLayout$3();
        v0 = /* new androidx.appcompat.widget.ActionBarOverlayLayout$3(v1); */ androidx.appcompat.widget.ActionBarOverlayLayout$3.<init>(v0, v1);
        v1.mAddActionBarHideOffset = v0; // java.lang.Runnable
        androidx.appcompat.widget.ActionBarOverlayLayout.init(v1, v2);
        v0 = new androidx.core.view.NestedScrollingParentHelper();
        v0 = /* new androidx.core.view.NestedScrollingParentHelper(v1); */ androidx.core.view.NestedScrollingParentHelper.<init>(v0, v1);
        v1.mParentHelper = v0; // androidx.core.view.NestedScrollingParentHelper
        return;
    }

    private void addActionBarHideOffset() {
        v1 = this;
        androidx.appcompat.widget.ActionBarOverlayLayout.haltActionBarHideOffsetAnimations(v1);
        v0 = v1.mAddActionBarHideOffset; // java.lang.Runnable
        java.lang.Runnable.run(v0);
        return;
    }

    private boolean applyInsets(android.view.View p0, android.graphics.Rect p1, boolean p2, boolean p3, boolean p4, boolean p5) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v8 = p3;
        v9 = p4;
        v10 = p5;
        v0 = 0;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v5);
        v1 = result;
        v1 = (androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams) v0;
        if (v7 == null) goto L_0044;
        v2 = v1.leftMargin; // int
        v3 = v6.left; // int
        if (v2 == v3) goto L_0044;
        v0 = 1;
        v2 = v6.left; // int
        v1.leftMargin = v2; // int
        if (v8 == null) goto L_005e;
        v2 = v1.topMargin; // int
        v3 = v6.top; // int
        if (v2 == v3) goto L_005e;
        v0 = 1;
        v2 = v6.top; // int
        v1.topMargin = v2; // int
        if (v10 == null) goto L_0078;
        v2 = v1.rightMargin; // int
        v3 = v6.right; // int
        if (v2 == v3) goto L_0078;
        v0 = 1;
        v2 = v6.right; // int
        v1.rightMargin = v2; // int
        if (v9 == null) goto L_0092;
        v2 = v1.bottomMargin; // int
        v3 = v6.bottom; // int
        if (v2 == v3) goto L_0092;
        v0 = 1;
        v2 = v6.bottom; // int
        v1.bottomMargin = v2; // int
        return v0;
    }

    private androidx.appcompat.widget.DecorToolbar getDecorToolbar(android.view.View p0) {
        v3 = this;
        v4 = p0;
        v0 = (v4 instanceof androidx.appcompat.widget.DecorToolbar) ? 1 : 0;
        if (v0 == null) goto L_0018;
        v0 = v4;
        v0 = (androidx.appcompat.widget.DecorToolbar) v0;
        return v0;
        v0 = (v4 instanceof androidx.appcompat.widget.Toolbar) ? 1 : 0;
        if (v0 == null) goto L_0030;
        v0 = v4;
        v0 = (androidx.appcompat.widget.Toolbar) v0;
        // virtual: androidx.appcompat.widget.Toolbar.getWrapper -> androidx.appcompat.widget.DecorToolbar
        result = androidx.appcompat.widget.Toolbar.getWrapper(v0);
        v0 = result;
        return v0;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Can't make a decor toolbar out of ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v4);
        v2 = result;
        // virtual: java.lang.Class.getSimpleName -> java.lang.String
        result = java.lang.Class.getSimpleName(v2);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    private void init(android.content.Context p0) {
        v5 = this;
        v6 = p0;
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActionBarOverlayLayout.getContext(v5);
        v0 = result;
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v0);
        v0 = result;
        v1 = androidx.appcompat.widget.ActionBarOverlayLayout.ATTRS; // static int[]
        // virtual: android.content.res.Resources$Theme.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.res.Resources$Theme.obtainStyledAttributes(v0, v1);
        v0 = result;
        v1 = 0;
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v0, v1, v1);
        v2 = result;
        v5.mActionBarHeight = v2; // int
        v2 = 1;
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v0, v2);
        v3 = result;
        v5.mWindowContentOverlay = v3; // android.graphics.drawable.Drawable
        if (v3 != null) goto L_0048;
        v3 = 1;
        goto L_004a;
        v3 = 0;
        androidx.appcompat.widget.ActionBarOverlayLayout.setWillNotDraw(v5, v3);
        android.content.res.TypedArray.recycle(v0);
        // virtual: android.content.Context.getApplicationInfo -> android.content.pm.ApplicationInfo
        result = android.content.Context.getApplicationInfo(v6);
        v3 = result;
        v3 = v3.targetSdkVersion; // int
        v4 = 19;
        if (v3 >= v4) goto L_006c;
        v1 = 1;
        v5.mIgnoreWindowContentOverlay = v1; // boolean
        v1 = new android.widget.OverScroller();
        v1 = /* new android.widget.OverScroller(v6); */ android.widget.OverScroller.<init>(v1, v6);
        v5.mFlingEstimator = v1; // android.widget.OverScroller
        return;
    }

    private void postAddActionBarHideOffset() {
        v3 = this;
        androidx.appcompat.widget.ActionBarOverlayLayout.haltActionBarHideOffsetAnimations(v3);
        v0 = v3.mAddActionBarHideOffset; // java.lang.Runnable
        v1 = 600L;
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.postDelayed -> boolean
        result = androidx.appcompat.widget.ActionBarOverlayLayout.postDelayed(v3, v0, v1, v2);
        return;
    }

    private void postRemoveActionBarHideOffset() {
        v3 = this;
        androidx.appcompat.widget.ActionBarOverlayLayout.haltActionBarHideOffsetAnimations(v3);
        v0 = v3.mRemoveActionBarHideOffset; // java.lang.Runnable
        v1 = 600L;
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.postDelayed -> boolean
        result = androidx.appcompat.widget.ActionBarOverlayLayout.postDelayed(v3, v0, v1, v2);
        return;
    }

    private void removeActionBarHideOffset() {
        v1 = this;
        androidx.appcompat.widget.ActionBarOverlayLayout.haltActionBarHideOffsetAnimations(v1);
        v0 = v1.mRemoveActionBarHideOffset; // java.lang.Runnable
        java.lang.Runnable.run(v0);
        return;
    }

    private boolean shouldHideActionBarOnFling(float p0, float p1) {
        v9 = this;
        v10 = p0;
        v11 = p1;
        v0 = v9.mFlingEstimator; // android.widget.OverScroller
        v4 = (int) v11;
        v1 = 0;
        v2 = 0;
        v3 = 0;
        v5 = 0;
        v6 = 0;
        v7 = -0.0f; // 0x80000000
        v8 = 2147483647;
        android.widget.OverScroller.fling(v0, v1, v2, v3, v4, v5, v6, v7, v8);
        v0 = v9.mFlingEstimator; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.getFinalY -> int
        result = android.widget.OverScroller.getFinalY(v0);
        v0 = result;
        v1 = v9.mActionBarTop; // androidx.appcompat.widget.ActionBarContainer
        // virtual: androidx.appcompat.widget.ActionBarContainer.getHeight -> int
        result = androidx.appcompat.widget.ActionBarContainer.getHeight(v1);
        v1 = result;
        if (v0 <= v1) goto L_004c;
        v1 = 1;
        goto L_004e;
        v1 = 0;
        return v1;
    }

    public int getWindowLayoutType(android.widget.PopupWindow p0) {
        v1 = this;
        androidx.appcompat.widget.ActionBarOverlayLayout.pullChildren(v1);
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.canShowOverflowMenu -> boolean
        result = androidx.appcompat.widget.DecorToolbar.canShowOverflowMenu(v0);
        v0 = result;
        return v0;
    }

    protected void setOverlapAnchor(android.widget.PopupWindow p0, boolean p1) {
        v1 = this;
        v2 = p0;
        v0 = (v2 instanceof androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams) ? 1 : 0;
        return v0;
    }

    public void setWindowLayoutType(android.widget.PopupWindow p0, int p1) {
        v1 = this;
        androidx.appcompat.widget.ActionBarOverlayLayout.pullChildren(v1);
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.dismissPopupMenus(v0);
        return;
    }

    public void showAsDropDown(android.widget.PopupWindow p0, android.view.View p1, int p2, int p3, int p4) {
        v5 = this;
        v6 = p0;
        android.view.ViewGroup.draw(v5, v6);
        v0 = v5.mWindowContentOverlay; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0082;
        v0 = v5.mIgnoreWindowContentOverlay; // boolean
        if (v0 != null) goto L_0082;
        v0 = v5.mActionBarTop; // androidx.appcompat.widget.ActionBarContainer
        // virtual: androidx.appcompat.widget.ActionBarContainer.getVisibility -> int
        result = androidx.appcompat.widget.ActionBarContainer.getVisibility(v0);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0056;
        v0 = v5.mActionBarTop; // androidx.appcompat.widget.ActionBarContainer
        // virtual: androidx.appcompat.widget.ActionBarContainer.getBottom -> int
        result = androidx.appcompat.widget.ActionBarContainer.getBottom(v0);
        v0 = result;
        v0 = (float) v0;
        v2 = v5.mActionBarTop; // androidx.appcompat.widget.ActionBarContainer
        // virtual: androidx.appcompat.widget.ActionBarContainer.getTranslationY -> float
        result = androidx.appcompat.widget.ActionBarContainer.getTranslationY(v2);
        v2 = result;
        v0 += v2;
        v2 = 0.5f; // 0x3f000000
        v0 += v2;
        v0 = (int) v0;
        goto L_0058;
        v0 = 0;
        v2 = v5.mWindowContentOverlay; // android.graphics.drawable.Drawable
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.getWidth -> int
        result = androidx.appcompat.widget.ActionBarOverlayLayout.getWidth(v5);
        v3 = result;
        v4 = v5.mWindowContentOverlay; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v4);
        v4 = result;
        v4 += v0;
        android.graphics.drawable.Drawable.setBounds(v2, v1, v0, v3, v4);
        v1 = v5.mWindowContentOverlay; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v1, v6);
        return;
    }

    protected void abortAnimation() {
        v11 = this;
        v12 = v17;
        androidx.appcompat.widget.ActionBarOverlayLayout.pullChildren(v11);
        // static: androidx.core.view.ViewCompat.getWindowSystemUiVisibility -> int
        result = androidx.core.view.ViewCompat.getWindowSystemUiVisibility(v11);
        v0 = result;
        v1 = v0 & 256;
        v2 = 1;
        if (v1 == null) goto L_0024;
        v1 = 1;
        goto L_0026;
        v1 = 0;
        v10 = v12;
        v4 = v11.mActionBarTop; // androidx.appcompat.widget.ActionBarContainer
        v6 = 1;
        v7 = 1;
        v8 = 0;
        v9 = 1;
        v3 = v11;
        v5 = v10;
        result = androidx.appcompat.widget.ActionBarOverlayLayout.applyInsets(v3, v4, v5, v6, v7, v8, v9); // boolean
        v3 = result;
        v4 = v11.mBaseInnerInsets; // android.graphics.Rect
        android.graphics.Rect.set(v4, v10);
        v4 = v11.mBaseInnerInsets; // android.graphics.Rect
        v5 = v11.mBaseContentInsets; // android.graphics.Rect
        androidx.appcompat.widget.ViewUtils.computeFitSystemWindows(v11, v4, v5);
        v4 = v11.mLastBaseInnerInsets; // android.graphics.Rect
        v5 = v11.mBaseInnerInsets; // android.graphics.Rect
        // virtual: android.graphics.Rect.equals -> boolean
        result = android.graphics.Rect.equals(v4, v5);
        v4 = result;
        if (v4 != null) goto L_007c;
        v3 = 1;
        v4 = v11.mLastBaseInnerInsets; // android.graphics.Rect
        v5 = v11.mBaseInnerInsets; // android.graphics.Rect
        android.graphics.Rect.set(v4, v5);
        v4 = v11.mLastBaseContentInsets; // android.graphics.Rect
        v5 = v11.mBaseContentInsets; // android.graphics.Rect
        // virtual: android.graphics.Rect.equals -> boolean
        result = android.graphics.Rect.equals(v4, v5);
        v4 = result;
        if (v4 != null) goto L_00a0;
        v3 = 1;
        v4 = v11.mLastBaseContentInsets; // android.graphics.Rect
        v5 = v11.mBaseContentInsets; // android.graphics.Rect
        android.graphics.Rect.set(v4, v5);
        if (v3 == null) goto L_00aa;
        androidx.appcompat.widget.ActionBarOverlayLayout.requestLayout(v11);
        return v2;
    }

    protected boolean computeScrollOffset() {
        v1 = this;
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.generateDefaultLayoutParams -> androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams
        result = androidx.appcompat.widget.ActionBarOverlayLayout.generateDefaultLayoutParams(v1);
        v0 = result;
        return v0;
    }

    protected androidx.core.widget.ScrollerCompat create(android.content.Context p0) {
        v2 = this;
        v0 = new androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams();
        v1 = -1;
        v0 = /* new androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams(v1, v1); */ androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams.<init>(v0, v1, v1);
        return v0;
    }

    public androidx.core.widget.ScrollerCompat create(android.content.Context p0, android.view.animation.Interpolator p1) {
        v0 = this;
        v1 = p0;
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.generateLayoutParams -> androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams
        result = androidx.appcompat.widget.ActionBarOverlayLayout.generateLayoutParams(v0, v1);
        v1 = result;
        return v1;
    }

    protected void fling(int p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7) {
        v1 = this;
        v2 = p0;
        v0 = new androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams();
        v0 = /* new androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams(v2); */ androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams.<init>(v0, v2);
        return v0;
    }

    public void fling(int p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9) {
        v2 = this;
        v3 = p0;
        v0 = new androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams();
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActionBarOverlayLayout.getContext(v2);
        v1 = result;
        v0 = /* new androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams(v1, v3); */ androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams.<init>(v0, v1, v3);
        return v0;
    }

    public float getCurrVelocity() {
        v1 = this;
        v0 = v1.mActionBarTop; // androidx.appcompat.widget.ActionBarContainer
        if (v0 == null) goto L_001a;
        // virtual: androidx.appcompat.widget.ActionBarContainer.getTranslationY -> float
        result = androidx.appcompat.widget.ActionBarContainer.getTranslationY(v0);
        v0 = result;
        v0 = (int) v0;
        v0 = -v0;
        goto L_001c;
        v0 = 0;
        return v0;
    }

    public boolean isFinished() {
        v1 = this;
        v0 = v1.mParentHelper; // androidx.core.view.NestedScrollingParentHelper
        // virtual: androidx.core.view.NestedScrollingParentHelper.getNestedScrollAxes -> int
        result = androidx.core.view.NestedScrollingParentHelper.getNestedScrollAxes(v0);
        v0 = result;
        return v0;
    }

    public void ActionBarOverlayLayout(android.view.ActionMode$Callback p0, android.widget.TextView p1) {
        v1 = this;
        androidx.appcompat.widget.ActionBarOverlayLayout.pullChildren(v1);
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getTitle -> java.lang.CharSequence
        result = androidx.appcompat.widget.DecorToolbar.getTitle(v0);
        v0 = result;
        return v0;
    }

     java.util.List getSupportedActivities(android.content.Context p0, android.content.pm.PackageManager p1) {
        v1 = this;
        v0 = v1.mRemoveActionBarHideOffset; // java.lang.Runnable
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.removeCallbacks -> boolean
        result = androidx.appcompat.widget.ActionBarOverlayLayout.removeCallbacks(v1, v0);
        v0 = v1.mAddActionBarHideOffset; // java.lang.Runnable
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.removeCallbacks -> boolean
        result = androidx.appcompat.widget.ActionBarOverlayLayout.removeCallbacks(v1, v0);
        v0 = v1.mCurrentActionBarTopAnimator; // android.view.ViewPropertyAnimator
        if (v0 == null) goto L_0026;
        android.view.ViewPropertyAnimator.cancel(v0);
        return;
    }

    public boolean isEditable(android.widget.TextView p0) {
        v1 = this;
        androidx.appcompat.widget.ActionBarOverlayLayout.pullChildren(v1);
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.hasIcon -> boolean
        result = androidx.appcompat.widget.DecorToolbar.hasIcon(v0);
        v0 = result;
        return v0;
    }

    public boolean isSupportedActivity(android.content.pm.ResolveInfo p0, android.content.Context p1) {
        v1 = this;
        androidx.appcompat.widget.ActionBarOverlayLayout.pullChildren(v1);
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.hasLogo -> boolean
        result = androidx.appcompat.widget.DecorToolbar.hasLogo(v0);
        v0 = result;
        return v0;
    }

    public boolean onActionItemClicked(android.view.ActionMode p0, android.view.MenuItem p1) {
        v1 = this;
        androidx.appcompat.widget.ActionBarOverlayLayout.pullChildren(v1);
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.hideOverflowMenu -> boolean
        result = androidx.appcompat.widget.DecorToolbar.hideOverflowMenu(v0);
        v0 = result;
        return v0;
    }

    public void onDestroyActionMode(android.view.ActionMode p0) {
        v1 = this;
        v2 = p0;
        androidx.appcompat.widget.ActionBarOverlayLayout.pullChildren(v1);
        switch (v2) { /* packed/sparse-switch */ }
        goto L_0038;
        v0 = 1;
        androidx.appcompat.widget.ActionBarOverlayLayout.setOverlayMode(v1, v0);
        goto L_0038;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.initIndeterminateProgress(v0);
        goto L_0038;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.initProgress(v0);
        return;
        v2 = v0;
        v0 = v0;
        android.app.ActivityManager$MemoryInfo.availMem = v0; // static long
        return v0;
        v0 = v4;
    }

    public boolean onPrepareActionMode(android.view.ActionMode p0, android.view.Menu p1) {
        v1 = this;
        v0 = v1.mHideOnContentScroll; // boolean
        return v0;
    }

    public void recomputeProcessTextMenuItems(android.view.Menu p0) {
        v1 = this;
        v0 = v1.mOverlayMode; // boolean
        return v0;
    }

    static {
        v1 = v5;
        androidx.appcompat.widget.ActionBarOverlayLayout.pullChildren(v1);
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.isOverflowMenuShowPending -> boolean
        result = androidx.appcompat.widget.DecorToolbar.isOverflowMenuShowPending(v0);
        v0 = result;
        return v0;
    }

    public void ActionBarOverlayLayout() {
        v1 = this;
        androidx.appcompat.widget.ActionBarOverlayLayout.pullChildren(v1);
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.isOverflowMenuShowing -> boolean
        result = androidx.appcompat.widget.DecorToolbar.isOverflowMenuShowing(v0);
        v0 = result;
        return v0;
    }

    protected int getAutoSizeMinTextSize(android.widget.TextView p0) {
        v1 = this;
        v2 = p0;
        android.view.ViewGroup.onConfigurationChanged(v1, v2);
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActionBarOverlayLayout.getContext(v1);
        v0 = result;
        androidx.appcompat.widget.ActionBarOverlayLayout.init(v1, v0);
        androidx.core.view.ViewCompat.requestApplyInsets(v1);
        return;
    }

    protected int getAutoSizeStepGranularity(android.widget.TextView p0) {
        v0 = this;
        android.view.ViewGroup.onDetachedFromWindow(v0);
        androidx.appcompat.widget.ActionBarOverlayLayout.haltActionBarHideOffsetAnimations(v0);
        return;
    }

    protected int[] getAutoSizeTextAvailableSizes(android.widget.TextView p0) {
        v15 = this;
        v16 = p0;
        v17 = v26;
        v18 = v27;
        v19 = v28;
        v20 = v29;
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.getChildCount -> int
        result = androidx.appcompat.widget.ActionBarOverlayLayout.getChildCount(v15);
        v0 = result;
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.getPaddingLeft -> int
        result = androidx.appcompat.widget.ActionBarOverlayLayout.getPaddingLeft(v15);
        v1 = result;
        v2 = v19 - v17;
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.getPaddingRight -> int
        result = androidx.appcompat.widget.ActionBarOverlayLayout.getPaddingRight(v15);
        v3 = result;
        v2 -= v3;
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.getPaddingTop -> int
        result = androidx.appcompat.widget.ActionBarOverlayLayout.getPaddingTop(v15);
        v3 = result;
        v4 = v20 - v18;
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.getPaddingBottom -> int
        result = androidx.appcompat.widget.ActionBarOverlayLayout.getPaddingBottom(v15);
        v5 = result;
        v4 -= v5;
        v5 = 0;
        if (v5 >= v0) goto L_00a8;
        v6 = v15;
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.getChildAt -> android.view.View
        result = androidx.appcompat.widget.ActionBarOverlayLayout.getChildAt(v15, v5);
        v7 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v7);
        v8 = result;
        v9 = 8;
        if (v8 == v9) goto L_00a2;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v7);
        v8 = result;
        v8 = (androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams) v0;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v7);
        v9 = result;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v7);
        v10 = result;
        v11 = v8.leftMargin; // int
        v11 += v1;
        v12 = v8.topMargin; // int
        v12 += v3;
        v13 = v11 + v9;
        v14 = v12 + v10;
        android.view.View.layout(v7, v11, v12, v13, v14);
        v5 = v5 + 1;
        goto L_004e;
        v6 = v15;
        return;
    }

    protected int getAutoSizeTextType(android.widget.TextView p0) {
        v16 = this;
        v17 = p0;
        v18 = v24;
        v7 = v16;
        androidx.appcompat.widget.ActionBarOverlayLayout.pullChildren(v16);
        v6 = 0;
        v8 = 0;
        v9 = 0;
        v10 = 0;
        v11 = 0;
        v1 = v7.mActionBarTop; // androidx.appcompat.widget.ActionBarContainer
        v3 = 0;
        v5 = 0;
        v0 = v16;
        v2 = v17;
        v4 = v18;
        androidx.appcompat.widget.ActionBarOverlayLayout.measureChildWithMargins(v0, v1, v2, v3, v4, v5);
        v0 = v7.mActionBarTop; // androidx.appcompat.widget.ActionBarContainer
        // virtual: androidx.appcompat.widget.ActionBarContainer.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = androidx.appcompat.widget.ActionBarContainer.getLayoutParams(v0);
        v0 = result;
        v12 = v0;
        v12 = (androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams) v0;
        v0 = v7.mActionBarTop; // androidx.appcompat.widget.ActionBarContainer
        // virtual: androidx.appcompat.widget.ActionBarContainer.getMeasuredWidth -> int
        result = androidx.appcompat.widget.ActionBarContainer.getMeasuredWidth(v0);
        v0 = result;
        v1 = v12.leftMargin; // int
        v0 += v1;
        v1 = v12.rightMargin; // int
        v0 += v1;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v8, v0);
        v8 = result;
        v0 = v7.mActionBarTop; // androidx.appcompat.widget.ActionBarContainer
        // virtual: androidx.appcompat.widget.ActionBarContainer.getMeasuredHeight -> int
        result = androidx.appcompat.widget.ActionBarContainer.getMeasuredHeight(v0);
        v0 = result;
        v1 = v12.topMargin; // int
        v0 += v1;
        v1 = v12.bottomMargin; // int
        v0 += v1;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v6, v0);
        v13 = result;
        v0 = v7.mActionBarTop; // androidx.appcompat.widget.ActionBarContainer
        // virtual: androidx.appcompat.widget.ActionBarContainer.getMeasuredState -> int
        result = androidx.appcompat.widget.ActionBarContainer.getMeasuredState(v0);
        v0 = result;
        // static: android.view.View.combineMeasuredStates -> int
        result = android.view.View.combineMeasuredStates(v9, v0);
        v9 = result;
        result = androidx.core.view.ViewCompat.getWindowSystemUiVisibility(v16); // int
        v14 = result;
        v0 = v14 & 256;
        if (v0 == null) goto L_00b4;
        v0 = 1;
        goto L_00b6;
        v0 = 0;
        v15 = v0;
        if (v15 == null) goto L_00e0;
        v10 = v7.mActionBarHeight; // int
        v0 = v7.mHasNonEmbeddedTabs; // boolean
        if (v0 == null) goto L_0100;
        v0 = v7.mActionBarTop; // androidx.appcompat.widget.ActionBarContainer
        // virtual: androidx.appcompat.widget.ActionBarContainer.getTabContainer -> android.view.View
        result = androidx.appcompat.widget.ActionBarContainer.getTabContainer(v0);
        v0 = result;
        if (v0 == null) goto L_00de;
        v1 = v7.mActionBarHeight; // int
        v10 += v1;
        goto L_0100;
        v0 = v7.mActionBarTop; // androidx.appcompat.widget.ActionBarContainer
        // virtual: androidx.appcompat.widget.ActionBarContainer.getVisibility -> int
        result = androidx.appcompat.widget.ActionBarContainer.getVisibility(v0);
        v0 = result;
        v1 = 8;
        if (v0 == v1) goto L_0100;
        v0 = v7.mActionBarTop; // androidx.appcompat.widget.ActionBarContainer
        // virtual: androidx.appcompat.widget.ActionBarContainer.getMeasuredHeight -> int
        result = androidx.appcompat.widget.ActionBarContainer.getMeasuredHeight(v0);
        v10 = result;
        v0 = v7.mContentInsets; // android.graphics.Rect
        v1 = v7.mBaseContentInsets; // android.graphics.Rect
        android.graphics.Rect.set(v0, v1);
        v0 = v7.mInnerInsets; // android.graphics.Rect
        v1 = v7.mBaseInnerInsets; // android.graphics.Rect
        android.graphics.Rect.set(v0, v1);
        v0 = v7.mOverlayMode; // boolean
        if (v0 != null) goto L_0146;
        if (v15 != null) goto L_0146;
        v0 = v7.mContentInsets; // android.graphics.Rect
        v1 = v0.top; // int
        v1 += v10;
        v0.top = v1; // int
        v0 = v7.mContentInsets; // android.graphics.Rect
        v1 = v0.bottom; // int
        v1 += v11;
        v0.bottom = v1; // int
        goto L_0162;
        v0 = v7.mInnerInsets; // android.graphics.Rect
        v1 = v0.top; // int
        v1 += v10;
        v0.top = v1; // int
        v0 = v7.mInnerInsets; // android.graphics.Rect
        v1 = v0.bottom; // int
        v1 += v11;
        v0.bottom = v1; // int
        v1 = v7.mContent; // androidx.appcompat.widget.ContentFrameLayout
        v2 = v7.mContentInsets; // android.graphics.Rect
        v3 = 1;
        v4 = 1;
        v5 = 1;
        v6 = 1;
        v0 = v16;
        result = androidx.appcompat.widget.ActionBarOverlayLayout.applyInsets(v0, v1, v2, v3, v4, v5, v6); // boolean
        v0 = v7.mLastInnerInsets; // android.graphics.Rect
        v1 = v7.mInnerInsets; // android.graphics.Rect
        // virtual: android.graphics.Rect.equals -> boolean
        result = android.graphics.Rect.equals(v0, v1);
        v0 = result;
        if (v0 != null) goto L_01ac;
        v0 = v7.mLastInnerInsets; // android.graphics.Rect
        v1 = v7.mInnerInsets; // android.graphics.Rect
        android.graphics.Rect.set(v0, v1);
        v0 = v7.mContent; // androidx.appcompat.widget.ContentFrameLayout
        v1 = v7.mInnerInsets; // android.graphics.Rect
        androidx.appcompat.widget.ContentFrameLayout.dispatchFitSystemWindows(v0, v1);
        v1 = v7.mContent; // androidx.appcompat.widget.ContentFrameLayout
        v3 = 0;
        v5 = 0;
        v0 = v16;
        v2 = v17;
        v4 = v18;
        androidx.appcompat.widget.ActionBarOverlayLayout.measureChildWithMargins(v0, v1, v2, v3, v4, v5);
        v0 = v7.mContent; // androidx.appcompat.widget.ContentFrameLayout
        // virtual: androidx.appcompat.widget.ContentFrameLayout.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = androidx.appcompat.widget.ContentFrameLayout.getLayoutParams(v0);
        v0 = result;
        v0 = (androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams) v0;
        v1 = v7.mContent; // androidx.appcompat.widget.ContentFrameLayout
        // virtual: androidx.appcompat.widget.ContentFrameLayout.getMeasuredWidth -> int
        result = androidx.appcompat.widget.ContentFrameLayout.getMeasuredWidth(v1);
        v1 = result;
        v2 = v0.leftMargin; // int
        v1 += v2;
        v2 = v0.rightMargin; // int
        v1 += v2;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v8, v1);
        v1 = result;
        v2 = v7.mContent; // androidx.appcompat.widget.ContentFrameLayout
        // virtual: androidx.appcompat.widget.ContentFrameLayout.getMeasuredHeight -> int
        result = androidx.appcompat.widget.ContentFrameLayout.getMeasuredHeight(v2);
        v2 = result;
        v3 = v0.topMargin; // int
        v2 += v3;
        v3 = v0.bottomMargin; // int
        v2 += v3;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v13, v2);
        v2 = result;
        v3 = v7.mContent; // androidx.appcompat.widget.ContentFrameLayout
        // virtual: androidx.appcompat.widget.ContentFrameLayout.getMeasuredState -> int
        result = androidx.appcompat.widget.ContentFrameLayout.getMeasuredState(v3);
        v3 = result;
        // static: android.view.View.combineMeasuredStates -> int
        result = android.view.View.combineMeasuredStates(v9, v3);
        v3 = result;
        result = androidx.appcompat.widget.ActionBarOverlayLayout.getPaddingLeft(v16); // int
        v4 = result;
        result = androidx.appcompat.widget.ActionBarOverlayLayout.getPaddingRight(v16); // int
        v5 = result;
        v4 += v5;
        v1 += v4;
        result = androidx.appcompat.widget.ActionBarOverlayLayout.getPaddingTop(v16); // int
        v4 = result;
        result = androidx.appcompat.widget.ActionBarOverlayLayout.getPaddingBottom(v16); // int
        v5 = result;
        v4 += v5;
        v2 += v4;
        result = androidx.appcompat.widget.ActionBarOverlayLayout.getSuggestedMinimumHeight(v16); // int
        v4 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v4);
        v2 = result;
        result = androidx.appcompat.widget.ActionBarOverlayLayout.getSuggestedMinimumWidth(v16); // int
        v4 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v4);
        v1 = result;
        v4 = v17;
        // static: android.view.View.resolveSizeAndState -> int
        result = android.view.View.resolveSizeAndState(v1, v4, v3);
        v5 = result;
        v6 = v3 << 16;
        v8 = v18;
        // static: android.view.View.resolveSizeAndState -> int
        result = android.view.View.resolveSizeAndState(v2, v8, v6);
        v6 = result;
        androidx.appcompat.widget.ActionBarOverlayLayout.setMeasuredDimension(v7, v5, v6);
        return;
    }

    public android.graphics.drawable.Drawable[] getCompoundDrawablesRelative(android.widget.TextView p0) {
        v1 = this;
        v2 = p0;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.mHideOnContentScroll; // boolean
        if (v0 == null) goto L_0044;
        if (v5 != null) goto L_0022;
        goto L_0044;
        // direct: androidx.appcompat.widget.ActionBarOverlayLayout.shouldHideActionBarOnFling -> boolean
        result = androidx.appcompat.widget.ActionBarOverlayLayout.shouldHideActionBarOnFling(v1, v3, v4);
        v0 = result;
        if (v0 == null) goto L_0036;
        androidx.appcompat.widget.ActionBarOverlayLayout.addActionBarHideOffset(v1);
        goto L_003c;
        androidx.appcompat.widget.ActionBarOverlayLayout.removeActionBarHideOffset(v1);
        v0 = 1;
        v1.mAnimatingForFling = v0; // boolean
        return v0;
        v0 = 0;
        return v0;
    }

    public int getFirstBaselineToTopHeight(android.widget.TextView p0) {
        v1 = this;
        v2 = p0;
        v3 = v10;
        v4 = v11;
        v0 = 0;
        return v0;
    }

    public int getLastBaselineToBottomHeight(android.widget.TextView p0) {
        v0 = this;
        v1 = p0;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        return;
    }

    public int getMaxLines(android.widget.TextView p0) {
        v1 = this;
        v2 = p0;
        v3 = v12;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v0 = v1.mHideOnContentScrollReference; // int
        v0 += v4;
        v1.mHideOnContentScrollReference = v0; // int
        androidx.appcompat.widget.ActionBarOverlayLayout.setActionBarHideOffset(v1, v0);
        return;
    }

    public int getMinLines(android.widget.TextView p0) {
        v1 = this;
        v2 = p0;
        v3 = v10;
        v4 = v11;
        v0 = v1.mParentHelper; // androidx.core.view.NestedScrollingParentHelper
        androidx.core.view.NestedScrollingParentHelper.onNestedScrollAccepted(v0, v2, v3, v4);
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.getActionBarHideOffset -> int
        result = androidx.appcompat.widget.ActionBarOverlayLayout.getActionBarHideOffset(v1);
        v0 = result;
        v1.mHideOnContentScrollReference = v0; // int
        androidx.appcompat.widget.ActionBarOverlayLayout.haltActionBarHideOffsetAnimations(v1);
        v0 = v1.mActionBarVisibilityCallback; // androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback
        if (v0 == null) goto L_003a;
        androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback.onContentScrollStarted(v0);
        return;
    }

    public int getTextDirection(android.text.TextDirectionHeuristic p0) {
        v1 = this;
        v2 = p0;
        v3 = v10;
        v4 = v11;
        v0 = v4 & 2;
        if (v0 == null) goto L_0030;
        v0 = v1.mActionBarTop; // androidx.appcompat.widget.ActionBarContainer
        // virtual: androidx.appcompat.widget.ActionBarContainer.getVisibility -> int
        result = androidx.appcompat.widget.ActionBarContainer.getVisibility(v0);
        v0 = result;
        if (v0 == null) goto L_002a;
        goto L_0030;
        v0 = v1.mHideOnContentScroll; // boolean
        return v0;
        v0 = 0;
        return v0;
    }

    public android.text.TextDirectionHeuristic getTextDirectionHeuristic(android.widget.TextView p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mHideOnContentScroll; // boolean
        if (v0 == null) goto L_003a;
        v0 = v2.mAnimatingForFling; // boolean
        if (v0 != null) goto L_003a;
        v0 = v2.mHideOnContentScrollReference; // int
        v1 = v2.mActionBarTop; // androidx.appcompat.widget.ActionBarContainer
        // virtual: androidx.appcompat.widget.ActionBarContainer.getHeight -> int
        result = androidx.appcompat.widget.ActionBarContainer.getHeight(v1);
        v1 = result;
        if (v0 > v1) goto L_0034;
        androidx.appcompat.widget.ActionBarOverlayLayout.postRemoveActionBarHideOffset(v2);
        goto L_003a;
        androidx.appcompat.widget.ActionBarOverlayLayout.postAddActionBarHideOffset(v2);
        v0 = v2.mActionBarVisibilityCallback; // androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback
        if (v0 == null) goto L_0048;
        androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback.onContentScrollStopped(v0);
        return;
    }

    public androidx.core.text.PrecomputedTextCompat$Params getTextMetricsParams(android.widget.TextView p0) {
        v6 = this;
        v7 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_001a;
        android.view.ViewGroup.onWindowSystemUiVisibilityChanged(v6, v7);
        androidx.appcompat.widget.ActionBarOverlayLayout.pullChildren(v6);
        v0 = v6.mLastSystemUiVisibility; // int
        v0 ^= v7;
        v6.mLastSystemUiVisibility = v7; // int
        v1 = v7 & 4;
        v2 = 1;
        v3 = 0;
        if (v1 != null) goto L_003a;
        v1 = 1;
        goto L_003c;
        v1 = 0;
        v4 = v7 & 256;
        if (v4 == null) goto L_0048;
        v4 = 1;
        goto L_004a;
        v4 = 0;
        v5 = v6.mActionBarVisibilityCallback; // androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback
        if (v5 == null) goto L_0080;
        if (v4 != null) goto L_0058;
        goto L_005a;
        v2 = 0;
        androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback.enableContentAnimations(v5, v2);
        if (v1 != null) goto L_0076;
        if (v4 != null) goto L_006a;
        goto L_0076;
        v2 = v6.mActionBarVisibilityCallback; // androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback
        androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback.hideForSystem(v2);
        goto L_0080;
        v2 = v6.mActionBarVisibilityCallback; // androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback
        androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback.showForSystem(v2);
        v2 = v0 & 256;
        if (v2 == null) goto L_0096;
        v2 = v6.mActionBarVisibilityCallback; // androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback
        if (v2 == null) goto L_0096;
        androidx.core.view.ViewCompat.requestApplyInsets(v6);
        return;
    }

    protected java.lang.reflect.Field retrieveField(java.lang.String p0) {
        v1 = this;
        v2 = p0;
        android.view.ViewGroup.onWindowVisibilityChanged(v1, v2);
        v1.mWindowVisibility = v2; // int
        v0 = v1.mActionBarVisibilityCallback; // androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback
        if (v0 == null) goto L_0020;
        androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback.onWindowVisibilityChanged(v0, v2);
        return;
    }

     void setAutoSizeTextTypeWithDefaults(android.widget.TextView p0, int p1) {
        v1 = this;
        v0 = v1.mContent; // androidx.appcompat.widget.ContentFrameLayout
        if (v0 != null) goto L_004c;
        v0 = androidx.appcompat.R$id.action_bar_activity_content; // static int
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.findViewById -> android.view.View
        result = androidx.appcompat.widget.ActionBarOverlayLayout.findViewById(v1, v0);
        v0 = result;
        v0 = (androidx.appcompat.widget.ContentFrameLayout) v0;
        v1.mContent = v0; // androidx.appcompat.widget.ContentFrameLayout
        v0 = androidx.appcompat.R$id.action_bar_container; // static int
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.findViewById -> android.view.View
        result = androidx.appcompat.widget.ActionBarOverlayLayout.findViewById(v1, v0);
        v0 = result;
        v0 = (androidx.appcompat.widget.ActionBarContainer) v0;
        v1.mActionBarTop = v0; // androidx.appcompat.widget.ActionBarContainer
        v0 = androidx.appcompat.R$id.action_bar; // static int
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.findViewById -> android.view.View
        result = androidx.appcompat.widget.ActionBarOverlayLayout.findViewById(v1, v0);
        v0 = result;
        // direct: androidx.appcompat.widget.ActionBarOverlayLayout.getDecorToolbar -> androidx.appcompat.widget.DecorToolbar
        result = androidx.appcompat.widget.ActionBarOverlayLayout.getDecorToolbar(v1, v0);
        v0 = result;
        v1.mDecorToolbar = v0; // androidx.appcompat.widget.DecorToolbar
        return;
    }

    public void setCustomSelectionActionModeCallback(android.widget.TextView p0, android.view.ActionMode$Callback p1) {
        v1 = this;
        v2 = p0;
        androidx.appcompat.widget.ActionBarOverlayLayout.pullChildren(v1);
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.restoreHierarchyState(v0, v2);
        return;
    }

    public void setFirstBaselineToTopHeight(android.widget.TextView p0, int p1) {
        v1 = this;
        v2 = p0;
        androidx.appcompat.widget.ActionBarOverlayLayout.pullChildren(v1);
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.saveHierarchyState(v0, v2);
        return;
    }

    public void setLastBaselineToBottomHeight(android.widget.TextView p0, int p1) {
        v3 = this;
        v4 = p0;
        androidx.appcompat.widget.ActionBarOverlayLayout.haltActionBarHideOffsetAnimations(v3);
        v0 = v3.mActionBarTop; // androidx.appcompat.widget.ActionBarContainer
        // virtual: androidx.appcompat.widget.ActionBarContainer.getHeight -> int
        result = androidx.appcompat.widget.ActionBarContainer.getHeight(v0);
        v0 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v4, v0);
        v1 = result;
        v2 = 0;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v1);
        v4 = result;
        v1 = v3.mActionBarTop; // androidx.appcompat.widget.ActionBarContainer
        v2 = -v4;
        v2 = (float) v2;
        androidx.appcompat.widget.ActionBarContainer.setTranslationY(v1, v2);
        return;
    }

    public void setLineHeight(android.widget.TextView p0, int p1) {
        v2 = this;
        v3 = p0;
        v2.mActionBarVisibilityCallback = v3; // androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.getWindowToken -> android.os.IBinder
        result = androidx.appcompat.widget.ActionBarOverlayLayout.getWindowToken(v2);
        v0 = result;
        if (v0 == null) goto L_003e;
        v0 = v2.mActionBarVisibilityCallback; // androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback
        v1 = v2.mWindowVisibility; // int
        androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback.onWindowVisibilityChanged(v0, v1);
        v0 = v2.mLastSystemUiVisibility; // int
        if (v0 == null) goto L_003e;
        v0 = v2.mLastSystemUiVisibility; // int
        androidx.appcompat.widget.ActionBarOverlayLayout.onWindowSystemUiVisibilityChanged(v2, v0);
        androidx.core.view.ViewCompat.requestApplyInsets(v2);
        return;
    }

    public void setPrecomputedText(android.widget.TextView p0, androidx.core.text.PrecomputedTextCompat p1) {
        v0 = this;
        v1 = p0;
        v0.mHasNonEmbeddedTabs = v1; // boolean
        return;
    }

    public void setTextAppearance(android.widget.TextView p0, int p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mHideOnContentScroll; // boolean
        if (v2 == v0) goto L_0026;
        v1.mHideOnContentScroll = v2; // boolean
        if (v2 != null) goto L_0026;
        androidx.appcompat.widget.ActionBarOverlayLayout.haltActionBarHideOffsetAnimations(v1);
        v0 = 0;
        androidx.appcompat.widget.ActionBarOverlayLayout.setActionBarHideOffset(v1, v0);
        return;
    }

    public void setTextMetricsParams(android.widget.TextView p0, androidx.core.text.PrecomputedTextCompat$Params p1) {
        v1 = this;
        v2 = p0;
        androidx.appcompat.widget.ActionBarOverlayLayout.pullChildren(v1);
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setIcon(v0, v2);
        return;
    }

    public android.view.ActionMode$Callback wrapCustomSelectionActionModeCallback(android.widget.TextView p0, android.view.ActionMode$Callback p1) {
        v1 = this;
        v2 = p0;
        androidx.appcompat.widget.ActionBarOverlayLayout.pullChildren(v1);
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setIcon(v0, v2);
        return;
    }

    public android.content.res.ColorStateList getSupportButtonTintList() {
        v1 = this;
        v2 = v7;
        androidx.appcompat.widget.ActionBarOverlayLayout.pullChildren(v1);
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setLogo(v0, v2);
        return;
    }

    public void setSupportButtonTintList(android.content.res.ColorStateList p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        androidx.appcompat.widget.ActionBarOverlayLayout.pullChildren(v1);
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setMenu(v0, v2, v3);
        return;
    }

    public void setSupportButtonTintMode(android.graphics.PorterDuff$Mode p0) {
        v1 = this;
        androidx.appcompat.widget.ActionBarOverlayLayout.pullChildren(v1);
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setMenuPrepared(v0);
        return;
    }

    public android.content.res.ColorStateList getSupportImageTintList() {
        v2 = this;
        v3 = v8;
        v2.mOverlayMode = v3; // boolean
        if (v3 == null) goto L_0030;
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActionBarOverlayLayout.getContext(v2);
        v0 = result;
        // virtual: android.content.Context.getApplicationInfo -> android.content.pm.ApplicationInfo
        result = android.content.Context.getApplicationInfo(v0);
        v0 = result;
        v0 = v0.targetSdkVersion; // int
        v1 = 19;
        if (v0 >= v1) goto L_0030;
        v0 = 1;
        goto L_0032;
        v0 = 0;
        v2.mIgnoreWindowContentOverlay = v0; // boolean
        return;
    }

    public android.graphics.PorterDuff$Mode getSupportImageTintMode() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void setSupportImageTintList(android.content.res.ColorStateList p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public void ActionBarOverlayLayout() {
        v1 = this;
        v2 = v7;
        androidx.appcompat.widget.ActionBarOverlayLayout.pullChildren(v1);
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setWindowCallback(v0, v2);
        return;
    }

    public void ActionBarOverlayLayout(androidx.cursoradapter.widget.CursorAdapter p0) {
        v1 = this;
        v2 = p0;
        androidx.appcompat.widget.ActionBarOverlayLayout.pullChildren(v1);
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setWindowTitle(v0, v2);
        return;
    }

    public boolean deliverSelfNotifications() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void ActionBarOverlayLayout(androidx.cursoradapter.widget.CursorAdapter p0) {
        v1 = this;
        androidx.appcompat.widget.ActionBarOverlayLayout.pullChildren(v1);
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.showOverflowMenu -> boolean
        result = androidx.appcompat.widget.DecorToolbar.showOverflowMenu(v0);
        v0 = result;
        return v0;
    }

}
