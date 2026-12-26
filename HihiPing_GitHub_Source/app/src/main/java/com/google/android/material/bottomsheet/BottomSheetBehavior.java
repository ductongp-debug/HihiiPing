package com.google.android.material.bottomsheet;

// Decompiled from: Lcom/google/android/material/bottomsheet/BottomSheetBehavior;
public class BottomSheetBehavior extends androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior {

    // --- Static Fields ---
    private static final float HIDE_FRICTION;
    private static final float HIDE_THRESHOLD;
    public static final int PEEK_HEIGHT_AUTO;
    public static final int STATE_COLLAPSED;
    public static final int STATE_DRAGGING;
    public static final int STATE_EXPANDED;
    public static final int STATE_HALF_EXPANDED;
    public static final int STATE_HIDDEN;
    public static final int STATE_SETTLING;

    // --- Instance Fields ---
     int activePointerId;
    private com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback callback;
     int collapsedOffset;
    private final androidx.customview.widget.ViewDragHelper$Callback dragCallback;
    private boolean fitToContents;
     int fitToContentsOffset;
     int halfExpandedOffset;
     boolean hideable;
    private boolean ignoreEvents;
    private java.util.Map importantForAccessibilityMap;
    private int initialY;
    private int lastNestedScrollDy;
    private int lastPeekHeight;
    private float maximumVelocity;
    private boolean nestedScrolled;
     java.lang.ref.WeakReference nestedScrollingChildRef;
     int parentHeight;
    private int peekHeight;
    private boolean peekHeightAuto;
    private int peekHeightMin;
    private boolean skipCollapsed;
     int state;
     boolean touchingScrollingChild;
    private android.view.VelocityTracker velocityTracker;
     androidx.customview.widget.ViewDragHelper viewDragHelper;
     java.lang.ref.WeakReference viewRef;

    public void BottomSheetBehavior() {
        v1 = this;
        v1 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior(); */ androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.<init>(v1);
        v0 = 1;
        v1.fitToContents = v0; // boolean
        v0 = 4;
        v1.state = v0; // int
        v0 = new com.google.android.material.bottomsheet.BottomSheetBehavior$2();
        v0 = /* new com.google.android.material.bottomsheet.BottomSheetBehavior$2(v1); */ com.google.android.material.bottomsheet.BottomSheetBehavior$2.<init>(v0, v1);
        v1.dragCallback = v0; // androidx.customview.widget.ViewDragHelper$Callback
        return;
    }

