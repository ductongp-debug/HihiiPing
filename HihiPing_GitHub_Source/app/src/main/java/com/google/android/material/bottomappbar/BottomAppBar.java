package com.google.android.material.bottomappbar;

// Decompiled from: Lcom/google/android/material/bottomappbar/BottomAppBar;
public class BottomAppBar extends androidx.appcompat.widget.Toolbar implements androidx.coordinatorlayout.widget.CoordinatorLayout$AttachedBehavior {

    // --- Static Fields ---
    private static final long ANIMATION_DURATION;
    public static final int FAB_ALIGNMENT_MODE_CENTER;
    public static final int FAB_ALIGNMENT_MODE_END;

    // --- Instance Fields ---
    private android.animation.Animator attachAnimator;
    private int fabAlignmentMode;
     android.animation.AnimatorListenerAdapter fabAnimationListener;
    private boolean fabAttached;
    private final int fabOffsetEndMode;
    private boolean hideOnScroll;
    private final com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable;
    private android.animation.Animator menuAnimator;
    private android.animation.Animator modeAnimator;
    private final com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment topEdgeTreatment;

    public void BottomAppBar(android.content.Context p0) {
        v2 = this;
        v3 = p0;
        v0 = 0;
        v1 = 0;
        v2 = /* new com.google.android.material.bottomappbar.BottomAppBar(v3, v0, v1); */ com.google.android.material.bottomappbar.BottomAppBar.<init>(v2, v3, v0, v1);
        return;
    }

    public void BottomAppBar(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = com.google.android.material.R$attr.bottomAppBarStyle; // static int
        v1 = /* new com.google.android.material.bottomappbar.BottomAppBar(v2, v3, v0); */ com.google.android.material.bottomappbar.BottomAppBar.<init>(v1, v2, v3, v0);
        return;
    }

