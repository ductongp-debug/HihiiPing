package androidx.lifecycle;

// Decompiled from: Landroidx/lifecycle/FullLifecycleObserver;
 interface FullLifecycleObserver extends androidx.lifecycle.LifecycleObserver {


    public abstract void onCreate(androidx.lifecycle.LifecycleOwner p0);

    public abstract void onDestroy(androidx.lifecycle.LifecycleOwner p0);

    public abstract void onPause(androidx.lifecycle.LifecycleOwner p0);

    public abstract void onResume(androidx.lifecycle.LifecycleOwner p0);

    public abstract void onStart(androidx.lifecycle.LifecycleOwner p0);

    public abstract void onStop(androidx.lifecycle.LifecycleOwner p0);

}
