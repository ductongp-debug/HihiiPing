package androidx.transition;

// Decompiled from: Landroidx/transition/TranslationAnimationCreator;
 class TranslationAnimationCreator {


    private void TranslationAnimationCreator() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    static android.animation.Animator createAnimation(android.view.View p0, androidx.transition.TransitionValues p1, int p2, int p3, float p4, float p5, float p6, float p7, android.animation.TimeInterpolator p8) {
        v17 = p0;
        v18 = p1;
        v19 = p2;
        v20 = p3;
        v21 = p4;
        v22 = p5;
        v23 = p6;
        v24 = p7;
        v25 = p8;
        v7 = v17;
        v8 = v18;
        result = android.view.View.getTranslationX(v17); // float
        v9 = result;
        result = android.view.View.getTranslationY(v17); // float
        v10 = result;
        v0 = v8.view; // android.view.View
        v1 = androidx.transition.R$id.transition_position; // static int
        // virtual: android.view.View.getTag -> java.lang.Object
        result = android.view.View.getTag(v0, v1);
        v0 = result;
        v0 = (int[]) v0;
        v11 = v0;
        v11 = (int[]) v0;
        v0 = 1;
        v1 = 0;
        if (v11 == null) goto L_007c;
        v2 = v0[v11];
        v2 = v2 - v19;
        v2 = (float) v2;
        v2 += v9;
        v3 = v0[v11];
        v3 = v3 - v20;
        v3 = (float) v3;
        v3 += v10;
        v12 = v2;
        v13 = v3;
        goto L_0084;
        v12 = v21;
        v13 = v22;
        v2 = v12 - v9;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v2);
        v2 = result;
        v14 = v19 + v2;
        v2 = v13 - v10;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v2);
        v2 = result;
        v15 = v20 + v2;
        android.view.View.setTranslationX(v7, v12);
        android.view.View.setTranslationY(v7, v13);
        v2 = cmpl-float(v12, v23);
        if (v2 != null) goto L_00c4;
        v2 = cmpl-float(v13, v24);
        if (v2 != null) goto L_00c4;
        v0 = 0;
        return v0;
        v2 = 2;
        v3 = new android.animation.PropertyValuesHolder[v2];
        v4 = android.view.View.TRANSLATION_X; // static android.util.Property
        v5 = new float[v2];
        v0[v5] = v12;
        v1[v5] = v7;
        // static: android.animation.PropertyValuesHolder.ofFloat -> android.animation.PropertyValuesHolder
        result = android.animation.PropertyValuesHolder.ofFloat(v4, v5);
        v4 = result;
        v0[v3] = v4;
        v4 = android.view.View.TRANSLATION_Y; // static android.util.Property
        v2 = new float[v2];
        v0[v2] = v13;
        v1[v2] = v8;
        // static: android.animation.PropertyValuesHolder.ofFloat -> android.animation.PropertyValuesHolder
        result = android.animation.PropertyValuesHolder.ofFloat(v4, v2);
        v1 = result;
        v0[v3] = v1;
        // static: android.animation.ObjectAnimator.ofPropertyValuesHolder -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofPropertyValuesHolder(v7, v3);
        v6 = result;
        v16 = new androidx.transition.TranslationAnimationCreator$TransitionPositionListener();
        v2 = v8.view; // android.view.View
        v0 = v16;
        v1 = v17;
        v3 = v14;
        v4 = v15;
        v5 = v9;
        v7 = v6;
        v6 = v10;
        androidx.transition.TranslationAnimationCreator$TransitionPositionListener.<init>(v0, v1, v2, v3, v4, v5, v6);
        android.animation.ObjectAnimator.addListener(v7, v0);
        androidx.transition.AnimatorUtils.addPauseListener(v7, v0);
        v1 = v25;
        android.animation.ObjectAnimator.setInterpolator(v7, v1);
        return v7;
    }

}
