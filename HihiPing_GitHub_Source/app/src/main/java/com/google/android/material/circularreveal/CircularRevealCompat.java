package com.google.android.material.circularreveal;

// Decompiled from: Lcom/google/android/material/circularreveal/CircularRevealCompat;
public final class CircularRevealCompat {


    private void CircularRevealCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.animation.Animator createCircularReveal(com.google.android.material.circularreveal.CircularRevealWidget p0, float p1, float p2, float p3) {
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        v0 = com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealProperty.CIRCULAR_REVEAL; // static android.util.Property
        v1 = com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealEvaluator.CIRCULAR_REVEAL; // static android.animation.TypeEvaluator
        v2 = 1;
        v3 = new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo[v2];
        v4 = new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo();
        v4 = /* new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo(v9, v10, v11); */ com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo.<init>(v4, v9, v10, v11);
        v5 = 0;
        v0[v3] = v4;
        // static: android.animation.ObjectAnimator.ofObject -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofObject(v8, v0, v1, v3);
        v0 = result;
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 21;
        if (v1 < v3) goto L_0096;
        // interface: com.google.android.material.circularreveal.CircularRevealWidget.getRevealInfo -> com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        result = com.google.android.material.circularreveal.CircularRevealWidget.getRevealInfo(v8);
        v1 = result;
        if (v1 == null) goto L_0084;
        v3 = v1.radius; // float
        v4 = v8;
        v4 = (android.view.View) v0;
        v6 = (int) v9;
        v7 = (int) v10;
        // static: android.view.ViewAnimationUtils.createCircularReveal -> android.animation.Animator
        result = android.view.ViewAnimationUtils.createCircularReveal(v4, v6, v7, v3, v11);
        v4 = result;
        v6 = new android.animation.AnimatorSet();
        v6 = /* new android.animation.AnimatorSet(); */ android.animation.AnimatorSet.<init>(v6);
        v7 = 2;
        v7 = new android.animation.Animator[v7];
        v0[v7] = v0;
        v0[v7] = v4;
        android.animation.AnimatorSet.playTogether(v6, v7);
        return v6;
        v2 = new java.lang.IllegalStateException();
        v3 = "Caller must set a non-null RevealInfo before calling this.";
        v2 = /* new java.lang.IllegalStateException(v3); */ java.lang.IllegalStateException.<init>(v2, v3);
        throw v2;
        return v0;
    }

    public static android.animation.Animator createCircularReveal(com.google.android.material.circularreveal.CircularRevealWidget p0, float p1, float p2, float p3, float p4) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v11 = p4;
        v0 = com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealProperty.CIRCULAR_REVEAL; // static android.util.Property
        v1 = com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealEvaluator.CIRCULAR_REVEAL; // static android.animation.TypeEvaluator
        v2 = 2;
        v3 = new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo[v2];
        v4 = new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo();
        v4 = /* new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo(v8, v9, v10); */ com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo.<init>(v4, v8, v9, v10);
        v5 = 0;
        v0[v3] = v4;
        v4 = new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo();
        v4 = /* new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo(v8, v9, v11); */ com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo.<init>(v4, v8, v9, v11);
        v6 = 1;
        v0[v3] = v4;
        // static: android.animation.ObjectAnimator.ofObject -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofObject(v7, v0, v1, v3);
        v0 = result;
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 21;
        if (v1 < v3) goto L_0086;
        v1 = v7;
        v1 = (android.view.View) v0;
        v3 = (int) v8;
        v4 = (int) v9;
        // static: android.view.ViewAnimationUtils.createCircularReveal -> android.animation.Animator
        result = android.view.ViewAnimationUtils.createCircularReveal(v1, v3, v4, v10, v11);
        v1 = result;
        v3 = new android.animation.AnimatorSet();
        v3 = /* new android.animation.AnimatorSet(); */ android.animation.AnimatorSet.<init>(v3);
        v2 = new android.animation.Animator[v2];
        v0[v2] = v0;
        v0[v2] = v1;
        android.animation.AnimatorSet.playTogether(v3, v2);
        return v3;
        return v0;
    }

    public static android.animation.Animator$AnimatorListener createCircularRevealListener(com.google.android.material.circularreveal.CircularRevealWidget p0) {
        v1 = p0;
        v0 = new com.google.android.material.circularreveal.CircularRevealCompat$1();
        v0 = /* new com.google.android.material.circularreveal.CircularRevealCompat$1(v1); */ com.google.android.material.circularreveal.CircularRevealCompat$1.<init>(v0, v1);
        return v0;
    }

}
