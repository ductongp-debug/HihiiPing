package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/LinearSmoothScroller;
public class LinearSmoothScroller extends androidx.recyclerview.widget.RecyclerView$SmoothScroller {

    // --- Static Fields ---
    private static final boolean DEBUG;
    private static final float MILLISECONDS_PER_INCH;
    public static final int SNAP_TO_ANY;
    public static final int SNAP_TO_END;
    public static final int SNAP_TO_START;
    private static java.lang.String TAG;
    private static final float TARGET_SEEK_EXTRA_SCROLL_RATIO;
    private static final int TARGET_SEEK_SCROLL_DISTANCE_PX;

    // --- Instance Fields ---
    private final float MILLISECONDS_PER_PX;
    protected final android.view.animation.DecelerateInterpolator mDecelerateInterpolator;
    protected int mInterimTargetDx;
    protected int mInterimTargetDy;
    protected final android.view.animation.LinearInterpolator mLinearInterpolator;
    protected android.graphics.PointF mTargetVector;

    static {
        v0 = "LinearSmoothScroller";
        androidx.recyclerview.widget.LinearSmoothScroller.TAG = v0; // static java.lang.String
        return;
    }

    public void LinearSmoothScroller(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new androidx.recyclerview.widget.RecyclerView$SmoothScroller(); */ androidx.recyclerview.widget.RecyclerView$SmoothScroller.<init>(v1);
        v0 = new android.view.animation.LinearInterpolator();
        v0 = /* new android.view.animation.LinearInterpolator(); */ android.view.animation.LinearInterpolator.<init>(v0);
        v1.mLinearInterpolator = v0; // android.view.animation.LinearInterpolator
        v0 = new android.view.animation.DecelerateInterpolator();
        v0 = /* new android.view.animation.DecelerateInterpolator(); */ android.view.animation.DecelerateInterpolator.<init>(v0);
        v1.mDecelerateInterpolator = v0; // android.view.animation.DecelerateInterpolator
        v0 = 0;
        v1.mInterimTargetDx = v0; // int
        v1.mInterimTargetDy = v0; // int
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v2);
        v0 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v0 = result;
        // virtual: androidx.recyclerview.widget.LinearSmoothScroller.calculateSpeedPerPixel -> float
        result = androidx.recyclerview.widget.LinearSmoothScroller.calculateSpeedPerPixel(v1, v0);
        v0 = result;
        v1.MILLISECONDS_PER_PX = v0; // float
        return;
    }

    private int clampApplyScroll(int p0, int p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = v3;
        v3 -= v4;
        v1 = v0 * v3;
        if (v1 > 0) goto L_001c;
        v1 = 0;
        return v1;
        return v3;
    }

    public void method_30066() {
        v2 = this;
        v3 = v12;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v7 = v16;
        switch (v7) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalArgumentException();
        v1 = "snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = v6 - v4;
        return v0;
        v0 = v5 - v3;
        if (v0 <= 0) goto L_0040;
        return v0;
        v1 = v6 - v4;
        if (v1 >= 0) goto L_004a;
        return v1;
        v0 = 0;
        return v0;
        v0 = v5 - v3;
        return v0;
        v65535 = v65535;
        v0 = "str_983040";
        v0 = result;
    }

    public void method_30067() {
        v12 = this;
        v13 = v19;
        v14 = v20;
        // virtual: androidx.recyclerview.widget.LinearSmoothScroller.getLayoutManager -> androidx.recyclerview.widget.RecyclerView$LayoutManager
        result = androidx.recyclerview.widget.LinearSmoothScroller.getLayoutManager(v12);
        v0 = result;
        if (v0 == null) goto L_0082;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally(v0);
        v1 = result;
        if (v1 != null) goto L_0026;
        goto L_0082;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v13);
        v1 = result;
        v1 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedLeft -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedLeft(v0, v13);
        v2 = result;
        v3 = v1.leftMargin; // int
        v2 -= v3;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedRight -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedRight(v0, v13);
        v3 = result;
        v4 = v1.rightMargin; // int
        v3 += v4;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingLeft -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingLeft(v0);
        v10 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getWidth -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getWidth(v0);
        v4 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingRight -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingRight(v0);
        v5 = result;
        v11 = v4 - v5;
        v4 = v12;
        v5 = v2;
        v6 = v3;
        v7 = v10;
        v8 = v11;
        v9 = v14;
        result = androidx.recyclerview.widget.LinearSmoothScroller.calculateDtToFit(v4, v5, v6, v7, v8, v9); // int
        v4 = result;
        return v4;
        v1 = 0;
        return v1;
    }

    public void method_30068() {
        v12 = this;
        v13 = v19;
        v14 = v20;
        // virtual: androidx.recyclerview.widget.LinearSmoothScroller.getLayoutManager -> androidx.recyclerview.widget.RecyclerView$LayoutManager
        result = androidx.recyclerview.widget.LinearSmoothScroller.getLayoutManager(v12);
        v0 = result;
        if (v0 == null) goto L_0082;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically(v0);
        v1 = result;
        if (v1 != null) goto L_0026;
        goto L_0082;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v13);
        v1 = result;
        v1 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedTop -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedTop(v0, v13);
        v2 = result;
        v3 = v1.topMargin; // int
        v2 -= v3;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedBottom -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getDecoratedBottom(v0, v13);
        v3 = result;
        v4 = v1.bottomMargin; // int
        v3 += v4;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingTop -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingTop(v0);
        v10 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getHeight -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getHeight(v0);
        v4 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingBottom -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPaddingBottom(v0);
        v5 = result;
        v11 = v4 - v5;
        v4 = v12;
        v5 = v2;
        v6 = v3;
        v7 = v10;
        v8 = v11;
        v9 = v14;
        result = androidx.recyclerview.widget.LinearSmoothScroller.calculateDtToFit(v4, v5, v6, v7, v8, v9); // int
        v4 = result;
        return v4;
        v1 = 0;
        return v1;
    }

    protected void method_30069() {
        v2 = this;
        v3 = v8;
        v0 = v3.densityDpi; // int
        v0 = (float) v0;
        v1 = 25.0f; // 0x41c80000
        v1 /= v0;
        return v1;
    }

    protected void method_30070() {
        v4 = this;
        v5 = v10;
        // virtual: androidx.recyclerview.widget.LinearSmoothScroller.calculateTimeForScrolling -> int
        result = androidx.recyclerview.widget.LinearSmoothScroller.calculateTimeForScrolling(v4, v5);
        v0 = result;
        v0 = (double) v0;
        v2 = 4599717252057688074L;
        v0 /= v2;
        // static: java.lang.Math.ceil -> double
        result = java.lang.Math.ceil(v0, v1);
        v0 = result;
        v0 = (int) v0;
        return v0;
    }

    protected void method_30071() {
        v2 = this;
        v3 = v8;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v3);
        v0 = result;
        v0 = (float) v0;
        v1 = v2.MILLISECONDS_PER_PX; // float
        v0 = v0 * v1;
        v0 = (double) v0;
        // static: java.lang.Math.ceil -> double
        result = java.lang.Math.ceil(v0, v1);
        v0 = result;
        v0 = (int) v0;
        return v0;
    }

    protected void method_30075() {
        v2 = this;
        v0 = v2.mTargetVector; // android.graphics.PointF
        if (v0 == null) goto L_0034;
        v0 = v0.x; // float
        v1 = 0;
        v0 = cmpl-float(v0, v1);
        if (v0 != null) goto L_001c;
        goto L_0034;
        v0 = v2.mTargetVector; // android.graphics.PointF
        v0 = v0.x; // float
        v0 = cmpl-float(v0, v1);
        if (v0 <= 0) goto L_0030;
        v0 = 1;
        goto L_0036;
        v0 = -1;
        goto L_0036;
        v0 = 0;
        return v0;
    }

    protected void method_30078() {
        v2 = this;
        v0 = v2.mTargetVector; // android.graphics.PointF
        if (v0 == null) goto L_0034;
        v0 = v0.y; // float
        v1 = 0;
        v0 = cmpl-float(v0, v1);
        if (v0 != null) goto L_001c;
        goto L_0034;
        v0 = v2.mTargetVector; // android.graphics.PointF
        v0 = v0.y; // float
        v0 = cmpl-float(v0, v1);
        if (v0 <= 0) goto L_0030;
        v0 = 1;
        goto L_0036;
        v0 = -1;
        goto L_0036;
        v0 = 0;
        return v0;
    }

    protected void method_30080() {
        v2 = this;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        // virtual: androidx.recyclerview.widget.LinearSmoothScroller.getChildCount -> int
        result = androidx.recyclerview.widget.LinearSmoothScroller.getChildCount(v2);
        v0 = result;
        if (v0 != null) goto L_0028;
        androidx.recyclerview.widget.LinearSmoothScroller.stop(v2);
        return;
        v0 = v2.mInterimTargetDx; // int
        // direct: androidx.recyclerview.widget.LinearSmoothScroller.clampApplyScroll -> int
        result = androidx.recyclerview.widget.LinearSmoothScroller.clampApplyScroll(v2, v0, v3);
        v0 = result;
        v2.mInterimTargetDx = v0; // int
        v0 = v2.mInterimTargetDy; // int
        // direct: androidx.recyclerview.widget.LinearSmoothScroller.clampApplyScroll -> int
        result = androidx.recyclerview.widget.LinearSmoothScroller.clampApplyScroll(v2, v0, v4);
        v0 = result;
        v2.mInterimTargetDy = v0; // int
        v1 = v2.mInterimTargetDx; // int
        if (v1 != null) goto L_005a;
        if (v0 != null) goto L_005a;
        androidx.recyclerview.widget.LinearSmoothScroller.updateActionForInterimTarget(v2, v6);
        return;
    }

    protected void method_30081() {
        v0 = this;
        return;
    }

    protected void method_30082() {
        v1 = this;
        v0 = 0;
        v1.mInterimTargetDy = v0; // int
        v1.mInterimTargetDx = v0; // int
        v0 = 0;
        v1.mTargetVector = v0; // android.graphics.PointF
        return;
    }

    protected void method_30083() {
        v7 = this;
        v8 = v15;
        v9 = v16;
        v10 = v17;
        // virtual: androidx.recyclerview.widget.LinearSmoothScroller.getHorizontalSnapPreference -> int
        result = androidx.recyclerview.widget.LinearSmoothScroller.getHorizontalSnapPreference(v7);
        v0 = result;
        // virtual: androidx.recyclerview.widget.LinearSmoothScroller.calculateDxToMakeVisible -> int
        result = androidx.recyclerview.widget.LinearSmoothScroller.calculateDxToMakeVisible(v7, v8, v0);
        v0 = result;
        // virtual: androidx.recyclerview.widget.LinearSmoothScroller.getVerticalSnapPreference -> int
        result = androidx.recyclerview.widget.LinearSmoothScroller.getVerticalSnapPreference(v7);
        v1 = result;
        // virtual: androidx.recyclerview.widget.LinearSmoothScroller.calculateDyToMakeVisible -> int
        result = androidx.recyclerview.widget.LinearSmoothScroller.calculateDyToMakeVisible(v7, v8, v1);
        v1 = result;
        v2 = v0 * v0;
        v3 = v1 * v1;
        v2 += v3;
        v2 = (double) v2;
        // static: java.lang.Math.sqrt -> double
        result = java.lang.Math.sqrt(v2, v3);
        v2 = result;
        v2 = (int) v2;
        // virtual: androidx.recyclerview.widget.LinearSmoothScroller.calculateTimeForDeceleration -> int
        result = androidx.recyclerview.widget.LinearSmoothScroller.calculateTimeForDeceleration(v7, v2);
        v3 = result;
        if (v3 <= 0) goto L_0060;
        v4 = -v0;
        v5 = -v1;
        v6 = v7.mDecelerateInterpolator; // android.view.animation.DecelerateInterpolator
        androidx.recyclerview.widget.RecyclerView$SmoothScroller$Action.update(v10, v4, v5, v3, v6);
        return;
    }

    protected void method_30086() {
        v6 = this;
        v7 = v12;
        // virtual: androidx.recyclerview.widget.LinearSmoothScroller.getTargetPosition -> int
        result = androidx.recyclerview.widget.LinearSmoothScroller.getTargetPosition(v6);
        v0 = result;
        // virtual: androidx.recyclerview.widget.LinearSmoothScroller.computeScrollVectorForPosition -> android.graphics.PointF
        result = androidx.recyclerview.widget.LinearSmoothScroller.computeScrollVectorForPosition(v6, v0);
        v0 = result;
        if (v0 == null) goto L_00a2;
        v1 = v0.x; // float
        v2 = 0;
        v1 = cmpl-float(v1, v2);
        if (v1 != null) goto L_0038;
        v1 = v0.y; // float
        v1 = cmpl-float(v1, v2);
        if (v1 != null) goto L_0038;
        goto L_00a2;
        androidx.recyclerview.widget.LinearSmoothScroller.normalize(v6, v0);
        v6.mTargetVector = v0; // android.graphics.PointF
        v1 = v0.x; // float
        v2 = 1176256512;
        v1 = v1 * v2;
        v1 = (int) v1;
        v6.mInterimTargetDx = v1; // int
        v1 = v0.y; // float
        v1 = v1 * v2;
        v1 = (int) v1;
        v6.mInterimTargetDy = v1; // int
        v1 = 10000;
        // virtual: androidx.recyclerview.widget.LinearSmoothScroller.calculateTimeForScrolling -> int
        result = androidx.recyclerview.widget.LinearSmoothScroller.calculateTimeForScrolling(v6, v1);
        v1 = result;
        v2 = v6.mInterimTargetDx; // int
        v2 = (float) v2;
        v3 = 1067030938;
        v2 = v2 * v3;
        v2 = (int) v2;
        v4 = v6.mInterimTargetDy; // int
        v4 = (float) v4;
        v4 = v4 * v3;
        v4 = (int) v4;
        v5 = (float) v1;
        v5 = v5 * v3;
        v3 = (int) v5;
        v5 = v6.mLinearInterpolator; // android.view.animation.LinearInterpolator
        androidx.recyclerview.widget.RecyclerView$SmoothScroller$Action.update(v7, v2, v4, v3, v5);
        return;
        // virtual: androidx.recyclerview.widget.LinearSmoothScroller.getTargetPosition -> int
        result = androidx.recyclerview.widget.LinearSmoothScroller.getTargetPosition(v6);
        v1 = result;
        androidx.recyclerview.widget.RecyclerView$SmoothScroller$Action.jumpTo(v7, v1);
        androidx.recyclerview.widget.LinearSmoothScroller.stop(v6);
        return;
    }

}
