package com.google.android.material.appbar;

// Decompiled from: Lcom/google/android/material/appbar/CollapsingToolbarLayout;
public class CollapsingToolbarLayout extends android.widget.FrameLayout {

    // --- Static Fields ---
    private static final int DEFAULT_SCRIM_ANIMATION_DURATION;

    // --- Instance Fields ---
    final com.google.android.material.internal.CollapsingTextHelper collapsingTextHelper;
    private boolean collapsingTitleEnabled;
    private android.graphics.drawable.Drawable contentScrim;
     int currentOffset;
    private boolean drawCollapsingTitle;
    private android.view.View dummyView;
    private int expandedMarginBottom;
    private int expandedMarginEnd;
    private int expandedMarginStart;
    private int expandedMarginTop;
     androidx.core.view.WindowInsetsCompat lastInsets;
    private com.google.android.material.appbar.AppBarLayout$OnOffsetChangedListener onOffsetChangedListener;
    private boolean refreshToolbar;
    private int scrimAlpha;
    private long scrimAnimationDuration;
    private android.animation.ValueAnimator scrimAnimator;
    private int scrimVisibleHeightTrigger;
    private boolean scrimsAreShown;
     android.graphics.drawable.Drawable statusBarScrim;
    private final android.graphics.Rect tmpRect;
    private androidx.appcompat.widget.Toolbar toolbar;
    private android.view.View toolbarDirectChild;
    private int toolbarId;

    public void CollapsingToolbarLayout(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.appbar.CollapsingToolbarLayout(v2, v0); */ com.google.android.material.appbar.CollapsingToolbarLayout.<init>(v1, v2, v0);
        return;
    }

    public void CollapsingToolbarLayout(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new com.google.android.material.appbar.CollapsingToolbarLayout(v2, v3, v0); */ com.google.android.material.appbar.CollapsingToolbarLayout.<init>(v1, v2, v3, v0);
        return;
    }

