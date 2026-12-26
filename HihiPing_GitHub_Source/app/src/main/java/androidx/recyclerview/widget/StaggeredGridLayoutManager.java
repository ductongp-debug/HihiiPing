package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/StaggeredGridLayoutManager;
public class StaggeredGridLayoutManager extends androidx.recyclerview.widget.RecyclerView$LayoutManager implements androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider {

    // --- Static Fields ---
    static final boolean DEBUG;
    public static final int GAP_HANDLING_LAZY;
    public static final int GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS;
    public static final int GAP_HANDLING_NONE;
    public static final int HORIZONTAL;
    static final int INVALID_OFFSET;
    private static final float MAX_SCROLL_FACTOR;
    private static java.lang.String TAG;
    public static final int VERTICAL;

    // --- Instance Fields ---
    private final androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo mAnchorInfo;
    private final java.lang.Runnable mCheckForGapsRunnable;
    private int mFullSizeSpec;
    private int mGapStrategy;
    private boolean mLaidOutInvalidFullSpan;
    private boolean mLastLayoutFromEnd;
    private boolean mLastLayoutRTL;
    private final androidx.recyclerview.widget.LayoutState mLayoutState;
     androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup mLazySpanLookup;
    private int mOrientation;
    private androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState mPendingSavedState;
     int mPendingScrollPosition;
     int mPendingScrollPositionOffset;
    private int[] mPrefetchDistances;
     androidx.recyclerview.widget.OrientationHelper mPrimaryOrientation;
    private java.util.BitSet mRemainingSpans;
     boolean mReverseLayout;
     androidx.recyclerview.widget.OrientationHelper mSecondaryOrientation;
     boolean mShouldReverseLayout;
    private int mSizePerSpan;
    private boolean mSmoothScrollbarEnabled;
    private int mSpanCount;
     androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[] mSpans;
    private final android.graphics.Rect mTmpRect;

    static {
        v0 = "StaggeredGridLManager";
        androidx.recyclerview.widget.StaggeredGridLayoutManager.TAG = v0; // static java.lang.String
        return;
    }

    public void StaggeredGridLayoutManager(int p0, int p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v2 = /* new androidx.recyclerview.widget.RecyclerView$LayoutManager(); */ androidx.recyclerview.widget.RecyclerView$LayoutManager.<init>(v2);
        v0 = -1;
        v2.mSpanCount = v0; // int
        v1 = 0;
        v2.mReverseLayout = v1; // boolean
        v2.mShouldReverseLayout = v1; // boolean
        v2.mPendingScrollPosition = v0; // int
        v0 = -0.0f; // 0x80000000
        v2.mPendingScrollPositionOffset = v0; // int
        v0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup();
        v0 = /* new androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup(); */ androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.<init>(v0);
        v2.mLazySpanLookup = v0; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        v0 = 2;
        v2.mGapStrategy = v0; // int
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v2.mTmpRect = v0; // android.graphics.Rect
        v0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo();
        v0 = /* new androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo(v2); */ androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo.<init>(v0, v2);
        v2.mAnchorInfo = v0; // androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo
        v2.mLaidOutInvalidFullSpan = v1; // boolean
        v0 = 1;
        v2.mSmoothScrollbarEnabled = v0; // boolean
        v0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$1();
        v0 = /* new androidx.recyclerview.widget.StaggeredGridLayoutManager$1(v2); */ androidx.recyclerview.widget.StaggeredGridLayoutManager$1.<init>(v0, v2);
        v2.mCheckForGapsRunnable = v0; // java.lang.Runnable
        v2.mOrientation = v4; // int
        androidx.recyclerview.widget.StaggeredGridLayoutManager.setSpanCount(v2, v3);
        v0 = new androidx.recyclerview.widget.LayoutState();
        v0 = /* new androidx.recyclerview.widget.LayoutState(); */ androidx.recyclerview.widget.LayoutState.<init>(v0);
        v2.mLayoutState = v0; // androidx.recyclerview.widget.LayoutState
        androidx.recyclerview.widget.StaggeredGridLayoutManager.createOrientationHelpers(v2);
        return;
    }

    public void StaggeredGridLayoutManager(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v2 = /* new androidx.recyclerview.widget.RecyclerView$LayoutManager(); */ androidx.recyclerview.widget.RecyclerView$LayoutManager.<init>(v2);
        v0 = -1;
        v2.mSpanCount = v0; // int
        v1 = 0;
        v2.mReverseLayout = v1; // boolean
        v2.mShouldReverseLayout = v1; // boolean
        v2.mPendingScrollPosition = v0; // int
        v0 = -0.0f; // 0x80000000
        v2.mPendingScrollPositionOffset = v0; // int
        v0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup();
        v0 = /* new androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup(); */ androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.<init>(v0);
        v2.mLazySpanLookup = v0; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        v0 = 2;
        v2.mGapStrategy = v0; // int
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v2.mTmpRect = v0; // android.graphics.Rect
        v0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo();
        v0 = /* new androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo(v2); */ androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo.<init>(v0, v2);
        v2.mAnchorInfo = v0; // androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo
        v2.mLaidOutInvalidFullSpan = v1; // boolean
        v0 = 1;
        v2.mSmoothScrollbarEnabled = v0; // boolean
        v0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$1();
        v0 = /* new androidx.recyclerview.widget.StaggeredGridLayoutManager$1(v2); */ androidx.recyclerview.widget.StaggeredGridLayoutManager$1.<init>(v0, v2);
        v2.mCheckForGapsRunnable = v0; // java.lang.Runnable
        // static: androidx.recyclerview.widget.StaggeredGridLayoutManager.getProperties -> androidx.recyclerview.widget.RecyclerView$LayoutManager$Properties
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getProperties(v3, v4, v5, v6);
        v0 = result;
        v1 = v0.orientation; // int
        androidx.recyclerview.widget.StaggeredGridLayoutManager.setOrientation(v2, v1);
        v1 = v0.spanCount; // int
        androidx.recyclerview.widget.StaggeredGridLayoutManager.setSpanCount(v2, v1);
        v1 = v0.reverseLayout; // boolean
        androidx.recyclerview.widget.StaggeredGridLayoutManager.setReverseLayout(v2, v1);
        v1 = new androidx.recyclerview.widget.LayoutState();
        v1 = /* new androidx.recyclerview.widget.LayoutState(); */ androidx.recyclerview.widget.LayoutState.<init>(v1);
        v2.mLayoutState = v1; // androidx.recyclerview.widget.LayoutState
        androidx.recyclerview.widget.StaggeredGridLayoutManager.createOrientationHelpers(v2);
        return;
    }

    private void appendViewToAllSpans(android.view.View p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mSpanCount; // int
        v0 = v0 + -1;
        if (v0 < 0) goto L_0028;
        v1 = v2.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v1 = v0[v1];
        androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.appendToSpan(v1, v3);
        v0 = v0 + -1;
        goto L_0010;
        return;
    }

