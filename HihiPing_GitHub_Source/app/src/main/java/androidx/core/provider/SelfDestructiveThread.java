package androidx.core.provider;

// Decompiled from: Landroidx/core/provider/SelfDestructiveThread;
public class SelfDestructiveThread {

    // --- Static Fields ---
    private static final int MSG_DESTRUCTION;
    private static final int MSG_INVOKE_RUNNABLE;

    // --- Instance Fields ---
    private android.os.Handler$Callback mCallback;
    private final int mDestructAfterMillisec;
    private int mGeneration;
    private android.os.Handler mHandler;
    private final java.lang.Object mLock;
    private final int mPriority;
    private android.os.HandlerThread mThread;
    private final java.lang.String mThreadName;

    public void SelfDestructiveThread(java.lang.String p0, int p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v1.mLock = v0; // java.lang.Object
        v0 = new androidx.core.provider.SelfDestructiveThread$1();
        v0 = /* new androidx.core.provider.SelfDestructiveThread$1(v1); */ androidx.core.provider.SelfDestructiveThread$1.<init>(v0, v1);
        v1.mCallback = v0; // android.os.Handler$Callback
        v1.mThreadName = v2; // java.lang.String
        v1.mPriority = v3; // int
        v1.mDestructAfterMillisec = v4; // int
        v0 = 0;
        v1.mGeneration = v0; // int
        return;
    }