    public void CollapsingToolbarLayout(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v10 = this;
        v11 = p0;
        v12 = p1;
        v13 = p2;
        v10 = /* new android.widget.FrameLayout(v11, v12, v13); */ android.widget.FrameLayout.<init>(v10, v11, v12, v13);
        v0 = 1;
        v10.refreshToolbar = v0; // boolean
        v1 = new android.graphics.Rect();
        v1 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v1);
        v10.tmpRect = v1; // android.graphics.Rect
        v1 = -1;
        v10.scrimVisibleHeightTrigger = v1; // int
        v2 = new com.google.android.material.internal.CollapsingTextHelper();
        v2 = /* new com.google.android.material.internal.CollapsingTextHelper(v10); */ com.google.android.material.internal.CollapsingTextHelper.<init>(v2, v10);
        v10.collapsingTextHelper = v2; // com.google.android.material.internal.CollapsingTextHelper
        v3 = com.google.android.material.animation.AnimationUtils.DECELERATE_INTERPOLATOR; // static android.animation.TimeInterpolator
        com.google.android.material.internal.CollapsingTextHelper.setTextSizeInterpolator(v2, v3);
        v6 = com.google.android.material.R$styleable.CollapsingToolbarLayout; // static int[]
        v8 = com.google.android.material.R$style.Widget_Design_CollapsingToolbar; // static int
        v3 = 0;
        v9 = new int[v3];
        v4 = v11;
        v5 = v12;
        v7 = v13;
        result = com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(v4, v5, v6, v7, v8, v9); // android.content.res.TypedArray
        v4 = result;
        v5 = com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleGravity; // static int
        v6 = 8388691;
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v4, v5, v6);
        v5 = result;
        com.google.android.material.internal.CollapsingTextHelper.setExpandedTextGravity(v2, v5);
        v5 = com.google.android.material.R$styleable.CollapsingToolbarLayout_collapsedTitleGravity; // static int
        v6 = 8388627;
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v4, v5, v6);
        v5 = result;
        com.google.android.material.internal.CollapsingTextHelper.setCollapsedTextGravity(v2, v5);
        v5 = com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMargin; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v4, v5, v3);
        v5 = result;
        v10.expandedMarginBottom = v5; // int
        v10.expandedMarginEnd = v5; // int
        v10.expandedMarginTop = v5; // int
        v10.expandedMarginStart = v5; // int
        v5 = com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMarginStart; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v4, v5);
        v5 = result;
        if (v5 == null) goto L_00d0;
        v5 = com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMarginStart; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v4, v5, v3);
        v5 = result;
        v10.expandedMarginStart = v5; // int
        v5 = com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMarginEnd; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v4, v5);
        v5 = result;
        if (v5 == null) goto L_00f0;
        v5 = com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMarginEnd; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v4, v5, v3);
        v5 = result;
        v10.expandedMarginEnd = v5; // int
        v5 = com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMarginTop; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v4, v5);
        v5 = result;
        if (v5 == null) goto L_0110;
        v5 = com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMarginTop; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v4, v5, v3);
        v5 = result;
        v10.expandedMarginTop = v5; // int
        v5 = com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMarginBottom; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v4, v5);
        v5 = result;
        if (v5 == null) goto L_0130;
        v5 = com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMarginBottom; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v4, v5, v3);
        v5 = result;
        v10.expandedMarginBottom = v5; // int
        v5 = com.google.android.material.R$styleable.CollapsingToolbarLayout_titleEnabled; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v4, v5, v0);
        v0 = result;
        v10.collapsingTitleEnabled = v0; // boolean
        v0 = com.google.android.material.R$styleable.CollapsingToolbarLayout_title; // static int
        // virtual: android.content.res.TypedArray.getText -> java.lang.CharSequence
        result = android.content.res.TypedArray.getText(v4, v0);
        v0 = result;
        com.google.android.material.appbar.CollapsingToolbarLayout.setTitle(v10, v0);
        v0 = com.google.android.material.R$style.TextAppearance_Design_CollapsingToolbar_Expanded; // static int
        com.google.android.material.internal.CollapsingTextHelper.setExpandedTextAppearance(v2, v0);
        v0 = androidx.appcompat.R$style.TextAppearance_AppCompat_Widget_ActionBar_Title; // static int
        com.google.android.material.internal.CollapsingTextHelper.setCollapsedTextAppearance(v2, v0);
        v0 = com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleTextAppearance; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v4, v0);
        v0 = result;
        if (v0 == null) goto L_0188;
        v0 = com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleTextAppearance; // static int
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v4, v0, v3);
        v0 = result;
        com.google.android.material.internal.CollapsingTextHelper.setExpandedTextAppearance(v2, v0);
        v0 = com.google.android.material.R$styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v4, v0);
        v0 = result;
        if (v0 == null) goto L_01aa;
        v0 = com.google.android.material.R$styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance; // static int
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v4, v0, v3);
        v0 = result;
        com.google.android.material.internal.CollapsingTextHelper.setCollapsedTextAppearance(v2, v0);
        v0 = com.google.android.material.R$styleable.CollapsingToolbarLayout_scrimVisibleHeightTrigger; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v4, v0, v1);
        v0 = result;
        v10.scrimVisibleHeightTrigger = v0; // int
        v0 = com.google.android.material.R$styleable.CollapsingToolbarLayout_scrimAnimationDuration; // static int
        v2 = 600;
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v4, v0, v2);
        v0 = result;
        v5 = (long) v0;
        v10.scrimAnimationDuration = v5; // long
        v0 = com.google.android.material.R$styleable.CollapsingToolbarLayout_contentScrim; // static int
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v4, v0);
        v0 = result;
        com.google.android.material.appbar.CollapsingToolbarLayout.setContentScrim(v10, v0);
        v0 = com.google.android.material.R$styleable.CollapsingToolbarLayout_statusBarScrim; // static int
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v4, v0);
        v0 = result;
        com.google.android.material.appbar.CollapsingToolbarLayout.setStatusBarScrim(v10, v0);
        v0 = com.google.android.material.R$styleable.CollapsingToolbarLayout_toolbarId; // static int
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v4, v0, v1);
        v0 = result;
        v10.toolbarId = v0; // int
        android.content.res.TypedArray.recycle(v4);
        com.google.android.material.appbar.CollapsingToolbarLayout.setWillNotDraw(v10, v3);
        v0 = new com.google.android.material.appbar.CollapsingToolbarLayout$1();
        v0 = /* new com.google.android.material.appbar.CollapsingToolbarLayout$1(v10); */ com.google.android.material.appbar.CollapsingToolbarLayout$1.<init>(v0, v10);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(v10, v0);
        return;
    }

    private void animateScrim(int p0) {
        v4 = this;
        v5 = p0;
        com.google.android.material.appbar.CollapsingToolbarLayout.ensureToolbar(v4);
        v0 = v4.scrimAnimator; // android.animation.ValueAnimator
        if (v0 != null) goto L_0064;
        v0 = new android.animation.ValueAnimator();
        v0 = /* new android.animation.ValueAnimator(); */ android.animation.ValueAnimator.<init>(v0);
        v4.scrimAnimator = v0; // android.animation.ValueAnimator
        v1 = v4.scrimAnimationDuration; // long
        // virtual: android.animation.ValueAnimator.setDuration -> android.animation.ValueAnimator
        result = android.animation.ValueAnimator.setDuration(v0, v1, v2);
        v0 = v4.scrimAnimator; // android.animation.ValueAnimator
        v1 = v4.scrimAlpha; // int
        if (v5 <= v1) goto L_0042;
        v1 = com.google.android.material.animation.AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR; // static android.animation.TimeInterpolator
        goto L_0046;
        v1 = com.google.android.material.animation.AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR; // static android.animation.TimeInterpolator
        android.animation.ValueAnimator.setInterpolator(v0, v1);
        v0 = v4.scrimAnimator; // android.animation.ValueAnimator
        v1 = new com.google.android.material.appbar.CollapsingToolbarLayout$2();
        v1 = /* new com.google.android.material.appbar.CollapsingToolbarLayout$2(v4); */ com.google.android.material.appbar.CollapsingToolbarLayout$2.<init>(v1, v4);
        android.animation.ValueAnimator.addUpdateListener(v0, v1);
        goto L_007a;
        // virtual: android.animation.ValueAnimator.isRunning -> boolean
        result = android.animation.ValueAnimator.isRunning(v0);
        v0 = result;
        if (v0 == null) goto L_007a;
        v0 = v4.scrimAnimator; // android.animation.ValueAnimator
        android.animation.ValueAnimator.cancel(v0);
        v0 = v4.scrimAnimator; // android.animation.ValueAnimator
        v1 = 2;
        v1 = new int[v1];
        v2 = 0;
        v3 = v4.scrimAlpha; // int
        v0[v1] = v3;
        v2 = 1;
        v0[v1] = v5;
        android.animation.ValueAnimator.setIntValues(v0, v1);
        v0 = v4.scrimAnimator; // android.animation.ValueAnimator
        android.animation.ValueAnimator.start(v0);
        return;
    }

    private void ensureToolbar() {
        v5 = this;
        v0 = v5.refreshToolbar; // boolean
        if (v0 != null) goto L_000e;
        return;
        v0 = 0;
        v5.toolbar = v0; // androidx.appcompat.widget.Toolbar
        v5.toolbarDirectChild = v0; // android.view.View
        v0 = v5.toolbarId; // int
        v1 = -1;
        if (v0 == v1) goto L_0042;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.findViewById -> android.view.View
        result = com.google.android.material.appbar.CollapsingToolbarLayout.findViewById(v5, v0);
        v0 = result;
        v0 = (androidx.appcompat.widget.Toolbar) v0;
        v5.toolbar = v0; // androidx.appcompat.widget.Toolbar
        if (v0 == null) goto L_0042;
        // direct: com.google.android.material.appbar.CollapsingToolbarLayout.findDirectChild -> android.view.View
        result = com.google.android.material.appbar.CollapsingToolbarLayout.findDirectChild(v5, v0);
        v0 = result;
        v5.toolbarDirectChild = v0; // android.view.View
        v0 = v5.toolbar; // androidx.appcompat.widget.Toolbar
        if (v0 != null) goto L_0080;
        v0 = 0;
        v1 = 0;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getChildCount -> int
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getChildCount(v5);
        v2 = result;
        if (v1 >= v2) goto L_007c;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getChildAt -> android.view.View
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getChildAt(v5, v1);
        v3 = result;
        v4 = (v3 instanceof androidx.appcompat.widget.Toolbar) ? 1 : 0;
        if (v4 == null) goto L_0074;
        v0 = v3;
        v0 = (androidx.appcompat.widget.Toolbar) v0;
        goto L_007c;
        v1 = v1 + 1;
        goto L_0056;
        v5.toolbar = v0; // androidx.appcompat.widget.Toolbar
        com.google.android.material.appbar.CollapsingToolbarLayout.updateDummyView(v5);
        v0 = 0;
        v5.refreshToolbar = v0; // boolean
        return;
    }

    private android.view.View findDirectChild(android.view.View p0) {
        v3 = this;
        v4 = p0;
        v0 = v4;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v4);
        v1 = result;
        if (v1 == v3) goto L_0034;
        if (v1 == null) goto L_0034;
        v2 = (v1 instanceof android.view.View) ? 1 : 0;
        if (v2 == null) goto L_0028;
        v0 = v1;
        v0 = (android.view.View) v0;
        // interface: android.view.ViewParent.getParent -> android.view.ViewParent
        result = android.view.ViewParent.getParent(v1);
        v1 = result;
        goto L_0012;
        return v0;
    }

    private static int getHeightWithMargins(android.view.View p0) {
        v4 = p0;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        v1 = (v0 instanceof android.view.ViewGroup$MarginLayoutParams) ? 1 : 0;
        if (v1 == null) goto L_0030;
        v1 = v0;
        v1 = (android.view.ViewGroup$MarginLayoutParams) v0;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v4);
        v2 = result;
        v3 = v1.topMargin; // int
        v2 += v3;
        v3 = v1.bottomMargin; // int
        v2 += v3;
        return v2;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v4);
        v1 = result;
        return v1;
    }

    static com.google.android.material.appbar.ViewOffsetHelper getViewOffsetHelper(android.view.View p0) {
        v2 = p0;
        v0 = com.google.android.material.R$id.view_offset_helper; // static int
        // virtual: android.view.View.getTag -> java.lang.Object
        result = android.view.View.getTag(v2, v0);
        v0 = result;
        v0 = (com.google.android.material.appbar.ViewOffsetHelper) v0;
        if (v0 != null) goto L_002e;
        v1 = new com.google.android.material.appbar.ViewOffsetHelper();
        v1 = /* new com.google.android.material.appbar.ViewOffsetHelper(v2); */ com.google.android.material.appbar.ViewOffsetHelper.<init>(v1, v2);
        v0 = v1;
        v1 = com.google.android.material.R$id.view_offset_helper; // static int
        android.view.View.setTag(v2, v1, v0);
        return v0;
    }

    private boolean isToolbarChild(android.view.View p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.toolbarDirectChild; // android.view.View
        v1 = 1;
        v2 = 0;
        if (v0 == null) goto L_0024;
        if (v0 != v3) goto L_001c;
        goto L_0024;
        if (v4 != v0) goto L_0030;
        goto L_002c;
        v0 = v3.toolbar; // androidx.appcompat.widget.Toolbar
        if (v4 != v0) goto L_0030;
        goto L_0032;
        v1 = 0;
        return v1;
    }

    private void updateContentDescriptionFromTitle() {
        v1 = this;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getTitle -> java.lang.CharSequence
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getTitle(v1);
        v0 = result;
        com.google.android.material.appbar.CollapsingToolbarLayout.setContentDescription(v1, v0);
        return;
    }

    private void updateDummyView() {
        v3 = this;
        v0 = v3.collapsingTitleEnabled; // boolean
        if (v0 != null) goto L_0034;
        v0 = v3.dummyView; // android.view.View
        if (v0 == null) goto L_0034;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v0 = result;
        v1 = (v0 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v1 == null) goto L_0034;
        v1 = v0;
        v1 = (android.view.ViewGroup) v0;
        v2 = v3.dummyView; // android.view.View
        android.view.ViewGroup.removeView(v1, v2);
        v0 = v3.collapsingTitleEnabled; // boolean
        if (v0 == null) goto L_0082;
        v0 = v3.toolbar; // androidx.appcompat.widget.Toolbar
        if (v0 == null) goto L_0082;
        v0 = v3.dummyView; // android.view.View
        if (v0 != null) goto L_0062;
        v0 = new android.view.View();
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getContext -> android.content.Context
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getContext(v3);
        v1 = result;
        v0 = /* new android.view.View(v1); */ android.view.View.<init>(v0, v1);
        v3.dummyView = v0; // android.view.View
        v0 = v3.dummyView; // android.view.View
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v0 = result;
        if (v0 != null) goto L_0082;
        v0 = v3.toolbar; // androidx.appcompat.widget.Toolbar
        v1 = v3.dummyView; // android.view.View
        v2 = -1;
        androidx.appcompat.widget.Toolbar.addView(v0, v1, v2, v2);
        return;
    }

    protected void method_37530() {
        v1 = this;
        v2 = v7;
        v0 = (v2 instanceof com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams) ? 1 : 0;
        return v0;
    }

    public void method_37531() {
        v6 = this;
        v7 = v12;
        android.widget.FrameLayout.draw(v6, v7);
        com.google.android.material.appbar.CollapsingToolbarLayout.ensureToolbar(v6);
        v0 = v6.toolbar; // androidx.appcompat.widget.Toolbar
        if (v0 != null) goto L_0048;
        v0 = v6.contentScrim; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0048;
        v1 = v6.scrimAlpha; // int
        if (v1 <= 0) goto L_0048;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v0);
        v0 = result;
        v1 = v6.scrimAlpha; // int
        android.graphics.drawable.Drawable.setAlpha(v0, v1);
        v0 = v6.contentScrim; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v0, v7);
        v0 = v6.collapsingTitleEnabled; // boolean
        if (v0 == null) goto L_0062;
        v0 = v6.drawCollapsingTitle; // boolean
        if (v0 == null) goto L_0062;
        v0 = v6.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        com.google.android.material.internal.CollapsingTextHelper.draw(v0, v7);
        v0 = v6.statusBarScrim; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_00ce;
        v0 = v6.scrimAlpha; // int
        if (v0 <= 0) goto L_00ce;
        v0 = v6.lastInsets; // androidx.core.view.WindowInsetsCompat
        v1 = 0;
        if (v0 == null) goto L_0088;
        // virtual: androidx.core.view.WindowInsetsCompat.getSystemWindowInsetTop -> int
        result = androidx.core.view.WindowInsetsCompat.getSystemWindowInsetTop(v0);
        v0 = result;
        goto L_008a;
        v0 = 0;
        if (v0 <= 0) goto L_00ce;
        v2 = v6.statusBarScrim; // android.graphics.drawable.Drawable
        v3 = v6.currentOffset; // int
        v3 = -v3;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getWidth -> int
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getWidth(v6);
        v4 = result;
        v5 = v6.currentOffset; // int
        v5 = v0 - v5;
        android.graphics.drawable.Drawable.setBounds(v2, v1, v3, v4, v5);
        v1 = v6.statusBarScrim; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v1);
        v1 = result;
        v2 = v6.scrimAlpha; // int
        android.graphics.drawable.Drawable.setAlpha(v1, v2);
        v1 = v6.statusBarScrim; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v1, v7);
        return;
    }

    protected void method_37532() {
        v3 = this;
        v4 = v12;
        v5 = v13;
        v6 = v0;
        v0 = 0;
        v1 = v3.contentScrim; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_0050;
        v1 = v3.scrimAlpha; // int
        if (v1 <= 0) goto L_0050;
        // direct: com.google.android.material.appbar.CollapsingToolbarLayout.isToolbarChild -> boolean
        result = com.google.android.material.appbar.CollapsingToolbarLayout.isToolbarChild(v3, v5);
        v1 = result;
        if (v1 == null) goto L_0050;
        v1 = v3.contentScrim; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v1);
        v1 = result;
        v2 = v3.scrimAlpha; // int
        android.graphics.drawable.Drawable.setAlpha(v1, v2);
        v1 = v3.contentScrim; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v1, v4);
        v0 = 1;
        // super: android.widget.FrameLayout.drawChild -> boolean
        result = android.widget.FrameLayout.drawChild(v3, v4, v5, v6, v7);
        v1 = result;
        if (v1 != null) goto L_006a;
        if (v0 == null) goto L_0064;
        goto L_006a;
        v1 = 0;
        goto L_006c;
        v1 = 1;
        return v1;
    }

    protected void method_37533() {
        v4 = this;
        android.widget.FrameLayout.drawableStateChanged(v4);
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getDrawableState -> int[]
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getDrawableState(v4);
        v0 = result;
        v1 = 0;
        v2 = v4.statusBarScrim; // android.graphics.drawable.Drawable
        if (v2 == null) goto L_0032;
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v2);
        v3 = result;
        if (v3 == null) goto L_0032;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v2, v0);
        v3 = result;
        v1 |= v3;
        v2 = v4.contentScrim; // android.graphics.drawable.Drawable
        if (v2 == null) goto L_0050;
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v2);
        v3 = result;
        if (v3 == null) goto L_0050;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v2, v0);
        v3 = result;
        v1 |= v3;
        v3 = v4.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        if (v3 == null) goto L_0062;
        // virtual: com.google.android.material.internal.CollapsingTextHelper.setState -> boolean
        result = com.google.android.material.internal.CollapsingTextHelper.setState(v3, v0);
        v3 = result;
        v1 |= v3;
        if (v1 == null) goto L_006c;
        com.google.android.material.appbar.CollapsingToolbarLayout.invalidate(v4);
        return;
    }

    protected void method_37537() {
        v1 = this;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.generateDefaultLayoutParams -> com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams
        result = com.google.android.material.appbar.CollapsingToolbarLayout.generateDefaultLayoutParams(v1);
        v0 = result;
        return v0;
    }

    protected void method_37538() {
        v1 = this;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.generateDefaultLayoutParams -> com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams
        result = com.google.android.material.appbar.CollapsingToolbarLayout.generateDefaultLayoutParams(v1);
        v0 = result;
        return v0;
    }

    protected void method_37539() {
        v2 = this;
        v0 = new com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams();
        v1 = -1;
        v0 = /* new com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams(v1, v1); */ com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams.<init>(v0, v1, v1);
        return v0;
    }

    public void method_37540() {
        v0 = this;
        v1 = v6;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.generateLayoutParams -> android.widget.FrameLayout$LayoutParams
        result = com.google.android.material.appbar.CollapsingToolbarLayout.generateLayoutParams(v0, v1);
        v1 = result;
        return v1;
    }

    protected void method_37541() {
        v0 = this;
        v1 = v6;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.generateLayoutParams -> android.widget.FrameLayout$LayoutParams
        result = com.google.android.material.appbar.CollapsingToolbarLayout.generateLayoutParams(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_37542() {
        v2 = this;
        v3 = v8;
        v0 = new com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams();
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getContext -> android.content.Context
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getContext(v2);
        v1 = result;
        v0 = /* new com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams(v1, v3); */ com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams.<init>(v0, v1, v3);
        return v0;
    }

    protected void method_37543() {
        v1 = this;
        v2 = v7;
        v0 = new com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams();
        v0 = /* new com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams(v2); */ com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams.<init>(v0, v2);
        return v0;
    }

    public void method_37546() {
        v1 = this;
        v0 = v1.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        // virtual: com.google.android.material.internal.CollapsingTextHelper.getCollapsedTextGravity -> int
        result = com.google.android.material.internal.CollapsingTextHelper.getCollapsedTextGravity(v0);
        v0 = result;
        return v0;
    }

    public void method_37547() {
        v1 = this;
        v0 = v1.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        // virtual: com.google.android.material.internal.CollapsingTextHelper.getCollapsedTypeface -> android.graphics.Typeface
        result = com.google.android.material.internal.CollapsingTextHelper.getCollapsedTypeface(v0);
        v0 = result;
        return v0;
    }

    public void method_37548() {
        v1 = this;
        v0 = v1.contentScrim; // android.graphics.drawable.Drawable
        return v0;
    }

    public void method_37551() {
        v1 = this;
        v0 = v1.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        // virtual: com.google.android.material.internal.CollapsingTextHelper.getExpandedTextGravity -> int
        result = com.google.android.material.internal.CollapsingTextHelper.getExpandedTextGravity(v0);
        v0 = result;
        return v0;
    }

    public void method_37552() {
        v1 = this;
        v0 = v1.expandedMarginBottom; // int
        return v0;
    }

    public void method_37553() {
        v1 = this;
        v0 = v1.expandedMarginEnd; // int
        return v0;
    }

    public void method_37554() {
        v1 = this;
        v0 = v1.expandedMarginStart; // int
        return v0;
    }

    public void method_37555() {
        v1 = this;
        v0 = v1.expandedMarginTop; // int
        return v0;
    }

    public void method_37556() {
        v1 = this;
        v0 = v1.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        // virtual: com.google.android.material.internal.CollapsingTextHelper.getExpandedTypeface -> android.graphics.Typeface
        result = com.google.android.material.internal.CollapsingTextHelper.getExpandedTypeface(v0);
        v0 = result;
        return v0;
    }

    final void method_37559() {
        v4 = this;
        v5 = v10;
        // static: com.google.android.material.appbar.CollapsingToolbarLayout.getViewOffsetHelper -> com.google.android.material.appbar.ViewOffsetHelper
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getViewOffsetHelper(v5);
        v0 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v5);
        v1 = result;
        v1 = (com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams) v0;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getHeight -> int
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getHeight(v4);
        v2 = result;
        // virtual: com.google.android.material.appbar.ViewOffsetHelper.getLayoutTop -> int
        result = com.google.android.material.appbar.ViewOffsetHelper.getLayoutTop(v0);
        v3 = result;
        v2 -= v3;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v5);
        v3 = result;
        v2 -= v3;
        v3 = v1.bottomMargin; // int
        v2 -= v3;
        return v2;
    }

     void method_37562() {
        v1 = this;
        v0 = v1.scrimAlpha; // int
        return v0;
    }

    public void method_37563() {
        v2 = this;
        v0 = v2.scrimAnimationDuration; // long
        return v0;
    }

    public void method_37564() {
        v4 = this;
        v0 = v4.scrimVisibleHeightTrigger; // int
        if (v0 < 0) goto L_000e;
        return v0;
        v0 = v4.lastInsets; // androidx.core.view.WindowInsetsCompat
        if (v0 == null) goto L_0022;
        // virtual: androidx.core.view.WindowInsetsCompat.getSystemWindowInsetTop -> int
        result = androidx.core.view.WindowInsetsCompat.getSystemWindowInsetTop(v0);
        v0 = result;
        goto L_0024;
        v0 = 0;
        // static: androidx.core.view.ViewCompat.getMinimumHeight -> int
        result = androidx.core.view.ViewCompat.getMinimumHeight(v4);
        v1 = result;
        if (v1 <= 0) goto L_0048;
        v2 = v1 * 2;
        v2 += v0;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getHeight -> int
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getHeight(v4);
        v3 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v2, v3);
        v2 = result;
        return v2;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getHeight -> int
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getHeight(v4);
        v2 = result;
        v2 = v2 / 3;
        return v2;
    }

    public void method_37565() {
        v1 = this;
        v0 = v1.statusBarScrim; // android.graphics.drawable.Drawable
        return v0;
    }

    public void method_37566() {
        v1 = this;
        v0 = v1.collapsingTitleEnabled; // boolean
        if (v0 == null) goto L_001c;
        v0 = v1.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        // virtual: com.google.android.material.internal.CollapsingTextHelper.getText -> java.lang.CharSequence
        result = com.google.android.material.internal.CollapsingTextHelper.getText(v0);
        v0 = result;
        goto L_001e;
        v0 = 0;
        return v0;
    }

    public void method_37572() {
        v1 = this;
        v0 = v1.collapsingTitleEnabled; // boolean
        return v0;
    }

    protected void method_37574() {
        v3 = this;
        android.widget.FrameLayout.onAttachedToWindow(v3);
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getParent -> android.view.ViewParent
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getParent(v3);
        v0 = result;
        v1 = (v0 instanceof com.google.android.material.appbar.AppBarLayout) ? 1 : 0;
        if (v1 == null) goto L_005a;
        v1 = v0;
        v1 = (android.view.View) v0;
        // static: androidx.core.view.ViewCompat.getFitsSystemWindows -> boolean
        result = androidx.core.view.ViewCompat.getFitsSystemWindows(v1);
        v1 = result;
        androidx.core.view.ViewCompat.setFitsSystemWindows(v3, v1);
        v1 = v3.onOffsetChangedListener; // com.google.android.material.appbar.AppBarLayout$OnOffsetChangedListener
        if (v1 != null) goto L_0044;
        v1 = new com.google.android.material.appbar.CollapsingToolbarLayout$OffsetUpdateListener();
        v1 = /* new com.google.android.material.appbar.CollapsingToolbarLayout$OffsetUpdateListener(v3); */ com.google.android.material.appbar.CollapsingToolbarLayout$OffsetUpdateListener.<init>(v1, v3);
        v3.onOffsetChangedListener = v1; // com.google.android.material.appbar.AppBarLayout$OnOffsetChangedListener
        v1 = v0;
        v1 = (com.google.android.material.appbar.AppBarLayout) v0;
        v2 = v3.onOffsetChangedListener; // com.google.android.material.appbar.AppBarLayout$OnOffsetChangedListener
        com.google.android.material.appbar.AppBarLayout.addOnOffsetChangedListener(v1, v2);
        androidx.core.view.ViewCompat.requestApplyInsets(v3);
        return;
    }

    protected void method_37575() {
        v3 = this;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getParent -> android.view.ViewParent
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getParent(v3);
        v0 = result;
        v1 = v3.onOffsetChangedListener; // com.google.android.material.appbar.AppBarLayout$OnOffsetChangedListener
        if (v1 == null) goto L_0028;
        v2 = (v0 instanceof com.google.android.material.appbar.AppBarLayout) ? 1 : 0;
        if (v2 == null) goto L_0028;
        v2 = v0;
        v2 = (com.google.android.material.appbar.AppBarLayout) v0;
        com.google.android.material.appbar.AppBarLayout.removeOnOffsetChangedListener(v2, v1);
        android.widget.FrameLayout.onDetachedFromWindow(v3);
        return;
    }

    protected void method_37576() {
        v8 = this;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        v12 = v21;
        v13 = v22;
        android.widget.FrameLayout.onLayout(v8, v9, v10, v11, v12, v13);
        v0 = v8.lastInsets; // androidx.core.view.WindowInsetsCompat
        if (v0 == null) goto L_006a;
        // virtual: androidx.core.view.WindowInsetsCompat.getSystemWindowInsetTop -> int
        result = androidx.core.view.WindowInsetsCompat.getSystemWindowInsetTop(v0);
        v0 = result;
        v1 = 0;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getChildCount -> int
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getChildCount(v8);
        v2 = result;
        if (v1 >= v2) goto L_006a;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getChildAt -> android.view.View
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getChildAt(v8, v1);
        v3 = result;
        // static: androidx.core.view.ViewCompat.getFitsSystemWindows -> boolean
        result = androidx.core.view.ViewCompat.getFitsSystemWindows(v3);
        v4 = result;
        if (v4 != null) goto L_0062;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v3);
        v4 = result;
        if (v4 >= v0) goto L_0062;
        androidx.core.view.ViewCompat.offsetTopAndBottom(v3, v0);
        v1 = v1 + 1;
        goto L_0038;
        v0 = v8.collapsingTitleEnabled; // boolean
        if (v0 == null) goto L_01c4;
        v0 = v8.dummyView; // android.view.View
        if (v0 == null) goto L_01c4;
        // static: androidx.core.view.ViewCompat.isAttachedToWindow -> boolean
        result = androidx.core.view.ViewCompat.isAttachedToWindow(v0);
        v0 = result;
        v1 = 0;
        v2 = 1;
        if (v0 == null) goto L_00a2;
        v0 = v8.dummyView; // android.view.View
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v0);
        v0 = result;
        if (v0 != null) goto L_00a2;
        v0 = 1;
        goto L_00a4;
        v0 = 0;
        v8.drawCollapsingTitle = v0; // boolean
        if (v0 == null) goto L_01c4;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v8);
        v0 = result;
        if (v0 != v2) goto L_00bc;
        v1 = 1;
        v0 = v1;
        v1 = v8.toolbarDirectChild; // android.view.View
        if (v1 == null) goto L_00ca;
        goto L_00ce;
        v1 = v8.toolbar; // androidx.appcompat.widget.Toolbar
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getMaxOffsetForPinChild -> int
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getMaxOffsetForPinChild(v8, v1);
        v1 = result;
        v2 = v8.dummyView; // android.view.View
        v3 = v8.tmpRect; // android.graphics.Rect
        com.google.android.material.internal.DescendantOffsetUtils.getDescendantRect(v8, v2, v3);
        v2 = v8.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        v3 = v8.tmpRect; // android.graphics.Rect
        v3 = v3.left; // int
        if (v0 == null) goto L_0104;
        v4 = v8.toolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.getTitleMarginEnd -> int
        result = androidx.appcompat.widget.Toolbar.getTitleMarginEnd(v4);
        v4 = result;
        goto L_0110;
        v4 = v8.toolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.getTitleMarginStart -> int
        result = androidx.appcompat.widget.Toolbar.getTitleMarginStart(v4);
        v4 = result;
        v3 += v4;
        v4 = v8.tmpRect; // android.graphics.Rect
        v4 = v4.top; // int
        v4 += v1;
        v5 = v8.toolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.getTitleMarginTop -> int
        result = androidx.appcompat.widget.Toolbar.getTitleMarginTop(v5);
        v5 = result;
        v4 += v5;
        v5 = v8.tmpRect; // android.graphics.Rect
        v5 = v5.right; // int
        if (v0 == null) goto L_0146;
        v6 = v8.toolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.getTitleMarginStart -> int
        result = androidx.appcompat.widget.Toolbar.getTitleMarginStart(v6);
        v6 = result;
        goto L_0152;
        v6 = v8.toolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.getTitleMarginEnd -> int
        result = androidx.appcompat.widget.Toolbar.getTitleMarginEnd(v6);
        v6 = result;
        v5 += v6;
        v6 = v8.tmpRect; // android.graphics.Rect
        v6 = v6.bottom; // int
        v6 += v1;
        v7 = v8.toolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.getTitleMarginBottom -> int
        result = androidx.appcompat.widget.Toolbar.getTitleMarginBottom(v7);
        v7 = result;
        v6 -= v7;
        com.google.android.material.internal.CollapsingTextHelper.setCollapsedBounds(v2, v3, v4, v5, v6);
        v2 = v8.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        if (v0 == null) goto L_0182;
        v3 = v8.expandedMarginEnd; // int
        goto L_0186;
        v3 = v8.expandedMarginStart; // int
        v4 = v8.tmpRect; // android.graphics.Rect
        v4 = v4.top; // int
        v5 = v8.expandedMarginTop; // int
        v4 += v5;
        v5 = v12 - v10;
        if (v0 == null) goto L_01a4;
        v6 = v8.expandedMarginStart; // int
        goto L_01a8;
        v6 = v8.expandedMarginEnd; // int
        v5 -= v6;
        v6 = v13 - v11;
        v7 = v8.expandedMarginBottom; // int
        v6 -= v7;
        com.google.android.material.internal.CollapsingTextHelper.setExpandedBounds(v2, v3, v4, v5, v6);
        v2 = v8.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        com.google.android.material.internal.CollapsingTextHelper.recalculate(v2);
        v0 = 0;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getChildCount -> int
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getChildCount(v8);
        v1 = result;
        if (v0 >= v1) goto L_01f0;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getChildAt -> android.view.View
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getChildAt(v8, v0);
        v2 = result;
        // static: com.google.android.material.appbar.CollapsingToolbarLayout.getViewOffsetHelper -> com.google.android.material.appbar.ViewOffsetHelper
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getViewOffsetHelper(v2);
        v2 = result;
        com.google.android.material.appbar.ViewOffsetHelper.onViewLayout(v2);
        v0 = v0 + 1;
        goto L_01ce;
        v0 = v8.toolbar; // androidx.appcompat.widget.Toolbar
        if (v0 == null) goto L_025e;
        v0 = v8.collapsingTitleEnabled; // boolean
        if (v0 == null) goto L_022a;
        v0 = v8.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        // virtual: com.google.android.material.internal.CollapsingTextHelper.getText -> java.lang.CharSequence
        result = com.google.android.material.internal.CollapsingTextHelper.getText(v0);
        v0 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_022a;
        v0 = v8.toolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.getTitle -> java.lang.CharSequence
        result = androidx.appcompat.widget.Toolbar.getTitle(v0);
        v0 = result;
        com.google.android.material.appbar.CollapsingToolbarLayout.setTitle(v8, v0);
        v0 = v8.toolbarDirectChild; // android.view.View
        if (v0 == null) goto L_024c;
        if (v0 != v8) goto L_023a;
        goto L_024c;
        // static: com.google.android.material.appbar.CollapsingToolbarLayout.getHeightWithMargins -> int
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getHeightWithMargins(v0);
        v0 = result;
        com.google.android.material.appbar.CollapsingToolbarLayout.setMinimumHeight(v8, v0);
        goto L_025e;
        v0 = v8.toolbar; // androidx.appcompat.widget.Toolbar
        // static: com.google.android.material.appbar.CollapsingToolbarLayout.getHeightWithMargins -> int
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getHeightWithMargins(v0);
        v0 = result;
        com.google.android.material.appbar.CollapsingToolbarLayout.setMinimumHeight(v8, v0);
        com.google.android.material.appbar.CollapsingToolbarLayout.updateScrimVisibility(v8);
        return;
    }

    protected void method_37577() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        com.google.android.material.appbar.CollapsingToolbarLayout.ensureToolbar(v4);
        android.widget.FrameLayout.onMeasure(v4, v5, v6);
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v6);
        v0 = result;
        v1 = v4.lastInsets; // androidx.core.view.WindowInsetsCompat
        if (v1 == null) goto L_0034;
        // virtual: androidx.core.view.WindowInsetsCompat.getSystemWindowInsetTop -> int
        result = androidx.core.view.WindowInsetsCompat.getSystemWindowInsetTop(v1);
        v1 = result;
        goto L_0036;
        v1 = 0;
        if (v0 != null) goto L_005c;
        if (v1 <= 0) goto L_005c;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getMeasuredHeight -> int
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getMeasuredHeight(v4);
        v2 = result;
        v2 += v1;
        v3 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v2, v3);
        v6 = result;
        android.widget.FrameLayout.onMeasure(v4, v5, v6);
        return;
    }

    protected void method_37578() {
        v2 = this;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        android.widget.FrameLayout.onSizeChanged(v2, v3, v4, v5, v6);
        v0 = v2.contentScrim; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_002a;
        v1 = 0;
        android.graphics.drawable.Drawable.setBounds(v0, v1, v1, v3, v4);
        return;
    }

     void method_37579() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        // static: androidx.core.view.ViewCompat.getFitsSystemWindows -> boolean
        result = androidx.core.view.ViewCompat.getFitsSystemWindows(v2);
        v1 = result;
        if (v1 == null) goto L_0018;
        v0 = v3;
        v1 = v2.lastInsets; // androidx.core.view.WindowInsetsCompat
        // static: androidx.core.util.ObjectsCompat.equals -> boolean
        result = androidx.core.util.ObjectsCompat.equals(v1, v0);
        v1 = result;
        if (v1 != null) goto L_0032;
        v2.lastInsets = v0; // androidx.core.view.WindowInsetsCompat
        com.google.android.material.appbar.CollapsingToolbarLayout.requestLayout(v2);
        // virtual: androidx.core.view.WindowInsetsCompat.consumeSystemWindowInsets -> androidx.core.view.WindowInsetsCompat
        result = androidx.core.view.WindowInsetsCompat.consumeSystemWindowInsets(v3);
        v1 = result;
        return v1;
    }

    public void method_37581() {
        v1 = this;
        v2 = v7;
        v0 = v1.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        com.google.android.material.internal.CollapsingTextHelper.setCollapsedTextGravity(v0, v2);
        return;
    }

    public void method_37582() {
        v1 = this;
        v2 = v7;
        v0 = v1.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        com.google.android.material.internal.CollapsingTextHelper.setCollapsedTextAppearance(v0, v2);
        return;
    }

    public void method_37583() {
        v1 = this;
        v2 = v7;
        // static: android.content.res.ColorStateList.valueOf -> android.content.res.ColorStateList
        result = android.content.res.ColorStateList.valueOf(v2);
        v0 = result;
        com.google.android.material.appbar.CollapsingToolbarLayout.setCollapsedTitleTextColor(v1, v0);
        return;
    }

    public void method_37584() {
        v1 = this;
        v2 = v7;
        v0 = v1.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        com.google.android.material.internal.CollapsingTextHelper.setCollapsedTextColor(v0, v2);
        return;
    }

    public void method_37585() {
        v1 = this;
        v2 = v7;
        v0 = v1.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        com.google.android.material.internal.CollapsingTextHelper.setCollapsedTypeface(v0, v2);
        return;
    }

    public void method_37587() {
        v4 = this;
        v5 = v10;
        v0 = v4.contentScrim; // android.graphics.drawable.Drawable
        if (v0 == v5) goto L_0066;
        v1 = 0;
        if (v0 == null) goto L_001c;
        android.graphics.drawable.Drawable.setCallback(v0, v1);
        if (v5 == null) goto L_0028;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v5);
        v1 = result;
        v4.contentScrim = v1; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_0060;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getWidth -> int
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getWidth(v4);
        v0 = result;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getHeight -> int
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getHeight(v4);
        v2 = result;
        v3 = 0;
        android.graphics.drawable.Drawable.setBounds(v1, v3, v3, v0, v2);
        v0 = v4.contentScrim; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setCallback(v0, v4);
        v0 = v4.contentScrim; // android.graphics.drawable.Drawable
        v1 = v4.scrimAlpha; // int
        android.graphics.drawable.Drawable.setAlpha(v0, v1);
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v4);
        return;
    }

    public void method_37588() {
        v1 = this;
        v2 = v7;
        v0 = new android.graphics.drawable.ColorDrawable();
        v0 = /* new android.graphics.drawable.ColorDrawable(v2); */ android.graphics.drawable.ColorDrawable.<init>(v0, v2);
        com.google.android.material.appbar.CollapsingToolbarLayout.setContentScrim(v1, v0);
        return;
    }

    public void method_37589() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getContext -> android.content.Context
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getContext(v1);
        v0 = result;
        // static: androidx.core.content.ContextCompat.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.content.ContextCompat.getDrawable(v0, v2);
        v0 = result;
        com.google.android.material.appbar.CollapsingToolbarLayout.setContentScrim(v1, v0);
        return;
    }

    public void method_37590() {
        v1 = this;
        v2 = v7;
        // static: android.content.res.ColorStateList.valueOf -> android.content.res.ColorStateList
        result = android.content.res.ColorStateList.valueOf(v2);
        v0 = result;
        com.google.android.material.appbar.CollapsingToolbarLayout.setExpandedTitleTextColor(v1, v0);
        return;
    }

    public void method_37591() {
        v1 = this;
        v2 = v7;
        v0 = v1.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        com.google.android.material.internal.CollapsingTextHelper.setExpandedTextGravity(v0, v2);
        return;
    }

    public void method_37592() {
        v0 = this;
        v1 = v9;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v0.expandedMarginStart = v1; // int
        v0.expandedMarginTop = v2; // int
        v0.expandedMarginEnd = v3; // int
        v0.expandedMarginBottom = v4; // int
        com.google.android.material.appbar.CollapsingToolbarLayout.requestLayout(v0);
        return;
    }

    public void method_37593() {
        v0 = this;
        v1 = v6;
        v0.expandedMarginBottom = v1; // int
        com.google.android.material.appbar.CollapsingToolbarLayout.requestLayout(v0);
        return;
    }

    public void method_37594() {
        v0 = this;
        v1 = v6;
        v0.expandedMarginEnd = v1; // int
        com.google.android.material.appbar.CollapsingToolbarLayout.requestLayout(v0);
        return;
    }

    public void method_37595() {
        v0 = this;
        v1 = v6;
        v0.expandedMarginStart = v1; // int
        com.google.android.material.appbar.CollapsingToolbarLayout.requestLayout(v0);
        return;
    }

    public void method_37596() {
        v0 = this;
        v1 = v6;
        v0.expandedMarginTop = v1; // int
        com.google.android.material.appbar.CollapsingToolbarLayout.requestLayout(v0);
        return;
    }

    public void method_37597() {
        v1 = this;
        v2 = v7;
        v0 = v1.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        com.google.android.material.internal.CollapsingTextHelper.setExpandedTextAppearance(v0, v2);
        return;
    }

    public void method_37598() {
        v1 = this;
        v2 = v7;
        v0 = v1.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        com.google.android.material.internal.CollapsingTextHelper.setExpandedTextColor(v0, v2);
        return;
    }

    public void method_37599() {
        v1 = this;
        v2 = v7;
        v0 = v1.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        com.google.android.material.internal.CollapsingTextHelper.setExpandedTypeface(v0, v2);
        return;
    }

     void method_37601() {
        v2 = this;
        v3 = v8;
        v0 = v2.scrimAlpha; // int
        if (v3 == v0) goto L_0030;
        v0 = v2.contentScrim; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0026;
        v1 = v2.toolbar; // androidx.appcompat.widget.Toolbar
        if (v1 == null) goto L_0026;
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v1);
        v2.scrimAlpha = v3; // int
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v2);
        return;
    }

    public void method_37602() {
        v0 = this;
        v1 = v0;
        v0.scrimAnimationDuration = v1; // long
        return;
    }

    public void method_37603() {
        v1 = this;
        v2 = v7;
        v0 = v1.scrimVisibleHeightTrigger; // int
        if (v0 == v2) goto L_001a;
        v1.scrimVisibleHeightTrigger = v2; // int
        com.google.android.material.appbar.CollapsingToolbarLayout.updateScrimVisibility(v1);
        return;
    }

    public void method_37604() {
        v1 = this;
        v2 = v7;
        // static: androidx.core.view.ViewCompat.isLaidOut -> boolean
        result = androidx.core.view.ViewCompat.isLaidOut(v1);
        v0 = result;
        if (v0 == null) goto L_0026;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.isInEditMode -> boolean
        result = com.google.android.material.appbar.CollapsingToolbarLayout.isInEditMode(v1);
        v0 = result;
        if (v0 != null) goto L_0026;
        v0 = 1;
        goto L_0028;
        v0 = 0;
        com.google.android.material.appbar.CollapsingToolbarLayout.setScrimsShown(v1, v2, v0);
        return;
    }

    public void method_37605() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.scrimsAreShown; // boolean
        if (v0 == v3) goto L_0046;
        v0 = 255;
        v1 = 0;
        if (v4 == null) goto L_0032;
        if (v3 == null) goto L_0026;
        goto L_0028;
        v0 = 0;
        com.google.android.material.appbar.CollapsingToolbarLayout.animateScrim(v2, v0);
        goto L_0042;
        if (v3 == null) goto L_003a;
        goto L_003c;
        v0 = 0;
        com.google.android.material.appbar.CollapsingToolbarLayout.setScrimAlpha(v2, v0);
        v2.scrimsAreShown = v3; // boolean
        return;
    }

    public void method_37606() {
        v3 = this;
        v4 = v9;
        v0 = v3.statusBarScrim; // android.graphics.drawable.Drawable
        if (v0 == v4) goto L_009e;
        v1 = 0;
        if (v0 == null) goto L_001c;
        android.graphics.drawable.Drawable.setCallback(v0, v1);
        if (v4 == null) goto L_0028;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v4);
        v1 = result;
        v3.statusBarScrim = v1; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_0098;
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v1);
        v0 = result;
        if (v0 == null) goto L_004e;
        v0 = v3.statusBarScrim; // android.graphics.drawable.Drawable
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getDrawableState -> int[]
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getDrawableState(v3);
        v1 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v1);
        v0 = v3.statusBarScrim; // android.graphics.drawable.Drawable
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v3);
        v1 = result;
        // static: androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection -> boolean
        result = androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection(v0, v1);
        v0 = v3.statusBarScrim; // android.graphics.drawable.Drawable
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getVisibility -> int
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getVisibility(v3);
        v1 = result;
        v2 = 0;
        if (v1 != null) goto L_0078;
        v1 = 1;
        goto L_007a;
        v1 = 0;
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v0, v1, v2);
        v0 = v3.statusBarScrim; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setCallback(v0, v3);
        v0 = v3.statusBarScrim; // android.graphics.drawable.Drawable
        v1 = v3.scrimAlpha; // int
        android.graphics.drawable.Drawable.setAlpha(v0, v1);
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v3);
        return;
    }

    public void method_37607() {
        v1 = this;
        v2 = v7;
        v0 = new android.graphics.drawable.ColorDrawable();
        v0 = /* new android.graphics.drawable.ColorDrawable(v2); */ android.graphics.drawable.ColorDrawable.<init>(v0, v2);
        com.google.android.material.appbar.CollapsingToolbarLayout.setStatusBarScrim(v1, v0);
        return;
    }

    public void method_37608() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getContext -> android.content.Context
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getContext(v1);
        v0 = result;
        // static: androidx.core.content.ContextCompat.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.content.ContextCompat.getDrawable(v0, v2);
        v0 = result;
        com.google.android.material.appbar.CollapsingToolbarLayout.setStatusBarScrim(v1, v0);
        return;
    }

    public void method_37609() {
        v1 = this;
        v2 = v7;
        v0 = v1.collapsingTextHelper; // com.google.android.material.internal.CollapsingTextHelper
        com.google.android.material.internal.CollapsingTextHelper.setText(v0, v2);
        com.google.android.material.appbar.CollapsingToolbarLayout.updateContentDescriptionFromTitle(v1);
        return;
    }

    public void method_37610() {
        v1 = this;
        v2 = v7;
        v0 = v1.collapsingTitleEnabled; // boolean
        if (v2 == v0) goto L_0026;
        v1.collapsingTitleEnabled = v2; // boolean
        com.google.android.material.appbar.CollapsingToolbarLayout.updateContentDescriptionFromTitle(v1);
        com.google.android.material.appbar.CollapsingToolbarLayout.updateDummyView(v1);
        com.google.android.material.appbar.CollapsingToolbarLayout.requestLayout(v1);
        return;
    }

    public void method_37611() {
        v3 = this;
        v4 = v9;
        android.widget.FrameLayout.setVisibility(v3, v4);
        v0 = 0;
        if (v4 != null) goto L_001a;
        v1 = 1;
        goto L_001c;
        v1 = 0;
        v2 = v3.statusBarScrim; // android.graphics.drawable.Drawable
        if (v2 == null) goto L_003a;
        // virtual: android.graphics.drawable.Drawable.isVisible -> boolean
        result = android.graphics.drawable.Drawable.isVisible(v2);
        v2 = result;
        if (v2 == v1) goto L_003a;
        v2 = v3.statusBarScrim; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v2, v1, v0);
        v2 = v3.contentScrim; // android.graphics.drawable.Drawable
        if (v2 == null) goto L_0058;
        // virtual: android.graphics.drawable.Drawable.isVisible -> boolean
        result = android.graphics.drawable.Drawable.isVisible(v2);
        v2 = result;
        if (v2 == v1) goto L_0058;
        v2 = v3.contentScrim; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v2, v1, v0);
        return;
    }

    final void method_37615() {
        v2 = this;
        v0 = v2.contentScrim; // android.graphics.drawable.Drawable
        if (v0 != null) goto L_0014;
        v0 = v2.statusBarScrim; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_003c;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getHeight -> int
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getHeight(v2);
        v0 = result;
        v1 = v2.currentOffset; // int
        v0 += v1;
        // virtual: com.google.android.material.appbar.CollapsingToolbarLayout.getScrimVisibleHeightTrigger -> int
        result = com.google.android.material.appbar.CollapsingToolbarLayout.getScrimVisibleHeightTrigger(v2);
        v1 = result;
        if (v0 >= v1) goto L_0034;
        v0 = 1;
        goto L_0036;
        v0 = 0;
        com.google.android.material.appbar.CollapsingToolbarLayout.setScrimsShown(v2, v0);
        return;
    }

    protected void method_37616() {
        v1 = this;
        v2 = v7;
        // super: android.widget.FrameLayout.verifyDrawable -> boolean
        result = android.widget.FrameLayout.verifyDrawable(v1, v2);
        v0 = result;
        if (v0 != null) goto L_002e;
        v0 = v1.contentScrim; // android.graphics.drawable.Drawable
        if (v2 == v0) goto L_002e;
        v0 = v1.statusBarScrim; // android.graphics.drawable.Drawable
        if (v2 != v0) goto L_0028;
        goto L_002e;
        v0 = 0;
        goto L_0030;
        v0 = 1;
        return v0;
    }

}
