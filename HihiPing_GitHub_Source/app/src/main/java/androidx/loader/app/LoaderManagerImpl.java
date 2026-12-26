package androidx.loader.app;

// Decompiled from: Landroidx/loader/app/LoaderManagerImpl;
 class LoaderManagerImpl extends androidx.loader.app.LoaderManager {

    // --- Static Fields ---
    static boolean DEBUG;
    static java.lang.String TAG;

    // --- Instance Fields ---
    private final androidx.lifecycle.LifecycleOwner mLifecycleOwner;
    private final androidx.loader.app.LoaderManagerImpl$LoaderViewModel mLoaderViewModel;

    static {
        v0 = "LoaderManager";
        androidx.loader.app.LoaderManagerImpl.TAG = v0; // static java.lang.String
        v0 = 0;
        androidx.loader.app.LoaderManagerImpl.DEBUG = v0; // static boolean
        return;
    }

     void LoaderManagerImpl(androidx.lifecycle.LifecycleOwner p0, androidx.lifecycle.ViewModelStore p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new androidx.loader.app.LoaderManager(); */ androidx.loader.app.LoaderManager.<init>(v1);
        v1.mLifecycleOwner = v2; // androidx.lifecycle.LifecycleOwner
        // static: androidx.loader.app.LoaderManagerImpl$LoaderViewModel.getInstance -> androidx.loader.app.LoaderManagerImpl$LoaderViewModel
        result = androidx.loader.app.LoaderManagerImpl$LoaderViewModel.getInstance(v3);
        v0 = result;
        v1.mLoaderViewModel = v0; // androidx.loader.app.LoaderManagerImpl$LoaderViewModel
        return;
    }

    private androidx.loader.content.Loader createAndInstallLoader(int p0, android.os.Bundle p1, androidx.loader.app.LoaderManager$LoaderCallbacks p2, androidx.loader.content.Loader p3) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        v0 = 0;
        v1 = v5.mLoaderViewModel; // androidx.loader.app.LoaderManagerImpl$LoaderViewModel
        androidx.loader.app.LoaderManagerImpl$LoaderViewModel.startCreatingLoader(v1);
        // interface: androidx.loader.app.LoaderManager$LoaderCallbacks.onCreateLoader -> androidx.loader.content.Loader
        result = androidx.loader.app.LoaderManager$LoaderCallbacks.onCreateLoader(v8, v6, v7);
        v1 = result;
        if (v1 == null) goto L_00fa;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v1);
        v2 = result;
        // virtual: java.lang.Class.isMemberClass -> boolean
        result = java.lang.Class.isMemberClass(v2);
        v2 = result;
        if (v2 == null) goto L_008e;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v1);
        v2 = result;
        // virtual: java.lang.Class.getModifiers -> int
        result = java.lang.Class.getModifiers(v2);
        v2 = result;
        // static: java.lang.reflect.Modifier.isStatic -> boolean
        result = java.lang.reflect.Modifier.isStatic(v2);
        v2 = result;
        if (v2 == null) goto L_005e;
        goto L_008e;
        v2 = new java.lang.IllegalArgumentException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "Object returned from onCreateLoader must not be a non-static inner member class: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v2 = /* new java.lang.IllegalArgumentException(v3); */ java.lang.IllegalArgumentException.<init>(v2, v3);
        throw v2;
        v2 = new androidx.loader.app.LoaderManagerImpl$LoaderInfo();
        v2 = /* new androidx.loader.app.LoaderManagerImpl$LoaderInfo(v6, v7, v1, v9); */ androidx.loader.app.LoaderManagerImpl$LoaderInfo.<init>(v2, v6, v7, v1, v9);
        v0 = v2;
        v2 = androidx.loader.app.LoaderManagerImpl.DEBUG; // static boolean
        if (v2 == null) goto L_00d2;
        v2 = "LoaderManager";
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "  Created new loader ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v2, v3);
        v2 = v5.mLoaderViewModel; // androidx.loader.app.LoaderManagerImpl$LoaderViewModel
        androidx.loader.app.LoaderManagerImpl$LoaderViewModel.putLoader(v2, v6, v0);
        v1 = v5.mLoaderViewModel; // androidx.loader.app.LoaderManagerImpl$LoaderViewModel
        androidx.loader.app.LoaderManagerImpl$LoaderViewModel.finishCreatingLoader(v1);
        v1 = v5.mLifecycleOwner; // androidx.lifecycle.LifecycleOwner
        // virtual: androidx.loader.app.LoaderManagerImpl$LoaderInfo.setCallback -> androidx.loader.content.Loader
        result = androidx.loader.app.LoaderManagerImpl$LoaderInfo.setCallback(v0, v1, v8);
        v1 = result;
        return v1;
        v1 = exception;
        goto L_010e;
        v2 = new java.lang.IllegalArgumentException();
        v3 = "Object returned from onCreateLoader must not be null";
        v2 = /* new java.lang.IllegalArgumentException(v3); */ java.lang.IllegalArgumentException.<init>(v2, v3);
        throw v2;
        v1 = exception;
        v2 = v5.mLoaderViewModel; // androidx.loader.app.LoaderManagerImpl$LoaderViewModel
        androidx.loader.app.LoaderManagerImpl$LoaderViewModel.finishCreatingLoader(v2);
        throw v1;
    }

    public void method_28051() {
        v2 = this;
        v3 = v8;
        v0 = v2.mLoaderViewModel; // androidx.loader.app.LoaderManagerImpl$LoaderViewModel
        // virtual: androidx.loader.app.LoaderManagerImpl$LoaderViewModel.isCreatingLoader -> boolean
        result = androidx.loader.app.LoaderManagerImpl$LoaderViewModel.isCreatingLoader(v0);
        v0 = result;
        if (v0 != null) goto L_00ac;
        // static: android.os.Looper.getMainLooper -> android.os.Looper
        result = android.os.Looper.getMainLooper();
        v0 = result;
        // static: android.os.Looper.myLooper -> android.os.Looper
        result = android.os.Looper.myLooper();
        v1 = result;
        if (v0 != v1) goto L_009a;
        v0 = androidx.loader.app.LoaderManagerImpl.DEBUG; // static boolean
        if (v0 == null) goto L_0076;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "destroyLoader in ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v1 = " of ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "LoaderManager";
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v1, v0);
        v0 = v2.mLoaderViewModel; // androidx.loader.app.LoaderManagerImpl$LoaderViewModel
        // virtual: androidx.loader.app.LoaderManagerImpl$LoaderViewModel.getLoader -> androidx.loader.app.LoaderManagerImpl$LoaderInfo
        result = androidx.loader.app.LoaderManagerImpl$LoaderViewModel.getLoader(v0, v3);
        v0 = result;
        if (v0 == null) goto L_0098;
        v1 = 1;
        // virtual: androidx.loader.app.LoaderManagerImpl$LoaderInfo.destroy -> androidx.loader.content.Loader
        result = androidx.loader.app.LoaderManagerImpl$LoaderInfo.destroy(v0, v1);
        v1 = v2.mLoaderViewModel; // androidx.loader.app.LoaderManagerImpl$LoaderViewModel
        androidx.loader.app.LoaderManagerImpl$LoaderViewModel.removeLoader(v1, v3);
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "destroyLoader must be called on the main thread";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "Called while creating a loader";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_28052() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.mLoaderViewModel; // androidx.loader.app.LoaderManagerImpl$LoaderViewModel
        androidx.loader.app.LoaderManagerImpl$LoaderViewModel.dump(v0, v2, v3, v4, v5);
        return;
    }

    public void method_28053() {
        v2 = this;
        v3 = v8;
        v0 = v2.mLoaderViewModel; // androidx.loader.app.LoaderManagerImpl$LoaderViewModel
        // virtual: androidx.loader.app.LoaderManagerImpl$LoaderViewModel.isCreatingLoader -> boolean
        result = androidx.loader.app.LoaderManagerImpl$LoaderViewModel.isCreatingLoader(v0);
        v0 = result;
        if (v0 != null) goto L_0036;
        v0 = v2.mLoaderViewModel; // androidx.loader.app.LoaderManagerImpl$LoaderViewModel
        // virtual: androidx.loader.app.LoaderManagerImpl$LoaderViewModel.getLoader -> androidx.loader.app.LoaderManagerImpl$LoaderInfo
        result = androidx.loader.app.LoaderManagerImpl$LoaderViewModel.getLoader(v0, v3);
        v0 = result;
        if (v0 == null) goto L_0032;
        // virtual: androidx.loader.app.LoaderManagerImpl$LoaderInfo.getLoader -> androidx.loader.content.Loader
        result = androidx.loader.app.LoaderManagerImpl$LoaderInfo.getLoader(v0);
        v1 = result;
        goto L_0034;
        v1 = 0;
        return v1;
        v0 = new java.lang.IllegalStateException();
        v1 = "Called while creating a loader";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_28054() {
        v1 = this;
        v0 = v1.mLoaderViewModel; // androidx.loader.app.LoaderManagerImpl$LoaderViewModel
        // virtual: androidx.loader.app.LoaderManagerImpl$LoaderViewModel.hasRunningLoaders -> boolean
        result = androidx.loader.app.LoaderManagerImpl$LoaderViewModel.hasRunningLoaders(v0);
        v0 = result;
        return v0;
    }

    public void method_28055() {
        v4 = this;
        v5 = v12;
        v6 = v13;
        v7 = v14;
        v0 = v4.mLoaderViewModel; // androidx.loader.app.LoaderManagerImpl$LoaderViewModel
        // virtual: androidx.loader.app.LoaderManagerImpl$LoaderViewModel.isCreatingLoader -> boolean
        result = androidx.loader.app.LoaderManagerImpl$LoaderViewModel.isCreatingLoader(v0);
        v0 = result;
        if (v0 != null) goto L_00ec;
        // static: android.os.Looper.getMainLooper -> android.os.Looper
        result = android.os.Looper.getMainLooper();
        v0 = result;
        // static: android.os.Looper.myLooper -> android.os.Looper
        result = android.os.Looper.myLooper();
        v1 = result;
        if (v0 != v1) goto L_00da;
        v0 = v4.mLoaderViewModel; // androidx.loader.app.LoaderManagerImpl$LoaderViewModel
        // virtual: androidx.loader.app.LoaderManagerImpl$LoaderViewModel.getLoader -> androidx.loader.app.LoaderManagerImpl$LoaderInfo
        result = androidx.loader.app.LoaderManagerImpl$LoaderViewModel.getLoader(v0, v5);
        v0 = result;
        v1 = androidx.loader.app.LoaderManagerImpl.DEBUG; // static boolean
        v2 = "LoaderManager";
        if (v1 == null) goto L_008a;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v3 = "initLoader in ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v3 = ": args=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v2, v1);
        if (v0 != null) goto L_009a;
        v1 = 0;
        // direct: androidx.loader.app.LoaderManagerImpl.createAndInstallLoader -> androidx.loader.content.Loader
        result = androidx.loader.app.LoaderManagerImpl.createAndInstallLoader(v4, v5, v6, v7, v1);
        v1 = result;
        return v1;
        v1 = androidx.loader.app.LoaderManagerImpl.DEBUG; // static boolean
        if (v1 == null) goto L_00cc;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v3 = "  Re-using existing loader ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v2, v1);
        v1 = v4.mLifecycleOwner; // androidx.lifecycle.LifecycleOwner
        // virtual: androidx.loader.app.LoaderManagerImpl$LoaderInfo.setCallback -> androidx.loader.content.Loader
        result = androidx.loader.app.LoaderManagerImpl$LoaderInfo.setCallback(v0, v1, v7);
        v1 = result;
        return v1;
        v0 = new java.lang.IllegalStateException();
        v1 = "initLoader must be called on the main thread";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "Called while creating a loader";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_28056() {
        v1 = this;
        v0 = v1.mLoaderViewModel; // androidx.loader.app.LoaderManagerImpl$LoaderViewModel
        androidx.loader.app.LoaderManagerImpl$LoaderViewModel.markForRedelivery(v0);
        return;
    }

    public void method_28057() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v0 = v3.mLoaderViewModel; // androidx.loader.app.LoaderManagerImpl$LoaderViewModel
        // virtual: androidx.loader.app.LoaderManagerImpl$LoaderViewModel.isCreatingLoader -> boolean
        result = androidx.loader.app.LoaderManagerImpl$LoaderViewModel.isCreatingLoader(v0);
        v0 = result;
        if (v0 != null) goto L_00b6;
        // static: android.os.Looper.getMainLooper -> android.os.Looper
        result = android.os.Looper.getMainLooper();
        v0 = result;
        // static: android.os.Looper.myLooper -> android.os.Looper
        result = android.os.Looper.myLooper();
        v1 = result;
        if (v0 != v1) goto L_00a4;
        v0 = androidx.loader.app.LoaderManagerImpl.DEBUG; // static boolean
        if (v0 == null) goto L_007e;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "restartLoader in ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        v1 = ": args=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "LoaderManager";
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v1, v0);
        v0 = v3.mLoaderViewModel; // androidx.loader.app.LoaderManagerImpl$LoaderViewModel
        // virtual: androidx.loader.app.LoaderManagerImpl$LoaderViewModel.getLoader -> androidx.loader.app.LoaderManagerImpl$LoaderInfo
        result = androidx.loader.app.LoaderManagerImpl$LoaderViewModel.getLoader(v0, v4);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_009a;
        v2 = 0;
        // virtual: androidx.loader.app.LoaderManagerImpl$LoaderInfo.destroy -> androidx.loader.content.Loader
        result = androidx.loader.app.LoaderManagerImpl$LoaderInfo.destroy(v0, v2);
        v1 = result;
        // direct: androidx.loader.app.LoaderManagerImpl.createAndInstallLoader -> androidx.loader.content.Loader
        result = androidx.loader.app.LoaderManagerImpl.createAndInstallLoader(v3, v4, v5, v6, v1);
        v2 = result;
        return v2;
        v0 = new java.lang.IllegalStateException();
        v1 = "restartLoader must be called on the main thread";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "Called while creating a loader";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_28058() {
        v2 = this;
        v0 = new java.lang.StringBuilder();
        v1 = 128;
        v0 = /* new java.lang.StringBuilder(v1); */ java.lang.StringBuilder.<init>(v0, v1);
        v1 = "LoaderManager{";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // static: java.lang.System.identityHashCode -> int
        result = java.lang.System.identityHashCode(v2);
        v1 = result;
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = " in ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mLifecycleOwner; // androidx.lifecycle.LifecycleOwner
        androidx.core.util.DebugUtils.buildShortClassTag(v1, v0);
        v1 = "}}";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v1 = result;
        return v1;
    }

}
