package androidx.swiperefreshlayout.widget;

// Decompiled from: Landroidx/swiperefreshlayout/widget/CircularProgressDrawable;
public class CircularProgressDrawable extends android.graphics.drawable.Drawable implements android.graphics.drawable.Animatable {

    // --- Static Fields ---
    private static final int ANIMATION_DURATION;
    private static final int ARROW_HEIGHT;
    private static final int ARROW_HEIGHT_LARGE;
    private static final int ARROW_WIDTH;
    private static final int ARROW_WIDTH_LARGE;
    private static final float CENTER_RADIUS;
    private static final float CENTER_RADIUS_LARGE;
    private static final int[] COLORS;
    private static final float COLOR_CHANGE_OFFSET;
    public static final int DEFAULT;
    private static final float GROUP_FULL_ROTATION;
    public static final int LARGE;
    private static final android.view.animation.Interpolator LINEAR_INTERPOLATOR;
    private static final android.view.animation.Interpolator MATERIAL_INTERPOLATOR;
    private static final float MAX_PROGRESS_ARC;
    private static final float MIN_PROGRESS_ARC;
    private static final float RING_ROTATION;
    private static final float SHRINK_OFFSET;
    private static final float STROKE_WIDTH;
    private static final float STROKE_WIDTH_LARGE;

    // --- Instance Fields ---
    private android.animation.Animator mAnimator;
     boolean mFinishing;
    private android.content.res.Resources mResources;
    private final androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring mRing;
    private float mRotation;
     float mRotationCount;

    static {
        v0 = new android.view.animation.LinearInterpolator();
        v0 = /* new android.view.animation.LinearInterpolator(); */ android.view.animation.LinearInterpolator.<init>(v0);
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.LINEAR_INTERPOLATOR = v0; // static android.view.animation.Interpolator
        v0 = new androidx.interpolator.view.animation.FastOutSlowInInterpolator();
        v0 = /* new androidx.interpolator.view.animation.FastOutSlowInInterpolator(); */ androidx.interpolator.view.animation.FastOutSlowInInterpolator.<init>(v0);
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.MATERIAL_INTERPOLATOR = v0; // static android.view.animation.Interpolator
        v0 = 1;
        v0 = new int[v0];
        v1 = 0;
        v2 = -1.7014118346046923e+38f; // 0xff000000
        v0[v0] = v2;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.COLORS = v0; // static int[]
        return;
    }

    public void CircularProgressDrawable(android.content.Context p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new android.graphics.drawable.Drawable(); */ android.graphics.drawable.Drawable.<init>(v2);
        // static: androidx.core.util.Preconditions.checkNotNull -> java.lang.Object
        result = androidx.core.util.Preconditions.checkNotNull(v3);
        v0 = result;
        v0 = (android.content.Context) v0;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        v2.mResources = v0; // android.content.res.Resources
        v0 = new androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring();
        v0 = /* new androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring(); */ androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.<init>(v0);
        v2.mRing = v0; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        v1 = androidx.swiperefreshlayout.widget.CircularProgressDrawable.COLORS; // static int[]
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setColors(v0, v1);
        v0 = 2.5f; // 0x40200000
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.setStrokeWidth(v2, v0);
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.setupAnimators(v2);
        return;
    }

    private void applyFinishTranslation(float p0, androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.updateRingColor(v4, v5, v6);
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingRotation -> float
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingRotation(v6);
        v0 = result;
        v1 = 1061997773;
        v0 /= v1;
        v0 = (double) v0;
        // static: java.lang.Math.floor -> double
        result = java.lang.Math.floor(v0, v1);
        v0 = result;
        v2 = 4607182418800017408L;
        v0 += v2;
        v0 = (float) v0;
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingStartTrim -> float
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingStartTrim(v6);
        v1 = result;
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingEndTrim -> float
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingEndTrim(v6);
        v2 = result;
        v3 = 1008981770;
        v2 -= v3;
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingStartTrim -> float
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingStartTrim(v6);
        v3 = result;
        v2 -= v3;
        v2 = v2 * v5;
        v1 += v2;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setStartTrim(v6, v1);
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingEndTrim -> float
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingEndTrim(v6);
        v2 = result;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setEndTrim(v6, v2);
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingRotation -> float
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingRotation(v6);
        v2 = result;
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingRotation -> float
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingRotation(v6);
        v3 = result;
        v3 = v0 - v3;
        v3 = v3 * v5;
        v2 += v3;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setRotation(v6, v2);
        return;
    }

