package androidx.loader.content;

// Decompiled from: Landroidx/loader/content/ModernAsyncTask;
 abstract class ModernAsyncTask {

    // --- Static Fields ---
    private static final int CORE_POOL_SIZE;
    private static final int KEEP_ALIVE;
    private static java.lang.String LOG_TAG;
    private static final int MAXIMUM_POOL_SIZE;
    private static final int MESSAGE_POST_PROGRESS;
    private static final int MESSAGE_POST_RESULT;
    public static final java.util.concurrent.Executor THREAD_POOL_EXECUTOR;
    private static volatile java.util.concurrent.Executor sDefaultExecutor;
    private static androidx.loader.content.ModernAsyncTask$InternalHandler sHandler;
    private static final java.util.concurrent.BlockingQueue sPoolWorkQueue;
    private static final java.util.concurrent.ThreadFactory sThreadFactory;

    // --- Instance Fields ---
    final java.util.concurrent.atomic.AtomicBoolean mCancelled;
    private final java.util.concurrent.FutureTask mFuture;
    private volatile androidx.loader.content.ModernAsyncTask$Status mStatus;
    final java.util.concurrent.atomic.AtomicBoolean mTaskInvoked;
    private final androidx.loader.content.ModernAsyncTask$WorkerRunnable mWorker;

    static {
        v0 = "AsyncTask";
        androidx.loader.content.ModernAsyncTask.LOG_TAG = v0; // static java.lang.String
        v7 = new androidx.loader.content.ModernAsyncTask$1();
        v7 = /* new androidx.loader.content.ModernAsyncTask$1(); */ androidx.loader.content.ModernAsyncTask$1.<init>(v7);
        androidx.loader.content.ModernAsyncTask.sThreadFactory = v7; // static java.util.concurrent.ThreadFactory
        v6 = new java.util.concurrent.LinkedBlockingQueue();
        v0 = 10;
        v6 = /* new java.util.concurrent.LinkedBlockingQueue(v0); */ java.util.concurrent.LinkedBlockingQueue.<init>(v6, v0);
        androidx.loader.content.ModernAsyncTask.sPoolWorkQueue = v6; // static java.util.concurrent.BlockingQueue
        v8 = new java.util.concurrent.ThreadPoolExecutor();
        v5 = java.util.concurrent.TimeUnit.SECONDS; // static java.util.concurrent.TimeUnit
        v1 = 5;
        v2 = 128;
        v3 = 1L;
        v0 = v8;
        java.util.concurrent.ThreadPoolExecutor.<init>(v0, v1, v2, v3, v4, v5, v6, v7);
        androidx.loader.content.ModernAsyncTask.THREAD_POOL_EXECUTOR = v8; // static java.util.concurrent.Executor
        androidx.loader.content.ModernAsyncTask.sDefaultExecutor = v8; // static java.util.concurrent.Executor
        return;
    }

     void ModernAsyncTask() {
        v2 = this;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = androidx.loader.content.ModernAsyncTask$Status.PENDING; // static androidx.loader.content.ModernAsyncTask$Status
        v2.mStatus = v0; // androidx.loader.content.ModernAsyncTask$Status
        v0 = new java.util.concurrent.atomic.AtomicBoolean();
        v0 = /* new java.util.concurrent.atomic.AtomicBoolean(); */ java.util.concurrent.atomic.AtomicBoolean.<init>(v0);
        v2.mCancelled = v0; // java.util.concurrent.atomic.AtomicBoolean
        v0 = new java.util.concurrent.atomic.AtomicBoolean();
        v0 = /* new java.util.concurrent.atomic.AtomicBoolean(); */ java.util.concurrent.atomic.AtomicBoolean.<init>(v0);
        v2.mTaskInvoked = v0; // java.util.concurrent.atomic.AtomicBoolean
        v0 = new androidx.loader.content.ModernAsyncTask$2();
        v0 = /* new androidx.loader.content.ModernAsyncTask$2(v2); */ androidx.loader.content.ModernAsyncTask$2.<init>(v0, v2);
        v2.mWorker = v0; // androidx.loader.content.ModernAsyncTask$WorkerRunnable
        v1 = new androidx.loader.content.ModernAsyncTask$3();
        v1 = /* new androidx.loader.content.ModernAsyncTask$3(v2, v0); */ androidx.loader.content.ModernAsyncTask$3.<init>(v1, v2, v0);
        v2.mFuture = v1; // java.util.concurrent.FutureTask
        return;
    }

    public static void execute(java.lang.Runnable p0) {
        v1 = p0;
        v0 = androidx.loader.content.ModernAsyncTask.sDefaultExecutor; // static java.util.concurrent.Executor
        java.util.concurrent.Executor.execute(v0, v1);
        return;
    }

    private static android.os.Handler getHandler() {
        v0 = androidx.loader.content.ModernAsyncTask.class;
        synchronized (v0) {
        v1 = androidx.loader.content.ModernAsyncTask.sHandler; // static androidx.loader.content.ModernAsyncTask$InternalHandler
        if (v1 != null) goto L_001c;
        v1 = new androidx.loader.content.ModernAsyncTask$InternalHandler();
        v1 = /* new androidx.loader.content.ModernAsyncTask$InternalHandler(); */ androidx.loader.content.ModernAsyncTask$InternalHandler.<init>(v1);
        androidx.loader.content.ModernAsyncTask.sHandler = v1; // static androidx.loader.content.ModernAsyncTask$InternalHandler
        v1 = androidx.loader.content.ModernAsyncTask.sHandler; // static androidx.loader.content.ModernAsyncTask$InternalHandler
        } // end synchronized v0
        return v1;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public static void setDefaultExecutor(java.util.concurrent.Executor p0) {
        v0 = p0;
        androidx.loader.content.ModernAsyncTask.sDefaultExecutor = v0; // static java.util.concurrent.Executor
        return;
    }

    public final void method_28323() {
        v2 = this;
        v3 = v8;
        v0 = v2.mCancelled; // java.util.concurrent.atomic.AtomicBoolean
        v1 = 1;
        java.util.concurrent.atomic.AtomicBoolean.set(v0, v1);
        v0 = v2.mFuture; // java.util.concurrent.FutureTask
        // virtual: java.util.concurrent.FutureTask.cancel -> boolean
        result = java.util.concurrent.FutureTask.cancel(v0, v3);
        v0 = result;
        return v0;
    }

    protected abstract void method_28324();

    public final void method_28325() {
        v1 = this;
        v2 = v7;
        v0 = androidx.loader.content.ModernAsyncTask.sDefaultExecutor; // static java.util.concurrent.Executor
        // virtual: androidx.loader.content.ModernAsyncTask.executeOnExecutor -> androidx.loader.content.ModernAsyncTask
        result = androidx.loader.content.ModernAsyncTask.executeOnExecutor(v1, v0, v2);
        v0 = result;
        return v0;
    }

    public final void method_28327() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mStatus; // androidx.loader.content.ModernAsyncTask$Status
        v1 = androidx.loader.content.ModernAsyncTask$Status.PENDING; // static androidx.loader.content.ModernAsyncTask$Status
        if (v0 == v1) goto L_0068;
        v0 = androidx.loader.content.ModernAsyncTask$4.$SwitchMap$androidx$loader$content$ModernAsyncTask$Status; // static int[]
        v1 = v2.mStatus; // androidx.loader.content.ModernAsyncTask$Status
        // virtual: androidx.loader.content.ModernAsyncTask$Status.ordinal -> int
        result = androidx.loader.content.ModernAsyncTask$Status.ordinal(v1);
        v1 = result;
        v0 = v0[v0];
        switch (v0) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalStateException();
        v1 = "We should never reach this state";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "Cannot execute task: the task has already been executed (a task can be executed only once)";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "Cannot execute task: the task is already running.";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        v0 = androidx.loader.content.ModernAsyncTask$Status.RUNNING; // static androidx.loader.content.ModernAsyncTask$Status
        v2.mStatus = v0; // androidx.loader.content.ModernAsyncTask$Status
        androidx.loader.content.ModernAsyncTask.onPreExecute(v2);
        v0 = v2.mWorker; // androidx.loader.content.ModernAsyncTask$WorkerRunnable
        v0.mParams = v4; // java.lang.Object[]
        v0 = v2.mFuture; // java.util.concurrent.FutureTask
        java.util.concurrent.Executor.execute(v3, v0);
        return v2;
        v0 = v1;
        v0 = 0.0f; // 0x00000000
        v0 = result;
    }

     void method_28328() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.loader.content.ModernAsyncTask.isCancelled -> boolean
        result = androidx.loader.content.ModernAsyncTask.isCancelled(v1);
        v0 = result;
        if (v0 == null) goto L_001c;
        androidx.loader.content.ModernAsyncTask.onCancelled(v1, v2);
        goto L_0022;
        androidx.loader.content.ModernAsyncTask.onPostExecute(v1, v2);
        v0 = androidx.loader.content.ModernAsyncTask$Status.FINISHED; // static androidx.loader.content.ModernAsyncTask$Status
        v1.mStatus = v0; // androidx.loader.content.ModernAsyncTask$Status
        return;
    }

    public final void method_28329() {
        v1 = this;
        v0 = v1.mFuture; // java.util.concurrent.FutureTask
        // virtual: java.util.concurrent.FutureTask.get -> java.lang.Object
        result = java.util.concurrent.FutureTask.get(v0);
        v0 = result;
        return v0;
    }

    public final void method_28330() {
        v1 = this;
        v2 = v0;
        v4 = v11;
        v0 = v1.mFuture; // java.util.concurrent.FutureTask
        // virtual: java.util.concurrent.FutureTask.get -> java.lang.Object
        result = java.util.concurrent.FutureTask.get(v0, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public final void method_28332() {
        v1 = this;
        v0 = v1.mStatus; // androidx.loader.content.ModernAsyncTask$Status
        return v0;
    }

    public final void method_28333() {
        v1 = this;
        v0 = v1.mCancelled; // java.util.concurrent.atomic.AtomicBoolean
        // virtual: java.util.concurrent.atomic.AtomicBoolean.get -> boolean
        result = java.util.concurrent.atomic.AtomicBoolean.get(v0);
        v0 = result;
        return v0;
    }

    protected void method_28334() {
        v0 = this;
        return;
    }

    protected void method_28335() {
        v0 = this;
        v1 = v6;
        androidx.loader.content.ModernAsyncTask.onCancelled(v0);
        return;
    }

    protected void method_28336() {
        v0 = this;
        v1 = v6;
        return;
    }

    protected void method_28337() {
        v0 = this;
        return;
    }

    protected void method_28338() {
        v0 = this;
        v1 = v6;
        return;
    }

     void method_28339() {
        v5 = this;
        v6 = v11;
        // static: androidx.loader.content.ModernAsyncTask.getHandler -> android.os.Handler
        result = androidx.loader.content.ModernAsyncTask.getHandler();
        v0 = result;
        v1 = new androidx.loader.content.ModernAsyncTask$AsyncTaskResult();
        v2 = 1;
        v3 = new java.lang.Object[v2];
        v4 = 0;
        v0[v3] = v6;
        v1 = /* new androidx.loader.content.ModernAsyncTask$AsyncTaskResult(v5, v3); */ androidx.loader.content.ModernAsyncTask$AsyncTaskResult.<init>(v1, v5, v3);
        // virtual: android.os.Handler.obtainMessage -> android.os.Message
        result = android.os.Handler.obtainMessage(v0, v2, v1);
        v0 = result;
        android.os.Message.sendToTarget(v0);
        return v6;
    }

     void method_28340() {
        v1 = this;
        v2 = v7;
        v0 = v1.mTaskInvoked; // java.util.concurrent.atomic.AtomicBoolean
        // virtual: java.util.concurrent.atomic.AtomicBoolean.get -> boolean
        result = java.util.concurrent.atomic.AtomicBoolean.get(v0);
        v0 = result;
        if (v0 != null) goto L_001e;
        // virtual: androidx.loader.content.ModernAsyncTask.postResult -> java.lang.Object
        result = androidx.loader.content.ModernAsyncTask.postResult(v1, v2);
        return;
    }

    protected final void method_28341() {
        v3 = this;
        v4 = v9;
        // virtual: androidx.loader.content.ModernAsyncTask.isCancelled -> boolean
        result = androidx.loader.content.ModernAsyncTask.isCancelled(v3);
        v0 = result;
        if (v0 != null) goto L_0036;
        // static: androidx.loader.content.ModernAsyncTask.getHandler -> android.os.Handler
        result = androidx.loader.content.ModernAsyncTask.getHandler();
        v0 = result;
        v1 = 2;
        v2 = new androidx.loader.content.ModernAsyncTask$AsyncTaskResult();
        v2 = /* new androidx.loader.content.ModernAsyncTask$AsyncTaskResult(v3, v4); */ androidx.loader.content.ModernAsyncTask$AsyncTaskResult.<init>(v2, v3, v4);
        // virtual: android.os.Handler.obtainMessage -> android.os.Message
        result = android.os.Handler.obtainMessage(v0, v1, v2);
        v0 = result;
        android.os.Message.sendToTarget(v0);
        return;
    }

}

// --- Inner/Anonymous class: ModernAsyncTask$1 ---
// Decompiled from: Landroidx/loader/content/ModernAsyncTask$1;
final class ModernAsyncTask$1 implements java.util.concurrent.ThreadFactory {


    // --- Instance Fields ---
    private final java.util.concurrent.atomic.AtomicInteger mCount;

     void 1() {
        v2 = this;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = new java.util.concurrent.atomic.AtomicInteger();
        v1 = 1;
        v0 = /* new java.util.concurrent.atomic.AtomicInteger(v1); */ java.util.concurrent.atomic.AtomicInteger.<init>(v0, v1);
        v2.mCount = v0; // java.util.concurrent.atomic.AtomicInteger
        return;
    }

    public void method_28267() {
        v3 = this;
        v4 = v9;
        v0 = new java.lang.Thread();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "ModernAsyncTask #";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v3.mCount; // java.util.concurrent.atomic.AtomicInteger
        // virtual: java.util.concurrent.atomic.AtomicInteger.getAndIncrement -> int
        result = java.util.concurrent.atomic.AtomicInteger.getAndIncrement(v2);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.Thread(v4, v1); */ java.lang.Thread.<init>(v0, v4, v1);
        return v0;
    }

}

// --- Inner/Anonymous class: ModernAsyncTask$WorkerRunnable ---
// Decompiled from: Landroidx/loader/content/ModernAsyncTask$WorkerRunnable;
 abstract class ModernAsyncTask$WorkerRunnable implements java.util.concurrent.Callable {


    // --- Instance Fields ---
     java.lang.Object[] mParams;

     void WorkerRunnable() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

}

// --- Inner/Anonymous class: ModernAsyncTask$2 ---
// Decompiled from: Landroidx/loader/content/ModernAsyncTask$2;
 class ModernAsyncTask$2 extends androidx.loader.content.ModernAsyncTask$WorkerRunnable {


    // --- Instance Fields ---
    final androidx.loader.content.ModernAsyncTask this$0;

     void 2(androidx.loader.content.ModernAsyncTask p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.loader.content.ModernAsyncTask
        v0 = /* new androidx.loader.content.ModernAsyncTask$WorkerRunnable(); */ androidx.loader.content.ModernAsyncTask$WorkerRunnable.<init>(v0);
        return;
    }

    public void method_28271() {
        v4 = this;
        v0 = v4.this$0; // androidx.loader.content.ModernAsyncTask
        v0 = v0.mTaskInvoked; // java.util.concurrent.atomic.AtomicBoolean
        v1 = 1;
        java.util.concurrent.atomic.AtomicBoolean.set(v0, v1);
        v0 = 0;
        v2 = 10;
        android.os.Process.setThreadPriority(v2);
        v2 = v4.this$0; // androidx.loader.content.ModernAsyncTask
        v3 = v4.mParams; // java.lang.Object[]
        // virtual: androidx.loader.content.ModernAsyncTask.doInBackground -> java.lang.Object
        result = androidx.loader.content.ModernAsyncTask.doInBackground(v2, v3);
        v2 = result;
        v0 = v2;
        android.os.Binder.flushPendingCommands();
        v1 = v4.this$0; // androidx.loader.content.ModernAsyncTask
        // virtual: androidx.loader.content.ModernAsyncTask.postResult -> java.lang.Object
        result = androidx.loader.content.ModernAsyncTask.postResult(v1, v0);
        return v0;
        v2 = exception;
        v3 = v4.this$0; // androidx.loader.content.ModernAsyncTask
        v3 = v3.mCancelled; // java.util.concurrent.atomic.AtomicBoolean
        java.util.concurrent.atomic.AtomicBoolean.set(v3, v1);
        throw v2;
        v1 = exception;
        v2 = v4.this$0; // androidx.loader.content.ModernAsyncTask
        // virtual: androidx.loader.content.ModernAsyncTask.postResult -> java.lang.Object
        result = androidx.loader.content.ModernAsyncTask.postResult(v2, v0);
        throw v1;
    }

}

// --- Inner/Anonymous class: ModernAsyncTask$3 ---
// Decompiled from: Landroidx/loader/content/ModernAsyncTask$3;
 class ModernAsyncTask$3 extends java.util.concurrent.FutureTask {


    // --- Instance Fields ---
    final androidx.loader.content.ModernAsyncTask this$0;

     void 3(androidx.loader.content.ModernAsyncTask p0, java.util.concurrent.Callable p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0.this$0 = v1; // androidx.loader.content.ModernAsyncTask
        v0 = /* new java.util.concurrent.FutureTask(v2); */ java.util.concurrent.FutureTask.<init>(v0, v2);
        return;
    }

    protected void method_28275() {
        v4 = this;
        v0 = "An error occurred while executing doInBackground()";
        // virtual: androidx.loader.content.ModernAsyncTask$3.get -> java.lang.Object
        result = androidx.loader.content.ModernAsyncTask$3.get(v4);
        v1 = result;
        v2 = v4.this$0; // androidx.loader.content.ModernAsyncTask
        androidx.loader.content.ModernAsyncTask.postResultIfNotInvoked(v2, v1);
        goto L_0060;
        v1 = exception;
        v2 = new java.lang.RuntimeException();
        v2 = /* new java.lang.RuntimeException(v0, v1); */ java.lang.RuntimeException.<init>(v2, v0, v1);
        throw v2;
        v0 = exception;
        v1 = v4.this$0; // androidx.loader.content.ModernAsyncTask
        v2 = 0;
        androidx.loader.content.ModernAsyncTask.postResultIfNotInvoked(v1, v2);
        goto L_0060;
        v1 = exception;
        v2 = new java.lang.RuntimeException();
        // virtual: java.util.concurrent.ExecutionException.getCause -> java.lang.Throwable
        result = java.util.concurrent.ExecutionException.getCause(v1);
        v3 = result;
        v2 = /* new java.lang.RuntimeException(v0, v3); */ java.lang.RuntimeException.<init>(v2, v0, v3);
        throw v2;
        v0 = exception;
        v1 = "AsyncTask";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v0);
        return;
    }

}

