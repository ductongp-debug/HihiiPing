package androidx.core.view;

// Decompiled from: Landroidx/core/view/ScaleGestureDetectorCompat;
public final class ScaleGestureDetectorCompat {


    private void ScaleGestureDetectorCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static boolean isQuickScaleEnabled(android.view.ScaleGestureDetector p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.ScaleGestureDetector.isQuickScaleEnabled -> boolean
        result = android.view.ScaleGestureDetector.isQuickScaleEnabled(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static boolean isQuickScaleEnabled(java.lang.Object p0) {
        v1 = p0;
        v0 = v1;
        v0 = (android.view.ScaleGestureDetector) v0;
        // static: androidx.core.view.ScaleGestureDetectorCompat.isQuickScaleEnabled -> boolean
        result = androidx.core.view.ScaleGestureDetectorCompat.isQuickScaleEnabled(v0);
        v0 = result;
        return v0;
    }

    public static void setQuickScaleEnabled(android.view.ScaleGestureDetector p0, boolean p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001a;
        android.view.ScaleGestureDetector.setQuickScaleEnabled(v2, v3);
        return;
    }

    public static void setQuickScaleEnabled(java.lang.Object p0, boolean p1) {
        v1 = p0;
        v2 = p1;
        v0 = v1;
        v0 = (android.view.ScaleGestureDetector) v0;
        androidx.core.view.ScaleGestureDetectorCompat.setQuickScaleEnabled(v0, v2);
        return;
    }

}
