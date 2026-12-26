package androidx.core.app;

// Decompiled from: Landroidx/core/app/JobIntentService;
public abstract class JobIntentService extends android.app.Service {

    // --- Static Fields ---
    static final boolean DEBUG;
    static java.lang.String TAG;
    static final java.util.HashMap sClassWorkEnqueuer;
    static final java.lang.Object sLock;

    // --- Instance Fields ---
    final java.util.ArrayList mCompatQueue;
     androidx.core.app.JobIntentService$WorkEnqueuer mCompatWorkEnqueuer;
     androidx.core.app.JobIntentService$CommandProcessor mCurProcessor;
     boolean mDestroyed;
     boolean mInterruptIfStopped;
     androidx.core.app.JobIntentService$CompatJobEngine mJobImpl;
     boolean mStopped;

    static {
        v0 = "JobIntentService";
        androidx.core.app.JobIntentService.TAG = v0; // static java.lang.String
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        androidx.core.app.JobIntentService.sLock = v0; // static java.lang.Object
        v0 = new java.util.HashMap();
        v0 = /* new java.util.HashMap(); */ java.util.HashMap.<init>(v0);
        androidx.core.app.JobIntentService.sClassWorkEnqueuer = v0; // static java.util.HashMap
        return;
    }

    public void JobIntentService() {
        v2 = this;
        v2 = /* new android.app.Service(); */ android.app.Service.<init>(v2);
        v0 = 0;
        v2.mInterruptIfStopped = v0; // boolean
        v2.mStopped = v0; // boolean
        v2.mDestroyed = v0; // boolean
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_002c;
        v0 = 0;
        v2.mCompatQueue = v0; // java.util.ArrayList
        goto L_003a;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v2.mCompatQueue = v0; // java.util.ArrayList
        return;
    }

