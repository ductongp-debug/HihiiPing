package androidx.lifecycle;

// Decompiled from: Landroidx/lifecycle/ComputableLiveData;
public abstract class ComputableLiveData {


    // --- Instance Fields ---
    final java.util.concurrent.atomic.AtomicBoolean mComputing;
    final java.util.concurrent.Executor mExecutor;
    final java.util.concurrent.atomic.AtomicBoolean mInvalid;
    final java.lang.Runnable mInvalidationRunnable;
    final androidx.lifecycle.LiveData mLiveData;
    final java.lang.Runnable mRefreshRunnable;

    public void ComputableLiveData() {
        v1 = this;
        // static: androidx.arch.core.executor.ArchTaskExecutor.getIOThreadExecutor -> java.util.concurrent.Executor
        result = androidx.arch.core.executor.ArchTaskExecutor.getIOThreadExecutor();
        v0 = result;
        v1 = /* new androidx.lifecycle.ComputableLiveData(v0); */ androidx.lifecycle.ComputableLiveData.<init>(v1, v0);
        return;
    }

    public void ComputableLiveData(java.util.concurrent.Executor p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = new java.util.concurrent.atomic.AtomicBoolean();
        v1 = 1;
        v0 = /* new java.util.concurrent.atomic.AtomicBoolean(v1); */ java.util.concurrent.atomic.AtomicBoolean.<init>(v0, v1);
        v2.mInvalid = v0; // java.util.concurrent.atomic.AtomicBoolean
        v0 = new java.util.concurrent.atomic.AtomicBoolean();
        v1 = 0;
        v0 = /* new java.util.concurrent.atomic.AtomicBoolean(v1); */ java.util.concurrent.atomic.AtomicBoolean.<init>(v0, v1);
        v2.mComputing = v0; // java.util.concurrent.atomic.AtomicBoolean
        v0 = new androidx.lifecycle.ComputableLiveData$2();
        v0 = /* new androidx.lifecycle.ComputableLiveData$2(v2); */ androidx.lifecycle.ComputableLiveData$2.<init>(v0, v2);
        v2.mRefreshRunnable = v0; // java.lang.Runnable
        v0 = new androidx.lifecycle.ComputableLiveData$3();
        v0 = /* new androidx.lifecycle.ComputableLiveData$3(v2); */ androidx.lifecycle.ComputableLiveData$3.<init>(v0, v2);
        v2.mInvalidationRunnable = v0; // java.lang.Runnable
        v2.mExecutor = v3; // java.util.concurrent.Executor
        v0 = new androidx.lifecycle.ComputableLiveData$1();
        v0 = /* new androidx.lifecycle.ComputableLiveData$1(v2); */ androidx.lifecycle.ComputableLiveData$1.<init>(v0, v2);
        v2.mLiveData = v0; // androidx.lifecycle.LiveData
        return;
    }

    protected abstract void method_27579();

    public void method_27580() {
        v1 = this;
        v0 = v1.mLiveData; // androidx.lifecycle.LiveData
        return v0;
    }

    public void method_27581() {
        v2 = this;
        // static: androidx.arch.core.executor.ArchTaskExecutor.getInstance -> androidx.arch.core.executor.ArchTaskExecutor
        result = androidx.arch.core.executor.ArchTaskExecutor.getInstance();
        v0 = result;
        v1 = v2.mInvalidationRunnable; // java.lang.Runnable
        androidx.arch.core.executor.ArchTaskExecutor.executeOnMainThread(v0, v1);
        return;
    }

}
