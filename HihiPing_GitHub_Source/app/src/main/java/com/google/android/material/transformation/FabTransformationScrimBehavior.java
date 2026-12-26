package com.google.android.material.transformation;

// Decompiled from: Lcom/google/android/material/transformation/FabTransformationScrimBehavior;
public class FabTransformationScrimBehavior extends com.google.android.material.transformation.ExpandableTransformationBehavior {

    // --- Static Fields ---
    public static final long COLLAPSE_DELAY;
    public static final long COLLAPSE_DURATION;
    public static final long EXPAND_DELAY;
    public static final long EXPAND_DURATION;

    // --- Instance Fields ---
    private final com.google.android.material.animation.MotionTiming collapseTiming;
    private final com.google.android.material.animation.MotionTiming expandTiming;

    public void FabTransformationScrimBehavior() {
        v5 = this;
        v5 = /* new com.google.android.material.transformation.ExpandableTransformationBehavior(); */ com.google.android.material.transformation.ExpandableTransformationBehavior.<init>(v5);
        v0 = new com.google.android.material.animation.MotionTiming();
        v1 = 75L;
        v3 = 150L;
        v0 = /* new com.google.android.material.animation.MotionTiming(v1, v2, v3, v4); */ com.google.android.material.animation.MotionTiming.<init>(v0, v1, v2, v3, v4);
        v5.expandTiming = v0; // com.google.android.material.animation.MotionTiming
        v0 = new com.google.android.material.animation.MotionTiming();
        v1 = 0L;
        v0 = /* new com.google.android.material.animation.MotionTiming(v1, v2, v3, v4); */ com.google.android.material.animation.MotionTiming.<init>(v0, v1, v2, v3, v4);
        v5.collapseTiming = v0; // com.google.android.material.animation.MotionTiming
        return;
    }

    public void FabTransformationScrimBehavior(android.content.Context p0, android.util.AttributeSet p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v5 = /* new com.google.android.material.transformation.ExpandableTransformationBehavior(v6, v7); */ com.google.android.material.transformation.ExpandableTransformationBehavior.<init>(v5, v6, v7);
        v0 = new com.google.android.material.animation.MotionTiming();
        v1 = 75L;
        v3 = 150L;
        v0 = /* new com.google.android.material.animation.MotionTiming(v1, v2, v3, v4); */ com.google.android.material.animation.MotionTiming.<init>(v0, v1, v2, v3, v4);
        v5.expandTiming = v0; // com.google.android.material.animation.MotionTiming
        v0 = new com.google.android.material.animation.MotionTiming();
        v1 = 0L;
        v0 = /* new com.google.android.material.animation.MotionTiming(v1, v2, v3, v4); */ com.google.android.material.animation.MotionTiming.<init>(v0, v1, v2, v3, v4);
        v5.collapseTiming = v0; // com.google.android.material.animation.MotionTiming
        return;
    }

    private void createScrimAnimation(android.view.View p0, boolean p1, boolean p2, java.util.List p3, java.util.List p4) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        v10 = p4;
        if (v7 == null) goto L_0024;
        v0 = v5.expandTiming; // com.google.android.material.animation.MotionTiming
        goto L_0028;
        v0 = v5.collapseTiming; // com.google.android.material.animation.MotionTiming
        v1 = 0;
        v2 = 0;
        v3 = 1;
        if (v7 == null) goto L_0058;
        if (v8 != null) goto L_003c;
        android.view.View.setAlpha(v6, v1);
        v1 = android.view.View.ALPHA; // static android.util.Property
        v3 = new float[v3];
        v4 = 1.0f; // 0x3f800000
        v0[v3] = v4;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v6, v1, v3);
        v1 = result;
        goto L_006c;
        v4 = android.view.View.ALPHA; // static android.util.Property
        v3 = new float[v3];
        v0[v3] = v1;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v6, v4, v3);
        v1 = result;
        com.google.android.material.animation.MotionTiming.apply(v0, v1);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v9, v1);
        return;
    }

    public void method_43185() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = (v4 instanceof com.google.android.material.floatingactionbutton.FloatingActionButton) ? 1 : 0;
        return v0;
    }

    protected void method_43186() {
        v7 = this;
        v8 = v16;
        v9 = v17;
        v10 = v18;
        v11 = v19;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v6 = new java.util.ArrayList();
        v6 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v6);
        v1 = v7;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v5 = v0;
        com.google.android.material.transformation.FabTransformationScrimBehavior.createScrimAnimation(v1, v2, v3, v4, v5, v6);
        v1 = new android.animation.AnimatorSet();
        v1 = /* new android.animation.AnimatorSet(); */ android.animation.AnimatorSet.<init>(v1);
        com.google.android.material.animation.AnimatorSetCompat.playTogether(v1, v0);
        v2 = new com.google.android.material.transformation.FabTransformationScrimBehavior$1();
        v2 = /* new com.google.android.material.transformation.FabTransformationScrimBehavior$1(v7, v10, v9); */ com.google.android.material.transformation.FabTransformationScrimBehavior$1.<init>(v2, v7, v10, v9);
        android.animation.AnimatorSet.addListener(v1, v2);
        return v1;
    }

    public void method_43187() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        // super: com.google.android.material.transformation.ExpandableTransformationBehavior.onTouchEvent -> boolean
        result = com.google.android.material.transformation.ExpandableTransformationBehavior.onTouchEvent(v1, v2, v3, v4);
        v0 = result;
        return v0;
    }

}
