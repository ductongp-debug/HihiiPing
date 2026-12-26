package com.google.android.material.textfield;

// Decompiled from: Lcom/google/android/material/textfield/TextInputLayout;
public class TextInputLayout extends android.widget.LinearLayout {

    // --- Static Fields ---
    public static final int BOX_BACKGROUND_FILLED;
    public static final int BOX_BACKGROUND_NONE;
    public static final int BOX_BACKGROUND_OUTLINE;
    private static final int INVALID_MAX_LENGTH;
    private static final int LABEL_SCALE_ANIMATION_DURATION;
    private static java.lang.String LOG_TAG;

    // --- Instance Fields ---
    private android.animation.ValueAnimator animator;
    private android.graphics.drawable.GradientDrawable boxBackground;
    private int boxBackgroundColor;
    private int boxBackgroundMode;
    private final int boxBottomOffsetPx;
    private final int boxCollapsedPaddingTopPx;
    private float boxCornerRadiusBottomEnd;
    private float boxCornerRadiusBottomStart;
    private float boxCornerRadiusTopEnd;
    private float boxCornerRadiusTopStart;
    private final int boxLabelCutoutPaddingPx;
    private int boxStrokeColor;
    private final int boxStrokeWidthDefaultPx;
    private final int boxStrokeWidthFocusedPx;
    private int boxStrokeWidthPx;
    final com.google.android.material.internal.CollapsingTextHelper collapsingTextHelper;
     boolean counterEnabled;
    private int counterMaxLength;
    private final int counterOverflowTextAppearance;
    private boolean counterOverflowed;
    private final int counterTextAppearance;
    private android.widget.TextView counterView;
    private android.content.res.ColorStateList defaultHintTextColor;
    private final int defaultStrokeColor;
    private final int disabledColor;
     android.widget.EditText editText;
    private android.graphics.drawable.Drawable editTextOriginalDrawable;
    private int focusedStrokeColor;
    private android.content.res.ColorStateList focusedTextColor;
    private boolean hasPasswordToggleTintList;
    private boolean hasPasswordToggleTintMode;
    private boolean hasReconstructedEditTextBackground;
    private java.lang.CharSequence hint;
    private boolean hintAnimationEnabled;
    private boolean hintEnabled;
    private boolean hintExpanded;
    private final int hoveredStrokeColor;
    private boolean inDrawableStateChanged;
    private final com.google.android.material.textfield.IndicatorViewController indicatorViewController;
    private final android.widget.FrameLayout inputFrame;
    private boolean isProvidingHint;
    private android.graphics.drawable.Drawable originalEditTextEndDrawable;
    private java.lang.CharSequence originalHint;
    private java.lang.CharSequence passwordToggleContentDesc;
    private android.graphics.drawable.Drawable passwordToggleDrawable;
    private android.graphics.drawable.Drawable passwordToggleDummyDrawable;
    private boolean passwordToggleEnabled;
    private android.content.res.ColorStateList passwordToggleTintList;
    private android.graphics.PorterDuff$Mode passwordToggleTintMode;
    private com.google.android.material.internal.CheckableImageButton passwordToggleView;
    private boolean passwordToggledVisible;
    private boolean restoringSavedState;
    private final android.graphics.Rect tmpRect;
    private final android.graphics.RectF tmpRectF;
    private android.graphics.Typeface typeface;

    static {
        v0 = "TextInputLayout";
        com.google.android.material.textfield.TextInputLayout.LOG_TAG = v0; // static java.lang.String
        return;
    }

    public void TextInputLayout(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.textfield.TextInputLayout(v2, v0); */ com.google.android.material.textfield.TextInputLayout.<init>(v1, v2, v0);
        return;
    }

    public void TextInputLayout(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = com.google.android.material.R$attr.textInputStyle; // static int
        v1 = /* new com.google.android.material.textfield.TextInputLayout(v2, v3, v0); */ com.google.android.material.textfield.TextInputLayout.<init>(v1, v2, v3, v0);
        return;
    }

