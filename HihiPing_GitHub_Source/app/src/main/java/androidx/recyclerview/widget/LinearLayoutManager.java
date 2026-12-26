package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/LinearLayoutManager;
public class LinearLayoutManager extends androidx.recyclerview.widget.RecyclerView$LayoutManager implements androidx.recyclerview.widget.ItemTouchHelper$ViewDropHandler, androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider {

    // --- Static Fields ---
    static final boolean DEBUG;
    public static final int HORIZONTAL;
    public static final int INVALID_OFFSET;
    private static final float MAX_SCROLL_FACTOR;
    private static java.lang.String TAG;
    public static final int VERTICAL;

    // --- Instance Fields ---
    final androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo mAnchorInfo;
    private int mInitialPrefetchItemCount;
    private boolean mLastStackFromEnd;
    private final androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult mLayoutChunkResult;
    private androidx.recyclerview.widget.LinearLayoutManager$LayoutState mLayoutState;
     int mOrientation;
     androidx.recyclerview.widget.OrientationHelper mOrientationHelper;
     androidx.recyclerview.widget.LinearLayoutManager$SavedState mPendingSavedState;
     int mPendingScrollPosition;
     int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private boolean mReverseLayout;
     boolean mShouldReverseLayout;
    private boolean mSmoothScrollbarEnabled;
    private boolean mStackFromEnd;

    static {
        v0 = "LinearLayoutManager";
        androidx.recyclerview.widget.LinearLayoutManager.TAG = v0; // static java.lang.String
        return;
    }

    public void LinearLayoutManager(android.content.Context p0) {
        v2 = this;
        v3 = p0;
        v0 = 1;
        v1 = 0;
        v2 = /* new androidx.recyclerview.widget.LinearLayoutManager(v3, v0, v1); */ androidx.recyclerview.widget.LinearLayoutManager.<init>(v2, v3, v0, v1);
        return;
    }

