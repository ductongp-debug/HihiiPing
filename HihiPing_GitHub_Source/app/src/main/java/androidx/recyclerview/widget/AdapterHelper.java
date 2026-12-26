package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/AdapterHelper;
 class AdapterHelper implements androidx.recyclerview.widget.OpReorderer$Callback {

    // --- Static Fields ---
    private static final boolean DEBUG;
    static final int POSITION_TYPE_INVISIBLE;
    static final int POSITION_TYPE_NEW_OR_LAID_OUT;
    private static java.lang.String TAG;

    // --- Instance Fields ---
    final androidx.recyclerview.widget.AdapterHelper$Callback mCallback;
    final boolean mDisableRecycler;
    private int mExistingUpdateTypes;
     java.lang.Runnable mOnItemProcessedCallback;
    final androidx.recyclerview.widget.OpReorderer mOpReorderer;
    final java.util.ArrayList mPendingUpdates;
    final java.util.ArrayList mPostponedList;
    private androidx.core.util.Pools$Pool mUpdateOpPool;

    static {
        v0 = "AHT";
        androidx.recyclerview.widget.AdapterHelper.TAG = v0; // static java.lang.String
        return;
    }

     void AdapterHelper(androidx.recyclerview.widget.AdapterHelper$Callback p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.recyclerview.widget.AdapterHelper(v2, v0); */ androidx.recyclerview.widget.AdapterHelper.<init>(v1, v2, v0);
        return;
    }

     void AdapterHelper(androidx.recyclerview.widget.AdapterHelper$Callback p0, boolean p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = new androidx.core.util.Pools$SimplePool();
        v1 = 30;
        v0 = /* new androidx.core.util.Pools$SimplePool(v1); */ androidx.core.util.Pools$SimplePool.<init>(v0, v1);
        v2.mUpdateOpPool = v0; // androidx.core.util.Pools$Pool
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v2.mPendingUpdates = v0; // java.util.ArrayList
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v2.mPostponedList = v0; // java.util.ArrayList
        v0 = 0;
        v2.mExistingUpdateTypes = v0; // int
        v2.mCallback = v3; // androidx.recyclerview.widget.AdapterHelper$Callback
        v2.mDisableRecycler = v4; // boolean
        v0 = new androidx.recyclerview.widget.OpReorderer();
        v0 = /* new androidx.recyclerview.widget.OpReorderer(v2); */ androidx.recyclerview.widget.OpReorderer.<init>(v0, v2);
        v2.mOpReorderer = v0; // androidx.recyclerview.widget.OpReorderer
        return;
    }

    private void applyAdd(androidx.recyclerview.widget.AdapterHelper$UpdateOp p0) {
        v0 = this;
        v1 = p0;
        androidx.recyclerview.widget.AdapterHelper.postponeAndUpdateViewHolders(v0, v1);
        return;
    }

    private void applyMove(androidx.recyclerview.widget.AdapterHelper$UpdateOp p0) {
        v0 = this;
        v1 = p0;
        androidx.recyclerview.widget.AdapterHelper.postponeAndUpdateViewHolders(v0, v1);
        return;
    }

    private void applyRemove(androidx.recyclerview.widget.AdapterHelper$UpdateOp p0) {
        v11 = this;
        v12 = p0;
        v0 = v12.positionStart; // int
        v1 = 0;
        v2 = v12.positionStart; // int
        v3 = v12.itemCount; // int
        v2 += v3;
        v3 = -1;
        v4 = v12.positionStart; // int
        v5 = 0;
        v6 = 2;
        if (v4 >= v2) goto L_008a;
        v7 = 0;
        v8 = v11.mCallback; // androidx.recyclerview.widget.AdapterHelper$Callback
        // interface: androidx.recyclerview.widget.AdapterHelper$Callback.findViewHolder -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.AdapterHelper$Callback.findViewHolder(v8, v4);
        v8 = result;
        v9 = 1;
        if (v8 != null) goto L_0060;
        // direct: androidx.recyclerview.widget.AdapterHelper.canFindInPreLayout -> boolean
        result = androidx.recyclerview.widget.AdapterHelper.canFindInPreLayout(v11, v4);
        v10 = result;
        if (v10 == null) goto L_0048;
        goto L_0060;
        if (v3 != v9) goto L_005c;
        // virtual: androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp -> androidx.recyclerview.widget.AdapterHelper$UpdateOp
        result = androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp(v11, v6, v0, v1, v5);
        v5 = result;
        androidx.recyclerview.widget.AdapterHelper.postponeAndUpdateViewHolders(v11, v5);
        v7 = 1;
        v3 = 0;
        goto L_0076;
        if (v3 != null) goto L_0074;
        // virtual: androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp -> androidx.recyclerview.widget.AdapterHelper$UpdateOp
        result = androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp(v11, v6, v0, v1, v5);
        v5 = result;
        androidx.recyclerview.widget.AdapterHelper.dispatchAndUpdateViewHolders(v11, v5);
        v7 = 1;
        v3 = 1;
        if (v7 == null) goto L_0082;
        v4 -= v1;
        v2 -= v1;
        v1 = 1;
        goto L_0086;
        v1 = v1 + 1;
        v4 += v9;
        goto L_001e;
        v4 = v12.itemCount; // int
        if (v1 == v4) goto L_00a0;
        androidx.recyclerview.widget.AdapterHelper.recycleUpdateOp(v11, v12);
        // virtual: androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp -> androidx.recyclerview.widget.AdapterHelper$UpdateOp
        result = androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp(v11, v6, v0, v1, v5);
        v12 = result;
        if (v3 != null) goto L_00ac;
        androidx.recyclerview.widget.AdapterHelper.dispatchAndUpdateViewHolders(v11, v12);
        goto L_00b2;
        androidx.recyclerview.widget.AdapterHelper.postponeAndUpdateViewHolders(v11, v12);
        return;
    }

    private void applyUpdate(androidx.recyclerview.widget.AdapterHelper$UpdateOp p0) {
        v9 = this;
        v10 = p0;
        v0 = v10.positionStart; // int
        v1 = 0;
        v2 = v10.positionStart; // int
        v3 = v10.itemCount; // int
        v2 += v3;
        v3 = -1;
        v4 = v10.positionStart; // int
        v5 = 4;
        if (v4 >= v2) goto L_0088;
        v6 = v9.mCallback; // androidx.recyclerview.widget.AdapterHelper$Callback
        // interface: androidx.recyclerview.widget.AdapterHelper$Callback.findViewHolder -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.AdapterHelper$Callback.findViewHolder(v6, v4);
        v6 = result;
        v7 = 1;
        if (v6 != null) goto L_0062;
        // direct: androidx.recyclerview.widget.AdapterHelper.canFindInPreLayout -> boolean
        result = androidx.recyclerview.widget.AdapterHelper.canFindInPreLayout(v9, v4);
        v8 = result;
        if (v8 == null) goto L_0044;
        goto L_0062;
        if (v3 != v7) goto L_005e;
        v8 = v10.payload; // java.lang.Object
        // virtual: androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp -> androidx.recyclerview.widget.AdapterHelper$UpdateOp
        result = androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp(v9, v5, v0, v1, v8);
        v5 = result;
        androidx.recyclerview.widget.AdapterHelper.postponeAndUpdateViewHolders(v9, v5);
        v1 = 0;
        v0 = v4;
        v3 = 0;
        goto L_007e;
        if (v3 != null) goto L_007c;
        v8 = v10.payload; // java.lang.Object
        // virtual: androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp -> androidx.recyclerview.widget.AdapterHelper$UpdateOp
        result = androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp(v9, v5, v0, v1, v8);
        v5 = result;
        androidx.recyclerview.widget.AdapterHelper.dispatchAndUpdateViewHolders(v9, v5);
        v1 = 0;
        v0 = v4;
        v3 = 1;
        v1 += v7;
        v4 = v4 + 1;
        goto L_001e;
        v4 = v10.itemCount; // int
        if (v1 == v4) goto L_00a2;
        v4 = v10.payload; // java.lang.Object
        androidx.recyclerview.widget.AdapterHelper.recycleUpdateOp(v9, v10);
        // virtual: androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp -> androidx.recyclerview.widget.AdapterHelper$UpdateOp
        result = androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp(v9, v5, v0, v1, v4);
        v10 = result;
        if (v3 != null) goto L_00ae;
        androidx.recyclerview.widget.AdapterHelper.dispatchAndUpdateViewHolders(v9, v10);
        goto L_00b4;
        androidx.recyclerview.widget.AdapterHelper.postponeAndUpdateViewHolders(v9, v10);
        return;
    }

    private boolean canFindInPreLayout(int p0) {
        v7 = this;
        v8 = p0;
        v0 = v7.mPostponedList; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0086;
        v2 = v7.mPostponedList; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.recyclerview.widget.AdapterHelper$UpdateOp) v0;
        v3 = v2.cmd; // int
        v4 = 8;
        v5 = 1;
        if (v3 != v4) goto L_004e;
        v3 = v2.itemCount; // int
        v4 = v1 + 1;
        // virtual: androidx.recyclerview.widget.AdapterHelper.findPositionOffset -> int
        result = androidx.recyclerview.widget.AdapterHelper.findPositionOffset(v7, v3, v4);
        v3 = result;
        if (v3 != v8) goto L_0080;
        return v5;
        v3 = v2.cmd; // int
        if (v3 != v5) goto L_0080;
        v3 = v2.positionStart; // int
        v4 = v2.itemCount; // int
        v3 += v4;
        v4 = v2.positionStart; // int
        if (v4 >= v3) goto L_0080;
        v6 = v1 + 1;
        // virtual: androidx.recyclerview.widget.AdapterHelper.findPositionOffset -> int
        result = androidx.recyclerview.widget.AdapterHelper.findPositionOffset(v7, v4, v6);
        v6 = result;
        if (v6 != v8) goto L_007a;
        return v5;
        v4 = v4 + 1;
        goto L_0064;
        v1 = v1 + 1;
        goto L_0016;
        v1 = 0;
        return v1;
    }

    private void dispatchAndUpdateViewHolders(androidx.recyclerview.widget.AdapterHelper$UpdateOp p0) {
        v12 = this;
        v13 = p0;
        v0 = v13.cmd; // int
        v1 = 1;
        if (v0 == v1) goto L_0120;
        v0 = v13.cmd; // int
        v2 = 8;
        if (v0 == v2) goto L_0120;
        v0 = v13.positionStart; // int
        v2 = v13.cmd; // int
        // direct: androidx.recyclerview.widget.AdapterHelper.updatePositionWithPostponed -> int
        result = androidx.recyclerview.widget.AdapterHelper.updatePositionWithPostponed(v12, v0, v2);
        v0 = result;
        v2 = 1;
        v3 = v13.positionStart; // int
        v4 = v13.cmd; // int
        switch (v4) { /* packed/sparse-switch */ }
        v1 = new java.lang.IllegalArgumentException();
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "op should be remove or update.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v13);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v1 = /* new java.lang.IllegalArgumentException(v4); */ java.lang.IllegalArgumentException.<init>(v1, v4);
        throw v1;
        v4 = 1;
        goto L_0076;
        v4 = 0;
        v5 = 1;
        v6 = v13.itemCount; // int
        if (v5 >= v6) goto L_00f8;
        v6 = v13.positionStart; // int
        v7 = v4 * v5;
        v6 += v7;
        v7 = v13.cmd; // int
        // direct: androidx.recyclerview.widget.AdapterHelper.updatePositionWithPostponed -> int
        result = androidx.recyclerview.widget.AdapterHelper.updatePositionWithPostponed(v12, v6, v7);
        v7 = result;
        v8 = 0;
        v9 = v13.cmd; // int
        v10 = 0;
        switch (v9) { /* packed/sparse-switch */ }
        goto L_00bc;
        v9 = v0 + 1;
        if (v7 != v9) goto L_00b0;
        v10 = 1;
        v8 = v10;
        goto L_00bc;
        if (v7 != v0) goto L_00ba;
        v10 = 1;
        v8 = v10;
        if (v8 == null) goto L_00c6;
        v2 = v2 + 1;
        goto L_00f2;
        v9 = v13.cmd; // int
        v10 = v13.payload; // java.lang.Object
        // virtual: androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp -> androidx.recyclerview.widget.AdapterHelper$UpdateOp
        result = androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp(v12, v9, v0, v2, v10);
        v9 = result;
        androidx.recyclerview.widget.AdapterHelper.dispatchFirstPassAndUpdateViewHolders(v12, v9, v3);
        androidx.recyclerview.widget.AdapterHelper.recycleUpdateOp(v12, v9);
        v10 = v13.cmd; // int
        v11 = 4;
        if (v10 != v11) goto L_00ee;
        v3 += v2;
        v0 = v7;
        v2 = 1;
        v5 = v5 + 1;
        goto L_0078;
        v1 = v13.payload; // java.lang.Object
        androidx.recyclerview.widget.AdapterHelper.recycleUpdateOp(v12, v13);
        if (v2 <= 0) goto L_011e;
        v5 = v13.cmd; // int
        // virtual: androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp -> androidx.recyclerview.widget.AdapterHelper$UpdateOp
        result = androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp(v12, v5, v0, v2, v1);
        v5 = result;
        androidx.recyclerview.widget.AdapterHelper.dispatchFirstPassAndUpdateViewHolders(v12, v5, v3);
        androidx.recyclerview.widget.AdapterHelper.recycleUpdateOp(v12, v5);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "should not dispatch add or move for pre layout";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v2 = v0;
        synchronized (v0) {
        v0 = v27;
        v2 = v0;
        v0 = result;
        v0 = v4;
    }

    private void postponeAndUpdateViewHolders(androidx.recyclerview.widget.AdapterHelper$UpdateOp p0) {
        v4 = this;
        v5 = p0;
        v0 = v4.mPostponedList; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v5);
        v0 = v5.cmd; // int
        switch (v0) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Unknown update op type for ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = v4.mCallback; // androidx.recyclerview.widget.AdapterHelper$Callback
        v1 = v5.positionStart; // int
        v2 = v5.itemCount; // int
        androidx.recyclerview.widget.AdapterHelper$Callback.offsetPositionsForMove(v0, v1, v2);
        goto L_00a0;
        v0 = v4.mCallback; // androidx.recyclerview.widget.AdapterHelper$Callback
        v1 = v5.positionStart; // int
        v2 = v5.itemCount; // int
        v3 = v5.payload; // java.lang.Object
        androidx.recyclerview.widget.AdapterHelper$Callback.markViewHoldersUpdated(v0, v1, v2, v3);
        goto L_00a0;
        v0 = v4.mCallback; // androidx.recyclerview.widget.AdapterHelper$Callback
        v1 = v5.positionStart; // int
        v2 = v5.itemCount; // int
        androidx.recyclerview.widget.AdapterHelper$Callback.offsetPositionsForRemovingLaidOutOrNewView(v0, v1, v2);
        goto L_00a0;
        v0 = v4.mCallback; // androidx.recyclerview.widget.AdapterHelper$Callback
        v1 = v5.positionStart; // int
        v2 = v5.itemCount; // int
        androidx.recyclerview.widget.AdapterHelper$Callback.offsetPositionsForAdd(v0, v1, v2);
        return;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        if (v0 >= 0) goto L_00b8;
        v0 = cmp-long(v0, v0);
        // filled-new-array/range byte()
    }

    private int updatePositionWithPostponed(int p0, int p1) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v0 = v8.mPostponedList; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = v0 + -1;
        v2 = 8;
        v3 = 1;
        if (v1 < 0) goto L_0140;
        v4 = v8.mPostponedList; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v1);
        v4 = result;
        v4 = (androidx.recyclerview.widget.AdapterHelper$UpdateOp) v0;
        v5 = v4.cmd; // int
        v6 = 2;
        if (v5 != v2) goto L_00f2;
        v2 = v4.positionStart; // int
        v5 = v4.itemCount; // int
        if (v2 >= v5) goto L_0056;
        v2 = v4.positionStart; // int
        v5 = v4.itemCount; // int
        goto L_005e;
        v2 = v4.itemCount; // int
        v5 = v4.positionStart; // int
        if (v9 < v2) goto L_00b6;
        if (v9 > v5) goto L_00b6;
        v7 = v4.positionStart; // int
        if (v2 != v7) goto L_0092;
        if (v10 != v3) goto L_007e;
        v6 = v4.itemCount; // int
        v6 += v3;
        v4.itemCount = v6; // int
        goto L_008c;
        if (v10 != v6) goto L_008c;
        v6 = v4.itemCount; // int
        v6 -= v3;
        v4.itemCount = v6; // int
        v9 = v9 + 1;
        goto L_00f0;
        if (v10 != v3) goto L_00a2;
        v6 = v4.positionStart; // int
        v6 += v3;
        v4.positionStart = v6; // int
        goto L_00b0;
        if (v10 != v6) goto L_00b0;
        v6 = v4.positionStart; // int
        v6 -= v3;
        v4.positionStart = v6; // int
        v9 = v9 + -1;
        goto L_00f0;
        v7 = v4.positionStart; // int
        if (v9 >= v7) goto L_00f0;
        if (v10 != v3) goto L_00d8;
        v6 = v4.positionStart; // int
        v6 += v3;
        v4.positionStart = v6; // int
        v6 = v4.itemCount; // int
        v6 += v3;
        v4.itemCount = v6; // int
        goto L_00f0;
        if (v10 != v6) goto L_00f0;
        v6 = v4.positionStart; // int
        v6 -= v3;
        v4.positionStart = v6; // int
        v6 = v4.itemCount; // int
        v6 -= v3;
        v4.itemCount = v6; // int
        goto L_0138;
        v2 = v4.positionStart; // int
        if (v2 > v9) goto L_011a;
        v2 = v4.cmd; // int
        if (v2 != v3) goto L_010a;
        v2 = v4.itemCount; // int
        v9 -= v2;
        goto L_0138;
        v2 = v4.cmd; // int
        if (v2 != v6) goto L_0138;
        v2 = v4.itemCount; // int
        v9 += v2;
        goto L_0138;
        if (v10 != v3) goto L_012a;
        v2 = v4.positionStart; // int
        v2 += v3;
        v4.positionStart = v2; // int
        goto L_0138;
        if (v10 != v6) goto L_0138;
        v2 = v4.positionStart; // int
        v2 -= v3;
        v4.positionStart = v2; // int
        v1 = v1 + -1;
        goto L_001c;
        v1 = v8.mPostponedList; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v1 -= v3;
        if (v1 < 0) goto L_01ae;
        v3 = v8.mPostponedList; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v1);
        v3 = result;
        v3 = (androidx.recyclerview.widget.AdapterHelper$UpdateOp) v0;
        v4 = v3.cmd; // int
        if (v4 != v2) goto L_0190;
        v4 = v3.itemCount; // int
        v5 = v3.positionStart; // int
        if (v4 == v5) goto L_017e;
        v4 = v3.itemCount; // int
        if (v4 >= 0) goto L_01a8;
        v4 = v8.mPostponedList; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v4, v1);
        androidx.recyclerview.widget.AdapterHelper.recycleUpdateOp(v8, v3);
        goto L_01a8;
        v4 = v3.itemCount; // int
        if (v4 > 0) goto L_01a8;
        v4 = v8.mPostponedList; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v4, v1);
        androidx.recyclerview.widget.AdapterHelper.recycleUpdateOp(v8, v3);
        v1 = v1 + -1;
        goto L_014e;
        return v9;
    }

     void method_28690() {
        v1 = this;
        v2 = v7;
        v0 = v1.mPendingUpdates; // java.util.ArrayList
        // static: java.util.Collections.addAll -> boolean
        result = java.util.Collections.addAll(v0, v2);
        return v1;
    }

    public void method_28693() {
        v5 = this;
        v6 = v11;
        v0 = v5.mPendingUpdates; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0094;
        v2 = v5.mPendingUpdates; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.recyclerview.widget.AdapterHelper$UpdateOp) v0;
        v3 = v2.cmd; // int
        switch (v3) { /* packed/sparse-switch */ }
        goto L_008e;
        v3 = v2.positionStart; // int
        if (v3 != v6) goto L_0044;
        v6 = v2.itemCount; // int
        goto L_008e;
        v3 = v2.positionStart; // int
        if (v3 >= v6) goto L_0050;
        v6 = v6 + -1;
        v3 = v2.itemCount; // int
        if (v3 > v6) goto L_008e;
        v6 = v6 + 1;
        goto L_008e;
        v3 = v2.positionStart; // int
        if (v3 > v6) goto L_008e;
        v3 = v2.positionStart; // int
        v4 = v2.itemCount; // int
        v3 += v4;
        if (v3 <= v6) goto L_0078;
        v4 = -1;
        return v4;
        v4 = v2.itemCount; // int
        v6 -= v4;
        goto L_008e;
        v3 = v2.positionStart; // int
        if (v3 > v6) goto L_008e;
        v3 = v2.itemCount; // int
        v6 += v3;
        v1 = v1 + 1;
        goto L_0016;
        return v6;
        v1 = v0;
        v0 = v0;
        v0 = v0;
        goto L_00a8;
        v0 = 2533274790658048L;
    }

     void method_28697() {
        v4 = this;
        v0 = v4.mPostponedList; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0036;
        v2 = v4.mCallback; // androidx.recyclerview.widget.AdapterHelper$Callback
        v3 = v4.mPostponedList; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v1);
        v3 = result;
        v3 = (androidx.recyclerview.widget.AdapterHelper$UpdateOp) v0;
        androidx.recyclerview.widget.AdapterHelper$Callback.onDispatchSecondPass(v2, v3);
        v1 = v1 + 1;
        goto L_0012;
        v1 = v4.mPostponedList; // java.util.ArrayList
        androidx.recyclerview.widget.AdapterHelper.recycleUpdateOpsAndClearList(v4, v1);
        v1 = 0;
        v4.mExistingUpdateTypes = v1; // int
        return;
    }

     void method_28698() {
        v7 = this;
        androidx.recyclerview.widget.AdapterHelper.consumePostponedUpdates(v7);
        v0 = v7.mPendingUpdates; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_00c8;
        v2 = v7.mPendingUpdates; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.recyclerview.widget.AdapterHelper$UpdateOp) v0;
        v3 = v2.cmd; // int
        switch (v3) { /* packed/sparse-switch */ }
        goto L_00b4;
        v3 = v7.mCallback; // androidx.recyclerview.widget.AdapterHelper$Callback
        androidx.recyclerview.widget.AdapterHelper$Callback.onDispatchSecondPass(v3, v2);
        v3 = v7.mCallback; // androidx.recyclerview.widget.AdapterHelper$Callback
        v4 = v2.positionStart; // int
        v5 = v2.itemCount; // int
        androidx.recyclerview.widget.AdapterHelper$Callback.offsetPositionsForMove(v3, v4, v5);
        goto L_00b4;
        v3 = v7.mCallback; // androidx.recyclerview.widget.AdapterHelper$Callback
        androidx.recyclerview.widget.AdapterHelper$Callback.onDispatchSecondPass(v3, v2);
        v3 = v7.mCallback; // androidx.recyclerview.widget.AdapterHelper$Callback
        v4 = v2.positionStart; // int
        v5 = v2.itemCount; // int
        v6 = v2.payload; // java.lang.Object
        androidx.recyclerview.widget.AdapterHelper$Callback.markViewHoldersUpdated(v3, v4, v5, v6);
        goto L_00b4;
        v3 = v7.mCallback; // androidx.recyclerview.widget.AdapterHelper$Callback
        androidx.recyclerview.widget.AdapterHelper$Callback.onDispatchSecondPass(v3, v2);
        v3 = v7.mCallback; // androidx.recyclerview.widget.AdapterHelper$Callback
        v4 = v2.positionStart; // int
        v5 = v2.itemCount; // int
        androidx.recyclerview.widget.AdapterHelper$Callback.offsetPositionsForRemovingInvisible(v3, v4, v5);
        goto L_00b4;
        v3 = v7.mCallback; // androidx.recyclerview.widget.AdapterHelper$Callback
        androidx.recyclerview.widget.AdapterHelper$Callback.onDispatchSecondPass(v3, v2);
        v3 = v7.mCallback; // androidx.recyclerview.widget.AdapterHelper$Callback
        v4 = v2.positionStart; // int
        v5 = v2.itemCount; // int
        androidx.recyclerview.widget.AdapterHelper$Callback.offsetPositionsForAdd(v3, v4, v5);
        v3 = v7.mOnItemProcessedCallback; // java.lang.Runnable
        if (v3 == null) goto L_00c2;
        java.lang.Runnable.run(v3);
        v1 = v1 + 1;
        goto L_0018;
        v1 = v7.mPendingUpdates; // java.util.ArrayList
        androidx.recyclerview.widget.AdapterHelper.recycleUpdateOpsAndClearList(v7, v1);
        v1 = 0;
        v7.mExistingUpdateTypes = v1; // int
        return;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        if (v0 != v0) goto L_00f0;
        // filled-new-array byte()
        v0 = v0;
    }

     void method_28700() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.mCallback; // androidx.recyclerview.widget.AdapterHelper$Callback
        androidx.recyclerview.widget.AdapterHelper$Callback.onDispatchFirstPass(v0, v4);
        v0 = v4.cmd; // int
        switch (v0) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalArgumentException();
        v1 = "only remove and update ops can be dispatched in first pass";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = v3.mCallback; // androidx.recyclerview.widget.AdapterHelper$Callback
        v1 = v4.itemCount; // int
        v2 = v4.payload; // java.lang.Object
        androidx.recyclerview.widget.AdapterHelper$Callback.markViewHoldersUpdated(v0, v5, v1, v2);
        goto L_0056;
        v0 = v3.mCallback; // androidx.recyclerview.widget.AdapterHelper$Callback
        v1 = v4.itemCount; // int
        androidx.recyclerview.widget.AdapterHelper$Callback.offsetPositionsForRemovingInvisible(v0, v5, v1);
        return;
        v2 = v0;
        v0 = 0L;
        v0 = v12;
    }

     void method_28701() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        // virtual: androidx.recyclerview.widget.AdapterHelper.findPositionOffset -> int
        result = androidx.recyclerview.widget.AdapterHelper.findPositionOffset(v1, v2, v0);
        v0 = result;
        return v0;
    }

     void method_28702() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = v5.mPostponedList; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = v7;
        if (v1 >= v0) goto L_00a4;
        v2 = v5.mPostponedList; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.recyclerview.widget.AdapterHelper$UpdateOp) v0;
        v3 = v2.cmd; // int
        v4 = 8;
        if (v3 != v4) goto L_0062;
        v3 = v2.positionStart; // int
        if (v3 != v6) goto L_0048;
        v6 = v2.itemCount; // int
        goto L_009e;
        v3 = v2.positionStart; // int
        if (v3 >= v6) goto L_0054;
        v6 = v6 + -1;
        v3 = v2.itemCount; // int
        if (v3 > v6) goto L_009e;
        v6 = v6 + 1;
        goto L_009e;
        v3 = v2.positionStart; // int
        if (v3 > v6) goto L_009e;
        v3 = v2.cmd; // int
        v4 = 2;
        if (v3 != v4) goto L_008e;
        v3 = v2.positionStart; // int
        v4 = v2.itemCount; // int
        v3 += v4;
        if (v6 >= v3) goto L_0086;
        v3 = -1;
        return v3;
        v3 = v2.itemCount; // int
        v6 -= v3;
        goto L_009e;
        v3 = v2.cmd; // int
        v4 = 1;
        if (v3 != v4) goto L_009e;
        v3 = v2.itemCount; // int
        v6 += v3;
        v1 = v1 + 1;
        goto L_001a;
        return v6;
    }

     void method_28703() {
        v1 = this;
        v2 = v7;
        v0 = v1.mExistingUpdateTypes; // int
        v0 &= v2;
        if (v0 == null) goto L_0016;
        v0 = 1;
        goto L_0018;
        v0 = 0;
        return v0;
    }

     void method_28704() {
        v1 = this;
        v0 = v1.mPendingUpdates; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        if (v0 <= 0) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

     void method_28705() {
        v1 = this;
        v0 = v1.mPostponedList; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_0028;
        v0 = v1.mPendingUpdates; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_0028;
        v0 = 1;
        goto L_002a;
        v0 = 0;
        return v0;
    }

    public void method_28706() {
        v2 = this;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        v0 = v2.mUpdateOpPool; // androidx.core.util.Pools$Pool
        // interface: androidx.core.util.Pools$Pool.acquire -> java.lang.Object
        result = androidx.core.util.Pools$Pool.acquire(v0);
        v0 = result;
        v0 = (androidx.recyclerview.widget.AdapterHelper$UpdateOp) v0;
        if (v0 != null) goto L_0036;
        v1 = new androidx.recyclerview.widget.AdapterHelper$UpdateOp();
        v1 = /* new androidx.recyclerview.widget.AdapterHelper$UpdateOp(v3, v4, v5, v6); */ androidx.recyclerview.widget.AdapterHelper$UpdateOp.<init>(v1, v3, v4, v5, v6);
        v0 = v1;
        goto L_0046;
        v0.cmd = v3; // int
        v0.positionStart = v4; // int
        v0.itemCount = v5; // int
        v0.payload = v6; // java.lang.Object
        return v0;
    }

     void method_28707() {
        v5 = this;
        v6 = v13;
        v7 = v14;
        v8 = v15;
        v0 = 0;
        v1 = 1;
        if (v7 >= v1) goto L_001a;
        return v0;
        v2 = v5.mPendingUpdates; // java.util.ArrayList
        v3 = 4;
        // virtual: androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp -> androidx.recyclerview.widget.AdapterHelper$UpdateOp
        result = androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp(v5, v3, v6, v7, v8);
        v4 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v4);
        v2 = v5.mExistingUpdateTypes; // int
        v2 |= v3;
        v5.mExistingUpdateTypes = v2; // int
        v2 = v5.mPendingUpdates; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        if (v2 != v1) goto L_004a;
        v0 = 1;
        return v0;
    }

     void method_28708() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        v0 = 0;
        v1 = 1;
        if (v6 >= v1) goto L_0016;
        return v0;
        v2 = v4.mPendingUpdates; // java.util.ArrayList
        v3 = 0;
        // virtual: androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp -> androidx.recyclerview.widget.AdapterHelper$UpdateOp
        result = androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp(v4, v1, v5, v6, v3);
        v3 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v3);
        v2 = v4.mExistingUpdateTypes; // int
        v2 |= v1;
        v4.mExistingUpdateTypes = v2; // int
        v2 = v4.mPendingUpdates; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        if (v2 != v1) goto L_0046;
        v0 = 1;
        return v0;
    }

     void method_28709() {
        v5 = this;
        v6 = v13;
        v7 = v14;
        v8 = v15;
        v0 = 0;
        if (v6 != v7) goto L_0018;
        return v0;
        v1 = 1;
        if (v8 != v1) goto L_0054;
        v2 = v5.mPendingUpdates; // java.util.ArrayList
        v3 = 0;
        v4 = 8;
        // virtual: androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp -> androidx.recyclerview.widget.AdapterHelper$UpdateOp
        result = androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp(v5, v4, v6, v7, v3);
        v3 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v3);
        v2 = v5.mExistingUpdateTypes; // int
        v2 |= v4;
        v5.mExistingUpdateTypes = v2; // int
        v2 = v5.mPendingUpdates; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        if (v2 != v1) goto L_0052;
        v0 = 1;
        return v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Moving more than 1 item is not supported yet";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

     void method_28710() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = 0;
        v1 = 1;
        if (v7 >= v1) goto L_0016;
        return v0;
        v2 = v5.mPendingUpdates; // java.util.ArrayList
        v3 = 0;
        v4 = 2;
        // virtual: androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp -> androidx.recyclerview.widget.AdapterHelper$UpdateOp
        result = androidx.recyclerview.widget.AdapterHelper.obtainUpdateOp(v5, v4, v6, v7, v3);
        v3 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v3);
        v2 = v5.mExistingUpdateTypes; // int
        v2 |= v4;
        v5.mExistingUpdateTypes = v2; // int
        v2 = v5.mPendingUpdates; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        if (v2 != v1) goto L_0048;
        v0 = 1;
        return v0;
    }

     void method_28712() {
        v4 = this;
        v0 = v4.mOpReorderer; // androidx.recyclerview.widget.OpReorderer
        v1 = v4.mPendingUpdates; // java.util.ArrayList
        androidx.recyclerview.widget.OpReorderer.reorderOps(v0, v1);
        v0 = v4.mPendingUpdates; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0074;
        v2 = v4.mPendingUpdates; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.recyclerview.widget.AdapterHelper$UpdateOp) v0;
        v3 = v2.cmd; // int
        switch (v3) { /* packed/sparse-switch */ }
        goto L_0060;
        androidx.recyclerview.widget.AdapterHelper.applyMove(v4, v2);
        goto L_0060;
        androidx.recyclerview.widget.AdapterHelper.applyUpdate(v4, v2);
        goto L_0060;
        androidx.recyclerview.widget.AdapterHelper.applyRemove(v4, v2);
        goto L_0060;
        androidx.recyclerview.widget.AdapterHelper.applyAdd(v4, v2);
        v3 = v4.mOnItemProcessedCallback; // java.lang.Runnable
        if (v3 == null) goto L_006e;
        java.lang.Runnable.run(v3);
        v1 = v1 + 1;
        goto L_0020;
        v1 = v4.mPendingUpdates; // java.util.ArrayList
        java.util.ArrayList.clear(v1);
        return;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        return v0;
        v0 = result;
        v0 = v0;
        v0 = v0;
    }

    public void method_28713() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDisableRecycler; // boolean
        if (v0 != null) goto L_0020;
        v0 = 0;
        v2.payload = v0; // java.lang.Object
        v0 = v1.mUpdateOpPool; // androidx.core.util.Pools$Pool
        // interface: androidx.core.util.Pools$Pool.release -> boolean
        result = androidx.core.util.Pools$Pool.release(v0, v2);
        return;
    }

     void method_28714() {
        v3 = this;
        v4 = v9;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v4);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_002e;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v4, v1);
        v2 = result;
        v2 = (androidx.recyclerview.widget.AdapterHelper$UpdateOp) v0;
        androidx.recyclerview.widget.AdapterHelper.recycleUpdateOp(v3, v2);
        v1 = v1 + 1;
        goto L_0012;
        java.util.List.clear(v4);
        return;
    }

     void method_28715() {
        v1 = this;
        v0 = v1.mPendingUpdates; // java.util.ArrayList
        androidx.recyclerview.widget.AdapterHelper.recycleUpdateOpsAndClearList(v1, v0);
        v0 = v1.mPostponedList; // java.util.ArrayList
        androidx.recyclerview.widget.AdapterHelper.recycleUpdateOpsAndClearList(v1, v0);
        v0 = 0;
        v1.mExistingUpdateTypes = v0; // int
        return;
    }

}
