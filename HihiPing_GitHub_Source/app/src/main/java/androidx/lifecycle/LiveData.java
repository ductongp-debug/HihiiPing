package androidx.lifecycle;

// Decompiled from: Landroidx/lifecycle/LiveData;
public abstract class LiveData {

    // --- Static Fields ---
    static final java.lang.Object NOT_SET;
    static final int START_VERSION;

    // --- Instance Fields ---
     int mActiveCount;
    private volatile java.lang.Object mData;
    final java.lang.Object mDataLock;
    private boolean mDispatchInvalidated;
    private boolean mDispatchingValue;
    private androidx.arch.core.internal.SafeIterableMap mObservers;
    volatile java.lang.Object mPendingData;
    private final java.lang.Runnable mPostValueRunnable;
    private int mVersion;

    static {
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        androidx.lifecycle.LiveData.NOT_SET = v0; // static java.lang.Object
        return;
    }

    public void LiveData() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v1.mDataLock = v0; // java.lang.Object
        v0 = new androidx.arch.core.internal.SafeIterableMap();
        v0 = /* new androidx.arch.core.internal.SafeIterableMap(); */ androidx.arch.core.internal.SafeIterableMap.<init>(v0);
        v1.mObservers = v0; // androidx.arch.core.internal.SafeIterableMap
        v0 = 0;
        v1.mActiveCount = v0; // int
        v0 = androidx.lifecycle.LiveData.NOT_SET; // static java.lang.Object
        v1.mData = v0; // java.lang.Object
        v1.mPendingData = v0; // java.lang.Object
        v0 = -1;
        v1.mVersion = v0; // int
        v0 = new androidx.lifecycle.LiveData$1();
        v0 = /* new androidx.lifecycle.LiveData$1(v1); */ androidx.lifecycle.LiveData$1.<init>(v0, v1);
        v1.mPostValueRunnable = v0; // java.lang.Runnable
        return;
    }

    private static void assertMainThread(java.lang.String p0) {
        v3 = p0;
        // static: androidx.arch.core.executor.ArchTaskExecutor.getInstance -> androidx.arch.core.executor.ArchTaskExecutor
        result = androidx.arch.core.executor.ArchTaskExecutor.getInstance();
        v0 = result;
        // virtual: androidx.arch.core.executor.ArchTaskExecutor.isMainThread -> boolean
        result = androidx.arch.core.executor.ArchTaskExecutor.isMainThread(v0);
        v0 = result;
        if (v0 == null) goto L_001a;
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Cannot invoke ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v2 = " on a background";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = " thread";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    private void considerNotify(androidx.lifecycle.LiveData$ObserverWrapper p0) {
        v2 = this;
        v3 = p0;
        v0 = v3.mActive; // boolean
        if (v0 != null) goto L_0012;
        return;
        // virtual: androidx.lifecycle.LiveData$ObserverWrapper.shouldBeActive -> boolean
        result = androidx.lifecycle.LiveData$ObserverWrapper.shouldBeActive(v3);
        v0 = result;
        if (v0 != null) goto L_0028;
        v0 = 0;
        androidx.lifecycle.LiveData$ObserverWrapper.activeStateChanged(v3, v0);
        return;
        v0 = v3.mLastVersion; // int
        v1 = v2.mVersion; // int
        if (v0 < v1) goto L_0036;
        return;
        v3.mLastVersion = v1; // int
        v0 = v3.mObserver; // androidx.lifecycle.Observer
        v1 = v2.mData; // java.lang.Object
        androidx.lifecycle.Observer.onChanged(v0, v1);
        return;
    }

     void method_27747() {
        v3 = this;
        v4 = v9;
        v0 = v3.mDispatchingValue; // boolean
        v1 = 1;
        if (v0 == null) goto L_0018;
        v3.mDispatchInvalidated = v1; // boolean
        return;
        v3.mDispatchingValue = v1; // boolean
        v0 = 0;
        v3.mDispatchInvalidated = v0; // boolean
        if (v4 == null) goto L_0030;
        androidx.lifecycle.LiveData.considerNotify(v3, v4);
        v4 = 0;
        goto L_006e;
        v1 = v3.mObservers; // androidx.arch.core.internal.SafeIterableMap
        // virtual: androidx.arch.core.internal.SafeIterableMap.iteratorWithAdditions -> androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions
        result = androidx.arch.core.internal.SafeIterableMap.iteratorWithAdditions(v1);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_006e;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        v2 = (java.util.Map$Entry) v0;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v2);
        v2 = result;
        v2 = (androidx.lifecycle.LiveData$ObserverWrapper) v0;
        androidx.lifecycle.LiveData.considerNotify(v3, v2);
        v2 = v3.mDispatchInvalidated; // boolean
        if (v2 == null) goto L_003c;
        v1 = v3.mDispatchInvalidated; // boolean
        if (v1 != null) goto L_007c;
        v3.mDispatchingValue = v0; // boolean
        return;
        goto L_001c;
    }

    public void method_27748() {
        v2 = this;
        v0 = v2.mData; // java.lang.Object
        v1 = androidx.lifecycle.LiveData.NOT_SET; // static java.lang.Object
        if (v0 == v1) goto L_0012;
        return v0;
        v1 = 0;
        return v1;
    }

     void method_27749() {
        v1 = this;
        v0 = v1.mVersion; // int
        return v0;
    }

    public void method_27750() {
        v1 = this;
        v0 = v1.mActiveCount; // int
        if (v0 <= 0) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

    public void method_27751() {
        v1 = this;
        v0 = v1.mObservers; // androidx.arch.core.internal.SafeIterableMap
        // virtual: androidx.arch.core.internal.SafeIterableMap.size -> int
        result = androidx.arch.core.internal.SafeIterableMap.size(v0);
        v0 = result;
        if (v0 <= 0) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void method_27752() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        v0 = "observe";
        androidx.lifecycle.LiveData.assertMainThread(v0);
        // interface: androidx.lifecycle.LifecycleOwner.getLifecycle -> androidx.lifecycle.Lifecycle
        result = androidx.lifecycle.LifecycleOwner.getLifecycle(v5);
        v0 = result;
        // virtual: androidx.lifecycle.Lifecycle.getCurrentState -> androidx.lifecycle.Lifecycle$State
        result = androidx.lifecycle.Lifecycle.getCurrentState(v0);
        v0 = result;
        v1 = androidx.lifecycle.Lifecycle$State.DESTROYED; // static androidx.lifecycle.Lifecycle$State
        if (v0 != v1) goto L_0032;
        return;
        v0 = new androidx.lifecycle.LiveData$LifecycleBoundObserver();
        v0 = /* new androidx.lifecycle.LiveData$LifecycleBoundObserver(v4, v5, v6); */ androidx.lifecycle.LiveData$LifecycleBoundObserver.<init>(v0, v4, v5, v6);
        v1 = v4.mObservers; // androidx.arch.core.internal.SafeIterableMap
        // virtual: androidx.arch.core.internal.SafeIterableMap.putIfAbsent -> java.lang.Object
        result = androidx.arch.core.internal.SafeIterableMap.putIfAbsent(v1, v6, v0);
        v1 = result;
        v1 = (androidx.lifecycle.LiveData$ObserverWrapper) v0;
        if (v1 == null) goto L_0070;
        // virtual: androidx.lifecycle.LiveData$ObserverWrapper.isAttachedTo -> boolean
        result = androidx.lifecycle.LiveData$ObserverWrapper.isAttachedTo(v1, v5);
        v2 = result;
        if (v2 == null) goto L_005e;
        goto L_0070;
        v2 = new java.lang.IllegalArgumentException();
        v3 = "Cannot add the same observer with different lifecycles";
        v2 = /* new java.lang.IllegalArgumentException(v3); */ java.lang.IllegalArgumentException.<init>(v2, v3);
        throw v2;
        if (v1 == null) goto L_0076;
        return;
        // interface: androidx.lifecycle.LifecycleOwner.getLifecycle -> androidx.lifecycle.Lifecycle
        result = androidx.lifecycle.LifecycleOwner.getLifecycle(v5);
        v2 = result;
        androidx.lifecycle.Lifecycle.addObserver(v2, v0);
        return;
    }

    public void method_27753() {
        v4 = this;
        v5 = v10;
        v0 = "observeForever";
        androidx.lifecycle.LiveData.assertMainThread(v0);
        v0 = new androidx.lifecycle.LiveData$AlwaysActiveObserver();
        v0 = /* new androidx.lifecycle.LiveData$AlwaysActiveObserver(v4, v5); */ androidx.lifecycle.LiveData$AlwaysActiveObserver.<init>(v0, v4, v5);
        v1 = v4.mObservers; // androidx.arch.core.internal.SafeIterableMap
        // virtual: androidx.arch.core.internal.SafeIterableMap.putIfAbsent -> java.lang.Object
        result = androidx.arch.core.internal.SafeIterableMap.putIfAbsent(v1, v5, v0);
        v1 = result;
        v1 = (androidx.lifecycle.LiveData$ObserverWrapper) v0;
        if (v1 == null) goto L_004e;
        v2 = (v1 instanceof androidx.lifecycle.LiveData$LifecycleBoundObserver) ? 1 : 0;
        if (v2 != null) goto L_003c;
        goto L_004e;
        v2 = new java.lang.IllegalArgumentException();
        v3 = "Cannot add the same observer with different lifecycles";
        v2 = /* new java.lang.IllegalArgumentException(v3); */ java.lang.IllegalArgumentException.<init>(v2, v3);
        throw v2;
        if (v1 == null) goto L_0054;
        return;
        v2 = 1;
        androidx.lifecycle.LiveData$AlwaysActiveObserver.activeStateChanged(v0, v2);
        return;
    }

    protected void method_27754() {
        v0 = this;
        return;
    }

    protected void method_27755() {
        v0 = this;
        return;
    }

    protected void method_27756() {
        v4 = this;
        v5 = v10;
        v0 = v4.mDataLock; // java.lang.Object
        synchronized (v0) {
        v1 = 0;
        v2 = v4.mPendingData; // java.lang.Object
        v3 = androidx.lifecycle.LiveData.NOT_SET; // static java.lang.Object
        if (v2 != v3) goto L_001e;
        v1 = 1;
        v4.mPendingData = v5; // java.lang.Object
        } // end synchronized v0
        if (v1 != null) goto L_002a;
        return;
        // static: androidx.arch.core.executor.ArchTaskExecutor.getInstance -> androidx.arch.core.executor.ArchTaskExecutor
        result = androidx.arch.core.executor.ArchTaskExecutor.getInstance();
        v0 = result;
        v2 = v4.mPostValueRunnable; // java.lang.Runnable
        androidx.arch.core.executor.ArchTaskExecutor.postToMainThread(v0, v2);
        return;
        v2 = exception;
        } // end synchronized v0
        throw v2;
        v2 = exception;
        goto L_0040;
    }

    public void method_27757() {
        v2 = this;
        v3 = v8;
        v0 = "removeObserver";
        androidx.lifecycle.LiveData.assertMainThread(v0);
        v0 = v2.mObservers; // androidx.arch.core.internal.SafeIterableMap
        // virtual: androidx.arch.core.internal.SafeIterableMap.remove -> java.lang.Object
        result = androidx.arch.core.internal.SafeIterableMap.remove(v0, v3);
        v0 = result;
        v0 = (androidx.lifecycle.LiveData$ObserverWrapper) v0;
        if (v0 != null) goto L_002a;
        return;
        androidx.lifecycle.LiveData$ObserverWrapper.detachObserver(v0);
        v1 = 0;
        androidx.lifecycle.LiveData$ObserverWrapper.activeStateChanged(v0, v1);
        return;
    }

    public void method_27758() {
        v3 = this;
        v4 = v9;
        v0 = "removeObservers";
        androidx.lifecycle.LiveData.assertMainThread(v0);
        v0 = v3.mObservers; // androidx.arch.core.internal.SafeIterableMap
        // virtual: androidx.arch.core.internal.SafeIterableMap.iterator -> java.util.Iterator
        result = androidx.arch.core.internal.SafeIterableMap.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_0064;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (java.util.Map$Entry) v0;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v1);
        v2 = result;
        v2 = (androidx.lifecycle.LiveData$ObserverWrapper) v0;
        // virtual: androidx.lifecycle.LiveData$ObserverWrapper.isAttachedTo -> boolean
        result = androidx.lifecycle.LiveData$ObserverWrapper.isAttachedTo(v2, v4);
        v2 = result;
        if (v2 == null) goto L_0062;
        // interface: java.util.Map$Entry.getKey -> java.lang.Object
        result = java.util.Map$Entry.getKey(v1);
        v2 = result;
        v2 = (androidx.lifecycle.Observer) v0;
        androidx.lifecycle.LiveData.removeObserver(v3, v2);
        goto L_0020;
        return;
    }

    protected void method_27759() {
        v1 = this;
        v2 = v7;
        v0 = "setValue";
        androidx.lifecycle.LiveData.assertMainThread(v0);
        v0 = v1.mVersion; // int
        v0 = v0 + 1;
        v1.mVersion = v0; // int
        v1.mData = v2; // java.lang.Object
        v0 = 0;
        androidx.lifecycle.LiveData.dispatchingValue(v1, v0);
        return;
    }

}