    public void LinearLayoutManager(android.content.Context p0, int p1, boolean p2) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v2 = /* new androidx.recyclerview.widget.RecyclerView$LayoutManager(); */ androidx.recyclerview.widget.RecyclerView$LayoutManager.<init>(v2);
        v0 = 1;
        v2.mOrientation = v0; // int
        v1 = 0;
        v2.mReverseLayout = v1; // boolean
        v2.mShouldReverseLayout = v1; // boolean
        v2.mStackFromEnd = v1; // boolean
        v2.mSmoothScrollbarEnabled = v0; // boolean
        v0 = -1;
        v2.mPendingScrollPosition = v0; // int
        v0 = -0.0f; // 0x80000000
        v2.mPendingScrollPositionOffset = v0; // int
        v0 = 0;
        v2.mPendingSavedState = v0; // androidx.recyclerview.widget.LinearLayoutManager$SavedState
        v0 = new androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo();
        v0 = /* new androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo(); */ androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo.<init>(v0);
        v2.mAnchorInfo = v0; // androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo
        v0 = new androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult();
        v0 = /* new androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult(); */ androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult.<init>(v0);
        v2.mLayoutChunkResult = v0; // androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult
        v0 = 2;
        v2.mInitialPrefetchItemCount = v0; // int
        androidx.recyclerview.widget.LinearLayoutManager.setOrientation(v2, v4);
        androidx.recyclerview.widget.LinearLayoutManager.setReverseLayout(v2, v5);
        return;
    }

    public void LinearLayoutManager(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v2 = /* new androidx.recyclerview.widget.RecyclerView$LayoutManager(); */ androidx.recyclerview.widget.RecyclerView$LayoutManager.<init>(v2);
        v0 = 1;
        v2.mOrientation = v0; // int
        v1 = 0;
        v2.mReverseLayout = v1; // boolean
        v2.mShouldReverseLayout = v1; // boolean
        v2.mStackFromEnd = v1; // boolean
        v2.mSmoothScrollbarEnabled = v0; // boolean
        v0 = -1;
        v2.mPendingScrollPosition = v0; // int
        v0 = -0.0f; // 0x80000000
        v2.mPendingScrollPositionOffset = v0; // int
        v0 = 0;
        v2.mPendingSavedState = v0; // androidx.recyclerview.widget.LinearLayoutManager$SavedState
        v0 = new androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo();
        v0 = /* new androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo(); */ androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo.<init>(v0);
        v2.mAnchorInfo = v0; // androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo
        v0 = new androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult();
        v0 = /* new androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult(); */ androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult.<init>(v0);
        v2.mLayoutChunkResult = v0; // androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult
        v0 = 2;
        v2.mInitialPrefetchItemCount = v0; // int
        // static: androidx.recyclerview.widget.LinearLayoutManager.getProperties -> androidx.recyclerview.widget.RecyclerView$LayoutManager$Properties
        result = androidx.recyclerview.widget.LinearLayoutManager.getProperties(v3, v4, v5, v6);
        v0 = result;
        v1 = v0.orientation; // int
        androidx.recyclerview.widget.LinearLayoutManager.setOrientation(v2, v1);
        v1 = v0.reverseLayout; // boolean
        androidx.recyclerview.widget.LinearLayoutManager.setReverseLayout(v2, v1);
        v1 = v0.stackFromEnd; // boolean
        androidx.recyclerview.widget.LinearLayoutManager.setStackFromEnd(v2, v1);
        return;
    }

    private int computeScrollExtent(androidx.recyclerview.widget.RecyclerView$State p0) {
        v7 = this;
        v8 = p0;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v7);
        v0 = result;
        if (v0 != null) goto L_0018;
        v0 = 0;
        return v0;
        androidx.recyclerview.widget.LinearLayoutManager.ensureLayoutState(v7);
        v2 = v7.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        v0 = v7.mSmoothScrollbarEnabled; // boolean
        v1 = 1;
        v0 ^= v1;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.findFirstVisibleChildClosestToStart -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findFirstVisibleChildClosestToStart(v7, v0, v1);
        v3 = result;
        v0 = v7.mSmoothScrollbarEnabled; // boolean
        v0 ^= v1;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.findFirstVisibleChildClosestToEnd -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findFirstVisibleChildClosestToEnd(v7, v0, v1);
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
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v8);
        v0 = result;
        if (v0 != null) goto L_0018;
        v0 = 0;
        return v0;
        androidx.recyclerview.widget.LinearLayoutManager.ensureLayoutState(v8);
        v2 = v8.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        v0 = v8.mSmoothScrollbarEnabled; // boolean
        v1 = 1;
        v0 ^= v1;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.findFirstVisibleChildClosestToStart -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findFirstVisibleChildClosestToStart(v8, v0, v1);
        v3 = result;
        v0 = v8.mSmoothScrollbarEnabled; // boolean
        v0 ^= v1;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.findFirstVisibleChildClosestToEnd -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findFirstVisibleChildClosestToEnd(v8, v0, v1);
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
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v7);
        v0 = result;
        if (v0 != null) goto L_0018;
        v0 = 0;
        return v0;
        androidx.recyclerview.widget.LinearLayoutManager.ensureLayoutState(v7);
        v2 = v7.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        v0 = v7.mSmoothScrollbarEnabled; // boolean
        v1 = 1;
        v0 ^= v1;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.findFirstVisibleChildClosestToStart -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findFirstVisibleChildClosestToStart(v7, v0, v1);
        v3 = result;
        v0 = v7.mSmoothScrollbarEnabled; // boolean
        v0 ^= v1;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.findFirstVisibleChildClosestToEnd -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findFirstVisibleChildClosestToEnd(v7, v0, v1);
        v4 = result;
        v6 = v7.mSmoothScrollbarEnabled; // boolean
        v1 = v8;
        v5 = v7;
        result = androidx.recyclerview.widget.ScrollbarHelper.computeScrollRange(v1, v2, v3, v4, v5, v6); // int
        v0 = result;
        return v0;
    }

    private android.view.View findFirstPartiallyOrCompletelyInvisibleChild(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v2);
        v0 = result;
        v1 = 0;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.findOnePartiallyOrCompletelyInvisibleChild -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findOnePartiallyOrCompletelyInvisibleChild(v2, v1, v0);
        v0 = result;
        return v0;
    }

    private android.view.View findFirstReferenceChild(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v6);
        v4 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v8);
        v5 = result;
        v3 = 0;
        v0 = v6;
        v1 = v7;
        v2 = v8;
        result = androidx.recyclerview.widget.LinearLayoutManager.findReferenceChild(v0, v1, v2, v3, v4, v5); // android.view.View
        v0 = result;
        return v0;
    }

    private android.view.View findFirstVisibleChildClosestToEnd(boolean p0, boolean p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = v2.mShouldReverseLayout; // boolean
        if (v0 == null) goto L_0028;
        v0 = 0;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v2);
        v1 = result;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.findOneVisibleChild -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findOneVisibleChild(v2, v0, v1, v3, v4);
        v0 = result;
        return v0;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v2);
        v0 = result;
        v0 = v0 + -1;
        v1 = -1;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.findOneVisibleChild -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findOneVisibleChild(v2, v0, v1, v3, v4);
        v0 = result;
        return v0;
    }

    private android.view.View findFirstVisibleChildClosestToStart(boolean p0, boolean p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = v2.mShouldReverseLayout; // boolean
        if (v0 == null) goto L_002c;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v2);
        v0 = result;
        v0 = v0 + -1;
        v1 = -1;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.findOneVisibleChild -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findOneVisibleChild(v2, v0, v1, v3, v4);
        v0 = result;
        return v0;
        v0 = 0;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v2);
        v1 = result;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.findOneVisibleChild -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findOneVisibleChild(v2, v0, v1, v3, v4);
        v0 = result;
        return v0;
    }

    private android.view.View findLastPartiallyOrCompletelyInvisibleChild(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v2);
        v0 = result;
        v0 = v0 + -1;
        v1 = -1;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.findOnePartiallyOrCompletelyInvisibleChild -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findOnePartiallyOrCompletelyInvisibleChild(v2, v0, v1);
        v0 = result;
        return v0;
    }

    private android.view.View findLastReferenceChild(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v7);
        v0 = result;
        v4 = v0 + -1;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v9);
        v6 = result;
        v5 = -1;
        v1 = v7;
        v2 = v8;
        v3 = v9;
        result = androidx.recyclerview.widget.LinearLayoutManager.findReferenceChild(v1, v2, v3, v4, v5, v6); // android.view.View
        v0 = result;
        return v0;
    }

    private android.view.View findPartiallyOrCompletelyInvisibleChildClosestToEnd(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mShouldReverseLayout; // boolean
        if (v0 == null) goto L_001e;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.findFirstPartiallyOrCompletelyInvisibleChild -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findFirstPartiallyOrCompletelyInvisibleChild(v1, v2, v3);
        v0 = result;
        goto L_0026;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.findLastPartiallyOrCompletelyInvisibleChild -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findLastPartiallyOrCompletelyInvisibleChild(v1, v2, v3);
        v0 = result;
        return v0;
    }

    private android.view.View findPartiallyOrCompletelyInvisibleChildClosestToStart(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mShouldReverseLayout; // boolean
        if (v0 == null) goto L_001e;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.findLastPartiallyOrCompletelyInvisibleChild -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findLastPartiallyOrCompletelyInvisibleChild(v1, v2, v3);
        v0 = result;
        goto L_0026;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.findFirstPartiallyOrCompletelyInvisibleChild -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findFirstPartiallyOrCompletelyInvisibleChild(v1, v2, v3);
        v0 = result;
        return v0;
    }

    private android.view.View findReferenceChildClosestToEnd(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mShouldReverseLayout; // boolean
        if (v0 == null) goto L_001e;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.findFirstReferenceChild -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findFirstReferenceChild(v1, v2, v3);
        v0 = result;
        goto L_0026;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.findLastReferenceChild -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findLastReferenceChild(v1, v2, v3);
        v0 = result;
        return v0;
    }

    private android.view.View findReferenceChildClosestToStart(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mShouldReverseLayout; // boolean
        if (v0 == null) goto L_001e;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.findLastReferenceChild -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findLastReferenceChild(v1, v2, v3);
        v0 = result;
        goto L_0026;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.findFirstReferenceChild -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findFirstReferenceChild(v1, v2, v3);
        v0 = result;
        return v0;
    }

    private int fixLayoutEndGap(int p0, androidx.recyclerview.widget.RecyclerView$Recycler p1, androidx.recyclerview.widget.RecyclerView$State p2, boolean p3) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v0 = v3.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v0);
        v0 = result;
        v0 -= v4;
        v1 = 0;
        if (v0 <= 0) goto L_0060;
        v2 = -v0;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.scrollBy -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.scrollBy(v3, v2, v5, v6);
        v2 = result;
        v1 = -v2;
        v4 += v1;
        if (v7 == null) goto L_005e;
        v2 = v3.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v2);
        v2 = result;
        v0 = v2 - v4;
        if (v0 <= 0) goto L_005e;
        v2 = v3.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        androidx.recyclerview.widget.OrientationHelper.offsetChildren(v2, v0);
        v2 = v0 + v1;
        return v2;
        return v1;
        v2 = 0;
        return v2;
    }

    private int fixLayoutStartGap(int p0, androidx.recyclerview.widget.RecyclerView$Recycler p1, androidx.recyclerview.widget.RecyclerView$State p2, boolean p3) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v8 = p3;
        v0 = v4.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v0);
        v0 = result;
        v0 = v5 - v0;
        v1 = 0;
        if (v0 <= 0) goto L_0062;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.scrollBy -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.scrollBy(v4, v0, v6, v7);
        v2 = result;
        v1 = -v2;
        v5 += v1;
        if (v8 == null) goto L_0060;
        v2 = v4.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v2);
        v2 = result;
        v0 = v5 - v2;
        if (v0 <= 0) goto L_0060;
        v2 = v4.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        v3 = -v0;
        androidx.recyclerview.widget.OrientationHelper.offsetChildren(v2, v3);
        v2 = v1 - v0;
        return v2;
        return v1;
        v2 = 0;
        return v2;
    }

    private android.view.View getChildClosestToEnd() {
        v1 = this;
        v0 = v1.mShouldReverseLayout; // boolean
        if (v0 == null) goto L_0010;
        v0 = 0;
        goto L_001c;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v1);
        v0 = result;
        v0 = v0 + -1;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildAt(v1, v0);
        v0 = result;
        return v0;
    }

    private android.view.View getChildClosestToStart() {
        v1 = this;
        v0 = v1.mShouldReverseLayout; // boolean
        if (v0 == null) goto L_001a;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v1);
        v0 = result;
        v0 = v0 + -1;
        goto L_001c;
        v0 = 0;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildAt(v1, v0);
        v0 = result;
        return v0;
    }

    private void layoutForPredictiveAnimations(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, int p2, int p3) {
        v16 = this;
        v17 = p0;
        v18 = p1;
        v19 = p2;
        v20 = p3;
        v0 = v16;
        v1 = v17;
        v2 = v18;
        result = androidx.recyclerview.widget.RecyclerView$State.willRunPredictiveAnimations(v18); // boolean
        v3 = result;
        if (v3 == null) goto L_0196;
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v16); // int
        v3 = result;
        if (v3 == null) goto L_0196;
        result = androidx.recyclerview.widget.RecyclerView$State.isPreLayout(v18); // boolean
        v3 = result;
        if (v3 != null) goto L_0196;
        result = androidx.recyclerview.widget.LinearLayoutManager.supportsPredictiveItemAnimations(v16); // boolean
        v3 = result;
        if (v3 != null) goto L_005c;
        v11 = v19;
        v12 = v20;
        goto L_019e;
        v3 = 0;
        v4 = 0;
        result = androidx.recyclerview.widget.RecyclerView$Recycler.getScrapList(v17); // java.util.List
        v5 = result;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v5);
        v6 = result;
        v7 = 0;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildAt(v0, v7);
        v8 = result;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v0, v8);
        v8 = result;
        v9 = 0;
        if (v9 >= v6) goto L_00f2;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v5, v9);
        v10 = result;
        v10 = (androidx.recyclerview.widget.RecyclerView$ViewHolder) v0;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isRemoved -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isRemoved(v10);
        v11 = result;
        if (v11 == null) goto L_00a2;
        goto L_00ec;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.getLayoutPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.getLayoutPosition(v10);
        v11 = result;
        v12 = 1;
        if (v11 >= v8) goto L_00b4;
        v13 = 1;
        goto L_00b6;
        v13 = 0;
        v14 = v0.mShouldReverseLayout; // boolean
        v15 = -1;
        if (v13 == v14) goto L_00c2;
        v12 = -1;
        if (v12 != v15) goto L_00da;
        v13 = v0.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        v14 = v10.itemView; // android.view.View
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement(v13, v14);
        v13 = result;
        v3 += v13;
        goto L_00ec;
        v13 = v0.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        v14 = v10.itemView; // android.view.View
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement(v13, v14);
        v13 = result;
        v4 += v13;
        v9 = v9 + 1;
        goto L_0084;
        v9 = v0.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v9.mScrapList = v5; // java.util.List
        if (v3 <= 0) goto L_013e;
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildClosestToStart(v16); // android.view.View
        v9 = result;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v0, v9);
        v10 = result;
        v11 = v19;
        androidx.recyclerview.widget.LinearLayoutManager.updateLayoutStateToFillStart(v0, v10, v11);
        v10 = v0.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v10.mExtra = v3; // int
        v10 = v0.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v10.mAvailable = v7; // int
        v10 = v0.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        androidx.recyclerview.widget.LinearLayoutManager$LayoutState.assignPositionFromScrapList(v10);
        v10 = v0.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.fill -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.fill(v0, v1, v10, v2, v7);
        goto L_0142;
        v11 = v19;
        if (v4 <= 0) goto L_0186;
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildClosestToEnd(v16); // android.view.View
        v9 = result;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v0, v9);
        v10 = result;
        v12 = v20;
        androidx.recyclerview.widget.LinearLayoutManager.updateLayoutStateToFillEnd(v0, v10, v12);
        v10 = v0.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v10.mExtra = v4; // int
        v10 = v0.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v10.mAvailable = v7; // int
        v10 = v0.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        androidx.recyclerview.widget.LinearLayoutManager$LayoutState.assignPositionFromScrapList(v10);
        v10 = v0.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.fill -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.fill(v0, v1, v10, v2, v7);
        goto L_018a;
        v12 = v20;
        v7 = v0.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v9 = 0;
        v7.mScrapList = v9; // java.util.List
        return;
        v11 = v19;
        v12 = v20;
        return;
    }

    private void logChildren() {
        v5 = this;
        v0 = "LinearLayoutManager";
        v1 = "internal representation of views on the screen";
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v0, v1);
        v1 = 0;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v5);
        v2 = result;
        if (v1 >= v2) goto L_0082;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildAt(v5, v1);
        v2 = result;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "item ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v5, v2);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = ", coord:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = v5.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v4, v2);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v0, v3);
        v1 = v1 + 1;
        goto L_0018;
        v1 = "==============";
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v0, v1);
        return;
    }

    private void recycleByLayoutState(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.LinearLayoutManager$LayoutState p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = v4.mRecycle; // boolean
        if (v0 == null) goto L_0040;
        v0 = v4.mInfinite; // boolean
        if (v0 == null) goto L_001e;
        goto L_0040;
        v0 = v4.mLayoutDirection; // int
        v1 = -1;
        if (v0 != v1) goto L_0034;
        v0 = v4.mScrollingOffset; // int
        androidx.recyclerview.widget.LinearLayoutManager.recycleViewsFromEnd(v2, v3, v0);
        goto L_003e;
        v0 = v4.mScrollingOffset; // int
        androidx.recyclerview.widget.LinearLayoutManager.recycleViewsFromStart(v2, v3, v0);
        return;
        return;
    }

    private void recycleChildren(androidx.recyclerview.widget.RecyclerView$Recycler p0, int p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        if (v3 != v4) goto L_0016;
        return;
        if (v4 <= v3) goto L_0030;
        v0 = v4 + -1;
        if (v0 < v3) goto L_002e;
        androidx.recyclerview.widget.LinearLayoutManager.removeAndRecycleViewAt(v1, v0, v2);
        v0 = v0 + -1;
        goto L_001e;
        goto L_0042;
        v0 = v3;
        if (v0 <= v4) goto L_0042;
        androidx.recyclerview.widget.LinearLayoutManager.removeAndRecycleViewAt(v1, v0, v2);
        v0 = v0 + -1;
        goto L_0032;
        return;
    }

    private void recycleViewsFromEnd(androidx.recyclerview.widget.RecyclerView$Recycler p0, int p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v5);
        v0 = result;
        if (v7 >= 0) goto L_001a;
        return;
        v1 = v5.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEnd(v1);
        v1 = result;
        v1 -= v7;
        v2 = v5.mShouldReverseLayout; // boolean
        if (v2 == null) goto L_0072;
        v2 = 0;
        if (v2 >= v0) goto L_0070;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildAt(v5, v2);
        v3 = result;
        v4 = v5.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v4, v3);
        v4 = result;
        if (v4 < v1) goto L_0066;
        v4 = v5.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTransformedStartWithDecoration -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTransformedStartWithDecoration(v4, v3);
        v4 = result;
        if (v4 >= v1) goto L_0060;
        goto L_0066;
        v2 = v2 + 1;
        goto L_0032;
        v4 = 0;
        androidx.recyclerview.widget.LinearLayoutManager.recycleChildren(v5, v6, v4, v2);
        return;
        goto L_00b6;
        v2 = v0 + -1;
        if (v2 < 0) goto L_00b6;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildAt(v5, v2);
        v3 = result;
        v4 = v5.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v4, v3);
        v4 = result;
        if (v4 < v1) goto L_00aa;
        v4 = v5.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTransformedStartWithDecoration -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTransformedStartWithDecoration(v4, v3);
        v4 = result;
        if (v4 >= v1) goto L_00a4;
        goto L_00aa;
        v2 = v2 + -1;
        goto L_0076;
        v4 = v0 + -1;
        androidx.recyclerview.widget.LinearLayoutManager.recycleChildren(v5, v6, v4, v2);
        return;
        return;
    }

    private void recycleViewsFromStart(androidx.recyclerview.widget.RecyclerView$Recycler p0, int p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        if (v7 >= 0) goto L_0012;
        return;
        v0 = v7;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v5);
        v1 = result;
        v2 = v5.mShouldReverseLayout; // boolean
        if (v2 == null) goto L_006a;
        v2 = v1 + -1;
        if (v2 < 0) goto L_0068;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildAt(v5, v2);
        v3 = result;
        v4 = v5.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v4, v3);
        v4 = result;
        if (v4 > v0) goto L_005c;
        v4 = v5.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTransformedEndWithDecoration -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTransformedEndWithDecoration(v4, v3);
        v4 = result;
        if (v4 <= v0) goto L_0056;
        goto L_005c;
        v2 = v2 + -1;
        goto L_0028;
        v4 = v1 + -1;
        androidx.recyclerview.widget.LinearLayoutManager.recycleChildren(v5, v6, v4, v2);
        return;
        goto L_00aa;
        v2 = 0;
        if (v2 >= v1) goto L_00aa;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildAt(v5, v2);
        v3 = result;
        v4 = v5.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v4, v3);
        v4 = result;
        if (v4 > v0) goto L_00a0;
        v4 = v5.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTransformedEndWithDecoration -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTransformedEndWithDecoration(v4, v3);
        v4 = result;
        if (v4 <= v0) goto L_009a;
        goto L_00a0;
        v2 = v2 + 1;
        goto L_006c;
        v4 = 0;
        androidx.recyclerview.widget.LinearLayoutManager.recycleChildren(v5, v6, v4, v2);
        return;
        return;
    }

    private void resolveShouldLayoutReverse() {
        v2 = this;
        v0 = v2.mOrientation; // int
        v1 = 1;
        if (v0 == v1) goto L_0028;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.isLayoutRTL -> boolean
        result = androidx.recyclerview.widget.LinearLayoutManager.isLayoutRTL(v2);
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

    private boolean updateAnchorFromChildren(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo p2) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v6);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0020;
        return v1;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getFocusedChild -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getFocusedChild(v6);
        v0 = result;
        v2 = 1;
        if (v0 == null) goto L_004a;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo.isViewValidAsAnchor -> boolean
        result = androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo.isViewValidAsAnchor(v9, v0, v8);
        v3 = result;
        if (v3 == null) goto L_004a;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v6, v0);
        v1 = result;
        androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo.assignFromViewAndKeepVisibleRect(v9, v0, v1);
        return v2;
        v3 = v6.mLastStackFromEnd; // boolean
        v4 = v6.mStackFromEnd; // boolean
        if (v3 == v4) goto L_0058;
        return v1;
        v3 = v9.mLayoutFromEnd; // boolean
        if (v3 == null) goto L_006a;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.findReferenceChildClosestToEnd -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findReferenceChildClosestToEnd(v6, v7, v8);
        v3 = result;
        goto L_0072;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.findReferenceChildClosestToStart -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findReferenceChildClosestToStart(v6, v7, v8);
        v3 = result;
        if (v3 == null) goto L_0104;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v6, v3);
        v4 = result;
        androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo.assignFromView(v9, v3, v4);
        // virtual: androidx.recyclerview.widget.RecyclerView$State.isPreLayout -> boolean
        result = androidx.recyclerview.widget.RecyclerView$State.isPreLayout(v8);
        v4 = result;
        if (v4 != null) goto L_0102;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.supportsPredictiveItemAnimations -> boolean
        result = androidx.recyclerview.widget.LinearLayoutManager.supportsPredictiveItemAnimations(v6);
        v4 = result;
        if (v4 == null) goto L_0102;
        v4 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v4, v3);
        v4 = result;
        v5 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v5);
        v5 = result;
        if (v4 >= v5) goto L_00d6;
        v4 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v4, v3);
        v4 = result;
        v5 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v5);
        v5 = result;
        if (v4 >= v5) goto L_00d8;
        v1 = 1;
        if (v1 == null) goto L_0102;
        v4 = v9.mLayoutFromEnd; // boolean
        if (v4 == null) goto L_00f2;
        v4 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v4);
        v4 = result;
        goto L_00fe;
        v4 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v4);
        v4 = result;
        v9.mCoordinate = v4; // int
        return v2;
        return v1;
    }

    private boolean updateAnchorFromPendingData(androidx.recyclerview.widget.RecyclerView$State p0, androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo p1) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.isPreLayout -> boolean
        result = androidx.recyclerview.widget.RecyclerView$State.isPreLayout(v8);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_020e;
        v0 = v7.mPendingScrollPosition; // int
        v2 = -1;
        if (v0 != v2) goto L_0028;
        goto L_020e;
        v3 = -0.0f; // 0x80000000
        if (v0 < 0) goto L_0204;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v8);
        v4 = result;
        if (v0 < v4) goto L_0040;
        goto L_0204;
        v0 = v7.mPendingScrollPosition; // int
        v9.mPosition = v0; // int
        v0 = v7.mPendingSavedState; // androidx.recyclerview.widget.LinearLayoutManager$SavedState
        v2 = 1;
        if (v0 == null) goto L_00aa;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager$SavedState.hasValidAnchor -> boolean
        result = androidx.recyclerview.widget.LinearLayoutManager$SavedState.hasValidAnchor(v0);
        v0 = result;
        if (v0 == null) goto L_00aa;
        v0 = v7.mPendingSavedState; // androidx.recyclerview.widget.LinearLayoutManager$SavedState
        v0 = v0.mAnchorLayoutFromEnd; // boolean
        v9.mLayoutFromEnd = v0; // boolean
        v0 = v9.mLayoutFromEnd; // boolean
        if (v0 == null) goto L_008e;
        v0 = v7.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v0);
        v0 = result;
        v1 = v7.mPendingSavedState; // androidx.recyclerview.widget.LinearLayoutManager$SavedState
        v1 = v1.mAnchorOffset; // int
        v0 -= v1;
        v9.mCoordinate = v0; // int
        goto L_00a8;
        v0 = v7.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v0);
        v0 = result;
        v1 = v7.mPendingSavedState; // androidx.recyclerview.widget.LinearLayoutManager$SavedState
        v1 = v1.mAnchorOffset; // int
        v0 += v1;
        v9.mCoordinate = v0; // int
        return v2;
        v0 = v7.mPendingScrollPositionOffset; // int
        if (v0 != v3) goto L_01c4;
        v0 = v7.mPendingScrollPosition; // int
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.findViewByPosition -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findViewByPosition(v7, v0);
        v0 = result;
        if (v0 == null) goto L_0184;
        v3 = v7.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement(v3, v0);
        v3 = result;
        v4 = v7.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTotalSpace -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTotalSpace(v4);
        v4 = result;
        if (v3 <= v4) goto L_00e6;
        androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo.assignCoordinateFromPadding(v9);
        return v2;
        v4 = v7.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v4, v0);
        v4 = result;
        v5 = v7.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v5);
        v5 = result;
        v4 -= v5;
        if (v4 >= 0) goto L_011a;
        v5 = v7.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v5);
        v5 = result;
        v9.mCoordinate = v5; // int
        v9.mLayoutFromEnd = v1; // boolean
        return v2;
        v1 = v7.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v1);
        v1 = result;
        v5 = v7.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v5, v0);
        v5 = result;
        v1 -= v5;
        if (v1 >= 0) goto L_014e;
        v5 = v7.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v5);
        v5 = result;
        v9.mCoordinate = v5; // int
        v9.mLayoutFromEnd = v2; // boolean
        return v2;
        v5 = v9.mLayoutFromEnd; // boolean
        if (v5 == null) goto L_0172;
        v5 = v7.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v5, v0);
        v5 = result;
        v6 = v7.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTotalSpaceChange -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTotalSpaceChange(v6);
        v6 = result;
        v5 += v6;
        goto L_017e;
        v5 = v7.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v5, v0);
        v5 = result;
        v9.mCoordinate = v5; // int
        goto L_01c2;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v7);
        v3 = result;
        if (v3 <= 0) goto L_01bc;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildAt(v7, v1);
        v3 = result;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v7, v3);
        v3 = result;
        v4 = v7.mPendingScrollPosition; // int
        if (v4 >= v3) goto L_01ac;
        v4 = 1;
        goto L_01ae;
        v4 = 0;
        v5 = v7.mShouldReverseLayout; // boolean
        if (v4 != v5) goto L_01b8;
        v1 = 1;
        v9.mLayoutFromEnd = v1; // boolean
        androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo.assignCoordinateFromPadding(v9);
        return v2;
        v0 = v7.mShouldReverseLayout; // boolean
        v9.mLayoutFromEnd = v0; // boolean
        v0 = v7.mShouldReverseLayout; // boolean
        if (v0 == null) goto L_01ec;
        v0 = v7.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v0);
        v0 = result;
        v1 = v7.mPendingScrollPositionOffset; // int
        v0 -= v1;
        v9.mCoordinate = v0; // int
        goto L_0202;
        v0 = v7.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v0);
        v0 = result;
        v1 = v7.mPendingScrollPositionOffset; // int
        v0 += v1;
        v9.mCoordinate = v0; // int
        return v2;
        v7.mPendingScrollPosition = v2; // int
        v7.mPendingScrollPositionOffset = v3; // int
        return v1;
        return v1;
    }

    private void updateAnchorInfoForLayout(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.updateAnchorFromPendingData -> boolean
        result = androidx.recyclerview.widget.LinearLayoutManager.updateAnchorFromPendingData(v1, v3, v4);
        v0 = result;
        if (v0 == null) goto L_001e;
        return;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.updateAnchorFromChildren -> boolean
        result = androidx.recyclerview.widget.LinearLayoutManager.updateAnchorFromChildren(v1, v2, v3, v4);
        v0 = result;
        if (v0 == null) goto L_002c;
        return;
        androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo.assignCoordinateFromPadding(v4);
        v0 = v1.mStackFromEnd; // boolean
        if (v0 == null) goto L_0048;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v3);
        v0 = result;
        v0 = v0 + -1;
        goto L_004a;
        v0 = 0;
        v4.mPosition = v0; // int
        return;
    }

    private void updateLayoutState(int p0, int p1, boolean p2, androidx.recyclerview.widget.RecyclerView$State p3) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v0 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.resolveIsInfinite -> boolean
        result = androidx.recyclerview.widget.LinearLayoutManager.resolveIsInfinite(v6);
        v1 = result;
        v0.mInfinite = v1; // boolean
        v0 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getExtraLayoutSpace -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getExtraLayoutSpace(v6, v10);
        v1 = result;
        v0.mExtra = v1; // int
        v0 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v0.mLayoutDirection = v7; // int
        v0 = -1;
        v1 = 1;
        if (v7 != v1) goto L_00c4;
        v2 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v3 = v2.mExtra; // int
        v4 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndPadding(v4);
        v4 = result;
        v3 += v4;
        v2.mExtra = v3; // int
        // direct: androidx.recyclerview.widget.LinearLayoutManager.getChildClosestToEnd -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildClosestToEnd(v6);
        v2 = result;
        v3 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v4 = v6.mShouldReverseLayout; // boolean
        if (v4 == null) goto L_0074;
        goto L_0076;
        v0 = 1;
        v3.mItemDirection = v0; // int
        v0 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v6, v2);
        v1 = result;
        v3 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v3 = v3.mItemDirection; // int
        v1 += v3;
        v0.mCurrentPosition = v1; // int
        v0 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v1 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v1, v2);
        v1 = result;
        v0.mOffset = v1; // int
        v0 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v0, v2);
        v0 = result;
        v1 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v1);
        v1 = result;
        v0 -= v1;
        goto L_0142;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.getChildClosestToStart -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildClosestToStart(v6);
        v2 = result;
        v3 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v4 = v3.mExtra; // int
        v5 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v5);
        v5 = result;
        v4 += v5;
        v3.mExtra = v4; // int
        v3 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v4 = v6.mShouldReverseLayout; // boolean
        if (v4 == null) goto L_00f4;
        v0 = 1;
        v3.mItemDirection = v0; // int
        v0 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v6, v2);
        v1 = result;
        v3 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v3 = v3.mItemDirection; // int
        v1 += v3;
        v0.mCurrentPosition = v1; // int
        v0 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v1 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v1, v2);
        v1 = result;
        v0.mOffset = v1; // int
        v0 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v0, v2);
        v0 = result;
        v0 = -v0;
        v1 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v1);
        v1 = result;
        v0 += v1;
        v1 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v1.mAvailable = v8; // int
        if (v9 == null) goto L_015c;
        v1 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v2 = v1.mAvailable; // int
        v2 -= v0;
        v1.mAvailable = v2; // int
        v1 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v1.mScrollingOffset = v0; // int
        return;
    }

    private void updateLayoutStateToFillEnd(int p0, int p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v0 = v3.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v1 = v3.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v1);
        v1 = result;
        v1 -= v5;
        v0.mAvailable = v1; // int
        v0 = v3.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v1 = v3.mShouldReverseLayout; // boolean
        v2 = 1;
        if (v1 == null) goto L_0034;
        v1 = -1;
        goto L_0036;
        v1 = 1;
        v0.mItemDirection = v1; // int
        v0 = v3.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v0.mCurrentPosition = v4; // int
        v0 = v3.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v0.mLayoutDirection = v2; // int
        v0 = v3.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v0.mOffset = v5; // int
        v0 = v3.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v1 = -0.0f; // 0x80000000
        v0.mScrollingOffset = v1; // int
        return;
    }

    private void updateLayoutStateToFillEnd(androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo p0) {
        v2 = this;
        v3 = p0;
        v0 = v3.mPosition; // int
        v1 = v3.mCoordinate; // int
        androidx.recyclerview.widget.LinearLayoutManager.updateLayoutStateToFillEnd(v2, v0, v1);
        return;
    }

    private void updateLayoutStateToFillStart(int p0, int p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v0 = v3.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v1 = v3.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v1);
        v1 = result;
        v1 = v5 - v1;
        v0.mAvailable = v1; // int
        v0 = v3.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v0.mCurrentPosition = v4; // int
        v0 = v3.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v1 = v3.mShouldReverseLayout; // boolean
        v2 = -1;
        if (v1 == null) goto L_003e;
        v1 = 1;
        goto L_0040;
        v1 = -1;
        v0.mItemDirection = v1; // int
        v0 = v3.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v0.mLayoutDirection = v2; // int
        v0 = v3.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v0.mOffset = v5; // int
        v0 = v3.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v1 = -0.0f; // 0x80000000
        v0.mScrollingOffset = v1; // int
        return;
    }

    private void updateLayoutStateToFillStart(androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo p0) {
        v2 = this;
        v3 = p0;
        v0 = v3.mPosition; // int
        v1 = v3.mCoordinate; // int
        androidx.recyclerview.widget.LinearLayoutManager.updateLayoutStateToFillStart(v2, v0, v1);
        return;
    }

    public void method_29939() {
        v1 = this;
        v2 = v7;
        v0 = v1.mPendingSavedState; // androidx.recyclerview.widget.LinearLayoutManager$SavedState
        if (v0 != null) goto L_0016;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.assertNotInLayoutOrScroll(v1, v2);
        return;
    }

    public void method_29940() {
        v1 = this;
        v0 = v1.mOrientation; // int
        if (v0 != null) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

    public void method_29941() {
        v2 = this;
        v0 = v2.mOrientation; // int
        v1 = 1;
        if (v0 != v1) goto L_0010;
        goto L_0012;
        v1 = 0;
        return v1;
    }

    public void method_29942() {
        v4 = this;
        v5 = v13;
        v6 = v14;
        v7 = v15;
        v8 = v16;
        v0 = v4.mOrientation; // int
        if (v0 != null) goto L_0020;
        v0 = v5;
        goto L_0022;
        v0 = v6;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v4);
        v1 = result;
        if (v1 == null) goto L_0060;
        if (v0 != null) goto L_0034;
        goto L_0060;
        androidx.recyclerview.widget.LinearLayoutManager.ensureLayoutState(v4);
        v1 = 1;
        if (v0 <= 0) goto L_0044;
        v2 = 1;
        goto L_0046;
        v2 = -1;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v0);
        v3 = result;
        androidx.recyclerview.widget.LinearLayoutManager.updateLayoutState(v4, v2, v3, v1, v7);
        v1 = v4.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        androidx.recyclerview.widget.LinearLayoutManager.collectPrefetchPositionsForLayoutState(v4, v7, v1, v8);
        return;
        return;
    }

    public void method_29943() {
        v7 = this;
        v8 = v14;
        v9 = v15;
        v0 = v7.mPendingSavedState; // androidx.recyclerview.widget.LinearLayoutManager$SavedState
        v1 = 0;
        v2 = -1;
        if (v0 == null) goto L_0036;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager$SavedState.hasValidAnchor -> boolean
        result = androidx.recyclerview.widget.LinearLayoutManager$SavedState.hasValidAnchor(v0);
        v0 = result;
        if (v0 == null) goto L_0036;
        v0 = v7.mPendingSavedState; // androidx.recyclerview.widget.LinearLayoutManager$SavedState
        v0 = v0.mAnchorLayoutFromEnd; // boolean
        v3 = v7.mPendingSavedState; // androidx.recyclerview.widget.LinearLayoutManager$SavedState
        v3 = v3.mAnchorPosition; // int
        goto L_005a;
        androidx.recyclerview.widget.LinearLayoutManager.resolveShouldLayoutReverse(v7);
        v0 = v7.mShouldReverseLayout; // boolean
        v3 = v7.mPendingScrollPosition; // int
        if (v3 != v2) goto L_0056;
        if (v0 == null) goto L_0052;
        v3 = v8 + -1;
        goto L_0054;
        v3 = 0;
        goto L_005a;
        v3 = v7.mPendingScrollPosition; // int
        if (v0 == null) goto L_0060;
        goto L_0062;
        v2 = 1;
        v4 = v3;
        v5 = 0;
        v6 = v7.mInitialPrefetchItemCount; // int
        if (v5 >= v6) goto L_0084;
        if (v4 < 0) goto L_0084;
        if (v4 >= v8) goto L_0084;
        androidx.recyclerview.widget.RecyclerView$LayoutManager$LayoutPrefetchRegistry.addPosition(v9, v4, v1);
        v4 += v2;
        v5 = v5 + 1;
        goto L_0066;
        return;
    }

     void method_29944() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v0 = v5.mCurrentPosition; // int
        if (v0 < 0) goto L_0038;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v4);
        v1 = result;
        if (v0 >= v1) goto L_0038;
        v1 = 0;
        v2 = v5.mScrollingOffset; // int
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v2);
        v1 = result;
        androidx.recyclerview.widget.RecyclerView$LayoutManager$LayoutPrefetchRegistry.addPosition(v6, v0, v1);
        return;
    }

    public void method_29945() {
        v1 = this;
        v2 = v7;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.computeScrollExtent -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.computeScrollExtent(v1, v2);
        v0 = result;
        return v0;
    }

    public void method_29946() {
        v1 = this;
        v2 = v7;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.computeScrollOffset -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.computeScrollOffset(v1, v2);
        v0 = result;
        return v0;
    }

    public void method_29947() {
        v1 = this;
        v2 = v7;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.computeScrollRange -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.computeScrollRange(v1, v2);
        v0 = result;
        return v0;
    }

    public void method_29951() {
        v5 = this;
        v6 = v11;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v5);
        v0 = result;
        if (v0 != null) goto L_0018;
        v0 = 0;
        return v0;
        v0 = 0;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildAt(v5, v0);
        v1 = result;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v5, v1);
        v1 = result;
        v2 = 1;
        if (v6 >= v1) goto L_0032;
        v0 = 1;
        v3 = v5.mShouldReverseLayout; // boolean
        if (v0 == v3) goto L_003c;
        v2 = -1;
        v0 = v2;
        v2 = v5.mOrientation; // int
        v3 = 0;
        if (v2 != null) goto L_0056;
        v2 = new android.graphics.PointF();
        v4 = (float) v0;
        v2 = /* new android.graphics.PointF(v4, v3); */ android.graphics.PointF.<init>(v2, v4, v3);
        return v2;
        v2 = new android.graphics.PointF();
        v4 = (float) v0;
        v2 = /* new android.graphics.PointF(v3, v4); */ android.graphics.PointF.<init>(v2, v3, v4);
        return v2;
    }

    public void method_29952() {
        v1 = this;
        v2 = v7;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.computeScrollExtent -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.computeScrollExtent(v1, v2);
        v0 = result;
        return v0;
    }

    public void method_29953() {
        v1 = this;
        v2 = v7;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.computeScrollOffset -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.computeScrollOffset(v1, v2);
        v0 = result;
        return v0;
    }

    public void method_29954() {
        v1 = this;
        v2 = v7;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.computeScrollRange -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.computeScrollRange(v1, v2);
        v0 = result;
        return v0;
    }

     void method_29955() {
        v4 = this;
        v5 = v10;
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
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.isLayoutRTL -> boolean
        result = androidx.recyclerview.widget.LinearLayoutManager.isLayoutRTL(v4);
        v1 = result;
        if (v1 == null) goto L_0068;
        return v0;
        return v2;
        v1 = v4.mOrientation; // int
        if (v1 != v2) goto L_0074;
        return v0;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.isLayoutRTL -> boolean
        result = androidx.recyclerview.widget.LinearLayoutManager.isLayoutRTL(v4);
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

     void method_29956() {
        v1 = this;
        v0 = new androidx.recyclerview.widget.LinearLayoutManager$LayoutState();
        v0 = /* new androidx.recyclerview.widget.LinearLayoutManager$LayoutState(); */ androidx.recyclerview.widget.LinearLayoutManager$LayoutState.<init>(v0);
        return v0;
    }

     void method_29958() {
        v1 = this;
        v0 = v1.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        if (v0 != null) goto L_0018;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.createLayoutState -> androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        result = androidx.recyclerview.widget.LinearLayoutManager.createLayoutState(v1);
        v0 = result;
        v1.mLayoutState = v0; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        return;
    }

     void method_29959() {
        v7 = this;
        v8 = v16;
        v9 = v17;
        v10 = v18;
        v11 = v19;
        v0 = v9.mAvailable; // int
        v1 = v9.mScrollingOffset; // int
        v2 = -0.0f; // 0x80000000
        if (v1 == v2) goto L_0040;
        v1 = v9.mAvailable; // int
        if (v1 >= 0) goto L_003a;
        v1 = v9.mScrollingOffset; // int
        v3 = v9.mAvailable; // int
        v1 += v3;
        v9.mScrollingOffset = v1; // int
        androidx.recyclerview.widget.LinearLayoutManager.recycleByLayoutState(v7, v8, v9);
        v1 = v9.mAvailable; // int
        v3 = v9.mExtra; // int
        v1 += v3;
        v3 = v7.mLayoutChunkResult; // androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult
        v4 = v9.mInfinite; // boolean
        if (v4 != null) goto L_005a;
        if (v1 <= 0) goto L_0104;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager$LayoutState.hasMore -> boolean
        result = androidx.recyclerview.widget.LinearLayoutManager$LayoutState.hasMore(v9, v10);
        v4 = result;
        if (v4 == null) goto L_0104;
        androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult.resetInternal(v3);
        androidx.recyclerview.widget.LinearLayoutManager.layoutChunk(v7, v8, v10, v9, v3);
        v4 = v3.mFinished; // boolean
        if (v4 == null) goto L_007c;
        goto L_0104;
        v4 = v9.mOffset; // int
        v5 = v3.mConsumed; // int
        v6 = v9.mLayoutDirection; // int
        v5 = v5 * v6;
        v4 += v5;
        v9.mOffset = v4; // int
        v4 = v3.mIgnoreConsumed; // boolean
        if (v4 == null) goto L_00b2;
        v4 = v7.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v4 = v4.mScrapList; // java.util.List
        if (v4 != null) goto L_00b2;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.isPreLayout -> boolean
        result = androidx.recyclerview.widget.RecyclerView$State.isPreLayout(v10);
        v4 = result;
        if (v4 != null) goto L_00c6;
        v4 = v9.mAvailable; // int
        v5 = v3.mConsumed; // int
        v4 -= v5;
        v9.mAvailable = v4; // int
        v4 = v3.mConsumed; // int
        v1 -= v4;
        v4 = v9.mScrollingOffset; // int
        if (v4 == v2) goto L_00f8;
        v4 = v9.mScrollingOffset; // int
        v5 = v3.mConsumed; // int
        v4 += v5;
        v9.mScrollingOffset = v4; // int
        v4 = v9.mAvailable; // int
        if (v4 >= 0) goto L_00f2;
        v4 = v9.mScrollingOffset; // int
        v5 = v9.mAvailable; // int
        v4 += v5;
        v9.mScrollingOffset = v4; // int
        androidx.recyclerview.widget.LinearLayoutManager.recycleByLayoutState(v7, v8, v9);
        if (v11 == null) goto L_004e;
        v4 = v3.mFocusable; // boolean
        if (v4 == null) goto L_004e;
        v2 = v9.mAvailable; // int
        v2 = v0 - v2;
        return v2;
    }

    public void method_29960() {
        v3 = this;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v3);
        v0 = result;
        v1 = 0;
        v2 = 1;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.findOneVisibleChild -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findOneVisibleChild(v3, v1, v0, v2, v1);
        v0 = result;
        if (v0 != null) goto L_0020;
        v1 = -1;
        goto L_0028;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v3, v0);
        v1 = result;
        return v1;
    }

    public void method_29965() {
        v3 = this;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v3);
        v0 = result;
        v1 = 0;
        v2 = 1;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.findOneVisibleChild -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findOneVisibleChild(v3, v1, v0, v1, v2);
        v0 = result;
        if (v0 != null) goto L_0020;
        v1 = -1;
        goto L_0028;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v3, v0);
        v1 = result;
        return v1;
    }

    public void method_29966() {
        v4 = this;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v4);
        v0 = result;
        v1 = 1;
        v0 -= v1;
        v2 = -1;
        v3 = 0;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.findOneVisibleChild -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findOneVisibleChild(v4, v0, v2, v1, v3);
        v0 = result;
        if (v0 != null) goto L_0022;
        goto L_002a;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v4, v0);
        v2 = result;
        return v2;
    }

    public void method_29969() {
        v4 = this;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v4);
        v0 = result;
        v1 = 1;
        v0 -= v1;
        v2 = -1;
        v3 = 0;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.findOneVisibleChild -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findOneVisibleChild(v4, v0, v2, v3, v1);
        v0 = result;
        if (v0 != null) goto L_0022;
        goto L_002a;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v4, v0);
        v2 = result;
        return v2;
    }

     void method_29970() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        androidx.recyclerview.widget.LinearLayoutManager.ensureLayoutState(v5);
        if (v7 <= v6) goto L_001a;
        v0 = 1;
        goto L_0024;
        if (v7 >= v6) goto L_0022;
        v0 = -1;
        goto L_0024;
        v0 = 0;
        if (v0 != null) goto L_0032;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildAt(v5, v6);
        v1 = result;
        return v1;
        v1 = 0;
        v2 = 0;
        v3 = v5.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildAt(v5, v6);
        v4 = result;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v3, v4);
        v3 = result;
        v4 = v5.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v4);
        v4 = result;
        if (v3 >= v4) goto L_0064;
        v1 = 16644;
        v2 = 16388;
        goto L_006c;
        v1 = 4161;
        v2 = 4097;
        v3 = v5.mOrientation; // int
        if (v3 != null) goto L_0082;
        v3 = v5.mHorizontalBoundCheck; // androidx.recyclerview.widget.ViewBoundsCheck
        // virtual: androidx.recyclerview.widget.ViewBoundsCheck.findOneViewWithinBoundFlags -> android.view.View
        result = androidx.recyclerview.widget.ViewBoundsCheck.findOneViewWithinBoundFlags(v3, v6, v7, v1, v2);
        v3 = result;
        goto L_008e;
        v3 = v5.mVerticalBoundCheck; // androidx.recyclerview.widget.ViewBoundsCheck
        // virtual: androidx.recyclerview.widget.ViewBoundsCheck.findOneViewWithinBoundFlags -> android.view.View
        result = androidx.recyclerview.widget.ViewBoundsCheck.findOneViewWithinBoundFlags(v3, v6, v7, v1, v2);
        v3 = result;
        return v3;
    }

     void method_29971() {
        v3 = this;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        v7 = v15;
        androidx.recyclerview.widget.LinearLayoutManager.ensureLayoutState(v3);
        v0 = 0;
        v1 = 0;
        if (v6 == null) goto L_0028;
        v0 = 24579;
        goto L_002c;
        v0 = 320;
        if (v7 == null) goto L_0034;
        v1 = 320;
        v2 = v3.mOrientation; // int
        if (v2 != null) goto L_004a;
        v2 = v3.mHorizontalBoundCheck; // androidx.recyclerview.widget.ViewBoundsCheck
        // virtual: androidx.recyclerview.widget.ViewBoundsCheck.findOneViewWithinBoundFlags -> android.view.View
        result = androidx.recyclerview.widget.ViewBoundsCheck.findOneViewWithinBoundFlags(v2, v4, v5, v0, v1);
        v2 = result;
        goto L_0056;
        v2 = v3.mVerticalBoundCheck; // androidx.recyclerview.widget.ViewBoundsCheck
        // virtual: androidx.recyclerview.widget.ViewBoundsCheck.findOneViewWithinBoundFlags -> android.view.View
        result = androidx.recyclerview.widget.ViewBoundsCheck.findOneViewWithinBoundFlags(v2, v4, v5, v0, v1);
        v2 = result;
        return v2;
    }

     void method_29974() {
        v9 = this;
        v10 = v19;
        v11 = v20;
        v12 = v21;
        v13 = v22;
        v14 = v23;
        androidx.recyclerview.widget.LinearLayoutManager.ensureLayoutState(v9);
        v0 = 0;
        v1 = 0;
        v2 = v9.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v2);
        v2 = result;
        v3 = v9.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v3);
        v3 = result;
        if (v13 <= v12) goto L_0042;
        v4 = 1;
        goto L_0044;
        v4 = -1;
        v5 = v12;
        if (v5 == v13) goto L_00b0;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildAt(v9, v5);
        v6 = result;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v9, v6);
        v7 = result;
        if (v7 < 0) goto L_00ac;
        if (v7 >= v14) goto L_00ac;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v6);
        v8 = result;
        v8 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutParams.isItemRemoved -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutParams.isItemRemoved(v8);
        v8 = result;
        if (v8 == null) goto L_0082;
        if (v0 != null) goto L_00ac;
        v0 = v6;
        goto L_00ac;
        v8 = v9.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v8, v6);
        v8 = result;
        if (v8 >= v3) goto L_00a6;
        v8 = v9.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v8, v6);
        v8 = result;
        if (v8 >= v2) goto L_00a4;
        goto L_00a6;
        return v6;
        if (v1 != null) goto L_00ac;
        v1 = v6;
        v5 += v4;
        goto L_0046;
        if (v1 == null) goto L_00b8;
        v5 = v1;
        goto L_00ba;
        v5 = v0;
        return v5;
    }

    public void method_29977() {
        v5 = this;
        v6 = v11;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v5);
        v0 = result;
        if (v0 != null) goto L_0018;
        v1 = 0;
        return v1;
        v1 = 0;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildAt(v5, v1);
        v1 = result;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v5, v1);
        v1 = result;
        v2 = v6 - v1;
        if (v2 < 0) goto L_004c;
        if (v2 >= v0) goto L_004c;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildAt(v5, v2);
        v3 = result;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v5, v3);
        v4 = result;
        if (v4 != v6) goto L_004c;
        return v3;
        // super: androidx.recyclerview.widget.RecyclerView$LayoutManager.findViewByPosition -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.findViewByPosition(v5, v6);
        v3 = result;
        return v3;
    }

    public void method_29980() {
        v2 = this;
        v0 = new androidx.recyclerview.widget.RecyclerView$LayoutParams();
        v1 = -2;
        v0 = /* new androidx.recyclerview.widget.RecyclerView$LayoutParams(v1, v1); */ androidx.recyclerview.widget.RecyclerView$LayoutParams.<init>(v0, v1, v1);
        return v0;
    }

    protected void method_29985() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.hasTargetScrollPosition -> boolean
        result = androidx.recyclerview.widget.RecyclerView$State.hasTargetScrollPosition(v2);
        v0 = result;
        if (v0 == null) goto L_0022;
        v0 = v1.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTotalSpace -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTotalSpace(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_29988() {
        v1 = this;
        v0 = v1.mInitialPrefetchItemCount; // int
        return v0;
    }

    public void method_29990() {
        v1 = this;
        v0 = v1.mOrientation; // int
        return v0;
    }

    public void method_29996() {
        v1 = this;
        v0 = v1.mRecycleChildrenOnDetach; // boolean
        return v0;
    }

    public void method_29997() {
        v1 = this;
        v0 = v1.mReverseLayout; // boolean
        return v0;
    }

    public void method_29998() {
        v1 = this;
        v0 = v1.mStackFromEnd; // boolean
        return v0;
    }

    public void method_30002() {
        v1 = this;
        v0 = 1;
        return v0;
    }

    protected void method_30003() {
        v2 = this;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getLayoutDirection -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getLayoutDirection(v2);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_0014;
        goto L_0016;
        v1 = 0;
        return v1;
    }

    public void method_30004() {
        v1 = this;
        v0 = v1.mSmoothScrollbarEnabled; // boolean
        return v0;
    }

     void method_30005() {
        v17 = this;
        v18 = v26;
        v19 = v27;
        v20 = v28;
        v21 = v29;
        v6 = v17;
        v7 = v20;
        v8 = v21;
        v9 = v18;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager$LayoutState.next -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager$LayoutState.next(v7, v9);
        v10 = result;
        v11 = 1;
        if (v10 != null) goto L_0038;
        v8.mFinished = v11; // boolean
        return;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v10);
        v0 = result;
        v12 = v0;
        v12 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        v0 = v7.mScrapList; // java.util.List
        v1 = -1;
        v2 = 0;
        if (v0 != null) goto L_0078;
        v0 = v6.mShouldReverseLayout; // boolean
        v3 = v7.mLayoutDirection; // int
        if (v3 != v1) goto L_0062;
        v3 = 1;
        goto L_0064;
        v3 = 0;
        if (v0 != v3) goto L_0070;
        androidx.recyclerview.widget.LinearLayoutManager.addView(v6, v10);
        goto L_009c;
        androidx.recyclerview.widget.LinearLayoutManager.addView(v6, v10, v2);
        goto L_009c;
        v0 = v6.mShouldReverseLayout; // boolean
        v3 = v7.mLayoutDirection; // int
        if (v3 != v1) goto L_0088;
        v3 = 1;
        goto L_008a;
        v3 = 0;
        if (v0 != v3) goto L_0096;
        androidx.recyclerview.widget.LinearLayoutManager.addDisappearingView(v6, v10);
        goto L_009c;
        androidx.recyclerview.widget.LinearLayoutManager.addDisappearingView(v6, v10, v2);
        androidx.recyclerview.widget.LinearLayoutManager.measureChildWithMargins(v6, v10, v2, v2);
        v0 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement(v0, v10);
        v0 = result;
        v8.mConsumed = v0; // int
        v0 = v6.mOrientation; // int
        if (v0 != v11) goto L_013c;
        result = androidx.recyclerview.widget.LinearLayoutManager.isLayoutRTL(v17); // boolean
        v0 = result;
        if (v0 == null) goto L_00ea;
        result = androidx.recyclerview.widget.LinearLayoutManager.getWidth(v17); // int
        v0 = result;
        result = androidx.recyclerview.widget.LinearLayoutManager.getPaddingRight(v17); // int
        v2 = result;
        v0 -= v2;
        v2 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurementInOther -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurementInOther(v2, v10);
        v2 = result;
        v2 = v0 - v2;
        goto L_0100;
        result = androidx.recyclerview.widget.LinearLayoutManager.getPaddingLeft(v17); // int
        v2 = result;
        v0 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurementInOther -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurementInOther(v0, v10);
        v0 = result;
        v0 += v2;
        v3 = v7.mLayoutDirection; // int
        if (v3 != v1) goto L_0122;
        v1 = v7.mOffset; // int
        v3 = v7.mOffset; // int
        v4 = v8.mConsumed; // int
        v3 -= v4;
        v13 = v0;
        v14 = v1;
        v15 = v2;
        v16 = v3;
        goto L_018c;
        v3 = v7.mOffset; // int
        v1 = v7.mOffset; // int
        v4 = v8.mConsumed; // int
        v1 += v4;
        v13 = v0;
        v14 = v1;
        v15 = v2;
        v16 = v3;
        goto L_018c;
        result = androidx.recyclerview.widget.LinearLayoutManager.getPaddingTop(v17); // int
        v3 = result;
        v0 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurementInOther -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurementInOther(v0, v10);
        v0 = result;
        v0 += v3;
        v2 = v7.mLayoutDirection; // int
        if (v2 != v1) goto L_0174;
        v1 = v7.mOffset; // int
        v2 = v7.mOffset; // int
        v4 = v8.mConsumed; // int
        v2 -= v4;
        v14 = v0;
        v13 = v1;
        v15 = v2;
        v16 = v3;
        goto L_018c;
        v2 = v7.mOffset; // int
        v1 = v7.mOffset; // int
        v4 = v8.mConsumed; // int
        v1 += v4;
        v14 = v0;
        v13 = v1;
        v15 = v2;
        v16 = v3;
        v0 = v17;
        v1 = v10;
        v2 = v15;
        v3 = v16;
        v4 = v13;
        v5 = v14;
        androidx.recyclerview.widget.LinearLayoutManager.layoutDecoratedWithMargins(v0, v1, v2, v3, v4, v5);
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutParams.isItemRemoved -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutParams.isItemRemoved(v12);
        v0 = result;
        if (v0 != null) goto L_01ba;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutParams.isItemChanged -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutParams.isItemChanged(v12);
        v0 = result;
        if (v0 == null) goto L_01be;
        v8.mIgnoreConsumed = v11; // boolean
        // virtual: android.view.View.hasFocusable -> boolean
        result = android.view.View.hasFocusable(v10);
        v0 = result;
        v8.mFocusable = v0; // boolean
        return;
    }

     void method_30010() {
        v0 = this;
        v1 = v9;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        return;
    }

    public void method_30011() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.onDetachedFromWindow(v1, v2, v3);
        v0 = v1.mRecycleChildrenOnDetach; // boolean
        if (v0 == null) goto L_0026;
        androidx.recyclerview.widget.LinearLayoutManager.removeAndRecycleAllViews(v1, v3);
        androidx.recyclerview.widget.RecyclerView$Recycler.clear(v3);
        return;
    }

    public void method_30012() {
        v6 = this;
        v7 = v15;
        v8 = v16;
        v9 = v17;
        v10 = v18;
        androidx.recyclerview.widget.LinearLayoutManager.resolveShouldLayoutReverse(v6);
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v6);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_002a;
        return v1;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.convertFocusDirectionToLayoutDirection -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.convertFocusDirectionToLayoutDirection(v6, v8);
        v0 = result;
        v2 = -0.0f; // 0x80000000
        if (v0 != v2) goto L_003c;
        return v1;
        androidx.recyclerview.widget.LinearLayoutManager.ensureLayoutState(v6);
        androidx.recyclerview.widget.LinearLayoutManager.ensureLayoutState(v6);
        v3 = 1051372203;
        v4 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTotalSpace -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTotalSpace(v4);
        v4 = result;
        v4 = (float) v4;
        v4 = v4 * v3;
        v3 = (int) v4;
        v4 = 0;
        androidx.recyclerview.widget.LinearLayoutManager.updateLayoutState(v6, v0, v3, v4, v10);
        v5 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v5.mScrollingOffset = v2; // int
        v2 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v2.mRecycle = v4; // boolean
        v2 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v4 = 1;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.fill -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.fill(v6, v9, v2, v10, v4);
        v2 = -1;
        if (v0 != v2) goto L_0096;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.findPartiallyOrCompletelyInvisibleChildClosestToStart -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findPartiallyOrCompletelyInvisibleChildClosestToStart(v6, v9, v10);
        v4 = result;
        goto L_009e;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.findPartiallyOrCompletelyInvisibleChildClosestToEnd -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findPartiallyOrCompletelyInvisibleChildClosestToEnd(v6, v9, v10);
        v4 = result;
        if (v0 != v2) goto L_00ac;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.getChildClosestToStart -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildClosestToStart(v6);
        v2 = result;
        goto L_00b4;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.getChildClosestToEnd -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildClosestToEnd(v6);
        v2 = result;
        // virtual: android.view.View.hasFocusable -> boolean
        result = android.view.View.hasFocusable(v2);
        v5 = result;
        if (v5 == null) goto L_00c8;
        if (v4 != null) goto L_00c6;
        return v1;
        return v2;
        return v4;
    }

    public void method_30013() {
        v1 = this;
        v2 = v7;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.onInitializeAccessibilityEvent(v1, v2);
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v1);
        v0 = result;
        if (v0 <= 0) goto L_0036;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.findFirstVisibleItemPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.findFirstVisibleItemPosition(v1);
        v0 = result;
        android.view.accessibility.AccessibilityEvent.setFromIndex(v2, v0);
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.findLastVisibleItemPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.findLastVisibleItemPosition(v1);
        v0 = result;
        android.view.accessibility.AccessibilityEvent.setToIndex(v2, v0);
        return;
    }

    public void method_30015() {
        v12 = this;
        v13 = v19;
        v14 = v20;
        v0 = v12.mPendingSavedState; // androidx.recyclerview.widget.LinearLayoutManager$SavedState
        v1 = -1;
        if (v0 != null) goto L_001e;
        v0 = v12.mPendingScrollPosition; // int
        if (v0 == v1) goto L_0032;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v14);
        v0 = result;
        if (v0 != null) goto L_0032;
        androidx.recyclerview.widget.LinearLayoutManager.removeAndRecycleAllViews(v12, v13);
        return;
        v0 = v12.mPendingSavedState; // androidx.recyclerview.widget.LinearLayoutManager$SavedState
        if (v0 == null) goto L_0052;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager$SavedState.hasValidAnchor -> boolean
        result = androidx.recyclerview.widget.LinearLayoutManager$SavedState.hasValidAnchor(v0);
        v0 = result;
        if (v0 == null) goto L_0052;
        v0 = v12.mPendingSavedState; // androidx.recyclerview.widget.LinearLayoutManager$SavedState
        v0 = v0.mAnchorPosition; // int
        v12.mPendingScrollPosition = v0; // int
        androidx.recyclerview.widget.LinearLayoutManager.ensureLayoutState(v12);
        v0 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v2 = 0;
        v0.mRecycle = v2; // boolean
        androidx.recyclerview.widget.LinearLayoutManager.resolveShouldLayoutReverse(v12);
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getFocusedChild -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getFocusedChild(v12);
        v0 = result;
        v3 = v12.mAnchorInfo; // androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo
        v3 = v3.mValid; // boolean
        v4 = 1;
        if (v3 == null) goto L_00e0;
        v3 = v12.mPendingScrollPosition; // int
        if (v3 != v1) goto L_00e0;
        v3 = v12.mPendingSavedState; // androidx.recyclerview.widget.LinearLayoutManager$SavedState
        if (v3 == null) goto L_0090;
        goto L_00e0;
        if (v0 == null) goto L_010e;
        v3 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v3, v0);
        v3 = result;
        v5 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v5);
        v5 = result;
        if (v3 >= v5) goto L_00cc;
        v3 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v3, v0);
        v3 = result;
        v5 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v5);
        v5 = result;
        if (v3 > v5) goto L_010e;
        v3 = v12.mAnchorInfo; // androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v12, v0);
        v5 = result;
        androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo.assignFromViewAndKeepVisibleRect(v3, v0, v5);
        goto L_010e;
        v3 = v12.mAnchorInfo; // androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo
        androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo.reset(v3);
        v3 = v12.mAnchorInfo; // androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo
        v5 = v12.mShouldReverseLayout; // boolean
        v6 = v12.mStackFromEnd; // boolean
        v5 ^= v6;
        v3.mLayoutFromEnd = v5; // boolean
        v3 = v12.mAnchorInfo; // androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo
        androidx.recyclerview.widget.LinearLayoutManager.updateAnchorInfoForLayout(v12, v13, v14, v3);
        v3 = v12.mAnchorInfo; // androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo
        v3.mValid = v4; // boolean
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getExtraLayoutSpace -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getExtraLayoutSpace(v12, v14);
        v3 = result;
        v5 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v5 = v5.mLastScrollDelta; // int
        if (v5 < 0) goto L_0128;
        v5 = v3;
        v6 = 0;
        goto L_012c;
        v6 = v3;
        v5 = 0;
        v7 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v7);
        v7 = result;
        v6 += v7;
        v7 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndPadding(v7);
        v7 = result;
        v5 += v7;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.isPreLayout -> boolean
        result = androidx.recyclerview.widget.RecyclerView$State.isPreLayout(v14);
        v7 = result;
        if (v7 == null) goto L_01ca;
        v7 = v12.mPendingScrollPosition; // int
        if (v7 == v1) goto L_01ca;
        v8 = v12.mPendingScrollPositionOffset; // int
        v9 = -0.0f; // 0x80000000
        if (v8 == v9) goto L_01ca;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.findViewByPosition -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.findViewByPosition(v12, v7);
        v7 = result;
        if (v7 == null) goto L_01ca;
        v8 = v12.mShouldReverseLayout; // boolean
        if (v8 == null) goto L_01a0;
        v8 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v8);
        v8 = result;
        v9 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v9, v7);
        v9 = result;
        v8 -= v9;
        v9 = v12.mPendingScrollPositionOffset; // int
        v9 = v8 - v9;
        goto L_01c0;
        v8 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v8, v7);
        v8 = result;
        v9 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v9);
        v9 = result;
        v8 -= v9;
        v9 = v12.mPendingScrollPositionOffset; // int
        v9 -= v8;
        if (v9 <= 0) goto L_01c8;
        v6 += v9;
        goto L_01ca;
        v5 -= v9;
        v7 = v12.mAnchorInfo; // androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo
        v7 = v7.mLayoutFromEnd; // boolean
        if (v7 == null) goto L_01e2;
        v7 = v12.mShouldReverseLayout; // boolean
        if (v7 == null) goto L_01e0;
        v1 = 1;
        goto L_01ee;
        v7 = v12.mShouldReverseLayout; // boolean
        if (v7 == null) goto L_01ec;
        goto L_01ee;
        v1 = 1;
        v7 = v12.mAnchorInfo; // androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo
        androidx.recyclerview.widget.LinearLayoutManager.onAnchorReady(v12, v13, v14, v7, v1);
        androidx.recyclerview.widget.LinearLayoutManager.detachAndScrapAttachedViews(v12, v13);
        v7 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.resolveIsInfinite -> boolean
        result = androidx.recyclerview.widget.LinearLayoutManager.resolveIsInfinite(v12);
        v8 = result;
        v7.mInfinite = v8; // boolean
        v7 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        // virtual: androidx.recyclerview.widget.RecyclerView$State.isPreLayout -> boolean
        result = androidx.recyclerview.widget.RecyclerView$State.isPreLayout(v14);
        v8 = result;
        v7.mIsPreLayout = v8; // boolean
        v7 = v12.mAnchorInfo; // androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo
        v7 = v7.mLayoutFromEnd; // boolean
        if (v7 == null) goto L_02dc;
        v7 = v12.mAnchorInfo; // androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo
        androidx.recyclerview.widget.LinearLayoutManager.updateLayoutStateToFillStart(v12, v7);
        v7 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v7.mExtra = v6; // int
        v7 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.fill -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.fill(v12, v13, v7, v14, v2);
        v7 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v7 = v7.mOffset; // int
        v8 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v8 = v8.mCurrentPosition; // int
        v9 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v9 = v9.mAvailable; // int
        if (v9 <= 0) goto L_026c;
        v9 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v9 = v9.mAvailable; // int
        v5 += v9;
        v9 = v12.mAnchorInfo; // androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo
        androidx.recyclerview.widget.LinearLayoutManager.updateLayoutStateToFillEnd(v12, v9);
        v9 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v9.mExtra = v5; // int
        v9 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v10 = v9.mCurrentPosition; // int
        v11 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v11 = v11.mItemDirection; // int
        v10 += v11;
        v9.mCurrentPosition = v10; // int
        v9 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.fill -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.fill(v12, v13, v9, v14, v2);
        v9 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v9 = v9.mOffset; // int
        v10 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v10 = v10.mAvailable; // int
        if (v10 <= 0) goto L_02da;
        v10 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v6 = v10.mAvailable; // int
        androidx.recyclerview.widget.LinearLayoutManager.updateLayoutStateToFillStart(v12, v8, v7);
        v10 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v10.mExtra = v6; // int
        v10 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.fill -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.fill(v12, v13, v10, v14, v2);
        v10 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v7 = v10.mOffset; // int
        goto L_0392;
        v7 = v12.mAnchorInfo; // androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo
        androidx.recyclerview.widget.LinearLayoutManager.updateLayoutStateToFillEnd(v12, v7);
        v7 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v7.mExtra = v5; // int
        v7 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.fill -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.fill(v12, v13, v7, v14, v2);
        v7 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v9 = v7.mOffset; // int
        v7 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v7 = v7.mCurrentPosition; // int
        v8 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v8 = v8.mAvailable; // int
        if (v8 <= 0) goto L_031e;
        v8 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v8 = v8.mAvailable; // int
        v6 += v8;
        v8 = v12.mAnchorInfo; // androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo
        androidx.recyclerview.widget.LinearLayoutManager.updateLayoutStateToFillStart(v12, v8);
        v8 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v8.mExtra = v6; // int
        v8 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v10 = v8.mCurrentPosition; // int
        v11 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v11 = v11.mItemDirection; // int
        v10 += v11;
        v8.mCurrentPosition = v10; // int
        v8 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.fill -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.fill(v12, v13, v8, v14, v2);
        v8 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v8 = v8.mOffset; // int
        v10 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v10 = v10.mAvailable; // int
        if (v10 <= 0) goto L_0390;
        v10 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v5 = v10.mAvailable; // int
        androidx.recyclerview.widget.LinearLayoutManager.updateLayoutStateToFillEnd(v12, v7, v9);
        v10 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v10.mExtra = v5; // int
        v10 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.fill -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.fill(v12, v13, v10, v14, v2);
        v10 = v12.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v9 = v10.mOffset; // int
        v7 = v8;
        goto L_0392;
        v7 = v8;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v12);
        v8 = result;
        if (v8 <= 0) goto L_03de;
        v8 = v12.mShouldReverseLayout; // boolean
        v10 = v12.mStackFromEnd; // boolean
        v8 ^= v10;
        if (v8 == null) goto L_03c6;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.fixLayoutEndGap -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.fixLayoutEndGap(v12, v9, v13, v14, v4);
        v4 = result;
        v7 += v4;
        v9 += v4;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.fixLayoutStartGap -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.fixLayoutStartGap(v12, v7, v13, v14, v2);
        v2 = result;
        v7 += v2;
        v9 += v2;
        goto L_03de;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.fixLayoutStartGap -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.fixLayoutStartGap(v12, v7, v13, v14, v4);
        v4 = result;
        v7 += v4;
        v9 += v4;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.fixLayoutEndGap -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.fixLayoutEndGap(v12, v9, v13, v14, v2);
        v2 = result;
        v7 += v2;
        v9 += v2;
        androidx.recyclerview.widget.LinearLayoutManager.layoutForPredictiveAnimations(v12, v13, v14, v7, v9);
        // virtual: androidx.recyclerview.widget.RecyclerView$State.isPreLayout -> boolean
        result = androidx.recyclerview.widget.RecyclerView$State.isPreLayout(v14);
        v2 = result;
        if (v2 != null) goto L_03fc;
        v2 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        androidx.recyclerview.widget.OrientationHelper.onLayoutComplete(v2);
        goto L_0406;
        v2 = v12.mAnchorInfo; // androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo
        androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo.reset(v2);
        v2 = v12.mStackFromEnd; // boolean
        v12.mLastStackFromEnd = v2; // boolean
        return;
    }

    public void method_30016() {
        v1 = this;
        v2 = v7;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.onLayoutCompleted(v1, v2);
        v0 = 0;
        v1.mPendingSavedState = v0; // androidx.recyclerview.widget.LinearLayoutManager$SavedState
        v0 = -1;
        v1.mPendingScrollPosition = v0; // int
        v0 = -0.0f; // 0x80000000
        v1.mPendingScrollPositionOffset = v0; // int
        v0 = v1.mAnchorInfo; // androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo
        androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo.reset(v0);
        return;
    }

    public void method_30017() {
        v1 = this;
        v2 = v7;
        v0 = (v2 instanceof androidx.recyclerview.widget.LinearLayoutManager$SavedState) ? 1 : 0;
        if (v0 == null) goto L_0020;
        v0 = v2;
        v0 = (androidx.recyclerview.widget.LinearLayoutManager$SavedState) v0;
        v1.mPendingSavedState = v0; // androidx.recyclerview.widget.LinearLayoutManager$SavedState
        androidx.recyclerview.widget.LinearLayoutManager.requestLayout(v1);
        return;
    }

    public void method_30018() {
        v5 = this;
        v0 = v5.mPendingSavedState; // androidx.recyclerview.widget.LinearLayoutManager$SavedState
        if (v0 == null) goto L_001c;
        v0 = new androidx.recyclerview.widget.LinearLayoutManager$SavedState();
        v1 = v5.mPendingSavedState; // androidx.recyclerview.widget.LinearLayoutManager$SavedState
        v0 = /* new androidx.recyclerview.widget.LinearLayoutManager$SavedState(v1); */ androidx.recyclerview.widget.LinearLayoutManager$SavedState.<init>(v0, v1);
        return v0;
        v0 = new androidx.recyclerview.widget.LinearLayoutManager$SavedState();
        v0 = /* new androidx.recyclerview.widget.LinearLayoutManager$SavedState(); */ androidx.recyclerview.widget.LinearLayoutManager$SavedState.<init>(v0);
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v5);
        v1 = result;
        if (v1 <= 0) goto L_00b2;
        androidx.recyclerview.widget.LinearLayoutManager.ensureLayoutState(v5);
        v1 = v5.mLastStackFromEnd; // boolean
        v2 = v5.mShouldReverseLayout; // boolean
        v1 ^= v2;
        v0.mAnchorLayoutFromEnd = v1; // boolean
        if (v1 == null) goto L_007e;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.getChildClosestToEnd -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildClosestToEnd(v5);
        v2 = result;
        v3 = v5.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v3);
        v3 = result;
        v4 = v5.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v4, v2);
        v4 = result;
        v3 -= v4;
        v0.mAnchorOffset = v3; // int
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v5, v2);
        v3 = result;
        v0.mAnchorPosition = v3; // int
        goto L_00b0;
        // direct: androidx.recyclerview.widget.LinearLayoutManager.getChildClosestToStart -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildClosestToStart(v5);
        v2 = result;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v5, v2);
        v3 = result;
        v0.mAnchorPosition = v3; // int
        v3 = v5.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v3, v2);
        v3 = result;
        v4 = v5.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v4);
        v4 = result;
        v3 -= v4;
        v0.mAnchorOffset = v3; // int
        goto L_00b8;
        androidx.recyclerview.widget.LinearLayoutManager$SavedState.invalidateAnchor(v0);
        return v0;
    }

    public void method_30019() {
        v6 = this;
        v7 = v15;
        v8 = v16;
        v9 = v17;
        v10 = v18;
        v0 = "Cannot drop a view during a scroll or layout calculation";
        androidx.recyclerview.widget.LinearLayoutManager.assertNotInLayoutOrScroll(v6, v0);
        androidx.recyclerview.widget.LinearLayoutManager.ensureLayoutState(v6);
        androidx.recyclerview.widget.LinearLayoutManager.resolveShouldLayoutReverse(v6);
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v6, v7);
        v0 = result;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v6, v8);
        v1 = result;
        v2 = 1;
        v3 = -1;
        if (v0 >= v1) goto L_0048;
        v4 = 1;
        goto L_004a;
        v4 = -1;
        v5 = v6.mShouldReverseLayout; // boolean
        if (v5 == null) goto L_00a8;
        if (v4 != v2) goto L_0086;
        v2 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v2);
        v2 = result;
        v3 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v3, v8);
        v3 = result;
        v5 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement(v5, v7);
        v5 = result;
        v3 += v5;
        v2 -= v3;
        androidx.recyclerview.widget.LinearLayoutManager.scrollToPositionWithOffset(v6, v1, v2);
        goto L_00e0;
        v2 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v2);
        v2 = result;
        v3 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v3, v8);
        v3 = result;
        v2 -= v3;
        androidx.recyclerview.widget.LinearLayoutManager.scrollToPositionWithOffset(v6, v1, v2);
        goto L_00e0;
        if (v4 != v3) goto L_00c0;
        v2 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v2, v8);
        v2 = result;
        androidx.recyclerview.widget.LinearLayoutManager.scrollToPositionWithOffset(v6, v1, v2);
        goto L_00e0;
        v2 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v2, v8);
        v2 = result;
        v3 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement(v3, v7);
        v3 = result;
        v2 -= v3;
        androidx.recyclerview.widget.LinearLayoutManager.scrollToPositionWithOffset(v6, v1, v2);
        return;
    }

     void method_30027() {
        v1 = this;
        v0 = v1.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getMode -> int
        result = androidx.recyclerview.widget.OrientationHelper.getMode(v0);
        v0 = result;
        if (v0 != null) goto L_0028;
        v0 = v1.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEnd(v0);
        v0 = result;
        if (v0 != null) goto L_0028;
        v0 = 1;
        goto L_002a;
        v0 = 0;
        return v0;
    }

     void method_30029() {
        v6 = this;
        v7 = v14;
        v8 = v15;
        v9 = v16;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v6);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_008a;
        if (v7 != null) goto L_0024;
        goto L_008a;
        v0 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v2 = 1;
        v0.mRecycle = v2; // boolean
        androidx.recyclerview.widget.LinearLayoutManager.ensureLayoutState(v6);
        if (v7 <= 0) goto L_003c;
        v0 = 1;
        goto L_003e;
        v0 = -1;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v7);
        v3 = result;
        androidx.recyclerview.widget.LinearLayoutManager.updateLayoutState(v6, v0, v3, v2, v9);
        v2 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v2 = v2.mScrollingOffset; // int
        v4 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.fill -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.fill(v6, v8, v4, v9, v1);
        v4 = result;
        v2 += v4;
        if (v2 >= 0) goto L_0068;
        return v1;
        if (v3 <= v2) goto L_0072;
        v1 = v0 * v2;
        goto L_0074;
        v1 = v7;
        v4 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        v5 = -v1;
        androidx.recyclerview.widget.OrientationHelper.offsetChildren(v4, v5);
        v4 = v6.mLayoutState; // androidx.recyclerview.widget.LinearLayoutManager$LayoutState
        v4.mLastScrollDelta = v1; // int
        return v1;
        return v1;
    }

    public void method_30030() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = v2.mOrientation; // int
        v1 = 1;
        if (v0 != v1) goto L_001e;
        v0 = 0;
        return v0;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.scrollBy -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.scrollBy(v2, v3, v4, v5);
        v0 = result;
        return v0;
    }

    public void method_30031() {
        v1 = this;
        v2 = v7;
        v1.mPendingScrollPosition = v2; // int
        v0 = -0.0f; // 0x80000000
        v1.mPendingScrollPositionOffset = v0; // int
        v0 = v1.mPendingSavedState; // androidx.recyclerview.widget.LinearLayoutManager$SavedState
        if (v0 == null) goto L_0022;
        androidx.recyclerview.widget.LinearLayoutManager$SavedState.invalidateAnchor(v0);
        androidx.recyclerview.widget.LinearLayoutManager.requestLayout(v1);
        return;
    }

    public void method_30032() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v1.mPendingScrollPosition = v2; // int
        v1.mPendingScrollPositionOffset = v3; // int
        v0 = v1.mPendingSavedState; // androidx.recyclerview.widget.LinearLayoutManager$SavedState
        if (v0 == null) goto L_0022;
        androidx.recyclerview.widget.LinearLayoutManager$SavedState.invalidateAnchor(v0);
        androidx.recyclerview.widget.LinearLayoutManager.requestLayout(v1);
        return;
    }

    public void method_30033() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.mOrientation; // int
        if (v0 != null) goto L_001c;
        v0 = 0;
        return v0;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.scrollBy -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.scrollBy(v1, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public void method_30034() {
        v0 = this;
        v1 = v6;
        v0.mInitialPrefetchItemCount = v1; // int
        return;
    }

    public void method_30036() {
        v3 = this;
        v4 = v9;
        if (v4 == null) goto L_0044;
        v0 = 1;
        if (v4 != v0) goto L_0014;
        goto L_0044;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "invalid orientation:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = 0;
        androidx.recyclerview.widget.LinearLayoutManager.assertNotInLayoutOrScroll(v3, v0);
        v0 = v3.mOrientation; // int
        if (v4 != v0) goto L_005c;
        v0 = v3.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        if (v0 != null) goto L_007c;
        // static: androidx.recyclerview.widget.OrientationHelper.createOrientationHelper -> androidx.recyclerview.widget.OrientationHelper
        result = androidx.recyclerview.widget.OrientationHelper.createOrientationHelper(v3, v4);
        v0 = result;
        v3.mOrientationHelper = v0; // androidx.recyclerview.widget.OrientationHelper
        v1 = v3.mAnchorInfo; // androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo
        v1.mOrientationHelper = v0; // androidx.recyclerview.widget.OrientationHelper
        v3.mOrientation = v4; // int
        androidx.recyclerview.widget.LinearLayoutManager.requestLayout(v3);
        return;
    }

    public void method_30037() {
        v0 = this;
        v1 = v6;
        v0.mRecycleChildrenOnDetach = v1; // boolean
        return;
    }

    public void method_30038() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        androidx.recyclerview.widget.LinearLayoutManager.assertNotInLayoutOrScroll(v1, v0);
        v0 = v1.mReverseLayout; // boolean
        if (v2 != v0) goto L_001a;
        return;
        v1.mReverseLayout = v2; // boolean
        androidx.recyclerview.widget.LinearLayoutManager.requestLayout(v1);
        return;
    }

    public void method_30039() {
        v0 = this;
        v1 = v6;
        v0.mSmoothScrollbarEnabled = v1; // boolean
        return;
    }

    public void method_30040() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        androidx.recyclerview.widget.LinearLayoutManager.assertNotInLayoutOrScroll(v1, v0);
        v0 = v1.mStackFromEnd; // boolean
        if (v0 != v2) goto L_001a;
        return;
        v1.mStackFromEnd = v2; // boolean
        androidx.recyclerview.widget.LinearLayoutManager.requestLayout(v1);
        return;
    }

     void method_30041() {
        v2 = this;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getHeightMode -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getHeightMode(v2);
        v0 = result;
        v1 = 2.0f; // 0x40000000
        if (v0 == v1) goto L_0030;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getWidthMode -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getWidthMode(v2);
        v0 = result;
        if (v0 == v1) goto L_0030;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.hasFlexibleChildInBothOrientations -> boolean
        result = androidx.recyclerview.widget.LinearLayoutManager.hasFlexibleChildInBothOrientations(v2);
        v0 = result;
        if (v0 == null) goto L_0030;
        v0 = 1;
        goto L_0032;
        v0 = 0;
        return v0;
    }

    public void method_30042() {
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
        androidx.recyclerview.widget.LinearLayoutManager.startSmoothScroll(v2, v0);
        return;
    }

    public void method_30044() {
        v2 = this;
        v0 = v2.mPendingSavedState; // androidx.recyclerview.widget.LinearLayoutManager$SavedState
        if (v0 != null) goto L_001c;
        v0 = v2.mLastStackFromEnd; // boolean
        v1 = v2.mStackFromEnd; // boolean
        if (v0 != v1) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

     void method_30053() {
        v11 = this;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "validating child count ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v11);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "LinearLayoutManager";
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v1, v0);
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v11);
        v0 = result;
        v1 = 1;
        if (v0 >= v1) goto L_004c;
        return;
        v0 = 0;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildAt(v11, v0);
        v2 = result;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v11, v2);
        v2 = result;
        v3 = v11.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildAt(v11, v0);
        v4 = result;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v3, v4);
        v3 = result;
        v4 = v11.mShouldReverseLayout; // boolean
        v5 = "detected invalid location";
        v6 = "detected invalid position. loc invalid? ";
        if (v4 == null) goto L_010a;
        v4 = 1;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v11);
        v7 = result;
        if (v4 >= v7) goto L_0108;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildAt(v11, v4);
        v7 = result;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v11, v7);
        v8 = result;
        v9 = v11.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v9, v7);
        v9 = result;
        if (v8 >= v2) goto L_00ec;
        androidx.recyclerview.widget.LinearLayoutManager.logChildren(v11);
        v5 = new java.lang.RuntimeException();
        v10 = new java.lang.StringBuilder();
        v10 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v10);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v6);
        if (v9 >= v3) goto L_00d4;
        goto L_00d6;
        v1 = 0;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v10);
        v0 = result;
        v5 = /* new java.lang.RuntimeException(v0); */ java.lang.RuntimeException.<init>(v5, v0);
        throw v5;
        if (v9 > v3) goto L_00f6;
        v4 = v4 + 1;
        goto L_0088;
        androidx.recyclerview.widget.LinearLayoutManager.logChildren(v11);
        v0 = new java.lang.RuntimeException();
        v0 = /* new java.lang.RuntimeException(v5); */ java.lang.RuntimeException.<init>(v0, v5);
        throw v0;
        goto L_018c;
        v4 = 1;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildCount(v11);
        v7 = result;
        if (v4 >= v7) goto L_018c;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager.getChildAt(v11, v4);
        v7 = result;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.getPosition(v11, v7);
        v8 = result;
        v9 = v11.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v9, v7);
        v9 = result;
        if (v8 >= v2) goto L_0170;
        androidx.recyclerview.widget.LinearLayoutManager.logChildren(v11);
        v5 = new java.lang.RuntimeException();
        v10 = new java.lang.StringBuilder();
        v10 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v10);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v6);
        if (v9 >= v3) goto L_0158;
        goto L_015a;
        v1 = 0;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v10, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v10);
        v0 = result;
        v5 = /* new java.lang.RuntimeException(v0); */ java.lang.RuntimeException.<init>(v5, v0);
        throw v5;
        if (v9 < v3) goto L_017a;
        v4 = v4 + 1;
        goto L_010c;
        androidx.recyclerview.widget.LinearLayoutManager.logChildren(v11);
        v0 = new java.lang.RuntimeException();
        v0 = /* new java.lang.RuntimeException(v5); */ java.lang.RuntimeException.<init>(v0, v5);
        throw v0;
        return;
    }

}

