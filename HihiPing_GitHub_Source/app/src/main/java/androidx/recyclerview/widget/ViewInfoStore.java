package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/ViewInfoStore;
 class ViewInfoStore {

    // --- Static Fields ---
    private static final boolean DEBUG;

    // --- Instance Fields ---
    final androidx.collection.ArrayMap mLayoutHolderMap;
    final androidx.collection.LongSparseArray mOldChangedHolders;

     void ViewInfoStore() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new androidx.collection.ArrayMap();
        v0 = /* new androidx.collection.ArrayMap(); */ androidx.collection.ArrayMap.<init>(v0);
        v1.mLayoutHolderMap = v0; // androidx.collection.ArrayMap
        v0 = new androidx.collection.LongSparseArray();
        v0 = /* new androidx.collection.LongSparseArray(); */ androidx.collection.LongSparseArray.<init>(v0);
        v1.mOldChangedHolders = v0; // androidx.collection.LongSparseArray
        return;
    }

    private androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo popFromLayoutStep(androidx.recyclerview.widget.RecyclerView$ViewHolder p0, int p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v0 = v4.mLayoutHolderMap; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.indexOfKey -> int
        result = androidx.collection.ArrayMap.indexOfKey(v0, v5);
        v0 = result;
        v1 = 0;
        if (v0 >= 0) goto L_0020;
        return v1;
        v2 = v4.mLayoutHolderMap; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.valueAt -> java.lang.Object
        result = androidx.collection.ArrayMap.valueAt(v2, v0);
        v2 = result;
        v2 = (androidx.recyclerview.widget.ViewInfoStore$InfoRecord) v0;
        if (v2 == null) goto L_0092;
        v3 = v2.flags; // int
        v3 &= v6;
        if (v3 == null) goto L_0092;
        v1 = v2.flags; // int
        v3 = ~v6;
        v1 &= v3;
        v2.flags = v1; // int
        v1 = 4;
        if (v6 != v1) goto L_0056;
        v1 = v2.preInfo; // androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo
        goto L_0062;
        v1 = 8;
        if (v6 != v1) goto L_0080;
        v1 = v2.postInfo; // androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo
        v3 = v2.flags; // int
        v3 = v3 & 12;
        if (v3 != null) goto L_007e;
        v3 = v4.mLayoutHolderMap; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.removeAt -> java.lang.Object
        result = androidx.collection.ArrayMap.removeAt(v3, v0);
        androidx.recyclerview.widget.ViewInfoStore$InfoRecord.recycle(v2);
        return v1;
        v1 = new java.lang.IllegalArgumentException();
        v3 = "Must provide flag PRE or POST";
        v1 = /* new java.lang.IllegalArgumentException(v3); */ java.lang.IllegalArgumentException.<init>(v1, v3);
        throw v1;
        return v1;
    }

     void method_32797() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mLayoutHolderMap; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v0, v3);
        v0 = result;
        v0 = (androidx.recyclerview.widget.ViewInfoStore$InfoRecord) v0;
        if (v0 != null) goto L_0032;
        // static: androidx.recyclerview.widget.ViewInfoStore$InfoRecord.obtain -> androidx.recyclerview.widget.ViewInfoStore$InfoRecord
        result = androidx.recyclerview.widget.ViewInfoStore$InfoRecord.obtain();
        v0 = result;
        v1 = v2.mLayoutHolderMap; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v1, v3, v0);
        v1 = v0.flags; // int
        v1 = v1 | 2;
        v0.flags = v1; // int
        v0.preInfo = v4; // androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo
        return;
    }

     void method_32798() {
        v2 = this;
        v3 = v8;
        v0 = v2.mLayoutHolderMap; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v0, v3);
        v0 = result;
        v0 = (androidx.recyclerview.widget.ViewInfoStore$InfoRecord) v0;
        if (v0 != null) goto L_002e;
        // static: androidx.recyclerview.widget.ViewInfoStore$InfoRecord.obtain -> androidx.recyclerview.widget.ViewInfoStore$InfoRecord
        result = androidx.recyclerview.widget.ViewInfoStore$InfoRecord.obtain();
        v0 = result;
        v1 = v2.mLayoutHolderMap; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v1, v3, v0);
        v1 = v0.flags; // int
        v1 = v1 | 1;
        v0.flags = v1; // int
        return;
    }

     void method_32799() {
        v1 = this;
        v2 = v0;
        v4 = v11;
        v0 = v1.mOldChangedHolders; // androidx.collection.LongSparseArray
        androidx.collection.LongSparseArray.put(v0, v2, v3, v4);
        return;
    }

     void method_32800() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mLayoutHolderMap; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v0, v3);
        v0 = result;
        v0 = (androidx.recyclerview.widget.ViewInfoStore$InfoRecord) v0;
        if (v0 != null) goto L_0032;
        // static: androidx.recyclerview.widget.ViewInfoStore$InfoRecord.obtain -> androidx.recyclerview.widget.ViewInfoStore$InfoRecord
        result = androidx.recyclerview.widget.ViewInfoStore$InfoRecord.obtain();
        v0 = result;
        v1 = v2.mLayoutHolderMap; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v1, v3, v0);
        v0.postInfo = v4; // androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo
        v1 = v0.flags; // int
        v1 = v1 | 8;
        v0.flags = v1; // int
        return;
    }

     void method_32801() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mLayoutHolderMap; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v0, v3);
        v0 = result;
        v0 = (androidx.recyclerview.widget.ViewInfoStore$InfoRecord) v0;
        if (v0 != null) goto L_0032;
        // static: androidx.recyclerview.widget.ViewInfoStore$InfoRecord.obtain -> androidx.recyclerview.widget.ViewInfoStore$InfoRecord
        result = androidx.recyclerview.widget.ViewInfoStore$InfoRecord.obtain();
        v0 = result;
        v1 = v2.mLayoutHolderMap; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v1, v3, v0);
        v0.preInfo = v4; // androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo
        v1 = v0.flags; // int
        v1 = v1 | 4;
        v0.flags = v1; // int
        return;
    }

     void method_32802() {
        v1 = this;
        v0 = v1.mLayoutHolderMap; // androidx.collection.ArrayMap
        androidx.collection.ArrayMap.clear(v0);
        v0 = v1.mOldChangedHolders; // androidx.collection.LongSparseArray
        androidx.collection.LongSparseArray.clear(v0);
        return;
    }

     void method_32803() {
        v1 = this;
        v2 = v0;
        v0 = v1.mOldChangedHolders; // androidx.collection.LongSparseArray
        // virtual: androidx.collection.LongSparseArray.get -> java.lang.Object
        result = androidx.collection.LongSparseArray.get(v0, v2, v3);
        v0 = result;
        v0 = (androidx.recyclerview.widget.RecyclerView$ViewHolder) v0;
        return v0;
    }

     void method_32804() {
        v3 = this;
        v4 = v9;
        v0 = v3.mLayoutHolderMap; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v0, v4);
        v0 = result;
        v0 = (androidx.recyclerview.widget.ViewInfoStore$InfoRecord) v0;
        v1 = 1;
        if (v0 == null) goto L_002a;
        v2 = v0.flags; // int
        v2 &= v1;
        if (v2 == null) goto L_002a;
        goto L_002c;
        v1 = 0;
        return v1;
    }

     void method_32805() {
        v2 = this;
        v3 = v8;
        v0 = v2.mLayoutHolderMap; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v0, v3);
        v0 = result;
        v0 = (androidx.recyclerview.widget.ViewInfoStore$InfoRecord) v0;
        if (v0 == null) goto L_002c;
        v1 = v0.flags; // int
        v1 = v1 & 4;
        if (v1 == null) goto L_002c;
        v1 = 1;
        goto L_002e;
        v1 = 0;
        return v1;
    }

     void method_32806() {
        v0 = this;
        androidx.recyclerview.widget.ViewInfoStore$InfoRecord.drainCache();
        return;
    }

    public void method_32807() {
        v0 = this;
        v1 = v6;
        androidx.recyclerview.widget.ViewInfoStore.removeFromDisappearedInLayout(v0, v1);
        return;
    }

     void method_32809() {
        v1 = this;
        v2 = v7;
        v0 = 8;
        // direct: androidx.recyclerview.widget.ViewInfoStore.popFromLayoutStep -> androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo
        result = androidx.recyclerview.widget.ViewInfoStore.popFromLayoutStep(v1, v2, v0);
        v0 = result;
        return v0;
    }

     void method_32810() {
        v1 = this;
        v2 = v7;
        v0 = 4;
        // direct: androidx.recyclerview.widget.ViewInfoStore.popFromLayoutStep -> androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo
        result = androidx.recyclerview.widget.ViewInfoStore.popFromLayoutStep(v1, v2, v0);
        v0 = result;
        return v0;
    }

     void method_32811() {
        v5 = this;
        v6 = v11;
        v0 = v5.mLayoutHolderMap; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.size -> int
        result = androidx.collection.ArrayMap.size(v0);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_00fe;
        v1 = v5.mLayoutHolderMap; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.keyAt -> java.lang.Object
        result = androidx.collection.ArrayMap.keyAt(v1, v0);
        v1 = result;
        v1 = (androidx.recyclerview.widget.RecyclerView$ViewHolder) v0;
        v2 = v5.mLayoutHolderMap; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.removeAt -> java.lang.Object
        result = androidx.collection.ArrayMap.removeAt(v2, v0);
        v2 = result;
        v2 = (androidx.recyclerview.widget.ViewInfoStore$InfoRecord) v0;
        v3 = v2.flags; // int
        v4 = 3;
        v3 &= v4;
        if (v3 != v4) goto L_0050;
        androidx.recyclerview.widget.ViewInfoStore$ProcessCallback.unused(v6, v1);
        goto L_00f2;
        v3 = v2.flags; // int
        v3 = v3 & 1;
        if (v3 == null) goto L_007c;
        v3 = v2.preInfo; // androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo
        if (v3 != null) goto L_006c;
        androidx.recyclerview.widget.ViewInfoStore$ProcessCallback.unused(v6, v1);
        goto L_00f2;
        v3 = v2.preInfo; // androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo
        v4 = v2.postInfo; // androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo
        androidx.recyclerview.widget.ViewInfoStore$ProcessCallback.processDisappeared(v6, v1, v3, v4);
        goto L_00f2;
        v3 = v2.flags; // int
        v4 = 14;
        v3 &= v4;
        if (v3 != v4) goto L_009a;
        v3 = v2.preInfo; // androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo
        v4 = v2.postInfo; // androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo
        androidx.recyclerview.widget.ViewInfoStore$ProcessCallback.processAppeared(v6, v1, v3, v4);
        goto L_00f2;
        v3 = v2.flags; // int
        v4 = 12;
        v3 &= v4;
        if (v3 != v4) goto L_00b8;
        v3 = v2.preInfo; // androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo
        v4 = v2.postInfo; // androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo
        androidx.recyclerview.widget.ViewInfoStore$ProcessCallback.processPersistent(v6, v1, v3, v4);
        goto L_00f2;
        v3 = v2.flags; // int
        v3 = v3 & 4;
        if (v3 == null) goto L_00d2;
        v3 = v2.preInfo; // androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo
        v4 = 0;
        androidx.recyclerview.widget.ViewInfoStore$ProcessCallback.processDisappeared(v6, v1, v3, v4);
        goto L_00f2;
        v3 = v2.flags; // int
        v3 = v3 & 8;
        if (v3 == null) goto L_00ee;
        v3 = v2.preInfo; // androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo
        v4 = v2.postInfo; // androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo
        androidx.recyclerview.widget.ViewInfoStore$ProcessCallback.processAppeared(v6, v1, v3, v4);
        goto L_00f2;
        v3 = v2.flags; // int
        androidx.recyclerview.widget.ViewInfoStore$InfoRecord.recycle(v2);
        v0 = v0 + -1;
        goto L_0018;
        return;
    }

     void method_32812() {
        v2 = this;
        v3 = v8;
        v0 = v2.mLayoutHolderMap; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v0, v3);
        v0 = result;
        v0 = (androidx.recyclerview.widget.ViewInfoStore$InfoRecord) v0;
        if (v0 != null) goto L_001e;
        return;
        v1 = v0.flags; // int
        v1 = v1 & -2;
        v0.flags = v1; // int
        return;
    }

     void method_32813() {
        v2 = this;
        v3 = v8;
        v0 = v2.mOldChangedHolders; // androidx.collection.LongSparseArray
        // virtual: androidx.collection.LongSparseArray.size -> int
        result = androidx.collection.LongSparseArray.size(v0);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_003e;
        v1 = v2.mOldChangedHolders; // androidx.collection.LongSparseArray
        // virtual: androidx.collection.LongSparseArray.valueAt -> java.lang.Object
        result = androidx.collection.LongSparseArray.valueAt(v1, v0);
        v1 = result;
        if (v3 != v1) goto L_0038;
        v1 = v2.mOldChangedHolders; // androidx.collection.LongSparseArray
        androidx.collection.LongSparseArray.removeAt(v1, v0);
        goto L_003e;
        v0 = v0 + -1;
        goto L_0018;
        v0 = v2.mLayoutHolderMap; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.remove -> java.lang.Object
        result = androidx.collection.ArrayMap.remove(v0, v3);
        v0 = result;
        v0 = (androidx.recyclerview.widget.ViewInfoStore$InfoRecord) v0;
        if (v0 == null) goto L_0058;
        androidx.recyclerview.widget.ViewInfoStore$InfoRecord.recycle(v0);
        return;
    }

}
