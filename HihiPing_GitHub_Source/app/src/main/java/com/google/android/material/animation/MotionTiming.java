package com.google.android.material.animation;

// Decompiled from: Lcom/google/android/material/animation/MotionTiming;
public class MotionTiming {


    // --- Instance Fields ---
    private long delay;
    private long duration;
    private android.animation.TimeInterpolator interpolator;
    private int repeatCount;
    private int repeatMode;

    public void MotionTiming(long p0, long p1) {
        v2 = this;
        v3 = v0;
        v5 = v0;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = 0L;
        v2.delay = v0; // long
        v0 = 300L;
        v2.duration = v0; // long
        v0 = 0;
        v2.interpolator = v0; // android.animation.TimeInterpolator
        v0 = 0;
        v2.repeatCount = v0; // int
        v0 = 1;
        v2.repeatMode = v0; // int
        v2.delay = v3; // long
        v2.duration = v5; // long
        return;
    }

    public void MotionTiming(long p0, long p1, android.animation.TimeInterpolator p2) {
        v2 = this;
        v3 = v0;
        v5 = v0;
        v7 = p2;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = 0L;
        v2.delay = v0; // long
        v0 = 300L;
        v2.duration = v0; // long
        v0 = 0;
        v2.interpolator = v0; // android.animation.TimeInterpolator
        v0 = 0;
        v2.repeatCount = v0; // int
        v0 = 1;
        v2.repeatMode = v0; // int
        v2.delay = v3; // long
        v2.duration = v5; // long
        v2.interpolator = v7; // android.animation.TimeInterpolator
        return;
    }

    static com.google.android.material.animation.MotionTiming createFromAnimator(android.animation.ValueAnimator p0) {
        v7 = p0;
        v6 = new com.google.android.material.animation.MotionTiming();
        // virtual: android.animation.ValueAnimator.getStartDelay -> long
        result = android.animation.ValueAnimator.getStartDelay(v7);
        v1 = result;
        // virtual: android.animation.ValueAnimator.getDuration -> long
        result = android.animation.ValueAnimator.getDuration(v7);
        v3 = result;
        // static: com.google.android.material.animation.MotionTiming.getInterpolatorCompat -> android.animation.TimeInterpolator
        result = com.google.android.material.animation.MotionTiming.getInterpolatorCompat(v7);
        v5 = result;
        v0 = v6;
        com.google.android.material.animation.MotionTiming.<init>(v0, v1, v2, v3, v4, v5);
        // virtual: android.animation.ValueAnimator.getRepeatCount -> int
        result = android.animation.ValueAnimator.getRepeatCount(v7);
        v1 = result;
        v0.repeatCount = v1; // int
        // virtual: android.animation.ValueAnimator.getRepeatMode -> int
        result = android.animation.ValueAnimator.getRepeatMode(v7);
        v1 = result;
        v0.repeatMode = v1; // int
        return v0;
    }

    private static android.animation.TimeInterpolator getInterpolatorCompat(android.animation.ValueAnimator p0) {
        v2 = p0;
        // virtual: android.animation.ValueAnimator.getInterpolator -> android.animation.TimeInterpolator
        result = android.animation.ValueAnimator.getInterpolator(v2);
        v0 = result;
        v1 = (v0 instanceof android.view.animation.AccelerateDecelerateInterpolator) ? 1 : 0;
        if (v1 != null) goto L_003a;
        if (v0 != null) goto L_001c;
        goto L_003a;
        v1 = (v0 instanceof android.view.animation.AccelerateInterpolator) ? 1 : 0;
        if (v1 == null) goto L_002a;
        v1 = com.google.android.material.animation.AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR; // static android.animation.TimeInterpolator
        return v1;
        v1 = (v0 instanceof android.view.animation.DecelerateInterpolator) ? 1 : 0;
        if (v1 == null) goto L_0038;
        v1 = com.google.android.material.animation.AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR; // static android.animation.TimeInterpolator
        return v1;
        return v0;
        v1 = com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR; // static android.animation.TimeInterpolator
        return v1;
    }

