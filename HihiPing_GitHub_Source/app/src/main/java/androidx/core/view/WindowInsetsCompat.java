package androidx.core.view;

// Decompiled from: Landroidx/core/view/WindowInsetsCompat;
public class WindowInsetsCompat {


    // --- Instance Fields ---
    private final java.lang.Object mInsets;

    public void WindowInsetsCompat(androidx.core.view.WindowInsetsCompat p0) {
        v3 = this;
        v4 = p0;
        v3 = /* new java.lang.Object(); */ java.lang.Object.<init>(v3);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 0;
        v2 = 20;
        if (v0 < v2) goto L_003a;
        if (v4 != null) goto L_0022;
        goto L_0034;
        v1 = new android.view.WindowInsets();
        v0 = v4.mInsets; // java.lang.Object
        v0 = (android.view.WindowInsets) v0;
        v1 = /* new android.view.WindowInsets(v0); */ android.view.WindowInsets.<init>(v1, v0);
        v3.mInsets = v1; // java.lang.Object
        goto L_003e;
        v3.mInsets = v1; // java.lang.Object
        return;
    }

    private void WindowInsetsCompat(java.lang.Object p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mInsets = v1; // java.lang.Object
        return;
    }

    static java.lang.Object unwrap(androidx.core.view.WindowInsetsCompat p0) {
        v1 = p0;
        if (v1 != null) goto L_000c;
        v0 = 0;
        goto L_0010;
        v0 = v1.mInsets; // java.lang.Object
        return v0;
    }

    static androidx.core.view.WindowInsetsCompat wrap(java.lang.Object p0) {
        v1 = p0;
        if (v1 != null) goto L_000c;
        v0 = 0;
        goto L_0016;
        v0 = new androidx.core.view.WindowInsetsCompat();
        v0 = /* new androidx.core.view.WindowInsetsCompat(v1); */ androidx.core.view.WindowInsetsCompat.<init>(v0, v1);
        return v0;
    }

