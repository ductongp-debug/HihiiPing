package androidx.transition;

// Decompiled from: Landroidx/transition/TransitionValuesMaps;
 class TransitionValuesMaps {


    // --- Instance Fields ---
    final android.util.SparseArray mIdValues;
    final androidx.collection.LongSparseArray mItemIdValues;
    final androidx.collection.ArrayMap mNameValues;
    final androidx.collection.ArrayMap mViewValues;

     void TransitionValuesMaps() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new androidx.collection.ArrayMap();
        v0 = /* new androidx.collection.ArrayMap(); */ androidx.collection.ArrayMap.<init>(v0);
        v1.mViewValues = v0; // androidx.collection.ArrayMap
        v0 = new android.util.SparseArray();
        v0 = /* new android.util.SparseArray(); */ android.util.SparseArray.<init>(v0);
        v1.mIdValues = v0; // android.util.SparseArray
        v0 = new androidx.collection.LongSparseArray();
        v0 = /* new androidx.collection.LongSparseArray(); */ androidx.collection.LongSparseArray.<init>(v0);
        v1.mItemIdValues = v0; // androidx.collection.LongSparseArray
        v0 = new androidx.collection.ArrayMap();
        v0 = /* new androidx.collection.ArrayMap(); */ androidx.collection.ArrayMap.<init>(v0);
        v1.mNameValues = v0; // androidx.collection.ArrayMap
        return;
    }

}
