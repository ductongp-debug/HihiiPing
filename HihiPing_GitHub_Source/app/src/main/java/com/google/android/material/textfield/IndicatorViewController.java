package com.google.android.material.textfield;

// Decompiled from: Lcom/google/android/material/textfield/IndicatorViewController;
final class IndicatorViewController {

    // --- Static Fields ---
    private static final int CAPTION_OPACITY_FADE_ANIMATION_DURATION;
    private static final int CAPTION_STATE_ERROR;
    private static final int CAPTION_STATE_HELPER_TEXT;
    private static final int CAPTION_STATE_NONE;
    private static final int CAPTION_TRANSLATE_Y_ANIMATION_DURATION;
    static final int COUNTER_INDEX;
    static final int ERROR_INDEX;
    static final int HELPER_INDEX;

    // --- Instance Fields ---
    private android.animation.Animator captionAnimator;
    private android.widget.FrameLayout captionArea;
    private int captionDisplayed;
    private int captionToShow;
    private final float captionTranslationYPx;
    private int captionViewsAdded;
    private final android.content.Context context;
    private boolean errorEnabled;
    private java.lang.CharSequence errorText;
    private int errorTextAppearance;
    private android.widget.TextView errorView;
    private java.lang.CharSequence helperText;
    private boolean helperTextEnabled;
    private int helperTextTextAppearance;
    private android.widget.TextView helperTextView;
    private android.widget.LinearLayout indicatorArea;
    private int indicatorsAdded;
    private final com.google.android.material.textfield.TextInputLayout textInputView;
    private android.graphics.Typeface typeface;

