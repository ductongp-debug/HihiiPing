package androidx.core.app;

// Decompiled from: Landroidx/core/app/FrameMetricsAggregator;
public class FrameMetricsAggregator {

    // --- Static Fields ---
    public static final int ANIMATION_DURATION;
    public static final int ANIMATION_INDEX;
    public static final int COMMAND_DURATION;
    public static final int COMMAND_INDEX;
    private static final boolean DBG;
    public static final int DELAY_DURATION;
    public static final int DELAY_INDEX;
    public static final int DRAW_DURATION;
    public static final int DRAW_INDEX;
    public static final int EVERY_DURATION;
    public static final int INPUT_DURATION;
    public static final int INPUT_INDEX;
    private static final int LAST_INDEX;
    public static final int LAYOUT_MEASURE_DURATION;
    public static final int LAYOUT_MEASURE_INDEX;
    public static final int SWAP_DURATION;
    public static final int SWAP_INDEX;
    public static final int SYNC_DURATION;
    public static final int SYNC_INDEX;
    private static java.lang.String TAG;
    public static final int TOTAL_DURATION;
    public static final int TOTAL_INDEX;

    // --- Instance Fields ---
    private androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl mInstance;

    static {
        v0 = "FrameMetrics";
        androidx.core.app.FrameMetricsAggregator.TAG = v0; // static java.lang.String
        return;
    }

    public void FrameMetricsAggregator() {
        v1 = this;
        v0 = 1;
        v1 = /* new androidx.core.app.FrameMetricsAggregator(v0); */ androidx.core.app.FrameMetricsAggregator.<init>(v1, v0);
        return;
    }

    public void FrameMetricsAggregator(int p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_002a;
        v0 = new androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl();
        v0 = /* new androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl(v3); */ androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl.<init>(v0, v3);
        v2.mInstance = v0; // androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl
        goto L_0038;
        v0 = new androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl();
        v0 = /* new androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl(); */ androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl.<init>(v0);
        v2.mInstance = v0; // androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl
        return;
    }

    public android.view.View getAppBarChildOnOffset(com.google.android.material.appbar.AppBarLayout p0, int p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mInstance; // androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl
        androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl.add(v0, v2);
        return;
    }

    public int getChildIndexOnOffset(com.google.android.material.appbar.AppBarLayout p0, int p1) {
        v1 = this;
        v0 = v1.mInstance; // androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl
        // virtual: androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl.getMetrics -> android.util.SparseIntArray[]
        result = androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl.getMetrics(v0);
        v0 = result;
        return v0;
    }

    public int getLeftAndRightOffset() {
        v1 = this;
        v2 = v7;
        v0 = v1.mInstance; // androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl
        // virtual: androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl.remove -> android.util.SparseIntArray[]
        result = androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl.remove(v0, v2);
        v0 = result;
        return v0;
    }

    public int getMaxDragOffset(android.view.View p0) {
        v1 = this;
        v0 = v1.mInstance; // androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl
        // virtual: androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl.reset -> android.util.SparseIntArray[]
        result = androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl.reset(v0);
        v0 = result;
        return v0;
    }

    public int getMaxDragOffset(com.google.android.material.appbar.AppBarLayout p0) {
        v1 = this;
        v0 = v1.mInstance; // androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl
        // virtual: androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl.stop -> android.util.SparseIntArray[]
        result = androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl.stop(v0);
        v0 = result;
        return v0;
    }

}