// --- Inner/Anonymous class: LiveData$1 ---
// Decompiled from: Landroidx/lifecycle/LiveData$1;
 class LiveData$1 implements java.lang.Runnable {


    // --- Instance Fields ---
    final androidx.lifecycle.LiveData this$0;

     void 1(androidx.lifecycle.LiveData p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.lifecycle.LiveData
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void method_27709() {
        v4 = this;
        v0 = v4.this$0; // androidx.lifecycle.LiveData
        v0 = v0.mDataLock; // java.lang.Object
        synchronized (v0) {
        v1 = 0;
        v2 = v4.this$0; // androidx.lifecycle.LiveData
        v1 = v2.mPendingData; // java.lang.Object
        v2 = v4.this$0; // androidx.lifecycle.LiveData
        v3 = androidx.lifecycle.LiveData.NOT_SET; // static java.lang.Object
        v2.mPendingData = v3; // java.lang.Object
        } // end synchronized v0
        v0 = v4.this$0; // androidx.lifecycle.LiveData
        androidx.lifecycle.LiveData.setValue(v0, v1);
        return;
        v2 = exception;
        } // end synchronized v0
        throw v2;
        v2 = exception;
        goto L_0034;
    }

}

// --- Inner/Anonymous class: LiveData$ObserverWrapper ---
// Decompiled from: Landroidx/lifecycle/LiveData$ObserverWrapper;
 abstract class LiveData$ObserverWrapper {


    // --- Instance Fields ---
     boolean mActive;
     int mLastVersion;
    final androidx.lifecycle.Observer mObserver;
    final androidx.lifecycle.LiveData this$0;

     void ObserverWrapper(androidx.lifecycle.LiveData p0, androidx.lifecycle.Observer p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0.this$0 = v1; // androidx.lifecycle.LiveData
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v1 = -1;
        v0.mLastVersion = v1; // int
        v0.mObserver = v2; // androidx.lifecycle.Observer
        return;
    }

     void method_27731() {
        v5 = this;
        v6 = v11;
        v0 = v5.mActive; // boolean
        if (v6 != v0) goto L_0012;
        return;
        v5.mActive = v6; // boolean
        v0 = v5.this$0; // androidx.lifecycle.LiveData
        v0 = v0.mActiveCount; // int
        v1 = 1;
        if (v0 != null) goto L_0028;
        v0 = 1;
        goto L_002a;
        v0 = 0;
        v2 = v5.this$0; // androidx.lifecycle.LiveData
        v3 = v2.mActiveCount; // int
        v4 = v5.mActive; // boolean
        if (v4 == null) goto L_003c;
        goto L_003e;
        v1 = -1;
        v3 += v1;
        v2.mActiveCount = v3; // int
        if (v0 == null) goto L_005a;
        v1 = v5.mActive; // boolean
        if (v1 == null) goto L_005a;
        v1 = v5.this$0; // androidx.lifecycle.LiveData
        androidx.lifecycle.LiveData.onActive(v1);
        v1 = v5.this$0; // androidx.lifecycle.LiveData
        v1 = v1.mActiveCount; // int
        if (v1 != null) goto L_0078;
        v1 = v5.mActive; // boolean
        if (v1 != null) goto L_0078;
        v1 = v5.this$0; // androidx.lifecycle.LiveData
        androidx.lifecycle.LiveData.onInactive(v1);
        v1 = v5.mActive; // boolean
        if (v1 == null) goto L_008a;
        v1 = v5.this$0; // androidx.lifecycle.LiveData
        androidx.lifecycle.LiveData.dispatchingValue(v1, v5);
        return;
    }

     void method_27732() {
        v0 = this;
        return;
    }

     void method_27733() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        return v0;
    }

    abstract void method_27734();

}

