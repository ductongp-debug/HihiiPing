package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/LinearSnapHelper;
public class LinearSnapHelper extends androidx.recyclerview.widget.SnapHelper {

    // --- Static Fields ---
    private static final float INVALID_DISTANCE;

    // --- Instance Fields ---
    private androidx.recyclerview.widget.OrientationHelper mHorizontalHelper;
    private androidx.recyclerview.widget.OrientationHelper mVerticalHelper;

    public void LinearSnapHelper() {
        v0 = this;
        v0 = /* new androidx.recyclerview.widget.SnapHelper(); */ androidx.recyclerview.widget.SnapHelper.<init>(v0);
        return;
    }

    private float computeDistancePerChild(androidx.recyclerview.widget.RecyclerView$LayoutManager p0, androidx.recyclerview.widget.OrientationHelper p1) {
        v10 = this;
        v11 = p0;
        v12 = p1;
        v0 = 0;
        v1 = 0;
        v2 = 2147483647;
        v3 = -0.0f; // 0x80000000
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildCount(v11);
        v4 = result;
        v5 = 1.0f; // 0x3f800000
        if (v4 != null) goto L_002c;
        return v5;
        v6 = 0;
        if (v6 >= v4) goto L_0060;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildAt(v11, v6);
        v7 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition(v11, v7);
        v8 = result;
        v9 = -1;
        if (v8 != v9) goto L_004a;
        goto L_005a;
        if (v8 >= v2) goto L_0052;
        v2 = v8;
        v0 = v7;
        if (v8 <= v3) goto L_005a;
        v3 = v8;
        v1 = v7;
        v6 = v6 + 1;
        goto L_002e;
        if (v0 == null) goto L_00b8;
        if (v1 != null) goto L_006a;
        goto L_00b8;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v12, v0);
        v6 = result;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v12, v1);
        v7 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v6, v7);
        v6 = result;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v12, v0);
        v7 = result;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v12, v1);
        v8 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v7, v8);
        v7 = result;
        v8 = v7 - v6;
        if (v8 != null) goto L_00a4;
        return v5;
        v9 = (float) v8;
        v9 = v9 * v5;
        v5 = v3 - v2;
        v5 = v5 + 1;
        v5 = (float) v5;
        v9 /= v5;
        return v9;
        return v5;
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

    private int estimateNextPositionDiffForFling(androidx.recyclerview.widget.RecyclerView$LayoutManager p0, androidx.recyclerview.widget.OrientationHelper p1, int p2, int p3) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        // virtual: androidx.recyclerview.widget.LinearSnapHelper.calculateScrollDistance -> int[]
        result = androidx.recyclerview.widget.LinearSnapHelper.calculateScrollDistance(v6, v9, v10);
        v0 = result;
        // direct: androidx.recyclerview.widget.LinearSnapHelper.computeDistancePerChild -> float
        result = androidx.recyclerview.widget.LinearSnapHelper.computeDistancePerChild(v6, v7, v8);
        v1 = result;
        v2 = 0;
        v3 = 0;
        v3 = cmpg-float(v1, v3);
        if (v3 > 0) goto L_0032;
        return v2;
        v3 = v0[v0];
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v3);
        v3 = result;
        v4 = 1;
        v5 = v0[v0];
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v5);
        v5 = result;
        if (v3 <= v5) goto L_0056;
        v2 = v0[v0];
        goto L_005a;
        v2 = v0[v0];
        v3 = (float) v2;
        v3 /= v1;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v3);
        v3 = result;
        return v3;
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

    public void method_30113() {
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
        // direct: androidx.recyclerview.widget.LinearSnapHelper.getHorizontalHelper -> androidx.recyclerview.widget.OrientationHelper
        result = androidx.recyclerview.widget.LinearSnapHelper.getHorizontalHelper(v4, v5);
        v1 = result;
        // direct: androidx.recyclerview.widget.LinearSnapHelper.distanceToCenter -> int
        result = androidx.recyclerview.widget.LinearSnapHelper.distanceToCenter(v4, v5, v6, v1);
        v1 = result;
        v0[v0] = v1;
        goto L_003c;
        v0[v0] = v2;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically(v5);
        v1 = result;
        v3 = 1;
        if (v1 == null) goto L_0062;
        // direct: androidx.recyclerview.widget.LinearSnapHelper.getVerticalHelper -> androidx.recyclerview.widget.OrientationHelper
        result = androidx.recyclerview.widget.LinearSnapHelper.getVerticalHelper(v4, v5);
        v1 = result;
        // direct: androidx.recyclerview.widget.LinearSnapHelper.distanceToCenter -> int
        result = androidx.recyclerview.widget.LinearSnapHelper.distanceToCenter(v4, v5, v6, v1);
        v1 = result;
        v0[v0] = v1;
        goto L_0066;
        v0[v0] = v2;
        return v0;
    }

    public void method_30119() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically(v2);
        v0 = result;
        if (v0 == null) goto L_0026;
        // direct: androidx.recyclerview.widget.LinearSnapHelper.getVerticalHelper -> androidx.recyclerview.widget.OrientationHelper
        result = androidx.recyclerview.widget.LinearSnapHelper.getVerticalHelper(v1, v2);
        v0 = result;
        // direct: androidx.recyclerview.widget.LinearSnapHelper.findCenterView -> android.view.View
        result = androidx.recyclerview.widget.LinearSnapHelper.findCenterView(v1, v2, v0);
        v0 = result;
        return v0;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally(v2);
        v0 = result;
        if (v0 == null) goto L_0044;
        // direct: androidx.recyclerview.widget.LinearSnapHelper.getHorizontalHelper -> androidx.recyclerview.widget.OrientationHelper
        result = androidx.recyclerview.widget.LinearSnapHelper.getHorizontalHelper(v1, v2);
        v0 = result;
        // direct: androidx.recyclerview.widget.LinearSnapHelper.findCenterView -> android.view.View
        result = androidx.recyclerview.widget.LinearSnapHelper.findCenterView(v1, v2, v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_30120() {
        v10 = this;
        v11 = v18;
        v12 = v19;
        v13 = v20;
        v0 = (v11 instanceof androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider) ? 1 : 0;
        v1 = -1;
        if (v0 != null) goto L_001c;
        return v1;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getItemCount(v11);
        v0 = result;
        if (v0 != null) goto L_002a;
        return v1;
        // virtual: androidx.recyclerview.widget.LinearSnapHelper.findSnapView -> android.view.View
        result = androidx.recyclerview.widget.LinearSnapHelper.findSnapView(v10, v11);
        v2 = result;
        if (v2 != null) goto L_0038;
        return v1;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition(v11, v2);
        v3 = result;
        if (v3 != v1) goto L_0046;
        return v1;
        v4 = v11;
        v4 = (androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider) v0;
        v5 = v0 + -1;
        // interface: androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider.computeScrollVectorForPosition -> android.graphics.PointF
        result = androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider.computeScrollVectorForPosition(v4, v5);
        v5 = result;
        if (v5 != null) goto L_005e;
        return v1;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally(v11);
        v6 = result;
        v7 = 0;
        v8 = 0;
        if (v6 == null) goto L_0090;
        // direct: androidx.recyclerview.widget.LinearSnapHelper.getHorizontalHelper -> androidx.recyclerview.widget.OrientationHelper
        result = androidx.recyclerview.widget.LinearSnapHelper.getHorizontalHelper(v10, v11);
        v6 = result;
        // direct: androidx.recyclerview.widget.LinearSnapHelper.estimateNextPositionDiffForFling -> int
        result = androidx.recyclerview.widget.LinearSnapHelper.estimateNextPositionDiffForFling(v10, v11, v6, v12, v8);
        v6 = result;
        v9 = v5.x; // float
        v9 = cmpg-float(v9, v7);
        if (v9 >= 0) goto L_0092;
        v6 = -v6;
        goto L_0092;
        v6 = 0;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically(v11);
        v9 = result;
        if (v9 == null) goto L_00c0;
        // direct: androidx.recyclerview.widget.LinearSnapHelper.getVerticalHelper -> androidx.recyclerview.widget.OrientationHelper
        result = androidx.recyclerview.widget.LinearSnapHelper.getVerticalHelper(v10, v11);
        v9 = result;
        // direct: androidx.recyclerview.widget.LinearSnapHelper.estimateNextPositionDiffForFling -> int
        result = androidx.recyclerview.widget.LinearSnapHelper.estimateNextPositionDiffForFling(v10, v11, v9, v8, v13);
        v8 = result;
        v9 = v5.y; // float
        v7 = cmpg-float(v9, v7);
        if (v7 >= 0) goto L_00c2;
        v8 = -v8;
        goto L_00c2;
        v8 = 0;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically(v11);
        v7 = result;
        if (v7 == null) goto L_00d2;
        v7 = v8;
        goto L_00d4;
        v7 = v6;
        if (v7 != null) goto L_00da;
        return v1;
        v1 = v3 + v7;
        if (v1 >= 0) goto L_00e4;
        v1 = 0;
        if (v1 < v0) goto L_00ec;
        v1 = v0 + -1;
        return v1;
    }

}
