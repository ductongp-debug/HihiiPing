package androidx.core.view;

// Decompiled from: Landroidx/core/view/MotionEventCompat;
public final class MotionEventCompat {

    // --- Static Fields ---
    public static final int ACTION_HOVER_ENTER;
    public static final int ACTION_HOVER_EXIT;
    public static final int ACTION_HOVER_MOVE;
    public static final int ACTION_MASK;
    public static final int ACTION_POINTER_DOWN;
    public static final int ACTION_POINTER_INDEX_MASK;
    public static final int ACTION_POINTER_INDEX_SHIFT;
    public static final int ACTION_POINTER_UP;
    public static final int ACTION_SCROLL;
    public static final int AXIS_BRAKE;
    public static final int AXIS_DISTANCE;
    public static final int AXIS_GAS;
    public static final int AXIS_GENERIC_1;
    public static final int AXIS_GENERIC_10;
    public static final int AXIS_GENERIC_11;
    public static final int AXIS_GENERIC_12;
    public static final int AXIS_GENERIC_13;
    public static final int AXIS_GENERIC_14;
    public static final int AXIS_GENERIC_15;
    public static final int AXIS_GENERIC_16;
    public static final int AXIS_GENERIC_2;
    public static final int AXIS_GENERIC_3;
    public static final int AXIS_GENERIC_4;
    public static final int AXIS_GENERIC_5;
    public static final int AXIS_GENERIC_6;
    public static final int AXIS_GENERIC_7;
    public static final int AXIS_GENERIC_8;
    public static final int AXIS_GENERIC_9;
    public static final int AXIS_HAT_X;
    public static final int AXIS_HAT_Y;
    public static final int AXIS_HSCROLL;
    public static final int AXIS_LTRIGGER;
    public static final int AXIS_ORIENTATION;
    public static final int AXIS_PRESSURE;
    public static final int AXIS_RELATIVE_X;
    public static final int AXIS_RELATIVE_Y;
    public static final int AXIS_RTRIGGER;
    public static final int AXIS_RUDDER;
    public static final int AXIS_RX;
    public static final int AXIS_RY;
    public static final int AXIS_RZ;
    public static final int AXIS_SCROLL;
    public static final int AXIS_SIZE;
    public static final int AXIS_THROTTLE;
    public static final int AXIS_TILT;
    public static final int AXIS_TOOL_MAJOR;
    public static final int AXIS_TOOL_MINOR;
    public static final int AXIS_TOUCH_MAJOR;
    public static final int AXIS_TOUCH_MINOR;
    public static final int AXIS_VSCROLL;
    public static final int AXIS_WHEEL;
    public static final int AXIS_X;
    public static final int AXIS_Y;
    public static final int AXIS_Z;
    public static final int BUTTON_PRIMARY;

    private void MotionEventCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static int findPointerIndex(android.view.MotionEvent p0, int p1) {
        v1 = p0;
        v2 = p1;
        // virtual: android.view.MotionEvent.findPointerIndex -> int
        result = android.view.MotionEvent.findPointerIndex(v1, v2);
        v0 = result;
        return v0;
    }

    public static int getActionIndex(android.view.MotionEvent p0) {
        v1 = p0;
        // virtual: android.view.MotionEvent.getActionIndex -> int
        result = android.view.MotionEvent.getActionIndex(v1);
        v0 = result;
        return v0;
    }

    public static int getActionMasked(android.view.MotionEvent p0) {
        v1 = p0;
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v1);
        v0 = result;
        return v0;
    }

    public static float getAxisValue(android.view.MotionEvent p0, int p1) {
        v1 = p0;
        v2 = p1;
        // virtual: android.view.MotionEvent.getAxisValue -> float
        result = android.view.MotionEvent.getAxisValue(v1, v2);
        v0 = result;
        return v0;
    }

    public static float getAxisValue(android.view.MotionEvent p0, int p1, int p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        // virtual: android.view.MotionEvent.getAxisValue -> float
        result = android.view.MotionEvent.getAxisValue(v1, v2, v3);
        v0 = result;
        return v0;
    }

    public static int getButtonState(android.view.MotionEvent p0) {
        v1 = p0;
        // virtual: android.view.MotionEvent.getButtonState -> int
        result = android.view.MotionEvent.getButtonState(v1);
        v0 = result;
        return v0;
    }

    public static int getPointerCount(android.view.MotionEvent p0) {
        v1 = p0;
        // virtual: android.view.MotionEvent.getPointerCount -> int
        result = android.view.MotionEvent.getPointerCount(v1);
        v0 = result;
        return v0;
    }

    public static int getPointerId(android.view.MotionEvent p0, int p1) {
        v1 = p0;
        v2 = p1;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v1, v2);
        v0 = result;
        return v0;
    }

    public static int getSource(android.view.MotionEvent p0) {
        v1 = p0;
        // virtual: android.view.MotionEvent.getSource -> int
        result = android.view.MotionEvent.getSource(v1);
        v0 = result;
        return v0;
    }

    public static float getX(android.view.MotionEvent p0, int p1) {
        v1 = p0;
        v2 = p1;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v1, v2);
        v0 = result;
        return v0;
    }

    public static float getY(android.view.MotionEvent p0, int p1) {
        v1 = p0;
        v2 = p1;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v1, v2);
        v0 = result;
        return v0;
    }

    public static boolean isFromSource(android.view.MotionEvent p0, int p1) {
        v1 = p0;
        v2 = p1;
        // virtual: android.view.MotionEvent.getSource -> int
        result = android.view.MotionEvent.getSource(v1);
        v0 = result;
        v0 &= v2;
        if (v0 != v2) goto L_001a;
        v0 = 1;
        goto L_001c;
        v0 = 0;
        return v0;
    }

}