// --- Inner/Anonymous class: ModernAsyncTask$4 ---
// Decompiled from: Landroidx/loader/content/ModernAsyncTask$4;
 class ModernAsyncTask$4 {

    // --- Static Fields ---
    static final int[] $SwitchMap$androidx$loader$content$ModernAsyncTask$Status;

    static {
        // static: androidx.loader.content.ModernAsyncTask$Status.values -> androidx.loader.content.ModernAsyncTask$Status[]
        result = androidx.loader.content.ModernAsyncTask$Status.values();
        v0 = result;
        v0 = v0.length;
        v0 = new int[v0];
        androidx.loader.content.ModernAsyncTask$4.$SwitchMap$androidx$loader$content$ModernAsyncTask$Status = v0; // static int[]
        v1 = androidx.loader.content.ModernAsyncTask$Status.RUNNING; // static androidx.loader.content.ModernAsyncTask$Status
        // virtual: androidx.loader.content.ModernAsyncTask$Status.ordinal -> int
        result = androidx.loader.content.ModernAsyncTask$Status.ordinal(v1);
        v1 = result;
        v2 = 1;
        v0[v0] = v2;
        goto L_0028;
        v0 = exception;
        v0 = androidx.loader.content.ModernAsyncTask$4.$SwitchMap$androidx$loader$content$ModernAsyncTask$Status; // static int[]
        v1 = androidx.loader.content.ModernAsyncTask$Status.FINISHED; // static androidx.loader.content.ModernAsyncTask$Status
        // virtual: androidx.loader.content.ModernAsyncTask$Status.ordinal -> int
        result = androidx.loader.content.ModernAsyncTask$Status.ordinal(v1);
        v1 = result;
        v2 = 2;
        v0[v0] = v2;
        goto L_0042;
        v0 = exception;
        return;
    }

}

