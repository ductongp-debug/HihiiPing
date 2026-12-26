package androidx.core.view;

// Decompiled from: Landroidx/core/view/MarginLayoutParamsCompat;
public final class MarginLayoutParamsCompat {


    private void MarginLayoutParamsCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static int getLayoutDirection(android.view.ViewGroup$MarginLayoutParams p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.ViewGroup$MarginLayoutParams.getLayoutDirection -> int
        result = android.view.ViewGroup$MarginLayoutParams.getLayoutDirection(v2);
        v0 = result;
        goto L_001c;
        v0 = 0;
        if (v0 == null) goto L_0028;
        v1 = 1;
        if (v0 == v1) goto L_0028;
        v0 = 0;
        return v0;
    }

    public static int getMarginEnd(android.view.ViewGroup$MarginLayoutParams p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.ViewGroup$MarginLayoutParams.getMarginEnd -> int
        result = android.view.ViewGroup$MarginLayoutParams.getMarginEnd(v2);
        v0 = result;
        return v0;
        v0 = v2.rightMargin; // int
        return v0;
    }

    public static int getMarginStart(android.view.ViewGroup$MarginLayoutParams p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.ViewGroup$MarginLayoutParams.getMarginStart -> int
        result = android.view.ViewGroup$MarginLayoutParams.getMarginStart(v2);
        v0 = result;
        return v0;
        v0 = v2.leftMargin; // int
        return v0;
    }

    public static boolean isMarginRelative(android.view.ViewGroup$MarginLayoutParams p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001a;
        // virtual: android.view.ViewGroup$MarginLayoutParams.isMarginRelative -> boolean
        result = android.view.ViewGroup$MarginLayoutParams.isMarginRelative(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static void resolveLayoutDirection(android.view.ViewGroup$MarginLayoutParams p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001a;
        android.view.ViewGroup$MarginLayoutParams.resolveLayoutDirection(v2, v3);
        return;
    }

    public static void setLayoutDirection(android.view.ViewGroup$MarginLayoutParams p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001a;
        android.view.ViewGroup$MarginLayoutParams.setLayoutDirection(v2, v3);
        return;
    }

    public static void setMarginEnd(android.view.ViewGroup$MarginLayoutParams p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001c;
        android.view.ViewGroup$MarginLayoutParams.setMarginEnd(v2, v3);
        goto L_0020;
        v2.rightMargin = v3; // int
        return;
    }

    public static void setMarginStart(android.view.ViewGroup$MarginLayoutParams p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001c;
        android.view.ViewGroup$MarginLayoutParams.setMarginStart(v2, v3);
        goto L_0020;
        v2.leftMargin = v3; // int
        return;
    }

}
