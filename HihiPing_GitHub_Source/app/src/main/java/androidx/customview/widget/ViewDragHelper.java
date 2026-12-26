package androidx.customview.widget;

// Decompiled from: Landroidx/customview/widget/ViewDragHelper;
public class ViewDragHelper {

    // --- Static Fields ---
    private static final int BASE_SETTLE_DURATION;
    public static final int DIRECTION_ALL;
    public static final int DIRECTION_HORIZONTAL;
    public static final int DIRECTION_VERTICAL;
    public static final int EDGE_ALL;
    public static final int EDGE_BOTTOM;
    public static final int EDGE_LEFT;
    public static final int EDGE_RIGHT;
    private static final int EDGE_SIZE;
    public static final int EDGE_TOP;
    public static final int INVALID_POINTER;
    private static final int MAX_SETTLE_DURATION;
    public static final int STATE_DRAGGING;
    public static final int STATE_IDLE;
    public static final int STATE_SETTLING;
    private static java.lang.String TAG;
    private static final android.view.animation.Interpolator sInterpolator;

    // --- Instance Fields ---
    private int mActivePointerId;
    private final androidx.customview.widget.ViewDragHelper$Callback mCallback;
    private android.view.View mCapturedView;
    private int mDragState;
    private int[] mEdgeDragsInProgress;
    private int[] mEdgeDragsLocked;
    private int mEdgeSize;
    private int[] mInitialEdgesTouched;
    private float[] mInitialMotionX;
    private float[] mInitialMotionY;
    private float[] mLastMotionX;
    private float[] mLastMotionY;
    private float mMaxVelocity;
    private float mMinVelocity;
    private final android.view.ViewGroup mParentView;
    private int mPointersDown;
    private boolean mReleaseInProgress;
    private android.widget.OverScroller mScroller;
    private final java.lang.Runnable mSetIdleRunnable;
    private int mTouchSlop;
    private int mTrackingEdges;
    private android.view.VelocityTracker mVelocityTracker;

    static {
        v0 = "ViewDragHelper";
        androidx.customview.widget.ViewDragHelper.TAG = v0; // static java.lang.String
        v0 = new androidx.customview.widget.ViewDragHelper$1();
        v0 = /* new androidx.customview.widget.ViewDragHelper$1(); */ androidx.customview.widget.ViewDragHelper$1.<init>(v0);
        androidx.customview.widget.ViewDragHelper.sInterpolator = v0; // static android.view.animation.Interpolator
        return;
    }

