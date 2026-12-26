package com.google.android.material.floatingactionbutton;

// Decompiled from: Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl;
 class FloatingActionButtonImpl {

    // --- Static Fields ---
    static final int ANIM_STATE_HIDING;
    static final int ANIM_STATE_NONE;
    static final int ANIM_STATE_SHOWING;
    static final long ELEVATION_ANIM_DELAY;
    static final long ELEVATION_ANIM_DURATION;
    static final android.animation.TimeInterpolator ELEVATION_ANIM_INTERPOLATOR;
    static final int[] EMPTY_STATE_SET;
    static final int[] ENABLED_STATE_SET;
    static final int[] FOCUSED_ENABLED_STATE_SET;
    private static final float HIDE_ICON_SCALE;
    private static final float HIDE_OPACITY;
    private static final float HIDE_SCALE;
    static final int[] HOVERED_ENABLED_STATE_SET;
    static final int[] HOVERED_FOCUSED_ENABLED_STATE_SET;
    static final int[] PRESSED_ENABLED_STATE_SET;
    private static final float SHOW_ICON_SCALE;
    private static final float SHOW_OPACITY;
    private static final float SHOW_SCALE;

    // --- Instance Fields ---
     int animState;
     com.google.android.material.internal.CircularBorderDrawable borderDrawable;
     android.graphics.drawable.Drawable contentBackground;
     android.animation.Animator currentAnimator;
    private com.google.android.material.animation.MotionSpec defaultHideMotionSpec;
    private com.google.android.material.animation.MotionSpec defaultShowMotionSpec;
     float elevation;
    private java.util.ArrayList hideListeners;
     com.google.android.material.animation.MotionSpec hideMotionSpec;
     float hoveredFocusedTranslationZ;
     float imageMatrixScale;
     int maxImageSize;
    private android.view.ViewTreeObserver$OnPreDrawListener preDrawListener;
     float pressedTranslationZ;
     android.graphics.drawable.Drawable rippleDrawable;
    private float rotation;
     com.google.android.material.shadow.ShadowDrawableWrapper shadowDrawable;
    final com.google.android.material.shadow.ShadowViewDelegate shadowViewDelegate;
     android.graphics.drawable.Drawable shapeDrawable;
    private java.util.ArrayList showListeners;
     com.google.android.material.animation.MotionSpec showMotionSpec;
    private final com.google.android.material.internal.StateListAnimator stateListAnimator;
    private final android.graphics.Matrix tmpMatrix;
    private final android.graphics.Rect tmpRect;
    private final android.graphics.RectF tmpRectF1;
    private final android.graphics.RectF tmpRectF2;
    final com.google.android.material.internal.VisibilityAwareImageButton view;

    static {
        v0 = com.google.android.material.animation.AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR; // static android.animation.TimeInterpolator
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ELEVATION_ANIM_INTERPOLATOR = v0; // static android.animation.TimeInterpolator
        v0 = 2;
        v1 = new int[v0];
        // fill-array-data v1
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.PRESSED_ENABLED_STATE_SET = v1; // static int[]
        v1 = 3;
        v1 = new int[v1];
        // fill-array-data v1
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.HOVERED_FOCUSED_ENABLED_STATE_SET = v1; // static int[]
        v1 = new int[v0];
        // fill-array-data v1
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.FOCUSED_ENABLED_STATE_SET = v1; // static int[]
        v0 = new int[v0];
        // fill-array-data v0
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.HOVERED_ENABLED_STATE_SET = v0; // static int[]
        v0 = 1;
        v0 = new int[v0];
        v1 = 16842910;
        v2 = 0;
        v0[v0] = v1;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ENABLED_STATE_SET = v0; // static int[]
        v0 = new int[v2];
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.EMPTY_STATE_SET = v0; // static int[]
        return;
        v0 = v0;
        v0 = v0;
        v0 = v1 - v1;
        v0 = v1 / v1;
        v0 = v0;
        v0 = v871;
        v1 = v0;
        v0 = v1 - v1;
        v0 = v1 / v1;
        v0 = v0;
        v0 = v0;
        v0 = v1 - v1;
        v0 = v1 / v1;
        v0 = v0;
        v0 = v0;
        androidx.annotation.VisibleForTesting.PACKAGE_PRIVATE = v3; // static int
        v0 = v1 / v1;
    }

     void FloatingActionButtonImpl(com.google.android.material.internal.VisibilityAwareImageButton p0, com.google.android.material.shadow.ShadowViewDelegate p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v3 = /* new java.lang.Object(); */ java.lang.Object.<init>(v3);
        v0 = 0;
        v3.animState = v0; // int
        v0 = 1.0f; // 0x3f800000
        v3.imageMatrixScale = v0; // float
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v3.tmpRect = v0; // android.graphics.Rect
        v0 = new android.graphics.RectF();
        v0 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v0);
        v3.tmpRectF1 = v0; // android.graphics.RectF
        v0 = new android.graphics.RectF();
        v0 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v0);
        v3.tmpRectF2 = v0; // android.graphics.RectF
        v0 = new android.graphics.Matrix();
        v0 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v0);
        v3.tmpMatrix = v0; // android.graphics.Matrix
        v3.view = v4; // com.google.android.material.internal.VisibilityAwareImageButton
        v3.shadowViewDelegate = v5; // com.google.android.material.shadow.ShadowViewDelegate
        v0 = new com.google.android.material.internal.StateListAnimator();
        v0 = /* new com.google.android.material.internal.StateListAnimator(); */ com.google.android.material.internal.StateListAnimator.<init>(v0);
        v3.stateListAnimator = v0; // com.google.android.material.internal.StateListAnimator
        v1 = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.PRESSED_ENABLED_STATE_SET; // static int[]
        v2 = new com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToPressedTranslationZAnimation();
        v2 = /* new com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToPressedTranslationZAnimation(v3); */ com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToPressedTranslationZAnimation.<init>(v2, v3);
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.createElevationAnimator -> android.animation.ValueAnimator
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.createElevationAnimator(v3, v2);
        v2 = result;
        com.google.android.material.internal.StateListAnimator.addState(v0, v1, v2);
        v1 = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.HOVERED_FOCUSED_ENABLED_STATE_SET; // static int[]
        v2 = new com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation();
        v2 = /* new com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation(v3); */ com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation.<init>(v2, v3);
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.createElevationAnimator -> android.animation.ValueAnimator
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.createElevationAnimator(v3, v2);
        v2 = result;
        com.google.android.material.internal.StateListAnimator.addState(v0, v1, v2);
        v1 = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.FOCUSED_ENABLED_STATE_SET; // static int[]
        v2 = new com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation();
        v2 = /* new com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation(v3); */ com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation.<init>(v2, v3);
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.createElevationAnimator -> android.animation.ValueAnimator
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.createElevationAnimator(v3, v2);
        v2 = result;
        com.google.android.material.internal.StateListAnimator.addState(v0, v1, v2);
        v1 = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.HOVERED_ENABLED_STATE_SET; // static int[]
        v2 = new com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation();
        v2 = /* new com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation(v3); */ com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation.<init>(v2, v3);
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.createElevationAnimator -> android.animation.ValueAnimator
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.createElevationAnimator(v3, v2);
        v2 = result;
        com.google.android.material.internal.StateListAnimator.addState(v0, v1, v2);
        v1 = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ENABLED_STATE_SET; // static int[]
        v2 = new com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ResetElevationAnimation();
        v2 = /* new com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ResetElevationAnimation(v3); */ com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ResetElevationAnimation.<init>(v2, v3);
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.createElevationAnimator -> android.animation.ValueAnimator
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.createElevationAnimator(v3, v2);
        v2 = result;
        com.google.android.material.internal.StateListAnimator.addState(v0, v1, v2);
        v1 = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.EMPTY_STATE_SET; // static int[]
        v2 = new com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$DisabledElevationAnimation();
        v2 = /* new com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$DisabledElevationAnimation(v3); */ com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$DisabledElevationAnimation.<init>(v2, v3);
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.createElevationAnimator -> android.animation.ValueAnimator
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.createElevationAnimator(v3, v2);
        v2 = result;
        com.google.android.material.internal.StateListAnimator.addState(v0, v1, v2);
        // virtual: com.google.android.material.internal.VisibilityAwareImageButton.getRotation -> float
        result = com.google.android.material.internal.VisibilityAwareImageButton.getRotation(v4);
        v0 = result;
        v3.rotation = v0; // float
        return;
    }

    private void calculateImageMatrixFromScale(float p0, android.graphics.Matrix p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        android.graphics.Matrix.reset(v8);
        v0 = v6.view; // com.google.android.material.internal.VisibilityAwareImageButton
        // virtual: com.google.android.material.internal.VisibilityAwareImageButton.getDrawable -> android.graphics.drawable.Drawable
        result = com.google.android.material.internal.VisibilityAwareImageButton.getDrawable(v0);
        v0 = result;
        if (v0 == null) goto L_007c;
        v1 = v6.maxImageSize; // int
        if (v1 == null) goto L_007c;
        v1 = v6.tmpRectF1; // android.graphics.RectF
        v2 = v6.tmpRectF2; // android.graphics.RectF
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v0);
        v3 = result;
        v3 = (float) v3;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v0);
        v4 = result;
        v4 = (float) v4;
        v5 = 0;
        android.graphics.RectF.set(v1, v5, v5, v3, v4);
        v3 = v6.maxImageSize; // int
        v4 = (float) v3;
        v3 = (float) v3;
        android.graphics.RectF.set(v2, v5, v5, v4, v3);
        v3 = android.graphics.Matrix$ScaleToFit.CENTER; // static android.graphics.Matrix$ScaleToFit
        // virtual: android.graphics.Matrix.setRectToRect -> boolean
        result = android.graphics.Matrix.setRectToRect(v8, v1, v2, v3);
        v3 = v6.maxImageSize; // int
        v4 = (float) v3;
        v5 = 2.0f; // 0x40000000
        v4 /= v5;
        v3 = (float) v3;
        v3 /= v5;
        // virtual: android.graphics.Matrix.postScale -> boolean
        result = android.graphics.Matrix.postScale(v8, v7, v7, v4, v3);
        return;
    }

    private android.animation.AnimatorSet createAnimator(com.google.android.material.animation.MotionSpec p0, float p1, float p2, float p3) {
        v9 = this;
        v10 = p0;
        v11 = p1;
        v12 = p2;
        v13 = p3;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1 = v9.view; // com.google.android.material.internal.VisibilityAwareImageButton
        v2 = android.view.View.ALPHA; // static android.util.Property
        v3 = 1;
        v4 = new float[v3];
        v5 = 0;
        v0[v4] = v11;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v1, v2, v4);
        v1 = result;
        v2 = "opacity";
        // virtual: com.google.android.material.animation.MotionSpec.getTiming -> com.google.android.material.animation.MotionTiming
        result = com.google.android.material.animation.MotionSpec.getTiming(v10, v2);
        v2 = result;
        com.google.android.material.animation.MotionTiming.apply(v2, v1);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v1);
        v2 = v9.view; // com.google.android.material.internal.VisibilityAwareImageButton
        v4 = android.view.View.SCALE_X; // static android.util.Property
        v6 = new float[v3];
        v0[v6] = v12;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v2, v4, v6);
        v1 = result;
        v2 = "scale";
        // virtual: com.google.android.material.animation.MotionSpec.getTiming -> com.google.android.material.animation.MotionTiming
        result = com.google.android.material.animation.MotionSpec.getTiming(v10, v2);
        v4 = result;
        com.google.android.material.animation.MotionTiming.apply(v4, v1);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v1);
        v4 = v9.view; // com.google.android.material.internal.VisibilityAwareImageButton
        v6 = android.view.View.SCALE_Y; // static android.util.Property
        v7 = new float[v3];
        v0[v7] = v12;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v4, v6, v7);
        v1 = result;
        // virtual: com.google.android.material.animation.MotionSpec.getTiming -> com.google.android.material.animation.MotionTiming
        result = com.google.android.material.animation.MotionSpec.getTiming(v10, v2);
        v2 = result;
        com.google.android.material.animation.MotionTiming.apply(v2, v1);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v1);
        v2 = v9.tmpMatrix; // android.graphics.Matrix
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.calculateImageMatrixFromScale(v9, v13, v2);
        v2 = v9.view; // com.google.android.material.internal.VisibilityAwareImageButton
        v4 = new com.google.android.material.animation.ImageMatrixProperty();
        v4 = /* new com.google.android.material.animation.ImageMatrixProperty(); */ com.google.android.material.animation.ImageMatrixProperty.<init>(v4);
        v6 = new com.google.android.material.animation.MatrixEvaluator();
        v6 = /* new com.google.android.material.animation.MatrixEvaluator(); */ com.google.android.material.animation.MatrixEvaluator.<init>(v6);
        v3 = new android.graphics.Matrix[v3];
        v7 = new android.graphics.Matrix();
        v8 = v9.tmpMatrix; // android.graphics.Matrix
        v7 = /* new android.graphics.Matrix(v8); */ android.graphics.Matrix.<init>(v7, v8);
        v0[v3] = v7;
        // static: android.animation.ObjectAnimator.ofObject -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofObject(v2, v4, v6, v3);
        v1 = result;
        v2 = "iconScale";
        // virtual: com.google.android.material.animation.MotionSpec.getTiming -> com.google.android.material.animation.MotionTiming
        result = com.google.android.material.animation.MotionSpec.getTiming(v10, v2);
        v2 = result;
        com.google.android.material.animation.MotionTiming.apply(v2, v1);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v1);
        v2 = new android.animation.AnimatorSet();
        v2 = /* new android.animation.AnimatorSet(); */ android.animation.AnimatorSet.<init>(v2);
        com.google.android.material.animation.AnimatorSetCompat.playTogether(v2, v0);
        return v2;
    }

    private android.animation.ValueAnimator createElevationAnimator(com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl p0) {
        v3 = this;
        v4 = p0;
        v0 = new android.animation.ValueAnimator();
        v0 = /* new android.animation.ValueAnimator(); */ android.animation.ValueAnimator.<init>(v0);
        v1 = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ELEVATION_ANIM_INTERPOLATOR; // static android.animation.TimeInterpolator
        android.animation.ValueAnimator.setInterpolator(v0, v1);
        v1 = 100L;
        // virtual: android.animation.ValueAnimator.setDuration -> android.animation.ValueAnimator
        result = android.animation.ValueAnimator.setDuration(v0, v1, v2);
        android.animation.ValueAnimator.addListener(v0, v4);
        android.animation.ValueAnimator.addUpdateListener(v0, v4);
        v1 = 2;
        v1 = new float[v1];
        // fill-array-data v1
        android.animation.ValueAnimator.setFloatValues(v0, v1);
        return v0;
        v0 = v0;
        v0 = v0;
        v15 = -v3;
    }

    private void ensurePreDrawListener() {
        v1 = this;
        v0 = v1.preDrawListener; // android.view.ViewTreeObserver$OnPreDrawListener
        if (v0 != null) goto L_001a;
        v0 = new com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$3();
        v0 = /* new com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$3(v1); */ com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$3.<init>(v0, v1);
        v1.preDrawListener = v0; // android.view.ViewTreeObserver$OnPreDrawListener
        return;
    }

    private com.google.android.material.animation.MotionSpec getDefaultHideMotionSpec() {
        v2 = this;
        v0 = v2.defaultHideMotionSpec; // com.google.android.material.animation.MotionSpec
        if (v0 != null) goto L_0028;
        v0 = v2.view; // com.google.android.material.internal.VisibilityAwareImageButton
        // virtual: com.google.android.material.internal.VisibilityAwareImageButton.getContext -> android.content.Context
        result = com.google.android.material.internal.VisibilityAwareImageButton.getContext(v0);
        v0 = result;
        v1 = com.google.android.material.R$animator.design_fab_hide_motion_spec; // static int
        // static: com.google.android.material.animation.MotionSpec.createFromResource -> com.google.android.material.animation.MotionSpec
        result = com.google.android.material.animation.MotionSpec.createFromResource(v0, v1);
        v0 = result;
        v2.defaultHideMotionSpec = v0; // com.google.android.material.animation.MotionSpec
        v0 = v2.defaultHideMotionSpec; // com.google.android.material.animation.MotionSpec
        return v0;
    }

    private com.google.android.material.animation.MotionSpec getDefaultShowMotionSpec() {
        v2 = this;
        v0 = v2.defaultShowMotionSpec; // com.google.android.material.animation.MotionSpec
        if (v0 != null) goto L_0028;
        v0 = v2.view; // com.google.android.material.internal.VisibilityAwareImageButton
        // virtual: com.google.android.material.internal.VisibilityAwareImageButton.getContext -> android.content.Context
        result = com.google.android.material.internal.VisibilityAwareImageButton.getContext(v0);
        v0 = result;
        v1 = com.google.android.material.R$animator.design_fab_show_motion_spec; // static int
        // static: com.google.android.material.animation.MotionSpec.createFromResource -> com.google.android.material.animation.MotionSpec
        result = com.google.android.material.animation.MotionSpec.createFromResource(v0, v1);
        v0 = result;
        v2.defaultShowMotionSpec = v0; // com.google.android.material.animation.MotionSpec
        v0 = v2.defaultShowMotionSpec; // com.google.android.material.animation.MotionSpec
        return v0;
    }

    private boolean shouldAnimateVisibilityChange() {
        v1 = this;
        v0 = v1.view; // com.google.android.material.internal.VisibilityAwareImageButton
        // static: androidx.core.view.ViewCompat.isLaidOut -> boolean
        result = androidx.core.view.ViewCompat.isLaidOut(v0);
        v0 = result;
        if (v0 == null) goto L_002a;
        v0 = v1.view; // com.google.android.material.internal.VisibilityAwareImageButton
        // virtual: com.google.android.material.internal.VisibilityAwareImageButton.isInEditMode -> boolean
        result = com.google.android.material.internal.VisibilityAwareImageButton.isInEditMode(v0);
        v0 = result;
        if (v0 != null) goto L_002a;
        v0 = 1;
        goto L_002c;
        v0 = 0;
        return v0;
    }

    private void updateFromViewRotation() {
        v3 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 != v1) goto L_0062;
        v0 = v3.rotation; // float
        v1 = 90.0f; // 0x42b40000
        v0 %= v1;
        v1 = 0;
        v2 = 0;
        v0 = cmpl-float(v0, v1);
        if (v0 == null) goto L_0046;
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        // virtual: com.google.android.material.internal.VisibilityAwareImageButton.getLayerType -> int
        result = com.google.android.material.internal.VisibilityAwareImageButton.getLayerType(v0);
        v0 = result;
        v1 = 1;
        if (v0 == v1) goto L_0062;
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        com.google.android.material.internal.VisibilityAwareImageButton.setLayerType(v0, v1, v2);
        goto L_0062;
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        // virtual: com.google.android.material.internal.VisibilityAwareImageButton.getLayerType -> int
        result = com.google.android.material.internal.VisibilityAwareImageButton.getLayerType(v0);
        v0 = result;
        if (v0 == null) goto L_0062;
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        v1 = 0;
        com.google.android.material.internal.VisibilityAwareImageButton.setLayerType(v0, v1, v2);
        v0 = v3.shadowDrawable; // com.google.android.material.shadow.ShadowDrawableWrapper
        if (v0 == null) goto L_0076;
        v1 = v3.rotation; // float
        v1 = -v1;
        com.google.android.material.shadow.ShadowDrawableWrapper.setRotation(v0, v1);
        v0 = v3.borderDrawable; // com.google.android.material.internal.CircularBorderDrawable
        if (v0 == null) goto L_008a;
        v1 = v3.rotation; // float
        v1 = -v1;
        com.google.android.material.internal.CircularBorderDrawable.setRotation(v0, v1);
        return;
    }

    public void method_40430() {
        v1 = this;
        v2 = v7;
        v0 = v1.hideListeners; // java.util.ArrayList
        if (v0 != null) goto L_001e;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.hideListeners = v0; // java.util.ArrayList
        v0 = v1.hideListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        return;
    }

     void method_40431() {
        v1 = this;
        v2 = v7;
        v0 = v1.showListeners; // java.util.ArrayList
        if (v0 != null) goto L_001e;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.showListeners = v0; // java.util.ArrayList
        v0 = v1.showListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        return;
    }

     void method_40434() {
        v6 = this;
        v7 = v13;
        v8 = v14;
        v0 = v6.view; // com.google.android.material.internal.VisibilityAwareImageButton
        // virtual: com.google.android.material.internal.VisibilityAwareImageButton.getContext -> android.content.Context
        result = com.google.android.material.internal.VisibilityAwareImageButton.getContext(v0);
        v0 = result;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.newCircularDrawable -> com.google.android.material.internal.CircularBorderDrawable
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.newCircularDrawable(v6);
        v1 = result;
        v2 = com.google.android.material.R$color.design_fab_stroke_top_outer_color; // static int
        // static: androidx.core.content.ContextCompat.getColor -> int
        result = androidx.core.content.ContextCompat.getColor(v0, v2);
        v2 = result;
        v3 = com.google.android.material.R$color.design_fab_stroke_top_inner_color; // static int
        // static: androidx.core.content.ContextCompat.getColor -> int
        result = androidx.core.content.ContextCompat.getColor(v0, v3);
        v3 = result;
        v4 = com.google.android.material.R$color.design_fab_stroke_end_inner_color; // static int
        // static: androidx.core.content.ContextCompat.getColor -> int
        result = androidx.core.content.ContextCompat.getColor(v0, v4);
        v4 = result;
        v5 = com.google.android.material.R$color.design_fab_stroke_end_outer_color; // static int
        // static: androidx.core.content.ContextCompat.getColor -> int
        result = androidx.core.content.ContextCompat.getColor(v0, v5);
        v5 = result;
        com.google.android.material.internal.CircularBorderDrawable.setGradientColors(v1, v2, v3, v4, v5);
        v2 = (float) v7;
        com.google.android.material.internal.CircularBorderDrawable.setBorderWidth(v1, v2);
        com.google.android.material.internal.CircularBorderDrawable.setBorderTint(v1, v8);
        return v1;
    }

     void method_40436() {
        v2 = this;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.newGradientDrawableForShape -> android.graphics.drawable.GradientDrawable
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.newGradientDrawableForShape(v2);
        v0 = result;
        v1 = 1;
        android.graphics.drawable.GradientDrawable.setShape(v0, v1);
        v1 = -1;
        android.graphics.drawable.GradientDrawable.setColor(v0, v1);
        return v0;
    }

    final void method_40438() {
        v1 = this;
        v0 = v1.contentBackground; // android.graphics.drawable.Drawable
        return v0;
    }

     void method_40441() {
        v1 = this;
        v0 = v1.elevation; // float
        return v0;
    }

    final void method_40442() {
        v1 = this;
        v0 = v1.hideMotionSpec; // com.google.android.material.animation.MotionSpec
        return v0;
    }

     void method_40443() {
        v1 = this;
        v0 = v1.hoveredFocusedTranslationZ; // float
        return v0;
    }

     void method_40444() {
        v1 = this;
        v2 = v7;
        v0 = v1.shadowDrawable; // com.google.android.material.shadow.ShadowDrawableWrapper
        // virtual: com.google.android.material.shadow.ShadowDrawableWrapper.getPadding -> boolean
        result = com.google.android.material.shadow.ShadowDrawableWrapper.getPadding(v0, v2);
        return;
    }

     void method_40445() {
        v1 = this;
        v0 = v1.pressedTranslationZ; // float
        return v0;
    }

    final void method_40446() {
        v1 = this;
        v0 = v1.showMotionSpec; // com.google.android.material.animation.MotionSpec
        return v0;
    }

     void method_40447() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.isOrWillBeHidden -> boolean
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.isOrWillBeHidden(v3);
        v0 = result;
        if (v0 == null) goto L_001a;
        return;
        v0 = v3.currentAnimator; // android.animation.Animator
        if (v0 == null) goto L_0028;
        android.animation.Animator.cancel(v0);
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.shouldAnimateVisibilityChange -> boolean
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.shouldAnimateVisibilityChange(v3);
        v0 = result;
        if (v0 == null) goto L_00a0;
        v0 = v3.hideMotionSpec; // com.google.android.material.animation.MotionSpec
        if (v0 == null) goto L_0040;
        goto L_0048;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.getDefaultHideMotionSpec -> com.google.android.material.animation.MotionSpec
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.getDefaultHideMotionSpec(v3);
        v0 = result;
        v1 = 0;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.createAnimator -> android.animation.AnimatorSet
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.createAnimator(v3, v0, v1, v1, v1);
        v0 = result;
        v1 = new com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$1();
        v1 = /* new com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$1(v3, v5, v4); */ com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$1.<init>(v1, v3, v5, v4);
        android.animation.AnimatorSet.addListener(v0, v1);
        v1 = v3.hideListeners; // java.util.ArrayList
        if (v1 == null) goto L_0096;
        // virtual: java.util.ArrayList.iterator -> java.util.Iterator
        result = java.util.ArrayList.iterator(v1);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_0096;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        v2 = (android.animation.Animator$AnimatorListener) v0;
        android.animation.AnimatorSet.addListener(v0, v2);
        goto L_0074;
        android.animation.AnimatorSet.start(v0);
        goto L_00c2;
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        if (v5 == null) goto L_00b0;
        v1 = 8;
        goto L_00b2;
        v1 = 4;
        com.google.android.material.internal.VisibilityAwareImageButton.internalSetVisibility(v0, v1, v5);
        if (v4 == null) goto L_00c2;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$InternalVisibilityChangedListener.onHidden(v4);
        return;
    }

     void method_40448() {
        v4 = this;
        v0 = v4.view; // com.google.android.material.internal.VisibilityAwareImageButton
        // virtual: com.google.android.material.internal.VisibilityAwareImageButton.getVisibility -> int
        result = com.google.android.material.internal.VisibilityAwareImageButton.getVisibility(v0);
        v0 = result;
        v1 = 0;
        v2 = 1;
        if (v0 != null) goto L_0024;
        v0 = v4.animState; // int
        if (v0 != v2) goto L_0022;
        v1 = 1;
        return v1;
        v0 = v4.animState; // int
        v3 = 2;
        if (v0 == v3) goto L_0030;
        v1 = 1;
        return v1;
    }

     void method_40449() {
        v4 = this;
        v0 = v4.view; // com.google.android.material.internal.VisibilityAwareImageButton
        // virtual: com.google.android.material.internal.VisibilityAwareImageButton.getVisibility -> int
        result = com.google.android.material.internal.VisibilityAwareImageButton.getVisibility(v0);
        v0 = result;
        v1 = 0;
        v2 = 1;
        if (v0 == null) goto L_0026;
        v0 = v4.animState; // int
        v3 = 2;
        if (v0 != v3) goto L_0024;
        v1 = 1;
        return v1;
        v0 = v4.animState; // int
        if (v0 == v2) goto L_0030;
        v1 = 1;
        return v1;
    }

     void method_40450() {
        v1 = this;
        v0 = v1.stateListAnimator; // com.google.android.material.internal.StateListAnimator
        com.google.android.material.internal.StateListAnimator.jumpToCurrentState(v0);
        return;
    }

     void method_40451() {
        v1 = this;
        v0 = new com.google.android.material.internal.CircularBorderDrawable();
        v0 = /* new com.google.android.material.internal.CircularBorderDrawable(); */ com.google.android.material.internal.CircularBorderDrawable.<init>(v0);
        return v0;
    }

     void method_40452() {
        v1 = this;
        v0 = new android.graphics.drawable.GradientDrawable();
        v0 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v0);
        return v0;
    }

     void method_40453() {
        v2 = this;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.requirePreDrawListener -> boolean
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.requirePreDrawListener(v2);
        v0 = result;
        if (v0 == null) goto L_002c;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ensurePreDrawListener(v2);
        v0 = v2.view; // com.google.android.material.internal.VisibilityAwareImageButton
        // virtual: com.google.android.material.internal.VisibilityAwareImageButton.getViewTreeObserver -> android.view.ViewTreeObserver
        result = com.google.android.material.internal.VisibilityAwareImageButton.getViewTreeObserver(v0);
        v0 = result;
        v1 = v2.preDrawListener; // android.view.ViewTreeObserver$OnPreDrawListener
        android.view.ViewTreeObserver.addOnPreDrawListener(v0, v1);
        return;
    }

     void method_40454() {
        v0 = this;
        return;
    }

     void method_40455() {
        v2 = this;
        v0 = v2.preDrawListener; // android.view.ViewTreeObserver$OnPreDrawListener
        if (v0 == null) goto L_0028;
        v0 = v2.view; // com.google.android.material.internal.VisibilityAwareImageButton
        // virtual: com.google.android.material.internal.VisibilityAwareImageButton.getViewTreeObserver -> android.view.ViewTreeObserver
        result = com.google.android.material.internal.VisibilityAwareImageButton.getViewTreeObserver(v0);
        v0 = result;
        v1 = v2.preDrawListener; // android.view.ViewTreeObserver$OnPreDrawListener
        android.view.ViewTreeObserver.removeOnPreDrawListener(v0, v1);
        v0 = 0;
        v2.preDrawListener = v0; // android.view.ViewTreeObserver$OnPreDrawListener
        return;
    }

     void method_40456() {
        v1 = this;
        v2 = v7;
        v0 = v1.stateListAnimator; // com.google.android.material.internal.StateListAnimator
        com.google.android.material.internal.StateListAnimator.setState(v0, v2);
        return;
    }

     void method_40457() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = v2.shadowDrawable; // com.google.android.material.shadow.ShadowDrawableWrapper
        if (v0 == null) goto L_002a;
        v1 = v2.pressedTranslationZ; // float
        v1 += v3;
        com.google.android.material.shadow.ShadowDrawableWrapper.setShadowSize(v0, v3, v1);
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.updatePadding(v2);
        return;
    }

     void method_40458() {
        v0 = this;
        v1 = v6;
        return;
    }

     void method_40459() {
        v2 = this;
        v0 = v2.view; // com.google.android.material.internal.VisibilityAwareImageButton
        // virtual: com.google.android.material.internal.VisibilityAwareImageButton.getRotation -> float
        result = com.google.android.material.internal.VisibilityAwareImageButton.getRotation(v0);
        v0 = result;
        v1 = v2.rotation; // float
        v1 = cmpl-float(v1, v0);
        if (v1 == null) goto L_0026;
        v2.rotation = v0; // float
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.updateFromViewRotation(v2);
        return;
    }

    public void method_40460() {
        v1 = this;
        v2 = v7;
        v0 = v1.hideListeners; // java.util.ArrayList
        if (v0 != null) goto L_0012;
        return;
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v2);
        return;
    }

     void method_40461() {
        v1 = this;
        v2 = v7;
        v0 = v1.showListeners; // java.util.ArrayList
        if (v0 != null) goto L_0012;
        return;
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v2);
        return;
    }

     void method_40462() {
        v1 = this;
        v0 = 1;
        return v0;
    }

     void method_40463() {
        v10 = this;
        v11 = v19;
        v12 = v20;
        v13 = v21;
        v14 = v22;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.createShapeDrawable -> android.graphics.drawable.GradientDrawable
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.createShapeDrawable(v10);
        v0 = result;
        // static: androidx.core.graphics.drawable.DrawableCompat.wrap -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.DrawableCompat.wrap(v0);
        v0 = result;
        v10.shapeDrawable = v0; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v11);
        if (v12 == null) goto L_003c;
        v0 = v10.shapeDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(v0, v12);
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.createShapeDrawable -> android.graphics.drawable.GradientDrawable
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.createShapeDrawable(v10);
        v0 = result;
        // static: androidx.core.graphics.drawable.DrawableCompat.wrap -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.DrawableCompat.wrap(v0);
        v1 = result;
        v10.rippleDrawable = v1; // android.graphics.drawable.Drawable
        // static: com.google.android.material.ripple.RippleUtils.convertToRippleDrawableColor -> android.content.res.ColorStateList
        result = com.google.android.material.ripple.RippleUtils.convertToRippleDrawableColor(v13);
        v2 = result;
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v1, v2);
        v1 = 1;
        v2 = 2;
        v3 = 0;
        if (v14 <= 0) goto L_0096;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.createBorderDrawable -> com.google.android.material.internal.CircularBorderDrawable
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.createBorderDrawable(v10, v14, v11);
        v4 = result;
        v10.borderDrawable = v4; // com.google.android.material.internal.CircularBorderDrawable
        v5 = 3;
        v5 = new android.graphics.drawable.Drawable[v5];
        v0[v5] = v4;
        v4 = v10.shapeDrawable; // android.graphics.drawable.Drawable
        v0[v5] = v4;
        v1 = v10.rippleDrawable; // android.graphics.drawable.Drawable
        v0[v5] = v1;
        v1 = v5;
        goto L_00b2;
        v4 = 0;
        v10.borderDrawable = v4; // com.google.android.material.internal.CircularBorderDrawable
        v2 = new android.graphics.drawable.Drawable[v2];
        v4 = v10.shapeDrawable; // android.graphics.drawable.Drawable
        v0[v2] = v4;
        v4 = v10.rippleDrawable; // android.graphics.drawable.Drawable
        v0[v2] = v4;
        v1 = v2;
        v2 = new android.graphics.drawable.LayerDrawable();
        v2 = /* new android.graphics.drawable.LayerDrawable(v1); */ android.graphics.drawable.LayerDrawable.<init>(v2, v1);
        v10.contentBackground = v2; // android.graphics.drawable.Drawable
        v2 = new com.google.android.material.shadow.ShadowDrawableWrapper();
        v4 = v10.view; // com.google.android.material.internal.VisibilityAwareImageButton
        // virtual: com.google.android.material.internal.VisibilityAwareImageButton.getContext -> android.content.Context
        result = com.google.android.material.internal.VisibilityAwareImageButton.getContext(v4);
        v5 = result;
        v6 = v10.contentBackground; // android.graphics.drawable.Drawable
        v4 = v10.shadowViewDelegate; // com.google.android.material.shadow.ShadowViewDelegate
        // interface: com.google.android.material.shadow.ShadowViewDelegate.getRadius -> float
        result = com.google.android.material.shadow.ShadowViewDelegate.getRadius(v4);
        v7 = result;
        v8 = v10.elevation; // float
        v4 = v10.pressedTranslationZ; // float
        v9 = v8 + v4;
        v4 = v2;
        com.google.android.material.shadow.ShadowDrawableWrapper.<init>(v4, v5, v6, v7, v8, v9);
        v10.shadowDrawable = v2; // com.google.android.material.shadow.ShadowDrawableWrapper
        com.google.android.material.shadow.ShadowDrawableWrapper.setAddPaddingForCorners(v2, v3);
        v2 = v10.shadowViewDelegate; // com.google.android.material.shadow.ShadowViewDelegate
        v3 = v10.shadowDrawable; // com.google.android.material.shadow.ShadowDrawableWrapper
        com.google.android.material.shadow.ShadowViewDelegate.setBackgroundDrawable(v2, v3);
        return;
    }

     void method_40464() {
        v1 = this;
        v2 = v7;
        v0 = v1.shapeDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0016;
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v2);
        v0 = v1.borderDrawable; // com.google.android.material.internal.CircularBorderDrawable
        if (v0 == null) goto L_0024;
        com.google.android.material.internal.CircularBorderDrawable.setBorderTint(v0, v2);
        return;
    }

     void method_40465() {
        v1 = this;
        v2 = v7;
        v0 = v1.shapeDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0016;
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(v0, v2);
        return;
    }

    final void method_40466() {
        v2 = this;
        v3 = v8;
        v0 = v2.elevation; // float
        v0 = cmpl-float(v0, v3);
        if (v0 == null) goto L_0026;
        v2.elevation = v3; // float
        v0 = v2.hoveredFocusedTranslationZ; // float
        v1 = v2.pressedTranslationZ; // float
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.onElevationsChanged(v2, v3, v0, v1);
        return;
    }

    final void method_40467() {
        v0 = this;
        v1 = v6;
        v0.hideMotionSpec = v1; // com.google.android.material.animation.MotionSpec
        return;
    }

    final void method_40468() {
        v2 = this;
        v3 = v8;
        v0 = v2.hoveredFocusedTranslationZ; // float
        v0 = cmpl-float(v0, v3);
        if (v0 == null) goto L_0026;
        v2.hoveredFocusedTranslationZ = v3; // float
        v0 = v2.elevation; // float
        v1 = v2.pressedTranslationZ; // float
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.onElevationsChanged(v2, v0, v3, v1);
        return;
    }

    final void method_40469() {
        v2 = this;
        v3 = v8;
        v2.imageMatrixScale = v3; // float
        v0 = v2.tmpMatrix; // android.graphics.Matrix
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.calculateImageMatrixFromScale(v2, v3, v0);
        v1 = v2.view; // com.google.android.material.internal.VisibilityAwareImageButton
        com.google.android.material.internal.VisibilityAwareImageButton.setImageMatrix(v1, v0);
        return;
    }

    final void method_40470() {
        v1 = this;
        v2 = v7;
        v0 = v1.maxImageSize; // int
        if (v0 == v2) goto L_001a;
        v1.maxImageSize = v2; // int
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.updateImageMatrixScale(v1);
        return;
    }

    final void method_40471() {
        v2 = this;
        v3 = v8;
        v0 = v2.pressedTranslationZ; // float
        v0 = cmpl-float(v0, v3);
        if (v0 == null) goto L_0026;
        v2.pressedTranslationZ = v3; // float
        v0 = v2.elevation; // float
        v1 = v2.hoveredFocusedTranslationZ; // float
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.onElevationsChanged(v2, v0, v1, v3);
        return;
    }

     void method_40472() {
        v2 = this;
        v3 = v8;
        v0 = v2.rippleDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0020;
        // static: com.google.android.material.ripple.RippleUtils.convertToRippleDrawableColor -> android.content.res.ColorStateList
        result = com.google.android.material.ripple.RippleUtils.convertToRippleDrawableColor(v3);
        v1 = result;
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v1);
        return;
    }

    final void method_40473() {
        v0 = this;
        v1 = v6;
        v0.showMotionSpec = v1; // com.google.android.material.animation.MotionSpec
        return;
    }

     void method_40475() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.isOrWillBeShown -> boolean
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.isOrWillBeShown(v3);
        v0 = result;
        if (v0 == null) goto L_001a;
        return;
        v0 = v3.currentAnimator; // android.animation.Animator
        if (v0 == null) goto L_0028;
        android.animation.Animator.cancel(v0);
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.shouldAnimateVisibilityChange -> boolean
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.shouldAnimateVisibilityChange(v3);
        v0 = result;
        v1 = 1.0f; // 0x3f800000
        if (v0 == null) goto L_00d8;
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        // virtual: com.google.android.material.internal.VisibilityAwareImageButton.getVisibility -> int
        result = com.google.android.material.internal.VisibilityAwareImageButton.getVisibility(v0);
        v0 = result;
        if (v0 == null) goto L_006e;
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        v2 = 0;
        com.google.android.material.internal.VisibilityAwareImageButton.setAlpha(v0, v2);
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        com.google.android.material.internal.VisibilityAwareImageButton.setScaleY(v0, v2);
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        com.google.android.material.internal.VisibilityAwareImageButton.setScaleX(v0, v2);
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.setImageMatrixScale(v3, v2);
        v0 = v3.showMotionSpec; // com.google.android.material.animation.MotionSpec
        if (v0 == null) goto L_007a;
        goto L_0082;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.getDefaultShowMotionSpec -> com.google.android.material.animation.MotionSpec
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.getDefaultShowMotionSpec(v3);
        v0 = result;
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.createAnimator -> android.animation.AnimatorSet
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.createAnimator(v3, v0, v1, v1, v1);
        v0 = result;
        v1 = new com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$2();
        v1 = /* new com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$2(v3, v5, v4); */ com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$2.<init>(v1, v3, v5, v4);
        android.animation.AnimatorSet.addListener(v0, v1);
        v1 = v3.showListeners; // java.util.ArrayList
        if (v1 == null) goto L_00ce;
        // virtual: java.util.ArrayList.iterator -> java.util.Iterator
        result = java.util.ArrayList.iterator(v1);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_00ce;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        v2 = (android.animation.Animator$AnimatorListener) v0;
        android.animation.AnimatorSet.addListener(v0, v2);
        goto L_00ac;
        android.animation.AnimatorSet.start(v0);
        goto L_0112;
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        v2 = 0;
        com.google.android.material.internal.VisibilityAwareImageButton.internalSetVisibility(v0, v2, v5);
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        com.google.android.material.internal.VisibilityAwareImageButton.setAlpha(v0, v1);
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        com.google.android.material.internal.VisibilityAwareImageButton.setScaleY(v0, v1);
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        com.google.android.material.internal.VisibilityAwareImageButton.setScaleX(v0, v1);
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.setImageMatrixScale(v3, v1);
        if (v4 == null) goto L_0112;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$InternalVisibilityChangedListener.onShown(v4);
        return;
    }

    final void method_40477() {
        v1 = this;
        v0 = v1.imageMatrixScale; // float
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.setImageMatrixScale(v1, v0);
        return;
    }

    final void method_40478() {
        v6 = this;
        v0 = v6.tmpRect; // android.graphics.Rect
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.getPadding(v6, v0);
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.onPaddingUpdated(v6, v0);
        v1 = v6.shadowViewDelegate; // com.google.android.material.shadow.ShadowViewDelegate
        v2 = v0.left; // int
        v3 = v0.top; // int
        v4 = v0.right; // int
        v5 = v0.bottom; // int
        com.google.android.material.shadow.ShadowViewDelegate.setShadowPadding(v1, v2, v3, v4, v5);
        return;
    }

}
