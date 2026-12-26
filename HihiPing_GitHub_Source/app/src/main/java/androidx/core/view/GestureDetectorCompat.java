package androidx.core.view;

// Decompiled from: Landroidx/core/view/GestureDetectorCompat;
public final class GestureDetectorCompat {


    // --- Instance Fields ---
    private final androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImpl mImpl;

    public void GestureDetectorCompat(android.content.Context p0, android.view.GestureDetector$OnGestureListener p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new androidx.core.view.GestureDetectorCompat(v2, v3, v0); */ androidx.core.view.GestureDetectorCompat.<init>(v1, v2, v3, v0);
        return;
    }

    public void GestureDetectorCompat(android.content.Context p0, android.view.GestureDetector$OnGestureListener p1, android.os.Handler p2) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 <= v1) goto L_0032;
        v0 = new androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImplJellybeanMr2();
        v0 = /* new androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImplJellybeanMr2(v3, v4, v5); */ androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImplJellybeanMr2.<init>(v0, v3, v4, v5);
        v2.mImpl = v0; // androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImpl
        goto L_0040;
        v0 = new androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImplBase();
        v0 = /* new androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImplBase(v3, v4, v5); */ androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImplBase.<init>(v0, v3, v4, v5);
        v2.mImpl = v0; // androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImpl
        return;
    }

    public void GestureDetectorCompat(com.hihidev.dev.LoginActivity p0, android.content.Context p1) {
        v1 = this;
        v0 = v1.mImpl; // androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImpl
        // interface: androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImpl.isLongpressEnabled -> boolean
        result = androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImpl.isLongpressEnabled(v0);
        v0 = result;
        return v0;
    }

    public void onDraw(android.graphics.Canvas p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mImpl; // androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImpl
        // interface: androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImpl.onTouchEvent -> boolean
        result = androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImpl.onTouchEvent(v0, v2);
        v0 = result;
        return v0;
    }

    public void onSizeChanged(int p0, int p1, int p2, int p3) {
        v1 = this;
        v2 = p0;
        v0 = v1.mImpl; // androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImpl
        androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImpl.setIsLongpressEnabled(v0, v2);
        return;
    }

    public void GestureDetectorCompat(com.hihidev.dev.LoginActivity p0, android.content.Context p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mImpl; // androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImpl
        androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImpl.setOnDoubleTapListener(v0, v2);
        return;
    }

}
