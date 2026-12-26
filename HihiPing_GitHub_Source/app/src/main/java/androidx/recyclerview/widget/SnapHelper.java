package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/SnapHelper;
public abstract class SnapHelper extends androidx.recyclerview.widget.RecyclerView$OnFlingListener {

    // --- Static Fields ---
    static final float MILLISECONDS_PER_INCH;

    // --- Instance Fields ---
    private android.widget.Scroller mGravityScroller;
     androidx.recyclerview.widget.RecyclerView mRecyclerView;
    private final androidx.recyclerview.widget.RecyclerView$OnScrollListener mScrollListener;

    public void SnapHelper() {
        v1 = this;
        v1 = /* new androidx.recyclerview.widget.RecyclerView$OnFlingListener(); */ androidx.recyclerview.widget.RecyclerView$OnFlingListener.<init>(v1);
        v0 = new androidx.recyclerview.widget.SnapHelper$1();
        v0 = /* new androidx.recyclerview.widget.SnapHelper$1(v1); */ androidx.recyclerview.widget.SnapHelper$1.<init>(v0, v1);
        v1.mScrollListener = v0; // androidx.recyclerview.widget.RecyclerView$OnScrollListener
        return;
    }

    private void destroyCallbacks() {
        v2 = this;
        v0 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        v1 = v2.mScrollListener; // androidx.recyclerview.widget.RecyclerView$OnScrollListener
        androidx.recyclerview.widget.RecyclerView.removeOnScrollListener(v0, v1);
        v0 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        v1 = 0;
        androidx.recyclerview.widget.RecyclerView.setOnFlingListener(v0, v1);
        return;
    }

    private void setupCallbacks() {
        v2 = this;
        v0 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getOnFlingListener -> androidx.recyclerview.widget.RecyclerView$OnFlingListener
        result = androidx.recyclerview.widget.RecyclerView.getOnFlingListener(v0);
        v0 = result;
        if (v0 != null) goto L_002e;
        v0 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        v1 = v2.mScrollListener; // androidx.recyclerview.widget.RecyclerView$OnScrollListener
        androidx.recyclerview.widget.RecyclerView.addOnScrollListener(v0, v1);
        v0 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        androidx.recyclerview.widget.RecyclerView.setOnFlingListener(v0, v2);
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "An instance of OnFlingListener already set.";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    private boolean snapFromFling(androidx.recyclerview.widget.RecyclerView$LayoutManager p0, int p1, int p2) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v0 = (v5 instanceof androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider) ? 1 : 0;
        v1 = 0;
        if (v0 != null) goto L_001c;
        return v1;
        // virtual: androidx.recyclerview.widget.SnapHelper.createScroller -> androidx.recyclerview.widget.RecyclerView$SmoothScroller
        result = androidx.recyclerview.widget.SnapHelper.createScroller(v4, v5);
        v0 = result;
        if (v0 != null) goto L_002a;
        return v1;
        // virtual: androidx.recyclerview.widget.SnapHelper.findTargetSnapPosition -> int
        result = androidx.recyclerview.widget.SnapHelper.findTargetSnapPosition(v4, v5, v6, v7);
        v2 = result;
        v3 = -1;
        if (v2 != v3) goto L_003a;
        return v1;
        androidx.recyclerview.widget.RecyclerView$SmoothScroller.setTargetPosition(v0, v2);
        androidx.recyclerview.widget.RecyclerView$LayoutManager.startSmoothScroll(v5, v0);
        v1 = 1;
        return v1;
    }

    public void method_32090() {
        v3 = this;
        v4 = v9;
        v0 = v3.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        if (v0 != v4) goto L_0012;
        return;
        if (v0 == null) goto L_001c;
        androidx.recyclerview.widget.SnapHelper.destroyCallbacks(v3);
        v3.mRecyclerView = v4; // androidx.recyclerview.widget.RecyclerView
        if (v4 == null) goto L_0054;
        androidx.recyclerview.widget.SnapHelper.setupCallbacks(v3);
        v0 = new android.widget.Scroller();
        v1 = v3.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getContext -> android.content.Context
        result = androidx.recyclerview.widget.RecyclerView.getContext(v1);
        v1 = result;
        v2 = new android.view.animation.DecelerateInterpolator();
        v2 = /* new android.view.animation.DecelerateInterpolator(); */ android.view.animation.DecelerateInterpolator.<init>(v2);
        v0 = /* new android.widget.Scroller(v1, v2); */ android.widget.Scroller.<init>(v0, v1, v2);
        v3.mGravityScroller = v0; // android.widget.Scroller
        androidx.recyclerview.widget.SnapHelper.snapToTargetExistingView(v3);
        return;
    }

