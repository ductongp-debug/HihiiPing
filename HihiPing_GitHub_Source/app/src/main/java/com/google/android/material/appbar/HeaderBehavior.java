package com.google.android.material.appbar;

// Decompiled from: Lcom/google/android/material/appbar/HeaderBehavior;
 abstract class HeaderBehavior extends com.google.android.material.appbar.ViewOffsetBehavior {

    // --- Static Fields ---
    private static final int INVALID_POINTER;

    // --- Instance Fields ---
    private int activePointerId;
    private java.lang.Runnable flingRunnable;
    private boolean isBeingDragged;
    private int lastMotionY;
     android.widget.OverScroller scroller;
    private int touchSlop;
    private android.view.VelocityTracker velocityTracker;

    public void HeaderBehavior() {
        v1 = this;
        v1 = /* new com.google.android.material.appbar.ViewOffsetBehavior(); */ com.google.android.material.appbar.ViewOffsetBehavior.<init>(v1);
        v0 = -1;
        v1.activePointerId = v0; // int
        v1.touchSlop = v0; // int
        return;
    }

    public void HeaderBehavior(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new com.google.android.material.appbar.ViewOffsetBehavior(v2, v3); */ com.google.android.material.appbar.ViewOffsetBehavior.<init>(v1, v2, v3);
        v0 = -1;
        v1.activePointerId = v0; // int
        v1.touchSlop = v0; // int
        return;
    }

    private void ensureVelocityTracker() {
        v1 = this;
        v0 = v1.velocityTracker; // android.view.VelocityTracker
        if (v0 != null) goto L_0018;
        // static: android.view.VelocityTracker.obtain -> android.view.VelocityTracker
        result = android.view.VelocityTracker.obtain();
        v0 = result;
        v1.velocityTracker = v0; // android.view.VelocityTracker
        return;
    }

     void method_37629() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        return v0;
    }

    final void method_37631() {
        v13 = this;
        v14 = v23;
        v15 = v24;
        v16 = v25;
        v17 = v26;
        v18 = v27;
        v0 = v13;
        v1 = v15;
        v2 = v0.flingRunnable; // java.lang.Runnable
        if (v2 == null) goto L_0030;
        // virtual: android.view.View.removeCallbacks -> boolean
        result = android.view.View.removeCallbacks(v15, v2);
        v2 = 0;
        v0.flingRunnable = v2; // java.lang.Runnable
        v2 = v0.scroller; // android.widget.OverScroller
        if (v2 != null) goto L_004e;
        v2 = new android.widget.OverScroller();
        // virtual: android.view.View.getContext -> android.content.Context
        result = android.view.View.getContext(v15);
        v3 = result;
        v2 = /* new android.widget.OverScroller(v3); */ android.widget.OverScroller.<init>(v2, v3);
        v0.scroller = v2; // android.widget.OverScroller
        v4 = v0.scroller; // android.widget.OverScroller
        v5 = 0;
        // virtual: com.google.android.material.appbar.HeaderBehavior.getTopAndBottomOffset -> int
        result = com.google.android.material.appbar.HeaderBehavior.getTopAndBottomOffset(v13);
        v6 = result;
        v7 = 0;
        result = java.lang.Math.round(v18); // int
        v8 = result;
        v9 = 0;
        v10 = 0;
        v11 = v16;
        v12 = v17;
        android.widget.OverScroller.fling(v4, v5, v6, v7, v8, v9, v10, v11, v12);
        v2 = v0.scroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.computeScrollOffset -> boolean
        result = android.widget.OverScroller.computeScrollOffset(v2);
        v2 = result;
        if (v2 == null) goto L_00a2;
        v2 = new com.google.android.material.appbar.HeaderBehavior$FlingRunnable();
        v3 = v14;
        v2 = /* new com.google.android.material.appbar.HeaderBehavior$FlingRunnable(v13, v14, v15); */ com.google.android.material.appbar.HeaderBehavior$FlingRunnable.<init>(v2, v13, v14, v15);
        v0.flingRunnable = v2; // java.lang.Runnable
        androidx.core.view.ViewCompat.postOnAnimation(v15, v2);
        v2 = 1;
        return v2;
        v3 = v14;
        com.google.android.material.appbar.HeaderBehavior.onFlingFinished(v13, v14, v15);
        v2 = 0;
        return v2;
    }

     void method_37632() {
        v1 = this;
        v2 = v7;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v2);
        v0 = result;
        v0 = -v0;
        return v0;
    }

     void method_37633() {
        v1 = this;
        v2 = v7;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v2);
        v0 = result;
        return v0;
    }

     void method_37635() {
        v1 = this;
        // virtual: com.google.android.material.appbar.HeaderBehavior.getTopAndBottomOffset -> int
        result = com.google.android.material.appbar.HeaderBehavior.getTopAndBottomOffset(v1);
        v0 = result;
        return v0;
    }

     void method_37636() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        return;
    }

    public void method_37637() {
        v7 = this;
        v8 = v15;
        v9 = v16;
        v10 = v17;
        v0 = v7.touchSlop; // int
        if (v0 >= 0) goto L_0034;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getContext -> android.content.Context
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getContext(v8);
        v0 = result;
        // static: android.view.ViewConfiguration.get -> android.view.ViewConfiguration
        result = android.view.ViewConfiguration.get(v0);
        v0 = result;
        // virtual: android.view.ViewConfiguration.getScaledTouchSlop -> int
        result = android.view.ViewConfiguration.getScaledTouchSlop(v0);
        v0 = result;
        v7.touchSlop = v0; // int
        // virtual: android.view.MotionEvent.getAction -> int
        result = android.view.MotionEvent.getAction(v10);
        v0 = result;
        v1 = 2;
        v2 = 1;
        if (v0 != v1) goto L_004e;
        v1 = v7.isBeingDragged; // boolean
        if (v1 == null) goto L_004e;
        return v2;
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v10);
        v1 = result;
        v3 = -1;
        v4 = 0;
        switch (v1) { /* packed/sparse-switch */ }
        goto L_0114;
        v1 = v7.activePointerId; // int
        if (v1 != v3) goto L_0070;
        goto L_0114;
        // virtual: android.view.MotionEvent.findPointerIndex -> int
        result = android.view.MotionEvent.findPointerIndex(v10, v1);
        v4 = result;
        if (v4 != v3) goto L_0080;
        goto L_0114;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v10, v4);
        v3 = result;
        v3 = (int) v3;
        v5 = v7.lastMotionY; // int
        v5 = v3 - v5;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v5);
        v5 = result;
        v6 = v7.touchSlop; // int
        if (v5 <= v6) goto L_0114;
        v7.isBeingDragged = v2; // boolean
        v7.lastMotionY = v3; // int
        goto L_0114;
        v7.isBeingDragged = v4; // boolean
        v7.activePointerId = v3; // int
        v1 = v7.velocityTracker; // android.view.VelocityTracker
        if (v1 == null) goto L_0114;
        android.view.VelocityTracker.recycle(v1);
        v1 = 0;
        v7.velocityTracker = v1; // android.view.VelocityTracker
        goto L_0114;
        v7.isBeingDragged = v4; // boolean
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v10);
        v1 = result;
        v1 = (int) v1;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v10);
        v2 = result;
        v2 = (int) v2;
        // virtual: com.google.android.material.appbar.HeaderBehavior.canDragView -> boolean
        result = com.google.android.material.appbar.HeaderBehavior.canDragView(v7, v9);
        v3 = result;
        if (v3 == null) goto L_0114;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.isPointInChildBounds -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.isPointInChildBounds(v8, v9, v1, v2);
        v3 = result;
        if (v3 == null) goto L_0114;
        v7.lastMotionY = v2; // int
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v10, v4);
        v3 = result;
        v7.activePointerId = v3; // int
        com.google.android.material.appbar.HeaderBehavior.ensureVelocityTracker(v7);
        v1 = v7.velocityTracker; // android.view.VelocityTracker
        if (v1 == null) goto L_0122;
        android.view.VelocityTracker.addMovement(v1, v10);
        v1 = v7.isBeingDragged; // boolean
        return v1;
        v0 = v0;
        if (v0 < 0) goto L_013c;
        goto L_a0140;
        goto L_2c0148;
    }

    public void method_37642() {
        v11 = this;
        v12 = v19;
        v13 = v20;
        v14 = v21;
        v0 = v11.touchSlop; // int
        if (v0 >= 0) goto L_0034;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getContext -> android.content.Context
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getContext(v12);
        v0 = result;
        // static: android.view.ViewConfiguration.get -> android.view.ViewConfiguration
        result = android.view.ViewConfiguration.get(v0);
        v0 = result;
        // virtual: android.view.ViewConfiguration.getScaledTouchSlop -> int
        result = android.view.ViewConfiguration.getScaledTouchSlop(v0);
        v0 = result;
        v11.touchSlop = v0; // int
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v14);
        v0 = result;
        v1 = 1;
        v2 = -1;
        v3 = 0;
        switch (v0) { /* packed/sparse-switch */ }
        goto L_016c;
        v0 = v11.activePointerId; // int
        // virtual: android.view.MotionEvent.findPointerIndex -> int
        result = android.view.MotionEvent.findPointerIndex(v14, v0);
        v0 = result;
        if (v0 != v2) goto L_005e;
        return v3;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v14, v0);
        v2 = result;
        v2 = (int) v2;
        v3 = v11.lastMotionY; // int
        v3 -= v2;
        v4 = v11.isBeingDragged; // boolean
        if (v4 != null) goto L_0096;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v3);
        v4 = result;
        v5 = v11.touchSlop; // int
        if (v4 <= v5) goto L_0096;
        v11.isBeingDragged = v1; // boolean
        if (v3 <= 0) goto L_0094;
        v3 -= v5;
        goto L_0096;
        v3 += v5;
        v4 = v11.isBeingDragged; // boolean
        if (v4 == null) goto L_016c;
        v11.lastMotionY = v2; // int
        // virtual: com.google.android.material.appbar.HeaderBehavior.getMaxDragOffset -> int
        result = com.google.android.material.appbar.HeaderBehavior.getMaxDragOffset(v11, v13);
        v8 = result;
        v9 = 0;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v7 = v3;
        result = com.google.android.material.appbar.HeaderBehavior.scroll(v4, v5, v6, v7, v8, v9); // int
        goto L_016c;
        v0 = v11.velocityTracker; // android.view.VelocityTracker
        if (v0 == null) goto L_0104;
        android.view.VelocityTracker.addMovement(v0, v14);
        v0 = v11.velocityTracker; // android.view.VelocityTracker
        v4 = 1000;
        android.view.VelocityTracker.computeCurrentVelocity(v0, v4);
        v0 = v11.velocityTracker; // android.view.VelocityTracker
        v4 = v11.activePointerId; // int
        // virtual: android.view.VelocityTracker.getYVelocity -> float
        result = android.view.VelocityTracker.getYVelocity(v0, v4);
        v0 = result;
        // virtual: com.google.android.material.appbar.HeaderBehavior.getScrollRangeForDragFling -> int
        result = com.google.android.material.appbar.HeaderBehavior.getScrollRangeForDragFling(v11, v13);
        v4 = result;
        v8 = -v4;
        v9 = 0;
        v5 = v11;
        v6 = v12;
        v7 = v13;
        v10 = v0;
        result = com.google.android.material.appbar.HeaderBehavior.fling(v5, v6, v7, v8, v9, v10); // boolean
        v11.isBeingDragged = v3; // boolean
        v11.activePointerId = v2; // int
        v0 = v11.velocityTracker; // android.view.VelocityTracker
        if (v0 == null) goto L_016c;
        android.view.VelocityTracker.recycle(v0);
        v0 = 0;
        v11.velocityTracker = v0; // android.view.VelocityTracker
        goto L_016c;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v14);
        v0 = result;
        v0 = (int) v0;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v14);
        v2 = result;
        v2 = (int) v2;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.isPointInChildBounds -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.isPointInChildBounds(v12, v13, v0, v2);
        v4 = result;
        if (v4 == null) goto L_016a;
        // virtual: com.google.android.material.appbar.HeaderBehavior.canDragView -> boolean
        result = com.google.android.material.appbar.HeaderBehavior.canDragView(v11, v13);
        v4 = result;
        if (v4 == null) goto L_016a;
        v11.lastMotionY = v2; // int
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v14, v3);
        v3 = result;
        v11.activePointerId = v3; // int
        com.google.android.material.appbar.HeaderBehavior.ensureVelocityTracker(v11);
        goto L_016c;
        return v3;
        v0 = v11.velocityTracker; // android.view.VelocityTracker
        if (v0 == null) goto L_017a;
        android.view.VelocityTracker.addMovement(v0, v14);
        return v1;
        v0 = v0;
        // static: android.accessibilityservice.AccessibilityServiceInfo.getCanRetrieveWindowContent -> boolean
        result = android.accessibilityservice.AccessibilityServiceInfo.getCanRetrieveWindowContent();
        v0 = v0;
        v0 = android.app.ActivityManager$MemoryInfo.availMem; // static long
    }

    final void method_37643() {
        v7 = this;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        v12 = v21;
        // virtual: com.google.android.material.appbar.HeaderBehavior.getTopBottomOffsetForScrollingSibling -> int
        result = com.google.android.material.appbar.HeaderBehavior.getTopBottomOffsetForScrollingSibling(v7);
        v0 = result;
        v4 = v0 - v10;
        v1 = v7;
        v2 = v8;
        v3 = v9;
        v5 = v11;
        v6 = v12;
        result = com.google.android.material.appbar.HeaderBehavior.setHeaderTopBottomOffset(v1, v2, v3, v4, v5, v6); // int
        v0 = result;
        return v0;
    }

     void method_37644() {
        v6 = this;
        v7 = v14;
        v8 = v15;
        v9 = v16;
        v4 = -0.0f; // 0x80000000
        v5 = 2147483647;
        v0 = v6;
        v1 = v7;
        v2 = v8;
        v3 = v9;
        result = com.google.android.material.appbar.HeaderBehavior.setHeaderTopBottomOffset(v0, v1, v2, v3, v4, v5); // int
        v0 = result;
        return v0;
    }

     void method_37645() {
        v2 = this;
        v3 = v12;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v7 = v16;
        // virtual: com.google.android.material.appbar.HeaderBehavior.getTopAndBottomOffset -> int
        result = com.google.android.material.appbar.HeaderBehavior.getTopAndBottomOffset(v2);
        v0 = result;
        v1 = 0;
        if (v6 == null) goto L_0044;
        if (v0 < v6) goto L_0044;
        if (v0 > v7) goto L_0044;
        // static: androidx.core.math.MathUtils.clamp -> int
        result = androidx.core.math.MathUtils.clamp(v5, v6, v7);
        v5 = result;
        if (v0 == v5) goto L_0044;
        // virtual: com.google.android.material.appbar.HeaderBehavior.setTopAndBottomOffset -> boolean
        result = com.google.android.material.appbar.HeaderBehavior.setTopAndBottomOffset(v2, v5);
        v1 = v0 - v5;
        return v1;
    }

}

