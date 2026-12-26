package com.google.android.material.appbar;

// Decompiled from: Lcom/google/android/material/appbar/AppBarLayout;
public class AppBarLayout extends android.widget.LinearLayout {

    // --- Static Fields ---
    private static final int INVALID_SCROLL_RANGE;
    static final int PENDING_ACTION_ANIMATE_ENABLED;
    static final int PENDING_ACTION_COLLAPSED;
    static final int PENDING_ACTION_EXPANDED;
    static final int PENDING_ACTION_FORCE;
    static final int PENDING_ACTION_NONE;

    // --- Instance Fields ---
    private int downPreScrollRange;
    private int downScrollRange;
    private boolean haveChildWithInterpolator;
    private androidx.core.view.WindowInsetsCompat lastInsets;
    private boolean liftOnScroll;
    private boolean liftable;
    private boolean liftableOverride;
    private boolean lifted;
    private java.util.List listeners;
    private int pendingAction;
    private int[] tmpStatesArray;
    private int totalScrollRange;

    public void AppBarLayout(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.appbar.AppBarLayout(v2, v0); */ com.google.android.material.appbar.AppBarLayout.<init>(v1, v2, v0);
        return;
    }

    public void AppBarLayout(android.content.Context p0, android.util.AttributeSet p1) {
        v9 = this;
        v10 = p0;
        v11 = p1;
        v9 = /* new android.widget.LinearLayout(v10, v11); */ android.widget.LinearLayout.<init>(v9, v10, v11);
        v0 = -1;
        v9.totalScrollRange = v0; // int
        v9.downPreScrollRange = v0; // int
        v9.downScrollRange = v0; // int
        v0 = 0;
        v9.pendingAction = v0; // int
        v1 = 1;
        com.google.android.material.appbar.AppBarLayout.setOrientation(v9, v1);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 21;
        if (v1 < v2) goto L_004a;
        com.google.android.material.appbar.ViewUtilsLollipop.setBoundsViewOutlineProvider(v9);
        v1 = com.google.android.material.R$style.Widget_Design_AppBarLayout; // static int
        com.google.android.material.appbar.ViewUtilsLollipop.setStateListAnimatorFromAttrs(v9, v11, v0, v1);
        v5 = com.google.android.material.R$styleable.AppBarLayout; // static int[]
        v6 = 0;
        v7 = com.google.android.material.R$style.Widget_Design_AppBarLayout; // static int
        v8 = new int[v0];
        v3 = v10;
        v4 = v11;
        result = com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(v3, v4, v5, v6, v7, v8); // android.content.res.TypedArray
        v1 = result;
        v3 = com.google.android.material.R$styleable.AppBarLayout_android_background; // static int
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v1, v3);
        v3 = result;
        androidx.core.view.ViewCompat.setBackground(v9, v3);
        v3 = com.google.android.material.R$styleable.AppBarLayout_expanded; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v1, v3);
        v3 = result;
        if (v3 == null) goto L_0098;
        v3 = com.google.android.material.R$styleable.AppBarLayout_expanded; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v1, v3, v0);
        v3 = result;
        com.google.android.material.appbar.AppBarLayout.setExpanded(v9, v3, v0, v0);
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        if (v3 < v2) goto L_00c4;
        v2 = com.google.android.material.R$styleable.AppBarLayout_elevation; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v1, v2);
        v2 = result;
        if (v2 == null) goto L_00c4;
        v2 = com.google.android.material.R$styleable.AppBarLayout_elevation; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v1, v2, v0);
        v2 = result;
        v2 = (float) v2;
        com.google.android.material.appbar.ViewUtilsLollipop.setDefaultAppBarLayoutStateListAnimator(v9, v2);
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 26;
        if (v2 < v3) goto L_0114;
        v2 = com.google.android.material.R$styleable.AppBarLayout_android_keyboardNavigationCluster; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v1, v2);
        v2 = result;
        if (v2 == null) goto L_00f2;
        v2 = com.google.android.material.R$styleable.AppBarLayout_android_keyboardNavigationCluster; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v1, v2, v0);
        v2 = result;
        com.google.android.material.appbar.AppBarLayout.setKeyboardNavigationCluster(v9, v2);
        v2 = com.google.android.material.R$styleable.AppBarLayout_android_touchscreenBlocksFocus; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v1, v2);
        v2 = result;
        if (v2 == null) goto L_0114;
        v2 = com.google.android.material.R$styleable.AppBarLayout_android_touchscreenBlocksFocus; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v1, v2, v0);
        v2 = result;
        com.google.android.material.appbar.AppBarLayout.setTouchscreenBlocksFocus(v9, v2);
        v2 = com.google.android.material.R$styleable.AppBarLayout_liftOnScroll; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v1, v2, v0);
        v0 = result;
        v9.liftOnScroll = v0; // boolean
        android.content.res.TypedArray.recycle(v1);
        v0 = new com.google.android.material.appbar.AppBarLayout$1();
        v0 = /* new com.google.android.material.appbar.AppBarLayout$1(v9); */ com.google.android.material.appbar.AppBarLayout$1.<init>(v0, v9);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(v9, v0);
        return;
    }

    private boolean hasCollapsibleChild() {
        v3 = this;
        v0 = 0;
        // virtual: com.google.android.material.appbar.AppBarLayout.getChildCount -> int
        result = com.google.android.material.appbar.AppBarLayout.getChildCount(v3);
        v1 = result;
        if (v0 >= v1) goto L_003e;
        // virtual: com.google.android.material.appbar.AppBarLayout.getChildAt -> android.view.View
        result = com.google.android.material.appbar.AppBarLayout.getChildAt(v3, v0);
        v2 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v2 = result;
        v2 = (com.google.android.material.appbar.AppBarLayout$LayoutParams) v0;
        // virtual: com.google.android.material.appbar.AppBarLayout$LayoutParams.isCollapsible -> boolean
        result = com.google.android.material.appbar.AppBarLayout$LayoutParams.isCollapsible(v2);
        v2 = result;
        if (v2 == null) goto L_0036;
        v2 = 1;
        return v2;
        v0 = v0 + 1;
        goto L_000e;
        v0 = 0;
        return v0;
    }

    private void invalidateScrollRanges() {
        v1 = this;
        v0 = -1;
        v1.totalScrollRange = v0; // int
        v1.downPreScrollRange = v0; // int
        v1.downScrollRange = v0; // int
        return;
    }

    private void setExpanded(boolean p0, boolean p1, boolean p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        if (v4 == null) goto L_001a;
        v0 = 1;
        goto L_001c;
        v0 = 2;
        v1 = 0;
        if (v5 == null) goto L_0028;
        v2 = 4;
        goto L_002a;
        v2 = 0;
        v0 |= v2;
        if (v6 == null) goto L_0034;
        v1 = 8;
        v0 |= v1;
        v3.pendingAction = v0; // int
        com.google.android.material.appbar.AppBarLayout.requestLayout(v3);
        return;
    }

    private boolean setLiftableState(boolean p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.liftable; // boolean
        if (v0 == v2) goto L_001e;
        v1.liftable = v2; // boolean
        com.google.android.material.appbar.AppBarLayout.refreshDrawableState(v1);
        v0 = 1;
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_37346() {
        v1 = this;
        v2 = v7;
        v0 = v1.listeners; // java.util.List
        if (v0 != null) goto L_001e;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.listeners = v0; // java.util.List
        if (v2 == null) goto L_003c;
        v0 = v1.listeners; // java.util.List
        // interface: java.util.List.contains -> boolean
        result = java.util.List.contains(v0, v2);
        v0 = result;
        if (v0 != null) goto L_003c;
        v0 = v1.listeners; // java.util.List
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v2);
        return;
    }

    public void method_37347() {
        v0 = this;
        v1 = v6;
        com.google.android.material.appbar.AppBarLayout.addOnOffsetChangedListener(v0, v1);
        return;
    }

    protected void method_37348() {
        v1 = this;
        v2 = v7;
        v0 = (v2 instanceof com.google.android.material.appbar.AppBarLayout$LayoutParams) ? 1 : 0;
        return v0;
    }

     void method_37349() {
        v3 = this;
        v4 = v9;
        v0 = v3.listeners; // java.util.List
        if (v0 == null) goto L_0040;
        v1 = 0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v0 = result;
        if (v1 >= v0) goto L_0040;
        v2 = v3.listeners; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v1);
        v2 = result;
        v2 = (com.google.android.material.appbar.AppBarLayout$BaseOnOffsetChangedListener) v0;
        if (v2 == null) goto L_0038;
        com.google.android.material.appbar.AppBarLayout$BaseOnOffsetChangedListener.onOffsetChanged(v2, v3, v4);
        v1 = v1 + 1;
        goto L_001a;
        return;
    }

    protected void method_37350() {
        v1 = this;
        // virtual: com.google.android.material.appbar.AppBarLayout.generateDefaultLayoutParams -> com.google.android.material.appbar.AppBarLayout$LayoutParams
        result = com.google.android.material.appbar.AppBarLayout.generateDefaultLayoutParams(v1);
        v0 = result;
        return v0;
    }

    protected void method_37351() {
        v1 = this;
        // virtual: com.google.android.material.appbar.AppBarLayout.generateDefaultLayoutParams -> com.google.android.material.appbar.AppBarLayout$LayoutParams
        result = com.google.android.material.appbar.AppBarLayout.generateDefaultLayoutParams(v1);
        v0 = result;
        return v0;
    }

    protected void method_37352() {
        v3 = this;
        v0 = new com.google.android.material.appbar.AppBarLayout$LayoutParams();
        v1 = -1;
        v2 = -2;
        v0 = /* new com.google.android.material.appbar.AppBarLayout$LayoutParams(v1, v2); */ com.google.android.material.appbar.AppBarLayout$LayoutParams.<init>(v0, v1, v2);
        return v0;
    }

    public void method_37353() {
        v0 = this;
        v1 = v6;
        // virtual: com.google.android.material.appbar.AppBarLayout.generateLayoutParams -> com.google.android.material.appbar.AppBarLayout$LayoutParams
        result = com.google.android.material.appbar.AppBarLayout.generateLayoutParams(v0, v1);
        v1 = result;
        return v1;
    }

    protected void method_37354() {
        v0 = this;
        v1 = v6;
        // virtual: com.google.android.material.appbar.AppBarLayout.generateLayoutParams -> com.google.android.material.appbar.AppBarLayout$LayoutParams
        result = com.google.android.material.appbar.AppBarLayout.generateLayoutParams(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_37355() {
        v0 = this;
        v1 = v6;
        // virtual: com.google.android.material.appbar.AppBarLayout.generateLayoutParams -> com.google.android.material.appbar.AppBarLayout$LayoutParams
        result = com.google.android.material.appbar.AppBarLayout.generateLayoutParams(v0, v1);
        v1 = result;
        return v1;
    }

    protected void method_37356() {
        v0 = this;
        v1 = v6;
        // virtual: com.google.android.material.appbar.AppBarLayout.generateLayoutParams -> com.google.android.material.appbar.AppBarLayout$LayoutParams
        result = com.google.android.material.appbar.AppBarLayout.generateLayoutParams(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_37357() {
        v2 = this;
        v3 = v8;
        v0 = new com.google.android.material.appbar.AppBarLayout$LayoutParams();
        // virtual: com.google.android.material.appbar.AppBarLayout.getContext -> android.content.Context
        result = com.google.android.material.appbar.AppBarLayout.getContext(v2);
        v1 = result;
        v0 = /* new com.google.android.material.appbar.AppBarLayout$LayoutParams(v1, v3); */ com.google.android.material.appbar.AppBarLayout$LayoutParams.<init>(v0, v1, v3);
        return v0;
    }

    protected void method_37358() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_002e;
        v0 = (v3 instanceof android.widget.LinearLayout$LayoutParams) ? 1 : 0;
        if (v0 == null) goto L_002e;
        v0 = new com.google.android.material.appbar.AppBarLayout$LayoutParams();
        v1 = v3;
        v1 = (android.widget.LinearLayout$LayoutParams) v0;
        v0 = /* new com.google.android.material.appbar.AppBarLayout$LayoutParams(v1); */ com.google.android.material.appbar.AppBarLayout$LayoutParams.<init>(v0, v1);
        return v0;
        v0 = (v3 instanceof android.view.ViewGroup$MarginLayoutParams) ? 1 : 0;
        if (v0 == null) goto L_0048;
        v0 = new com.google.android.material.appbar.AppBarLayout$LayoutParams();
        v1 = v3;
        v1 = (android.view.ViewGroup$MarginLayoutParams) v0;
        v0 = /* new com.google.android.material.appbar.AppBarLayout$LayoutParams(v1); */ com.google.android.material.appbar.AppBarLayout$LayoutParams.<init>(v0, v1);
        return v0;
        v0 = new com.google.android.material.appbar.AppBarLayout$LayoutParams();
        v0 = /* new com.google.android.material.appbar.AppBarLayout$LayoutParams(v3); */ com.google.android.material.appbar.AppBarLayout$LayoutParams.<init>(v0, v3);
        return v0;
    }

     void method_37362() {
        v8 = this;
        v0 = v8.downPreScrollRange; // int
        v1 = -1;
        if (v0 == v1) goto L_0010;
        return v0;
        v0 = 0;
        // virtual: com.google.android.material.appbar.AppBarLayout.getChildCount -> int
        result = com.google.android.material.appbar.AppBarLayout.getChildCount(v8);
        v1 = result;
        v1 = v1 + -1;
        if (v1 < 0) goto L_00aa;
        // virtual: com.google.android.material.appbar.AppBarLayout.getChildAt -> android.view.View
        result = com.google.android.material.appbar.AppBarLayout.getChildAt(v8, v1);
        v2 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v3 = result;
        v3 = (com.google.android.material.appbar.AppBarLayout$LayoutParams) v0;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v2);
        v4 = result;
        v5 = v3.scrollFlags; // int
        v6 = v5 & 5;
        v7 = 5;
        if (v6 != v7) goto L_009a;
        v6 = v3.topMargin; // int
        v7 = v3.bottomMargin; // int
        v6 += v7;
        v0 += v6;
        v6 = v5 & 8;
        if (v6 == null) goto L_006e;
        // static: androidx.core.view.ViewCompat.getMinimumHeight -> int
        result = androidx.core.view.ViewCompat.getMinimumHeight(v2);
        v6 = result;
        v0 += v6;
        goto L_00a2;
        v6 = v5 & 2;
        if (v6 == null) goto L_0088;
        // static: androidx.core.view.ViewCompat.getMinimumHeight -> int
        result = androidx.core.view.ViewCompat.getMinimumHeight(v2);
        v6 = result;
        v6 = v4 - v6;
        v0 += v6;
        goto L_00a2;
        // virtual: com.google.android.material.appbar.AppBarLayout.getTopInset -> int
        result = com.google.android.material.appbar.AppBarLayout.getTopInset(v8);
        v6 = result;
        v6 = v4 - v6;
        v0 += v6;
        goto L_00a2;
        if (v0 <= 0) goto L_00a2;
        goto L_00aa;
        v1 = v1 + -1;
        goto L_001e;
        v1 = 0;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v0);
        v1 = result;
        v8.downPreScrollRange = v1; // int
        return v1;
    }

     void method_37363() {
        v9 = this;
        v0 = v9.downScrollRange; // int
        v1 = -1;
        if (v0 == v1) goto L_0010;
        return v0;
        v0 = 0;
        v1 = 0;
        // virtual: com.google.android.material.appbar.AppBarLayout.getChildCount -> int
        result = com.google.android.material.appbar.AppBarLayout.getChildCount(v9);
        v2 = result;
        if (v1 >= v2) goto L_007e;
        // virtual: com.google.android.material.appbar.AppBarLayout.getChildAt -> android.view.View
        result = com.google.android.material.appbar.AppBarLayout.getChildAt(v9, v1);
        v3 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v3);
        v4 = result;
        v4 = (com.google.android.material.appbar.AppBarLayout$LayoutParams) v0;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v3);
        v5 = result;
        v6 = v4.topMargin; // int
        v7 = v4.bottomMargin; // int
        v6 += v7;
        v5 += v6;
        v6 = v4.scrollFlags; // int
        v7 = v6 & 1;
        if (v7 == null) goto L_007e;
        v0 += v5;
        v7 = v6 & 2;
        if (v7 == null) goto L_0076;
        // static: androidx.core.view.ViewCompat.getMinimumHeight -> int
        result = androidx.core.view.ViewCompat.getMinimumHeight(v3);
        v7 = result;
        // virtual: com.google.android.material.appbar.AppBarLayout.getTopInset -> int
        result = com.google.android.material.appbar.AppBarLayout.getTopInset(v9);
        v8 = result;
        v7 += v8;
        v0 -= v7;
        goto L_007e;
        v1 = v1 + 1;
        goto L_001c;
        v1 = 0;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v0);
        v1 = result;
        v9.downScrollRange = v1; // int
        return v1;
    }

    public final void method_37366() {
        v5 = this;
        // virtual: com.google.android.material.appbar.AppBarLayout.getTopInset -> int
        result = com.google.android.material.appbar.AppBarLayout.getTopInset(v5);
        v0 = result;
        // static: androidx.core.view.ViewCompat.getMinimumHeight -> int
        result = androidx.core.view.ViewCompat.getMinimumHeight(v5);
        v1 = result;
        if (v1 == null) goto L_0020;
        v2 = v1 * 2;
        v2 += v0;
        return v2;
        // virtual: com.google.android.material.appbar.AppBarLayout.getChildCount -> int
        result = com.google.android.material.appbar.AppBarLayout.getChildCount(v5);
        v2 = result;
        v3 = 1;
        if (v2 < v3) goto L_0046;
        v3 = v2 + -1;
        // virtual: com.google.android.material.appbar.AppBarLayout.getChildAt -> android.view.View
        result = com.google.android.material.appbar.AppBarLayout.getChildAt(v5, v3);
        v3 = result;
        // static: androidx.core.view.ViewCompat.getMinimumHeight -> int
        result = androidx.core.view.ViewCompat.getMinimumHeight(v3);
        v3 = result;
        goto L_0048;
        v3 = 0;
        if (v3 == null) goto L_0054;
        v4 = v3 * 2;
        v4 += v0;
        return v4;
        // virtual: com.google.android.material.appbar.AppBarLayout.getHeight -> int
        result = com.google.android.material.appbar.AppBarLayout.getHeight(v5);
        v4 = result;
        v4 = v4 / 3;
        return v4;
    }

     void method_37367() {
        v1 = this;
        v0 = v1.pendingAction; // int
        return v0;
    }

    public void method_37368() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    final void method_37369() {
        v1 = this;
        v0 = v1.lastInsets; // androidx.core.view.WindowInsetsCompat
        if (v0 == null) goto L_0018;
        // virtual: androidx.core.view.WindowInsetsCompat.getSystemWindowInsetTop -> int
        result = androidx.core.view.WindowInsetsCompat.getSystemWindowInsetTop(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public final void method_37370() {
        v9 = this;
        v0 = v9.totalScrollRange; // int
        v1 = -1;
        if (v0 == v1) goto L_0010;
        return v0;
        v0 = 0;
        v1 = 0;
        // virtual: com.google.android.material.appbar.AppBarLayout.getChildCount -> int
        result = com.google.android.material.appbar.AppBarLayout.getChildCount(v9);
        v2 = result;
        if (v1 >= v2) goto L_0074;
        // virtual: com.google.android.material.appbar.AppBarLayout.getChildAt -> android.view.View
        result = com.google.android.material.appbar.AppBarLayout.getChildAt(v9, v1);
        v3 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v3);
        v4 = result;
        v4 = (com.google.android.material.appbar.AppBarLayout$LayoutParams) v0;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v3);
        v5 = result;
        v6 = v4.scrollFlags; // int
        v7 = v6 & 1;
        if (v7 == null) goto L_0074;
        v7 = v4.topMargin; // int
        v7 += v5;
        v8 = v4.bottomMargin; // int
        v7 += v8;
        v0 += v7;
        v7 = v6 & 2;
        if (v7 == null) goto L_006c;
        // static: androidx.core.view.ViewCompat.getMinimumHeight -> int
        result = androidx.core.view.ViewCompat.getMinimumHeight(v3);
        v7 = result;
        v0 -= v7;
        goto L_0074;
        v1 = v1 + 1;
        goto L_001c;
        v1 = 0;
        // virtual: com.google.android.material.appbar.AppBarLayout.getTopInset -> int
        result = com.google.android.material.appbar.AppBarLayout.getTopInset(v9);
        v2 = result;
        v2 = v0 - v2;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v2);
        v1 = result;
        v9.totalScrollRange = v1; // int
        return v1;
    }

     void method_37371() {
        v1 = this;
        // virtual: com.google.android.material.appbar.AppBarLayout.getTotalScrollRange -> int
        result = com.google.android.material.appbar.AppBarLayout.getTotalScrollRange(v1);
        v0 = result;
        return v0;
    }

     void method_37372() {
        v1 = this;
        v0 = v1.haveChildWithInterpolator; // boolean
        return v0;
    }

     void method_37374() {
        v1 = this;
        // virtual: com.google.android.material.appbar.AppBarLayout.getTotalScrollRange -> int
        result = com.google.android.material.appbar.AppBarLayout.getTotalScrollRange(v1);
        v0 = result;
        if (v0 == null) goto L_0016;
        v0 = 1;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    public void method_37376() {
        v1 = this;
        v0 = v1.liftOnScroll; // boolean
        return v0;
    }

    protected void method_37379() {
        v4 = this;
        v5 = v10;
        v0 = v4.tmpStatesArray; // int[]
        if (v0 != null) goto L_001a;
        v0 = 4;
        v0 = new int[v0];
        v4.tmpStatesArray = v0; // int[]
        v0 = v4.tmpStatesArray; // int[]
        v1 = v0.length;
        v1 += v5;
        // super: android.widget.LinearLayout.onCreateDrawableState -> int[]
        result = android.widget.LinearLayout.onCreateDrawableState(v4, v1);
        v1 = result;
        v2 = 0;
        v3 = v4.liftable; // boolean
        if (v3 == null) goto L_003c;
        v3 = com.google.android.material.R$attr.state_liftable; // static int
        goto L_0042;
        v3 = com.google.android.material.R$attr.state_liftable; // static int
        v3 = -v3;
        v0[v0] = v3;
        v2 = 1;
        v3 = v4.liftable; // boolean
        if (v3 == null) goto L_0060;
        v3 = v4.lifted; // boolean
        if (v3 == null) goto L_0060;
        v3 = com.google.android.material.R$attr.state_lifted; // static int
        goto L_0066;
        v3 = com.google.android.material.R$attr.state_lifted; // static int
        v3 = -v3;
        v0[v0] = v3;
        v2 = 2;
        v3 = v4.liftable; // boolean
        if (v3 == null) goto L_007c;
        v3 = com.google.android.material.R$attr.state_collapsible; // static int
        goto L_0082;
        v3 = com.google.android.material.R$attr.state_collapsible; // static int
        v3 = -v3;
        v0[v0] = v3;
        v2 = 3;
        v3 = v4.liftable; // boolean
        if (v3 == null) goto L_00a0;
        v3 = v4.lifted; // boolean
        if (v3 == null) goto L_00a0;
        v3 = com.google.android.material.R$attr.state_collapsed; // static int
        goto L_00a6;
        v3 = com.google.android.material.R$attr.state_collapsed; // static int
        v3 = -v3;
        v0[v0] = v3;
        // static: com.google.android.material.appbar.AppBarLayout.mergeDrawableStates -> int[]
        result = com.google.android.material.appbar.AppBarLayout.mergeDrawableStates(v1, v0);
        v2 = result;
        return v2;
    }

    protected void method_37380() {
        v7 = this;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        v12 = v21;
        android.widget.LinearLayout.onLayout(v7, v8, v9, v10, v11, v12);
        com.google.android.material.appbar.AppBarLayout.invalidateScrollRanges(v7);
        v0 = 0;
        v7.haveChildWithInterpolator = v0; // boolean
        v1 = 0;
        // virtual: com.google.android.material.appbar.AppBarLayout.getChildCount -> int
        result = com.google.android.material.appbar.AppBarLayout.getChildCount(v7);
        v2 = result;
        v3 = 1;
        if (v1 >= v2) goto L_006a;
        // virtual: com.google.android.material.appbar.AppBarLayout.getChildAt -> android.view.View
        result = com.google.android.material.appbar.AppBarLayout.getChildAt(v7, v1);
        v4 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v5 = result;
        v5 = (com.google.android.material.appbar.AppBarLayout$LayoutParams) v0;
        // virtual: com.google.android.material.appbar.AppBarLayout$LayoutParams.getScrollInterpolator -> android.view.animation.Interpolator
        result = com.google.android.material.appbar.AppBarLayout$LayoutParams.getScrollInterpolator(v5);
        v6 = result;
        if (v6 == null) goto L_0062;
        v7.haveChildWithInterpolator = v3; // boolean
        goto L_006a;
        v1 = v1 + 1;
        goto L_0034;
        v1 = v7.liftableOverride; // boolean
        if (v1 != null) goto L_008e;
        v1 = v7.liftOnScroll; // boolean
        if (v1 != null) goto L_0086;
        // direct: com.google.android.material.appbar.AppBarLayout.hasCollapsibleChild -> boolean
        result = com.google.android.material.appbar.AppBarLayout.hasCollapsibleChild(v7);
        v1 = result;
        if (v1 == null) goto L_0088;
        v0 = 1;
        // direct: com.google.android.material.appbar.AppBarLayout.setLiftableState -> boolean
        result = com.google.android.material.appbar.AppBarLayout.setLiftableState(v7, v0);
        return;
    }

    protected void method_37381() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        android.widget.LinearLayout.onMeasure(v0, v1, v2);
        com.google.android.material.appbar.AppBarLayout.invalidateScrollRanges(v0);
        return;
    }

     void method_37382() {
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
        com.google.android.material.appbar.AppBarLayout.invalidateScrollRanges(v2);
        return v3;
    }

    public void method_37384() {
        v1 = this;
        v2 = v7;
        v0 = v1.listeners; // java.util.List
        if (v0 == null) goto L_001a;
        if (v2 == null) goto L_001a;
        // interface: java.util.List.remove -> boolean
        result = java.util.List.remove(v0, v2);
        return;
    }

    public void method_37385() {
        v0 = this;
        v1 = v6;
        com.google.android.material.appbar.AppBarLayout.removeOnOffsetChangedListener(v0, v1);
        return;
    }

     void method_37387() {
        v1 = this;
        v0 = 0;
        v1.pendingAction = v0; // int
        return;
    }

    public void method_37388() {
        v1 = this;
        v2 = v7;
        // static: androidx.core.view.ViewCompat.isLaidOut -> boolean
        result = androidx.core.view.ViewCompat.isLaidOut(v1);
        v0 = result;
        com.google.android.material.appbar.AppBarLayout.setExpanded(v1, v2, v0);
        return;
    }

    public void method_37389() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 1;
        com.google.android.material.appbar.AppBarLayout.setExpanded(v1, v2, v3, v0);
        return;
    }

    public void method_37392() {
        v0 = this;
        v1 = v6;
        v0.liftOnScroll = v1; // boolean
        return;
    }

    public void method_37393() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        v1.liftableOverride = v0; // boolean
        // direct: com.google.android.material.appbar.AppBarLayout.setLiftableState -> boolean
        result = com.google.android.material.appbar.AppBarLayout.setLiftableState(v1, v2);
        v0 = result;
        return v0;
    }

    public void method_37395() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.appbar.AppBarLayout.setLiftedState -> boolean
        result = com.google.android.material.appbar.AppBarLayout.setLiftedState(v1, v2);
        v0 = result;
        return v0;
    }

     void method_37396() {
        v1 = this;
        v2 = v7;
        v0 = v1.lifted; // boolean
        if (v0 == v2) goto L_001e;
        v1.lifted = v2; // boolean
        com.google.android.material.appbar.AppBarLayout.refreshDrawableState(v1);
        v0 = 1;
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_37397() {
        v2 = this;
        v3 = v8;
        v0 = 1;
        if (v3 != v0) goto L_0016;
        android.widget.LinearLayout.setOrientation(v2, v3);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "AppBarLayout is always vertical and does not support horizontal orientation";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_37398() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        com.google.android.material.appbar.ViewUtilsLollipop.setDefaultAppBarLayoutStateListAnimator(v2, v3);
        return;
    }

}
