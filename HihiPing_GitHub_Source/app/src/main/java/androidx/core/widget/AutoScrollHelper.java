package androidx.core.widget;

// Decompiled from: Landroidx/core/widget/AutoScrollHelper;
public abstract class AutoScrollHelper implements android.view.View$OnTouchListener {

    // --- Static Fields ---
    private static final int DEFAULT_ACTIVATION_DELAY;
    private static final int DEFAULT_EDGE_TYPE;
    private static final float DEFAULT_MAXIMUM_EDGE;
    private static final int DEFAULT_MAXIMUM_VELOCITY_DIPS;
    private static final int DEFAULT_MINIMUM_VELOCITY_DIPS;
    private static final int DEFAULT_RAMP_DOWN_DURATION;
    private static final int DEFAULT_RAMP_UP_DURATION;
    private static final float DEFAULT_RELATIVE_EDGE;
    private static final float DEFAULT_RELATIVE_VELOCITY;
    public static final int EDGE_TYPE_INSIDE;
    public static final int EDGE_TYPE_INSIDE_EXTEND;
    public static final int EDGE_TYPE_OUTSIDE;
    private static final int HORIZONTAL;
    public static final float NO_MAX;
    public static final float NO_MIN;
    public static final float RELATIVE_UNSPECIFIED;
    private static final int VERTICAL;

    // --- Instance Fields ---
    private int mActivationDelay;
    private boolean mAlreadyDelayed;
     boolean mAnimating;
    private final android.view.animation.Interpolator mEdgeInterpolator;
    private int mEdgeType;
    private boolean mEnabled;
    private boolean mExclusive;
    private float[] mMaximumEdges;
    private float[] mMaximumVelocity;
    private float[] mMinimumVelocity;
     boolean mNeedsCancel;
     boolean mNeedsReset;
    private float[] mRelativeEdges;
    private float[] mRelativeVelocity;
    private java.lang.Runnable mRunnable;
    final androidx.core.widget.AutoScrollHelper$ClampedScroller mScroller;
    final android.view.View mTarget;

    static {
        // static: android.view.ViewConfiguration.getTapTimeout -> int
        result = android.view.ViewConfiguration.getTapTimeout();
        v0 = result;
        androidx.core.widget.AutoScrollHelper.DEFAULT_ACTIVATION_DELAY = v0; // static int
        return;
    }

