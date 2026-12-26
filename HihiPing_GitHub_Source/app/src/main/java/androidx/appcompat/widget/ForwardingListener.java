package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/ForwardingListener;
public abstract class ForwardingListener implements android.view.View$OnTouchListener, android.view.View$OnAttachStateChangeListener {


    // --- Instance Fields ---
    private int mActivePointerId;
    private java.lang.Runnable mDisallowIntercept;
    private boolean mForwarding;
    private final int mLongPressTimeout;
    private final float mScaledTouchSlop;
    final android.view.View mSrc;
    private final int mTapTimeout;
    private final int[] mTmpLocation;
    private java.lang.Runnable mTriggerLongPress;

    public void ForwardingListener(android.view.View p0) {
        v3 = this;
        v4 = p0;
        v3 = /* new java.lang.Object(); */ java.lang.Object.<init>(v3);
        v0 = 2;
        v1 = new int[v0];
        v3.mTmpLocation = v1; // int[]
        v3.mSrc = v4; // android.view.View
        v1 = 1;
        android.view.View.setLongClickable(v4, v1);
        android.view.View.addOnAttachStateChangeListener(v4, v3);
        // virtual: android.view.View.getContext -> android.content.Context
        result = android.view.View.getContext(v4);
        v1 = result;
        // static: android.view.ViewConfiguration.get -> android.view.ViewConfiguration
        result = android.view.ViewConfiguration.get(v1);
        v1 = result;
        // virtual: android.view.ViewConfiguration.getScaledTouchSlop -> int
        result = android.view.ViewConfiguration.getScaledTouchSlop(v1);
        v1 = result;
        v1 = (float) v1;
        v3.mScaledTouchSlop = v1; // float
        // static: android.view.ViewConfiguration.getTapTimeout -> int
        result = android.view.ViewConfiguration.getTapTimeout();
        v1 = result;
        v3.mTapTimeout = v1; // int
        // static: android.view.ViewConfiguration.getLongPressTimeout -> int
        result = android.view.ViewConfiguration.getLongPressTimeout();
        v2 = result;
        v1 += v2;
        v1 /= v0;
        v3.mLongPressTimeout = v1; // int
        return;
    }

    private void clearCallbacks() {
        v2 = this;
        v0 = v2.mTriggerLongPress; // java.lang.Runnable
        if (v0 == null) goto L_0016;
        v1 = v2.mSrc; // android.view.View
        // virtual: android.view.View.removeCallbacks -> boolean
        result = android.view.View.removeCallbacks(v1, v0);
        v0 = v2.mDisallowIntercept; // java.lang.Runnable
        if (v0 == null) goto L_0028;
        v1 = v2.mSrc; // android.view.View
        // virtual: android.view.View.removeCallbacks -> boolean
        result = android.view.View.removeCallbacks(v1, v0);
        return;
    }

