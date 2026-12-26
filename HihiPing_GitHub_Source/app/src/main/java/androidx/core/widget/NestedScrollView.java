package androidx.core.widget;

// Decompiled from: Landroidx/core/widget/NestedScrollView;
public class NestedScrollView extends android.widget.FrameLayout implements androidx.core.view.NestedScrollingParent2, androidx.core.view.NestedScrollingChild2, androidx.core.view.ScrollingView {

    // --- Static Fields ---
    private static final androidx.core.widget.NestedScrollView$AccessibilityDelegate ACCESSIBILITY_DELEGATE;
    static final int ANIMATED_SCROLL_GAP;
    private static final int INVALID_POINTER;
    static final float MAX_SCROLL_FACTOR;
    private static final int[] SCROLLVIEW_STYLEABLE;
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private int mActivePointerId;
    private final androidx.core.view.NestedScrollingChildHelper mChildHelper;
    private android.view.View mChildToScrollTo;
    private android.widget.EdgeEffect mEdgeGlowBottom;
    private android.widget.EdgeEffect mEdgeGlowTop;
    private boolean mFillViewport;
    private boolean mIsBeingDragged;
    private boolean mIsLaidOut;
    private boolean mIsLayoutDirty;
    private int mLastMotionY;
    private long mLastScroll;
    private int mLastScrollerY;
    private int mMaximumVelocity;
    private int mMinimumVelocity;
    private int mNestedYOffset;
    private androidx.core.widget.NestedScrollView$OnScrollChangeListener mOnScrollChangeListener;
    private final androidx.core.view.NestedScrollingParentHelper mParentHelper;
    private androidx.core.widget.NestedScrollView$SavedState mSavedState;
    private final int[] mScrollConsumed;
    private final int[] mScrollOffset;
    private android.widget.OverScroller mScroller;
    private boolean mSmoothScrollingEnabled;
    private final android.graphics.Rect mTempRect;
    private int mTouchSlop;
    private android.view.VelocityTracker mVelocityTracker;
    private float mVerticalScrollFactor;

    static {
        v0 = "NestedScrollView";
        androidx.core.widget.NestedScrollView.TAG = v0; // static java.lang.String
        v0 = new androidx.core.widget.NestedScrollView$AccessibilityDelegate();
        v0 = /* new androidx.core.widget.NestedScrollView$AccessibilityDelegate(); */ androidx.core.widget.NestedScrollView$AccessibilityDelegate.<init>(v0);
        androidx.core.widget.NestedScrollView.ACCESSIBILITY_DELEGATE = v0; // static androidx.core.widget.NestedScrollView$AccessibilityDelegate
        v0 = 1;
        v0 = new int[v0];
        v1 = 0;
        v2 = 16843130;
        v0[v0] = v2;
        androidx.core.widget.NestedScrollView.SCROLLVIEW_STYLEABLE = v0; // static int[]
        return;
    }

