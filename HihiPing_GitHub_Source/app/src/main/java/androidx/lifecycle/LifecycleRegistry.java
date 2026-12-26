package androidx.lifecycle;

// Decompiled from: Landroidx/lifecycle/LifecycleRegistry;
public class LifecycleRegistry extends androidx.lifecycle.Lifecycle {

    // --- Static Fields ---
    private static java.lang.String LOG_TAG;

    // --- Instance Fields ---
    private int mAddingObserverCounter;
    private boolean mHandlingEvent;
    private final java.lang.ref.WeakReference mLifecycleOwner;
    private boolean mNewEventOccurred;
    private androidx.arch.core.internal.FastSafeIterableMap mObserverMap;
    private java.util.ArrayList mParentStates;
    private androidx.lifecycle.Lifecycle$State mState;

    static {
        v0 = "LifecycleRegistry";
        androidx.lifecycle.LifecycleRegistry.LOG_TAG = v0; // static java.lang.String
        return;
    }

    public void LifecycleRegistry(androidx.lifecycle.LifecycleOwner p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new androidx.lifecycle.Lifecycle(); */ androidx.lifecycle.Lifecycle.<init>(v1);
        v0 = new androidx.arch.core.internal.FastSafeIterableMap();
        v0 = /* new androidx.arch.core.internal.FastSafeIterableMap(); */ androidx.arch.core.internal.FastSafeIterableMap.<init>(v0);
        v1.mObserverMap = v0; // androidx.arch.core.internal.FastSafeIterableMap
        v0 = 0;
        v1.mAddingObserverCounter = v0; // int
        v1.mHandlingEvent = v0; // boolean
        v1.mNewEventOccurred = v0; // boolean
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mParentStates = v0; // java.util.ArrayList
        v0 = new java.lang.ref.WeakReference();
        v0 = /* new java.lang.ref.WeakReference(v2); */ java.lang.ref.WeakReference.<init>(v0, v2);
        v1.mLifecycleOwner = v0; // java.lang.ref.WeakReference
        v0 = androidx.lifecycle.Lifecycle$State.INITIALIZED; // static androidx.lifecycle.Lifecycle$State
        v1.mState = v0; // androidx.lifecycle.Lifecycle$State
        return;
    }

