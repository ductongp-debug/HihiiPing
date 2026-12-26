package androidx.core.view;

// Decompiled from: Landroidx/core/view/GravityCompat;
public final class GravityCompat {

    // --- Static Fields ---
    public static final int END;
    public static final int RELATIVE_HORIZONTAL_GRAVITY_MASK;
    public static final int RELATIVE_LAYOUT_DIRECTION;
    public static final int START;

    private void GravityCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void apply(int p0, int p1, int p2, android.graphics.Rect p3, int p4, int p5, android.graphics.Rect p6, int p7) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v7 = p5;
        v8 = p6;
        v9 = p7;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_0034;
        android.view.Gravity.apply(v2, v3, v4, v5, v6, v7, v8, v9);
        goto L_003a;
        android.view.Gravity.apply(v2, v3, v4, v5, v6, v7, v8);
        return;
    }

    public static void apply(int p0, int p1, int p2, android.graphics.Rect p3, android.graphics.Rect p4, int p5) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v7 = p5;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_002c;
        android.view.Gravity.apply(v2, v3, v4, v5, v6, v7);
        goto L_0032;
        android.view.Gravity.apply(v2, v3, v4, v5, v6);
        return;
    }

    public static void applyDisplay(int p0, android.graphics.Rect p1, android.graphics.Rect p2, int p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_0024;
        android.view.Gravity.applyDisplay(v2, v3, v4, v5);
        goto L_002a;
        android.view.Gravity.applyDisplay(v2, v3, v4);
        return;
    }

    public static int getAbsoluteGravity(int p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001e;
        // static: android.view.Gravity.getAbsoluteGravity -> int
        result = android.view.Gravity.getAbsoluteGravity(v2, v3);
        v0 = result;
        return v0;
        v0 = -8388609;
        v0 &= v2;
        return v0;
    }

}