// --- Inner/Anonymous class: ModernAsyncTask$AsyncTaskResult ---
// Decompiled from: Landroidx/loader/content/ModernAsyncTask$AsyncTaskResult;
 class ModernAsyncTask$AsyncTaskResult {


    // --- Instance Fields ---
    final java.lang.Object[] mData;
    final androidx.loader.content.ModernAsyncTask mTask;

     void AsyncTaskResult(androidx.loader.content.ModernAsyncTask p0, java.lang.Object[] p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mTask = v1; // androidx.loader.content.ModernAsyncTask
        v0.mData = v2; // java.lang.Object[]
        return;
    }

}

// --- Inner/Anonymous class: ModernAsyncTask$InternalHandler ---
// Decompiled from: Landroidx/loader/content/ModernAsyncTask$InternalHandler;
 class ModernAsyncTask$InternalHandler extends android.os.Handler {


     void InternalHandler() {
        v1 = this;
        // static: android.os.Looper.getMainLooper -> android.os.Looper
        result = android.os.Looper.getMainLooper();
        v0 = result;
        v1 = /* new android.os.Handler(v0); */ android.os.Handler.<init>(v1, v0);
        return;
    }

    public void method_28285() {
        v4 = this;
        v5 = v10;
        v0 = v5.obj; // java.lang.Object
        v0 = (androidx.loader.content.ModernAsyncTask$AsyncTaskResult) v0;
        v1 = v5.what; // int
        switch (v1) { /* packed/sparse-switch */ }
        goto L_0042;
        v1 = v0.mTask; // androidx.loader.content.ModernAsyncTask
        v2 = v0.mData; // java.lang.Object[]
        androidx.loader.content.ModernAsyncTask.onProgressUpdate(v1, v2);
        goto L_0042;
        v1 = v0.mTask; // androidx.loader.content.ModernAsyncTask
        v2 = v0.mData; // java.lang.Object[]
        v3 = 0;
        v2 = v0[v2];
        androidx.loader.content.ModernAsyncTask.finish(v1, v2);
        return;
        v0 = v1;
        v0 = result;
        v0 = v0;
    }

}