    private int evaluateColorChange(float p0, int p1, int p2) {
        v10 = this;
        v11 = p0;
        v12 = p1;
        v13 = p2;
        v0 = v12 >> 24;
        v0 = v0 & 255;
        v1 = v12 >> 16;
        v1 = v1 & 255;
        v2 = v12 >> 8;
        v2 = v2 & 255;
        v3 = v12 & 255;
        v4 = v13 >> 24;
        v4 = v4 & 255;
        v5 = v13 >> 16;
        v5 = v5 & 255;
        v6 = v13 >> 8;
        v6 = v6 & 255;
        v7 = v13 & 255;
        v8 = v4 - v0;
        v8 = (float) v8;
        v8 = v8 * v11;
        v8 = (int) v8;
        v8 += v0;
        v8 = v8 << 24;
        v9 = v5 - v1;
        v9 = (float) v9;
        v9 = v9 * v11;
        v9 = (int) v9;
        v9 += v1;
        v9 = v9 << 16;
        v8 |= v9;
        v9 = v6 - v2;
        v9 = (float) v9;
        v9 = v9 * v11;
        v9 = (int) v9;
        v9 += v2;
        v9 = v9 << 8;
        v8 |= v9;
        v9 = v7 - v3;
        v9 = (float) v9;
        v9 = v9 * v11;
        v9 = (int) v9;
        v9 += v3;
        v8 |= v9;
        return v8;
    }

    private float getRotation() {
        v1 = this;
        v0 = v1.mRotation; // float
        return v0;
    }

    private void setRotation(float p0) {
        v0 = this;
        v1 = p0;
        v0.mRotation = v1; // float
        return;
    }