// --- Inner/Anonymous class: LinearLayoutManager$AnchorInfo ---
// Decompiled from: Landroidx/recyclerview/widget/LinearLayoutManager$AnchorInfo;
 class LinearLayoutManager$AnchorInfo {


    // --- Instance Fields ---
     int mCoordinate;
     boolean mLayoutFromEnd;
     androidx.recyclerview.widget.OrientationHelper mOrientationHelper;
     int mPosition;
     boolean mValid;

     void AnchorInfo() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo.reset(v0);
        return;
    }

     void method_29749() {
        v1 = this;
        v0 = v1.mLayoutFromEnd; // boolean
        if (v0 == null) goto L_001a;
        v0 = v1.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v0);
        v0 = result;
        goto L_0026;
        v0 = v1.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v0);
        v0 = result;
        v1.mCoordinate = v0; // int
        return;
    }

    public void method_29750() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mLayoutFromEnd; // boolean
        if (v0 == null) goto L_0034;
        v0 = v2.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v0, v3);
        v0 = result;
        v1 = v2.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTotalSpaceChange -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTotalSpaceChange(v1);
        v1 = result;
        v0 += v1;
        v2.mCoordinate = v0; // int
        goto L_0044;
        v0 = v2.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v0, v3);
        v0 = result;
        v2.mCoordinate = v0; // int
        v2.mPosition = v4; // int
        return;
    }

    public void method_29751() {
        v12 = this;
        v13 = v19;
        v14 = v20;
        v0 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTotalSpaceChange -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTotalSpaceChange(v0);
        v0 = result;
        if (v0 < 0) goto L_0024;
        androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo.assignFromView(v12, v13, v14);
        return;
        v12.mPosition = v14; // int
        v1 = v12.mLayoutFromEnd; // boolean
        v2 = 0;
        if (v1 == null) goto L_00ba;
        v1 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v1);
        v1 = result;
        v1 -= v0;
        v3 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v3, v13);
        v3 = result;
        v4 = v1 - v3;
        v5 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v5);
        v5 = result;
        v5 -= v4;
        v12.mCoordinate = v5; // int
        if (v4 <= 0) goto L_00b8;
        v5 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement(v5, v13);
        v5 = result;
        v6 = v12.mCoordinate; // int
        v6 -= v5;
        v7 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v7);
        v7 = result;
        v8 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v8, v13);
        v8 = result;
        v8 -= v7;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v8, v2);
        v2 = result;
        v2 += v7;
        v9 = v6 - v2;
        if (v9 >= 0) goto L_00b8;
        v10 = v12.mCoordinate; // int
        v11 = -v9;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v4, v11);
        v11 = result;
        v10 += v11;
        v12.mCoordinate = v10; // int
        goto L_013c;
        v1 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v1, v13);
        v1 = result;
        v3 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v3);
        v3 = result;
        v3 = v1 - v3;
        v12.mCoordinate = v1; // int
        if (v3 <= 0) goto L_013c;
        v4 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement(v4, v13);
        v4 = result;
        v4 += v1;
        v5 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v5);
        v5 = result;
        v5 -= v0;
        v6 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v6, v13);
        v6 = result;
        v6 = v5 - v6;
        v7 = v12.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v7);
        v7 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v2, v6);
        v2 = result;
        v7 -= v2;
        v2 = v7 - v4;
        if (v2 >= 0) goto L_013c;
        v8 = v12.mCoordinate; // int
        v9 = -v2;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v3, v9);
        v9 = result;
        v8 -= v9;
        v12.mCoordinate = v8; // int
        return;
    }

     void method_29752() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        v0 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutParams.isItemRemoved -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutParams.isItemRemoved(v0);
        v1 = result;
        if (v1 != null) goto L_0048;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutParams.getViewLayoutPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutParams.getViewLayoutPosition(v0);
        v1 = result;
        if (v1 < 0) goto L_0048;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutParams.getViewLayoutPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutParams.getViewLayoutPosition(v0);
        v1 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v5);
        v2 = result;
        if (v1 >= v2) goto L_0048;
        v1 = 1;
        goto L_004a;
        v1 = 0;
        return v1;
    }

     void method_29753() {
        v1 = this;
        v0 = -1;
        v1.mPosition = v0; // int
        v0 = -0.0f; // 0x80000000
        v1.mCoordinate = v0; // int
        v0 = 0;
        v1.mLayoutFromEnd = v0; // boolean
        v1.mValid = v0; // boolean
        return;
    }

    public void method_29754() {
        v2 = this;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "AnchorInfo{mPosition=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mPosition; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ", mCoordinate=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mCoordinate; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ", mLayoutFromEnd=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mLayoutFromEnd; // boolean
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ", mValid=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mValid; // boolean
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = 125;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        return v0;
    }

}