// --- Inner/Anonymous class: ModernAsyncTask$Status ---
// Decompiled from: Landroidx/loader/content/ModernAsyncTask$Status;
public final enum ModernAsyncTask$Status {

    // --- Static Fields ---
    private static final androidx.loader.content.ModernAsyncTask$Status[] $VALUES;
    public static final androidx.loader.content.ModernAsyncTask$Status FINISHED;
    public static final androidx.loader.content.ModernAsyncTask$Status PENDING;
    public static final androidx.loader.content.ModernAsyncTask$Status RUNNING;

    static {
        v0 = new androidx.loader.content.ModernAsyncTask$Status();
        v1 = "PENDING";
        v2 = 0;
        v0 = /* new androidx.loader.content.ModernAsyncTask$Status(v1, v2); */ androidx.loader.content.ModernAsyncTask$Status.<init>(v0, v1, v2);
        androidx.loader.content.ModernAsyncTask$Status.PENDING = v0; // static androidx.loader.content.ModernAsyncTask$Status
        v1 = new androidx.loader.content.ModernAsyncTask$Status();
        v3 = "RUNNING";
        v4 = 1;
        v1 = /* new androidx.loader.content.ModernAsyncTask$Status(v3, v4); */ androidx.loader.content.ModernAsyncTask$Status.<init>(v1, v3, v4);
        androidx.loader.content.ModernAsyncTask$Status.RUNNING = v1; // static androidx.loader.content.ModernAsyncTask$Status
        v3 = new androidx.loader.content.ModernAsyncTask$Status();
        v5 = "FINISHED";
        v6 = 2;
        v3 = /* new androidx.loader.content.ModernAsyncTask$Status(v5, v6); */ androidx.loader.content.ModernAsyncTask$Status.<init>(v3, v5, v6);
        androidx.loader.content.ModernAsyncTask$Status.FINISHED = v3; // static androidx.loader.content.ModernAsyncTask$Status
        v5 = 3;
        v5 = new androidx.loader.content.ModernAsyncTask$Status[v5];
        v0[v5] = v0;
        v0[v5] = v1;
        v0[v5] = v3;
        androidx.loader.content.ModernAsyncTask$Status.$VALUES = v5; // static androidx.loader.content.ModernAsyncTask$Status[]
        return;
    }

    private void Status(java.lang.String p0, int p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new java.lang.Enum(v1, v2); */ java.lang.Enum.<init>(v0, v1, v2);
        return;
    }

    public static androidx.loader.content.ModernAsyncTask$Status valueOf(java.lang.String p0) {
        v1 = p0;
        v0 = androidx.loader.content.ModernAsyncTask$Status.class;
        // static: java.lang.Enum.valueOf -> java.lang.Enum
        result = java.lang.Enum.valueOf(v0, v1);
        v0 = result;
        v0 = (androidx.loader.content.ModernAsyncTask$Status) v0;
        return v0;
    }

    public static androidx.loader.content.ModernAsyncTask$Status[] values() {
        v0 = androidx.loader.content.ModernAsyncTask$Status.$VALUES; // static androidx.loader.content.ModernAsyncTask$Status[]
        // virtual: androidx.loader.content.ModernAsyncTask$Status[].clone -> java.lang.Object
        result = androidx.loader.content.ModernAsyncTask$Status[].clone(v0);
        v0 = result;
        v0 = (androidx.loader.content.ModernAsyncTask$Status[]) v0;
        return v0;
    }

}
