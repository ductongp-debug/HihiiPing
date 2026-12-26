package androidx.lifecycle;

// Decompiled from: Landroidx/lifecycle/MediatorLiveData;
public class MediatorLiveData extends androidx.lifecycle.MutableLiveData {


    // --- Instance Fields ---
    private androidx.arch.core.internal.SafeIterableMap mSources;

    public void MediatorLiveData() {
        v1 = this;
        v1 = /* new androidx.lifecycle.MutableLiveData(); */ androidx.lifecycle.MutableLiveData.<init>(v1);
        v0 = new androidx.arch.core.internal.SafeIterableMap();
        v0 = /* new androidx.arch.core.internal.SafeIterableMap(); */ androidx.arch.core.internal.SafeIterableMap.<init>(v0);
        v1.mSources = v0; // androidx.arch.core.internal.SafeIterableMap
        return;
    }

    public void method_27783() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        v0 = new androidx.lifecycle.MediatorLiveData$Source();
        v0 = /* new androidx.lifecycle.MediatorLiveData$Source(v5, v6); */ androidx.lifecycle.MediatorLiveData$Source.<init>(v0, v5, v6);
        v1 = v4.mSources; // androidx.arch.core.internal.SafeIterableMap
        // virtual: androidx.arch.core.internal.SafeIterableMap.putIfAbsent -> java.lang.Object
        result = androidx.arch.core.internal.SafeIterableMap.putIfAbsent(v1, v5, v0);
        v1 = result;
        v1 = (androidx.lifecycle.MediatorLiveData$Source) v0;
        if (v1 == null) goto L_0046;
        v2 = v1.mObserver; // androidx.lifecycle.Observer
        if (v2 != v6) goto L_0034;
        goto L_0046;
        v2 = new java.lang.IllegalArgumentException();
        v3 = "This source was already added with the different observer";
        v2 = /* new java.lang.IllegalArgumentException(v3); */ java.lang.IllegalArgumentException.<init>(v2, v3);
        throw v2;
        if (v1 == null) goto L_004c;
        return;
        // virtual: androidx.lifecycle.MediatorLiveData.hasActiveObservers -> boolean
        result = androidx.lifecycle.MediatorLiveData.hasActiveObservers(v4);
        v2 = result;
        if (v2 == null) goto L_005e;
        androidx.lifecycle.MediatorLiveData$Source.plug(v0);
        return;
    }

    protected void method_27785() {
        v3 = this;
        v0 = v3.mSources; // androidx.arch.core.internal.SafeIterableMap
        // virtual: androidx.arch.core.internal.SafeIterableMap.iterator -> java.util.Iterator
        result = androidx.arch.core.internal.SafeIterableMap.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_003c;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (java.util.Map$Entry) v0;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v1);
        v2 = result;
        v2 = (androidx.lifecycle.MediatorLiveData$Source) v0;
        androidx.lifecycle.MediatorLiveData$Source.plug(v2);
        goto L_0010;
        return;
    }

    protected void method_27786() {
        v3 = this;
        v0 = v3.mSources; // androidx.arch.core.internal.SafeIterableMap
        // virtual: androidx.arch.core.internal.SafeIterableMap.iterator -> java.util.Iterator
        result = androidx.arch.core.internal.SafeIterableMap.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_003c;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (java.util.Map$Entry) v0;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v1);
        v2 = result;
        v2 = (androidx.lifecycle.MediatorLiveData$Source) v0;
        androidx.lifecycle.MediatorLiveData$Source.unplug(v2);
        goto L_0010;
        return;
    }

    public void method_27787() {
        v1 = this;
        v2 = v7;
        v0 = v1.mSources; // androidx.arch.core.internal.SafeIterableMap
        // virtual: androidx.arch.core.internal.SafeIterableMap.remove -> java.lang.Object
        result = androidx.arch.core.internal.SafeIterableMap.remove(v0, v2);
        v0 = result;
        v0 = (androidx.lifecycle.MediatorLiveData$Source) v0;
        if (v0 == null) goto L_0022;
        androidx.lifecycle.MediatorLiveData$Source.unplug(v0);
        return;
    }

}
