package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/TooltipCompatHandler;
 class TooltipCompatHandler implements android.view.View$OnLongClickListener, android.view.View$OnHoverListener, android.view.View$OnAttachStateChangeListener {

    // --- Static Fields ---
    private static final long HOVER_HIDE_TIMEOUT_MS;
    private static final long HOVER_HIDE_TIMEOUT_SHORT_MS;
    private static final long LONG_CLICK_HIDE_TIMEOUT_MS;
    private static java.lang.String TAG;
    private static androidx.appcompat.widget.TooltipCompatHandler sActiveHandler;
    private static androidx.appcompat.widget.TooltipCompatHandler sPendingHandler;

    // --- Instance Fields ---
    private final android.view.View mAnchor;
    private int mAnchorX;
    private int mAnchorY;
    private boolean mFromTouch;
    private final java.lang.Runnable mHideRunnable;
    private final int mHoverSlop;
    private androidx.appcompat.widget.TooltipPopup mPopup;
    private final java.lang.Runnable mShowRunnable;
    private final java.lang.CharSequence mTooltipText;

    static {
        v0 = "TooltipCompatHandler";
        androidx.appcompat.widget.TooltipCompatHandler.TAG = v0; // static java.lang.String
        return;
    }

    private void TooltipCompatHandler(android.view.View p0, java.lang.CharSequence p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new androidx.appcompat.widget.TooltipCompatHandler$1();
        v0 = /* new androidx.appcompat.widget.TooltipCompatHandler$1(v1); */ androidx.appcompat.widget.TooltipCompatHandler$1.<init>(v0, v1);
        v1.mShowRunnable = v0; // java.lang.Runnable
        v0 = new androidx.appcompat.widget.TooltipCompatHandler$2();
        v0 = /* new androidx.appcompat.widget.TooltipCompatHandler$2(v1); */ androidx.appcompat.widget.TooltipCompatHandler$2.<init>(v0, v1);
        v1.mHideRunnable = v0; // java.lang.Runnable
        v1.mAnchor = v2; // android.view.View
        v1.mTooltipText = v3; // java.lang.CharSequence
        // virtual: android.view.View.getContext -> android.content.Context
        result = android.view.View.getContext(v2);
        v0 = result;
        // static: android.view.ViewConfiguration.get -> android.view.ViewConfiguration
        result = android.view.ViewConfiguration.get(v0);
        v0 = result;
        // static: androidx.core.view.ViewConfigurationCompat.getScaledHoverSlop -> int
        result = androidx.core.view.ViewConfigurationCompat.getScaledHoverSlop(v0);
        v0 = result;
        v1.mHoverSlop = v0; // int
        androidx.appcompat.widget.TooltipCompatHandler.clearAnchorPos(v1);
        android.view.View.setOnLongClickListener(v2, v1);
        android.view.View.setOnHoverListener(v2, v1);
        return;
    }

    private void cancelPendingShow() {
        v2 = this;
        v0 = v2.mAnchor; // android.view.View
        v1 = v2.mShowRunnable; // java.lang.Runnable
        // virtual: android.view.View.removeCallbacks -> boolean
        result = android.view.View.removeCallbacks(v0, v1);
        return;
    }

    private void clearAnchorPos() {
        v1 = this;
        v0 = 2147483647;
        v1.mAnchorX = v0; // int
        v1.mAnchorY = v0; // int
        return;
    }

    private void scheduleShow() {
        v4 = this;
        v0 = v4.mAnchor; // android.view.View
        v1 = v4.mShowRunnable; // java.lang.Runnable
        // static: android.view.ViewConfiguration.getLongPressTimeout -> int
        result = android.view.ViewConfiguration.getLongPressTimeout();
        v2 = result;
        v2 = (long) v2;
        // virtual: android.view.View.postDelayed -> boolean
        result = android.view.View.postDelayed(v0, v1, v2, v3);
        return;
    }

    private static void setPendingHandler(androidx.appcompat.widget.TooltipCompatHandler p0) {
        v1 = p0;
        v0 = androidx.appcompat.widget.TooltipCompatHandler.sPendingHandler; // static androidx.appcompat.widget.TooltipCompatHandler
        if (v0 == null) goto L_0012;
        androidx.appcompat.widget.TooltipCompatHandler.cancelPendingShow(v0);
        androidx.appcompat.widget.TooltipCompatHandler.sPendingHandler = v1; // static androidx.appcompat.widget.TooltipCompatHandler
        if (v1 == null) goto L_0020;
        androidx.appcompat.widget.TooltipCompatHandler.scheduleShow(v1);
        return;
    }

    public static void setTooltipText(android.view.View p0, java.lang.CharSequence p1) {
        v3 = p0;
        v4 = p1;
        v0 = androidx.appcompat.widget.TooltipCompatHandler.sPendingHandler; // static androidx.appcompat.widget.TooltipCompatHandler
        v1 = 0;
        if (v0 == null) goto L_0020;
        v0 = v0.mAnchor; // android.view.View
        if (v0 != v3) goto L_0020;
        androidx.appcompat.widget.TooltipCompatHandler.setPendingHandler(v1);
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v4);
        v0 = result;
        if (v0 == null) goto L_0058;
        v0 = androidx.appcompat.widget.TooltipCompatHandler.sActiveHandler; // static androidx.appcompat.widget.TooltipCompatHandler
        if (v0 == null) goto L_0042;
        v2 = v0.mAnchor; // android.view.View
        if (v2 != v3) goto L_0042;
        androidx.appcompat.widget.TooltipCompatHandler.hide(v0);
        android.view.View.setOnLongClickListener(v3, v1);
        v0 = 0;
        android.view.View.setLongClickable(v3, v0);
        android.view.View.setOnHoverListener(v3, v1);
        goto L_0062;
        v0 = new androidx.appcompat.widget.TooltipCompatHandler();
        v0 = /* new androidx.appcompat.widget.TooltipCompatHandler(v3, v4); */ androidx.appcompat.widget.TooltipCompatHandler.<init>(v0, v3, v4);
        return;
    }

    private boolean updateAnchorPos(android.view.MotionEvent p0) {
        v4 = this;
        v5 = p0;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v5);
        v0 = result;
        v0 = (int) v0;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v5);
        v1 = result;
        v1 = (int) v1;
        v2 = v4.mAnchorX; // int
        v2 = v0 - v2;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v2);
        v2 = result;
        v3 = v4.mHoverSlop; // int
        if (v2 > v3) goto L_0050;
        v2 = v4.mAnchorY; // int
        v2 = v1 - v2;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v2);
        v2 = result;
        v3 = v4.mHoverSlop; // int
        if (v2 > v3) goto L_0050;
        v2 = 0;
        return v2;
        v4.mAnchorX = v0; // int
        v4.mAnchorY = v1; // int
        v2 = 1;
        return v2;
    }

     boolean isSlideable() {
        v3 = this;
        v0 = androidx.appcompat.widget.TooltipCompatHandler.sActiveHandler; // static androidx.appcompat.widget.TooltipCompatHandler
        v1 = 0;
        if (v0 != v3) goto L_0048;
        androidx.appcompat.widget.TooltipCompatHandler.sActiveHandler = v1; // static androidx.appcompat.widget.TooltipCompatHandler
        v0 = v3.mPopup; // androidx.appcompat.widget.TooltipPopup
        if (v0 == null) goto L_0036;
        androidx.appcompat.widget.TooltipPopup.hide(v0);
        v3.mPopup = v1; // androidx.appcompat.widget.TooltipPopup
        androidx.appcompat.widget.TooltipCompatHandler.clearAnchorPos(v3);
        v0 = v3.mAnchor; // android.view.View
        android.view.View.removeOnAttachStateChangeListener(v0, v3);
        goto L_0048;
        v0 = "TooltipCompatHandler";
        v2 = "sActiveHandler.mPopup == null";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v0, v2);
        v0 = androidx.appcompat.widget.TooltipCompatHandler.sPendingHandler; // static androidx.appcompat.widget.TooltipCompatHandler
        if (v0 != v3) goto L_0056;
        androidx.appcompat.widget.TooltipCompatHandler.setPendingHandler(v1);
        v0 = v3.mAnchor; // android.view.View
        v1 = v3.mHideRunnable; // java.lang.Runnable
        // virtual: android.view.View.removeCallbacks -> boolean
        result = android.view.View.removeCallbacks(v0, v1);
        return;
    }

    public void onAttachedToWindow() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.mPopup; // androidx.appcompat.widget.TooltipPopup
        v1 = 0;
        if (v0 == null) goto L_0020;
        v0 = v3.mFromTouch; // boolean
        if (v0 == null) goto L_0020;
        return v1;
        v0 = v3.mAnchor; // android.view.View
        // virtual: android.view.View.getContext -> android.content.Context
        result = android.view.View.getContext(v0);
        v0 = result;
        v2 = "accessibility";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v0, v2);
        v0 = result;
        v0 = (android.view.accessibility.AccessibilityManager) v0;
        // virtual: android.view.accessibility.AccessibilityManager.isEnabled -> boolean
        result = android.view.accessibility.AccessibilityManager.isEnabled(v0);
        v2 = result;
        if (v2 == null) goto L_0058;
        // virtual: android.view.accessibility.AccessibilityManager.isTouchExplorationEnabled -> boolean
        result = android.view.accessibility.AccessibilityManager.isTouchExplorationEnabled(v0);
        v2 = result;
        if (v2 == null) goto L_0058;
        return v1;
        // virtual: android.view.MotionEvent.getAction -> int
        result = android.view.MotionEvent.getAction(v5);
        v2 = result;
        switch (v2) { /* packed/sparse-switch */ }
        goto L_00a0;
        androidx.appcompat.widget.TooltipCompatHandler.clearAnchorPos(v3);
        androidx.appcompat.widget.TooltipCompatHandler.hide(v3);
        goto L_00a0;
        v2 = v3.mAnchor; // android.view.View
        // virtual: android.view.View.isEnabled -> boolean
        result = android.view.View.isEnabled(v2);
        v2 = result;
        if (v2 == null) goto L_00a0;
        v2 = v3.mPopup; // androidx.appcompat.widget.TooltipPopup
        if (v2 != null) goto L_00a0;
        // direct: androidx.appcompat.widget.TooltipCompatHandler.updateAnchorPos -> boolean
        result = androidx.appcompat.widget.TooltipCompatHandler.updateAnchorPos(v3, v5);
        v2 = result;
        if (v2 == null) goto L_00a0;
        androidx.appcompat.widget.TooltipCompatHandler.setPendingHandler(v3);
        return v1;
        v0 = v7;
        v0 = result;
        v0 = result;
        v0 = v0;
    }

    public void onDetachedFromWindow() {
        v1 = this;
        v2 = v7;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v2);
        v0 = result;
        v0 = v0 / 2;
        v1.mAnchorX = v0; // int
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v2);
        v0 = result;
        v0 = v0 / 2;
        v1.mAnchorY = v0; // int
        v0 = 1;
        androidx.appcompat.widget.TooltipCompatHandler.show(v1, v0);
        return v0;
    }

    public boolean onInterceptTouchEvent(android.view.MotionEvent p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
        v0 = this;
        v1 = p0;
        androidx.appcompat.widget.TooltipCompatHandler.hide(v0);
        return;
    }

     android.os.Parcelable onSaveInstanceState() {
        v7 = this;
        v8 = v13;
        v0 = v7.mAnchor; // android.view.View
        // static: androidx.core.view.ViewCompat.isAttachedToWindow -> boolean
        result = androidx.core.view.ViewCompat.isAttachedToWindow(v0);
        v0 = result;
        if (v0 != null) goto L_001a;
        return;
        v0 = 0;
        androidx.appcompat.widget.TooltipCompatHandler.setPendingHandler(v0);
        v0 = androidx.appcompat.widget.TooltipCompatHandler.sActiveHandler; // static androidx.appcompat.widget.TooltipCompatHandler
        if (v0 == null) goto L_0030;
        androidx.appcompat.widget.TooltipCompatHandler.hide(v0);
        androidx.appcompat.widget.TooltipCompatHandler.sActiveHandler = v7; // static androidx.appcompat.widget.TooltipCompatHandler
        v7.mFromTouch = v8; // boolean
        v1 = new androidx.appcompat.widget.TooltipPopup();
        v0 = v7.mAnchor; // android.view.View
        // virtual: android.view.View.getContext -> android.content.Context
        result = android.view.View.getContext(v0);
        v0 = result;
        v1 = /* new androidx.appcompat.widget.TooltipPopup(v0); */ androidx.appcompat.widget.TooltipPopup.<init>(v1, v0);
        v7.mPopup = v1; // androidx.appcompat.widget.TooltipPopup
        v2 = v7.mAnchor; // android.view.View
        v3 = v7.mAnchorX; // int
        v4 = v7.mAnchorY; // int
        v5 = v7.mFromTouch; // boolean
        v6 = v7.mTooltipText; // java.lang.CharSequence
        androidx.appcompat.widget.TooltipPopup.show(v1, v2, v3, v4, v5, v6);
        v0 = v7.mAnchor; // android.view.View
        android.view.View.addOnAttachStateChangeListener(v0, v7);
        v0 = v7.mFromTouch; // boolean
        if (v0 == null) goto L_0084;
        v0 = 2500L;
        goto L_00ba;
        v0 = v7.mAnchor; // android.view.View
        // static: androidx.core.view.ViewCompat.getWindowSystemUiVisibility -> int
        result = androidx.core.view.ViewCompat.getWindowSystemUiVisibility(v0);
        v0 = result;
        v1 = 1;
        v0 &= v1;
        if (v0 != v1) goto L_00aa;
        v0 = 3000L;
        // static: android.view.ViewConfiguration.getLongPressTimeout -> int
        result = android.view.ViewConfiguration.getLongPressTimeout();
        v2 = result;
        v2 = (long) v2;
        v0 -= v2;
        goto L_00ba;
        v0 = 15000L;
        // static: android.view.ViewConfiguration.getLongPressTimeout -> int
        result = android.view.ViewConfiguration.getLongPressTimeout();
        v2 = result;
        v2 = (long) v2;
        v0 -= v2;
        v2 = v7.mAnchor; // android.view.View
        v3 = v7.mHideRunnable; // java.lang.Runnable
        // virtual: android.view.View.removeCallbacks -> boolean
        result = android.view.View.removeCallbacks(v2, v3);
        v2 = v7.mAnchor; // android.view.View
        v3 = v7.mHideRunnable; // java.lang.Runnable
        // virtual: android.view.View.postDelayed -> boolean
        result = android.view.View.postDelayed(v2, v3, v0, v1);
        return;
    }

}