    private void applyPendingSavedState(androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        v0 = v0.mSpanOffsetsSize; // int
        if (v0 <= 0) goto L_00a6;
        v0 = v3.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        v0 = v0.mSpanOffsetsSize; // int
        v1 = v3.mSpanCount; // int
        if (v0 != v1) goto L_0090;
        v0 = 0;
        v1 = v3.mSpanCount; // int
        if (v0 >= v1) goto L_008e;
        v1 = v3.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v1 = v0[v1];
        androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.clear(v1);
        v1 = v3.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        v1 = v1.mSpanOffsets; // int[]
        v1 = v0[v1];
        v2 = -0.0f; // 0x80000000
        if (v1 == v2) goto L_007a;
        v2 = v3.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        v2 = v2.mAnchorLayoutFromEnd; // boolean
        if (v2 == null) goto L_006c;
        v2 = v3.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v2);
        v2 = result;
        v1 += v2;
        goto L_007a;
        v2 = v3.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v2);
        v2 = result;
        v1 += v2;
        v2 = v3.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v2 = v0[v2];
        androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.setLine(v2, v1);
        v0 = v0 + 1;
        goto L_0026;
        goto L_00a6;
        v0 = v3.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState.invalidateSpanInfo(v0);
        v0 = v3.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        v1 = v0.mVisibleAnchorPosition; // int
        v0.mAnchorPosition = v1; // int
        v0 = v3.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        v0 = v0.mLastLayoutRTL; // boolean
        v3.mLastLayoutRTL = v0; // boolean
        v0 = v3.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        v0 = v0.mReverseLayout; // boolean
        androidx.recyclerview.widget.StaggeredGridLayoutManager.setReverseLayout(v3, v0);
        androidx.recyclerview.widget.StaggeredGridLayoutManager.resolveShouldLayoutReverse(v3);
        v0 = v3.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        v0 = v0.mAnchorPosition; // int
        v1 = -1;
        if (v0 == v1) goto L_00ee;
        v0 = v3.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        v0 = v0.mAnchorPosition; // int
        v3.mPendingScrollPosition = v0; // int
        v0 = v3.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        v0 = v0.mAnchorLayoutFromEnd; // boolean
        v4.mLayoutFromEnd = v0; // boolean
        goto L_00f6;
        v0 = v3.mShouldReverseLayout; // boolean
        v4.mLayoutFromEnd = v0; // boolean
        v0 = v3.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        v0 = v0.mSpanLookupSize; // int
        v1 = 1;
        if (v0 <= v1) goto L_0124;
        v0 = v3.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        v1 = v3.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        v1 = v1.mSpanLookup; // int[]
        v0.mData = v1; // int[]
        v0 = v3.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        v1 = v3.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        v1 = v1.mFullSpanItems; // java.util.List
        v0.mFullSpanItems = v1; // java.util.List
        return;
    }

    private void attachViewToSpans(android.view.View p0, androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams p1, androidx.recyclerview.widget.LayoutState p2) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v0 = v5.mLayoutDirection; // int
        v1 = 1;
        if (v0 != v1) goto L_0036;
        v0 = v4.mFullSpan; // boolean
        if (v0 == null) goto L_002a;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.appendViewToAllSpans(v2, v3);
        goto L_0050;
        v0 = v4.mSpan; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span
        androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.appendToSpan(v0, v3);
        goto L_0050;
        v0 = v4.mFullSpan; // boolean
        if (v0 == null) goto L_0046;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.prependViewToAllSpans(v2, v3);
        goto L_0050;
        v0 = v4.mSpan; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span
        androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.prependToSpan(v0, v3);
        return;
    }

    private int calculateScrollDirectionForPosition(int p0) {
        v5 = this;
        v6 = p0;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v5);
        v0 = result;
        v1 = -1;
        v2 = 1;
        if (v0 != null) goto L_0024;
        v0 = v5.mShouldReverseLayout; // boolean
        if (v0 == null) goto L_0022;
        v1 = 1;
        return v1;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getFirstChildPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getFirstChildPosition(v5);
        v0 = result;
        if (v6 >= v0) goto L_0034;
        v3 = 1;
        goto L_0036;
        v3 = 0;
        v4 = v5.mShouldReverseLayout; // boolean
        if (v3 == v4) goto L_0040;
        goto L_0042;
        v1 = 1;
        return v1;
    }

    private boolean checkSpanForGap(androidx.recyclerview.widget.StaggeredGridLayoutManager$Span p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mShouldReverseLayout; // boolean
        v1 = 0;
        if (v0 == null) goto L_005c;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine(v4);
        v0 = result;
        v2 = v3.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v2);
        v2 = result;
        if (v0 >= v2) goto L_0096;
        v0 = v4.mViews; // java.util.ArrayList
        v1 = v4.mViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v1 = v1 + -1;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v1);
        v0 = result;
        v0 = (android.view.View) v0;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getLayoutParams -> androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getLayoutParams(v4, v0);
        v1 = result;
        v2 = v1.mFullSpan; // boolean
        v2 = v2 ^ 1;
        return v2;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine(v4);
        v0 = result;
        v2 = v3.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v2);
        v2 = result;
        if (v0 <= v2) goto L_0096;
        v0 = v4.mViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v1);
        v0 = result;
        v0 = (android.view.View) v0;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getLayoutParams -> androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getLayoutParams(v4, v0);
        v1 = result;
        v2 = v1.mFullSpan; // boolean
        v2 = v2 ^ 1;
        return v2;
        return v1;
    }

    private int computeScrollExtent(androidx.recyclerview.widget.RecyclerView$State p0) {
        v7 = this;
        v8 = p0;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v7);
        v0 = result;
        if (v0 != null) goto L_0018;
        v0 = 0;
        return v0;
        v2 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        v0 = v7.mSmoothScrollbarEnabled; // boolean
        v0 = v0 ^ 1;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemClosestToStart -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemClosestToStart(v7, v0);
        v3 = result;
        v0 = v7.mSmoothScrollbarEnabled; // boolean
        v0 = v0 ^ 1;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemClosestToEnd -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemClosestToEnd(v7, v0);
        v4 = result;
        v6 = v7.mSmoothScrollbarEnabled; // boolean
        v1 = v8;
        v5 = v7;
        result = androidx.recyclerview.widget.ScrollbarHelper.computeScrollExtent(v1, v2, v3, v4, v5, v6); // int
        v0 = result;
        return v0;
    }

    private int computeScrollOffset(androidx.recyclerview.widget.RecyclerView$State p0) {
        v8 = this;
        v9 = p0;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v8);
        v0 = result;
        if (v0 != null) goto L_0018;
        v0 = 0;
        return v0;
        v2 = v8.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        v0 = v8.mSmoothScrollbarEnabled; // boolean
        v0 = v0 ^ 1;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemClosestToStart -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemClosestToStart(v8, v0);
        v3 = result;
        v0 = v8.mSmoothScrollbarEnabled; // boolean
        v0 = v0 ^ 1;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemClosestToEnd -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemClosestToEnd(v8, v0);
        v4 = result;
        v6 = v8.mSmoothScrollbarEnabled; // boolean
        v7 = v8.mShouldReverseLayout; // boolean
        v1 = v9;
        v5 = v8;
        result = androidx.recyclerview.widget.ScrollbarHelper.computeScrollOffset(v1, v2, v3, v4, v5, v6, v7); // int
        v0 = result;
        return v0;
    }

    private int computeScrollRange(androidx.recyclerview.widget.RecyclerView$State p0) {
        v7 = this;
        v8 = p0;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v7);
        v0 = result;
        if (v0 != null) goto L_0018;
        v0 = 0;
        return v0;
        v2 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        v0 = v7.mSmoothScrollbarEnabled; // boolean
        v0 = v0 ^ 1;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemClosestToStart -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemClosestToStart(v7, v0);
        v3 = result;
        v0 = v7.mSmoothScrollbarEnabled; // boolean
        v0 = v0 ^ 1;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemClosestToEnd -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemClosestToEnd(v7, v0);
        v4 = result;
        v6 = v7.mSmoothScrollbarEnabled; // boolean
        v1 = v8;
        v5 = v7;
        result = androidx.recyclerview.widget.ScrollbarHelper.computeScrollRange(v1, v2, v3, v4, v5, v6); // int
        v0 = result;
        return v0;
    }

    private int convertFocusDirectionToLayoutDirection(int p0) {
        v4 = this;
        v5 = p0;
        v0 = -1;
        v1 = -0.0f; // 0x80000000
        v2 = 1;
        switch (v5) { /* packed/sparse-switch */ }
        return v1;
        v0 = v4.mOrientation; // int
        if (v0 != v2) goto L_0022;
        v1 = 1;
        return v1;
        v0 = v4.mOrientation; // int
        if (v0 != null) goto L_002e;
        v1 = 1;
        return v1;
        v3 = v4.mOrientation; // int
        if (v3 != v2) goto L_003a;
        goto L_003e;
        v0 = -0.0f; // 0x80000000
        return v0;
        v2 = v4.mOrientation; // int
        if (v2 != null) goto L_004a;
        goto L_004e;
        v0 = -0.0f; // 0x80000000
        return v0;
        v1 = v4.mOrientation; // int
        if (v1 != v2) goto L_005a;
        return v2;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.isLayoutRTL -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.isLayoutRTL(v4);
        v1 = result;
        if (v1 == null) goto L_0068;
        return v0;
        return v2;
        v1 = v4.mOrientation; // int
        if (v1 != v2) goto L_0074;
        return v0;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.isLayoutRTL -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.isLayoutRTL(v4);
        v1 = result;
        if (v1 == null) goto L_0082;
        return v2;
        return v0;
        v0 = v0;
        v0 = v0;
        return v0;
        v0 = v0.length;
        // op_0x42
        v0 = (float) v0;
        v0 = cmpl-float(v0, v0);
        v0 = (v0 instanceof byte) ? 1 : 0;
        v0 = 2814749768155136L;
        v0 = v0;
    }

    private androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem createFullSpanItemFromEnd(int p0) {
        v4 = this;
        v5 = p0;
        v0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem();
        v0 = /* new androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem(); */ androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.<init>(v0);
        v1 = v4.mSpanCount; // int
        v1 = new int[v1];
        v0.mGapPerSpan = v1; // int[]
        v1 = 0;
        v2 = v4.mSpanCount; // int
        if (v1 >= v2) goto L_004a;
        v2 = v0.mGapPerSpan; // int[]
        v3 = v4.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v3 = v0[v3];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine(v3, v5);
        v3 = result;
        v3 = v5 - v3;
        v0[v2] = v3;
        v1 = v1 + 1;
        goto L_0020;
        return v0;
    }

    private androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem createFullSpanItemFromStart(int p0) {
        v4 = this;
        v5 = p0;
        v0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem();
        v0 = /* new androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem(); */ androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.<init>(v0);
        v1 = v4.mSpanCount; // int
        v1 = new int[v1];
        v0.mGapPerSpan = v1; // int[]
        v1 = 0;
        v2 = v4.mSpanCount; // int
        if (v1 >= v2) goto L_0048;
        v2 = v0.mGapPerSpan; // int[]
        v3 = v4.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v3 = v0[v3];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine(v3, v5);
        v3 = result;
        v3 -= v5;
        v0[v2] = v3;
        v1 = v1 + 1;
        goto L_0020;
        return v0;
    }

    private void createOrientationHelpers() {
        v1 = this;
        v0 = v1.mOrientation; // int
        // static: androidx.recyclerview.widget.OrientationHelper.createOrientationHelper -> androidx.recyclerview.widget.OrientationHelper
        result = androidx.recyclerview.widget.OrientationHelper.createOrientationHelper(v1, v0);
        v0 = result;
        v1.mPrimaryOrientation = v0; // androidx.recyclerview.widget.OrientationHelper
        v0 = v1.mOrientation; // int
        v0 = v0 - 1;
        // static: androidx.recyclerview.widget.OrientationHelper.createOrientationHelper -> androidx.recyclerview.widget.OrientationHelper
        result = androidx.recyclerview.widget.OrientationHelper.createOrientationHelper(v1, v0);
        v0 = result;
        v1.mSecondaryOrientation = v0; // androidx.recyclerview.widget.OrientationHelper
        return;
    }

    private int fill(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.LayoutState p1, androidx.recyclerview.widget.RecyclerView$State p2) {
        v22 = this;
        v23 = p0;
        v24 = p1;
        v25 = p2;
        v6 = v22;
        v7 = v23;
        v8 = v24;
        v0 = v6.mRemainingSpans; // java.util.BitSet
        v1 = v6.mSpanCount; // int
        v9 = 0;
        v10 = 1;
        java.util.BitSet.set(v0, v9, v1, v10);
        v0 = v6.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v0 = v0.mInfinite; // boolean
        if (v0 == null) goto L_0054;
        v0 = v8.mLayoutDirection; // int
        if (v0 != v10) goto L_004c;
        v0 = 2147483647;
        v11 = v0;
        goto L_0076;
        v0 = -0.0f; // 0x80000000
        v11 = v0;
        goto L_0076;
        v0 = v8.mLayoutDirection; // int
        if (v0 != v10) goto L_006a;
        v0 = v8.mEndLine; // int
        v1 = v8.mAvailable; // int
        v0 += v1;
        v11 = v0;
        goto L_0076;
        v0 = v8.mStartLine; // int
        v1 = v8.mAvailable; // int
        v0 -= v1;
        v11 = v0;
        v0 = v8.mLayoutDirection; // int
        androidx.recyclerview.widget.StaggeredGridLayoutManager.updateAllRemainingSpans(v6, v0, v11);
        v0 = v6.mShouldReverseLayout; // boolean
        if (v0 == null) goto L_0096;
        v0 = v6.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v0);
        v0 = result;
        goto L_00a2;
        v0 = v6.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v0);
        v0 = result;
        v12 = v0;
        v0 = 0;
        v13 = v0;
        result = androidx.recyclerview.widget.LayoutState.hasMore(v24, v25); // boolean
        v0 = result;
        v1 = -1;
        if (v0 == null) goto L_03f4;
        v0 = v6.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v0 = v0.mInfinite; // boolean
        if (v0 != null) goto L_00da;
        v0 = v6.mRemainingSpans; // java.util.BitSet
        // virtual: java.util.BitSet.isEmpty -> boolean
        result = java.util.BitSet.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_00d4;
        goto L_00da;
        v2 = 0;
        goto L_03f6;
        // virtual: androidx.recyclerview.widget.LayoutState.next -> android.view.View
        result = androidx.recyclerview.widget.LayoutState.next(v8, v7);
        v14 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v14);
        v0 = result;
        v15 = v0;
        v15 = (androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) v0;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.getViewLayoutPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.getViewLayoutPosition(v15);
        v5 = result;
        v0 = v6.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.getSpan -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.getSpan(v0, v5);
        v4 = result;
        if (v4 != v1) goto L_010c;
        v0 = 1;
        goto L_010e;
        v0 = 0;
        v16 = v0;
        if (v16 == null) goto L_013e;
        v0 = v15.mFullSpan; // boolean
        if (v0 == null) goto L_0128;
        v0 = v6.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v0 = v0[v0];
        goto L_0130;
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.getNextSpan -> androidx.recyclerview.widget.StaggeredGridLayoutManager$Span
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getNextSpan(v6, v8);
        v0 = result;
        v2 = v6.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.setSpan(v2, v5, v0);
        v3 = v0;
        goto L_0148;
        v0 = v6.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v0 = v0[v0];
        v3 = v0;
        v15.mSpan = v3; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span
        v0 = v8.mLayoutDirection; // int
        if (v0 != v10) goto L_015c;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.addView(v6, v14);
        goto L_0162;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.addView(v6, v14, v9);
        androidx.recyclerview.widget.StaggeredGridLayoutManager.measureChildWithDecorationsAndMargin(v6, v14, v15, v9);
        v0 = v8.mLayoutDirection; // int
        if (v0 != v10) goto L_01c2;
        v0 = v15.mFullSpan; // boolean
        if (v0 == null) goto L_0182;
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.getMaxEnd -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getMaxEnd(v6, v12);
        v0 = result;
        goto L_018a;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine(v3, v12);
        v0 = result;
        v2 = v6.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement(v2, v14);
        v2 = result;
        v2 += v0;
        if (v16 == null) goto L_0214;
        v9 = v15.mFullSpan; // boolean
        if (v9 == null) goto L_0214;
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.createFullSpanItemFromEnd -> androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.createFullSpanItemFromEnd(v6, v0);
        v9 = result;
        v9.mGapDir = v1; // int
        v9.mPosition = v5; // int
        v1 = v6.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.addFullSpanItem(v1, v9);
        goto L_0214;
        v0 = v15.mFullSpan; // boolean
        if (v0 == null) goto L_01d4;
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.getMinStart -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getMinStart(v6, v12);
        v0 = result;
        goto L_01dc;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine(v3, v12);
        v0 = result;
        v2 = v0;
        v0 = v6.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement(v0, v14);
        v0 = result;
        v0 = v2 - v0;
        if (v16 == null) goto L_0214;
        v1 = v15.mFullSpan; // boolean
        if (v1 == null) goto L_0214;
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.createFullSpanItemFromStart -> androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.createFullSpanItemFromStart(v6, v2);
        v1 = result;
        v1.mGapDir = v10; // int
        v1.mPosition = v5; // int
        v9 = v6.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.addFullSpanItem(v9, v1);
        v9 = v0;
        v18 = v2;
        v0 = v15.mFullSpan; // boolean
        if (v0 == null) goto L_0270;
        v0 = v8.mItemDirection; // int
        v1 = -1;
        if (v0 != v1) goto L_0270;
        if (v16 == null) goto L_0236;
        v6.mLaidOutInvalidFullSpan = v10; // boolean
        goto L_0270;
        v0 = v8.mLayoutDirection; // int
        if (v0 != v10) goto L_024a;
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.areAllEndsEqual(v22); // boolean
        v0 = result;
        v0 ^= v10;
        goto L_0254;
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.areAllStartsEqual(v22); // boolean
        v0 = result;
        v0 ^= v10;
        if (v0 == null) goto L_0270;
        v1 = v6.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.getFullSpanItem -> androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.getFullSpanItem(v1, v5);
        v1 = result;
        if (v1 == null) goto L_026c;
        v1.mHasUnwantedGapAfter = v10; // boolean
        v6.mLaidOutInvalidFullSpan = v10; // boolean
        androidx.recyclerview.widget.StaggeredGridLayoutManager.attachViewToSpans(v6, v14, v15, v8);
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.isLayoutRTL(v22); // boolean
        v0 = result;
        if (v0 == null) goto L_02de;
        v0 = v6.mOrientation; // int
        if (v0 != v10) goto L_02de;
        v0 = v15.mFullSpan; // boolean
        if (v0 == null) goto L_02a0;
        v0 = v6.mSecondaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v0);
        v0 = result;
        goto L_02c2;
        v0 = v6.mSecondaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v0);
        v0 = result;
        v1 = v6.mSpanCount; // int
        v1 -= v10;
        v2 = v3.mIndex; // int
        v1 -= v2;
        v2 = v6.mSizePerSpan; // int
        v1 = v1 * v2;
        v0 -= v1;
        v1 = v6.mSecondaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement(v1, v14);
        v1 = result;
        v1 = v0 - v1;
        v17 = v0;
        v19 = v1;
        goto L_0326;
        v0 = v15.mFullSpan; // boolean
        if (v0 == null) goto L_02f4;
        v0 = v6.mSecondaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v0);
        v0 = result;
        goto L_030e;
        v0 = v3.mIndex; // int
        v1 = v6.mSizePerSpan; // int
        v0 = v0 * v1;
        v1 = v6.mSecondaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v1);
        v1 = result;
        v0 += v1;
        v1 = v0;
        v0 = v6.mSecondaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement(v0, v14);
        v0 = result;
        v0 += v1;
        v17 = v0;
        v19 = v1;
        v0 = v6.mOrientation; // int
        if (v0 != v10) goto L_0354;
        v0 = v22;
        v1 = v14;
        v2 = v19;
        v10 = v3;
        v3 = v9;
        v20 = v4;
        v4 = v17;
        v21 = v5;
        v5 = v18;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.layoutDecoratedWithMargins(v0, v1, v2, v3, v4, v5);
        goto L_0378;
        v10 = v3;
        v20 = v4;
        v21 = v5;
        v0 = v22;
        v1 = v14;
        v2 = v9;
        v3 = v19;
        v4 = v18;
        v5 = v17;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.layoutDecoratedWithMargins(v0, v1, v2, v3, v4, v5);
        v0 = v15.mFullSpan; // boolean
        if (v0 == null) goto L_0390;
        v0 = v6.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v0 = v0.mLayoutDirection; // int
        androidx.recyclerview.widget.StaggeredGridLayoutManager.updateAllRemainingSpans(v6, v0, v11);
        goto L_039e;
        v0 = v6.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v0 = v0.mLayoutDirection; // int
        androidx.recyclerview.widget.StaggeredGridLayoutManager.updateRemainingSpans(v6, v10, v0, v11);
        v0 = v6.mLayoutState; // androidx.recyclerview.widget.LayoutState
        androidx.recyclerview.widget.StaggeredGridLayoutManager.recycle(v6, v7, v0);
        v0 = v6.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v0 = v0.mStopInFocusable; // boolean
        if (v0 == null) goto L_03e8;
        // virtual: android.view.View.hasFocusable -> boolean
        result = android.view.View.hasFocusable(v14);
        v0 = result;
        if (v0 == null) goto L_03e8;
        v0 = v15.mFullSpan; // boolean
        if (v0 == null) goto L_03d6;
        v0 = v6.mRemainingSpans; // java.util.BitSet
        java.util.BitSet.clear(v0);
        v2 = 0;
        goto L_03ea;
        v0 = v6.mRemainingSpans; // java.util.BitSet
        v1 = v10.mIndex; // int
        v2 = 0;
        java.util.BitSet.set(v0, v1, v2);
        goto L_03ea;
        v2 = 0;
        v13 = 1;
        v9 = 0;
        v10 = 1;
        goto L_00a8;
        v2 = 0;
        if (v13 != null) goto L_0404;
        v0 = v6.mLayoutState; // androidx.recyclerview.widget.LayoutState
        androidx.recyclerview.widget.StaggeredGridLayoutManager.recycle(v6, v7, v0);
        v0 = v6.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v0 = v0.mLayoutDirection; // int
        v1 = -1;
        if (v0 != v1) goto L_0436;
        v0 = v6.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v0);
        v0 = result;
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.getMinStart -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getMinStart(v6, v0);
        v0 = result;
        v1 = v6.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v1);
        v1 = result;
        v1 -= v0;
        goto L_045a;
        v0 = v6.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v0);
        v0 = result;
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.getMaxEnd -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getMaxEnd(v6, v0);
        v0 = result;
        v1 = v6.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v1);
        v1 = result;
        v1 = v0 - v1;
        if (v1 <= 0) goto L_046c;
        v0 = v8.mAvailable; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v0, v1);
        v9 = result;
        goto L_046e;
        v9 = 0;
        return v9;
    }

    private int findFirstReferenceChildPosition(int p0) {
        v4 = this;
        v5 = p0;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v4);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0036;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt(v4, v1);
        v2 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getPosition(v4, v2);
        v3 = result;
        if (v3 < 0) goto L_0030;
        if (v3 >= v5) goto L_0030;
        return v3;
        v1 = v1 + 1;
        goto L_0012;
        v1 = 0;
        return v1;
    }

    private int findLastReferenceChildPosition(int p0) {
        v3 = this;
        v4 = p0;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v3);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_0038;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt(v3, v0);
        v1 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getPosition(v3, v1);
        v2 = result;
        if (v2 < 0) goto L_0032;
        if (v2 >= v4) goto L_0032;
        return v2;
        v0 = v0 + -1;
        goto L_0014;
        v0 = 0;
        return v0;
    }

    private void fixEndGap(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, boolean p2) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v0 = -0.0f; // 0x80000000
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.getMaxEnd -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getMaxEnd(v4, v0);
        v1 = result;
        if (v1 != v0) goto L_0022;
        return;
        v0 = v4.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v0);
        v0 = result;
        v0 -= v1;
        if (v0 <= 0) goto L_0056;
        v2 = -v0;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.scrollBy -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.scrollBy(v4, v2, v5, v6);
        v2 = result;
        v2 = -v2;
        v0 -= v2;
        if (v7 == null) goto L_0054;
        if (v0 <= 0) goto L_0054;
        v3 = v4.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        androidx.recyclerview.widget.OrientationHelper.offsetChildren(v3, v0);
        return;
        return;
    }

    private void fixStartGap(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, boolean p2) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v0 = 2147483647;
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.getMinStart -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getMinStart(v5, v0);
        v1 = result;
        if (v1 != v0) goto L_0024;
        return;
        v0 = v5.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v0);
        v0 = result;
        v0 = v1 - v0;
        if (v0 <= 0) goto L_0058;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.scrollBy -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.scrollBy(v5, v0, v6, v7);
        v2 = result;
        v0 -= v2;
        if (v8 == null) goto L_0056;
        if (v0 <= 0) goto L_0056;
        v3 = v5.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        v4 = -v0;
        androidx.recyclerview.widget.OrientationHelper.offsetChildren(v3, v4);
        return;
        return;
    }

    private int getMaxEnd(int p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v1 = 0;
        v0 = v0[v0];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine(v0, v4);
        v0 = result;
        v1 = 1;
        v2 = v3.mSpanCount; // int
        if (v1 >= v2) goto L_0040;
        v2 = v3.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v2 = v0[v2];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine(v2, v4);
        v2 = result;
        if (v2 <= v0) goto L_003a;
        v0 = v2;
        v1 = v1 + 1;
        goto L_001c;
        return v0;
    }

    private int getMaxStart(int p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v1 = 0;
        v0 = v0[v0];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine(v0, v4);
        v0 = result;
        v1 = 1;
        v2 = v3.mSpanCount; // int
        if (v1 >= v2) goto L_0040;
        v2 = v3.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v2 = v0[v2];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine(v2, v4);
        v2 = result;
        if (v2 <= v0) goto L_003a;
        v0 = v2;
        v1 = v1 + 1;
        goto L_001c;
        return v0;
    }

    private int getMinEnd(int p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v1 = 0;
        v0 = v0[v0];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine(v0, v4);
        v0 = result;
        v1 = 1;
        v2 = v3.mSpanCount; // int
        if (v1 >= v2) goto L_0040;
        v2 = v3.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v2 = v0[v2];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine(v2, v4);
        v2 = result;
        if (v2 >= v0) goto L_003a;
        v0 = v2;
        v1 = v1 + 1;
        goto L_001c;
        return v0;
    }

    private int getMinStart(int p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v1 = 0;
        v0 = v0[v0];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine(v0, v4);
        v0 = result;
        v1 = 1;
        v2 = v3.mSpanCount; // int
        if (v1 >= v2) goto L_0040;
        v2 = v3.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v2 = v0[v2];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine(v2, v4);
        v2 = result;
        if (v2 >= v0) goto L_003a;
        v0 = v2;
        v1 = v1 + 1;
        goto L_001c;
        return v0;
    }

    private androidx.recyclerview.widget.StaggeredGridLayoutManager$Span getNextSpan(androidx.recyclerview.widget.LayoutState p0) {
        v10 = this;
        v11 = p0;
        v0 = v11.mLayoutDirection; // int
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.preferLastSpan -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.preferLastSpan(v10, v0);
        v0 = result;
        v1 = 1;
        if (v0 == null) goto L_0026;
        v2 = v10.mSpanCount; // int
        v2 -= v1;
        v3 = -1;
        v4 = -1;
        goto L_002e;
        v2 = 0;
        v3 = v10.mSpanCount; // int
        v4 = 1;
        v5 = v11.mLayoutDirection; // int
        if (v5 != v1) goto L_006e;
        v1 = 0;
        v5 = 2147483647;
        v6 = v10.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v6);
        v6 = result;
        v7 = v2;
        if (v7 == v3) goto L_006c;
        v8 = v10.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v8 = v0[v8];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine(v8, v6);
        v9 = result;
        if (v9 >= v5) goto L_0068;
        v1 = v8;
        v5 = v9;
        v7 += v4;
        goto L_004c;
        return v1;
        v1 = 0;
        v5 = -0.0f; // 0x80000000
        v6 = v10.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v6);
        v6 = result;
        v7 = v2;
        if (v7 == v3) goto L_00a2;
        v8 = v10.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v8 = v0[v8];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine(v8, v6);
        v9 = result;
        if (v9 <= v5) goto L_009e;
        v1 = v8;
        v5 = v9;
        v7 += v4;
        goto L_0082;
        return v1;
    }

    private void handleUpdate(int p0, int p1, int p2) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v0 = v5.mShouldReverseLayout; // boolean
        if (v0 == null) goto L_0022;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getLastChildPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getLastChildPosition(v5);
        v0 = result;
        goto L_002a;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getFirstChildPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getFirstChildPosition(v5);
        v0 = result;
        v1 = 8;
        if (v8 != v1) goto L_0046;
        if (v6 >= v7) goto L_003e;
        v1 = v7 + 1;
        v2 = v6;
        goto L_004c;
        v1 = v6 + 1;
        v2 = v7;
        goto L_004c;
        v2 = v6;
        v1 = v6 + v7;
        v3 = v5.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.invalidateAfter -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.invalidateAfter(v3, v2);
        switch (v8) { /* packed/sparse-switch */ }
        goto L_008e;
        v3 = v5.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        v4 = 1;
        androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.offsetForRemoval(v3, v6, v4);
        v3 = v5.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.offsetForAddition(v3, v7, v4);
        goto L_008e;
        v3 = v5.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.offsetForRemoval(v3, v6, v7);
        goto L_008e;
        v3 = v5.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.offsetForAddition(v3, v6, v7);
        if (v1 > v0) goto L_0094;
        return;
        v3 = v5.mShouldReverseLayout; // boolean
        if (v3 == null) goto L_00a6;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getFirstChildPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getFirstChildPosition(v5);
        v3 = result;
        goto L_00ae;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getLastChildPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getLastChildPosition(v5);
        v3 = result;
        if (v2 > v3) goto L_00b8;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.requestLayout(v5);
        return;
        v1 = v0;
        v0 = v0;
        v0 = v0;
        v0 = 0L;
        return v0;
        v0 = v0;
    }

    private void measureChildWithDecorationsAndMargin(android.view.View p0, int p1, int p2, boolean p3) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v8 = p3;
        v0 = v4.mTmpRect; // android.graphics.Rect
        androidx.recyclerview.widget.StaggeredGridLayoutManager.calculateItemDecorationsForChild(v4, v5, v0);
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v5);
        v0 = result;
        v0 = (androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) v0;
        v1 = v0.leftMargin; // int
        v2 = v4.mTmpRect; // android.graphics.Rect
        v2 = v2.left; // int
        v1 += v2;
        v2 = v0.rightMargin; // int
        v3 = v4.mTmpRect; // android.graphics.Rect
        v3 = v3.right; // int
        v2 += v3;
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.updateSpecWithExtra -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.updateSpecWithExtra(v4, v6, v1, v2);
        v6 = result;
        v1 = v0.topMargin; // int
        v2 = v4.mTmpRect; // android.graphics.Rect
        v2 = v2.top; // int
        v1 += v2;
        v2 = v0.bottomMargin; // int
        v3 = v4.mTmpRect; // android.graphics.Rect
        v3 = v3.bottom; // int
        v2 += v3;
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.updateSpecWithExtra -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.updateSpecWithExtra(v4, v7, v1, v2);
        v7 = result;
        if (v8 == null) goto L_0080;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.shouldReMeasureChild -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.shouldReMeasureChild(v4, v5, v6, v7, v0);
        v1 = result;
        goto L_0088;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.shouldMeasureChild -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.shouldMeasureChild(v4, v5, v6, v7, v0);
        v1 = result;
        if (v1 == null) goto L_0094;
        android.view.View.measure(v5, v6, v7);
        return;
    }

    private void measureChildWithDecorationsAndMargin(android.view.View p0, androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams p1, boolean p2) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v0 = v8.mFullSpan; // boolean
        v1 = 1;
        if (v0 == null) goto L_0098;
        v0 = v6.mOrientation; // int
        if (v0 != v1) goto L_005c;
        v0 = v6.mFullSizeSpec; // int
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getHeight -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getHeight(v6);
        v2 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getHeightMode -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getHeightMode(v6);
        v3 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingTop -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingTop(v6);
        v4 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingBottom -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingBottom(v6);
        v5 = result;
        v4 += v5;
        v5 = v8.height; // int
        // static: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildMeasureSpec -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildMeasureSpec(v2, v3, v4, v5, v1);
        v1 = result;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.measureChildWithDecorationsAndMargin(v6, v7, v0, v1, v9);
        goto L_013e;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getWidth -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getWidth(v6);
        v0 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getWidthMode -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getWidthMode(v6);
        v2 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingLeft -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingLeft(v6);
        v3 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingRight -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingRight(v6);
        v4 = result;
        v3 += v4;
        v4 = v8.width; // int
        // static: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildMeasureSpec -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildMeasureSpec(v0, v2, v3, v4, v1);
        v0 = result;
        v1 = v6.mFullSizeSpec; // int
        androidx.recyclerview.widget.StaggeredGridLayoutManager.measureChildWithDecorationsAndMargin(v6, v7, v0, v1, v9);
        goto L_013e;
        v0 = v6.mOrientation; // int
        v2 = 0;
        if (v0 != v1) goto L_00f0;
        v0 = v6.mSizePerSpan; // int
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getWidthMode -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getWidthMode(v6);
        v3 = result;
        v4 = v8.width; // int
        // static: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildMeasureSpec -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildMeasureSpec(v0, v3, v2, v4, v2);
        v0 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getHeight -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getHeight(v6);
        v2 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getHeightMode -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getHeightMode(v6);
        v3 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingTop -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingTop(v6);
        v4 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingBottom -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingBottom(v6);
        v5 = result;
        v4 += v5;
        v5 = v8.height; // int
        // static: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildMeasureSpec -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildMeasureSpec(v2, v3, v4, v5, v1);
        v1 = result;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.measureChildWithDecorationsAndMargin(v6, v7, v0, v1, v9);
        goto L_013e;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getWidth -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getWidth(v6);
        v0 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getWidthMode -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getWidthMode(v6);
        v3 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingLeft -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingLeft(v6);
        v4 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingRight -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingRight(v6);
        v5 = result;
        v4 += v5;
        v5 = v8.width; // int
        // static: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildMeasureSpec -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildMeasureSpec(v0, v3, v4, v5, v1);
        v0 = result;
        v1 = v6.mSizePerSpan; // int
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getHeightMode -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getHeightMode(v6);
        v3 = result;
        v4 = v8.height; // int
        // static: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildMeasureSpec -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildMeasureSpec(v1, v3, v2, v4, v2);
        v1 = result;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.measureChildWithDecorationsAndMargin(v6, v7, v0, v1, v9);
        return;
    }

    private void onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, boolean p2) {
        v9 = this;
        v10 = p0;
        v11 = p1;
        v12 = p2;
        v0 = v9.mAnchorInfo; // androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo
        v1 = v9.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        v2 = -1;
        if (v1 != null) goto L_0026;
        v1 = v9.mPendingScrollPosition; // int
        if (v1 == v2) goto L_0040;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v11);
        v1 = result;
        if (v1 != null) goto L_0040;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.removeAndRecycleAllViews(v9, v10);
        androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo.reset(v0);
        return;
        v1 = v0.mValid; // boolean
        v3 = 0;
        v4 = 1;
        if (v1 == null) goto L_0062;
        v1 = v9.mPendingScrollPosition; // int
        if (v1 != v2) goto L_0062;
        v1 = v9.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        if (v1 == null) goto L_005e;
        goto L_0062;
        v1 = 0;
        goto L_0064;
        v1 = 1;
        if (v1 == null) goto L_0096;
        androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo.reset(v0);
        v5 = v9.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        if (v5 == null) goto L_007e;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.applyPendingSavedState(v9, v0);
        goto L_008c;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.resolveShouldLayoutReverse(v9);
        v5 = v9.mShouldReverseLayout; // boolean
        v0.mLayoutFromEnd = v5; // boolean
        androidx.recyclerview.widget.StaggeredGridLayoutManager.updateAnchorInfoForLayout(v9, v11, v0);
        v0.mValid = v4; // boolean
        v5 = v9.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        if (v5 != null) goto L_00d0;
        v5 = v9.mPendingScrollPosition; // int
        if (v5 != v2) goto L_00d0;
        v5 = v0.mLayoutFromEnd; // boolean
        v6 = v9.mLastLayoutFromEnd; // boolean
        if (v5 != v6) goto L_00c2;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.isLayoutRTL -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.isLayoutRTL(v9);
        v5 = result;
        v6 = v9.mLastLayoutRTL; // boolean
        if (v5 == v6) goto L_00d0;
        v5 = v9.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.clear(v5);
        v0.mInvalidateOffsets = v4; // boolean
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v9);
        v5 = result;
        if (v5 <= 0) goto L_01a8;
        v5 = v9.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        if (v5 == null) goto L_00ec;
        v5 = v5.mSpanOffsetsSize; // int
        if (v5 >= v4) goto L_01a8;
        v5 = v0.mInvalidateOffsets; // boolean
        if (v5 == null) goto L_0132;
        v5 = 0;
        v6 = v9.mSpanCount; // int
        if (v5 >= v6) goto L_0130;
        v6 = v9.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v6 = v0[v6];
        androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.clear(v6);
        v6 = v0.mOffset; // int
        v7 = -0.0f; // 0x80000000
        if (v6 == v7) goto L_012a;
        v6 = v9.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v6 = v0[v6];
        v7 = v0.mOffset; // int
        androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.setLine(v6, v7);
        v5 = v5 + 1;
        goto L_00f6;
        goto L_01a8;
        if (v1 != null) goto L_0174;
        v5 = v9.mAnchorInfo; // androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo
        v5 = v5.mSpanReferenceLines; // int[]
        if (v5 != null) goto L_0144;
        goto L_0174;
        v5 = 0;
        v6 = v9.mSpanCount; // int
        if (v5 >= v6) goto L_01a8;
        v6 = v9.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v6 = v0[v6];
        androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.clear(v6);
        v7 = v9.mAnchorInfo; // androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo
        v7 = v7.mSpanReferenceLines; // int[]
        v7 = v0[v7];
        androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.setLine(v6, v7);
        v5 = v5 + 1;
        goto L_0146;
        v5 = 0;
        v6 = v9.mSpanCount; // int
        if (v5 >= v6) goto L_019a;
        v6 = v9.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v6 = v0[v6];
        v7 = v9.mShouldReverseLayout; // boolean
        v8 = v0.mOffset; // int
        androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.cacheReferenceLineAndClear(v6, v7, v8);
        v5 = v5 + 1;
        goto L_0176;
        v5 = v9.mAnchorInfo; // androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo
        v6 = v9.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo.saveSpanReferenceLines(v5, v6);
        androidx.recyclerview.widget.StaggeredGridLayoutManager.detachAndScrapAttachedViews(v9, v10);
        v5 = v9.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v5.mRecycle = v3; // boolean
        v9.mLaidOutInvalidFullSpan = v3; // boolean
        v5 = v9.mSecondaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTotalSpace -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTotalSpace(v5);
        v5 = result;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.updateMeasureSpecs(v9, v5);
        v5 = v0.mPosition; // int
        androidx.recyclerview.widget.StaggeredGridLayoutManager.updateLayoutState(v9, v5, v11);
        v5 = v0.mLayoutFromEnd; // boolean
        if (v5 == null) goto L_0216;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.setLayoutStateDirection(v9, v2);
        v2 = v9.mLayoutState; // androidx.recyclerview.widget.LayoutState
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.fill -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.fill(v9, v10, v2, v11);
        androidx.recyclerview.widget.StaggeredGridLayoutManager.setLayoutStateDirection(v9, v4);
        v2 = v9.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v5 = v0.mPosition; // int
        v6 = v9.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v6 = v6.mItemDirection; // int
        v5 += v6;
        v2.mCurrentPosition = v5; // int
        v2 = v9.mLayoutState; // androidx.recyclerview.widget.LayoutState
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.fill -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.fill(v9, v10, v2, v11);
        goto L_024c;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.setLayoutStateDirection(v9, v4);
        v5 = v9.mLayoutState; // androidx.recyclerview.widget.LayoutState
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.fill -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.fill(v9, v10, v5, v11);
        androidx.recyclerview.widget.StaggeredGridLayoutManager.setLayoutStateDirection(v9, v2);
        v2 = v9.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v5 = v0.mPosition; // int
        v6 = v9.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v6 = v6.mItemDirection; // int
        v5 += v6;
        v2.mCurrentPosition = v5; // int
        v2 = v9.mLayoutState; // androidx.recyclerview.widget.LayoutState
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.fill -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.fill(v9, v10, v2, v11);
        androidx.recyclerview.widget.StaggeredGridLayoutManager.repositionToWrapContentIfNecessary(v9);
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v9);
        v2 = result;
        if (v2 <= 0) goto L_0280;
        v2 = v9.mShouldReverseLayout; // boolean
        if (v2 == null) goto L_0274;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.fixEndGap(v9, v10, v11, v4);
        androidx.recyclerview.widget.StaggeredGridLayoutManager.fixStartGap(v9, v10, v11, v3);
        goto L_0280;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.fixStartGap(v9, v10, v11, v4);
        androidx.recyclerview.widget.StaggeredGridLayoutManager.fixEndGap(v9, v10, v11, v3);
        v2 = 0;
        if (v12 == null) goto L_02da;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.isPreLayout -> boolean
        result = androidx.recyclerview.widget.RecyclerView$State.isPreLayout(v11);
        v5 = result;
        if (v5 != null) goto L_02da;
        v5 = v9.mGapStrategy; // int
        if (v5 == null) goto L_02bc;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v9);
        v5 = result;
        if (v5 <= 0) goto L_02bc;
        v5 = v9.mLaidOutInvalidFullSpan; // boolean
        if (v5 != null) goto L_02ba;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.hasGapsToFix -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.hasGapsToFix(v9);
        v5 = result;
        if (v5 == null) goto L_02bc;
        goto L_02be;
        v4 = 0;
        if (v4 == null) goto L_02da;
        v5 = v9.mCheckForGapsRunnable; // java.lang.Runnable
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.removeCallbacks -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.removeCallbacks(v9, v5);
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.checkForGaps -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.checkForGaps(v9);
        v5 = result;
        if (v5 == null) goto L_02da;
        v2 = 1;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.isPreLayout -> boolean
        result = androidx.recyclerview.widget.RecyclerView$State.isPreLayout(v11);
        v4 = result;
        if (v4 == null) goto L_02f0;
        v4 = v9.mAnchorInfo; // androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo
        androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo.reset(v4);
        v4 = v0.mLayoutFromEnd; // boolean
        v9.mLastLayoutFromEnd = v4; // boolean
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.isLayoutRTL -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.isLayoutRTL(v9);
        v4 = result;
        v9.mLastLayoutRTL = v4; // boolean
        if (v2 == null) goto L_0318;
        v4 = v9.mAnchorInfo; // androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo
        androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo.reset(v4);
        androidx.recyclerview.widget.StaggeredGridLayoutManager.onLayoutChildren(v9, v10, v11, v3);
        return;
    }

    private boolean preferLastSpan(int p0) {
        v4 = this;
        v5 = p0;
        v0 = v4.mOrientation; // int
        v1 = -1;
        v2 = 1;
        v3 = 0;
        if (v0 != null) goto L_002e;
        if (v5 != v1) goto L_001e;
        v0 = 1;
        goto L_0020;
        v0 = 0;
        v1 = v4.mShouldReverseLayout; // boolean
        if (v0 == v1) goto L_002a;
        goto L_002c;
        v2 = 0;
        return v2;
        if (v5 != v1) goto L_0036;
        v0 = 1;
        goto L_0038;
        v0 = 0;
        v1 = v4.mShouldReverseLayout; // boolean
        if (v0 != v1) goto L_0044;
        v0 = 1;
        goto L_0046;
        v0 = 0;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.isLayoutRTL -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.isLayoutRTL(v4);
        v1 = result;
        if (v0 != v1) goto L_0054;
        goto L_0056;
        v2 = 0;
        return v2;
    }

    private void prependViewToAllSpans(android.view.View p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mSpanCount; // int
        v0 = v0 + -1;
        if (v0 < 0) goto L_0028;
        v1 = v2.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v1 = v0[v1];
        androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.prependToSpan(v1, v3);
        v0 = v0 + -1;
        goto L_0010;
        return;
    }

    private void recycle(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.LayoutState p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v0 = v5.mRecycle; // boolean
        if (v0 == null) goto L_00bc;
        v0 = v5.mInfinite; // boolean
        if (v0 == null) goto L_001e;
        goto L_00bc;
        v0 = v5.mAvailable; // int
        v1 = -1;
        if (v0 != null) goto L_0048;
        v0 = v5.mLayoutDirection; // int
        if (v0 != v1) goto L_003c;
        v0 = v5.mEndLine; // int
        androidx.recyclerview.widget.StaggeredGridLayoutManager.recycleFromEnd(v3, v4, v0);
        goto L_00ba;
        v0 = v5.mStartLine; // int
        androidx.recyclerview.widget.StaggeredGridLayoutManager.recycleFromStart(v3, v4, v0);
        goto L_00ba;
        v0 = v5.mLayoutDirection; // int
        if (v0 != v1) goto L_0086;
        v0 = v5.mStartLine; // int
        v1 = v5.mStartLine; // int
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.getMaxStart -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getMaxStart(v3, v1);
        v1 = result;
        v0 -= v1;
        if (v0 >= 0) goto L_006c;
        v1 = v5.mEndLine; // int
        goto L_007e;
        v1 = v5.mEndLine; // int
        v2 = v5.mAvailable; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v0, v2);
        v2 = result;
        v1 -= v2;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.recycleFromEnd(v3, v4, v1);
        goto L_00ba;
        v0 = v5.mEndLine; // int
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.getMinEnd -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getMinEnd(v3, v0);
        v0 = result;
        v1 = v5.mEndLine; // int
        v0 -= v1;
        if (v0 >= 0) goto L_00a2;
        v1 = v5.mStartLine; // int
        goto L_00b4;
        v1 = v5.mStartLine; // int
        v2 = v5.mAvailable; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v0, v2);
        v2 = result;
        v1 += v2;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.recycleFromStart(v3, v4, v1);
        return;
        return;
    }

    private void recycleFromEnd(androidx.recyclerview.widget.RecyclerView$Recycler p0, int p1) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v7);
        v0 = result;
        v1 = v0 + -1;
        if (v1 < 0) goto L_00d4;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt(v7, v1);
        v2 = result;
        v3 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v3, v2);
        v3 = result;
        if (v3 < v9) goto L_00d2;
        v3 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTransformedStartWithDecoration -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTransformedStartWithDecoration(v3, v2);
        v3 = result;
        if (v3 < v9) goto L_00d2;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v3 = result;
        v3 = (androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) v0;
        v4 = v3.mFullSpan; // boolean
        v5 = 1;
        if (v4 == null) goto L_00a4;
        v4 = 0;
        v6 = v7.mSpanCount; // int
        if (v4 >= v6) goto L_0084;
        v6 = v7.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v6 = v0[v6];
        v6 = v6.mViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v6);
        v6 = result;
        if (v6 != v5) goto L_007e;
        return;
        v4 = v4 + 1;
        goto L_005c;
        v4 = 0;
        v5 = v7.mSpanCount; // int
        if (v4 >= v5) goto L_00a2;
        v5 = v7.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v5 = v0[v5];
        androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.popEnd(v5);
        v4 = v4 + 1;
        goto L_0086;
        goto L_00c4;
        v4 = v3.mSpan; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span
        v4 = v4.mViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v4);
        v4 = result;
        if (v4 != v5) goto L_00ba;
        return;
        v4 = v3.mSpan; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span
        androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.popEnd(v4);
        androidx.recyclerview.widget.StaggeredGridLayoutManager.removeAndRecycleView(v7, v2, v8);
        v1 = v1 + -1;
        goto L_0018;
        return;
        return;
    }

    private void recycleFromStart(androidx.recyclerview.widget.RecyclerView$Recycler p0, int p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v5);
        v0 = result;
        if (v0 <= 0) goto L_00ce;
        v0 = 0;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt(v5, v0);
        v0 = result;
        v1 = v5.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v1, v0);
        v1 = result;
        if (v1 > v7) goto L_00cc;
        v1 = v5.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTransformedEndWithDecoration -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTransformedEndWithDecoration(v1, v0);
        v1 = result;
        if (v1 > v7) goto L_00cc;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v0);
        v1 = result;
        v1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) v0;
        v2 = v1.mFullSpan; // boolean
        v3 = 1;
        if (v2 == null) goto L_00a2;
        v2 = 0;
        v4 = v5.mSpanCount; // int
        if (v2 >= v4) goto L_0082;
        v4 = v5.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v4 = v0[v4];
        v4 = v4.mViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v4);
        v4 = result;
        if (v4 != v3) goto L_007c;
        return;
        v2 = v2 + 1;
        goto L_005a;
        v2 = 0;
        v3 = v5.mSpanCount; // int
        if (v2 >= v3) goto L_00a0;
        v3 = v5.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v3 = v0[v3];
        androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.popStart(v3);
        v2 = v2 + 1;
        goto L_0084;
        goto L_00c2;
        v2 = v1.mSpan; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span
        v2 = v2.mViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        if (v2 != v3) goto L_00b8;
        return;
        v2 = v1.mSpan; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span
        androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.popStart(v2);
        androidx.recyclerview.widget.StaggeredGridLayoutManager.removeAndRecycleView(v5, v0, v6);
        goto L_000c;
        return;
        return;
    }

    private void repositionToWrapContentIfNecessary() {
        v11 = this;
        v0 = v11.mSecondaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getMode -> int
        result = androidx.recyclerview.widget.OrientationHelper.getMode(v0);
        v0 = result;
        v1 = 2.0f; // 0x40000000
        if (v0 != v1) goto L_001a;
        return;
        v0 = 0;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v11);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_0082;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt(v11, v2);
        v3 = result;
        v4 = v11.mSecondaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement(v4, v3);
        v4 = result;
        v4 = (float) v4;
        v5 = cmpg-float(v4, v0);
        if (v5 >= 0) goto L_004a;
        goto L_007c;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v3);
        v5 = result;
        v5 = (androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) v0;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.isFullSpan -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.isFullSpan(v5);
        v6 = result;
        if (v6 == null) goto L_0074;
        v6 = 1.0f; // 0x3f800000
        v6 = v6 * v4;
        v7 = v11.mSpanCount; // int
        v7 = (float) v7;
        v4 = v6 / v7;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v0, v4);
        v0 = result;
        v2 = v2 + 1;
        goto L_0026;
        v2 = v11.mSizePerSpan; // int
        v3 = v11.mSpanCount; // int
        v3 = (float) v3;
        v3 = v3 * v0;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v3);
        v3 = result;
        v4 = v11.mSecondaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getMode -> int
        result = androidx.recyclerview.widget.OrientationHelper.getMode(v4);
        v4 = result;
        v5 = -0.0f; // 0x80000000
        if (v4 != v5) goto L_00c0;
        v4 = v11.mSecondaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTotalSpace -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTotalSpace(v4);
        v4 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v3, v4);
        v3 = result;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.updateMeasureSpecs(v11, v3);
        v4 = v11.mSizePerSpan; // int
        if (v4 != v2) goto L_00d0;
        return;
        v4 = 0;
        if (v4 >= v1) goto L_0186;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt(v11, v4);
        v5 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v5);
        v6 = result;
        v6 = (androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) v0;
        v7 = v6.mFullSpan; // boolean
        if (v7 == null) goto L_00f4;
        goto L_0180;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.isLayoutRTL -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.isLayoutRTL(v11);
        v7 = result;
        v8 = 1;
        if (v7 == null) goto L_0146;
        v7 = v11.mOrientation; // int
        if (v7 != v8) goto L_0146;
        v7 = v11.mSpanCount; // int
        v7 -= v8;
        v9 = v6.mSpan; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span
        v9 = v9.mIndex; // int
        v7 -= v9;
        v7 = -v7;
        v9 = v11.mSizePerSpan; // int
        v7 = v7 * v9;
        v9 = v11.mSpanCount; // int
        v9 -= v8;
        v8 = v6.mSpan; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span
        v8 = v8.mIndex; // int
        v9 -= v8;
        v8 = -v9;
        v8 = v8 * v2;
        v9 = v7 - v8;
        android.view.View.offsetLeftAndRight(v5, v9);
        goto L_0180;
        v7 = v6.mSpan; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span
        v7 = v7.mIndex; // int
        v9 = v11.mSizePerSpan; // int
        v7 = v7 * v9;
        v9 = v6.mSpan; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span
        v9 = v9.mIndex; // int
        v9 = v9 * v2;
        v10 = v11.mOrientation; // int
        if (v10 != v8) goto L_0176;
        v8 = v7 - v9;
        android.view.View.offsetLeftAndRight(v5, v8);
        goto L_0180;
        v8 = v7 - v9;
        android.view.View.offsetTopAndBottom(v5, v8);
        v4 = v4 + 1;
        goto L_00d2;
        return;
    }

    private void resolveShouldLayoutReverse() {
        v2 = this;
        v0 = v2.mOrientation; // int
        v1 = 1;
        if (v0 == v1) goto L_0028;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.isLayoutRTL -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.isLayoutRTL(v2);
        v0 = result;
        if (v0 != null) goto L_001c;
        goto L_0028;
        v0 = v2.mReverseLayout; // boolean
        v0 ^= v1;
        v2.mShouldReverseLayout = v0; // boolean
        goto L_0030;
        v0 = v2.mReverseLayout; // boolean
        v2.mShouldReverseLayout = v0; // boolean
        return;
    }

    private void setLayoutStateDirection(int p0) {
        v5 = this;
        v6 = p0;
        v0 = v5.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v0.mLayoutDirection = v6; // int
        v0 = v5.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v1 = v5.mShouldReverseLayout; // boolean
        v2 = 1;
        v3 = -1;
        if (v6 != v3) goto L_0024;
        v4 = 1;
        goto L_0026;
        v4 = 0;
        if (v1 != v4) goto L_002c;
        goto L_002e;
        v2 = -1;
        v0.mItemDirection = v2; // int
        return;
    }

    private void updateAllRemainingSpans(int p0, int p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = 0;
        v1 = v2.mSpanCount; // int
        if (v0 >= v1) goto L_0044;
        v1 = v2.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v1 = v0[v1];
        v1 = v1.mViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v1);
        v1 = result;
        if (v1 == null) goto L_0030;
        goto L_003e;
        v1 = v2.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v1 = v0[v1];
        androidx.recyclerview.widget.StaggeredGridLayoutManager.updateRemainingSpans(v2, v1, v3, v4);
        v0 = v0 + 1;
        goto L_000e;
        return;
    }

    private boolean updateAnchorFromChildren(androidx.recyclerview.widget.RecyclerView$State p0, androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mLastLayoutFromEnd; // boolean
        if (v0 == null) goto L_0026;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v2);
        v0 = result;
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.findLastReferenceChildPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.findLastReferenceChildPosition(v1, v0);
        v0 = result;
        goto L_0036;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v2);
        v0 = result;
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstReferenceChildPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstReferenceChildPosition(v1, v0);
        v0 = result;
        v3.mPosition = v0; // int
        v0 = -0.0f; // 0x80000000
        v3.mOffset = v0; // int
        v0 = 1;
        return v0;
    }

    private void updateLayoutState(int p0, androidx.recyclerview.widget.RecyclerView$State p1) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v0 = v7.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v1 = 0;
        v0.mAvailable = v1; // int
        v0 = v7.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v0.mCurrentPosition = v8; // int
        v0 = 0;
        v2 = 0;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.isSmoothScrolling -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.isSmoothScrolling(v7);
        v3 = result;
        v4 = 1;
        if (v3 == null) goto L_006a;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getTargetScrollPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getTargetScrollPosition(v9);
        v3 = result;
        v5 = -1;
        if (v3 == v5) goto L_006a;
        v5 = v7.mShouldReverseLayout; // boolean
        if (v3 >= v8) goto L_004a;
        v6 = 1;
        goto L_004c;
        v6 = 0;
        if (v5 != v6) goto L_005e;
        v5 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTotalSpace -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTotalSpace(v5);
        v2 = result;
        goto L_006a;
        v5 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTotalSpace -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTotalSpace(v5);
        v0 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getClipToPadding -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getClipToPadding(v7);
        v3 = result;
        if (v3 == null) goto L_00a4;
        v5 = v7.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v6 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v6);
        v6 = result;
        v6 -= v0;
        v5.mStartLine = v6; // int
        v5 = v7.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v6 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v6);
        v6 = result;
        v6 += v2;
        v5.mEndLine = v6; // int
        goto L_00c4;
        v5 = v7.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v6 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEnd(v6);
        v6 = result;
        v6 += v2;
        v5.mEndLine = v6; // int
        v5 = v7.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v6 = -v0;
        v5.mStartLine = v6; // int
        v5 = v7.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v5.mStopInFocusable = v1; // boolean
        v5 = v7.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v5.mRecycle = v4; // boolean
        v5 = v7.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v6 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getMode -> int
        result = androidx.recyclerview.widget.OrientationHelper.getMode(v6);
        v6 = result;
        if (v6 != null) goto L_00fc;
        v6 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEnd(v6);
        v6 = result;
        if (v6 != null) goto L_00fc;
        v1 = 1;
        goto L_00fe;
        v5.mInfinite = v1; // boolean
        return;
    }

    private void updateRemainingSpans(androidx.recyclerview.widget.StaggeredGridLayoutManager$Span p0, int p1, int p2) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getDeletedSize -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getDeletedSize(v6);
        v0 = result;
        v1 = 0;
        v2 = -1;
        if (v7 != v2) goto L_0040;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine(v6);
        v2 = result;
        v3 = v2 + v0;
        if (v3 > v8) goto L_003e;
        v3 = v5.mRemainingSpans; // java.util.BitSet
        v4 = v6.mIndex; // int
        java.util.BitSet.set(v3, v4, v1);
        goto L_005e;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine(v6);
        v2 = result;
        v3 = v2 - v0;
        if (v3 < v8) goto L_005e;
        v3 = v5.mRemainingSpans; // java.util.BitSet
        v4 = v6.mIndex; // int
        java.util.BitSet.set(v3, v4, v1);
        return;
    }

    private int updateSpecWithExtra(int p0, int p1, int p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        if (v5 != null) goto L_001a;
        if (v6 != null) goto L_001a;
        return v4;
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v4);
        v0 = result;
        v1 = -0.0f; // 0x80000000
        if (v0 == v1) goto L_0036;
        v1 = 2.0f; // 0x40000000
        if (v0 != v1) goto L_0034;
        goto L_0036;
        return v4;
        v1 = 0;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v4);
        v2 = result;
        v2 -= v5;
        v2 -= v6;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v2);
        v1 = result;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v1, v0);
        v1 = result;
        return v1;
    }

     void method_32553() {
        v5 = this;
        v0 = v5.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v1 = 0;
        v0 = v0[v0];
        v2 = -0.0f; // 0x80000000
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine(v0, v2);
        v0 = result;
        v3 = 1;
        v4 = v5.mSpanCount; // int
        if (v3 >= v4) goto L_0040;
        v4 = v5.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v4 = v0[v4];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine(v4, v2);
        v4 = result;
        if (v4 == v0) goto L_003a;
        return v1;
        v3 = v3 + 1;
        goto L_001c;
        v1 = 1;
        return v1;
    }

     void method_32554() {
        v5 = this;
        v0 = v5.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v1 = 0;
        v0 = v0[v0];
        v2 = -0.0f; // 0x80000000
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine(v0, v2);
        v0 = result;
        v3 = 1;
        v4 = v5.mSpanCount; // int
        if (v3 >= v4) goto L_0040;
        v4 = v5.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v4 = v0[v4];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine(v4, v2);
        v4 = result;
        if (v4 == v0) goto L_003a;
        return v1;
        v3 = v3 + 1;
        goto L_001c;
        v1 = 1;
        return v1;
    }

    public void method_32555() {
        v1 = this;
        v2 = v7;
        v0 = v1.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        if (v0 != null) goto L_0016;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.assertNotInLayoutOrScroll(v1, v2);
        return;
    }

    public void method_32559() {
        v1 = this;
        v0 = v1.mOrientation; // int
        if (v0 != null) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

    public void method_32560() {
        v2 = this;
        v0 = v2.mOrientation; // int
        v1 = 1;
        if (v0 != v1) goto L_0010;
        goto L_0012;
        v1 = 0;
        return v1;
    }

     void method_32561() {
        v8 = this;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v8);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_0102;
        v0 = v8.mGapStrategy; // int
        if (v0 == null) goto L_0102;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.isAttachedToWindow -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.isAttachedToWindow(v8);
        v0 = result;
        if (v0 != null) goto L_0028;
        goto L_0102;
        v0 = v8.mShouldReverseLayout; // boolean
        if (v0 == null) goto L_0042;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getLastChildPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getLastChildPosition(v8);
        v0 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getFirstChildPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getFirstChildPosition(v8);
        v2 = result;
        goto L_0052;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getFirstChildPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getFirstChildPosition(v8);
        v0 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getLastChildPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getLastChildPosition(v8);
        v2 = result;
        v3 = 1;
        if (v0 != null) goto L_007c;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.hasGapsToFix -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.hasGapsToFix(v8);
        v4 = result;
        if (v4 == null) goto L_007c;
        v1 = v8.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.clear(v1);
        androidx.recyclerview.widget.StaggeredGridLayoutManager.requestSimpleAnimationsInNextLayout(v8);
        androidx.recyclerview.widget.StaggeredGridLayoutManager.requestLayout(v8);
        return v3;
        v4 = v8.mLaidOutInvalidFullSpan; // boolean
        if (v4 != null) goto L_0086;
        return v1;
        v4 = v8.mShouldReverseLayout; // boolean
        if (v4 == null) goto L_0092;
        v4 = -1;
        goto L_0094;
        v4 = 1;
        v5 = v8.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        v6 = v2 + 1;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.getFirstFullSpanItemInRange -> androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.getFirstFullSpanItemInRange(v5, v0, v6, v4, v3);
        v5 = result;
        if (v5 != null) goto L_00bc;
        v8.mLaidOutInvalidFullSpan = v1; // boolean
        v3 = v8.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        v6 = v2 + 1;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.forceInvalidateAfter -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.forceInvalidateAfter(v3, v6);
        return v1;
        v1 = v8.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        v6 = v5.mPosition; // int
        v7 = v4 * -1;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.getFirstFullSpanItemInRange -> androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.getFirstFullSpanItemInRange(v1, v0, v6, v7, v3);
        v1 = result;
        if (v1 != null) goto L_00e4;
        v6 = v8.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        v7 = v5.mPosition; // int
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.forceInvalidateAfter -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.forceInvalidateAfter(v6, v7);
        goto L_00f4;
        v6 = v8.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        v7 = v1.mPosition; // int
        v7 += v3;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.forceInvalidateAfter -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.forceInvalidateAfter(v6, v7);
        androidx.recyclerview.widget.StaggeredGridLayoutManager.requestSimpleAnimationsInNextLayout(v8);
        androidx.recyclerview.widget.StaggeredGridLayoutManager.requestLayout(v8);
        return v3;
        return v1;
    }

    public void method_32562() {
        v1 = this;
        v2 = v7;
        v0 = (v2 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) ? 1 : 0;
        return v0;
    }

    public void method_32565() {
        v6 = this;
        v7 = v15;
        v8 = v16;
        v9 = v17;
        v10 = v18;
        v0 = v6.mOrientation; // int
        if (v0 != null) goto L_0020;
        v0 = v7;
        goto L_0022;
        v0 = v8;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v6);
        v1 = result;
        if (v1 == null) goto L_0128;
        if (v0 != null) goto L_0036;
        goto L_0128;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.prepareLayoutStateForDelta(v6, v0, v9);
        v1 = v6.mPrefetchDistances; // int[]
        if (v1 == null) goto L_004e;
        v1 = v1.length;
        v2 = v6.mSpanCount; // int
        if (v1 >= v2) goto L_005a;
        v1 = v6.mSpanCount; // int
        v1 = new int[v1];
        v6.mPrefetchDistances = v1; // int[]
        v1 = 0;
        v2 = 0;
        v3 = v6.mSpanCount; // int
        if (v2 >= v3) goto L_00d2;
        v3 = v6.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v3 = v3.mItemDirection; // int
        v4 = -1;
        if (v3 != v4) goto L_0098;
        v3 = v6.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v3 = v3.mStartLine; // int
        v4 = v6.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v4 = v0[v4];
        v5 = v6.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v5 = v5.mStartLine; // int
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine(v4, v5);
        v4 = result;
        v3 -= v4;
        goto L_00ba;
        v3 = v6.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v3 = v0[v3];
        v4 = v6.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v4 = v4.mEndLine; // int
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine(v3, v4);
        v3 = result;
        v4 = v6.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v4 = v4.mEndLine; // int
        v3 -= v4;
        if (v3 < 0) goto L_00cc;
        v4 = v6.mPrefetchDistances; // int[]
        v0[v4] = v3;
        v1 = v1 + 1;
        v2 = v2 + 1;
        goto L_005e;
        v2 = v6.mPrefetchDistances; // int[]
        v3 = 0;
        java.util.Arrays.sort(v2, v3, v1);
        v2 = 0;
        if (v2 >= v1) goto L_0126;
        v3 = v6.mLayoutState; // androidx.recyclerview.widget.LayoutState
        // virtual: androidx.recyclerview.widget.LayoutState.hasMore -> boolean
        result = androidx.recyclerview.widget.LayoutState.hasMore(v3, v9);
        v3 = result;
        if (v3 == null) goto L_0126;
        v3 = v6.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v3 = v3.mCurrentPosition; // int
        v4 = v6.mPrefetchDistances; // int[]
        v4 = v0[v4];
        androidx.recyclerview.widget.RecyclerView$LayoutManager$LayoutPrefetchRegistry.addPosition(v10, v3, v4);
        v3 = v6.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v4 = v3.mCurrentPosition; // int
        v5 = v6.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v5 = v5.mItemDirection; // int
        v4 += v5;
        v3.mCurrentPosition = v4; // int
        v2 = v2 + 1;
        goto L_00e0;
        return;
        return;
    }

    public void method_32566() {
        v1 = this;
        v2 = v7;
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.computeScrollExtent -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.computeScrollExtent(v1, v2);
        v0 = result;
        return v0;
    }

    public void method_32567() {
        v1 = this;
        v2 = v7;
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.computeScrollOffset -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.computeScrollOffset(v1, v2);
        v0 = result;
        return v0;
    }

    public void method_32568() {
        v1 = this;
        v2 = v7;
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.computeScrollRange -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.computeScrollRange(v1, v2);
        v0 = result;
        return v0;
    }

    public void method_32572() {
        v4 = this;
        v5 = v10;
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.calculateScrollDirectionForPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.calculateScrollDirectionForPosition(v4, v5);
        v0 = result;
        v1 = new android.graphics.PointF();
        v1 = /* new android.graphics.PointF(); */ android.graphics.PointF.<init>(v1);
        if (v0 != null) goto L_0022;
        v2 = 0;
        return v2;
        v2 = v4.mOrientation; // int
        v3 = 0;
        if (v2 != null) goto L_0038;
        v2 = (float) v0;
        v1.x = v2; // float
        v1.y = v3; // float
        goto L_0042;
        v1.x = v3; // float
        v2 = (float) v0;
        v1.y = v2; // float
        return v1;
    }

    public void method_32573() {
        v1 = this;
        v2 = v7;
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.computeScrollExtent -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.computeScrollExtent(v1, v2);
        v0 = result;
        return v0;
    }

    public void method_32574() {
        v1 = this;
        v2 = v7;
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.computeScrollOffset -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.computeScrollOffset(v1, v2);
        v0 = result;
        return v0;
    }

    public void method_32575() {
        v1 = this;
        v2 = v7;
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.computeScrollRange -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.computeScrollRange(v1, v2);
        v0 = result;
        return v0;
    }

    public void method_32583() {
        v3 = this;
        v4 = v9;
        if (v4 != null) goto L_0016;
        v0 = v3.mSpanCount; // int
        v4 = new int[v0];
        goto L_0020;
        v0 = v4.length;
        v1 = v3.mSpanCount; // int
        if (v0 < v1) goto L_0046;
        v0 = 0;
        v1 = v3.mSpanCount; // int
        if (v0 >= v1) goto L_0044;
        v1 = v3.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v1 = v0[v1];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.findFirstCompletelyVisibleItemPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.findFirstCompletelyVisibleItemPosition(v1);
        v1 = result;
        v0[v4] = v1;
        v0 = v0 + 1;
        goto L_0022;
        return v4;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Provided int[]'s size must be more than or equal to span count. Expected:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v3.mSpanCount; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = ", array size:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v4.length;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

     void method_32585() {
        v7 = this;
        v8 = v13;
        v0 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v0);
        v0 = result;
        v1 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v1);
        v1 = result;
        v2 = 0;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v7);
        v3 = result;
        v3 = v3 + -1;
        if (v3 < 0) goto L_0076;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt(v7, v3);
        v4 = result;
        v5 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v5, v4);
        v5 = result;
        v6 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v6, v4);
        v6 = result;
        if (v6 <= v0) goto L_0070;
        if (v5 < v1) goto L_005c;
        goto L_0070;
        if (v6 <= v1) goto L_006e;
        if (v8 != null) goto L_0066;
        goto L_006e;
        if (v2 != null) goto L_0070;
        v2 = v4;
        goto L_0070;
        return v4;
        v3 = v3 + -1;
        goto L_002e;
        return v2;
    }

     void method_32586() {
        v8 = this;
        v9 = v14;
        v0 = v8.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v0);
        v0 = result;
        v1 = v8.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v1);
        v1 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v8);
        v2 = result;
        v3 = 0;
        v4 = 0;
        if (v4 >= v2) goto L_0074;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt(v8, v4);
        v5 = result;
        v6 = v8.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v6, v5);
        v6 = result;
        v7 = v8.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v7, v5);
        v7 = result;
        if (v7 <= v0) goto L_006e;
        if (v6 < v1) goto L_005a;
        goto L_006e;
        if (v6 >= v0) goto L_006c;
        if (v9 != null) goto L_0064;
        goto L_006c;
        if (v3 != null) goto L_006e;
        v3 = v5;
        goto L_006e;
        return v5;
        v4 = v4 + 1;
        goto L_002c;
        return v3;
    }

     void method_32587() {
        v2 = this;
        v0 = v2.mShouldReverseLayout; // boolean
        v1 = 1;
        if (v0 == null) goto L_0018;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemClosestToEnd -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemClosestToEnd(v2, v1);
        v0 = result;
        goto L_0020;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemClosestToStart -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemClosestToStart(v2, v1);
        v0 = result;
        if (v0 != null) goto L_002a;
        v1 = -1;
        goto L_0032;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getPosition(v2, v0);
        v1 = result;
        return v1;
    }

    public void method_32588() {
        v3 = this;
        v4 = v9;
        if (v4 != null) goto L_0016;
        v0 = v3.mSpanCount; // int
        v4 = new int[v0];
        goto L_0020;
        v0 = v4.length;
        v1 = v3.mSpanCount; // int
        if (v0 < v1) goto L_0046;
        v0 = 0;
        v1 = v3.mSpanCount; // int
        if (v0 >= v1) goto L_0044;
        v1 = v3.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v1 = v0[v1];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.findFirstVisibleItemPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.findFirstVisibleItemPosition(v1);
        v1 = result;
        v0[v4] = v1;
        v0 = v0 + 1;
        goto L_0022;
        return v4;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Provided int[]'s size must be more than or equal to span count. Expected:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v3.mSpanCount; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = ", array size:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v4.length;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_32589() {
        v3 = this;
        v4 = v9;
        if (v4 != null) goto L_0016;
        v0 = v3.mSpanCount; // int
        v4 = new int[v0];
        goto L_0020;
        v0 = v4.length;
        v1 = v3.mSpanCount; // int
        if (v0 < v1) goto L_0046;
        v0 = 0;
        v1 = v3.mSpanCount; // int
        if (v0 >= v1) goto L_0044;
        v1 = v3.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v1 = v0[v1];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.findLastCompletelyVisibleItemPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.findLastCompletelyVisibleItemPosition(v1);
        v1 = result;
        v0[v4] = v1;
        v0 = v0 + 1;
        goto L_0022;
        return v4;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Provided int[]'s size must be more than or equal to span count. Expected:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v3.mSpanCount; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = ", array size:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v4.length;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_32591() {
        v3 = this;
        v4 = v9;
        if (v4 != null) goto L_0016;
        v0 = v3.mSpanCount; // int
        v4 = new int[v0];
        goto L_0020;
        v0 = v4.length;
        v1 = v3.mSpanCount; // int
        if (v0 < v1) goto L_0046;
        v0 = 0;
        v1 = v3.mSpanCount; // int
        if (v0 >= v1) goto L_0044;
        v1 = v3.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v1 = v0[v1];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.findLastVisibleItemPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.findLastVisibleItemPosition(v1);
        v1 = result;
        v0[v4] = v1;
        v0 = v0 + 1;
        goto L_0022;
        return v4;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Provided int[]'s size must be more than or equal to span count. Expected:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v3.mSpanCount; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = ", array size:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v4.length;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_32595() {
        v3 = this;
        v0 = v3.mOrientation; // int
        v1 = -2;
        v2 = -1;
        if (v0 != null) goto L_001c;
        v0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams();
        v0 = /* new androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams(v1, v2); */ androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.<init>(v0, v1, v2);
        return v0;
        v0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams();
        v0 = /* new androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams(v2, v1); */ androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.<init>(v0, v2, v1);
        return v0;
    }

    public void method_32596() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams();
        v0 = /* new androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams(v2, v3); */ androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.<init>(v0, v2, v3);
        return v0;
    }

    public void method_32597() {
        v2 = this;
        v3 = v8;
        v0 = (v3 instanceof android.view.ViewGroup$MarginLayoutParams) ? 1 : 0;
        if (v0 == null) goto L_0022;
        v0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams();
        v1 = v3;
        v1 = (android.view.ViewGroup$MarginLayoutParams) v0;
        v0 = /* new androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams(v1); */ androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.<init>(v0, v1);
        return v0;
        v0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams();
        v0 = /* new androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams(v3); */ androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.<init>(v0, v3);
        return v0;
    }

    public void method_32602() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mOrientation; // int
        v1 = 1;
        if (v0 != v1) goto L_001c;
        v0 = v2.mSpanCount; // int
        return v0;
        // super: androidx.recyclerview.widget.RecyclerView$LayoutManager.getColumnCountForAccessibility -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getColumnCountForAccessibility(v2, v3, v4);
        v0 = result;
        return v0;
    }

     void method_32603() {
        v2 = this;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v2);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0014;
        goto L_0024;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt(v2, v1);
        v1 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getPosition(v2, v1);
        v1 = result;
        return v1;
    }

    public void method_32604() {
        v1 = this;
        v0 = v1.mGapStrategy; // int
        return v0;
    }

     void method_32607() {
        v2 = this;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v2);
        v0 = result;
        if (v0 != null) goto L_0014;
        v1 = 0;
        goto L_0028;
        v1 = v0 + -1;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt(v2, v1);
        v1 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getPosition(v2, v1);
        v1 = result;
        return v1;
    }

    public void method_32616() {
        v1 = this;
        v0 = v1.mOrientation; // int
        return v0;
    }

    public void method_32623() {
        v1 = this;
        v0 = v1.mReverseLayout; // boolean
        return v0;
    }

    public void method_32624() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mOrientation; // int
        if (v0 != null) goto L_001a;
        v0 = v1.mSpanCount; // int
        return v0;
        // super: androidx.recyclerview.widget.RecyclerView$LayoutManager.getRowCountForAccessibility -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getRowCountForAccessibility(v1, v2, v3);
        v0 = result;
        return v0;
    }

    public void method_32625() {
        v1 = this;
        v0 = v1.mSpanCount; // int
        return v0;
    }

     void method_32629() {
        v16 = this;
        v0 = v16;
        v1 = 0;
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v16); // int
        v2 = result;
        v3 = 1;
        v2 -= v3;
        v4 = new java.util.BitSet();
        v5 = v0.mSpanCount; // int
        v4 = /* new java.util.BitSet(v5); */ java.util.BitSet.<init>(v4, v5);
        v5 = v0.mSpanCount; // int
        v6 = 0;
        java.util.BitSet.set(v4, v6, v5, v3);
        v5 = v0.mOrientation; // int
        v7 = -1;
        if (v5 != v3) goto L_004a;
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.isLayoutRTL(v16); // boolean
        v5 = result;
        if (v5 == null) goto L_004a;
        v5 = 1;
        goto L_004c;
        v5 = -1;
        v8 = v0.mShouldReverseLayout; // boolean
        if (v8 == null) goto L_005c;
        v8 = v2;
        v9 = v1 + -1;
        goto L_0062;
        v8 = v1;
        v9 = v2 + 1;
        if (v8 >= v9) goto L_0068;
        v7 = 1;
        v10 = v8;
        if (v10 == v9) goto L_016e;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt(v0, v10);
        v11 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v11);
        v12 = result;
        v12 = (androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) v0;
        v13 = v12.mSpan; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span
        v13 = v13.mIndex; // int
        // virtual: java.util.BitSet.get -> boolean
        result = java.util.BitSet.get(v4, v13);
        v13 = result;
        if (v13 == null) goto L_00b6;
        v13 = v12.mSpan; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.checkSpanForGap -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.checkSpanForGap(v0, v13);
        v13 = result;
        if (v13 == null) goto L_00a8;
        return v11;
        v13 = v12.mSpan; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span
        v13 = v13.mIndex; // int
        java.util.BitSet.clear(v4, v13);
        v13 = v12.mFullSpan; // boolean
        if (v13 == null) goto L_00c0;
        goto L_0164;
        v13 = v10 + v7;
        if (v13 == v9) goto L_0164;
        v13 = v10 + v7;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildAt(v0, v13);
        v13 = result;
        v14 = 0;
        v15 = v0.mShouldReverseLayout; // boolean
        if (v15 == null) goto L_0104;
        v15 = v0.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v15, v11);
        v15 = result;
        v3 = v0.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v3, v13);
        v3 = result;
        if (v15 >= v3) goto L_00fc;
        return v11;
        if (v15 != v3) goto L_0102;
        v14 = 1;
        goto L_0128;
        v3 = v0.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v3, v11);
        v3 = result;
        v15 = v0.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v15, v13);
        v15 = result;
        if (v3 <= v15) goto L_0122;
        return v11;
        if (v3 != v15) goto L_0128;
        v14 = 1;
        if (v14 == null) goto L_0164;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v13);
        v3 = result;
        v3 = (androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) v0;
        v15 = v12.mSpan; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span
        v15 = v15.mIndex; // int
        v6 = v3.mSpan; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span
        v6 = v6.mIndex; // int
        v15 -= v6;
        if (v15 >= 0) goto L_0152;
        v6 = 1;
        goto L_0154;
        v6 = 0;
        if (v5 >= 0) goto L_015c;
        v15 = 1;
        goto L_015e;
        v15 = 0;
        if (v6 == v15) goto L_0164;
        return v11;
        v10 += v7;
        v3 = 1;
        v6 = 0;
        goto L_006a;
        v3 = 0;
        return v3;
    }

    public void method_32630() {
        v1 = this;
        v0 = v1.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.clear(v0);
        androidx.recyclerview.widget.StaggeredGridLayoutManager.requestLayout(v1);
        return;
    }

    public void method_32632() {
        v1 = this;
        v0 = v1.mGapStrategy; // int
        if (v0 == null) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

     void method_32633() {
        v2 = this;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getLayoutDirection -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getLayoutDirection(v2);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_0014;
        goto L_0016;
        v1 = 0;
        return v1;
    }

    public void method_32638() {
        v2 = this;
        v3 = v8;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.offsetChildrenHorizontal(v2, v3);
        v0 = 0;
        v1 = v2.mSpanCount; // int
        if (v0 >= v1) goto L_002c;
        v1 = v2.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v1 = v0[v1];
        androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.onOffset(v1, v3);
        v0 = v0 + 1;
        goto L_0010;
        return;
    }

    public void method_32639() {
        v2 = this;
        v3 = v8;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.offsetChildrenVertical(v2, v3);
        v0 = 0;
        v1 = v2.mSpanCount; // int
        if (v0 >= v1) goto L_002c;
        v1 = v2.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v1 = v0[v1];
        androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.onOffset(v1, v3);
        v0 = v0 + 1;
        goto L_0010;
        return;
    }

    public void method_32640() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.onDetachedFromWindow(v2, v3, v4);
        v0 = v2.mCheckForGapsRunnable; // java.lang.Runnable
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.removeCallbacks -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.removeCallbacks(v2, v0);
        v0 = 0;
        v1 = v2.mSpanCount; // int
        if (v0 >= v1) goto L_003a;
        v1 = v2.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v1 = v0[v1];
        androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.clear(v1);
        v0 = v0 + 1;
        goto L_001e;
        androidx.recyclerview.widget.RecyclerView.requestLayout(v3);
        return;
    }

    public void method_32641() {
        v11 = this;
        v12 = v20;
        v13 = v21;
        v14 = v22;
        v15 = v23;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v11);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0024;
        return v1;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.findContainingItemView -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.findContainingItemView(v11, v12);
        v0 = result;
        if (v0 != null) goto L_0032;
        return v1;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.resolveShouldLayoutReverse(v11);
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.convertFocusDirectionToLayoutDirection -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.convertFocusDirectionToLayoutDirection(v11, v13);
        v2 = result;
        v3 = -0.0f; // 0x80000000
        if (v2 != v3) goto L_004a;
        return v1;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v0);
        v3 = result;
        v3 = (androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) v0;
        v4 = v3.mFullSpan; // boolean
        v5 = v3.mSpan; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span
        v6 = 1;
        if (v2 != v6) goto L_006e;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getLastChildPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getLastChildPosition(v11);
        v7 = result;
        goto L_0076;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getFirstChildPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getFirstChildPosition(v11);
        v7 = result;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.updateLayoutState(v11, v7, v15);
        androidx.recyclerview.widget.StaggeredGridLayoutManager.setLayoutStateDirection(v11, v2);
        v8 = v11.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v9 = v8.mItemDirection; // int
        v9 += v7;
        v8.mCurrentPosition = v9; // int
        v8 = v11.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v9 = 1051372203;
        v10 = v11.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTotalSpace -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTotalSpace(v10);
        v10 = result;
        v10 = (float) v10;
        v10 = v10 * v9;
        v9 = (int) v10;
        v8.mAvailable = v9; // int
        v8 = v11.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v8.mStopInFocusable = v6; // boolean
        v8 = v11.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v9 = 0;
        v8.mRecycle = v9; // boolean
        v8 = v11.mLayoutState; // androidx.recyclerview.widget.LayoutState
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.fill -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.fill(v11, v14, v8, v15);
        v8 = v11.mShouldReverseLayout; // boolean
        v11.mLastLayoutFromEnd = v8; // boolean
        if (v4 != null) goto L_00ec;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getFocusableViewAfter -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getFocusableViewAfter(v5, v7, v2);
        v8 = result;
        if (v8 == null) goto L_00ec;
        if (v8 == v0) goto L_00ec;
        return v8;
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.preferLastSpan -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.preferLastSpan(v11, v2);
        v8 = result;
        if (v8 == null) goto L_0124;
        v8 = v11.mSpanCount; // int
        v8 -= v6;
        if (v8 < 0) goto L_0122;
        v10 = v11.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v10 = v0[v10];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getFocusableViewAfter -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getFocusableViewAfter(v10, v7, v2);
        v10 = result;
        if (v10 == null) goto L_011c;
        if (v10 == v0) goto L_011c;
        return v10;
        v8 = v8 + -1;
        goto L_00fe;
        goto L_014e;
        v8 = 0;
        v10 = v11.mSpanCount; // int
        if (v8 >= v10) goto L_014e;
        v10 = v11.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v10 = v0[v10];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getFocusableViewAfter -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getFocusableViewAfter(v10, v7, v2);
        v10 = result;
        if (v10 == null) goto L_0148;
        if (v10 == v0) goto L_0148;
        return v10;
        v8 = v8 + 1;
        goto L_0126;
        v8 = v11.mReverseLayout; // boolean
        v8 ^= v6;
        v10 = -1;
        if (v2 != v10) goto L_015e;
        v10 = 1;
        goto L_0160;
        v10 = 0;
        if (v8 != v10) goto L_0166;
        v9 = 1;
        v8 = v9;
        v9 = 0;
        if (v4 != null) goto L_0196;
        if (v8 == null) goto L_017c;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.findFirstPartiallyVisibleItemPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.findFirstPartiallyVisibleItemPosition(v5);
        v10 = result;
        goto L_0184;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.findLastPartiallyVisibleItemPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.findLastPartiallyVisibleItemPosition(v5);
        v10 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.findViewByPosition -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.findViewByPosition(v11, v10);
        v9 = result;
        if (v9 == null) goto L_0196;
        if (v9 == v0) goto L_0196;
        return v9;
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.preferLastSpan -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.preferLastSpan(v11, v2);
        v10 = result;
        if (v10 == null) goto L_01f8;
        v10 = v11.mSpanCount; // int
        v10 -= v6;
        if (v10 < 0) goto L_01f6;
        v6 = v5.mIndex; // int
        if (v10 != v6) goto L_01b6;
        goto L_01f0;
        if (v8 == null) goto L_01cc;
        v6 = v11.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v6 = v0[v6];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.findFirstPartiallyVisibleItemPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.findFirstPartiallyVisibleItemPosition(v6);
        v6 = result;
        goto L_01dc;
        v6 = v11.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v6 = v0[v6];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.findLastPartiallyVisibleItemPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.findLastPartiallyVisibleItemPosition(v6);
        v6 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.findViewByPosition -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.findViewByPosition(v11, v6);
        v6 = result;
        if (v6 == null) goto L_01ee;
        if (v6 == v0) goto L_01ee;
        return v6;
        v9 = v6;
        v10 = v10 + -1;
        goto L_01a8;
        goto L_0240;
        v6 = 0;
        v10 = v11.mSpanCount; // int
        if (v6 >= v10) goto L_0240;
        if (v8 == null) goto L_0218;
        v10 = v11.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v10 = v0[v10];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.findFirstPartiallyVisibleItemPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.findFirstPartiallyVisibleItemPosition(v10);
        v10 = result;
        goto L_0228;
        v10 = v11.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v10 = v0[v10];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.findLastPartiallyVisibleItemPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.findLastPartiallyVisibleItemPosition(v10);
        v10 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.findViewByPosition -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.findViewByPosition(v11, v10);
        v9 = result;
        if (v9 == null) goto L_023a;
        if (v9 == v0) goto L_023a;
        return v9;
        v6 = v6 + 1;
        goto L_01fa;
        return v1;
    }

    public void method_32642() {
        v4 = this;
        v5 = v10;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.onInitializeAccessibilityEvent(v4, v5);
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v4);
        v0 = result;
        if (v0 <= 0) goto L_0068;
        v0 = 0;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemClosestToStart -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemClosestToStart(v4, v0);
        v1 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemClosestToEnd -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemClosestToEnd(v4, v0);
        v0 = result;
        if (v1 == null) goto L_0066;
        if (v0 != null) goto L_0036;
        goto L_0066;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getPosition(v4, v1);
        v2 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getPosition(v4, v0);
        v3 = result;
        if (v2 >= v3) goto L_0058;
        android.view.accessibility.AccessibilityEvent.setFromIndex(v5, v2);
        android.view.accessibility.AccessibilityEvent.setToIndex(v5, v3);
        goto L_0068;
        android.view.accessibility.AccessibilityEvent.setFromIndex(v5, v3);
        android.view.accessibility.AccessibilityEvent.setToIndex(v5, v2);
        goto L_0068;
        return;
        return;
    }

    public void method_32643() {
        v10 = this;
        v11 = v19;
        v12 = v20;
        v13 = v21;
        v14 = v22;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v13);
        v0 = result;
        v1 = (v0 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) ? 1 : 0;
        if (v1 != null) goto L_002c;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.onInitializeAccessibilityNodeInfoForItem(v10, v13, v14);
        return;
        v1 = v0;
        v1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) v0;
        v2 = v10.mOrientation; // int
        v3 = 1;
        if (v2 != null) goto L_0072;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.getSpanIndex -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.getSpanIndex(v1);
        v4 = result;
        v2 = v1.mFullSpan; // boolean
        if (v2 == null) goto L_0056;
        v3 = v10.mSpanCount; // int
        v5 = v3;
        goto L_0058;
        v5 = 1;
        v6 = -1;
        v7 = -1;
        v8 = v1.mFullSpan; // boolean
        v9 = 0;
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat.obtain(v4, v5, v6, v7, v8, v9); // androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat
        v2 = result;
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setCollectionItemInfo(v14, v2);
        goto L_00a6;
        v2 = -1;
        v4 = -1;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.getSpanIndex -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.getSpanIndex(v1);
        v5 = result;
        v6 = v1.mFullSpan; // boolean
        if (v6 == null) goto L_008e;
        v3 = v10.mSpanCount; // int
        v6 = v3;
        goto L_0090;
        v6 = 1;
        v7 = v1.mFullSpan; // boolean
        v8 = 0;
        v3 = v2;
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat.obtain(v3, v4, v5, v6, v7, v8); // androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat
        v2 = result;
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setCollectionItemInfo(v14, v2);
        return;
    }

    public void method_32644() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = 1;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.handleUpdate(v1, v3, v4, v0);
        return;
    }

    public void method_32645() {
        v1 = this;
        v2 = v7;
        v0 = v1.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.clear(v0);
        androidx.recyclerview.widget.StaggeredGridLayoutManager.requestLayout(v1);
        return;
    }

    public void method_32646() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = 8;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.handleUpdate(v1, v3, v4, v0);
        return;
    }

    public void method_32647() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = 2;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.handleUpdate(v1, v3, v4, v0);
        return;
    }

    public void method_32648() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = 4;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.handleUpdate(v1, v3, v4, v0);
        return;
    }

    public void method_32649() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 1;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.onLayoutChildren(v1, v2, v3, v0);
        return;
    }

    public void method_32651() {
        v1 = this;
        v2 = v7;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.onLayoutCompleted(v1, v2);
        v0 = -1;
        v1.mPendingScrollPosition = v0; // int
        v0 = -0.0f; // 0x80000000
        v1.mPendingScrollPositionOffset = v0; // int
        v0 = 0;
        v1.mPendingSavedState = v0; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        v0 = v1.mAnchorInfo; // androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo
        androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo.reset(v0);
        return;
    }

    public void method_32652() {
        v1 = this;
        v2 = v7;
        v0 = (v2 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) ? 1 : 0;
        if (v0 == null) goto L_0020;
        v0 = v2;
        v0 = (androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) v0;
        v1.mPendingSavedState = v0; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        androidx.recyclerview.widget.StaggeredGridLayoutManager.requestLayout(v1);
        return;
    }

    public void method_32653() {
        v4 = this;
        v0 = v4.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        if (v0 == null) goto L_001c;
        v0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState();
        v1 = v4.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        v0 = /* new androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState(v1); */ androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState.<init>(v0, v1);
        return v0;
        v0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState();
        v0 = /* new androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState(); */ androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState.<init>(v0);
        v1 = v4.mReverseLayout; // boolean
        v0.mReverseLayout = v1; // boolean
        v1 = v4.mLastLayoutFromEnd; // boolean
        v0.mAnchorLayoutFromEnd = v1; // boolean
        v1 = v4.mLastLayoutRTL; // boolean
        v0.mLastLayoutRTL = v1; // boolean
        v1 = v4.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        v2 = 0;
        if (v1 == null) goto L_0074;
        v1 = v1.mData; // int[]
        if (v1 == null) goto L_0074;
        v1 = v4.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        v1 = v1.mData; // int[]
        v0.mSpanLookup = v1; // int[]
        v1 = v0.mSpanLookup; // int[]
        v1 = v1.length;
        v0.mSpanLookupSize = v1; // int
        v1 = v4.mLazySpanLookup; // androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup
        v1 = v1.mFullSpanItems; // java.util.List
        v0.mFullSpanItems = v1; // java.util.List
        goto L_0078;
        v0.mSpanLookupSize = v2; // int
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v4);
        v1 = result;
        if (v1 <= 0) goto L_012e;
        v1 = v4.mLastLayoutFromEnd; // boolean
        if (v1 == null) goto L_0096;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getLastChildPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getLastChildPosition(v4);
        v1 = result;
        goto L_009e;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getFirstChildPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getFirstChildPosition(v4);
        v1 = result;
        v0.mAnchorPosition = v1; // int
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemPositionInt -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.findFirstVisibleItemPositionInt(v4);
        v1 = result;
        v0.mVisibleAnchorPosition = v1; // int
        v1 = v4.mSpanCount; // int
        v0.mSpanOffsetsSize = v1; // int
        v1 = v4.mSpanCount; // int
        v1 = new int[v1];
        v0.mSpanOffsets = v1; // int[]
        v1 = 0;
        v2 = v4.mSpanCount; // int
        if (v1 >= v2) goto L_012c;
        v2 = v4.mLastLayoutFromEnd; // boolean
        v3 = -0.0f; // 0x80000000
        if (v2 == null) goto L_00fc;
        v2 = v4.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v2 = v0[v2];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getEndLine(v2, v3);
        v2 = result;
        if (v2 == v3) goto L_011e;
        v3 = v4.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v3);
        v3 = result;
        v2 -= v3;
        goto L_011e;
        v2 = v4.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v2 = v0[v2];
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.getStartLine(v2, v3);
        v2 = result;
        if (v2 == v3) goto L_011e;
        v3 = v4.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v3);
        v3 = result;
        v2 -= v3;
        v3 = v0.mSpanOffsets; // int[]
        v0[v3] = v2;
        v1 = v1 + 1;
        goto L_00c4;
        goto L_013c;
        v1 = -1;
        v0.mAnchorPosition = v1; // int
        v0.mVisibleAnchorPosition = v1; // int
        v0.mSpanOffsetsSize = v2; // int
        return v0;
    }

    public void method_32654() {
        v0 = this;
        v1 = v6;
        if (v1 != null) goto L_0012;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.checkForGaps -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.checkForGaps(v0);
        return;
    }

     void method_32656() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        if (v5 <= 0) goto L_001c;
        v0 = 1;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getLastChildPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getLastChildPosition(v4);
        v1 = result;
        goto L_0026;
        v0 = -1;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getFirstChildPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getFirstChildPosition(v4);
        v1 = result;
        v2 = v4.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v3 = 1;
        v2.mRecycle = v3; // boolean
        androidx.recyclerview.widget.StaggeredGridLayoutManager.updateLayoutState(v4, v1, v6);
        androidx.recyclerview.widget.StaggeredGridLayoutManager.setLayoutStateDirection(v4, v0);
        v2 = v4.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v3 = v2.mItemDirection; // int
        v3 += v1;
        v2.mCurrentPosition = v3; // int
        v2 = v4.mLayoutState; // androidx.recyclerview.widget.LayoutState
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v5);
        v3 = result;
        v2.mAvailable = v3; // int
        return;
    }

     void method_32668() {
        v6 = this;
        v7 = v14;
        v8 = v15;
        v9 = v16;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getChildCount(v6);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_0078;
        if (v7 != null) goto L_0024;
        goto L_0078;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.prepareLayoutStateForDelta(v6, v7, v9);
        v0 = v6.mLayoutState; // androidx.recyclerview.widget.LayoutState
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.fill -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.fill(v6, v8, v0, v9);
        v0 = result;
        v2 = v6.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v2 = v2.mAvailable; // int
        if (v2 >= v0) goto L_0046;
        v3 = v7;
        goto L_0050;
        if (v7 >= 0) goto L_004e;
        v3 = -v0;
        goto L_0050;
        v3 = v0;
        v4 = v6.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        v5 = -v3;
        androidx.recyclerview.widget.OrientationHelper.offsetChildren(v4, v5);
        v4 = v6.mShouldReverseLayout; // boolean
        v6.mLastLayoutFromEnd = v4; // boolean
        v4 = v6.mLayoutState; // androidx.recyclerview.widget.LayoutState
        v4.mAvailable = v1; // int
        v1 = v6.mLayoutState; // androidx.recyclerview.widget.LayoutState
        androidx.recyclerview.widget.StaggeredGridLayoutManager.recycle(v6, v8, v1);
        return v3;
        return v1;
    }

    public void method_32669() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.scrollBy -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.scrollBy(v1, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public void method_32670() {
        v1 = this;
        v2 = v7;
        v0 = v1.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        if (v0 == null) goto L_0022;
        v0 = v0.mAnchorPosition; // int
        if (v0 == v2) goto L_0022;
        v0 = v1.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState.invalidateAnchorPositionInfo(v0);
        v1.mPendingScrollPosition = v2; // int
        v0 = -0.0f; // 0x80000000
        v1.mPendingScrollPositionOffset = v0; // int
        androidx.recyclerview.widget.StaggeredGridLayoutManager.requestLayout(v1);
        return;
    }

    public void method_32671() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        if (v0 == null) goto L_001a;
        androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState.invalidateAnchorPositionInfo(v0);
        v1.mPendingScrollPosition = v2; // int
        v1.mPendingScrollPositionOffset = v3; // int
        androidx.recyclerview.widget.StaggeredGridLayoutManager.requestLayout(v1);
        return;
    }

    public void method_32672() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.scrollBy -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.scrollBy(v1, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public void method_32673() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.assertNotInLayoutOrScroll(v2, v0);
        v0 = v2.mGapStrategy; // int
        if (v3 != v0) goto L_001a;
        return;
        if (v3 == null) goto L_0038;
        v0 = 2;
        if (v3 != v0) goto L_0026;
        goto L_0038;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "invalid gap strategy. Must be GAP_HANDLING_NONE or GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v2.mGapStrategy = v3; // int
        androidx.recyclerview.widget.StaggeredGridLayoutManager.requestLayout(v2);
        return;
    }

    public void method_32676() {
        v6 = this;
        v7 = v14;
        v8 = v15;
        v9 = v16;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingLeft -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingLeft(v6);
        v0 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingRight -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingRight(v6);
        v1 = result;
        v0 += v1;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingTop -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingTop(v6);
        v1 = result;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingBottom -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getPaddingBottom(v6);
        v2 = result;
        v1 += v2;
        v2 = v6.mOrientation; // int
        v3 = 1;
        if (v2 != v3) goto L_0078;
        // virtual: android.graphics.Rect.height -> int
        result = android.graphics.Rect.height(v7);
        v2 = result;
        v2 += v1;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getMinimumHeight -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getMinimumHeight(v6);
        v3 = result;
        // static: androidx.recyclerview.widget.StaggeredGridLayoutManager.chooseSize -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.chooseSize(v9, v2, v3);
        v3 = result;
        v4 = v6.mSizePerSpan; // int
        v5 = v6.mSpanCount; // int
        v4 = v4 * v5;
        v4 += v0;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getMinimumWidth -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getMinimumWidth(v6);
        v5 = result;
        // static: androidx.recyclerview.widget.StaggeredGridLayoutManager.chooseSize -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.chooseSize(v8, v4, v5);
        v2 = result;
        goto L_00b4;
        // virtual: android.graphics.Rect.width -> int
        result = android.graphics.Rect.width(v7);
        v2 = result;
        v2 += v0;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getMinimumWidth -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getMinimumWidth(v6);
        v3 = result;
        // static: androidx.recyclerview.widget.StaggeredGridLayoutManager.chooseSize -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.chooseSize(v8, v2, v3);
        v3 = result;
        v4 = v6.mSizePerSpan; // int
        v5 = v6.mSpanCount; // int
        v4 = v4 * v5;
        v4 += v1;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getMinimumHeight -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getMinimumHeight(v6);
        v5 = result;
        // static: androidx.recyclerview.widget.StaggeredGridLayoutManager.chooseSize -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.chooseSize(v9, v4, v5);
        v4 = result;
        v2 = v3;
        v3 = v4;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.setMeasuredDimension(v6, v2, v3);
        return;
    }

    public void method_32677() {
        v2 = this;
        v3 = v8;
        if (v3 == null) goto L_0026;
        v0 = 1;
        if (v3 != v0) goto L_0014;
        goto L_0026;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "invalid orientation.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = 0;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.assertNotInLayoutOrScroll(v2, v0);
        v0 = v2.mOrientation; // int
        if (v3 != v0) goto L_0038;
        return;
        v2.mOrientation = v3; // int
        v0 = v2.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        v1 = v2.mSecondaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        v2.mPrimaryOrientation = v1; // androidx.recyclerview.widget.OrientationHelper
        v2.mSecondaryOrientation = v0; // androidx.recyclerview.widget.OrientationHelper
        androidx.recyclerview.widget.StaggeredGridLayoutManager.requestLayout(v2);
        return;
    }

    public void method_32678() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.assertNotInLayoutOrScroll(v1, v0);
        v0 = v1.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        if (v0 == null) goto L_0028;
        v0 = v0.mReverseLayout; // boolean
        if (v0 == v2) goto L_0028;
        v0 = v1.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        v0.mReverseLayout = v2; // boolean
        v1.mReverseLayout = v2; // boolean
        androidx.recyclerview.widget.StaggeredGridLayoutManager.requestLayout(v1);
        return;
    }

    public void method_32679() {
        v3 = this;
        v4 = v9;
        v0 = 0;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.assertNotInLayoutOrScroll(v3, v0);
        v0 = v3.mSpanCount; // int
        if (v4 == v0) goto L_0068;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.invalidateSpanAssignments(v3);
        v3.mSpanCount = v4; // int
        v0 = new java.util.BitSet();
        v1 = v3.mSpanCount; // int
        v0 = /* new java.util.BitSet(v1); */ java.util.BitSet.<init>(v0, v1);
        v3.mRemainingSpans = v0; // java.util.BitSet
        v0 = v3.mSpanCount; // int
        v0 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[v0];
        v3.mSpans = v0; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v0 = 0;
        v1 = v3.mSpanCount; // int
        if (v0 >= v1) goto L_0062;
        v1 = v3.mSpans; // androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[]
        v2 = new androidx.recyclerview.widget.StaggeredGridLayoutManager$Span();
        v2 = /* new androidx.recyclerview.widget.StaggeredGridLayoutManager$Span(v3, v0); */ androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.<init>(v2, v3, v0);
        v0[v1] = v2;
        v0 = v0 + 1;
        goto L_0042;
        androidx.recyclerview.widget.StaggeredGridLayoutManager.requestLayout(v3);
        return;
    }

    public void method_32682() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = new androidx.recyclerview.widget.LinearSmoothScroller();
        // virtual: androidx.recyclerview.widget.RecyclerView.getContext -> android.content.Context
        result = androidx.recyclerview.widget.RecyclerView.getContext(v3);
        v1 = result;
        v0 = /* new androidx.recyclerview.widget.LinearSmoothScroller(v1); */ androidx.recyclerview.widget.LinearSmoothScroller.<init>(v0, v1);
        androidx.recyclerview.widget.LinearSmoothScroller.setTargetPosition(v0, v5);
        androidx.recyclerview.widget.StaggeredGridLayoutManager.startSmoothScroll(v2, v0);
        return;
    }

    public void method_32684() {
        v1 = this;
        v0 = v1.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        if (v0 != null) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

     void method_32687() {
        v7 = this;
        v8 = v14;
        v9 = v15;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.isPreLayout -> boolean
        result = androidx.recyclerview.widget.RecyclerView$State.isPreLayout(v8);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_01d8;
        v0 = v7.mPendingScrollPosition; // int
        v2 = -1;
        if (v0 != v2) goto L_0028;
        goto L_01d8;
        v3 = -0.0f; // 0x80000000
        if (v0 < 0) goto L_01ce;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v8);
        v4 = result;
        if (v0 < v4) goto L_0040;
        goto L_01ce;
        v0 = v7.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        v4 = 1;
        if (v0 == null) goto L_0070;
        v0 = v0.mAnchorPosition; // int
        if (v0 == v2) goto L_0070;
        v0 = v7.mPendingSavedState; // androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState
        v0 = v0.mSpanOffsetsSize; // int
        if (v0 >= v4) goto L_0060;
        goto L_0070;
        v9.mOffset = v3; // int
        v0 = v7.mPendingScrollPosition; // int
        v9.mPosition = v0; // int
        goto L_01cc;
        v0 = v7.mPendingScrollPosition; // int
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.findViewByPosition -> android.view.View
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.findViewByPosition(v7, v0);
        v0 = result;
        if (v0 == null) goto L_0192;
        v1 = v7.mShouldReverseLayout; // boolean
        if (v1 == null) goto L_0092;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getLastChildPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getLastChildPosition(v7);
        v1 = result;
        goto L_009a;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.getFirstChildPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.getFirstChildPosition(v7);
        v1 = result;
        v9.mPosition = v1; // int
        v1 = v7.mPendingScrollPositionOffset; // int
        if (v1 == v3) goto L_00fe;
        v1 = v9.mLayoutFromEnd; // boolean
        if (v1 == null) goto L_00d6;
        v1 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v1);
        v1 = result;
        v2 = v7.mPendingScrollPositionOffset; // int
        v1 -= v2;
        v2 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v2, v0);
        v2 = result;
        v2 = v1 - v2;
        v9.mOffset = v2; // int
        goto L_00fc;
        v1 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v1);
        v1 = result;
        v2 = v7.mPendingScrollPositionOffset; // int
        v1 += v2;
        v2 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v2, v0);
        v2 = result;
        v2 = v1 - v2;
        v9.mOffset = v2; // int
        return v4;
        v1 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement(v1, v0);
        v1 = result;
        v2 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTotalSpace -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTotalSpace(v2);
        v2 = result;
        if (v1 <= v2) goto L_0142;
        v2 = v9.mLayoutFromEnd; // boolean
        if (v2 == null) goto L_0130;
        v2 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v2);
        v2 = result;
        goto L_013c;
        v2 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v2);
        v2 = result;
        v9.mOffset = v2; // int
        return v4;
        v2 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v2, v0);
        v2 = result;
        v5 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v5);
        v5 = result;
        v2 -= v5;
        if (v2 >= 0) goto L_0168;
        v3 = -v2;
        v9.mOffset = v3; // int
        return v4;
        v5 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v5);
        v5 = result;
        v6 = v7.mPrimaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v6, v0);
        v6 = result;
        v5 -= v6;
        if (v5 >= 0) goto L_018c;
        v9.mOffset = v5; // int
        return v4;
        v9.mOffset = v3; // int
        goto L_01ca;
        v2 = v7.mPendingScrollPosition; // int
        v9.mPosition = v2; // int
        v2 = v7.mPendingScrollPositionOffset; // int
        if (v2 != v3) goto L_01c0;
        v2 = v9.mPosition; // int
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.calculateScrollDirectionForPosition -> int
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.calculateScrollDirectionForPosition(v7, v2);
        v2 = result;
        if (v2 != v4) goto L_01b4;
        v1 = 1;
        v9.mLayoutFromEnd = v1; // boolean
        androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo.assignCoordinateFromPadding(v9);
        goto L_01c6;
        androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo.assignCoordinateFromPadding(v9, v2);
        v9.mInvalidateOffsets = v4; // boolean
        return v4;
        v7.mPendingScrollPosition = v2; // int
        v7.mPendingScrollPositionOffset = v3; // int
        return v1;
        return v1;
    }

     void method_32688() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.recyclerview.widget.StaggeredGridLayoutManager.updateAnchorFromPendingData -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.updateAnchorFromPendingData(v1, v2, v3);
        v0 = result;
        if (v0 == null) goto L_001a;
        return;
        // direct: androidx.recyclerview.widget.StaggeredGridLayoutManager.updateAnchorFromChildren -> boolean
        result = androidx.recyclerview.widget.StaggeredGridLayoutManager.updateAnchorFromChildren(v1, v2, v3);
        v0 = result;
        if (v0 == null) goto L_0028;
        return;
        androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo.assignCoordinateFromPadding(v3);
        v0 = 0;
        v3.mPosition = v0; // int
        return;
    }

     void method_32690() {
        v1 = this;
        v2 = v7;
        v0 = v1.mSpanCount; // int
        v0 = v2 / v0;
        v1.mSizePerSpan = v0; // int
        v0 = v1.mSecondaryOrientation; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getMode -> int
        result = androidx.recyclerview.widget.OrientationHelper.getMode(v0);
        v0 = result;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v2, v0);
        v0 = result;
        v1.mFullSizeSpec = v0; // int
        return;
    }

}
