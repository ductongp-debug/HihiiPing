package com.google.android.material.snackbar;

// Decompiled from: Lcom/google/android/material/snackbar/BaseTransientBottomBar;
public abstract class BaseTransientBottomBar {

    // --- Static Fields ---
    static final int ANIMATION_DURATION;
    static final int ANIMATION_FADE_DURATION;
    public static final int LENGTH_INDEFINITE;
    public static final int LENGTH_LONG;
    public static final int LENGTH_SHORT;
    static final int MSG_DISMISS;
    static final int MSG_SHOW;
    private static final int[] SNACKBAR_STYLE_ATTR;
    private static final boolean USE_OFFSET_API;
    static final android.os.Handler handler;

    // --- Instance Fields ---
    private final android.view.accessibility.AccessibilityManager accessibilityManager;
    private com.google.android.material.snackbar.BaseTransientBottomBar$Behavior behavior;
    private java.util.List callbacks;
    private final com.google.android.material.snackbar.ContentViewCallback contentViewCallback;
    private final android.content.Context context;
    private int duration;
    final com.google.android.material.snackbar.SnackbarManager$Callback managerCallback;
    private final android.view.ViewGroup targetParent;
    protected final com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout view;

    static {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 1;
        v2 = 0;
        v3 = 16;
        if (v0 < v3) goto L_0022;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 19;
        if (v0 > v3) goto L_0022;
        v0 = 1;
        goto L_0024;
        v0 = 0;
        com.google.android.material.snackbar.BaseTransientBottomBar.USE_OFFSET_API = v0; // static boolean
        v0 = new int[v1];
        v1 = com.google.android.material.R$attr.snackbarStyle; // static int
        v0[v0] = v1;
        com.google.android.material.snackbar.BaseTransientBottomBar.SNACKBAR_STYLE_ATTR = v0; // static int[]
        v0 = new android.os.Handler();
        // static: android.os.Looper.getMainLooper -> android.os.Looper
        result = android.os.Looper.getMainLooper();
        v1 = result;
        v2 = new com.google.android.material.snackbar.BaseTransientBottomBar$1();
        v2 = /* new com.google.android.material.snackbar.BaseTransientBottomBar$1(); */ com.google.android.material.snackbar.BaseTransientBottomBar$1.<init>(v2);
        v0 = /* new android.os.Handler(v1, v2); */ android.os.Handler.<init>(v0, v1, v2);
        com.google.android.material.snackbar.BaseTransientBottomBar.handler = v0; // static android.os.Handler
        return;
    }

