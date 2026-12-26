package com.google.android.material.transformation;

// Decompiled from: Lcom/google/android/material/transformation/ExpandableTransformationBehavior;
public abstract class ExpandableTransformationBehavior extends com.google.android.material.transformation.ExpandableBehavior {


    // --- Instance Fields ---
    private android.animation.AnimatorSet currentAnimation;

    public void ExpandableTransformationBehavior() {
        v0 = this;
        v0 = /* new com.google.android.material.transformation.ExpandableBehavior(); */ com.google.android.material.transformation.ExpandableBehavior.<init>(v0);
        return;
    }

    public void ExpandableTransformationBehavior(android.content.Context p0, android.util.AttributeSet p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new com.google.android.material.transformation.ExpandableBehavior(v1, v2); */ com.google.android.material.transformation.ExpandableBehavior.<init>(v0, v1, v2);
        return;
    }

    static android.animation.AnimatorSet access$002(com.google.android.material.transformation.ExpandableTransformationBehavior p0, android.animation.AnimatorSet p1) {
        v0 = p0;
        v1 = p1;
        v0.currentAnimation = v1; // android.animation.AnimatorSet
        return v1;
    }

    protected abstract void method_43095();

    protected void method_43096() {
        v4 = this;
        v5 = v13;
        v6 = v14;
        v7 = v15;
        v8 = v16;
        v0 = v4.currentAnimation; // android.animation.AnimatorSet
        v1 = 1;
        if (v0 == null) goto L_0024;
        v2 = 1;
        goto L_0026;
        v2 = 0;
        if (v2 == null) goto L_0030;
        android.animation.AnimatorSet.cancel(v0);
        // virtual: com.google.android.material.transformation.ExpandableTransformationBehavior.onCreateExpandedStateChangeAnimation -> android.animation.AnimatorSet
        result = com.google.android.material.transformation.ExpandableTransformationBehavior.onCreateExpandedStateChangeAnimation(v4, v5, v6, v7, v2);
        v0 = result;
        v4.currentAnimation = v0; // android.animation.AnimatorSet
        v3 = new com.google.android.material.transformation.ExpandableTransformationBehavior$1();
        v3 = /* new com.google.android.material.transformation.ExpandableTransformationBehavior$1(v4); */ com.google.android.material.transformation.ExpandableTransformationBehavior$1.<init>(v3, v4);
        android.animation.AnimatorSet.addListener(v0, v3);
        v0 = v4.currentAnimation; // android.animation.AnimatorSet
        android.animation.AnimatorSet.start(v0);
        if (v8 != null) goto L_0066;
        v0 = v4.currentAnimation; // android.animation.AnimatorSet
        android.animation.AnimatorSet.end(v0);
        return v1;
    }

}