    public void BottomAppBar(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v8 = /* new androidx.appcompat.widget.Toolbar(v9, v10, v11); */ androidx.appcompat.widget.Toolbar.<init>(v8, v9, v10, v11);
        v0 = 1;
        v8.fabAttached = v0; // boolean
        v1 = new com.google.android.material.bottomappbar.BottomAppBar$7();
        v1 = /* new com.google.android.material.bottomappbar.BottomAppBar$7(v8); */ com.google.android.material.bottomappbar.BottomAppBar$7.<init>(v1, v8);
        v8.fabAnimationListener = v1; // android.animation.AnimatorListenerAdapter
        v4 = com.google.android.material.R$styleable.BottomAppBar; // static int[]
        v6 = com.google.android.material.R$style.Widget_MaterialComponents_BottomAppBar; // static int
        v1 = 0;
        v7 = new int[v1];
        v2 = v9;
        v3 = v10;
        v5 = v11;
        result = com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(v2, v3, v4, v5, v6, v7); // android.content.res.TypedArray
        v2 = result;
        v3 = com.google.android.material.R$styleable.BottomAppBar_backgroundTint; // static int
        // static: com.google.android.material.resources.MaterialResources.getColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.resources.MaterialResources.getColorStateList(v9, v2, v3);
        v3 = result;
        v4 = com.google.android.material.R$styleable.BottomAppBar_fabCradleMargin; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelOffset -> int
        result = android.content.res.TypedArray.getDimensionPixelOffset(v2, v4, v1);
        v4 = result;
        v4 = (float) v4;
        v5 = com.google.android.material.R$styleable.BottomAppBar_fabCradleRoundedCornerRadius; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelOffset -> int
        result = android.content.res.TypedArray.getDimensionPixelOffset(v2, v5, v1);
        v5 = result;
        v5 = (float) v5;
        v6 = com.google.android.material.R$styleable.BottomAppBar_fabCradleVerticalOffset; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelOffset -> int
        result = android.content.res.TypedArray.getDimensionPixelOffset(v2, v6, v1);
        v6 = result;
        v6 = (float) v6;
        v7 = com.google.android.material.R$styleable.BottomAppBar_fabAlignmentMode; // static int
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v2, v7, v1);
        v7 = result;
        v8.fabAlignmentMode = v7; // int
        v7 = com.google.android.material.R$styleable.BottomAppBar_hideOnScroll; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v2, v7, v1);
        v1 = result;
        v8.hideOnScroll = v1; // boolean
        android.content.res.TypedArray.recycle(v2);
        // virtual: com.google.android.material.bottomappbar.BottomAppBar.getResources -> android.content.res.Resources
        result = com.google.android.material.bottomappbar.BottomAppBar.getResources(v8);
        v1 = result;
        v7 = com.google.android.material.R$dimen.mtrl_bottomappbar_fabOffsetEndMode; // static int
        // virtual: android.content.res.Resources.getDimensionPixelOffset -> int
        result = android.content.res.Resources.getDimensionPixelOffset(v1, v7);
        v1 = result;
        v8.fabOffsetEndMode = v1; // int
        v1 = new com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment();
        v1 = /* new com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment(v4, v5, v6); */ com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment.<init>(v1, v4, v5, v6);
        v8.topEdgeTreatment = v1; // com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment
        v7 = new com.google.android.material.shape.ShapePathModel();
        v7 = /* new com.google.android.material.shape.ShapePathModel(); */ com.google.android.material.shape.ShapePathModel.<init>(v7);
        com.google.android.material.shape.ShapePathModel.setTopEdge(v7, v1);
        v1 = new com.google.android.material.shape.MaterialShapeDrawable();
        v1 = /* new com.google.android.material.shape.MaterialShapeDrawable(v7); */ com.google.android.material.shape.MaterialShapeDrawable.<init>(v1, v7);
        v8.materialShapeDrawable = v1; // com.google.android.material.shape.MaterialShapeDrawable
        com.google.android.material.shape.MaterialShapeDrawable.setShadowEnabled(v1, v0);
        v0 = android.graphics.Paint$Style.FILL; // static android.graphics.Paint$Style
        com.google.android.material.shape.MaterialShapeDrawable.setPaintStyle(v1, v0);
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v1, v3);
        androidx.core.view.ViewCompat.setBackground(v8, v1);
        return;
    }

    static android.animation.Animator access$002(com.google.android.material.bottomappbar.BottomAppBar p0, android.animation.Animator p1) {
        v0 = p0;
        v1 = p1;
        v0.modeAnimator = v1; // android.animation.Animator
        return v1;
    }

    static com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment access$100(com.google.android.material.bottomappbar.BottomAppBar p0) {
        v1 = p0;
        v0 = v1.topEdgeTreatment; // com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment
        return v0;
    }

    static void access$1000(com.google.android.material.bottomappbar.BottomAppBar p0, com.google.android.material.floatingactionbutton.FloatingActionButton p1) {
        v0 = p0;
        v1 = p1;
        com.google.android.material.bottomappbar.BottomAppBar.addFabAnimationListeners(v0, v1);
        return;
    }

    static com.google.android.material.floatingactionbutton.FloatingActionButton access$1100(com.google.android.material.bottomappbar.BottomAppBar p0) {
        v1 = p0;
        // direct: com.google.android.material.bottomappbar.BottomAppBar.findDependentFab -> com.google.android.material.floatingactionbutton.FloatingActionButton
        result = com.google.android.material.bottomappbar.BottomAppBar.findDependentFab(v1);
        v0 = result;
        return v0;
    }

    static boolean access$1200(com.google.android.material.bottomappbar.BottomAppBar p0) {
        v1 = p0;
        // direct: com.google.android.material.bottomappbar.BottomAppBar.isAnimationRunning -> boolean
        result = com.google.android.material.bottomappbar.BottomAppBar.isAnimationRunning(v1);
        v0 = result;
        return v0;
    }

    static void access$1300(com.google.android.material.bottomappbar.BottomAppBar p0) {
        v0 = p0;
        com.google.android.material.bottomappbar.BottomAppBar.setCutoutState(v0);
        return;
    }

    static float access$1400(com.google.android.material.bottomappbar.BottomAppBar p0) {
        v1 = p0;
        // direct: com.google.android.material.bottomappbar.BottomAppBar.getFabTranslationY -> float
        result = com.google.android.material.bottomappbar.BottomAppBar.getFabTranslationY(v1);
        v0 = result;
        return v0;
    }

    static com.google.android.material.shape.MaterialShapeDrawable access$200(com.google.android.material.bottomappbar.BottomAppBar p0) {
        v1 = p0;
        v0 = v1.materialShapeDrawable; // com.google.android.material.shape.MaterialShapeDrawable
        return v0;
    }

    static android.animation.Animator access$302(com.google.android.material.bottomappbar.BottomAppBar p0, android.animation.Animator p1) {
        v0 = p0;
        v1 = p1;
        v0.menuAnimator = v1; // android.animation.Animator
        return v1;
    }

    static void access$400(com.google.android.material.bottomappbar.BottomAppBar p0, androidx.appcompat.widget.ActionMenuView p1, int p2, boolean p3) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        v3 = p3;
        com.google.android.material.bottomappbar.BottomAppBar.translateActionMenuView(v0, v1, v2, v3);
        return;
    }

    static android.animation.Animator access$502(com.google.android.material.bottomappbar.BottomAppBar p0, android.animation.Animator p1) {
        v0 = p0;
        v1 = p1;
        v0.attachAnimator = v1; // android.animation.Animator
        return v1;
    }

    static boolean access$600(com.google.android.material.bottomappbar.BottomAppBar p0) {
        v1 = p0;
        v0 = v1.fabAttached; // boolean
        return v0;
    }

    static void access$700(com.google.android.material.bottomappbar.BottomAppBar p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        com.google.android.material.bottomappbar.BottomAppBar.maybeAnimateAttachChange(v0, v1);
        return;
    }

    static int access$800(com.google.android.material.bottomappbar.BottomAppBar p0) {
        v1 = p0;
        v0 = v1.fabAlignmentMode; // int
        return v0;
    }

    static void access$900(com.google.android.material.bottomappbar.BottomAppBar p0, int p1, boolean p2) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        com.google.android.material.bottomappbar.BottomAppBar.maybeAnimateMenuView(v0, v1, v2);
        return;
    }

    private void addFabAnimationListeners(com.google.android.material.floatingactionbutton.FloatingActionButton p0) {
        v1 = this;
        v2 = p0;
        com.google.android.material.bottomappbar.BottomAppBar.removeFabAnimationListeners(v1, v2);
        v0 = v1.fabAnimationListener; // android.animation.AnimatorListenerAdapter
        com.google.android.material.floatingactionbutton.FloatingActionButton.addOnHideAnimationListener(v2, v0);
        v0 = v1.fabAnimationListener; // android.animation.AnimatorListenerAdapter
        com.google.android.material.floatingactionbutton.FloatingActionButton.addOnShowAnimationListener(v2, v0);
        return;
    }

    private void cancelAnimations() {
        v1 = this;
        v0 = v1.attachAnimator; // android.animation.Animator
        if (v0 == null) goto L_0012;
        android.animation.Animator.cancel(v0);
        v0 = v1.menuAnimator; // android.animation.Animator
        if (v0 == null) goto L_0020;
        android.animation.Animator.cancel(v0);
        v0 = v1.modeAnimator; // android.animation.Animator
        if (v0 == null) goto L_002e;
        android.animation.Animator.cancel(v0);
        return;
    }

    private void createCradleShapeAnimation(boolean p0, java.util.List p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        if (v4 == null) goto L_0022;
        v0 = v3.topEdgeTreatment; // com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment
        // direct: com.google.android.material.bottomappbar.BottomAppBar.getFabTranslationX -> float
        result = com.google.android.material.bottomappbar.BottomAppBar.getFabTranslationX(v3);
        v1 = result;
        com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment.setHorizontalOffset(v0, v1);
        v0 = 2;
        v0 = new float[v0];
        v1 = 0;
        v2 = v3.materialShapeDrawable; // com.google.android.material.shape.MaterialShapeDrawable
        // virtual: com.google.android.material.shape.MaterialShapeDrawable.getInterpolation -> float
        result = com.google.android.material.shape.MaterialShapeDrawable.getInterpolation(v2);
        v2 = result;
        v0[v0] = v2;
        v1 = 1;
        if (v4 == null) goto L_0048;
        v2 = 1.0f; // 0x3f800000
        goto L_004a;
        v2 = 0;
        v0[v0] = v2;
        // static: android.animation.ValueAnimator.ofFloat -> android.animation.ValueAnimator
        result = android.animation.ValueAnimator.ofFloat(v0);
        v0 = result;
        v1 = new com.google.android.material.bottomappbar.BottomAppBar$6();
        v1 = /* new com.google.android.material.bottomappbar.BottomAppBar$6(v3); */ com.google.android.material.bottomappbar.BottomAppBar$6.<init>(v1, v3);
        android.animation.ValueAnimator.addUpdateListener(v0, v1);
        v1 = 300L;
        // virtual: android.animation.ValueAnimator.setDuration -> android.animation.ValueAnimator
        result = android.animation.ValueAnimator.setDuration(v0, v1, v2);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v5, v0);
        return;
    }

    private void createCradleTranslationAnimation(int p0, java.util.List p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v0 = v3.fabAttached; // boolean
        if (v0 != null) goto L_0016;
        return;
        v0 = 2;
        v0 = new float[v0];
        v1 = 0;
        v2 = v3.topEdgeTreatment; // com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment
        // virtual: com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment.getHorizontalOffset -> float
        result = com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment.getHorizontalOffset(v2);
        v2 = result;
        v0[v0] = v2;
        v1 = 1;
        // direct: com.google.android.material.bottomappbar.BottomAppBar.getFabTranslationX -> int
        result = com.google.android.material.bottomappbar.BottomAppBar.getFabTranslationX(v3, v4);
        v2 = result;
        v2 = (float) v2;
        v0[v0] = v2;
        // static: android.animation.ValueAnimator.ofFloat -> android.animation.ValueAnimator
        result = android.animation.ValueAnimator.ofFloat(v0);
        v0 = result;
        v1 = new com.google.android.material.bottomappbar.BottomAppBar$2();
        v1 = /* new com.google.android.material.bottomappbar.BottomAppBar$2(v3); */ com.google.android.material.bottomappbar.BottomAppBar$2.<init>(v1, v3);
        android.animation.ValueAnimator.addUpdateListener(v0, v1);
        v1 = 300L;
        // virtual: android.animation.ValueAnimator.setDuration -> android.animation.ValueAnimator
        result = android.animation.ValueAnimator.setDuration(v0, v1, v2);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v5, v0);
        return;
    }

    private void createFabTranslationXAnimation(int p0, java.util.List p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        // direct: com.google.android.material.bottomappbar.BottomAppBar.findDependentFab -> com.google.android.material.floatingactionbutton.FloatingActionButton
        result = com.google.android.material.bottomappbar.BottomAppBar.findDependentFab(v4);
        v0 = result;
        v1 = 1;
        v1 = new float[v1];
        // direct: com.google.android.material.bottomappbar.BottomAppBar.getFabTranslationX -> int
        result = com.google.android.material.bottomappbar.BottomAppBar.getFabTranslationX(v4, v5);
        v2 = result;
        v2 = (float) v2;
        v3 = 0;
        v0[v1] = v2;
        v2 = "translationX";
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v0, v2, v1);
        v0 = result;
        v1 = 300L;
        // virtual: android.animation.ObjectAnimator.setDuration -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.setDuration(v0, v1, v2);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v6, v0);
        return;
    }

    private void createFabTranslationYAnimation(boolean p0, java.util.List p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        // direct: com.google.android.material.bottomappbar.BottomAppBar.findDependentFab -> com.google.android.material.floatingactionbutton.FloatingActionButton
        result = com.google.android.material.bottomappbar.BottomAppBar.findDependentFab(v4);
        v0 = result;
        if (v0 != null) goto L_001a;
        return;
        v1 = 1;
        v1 = new float[v1];
        v2 = 0;
        // direct: com.google.android.material.bottomappbar.BottomAppBar.getFabTranslationY -> float
        result = com.google.android.material.bottomappbar.BottomAppBar.getFabTranslationY(v4, v5);
        v3 = result;
        v0[v1] = v3;
        v2 = "translationY";
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v0, v2, v1);
        v1 = result;
        v2 = 300L;
        // virtual: android.animation.ObjectAnimator.setDuration -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.setDuration(v1, v2, v3);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v6, v1);
        return;
    }

    private void createMenuViewTranslationAnimation(int p0, boolean p1, java.util.List p2) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v11 = p2;
        // direct: com.google.android.material.bottomappbar.BottomAppBar.getActionMenuView -> androidx.appcompat.widget.ActionMenuView
        result = com.google.android.material.bottomappbar.BottomAppBar.getActionMenuView(v8);
        v0 = result;
        if (v0 != null) goto L_001e;
        return;
        v1 = 1;
        v2 = new float[v1];
        v3 = 0;
        v4 = 1.0f; // 0x3f800000
        v0[v2] = v4;
        v5 = "alpha";
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v0, v5, v2);
        v2 = result;
        v6 = v8.fabAttached; // boolean
        if (v6 != null) goto L_0054;
        if (v10 == null) goto L_0064;
        // direct: com.google.android.material.bottomappbar.BottomAppBar.isVisibleFab -> boolean
        result = com.google.android.material.bottomappbar.BottomAppBar.isVisibleFab(v8);
        v6 = result;
        if (v6 == null) goto L_0064;
        v6 = v8.fabAlignmentMode; // int
        if (v6 == v1) goto L_007e;
        if (v9 != v1) goto L_0064;
        goto L_007e;
        // virtual: androidx.appcompat.widget.ActionMenuView.getAlpha -> float
        result = androidx.appcompat.widget.ActionMenuView.getAlpha(v0);
        v1 = result;
        v1 = cmpg-float(v1, v4);
        if (v1 >= 0) goto L_00ce;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v11, v2);
        goto L_00d0;
        v4 = new float[v1];
        v6 = 0;
        v0[v4] = v6;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v0, v5, v4);
        v4 = result;
        v5 = new com.google.android.material.bottomappbar.BottomAppBar$4();
        v5 = /* new com.google.android.material.bottomappbar.BottomAppBar$4(v8, v0, v9, v10); */ com.google.android.material.bottomappbar.BottomAppBar$4.<init>(v5, v8, v0, v9, v10);
        android.animation.Animator.addListener(v4, v5);
        v5 = new android.animation.AnimatorSet();
        v5 = /* new android.animation.AnimatorSet(); */ android.animation.AnimatorSet.<init>(v5);
        v6 = 150L;
        // virtual: android.animation.AnimatorSet.setDuration -> android.animation.AnimatorSet
        result = android.animation.AnimatorSet.setDuration(v5, v6, v7);
        v6 = 2;
        v6 = new android.animation.Animator[v6];
        v0[v6] = v4;
        v0[v6] = v2;
        android.animation.AnimatorSet.playSequentially(v5, v6);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v11, v5);
        return;
    }

    private com.google.android.material.floatingactionbutton.FloatingActionButton findDependentFab() {
        v5 = this;
        // virtual: com.google.android.material.bottomappbar.BottomAppBar.getParent -> android.view.ViewParent
        result = com.google.android.material.bottomappbar.BottomAppBar.getParent(v5);
        v0 = result;
        v0 = (v0 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout) ? 1 : 0;
        v1 = 0;
        if (v0 != null) goto L_0018;
        return v1;
        // virtual: com.google.android.material.bottomappbar.BottomAppBar.getParent -> android.view.ViewParent
        result = com.google.android.material.bottomappbar.BottomAppBar.getParent(v5);
        v0 = result;
        v0 = (androidx.coordinatorlayout.widget.CoordinatorLayout) v0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getDependents -> java.util.List
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getDependents(v0, v5);
        v0 = result;
        // interface: java.util.List.iterator -> java.util.Iterator
        result = java.util.List.iterator(v0);
        v2 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v2);
        v3 = result;
        if (v3 == null) goto L_0060;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v2);
        v3 = result;
        v3 = (android.view.View) v0;
        v4 = (v3 instanceof com.google.android.material.floatingactionbutton.FloatingActionButton) ? 1 : 0;
        if (v4 == null) goto L_005c;
        v1 = v3;
        v1 = (com.google.android.material.floatingactionbutton.FloatingActionButton) v0;
        return v1;
        goto L_0034;
        return v1;
    }

    private androidx.appcompat.widget.ActionMenuView getActionMenuView() {
        v3 = this;
        v0 = 0;
        // virtual: com.google.android.material.bottomappbar.BottomAppBar.getChildCount -> int
        result = com.google.android.material.bottomappbar.BottomAppBar.getChildCount(v3);
        v1 = result;
        if (v0 >= v1) goto L_0032;
        // virtual: com.google.android.material.bottomappbar.BottomAppBar.getChildAt -> android.view.View
        result = com.google.android.material.bottomappbar.BottomAppBar.getChildAt(v3, v0);
        v1 = result;
        v2 = (v1 instanceof androidx.appcompat.widget.ActionMenuView) ? 1 : 0;
        if (v2 == null) goto L_002a;
        v2 = v1;
        v2 = (androidx.appcompat.widget.ActionMenuView) v0;
        return v2;
        v0 = v0 + 1;
        goto L_0006;
        v0 = 0;
        return v0;
    }

    private float getFabTranslationX() {
        v1 = this;
        v0 = v1.fabAlignmentMode; // int
        // direct: com.google.android.material.bottomappbar.BottomAppBar.getFabTranslationX -> int
        result = com.google.android.material.bottomappbar.BottomAppBar.getFabTranslationX(v1, v0);
        v0 = result;
        v0 = (float) v0;
        return v0;
    }

    private int getFabTranslationX(int p0) {
        v4 = this;
        v5 = p0;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v4);
        v0 = result;
        v1 = 0;
        v2 = 1;
        if (v0 != v2) goto L_001e;
        v0 = 1;
        goto L_0020;
        v0 = 0;
        if (v5 != v2) goto L_0044;
        // virtual: com.google.android.material.bottomappbar.BottomAppBar.getMeasuredWidth -> int
        result = com.google.android.material.bottomappbar.BottomAppBar.getMeasuredWidth(v4);
        v1 = result;
        v1 = v1 / 2;
        v3 = v4.fabOffsetEndMode; // int
        v1 -= v3;
        if (v0 == null) goto L_003c;
        v2 = -1;
        v1 = v1 * v2;
        goto L_0046;
        return v1;
    }

    private float getFabTranslationY() {
        v1 = this;
        v0 = v1.fabAttached; // boolean
        // direct: com.google.android.material.bottomappbar.BottomAppBar.getFabTranslationY -> float
        result = com.google.android.material.bottomappbar.BottomAppBar.getFabTranslationY(v1, v0);
        v0 = result;
        return v0;
    }

    private float getFabTranslationY(boolean p0) {
        v9 = this;
        v10 = p0;
        // direct: com.google.android.material.bottomappbar.BottomAppBar.findDependentFab -> com.google.android.material.floatingactionbutton.FloatingActionButton
        result = com.google.android.material.bottomappbar.BottomAppBar.findDependentFab(v9);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0018;
        return v1;
        v2 = new android.graphics.Rect();
        v2 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v2);
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getContentRect -> boolean
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getContentRect(v0, v2);
        // virtual: android.graphics.Rect.height -> int
        result = android.graphics.Rect.height(v2);
        v3 = result;
        v3 = (float) v3;
        v1 = cmpl-float(v3, v1);
        if (v1 != null) goto L_0044;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getMeasuredHeight -> int
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getMeasuredHeight(v0);
        v1 = result;
        v3 = (float) v1;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getHeight -> int
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getHeight(v0);
        v1 = result;
        v4 = v2.bottom; // int
        v1 -= v4;
        v1 = (float) v1;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getHeight -> int
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getHeight(v0);
        v4 = result;
        // virtual: android.graphics.Rect.height -> int
        result = android.graphics.Rect.height(v2);
        v5 = result;
        v4 -= v5;
        v4 = (float) v4;
        // virtual: com.google.android.material.bottomappbar.BottomAppBar.getCradleVerticalOffset -> float
        result = com.google.android.material.bottomappbar.BottomAppBar.getCradleVerticalOffset(v9);
        v5 = result;
        v5 = -v5;
        v6 = 2.0f; // 0x40000000
        v6 = v3 / v6;
        v5 += v6;
        v5 += v1;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.getPaddingBottom -> int
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.getPaddingBottom(v0);
        v6 = result;
        v6 = (float) v6;
        v6 = v4 - v6;
        // virtual: com.google.android.material.bottomappbar.BottomAppBar.getMeasuredHeight -> int
        result = com.google.android.material.bottomappbar.BottomAppBar.getMeasuredHeight(v9);
        v7 = result;
        v7 = -v7;
        v7 = (float) v7;
        if (v10 == null) goto L_00a2;
        v8 = v5;
        goto L_00a4;
        v8 = v6;
        v7 += v8;
        return v7;
    }

    private boolean isAnimationRunning() {
        v1 = this;
        v0 = v1.attachAnimator; // android.animation.Animator
        if (v0 == null) goto L_0018;
        // virtual: android.animation.Animator.isRunning -> boolean
        result = android.animation.Animator.isRunning(v0);
        v0 = result;
        if (v0 != null) goto L_0040;
        v0 = v1.menuAnimator; // android.animation.Animator
        if (v0 == null) goto L_002c;
        // virtual: android.animation.Animator.isRunning -> boolean
        result = android.animation.Animator.isRunning(v0);
        v0 = result;
        if (v0 != null) goto L_0040;
        v0 = v1.modeAnimator; // android.animation.Animator
        if (v0 == null) goto L_0046;
        // virtual: android.animation.Animator.isRunning -> boolean
        result = android.animation.Animator.isRunning(v0);
        v0 = result;
        if (v0 == null) goto L_0046;
        v0 = 1;
        goto L_0048;
        v0 = 0;
        return v0;
    }

    private boolean isVisibleFab() {
        v2 = this;
        // direct: com.google.android.material.bottomappbar.BottomAppBar.findDependentFab -> com.google.android.material.floatingactionbutton.FloatingActionButton
        result = com.google.android.material.bottomappbar.BottomAppBar.findDependentFab(v2);
        v0 = result;
        if (v0 == null) goto L_0022;
        // virtual: com.google.android.material.floatingactionbutton.FloatingActionButton.isOrWillBeShown -> boolean
        result = com.google.android.material.floatingactionbutton.FloatingActionButton.isOrWillBeShown(v0);
        v1 = result;
        if (v1 == null) goto L_0022;
        v1 = 1;
        goto L_0024;
        v1 = 0;
        return v1;
    }

    private void maybeAnimateAttachChange(boolean p0) {
        v3 = this;
        v4 = p0;
        // static: androidx.core.view.ViewCompat.isLaidOut -> boolean
        result = androidx.core.view.ViewCompat.isLaidOut(v3);
        v0 = result;
        if (v0 != null) goto L_0016;
        return;
        v0 = v3.attachAnimator; // android.animation.Animator
        if (v0 == null) goto L_0024;
        android.animation.Animator.cancel(v0);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        if (v4 == null) goto L_0044;
        // direct: com.google.android.material.bottomappbar.BottomAppBar.isVisibleFab -> boolean
        result = com.google.android.material.bottomappbar.BottomAppBar.isVisibleFab(v3);
        v1 = result;
        if (v1 == null) goto L_0044;
        v1 = 1;
        goto L_0046;
        v1 = 0;
        com.google.android.material.bottomappbar.BottomAppBar.createCradleShapeAnimation(v3, v1, v0);
        com.google.android.material.bottomappbar.BottomAppBar.createFabTranslationYAnimation(v3, v4, v0);
        v1 = new android.animation.AnimatorSet();
        v1 = /* new android.animation.AnimatorSet(); */ android.animation.AnimatorSet.<init>(v1);
        android.animation.AnimatorSet.playTogether(v1, v0);
        v3.attachAnimator = v1; // android.animation.Animator
        v2 = new com.google.android.material.bottomappbar.BottomAppBar$5();
        v2 = /* new com.google.android.material.bottomappbar.BottomAppBar$5(v3); */ com.google.android.material.bottomappbar.BottomAppBar$5.<init>(v2, v3);
        android.animation.Animator.addListener(v1, v2);
        v2 = v3.attachAnimator; // android.animation.Animator
        android.animation.Animator.start(v2);
        return;
    }

    private void maybeAnimateMenuView(int p0, boolean p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        // static: androidx.core.view.ViewCompat.isLaidOut -> boolean
        result = androidx.core.view.ViewCompat.isLaidOut(v3);
        v0 = result;
        if (v0 != null) goto L_001a;
        return;
        v0 = v3.menuAnimator; // android.animation.Animator
        if (v0 == null) goto L_0028;
        android.animation.Animator.cancel(v0);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        // direct: com.google.android.material.bottomappbar.BottomAppBar.isVisibleFab -> boolean
        result = com.google.android.material.bottomappbar.BottomAppBar.isVisibleFab(v3);
        v1 = result;
        if (v1 != null) goto L_0042;
        v4 = 0;
        v5 = 0;
        com.google.android.material.bottomappbar.BottomAppBar.createMenuViewTranslationAnimation(v3, v4, v5, v0);
        v1 = new android.animation.AnimatorSet();
        v1 = /* new android.animation.AnimatorSet(); */ android.animation.AnimatorSet.<init>(v1);
        android.animation.AnimatorSet.playTogether(v1, v0);
        v3.menuAnimator = v1; // android.animation.Animator
        v2 = new com.google.android.material.bottomappbar.BottomAppBar$3();
        v2 = /* new com.google.android.material.bottomappbar.BottomAppBar$3(v3); */ com.google.android.material.bottomappbar.BottomAppBar$3.<init>(v2, v3);
        android.animation.Animator.addListener(v1, v2);
        v2 = v3.menuAnimator; // android.animation.Animator
        android.animation.Animator.start(v2);
        return;
    }

    private void maybeAnimateModeChange(int p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.fabAlignmentMode; // int
        if (v0 == v4) goto L_0074;
        // static: androidx.core.view.ViewCompat.isLaidOut -> boolean
        result = androidx.core.view.ViewCompat.isLaidOut(v3);
        v0 = result;
        if (v0 != null) goto L_0020;
        goto L_0074;
        v0 = v3.modeAnimator; // android.animation.Animator
        if (v0 == null) goto L_002e;
        android.animation.Animator.cancel(v0);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        com.google.android.material.bottomappbar.BottomAppBar.createCradleTranslationAnimation(v3, v4, v0);
        com.google.android.material.bottomappbar.BottomAppBar.createFabTranslationXAnimation(v3, v4, v0);
        v1 = new android.animation.AnimatorSet();
        v1 = /* new android.animation.AnimatorSet(); */ android.animation.AnimatorSet.<init>(v1);
        android.animation.AnimatorSet.playTogether(v1, v0);
        v3.modeAnimator = v1; // android.animation.Animator
        v2 = new com.google.android.material.bottomappbar.BottomAppBar$1();
        v2 = /* new com.google.android.material.bottomappbar.BottomAppBar$1(v3); */ com.google.android.material.bottomappbar.BottomAppBar$1.<init>(v2, v3);
        android.animation.Animator.addListener(v1, v2);
        v2 = v3.modeAnimator; // android.animation.Animator
        android.animation.Animator.start(v2);
        return;
        return;
    }

    private void removeFabAnimationListeners(com.google.android.material.floatingactionbutton.FloatingActionButton p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.fabAnimationListener; // android.animation.AnimatorListenerAdapter
        com.google.android.material.floatingactionbutton.FloatingActionButton.removeOnHideAnimationListener(v2, v0);
        v0 = v1.fabAnimationListener; // android.animation.AnimatorListenerAdapter
        com.google.android.material.floatingactionbutton.FloatingActionButton.removeOnShowAnimationListener(v2, v0);
        return;
    }

    private void setCutoutState() {
        v4 = this;
        v0 = v4.topEdgeTreatment; // com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment
        // direct: com.google.android.material.bottomappbar.BottomAppBar.getFabTranslationX -> float
        result = com.google.android.material.bottomappbar.BottomAppBar.getFabTranslationX(v4);
        v1 = result;
        com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment.setHorizontalOffset(v0, v1);
        // direct: com.google.android.material.bottomappbar.BottomAppBar.findDependentFab -> com.google.android.material.floatingactionbutton.FloatingActionButton
        result = com.google.android.material.bottomappbar.BottomAppBar.findDependentFab(v4);
        v0 = result;
        v1 = v4.materialShapeDrawable; // com.google.android.material.shape.MaterialShapeDrawable
        v2 = v4.fabAttached; // boolean
        v3 = 1.0f; // 0x3f800000
        if (v2 == null) goto L_0042;
        // direct: com.google.android.material.bottomappbar.BottomAppBar.isVisibleFab -> boolean
        result = com.google.android.material.bottomappbar.BottomAppBar.isVisibleFab(v4);
        v2 = result;
        if (v2 == null) goto L_0042;
        v2 = 1.0f; // 0x3f800000
        goto L_0044;
        v2 = 0;
        com.google.android.material.shape.MaterialShapeDrawable.setInterpolation(v1, v2);
        if (v0 == null) goto L_006a;
        // direct: com.google.android.material.bottomappbar.BottomAppBar.getFabTranslationY -> float
        result = com.google.android.material.bottomappbar.BottomAppBar.getFabTranslationY(v4);
        v1 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButton.setTranslationY(v0, v1);
        // direct: com.google.android.material.bottomappbar.BottomAppBar.getFabTranslationX -> float
        result = com.google.android.material.bottomappbar.BottomAppBar.getFabTranslationX(v4);
        v1 = result;
        com.google.android.material.floatingactionbutton.FloatingActionButton.setTranslationX(v0, v1);
        // direct: com.google.android.material.bottomappbar.BottomAppBar.getActionMenuView -> androidx.appcompat.widget.ActionMenuView
        result = com.google.android.material.bottomappbar.BottomAppBar.getActionMenuView(v4);
        v1 = result;
        if (v1 == null) goto L_00a2;
        androidx.appcompat.widget.ActionMenuView.setAlpha(v1, v3);
        // direct: com.google.android.material.bottomappbar.BottomAppBar.isVisibleFab -> boolean
        result = com.google.android.material.bottomappbar.BottomAppBar.isVisibleFab(v4);
        v2 = result;
        if (v2 != null) goto L_0094;
        v2 = 0;
        com.google.android.material.bottomappbar.BottomAppBar.translateActionMenuView(v4, v1, v2, v2);
        goto L_00a2;
        v2 = v4.fabAlignmentMode; // int
        v3 = v4.fabAttached; // boolean
        com.google.android.material.bottomappbar.BottomAppBar.translateActionMenuView(v4, v1, v2, v3);
        return;
    }

    private void translateActionMenuView(androidx.appcompat.widget.ActionMenuView p0, int p1, boolean p2) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v0 = 0;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v8);
        v1 = result;
        v2 = 0;
        v3 = 1;
        if (v1 != v3) goto L_0028;
        v1 = 1;
        goto L_002a;
        v1 = 0;
        v4 = 0;
        // virtual: com.google.android.material.bottomappbar.BottomAppBar.getChildCount -> int
        result = com.google.android.material.bottomappbar.BottomAppBar.getChildCount(v8);
        v5 = result;
        if (v4 >= v5) goto L_00a8;
        // virtual: com.google.android.material.bottomappbar.BottomAppBar.getChildAt -> android.view.View
        result = com.google.android.material.bottomappbar.BottomAppBar.getChildAt(v8, v4);
        v5 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v5);
        v6 = result;
        v6 = (v6 instanceof androidx.appcompat.widget.Toolbar$LayoutParams) ? 1 : 0;
        if (v6 == null) goto L_007a;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v5);
        v6 = result;
        v6 = (androidx.appcompat.widget.Toolbar$LayoutParams) v0;
        v6 = v6.gravity; // int
        v7 = 8388615;
        v6 &= v7;
        v7 = 8388611;
        if (v6 != v7) goto L_007a;
        v6 = 1;
        goto L_007c;
        v6 = 0;
        if (v6 == null) goto L_00a0;
        if (v1 == null) goto L_0090;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v5);
        v7 = result;
        goto L_0098;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v5);
        v7 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v7);
        v0 = result;
        v4 = v4 + 1;
        goto L_002c;
        if (v1 == null) goto L_00b8;
        // virtual: androidx.appcompat.widget.ActionMenuView.getRight -> int
        result = androidx.appcompat.widget.ActionMenuView.getRight(v9);
        v2 = result;
        goto L_00c0;
        // virtual: androidx.appcompat.widget.ActionMenuView.getLeft -> int
        result = androidx.appcompat.widget.ActionMenuView.getLeft(v9);
        v2 = result;
        v4 = v0 - v2;
        if (v10 != v3) goto L_00d2;
        if (v11 == null) goto L_00d2;
        v3 = (float) v4;
        goto L_00d4;
        v3 = 0;
        androidx.appcompat.widget.ActionMenuView.setTranslationX(v9, v3);
        return;
    }

    public void method_37993() {
        v1 = this;
        v0 = v1.materialShapeDrawable; // com.google.android.material.shape.MaterialShapeDrawable
        // virtual: com.google.android.material.shape.MaterialShapeDrawable.getTintList -> android.content.res.ColorStateList
        result = com.google.android.material.shape.MaterialShapeDrawable.getTintList(v0);
        v0 = result;
        return v0;
    }

    public void method_37994() {
        v1 = this;
        v0 = new com.google.android.material.bottomappbar.BottomAppBar$Behavior();
        v0 = /* new com.google.android.material.bottomappbar.BottomAppBar$Behavior(); */ com.google.android.material.bottomappbar.BottomAppBar$Behavior.<init>(v0);
        return v0;
    }

    public void method_37997() {
        v1 = this;
        v0 = v1.topEdgeTreatment; // com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment
        // virtual: com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment.getCradleVerticalOffset -> float
        result = com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment.getCradleVerticalOffset(v0);
        v0 = result;
        return v0;
    }

    public void method_37998() {
        v1 = this;
        v0 = v1.fabAlignmentMode; // int
        return v0;
    }

    public void method_37999() {
        v1 = this;
        v0 = v1.topEdgeTreatment; // com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment
        // virtual: com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment.getFabCradleMargin -> float
        result = com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment.getFabCradleMargin(v0);
        v0 = result;
        return v0;
    }

    public void method_38000() {
        v1 = this;
        v0 = v1.topEdgeTreatment; // com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment
        // virtual: com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment.getFabCradleRoundedCornerRadius -> float
        result = com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment.getFabCradleRoundedCornerRadius(v0);
        v0 = result;
        return v0;
    }

    public void method_38005() {
        v1 = this;
        v0 = v1.hideOnScroll; // boolean
        return v0;
    }

    protected void method_38017() {
        v0 = this;
        v1 = v10;
        v2 = v11;
        v3 = v12;
        v4 = v13;
        v5 = v14;
        androidx.appcompat.widget.Toolbar.onLayout(v0, v1, v2, v3, v4, v5);
        com.google.android.material.bottomappbar.BottomAppBar.cancelAnimations(v0);
        com.google.android.material.bottomappbar.BottomAppBar.setCutoutState(v0);
        return;
    }

    protected void method_38018() {
        v2 = this;
        v3 = v8;
        v0 = (v3 instanceof com.google.android.material.bottomappbar.BottomAppBar$SavedState) ? 1 : 0;
        if (v0 != null) goto L_0018;
        androidx.appcompat.widget.Toolbar.onRestoreInstanceState(v2, v3);
        return;
        v0 = v3;
        v0 = (com.google.android.material.bottomappbar.BottomAppBar$SavedState) v0;
        // virtual: com.google.android.material.bottomappbar.BottomAppBar$SavedState.getSuperState -> android.os.Parcelable
        result = com.google.android.material.bottomappbar.BottomAppBar$SavedState.getSuperState(v0);
        v1 = result;
        androidx.appcompat.widget.Toolbar.onRestoreInstanceState(v2, v1);
        v1 = v0.fabAlignmentMode; // int
        v2.fabAlignmentMode = v1; // int
        v1 = v0.fabAttached; // boolean
        v2.fabAttached = v1; // boolean
        return;
    }

    protected void method_38019() {
        v3 = this;
        // super: androidx.appcompat.widget.Toolbar.onSaveInstanceState -> android.os.Parcelable
        result = androidx.appcompat.widget.Toolbar.onSaveInstanceState(v3);
        v0 = result;
        v1 = new com.google.android.material.bottomappbar.BottomAppBar$SavedState();
        v1 = /* new com.google.android.material.bottomappbar.BottomAppBar$SavedState(v0); */ com.google.android.material.bottomappbar.BottomAppBar$SavedState.<init>(v1, v0);
        v2 = v3.fabAlignmentMode; // int
        v1.fabAlignmentMode = v2; // int
        v2 = v3.fabAttached; // boolean
        v1.fabAttached = v2; // boolean
        return v1;
    }

    public void method_38021() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.bottomappbar.BottomAppBar.getMenu -> android.view.Menu
        result = com.google.android.material.bottomappbar.BottomAppBar.getMenu(v1);
        v0 = result;
        android.view.Menu.clear(v0);
        com.google.android.material.bottomappbar.BottomAppBar.inflateMenu(v1, v2);
        return;
    }

    public void method_38022() {
        v1 = this;
        v2 = v7;
        v0 = v1.materialShapeDrawable; // com.google.android.material.shape.MaterialShapeDrawable
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v2);
        return;
    }

    public void method_38023() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.bottomappbar.BottomAppBar.getCradleVerticalOffset -> float
        result = com.google.android.material.bottomappbar.BottomAppBar.getCradleVerticalOffset(v1);
        v0 = result;
        v0 = cmpl-float(v2, v0);
        if (v0 == null) goto L_002c;
        v0 = v1.topEdgeTreatment; // com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment
        com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment.setCradleVerticalOffset(v0, v2);
        v0 = v1.materialShapeDrawable; // com.google.android.material.shape.MaterialShapeDrawable
        com.google.android.material.shape.MaterialShapeDrawable.invalidateSelf(v0);
        return;
    }

    public void method_38025() {
        v1 = this;
        v2 = v7;
        com.google.android.material.bottomappbar.BottomAppBar.maybeAnimateModeChange(v1, v2);
        v0 = v1.fabAttached; // boolean
        com.google.android.material.bottomappbar.BottomAppBar.maybeAnimateMenuView(v1, v2, v0);
        v1.fabAlignmentMode = v2; // int
        return;
    }

    public void method_38026() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.bottomappbar.BottomAppBar.getFabCradleMargin -> float
        result = com.google.android.material.bottomappbar.BottomAppBar.getFabCradleMargin(v1);
        v0 = result;
        v0 = cmpl-float(v2, v0);
        if (v0 == null) goto L_002c;
        v0 = v1.topEdgeTreatment; // com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment
        com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment.setFabCradleMargin(v0, v2);
        v0 = v1.materialShapeDrawable; // com.google.android.material.shape.MaterialShapeDrawable
        com.google.android.material.shape.MaterialShapeDrawable.invalidateSelf(v0);
        return;
    }

    public void method_38027() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.bottomappbar.BottomAppBar.getFabCradleRoundedCornerRadius -> float
        result = com.google.android.material.bottomappbar.BottomAppBar.getFabCradleRoundedCornerRadius(v1);
        v0 = result;
        v0 = cmpl-float(v2, v0);
        if (v0 == null) goto L_002c;
        v0 = v1.topEdgeTreatment; // com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment
        com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment.setFabCradleRoundedCornerRadius(v0, v2);
        v0 = v1.materialShapeDrawable; // com.google.android.material.shape.MaterialShapeDrawable
        com.google.android.material.shape.MaterialShapeDrawable.invalidateSelf(v0);
        return;
    }

     void method_38028() {
        v2 = this;
        v3 = v8;
        v0 = (float) v3;
        v1 = v2.topEdgeTreatment; // com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment
        // virtual: com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment.getFabDiameter -> float
        result = com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment.getFabDiameter(v1);
        v1 = result;
        v0 = cmpl-float(v0, v1);
        if (v0 == null) goto L_0034;
        v0 = v2.topEdgeTreatment; // com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment
        v1 = (float) v3;
        com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment.setFabDiameter(v0, v1);
        v0 = v2.materialShapeDrawable; // com.google.android.material.shape.MaterialShapeDrawable
        com.google.android.material.shape.MaterialShapeDrawable.invalidateSelf(v0);
        return;
    }

    public void method_38029() {
        v0 = this;
        v1 = v6;
        v0.hideOnScroll = v1; // boolean
        return;
    }

    public void method_38030() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_38031() {
        v0 = this;
        v1 = v6;
        return;
    }

}