    private boolean onTouchForwarded(android.view.MotionEvent p0) {
        v9 = this;
        v10 = p0;
        v0 = v9.mSrc; // android.view.View
        // virtual: androidx.appcompat.widget.ForwardingListener.getPopup -> androidx.appcompat.view.menu.ShowableListMenu
        result = androidx.appcompat.widget.ForwardingListener.getPopup(v9);
        v1 = result;
        v2 = 0;
        if (v1 == null) goto L_0094;
        // interface: androidx.appcompat.view.menu.ShowableListMenu.isShowing -> boolean
        result = androidx.appcompat.view.menu.ShowableListMenu.isShowing(v1);
        v3 = result;
        if (v3 != null) goto L_0028;
        goto L_0094;
        // interface: androidx.appcompat.view.menu.ShowableListMenu.getListView -> android.widget.ListView
        result = androidx.appcompat.view.menu.ShowableListMenu.getListView(v1);
        v3 = result;
        v3 = (androidx.appcompat.widget.DropDownListView) v0;
        if (v3 == null) goto L_0092;
        // virtual: androidx.appcompat.widget.DropDownListView.isShown -> boolean
        result = androidx.appcompat.widget.DropDownListView.isShown(v3);
        v4 = result;
        if (v4 != null) goto L_0046;
        goto L_0092;
        // static: android.view.MotionEvent.obtainNoHistory -> android.view.MotionEvent
        result = android.view.MotionEvent.obtainNoHistory(v10);
        v4 = result;
        // direct: androidx.appcompat.widget.ForwardingListener.toGlobalMotionEvent -> boolean
        result = androidx.appcompat.widget.ForwardingListener.toGlobalMotionEvent(v9, v0, v4);
        // direct: androidx.appcompat.widget.ForwardingListener.toLocalMotionEvent -> boolean
        result = androidx.appcompat.widget.ForwardingListener.toLocalMotionEvent(v9, v3, v4);
        v5 = v9.mActivePointerId; // int
        // virtual: androidx.appcompat.widget.DropDownListView.onForwardedEvent -> boolean
        result = androidx.appcompat.widget.DropDownListView.onForwardedEvent(v3, v4, v5);
        v5 = result;
        android.view.MotionEvent.recycle(v4);
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v10);
        v6 = result;
        v7 = 1;
        if (v6 == v7) goto L_0084;
        v8 = 3;
        if (v6 == v8) goto L_0084;
        v8 = 1;
        goto L_0086;
        v8 = 0;
        if (v5 == null) goto L_0090;
        if (v8 == null) goto L_0090;
        v2 = 1;
        return v2;
        return v2;
        return v2;
    }

    private boolean onTouchObserved(android.view.MotionEvent p0) {
        v7 = this;
        v8 = p0;
        v0 = v7.mSrc; // android.view.View
        // virtual: android.view.View.isEnabled -> boolean
        result = android.view.View.isEnabled(v0);
        v1 = result;
        v2 = 0;
        if (v1 != null) goto L_001c;
        return v2;
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v8);
        v1 = result;
        switch (v1) { /* packed/sparse-switch */ }
        goto L_00d8;
        v3 = v7.mActivePointerId; // int
        // virtual: android.view.MotionEvent.findPointerIndex -> int
        result = android.view.MotionEvent.findPointerIndex(v8, v3);
        v3 = result;
        if (v3 < 0) goto L_00d8;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v8, v3);
        v4 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v8, v3);
        v5 = result;
        v6 = v7.mScaledTouchSlop; // float
        // static: androidx.appcompat.widget.ForwardingListener.pointInView -> boolean
        result = androidx.appcompat.widget.ForwardingListener.pointInView(v0, v4, v5, v6);
        v6 = result;
        if (v6 != null) goto L_0074;
        androidx.appcompat.widget.ForwardingListener.clearCallbacks(v7);
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v2 = result;
        v6 = 1;
        android.view.ViewParent.requestDisallowInterceptTouchEvent(v2, v6);
        return v6;
        goto L_00d8;
        androidx.appcompat.widget.ForwardingListener.clearCallbacks(v7);
        goto L_00d8;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v8, v2);
        v3 = result;
        v7.mActivePointerId = v3; // int
        v3 = v7.mDisallowIntercept; // java.lang.Runnable
        if (v3 != null) goto L_00a0;
        v3 = new androidx.appcompat.widget.ForwardingListener$DisallowIntercept();
        v3 = /* new androidx.appcompat.widget.ForwardingListener$DisallowIntercept(v7); */ androidx.appcompat.widget.ForwardingListener$DisallowIntercept.<init>(v3, v7);
        v7.mDisallowIntercept = v3; // java.lang.Runnable
        v3 = v7.mDisallowIntercept; // java.lang.Runnable
        v4 = v7.mTapTimeout; // int
        v4 = (long) v4;
        // virtual: android.view.View.postDelayed -> boolean
        result = android.view.View.postDelayed(v0, v3, v4, v5);
        v3 = v7.mTriggerLongPress; // java.lang.Runnable
        if (v3 != null) goto L_00c6;
        v3 = new androidx.appcompat.widget.ForwardingListener$TriggerLongPress();
        v3 = /* new androidx.appcompat.widget.ForwardingListener$TriggerLongPress(v7); */ androidx.appcompat.widget.ForwardingListener$TriggerLongPress.<init>(v3, v7);
        v7.mTriggerLongPress = v3; // java.lang.Runnable
        v3 = v7.mTriggerLongPress; // java.lang.Runnable
        v4 = v7.mLongPressTimeout; // int
        v4 = (long) v4;
        // virtual: android.view.View.postDelayed -> boolean
        result = android.view.View.postDelayed(v0, v3, v4, v5);
        return v2;
        v0 = v0;
        v0 = cmpl-float(v0, v0);
        goto L_00e8;
        v0 = v0;
        goto L_00f0;
    }

    private static boolean pointInView(android.view.View p0, float p1, float p2, float p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v0 = -v5;
        v0 = cmpl-float(v3, v0);
        if (v0 < 0) goto L_0064;
        v0 = -v5;
        v0 = cmpl-float(v4, v0);
        if (v0 < 0) goto L_0064;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v2);
        v0 = result;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v2);
        v1 = result;
        v0 -= v1;
        v0 = (float) v0;
        v0 += v5;
        v0 = cmpg-float(v3, v0);
        if (v0 >= 0) goto L_0064;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v2);
        v0 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v2);
        v1 = result;
        v0 -= v1;
        v0 = (float) v0;
        v0 += v5;
        v0 = cmpg-float(v4, v0);
        if (v0 >= 0) goto L_0064;
        v0 = 1;
        goto L_0066;
        v0 = 0;
        return v0;
    }

    private boolean toGlobalMotionEvent(android.view.View p0, android.view.MotionEvent p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v0 = v4.mTmpLocation; // int[]
        android.view.View.getLocationOnScreen(v5, v0);
        v1 = 0;
        v1 = v0[v0];
        v1 = (float) v1;
        v2 = 1;
        v3 = v0[v0];
        v3 = (float) v3;
        android.view.MotionEvent.offsetLocation(v6, v1, v3);
        return v2;
    }

    private boolean toLocalMotionEvent(android.view.View p0, android.view.MotionEvent p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v0 = v4.mTmpLocation; // int[]
        android.view.View.getLocationOnScreen(v5, v0);
        v1 = 0;
        v1 = v0[v0];
        v1 = -v1;
        v1 = (float) v1;
        v2 = 1;
        v3 = v0[v0];
        v3 = -v3;
        v3 = (float) v3;
        android.view.MotionEvent.offsetLocation(v6, v1, v3);
        return v2;
    }

    public abstract int findPositionOffset(int p0);

    protected int findPositionOffset(int p0, int p1) {
        v2 = this;
        // virtual: androidx.appcompat.widget.ForwardingListener.getPopup -> androidx.appcompat.view.menu.ShowableListMenu
        result = androidx.appcompat.widget.ForwardingListener.getPopup(v2);
        v0 = result;
        if (v0 == null) goto L_0022;
        // interface: androidx.appcompat.view.menu.ShowableListMenu.isShowing -> boolean
        result = androidx.appcompat.view.menu.ShowableListMenu.isShowing(v0);
        v1 = result;
        if (v1 != null) goto L_0022;
        androidx.appcompat.view.menu.ShowableListMenu.show(v0);
        v1 = 1;
        return v1;
    }

    protected boolean hasAnyUpdateTypes(int p0) {
        v2 = this;
        // virtual: androidx.appcompat.widget.ForwardingListener.getPopup -> androidx.appcompat.view.menu.ShowableListMenu
        result = androidx.appcompat.widget.ForwardingListener.getPopup(v2);
        v0 = result;
        if (v0 == null) goto L_0022;
        // interface: androidx.appcompat.view.menu.ShowableListMenu.isShowing -> boolean
        result = androidx.appcompat.view.menu.ShowableListMenu.isShowing(v0);
        v1 = result;
        if (v1 == null) goto L_0022;
        androidx.appcompat.view.menu.ShowableListMenu.dismiss(v0);
        v1 = 1;
        return v1;
    }

     boolean hasPendingUpdates() {
        v13 = this;
        androidx.appcompat.widget.ForwardingListener.clearCallbacks(v13);
        v0 = v13.mSrc; // android.view.View
        // virtual: android.view.View.isEnabled -> boolean
        result = android.view.View.isEnabled(v0);
        v1 = result;
        if (v1 == null) goto L_0074;
        // virtual: android.view.View.isLongClickable -> boolean
        result = android.view.View.isLongClickable(v0);
        v1 = result;
        if (v1 == null) goto L_0028;
        goto L_0074;
        // virtual: androidx.appcompat.widget.ForwardingListener.onForwardingStarted -> boolean
        result = androidx.appcompat.widget.ForwardingListener.onForwardingStarted(v13);
        v1 = result;
        if (v1 != null) goto L_0036;
        return;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v1 = result;
        v2 = 1;
        android.view.ViewParent.requestDisallowInterceptTouchEvent(v1, v2);
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v11 = result;
        v7 = 3;
        v8 = 0;
        v9 = 0;
        v10 = 0;
        v3 = v11;
        v5 = v11;
        result = android.view.MotionEvent.obtain(v3, v4, v5, v6, v7, v8, v9, v10); // android.view.MotionEvent
        v1 = result;
        // virtual: android.view.View.onTouchEvent -> boolean
        result = android.view.View.onTouchEvent(v0, v1);
        android.view.MotionEvent.recycle(v1);
        v13.mForwarding = v2; // boolean
        return;
        return;
    }

    public boolean hasUpdates() {
        v16 = this;
        v17 = v23;
        v18 = v24;
        v0 = v16;
        v1 = v18;
        v2 = v0.mForwarding; // boolean
        v3 = 1;
        v4 = 0;
        if (v2 == null) goto L_0042;
        // direct: androidx.appcompat.widget.ForwardingListener.onTouchForwarded -> boolean
        result = androidx.appcompat.widget.ForwardingListener.onTouchForwarded(v0, v1);
        v5 = result;
        if (v5 != null) goto L_003e;
        result = androidx.appcompat.widget.ForwardingListener.onForwardingStopped(v16); // boolean
        v5 = result;
        if (v5 != null) goto L_003a;
        goto L_003e;
        v5 = 0;
        goto L_0040;
        v5 = 1;
        goto L_0090;
        // direct: androidx.appcompat.widget.ForwardingListener.onTouchObserved -> boolean
        result = androidx.appcompat.widget.ForwardingListener.onTouchObserved(v0, v1);
        v5 = result;
        if (v5 == null) goto L_005e;
        result = androidx.appcompat.widget.ForwardingListener.onForwardingStarted(v16); // boolean
        v5 = result;
        if (v5 == null) goto L_005e;
        v5 = 1;
        goto L_0060;
        v5 = 0;
        if (v5 == null) goto L_0090;
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v14 = result;
        v10 = 3;
        v11 = 0;
        v12 = 0;
        v13 = 0;
        v6 = v14;
        v8 = v14;
        result = android.view.MotionEvent.obtain(v6, v7, v8, v9, v10, v11, v12, v13); // android.view.MotionEvent
        v6 = result;
        v7 = v0.mSrc; // android.view.View
        // virtual: android.view.View.onTouchEvent -> boolean
        result = android.view.View.onTouchEvent(v7, v6);
        android.view.MotionEvent.recycle(v6);
        v0.mForwarding = v5; // boolean
        if (v5 != null) goto L_00a0;
        if (v2 == null) goto L_009e;
        goto L_00a0;
        v3 = 0;
        return v3;
    }

    public boolean onItemRangeInserted(int p0, int p1) {
        v0 = this;
        v1 = p0;
        return;
    }

    public boolean onItemRangeMoved(int p0, int p1, int p2) {
        v2 = this;
        v3 = p0;
        v0 = 0;
        v2.mForwarding = v0; // boolean
        v0 = -1;
        v2.mActivePointerId = v0; // int
        v0 = v2.mDisallowIntercept; // java.lang.Runnable
        if (v0 == null) goto L_0026;
        v1 = v2.mSrc; // android.view.View
        // virtual: android.view.View.removeCallbacks -> boolean
        result = android.view.View.removeCallbacks(v1, v0);
        return;
    }

}