    private void setSizeParameters(float p0, float p1, float p2, float p3) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        v0 = v5.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        v1 = v5.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v1);
        v1 = result;
        v2 = v1.density; // float
        v3 = v7 * v2;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setStrokeWidth(v0, v3);
        v3 = v6 * v2;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setCenterRadius(v0, v3);
        v3 = 0;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setColorIndex(v0, v3);
        v3 = v8 * v2;
        v4 = v9 * v2;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setArrowDimensions(v0, v3, v4);
        return;
    }

    private void setupAnimators() {
        v3 = this;
        v0 = v3.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        v1 = 2;
        v1 = new float[v1];
        // fill-array-data v1
        // static: android.animation.ValueAnimator.ofFloat -> android.animation.ValueAnimator
        result = android.animation.ValueAnimator.ofFloat(v1);
        v1 = result;
        v2 = new androidx.swiperefreshlayout.widget.CircularProgressDrawable$1();
        v2 = /* new androidx.swiperefreshlayout.widget.CircularProgressDrawable$1(v3, v0); */ androidx.swiperefreshlayout.widget.CircularProgressDrawable$1.<init>(v2, v3, v0);
        android.animation.ValueAnimator.addUpdateListener(v1, v2);
        v2 = -1;
        android.animation.ValueAnimator.setRepeatCount(v1, v2);
        v2 = 1;
        android.animation.ValueAnimator.setRepeatMode(v1, v2);
        v2 = androidx.swiperefreshlayout.widget.CircularProgressDrawable.LINEAR_INTERPOLATOR; // static android.view.animation.Interpolator
        android.animation.ValueAnimator.setInterpolator(v1, v2);
        v2 = new androidx.swiperefreshlayout.widget.CircularProgressDrawable$2();
        v2 = /* new androidx.swiperefreshlayout.widget.CircularProgressDrawable$2(v3, v0); */ androidx.swiperefreshlayout.widget.CircularProgressDrawable$2.<init>(v2, v3, v0);
        android.animation.ValueAnimator.addListener(v1, v2);
        v3.mAnimator = v1; // android.animation.Animator
        return;
        v0 = v0;
        v0 = v0;
        v15 = -v3;
    }

     void method_33312() {
        v7 = this;
        v8 = v15;
        v9 = v16;
        v10 = v17;
        v0 = v7.mFinishing; // boolean
        if (v0 == null) goto L_0020;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.applyFinishTranslation(v7, v8, v9);
        goto L_00d0;
        v0 = 1.0f; // 0x3f800000
        v1 = cmpl-float(v8, v0);
        if (v1 != null) goto L_0030;
        if (v10 == null) goto L_00d0;
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingRotation -> float
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingRotation(v9);
        v1 = result;
        v2 = 1008981770;
        v3 = 1061830001;
        v4 = 0.5f; // 0x3f000000
        v5 = cmpg-float(v8, v4);
        if (v5 >= 0) goto L_0072;
        v0 = v8 / v4;
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingStartTrim -> float
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingStartTrim(v9);
        v4 = result;
        v5 = androidx.swiperefreshlayout.widget.CircularProgressDrawable.MATERIAL_INTERPOLATOR; // static android.view.animation.Interpolator
        // interface: android.view.animation.Interpolator.getInterpolation -> float
        result = android.view.animation.Interpolator.getInterpolation(v5, v0);
        v5 = result;
        v5 = v5 * v3;
        v5 += v2;
        v5 += v4;
        goto L_009e;
        v5 = v8 - v4;
        v5 /= v4;
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingStartTrim -> float
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingStartTrim(v9);
        v4 = result;
        v4 += v3;
        v6 = androidx.swiperefreshlayout.widget.CircularProgressDrawable.MATERIAL_INTERPOLATOR; // static android.view.animation.Interpolator
        // interface: android.view.animation.Interpolator.getInterpolation -> float
        result = android.view.animation.Interpolator.getInterpolation(v6, v5);
        v6 = result;
        v0 -= v6;
        v0 = v0 * v3;
        v0 += v2;
        v0 = v4 - v0;
        v5 = v4;
        v4 = v0;
        v0 = 1045891644;
        v0 = v0 * v8;
        v0 += v1;
        v2 = 216.0f; // 0x43580000
        v3 = v7.mRotationCount; // float
        v3 += v8;
        v3 = v3 * v2;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setStartTrim(v9, v4);
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setEndTrim(v9, v5);
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setRotation(v9, v0);
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.setRotation(v7, v3);
        return;
    }

    public void method_33313() {
        v4 = this;
        v5 = v10;
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable.getBounds -> android.graphics.Rect
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable.getBounds(v4);
        v0 = result;
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v5);
        v1 = v4.mRotation; // float
        // virtual: android.graphics.Rect.exactCenterX -> float
        result = android.graphics.Rect.exactCenterX(v0);
        v2 = result;
        // virtual: android.graphics.Rect.exactCenterY -> float
        result = android.graphics.Rect.exactCenterY(v0);
        v3 = result;
        android.graphics.Canvas.rotate(v5, v1, v2, v3);
        v1 = v4.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.draw(v1, v5, v0);
        android.graphics.Canvas.restore(v5);
        return;
    }

    public void method_33315() {
        v1 = this;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getAlpha -> int
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getAlpha(v0);
        v0 = result;
        return v0;
    }

    public void method_33316() {
        v1 = this;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getShowArrow -> boolean
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getShowArrow(v0);
        v0 = result;
        return v0;
    }

    public void method_33317() {
        v1 = this;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getArrowHeight -> float
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getArrowHeight(v0);
        v0 = result;
        return v0;
    }

    public void method_33318() {
        v1 = this;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getArrowScale -> float
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getArrowScale(v0);
        v0 = result;
        return v0;
    }

    public void method_33319() {
        v1 = this;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getArrowWidth -> float
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getArrowWidth(v0);
        v0 = result;
        return v0;
    }

    public void method_33320() {
        v1 = this;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getBackgroundColor -> int
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getBackgroundColor(v0);
        v0 = result;
        return v0;
    }

    public void method_33322() {
        v1 = this;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getCenterRadius -> float
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getCenterRadius(v0);
        v0 = result;
        return v0;
    }

    public void method_33323() {
        v1 = this;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getColors -> int[]
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getColors(v0);
        v0 = result;
        return v0;
    }

    public void method_33324() {
        v1 = this;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getEndTrim -> float
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getEndTrim(v0);
        v0 = result;
        return v0;
    }

    public void method_33325() {
        v1 = this;
        v0 = -3;
        return v0;
    }

    public void method_33326() {
        v1 = this;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getRotation -> float
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getRotation(v0);
        v0 = result;
        return v0;
    }

    public void method_33328() {
        v1 = this;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartTrim -> float
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartTrim(v0);
        v0 = result;
        return v0;
    }

    public void method_33329() {
        v1 = this;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStrokeCap -> android.graphics.Paint$Cap
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStrokeCap(v0);
        v0 = result;
        return v0;
    }

    public void method_33330() {
        v1 = this;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStrokeWidth -> float
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStrokeWidth(v0);
        v0 = result;
        return v0;
    }

    public void method_33332() {
        v1 = this;
        v0 = v1.mAnimator; // android.animation.Animator
        // virtual: android.animation.Animator.isRunning -> boolean
        result = android.animation.Animator.isRunning(v0);
        v0 = result;
        return v0;
    }

    public void method_33333() {
        v1 = this;
        v2 = v7;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setAlpha(v0, v2);
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.invalidateSelf(v1);
        return;
    }

    public void method_33334() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setArrowDimensions(v0, v2, v3);
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.invalidateSelf(v1);
        return;
    }

    public void method_33335() {
        v1 = this;
        v2 = v7;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setShowArrow(v0, v2);
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.invalidateSelf(v1);
        return;
    }

    public void method_33336() {
        v1 = this;
        v2 = v7;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setArrowScale(v0, v2);
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.invalidateSelf(v1);
        return;
    }

    public void method_33337() {
        v1 = this;
        v2 = v7;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setBackgroundColor(v0, v2);
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.invalidateSelf(v1);
        return;
    }

    public void method_33338() {
        v1 = this;
        v2 = v7;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setCenterRadius(v0, v2);
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.invalidateSelf(v1);
        return;
    }

    public void method_33339() {
        v1 = this;
        v2 = v7;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setColorFilter(v0, v2);
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.invalidateSelf(v1);
        return;
    }

    public void method_33340() {
        v2 = this;
        v3 = v8;
        v0 = v2.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setColors(v0, v3);
        v0 = v2.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        v1 = 0;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setColorIndex(v0, v1);
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.invalidateSelf(v2);
        return;
    }

    public void method_33341() {
        v1 = this;
        v2 = v7;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setRotation(v0, v2);
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.invalidateSelf(v1);
        return;
    }

    public void method_33344() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setStartTrim(v0, v2);
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setEndTrim(v0, v3);
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.invalidateSelf(v1);
        return;
    }

    public void method_33345() {
        v1 = this;
        v2 = v7;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setStrokeCap(v0, v2);
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.invalidateSelf(v1);
        return;
    }

    public void method_33346() {
        v1 = this;
        v2 = v7;
        v0 = v1.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setStrokeWidth(v0, v2);
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.invalidateSelf(v1);
        return;
    }

    public void method_33347() {
        v4 = this;
        v5 = v10;
        if (v5 != null) goto L_0024;
        v0 = 11.0f; // 0x41300000
        v1 = 3.0f; // 0x40400000
        v2 = 12.0f; // 0x41400000
        v3 = 6.0f; // 0x40c00000
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.setSizeParameters(v4, v0, v1, v2, v3);
        goto L_003a;
        v0 = 7.5f; // 0x40f00000
        v1 = 2.5f; // 0x40200000
        v2 = 10.0f; // 0x41200000
        v3 = 5.0f; // 0x40a00000
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.setSizeParameters(v4, v0, v1, v2, v3);
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.invalidateSelf(v4);
        return;
    }

    public void method_33349() {
        v3 = this;
        v0 = v3.mAnimator; // android.animation.Animator
        android.animation.Animator.cancel(v0);
        v0 = v3.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.storeOriginals(v0);
        v0 = v3.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getEndTrim -> float
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getEndTrim(v0);
        v0 = result;
        v1 = v3.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartTrim -> float
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartTrim(v1);
        v1 = result;
        v0 = cmpl-float(v0, v1);
        if (v0 == null) goto L_0058;
        v0 = 1;
        v3.mFinishing = v0; // boolean
        v0 = v3.mAnimator; // android.animation.Animator
        v1 = 666L;
        // virtual: android.animation.Animator.setDuration -> android.animation.Animator
        result = android.animation.Animator.setDuration(v0, v1, v2);
        v0 = v3.mAnimator; // android.animation.Animator
        android.animation.Animator.start(v0);
        goto L_0086;
        v0 = v3.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        v1 = 0;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setColorIndex(v0, v1);
        v0 = v3.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.resetOriginals(v0);
        v0 = v3.mAnimator; // android.animation.Animator
        v1 = 1332L;
        // virtual: android.animation.Animator.setDuration -> android.animation.Animator
        result = android.animation.Animator.setDuration(v0, v1, v2);
        v0 = v3.mAnimator; // android.animation.Animator
        android.animation.Animator.start(v0);
        return;
    }

    public void method_33350() {
        v2 = this;
        v0 = v2.mAnimator; // android.animation.Animator
        android.animation.Animator.cancel(v0);
        v0 = 0;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.setRotation(v2, v0);
        v0 = v2.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        v1 = 0;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setShowArrow(v0, v1);
        v0 = v2.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setColorIndex(v0, v1);
        v0 = v2.mRing; // androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.resetOriginals(v0);
        androidx.swiperefreshlayout.widget.CircularProgressDrawable.invalidateSelf(v2);
        return;
    }

     void method_33351() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = 0.75f; // 0x3f400000
        v1 = cmpl-float(v4, v0);
        if (v1 <= 0) goto L_0042;
        v0 = v4 - v0;
        v1 = 0.25f; // 0x3e800000
        v0 /= v1;
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingColor -> int
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingColor(v5);
        v1 = result;
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getNextColor -> int
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getNextColor(v5);
        v2 = result;
        // direct: androidx.swiperefreshlayout.widget.CircularProgressDrawable.evaluateColorChange -> int
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable.evaluateColorChange(v3, v0, v1, v2);
        v0 = result;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setColor(v5, v0);
        goto L_0050;
        // virtual: androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingColor -> int
        result = androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.getStartingColor(v5);
        v0 = result;
        androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring.setColor(v5, v0);
        return;
    }

}
