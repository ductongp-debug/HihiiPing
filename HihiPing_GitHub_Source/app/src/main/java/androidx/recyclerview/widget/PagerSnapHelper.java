package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/PagerSnapHelper;
public class PagerSnapHelper extends androidx.recyclerview.widget.SnapHelper {

    // --- Static Fields ---
    private static final int MAX_SCROLL_ON_FLING_DURATION;

    // --- Instance Fields ---
    private androidx.recyclerview.widget.OrientationHelper mHorizontalHelper;
    private androidx.recyclerview.widget.OrientationHelper mVerticalHelper;

    public void PagerSnapHelper() {
        v0 = this;
        v0 = /* new androidx.recyclerview.widget.SnapHelper(); */ androidx.recyclerview.widget.SnapHelper.<init>(v0);
        return;
    }

    private int distanceToCenter(androidx.recyclerview.widget.RecyclerView$LayoutManager p0, android.view.View p1, androidx.recyclerview.widget.OrientationHelper p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v6, v5);
        v0 = result;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement(v6, v5);
        v1 = result;
        v1 = v1 / 2;
        v0 += v1;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getClipToPadding -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getClipToPadding(v4);
        v1 = result;
        if (v1 == null) goto L_004a;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v6);
        v1 = result;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTotalSpace -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTotalSpace(v6);
        v2 = result;
        v2 = v2 / 2;
        v1 += v2;
        goto L_0056;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEnd(v6);
        v1 = result;
        v1 = v1 / 2;
        v2 = v0 - v1;
        return v2;
    }

    private android.view.View findCenterView(androidx.recyclerview.widget.RecyclerView$LayoutManager p0, androidx.recyclerview.widget.OrientationHelper p1) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildCount(v9);
        v0 = result;
        if (v0 != null) goto L_001c;
        v1 = 0;
        return v1;
        v1 = 0;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getClipToPadding -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getClipToPadding(v9);
        v2 = result;
        if (v2 == null) goto L_0042;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v10);
        v2 = result;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTotalSpace -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTotalSpace(v10);
        v3 = result;
        v3 = v3 / 2;
        v2 += v3;
        goto L_004e;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEnd(v10);
        v2 = result;
        v2 = v2 / 2;
        v3 = 2147483647;
        v4 = 0;
        if (v4 >= v0) goto L_0092;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildAt(v9, v4);
        v5 = result;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v10, v5);
        v6 = result;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement(v10, v5);
        v7 = result;
        v7 = v7 / 2;
        v6 += v7;
        v7 = v6 - v2;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v7);
        v7 = result;
        if (v7 >= v3) goto L_008c;
        v3 = v7;
        v1 = v5;
        v4 = v4 + 1;
        goto L_0056;
        return v1;
    }

    private android.view.View findStartView(androidx.recyclerview.widget.RecyclerView$LayoutManager p0, androidx.recyclerview.widget.OrientationHelper p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildCount(v7);
        v0 = result;
        if (v0 != null) goto L_001c;
        v1 = 0;
        return v1;
        v1 = 0;
        v2 = 2147483647;
        v3 = 0;
        if (v3 >= v0) goto L_0048;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildAt(v7, v3);
        v4 = result;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v8, v4);
        v5 = result;
        if (v5 >= v2) goto L_0042;
        v2 = v5;
        v1 = v4;
        v3 = v3 + 1;
        goto L_0026;
        return v1;
    }

    private androidx.recyclerview.widget.OrientationHelper getHorizontalHelper(androidx.recyclerview.widget.RecyclerView$LayoutManager p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mHorizontalHelper; // androidx.recyclerview.widget.OrientationHelper
        if (v0 == null) goto L_0018;
        v0 = v0.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 == v2) goto L_0024;
        // static: androidx.recyclerview.widget.OrientationHelper.createHorizontalHelper -> androidx.recyclerview.widget.OrientationHelper
        result = androidx.recyclerview.widget.OrientationHelper.createHorizontalHelper(v2);
        v0 = result;
        v1.mHorizontalHelper = v0; // androidx.recyclerview.widget.OrientationHelper
        v0 = v1.mHorizontalHelper; // androidx.recyclerview.widget.OrientationHelper
        return v0;
    }

    private androidx.recyclerview.widget.OrientationHelper getVerticalHelper(androidx.recyclerview.widget.RecyclerView$LayoutManager p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mVerticalHelper; // androidx.recyclerview.widget.OrientationHelper
        if (v0 == null) goto L_0018;
        v0 = v0.mLayoutManager; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 == v2) goto L_0024;
        // static: androidx.recyclerview.widget.OrientationHelper.createVerticalHelper -> androidx.recyclerview.widget.OrientationHelper
        result = androidx.recyclerview.widget.OrientationHelper.createVerticalHelper(v2);
        v0 = result;
        v1.mVerticalHelper = v0; // androidx.recyclerview.widget.OrientationHelper
        v0 = v1.mVerticalHelper; // androidx.recyclerview.widget.OrientationHelper
        return v0;
    }

    public void method_30352() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        v0 = 2;
        v0 = new int[v0];
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally(v5);
        v1 = result;
        v2 = 0;
        if (v1 == null) goto L_0038;
        // direct: androidx.recyclerview.widget.PagerSnapHelper.getHorizontalHelper -> androidx.recyclerview.widget.OrientationHelper
        result = androidx.recyclerview.widget.PagerSnapHelper.getHorizontalHelper(v4, v5);
        v1 = result;
        // direct: androidx.recyclerview.widget.PagerSnapHelper.distanceToCenter -> int
        result = androidx.recyclerview.widget.PagerSnapHelper.distanceToCenter(v4, v5, v6, v1);
        v1 = result;
        v0[v0] = v1;
        goto L_003c;
        v0[v0] = v2;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically(v5);
        v1 = result;
        v3 = 1;
        if (v1 == null) goto L_0062;
        // direct: androidx.recyclerview.widget.PagerSnapHelper.getVerticalHelper -> androidx.recyclerview.widget.OrientationHelper
        result = androidx.recyclerview.widget.PagerSnapHelper.getVerticalHelper(v4, v5);
        v1 = result;
        // direct: androidx.recyclerview.widget.PagerSnapHelper.distanceToCenter -> int
        result = androidx.recyclerview.widget.PagerSnapHelper.distanceToCenter(v4, v5, v6, v1);
        v1 = result;
        v0[v0] = v1;
        goto L_0066;
        v0[v0] = v2;
        return v0;
    }

    protected void method_30353() {
        v2 = this;
        v3 = v8;
        v0 = (v3 instanceof androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider) ? 1 : 0;
        if (v0 != null) goto L_0014;
        v0 = 0;
        return v0;
        v0 = new androidx.recyclerview.widget.PagerSnapHelper$1();
        v1 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getContext -> android.content.Context
        result = androidx.recyclerview.widget.RecyclerView.getContext(v1);
        v1 = result;
        v0 = /* new androidx.recyclerview.widget.PagerSnapHelper$1(v2, v1); */ androidx.recyclerview.widget.PagerSnapHelper$1.<init>(v0, v2, v1);
        return v0;
    }

    public void method_30356() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically(v2);
        v0 = result;
        if (v0 == null) goto L_0026;
        // direct: androidx.recyclerview.widget.PagerSnapHelper.getVerticalHelper -> androidx.recyclerview.widget.OrientationHelper
        result = androidx.recyclerview.widget.PagerSnapHelper.getVerticalHelper(v1, v2);
        v0 = result;
        // direct: androidx.recyclerview.widget.PagerSnapHelper.findCenterView -> android.view.View
        result = androidx.recyclerview.widget.PagerSnapHelper.findCenterView(v1, v2, v0);
        v0 = result;
        return v0;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally(v2);
        v0 = result;
        if (v0 == null) goto L_0044;
        // direct: androidx.recyclerview.widget.PagerSnapHelper.getHorizontalHelper -> androidx.recyclerview.widget.OrientationHelper
        result = androidx.recyclerview.widget.PagerSnapHelper.getHorizontalHelper(v1, v2);
        v0 = result;
        // direct: androidx.recyclerview.widget.PagerSnapHelper.findCenterView -> android.view.View
        result = androidx.recyclerview.widget.PagerSnapHelper.findCenterView(v1, v2, v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_30358() {
        v11 = this;
        v12 = v19;
        v13 = v20;
        v14 = v21;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getItemCount(v12);
        v0 = result;
        v1 = -1;
        if (v0 != null) goto L_0020;
        return v1;
        v2 = 0;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically(v12);
        v3 = result;
        if (v3 == null) goto L_0040;
        // direct: androidx.recyclerview.widget.PagerSnapHelper.getVerticalHelper -> androidx.recyclerview.widget.OrientationHelper
        result = androidx.recyclerview.widget.PagerSnapHelper.getVerticalHelper(v11, v12);
        v3 = result;
        // direct: androidx.recyclerview.widget.PagerSnapHelper.findStartView -> android.view.View
        result = androidx.recyclerview.widget.PagerSnapHelper.findStartView(v11, v12, v3);
        v2 = result;
        goto L_005c;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally(v12);
        v3 = result;
        if (v3 == null) goto L_005c;
        // direct: androidx.recyclerview.widget.PagerSnapHelper.getHorizontalHelper -> androidx.recyclerview.widget.OrientationHelper
        result = androidx.recyclerview.widget.PagerSnapHelper.getHorizontalHelper(v11, v12);
        v3 = result;
        // direct: androidx.recyclerview.widget.PagerSnapHelper.findStartView -> android.view.View
        result = androidx.recyclerview.widget.PagerSnapHelper.findStartView(v11, v12, v3);
        v2 = result;
        if (v2 != null) goto L_0062;
        return v1;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition(v12, v2);
        v3 = result;
        if (v3 != v1) goto L_0070;
        return v1;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally(v12);
        v1 = result;
        v4 = 0;
        v5 = 1;
        if (v1 == null) goto L_008c;
        if (v13 <= 0) goto L_0088;
        v1 = 1;
        goto L_008a;
        v1 = 0;
        goto L_0096;
        if (v14 <= 0) goto L_0094;
        v1 = 1;
        goto L_0096;
        v1 = 0;
        v6 = 0;
        v7 = (v12 instanceof androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider) ? 1 : 0;
        if (v7 == null) goto L_00d4;
        v7 = v12;
        v7 = (androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider) v0;
        v8 = v0 + -1;
        // interface: androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider.computeScrollVectorForPosition -> android.graphics.PointF
        result = androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider.computeScrollVectorForPosition(v7, v8);
        v8 = result;
        if (v8 == null) goto L_00d4;
        v9 = v8.x; // float
        v10 = 0;
        v9 = cmpg-float(v9, v10);
        if (v9 < 0) goto L_00d0;
        v9 = v8.y; // float
        v9 = cmpg-float(v9, v10);
        if (v9 >= 0) goto L_00d2;
        v4 = 1;
        v6 = v4;
        if (v6 == null) goto L_00e2;
        if (v1 == null) goto L_00ec;
        v4 = v3 + -1;
        goto L_00ee;
        if (v1 == null) goto L_00ec;
        v4 = v3 + 1;
        goto L_00ee;
        v4 = v3;
        return v4;
    }

}