// --- Inner/Anonymous class: ForwardingListener$DisallowIntercept ---
// Decompiled from: Landroidx/appcompat/widget/ForwardingListener$DisallowIntercept;
 class ForwardingListener$DisallowIntercept implements java.lang.Runnable {


    // --- Instance Fields ---
    final androidx.appcompat.widget.ForwardingListener this$0;

     void DisallowIntercept(androidx.appcompat.widget.ForwardingListener p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.appcompat.widget.ForwardingListener
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void offsetPositionsForRemovingLaidOutOrNewView(int p0, int p1) {
        v2 = this;
        v0 = v2.this$0; // androidx.appcompat.widget.ForwardingListener
        v0 = v0.mSrc; // android.view.View
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v0 = result;
        if (v0 == null) goto L_0020;
        v1 = 1;
        android.view.ViewParent.requestDisallowInterceptTouchEvent(v0, v1);
        return;
    }

}

// --- Inner/Anonymous class: ForwardingListener$TriggerLongPress ---
// Decompiled from: Landroidx/appcompat/widget/ForwardingListener$TriggerLongPress;
 class ForwardingListener$TriggerLongPress implements java.lang.Runnable {


    // --- Instance Fields ---
    final androidx.appcompat.widget.ForwardingListener this$0;

     void TriggerLongPress(androidx.appcompat.widget.ForwardingListener p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.appcompat.widget.ForwardingListener
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public java.lang.String cmdToString() {
        v1 = this;
        v0 = v1.this$0; // androidx.appcompat.widget.ForwardingListener
        androidx.appcompat.widget.ForwardingListener.onLongPress(v0);
        return;
    }

}