// --- Inner/Anonymous class: LinearLayoutManager$LayoutChunkResult ---
// Decompiled from: Landroidx/recyclerview/widget/LinearLayoutManager$LayoutChunkResult;
public class LinearLayoutManager$LayoutChunkResult {


    // --- Instance Fields ---
    public int mConsumed;
    public boolean mFinished;
    public boolean mFocusable;
    public boolean mIgnoreConsumed;

    protected void LayoutChunkResult() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

     void method_29763() {
        v1 = this;
        v0 = 0;
        v1.mConsumed = v0; // int
        v1.mFinished = v0; // boolean
        v1.mIgnoreConsumed = v0; // boolean
        v1.mFocusable = v0; // boolean
        return;
    }

}

// --- Inner/Anonymous class: LinearLayoutManager$LayoutState ---
// Decompiled from: Landroidx/recyclerview/widget/LinearLayoutManager$LayoutState;
 class LinearLayoutManager$LayoutState {

    // --- Static Fields ---
    static final int INVALID_LAYOUT;
    static final int ITEM_DIRECTION_HEAD;
    static final int ITEM_DIRECTION_TAIL;
    static final int LAYOUT_END;
    static final int LAYOUT_START;
    static final int SCROLLING_OFFSET_NaN;
    static java.lang.String TAG;

    // --- Instance Fields ---
     int mAvailable;
     int mCurrentPosition;
     int mExtra;
     boolean mInfinite;
     boolean mIsPreLayout;
     int mItemDirection;
     int mLastScrollDelta;
     int mLayoutDirection;
     int mOffset;
     boolean mRecycle;
     java.util.List mScrapList;
     int mScrollingOffset;

    static {
        v0 = "LLM#LayoutState";
        androidx.recyclerview.widget.LinearLayoutManager$LayoutState.TAG = v0; // static java.lang.String
        return;
    }

     void LayoutState() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = 1;
        v1.mRecycle = v0; // boolean
        v0 = 0;
        v1.mExtra = v0; // int
        v1.mIsPreLayout = v0; // boolean
        v0 = 0;
        v1.mScrapList = v0; // java.util.List
        return;
    }

    private android.view.View nextViewFromScrapList() {
        v6 = this;
        v0 = v6.mScrapList; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0062;
        v2 = v6.mScrapList; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v1);
        v2 = result;
        v2 = (androidx.recyclerview.widget.RecyclerView$ViewHolder) v0;
        v2 = v2.itemView; // android.view.View
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v3 = result;
        v3 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutParams.isItemRemoved -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutParams.isItemRemoved(v3);
        v4 = result;
        if (v4 == null) goto L_0044;
        goto L_005c;
        v4 = v6.mCurrentPosition; // int
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutParams.getViewLayoutPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutParams.getViewLayoutPosition(v3);
        v5 = result;
        if (v4 != v5) goto L_005c;
        androidx.recyclerview.widget.LinearLayoutManager$LayoutState.assignPositionFromScrapList(v6, v2);
        return v2;
        v1 = v1 + 1;
        goto L_0012;
        v1 = 0;
        return v1;
    }

    public void method_29775() {
        v1 = this;
        v0 = 0;
        androidx.recyclerview.widget.LinearLayoutManager$LayoutState.assignPositionFromScrapList(v1, v0);
        return;
    }

    public void method_29776() {
        v2 = this;
        v3 = v8;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager$LayoutState.nextViewInLimitedList -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager$LayoutState.nextViewInLimitedList(v2, v3);
        v0 = result;
        if (v0 != null) goto L_001c;
        v1 = -1;
        v2.mCurrentPosition = v1; // int
        goto L_0034;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v0);
        v1 = result;
        v1 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutParams.getViewLayoutPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutParams.getViewLayoutPosition(v1);
        v1 = result;
        v2.mCurrentPosition = v1; // int
        return;
    }

     void method_29777() {
        v2 = this;
        v3 = v8;
        v0 = v2.mCurrentPosition; // int
        if (v0 < 0) goto L_0020;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v3);
        v1 = result;
        if (v0 >= v1) goto L_0020;
        v0 = 1;
        goto L_0022;
        v0 = 0;
        return v0;
    }

     void method_29778() {
        v2 = this;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "avail:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mAvailable; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ", ind:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mCurrentPosition; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ", dir:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mItemDirection; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ", offset:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mOffset; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ", layoutDir:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mLayoutDirection; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "LLM#LayoutState";
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v1, v0);
        return;
    }

     void method_29779() {
        v3 = this;
        v4 = v9;
        v0 = v3.mScrapList; // java.util.List
        if (v0 == null) goto L_001a;
        // direct: androidx.recyclerview.widget.LinearLayoutManager$LayoutState.nextViewFromScrapList -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager$LayoutState.nextViewFromScrapList(v3);
        v0 = result;
        return v0;
        v0 = v3.mCurrentPosition; // int
        // virtual: androidx.recyclerview.widget.RecyclerView$Recycler.getViewForPosition -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView$Recycler.getViewForPosition(v4, v0);
        v0 = result;
        v1 = v3.mCurrentPosition; // int
        v2 = v3.mItemDirection; // int
        v1 += v2;
        v3.mCurrentPosition = v1; // int
        return v0;
    }

    public void method_29781() {
        v8 = this;
        v9 = v14;
        v0 = v8.mScrapList; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v0 = result;
        v1 = 0;
        v2 = 2147483647;
        v3 = 0;
        if (v3 >= v0) goto L_0084;
        v4 = v8.mScrapList; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v4, v3);
        v4 = result;
        v4 = (androidx.recyclerview.widget.RecyclerView$ViewHolder) v0;
        v4 = v4.itemView; // android.view.View
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v5 = result;
        v5 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        if (v4 == v9) goto L_007e;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutParams.isItemRemoved -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutParams.isItemRemoved(v5);
        v6 = result;
        if (v6 == null) goto L_0054;
        goto L_007e;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutParams.getViewLayoutPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutParams.getViewLayoutPosition(v5);
        v6 = result;
        v7 = v8.mCurrentPosition; // int
        v6 -= v7;
        v7 = v8.mItemDirection; // int
        v6 = v6 * v7;
        if (v6 >= 0) goto L_0070;
        goto L_007e;
        if (v6 >= v2) goto L_007e;
        v1 = v4;
        v2 = v6;
        if (v6 != null) goto L_007e;
        goto L_0084;
        v3 = v3 + 1;
        goto L_001e;
        return v1;
    }

}

