package androidx.lifecycle;

// Decompiled from: Landroidx/lifecycle/SingleGeneratedAdapterObserver;
public class SingleGeneratedAdapterObserver implements androidx.lifecycle.GenericLifecycleObserver {


    // --- Instance Fields ---
    private final androidx.lifecycle.GeneratedAdapter mGeneratedAdapter;

     void SingleGeneratedAdapterObserver(androidx.lifecycle.GeneratedAdapter p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mGeneratedAdapter = v1; // androidx.lifecycle.GeneratedAdapter
        return;
    }

    public void method_27857() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.mGeneratedAdapter; // androidx.lifecycle.GeneratedAdapter
        v1 = 0;
        v2 = 0;
        androidx.lifecycle.GeneratedAdapter.callMethods(v0, v4, v5, v1, v2);
        v0 = v3.mGeneratedAdapter; // androidx.lifecycle.GeneratedAdapter
        v1 = 1;
        androidx.lifecycle.GeneratedAdapter.callMethods(v0, v4, v5, v1, v2);
        return;
    }

}
