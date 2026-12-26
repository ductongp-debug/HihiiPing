package androidx.lifecycle;

// Decompiled from: Landroidx/lifecycle/ReflectiveGenericLifecycleObserver;
 class ReflectiveGenericLifecycleObserver implements androidx.lifecycle.GenericLifecycleObserver {


    // --- Instance Fields ---
    private final androidx.lifecycle.ClassesInfoCache$CallbackInfo mInfo;
    private final java.lang.Object mWrapped;

     void ReflectiveGenericLifecycleObserver(java.lang.Object p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v2.mWrapped = v3; // java.lang.Object
        v0 = androidx.lifecycle.ClassesInfoCache.sInstance; // static androidx.lifecycle.ClassesInfoCache
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v3);
        v1 = result;
        // virtual: androidx.lifecycle.ClassesInfoCache.getInfo -> androidx.lifecycle.ClassesInfoCache$CallbackInfo
        result = androidx.lifecycle.ClassesInfoCache.getInfo(v0, v1);
        v0 = result;
        v2.mInfo = v0; // androidx.lifecycle.ClassesInfoCache$CallbackInfo
        return;
    }

    public void method_27815() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mInfo; // androidx.lifecycle.ClassesInfoCache$CallbackInfo
        v1 = v2.mWrapped; // java.lang.Object
        androidx.lifecycle.ClassesInfoCache$CallbackInfo.invokeCallbacks(v0, v3, v4, v1);
        return;
    }

}