    public void NestedScrollView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.core.widget.NestedScrollView(v2, v0); */ androidx.core.widget.NestedScrollView.<init>(v1, v2, v0);
        return;
    }

    public void NestedScrollView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new androidx.core.widget.NestedScrollView(v2, v3, v0); */ androidx.core.widget.NestedScrollView.<init>(v1, v2, v3, v0);
        return;
    }

    public void NestedScrollView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v4 = /* new android.widget.FrameLayout(v5, v6, v7); */ android.widget.FrameLayout.<init>(v4, v5, v6, v7);
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v4.mTempRect = v0; // android.graphics.Rect
        v0 = 1;
        v4.mIsLayoutDirty = v0; // boolean
        v1 = 0;
        v4.mIsLaidOut = v1; // boolean
        v2 = 0;
        v4.mChildToScrollTo = v2; // android.view.View
        v4.mIsBeingDragged = v1; // boolean
        v4.mSmoothScrollingEnabled = v0; // boolean
        v2 = -1;
        v4.mActivePointerId = v2; // int
        v2 = 2;
        v3 = new int[v2];
        v4.mScrollOffset = v3; // int[]
        v2 = new int[v2];
        v4.mScrollConsumed = v2; // int[]
        androidx.core.widget.NestedScrollView.initScrollView(v4);
        v2 = androidx.core.widget.NestedScrollView.SCROLLVIEW_STYLEABLE; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v5, v6, v2, v7, v1);
        v2 = result;
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v2, v1, v1);
        v1 = result;
        androidx.core.widget.NestedScrollView.setFillViewport(v4, v1);
        android.content.res.TypedArray.recycle(v2);
        v1 = new androidx.core.view.NestedScrollingParentHelper();
        v1 = /* new androidx.core.view.NestedScrollingParentHelper(v4); */ androidx.core.view.NestedScrollingParentHelper.<init>(v1, v4);
        v4.mParentHelper = v1; // androidx.core.view.NestedScrollingParentHelper
        v1 = new androidx.core.view.NestedScrollingChildHelper();
        v1 = /* new androidx.core.view.NestedScrollingChildHelper(v4); */ androidx.core.view.NestedScrollingChildHelper.<init>(v1, v4);
        v4.mChildHelper = v1; // androidx.core.view.NestedScrollingChildHelper
        androidx.core.widget.NestedScrollView.setNestedScrollingEnabled(v4, v0);
        v0 = androidx.core.widget.NestedScrollView.ACCESSIBILITY_DELEGATE; // static androidx.core.widget.NestedScrollView$AccessibilityDelegate
        androidx.core.view.ViewCompat.setAccessibilityDelegate(v4, v0);
        return;
    }

    private boolean canScroll() {
        v6 = this;
        // virtual: androidx.core.widget.NestedScrollView.getChildCount -> int
        result = androidx.core.widget.NestedScrollView.getChildCount(v6);
        v0 = result;
        v1 = 0;
        if (v0 <= 0) goto L_005e;
        // virtual: androidx.core.widget.NestedScrollView.getChildAt -> android.view.View
        result = androidx.core.widget.NestedScrollView.getChildAt(v6, v1);
        v0 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v0);
        v2 = result;
        v2 = (android.widget.FrameLayout$LayoutParams) v0;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v0);
        v3 = result;
        v4 = v2.topMargin; // int
        v3 += v4;
        v4 = v2.bottomMargin; // int
        v3 += v4;
        // virtual: androidx.core.widget.NestedScrollView.getHeight -> int
        result = androidx.core.widget.NestedScrollView.getHeight(v6);
        v4 = result;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingTop -> int
        result = androidx.core.widget.NestedScrollView.getPaddingTop(v6);
        v5 = result;
        v4 -= v5;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingBottom -> int
        result = androidx.core.widget.NestedScrollView.getPaddingBottom(v6);
        v5 = result;
        v4 -= v5;
        if (v3 <= v4) goto L_005c;
        v1 = 1;
        return v1;
        return v1;
    }

    private static int clamp(int p0, int p1, int p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        if (v2 >= v3) goto L_0026;
        if (v1 >= 0) goto L_0016;
        goto L_0026;
        v0 = v2 + v1;
        if (v0 <= v3) goto L_0024;
        v0 = v3 - v2;
        return v0;
        return v1;
        v0 = 0;
        return v0;
    }

    private void doScrollY(int p0) {
        v2 = this;
        v3 = p0;
        if (v3 == null) goto L_0024;
        v0 = v2.mSmoothScrollingEnabled; // boolean
        v1 = 0;
        if (v0 == null) goto L_001e;
        androidx.core.widget.NestedScrollView.smoothScrollBy(v2, v1, v3);
        goto L_0024;
        androidx.core.widget.NestedScrollView.scrollBy(v2, v1, v3);
        return;
    }

    private void endDrag() {
        v1 = this;
        v0 = 0;
        v1.mIsBeingDragged = v0; // boolean
        androidx.core.widget.NestedScrollView.recycleVelocityTracker(v1);
        androidx.core.widget.NestedScrollView.stopNestedScroll(v1, v0);
        v0 = v1.mEdgeGlowTop; // android.widget.EdgeEffect
        if (v0 == null) goto L_002e;
        android.widget.EdgeEffect.onRelease(v0);
        v0 = v1.mEdgeGlowBottom; // android.widget.EdgeEffect
        android.widget.EdgeEffect.onRelease(v0);
        return;
    }

    private void ensureGlows() {
        v2 = this;
        // virtual: androidx.core.widget.NestedScrollView.getOverScrollMode -> int
        result = androidx.core.widget.NestedScrollView.getOverScrollMode(v2);
        v0 = result;
        v1 = 2;
        if (v0 == v1) goto L_0040;
        v0 = v2.mEdgeGlowTop; // android.widget.EdgeEffect
        if (v0 != null) goto L_004a;
        // virtual: androidx.core.widget.NestedScrollView.getContext -> android.content.Context
        result = androidx.core.widget.NestedScrollView.getContext(v2);
        v0 = result;
        v1 = new android.widget.EdgeEffect();
        v1 = /* new android.widget.EdgeEffect(v0); */ android.widget.EdgeEffect.<init>(v1, v0);
        v2.mEdgeGlowTop = v1; // android.widget.EdgeEffect
        v1 = new android.widget.EdgeEffect();
        v1 = /* new android.widget.EdgeEffect(v0); */ android.widget.EdgeEffect.<init>(v1, v0);
        v2.mEdgeGlowBottom = v1; // android.widget.EdgeEffect
        goto L_004a;
        v0 = 0;
        v2.mEdgeGlowTop = v0; // android.widget.EdgeEffect
        v2.mEdgeGlowBottom = v0; // android.widget.EdgeEffect
        return;
    }

    private android.view.View findFocusableViewInBounds(boolean p0, int p1, int p2) {
        v12 = this;
        v13 = p0;
        v14 = p1;
        v15 = p2;
        v0 = 2;
        // virtual: androidx.core.widget.NestedScrollView.getFocusables -> java.util.ArrayList
        result = androidx.core.widget.NestedScrollView.getFocusables(v12, v0);
        v0 = result;
        v1 = 0;
        v2 = 0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v3 = result;
        v4 = 0;
        if (v4 >= v3) goto L_00b8;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v0, v4);
        v5 = result;
        v5 = (android.view.View) v0;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v5);
        v6 = result;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v5);
        v7 = result;
        if (v14 >= v7) goto L_00b2;
        if (v6 >= v15) goto L_00b2;
        v8 = 0;
        v9 = 1;
        if (v14 >= v6) goto L_0060;
        if (v7 >= v15) goto L_0060;
        v10 = 1;
        goto L_0062;
        v10 = 0;
        if (v1 != null) goto L_006c;
        v1 = v5;
        v2 = v10;
        goto L_00b2;
        if (v13 == null) goto L_007c;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v1);
        v11 = result;
        if (v6 < v11) goto L_008c;
        if (v13 != null) goto L_0090;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v1);
        v11 = result;
        if (v7 <= v11) goto L_0090;
        v8 = 1;
        goto L_0092;
        if (v2 == null) goto L_00a2;
        if (v10 == null) goto L_00b2;
        if (v8 == null) goto L_00b2;
        v1 = v5;
        goto L_00b2;
        if (v10 == null) goto L_00ac;
        v1 = v5;
        v2 = 1;
        goto L_00b2;
        if (v8 == null) goto L_00b2;
        v1 = v5;
        v4 = v4 + 1;
        goto L_0028;
        return v1;
    }

    private void flingWithNestedDispatch(int p0) {
        v4 = this;
        v5 = p0;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v4);
        v0 = result;
        if (v0 > 0) goto L_0018;
        if (v5 <= 0) goto L_002a;
        // virtual: androidx.core.widget.NestedScrollView.getScrollRange -> int
        result = androidx.core.widget.NestedScrollView.getScrollRange(v4);
        v1 = result;
        if (v0 < v1) goto L_002e;
        if (v5 >= 0) goto L_002a;
        goto L_002e;
        v1 = 0;
        goto L_0030;
        v1 = 1;
        v2 = (float) v5;
        v3 = 0;
        // virtual: androidx.core.widget.NestedScrollView.dispatchNestedPreFling -> boolean
        result = androidx.core.widget.NestedScrollView.dispatchNestedPreFling(v4, v3, v2);
        v2 = result;
        if (v2 != null) goto L_004e;
        v2 = (float) v5;
        // virtual: androidx.core.widget.NestedScrollView.dispatchNestedFling -> boolean
        result = androidx.core.widget.NestedScrollView.dispatchNestedFling(v4, v3, v2, v1);
        androidx.core.widget.NestedScrollView.fling(v4, v5);
        return;
    }

    private float getVerticalScrollFactorCompat() {
        v5 = this;
        v0 = v5.mVerticalScrollFactor; // float
        v1 = 0;
        v0 = cmpl-float(v0, v1);
        if (v0 != null) goto L_0072;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        // virtual: androidx.core.widget.NestedScrollView.getContext -> android.content.Context
        result = androidx.core.widget.NestedScrollView.getContext(v5);
        v1 = result;
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v1);
        v2 = result;
        v3 = 16842829;
        v4 = 1;
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v2, v3, v0, v4);
        v2 = result;
        if (v2 == null) goto L_0060;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v1);
        v2 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v2);
        v2 = result;
        // virtual: android.util.TypedValue.getDimension -> float
        result = android.util.TypedValue.getDimension(v0, v2);
        v2 = result;
        v5.mVerticalScrollFactor = v2; // float
        goto L_0072;
        v2 = new java.lang.IllegalStateException();
        v3 = "Expected theme to define listPreferredItemHeight.";
        v2 = /* new java.lang.IllegalStateException(v3); */ java.lang.IllegalStateException.<init>(v2, v3);
        throw v2;
        v0 = v5.mVerticalScrollFactor; // float
        return v0;
    }

    private boolean inChild(int p0, int p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        // virtual: androidx.core.widget.NestedScrollView.getChildCount -> int
        result = androidx.core.widget.NestedScrollView.getChildCount(v4);
        v0 = result;
        v1 = 0;
        if (v0 <= 0) goto L_0066;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v4);
        v0 = result;
        // virtual: androidx.core.widget.NestedScrollView.getChildAt -> android.view.View
        result = androidx.core.widget.NestedScrollView.getChildAt(v4, v1);
        v2 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v2);
        v3 = result;
        v3 -= v0;
        if (v6 < v3) goto L_0062;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v2);
        v3 = result;
        v3 -= v0;
        if (v6 >= v3) goto L_0062;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v2);
        v3 = result;
        if (v5 < v3) goto L_0062;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v2);
        v3 = result;
        if (v5 >= v3) goto L_0062;
        v1 = 1;
        goto L_0064;
        return v1;
        return v1;
    }

    private void initOrResetVelocityTracker() {
        v1 = this;
        v0 = v1.mVelocityTracker; // android.view.VelocityTracker
        if (v0 != null) goto L_001a;
        // static: android.view.VelocityTracker.obtain -> android.view.VelocityTracker
        result = android.view.VelocityTracker.obtain();
        v0 = result;
        v1.mVelocityTracker = v0; // android.view.VelocityTracker
        goto L_0020;
        android.view.VelocityTracker.clear(v0);
        return;
    }

    private void initScrollView() {
        v2 = this;
        v0 = new android.widget.OverScroller();
        // virtual: androidx.core.widget.NestedScrollView.getContext -> android.content.Context
        result = androidx.core.widget.NestedScrollView.getContext(v2);
        v1 = result;
        v0 = /* new android.widget.OverScroller(v1); */ android.widget.OverScroller.<init>(v0, v1);
        v2.mScroller = v0; // android.widget.OverScroller
        v0 = 1;
        androidx.core.widget.NestedScrollView.setFocusable(v2, v0);
        v0 = 3.6734198463196485e-40f; // 0x00040000
        androidx.core.widget.NestedScrollView.setDescendantFocusability(v2, v0);
        v0 = 0;
        androidx.core.widget.NestedScrollView.setWillNotDraw(v2, v0);
        // virtual: androidx.core.widget.NestedScrollView.getContext -> android.content.Context
        result = androidx.core.widget.NestedScrollView.getContext(v2);
        v0 = result;
        // static: android.view.ViewConfiguration.get -> android.view.ViewConfiguration
        result = android.view.ViewConfiguration.get(v0);
        v0 = result;
        // virtual: android.view.ViewConfiguration.getScaledTouchSlop -> int
        result = android.view.ViewConfiguration.getScaledTouchSlop(v0);
        v1 = result;
        v2.mTouchSlop = v1; // int
        // virtual: android.view.ViewConfiguration.getScaledMinimumFlingVelocity -> int
        result = android.view.ViewConfiguration.getScaledMinimumFlingVelocity(v0);
        v1 = result;
        v2.mMinimumVelocity = v1; // int
        // virtual: android.view.ViewConfiguration.getScaledMaximumFlingVelocity -> int
        result = android.view.ViewConfiguration.getScaledMaximumFlingVelocity(v0);
        v1 = result;
        v2.mMaximumVelocity = v1; // int
        return;
    }

    private void initVelocityTrackerIfNotExists() {
        v1 = this;
        v0 = v1.mVelocityTracker; // android.view.VelocityTracker
        if (v0 != null) goto L_0018;
        // static: android.view.VelocityTracker.obtain -> android.view.VelocityTracker
        result = android.view.VelocityTracker.obtain();
        v0 = result;
        v1.mVelocityTracker = v0; // android.view.VelocityTracker
        return;
    }

    private boolean isOffScreen(android.view.View p0) {
        v2 = this;
        v3 = p0;
        // virtual: androidx.core.widget.NestedScrollView.getHeight -> int
        result = androidx.core.widget.NestedScrollView.getHeight(v2);
        v0 = result;
        v1 = 0;
        // direct: androidx.core.widget.NestedScrollView.isWithinDeltaOfScreen -> boolean
        result = androidx.core.widget.NestedScrollView.isWithinDeltaOfScreen(v2, v3, v1, v0);
        v0 = result;
        v0 = v0 ^ 1;
        return v0;
    }

    private static boolean isViewDescendantOf(android.view.View p0, android.view.View p1) {
        v3 = p0;
        v4 = p1;
        v0 = 1;
        if (v3 != v4) goto L_0010;
        return v0;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v3);
        v1 = result;
        v2 = (v1 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v2 == null) goto L_0034;
        v2 = v1;
        v2 = (android.view.View) v0;
        // static: androidx.core.widget.NestedScrollView.isViewDescendantOf -> boolean
        result = androidx.core.widget.NestedScrollView.isViewDescendantOf(v2, v4);
        v2 = result;
        if (v2 == null) goto L_0034;
        goto L_0036;
        v0 = 0;
        return v0;
    }

    private boolean isWithinDeltaOfScreen(android.view.View p0, int p1, int p2) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v0 = v2.mTempRect; // android.graphics.Rect
        android.view.View.getDrawingRect(v3, v0);
        v0 = v2.mTempRect; // android.graphics.Rect
        androidx.core.widget.NestedScrollView.offsetDescendantRectToMyCoords(v2, v3, v0);
        v0 = v2.mTempRect; // android.graphics.Rect
        v0 = v0.bottom; // int
        v0 += v4;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v2);
        v1 = result;
        if (v0 < v1) goto L_0056;
        v0 = v2.mTempRect; // android.graphics.Rect
        v0 = v0.top; // int
        v0 -= v4;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v2);
        v1 = result;
        v1 += v5;
        if (v0 > v1) goto L_0056;
        v0 = 1;
        goto L_0058;
        v0 = 0;
        return v0;
    }

    private void onSecondaryPointerUp(android.view.MotionEvent p0) {
        v4 = this;
        v5 = p0;
        // virtual: android.view.MotionEvent.getActionIndex -> int
        result = android.view.MotionEvent.getActionIndex(v5);
        v0 = result;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v5, v0);
        v1 = result;
        v2 = v4.mActivePointerId; // int
        if (v1 != v2) goto L_0052;
        if (v0 != null) goto L_0028;
        v2 = 1;
        goto L_002a;
        v2 = 0;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v5, v2);
        v3 = result;
        v3 = (int) v3;
        v4.mLastMotionY = v3; // int
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v5, v2);
        v3 = result;
        v4.mActivePointerId = v3; // int
        v3 = v4.mVelocityTracker; // android.view.VelocityTracker
        if (v3 == null) goto L_0052;
        android.view.VelocityTracker.clear(v3);
        return;
    }

    private void recycleVelocityTracker() {
        v1 = this;
        v0 = v1.mVelocityTracker; // android.view.VelocityTracker
        if (v0 == null) goto L_0018;
        android.view.VelocityTracker.recycle(v0);
        v0 = 0;
        v1.mVelocityTracker = v0; // android.view.VelocityTracker
        return;
    }

    private boolean scrollAndFocus(int p0, int p1, int p2) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v0 = 1;
        // virtual: androidx.core.widget.NestedScrollView.getHeight -> int
        result = androidx.core.widget.NestedScrollView.getHeight(v7);
        v1 = result;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v7);
        v2 = result;
        v3 = v2 + v1;
        v4 = 33;
        if (v8 != v4) goto L_0032;
        v4 = 1;
        goto L_0034;
        v4 = 0;
        // direct: androidx.core.widget.NestedScrollView.findFocusableViewInBounds -> android.view.View
        result = androidx.core.widget.NestedScrollView.findFocusableViewInBounds(v7, v4, v9, v10);
        v5 = result;
        if (v5 != null) goto L_0042;
        v5 = v7;
        if (v9 < v2) goto L_004e;
        if (v10 > v3) goto L_004e;
        v0 = 0;
        goto L_0062;
        if (v4 == null) goto L_0058;
        v6 = v9 - v2;
        goto L_005c;
        v6 = v10 - v3;
        androidx.core.widget.NestedScrollView.doScrollY(v7, v6);
        // virtual: androidx.core.widget.NestedScrollView.findFocus -> android.view.View
        result = androidx.core.widget.NestedScrollView.findFocus(v7);
        v6 = result;
        if (v5 == v6) goto L_0074;
        // virtual: android.view.View.requestFocus -> boolean
        result = android.view.View.requestFocus(v5, v8);
        return v0;
    }

    private void scrollToChild(android.view.View p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mTempRect; // android.graphics.Rect
        android.view.View.getDrawingRect(v3, v0);
        v0 = v2.mTempRect; // android.graphics.Rect
        androidx.core.widget.NestedScrollView.offsetDescendantRectToMyCoords(v2, v3, v0);
        v0 = v2.mTempRect; // android.graphics.Rect
        // virtual: androidx.core.widget.NestedScrollView.computeScrollDeltaToGetChildRectOnScreen -> int
        result = androidx.core.widget.NestedScrollView.computeScrollDeltaToGetChildRectOnScreen(v2, v0);
        v0 = result;
        if (v0 == null) goto L_0034;
        v1 = 0;
        androidx.core.widget.NestedScrollView.scrollBy(v2, v1, v0);
        return;
    }

    private boolean scrollToChildRect(android.graphics.Rect p0, boolean p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        // virtual: androidx.core.widget.NestedScrollView.computeScrollDeltaToGetChildRectOnScreen -> int
        result = androidx.core.widget.NestedScrollView.computeScrollDeltaToGetChildRectOnScreen(v3, v4);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_001e;
        v2 = 1;
        goto L_0020;
        v2 = 0;
        if (v2 == null) goto L_0036;
        if (v5 == null) goto L_0030;
        androidx.core.widget.NestedScrollView.scrollBy(v3, v1, v0);
        goto L_0036;
        androidx.core.widget.NestedScrollView.smoothScrollBy(v3, v1, v0);
        return v2;
    }

    public void startActivity(android.content.Intent p0) {
        v2 = this;
        v3 = p0;
        // virtual: androidx.core.widget.NestedScrollView.getChildCount -> int
        result = androidx.core.widget.NestedScrollView.getChildCount(v2);
        v0 = result;
        if (v0 > 0) goto L_001c;
        android.widget.FrameLayout.addView(v2, v3);
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "ScrollView can host only one direct child";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void NestedScrollView(local.diagnostics.ReportActivity p0, java.lang.String p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        // virtual: androidx.core.widget.NestedScrollView.getChildCount -> int
        result = androidx.core.widget.NestedScrollView.getChildCount(v2);
        v0 = result;
        if (v0 > 0) goto L_0020;
        android.widget.FrameLayout.addView(v2, v3, v4);
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "ScrollView can host only one direct child";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void onClick(android.view.View p0) {
        v2 = this;
        v3 = p0;
        v4 = v11;
        v5 = v12;
        // virtual: androidx.core.widget.NestedScrollView.getChildCount -> int
        result = androidx.core.widget.NestedScrollView.getChildCount(v2);
        v0 = result;
        if (v0 > 0) goto L_0024;
        android.widget.FrameLayout.addView(v2, v3, v4, v5);
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "ScrollView can host only one direct child";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void NestedScrollView(local.diagnostics.ReportActivity p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        // virtual: androidx.core.widget.NestedScrollView.getChildCount -> int
        result = androidx.core.widget.NestedScrollView.getChildCount(v2);
        v0 = result;
        if (v0 > 0) goto L_0020;
        android.widget.FrameLayout.addView(v2, v3, v4);
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "ScrollView can host only one direct child";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void onClick(android.view.View p0) {
        v11 = this;
        v12 = p0;
        // virtual: androidx.core.widget.NestedScrollView.findFocus -> android.view.View
        result = androidx.core.widget.NestedScrollView.findFocus(v11);
        v0 = result;
        if (v0 != v11) goto L_0016;
        v0 = 0;
        // static: android.view.FocusFinder.getInstance -> android.view.FocusFinder
        result = android.view.FocusFinder.getInstance();
        v1 = result;
        // virtual: android.view.FocusFinder.findNextFocus -> android.view.View
        result = android.view.FocusFinder.findNextFocus(v1, v11, v0, v12);
        v1 = result;
        // virtual: androidx.core.widget.NestedScrollView.getMaxScrollAmount -> int
        result = androidx.core.widget.NestedScrollView.getMaxScrollAmount(v11);
        v2 = result;
        if (v1 == null) goto L_0074;
        // virtual: androidx.core.widget.NestedScrollView.getHeight -> int
        result = androidx.core.widget.NestedScrollView.getHeight(v11);
        v3 = result;
        // direct: androidx.core.widget.NestedScrollView.isWithinDeltaOfScreen -> boolean
        result = androidx.core.widget.NestedScrollView.isWithinDeltaOfScreen(v11, v1, v2, v3);
        v3 = result;
        if (v3 == null) goto L_0074;
        v3 = v11.mTempRect; // android.graphics.Rect
        android.view.View.getDrawingRect(v1, v3);
        v3 = v11.mTempRect; // android.graphics.Rect
        androidx.core.widget.NestedScrollView.offsetDescendantRectToMyCoords(v11, v1, v3);
        v3 = v11.mTempRect; // android.graphics.Rect
        // virtual: androidx.core.widget.NestedScrollView.computeScrollDeltaToGetChildRectOnScreen -> int
        result = androidx.core.widget.NestedScrollView.computeScrollDeltaToGetChildRectOnScreen(v11, v3);
        v3 = result;
        androidx.core.widget.NestedScrollView.doScrollY(v11, v3);
        // virtual: android.view.View.requestFocus -> boolean
        result = android.view.View.requestFocus(v1, v12);
        goto L_010a;
        v3 = v2;
        v4 = 33;
        v5 = 0;
        v6 = 130;
        if (v12 != v4) goto L_009a;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v11);
        v4 = result;
        if (v4 >= v3) goto L_009a;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v11);
        v3 = result;
        goto L_00f4;
        if (v12 != v6) goto L_00f4;
        // virtual: androidx.core.widget.NestedScrollView.getChildCount -> int
        result = androidx.core.widget.NestedScrollView.getChildCount(v11);
        v4 = result;
        if (v4 <= 0) goto L_00f4;
        // virtual: androidx.core.widget.NestedScrollView.getChildAt -> android.view.View
        result = androidx.core.widget.NestedScrollView.getChildAt(v11, v5);
        v4 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v7 = result;
        v7 = (android.widget.FrameLayout$LayoutParams) v0;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v4);
        v8 = result;
        v9 = v7.bottomMargin; // int
        v8 += v9;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v11);
        v9 = result;
        // virtual: androidx.core.widget.NestedScrollView.getHeight -> int
        result = androidx.core.widget.NestedScrollView.getHeight(v11);
        v10 = result;
        v9 += v10;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingBottom -> int
        result = androidx.core.widget.NestedScrollView.getPaddingBottom(v11);
        v10 = result;
        v9 -= v10;
        v10 = v8 - v9;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v10, v2);
        v3 = result;
        if (v3 != null) goto L_00fa;
        return v5;
        if (v12 != v6) goto L_0102;
        v4 = v3;
        goto L_0104;
        v4 = -v3;
        androidx.core.widget.NestedScrollView.doScrollY(v11, v4);
        if (v0 == null) goto L_0144;
        // virtual: android.view.View.isFocused -> boolean
        result = android.view.View.isFocused(v0);
        v3 = result;
        if (v3 == null) goto L_0144;
        // direct: androidx.core.widget.NestedScrollView.isOffScreen -> boolean
        result = androidx.core.widget.NestedScrollView.isOffScreen(v11, v0);
        v3 = result;
        if (v3 == null) goto L_0144;
        // virtual: androidx.core.widget.NestedScrollView.getDescendantFocusability -> int
        result = androidx.core.widget.NestedScrollView.getDescendantFocusability(v11);
        v3 = result;
        v4 = 1.8367099231598242e-40f; // 0x00020000
        androidx.core.widget.NestedScrollView.setDescendantFocusability(v11, v4);
        // virtual: androidx.core.widget.NestedScrollView.requestFocus -> boolean
        result = androidx.core.widget.NestedScrollView.requestFocus(v11);
        androidx.core.widget.NestedScrollView.setDescendantFocusability(v11, v3);
        v3 = 1;
        return v3;
    }

    public java.lang.Object getSystemService(java.lang.String p0) {
        v1 = this;
        // super: android.widget.FrameLayout.computeHorizontalScrollExtent -> int
        result = android.widget.FrameLayout.computeHorizontalScrollExtent(v1);
        v0 = result;
        return v0;
    }

    public void onCreate(android.os.Bundle p0) {
        v1 = this;
        // super: android.widget.FrameLayout.computeHorizontalScrollOffset -> int
        result = android.widget.FrameLayout.computeHorizontalScrollOffset(v1);
        v0 = result;
        return v0;
    }

    public boolean requestWindowFeature(int p0) {
        v1 = this;
        // super: android.widget.FrameLayout.computeHorizontalScrollRange -> int
        result = android.widget.FrameLayout.computeHorizontalScrollRange(v1);
        v0 = result;
        return v0;
    }

    public void setContentView(android.view.View p0) {
        v20 = this;
        v10 = v20;
        v0 = v10.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.computeScrollOffset -> boolean
        result = android.widget.OverScroller.computeScrollOffset(v0);
        v0 = result;
        v12 = 1;
        if (v0 == null) goto L_0166;
        v0 = v10.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.getCurrX -> int
        result = android.widget.OverScroller.getCurrX(v0);
        v13 = result;
        v0 = v10.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.getCurrY -> int
        result = android.widget.OverScroller.getCurrY(v0);
        v14 = result;
        v0 = v10.mLastScrollerY; // int
        v6 = v14 - v0;
        v1 = 0;
        v3 = v10.mScrollConsumed; // int[]
        v4 = 0;
        v5 = 1;
        v0 = v20;
        v2 = v6;
        result = androidx.core.widget.NestedScrollView.dispatchNestedPreScroll(v0, v1, v2, v3, v4, v5); // boolean
        v0 = result;
        if (v0 == null) goto L_0064;
        v0 = v10.mScrollConsumed; // int[]
        v0 = v0[v0];
        v6 -= v0;
        v15 = v6;
        goto L_0066;
        v15 = v6;
        if (v15 == null) goto L_015a;
        result = androidx.core.widget.NestedScrollView.getScrollRange(v20); // int
        v9 = result;
        result = androidx.core.widget.NestedScrollView.getScrollY(v20); // int
        v8 = result;
        v1 = 0;
        result = androidx.core.widget.NestedScrollView.getScrollX(v20); // int
        v3 = result;
        v5 = 0;
        v7 = 0;
        v16 = 0;
        v17 = 0;
        v0 = v20;
        v2 = v15;
        v4 = v8;
        v6 = v9;
        v11 = v8;
        v8 = v16;
        v19 = v9;
        v9 = v17;
        result = androidx.core.widget.NestedScrollView.overScrollByCompat(v0, v1, v2, v3, v4, v5, v6, v7, v8, v9); // boolean
        result = androidx.core.widget.NestedScrollView.getScrollY(v20); // int
        v0 = result;
        v7 = v0 - v11;
        v8 = v15 - v7;
        v3 = 0;
        v5 = 0;
        v6 = 1;
        v0 = v20;
        v2 = v7;
        v4 = v8;
        result = androidx.core.widget.NestedScrollView.dispatchNestedScroll(v0, v1, v2, v3, v4, v5, v6); // boolean
        v0 = result;
        if (v0 != null) goto L_0156;
        result = androidx.core.widget.NestedScrollView.getOverScrollMode(v20); // int
        v0 = result;
        if (v0 == null) goto L_00fc;
        if (v0 != v12) goto L_00f2;
        v1 = v19;
        if (v1 <= 0) goto L_00f6;
        goto L_0100;
        v1 = v19;
        v18 = 0;
        goto L_0104;
        v1 = v19;
        v18 = 1;
        v2 = v18;
        if (v2 == null) goto L_015a;
        androidx.core.widget.NestedScrollView.ensureGlows(v20);
        if (v14 > 0) goto L_0134;
        if (v11 <= 0) goto L_0134;
        v3 = v10.mEdgeGlowTop; // android.widget.EdgeEffect
        v4 = v10.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.getCurrVelocity -> float
        result = android.widget.OverScroller.getCurrVelocity(v4);
        v4 = result;
        v4 = (int) v4;
        android.widget.EdgeEffect.onAbsorb(v3, v4);
        goto L_015a;
        if (v14 < v1) goto L_015a;
        if (v11 >= v1) goto L_015a;
        v3 = v10.mEdgeGlowBottom; // android.widget.EdgeEffect
        v4 = v10.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.getCurrVelocity -> float
        result = android.widget.OverScroller.getCurrVelocity(v4);
        v4 = result;
        v4 = (int) v4;
        android.widget.EdgeEffect.onAbsorb(v3, v4);
        goto L_015a;
        v1 = v19;
        v10.mLastScrollerY = v14; // int
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v20);
        goto L_017e;
        // virtual: androidx.core.widget.NestedScrollView.hasNestedScrollingParent -> boolean
        result = androidx.core.widget.NestedScrollView.hasNestedScrollingParent(v10, v12);
        v0 = result;
        if (v0 == null) goto L_0178;
        androidx.core.widget.NestedScrollView.stopNestedScroll(v10, v12);
        v0 = 0;
        v10.mLastScrollerY = v0; // int
        return;
    }

    protected void startActivity(android.content.Intent p0) {
        v10 = this;
        v11 = p0;
        // virtual: androidx.core.widget.NestedScrollView.getChildCount -> int
        result = androidx.core.widget.NestedScrollView.getChildCount(v10);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0018;
        return v1;
        // virtual: androidx.core.widget.NestedScrollView.getHeight -> int
        result = androidx.core.widget.NestedScrollView.getHeight(v10);
        v0 = result;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v10);
        v2 = result;
        v3 = v2 + v0;
        v4 = v3;
        // virtual: androidx.core.widget.NestedScrollView.getVerticalFadingEdgeLength -> int
        result = androidx.core.widget.NestedScrollView.getVerticalFadingEdgeLength(v10);
        v5 = result;
        v6 = v11.top; // int
        if (v6 <= 0) goto L_0040;
        v2 += v5;
        // virtual: androidx.core.widget.NestedScrollView.getChildAt -> android.view.View
        result = androidx.core.widget.NestedScrollView.getChildAt(v10, v1);
        v1 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v1);
        v6 = result;
        v6 = (android.widget.FrameLayout$LayoutParams) v0;
        v7 = v11.bottom; // int
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v1);
        v8 = result;
        v9 = v6.topMargin; // int
        v8 += v9;
        v9 = v6.bottomMargin; // int
        v8 += v9;
        if (v7 >= v8) goto L_0072;
        v3 -= v5;
        v7 = 0;
        v8 = v11.bottom; // int
        if (v8 <= v3) goto L_00be;
        v8 = v11.top; // int
        if (v8 <= v2) goto L_00be;
        // virtual: android.graphics.Rect.height -> int
        result = android.graphics.Rect.height(v11);
        v8 = result;
        if (v8 <= v0) goto L_009a;
        v8 = v11.top; // int
        v8 -= v2;
        v7 += v8;
        goto L_00a2;
        v8 = v11.bottom; // int
        v8 -= v3;
        v7 += v8;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v1);
        v8 = result;
        v9 = v6.bottomMargin; // int
        v8 += v9;
        v9 = v8 - v4;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v7, v9);
        v7 = result;
        goto L_0102;
        v8 = v11.top; // int
        if (v8 >= v2) goto L_00bc;
        v8 = v11.bottom; // int
        if (v8 >= v3) goto L_00bc;
        // virtual: android.graphics.Rect.height -> int
        result = android.graphics.Rect.height(v11);
        v8 = result;
        if (v8 <= v0) goto L_00e6;
        v8 = v11.bottom; // int
        v8 = v3 - v8;
        v7 -= v8;
        goto L_00f0;
        v8 = v11.top; // int
        v8 = v2 - v8;
        v7 -= v8;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v10);
        v8 = result;
        v8 = -v8;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v7, v8);
        v7 = result;
        return v7;
    }

    public void NestedScrollView() {
        v1 = this;
        // super: android.widget.FrameLayout.computeVerticalScrollExtent -> int
        result = android.widget.FrameLayout.computeVerticalScrollExtent(v1);
        v0 = result;
        return v0;
    }

    public void NestedScrollView(local.diagnostics.TombstoneReader$1 p0) {
        v2 = this;
        // super: android.widget.FrameLayout.computeVerticalScrollOffset -> int
        result = android.widget.FrameLayout.computeVerticalScrollOffset(v2);
        v0 = result;
        v1 = 0;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v0);
        v0 = result;
        return v0;
    }

    public java.lang.Object first(int p0) {
        v8 = this;
        // virtual: androidx.core.widget.NestedScrollView.getChildCount -> int
        result = androidx.core.widget.NestedScrollView.getChildCount(v8);
        v0 = result;
        // virtual: androidx.core.widget.NestedScrollView.getHeight -> int
        result = androidx.core.widget.NestedScrollView.getHeight(v8);
        v1 = result;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingBottom -> int
        result = androidx.core.widget.NestedScrollView.getPaddingBottom(v8);
        v2 = result;
        v1 -= v2;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingTop -> int
        result = androidx.core.widget.NestedScrollView.getPaddingTop(v8);
        v2 = result;
        v1 -= v2;
        if (v0 != null) goto L_002e;
        return v1;
        v2 = 0;
        // virtual: androidx.core.widget.NestedScrollView.getChildAt -> android.view.View
        result = androidx.core.widget.NestedScrollView.getChildAt(v8, v2);
        v3 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v3);
        v4 = result;
        v4 = (android.widget.FrameLayout$LayoutParams) v0;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v3);
        v5 = result;
        v6 = v4.bottomMargin; // int
        v5 += v6;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v8);
        v6 = result;
        v7 = v5 - v1;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v7);
        v2 = result;
        if (v6 >= 0) goto L_006e;
        v5 -= v6;
        goto L_0078;
        if (v6 <= v2) goto L_0078;
        v7 = v6 - v2;
        v5 += v7;
        return v5;
    }

    public local.diagnostics.TombstoneReader$Node message(int p0) {
        v1 = this;
        v2 = p0;
        // super: android.widget.FrameLayout.dispatchKeyEvent -> boolean
        result = android.widget.FrameLayout.dispatchKeyEvent(v1, v2);
        v0 = result;
        if (v0 != null) goto L_0026;
        // virtual: androidx.core.widget.NestedScrollView.executeKeyEvent -> boolean
        result = androidx.core.widget.NestedScrollView.executeKeyEvent(v1, v2);
        v0 = result;
        if (v0 == null) goto L_0022;
        goto L_0026;
        v0 = 0;
        goto L_0028;
        v0 = 1;
        return v0;
    }

    public java.util.List messages(int p0) {
        v1 = this;
        v2 = p0;
        v3 = v10;
        v4 = v11;
        v0 = v1.mChildHelper; // androidx.core.view.NestedScrollingChildHelper
        // virtual: androidx.core.view.NestedScrollingChildHelper.dispatchNestedFling -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.dispatchNestedFling(v0, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public long number(int p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mChildHelper; // androidx.core.view.NestedScrollingChildHelper
        // virtual: androidx.core.view.NestedScrollingChildHelper.dispatchNestedPreFling -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.dispatchNestedPreFling(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public java.lang.String text(int p0) {
        v6 = this;
        v7 = p0;
        v8 = v16;
        v9 = v17;
        v10 = v18;
        v5 = 0;
        v0 = v6;
        v1 = v7;
        v2 = v8;
        v3 = v9;
        v4 = v10;
        result = androidx.core.widget.NestedScrollView.dispatchNestedPreScroll(v0, v1, v2, v3, v4, v5); // boolean
        v0 = result;
        return v0;
    }

    static {
        v6 = v15;
        v7 = v16;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        v0 = v6.mChildHelper; // androidx.core.view.NestedScrollingChildHelper
        v1 = v7;
        v2 = v8;
        v3 = v9;
        v4 = v10;
        v5 = v11;
        result = androidx.core.view.NestedScrollingChildHelper.dispatchNestedPreScroll(v0, v1, v2, v3, v4, v5); // boolean
        v0 = result;
        return v0;
    }

    public void NestedScrollView() {
        v7 = this;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        v12 = v21;
        v6 = 0;
        v0 = v7;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        result = androidx.core.widget.NestedScrollView.dispatchNestedScroll(v0, v1, v2, v3, v4, v5, v6); // boolean
        v0 = result;
        return v0;
    }

    public java.nio.charset.Charset access$000() {
        v7 = this;
        v8 = v18;
        v9 = v19;
        v10 = v20;
        v11 = v21;
        v12 = v22;
        v13 = v23;
        v0 = v7.mChildHelper; // androidx.core.view.NestedScrollingChildHelper
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        result = androidx.core.view.NestedScrollingChildHelper.dispatchNestedScroll(v0, v1, v2, v3, v4, v5, v6); // boolean
        v0 = result;
        return v0;
    }

    public local.diagnostics.TombstoneReader$Node parse(byte[] p0) {
        v9 = this;
        v10 = p0;
        android.widget.FrameLayout.draw(v9, v10);
        v0 = v9.mEdgeGlowTop; // android.widget.EdgeEffect
        if (v0 == null) goto L_01cc;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v9);
        v0 = result;
        v1 = v9.mEdgeGlowTop; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v1);
        v1 = result;
        v2 = 21;
        if (v1 != null) goto L_00ea;
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v10);
        v1 = result;
        // virtual: androidx.core.widget.NestedScrollView.getWidth -> int
        result = androidx.core.widget.NestedScrollView.getWidth(v9);
        v3 = result;
        // virtual: androidx.core.widget.NestedScrollView.getHeight -> int
        result = androidx.core.widget.NestedScrollView.getHeight(v9);
        v4 = result;
        v5 = 0;
        v6 = 0;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v6, v0);
        v6 = result;
        v7 = android.os.Build$VERSION.SDK_INT; // static int
        if (v7 < v2) goto L_006a;
        // virtual: androidx.core.widget.NestedScrollView.getClipToPadding -> boolean
        result = androidx.core.widget.NestedScrollView.getClipToPadding(v9);
        v7 = result;
        if (v7 == null) goto L_0088;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingLeft -> int
        result = androidx.core.widget.NestedScrollView.getPaddingLeft(v9);
        v7 = result;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingRight -> int
        result = androidx.core.widget.NestedScrollView.getPaddingRight(v9);
        v8 = result;
        v7 += v8;
        v3 -= v7;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingLeft -> int
        result = androidx.core.widget.NestedScrollView.getPaddingLeft(v9);
        v7 = result;
        v5 += v7;
        v7 = android.os.Build$VERSION.SDK_INT; // static int
        if (v7 < v2) goto L_00ba;
        // virtual: androidx.core.widget.NestedScrollView.getClipToPadding -> boolean
        result = androidx.core.widget.NestedScrollView.getClipToPadding(v9);
        v7 = result;
        if (v7 == null) goto L_00ba;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingTop -> int
        result = androidx.core.widget.NestedScrollView.getPaddingTop(v9);
        v7 = result;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingBottom -> int
        result = androidx.core.widget.NestedScrollView.getPaddingBottom(v9);
        v8 = result;
        v7 += v8;
        v4 -= v7;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingTop -> int
        result = androidx.core.widget.NestedScrollView.getPaddingTop(v9);
        v7 = result;
        v6 += v7;
        v7 = (float) v5;
        v8 = (float) v6;
        android.graphics.Canvas.translate(v10, v7, v8);
        v7 = v9.mEdgeGlowTop; // android.widget.EdgeEffect
        android.widget.EdgeEffect.setSize(v7, v3, v4);
        v7 = v9.mEdgeGlowTop; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.draw -> boolean
        result = android.widget.EdgeEffect.draw(v7, v10);
        v7 = result;
        if (v7 == null) goto L_00e4;
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v9);
        android.graphics.Canvas.restoreToCount(v10, v1);
        v1 = v9.mEdgeGlowBottom; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v1);
        v1 = result;
        if (v1 != null) goto L_01cc;
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v10);
        v1 = result;
        // virtual: androidx.core.widget.NestedScrollView.getWidth -> int
        result = androidx.core.widget.NestedScrollView.getWidth(v9);
        v3 = result;
        // virtual: androidx.core.widget.NestedScrollView.getHeight -> int
        result = androidx.core.widget.NestedScrollView.getHeight(v9);
        v4 = result;
        v5 = 0;
        // virtual: androidx.core.widget.NestedScrollView.getScrollRange -> int
        result = androidx.core.widget.NestedScrollView.getScrollRange(v9);
        v6 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v6, v0);
        v6 = result;
        v6 += v4;
        v7 = android.os.Build$VERSION.SDK_INT; // static int
        if (v7 < v2) goto L_013a;
        // virtual: androidx.core.widget.NestedScrollView.getClipToPadding -> boolean
        result = androidx.core.widget.NestedScrollView.getClipToPadding(v9);
        v7 = result;
        if (v7 == null) goto L_0158;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingLeft -> int
        result = androidx.core.widget.NestedScrollView.getPaddingLeft(v9);
        v7 = result;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingRight -> int
        result = androidx.core.widget.NestedScrollView.getPaddingRight(v9);
        v8 = result;
        v7 += v8;
        v3 -= v7;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingLeft -> int
        result = androidx.core.widget.NestedScrollView.getPaddingLeft(v9);
        v7 = result;
        v5 += v7;
        v7 = android.os.Build$VERSION.SDK_INT; // static int
        if (v7 < v2) goto L_018a;
        // virtual: androidx.core.widget.NestedScrollView.getClipToPadding -> boolean
        result = androidx.core.widget.NestedScrollView.getClipToPadding(v9);
        v2 = result;
        if (v2 == null) goto L_018a;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingTop -> int
        result = androidx.core.widget.NestedScrollView.getPaddingTop(v9);
        v2 = result;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingBottom -> int
        result = androidx.core.widget.NestedScrollView.getPaddingBottom(v9);
        v7 = result;
        v2 += v7;
        v4 -= v2;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingBottom -> int
        result = androidx.core.widget.NestedScrollView.getPaddingBottom(v9);
        v2 = result;
        v6 -= v2;
        v2 = v5 - v3;
        v2 = (float) v2;
        v7 = (float) v6;
        android.graphics.Canvas.translate(v10, v2, v7);
        v2 = 180.0f; // 0x43340000
        v7 = (float) v3;
        v8 = 0;
        android.graphics.Canvas.rotate(v10, v2, v7, v8);
        v2 = v9.mEdgeGlowBottom; // android.widget.EdgeEffect
        android.widget.EdgeEffect.setSize(v2, v3, v4);
        v2 = v9.mEdgeGlowBottom; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.draw -> boolean
        result = android.widget.EdgeEffect.draw(v2, v10);
        v2 = result;
        if (v2 == null) goto L_01c6;
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v9);
        android.graphics.Canvas.restoreToCount(v10, v1);
        return;
    }

    public void NestedScrollView(android.app.Activity p0, android.app.Dialog p1) {
        v4 = this;
        v5 = p0;
        v0 = v4.mTempRect; // android.graphics.Rect
        android.graphics.Rect.setEmpty(v0);
        // direct: androidx.core.widget.NestedScrollView.canScroll -> boolean
        result = androidx.core.widget.NestedScrollView.canScroll(v4);
        v0 = result;
        v1 = 130;
        if (v0 != null) goto L_007a;
        // virtual: androidx.core.widget.NestedScrollView.isFocused -> boolean
        result = androidx.core.widget.NestedScrollView.isFocused(v4);
        v0 = result;
        v2 = 0;
        if (v0 == null) goto L_0078;
        // virtual: android.view.KeyEvent.getKeyCode -> int
        result = android.view.KeyEvent.getKeyCode(v5);
        v0 = result;
        v3 = 4;
        if (v0 == v3) goto L_0078;
        // virtual: androidx.core.widget.NestedScrollView.findFocus -> android.view.View
        result = androidx.core.widget.NestedScrollView.findFocus(v4);
        v0 = result;
        if (v0 != v4) goto L_004c;
        v0 = 0;
        // static: android.view.FocusFinder.getInstance -> android.view.FocusFinder
        result = android.view.FocusFinder.getInstance();
        v3 = result;
        // virtual: android.view.FocusFinder.findNextFocus -> android.view.View
        result = android.view.FocusFinder.findNextFocus(v3, v4, v0, v1);
        v3 = result;
        if (v3 == null) goto L_0074;
        if (v3 == v4) goto L_0074;
        // virtual: android.view.View.requestFocus -> boolean
        result = android.view.View.requestFocus(v3, v1);
        v1 = result;
        if (v1 == null) goto L_0074;
        v2 = 1;
        goto L_0076;
        return v2;
        return v2;
        v0 = 0;
        // virtual: android.view.KeyEvent.getAction -> int
        result = android.view.KeyEvent.getAction(v5);
        v2 = result;
        if (v2 != null) goto L_00f2;
        // virtual: android.view.KeyEvent.getKeyCode -> int
        result = android.view.KeyEvent.getKeyCode(v5);
        v2 = result;
        v3 = 33;
        switch (v2) { /* packed/sparse-switch */ }
        goto L_00f2;
        // virtual: android.view.KeyEvent.isShiftPressed -> boolean
        result = android.view.KeyEvent.isShiftPressed(v5);
        v2 = result;
        if (v2 == null) goto L_00ac;
        v1 = 33;
        // virtual: androidx.core.widget.NestedScrollView.pageScroll -> boolean
        result = androidx.core.widget.NestedScrollView.pageScroll(v4, v1);
        goto L_00f2;
        // virtual: android.view.KeyEvent.isAltPressed -> boolean
        result = android.view.KeyEvent.isAltPressed(v5);
        v2 = result;
        if (v2 != null) goto L_00ca;
        // virtual: androidx.core.widget.NestedScrollView.arrowScroll -> boolean
        result = androidx.core.widget.NestedScrollView.arrowScroll(v4, v1);
        v0 = result;
        goto L_00f2;
        // virtual: androidx.core.widget.NestedScrollView.fullScroll -> boolean
        result = androidx.core.widget.NestedScrollView.fullScroll(v4, v1);
        v0 = result;
        goto L_00f2;
        // virtual: android.view.KeyEvent.isAltPressed -> boolean
        result = android.view.KeyEvent.isAltPressed(v5);
        v1 = result;
        if (v1 != null) goto L_00ea;
        // virtual: androidx.core.widget.NestedScrollView.arrowScroll -> boolean
        result = androidx.core.widget.NestedScrollView.arrowScroll(v4, v3);
        v0 = result;
        goto L_00f2;
        // virtual: androidx.core.widget.NestedScrollView.fullScroll -> boolean
        result = androidx.core.widget.NestedScrollView.fullScroll(v4, v3);
        v0 = result;
        return v0;
        v19 = v0;
        v0 = 4063232;
        v0 = (v0 instanceof byte) ? 1 : 0;
        return v0;
        v0 = v0;
    }

    public int dp(android.app.Activity p0, int p1) {
        v13 = this;
        v14 = p0;
        // virtual: androidx.core.widget.NestedScrollView.getChildCount -> int
        result = androidx.core.widget.NestedScrollView.getChildCount(v13);
        v0 = result;
        if (v0 <= 0) goto L_0060;
        v0 = 2;
        v1 = 1;
        // virtual: androidx.core.widget.NestedScrollView.startNestedScroll -> boolean
        result = androidx.core.widget.NestedScrollView.startNestedScroll(v13, v0, v1);
        v2 = v13.mScroller; // android.widget.OverScroller
        // virtual: androidx.core.widget.NestedScrollView.getScrollX -> int
        result = androidx.core.widget.NestedScrollView.getScrollX(v13);
        v3 = result;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v13);
        v4 = result;
        v5 = 0;
        v7 = 0;
        v8 = 0;
        v9 = -0.0f; // 0x80000000
        v10 = 2147483647;
        v11 = 0;
        v12 = 0;
        v6 = v14;
        android.widget.OverScroller.fling(v2, v3, v4, v5, v6, v7, v8, v9, v10, v11, v12);
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v13);
        v0 = result;
        v13.mLastScrollerY = v0; // int
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v13);
        return;
    }

    public void NestedScrollView() {
        v8 = this;
        v9 = v14;
        v0 = 0;
        v1 = 130;
        if (v9 != v1) goto L_0016;
        v1 = 1;
        goto L_0018;
        v1 = 0;
        // virtual: androidx.core.widget.NestedScrollView.getHeight -> int
        result = androidx.core.widget.NestedScrollView.getHeight(v8);
        v2 = result;
        v3 = v8.mTempRect; // android.graphics.Rect
        v3.top = v0; // int
        v0 = v8.mTempRect; // android.graphics.Rect
        v0.bottom = v2; // int
        if (v1 == null) goto L_0086;
        // virtual: androidx.core.widget.NestedScrollView.getChildCount -> int
        result = androidx.core.widget.NestedScrollView.getChildCount(v8);
        v0 = result;
        if (v0 <= 0) goto L_0086;
        v3 = v0 + -1;
        // virtual: androidx.core.widget.NestedScrollView.getChildAt -> android.view.View
        result = androidx.core.widget.NestedScrollView.getChildAt(v8, v3);
        v3 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v3);
        v4 = result;
        v4 = (android.widget.FrameLayout$LayoutParams) v0;
        v5 = v8.mTempRect; // android.graphics.Rect
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v3);
        v6 = result;
        v7 = v4.bottomMargin; // int
        v6 += v7;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingBottom -> int
        result = androidx.core.widget.NestedScrollView.getPaddingBottom(v8);
        v7 = result;
        v6 += v7;
        v5.bottom = v6; // int
        v5 = v8.mTempRect; // android.graphics.Rect
        v6 = v5.bottom; // int
        v6 -= v2;
        v5.top = v6; // int
        v0 = v8.mTempRect; // android.graphics.Rect
        v0 = v0.top; // int
        v3 = v8.mTempRect; // android.graphics.Rect
        v3 = v3.bottom; // int
        // direct: androidx.core.widget.NestedScrollView.scrollAndFocus -> boolean
        result = androidx.core.widget.NestedScrollView.scrollAndFocus(v8, v9, v0, v3);
        v0 = result;
        return v0;
    }

    protected void finish() {
        v7 = this;
        // virtual: androidx.core.widget.NestedScrollView.getChildCount -> int
        result = androidx.core.widget.NestedScrollView.getChildCount(v7);
        v0 = result;
        if (v0 != null) goto L_0014;
        v0 = 0;
        return v0;
        v0 = 0;
        // virtual: androidx.core.widget.NestedScrollView.getChildAt -> android.view.View
        result = androidx.core.widget.NestedScrollView.getChildAt(v7, v0);
        v0 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v0);
        v1 = result;
        v1 = (android.widget.FrameLayout$LayoutParams) v0;
        // virtual: androidx.core.widget.NestedScrollView.getVerticalFadingEdgeLength -> int
        result = androidx.core.widget.NestedScrollView.getVerticalFadingEdgeLength(v7);
        v2 = result;
        // virtual: androidx.core.widget.NestedScrollView.getHeight -> int
        result = androidx.core.widget.NestedScrollView.getHeight(v7);
        v3 = result;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingBottom -> int
        result = androidx.core.widget.NestedScrollView.getPaddingBottom(v7);
        v4 = result;
        v3 -= v4;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v0);
        v4 = result;
        v5 = v1.bottomMargin; // int
        v4 += v5;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v7);
        v5 = result;
        v4 -= v5;
        v4 -= v3;
        if (v4 >= v2) goto L_006a;
        v5 = (float) v4;
        v6 = (float) v2;
        v5 /= v6;
        return v5;
        v5 = 1.0f; // 0x3f800000
        return v5;
    }

    public void start(android.content.Context p0, int p1, java.lang.String p2) {
        v2 = this;
        // virtual: androidx.core.widget.NestedScrollView.getHeight -> int
        result = androidx.core.widget.NestedScrollView.getHeight(v2);
        v0 = result;
        v0 = (float) v0;
        v1 = 0.5f; // 0x3f000000
        v0 = v0 * v1;
        v0 = (int) v0;
        return v0;
    }

    public void NestedScrollView() {
        v1 = this;
        v0 = v1.mParentHelper; // androidx.core.view.NestedScrollingParentHelper
        // virtual: androidx.core.view.NestedScrollingParentHelper.getNestedScrollAxes -> int
        result = androidx.core.view.NestedScrollingParentHelper.getNestedScrollAxes(v0);
        v0 = result;
        return v0;
    }

     android.content.pm.ApplicationInfo getApplicationInfo(java.lang.String p0) {
        v7 = this;
        v0 = 0;
        // virtual: androidx.core.widget.NestedScrollView.getChildCount -> int
        result = androidx.core.widget.NestedScrollView.getChildCount(v7);
        v1 = result;
        if (v1 <= 0) goto L_0064;
        v1 = 0;
        // virtual: androidx.core.widget.NestedScrollView.getChildAt -> android.view.View
        result = androidx.core.widget.NestedScrollView.getChildAt(v7, v1);
        v2 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v3 = result;
        v3 = (android.widget.FrameLayout$LayoutParams) v0;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v2);
        v4 = result;
        v5 = v3.topMargin; // int
        v4 += v5;
        v5 = v3.bottomMargin; // int
        v4 += v5;
        // virtual: androidx.core.widget.NestedScrollView.getHeight -> int
        result = androidx.core.widget.NestedScrollView.getHeight(v7);
        v5 = result;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingTop -> int
        result = androidx.core.widget.NestedScrollView.getPaddingTop(v7);
        v6 = result;
        v5 -= v6;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingBottom -> int
        result = androidx.core.widget.NestedScrollView.getPaddingBottom(v7);
        v6 = result;
        v5 -= v6;
        v6 = v4 - v5;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v6);
        v0 = result;
        return v0;
    }

    protected boolean hasApp() {
        v4 = this;
        // virtual: androidx.core.widget.NestedScrollView.getChildCount -> int
        result = androidx.core.widget.NestedScrollView.getChildCount(v4);
        v0 = result;
        if (v0 != null) goto L_0014;
        v0 = 0;
        return v0;
        // virtual: androidx.core.widget.NestedScrollView.getVerticalFadingEdgeLength -> int
        result = androidx.core.widget.NestedScrollView.getVerticalFadingEdgeLength(v4);
        v0 = result;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v4);
        v1 = result;
        if (v1 >= v0) goto L_0030;
        v2 = (float) v1;
        v3 = (float) v0;
        v2 /= v3;
        return v2;
        v2 = 1.0f; // 0x3f800000
        return v2;
    }

    public void i_I_V(int p0, java.lang.Object p1, int p2) {
        v1 = this;
        v0 = 0;
        // virtual: androidx.core.widget.NestedScrollView.hasNestedScrollingParent -> boolean
        result = androidx.core.widget.NestedScrollView.hasNestedScrollingParent(v1, v0);
        v0 = result;
        return v0;
    }

    public java.lang.Object i_JIIIL_L(int p0, java.lang.Object p1, long p2, int p3, int p4, int p5, java.lang.Object p6) {
        v1 = this;
        v2 = p0;
        v0 = v1.mChildHelper; // androidx.core.view.NestedScrollingChildHelper
        // virtual: androidx.core.view.NestedScrollingChildHelper.hasNestedScrollingParent -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.hasNestedScrollingParent(v0, v2);
        v0 = result;
        return v0;
    }

    public int i_LII_I(int p0, java.lang.Object p1, java.lang.Object p2, int p3, int p4) {
        v1 = this;
        v0 = v1.mFillViewport; // boolean
        return v0;
    }

    public void i_LII_V(int p0, java.lang.Object p1, java.lang.Object p2, int p3, int p4) {
        v1 = this;
        v0 = v1.mChildHelper; // androidx.core.view.NestedScrollingChildHelper
        // virtual: androidx.core.view.NestedScrollingChildHelper.isNestedScrollingEnabled -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.isNestedScrollingEnabled(v0);
        v0 = result;
        return v0;
    }

    public void i_LIL_V(int p0, java.lang.Object p1, java.lang.Object p2, int p3, java.lang.Object p4) {
        v1 = this;
        v0 = v1.mSmoothScrollingEnabled; // boolean
        return v0;
    }

    protected java.lang.Object i_LLFFF_L(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3, float p4, float p5, float p6) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingLeft -> int
        result = androidx.core.widget.NestedScrollView.getPaddingLeft(v3);
        v1 = result;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingRight -> int
        result = androidx.core.widget.NestedScrollView.getPaddingRight(v3);
        v2 = result;
        v1 += v2;
        v2 = v0.width; // int
        // static: androidx.core.widget.NestedScrollView.getChildMeasureSpec -> int
        result = androidx.core.widget.NestedScrollView.getChildMeasureSpec(v5, v1, v2);
        v1 = result;
        v2 = 0;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v2, v2);
        v2 = result;
        android.view.View.measure(v4, v1, v2);
        return;
    }

    protected void i_LLIII_V(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3, int p4, int p5, int p6) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v8 = p3;
        v9 = p4;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v5);
        v0 = result;
        v0 = (android.view.ViewGroup$MarginLayoutParams) v0;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingLeft -> int
        result = androidx.core.widget.NestedScrollView.getPaddingLeft(v4);
        v1 = result;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingRight -> int
        result = androidx.core.widget.NestedScrollView.getPaddingRight(v4);
        v2 = result;
        v1 += v2;
        v2 = v0.leftMargin; // int
        v1 += v2;
        v2 = v0.rightMargin; // int
        v1 += v2;
        v1 += v7;
        v2 = v0.width; // int
        // static: androidx.core.widget.NestedScrollView.getChildMeasureSpec -> int
        result = androidx.core.widget.NestedScrollView.getChildMeasureSpec(v6, v1, v2);
        v1 = result;
        v2 = v0.topMargin; // int
        v3 = v0.bottomMargin; // int
        v2 += v3;
        v3 = 0;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v2, v3);
        v2 = result;
        android.view.View.measure(v5, v1, v2);
        return;
    }

    public java.lang.Object i_LLLI_L(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3, java.lang.Object p4, int p5) {
        v1 = this;
        android.widget.FrameLayout.onAttachedToWindow(v1);
        v0 = 0;
        v1.mIsLaidOut = v0; // boolean
        return;
    }

    public boolean i_LLLJI_Z(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3, java.lang.Object p4, long p5, int p6) {
        v6 = this;
        v7 = p0;
        // virtual: android.view.MotionEvent.getSource -> int
        result = android.view.MotionEvent.getSource(v7);
        v0 = result;
        v0 = v0 & 2;
        if (v0 == null) goto L_008c;
        // virtual: android.view.MotionEvent.getAction -> int
        result = android.view.MotionEvent.getAction(v7);
        v0 = result;
        switch (v0) { /* packed/sparse-switch */ }
        goto L_008c;
        v0 = v6.mIsBeingDragged; // boolean
        if (v0 != null) goto L_008c;
        v0 = 9;
        // virtual: android.view.MotionEvent.getAxisValue -> float
        result = android.view.MotionEvent.getAxisValue(v7, v0);
        v0 = result;
        v1 = 0;
        v1 = cmpl-float(v0, v1);
        if (v1 == null) goto L_008c;
        // direct: androidx.core.widget.NestedScrollView.getVerticalScrollFactorCompat -> float
        result = androidx.core.widget.NestedScrollView.getVerticalScrollFactorCompat(v6);
        v1 = result;
        v1 = v1 * v0;
        v1 = (int) v1;
        // virtual: androidx.core.widget.NestedScrollView.getScrollRange -> int
        result = androidx.core.widget.NestedScrollView.getScrollRange(v6);
        v2 = result;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v6);
        v3 = result;
        v4 = v3 - v1;
        if (v4 >= 0) goto L_0070;
        v4 = 0;
        goto L_0076;
        if (v4 <= v2) goto L_0076;
        v4 = v2;
        if (v4 == v3) goto L_008c;
        // virtual: androidx.core.widget.NestedScrollView.getScrollX -> int
        result = androidx.core.widget.NestedScrollView.getScrollX(v6);
        v5 = result;
        android.widget.FrameLayout.scrollTo(v6, v5, v4);
        v5 = 1;
        return v5;
        v0 = 0;
        return v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
    }

    public void i_LLL_V(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3, java.lang.Object p4) {
        v17 = this;
        v18 = p0;
        v0 = v17;
        v1 = v18;
        result = android.view.MotionEvent.getAction(v18); // int
        v2 = result;
        v3 = 2;
        v4 = 1;
        if (v2 != v3) goto L_002a;
        v5 = v0.mIsBeingDragged; // boolean
        if (v5 == null) goto L_002a;
        return v4;
        v5 = v2 & 255;
        v6 = -1;
        v7 = 0;
        switch (v5) { /* packed/sparse-switch */ }
        goto L_01b8;
        androidx.core.widget.NestedScrollView.onSecondaryPointerUp(v17, v18);
        goto L_01b8;
        v5 = v0.mActivePointerId; // int
        if (v5 != v6) goto L_0052;
        goto L_01b8;
        // virtual: android.view.MotionEvent.findPointerIndex -> int
        result = android.view.MotionEvent.findPointerIndex(v1, v5);
        v8 = result;
        if (v8 != v6) goto L_009e;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "Invalid pointerId=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v5);
        v4 = " in onInterceptTouchEvent";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v4 = "NestedScrollView";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v4, v3);
        goto L_01b8;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v1, v8);
        v6 = result;
        v6 = (int) v6;
        v9 = v0.mLastMotionY; // int
        v9 = v6 - v9;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v9);
        v9 = result;
        v10 = v0.mTouchSlop; // int
        if (v9 <= v10) goto L_01b8;
        result = androidx.core.widget.NestedScrollView.getNestedScrollAxes(v17); // int
        v10 = result;
        v3 &= v10;
        if (v3 != null) goto L_01b8;
        v0.mIsBeingDragged = v4; // boolean
        v0.mLastMotionY = v6; // int
        androidx.core.widget.NestedScrollView.initVelocityTrackerIfNotExists(v17);
        v3 = v0.mVelocityTracker; // android.view.VelocityTracker
        android.view.VelocityTracker.addMovement(v3, v1);
        v0.mNestedYOffset = v7; // int
        result = androidx.core.widget.NestedScrollView.getParent(v17); // android.view.ViewParent
        v3 = result;
        if (v3 == null) goto L_00fc;
        android.view.ViewParent.requestDisallowInterceptTouchEvent(v3, v4);
        goto L_01b8;
        v0.mIsBeingDragged = v7; // boolean
        v0.mActivePointerId = v6; // int
        androidx.core.widget.NestedScrollView.recycleVelocityTracker(v17);
        v10 = v0.mScroller; // android.widget.OverScroller
        result = androidx.core.widget.NestedScrollView.getScrollX(v17); // int
        v11 = result;
        result = androidx.core.widget.NestedScrollView.getScrollY(v17); // int
        v12 = result;
        v13 = 0;
        v14 = 0;
        v15 = 0;
        result = androidx.core.widget.NestedScrollView.getScrollRange(v17); // int
        v16 = result;
        result = android.widget.OverScroller.springBack(v10, v11, v12, v13, v14, v15, v16); // boolean
        v3 = result;
        if (v3 == null) goto L_0140;
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v17);
        androidx.core.widget.NestedScrollView.stopNestedScroll(v0, v7);
        goto L_01b8;
        result = android.view.MotionEvent.getY(v18); // float
        v5 = result;
        v5 = (int) v5;
        result = android.view.MotionEvent.getX(v18); // float
        v6 = result;
        v6 = (int) v6;
        // direct: androidx.core.widget.NestedScrollView.inChild -> boolean
        result = androidx.core.widget.NestedScrollView.inChild(v0, v6, v5);
        v6 = result;
        if (v6 != null) goto L_0174;
        v0.mIsBeingDragged = v7; // boolean
        androidx.core.widget.NestedScrollView.recycleVelocityTracker(v17);
        goto L_01b8;
        v0.mLastMotionY = v5; // int
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v1, v7);
        v6 = result;
        v0.mActivePointerId = v6; // int
        androidx.core.widget.NestedScrollView.initOrResetVelocityTracker(v17);
        v6 = v0.mVelocityTracker; // android.view.VelocityTracker
        android.view.VelocityTracker.addMovement(v6, v1);
        v6 = v0.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.computeScrollOffset -> boolean
        result = android.widget.OverScroller.computeScrollOffset(v6);
        v6 = v0.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.isFinished -> boolean
        result = android.widget.OverScroller.isFinished(v6);
        v6 = result;
        v4 ^= v6;
        v0.mIsBeingDragged = v4; // boolean
        // virtual: androidx.core.widget.NestedScrollView.startNestedScroll -> boolean
        result = androidx.core.widget.NestedScrollView.startNestedScroll(v0, v3, v7);
        v3 = v0.mIsBeingDragged; // boolean
        return v3;
        v0 = v0;
        v0 = (long) v0;
        v0 = android.app.ActivityManager$MemoryInfo.availMem; // static long
        v0 = result;
        v0 = android.app.ActivityManager$MemoryInfo.availMem; // static long
        v0 = v3;
        v0 = v0;
    }

    protected java.lang.Object i_LLZ_L(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3, boolean p4) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        v10 = p4;
        android.widget.FrameLayout.onLayout(v5, v6, v7, v8, v9, v10);
        v0 = 0;
        v5.mIsLayoutDirty = v0; // boolean
        v1 = v5.mChildToScrollTo; // android.view.View
        if (v1 == null) goto L_0042;
        // static: androidx.core.widget.NestedScrollView.isViewDescendantOf -> boolean
        result = androidx.core.widget.NestedScrollView.isViewDescendantOf(v1, v5);
        v1 = result;
        if (v1 == null) goto L_0042;
        v1 = v5.mChildToScrollTo; // android.view.View
        androidx.core.widget.NestedScrollView.scrollToChild(v5, v1);
        v1 = 0;
        v5.mChildToScrollTo = v1; // android.view.View
        v2 = v5.mIsLaidOut; // boolean
        if (v2 != null) goto L_00e4;
        v2 = v5.mSavedState; // androidx.core.widget.NestedScrollView$SavedState
        if (v2 == null) goto L_0072;
        // virtual: androidx.core.widget.NestedScrollView.getScrollX -> int
        result = androidx.core.widget.NestedScrollView.getScrollX(v5);
        v2 = result;
        v3 = v5.mSavedState; // androidx.core.widget.NestedScrollView$SavedState
        v3 = v3.scrollPosition; // int
        androidx.core.widget.NestedScrollView.scrollTo(v5, v2, v3);
        v5.mSavedState = v1; // androidx.core.widget.NestedScrollView$SavedState
        v1 = 0;
        // virtual: androidx.core.widget.NestedScrollView.getChildCount -> int
        result = androidx.core.widget.NestedScrollView.getChildCount(v5);
        v2 = result;
        if (v2 <= 0) goto L_00aa;
        // virtual: androidx.core.widget.NestedScrollView.getChildAt -> android.view.View
        result = androidx.core.widget.NestedScrollView.getChildAt(v5, v0);
        v0 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v0);
        v2 = result;
        v2 = (android.widget.FrameLayout$LayoutParams) v0;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v0);
        v3 = result;
        v4 = v2.topMargin; // int
        v3 += v4;
        v4 = v2.bottomMargin; // int
        v1 = v3 + v4;
        v0 = v10 - v8;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingTop -> int
        result = androidx.core.widget.NestedScrollView.getPaddingTop(v5);
        v2 = result;
        v0 -= v2;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingBottom -> int
        result = androidx.core.widget.NestedScrollView.getPaddingBottom(v5);
        v2 = result;
        v0 -= v2;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v5);
        v2 = result;
        // static: androidx.core.widget.NestedScrollView.clamp -> int
        result = androidx.core.widget.NestedScrollView.clamp(v2, v0, v1);
        v3 = result;
        if (v3 == v2) goto L_00e4;
        // virtual: androidx.core.widget.NestedScrollView.getScrollX -> int
        result = androidx.core.widget.NestedScrollView.getScrollX(v5);
        v4 = result;
        androidx.core.widget.NestedScrollView.scrollTo(v5, v4, v3);
        // virtual: androidx.core.widget.NestedScrollView.getScrollX -> int
        result = androidx.core.widget.NestedScrollView.getScrollX(v5);
        v0 = result;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v5);
        v1 = result;
        androidx.core.widget.NestedScrollView.scrollTo(v5, v0, v1);
        v0 = 1;
        v5.mIsLaidOut = v0; // boolean
        return;
    }

    protected void i_LLZ_V(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3, boolean p4) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        android.widget.FrameLayout.onMeasure(v7, v8, v9);
        v0 = v7.mFillViewport; // boolean
        if (v0 != null) goto L_001c;
        return;
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v9);
        v0 = result;
        if (v0 != null) goto L_002a;
        return;
        // virtual: androidx.core.widget.NestedScrollView.getChildCount -> int
        result = androidx.core.widget.NestedScrollView.getChildCount(v7);
        v1 = result;
        if (v1 <= 0) goto L_00be;
        v1 = 0;
        // virtual: androidx.core.widget.NestedScrollView.getChildAt -> android.view.View
        result = androidx.core.widget.NestedScrollView.getChildAt(v7, v1);
        v1 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v1);
        v2 = result;
        v2 = (android.widget.FrameLayout$LayoutParams) v0;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v1);
        v3 = result;
        // virtual: androidx.core.widget.NestedScrollView.getMeasuredHeight -> int
        result = androidx.core.widget.NestedScrollView.getMeasuredHeight(v7);
        v4 = result;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingTop -> int
        result = androidx.core.widget.NestedScrollView.getPaddingTop(v7);
        v5 = result;
        v4 -= v5;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingBottom -> int
        result = androidx.core.widget.NestedScrollView.getPaddingBottom(v7);
        v5 = result;
        v4 -= v5;
        v5 = v2.topMargin; // int
        v4 -= v5;
        v5 = v2.bottomMargin; // int
        v4 -= v5;
        if (v3 >= v4) goto L_00be;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingLeft -> int
        result = androidx.core.widget.NestedScrollView.getPaddingLeft(v7);
        v5 = result;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingRight -> int
        result = androidx.core.widget.NestedScrollView.getPaddingRight(v7);
        v6 = result;
        v5 += v6;
        v6 = v2.leftMargin; // int
        v5 += v6;
        v6 = v2.rightMargin; // int
        v5 += v6;
        v6 = v2.width; // int
        // static: androidx.core.widget.NestedScrollView.getChildMeasureSpec -> int
        result = androidx.core.widget.NestedScrollView.getChildMeasureSpec(v8, v5, v6);
        v5 = result;
        v6 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v4, v6);
        v6 = result;
        android.view.View.measure(v1, v5, v6);
        return;
    }

    public java.lang.Object i_LL_L(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        if (v5 != null) goto L_0024;
        v0 = (int) v4;
        androidx.core.widget.NestedScrollView.flingWithNestedDispatch(v1, v0);
        v0 = 1;
        return v0;
        v0 = 0;
        return v0;
    }

    public void i_LL_V(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // virtual: androidx.core.widget.NestedScrollView.dispatchNestedPreFling -> boolean
        result = androidx.core.widget.NestedScrollView.dispatchNestedPreFling(v1, v3, v4);
        v0 = result;
        return v0;
    }

    public boolean i_LL_Z(int p0, java.lang.Object p1, java.lang.Object p2, java.lang.Object p3) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v5 = 0;
        v0 = v6;
        v1 = v7;
        v2 = v8;
        v3 = v9;
        v4 = v10;
        androidx.core.widget.NestedScrollView.onNestedPreScroll(v0, v1, v2, v3, v4, v5);
        return;
    }

    public java.lang.Object i_L_L(int p0, java.lang.Object p1, java.lang.Object p2) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = v19;
        v11 = v20;
        v4 = 0;
        v0 = v6;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v5 = v11;
        result = androidx.core.widget.NestedScrollView.dispatchNestedPreScroll(v0, v1, v2, v3, v4, v5); // boolean
        return;
    }

    public void i_L_V(int p0, java.lang.Object p1, java.lang.Object p2) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = v20;
        v12 = v21;
        v6 = 0;
        v0 = v7;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        androidx.core.widget.NestedScrollView.onNestedScroll(v0, v1, v2, v3, v4, v5, v6);
        return;
    }

    public boolean i_L_Z(int p0, java.lang.Object p1, java.lang.Object p2) {
        v12 = this;
        v13 = p0;
        v14 = p1;
        v15 = p2;
        v16 = v26;
        v17 = v27;
        v18 = v28;
        v0 = v17;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v12);
        v1 = result;
        v2 = 0;
        v10 = v12;
        androidx.core.widget.NestedScrollView.scrollBy(v12, v2, v0);
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v12);
        v2 = result;
        v2 -= v1;
        v11 = v0 - v2;
        v4 = 0;
        v6 = 0;
        v8 = 0;
        v3 = v12;
        v5 = v2;
        v7 = v11;
        v9 = v18;
        result = androidx.core.widget.NestedScrollView.dispatchNestedScroll(v3, v4, v5, v6, v7, v8, v9); // boolean
        return;
    }

    public float i__F(int p0, java.lang.Object p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = v11;
        v0 = 0;
        androidx.core.widget.NestedScrollView.onNestedScrollAccepted(v1, v2, v3, v4, v0);
        return;
    }

    public int i__I(int p0, java.lang.Object p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = v12;
        v5 = v13;
        v0 = v1.mParentHelper; // androidx.core.view.NestedScrollingParentHelper
        androidx.core.view.NestedScrollingParentHelper.onNestedScrollAccepted(v0, v2, v3, v4, v5);
        v0 = 2;
        // virtual: androidx.core.widget.NestedScrollView.startNestedScroll -> boolean
        result = androidx.core.widget.NestedScrollView.startNestedScroll(v1, v0, v5);
        return;
    }

    protected java.lang.Object i__L(int p0, java.lang.Object p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = v11;
        v4 = v12;
        android.widget.FrameLayout.scrollTo(v0, v1, v2);
        return;
    }

    protected void i__V(int p0, java.lang.Object p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v0 = 2;
        if (v4 != v0) goto L_0018;
        v4 = 130;
        goto L_0022;
        v0 = 1;
        if (v4 != v0) goto L_0022;
        v4 = 33;
        if (v5 != null) goto L_003a;
        // static: android.view.FocusFinder.getInstance -> android.view.FocusFinder
        result = android.view.FocusFinder.getInstance();
        v0 = result;
        v1 = 0;
        // virtual: android.view.FocusFinder.findNextFocus -> android.view.View
        result = android.view.FocusFinder.findNextFocus(v0, v3, v1, v4);
        v0 = result;
        goto L_004a;
        // static: android.view.FocusFinder.getInstance -> android.view.FocusFinder
        result = android.view.FocusFinder.getInstance();
        v0 = result;
        // virtual: android.view.FocusFinder.findNextFocusFromRect -> android.view.View
        result = android.view.FocusFinder.findNextFocusFromRect(v0, v3, v5, v4);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0054;
        return v1;
        // direct: androidx.core.widget.NestedScrollView.isOffScreen -> boolean
        result = androidx.core.widget.NestedScrollView.isOffScreen(v3, v0);
        v2 = result;
        if (v2 == null) goto L_0062;
        return v1;
        // virtual: android.view.View.requestFocus -> boolean
        result = android.view.View.requestFocus(v0, v4, v5);
        v1 = result;
        return v1;
    }

    protected boolean i__Z(int p0, java.lang.Object p1) {
        v2 = this;
        v3 = p0;
        v0 = (v3 instanceof androidx.core.widget.NestedScrollView$SavedState) ? 1 : 0;
        if (v0 != null) goto L_0018;
        android.widget.FrameLayout.onRestoreInstanceState(v2, v3);
        return;
        v0 = v3;
        v0 = (androidx.core.widget.NestedScrollView$SavedState) v0;
        // virtual: androidx.core.widget.NestedScrollView$SavedState.getSuperState -> android.os.Parcelable
        result = androidx.core.widget.NestedScrollView$SavedState.getSuperState(v0);
        v1 = result;
        android.widget.FrameLayout.onRestoreInstanceState(v2, v1);
        v2.mSavedState = v0; // androidx.core.widget.NestedScrollView$SavedState
        androidx.core.widget.NestedScrollView.requestLayout(v2);
        return;
    }

    protected void initApp(java.lang.Object p0) {
        v3 = this;
        // super: android.widget.FrameLayout.onSaveInstanceState -> android.os.Parcelable
        result = android.widget.FrameLayout.onSaveInstanceState(v3);
        v0 = result;
        v1 = new androidx.core.widget.NestedScrollView$SavedState();
        v1 = /* new androidx.core.widget.NestedScrollView$SavedState(v0); */ androidx.core.widget.NestedScrollView$SavedState.<init>(v1, v0);
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v3);
        v2 = result;
        v1.scrollPosition = v2; // int
        return v1;
    }

    protected void initApp2() {
        v6 = this;
        v7 = v15;
        v8 = v16;
        v9 = v17;
        v10 = v18;
        android.widget.FrameLayout.onScrollChanged(v6, v7, v8, v9, v10);
        v0 = v6.mOnScrollChangeListener; // androidx.core.widget.NestedScrollView$OnScrollChangeListener
        if (v0 == null) goto L_0032;
        v1 = v6;
        v2 = v7;
        v3 = v8;
        v4 = v9;
        v5 = v10;
        androidx.core.widget.NestedScrollView$OnScrollChangeListener.onScrollChange(v0, v1, v2, v3, v4, v5);
        return;
    }

    protected void loadExternalLibrary(java.lang.String p0) {
        v2 = this;
        v3 = p0;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        android.widget.FrameLayout.onSizeChanged(v2, v3, v4, v5, v6);
        // virtual: androidx.core.widget.NestedScrollView.findFocus -> android.view.View
        result = androidx.core.widget.NestedScrollView.findFocus(v2);
        v0 = result;
        if (v0 == null) goto L_0062;
        if (v2 != v0) goto L_002c;
        goto L_0062;
        v1 = 0;
        // direct: androidx.core.widget.NestedScrollView.isWithinDeltaOfScreen -> boolean
        result = androidx.core.widget.NestedScrollView.isWithinDeltaOfScreen(v2, v0, v1, v6);
        v1 = result;
        if (v1 == null) goto L_0060;
        v1 = v2.mTempRect; // android.graphics.Rect
        android.view.View.getDrawingRect(v0, v1);
        v1 = v2.mTempRect; // android.graphics.Rect
        androidx.core.widget.NestedScrollView.offsetDescendantRectToMyCoords(v2, v0, v1);
        v1 = v2.mTempRect; // android.graphics.Rect
        // virtual: androidx.core.widget.NestedScrollView.computeScrollDeltaToGetChildRectOnScreen -> int
        result = androidx.core.widget.NestedScrollView.computeScrollDeltaToGetChildRectOnScreen(v2, v1);
        v1 = result;
        androidx.core.widget.NestedScrollView.doScrollY(v2, v1);
        return;
        return;
    }

    public void loadLibrary() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = 0;
        // virtual: androidx.core.widget.NestedScrollView.onStartNestedScroll -> boolean
        result = androidx.core.widget.NestedScrollView.onStartNestedScroll(v1, v2, v3, v4, v0);
        v0 = result;
        return v0;
    }

    public void s_IIZJ_V(int p0, int p1, int p2, boolean p3, long p4) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v0 = v4 & 2;
        if (v0 == null) goto L_0020;
        v0 = 1;
        goto L_0022;
        v0 = 0;
        return v0;
    }

    public void s_ILZ_V(int p0, int p1, java.lang.Object p2, boolean p3) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        androidx.core.widget.NestedScrollView.onStopNestedScroll(v1, v2, v0);
        return;
    }

    public boolean s_IZ_Z(int p0, int p1, boolean p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mParentHelper; // androidx.core.view.NestedScrollingParentHelper
        androidx.core.view.NestedScrollingParentHelper.onStopNestedScroll(v0, v2, v3);
        androidx.core.widget.NestedScrollView.stopNestedScroll(v1, v3);
        return;
    }

    public java.lang.Object s_I_L(int p0, int p1) {
        v26 = this;
        v27 = p0;
        v10 = v26;
        v11 = v27;
        androidx.core.widget.NestedScrollView.initVelocityTrackerIfNotExists(v26);
        result = android.view.MotionEvent.obtain(v27); // android.view.MotionEvent
        v12 = result;
        result = android.view.MotionEvent.getActionMasked(v27); // int
        v13 = result;
        v14 = 0;
        if (v13 != null) goto L_0030;
        v10.mNestedYOffset = v14; // int
        v0 = v10.mNestedYOffset; // int
        v0 = (float) v0;
        v15 = 0;
        android.view.MotionEvent.offsetLocation(v12, v15, v0);
        v0 = -1;
        v9 = 1;
        switch (v13) { /* packed/sparse-switch */ }
        v2 = 1;
        goto L_0508;
        androidx.core.widget.NestedScrollView.onSecondaryPointerUp(v26, v27);
        v0 = v10.mActivePointerId; // int
        // virtual: android.view.MotionEvent.findPointerIndex -> int
        result = android.view.MotionEvent.findPointerIndex(v11, v0);
        v0 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v11, v0);
        v0 = result;
        v0 = (int) v0;
        v10.mLastMotionY = v0; // int
        v2 = 1;
        goto L_0508;
        result = android.view.MotionEvent.getActionIndex(v27); // int
        v0 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v11, v0);
        v1 = result;
        v1 = (int) v1;
        v10.mLastMotionY = v1; // int
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v11, v0);
        v1 = result;
        v10.mActivePointerId = v1; // int
        v2 = 1;
        goto L_0508;
        v1 = v10.mIsBeingDragged; // boolean
        if (v1 == null) goto L_00e4;
        result = androidx.core.widget.NestedScrollView.getChildCount(v26); // int
        v1 = result;
        if (v1 <= 0) goto L_00e4;
        v2 = v10.mScroller; // android.widget.OverScroller
        result = androidx.core.widget.NestedScrollView.getScrollX(v26); // int
        v3 = result;
        result = androidx.core.widget.NestedScrollView.getScrollY(v26); // int
        v4 = result;
        v5 = 0;
        v6 = 0;
        v7 = 0;
        result = androidx.core.widget.NestedScrollView.getScrollRange(v26); // int
        v8 = result;
        result = android.widget.OverScroller.springBack(v2, v3, v4, v5, v6, v7, v8); // boolean
        v1 = result;
        if (v1 == null) goto L_00e4;
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v26);
        v10.mActivePointerId = v0; // int
        androidx.core.widget.NestedScrollView.endDrag(v26);
        v2 = 1;
        goto L_0508;
        v1 = v10.mActivePointerId; // int
        // virtual: android.view.MotionEvent.findPointerIndex -> int
        result = android.view.MotionEvent.findPointerIndex(v11, v1);
        v8 = result;
        if (v8 != v0) goto L_014a;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "Invalid pointerId=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v10.mActivePointerId; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = " in onTouchEvent";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "NestedScrollView";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0);
        v2 = 1;
        goto L_0508;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v11, v8);
        v0 = result;
        v7 = (int) v0;
        v0 = v10.mLastMotionY; // int
        v6 = v0 - v7;
        v1 = 0;
        v3 = v10.mScrollConsumed; // int[]
        v4 = v10.mScrollOffset; // int[]
        v5 = 0;
        v0 = v26;
        v2 = v6;
        result = androidx.core.widget.NestedScrollView.dispatchNestedPreScroll(v0, v1, v2, v3, v4, v5); // boolean
        v0 = result;
        if (v0 == null) goto L_01a6;
        v0 = v10.mScrollConsumed; // int[]
        v0 = v0[v0];
        v6 -= v0;
        v0 = v10.mScrollOffset; // int[]
        v0 = v0[v0];
        v0 = (float) v0;
        android.view.MotionEvent.offsetLocation(v12, v15, v0);
        v0 = v10.mNestedYOffset; // int
        v1 = v10.mScrollOffset; // int[]
        v1 = v0[v1];
        v0 += v1;
        v10.mNestedYOffset = v0; // int
        v0 = v10.mIsBeingDragged; // boolean
        if (v0 != null) goto L_01e6;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v6);
        v0 = result;
        v1 = v10.mTouchSlop; // int
        if (v0 <= v1) goto L_01e6;
        result = androidx.core.widget.NestedScrollView.getParent(v26); // android.view.ViewParent
        v0 = result;
        if (v0 == null) goto L_01d0;
        android.view.ViewParent.requestDisallowInterceptTouchEvent(v0, v9);
        v10.mIsBeingDragged = v9; // boolean
        if (v6 <= 0) goto L_01e0;
        v1 = v10.mTouchSlop; // int
        v6 -= v1;
        goto L_01e6;
        v1 = v10.mTouchSlop; // int
        v6 += v1;
        v0 = v10.mIsBeingDragged; // boolean
        if (v0 == null) goto L_0400;
        v0 = v10.mScrollOffset; // int[]
        v0 = v0[v0];
        v0 = v7 - v0;
        v10.mLastMotionY = v0; // int
        result = androidx.core.widget.NestedScrollView.getScrollY(v26); // int
        v16 = result;
        result = androidx.core.widget.NestedScrollView.getScrollRange(v26); // int
        v5 = result;
        result = androidx.core.widget.NestedScrollView.getOverScrollMode(v26); // int
        v4 = result;
        if (v4 == null) goto L_0228;
        if (v4 != v9) goto L_0224;
        if (v5 <= 0) goto L_0224;
        goto L_0228;
        v0 = 0;
        goto L_022a;
        v0 = 1;
        v17 = v0;
        v1 = 0;
        v3 = 0;
        result = androidx.core.widget.NestedScrollView.getScrollY(v26); // int
        v18 = result;
        v19 = 0;
        v20 = 0;
        v21 = 0;
        v22 = 1;
        v0 = v26;
        v2 = v6;
        v23 = v4;
        v4 = v18;
        v18 = v5;
        v5 = v19;
        v15 = v6;
        v6 = v18;
        v24 = v7;
        v7 = v20;
        v25 = v8;
        v8 = v21;
        v9 = v22;
        result = androidx.core.widget.NestedScrollView.overScrollByCompat(v0, v1, v2, v3, v4, v5, v6, v7, v8, v9); // boolean
        v0 = result;
        if (v0 == null) goto L_029c;
        // virtual: androidx.core.widget.NestedScrollView.hasNestedScrollingParent -> boolean
        result = androidx.core.widget.NestedScrollView.hasNestedScrollingParent(v10, v14);
        v0 = result;
        if (v0 != null) goto L_029c;
        v0 = v10.mVelocityTracker; // android.view.VelocityTracker
        android.view.VelocityTracker.clear(v0);
        result = androidx.core.widget.NestedScrollView.getScrollY(v26); // int
        v0 = result;
        v7 = v0 - v16;
        v8 = v15 - v7;
        v1 = 0;
        v3 = 0;
        v5 = v10.mScrollOffset; // int[]
        v6 = 0;
        v0 = v26;
        v2 = v7;
        v4 = v8;
        result = androidx.core.widget.NestedScrollView.dispatchNestedScroll(v0, v1, v2, v3, v4, v5, v6); // boolean
        v0 = result;
        if (v0 == null) goto L_0306;
        v0 = v10.mLastMotionY; // int
        v1 = v10.mScrollOffset; // int[]
        v2 = 1;
        v3 = v0[v1];
        v0 -= v3;
        v10.mLastMotionY = v0; // int
        v0 = v0[v1];
        v0 = (float) v0;
        v1 = 0;
        android.view.MotionEvent.offsetLocation(v12, v1, v0);
        v0 = v10.mNestedYOffset; // int
        v1 = v10.mScrollOffset; // int[]
        v1 = v0[v1];
        v0 += v1;
        v10.mNestedYOffset = v0; // int
        v3 = v25;
        goto L_03fc;
        v2 = 1;
        if (v17 == null) goto L_03f4;
        androidx.core.widget.NestedScrollView.ensureGlows(v26);
        v6 = v16 + v15;
        if (v6 >= 0) goto L_0370;
        v0 = v10.mEdgeGlowTop; // android.widget.EdgeEffect
        v1 = (float) v15;
        result = androidx.core.widget.NestedScrollView.getHeight(v26); // int
        v3 = result;
        v3 = (float) v3;
        v1 /= v3;
        v3 = v25;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v11, v3);
        v4 = result;
        result = androidx.core.widget.NestedScrollView.getWidth(v26); // int
        v5 = result;
        v5 = (float) v5;
        v4 /= v5;
        androidx.core.widget.EdgeEffectCompat.onPull(v0, v1, v4);
        v0 = v10.mEdgeGlowBottom; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v0);
        v0 = result;
        if (v0 != null) goto L_036a;
        v0 = v10.mEdgeGlowBottom; // android.widget.EdgeEffect
        android.widget.EdgeEffect.onRelease(v0);
        v0 = v18;
        goto L_03c8;
        v0 = v18;
        goto L_03c8;
        v3 = v25;
        v0 = v18;
        if (v6 <= v0) goto L_03c8;
        v1 = v10.mEdgeGlowBottom; // android.widget.EdgeEffect
        v4 = (float) v15;
        result = androidx.core.widget.NestedScrollView.getHeight(v26); // int
        v5 = result;
        v5 = (float) v5;
        v4 /= v5;
        v5 = 1.0f; // 0x3f800000
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v11, v3);
        v9 = result;
        result = androidx.core.widget.NestedScrollView.getWidth(v26); // int
        v14 = result;
        v14 = (float) v14;
        v9 /= v14;
        v5 -= v9;
        androidx.core.widget.EdgeEffectCompat.onPull(v1, v4, v5);
        v1 = v10.mEdgeGlowTop; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v1);
        v1 = result;
        if (v1 != null) goto L_03c8;
        v1 = v10.mEdgeGlowTop; // android.widget.EdgeEffect
        android.widget.EdgeEffect.onRelease(v1);
        v1 = v10.mEdgeGlowTop; // android.widget.EdgeEffect
        if (v1 == null) goto L_03fc;
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v1);
        v1 = result;
        if (v1 == null) goto L_03ec;
        v1 = v10.mEdgeGlowBottom; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v1);
        v1 = result;
        if (v1 != null) goto L_03fc;
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v26);
        goto L_03fc;
        v0 = v18;
        v3 = v25;
        goto L_0508;
        v15 = v6;
        v24 = v7;
        v3 = v8;
        v2 = 1;
        goto L_0508;
        v2 = 1;
        v1 = v10.mVelocityTracker; // android.view.VelocityTracker
        v3 = 1000;
        v4 = v10.mMaximumVelocity; // int
        v4 = (float) v4;
        android.view.VelocityTracker.computeCurrentVelocity(v1, v3, v4);
        v3 = v10.mActivePointerId; // int
        // virtual: android.view.VelocityTracker.getYVelocity -> float
        result = android.view.VelocityTracker.getYVelocity(v1, v3);
        v3 = result;
        v3 = (int) v3;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v3);
        v4 = result;
        v5 = v10.mMinimumVelocity; // int
        if (v4 <= v5) goto L_044c;
        v4 = -v3;
        androidx.core.widget.NestedScrollView.flingWithNestedDispatch(v10, v4);
        goto L_0486;
        v14 = v10.mScroller; // android.widget.OverScroller
        result = androidx.core.widget.NestedScrollView.getScrollX(v26); // int
        v15 = result;
        result = androidx.core.widget.NestedScrollView.getScrollY(v26); // int
        v16 = result;
        v17 = 0;
        v18 = 0;
        v19 = 0;
        result = androidx.core.widget.NestedScrollView.getScrollRange(v26); // int
        v20 = result;
        result = android.widget.OverScroller.springBack(v14, v15, v16, v17, v18, v19, v20); // boolean
        v4 = result;
        if (v4 == null) goto L_0486;
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v26);
        v10.mActivePointerId = v0; // int
        androidx.core.widget.NestedScrollView.endDrag(v26);
        goto L_0508;
        v2 = 1;
        result = androidx.core.widget.NestedScrollView.getChildCount(v26); // int
        v0 = result;
        if (v0 != null) goto L_04a2;
        return v14;
        v0 = v10.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.isFinished -> boolean
        result = android.widget.OverScroller.isFinished(v0);
        v0 = result;
        v0 ^= v2;
        v10.mIsBeingDragged = v0; // boolean
        if (v0 == null) goto L_04ca;
        result = androidx.core.widget.NestedScrollView.getParent(v26); // android.view.ViewParent
        v0 = result;
        if (v0 == null) goto L_04ca;
        android.view.ViewParent.requestDisallowInterceptTouchEvent(v0, v2);
        v0 = v10.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.isFinished -> boolean
        result = android.widget.OverScroller.isFinished(v0);
        v0 = result;
        if (v0 != null) goto L_04e4;
        v0 = v10.mScroller; // android.widget.OverScroller
        android.widget.OverScroller.abortAnimation(v0);
        result = android.view.MotionEvent.getY(v27); // float
        v0 = result;
        v0 = (int) v0;
        v10.mLastMotionY = v0; // int
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v11, v14);
        v0 = result;
        v10.mActivePointerId = v0; // int
        v0 = 2;
        // virtual: androidx.core.widget.NestedScrollView.startNestedScroll -> boolean
        result = androidx.core.widget.NestedScrollView.startNestedScroll(v10, v0, v14);
        v0 = v10.mVelocityTracker; // android.view.VelocityTracker
        if (v0 == null) goto L_0516;
        android.view.VelocityTracker.addMovement(v0, v12);
        android.view.MotionEvent.recycle(v12);
        return v2;
        v0 = v0;
        goto L_052c;
        // op_0xe6
        v0.availMem = v0; // long
        v0 = cmpl-float(v0, v0);
        v0 = v25;
        v0 = v0;
    }

     void s_I_V(int p0, int p1) {
        v26 = this;
        v27 = p0;
        v28 = p1;
        v29 = v42;
        v30 = v43;
        v31 = v44;
        v32 = v45;
        v33 = v46;
        v34 = v47;
        v35 = v48;
        v0 = v26;
        result = androidx.core.widget.NestedScrollView.getOverScrollMode(v26); // int
        v1 = result;
        result = androidx.core.widget.NestedScrollView.computeHorizontalScrollRange(v26); // int
        v2 = result;
        result = androidx.core.widget.NestedScrollView.computeHorizontalScrollExtent(v26); // int
        v3 = result;
        v5 = 1;
        if (v2 <= v3) goto L_0050;
        v2 = 1;
        goto L_0052;
        v2 = 0;
        result = androidx.core.widget.NestedScrollView.computeVerticalScrollRange(v26); // int
        v3 = result;
        result = androidx.core.widget.NestedScrollView.computeVerticalScrollExtent(v26); // int
        v6 = result;
        if (v3 <= v6) goto L_006c;
        v3 = 1;
        goto L_006e;
        v3 = 0;
        if (v1 == null) goto L_0080;
        if (v1 != v5) goto L_007c;
        if (v2 == null) goto L_007c;
        goto L_0080;
        v6 = 0;
        goto L_0082;
        v6 = 1;
        if (v1 == null) goto L_0094;
        if (v1 != v5) goto L_0090;
        if (v3 == null) goto L_0090;
        goto L_0094;
        v7 = 0;
        goto L_0096;
        v7 = 1;
        v8 = v29 + v27;
        if (v6 != null) goto L_00a2;
        v9 = 0;
        goto L_00a6;
        v9 = v33;
        v10 = v30 + v28;
        if (v7 != null) goto L_00b2;
        v11 = 0;
        goto L_00b6;
        v11 = v34;
        v12 = -v9;
        v13 = v9 + v31;
        v14 = -v11;
        v15 = v11 + v32;
        v16 = 0;
        if (v8 <= v13) goto L_00d6;
        v8 = v13;
        v16 = 1;
        v4 = v16;
        goto L_00ea;
        if (v8 >= v12) goto L_00e6;
        v8 = v12;
        v16 = 1;
        v4 = v16;
        goto L_00ea;
        v4 = v16;
        v17 = 0;
        if (v10 <= v15) goto L_00fe;
        v10 = v15;
        v17 = 1;
        v5 = v17;
        goto L_0112;
        if (v10 >= v14) goto L_010e;
        v10 = v14;
        v17 = 1;
        v5 = v17;
        goto L_0112;
        v5 = v17;
        if (v5 == null) goto L_0154;
        v25 = v1;
        v1 = 1;
        // virtual: androidx.core.widget.NestedScrollView.hasNestedScrollingParent -> boolean
        result = androidx.core.widget.NestedScrollView.hasNestedScrollingParent(v0, v1);
        v17 = result;
        if (v17 != null) goto L_0158;
        v1 = v0.mScroller; // android.widget.OverScroller
        v20 = 0;
        v21 = 0;
        v22 = 0;
        result = androidx.core.widget.NestedScrollView.getScrollRange(v26); // int
        v23 = result;
        v17 = v1;
        v18 = v8;
        v19 = v10;
        result = android.widget.OverScroller.springBack(v17, v18, v19, v20, v21, v22, v23); // boolean
        goto L_0158;
        v25 = v1;
        androidx.core.widget.NestedScrollView.onOverScrolled(v0, v8, v10, v4, v5);
        if (v4 != null) goto L_016e;
        if (v5 == null) goto L_0168;
        goto L_016e;
        v24 = 0;
        goto L_0172;
        v24 = 1;
        return v8;
    }

    public int s_LII_I(int p0, java.lang.Object p1, int p2, int p3) {
        v8 = this;
        v9 = p0;
        v0 = 0;
        v1 = 130;
        if (v9 != v1) goto L_0016;
        v1 = 1;
        goto L_0018;
        v1 = 0;
        // virtual: androidx.core.widget.NestedScrollView.getHeight -> int
        result = androidx.core.widget.NestedScrollView.getHeight(v8);
        v2 = result;
        if (v1 == null) goto L_008e;
        v0 = v8.mTempRect; // android.graphics.Rect
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v8);
        v3 = result;
        v3 += v2;
        v0.top = v3; // int
        // virtual: androidx.core.widget.NestedScrollView.getChildCount -> int
        result = androidx.core.widget.NestedScrollView.getChildCount(v8);
        v0 = result;
        if (v0 <= 0) goto L_008c;
        v3 = v0 + -1;
        // virtual: androidx.core.widget.NestedScrollView.getChildAt -> android.view.View
        result = androidx.core.widget.NestedScrollView.getChildAt(v8, v3);
        v3 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v3);
        v4 = result;
        v4 = (android.widget.FrameLayout$LayoutParams) v0;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v3);
        v5 = result;
        v6 = v4.bottomMargin; // int
        v5 += v6;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingBottom -> int
        result = androidx.core.widget.NestedScrollView.getPaddingBottom(v8);
        v6 = result;
        v5 += v6;
        v6 = v8.mTempRect; // android.graphics.Rect
        v6 = v6.top; // int
        v6 += v2;
        if (v6 <= v5) goto L_008c;
        v6 = v8.mTempRect; // android.graphics.Rect
        v7 = v5 - v2;
        v6.top = v7; // int
        goto L_00b4;
        v3 = v8.mTempRect; // android.graphics.Rect
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v8);
        v4 = result;
        v4 -= v2;
        v3.top = v4; // int
        v3 = v8.mTempRect; // android.graphics.Rect
        v3 = v3.top; // int
        if (v3 >= 0) goto L_00b4;
        v3 = v8.mTempRect; // android.graphics.Rect
        v3.top = v0; // int
        v0 = v8.mTempRect; // android.graphics.Rect
        v3 = v0.top; // int
        v3 += v2;
        v0.bottom = v3; // int
        v0 = v8.mTempRect; // android.graphics.Rect
        v0 = v0.top; // int
        v3 = v8.mTempRect; // android.graphics.Rect
        v3 = v3.bottom; // int
        // direct: androidx.core.widget.NestedScrollView.scrollAndFocus -> boolean
        result = androidx.core.widget.NestedScrollView.scrollAndFocus(v8, v9, v0, v3);
        v0 = result;
        return v0;
    }

    public java.lang.Object s_LLZ_L(int p0, java.lang.Object p1, java.lang.Object p2, boolean p3) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mIsLayoutDirty; // boolean
        if (v0 != null) goto L_001c;
        androidx.core.widget.NestedScrollView.scrollToChild(v1, v3);
        goto L_0020;
        v1.mChildToScrollTo = v3; // android.view.View
        android.widget.FrameLayout.requestChildFocus(v1, v2, v3);
        return;
    }

    public java.lang.Object s_LL_L(int p0, java.lang.Object p1, java.lang.Object p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v4);
        v0 = result;
        // virtual: android.view.View.getScrollX -> int
        result = android.view.View.getScrollX(v4);
        v1 = result;
        v0 -= v1;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v4);
        v1 = result;
        // virtual: android.view.View.getScrollY -> int
        result = android.view.View.getScrollY(v4);
        v2 = result;
        v1 -= v2;
        android.graphics.Rect.offset(v5, v0, v1);
        // direct: androidx.core.widget.NestedScrollView.scrollToChildRect -> boolean
        result = androidx.core.widget.NestedScrollView.scrollToChildRect(v3, v5, v6);
        v0 = result;
        return v0;
    }

    public java.lang.Object s_LZ_L(int p0, java.lang.Object p1, boolean p2) {
        v0 = this;
        v1 = p0;
        if (v1 == null) goto L_0012;
        androidx.core.widget.NestedScrollView.recycleVelocityTracker(v0);
        android.widget.FrameLayout.requestDisallowInterceptTouchEvent(v0, v1);
        return;
    }

    public java.lang.Object s_L_L(int p0, java.lang.Object p1) {
        v1 = this;
        v0 = 1;
        v1.mIsLayoutDirty = v0; // boolean
        android.widget.FrameLayout.requestLayout(v1);
        return;
    }

    public java.lang.Object s__L(int p0) {
        v7 = this;
        v8 = p0;
        v9 = v15;
        // virtual: androidx.core.widget.NestedScrollView.getChildCount -> int
        result = androidx.core.widget.NestedScrollView.getChildCount(v7);
        v0 = result;
        if (v0 <= 0) goto L_00bc;
        v0 = 0;
        // virtual: androidx.core.widget.NestedScrollView.getChildAt -> android.view.View
        result = androidx.core.widget.NestedScrollView.getChildAt(v7, v0);
        v0 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v0);
        v1 = result;
        v1 = (android.widget.FrameLayout$LayoutParams) v0;
        // virtual: androidx.core.widget.NestedScrollView.getWidth -> int
        result = androidx.core.widget.NestedScrollView.getWidth(v7);
        v2 = result;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingLeft -> int
        result = androidx.core.widget.NestedScrollView.getPaddingLeft(v7);
        v3 = result;
        v2 -= v3;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingRight -> int
        result = androidx.core.widget.NestedScrollView.getPaddingRight(v7);
        v3 = result;
        v2 -= v3;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v0);
        v3 = result;
        v4 = v1.leftMargin; // int
        v3 += v4;
        v4 = v1.rightMargin; // int
        v3 += v4;
        // virtual: androidx.core.widget.NestedScrollView.getHeight -> int
        result = androidx.core.widget.NestedScrollView.getHeight(v7);
        v4 = result;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingTop -> int
        result = androidx.core.widget.NestedScrollView.getPaddingTop(v7);
        v5 = result;
        v4 -= v5;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingBottom -> int
        result = androidx.core.widget.NestedScrollView.getPaddingBottom(v7);
        v5 = result;
        v4 -= v5;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v0);
        v5 = result;
        v6 = v1.topMargin; // int
        v5 += v6;
        v6 = v1.bottomMargin; // int
        v5 += v6;
        // static: androidx.core.widget.NestedScrollView.clamp -> int
        result = androidx.core.widget.NestedScrollView.clamp(v8, v2, v3);
        v8 = result;
        // static: androidx.core.widget.NestedScrollView.clamp -> int
        result = androidx.core.widget.NestedScrollView.clamp(v9, v4, v5);
        v9 = result;
        // virtual: androidx.core.widget.NestedScrollView.getScrollX -> int
        result = androidx.core.widget.NestedScrollView.getScrollX(v7);
        v6 = result;
        if (v8 != v6) goto L_00b6;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v7);
        v6 = result;
        if (v9 == v6) goto L_00bc;
        android.widget.FrameLayout.scrollTo(v7, v8, v9);
        return;
    }

    public int getDepth() {
        v1 = this;
        v2 = v7;
        v0 = v1.mFillViewport; // boolean
        if (v2 == v0) goto L_001a;
        v1.mFillViewport = v2; // boolean
        androidx.core.widget.NestedScrollView.requestLayout(v1);
        return;
    }

    public java.lang.String getName() {
        v1 = this;
        v2 = v7;
        v0 = v1.mChildHelper; // androidx.core.view.NestedScrollingChildHelper
        androidx.core.view.NestedScrollingChildHelper.setNestedScrollingEnabled(v0, v2);
        return;
    }

    public java.lang.String getPositionDescription() {
        v0 = this;
        v1 = v6;
        v0.mOnScrollChangeListener = v1; // androidx.core.widget.NestedScrollView$OnScrollChangeListener
        return;
    }

    public boolean isEmptyElementTag() {
        v0 = this;
        v1 = v6;
        v0.mSmoothScrollingEnabled = v1; // boolean
        return;
    }

    public void require(int p0, java.lang.String p1, java.lang.String p2) {
        v1 = this;
        v0 = 1;
        return v0;
    }

    public final void setInput(java.io.InputStream p0, java.lang.String p1) {
        v11 = this;
        v12 = p0;
        v13 = p1;
        // virtual: androidx.core.widget.NestedScrollView.getChildCount -> int
        result = androidx.core.widget.NestedScrollView.getChildCount(v11);
        v0 = result;
        if (v0 != null) goto L_001a;
        return;
        // static: android.view.animation.AnimationUtils.currentAnimationTimeMillis -> long
        result = android.view.animation.AnimationUtils.currentAnimationTimeMillis();
        v0 = result;
        v2 = v11.mLastScroll; // long
        v0 -= v2;
        v2 = 250L;
        v4 = cmp-long(v0, v2);
        if (v4 <= 0) goto L_00cc;
        v2 = 0;
        // virtual: androidx.core.widget.NestedScrollView.getChildAt -> android.view.View
        result = androidx.core.widget.NestedScrollView.getChildAt(v11, v2);
        v3 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v3);
        v4 = result;
        v4 = (android.widget.FrameLayout$LayoutParams) v0;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v3);
        v5 = result;
        v6 = v4.topMargin; // int
        v5 += v6;
        v6 = v4.bottomMargin; // int
        v5 += v6;
        // virtual: androidx.core.widget.NestedScrollView.getHeight -> int
        result = androidx.core.widget.NestedScrollView.getHeight(v11);
        v6 = result;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingTop -> int
        result = androidx.core.widget.NestedScrollView.getPaddingTop(v11);
        v7 = result;
        v6 -= v7;
        // virtual: androidx.core.widget.NestedScrollView.getPaddingBottom -> int
        result = androidx.core.widget.NestedScrollView.getPaddingBottom(v11);
        v7 = result;
        v6 -= v7;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v11);
        v7 = result;
        v8 = v5 - v6;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v8);
        v8 = result;
        v9 = v7 + v13;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v9, v8);
        v9 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v9);
        v9 = result;
        v13 = v9 - v7;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v11);
        v9 = result;
        v11.mLastScrollerY = v9; // int
        v9 = v11.mScroller; // android.widget.OverScroller
        // virtual: androidx.core.widget.NestedScrollView.getScrollX -> int
        result = androidx.core.widget.NestedScrollView.getScrollX(v11);
        v10 = result;
        android.widget.OverScroller.startScroll(v9, v10, v7, v2, v13);
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v11);
        goto L_00ec;
        v2 = v11.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.isFinished -> boolean
        result = android.widget.OverScroller.isFinished(v2);
        v2 = result;
        if (v2 != null) goto L_00e6;
        v2 = v11.mScroller; // android.widget.OverScroller
        android.widget.OverScroller.abortAnimation(v2);
        androidx.core.widget.NestedScrollView.scrollBy(v11, v12, v13);
        // static: android.view.animation.AnimationUtils.currentAnimationTimeMillis -> long
        result = android.view.animation.AnimationUtils.currentAnimationTimeMillis();
        v2 = result;
        v11.mLastScroll = v2; // long
        return;
    }

    public final void NestedScrollView(java.lang.String p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        // virtual: androidx.core.widget.NestedScrollView.getScrollX -> int
        result = androidx.core.widget.NestedScrollView.getScrollX(v2);
        v0 = result;
        v0 = v3 - v0;
        // virtual: androidx.core.widget.NestedScrollView.getScrollY -> int
        result = androidx.core.widget.NestedScrollView.getScrollY(v2);
        v1 = result;
        v1 = v4 - v1;
        androidx.core.widget.NestedScrollView.smoothScrollBy(v2, v0, v1);
        return;
    }

    public java.lang.String getMessage() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        // virtual: androidx.core.widget.NestedScrollView.startNestedScroll -> boolean
        result = androidx.core.widget.NestedScrollView.startNestedScroll(v1, v2, v0);
        v0 = result;
        return v0;
    }

    public org.xmlpull.v1.XmlSerializer attribute(java.lang.String p0, java.lang.String p1, java.lang.String p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mChildHelper; // androidx.core.view.NestedScrollingChildHelper
        // virtual: androidx.core.view.NestedScrollingChildHelper.startNestedScroll -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.startNestedScroll(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public void endDocument() {
        v1 = this;
        v0 = 0;
        androidx.core.widget.NestedScrollView.stopNestedScroll(v1, v0);
        return;
    }

    public org.xmlpull.v1.XmlSerializer endTag(java.lang.String p0, java.lang.String p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mChildHelper; // androidx.core.view.NestedScrollingChildHelper
        androidx.core.view.NestedScrollingChildHelper.stopNestedScroll(v0, v2);
        return;
    }

}
