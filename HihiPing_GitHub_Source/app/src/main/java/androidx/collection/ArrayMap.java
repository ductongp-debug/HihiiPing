package androidx.collection;

// Decompiled from: Landroidx/collection/ArrayMap;
public class ArrayMap extends androidx.collection.SimpleArrayMap implements java.util.Map {


    // --- Instance Fields ---
     androidx.collection.MapCollections mCollections;

    public void ArrayMap() {
        v0 = this;
        v0 = /* new androidx.collection.SimpleArrayMap(); */ androidx.collection.SimpleArrayMap.<init>(v0);
        return;
    }

    public void ArrayMap(int p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new androidx.collection.SimpleArrayMap(v1); */ androidx.collection.SimpleArrayMap.<init>(v0, v1);
        return;
    }

    public void ArrayMap(androidx.collection.SimpleArrayMap p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new androidx.collection.SimpleArrayMap(v1); */ androidx.collection.SimpleArrayMap.<init>(v0, v1);
        return;
    }

    private androidx.collection.MapCollections getCollection() {
        v1 = this;
        v0 = v1.mCollections; // androidx.collection.MapCollections
        if (v0 != null) goto L_001a;
        v0 = new androidx.collection.ArrayMap$1();
        v0 = /* new androidx.collection.ArrayMap$1(v1); */ androidx.collection.ArrayMap$1.<init>(v0, v1);
        v1.mCollections = v0; // androidx.collection.MapCollections
        v0 = v1.mCollections; // androidx.collection.MapCollections
        return v0;
    }

    public void onAnimationEnd(android.animation.Animator p0) {
        v1 = this;
        v2 = p0;
        // static: androidx.collection.MapCollections.containsAllHelper -> boolean
        result = androidx.collection.MapCollections.containsAllHelper(v1, v2);
        v0 = result;
        return v0;
    }

    public java.util.ArrayList add(java.util.ArrayList p0, java.lang.Object p1) {
        v1 = this;
        // direct: androidx.collection.ArrayMap.getCollection -> androidx.collection.MapCollections
        result = androidx.collection.ArrayMap.getCollection(v1);
        v0 = result;
        // virtual: androidx.collection.MapCollections.getEntrySet -> java.util.Set
        result = androidx.collection.MapCollections.getEntrySet(v0);
        v0 = result;
        return v0;
    }

    public void onTransitionResume(androidx.transition.Transition p0) {
        v1 = this;
        // direct: androidx.collection.ArrayMap.getCollection -> androidx.collection.MapCollections
        result = androidx.collection.ArrayMap.getCollection(v1);
        v0 = result;
        // virtual: androidx.collection.MapCollections.getKeySet -> java.util.Set
        result = androidx.collection.MapCollections.getKeySet(v0);
        v0 = result;
        return v0;
    }

    static {
        v4 = v9;
        v5 = v10;
        v0 = v4.mSize; // int
        // interface: java.util.Map.size -> int
        result = java.util.Map.size(v5);
        v1 = result;
        v0 += v1;
        androidx.collection.ArrayMap.ensureCapacity(v4, v0);
        // interface: java.util.Map.entrySet -> java.util.Set
        result = java.util.Map.entrySet(v5);
        v0 = result;
        // interface: java.util.Set.iterator -> java.util.Iterator
        result = java.util.Set.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_005c;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (java.util.Map$Entry) v0;
        // interface: java.util.Map$Entry.getKey -> java.lang.Object
        result = java.util.Map$Entry.getKey(v1);
        v2 = result;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v1);
        v3 = result;
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v4, v2, v3);
        goto L_002c;
        return;
    }

    public void ArrayMap(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        // static: androidx.collection.MapCollections.removeAllHelper -> boolean
        result = androidx.collection.MapCollections.removeAllHelper(v1, v2);
        v0 = result;
        return v0;
    }

    public androidx.transition.Transition addTarget(int p0) {
        v1 = this;
        v2 = p0;
        // static: androidx.collection.MapCollections.retainAllHelper -> boolean
        result = androidx.collection.MapCollections.retainAllHelper(v1, v2);
        v0 = result;
        return v0;
    }

    public void addUnmatched(androidx.collection.ArrayMap p0, androidx.collection.ArrayMap p1) {
        v1 = this;
        // direct: androidx.collection.ArrayMap.getCollection -> androidx.collection.MapCollections
        result = androidx.collection.ArrayMap.getCollection(v1);
        v0 = result;
        // virtual: androidx.collection.MapCollections.getValues -> java.util.Collection
        result = androidx.collection.MapCollections.getValues(v0);
        v0 = result;
        return v0;
    }

}