    public static void enqueueWork(android.content.Context p0, android.content.ComponentName p1, int p2, android.content.Intent p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        if (v5 == null) goto L_003a;
        v0 = androidx.core.app.JobIntentService.sLock; // static java.lang.Object
        synchronized (v0) {
        v1 = 1;
        // static: androidx.core.app.JobIntentService.getWorkEnqueuer -> androidx.core.app.JobIntentService$WorkEnqueuer
        result = androidx.core.app.JobIntentService.getWorkEnqueuer(v2, v3, v1, v4);
        v1 = result;
        androidx.core.app.JobIntentService$WorkEnqueuer.ensureJobId(v1, v4);
        androidx.core.app.JobIntentService$WorkEnqueuer.enqueueWork(v1, v5);
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "work must not be null";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public static void enqueueWork(android.content.Context p0, java.lang.Class p1, int p2, android.content.Intent p3) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v0 = new android.content.ComponentName();
        v0 = /* new android.content.ComponentName(v1, v2); */ android.content.ComponentName.<init>(v0, v1, v2);
        androidx.core.app.JobIntentService.enqueueWork(v1, v0, v3, v4);
        return;
    }

    static androidx.core.app.JobIntentService$WorkEnqueuer getWorkEnqueuer(android.content.Context p0, android.content.ComponentName p1, boolean p2, int p3) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v0 = androidx.core.app.JobIntentService.sClassWorkEnqueuer; // static java.util.HashMap
        // virtual: java.util.HashMap.get -> java.lang.Object
        result = java.util.HashMap.get(v0, v5);
        v1 = result;
        v1 = (androidx.core.app.JobIntentService$WorkEnqueuer) v0;
        if (v1 != null) goto L_0066;
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 26;
        if (v2 < v3) goto L_0054;
        if (v6 == null) goto L_0042;
        v2 = new androidx.core.app.JobIntentService$JobWorkEnqueuer();
        v2 = /* new androidx.core.app.JobIntentService$JobWorkEnqueuer(v4, v5, v7); */ androidx.core.app.JobIntentService$JobWorkEnqueuer.<init>(v2, v4, v5, v7);
        v1 = v2;
        goto L_0060;
        v0 = new java.lang.IllegalArgumentException();
        v2 = "Can't be here without a job id";
        v0 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v0, v2);
        throw v0;
        v2 = new androidx.core.app.JobIntentService$CompatWorkEnqueuer();
        v2 = /* new androidx.core.app.JobIntentService$CompatWorkEnqueuer(v4, v5); */ androidx.core.app.JobIntentService$CompatWorkEnqueuer.<init>(v2, v4, v5);
        v1 = v2;
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v5, v1);
        return v1;
    }

     android.view.ViewGroup$LayoutParams generateLayoutParams(android.util.AttributeSet p0) {
        v3 = this;
        v0 = v3.mJobImpl; // androidx.core.app.JobIntentService$CompatJobEngine
        if (v0 == null) goto L_0016;
        // interface: androidx.core.app.JobIntentService$CompatJobEngine.dequeueWork -> androidx.core.app.JobIntentService$GenericWorkItem
        result = androidx.core.app.JobIntentService$CompatJobEngine.dequeueWork(v0);
        v0 = result;
        return v0;
        v0 = v3.mCompatQueue; // java.util.ArrayList
        synchronized (v0) {
        v1 = v3.mCompatQueue; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v1 <= 0) goto L_0042;
        v1 = v3.mCompatQueue; // java.util.ArrayList
        v2 = 0;
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v1, v2);
        v1 = result;
        v1 = (androidx.core.app.JobIntentService$GenericWorkItem) v0;
        } // end synchronized v0
        return v1;
        v1 = 0;
        } // end synchronized v0
        return v1;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

     android.view.ViewGroup$LayoutParams generateLayoutParams(android.view.ViewGroup$LayoutParams p0) {
        v2 = this;
        v0 = v2.mCurProcessor; // androidx.core.app.JobIntentService$CommandProcessor
        if (v0 == null) goto L_0016;
        v1 = v2.mInterruptIfStopped; // boolean
        // virtual: androidx.core.app.JobIntentService$CommandProcessor.cancel -> boolean
        result = androidx.core.app.JobIntentService$CommandProcessor.cancel(v0, v1);
        v0 = 1;
        v2.mStopped = v0; // boolean
        // virtual: androidx.core.app.JobIntentService.onStopCurrentWork -> boolean
        result = androidx.core.app.JobIntentService.onStopCurrentWork(v2);
        v0 = result;
        return v0;
    }

     com.google.android.material.appbar.AppBarLayout$LayoutParams generateLayoutParams(android.util.AttributeSet p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mCurProcessor; // androidx.core.app.JobIntentService$CommandProcessor
        if (v0 != null) goto L_0044;
        v0 = new androidx.core.app.JobIntentService$CommandProcessor();
        v0 = /* new androidx.core.app.JobIntentService$CommandProcessor(v3); */ androidx.core.app.JobIntentService$CommandProcessor.<init>(v0, v3);
        v3.mCurProcessor = v0; // androidx.core.app.JobIntentService$CommandProcessor
        v0 = v3.mCompatWorkEnqueuer; // androidx.core.app.JobIntentService$WorkEnqueuer
        if (v0 == null) goto L_0030;
        if (v4 == null) goto L_0030;
        androidx.core.app.JobIntentService$WorkEnqueuer.serviceProcessingStarted(v0);
        v0 = v3.mCurProcessor; // androidx.core.app.JobIntentService$CommandProcessor
        v1 = android.os.AsyncTask.THREAD_POOL_EXECUTOR; // static java.util.concurrent.Executor
        v2 = 0;
        v2 = new java.lang.Void[v2];
        // virtual: androidx.core.app.JobIntentService$CommandProcessor.executeOnExecutor -> android.os.AsyncTask
        result = androidx.core.app.JobIntentService$CommandProcessor.executeOnExecutor(v0, v1, v2);
        return;
    }

    public int getChildCount() {
        v1 = this;
        v0 = v1.mStopped; // boolean
        return v0;
    }

    public android.content.Context getContext() {
        v1 = this;
        v2 = v7;
        v0 = v1.mJobImpl; // androidx.core.app.JobIntentService$CompatJobEngine
        if (v0 == null) goto L_001a;
        // interface: androidx.core.app.JobIntentService$CompatJobEngine.compatGetBinder -> android.os.IBinder
        result = androidx.core.app.JobIntentService$CompatJobEngine.compatGetBinder(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public int getDownNestedPreScrollRange() {
        v3 = this;
        android.app.Service.onCreate(v3);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 0;
        v2 = 26;
        if (v0 < v2) goto L_002c;
        v0 = new androidx.core.app.JobIntentService$JobServiceEngineImpl();
        v0 = /* new androidx.core.app.JobIntentService$JobServiceEngineImpl(v3); */ androidx.core.app.JobIntentService$JobServiceEngineImpl.<init>(v0, v3);
        v3.mJobImpl = v0; // androidx.core.app.JobIntentService$CompatJobEngine
        v3.mCompatWorkEnqueuer = v1; // androidx.core.app.JobIntentService$WorkEnqueuer
        goto L_0050;
        v3.mJobImpl = v1; // androidx.core.app.JobIntentService$CompatJobEngine
        v0 = new android.content.ComponentName();
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v3);
        v1 = result;
        v0 = /* new android.content.ComponentName(v3, v1); */ android.content.ComponentName.<init>(v0, v3, v1);
        v1 = 0;
        // static: androidx.core.app.JobIntentService.getWorkEnqueuer -> androidx.core.app.JobIntentService$WorkEnqueuer
        result = androidx.core.app.JobIntentService.getWorkEnqueuer(v3, v0, v1, v1);
        v1 = result;
        v3.mCompatWorkEnqueuer = v1; // androidx.core.app.JobIntentService$WorkEnqueuer
        return;
    }

    public int getDownNestedScrollRange() {
        v2 = this;
        android.app.Service.onDestroy(v2);
        v0 = v2.mCompatQueue; // java.util.ArrayList
        if (v0 == null) goto L_002e;
        synchronized (v0) {
        v1 = 1;
        v2.mDestroyed = v1; // boolean
        v1 = v2.mCompatWorkEnqueuer; // androidx.core.app.JobIntentService$WorkEnqueuer
        androidx.core.app.JobIntentService$WorkEnqueuer.serviceProcessingFinished(v1);
        } // end synchronized v0
        goto L_002e;
        v1 = exception;
        } // end synchronized v0
        throw v1;
        return;
    }

    protected abstract int getHeight();

    public android.view.ViewGroup$LayoutParams getLayoutParams() {
        v4 = this;
        v5 = v12;
        v6 = v13;
        v7 = v14;
        v0 = v4.mCompatQueue; // java.util.ArrayList
        if (v0 == null) goto L_0062;
        v0 = v4.mCompatWorkEnqueuer; // androidx.core.app.JobIntentService$WorkEnqueuer
        androidx.core.app.JobIntentService$WorkEnqueuer.serviceStartReceived(v0);
        v0 = v4.mCompatQueue; // java.util.ArrayList
        synchronized (v0) {
        v1 = v4.mCompatQueue; // java.util.ArrayList
        v2 = new androidx.core.app.JobIntentService$CompatWorkItem();
        if (v5 == null) goto L_0038;
        v3 = v5;
        goto L_0042;
        v3 = new android.content.Intent();
        v3 = /* new android.content.Intent(); */ android.content.Intent.<init>(v3);
        v2 = /* new androidx.core.app.JobIntentService$CompatWorkItem(v4, v3, v7); */ androidx.core.app.JobIntentService$CompatWorkItem.<init>(v2, v4, v3, v7);
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v1, v2);
        v1 = 1;
        androidx.core.app.JobIntentService.ensureProcessorRunningLocked(v4, v1);
        } // end synchronized v0
        v0 = 3;
        return v0;
        v1 = exception;
        } // end synchronized v0
        throw v1;
        v0 = 2;
        return v0;
    }

    public int getMinimumHeightForVisibleOverlappingContent() {
        v1 = this;
        v0 = 1;
        return v0;
    }

     int getPendingAction() {
        v2 = this;
        v0 = v2.mCompatQueue; // java.util.ArrayList
        if (v0 == null) goto L_004e;
        synchronized (v0) {
        v1 = 0;
        v2.mCurProcessor = v1; // androidx.core.app.JobIntentService$CommandProcessor
        v1 = v2.mCompatQueue; // java.util.ArrayList
        if (v1 == null) goto L_0032;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v1 <= 0) goto L_0032;
        v1 = 0;
        androidx.core.app.JobIntentService.ensureProcessorRunningLocked(v2, v1);
        goto L_0044;
        v1 = v2.mDestroyed; // boolean
        if (v1 != null) goto L_0044;
        v1 = v2.mCompatWorkEnqueuer; // androidx.core.app.JobIntentService$WorkEnqueuer
        androidx.core.app.JobIntentService$WorkEnqueuer.serviceProcessingFinished(v1);
        } // end synchronized v0
        goto L_004e;
        v1 = exception;
        } // end synchronized v0
        throw v1;
        return;
    }

    public float getTargetElevation() {
        v0 = this;
        v1 = v6;
        v0.mInterruptIfStopped = v1; // boolean
        return;
    }

}
