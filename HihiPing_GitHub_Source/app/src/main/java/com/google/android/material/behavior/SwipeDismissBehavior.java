package com.google.android.material.behavior;

// Decompiled from: Lcom/google/android/material/behavior/SwipeDismissBehavior;
public class SwipeDismissBehavior extends androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior {

    // --- Static Fields ---
    private static final float DEFAULT_ALPHA_END_DISTANCE;
    private static final float DEFAULT_ALPHA_START_DISTANCE;
    private static final float DEFAULT_DRAG_DISMISS_THRESHOLD;
    public static final int STATE_DRAGGING;
    public static final int STATE_IDLE;
    public static final int STATE_SETTLING;
    public static final int SWIPE_DIRECTION_ANY;
    public static final int SWIPE_DIRECTION_END_TO_START;
    public static final int SWIPE_DIRECTION_START_TO_END;

    // --- Instance Fields ---
     float alphaEndSwipeDistance;
     float alphaStartSwipeDistance;
    private final androidx.customview.widget.ViewDragHelper$Callback dragCallback;
     float dragDismissThreshold;
    private boolean interceptingEvents;
     com.google.android.material.behavior.SwipeDismissBehavior$OnDismissListener listener;
    private float sensitivity;
    private boolean sensitivitySet;
     int swipeDirection;
     androidx.customview.widget.ViewDragHelper viewDragHelper;

    public void SwipeDismissBehavior() {
        v2 = this;
        v2 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior(); */ androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.<init>(v2);
        v0 = 0;
        v2.sensitivity = v0; // float
        v1 = 2;
        v2.swipeDirection = v1; // int
        v1 = 0.5f; // 0x3f000000
        v2.dragDismissThreshold = v1; // float
        v2.alphaStartSwipeDistance = v0; // float
        v2.alphaEndSwipeDistance = v1; // float
        v0 = new com.google.android.material.behavior.SwipeDismissBehavior$1();
        v0 = /* new com.google.android.material.behavior.SwipeDismissBehavior$1(v2); */ com.google.android.material.behavior.SwipeDismissBehavior$1.<init>(v0, v2);
        v2.dragCallback = v0; // androidx.customview.widget.ViewDragHelper$Callback
        return;
    }

    static float clamp(float p0, float p1, float p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v1, v2);
        v0 = result;
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v0, v3);
        v0 = result;
        return v0;
    }

    static int clamp(int p0, int p1, int p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v2);
        v0 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v0, v3);
        v0 = result;
        return v0;
    }

    private void ensureViewDragHelper(android.view.ViewGroup p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.viewDragHelper; // androidx.customview.widget.ViewDragHelper
        if (v0 != null) goto L_003c;
        v0 = v2.sensitivitySet; // boolean
        if (v0 == null) goto L_002c;
        v0 = v2.sensitivity; // float
        v1 = v2.dragCallback; // androidx.customview.widget.ViewDragHelper$Callback
        // static: androidx.customview.widget.ViewDragHelper.create -> androidx.customview.widget.ViewDragHelper
        result = androidx.customview.widget.ViewDragHelper.create(v3, v0, v1);
        v0 = result;
        goto L_0038;
        v0 = v2.dragCallback; // androidx.customview.widget.ViewDragHelper$Callback
        // static: androidx.customview.widget.ViewDragHelper.create -> androidx.customview.widget.ViewDragHelper
        result = androidx.customview.widget.ViewDragHelper.create(v3, v0);
        v0 = result;
        v2.viewDragHelper = v0; // androidx.customview.widget.ViewDragHelper
        return;
    }

    static float fraction(float p0, float p1, float p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = v4 - v2;
        v1 = v3 - v2;
        v0 /= v1;
        return v0;
    }

    public void method_37800() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        return v0;
    }

    public void method_37805() {
        v1 = this;
        v0 = v1.viewDragHelper; // androidx.customview.widget.ViewDragHelper
        if (v0 == null) goto L_0018;
        // virtual: androidx.customview.widget.ViewDragHelper.getViewDragState -> int
        result = androidx.customview.widget.ViewDragHelper.getViewDragState(v0);
        v0 = result;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_37806() {
        v4 = this;
        v5 = v12;
        v6 = v13;
        v7 = v14;
        v0 = v4.interceptingEvents; // boolean
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v7);
        v1 = result;
        v2 = 0;
        switch (v1) { /* packed/sparse-switch */ }
        goto L_0058;
        v4.interceptingEvents = v2; // boolean
        goto L_0058;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v7);
        v1 = result;
        v1 = (int) v1;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v7);
        v3 = result;
        v3 = (int) v3;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.isPointInChildBounds -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.isPointInChildBounds(v5, v6, v1, v3);
        v1 = result;
        v4.interceptingEvents = v1; // boolean
        v0 = v4.interceptingEvents; // boolean
        if (v0 == null) goto L_0070;
        com.google.android.material.behavior.SwipeDismissBehavior.ensureViewDragHelper(v4, v5);
        v1 = v4.viewDragHelper; // androidx.customview.widget.ViewDragHelper
        // virtual: androidx.customview.widget.ViewDragHelper.shouldInterceptTouchEvent -> boolean
        result = androidx.customview.widget.ViewDragHelper.shouldInterceptTouchEvent(v1, v7);
        v1 = result;
        return v1;
        return v2;
        v0 = v0;
        v0 = v5;
        v0 = v5;
    }

    public void method_37807() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.viewDragHelper; // androidx.customview.widget.ViewDragHelper
        if (v0 == null) goto L_0022;
        androidx.customview.widget.ViewDragHelper.processTouchEvent(v0, v4);
        v0 = 1;
        return v0;
        v0 = 0;
        return v0;
    }

    public void method_37808() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        v1 = 1.0f; // 0x3f800000
        // static: com.google.android.material.behavior.SwipeDismissBehavior.clamp -> float
        result = com.google.android.material.behavior.SwipeDismissBehavior.clamp(v0, v3, v1);
        v0 = result;
        v2.dragDismissThreshold = v0; // float
        return;
    }

    public void method_37809() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        v1 = 1.0f; // 0x3f800000
        // static: com.google.android.material.behavior.SwipeDismissBehavior.clamp -> float
        result = com.google.android.material.behavior.SwipeDismissBehavior.clamp(v0, v3, v1);
        v0 = result;
        v2.alphaEndSwipeDistance = v0; // float
        return;
    }

    public void method_37810() {
        v0 = this;
        v1 = v6;
        v0.listener = v1; // com.google.android.material.behavior.SwipeDismissBehavior$OnDismissListener
        return;
    }

    public void method_37811() {
        v1 = this;
        v2 = v7;
        v1.sensitivity = v2; // float
        v0 = 1;
        v1.sensitivitySet = v0; // boolean
        return;
    }

    public void method_37812() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        v1 = 1.0f; // 0x3f800000
        // static: com.google.android.material.behavior.SwipeDismissBehavior.clamp -> float
        result = com.google.android.material.behavior.SwipeDismissBehavior.clamp(v0, v3, v1);
        v0 = result;
        v2.alphaStartSwipeDistance = v0; // float
        return;
    }

    public void method_37813() {
        v0 = this;
        v1 = v6;
        v0.swipeDirection = v1; // int
        return;
    }

}
