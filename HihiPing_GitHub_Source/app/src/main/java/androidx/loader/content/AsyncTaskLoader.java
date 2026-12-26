package androidx.loader.content;

// Decompiled from: Landroidx/loader/content/AsyncTaskLoader;
public abstract class AsyncTaskLoader extends androidx.loader.content.Loader {

    // --- Static Fields ---
    static final boolean DEBUG;
    static java.lang.String TAG;

    // --- Instance Fields ---
    volatile androidx.loader.content.AsyncTaskLoader$LoadTask mCancellingTask;
    private final java.util.concurrent.Executor mExecutor;
     android.os.Handler mHandler;
     long mLastLoadCompleteTime;
    volatile androidx.loader.content.AsyncTaskLoader$LoadTask mTask;
     long mUpdateThrottle;

    static {
        v0 = "AsyncTaskLoader";
        androidx.loader.content.AsyncTaskLoader.TAG = v0; // static java.lang.String
        return;
    }

    public void AsyncTaskLoader(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = androidx.loader.content.ModernAsyncTask.THREAD_POOL_EXECUTOR; // static java.util.concurrent.Executor
        v1 = /* new androidx.loader.content.AsyncTaskLoader(v2, v0); */ androidx.loader.content.AsyncTaskLoader.<init>(v1, v2, v0);
        return;
    }

    private void AsyncTaskLoader(android.content.Context p0, java.util.concurrent.Executor p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v2 = /* new androidx.loader.content.Loader(v3); */ androidx.loader.content.Loader.<init>(v2, v3);
        v0 = -10000L;
        v2.mLastLoadCompleteTime = v0; // long
        v2.mExecutor = v4; // java.util.concurrent.Executor
        return;
    }

    public void method_28094() {
        v0 = this;
        return;
    }