    public void IndicatorViewController(com.google.android.material.textfield.TextInputLayout p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        // virtual: com.google.android.material.textfield.TextInputLayout.getContext -> android.content.Context
        result = com.google.android.material.textfield.TextInputLayout.getContext(v3);
        v0 = result;
        v2.context = v0; // android.content.Context
        v2.textInputView = v3; // com.google.android.material.textfield.TextInputLayout
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        v1 = com.google.android.material.R$dimen.design_textinput_caption_translate_y; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v0, v1);
        v0 = result;
        v0 = (float) v0;
        v2.captionTranslationYPx = v0; // float
        return;
    }

    static int access$002(com.google.android.material.textfield.IndicatorViewController p0, int p1) {
        v0 = p0;
        v1 = p1;
        v0.captionDisplayed = v1; // int
        return v1;
    }

    static android.animation.Animator access$102(com.google.android.material.textfield.IndicatorViewController p0, android.animation.Animator p1) {
        v0 = p0;
        v1 = p1;
        v0.captionAnimator = v1; // android.animation.Animator
        return v1;
    }

    static android.widget.TextView access$200(com.google.android.material.textfield.IndicatorViewController p0) {
        v1 = p0;
        v0 = v1.errorView; // android.widget.TextView
        return v0;
    }

    private boolean canAdjustIndicatorPadding() {
        v1 = this;
        v0 = v1.indicatorArea; // android.widget.LinearLayout
        if (v0 == null) goto L_0022;
        v0 = v1.textInputView; // com.google.android.material.textfield.TextInputLayout
        // virtual: com.google.android.material.textfield.TextInputLayout.getEditText -> android.widget.EditText
        result = com.google.android.material.textfield.TextInputLayout.getEditText(v0);
        v0 = result;
        if (v0 == null) goto L_0022;
        v0 = 1;
        goto L_0024;
        v0 = 0;
        return v0;
    }

    private void createCaptionAnimators(java.util.List p0, boolean p1, android.widget.TextView p2, int p3, int p4, int p5) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v7 = p5;
        if (v4 == null) goto L_005e;
        if (v3 != null) goto L_0028;
        goto L_005e;
        if (v5 == v7) goto L_0030;
        if (v5 != v6) goto L_005c;
        if (v7 != v5) goto L_003a;
        v0 = 1;
        goto L_003c;
        v0 = 0;
        // direct: com.google.android.material.textfield.IndicatorViewController.createCaptionOpacityAnimator -> android.animation.ObjectAnimator
        result = com.google.android.material.textfield.IndicatorViewController.createCaptionOpacityAnimator(v1, v4, v0);
        v0 = result;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v2, v0);
        if (v7 != v5) goto L_005c;
        // direct: com.google.android.material.textfield.IndicatorViewController.createCaptionTranslationYAnimator -> android.animation.ObjectAnimator
        result = com.google.android.material.textfield.IndicatorViewController.createCaptionTranslationYAnimator(v1, v4);
        v0 = result;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v2, v0);
        return;
        return;
    }

    private android.animation.ObjectAnimator createCaptionOpacityAnimator(android.widget.TextView p0, boolean p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        if (v6 == null) goto L_0018;
        v0 = 1.0f; // 0x3f800000
        goto L_001a;
        v0 = 0;
        v1 = android.view.View.ALPHA; // static android.util.Property
        v2 = 1;
        v2 = new float[v2];
        v3 = 0;
        v0[v2] = v0;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v5, v1, v2);
        v1 = result;
        v2 = 167L;
        // virtual: android.animation.ObjectAnimator.setDuration -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.setDuration(v1, v2, v3);
        v2 = com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR; // static android.animation.TimeInterpolator
        android.animation.ObjectAnimator.setInterpolator(v1, v2);
        return v1;
    }

    private android.animation.ObjectAnimator createCaptionTranslationYAnimator(android.widget.TextView p0) {
        v4 = this;
        v5 = p0;
        v0 = android.view.View.TRANSLATION_Y; // static android.util.Property
        v1 = 2;
        v1 = new float[v1];
        v2 = v4.captionTranslationYPx; // float
        v2 = -v2;
        v3 = 0;
        v0[v1] = v2;
        v2 = 1;
        v3 = 0;
        v0[v1] = v3;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v5, v0, v1);
        v0 = result;
        v1 = 217L;
        // virtual: android.animation.ObjectAnimator.setDuration -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.setDuration(v0, v1, v2);
        v1 = com.google.android.material.animation.AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR; // static android.animation.TimeInterpolator
        android.animation.ObjectAnimator.setInterpolator(v0, v1);
        return v0;
    }

    private android.widget.TextView getCaptionViewFromDisplayState(int p0) {
        v1 = this;
        v2 = p0;
        switch (v2) { /* packed/sparse-switch */ }
        v0 = 0;
        return v0;
        v0 = v1.helperTextView; // android.widget.TextView
        return v0;
        v0 = v1.errorView; // android.widget.TextView
        return v0;
        v0 = v1;
        v0 = v0;
        v0 = v0;
    }

    private boolean isCaptionStateError(int p0) {
        v2 = this;
        v3 = p0;
        v0 = 1;
        if (v3 != v0) goto L_002a;
        v1 = v2.errorView; // android.widget.TextView
        if (v1 == null) goto L_002a;
        v1 = v2.errorText; // java.lang.CharSequence
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v1);
        v1 = result;
        if (v1 != null) goto L_002a;
        goto L_002c;
        v0 = 0;
        return v0;
    }

    private boolean isCaptionStateHelperText(int p0) {
        v1 = this;
        v2 = p0;
        v0 = 2;
        if (v2 != v0) goto L_002c;
        v0 = v1.helperTextView; // android.widget.TextView
        if (v0 == null) goto L_002c;
        v0 = v1.helperText; // java.lang.CharSequence
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_002c;
        v0 = 1;
        goto L_002e;
        v0 = 0;
        return v0;
    }

    private void setCaptionViewVisibilities(int p0, int p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        if (v3 != v4) goto L_0012;
        return;
        if (v4 == null) goto L_0034;
        // direct: com.google.android.material.textfield.IndicatorViewController.getCaptionViewFromDisplayState -> android.widget.TextView
        result = com.google.android.material.textfield.IndicatorViewController.getCaptionViewFromDisplayState(v2, v4);
        v0 = result;
        if (v0 == null) goto L_0034;
        v1 = 0;
        android.widget.TextView.setVisibility(v0, v1);
        v1 = 1.0f; // 0x3f800000
        android.widget.TextView.setAlpha(v0, v1);
        if (v3 == null) goto L_005a;
        // direct: com.google.android.material.textfield.IndicatorViewController.getCaptionViewFromDisplayState -> android.widget.TextView
        result = com.google.android.material.textfield.IndicatorViewController.getCaptionViewFromDisplayState(v2, v3);
        v0 = result;
        if (v0 == null) goto L_005a;
        v1 = 4;
        android.widget.TextView.setVisibility(v0, v1);
        v1 = 1;
        if (v3 != v1) goto L_005a;
        v1 = 0;
        android.widget.TextView.setText(v0, v1);
        v2.captionDisplayed = v4; // int
        return;
    }

    private void setTextViewTypeface(android.widget.TextView p0, android.graphics.Typeface p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        if (v1 == null) goto L_0016;
        android.widget.TextView.setTypeface(v1, v2);
        return;
    }

    private void setViewGroupGoneIfEmpty(android.view.ViewGroup p0, int p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        if (v3 != null) goto L_001a;
        v0 = 8;
        android.view.ViewGroup.setVisibility(v2, v0);
        return;
    }

    private boolean shouldAnimateCaptionView(android.widget.TextView p0, java.lang.CharSequence p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = v2.textInputView; // com.google.android.material.textfield.TextInputLayout
        // static: androidx.core.view.ViewCompat.isLaidOut -> boolean
        result = androidx.core.view.ViewCompat.isLaidOut(v0);
        v0 = result;
        if (v0 == null) goto L_0056;
        v0 = v2.textInputView; // com.google.android.material.textfield.TextInputLayout
        // virtual: com.google.android.material.textfield.TextInputLayout.isEnabled -> boolean
        result = com.google.android.material.textfield.TextInputLayout.isEnabled(v0);
        v0 = result;
        if (v0 == null) goto L_0056;
        v0 = v2.captionToShow; // int
        v1 = v2.captionDisplayed; // int
        if (v0 != v1) goto L_0050;
        if (v3 == null) goto L_0050;
        // virtual: android.widget.TextView.getText -> java.lang.CharSequence
        result = android.widget.TextView.getText(v3);
        v0 = result;
        // static: android.text.TextUtils.equals -> boolean
        result = android.text.TextUtils.equals(v0, v4);
        v0 = result;
        if (v0 != null) goto L_0056;
        v0 = 1;
        goto L_0058;
        v0 = 0;
        return v0;
    }

    private void updateCaptionViewsVisibility(int p0, int p1, boolean p2) {
        v14 = this;
        v15 = p0;
        v16 = p1;
        v17 = p2;
        v7 = v14;
        v8 = v17;
        if (v8 == null) goto L_00a2;
        v0 = new android.animation.AnimatorSet();
        v0 = /* new android.animation.AnimatorSet(); */ android.animation.AnimatorSet.<init>(v0);
        v9 = v0;
        v7.captionAnimator = v9; // android.animation.Animator
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v10 = v0;
        v2 = v7.helperTextEnabled; // boolean
        v3 = v7.helperTextView; // android.widget.TextView
        v4 = 2;
        v0 = v14;
        v1 = v10;
        v5 = v15;
        v6 = v16;
        com.google.android.material.textfield.IndicatorViewController.createCaptionAnimators(v0, v1, v2, v3, v4, v5, v6);
        v2 = v7.errorEnabled; // boolean
        v3 = v7.errorView; // android.widget.TextView
        v4 = 1;
        com.google.android.material.textfield.IndicatorViewController.createCaptionAnimators(v0, v1, v2, v3, v4, v5, v6);
        com.google.android.material.animation.AnimatorSetCompat.playTogether(v9, v10);
        // direct: com.google.android.material.textfield.IndicatorViewController.getCaptionViewFromDisplayState -> android.widget.TextView
        result = com.google.android.material.textfield.IndicatorViewController.getCaptionViewFromDisplayState(v14, v15);
        v6 = result;
        v11 = v16;
        // direct: com.google.android.material.textfield.IndicatorViewController.getCaptionViewFromDisplayState -> android.widget.TextView
        result = com.google.android.material.textfield.IndicatorViewController.getCaptionViewFromDisplayState(v14, v11);
        v12 = result;
        v13 = new com.google.android.material.textfield.IndicatorViewController$1();
        v0 = v13;
        v1 = v14;
        v2 = v16;
        v3 = v6;
        v4 = v15;
        v5 = v12;
        com.google.android.material.textfield.IndicatorViewController$1.<init>(v0, v1, v2, v3, v4, v5);
        android.animation.AnimatorSet.addListener(v9, v13);
        android.animation.AnimatorSet.start(v9);
        goto L_00ac;
        v11 = v16;
        com.google.android.material.textfield.IndicatorViewController.setCaptionViewVisibilities(v14, v15, v16);
        v0 = v7.textInputView; // com.google.android.material.textfield.TextInputLayout
        com.google.android.material.textfield.TextInputLayout.updateEditTextBackground(v0);
        v0 = v7.textInputView; // com.google.android.material.textfield.TextInputLayout
        com.google.android.material.textfield.TextInputLayout.updateLabelState(v0, v8);
        v0 = v7.textInputView; // com.google.android.material.textfield.TextInputLayout
        com.google.android.material.textfield.TextInputLayout.updateTextInputBoxState(v0);
        return;
    }

     void method_42703() {
        v6 = this;
        v7 = v13;
        v8 = v14;
        v0 = v6.indicatorArea; // android.widget.LinearLayout
        v1 = 0;
        if (v0 != null) goto L_00aa;
        v0 = v6.captionArea; // android.widget.FrameLayout
        if (v0 != null) goto L_00aa;
        v0 = new android.widget.LinearLayout();
        v2 = v6.context; // android.content.Context
        v0 = /* new android.widget.LinearLayout(v2); */ android.widget.LinearLayout.<init>(v0, v2);
        v6.indicatorArea = v0; // android.widget.LinearLayout
        android.widget.LinearLayout.setOrientation(v0, v1);
        v0 = v6.textInputView; // com.google.android.material.textfield.TextInputLayout
        v2 = v6.indicatorArea; // android.widget.LinearLayout
        v3 = -1;
        v4 = -2;
        com.google.android.material.textfield.TextInputLayout.addView(v0, v2, v3, v4);
        v0 = new android.widget.FrameLayout();
        v2 = v6.context; // android.content.Context
        v0 = /* new android.widget.FrameLayout(v2); */ android.widget.FrameLayout.<init>(v0, v2);
        v6.captionArea = v0; // android.widget.FrameLayout
        v2 = v6.indicatorArea; // android.widget.LinearLayout
        v5 = new android.widget.FrameLayout$LayoutParams();
        v5 = /* new android.widget.FrameLayout$LayoutParams(v4, v4); */ android.widget.FrameLayout$LayoutParams.<init>(v5, v4, v4);
        android.widget.LinearLayout.addView(v2, v0, v3, v5);
        v0 = new androidx.legacy.widget.Space();
        v2 = v6.context; // android.content.Context
        v0 = /* new androidx.legacy.widget.Space(v2); */ androidx.legacy.widget.Space.<init>(v0, v2);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v3 = 1.0f; // 0x3f800000
        v2 = /* new android.widget.LinearLayout$LayoutParams(v1, v1, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v1, v1, v3);
        v3 = v6.indicatorArea; // android.widget.LinearLayout
        android.widget.LinearLayout.addView(v3, v0, v2);
        v3 = v6.textInputView; // com.google.android.material.textfield.TextInputLayout
        // virtual: com.google.android.material.textfield.TextInputLayout.getEditText -> android.widget.EditText
        result = com.google.android.material.textfield.TextInputLayout.getEditText(v3);
        v3 = result;
        if (v3 == null) goto L_00aa;
        com.google.android.material.textfield.IndicatorViewController.adjustIndicatorPadding(v6);
        // virtual: com.google.android.material.textfield.IndicatorViewController.isCaptionView -> boolean
        result = com.google.android.material.textfield.IndicatorViewController.isCaptionView(v6, v8);
        v0 = result;
        if (v0 == null) goto L_00da;
        v0 = v6.captionArea; // android.widget.FrameLayout
        android.widget.FrameLayout.setVisibility(v0, v1);
        v0 = v6.captionArea; // android.widget.FrameLayout
        android.widget.FrameLayout.addView(v0, v7);
        v0 = v6.captionViewsAdded; // int
        v0 = v0 + 1;
        v6.captionViewsAdded = v0; // int
        goto L_00e4;
        v0 = v6.indicatorArea; // android.widget.LinearLayout
        android.widget.LinearLayout.addView(v0, v7, v8);
        v0 = v6.indicatorArea; // android.widget.LinearLayout
        android.widget.LinearLayout.setVisibility(v0, v1);
        v0 = v6.indicatorsAdded; // int
        v0 = v0 + 1;
        v6.indicatorsAdded = v0; // int
        return;
    }

     void method_42704() {
        v4 = this;
        // direct: com.google.android.material.textfield.IndicatorViewController.canAdjustIndicatorPadding -> boolean
        result = com.google.android.material.textfield.IndicatorViewController.canAdjustIndicatorPadding(v4);
        v0 = result;
        if (v0 == null) goto L_0044;
        v0 = v4.indicatorArea; // android.widget.LinearLayout
        v1 = v4.textInputView; // com.google.android.material.textfield.TextInputLayout
        // virtual: com.google.android.material.textfield.TextInputLayout.getEditText -> android.widget.EditText
        result = com.google.android.material.textfield.TextInputLayout.getEditText(v1);
        v1 = result;
        // static: androidx.core.view.ViewCompat.getPaddingStart -> int
        result = androidx.core.view.ViewCompat.getPaddingStart(v1);
        v1 = result;
        v2 = v4.textInputView; // com.google.android.material.textfield.TextInputLayout
        // virtual: com.google.android.material.textfield.TextInputLayout.getEditText -> android.widget.EditText
        result = com.google.android.material.textfield.TextInputLayout.getEditText(v2);
        v2 = result;
        // static: androidx.core.view.ViewCompat.getPaddingEnd -> int
        result = androidx.core.view.ViewCompat.getPaddingEnd(v2);
        v2 = result;
        v3 = 0;
        androidx.core.view.ViewCompat.setPaddingRelative(v0, v1, v3, v2, v3);
        return;
    }

     void method_42706() {
        v1 = this;
        v0 = v1.captionAnimator; // android.animation.Animator
        if (v0 == null) goto L_0012;
        android.animation.Animator.cancel(v0);
        return;
    }

     void method_42710() {
        v1 = this;
        v0 = v1.captionDisplayed; // int
        // direct: com.google.android.material.textfield.IndicatorViewController.isCaptionStateError -> boolean
        result = com.google.android.material.textfield.IndicatorViewController.isCaptionStateError(v1, v0);
        v0 = result;
        return v0;
    }

     void method_42711() {
        v1 = this;
        v0 = v1.captionToShow; // int
        // direct: com.google.android.material.textfield.IndicatorViewController.isCaptionStateError -> boolean
        result = com.google.android.material.textfield.IndicatorViewController.isCaptionStateError(v1, v0);
        v0 = result;
        return v0;
    }

     void method_42713() {
        v1 = this;
        v0 = v1.errorText; // java.lang.CharSequence
        return v0;
    }

     void method_42714() {
        v1 = this;
        v0 = v1.errorView; // android.widget.TextView
        if (v0 == null) goto L_0018;
        // virtual: android.widget.TextView.getCurrentTextColor -> int
        result = android.widget.TextView.getCurrentTextColor(v0);
        v0 = result;
        goto L_001a;
        v0 = -1;
        return v0;
    }

     void method_42715() {
        v1 = this;
        v0 = v1.errorView; // android.widget.TextView
        if (v0 == null) goto L_0018;
        // virtual: android.widget.TextView.getTextColors -> android.content.res.ColorStateList
        result = android.widget.TextView.getTextColors(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

     void method_42716() {
        v1 = this;
        v0 = v1.helperText; // java.lang.CharSequence
        return v0;
    }

     void method_42717() {
        v1 = this;
        v0 = v1.helperTextView; // android.widget.TextView
        if (v0 == null) goto L_0018;
        // virtual: android.widget.TextView.getTextColors -> android.content.res.ColorStateList
        result = android.widget.TextView.getTextColors(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

     void method_42718() {
        v1 = this;
        v0 = v1.helperTextView; // android.widget.TextView
        if (v0 == null) goto L_0018;
        // virtual: android.widget.TextView.getCurrentTextColor -> int
        result = android.widget.TextView.getCurrentTextColor(v0);
        v0 = result;
        goto L_001a;
        v0 = -1;
        return v0;
    }

     void method_42719() {
        v1 = this;
        v0 = v1.captionDisplayed; // int
        // direct: com.google.android.material.textfield.IndicatorViewController.isCaptionStateHelperText -> boolean
        result = com.google.android.material.textfield.IndicatorViewController.isCaptionStateHelperText(v1, v0);
        v0 = result;
        return v0;
    }

     void method_42720() {
        v1 = this;
        v0 = v1.captionToShow; // int
        // direct: com.google.android.material.textfield.IndicatorViewController.isCaptionStateHelperText -> boolean
        result = com.google.android.material.textfield.IndicatorViewController.isCaptionStateHelperText(v1, v0);
        v0 = result;
        return v0;
    }

     void method_42721() {
        v4 = this;
        v0 = 0;
        v4.errorText = v0; // java.lang.CharSequence
        com.google.android.material.textfield.IndicatorViewController.cancelCaptionAnimator(v4);
        v1 = v4.captionDisplayed; // int
        v2 = 1;
        if (v1 != v2) goto L_0042;
        v1 = v4.helperTextEnabled; // boolean
        if (v1 == null) goto L_003c;
        v1 = v4.helperText; // java.lang.CharSequence
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v1);
        v1 = result;
        if (v1 != null) goto L_003c;
        v1 = 2;
        v4.captionToShow = v1; // int
        goto L_0042;
        v1 = 0;
        v4.captionToShow = v1; // int
        v1 = v4.captionDisplayed; // int
        v2 = v4.captionToShow; // int
        v3 = v4.errorView; // android.widget.TextView
        // direct: com.google.android.material.textfield.IndicatorViewController.shouldAnimateCaptionView -> boolean
        result = com.google.android.material.textfield.IndicatorViewController.shouldAnimateCaptionView(v4, v3, v0);
        v0 = result;
        com.google.android.material.textfield.IndicatorViewController.updateCaptionViewsVisibility(v4, v1, v2, v0);
        return;
    }

     void method_42722() {
        v4 = this;
        com.google.android.material.textfield.IndicatorViewController.cancelCaptionAnimator(v4);
        v0 = v4.captionDisplayed; // int
        v1 = 2;
        if (v0 != v1) goto L_001a;
        v1 = 0;
        v4.captionToShow = v1; // int
        v1 = v4.captionToShow; // int
        v2 = v4.helperTextView; // android.widget.TextView
        v3 = 0;
        // direct: com.google.android.material.textfield.IndicatorViewController.shouldAnimateCaptionView -> boolean
        result = com.google.android.material.textfield.IndicatorViewController.shouldAnimateCaptionView(v4, v2, v3);
        v2 = result;
        com.google.android.material.textfield.IndicatorViewController.updateCaptionViewsVisibility(v4, v0, v1, v2);
        return;
    }

     void method_42725() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        if (v2 == null) goto L_0018;
        if (v2 != v0) goto L_0016;
        goto L_0018;
        v0 = 0;
        return v0;
    }

     void method_42726() {
        v1 = this;
        v0 = v1.errorEnabled; // boolean
        return v0;
    }

     void method_42727() {
        v1 = this;
        v0 = v1.helperTextEnabled; // boolean
        return v0;
    }

     void method_42728() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.indicatorArea; // android.widget.LinearLayout
        if (v0 != null) goto L_0016;
        return;
        // virtual: com.google.android.material.textfield.IndicatorViewController.isCaptionView -> boolean
        result = com.google.android.material.textfield.IndicatorViewController.isCaptionView(v2, v4);
        v0 = result;
        if (v0 == null) goto L_004a;
        v0 = v2.captionArea; // android.widget.FrameLayout
        if (v0 == null) goto L_004a;
        v1 = v2.captionViewsAdded; // int
        v1 = v1 + -1;
        v2.captionViewsAdded = v1; // int
        com.google.android.material.textfield.IndicatorViewController.setViewGroupGoneIfEmpty(v2, v0, v1);
        v0 = v2.captionArea; // android.widget.FrameLayout
        android.widget.FrameLayout.removeView(v0, v3);
        goto L_0054;
        v0 = v2.indicatorArea; // android.widget.LinearLayout
        android.widget.LinearLayout.removeView(v0, v3);
        v0 = v2.indicatorsAdded; // int
        v0 = v0 + -1;
        v2.indicatorsAdded = v0; // int
        v1 = v2.indicatorArea; // android.widget.LinearLayout
        com.google.android.material.textfield.IndicatorViewController.setViewGroupGoneIfEmpty(v2, v1, v0);
        return;
    }

     void method_42730() {
        v3 = this;
        v4 = v9;
        v0 = v3.errorEnabled; // boolean
        if (v0 != v4) goto L_0012;
        return;
        com.google.android.material.textfield.IndicatorViewController.cancelCaptionAnimator(v3);
        v0 = 0;
        if (v4 == null) goto L_007c;
        v1 = new androidx.appcompat.widget.AppCompatTextView();
        v2 = v3.context; // android.content.Context
        v1 = /* new androidx.appcompat.widget.AppCompatTextView(v2); */ androidx.appcompat.widget.AppCompatTextView.<init>(v1, v2);
        v3.errorView = v1; // android.widget.TextView
        v2 = com.google.android.material.R$id.textinput_error; // static int
        android.widget.TextView.setId(v1, v2);
        v1 = v3.typeface; // android.graphics.Typeface
        if (v1 == null) goto L_004c;
        v2 = v3.errorView; // android.widget.TextView
        android.widget.TextView.setTypeface(v2, v1);
        v1 = v3.errorTextAppearance; // int
        com.google.android.material.textfield.IndicatorViewController.setErrorTextAppearance(v3, v1);
        v1 = v3.errorView; // android.widget.TextView
        v2 = 4;
        android.widget.TextView.setVisibility(v1, v2);
        v1 = v3.errorView; // android.widget.TextView
        v2 = 1;
        androidx.core.view.ViewCompat.setAccessibilityLiveRegion(v1, v2);
        v1 = v3.errorView; // android.widget.TextView
        com.google.android.material.textfield.IndicatorViewController.addIndicator(v3, v1, v0);
        goto L_00a6;
        com.google.android.material.textfield.IndicatorViewController.hideError(v3);
        v1 = v3.errorView; // android.widget.TextView
        com.google.android.material.textfield.IndicatorViewController.removeIndicator(v3, v1, v0);
        v0 = 0;
        v3.errorView = v0; // android.widget.TextView
        v0 = v3.textInputView; // com.google.android.material.textfield.TextInputLayout
        com.google.android.material.textfield.TextInputLayout.updateEditTextBackground(v0);
        v0 = v3.textInputView; // com.google.android.material.textfield.TextInputLayout
        com.google.android.material.textfield.TextInputLayout.updateTextInputBoxState(v0);
        v3.errorEnabled = v4; // boolean
        return;
    }

     void method_42731() {
        v2 = this;
        v3 = v8;
        v2.errorTextAppearance = v3; // int
        v0 = v2.errorView; // android.widget.TextView
        if (v0 == null) goto L_001e;
        v1 = v2.textInputView; // com.google.android.material.textfield.TextInputLayout
        com.google.android.material.textfield.TextInputLayout.setTextAppearanceCompatWithErrorFallback(v1, v0, v3);
        return;
    }

     void method_42732() {
        v1 = this;
        v2 = v7;
        v0 = v1.errorView; // android.widget.TextView
        if (v0 == null) goto L_0016;
        android.widget.TextView.setTextColor(v0, v2);
        return;
    }

     void method_42733() {
        v1 = this;
        v2 = v7;
        v1.helperTextTextAppearance = v2; // int
        v0 = v1.helperTextView; // android.widget.TextView
        if (v0 == null) goto L_001a;
        androidx.core.widget.TextViewCompat.setTextAppearance(v0, v2);
        return;
    }

     void method_42734() {
        v3 = this;
        v4 = v9;
        v0 = v3.helperTextEnabled; // boolean
        if (v0 != v4) goto L_0012;
        return;
        com.google.android.material.textfield.IndicatorViewController.cancelCaptionAnimator(v3);
        v0 = 1;
        if (v4 == null) goto L_007a;
        v1 = new androidx.appcompat.widget.AppCompatTextView();
        v2 = v3.context; // android.content.Context
        v1 = /* new androidx.appcompat.widget.AppCompatTextView(v2); */ androidx.appcompat.widget.AppCompatTextView.<init>(v1, v2);
        v3.helperTextView = v1; // android.widget.TextView
        v2 = com.google.android.material.R$id.textinput_helper_text; // static int
        android.widget.TextView.setId(v1, v2);
        v1 = v3.typeface; // android.graphics.Typeface
        if (v1 == null) goto L_004c;
        v2 = v3.helperTextView; // android.widget.TextView
        android.widget.TextView.setTypeface(v2, v1);
        v1 = v3.helperTextView; // android.widget.TextView
        v2 = 4;
        android.widget.TextView.setVisibility(v1, v2);
        v1 = v3.helperTextView; // android.widget.TextView
        androidx.core.view.ViewCompat.setAccessibilityLiveRegion(v1, v0);
        v1 = v3.helperTextTextAppearance; // int
        com.google.android.material.textfield.IndicatorViewController.setHelperTextAppearance(v3, v1);
        v1 = v3.helperTextView; // android.widget.TextView
        com.google.android.material.textfield.IndicatorViewController.addIndicator(v3, v1, v0);
        goto L_00a4;
        com.google.android.material.textfield.IndicatorViewController.hideHelperText(v3);
        v1 = v3.helperTextView; // android.widget.TextView
        com.google.android.material.textfield.IndicatorViewController.removeIndicator(v3, v1, v0);
        v0 = 0;
        v3.helperTextView = v0; // android.widget.TextView
        v0 = v3.textInputView; // com.google.android.material.textfield.TextInputLayout
        com.google.android.material.textfield.TextInputLayout.updateEditTextBackground(v0);
        v0 = v3.textInputView; // com.google.android.material.textfield.TextInputLayout
        com.google.android.material.textfield.TextInputLayout.updateTextInputBoxState(v0);
        v3.helperTextEnabled = v4; // boolean
        return;
    }

     void method_42735() {
        v1 = this;
        v2 = v7;
        v0 = v1.helperTextView; // android.widget.TextView
        if (v0 == null) goto L_0016;
        android.widget.TextView.setTextColor(v0, v2);
        return;
    }

     void method_42737() {
        v1 = this;
        v2 = v7;
        v0 = v1.typeface; // android.graphics.Typeface
        if (v2 == v0) goto L_0028;
        v1.typeface = v2; // android.graphics.Typeface
        v0 = v1.errorView; // android.widget.TextView
        com.google.android.material.textfield.IndicatorViewController.setTextViewTypeface(v1, v0, v2);
        v0 = v1.helperTextView; // android.widget.TextView
        com.google.android.material.textfield.IndicatorViewController.setTextViewTypeface(v1, v0, v2);
        return;
    }

     void method_42740() {
        v3 = this;
        v4 = v9;
        com.google.android.material.textfield.IndicatorViewController.cancelCaptionAnimator(v3);
        v3.errorText = v4; // java.lang.CharSequence
        v0 = v3.errorView; // android.widget.TextView
        android.widget.TextView.setText(v0, v4);
        v0 = v3.captionDisplayed; // int
        v1 = 1;
        if (v0 == v1) goto L_002a;
        v3.captionToShow = v1; // int
        v1 = v3.captionToShow; // int
        v2 = v3.errorView; // android.widget.TextView
        // direct: com.google.android.material.textfield.IndicatorViewController.shouldAnimateCaptionView -> boolean
        result = com.google.android.material.textfield.IndicatorViewController.shouldAnimateCaptionView(v3, v2, v4);
        v2 = result;
        com.google.android.material.textfield.IndicatorViewController.updateCaptionViewsVisibility(v3, v0, v1, v2);
        return;
    }

     void method_42741() {
        v3 = this;
        v4 = v9;
        com.google.android.material.textfield.IndicatorViewController.cancelCaptionAnimator(v3);
        v3.helperText = v4; // java.lang.CharSequence
        v0 = v3.helperTextView; // android.widget.TextView
        android.widget.TextView.setText(v0, v4);
        v0 = v3.captionDisplayed; // int
        v1 = 2;
        if (v0 == v1) goto L_002a;
        v3.captionToShow = v1; // int
        v1 = v3.captionToShow; // int
        v2 = v3.helperTextView; // android.widget.TextView
        // direct: com.google.android.material.textfield.IndicatorViewController.shouldAnimateCaptionView -> boolean
        result = com.google.android.material.textfield.IndicatorViewController.shouldAnimateCaptionView(v3, v2, v4);
        v2 = result;
        com.google.android.material.textfield.IndicatorViewController.updateCaptionViewsVisibility(v3, v0, v1, v2);
        return;
    }

}