    public abstract void method_32091();

    public void method_32092() {
        v10 = this;
        v11 = v17;
        v12 = v18;
        v0 = 2;
        v0 = new int[v0];
        v1 = v10.mGravityScroller; // android.widget.Scroller
        v2 = 0;
        v3 = 0;
        v6 = -0.0f; // 0x80000000
        v7 = 2147483647;
        v8 = -0.0f; // 0x80000000
        v9 = 2147483647;
        v4 = v11;
        v5 = v12;
        android.widget.Scroller.fling(v1, v2, v3, v4, v5, v6, v7, v8, v9);
        v1 = v10.mGravityScroller; // android.widget.Scroller
        // virtual: android.widget.Scroller.getFinalX -> int
        result = android.widget.Scroller.getFinalX(v1);
        v1 = result;
        v0[v0] = v1;
        v1 = v10.mGravityScroller; // android.widget.Scroller
        // virtual: android.widget.Scroller.getFinalY -> int
        result = android.widget.Scroller.getFinalY(v1);
        v1 = result;
        v2 = 1;
        v0[v0] = v1;
        return v0;
    }

    protected void method_32093() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.recyclerview.widget.SnapHelper.createSnapScroller -> androidx.recyclerview.widget.LinearSmoothScroller
        result = androidx.recyclerview.widget.SnapHelper.createSnapScroller(v1, v2);
        v0 = result;
        return v0;
    }

    protected void method_32094() {
        v2 = this;
        v3 = v8;
        v0 = (v3 instanceof androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider) ? 1 : 0;
        if (v0 != null) goto L_0014;
        v0 = 0;
        return v0;
        v0 = new androidx.recyclerview.widget.SnapHelper$2();
        v1 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getContext -> android.content.Context
        result = androidx.recyclerview.widget.RecyclerView.getContext(v1);
        v1 = result;
        v0 = /* new androidx.recyclerview.widget.SnapHelper$2(v2, v1); */ androidx.recyclerview.widget.SnapHelper$2.<init>(v0, v2, v1);
        return v0;
    }

    public abstract void method_32096();

    public abstract void method_32097();

    public void method_32098() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = v5.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getLayoutManager -> androidx.recyclerview.widget.RecyclerView$LayoutManager
        result = androidx.recyclerview.widget.RecyclerView.getLayoutManager(v0);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0020;
        return v1;
        v2 = v5.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getAdapter -> androidx.recyclerview.widget.RecyclerView$Adapter
        result = androidx.recyclerview.widget.RecyclerView.getAdapter(v2);
        v2 = result;
        if (v2 != null) goto L_0032;
        return v1;
        v3 = v5.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getMinFlingVelocity -> int
        result = androidx.recyclerview.widget.RecyclerView.getMinFlingVelocity(v3);
        v3 = result;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v7);
        v4 = result;
        if (v4 > v3) goto L_0056;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v6);
        v4 = result;
        if (v4 <= v3) goto L_0066;
        // direct: androidx.recyclerview.widget.SnapHelper.snapFromFling -> boolean
        result = androidx.recyclerview.widget.SnapHelper.snapFromFling(v5, v0, v6, v7);
        v4 = result;
        if (v4 == null) goto L_0066;
        v1 = 1;
        goto L_0068;
        return v1;
    }

     void method_32101() {
        v6 = this;
        v0 = v6.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        if (v0 != null) goto L_000e;
        return;
        // virtual: androidx.recyclerview.widget.RecyclerView.getLayoutManager -> androidx.recyclerview.widget.RecyclerView$LayoutManager
        result = androidx.recyclerview.widget.RecyclerView.getLayoutManager(v0);
        v0 = result;
        if (v0 != null) goto L_001c;
        return;
        // virtual: androidx.recyclerview.widget.SnapHelper.findSnapView -> android.view.View
        result = androidx.recyclerview.widget.SnapHelper.findSnapView(v6, v0);
        v1 = result;
        if (v1 != null) goto L_002a;
        return;
        // virtual: androidx.recyclerview.widget.SnapHelper.calculateDistanceToFinalSnap -> int[]
        result = androidx.recyclerview.widget.SnapHelper.calculateDistanceToFinalSnap(v6, v0, v1);
        v2 = result;
        v3 = 0;
        v4 = v0[v2];
        v5 = 1;
        if (v4 != null) goto L_0046;
        v4 = v0[v2];
        if (v4 == null) goto L_0058;
        v4 = v6.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        v3 = v0[v2];
        v5 = v0[v2];
        androidx.recyclerview.widget.RecyclerView.smoothScrollBy(v4, v3, v5);
        return;
    }

}

