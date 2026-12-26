package androidx.swiperefreshlayout.widget;

// Decompiled from: Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;
public class SwipeRefreshLayout extends android.view.ViewGroup implements androidx.core.view.NestedScrollingParent, androidx.core.view.NestedScrollingChild {

    // --- Static Fields ---
    private static final int ALPHA_ANIMATION_DURATION;
    private static final int ANIMATE_TO_START_DURATION;
    private static final int ANIMATE_TO_TRIGGER_DURATION;
    private static final int CIRCLE_BG_LIGHT;
    static final int CIRCLE_DIAMETER;
    static final int CIRCLE_DIAMETER_LARGE;
    private static final float DECELERATE_INTERPOLATION_FACTOR;
    public static final int DEFAULT;
    private static final int DEFAULT_CIRCLE_TARGET;
    public static final int DEFAULT_SLINGSHOT_DISTANCE;
    private static final float DRAG_RATE;
    private static final int INVALID_POINTER;
    public static final int LARGE;
    private static final int[] LAYOUT_ATTRS;
    private static final java.lang.String LOG_TAG;
    private static final int MAX_ALPHA;
    private static final float MAX_PROGRESS_ANGLE;
    private static final int SCALE_DOWN_DURATION;
    private static final int STARTING_PROGRESS_ALPHA;

    // --- Instance Fields ---
    private int mActivePointerId;
    private android.view.animation.Animation mAlphaMaxAnimation;
    private android.view.animation.Animation mAlphaStartAnimation;
    private final android.view.animation.Animation mAnimateToCorrectPosition;
    private final android.view.animation.Animation mAnimateToStartPosition;
    private androidx.swiperefreshlayout.widget.SwipeRefreshLayout$OnChildScrollUpCallback mChildScrollUpCallback;
    private int mCircleDiameter;
     androidx.swiperefreshlayout.widget.CircleImageView mCircleView;
    private int mCircleViewIndex;
     int mCurrentTargetOffsetTop;
     int mCustomSlingshotDistance;
    private final android.view.animation.DecelerateInterpolator mDecelerateInterpolator;
    protected int mFrom;
    private float mInitialDownY;
    private float mInitialMotionY;
    private boolean mIsBeingDragged;
     androidx.swiperefreshlayout.widget.SwipeRefreshLayout$OnRefreshListener mListener;
    private int mMediumAnimationDuration;
    private boolean mNestedScrollInProgress;
    private final androidx.core.view.NestedScrollingChildHelper mNestedScrollingChildHelper;
    private final androidx.core.view.NestedScrollingParentHelper mNestedScrollingParentHelper;
     boolean mNotify;
    protected int mOriginalOffsetTop;
    private final int[] mParentOffsetInWindow;
    private final int[] mParentScrollConsumed;
     androidx.swiperefreshlayout.widget.CircularProgressDrawable mProgress;
    private android.view.animation.Animation$AnimationListener mRefreshListener;
     boolean mRefreshing;
    private boolean mReturningToStart;
     boolean mScale;
    private android.view.animation.Animation mScaleAnimation;
    private android.view.animation.Animation mScaleDownAnimation;
    private android.view.animation.Animation mScaleDownToStartAnimation;
     int mSpinnerOffsetEnd;
     float mStartingScale;
    private android.view.View mTarget;
    private float mTotalDragDistance;
    private float mTotalUnconsumed;
    private int mTouchSlop;
     boolean mUsingCustomStart;

    static {
        v0 = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.class;
        // virtual: java.lang.Class.getSimpleName -> java.lang.String
        result = java.lang.Class.getSimpleName(v0);
        v0 = result;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.LOG_TAG = v0; // static java.lang.String
        v0 = 1;
        v0 = new int[v0];
        v1 = 0;
        v2 = 16842766;
        v0[v0] = v2;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.LAYOUT_ATTRS = v0; // static int[]
        return;
    }

    public void SwipeRefreshLayout(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.swiperefreshlayout.widget.SwipeRefreshLayout(v2, v0); */ androidx.swiperefreshlayout.widget.SwipeRefreshLayout.<init>(v1, v2, v0);
        return;
    }