    public void AutoScrollHelper(android.view.View p0) {
        v5 = this;
        v6 = p0;
        v5 = /* new java.lang.Object(); */ java.lang.Object.<init>(v5);
        v0 = new androidx.core.widget.AutoScrollHelper$ClampedScroller();
        v0 = /* new androidx.core.widget.AutoScrollHelper$ClampedScroller(); */ androidx.core.widget.AutoScrollHelper$ClampedScroller.<init>(v0);
        v5.mScroller = v0; // androidx.core.widget.AutoScrollHelper$ClampedScroller
        v0 = new android.view.animation.AccelerateInterpolator();
        v0 = /* new android.view.animation.AccelerateInterpolator(); */ android.view.animation.AccelerateInterpolator.<init>(v0);
        v5.mEdgeInterpolator = v0; // android.view.animation.Interpolator
        v0 = 2;
        v1 = new float[v0];
        // fill-array-data v1
        v5.mRelativeEdges = v1; // float[]
        v1 = new float[v0];
        // fill-array-data v1
        v5.mMaximumEdges = v1; // float[]
        v1 = new float[v0];
        // fill-array-data v1
        v5.mRelativeVelocity = v1; // float[]
        v1 = new float[v0];
        // fill-array-data v1
        v5.mMinimumVelocity = v1; // float[]
        v0 = new float[v0];
        // fill-array-data v0
        v5.mMaximumVelocity = v0; // float[]
        v5.mTarget = v6; // android.view.View
        // static: android.content.res.Resources.getSystem -> android.content.res.Resources
        result = android.content.res.Resources.getSystem();
        v0 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v0 = result;
        v1 = v0.density; // float
        v2 = 1153753088;
        v1 = v1 * v2;
        v2 = 0.5f; // 0x3f000000
        v1 += v2;
        v1 = (int) v1;
        v3 = v0.density; // float
        v4 = 1134395392;
        v3 = v3 * v4;
        v3 += v2;
        v2 = (int) v3;
        v3 = (float) v1;
        v4 = (float) v1;
        // virtual: androidx.core.widget.AutoScrollHelper.setMaximumVelocity -> androidx.core.widget.AutoScrollHelper
        result = androidx.core.widget.AutoScrollHelper.setMaximumVelocity(v5, v3, v4);
        v3 = (float) v2;
        v4 = (float) v2;
        // virtual: androidx.core.widget.AutoScrollHelper.setMinimumVelocity -> androidx.core.widget.AutoScrollHelper
        result = androidx.core.widget.AutoScrollHelper.setMinimumVelocity(v5, v3, v4);
        v3 = 1;
        // virtual: androidx.core.widget.AutoScrollHelper.setEdgeType -> androidx.core.widget.AutoScrollHelper
        result = androidx.core.widget.AutoScrollHelper.setEdgeType(v5, v3);
        v3 = 2139095039;
        // virtual: androidx.core.widget.AutoScrollHelper.setMaximumEdges -> androidx.core.widget.AutoScrollHelper
        result = androidx.core.widget.AutoScrollHelper.setMaximumEdges(v5, v3, v3);
        v3 = 1045220557;
        // virtual: androidx.core.widget.AutoScrollHelper.setRelativeEdges -> androidx.core.widget.AutoScrollHelper
        result = androidx.core.widget.AutoScrollHelper.setRelativeEdges(v5, v3, v3);
        v3 = 1.0f; // 0x3f800000
        // virtual: androidx.core.widget.AutoScrollHelper.setRelativeVelocity -> androidx.core.widget.AutoScrollHelper
        result = androidx.core.widget.AutoScrollHelper.setRelativeVelocity(v5, v3, v3);
        v3 = androidx.core.widget.AutoScrollHelper.DEFAULT_ACTIVATION_DELAY; // static int
        // virtual: androidx.core.widget.AutoScrollHelper.setActivationDelay -> androidx.core.widget.AutoScrollHelper
        result = androidx.core.widget.AutoScrollHelper.setActivationDelay(v5, v3);
        v3 = 500;
        // virtual: androidx.core.widget.AutoScrollHelper.setRampUpDuration -> androidx.core.widget.AutoScrollHelper
        result = androidx.core.widget.AutoScrollHelper.setRampUpDuration(v5, v3);
        // virtual: androidx.core.widget.AutoScrollHelper.setRampDownDuration -> androidx.core.widget.AutoScrollHelper
        result = androidx.core.widget.AutoScrollHelper.setRampDownDuration(v5, v3);
        return;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        // op_0xff
        v15 = -v7;
        // op_0xff
        v15 = -v7;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        // op_0xff
        v15 = -v7;
        // op_0xff
        v15 = -v7;
    }