// --- Inner/Anonymous class: SnapHelper$1 ---
// Decompiled from: Landroidx/recyclerview/widget/SnapHelper$1;
 class SnapHelper$1 extends androidx.recyclerview.widget.RecyclerView$OnScrollListener {


    // --- Instance Fields ---
     boolean mScrolled;
    final androidx.recyclerview.widget.SnapHelper this$0;

     void 1(androidx.recyclerview.widget.SnapHelper p0) {
        v1 = this;
        v2 = p0;
        v1.this$0 = v2; // androidx.recyclerview.widget.SnapHelper
        v1 = /* new androidx.recyclerview.widget.RecyclerView$OnScrollListener(); */ androidx.recyclerview.widget.RecyclerView$OnScrollListener.<init>(v1);
        v0 = 0;
        v1.mScrolled = v0; // boolean
        return;
    }

    public void method_32065() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        androidx.recyclerview.widget.RecyclerView$OnScrollListener.onScrollStateChanged(v1, v2, v3);
        if (v3 != null) goto L_002e;
        v0 = v1.mScrolled; // boolean
        if (v0 == null) goto L_002e;
        v0 = 0;
        v1.mScrolled = v0; // boolean
        v0 = v1.this$0; // androidx.recyclerview.widget.SnapHelper
        androidx.recyclerview.widget.SnapHelper.snapToTargetExistingView(v0);
        return;
    }

    public void method_32066() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        if (v3 != null) goto L_0018;
        if (v4 == null) goto L_001e;
        v0 = 1;
        v1.mScrolled = v0; // boolean
        return;
    }

}

// --- Inner/Anonymous class: SnapHelper$2 ---
// Decompiled from: Landroidx/recyclerview/widget/SnapHelper$2;
 class SnapHelper$2 extends androidx.recyclerview.widget.LinearSmoothScroller {


    // --- Instance Fields ---
    final androidx.recyclerview.widget.SnapHelper this$0;

     void 2(androidx.recyclerview.widget.SnapHelper p0, android.content.Context p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0.this$0 = v1; // androidx.recyclerview.widget.SnapHelper
        v0 = /* new androidx.recyclerview.widget.LinearSmoothScroller(v2); */ androidx.recyclerview.widget.LinearSmoothScroller.<init>(v0, v2);
        return;
    }

    protected void method_32071() {
        v2 = this;
        v3 = v8;
        v0 = v3.densityDpi; // int
        v0 = (float) v0;
        v1 = 100.0f; // 0x42c80000
        v1 /= v0;
        return v1;
    }

    protected void method_32073() {
        v5 = this;
        v6 = v13;
        v7 = v14;
        v8 = v15;
        v0 = v5.this$0; // androidx.recyclerview.widget.SnapHelper
        v0 = v0.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        if (v0 != null) goto L_001e;
        return;
        v0 = v5.this$0; // androidx.recyclerview.widget.SnapHelper
        v1 = v0.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getLayoutManager -> androidx.recyclerview.widget.RecyclerView$LayoutManager
        result = androidx.recyclerview.widget.RecyclerView.getLayoutManager(v1);
        v1 = result;
        // virtual: androidx.recyclerview.widget.SnapHelper.calculateDistanceToFinalSnap -> int[]
        result = androidx.recyclerview.widget.SnapHelper.calculateDistanceToFinalSnap(v0, v1, v6);
        v0 = result;
        v1 = 0;
        v1 = v0[v0];
        v2 = 1;
        v2 = v0[v0];
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v1);
        v3 = result;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v2);
        v4 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v4);
        v3 = result;
        // virtual: androidx.recyclerview.widget.SnapHelper$2.calculateTimeForDeceleration -> int
        result = androidx.recyclerview.widget.SnapHelper$2.calculateTimeForDeceleration(v5, v3);
        v3 = result;
        if (v3 <= 0) goto L_0070;
        v4 = v5.mDecelerateInterpolator; // android.view.animation.DecelerateInterpolator
        androidx.recyclerview.widget.RecyclerView$SmoothScroller$Action.update(v8, v1, v2, v3, v4);
        return;
    }

}