    public void notifyListeners() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_002c;
        v0 = new androidx.core.view.WindowInsetsCompat();
        v1 = v2.mInsets; // java.lang.Object
        v1 = (android.view.WindowInsets) v0;
        // virtual: android.view.WindowInsets.consumeDisplayCutout -> android.view.WindowInsets
        result = android.view.WindowInsets.consumeDisplayCutout(v1);
        v1 = result;
        v0 = /* new androidx.core.view.WindowInsetsCompat(v1); */ androidx.core.view.WindowInsetsCompat.<init>(v0, v1);
        return v0;
        return v2;
    }

    public void packet(java.lang.String p0, int p1, java.lang.String p2, int p3) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_002c;
        v0 = new androidx.core.view.WindowInsetsCompat();
        v1 = v2.mInsets; // java.lang.Object
        v1 = (android.view.WindowInsets) v0;
        // virtual: android.view.WindowInsets.consumeStableInsets -> android.view.WindowInsets
        result = android.view.WindowInsets.consumeStableInsets(v1);
        v1 = result;
        v0 = /* new androidx.core.view.WindowInsetsCompat(v1); */ androidx.core.view.WindowInsetsCompat.<init>(v0, v1);
        return v0;
        v0 = 0;
        return v0;
    }

    public java.lang.String protocolName(int p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 20;
        if (v0 < v1) goto L_002c;
        v0 = new androidx.core.view.WindowInsetsCompat();
        v1 = v2.mInsets; // java.lang.Object
        v1 = (android.view.WindowInsets) v0;
        // virtual: android.view.WindowInsets.consumeSystemWindowInsets -> android.view.WindowInsets
        result = android.view.WindowInsets.consumeSystemWindowInsets(v1);
        v1 = result;
        v0 = /* new androidx.core.view.WindowInsetsCompat(v1); */ androidx.core.view.WindowInsetsCompat.<init>(v0, v1);
        return v0;
        v0 = 0;
        return v0;
    }

    public void removeListener(com.hihidev.dev.NetworkLog$Listener p0) {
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
        v2 = (androidx.core.view.WindowInsetsCompat) v0;
        v3 = v4.mInsets; // java.lang.Object
        if (v3 != null) goto L_0048;
        v3 = v2.mInsets; // java.lang.Object
        if (v3 != null) goto L_0044;
        goto L_0054;
        v0 = 0;
        goto L_0054;
        v0 = v2.mInsets; // java.lang.Object
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v3, v0);
        v0 = result;
        return v0;
        return v1;
    }

    public java.lang.String snapshot() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_002a;
        v0 = v2.mInsets; // java.lang.Object
        v0 = (android.view.WindowInsets) v0;
        // virtual: android.view.WindowInsets.getDisplayCutout -> android.view.DisplayCutout
        result = android.view.WindowInsets.getDisplayCutout(v0);
        v0 = result;
        // static: androidx.core.view.DisplayCutoutCompat.wrap -> androidx.core.view.DisplayCutoutCompat
        result = androidx.core.view.DisplayCutoutCompat.wrap(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void state(java.lang.String p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInsets; // java.lang.Object
        v0 = (android.view.WindowInsets) v0;
        // virtual: android.view.WindowInsets.getStableInsetBottom -> int
        result = android.view.WindowInsets.getStableInsetBottom(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void summary(int p0, int p1) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInsets; // java.lang.Object
        v0 = (android.view.WindowInsets) v0;
        // virtual: android.view.WindowInsets.getStableInsetLeft -> int
        result = android.view.WindowInsets.getStableInsetLeft(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void tunIn(int p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInsets; // java.lang.Object
        v0 = (android.view.WindowInsets) v0;
        // virtual: android.view.WindowInsets.getStableInsetRight -> int
        result = android.view.WindowInsets.getStableInsetRight(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void WindowInsetsCompat() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInsets; // java.lang.Object
        v0 = (android.view.WindowInsets) v0;
        // virtual: android.view.WindowInsets.getStableInsetTop -> int
        result = android.view.WindowInsets.getStableInsetTop(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public long enc(long p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 20;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInsets; // java.lang.Object
        v0 = (android.view.WindowInsets) v0;
        // virtual: android.view.WindowInsets.getSystemWindowInsetBottom -> int
        result = android.view.WindowInsets.getSystemWindowInsetBottom(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public long[] magnet(long p0, long p1, long p2, long p3, long p4, float p5, float p6) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 20;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInsets; // java.lang.Object
        v0 = (android.view.WindowInsets) v0;
        // virtual: android.view.WindowInsets.getSystemWindowInsetLeft -> int
        result = android.view.WindowInsets.getSystemWindowInsetLeft(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public long[] read(byte[] p0, int p1) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 20;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInsets; // java.lang.Object
        v0 = (android.view.WindowInsets) v0;
        // virtual: android.view.WindowInsets.getSystemWindowInsetRight -> int
        result = android.view.WindowInsets.getSystemWindowInsetRight(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public byte[] replace(byte[] p0, int p1, int p2, long p3, long p4, long p5) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 20;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInsets; // java.lang.Object
        v0 = (android.view.WindowInsets) v0;
        // virtual: android.view.WindowInsets.getSystemWindowInsetTop -> int
        result = android.view.WindowInsets.getSystemWindowInsetTop(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public int size(long p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 20;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInsets; // java.lang.Object
        v0 = (android.view.WindowInsets) v0;
        // virtual: android.view.WindowInsets.hasInsets -> boolean
        result = android.view.WindowInsets.hasInsets(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public int writeVarint(byte[] p0, int p1, long p2) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInsets; // java.lang.Object
        v0 = (android.view.WindowInsets) v0;
        // virtual: android.view.WindowInsets.hasStableInsets -> boolean
        result = android.view.WindowInsets.hasStableInsets(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public long zz(long p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 20;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInsets; // java.lang.Object
        v0 = (android.view.WindowInsets) v0;
        // virtual: android.view.WindowInsets.hasSystemWindowInsets -> boolean
        result = android.view.WindowInsets.hasSystemWindowInsets(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void WindowInsetsCompat(java.lang.Object p0, java.lang.Object p1) {
        v1 = this;
        v0 = v1.mInsets; // java.lang.Object
        if (v0 != null) goto L_0010;
        v0 = 0;
        goto L_0018;
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v0);
        v0 = result;
        return v0;
    }

    public boolean equals(java.lang.Object p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInsets; // java.lang.Object
        v0 = (android.view.WindowInsets) v0;
        // virtual: android.view.WindowInsets.isConsumed -> boolean
        result = android.view.WindowInsets.isConsumed(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public int hashCode() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 20;
        if (v0 < v1) goto L_0022;
        v0 = v2.mInsets; // java.lang.Object
        v0 = (android.view.WindowInsets) v0;
        // virtual: android.view.WindowInsets.isRound -> boolean
        result = android.view.WindowInsets.isRound(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void WindowInsetsCompat() {
        v2 = this;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 20;
        if (v0 < v1) goto L_003c;
        v0 = new androidx.core.view.WindowInsetsCompat();
        v1 = v2.mInsets; // java.lang.Object
        v1 = (android.view.WindowInsets) v0;
        // virtual: android.view.WindowInsets.replaceSystemWindowInsets -> android.view.WindowInsets
        result = android.view.WindowInsets.replaceSystemWindowInsets(v1, v3, v4, v5, v6);
        v1 = result;
        v0 = /* new androidx.core.view.WindowInsetsCompat(v1); */ androidx.core.view.WindowInsetsCompat.<init>(v0, v1);
        return v0;
        v0 = 0;
        return v0;
    }

    public java.lang.Object apply(java.lang.Object p0) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0030;
        v0 = new androidx.core.view.WindowInsetsCompat();
        v1 = v2.mInsets; // java.lang.Object
        v1 = (android.view.WindowInsets) v0;
        // virtual: android.view.WindowInsets.replaceSystemWindowInsets -> android.view.WindowInsets
        result = android.view.WindowInsets.replaceSystemWindowInsets(v1, v3);
        v1 = result;
        v0 = /* new androidx.core.view.WindowInsetsCompat(v1); */ androidx.core.view.WindowInsetsCompat.<init>(v0, v1);
        return v0;
        v0 = 0;
        return v0;
    }

}