    public void method_37036() {
        v2 = this;
        v3 = v8;
        // virtual: com.google.android.material.animation.MotionTiming.getDelay -> long
        result = com.google.android.material.animation.MotionTiming.getDelay(v2);
        v0 = result;
        android.animation.Animator.setStartDelay(v3, v0, v1);
        // virtual: com.google.android.material.animation.MotionTiming.getDuration -> long
        result = com.google.android.material.animation.MotionTiming.getDuration(v2);
        v0 = result;
        // virtual: android.animation.Animator.setDuration -> android.animation.Animator
        result = android.animation.Animator.setDuration(v3, v0, v1);
        // virtual: com.google.android.material.animation.MotionTiming.getInterpolator -> android.animation.TimeInterpolator
        result = com.google.android.material.animation.MotionTiming.getInterpolator(v2);
        v0 = result;
        android.animation.Animator.setInterpolator(v3, v0);
        v0 = (v3 instanceof android.animation.ValueAnimator) ? 1 : 0;
        if (v0 == null) goto L_0062;
        v0 = v3;
        v0 = (android.animation.ValueAnimator) v0;
        // virtual: com.google.android.material.animation.MotionTiming.getRepeatCount -> int
        result = com.google.android.material.animation.MotionTiming.getRepeatCount(v2);
        v1 = result;
        android.animation.ValueAnimator.setRepeatCount(v0, v1);
        v0 = v3;
        v0 = (android.animation.ValueAnimator) v0;
        // virtual: com.google.android.material.animation.MotionTiming.getRepeatMode -> int
        result = com.google.android.material.animation.MotionTiming.getRepeatMode(v2);
        v1 = result;
        android.animation.ValueAnimator.setRepeatMode(v0, v1);
        return;
    }