    private float computeTargetVelocity(int p0, float p1, float p2, float p3) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v12 = p3;
        v0 = v8.mRelativeEdges; // float[]
        v0 = v0[v0];
        v1 = v8.mMaximumEdges; // float[]
        v1 = v0[v1];
        // direct: androidx.core.widget.AutoScrollHelper.getEdgeValue -> float
        result = androidx.core.widget.AutoScrollHelper.getEdgeValue(v8, v0, v11, v1, v10);
        v2 = result;
        v3 = 0;
        v4 = cmpl-float(v2, v3);
        if (v4 != null) goto L_0038;
        return v3;
        v4 = v8.mRelativeVelocity; // float[]
        v4 = v0[v4];
        v5 = v8.mMinimumVelocity; // float[]
        v5 = v0[v5];
        v6 = v8.mMaximumVelocity; // float[]
        v6 = v0[v6];
        v7 = v4 * v12;
        v3 = cmpl-float(v2, v3);
        if (v3 <= 0) goto L_006a;
        v3 = v2 * v7;
        // static: androidx.core.widget.AutoScrollHelper.constrain -> float
        result = androidx.core.widget.AutoScrollHelper.constrain(v3, v5, v6);
        v3 = result;
        return v3;
        v3 = -v2;
        v3 = v3 * v7;
        // static: androidx.core.widget.AutoScrollHelper.constrain -> float
        result = androidx.core.widget.AutoScrollHelper.constrain(v3, v5, v6);
        v3 = result;
        v3 = -v3;
        return v3;
    }

    static float constrain(float p0, float p1, float p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = cmpl-float(v1, v3);
        if (v0 <= 0) goto L_0016;
        return v3;
        v0 = cmpg-float(v1, v2);
        if (v0 >= 0) goto L_0020;
        return v2;
        return v1;
    }

    static int constrain(int p0, int p1, int p2) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        if (v0 <= v2) goto L_0012;
        return v2;
        if (v0 >= v1) goto L_0018;
        return v1;
        return v0;
    }

    private float constrainEdgeValue(float p0, float p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v0 = 0;
        v1 = cmpl-float(v6, v0);
        if (v1 != null) goto L_0018;
        return v0;
        v1 = v4.mEdgeType; // int
        switch (v1) { /* packed/sparse-switch */ }
        goto L_0060;
        v1 = cmpg-float(v5, v0);
        if (v1 >= 0) goto L_0060;
        v0 = -v6;
        v0 = v5 / v0;
        return v0;
        v2 = cmpg-float(v5, v6);
        if (v2 >= 0) goto L_0060;
        v2 = 1.0f; // 0x3f800000
        v3 = cmpl-float(v5, v0);
        if (v3 < 0) goto L_0050;
        v0 = v5 / v6;
        v2 -= v0;
        return v2;
        v3 = v4.mAnimating; // boolean
        if (v3 == null) goto L_0060;
        v3 = 1;
        if (v1 != v3) goto L_0060;
        return v2;
        return v0;
        v0 = v0;
        v0 = result;
        v0 = result;
        v0 = v0;
    }

    private float getEdgeValue(float p0, float p1, float p2, float p3) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        v0 = v8 * v9;
        v1 = 0;
        // static: androidx.core.widget.AutoScrollHelper.constrain -> float
        result = androidx.core.widget.AutoScrollHelper.constrain(v0, v1, v10);
        v0 = result;
        // direct: androidx.core.widget.AutoScrollHelper.constrainEdgeValue -> float
        result = androidx.core.widget.AutoScrollHelper.constrainEdgeValue(v7, v11, v0);
        v2 = result;
        v3 = v9 - v11;
        // direct: androidx.core.widget.AutoScrollHelper.constrainEdgeValue -> float
        result = androidx.core.widget.AutoScrollHelper.constrainEdgeValue(v7, v3, v0);
        v3 = result;
        v4 = v3 - v2;
        v5 = cmpg-float(v4, v1);
        if (v5 >= 0) goto L_0054;
        v1 = v7.mEdgeInterpolator; // android.view.animation.Interpolator
        v5 = -v4;
        // interface: android.view.animation.Interpolator.getInterpolation -> float
        result = android.view.animation.Interpolator.getInterpolation(v1, v5);
        v1 = result;
        v1 = -v1;
        goto L_0068;
        v5 = cmpl-float(v4, v1);
        if (v5 <= 0) goto L_007a;
        v1 = v7.mEdgeInterpolator; // android.view.animation.Interpolator
        // interface: android.view.animation.Interpolator.getInterpolation -> float
        result = android.view.animation.Interpolator.getInterpolation(v1, v4);
        v1 = result;
        v5 = -1.0f; // 0xbf800000
        v6 = 1.0f; // 0x3f800000
        // static: androidx.core.widget.AutoScrollHelper.constrain -> float
        result = androidx.core.widget.AutoScrollHelper.constrain(v1, v5, v6);
        v5 = result;
        return v5;
        return v1;
    }

    private void requestStop() {
        v1 = this;
        v0 = v1.mNeedsReset; // boolean
        if (v0 == null) goto L_0014;
        v0 = 0;
        v1.mAnimating = v0; // boolean
        goto L_001e;
        v0 = v1.mScroller; // androidx.core.widget.AutoScrollHelper$ClampedScroller
        androidx.core.widget.AutoScrollHelper$ClampedScroller.requestStop(v0);
        return;
    }

    private void startAnimating() {
        v6 = this;
        v0 = v6.mRunnable; // java.lang.Runnable
        if (v0 != null) goto L_001a;
        v0 = new androidx.core.widget.AutoScrollHelper$ScrollAnimationRunnable();
        v0 = /* new androidx.core.widget.AutoScrollHelper$ScrollAnimationRunnable(v6); */ androidx.core.widget.AutoScrollHelper$ScrollAnimationRunnable.<init>(v0, v6);
        v6.mRunnable = v0; // java.lang.Runnable
        v0 = 1;
        v6.mAnimating = v0; // boolean
        v6.mNeedsReset = v0; // boolean
        v1 = v6.mAlreadyDelayed; // boolean
        if (v1 != null) goto L_0046;
        v1 = v6.mActivationDelay; // int
        if (v1 <= 0) goto L_0046;
        v2 = v6.mTarget; // android.view.View
        v3 = v6.mRunnable; // java.lang.Runnable
        v4 = (long) v1;
        androidx.core.view.ViewCompat.postOnAnimationDelayed(v2, v3, v4, v5);
        goto L_0050;
        v1 = v6.mRunnable; // java.lang.Runnable
        java.lang.Runnable.run(v1);
        v6.mAlreadyDelayed = v0; // boolean
        return;
    }

    public abstract int size();

    public abstract java.lang.Object[] toArray();

     java.lang.Object[] toArray(java.lang.Object[] p0) {
        v10 = this;
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v8 = result;
        v4 = 3;
        v5 = 0;
        v6 = 0;
        v7 = 0;
        v0 = v8;
        v2 = v8;
        result = android.view.MotionEvent.obtain(v0, v1, v2, v3, v4, v5, v6, v7); // android.view.MotionEvent
        v0 = result;
        v1 = v10.mTarget; // android.view.View
        // virtual: android.view.View.onTouchEvent -> boolean
        result = android.view.View.onTouchEvent(v1, v0);
        android.view.MotionEvent.recycle(v0);
        return;
    }

    public byte[] copyOfRange(byte[] p0, int p1, int p2) {
        v1 = this;
        v0 = v1.mEnabled; // boolean
        return v0;
    }

    public boolean equals(byte[] p0, byte[] p1) {
        v1 = this;
        v0 = v1.mExclusive; // boolean
        return v0;
    }

    public boolean equals(int[] p0, int[] p1) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v0 = v7.mEnabled; // boolean
        v1 = 0;
        if (v0 != null) goto L_0018;
        return v1;
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v9);
        v0 = result;
        v2 = 1;
        switch (v0) { /* packed/sparse-switch */ }
        goto L_00b2;
        androidx.core.widget.AutoScrollHelper.requestStop(v7);
        goto L_00b2;
        v7.mNeedsCancel = v2; // boolean
        v7.mAlreadyDelayed = v1; // boolean
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v9);
        v3 = result;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v8);
        v4 = result;
        v4 = (float) v4;
        v5 = v7.mTarget; // android.view.View
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v5);
        v5 = result;
        v5 = (float) v5;
        // direct: androidx.core.widget.AutoScrollHelper.computeTargetVelocity -> float
        result = androidx.core.widget.AutoScrollHelper.computeTargetVelocity(v7, v1, v3, v4, v5);
        v3 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v9);
        v4 = result;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v8);
        v5 = result;
        v5 = (float) v5;
        v6 = v7.mTarget; // android.view.View
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v6);
        v6 = result;
        v6 = (float) v6;
        // direct: androidx.core.widget.AutoScrollHelper.computeTargetVelocity -> float
        result = androidx.core.widget.AutoScrollHelper.computeTargetVelocity(v7, v2, v4, v5, v6);
        v4 = result;
        v5 = v7.mScroller; // androidx.core.widget.AutoScrollHelper$ClampedScroller
        androidx.core.widget.AutoScrollHelper$ClampedScroller.setTargetVelocity(v5, v3, v4);
        v5 = v7.mAnimating; // boolean
        if (v5 != null) goto L_00b2;
        // virtual: androidx.core.widget.AutoScrollHelper.shouldAnimate -> boolean
        result = androidx.core.widget.AutoScrollHelper.shouldAnimate(v7);
        v5 = result;
        if (v5 == null) goto L_00b2;
        androidx.core.widget.AutoScrollHelper.startAnimating(v7);
        v3 = v7.mExclusive; // boolean
        if (v3 == null) goto L_00c4;
        v3 = v7.mAnimating; // boolean
        if (v3 == null) goto L_00c4;
        v1 = 1;
        return v1;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = result;
        v0 = v0;
    }

    public abstract void fill(char[] p0, char p1);

    public void fill(float[] p0, float p1) {
        v0 = this;
        v1 = p0;
        v0.mActivationDelay = v1; // int
        return v0;
    }

    public void fill(int[] p0, int p1) {
        v0 = this;
        v1 = p0;
        v0.mEdgeType = v1; // int
        return v0;
    }

    public void fill(int[] p0, int p1, int p2, int p3) {
        v1 = this;
        v2 = p0;
        v0 = v1.mEnabled; // boolean
        if (v0 == null) goto L_001a;
        if (v2 != null) goto L_001a;
        androidx.core.widget.AutoScrollHelper.requestStop(v1);
        v1.mEnabled = v2; // boolean
        return v1;
    }

    public void fill(java.lang.Object[] p0, int p1, int p2, java.lang.Object p3) {
        v0 = this;
        v1 = p0;
        v0.mExclusive = v1; // boolean
        return v0;
    }

    public void fill(java.lang.Object[] p0, java.lang.Object p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = v2.mMaximumEdges; // float[]
        v1 = 0;
        v0[v0] = v3;
        v1 = 1;
        v0[v0] = v4;
        return v2;
    }

    public int hashCode(java.lang.Object[] p0) {
        v4 = this;
        v5 = p0;
        v6 = v12;
        v0 = v4.mMaximumVelocity; // float[]
        v1 = 1000.0f; // 0x447a0000
        v2 = v5 / v1;
        v3 = 0;
        v0[v0] = v2;
        v1 = v6 / v1;
        v2 = 1;
        v0[v0] = v1;
        return v4;
    }

    public void sort(int[] p0) {
        v4 = this;
        v5 = p0;
        v6 = v12;
        v0 = v4.mMinimumVelocity; // float[]
        v1 = 1000.0f; // 0x447a0000
        v2 = v5 / v1;
        v3 = 0;
        v0[v0] = v2;
        v1 = v6 / v1;
        v2 = 1;
        v0[v0] = v1;
        return v4;
    }

    public void sort(int[] p0, int p1, int p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mScroller; // androidx.core.widget.AutoScrollHelper$ClampedScroller
        androidx.core.widget.AutoScrollHelper$ClampedScroller.setRampDownDuration(v0, v2);
        return v1;
    }

    public void sort(java.lang.Object[] p0, java.util.Comparator p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mScroller; // androidx.core.widget.AutoScrollHelper$ClampedScroller
        androidx.core.widget.AutoScrollHelper$ClampedScroller.setRampUpDuration(v0, v2);
        return v1;
    }

    public java.lang.String toString(int[] p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = v2.mRelativeEdges; // float[]
        v1 = 0;
        v0[v0] = v3;
        v1 = 1;
        v0[v0] = v4;
        return v2;
    }

    public java.lang.String toString(java.lang.Object[] p0) {
        v4 = this;
        v5 = p0;
        v6 = v12;
        v0 = v4.mRelativeVelocity; // float[]
        v1 = 1000.0f; // 0x447a0000
        v2 = v5 / v1;
        v3 = 0;
        v0[v0] = v2;
        v1 = v6 / v1;
        v2 = 1;
        v0[v0] = v1;
        return v4;
    }

     void AutoScrollHelper(int p0) {
        v4 = this;
        v0 = v4.mScroller; // androidx.core.widget.AutoScrollHelper$ClampedScroller
        // virtual: androidx.core.widget.AutoScrollHelper$ClampedScroller.getVerticalDirection -> int
        result = androidx.core.widget.AutoScrollHelper$ClampedScroller.getVerticalDirection(v0);
        v1 = result;
        // virtual: androidx.core.widget.AutoScrollHelper$ClampedScroller.getHorizontalDirection -> int
        result = androidx.core.widget.AutoScrollHelper$ClampedScroller.getHorizontalDirection(v0);
        v2 = result;
        if (v1 == null) goto L_0028;
        // virtual: androidx.core.widget.AutoScrollHelper.canTargetScrollVertically -> boolean
        result = androidx.core.widget.AutoScrollHelper.canTargetScrollVertically(v4, v1);
        v3 = result;
        if (v3 != null) goto L_0038;
        if (v2 == null) goto L_003c;
        // virtual: androidx.core.widget.AutoScrollHelper.canTargetScrollHorizontally -> boolean
        result = androidx.core.widget.AutoScrollHelper.canTargetScrollHorizontally(v4, v2);
        v3 = result;
        if (v3 == null) goto L_003c;
        v3 = 1;
        goto L_003e;
        v3 = 0;
        return v3;
    }

}