    public void BottomSheetBehavior(android.content.Context p0, android.util.AttributeSet p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v5 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior(v6, v7); */ androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.<init>(v5, v6, v7);
        v0 = 1;
        v5.fitToContents = v0; // boolean
        v1 = 4;
        v5.state = v1; // int
        v1 = new com.google.android.material.bottomsheet.BottomSheetBehavior$2();
        v1 = /* new com.google.android.material.bottomsheet.BottomSheetBehavior$2(v5); */ com.google.android.material.bottomsheet.BottomSheetBehavior$2.<init>(v1, v5);
        v5.dragCallback = v1; // androidx.customview.widget.ViewDragHelper$Callback
        v1 = com.google.android.material.R$styleable.BottomSheetBehavior_Layout; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v6, v7, v1);
        v1 = result;
        v2 = com.google.android.material.R$styleable.BottomSheetBehavior_Layout_behavior_peekHeight; // static int
        // virtual: android.content.res.TypedArray.peekValue -> android.util.TypedValue
        result = android.content.res.TypedArray.peekValue(v1, v2);
        v2 = result;
        v3 = -1;
        if (v2 == null) goto L_0060;
        v4 = v2.data; // int
        if (v4 != v3) goto L_0060;
        v3 = v2.data; // int
        com.google.android.material.bottomsheet.BottomSheetBehavior.setPeekHeight(v5, v3);
        goto L_0072;
        v4 = com.google.android.material.R$styleable.BottomSheetBehavior_Layout_behavior_peekHeight; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v1, v4, v3);
        v3 = result;
        com.google.android.material.bottomsheet.BottomSheetBehavior.setPeekHeight(v5, v3);
        v3 = com.google.android.material.R$styleable.BottomSheetBehavior_Layout_behavior_hideable; // static int
        v4 = 0;
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v1, v3, v4);
        v3 = result;
        com.google.android.material.bottomsheet.BottomSheetBehavior.setHideable(v5, v3);
        v3 = com.google.android.material.R$styleable.BottomSheetBehavior_Layout_behavior_fitToContents; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v1, v3, v0);
        v0 = result;
        com.google.android.material.bottomsheet.BottomSheetBehavior.setFitToContents(v5, v0);
        v0 = com.google.android.material.R$styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v1, v0, v4);
        v0 = result;
        com.google.android.material.bottomsheet.BottomSheetBehavior.setSkipCollapsed(v5, v0);
        android.content.res.TypedArray.recycle(v1);
        // static: android.view.ViewConfiguration.get -> android.view.ViewConfiguration
        result = android.view.ViewConfiguration.get(v6);
        v0 = result;
        // virtual: android.view.ViewConfiguration.getScaledMaximumFlingVelocity -> int
        result = android.view.ViewConfiguration.getScaledMaximumFlingVelocity(v0);
        v3 = result;
        v3 = (float) v3;
        v5.maximumVelocity = v3; // float
        return;
    }

    static boolean access$000(com.google.android.material.bottomsheet.BottomSheetBehavior p0) {
        v1 = p0;
        v0 = v1.fitToContents; // boolean
        return v0;
    }

    static int access$100(com.google.android.material.bottomsheet.BottomSheetBehavior p0) {
        v1 = p0;
        // direct: com.google.android.material.bottomsheet.BottomSheetBehavior.getExpandedOffset -> int
        result = com.google.android.material.bottomsheet.BottomSheetBehavior.getExpandedOffset(v1);
        v0 = result;
        return v0;
    }

    private void calculateCollapsedOffset() {
        v2 = this;
        v0 = v2.fitToContents; // boolean
        if (v0 == null) goto L_002a;
        v0 = v2.parentHeight; // int
        v1 = v2.lastPeekHeight; // int
        v0 -= v1;
        v1 = v2.fitToContentsOffset; // int
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v1);
        v0 = result;
        v2.collapsedOffset = v0; // int
        goto L_0038;
        v0 = v2.parentHeight; // int
        v1 = v2.lastPeekHeight; // int
        v0 -= v1;
        v2.collapsedOffset = v0; // int
        return;
    }

    public static com.google.android.material.bottomsheet.BottomSheetBehavior from(android.view.View p0) {
        v4 = p0;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        v1 = (v0 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) ? 1 : 0;
        if (v1 == null) goto L_0044;
        v1 = v0;
        v1 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v1);
        v1 = result;
        v2 = (v1 instanceof com.google.android.material.bottomsheet.BottomSheetBehavior) ? 1 : 0;
        if (v2 == null) goto L_0032;
        v2 = v1;
        v2 = (com.google.android.material.bottomsheet.BottomSheetBehavior) v0;
        return v2;
        v2 = new java.lang.IllegalArgumentException();
        v3 = "The view is not associated with BottomSheetBehavior";
        v2 = /* new java.lang.IllegalArgumentException(v3); */ java.lang.IllegalArgumentException.<init>(v2, v3);
        throw v2;
        v1 = new java.lang.IllegalArgumentException();
        v2 = "The view is not a child of CoordinatorLayout";
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
    }

    private int getExpandedOffset() {
        v1 = this;
        v0 = v1.fitToContents; // boolean
        if (v0 == null) goto L_0014;
        v0 = v1.fitToContentsOffset; // int
        goto L_0016;
        v0 = 0;
        return v0;
    }

    private float getYVelocity() {
        v3 = this;
        v0 = v3.velocityTracker; // android.view.VelocityTracker
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        v1 = 1000;
        v2 = v3.maximumVelocity; // float
        android.view.VelocityTracker.computeCurrentVelocity(v0, v1, v2);
        v0 = v3.velocityTracker; // android.view.VelocityTracker
        v1 = v3.activePointerId; // int
        // virtual: android.view.VelocityTracker.getYVelocity -> float
        result = android.view.VelocityTracker.getYVelocity(v0, v1);
        v0 = result;
        return v0;
    }

    private void reset() {
        v1 = this;
        v0 = -1;
        v1.activePointerId = v0; // int
        v0 = v1.velocityTracker; // android.view.VelocityTracker
        if (v0 == null) goto L_001e;
        android.view.VelocityTracker.recycle(v0);
        v0 = 0;
        v1.velocityTracker = v0; // android.view.VelocityTracker
        return;
    }

    private void updateImportantForAccessibility(boolean p0) {
        v8 = this;
        v9 = p0;
        v0 = v8.viewRef; // java.lang.ref.WeakReference
        if (v0 != null) goto L_0012;
        return;
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v0 = result;
        v1 = (v0 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout) ? 1 : 0;
        if (v1 != null) goto L_0030;
        return;
        v1 = v0;
        v1 = (androidx.coordinatorlayout.widget.CoordinatorLayout) v0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount(v1);
        v2 = result;
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        v4 = 16;
        if (v3 < v4) goto L_006a;
        if (v9 == null) goto L_006a;
        v3 = v8.importantForAccessibilityMap; // java.util.Map
        if (v3 != null) goto L_0068;
        v3 = new java.util.HashMap();
        v3 = /* new java.util.HashMap(v2); */ java.util.HashMap.<init>(v3, v2);
        v8.importantForAccessibilityMap = v3; // java.util.Map
        goto L_006a;
        return;
        v3 = 0;
        if (v3 >= v2) goto L_00f8;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt -> android.view.View
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt(v1, v3);
        v5 = result;
        v6 = v8.viewRef; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v6);
        v6 = result;
        if (v5 != v6) goto L_008c;
        goto L_00f0;
        if (v9 != null) goto L_00c6;
        v6 = v8.importantForAccessibilityMap; // java.util.Map
        if (v6 == null) goto L_00f0;
        // interface: java.util.Map.containsKey -> boolean
        result = java.util.Map.containsKey(v6, v5);
        v6 = result;
        if (v6 == null) goto L_00f0;
        v6 = v8.importantForAccessibilityMap; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v6, v5);
        v6 = result;
        v6 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v6);
        v6 = result;
        androidx.core.view.ViewCompat.setImportantForAccessibility(v5, v6);
        goto L_00f0;
        v6 = android.os.Build$VERSION.SDK_INT; // static int
        if (v6 < v4) goto L_00e8;
        v6 = v8.importantForAccessibilityMap; // java.util.Map
        // virtual: android.view.View.getImportantForAccessibility -> int
        result = android.view.View.getImportantForAccessibility(v5);
        v7 = result;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v7);
        v7 = result;
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v6, v5, v7);
        v6 = 4;
        androidx.core.view.ViewCompat.setImportantForAccessibility(v5, v6);
        v3 = v3 + 1;
        goto L_006c;
        if (v9 != null) goto L_0102;
        v3 = 0;
        v8.importantForAccessibilityMap = v3; // java.util.Map
        return;
    }

     void method_38506() {
        v5 = this;
        v6 = v11;
        v0 = v5.viewRef; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        if (v0 == null) goto L_0060;
        v1 = v5.callback; // com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback
        if (v1 == null) goto L_0060;
        v2 = v5.collapsedOffset; // int
        if (v6 <= v2) goto L_0046;
        v3 = v2 - v6;
        v3 = (float) v3;
        v4 = v5.parentHeight; // int
        v4 -= v2;
        v2 = (float) v4;
        v3 /= v2;
        com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback.onSlide(v1, v0, v3);
        goto L_0060;
        v3 = v2 - v6;
        v3 = (float) v3;
        // direct: com.google.android.material.bottomsheet.BottomSheetBehavior.getExpandedOffset -> int
        result = com.google.android.material.bottomsheet.BottomSheetBehavior.getExpandedOffset(v5);
        v4 = result;
        v2 -= v4;
        v2 = (float) v2;
        v3 /= v2;
        com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback.onSlide(v1, v0, v3);
        return;
    }

     void method_38507() {
        v4 = this;
        v5 = v10;
        // static: androidx.core.view.ViewCompat.isNestedScrollingEnabled -> boolean
        result = androidx.core.view.ViewCompat.isNestedScrollingEnabled(v5);
        v0 = result;
        if (v0 == null) goto L_0016;
        return v5;
        v0 = (v5 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v0 == null) goto L_0050;
        v0 = v5;
        v0 = (android.view.ViewGroup) v0;
        v1 = 0;
        // virtual: android.view.ViewGroup.getChildCount -> int
        result = android.view.ViewGroup.getChildCount(v0);
        v2 = result;
        if (v1 >= v2) goto L_0050;
        // virtual: android.view.ViewGroup.getChildAt -> android.view.View
        result = android.view.ViewGroup.getChildAt(v0, v1);
        v3 = result;
        // virtual: com.google.android.material.bottomsheet.BottomSheetBehavior.findScrollingChild -> android.view.View
        result = com.google.android.material.bottomsheet.BottomSheetBehavior.findScrollingChild(v4, v3);
        v3 = result;
        if (v3 == null) goto L_0048;
        return v3;
        v1 = v1 + 1;
        goto L_002e;
        v0 = 0;
        return v0;
    }

    public final void method_38510() {
        v1 = this;
        v0 = v1.peekHeightAuto; // boolean
        if (v0 == null) goto L_0012;
        v0 = -1;
        goto L_0016;
        v0 = v1.peekHeight; // int
        return v0;
    }

     void method_38511() {
        v1 = this;
        v0 = v1.peekHeightMin; // int
        return v0;
    }

    public void method_38512() {
        v1 = this;
        v0 = v1.skipCollapsed; // boolean
        return v0;
    }

    public final void method_38513() {
        v1 = this;
        v0 = v1.state; // int
        return v0;
    }

    public void method_38515() {
        v1 = this;
        v0 = v1.fitToContents; // boolean
        return v0;
    }

    public void method_38516() {
        v1 = this;
        v0 = v1.hideable; // boolean
        return v0;
    }

    public void method_38517() {
        v8 = this;
        v9 = v16;
        v10 = v17;
        v11 = v18;
        // virtual: android.view.View.isShown -> boolean
        result = android.view.View.isShown(v10);
        v0 = result;
        v1 = 0;
        v2 = 1;
        if (v0 != null) goto L_0026;
        v8.ignoreEvents = v2; // boolean
        return v1;
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v11);
        v0 = result;
        if (v0 != null) goto L_0038;
        com.google.android.material.bottomsheet.BottomSheetBehavior.reset(v8);
        v3 = v8.velocityTracker; // android.view.VelocityTracker
        if (v3 != null) goto L_004c;
        // static: android.view.VelocityTracker.obtain -> android.view.VelocityTracker
        result = android.view.VelocityTracker.obtain();
        v3 = result;
        v8.velocityTracker = v3; // android.view.VelocityTracker
        v3 = v8.velocityTracker; // android.view.VelocityTracker
        android.view.VelocityTracker.addMovement(v3, v11);
        v3 = 0;
        v4 = -1;
        switch (v0) { /* packed/sparse-switch */ }
        goto L_00fe;
        v8.touchingScrollingChild = v1; // boolean
        v8.activePointerId = v4; // int
        v4 = v8.ignoreEvents; // boolean
        if (v4 == null) goto L_00fe;
        v8.ignoreEvents = v1; // boolean
        return v1;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v11);
        v5 = result;
        v5 = (int) v5;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v11);
        v6 = result;
        v6 = (int) v6;
        v8.initialY = v6; // int
        v6 = v8.nestedScrollingChildRef; // java.lang.ref.WeakReference
        if (v6 == null) goto L_00aa;
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v6);
        v6 = result;
        v6 = (android.view.View) v0;
        goto L_00ac;
        v6 = v3;
        if (v6 == null) goto L_00d8;
        v7 = v8.initialY; // int
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.isPointInChildBounds -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.isPointInChildBounds(v9, v6, v5, v7);
        v7 = result;
        if (v7 == null) goto L_00d8;
        // virtual: android.view.MotionEvent.getActionIndex -> int
        result = android.view.MotionEvent.getActionIndex(v11);
        v7 = result;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v11, v7);
        v7 = result;
        v8.activePointerId = v7; // int
        v8.touchingScrollingChild = v2; // boolean
        v7 = v8.activePointerId; // int
        if (v7 != v4) goto L_00f6;
        v4 = v8.initialY; // int
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.isPointInChildBounds -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.isPointInChildBounds(v9, v10, v5, v4);
        v4 = result;
        if (v4 != null) goto L_00f6;
        v4 = 1;
        goto L_00f8;
        v4 = 0;
        v8.ignoreEvents = v4; // boolean
        v4 = v8.ignoreEvents; // boolean
        if (v4 != null) goto L_011c;
        v4 = v8.viewDragHelper; // androidx.customview.widget.ViewDragHelper
        if (v4 == null) goto L_011c;
        // virtual: androidx.customview.widget.ViewDragHelper.shouldInterceptTouchEvent -> boolean
        result = androidx.customview.widget.ViewDragHelper.shouldInterceptTouchEvent(v4, v11);
        v4 = result;
        if (v4 == null) goto L_011c;
        return v2;
        v4 = v8.nestedScrollingChildRef; // java.lang.ref.WeakReference
        if (v4 == null) goto L_0130;
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v4);
        v3 = result;
        v3 = (android.view.View) v0;
        v4 = 2;
        if (v0 != v4) goto L_01a6;
        if (v3 == null) goto L_01a6;
        v4 = v8.ignoreEvents; // boolean
        if (v4 != null) goto L_01a6;
        v4 = v8.state; // int
        if (v4 == v2) goto L_01a6;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v11);
        v4 = result;
        v4 = (int) v4;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v11);
        v5 = result;
        v5 = (int) v5;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.isPointInChildBounds -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.isPointInChildBounds(v9, v3, v4, v5);
        v4 = result;
        if (v4 != null) goto L_01a6;
        v4 = v8.viewDragHelper; // androidx.customview.widget.ViewDragHelper
        if (v4 == null) goto L_01a6;
        v4 = v8.initialY; // int
        v4 = (float) v4;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v11);
        v5 = result;
        v4 -= v5;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v4);
        v4 = result;
        v5 = v8.viewDragHelper; // androidx.customview.widget.ViewDragHelper
        // virtual: androidx.customview.widget.ViewDragHelper.getTouchSlop -> int
        result = androidx.customview.widget.ViewDragHelper.getTouchSlop(v5);
        v5 = result;
        v5 = (float) v5;
        v4 = cmpl-float(v4, v5);
        if (v4 <= 0) goto L_01a6;
        v1 = 1;
        goto L_01a8;
        return v1;
        v0 = v0;
        return v0;
        v0 = v0;
        v0 = v5;
    }

    public void method_38518() {
        v5 = this;
        v6 = v13;
        v7 = v14;
        v8 = v15;
        // static: androidx.core.view.ViewCompat.getFitsSystemWindows -> boolean
        result = androidx.core.view.ViewCompat.getFitsSystemWindows(v6);
        v0 = result;
        v1 = 1;
        if (v0 == null) goto L_0030;
        // static: androidx.core.view.ViewCompat.getFitsSystemWindows -> boolean
        result = androidx.core.view.ViewCompat.getFitsSystemWindows(v7);
        v0 = result;
        if (v0 != null) goto L_0030;
        android.view.View.setFitsSystemWindows(v7, v1);
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v7);
        v0 = result;
        androidx.coordinatorlayout.widget.CoordinatorLayout.onLayoutChild(v6, v7, v8);
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getHeight -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getHeight(v6);
        v2 = result;
        v5.parentHeight = v2; // int
        v2 = v5.peekHeightAuto; // boolean
        if (v2 == null) goto L_009e;
        v2 = v5.peekHeightMin; // int
        if (v2 != null) goto L_0074;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getResources -> android.content.res.Resources
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getResources(v6);
        v2 = result;
        v3 = com.google.android.material.R$dimen.design_bottom_sheet_peek_height_min; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v2, v3);
        v2 = result;
        v5.peekHeightMin = v2; // int
        v2 = v5.peekHeightMin; // int
        v3 = v5.parentHeight; // int
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getWidth -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getWidth(v6);
        v4 = result;
        v4 = v4 * 9;
        v4 = v4 / 16;
        v3 -= v4;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v3);
        v2 = result;
        v5.lastPeekHeight = v2; // int
        goto L_00a6;
        v2 = v5.peekHeight; // int
        v5.lastPeekHeight = v2; // int
        v2 = 0;
        v3 = v5.parentHeight; // int
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v7);
        v4 = result;
        v3 -= v4;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v3);
        v2 = result;
        v5.fitToContentsOffset = v2; // int
        v2 = v5.parentHeight; // int
        v3 = 2;
        v2 /= v3;
        v5.halfExpandedOffset = v2; // int
        com.google.android.material.bottomsheet.BottomSheetBehavior.calculateCollapsedOffset(v5);
        v2 = v5.state; // int
        v4 = 3;
        if (v2 != v4) goto L_00f0;
        // direct: com.google.android.material.bottomsheet.BottomSheetBehavior.getExpandedOffset -> int
        result = com.google.android.material.bottomsheet.BottomSheetBehavior.getExpandedOffset(v5);
        v2 = result;
        androidx.core.view.ViewCompat.offsetTopAndBottom(v7, v2);
        goto L_014e;
        v4 = 6;
        if (v2 != v4) goto L_0104;
        v2 = v5.halfExpandedOffset; // int
        androidx.core.view.ViewCompat.offsetTopAndBottom(v7, v2);
        goto L_014e;
        v4 = v5.hideable; // boolean
        if (v4 == null) goto L_0120;
        v4 = 5;
        if (v2 != v4) goto L_0120;
        v2 = v5.parentHeight; // int
        androidx.core.view.ViewCompat.offsetTopAndBottom(v7, v2);
        goto L_014e;
        v4 = 4;
        if (v2 != v4) goto L_0134;
        v2 = v5.collapsedOffset; // int
        androidx.core.view.ViewCompat.offsetTopAndBottom(v7, v2);
        goto L_014e;
        if (v2 == v1) goto L_013c;
        if (v2 != v3) goto L_014e;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v7);
        v2 = result;
        v2 = v0 - v2;
        androidx.core.view.ViewCompat.offsetTopAndBottom(v7, v2);
        v2 = v5.viewDragHelper; // androidx.customview.widget.ViewDragHelper
        if (v2 != null) goto L_0166;
        v2 = v5.dragCallback; // androidx.customview.widget.ViewDragHelper$Callback
        // static: androidx.customview.widget.ViewDragHelper.create -> androidx.customview.widget.ViewDragHelper
        result = androidx.customview.widget.ViewDragHelper.create(v6, v2);
        v2 = result;
        v5.viewDragHelper = v2; // androidx.customview.widget.ViewDragHelper
        v2 = new java.lang.ref.WeakReference();
        v2 = /* new java.lang.ref.WeakReference(v7); */ java.lang.ref.WeakReference.<init>(v2, v7);
        v5.viewRef = v2; // java.lang.ref.WeakReference
        v2 = new java.lang.ref.WeakReference();
        // virtual: com.google.android.material.bottomsheet.BottomSheetBehavior.findScrollingChild -> android.view.View
        result = com.google.android.material.bottomsheet.BottomSheetBehavior.findScrollingChild(v5, v7);
        v3 = result;
        v2 = /* new java.lang.ref.WeakReference(v3); */ java.lang.ref.WeakReference.<init>(v2, v3);
        v5.nestedScrollingChildRef = v2; // java.lang.ref.WeakReference
        return v1;
    }

    public void method_38519() {
        v2 = this;
        v3 = v12;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v7 = v16;
        v0 = v2.nestedScrollingChildRef; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        if (v5 != v0) goto L_0044;
        v0 = v2.state; // int
        v1 = 3;
        if (v0 != v1) goto L_003e;
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onNestedPreFling(v2, v3, v4, v5, v6, v7); // boolean
        v0 = result;
        if (v0 == null) goto L_0044;
        v0 = 1;
        goto L_0046;
        v0 = 0;
        return v0;
    }

    public void method_38520() {
        v6 = this;
        v7 = v18;
        v8 = v19;
        v9 = v20;
        v10 = v21;
        v11 = v22;
        v12 = v23;
        v13 = v24;
        v0 = 1;
        if (v13 != v0) goto L_0028;
        return;
        v1 = v6.nestedScrollingChildRef; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v1);
        v1 = result;
        v1 = (android.view.View) v0;
        if (v9 == v1) goto L_003e;
        return;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v8);
        v2 = result;
        v3 = v2 - v11;
        if (v11 <= 0) goto L_0098;
        // direct: com.google.android.material.bottomsheet.BottomSheetBehavior.getExpandedOffset -> int
        result = com.google.android.material.bottomsheet.BottomSheetBehavior.getExpandedOffset(v6);
        v4 = result;
        if (v3 >= v4) goto L_0082;
        // direct: com.google.android.material.bottomsheet.BottomSheetBehavior.getExpandedOffset -> int
        result = com.google.android.material.bottomsheet.BottomSheetBehavior.getExpandedOffset(v6);
        v4 = result;
        v4 = v2 - v4;
        v0[v12] = v4;
        v4 = v0[v12];
        v4 = -v4;
        androidx.core.view.ViewCompat.offsetTopAndBottom(v8, v4);
        v4 = 3;
        com.google.android.material.bottomsheet.BottomSheetBehavior.setStateInternal(v6, v4);
        goto L_00f0;
        v0[v12] = v11;
        v4 = -v11;
        androidx.core.view.ViewCompat.offsetTopAndBottom(v8, v4);
        com.google.android.material.bottomsheet.BottomSheetBehavior.setStateInternal(v6, v0);
        goto L_00f0;
        if (v11 >= 0) goto L_00f0;
        v4 = -1;
        // virtual: android.view.View.canScrollVertically -> boolean
        result = android.view.View.canScrollVertically(v9, v4);
        v4 = result;
        if (v4 != null) goto L_00f0;
        v4 = v6.collapsedOffset; // int
        if (v3 <= v4) goto L_00de;
        v5 = v6.hideable; // boolean
        if (v5 == null) goto L_00be;
        goto L_00de;
        v4 = v2 - v4;
        v0[v12] = v4;
        v4 = v0[v12];
        v4 = -v4;
        androidx.core.view.ViewCompat.offsetTopAndBottom(v8, v4);
        v4 = 4;
        com.google.android.material.bottomsheet.BottomSheetBehavior.setStateInternal(v6, v4);
        goto L_00f0;
        v0[v12] = v11;
        v4 = -v11;
        androidx.core.view.ViewCompat.offsetTopAndBottom(v8, v4);
        com.google.android.material.bottomsheet.BottomSheetBehavior.setStateInternal(v6, v0);
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v8);
        v4 = result;
        com.google.android.material.bottomsheet.BottomSheetBehavior.dispatchOnSlide(v6, v4);
        v6.lastNestedScrollDy = v11; // int
        v6.nestedScrolled = v0; // boolean
        return;
    }

    public void method_38521() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v0 = v6;
        v0 = (com.google.android.material.bottomsheet.BottomSheetBehavior$SavedState) v0;
        // virtual: com.google.android.material.bottomsheet.BottomSheetBehavior$SavedState.getSuperState -> android.os.Parcelable
        result = com.google.android.material.bottomsheet.BottomSheetBehavior$SavedState.getSuperState(v0);
        v1 = result;
        androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onRestoreInstanceState(v3, v4, v5, v1);
        v1 = v0.state; // int
        v2 = 1;
        if (v1 == v2) goto L_0048;
        v1 = v0.state; // int
        v2 = 2;
        if (v1 != v2) goto L_003c;
        goto L_0048;
        v1 = v0.state; // int
        v3.state = v1; // int
        goto L_004e;
        v1 = 4;
        v3.state = v1; // int
        return;
    }

    public void method_38522() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = new com.google.android.material.bottomsheet.BottomSheetBehavior$SavedState();
        // super: androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onSaveInstanceState -> android.os.Parcelable
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onSaveInstanceState(v3, v4, v5);
        v1 = result;
        v2 = v3.state; // int
        v0 = /* new com.google.android.material.bottomsheet.BottomSheetBehavior$SavedState(v1, v2); */ com.google.android.material.bottomsheet.BottomSheetBehavior$SavedState.<init>(v0, v1, v2);
        return v0;
    }

    public void method_38523() {
        v2 = this;
        v3 = v13;
        v4 = v14;
        v5 = v15;
        v6 = v16;
        v7 = v17;
        v8 = v18;
        v0 = 0;
        v2.lastNestedScrollDy = v0; // int
        v2.nestedScrolled = v0; // boolean
        v1 = v7 & 2;
        if (v1 == null) goto L_0030;
        v0 = 1;
        return v0;
    }

    public void method_38524() {
        v4 = this;
        v5 = v13;
        v6 = v14;
        v7 = v15;
        v8 = v16;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v6);
        v0 = result;
        // direct: com.google.android.material.bottomsheet.BottomSheetBehavior.getExpandedOffset -> int
        result = com.google.android.material.bottomsheet.BottomSheetBehavior.getExpandedOffset(v4);
        v1 = result;
        if (v0 != v1) goto L_0032;
        v0 = 3;
        com.google.android.material.bottomsheet.BottomSheetBehavior.setStateInternal(v4, v0);
        return;
        v0 = v4.nestedScrollingChildRef; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        if (v7 != v0) goto L_019c;
        v0 = v4.nestedScrolled; // boolean
        if (v0 != null) goto L_004e;
        goto L_019c;
        v0 = v4.lastNestedScrollDy; // int
        if (v0 <= 0) goto L_0064;
        // direct: com.google.android.material.bottomsheet.BottomSheetBehavior.getExpandedOffset -> int
        result = com.google.android.material.bottomsheet.BottomSheetBehavior.getExpandedOffset(v4);
        v0 = result;
        v1 = 3;
        goto L_015a;
        v0 = v4.hideable; // boolean
        if (v0 == null) goto L_008a;
        // direct: com.google.android.material.bottomsheet.BottomSheetBehavior.getYVelocity -> float
        result = com.google.android.material.bottomsheet.BottomSheetBehavior.getYVelocity(v4);
        v0 = result;
        // virtual: com.google.android.material.bottomsheet.BottomSheetBehavior.shouldHide -> boolean
        result = com.google.android.material.bottomsheet.BottomSheetBehavior.shouldHide(v4, v6, v0);
        v0 = result;
        if (v0 == null) goto L_008a;
        v0 = v4.parentHeight; // int
        v1 = 5;
        goto L_015a;
        v0 = v4.lastNestedScrollDy; // int
        if (v0 != null) goto L_0154;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v6);
        v0 = result;
        v1 = v4.fitToContents; // boolean
        if (v1 == null) goto L_00e2;
        v1 = v4.fitToContentsOffset; // int
        v1 = v0 - v1;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v1);
        v1 = result;
        v2 = v4.collapsedOffset; // int
        v2 = v0 - v2;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v2);
        v2 = result;
        if (v1 >= v2) goto L_00d4;
        v1 = v4.fitToContentsOffset; // int
        v2 = 3;
        v0 = v1;
        v1 = v2;
        goto L_0150;
        v1 = v4.collapsedOffset; // int
        v2 = 4;
        v0 = v1;
        v1 = v2;
        goto L_0150;
        v1 = v4.halfExpandedOffset; // int
        if (v0 >= v1) goto L_0118;
        v1 = v4.collapsedOffset; // int
        v1 = v0 - v1;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v1);
        v1 = result;
        if (v0 >= v1) goto L_010a;
        v1 = 0;
        v2 = 3;
        v0 = v1;
        v1 = v2;
        goto L_0150;
        v1 = v4.halfExpandedOffset; // int
        v2 = 6;
        v0 = v1;
        v1 = v2;
        goto L_0150;
        v1 = v0 - v1;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v1);
        v1 = result;
        v2 = v4.collapsedOffset; // int
        v2 = v0 - v2;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v2);
        v2 = result;
        if (v1 >= v2) goto L_0146;
        v1 = v4.halfExpandedOffset; // int
        v2 = 6;
        v0 = v1;
        v1 = v2;
        goto L_0150;
        v1 = v4.collapsedOffset; // int
        v2 = 4;
        v0 = v1;
        v1 = v2;
        goto L_015a;
        v0 = v4.collapsedOffset; // int
        v1 = 4;
        v2 = v4.viewDragHelper; // androidx.customview.widget.ViewDragHelper
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v6);
        v3 = result;
        // virtual: androidx.customview.widget.ViewDragHelper.smoothSlideViewTo -> boolean
        result = androidx.customview.widget.ViewDragHelper.smoothSlideViewTo(v2, v6, v3, v0);
        v2 = result;
        if (v2 == null) goto L_018e;
        v2 = 2;
        com.google.android.material.bottomsheet.BottomSheetBehavior.setStateInternal(v4, v2);
        v2 = new com.google.android.material.bottomsheet.BottomSheetBehavior$SettleRunnable();
        v2 = /* new com.google.android.material.bottomsheet.BottomSheetBehavior$SettleRunnable(v4, v6, v1); */ com.google.android.material.bottomsheet.BottomSheetBehavior$SettleRunnable.<init>(v2, v4, v6, v1);
        androidx.core.view.ViewCompat.postOnAnimation(v6, v2);
        goto L_0194;
        com.google.android.material.bottomsheet.BottomSheetBehavior.setStateInternal(v4, v1);
        v2 = 0;
        v4.nestedScrolled = v2; // boolean
        return;
        return;
    }

    public void method_38525() {
        v4 = this;
        v5 = v12;
        v6 = v13;
        v7 = v14;
        // virtual: android.view.View.isShown -> boolean
        result = android.view.View.isShown(v6);
        v0 = result;
        if (v0 != null) goto L_0020;
        v0 = 0;
        return v0;
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v7);
        v0 = result;
        v1 = v4.state; // int
        v2 = 1;
        if (v1 != v2) goto L_0038;
        if (v0 != null) goto L_0038;
        return v2;
        v1 = v4.viewDragHelper; // androidx.customview.widget.ViewDragHelper
        if (v1 == null) goto L_0046;
        androidx.customview.widget.ViewDragHelper.processTouchEvent(v1, v7);
        if (v0 != null) goto L_0050;
        com.google.android.material.bottomsheet.BottomSheetBehavior.reset(v4);
        v1 = v4.velocityTracker; // android.view.VelocityTracker
        if (v1 != null) goto L_0064;
        // static: android.view.VelocityTracker.obtain -> android.view.VelocityTracker
        result = android.view.VelocityTracker.obtain();
        v1 = result;
        v4.velocityTracker = v1; // android.view.VelocityTracker
        v1 = v4.velocityTracker; // android.view.VelocityTracker
        android.view.VelocityTracker.addMovement(v1, v7);
        v1 = 2;
        if (v0 != v1) goto L_00c4;
        v1 = v4.ignoreEvents; // boolean
        if (v1 != null) goto L_00c4;
        v1 = v4.initialY; // int
        v1 = (float) v1;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v7);
        v3 = result;
        v1 -= v3;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v1);
        v1 = result;
        v3 = v4.viewDragHelper; // androidx.customview.widget.ViewDragHelper
        // virtual: androidx.customview.widget.ViewDragHelper.getTouchSlop -> int
        result = androidx.customview.widget.ViewDragHelper.getTouchSlop(v3);
        v3 = result;
        v3 = (float) v3;
        v1 = cmpl-float(v1, v3);
        if (v1 <= 0) goto L_00c4;
        v1 = v4.viewDragHelper; // androidx.customview.widget.ViewDragHelper
        // virtual: android.view.MotionEvent.getActionIndex -> int
        result = android.view.MotionEvent.getActionIndex(v7);
        v3 = result;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v7, v3);
        v3 = result;
        androidx.customview.widget.ViewDragHelper.captureChildView(v1, v6, v3);
        v1 = v4.ignoreEvents; // boolean
        v1 ^= v2;
        return v1;
    }

    public void method_38527() {
        v0 = this;
        v1 = v6;
        v0.callback = v1; // com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback
        return;
    }

    public void method_38528() {
        v2 = this;
        v3 = v8;
        v0 = v2.fitToContents; // boolean
        if (v0 != v3) goto L_0012;
        return;
        v2.fitToContents = v3; // boolean
        v0 = v2.viewRef; // java.lang.ref.WeakReference
        if (v0 == null) goto L_0024;
        com.google.android.material.bottomsheet.BottomSheetBehavior.calculateCollapsedOffset(v2);
        v0 = v2.fitToContents; // boolean
        if (v0 == null) goto L_003c;
        v0 = v2.state; // int
        v1 = 6;
        if (v0 != v1) goto L_003c;
        v0 = 3;
        goto L_0040;
        v0 = v2.state; // int
        com.google.android.material.bottomsheet.BottomSheetBehavior.setStateInternal(v2, v0);
        return;
    }

    public void method_38529() {
        v0 = this;
        v1 = v6;
        v0.hideable = v1; // boolean
        return;
    }

    public final void method_38530() {
        v3 = this;
        v4 = v9;
        v0 = 0;
        v1 = -1;
        if (v4 != v1) goto L_0024;
        v1 = v3.peekHeightAuto; // boolean
        if (v1 != null) goto L_0052;
        v1 = 1;
        v3.peekHeightAuto = v1; // boolean
        v0 = 1;
        goto L_0052;
        v1 = v3.peekHeightAuto; // boolean
        if (v1 != null) goto L_0034;
        v1 = v3.peekHeight; // int
        if (v1 == v4) goto L_0052;
        v1 = 0;
        v3.peekHeightAuto = v1; // boolean
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v4);
        v1 = result;
        v3.peekHeight = v1; // int
        v1 = v3.parentHeight; // int
        v1 -= v4;
        v3.collapsedOffset = v1; // int
        v0 = 1;
        if (v0 == null) goto L_007e;
        v1 = v3.state; // int
        v2 = 4;
        if (v1 != v2) goto L_007e;
        v1 = v3.viewRef; // java.lang.ref.WeakReference
        if (v1 == null) goto L_007e;
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v1);
        v1 = result;
        v1 = (android.view.View) v0;
        if (v1 == null) goto L_007e;
        android.view.View.requestLayout(v1);
        return;
    }

    public void method_38531() {
        v0 = this;
        v1 = v6;
        v0.skipCollapsed = v1; // boolean
        return;
    }

    public final void method_38532() {
        v4 = this;
        v5 = v10;
        v0 = v4.state; // int
        if (v5 != v0) goto L_0012;
        return;
        v0 = v4.viewRef; // java.lang.ref.WeakReference
        if (v0 != null) goto L_0040;
        v0 = 4;
        if (v5 == v0) goto L_003a;
        v0 = 3;
        if (v5 == v0) goto L_003a;
        v0 = 6;
        if (v5 == v0) goto L_003a;
        v0 = v4.hideable; // boolean
        if (v0 == null) goto L_003e;
        v0 = 5;
        if (v5 != v0) goto L_003e;
        v4.state = v5; // int
        return;
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        if (v0 != null) goto L_0052;
        return;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v1 = result;
        if (v1 == null) goto L_008c;
        // interface: android.view.ViewParent.isLayoutRequested -> boolean
        result = android.view.ViewParent.isLayoutRequested(v1);
        v2 = result;
        if (v2 == null) goto L_008c;
        // static: androidx.core.view.ViewCompat.isAttachedToWindow -> boolean
        result = androidx.core.view.ViewCompat.isAttachedToWindow(v0);
        v2 = result;
        if (v2 == null) goto L_008c;
        v2 = v5;
        v3 = new com.google.android.material.bottomsheet.BottomSheetBehavior$1();
        v3 = /* new com.google.android.material.bottomsheet.BottomSheetBehavior$1(v4, v0, v2); */ com.google.android.material.bottomsheet.BottomSheetBehavior$1.<init>(v3, v4, v0, v2);
        // virtual: android.view.View.post -> boolean
        result = android.view.View.post(v0, v3);
        goto L_0092;
        com.google.android.material.bottomsheet.BottomSheetBehavior.startSettlingAnimation(v4, v0, v5);
        return;
    }

     void method_38533() {
        v2 = this;
        v3 = v8;
        v0 = v2.state; // int
        if (v0 != v3) goto L_0012;
        return;
        v2.state = v3; // int
        v0 = 6;
        if (v3 == v0) goto L_003e;
        v0 = 3;
        if (v3 != v0) goto L_0026;
        goto L_003e;
        v0 = 5;
        if (v3 == v0) goto L_0032;
        v0 = 4;
        if (v3 != v0) goto L_0046;
        v0 = 0;
        com.google.android.material.bottomsheet.BottomSheetBehavior.updateImportantForAccessibility(v2, v0);
        goto L_0046;
        v0 = 1;
        com.google.android.material.bottomsheet.BottomSheetBehavior.updateImportantForAccessibility(v2, v0);
        v0 = v2.viewRef; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        if (v0 == null) goto L_0068;
        v1 = v2.callback; // com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback
        if (v1 == null) goto L_0068;
        com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback.onStateChanged(v1, v0, v3);
        return;
    }

     void method_38534() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = v5.skipCollapsed; // boolean
        v1 = 1;
        if (v0 == null) goto L_0018;
        return v1;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v6);
        v0 = result;
        v2 = v5.collapsedOffset; // int
        v3 = 0;
        if (v0 >= v2) goto L_002c;
        return v3;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v6);
        v0 = result;
        v0 = (float) v0;
        v2 = 1036831949;
        v2 = v2 * v7;
        v0 += v2;
        v2 = v5.collapsedOffset; // int
        v2 = (float) v2;
        v2 = v0 - v2;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v2);
        v2 = result;
        v4 = v5.peekHeight; // int
        v4 = (float) v4;
        v2 /= v4;
        v4 = 0.5f; // 0x3f000000
        v2 = cmpl-float(v2, v4);
        if (v2 <= 0) goto L_006c;
        goto L_006e;
        v1 = 0;
        return v1;
    }

     void method_38535() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = 4;
        if (v5 != v0) goto L_001a;
        v0 = v3.collapsedOffset; // int
        goto L_0062;
        v0 = 6;
        if (v5 != v0) goto L_003e;
        v0 = v3.halfExpandedOffset; // int
        v1 = v3.fitToContents; // boolean
        if (v1 == null) goto L_0062;
        v1 = v3.fitToContentsOffset; // int
        if (v0 > v1) goto L_0062;
        v5 = 3;
        v0 = v3.fitToContentsOffset; // int
        goto L_0062;
        v0 = 3;
        if (v5 != v0) goto L_0050;
        // direct: com.google.android.material.bottomsheet.BottomSheetBehavior.getExpandedOffset -> int
        result = com.google.android.material.bottomsheet.BottomSheetBehavior.getExpandedOffset(v3);
        v0 = result;
        goto L_0062;
        v0 = v3.hideable; // boolean
        if (v0 == null) goto L_009e;
        v0 = 5;
        if (v5 != v0) goto L_009e;
        v0 = v3.parentHeight; // int
        v1 = v3.viewDragHelper; // androidx.customview.widget.ViewDragHelper
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v4);
        v2 = result;
        // virtual: androidx.customview.widget.ViewDragHelper.smoothSlideViewTo -> boolean
        result = androidx.customview.widget.ViewDragHelper.smoothSlideViewTo(v1, v4, v2, v0);
        v1 = result;
        if (v1 == null) goto L_0096;
        v1 = 2;
        com.google.android.material.bottomsheet.BottomSheetBehavior.setStateInternal(v3, v1);
        v1 = new com.google.android.material.bottomsheet.BottomSheetBehavior$SettleRunnable();
        v1 = /* new com.google.android.material.bottomsheet.BottomSheetBehavior$SettleRunnable(v3, v4, v5); */ com.google.android.material.bottomsheet.BottomSheetBehavior$SettleRunnable.<init>(v1, v3, v4, v5);
        androidx.core.view.ViewCompat.postOnAnimation(v4, v1);
        goto L_009c;
        com.google.android.material.bottomsheet.BottomSheetBehavior.setStateInternal(v3, v5);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Illegal state argument: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

}
