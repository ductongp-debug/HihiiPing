package com.google.android.material.behavior;

// Decompiled from: Lcom/google/android/material/behavior/HideBottomViewOnScrollBehavior;
public class HideBottomViewOnScrollBehavior extends androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior {

    // --- Static Fields ---
    protected static final int ENTER_ANIMATION_DURATION;
    protected static final int EXIT_ANIMATION_DURATION;
    private static final int STATE_SCROLLED_DOWN;
    private static final int STATE_SCROLLED_UP;

    // --- Instance Fields ---
    private android.view.ViewPropertyAnimator currentAnimator;
    private int currentState;
    private int height;

    public void HideBottomViewOnScrollBehavior() {
        v1 = this;
        v1 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior(); */ androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.<init>(v1);
        v0 = 0;
        v1.height = v0; // int
        v0 = 2;
        v1.currentState = v0; // int
        return;
    }

    public void HideBottomViewOnScrollBehavior(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior(v2, v3); */ androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.<init>(v1, v2, v3);
        v0 = 0;
        v1.height = v0; // int
        v0 = 2;
        v1.currentState = v0; // int
        return;
    }

    static android.view.ViewPropertyAnimator access$002(com.google.android.material.behavior.HideBottomViewOnScrollBehavior p0, android.view.ViewPropertyAnimator p1) {
        v0 = p0;
        v1 = p1;
        v0.currentAnimator = v1; // android.view.ViewPropertyAnimator
        return v1;
    }

    private void animateChildTo(android.view.View p0, int p1, long p2, android.animation.TimeInterpolator p3) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = v0;
        v7 = p3;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v3);
        v0 = result;
        v1 = (float) v4;
        // virtual: android.view.ViewPropertyAnimator.translationY -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.translationY(v0, v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.setInterpolator -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setInterpolator(v0, v7);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v0, v5, v6);
        v0 = result;
        v1 = new com.google.android.material.behavior.HideBottomViewOnScrollBehavior$1();
        v1 = /* new com.google.android.material.behavior.HideBottomViewOnScrollBehavior$1(v2); */ com.google.android.material.behavior.HideBottomViewOnScrollBehavior$1.<init>(v1, v2);
        // virtual: android.view.ViewPropertyAnimator.setListener -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setListener(v0, v1);
        v0 = result;
        v2.currentAnimator = v0; // android.view.ViewPropertyAnimator
        return;
    }

    public void method_37753() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v3);
        v0 = result;
        v1.height = v0; // int
        // super: androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onLayoutChild -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onLayoutChild(v1, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public void method_37754() {
        v2 = this;
        v3 = v14;
        v4 = v15;
        v5 = v16;
        v6 = v17;
        v7 = v18;
        v8 = v19;
        v9 = v20;
        v0 = v2.currentState; // int
        v1 = 1;
        if (v0 == v1) goto L_0038;
        if (v7 <= 0) goto L_0038;
        com.google.android.material.behavior.HideBottomViewOnScrollBehavior.slideDown(v2, v4);
        goto L_0048;
        v1 = 2;
        if (v0 == v1) goto L_0048;
        if (v7 >= 0) goto L_0048;
        com.google.android.material.behavior.HideBottomViewOnScrollBehavior.slideUp(v2, v4);
        return;
    }

    public void method_37755() {
        v1 = this;
        v2 = v11;
        v3 = v12;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v0 = 2;
        if (v6 != v0) goto L_0024;
        v0 = 1;
        goto L_0026;
        v0 = 0;
        return v0;
    }

    protected void method_37757() {
        v7 = this;
        v8 = v13;
        v0 = v7.currentAnimator; // android.view.ViewPropertyAnimator
        if (v0 == null) goto L_001c;
        android.view.ViewPropertyAnimator.cancel(v0);
        android.view.View.clearAnimation(v8);
        v0 = 1;
        v7.currentState = v0; // int
        v3 = v7.height; // int
        v4 = 175L;
        v6 = com.google.android.material.animation.AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR; // static android.animation.TimeInterpolator
        v1 = v7;
        v2 = v8;
        com.google.android.material.behavior.HideBottomViewOnScrollBehavior.animateChildTo(v1, v2, v3, v4, v5, v6);
        return;
    }

    protected void method_37758() {
        v7 = this;
        v8 = v13;
        v0 = v7.currentAnimator; // android.view.ViewPropertyAnimator
        if (v0 == null) goto L_001c;
        android.view.ViewPropertyAnimator.cancel(v0);
        android.view.View.clearAnimation(v8);
        v0 = 2;
        v7.currentState = v0; // int
        v3 = 0;
        v4 = 225L;
        v6 = com.google.android.material.animation.AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR; // static android.animation.TimeInterpolator
        v1 = v7;
        v2 = v8;
        com.google.android.material.behavior.HideBottomViewOnScrollBehavior.animateChildTo(v1, v2, v3, v4, v5, v6);
        return;
    }

}
