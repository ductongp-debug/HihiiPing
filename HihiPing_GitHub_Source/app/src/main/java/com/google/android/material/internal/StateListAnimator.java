package com.google.android.material.internal;

// Decompiled from: Lcom/google/android/material/internal/StateListAnimator;
public final class StateListAnimator {


    // --- Instance Fields ---
    private final android.animation.Animator$AnimatorListener animationListener;
    private com.google.android.material.internal.StateListAnimator$Tuple lastMatch;
     android.animation.ValueAnimator runningAnimator;
    private final java.util.ArrayList tuples;

    public void StateListAnimator() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.tuples = v0; // java.util.ArrayList
        v0 = 0;
        v1.lastMatch = v0; // com.google.android.material.internal.StateListAnimator$Tuple
        v1.runningAnimator = v0; // android.animation.ValueAnimator
        v0 = new com.google.android.material.internal.StateListAnimator$1();
        v0 = /* new com.google.android.material.internal.StateListAnimator$1(v1); */ com.google.android.material.internal.StateListAnimator$1.<init>(v0, v1);
        v1.animationListener = v0; // android.animation.Animator$AnimatorListener
        return;
    }

    private void cancel() {
        v1 = this;
        v0 = v1.runningAnimator; // android.animation.ValueAnimator
        if (v0 == null) goto L_0018;
        android.animation.ValueAnimator.cancel(v0);
        v0 = 0;
        v1.runningAnimator = v0; // android.animation.ValueAnimator
        return;
    }

    private void start(com.google.android.material.internal.StateListAnimator$Tuple p0) {
        v1 = this;
        v2 = p0;
        v0 = v2.animator; // android.animation.ValueAnimator
        v1.runningAnimator = v0; // android.animation.ValueAnimator
        android.animation.ValueAnimator.start(v0);
        return;
    }

    public void method_41218() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = new com.google.android.material.internal.StateListAnimator$Tuple();
        v0 = /* new com.google.android.material.internal.StateListAnimator$Tuple(v3, v4); */ com.google.android.material.internal.StateListAnimator$Tuple.<init>(v0, v3, v4);
        v1 = v2.animationListener; // android.animation.Animator$AnimatorListener
        android.animation.ValueAnimator.addListener(v4, v1);
        v1 = v2.tuples; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v0);
        return;
    }

    public void method_41220() {
        v1 = this;
        v0 = v1.runningAnimator; // android.animation.ValueAnimator
        if (v0 == null) goto L_0018;
        android.animation.ValueAnimator.end(v0);
        v0 = 0;
        v1.runningAnimator = v0; // android.animation.ValueAnimator
        return;
    }

    public void method_41221() {
        v5 = this;
        v6 = v11;
        v0 = 0;
        v1 = v5.tuples; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_004a;
        v3 = v5.tuples; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v2);
        v3 = result;
        v3 = (com.google.android.material.internal.StateListAnimator$Tuple) v0;
        v4 = v3.specs; // int[]
        // static: android.util.StateSet.stateSetMatches -> boolean
        result = android.util.StateSet.stateSetMatches(v4, v6);
        v4 = result;
        if (v4 == null) goto L_0042;
        v0 = v3;
        goto L_004a;
        v2 = v2 + 1;
        goto L_0018;
        v2 = v5.lastMatch; // com.google.android.material.internal.StateListAnimator$Tuple
        if (v0 != v2) goto L_0054;
        return;
        if (v2 == null) goto L_005e;
        com.google.android.material.internal.StateListAnimator.cancel(v5);
        v5.lastMatch = v0; // com.google.android.material.internal.StateListAnimator$Tuple
        if (v0 == null) goto L_006c;
        com.google.android.material.internal.StateListAnimator.start(v5, v0);
        return;
    }

}
