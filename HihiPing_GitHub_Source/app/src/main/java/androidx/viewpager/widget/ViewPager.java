package androidx.viewpager.widget;

// Decompiled from: Landroidx/viewpager/widget/ViewPager;
public class ViewPager extends android.view.ViewGroup {

    // --- Static Fields ---
    private static final int CLOSE_ENOUGH;
    private static final java.util.Comparator COMPARATOR;
    private static final boolean DEBUG;
    private static final int DEFAULT_GUTTER_SIZE;
    private static final int DEFAULT_OFFSCREEN_PAGES;
    private static final int DRAW_ORDER_DEFAULT;
    private static final int DRAW_ORDER_FORWARD;
    private static final int DRAW_ORDER_REVERSE;
    private static final int INVALID_POINTER;
    static final int[] LAYOUT_ATTRS;
    private static final int MAX_SETTLE_DURATION;
    private static final int MIN_DISTANCE_FOR_FLING;
    private static final int MIN_FLING_VELOCITY;
    public static final int SCROLL_STATE_DRAGGING;
    public static final int SCROLL_STATE_IDLE;
    public static final int SCROLL_STATE_SETTLING;
    private static java.lang.String TAG;
    private static final boolean USE_CACHE;
    private static final android.view.animation.Interpolator sInterpolator;
    private static final androidx.viewpager.widget.ViewPager$ViewPositionComparator sPositionComparator;

    // --- Instance Fields ---
    private int mActivePointerId;
     androidx.viewpager.widget.PagerAdapter mAdapter;
    private java.util.List mAdapterChangeListeners;
    private int mBottomPageBounds;
    private boolean mCalledSuper;
    private int mChildHeightMeasureSpec;
    private int mChildWidthMeasureSpec;
    private int mCloseEnough;
     int mCurItem;
    private int mDecorChildCount;
    private int mDefaultGutterSize;
    private int mDrawingOrder;
    private java.util.ArrayList mDrawingOrderedChildren;
    private final java.lang.Runnable mEndScrollRunnable;
    private int mExpectedAdapterCount;
    private long mFakeDragBeginTime;
    private boolean mFakeDragging;
    private boolean mFirstLayout;
    private float mFirstOffset;
    private int mFlingDistance;
    private int mGutterSize;
    private boolean mInLayout;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private androidx.viewpager.widget.ViewPager$OnPageChangeListener mInternalPageChangeListener;
    private boolean mIsBeingDragged;
    private boolean mIsScrollStarted;
    private boolean mIsUnableToDrag;
    private final java.util.ArrayList mItems;
    private float mLastMotionX;
    private float mLastMotionY;
    private float mLastOffset;
    private android.widget.EdgeEffect mLeftEdge;
    private android.graphics.drawable.Drawable mMarginDrawable;
    private int mMaximumVelocity;
    private int mMinimumVelocity;
    private boolean mNeedCalculatePageOffsets;
    private androidx.viewpager.widget.ViewPager$PagerObserver mObserver;
    private int mOffscreenPageLimit;
    private androidx.viewpager.widget.ViewPager$OnPageChangeListener mOnPageChangeListener;
    private java.util.List mOnPageChangeListeners;
    private int mPageMargin;
    private androidx.viewpager.widget.ViewPager$PageTransformer mPageTransformer;
    private int mPageTransformerLayerType;
    private boolean mPopulatePending;
    private android.os.Parcelable mRestoredAdapterState;
    private java.lang.ClassLoader mRestoredClassLoader;
    private int mRestoredCurItem;
    private android.widget.EdgeEffect mRightEdge;
    private int mScrollState;
    private android.widget.Scroller mScroller;
    private boolean mScrollingCacheEnabled;
    private final androidx.viewpager.widget.ViewPager$ItemInfo mTempItem;
    private final android.graphics.Rect mTempRect;
    private int mTopPageBounds;
    private int mTouchSlop;
    private android.view.VelocityTracker mVelocityTracker;

    static {
        v0 = "ViewPager";
        androidx.viewpager.widget.ViewPager.TAG = v0; // static java.lang.String
        v0 = 1;
        v0 = new int[v0];
        v1 = 0;
        v2 = 16842931;
        v0[v0] = v2;
        androidx.viewpager.widget.ViewPager.LAYOUT_ATTRS = v0; // static int[]
        v0 = new androidx.viewpager.widget.ViewPager$1();
        v0 = /* new androidx.viewpager.widget.ViewPager$1(); */ androidx.viewpager.widget.ViewPager$1.<init>(v0);
        androidx.viewpager.widget.ViewPager.COMPARATOR = v0; // static java.util.Comparator
        v0 = new androidx.viewpager.widget.ViewPager$2();
        v0 = /* new androidx.viewpager.widget.ViewPager$2(); */ androidx.viewpager.widget.ViewPager$2.<init>(v0);
        androidx.viewpager.widget.ViewPager.sInterpolator = v0; // static android.view.animation.Interpolator
        v0 = new androidx.viewpager.widget.ViewPager$ViewPositionComparator();
        v0 = /* new androidx.viewpager.widget.ViewPager$ViewPositionComparator(); */ androidx.viewpager.widget.ViewPager$ViewPositionComparator.<init>(v0);
        androidx.viewpager.widget.ViewPager.sPositionComparator = v0; // static androidx.viewpager.widget.ViewPager$ViewPositionComparator
        return;
    }

    public void ViewPager(android.content.Context p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new android.view.ViewGroup(v3); */ android.view.ViewGroup.<init>(v2, v3);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v2.mItems = v0; // java.util.ArrayList
        v0 = new androidx.viewpager.widget.ViewPager$ItemInfo();
        v0 = /* new androidx.viewpager.widget.ViewPager$ItemInfo(); */ androidx.viewpager.widget.ViewPager$ItemInfo.<init>(v0);
        v2.mTempItem = v0; // androidx.viewpager.widget.ViewPager$ItemInfo
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v2.mTempRect = v0; // android.graphics.Rect
        v0 = -1;
        v2.mRestoredCurItem = v0; // int
        v1 = 0;
        v2.mRestoredAdapterState = v1; // android.os.Parcelable
        v2.mRestoredClassLoader = v1; // java.lang.ClassLoader
        v1 = -8388609;
        v2.mFirstOffset = v1; // float
        v1 = 2139095039;
        v2.mLastOffset = v1; // float
        v1 = 1;
        v2.mOffscreenPageLimit = v1; // int
        v2.mActivePointerId = v0; // int
        v2.mFirstLayout = v1; // boolean
        v0 = 0;
        v2.mNeedCalculatePageOffsets = v0; // boolean
        v1 = new androidx.viewpager.widget.ViewPager$3();
        v1 = /* new androidx.viewpager.widget.ViewPager$3(v2); */ androidx.viewpager.widget.ViewPager$3.<init>(v1, v2);
        v2.mEndScrollRunnable = v1; // java.lang.Runnable
        v2.mScrollState = v0; // int
        androidx.viewpager.widget.ViewPager.initViewPager(v2);
        return;
    }

    public void ViewPager(android.content.Context p0, android.util.AttributeSet p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v2 = /* new android.view.ViewGroup(v3, v4); */ android.view.ViewGroup.<init>(v2, v3, v4);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v2.mItems = v0; // java.util.ArrayList
        v0 = new androidx.viewpager.widget.ViewPager$ItemInfo();
        v0 = /* new androidx.viewpager.widget.ViewPager$ItemInfo(); */ androidx.viewpager.widget.ViewPager$ItemInfo.<init>(v0);
        v2.mTempItem = v0; // androidx.viewpager.widget.ViewPager$ItemInfo
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v2.mTempRect = v0; // android.graphics.Rect
        v0 = -1;
        v2.mRestoredCurItem = v0; // int
        v1 = 0;
        v2.mRestoredAdapterState = v1; // android.os.Parcelable
        v2.mRestoredClassLoader = v1; // java.lang.ClassLoader
        v1 = -8388609;
        v2.mFirstOffset = v1; // float
        v1 = 2139095039;
        v2.mLastOffset = v1; // float
        v1 = 1;
        v2.mOffscreenPageLimit = v1; // int
        v2.mActivePointerId = v0; // int
        v2.mFirstLayout = v1; // boolean
        v0 = 0;
        v2.mNeedCalculatePageOffsets = v0; // boolean
        v1 = new androidx.viewpager.widget.ViewPager$3();
        v1 = /* new androidx.viewpager.widget.ViewPager$3(v2); */ androidx.viewpager.widget.ViewPager$3.<init>(v1, v2);
        v2.mEndScrollRunnable = v1; // java.lang.Runnable
        v2.mScrollState = v0; // int
        androidx.viewpager.widget.ViewPager.initViewPager(v2);
        return;
    }