    private void post(java.lang.Runnable p0) {
        v5 = this;
        v6 = p0;
        v0 = v5.mLock; // java.lang.Object
        synchronized (v0) {
        v1 = v5.mThread; // android.os.HandlerThread
        v2 = 1;
        if (v1 != null) goto L_005c;
        v1 = new android.os.HandlerThread();
        v3 = v5.mThreadName; // java.lang.String
        v4 = v5.mPriority; // int
        v1 = /* new android.os.HandlerThread(v3, v4); */ android.os.HandlerThread.<init>(v1, v3, v4);
        v5.mThread = v1; // android.os.HandlerThread
        android.os.HandlerThread.start(v1);
        v1 = new android.os.Handler();
        v3 = v5.mThread; // android.os.HandlerThread
        // virtual: android.os.HandlerThread.getLooper -> android.os.Looper
        result = android.os.HandlerThread.getLooper(v3);
        v3 = result;
        v4 = v5.mCallback; // android.os.Handler$Callback
        v1 = /* new android.os.Handler(v3, v4); */ android.os.Handler.<init>(v1, v3, v4);
        v5.mHandler = v1; // android.os.Handler
        v1 = v5.mGeneration; // int
        v1 += v2;
        v5.mGeneration = v1; // int
        v1 = v5.mHandler; // android.os.Handler
        v3 = 0;
        android.os.Handler.removeMessages(v1, v3);
        v1 = v5.mHandler; // android.os.Handler
        // virtual: android.os.Handler.obtainMessage -> android.os.Message
        result = android.os.Handler.obtainMessage(v1, v2, v6);
        v2 = result;
        // virtual: android.os.Handler.sendMessage -> boolean
        result = android.os.Handler.sendMessage(v1, v2);
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public void SelfDestructiveThread(android.content.Context p0, android.util.AttributeSet p1) {
        v2 = this;
        v0 = v2.mLock; // java.lang.Object
        synchronized (v0) {
        v1 = v2.mGeneration; // int
        } // end synchronized v0
        return v1;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public int access$000(com.google.android.material.transformation.ExpandableBehavior p0) {
        v2 = this;
        v0 = v2.mLock; // java.lang.Object
        synchronized (v0) {
        v1 = v2.mThread; // android.os.HandlerThread
        if (v1 == null) goto L_0016;
        v1 = 1;
        goto L_0018;
        v1 = 0;
        } // end synchronized v0
        return v1;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

     boolean didStateChange(boolean p0) {
        v3 = this;
        v0 = v3.mLock; // java.lang.Object
        synchronized (v0) {
        v1 = v3.mHandler; // android.os.Handler
        v2 = 1;
        // virtual: android.os.Handler.hasMessages -> boolean
        result = android.os.Handler.hasMessages(v1, v2);
        v1 = result;
        if (v1 == null) goto L_0020;
        } // end synchronized v0
        return;
        v1 = v3.mThread; // android.os.HandlerThread
        // virtual: android.os.HandlerThread.quit -> boolean
        result = android.os.HandlerThread.quit(v1);
        v1 = 0;
        v3.mThread = v1; // android.os.HandlerThread
        v3.mHandler = v1; // android.os.Handler
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

     com.google.android.material.expandable.ExpandableWidget findExpandableWidget(androidx.coordinatorlayout.widget.CoordinatorLayout p0, android.view.View p1) {
        v5 = this;
        v6 = p0;
        java.lang.Runnable.run(v6);
        v0 = v5.mLock; // java.lang.Object
        synchronized (v0) {
        v1 = v5.mHandler; // android.os.Handler
        v2 = 0;
        android.os.Handler.removeMessages(v1, v2);
        v1 = v5.mHandler; // android.os.Handler
        // virtual: android.os.Handler.obtainMessage -> android.os.Message
        result = android.os.Handler.obtainMessage(v1, v2);
        v2 = result;
        v3 = v5.mDestructAfterMillisec; // int
        v3 = (long) v3;
        // virtual: android.os.Handler.sendMessageDelayed -> boolean
        result = android.os.Handler.sendMessageDelayed(v1, v2, v3, v4);
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public boolean layoutDependsOn(androidx.coordinatorlayout.widget.CoordinatorLayout p0, android.view.View p1, android.view.View p2) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = new android.os.Handler();
        v0 = /* new android.os.Handler(); */ android.os.Handler.<init>(v0);
        v1 = new androidx.core.provider.SelfDestructiveThread$2();
        v1 = /* new androidx.core.provider.SelfDestructiveThread$2(v2, v3, v0, v4); */ androidx.core.provider.SelfDestructiveThread$2.<init>(v1, v2, v3, v0, v4);
        androidx.core.provider.SelfDestructiveThread.post(v2, v1);
        return;
    }

    public boolean onDependentViewChanged(androidx.coordinatorlayout.widget.CoordinatorLayout p0, android.view.View p1, android.view.View p2) {
        v10 = this;
        v11 = p0;
        v12 = p1;
        v4 = new java.util.concurrent.locks.ReentrantLock();
        v4 = /* new java.util.concurrent.locks.ReentrantLock(); */ java.util.concurrent.locks.ReentrantLock.<init>(v4);
        // virtual: java.util.concurrent.locks.ReentrantLock.newCondition -> java.util.concurrent.locks.Condition
        result = java.util.concurrent.locks.ReentrantLock.newCondition(v4);
        v7 = result;
        v2 = new java.util.concurrent.atomic.AtomicReference();
        v2 = /* new java.util.concurrent.atomic.AtomicReference(); */ java.util.concurrent.atomic.AtomicReference.<init>(v2);
        v5 = new java.util.concurrent.atomic.AtomicBoolean();
        v0 = 1;
        v5 = /* new java.util.concurrent.atomic.AtomicBoolean(v0); */ java.util.concurrent.atomic.AtomicBoolean.<init>(v5, v0);
        v8 = new androidx.core.provider.SelfDestructiveThread$3();
        v0 = v8;
        v1 = v10;
        v3 = v11;
        v6 = v7;
        androidx.core.provider.SelfDestructiveThread$3.<init>(v0, v1, v2, v3, v4, v5, v6);
        androidx.core.provider.SelfDestructiveThread.post(v10, v8);
        java.util.concurrent.locks.ReentrantLock.lock(v4);
        // virtual: java.util.concurrent.atomic.AtomicBoolean.get -> boolean
        result = java.util.concurrent.atomic.AtomicBoolean.get(v5);
        v0 = result;
        if (v0 != null) goto L_006e;
        // virtual: java.util.concurrent.atomic.AtomicReference.get -> java.lang.Object
        result = java.util.concurrent.atomic.AtomicReference.get(v2);
        v0 = result;
        java.util.concurrent.locks.ReentrantLock.unlock(v4);
        return v0;
        v0 = java.util.concurrent.TimeUnit.MILLISECONDS; // static java.util.concurrent.TimeUnit
        v8 = (long) v12;
        // virtual: java.util.concurrent.TimeUnit.toNanos -> long
        result = java.util.concurrent.TimeUnit.toNanos(v0, v8, v9);
        v0 = result;
        // interface: java.util.concurrent.locks.Condition.awaitNanos -> long
        result = java.util.concurrent.locks.Condition.awaitNanos(v7, v0, v1);
        v8 = result;
        v0 = v8;
        goto L_008a;
        v3 = exception;
        // virtual: java.util.concurrent.atomic.AtomicBoolean.get -> boolean
        result = java.util.concurrent.atomic.AtomicBoolean.get(v5);
        v3 = result;
        if (v3 != null) goto L_00a6;
        // virtual: java.util.concurrent.atomic.AtomicReference.get -> java.lang.Object
        result = java.util.concurrent.atomic.AtomicReference.get(v2);
        v3 = result;
        java.util.concurrent.locks.ReentrantLock.unlock(v4);
        return v3;
        v8 = 0L;
        v3 = cmp-long(v0, v8);
        if (v3 <= 0) goto L_00b4;
        goto L_007c;
        v3 = new java.lang.InterruptedException();
        v6 = "timeout";
        v3 = /* new java.lang.InterruptedException(v6); */ java.lang.InterruptedException.<init>(v3, v6);
        throw v3;
        v0 = exception;
        java.util.concurrent.locks.ReentrantLock.unlock(v4);
        throw v0;
    }

}
