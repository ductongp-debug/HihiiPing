package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/AsyncDifferConfig;
public final class AsyncDifferConfig {


    // --- Instance Fields ---
    private final java.util.concurrent.Executor mBackgroundThreadExecutor;
    private final androidx.recyclerview.widget.DiffUtil$ItemCallback mDiffCallback;
    private final java.util.concurrent.Executor mMainThreadExecutor;

     void AsyncDifferConfig(java.util.concurrent.Executor p0, java.util.concurrent.Executor p1, androidx.recyclerview.widget.DiffUtil$ItemCallback p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mMainThreadExecutor = v1; // java.util.concurrent.Executor
        v0.mBackgroundThreadExecutor = v2; // java.util.concurrent.Executor
        v0.mDiffCallback = v3; // androidx.recyclerview.widget.DiffUtil$ItemCallback
        return;
    }

    public void method_28739() {
        v1 = this;
        v0 = v1.mBackgroundThreadExecutor; // java.util.concurrent.Executor
        return v0;
    }

    public void method_28740() {
        v1 = this;
        v0 = v1.mDiffCallback; // androidx.recyclerview.widget.DiffUtil$ItemCallback
        return v0;
    }

    public void method_28741() {
        v1 = this;
        v0 = v1.mMainThreadExecutor; // java.util.concurrent.Executor
        return v0;
    }

}