    private void backwardPass(androidx.lifecycle.LifecycleOwner p0) {
        v5 = this;
        v6 = p0;
        v0 = v5.mObserverMap; // androidx.arch.core.internal.FastSafeIterableMap
        // virtual: androidx.arch.core.internal.FastSafeIterableMap.descendingIterator -> java.util.Iterator
        result = androidx.arch.core.internal.FastSafeIterableMap.descendingIterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_009e;
        v1 = v5.mNewEventOccurred; // boolean
        if (v1 != null) goto L_009e;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (java.util.Map$Entry) v0;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v1);
        v2 = result;
        v2 = (androidx.lifecycle.LifecycleRegistry$ObserverWithState) v0;
        v3 = v2.mState; // androidx.lifecycle.Lifecycle$State
        v4 = v5.mState; // androidx.lifecycle.Lifecycle$State
        // virtual: androidx.lifecycle.Lifecycle$State.compareTo -> int
        result = androidx.lifecycle.Lifecycle$State.compareTo(v3, v4);
        v3 = result;
        if (v3 <= 0) goto L_009c;
        v3 = v5.mNewEventOccurred; // boolean
        if (v3 != null) goto L_009c;
        v3 = v5.mObserverMap; // androidx.arch.core.internal.FastSafeIterableMap
        // interface: java.util.Map$Entry.getKey -> java.lang.Object
        result = java.util.Map$Entry.getKey(v1);
        v4 = result;
        // virtual: androidx.arch.core.internal.FastSafeIterableMap.contains -> boolean
        result = androidx.arch.core.internal.FastSafeIterableMap.contains(v3, v4);
        v3 = result;
        if (v3 == null) goto L_009c;
        v3 = v2.mState; // androidx.lifecycle.Lifecycle$State
        // static: androidx.lifecycle.LifecycleRegistry.downEvent -> androidx.lifecycle.Lifecycle$Event
        result = androidx.lifecycle.LifecycleRegistry.downEvent(v3);
        v3 = result;
        // static: androidx.lifecycle.LifecycleRegistry.getStateAfter -> androidx.lifecycle.Lifecycle$State
        result = androidx.lifecycle.LifecycleRegistry.getStateAfter(v3);
        v4 = result;
        androidx.lifecycle.LifecycleRegistry.pushParentState(v5, v4);
        androidx.lifecycle.LifecycleRegistry$ObserverWithState.dispatchEvent(v2, v6, v3);
        androidx.lifecycle.LifecycleRegistry.popParentState(v5);
        goto L_0040;
        goto L_0014;
        return;
    }

    private androidx.lifecycle.Lifecycle$State calculateTargetState(androidx.lifecycle.LifecycleObserver p0) {
        v4 = this;
        v5 = p0;
        v0 = v4.mObserverMap; // androidx.arch.core.internal.FastSafeIterableMap
        // virtual: androidx.arch.core.internal.FastSafeIterableMap.ceil -> java.util.Map$Entry
        result = androidx.arch.core.internal.FastSafeIterableMap.ceil(v0, v5);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_002c;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v0);
        v2 = result;
        v2 = (androidx.lifecycle.LifecycleRegistry$ObserverWithState) v0;
        v2 = v2.mState; // androidx.lifecycle.Lifecycle$State
        goto L_002e;
        v2 = v1;
        v3 = v4.mParentStates; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v3);
        v3 = result;
        if (v3 != null) goto L_005a;
        v1 = v4.mParentStates; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v3 = result;
        v3 = v3 + -1;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v3);
        v1 = result;
        v1 = (androidx.lifecycle.Lifecycle$State) v0;
        v3 = v4.mState; // androidx.lifecycle.Lifecycle$State
        // static: androidx.lifecycle.LifecycleRegistry.min -> androidx.lifecycle.Lifecycle$State
        result = androidx.lifecycle.LifecycleRegistry.min(v3, v2);
        v3 = result;
        // static: androidx.lifecycle.LifecycleRegistry.min -> androidx.lifecycle.Lifecycle$State
        result = androidx.lifecycle.LifecycleRegistry.min(v3, v1);
        v3 = result;
        return v3;
    }

    private static androidx.lifecycle.Lifecycle$Event downEvent(androidx.lifecycle.Lifecycle$State p0) {
        v3 = p0;
        v0 = androidx.lifecycle.LifecycleRegistry$1.$SwitchMap$androidx$lifecycle$Lifecycle$State; // static int[]
        // virtual: androidx.lifecycle.Lifecycle$State.ordinal -> int
        result = androidx.lifecycle.Lifecycle$State.ordinal(v3);
        v1 = result;
        v0 = v0[v0];
        switch (v0) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Unexpected state value ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalArgumentException();
        v0 = /* new java.lang.IllegalArgumentException(); */ java.lang.IllegalArgumentException.<init>(v0);
        throw v0;
        v0 = androidx.lifecycle.Lifecycle$Event.ON_PAUSE; // static androidx.lifecycle.Lifecycle$Event
        return v0;
        v0 = androidx.lifecycle.Lifecycle$Event.ON_STOP; // static androidx.lifecycle.Lifecycle$Event
        return v0;
        v0 = androidx.lifecycle.Lifecycle$Event.ON_DESTROY; // static androidx.lifecycle.Lifecycle$Event
        return v0;
        v0 = new java.lang.IllegalArgumentException();
        v0 = /* new java.lang.IllegalArgumentException(); */ java.lang.IllegalArgumentException.<init>(v0);
        throw v0;
        v0 = v0;
        goto L_4e007c;
        // filled-new-array byte()
        v0 = "str_786432";
    }

    private void forwardPass(androidx.lifecycle.LifecycleOwner p0) {
        v5 = this;
        v6 = p0;
        v0 = v5.mObserverMap; // androidx.arch.core.internal.FastSafeIterableMap
        // virtual: androidx.arch.core.internal.FastSafeIterableMap.iteratorWithAdditions -> androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions
        result = androidx.arch.core.internal.FastSafeIterableMap.iteratorWithAdditions(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_009a;
        v1 = v5.mNewEventOccurred; // boolean
        if (v1 != null) goto L_009a;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (java.util.Map$Entry) v0;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v1);
        v2 = result;
        v2 = (androidx.lifecycle.LifecycleRegistry$ObserverWithState) v0;
        v3 = v2.mState; // androidx.lifecycle.Lifecycle$State
        v4 = v5.mState; // androidx.lifecycle.Lifecycle$State
        // virtual: androidx.lifecycle.Lifecycle$State.compareTo -> int
        result = androidx.lifecycle.Lifecycle$State.compareTo(v3, v4);
        v3 = result;
        if (v3 >= 0) goto L_0098;
        v3 = v5.mNewEventOccurred; // boolean
        if (v3 != null) goto L_0098;
        v3 = v5.mObserverMap; // androidx.arch.core.internal.FastSafeIterableMap
        // interface: java.util.Map$Entry.getKey -> java.lang.Object
        result = java.util.Map$Entry.getKey(v1);
        v4 = result;
        // virtual: androidx.arch.core.internal.FastSafeIterableMap.contains -> boolean
        result = androidx.arch.core.internal.FastSafeIterableMap.contains(v3, v4);
        v3 = result;
        if (v3 == null) goto L_0098;
        v3 = v2.mState; // androidx.lifecycle.Lifecycle$State
        androidx.lifecycle.LifecycleRegistry.pushParentState(v5, v3);
        v3 = v2.mState; // androidx.lifecycle.Lifecycle$State
        // static: androidx.lifecycle.LifecycleRegistry.upEvent -> androidx.lifecycle.Lifecycle$Event
        result = androidx.lifecycle.LifecycleRegistry.upEvent(v3);
        v3 = result;
        androidx.lifecycle.LifecycleRegistry$ObserverWithState.dispatchEvent(v2, v6, v3);
        androidx.lifecycle.LifecycleRegistry.popParentState(v5);
        goto L_0040;
        goto L_0014;
        return;
    }

    static androidx.lifecycle.Lifecycle$State getStateAfter(androidx.lifecycle.Lifecycle$Event p0) {
        v3 = p0;
        v0 = androidx.lifecycle.LifecycleRegistry$1.$SwitchMap$androidx$lifecycle$Lifecycle$Event; // static int[]
        // virtual: androidx.lifecycle.Lifecycle$Event.ordinal -> int
        result = androidx.lifecycle.Lifecycle$Event.ordinal(v3);
        v1 = result;
        v0 = v0[v0];
        switch (v0) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Unexpected event value ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = androidx.lifecycle.Lifecycle$State.DESTROYED; // static androidx.lifecycle.Lifecycle$State
        return v0;
        v0 = androidx.lifecycle.Lifecycle$State.RESUMED; // static androidx.lifecycle.Lifecycle$State
        return v0;
        v0 = androidx.lifecycle.Lifecycle$State.STARTED; // static androidx.lifecycle.Lifecycle$State
        return v0;
        v0 = androidx.lifecycle.Lifecycle$State.CREATED; // static androidx.lifecycle.Lifecycle$State
        return v0;
        v0 = v0;
        // filled-new-array byte()
        v0 = v0.length;
        v0 = v0.length;
        } // end synchronized v0
        v0 = "str_589824";
    }

    private boolean isSynced() {
        v4 = this;
        v0 = v4.mObserverMap; // androidx.arch.core.internal.FastSafeIterableMap
        // virtual: androidx.arch.core.internal.FastSafeIterableMap.size -> int
        result = androidx.arch.core.internal.FastSafeIterableMap.size(v0);
        v0 = result;
        v1 = 1;
        if (v0 != null) goto L_0018;
        return v1;
        v0 = v4.mObserverMap; // androidx.arch.core.internal.FastSafeIterableMap
        // virtual: androidx.arch.core.internal.FastSafeIterableMap.eldest -> java.util.Map$Entry
        result = androidx.arch.core.internal.FastSafeIterableMap.eldest(v0);
        v0 = result;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v0);
        v0 = result;
        v0 = (androidx.lifecycle.LifecycleRegistry$ObserverWithState) v0;
        v0 = v0.mState; // androidx.lifecycle.Lifecycle$State
        v2 = v4.mObserverMap; // androidx.arch.core.internal.FastSafeIterableMap
        // virtual: androidx.arch.core.internal.FastSafeIterableMap.newest -> java.util.Map$Entry
        result = androidx.arch.core.internal.FastSafeIterableMap.newest(v2);
        v2 = result;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v2);
        v2 = result;
        v2 = (androidx.lifecycle.LifecycleRegistry$ObserverWithState) v0;
        v2 = v2.mState; // androidx.lifecycle.Lifecycle$State
        if (v0 != v2) goto L_005e;
        v3 = v4.mState; // androidx.lifecycle.Lifecycle$State
        if (v3 != v2) goto L_005e;
        goto L_0060;
        v1 = 0;
        return v1;
    }

    static androidx.lifecycle.Lifecycle$State min(androidx.lifecycle.Lifecycle$State p0, androidx.lifecycle.Lifecycle$State p1) {
        v1 = p0;
        v2 = p1;
        if (v2 == null) goto L_001c;
        // virtual: androidx.lifecycle.Lifecycle$State.compareTo -> int
        result = androidx.lifecycle.Lifecycle$State.compareTo(v2, v1);
        v0 = result;
        if (v0 >= 0) goto L_001c;
        v0 = v2;
        goto L_001e;
        v0 = v1;
        return v0;
    }

    private void moveToState(androidx.lifecycle.Lifecycle$State p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mState; // androidx.lifecycle.Lifecycle$State
        if (v0 != v3) goto L_0012;
        return;
        v2.mState = v3; // androidx.lifecycle.Lifecycle$State
        v0 = v2.mHandlingEvent; // boolean
        v1 = 1;
        if (v0 != null) goto L_003c;
        v0 = v2.mAddingObserverCounter; // int
        if (v0 == null) goto L_002a;
        goto L_003c;
        v2.mHandlingEvent = v1; // boolean
        androidx.lifecycle.LifecycleRegistry.sync(v2);
        v0 = 0;
        v2.mHandlingEvent = v0; // boolean
        return;
        v2.mNewEventOccurred = v1; // boolean
        return;
    }

    private void popParentState() {
        v2 = this;
        v0 = v2.mParentStates; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v1 = result;
        v1 = v1 + -1;
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v0, v1);
        return;
    }

    private void pushParentState(androidx.lifecycle.Lifecycle$State p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mParentStates; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        return;
    }

    private void sync() {
        v4 = this;
        v0 = v4.mLifecycleOwner; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (androidx.lifecycle.LifecycleOwner) v0;
        if (v0 != null) goto L_002c;
        v1 = "LifecycleRegistry";
        v2 = "LifecycleOwner is garbage collected, you shouldn't try dispatch new events from it.";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2);
        return;
        // direct: androidx.lifecycle.LifecycleRegistry.isSynced -> boolean
        result = androidx.lifecycle.LifecycleRegistry.isSynced(v4);
        v1 = result;
        v2 = 0;
        if (v1 != null) goto L_00b0;
        v4.mNewEventOccurred = v2; // boolean
        v1 = v4.mState; // androidx.lifecycle.Lifecycle$State
        v2 = v4.mObserverMap; // androidx.arch.core.internal.FastSafeIterableMap
        // virtual: androidx.arch.core.internal.FastSafeIterableMap.eldest -> java.util.Map$Entry
        result = androidx.arch.core.internal.FastSafeIterableMap.eldest(v2);
        v2 = result;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v2);
        v2 = result;
        v2 = (androidx.lifecycle.LifecycleRegistry$ObserverWithState) v0;
        v2 = v2.mState; // androidx.lifecycle.Lifecycle$State
        // virtual: androidx.lifecycle.Lifecycle$State.compareTo -> int
        result = androidx.lifecycle.Lifecycle$State.compareTo(v1, v2);
        v1 = result;
        if (v1 >= 0) goto L_0070;
        androidx.lifecycle.LifecycleRegistry.backwardPass(v4, v0);
        v1 = v4.mObserverMap; // androidx.arch.core.internal.FastSafeIterableMap
        // virtual: androidx.arch.core.internal.FastSafeIterableMap.newest -> java.util.Map$Entry
        result = androidx.arch.core.internal.FastSafeIterableMap.newest(v1);
        v1 = result;
        v2 = v4.mNewEventOccurred; // boolean
        if (v2 != null) goto L_00ae;
        if (v1 == null) goto L_00ae;
        v2 = v4.mState; // androidx.lifecycle.Lifecycle$State
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v1);
        v3 = result;
        v3 = (androidx.lifecycle.LifecycleRegistry$ObserverWithState) v0;
        v3 = v3.mState; // androidx.lifecycle.Lifecycle$State
        // virtual: androidx.lifecycle.Lifecycle$State.compareTo -> int
        result = androidx.lifecycle.Lifecycle$State.compareTo(v2, v3);
        v2 = result;
        if (v2 <= 0) goto L_00ae;
        androidx.lifecycle.LifecycleRegistry.forwardPass(v4, v0);
        goto L_002c;
        v4.mNewEventOccurred = v2; // boolean
        return;
    }

    private static androidx.lifecycle.Lifecycle$Event upEvent(androidx.lifecycle.Lifecycle$State p0) {
        v3 = p0;
        v0 = androidx.lifecycle.LifecycleRegistry$1.$SwitchMap$androidx$lifecycle$Lifecycle$State; // static int[]
        // virtual: androidx.lifecycle.Lifecycle$State.ordinal -> int
        result = androidx.lifecycle.Lifecycle$State.ordinal(v3);
        v1 = result;
        v0 = v0[v0];
        switch (v0) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Unexpected state value ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalArgumentException();
        v0 = /* new java.lang.IllegalArgumentException(); */ java.lang.IllegalArgumentException.<init>(v0);
        throw v0;
        v0 = androidx.lifecycle.Lifecycle$Event.ON_RESUME; // static androidx.lifecycle.Lifecycle$Event
        return v0;
        v0 = androidx.lifecycle.Lifecycle$Event.ON_START; // static androidx.lifecycle.Lifecycle$Event
        return v0;
        v0 = androidx.lifecycle.Lifecycle$Event.ON_CREATE; // static androidx.lifecycle.Lifecycle$Event
        return v0;
        v0 = v0;
        throw v0;
        // filled-new-array byte()
        v0 = "str_2555904";
    }

    public void method_27669() {
        v8 = this;
        v9 = v14;
        v0 = v8.mState; // androidx.lifecycle.Lifecycle$State
        v1 = androidx.lifecycle.Lifecycle$State.DESTROYED; // static androidx.lifecycle.Lifecycle$State
        if (v0 != v1) goto L_001a;
        v0 = androidx.lifecycle.Lifecycle$State.DESTROYED; // static androidx.lifecycle.Lifecycle$State
        goto L_001e;
        v0 = androidx.lifecycle.Lifecycle$State.INITIALIZED; // static androidx.lifecycle.Lifecycle$State
        v1 = new androidx.lifecycle.LifecycleRegistry$ObserverWithState();
        v1 = /* new androidx.lifecycle.LifecycleRegistry$ObserverWithState(v9, v0); */ androidx.lifecycle.LifecycleRegistry$ObserverWithState.<init>(v1, v9, v0);
        v2 = v8.mObserverMap; // androidx.arch.core.internal.FastSafeIterableMap
        // virtual: androidx.arch.core.internal.FastSafeIterableMap.putIfAbsent -> java.lang.Object
        result = androidx.arch.core.internal.FastSafeIterableMap.putIfAbsent(v2, v9, v1);
        v2 = result;
        v2 = (androidx.lifecycle.LifecycleRegistry$ObserverWithState) v0;
        if (v2 == null) goto L_003e;
        return;
        v3 = v8.mLifecycleOwner; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v3);
        v3 = result;
        v3 = (androidx.lifecycle.LifecycleOwner) v0;
        if (v3 != null) goto L_0054;
        return;
        v4 = v8.mAddingObserverCounter; // int
        v5 = 1;
        if (v4 != null) goto L_006c;
        v4 = v8.mHandlingEvent; // boolean
        if (v4 == null) goto L_0068;
        goto L_006c;
        v4 = 0;
        goto L_006e;
        v4 = 1;
        // direct: androidx.lifecycle.LifecycleRegistry.calculateTargetState -> androidx.lifecycle.Lifecycle$State
        result = androidx.lifecycle.LifecycleRegistry.calculateTargetState(v8, v9);
        v6 = result;
        v7 = v8.mAddingObserverCounter; // int
        v7 += v5;
        v8.mAddingObserverCounter = v7; // int
        v7 = v1.mState; // androidx.lifecycle.Lifecycle$State
        // virtual: androidx.lifecycle.Lifecycle$State.compareTo -> int
        result = androidx.lifecycle.Lifecycle$State.compareTo(v7, v6);
        v7 = result;
        if (v7 >= 0) goto L_00cc;
        v7 = v8.mObserverMap; // androidx.arch.core.internal.FastSafeIterableMap
        // virtual: androidx.arch.core.internal.FastSafeIterableMap.contains -> boolean
        result = androidx.arch.core.internal.FastSafeIterableMap.contains(v7, v9);
        v7 = result;
        if (v7 == null) goto L_00cc;
        v7 = v1.mState; // androidx.lifecycle.Lifecycle$State
        androidx.lifecycle.LifecycleRegistry.pushParentState(v8, v7);
        v7 = v1.mState; // androidx.lifecycle.Lifecycle$State
        // static: androidx.lifecycle.LifecycleRegistry.upEvent -> androidx.lifecycle.Lifecycle$Event
        result = androidx.lifecycle.LifecycleRegistry.upEvent(v7);
        v7 = result;
        androidx.lifecycle.LifecycleRegistry$ObserverWithState.dispatchEvent(v1, v3, v7);
        androidx.lifecycle.LifecycleRegistry.popParentState(v8);
        // direct: androidx.lifecycle.LifecycleRegistry.calculateTargetState -> androidx.lifecycle.Lifecycle$State
        result = androidx.lifecycle.LifecycleRegistry.calculateTargetState(v8, v9);
        v6 = result;
        goto L_0080;
        if (v4 != null) goto L_00d6;
        androidx.lifecycle.LifecycleRegistry.sync(v8);
        v7 = v8.mAddingObserverCounter; // int
        v7 -= v5;
        v8.mAddingObserverCounter = v7; // int
        return;
    }

    public void method_27674() {
        v1 = this;
        v0 = v1.mState; // androidx.lifecycle.Lifecycle$State
        return v0;
    }

    public void method_27675() {
        v1 = this;
        v0 = v1.mObserverMap; // androidx.arch.core.internal.FastSafeIterableMap
        // virtual: androidx.arch.core.internal.FastSafeIterableMap.size -> int
        result = androidx.arch.core.internal.FastSafeIterableMap.size(v0);
        v0 = result;
        return v0;
    }

    public void method_27677() {
        v1 = this;
        v2 = v7;
        // static: androidx.lifecycle.LifecycleRegistry.getStateAfter -> androidx.lifecycle.Lifecycle$State
        result = androidx.lifecycle.LifecycleRegistry.getStateAfter(v2);
        v0 = result;
        androidx.lifecycle.LifecycleRegistry.moveToState(v1, v0);
        return;
    }

    public void method_27679() {
        v0 = this;
        v1 = v6;
        androidx.lifecycle.LifecycleRegistry.moveToState(v0, v1);
        return;
    }

    public void method_27684() {
        v1 = this;
        v2 = v7;
        v0 = v1.mObserverMap; // androidx.arch.core.internal.FastSafeIterableMap
        // virtual: androidx.arch.core.internal.FastSafeIterableMap.remove -> java.lang.Object
        result = androidx.arch.core.internal.FastSafeIterableMap.remove(v0, v2);
        return;
    }

}
