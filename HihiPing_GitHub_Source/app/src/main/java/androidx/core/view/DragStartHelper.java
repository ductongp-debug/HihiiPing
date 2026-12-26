package androidx.core.view;

// Decompiled from: Landroidx/core/view/DragStartHelper;
public class DragStartHelper {


    // --- Instance Fields ---
    private boolean mDragging;
    private int mLastTouchX;
    private int mLastTouchY;
    private final androidx.core.view.DragStartHelper$OnDragStartListener mListener;
    private final android.view.View$OnLongClickListener mLongClickListener;
    private final android.view.View$OnTouchListener mTouchListener;
    private final android.view.View mView;

    public void DragStartHelper(android.view.View p0, androidx.core.view.DragStartHelper$OnDragStartListener p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new androidx.core.view.DragStartHelper$1();
        v0 = /* new androidx.core.view.DragStartHelper$1(v1); */ androidx.core.view.DragStartHelper$1.<init>(v0, v1);
        v1.mLongClickListener = v0; // android.view.View$OnLongClickListener
        v0 = new androidx.core.view.DragStartHelper$2();
        v0 = /* new androidx.core.view.DragStartHelper$2(v1); */ androidx.core.view.DragStartHelper$2.<init>(v0, v1);
        v1.mTouchListener = v0; // android.view.View$OnTouchListener
        v1.mView = v2; // android.view.View
        v1.mListener = v3; // androidx.core.view.DragStartHelper$OnDragStartListener
        return;
    }

    public void run() {
        v2 = this;
        v0 = v2.mView; // android.view.View
        v1 = v2.mLongClickListener; // android.view.View$OnLongClickListener
        android.view.View.setOnLongClickListener(v0, v1);
        v0 = v2.mView; // android.view.View
        v1 = v2.mTouchListener; // android.view.View$OnTouchListener
        android.view.View.setOnTouchListener(v0, v1);
        return;
    }

    public void DragStartHelper(com.hihidev.dev.LoginActivity p0) {
        v2 = this;
        v0 = v2.mView; // android.view.View
        v1 = 0;
        android.view.View.setOnLongClickListener(v0, v1);
        v0 = v2.mView; // android.view.View
        android.view.View.setOnTouchListener(v0, v1);
        return;
    }

    public void onClick(android.view.View p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mLastTouchX; // int
        v1 = v2.mLastTouchY; // int
        android.graphics.Point.set(v3, v0, v1);
        return;
    }

    public void DragStartHelper(com.hihidev.dev.LoginActivity$22 p0, android.view.View p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mListener; // androidx.core.view.DragStartHelper$OnDragStartListener
        // interface: androidx.core.view.DragStartHelper$OnDragStartListener.onDragStart -> boolean
        result = androidx.core.view.DragStartHelper$OnDragStartListener.onDragStart(v0, v2, v1);
        v0 = result;
        return v0;
    }

    public void run() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v6);
        v0 = result;
        v0 = (int) v0;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v6);
        v1 = result;
        v1 = (int) v1;
        // virtual: android.view.MotionEvent.getAction -> int
        result = android.view.MotionEvent.getAction(v6);
        v2 = result;
        v3 = 0;
        switch (v2) { /* packed/sparse-switch */ }
        goto L_009a;
        v2 = 8194;
        // static: androidx.core.view.MotionEventCompat.isFromSource -> boolean
        result = androidx.core.view.MotionEventCompat.isFromSource(v6, v2);
        v2 = result;
        if (v2 == null) goto L_009a;
        // virtual: android.view.MotionEvent.getButtonState -> int
        result = android.view.MotionEvent.getButtonState(v6);
        v2 = result;
        v2 = v2 & 1;
        if (v2 != null) goto L_0054;
        goto L_009a;
        v2 = v4.mDragging; // boolean
        if (v2 == null) goto L_005e;
        goto L_009a;
        v2 = v4.mLastTouchX; // int
        if (v2 != v0) goto L_0070;
        v2 = v4.mLastTouchY; // int
        if (v2 != v1) goto L_0070;
        goto L_009a;
        v4.mLastTouchX = v0; // int
        v4.mLastTouchY = v1; // int
        v2 = v4.mListener; // androidx.core.view.DragStartHelper$OnDragStartListener
        // interface: androidx.core.view.DragStartHelper$OnDragStartListener.onDragStart -> boolean
        result = androidx.core.view.DragStartHelper$OnDragStartListener.onDragStart(v2, v5, v4);
        v2 = result;
        v4.mDragging = v2; // boolean
        return v2;
        v4.mDragging = v3; // boolean
        goto L_009a;
        v4.mLastTouchX = v0; // int
        v4.mLastTouchY = v1; // int
        return v3;
        v0 = v0;
        if (v0 != v0) goto L_00a4;
        v0 = cmpg-double(v0, v0);
        v0 = v0;
        v0 = cmpg-double(v0, v0);
    }

}
