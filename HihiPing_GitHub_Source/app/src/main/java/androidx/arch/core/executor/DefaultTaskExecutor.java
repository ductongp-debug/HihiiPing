package androidx.arch.core.executor;

// Decompiled from: Landroidx/arch/core/executor/DefaultTaskExecutor;
public class DefaultTaskExecutor extends androidx.arch.core.executor.TaskExecutor {


    // --- Instance Fields ---
    private final java.util.concurrent.ExecutorService mDiskIO;
    private final java.lang.Object mLock;
    private volatile android.os.Handler mMainHandler;

    public void DefaultTaskExecutor() {
        v2 = this;
        v2 = /* new androidx.arch.core.executor.TaskExecutor(); */ androidx.arch.core.executor.TaskExecutor.<init>(v2);
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v2.mLock = v0; // java.lang.Object
        v0 = new androidx.arch.core.executor.DefaultTaskExecutor$1();
        v0 = /* new androidx.arch.core.executor.DefaultTaskExecutor$1(v2); */ androidx.arch.core.executor.DefaultTaskExecutor$1.<init>(v0, v2);
        v1 = 2;
        // static: java.util.concurrent.Executors.newFixedThreadPool -> java.util.concurrent.ExecutorService
        result = java.util.concurrent.Executors.newFixedThreadPool(v1, v0);
        v0 = result;
        v2.mDiskIO = v0; // java.util.concurrent.ExecutorService
        return;
    }

    static {
        v1 = v6;
        v2 = v7;
        v0 = v1.mDiskIO; // java.util.concurrent.ExecutorService
        java.util.concurrent.ExecutorService.execute(v0, v2);
        return;
    }

    public void DefaultTaskExecutor(android.content.Context p0) {
        v2 = this;
        // static: android.os.Looper.getMainLooper -> android.os.Looper
        result = android.os.Looper.getMainLooper();
        v0 = result;
        // virtual: android.os.Looper.getThread -> java.lang.Thread
        result = android.os.Looper.getThread(v0);
        v0 = result;
        // static: java.lang.Thread.currentThread -> java.lang.Thread
        result = java.lang.Thread.currentThread();
        v1 = result;
        if (v0 != v1) goto L_0024;
        v0 = 1;
        goto L_0026;
        v0 = 0;
        return v0;
    }

    public void applyFinishTranslation(float p0, androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring p1) {
        v3 = this;
        v4 = p0;
        v0 = v3.mMainHandler; // android.os.Handler
        if (v0 != null) goto L_003e;
        v0 = v3.mLock; // java.lang.Object
        synchronized (v0) {
        v1 = v3.mMainHandler; // android.os.Handler
        if (v1 != null) goto L_0034;
        v1 = new android.os.Handler();
        // static: android.os.Looper.getMainLooper -> android.os.Looper
        result = android.os.Looper.getMainLooper();
        v2 = result;
        v1 = /* new android.os.Handler(v2); */ android.os.Handler.<init>(v1, v2);
        v3.mMainHandler = v1; // android.os.Handler
        } // end synchronized v0
        goto L_003e;
        v1 = exception;
        } // end synchronized v0
        throw v1;
        v0 = v3.mMainHandler; // android.os.Handler
        // virtual: android.os.Handler.post -> boolean
        result = android.os.Handler.post(v0, v4);
        return;
    }

}
