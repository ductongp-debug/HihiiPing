package androidx.core.view;

// Decompiled from: Landroidx/core/view/DisplayCutoutCompat;
public final class DisplayCutoutCompat {


    // --- Instance Fields ---
    private final java.lang.Object mDisplayCutout;

    public void DisplayCutoutCompat(android.graphics.Rect p0, java.util.List p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0024;
        v0 = new android.view.DisplayCutout();
        v0 = /* new android.view.DisplayCutout(v3, v4); */ android.view.DisplayCutout.<init>(v0, v3, v4);
        goto L_0026;
        v0 = 0;
        v2 = /* new androidx.core.view.DisplayCutoutCompat(v0); */ androidx.core.view.DisplayCutoutCompat.<init>(v2, v0);
        return;
    }

    private void DisplayCutoutCompat(java.lang.Object p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mDisplayCutout = v1; // java.lang.Object
        return;
    }

    static androidx.core.view.DisplayCutoutCompat wrap(java.lang.Object p0) {
        v1 = p0;
        if (v1 != null) goto L_000c;
        v0 = 0;
        goto L_0016;
        v0 = new androidx.core.view.DisplayCutoutCompat();
        v0 = /* new androidx.core.view.DisplayCutoutCompat(v1); */ androidx.core.view.DisplayCutoutCompat.<init>(v0, v1);
        return v0;
    }

    public void DisplayCutoutCompat(com.hihidev.dev.LoginActivity$13 p0) {
        v4 = this;
        v5 = p0;
        v0 = 1;
        if (v4 != v5) goto L_0010;
        return v0;
        v1 = 0;
        if (v5 == null) goto L_0056;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v4);
        v2 = result;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v5);
        v3 = result;
        if (v2 == v3) goto L_002c;
        goto L_0056;
        v2 = v5;
        v2 = (androidx.core.view.DisplayCutoutCompat) v0;
        v3 = v4.mDisplayCutout; // java.lang.Object
        if (v3 != null) goto L_0048;
        v3 = v2.mDisplayCutout; // java.lang.Object
        if (v3 != null) goto L_0044;
        goto L_0054;
        v0 = 0;
        goto L_0054;
        v0 = v2.mDisplayCutout; // java.lang.Object
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v3, v0);
        v0 = result;
        return v0;
        return v1;
    }

    public void run() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0022;
        v0 = v2.mDisplayCutout; // java.lang.Object
        v0 = (android.view.DisplayCutout) v0;
        // virtual: android.view.DisplayCutout.getBoundingRects -> java.util.List
        result = android.view.DisplayCutout.getBoundingRects(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void DisplayCutoutCompat(com.hihidev.dev.LoginActivity p0, android.widget.Button p1, android.widget.LinearLayout p2, android.widget.TextView p3, int p4, java.lang.String p5, android.widget.ProgressBar p6) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0022;
        v0 = v2.mDisplayCutout; // java.lang.Object
        v0 = (android.view.DisplayCutout) v0;
        // virtual: android.view.DisplayCutout.getSafeInsetBottom -> int
        result = android.view.DisplayCutout.getSafeInsetBottom(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void onClick(android.view.View p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0022;
        v0 = v2.mDisplayCutout; // java.lang.Object
        v0 = (android.view.DisplayCutout) v0;
        // virtual: android.view.DisplayCutout.getSafeInsetLeft -> int
        result = android.view.DisplayCutout.getSafeInsetLeft(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void DisplayCutoutCompat(com.hihidev.dev.LoginActivity p0, java.lang.String p1) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0022;
        v0 = v2.mDisplayCutout; // java.lang.Object
        v0 = (android.view.DisplayCutout) v0;
        // virtual: android.view.DisplayCutout.getSafeInsetRight -> int
        result = android.view.DisplayCutout.getSafeInsetRight(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void onClick(android.content.DialogInterface p0, int p1) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0022;
        v0 = v2.mDisplayCutout; // java.lang.Object
        v0 = (android.view.DisplayCutout) v0;
        // virtual: android.view.DisplayCutout.getSafeInsetTop -> int
        result = android.view.DisplayCutout.getSafeInsetTop(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void DisplayCutoutCompat(com.hihidev.dev.LoginActivity p0, android.content.Context p1) {
        v1 = this;
        v0 = v1.mDisplayCutout; // java.lang.Object
        if (v0 != null) goto L_0010;
        v0 = 0;
        goto L_0018;
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v0);
        v0 = result;
        return v0;
    }

    public int getHeight() {
        v2 = this;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "DisplayCutoutCompat{";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mDisplayCutout; // java.lang.Object
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = "}";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        return v0;
    }

}