// --- Inner/Anonymous class: HeaderBehavior$FlingRunnable ---
// Decompiled from: Lcom/google/android/material/appbar/HeaderBehavior$FlingRunnable;
 class HeaderBehavior$FlingRunnable implements java.lang.Runnable {


    // --- Instance Fields ---
    private final android.view.View layout;
    private final androidx.coordinatorlayout.widget.CoordinatorLayout parent;
    final com.google.android.material.appbar.HeaderBehavior this$0;

     void FlingRunnable(com.google.android.material.appbar.HeaderBehavior p0, androidx.coordinatorlayout.widget.CoordinatorLayout p1, android.view.View p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0.this$0 = v1; // com.google.android.material.appbar.HeaderBehavior
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.parent = v2; // androidx.coordinatorlayout.widget.CoordinatorLayout
        v0.layout = v3; // android.view.View
        return;
    }

    public void method_37621() {
        v4 = this;
        v0 = v4.layout; // android.view.View
        if (v0 == null) goto L_006a;
        v0 = v4.this$0; // com.google.android.material.appbar.HeaderBehavior
        v0 = v0.scroller; // android.widget.OverScroller
        if (v0 == null) goto L_006a;
        v0 = v4.this$0; // com.google.android.material.appbar.HeaderBehavior
        v0 = v0.scroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.computeScrollOffset -> boolean
        result = android.widget.OverScroller.computeScrollOffset(v0);
        v0 = result;
        if (v0 == null) goto L_0058;
        v0 = v4.this$0; // com.google.android.material.appbar.HeaderBehavior
        v1 = v4.parent; // androidx.coordinatorlayout.widget.CoordinatorLayout
        v2 = v4.layout; // android.view.View
        v3 = v0.scroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.getCurrY -> int
        result = android.widget.OverScroller.getCurrY(v3);
        v3 = result;
        // virtual: com.google.android.material.appbar.HeaderBehavior.setHeaderTopBottomOffset -> int
        result = com.google.android.material.appbar.HeaderBehavior.setHeaderTopBottomOffset(v0, v1, v2, v3);
        v0 = v4.layout; // android.view.View
        androidx.core.view.ViewCompat.postOnAnimation(v0, v4);
        goto L_006a;
        v0 = v4.this$0; // com.google.android.material.appbar.HeaderBehavior
        v1 = v4.parent; // androidx.coordinatorlayout.widget.CoordinatorLayout
        v2 = v4.layout; // android.view.View
        com.google.android.material.appbar.HeaderBehavior.onFlingFinished(v0, v1, v2);
        return;
    }

}