// --- Inner/Anonymous class: LinearLayoutManager$SavedState$1 ---
// Decompiled from: Landroidx/recyclerview/widget/LinearLayoutManager$SavedState$1;
final class LinearLayoutManager$SavedState$1 implements android.os.Parcelable$Creator {


     void 1() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void method_29785() {
        v1 = this;
        v2 = v7;
        v0 = new androidx.recyclerview.widget.LinearLayoutManager$SavedState();
        v0 = /* new androidx.recyclerview.widget.LinearLayoutManager$SavedState(v2); */ androidx.recyclerview.widget.LinearLayoutManager$SavedState.<init>(v0, v2);
        return v0;
    }

    public void method_29786() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager$SavedState$1.createFromParcel -> androidx.recyclerview.widget.LinearLayoutManager$SavedState
        result = androidx.recyclerview.widget.LinearLayoutManager$SavedState$1.createFromParcel(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_29787() {
        v1 = this;
        v2 = v7;
        v0 = new androidx.recyclerview.widget.LinearLayoutManager$SavedState[v2];
        return v0;
    }

    public void method_29788() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager$SavedState$1.newArray -> androidx.recyclerview.widget.LinearLayoutManager$SavedState[]
        result = androidx.recyclerview.widget.LinearLayoutManager$SavedState$1.newArray(v0, v1);
        v1 = result;
        return v1;
    }

}

