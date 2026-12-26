package androidx.transition;

// Decompiled from: Landroidx/transition/ViewGroupOverlayApi18;
 class ViewGroupOverlayApi18 implements androidx.transition.ViewGroupOverlayImpl {


    // --- Instance Fields ---
    private final android.view.ViewGroupOverlay mViewGroupOverlay;

     void ViewGroupOverlayApi18(android.view.ViewGroup p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        // virtual: android.view.ViewGroup.getOverlay -> android.view.ViewGroupOverlay
        result = android.view.ViewGroup.getOverlay(v2);
        v0 = result;
        v1.mViewGroupOverlay = v0; // android.view.ViewGroupOverlay
        return;
    }

    public void method_34869() {
        v1 = this;
        v2 = v7;
        v0 = v1.mViewGroupOverlay; // android.view.ViewGroupOverlay
        android.view.ViewGroupOverlay.add(v0, v2);
        return;
    }

    public void method_34870() {
        v1 = this;
        v2 = v7;
        v0 = v1.mViewGroupOverlay; // android.view.ViewGroupOverlay
        android.view.ViewGroupOverlay.add(v0, v2);
        return;
    }

    public void method_34871() {
        v1 = this;
        v0 = v1.mViewGroupOverlay; // android.view.ViewGroupOverlay
        android.view.ViewGroupOverlay.clear(v0);
        return;
    }

    public void method_34872() {
        v1 = this;
        v2 = v7;
        v0 = v1.mViewGroupOverlay; // android.view.ViewGroupOverlay
        android.view.ViewGroupOverlay.remove(v0, v2);
        return;
    }

    public void method_34873() {
        v1 = this;
        v2 = v7;
        v0 = v1.mViewGroupOverlay; // android.view.ViewGroupOverlay
        android.view.ViewGroupOverlay.remove(v0, v2);
        return;
    }

}
