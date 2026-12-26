package com.google.android.material.animation;

// Decompiled from: Lcom/google/android/material/animation/AnimationUtils;
public class AnimationUtils {

    // --- Static Fields ---
    public static final android.animation.TimeInterpolator DECELERATE_INTERPOLATOR;
    public static final android.animation.TimeInterpolator FAST_OUT_LINEAR_IN_INTERPOLATOR;
    public static final android.animation.TimeInterpolator FAST_OUT_SLOW_IN_INTERPOLATOR;
    public static final android.animation.TimeInterpolator LINEAR_INTERPOLATOR;
    public static final android.animation.TimeInterpolator LINEAR_OUT_SLOW_IN_INTERPOLATOR;

    static {
        v0 = new android.view.animation.LinearInterpolator();
        v0 = /* new android.view.animation.LinearInterpolator(); */ android.view.animation.LinearInterpolator.<init>(v0);
        com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR = v0; // static android.animation.TimeInterpolator
        v0 = new androidx.interpolator.view.animation.FastOutSlowInInterpolator();
        v0 = /* new androidx.interpolator.view.animation.FastOutSlowInInterpolator(); */ androidx.interpolator.view.animation.FastOutSlowInInterpolator.<init>(v0);
        com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR = v0; // static android.animation.TimeInterpolator
        v0 = new androidx.interpolator.view.animation.FastOutLinearInInterpolator();
        v0 = /* new androidx.interpolator.view.animation.FastOutLinearInInterpolator(); */ androidx.interpolator.view.animation.FastOutLinearInInterpolator.<init>(v0);
        com.google.android.material.animation.AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR = v0; // static android.animation.TimeInterpolator
        v0 = new androidx.interpolator.view.animation.LinearOutSlowInInterpolator();
        v0 = /* new androidx.interpolator.view.animation.LinearOutSlowInInterpolator(); */ androidx.interpolator.view.animation.LinearOutSlowInInterpolator.<init>(v0);
        com.google.android.material.animation.AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR = v0; // static android.animation.TimeInterpolator
        v0 = new android.view.animation.DecelerateInterpolator();
        v0 = /* new android.view.animation.DecelerateInterpolator(); */ android.view.animation.DecelerateInterpolator.<init>(v0);
        com.google.android.material.animation.AnimationUtils.DECELERATE_INTERPOLATOR = v0; // static android.animation.TimeInterpolator
        return;
    }

    public void AnimationUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static float lerp(float p0, float p1, float p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = v2 - v1;
        v0 = v0 * v3;
        v0 += v1;
        return v0;
    }

    public static int lerp(int p0, int p1, float p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = v2 - v1;
        v0 = (float) v0;
        v0 = v0 * v3;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v0);
        v0 = result;
        v0 += v1;
        return v0;
    }

}
