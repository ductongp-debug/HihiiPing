package com.google.android.material.animation;

// Decompiled from: Lcom/google/android/material/animation/AnimatorSetCompat;
public class AnimatorSetCompat {


    public void AnimatorSetCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void playTogether(android.animation.AnimatorSet p0, java.util.List p1) {
        v9 = p0;
        v10 = p1;
        v0 = 0L;
        v2 = 0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v10);
        v3 = result;
        if (v2 >= v3) goto L_0048;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v10, v2);
        v4 = result;
        v4 = (android.animation.Animator) v0;
        // virtual: android.animation.Animator.getStartDelay -> long
        result = android.animation.Animator.getStartDelay(v4);
        v5 = result;
        // virtual: android.animation.Animator.getDuration -> long
        result = android.animation.Animator.getDuration(v4);
        v7 = result;
        v5 += v7;
        // static: java.lang.Math.max -> long
        result = java.lang.Math.max(v0, v1, v5, v6);
        v0 = result;
        v2 = v2 + 1;
        goto L_0016;
        v2 = 2;
        v2 = new int[v2];
        // fill-array-data v2
        // static: android.animation.ValueAnimator.ofInt -> android.animation.ValueAnimator
        result = android.animation.ValueAnimator.ofInt(v2);
        v2 = result;
        // virtual: android.animation.Animator.setDuration -> android.animation.Animator
        result = android.animation.Animator.setDuration(v2, v0, v1);
        v3 = 0;
        java.util.List.add(v10, v3, v2);
        android.animation.AnimatorSet.playTogether(v9, v10);
        return;
        v0 = v0;
        v0 = v0;
    }

}