    protected void BaseTransientBottomBar(android.view.ViewGroup p0, android.view.View p1, com.google.android.material.snackbar.ContentViewCallback p2) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v4 = /* new java.lang.Object(); */ java.lang.Object.<init>(v4);
        v0 = new com.google.android.material.snackbar.BaseTransientBottomBar$4();
        v0 = /* new com.google.android.material.snackbar.BaseTransientBottomBar$4(v4); */ com.google.android.material.snackbar.BaseTransientBottomBar$4.<init>(v0, v4);
        v4.managerCallback = v0; // com.google.android.material.snackbar.SnackbarManager$Callback
        if (v5 == null) goto L_00e4;
        if (v6 == null) goto L_00d2;
        if (v7 == null) goto L_00c0;
        v4.targetParent = v5; // android.view.ViewGroup
        v4.contentViewCallback = v7; // com.google.android.material.snackbar.ContentViewCallback
        // virtual: android.view.ViewGroup.getContext -> android.content.Context
        result = android.view.ViewGroup.getContext(v5);
        v0 = result;
        v4.context = v0; // android.content.Context
        com.google.android.material.internal.ThemeEnforcement.checkAppCompatTheme(v0);
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v0);
        v1 = result;
        // virtual: com.google.android.material.snackbar.BaseTransientBottomBar.getSnackbarBaseLayoutResId -> int
        result = com.google.android.material.snackbar.BaseTransientBottomBar.getSnackbarBaseLayoutResId(v4);
        v2 = result;
        v3 = 0;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v1, v2, v5, v3);
        v2 = result;
        v2 = (com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout) v0;
        v4.view = v2; // com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout
        com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.addView(v2, v6);
        v3 = 1;
        androidx.core.view.ViewCompat.setAccessibilityLiveRegion(v2, v3);
        androidx.core.view.ViewCompat.setImportantForAccessibility(v2, v3);
        androidx.core.view.ViewCompat.setFitsSystemWindows(v2, v3);
        v3 = new com.google.android.material.snackbar.BaseTransientBottomBar$2();
        v3 = /* new com.google.android.material.snackbar.BaseTransientBottomBar$2(v4); */ com.google.android.material.snackbar.BaseTransientBottomBar$2.<init>(v3, v4);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(v2, v3);
        v3 = new com.google.android.material.snackbar.BaseTransientBottomBar$3();
        v3 = /* new com.google.android.material.snackbar.BaseTransientBottomBar$3(v4); */ com.google.android.material.snackbar.BaseTransientBottomBar$3.<init>(v3, v4);
        androidx.core.view.ViewCompat.setAccessibilityDelegate(v2, v3);
        v2 = "accessibility";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v0, v2);
        v0 = result;
        v0 = (android.view.accessibility.AccessibilityManager) v0;
        v4.accessibilityManager = v0; // android.view.accessibility.AccessibilityManager
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Transient bottom bar must have non-null callback";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Transient bottom bar must have non-null content";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Transient bottom bar must have non-null parent";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    static com.google.android.material.snackbar.ContentViewCallback access$100(com.google.android.material.snackbar.BaseTransientBottomBar p0) {
        v1 = p0;
        v0 = v1.contentViewCallback; // com.google.android.material.snackbar.ContentViewCallback
        return v0;
    }

    static boolean access$200() {
        v0 = com.google.android.material.snackbar.BaseTransientBottomBar.USE_OFFSET_API; // static boolean
        return v0;
    }

    private void animateViewOut(int p0) {
        v4 = this;
        v5 = p0;
        v0 = new android.animation.ValueAnimator();
        v0 = /* new android.animation.ValueAnimator(); */ android.animation.ValueAnimator.<init>(v0);
        v1 = 2;
        v1 = new int[v1];
        v2 = 0;
        v0[v1] = v2;
        // direct: com.google.android.material.snackbar.BaseTransientBottomBar.getTranslationYBottom -> int
        result = com.google.android.material.snackbar.BaseTransientBottomBar.getTranslationYBottom(v4);
        v2 = result;
        v3 = 1;
        v0[v1] = v2;
        android.animation.ValueAnimator.setIntValues(v0, v1);
        v1 = com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR; // static android.animation.TimeInterpolator
        android.animation.ValueAnimator.setInterpolator(v0, v1);
        v1 = 250L;
        // virtual: android.animation.ValueAnimator.setDuration -> android.animation.ValueAnimator
        result = android.animation.ValueAnimator.setDuration(v0, v1, v2);
        v1 = new com.google.android.material.snackbar.BaseTransientBottomBar$10();
        v1 = /* new com.google.android.material.snackbar.BaseTransientBottomBar$10(v4, v5); */ com.google.android.material.snackbar.BaseTransientBottomBar$10.<init>(v1, v4, v5);
        android.animation.ValueAnimator.addListener(v0, v1);
        v1 = new com.google.android.material.snackbar.BaseTransientBottomBar$11();
        v1 = /* new com.google.android.material.snackbar.BaseTransientBottomBar$11(v4); */ com.google.android.material.snackbar.BaseTransientBottomBar$11.<init>(v1, v4);
        android.animation.ValueAnimator.addUpdateListener(v0, v1);
        android.animation.ValueAnimator.start(v0);
        return;
    }

    private int getTranslationYBottom() {
        v3 = this;
        v0 = v3.view; // com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout
        // virtual: com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.getHeight -> int
        result = com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.getHeight(v0);
        v0 = result;
        v1 = v3.view; // com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout
        // virtual: com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.getLayoutParams(v1);
        v1 = result;
        v2 = (v1 instanceof android.view.ViewGroup$MarginLayoutParams) ? 1 : 0;
        if (v2 == null) goto L_0030;
        v2 = v1;
        v2 = (android.view.ViewGroup$MarginLayoutParams) v0;
        v2 = v2.bottomMargin; // int
        v0 += v2;
        return v0;
    }

    public void method_41940() {
        v1 = this;
        v2 = v7;
        if (v2 != null) goto L_000e;
        return v1;
        v0 = v1.callbacks; // java.util.List
        if (v0 != null) goto L_0024;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.callbacks = v0; // java.util.List
        v0 = v1.callbacks; // java.util.List
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v2);
        return v1;
    }

     void method_41941() {
        v5 = this;
        // direct: com.google.android.material.snackbar.BaseTransientBottomBar.getTranslationYBottom -> int
        result = com.google.android.material.snackbar.BaseTransientBottomBar.getTranslationYBottom(v5);
        v0 = result;
        v1 = com.google.android.material.snackbar.BaseTransientBottomBar.USE_OFFSET_API; // static boolean
        if (v1 == null) goto L_0022;
        v1 = v5.view; // com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout
        androidx.core.view.ViewCompat.offsetTopAndBottom(v1, v0);
        goto L_002e;
        v1 = v5.view; // com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout
        v2 = (float) v0;
        com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.setTranslationY(v1, v2);
        v1 = new android.animation.ValueAnimator();
        v1 = /* new android.animation.ValueAnimator(); */ android.animation.ValueAnimator.<init>(v1);
        v2 = 2;
        v2 = new int[v2];
        v3 = 0;
        v0[v2] = v0;
        v4 = 1;
        v0[v2] = v3;
        android.animation.ValueAnimator.setIntValues(v1, v2);
        v2 = com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR; // static android.animation.TimeInterpolator
        android.animation.ValueAnimator.setInterpolator(v1, v2);
        v2 = 250L;
        // virtual: android.animation.ValueAnimator.setDuration -> android.animation.ValueAnimator
        result = android.animation.ValueAnimator.setDuration(v1, v2, v3);
        v2 = new com.google.android.material.snackbar.BaseTransientBottomBar$8();
        v2 = /* new com.google.android.material.snackbar.BaseTransientBottomBar$8(v5); */ com.google.android.material.snackbar.BaseTransientBottomBar$8.<init>(v2, v5);
        android.animation.ValueAnimator.addListener(v1, v2);
        v2 = new com.google.android.material.snackbar.BaseTransientBottomBar$9();
        v2 = /* new com.google.android.material.snackbar.BaseTransientBottomBar$9(v5, v0); */ com.google.android.material.snackbar.BaseTransientBottomBar$9.<init>(v2, v5, v0);
        android.animation.ValueAnimator.addUpdateListener(v1, v2);
        android.animation.ValueAnimator.start(v1);
        return;
    }

    public void method_41943() {
        v1 = this;
        v0 = 3;
        com.google.android.material.snackbar.BaseTransientBottomBar.dispatchDismiss(v1, v0);
        return;
    }

    protected void method_41944() {
        v2 = this;
        v3 = v8;
        // static: com.google.android.material.snackbar.SnackbarManager.getInstance -> com.google.android.material.snackbar.SnackbarManager
        result = com.google.android.material.snackbar.SnackbarManager.getInstance();
        v0 = result;
        v1 = v2.managerCallback; // com.google.android.material.snackbar.SnackbarManager$Callback
        com.google.android.material.snackbar.SnackbarManager.dismiss(v0, v1, v3);
        return;
    }

    public void method_41945() {
        v1 = this;
        v0 = v1.behavior; // com.google.android.material.snackbar.BaseTransientBottomBar$Behavior
        return v0;
    }

    public void method_41946() {
        v1 = this;
        v0 = v1.context; // android.content.Context
        return v0;
    }

    public void method_41947() {
        v1 = this;
        v0 = v1.duration; // int
        return v0;
    }

    protected void method_41948() {
        v1 = this;
        v0 = new com.google.android.material.snackbar.BaseTransientBottomBar$Behavior();
        v0 = /* new com.google.android.material.snackbar.BaseTransientBottomBar$Behavior(); */ com.google.android.material.snackbar.BaseTransientBottomBar$Behavior.<init>(v0);
        return v0;
    }

    protected void method_41949() {
        v1 = this;
        // virtual: com.google.android.material.snackbar.BaseTransientBottomBar.hasSnackbarStyleAttr -> boolean
        result = com.google.android.material.snackbar.BaseTransientBottomBar.hasSnackbarStyleAttr(v1);
        v0 = result;
        if (v0 == null) goto L_0018;
        v0 = com.google.android.material.R$layout.mtrl_layout_snackbar; // static int
        goto L_001c;
        v0 = com.google.android.material.R$layout.design_layout_snackbar; // static int
        return v0;
    }

    public void method_41951() {
        v1 = this;
        v0 = v1.view; // com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout
        return v0;
    }

    protected void method_41952() {
        v4 = this;
        v0 = v4.context; // android.content.Context
        v1 = com.google.android.material.snackbar.BaseTransientBottomBar.SNACKBAR_STYLE_ATTR; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v0, v1);
        v0 = result;
        v1 = 0;
        v2 = -1;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v0, v1, v2);
        v3 = result;
        android.content.res.TypedArray.recycle(v0);
        if (v3 == v2) goto L_002c;
        v1 = 1;
        return v1;
    }

    final void method_41953() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.snackbar.BaseTransientBottomBar.shouldAnimate -> boolean
        result = com.google.android.material.snackbar.BaseTransientBottomBar.shouldAnimate(v1);
        v0 = result;
        if (v0 == null) goto L_002e;
        v0 = v1.view; // com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout
        // virtual: com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.getVisibility -> int
        result = com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.getVisibility(v0);
        v0 = result;
        if (v0 != null) goto L_002e;
        com.google.android.material.snackbar.BaseTransientBottomBar.animateViewOut(v1, v2);
        goto L_0034;
        com.google.android.material.snackbar.BaseTransientBottomBar.onViewHidden(v1, v2);
        return;
    }

    public void method_41954() {
        v2 = this;
        // static: com.google.android.material.snackbar.SnackbarManager.getInstance -> com.google.android.material.snackbar.SnackbarManager
        result = com.google.android.material.snackbar.SnackbarManager.getInstance();
        v0 = result;
        v1 = v2.managerCallback; // com.google.android.material.snackbar.SnackbarManager$Callback
        // virtual: com.google.android.material.snackbar.SnackbarManager.isCurrent -> boolean
        result = com.google.android.material.snackbar.SnackbarManager.isCurrent(v0, v1);
        v0 = result;
        return v0;
    }

    public void method_41955() {
        v2 = this;
        // static: com.google.android.material.snackbar.SnackbarManager.getInstance -> com.google.android.material.snackbar.SnackbarManager
        result = com.google.android.material.snackbar.SnackbarManager.getInstance();
        v0 = result;
        v1 = v2.managerCallback; // com.google.android.material.snackbar.SnackbarManager$Callback
        // virtual: com.google.android.material.snackbar.SnackbarManager.isCurrentOrNext -> boolean
        result = com.google.android.material.snackbar.SnackbarManager.isCurrentOrNext(v0, v1);
        v0 = result;
        return v0;
    }

     void method_41956() {
        v3 = this;
        v4 = v9;
        // static: com.google.android.material.snackbar.SnackbarManager.getInstance -> com.google.android.material.snackbar.SnackbarManager
        result = com.google.android.material.snackbar.SnackbarManager.getInstance();
        v0 = result;
        v1 = v3.managerCallback; // com.google.android.material.snackbar.SnackbarManager$Callback
        com.google.android.material.snackbar.SnackbarManager.onDismissed(v0, v1);
        v0 = v3.callbacks; // java.util.List
        if (v0 == null) goto L_0050;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v0 = result;
        v1 = v0 + -1;
        if (v1 < 0) goto L_0050;
        v2 = v3.callbacks; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v1);
        v2 = result;
        v2 = (com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback) v0;
        com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback.onDismissed(v2, v3, v4);
        v1 = v1 + -1;
        goto L_002e;
        v0 = v3.view; // com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout
        // virtual: com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.getParent -> android.view.ViewParent
        result = com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.getParent(v0);
        v0 = result;
        v1 = (v0 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v1 == null) goto L_0074;
        v1 = v0;
        v1 = (android.view.ViewGroup) v0;
        v2 = v3.view; // com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout
        android.view.ViewGroup.removeView(v1, v2);
        return;
    }

     void method_41957() {
        v3 = this;
        // static: com.google.android.material.snackbar.SnackbarManager.getInstance -> com.google.android.material.snackbar.SnackbarManager
        result = com.google.android.material.snackbar.SnackbarManager.getInstance();
        v0 = result;
        v1 = v3.managerCallback; // com.google.android.material.snackbar.SnackbarManager$Callback
        com.google.android.material.snackbar.SnackbarManager.onShown(v0, v1);
        v0 = v3.callbacks; // java.util.List
        if (v0 == null) goto L_004c;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v0 = result;
        v1 = v0 + -1;
        if (v1 < 0) goto L_004c;
        v2 = v3.callbacks; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v1);
        v2 = result;
        v2 = (com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback) v0;
        com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback.onShown(v2, v3);
        v1 = v1 + -1;
        goto L_002a;
        return;
    }

    public void method_41958() {
        v1 = this;
        v2 = v7;
        if (v2 != null) goto L_000e;
        return v1;
        v0 = v1.callbacks; // java.util.List
        if (v0 != null) goto L_0018;
        return v1;
        // interface: java.util.List.remove -> boolean
        result = java.util.List.remove(v0, v2);
        return v1;
    }

    public void method_41959() {
        v0 = this;
        v1 = v6;
        v0.behavior = v1; // com.google.android.material.snackbar.BaseTransientBottomBar$Behavior
        return v0;
    }

    public void method_41960() {
        v0 = this;
        v1 = v6;
        v0.duration = v1; // int
        return v0;
    }

     void method_41961() {
        v4 = this;
        v0 = 1;
        v1 = v4.accessibilityManager; // android.view.accessibility.AccessibilityManager
        v2 = 1;
        // virtual: android.view.accessibility.AccessibilityManager.getEnabledAccessibilityServiceList -> java.util.List
        result = android.view.accessibility.AccessibilityManager.getEnabledAccessibilityServiceList(v1, v2);
        v1 = result;
        if (v1 == null) goto L_0028;
        // interface: java.util.List.isEmpty -> boolean
        result = java.util.List.isEmpty(v1);
        v3 = result;
        if (v3 == null) goto L_0028;
        goto L_002a;
        v2 = 0;
        return v2;
    }

    public void method_41962() {
        v3 = this;
        // static: com.google.android.material.snackbar.SnackbarManager.getInstance -> com.google.android.material.snackbar.SnackbarManager
        result = com.google.android.material.snackbar.SnackbarManager.getInstance();
        v0 = result;
        // virtual: com.google.android.material.snackbar.BaseTransientBottomBar.getDuration -> int
        result = com.google.android.material.snackbar.BaseTransientBottomBar.getDuration(v3);
        v1 = result;
        v2 = v3.managerCallback; // com.google.android.material.snackbar.SnackbarManager$Callback
        com.google.android.material.snackbar.SnackbarManager.show(v0, v1, v2);
        return;
    }

    final void method_41963() {
        v4 = this;
        v0 = v4.view; // com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout
        // virtual: com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.getParent -> android.view.ViewParent
        result = com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.getParent(v0);
        v0 = result;
        if (v0 != null) goto L_0084;
        v0 = v4.view; // com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout
        // virtual: com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.getLayoutParams(v0);
        v0 = result;
        v1 = (v0 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) ? 1 : 0;
        if (v1 == null) goto L_0076;
        v1 = v0;
        v1 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        v2 = v4.behavior; // com.google.android.material.snackbar.BaseTransientBottomBar$Behavior
        if (v2 != null) goto L_0042;
        // virtual: com.google.android.material.snackbar.BaseTransientBottomBar.getNewBehavior -> com.google.android.material.behavior.SwipeDismissBehavior
        result = com.google.android.material.snackbar.BaseTransientBottomBar.getNewBehavior(v4);
        v2 = result;
        goto L_0044;
        v3 = (v2 instanceof com.google.android.material.snackbar.BaseTransientBottomBar$Behavior) ? 1 : 0;
        if (v3 == null) goto L_0058;
        v3 = v2;
        v3 = (com.google.android.material.snackbar.BaseTransientBottomBar$Behavior) v0;
        com.google.android.material.snackbar.BaseTransientBottomBar$Behavior.access$000(v3, v4);
        v3 = new com.google.android.material.snackbar.BaseTransientBottomBar$5();
        v3 = /* new com.google.android.material.snackbar.BaseTransientBottomBar$5(v4); */ com.google.android.material.snackbar.BaseTransientBottomBar$5.<init>(v3, v4);
        com.google.android.material.behavior.SwipeDismissBehavior.setListener(v2, v3);
        androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.setBehavior(v1, v2);
        v3 = 80;
        v1.insetEdge = v3; // int
        v1 = v4.targetParent; // android.view.ViewGroup
        v2 = v4.view; // com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout
        android.view.ViewGroup.addView(v1, v2);
        v0 = v4.view; // com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout
        v1 = new com.google.android.material.snackbar.BaseTransientBottomBar$6();
        v1 = /* new com.google.android.material.snackbar.BaseTransientBottomBar$6(v4); */ com.google.android.material.snackbar.BaseTransientBottomBar$6.<init>(v1, v4);
        com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.setOnAttachStateChangeListener(v0, v1);
        v0 = v4.view; // com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout
        // static: androidx.core.view.ViewCompat.isLaidOut -> boolean
        result = androidx.core.view.ViewCompat.isLaidOut(v0);
        v0 = result;
        if (v0 == null) goto L_00c8;
        // virtual: com.google.android.material.snackbar.BaseTransientBottomBar.shouldAnimate -> boolean
        result = com.google.android.material.snackbar.BaseTransientBottomBar.shouldAnimate(v4);
        v0 = result;
        if (v0 == null) goto L_00be;
        com.google.android.material.snackbar.BaseTransientBottomBar.animateViewIn(v4);
        goto L_00dc;
        com.google.android.material.snackbar.BaseTransientBottomBar.onViewShown(v4);
        goto L_00dc;
        v0 = v4.view; // com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout
        v1 = new com.google.android.material.snackbar.BaseTransientBottomBar$7();
        v1 = /* new com.google.android.material.snackbar.BaseTransientBottomBar$7(v4); */ com.google.android.material.snackbar.BaseTransientBottomBar$7.<init>(v1, v4);
        com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout.setOnLayoutChangeListener(v0, v1);
        return;
    }

}
