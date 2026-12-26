package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/FastScroller;
 class FastScroller extends androidx.recyclerview.widget.RecyclerView$ItemDecoration implements androidx.recyclerview.widget.RecyclerView$OnItemTouchListener {

    // --- Static Fields ---
    private static final int ANIMATION_STATE_FADING_IN;
    private static final int ANIMATION_STATE_FADING_OUT;
    private static final int ANIMATION_STATE_IN;
    private static final int ANIMATION_STATE_OUT;
    private static final int DRAG_NONE;
    private static final int DRAG_X;
    private static final int DRAG_Y;
    private static final int[] EMPTY_STATE_SET;
    private static final int HIDE_DELAY_AFTER_DRAGGING_MS;
    private static final int HIDE_DELAY_AFTER_VISIBLE_MS;
    private static final int HIDE_DURATION_MS;
    private static final int[] PRESSED_STATE_SET;
    private static final int SCROLLBAR_FULL_OPAQUE;
    private static final int SHOW_DURATION_MS;
    private static final int STATE_DRAGGING;
    private static final int STATE_HIDDEN;
    private static final int STATE_VISIBLE;

    // --- Instance Fields ---
     int mAnimationState;
    private int mDragState;
    private final java.lang.Runnable mHideRunnable;
     float mHorizontalDragX;
    private final int[] mHorizontalRange;
     int mHorizontalThumbCenterX;
    private final android.graphics.drawable.StateListDrawable mHorizontalThumbDrawable;
    private final int mHorizontalThumbHeight;
     int mHorizontalThumbWidth;
    private final android.graphics.drawable.Drawable mHorizontalTrackDrawable;
    private final int mHorizontalTrackHeight;
    private final int mMargin;
    private boolean mNeedHorizontalScrollbar;
    private boolean mNeedVerticalScrollbar;
    private final androidx.recyclerview.widget.RecyclerView$OnScrollListener mOnScrollListener;
    private androidx.recyclerview.widget.RecyclerView mRecyclerView;
    private int mRecyclerViewHeight;
    private int mRecyclerViewWidth;
    private final int mScrollbarMinimumRange;
    final android.animation.ValueAnimator mShowHideAnimator;
    private int mState;
     float mVerticalDragY;
    private final int[] mVerticalRange;
     int mVerticalThumbCenterY;
    final android.graphics.drawable.StateListDrawable mVerticalThumbDrawable;
     int mVerticalThumbHeight;
    private final int mVerticalThumbWidth;
    final android.graphics.drawable.Drawable mVerticalTrackDrawable;
    private final int mVerticalTrackWidth;

    static {
        v0 = 1;
        v0 = new int[v0];
        v1 = 16842919;
        v2 = 0;
        v0[v0] = v1;
        androidx.recyclerview.widget.FastScroller.PRESSED_STATE_SET = v0; // static int[]
        v0 = new int[v2];
        androidx.recyclerview.widget.FastScroller.EMPTY_STATE_SET = v0; // static int[]
        return;
    }

     void FastScroller(androidx.recyclerview.widget.RecyclerView p0, android.graphics.drawable.StateListDrawable p1, android.graphics.drawable.Drawable p2, android.graphics.drawable.StateListDrawable p3, android.graphics.drawable.Drawable p4, int p5, int p6, int p7) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v8 = p4;
        v9 = p5;
        v10 = p6;
        v11 = p7;
        v3 = /* new androidx.recyclerview.widget.RecyclerView$ItemDecoration(); */ androidx.recyclerview.widget.RecyclerView$ItemDecoration.<init>(v3);
        v0 = 0;
        v3.mRecyclerViewWidth = v0; // int
        v3.mRecyclerViewHeight = v0; // int
        v3.mNeedVerticalScrollbar = v0; // boolean
        v3.mNeedHorizontalScrollbar = v0; // boolean
        v3.mState = v0; // int
        v3.mDragState = v0; // int
        v1 = 2;
        v2 = new int[v1];
        v3.mVerticalRange = v2; // int[]
        v2 = new int[v1];
        v3.mHorizontalRange = v2; // int[]
        v1 = new float[v1];
        // fill-array-data v1
        // static: android.animation.ValueAnimator.ofFloat -> android.animation.ValueAnimator
        result = android.animation.ValueAnimator.ofFloat(v1);
        v1 = result;
        v3.mShowHideAnimator = v1; // android.animation.ValueAnimator
        v3.mAnimationState = v0; // int
        v0 = new androidx.recyclerview.widget.FastScroller$1();
        v0 = /* new androidx.recyclerview.widget.FastScroller$1(v3); */ androidx.recyclerview.widget.FastScroller$1.<init>(v0, v3);
        v3.mHideRunnable = v0; // java.lang.Runnable
        v0 = new androidx.recyclerview.widget.FastScroller$2();
        v0 = /* new androidx.recyclerview.widget.FastScroller$2(v3); */ androidx.recyclerview.widget.FastScroller$2.<init>(v0, v3);
        v3.mOnScrollListener = v0; // androidx.recyclerview.widget.RecyclerView$OnScrollListener
        v3.mVerticalThumbDrawable = v5; // android.graphics.drawable.StateListDrawable
        v3.mVerticalTrackDrawable = v6; // android.graphics.drawable.Drawable
        v3.mHorizontalThumbDrawable = v7; // android.graphics.drawable.StateListDrawable
        v3.mHorizontalTrackDrawable = v8; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.StateListDrawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.StateListDrawable.getIntrinsicWidth(v5);
        v0 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v9, v0);
        v0 = result;
        v3.mVerticalThumbWidth = v0; // int
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v6);
        v0 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v9, v0);
        v0 = result;
        v3.mVerticalTrackWidth = v0; // int
        // virtual: android.graphics.drawable.StateListDrawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.StateListDrawable.getIntrinsicWidth(v7);
        v0 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v9, v0);
        v0 = result;
        v3.mHorizontalThumbHeight = v0; // int
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v8);
        v0 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v9, v0);
        v0 = result;
        v3.mHorizontalTrackHeight = v0; // int
        v3.mScrollbarMinimumRange = v10; // int
        v3.mMargin = v11; // int
        v0 = 255;
        android.graphics.drawable.StateListDrawable.setAlpha(v5, v0);
        android.graphics.drawable.Drawable.setAlpha(v6, v0);
        v0 = new androidx.recyclerview.widget.FastScroller$AnimatorListener();
        v0 = /* new androidx.recyclerview.widget.FastScroller$AnimatorListener(v3); */ androidx.recyclerview.widget.FastScroller$AnimatorListener.<init>(v0, v3);
        android.animation.ValueAnimator.addListener(v1, v0);
        v0 = new androidx.recyclerview.widget.FastScroller$AnimatorUpdater();
        v0 = /* new androidx.recyclerview.widget.FastScroller$AnimatorUpdater(v3); */ androidx.recyclerview.widget.FastScroller$AnimatorUpdater.<init>(v0, v3);
        android.animation.ValueAnimator.addUpdateListener(v1, v0);
        androidx.recyclerview.widget.FastScroller.attachToRecyclerView(v3, v4);
        return;
        v0 = v0;
        v0 = v0;
        this = -v3;
    }

    private void cancelHide() {
        v2 = this;
        v0 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        v1 = v2.mHideRunnable; // java.lang.Runnable
        // virtual: androidx.recyclerview.widget.RecyclerView.removeCallbacks -> boolean
        result = androidx.recyclerview.widget.RecyclerView.removeCallbacks(v0, v1);
        return;
    }

    private void destroyCallbacks() {
        v2 = this;
        v0 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        androidx.recyclerview.widget.RecyclerView.removeItemDecoration(v0, v2);
        v0 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        androidx.recyclerview.widget.RecyclerView.removeOnItemTouchListener(v0, v2);
        v0 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        v1 = v2.mOnScrollListener; // androidx.recyclerview.widget.RecyclerView$OnScrollListener
        androidx.recyclerview.widget.RecyclerView.removeOnScrollListener(v0, v1);
        androidx.recyclerview.widget.FastScroller.cancelHide(v2);
        return;
    }

    private void drawHorizontalScrollbar(android.graphics.Canvas p0) {
        v7 = this;
        v8 = p0;
        v0 = v7.mRecyclerViewHeight; // int
        v1 = v7.mHorizontalThumbHeight; // int
        v2 = v0 - v1;
        v3 = v7.mHorizontalThumbCenterX; // int
        v4 = v7.mHorizontalThumbWidth; // int
        v5 = v4 / 2;
        v3 -= v5;
        v5 = v7.mHorizontalThumbDrawable; // android.graphics.drawable.StateListDrawable
        v6 = 0;
        android.graphics.drawable.StateListDrawable.setBounds(v5, v6, v6, v4, v1);
        v1 = v7.mHorizontalTrackDrawable; // android.graphics.drawable.Drawable
        v4 = v7.mRecyclerViewWidth; // int
        v5 = v7.mHorizontalTrackHeight; // int
        android.graphics.drawable.Drawable.setBounds(v1, v6, v6, v4, v5);
        v1 = (float) v2;
        v4 = 0;
        android.graphics.Canvas.translate(v8, v4, v1);
        v1 = v7.mHorizontalTrackDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v1, v8);
        v1 = (float) v3;
        android.graphics.Canvas.translate(v8, v1, v4);
        v1 = v7.mHorizontalThumbDrawable; // android.graphics.drawable.StateListDrawable
        android.graphics.drawable.StateListDrawable.draw(v1, v8);
        v1 = -v3;
        v1 = (float) v1;
        v4 = -v2;
        v4 = (float) v4;
        android.graphics.Canvas.translate(v8, v1, v4);
        return;
    }

    private void drawVerticalScrollbar(android.graphics.Canvas p0) {
        v7 = this;
        v8 = p0;
        v0 = v7.mRecyclerViewWidth; // int
        v1 = v7.mVerticalThumbWidth; // int
        v2 = v0 - v1;
        v3 = v7.mVerticalThumbCenterY; // int
        v4 = v7.mVerticalThumbHeight; // int
        v5 = v4 / 2;
        v3 -= v5;
        v5 = v7.mVerticalThumbDrawable; // android.graphics.drawable.StateListDrawable
        v6 = 0;
        android.graphics.drawable.StateListDrawable.setBounds(v5, v6, v6, v1, v4);
        v1 = v7.mVerticalTrackDrawable; // android.graphics.drawable.Drawable
        v4 = v7.mVerticalTrackWidth; // int
        v5 = v7.mRecyclerViewHeight; // int
        android.graphics.drawable.Drawable.setBounds(v1, v6, v6, v4, v5);
        // direct: androidx.recyclerview.widget.FastScroller.isLayoutRTL -> boolean
        result = androidx.recyclerview.widget.FastScroller.isLayoutRTL(v7);
        v1 = result;
        if (v1 == null) goto L_0096;
        v1 = v7.mVerticalTrackDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v1, v8);
        v1 = v7.mVerticalThumbWidth; // int
        v1 = (float) v1;
        v4 = (float) v3;
        android.graphics.Canvas.translate(v8, v1, v4);
        v1 = -1.0f; // 0xbf800000
        v4 = 1.0f; // 0x3f800000
        android.graphics.Canvas.scale(v8, v1, v4);
        v1 = v7.mVerticalThumbDrawable; // android.graphics.drawable.StateListDrawable
        android.graphics.drawable.StateListDrawable.draw(v1, v8);
        android.graphics.Canvas.scale(v8, v4, v4);
        v1 = v7.mVerticalThumbWidth; // int
        v1 = -v1;
        v1 = (float) v1;
        v4 = -v3;
        v4 = (float) v4;
        android.graphics.Canvas.translate(v8, v1, v4);
        goto L_00ca;
        v1 = (float) v2;
        v4 = 0;
        android.graphics.Canvas.translate(v8, v1, v4);
        v1 = v7.mVerticalTrackDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v1, v8);
        v1 = (float) v3;
        android.graphics.Canvas.translate(v8, v4, v1);
        v1 = v7.mVerticalThumbDrawable; // android.graphics.drawable.StateListDrawable
        android.graphics.drawable.StateListDrawable.draw(v1, v8);
        v1 = -v2;
        v1 = (float) v1;
        v4 = -v3;
        v4 = (float) v4;
        android.graphics.Canvas.translate(v8, v1, v4);
        return;
    }

    private int[] getHorizontalRange() {
        v3 = this;
        v0 = v3.mHorizontalRange; // int[]
        v1 = v3.mMargin; // int
        v2 = 0;
        v0[v0] = v1;
        v2 = v3.mRecyclerViewWidth; // int
        v2 -= v1;
        v1 = 1;
        v0[v0] = v2;
        return v0;
    }

    private int[] getVerticalRange() {
        v3 = this;
        v0 = v3.mVerticalRange; // int[]
        v1 = v3.mMargin; // int
        v2 = 0;
        v0[v0] = v1;
        v2 = v3.mRecyclerViewHeight; // int
        v2 -= v1;
        v1 = 1;
        v0[v0] = v2;
        return v0;
    }

    private void horizontalScrollTo(float p0) {
        v9 = this;
        v10 = p0;
        // direct: androidx.recyclerview.widget.FastScroller.getHorizontalRange -> int[]
        result = androidx.recyclerview.widget.FastScroller.getHorizontalRange(v9);
        v7 = result;
        v8 = 0;
        v0 = v0[v7];
        v0 = (float) v0;
        v1 = 1;
        v1 = v0[v7];
        v1 = (float) v1;
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v1, v10);
        v1 = result;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v0, v1);
        v10 = result;
        v0 = v9.mHorizontalThumbCenterX; // int
        v0 = (float) v0;
        v0 -= v10;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v0);
        v0 = result;
        v1 = 2.0f; // 0x40000000
        v0 = cmpg-float(v0, v1);
        if (v0 >= 0) goto L_004e;
        return;
        v1 = v9.mHorizontalDragX; // float
        v0 = v9.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.computeHorizontalScrollRange -> int
        result = androidx.recyclerview.widget.RecyclerView.computeHorizontalScrollRange(v0);
        v4 = result;
        v0 = v9.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.computeHorizontalScrollOffset -> int
        result = androidx.recyclerview.widget.RecyclerView.computeHorizontalScrollOffset(v0);
        v5 = result;
        v6 = v9.mRecyclerViewWidth; // int
        v0 = v9;
        v2 = v10;
        v3 = v7;
        result = androidx.recyclerview.widget.FastScroller.scrollTo(v0, v1, v2, v3, v4, v5, v6); // int
        v0 = result;
        if (v0 == null) goto L_008a;
        v1 = v9.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        androidx.recyclerview.widget.RecyclerView.scrollBy(v1, v0, v8);
        v9.mHorizontalDragX = v10; // float
        return;
    }

    private boolean isLayoutRTL() {
        v2 = this;
        v0 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v0);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_0018;
        goto L_001a;
        v1 = 0;
        return v1;
    }

    private void resetHideDelay(int p0) {
        v4 = this;
        v5 = p0;
        androidx.recyclerview.widget.FastScroller.cancelHide(v4);
        v0 = v4.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        v1 = v4.mHideRunnable; // java.lang.Runnable
        v2 = (long) v5;
        // virtual: androidx.recyclerview.widget.RecyclerView.postDelayed -> boolean
        result = androidx.recyclerview.widget.RecyclerView.postDelayed(v0, v1, v2, v3);
        return;
    }

    private int scrollTo(float p0, float p1, int[] p2, int p3, int p4, int p5) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v11 = p4;
        v12 = p5;
        v0 = 1;
        v0 = v0[v9];
        v1 = 0;
        v2 = v0[v9];
        v0 -= v2;
        if (v0 != null) goto L_0030;
        return v1;
        v2 = v8 - v7;
        v3 = (float) v0;
        v2 /= v3;
        v3 = v10 - v12;
        v4 = (float) v3;
        v4 = v4 * v2;
        v4 = (int) v4;
        v5 = v11 + v4;
        if (v5 >= v3) goto L_0052;
        if (v5 < 0) goto L_0052;
        return v4;
        return v1;
    }

    private void setupCallbacks() {
        v2 = this;
        v0 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        androidx.recyclerview.widget.RecyclerView.addItemDecoration(v0, v2);
        v0 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        androidx.recyclerview.widget.RecyclerView.addOnItemTouchListener(v0, v2);
        v0 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        v1 = v2.mOnScrollListener; // androidx.recyclerview.widget.RecyclerView$OnScrollListener
        androidx.recyclerview.widget.RecyclerView.addOnScrollListener(v0, v1);
        return;
    }

    private void verticalScrollTo(float p0) {
        v9 = this;
        v10 = p0;
        // direct: androidx.recyclerview.widget.FastScroller.getVerticalRange -> int[]
        result = androidx.recyclerview.widget.FastScroller.getVerticalRange(v9);
        v7 = result;
        v8 = 0;
        v0 = v0[v7];
        v0 = (float) v0;
        v1 = 1;
        v1 = v0[v7];
        v1 = (float) v1;
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v1, v10);
        v1 = result;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v0, v1);
        v10 = result;
        v0 = v9.mVerticalThumbCenterY; // int
        v0 = (float) v0;
        v0 -= v10;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v0);
        v0 = result;
        v1 = 2.0f; // 0x40000000
        v0 = cmpg-float(v0, v1);
        if (v0 >= 0) goto L_004e;
        return;
        v1 = v9.mVerticalDragY; // float
        v0 = v9.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.computeVerticalScrollRange -> int
        result = androidx.recyclerview.widget.RecyclerView.computeVerticalScrollRange(v0);
        v4 = result;
        v0 = v9.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.computeVerticalScrollOffset -> int
        result = androidx.recyclerview.widget.RecyclerView.computeVerticalScrollOffset(v0);
        v5 = result;
        v6 = v9.mRecyclerViewHeight; // int
        v0 = v9;
        v2 = v10;
        v3 = v7;
        result = androidx.recyclerview.widget.FastScroller.scrollTo(v0, v1, v2, v3, v4, v5, v6); // int
        v0 = result;
        if (v0 == null) goto L_008a;
        v1 = v9.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        androidx.recyclerview.widget.RecyclerView.scrollBy(v1, v8, v0);
        v9.mVerticalDragY = v10; // float
        return;
    }

    public void method_29219() {
        v1 = this;
        v2 = v7;
        v0 = v1.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        if (v0 != v2) goto L_0012;
        return;
        if (v0 == null) goto L_001c;
        androidx.recyclerview.widget.FastScroller.destroyCallbacks(v1);
        v1.mRecyclerView = v2; // androidx.recyclerview.widget.RecyclerView
        if (v2 == null) goto L_002a;
        androidx.recyclerview.widget.FastScroller.setupCallbacks(v1);
        return;
    }

     void method_29225() {
        v1 = this;
        v0 = v1.mHorizontalThumbDrawable; // android.graphics.drawable.StateListDrawable
        return v0;
    }

     void method_29226() {
        v1 = this;
        v0 = v1.mHorizontalTrackDrawable; // android.graphics.drawable.Drawable
        return v0;
    }

     void method_29228() {
        v1 = this;
        v0 = v1.mVerticalThumbDrawable; // android.graphics.drawable.StateListDrawable
        return v0;
    }

     void method_29229() {
        v1 = this;
        v0 = v1.mVerticalTrackDrawable; // android.graphics.drawable.Drawable
        return v0;
    }

    public void method_29230() {
        v1 = this;
        v0 = 0;
        androidx.recyclerview.widget.FastScroller.hide(v1, v0);
        return;
    }

     void method_29231() {
        v4 = this;
        v5 = v10;
        v0 = v4.mAnimationState; // int
        switch (v0) { /* packed/sparse-switch */ }
        goto L_006c;
        v0 = v4.mShowHideAnimator; // android.animation.ValueAnimator
        android.animation.ValueAnimator.cancel(v0);
        v0 = 3;
        v4.mAnimationState = v0; // int
        v0 = v4.mShowHideAnimator; // android.animation.ValueAnimator
        v1 = 2;
        v1 = new float[v1];
        v2 = 0;
        // virtual: android.animation.ValueAnimator.getAnimatedValue -> java.lang.Object
        result = android.animation.ValueAnimator.getAnimatedValue(v0);
        v3 = result;
        v3 = (java.lang.Float) v0;
        // virtual: java.lang.Float.floatValue -> float
        result = java.lang.Float.floatValue(v3);
        v3 = result;
        v0[v1] = v3;
        v2 = 1;
        v3 = 0;
        v0[v1] = v3;
        android.animation.ValueAnimator.setFloatValues(v0, v1);
        v0 = v4.mShowHideAnimator; // android.animation.ValueAnimator
        v1 = (long) v5;
        // virtual: android.animation.ValueAnimator.setDuration -> android.animation.ValueAnimator
        result = android.animation.ValueAnimator.setDuration(v0, v1, v2);
        v0 = v4.mShowHideAnimator; // android.animation.ValueAnimator
        android.animation.ValueAnimator.start(v0);
        return;
        v0 = v1;
        v0 = v0;
        v0 = v7;
    }

    public void method_29233() {
        v2 = this;
        v0 = v2.mState; // int
        v1 = 2;
        if (v0 != v1) goto L_0012;
        v0 = 1;
        goto L_0014;
        v0 = 0;
        return v0;
    }

     void method_29234() {
        v1 = this;
        v0 = v1.mState; // int
        if (v0 != null) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

     void method_29236() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.mRecyclerViewHeight; // int
        v1 = v3.mHorizontalThumbHeight; // int
        v0 -= v1;
        v0 = (float) v0;
        v0 = cmpl-float(v5, v0);
        if (v0 < 0) goto L_004e;
        v0 = v3.mHorizontalThumbCenterX; // int
        v1 = v3.mHorizontalThumbWidth; // int
        v2 = v1 / 2;
        v2 = v0 - v2;
        v2 = (float) v2;
        v2 = cmpl-float(v4, v2);
        if (v2 < 0) goto L_004e;
        v1 = v1 / 2;
        v0 += v1;
        v0 = (float) v0;
        v0 = cmpg-float(v4, v0);
        if (v0 > 0) goto L_004e;
        v0 = 1;
        goto L_0050;
        v0 = 0;
        return v0;
    }

     void method_29237() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        // direct: androidx.recyclerview.widget.FastScroller.isLayoutRTL -> boolean
        result = androidx.recyclerview.widget.FastScroller.isLayoutRTL(v3);
        v0 = result;
        if (v0 == null) goto L_002c;
        v0 = v3.mVerticalThumbWidth; // int
        v0 = v0 / 2;
        v0 = (float) v0;
        v0 = cmpg-float(v4, v0);
        if (v0 > 0) goto L_006e;
        goto L_0040;
        v0 = v3.mRecyclerViewWidth; // int
        v1 = v3.mVerticalThumbWidth; // int
        v0 -= v1;
        v0 = (float) v0;
        v0 = cmpl-float(v4, v0);
        if (v0 < 0) goto L_006e;
        v0 = v3.mVerticalThumbCenterY; // int
        v1 = v3.mVerticalThumbHeight; // int
        v2 = v1 / 2;
        v2 = v0 - v2;
        v2 = (float) v2;
        v2 = cmpl-float(v5, v2);
        if (v2 < 0) goto L_006e;
        v1 = v1 / 2;
        v0 += v1;
        v0 = (float) v0;
        v0 = cmpg-float(v5, v0);
        if (v0 > 0) goto L_006e;
        v0 = 1;
        goto L_0070;
        v0 = 0;
        return v0;
    }

     void method_29238() {
        v2 = this;
        v0 = v2.mState; // int
        v1 = 1;
        if (v0 != v1) goto L_0010;
        goto L_0012;
        v1 = 0;
        return v1;
    }

    public void method_29239() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = v2.mRecyclerViewWidth; // int
        v1 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getWidth(v1);
        v1 = result;
        if (v0 != v1) goto L_0060;
        v0 = v2.mRecyclerViewHeight; // int
        v1 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getHeight(v1);
        v1 = result;
        if (v0 == v1) goto L_003a;
        goto L_0060;
        v0 = v2.mAnimationState; // int
        if (v0 == null) goto L_005e;
        v0 = v2.mNeedVerticalScrollbar; // boolean
        if (v0 == null) goto L_0050;
        androidx.recyclerview.widget.FastScroller.drawVerticalScrollbar(v2, v3);
        v0 = v2.mNeedHorizontalScrollbar; // boolean
        if (v0 == null) goto L_005e;
        androidx.recyclerview.widget.FastScroller.drawHorizontalScrollbar(v2, v3);
        return;
        v0 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getWidth(v0);
        v0 = result;
        v2.mRecyclerViewWidth = v0; // int
        v0 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getHeight(v0);
        v0 = result;
        v2.mRecyclerViewHeight = v0; // int
        v0 = 0;
        androidx.recyclerview.widget.FastScroller.setState(v2, v0);
        return;
    }

    public void method_29240() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = v5.mState; // int
        v1 = 1;
        v2 = 2;
        if (v0 != v1) goto L_009c;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v7);
        v0 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v7);
        v3 = result;
        // virtual: androidx.recyclerview.widget.FastScroller.isPointInsideVerticalThumb -> boolean
        result = androidx.recyclerview.widget.FastScroller.isPointInsideVerticalThumb(v5, v0, v3);
        v0 = result;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v7);
        v3 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v7);
        v4 = result;
        // virtual: androidx.recyclerview.widget.FastScroller.isPointInsideHorizontalThumb -> boolean
        result = androidx.recyclerview.widget.FastScroller.isPointInsideHorizontalThumb(v5, v3, v4);
        v3 = result;
        // virtual: android.view.MotionEvent.getAction -> int
        result = android.view.MotionEvent.getAction(v7);
        v4 = result;
        if (v4 != null) goto L_0098;
        if (v0 != null) goto L_005c;
        if (v3 == null) goto L_0098;
        if (v3 == null) goto L_0076;
        v5.mDragState = v1; // int
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v7);
        v1 = result;
        v1 = (int) v1;
        v1 = (float) v1;
        v5.mHorizontalDragX = v1; // float
        goto L_008e;
        if (v0 == null) goto L_008e;
        v5.mDragState = v2; // int
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v7);
        v1 = result;
        v1 = (int) v1;
        v1 = (float) v1;
        v5.mVerticalDragY = v1; // float
        androidx.recyclerview.widget.FastScroller.setState(v5, v2);
        v1 = 1;
        goto L_009a;
        v1 = 0;
        goto L_00a6;
        if (v0 != v2) goto L_00a4;
        v1 = 1;
        goto L_00a6;
        v1 = 0;
        return v1;
    }

    public void method_29241() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_29242() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = v5.mState; // int
        if (v0 != null) goto L_0016;
        return;
        // virtual: android.view.MotionEvent.getAction -> int
        result = android.view.MotionEvent.getAction(v7);
        v0 = result;
        v1 = 1;
        v2 = 2;
        if (v0 != null) goto L_0098;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v7);
        v0 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v7);
        v3 = result;
        // virtual: androidx.recyclerview.widget.FastScroller.isPointInsideVerticalThumb -> boolean
        result = androidx.recyclerview.widget.FastScroller.isPointInsideVerticalThumb(v5, v0, v3);
        v0 = result;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v7);
        v3 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v7);
        v4 = result;
        // virtual: androidx.recyclerview.widget.FastScroller.isPointInsideHorizontalThumb -> boolean
        result = androidx.recyclerview.widget.FastScroller.isPointInsideHorizontalThumb(v5, v3, v4);
        v3 = result;
        if (v0 != null) goto L_005e;
        if (v3 == null) goto L_0096;
        if (v3 == null) goto L_0078;
        v5.mDragState = v1; // int
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v7);
        v1 = result;
        v1 = (int) v1;
        v1 = (float) v1;
        v5.mHorizontalDragX = v1; // float
        goto L_0090;
        if (v0 == null) goto L_0090;
        v5.mDragState = v2; // int
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v7);
        v1 = result;
        v1 = (int) v1;
        v1 = (float) v1;
        v5.mVerticalDragY = v1; // float
        androidx.recyclerview.widget.FastScroller.setState(v5, v2);
        goto L_010a;
        // virtual: android.view.MotionEvent.getAction -> int
        result = android.view.MotionEvent.getAction(v7);
        v0 = result;
        if (v0 != v1) goto L_00c4;
        v0 = v5.mState; // int
        if (v0 != v2) goto L_00c4;
        v0 = 0;
        v5.mVerticalDragY = v0; // float
        v5.mHorizontalDragX = v0; // float
        androidx.recyclerview.widget.FastScroller.setState(v5, v1);
        v0 = 0;
        v5.mDragState = v0; // int
        goto L_010a;
        // virtual: android.view.MotionEvent.getAction -> int
        result = android.view.MotionEvent.getAction(v7);
        v0 = result;
        if (v0 != v2) goto L_010a;
        v0 = v5.mState; // int
        if (v0 != v2) goto L_010a;
        androidx.recyclerview.widget.FastScroller.show(v5);
        v0 = v5.mDragState; // int
        if (v0 != v1) goto L_00f4;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v7);
        v0 = result;
        androidx.recyclerview.widget.FastScroller.horizontalScrollTo(v5, v0);
        v0 = v5.mDragState; // int
        if (v0 != v2) goto L_010a;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v7);
        v0 = result;
        androidx.recyclerview.widget.FastScroller.verticalScrollTo(v5, v0);
        return;
    }

     void method_29243() {
        v1 = this;
        v0 = v1.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        androidx.recyclerview.widget.RecyclerView.invalidate(v0);
        return;
    }

     void method_29246() {
        v3 = this;
        v4 = v9;
        v0 = 2;
        if (v4 != v0) goto L_002a;
        v1 = v3.mState; // int
        if (v1 == v0) goto L_002a;
        v1 = v3.mVerticalThumbDrawable; // android.graphics.drawable.StateListDrawable
        v2 = androidx.recyclerview.widget.FastScroller.PRESSED_STATE_SET; // static int[]
        // virtual: android.graphics.drawable.StateListDrawable.setState -> boolean
        result = android.graphics.drawable.StateListDrawable.setState(v1, v2);
        androidx.recyclerview.widget.FastScroller.cancelHide(v3);
        if (v4 != null) goto L_0036;
        androidx.recyclerview.widget.FastScroller.requestRedraw(v3);
        goto L_003c;
        androidx.recyclerview.widget.FastScroller.show(v3);
        v1 = v3.mState; // int
        if (v1 != v0) goto L_0062;
        if (v4 == v0) goto L_0062;
        v0 = v3.mVerticalThumbDrawable; // android.graphics.drawable.StateListDrawable
        v1 = androidx.recyclerview.widget.FastScroller.EMPTY_STATE_SET; // static int[]
        // virtual: android.graphics.drawable.StateListDrawable.setState -> boolean
        result = android.graphics.drawable.StateListDrawable.setState(v0, v1);
        v0 = 1200;
        androidx.recyclerview.widget.FastScroller.resetHideDelay(v3, v0);
        goto L_0072;
        v0 = 1;
        if (v4 != v0) goto L_0072;
        v0 = 1500;
        androidx.recyclerview.widget.FastScroller.resetHideDelay(v3, v0);
        v3.mState = v4; // int
        return;
    }

    public void method_29248() {
        v5 = this;
        v0 = v5.mAnimationState; // int
        switch (v0) { /* packed/sparse-switch */ }
        goto L_0078;
        v0 = v5.mShowHideAnimator; // android.animation.ValueAnimator
        android.animation.ValueAnimator.cancel(v0);
        v0 = 1;
        v5.mAnimationState = v0; // int
        v1 = v5.mShowHideAnimator; // android.animation.ValueAnimator
        v2 = 2;
        v2 = new float[v2];
        v3 = 0;
        // virtual: android.animation.ValueAnimator.getAnimatedValue -> java.lang.Object
        result = android.animation.ValueAnimator.getAnimatedValue(v1);
        v4 = result;
        v4 = (java.lang.Float) v0;
        // virtual: java.lang.Float.floatValue -> float
        result = java.lang.Float.floatValue(v4);
        v4 = result;
        v0[v2] = v4;
        v3 = 1.0f; // 0x3f800000
        v0[v2] = v3;
        android.animation.ValueAnimator.setFloatValues(v1, v2);
        v0 = v5.mShowHideAnimator; // android.animation.ValueAnimator
        v1 = 500L;
        // virtual: android.animation.ValueAnimator.setDuration -> android.animation.ValueAnimator
        result = android.animation.ValueAnimator.setDuration(v0, v1, v2);
        v0 = v5.mShowHideAnimator; // android.animation.ValueAnimator
        v1 = 0L;
        android.animation.ValueAnimator.setStartDelay(v0, v1, v2);
        v0 = v5.mShowHideAnimator; // android.animation.ValueAnimator
        android.animation.ValueAnimator.start(v0);
        return;
        v0 = v0;
        v0 = this;
        v0 = v0;
    }

     void method_29249() {
        v9 = this;
        v10 = v16;
        v11 = v17;
        v0 = v9.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.computeVerticalScrollRange -> int
        result = androidx.recyclerview.widget.RecyclerView.computeVerticalScrollRange(v0);
        v0 = result;
        v1 = v9.mRecyclerViewHeight; // int
        v2 = v0 - v1;
        v3 = 0;
        v4 = 1;
        if (v2 <= 0) goto L_0038;
        v2 = v9.mRecyclerViewHeight; // int
        v5 = v9.mScrollbarMinimumRange; // int
        if (v2 < v5) goto L_0038;
        v2 = 1;
        goto L_003a;
        v2 = 0;
        v9.mNeedVerticalScrollbar = v2; // boolean
        v2 = v9.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.computeHorizontalScrollRange -> int
        result = androidx.recyclerview.widget.RecyclerView.computeHorizontalScrollRange(v2);
        v2 = result;
        v5 = v9.mRecyclerViewWidth; // int
        v6 = v2 - v5;
        if (v6 <= 0) goto L_0066;
        v6 = v9.mRecyclerViewWidth; // int
        v7 = v9.mScrollbarMinimumRange; // int
        if (v6 < v7) goto L_0066;
        v6 = 1;
        goto L_0068;
        v6 = 0;
        v9.mNeedHorizontalScrollbar = v6; // boolean
        v7 = v9.mNeedVerticalScrollbar; // boolean
        if (v7 != null) goto L_0088;
        if (v6 != null) goto L_0088;
        v4 = v9.mState; // int
        if (v4 == null) goto L_0086;
        androidx.recyclerview.widget.FastScroller.setState(v9, v3);
        return;
        v3 = 2.0f; // 0x40000000
        if (v7 == null) goto L_00ba;
        v6 = (float) v11;
        v7 = (float) v1;
        v7 /= v3;
        v6 += v7;
        v7 = (float) v1;
        v7 = v7 * v6;
        v8 = (float) v0;
        v7 /= v8;
        v7 = (int) v7;
        v9.mVerticalThumbCenterY = v7; // int
        v7 = v1 * v1;
        v7 /= v0;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v1, v7);
        v7 = result;
        v9.mVerticalThumbHeight = v7; // int
        v6 = v9.mNeedHorizontalScrollbar; // boolean
        if (v6 == null) goto L_00ec;
        v6 = (float) v10;
        v7 = (float) v5;
        v7 /= v3;
        v6 += v7;
        v3 = (float) v5;
        v3 = v3 * v6;
        v7 = (float) v2;
        v3 /= v7;
        v3 = (int) v3;
        v9.mHorizontalThumbCenterX = v3; // int
        v3 = v5 * v5;
        v3 /= v2;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v5, v3);
        v3 = result;
        v9.mHorizontalThumbWidth = v3; // int
        v3 = v9.mState; // int
        if (v3 == null) goto L_00f8;
        if (v3 != v4) goto L_00fe;
        androidx.recyclerview.widget.FastScroller.setState(v9, v4);
        return;
    }

}
