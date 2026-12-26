package com.google.android.material.transformation;

// Decompiled from: Lcom/google/android/material/transformation/FabTransformationBehavior;
public abstract class FabTransformationBehavior extends com.google.android.material.transformation.ExpandableTransformationBehavior {


    // --- Instance Fields ---
    private final int[] tmpArray;
    private final android.graphics.Rect tmpRect;
    private final android.graphics.RectF tmpRectF1;
    private final android.graphics.RectF tmpRectF2;

    public void FabTransformationBehavior() {
        v1 = this;
        v1 = /* new com.google.android.material.transformation.ExpandableTransformationBehavior(); */ com.google.android.material.transformation.ExpandableTransformationBehavior.<init>(v1);
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v1.tmpRect = v0; // android.graphics.Rect
        v0 = new android.graphics.RectF();
        v0 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v0);
        v1.tmpRectF1 = v0; // android.graphics.RectF
        v0 = new android.graphics.RectF();
        v0 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v0);
        v1.tmpRectF2 = v0; // android.graphics.RectF
        v0 = 2;
        v0 = new int[v0];
        v1.tmpArray = v0; // int[]
        return;
    }

    public void FabTransformationBehavior(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new com.google.android.material.transformation.ExpandableTransformationBehavior(v2, v3); */ com.google.android.material.transformation.ExpandableTransformationBehavior.<init>(v1, v2, v3);
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v1.tmpRect = v0; // android.graphics.Rect
        v0 = new android.graphics.RectF();
        v0 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v0);
        v1.tmpRectF1 = v0; // android.graphics.RectF
        v0 = new android.graphics.RectF();
        v0 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v0);
        v1.tmpRectF2 = v0; // android.graphics.RectF
        v0 = 2;
        v0 = new int[v0];
        v1.tmpArray = v0; // int[]
        return;
    }

    private android.view.ViewGroup calculateChildContentContainer(android.view.View p0) {
        v3 = this;
        v4 = p0;
        v0 = com.google.android.material.R$id.mtrl_child_content_container; // static int
        // virtual: android.view.View.findViewById -> android.view.View
        result = android.view.View.findViewById(v4, v0);
        v0 = result;
        if (v0 == null) goto L_0022;
        // direct: com.google.android.material.transformation.FabTransformationBehavior.toViewGroupOrNull -> android.view.ViewGroup
        result = com.google.android.material.transformation.FabTransformationBehavior.toViewGroupOrNull(v3, v0);
        v1 = result;
        return v1;
        v1 = (v4 instanceof com.google.android.material.transformation.TransformationChildLayout) ? 1 : 0;
        if (v1 != null) goto L_0040;
        v1 = (v4 instanceof com.google.android.material.transformation.TransformationChildCard) ? 1 : 0;
        if (v1 == null) goto L_0036;
        goto L_0040;
        // direct: com.google.android.material.transformation.FabTransformationBehavior.toViewGroupOrNull -> android.view.ViewGroup
        result = com.google.android.material.transformation.FabTransformationBehavior.toViewGroupOrNull(v3, v4);
        v1 = result;
        return v1;
        v1 = v4;
        v1 = (android.view.ViewGroup) v0;
        v2 = 0;
        // virtual: android.view.ViewGroup.getChildAt -> android.view.View
        result = android.view.ViewGroup.getChildAt(v1, v2);
        v0 = result;
        // direct: com.google.android.material.transformation.FabTransformationBehavior.toViewGroupOrNull -> android.view.ViewGroup
        result = com.google.android.material.transformation.FabTransformationBehavior.toViewGroupOrNull(v3, v0);
        v1 = result;
        return v1;
    }

    private void calculateChildVisibleBoundsAtEndOfExpansion(android.view.View p0, com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec p1, com.google.android.material.animation.MotionTiming p2, com.google.android.material.animation.MotionTiming p3, float p4, float p5, float p6, float p7, android.graphics.RectF p8) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        v10 = p4;
        v11 = p5;
        v12 = p6;
        v13 = p7;
        v14 = p8;
        // direct: com.google.android.material.transformation.FabTransformationBehavior.calculateValueOfAnimationAtEndOfExpansion -> float
        result = com.google.android.material.transformation.FabTransformationBehavior.calculateValueOfAnimationAtEndOfExpansion(v5, v7, v8, v10, v12);
        v0 = result;
        // direct: com.google.android.material.transformation.FabTransformationBehavior.calculateValueOfAnimationAtEndOfExpansion -> float
        result = com.google.android.material.transformation.FabTransformationBehavior.calculateValueOfAnimationAtEndOfExpansion(v5, v7, v9, v11, v13);
        v1 = result;
        v2 = v5.tmpRect; // android.graphics.Rect
        android.view.View.getWindowVisibleDisplayFrame(v6, v2);
        v3 = v5.tmpRectF1; // android.graphics.RectF
        android.graphics.RectF.set(v3, v2);
        v4 = v5.tmpRectF2; // android.graphics.RectF
        com.google.android.material.transformation.FabTransformationBehavior.calculateWindowBounds(v5, v6, v4);
        android.graphics.RectF.offset(v4, v0, v1);
        // virtual: android.graphics.RectF.intersect -> boolean
        result = android.graphics.RectF.intersect(v4, v3);
        android.graphics.RectF.set(v14, v4);
        return;
    }

    private float calculateRevealCenterX(android.view.View p0, android.view.View p1, com.google.android.material.animation.Positioning p2) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v0 = v5.tmpRectF1; // android.graphics.RectF
        v1 = v5.tmpRectF2; // android.graphics.RectF
        com.google.android.material.transformation.FabTransformationBehavior.calculateWindowBounds(v5, v6, v0);
        com.google.android.material.transformation.FabTransformationBehavior.calculateWindowBounds(v5, v7, v1);
        // direct: com.google.android.material.transformation.FabTransformationBehavior.calculateTranslationX -> float
        result = com.google.android.material.transformation.FabTransformationBehavior.calculateTranslationX(v5, v6, v7, v8);
        v2 = result;
        v3 = -v2;
        v4 = 0;
        android.graphics.RectF.offset(v1, v3, v4);
        // virtual: android.graphics.RectF.centerX -> float
        result = android.graphics.RectF.centerX(v0);
        v3 = result;
        v4 = v1.left; // float
        v3 -= v4;
        return v3;
    }

    private float calculateRevealCenterY(android.view.View p0, android.view.View p1, com.google.android.material.animation.Positioning p2) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v0 = v5.tmpRectF1; // android.graphics.RectF
        v1 = v5.tmpRectF2; // android.graphics.RectF
        com.google.android.material.transformation.FabTransformationBehavior.calculateWindowBounds(v5, v6, v0);
        com.google.android.material.transformation.FabTransformationBehavior.calculateWindowBounds(v5, v7, v1);
        // direct: com.google.android.material.transformation.FabTransformationBehavior.calculateTranslationY -> float
        result = com.google.android.material.transformation.FabTransformationBehavior.calculateTranslationY(v5, v6, v7, v8);
        v2 = result;
        v3 = -v2;
        v4 = 0;
        android.graphics.RectF.offset(v1, v4, v3);
        // virtual: android.graphics.RectF.centerY -> float
        result = android.graphics.RectF.centerY(v0);
        v3 = result;
        v4 = v1.top; // float
        v3 -= v4;
        return v3;
    }

    private float calculateTranslationX(android.view.View p0, android.view.View p1, com.google.android.material.animation.Positioning p2) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v0 = v5.tmpRectF1; // android.graphics.RectF
        v1 = v5.tmpRectF2; // android.graphics.RectF
        com.google.android.material.transformation.FabTransformationBehavior.calculateWindowBounds(v5, v6, v0);
        com.google.android.material.transformation.FabTransformationBehavior.calculateWindowBounds(v5, v7, v1);
        v2 = 0;
        v3 = v8.gravity; // int
        v3 = v3 & 7;
        switch (v3) { /* packed/sparse-switch */ }
        goto L_006e;
        v3 = v1.right; // float
        v4 = v0.right; // float
        v2 = v3 - v4;
        goto L_006e;
        v3 = v1.left; // float
        v4 = v0.left; // float
        v2 = v3 - v4;
        goto L_006e;
        // virtual: android.graphics.RectF.centerX -> float
        result = android.graphics.RectF.centerX(v1);
        v3 = result;
        // virtual: android.graphics.RectF.centerX -> float
        result = android.graphics.RectF.centerX(v0);
        v4 = result;
        v2 = v3 - v4;
        v3 = v8.xAdjustment; // float
        v2 += v3;
        return v2;
        v0 = v0;
        v0 = 0.0f; // 0x00000000
        v0 = p0;
        v0 = v5;
    }

    private float calculateTranslationY(android.view.View p0, android.view.View p1, com.google.android.material.animation.Positioning p2) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v0 = v5.tmpRectF1; // android.graphics.RectF
        v1 = v5.tmpRectF2; // android.graphics.RectF
        com.google.android.material.transformation.FabTransformationBehavior.calculateWindowBounds(v5, v6, v0);
        com.google.android.material.transformation.FabTransformationBehavior.calculateWindowBounds(v5, v7, v1);
        v2 = 0;
        v3 = v8.gravity; // int
        v3 = v3 & 112;
        switch (v3) { /* packed/sparse-switch */ }
        goto L_006e;
        v3 = v1.bottom; // float
        v4 = v0.bottom; // float
        v2 = v3 - v4;
        goto L_006e;
        v3 = v1.top; // float
        v4 = v0.top; // float
        v2 = v3 - v4;
        goto L_006e;
        // virtual: android.graphics.RectF.centerY -> float
        result = android.graphics.RectF.centerY(v1);
        v3 = result;
        // virtual: android.graphics.RectF.centerY -> float
        result = android.graphics.RectF.centerY(v0);
        v4 = result;
        v2 = v3 - v4;
        v3 = v8.yAdjustment; // float
        v2 += v3;
        return v2;
        v16 = v0;
        v0 = cmpg-double(v0, v0);
        v0[v0] = v0;
        v0 = 0.0f; // 0x00000000
        v0 = exception;
        v0 = v0;
    }

    private float calculateValueOfAnimationAtEndOfExpansion(com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec p0, com.google.android.material.animation.MotionTiming p1, float p2, float p3) {
        v9 = this;
        v10 = p0;
        v11 = p1;
        v12 = p2;
        v13 = p3;
        // virtual: com.google.android.material.animation.MotionTiming.getDelay -> long
        result = com.google.android.material.animation.MotionTiming.getDelay(v11);
        v0 = result;
        // virtual: com.google.android.material.animation.MotionTiming.getDuration -> long
        result = com.google.android.material.animation.MotionTiming.getDuration(v11);
        v2 = result;
        v4 = v10.timings; // com.google.android.material.animation.MotionSpec
        v5 = "expansion";
        // virtual: com.google.android.material.animation.MotionSpec.getTiming -> com.google.android.material.animation.MotionTiming
        result = com.google.android.material.animation.MotionSpec.getTiming(v4, v5);
        v4 = result;
        // virtual: com.google.android.material.animation.MotionTiming.getDelay -> long
        result = com.google.android.material.animation.MotionTiming.getDelay(v4);
        v5 = result;
        // virtual: com.google.android.material.animation.MotionTiming.getDuration -> long
        result = com.google.android.material.animation.MotionTiming.getDuration(v4);
        v7 = result;
        v5 += v7;
        v7 = 17L;
        v5 += v7;
        v7 = v5 - v0;
        v7 = (float) v7;
        v8 = (float) v2;
        v7 /= v8;
        // virtual: com.google.android.material.animation.MotionTiming.getInterpolator -> android.animation.TimeInterpolator
        result = com.google.android.material.animation.MotionTiming.getInterpolator(v11);
        v8 = result;
        // interface: android.animation.TimeInterpolator.getInterpolation -> float
        result = android.animation.TimeInterpolator.getInterpolation(v8, v7);
        v7 = result;
        // static: com.google.android.material.animation.AnimationUtils.lerp -> float
        result = com.google.android.material.animation.AnimationUtils.lerp(v12, v13, v7);
        v8 = result;
        return v8;
    }

    private void calculateWindowBounds(android.view.View p0, android.graphics.RectF p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v0 = v6;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v5);
        v1 = result;
        v1 = (float) v1;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v5);
        v2 = result;
        v2 = (float) v2;
        v3 = 0;
        android.graphics.RectF.set(v0, v3, v3, v1, v2);
        v1 = v4.tmpArray; // int[]
        android.view.View.getLocationInWindow(v5, v1);
        v2 = 0;
        v2 = v0[v1];
        v2 = (float) v2;
        v3 = 1;
        v3 = v0[v1];
        v3 = (float) v3;
        android.graphics.RectF.offsetTo(v0, v2, v3);
        // virtual: android.view.View.getTranslationX -> float
        result = android.view.View.getTranslationX(v5);
        v2 = result;
        v2 = -v2;
        v2 = (int) v2;
        v2 = (float) v2;
        // virtual: android.view.View.getTranslationY -> float
        result = android.view.View.getTranslationY(v5);
        v3 = result;
        v3 = -v3;
        v3 = (int) v3;
        v3 = (float) v3;
        android.graphics.RectF.offset(v0, v2, v3);
        return;
    }

    private void createChildrenFadeAnimation(android.view.View p0, android.view.View p1, boolean p2, boolean p3, com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec p4, java.util.List p5, java.util.List p6) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        v10 = p4;
        v11 = p5;
        v12 = p6;
        v0 = (v7 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v0 != null) goto L_002a;
        return;
        v0 = (v7 instanceof com.google.android.material.circularreveal.CircularRevealWidget) ? 1 : 0;
        if (v0 == null) goto L_003c;
        v0 = com.google.android.material.circularreveal.CircularRevealHelper.STRATEGY; // static int
        if (v0 != null) goto L_003c;
        return;
        // direct: com.google.android.material.transformation.FabTransformationBehavior.calculateChildContentContainer -> android.view.ViewGroup
        result = com.google.android.material.transformation.FabTransformationBehavior.calculateChildContentContainer(v5, v7);
        v0 = result;
        if (v0 != null) goto L_004a;
        return;
        v1 = 0;
        v2 = 0;
        v3 = 1;
        if (v8 == null) goto L_0086;
        if (v9 != null) goto L_006a;
        v4 = com.google.android.material.animation.ChildrenAlphaProperty.CHILDREN_ALPHA; // static android.util.Property
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v1);
        v1 = result;
        android.util.Property.set(v4, v0, v1);
        v1 = com.google.android.material.animation.ChildrenAlphaProperty.CHILDREN_ALPHA; // static android.util.Property
        v3 = new float[v3];
        v4 = 1.0f; // 0x3f800000
        v0[v3] = v4;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v0, v1, v3);
        v1 = result;
        goto L_009a;
        v4 = com.google.android.material.animation.ChildrenAlphaProperty.CHILDREN_ALPHA; // static android.util.Property
        v3 = new float[v3];
        v0[v3] = v1;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v0, v4, v3);
        v1 = result;
        v2 = v10.timings; // com.google.android.material.animation.MotionSpec
        v3 = "contentFade";
        // virtual: com.google.android.material.animation.MotionSpec.getTiming -> com.google.android.material.animation.MotionTiming
        result = com.google.android.material.animation.MotionSpec.getTiming(v2, v3);
        v2 = result;
        com.google.android.material.animation.MotionTiming.apply(v2, v1);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v11, v1);
        return;
    }

    private void createColorAnimation(android.view.View p0, android.view.View p1, boolean p2, boolean p3, com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec p4, java.util.List p5, java.util.List p6) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v11 = p4;
        v12 = p5;
        v13 = p6;
        v0 = (v8 instanceof com.google.android.material.circularreveal.CircularRevealWidget) ? 1 : 0;
        if (v0 != null) goto L_002a;
        return;
        v0 = v8;
        v0 = (com.google.android.material.circularreveal.CircularRevealWidget) v0;
        // direct: com.google.android.material.transformation.FabTransformationBehavior.getBackgroundTint -> int
        result = com.google.android.material.transformation.FabTransformationBehavior.getBackgroundTint(v6, v7);
        v1 = result;
        v2 = 16777215;
        v2 &= v1;
        v3 = 0;
        v4 = 1;
        if (v9 == null) goto L_006a;
        if (v10 != null) goto L_0052;
        com.google.android.material.circularreveal.CircularRevealWidget.setCircularRevealScrimColor(v0, v1);
        v5 = com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealScrimColorProperty.CIRCULAR_REVEAL_SCRIM_COLOR; // static android.util.Property
        v4 = new int[v4];
        v0[v4] = v2;
        // static: android.animation.ObjectAnimator.ofInt -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofInt(v0, v5, v4);
        v3 = result;
        goto L_007e;
        v5 = com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealScrimColorProperty.CIRCULAR_REVEAL_SCRIM_COLOR; // static android.util.Property
        v4 = new int[v4];
        v0[v4] = v1;
        // static: android.animation.ObjectAnimator.ofInt -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofInt(v0, v5, v4);
        v3 = result;
        // static: com.google.android.material.animation.ArgbEvaluatorCompat.getInstance -> com.google.android.material.animation.ArgbEvaluatorCompat
        result = com.google.android.material.animation.ArgbEvaluatorCompat.getInstance();
        v4 = result;
        android.animation.ObjectAnimator.setEvaluator(v3, v4);
        v4 = v11.timings; // com.google.android.material.animation.MotionSpec
        v5 = "color";
        // virtual: com.google.android.material.animation.MotionSpec.getTiming -> com.google.android.material.animation.MotionTiming
        result = com.google.android.material.animation.MotionSpec.getTiming(v4, v5);
        v4 = result;
        com.google.android.material.animation.MotionTiming.apply(v4, v3);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v12, v3);
        return;
    }

    private void createElevationAnimation(android.view.View p0, android.view.View p1, boolean p2, boolean p3, com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec p4, java.util.List p5, java.util.List p6) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        v10 = p4;
        v11 = p5;
        v12 = p6;
        // static: androidx.core.view.ViewCompat.getElevation -> float
        result = androidx.core.view.ViewCompat.getElevation(v7);
        v0 = result;
        // static: androidx.core.view.ViewCompat.getElevation -> float
        result = androidx.core.view.ViewCompat.getElevation(v6);
        v1 = result;
        v0 -= v1;
        v1 = 0;
        v2 = 1;
        if (v8 == null) goto L_0060;
        if (v9 != null) goto L_0046;
        v3 = -v0;
        android.view.View.setTranslationZ(v7, v3);
        v3 = android.view.View.TRANSLATION_Z; // static android.util.Property
        v2 = new float[v2];
        v4 = 0;
        v0[v2] = v4;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v7, v3, v2);
        v1 = result;
        goto L_0076;
        v3 = android.view.View.TRANSLATION_Z; // static android.util.Property
        v2 = new float[v2];
        v4 = -v0;
        v0[v2] = v4;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v7, v3, v2);
        v1 = result;
        v2 = v10.timings; // com.google.android.material.animation.MotionSpec
        v3 = "elevation";
        // virtual: com.google.android.material.animation.MotionSpec.getTiming -> com.google.android.material.animation.MotionTiming
        result = com.google.android.material.animation.MotionSpec.getTiming(v2, v3);
        v2 = result;
        com.google.android.material.animation.MotionTiming.apply(v2, v1);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v11, v1);
        return;
    }

    private void createExpansionAnimation(android.view.View p0, android.view.View p1, boolean p2, boolean p3, com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec p4, float p5, float p6, java.util.List p7, java.util.List p8) {
        v24 = this;
        v25 = p0;
        v26 = p1;
        v27 = p2;
        v28 = p3;
        v29 = p4;
        v30 = p5;
        v31 = p6;
        v32 = p7;
        v33 = p8;
        v12 = v24;
        v13 = v25;
        v14 = v26;
        v15 = v29;
        v0 = (v14 instanceof com.google.android.material.circularreveal.CircularRevealWidget) ? 1 : 0;
        if (v0 != null) goto L_0042;
        return;
        v11 = v14;
        v11 = (com.google.android.material.circularreveal.CircularRevealWidget) v0;
        v0 = v15.positioning; // com.google.android.material.animation.Positioning
        // direct: com.google.android.material.transformation.FabTransformationBehavior.calculateRevealCenterX -> float
        result = com.google.android.material.transformation.FabTransformationBehavior.calculateRevealCenterX(v12, v13, v14, v0);
        v10 = result;
        v0 = v15.positioning; // com.google.android.material.animation.Positioning
        // direct: com.google.android.material.transformation.FabTransformationBehavior.calculateRevealCenterY -> float
        result = com.google.android.material.transformation.FabTransformationBehavior.calculateRevealCenterY(v12, v13, v14, v0);
        v9 = result;
        v0 = v13;
        v0 = (com.google.android.material.floatingactionbutton.FloatingActionButton) v0;
        v1 = v12.tmpRect; // android.graphics.Rect
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getContentRect -> boolean
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getContentRect(v0, v1);
        v0 = v12.tmpRect; // android.graphics.Rect
        // virtual: android.graphics.Rect.width -> int
        result = android.graphics.Rect.width(v0);
        v0 = result;
        v0 = (float) v0;
        v1 = 2.0f; // 0x40000000
        v8 = v0 / v1;
        v0 = v15.timings; // com.google.android.material.animation.MotionSpec
        v1 = "expansion";
        // virtual: com.google.android.material.animation.MotionSpec.getTiming -> com.google.android.material.animation.MotionTiming
        result = com.google.android.material.animation.MotionSpec.getTiming(v0, v1);
        v7 = result;
        if (v27 == null) goto L_0156;
        if (v28 != null) goto L_00b0;
        v0 = new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo();
        v0 = /* new com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo(v10, v9, v8); */ com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo.<init>(v0, v10, v9, v8);
        com.google.android.material.circularreveal.CircularRevealWidget.setRevealInfo(v11, v0);
        if (v28 == null) goto L_00c6;
        // interface: com.google.android.material.circularreveal.CircularRevealWidget.getRevealInfo -> com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        result = com.google.android.material.circularreveal.CircularRevealWidget.getRevealInfo(v11);
        v0 = result;
        v0 = v0.radius; // float
        v6 = v0;
        goto L_00c8;
        v6 = v8;
        v18 = 0;
        v19 = 0;
        v16 = v10;
        v17 = v9;
        v20 = v30;
        v21 = v31;
        result = com.google.android.material.math.MathUtils.distanceToFurthestCorner(v16, v17, v18, v19, v20, v21); // float
        v5 = result;
        // static: com.google.android.material.circularreveal.CircularRevealCompat.createCircularReveal -> android.animation.Animator
        result = com.google.android.material.circularreveal.CircularRevealCompat.createCircularReveal(v11, v10, v9, v5);
        v4 = result;
        v0 = new com.google.android.material.transformation.FabTransformationBehavior$4();
        v0 = /* new com.google.android.material.transformation.FabTransformationBehavior$4(v12, v11); */ com.google.android.material.transformation.FabTransformationBehavior$4.<init>(v0, v12, v11);
        android.animation.Animator.addListener(v4, v0);
        // virtual: com.google.android.material.animation.MotionTiming.getDelay -> long
        result = com.google.android.material.animation.MotionTiming.getDelay(v7);
        v2 = result;
        v1 = (int) v10;
        v0 = (int) v9;
        v16 = v0;
        v0 = v24;
        v17 = v1;
        v1 = v26;
        v18 = v4;
        v4 = v17;
        v17 = v5;
        v5 = v16;
        v16 = v7;
        v7 = v32;
        com.google.android.material.transformation.FabTransformationBehavior.createPreFillRadialExpansion(v0, v1, v2, v3, v4, v5, v6, v7);
        v22 = v8;
        v21 = v9;
        v20 = v10;
        v23 = v11;
        v4 = v18;
        goto L_01f8;
        v16 = v7;
        // interface: com.google.android.material.circularreveal.CircularRevealWidget.getRevealInfo -> com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo
        result = com.google.android.material.circularreveal.CircularRevealWidget.getRevealInfo(v11);
        v0 = result;
        v7 = v0.radius; // float
        v6 = v8;
        // static: com.google.android.material.circularreveal.CircularRevealCompat.createCircularReveal -> android.animation.Animator
        result = com.google.android.material.circularreveal.CircularRevealCompat.createCircularReveal(v11, v10, v9, v6);
        v17 = result;
        result = com.google.android.material.animation.MotionTiming.getDelay(v16); // long
        v2 = result;
        v4 = (int) v10;
        v5 = (int) v9;
        v0 = v24;
        v1 = v26;
        v18 = v6;
        v6 = v7;
        v19 = v7;
        v7 = v32;
        com.google.android.material.transformation.FabTransformationBehavior.createPreFillRadialExpansion(v0, v1, v2, v3, v4, v5, v6, v7);
        result = com.google.android.material.animation.MotionTiming.getDelay(v16); // long
        v2 = result;
        result = com.google.android.material.animation.MotionTiming.getDuration(v16); // long
        v4 = result;
        v0 = v15.timings; // com.google.android.material.animation.MotionSpec
        // virtual: com.google.android.material.animation.MotionSpec.getTotalDuration -> long
        result = com.google.android.material.animation.MotionSpec.getTotalDuration(v0);
        v6 = result;
        v1 = (int) v10;
        v0 = (int) v9;
        v20 = v0;
        v0 = v24;
        v21 = v1;
        v1 = v26;
        v22 = v8;
        v8 = v21;
        v21 = v9;
        v9 = v20;
        v20 = v10;
        v10 = v18;
        v23 = v11;
        v11 = v32;
        com.google.android.material.transformation.FabTransformationBehavior.createPostFillRadialExpansion(v0, v1, v2, v3, v4, v5, v6, v7, v8, v9, v10, v11);
        v4 = v17;
        v0 = v16;
        com.google.android.material.animation.MotionTiming.apply(v0, v4);
        v1 = v32;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v1, v4);
        result = com.google.android.material.circularreveal.CircularRevealCompat.createCircularRevealListener(v23); // android.animation.Animator$AnimatorListener
        v2 = result;
        v3 = v33;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v3, v2);
        return;
    }

    private void createIconFadeAnimation(android.view.View p0, android.view.View p1, boolean p2, boolean p3, com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec p4, java.util.List p5, java.util.List p6) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        v12 = p4;
        v13 = p5;
        v14 = p6;
        v0 = (v9 instanceof com.google.android.material.circularreveal.CircularRevealWidget) ? 1 : 0;
        if (v0 == null) goto L_00d6;
        v0 = (v8 instanceof android.widget.ImageView) ? 1 : 0;
        if (v0 != null) goto L_0034;
        goto L_00d6;
        v0 = v9;
        v0 = (com.google.android.material.circularreveal.CircularRevealWidget) v0;
        v1 = v8;
        v1 = (android.widget.ImageView) v0;
        // virtual: android.widget.ImageView.getDrawable -> android.graphics.drawable.Drawable
        result = android.widget.ImageView.getDrawable(v1);
        v2 = result;
        if (v2 != null) goto L_004e;
        return;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v2);
        v3 = 255;
        v4 = 1;
        v5 = 0;
        if (v10 == null) goto L_0082;
        if (v11 != null) goto L_006a;
        android.graphics.drawable.Drawable.setAlpha(v2, v3);
        v3 = com.google.android.material.animation.DrawableAlphaProperty.DRAWABLE_ALPHA_COMPAT; // static android.util.Property
        v4 = new int[v4];
        v0[v4] = v5;
        // static: android.animation.ObjectAnimator.ofInt -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofInt(v2, v3, v4);
        v3 = result;
        goto L_0096;
        v6 = com.google.android.material.animation.DrawableAlphaProperty.DRAWABLE_ALPHA_COMPAT; // static android.util.Property
        v4 = new int[v4];
        v0[v4] = v3;
        // static: android.animation.ObjectAnimator.ofInt -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofInt(v2, v6, v4);
        v3 = result;
        v4 = new com.google.android.material.transformation.FabTransformationBehavior$2();
        v4 = /* new com.google.android.material.transformation.FabTransformationBehavior$2(v7, v9); */ com.google.android.material.transformation.FabTransformationBehavior$2.<init>(v4, v7, v9);
        android.animation.ObjectAnimator.addUpdateListener(v3, v4);
        v4 = v12.timings; // com.google.android.material.animation.MotionSpec
        v5 = "iconFade";
        // virtual: com.google.android.material.animation.MotionSpec.getTiming -> com.google.android.material.animation.MotionTiming
        result = com.google.android.material.animation.MotionSpec.getTiming(v4, v5);
        v4 = result;
        com.google.android.material.animation.MotionTiming.apply(v4, v3);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v13, v3);
        v5 = new com.google.android.material.transformation.FabTransformationBehavior$3();
        v5 = /* new com.google.android.material.transformation.FabTransformationBehavior$3(v7, v0, v2); */ com.google.android.material.transformation.FabTransformationBehavior$3.<init>(v5, v7, v0, v2);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v14, v5);
        return;
        return;
    }

    private void createPostFillRadialExpansion(android.view.View p0, long p1, long p2, long p3, int p4, int p5, float p6, java.util.List p7) {
        v3 = this;
        v4 = p0;
        v5 = v0;
        v7 = v0;
        v9 = v0;
        v11 = p4;
        v12 = p5;
        v13 = p6;
        v14 = p7;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0064;
        v0 = v5 + v7;
        v2 = cmp-long(v0, v9);
        if (v2 >= 0) goto L_0064;
        // static: android.view.ViewAnimationUtils.createCircularReveal -> android.animation.Animator
        result = android.view.ViewAnimationUtils.createCircularReveal(v4, v11, v12, v13, v13);
        v0 = result;
        v1 = v5 + v7;
        android.animation.Animator.setStartDelay(v0, v1, v2);
        v1 = v5 + v7;
        v1 = v9 - v1;
        // virtual: android.animation.Animator.setDuration -> android.animation.Animator
        result = android.animation.Animator.setDuration(v0, v1, v2);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v14, v0);
        return;
    }

    private void createPreFillRadialExpansion(android.view.View p0, long p1, int p2, int p3, float p4, java.util.List p5) {
        v3 = this;
        v4 = p0;
        v5 = v0;
        v7 = p2;
        v8 = p3;
        v9 = p4;
        v10 = p5;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0050;
        v0 = 0L;
        v2 = cmp-long(v5, v0);
        if (v2 <= 0) goto L_0050;
        // static: android.view.ViewAnimationUtils.createCircularReveal -> android.animation.Animator
        result = android.view.ViewAnimationUtils.createCircularReveal(v4, v7, v8, v9, v9);
        v2 = result;
        android.animation.Animator.setStartDelay(v2, v0, v1);
        // virtual: android.animation.Animator.setDuration -> android.animation.Animator
        result = android.animation.Animator.setDuration(v2, v5, v6);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v10, v2);
        return;
    }

    private void createTranslationAnimation(android.view.View p0, android.view.View p1, boolean p2, boolean p3, com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec p4, java.util.List p5, java.util.List p6, android.graphics.RectF p7) {
        v21 = this;
        v22 = p0;
        v23 = p1;
        v24 = p2;
        v25 = p3;
        v26 = p4;
        v27 = p5;
        v28 = p6;
        v29 = p7;
        v10 = v21;
        v11 = v22;
        v12 = v23;
        v13 = v26;
        v14 = v27;
        v0 = v13.positioning; // com.google.android.material.animation.Positioning
        // direct: com.google.android.material.transformation.FabTransformationBehavior.calculateTranslationX -> float
        result = com.google.android.material.transformation.FabTransformationBehavior.calculateTranslationX(v10, v11, v12, v0);
        v15 = result;
        v0 = v13.positioning; // com.google.android.material.animation.Positioning
        // direct: com.google.android.material.transformation.FabTransformationBehavior.calculateTranslationY -> float
        result = com.google.android.material.transformation.FabTransformationBehavior.calculateTranslationY(v10, v11, v12, v0);
        v9 = result;
        v0 = 0;
        v1 = cmpl-float(v15, v0);
        if (v1 == null) goto L_00d6;
        v1 = cmpl-float(v9, v0);
        if (v1 != null) goto L_0066;
        goto L_00d6;
        if (v24 == null) goto L_0072;
        v1 = cmpg-float(v9, v0);
        if (v1 < 0) goto L_007e;
        if (v24 != null) goto L_00aa;
        v1 = cmpl-float(v9, v0);
        if (v1 <= 0) goto L_00aa;
        v1 = v13.timings; // com.google.android.material.animation.MotionSpec
        v2 = "translationXCurveUpwards";
        // virtual: com.google.android.material.animation.MotionSpec.getTiming -> com.google.android.material.animation.MotionTiming
        result = com.google.android.material.animation.MotionSpec.getTiming(v1, v2);
        v1 = result;
        v2 = v13.timings; // com.google.android.material.animation.MotionSpec
        v3 = "translationYCurveUpwards";
        // virtual: com.google.android.material.animation.MotionSpec.getTiming -> com.google.android.material.animation.MotionTiming
        result = com.google.android.material.animation.MotionSpec.getTiming(v2, v3);
        v2 = result;
        v8 = v1;
        v7 = v2;
        goto L_00fe;
        v1 = v13.timings; // com.google.android.material.animation.MotionSpec
        v2 = "translationXCurveDownwards";
        // virtual: com.google.android.material.animation.MotionSpec.getTiming -> com.google.android.material.animation.MotionTiming
        result = com.google.android.material.animation.MotionSpec.getTiming(v1, v2);
        v1 = result;
        v2 = v13.timings; // com.google.android.material.animation.MotionSpec
        v3 = "translationYCurveDownwards";
        // virtual: com.google.android.material.animation.MotionSpec.getTiming -> com.google.android.material.animation.MotionTiming
        result = com.google.android.material.animation.MotionSpec.getTiming(v2, v3);
        v2 = result;
        v8 = v1;
        v7 = v2;
        goto L_00fe;
        v1 = v13.timings; // com.google.android.material.animation.MotionSpec
        v2 = "translationXLinear";
        // virtual: com.google.android.material.animation.MotionSpec.getTiming -> com.google.android.material.animation.MotionTiming
        result = com.google.android.material.animation.MotionSpec.getTiming(v1, v2);
        v1 = result;
        v2 = v13.timings; // com.google.android.material.animation.MotionSpec
        v3 = "translationYLinear";
        // virtual: com.google.android.material.animation.MotionSpec.getTiming -> com.google.android.material.animation.MotionTiming
        result = com.google.android.material.animation.MotionSpec.getTiming(v2, v3);
        v2 = result;
        v8 = v1;
        v7 = v2;
        v1 = 0;
        v2 = 1;
        if (v24 == null) goto L_0184;
        if (v25 != null) goto L_011a;
        v3 = -v15;
        android.view.View.setTranslationX(v12, v3);
        v3 = -v9;
        android.view.View.setTranslationY(v12, v3);
        v3 = android.view.View.TRANSLATION_X; // static android.util.Property
        v4 = new float[v2];
        v0[v4] = v0;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v12, v3, v4);
        v16 = result;
        v3 = android.view.View.TRANSLATION_Y; // static android.util.Property
        v2 = new float[v2];
        v0[v2] = v0;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v12, v3, v2);
        v17 = result;
        v5 = -v15;
        v6 = -v9;
        v18 = 0;
        v19 = 0;
        v0 = v21;
        v1 = v23;
        v2 = v26;
        v3 = v8;
        v4 = v7;
        v10 = v7;
        v7 = v18;
        v20 = v8;
        v8 = v19;
        v11 = v9;
        v9 = v29;
        com.google.android.material.transformation.FabTransformationBehavior.calculateChildVisibleBoundsAtEndOfExpansion(v0, v1, v2, v3, v4, v5, v6, v7, v8, v9);
        v0 = v16;
        v1 = v17;
        goto L_01c0;
        v10 = v7;
        v20 = v8;
        v11 = v9;
        v0 = android.view.View.TRANSLATION_X; // static android.util.Property
        v3 = new float[v2];
        v4 = -v15;
        v0[v3] = v4;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v12, v0, v3);
        v16 = result;
        v0 = android.view.View.TRANSLATION_Y; // static android.util.Property
        v2 = new float[v2];
        v3 = -v11;
        v0[v2] = v3;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v12, v0, v2);
        v17 = result;
        v0 = v16;
        v1 = v17;
        v2 = v20;
        com.google.android.material.animation.MotionTiming.apply(v2, v0);
        com.google.android.material.animation.MotionTiming.apply(v10, v1);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v14, v0);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v14, v1);
        return;
    }

    private int getBackgroundTint(android.view.View p0) {
        v3 = this;
        v4 = p0;
        // static: androidx.core.view.ViewCompat.getBackgroundTintList -> android.content.res.ColorStateList
        result = androidx.core.view.ViewCompat.getBackgroundTintList(v4);
        v0 = result;
        if (v0 == null) goto L_002e;
        // virtual: android.view.View.getDrawableState -> int[]
        result = android.view.View.getDrawableState(v4);
        v1 = result;
        // virtual: android.content.res.ColorStateList.getDefaultColor -> int
        result = android.content.res.ColorStateList.getDefaultColor(v0);
        v2 = result;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v0, v1, v2);
        v1 = result;
        return v1;
        v1 = 0;
        return v1;
    }

    private android.view.ViewGroup toViewGroupOrNull(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v0 = (v2 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v0 == null) goto L_0018;
        v0 = v2;
        v0 = (android.view.ViewGroup) v0;
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_43167() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v5);
        v0 = result;
        v1 = 8;
        if (v0 == v1) goto L_004e;
        v0 = (v6 instanceof com.google.android.material.floatingactionbutton.FloatingActionButton) ? 1 : 0;
        v1 = 0;
        if (v0 == null) goto L_004c;
        v0 = v6;
        v0 = (com.google.android.material.floatingactionbutton.FloatingActionButton) v0;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getExpandedComponentIdHint -> int
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getExpandedComponentIdHint(v0);
        v0 = result;
        if (v0 == null) goto L_0048;
        // virtual: android.view.View.getId -> int
        result = android.view.View.getId(v5);
        v2 = result;
        if (v0 != v2) goto L_004a;
        v1 = 1;
        return v1;
        return v1;
        v0 = new java.lang.IllegalStateException();
        v1 = "This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_43168() {
        v1 = this;
        v2 = v7;
        v0 = v2.dodgeInsetEdges; // int
        if (v0 != null) goto L_0018;
        v0 = 80;
        v2.dodgeInsetEdges = v0; // int
        return;
    }

    protected void method_43169() {
        v18 = this;
        v19 = v27;
        v20 = v28;
        v21 = v29;
        v22 = v30;
        v10 = v18;
        v11 = v21;
        result = android.view.View.getContext(v20); // android.content.Context
        v0 = result;
        // virtual: com.google.android.material.transformation.FabTransformationBehavior.onCreateMotionSpec -> com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec
        result = com.google.android.material.transformation.FabTransformationBehavior.onCreateMotionSpec(v10, v0, v11);
        v12 = result;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v13 = v0;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v14 = v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0070;
        v0 = v18;
        v1 = v19;
        v2 = v20;
        v3 = v21;
        v4 = v22;
        v5 = v12;
        v6 = v13;
        v7 = v14;
        com.google.android.material.transformation.FabTransformationBehavior.createElevationAnimation(v0, v1, v2, v3, v4, v5, v6, v7);
        v15 = v10.tmpRectF1; // android.graphics.RectF
        v0 = v18;
        v1 = v19;
        v2 = v20;
        v3 = v21;
        v4 = v22;
        v5 = v12;
        v6 = v13;
        v7 = v14;
        v8 = v15;
        com.google.android.material.transformation.FabTransformationBehavior.createTranslationAnimation(v0, v1, v2, v3, v4, v5, v6, v7, v8);
        // virtual: android.graphics.RectF.width -> float
        result = android.graphics.RectF.width(v15);
        v16 = result;
        // virtual: android.graphics.RectF.height -> float
        result = android.graphics.RectF.height(v15);
        v17 = result;
        com.google.android.material.transformation.FabTransformationBehavior.createIconFadeAnimation(v0, v1, v2, v3, v4, v5, v6, v7);
        v6 = v16;
        v7 = v17;
        v8 = v13;
        v9 = v14;
        com.google.android.material.transformation.FabTransformationBehavior.createExpansionAnimation(v0, v1, v2, v3, v4, v5, v6, v7, v8, v9);
        v6 = v13;
        v7 = v14;
        com.google.android.material.transformation.FabTransformationBehavior.createColorAnimation(v0, v1, v2, v3, v4, v5, v6, v7);
        com.google.android.material.transformation.FabTransformationBehavior.createChildrenFadeAnimation(v0, v1, v2, v3, v4, v5, v6, v7);
        v0 = new android.animation.AnimatorSet();
        v0 = /* new android.animation.AnimatorSet(); */ android.animation.AnimatorSet.<init>(v0);
        com.google.android.material.animation.AnimatorSetCompat.playTogether(v0, v13);
        v1 = new com.google.android.material.transformation.FabTransformationBehavior$1();
        v2 = v19;
        v3 = v20;
        v1 = /* new com.google.android.material.transformation.FabTransformationBehavior$1(v10, v11, v3, v2); */ com.google.android.material.transformation.FabTransformationBehavior$1.<init>(v1, v10, v11, v3, v2);
        android.animation.AnimatorSet.addListener(v0, v1);
        v1 = 0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v14);
        v4 = result;
        if (v1 >= v4) goto L_011e;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v14, v1);
        v5 = result;
        v5 = (android.animation.Animator$AnimatorListener) v0;
        android.animation.AnimatorSet.addListener(v0, v5);
        v1 = v1 + 1;
        goto L_0100;
        return v0;
    }

    protected abstract void method_43170();

}