// --- Inner/Anonymous class: LinearLayoutManager$SavedState ---
// Decompiled from: Landroidx/recyclerview/widget/LinearLayoutManager$SavedState;
public class LinearLayoutManager$SavedState implements android.os.Parcelable {

    // --- Static Fields ---
    public static final android.os.Parcelable$Creator CREATOR;

    // --- Instance Fields ---
     boolean mAnchorLayoutFromEnd;
     int mAnchorOffset;
     int mAnchorPosition;

    static {
        v0 = new androidx.recyclerview.widget.LinearLayoutManager$SavedState$1();
        v0 = /* new androidx.recyclerview.widget.LinearLayoutManager$SavedState$1(); */ androidx.recyclerview.widget.LinearLayoutManager$SavedState$1.<init>(v0);
        androidx.recyclerview.widget.LinearLayoutManager$SavedState.CREATOR = v0; // static android.os.Parcelable$Creator
        return;
    }

    public void SavedState() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

     void SavedState(android.os.Parcel p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v3);
        v0 = result;
        v2.mAnchorPosition = v0; // int
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v3);
        v0 = result;
        v2.mAnchorOffset = v0; // int
        // virtual: android.os.Parcel.readInt -> int
        result = android.os.Parcel.readInt(v3);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_0036;
        goto L_0038;
        v1 = 0;
        v2.mAnchorLayoutFromEnd = v1; // boolean
        return;
    }

    public void SavedState(androidx.recyclerview.widget.LinearLayoutManager$SavedState p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = v2.mAnchorPosition; // int
        v1.mAnchorPosition = v0; // int
        v0 = v2.mAnchorOffset; // int
        v1.mAnchorOffset = v0; // int
        v0 = v2.mAnchorLayoutFromEnd; // boolean
        v1.mAnchorLayoutFromEnd = v0; // boolean
        return;
    }

    public void method_29801() {
        v1 = this;
        v0 = 0;
        return v0;
    }

     void method_29802() {
        v1 = this;
        v0 = v1.mAnchorPosition; // int
        if (v0 < 0) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

     void method_29803() {
        v1 = this;
        v0 = -1;
        v1.mAnchorPosition = v0; // int
        return;
    }

    public void method_29804() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mAnchorPosition; // int
        android.os.Parcel.writeInt(v2, v0);
        v0 = v1.mAnchorOffset; // int
        android.os.Parcel.writeInt(v2, v0);
        v0 = v1.mAnchorLayoutFromEnd; // boolean
        android.os.Parcel.writeInt(v2, v0);
        return;
    }

}