// --- Inner/Anonymous class: LiveData$AlwaysActiveObserver ---
// Decompiled from: Landroidx/lifecycle/LiveData$AlwaysActiveObserver;
 class LiveData$AlwaysActiveObserver extends androidx.lifecycle.LiveData$ObserverWrapper {


    // --- Instance Fields ---
    final androidx.lifecycle.LiveData this$0;

     void AlwaysActiveObserver(androidx.lifecycle.LiveData p0, androidx.lifecycle.Observer p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0.this$0 = v1; // androidx.lifecycle.LiveData
        v0 = /* new androidx.lifecycle.LiveData$ObserverWrapper(v1, v2); */ androidx.lifecycle.LiveData$ObserverWrapper.<init>(v0, v1, v2);
        return;
    }

     void method_27714() {
        v1 = this;
        v0 = 1;
        return v0;
    }

}

// --- Inner/Anonymous class: LiveData$LifecycleBoundObserver ---
// Decompiled from: Landroidx/lifecycle/LiveData$LifecycleBoundObserver;
 class LiveData$LifecycleBoundObserver extends androidx.lifecycle.LiveData$ObserverWrapper implements androidx.lifecycle.GenericLifecycleObserver {


    // --- Instance Fields ---
    final androidx.lifecycle.LifecycleOwner mOwner;
    final androidx.lifecycle.LiveData this$0;

     void LifecycleBoundObserver(androidx.lifecycle.LiveData p0, androidx.lifecycle.LifecycleOwner p1, androidx.lifecycle.Observer p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0.this$0 = v1; // androidx.lifecycle.LiveData
        v0 = /* new androidx.lifecycle.LiveData$ObserverWrapper(v1, v3); */ androidx.lifecycle.LiveData$ObserverWrapper.<init>(v0, v1, v3);
        v0.mOwner = v2; // androidx.lifecycle.LifecycleOwner
        return;
    }

     void method_27720() {
        v1 = this;
        v0 = v1.mOwner; // androidx.lifecycle.LifecycleOwner
        // interface: androidx.lifecycle.LifecycleOwner.getLifecycle -> androidx.lifecycle.Lifecycle
        result = androidx.lifecycle.LifecycleOwner.getLifecycle(v0);
        v0 = result;
        androidx.lifecycle.Lifecycle.removeObserver(v0, v1);
        return;
    }

     void method_27721() {
        v1 = this;
        v2 = v7;
        v0 = v1.mOwner; // androidx.lifecycle.LifecycleOwner
        if (v0 != v2) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    public void method_27722() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mOwner; // androidx.lifecycle.LifecycleOwner
        // interface: androidx.lifecycle.LifecycleOwner.getLifecycle -> androidx.lifecycle.Lifecycle
        result = androidx.lifecycle.LifecycleOwner.getLifecycle(v0);
        v0 = result;
        // virtual: androidx.lifecycle.Lifecycle.getCurrentState -> androidx.lifecycle.Lifecycle$State
        result = androidx.lifecycle.Lifecycle.getCurrentState(v0);
        v0 = result;
        v1 = androidx.lifecycle.Lifecycle$State.DESTROYED; // static androidx.lifecycle.Lifecycle$State
        if (v0 != v1) goto L_0038;
        v0 = v2.this$0; // androidx.lifecycle.LiveData
        v1 = v2.mObserver; // androidx.lifecycle.Observer
        androidx.lifecycle.LiveData.removeObserver(v0, v1);
        return;
        // virtual: androidx.lifecycle.LiveData$LifecycleBoundObserver.shouldBeActive -> boolean
        result = androidx.lifecycle.LiveData$LifecycleBoundObserver.shouldBeActive(v2);
        v0 = result;
        androidx.lifecycle.LiveData$LifecycleBoundObserver.activeStateChanged(v2, v0);
        return;
    }

     void method_27723() {
        v2 = this;
        v0 = v2.mOwner; // androidx.lifecycle.LifecycleOwner
        // interface: androidx.lifecycle.LifecycleOwner.getLifecycle -> androidx.lifecycle.Lifecycle
        result = androidx.lifecycle.LifecycleOwner.getLifecycle(v0);
        v0 = result;
        // virtual: androidx.lifecycle.Lifecycle.getCurrentState -> androidx.lifecycle.Lifecycle$State
        result = androidx.lifecycle.Lifecycle.getCurrentState(v0);
        v0 = result;
        v1 = androidx.lifecycle.Lifecycle$State.STARTED; // static androidx.lifecycle.Lifecycle$State
        // virtual: androidx.lifecycle.Lifecycle$State.isAtLeast -> boolean
        result = androidx.lifecycle.Lifecycle$State.isAtLeast(v0, v1);
        v0 = result;
        return v0;
    }

}
