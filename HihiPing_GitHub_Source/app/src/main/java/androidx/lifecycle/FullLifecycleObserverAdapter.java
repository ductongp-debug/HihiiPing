package androidx.lifecycle;

// Decompiled from: Landroidx/lifecycle/FullLifecycleObserverAdapter;
 class FullLifecycleObserverAdapter implements androidx.lifecycle.GenericLifecycleObserver {


    // --- Instance Fields ---
    private final androidx.lifecycle.FullLifecycleObserver mObserver;

     void FullLifecycleObserverAdapter(androidx.lifecycle.FullLifecycleObserver p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mObserver = v1; // androidx.lifecycle.FullLifecycleObserver
        return;
    }

    public void method_27601() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = androidx.lifecycle.FullLifecycleObserverAdapter$1.$SwitchMap$androidx$lifecycle$Lifecycle$Event; // static int[]
        // virtual: androidx.lifecycle.Lifecycle$Event.ordinal -> int
        result = androidx.lifecycle.Lifecycle$Event.ordinal(v4);
        v1 = result;
        v0 = v0[v0];
        switch (v0) { /* packed/sparse-switch */ }
        goto L_007e;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "ON_ANY must not been send by anybody";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = v2.mObserver; // androidx.lifecycle.FullLifecycleObserver
        androidx.lifecycle.FullLifecycleObserver.onDestroy(v0, v3);
        goto L_007e;
        v0 = v2.mObserver; // androidx.lifecycle.FullLifecycleObserver
        androidx.lifecycle.FullLifecycleObserver.onStop(v0, v3);
        goto L_007e;
        v0 = v2.mObserver; // androidx.lifecycle.FullLifecycleObserver
        androidx.lifecycle.FullLifecycleObserver.onPause(v0, v3);
        goto L_007e;
        v0 = v2.mObserver; // androidx.lifecycle.FullLifecycleObserver
        androidx.lifecycle.FullLifecycleObserver.onResume(v0, v3);
        goto L_007e;
        v0 = v2.mObserver; // androidx.lifecycle.FullLifecycleObserver
        androidx.lifecycle.FullLifecycleObserver.onStart(v0, v3);
        goto L_007e;
        v0 = v2.mObserver; // androidx.lifecycle.FullLifecycleObserver
        androidx.lifecycle.FullLifecycleObserver.onCreate(v0, v3);
        return;
        v0 = v0;
        v0 = v0;
        switch (v0) { /* packed/sparse-switch */ }
        v0 = (byte) v0;
        v0 = 0L;
        v0 = 0;
        v0 = exception;
        v0 = v0;
    }

}