    public void SwipeRefreshLayout(android.content.Context p0, android.util.AttributeSet p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v5 = /* new android.view.ViewGroup(v6, v7); */ android.view.ViewGroup.<init>(v5, v6, v7);
        v0 = 0;
        v5.mRefreshing = v0; // boolean
        v1 = -1.0f; // 0xbf800000
        v5.mTotalDragDistance = v1; // float
        v1 = 2;
        v2 = new int[v1];
        v5.mParentScrollConsumed = v2; // int[]
        v1 = new int[v1];
        v5.mParentOffsetInWindow = v1; // int[]
        v1 = -1;
        v5.mActivePointerId = v1; // int
        v5.mCircleViewIndex = v1; // int
        v1 = new androidx.swiperefreshlayout.widget.SwipeRefreshLayout$1();
        v1 = /* new androidx.swiperefreshlayout.widget.SwipeRefreshLayout$1(v5); */ androidx.swiperefreshlayout.widget.SwipeRefreshLayout$1.<init>(v1, v5);
        v5.mRefreshListener = v1; // android.view.animation.Animation$AnimationListener
        v1 = new androidx.swiperefreshlayout.widget.SwipeRefreshLayout$6();
        v1 = /* new androidx.swiperefreshlayout.widget.SwipeRefreshLayout$6(v5); */ androidx.swiperefreshlayout.widget.SwipeRefreshLayout$6.<init>(v1, v5);
        v5.mAnimateToCorrectPosition = v1; // android.view.animation.Animation
        v1 = new androidx.swiperefreshlayout.widget.SwipeRefreshLayout$7();
        v1 = /* new androidx.swiperefreshlayout.widget.SwipeRefreshLayout$7(v5); */ androidx.swiperefreshlayout.widget.SwipeRefreshLayout$7.<init>(v1, v5);
        v5.mAnimateToStartPosition = v1; // android.view.animation.Animation
        // static: android.view.ViewConfiguration.get -> android.view.ViewConfiguration
        result = android.view.ViewConfiguration.get(v6);
        v1 = result;
        // virtual: android.view.ViewConfiguration.getScaledTouchSlop -> int
        result = android.view.ViewConfiguration.getScaledTouchSlop(v1);
        v1 = result;
        v5.mTouchSlop = v1; // int
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getResources -> android.content.res.Resources
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getResources(v5);
        v1 = result;
        v2 = 17694721;
        // virtual: android.content.res.Resources.getInteger -> int
        result = android.content.res.Resources.getInteger(v1, v2);
        v1 = result;
        v5.mMediumAnimationDuration = v1; // int
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.setWillNotDraw(v5, v0);
        v1 = new android.view.animation.DecelerateInterpolator();
        v2 = 2.0f; // 0x40000000
        v1 = /* new android.view.animation.DecelerateInterpolator(v2); */ android.view.animation.DecelerateInterpolator.<init>(v1, v2);
        v5.mDecelerateInterpolator = v1; // android.view.animation.DecelerateInterpolator
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getResources -> android.content.res.Resources
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getResources(v5);
        v1 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v1);
        v1 = result;
        v2 = v1.density; // float
        v3 = 40.0f; // 0x42200000
        v2 = v2 * v3;
        v2 = (int) v2;
        v5.mCircleDiameter = v2; // int
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.createProgressView(v5);
        v2 = 1;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.setChildrenDrawingOrderEnabled(v5, v2);
        v3 = v1.density; // float
        v4 = 64.0f; // 0x42800000
        v3 = v3 * v4;
        v3 = (int) v3;
        v5.mSpinnerOffsetEnd = v3; // int
        v3 = (float) v3;
        v5.mTotalDragDistance = v3; // float
        v3 = new androidx.core.view.NestedScrollingParentHelper();
        v3 = /* new androidx.core.view.NestedScrollingParentHelper(v5); */ androidx.core.view.NestedScrollingParentHelper.<init>(v3, v5);
        v5.mNestedScrollingParentHelper = v3; // androidx.core.view.NestedScrollingParentHelper
        v3 = new androidx.core.view.NestedScrollingChildHelper();
        v3 = /* new androidx.core.view.NestedScrollingChildHelper(v5); */ androidx.core.view.NestedScrollingChildHelper.<init>(v3, v5);
        v5.mNestedScrollingChildHelper = v3; // androidx.core.view.NestedScrollingChildHelper
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.setNestedScrollingEnabled(v5, v2);
        v3 = v5.mCircleDiameter; // int
        v3 = -v3;
        v5.mCurrentTargetOffsetTop = v3; // int
        v5.mOriginalOffsetTop = v3; // int
        v3 = 1.0f; // 0x3f800000
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.moveToStart(v5, v3);
        v3 = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.LAYOUT_ATTRS; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v6, v7, v3);
        v3 = result;
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v3, v0, v2);
        v0 = result;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.setEnabled(v5, v0);
        android.content.res.TypedArray.recycle(v3);
        return;
    }

    private void animateOffsetToCorrectPosition(int p0, android.view.animation.Animation$AnimationListener p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v3.mFrom = v4; // int
        v0 = v3.mAnimateToCorrectPosition; // android.view.animation.Animation
        android.view.animation.Animation.reset(v0);
        v0 = v3.mAnimateToCorrectPosition; // android.view.animation.Animation
        v1 = 200L;
        android.view.animation.Animation.setDuration(v0, v1, v2);
        v0 = v3.mAnimateToCorrectPosition; // android.view.animation.Animation
        v1 = v3.mDecelerateInterpolator; // android.view.animation.DecelerateInterpolator
        android.view.animation.Animation.setInterpolator(v0, v1);
        if (v5 == null) goto L_0044;
        v0 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        androidx.swiperefreshlayout.widget.CircleImageView.setAnimationListener(v0, v5);
        v0 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        androidx.swiperefreshlayout.widget.CircleImageView.clearAnimation(v0);
        v0 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        v1 = v3.mAnimateToCorrectPosition; // android.view.animation.Animation
        androidx.swiperefreshlayout.widget.CircleImageView.startAnimation(v0, v1);
        return;
    }

    private void animateOffsetToStartPosition(int p0, android.view.animation.Animation$AnimationListener p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v0 = v3.mScale; // boolean
        if (v0 == null) goto L_001c;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.startScaleDownReturnToStartAnimation(v3, v4, v5);
        goto L_006c;
        v3.mFrom = v4; // int
        v0 = v3.mAnimateToStartPosition; // android.view.animation.Animation
        android.view.animation.Animation.reset(v0);
        v0 = v3.mAnimateToStartPosition; // android.view.animation.Animation
        v1 = 200L;
        android.view.animation.Animation.setDuration(v0, v1, v2);
        v0 = v3.mAnimateToStartPosition; // android.view.animation.Animation
        v1 = v3.mDecelerateInterpolator; // android.view.animation.DecelerateInterpolator
        android.view.animation.Animation.setInterpolator(v0, v1);
        if (v5 == null) goto L_0054;
        v0 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        androidx.swiperefreshlayout.widget.CircleImageView.setAnimationListener(v0, v5);
        v0 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        androidx.swiperefreshlayout.widget.CircleImageView.clearAnimation(v0);
        v0 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        v1 = v3.mAnimateToStartPosition; // android.view.animation.Animation
        androidx.swiperefreshlayout.widget.CircleImageView.startAnimation(v0, v1);
        return;
    }

    private void createProgressView() {
        v3 = this;
        v0 = new androidx.swiperefreshlayout.widget.CircleImageView();
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getContext -> android.content.Context
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getContext(v3);
        v1 = result;
        v2 = -328966;
        v0 = /* new androidx.swiperefreshlayout.widget.CircleImageView(v1, v2); */ androidx.swiperefreshlayout.widget.CircleImageView.<init>(v0, v1, v2);
        v3.mCircleView = v0; // androidx.swiperefreshlayout.widget.CircleImageView
        v0 = new androidx.swiperefreshlayout.widget.CircularProgressDrawable();
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getContext -> android.content.Context
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getContext(v3);
        v1 = result;
        v0 = /* new androidx.swiperefreshlayout.widget.CircularProgressDrawable(v1); */ androidx.swiperefreshlayout.widget.CircularProgressDrawable.<init>(v0, v1);
        v3.mProgress = v0; // androidx.swiperefreshlayout.widget.CircularProgressDrawable
        v1 = 1;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.setStyle(v0, v1);
        v0 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        v1 = v3.mProgress; // androidx.swiperefreshlayout.widget.CircularProgressDrawable
        androidx.swiperefreshlayout.widget.CircleImageView.setImageDrawable(v0, v1);
        v0 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        v1 = 8;
        androidx.swiperefreshlayout.widget.CircleImageView.setVisibility(v0, v1);
        v0 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.addView(v3, v0);
        return;
    }

    private void ensureTarget() {
        v3 = this;
        v0 = v3.mTarget; // android.view.View
        if (v0 != null) goto L_003e;
        v0 = 0;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getChildCount -> int
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getChildCount(v3);
        v1 = result;
        if (v0 >= v1) goto L_003e;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getChildAt -> android.view.View
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getChildAt(v3, v0);
        v1 = result;
        v2 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v1, v2);
        v2 = result;
        if (v2 != null) goto L_0038;
        v3.mTarget = v1; // android.view.View
        goto L_003e;
        v0 = v0 + 1;
        goto L_000e;
        return;
    }

    private void finishSpinner(float p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mTotalDragDistance; // float
        v0 = cmpl-float(v4, v0);
        if (v0 <= 0) goto L_001e;
        v0 = 1;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.setRefreshing(v3, v0, v0);
        goto L_005a;
        v0 = 0;
        v3.mRefreshing = v0; // boolean
        v1 = v3.mProgress; // androidx.swiperefreshlayout.widget.CircularProgressDrawable
        v2 = 0;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.setStartEndTrim(v1, v2, v2);
        v1 = 0;
        v2 = v3.mScale; // boolean
        if (v2 != null) goto L_0046;
        v2 = new androidx.swiperefreshlayout.widget.SwipeRefreshLayout$5();
        v2 = /* new androidx.swiperefreshlayout.widget.SwipeRefreshLayout$5(v3); */ androidx.swiperefreshlayout.widget.SwipeRefreshLayout$5.<init>(v2, v3);
        v1 = v2;
        v2 = v3.mCurrentTargetOffsetTop; // int
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.animateOffsetToStartPosition(v3, v2, v1);
        v2 = v3.mProgress; // androidx.swiperefreshlayout.widget.CircularProgressDrawable
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.setArrowEnabled(v2, v0);
        return;
    }

    private boolean isAnimationRunning(android.view.animation.Animation p0) {
        v1 = this;
        v2 = p0;
        if (v2 == null) goto L_0028;
        // virtual: android.view.animation.Animation.hasStarted -> boolean
        result = android.view.animation.Animation.hasStarted(v2);
        v0 = result;
        if (v0 == null) goto L_0028;
        // virtual: android.view.animation.Animation.hasEnded -> boolean
        result = android.view.animation.Animation.hasEnded(v2);
        v0 = result;
        if (v0 != null) goto L_0028;
        v0 = 1;
        goto L_002a;
        v0 = 0;
        return v0;
    }

    private void moveSpinner(float p0) {
        v16 = this;
        v17 = p0;
        v0 = v16;
        v1 = v0.mProgress; // androidx.swiperefreshlayout.widget.CircularProgressDrawable
        v2 = 1;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.setArrowEnabled(v1, v2);
        v1 = v0.mTotalDragDistance; // float
        v1 = v17 / v1;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v1);
        v2 = result;
        v3 = 1.0f; // 0x3f800000
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v3, v2);
        v2 = result;
        v4 = (double) v2;
        v6 = 4600877379321698714L;
        v4 -= v6;
        v6 = 0L;
        // static: java.lang.Math.max -> double
        result = java.lang.Math.max(v4, v5, v6, v7);
        v4 = result;
        v4 = (float) v4;
        v5 = 5.0f; // 0x40a00000
        v4 = v4 * v5;
        v5 = 3.0f; // 0x40400000
        v4 /= v5;
        result = java.lang.Math.abs(v17); // float
        v5 = result;
        v6 = v0.mTotalDragDistance; // float
        v5 -= v6;
        v6 = v0.mCustomSlingshotDistance; // int
        if (v6 <= 0) goto L_0078;
        v6 = (float) v6;
        goto L_0092;
        v6 = v0.mUsingCustomStart; // boolean
        if (v6 == null) goto L_008c;
        v6 = v0.mSpinnerOffsetEnd; // int
        v7 = v0.mOriginalOffsetTop; // int
        v6 -= v7;
        goto L_0074;
        v6 = v0.mSpinnerOffsetEnd; // int
        goto L_0074;
        v7 = 2.0f; // 0x40000000
        v8 = v6 * v7;
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v5, v8);
        v8 = result;
        v8 /= v6;
        v9 = 0;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v9, v8);
        v8 = result;
        v10 = 4.0f; // 0x40800000
        v11 = v8 / v10;
        v11 = (double) v11;
        v10 = v8 / v10;
        v13 = (double) v10;
        v9 = 4611686018427387904L;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v13, v14, v9, v10);
        v9 = result;
        v11 -= v9;
        v9 = (float) v11;
        v9 = v9 * v7;
        v10 = v6 * v9;
        v10 = v10 * v7;
        v11 = v0.mOriginalOffsetTop; // int
        v12 = v6 * v2;
        v12 += v10;
        v12 = (int) v12;
        v11 += v12;
        v12 = v0.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        // virtual: androidx.swiperefreshlayout.widget.CircleImageView.getVisibility -> int
        result = androidx.swiperefreshlayout.widget.CircleImageView.getVisibility(v12);
        v12 = result;
        if (v12 == null) goto L_0104;
        v12 = v0.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        v13 = 0;
        androidx.swiperefreshlayout.widget.CircleImageView.setVisibility(v12, v13);
        v12 = v0.mScale; // boolean
        if (v12 != null) goto L_0120;
        v12 = v0.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        androidx.swiperefreshlayout.widget.CircleImageView.setScaleX(v12, v3);
        v12 = v0.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        androidx.swiperefreshlayout.widget.CircleImageView.setScaleY(v12, v3);
        v12 = v0.mScale; // boolean
        if (v12 == null) goto L_013e;
        v12 = v0.mTotalDragDistance; // float
        v12 = v17 / v12;
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v3, v12);
        v12 = result;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.setAnimationProgress(v0, v12);
        v12 = v0.mTotalDragDistance; // float
        v12 = cmpg-float(v17, v12);
        if (v12 >= 0) goto L_0176;
        v12 = v0.mProgress; // androidx.swiperefreshlayout.widget.CircularProgressDrawable
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable.getAlpha -> int
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable.getAlpha(v12);
        v12 = result;
        v13 = 76;
        if (v12 <= v13) goto L_01a0;
        v12 = v0.mAlphaStartAnimation; // android.view.animation.Animation
        // direct: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.isAnimationRunning -> boolean
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.isAnimationRunning(v0, v12);
        v12 = result;
        if (v12 != null) goto L_01a0;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.startProgressAlphaStartAnimation(v16);
        goto L_01a0;
        v12 = v0.mProgress; // androidx.swiperefreshlayout.widget.CircularProgressDrawable
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable.getAlpha -> int
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable.getAlpha(v12);
        v12 = result;
        v13 = 255;
        if (v12 >= v13) goto L_01a0;
        v12 = v0.mAlphaMaxAnimation; // android.view.animation.Animation
        // direct: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.isAnimationRunning -> boolean
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.isAnimationRunning(v0, v12);
        v12 = result;
        if (v12 != null) goto L_01a0;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.startProgressAlphaMaxAnimation(v16);
        v12 = 1061997773;
        v13 = v4 * v12;
        v14 = v0.mProgress; // androidx.swiperefreshlayout.widget.CircularProgressDrawable
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v12, v13);
        v12 = result;
        v15 = 0;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.setStartEndTrim(v14, v15, v12);
        v12 = v0.mProgress; // androidx.swiperefreshlayout.widget.CircularProgressDrawable
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v3, v4);
        v3 = result;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.setArrowScale(v12, v3);
        v3 = -0.25f; // 0xbe800000
        v12 = 1053609165;
        v12 = v12 * v4;
        v12 += v3;
        v7 = v7 * v9;
        v12 += v7;
        v3 = 0.5f; // 0x3f000000
        v12 = v12 * v3;
        v3 = v0.mProgress; // androidx.swiperefreshlayout.widget.CircularProgressDrawable
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.setProgressRotation(v3, v12);
        v3 = v0.mCurrentTargetOffsetTop; // int
        v3 = v11 - v3;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.setTargetOffsetTopAndBottom(v0, v3);
        return;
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
        if (v1 != v2) goto L_0036;
        if (v0 != null) goto L_0028;
        v2 = 1;
        goto L_002a;
        v2 = 0;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v5, v2);
        v3 = result;
        v4.mActivePointerId = v3; // int
        return;
    }

    private void setColorViewAlpha(int p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        // virtual: androidx.swiperefreshlayout.widget.CircleImageView.getBackground -> android.graphics.drawable.Drawable
        result = androidx.swiperefreshlayout.widget.CircleImageView.getBackground(v0);
        v0 = result;
        android.graphics.drawable.Drawable.setAlpha(v0, v2);
        v0 = v1.mProgress; // androidx.swiperefreshlayout.widget.CircularProgressDrawable
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.setAlpha(v0, v2);
        return;
    }

    private void setRefreshing(boolean p0, boolean p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = v2.mRefreshing; // boolean
        if (v0 == v3) goto L_0040;
        v2.mNotify = v4; // boolean
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.ensureTarget(v2);
        v2.mRefreshing = v3; // boolean
        if (v3 == null) goto L_0036;
        v0 = v2.mCurrentTargetOffsetTop; // int
        v1 = v2.mRefreshListener; // android.view.animation.Animation$AnimationListener
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.animateOffsetToCorrectPosition(v2, v0, v1);
        goto L_0040;
        v0 = v2.mRefreshListener; // android.view.animation.Animation$AnimationListener
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.startScaleDownAnimation(v2, v0);
        return;
    }

    private android.view.animation.Animation startAlphaAnimation(int p0, int p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v0 = new androidx.swiperefreshlayout.widget.SwipeRefreshLayout$4();
        v0 = /* new androidx.swiperefreshlayout.widget.SwipeRefreshLayout$4(v3, v4, v5); */ androidx.swiperefreshlayout.widget.SwipeRefreshLayout$4.<init>(v0, v3, v4, v5);
        v1 = 300L;
        android.view.animation.Animation.setDuration(v0, v1, v2);
        v1 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        v2 = 0;
        androidx.swiperefreshlayout.widget.CircleImageView.setAnimationListener(v1, v2);
        v1 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        androidx.swiperefreshlayout.widget.CircleImageView.clearAnimation(v1);
        v1 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        androidx.swiperefreshlayout.widget.CircleImageView.startAnimation(v1, v0);
        return v0;
    }

    private void startDragging(float p0) {
        v4 = this;
        v5 = p0;
        v0 = v4.mInitialDownY; // float
        v1 = v5 - v0;
        v2 = v4.mTouchSlop; // int
        v3 = (float) v2;
        v3 = cmpl-float(v1, v3);
        if (v3 <= 0) goto L_0042;
        v3 = v4.mIsBeingDragged; // boolean
        if (v3 != null) goto L_0042;
        v2 = (float) v2;
        v0 += v2;
        v4.mInitialMotionY = v0; // float
        v0 = 1;
        v4.mIsBeingDragged = v0; // boolean
        v0 = v4.mProgress; // androidx.swiperefreshlayout.widget.CircularProgressDrawable
        v2 = 76;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.setAlpha(v0, v2);
        return;
    }

    private void startProgressAlphaMaxAnimation() {
        v2 = this;
        v0 = v2.mProgress; // androidx.swiperefreshlayout.widget.CircularProgressDrawable
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable.getAlpha -> int
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable.getAlpha(v0);
        v0 = result;
        v1 = 255;
        // direct: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.startAlphaAnimation -> android.view.animation.Animation
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.startAlphaAnimation(v2, v0, v1);
        v0 = result;
        v2.mAlphaMaxAnimation = v0; // android.view.animation.Animation
        return;
    }

    private void startProgressAlphaStartAnimation() {
        v2 = this;
        v0 = v2.mProgress; // androidx.swiperefreshlayout.widget.CircularProgressDrawable
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable.getAlpha -> int
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable.getAlpha(v0);
        v0 = result;
        v1 = 76;
        // direct: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.startAlphaAnimation -> android.view.animation.Animation
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.startAlphaAnimation(v2, v0, v1);
        v0 = result;
        v2.mAlphaStartAnimation = v0; // android.view.animation.Animation
        return;
    }

    private void startScaleDownReturnToStartAnimation(int p0, android.view.animation.Animation$AnimationListener p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v3.mFrom = v4; // int
        v0 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        // virtual: androidx.swiperefreshlayout.widget.CircleImageView.getScaleX -> float
        result = androidx.swiperefreshlayout.widget.CircleImageView.getScaleX(v0);
        v0 = result;
        v3.mStartingScale = v0; // float
        v0 = new androidx.swiperefreshlayout.widget.SwipeRefreshLayout$8();
        v0 = /* new androidx.swiperefreshlayout.widget.SwipeRefreshLayout$8(v3); */ androidx.swiperefreshlayout.widget.SwipeRefreshLayout$8.<init>(v0, v3);
        v3.mScaleDownToStartAnimation = v0; // android.view.animation.Animation
        v1 = 150L;
        android.view.animation.Animation.setDuration(v0, v1, v2);
        if (v5 == null) goto L_0046;
        v0 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        androidx.swiperefreshlayout.widget.CircleImageView.setAnimationListener(v0, v5);
        v0 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        androidx.swiperefreshlayout.widget.CircleImageView.clearAnimation(v0);
        v0 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        v1 = v3.mScaleDownToStartAnimation; // android.view.animation.Animation
        androidx.swiperefreshlayout.widget.CircleImageView.startAnimation(v0, v1);
        return;
    }

    private void startScaleUpAnimation(android.view.animation.Animation$AnimationListener p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        v1 = 0;
        androidx.swiperefreshlayout.widget.CircleImageView.setVisibility(v0, v1);
        v0 = v3.mProgress; // androidx.swiperefreshlayout.widget.CircularProgressDrawable
        v1 = 255;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.setAlpha(v0, v1);
        v0 = new androidx.swiperefreshlayout.widget.SwipeRefreshLayout$2();
        v0 = /* new androidx.swiperefreshlayout.widget.SwipeRefreshLayout$2(v3); */ androidx.swiperefreshlayout.widget.SwipeRefreshLayout$2.<init>(v0, v3);
        v3.mScaleAnimation = v0; // android.view.animation.Animation
        v1 = v3.mMediumAnimationDuration; // int
        v1 = (long) v1;
        android.view.animation.Animation.setDuration(v0, v1, v2);
        if (v4 == null) goto L_004a;
        v0 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        androidx.swiperefreshlayout.widget.CircleImageView.setAnimationListener(v0, v4);
        v0 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        androidx.swiperefreshlayout.widget.CircleImageView.clearAnimation(v0);
        v0 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        v1 = v3.mScaleAnimation; // android.view.animation.Animation
        androidx.swiperefreshlayout.widget.CircleImageView.startAnimation(v0, v1);
        return;
    }

    public void method_33486() {
        v3 = this;
        v0 = v3.mChildScrollUpCallback; // androidx.swiperefreshlayout.widget.SwipeRefreshLayout$OnChildScrollUpCallback
        if (v0 == null) goto L_001a;
        v1 = v3.mTarget; // android.view.View
        // interface: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$OnChildScrollUpCallback.canChildScrollUp -> boolean
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout$OnChildScrollUpCallback.canChildScrollUp(v0, v3, v1);
        v0 = result;
        return v0;
        v0 = v3.mTarget; // android.view.View
        v1 = (v0 instanceof android.widget.ListView) ? 1 : 0;
        v2 = -1;
        if (v1 == null) goto L_0036;
        v0 = (android.widget.ListView) v0;
        // static: androidx.core.widget.ListViewCompat.canScrollList -> boolean
        result = androidx.core.widget.ListViewCompat.canScrollList(v0, v2);
        v0 = result;
        return v0;
        // virtual: android.view.View.canScrollVertically -> boolean
        result = android.view.View.canScrollVertically(v0, v2);
        v0 = result;
        return v0;
    }

    public void method_33488() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.mNestedScrollingChildHelper; // androidx.core.view.NestedScrollingChildHelper
        // virtual: androidx.core.view.NestedScrollingChildHelper.dispatchNestedFling -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.dispatchNestedFling(v0, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public void method_33489() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mNestedScrollingChildHelper; // androidx.core.view.NestedScrollingChildHelper
        // virtual: androidx.core.view.NestedScrollingChildHelper.dispatchNestedPreFling -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.dispatchNestedPreFling(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public void method_33490() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.mNestedScrollingChildHelper; // androidx.core.view.NestedScrollingChildHelper
        // virtual: androidx.core.view.NestedScrollingChildHelper.dispatchNestedPreScroll -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.dispatchNestedPreScroll(v0, v2, v3, v4, v5);
        v0 = result;
        return v0;
    }

    public void method_33491() {
        v6 = this;
        v7 = v16;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        v0 = v6.mNestedScrollingChildHelper; // androidx.core.view.NestedScrollingChildHelper
        v1 = v7;
        v2 = v8;
        v3 = v9;
        v4 = v10;
        v5 = v11;
        result = androidx.core.view.NestedScrollingChildHelper.dispatchNestedScroll(v0, v1, v2, v3, v4, v5); // boolean
        v0 = result;
        return v0;
    }

    protected void method_33496() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mCircleViewIndex; // int
        if (v0 >= 0) goto L_0016;
        return v4;
        v1 = v3 + -1;
        if (v4 != v1) goto L_0020;
        return v0;
        if (v4 < v0) goto L_002a;
        v0 = v4 + 1;
        return v0;
        return v4;
    }

    public void method_33500() {
        v1 = this;
        v0 = v1.mNestedScrollingParentHelper; // androidx.core.view.NestedScrollingParentHelper
        // virtual: androidx.core.view.NestedScrollingParentHelper.getNestedScrollAxes -> int
        result = androidx.core.view.NestedScrollingParentHelper.getNestedScrollAxes(v0);
        v0 = result;
        return v0;
    }

    public void method_33505() {
        v1 = this;
        v0 = v1.mCircleDiameter; // int
        return v0;
    }

    public void method_33506() {
        v1 = this;
        v0 = v1.mSpinnerOffsetEnd; // int
        return v0;
    }

    public void method_33507() {
        v1 = this;
        v0 = v1.mOriginalOffsetTop; // int
        return v0;
    }

    public void method_33509() {
        v1 = this;
        v0 = v1.mNestedScrollingChildHelper; // androidx.core.view.NestedScrollingChildHelper
        // virtual: androidx.core.view.NestedScrollingChildHelper.hasNestedScrollingParent -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.hasNestedScrollingParent(v0);
        v0 = result;
        return v0;
    }

    public void method_33512() {
        v1 = this;
        v0 = v1.mNestedScrollingChildHelper; // androidx.core.view.NestedScrollingChildHelper
        // virtual: androidx.core.view.NestedScrollingChildHelper.isNestedScrollingEnabled -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.isNestedScrollingEnabled(v0);
        v0 = result;
        return v0;
    }

    public void method_33513() {
        v1 = this;
        v0 = v1.mRefreshing; // boolean
        return v0;
    }

     void method_33515() {
        v3 = this;
        v4 = v9;
        v0 = 0;
        v1 = v3.mFrom; // int
        v2 = v3.mOriginalOffsetTop; // int
        v2 -= v1;
        v2 = (float) v2;
        v2 = v2 * v4;
        v2 = (int) v2;
        v1 += v2;
        v0 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        // virtual: androidx.swiperefreshlayout.widget.CircleImageView.getTop -> int
        result = androidx.swiperefreshlayout.widget.CircleImageView.getTop(v0);
        v0 = result;
        v0 = v1 - v0;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.setTargetOffsetTopAndBottom(v3, v0);
        return;
    }

    protected void method_33516() {
        v0 = this;
        android.view.ViewGroup.onDetachedFromWindow(v0);
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.reset(v0);
        return;
    }

    public void method_33517() {
        v4 = this;
        v5 = v10;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.ensureTarget(v4);
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v5);
        v0 = result;
        v1 = v4.mReturningToStart; // boolean
        v2 = 0;
        if (v1 == null) goto L_0028;
        if (v0 != null) goto L_0028;
        v4.mReturningToStart = v2; // boolean
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.isEnabled -> boolean
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.isEnabled(v4);
        v1 = result;
        if (v1 == null) goto L_00f8;
        v1 = v4.mReturningToStart; // boolean
        if (v1 != null) goto L_00f8;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.canChildScrollUp -> boolean
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.canChildScrollUp(v4);
        v1 = result;
        if (v1 != null) goto L_00f8;
        v1 = v4.mRefreshing; // boolean
        if (v1 != null) goto L_00f8;
        v1 = v4.mNestedScrollInProgress; // boolean
        if (v1 == null) goto L_005a;
        goto L_00f8;
        v1 = -1;
        switch (v0) { /* packed/sparse-switch */ }
        goto L_00f2;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.onSecondaryPointerUp(v4, v5);
        goto L_00f2;
        v3 = v4.mActivePointerId; // int
        if (v3 != v1) goto L_0086;
        v1 = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.LOG_TAG; // static java.lang.String
        v3 = "Got ACTION_MOVE event but don't have an active pointer id.";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v3);
        return v2;
        // virtual: android.view.MotionEvent.findPointerIndex -> int
        result = android.view.MotionEvent.findPointerIndex(v5, v3);
        v1 = result;
        if (v1 >= 0) goto L_0094;
        return v2;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v5, v1);
        v2 = result;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.startDragging(v4, v2);
        goto L_00f2;
        v4.mIsBeingDragged = v2; // boolean
        v4.mActivePointerId = v1; // int
        goto L_00f2;
        v1 = v4.mOriginalOffsetTop; // int
        v3 = v4.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        // virtual: androidx.swiperefreshlayout.widget.CircleImageView.getTop -> int
        result = androidx.swiperefreshlayout.widget.CircleImageView.getTop(v3);
        v3 = result;
        v1 -= v3;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.setTargetOffsetTopAndBottom(v4, v1);
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v5, v2);
        v1 = result;
        v4.mActivePointerId = v1; // int
        v4.mIsBeingDragged = v2; // boolean
        // virtual: android.view.MotionEvent.findPointerIndex -> int
        result = android.view.MotionEvent.findPointerIndex(v5, v1);
        v1 = result;
        if (v1 >= 0) goto L_00e4;
        return v2;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v5, v1);
        v2 = result;
        v4.mInitialDownY = v2; // float
        v1 = v4.mIsBeingDragged; // boolean
        return v1;
        return v2;
        v0 = v0;
        goto L_0104;
        // filled-new-array byte()
        // filled-new-array byte()
        v0 = v4;
    }

    protected void method_33518() {
        v15 = this;
        v16 = v25;
        v17 = v26;
        v18 = v27;
        v19 = v28;
        v20 = v29;
        v0 = v15;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getMeasuredWidth -> int
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getMeasuredWidth(v15);
        v1 = result;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getMeasuredHeight -> int
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getMeasuredHeight(v15);
        v2 = result;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getChildCount -> int
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getChildCount(v15);
        v3 = result;
        if (v3 != null) goto L_0038;
        return;
        v3 = v0.mTarget; // android.view.View
        if (v3 != null) goto L_0046;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.ensureTarget(v15);
        v3 = v0.mTarget; // android.view.View
        if (v3 != null) goto L_0050;
        return;
        v3 = v0.mTarget; // android.view.View
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getPaddingLeft -> int
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getPaddingLeft(v15);
        v4 = result;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getPaddingTop -> int
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getPaddingTop(v15);
        v5 = result;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getPaddingLeft -> int
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getPaddingLeft(v15);
        v6 = result;
        v6 = v1 - v6;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getPaddingRight -> int
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getPaddingRight(v15);
        v7 = result;
        v6 -= v7;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getPaddingTop -> int
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getPaddingTop(v15);
        v7 = result;
        v7 = v2 - v7;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getPaddingBottom -> int
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getPaddingBottom(v15);
        v8 = result;
        v7 -= v8;
        v8 = v4 + v6;
        v9 = v5 + v7;
        android.view.View.layout(v3, v4, v5, v8, v9);
        v8 = v0.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        // virtual: androidx.swiperefreshlayout.widget.CircleImageView.getMeasuredWidth -> int
        result = androidx.swiperefreshlayout.widget.CircleImageView.getMeasuredWidth(v8);
        v8 = result;
        v9 = v0.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        // virtual: androidx.swiperefreshlayout.widget.CircleImageView.getMeasuredHeight -> int
        result = androidx.swiperefreshlayout.widget.CircleImageView.getMeasuredHeight(v9);
        v9 = result;
        v10 = v0.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        v11 = v1 / 2;
        v12 = v8 / 2;
        v11 -= v12;
        v12 = v0.mCurrentTargetOffsetTop; // int
        v13 = v1 / 2;
        v14 = v8 / 2;
        v13 += v14;
        v14 = v12 + v9;
        androidx.swiperefreshlayout.widget.CircleImageView.layout(v10, v11, v12, v13, v14);
        return;
    }

    public void method_33519() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        android.view.ViewGroup.onMeasure(v5, v6, v7);
        v0 = v5.mTarget; // android.view.View
        if (v0 != null) goto L_0020;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.ensureTarget(v5);
        v0 = v5.mTarget; // android.view.View
        if (v0 != null) goto L_002a;
        return;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getMeasuredWidth -> int
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getMeasuredWidth(v5);
        v1 = result;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getPaddingLeft -> int
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getPaddingLeft(v5);
        v2 = result;
        v1 -= v2;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getPaddingRight -> int
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getPaddingRight(v5);
        v2 = result;
        v1 -= v2;
        v2 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v1, v2);
        v1 = result;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getMeasuredHeight -> int
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getMeasuredHeight(v5);
        v3 = result;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getPaddingTop -> int
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getPaddingTop(v5);
        v4 = result;
        v3 -= v4;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getPaddingBottom -> int
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getPaddingBottom(v5);
        v4 = result;
        v3 -= v4;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v3, v2);
        v3 = result;
        android.view.View.measure(v0, v1, v3);
        v0 = v5.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        v1 = v5.mCircleDiameter; // int
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v1, v2);
        v1 = result;
        v3 = v5.mCircleDiameter; // int
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v3, v2);
        v2 = result;
        androidx.swiperefreshlayout.widget.CircleImageView.measure(v0, v1, v2);
        v0 = -1;
        v5.mCircleViewIndex = v0; // int
        v0 = 0;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getChildCount -> int
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getChildCount(v5);
        v1 = result;
        if (v0 >= v1) goto L_00d0;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getChildAt -> android.view.View
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getChildAt(v5, v0);
        v1 = result;
        v2 = v5.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        if (v1 != v2) goto L_00ca;
        v5.mCircleViewIndex = v0; // int
        goto L_00d0;
        v0 = v0 + 1;
        goto L_00a8;
        return;
    }

    public void method_33520() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.dispatchNestedFling -> boolean
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.dispatchNestedFling(v1, v3, v4, v5);
        v0 = result;
        return v0;
    }

    public void method_33521() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.dispatchNestedPreFling -> boolean
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.dispatchNestedPreFling(v1, v3, v4);
        v0 = result;
        return v0;
    }

    public void method_33522() {
        v6 = this;
        v7 = v15;
        v8 = v16;
        v9 = v17;
        v10 = v18;
        v0 = 0;
        v1 = 1;
        if (v9 <= 0) goto L_0058;
        v2 = v6.mTotalUnconsumed; // float
        v3 = cmpl-float(v2, v0);
        if (v3 <= 0) goto L_0058;
        v3 = (float) v9;
        v3 = cmpl-float(v3, v2);
        if (v3 <= 0) goto L_0042;
        v2 = (int) v2;
        v2 = v9 - v2;
        v0[v10] = v2;
        v6.mTotalUnconsumed = v0; // float
        goto L_004e;
        v3 = (float) v9;
        v2 -= v3;
        v6.mTotalUnconsumed = v2; // float
        v0[v10] = v9;
        v2 = v6.mTotalUnconsumed; // float
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.moveSpinner(v6, v2);
        v2 = v6.mUsingCustomStart; // boolean
        if (v2 == null) goto L_0092;
        if (v9 <= 0) goto L_0092;
        v2 = v6.mTotalUnconsumed; // float
        v0 = cmpl-float(v2, v0);
        if (v0 != null) goto L_0092;
        v0 = v0[v10];
        v0 = v9 - v0;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v0);
        v0 = result;
        if (v0 <= 0) goto L_0092;
        v0 = v6.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        v2 = 8;
        androidx.swiperefreshlayout.widget.CircleImageView.setVisibility(v0, v2);
        v0 = v6.mParentScrollConsumed; // int[]
        v2 = 0;
        v3 = v0[v10];
        v3 = v8 - v3;
        v4 = v0[v10];
        v4 = v9 - v4;
        v5 = 0;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.dispatchNestedPreScroll -> boolean
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.dispatchNestedPreScroll(v6, v3, v4, v0, v5);
        v3 = result;
        if (v3 == null) goto L_00d2;
        v3 = v0[v10];
        v4 = v0[v0];
        v3 += v4;
        v0[v10] = v3;
        v2 = v0[v10];
        v3 = v0[v0];
        v2 += v3;
        v0[v10] = v2;
        return;
    }

    public void method_33523() {
        v6 = this;
        v7 = v16;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        v5 = v6.mParentOffsetInWindow; // int[]
        v0 = v6;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.dispatchNestedScroll(v0, v1, v2, v3, v4, v5); // boolean
        v0 = v6.mParentOffsetInWindow; // int[]
        v1 = 1;
        v0 = v0[v0];
        v0 += v11;
        if (v0 >= 0) goto L_0062;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.canChildScrollUp -> boolean
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.canChildScrollUp(v6);
        v1 = result;
        if (v1 != null) goto L_0062;
        v1 = v6.mTotalUnconsumed; // float
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v0);
        v2 = result;
        v2 = (float) v2;
        v1 += v2;
        v6.mTotalUnconsumed = v1; // float
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.moveSpinner(v6, v1);
        return;
    }

    public void method_33524() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.mNestedScrollingParentHelper; // androidx.core.view.NestedScrollingParentHelper
        androidx.core.view.NestedScrollingParentHelper.onNestedScrollAccepted(v0, v2, v3, v4);
        v0 = v4 & 2;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.startNestedScroll -> boolean
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.startNestedScroll(v1, v0);
        v0 = 0;
        v1.mTotalUnconsumed = v0; // float
        v0 = 1;
        v1.mNestedScrollInProgress = v0; // boolean
        return;
    }

    public void method_33526() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.isEnabled -> boolean
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.isEnabled(v1);
        v0 = result;
        if (v0 == null) goto L_0038;
        v0 = v1.mReturningToStart; // boolean
        if (v0 != null) goto L_0038;
        v0 = v1.mRefreshing; // boolean
        if (v0 != null) goto L_0038;
        v0 = v4 & 2;
        if (v0 == null) goto L_0038;
        v0 = 1;
        goto L_003a;
        v0 = 0;
        return v0;
    }

    public void method_33527() {
        v3 = this;
        v4 = v9;
        v0 = v3.mNestedScrollingParentHelper; // androidx.core.view.NestedScrollingParentHelper
        androidx.core.view.NestedScrollingParentHelper.onStopNestedScroll(v0, v4);
        v0 = 0;
        v3.mNestedScrollInProgress = v0; // boolean
        v0 = v3.mTotalUnconsumed; // float
        v1 = 0;
        v2 = cmpl-float(v0, v1);
        if (v2 <= 0) goto L_0030;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.finishSpinner(v3, v0);
        v3.mTotalUnconsumed = v1; // float
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.stopNestedScroll(v3);
        return;
    }

    public void method_33528() {
        v6 = this;
        v7 = v12;
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v7);
        v0 = result;
        v1 = -1;
        v2 = v6.mReturningToStart; // boolean
        v3 = 0;
        if (v2 == null) goto L_0024;
        if (v0 != null) goto L_0024;
        v6.mReturningToStart = v3; // boolean
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.isEnabled -> boolean
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.isEnabled(v6);
        v2 = result;
        if (v2 == null) goto L_015c;
        v2 = v6.mReturningToStart; // boolean
        if (v2 != null) goto L_015c;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.canChildScrollUp -> boolean
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.canChildScrollUp(v6);
        v2 = result;
        if (v2 != null) goto L_015c;
        v2 = v6.mRefreshing; // boolean
        if (v2 != null) goto L_015c;
        v2 = v6.mNestedScrollInProgress; // boolean
        if (v2 == null) goto L_0058;
        goto L_015c;
        v2 = 0.5f; // 0x3f000000
        switch (v0) { /* packed/sparse-switch */ }
        goto L_0158;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.onSecondaryPointerUp(v6, v7);
        goto L_0158;
        // virtual: android.view.MotionEvent.getActionIndex -> int
        result = android.view.MotionEvent.getActionIndex(v7);
        v1 = result;
        if (v1 >= 0) goto L_008e;
        v2 = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.LOG_TAG; // static java.lang.String
        v4 = "Got ACTION_POINTER_DOWN event but have an invalid action index.";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v4);
        return v3;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v7, v1);
        v2 = result;
        v6.mActivePointerId = v2; // int
        goto L_0158;
        return v3;
        v4 = v6.mActivePointerId; // int
        // virtual: android.view.MotionEvent.findPointerIndex -> int
        result = android.view.MotionEvent.findPointerIndex(v7, v4);
        v1 = result;
        if (v1 >= 0) goto L_00c0;
        v2 = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.LOG_TAG; // static java.lang.String
        v4 = "Got ACTION_MOVE event but have an invalid active pointer id.";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v4);
        return v3;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v7, v1);
        v4 = result;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.startDragging(v6, v4);
        v5 = v6.mIsBeingDragged; // boolean
        if (v5 == null) goto L_0158;
        v5 = v6.mInitialMotionY; // float
        v5 = v4 - v5;
        v5 = v5 * v2;
        v2 = 0;
        v2 = cmpl-float(v5, v2);
        if (v2 <= 0) goto L_00f4;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.moveSpinner(v6, v5);
        goto L_0158;
        return v3;
        v4 = v6.mActivePointerId; // int
        // virtual: android.view.MotionEvent.findPointerIndex -> int
        result = android.view.MotionEvent.findPointerIndex(v7, v4);
        v1 = result;
        if (v1 >= 0) goto L_0118;
        v2 = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.LOG_TAG; // static java.lang.String
        v4 = "Got ACTION_UP event but don't have an active pointer id.";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v4);
        return v3;
        v4 = v6.mIsBeingDragged; // boolean
        if (v4 == null) goto L_013e;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v7, v1);
        v4 = result;
        v5 = v6.mInitialMotionY; // float
        v5 = v4 - v5;
        v5 = v5 * v2;
        v6.mIsBeingDragged = v3; // boolean
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.finishSpinner(v6, v5);
        v2 = -1;
        v6.mActivePointerId = v2; // int
        return v3;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v7, v3);
        v2 = result;
        v6.mActivePointerId = v2; // int
        v6.mIsBeingDragged = v3; // boolean
        v2 = 1;
        return v2;
        return v3;
        v0 = v0;
        result = android.accessibilityservice.AccessibilityServiceInfo.getCanRetrieveWindowContent(); // boolean
        v0 = v0.length;
        v0 = (v0 instanceof byte) ? 1 : 0;
        v0 = v10;
        v0 = v0;
    }

    public void method_33529() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 >= v1) goto L_0020;
        v0 = v2.mTarget; // android.view.View
        v0 = (v0 instanceof android.widget.AbsListView) ? 1 : 0;
        if (v0 != null) goto L_003c;
        v0 = v2.mTarget; // android.view.View
        if (v0 == null) goto L_0036;
        // static: androidx.core.view.ViewCompat.isNestedScrollingEnabled -> boolean
        result = androidx.core.view.ViewCompat.isNestedScrollingEnabled(v0);
        v0 = result;
        if (v0 != null) goto L_0036;
        goto L_003c;
        android.view.ViewGroup.requestDisallowInterceptTouchEvent(v2, v3);
        return;
    }

     void method_33530() {
        v2 = this;
        v0 = v2.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        androidx.swiperefreshlayout.widget.CircleImageView.clearAnimation(v0);
        v0 = v2.mProgress; // androidx.swiperefreshlayout.widget.CircularProgressDrawable
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.stop(v0);
        v0 = v2.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        v1 = 8;
        androidx.swiperefreshlayout.widget.CircleImageView.setVisibility(v0, v1);
        v0 = 255;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.setColorViewAlpha(v2, v0);
        v0 = v2.mScale; // boolean
        if (v0 == null) goto L_0042;
        v0 = 0;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.setAnimationProgress(v2, v0);
        goto L_0052;
        v0 = v2.mOriginalOffsetTop; // int
        v1 = v2.mCurrentTargetOffsetTop; // int
        v0 -= v1;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.setTargetOffsetTopAndBottom(v2, v0);
        v0 = v2.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        // virtual: androidx.swiperefreshlayout.widget.CircleImageView.getTop -> int
        result = androidx.swiperefreshlayout.widget.CircleImageView.getTop(v0);
        v0 = result;
        v2.mCurrentTargetOffsetTop = v0; // int
        return;
    }

     void method_33531() {
        v1 = this;
        v2 = v7;
        v0 = v1.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        androidx.swiperefreshlayout.widget.CircleImageView.setScaleX(v0, v2);
        v0 = v1.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        androidx.swiperefreshlayout.widget.CircleImageView.setScaleY(v0, v2);
        return;
    }

    public void method_33533() {
        v0 = this;
        v1 = v6;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.setColorSchemeResources(v0, v1);
        return;
    }

    public void method_33534() {
        v1 = this;
        v2 = v7;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.ensureTarget(v1);
        v0 = v1.mProgress; // androidx.swiperefreshlayout.widget.CircularProgressDrawable
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.setColorSchemeColors(v0, v2);
        return;
    }

    public void method_33535() {
        v4 = this;
        v5 = v10;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getContext -> android.content.Context
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getContext(v4);
        v0 = result;
        v1 = v5.length;
        v1 = new int[v1];
        v2 = 0;
        v3 = v5.length;
        if (v2 >= v3) goto L_0034;
        v3 = v0[v5];
        // static: androidx.core.content.ContextCompat.getColor -> int
        result = androidx.core.content.ContextCompat.getColor(v0, v3);
        v3 = result;
        v0[v1] = v3;
        v2 = v2 + 1;
        goto L_0018;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.setColorSchemeColors(v4, v1);
        return;
    }

    public void method_33537() {
        v1 = this;
        v2 = v7;
        v0 = (float) v2;
        v1.mTotalDragDistance = v0; // float
        return;
    }

    public void method_33538() {
        v0 = this;
        v1 = v6;
        android.view.ViewGroup.setEnabled(v0, v1);
        if (v1 != null) goto L_0018;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.reset(v0);
        return;
    }

    public void method_33539() {
        v1 = this;
        v2 = v7;
        v0 = v1.mNestedScrollingChildHelper; // androidx.core.view.NestedScrollingChildHelper
        androidx.core.view.NestedScrollingChildHelper.setNestedScrollingEnabled(v0, v2);
        return;
    }

    public void method_33540() {
        v0 = this;
        v1 = v6;
        v0.mChildScrollUpCallback = v1; // androidx.swiperefreshlayout.widget.SwipeRefreshLayout$OnChildScrollUpCallback
        return;
    }

    public void method_33541() {
        v0 = this;
        v1 = v6;
        v0.mListener = v1; // androidx.swiperefreshlayout.widget.SwipeRefreshLayout$OnRefreshListener
        return;
    }

    public void method_33542() {
        v0 = this;
        v1 = v6;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.setProgressBackgroundColorSchemeResource(v0, v1);
        return;
    }

    public void method_33543() {
        v1 = this;
        v2 = v7;
        v0 = v1.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        androidx.swiperefreshlayout.widget.CircleImageView.setBackgroundColor(v0, v2);
        return;
    }

    public void method_33544() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getContext -> android.content.Context
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getContext(v1);
        v0 = result;
        // static: androidx.core.content.ContextCompat.getColor -> int
        result = androidx.core.content.ContextCompat.getColor(v0, v2);
        v0 = result;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.setProgressBackgroundColorSchemeColor(v1, v0);
        return;
    }

    public void method_33545() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v1.mSpinnerOffsetEnd = v3; // int
        v1.mScale = v2; // boolean
        v0 = v1.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        androidx.swiperefreshlayout.widget.CircleImageView.invalidate(v0);
        return;
    }

    public void method_33546() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v1.mScale = v2; // boolean
        v1.mOriginalOffsetTop = v3; // int
        v1.mSpinnerOffsetEnd = v4; // int
        v0 = 1;
        v1.mUsingCustomStart = v0; // boolean
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.reset(v1);
        v0 = 0;
        v1.mRefreshing = v0; // boolean
        return;
    }

    public void method_33547() {
        v4 = this;
        v5 = v10;
        v0 = 0;
        if (v5 == null) goto L_0052;
        v1 = v4.mRefreshing; // boolean
        if (v1 == v5) goto L_0052;
        v4.mRefreshing = v5; // boolean
        v1 = 0;
        v2 = v4.mUsingCustomStart; // boolean
        if (v2 != null) goto L_0030;
        v2 = v4.mSpinnerOffsetEnd; // int
        v3 = v4.mOriginalOffsetTop; // int
        v2 += v3;
        goto L_0034;
        v2 = v4.mSpinnerOffsetEnd; // int
        v1 = v4.mCurrentTargetOffsetTop; // int
        v1 = v2 - v1;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.setTargetOffsetTopAndBottom(v4, v1);
        v4.mNotify = v0; // boolean
        v0 = v4.mRefreshListener; // android.view.animation.Animation$AnimationListener
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.startScaleUpAnimation(v4, v0);
        goto L_0058;
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout.setRefreshing(v4, v5, v0);
        return;
    }

    public void method_33549() {
        v3 = this;
        v4 = v9;
        if (v4 == null) goto L_0014;
        v0 = 1;
        if (v4 == v0) goto L_0014;
        return;
        // virtual: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getResources -> android.content.res.Resources
        result = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.getResources(v3);
        v0 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v0 = result;
        if (v4 != null) goto L_003c;
        v1 = 56.0f; // 0x42600000
        v2 = v0.density; // float
        v2 = v2 * v1;
        v1 = (int) v2;
        v3.mCircleDiameter = v1; // int
        goto L_004e;
        v1 = 40.0f; // 0x42200000
        v2 = v0.density; // float
        v2 = v2 * v1;
        v1 = (int) v2;
        v3.mCircleDiameter = v1; // int
        v1 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        v2 = 0;
        androidx.swiperefreshlayout.widget.CircleImageView.setImageDrawable(v1, v2);
        v1 = v3.mProgress; // androidx.swiperefreshlayout.widget.CircularProgressDrawable
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.setStyle(v1, v4);
        v1 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        v2 = v3.mProgress; // androidx.swiperefreshlayout.widget.CircularProgressDrawable
        androidx.swiperefreshlayout.widget.CircleImageView.setImageDrawable(v1, v2);
        return;
    }

    public void method_33550() {
        v0 = this;
        v1 = v6;
        v0.mCustomSlingshotDistance = v1; // int
        return;
    }

     void method_33551() {
        v1 = this;
        v2 = v7;
        v0 = v1.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        androidx.swiperefreshlayout.widget.CircleImageView.bringToFront(v0);
        v0 = v1.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        androidx.core.view.ViewCompat.offsetTopAndBottom(v0, v2);
        v0 = v1.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        // virtual: androidx.swiperefreshlayout.widget.CircleImageView.getTop -> int
        result = androidx.swiperefreshlayout.widget.CircleImageView.getTop(v0);
        v0 = result;
        v1.mCurrentTargetOffsetTop = v0; // int
        return;
    }

    public void method_33555() {
        v1 = this;
        v2 = v7;
        v0 = v1.mNestedScrollingChildHelper; // androidx.core.view.NestedScrollingChildHelper
        // virtual: androidx.core.view.NestedScrollingChildHelper.startNestedScroll -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.startNestedScroll(v0, v2);
        v0 = result;
        return v0;
    }

     void method_33558() {
        v3 = this;
        v4 = v9;
        v0 = new androidx.swiperefreshlayout.widget.SwipeRefreshLayout$3();
        v0 = /* new androidx.swiperefreshlayout.widget.SwipeRefreshLayout$3(v3); */ androidx.swiperefreshlayout.widget.SwipeRefreshLayout$3.<init>(v0, v3);
        v3.mScaleDownAnimation = v0; // android.view.animation.Animation
        v1 = 150L;
        android.view.animation.Animation.setDuration(v0, v1, v2);
        v0 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        androidx.swiperefreshlayout.widget.CircleImageView.setAnimationListener(v0, v4);
        v0 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        androidx.swiperefreshlayout.widget.CircleImageView.clearAnimation(v0);
        v0 = v3.mCircleView; // androidx.swiperefreshlayout.widget.CircleImageView
        v1 = v3.mScaleDownAnimation; // android.view.animation.Animation
        androidx.swiperefreshlayout.widget.CircleImageView.startAnimation(v0, v1);
        return;
    }

    public void method_33561() {
        v1 = this;
        v0 = v1.mNestedScrollingChildHelper; // androidx.core.view.NestedScrollingChildHelper
        androidx.core.view.NestedScrollingChildHelper.stopNestedScroll(v0);
        return;
    }

}
