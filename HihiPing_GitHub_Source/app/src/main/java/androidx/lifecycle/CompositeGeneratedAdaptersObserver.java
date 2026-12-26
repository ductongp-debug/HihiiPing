package androidx.lifecycle;

// Decompiled from: Landroidx/lifecycle/CompositeGeneratedAdaptersObserver;
public class CompositeGeneratedAdaptersObserver implements androidx.lifecycle.GenericLifecycleObserver {


    // --- Instance Fields ---
    private final androidx.lifecycle.GeneratedAdapter[] mGeneratedAdapters;

     void CompositeGeneratedAdaptersObserver(androidx.lifecycle.GeneratedAdapter[] p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mGeneratedAdapters = v1; // androidx.lifecycle.GeneratedAdapter[]
        return;
    }

    public void method_27561() {
        v6 = this;
        v7 = v13;
        v8 = v14;
        v0 = new androidx.lifecycle.MethodCallsLogger();
        v0 = /* new androidx.lifecycle.MethodCallsLogger(); */ androidx.lifecycle.MethodCallsLogger.<init>(v0);
        v1 = v6.mGeneratedAdapters; // androidx.lifecycle.GeneratedAdapter[]
        v2 = v1.length;
        v3 = 0;
        v4 = 0;
        if (v4 >= v2) goto L_0034;
        v5 = v0[v1];
        androidx.lifecycle.GeneratedAdapter.callMethods(v5, v7, v8, v3, v0);
        v4 = v4 + 1;
        goto L_0020;
        v1 = v6.mGeneratedAdapters; // androidx.lifecycle.GeneratedAdapter[]
        v2 = v1.length;
        if (v3 >= v2) goto L_0050;
        v4 = v0[v1];
        v5 = 1;
        androidx.lifecycle.GeneratedAdapter.callMethods(v4, v7, v8, v5, v0);
        v3 = v3 + 1;
        goto L_003a;
        return;
    }

}
