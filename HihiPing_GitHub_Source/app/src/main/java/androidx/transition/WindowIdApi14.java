package androidx.transition;

// Decompiled from: Landroidx/transition/WindowIdApi14;
 class WindowIdApi14 implements androidx.transition.WindowIdImpl {


    // --- Instance Fields ---
    private final android.os.IBinder mToken;

     void WindowIdApi14(android.os.IBinder p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mToken = v1; // android.os.IBinder
        return;
    }

    public void method_35185() {
        v2 = this;
        v3 = v8;
        v0 = (v3 instanceof androidx.transition.WindowIdApi14) ? 1 : 0;
        if (v0 == null) goto L_002e;
        v0 = v3;
        v0 = (androidx.transition.WindowIdApi14) v0;
        v0 = v0.mToken; // android.os.IBinder
        v1 = v2.mToken; // android.os.IBinder
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v0, v1);
        v0 = result;
        if (v0 == null) goto L_002e;
        v0 = 1;
        goto L_0030;
        v0 = 0;
        return v0;
    }

    public void method_35186() {
        v1 = this;
        v0 = v1.mToken; // android.os.IBinder
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v0);
        v0 = result;
        return v0;
    }

}
