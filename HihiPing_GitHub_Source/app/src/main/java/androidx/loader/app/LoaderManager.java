package androidx.loader.app;

// Decompiled from: Landroidx/loader/app/LoaderManager;
public abstract class LoaderManager {


    public void LoaderManager() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void enableDebugLogging(boolean p0) {
        v0 = p0;
        androidx.loader.app.LoaderManagerImpl.DEBUG = v0; // static boolean
        return;
    }

    public static androidx.loader.app.LoaderManager getInstance(androidx.lifecycle.LifecycleOwner p0) {
        v2 = p0;
        v0 = new androidx.loader.app.LoaderManagerImpl();
        v1 = v2;
        v1 = (androidx.lifecycle.ViewModelStoreOwner) v0;
        // interface: androidx.lifecycle.ViewModelStoreOwner.getViewModelStore -> androidx.lifecycle.ViewModelStore
        result = androidx.lifecycle.ViewModelStoreOwner.getViewModelStore(v1);
        v1 = result;
        v0 = /* new androidx.loader.app.LoaderManagerImpl(v2, v1); */ androidx.loader.app.LoaderManagerImpl.<init>(v0, v2, v1);
        return v0;
    }

    public abstract void method_27955();

    public abstract void method_27956();

    public abstract void method_27959();

    public void method_27960() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public abstract void method_27961();

    public abstract void method_27962();

    public abstract void method_27963();

}