    private void calculatePageOffsets(androidx.viewpager.widget.ViewPager$ItemInfo p0, int p1, androidx.viewpager.widget.ViewPager$ItemInfo p2) {
        v11 = this;
        v12 = p0;
        v13 = p1;
        v14 = p2;
        v0 = v11.mAdapter; // androidx.viewpager.widget.PagerAdapter
        // virtual: androidx.viewpager.widget.PagerAdapter.getCount -> int
        result = androidx.viewpager.widget.PagerAdapter.getCount(v0);
        v0 = result;
        // direct: androidx.viewpager.widget.ViewPager.getClientWidth -> int
        result = androidx.viewpager.widget.ViewPager.getClientWidth(v11);
        v1 = result;
        if (v1 <= 0) goto L_0034;
        v2 = v11.mPageMargin; // int
        v2 = (float) v2;
        v3 = (float) v1;
        v2 /= v3;
        goto L_0036;
        v2 = 0;
        if (v14 == null) goto L_017c;
        v3 = v14.position; // int
        v4 = v12.position; // int
        if (v3 >= v4) goto L_00e8;
        v4 = 0;
        v5 = 0;
        v6 = v14.offset; // float
        v7 = v14.widthFactor; // float
        v6 += v7;
        v6 += v2;
        v7 = v3 + 1;
        v8 = v12.position; // int
        if (v7 > v8) goto L_017c;
        v8 = v11.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v8);
        v8 = result;
        if (v4 >= v8) goto L_017c;
        v8 = v11.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v8, v4);
        v8 = result;
        v5 = v8;
        v5 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        v8 = v5.position; // int
        if (v7 <= v8) goto L_00b8;
        v8 = v11.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v8);
        v8 = result;
        v8 = v8 + -1;
        if (v4 >= v8) goto L_00b8;
        v4 = v4 + 1;
        v8 = v11.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v8, v4);
        v8 = result;
        v5 = v8;
        v5 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        goto L_0084;
        v8 = v5.position; // int
        if (v7 >= v8) goto L_00d6;
        v8 = v11.mAdapter; // androidx.viewpager.widget.PagerAdapter
        // virtual: androidx.viewpager.widget.PagerAdapter.getPageWidth -> float
        result = androidx.viewpager.widget.PagerAdapter.getPageWidth(v8, v7);
        v8 = result;
        v8 += v2;
        v6 += v8;
        v7 = v7 + 1;
        goto L_00b8;
        v5.offset = v6; // float
        v8 = v5.widthFactor; // float
        v8 += v2;
        v6 += v8;
        v7 = v7 + 1;
        goto L_005a;
        v4 = v12.position; // int
        if (v3 <= v4) goto L_017c;
        v4 = v11.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v4);
        v4 = result;
        v4 = v4 + -1;
        v5 = 0;
        v6 = v14.offset; // float
        v7 = v3 + -1;
        v8 = v12.position; // int
        if (v7 < v8) goto L_017c;
        if (v4 < 0) goto L_017c;
        v8 = v11.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v8, v4);
        v8 = result;
        v5 = v8;
        v5 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        v8 = v5.position; // int
        if (v7 >= v8) goto L_014c;
        if (v4 <= 0) goto L_014c;
        v4 = v4 + -1;
        v8 = v11.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v8, v4);
        v8 = result;
        v5 = v8;
        v5 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        goto L_0128;
        v8 = v5.position; // int
        if (v7 <= v8) goto L_016a;
        v8 = v11.mAdapter; // androidx.viewpager.widget.PagerAdapter
        // virtual: androidx.viewpager.widget.PagerAdapter.getPageWidth -> float
        result = androidx.viewpager.widget.PagerAdapter.getPageWidth(v8, v7);
        v8 = result;
        v8 += v2;
        v6 -= v8;
        v7 = v7 + -1;
        goto L_014c;
        v8 = v5.widthFactor; // float
        v8 += v2;
        v6 -= v8;
        v5.offset = v6; // float
        v7 = v7 + -1;
        goto L_010a;
        v3 = v11.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        v4 = v12.offset; // float
        v5 = v12.position; // int
        v5 = v5 + -1;
        v6 = v12.position; // int
        if (v6 != null) goto L_01a2;
        v6 = v12.offset; // float
        goto L_01a8;
        v6 = -8388609;
        v11.mFirstOffset = v6; // float
        v6 = v12.position; // int
        v7 = v0 + -1;
        v8 = 1.0f; // 0x3f800000
        if (v6 != v7) goto L_01ca;
        v6 = v12.offset; // float
        v7 = v12.widthFactor; // float
        v6 += v7;
        v6 -= v8;
        goto L_01d0;
        v6 = 2139095039;
        v11.mLastOffset = v6; // float
        v6 = v13 + -1;
        if (v6 < 0) goto L_022e;
        v7 = v11.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v7, v6);
        v7 = result;
        v7 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        v9 = v7.position; // int
        if (v5 <= v9) goto L_020c;
        v9 = v11.mAdapter; // androidx.viewpager.widget.PagerAdapter
        v10 = v5 + -1;
        // virtual: androidx.viewpager.widget.PagerAdapter.getPageWidth -> float
        result = androidx.viewpager.widget.PagerAdapter.getPageWidth(v9, v5);
        v5 = result;
        v5 += v2;
        v4 -= v5;
        v5 = v10;
        goto L_01ec;
        v9 = v7.widthFactor; // float
        v9 += v2;
        v4 -= v9;
        v7.offset = v4; // float
        v9 = v7.position; // int
        if (v9 != null) goto L_0224;
        v11.mFirstOffset = v4; // float
        v6 = v6 + -1;
        v5 = v5 + -1;
        goto L_01d8;
        v6 = v12.offset; // float
        v7 = v12.widthFactor; // float
        v6 += v7;
        v6 += v2;
        v4 = v12.position; // int
        v4 = v4 + 1;
        v5 = v13 + 1;
        if (v5 >= v3) goto L_02a8;
        v7 = v11.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v7, v5);
        v7 = result;
        v7 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        v9 = v7.position; // int
        if (v4 >= v9) goto L_027a;
        v9 = v11.mAdapter; // androidx.viewpager.widget.PagerAdapter
        v10 = v4 + 1;
        // virtual: androidx.viewpager.widget.PagerAdapter.getPageWidth -> float
        result = androidx.viewpager.widget.PagerAdapter.getPageWidth(v9, v4);
        v4 = result;
        v4 += v2;
        v6 += v4;
        v4 = v10;
        goto L_025a;
        v9 = v7.position; // int
        v10 = v0 + -1;
        if (v9 != v10) goto L_0292;
        v9 = v7.widthFactor; // float
        v9 += v6;
        v9 -= v8;
        v11.mLastOffset = v9; // float
        v7.offset = v6; // float
        v9 = v7.widthFactor; // float
        v9 += v2;
        v6 += v9;
        v5 = v5 + 1;
        v4 = v4 + 1;
        goto L_0246;
        v5 = 0;
        v11.mNeedCalculatePageOffsets = v5; // boolean
        return;
    }

    private void completeScroll(boolean p0) {
        v7 = this;
        v8 = p0;
        v0 = v7.mScrollState; // int
        v1 = 1;
        v2 = 0;
        v3 = 2;
        if (v0 != v3) goto L_001a;
        v0 = 1;
        goto L_001c;
        v0 = 0;
        if (v0 == null) goto L_0082;
        androidx.viewpager.widget.ViewPager.setScrollingCacheEnabled(v7, v2);
        v3 = v7.mScroller; // android.widget.Scroller
        // virtual: android.widget.Scroller.isFinished -> boolean
        result = android.widget.Scroller.isFinished(v3);
        v3 = result;
        v1 ^= v3;
        if (v1 == null) goto L_0082;
        v3 = v7.mScroller; // android.widget.Scroller
        android.widget.Scroller.abortAnimation(v3);
        // virtual: androidx.viewpager.widget.ViewPager.getScrollX -> int
        result = androidx.viewpager.widget.ViewPager.getScrollX(v7);
        v3 = result;
        // virtual: androidx.viewpager.widget.ViewPager.getScrollY -> int
        result = androidx.viewpager.widget.ViewPager.getScrollY(v7);
        v4 = result;
        v5 = v7.mScroller; // android.widget.Scroller
        // virtual: android.widget.Scroller.getCurrX -> int
        result = android.widget.Scroller.getCurrX(v5);
        v5 = result;
        v6 = v7.mScroller; // android.widget.Scroller
        // virtual: android.widget.Scroller.getCurrY -> int
        result = android.widget.Scroller.getCurrY(v6);
        v6 = result;
        if (v3 != v5) goto L_0072;
        if (v4 == v6) goto L_0082;
        androidx.viewpager.widget.ViewPager.scrollTo(v7, v5, v6);
        if (v5 == v3) goto L_0082;
        // direct: androidx.viewpager.widget.ViewPager.pageScrolled -> boolean
        result = androidx.viewpager.widget.ViewPager.pageScrolled(v7, v5);
        v7.mPopulatePending = v2; // boolean
        v1 = 0;
        v3 = v7.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        if (v1 >= v3) goto L_00bc;
        v3 = v7.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v1);
        v3 = result;
        v3 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        v4 = v3.scrolling; // boolean
        if (v4 == null) goto L_00b6;
        v0 = 1;
        v3.scrolling = v2; // boolean
        v1 = v1 + 1;
        goto L_0088;
        if (v0 == null) goto L_00da;
        if (v8 == null) goto L_00d0;
        v1 = v7.mEndScrollRunnable; // java.lang.Runnable
        androidx.core.view.ViewCompat.postOnAnimation(v7, v1);
        goto L_00da;
        v1 = v7.mEndScrollRunnable; // java.lang.Runnable
        java.lang.Runnable.run(v1);
        return;
    }

    private int determineTargetPage(int p0, float p1, int p2, int p3) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v9);
        v0 = result;
        v1 = v5.mFlingDistance; // int
        if (v0 <= v1) goto L_0042;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v8);
        v0 = result;
        v1 = v5.mMinimumVelocity; // int
        if (v0 <= v1) goto L_0042;
        if (v8 <= 0) goto L_003c;
        v0 = v6;
        goto L_0040;
        v0 = v6 + 1;
        goto L_0062;
        v0 = v5.mCurItem; // int
        if (v6 < v0) goto L_0052;
        v0 = 1053609165;
        goto L_0058;
        v0 = 1058642330;
        v1 = v7 + v0;
        v1 = (int) v1;
        v1 += v6;
        v0 = v1;
        v1 = v5.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v1 <= 0) goto L_00b8;
        v1 = v5.mItems; // java.util.ArrayList
        v2 = 0;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v2);
        v1 = result;
        v1 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        v2 = v5.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v3 = result;
        v3 = v3 + -1;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v3);
        v2 = result;
        v2 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        v3 = v1.position; // int
        v4 = v2.position; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v0, v4);
        v4 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v4);
        v0 = result;
        return v0;
    }

    private void dispatchOnPageScrolled(int p0, float p1, int p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v0 = v3.mOnPageChangeListener; // androidx.viewpager.widget.ViewPager$OnPageChangeListener
        if (v0 == null) goto L_001e;
        androidx.viewpager.widget.ViewPager$OnPageChangeListener.onPageScrolled(v0, v4, v5, v6);
        v0 = v3.mOnPageChangeListeners; // java.util.List
        if (v0 == null) goto L_0054;
        v1 = 0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v0 = result;
        if (v1 >= v0) goto L_0054;
        v2 = v3.mOnPageChangeListeners; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v1);
        v2 = result;
        v2 = (androidx.viewpager.widget.ViewPager$OnPageChangeListener) v0;
        if (v2 == null) goto L_004e;
        androidx.viewpager.widget.ViewPager$OnPageChangeListener.onPageScrolled(v2, v4, v5, v6);
        v1 = v1 + 1;
        goto L_0030;
        v0 = v3.mInternalPageChangeListener; // androidx.viewpager.widget.ViewPager$OnPageChangeListener
        if (v0 == null) goto L_0062;
        androidx.viewpager.widget.ViewPager$OnPageChangeListener.onPageScrolled(v0, v4, v5, v6);
        return;
    }

    private void dispatchOnPageSelected(int p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mOnPageChangeListener; // androidx.viewpager.widget.ViewPager$OnPageChangeListener
        if (v0 == null) goto L_0016;
        androidx.viewpager.widget.ViewPager$OnPageChangeListener.onPageSelected(v0, v4);
        v0 = v3.mOnPageChangeListeners; // java.util.List
        if (v0 == null) goto L_004c;
        v1 = 0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v0 = result;
        if (v1 >= v0) goto L_004c;
        v2 = v3.mOnPageChangeListeners; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v1);
        v2 = result;
        v2 = (androidx.viewpager.widget.ViewPager$OnPageChangeListener) v0;
        if (v2 == null) goto L_0046;
        androidx.viewpager.widget.ViewPager$OnPageChangeListener.onPageSelected(v2, v4);
        v1 = v1 + 1;
        goto L_0028;
        v0 = v3.mInternalPageChangeListener; // androidx.viewpager.widget.ViewPager$OnPageChangeListener
        if (v0 == null) goto L_005a;
        androidx.viewpager.widget.ViewPager$OnPageChangeListener.onPageSelected(v0, v4);
        return;
    }

    private void dispatchOnScrollStateChanged(int p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mOnPageChangeListener; // androidx.viewpager.widget.ViewPager$OnPageChangeListener
        if (v0 == null) goto L_0016;
        androidx.viewpager.widget.ViewPager$OnPageChangeListener.onPageScrollStateChanged(v0, v4);
        v0 = v3.mOnPageChangeListeners; // java.util.List
        if (v0 == null) goto L_004c;
        v1 = 0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v0 = result;
        if (v1 >= v0) goto L_004c;
        v2 = v3.mOnPageChangeListeners; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v1);
        v2 = result;
        v2 = (androidx.viewpager.widget.ViewPager$OnPageChangeListener) v0;
        if (v2 == null) goto L_0046;
        androidx.viewpager.widget.ViewPager$OnPageChangeListener.onPageScrollStateChanged(v2, v4);
        v1 = v1 + 1;
        goto L_0028;
        v0 = v3.mInternalPageChangeListener; // androidx.viewpager.widget.ViewPager$OnPageChangeListener
        if (v0 == null) goto L_005a;
        androidx.viewpager.widget.ViewPager$OnPageChangeListener.onPageScrollStateChanged(v0, v4);
        return;
    }

    private void enableLayers(boolean p0) {
        v5 = this;
        v6 = p0;
        // virtual: androidx.viewpager.widget.ViewPager.getChildCount -> int
        result = androidx.viewpager.widget.ViewPager.getChildCount(v5);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0038;
        if (v6 == null) goto L_0020;
        v2 = v5.mPageTransformerLayerType; // int
        goto L_0022;
        v2 = 0;
        // virtual: androidx.viewpager.widget.ViewPager.getChildAt -> android.view.View
        result = androidx.viewpager.widget.ViewPager.getChildAt(v5, v1);
        v3 = result;
        v4 = 0;
        android.view.View.setLayerType(v3, v2, v4);
        v1 = v1 + 1;
        goto L_0012;
        return;
    }

    private void endDrag() {
        v1 = this;
        v0 = 0;
        v1.mIsBeingDragged = v0; // boolean
        v1.mIsUnableToDrag = v0; // boolean
        v0 = v1.mVelocityTracker; // android.view.VelocityTracker
        if (v0 == null) goto L_0022;
        android.view.VelocityTracker.recycle(v0);
        v0 = 0;
        v1.mVelocityTracker = v0; // android.view.VelocityTracker
        return;
    }

    private android.graphics.Rect getChildRectInPagerCoordinates(android.graphics.Rect p0, android.view.View p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        if (v5 != null) goto L_001c;
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v5 = v0;
        if (v6 != null) goto L_002a;
        v0 = 0;
        android.graphics.Rect.set(v5, v0, v0, v0, v0);
        return v5;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v6);
        v0 = result;
        v5.left = v0; // int
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v6);
        v0 = result;
        v5.right = v0; // int
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v6);
        v0 = result;
        v5.top = v0; // int
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v6);
        v0 = result;
        v5.bottom = v0; // int
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v6);
        v0 = result;
        v1 = (v0 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v1 == null) goto L_00c6;
        if (v0 == v4) goto L_00c6;
        v1 = v0;
        v1 = (android.view.ViewGroup) v0;
        v2 = v5.left; // int
        // virtual: android.view.ViewGroup.getLeft -> int
        result = android.view.ViewGroup.getLeft(v1);
        v3 = result;
        v2 += v3;
        v5.left = v2; // int
        v2 = v5.right; // int
        // virtual: android.view.ViewGroup.getRight -> int
        result = android.view.ViewGroup.getRight(v1);
        v3 = result;
        v2 += v3;
        v5.right = v2; // int
        v2 = v5.top; // int
        // virtual: android.view.ViewGroup.getTop -> int
        result = android.view.ViewGroup.getTop(v1);
        v3 = result;
        v2 += v3;
        v5.top = v2; // int
        v2 = v5.bottom; // int
        // virtual: android.view.ViewGroup.getBottom -> int
        result = android.view.ViewGroup.getBottom(v1);
        v3 = result;
        v2 += v3;
        v5.bottom = v2; // int
        // virtual: android.view.ViewGroup.getParent -> android.view.ViewParent
        result = android.view.ViewGroup.getParent(v1);
        v0 = result;
        goto L_0062;
        return v5;
    }

    private int getClientWidth() {
        v2 = this;
        // virtual: androidx.viewpager.widget.ViewPager.getMeasuredWidth -> int
        result = androidx.viewpager.widget.ViewPager.getMeasuredWidth(v2);
        v0 = result;
        // virtual: androidx.viewpager.widget.ViewPager.getPaddingLeft -> int
        result = androidx.viewpager.widget.ViewPager.getPaddingLeft(v2);
        v1 = result;
        v0 -= v1;
        // virtual: androidx.viewpager.widget.ViewPager.getPaddingRight -> int
        result = androidx.viewpager.widget.ViewPager.getPaddingRight(v2);
        v1 = result;
        v0 -= v1;
        return v0;
    }

    private androidx.viewpager.widget.ViewPager$ItemInfo infoForCurrentScrollPosition() {
        v14 = this;
        // direct: androidx.viewpager.widget.ViewPager.getClientWidth -> int
        result = androidx.viewpager.widget.ViewPager.getClientWidth(v14);
        v0 = result;
        v1 = 0;
        if (v0 <= 0) goto L_0022;
        // virtual: androidx.viewpager.widget.ViewPager.getScrollX -> int
        result = androidx.viewpager.widget.ViewPager.getScrollX(v14);
        v2 = result;
        v2 = (float) v2;
        v3 = (float) v0;
        v2 /= v3;
        goto L_0024;
        v2 = 0;
        if (v0 <= 0) goto L_0032;
        v1 = v14.mPageMargin; // int
        v1 = (float) v1;
        v3 = (float) v0;
        v1 /= v3;
        v3 = -1;
        v4 = 0;
        v5 = 0;
        v6 = 1;
        v7 = 0;
        v8 = 0;
        v9 = v14.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v9);
        v9 = result;
        if (v8 >= v9) goto L_00ee;
        v9 = v14.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v9, v8);
        v9 = result;
        v9 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        if (v6 != null) goto L_009c;
        v10 = v9.position; // int
        v11 = v3 + 1;
        if (v10 == v11) goto L_009c;
        v9 = v14.mTempItem; // androidx.viewpager.widget.ViewPager$ItemInfo
        v10 = v4 + v5;
        v10 += v1;
        v9.offset = v10; // float
        v10 = v3 + 1;
        v9.position = v10; // int
        v10 = v14.mAdapter; // androidx.viewpager.widget.PagerAdapter
        v11 = v9.position; // int
        // virtual: androidx.viewpager.widget.PagerAdapter.getPageWidth -> float
        result = androidx.viewpager.widget.PagerAdapter.getPageWidth(v10, v11);
        v10 = result;
        v9.widthFactor = v10; // float
        v8 = v8 + -1;
        v10 = v9.offset; // float
        v11 = v10;
        v12 = v9.widthFactor; // float
        v12 += v10;
        v12 += v1;
        if (v6 != null) goto L_00ba;
        v13 = cmpl-float(v2, v11);
        if (v13 < 0) goto L_00b8;
        goto L_00ba;
        return v7;
        v13 = cmpg-float(v2, v12);
        if (v13 < 0) goto L_00ec;
        v13 = v14.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v13);
        v13 = result;
        v13 = v13 + -1;
        if (v8 != v13) goto L_00d8;
        goto L_00ec;
        v6 = 0;
        v3 = v9.position; // int
        v4 = v10;
        v5 = v9.widthFactor; // float
        v7 = v9;
        v8 = v8 + 1;
        goto L_003e;
        return v9;
        return v7;
    }

    private static boolean isDecorView(android.view.View p0) {
        v2 = p0;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v2);
        v0 = result;
        v1 = androidx.viewpager.widget.ViewPager$DecorView.class;
        // virtual: java.lang.Class.getAnnotation -> java.lang.annotation.Annotation
        result = java.lang.Class.getAnnotation(v0, v1);
        v1 = result;
        if (v1 == null) goto L_0020;
        v1 = 1;
        goto L_0022;
        v1 = 0;
        return v1;
    }

    private boolean isGutterDrag(float p0, float p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v0 = v3.mGutterSize; // int
        v0 = (float) v0;
        v1 = 0;
        v0 = cmpg-float(v4, v0);
        if (v0 >= 0) goto L_0024;
        v0 = cmpl-float(v5, v1);
        if (v0 > 0) goto L_0044;
        // virtual: androidx.viewpager.widget.ViewPager.getWidth -> int
        result = androidx.viewpager.widget.ViewPager.getWidth(v3);
        v0 = result;
        v2 = v3.mGutterSize; // int
        v0 -= v2;
        v0 = (float) v0;
        v0 = cmpl-float(v4, v0);
        if (v0 <= 0) goto L_0048;
        v0 = cmpg-float(v5, v1);
        if (v0 >= 0) goto L_0048;
        v0 = 1;
        goto L_004a;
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
        if (v1 != v2) goto L_0050;
        if (v0 != null) goto L_0028;
        v2 = 1;
        goto L_002a;
        v2 = 0;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v5, v2);
        v3 = result;
        v4.mLastMotionX = v3; // float
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v5, v2);
        v3 = result;
        v4.mActivePointerId = v3; // int
        v3 = v4.mVelocityTracker; // android.view.VelocityTracker
        if (v3 == null) goto L_0050;
        android.view.VelocityTracker.clear(v3);
        return;
    }

    private boolean pageScrolled(int p0) {
        v9 = this;
        v10 = p0;
        v0 = v9.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = "onPageScrolled did not call superclass implementation";
        v2 = 0;
        if (v0 != null) goto L_004c;
        v0 = v9.mFirstLayout; // boolean
        if (v0 == null) goto L_002a;
        return v2;
        v9.mCalledSuper = v2; // boolean
        v0 = 0;
        androidx.viewpager.widget.ViewPager.onPageScrolled(v9, v2, v0, v2);
        v0 = v9.mCalledSuper; // boolean
        if (v0 == null) goto L_0040;
        return v2;
        v0 = new java.lang.IllegalStateException();
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        // direct: androidx.viewpager.widget.ViewPager.infoForCurrentScrollPosition -> androidx.viewpager.widget.ViewPager$ItemInfo
        result = androidx.viewpager.widget.ViewPager.infoForCurrentScrollPosition(v9);
        v0 = result;
        // direct: androidx.viewpager.widget.ViewPager.getClientWidth -> int
        result = androidx.viewpager.widget.ViewPager.getClientWidth(v9);
        v3 = result;
        v4 = v9.mPageMargin; // int
        v5 = v3 + v4;
        v4 = (float) v4;
        v6 = (float) v3;
        v4 /= v6;
        v6 = v0.position; // int
        v7 = (float) v10;
        v8 = (float) v3;
        v7 /= v8;
        v8 = v0.offset; // float
        v7 -= v8;
        v8 = v0.widthFactor; // float
        v8 += v4;
        v7 /= v8;
        v8 = (float) v5;
        v8 = v8 * v7;
        v8 = (int) v8;
        v9.mCalledSuper = v2; // boolean
        androidx.viewpager.widget.ViewPager.onPageScrolled(v9, v6, v7, v8);
        v2 = v9.mCalledSuper; // boolean
        if (v2 == null) goto L_00a0;
        v1 = 1;
        return v1;
        v2 = new java.lang.IllegalStateException();
        v2 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v2, v1);
        throw v2;
    }

    private boolean performDrag(float p0) {
        v16 = this;
        v17 = p0;
        v0 = v16;
        v1 = v17;
        v2 = 0;
        v3 = v0.mLastMotionX; // float
        v3 -= v1;
        v0.mLastMotionX = v1; // float
        result = androidx.viewpager.widget.ViewPager.getScrollX(v16); // int
        v4 = result;
        v4 = (float) v4;
        v5 = v4 + v3;
        result = androidx.viewpager.widget.ViewPager.getClientWidth(v16); // int
        v6 = result;
        v7 = (float) v6;
        v8 = v0.mFirstOffset; // float
        v7 = v7 * v8;
        v8 = (float) v6;
        v9 = v0.mLastOffset; // float
        v8 = v8 * v9;
        v9 = 1;
        v10 = 1;
        v11 = v0.mItems; // java.util.ArrayList
        v12 = 0;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v11, v12);
        v11 = result;
        v11 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        v12 = v0.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v12);
        v13 = result;
        v13 = v13 + -1;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v12, v13);
        v12 = result;
        v12 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        v13 = v11.position; // int
        if (v13 == null) goto L_008c;
        v9 = 0;
        v13 = v11.offset; // float
        v14 = (float) v6;
        v7 = v13 * v14;
        v13 = v12.position; // int
        v14 = v0.mAdapter; // androidx.viewpager.widget.PagerAdapter
        // virtual: androidx.viewpager.widget.PagerAdapter.getCount -> int
        result = androidx.viewpager.widget.PagerAdapter.getCount(v14);
        v14 = result;
        v14 = v14 + -1;
        if (v13 == v14) goto L_00b0;
        v10 = 0;
        v13 = v12.offset; // float
        v14 = (float) v6;
        v8 = v13 * v14;
        v13 = cmpg-float(v5, v7);
        if (v13 >= 0) goto L_00dc;
        if (v9 == null) goto L_00d8;
        v13 = v7 - v5;
        v14 = v0.mLeftEdge; // android.widget.EdgeEffect
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v13);
        v15 = result;
        v1 = (float) v6;
        v15 /= v1;
        android.widget.EdgeEffect.onPull(v14, v15);
        v2 = 1;
        v5 = v7;
        goto L_0106;
        v1 = cmpl-float(v5, v8);
        if (v1 <= 0) goto L_0106;
        if (v10 == null) goto L_0104;
        v1 = v5 - v8;
        v13 = v0.mRightEdge; // android.widget.EdgeEffect
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v1);
        v14 = result;
        v15 = (float) v6;
        v14 /= v15;
        android.widget.EdgeEffect.onPull(v13, v14);
        v2 = 1;
        v5 = v8;
        v1 = v0.mLastMotionX; // float
        v13 = (int) v5;
        v13 = (float) v13;
        v13 = v5 - v13;
        v1 += v13;
        v0.mLastMotionX = v1; // float
        v1 = (int) v5;
        result = androidx.viewpager.widget.ViewPager.getScrollY(v16); // int
        v13 = result;
        androidx.viewpager.widget.ViewPager.scrollTo(v0, v1, v13);
        v1 = (int) v5;
        // direct: androidx.viewpager.widget.ViewPager.pageScrolled -> boolean
        result = androidx.viewpager.widget.ViewPager.pageScrolled(v0, v1);
        return v2;
    }

    private void recomputeScrollPosition(int p0, int p1, int p2, int p3) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        if (v8 <= 0) goto L_00ae;
        v0 = v6.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_00ae;
        v0 = v6.mScroller; // android.widget.Scroller
        // virtual: android.widget.Scroller.isFinished -> boolean
        result = android.widget.Scroller.isFinished(v0);
        v0 = result;
        if (v0 != null) goto L_0058;
        v0 = v6.mScroller; // android.widget.Scroller
        // virtual: androidx.viewpager.widget.ViewPager.getCurrentItem -> int
        result = androidx.viewpager.widget.ViewPager.getCurrentItem(v6);
        v1 = result;
        // direct: androidx.viewpager.widget.ViewPager.getClientWidth -> int
        result = androidx.viewpager.widget.ViewPager.getClientWidth(v6);
        v2 = result;
        v1 = v1 * v2;
        android.widget.Scroller.setFinalX(v0, v1);
        goto L_0114;
        // virtual: androidx.viewpager.widget.ViewPager.getPaddingLeft -> int
        result = androidx.viewpager.widget.ViewPager.getPaddingLeft(v6);
        v0 = result;
        v0 = v7 - v0;
        // virtual: androidx.viewpager.widget.ViewPager.getPaddingRight -> int
        result = androidx.viewpager.widget.ViewPager.getPaddingRight(v6);
        v1 = result;
        v0 -= v1;
        v0 += v9;
        // virtual: androidx.viewpager.widget.ViewPager.getPaddingLeft -> int
        result = androidx.viewpager.widget.ViewPager.getPaddingLeft(v6);
        v1 = result;
        v1 = v8 - v1;
        // virtual: androidx.viewpager.widget.ViewPager.getPaddingRight -> int
        result = androidx.viewpager.widget.ViewPager.getPaddingRight(v6);
        v2 = result;
        v1 -= v2;
        v1 += v10;
        // virtual: androidx.viewpager.widget.ViewPager.getScrollX -> int
        result = androidx.viewpager.widget.ViewPager.getScrollX(v6);
        v2 = result;
        v3 = (float) v2;
        v4 = (float) v1;
        v3 /= v4;
        v4 = (float) v0;
        v4 = v4 * v3;
        v4 = (int) v4;
        // virtual: androidx.viewpager.widget.ViewPager.getScrollY -> int
        result = androidx.viewpager.widget.ViewPager.getScrollY(v6);
        v5 = result;
        androidx.viewpager.widget.ViewPager.scrollTo(v6, v4, v5);
        goto L_0114;
        v0 = v6.mCurItem; // int
        // virtual: androidx.viewpager.widget.ViewPager.infoForPosition -> androidx.viewpager.widget.ViewPager$ItemInfo
        result = androidx.viewpager.widget.ViewPager.infoForPosition(v6, v0);
        v0 = result;
        if (v0 == null) goto L_00d0;
        v1 = v0.offset; // float
        v2 = v6.mLastOffset; // float
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v1, v2);
        v1 = result;
        goto L_00d2;
        v1 = 0;
        // virtual: androidx.viewpager.widget.ViewPager.getPaddingLeft -> int
        result = androidx.viewpager.widget.ViewPager.getPaddingLeft(v6);
        v2 = result;
        v2 = v7 - v2;
        // virtual: androidx.viewpager.widget.ViewPager.getPaddingRight -> int
        result = androidx.viewpager.widget.ViewPager.getPaddingRight(v6);
        v3 = result;
        v2 -= v3;
        v2 = (float) v2;
        v2 = v2 * v1;
        v2 = (int) v2;
        // virtual: androidx.viewpager.widget.ViewPager.getScrollX -> int
        result = androidx.viewpager.widget.ViewPager.getScrollX(v6);
        v3 = result;
        if (v2 == v3) goto L_0114;
        v3 = 0;
        androidx.viewpager.widget.ViewPager.completeScroll(v6, v3);
        // virtual: androidx.viewpager.widget.ViewPager.getScrollY -> int
        result = androidx.viewpager.widget.ViewPager.getScrollY(v6);
        v3 = result;
        androidx.viewpager.widget.ViewPager.scrollTo(v6, v2, v3);
        return;
    }

    private void removeNonDecorViews() {
        v4 = this;
        v0 = 0;
        // virtual: androidx.viewpager.widget.ViewPager.getChildCount -> int
        result = androidx.viewpager.widget.ViewPager.getChildCount(v4);
        v1 = result;
        if (v0 >= v1) goto L_003e;
        // virtual: androidx.viewpager.widget.ViewPager.getChildAt -> android.view.View
        result = androidx.viewpager.widget.ViewPager.getChildAt(v4, v0);
        v1 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v1);
        v2 = result;
        v2 = (androidx.viewpager.widget.ViewPager$LayoutParams) v0;
        v3 = v2.isDecor; // boolean
        if (v3 != null) goto L_0038;
        androidx.viewpager.widget.ViewPager.removeViewAt(v4, v0);
        v0 = v0 + -1;
        v0 = v0 + 1;
        goto L_0006;
        return;
    }

    private void requestParentDisallowInterceptTouchEvent(boolean p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.viewpager.widget.ViewPager.getParent -> android.view.ViewParent
        result = androidx.viewpager.widget.ViewPager.getParent(v1);
        v0 = result;
        if (v0 == null) goto L_001a;
        android.view.ViewParent.requestDisallowInterceptTouchEvent(v0, v2);
        return;
    }

    private boolean resetTouch() {
        v1 = this;
        v0 = -1;
        v1.mActivePointerId = v0; // int
        androidx.viewpager.widget.ViewPager.endDrag(v1);
        v0 = v1.mLeftEdge; // android.widget.EdgeEffect
        android.widget.EdgeEffect.onRelease(v0);
        v0 = v1.mRightEdge; // android.widget.EdgeEffect
        android.widget.EdgeEffect.onRelease(v0);
        v0 = v1.mLeftEdge; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v0);
        v0 = result;
        if (v0 != null) goto L_004a;
        v0 = v1.mRightEdge; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v0);
        v0 = result;
        if (v0 == null) goto L_0046;
        goto L_004a;
        v0 = 0;
        goto L_004c;
        v0 = 1;
        return v0;
    }

    private void scrollToItem(int p0, boolean p1, int p2, boolean p3) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        // virtual: androidx.viewpager.widget.ViewPager.infoForPosition -> androidx.viewpager.widget.ViewPager$ItemInfo
        result = androidx.viewpager.widget.ViewPager.infoForPosition(v7, v8);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_004e;
        // direct: androidx.viewpager.widget.ViewPager.getClientWidth -> int
        result = androidx.viewpager.widget.ViewPager.getClientWidth(v7);
        v2 = result;
        v3 = (float) v2;
        v4 = v7.mFirstOffset; // float
        v5 = v0.offset; // float
        v6 = v7.mLastOffset; // float
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v5, v6);
        v5 = result;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v4, v5);
        v4 = result;
        v3 = v3 * v4;
        v1 = (int) v3;
        v2 = 0;
        if (v9 == null) goto L_0066;
        androidx.viewpager.widget.ViewPager.smoothScrollTo(v7, v1, v2, v10);
        if (v11 == null) goto L_0082;
        androidx.viewpager.widget.ViewPager.dispatchOnPageSelected(v7, v8);
        goto L_0082;
        if (v11 == null) goto L_0070;
        androidx.viewpager.widget.ViewPager.dispatchOnPageSelected(v7, v8);
        androidx.viewpager.widget.ViewPager.completeScroll(v7, v2);
        androidx.viewpager.widget.ViewPager.scrollTo(v7, v1, v2);
        // direct: androidx.viewpager.widget.ViewPager.pageScrolled -> boolean
        result = androidx.viewpager.widget.ViewPager.pageScrolled(v7, v1);
        return;
    }

    private void setScrollingCacheEnabled(boolean p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mScrollingCacheEnabled; // boolean
        if (v0 == v2) goto L_0014;
        v1.mScrollingCacheEnabled = v2; // boolean
        return;
    }

    private void sortChildDrawingOrder() {
        v4 = this;
        v0 = v4.mDrawingOrder; // int
        if (v0 == null) goto L_005e;
        v0 = v4.mDrawingOrderedChildren; // java.util.ArrayList
        if (v0 != null) goto L_0024;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v4.mDrawingOrderedChildren = v0; // java.util.ArrayList
        goto L_002a;
        java.util.ArrayList.clear(v0);
        // virtual: androidx.viewpager.widget.ViewPager.getChildCount -> int
        result = androidx.viewpager.widget.ViewPager.getChildCount(v4);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0050;
        // virtual: androidx.viewpager.widget.ViewPager.getChildAt -> android.view.View
        result = androidx.viewpager.widget.ViewPager.getChildAt(v4, v1);
        v2 = result;
        v3 = v4.mDrawingOrderedChildren; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v3, v2);
        v1 = v1 + 1;
        goto L_0034;
        v1 = v4.mDrawingOrderedChildren; // java.util.ArrayList
        v2 = androidx.viewpager.widget.ViewPager.sPositionComparator; // static androidx.viewpager.widget.ViewPager$ViewPositionComparator
        java.util.Collections.sort(v1, v2);
        return;
    }

    public void method_36762() {
        v7 = this;
        v8 = v15;
        v9 = v16;
        v10 = v17;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v8);
        v0 = result;
        // virtual: androidx.viewpager.widget.ViewPager.getDescendantFocusability -> int
        result = androidx.viewpager.widget.ViewPager.getDescendantFocusability(v7);
        v1 = result;
        v2 = 5.510129769479473e-40f; // 0x00060000
        if (v1 == v2) goto L_006e;
        v2 = 0;
        // virtual: androidx.viewpager.widget.ViewPager.getChildCount -> int
        result = androidx.viewpager.widget.ViewPager.getChildCount(v7);
        v3 = result;
        if (v2 >= v3) goto L_006e;
        // virtual: androidx.viewpager.widget.ViewPager.getChildAt -> android.view.View
        result = androidx.viewpager.widget.ViewPager.getChildAt(v7, v2);
        v3 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v3);
        v4 = result;
        if (v4 != null) goto L_0068;
        // virtual: androidx.viewpager.widget.ViewPager.infoForChild -> androidx.viewpager.widget.ViewPager$ItemInfo
        result = androidx.viewpager.widget.ViewPager.infoForChild(v7, v3);
        v4 = result;
        if (v4 == null) goto L_0068;
        v5 = v4.position; // int
        v6 = v7.mCurItem; // int
        if (v5 != v6) goto L_0068;
        android.view.View.addFocusables(v3, v8, v9, v10);
        v2 = v2 + 1;
        goto L_002a;
        v2 = 3.6734198463196485e-40f; // 0x00040000
        if (v1 != v2) goto L_0082;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v8);
        v2 = result;
        if (v0 != v2) goto L_00be;
        // virtual: androidx.viewpager.widget.ViewPager.isFocusable -> boolean
        result = androidx.viewpager.widget.ViewPager.isFocusable(v7);
        v2 = result;
        if (v2 != null) goto L_0090;
        return;
        v2 = v10 & 1;
        v3 = 1;
        if (v2 != v3) goto L_00b4;
        // virtual: androidx.viewpager.widget.ViewPager.isInTouchMode -> boolean
        result = androidx.viewpager.widget.ViewPager.isInTouchMode(v7);
        v2 = result;
        if (v2 == null) goto L_00b4;
        // virtual: androidx.viewpager.widget.ViewPager.isFocusableInTouchMode -> boolean
        result = androidx.viewpager.widget.ViewPager.isFocusableInTouchMode(v7);
        v2 = result;
        if (v2 != null) goto L_00b4;
        return;
        if (v8 == null) goto L_00be;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v8, v7);
        return;
    }

     void method_36763() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = new androidx.viewpager.widget.ViewPager$ItemInfo();
        v0 = /* new androidx.viewpager.widget.ViewPager$ItemInfo(); */ androidx.viewpager.widget.ViewPager$ItemInfo.<init>(v0);
        v0.position = v3; // int
        v1 = v2.mAdapter; // androidx.viewpager.widget.PagerAdapter
        // virtual: androidx.viewpager.widget.PagerAdapter.instantiateItem -> java.lang.Object
        result = androidx.viewpager.widget.PagerAdapter.instantiateItem(v1, v2, v3);
        v1 = result;
        v0.object = v1; // java.lang.Object
        v1 = v2.mAdapter; // androidx.viewpager.widget.PagerAdapter
        // virtual: androidx.viewpager.widget.PagerAdapter.getPageWidth -> float
        result = androidx.viewpager.widget.PagerAdapter.getPageWidth(v1, v3);
        v1 = result;
        v0.widthFactor = v1; // float
        if (v4 < 0) goto L_005c;
        v1 = v2.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v4 < v1) goto L_0050;
        goto L_005c;
        v1 = v2.mItems; // java.util.ArrayList
        java.util.ArrayList.add(v1, v4, v0);
        goto L_0066;
        v1 = v2.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v0);
        return v0;
    }

    public void method_36764() {
        v1 = this;
        v2 = v7;
        v0 = v1.mAdapterChangeListeners; // java.util.List
        if (v0 != null) goto L_001e;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mAdapterChangeListeners = v0; // java.util.List
        v0 = v1.mAdapterChangeListeners; // java.util.List
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v2);
        return;
    }

    public void method_36765() {
        v1 = this;
        v2 = v7;
        v0 = v1.mOnPageChangeListeners; // java.util.List
        if (v0 != null) goto L_001e;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mOnPageChangeListeners = v0; // java.util.List
        v0 = v1.mOnPageChangeListeners; // java.util.List
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v2);
        return;
    }

    public void method_36766() {
        v5 = this;
        v6 = v11;
        v0 = 0;
        // virtual: androidx.viewpager.widget.ViewPager.getChildCount -> int
        result = androidx.viewpager.widget.ViewPager.getChildCount(v5);
        v1 = result;
        if (v0 >= v1) goto L_004e;
        // virtual: androidx.viewpager.widget.ViewPager.getChildAt -> android.view.View
        result = androidx.viewpager.widget.ViewPager.getChildAt(v5, v0);
        v1 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v1);
        v2 = result;
        if (v2 != null) goto L_0048;
        // virtual: androidx.viewpager.widget.ViewPager.infoForChild -> androidx.viewpager.widget.ViewPager$ItemInfo
        result = androidx.viewpager.widget.ViewPager.infoForChild(v5, v1);
        v2 = result;
        if (v2 == null) goto L_0048;
        v3 = v2.position; // int
        v4 = v5.mCurItem; // int
        if (v3 != v4) goto L_0048;
        android.view.View.addTouchables(v1, v6);
        v0 = v0 + 1;
        goto L_000a;
        return;
    }

    public void method_36767() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        // virtual: androidx.viewpager.widget.ViewPager.checkLayoutParams -> boolean
        result = androidx.viewpager.widget.ViewPager.checkLayoutParams(v3, v6);
        v0 = result;
        if (v0 != null) goto L_0024;
        // virtual: androidx.viewpager.widget.ViewPager.generateLayoutParams -> android.view.ViewGroup$LayoutParams
        result = androidx.viewpager.widget.ViewPager.generateLayoutParams(v3, v6);
        v6 = result;
        v0 = v6;
        v0 = (androidx.viewpager.widget.ViewPager$LayoutParams) v0;
        v1 = v0.isDecor; // boolean
        // static: androidx.viewpager.widget.ViewPager.isDecorView -> boolean
        result = androidx.viewpager.widget.ViewPager.isDecorView(v4);
        v2 = result;
        v1 |= v2;
        v0.isDecor = v1; // boolean
        v1 = v3.mInLayout; // boolean
        if (v1 == null) goto L_0072;
        if (v0 == null) goto L_0064;
        v1 = v0.isDecor; // boolean
        if (v1 != null) goto L_0052;
        goto L_0064;
        v1 = new java.lang.IllegalStateException();
        v2 = "Cannot add pager decor view during layout";
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
        v1 = 1;
        v0.needsMeasure = v1; // boolean
        // virtual: androidx.viewpager.widget.ViewPager.addViewInLayout -> boolean
        result = androidx.viewpager.widget.ViewPager.addViewInLayout(v3, v4, v5, v6);
        goto L_0078;
        android.view.ViewGroup.addView(v3, v4, v5, v6);
        return;
    }

    public void method_36769() {
        v5 = this;
        v6 = v11;
        // virtual: androidx.viewpager.widget.ViewPager.findFocus -> android.view.View
        result = androidx.viewpager.widget.ViewPager.findFocus(v5);
        v0 = result;
        if (v0 != v5) goto L_0018;
        v0 = 0;
        goto L_00da;
        if (v0 == null) goto L_00da;
        v1 = 0;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v2 = result;
        v3 = (v2 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v3 == null) goto L_0040;
        if (v2 != v5) goto L_0036;
        v1 = 1;
        goto L_0040;
        // interface: android.view.ViewParent.getParent -> android.view.ViewParent
        result = android.view.ViewParent.getParent(v2);
        v2 = result;
        goto L_0026;
        if (v1 != null) goto L_00da;
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v0);
        v3 = result;
        // virtual: java.lang.Class.getSimpleName -> java.lang.String
        result = java.lang.Class.getSimpleName(v3);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v3 = result;
        v4 = (v3 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v4 == null) goto L_00a0;
        v4 = " => ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v3);
        v4 = result;
        // virtual: java.lang.Class.getSimpleName -> java.lang.String
        result = java.lang.Class.getSimpleName(v4);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4);
        // interface: android.view.ViewParent.getParent -> android.view.ViewParent
        result = android.view.ViewParent.getParent(v3);
        v3 = result;
        goto L_006c;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "arrowScroll tried to find focus based on non-child current focused view ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v4 = "ViewPager";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v4, v3);
        v0 = 0;
        v1 = 0;
        // static: android.view.FocusFinder.getInstance -> android.view.FocusFinder
        result = android.view.FocusFinder.getInstance();
        v2 = result;
        // virtual: android.view.FocusFinder.findNextFocus -> android.view.View
        result = android.view.FocusFinder.findNextFocus(v2, v5, v0, v6);
        v2 = result;
        v3 = 66;
        v4 = 17;
        if (v2 == null) goto L_017c;
        if (v2 == v0) goto L_017c;
        if (v6 != v4) goto L_013c;
        v3 = v5.mTempRect; // android.graphics.Rect
        // direct: androidx.viewpager.widget.ViewPager.getChildRectInPagerCoordinates -> android.graphics.Rect
        result = androidx.viewpager.widget.ViewPager.getChildRectInPagerCoordinates(v5, v3, v2);
        v3 = result;
        v3 = v3.left; // int
        v4 = v5.mTempRect; // android.graphics.Rect
        // direct: androidx.viewpager.widget.ViewPager.getChildRectInPagerCoordinates -> android.graphics.Rect
        result = androidx.viewpager.widget.ViewPager.getChildRectInPagerCoordinates(v5, v4, v0);
        v4 = result;
        v4 = v4.left; // int
        if (v0 == null) goto L_0132;
        if (v3 < v4) goto L_0132;
        // virtual: androidx.viewpager.widget.ViewPager.pageLeft -> boolean
        result = androidx.viewpager.widget.ViewPager.pageLeft(v5);
        v1 = result;
        goto L_013a;
        // virtual: android.view.View.requestFocus -> boolean
        result = android.view.View.requestFocus(v2);
        v1 = result;
        goto L_01a4;
        if (v6 != v3) goto L_013a;
        v3 = v5.mTempRect; // android.graphics.Rect
        // direct: androidx.viewpager.widget.ViewPager.getChildRectInPagerCoordinates -> android.graphics.Rect
        result = androidx.viewpager.widget.ViewPager.getChildRectInPagerCoordinates(v5, v3, v2);
        v3 = result;
        v3 = v3.left; // int
        v4 = v5.mTempRect; // android.graphics.Rect
        // direct: androidx.viewpager.widget.ViewPager.getChildRectInPagerCoordinates -> android.graphics.Rect
        result = androidx.viewpager.widget.ViewPager.getChildRectInPagerCoordinates(v5, v4, v0);
        v4 = result;
        v4 = v4.left; // int
        if (v0 == null) goto L_0172;
        if (v3 > v4) goto L_0172;
        // virtual: androidx.viewpager.widget.ViewPager.pageRight -> boolean
        result = androidx.viewpager.widget.ViewPager.pageRight(v5);
        v1 = result;
        goto L_017a;
        // virtual: android.view.View.requestFocus -> boolean
        result = android.view.View.requestFocus(v2);
        v1 = result;
        goto L_01a4;
        if (v6 == v4) goto L_019c;
        v4 = 1;
        if (v6 != v4) goto L_0188;
        goto L_019c;
        if (v6 == v3) goto L_0192;
        v3 = 2;
        if (v6 != v3) goto L_01a4;
        // virtual: androidx.viewpager.widget.ViewPager.pageRight -> boolean
        result = androidx.viewpager.widget.ViewPager.pageRight(v5);
        v1 = result;
        goto L_01a4;
        // virtual: androidx.viewpager.widget.ViewPager.pageLeft -> boolean
        result = androidx.viewpager.widget.ViewPager.pageLeft(v5);
        v1 = result;
        if (v1 == null) goto L_01b6;
        // static: android.view.SoundEffectConstants.getContantForFocusDirection -> int
        result = android.view.SoundEffectConstants.getContantForFocusDirection(v6);
        v3 = result;
        androidx.viewpager.widget.ViewPager.playSoundEffect(v5, v3);
        return v1;
    }

    public void method_36770() {
        v12 = this;
        v0 = v12.mIsBeingDragged; // boolean
        if (v0 == null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = 1;
        v12.mFakeDragging = v0; // boolean
        androidx.viewpager.widget.ViewPager.setScrollState(v12, v0);
        v1 = 0;
        v12.mLastMotionX = v1; // float
        v12.mInitialMotionX = v1; // float
        v1 = v12.mVelocityTracker; // android.view.VelocityTracker
        if (v1 != null) goto L_003c;
        // static: android.view.VelocityTracker.obtain -> android.view.VelocityTracker
        result = android.view.VelocityTracker.obtain();
        v1 = result;
        v12.mVelocityTracker = v1; // android.view.VelocityTracker
        goto L_0042;
        android.view.VelocityTracker.clear(v1);
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v10 = result;
        v6 = 0;
        v7 = 0;
        v8 = 0;
        v9 = 0;
        v2 = v10;
        v4 = v10;
        result = android.view.MotionEvent.obtain(v2, v3, v4, v5, v6, v7, v8, v9); // android.view.MotionEvent
        v1 = result;
        v2 = v12.mVelocityTracker; // android.view.VelocityTracker
        android.view.VelocityTracker.addMovement(v2, v1);
        android.view.MotionEvent.recycle(v1);
        v12.mFakeDragBeginTime = v10; // long
        return v0;
    }

    protected void method_36772() {
        v14 = this;
        v15 = v24;
        v16 = v25;
        v17 = v26;
        v18 = v27;
        v19 = v28;
        v0 = v15;
        v1 = (v0 instanceof android.view.ViewGroup) ? 1 : 0;
        v2 = 1;
        if (v1 == null) goto L_00d0;
        v1 = v0;
        v1 = (android.view.ViewGroup) v0;
        // virtual: android.view.View.getScrollX -> int
        result = android.view.View.getScrollX(v15);
        v3 = result;
        // virtual: android.view.View.getScrollY -> int
        result = android.view.View.getScrollY(v15);
        v4 = result;
        // virtual: android.view.ViewGroup.getChildCount -> int
        result = android.view.ViewGroup.getChildCount(v1);
        v5 = result;
        v6 = v5 + -1;
        if (v6 < 0) goto L_00d0;
        // virtual: android.view.ViewGroup.getChildAt -> android.view.View
        result = android.view.ViewGroup.getChildAt(v1, v6);
        v13 = result;
        v7 = v18 + v3;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v13);
        v8 = result;
        if (v7 < v8) goto L_00ca;
        v7 = v18 + v3;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v13);
        v8 = result;
        if (v7 >= v8) goto L_00ca;
        v7 = v19 + v4;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v13);
        v8 = result;
        if (v7 < v8) goto L_00ca;
        v7 = v19 + v4;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v13);
        v8 = result;
        if (v7 >= v8) goto L_00ca;
        v9 = 1;
        v7 = v18 + v3;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v13);
        v8 = result;
        v11 = v7 - v8;
        v7 = v19 + v4;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v13);
        v8 = result;
        v12 = v7 - v8;
        v7 = v14;
        v8 = v13;
        v10 = v17;
        result = androidx.viewpager.widget.ViewPager.canScroll(v7, v8, v9, v10, v11, v12); // boolean
        v7 = result;
        if (v7 == null) goto L_00ca;
        return v2;
        v6 = v6 + -1;
        goto L_0046;
        if (v16 == null) goto L_00e8;
        v1 = v17;
        v3 = -v1;
        // virtual: android.view.View.canScrollHorizontally -> boolean
        result = android.view.View.canScrollHorizontally(v15, v3);
        v3 = result;
        if (v3 == null) goto L_00ec;
        goto L_00ee;
        v1 = v17;
        v2 = 0;
        return v2;
    }

    public void method_36773() {
        v6 = this;
        v7 = v12;
        v0 = v6.mAdapter; // androidx.viewpager.widget.PagerAdapter
        v1 = 0;
        if (v0 != null) goto L_0014;
        return v1;
        // direct: androidx.viewpager.widget.ViewPager.getClientWidth -> int
        result = androidx.viewpager.widget.ViewPager.getClientWidth(v6);
        v0 = result;
        // virtual: androidx.viewpager.widget.ViewPager.getScrollX -> int
        result = androidx.viewpager.widget.ViewPager.getScrollX(v6);
        v2 = result;
        v3 = 1;
        if (v7 >= 0) goto L_003e;
        v4 = (float) v0;
        v5 = v6.mFirstOffset; // float
        v4 = v4 * v5;
        v4 = (int) v4;
        if (v2 <= v4) goto L_003c;
        v1 = 1;
        return v1;
        if (v7 <= 0) goto L_0056;
        v4 = (float) v0;
        v5 = v6.mLastOffset; // float
        v4 = v4 * v5;
        v4 = (int) v4;
        if (v2 >= v4) goto L_0054;
        v1 = 1;
        return v1;
        return v1;
    }

    protected void method_36774() {
        v1 = this;
        v2 = v7;
        v0 = (v2 instanceof androidx.viewpager.widget.ViewPager$LayoutParams) ? 1 : 0;
        if (v0 == null) goto L_0020;
        // super: android.view.ViewGroup.checkLayoutParams -> boolean
        result = android.view.ViewGroup.checkLayoutParams(v1, v2);
        v0 = result;
        if (v0 == null) goto L_0020;
        v0 = 1;
        goto L_0022;
        v0 = 0;
        return v0;
    }

    public void method_36775() {
        v1 = this;
        v0 = v1.mOnPageChangeListeners; // java.util.List
        if (v0 == null) goto L_0012;
        java.util.List.clear(v0);
        return;
    }

    public void method_36777() {
        v5 = this;
        v0 = 1;
        v5.mIsScrollStarted = v0; // boolean
        v1 = v5.mScroller; // android.widget.Scroller
        // virtual: android.widget.Scroller.isFinished -> boolean
        result = android.widget.Scroller.isFinished(v1);
        v1 = result;
        if (v1 != null) goto L_0086;
        v1 = v5.mScroller; // android.widget.Scroller
        // virtual: android.widget.Scroller.computeScrollOffset -> boolean
        result = android.widget.Scroller.computeScrollOffset(v1);
        v1 = result;
        if (v1 == null) goto L_0086;
        // virtual: androidx.viewpager.widget.ViewPager.getScrollX -> int
        result = androidx.viewpager.widget.ViewPager.getScrollX(v5);
        v0 = result;
        // virtual: androidx.viewpager.widget.ViewPager.getScrollY -> int
        result = androidx.viewpager.widget.ViewPager.getScrollY(v5);
        v1 = result;
        v2 = v5.mScroller; // android.widget.Scroller
        // virtual: android.widget.Scroller.getCurrX -> int
        result = android.widget.Scroller.getCurrX(v2);
        v2 = result;
        v3 = v5.mScroller; // android.widget.Scroller
        // virtual: android.widget.Scroller.getCurrY -> int
        result = android.widget.Scroller.getCurrY(v3);
        v3 = result;
        if (v0 != v2) goto L_005a;
        if (v1 == v3) goto L_007e;
        androidx.viewpager.widget.ViewPager.scrollTo(v5, v2, v3);
        // direct: androidx.viewpager.widget.ViewPager.pageScrolled -> boolean
        result = androidx.viewpager.widget.ViewPager.pageScrolled(v5, v2);
        v4 = result;
        if (v4 != null) goto L_007e;
        v4 = v5.mScroller; // android.widget.Scroller
        android.widget.Scroller.abortAnimation(v4);
        v4 = 0;
        androidx.viewpager.widget.ViewPager.scrollTo(v5, v4, v3);
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v5);
        return;
        androidx.viewpager.widget.ViewPager.completeScroll(v5, v0);
        return;
    }

     void method_36778() {
        v12 = this;
        v0 = v12.mAdapter; // androidx.viewpager.widget.PagerAdapter
        // virtual: androidx.viewpager.widget.PagerAdapter.getCount -> int
        result = androidx.viewpager.widget.PagerAdapter.getCount(v0);
        v0 = result;
        v12.mExpectedAdapterCount = v0; // int
        v1 = v12.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v2 = v12.mOffscreenPageLimit; // int
        v2 = v2 * 2;
        v3 = 1;
        v2 += v3;
        v4 = 0;
        if (v1 >= v2) goto L_0046;
        v1 = v12.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v1 >= v0) goto L_0046;
        v1 = 1;
        goto L_0048;
        v1 = 0;
        v2 = v12.mCurItem; // int
        v5 = 0;
        v6 = 0;
        v7 = v12.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v7);
        v7 = result;
        if (v6 >= v7) goto L_0108;
        v7 = v12.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v7, v6);
        v7 = result;
        v7 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        v8 = v12.mAdapter; // androidx.viewpager.widget.PagerAdapter
        v9 = v7.object; // java.lang.Object
        // virtual: androidx.viewpager.widget.PagerAdapter.getItemPosition -> int
        result = androidx.viewpager.widget.PagerAdapter.getItemPosition(v8, v9);
        v8 = result;
        v9 = -1;
        if (v8 != v9) goto L_0088;
        goto L_0104;
        v9 = -2;
        if (v8 != v9) goto L_00e8;
        v9 = v12.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v9, v6);
        v6 = v6 + -1;
        if (v5 != null) goto L_00ac;
        v9 = v12.mAdapter; // androidx.viewpager.widget.PagerAdapter
        androidx.viewpager.widget.PagerAdapter.startUpdate(v9, v12);
        v5 = 1;
        v9 = v12.mAdapter; // androidx.viewpager.widget.PagerAdapter
        v10 = v7.position; // int
        v11 = v7.object; // java.lang.Object
        androidx.viewpager.widget.PagerAdapter.destroyItem(v9, v12, v10, v11);
        v1 = 1;
        v9 = v12.mCurItem; // int
        v10 = v7.position; // int
        if (v9 != v10) goto L_0104;
        v9 = v12.mCurItem; // int
        v10 = v0 + -1;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v9, v10);
        v9 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v4, v9);
        v2 = result;
        v1 = 1;
        goto L_0104;
        v9 = v7.position; // int
        if (v9 == v8) goto L_0104;
        v9 = v7.position; // int
        v10 = v12.mCurItem; // int
        if (v9 != v10) goto L_00fe;
        v2 = v8;
        v7.position = v8; // int
        v1 = 1;
        v6 += v3;
        goto L_0050;
        if (v5 == null) goto L_0116;
        v6 = v12.mAdapter; // androidx.viewpager.widget.PagerAdapter
        androidx.viewpager.widget.PagerAdapter.finishUpdate(v6, v12);
        v6 = v12.mItems; // java.util.ArrayList
        v7 = androidx.viewpager.widget.ViewPager.COMPARATOR; // static java.util.Comparator
        java.util.Collections.sort(v6, v7);
        if (v1 == null) goto L_016a;
        // virtual: androidx.viewpager.widget.ViewPager.getChildCount -> int
        result = androidx.viewpager.widget.ViewPager.getChildCount(v12);
        v6 = result;
        v7 = 0;
        if (v7 >= v6) goto L_015e;
        // virtual: androidx.viewpager.widget.ViewPager.getChildAt -> android.view.View
        result = androidx.viewpager.widget.ViewPager.getChildAt(v12, v7);
        v8 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v8);
        v9 = result;
        v9 = (androidx.viewpager.widget.ViewPager$LayoutParams) v0;
        v10 = v9.isDecor; // boolean
        if (v10 != null) goto L_0158;
        v10 = 0;
        v9.widthFactor = v10; // float
        v7 = v7 + 1;
        goto L_0132;
        androidx.viewpager.widget.ViewPager.setCurrentItemInternal(v12, v2, v4, v3);
        androidx.viewpager.widget.ViewPager.requestLayout(v12);
        return;
    }

    public void method_36780() {
        v1 = this;
        v2 = v7;
        // super: android.view.ViewGroup.dispatchKeyEvent -> boolean
        result = android.view.ViewGroup.dispatchKeyEvent(v1, v2);
        v0 = result;
        if (v0 != null) goto L_0026;
        // virtual: androidx.viewpager.widget.ViewPager.executeKeyEvent -> boolean
        result = androidx.viewpager.widget.ViewPager.executeKeyEvent(v1, v2);
        v0 = result;
        if (v0 == null) goto L_0022;
        goto L_0026;
        v0 = 0;
        goto L_0028;
        v0 = 1;
        return v0;
    }

    public void method_36784() {
        v6 = this;
        v7 = v12;
        // virtual: android.view.accessibility.AccessibilityEvent.getEventType -> int
        result = android.view.accessibility.AccessibilityEvent.getEventType(v7);
        v0 = result;
        v1 = 4096;
        if (v0 != v1) goto L_0022;
        // super: android.view.ViewGroup.dispatchPopulateAccessibilityEvent -> boolean
        result = android.view.ViewGroup.dispatchPopulateAccessibilityEvent(v6, v7);
        v0 = result;
        return v0;
        // virtual: androidx.viewpager.widget.ViewPager.getChildCount -> int
        result = androidx.viewpager.widget.ViewPager.getChildCount(v6);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0072;
        // virtual: androidx.viewpager.widget.ViewPager.getChildAt -> android.view.View
        result = androidx.viewpager.widget.ViewPager.getChildAt(v6, v1);
        v2 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v2);
        v3 = result;
        if (v3 != null) goto L_006c;
        // virtual: androidx.viewpager.widget.ViewPager.infoForChild -> androidx.viewpager.widget.ViewPager$ItemInfo
        result = androidx.viewpager.widget.ViewPager.infoForChild(v6, v2);
        v3 = result;
        if (v3 == null) goto L_006c;
        v4 = v3.position; // int
        v5 = v6.mCurItem; // int
        if (v4 != v5) goto L_006c;
        // virtual: android.view.View.dispatchPopulateAccessibilityEvent -> boolean
        result = android.view.View.dispatchPopulateAccessibilityEvent(v2, v7);
        v4 = result;
        if (v4 == null) goto L_006c;
        v4 = 1;
        return v4;
        v1 = v1 + 1;
        goto L_002c;
        v1 = 0;
        return v1;
    }

     void method_36785() {
        v2 = this;
        v3 = v8;
        v0 = 0.5f; // 0x3f000000
        v3 -= v0;
        v0 = 1055999547;
        v3 = v3 * v0;
        v0 = (double) v3;
        // static: java.lang.Math.sin -> double
        result = java.lang.Math.sin(v0, v1);
        v0 = result;
        v0 = (float) v0;
        return v0;
    }

    public void method_36786() {
        v8 = this;
        v9 = v14;
        android.view.ViewGroup.draw(v8, v9);
        v0 = 0;
        // virtual: androidx.viewpager.widget.ViewPager.getOverScrollMode -> int
        result = androidx.viewpager.widget.ViewPager.getOverScrollMode(v8);
        v1 = result;
        if (v1 == null) goto L_0050;
        v2 = 1;
        if (v1 != v2) goto L_0038;
        v3 = v8.mAdapter; // androidx.viewpager.widget.PagerAdapter
        if (v3 == null) goto L_0038;
        // virtual: androidx.viewpager.widget.PagerAdapter.getCount -> int
        result = androidx.viewpager.widget.PagerAdapter.getCount(v3);
        v3 = result;
        if (v3 <= v2) goto L_0038;
        goto L_0050;
        v2 = v8.mLeftEdge; // android.widget.EdgeEffect
        android.widget.EdgeEffect.finish(v2);
        v2 = v8.mRightEdge; // android.widget.EdgeEffect
        android.widget.EdgeEffect.finish(v2);
        goto L_015a;
        v2 = v8.mLeftEdge; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v2);
        v2 = result;
        if (v2 != null) goto L_00d2;
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v9);
        v2 = result;
        // virtual: androidx.viewpager.widget.ViewPager.getHeight -> int
        result = androidx.viewpager.widget.ViewPager.getHeight(v8);
        v3 = result;
        // virtual: androidx.viewpager.widget.ViewPager.getPaddingTop -> int
        result = androidx.viewpager.widget.ViewPager.getPaddingTop(v8);
        v4 = result;
        v3 -= v4;
        // virtual: androidx.viewpager.widget.ViewPager.getPaddingBottom -> int
        result = androidx.viewpager.widget.ViewPager.getPaddingBottom(v8);
        v4 = result;
        v3 -= v4;
        // virtual: androidx.viewpager.widget.ViewPager.getWidth -> int
        result = androidx.viewpager.widget.ViewPager.getWidth(v8);
        v4 = result;
        v5 = 270.0f; // 0x43870000
        android.graphics.Canvas.rotate(v9, v5);
        v5 = -v3;
        // virtual: androidx.viewpager.widget.ViewPager.getPaddingTop -> int
        result = androidx.viewpager.widget.ViewPager.getPaddingTop(v8);
        v6 = result;
        v5 += v6;
        v5 = (float) v5;
        v6 = v8.mFirstOffset; // float
        v7 = (float) v4;
        v6 = v6 * v7;
        android.graphics.Canvas.translate(v9, v5, v6);
        v5 = v8.mLeftEdge; // android.widget.EdgeEffect
        android.widget.EdgeEffect.setSize(v5, v3, v4);
        v5 = v8.mLeftEdge; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.draw -> boolean
        result = android.widget.EdgeEffect.draw(v5, v9);
        v5 = result;
        v0 |= v5;
        android.graphics.Canvas.restoreToCount(v9, v2);
        v2 = v8.mRightEdge; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v2);
        v2 = result;
        if (v2 != null) goto L_015a;
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v9);
        v2 = result;
        // virtual: androidx.viewpager.widget.ViewPager.getWidth -> int
        result = androidx.viewpager.widget.ViewPager.getWidth(v8);
        v3 = result;
        // virtual: androidx.viewpager.widget.ViewPager.getHeight -> int
        result = androidx.viewpager.widget.ViewPager.getHeight(v8);
        v4 = result;
        // virtual: androidx.viewpager.widget.ViewPager.getPaddingTop -> int
        result = androidx.viewpager.widget.ViewPager.getPaddingTop(v8);
        v5 = result;
        v4 -= v5;
        // virtual: androidx.viewpager.widget.ViewPager.getPaddingBottom -> int
        result = androidx.viewpager.widget.ViewPager.getPaddingBottom(v8);
        v5 = result;
        v4 -= v5;
        v5 = 90.0f; // 0x42b40000
        android.graphics.Canvas.rotate(v9, v5);
        // virtual: androidx.viewpager.widget.ViewPager.getPaddingTop -> int
        result = androidx.viewpager.widget.ViewPager.getPaddingTop(v8);
        v5 = result;
        v5 = -v5;
        v5 = (float) v5;
        v6 = v8.mLastOffset; // float
        v7 = 1.0f; // 0x3f800000
        v6 += v7;
        v6 = -v6;
        v7 = (float) v3;
        v6 = v6 * v7;
        android.graphics.Canvas.translate(v9, v5, v6);
        v5 = v8.mRightEdge; // android.widget.EdgeEffect
        android.widget.EdgeEffect.setSize(v5, v4, v3);
        v5 = v8.mRightEdge; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.draw -> boolean
        result = android.widget.EdgeEffect.draw(v5, v9);
        v5 = result;
        v0 |= v5;
        android.graphics.Canvas.restoreToCount(v9, v2);
        if (v0 == null) goto L_0164;
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v8);
        return;
    }

    protected void method_36787() {
        v2 = this;
        android.view.ViewGroup.drawableStateChanged(v2);
        v0 = v2.mMarginDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_002c;
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v0);
        v1 = result;
        if (v1 == null) goto L_002c;
        // virtual: androidx.viewpager.widget.ViewPager.getDrawableState -> int[]
        result = androidx.viewpager.widget.ViewPager.getDrawableState(v2);
        v1 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v1);
        return;
    }

    public void method_36790() {
        v10 = this;
        v0 = v10.mFakeDragging; // boolean
        if (v0 == null) goto L_0092;
        v0 = v10.mAdapter; // androidx.viewpager.widget.PagerAdapter
        if (v0 == null) goto L_0084;
        v0 = v10.mVelocityTracker; // android.view.VelocityTracker
        v1 = 1000;
        v2 = v10.mMaximumVelocity; // int
        v2 = (float) v2;
        android.view.VelocityTracker.computeCurrentVelocity(v0, v1, v2);
        v1 = v10.mActivePointerId; // int
        // virtual: android.view.VelocityTracker.getXVelocity -> float
        result = android.view.VelocityTracker.getXVelocity(v0, v1);
        v1 = result;
        v1 = (int) v1;
        v2 = 1;
        v10.mPopulatePending = v2; // boolean
        // direct: androidx.viewpager.widget.ViewPager.getClientWidth -> int
        result = androidx.viewpager.widget.ViewPager.getClientWidth(v10);
        v3 = result;
        // virtual: androidx.viewpager.widget.ViewPager.getScrollX -> int
        result = androidx.viewpager.widget.ViewPager.getScrollX(v10);
        v4 = result;
        // direct: androidx.viewpager.widget.ViewPager.infoForCurrentScrollPosition -> androidx.viewpager.widget.ViewPager$ItemInfo
        result = androidx.viewpager.widget.ViewPager.infoForCurrentScrollPosition(v10);
        v5 = result;
        v6 = v5.position; // int
        v7 = (float) v4;
        v8 = (float) v3;
        v7 /= v8;
        v8 = v5.offset; // float
        v7 -= v8;
        v8 = v5.widthFactor; // float
        v7 /= v8;
        v8 = v10.mLastMotionX; // float
        v9 = v10.mInitialMotionX; // float
        v8 -= v9;
        v8 = (int) v8;
        // direct: androidx.viewpager.widget.ViewPager.determineTargetPage -> int
        result = androidx.viewpager.widget.ViewPager.determineTargetPage(v10, v6, v7, v1, v8);
        v9 = result;
        androidx.viewpager.widget.ViewPager.setCurrentItemInternal(v10, v9, v2, v2, v1);
        androidx.viewpager.widget.ViewPager.endDrag(v10);
        v0 = 0;
        v10.mFakeDragging = v0; // boolean
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "No fake drag in progress. Call beginFakeDrag first.";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_36791() {
        v3 = this;
        v4 = v9;
        v0 = 0;
        // virtual: android.view.KeyEvent.getAction -> int
        result = android.view.KeyEvent.getAction(v4);
        v1 = result;
        if (v1 != null) goto L_009c;
        // virtual: android.view.KeyEvent.getKeyCode -> int
        result = android.view.KeyEvent.getKeyCode(v4);
        v1 = result;
        v2 = 2;
        switch (v1) { /* packed/sparse-switch */ }
        goto L_009c;
        // virtual: android.view.KeyEvent.hasNoModifiers -> boolean
        result = android.view.KeyEvent.hasNoModifiers(v4);
        v1 = result;
        if (v1 == null) goto L_003e;
        // virtual: androidx.viewpager.widget.ViewPager.arrowScroll -> boolean
        result = androidx.viewpager.widget.ViewPager.arrowScroll(v3, v2);
        v0 = result;
        goto L_009c;
        v1 = 1;
        // virtual: android.view.KeyEvent.hasModifiers -> boolean
        result = android.view.KeyEvent.hasModifiers(v4, v1);
        v2 = result;
        if (v2 == null) goto L_009c;
        // virtual: androidx.viewpager.widget.ViewPager.arrowScroll -> boolean
        result = androidx.viewpager.widget.ViewPager.arrowScroll(v3, v1);
        v0 = result;
        goto L_009c;
        // virtual: android.view.KeyEvent.hasModifiers -> boolean
        result = android.view.KeyEvent.hasModifiers(v4, v2);
        v1 = result;
        if (v1 == null) goto L_006c;
        // virtual: androidx.viewpager.widget.ViewPager.pageRight -> boolean
        result = androidx.viewpager.widget.ViewPager.pageRight(v3);
        v0 = result;
        goto L_009c;
        v1 = 66;
        // virtual: androidx.viewpager.widget.ViewPager.arrowScroll -> boolean
        result = androidx.viewpager.widget.ViewPager.arrowScroll(v3, v1);
        v0 = result;
        goto L_009c;
        // virtual: android.view.KeyEvent.hasModifiers -> boolean
        result = android.view.KeyEvent.hasModifiers(v4, v2);
        v1 = result;
        if (v1 == null) goto L_0090;
        // virtual: androidx.viewpager.widget.ViewPager.pageLeft -> boolean
        result = androidx.viewpager.widget.ViewPager.pageLeft(v3);
        v0 = result;
        goto L_009c;
        v1 = 17;
        // virtual: androidx.viewpager.widget.ViewPager.arrowScroll -> boolean
        result = androidx.viewpager.widget.ViewPager.arrowScroll(v3, v1);
        v0 = result;
        return v0;
        v21 = v0;
        v0 = 0L;
        if (v0 <= 0) goto L_00ac;
        v0 = cmpl-float(v0, v0);
        v0 = "str_262144";
    }

    public void method_36792() {
        v19 = this;
        v20 = v25;
        v0 = v19;
        v1 = v0.mFakeDragging; // boolean
        if (v1 == null) goto L_012c;
        v1 = v0.mAdapter; // androidx.viewpager.widget.PagerAdapter
        if (v1 != null) goto L_001e;
        return;
        v1 = v0.mLastMotionX; // float
        v1 = v1 + v20;
        v0.mLastMotionX = v1; // float
        result = androidx.viewpager.widget.ViewPager.getScrollX(v19); // int
        v1 = result;
        v1 = (float) v1;
        v2 = v1 - v20;
        result = androidx.viewpager.widget.ViewPager.getClientWidth(v19); // int
        v3 = result;
        v4 = (float) v3;
        v5 = v0.mFirstOffset; // float
        v4 = v4 * v5;
        v5 = (float) v3;
        v6 = v0.mLastOffset; // float
        v5 = v5 * v6;
        v6 = v0.mItems; // java.util.ArrayList
        v7 = 0;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v6, v7);
        v6 = result;
        v6 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        v7 = v0.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v7);
        v8 = result;
        v8 = v8 + -1;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v7, v8);
        v7 = result;
        v7 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        v8 = v6.position; // int
        if (v8 == null) goto L_0094;
        v8 = v6.offset; // float
        v9 = (float) v3;
        v4 = v8 * v9;
        v8 = v7.position; // int
        v9 = v0.mAdapter; // androidx.viewpager.widget.PagerAdapter
        // virtual: androidx.viewpager.widget.PagerAdapter.getCount -> int
        result = androidx.viewpager.widget.PagerAdapter.getCount(v9);
        v9 = result;
        v9 = v9 + -1;
        if (v8 == v9) goto L_00b6;
        v8 = v7.offset; // float
        v9 = (float) v3;
        v5 = v8 * v9;
        v8 = cmpg-float(v2, v4);
        if (v8 >= 0) goto L_00c2;
        v2 = v4;
        goto L_00cc;
        v8 = cmpl-float(v2, v5);
        if (v8 <= 0) goto L_00cc;
        v2 = v5;
        v8 = v0.mLastMotionX; // float
        v9 = (int) v2;
        v9 = (float) v9;
        v9 = v2 - v9;
        v8 += v9;
        v0.mLastMotionX = v8; // float
        v8 = (int) v2;
        result = androidx.viewpager.widget.ViewPager.getScrollY(v19); // int
        v9 = result;
        androidx.viewpager.widget.ViewPager.scrollTo(v0, v8, v9);
        v8 = (int) v2;
        // direct: androidx.viewpager.widget.ViewPager.pageScrolled -> boolean
        result = androidx.viewpager.widget.ViewPager.pageScrolled(v0, v8);
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v17 = result;
        v9 = v0.mFakeDragBeginTime; // long
        v13 = 2;
        v14 = v0.mLastMotionX; // float
        v15 = 0;
        v16 = 0;
        v11 = v0;
        result = android.view.MotionEvent.obtain(v9, v10, v11, v12, v13, v14, v15, v16); // android.view.MotionEvent
        v8 = result;
        v9 = v0.mVelocityTracker; // android.view.VelocityTracker
        android.view.VelocityTracker.addMovement(v9, v8);
        android.view.MotionEvent.recycle(v8);
        return;
        v1 = new java.lang.IllegalStateException();
        v2 = "No fake drag in progress. Call beginFakeDrag first.";
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
    }

    protected void method_36794() {
        v1 = this;
        v0 = new androidx.viewpager.widget.ViewPager$LayoutParams();
        v0 = /* new androidx.viewpager.widget.ViewPager$LayoutParams(); */ androidx.viewpager.widget.ViewPager$LayoutParams.<init>(v0);
        return v0;
    }

    public void method_36795() {
        v2 = this;
        v3 = v8;
        v0 = new androidx.viewpager.widget.ViewPager$LayoutParams();
        // virtual: androidx.viewpager.widget.ViewPager.getContext -> android.content.Context
        result = androidx.viewpager.widget.ViewPager.getContext(v2);
        v1 = result;
        v0 = /* new androidx.viewpager.widget.ViewPager$LayoutParams(v1, v3); */ androidx.viewpager.widget.ViewPager$LayoutParams.<init>(v0, v1, v3);
        return v0;
    }

    protected void method_36796() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.viewpager.widget.ViewPager.generateDefaultLayoutParams -> android.view.ViewGroup$LayoutParams
        result = androidx.viewpager.widget.ViewPager.generateDefaultLayoutParams(v1);
        v0 = result;
        return v0;
    }

    public void method_36797() {
        v1 = this;
        v0 = v1.mAdapter; // androidx.viewpager.widget.PagerAdapter
        return v0;
    }

    protected void method_36800() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mDrawingOrder; // int
        v1 = 2;
        if (v0 != v1) goto L_001e;
        v0 = v3 + -1;
        v0 -= v4;
        goto L_0020;
        v0 = v4;
        v1 = v2.mDrawingOrderedChildren; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (android.view.View) v0;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v1);
        v1 = result;
        v1 = (androidx.viewpager.widget.ViewPager$LayoutParams) v0;
        v1 = v1.childIndex; // int
        return v1;
    }

    public void method_36804() {
        v1 = this;
        v0 = v1.mCurItem; // int
        return v0;
    }

    public void method_36812() {
        v1 = this;
        v0 = v1.mOffscreenPageLimit; // int
        return v0;
    }

    public void method_36818() {
        v1 = this;
        v0 = v1.mPageMargin; // int
        return v0;
    }

     void method_36826() {
        v2 = this;
        v3 = v8;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v3);
        v0 = result;
        v1 = v0;
        if (v0 == v2) goto L_0030;
        if (v1 == null) goto L_002c;
        v0 = (v1 instanceof android.view.View) ? 1 : 0;
        if (v0 != null) goto L_0024;
        goto L_002c;
        v3 = v1;
        v3 = (android.view.View) v0;
        goto L_0008;
        v0 = 0;
        return v0;
        // virtual: androidx.viewpager.widget.ViewPager.infoForChild -> androidx.viewpager.widget.ViewPager$ItemInfo
        result = androidx.viewpager.widget.ViewPager.infoForChild(v2, v3);
        v0 = result;
        return v0;
    }

     void method_36827() {
        v4 = this;
        v5 = v10;
        v0 = 0;
        v1 = v4.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_0046;
        v1 = v4.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        v2 = v4.mAdapter; // androidx.viewpager.widget.PagerAdapter
        v3 = v1.object; // java.lang.Object
        // virtual: androidx.viewpager.widget.PagerAdapter.isViewFromObject -> boolean
        result = androidx.viewpager.widget.PagerAdapter.isViewFromObject(v2, v5, v3);
        v2 = result;
        if (v2 == null) goto L_0040;
        return v1;
        v0 = v0 + 1;
        goto L_000a;
        v0 = 0;
        return v0;
    }

     void method_36829() {
        v3 = this;
        v4 = v9;
        v0 = 0;
        v1 = v3.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_003a;
        v1 = v3.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        v2 = v1.position; // int
        if (v2 != v4) goto L_0034;
        return v1;
        v0 = v0 + 1;
        goto L_000a;
        v0 = 0;
        return v0;
    }

     void method_36830() {
        v5 = this;
        v0 = 0;
        androidx.viewpager.widget.ViewPager.setWillNotDraw(v5, v0);
        v0 = 3.6734198463196485e-40f; // 0x00040000
        androidx.viewpager.widget.ViewPager.setDescendantFocusability(v5, v0);
        v0 = 1;
        androidx.viewpager.widget.ViewPager.setFocusable(v5, v0);
        // virtual: androidx.viewpager.widget.ViewPager.getContext -> android.content.Context
        result = androidx.viewpager.widget.ViewPager.getContext(v5);
        v1 = result;
        v2 = new android.widget.Scroller();
        v3 = androidx.viewpager.widget.ViewPager.sInterpolator; // static android.view.animation.Interpolator
        v2 = /* new android.widget.Scroller(v1, v3); */ android.widget.Scroller.<init>(v2, v1, v3);
        v5.mScroller = v2; // android.widget.Scroller
        // static: android.view.ViewConfiguration.get -> android.view.ViewConfiguration
        result = android.view.ViewConfiguration.get(v1);
        v2 = result;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v1);
        v3 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v3);
        v3 = result;
        v3 = v3.density; // float
        // virtual: android.view.ViewConfiguration.getScaledPagingTouchSlop -> int
        result = android.view.ViewConfiguration.getScaledPagingTouchSlop(v2);
        v4 = result;
        v5.mTouchSlop = v4; // int
        v4 = 400.0f; // 0x43c80000
        v4 = v4 * v3;
        v4 = (int) v4;
        v5.mMinimumVelocity = v4; // int
        // virtual: android.view.ViewConfiguration.getScaledMaximumFlingVelocity -> int
        result = android.view.ViewConfiguration.getScaledMaximumFlingVelocity(v2);
        v4 = result;
        v5.mMaximumVelocity = v4; // int
        v4 = new android.widget.EdgeEffect();
        v4 = /* new android.widget.EdgeEffect(v1); */ android.widget.EdgeEffect.<init>(v4, v1);
        v5.mLeftEdge = v4; // android.widget.EdgeEffect
        v4 = new android.widget.EdgeEffect();
        v4 = /* new android.widget.EdgeEffect(v1); */ android.widget.EdgeEffect.<init>(v4, v1);
        v5.mRightEdge = v4; // android.widget.EdgeEffect
        v4 = 25.0f; // 0x41c80000
        v4 = v4 * v3;
        v4 = (int) v4;
        v5.mFlingDistance = v4; // int
        v4 = 2.0f; // 0x40000000
        v4 = v4 * v3;
        v4 = (int) v4;
        v5.mCloseEnough = v4; // int
        v4 = 16.0f; // 0x41800000
        v4 = v4 * v3;
        v4 = (int) v4;
        v5.mDefaultGutterSize = v4; // int
        v4 = new androidx.viewpager.widget.ViewPager$MyAccessibilityDelegate();
        v4 = /* new androidx.viewpager.widget.ViewPager$MyAccessibilityDelegate(v5); */ androidx.viewpager.widget.ViewPager$MyAccessibilityDelegate.<init>(v4, v5);
        androidx.core.view.ViewCompat.setAccessibilityDelegate(v5, v4);
        // static: androidx.core.view.ViewCompat.getImportantForAccessibility -> int
        result = androidx.core.view.ViewCompat.getImportantForAccessibility(v5);
        v4 = result;
        if (v4 != null) goto L_00e2;
        androidx.core.view.ViewCompat.setImportantForAccessibility(v5, v0);
        v0 = new androidx.viewpager.widget.ViewPager$4();
        v0 = /* new androidx.viewpager.widget.ViewPager$4(v5); */ androidx.viewpager.widget.ViewPager$4.<init>(v0, v5);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(v5, v0);
        return;
    }

    public void method_36833() {
        v1 = this;
        v0 = v1.mFakeDragging; // boolean
        return v0;
    }

    protected void method_36838() {
        v1 = this;
        android.view.ViewGroup.onAttachedToWindow(v1);
        v0 = 1;
        v1.mFirstLayout = v0; // boolean
        return;
    }

    protected void method_36839() {
        v1 = this;
        v0 = v1.mEndScrollRunnable; // java.lang.Runnable
        // virtual: androidx.viewpager.widget.ViewPager.removeCallbacks -> boolean
        result = androidx.viewpager.widget.ViewPager.removeCallbacks(v1, v0);
        v0 = v1.mScroller; // android.widget.Scroller
        if (v0 == null) goto L_002c;
        // virtual: android.widget.Scroller.isFinished -> boolean
        result = android.widget.Scroller.isFinished(v0);
        v0 = result;
        if (v0 != null) goto L_002c;
        v0 = v1.mScroller; // android.widget.Scroller
        android.widget.Scroller.abortAnimation(v0);
        android.view.ViewGroup.onDetachedFromWindow(v1);
        return;
    }

    protected void method_36840() {
        v17 = this;
        v18 = v23;
        v0 = v17;
        android.view.ViewGroup.onDraw(v17, v18);
        v1 = v0.mPageMargin; // int
        if (v1 <= 0) goto L_0180;
        v1 = v0.mMarginDrawable; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_0180;
        v1 = v0.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v1 <= 0) goto L_0180;
        v1 = v0.mAdapter; // androidx.viewpager.widget.PagerAdapter
        if (v1 == null) goto L_0180;
        result = androidx.viewpager.widget.ViewPager.getScrollX(v17); // int
        v1 = result;
        result = androidx.viewpager.widget.ViewPager.getWidth(v17); // int
        v2 = result;
        v3 = v0.mPageMargin; // int
        v3 = (float) v3;
        v4 = (float) v2;
        v3 /= v4;
        v4 = 0;
        v5 = v0.mItems; // java.util.ArrayList
        v6 = 0;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v5, v6);
        v5 = result;
        v5 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        v6 = v5.offset; // float
        v7 = v0.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v7);
        v7 = result;
        v8 = v5.position; // int
        v9 = v0.mItems; // java.util.ArrayList
        v10 = v7 + -1;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v9, v10);
        v9 = result;
        v9 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        v9 = v9.position; // int
        v10 = v8;
        if (v10 >= v9) goto L_0176;
        v11 = v5.position; // int
        if (v10 <= v11) goto L_00be;
        if (v4 >= v7) goto L_00be;
        v11 = v0.mItems; // java.util.ArrayList
        v4 = v4 + 1;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v11, v4);
        v11 = result;
        v5 = v11;
        v5 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        goto L_009a;
        v11 = v5.position; // int
        if (v10 != v11) goto L_00e6;
        v11 = v5.offset; // float
        v12 = v5.widthFactor; // float
        v11 += v12;
        v12 = (float) v2;
        v11 = v11 * v12;
        v12 = v5.offset; // float
        v13 = v5.widthFactor; // float
        v12 += v13;
        v12 += v3;
        v6 = v12;
        goto L_0104;
        v11 = v0.mAdapter; // androidx.viewpager.widget.PagerAdapter
        // virtual: androidx.viewpager.widget.PagerAdapter.getPageWidth -> float
        result = androidx.viewpager.widget.PagerAdapter.getPageWidth(v11, v10);
        v11 = result;
        v12 = v6 + v11;
        v13 = (float) v2;
        v12 = v12 * v13;
        v13 = v11 + v3;
        v6 += v13;
        v11 = v12;
        v12 = v0.mPageMargin; // int
        v12 = (float) v12;
        v12 += v11;
        v13 = (float) v1;
        v12 = cmpl-float(v12, v13);
        if (v12 <= 0) goto L_0154;
        v12 = v0.mMarginDrawable; // android.graphics.drawable.Drawable
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v11);
        v13 = result;
        v14 = v0.mTopPageBounds; // int
        v15 = v0.mPageMargin; // int
        v15 = (float) v15;
        v15 += v11;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v15);
        v15 = result;
        v16 = v3;
        v3 = v0.mBottomPageBounds; // int
        android.graphics.drawable.Drawable.setBounds(v12, v13, v14, v15, v3);
        v3 = v0.mMarginDrawable; // android.graphics.drawable.Drawable
        v12 = v18;
        android.graphics.drawable.Drawable.draw(v3, v12);
        goto L_015c;
        v12 = v18;
        v16 = v3;
        v3 = v1 + v2;
        v3 = (float) v3;
        v3 = cmpl-float(v11, v3);
        if (v3 <= 0) goto L_016c;
        goto L_0184;
        v10 = v10 + 1;
        v3 = v16;
        goto L_0096;
        v12 = v18;
        v16 = v3;
        goto L_0184;
        v12 = v18;
        return;
    }

    public void method_36841() {
        v19 = this;
        v20 = v25;
        v6 = v19;
        v7 = v20;
        result = android.view.MotionEvent.getAction(v20); // int
        v0 = result;
        v8 = v0 & 255;
        v9 = 0;
        v0 = 3;
        if (v8 == v0) goto L_024c;
        v10 = 1;
        if (v8 != v10) goto L_002e;
        goto L_024c;
        if (v8 == null) goto L_0046;
        v0 = v6.mIsBeingDragged; // boolean
        if (v0 == null) goto L_003c;
        return v10;
        v0 = v6.mIsUnableToDrag; // boolean
        if (v0 == null) goto L_0046;
        return v9;
        switch (v8) { /* packed/sparse-switch */ }
        goto L_0228;
        androidx.viewpager.widget.ViewPager.onSecondaryPointerUp(v19, v20);
        goto L_0228;
        v11 = v6.mActivePointerId; // int
        v0 = -1;
        if (v11 != v0) goto L_0068;
        goto L_0228;
        // virtual: android.view.MotionEvent.findPointerIndex -> int
        result = android.view.MotionEvent.findPointerIndex(v7, v11);
        v12 = result;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v7, v12);
        v13 = result;
        v0 = v6.mLastMotionX; // float
        v14 = v13 - v0;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v14);
        v15 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v7, v12);
        v5 = result;
        v0 = v6.mInitialMotionY; // float
        v0 = v5 - v0;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v0);
        v16 = result;
        v17 = 0;
        v0 = cmpl-float(v14, v17);
        if (v0 == null) goto L_00f2;
        v0 = v6.mLastMotionX; // float
        // direct: androidx.viewpager.widget.ViewPager.isGutterDrag -> boolean
        result = androidx.viewpager.widget.ViewPager.isGutterDrag(v6, v0, v14);
        v0 = result;
        if (v0 != null) goto L_00f2;
        v2 = 0;
        v3 = (int) v14;
        v4 = (int) v13;
        v1 = (int) v5;
        v0 = v19;
        v18 = v1;
        v1 = v19;
        v9 = v5;
        v5 = v18;
        result = androidx.viewpager.widget.ViewPager.canScroll(v0, v1, v2, v3, v4, v5); // boolean
        v0 = result;
        if (v0 == null) goto L_00f4;
        v6.mLastMotionX = v13; // float
        v6.mLastMotionY = v9; // float
        v6.mIsUnableToDrag = v10; // boolean
        v0 = 0;
        return v0;
        v9 = v5;
        v0 = v6.mTouchSlop; // int
        v1 = (float) v0;
        v1 = cmpl-float(v15, v1);
        if (v1 <= 0) goto L_0154;
        v1 = 0.5f; // 0x3f000000
        v1 = v1 * v15;
        v1 = cmpl-float(v1, v16);
        if (v1 <= 0) goto L_0154;
        v6.mIsBeingDragged = v10; // boolean
        androidx.viewpager.widget.ViewPager.requestParentDisallowInterceptTouchEvent(v6, v10);
        androidx.viewpager.widget.ViewPager.setScrollState(v6, v10);
        v0 = cmpl-float(v14, v17);
        if (v0 <= 0) goto L_0138;
        v0 = v6.mInitialMotionX; // float
        v1 = v6.mTouchSlop; // int
        v1 = (float) v1;
        v0 += v1;
        goto L_0144;
        v0 = v6.mInitialMotionX; // float
        v1 = v6.mTouchSlop; // int
        v1 = (float) v1;
        v0 -= v1;
        v6.mLastMotionX = v0; // float
        v6.mLastMotionY = v9; // float
        androidx.viewpager.widget.ViewPager.setScrollingCacheEnabled(v6, v10);
        goto L_0162;
        v0 = (float) v0;
        v0 = cmpl-float(v16, v0);
        if (v0 <= 0) goto L_0162;
        v6.mIsUnableToDrag = v10; // boolean
        v0 = v6.mIsBeingDragged; // boolean
        if (v0 == null) goto L_0228;
        // direct: androidx.viewpager.widget.ViewPager.performDrag -> boolean
        result = androidx.viewpager.widget.ViewPager.performDrag(v6, v13);
        v0 = result;
        if (v0 == null) goto L_0228;
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v19);
        goto L_0228;
        result = android.view.MotionEvent.getX(v20); // float
        v0 = result;
        v6.mInitialMotionX = v0; // float
        v6.mLastMotionX = v0; // float
        result = android.view.MotionEvent.getY(v20); // float
        v0 = result;
        v6.mInitialMotionY = v0; // float
        v6.mLastMotionY = v0; // float
        v0 = 0;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v7, v0);
        v1 = result;
        v6.mActivePointerId = v1; // int
        v6.mIsUnableToDrag = v0; // boolean
        v6.mIsScrollStarted = v10; // boolean
        v0 = v6.mScroller; // android.widget.Scroller
        // virtual: android.widget.Scroller.computeScrollOffset -> boolean
        result = android.widget.Scroller.computeScrollOffset(v0);
        v0 = v6.mScrollState; // int
        v1 = 2;
        if (v0 != v1) goto L_021a;
        v0 = v6.mScroller; // android.widget.Scroller
        // virtual: android.widget.Scroller.getFinalX -> int
        result = android.widget.Scroller.getFinalX(v0);
        v0 = result;
        v1 = v6.mScroller; // android.widget.Scroller
        // virtual: android.widget.Scroller.getCurrX -> int
        result = android.widget.Scroller.getCurrX(v1);
        v1 = result;
        v0 -= v1;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v0);
        v0 = result;
        v1 = v6.mCloseEnough; // int
        if (v0 <= v1) goto L_021a;
        v0 = v6.mScroller; // android.widget.Scroller
        android.widget.Scroller.abortAnimation(v0);
        v0 = 0;
        v6.mPopulatePending = v0; // boolean
        androidx.viewpager.widget.ViewPager.populate(v19);
        v6.mIsBeingDragged = v10; // boolean
        androidx.viewpager.widget.ViewPager.requestParentDisallowInterceptTouchEvent(v6, v10);
        androidx.viewpager.widget.ViewPager.setScrollState(v6, v10);
        goto L_0228;
        v0 = 0;
        androidx.viewpager.widget.ViewPager.completeScroll(v6, v0);
        v6.mIsBeingDragged = v0; // boolean
        v0 = v6.mVelocityTracker; // android.view.VelocityTracker
        if (v0 != null) goto L_023c;
        // static: android.view.VelocityTracker.obtain -> android.view.VelocityTracker
        result = android.view.VelocityTracker.obtain();
        v0 = result;
        v6.mVelocityTracker = v0; // android.view.VelocityTracker
        v0 = v6.mVelocityTracker; // android.view.VelocityTracker
        android.view.VelocityTracker.addMovement(v0, v7);
        v0 = v6.mIsBeingDragged; // boolean
        return v0;
        result = androidx.viewpager.widget.ViewPager.resetTouch(v19); // boolean
        v0 = 0;
        return v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = result;
        v0 = v0;
    }

    protected void method_36842() {
        v23 = this;
        v24 = v33;
        v25 = v34;
        v26 = v35;
        v27 = v36;
        v28 = v37;
        v0 = v23;
        result = androidx.viewpager.widget.ViewPager.getChildCount(v23); // int
        v1 = result;
        v2 = v27 - v25;
        v3 = v28 - v26;
        result = androidx.viewpager.widget.ViewPager.getPaddingLeft(v23); // int
        v4 = result;
        result = androidx.viewpager.widget.ViewPager.getPaddingTop(v23); // int
        v5 = result;
        result = androidx.viewpager.widget.ViewPager.getPaddingRight(v23); // int
        v6 = result;
        result = androidx.viewpager.widget.ViewPager.getPaddingBottom(v23); // int
        v7 = result;
        result = androidx.viewpager.widget.ViewPager.getScrollX(v23); // int
        v8 = result;
        v9 = 0;
        v10 = 0;
        v11 = 8;
        if (v10 >= v1) goto L_019e;
        // virtual: androidx.viewpager.widget.ViewPager.getChildAt -> android.view.View
        result = androidx.viewpager.widget.ViewPager.getChildAt(v0, v10);
        v12 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v12);
        v13 = result;
        if (v13 == v11) goto L_0196;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v12);
        v11 = result;
        v11 = (androidx.viewpager.widget.ViewPager$LayoutParams) v0;
        v13 = 0;
        v14 = 0;
        v15 = v11.isDecor; // boolean
        if (v15 == null) goto L_018e;
        v15 = v11.gravity; // int
        v15 = v15 & 7;
        v16 = v13;
        v13 = v11.gravity; // int
        v13 = v13 & 112;
        switch (v15) { /* packed/sparse-switch */ }
        v18 = v11;
        v17 = v4;
        goto L_0106;
        v17 = v2 - v6;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v12);
        v18 = result;
        v17 = v17 - v18;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v12);
        v16 = result;
        v6 = v6 + v16;
        v18 = v11;
        goto L_0106;
        v17 = v4;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v12);
        v16 = result;
        v4 = v4 + v16;
        v18 = v11;
        goto L_0106;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v12);
        v17 = result;
        v17 = v2 - v17;
        v18 = v11;
        v11 = v17 / 2;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v11, v4);
        v17 = result;
        switch (v13) { /* packed/sparse-switch */ }
        v11 = v5;
        goto L_0154;
        v11 = v3 - v7;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v12);
        v16 = result;
        v11 = v11 - v16;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v12);
        v14 = result;
        v7 += v14;
        goto L_0154;
        v11 = v5;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v12);
        v14 = result;
        v5 += v14;
        goto L_0154;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v12);
        v11 = result;
        v11 = v3 - v11;
        v11 = v11 / 2;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v11, v5);
        v11 = result;
        v14 = v17 + v8;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v12);
        v16 = result;
        v17 = v4;
        v4 = v14 + v16;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v12);
        v16 = result;
        v19 = v5;
        v5 = v11 + v16;
        android.view.View.layout(v12, v14, v11, v4, v5);
        v9 = v9 + 1;
        v4 = v17;
        v5 = v19;
        goto L_0196;
        v18 = v11;
        v16 = v13;
        v10 = v10 + 1;
        goto L_0058;
        v10 = v2 - v4;
        v10 -= v6;
        v12 = 0;
        if (v12 >= v1) goto L_02b6;
        // virtual: androidx.viewpager.widget.ViewPager.getChildAt -> android.view.View
        result = androidx.viewpager.widget.ViewPager.getChildAt(v0, v12);
        v14 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v14);
        v15 = result;
        if (v15 == v11) goto L_0292;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v14);
        v15 = result;
        v15 = (androidx.viewpager.widget.ViewPager$LayoutParams) v0;
        v11 = v15.isDecor; // boolean
        if (v11 != null) goto L_0284;
        // virtual: androidx.viewpager.widget.ViewPager.infoForChild -> androidx.viewpager.widget.ViewPager$ItemInfo
        result = androidx.viewpager.widget.ViewPager.infoForChild(v0, v14);
        v11 = result;
        v17 = v11;
        if (v11 == null) goto L_0272;
        v11 = (float) v10;
        v13 = v17;
        v17 = v1;
        v1 = v13.offset; // float
        v11 = v11 * v1;
        v1 = (int) v11;
        v11 = v4 + v1;
        v19 = v5;
        v20 = v1;
        v1 = v15.needsMeasure; // boolean
        if (v1 == null) goto L_0248;
        v1 = 0;
        v15.needsMeasure = v1; // boolean
        v1 = (float) v10;
        v21 = v2;
        v2 = v15.widthFactor; // float
        v1 = v1 * v2;
        v1 = (int) v1;
        v2 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v1, v2);
        v1 = result;
        v18 = v3 - v5;
        v22 = v4;
        v4 = v18 - v7;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v4, v2);
        v2 = result;
        android.view.View.measure(v14, v1, v2);
        goto L_0250;
        v21 = v2;
        v22 = v4;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v14);
        v1 = result;
        v1 += v11;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v14);
        v2 = result;
        v4 = v19;
        v2 += v4;
        android.view.View.layout(v14, v11, v4, v1, v2);
        goto L_029e;
        v21 = v2;
        v22 = v4;
        v13 = v17;
        v17 = v1;
        goto L_029e;
        v17 = v1;
        v21 = v2;
        v22 = v4;
        goto L_029e;
        v17 = v1;
        v21 = v2;
        v22 = v4;
        v12 = v12 + 1;
        v1 = v17;
        v2 = v21;
        v4 = v22;
        v11 = 8;
        goto L_01a6;
        v17 = v1;
        v21 = v2;
        v22 = v4;
        v0.mTopPageBounds = v5; // int
        v1 = v3 - v7;
        v0.mBottomPageBounds = v1; // int
        v0.mDecorChildCount = v9; // int
        v1 = v0.mFirstLayout; // boolean
        if (v1 == null) goto L_02e8;
        v1 = v0.mCurItem; // int
        v2 = 0;
        androidx.viewpager.widget.ViewPager.scrollToItem(v0, v1, v2, v2, v2);
        goto L_02ea;
        v2 = 0;
        v0.mFirstLayout = v2; // boolean
        return;
        v0 = v0;
        // filled-new-array byte()
        v0 = 0L;
        v0 = v8;
        v16 = v0;
        v0 = cmpg-double(v0, v0);
        v0[v0] = v0;
        v0 = "";
        v0 = 0;
        v0 = v0;
    }

    protected void method_36843() {
        v20 = this;
        v21 = v27;
        v22 = v28;
        v0 = v20;
        v1 = 0;
        v2 = v21;
        // static: androidx.viewpager.widget.ViewPager.getDefaultSize -> int
        result = androidx.viewpager.widget.ViewPager.getDefaultSize(v1, v2);
        v3 = result;
        v4 = v22;
        // static: androidx.viewpager.widget.ViewPager.getDefaultSize -> int
        result = androidx.viewpager.widget.ViewPager.getDefaultSize(v1, v4);
        v5 = result;
        androidx.viewpager.widget.ViewPager.setMeasuredDimension(v0, v3, v5);
        result = androidx.viewpager.widget.ViewPager.getMeasuredWidth(v20); // int
        v3 = result;
        v5 = v3 / 10;
        v6 = v0.mDefaultGutterSize; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v5, v6);
        v6 = result;
        v0.mGutterSize = v6; // int
        result = androidx.viewpager.widget.ViewPager.getPaddingLeft(v20); // int
        v6 = result;
        v6 = v3 - v6;
        result = androidx.viewpager.widget.ViewPager.getPaddingRight(v20); // int
        v7 = result;
        v6 -= v7;
        result = androidx.viewpager.widget.ViewPager.getMeasuredHeight(v20); // int
        v7 = result;
        result = androidx.viewpager.widget.ViewPager.getPaddingTop(v20); // int
        v8 = result;
        v7 -= v8;
        result = androidx.viewpager.widget.ViewPager.getPaddingBottom(v20); // int
        v8 = result;
        v7 -= v8;
        result = androidx.viewpager.widget.ViewPager.getChildCount(v20); // int
        v8 = result;
        v9 = 0;
        v10 = 8;
        if (v9 >= v8) goto L_01ea;
        // virtual: androidx.viewpager.widget.ViewPager.getChildAt -> android.view.View
        result = androidx.viewpager.widget.ViewPager.getChildAt(v0, v9);
        v12 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v12);
        v13 = result;
        if (v13 == v10) goto L_01c8;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v12);
        v10 = result;
        v10 = (androidx.viewpager.widget.ViewPager$LayoutParams) v0;
        if (v10 == null) goto L_01be;
        v13 = v10.isDecor; // boolean
        if (v13 == null) goto L_01be;
        v13 = v10.gravity; // int
        v13 = v13 & 7;
        v14 = v10.gravity; // int
        v14 = v14 & 112;
        v15 = -0.0f; // 0x80000000
        v16 = -0.0f; // 0x80000000
        v1 = 48;
        if (v14 == v1) goto L_00ea;
        v1 = 80;
        if (v14 != v1) goto L_00e6;
        goto L_00ea;
        v1 = 0;
        goto L_00ec;
        v1 = 1;
        v11 = 3;
        if (v13 == v11) goto L_00fe;
        v11 = 5;
        if (v13 != v11) goto L_00fa;
        goto L_00fe;
        v11 = 0;
        goto L_0100;
        v11 = 1;
        if (v1 == null) goto L_010a;
        v15 = 2.0f; // 0x40000000
        goto L_0112;
        if (v11 == null) goto L_0112;
        v16 = 2.0f; // 0x40000000
        v17 = v6;
        v18 = v7;
        v2 = v10.width; // int
        v19 = v3;
        v3 = -2;
        if (v2 == v3) goto L_0142;
        v15 = 2.0f; // 0x40000000
        v2 = v10.width; // int
        v3 = -1;
        if (v2 == v3) goto L_013c;
        v2 = v10.width; // int
        goto L_0146;
        v2 = v17;
        goto L_0146;
        v2 = v17;
        v3 = v10.height; // int
        v4 = -2;
        if (v3 == v4) goto L_0174;
        v16 = 2.0f; // 0x40000000
        v3 = v10.height; // int
        v4 = -1;
        if (v3 == v4) goto L_016a;
        v3 = v10.height; // int
        v4 = v3;
        v3 = v16;
        goto L_017c;
        v3 = v16;
        v4 = v18;
        goto L_017c;
        v3 = v16;
        v4 = v18;
        v16 = v5;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v2, v15);
        v5 = result;
        v17 = v2;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v4, v3);
        v2 = result;
        android.view.View.measure(v12, v5, v2);
        if (v1 == null) goto L_01ac;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v12);
        v18 = result;
        v7 = v7 - v18;
        goto L_01d0;
        if (v11 == null) goto L_01d0;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v12);
        v18 = result;
        v6 = v6 - v18;
        goto L_01d0;
        v19 = v3;
        v16 = v5;
        goto L_01d0;
        v19 = v3;
        v16 = v5;
        v9 = v9 + 1;
        v2 = v21;
        v4 = v22;
        v5 = v16;
        v3 = v19;
        v1 = 0;
        goto L_0088;
        v19 = v3;
        v16 = v5;
        v1 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v6, v1);
        v2 = result;
        v0.mChildWidthMeasureSpec = v2; // int
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v7, v1);
        v2 = result;
        v0.mChildHeightMeasureSpec = v2; // int
        v2 = 1;
        v0.mInLayout = v2; // boolean
        androidx.viewpager.widget.ViewPager.populate(v20);
        v2 = 0;
        v0.mInLayout = v2; // boolean
        result = androidx.viewpager.widget.ViewPager.getChildCount(v20); // int
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_027e;
        // virtual: androidx.viewpager.widget.ViewPager.getChildAt -> android.view.View
        result = androidx.viewpager.widget.ViewPager.getChildAt(v0, v3);
        v4 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v4);
        v5 = result;
        if (v5 == v10) goto L_0278;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v5 = result;
        v5 = (androidx.viewpager.widget.ViewPager$LayoutParams) v0;
        if (v5 == null) goto L_025a;
        v8 = v5.isDecor; // boolean
        if (v8 != null) goto L_0278;
        v8 = (float) v6;
        v9 = v5.widthFactor; // float
        v8 = v8 * v9;
        v8 = (int) v8;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v8, v1);
        v8 = result;
        v9 = v0.mChildHeightMeasureSpec; // int
        android.view.View.measure(v4, v8, v9);
        v3 = v3 + 1;
        goto L_022a;
        return;
    }

    protected void method_36844() {
        v12 = this;
        v13 = v20;
        v14 = v21;
        v15 = v22;
        v0 = v12.mDecorChildCount; // int
        if (v0 <= 0) goto L_00d8;
        // virtual: androidx.viewpager.widget.ViewPager.getScrollX -> int
        result = androidx.viewpager.widget.ViewPager.getScrollX(v12);
        v0 = result;
        // virtual: androidx.viewpager.widget.ViewPager.getPaddingLeft -> int
        result = androidx.viewpager.widget.ViewPager.getPaddingLeft(v12);
        v1 = result;
        // virtual: androidx.viewpager.widget.ViewPager.getPaddingRight -> int
        result = androidx.viewpager.widget.ViewPager.getPaddingRight(v12);
        v2 = result;
        // virtual: androidx.viewpager.widget.ViewPager.getWidth -> int
        result = androidx.viewpager.widget.ViewPager.getWidth(v12);
        v3 = result;
        // virtual: androidx.viewpager.widget.ViewPager.getChildCount -> int
        result = androidx.viewpager.widget.ViewPager.getChildCount(v12);
        v4 = result;
        v5 = 0;
        if (v5 >= v4) goto L_00d8;
        // virtual: androidx.viewpager.widget.ViewPager.getChildAt -> android.view.View
        result = androidx.viewpager.widget.ViewPager.getChildAt(v12, v5);
        v6 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v6);
        v7 = result;
        v7 = (androidx.viewpager.widget.ViewPager$LayoutParams) v0;
        v8 = v7.isDecor; // boolean
        if (v8 != null) goto L_0064;
        goto L_00d2;
        v8 = v7.gravity; // int
        v8 = v8 & 7;
        v9 = 0;
        switch (v8) { /* packed/sparse-switch */ }
        v10 = v1;
        goto L_00ba;
        v10 = v3 - v2;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v6);
        v11 = result;
        v10 -= v11;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v6);
        v9 = result;
        v2 += v9;
        goto L_00ba;
        v10 = v1;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v6);
        v9 = result;
        v1 += v9;
        goto L_00ba;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v6);
        v10 = result;
        v10 = v3 - v10;
        v10 = v10 / 2;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v10, v1);
        v10 = result;
        v10 += v0;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v6);
        v9 = result;
        v9 = v10 - v9;
        if (v9 == null) goto L_00d2;
        android.view.View.offsetLeftAndRight(v6, v9);
        v5 = v5 + 1;
        goto L_0042;
        androidx.viewpager.widget.ViewPager.dispatchOnPageScrolled(v12, v13, v14, v15);
        v0 = v12.mPageTransformer; // androidx.viewpager.widget.ViewPager$PageTransformer
        if (v0 == null) goto L_0142;
        // virtual: androidx.viewpager.widget.ViewPager.getScrollX -> int
        result = androidx.viewpager.widget.ViewPager.getScrollX(v12);
        v0 = result;
        // virtual: androidx.viewpager.widget.ViewPager.getChildCount -> int
        result = androidx.viewpager.widget.ViewPager.getChildCount(v12);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_0142;
        // virtual: androidx.viewpager.widget.ViewPager.getChildAt -> android.view.View
        result = androidx.viewpager.widget.ViewPager.getChildAt(v12, v2);
        v3 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v3);
        v4 = result;
        v4 = (androidx.viewpager.widget.ViewPager$LayoutParams) v0;
        v5 = v4.isDecor; // boolean
        if (v5 == null) goto L_011a;
        goto L_013c;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v3);
        v5 = result;
        v5 -= v0;
        v5 = (float) v5;
        // direct: androidx.viewpager.widget.ViewPager.getClientWidth -> int
        result = androidx.viewpager.widget.ViewPager.getClientWidth(v12);
        v6 = result;
        v6 = (float) v6;
        v5 /= v6;
        v6 = v12.mPageTransformer; // androidx.viewpager.widget.ViewPager$PageTransformer
        androidx.viewpager.widget.ViewPager$PageTransformer.transformPage(v6, v3, v5);
        v2 = v2 + 1;
        goto L_00f8;
        v0 = 1;
        v12.mCalledSuper = v0; // boolean
        return;
        v0 = v0;
        v0 = 0L;
        v0 = v18;
        v0 = v5;
    }

    protected void method_36845() {
        v9 = this;
        v10 = v16;
        v11 = v17;
        // virtual: androidx.viewpager.widget.ViewPager.getChildCount -> int
        result = androidx.viewpager.widget.ViewPager.getChildCount(v9);
        v0 = result;
        v1 = v10 & 2;
        if (v1 == null) goto L_0024;
        v1 = 0;
        v2 = 1;
        v3 = v0;
        goto L_002c;
        v1 = v0 + -1;
        v2 = -1;
        v3 = -1;
        v4 = v1;
        if (v4 == v3) goto L_0072;
        // virtual: androidx.viewpager.widget.ViewPager.getChildAt -> android.view.View
        result = androidx.viewpager.widget.ViewPager.getChildAt(v9, v4);
        v5 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v5);
        v6 = result;
        if (v6 != null) goto L_006e;
        // virtual: androidx.viewpager.widget.ViewPager.infoForChild -> androidx.viewpager.widget.ViewPager$ItemInfo
        result = androidx.viewpager.widget.ViewPager.infoForChild(v9, v5);
        v6 = result;
        if (v6 == null) goto L_006e;
        v7 = v6.position; // int
        v8 = v9.mCurItem; // int
        if (v7 != v8) goto L_006e;
        // virtual: android.view.View.requestFocus -> boolean
        result = android.view.View.requestFocus(v5, v10, v11);
        v7 = result;
        if (v7 == null) goto L_006e;
        v7 = 1;
        return v7;
        v4 += v2;
        goto L_002e;
        v4 = 0;
        return v4;
    }

    public void method_36846() {
        v4 = this;
        v5 = v10;
        v0 = (v5 instanceof androidx.viewpager.widget.ViewPager$SavedState) ? 1 : 0;
        if (v0 != null) goto L_0018;
        android.view.ViewGroup.onRestoreInstanceState(v4, v5);
        return;
        v0 = v5;
        v0 = (androidx.viewpager.widget.ViewPager$SavedState) v0;
        // virtual: androidx.viewpager.widget.ViewPager$SavedState.getSuperState -> android.os.Parcelable
        result = androidx.viewpager.widget.ViewPager$SavedState.getSuperState(v0);
        v1 = result;
        android.view.ViewGroup.onRestoreInstanceState(v4, v1);
        v1 = v4.mAdapter; // androidx.viewpager.widget.PagerAdapter
        if (v1 == null) goto L_0052;
        v2 = v0.adapterState; // android.os.Parcelable
        v3 = v0.loader; // java.lang.ClassLoader
        androidx.viewpager.widget.PagerAdapter.restoreState(v1, v2, v3);
        v1 = v0.position; // int
        v2 = 0;
        v3 = 1;
        androidx.viewpager.widget.ViewPager.setCurrentItemInternal(v4, v1, v2, v3);
        goto L_006a;
        v1 = v0.position; // int
        v4.mRestoredCurItem = v1; // int
        v1 = v0.adapterState; // android.os.Parcelable
        v4.mRestoredAdapterState = v1; // android.os.Parcelable
        v1 = v0.loader; // java.lang.ClassLoader
        v4.mRestoredClassLoader = v1; // java.lang.ClassLoader
        return;
    }

    public void method_36847() {
        v3 = this;
        // super: android.view.ViewGroup.onSaveInstanceState -> android.os.Parcelable
        result = android.view.ViewGroup.onSaveInstanceState(v3);
        v0 = result;
        v1 = new androidx.viewpager.widget.ViewPager$SavedState();
        v1 = /* new androidx.viewpager.widget.ViewPager$SavedState(v0); */ androidx.viewpager.widget.ViewPager$SavedState.<init>(v1, v0);
        v2 = v3.mCurItem; // int
        v1.position = v2; // int
        v2 = v3.mAdapter; // androidx.viewpager.widget.PagerAdapter
        if (v2 == null) goto L_0032;
        // virtual: androidx.viewpager.widget.PagerAdapter.saveState -> android.os.Parcelable
        result = androidx.viewpager.widget.PagerAdapter.saveState(v2);
        v2 = result;
        v1.adapterState = v2; // android.os.Parcelable
        return v1;
    }

    protected void method_36849() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        android.view.ViewGroup.onSizeChanged(v1, v2, v3, v4, v5);
        if (v2 == v4) goto L_0028;
        v0 = v1.mPageMargin; // int
        androidx.viewpager.widget.ViewPager.recomputeScrollPosition(v1, v2, v4, v0, v0);
        return;
    }

    public void method_36850() {
        v17 = this;
        v18 = v23;
        v0 = v17;
        v1 = v18;
        v2 = v0.mFakeDragging; // boolean
        v3 = 1;
        if (v2 == null) goto L_001c;
        return v3;
        result = android.view.MotionEvent.getAction(v18); // int
        v2 = result;
        v4 = 0;
        if (v2 != null) goto L_0038;
        result = android.view.MotionEvent.getEdgeFlags(v18); // int
        v2 = result;
        if (v2 == null) goto L_0038;
        return v4;
        v2 = v0.mAdapter; // androidx.viewpager.widget.PagerAdapter
        if (v2 == null) goto L_02f6;
        // virtual: androidx.viewpager.widget.PagerAdapter.getCount -> int
        result = androidx.viewpager.widget.PagerAdapter.getCount(v2);
        v2 = result;
        if (v2 != null) goto L_0050;
        goto L_02f6;
        v2 = v0.mVelocityTracker; // android.view.VelocityTracker
        if (v2 != null) goto L_0064;
        // static: android.view.VelocityTracker.obtain -> android.view.VelocityTracker
        result = android.view.VelocityTracker.obtain();
        v2 = result;
        v0.mVelocityTracker = v2; // android.view.VelocityTracker
        v2 = v0.mVelocityTracker; // android.view.VelocityTracker
        android.view.VelocityTracker.addMovement(v2, v1);
        result = android.view.MotionEvent.getAction(v18); // int
        v2 = result;
        v5 = 0;
        v6 = v2 & 255;
        switch (v6) { /* packed/sparse-switch */ }
        v16 = v2;
        goto L_02ea;
        androidx.viewpager.widget.ViewPager.onSecondaryPointerUp(v17, v18);
        v4 = v0.mActivePointerId; // int
        // virtual: android.view.MotionEvent.findPointerIndex -> int
        result = android.view.MotionEvent.findPointerIndex(v1, v4);
        v4 = result;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v1, v4);
        v4 = result;
        v0.mLastMotionX = v4; // float
        v16 = v2;
        goto L_02ea;
        result = android.view.MotionEvent.getActionIndex(v18); // int
        v4 = result;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v1, v4);
        v6 = result;
        v0.mLastMotionX = v6; // float
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v1, v4);
        v7 = result;
        v0.mActivePointerId = v7; // int
        v16 = v2;
        goto L_02ea;
        v6 = v0.mIsBeingDragged; // boolean
        if (v6 == null) goto L_00fa;
        v6 = v0.mCurItem; // int
        androidx.viewpager.widget.ViewPager.scrollToItem(v0, v6, v3, v4, v4);
        result = androidx.viewpager.widget.ViewPager.resetTouch(v17); // boolean
        v5 = result;
        v16 = v2;
        goto L_02ea;
        v16 = v2;
        goto L_02ea;
        v4 = v0.mIsBeingDragged; // boolean
        if (v4 != null) goto L_01c6;
        v4 = v0.mActivePointerId; // int
        // virtual: android.view.MotionEvent.findPointerIndex -> int
        result = android.view.MotionEvent.findPointerIndex(v1, v4);
        v4 = result;
        v6 = -1;
        if (v4 != v6) goto L_012c;
        result = androidx.viewpager.widget.ViewPager.resetTouch(v17); // boolean
        v5 = result;
        v16 = v2;
        goto L_02ea;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v1, v4);
        v6 = result;
        v7 = v0.mLastMotionX; // float
        v7 = v6 - v7;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v7);
        v7 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v1, v4);
        v8 = result;
        v9 = v0.mLastMotionY; // float
        v9 = v8 - v9;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v9);
        v9 = result;
        v10 = v0.mTouchSlop; // int
        v10 = (float) v10;
        v10 = cmpl-float(v7, v10);
        if (v10 <= 0) goto L_01c6;
        v10 = cmpl-float(v7, v9);
        if (v10 <= 0) goto L_01c6;
        v0.mIsBeingDragged = v3; // boolean
        androidx.viewpager.widget.ViewPager.requestParentDisallowInterceptTouchEvent(v0, v3);
        v10 = v0.mInitialMotionX; // float
        v11 = v6 - v10;
        v12 = 0;
        v11 = cmpl-float(v11, v12);
        if (v11 <= 0) goto L_0198;
        v11 = v0.mTouchSlop; // int
        v11 = (float) v11;
        v10 += v11;
        goto L_01a0;
        v11 = v0.mTouchSlop; // int
        v11 = (float) v11;
        v10 -= v11;
        v0.mLastMotionX = v10; // float
        v0.mLastMotionY = v8; // float
        androidx.viewpager.widget.ViewPager.setScrollState(v0, v3);
        androidx.viewpager.widget.ViewPager.setScrollingCacheEnabled(v0, v3);
        result = androidx.viewpager.widget.ViewPager.getParent(v17); // android.view.ViewParent
        v10 = result;
        if (v10 == null) goto L_01c6;
        android.view.ViewParent.requestDisallowInterceptTouchEvent(v10, v3);
        v4 = v0.mIsBeingDragged; // boolean
        if (v4 == null) goto L_01f4;
        v4 = v0.mActivePointerId; // int
        // virtual: android.view.MotionEvent.findPointerIndex -> int
        result = android.view.MotionEvent.findPointerIndex(v1, v4);
        v4 = result;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v1, v4);
        v6 = result;
        // direct: androidx.viewpager.widget.ViewPager.performDrag -> boolean
        result = androidx.viewpager.widget.ViewPager.performDrag(v0, v6);
        v7 = result;
        v5 |= v7;
        v16 = v2;
        goto L_02ea;
        v16 = v2;
        goto L_02ea;
        v4 = v0.mIsBeingDragged; // boolean
        if (v4 == null) goto L_029e;
        v4 = v0.mVelocityTracker; // android.view.VelocityTracker
        v6 = 1000;
        v7 = v0.mMaximumVelocity; // int
        v7 = (float) v7;
        android.view.VelocityTracker.computeCurrentVelocity(v4, v6, v7);
        v6 = v0.mActivePointerId; // int
        // virtual: android.view.VelocityTracker.getXVelocity -> float
        result = android.view.VelocityTracker.getXVelocity(v4, v6);
        v6 = result;
        v6 = (int) v6;
        v0.mPopulatePending = v3; // boolean
        result = androidx.viewpager.widget.ViewPager.getClientWidth(v17); // int
        v7 = result;
        result = androidx.viewpager.widget.ViewPager.getScrollX(v17); // int
        v8 = result;
        result = androidx.viewpager.widget.ViewPager.infoForCurrentScrollPosition(v17); // androidx.viewpager.widget.ViewPager$ItemInfo
        v9 = result;
        v10 = v0.mPageMargin; // int
        v10 = (float) v10;
        v11 = (float) v7;
        v10 /= v11;
        v11 = v9.position; // int
        v12 = (float) v8;
        v13 = (float) v7;
        v12 /= v13;
        v13 = v9.offset; // float
        v12 -= v13;
        v13 = v9.widthFactor; // float
        v13 += v10;
        v12 /= v13;
        v13 = v0.mActivePointerId; // int
        // virtual: android.view.MotionEvent.findPointerIndex -> int
        result = android.view.MotionEvent.findPointerIndex(v1, v13);
        v13 = result;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v1, v13);
        v14 = result;
        v15 = v0.mInitialMotionX; // float
        v15 = v14 - v15;
        v15 = (int) v15;
        v16 = v2;
        // direct: androidx.viewpager.widget.ViewPager.determineTargetPage -> int
        result = androidx.viewpager.widget.ViewPager.determineTargetPage(v0, v11, v12, v6, v15);
        v2 = result;
        androidx.viewpager.widget.ViewPager.setCurrentItemInternal(v0, v2, v3, v3, v6);
        result = androidx.viewpager.widget.ViewPager.resetTouch(v17); // boolean
        v5 = result;
        goto L_02ea;
        v16 = v2;
        goto L_02ea;
        v16 = v2;
        v2 = v0.mScroller; // android.widget.Scroller
        android.widget.Scroller.abortAnimation(v2);
        v0.mPopulatePending = v4; // boolean
        androidx.viewpager.widget.ViewPager.populate(v17);
        result = android.view.MotionEvent.getX(v18); // float
        v2 = result;
        v0.mInitialMotionX = v2; // float
        v0.mLastMotionX = v2; // float
        result = android.view.MotionEvent.getY(v18); // float
        v2 = result;
        v0.mInitialMotionY = v2; // float
        v0.mLastMotionY = v2; // float
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v1, v4);
        v2 = result;
        v0.mActivePointerId = v2; // int
        if (v5 == null) goto L_02f4;
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v17);
        return v3;
        return v4;
        v0 = v0;
        v1 = 12582912;
        // op_0x43
        v0 = cmpg-float(v0, v0);
        v0 = v26;
        v0 = v0;
    }

     void method_36851() {
        v2 = this;
        v0 = v2.mCurItem; // int
        if (v0 <= 0) goto L_0018;
        v1 = 1;
        v0 -= v1;
        androidx.viewpager.widget.ViewPager.setCurrentItem(v2, v0, v1);
        return v1;
        v0 = 0;
        return v0;
    }

     void method_36852() {
        v3 = this;
        v0 = v3.mAdapter; // androidx.viewpager.widget.PagerAdapter
        if (v0 == null) goto L_002e;
        v1 = v3.mCurItem; // int
        // virtual: androidx.viewpager.widget.PagerAdapter.getCount -> int
        result = androidx.viewpager.widget.PagerAdapter.getCount(v0);
        v0 = result;
        v2 = 1;
        v0 -= v2;
        if (v1 >= v0) goto L_002e;
        v0 = v3.mCurItem; // int
        v0 += v2;
        androidx.viewpager.widget.ViewPager.setCurrentItem(v3, v0, v2);
        return v2;
        v0 = 0;
        return v0;
    }

     void method_36856() {
        v1 = this;
        v0 = v1.mCurItem; // int
        androidx.viewpager.widget.ViewPager.populate(v1, v0);
        return;
    }

     void method_36857() {
        v18 = this;
        v19 = v24;
        v1 = v18;
        v2 = v19;
        v0 = 0;
        v3 = v1.mCurItem; // int
        if (v3 == v2) goto L_002a;
        // virtual: androidx.viewpager.widget.ViewPager.infoForPosition -> androidx.viewpager.widget.ViewPager$ItemInfo
        result = androidx.viewpager.widget.ViewPager.infoForPosition(v1, v3);
        v0 = result;
        v1.mCurItem = v2; // int
        v3 = v0;
        goto L_002c;
        v3 = v0;
        v0 = v1.mAdapter; // androidx.viewpager.widget.PagerAdapter
        if (v0 != null) goto L_003c;
        androidx.viewpager.widget.ViewPager.sortChildDrawingOrder(v18);
        return;
        v0 = v1.mPopulatePending; // boolean
        if (v0 == null) goto L_004c;
        androidx.viewpager.widget.ViewPager.sortChildDrawingOrder(v18);
        return;
        result = androidx.viewpager.widget.ViewPager.getWindowToken(v18); // android.os.IBinder
        v0 = result;
        if (v0 != null) goto L_005a;
        return;
        v0 = v1.mAdapter; // androidx.viewpager.widget.PagerAdapter
        androidx.viewpager.widget.PagerAdapter.startUpdate(v0, v1);
        v4 = v1.mOffscreenPageLimit; // int
        v0 = 0;
        v5 = v1.mCurItem; // int
        v5 -= v4;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v5);
        v5 = result;
        v0 = v1.mAdapter; // androidx.viewpager.widget.PagerAdapter
        // virtual: androidx.viewpager.widget.PagerAdapter.getCount -> int
        result = androidx.viewpager.widget.PagerAdapter.getCount(v0);
        v6 = result;
        v0 = v6 + -1;
        v7 = v1.mCurItem; // int
        v7 += v4;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v0, v7);
        v7 = result;
        v0 = v1.mExpectedAdapterCount; // int
        if (v6 != v0) goto L_04ae;
        v0 = -1;
        v8 = 0;
        v0 = 0;
        v9 = v1.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v9);
        v9 = result;
        if (v0 >= v9) goto L_00e6;
        v9 = v1.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v9, v0);
        v9 = result;
        v9 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        v10 = v9.position; // int
        v11 = v1.mCurItem; // int
        if (v10 < v11) goto L_00e0;
        v10 = v9.position; // int
        v11 = v1.mCurItem; // int
        if (v10 != v11) goto L_00e6;
        v8 = v9;
        goto L_00e6;
        v0 = v0 + 1;
        goto L_00a4;
        if (v8 != null) goto L_00fa;
        if (v6 <= 0) goto L_00fa;
        v9 = v1.mCurItem; // int
        // virtual: androidx.viewpager.widget.ViewPager.addNewItem -> androidx.viewpager.widget.ViewPager$ItemInfo
        result = androidx.viewpager.widget.ViewPager.addNewItem(v1, v9, v0);
        v8 = result;
        if (v8 == null) goto L_03b8;
        v11 = 0;
        v12 = v0 + -1;
        if (v12 < 0) goto L_011a;
        v13 = v1.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v13, v12);
        v13 = result;
        v13 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        goto L_011c;
        v13 = 0;
        result = androidx.viewpager.widget.ViewPager.getClientWidth(v18); // int
        v14 = result;
        v15 = 2.0f; // 0x40000000
        if (v14 > 0) goto L_0130;
        v10 = 0;
        goto L_0148;
        v10 = v8.widthFactor; // float
        v10 = v15 - v10;
        result = androidx.viewpager.widget.ViewPager.getPaddingLeft(v18); // int
        v9 = result;
        v9 = (float) v9;
        v15 = (float) v14;
        v9 /= v15;
        v10 += v9;
        v9 = v10;
        v10 = v1.mCurItem; // int
        v10 = v10 + -1;
        if (v10 < 0) goto L_0220;
        v15 = cmpl-float(v11, v9);
        if (v15 < 0) goto L_01b4;
        if (v10 >= v5) goto L_01b4;
        if (v13 != null) goto L_0168;
        goto L_0220;
        v15 = v13.position; // int
        if (v10 != v15) goto L_0216;
        v15 = v13.scrolling; // boolean
        if (v15 != null) goto L_0216;
        v15 = v1.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v15, v12);
        v15 = v1.mAdapter; // androidx.viewpager.widget.PagerAdapter
        v2 = v13.object; // java.lang.Object
        androidx.viewpager.widget.PagerAdapter.destroyItem(v15, v1, v10, v2);
        v12 = v12 + -1;
        v0 = v0 + -1;
        if (v12 < 0) goto L_01ae;
        v2 = v1.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v12);
        v2 = result;
        v2 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        goto L_01b0;
        v2 = 0;
        v13 = v2;
        goto L_0216;
        if (v13 == null) goto L_01e6;
        v2 = v13.position; // int
        if (v10 != v2) goto L_01e6;
        v2 = v13.widthFactor; // float
        v11 += v2;
        v12 = v12 + -1;
        if (v12 < 0) goto L_01e0;
        v2 = v1.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v12);
        v2 = result;
        v2 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        goto L_01e2;
        v2 = 0;
        v13 = v2;
        goto L_0216;
        v2 = v12 + 1;
        // virtual: androidx.viewpager.widget.ViewPager.addNewItem -> androidx.viewpager.widget.ViewPager$ItemInfo
        result = androidx.viewpager.widget.ViewPager.addNewItem(v1, v10, v2);
        v2 = result;
        v13 = v2.widthFactor; // float
        v11 += v13;
        v0 = v0 + 1;
        if (v12 < 0) goto L_0212;
        v13 = v1.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v13, v12);
        v13 = result;
        v13 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        goto L_0214;
        v13 = 0;
        v2 = v13;
        v10 = v10 + -1;
        v2 = v19;
        goto L_0152;
        v2 = v8.widthFactor; // float
        v10 = v0 + 1;
        v12 = 2.0f; // 0x40000000
        v15 = cmpg-float(v2, v12);
        if (v15 >= 0) goto L_0396;
        v12 = v1.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v12);
        v12 = result;
        if (v10 >= v12) goto L_0256;
        v12 = v1.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v12, v10);
        v12 = result;
        v12 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        goto L_0258;
        v12 = 0;
        if (v14 > 0) goto L_0260;
        v13 = 0;
        goto L_0274;
        result = androidx.viewpager.widget.ViewPager.getPaddingRight(v18); // int
        v13 = result;
        v13 = (float) v13;
        v15 = (float) v14;
        v13 /= v15;
        v15 = 2.0f; // 0x40000000
        v13 += v15;
        v15 = v1.mCurItem; // int
        v15 = v15 + 1;
        if (v15 >= v6) goto L_038a;
        v16 = cmpl-float(v2, v13);
        if (v16 < 0) goto L_02fc;
        if (v15 <= v7) goto L_02fc;
        if (v12 != null) goto L_029e;
        v16 = v4;
        v17 = v5;
        goto L_0392;
        v16 = v4;
        v4 = v12.position; // int
        if (v15 != v4) goto L_02f6;
        v4 = v12.scrolling; // boolean
        if (v4 != null) goto L_02f6;
        v4 = v1.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v4, v10);
        v4 = v1.mAdapter; // androidx.viewpager.widget.PagerAdapter
        v17 = v5;
        v5 = v12.object; // java.lang.Object
        androidx.viewpager.widget.PagerAdapter.destroyItem(v4, v1, v15, v5);
        v4 = v1.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v4);
        v4 = result;
        if (v10 >= v4) goto L_02f0;
        v4 = v1.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v10);
        v4 = result;
        v4 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        goto L_02f2;
        v4 = 0;
        v12 = v4;
        goto L_037a;
        v17 = v5;
        goto L_037a;
        v16 = v4;
        v17 = v5;
        if (v12 == null) goto L_0342;
        v4 = v12.position; // int
        if (v15 != v4) goto L_0342;
        v4 = v12.widthFactor; // float
        v2 += v4;
        v10 = v10 + 1;
        v4 = v1.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v4);
        v4 = result;
        if (v10 >= v4) goto L_033c;
        v4 = v1.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v10);
        v4 = result;
        v4 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        goto L_033e;
        v4 = 0;
        v12 = v4;
        goto L_037a;
        // virtual: androidx.viewpager.widget.ViewPager.addNewItem -> androidx.viewpager.widget.ViewPager$ItemInfo
        result = androidx.viewpager.widget.ViewPager.addNewItem(v1, v15, v10);
        v4 = result;
        v10 = v10 + 1;
        v5 = v4.widthFactor; // float
        v2 += v5;
        v5 = v1.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v5);
        v5 = result;
        if (v10 >= v5) goto L_0376;
        v5 = v1.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v5, v10);
        v5 = result;
        v5 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        goto L_0378;
        v5 = 0;
        v12 = v5;
        v15 = v15 + 1;
        v4 = v16;
        v5 = v17;
        goto L_027e;
        v16 = v4;
        v17 = v5;
        v13 = v12;
        goto L_039e;
        v16 = v4;
        v17 = v5;
        androidx.viewpager.widget.ViewPager.calculatePageOffsets(v1, v8, v0, v3);
        v4 = v1.mAdapter; // androidx.viewpager.widget.PagerAdapter
        v5 = v1.mCurItem; // int
        v12 = v8.object; // java.lang.Object
        androidx.viewpager.widget.PagerAdapter.setPrimaryItem(v4, v1, v5, v12);
        goto L_03c0;
        v16 = v4;
        v17 = v5;
        v2 = v1.mAdapter; // androidx.viewpager.widget.PagerAdapter
        androidx.viewpager.widget.PagerAdapter.finishUpdate(v2, v1);
        result = androidx.viewpager.widget.ViewPager.getChildCount(v18); // int
        v2 = result;
        v4 = 0;
        if (v4 >= v2) goto L_042c;
        // virtual: androidx.viewpager.widget.ViewPager.getChildAt -> android.view.View
        result = androidx.viewpager.widget.ViewPager.getChildAt(v1, v4);
        v5 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v5);
        v9 = result;
        v9 = (androidx.viewpager.widget.ViewPager$LayoutParams) v0;
        v9.childIndex = v4; // int
        v10 = v9.isDecor; // boolean
        if (v10 != null) goto L_0424;
        v10 = v9.widthFactor; // float
        v11 = 0;
        v10 = cmpl-float(v10, v11);
        if (v10 != null) goto L_0426;
        // virtual: androidx.viewpager.widget.ViewPager.infoForChild -> androidx.viewpager.widget.ViewPager$ItemInfo
        result = androidx.viewpager.widget.ViewPager.infoForChild(v1, v5);
        v10 = result;
        if (v10 == null) goto L_0426;
        v12 = v10.widthFactor; // float
        v9.widthFactor = v12; // float
        v12 = v10.position; // int
        v9.position = v12; // int
        goto L_0426;
        v11 = 0;
        v4 = v4 + 1;
        goto L_03d4;
        androidx.viewpager.widget.ViewPager.sortChildDrawingOrder(v18);
        result = androidx.viewpager.widget.ViewPager.hasFocus(v18); // boolean
        v4 = result;
        if (v4 == null) goto L_04ac;
        result = androidx.viewpager.widget.ViewPager.findFocus(v18); // android.view.View
        v4 = result;
        if (v4 == null) goto L_0454;
        // virtual: androidx.viewpager.widget.ViewPager.infoForAnyChild -> androidx.viewpager.widget.ViewPager$ItemInfo
        result = androidx.viewpager.widget.ViewPager.infoForAnyChild(v1, v4);
        v10 = result;
        goto L_0456;
        v10 = 0;
        v5 = v10;
        if (v5 == null) goto L_0468;
        v9 = v5.position; // int
        v10 = v1.mCurItem; // int
        if (v9 == v10) goto L_04ac;
        v9 = 0;
        result = androidx.viewpager.widget.ViewPager.getChildCount(v18); // int
        v10 = result;
        if (v9 >= v10) goto L_04ac;
        // virtual: androidx.viewpager.widget.ViewPager.getChildAt -> android.view.View
        result = androidx.viewpager.widget.ViewPager.getChildAt(v1, v9);
        v10 = result;
        // virtual: androidx.viewpager.widget.ViewPager.infoForChild -> androidx.viewpager.widget.ViewPager$ItemInfo
        result = androidx.viewpager.widget.ViewPager.infoForChild(v1, v10);
        v5 = result;
        if (v5 == null) goto L_04a6;
        v11 = v5.position; // int
        v12 = v1.mCurItem; // int
        if (v11 != v12) goto L_04a6;
        v11 = 2;
        // virtual: android.view.View.requestFocus -> boolean
        result = android.view.View.requestFocus(v10, v11);
        v11 = result;
        if (v11 == null) goto L_04a6;
        goto L_04ac;
        v9 = v9 + 1;
        goto L_046a;
        return;
        v16 = v4;
        v17 = v5;
        result = androidx.viewpager.widget.ViewPager.getResources(v18); // android.content.res.Resources
        v0 = result;
        result = androidx.viewpager.widget.ViewPager.getId(v18); // int
        v2 = result;
        // virtual: android.content.res.Resources.getResourceName -> java.lang.String
        result = android.content.res.Resources.getResourceName(v0, v2);
        v0 = result;
        goto L_04e4;
        v0 = exception;
        result = androidx.viewpager.widget.ViewPager.getId(v18); // int
        v2 = result;
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v2);
        v2 = result;
        v0 = v2;
        v2 = new java.lang.IllegalStateException();
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v5 = v1.mExpectedAdapterCount; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v5 = ", found: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v6);
        v5 = " Pager id: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v0);
        v5 = " Pager class: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        result = java.lang.Object.getClass(v18); // java.lang.Class
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v5 = " Problematic adapter: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v5 = v1.mAdapter; // androidx.viewpager.widget.PagerAdapter
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v5);
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v2 = /* new java.lang.IllegalStateException(v4); */ java.lang.IllegalStateException.<init>(v2, v4);
        throw v2;
    }

    public void method_36862() {
        v1 = this;
        v2 = v7;
        v0 = v1.mAdapterChangeListeners; // java.util.List
        if (v0 == null) goto L_0016;
        // interface: java.util.List.remove -> boolean
        result = java.util.List.remove(v0, v2);
        return;
    }

    public void method_36863() {
        v1 = this;
        v2 = v7;
        v0 = v1.mOnPageChangeListeners; // java.util.List
        if (v0 == null) goto L_0016;
        // interface: java.util.List.remove -> boolean
        result = java.util.List.remove(v0, v2);
        return;
    }

    public void method_36864() {
        v1 = this;
        v2 = v7;
        v0 = v1.mInLayout; // boolean
        if (v0 == null) goto L_0018;
        androidx.viewpager.widget.ViewPager.removeViewInLayout(v1, v2);
        goto L_001e;
        android.view.ViewGroup.removeView(v1, v2);
        return;
    }

    public void method_36872() {
        v8 = this;
        v9 = v14;
        v0 = v8.mAdapter; // androidx.viewpager.widget.PagerAdapter
        v1 = 0;
        v2 = 0;
        if (v0 == null) goto L_0082;
        androidx.viewpager.widget.PagerAdapter.setViewPagerObserver(v0, v1);
        v0 = v8.mAdapter; // androidx.viewpager.widget.PagerAdapter
        androidx.viewpager.widget.PagerAdapter.startUpdate(v0, v8);
        v0 = 0;
        v3 = v8.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        if (v0 >= v3) goto L_005e;
        v3 = v8.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v0);
        v3 = result;
        v3 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        v4 = v8.mAdapter; // androidx.viewpager.widget.PagerAdapter
        v5 = v3.position; // int
        v6 = v3.object; // java.lang.Object
        androidx.viewpager.widget.PagerAdapter.destroyItem(v4, v8, v5, v6);
        v0 = v0 + 1;
        goto L_0026;
        v0 = v8.mAdapter; // androidx.viewpager.widget.PagerAdapter
        androidx.viewpager.widget.PagerAdapter.finishUpdate(v0, v8);
        v0 = v8.mItems; // java.util.ArrayList
        java.util.ArrayList.clear(v0);
        androidx.viewpager.widget.ViewPager.removeNonDecorViews(v8);
        v8.mCurItem = v2; // int
        androidx.viewpager.widget.ViewPager.scrollTo(v8, v2, v2);
        v0 = v8.mAdapter; // androidx.viewpager.widget.PagerAdapter
        v8.mAdapter = v9; // androidx.viewpager.widget.PagerAdapter
        v8.mExpectedAdapterCount = v2; // int
        if (v9 == null) goto L_011a;
        v3 = v8.mObserver; // androidx.viewpager.widget.ViewPager$PagerObserver
        if (v3 != null) goto L_00a8;
        v3 = new androidx.viewpager.widget.ViewPager$PagerObserver();
        v3 = /* new androidx.viewpager.widget.ViewPager$PagerObserver(v8); */ androidx.viewpager.widget.ViewPager$PagerObserver.<init>(v3, v8);
        v8.mObserver = v3; // androidx.viewpager.widget.ViewPager$PagerObserver
        v3 = v8.mAdapter; // androidx.viewpager.widget.PagerAdapter
        v4 = v8.mObserver; // androidx.viewpager.widget.ViewPager$PagerObserver
        androidx.viewpager.widget.PagerAdapter.setViewPagerObserver(v3, v4);
        v8.mPopulatePending = v2; // boolean
        v3 = v8.mFirstLayout; // boolean
        v4 = 1;
        v8.mFirstLayout = v4; // boolean
        v5 = v8.mAdapter; // androidx.viewpager.widget.PagerAdapter
        // virtual: androidx.viewpager.widget.PagerAdapter.getCount -> int
        result = androidx.viewpager.widget.PagerAdapter.getCount(v5);
        v5 = result;
        v8.mExpectedAdapterCount = v5; // int
        v5 = v8.mRestoredCurItem; // int
        if (v5 < 0) goto L_0108;
        v5 = v8.mAdapter; // androidx.viewpager.widget.PagerAdapter
        v6 = v8.mRestoredAdapterState; // android.os.Parcelable
        v7 = v8.mRestoredClassLoader; // java.lang.ClassLoader
        androidx.viewpager.widget.PagerAdapter.restoreState(v5, v6, v7);
        v5 = v8.mRestoredCurItem; // int
        androidx.viewpager.widget.ViewPager.setCurrentItemInternal(v8, v5, v2, v4);
        v2 = -1;
        v8.mRestoredCurItem = v2; // int
        v8.mRestoredAdapterState = v1; // android.os.Parcelable
        v8.mRestoredClassLoader = v1; // java.lang.ClassLoader
        goto L_011a;
        if (v3 != null) goto L_0114;
        androidx.viewpager.widget.ViewPager.populate(v8);
        goto L_011a;
        androidx.viewpager.widget.ViewPager.requestLayout(v8);
        v1 = v8.mAdapterChangeListeners; // java.util.List
        if (v1 == null) goto L_015c;
        // interface: java.util.List.isEmpty -> boolean
        result = java.util.List.isEmpty(v1);
        v1 = result;
        if (v1 != null) goto L_015c;
        v1 = 0;
        v2 = v8.mAdapterChangeListeners; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v2);
        v2 = result;
        if (v1 >= v2) goto L_015c;
        v3 = v8.mAdapterChangeListeners; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v3, v1);
        v3 = result;
        v3 = (androidx.viewpager.widget.ViewPager$OnAdapterChangeListener) v0;
        androidx.viewpager.widget.ViewPager$OnAdapterChangeListener.onAdapterChanged(v3, v8, v0, v9);
        v1 = v1 + 1;
        goto L_013c;
        return;
    }

    public void method_36874() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        v2.mPopulatePending = v0; // boolean
        v1 = v2.mFirstLayout; // boolean
        v1 = v1 ^ 1;
        androidx.viewpager.widget.ViewPager.setCurrentItemInternal(v2, v3, v1, v0);
        return;
    }

    public void method_36875() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        v1.mPopulatePending = v0; // boolean
        androidx.viewpager.widget.ViewPager.setCurrentItemInternal(v1, v2, v3, v0);
        return;
    }

     void method_36876() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = 0;
        androidx.viewpager.widget.ViewPager.setCurrentItemInternal(v1, v2, v3, v4, v0);
        return;
    }

     void method_36877() {
        v5 = this;
        v6 = v14;
        v7 = v15;
        v8 = v16;
        v9 = v17;
        v0 = v5.mAdapter; // androidx.viewpager.widget.PagerAdapter
        v1 = 0;
        if (v0 == null) goto L_00f4;
        // virtual: androidx.viewpager.widget.PagerAdapter.getCount -> int
        result = androidx.viewpager.widget.PagerAdapter.getCount(v0);
        v0 = result;
        if (v0 > 0) goto L_002c;
        goto L_00f4;
        if (v8 != null) goto L_0050;
        v0 = v5.mCurItem; // int
        if (v0 != v6) goto L_0050;
        v0 = v5.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        if (v0 == null) goto L_0050;
        androidx.viewpager.widget.ViewPager.setScrollingCacheEnabled(v5, v1);
        return;
        v0 = 1;
        if (v6 >= 0) goto L_005a;
        v6 = 0;
        goto L_007a;
        v2 = v5.mAdapter; // androidx.viewpager.widget.PagerAdapter
        // virtual: androidx.viewpager.widget.PagerAdapter.getCount -> int
        result = androidx.viewpager.widget.PagerAdapter.getCount(v2);
        v2 = result;
        if (v6 < v2) goto L_007a;
        v2 = v5.mAdapter; // androidx.viewpager.widget.PagerAdapter
        // virtual: androidx.viewpager.widget.PagerAdapter.getCount -> int
        result = androidx.viewpager.widget.PagerAdapter.getCount(v2);
        v2 = result;
        v6 = v2 + -1;
        v2 = v5.mOffscreenPageLimit; // int
        v3 = v5.mCurItem; // int
        v4 = v3 + v2;
        if (v6 > v4) goto L_0090;
        v3 -= v2;
        if (v6 >= v3) goto L_00bc;
        v3 = 0;
        v4 = v5.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v4);
        v4 = result;
        if (v3 >= v4) goto L_00bc;
        v4 = v5.mItems; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v3);
        v4 = result;
        v4 = (androidx.viewpager.widget.ViewPager$ItemInfo) v0;
        v4.scrolling = v0; // boolean
        v3 = v3 + 1;
        goto L_0092;
        v3 = v5.mCurItem; // int
        if (v3 == v6) goto L_00c6;
        v1 = 1;
        v0 = v1;
        v1 = v5.mFirstLayout; // boolean
        if (v1 == null) goto L_00e6;
        v5.mCurItem = v6; // int
        if (v0 == null) goto L_00de;
        androidx.viewpager.widget.ViewPager.dispatchOnPageSelected(v5, v6);
        androidx.viewpager.widget.ViewPager.requestLayout(v5);
        goto L_00f2;
        androidx.viewpager.widget.ViewPager.populate(v5, v6);
        androidx.viewpager.widget.ViewPager.scrollToItem(v5, v6, v7, v9, v0);
        return;
        androidx.viewpager.widget.ViewPager.setScrollingCacheEnabled(v5, v1);
        return;
    }

     void method_36880() {
        v1 = this;
        v2 = v7;
        v0 = v1.mInternalPageChangeListener; // androidx.viewpager.widget.ViewPager$OnPageChangeListener
        v1.mInternalPageChangeListener = v2; // androidx.viewpager.widget.ViewPager$OnPageChangeListener
        return v0;
    }

    public void method_36882() {
        v3 = this;
        v4 = v9;
        v0 = 1;
        if (v4 >= v0) goto L_0052;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Requested offscreen page limit ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v2 = " too small; defaulting to ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v0 = result;
        v1 = "ViewPager";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v0);
        v4 = 1;
        v0 = v3.mOffscreenPageLimit; // int
        if (v4 == v0) goto L_0064;
        v3.mOffscreenPageLimit = v4; // int
        androidx.viewpager.widget.ViewPager.populate(v3);
        return;
    }

    public void method_36883() {
        v0 = this;
        v1 = v6;
        v0.mOnPageChangeListener = v1; // androidx.viewpager.widget.ViewPager$OnPageChangeListener
        return;
    }

    public void method_36884() {
        v2 = this;
        v3 = v8;
        v0 = v2.mPageMargin; // int
        v2.mPageMargin = v3; // int
        // virtual: androidx.viewpager.widget.ViewPager.getWidth -> int
        result = androidx.viewpager.widget.ViewPager.getWidth(v2);
        v1 = result;
        androidx.viewpager.widget.ViewPager.recomputeScrollPosition(v2, v1, v1, v3, v0);
        androidx.viewpager.widget.ViewPager.requestLayout(v2);
        return;
    }

    public void method_36885() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.viewpager.widget.ViewPager.getContext -> android.content.Context
        result = androidx.viewpager.widget.ViewPager.getContext(v1);
        v0 = result;
        // static: androidx.core.content.ContextCompat.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.content.ContextCompat.getDrawable(v0, v2);
        v0 = result;
        androidx.viewpager.widget.ViewPager.setPageMarginDrawable(v1, v0);
        return;
    }

    public void method_36886() {
        v1 = this;
        v2 = v7;
        v1.mMarginDrawable = v2; // android.graphics.drawable.Drawable
        if (v2 == null) goto L_0016;
        androidx.viewpager.widget.ViewPager.refreshDrawableState(v1);
        if (v2 != null) goto L_001e;
        v0 = 1;
        goto L_0020;
        v0 = 0;
        androidx.viewpager.widget.ViewPager.setWillNotDraw(v1, v0);
        androidx.viewpager.widget.ViewPager.invalidate(v1);
        return;
    }

    public void method_36887() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 2;
        androidx.viewpager.widget.ViewPager.setPageTransformer(v1, v2, v3, v0);
        return;
    }

    public void method_36888() {
        v4 = this;
        v5 = v12;
        v6 = v13;
        v7 = v14;
        v0 = 1;
        v1 = 0;
        if (v6 == null) goto L_001c;
        v2 = 1;
        goto L_001e;
        v2 = 0;
        v3 = v4.mPageTransformer; // androidx.viewpager.widget.ViewPager$PageTransformer
        if (v3 == null) goto L_002a;
        v3 = 1;
        goto L_002c;
        v3 = 0;
        if (v2 == v3) goto L_0034;
        v3 = 1;
        goto L_0036;
        v3 = 0;
        v4.mPageTransformer = v6; // androidx.viewpager.widget.ViewPager$PageTransformer
        androidx.viewpager.widget.ViewPager.setChildrenDrawingOrderEnabled(v4, v2);
        if (v2 == null) goto L_0054;
        if (v5 == null) goto L_004a;
        v0 = 2;
        v4.mDrawingOrder = v0; // int
        v4.mPageTransformerLayerType = v7; // int
        goto L_0058;
        v4.mDrawingOrder = v1; // int
        if (v3 == null) goto L_0062;
        androidx.viewpager.widget.ViewPager.populate(v4);
        return;
    }

     void method_36889() {
        v1 = this;
        v2 = v7;
        v0 = v1.mScrollState; // int
        if (v0 != v2) goto L_0012;
        return;
        v1.mScrollState = v2; // int
        v0 = v1.mPageTransformer; // androidx.viewpager.widget.ViewPager$PageTransformer
        if (v0 == null) goto L_002e;
        if (v2 == null) goto L_0026;
        v0 = 1;
        goto L_0028;
        v0 = 0;
        androidx.viewpager.widget.ViewPager.enableLayers(v1, v0);
        androidx.viewpager.widget.ViewPager.dispatchOnScrollStateChanged(v1, v2);
        return;
    }

     void method_36892() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        androidx.viewpager.widget.ViewPager.smoothScrollTo(v1, v2, v3, v0);
        return;
    }

     void method_36893() {
        v18 = this;
        v19 = v26;
        v20 = v27;
        v21 = v28;
        v0 = v18;
        result = androidx.viewpager.widget.ViewPager.getChildCount(v18); // int
        v1 = result;
        v2 = 0;
        if (v1 != null) goto L_002a;
        androidx.viewpager.widget.ViewPager.setScrollingCacheEnabled(v0, v2);
        return;
        v1 = v0.mScroller; // android.widget.Scroller
        v3 = 1;
        if (v1 == null) goto L_0044;
        // virtual: android.widget.Scroller.isFinished -> boolean
        result = android.widget.Scroller.isFinished(v1);
        v1 = result;
        if (v1 != null) goto L_0044;
        v1 = 1;
        goto L_0046;
        v1 = 0;
        if (v1 == null) goto L_007e;
        v4 = v0.mIsScrollStarted; // boolean
        if (v4 == null) goto L_0060;
        v4 = v0.mScroller; // android.widget.Scroller
        // virtual: android.widget.Scroller.getCurrX -> int
        result = android.widget.Scroller.getCurrX(v4);
        v4 = result;
        goto L_006c;
        v4 = v0.mScroller; // android.widget.Scroller
        // virtual: android.widget.Scroller.getStartX -> int
        result = android.widget.Scroller.getStartX(v4);
        v4 = result;
        v5 = v0.mScroller; // android.widget.Scroller
        android.widget.Scroller.abortAnimation(v5);
        androidx.viewpager.widget.ViewPager.setScrollingCacheEnabled(v0, v2);
        goto L_0086;
        result = androidx.viewpager.widget.ViewPager.getScrollX(v18); // int
        v4 = result;
        result = androidx.viewpager.widget.ViewPager.getScrollY(v18); // int
        v11 = result;
        v12 = v19 - v4;
        v13 = v20 - v11;
        if (v12 != null) goto L_00b2;
        if (v13 != null) goto L_00b2;
        androidx.viewpager.widget.ViewPager.completeScroll(v0, v2);
        androidx.viewpager.widget.ViewPager.populate(v18);
        androidx.viewpager.widget.ViewPager.setScrollState(v0, v2);
        return;
        androidx.viewpager.widget.ViewPager.setScrollingCacheEnabled(v0, v3);
        v3 = 2;
        androidx.viewpager.widget.ViewPager.setScrollState(v0, v3);
        result = androidx.viewpager.widget.ViewPager.getClientWidth(v18); // int
        v3 = result;
        v14 = v3 / 2;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v12);
        v5 = result;
        v5 = (float) v5;
        v6 = 1.0f; // 0x3f800000
        v5 = v5 * v6;
        v7 = (float) v3;
        v5 /= v7;
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v6, v5);
        v15 = result;
        v5 = (float) v14;
        v7 = (float) v14;
        // virtual: androidx.viewpager.widget.ViewPager.distanceInfluenceForSnapDuration -> float
        result = androidx.viewpager.widget.ViewPager.distanceInfluenceForSnapDuration(v0, v15);
        v8 = result;
        v7 = v7 * v8;
        v16 = v5 + v7;
        result = java.lang.Math.abs(v21); // int
        v10 = result;
        if (v10 <= 0) goto L_012e;
        v5 = 1000.0f; // 0x447a0000
        v6 = (float) v10;
        v6 = v16 / v6;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v6);
        v6 = result;
        v6 = v6 * v5;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v6);
        v5 = result;
        v5 = v5 * 4;
        goto L_0166;
        v5 = (float) v3;
        v7 = v0.mAdapter; // androidx.viewpager.widget.PagerAdapter
        v8 = v0.mCurItem; // int
        // virtual: androidx.viewpager.widget.PagerAdapter.getPageWidth -> float
        result = androidx.viewpager.widget.PagerAdapter.getPageWidth(v7, v8);
        v7 = result;
        v5 = v5 * v7;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v12);
        v7 = result;
        v7 = (float) v7;
        v8 = v0.mPageMargin; // int
        v8 = (float) v8;
        v8 += v5;
        v7 /= v8;
        v6 += v7;
        v8 = 100.0f; // 0x42c80000
        v6 = v6 * v8;
        v6 = (int) v6;
        v5 = v6;
        v6 = 600;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v5, v6);
        v17 = result;
        v0.mIsScrollStarted = v2; // boolean
        v5 = v0.mScroller; // android.widget.Scroller
        v6 = v4;
        v7 = v11;
        v8 = v12;
        v9 = v13;
        v2 = v10;
        v10 = v17;
        android.widget.Scroller.startScroll(v5, v6, v7, v8, v9, v10);
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v18);
        return;
    }

    protected void method_36895() {
        v1 = this;
        v2 = v7;
        // super: android.view.ViewGroup.verifyDrawable -> boolean
        result = android.view.ViewGroup.verifyDrawable(v1, v2);
        v0 = result;
        if (v0 != null) goto L_0022;
        v0 = v1.mMarginDrawable; // android.graphics.drawable.Drawable
        if (v2 != v0) goto L_001e;
        goto L_0022;
        v0 = 0;
        goto L_0024;
        v0 = 1;
        return v0;
    }

}
