package androidx.transition;

// Decompiled from: Landroidx/transition/ViewOverlayApi18;
 class ViewOverlayApi18 implements androidx.transition.ViewOverlayImpl {


    // --- Instance Fields ---
    private final android.view.ViewOverlay mViewOverlay;

     void ViewOverlayApi18(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        // virtual: android.view.View.getOverlay -> android.view.ViewOverlay
        result = android.view.View.getOverlay(v2);
        v0 = result;
        v1.mViewOverlay = v0; // android.view.ViewOverlay
        return;
    }

    public void method_34975() {
        v1 = this;
        v2 = v7;
        v0 = v1.mViewOverlay; // android.view.ViewOverlay
        android.view.ViewOverlay.add(v0, v2);
        return;
    }

    public void method_34976() {
        v1 = this;
        v0 = v1.mViewOverlay; // android.view.ViewOverlay
        android.view.ViewOverlay.clear(v0);
        return;
    }

    public void method_34977() {
        v1 = this;
        v2 = v7;
        v0 = v1.mViewOverlay; // android.view.ViewOverlay
        android.view.ViewOverlay.remove(v0, v2);
        return;
    }

}