    private void ViewDragHelper(android.content.Context p0, android.view.ViewGroup p1, androidx.customview.widget.ViewDragHelper$Callback p2) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v4 = /* new java.lang.Object(); */ java.lang.Object.<init>(v4);
        v0 = -1;
        v4.mActivePointerId = v0; // int
        v0 = new androidx.customview.widget.ViewDragHelper$2();
        v0 = /* new androidx.customview.widget.ViewDragHelper$2(v4); */ androidx.customview.widget.ViewDragHelper$2.<init>(v0, v4);
        v4.mSetIdleRunnable = v0; // java.lang.Runnable
        if (v6 == null) goto L_00b8;
        if (v7 == null) goto L_00a6;
        v4.mParentView = v6; // android.view.ViewGroup
        v4.mCallback = v7; // androidx.customview.widget.ViewDragHelper$Callback
        // static: android.view.ViewConfiguration.get -> android.view.ViewConfiguration
        result = android.view.ViewConfiguration.get(v5);
        v0 = result;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v5);
        v1 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v1);
        v1 = result;
        v1 = v1.density; // float
        v2 = 20.0f; // 0x41a00000
        v2 = v2 * v1;
        v3 = 0.5f; // 0x3f000000
        v2 += v3;
        v2 = (int) v2;
        v4.mEdgeSize = v2; // int
        // virtual: android.view.ViewConfiguration.getScaledTouchSlop -> int
        result = android.view.ViewConfiguration.getScaledTouchSlop(v0);
        v2 = result;
        v4.mTouchSlop = v2; // int
        // virtual: android.view.ViewConfiguration.getScaledMaximumFlingVelocity -> int
        result = android.view.ViewConfiguration.getScaledMaximumFlingVelocity(v0);
        v2 = result;
        v2 = (float) v2;
        v4.mMaxVelocity = v2; // float
        // virtual: android.view.ViewConfiguration.getScaledMinimumFlingVelocity -> int
        result = android.view.ViewConfiguration.getScaledMinimumFlingVelocity(v0);
        v2 = result;
        v2 = (float) v2;
        v4.mMinVelocity = v2; // float
        v2 = new android.widget.OverScroller();
        v3 = androidx.customview.widget.ViewDragHelper.sInterpolator; // static android.view.animation.Interpolator
        v2 = /* new android.widget.OverScroller(v5, v3); */ android.widget.OverScroller.<init>(v2, v5, v3);
        v4.mScroller = v2; // android.widget.OverScroller
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Callback may not be null";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Parent view may not be null";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    private boolean checkNewEdgeDrag(float p0, float p1, int p2, int p3) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v6);
        v0 = result;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v7);
        v1 = result;
        v2 = v5.mInitialEdgesTouched; // int[]
        v2 = v0[v2];
        v2 &= v9;
        v3 = 0;
        if (v2 != v9) goto L_00c4;
        v2 = v5.mTrackingEdges; // int
        v2 &= v9;
        if (v2 == null) goto L_00c4;
        v2 = v5.mEdgeDragsLocked; // int[]
        v2 = v0[v2];
        v2 &= v9;
        if (v2 == v9) goto L_00c4;
        v2 = v5.mEdgeDragsInProgress; // int[]
        v2 = v0[v2];
        v2 &= v9;
        if (v2 == v9) goto L_00c4;
        v2 = v5.mTouchSlop; // int
        v4 = (float) v2;
        v4 = cmpg-float(v0, v4);
        if (v4 > 0) goto L_0074;
        v2 = (float) v2;
        v2 = cmpg-float(v1, v2);
        if (v2 > 0) goto L_0074;
        goto L_00c4;
        v2 = 0.5f; // 0x3f000000
        v2 = v2 * v1;
        v2 = cmpg-float(v0, v2);
        if (v2 >= 0) goto L_00a4;
        v2 = v5.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        // virtual: androidx.customview.widget.ViewDragHelper$Callback.onEdgeLock -> boolean
        result = androidx.customview.widget.ViewDragHelper$Callback.onEdgeLock(v2, v9);
        v2 = result;
        if (v2 == null) goto L_00a4;
        v2 = v5.mEdgeDragsLocked; // int[]
        v4 = v0[v2];
        v4 |= v9;
        v0[v2] = v4;
        return v3;
        v2 = v5.mEdgeDragsInProgress; // int[]
        v2 = v0[v2];
        v2 &= v9;
        if (v2 != null) goto L_00c2;
        v2 = v5.mTouchSlop; // int
        v2 = (float) v2;
        v2 = cmpl-float(v0, v2);
        if (v2 <= 0) goto L_00c2;
        v3 = 1;
        return v3;
        return v3;
    }

    private boolean checkTouchSlop(android.view.View p0, float p1, float p2) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v0 = 0;
        if (v7 != null) goto L_0018;
        return v0;
        v1 = v6.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        // virtual: androidx.customview.widget.ViewDragHelper$Callback.getViewHorizontalDragRange -> int
        result = androidx.customview.widget.ViewDragHelper$Callback.getViewHorizontalDragRange(v1, v7);
        v1 = result;
        v2 = 1;
        if (v1 <= 0) goto L_002e;
        v1 = 1;
        goto L_0030;
        v1 = 0;
        v3 = v6.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        // virtual: androidx.customview.widget.ViewDragHelper$Callback.getViewVerticalDragRange -> int
        result = androidx.customview.widget.ViewDragHelper$Callback.getViewVerticalDragRange(v3, v7);
        v3 = result;
        if (v3 <= 0) goto L_0044;
        v3 = 1;
        goto L_0046;
        v3 = 0;
        if (v1 == null) goto L_006e;
        if (v3 == null) goto L_006e;
        v4 = v8 * v8;
        v5 = v9 * v9;
        v4 += v5;
        v5 = v6.mTouchSlop; // int
        v5 = v5 * v5;
        v5 = (float) v5;
        v4 = cmpl-float(v4, v5);
        if (v4 <= 0) goto L_006c;
        v0 = 1;
        return v0;
        if (v1 == null) goto L_008c;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v8);
        v4 = result;
        v5 = v6.mTouchSlop; // int
        v5 = (float) v5;
        v4 = cmpl-float(v4, v5);
        if (v4 <= 0) goto L_008a;
        v0 = 1;
        return v0;
        if (v3 == null) goto L_00aa;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v9);
        v4 = result;
        v5 = v6.mTouchSlop; // int
        v5 = (float) v5;
        v4 = cmpl-float(v4, v5);
        if (v4 <= 0) goto L_00a8;
        v0 = 1;
        return v0;
        return v0;
    }

    private float clampMag(float p0, float p1, float p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v4);
        v0 = result;
        v1 = 0;
        v2 = cmpg-float(v0, v5);
        if (v2 >= 0) goto L_0024;
        return v1;
        v2 = cmpl-float(v0, v6);
        if (v2 <= 0) goto L_003c;
        v1 = cmpl-float(v4, v1);
        if (v1 <= 0) goto L_0038;
        v1 = v6;
        goto L_003a;
        v1 = -v6;
        return v1;
        return v4;
    }

    private int clampMag(int p0, int p1, int p2) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v3);
        v0 = result;
        if (v0 >= v4) goto L_0020;
        v1 = 0;
        return v1;
        if (v0 <= v5) goto L_0030;
        if (v3 <= 0) goto L_002c;
        v1 = v5;
        goto L_002e;
        v1 = -v5;
        return v1;
        return v3;
    }

    private void clearMotionHistory() {
        v2 = this;
        v0 = v2.mInitialMotionX; // float[]
        if (v0 != null) goto L_000e;
        return;
        v1 = 0;
        java.util.Arrays.fill(v0, v1);
        v0 = v2.mInitialMotionY; // float[]
        java.util.Arrays.fill(v0, v1);
        v0 = v2.mLastMotionX; // float[]
        java.util.Arrays.fill(v0, v1);
        v0 = v2.mLastMotionY; // float[]
        java.util.Arrays.fill(v0, v1);
        v0 = v2.mInitialEdgesTouched; // int[]
        v1 = 0;
        java.util.Arrays.fill(v0, v1);
        v0 = v2.mEdgeDragsInProgress; // int[]
        java.util.Arrays.fill(v0, v1);
        v0 = v2.mEdgeDragsLocked; // int[]
        java.util.Arrays.fill(v0, v1);
        v2.mPointersDown = v1; // int
        return;
    }

    private void clearMotionHistory(int p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mInitialMotionX; // float[]
        if (v0 == null) goto L_006c;
        // virtual: androidx.customview.widget.ViewDragHelper.isPointerDown -> boolean
        result = androidx.customview.widget.ViewDragHelper.isPointerDown(v2, v3);
        v0 = result;
        if (v0 != null) goto L_001e;
        goto L_006c;
        v0 = v2.mInitialMotionX; // float[]
        v1 = 0;
        v0[v0] = v1;
        v0 = v2.mInitialMotionY; // float[]
        v0[v0] = v1;
        v0 = v2.mLastMotionX; // float[]
        v0[v0] = v1;
        v0 = v2.mLastMotionY; // float[]
        v0[v0] = v1;
        v0 = v2.mInitialEdgesTouched; // int[]
        v1 = 0;
        v0[v0] = v1;
        v0 = v2.mEdgeDragsInProgress; // int[]
        v0[v0] = v1;
        v0 = v2.mEdgeDragsLocked; // int[]
        v0[v0] = v1;
        v0 = v2.mPointersDown; // int
        v1 = 1;
        v1 <<= v3;
        v1 = ~v1;
        v0 &= v1;
        v2.mPointersDown = v0; // int
        return;
        return;
    }

    private int computeAxisDuration(int p0, int p1, int p2) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        if (v8 != null) goto L_0018;
        v0 = 0;
        return v0;
        v0 = v7.mParentView; // android.view.ViewGroup
        // virtual: android.view.ViewGroup.getWidth -> int
        result = android.view.ViewGroup.getWidth(v0);
        v0 = result;
        v1 = v0 / 2;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v8);
        v2 = result;
        v2 = (float) v2;
        v3 = (float) v0;
        v2 /= v3;
        v3 = 1.0f; // 0x3f800000
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v3, v2);
        v2 = result;
        v4 = (float) v1;
        v5 = (float) v1;
        // direct: androidx.customview.widget.ViewDragHelper.distanceInfluenceForSnapDuration -> float
        result = androidx.customview.widget.ViewDragHelper.distanceInfluenceForSnapDuration(v7, v2);
        v6 = result;
        v5 = v5 * v6;
        v4 += v5;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v9);
        v9 = result;
        if (v9 <= 0) goto L_0084;
        v3 = 1000.0f; // 0x447a0000
        v5 = (float) v9;
        v5 = v4 / v5;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v5);
        v5 = result;
        v5 = v5 * v3;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v5);
        v3 = result;
        v3 = v3 * 4;
        goto L_009e;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v8);
        v5 = result;
        v5 = (float) v5;
        v6 = (float) v10;
        v5 /= v6;
        v3 += v5;
        v6 = 256.0f; // 0x43800000
        v3 = v3 * v6;
        v3 = (int) v3;
        v5 = 600;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v3, v5);
        v5 = result;
        return v5;
    }

    private int computeSettleDuration(android.view.View p0, int p1, int p2, int p3, int p4) {
        v16 = this;
        v17 = p0;
        v18 = p1;
        v19 = p2;
        v20 = p3;
        v21 = p4;
        v0 = v16;
        v1 = v17;
        v2 = v0.mMinVelocity; // float
        v2 = (int) v2;
        v3 = v0.mMaxVelocity; // float
        v3 = (int) v3;
        v4 = v20;
        // direct: androidx.customview.widget.ViewDragHelper.clampMag -> int
        result = androidx.customview.widget.ViewDragHelper.clampMag(v0, v4, v2, v3);
        v2 = result;
        v3 = v0.mMinVelocity; // float
        v3 = (int) v3;
        v4 = v0.mMaxVelocity; // float
        v4 = (int) v4;
        v5 = v21;
        // direct: androidx.customview.widget.ViewDragHelper.clampMag -> int
        result = androidx.customview.widget.ViewDragHelper.clampMag(v0, v5, v3, v4);
        v3 = result;
        result = java.lang.Math.abs(v18); // int
        v4 = result;
        result = java.lang.Math.abs(v19); // int
        v5 = result;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v2);
        v6 = result;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v3);
        v7 = result;
        v8 = v6 + v7;
        v9 = v4 + v5;
        if (v2 == null) goto L_0082;
        v10 = (float) v6;
        v11 = (float) v8;
        goto L_0086;
        v10 = (float) v4;
        v11 = (float) v9;
        v10 /= v11;
        if (v3 == null) goto L_0092;
        v11 = (float) v7;
        v12 = (float) v8;
        goto L_0096;
        v11 = (float) v5;
        v12 = (float) v9;
        v11 /= v12;
        v12 = v0.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        // virtual: androidx.customview.widget.ViewDragHelper$Callback.getViewHorizontalDragRange -> int
        result = androidx.customview.widget.ViewDragHelper$Callback.getViewHorizontalDragRange(v12, v1);
        v12 = result;
        v13 = v18;
        // direct: androidx.customview.widget.ViewDragHelper.computeAxisDuration -> int
        result = androidx.customview.widget.ViewDragHelper.computeAxisDuration(v0, v13, v2, v12);
        v12 = result;
        v14 = v0.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        // virtual: androidx.customview.widget.ViewDragHelper$Callback.getViewVerticalDragRange -> int
        result = androidx.customview.widget.ViewDragHelper$Callback.getViewVerticalDragRange(v14, v1);
        v14 = result;
        v15 = v19;
        // direct: androidx.customview.widget.ViewDragHelper.computeAxisDuration -> int
        result = androidx.customview.widget.ViewDragHelper.computeAxisDuration(v0, v15, v3, v14);
        v14 = result;
        v0 = (float) v12;
        v0 = v0 * v10;
        v1 = (float) v14;
        v1 = v1 * v11;
        v0 += v1;
        v0 = (int) v0;
        return v0;
    }

    public static androidx.customview.widget.ViewDragHelper create(android.view.ViewGroup p0, float p1, androidx.customview.widget.ViewDragHelper$Callback p2) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        // static: androidx.customview.widget.ViewDragHelper.create -> androidx.customview.widget.ViewDragHelper
        result = androidx.customview.widget.ViewDragHelper.create(v3, v5);
        v0 = result;
        v1 = v0.mTouchSlop; // int
        v1 = (float) v1;
        v2 = 1.0f; // 0x3f800000
        v2 /= v4;
        v1 = v1 * v2;
        v1 = (int) v1;
        v0.mTouchSlop = v1; // int
        return v0;
    }

    public static androidx.customview.widget.ViewDragHelper create(android.view.ViewGroup p0, androidx.customview.widget.ViewDragHelper$Callback p1) {
        v2 = p0;
        v3 = p1;
        v0 = new androidx.customview.widget.ViewDragHelper();
        // virtual: android.view.ViewGroup.getContext -> android.content.Context
        result = android.view.ViewGroup.getContext(v2);
        v1 = result;
        v0 = /* new androidx.customview.widget.ViewDragHelper(v1, v2, v3); */ androidx.customview.widget.ViewDragHelper.<init>(v0, v1, v2, v3);
        return v0;
    }

    private void dispatchViewReleased(float p0, float p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v0 = 1;
        v3.mReleaseInProgress = v0; // boolean
        v1 = v3.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        v2 = v3.mCapturedView; // android.view.View
        androidx.customview.widget.ViewDragHelper$Callback.onViewReleased(v1, v2, v4, v5);
        v1 = 0;
        v3.mReleaseInProgress = v1; // boolean
        v2 = v3.mDragState; // int
        if (v2 != v0) goto L_0034;
        androidx.customview.widget.ViewDragHelper.setDragState(v3, v1);
        return;
    }

    private float distanceInfluenceForSnapDuration(float p0) {
        v2 = this;
        v3 = p0;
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

    private void dragTo(int p0, int p1, int p2, int p3) {
        v16 = this;
        v17 = p0;
        v18 = p1;
        v19 = p2;
        v20 = p3;
        v0 = v16;
        v1 = v19;
        v2 = v20;
        v3 = v17;
        v4 = v18;
        v5 = v0.mCapturedView; // android.view.View
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v5);
        v5 = result;
        v6 = v0.mCapturedView; // android.view.View
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v6);
        v6 = result;
        if (v1 == null) goto L_0068;
        v7 = v0.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        v8 = v0.mCapturedView; // android.view.View
        v9 = v17;
        // virtual: androidx.customview.widget.ViewDragHelper$Callback.clampViewPositionHorizontal -> int
        result = androidx.customview.widget.ViewDragHelper$Callback.clampViewPositionHorizontal(v7, v8, v9, v1);
        v3 = result;
        v7 = v0.mCapturedView; // android.view.View
        v8 = v3 - v5;
        androidx.core.view.ViewCompat.offsetLeftAndRight(v7, v8);
        goto L_006c;
        v9 = v17;
        if (v2 == null) goto L_0094;
        v7 = v0.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        v8 = v0.mCapturedView; // android.view.View
        v15 = v18;
        // virtual: androidx.customview.widget.ViewDragHelper$Callback.clampViewPositionVertical -> int
        result = androidx.customview.widget.ViewDragHelper$Callback.clampViewPositionVertical(v7, v8, v15, v2);
        v4 = result;
        v7 = v0.mCapturedView; // android.view.View
        v8 = v4 - v6;
        androidx.core.view.ViewCompat.offsetTopAndBottom(v7, v8);
        goto L_0098;
        v15 = v18;
        if (v1 != null) goto L_00a0;
        if (v2 == null) goto L_00be;
        v7 = v3 - v5;
        v8 = v4 - v6;
        v10 = v0.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        v11 = v0.mCapturedView; // android.view.View
        v12 = v3;
        v13 = v4;
        v14 = v7;
        v15 = v8;
        androidx.customview.widget.ViewDragHelper$Callback.onViewPositionChanged(v10, v11, v12, v13, v14, v15);
        return;
    }

    private void ensureMotionHistorySizeForId(int p0) {
        v10 = this;
        v11 = p0;
        v0 = v10.mInitialMotionX; // float[]
        if (v0 == null) goto L_0016;
        v1 = v0.length;
        if (v1 > v11) goto L_00c0;
        v1 = v11 + 1;
        v1 = new float[v1];
        v2 = v11 + 1;
        v2 = new float[v2];
        v3 = v11 + 1;
        v3 = new float[v3];
        v4 = v11 + 1;
        v4 = new float[v4];
        v5 = v11 + 1;
        v5 = new int[v5];
        v6 = v11 + 1;
        v6 = new int[v6];
        v7 = v11 + 1;
        v7 = new int[v7];
        if (v0 == null) goto L_00a4;
        v8 = v0.length;
        v9 = 0;
        java.lang.System.arraycopy(v0, v9, v1, v9, v8);
        v0 = v10.mInitialMotionY; // float[]
        v8 = v0.length;
        java.lang.System.arraycopy(v0, v9, v2, v9, v8);
        v0 = v10.mLastMotionX; // float[]
        v8 = v0.length;
        java.lang.System.arraycopy(v0, v9, v3, v9, v8);
        v0 = v10.mLastMotionY; // float[]
        v8 = v0.length;
        java.lang.System.arraycopy(v0, v9, v4, v9, v8);
        v0 = v10.mInitialEdgesTouched; // int[]
        v8 = v0.length;
        java.lang.System.arraycopy(v0, v9, v5, v9, v8);
        v0 = v10.mEdgeDragsInProgress; // int[]
        v8 = v0.length;
        java.lang.System.arraycopy(v0, v9, v6, v9, v8);
        v0 = v10.mEdgeDragsLocked; // int[]
        v8 = v0.length;
        java.lang.System.arraycopy(v0, v9, v7, v9, v8);
        v10.mInitialMotionX = v1; // float[]
        v10.mInitialMotionY = v2; // float[]
        v10.mLastMotionX = v3; // float[]
        v10.mLastMotionY = v4; // float[]
        v10.mInitialEdgesTouched = v5; // int[]
        v10.mEdgeDragsInProgress = v6; // int[]
        v10.mEdgeDragsLocked = v7; // int[]
        return;
    }

    private boolean forceSettleCapturedViewAt(int p0, int p1, int p2, int p3) {
        v11 = this;
        v12 = p0;
        v13 = p1;
        v14 = p2;
        v15 = p3;
        v0 = v11.mCapturedView; // android.view.View
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v0);
        v0 = result;
        v1 = v11.mCapturedView; // android.view.View
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v1);
        v7 = result;
        v8 = v12 - v0;
        v9 = v13 - v7;
        if (v8 != null) goto L_0050;
        if (v9 != null) goto L_0050;
        v1 = v11.mScroller; // android.widget.OverScroller
        android.widget.OverScroller.abortAnimation(v1);
        v1 = 0;
        androidx.customview.widget.ViewDragHelper.setDragState(v11, v1);
        return v1;
        v2 = v11.mCapturedView; // android.view.View
        v1 = v11;
        v3 = v8;
        v4 = v9;
        v5 = v14;
        v6 = v15;
        result = androidx.customview.widget.ViewDragHelper.computeSettleDuration(v1, v2, v3, v4, v5, v6); // int
        v10 = result;
        v1 = v11.mScroller; // android.widget.OverScroller
        v2 = v0;
        v3 = v7;
        v4 = v8;
        v5 = v9;
        v6 = v10;
        android.widget.OverScroller.startScroll(v1, v2, v3, v4, v5, v6);
        v1 = 2;
        androidx.customview.widget.ViewDragHelper.setDragState(v11, v1);
        v1 = 1;
        return v1;
    }

    private int getEdgesTouched(int p0, int p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v0 = 0;
        v1 = v3.mParentView; // android.view.ViewGroup
        // virtual: android.view.ViewGroup.getLeft -> int
        result = android.view.ViewGroup.getLeft(v1);
        v1 = result;
        v2 = v3.mEdgeSize; // int
        v1 += v2;
        if (v4 >= v1) goto L_0028;
        v0 = v0 | 1;
        v1 = v3.mParentView; // android.view.ViewGroup
        // virtual: android.view.ViewGroup.getTop -> int
        result = android.view.ViewGroup.getTop(v1);
        v1 = result;
        v2 = v3.mEdgeSize; // int
        v1 += v2;
        if (v5 >= v1) goto L_0042;
        v0 = v0 | 4;
        v1 = v3.mParentView; // android.view.ViewGroup
        // virtual: android.view.ViewGroup.getRight -> int
        result = android.view.ViewGroup.getRight(v1);
        v1 = result;
        v2 = v3.mEdgeSize; // int
        v1 -= v2;
        if (v4 <= v1) goto L_005c;
        v0 = v0 | 2;
        v1 = v3.mParentView; // android.view.ViewGroup
        // virtual: android.view.ViewGroup.getBottom -> int
        result = android.view.ViewGroup.getBottom(v1);
        v1 = result;
        v2 = v3.mEdgeSize; // int
        v1 -= v2;
        if (v5 <= v1) goto L_0076;
        v0 = v0 | 8;
        return v0;
    }

    private boolean isValidPointerForActionMove(int p0) {
        v2 = this;
        v3 = p0;
        // virtual: androidx.customview.widget.ViewDragHelper.isPointerDown -> boolean
        result = androidx.customview.widget.ViewDragHelper.isPointerDown(v2, v3);
        v0 = result;
        if (v0 != null) goto L_006c;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "Ignoring pointerId=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        v1 = " because ACTION_DOWN was not received ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = "for this pointer before ACTION_MOVE. It likely happened because ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = " ViewDragHelper did not receive all the events in the event stream.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "ViewDragHelper";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0);
        v0 = 0;
        return v0;
        v0 = 1;
        return v0;
    }

    private void releaseViewForPointerUp() {
        v4 = this;
        v0 = v4.mVelocityTracker; // android.view.VelocityTracker
        v1 = v4.mMaxVelocity; // float
        v2 = 1000;
        android.view.VelocityTracker.computeCurrentVelocity(v0, v2, v1);
        v0 = v4.mVelocityTracker; // android.view.VelocityTracker
        v1 = v4.mActivePointerId; // int
        // virtual: android.view.VelocityTracker.getXVelocity -> float
        result = android.view.VelocityTracker.getXVelocity(v0, v1);
        v0 = result;
        v1 = v4.mMinVelocity; // float
        v2 = v4.mMaxVelocity; // float
        // direct: androidx.customview.widget.ViewDragHelper.clampMag -> float
        result = androidx.customview.widget.ViewDragHelper.clampMag(v4, v0, v1, v2);
        v0 = result;
        v1 = v4.mVelocityTracker; // android.view.VelocityTracker
        v2 = v4.mActivePointerId; // int
        // virtual: android.view.VelocityTracker.getYVelocity -> float
        result = android.view.VelocityTracker.getYVelocity(v1, v2);
        v1 = result;
        v2 = v4.mMinVelocity; // float
        v3 = v4.mMaxVelocity; // float
        // direct: androidx.customview.widget.ViewDragHelper.clampMag -> float
        result = androidx.customview.widget.ViewDragHelper.clampMag(v4, v1, v2, v3);
        v1 = result;
        androidx.customview.widget.ViewDragHelper.dispatchViewReleased(v4, v0, v1);
        return;
    }

    private void reportNewEdgeDrags(float p0, float p1, int p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v0 = 0;
        v1 = 1;
        // direct: androidx.customview.widget.ViewDragHelper.checkNewEdgeDrag -> boolean
        result = androidx.customview.widget.ViewDragHelper.checkNewEdgeDrag(v3, v4, v5, v6, v1);
        v1 = result;
        if (v1 == null) goto L_0024;
        v0 = v0 | 1;
        v1 = 4;
        // direct: androidx.customview.widget.ViewDragHelper.checkNewEdgeDrag -> boolean
        result = androidx.customview.widget.ViewDragHelper.checkNewEdgeDrag(v3, v5, v4, v6, v1);
        v1 = result;
        if (v1 == null) goto L_0036;
        v0 = v0 | 4;
        v1 = 2;
        // direct: androidx.customview.widget.ViewDragHelper.checkNewEdgeDrag -> boolean
        result = androidx.customview.widget.ViewDragHelper.checkNewEdgeDrag(v3, v4, v5, v6, v1);
        v1 = result;
        if (v1 == null) goto L_0048;
        v0 = v0 | 2;
        v1 = 8;
        // direct: androidx.customview.widget.ViewDragHelper.checkNewEdgeDrag -> boolean
        result = androidx.customview.widget.ViewDragHelper.checkNewEdgeDrag(v3, v5, v4, v6, v1);
        v1 = result;
        if (v1 == null) goto L_005c;
        v0 = v0 | 8;
        if (v0 == null) goto L_0078;
        v1 = v3.mEdgeDragsInProgress; // int[]
        v2 = v0[v1];
        v2 |= v0;
        v0[v1] = v2;
        v1 = v3.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        androidx.customview.widget.ViewDragHelper$Callback.onEdgeDragStarted(v1, v0, v6);
        return;
    }

    private void saveInitialMotion(float p0, float p1, int p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        androidx.customview.widget.ViewDragHelper.ensureMotionHistorySizeForId(v3, v6);
        v0 = v3.mInitialMotionX; // float[]
        v1 = v3.mLastMotionX; // float[]
        v0[v1] = v4;
        v0[v0] = v4;
        v0 = v3.mInitialMotionY; // float[]
        v1 = v3.mLastMotionY; // float[]
        v0[v1] = v5;
        v0[v0] = v5;
        v0 = v3.mInitialEdgesTouched; // int[]
        v1 = (int) v4;
        v2 = (int) v5;
        // direct: androidx.customview.widget.ViewDragHelper.getEdgesTouched -> int
        result = androidx.customview.widget.ViewDragHelper.getEdgesTouched(v3, v1, v2);
        v1 = result;
        v0[v0] = v1;
        v0 = v3.mPointersDown; // int
        v1 = 1;
        v1 <<= v6;
        v0 |= v1;
        v3.mPointersDown = v0; // int
        return;
    }

    private void saveLastMotion(android.view.MotionEvent p0) {
        v6 = this;
        v7 = p0;
        // virtual: android.view.MotionEvent.getPointerCount -> int
        result = android.view.MotionEvent.getPointerCount(v7);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0052;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v7, v1);
        v2 = result;
        // direct: androidx.customview.widget.ViewDragHelper.isValidPointerForActionMove -> boolean
        result = androidx.customview.widget.ViewDragHelper.isValidPointerForActionMove(v6, v2);
        v3 = result;
        if (v3 != null) goto L_002c;
        goto L_004c;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v7, v1);
        v3 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v7, v1);
        v4 = result;
        v5 = v6.mLastMotionX; // float[]
        v0[v5] = v3;
        v5 = v6.mLastMotionY; // float[]
        v0[v5] = v4;
        v1 = v1 + 1;
        goto L_0012;
        return;
    }

    public void method_24845() {
        v10 = this;
        androidx.customview.widget.ViewDragHelper.cancel(v10);
        v0 = v10.mDragState; // int
        v1 = 2;
        if (v0 != v1) goto L_0068;
        v0 = v10.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.getCurrX -> int
        result = android.widget.OverScroller.getCurrX(v0);
        v0 = result;
        v1 = v10.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.getCurrY -> int
        result = android.widget.OverScroller.getCurrY(v1);
        v1 = result;
        v2 = v10.mScroller; // android.widget.OverScroller
        android.widget.OverScroller.abortAnimation(v2);
        v2 = v10.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.getCurrX -> int
        result = android.widget.OverScroller.getCurrX(v2);
        v2 = result;
        v3 = v10.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.getCurrY -> int
        result = android.widget.OverScroller.getCurrY(v3);
        v9 = result;
        v3 = v10.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        v4 = v10.mCapturedView; // android.view.View
        v7 = v2 - v0;
        v8 = v9 - v1;
        v5 = v2;
        v6 = v9;
        androidx.customview.widget.ViewDragHelper$Callback.onViewPositionChanged(v3, v4, v5, v6, v7, v8);
        v0 = 0;
        androidx.customview.widget.ViewDragHelper.setDragState(v10, v0);
        return;
    }

    protected void method_24846() {
        v15 = this;
        v16 = v26;
        v17 = v27;
        v18 = v28;
        v19 = v29;
        v20 = v30;
        v21 = v31;
        v0 = v16;
        v1 = (v0 instanceof android.view.ViewGroup) ? 1 : 0;
        v2 = 1;
        if (v1 == null) goto L_00da;
        v1 = v0;
        v1 = (android.view.ViewGroup) v0;
        result = android.view.View.getScrollX(v16); // int
        v3 = result;
        result = android.view.View.getScrollY(v16); // int
        v4 = result;
        // virtual: android.view.ViewGroup.getChildCount -> int
        result = android.view.ViewGroup.getChildCount(v1);
        v5 = result;
        v6 = v5 + -1;
        if (v6 < 0) goto L_00da;
        // virtual: android.view.ViewGroup.getChildAt -> android.view.View
        result = android.view.ViewGroup.getChildAt(v1, v6);
        v14 = result;
        v7 = v20 + v3;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v14);
        v8 = result;
        if (v7 < v8) goto L_00d4;
        v7 = v20 + v3;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v14);
        v8 = result;
        if (v7 >= v8) goto L_00d4;
        v7 = v21 + v4;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v14);
        v8 = result;
        if (v7 < v8) goto L_00d4;
        v7 = v21 + v4;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v14);
        v8 = result;
        if (v7 >= v8) goto L_00d4;
        v9 = 1;
        v7 = v20 + v3;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v14);
        v8 = result;
        v12 = v7 - v8;
        v7 = v21 + v4;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v14);
        v8 = result;
        v13 = v7 - v8;
        v7 = v15;
        v8 = v14;
        v10 = v18;
        v11 = v19;
        result = androidx.customview.widget.ViewDragHelper.canScroll(v7, v8, v9, v10, v11, v12, v13); // boolean
        v7 = result;
        if (v7 == null) goto L_00d4;
        return v2;
        v6 = v6 + -1;
        goto L_004c;
        if (v17 == null) goto L_010a;
        v1 = v18;
        v3 = -v1;
        // virtual: android.view.View.canScrollHorizontally -> boolean
        result = android.view.View.canScrollHorizontally(v0, v3);
        v3 = result;
        if (v3 != null) goto L_0104;
        v3 = v19;
        v4 = -v3;
        // virtual: android.view.View.canScrollVertically -> boolean
        result = android.view.View.canScrollVertically(v0, v4);
        v4 = result;
        if (v4 == null) goto L_0112;
        goto L_0114;
        v3 = v19;
        goto L_0114;
        v1 = v18;
        v3 = v19;
        v2 = 0;
        return v2;
    }

    public void method_24847() {
        v1 = this;
        v0 = -1;
        v1.mActivePointerId = v0; // int
        androidx.customview.widget.ViewDragHelper.clearMotionHistory(v1);
        v0 = v1.mVelocityTracker; // android.view.VelocityTracker
        if (v0 == null) goto L_0024;
        android.view.VelocityTracker.recycle(v0);
        v0 = 0;
        v1.mVelocityTracker = v0; // android.view.VelocityTracker
        return;
    }

    public void method_24848() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v4);
        v0 = result;
        v1 = v3.mParentView; // android.view.ViewGroup
        if (v0 != v1) goto L_0038;
        v3.mCapturedView = v4; // android.view.View
        v3.mActivePointerId = v5; // int
        v0 = v3.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        androidx.customview.widget.ViewDragHelper$Callback.onViewCaptured(v0, v4, v5);
        v0 = 1;
        androidx.customview.widget.ViewDragHelper.setDragState(v3, v0);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v3.mParentView; // android.view.ViewGroup
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = ")";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_24850() {
        v3 = this;
        v4 = v9;
        v0 = v3.mInitialMotionX; // float[]
        v0 = v0.length;
        v1 = 0;
        if (v1 >= v0) goto L_002a;
        // virtual: androidx.customview.widget.ViewDragHelper.checkTouchSlop -> boolean
        result = androidx.customview.widget.ViewDragHelper.checkTouchSlop(v3, v4, v1);
        v2 = result;
        if (v2 == null) goto L_0024;
        v2 = 1;
        return v2;
        v1 = v1 + 1;
        goto L_0010;
        v1 = 0;
        return v1;
    }

    public void method_24851() {
        v8 = this;
        v9 = v15;
        v10 = v16;
        // virtual: androidx.customview.widget.ViewDragHelper.isPointerDown -> boolean
        result = androidx.customview.widget.ViewDragHelper.isPointerDown(v8, v10);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_001c;
        return v1;
        v0 = v9 & 1;
        v2 = 1;
        if (v0 != v2) goto L_002a;
        v0 = 1;
        goto L_002c;
        v0 = 0;
        v3 = v9 & 2;
        v4 = 2;
        if (v3 != v4) goto L_003a;
        v3 = 1;
        goto L_003c;
        v3 = 0;
        v4 = v8.mLastMotionX; // float[]
        v4 = v0[v4];
        v5 = v8.mInitialMotionX; // float[]
        v5 = v0[v5];
        v4 -= v5;
        v5 = v8.mLastMotionY; // float[]
        v5 = v0[v5];
        v6 = v8.mInitialMotionY; // float[]
        v6 = v0[v6];
        v5 -= v6;
        if (v0 == null) goto L_0088;
        if (v3 == null) goto L_0088;
        v6 = v4 * v4;
        v7 = v5 * v5;
        v6 += v7;
        v7 = v8.mTouchSlop; // int
        v7 = v7 * v7;
        v7 = (float) v7;
        v6 = cmpl-float(v6, v7);
        if (v6 <= 0) goto L_0086;
        v1 = 1;
        return v1;
        if (v0 == null) goto L_00a6;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v4);
        v6 = result;
        v7 = v8.mTouchSlop; // int
        v7 = (float) v7;
        v6 = cmpl-float(v6, v7);
        if (v6 <= 0) goto L_00a4;
        v1 = 1;
        return v1;
        if (v3 == null) goto L_00c4;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v5);
        v6 = result;
        v7 = v8.mTouchSlop; // int
        v7 = (float) v7;
        v6 = cmpl-float(v6, v7);
        if (v6 <= 0) goto L_00c2;
        v1 = 1;
        return v1;
        return v1;
    }

    public void method_24859() {
        v13 = this;
        v14 = v19;
        v0 = v13.mDragState; // int
        v1 = 0;
        v2 = 2;
        if (v0 != v2) goto L_00e0;
        v0 = v13.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.computeScrollOffset -> boolean
        result = android.widget.OverScroller.computeScrollOffset(v0);
        v0 = result;
        v3 = v13.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.getCurrX -> int
        result = android.widget.OverScroller.getCurrX(v3);
        v3 = result;
        v4 = v13.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.getCurrY -> int
        result = android.widget.OverScroller.getCurrY(v4);
        v10 = result;
        v4 = v13.mCapturedView; // android.view.View
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v4);
        v4 = result;
        v11 = v3 - v4;
        v4 = v13.mCapturedView; // android.view.View
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v4);
        v4 = result;
        v12 = v10 - v4;
        if (v11 == null) goto L_0066;
        v4 = v13.mCapturedView; // android.view.View
        androidx.core.view.ViewCompat.offsetLeftAndRight(v4, v11);
        if (v12 == null) goto L_0074;
        v4 = v13.mCapturedView; // android.view.View
        androidx.core.view.ViewCompat.offsetTopAndBottom(v4, v12);
        if (v11 != null) goto L_007c;
        if (v12 == null) goto L_0092;
        v4 = v13.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        v5 = v13.mCapturedView; // android.view.View
        v6 = v3;
        v7 = v10;
        v8 = v11;
        v9 = v12;
        androidx.customview.widget.ViewDragHelper$Callback.onViewPositionChanged(v4, v5, v6, v7, v8, v9);
        if (v0 == null) goto L_00c2;
        v4 = v13.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.getFinalX -> int
        result = android.widget.OverScroller.getFinalX(v4);
        v4 = result;
        if (v3 != v4) goto L_00c2;
        v4 = v13.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.getFinalY -> int
        result = android.widget.OverScroller.getFinalY(v4);
        v4 = result;
        if (v10 != v4) goto L_00c2;
        v4 = v13.mScroller; // android.widget.OverScroller
        android.widget.OverScroller.abortAnimation(v4);
        v0 = 0;
        if (v0 != null) goto L_00e0;
        if (v14 == null) goto L_00da;
        v4 = v13.mParentView; // android.view.ViewGroup
        v5 = v13.mSetIdleRunnable; // java.lang.Runnable
        // virtual: android.view.ViewGroup.post -> boolean
        result = android.view.ViewGroup.post(v4, v5);
        goto L_00e0;
        androidx.customview.widget.ViewDragHelper.setDragState(v13, v1);
        v0 = v13.mDragState; // int
        if (v0 != v2) goto L_00ea;
        v1 = 1;
        return v1;
    }

    public void method_24866() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        v0 = v4.mParentView; // android.view.ViewGroup
        // virtual: android.view.ViewGroup.getChildCount -> int
        result = android.view.ViewGroup.getChildCount(v0);
        v0 = result;
        v1 = v0 + -1;
        if (v1 < 0) goto L_0070;
        v2 = v4.mParentView; // android.view.ViewGroup
        v3 = v4.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        // virtual: androidx.customview.widget.ViewDragHelper$Callback.getOrderedChildIndex -> int
        result = androidx.customview.widget.ViewDragHelper$Callback.getOrderedChildIndex(v3, v1);
        v3 = result;
        // virtual: android.view.ViewGroup.getChildAt -> android.view.View
        result = android.view.ViewGroup.getChildAt(v2, v3);
        v2 = result;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v2);
        v3 = result;
        if (v5 < v3) goto L_006a;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v2);
        v3 = result;
        if (v5 >= v3) goto L_006a;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v2);
        v3 = result;
        if (v6 < v3) goto L_006a;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v2);
        v3 = result;
        if (v6 >= v3) goto L_006a;
        return v2;
        v1 = v1 + -1;
        goto L_001c;
        v1 = 0;
        return v1;
    }

    public void method_24867() {
        v10 = this;
        v11 = v19;
        v12 = v20;
        v13 = v21;
        v14 = v22;
        v0 = v10.mReleaseInProgress; // boolean
        if (v0 == null) goto L_0074;
        v1 = v10.mScroller; // android.widget.OverScroller
        v0 = v10.mCapturedView; // android.view.View
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v0);
        v2 = result;
        v0 = v10.mCapturedView; // android.view.View
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v0);
        v3 = result;
        v0 = v10.mVelocityTracker; // android.view.VelocityTracker
        v4 = v10.mActivePointerId; // int
        // virtual: android.view.VelocityTracker.getXVelocity -> float
        result = android.view.VelocityTracker.getXVelocity(v0, v4);
        v0 = result;
        v4 = (int) v0;
        v0 = v10.mVelocityTracker; // android.view.VelocityTracker
        v5 = v10.mActivePointerId; // int
        // virtual: android.view.VelocityTracker.getYVelocity -> float
        result = android.view.VelocityTracker.getYVelocity(v0, v5);
        v0 = result;
        v5 = (int) v0;
        v6 = v11;
        v7 = v13;
        v8 = v12;
        v9 = v14;
        android.widget.OverScroller.fling(v1, v2, v3, v4, v5, v6, v7, v8, v9);
        v0 = 2;
        androidx.customview.widget.ViewDragHelper.setDragState(v10, v0);
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "Cannot flingCapturedView outside of a call to Callback#onViewReleased";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_24869() {
        v1 = this;
        v0 = v1.mActivePointerId; // int
        return v0;
    }

    public void method_24870() {
        v1 = this;
        v0 = v1.mCapturedView; // android.view.View
        return v0;
    }

    public void method_24871() {
        v1 = this;
        v0 = v1.mEdgeSize; // int
        return v0;
    }

    public void method_24873() {
        v1 = this;
        v0 = v1.mMinVelocity; // float
        return v0;
    }

    public void method_24874() {
        v1 = this;
        v0 = v1.mTouchSlop; // int
        return v0;
    }

    public void method_24875() {
        v1 = this;
        v0 = v1.mDragState; // int
        return v0;
    }

    public void method_24876() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mCapturedView; // android.view.View
        // virtual: androidx.customview.widget.ViewDragHelper.isViewUnder -> boolean
        result = androidx.customview.widget.ViewDragHelper.isViewUnder(v1, v0, v2, v3);
        v0 = result;
        return v0;
    }

    public void method_24877() {
        v3 = this;
        v4 = v9;
        v0 = v3.mInitialEdgesTouched; // int[]
        v0 = v0.length;
        v1 = 0;
        if (v1 >= v0) goto L_002a;
        // virtual: androidx.customview.widget.ViewDragHelper.isEdgeTouched -> boolean
        result = androidx.customview.widget.ViewDragHelper.isEdgeTouched(v3, v4, v1);
        v2 = result;
        if (v2 == null) goto L_0024;
        v2 = 1;
        return v2;
        v1 = v1 + 1;
        goto L_0010;
        v1 = 0;
        return v1;
    }

    public void method_24878() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.customview.widget.ViewDragHelper.isPointerDown -> boolean
        result = androidx.customview.widget.ViewDragHelper.isPointerDown(v1, v3);
        v0 = result;
        if (v0 == null) goto L_002a;
        v0 = v1.mInitialEdgesTouched; // int[]
        v0 = v0[v0];
        v0 &= v2;
        if (v0 == null) goto L_002a;
        v0 = 1;
        goto L_002c;
        v0 = 0;
        return v0;
    }

    public void method_24879() {
        v3 = this;
        v4 = v9;
        v0 = v3.mPointersDown; // int
        v1 = 1;
        v2 = v1 << v4;
        v0 &= v2;
        if (v0 == null) goto L_001a;
        goto L_001c;
        v1 = 0;
        return v1;
    }

    public void method_24881() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = 0;
        if (v3 != null) goto L_0018;
        return v0;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v3);
        v1 = result;
        if (v4 < v1) goto L_004c;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v3);
        v1 = result;
        if (v4 >= v1) goto L_004c;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v3);
        v1 = result;
        if (v5 < v1) goto L_004c;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v3);
        v1 = result;
        if (v5 >= v1) goto L_004c;
        v0 = 1;
        goto L_004e;
        return v0;
    }

    public void method_24882() {
        v12 = this;
        v13 = v18;
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v13);
        v0 = result;
        // virtual: android.view.MotionEvent.getActionIndex -> int
        result = android.view.MotionEvent.getActionIndex(v13);
        v1 = result;
        if (v0 != null) goto L_0022;
        androidx.customview.widget.ViewDragHelper.cancel(v12);
        v2 = v12.mVelocityTracker; // android.view.VelocityTracker
        if (v2 != null) goto L_0036;
        // static: android.view.VelocityTracker.obtain -> android.view.VelocityTracker
        result = android.view.VelocityTracker.obtain();
        v2 = result;
        v12.mVelocityTracker = v2; // android.view.VelocityTracker
        v2 = v12.mVelocityTracker; // android.view.VelocityTracker
        android.view.VelocityTracker.addMovement(v2, v13);
        v2 = 1;
        switch (v0) { /* packed/sparse-switch */ }
        goto L_02ea;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v13, v1);
        v3 = result;
        v4 = v12.mDragState; // int
        if (v4 != v2) goto L_00ce;
        v2 = v12.mActivePointerId; // int
        if (v3 != v2) goto L_00ce;
        v2 = -1;
        // virtual: android.view.MotionEvent.getPointerCount -> int
        result = android.view.MotionEvent.getPointerCount(v13);
        v4 = result;
        v5 = 0;
        if (v5 >= v4) goto L_00c2;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v13, v5);
        v6 = result;
        v7 = v12.mActivePointerId; // int
        if (v6 != v7) goto L_0086;
        goto L_00bc;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v13, v5);
        v7 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v13, v5);
        v8 = result;
        v9 = (int) v7;
        v10 = (int) v8;
        // virtual: androidx.customview.widget.ViewDragHelper.findTopChildUnder -> android.view.View
        result = androidx.customview.widget.ViewDragHelper.findTopChildUnder(v12, v9, v10);
        v9 = result;
        v10 = v12.mCapturedView; // android.view.View
        if (v9 != v10) goto L_00bc;
        // virtual: androidx.customview.widget.ViewDragHelper.tryCaptureViewForDrag -> boolean
        result = androidx.customview.widget.ViewDragHelper.tryCaptureViewForDrag(v12, v10, v6);
        v9 = result;
        if (v9 == null) goto L_00bc;
        v2 = v12.mActivePointerId; // int
        goto L_00c2;
        v5 = v5 + 1;
        goto L_0070;
        v5 = -1;
        if (v2 != v5) goto L_00ce;
        androidx.customview.widget.ViewDragHelper.releaseViewForPointerUp(v12);
        androidx.customview.widget.ViewDragHelper.clearMotionHistory(v12, v3);
        goto L_02ea;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v13, v1);
        v2 = result;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v13, v1);
        v3 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v13, v1);
        v4 = result;
        androidx.customview.widget.ViewDragHelper.saveInitialMotion(v12, v3, v4, v2);
        v5 = v12.mDragState; // int
        if (v5 != null) goto L_0132;
        v5 = (int) v3;
        v6 = (int) v4;
        // virtual: androidx.customview.widget.ViewDragHelper.findTopChildUnder -> android.view.View
        result = androidx.customview.widget.ViewDragHelper.findTopChildUnder(v12, v5, v6);
        v5 = result;
        // virtual: androidx.customview.widget.ViewDragHelper.tryCaptureViewForDrag -> boolean
        result = androidx.customview.widget.ViewDragHelper.tryCaptureViewForDrag(v12, v5, v2);
        v6 = v12.mInitialEdgesTouched; // int[]
        v6 = v0[v6];
        v7 = v12.mTrackingEdges; // int
        v8 = v6 & v7;
        if (v8 == null) goto L_0150;
        v8 = v12.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        v7 &= v6;
        androidx.customview.widget.ViewDragHelper$Callback.onEdgeTouched(v8, v7, v2);
        goto L_0150;
        v5 = (int) v3;
        v6 = (int) v4;
        // virtual: androidx.customview.widget.ViewDragHelper.isCapturedViewUnder -> boolean
        result = androidx.customview.widget.ViewDragHelper.isCapturedViewUnder(v12, v5, v6);
        v5 = result;
        if (v5 == null) goto L_0150;
        v5 = v12.mCapturedView; // android.view.View
        // virtual: androidx.customview.widget.ViewDragHelper.tryCaptureViewForDrag -> boolean
        result = androidx.customview.widget.ViewDragHelper.tryCaptureViewForDrag(v12, v5, v2);
        goto L_02ea;
        goto L_02ea;
        v3 = v12.mDragState; // int
        if (v3 != v2) goto L_0164;
        v2 = 0;
        androidx.customview.widget.ViewDragHelper.dispatchViewReleased(v12, v2, v2);
        androidx.customview.widget.ViewDragHelper.cancel(v12);
        goto L_02ea;
        v3 = v12.mDragState; // int
        if (v3 != v2) goto L_01f2;
        v2 = v12.mActivePointerId; // int
        // direct: androidx.customview.widget.ViewDragHelper.isValidPointerForActionMove -> boolean
        result = androidx.customview.widget.ViewDragHelper.isValidPointerForActionMove(v12, v2);
        v2 = result;
        if (v2 != null) goto L_018a;
        goto L_02ea;
        v2 = v12.mActivePointerId; // int
        // virtual: android.view.MotionEvent.findPointerIndex -> int
        result = android.view.MotionEvent.findPointerIndex(v13, v2);
        v2 = result;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v13, v2);
        v3 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v13, v2);
        v4 = result;
        v5 = v12.mLastMotionX; // float[]
        v6 = v12.mActivePointerId; // int
        v5 = v0[v5];
        v5 = v3 - v5;
        v5 = (int) v5;
        v7 = v12.mLastMotionY; // float[]
        v6 = v0[v7];
        v6 = v4 - v6;
        v6 = (int) v6;
        v7 = v12.mCapturedView; // android.view.View
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v7);
        v7 = result;
        v7 += v5;
        v8 = v12.mCapturedView; // android.view.View
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v8);
        v8 = result;
        v8 += v6;
        androidx.customview.widget.ViewDragHelper.dragTo(v12, v7, v8, v5, v6);
        androidx.customview.widget.ViewDragHelper.saveLastMotion(v12, v13);
        goto L_02ea;
        // virtual: android.view.MotionEvent.getPointerCount -> int
        result = android.view.MotionEvent.getPointerCount(v13);
        v3 = result;
        v4 = 0;
        if (v4 >= v3) goto L_027a;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v13, v4);
        v5 = result;
        // direct: androidx.customview.widget.ViewDragHelper.isValidPointerForActionMove -> boolean
        result = androidx.customview.widget.ViewDragHelper.isValidPointerForActionMove(v12, v5);
        v6 = result;
        if (v6 != null) goto L_0216;
        goto L_0274;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v13, v4);
        v6 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v13, v4);
        v7 = result;
        v8 = v12.mInitialMotionX; // float[]
        v8 = v0[v8];
        v8 = v6 - v8;
        v9 = v12.mInitialMotionY; // float[]
        v9 = v0[v9];
        v9 = v7 - v9;
        androidx.customview.widget.ViewDragHelper.reportNewEdgeDrags(v12, v8, v9, v5);
        v10 = v12.mDragState; // int
        if (v10 != v2) goto L_024e;
        goto L_027a;
        v10 = (int) v6;
        v11 = (int) v7;
        // virtual: androidx.customview.widget.ViewDragHelper.findTopChildUnder -> android.view.View
        result = androidx.customview.widget.ViewDragHelper.findTopChildUnder(v12, v10, v11);
        v10 = result;
        // direct: androidx.customview.widget.ViewDragHelper.checkTouchSlop -> boolean
        result = androidx.customview.widget.ViewDragHelper.checkTouchSlop(v12, v10, v8, v9);
        v11 = result;
        if (v11 == null) goto L_0274;
        // virtual: androidx.customview.widget.ViewDragHelper.tryCaptureViewForDrag -> boolean
        result = androidx.customview.widget.ViewDragHelper.tryCaptureViewForDrag(v12, v10, v5);
        v11 = result;
        if (v11 == null) goto L_0274;
        goto L_027a;
        v4 = v4 + 1;
        goto L_01fc;
        androidx.customview.widget.ViewDragHelper.saveLastMotion(v12, v13);
        goto L_02ea;
        v3 = v12.mDragState; // int
        if (v3 != v2) goto L_0290;
        androidx.customview.widget.ViewDragHelper.releaseViewForPointerUp(v12);
        androidx.customview.widget.ViewDragHelper.cancel(v12);
        goto L_02ea;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v13);
        v2 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v13);
        v3 = result;
        v4 = 0;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v13, v4);
        v4 = result;
        v5 = (int) v2;
        v6 = (int) v3;
        // virtual: androidx.customview.widget.ViewDragHelper.findTopChildUnder -> android.view.View
        result = androidx.customview.widget.ViewDragHelper.findTopChildUnder(v12, v5, v6);
        v5 = result;
        androidx.customview.widget.ViewDragHelper.saveInitialMotion(v12, v2, v3, v4);
        // virtual: androidx.customview.widget.ViewDragHelper.tryCaptureViewForDrag -> boolean
        result = androidx.customview.widget.ViewDragHelper.tryCaptureViewForDrag(v12, v5, v4);
        v6 = v12.mInitialEdgesTouched; // int[]
        v6 = v0[v6];
        v7 = v12.mTrackingEdges; // int
        v8 = v6 & v7;
        if (v8 == null) goto L_02ea;
        v8 = v12.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        v7 &= v6;
        androidx.customview.widget.ViewDragHelper$Callback.onEdgeTouched(v8, v7, v4);
        return;
        v0 = v0;
        switch (v1) { /* packed/sparse-switch */ }
        v0 = v0 | v0;
        v0 = (double) v0;
        v0 = v75;
        v0 = v0;
    }

     void method_24887() {
        v2 = this;
        v3 = v8;
        v0 = v2.mParentView; // android.view.ViewGroup
        v1 = v2.mSetIdleRunnable; // java.lang.Runnable
        // virtual: android.view.ViewGroup.removeCallbacks -> boolean
        result = android.view.ViewGroup.removeCallbacks(v0, v1);
        v0 = v2.mDragState; // int
        if (v0 == v3) goto L_003a;
        v2.mDragState = v3; // int
        v0 = v2.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        androidx.customview.widget.ViewDragHelper$Callback.onViewDragStateChanged(v0, v3);
        v0 = v2.mDragState; // int
        if (v0 != null) goto L_003a;
        v0 = 0;
        v2.mCapturedView = v0; // android.view.View
        return;
    }

    public void method_24888() {
        v0 = this;
        v1 = v6;
        v0.mTrackingEdges = v1; // int
        return;
    }

    public void method_24889() {
        v0 = this;
        v1 = v6;
        v0.mMinVelocity = v1; // float
        return;
    }

    public void method_24890() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.mReleaseInProgress; // boolean
        if (v0 == null) goto L_0042;
        v0 = v3.mVelocityTracker; // android.view.VelocityTracker
        v1 = v3.mActivePointerId; // int
        // virtual: android.view.VelocityTracker.getXVelocity -> float
        result = android.view.VelocityTracker.getXVelocity(v0, v1);
        v0 = result;
        v0 = (int) v0;
        v1 = v3.mVelocityTracker; // android.view.VelocityTracker
        v2 = v3.mActivePointerId; // int
        // virtual: android.view.VelocityTracker.getYVelocity -> float
        result = android.view.VelocityTracker.getYVelocity(v1, v2);
        v1 = result;
        v1 = (int) v1;
        // direct: androidx.customview.widget.ViewDragHelper.forceSettleCapturedViewAt -> boolean
        result = androidx.customview.widget.ViewDragHelper.forceSettleCapturedViewAt(v3, v4, v5, v0, v1);
        v0 = result;
        return v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_24891() {
        v21 = this;
        v22 = v27;
        v0 = v21;
        v1 = v22;
        result = android.view.MotionEvent.getActionMasked(v22); // int
        v2 = result;
        result = android.view.MotionEvent.getActionIndex(v22); // int
        v3 = result;
        if (v2 != null) goto L_002a;
        androidx.customview.widget.ViewDragHelper.cancel(v21);
        v4 = v0.mVelocityTracker; // android.view.VelocityTracker
        if (v4 != null) goto L_003e;
        // static: android.view.VelocityTracker.obtain -> android.view.VelocityTracker
        result = android.view.VelocityTracker.obtain();
        v4 = result;
        v0.mVelocityTracker = v4; // android.view.VelocityTracker
        v4 = v0.mVelocityTracker; // android.view.VelocityTracker
        android.view.VelocityTracker.addMovement(v4, v1);
        v4 = 2;
        switch (v2) { /* packed/sparse-switch */ }
        v16 = v2;
        v17 = v3;
        v5 = 0;
        goto L_02f6;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v1, v3);
        v4 = result;
        androidx.customview.widget.ViewDragHelper.clearMotionHistory(v0, v4);
        v16 = v2;
        v17 = v3;
        v5 = 0;
        goto L_02f6;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v1, v3);
        v7 = result;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v1, v3);
        v8 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v1, v3);
        v9 = result;
        androidx.customview.widget.ViewDragHelper.saveInitialMotion(v0, v8, v9, v7);
        v10 = v0.mDragState; // int
        if (v10 != null) goto L_00c2;
        v4 = v0.mInitialEdgesTouched; // int[]
        v4 = v0[v4];
        v10 = v0.mTrackingEdges; // int
        v11 = v4 & v10;
        if (v11 == null) goto L_00ee;
        v11 = v0.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        v10 &= v4;
        androidx.customview.widget.ViewDragHelper$Callback.onEdgeTouched(v11, v10, v7);
        goto L_00ee;
        if (v10 != v4) goto L_00ee;
        v4 = (int) v8;
        v10 = (int) v9;
        // virtual: androidx.customview.widget.ViewDragHelper.findTopChildUnder -> android.view.View
        result = androidx.customview.widget.ViewDragHelper.findTopChildUnder(v0, v4, v10);
        v4 = result;
        v10 = v0.mCapturedView; // android.view.View
        if (v4 != v10) goto L_00e0;
        // virtual: androidx.customview.widget.ViewDragHelper.tryCaptureViewForDrag -> boolean
        result = androidx.customview.widget.ViewDragHelper.tryCaptureViewForDrag(v0, v4, v7);
        v16 = v2;
        v17 = v3;
        v5 = 0;
        goto L_02f6;
        v16 = v2;
        v17 = v3;
        v5 = 0;
        goto L_02f6;
        v4 = v0.mInitialMotionX; // float[]
        if (v4 == null) goto L_026e;
        v4 = v0.mInitialMotionY; // float[]
        if (v4 != null) goto L_011a;
        v16 = v2;
        v17 = v3;
        v5 = 0;
        goto L_02f6;
        result = android.view.MotionEvent.getPointerCount(v22); // int
        v4 = result;
        v7 = 0;
        if (v7 >= v4) goto L_0258;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v1, v7);
        v8 = result;
        // direct: androidx.customview.widget.ViewDragHelper.isValidPointerForActionMove -> boolean
        result = androidx.customview.widget.ViewDragHelper.isValidPointerForActionMove(v0, v8);
        v9 = result;
        if (v9 != null) goto L_014c;
        v16 = v2;
        v17 = v3;
        v18 = v4;
        goto L_0244;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v1, v7);
        v9 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v1, v7);
        v10 = result;
        v11 = v0.mInitialMotionX; // float[]
        v11 = v0[v11];
        v11 = v9 - v11;
        v12 = v0.mInitialMotionY; // float[]
        v12 = v0[v12];
        v12 = v10 - v12;
        v13 = (int) v9;
        v14 = (int) v10;
        // virtual: androidx.customview.widget.ViewDragHelper.findTopChildUnder -> android.view.View
        result = androidx.customview.widget.ViewDragHelper.findTopChildUnder(v0, v13, v14);
        v13 = result;
        if (v13 == null) goto L_0194;
        // direct: androidx.customview.widget.ViewDragHelper.checkTouchSlop -> boolean
        result = androidx.customview.widget.ViewDragHelper.checkTouchSlop(v0, v13, v11, v12);
        v14 = result;
        if (v14 == null) goto L_0194;
        v14 = 1;
        goto L_0196;
        v14 = 0;
        if (v14 == null) goto L_0214;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v13);
        v15 = result;
        v5 = (int) v11;
        v5 += v15;
        v6 = v0.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        v16 = v2;
        v2 = (int) v11;
        // virtual: androidx.customview.widget.ViewDragHelper$Callback.clampViewPositionHorizontal -> int
        result = androidx.customview.widget.ViewDragHelper$Callback.clampViewPositionHorizontal(v6, v13, v5, v2);
        v2 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v13);
        v6 = result;
        v17 = v3;
        v3 = (int) v12;
        v3 += v6;
        v18 = v4;
        v4 = v0.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        v19 = v5;
        v5 = (int) v12;
        // virtual: androidx.customview.widget.ViewDragHelper$Callback.clampViewPositionVertical -> int
        result = androidx.customview.widget.ViewDragHelper$Callback.clampViewPositionVertical(v4, v13, v3, v5);
        v4 = result;
        v5 = v0.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        // virtual: androidx.customview.widget.ViewDragHelper$Callback.getViewHorizontalDragRange -> int
        result = androidx.customview.widget.ViewDragHelper$Callback.getViewHorizontalDragRange(v5, v13);
        v5 = result;
        v20 = v3;
        v3 = v0.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        // virtual: androidx.customview.widget.ViewDragHelper$Callback.getViewVerticalDragRange -> int
        result = androidx.customview.widget.ViewDragHelper$Callback.getViewVerticalDragRange(v3, v13);
        v3 = result;
        if (v5 == null) goto L_0206;
        if (v5 <= 0) goto L_0220;
        if (v2 != v15) goto L_0220;
        if (v3 == null) goto L_0264;
        if (v3 <= 0) goto L_0220;
        if (v4 != v6) goto L_0220;
        goto L_0264;
        v16 = v2;
        v17 = v3;
        v18 = v4;
        androidx.customview.widget.ViewDragHelper.reportNewEdgeDrags(v0, v11, v12, v8);
        v2 = v0.mDragState; // int
        v3 = 1;
        if (v2 != v3) goto L_0232;
        goto L_0264;
        if (v14 == null) goto L_0244;
        // virtual: androidx.customview.widget.ViewDragHelper.tryCaptureViewForDrag -> boolean
        result = androidx.customview.widget.ViewDragHelper.tryCaptureViewForDrag(v0, v13, v8);
        v2 = result;
        if (v2 == null) goto L_0244;
        goto L_0264;
        v7 = v7 + 1;
        v2 = v16;
        v3 = v17;
        v4 = v18;
        goto L_0124;
        v16 = v2;
        v17 = v3;
        v18 = v4;
        androidx.customview.widget.ViewDragHelper.saveLastMotion(v21, v22);
        v5 = 0;
        goto L_02f6;
        v16 = v2;
        v17 = v3;
        v5 = 0;
        goto L_02f6;
        v16 = v2;
        v17 = v3;
        androidx.customview.widget.ViewDragHelper.cancel(v21);
        v5 = 0;
        goto L_02f6;
        v16 = v2;
        v17 = v3;
        result = android.view.MotionEvent.getX(v22); // float
        v2 = result;
        result = android.view.MotionEvent.getY(v22); // float
        v3 = result;
        v5 = 0;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v1, v5);
        v6 = result;
        androidx.customview.widget.ViewDragHelper.saveInitialMotion(v0, v2, v3, v6);
        v7 = (int) v2;
        v8 = (int) v3;
        // virtual: androidx.customview.widget.ViewDragHelper.findTopChildUnder -> android.view.View
        result = androidx.customview.widget.ViewDragHelper.findTopChildUnder(v0, v7, v8);
        v7 = result;
        v8 = v0.mCapturedView; // android.view.View
        if (v7 != v8) goto L_02d6;
        v8 = v0.mDragState; // int
        if (v8 != v4) goto L_02d6;
        // virtual: androidx.customview.widget.ViewDragHelper.tryCaptureViewForDrag -> boolean
        result = androidx.customview.widget.ViewDragHelper.tryCaptureViewForDrag(v0, v7, v6);
        v4 = v0.mInitialEdgesTouched; // int[]
        v4 = v0[v4];
        v8 = v0.mTrackingEdges; // int
        v9 = v4 & v8;
        if (v9 == null) goto L_02f6;
        v9 = v0.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        v8 &= v4;
        androidx.customview.widget.ViewDragHelper$Callback.onEdgeTouched(v9, v8, v6);
        v2 = v0.mDragState; // int
        v3 = 1;
        if (v2 != v3) goto L_0302;
        v5 = 1;
        return v5;
        v0 = v0;
        v1 = v0.length;
        v1 = 78812993484816384L;
        v0 = v24;
        v0 = result;
    }

    public void method_24892() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v2.mCapturedView = v3; // android.view.View
        v0 = -1;
        v2.mActivePointerId = v0; // int
        v0 = 0;
        // direct: androidx.customview.widget.ViewDragHelper.forceSettleCapturedViewAt -> boolean
        result = androidx.customview.widget.ViewDragHelper.forceSettleCapturedViewAt(v2, v4, v5, v0, v0);
        v0 = result;
        if (v0 != null) goto L_003e;
        v1 = v2.mDragState; // int
        if (v1 != null) goto L_003e;
        v1 = v2.mCapturedView; // android.view.View
        if (v1 == null) goto L_003e;
        v1 = 0;
        v2.mCapturedView = v1; // android.view.View
        return v0;
    }

     void method_24893() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mCapturedView; // android.view.View
        v1 = 1;
        if (v3 != v0) goto L_0020;
        v0 = v2.mActivePointerId; // int
        if (v0 != v4) goto L_0020;
        return v1;
        if (v3 == null) goto L_0040;
        v0 = v2.mCallback; // androidx.customview.widget.ViewDragHelper$Callback
        // virtual: androidx.customview.widget.ViewDragHelper$Callback.tryCaptureView -> boolean
        result = androidx.customview.widget.ViewDragHelper$Callback.tryCaptureView(v0, v3, v4);
        v0 = result;
        if (v0 == null) goto L_0040;
        v2.mActivePointerId = v4; // int
        androidx.customview.widget.ViewDragHelper.captureChildView(v2, v3, v4);
        return v1;
        v0 = 0;
        return v0;
    }

}
