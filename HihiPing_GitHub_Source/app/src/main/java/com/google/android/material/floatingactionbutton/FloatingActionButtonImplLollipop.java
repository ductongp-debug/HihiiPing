package com.google.android.material.floatingactionbutton;

// Decompiled from: Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImplLollipop;
 class FloatingActionButtonImplLollipop extends com.google.android.material.floatingactionbutton.FloatingActionButtonImpl {


    // --- Instance Fields ---
    private android.graphics.drawable.InsetDrawable insetDrawable;

     void FloatingActionButtonImplLollipop(com.google.android.material.internal.VisibilityAwareImageButton p0, com.google.android.material.shadow.ShadowViewDelegate p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new com.google.android.material.floatingactionbutton.FloatingActionButtonImpl(v1, v2); */ com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.<init>(v0, v1, v2);
        return;
    }

    private android.animation.Animator createElevationAnimator(float p0, float p1) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v0 = new android.animation.AnimatorSet();
        v0 = /* new android.animation.AnimatorSet(); */ android.animation.AnimatorSet.<init>(v0);
        v1 = v7.view; // com.google.android.material.internal.VisibilityAwareImageButton
        v2 = 1;
        v3 = new float[v2];
        v4 = 0;
        v0[v3] = v8;
        v5 = "elevation";
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v1, v5, v3);
        v1 = result;
        v5 = 0L;
        // virtual: android.animation.ObjectAnimator.setDuration -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.setDuration(v1, v5, v6);
        v1 = result;
        // virtual: android.animation.AnimatorSet.play -> android.animation.AnimatorSet$Builder
        result = android.animation.AnimatorSet.play(v0, v1);
        v1 = result;
        v3 = v7.view; // com.google.android.material.internal.VisibilityAwareImageButton
        v5 = android.view.View.TRANSLATION_Z; // static android.util.Property
        v2 = new float[v2];
        v0[v2] = v9;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v3, v5, v2);
        v2 = result;
        v3 = 100L;
        // virtual: android.animation.ObjectAnimator.setDuration -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.setDuration(v2, v3, v4);
        v2 = result;
        // virtual: android.animation.AnimatorSet$Builder.with -> android.animation.AnimatorSet$Builder
        result = android.animation.AnimatorSet$Builder.with(v1, v2);
        v1 = com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.ELEVATION_ANIM_INTERPOLATOR; // static android.animation.TimeInterpolator
        android.animation.AnimatorSet.setInterpolator(v0, v1);
        return v0;
    }

    public void method_40492() {
        v1 = this;
        v0 = v1.view; // com.google.android.material.internal.VisibilityAwareImageButton
        // virtual: com.google.android.material.internal.VisibilityAwareImageButton.getElevation -> float
        result = com.google.android.material.internal.VisibilityAwareImageButton.getElevation(v0);
        v0 = result;
        return v0;
    }

     void method_40493() {
        v6 = this;
        v7 = v12;
        v0 = v6.shadowViewDelegate; // com.google.android.material.shadow.ShadowViewDelegate
        // interface: com.google.android.material.shadow.ShadowViewDelegate.isCompatPaddingEnabled -> boolean
        result = com.google.android.material.shadow.ShadowViewDelegate.isCompatPaddingEnabled(v0);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_006a;
        v0 = v6.shadowViewDelegate; // com.google.android.material.shadow.ShadowViewDelegate
        // interface: com.google.android.material.shadow.ShadowViewDelegate.getRadius -> float
        result = com.google.android.material.shadow.ShadowViewDelegate.getRadius(v0);
        v0 = result;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.getElevation -> float
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.getElevation(v6);
        v2 = result;
        v3 = v6.pressedTranslationZ; // float
        v2 += v3;
        // static: com.google.android.material.shadow.ShadowDrawableWrapper.calculateHorizontalPadding -> float
        result = com.google.android.material.shadow.ShadowDrawableWrapper.calculateHorizontalPadding(v2, v0, v1);
        v3 = result;
        v3 = (double) v3;
        // static: java.lang.Math.ceil -> double
        result = java.lang.Math.ceil(v3, v4);
        v3 = result;
        v3 = (int) v3;
        // static: com.google.android.material.shadow.ShadowDrawableWrapper.calculateVerticalPadding -> float
        result = com.google.android.material.shadow.ShadowDrawableWrapper.calculateVerticalPadding(v2, v0, v1);
        v1 = result;
        v4 = (double) v1;
        // static: java.lang.Math.ceil -> double
        result = java.lang.Math.ceil(v4, v5);
        v4 = result;
        v1 = (int) v4;
        android.graphics.Rect.set(v7, v3, v1, v3, v1);
        goto L_0070;
        android.graphics.Rect.set(v7, v1, v1, v1, v1);
        return;
    }

     void method_40494() {
        v0 = this;
        return;
    }

     void method_40495() {
        v1 = this;
        v0 = new com.google.android.material.internal.CircularBorderDrawableLollipop();
        v0 = /* new com.google.android.material.internal.CircularBorderDrawableLollipop(); */ com.google.android.material.internal.CircularBorderDrawableLollipop.<init>(v0);
        return v0;
    }

     void method_40496() {
        v1 = this;
        v0 = new com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop$AlwaysStatefulGradientDrawable();
        v0 = /* new com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop$AlwaysStatefulGradientDrawable(); */ com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop$AlwaysStatefulGradientDrawable.<init>(v0);
        return v0;
    }

     void method_40497() {
        v0 = this;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.updatePadding(v0);
        return;
    }

     void method_40498() {
        v3 = this;
        v4 = v9;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 != v1) goto L_00ae;
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        // virtual: com.google.android.material.internal.VisibilityAwareImageButton.isEnabled -> boolean
        result = com.google.android.material.internal.VisibilityAwareImageButton.isEnabled(v0);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_009a;
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        v2 = v3.elevation; // float
        com.google.android.material.internal.VisibilityAwareImageButton.setElevation(v0, v2);
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        // virtual: com.google.android.material.internal.VisibilityAwareImageButton.isPressed -> boolean
        result = com.google.android.material.internal.VisibilityAwareImageButton.isPressed(v0);
        v0 = result;
        if (v0 == null) goto L_0056;
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        v1 = v3.pressedTranslationZ; // float
        com.google.android.material.internal.VisibilityAwareImageButton.setTranslationZ(v0, v1);
        goto L_00ae;
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        // virtual: com.google.android.material.internal.VisibilityAwareImageButton.isFocused -> boolean
        result = com.google.android.material.internal.VisibilityAwareImageButton.isFocused(v0);
        v0 = result;
        if (v0 != null) goto L_0088;
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        // virtual: com.google.android.material.internal.VisibilityAwareImageButton.isHovered -> boolean
        result = com.google.android.material.internal.VisibilityAwareImageButton.isHovered(v0);
        v0 = result;
        if (v0 == null) goto L_007a;
        goto L_0088;
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        com.google.android.material.internal.VisibilityAwareImageButton.setTranslationZ(v0, v1);
        goto L_00ae;
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        v1 = v3.hoveredFocusedTranslationZ; // float
        com.google.android.material.internal.VisibilityAwareImageButton.setTranslationZ(v0, v1);
        goto L_00ae;
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        com.google.android.material.internal.VisibilityAwareImageButton.setElevation(v0, v1);
        v0 = v3.view; // com.google.android.material.internal.VisibilityAwareImageButton
        com.google.android.material.internal.VisibilityAwareImageButton.setTranslationZ(v0, v1);
        return;
    }

     void method_40499() {
        v11 = this;
        v12 = v19;
        v13 = v20;
        v14 = v21;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 != v1) goto L_002a;
        v0 = v11.view; // com.google.android.material.internal.VisibilityAwareImageButton
        com.google.android.material.internal.VisibilityAwareImageButton.refreshDrawableState(v0);
        goto L_017c;
        v0 = new android.animation.StateListAnimator();
        v0 = /* new android.animation.StateListAnimator(); */ android.animation.StateListAnimator.<init>(v0);
        v1 = com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.PRESSED_ENABLED_STATE_SET; // static int[]
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.createElevationAnimator -> android.animation.Animator
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.createElevationAnimator(v11, v12, v14);
        v2 = result;
        android.animation.StateListAnimator.addState(v0, v1, v2);
        v1 = com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.HOVERED_FOCUSED_ENABLED_STATE_SET; // static int[]
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.createElevationAnimator -> android.animation.Animator
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.createElevationAnimator(v11, v12, v13);
        v2 = result;
        android.animation.StateListAnimator.addState(v0, v1, v2);
        v1 = com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.FOCUSED_ENABLED_STATE_SET; // static int[]
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.createElevationAnimator -> android.animation.Animator
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.createElevationAnimator(v11, v12, v13);
        v2 = result;
        android.animation.StateListAnimator.addState(v0, v1, v2);
        v1 = com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.HOVERED_ENABLED_STATE_SET; // static int[]
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.createElevationAnimator -> android.animation.Animator
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.createElevationAnimator(v11, v12, v13);
        v2 = result;
        android.animation.StateListAnimator.addState(v0, v1, v2);
        v1 = new android.animation.AnimatorSet();
        v1 = /* new android.animation.AnimatorSet(); */ android.animation.AnimatorSet.<init>(v1);
        v2 = new java.util.ArrayList();
        v2 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v2);
        v3 = v11.view; // com.google.android.material.internal.VisibilityAwareImageButton
        v4 = 1;
        v5 = new float[v4];
        v6 = 0;
        v0[v5] = v12;
        v7 = "elevation";
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v3, v7, v5);
        v3 = result;
        v7 = 0L;
        // virtual: android.animation.ObjectAnimator.setDuration -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.setDuration(v3, v7, v8);
        v3 = result;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v2, v3);
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        v5 = 22;
        v7 = 100L;
        if (v3 < v5) goto L_010e;
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        v5 = 24;
        if (v3 > v5) goto L_010e;
        v3 = v11.view; // com.google.android.material.internal.VisibilityAwareImageButton
        v5 = android.view.View.TRANSLATION_Z; // static android.util.Property
        v9 = new float[v4];
        v10 = v11.view; // com.google.android.material.internal.VisibilityAwareImageButton
        // virtual: com.google.android.material.internal.VisibilityAwareImageButton.getTranslationZ -> float
        result = com.google.android.material.internal.VisibilityAwareImageButton.getTranslationZ(v10);
        v10 = result;
        v0[v9] = v10;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v3, v5, v9);
        v3 = result;
        // virtual: android.animation.ObjectAnimator.setDuration -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.setDuration(v3, v7, v8);
        v3 = result;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v2, v3);
        v3 = v11.view; // com.google.android.material.internal.VisibilityAwareImageButton
        v5 = android.view.View.TRANSLATION_Z; // static android.util.Property
        v4 = new float[v4];
        v9 = 0;
        v0[v4] = v9;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v3, v5, v4);
        v3 = result;
        // virtual: android.animation.ObjectAnimator.setDuration -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.setDuration(v3, v7, v8);
        v3 = result;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v2, v3);
        v3 = new android.animation.Animator[v6];
        // interface: java.util.List.toArray -> java.lang.Object[]
        result = java.util.List.toArray(v2, v3);
        v3 = result;
        v3 = (android.animation.Animator[]) v0;
        android.animation.AnimatorSet.playSequentially(v1, v3);
        v3 = com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.ELEVATION_ANIM_INTERPOLATOR; // static android.animation.TimeInterpolator
        android.animation.AnimatorSet.setInterpolator(v1, v3);
        v3 = com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.ENABLED_STATE_SET; // static int[]
        android.animation.StateListAnimator.addState(v0, v3, v1);
        v3 = com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.EMPTY_STATE_SET; // static int[]
        // direct: com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.createElevationAnimator -> android.animation.Animator
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.createElevationAnimator(v11, v9, v9);
        v4 = result;
        android.animation.StateListAnimator.addState(v0, v3, v4);
        v3 = v11.view; // com.google.android.material.internal.VisibilityAwareImageButton
        com.google.android.material.internal.VisibilityAwareImageButton.setStateListAnimator(v3, v0);
        v0 = v11.shadowViewDelegate; // com.google.android.material.shadow.ShadowViewDelegate
        // interface: com.google.android.material.shadow.ShadowViewDelegate.isCompatPaddingEnabled -> boolean
        result = com.google.android.material.shadow.ShadowViewDelegate.isCompatPaddingEnabled(v0);
        v0 = result;
        if (v0 == null) goto L_0192;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.updatePadding(v11);
        return;
    }

     void method_40500() {
        v7 = this;
        v8 = v13;
        v0 = v7.shadowViewDelegate; // com.google.android.material.shadow.ShadowViewDelegate
        // interface: com.google.android.material.shadow.ShadowViewDelegate.isCompatPaddingEnabled -> boolean
        result = com.google.android.material.shadow.ShadowViewDelegate.isCompatPaddingEnabled(v0);
        v0 = result;
        if (v0 == null) goto L_004e;
        v0 = new android.graphics.drawable.InsetDrawable();
        v2 = v7.rippleDrawable; // android.graphics.drawable.Drawable
        v3 = v8.left; // int
        v4 = v8.top; // int
        v5 = v8.right; // int
        v6 = v8.bottom; // int
        v1 = v0;
        android.graphics.drawable.InsetDrawable.<init>(v1, v2, v3, v4, v5, v6);
        v7.insetDrawable = v0; // android.graphics.drawable.InsetDrawable
        v0 = v7.shadowViewDelegate; // com.google.android.material.shadow.ShadowViewDelegate
        v1 = v7.insetDrawable; // android.graphics.drawable.InsetDrawable
        com.google.android.material.shadow.ShadowViewDelegate.setBackgroundDrawable(v0, v1);
        goto L_005c;
        v0 = v7.shadowViewDelegate; // com.google.android.material.shadow.ShadowViewDelegate
        v1 = v7.rippleDrawable; // android.graphics.drawable.Drawable
        com.google.android.material.shadow.ShadowViewDelegate.setBackgroundDrawable(v0, v1);
        return;
    }

     void method_40501() {
        v1 = this;
        v0 = 0;
        return v0;
    }

     void method_40502() {
        v5 = this;
        v6 = v14;
        v7 = v15;
        v8 = v16;
        v9 = v17;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.createShapeDrawable -> android.graphics.drawable.GradientDrawable
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.createShapeDrawable(v5);
        v0 = result;
        // static: androidx.core.graphics.drawable.DrawableCompat.wrap -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.DrawableCompat.wrap(v0);
        v0 = result;
        v5.shapeDrawable = v0; // android.graphics.drawable.Drawable
        v0 = v5.shapeDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v6);
        if (v7 == null) goto L_0040;
        v0 = v5.shapeDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(v0, v7);
        v0 = 0;
        if (v9 <= 0) goto L_007a;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.createBorderDrawable -> com.google.android.material.internal.CircularBorderDrawable
        result = com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop.createBorderDrawable(v5, v9, v6);
        v1 = result;
        v5.borderDrawable = v1; // com.google.android.material.internal.CircularBorderDrawable
        v1 = new android.graphics.drawable.LayerDrawable();
        v2 = 2;
        v2 = new android.graphics.drawable.Drawable[v2];
        v3 = 0;
        v4 = v5.borderDrawable; // com.google.android.material.internal.CircularBorderDrawable
        v0[v2] = v4;
        v3 = 1;
        v4 = v5.shapeDrawable; // android.graphics.drawable.Drawable
        v0[v2] = v4;
        v1 = /* new android.graphics.drawable.LayerDrawable(v2); */ android.graphics.drawable.LayerDrawable.<init>(v1, v2);
        goto L_0082;
        v5.borderDrawable = v0; // com.google.android.material.internal.CircularBorderDrawable
        v1 = v5.shapeDrawable; // android.graphics.drawable.Drawable
        v2 = new android.graphics.drawable.RippleDrawable();
        // static: com.google.android.material.ripple.RippleUtils.convertToRippleDrawableColor -> android.content.res.ColorStateList
        result = com.google.android.material.ripple.RippleUtils.convertToRippleDrawableColor(v8);
        v3 = result;
        v2 = /* new android.graphics.drawable.RippleDrawable(v3, v1, v0); */ android.graphics.drawable.RippleDrawable.<init>(v2, v3, v1, v0);
        v5.rippleDrawable = v2; // android.graphics.drawable.Drawable
        v0 = v5.rippleDrawable; // android.graphics.drawable.Drawable
        v5.contentBackground = v0; // android.graphics.drawable.Drawable
        v0 = v5.shadowViewDelegate; // com.google.android.material.shadow.ShadowViewDelegate
        v2 = v5.rippleDrawable; // android.graphics.drawable.Drawable
        com.google.android.material.shadow.ShadowViewDelegate.setBackgroundDrawable(v0, v2);
        return;
    }

     void method_40503() {
        v2 = this;
        v3 = v8;
        v0 = v2.rippleDrawable; // android.graphics.drawable.Drawable
        v0 = (v0 instanceof android.graphics.drawable.RippleDrawable) ? 1 : 0;
        if (v0 == null) goto L_002e;
        v0 = v2.rippleDrawable; // android.graphics.drawable.Drawable
        v0 = (android.graphics.drawable.RippleDrawable) v0;
        // static: com.google.android.material.ripple.RippleUtils.convertToRippleDrawableColor -> android.content.res.ColorStateList
        result = com.google.android.material.ripple.RippleUtils.convertToRippleDrawableColor(v3);
        v1 = result;
        android.graphics.drawable.RippleDrawable.setColor(v0, v1);
        goto L_0034;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.setRippleColor(v2, v3);
        return;
    }

}
