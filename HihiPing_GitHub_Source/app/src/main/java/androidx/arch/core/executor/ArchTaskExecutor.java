package androidx.arch.core.executor;

// Decompiled from: Landroidx/arch/core/executor/ArchTaskExecutor;
public class ArchTaskExecutor extends androidx.arch.core.executor.TaskExecutor {

    // --- Static Fields ---
    private static final java.util.concurrent.Executor sIOThreadExecutor;
    private static volatile androidx.arch.core.executor.ArchTaskExecutor sInstance;
    private static final java.util.concurrent.Executor sMainThreadExecutor;

    // --- Instance Fields ---
    private androidx.arch.core.executor.TaskExecutor mDefaultTaskExecutor;
    private androidx.arch.core.executor.TaskExecutor mDelegate;

    static {
        v0 = new androidx.arch.core.executor.ArchTaskExecutor$1();
        v0 = /* new androidx.arch.core.executor.ArchTaskExecutor$1(); */ androidx.arch.core.executor.ArchTaskExecutor$1.<init>(v0);
        androidx.arch.core.executor.ArchTaskExecutor.sMainThreadExecutor = v0; // static java.util.concurrent.Executor
        v0 = new androidx.arch.core.executor.ArchTaskExecutor$2();
        v0 = /* new androidx.arch.core.executor.ArchTaskExecutor$2(); */ androidx.arch.core.executor.ArchTaskExecutor$2.<init>(v0);
        androidx.arch.core.executor.ArchTaskExecutor.sIOThreadExecutor = v0; // static java.util.concurrent.Executor
        return;
    }

    private void ArchTaskExecutor() {
        v1 = this;
        v1 = /* new androidx.arch.core.executor.TaskExecutor(); */ androidx.arch.core.executor.TaskExecutor.<init>(v1);
        v0 = new androidx.arch.core.executor.DefaultTaskExecutor();
        v0 = /* new androidx.arch.core.executor.DefaultTaskExecutor(); */ androidx.arch.core.executor.DefaultTaskExecutor.<init>(v0);
        v1.mDefaultTaskExecutor = v0; // androidx.arch.core.executor.TaskExecutor
        v1.mDelegate = v0; // androidx.arch.core.executor.TaskExecutor
        return;
    }

    public static java.util.concurrent.Executor getIOThreadExecutor() {
        v0 = androidx.arch.core.executor.ArchTaskExecutor.sIOThreadExecutor; // static java.util.concurrent.Executor
        return v0;
    }

    public static androidx.arch.core.executor.ArchTaskExecutor getInstance() {
        v0 = androidx.arch.core.executor.ArchTaskExecutor.sInstance; // static androidx.arch.core.executor.ArchTaskExecutor
        if (v0 == null) goto L_000e;
        v0 = androidx.arch.core.executor.ArchTaskExecutor.sInstance; // static androidx.arch.core.executor.ArchTaskExecutor
        return v0;
        v0 = androidx.arch.core.executor.ArchTaskExecutor.class;
        synchronized (v0) {
        v1 = androidx.arch.core.executor.ArchTaskExecutor.sInstance; // static androidx.arch.core.executor.ArchTaskExecutor
        if (v1 != null) goto L_002a;
        v1 = new androidx.arch.core.executor.ArchTaskExecutor();
        v1 = /* new androidx.arch.core.executor.ArchTaskExecutor(); */ androidx.arch.core.executor.ArchTaskExecutor.<init>(v1);
        androidx.arch.core.executor.ArchTaskExecutor.sInstance = v1; // static androidx.arch.core.executor.ArchTaskExecutor
        } // end synchronized v0
        v0 = androidx.arch.core.executor.ArchTaskExecutor.sInstance; // static androidx.arch.core.executor.ArchTaskExecutor
        return v0;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public static java.util.concurrent.Executor getMainThreadExecutor() {
        v0 = androidx.arch.core.executor.ArchTaskExecutor.sMainThreadExecutor; // static java.util.concurrent.Executor
        return v0;
    }

    public float getStrokeWidth() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegate; // androidx.arch.core.executor.TaskExecutor
        androidx.arch.core.executor.TaskExecutor.executeOnDiskIO(v0, v2);
        return;
    }

    public void setArrowScale(float p0) {
        v1 = this;
        v0 = v1.mDelegate; // androidx.arch.core.executor.TaskExecutor
        // virtual: androidx.arch.core.executor.TaskExecutor.isMainThread -> boolean
        result = androidx.arch.core.executor.TaskExecutor.isMainThread(v0);
        v0 = result;
        return v0;
    }

    public void setBackgroundColor(int p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDelegate; // androidx.arch.core.executor.TaskExecutor
        androidx.arch.core.executor.TaskExecutor.postToMainThread(v0, v2);
        return;
    }

    public void setCenterRadius(float p0) {
        v1 = this;
        v2 = p0;
        if (v2 != null) goto L_0012;
        v0 = v1.mDefaultTaskExecutor; // androidx.arch.core.executor.TaskExecutor
        goto L_0014;
        v0 = v2;
        v1.mDelegate = v0; // androidx.arch.core.executor.TaskExecutor
        return;
    }

}