    public void TextInputLayout(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v15 = this;
        v16 = p0;
        v17 = p1;
        v18 = p2;
        v0 = v15;
        v7 = v16;
        android.widget.LinearLayout.<init>(v15, v16, v17, v18);
        v1 = new com.google.android.material.textfield.IndicatorViewController();
        v1 = /* new com.google.android.material.textfield.IndicatorViewController(v15); */ com.google.android.material.textfield.IndicatorViewController.<init>(v1, v15);
        v0.indicatorViewController = v1; // com.google.android.material.textfield.IndicatorViewController
        v1 = new android.graphics.Rect();
        v1 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v1);
        v0.tmpRect = v1; // android.graphics.Rect
        v1 = new android.graphics.RectF();
        v1 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v1);
        v0.tmpRectF = v1; // android.graphics.RectF
        v1 = new com.google.android.material.internal.CollapsingTextHelper();
        v1 = /* new com.google.android.material.internal.CollapsingTextHelper(v15); */ com.google.android.material.internal.CollapsingTextHelper.<init>(v1, v15);
        v0.collapsingTextHelper = v1; // com.google.android.material.internal.CollapsingTextHelper
        v8 = 1;
        com.google.android.material.textfield.TextInputLayout.setOrientation(v15, v8);
        v9 = 0;
        com.google.android.material.textfield.TextInputLayout.setWillNotDraw(v15, v9);
        com.google.android.material.textfield.TextInputLayout.setAddStatesFromChildren(v15, v8);
        v2 = new android.widget.FrameLayout();
        v2 = /* new android.widget.FrameLayout(v7); */ android.widget.FrameLayout.<init>(v2, v7);
        v0.inputFrame = v2; // android.widget.FrameLayout
        android.widget.FrameLayout.setAddStatesFromChildren(v2, v8);
        com.google.android.material.textfield.TextInputLayout.addView(v15, v2);
        v2 = com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR; // static android.animation.TimeInterpolator
        com.google.android.material.internal.CollapsingTextHelper.setTextSizeInterpolator(v1, v2);
        v2 = com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR; // static android.animation.TimeInterpolator
        com.google.android.material.internal.CollapsingTextHelper.setPositionInterpolator(v1, v2);
        v2 = 8388659;
        com.google.android.material.internal.CollapsingTextHelper.setCollapsedTextGravity(v1, v2);
        v3 = com.google.android.material.R$styleable.TextInputLayout; // static int[]
        v5 = com.google.android.material.R$style.Widget_Design_TextInputLayout; // static int
        v6 = new int[v9];
        v1 = v16;
        v2 = v17;
        v4 = v18;
        result = com.google.android.material.internal.ThemeEnforcement.obtainTintedStyledAttributes(v1, v2, v3, v4, v5, v6); // androidx.appcompat.widget.TintTypedArray
        v1 = result;
        v2 = com.google.android.material.R$styleable.TextInputLayout_hintEnabled; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getBoolean -> boolean
        result = androidx.appcompat.widget.TintTypedArray.getBoolean(v1, v2, v8);
        v2 = result;
        v0.hintEnabled = v2; // boolean
        v2 = com.google.android.material.R$styleable.TextInputLayout_android_hint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getText -> java.lang.CharSequence
        result = androidx.appcompat.widget.TintTypedArray.getText(v1, v2);
        v2 = result;
        com.google.android.material.textfield.TextInputLayout.setHint(v15, v2);
        v2 = com.google.android.material.R$styleable.TextInputLayout_hintAnimationEnabled; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getBoolean -> boolean
        result = androidx.appcompat.widget.TintTypedArray.getBoolean(v1, v2, v8);
        v2 = result;
        v0.hintAnimationEnabled = v2; // boolean
        result = android.content.Context.getResources(v16); // android.content.res.Resources
        v2 = result;
        v3 = com.google.android.material.R$dimen.mtrl_textinput_box_bottom_offset; // static int
        // virtual: android.content.res.Resources.getDimensionPixelOffset -> int
        result = android.content.res.Resources.getDimensionPixelOffset(v2, v3);
        v2 = result;
        v0.boxBottomOffsetPx = v2; // int
        result = android.content.Context.getResources(v16); // android.content.res.Resources
        v2 = result;
        v3 = com.google.android.material.R$dimen.mtrl_textinput_box_label_cutout_padding; // static int
        // virtual: android.content.res.Resources.getDimensionPixelOffset -> int
        result = android.content.res.Resources.getDimensionPixelOffset(v2, v3);
        v2 = result;
        v0.boxLabelCutoutPaddingPx = v2; // int
        v2 = com.google.android.material.R$styleable.TextInputLayout_boxCollapsedPaddingTop; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset(v1, v2, v9);
        v2 = result;
        v0.boxCollapsedPaddingTopPx = v2; // int
        v2 = com.google.android.material.R$styleable.TextInputLayout_boxCornerRadiusTopStart; // static int
        v3 = 0;
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimension -> float
        result = androidx.appcompat.widget.TintTypedArray.getDimension(v1, v2, v3);
        v2 = result;
        v0.boxCornerRadiusTopStart = v2; // float
        v2 = com.google.android.material.R$styleable.TextInputLayout_boxCornerRadiusTopEnd; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimension -> float
        result = androidx.appcompat.widget.TintTypedArray.getDimension(v1, v2, v3);
        v2 = result;
        v0.boxCornerRadiusTopEnd = v2; // float
        v2 = com.google.android.material.R$styleable.TextInputLayout_boxCornerRadiusBottomEnd; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimension -> float
        result = androidx.appcompat.widget.TintTypedArray.getDimension(v1, v2, v3);
        v2 = result;
        v0.boxCornerRadiusBottomEnd = v2; // float
        v2 = com.google.android.material.R$styleable.TextInputLayout_boxCornerRadiusBottomStart; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimension -> float
        result = androidx.appcompat.widget.TintTypedArray.getDimension(v1, v2, v3);
        v2 = result;
        v0.boxCornerRadiusBottomStart = v2; // float
        v2 = com.google.android.material.R$styleable.TextInputLayout_boxBackgroundColor; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColor -> int
        result = androidx.appcompat.widget.TintTypedArray.getColor(v1, v2, v9);
        v2 = result;
        v0.boxBackgroundColor = v2; // int
        v2 = com.google.android.material.R$styleable.TextInputLayout_boxStrokeColor; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColor -> int
        result = androidx.appcompat.widget.TintTypedArray.getColor(v1, v2, v9);
        v2 = result;
        v0.focusedStrokeColor = v2; // int
        result = android.content.Context.getResources(v16); // android.content.res.Resources
        v2 = result;
        v3 = com.google.android.material.R$dimen.mtrl_textinput_box_stroke_width_default; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v2, v3);
        v2 = result;
        v0.boxStrokeWidthDefaultPx = v2; // int
        result = android.content.Context.getResources(v16); // android.content.res.Resources
        v3 = result;
        v4 = com.google.android.material.R$dimen.mtrl_textinput_box_stroke_width_focused; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v3, v4);
        v3 = result;
        v0.boxStrokeWidthFocusedPx = v3; // int
        v0.boxStrokeWidthPx = v2; // int
        v2 = com.google.android.material.R$styleable.TextInputLayout_boxBackgroundMode; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getInt -> int
        result = androidx.appcompat.widget.TintTypedArray.getInt(v1, v2, v9);
        v2 = result;
        com.google.android.material.textfield.TextInputLayout.setBoxBackgroundMode(v15, v2);
        v3 = com.google.android.material.R$styleable.TextInputLayout_android_textColorHint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v1, v3);
        v3 = result;
        if (v3 == null) goto L_020a;
        v3 = com.google.android.material.R$styleable.TextInputLayout_android_textColorHint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.TintTypedArray.getColorStateList(v1, v3);
        v3 = result;
        v0.focusedTextColor = v3; // android.content.res.ColorStateList
        v0.defaultHintTextColor = v3; // android.content.res.ColorStateList
        v3 = com.google.android.material.R$color.mtrl_textinput_default_box_stroke_color; // static int
        // static: androidx.core.content.ContextCompat.getColor -> int
        result = androidx.core.content.ContextCompat.getColor(v7, v3);
        v3 = result;
        v0.defaultStrokeColor = v3; // int
        v3 = com.google.android.material.R$color.mtrl_textinput_disabled_color; // static int
        // static: androidx.core.content.ContextCompat.getColor -> int
        result = androidx.core.content.ContextCompat.getColor(v7, v3);
        v3 = result;
        v0.disabledColor = v3; // int
        v3 = com.google.android.material.R$color.mtrl_textinput_hovered_box_stroke_color; // static int
        // static: androidx.core.content.ContextCompat.getColor -> int
        result = androidx.core.content.ContextCompat.getColor(v7, v3);
        v3 = result;
        v0.hoveredStrokeColor = v3; // int
        v3 = com.google.android.material.R$styleable.TextInputLayout_hintTextAppearance; // static int
        v4 = -1;
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v1, v3, v4);
        v3 = result;
        if (v3 == v4) goto L_025e;
        v5 = com.google.android.material.R$styleable.TextInputLayout_hintTextAppearance; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v1, v5, v9);
        v5 = result;
        com.google.android.material.textfield.TextInputLayout.setHintTextAppearance(v15, v5);
        v5 = com.google.android.material.R$styleable.TextInputLayout_errorTextAppearance; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v1, v5, v9);
        v5 = result;
        v6 = com.google.android.material.R$styleable.TextInputLayout_errorEnabled; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getBoolean -> boolean
        result = androidx.appcompat.widget.TintTypedArray.getBoolean(v1, v6, v9);
        v6 = result;
        v10 = com.google.android.material.R$styleable.TextInputLayout_helperTextTextAppearance; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v1, v10, v9);
        v10 = result;
        v11 = com.google.android.material.R$styleable.TextInputLayout_helperTextEnabled; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getBoolean -> boolean
        result = androidx.appcompat.widget.TintTypedArray.getBoolean(v1, v11, v9);
        v11 = result;
        v12 = com.google.android.material.R$styleable.TextInputLayout_helperText; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getText -> java.lang.CharSequence
        result = androidx.appcompat.widget.TintTypedArray.getText(v1, v12);
        v12 = result;
        v13 = com.google.android.material.R$styleable.TextInputLayout_counterEnabled; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getBoolean -> boolean
        result = androidx.appcompat.widget.TintTypedArray.getBoolean(v1, v13, v9);
        v13 = result;
        v14 = com.google.android.material.R$styleable.TextInputLayout_counterMaxLength; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getInt -> int
        result = androidx.appcompat.widget.TintTypedArray.getInt(v1, v14, v4);
        v14 = result;
        com.google.android.material.textfield.TextInputLayout.setCounterMaxLength(v15, v14);
        v14 = com.google.android.material.R$styleable.TextInputLayout_counterTextAppearance; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v1, v14, v9);
        v14 = result;
        v0.counterTextAppearance = v14; // int
        v14 = com.google.android.material.R$styleable.TextInputLayout_counterOverflowTextAppearance; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v1, v14, v9);
        v14 = result;
        v0.counterOverflowTextAppearance = v14; // int
        v14 = com.google.android.material.R$styleable.TextInputLayout_passwordToggleEnabled; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getBoolean -> boolean
        result = androidx.appcompat.widget.TintTypedArray.getBoolean(v1, v14, v9);
        v9 = result;
        v0.passwordToggleEnabled = v9; // boolean
        v9 = com.google.android.material.R$styleable.TextInputLayout_passwordToggleDrawable; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v1, v9);
        v9 = result;
        v0.passwordToggleDrawable = v9; // android.graphics.drawable.Drawable
        v9 = com.google.android.material.R$styleable.TextInputLayout_passwordToggleContentDescription; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getText -> java.lang.CharSequence
        result = androidx.appcompat.widget.TintTypedArray.getText(v1, v9);
        v9 = result;
        v0.passwordToggleContentDesc = v9; // java.lang.CharSequence
        v9 = com.google.android.material.R$styleable.TextInputLayout_passwordToggleTint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v1, v9);
        v9 = result;
        if (v9 == null) goto L_032c;
        v0.hasPasswordToggleTintList = v8; // boolean
        v9 = com.google.android.material.R$styleable.TextInputLayout_passwordToggleTint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.TintTypedArray.getColorStateList(v1, v9);
        v9 = result;
        v0.passwordToggleTintList = v9; // android.content.res.ColorStateList
        v9 = com.google.android.material.R$styleable.TextInputLayout_passwordToggleTintMode; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v1, v9);
        v9 = result;
        if (v9 == null) goto L_035a;
        v0.hasPasswordToggleTintMode = v8; // boolean
        v8 = com.google.android.material.R$styleable.TextInputLayout_passwordToggleTintMode; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getInt -> int
        result = androidx.appcompat.widget.TintTypedArray.getInt(v1, v8, v4);
        v4 = result;
        v8 = 0;
        // static: com.google.android.material.internal.ViewUtils.parseTintMode -> android.graphics.PorterDuff$Mode
        result = com.google.android.material.internal.ViewUtils.parseTintMode(v4, v8);
        v4 = result;
        v0.passwordToggleTintMode = v4; // android.graphics.PorterDuff$Mode
        androidx.appcompat.widget.TintTypedArray.recycle(v1);
        com.google.android.material.textfield.TextInputLayout.setHelperTextEnabled(v15, v11);
        com.google.android.material.textfield.TextInputLayout.setHelperText(v15, v12);
        com.google.android.material.textfield.TextInputLayout.setHelperTextTextAppearance(v15, v10);
        com.google.android.material.textfield.TextInputLayout.setErrorEnabled(v15, v6);
        com.google.android.material.textfield.TextInputLayout.setErrorTextAppearance(v15, v5);
        com.google.android.material.textfield.TextInputLayout.setCounterEnabled(v15, v13);
        com.google.android.material.textfield.TextInputLayout.applyPasswordToggleTint(v15);
        v4 = 2;
        androidx.core.view.ViewCompat.setImportantForAccessibility(v15, v4);
        return;
    }

    static boolean access$000(com.google.android.material.textfield.TextInputLayout p0) {
        v1 = p0;
        v0 = v1.restoringSavedState; // boolean
        return v0;
    }

    private void applyBoxAttributes() {
        v3 = this;
        v0 = v3.boxBackground; // android.graphics.drawable.GradientDrawable
        if (v0 != null) goto L_000e;
        return;
        com.google.android.material.textfield.TextInputLayout.setBoxAttributes(v3);
        v0 = v3.editText; // android.widget.EditText
        if (v0 == null) goto L_004e;
        v1 = v3.boxBackgroundMode; // int
        v2 = 2;
        if (v1 != v2) goto L_004e;
        // virtual: android.widget.EditText.getBackground -> android.graphics.drawable.Drawable
        result = android.widget.EditText.getBackground(v0);
        v0 = result;
        if (v0 == null) goto L_0042;
        v0 = v3.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getBackground -> android.graphics.drawable.Drawable
        result = android.widget.EditText.getBackground(v0);
        v0 = result;
        v3.editTextOriginalDrawable = v0; // android.graphics.drawable.Drawable
        v0 = v3.editText; // android.widget.EditText
        v1 = 0;
        androidx.core.view.ViewCompat.setBackground(v0, v1);
        v0 = v3.editText; // android.widget.EditText
        if (v0 == null) goto L_006e;
        v1 = v3.boxBackgroundMode; // int
        v2 = 1;
        if (v1 != v2) goto L_006e;
        v1 = v3.editTextOriginalDrawable; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_006e;
        androidx.core.view.ViewCompat.setBackground(v0, v1);
        v0 = v3.boxStrokeWidthPx; // int
        v1 = -1;
        if (v0 <= v1) goto L_008a;
        v1 = v3.boxStrokeColor; // int
        if (v1 == null) goto L_008a;
        v2 = v3.boxBackground; // android.graphics.drawable.GradientDrawable
        android.graphics.drawable.GradientDrawable.setStroke(v2, v0, v1);
        v0 = v3.boxBackground; // android.graphics.drawable.GradientDrawable
        // direct: com.google.android.material.textfield.TextInputLayout.getCornerRadiiAsArray -> float[]
        result = com.google.android.material.textfield.TextInputLayout.getCornerRadiiAsArray(v3);
        v1 = result;
        android.graphics.drawable.GradientDrawable.setCornerRadii(v0, v1);
        v0 = v3.boxBackground; // android.graphics.drawable.GradientDrawable
        v1 = v3.boxBackgroundColor; // int
        android.graphics.drawable.GradientDrawable.setColor(v0, v1);
        com.google.android.material.textfield.TextInputLayout.invalidate(v3);
        return;
    }

    private void applyCutoutPadding(android.graphics.RectF p0) {
        v2 = this;
        v3 = p0;
        v0 = v3.left; // float
        v1 = v2.boxLabelCutoutPaddingPx; // int
        v1 = (float) v1;
        v0 -= v1;
        v3.left = v0; // float
        v0 = v3.top; // float
        v1 = v2.boxLabelCutoutPaddingPx; // int
        v1 = (float) v1;
        v0 -= v1;
        v3.top = v0; // float
        v0 = v3.right; // float
        v1 = v2.boxLabelCutoutPaddingPx; // int
        v1 = (float) v1;
        v0 += v1;
        v3.right = v0; // float
        v0 = v3.bottom; // float
        v1 = v2.boxLabelCutoutPaddingPx; // int
        v1 = (float) v1;
        v0 += v1;
        v3.bottom = v0; // float
        return;
    }

    private void applyPasswordToggleTint() {
        v2 = this;
        v0 = v2.passwordToggleDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_007a;
        v1 = v2.hasPasswordToggleTintList; // boolean
        if (v1 != null) goto L_001c;
        v1 = v2.hasPasswordToggleTintMode; // boolean
        if (v1 == null) goto L_007a;
        // static: androidx.core.graphics.drawable.DrawableCompat.wrap -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.DrawableCompat.wrap(v0);
        v0 = result;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v0);
        v0 = result;
        v2.passwordToggleDrawable = v0; // android.graphics.drawable.Drawable
        v1 = v2.hasPasswordToggleTintList; // boolean
        if (v1 == null) goto L_0042;
        v1 = v2.passwordToggleTintList; // android.content.res.ColorStateList
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v1);
        v0 = v2.hasPasswordToggleTintMode; // boolean
        if (v0 == null) goto L_0058;
        v0 = v2.passwordToggleDrawable; // android.graphics.drawable.Drawable
        v1 = v2.passwordToggleTintMode; // android.graphics.PorterDuff$Mode
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(v0, v1);
        v0 = v2.passwordToggleView; // com.google.android.material.internal.CheckableImageButton
        if (v0 == null) goto L_007a;
        // virtual: com.google.android.material.internal.CheckableImageButton.getDrawable -> android.graphics.drawable.Drawable
        result = com.google.android.material.internal.CheckableImageButton.getDrawable(v0);
        v0 = result;
        v1 = v2.passwordToggleDrawable; // android.graphics.drawable.Drawable
        if (v0 == v1) goto L_007a;
        v0 = v2.passwordToggleView; // com.google.android.material.internal.CheckableImageButton
        com.google.android.material.internal.CheckableImageButton.setImageDrawable(v0, v1);
        return;
    }

    private void assignBoxBackgroundByMode() {
        v2 = this;
        v0 = v2.boxBackgroundMode; // int
        if (v0 != null) goto L_0016;
        v0 = 0;
        v2.boxBackground = v0; // android.graphics.drawable.GradientDrawable
        goto L_005c;
        v1 = 2;
        if (v0 != v1) goto L_0042;
        v0 = v2.hintEnabled; // boolean
        if (v0 == null) goto L_0042;
        v0 = v2.boxBackground; // android.graphics.drawable.GradientDrawable
        v0 = (v0 instanceof com.google.android.material.textfield.CutoutDrawable) ? 1 : 0;
        if (v0 != null) goto L_0042;
        v0 = new com.google.android.material.textfield.CutoutDrawable();
        v0 = /* new com.google.android.material.textfield.CutoutDrawable(); */ com.google.android.material.textfield.CutoutDrawable.<init>(v0);
        v2.boxBackground = v0; // android.graphics.drawable.GradientDrawable
        goto L_005c;
        v0 = v2.boxBackground; // android.graphics.drawable.GradientDrawable
        v0 = (v0 instanceof android.graphics.drawable.GradientDrawable) ? 1 : 0;
        if (v0 != null) goto L_005c;
        v0 = new android.graphics.drawable.GradientDrawable();
        v0 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v0);
        v2.boxBackground = v0; // android.graphics.drawable.GradientDrawable
        return;
    }

    private int calculateBoxBackgroundTop() {
        v3 = this;
        v0 = v3.editText; // android.widget.EditText
        v1 = 0;
        if (v0 != null) goto L_0010;
        return v1;
        v2 = v3.boxBackgroundMode; // int
        switch (v2) { /* packed/sparse-switch */ }
        return v1;
        // virtual: android.widget.EditText.getTop -> int
        result = android.widget.EditText.getTop(v0);
        v0 = result;
        // direct: com.google.android.material.textfield.TextInputLayout.calculateLabelMarginTop -> int
        result = com.google.android.material.textfield.TextInputLayout.calculateLabelMarginTop(v3);
        v1 = result;
        v0 += v1;
        return v0;
        // virtual: android.widget.EditText.getTop -> int
        result = android.widget.EditText.getTop(v0);
        v0 = result;
        return v0;
        v0 = v1;
        return;
        v0 = v0;
    }

    private int calculateCollapsedTextTopBounds() {
        v2 = this;
        v0 = v2.boxBackgroundMode; // int
        switch (v0) { /* packed/sparse-switch */ }
        // virtual: com.google.android.material.textfield.TextInputLayout.getPaddingTop -> int
        result = com.google.android.material.textfield.TextInputLayout.getPaddingTop(v2);
        v0 = result;
        return v0;
        // direct: com.google.android.material.textfield.TextInputLayout.getBoxBackground -> android.graphics.drawable.Drawable
        result = com.google.android.material.textfield.TextInputLayout.getBoxBackground(v2);
        v0 = result;
        // virtual: android.graphics.drawable.Drawable.getBounds -> android.graphics.Rect
        result = android.graphics.drawable.Drawable.getBounds(v0);
        v0 = result;
        v0 = v0.top; // int
        // direct: com.google.android.material.textfield.TextInputLayout.calculateLabelMarginTop -> int
        result = com.google.android.material.textfield.TextInputLayout.calculateLabelMarginTop(v2);
        v1 = result;
        v0 -= v1;
        return v0;
        // direct: com.google.android.material.textfield.TextInputLayout.getBoxBackground -> android.graphics.drawable.Drawable
        result = com.google.android.material.textfield.TextInputLayout.getBoxBackground(v2);
        v0 = result;
        // virtual: android.graphics.drawable.Drawable.getBounds -> android.graphics.Rect
        result = android.graphics.drawable.Drawable.getBounds(v0);
        v0 = result;
        v0 = v0.top; // int
        v1 = v2.boxCollapsedPaddingTopPx; // int
        v0 += v1;
        return v0;
        v0 = v1;
        v0 = 1970324837498880L;
    }

    private int calculateLabelMarginTop() {
        v2 = this;
        v0 = v2.hintEnabled; // boolean
        v1 = 0;
        if (v0 != null) goto L_0010;
        return v1;
        v0 = v2.boxBackgroundMode; // int
        switch (v0) { /* packed/sparse-switch */ }
        return v1;
        v0 = v2.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        // virtual: com.google.android.material.internal.CollapsingTextHelper.getCollapsedTextHeight -> float
        result = com.google.android.material.internal.CollapsingTextHelper.getCollapsedTextHeight(v0);
        v0 = result;
        v1 = 2.0f; // 0x40000000
        v0 /= v1;
        v0 = (int) v0;
        return v0;
        v0 = v2.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        // virtual: com.google.android.material.internal.CollapsingTextHelper.getCollapsedTextHeight -> float
        result = com.google.android.material.internal.CollapsingTextHelper.getCollapsedTextHeight(v0);
        v0 = result;
        v0 = (int) v0;
        return v0;
        v0 = v0;
        return v0;
        return v0;
        v0 = v0;
    }

    private void closeCutout() {
        v1 = this;
        // direct: com.google.android.material.textfield.TextInputLayout.cutoutEnabled -> boolean
        result = com.google.android.material.textfield.TextInputLayout.cutoutEnabled(v1);
        v0 = result;
        if (v0 == null) goto L_001e;
        v0 = v1.boxBackground; // android.graphics.drawable.GradientDrawable
        v0 = (com.google.android.material.textfield.CutoutDrawable) v0;
        com.google.android.material.textfield.CutoutDrawable.removeCutout(v0);
        return;
    }

    private void collapseHint(boolean p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.animator; // android.animation.ValueAnimator
        if (v0 == null) goto L_0026;
        // virtual: android.animation.ValueAnimator.isRunning -> boolean
        result = android.animation.ValueAnimator.isRunning(v0);
        v0 = result;
        if (v0 == null) goto L_0026;
        v0 = v2.animator; // android.animation.ValueAnimator
        android.animation.ValueAnimator.cancel(v0);
        v0 = 1.0f; // 0x3f800000
        if (v3 == null) goto L_0040;
        v1 = v2.hintAnimationEnabled; // boolean
        if (v1 == null) goto L_0040;
        com.google.android.material.textfield.TextInputLayout.animateToExpansionFraction(v2, v0);
        goto L_004a;
        v1 = v2.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        com.google.android.material.internal.CollapsingTextHelper.setExpansionFraction(v1, v0);
        v0 = 0;
        v2.hintExpanded = v0; // boolean
        // direct: com.google.android.material.textfield.TextInputLayout.cutoutEnabled -> boolean
        result = com.google.android.material.textfield.TextInputLayout.cutoutEnabled(v2);
        v0 = result;
        if (v0 == null) goto L_0062;
        com.google.android.material.textfield.TextInputLayout.openCutout(v2);
        return;
    }

    private boolean cutoutEnabled() {
        v1 = this;
        v0 = v1.hintEnabled; // boolean
        if (v0 == null) goto L_002e;
        v0 = v1.hint; // java.lang.CharSequence
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_002e;
        v0 = v1.boxBackground; // android.graphics.drawable.GradientDrawable
        v0 = (v0 instanceof com.google.android.material.textfield.CutoutDrawable) ? 1 : 0;
        if (v0 == null) goto L_002e;
        v0 = 1;
        goto L_0030;
        v0 = 0;
        return v0;
    }

    private void ensureBackgroundDrawableStateWorkaround() {
        v5 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 == v1) goto L_001a;
        v1 = 22;
        if (v0 == v1) goto L_001a;
        return;
        v1 = v5.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getBackground -> android.graphics.drawable.Drawable
        result = android.widget.EditText.getBackground(v1);
        v1 = result;
        if (v1 != null) goto L_002c;
        return;
        v2 = v5.hasReconstructedEditTextBackground; // boolean
        if (v2 != null) goto L_0084;
        // virtual: android.graphics.drawable.Drawable.getConstantState -> android.graphics.drawable.Drawable$ConstantState
        result = android.graphics.drawable.Drawable.getConstantState(v1);
        v2 = result;
        // virtual: android.graphics.drawable.Drawable$ConstantState.newDrawable -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable$ConstantState.newDrawable(v2);
        v2 = result;
        v3 = (v1 instanceof android.graphics.drawable.DrawableContainer) ? 1 : 0;
        if (v3 == null) goto L_0066;
        v3 = v1;
        v3 = (android.graphics.drawable.DrawableContainer) v0;
        // virtual: android.graphics.drawable.Drawable.getConstantState -> android.graphics.drawable.Drawable$ConstantState
        result = android.graphics.drawable.Drawable.getConstantState(v2);
        v4 = result;
        // static: com.google.android.material.internal.DrawableUtils.setContainerConstantState -> boolean
        result = com.google.android.material.internal.DrawableUtils.setContainerConstantState(v3, v4);
        v3 = result;
        v5.hasReconstructedEditTextBackground = v3; // boolean
        v3 = v5.hasReconstructedEditTextBackground; // boolean
        if (v3 != null) goto L_0084;
        v3 = v5.editText; // android.widget.EditText
        androidx.core.view.ViewCompat.setBackground(v3, v2);
        v3 = 1;
        v5.hasReconstructedEditTextBackground = v3; // boolean
        com.google.android.material.textfield.TextInputLayout.onApplyBoxBackgroundMode(v5);
        return;
    }

    private void expandHint(boolean p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.animator; // android.animation.ValueAnimator
        if (v0 == null) goto L_0026;
        // virtual: android.animation.ValueAnimator.isRunning -> boolean
        result = android.animation.ValueAnimator.isRunning(v0);
        v0 = result;
        if (v0 == null) goto L_0026;
        v0 = v2.animator; // android.animation.ValueAnimator
        android.animation.ValueAnimator.cancel(v0);
        v0 = 0;
        if (v3 == null) goto L_003e;
        v1 = v2.hintAnimationEnabled; // boolean
        if (v1 == null) goto L_003e;
        com.google.android.material.textfield.TextInputLayout.animateToExpansionFraction(v2, v0);
        goto L_0048;
        v1 = v2.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        com.google.android.material.internal.CollapsingTextHelper.setExpansionFraction(v1, v0);
        // direct: com.google.android.material.textfield.TextInputLayout.cutoutEnabled -> boolean
        result = com.google.android.material.textfield.TextInputLayout.cutoutEnabled(v2);
        v0 = result;
        if (v0 == null) goto L_006e;
        v0 = v2.boxBackground; // android.graphics.drawable.GradientDrawable
        v0 = (com.google.android.material.textfield.CutoutDrawable) v0;
        // virtual: com.google.android.material.textfield.CutoutDrawable.hasCutout -> boolean
        result = com.google.android.material.textfield.CutoutDrawable.hasCutout(v0);
        v0 = result;
        if (v0 == null) goto L_006e;
        com.google.android.material.textfield.TextInputLayout.closeCutout(v2);
        v0 = 1;
        v2.hintExpanded = v0; // boolean
        return;
    }

    private android.graphics.drawable.Drawable getBoxBackground() {
        v2 = this;
        v0 = v2.boxBackgroundMode; // int
        v1 = 1;
        if (v0 == v1) goto L_0024;
        v1 = 2;
        if (v0 != v1) goto L_0018;
        goto L_0024;
        v0 = new java.lang.IllegalStateException();
        v0 = /* new java.lang.IllegalStateException(); */ java.lang.IllegalStateException.<init>(v0);
        throw v0;
        v0 = v2.boxBackground; // android.graphics.drawable.GradientDrawable
        return v0;
    }

    private float[] getCornerRadiiAsArray() {
        v10 = this;
        // static: com.google.android.material.internal.ViewUtils.isLayoutRtl -> boolean
        result = com.google.android.material.internal.ViewUtils.isLayoutRtl(v10);
        v0 = result;
        v1 = 7;
        v2 = 6;
        v3 = 5;
        v4 = 4;
        v5 = 3;
        v6 = 2;
        v7 = 1;
        v8 = 0;
        v9 = 8;
        if (v0 != null) goto L_005a;
        v0 = new float[v9];
        v9 = v10.boxCornerRadiusTopStart; // float
        v0[v0] = v9;
        v0[v0] = v9;
        v7 = v10.boxCornerRadiusTopEnd; // float
        v0[v0] = v7;
        v0[v0] = v7;
        v5 = v10.boxCornerRadiusBottomEnd; // float
        v0[v0] = v5;
        v0[v0] = v5;
        v3 = v10.boxCornerRadiusBottomStart; // float
        v0[v0] = v3;
        v0[v0] = v3;
        return v0;
        v0 = new float[v9];
        v9 = v10.boxCornerRadiusTopEnd; // float
        v0[v0] = v9;
        v0[v0] = v9;
        v7 = v10.boxCornerRadiusTopStart; // float
        v0[v0] = v7;
        v0[v0] = v7;
        v5 = v10.boxCornerRadiusBottomStart; // float
        v0[v0] = v5;
        v0[v0] = v5;
        v3 = v10.boxCornerRadiusBottomEnd; // float
        v0[v0] = v3;
        v0[v0] = v3;
        return v0;
    }

    private boolean hasPasswordTransformation() {
        v1 = this;
        v0 = v1.editText; // android.widget.EditText
        if (v0 == null) goto L_0022;
        // virtual: android.widget.EditText.getTransformationMethod -> android.text.method.TransformationMethod
        result = android.widget.EditText.getTransformationMethod(v0);
        v0 = result;
        v0 = (v0 instanceof android.text.method.PasswordTransformationMethod) ? 1 : 0;
        if (v0 == null) goto L_0022;
        v0 = 1;
        goto L_0024;
        v0 = 0;
        return v0;
    }

    private void onApplyBoxBackgroundMode() {
        v1 = this;
        com.google.android.material.textfield.TextInputLayout.assignBoxBackgroundByMode(v1);
        v0 = v1.boxBackgroundMode; // int
        if (v0 == null) goto L_0018;
        com.google.android.material.textfield.TextInputLayout.updateInputLayoutMargins(v1);
        com.google.android.material.textfield.TextInputLayout.updateTextInputBoxBounds(v1);
        return;
    }

    private void openCutout() {
        v2 = this;
        // direct: com.google.android.material.textfield.TextInputLayout.cutoutEnabled -> boolean
        result = com.google.android.material.textfield.TextInputLayout.cutoutEnabled(v2);
        v0 = result;
        if (v0 != null) goto L_0012;
        return;
        v0 = v2.tmpRectF; // android.graphics.RectF
        v1 = v2.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        com.google.android.material.internal.CollapsingTextHelper.getCollapsedTextActualBounds(v1, v0);
        com.google.android.material.textfield.TextInputLayout.applyCutoutPadding(v2, v0);
        v1 = v2.boxBackground; // android.graphics.drawable.GradientDrawable
        v1 = (com.google.android.material.textfield.CutoutDrawable) v0;
        com.google.android.material.textfield.CutoutDrawable.setCutout(v1, v0);
        return;
    }

    private static void recursiveSetEnabled(android.view.ViewGroup p0, boolean p1) {
        v4 = p0;
        v5 = p1;
        v0 = 0;
        // virtual: android.view.ViewGroup.getChildCount -> int
        result = android.view.ViewGroup.getChildCount(v4);
        v1 = result;
        if (v0 >= v1) goto L_0040;
        // virtual: android.view.ViewGroup.getChildAt -> android.view.View
        result = android.view.ViewGroup.getChildAt(v4, v0);
        v2 = result;
        android.view.View.setEnabled(v2, v5);
        v3 = (v2 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v3 == null) goto L_0038;
        v3 = v2;
        v3 = (android.view.ViewGroup) v0;
        com.google.android.material.textfield.TextInputLayout.recursiveSetEnabled(v3, v5);
        v0 = v0 + 1;
        goto L_0012;
        return;
    }

    private void setBoxAttributes() {
        v3 = this;
        v0 = v3.boxBackgroundMode; // int
        switch (v0) { /* packed/sparse-switch */ }
        goto L_004a;
        v0 = v3.focusedStrokeColor; // int
        if (v0 != null) goto L_004a;
        v0 = v3.focusedTextColor; // android.content.res.ColorStateList
        // virtual: com.google.android.material.textfield.TextInputLayout.getDrawableState -> int[]
        result = com.google.android.material.textfield.TextInputLayout.getDrawableState(v3);
        v1 = result;
        v2 = v3.focusedTextColor; // android.content.res.ColorStateList
        // virtual: android.content.res.ColorStateList.getDefaultColor -> int
        result = android.content.res.ColorStateList.getDefaultColor(v2);
        v2 = result;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v0, v1, v2);
        v0 = result;
        v3.focusedStrokeColor = v0; // int
        goto L_004a;
        v0 = 0;
        v3.boxStrokeWidthPx = v0; // int
        return;
        v0 = v1;
        synchronized (v0) {
        v0 = v0;
    }

    private void setEditText(android.widget.EditText p0) {
        v5 = this;
        v6 = p0;
        v0 = v5.editText; // android.widget.EditText
        if (v0 != null) goto L_014c;
        v0 = (v6 instanceof com.google.android.material.textfield.TextInputEditText) ? 1 : 0;
        if (v0 != null) goto L_002a;
        v0 = "TextInputLayout";
        v1 = "EditText added is not a TextInputEditText. Please switch to using that class instead.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v0, v1);
        v5.editText = v6; // android.widget.EditText
        com.google.android.material.textfield.TextInputLayout.onApplyBoxBackgroundMode(v5);
        v0 = new com.google.android.material.textfield.TextInputLayout$AccessibilityDelegate();
        v0 = /* new com.google.android.material.textfield.TextInputLayout$AccessibilityDelegate(v5); */ com.google.android.material.textfield.TextInputLayout$AccessibilityDelegate.<init>(v0, v5);
        com.google.android.material.textfield.TextInputLayout.setTextInputAccessibilityDelegate(v5, v0);
        // direct: com.google.android.material.textfield.TextInputLayout.hasPasswordTransformation -> boolean
        result = com.google.android.material.textfield.TextInputLayout.hasPasswordTransformation(v5);
        v0 = result;
        if (v0 != null) goto L_0066;
        v1 = v5.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        v2 = v5.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getTypeface -> android.graphics.Typeface
        result = android.widget.EditText.getTypeface(v2);
        v2 = result;
        com.google.android.material.internal.CollapsingTextHelper.setTypefaces(v1, v2);
        v1 = v5.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        v2 = v5.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getTextSize -> float
        result = android.widget.EditText.getTextSize(v2);
        v2 = result;
        com.google.android.material.internal.CollapsingTextHelper.setExpandedTextSize(v1, v2);
        v1 = v5.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getGravity -> int
        result = android.widget.EditText.getGravity(v1);
        v1 = result;
        v2 = v5.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        v3 = v1 & -113;
        v3 = v3 | 48;
        com.google.android.material.internal.CollapsingTextHelper.setCollapsedTextGravity(v2, v3);
        v2 = v5.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        com.google.android.material.internal.CollapsingTextHelper.setExpandedTextGravity(v2, v1);
        v2 = v5.editText; // android.widget.EditText
        v3 = new com.google.android.material.textfield.TextInputLayout$1();
        v3 = /* new com.google.android.material.textfield.TextInputLayout$1(v5); */ com.google.android.material.textfield.TextInputLayout$1.<init>(v3, v5);
        android.widget.EditText.addTextChangedListener(v2, v3);
        v2 = v5.defaultHintTextColor; // android.content.res.ColorStateList
        if (v2 != null) goto L_00d0;
        v2 = v5.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getHintTextColors -> android.content.res.ColorStateList
        result = android.widget.EditText.getHintTextColors(v2);
        v2 = result;
        v5.defaultHintTextColor = v2; // android.content.res.ColorStateList
        v2 = v5.hintEnabled; // boolean
        v3 = 1;
        if (v2 == null) goto L_0110;
        v2 = v5.hint; // java.lang.CharSequence
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v2);
        v2 = result;
        if (v2 == null) goto L_010c;
        v2 = v5.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getHint -> java.lang.CharSequence
        result = android.widget.EditText.getHint(v2);
        v2 = result;
        v5.originalHint = v2; // java.lang.CharSequence
        com.google.android.material.textfield.TextInputLayout.setHint(v5, v2);
        v2 = v5.editText; // android.widget.EditText
        v4 = 0;
        android.widget.EditText.setHint(v2, v4);
        v5.isProvidingHint = v3; // boolean
        v2 = v5.counterView; // android.widget.TextView
        if (v2 == null) goto L_0132;
        v2 = v5.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getText -> android.text.Editable
        result = android.widget.EditText.getText(v2);
        v2 = result;
        // interface: android.text.Editable.length -> int
        result = android.text.Editable.length(v2);
        v2 = result;
        com.google.android.material.textfield.TextInputLayout.updateCounter(v5, v2);
        v2 = v5.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        com.google.android.material.textfield.IndicatorViewController.adjustIndicatorPadding(v2);
        com.google.android.material.textfield.TextInputLayout.updatePasswordToggleView(v5);
        v2 = 0;
        com.google.android.material.textfield.TextInputLayout.updateLabelState(v5, v2, v3);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "We already have an EditText, can only have one";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    private void setHintInternal(java.lang.CharSequence p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.hint; // java.lang.CharSequence
        // static: android.text.TextUtils.equals -> boolean
        result = android.text.TextUtils.equals(v2, v0);
        v0 = result;
        if (v0 != null) goto L_0034;
        v1.hint = v2; // java.lang.CharSequence
        v0 = v1.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        com.google.android.material.internal.CollapsingTextHelper.setText(v0, v2);
        v0 = v1.hintExpanded; // boolean
        if (v0 != null) goto L_0034;
        com.google.android.material.textfield.TextInputLayout.openCutout(v1);
        return;
    }

    private boolean shouldShowPasswordIcon() {
        v1 = this;
        v0 = v1.passwordToggleEnabled; // boolean
        if (v0 == null) goto L_0026;
        // direct: com.google.android.material.textfield.TextInputLayout.hasPasswordTransformation -> boolean
        result = com.google.android.material.textfield.TextInputLayout.hasPasswordTransformation(v1);
        v0 = result;
        if (v0 != null) goto L_0020;
        v0 = v1.passwordToggledVisible; // boolean
        if (v0 == null) goto L_0026;
        v0 = 1;
        goto L_0028;
        v0 = 0;
        return v0;
    }

    private void updateEditTextBackgroundBounds() {
        v8 = this;
        v0 = v8.editText; // android.widget.EditText
        if (v0 != null) goto L_000e;
        return;
        // virtual: android.widget.EditText.getBackground -> android.graphics.drawable.Drawable
        result = android.widget.EditText.getBackground(v0);
        v0 = result;
        if (v0 != null) goto L_001c;
        return;
        // static: androidx.appcompat.widget.DrawableUtils.canSafelyMutateDrawable -> boolean
        result = androidx.appcompat.widget.DrawableUtils.canSafelyMutateDrawable(v0);
        v1 = result;
        if (v1 == null) goto L_0030;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v0);
        v0 = result;
        v1 = new android.graphics.Rect();
        v1 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v1);
        v2 = v8.editText; // android.widget.EditText
        com.google.android.material.internal.DescendantOffsetUtils.getDescendantRect(v8, v2, v1);
        // virtual: android.graphics.drawable.Drawable.getBounds -> android.graphics.Rect
        result = android.graphics.drawable.Drawable.getBounds(v0);
        v2 = result;
        v3 = v2.left; // int
        v4 = v2.right; // int
        if (v3 == v4) goto L_0096;
        v3 = new android.graphics.Rect();
        v3 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v3);
        // virtual: android.graphics.drawable.Drawable.getPadding -> boolean
        result = android.graphics.drawable.Drawable.getPadding(v0, v3);
        v4 = v2.left; // int
        v5 = v3.left; // int
        v4 -= v5;
        v5 = v2.right; // int
        v6 = v3.right; // int
        v6 = v6 * 2;
        v5 += v6;
        v6 = v2.top; // int
        v7 = v8.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getBottom -> int
        result = android.widget.EditText.getBottom(v7);
        v7 = result;
        android.graphics.drawable.Drawable.setBounds(v0, v4, v6, v5, v7);
        return;
    }

    private void updateInputLayoutMargins() {
        v3 = this;
        v0 = v3.inputFrame; // android.widget.FrameLayout
        // virtual: android.widget.FrameLayout.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.widget.FrameLayout.getLayoutParams(v0);
        v0 = result;
        v0 = (android.widget.LinearLayout$LayoutParams) v0;
        // direct: com.google.android.material.textfield.TextInputLayout.calculateLabelMarginTop -> int
        result = com.google.android.material.textfield.TextInputLayout.calculateLabelMarginTop(v3);
        v1 = result;
        v2 = v0.topMargin; // int
        if (v1 == v2) goto L_0032;
        v0.topMargin = v1; // int
        v2 = v3.inputFrame; // android.widget.FrameLayout
        android.widget.FrameLayout.requestLayout(v2);
        return;
    }

    private void updateLabelState(boolean p0, boolean p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        // virtual: com.google.android.material.textfield.TextInputLayout.isEnabled -> boolean
        result = com.google.android.material.textfield.TextInputLayout.isEnabled(v6);
        v0 = result;
        v1 = v6.editText; // android.widget.EditText
        v2 = 1;
        v3 = 0;
        if (v1 == null) goto L_003a;
        // virtual: android.widget.EditText.getText -> android.text.Editable
        result = android.widget.EditText.getText(v1);
        v1 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v1);
        v1 = result;
        if (v1 != null) goto L_003a;
        v1 = 1;
        goto L_003c;
        v1 = 0;
        v4 = v6.editText; // android.widget.EditText
        if (v4 == null) goto L_0054;
        // virtual: android.widget.EditText.hasFocus -> boolean
        result = android.widget.EditText.hasFocus(v4);
        v4 = result;
        if (v4 == null) goto L_0054;
        goto L_0056;
        v2 = 0;
        v3 = v6.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        // virtual: com.google.android.material.textfield.IndicatorViewController.errorShouldBeShown -> boolean
        result = com.google.android.material.textfield.IndicatorViewController.errorShouldBeShown(v3);
        v3 = result;
        v4 = v6.defaultHintTextColor; // android.content.res.ColorStateList
        if (v4 == null) goto L_0082;
        v5 = v6.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        com.google.android.material.internal.CollapsingTextHelper.setCollapsedTextColor(v5, v4);
        v4 = v6.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        v5 = v6.defaultHintTextColor; // android.content.res.ColorStateList
        com.google.android.material.internal.CollapsingTextHelper.setExpandedTextColor(v4, v5);
        if (v0 != null) goto L_00b6;
        v4 = v6.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        v5 = v6.disabledColor; // int
        // static: android.content.res.ColorStateList.valueOf -> android.content.res.ColorStateList
        result = android.content.res.ColorStateList.valueOf(v5);
        v5 = result;
        com.google.android.material.internal.CollapsingTextHelper.setCollapsedTextColor(v4, v5);
        v4 = v6.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        v5 = v6.disabledColor; // int
        // static: android.content.res.ColorStateList.valueOf -> android.content.res.ColorStateList
        result = android.content.res.ColorStateList.valueOf(v5);
        v5 = result;
        com.google.android.material.internal.CollapsingTextHelper.setExpandedTextColor(v4, v5);
        goto L_0110;
        if (v3 == null) goto L_00d4;
        v4 = v6.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        v5 = v6.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        // virtual: com.google.android.material.textfield.IndicatorViewController.getErrorViewTextColors -> android.content.res.ColorStateList
        result = com.google.android.material.textfield.IndicatorViewController.getErrorViewTextColors(v5);
        v5 = result;
        com.google.android.material.internal.CollapsingTextHelper.setCollapsedTextColor(v4, v5);
        goto L_0110;
        v4 = v6.counterOverflowed; // boolean
        if (v4 == null) goto L_00fa;
        v4 = v6.counterView; // android.widget.TextView
        if (v4 == null) goto L_00fa;
        v5 = v6.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        // virtual: android.widget.TextView.getTextColors -> android.content.res.ColorStateList
        result = android.widget.TextView.getTextColors(v4);
        v4 = result;
        com.google.android.material.internal.CollapsingTextHelper.setCollapsedTextColor(v5, v4);
        goto L_0110;
        if (v2 == null) goto L_0110;
        v4 = v6.focusedTextColor; // android.content.res.ColorStateList
        if (v4 == null) goto L_0110;
        v5 = v6.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        com.google.android.material.internal.CollapsingTextHelper.setCollapsedTextColor(v5, v4);
        if (v1 != null) goto L_0142;
        // virtual: com.google.android.material.textfield.TextInputLayout.isEnabled -> boolean
        result = com.google.android.material.textfield.TextInputLayout.isEnabled(v6);
        v4 = result;
        if (v4 == null) goto L_012c;
        if (v2 != null) goto L_0142;
        if (v3 == null) goto L_012c;
        goto L_0142;
        if (v8 != null) goto L_0138;
        v4 = v6.hintExpanded; // boolean
        if (v4 != null) goto L_0154;
        com.google.android.material.textfield.TextInputLayout.expandHint(v6, v7);
        goto L_0154;
        if (v8 != null) goto L_014e;
        v4 = v6.hintExpanded; // boolean
        if (v4 == null) goto L_0154;
        com.google.android.material.textfield.TextInputLayout.collapseHint(v6, v7);
        return;
    }

    private void updatePasswordToggleView() {
        v7 = this;
        v0 = v7.editText; // android.widget.EditText
        if (v0 != null) goto L_000e;
        return;
        // direct: com.google.android.material.textfield.TextInputLayout.shouldShowPasswordIcon -> boolean
        result = com.google.android.material.textfield.TextInputLayout.shouldShowPasswordIcon(v7);
        v0 = result;
        v1 = 3;
        v2 = 1;
        v3 = 2;
        v4 = 0;
        if (v0 == null) goto L_0170;
        v0 = v7.passwordToggleView; // com.google.android.material.internal.CheckableImageButton
        if (v0 != null) goto L_008e;
        // virtual: com.google.android.material.textfield.TextInputLayout.getContext -> android.content.Context
        result = com.google.android.material.textfield.TextInputLayout.getContext(v7);
        v0 = result;
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v0);
        v0 = result;
        v5 = com.google.android.material.R$layout.design_text_input_password_icon; // static int
        v6 = v7.inputFrame; // android.widget.FrameLayout
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v0, v5, v6, v4);
        v0 = result;
        v0 = (com.google.android.material.internal.CheckableImageButton) v0;
        v7.passwordToggleView = v0; // com.google.android.material.internal.CheckableImageButton
        v5 = v7.passwordToggleDrawable; // android.graphics.drawable.Drawable
        com.google.android.material.internal.CheckableImageButton.setImageDrawable(v0, v5);
        v0 = v7.passwordToggleView; // com.google.android.material.internal.CheckableImageButton
        v5 = v7.passwordToggleContentDesc; // java.lang.CharSequence
        com.google.android.material.internal.CheckableImageButton.setContentDescription(v0, v5);
        v0 = v7.inputFrame; // android.widget.FrameLayout
        v5 = v7.passwordToggleView; // com.google.android.material.internal.CheckableImageButton
        android.widget.FrameLayout.addView(v0, v5);
        v0 = v7.passwordToggleView; // com.google.android.material.internal.CheckableImageButton
        v5 = new com.google.android.material.textfield.TextInputLayout$2();
        v5 = /* new com.google.android.material.textfield.TextInputLayout$2(v7); */ com.google.android.material.textfield.TextInputLayout$2.<init>(v5, v7);
        com.google.android.material.internal.CheckableImageButton.setOnClickListener(v0, v5);
        v0 = v7.editText; // android.widget.EditText
        if (v0 == null) goto L_00b8;
        // static: androidx.core.view.ViewCompat.getMinimumHeight -> int
        result = androidx.core.view.ViewCompat.getMinimumHeight(v0);
        v0 = result;
        if (v0 > 0) goto L_00b8;
        v0 = v7.editText; // android.widget.EditText
        v5 = v7.passwordToggleView; // com.google.android.material.internal.CheckableImageButton
        // static: androidx.core.view.ViewCompat.getMinimumHeight -> int
        result = androidx.core.view.ViewCompat.getMinimumHeight(v5);
        v5 = result;
        android.widget.EditText.setMinimumHeight(v0, v5);
        v0 = v7.passwordToggleView; // com.google.android.material.internal.CheckableImageButton
        com.google.android.material.internal.CheckableImageButton.setVisibility(v0, v4);
        v0 = v7.passwordToggleView; // com.google.android.material.internal.CheckableImageButton
        v5 = v7.passwordToggledVisible; // boolean
        com.google.android.material.internal.CheckableImageButton.setChecked(v0, v5);
        v0 = v7.passwordToggleDummyDrawable; // android.graphics.drawable.Drawable
        if (v0 != null) goto L_00e6;
        v0 = new android.graphics.drawable.ColorDrawable();
        v0 = /* new android.graphics.drawable.ColorDrawable(); */ android.graphics.drawable.ColorDrawable.<init>(v0);
        v7.passwordToggleDummyDrawable = v0; // android.graphics.drawable.Drawable
        v0 = v7.passwordToggleDummyDrawable; // android.graphics.drawable.Drawable
        v5 = v7.passwordToggleView; // com.google.android.material.internal.CheckableImageButton
        // virtual: com.google.android.material.internal.CheckableImageButton.getMeasuredWidth -> int
        result = com.google.android.material.internal.CheckableImageButton.getMeasuredWidth(v5);
        v5 = result;
        android.graphics.drawable.Drawable.setBounds(v0, v4, v4, v5, v2);
        v0 = v7.editText; // android.widget.EditText
        // static: androidx.core.widget.TextViewCompat.getCompoundDrawablesRelative -> android.graphics.drawable.Drawable[]
        result = androidx.core.widget.TextViewCompat.getCompoundDrawablesRelative(v0);
        v0 = result;
        v5 = v0[v0];
        v6 = v7.passwordToggleDummyDrawable; // android.graphics.drawable.Drawable
        if (v5 == v6) goto L_011c;
        v3 = v0[v0];
        v7.originalEditTextEndDrawable = v3; // android.graphics.drawable.Drawable
        v3 = v7.editText; // android.widget.EditText
        v4 = v0[v0];
        v2 = v0[v0];
        v1 = v0[v0];
        androidx.core.widget.TextViewCompat.setCompoundDrawablesRelative(v3, v4, v2, v6, v1);
        v1 = v7.passwordToggleView; // com.google.android.material.internal.CheckableImageButton
        v2 = v7.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getPaddingLeft -> int
        result = android.widget.EditText.getPaddingLeft(v2);
        v2 = result;
        v3 = v7.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getPaddingTop -> int
        result = android.widget.EditText.getPaddingTop(v3);
        v3 = result;
        v4 = v7.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getPaddingRight -> int
        result = android.widget.EditText.getPaddingRight(v4);
        v4 = result;
        v5 = v7.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getPaddingBottom -> int
        result = android.widget.EditText.getPaddingBottom(v5);
        v5 = result;
        com.google.android.material.internal.CheckableImageButton.setPadding(v1, v2, v3, v4, v5);
        goto L_01d2;
        v0 = v7.passwordToggleView; // com.google.android.material.internal.CheckableImageButton
        if (v0 == null) goto L_0192;
        // virtual: com.google.android.material.internal.CheckableImageButton.getVisibility -> int
        result = com.google.android.material.internal.CheckableImageButton.getVisibility(v0);
        v0 = result;
        if (v0 != null) goto L_0192;
        v0 = v7.passwordToggleView; // com.google.android.material.internal.CheckableImageButton
        v5 = 8;
        com.google.android.material.internal.CheckableImageButton.setVisibility(v0, v5);
        v0 = v7.passwordToggleDummyDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_01d2;
        v0 = v7.editText; // android.widget.EditText
        // static: androidx.core.widget.TextViewCompat.getCompoundDrawablesRelative -> android.graphics.drawable.Drawable[]
        result = androidx.core.widget.TextViewCompat.getCompoundDrawablesRelative(v0);
        v0 = result;
        v3 = v0[v0];
        v5 = v7.passwordToggleDummyDrawable; // android.graphics.drawable.Drawable
        if (v3 != v5) goto L_01d2;
        v3 = v7.editText; // android.widget.EditText
        v4 = v0[v0];
        v2 = v0[v0];
        v5 = v7.originalEditTextEndDrawable; // android.graphics.drawable.Drawable
        v1 = v0[v0];
        androidx.core.widget.TextViewCompat.setCompoundDrawablesRelative(v3, v4, v2, v5, v1);
        v1 = 0;
        v7.passwordToggleDummyDrawable = v1; // android.graphics.drawable.Drawable
        return;
    }

    private void updateTextInputBoxBounds() {
        v7 = this;
        v0 = v7.boxBackgroundMode; // int
        if (v0 == null) goto L_009a;
        v0 = v7.boxBackground; // android.graphics.drawable.GradientDrawable
        if (v0 == null) goto L_009a;
        v0 = v7.editText; // android.widget.EditText
        if (v0 == null) goto L_009a;
        // virtual: com.google.android.material.textfield.TextInputLayout.getRight -> int
        result = com.google.android.material.textfield.TextInputLayout.getRight(v7);
        v0 = result;
        if (v0 != null) goto L_002c;
        goto L_009a;
        v0 = v7.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getLeft -> int
        result = android.widget.EditText.getLeft(v0);
        v0 = result;
        // direct: com.google.android.material.textfield.TextInputLayout.calculateBoxBackgroundTop -> int
        result = com.google.android.material.textfield.TextInputLayout.calculateBoxBackgroundTop(v7);
        v1 = result;
        v2 = v7.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getRight -> int
        result = android.widget.EditText.getRight(v2);
        v2 = result;
        v3 = v7.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getBottom -> int
        result = android.widget.EditText.getBottom(v3);
        v3 = result;
        v4 = v7.boxBottomOffsetPx; // int
        v3 += v4;
        v4 = v7.boxBackgroundMode; // int
        v5 = 2;
        if (v4 != v5) goto L_0082;
        v4 = v7.boxStrokeWidthFocusedPx; // int
        v6 = v4 / 2;
        v0 += v6;
        v6 = v4 / 2;
        v1 -= v6;
        v6 = v4 / 2;
        v2 -= v6;
        v4 /= v5;
        v3 += v4;
        v4 = v7.boxBackground; // android.graphics.drawable.GradientDrawable
        android.graphics.drawable.GradientDrawable.setBounds(v4, v0, v1, v2, v3);
        com.google.android.material.textfield.TextInputLayout.applyBoxAttributes(v7);
        com.google.android.material.textfield.TextInputLayout.updateEditTextBackgroundBounds(v7);
        return;
        return;
    }

    public void method_42938() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = (v3 instanceof android.widget.EditText) ? 1 : 0;
        if (v0 == null) goto L_005c;
        v0 = new android.widget.FrameLayout$LayoutParams();
        v0 = /* new android.widget.FrameLayout$LayoutParams(v5); */ android.widget.FrameLayout$LayoutParams.<init>(v0, v5);
        v1 = v0.gravity; // int
        v1 = v1 & -113;
        v1 = v1 | 16;
        v0.gravity = v1; // int
        v1 = v2.inputFrame; // android.widget.FrameLayout
        android.widget.FrameLayout.addView(v1, v3, v0);
        v1 = v2.inputFrame; // android.widget.FrameLayout
        android.widget.FrameLayout.setLayoutParams(v1, v5);
        com.google.android.material.textfield.TextInputLayout.updateInputLayoutMargins(v2);
        v1 = v3;
        v1 = (android.widget.EditText) v0;
        com.google.android.material.textfield.TextInputLayout.setEditText(v2, v1);
        goto L_0062;
        android.widget.LinearLayout.addView(v2, v3, v4, v5);
        return;
    }

     void method_42939() {
        v4 = this;
        v5 = v10;
        v0 = v4.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        // virtual: com.google.android.material.internal.CollapsingTextHelper.getExpansionFraction -> float
        result = com.google.android.material.internal.CollapsingTextHelper.getExpansionFraction(v0);
        v0 = result;
        v0 = cmpl-float(v0, v5);
        if (v0 != null) goto L_001e;
        return;
        v0 = v4.animator; // android.animation.ValueAnimator
        if (v0 != null) goto L_0060;
        v0 = new android.animation.ValueAnimator();
        v0 = /* new android.animation.ValueAnimator(); */ android.animation.ValueAnimator.<init>(v0);
        v4.animator = v0; // android.animation.ValueAnimator
        v1 = com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR; // static android.animation.TimeInterpolator
        android.animation.ValueAnimator.setInterpolator(v0, v1);
        v0 = v4.animator; // android.animation.ValueAnimator
        v1 = 167L;
        // virtual: android.animation.ValueAnimator.setDuration -> android.animation.ValueAnimator
        result = android.animation.ValueAnimator.setDuration(v0, v1, v2);
        v0 = v4.animator; // android.animation.ValueAnimator
        v1 = new com.google.android.material.textfield.TextInputLayout$3();
        v1 = /* new com.google.android.material.textfield.TextInputLayout$3(v4); */ com.google.android.material.textfield.TextInputLayout$3.<init>(v1, v4);
        android.animation.ValueAnimator.addUpdateListener(v0, v1);
        v0 = v4.animator; // android.animation.ValueAnimator
        v1 = 2;
        v1 = new float[v1];
        v2 = 0;
        v3 = v4.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        // virtual: com.google.android.material.internal.CollapsingTextHelper.getExpansionFraction -> float
        result = com.google.android.material.internal.CollapsingTextHelper.getExpansionFraction(v3);
        v3 = result;
        v0[v1] = v3;
        v2 = 1;
        v0[v1] = v5;
        android.animation.ValueAnimator.setFloatValues(v0, v1);
        v0 = v4.animator; // android.animation.ValueAnimator
        android.animation.ValueAnimator.start(v0);
        return;
    }

     void method_42950() {
        v1 = this;
        // direct: com.google.android.material.textfield.TextInputLayout.cutoutEnabled -> boolean
        result = com.google.android.material.textfield.TextInputLayout.cutoutEnabled(v1);
        v0 = result;
        if (v0 == null) goto L_002a;
        v0 = v1.boxBackground; // android.graphics.drawable.GradientDrawable
        v0 = (com.google.android.material.textfield.CutoutDrawable) v0;
        // virtual: com.google.android.material.textfield.CutoutDrawable.hasCutout -> boolean
        result = com.google.android.material.textfield.CutoutDrawable.hasCutout(v0);
        v0 = result;
        if (v0 == null) goto L_002a;
        v0 = 1;
        goto L_002c;
        v0 = 0;
        return v0;
    }

    public void method_42951() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        v0 = v4.originalHint; // java.lang.CharSequence
        if (v0 == null) goto L_006a;
        v0 = v4.editText; // android.widget.EditText
        if (v0 != null) goto L_0020;
        goto L_006a;
        v1 = v4.isProvidingHint; // boolean
        v2 = 0;
        v4.isProvidingHint = v2; // boolean
        // virtual: android.widget.EditText.getHint -> java.lang.CharSequence
        result = android.widget.EditText.getHint(v0);
        v0 = result;
        v2 = v4.editText; // android.widget.EditText
        v3 = v4.originalHint; // java.lang.CharSequence
        android.widget.EditText.setHint(v2, v3);
        android.widget.LinearLayout.dispatchProvideAutofillStructure(v4, v5, v6);
        v2 = v4.editText; // android.widget.EditText
        android.widget.EditText.setHint(v2, v0);
        v4.isProvidingHint = v1; // boolean
        return;
        v2 = exception;
        v3 = v4.editText; // android.widget.EditText
        android.widget.EditText.setHint(v3, v0);
        v4.isProvidingHint = v1; // boolean
        throw v2;
        android.widget.LinearLayout.dispatchProvideAutofillStructure(v4, v5, v6);
        return;
    }

    protected void method_42952() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        v1.restoringSavedState = v0; // boolean
        android.widget.LinearLayout.dispatchRestoreInstanceState(v1, v2);
        v0 = 0;
        v1.restoringSavedState = v0; // boolean
        return;
    }

    public void method_42953() {
        v1 = this;
        v2 = v7;
        v0 = v1.boxBackground; // android.graphics.drawable.GradientDrawable
        if (v0 == null) goto L_0016;
        android.graphics.drawable.GradientDrawable.draw(v0, v2);
        android.widget.LinearLayout.draw(v1, v2);
        v0 = v1.hintEnabled; // boolean
        if (v0 == null) goto L_002e;
        v0 = v1.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        com.google.android.material.internal.CollapsingTextHelper.draw(v0, v2);
        return;
    }

    protected void method_42954() {
        v5 = this;
        v0 = v5.inDrawableStateChanged; // boolean
        if (v0 == null) goto L_000e;
        return;
        v0 = 1;
        v5.inDrawableStateChanged = v0; // boolean
        android.widget.LinearLayout.drawableStateChanged(v5);
        // virtual: com.google.android.material.textfield.TextInputLayout.getDrawableState -> int[]
        result = com.google.android.material.textfield.TextInputLayout.getDrawableState(v5);
        v1 = result;
        v2 = 0;
        // static: androidx.core.view.ViewCompat.isLaidOut -> boolean
        result = androidx.core.view.ViewCompat.isLaidOut(v5);
        v3 = result;
        v4 = 0;
        if (v3 == null) goto L_0042;
        // virtual: com.google.android.material.textfield.TextInputLayout.isEnabled -> boolean
        result = com.google.android.material.textfield.TextInputLayout.isEnabled(v5);
        v3 = result;
        if (v3 == null) goto L_0042;
        goto L_0044;
        v0 = 0;
        com.google.android.material.textfield.TextInputLayout.updateLabelState(v5, v0);
        com.google.android.material.textfield.TextInputLayout.updateEditTextBackground(v5);
        com.google.android.material.textfield.TextInputLayout.updateTextInputBoxBounds(v5);
        com.google.android.material.textfield.TextInputLayout.updateTextInputBoxState(v5);
        v0 = v5.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        if (v0 == null) goto L_006e;
        // virtual: com.google.android.material.internal.CollapsingTextHelper.setState -> boolean
        result = com.google.android.material.internal.CollapsingTextHelper.setState(v0, v1);
        v0 = result;
        v2 |= v0;
        if (v2 == null) goto L_0078;
        com.google.android.material.textfield.TextInputLayout.invalidate(v5);
        v5.inDrawableStateChanged = v4; // boolean
        return;
    }

    public void method_42958() {
        v1 = this;
        v0 = v1.boxBackgroundColor; // int
        return v0;
    }

    public void method_42959() {
        v1 = this;
        v0 = v1.boxCornerRadiusBottomEnd; // float
        return v0;
    }

    public void method_42960() {
        v1 = this;
        v0 = v1.boxCornerRadiusBottomStart; // float
        return v0;
    }

    public void method_42961() {
        v1 = this;
        v0 = v1.boxCornerRadiusTopEnd; // float
        return v0;
    }

    public void method_42962() {
        v1 = this;
        v0 = v1.boxCornerRadiusTopStart; // float
        return v0;
    }

    public void method_42963() {
        v1 = this;
        v0 = v1.focusedStrokeColor; // int
        return v0;
    }

    public void method_42966() {
        v1 = this;
        v0 = v1.counterMaxLength; // int
        return v0;
    }

     void method_42967() {
        v1 = this;
        v0 = v1.counterEnabled; // boolean
        if (v0 == null) goto L_0026;
        v0 = v1.counterOverflowed; // boolean
        if (v0 == null) goto L_0026;
        v0 = v1.counterView; // android.widget.TextView
        if (v0 == null) goto L_0026;
        // virtual: android.widget.TextView.getContentDescription -> java.lang.CharSequence
        result = android.widget.TextView.getContentDescription(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_42968() {
        v1 = this;
        v0 = v1.defaultHintTextColor; // android.content.res.ColorStateList
        return v0;
    }

    public void method_42970() {
        v1 = this;
        v0 = v1.editText; // android.widget.EditText
        return v0;
    }

    public void method_42971() {
        v1 = this;
        v0 = v1.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        // virtual: com.google.android.material.textfield.IndicatorViewController.isErrorEnabled -> boolean
        result = com.google.android.material.textfield.IndicatorViewController.isErrorEnabled(v0);
        v0 = result;
        if (v0 == null) goto L_0024;
        v0 = v1.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        // virtual: com.google.android.material.textfield.IndicatorViewController.getErrorText -> java.lang.CharSequence
        result = com.google.android.material.textfield.IndicatorViewController.getErrorText(v0);
        v0 = result;
        goto L_0026;
        v0 = 0;
        return v0;
    }

    public void method_42972() {
        v1 = this;
        v0 = v1.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        // virtual: com.google.android.material.textfield.IndicatorViewController.getErrorViewCurrentTextColor -> int
        result = com.google.android.material.textfield.IndicatorViewController.getErrorViewCurrentTextColor(v0);
        v0 = result;
        return v0;
    }

    final void method_42973() {
        v1 = this;
        v0 = v1.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        // virtual: com.google.android.material.textfield.IndicatorViewController.getErrorViewCurrentTextColor -> int
        result = com.google.android.material.textfield.IndicatorViewController.getErrorViewCurrentTextColor(v0);
        v0 = result;
        return v0;
    }

    public void method_42974() {
        v1 = this;
        v0 = v1.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        // virtual: com.google.android.material.textfield.IndicatorViewController.isHelperTextEnabled -> boolean
        result = com.google.android.material.textfield.IndicatorViewController.isHelperTextEnabled(v0);
        v0 = result;
        if (v0 == null) goto L_0024;
        v0 = v1.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        // virtual: com.google.android.material.textfield.IndicatorViewController.getHelperText -> java.lang.CharSequence
        result = com.google.android.material.textfield.IndicatorViewController.getHelperText(v0);
        v0 = result;
        goto L_0026;
        v0 = 0;
        return v0;
    }

    public void method_42975() {
        v1 = this;
        v0 = v1.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        // virtual: com.google.android.material.textfield.IndicatorViewController.getHelperTextViewCurrentTextColor -> int
        result = com.google.android.material.textfield.IndicatorViewController.getHelperTextViewCurrentTextColor(v0);
        v0 = result;
        return v0;
    }

    public void method_42976() {
        v1 = this;
        v0 = v1.hintEnabled; // boolean
        if (v0 == null) goto L_0014;
        v0 = v1.hint; // java.lang.CharSequence
        goto L_0016;
        v0 = 0;
        return v0;
    }

    final void method_42977() {
        v1 = this;
        v0 = v1.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        // virtual: com.google.android.material.internal.CollapsingTextHelper.getCollapsedTextHeight -> float
        result = com.google.android.material.internal.CollapsingTextHelper.getCollapsedTextHeight(v0);
        v0 = result;
        return v0;
    }

    final void method_42978() {
        v1 = this;
        v0 = v1.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        // virtual: com.google.android.material.internal.CollapsingTextHelper.getCurrentCollapsedTextColor -> int
        result = com.google.android.material.internal.CollapsingTextHelper.getCurrentCollapsedTextColor(v0);
        v0 = result;
        return v0;
    }

    public void method_42981() {
        v1 = this;
        v0 = v1.passwordToggleContentDesc; // java.lang.CharSequence
        return v0;
    }

    public void method_42982() {
        v1 = this;
        v0 = v1.passwordToggleDrawable; // android.graphics.drawable.Drawable
        return v0;
    }

    public void method_42985() {
        v1 = this;
        v0 = v1.typeface; // android.graphics.Typeface
        return v0;
    }

    public void method_42988() {
        v1 = this;
        v0 = v1.counterEnabled; // boolean
        return v0;
    }

    public void method_42990() {
        v1 = this;
        v0 = v1.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        // virtual: com.google.android.material.textfield.IndicatorViewController.isErrorEnabled -> boolean
        result = com.google.android.material.textfield.IndicatorViewController.isErrorEnabled(v0);
        v0 = result;
        return v0;
    }

    final void method_42991() {
        v1 = this;
        v0 = v1.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        // virtual: com.google.android.material.textfield.IndicatorViewController.helperTextIsDisplayed -> boolean
        result = com.google.android.material.textfield.IndicatorViewController.helperTextIsDisplayed(v0);
        v0 = result;
        return v0;
    }

    public void method_42992() {
        v1 = this;
        v0 = v1.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        // virtual: com.google.android.material.textfield.IndicatorViewController.isHelperTextEnabled -> boolean
        result = com.google.android.material.textfield.IndicatorViewController.isHelperTextEnabled(v0);
        v0 = result;
        return v0;
    }

    public void method_42993() {
        v1 = this;
        v0 = v1.hintAnimationEnabled; // boolean
        return v0;
    }

    public void method_42994() {
        v1 = this;
        v0 = v1.hintEnabled; // boolean
        return v0;
    }

    final void method_42995() {
        v1 = this;
        v0 = v1.hintExpanded; // boolean
        return v0;
    }

    public void method_42996() {
        v1 = this;
        v0 = v1.passwordToggleEnabled; // boolean
        return v0;
    }

     void method_42997() {
        v1 = this;
        v0 = v1.isProvidingHint; // boolean
        return v0;
    }

    protected void method_42999() {
        v8 = this;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        v12 = v21;
        v13 = v22;
        android.widget.LinearLayout.onLayout(v8, v9, v10, v11, v12, v13);
        v0 = v8.boxBackground; // android.graphics.drawable.GradientDrawable
        if (v0 == null) goto L_002c;
        com.google.android.material.textfield.TextInputLayout.updateTextInputBoxBounds(v8);
        v0 = v8.hintEnabled; // boolean
        if (v0 == null) goto L_00dc;
        v0 = v8.editText; // android.widget.EditText
        if (v0 == null) goto L_00dc;
        v1 = v8.tmpRect; // android.graphics.Rect
        com.google.android.material.internal.DescendantOffsetUtils.getDescendantRect(v8, v0, v1);
        v0 = v1.left; // int
        v2 = v8.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getCompoundPaddingLeft -> int
        result = android.widget.EditText.getCompoundPaddingLeft(v2);
        v2 = result;
        v0 += v2;
        v2 = v1.right; // int
        v3 = v8.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getCompoundPaddingRight -> int
        result = android.widget.EditText.getCompoundPaddingRight(v3);
        v3 = result;
        v2 -= v3;
        // direct: com.google.android.material.textfield.TextInputLayout.calculateCollapsedTextTopBounds -> int
        result = com.google.android.material.textfield.TextInputLayout.calculateCollapsedTextTopBounds(v8);
        v3 = result;
        v4 = v8.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        v5 = v1.top; // int
        v6 = v8.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getCompoundPaddingTop -> int
        result = android.widget.EditText.getCompoundPaddingTop(v6);
        v6 = result;
        v5 += v6;
        v6 = v1.bottom; // int
        v7 = v8.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getCompoundPaddingBottom -> int
        result = android.widget.EditText.getCompoundPaddingBottom(v7);
        v7 = result;
        v6 -= v7;
        com.google.android.material.internal.CollapsingTextHelper.setExpandedBounds(v4, v0, v5, v2, v6);
        v4 = v8.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        v5 = v13 - v11;
        // virtual: com.google.android.material.textfield.TextInputLayout.getPaddingBottom -> int
        result = com.google.android.material.textfield.TextInputLayout.getPaddingBottom(v8);
        v6 = result;
        v5 -= v6;
        com.google.android.material.internal.CollapsingTextHelper.setCollapsedBounds(v4, v0, v3, v2, v5);
        v4 = v8.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        com.google.android.material.internal.CollapsingTextHelper.recalculate(v4);
        // direct: com.google.android.material.textfield.TextInputLayout.cutoutEnabled -> boolean
        result = com.google.android.material.textfield.TextInputLayout.cutoutEnabled(v8);
        v4 = result;
        if (v4 == null) goto L_00dc;
        v4 = v8.hintExpanded; // boolean
        if (v4 != null) goto L_00dc;
        com.google.android.material.textfield.TextInputLayout.openCutout(v8);
        return;
    }

    protected void method_43000() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        com.google.android.material.textfield.TextInputLayout.updatePasswordToggleView(v0);
        android.widget.LinearLayout.onMeasure(v0, v1, v2);
        return;
    }

    protected void method_43001() {
        v2 = this;
        v3 = v8;
        v0 = (v3 instanceof com.google.android.material.textfield.TextInputLayout$SavedState) ? 1 : 0;
        if (v0 != null) goto L_0018;
        android.widget.LinearLayout.onRestoreInstanceState(v2, v3);
        return;
        v0 = v3;
        v0 = (com.google.android.material.textfield.TextInputLayout$SavedState) v0;
        // virtual: com.google.android.material.textfield.TextInputLayout$SavedState.getSuperState -> android.os.Parcelable
        result = com.google.android.material.textfield.TextInputLayout$SavedState.getSuperState(v0);
        v1 = result;
        android.widget.LinearLayout.onRestoreInstanceState(v2, v1);
        v1 = v0.error; // java.lang.CharSequence
        com.google.android.material.textfield.TextInputLayout.setError(v2, v1);
        v1 = v0.isPasswordToggledVisible; // boolean
        if (v1 == null) goto L_0046;
        v1 = 1;
        com.google.android.material.textfield.TextInputLayout.passwordVisibilityToggleRequested(v2, v1);
        com.google.android.material.textfield.TextInputLayout.requestLayout(v2);
        return;
    }

    public void method_43002() {
        v3 = this;
        // super: android.widget.LinearLayout.onSaveInstanceState -> android.os.Parcelable
        result = android.widget.LinearLayout.onSaveInstanceState(v3);
        v0 = result;
        v1 = new com.google.android.material.textfield.TextInputLayout$SavedState();
        v1 = /* new com.google.android.material.textfield.TextInputLayout$SavedState(v0); */ com.google.android.material.textfield.TextInputLayout$SavedState.<init>(v1, v0);
        v2 = v3.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        // virtual: com.google.android.material.textfield.IndicatorViewController.errorShouldBeShown -> boolean
        result = com.google.android.material.textfield.IndicatorViewController.errorShouldBeShown(v2);
        v2 = result;
        if (v2 == null) goto L_0032;
        // virtual: com.google.android.material.textfield.TextInputLayout.getError -> java.lang.CharSequence
        result = com.google.android.material.textfield.TextInputLayout.getError(v3);
        v2 = result;
        v1.error = v2; // java.lang.CharSequence
        v2 = v3.passwordToggledVisible; // boolean
        v1.isPasswordToggledVisible = v2; // boolean
        return v1;
    }

    public void method_43004() {
        v3 = this;
        v4 = v9;
        v0 = v3.passwordToggleEnabled; // boolean
        if (v0 == null) goto L_007c;
        v0 = v3.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getSelectionEnd -> int
        result = android.widget.EditText.getSelectionEnd(v0);
        v0 = result;
        // direct: com.google.android.material.textfield.TextInputLayout.hasPasswordTransformation -> boolean
        result = com.google.android.material.textfield.TextInputLayout.hasPasswordTransformation(v3);
        v1 = result;
        if (v1 == null) goto L_003e;
        v1 = v3.editText; // android.widget.EditText
        v2 = 0;
        android.widget.EditText.setTransformationMethod(v1, v2);
        v1 = 1;
        v3.passwordToggledVisible = v1; // boolean
        goto L_0056;
        v1 = v3.editText; // android.widget.EditText
        // static: android.text.method.PasswordTransformationMethod.getInstance -> android.text.method.PasswordTransformationMethod
        result = android.text.method.PasswordTransformationMethod.getInstance();
        v2 = result;
        android.widget.EditText.setTransformationMethod(v1, v2);
        v1 = 0;
        v3.passwordToggledVisible = v1; // boolean
        v1 = v3.passwordToggleView; // com.google.android.material.internal.CheckableImageButton
        v2 = v3.passwordToggledVisible; // boolean
        com.google.android.material.internal.CheckableImageButton.setChecked(v1, v2);
        if (v4 == null) goto L_0072;
        v1 = v3.passwordToggleView; // com.google.android.material.internal.CheckableImageButton
        com.google.android.material.internal.CheckableImageButton.jumpDrawablesToCurrentState(v1);
        v1 = v3.editText; // android.widget.EditText
        android.widget.EditText.setSelection(v1, v0);
        return;
    }

    public void method_43010() {
        v1 = this;
        v2 = v7;
        v0 = v1.boxBackgroundColor; // int
        if (v0 == v2) goto L_001a;
        v1.boxBackgroundColor = v2; // int
        com.google.android.material.textfield.TextInputLayout.applyBoxAttributes(v1);
        return;
    }

    public void method_43011() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.textfield.TextInputLayout.getContext -> android.content.Context
        result = com.google.android.material.textfield.TextInputLayout.getContext(v1);
        v0 = result;
        // static: androidx.core.content.ContextCompat.getColor -> int
        result = androidx.core.content.ContextCompat.getColor(v0, v2);
        v0 = result;
        com.google.android.material.textfield.TextInputLayout.setBoxBackgroundColor(v1, v0);
        return;
    }

    public void method_43012() {
        v1 = this;
        v2 = v7;
        v0 = v1.boxBackgroundMode; // int
        if (v2 != v0) goto L_0012;
        return;
        v1.boxBackgroundMode = v2; // int
        com.google.android.material.textfield.TextInputLayout.onApplyBoxBackgroundMode(v1);
        return;
    }

    public void method_43013() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.boxCornerRadiusTopStart; // float
        v0 = cmpl-float(v0, v2);
        if (v0 != null) goto L_0044;
        v0 = v1.boxCornerRadiusTopEnd; // float
        v0 = cmpl-float(v0, v3);
        if (v0 != null) goto L_0044;
        v0 = v1.boxCornerRadiusBottomEnd; // float
        v0 = cmpl-float(v0, v5);
        if (v0 != null) goto L_0044;
        v0 = v1.boxCornerRadiusBottomStart; // float
        v0 = cmpl-float(v0, v4);
        if (v0 == null) goto L_005a;
        v1.boxCornerRadiusTopStart = v2; // float
        v1.boxCornerRadiusTopEnd = v3; // float
        v1.boxCornerRadiusBottomEnd = v5; // float
        v1.boxCornerRadiusBottomStart = v4; // float
        com.google.android.material.textfield.TextInputLayout.applyBoxAttributes(v1);
        return;
    }

    public void method_43014() {
        v4 = this;
        v5 = v13;
        v6 = v14;
        v7 = v15;
        v8 = v16;
        // virtual: com.google.android.material.textfield.TextInputLayout.getContext -> android.content.Context
        result = com.google.android.material.textfield.TextInputLayout.getContext(v4);
        v0 = result;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v0, v5);
        v0 = result;
        // virtual: com.google.android.material.textfield.TextInputLayout.getContext -> android.content.Context
        result = com.google.android.material.textfield.TextInputLayout.getContext(v4);
        v1 = result;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v1);
        v1 = result;
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v1, v6);
        v1 = result;
        // virtual: com.google.android.material.textfield.TextInputLayout.getContext -> android.content.Context
        result = com.google.android.material.textfield.TextInputLayout.getContext(v4);
        v2 = result;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v2);
        v2 = result;
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v2, v7);
        v2 = result;
        // virtual: com.google.android.material.textfield.TextInputLayout.getContext -> android.content.Context
        result = com.google.android.material.textfield.TextInputLayout.getContext(v4);
        v3 = result;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v3);
        v3 = result;
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v3, v8);
        v3 = result;
        com.google.android.material.textfield.TextInputLayout.setBoxCornerRadii(v4, v0, v1, v2, v3);
        return;
    }

    public void method_43015() {
        v1 = this;
        v2 = v7;
        v0 = v1.focusedStrokeColor; // int
        if (v0 == v2) goto L_001a;
        v1.focusedStrokeColor = v2; // int
        com.google.android.material.textfield.TextInputLayout.updateTextInputBoxState(v1);
        return;
    }

    public void method_43016() {
        v3 = this;
        v4 = v9;
        v0 = v3.counterEnabled; // boolean
        if (v0 == v4) goto L_00b6;
        v0 = 2;
        if (v4 == null) goto L_009e;
        v1 = new androidx.appcompat.widget.AppCompatTextView();
        // virtual: com.google.android.material.textfield.TextInputLayout.getContext -> android.content.Context
        result = com.google.android.material.textfield.TextInputLayout.getContext(v3);
        v2 = result;
        v1 = /* new androidx.appcompat.widget.AppCompatTextView(v2); */ androidx.appcompat.widget.AppCompatTextView.<init>(v1, v2);
        v3.counterView = v1; // android.widget.TextView
        v2 = com.google.android.material.R$id.textinput_counter; // static int
        android.widget.TextView.setId(v1, v2);
        v1 = v3.typeface; // android.graphics.Typeface
        if (v1 == null) goto L_0048;
        v2 = v3.counterView; // android.widget.TextView
        android.widget.TextView.setTypeface(v2, v1);
        v1 = v3.counterView; // android.widget.TextView
        v2 = 1;
        android.widget.TextView.setMaxLines(v1, v2);
        v1 = v3.counterView; // android.widget.TextView
        v2 = v3.counterTextAppearance; // int
        com.google.android.material.textfield.TextInputLayout.setTextAppearanceCompatWithErrorFallback(v3, v1, v2);
        v1 = v3.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        v2 = v3.counterView; // android.widget.TextView
        com.google.android.material.textfield.IndicatorViewController.addIndicator(v1, v2, v0);
        v0 = v3.editText; // android.widget.EditText
        if (v0 != null) goto L_0084;
        v0 = 0;
        com.google.android.material.textfield.TextInputLayout.updateCounter(v3, v0);
        goto L_00b2;
        // virtual: android.widget.EditText.getText -> android.text.Editable
        result = android.widget.EditText.getText(v0);
        v0 = result;
        // interface: android.text.Editable.length -> int
        result = android.text.Editable.length(v0);
        v0 = result;
        com.google.android.material.textfield.TextInputLayout.updateCounter(v3, v0);
        goto L_00b2;
        v1 = v3.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        v2 = v3.counterView; // android.widget.TextView
        com.google.android.material.textfield.IndicatorViewController.removeIndicator(v1, v2, v0);
        v0 = 0;
        v3.counterView = v0; // android.widget.TextView
        v3.counterEnabled = v4; // boolean
        return;
    }

    public void method_43017() {
        v1 = this;
        v2 = v7;
        v0 = v1.counterMaxLength; // int
        if (v0 == v2) goto L_004e;
        if (v2 <= 0) goto L_001c;
        v1.counterMaxLength = v2; // int
        goto L_0022;
        v0 = -1;
        v1.counterMaxLength = v0; // int
        v0 = v1.counterEnabled; // boolean
        if (v0 == null) goto L_004e;
        v0 = v1.editText; // android.widget.EditText
        if (v0 != null) goto L_0038;
        v0 = 0;
        goto L_0048;
        // virtual: android.widget.EditText.getText -> android.text.Editable
        result = android.widget.EditText.getText(v0);
        v0 = result;
        // interface: android.text.Editable.length -> int
        result = android.text.Editable.length(v0);
        v0 = result;
        com.google.android.material.textfield.TextInputLayout.updateCounter(v1, v0);
        return;
    }

    public void method_43018() {
        v1 = this;
        v2 = v7;
        v1.defaultHintTextColor = v2; // android.content.res.ColorStateList
        v1.focusedTextColor = v2; // android.content.res.ColorStateList
        v0 = v1.editText; // android.widget.EditText
        if (v0 == null) goto L_0020;
        v0 = 0;
        com.google.android.material.textfield.TextInputLayout.updateLabelState(v1, v0);
        return;
    }

    public void method_43020() {
        v0 = this;
        v1 = v6;
        com.google.android.material.textfield.TextInputLayout.recursiveSetEnabled(v0, v1);
        android.widget.LinearLayout.setEnabled(v0, v1);
        return;
    }

    public void method_43021() {
        v1 = this;
        v2 = v7;
        v0 = v1.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        // virtual: com.google.android.material.textfield.IndicatorViewController.isErrorEnabled -> boolean
        result = com.google.android.material.textfield.IndicatorViewController.isErrorEnabled(v0);
        v0 = result;
        if (v0 != null) goto L_002e;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v2);
        v0 = result;
        if (v0 == null) goto L_0026;
        return;
        v0 = 1;
        com.google.android.material.textfield.TextInputLayout.setErrorEnabled(v1, v0);
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v2);
        v0 = result;
        if (v0 != null) goto L_0048;
        v0 = v1.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        com.google.android.material.textfield.IndicatorViewController.showError(v0, v2);
        goto L_0052;
        v0 = v1.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        com.google.android.material.textfield.IndicatorViewController.hideError(v0);
        return;
    }

    public void method_43022() {
        v1 = this;
        v2 = v7;
        v0 = v1.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        com.google.android.material.textfield.IndicatorViewController.setErrorEnabled(v0, v2);
        return;
    }

    public void method_43023() {
        v1 = this;
        v2 = v7;
        v0 = v1.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        com.google.android.material.textfield.IndicatorViewController.setErrorTextAppearance(v0, v2);
        return;
    }

    public void method_43024() {
        v1 = this;
        v2 = v7;
        v0 = v1.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        com.google.android.material.textfield.IndicatorViewController.setErrorViewTextColor(v0, v2);
        return;
    }

    public void method_43025() {
        v1 = this;
        v2 = v7;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v2);
        v0 = result;
        if (v0 == null) goto L_002c;
        // virtual: com.google.android.material.textfield.TextInputLayout.isHelperTextEnabled -> boolean
        result = com.google.android.material.textfield.TextInputLayout.isHelperTextEnabled(v1);
        v0 = result;
        if (v0 == null) goto L_004a;
        v0 = 0;
        com.google.android.material.textfield.TextInputLayout.setHelperTextEnabled(v1, v0);
        goto L_004a;
        // virtual: com.google.android.material.textfield.TextInputLayout.isHelperTextEnabled -> boolean
        result = com.google.android.material.textfield.TextInputLayout.isHelperTextEnabled(v1);
        v0 = result;
        if (v0 != null) goto L_0040;
        v0 = 1;
        com.google.android.material.textfield.TextInputLayout.setHelperTextEnabled(v1, v0);
        v0 = v1.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        com.google.android.material.textfield.IndicatorViewController.showHelper(v0, v2);
        return;
    }

    public void method_43026() {
        v1 = this;
        v2 = v7;
        v0 = v1.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        com.google.android.material.textfield.IndicatorViewController.setHelperTextViewTextColor(v0, v2);
        return;
    }

    public void method_43027() {
        v1 = this;
        v2 = v7;
        v0 = v1.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        com.google.android.material.textfield.IndicatorViewController.setHelperTextEnabled(v0, v2);
        return;
    }

    public void method_43028() {
        v1 = this;
        v2 = v7;
        v0 = v1.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        com.google.android.material.textfield.IndicatorViewController.setHelperTextAppearance(v0, v2);
        return;
    }

    public void method_43029() {
        v1 = this;
        v2 = v7;
        v0 = v1.hintEnabled; // boolean
        if (v0 == null) goto L_0020;
        com.google.android.material.textfield.TextInputLayout.setHintInternal(v1, v2);
        v0 = 2048;
        com.google.android.material.textfield.TextInputLayout.sendAccessibilityEvent(v1, v0);
        return;
    }

    public void method_43030() {
        v0 = this;
        v1 = v6;
        v0.hintAnimationEnabled = v1; // boolean
        return;
    }

    public void method_43031() {
        v3 = this;
        v4 = v9;
        v0 = v3.hintEnabled; // boolean
        if (v4 == v0) goto L_00ac;
        v3.hintEnabled = v4; // boolean
        v0 = 0;
        if (v4 != null) goto L_0060;
        v1 = 0;
        v3.isProvidingHint = v1; // boolean
        v1 = v3.hint; // java.lang.CharSequence
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v1);
        v1 = result;
        if (v1 != null) goto L_0056;
        v1 = v3.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getHint -> java.lang.CharSequence
        result = android.widget.EditText.getHint(v1);
        v1 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v1);
        v1 = result;
        if (v1 == null) goto L_0056;
        v1 = v3.editText; // android.widget.EditText
        v2 = v3.hint; // java.lang.CharSequence
        android.widget.EditText.setHint(v1, v2);
        com.google.android.material.textfield.TextInputLayout.setHintInternal(v3, v0);
        goto L_009e;
        v1 = v3.editText; // android.widget.EditText
        // virtual: android.widget.EditText.getHint -> java.lang.CharSequence
        result = android.widget.EditText.getHint(v1);
        v1 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v1);
        v2 = result;
        if (v2 != null) goto L_0098;
        v2 = v3.hint; // java.lang.CharSequence
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v2);
        v2 = result;
        if (v2 == null) goto L_008e;
        com.google.android.material.textfield.TextInputLayout.setHint(v3, v1);
        v2 = v3.editText; // android.widget.EditText
        android.widget.EditText.setHint(v2, v0);
        v0 = 1;
        v3.isProvidingHint = v0; // boolean
        v0 = v3.editText; // android.widget.EditText
        if (v0 == null) goto L_00ac;
        com.google.android.material.textfield.TextInputLayout.updateInputLayoutMargins(v3);
        return;
    }

    public void method_43033() {
        v1 = this;
        v2 = v7;
        v0 = v1.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        com.google.android.material.internal.CollapsingTextHelper.setCollapsedTextAppearance(v0, v2);
        v0 = v1.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        // virtual: com.google.android.material.internal.CollapsingTextHelper.getCollapsedTextColor -> android.content.res.ColorStateList
        result = com.google.android.material.internal.CollapsingTextHelper.getCollapsedTextColor(v0);
        v0 = result;
        v1.focusedTextColor = v0; // android.content.res.ColorStateList
        v0 = v1.editText; // android.widget.EditText
        if (v0 == null) goto L_0038;
        v0 = 0;
        com.google.android.material.textfield.TextInputLayout.updateLabelState(v1, v0);
        com.google.android.material.textfield.TextInputLayout.updateInputLayoutMargins(v1);
        return;
    }

    public void method_43035() {
        v1 = this;
        v2 = v7;
        if (v2 == null) goto L_0020;
        // virtual: com.google.android.material.textfield.TextInputLayout.getResources -> android.content.res.Resources
        result = com.google.android.material.textfield.TextInputLayout.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getText -> java.lang.CharSequence
        result = android.content.res.Resources.getText(v0, v2);
        v0 = result;
        goto L_0022;
        v0 = 0;
        com.google.android.material.textfield.TextInputLayout.setPasswordVisibilityToggleContentDescription(v1, v0);
        return;
    }

    public void method_43036() {
        v1 = this;
        v2 = v7;
        v1.passwordToggleContentDesc = v2; // java.lang.CharSequence
        v0 = v1.passwordToggleView; // com.google.android.material.internal.CheckableImageButton
        if (v0 == null) goto L_001a;
        com.google.android.material.internal.CheckableImageButton.setContentDescription(v0, v2);
        return;
    }

    public void method_43037() {
        v1 = this;
        v2 = v7;
        if (v2 == null) goto L_0020;
        // virtual: com.google.android.material.textfield.TextInputLayout.getContext -> android.content.Context
        result = com.google.android.material.textfield.TextInputLayout.getContext(v1);
        v0 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v0, v2);
        v0 = result;
        goto L_0022;
        v0 = 0;
        com.google.android.material.textfield.TextInputLayout.setPasswordVisibilityToggleDrawable(v1, v0);
        return;
    }

    public void method_43038() {
        v1 = this;
        v2 = v7;
        v1.passwordToggleDrawable = v2; // android.graphics.drawable.Drawable
        v0 = v1.passwordToggleView; // com.google.android.material.internal.CheckableImageButton
        if (v0 == null) goto L_001a;
        com.google.android.material.internal.CheckableImageButton.setImageDrawable(v0, v2);
        return;
    }

    public void method_43039() {
        v2 = this;
        v3 = v8;
        v0 = v2.passwordToggleEnabled; // boolean
        if (v0 == v3) goto L_0042;
        v2.passwordToggleEnabled = v3; // boolean
        if (v3 != null) goto L_0036;
        v0 = v2.passwordToggledVisible; // boolean
        if (v0 == null) goto L_0036;
        v0 = v2.editText; // android.widget.EditText
        if (v0 == null) goto L_0036;
        // static: android.text.method.PasswordTransformationMethod.getInstance -> android.text.method.PasswordTransformationMethod
        result = android.text.method.PasswordTransformationMethod.getInstance();
        v1 = result;
        android.widget.EditText.setTransformationMethod(v0, v1);
        v0 = 0;
        v2.passwordToggledVisible = v0; // boolean
        com.google.android.material.textfield.TextInputLayout.updatePasswordToggleView(v2);
        return;
    }

    public void method_43040() {
        v1 = this;
        v2 = v7;
        v1.passwordToggleTintList = v2; // android.content.res.ColorStateList
        v0 = 1;
        v1.hasPasswordToggleTintList = v0; // boolean
        com.google.android.material.textfield.TextInputLayout.applyPasswordToggleTint(v1);
        return;
    }

    public void method_43041() {
        v1 = this;
        v2 = v7;
        v1.passwordToggleTintMode = v2; // android.graphics.PorterDuff$Mode
        v0 = 1;
        v1.hasPasswordToggleTintMode = v0; // boolean
        com.google.android.material.textfield.TextInputLayout.applyPasswordToggleTint(v1);
        return;
    }

     void method_43042() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = 0;
        androidx.core.widget.TextViewCompat.setTextAppearance(v4, v5);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 23;
        if (v1 < v2) goto L_003c;
        // virtual: android.widget.TextView.getTextColors -> android.content.res.ColorStateList
        result = android.widget.TextView.getTextColors(v4);
        v1 = result;
        // virtual: android.content.res.ColorStateList.getDefaultColor -> int
        result = android.content.res.ColorStateList.getDefaultColor(v1);
        v1 = result;
        v2 = -65281;
        if (v1 != v2) goto L_003c;
        v0 = 1;
        goto L_0044;
        v1 = exception;
        v0 = 1;
        if (v0 == null) goto L_006c;
        v1 = com.google.android.material.R$style.TextAppearance_AppCompat_Caption; // static int
        androidx.core.widget.TextViewCompat.setTextAppearance(v4, v1);
        // virtual: com.google.android.material.textfield.TextInputLayout.getContext -> android.content.Context
        result = com.google.android.material.textfield.TextInputLayout.getContext(v3);
        v1 = result;
        v2 = com.google.android.material.R$color.design_error; // static int
        // static: androidx.core.content.ContextCompat.getColor -> int
        result = androidx.core.content.ContextCompat.getColor(v1, v2);
        v1 = result;
        android.widget.TextView.setTextColor(v4, v1);
        return;
    }

    public void method_43043() {
        v1 = this;
        v2 = v7;
        v0 = v1.editText; // android.widget.EditText
        if (v0 == null) goto L_0016;
        androidx.core.view.ViewCompat.setAccessibilityDelegate(v0, v2);
        return;
    }

    public void method_43044() {
        v1 = this;
        v2 = v7;
        v0 = v1.typeface; // android.graphics.Typeface
        if (v2 == v0) goto L_0036;
        v1.typeface = v2; // android.graphics.Typeface
        v0 = v1.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        com.google.android.material.internal.CollapsingTextHelper.setTypefaces(v0, v2);
        v0 = v1.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        com.google.android.material.textfield.IndicatorViewController.setTypefaces(v0, v2);
        v0 = v1.counterView; // android.widget.TextView
        if (v0 == null) goto L_0036;
        android.widget.TextView.setTypeface(v0, v2);
        return;
    }

     void method_43047() {
        v9 = this;
        v10 = v15;
        v0 = v9.counterOverflowed; // boolean
        v1 = v9.counterMaxLength; // int
        v2 = 0;
        v3 = -1;
        if (v1 != v3) goto L_003e;
        v1 = v9.counterView; // android.widget.TextView
        // static: java.lang.String.valueOf -> java.lang.String
        result = java.lang.String.valueOf(v10);
        v3 = result;
        android.widget.TextView.setText(v1, v3);
        v1 = v9.counterView; // android.widget.TextView
        v3 = 0;
        android.widget.TextView.setContentDescription(v1, v3);
        v9.counterOverflowed = v2; // boolean
        goto L_011c;
        v1 = v9.counterView; // android.widget.TextView
        // static: androidx.core.view.ViewCompat.getAccessibilityLiveRegion -> int
        result = androidx.core.view.ViewCompat.getAccessibilityLiveRegion(v1);
        v1 = result;
        v3 = 1;
        if (v1 != v3) goto L_005a;
        v1 = v9.counterView; // android.widget.TextView
        androidx.core.view.ViewCompat.setAccessibilityLiveRegion(v1, v2);
        v1 = v9.counterMaxLength; // int
        if (v10 <= v1) goto L_0068;
        v1 = 1;
        goto L_006a;
        v1 = 0;
        v9.counterOverflowed = v1; // boolean
        if (v0 == v1) goto L_009e;
        v4 = v9.counterView; // android.widget.TextView
        if (v1 == null) goto L_0082;
        v1 = v9.counterOverflowTextAppearance; // int
        goto L_0086;
        v1 = v9.counterTextAppearance; // int
        com.google.android.material.textfield.TextInputLayout.setTextAppearanceCompatWithErrorFallback(v9, v4, v1);
        v1 = v9.counterOverflowed; // boolean
        if (v1 == null) goto L_009e;
        v1 = v9.counterView; // android.widget.TextView
        androidx.core.view.ViewCompat.setAccessibilityLiveRegion(v1, v3);
        v1 = v9.counterView; // android.widget.TextView
        // virtual: com.google.android.material.textfield.TextInputLayout.getContext -> android.content.Context
        result = com.google.android.material.textfield.TextInputLayout.getContext(v9);
        v4 = result;
        v5 = com.google.android.material.R$string.character_counter_pattern; // static int
        v6 = 2;
        v7 = new java.lang.Object[v6];
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v10);
        v8 = result;
        v0[v7] = v8;
        v8 = v9.counterMaxLength; // int
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v8);
        v8 = result;
        v0[v7] = v8;
        // virtual: android.content.Context.getString -> java.lang.String
        result = android.content.Context.getString(v4, v5, v7);
        v4 = result;
        android.widget.TextView.setText(v1, v4);
        v1 = v9.counterView; // android.widget.TextView
        // virtual: com.google.android.material.textfield.TextInputLayout.getContext -> android.content.Context
        result = com.google.android.material.textfield.TextInputLayout.getContext(v9);
        v4 = result;
        v5 = com.google.android.material.R$string.character_counter_content_description; // static int
        v6 = new java.lang.Object[v6];
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v10);
        v7 = result;
        v0[v6] = v7;
        v7 = v9.counterMaxLength; // int
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v7);
        v7 = result;
        v0[v6] = v7;
        // virtual: android.content.Context.getString -> java.lang.String
        result = android.content.Context.getString(v4, v5, v6);
        v3 = result;
        android.widget.TextView.setContentDescription(v1, v3);
        v1 = v9.editText; // android.widget.EditText
        if (v1 == null) goto L_013e;
        v1 = v9.counterOverflowed; // boolean
        if (v0 == v1) goto L_013e;
        com.google.android.material.textfield.TextInputLayout.updateLabelState(v9, v2);
        com.google.android.material.textfield.TextInputLayout.updateTextInputBoxState(v9);
        com.google.android.material.textfield.TextInputLayout.updateEditTextBackground(v9);
        return;
    }

     void method_43048() {
        v3 = this;
        v0 = v3.editText; // android.widget.EditText
        if (v0 != null) goto L_000e;
        return;
        // virtual: android.widget.EditText.getBackground -> android.graphics.drawable.Drawable
        result = android.widget.EditText.getBackground(v0);
        v0 = result;
        if (v0 != null) goto L_001c;
        return;
        com.google.android.material.textfield.TextInputLayout.ensureBackgroundDrawableStateWorkaround(v3);
        // static: androidx.appcompat.widget.DrawableUtils.canSafelyMutateDrawable -> boolean
        result = androidx.appcompat.widget.DrawableUtils.canSafelyMutateDrawable(v0);
        v1 = result;
        if (v1 == null) goto L_0036;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v0);
        v0 = result;
        v1 = v3.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        // virtual: com.google.android.material.textfield.IndicatorViewController.errorShouldBeShown -> boolean
        result = com.google.android.material.textfield.IndicatorViewController.errorShouldBeShown(v1);
        v1 = result;
        if (v1 == null) goto L_0068;
        v1 = v3.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        // virtual: com.google.android.material.textfield.IndicatorViewController.getErrorViewCurrentTextColor -> int
        result = com.google.android.material.textfield.IndicatorViewController.getErrorViewCurrentTextColor(v1);
        v1 = result;
        v2 = android.graphics.PorterDuff$Mode.SRC_IN; // static android.graphics.PorterDuff$Mode
        // static: androidx.appcompat.widget.AppCompatDrawableManager.getPorterDuffColorFilter -> android.graphics.PorterDuffColorFilter
        result = androidx.appcompat.widget.AppCompatDrawableManager.getPorterDuffColorFilter(v1, v2);
        v1 = result;
        android.graphics.drawable.Drawable.setColorFilter(v0, v1);
        goto L_00a8;
        v1 = v3.counterOverflowed; // boolean
        if (v1 == null) goto L_0098;
        v1 = v3.counterView; // android.widget.TextView
        if (v1 == null) goto L_0098;
        // virtual: android.widget.TextView.getCurrentTextColor -> int
        result = android.widget.TextView.getCurrentTextColor(v1);
        v1 = result;
        v2 = android.graphics.PorterDuff$Mode.SRC_IN; // static android.graphics.PorterDuff$Mode
        // static: androidx.appcompat.widget.AppCompatDrawableManager.getPorterDuffColorFilter -> android.graphics.PorterDuffColorFilter
        result = androidx.appcompat.widget.AppCompatDrawableManager.getPorterDuffColorFilter(v1, v2);
        v1 = result;
        android.graphics.drawable.Drawable.setColorFilter(v0, v1);
        goto L_00a8;
        androidx.core.graphics.drawable.DrawableCompat.clearColorFilter(v0);
        v1 = v3.editText; // android.widget.EditText
        android.widget.EditText.refreshDrawableState(v1);
        return;
    }

     void method_43051() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        com.google.android.material.textfield.TextInputLayout.updateLabelState(v1, v2, v0);
        return;
    }

     void method_43055() {
        v4 = this;
        v0 = v4.boxBackground; // android.graphics.drawable.GradientDrawable
        if (v0 == null) goto L_0110;
        v0 = v4.boxBackgroundMode; // int
        if (v0 != null) goto L_0018;
        goto L_0110;
        v0 = v4.editText; // android.widget.EditText
        v1 = 1;
        v2 = 0;
        if (v0 == null) goto L_0036;
        // virtual: android.widget.EditText.hasFocus -> boolean
        result = android.widget.EditText.hasFocus(v0);
        v0 = result;
        if (v0 == null) goto L_0036;
        v0 = 1;
        goto L_0038;
        v0 = 0;
        v3 = v4.editText; // android.widget.EditText
        if (v3 == null) goto L_0050;
        // virtual: android.widget.EditText.isHovered -> boolean
        result = android.widget.EditText.isHovered(v3);
        v3 = result;
        if (v3 == null) goto L_0050;
        goto L_0052;
        v1 = 0;
        v2 = v4.boxBackgroundMode; // int
        v3 = 2;
        if (v2 != v3) goto L_010e;
        // virtual: com.google.android.material.textfield.TextInputLayout.isEnabled -> boolean
        result = com.google.android.material.textfield.TextInputLayout.isEnabled(v4);
        v2 = result;
        if (v2 != null) goto L_0074;
        v2 = v4.disabledColor; // int
        v4.boxStrokeColor = v2; // int
        goto L_00e0;
        v2 = v4.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        // virtual: com.google.android.material.textfield.IndicatorViewController.errorShouldBeShown -> boolean
        result = com.google.android.material.textfield.IndicatorViewController.errorShouldBeShown(v2);
        v2 = result;
        if (v2 == null) goto L_0098;
        v2 = v4.indicatorViewController; // com.google.android.material.textfield.IndicatorViewController
        // virtual: com.google.android.material.textfield.IndicatorViewController.getErrorViewCurrentTextColor -> int
        result = com.google.android.material.textfield.IndicatorViewController.getErrorViewCurrentTextColor(v2);
        v2 = result;
        v4.boxStrokeColor = v2; // int
        goto L_00e0;
        v2 = v4.counterOverflowed; // boolean
        if (v2 == null) goto L_00b8;
        v2 = v4.counterView; // android.widget.TextView
        if (v2 == null) goto L_00b8;
        // virtual: android.widget.TextView.getCurrentTextColor -> int
        result = android.widget.TextView.getCurrentTextColor(v2);
        v2 = result;
        v4.boxStrokeColor = v2; // int
        goto L_00e0;
        if (v0 == null) goto L_00c8;
        v2 = v4.focusedStrokeColor; // int
        v4.boxStrokeColor = v2; // int
        goto L_00e0;
        if (v1 == null) goto L_00d8;
        v2 = v4.hoveredStrokeColor; // int
        v4.boxStrokeColor = v2; // int
        goto L_00e0;
        v2 = v4.defaultStrokeColor; // int
        v4.boxStrokeColor = v2; // int
        if (v1 != null) goto L_00e8;
        if (v0 == null) goto L_0100;
        // virtual: com.google.android.material.textfield.TextInputLayout.isEnabled -> boolean
        result = com.google.android.material.textfield.TextInputLayout.isEnabled(v4);
        v2 = result;
        if (v2 == null) goto L_0100;
        v2 = v4.boxStrokeWidthFocusedPx; // int
        v4.boxStrokeWidthPx = v2; // int
        goto L_0108;
        v2 = v4.boxStrokeWidthDefaultPx; // int
        v4.boxStrokeWidthPx = v2; // int
        com.google.android.material.textfield.TextInputLayout.applyBoxAttributes(v4);
        return;
        return;
    }

}