     void method_28098() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        androidx.loader.content.AsyncTaskLoader.onCanceled(v2, v4);
        v0 = v2.mCancellingTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        if (v0 != v3) goto L_003e;
        androidx.loader.content.AsyncTaskLoader.rollbackContentChanged(v2);
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v0 = result;
        v2.mLastLoadCompleteTime = v0; // long
        v0 = 0;
        v2.mCancellingTask = v0; // androidx.loader.content.AsyncTaskLoader$LoadTask
        androidx.loader.content.AsyncTaskLoader.deliverCancellation(v2);
        androidx.loader.content.AsyncTaskLoader.executePendingTask(v2);
        return;
    }

     void method_28099() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        if (v0 == v3) goto L_001c;
        androidx.loader.content.AsyncTaskLoader.dispatchOnCancelled(v2, v3, v4);
        goto L_004e;
        // virtual: androidx.loader.content.AsyncTaskLoader.isAbandoned -> boolean
        result = androidx.loader.content.AsyncTaskLoader.isAbandoned(v2);
        v0 = result;
        if (v0 == null) goto L_0030;
        androidx.loader.content.AsyncTaskLoader.onCanceled(v2, v4);
        goto L_004e;
        androidx.loader.content.AsyncTaskLoader.commitContentChanged(v2);
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v0 = result;
        v2.mLastLoadCompleteTime = v0; // long
        v0 = 0;
        v2.mTask = v0; // androidx.loader.content.AsyncTaskLoader$LoadTask
        androidx.loader.content.AsyncTaskLoader.deliverResult(v2, v4);
        return;
    }

    public void method_28100() {
        v5 = this;
        v6 = v14;
        v7 = v15;
        v8 = v16;
        v9 = v17;
        androidx.loader.content.Loader.dump(v5, v6, v7, v8, v9);
        v0 = v5.mTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        v1 = " waiting=";
        if (v0 == null) goto L_0058;
        java.io.PrintWriter.print(v8, v6);
        v0 = "mTask=";
        java.io.PrintWriter.print(v8, v0);
        v0 = v5.mTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        java.io.PrintWriter.print(v8, v0);
        java.io.PrintWriter.print(v8, v1);
        v0 = v5.mTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        v0 = v0.waiting; // boolean
        java.io.PrintWriter.println(v8, v0);
        v0 = v5.mCancellingTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        if (v0 == null) goto L_0090;
        java.io.PrintWriter.print(v8, v6);
        v0 = "mCancellingTask=";
        java.io.PrintWriter.print(v8, v0);
        v0 = v5.mCancellingTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        java.io.PrintWriter.print(v8, v0);
        java.io.PrintWriter.print(v8, v1);
        v0 = v5.mCancellingTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        v0 = v0.waiting; // boolean
        java.io.PrintWriter.println(v8, v0);
        v0 = v5.mUpdateThrottle; // long
        v2 = 0L;
        v4 = cmp-long(v0, v2);
        if (v4 == null) goto L_00e0;
        java.io.PrintWriter.print(v8, v6);
        v0 = "mUpdateThrottle=";
        java.io.PrintWriter.print(v8, v0);
        v0 = v5.mUpdateThrottle; // long
        androidx.core.util.TimeUtils.formatDuration(v0, v1, v8);
        v0 = " mLastLoadCompleteTime=";
        java.io.PrintWriter.print(v8, v0);
        v0 = v5.mLastLoadCompleteTime; // long
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v2 = result;
        androidx.core.util.TimeUtils.formatDuration(v0, v1, v2, v3, v8);
        java.io.PrintWriter.println(v8);
        return;
    }

     void method_28101() {
        v8 = this;
        v0 = v8.mCancellingTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        if (v0 != null) goto L_009a;
        v0 = v8.mTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        if (v0 == null) goto L_009a;
        v0 = v8.mTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        v0 = v0.waiting; // boolean
        if (v0 == null) goto L_0038;
        v0 = v8.mTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        v1 = 0;
        v0.waiting = v1; // boolean
        v0 = v8.mHandler; // android.os.Handler
        v1 = v8.mTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        android.os.Handler.removeCallbacks(v0, v1);
        v0 = v8.mUpdateThrottle; // long
        v2 = 0L;
        v4 = cmp-long(v0, v2);
        if (v4 <= 0) goto L_0086;
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v0 = result;
        v2 = v8.mLastLoadCompleteTime; // long
        v4 = v8.mUpdateThrottle; // long
        v2 += v4;
        v4 = cmp-long(v0, v2);
        if (v4 >= 0) goto L_0086;
        v2 = v8.mTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        v3 = 1;
        v2.waiting = v3; // boolean
        v2 = v8.mHandler; // android.os.Handler
        v3 = v8.mTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        v4 = v8.mLastLoadCompleteTime; // long
        v6 = v8.mUpdateThrottle; // long
        v4 += v6;
        // virtual: android.os.Handler.postAtTime -> boolean
        result = android.os.Handler.postAtTime(v2, v3, v4, v5);
        return;
        v0 = v8.mTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        v1 = v8.mExecutor; // java.util.concurrent.Executor
        v2 = 0;
        v2 = (java.lang.Void[]) v0;
        // virtual: androidx.loader.content.AsyncTaskLoader$LoadTask.executeOnExecutor -> androidx.loader.content.ModernAsyncTask
        result = androidx.loader.content.AsyncTaskLoader$LoadTask.executeOnExecutor(v0, v1, v2);
        return;
    }

    public void method_28103() {
        v1 = this;
        v0 = v1.mCancellingTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        if (v0 == null) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

    public abstract void method_28104();

    protected void method_28105() {
        v4 = this;
        v0 = v4.mTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        v1 = 0;
        if (v0 == null) goto L_009a;
        v0 = v4.mStarted; // boolean
        if (v0 != null) goto L_001c;
        v0 = 1;
        v4.mContentChanged = v0; // boolean
        v0 = v4.mCancellingTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        v2 = 0;
        if (v0 == null) goto L_004e;
        v0 = v4.mTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        v0 = v0.waiting; // boolean
        if (v0 == null) goto L_0048;
        v0 = v4.mTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        v0.waiting = v1; // boolean
        v0 = v4.mHandler; // android.os.Handler
        v3 = v4.mTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        android.os.Handler.removeCallbacks(v0, v3);
        v4.mTask = v2; // androidx.loader.content.AsyncTaskLoader$LoadTask
        return v1;
        v0 = v4.mTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        v0 = v0.waiting; // boolean
        if (v0 == null) goto L_0076;
        v0 = v4.mTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        v0.waiting = v1; // boolean
        v0 = v4.mHandler; // android.os.Handler
        v3 = v4.mTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        android.os.Handler.removeCallbacks(v0, v3);
        v4.mTask = v2; // androidx.loader.content.AsyncTaskLoader$LoadTask
        return v1;
        v0 = v4.mTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        // virtual: androidx.loader.content.AsyncTaskLoader$LoadTask.cancel -> boolean
        result = androidx.loader.content.AsyncTaskLoader$LoadTask.cancel(v0, v1);
        v0 = result;
        if (v0 == null) goto L_0094;
        v1 = v4.mTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        v4.mCancellingTask = v1; // androidx.loader.content.AsyncTaskLoader$LoadTask
        androidx.loader.content.AsyncTaskLoader.cancelLoadInBackground(v4);
        v4.mTask = v2; // androidx.loader.content.AsyncTaskLoader$LoadTask
        return v0;
        return v1;
    }

    public void method_28106() {
        v0 = this;
        v1 = v6;
        return;
    }

    protected void method_28107() {
        v1 = this;
        androidx.loader.content.Loader.onForceLoad(v1);
        // virtual: androidx.loader.content.AsyncTaskLoader.cancelLoad -> boolean
        result = androidx.loader.content.AsyncTaskLoader.cancelLoad(v1);
        v0 = new androidx.loader.content.AsyncTaskLoader$LoadTask();
        v0 = /* new androidx.loader.content.AsyncTaskLoader$LoadTask(v1); */ androidx.loader.content.AsyncTaskLoader$LoadTask.<init>(v0, v1);
        v1.mTask = v0; // androidx.loader.content.AsyncTaskLoader$LoadTask
        androidx.loader.content.AsyncTaskLoader.executePendingTask(v1);
        return;
    }

    protected void method_28108() {
        v1 = this;
        // virtual: androidx.loader.content.AsyncTaskLoader.loadInBackground -> java.lang.Object
        result = androidx.loader.content.AsyncTaskLoader.loadInBackground(v1);
        v0 = result;
        return v0;
    }

    public void method_28111() {
        v3 = this;
        v4 = v0;
        v3.mUpdateThrottle = v4; // long
        v0 = 0L;
        v2 = cmp-long(v4, v0);
        if (v2 == null) goto L_0026;
        v0 = new android.os.Handler();
        v0 = /* new android.os.Handler(); */ android.os.Handler.<init>(v0);
        v3.mHandler = v0; // android.os.Handler
        return;
    }

    public void method_28112() {
        v1 = this;
        v0 = v1.mTask; // androidx.loader.content.AsyncTaskLoader$LoadTask
        if (v0 == null) goto L_0012;
        androidx.loader.content.AsyncTaskLoader$LoadTask.waitForLoader(v0);
        return;
    }

}
