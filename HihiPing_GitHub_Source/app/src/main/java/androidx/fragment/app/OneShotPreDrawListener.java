package androidx.fragment.app;

// Decompiled from: Landroidx/fragment/app/OneShotPreDrawListener;
 class OneShotPreDrawListener implements android.view.ViewTreeObserver$OnPreDrawListener, android.view.View$OnAttachStateChangeListener {


    // --- Instance Fields ---
    private final java.lang.Runnable mRunnable;
    private final android.view.View mView;
    private android.view.ViewTreeObserver mViewTreeObserver;

    private void OneShotPreDrawListener(android.view.View p0, java.lang.Runnable p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v1.mView = v2; // android.view.View
        // virtual: android.view.View.getViewTreeObserver -> android.view.ViewTreeObserver
        result = android.view.View.getViewTreeObserver(v2);
        v0 = result;
        v1.mViewTreeObserver = v0; // android.view.ViewTreeObserver
        v1.mRunnable = v3; // java.lang.Runnable
        return;
    }

    public static androidx.fragment.app.OneShotPreDrawListener add(android.view.View p0, java.lang.Runnable p1) {
        v2 = p0;
        v3 = p1;
        v0 = new androidx.fragment.app.OneShotPreDrawListener();
        v0 = /* new androidx.fragment.app.OneShotPreDrawListener(v2, v3); */ androidx.fragment.app.OneShotPreDrawListener.<init>(v0, v2, v3);
        // virtual: android.view.View.getViewTreeObserver -> android.view.ViewTreeObserver
        result = android.view.View.getViewTreeObserver(v2);
        v1 = result;
        android.view.ViewTreeObserver.addOnPreDrawListener(v1, v0);
        android.view.View.addOnAttachStateChangeListener(v2, v0);
        return v0;
    }

    public void method_27355() {
        v1 = this;
        androidx.fragment.app.OneShotPreDrawListener.removeListener(v1);
        v0 = v1.mRunnable; // java.lang.Runnable
        java.lang.Runnable.run(v0);
        v0 = 1;
        return v0;
    }

    public void method_27356() {
        v1 = this;
        v2 = v7;
        // virtual: android.view.View.getViewTreeObserver -> android.view.ViewTreeObserver
        result = android.view.View.getViewTreeObserver(v2);
        v0 = result;
        v1.mViewTreeObserver = v0; // android.view.ViewTreeObserver
        return;
    }

    public void method_27357() {
        v0 = this;
        v1 = v6;
        androidx.fragment.app.OneShotPreDrawListener.removeListener(v0);
        return;
    }

    public void method_27358() {
        v1 = this;
        v0 = v1.mViewTreeObserver; // android.view.ViewTreeObserver
        // virtual: android.view.ViewTreeObserver.isAlive -> boolean
        result = android.view.ViewTreeObserver.isAlive(v0);
        v0 = result;
        if (v0 == null) goto L_0020;
        v0 = v1.mViewTreeObserver; // android.view.ViewTreeObserver
        android.view.ViewTreeObserver.removeOnPreDrawListener(v0, v1);
        goto L_0032;
        v0 = v1.mView; // android.view.View
        // virtual: android.view.View.getViewTreeObserver -> android.view.ViewTreeObserver
        result = android.view.View.getViewTreeObserver(v0);
        v0 = result;
        android.view.ViewTreeObserver.removeOnPreDrawListener(v0, v1);
        v0 = v1.mView; // android.view.View
        android.view.View.removeOnAttachStateChangeListener(v0, v1);
        return;
    }

}