    public void method_37038() {
        v7 = this;
        v8 = v13;
        if (v7 != v8) goto L_0010;
        v0 = 1;
        return v0;
        v0 = 0;
        if (v8 == null) goto L_00be;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v7);
        v1 = result;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v8);
        v2 = result;
        if (v1 == v2) goto L_002e;
        goto L_00be;
        v1 = v8;
        v1 = (com.google.android.material.animation.MotionTiming) v0;
        // virtual: com.google.android.material.animation.MotionTiming.getDelay -> long
        result = com.google.android.material.animation.MotionTiming.getDelay(v7);
        v2 = result;
        // virtual: com.google.android.material.animation.MotionTiming.getDelay -> long
        result = com.google.android.material.animation.MotionTiming.getDelay(v1);
        v4 = result;
        v6 = cmp-long(v2, v4);
        if (v6 == null) goto L_004e;
        return v0;
        // virtual: com.google.android.material.animation.MotionTiming.getDuration -> long
        result = com.google.android.material.animation.MotionTiming.getDuration(v7);
        v2 = result;
        // virtual: com.google.android.material.animation.MotionTiming.getDuration -> long
        result = com.google.android.material.animation.MotionTiming.getDuration(v1);
        v4 = result;
        v6 = cmp-long(v2, v4);
        if (v6 == null) goto L_0068;
        return v0;
        // virtual: com.google.android.material.animation.MotionTiming.getRepeatCount -> int
        result = com.google.android.material.animation.MotionTiming.getRepeatCount(v7);
        v2 = result;
        // virtual: com.google.android.material.animation.MotionTiming.getRepeatCount -> int
        result = com.google.android.material.animation.MotionTiming.getRepeatCount(v1);
        v3 = result;
        if (v2 == v3) goto L_007e;
        return v0;
        // virtual: com.google.android.material.animation.MotionTiming.getRepeatMode -> int
        result = com.google.android.material.animation.MotionTiming.getRepeatMode(v7);
        v2 = result;
        // virtual: com.google.android.material.animation.MotionTiming.getRepeatMode -> int
        result = com.google.android.material.animation.MotionTiming.getRepeatMode(v1);
        v3 = result;
        if (v2 == v3) goto L_0094;
        return v0;
        // virtual: com.google.android.material.animation.MotionTiming.getInterpolator -> android.animation.TimeInterpolator
        result = com.google.android.material.animation.MotionTiming.getInterpolator(v7);
        v0 = result;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v0);
        v0 = result;
        // virtual: com.google.android.material.animation.MotionTiming.getInterpolator -> android.animation.TimeInterpolator
        result = com.google.android.material.animation.MotionTiming.getInterpolator(v1);
        v2 = result;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v2);
        v2 = result;
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v0, v2);
        v0 = result;
        return v0;
        return v0;
    }

    public void method_37039() {
        v2 = this;
        v0 = v2.delay; // long
        return v0;
    }

    public void method_37040() {
        v2 = this;
        v0 = v2.duration; // long
        return v0;
    }

    public void method_37041() {
        v1 = this;
        v0 = v1.interpolator; // android.animation.TimeInterpolator
        if (v0 == null) goto L_0010;
        goto L_0014;
        v0 = com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR; // static android.animation.TimeInterpolator
        return v0;
    }

    public void method_37043() {
        v1 = this;
        v0 = v1.repeatCount; // int
        return v0;
    }

    public void method_37044() {
        v1 = this;
        v0 = v1.repeatMode; // int
        return v0;
    }

    public void method_37045() {
        v7 = this;
        // virtual: com.google.android.material.animation.MotionTiming.getDelay -> long
        result = com.google.android.material.animation.MotionTiming.getDelay(v7);
        v0 = result;
        // virtual: com.google.android.material.animation.MotionTiming.getDelay -> long
        result = com.google.android.material.animation.MotionTiming.getDelay(v7);
        v2 = result;
        v4 = 32;
        v2 >>>= v4;
        v0 ^= v2;
        v1 = (int) v0;
        v0 = v1 * 31;
        // virtual: com.google.android.material.animation.MotionTiming.getDuration -> long
        result = com.google.android.material.animation.MotionTiming.getDuration(v7);
        v2 = result;
        // virtual: com.google.android.material.animation.MotionTiming.getDuration -> long
        result = com.google.android.material.animation.MotionTiming.getDuration(v7);
        v5 = result;
        v4 = v5 >>> v4;
        v2 ^= v4;
        v3 = (int) v2;
        v0 += v3;
        v1 = v0 * 31;
        // virtual: com.google.android.material.animation.MotionTiming.getInterpolator -> android.animation.TimeInterpolator
        result = com.google.android.material.animation.MotionTiming.getInterpolator(v7);
        v2 = result;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v2);
        v2 = result;
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v2);
        v2 = result;
        v1 += v2;
        v0 = v1 * 31;
        // virtual: com.google.android.material.animation.MotionTiming.getRepeatCount -> int
        result = com.google.android.material.animation.MotionTiming.getRepeatCount(v7);
        v2 = result;
        v0 += v2;
        v1 = v0 * 31;
        // virtual: com.google.android.material.animation.MotionTiming.getRepeatMode -> int
        result = com.google.android.material.animation.MotionTiming.getRepeatMode(v7);
        v2 = result;
        v1 += v2;
        return v1;
    }

    public void method_37046() {
        v3 = this;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = 10;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v3);
        v1 = result;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = 123;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // static: java.lang.System.identityHashCode -> int
        result = java.lang.System.identityHashCode(v3);
        v1 = result;
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = " delay: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: com.google.android.material.animation.MotionTiming.getDelay -> long
        result = com.google.android.material.animation.MotionTiming.getDelay(v3);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1, v2);
        v1 = " duration: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: com.google.android.material.animation.MotionTiming.getDuration -> long
        result = com.google.android.material.animation.MotionTiming.getDuration(v3);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1, v2);
        v1 = " interpolator: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: com.google.android.material.animation.MotionTiming.getInterpolator -> android.animation.TimeInterpolator
        result = com.google.android.material.animation.MotionTiming.getInterpolator(v3);
        v1 = result;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = " repeatCount: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: com.google.android.material.animation.MotionTiming.getRepeatCount -> int
        result = com.google.android.material.animation.MotionTiming.getRepeatCount(v3);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = " repeatMode: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: com.google.android.material.animation.MotionTiming.getRepeatMode -> int
        result = com.google.android.material.animation.MotionTiming.getRepeatMode(v3);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = "}\n";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v1 = result;
        return v1;
    }

}
