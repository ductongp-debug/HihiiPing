package androidx.transition;

// Decompiled from: Landroidx/transition/WindowIdApi18;
 class WindowIdApi18 implements androidx.transition.WindowIdImpl {


    // --- Instance Fields ---
    private final android.view.WindowId mWindowId;

     void WindowIdApi18(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        // virtual: android.view.View.getWindowId -> android.view.WindowId
        result = android.view.View.getWindowId(v2);
        v0 = result;
        v1.mWindowId = v0; // android.view.WindowId
        return;
    }

    public void method_35191() {
        v2 = this;
        v3 = v8;
        v0 = (v3 instanceof androidx.transition.WindowIdApi18) ? 1 : 0;
        if (v0 == null) goto L_002e;
        v0 = v3;
        v0 = (androidx.transition.WindowIdApi18) v0;
        v0 = v0.mWindowId; // android.view.WindowId
        v1 = v2.mWindowId; // android.view.WindowId
        // virtual: android.view.WindowId.equals -> boolean
        result = android.view.WindowId.equals(v0, v1);
        v0 = result;
        if (v0 == null) goto L_002e;
        v0 = 1;
        goto L_0030;
        v0 = 0;
        return v0;
    }

    public void method_35192() {
        v1 = this;
        v0 = v1.mWindowId; // android.view.WindowId
        // virtual: android.view.WindowId.hashCode -> int
        result = android.view.WindowId.hashCode(v0);
        v0 = result;
        return v0;
    }

}
