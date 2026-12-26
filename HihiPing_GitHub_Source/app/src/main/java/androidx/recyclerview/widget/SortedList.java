package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/SortedList;
public class SortedList {

    // --- Static Fields ---
    private static final int CAPACITY_GROWTH;
    private static final int DELETION;
    private static final int INSERTION;
    public static final int INVALID_POSITION;
    private static final int LOOKUP;
    private static final int MIN_CAPACITY;

    // --- Instance Fields ---
    private androidx.recyclerview.widget.SortedList$BatchedCallback mBatchedCallback;
    private androidx.recyclerview.widget.SortedList$Callback mCallback;
     java.lang.Object[] mData;
    private int mNewDataStart;
    private java.lang.Object[] mOldData;
    private int mOldDataSize;
    private int mOldDataStart;
    private int mSize;
    private final java.lang.Class mTClass;

    public void SortedList(java.lang.Class p0, androidx.recyclerview.widget.SortedList$Callback p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 10;
        v1 = /* new androidx.recyclerview.widget.SortedList(v2, v3, v0); */ androidx.recyclerview.widget.SortedList.<init>(v1, v2, v3, v0);
        return;
    }

    public void SortedList(java.lang.Class p0, androidx.recyclerview.widget.SortedList$Callback p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v1.mTClass = v2; // java.lang.Class
        // static: java.lang.reflect.Array.newInstance -> java.lang.Object
        result = java.lang.reflect.Array.newInstance(v2, v4);
        v0 = result;
        v0 = (java.lang.Object[]) v0;
        v0 = (java.lang.Object[]) v0;
        v1.mData = v0; // java.lang.Object[]
        v1.mCallback = v3; // androidx.recyclerview.widget.SortedList$Callback
        v0 = 0;
        v1.mSize = v0; // int
        return;
    }

    private int add(java.lang.Object p0, boolean p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v2 = v6.mData; // java.lang.Object[]
        v4 = v6.mSize; // int
        v3 = 0;
        v5 = 1;
        v0 = v6;
        v1 = v7;
        result = androidx.recyclerview.widget.SortedList.findIndexOf(v0, v1, v2, v3, v4, v5); // int
        v0 = result;
        v1 = 1;
        v2 = -1;
        if (v0 != v2) goto L_0030;
        v0 = 0;
        goto L_0086;
        v2 = v6.mSize; // int
        if (v0 >= v2) goto L_0086;
        v2 = v6.mData; // java.lang.Object[]
        v2 = v0[v2];
        v3 = v6.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        // virtual: androidx.recyclerview.widget.SortedList$Callback.areItemsTheSame -> boolean
        result = androidx.recyclerview.widget.SortedList$Callback.areItemsTheSame(v3, v2, v7);
        v3 = result;
        if (v3 == null) goto L_0086;
        v3 = v6.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        // virtual: androidx.recyclerview.widget.SortedList$Callback.areContentsTheSame -> boolean
        result = androidx.recyclerview.widget.SortedList$Callback.areContentsTheSame(v3, v2, v7);
        v3 = result;
        if (v3 == null) goto L_006a;
        v1 = v6.mData; // java.lang.Object[]
        v0[v1] = v7;
        return v0;
        v3 = v6.mData; // java.lang.Object[]
        v0[v3] = v7;
        v3 = v6.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        // virtual: androidx.recyclerview.widget.SortedList$Callback.getChangePayload -> java.lang.Object
        result = androidx.recyclerview.widget.SortedList$Callback.getChangePayload(v3, v2, v7);
        v4 = result;
        androidx.recyclerview.widget.SortedList$Callback.onChanged(v3, v0, v1, v4);
        return v0;
        androidx.recyclerview.widget.SortedList.addToData(v6, v0, v7);
        if (v8 == null) goto L_009a;
        v2 = v6.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        androidx.recyclerview.widget.SortedList$Callback.onInserted(v2, v0, v1);
        return v0;
    }

    private void addAllInternal(java.lang.Object[] p0) {
        v3 = this;
        v4 = p0;
        v0 = v4.length;
        v1 = 1;
        if (v0 >= v1) goto L_0012;
        return;
        // direct: androidx.recyclerview.widget.SortedList.sortAndDedup -> int
        result = androidx.recyclerview.widget.SortedList.sortAndDedup(v3, v4);
        v0 = result;
        v1 = v3.mSize; // int
        if (v1 != null) goto L_0038;
        v3.mData = v4; // java.lang.Object[]
        v3.mSize = v0; // int
        v1 = v3.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        v2 = 0;
        androidx.recyclerview.widget.SortedList$Callback.onInserted(v1, v2, v0);
        goto L_003e;
        androidx.recyclerview.widget.SortedList.merge(v3, v4, v0);
        return;
    }

    private void addToData(int p0, java.lang.Object p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v0 = v4.mSize; // int
        if (v5 > v0) goto L_0084;
        v1 = v4.mData; // java.lang.Object[]
        v2 = v1.length;
        if (v0 != v2) goto L_0062;
        v0 = v4.mTClass; // java.lang.Class
        v1 = v1.length;
        v1 = v1 + 10;
        // static: java.lang.reflect.Array.newInstance -> java.lang.Object
        result = java.lang.reflect.Array.newInstance(v0, v1);
        v0 = result;
        v0 = (java.lang.Object[]) v0;
        v0 = (java.lang.Object[]) v0;
        v1 = v4.mData; // java.lang.Object[]
        v2 = 0;
        java.lang.System.arraycopy(v1, v2, v0, v2, v5);
        v0[v0] = v6;
        v1 = v4.mData; // java.lang.Object[]
        v2 = v5 + 1;
        v3 = v4.mSize; // int
        v3 -= v5;
        java.lang.System.arraycopy(v1, v5, v0, v2, v3);
        v4.mData = v0; // java.lang.Object[]
        goto L_0076;
        v2 = v5 + 1;
        v0 -= v5;
        java.lang.System.arraycopy(v1, v5, v1, v2, v0);
        v0 = v4.mData; // java.lang.Object[]
        v0[v0] = v6;
        v0 = v4.mSize; // int
        v0 = v0 + 1;
        v4.mSize = v0; // int
        return;
        v0 = new java.lang.IndexOutOfBoundsException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "cannot add item to ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v5);
        v2 = " because size is ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v4.mSize; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IndexOutOfBoundsException(v1); */ java.lang.IndexOutOfBoundsException.<init>(v0, v1);
        throw v0;
    }

    private java.lang.Object[] copyArray(java.lang.Object[] p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mTClass; // java.lang.Class
        v1 = v4.length;
        // static: java.lang.reflect.Array.newInstance -> java.lang.Object
        result = java.lang.reflect.Array.newInstance(v0, v1);
        v0 = result;
        v0 = (java.lang.Object[]) v0;
        v0 = (java.lang.Object[]) v0;
        v1 = v4.length;
        v2 = 0;
        java.lang.System.arraycopy(v4, v2, v0, v2, v1);
        return v0;
    }

    private int findIndexOf(java.lang.Object p0, java.lang.Object[] p1, int p2, int p3, int p4) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v11 = p4;
        v0 = -1;
        v1 = 1;
        if (v9 >= v10) goto L_0076;
        v2 = v9 + v10;
        v2 = v2 / 2;
        v3 = v0[v8];
        v4 = v6.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        // virtual: androidx.recyclerview.widget.SortedList$Callback.compare -> int
        result = androidx.recyclerview.widget.SortedList$Callback.compare(v4, v3, v7);
        v4 = result;
        if (v4 >= 0) goto L_0042;
        v9 = v2 + 1;
        goto L_0074;
        if (v4 != null) goto L_0072;
        v5 = v6.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        // virtual: androidx.recyclerview.widget.SortedList$Callback.areItemsTheSame -> boolean
        result = androidx.recyclerview.widget.SortedList$Callback.areItemsTheSame(v5, v3, v7);
        v5 = result;
        if (v5 == null) goto L_0058;
        return v2;
        // direct: androidx.recyclerview.widget.SortedList.linearEqualitySearch -> int
        result = androidx.recyclerview.widget.SortedList.linearEqualitySearch(v6, v7, v2, v9, v10);
        v5 = result;
        if (v11 != v1) goto L_0070;
        if (v5 != v0) goto L_006c;
        v0 = v2;
        goto L_006e;
        v0 = v5;
        return v0;
        return v5;
        v10 = v2;
        goto L_0018;
        if (v11 != v1) goto L_007c;
        v0 = v9;
        return v0;
    }

    private int findSameItem(java.lang.Object p0, java.lang.Object[] p1, int p2, int p3) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v0 = v6;
        if (v0 >= v7) goto L_0036;
        v1 = v3.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        v2 = v0[v5];
        // virtual: androidx.recyclerview.widget.SortedList$Callback.areItemsTheSame -> boolean
        result = androidx.recyclerview.widget.SortedList$Callback.areItemsTheSame(v1, v2, v4);
        v1 = result;
        if (v1 == null) goto L_0030;
        return v0;
        v0 = v0 + 1;
        goto L_0016;
        v0 = -1;
        return v0;
    }

    private int linearEqualitySearch(java.lang.Object p0, int p1, int p2, int p3) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v8 = p3;
        v0 = v6 + -1;
        if (v0 < v7) goto L_004e;
        v1 = v4.mData; // java.lang.Object[]
        v1 = v0[v1];
        v2 = v4.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        // virtual: androidx.recyclerview.widget.SortedList$Callback.compare -> int
        result = androidx.recyclerview.widget.SortedList$Callback.compare(v2, v1, v5);
        v2 = result;
        if (v2 == null) goto L_0036;
        goto L_004e;
        v3 = v4.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        // virtual: androidx.recyclerview.widget.SortedList$Callback.areItemsTheSame -> boolean
        result = androidx.recyclerview.widget.SortedList$Callback.areItemsTheSame(v3, v1, v5);
        v3 = result;
        if (v3 == null) goto L_0048;
        return v0;
        v0 = v0 + -1;
        goto L_0018;
        v0 = v6 + 1;
        if (v0 >= v8) goto L_0088;
        v1 = v4.mData; // java.lang.Object[]
        v1 = v0[v1];
        v2 = v4.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        // virtual: androidx.recyclerview.widget.SortedList$Callback.compare -> int
        result = androidx.recyclerview.widget.SortedList$Callback.compare(v2, v1, v5);
        v2 = result;
        if (v2 == null) goto L_0070;
        goto L_0088;
        v3 = v4.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        // virtual: androidx.recyclerview.widget.SortedList$Callback.areItemsTheSame -> boolean
        result = androidx.recyclerview.widget.SortedList$Callback.areItemsTheSame(v3, v1, v5);
        v3 = result;
        if (v3 == null) goto L_0082;
        return v0;
        v0 = v0 + 1;
        goto L_0052;
        v0 = -1;
        return v0;
    }

    private void merge(java.lang.Object[] p0, int p1) {
        v10 = this;
        v11 = p0;
        v12 = p1;
        v0 = v10.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        v0 = (v0 instanceof androidx.recyclerview.widget.SortedList$BatchedCallback) ? 1 : 0;
        v1 = 1;
        v0 ^= v1;
        if (v0 == null) goto L_0022;
        androidx.recyclerview.widget.SortedList.beginBatchedUpdates(v10);
        v2 = v10.mData; // java.lang.Object[]
        v10.mOldData = v2; // java.lang.Object[]
        v2 = 0;
        v10.mOldDataStart = v2; // int
        v3 = v10.mSize; // int
        v10.mOldDataSize = v3; // int
        v3 += v12;
        v3 = v3 + 10;
        v4 = v10.mTClass; // java.lang.Class
        // static: java.lang.reflect.Array.newInstance -> java.lang.Object
        result = java.lang.reflect.Array.newInstance(v4, v3);
        v4 = result;
        v4 = (java.lang.Object[]) v0;
        v4 = (java.lang.Object[]) v0;
        v10.mData = v4; // java.lang.Object[]
        v10.mNewDataStart = v2; // int
        v2 = 0;
        v4 = v10.mOldDataStart; // int
        v5 = v10.mOldDataSize; // int
        if (v4 < v5) goto L_006c;
        if (v2 >= v12) goto L_00c8;
        if (v4 != v5) goto L_00a4;
        v1 = v12 - v2;
        v4 = v10.mData; // java.lang.Object[]
        v5 = v10.mNewDataStart; // int
        java.lang.System.arraycopy(v11, v2, v4, v5, v1);
        v4 = v10.mNewDataStart; // int
        v4 += v1;
        v10.mNewDataStart = v4; // int
        v5 = v10.mSize; // int
        v5 += v1;
        v10.mSize = v5; // int
        v5 = v10.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        v4 -= v1;
        androidx.recyclerview.widget.SortedList$Callback.onInserted(v5, v4, v1);
        goto L_00c8;
        if (v2 != v12) goto L_00da;
        v5 -= v4;
        v1 = v10.mOldData; // java.lang.Object[]
        v6 = v10.mData; // java.lang.Object[]
        v7 = v10.mNewDataStart; // int
        java.lang.System.arraycopy(v1, v4, v6, v7, v5);
        v1 = v10.mNewDataStart; // int
        v1 += v5;
        v10.mNewDataStart = v1; // int
        v1 = 0;
        v10.mOldData = v1; // java.lang.Object[]
        if (v0 == null) goto L_00d8;
        androidx.recyclerview.widget.SortedList.endBatchedUpdates(v10);
        return;
        v5 = v10.mOldData; // java.lang.Object[]
        v4 = v0[v5];
        v5 = v0[v11];
        v6 = v10.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        // virtual: androidx.recyclerview.widget.SortedList$Callback.compare -> int
        result = androidx.recyclerview.widget.SortedList$Callback.compare(v6, v4, v5);
        v6 = result;
        if (v6 <= 0) goto L_0126;
        v7 = v10.mData; // java.lang.Object[]
        v8 = v10.mNewDataStart; // int
        v9 = v8 + 1;
        v10.mNewDataStart = v9; // int
        v0[v7] = v5;
        v7 = v10.mSize; // int
        v7 += v1;
        v10.mSize = v7; // int
        v2 = v2 + 1;
        v7 = v10.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        v9 -= v1;
        androidx.recyclerview.widget.SortedList$Callback.onInserted(v7, v9, v1);
        goto L_01a4;
        if (v6 != null) goto L_0186;
        v7 = v10.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        // virtual: androidx.recyclerview.widget.SortedList$Callback.areItemsTheSame -> boolean
        result = androidx.recyclerview.widget.SortedList$Callback.areItemsTheSame(v7, v4, v5);
        v7 = result;
        if (v7 == null) goto L_0186;
        v7 = v10.mData; // java.lang.Object[]
        v8 = v10.mNewDataStart; // int
        v9 = v8 + 1;
        v10.mNewDataStart = v9; // int
        v0[v7] = v5;
        v2 = v2 + 1;
        v7 = v10.mOldDataStart; // int
        v7 += v1;
        v10.mOldDataStart = v7; // int
        v7 = v10.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        // virtual: androidx.recyclerview.widget.SortedList$Callback.areContentsTheSame -> boolean
        result = androidx.recyclerview.widget.SortedList$Callback.areContentsTheSame(v7, v4, v5);
        v7 = result;
        if (v7 != null) goto L_01a4;
        v7 = v10.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        v8 = v10.mNewDataStart; // int
        v8 -= v1;
        // virtual: androidx.recyclerview.widget.SortedList$Callback.getChangePayload -> java.lang.Object
        result = androidx.recyclerview.widget.SortedList$Callback.getChangePayload(v7, v4, v5);
        v9 = result;
        androidx.recyclerview.widget.SortedList$Callback.onChanged(v7, v8, v1, v9);
        goto L_01a4;
        v7 = v10.mData; // java.lang.Object[]
        v8 = v10.mNewDataStart; // int
        v9 = v8 + 1;
        v10.mNewDataStart = v9; // int
        v0[v7] = v4;
        v7 = v10.mOldDataStart; // int
        v7 += v1;
        v10.mOldDataStart = v7; // int
        goto L_005c;
    }

    private boolean remove(java.lang.Object p0, boolean p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v2 = v6.mData; // java.lang.Object[]
        v4 = v6.mSize; // int
        v3 = 0;
        v5 = 2;
        v0 = v6;
        v1 = v7;
        result = androidx.recyclerview.widget.SortedList.findIndexOf(v0, v1, v2, v3, v4, v5); // int
        v0 = result;
        v1 = -1;
        if (v0 != v1) goto L_002e;
        v1 = 0;
        return v1;
        androidx.recyclerview.widget.SortedList.removeItemAtIndex(v6, v0, v8);
        v1 = 1;
        return v1;
    }

    private void removeItemAtIndex(int p0, boolean p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v0 = v4.mData; // java.lang.Object[]
        v1 = v5 + 1;
        v2 = v4.mSize; // int
        v2 -= v5;
        v3 = 1;
        v2 -= v3;
        java.lang.System.arraycopy(v0, v1, v0, v5, v2);
        v0 = v4.mSize; // int
        v0 -= v3;
        v4.mSize = v0; // int
        v1 = v4.mData; // java.lang.Object[]
        v2 = 0;
        v0[v1] = v2;
        if (v6 == null) goto L_0046;
        v0 = v4.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        androidx.recyclerview.widget.SortedList$Callback.onRemoved(v0, v5, v3);
        return;
    }

    private void replaceAllInsert(java.lang.Object p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mData; // java.lang.Object[]
        v1 = v3.mNewDataStart; // int
        v0[v0] = v4;
        v0 = 1;
        v1 += v0;
        v3.mNewDataStart = v1; // int
        v2 = v3.mSize; // int
        v2 += v0;
        v3.mSize = v2; // int
        v2 = v3.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        v1 -= v0;
        androidx.recyclerview.widget.SortedList$Callback.onInserted(v2, v1, v0);
        return;
    }

    private void replaceAllInternal(java.lang.Object[] p0) {
        v9 = this;
        v10 = p0;
        v0 = v9.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        v0 = (v0 instanceof androidx.recyclerview.widget.SortedList$BatchedCallback) ? 1 : 0;
        v1 = 1;
        v0 ^= v1;
        if (v0 == null) goto L_001e;
        androidx.recyclerview.widget.SortedList.beginBatchedUpdates(v9);
        v2 = 0;
        v9.mOldDataStart = v2; // int
        v3 = v9.mSize; // int
        v9.mOldDataSize = v3; // int
        v3 = v9.mData; // java.lang.Object[]
        v9.mOldData = v3; // java.lang.Object[]
        v9.mNewDataStart = v2; // int
        // direct: androidx.recyclerview.widget.SortedList.sortAndDedup -> int
        result = androidx.recyclerview.widget.SortedList.sortAndDedup(v9, v10);
        v2 = result;
        v3 = v9.mTClass; // java.lang.Class
        // static: java.lang.reflect.Array.newInstance -> java.lang.Object
        result = java.lang.reflect.Array.newInstance(v3, v2);
        v3 = result;
        v3 = (java.lang.Object[]) v0;
        v3 = (java.lang.Object[]) v0;
        v9.mData = v3; // java.lang.Object[]
        v3 = v9.mNewDataStart; // int
        if (v3 < v2) goto L_006c;
        v4 = v9.mOldDataStart; // int
        v5 = v9.mOldDataSize; // int
        if (v4 >= v5) goto L_00c6;
        v4 = v9.mOldDataStart; // int
        v5 = v9.mOldDataSize; // int
        if (v4 < v5) goto L_00aa;
        v1 = v9.mNewDataStart; // int
        v3 = v2 - v3;
        v4 = v9.mData; // java.lang.Object[]
        java.lang.System.arraycopy(v10, v1, v4, v1, v3);
        v4 = v9.mNewDataStart; // int
        v4 += v3;
        v9.mNewDataStart = v4; // int
        v4 = v9.mSize; // int
        v4 += v3;
        v9.mSize = v4; // int
        v4 = v9.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        androidx.recyclerview.widget.SortedList$Callback.onInserted(v4, v1, v3);
        goto L_00c6;
        if (v3 < v2) goto L_00d8;
        v5 -= v4;
        v1 = v9.mSize; // int
        v1 -= v5;
        v9.mSize = v1; // int
        v1 = v9.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        androidx.recyclerview.widget.SortedList$Callback.onRemoved(v1, v3, v5);
        v1 = 0;
        v9.mOldData = v1; // java.lang.Object[]
        if (v0 == null) goto L_00d6;
        androidx.recyclerview.widget.SortedList.endBatchedUpdates(v9);
        return;
        v5 = v9.mOldData; // java.lang.Object[]
        v4 = v0[v5];
        v3 = v0[v10];
        v5 = v9.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        // virtual: androidx.recyclerview.widget.SortedList$Callback.compare -> int
        result = androidx.recyclerview.widget.SortedList$Callback.compare(v5, v4, v3);
        v5 = result;
        if (v5 >= 0) goto L_00fc;
        androidx.recyclerview.widget.SortedList.replaceAllRemove(v9);
        goto L_016a;
        if (v5 <= 0) goto L_0108;
        androidx.recyclerview.widget.SortedList.replaceAllInsert(v9, v3);
        goto L_016a;
        v6 = v9.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        // virtual: androidx.recyclerview.widget.SortedList$Callback.areItemsTheSame -> boolean
        result = androidx.recyclerview.widget.SortedList$Callback.areItemsTheSame(v6, v4, v3);
        v6 = result;
        if (v6 != null) goto L_0126;
        androidx.recyclerview.widget.SortedList.replaceAllRemove(v9);
        androidx.recyclerview.widget.SortedList.replaceAllInsert(v9, v3);
        goto L_016a;
        v6 = v9.mData; // java.lang.Object[]
        v7 = v9.mNewDataStart; // int
        v0[v6] = v3;
        v6 = v9.mOldDataStart; // int
        v6 += v1;
        v9.mOldDataStart = v6; // int
        v7 += v1;
        v9.mNewDataStart = v7; // int
        v6 = v9.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        // virtual: androidx.recyclerview.widget.SortedList$Callback.areContentsTheSame -> boolean
        result = androidx.recyclerview.widget.SortedList$Callback.areContentsTheSame(v6, v4, v3);
        v6 = result;
        if (v6 != null) goto L_016a;
        v6 = v9.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        v7 = v9.mNewDataStart; // int
        v7 -= v1;
        // virtual: androidx.recyclerview.widget.SortedList$Callback.getChangePayload -> java.lang.Object
        result = androidx.recyclerview.widget.SortedList$Callback.getChangePayload(v6, v4, v3);
        v8 = result;
        androidx.recyclerview.widget.SortedList$Callback.onChanged(v6, v7, v1, v8);
        goto L_0058;
    }

    private void replaceAllRemove() {
        v3 = this;
        v0 = v3.mSize; // int
        v1 = 1;
        v0 -= v1;
        v3.mSize = v0; // int
        v0 = v3.mOldDataStart; // int
        v0 += v1;
        v3.mOldDataStart = v0; // int
        v0 = v3.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        v2 = v3.mNewDataStart; // int
        androidx.recyclerview.widget.SortedList$Callback.onRemoved(v0, v2, v1);
        return;
    }

    private int sortAndDedup(java.lang.Object[] p0) {
        v7 = this;
        v8 = p0;
        v0 = v8.length;
        if (v0 != null) goto L_0012;
        v0 = 0;
        return v0;
        v0 = v7.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        java.util.Arrays.sort(v8, v0);
        v0 = 0;
        v1 = 1;
        v2 = 1;
        v3 = v8.length;
        if (v2 >= v3) goto L_0078;
        v3 = v0[v8];
        v4 = v7.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        v5 = v0[v8];
        // virtual: androidx.recyclerview.widget.SortedList$Callback.compare -> int
        result = androidx.recyclerview.widget.SortedList$Callback.compare(v4, v5, v3);
        v4 = result;
        if (v4 != null) goto L_0062;
        // direct: androidx.recyclerview.widget.SortedList.findSameItem -> int
        result = androidx.recyclerview.widget.SortedList.findSameItem(v7, v3, v8, v0, v1);
        v5 = result;
        v6 = -1;
        if (v5 == v6) goto L_0054;
        v0[v8] = v3;
        goto L_0060;
        if (v1 == v2) goto L_005c;
        v0[v8] = v3;
        v1 = v1 + 1;
        goto L_0072;
        if (v1 == v2) goto L_006a;
        v0[v8] = v3;
        v5 = v1 + 1;
        v0 = v1;
        v1 = v5;
        v2 = v2 + 1;
        goto L_0022;
        return v1;
    }

    private void throwIfInMutationOperation() {
        v2 = this;
        v0 = v2.mOldData; // java.lang.Object[]
        if (v0 != null) goto L_000e;
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "Data cannot be mutated in the middle of a batch update operation such as addAll or replaceAll.";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_32180() {
        v1 = this;
        v2 = v7;
        androidx.recyclerview.widget.SortedList.throwIfInMutationOperation(v1);
        v0 = 1;
        // direct: androidx.recyclerview.widget.SortedList.add -> int
        result = androidx.recyclerview.widget.SortedList.add(v1, v2, v0);
        v0 = result;
        return v0;
    }

    public void method_32182() {
        v3 = this;
        v4 = v9;
        v0 = v3.mTClass; // java.lang.Class
        // interface: java.util.Collection.size -> int
        result = java.util.Collection.size(v4);
        v1 = result;
        // static: java.lang.reflect.Array.newInstance -> java.lang.Object
        result = java.lang.reflect.Array.newInstance(v0, v1);
        v0 = result;
        v0 = (java.lang.Object[]) v0;
        v0 = (java.lang.Object[]) v0;
        // interface: java.util.Collection.toArray -> java.lang.Object[]
        result = java.util.Collection.toArray(v4, v0);
        v1 = result;
        v2 = 1;
        androidx.recyclerview.widget.SortedList.addAll(v3, v1, v2);
        return;
    }

    public void method_32183() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        androidx.recyclerview.widget.SortedList.addAll(v1, v2, v0);
        return;
    }

    public void method_32184() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        androidx.recyclerview.widget.SortedList.throwIfInMutationOperation(v1);
        v0 = v2.length;
        if (v0 != null) goto L_001a;
        return;
        if (v3 == null) goto L_0026;
        androidx.recyclerview.widget.SortedList.addAllInternal(v1, v2);
        goto L_0034;
        // direct: androidx.recyclerview.widget.SortedList.copyArray -> java.lang.Object[]
        result = androidx.recyclerview.widget.SortedList.copyArray(v1, v2);
        v0 = result;
        androidx.recyclerview.widget.SortedList.addAllInternal(v1, v0);
        return;
    }

    public void method_32187() {
        v2 = this;
        androidx.recyclerview.widget.SortedList.throwIfInMutationOperation(v2);
        v0 = v2.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        v1 = (v0 instanceof androidx.recyclerview.widget.SortedList$BatchedCallback) ? 1 : 0;
        if (v1 == null) goto L_0018;
        return;
        v1 = v2.mBatchedCallback; // androidx.recyclerview.widget.SortedList$BatchedCallback
        if (v1 != null) goto L_002e;
        v1 = new androidx.recyclerview.widget.SortedList$BatchedCallback();
        v1 = /* new androidx.recyclerview.widget.SortedList$BatchedCallback(v0); */ androidx.recyclerview.widget.SortedList$BatchedCallback.<init>(v1, v0);
        v2.mBatchedCallback = v1; // androidx.recyclerview.widget.SortedList$BatchedCallback
        v0 = v2.mBatchedCallback; // androidx.recyclerview.widget.SortedList$BatchedCallback
        v2.mCallback = v0; // androidx.recyclerview.widget.SortedList$Callback
        return;
    }

    public void method_32188() {
        v4 = this;
        androidx.recyclerview.widget.SortedList.throwIfInMutationOperation(v4);
        v0 = v4.mSize; // int
        if (v0 != null) goto L_0014;
        return;
        v0 = v4.mSize; // int
        v1 = v4.mData; // java.lang.Object[]
        v2 = 0;
        v3 = 0;
        java.util.Arrays.fill(v1, v3, v0, v2);
        v4.mSize = v3; // int
        v1 = v4.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        androidx.recyclerview.widget.SortedList$Callback.onRemoved(v1, v3, v0);
        return;
    }

    public void method_32190() {
        v2 = this;
        androidx.recyclerview.widget.SortedList.throwIfInMutationOperation(v2);
        v0 = v2.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        v1 = (v0 instanceof androidx.recyclerview.widget.SortedList$BatchedCallback) ? 1 : 0;
        if (v1 == null) goto L_0020;
        v0 = (androidx.recyclerview.widget.SortedList$BatchedCallback) v0;
        androidx.recyclerview.widget.SortedList$BatchedCallback.dispatchLastEvent(v0);
        v0 = v2.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        v1 = v2.mBatchedCallback; // androidx.recyclerview.widget.SortedList$BatchedCallback
        if (v0 != v1) goto L_0034;
        v0 = v1.mWrappedCallback; // androidx.recyclerview.widget.SortedList$Callback
        v2.mCallback = v0; // androidx.recyclerview.widget.SortedList$Callback
        return;
    }

    public void method_32193() {
        v3 = this;
        v4 = v9;
        v0 = v3.mSize; // int
        if (v4 >= v0) goto L_003e;
        if (v4 < 0) goto L_003e;
        v0 = v3.mOldData; // java.lang.Object[]
        if (v0 == null) goto L_0034;
        v1 = v3.mNewDataStart; // int
        if (v4 < v1) goto L_0034;
        v1 = v4 - v1;
        v2 = v3.mOldDataStart; // int
        v1 += v2;
        v0 = v0[v0];
        return v0;
        v0 = v3.mData; // java.lang.Object[]
        v0 = v0[v0];
        return v0;
        v0 = new java.lang.IndexOutOfBoundsException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Asked to get item at ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v2 = " but size is ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v3.mSize; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IndexOutOfBoundsException(v1); */ java.lang.IndexOutOfBoundsException.<init>(v0, v1);
        throw v0;
    }

    public void method_32194() {
        v8 = this;
        v9 = v14;
        v0 = v8.mOldData; // java.lang.Object[]
        if (v0 == null) goto L_0060;
        v3 = v8.mData; // java.lang.Object[]
        v4 = 0;
        v5 = v8.mNewDataStart; // int
        v6 = 4;
        v1 = v8;
        v2 = v9;
        result = androidx.recyclerview.widget.SortedList.findIndexOf(v1, v2, v3, v4, v5, v6); // int
        v0 = result;
        v1 = -1;
        if (v0 == v1) goto L_0030;
        return v0;
        v4 = v8.mOldData; // java.lang.Object[]
        v5 = v8.mOldDataStart; // int
        v6 = v8.mOldDataSize; // int
        v7 = 4;
        v2 = v8;
        v3 = v9;
        result = androidx.recyclerview.widget.SortedList.findIndexOf(v2, v3, v4, v5, v6, v7); // int
        v0 = result;
        if (v0 == v1) goto L_005e;
        v1 = v8.mOldDataStart; // int
        v1 = v0 - v1;
        v2 = v8.mNewDataStart; // int
        v1 += v2;
        return v1;
        return v1;
        v4 = v8.mData; // java.lang.Object[]
        v5 = 0;
        v6 = v8.mSize; // int
        v7 = 4;
        v2 = v8;
        v3 = v9;
        result = androidx.recyclerview.widget.SortedList.findIndexOf(v2, v3, v4, v5, v6, v7); // int
        v0 = result;
        return v0;
    }

    public void method_32197() {
        v3 = this;
        v4 = v9;
        androidx.recyclerview.widget.SortedList.throwIfInMutationOperation(v3);
        // virtual: androidx.recyclerview.widget.SortedList.get -> java.lang.Object
        result = androidx.recyclerview.widget.SortedList.get(v3, v4);
        v0 = result;
        v1 = 0;
        androidx.recyclerview.widget.SortedList.removeItemAtIndex(v3, v4, v1);
        // direct: androidx.recyclerview.widget.SortedList.add -> int
        result = androidx.recyclerview.widget.SortedList.add(v3, v0, v1);
        v1 = result;
        if (v4 == v1) goto L_0034;
        v2 = v3.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        androidx.recyclerview.widget.SortedList$Callback.onMoved(v2, v4, v1);
        return;
    }

    public void method_32198() {
        v1 = this;
        v2 = v7;
        androidx.recyclerview.widget.SortedList.throwIfInMutationOperation(v1);
        v0 = 1;
        // direct: androidx.recyclerview.widget.SortedList.remove -> boolean
        result = androidx.recyclerview.widget.SortedList.remove(v1, v2, v0);
        v0 = result;
        return v0;
    }

    public void method_32200() {
        v2 = this;
        v3 = v8;
        androidx.recyclerview.widget.SortedList.throwIfInMutationOperation(v2);
        // virtual: androidx.recyclerview.widget.SortedList.get -> java.lang.Object
        result = androidx.recyclerview.widget.SortedList.get(v2, v3);
        v0 = result;
        v1 = 1;
        androidx.recyclerview.widget.SortedList.removeItemAtIndex(v2, v3, v1);
        return v0;
    }

    public void method_32202() {
        v3 = this;
        v4 = v9;
        v0 = v3.mTClass; // java.lang.Class
        // interface: java.util.Collection.size -> int
        result = java.util.Collection.size(v4);
        v1 = result;
        // static: java.lang.reflect.Array.newInstance -> java.lang.Object
        result = java.lang.reflect.Array.newInstance(v0, v1);
        v0 = result;
        v0 = (java.lang.Object[]) v0;
        v0 = (java.lang.Object[]) v0;
        // interface: java.util.Collection.toArray -> java.lang.Object[]
        result = java.util.Collection.toArray(v4, v0);
        v1 = result;
        v2 = 1;
        androidx.recyclerview.widget.SortedList.replaceAll(v3, v1, v2);
        return;
    }

    public void method_32203() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        androidx.recyclerview.widget.SortedList.replaceAll(v1, v2, v0);
        return;
    }

    public void method_32204() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        androidx.recyclerview.widget.SortedList.throwIfInMutationOperation(v1);
        if (v3 == null) goto L_001e;
        androidx.recyclerview.widget.SortedList.replaceAllInternal(v1, v2);
        goto L_002c;
        // direct: androidx.recyclerview.widget.SortedList.copyArray -> java.lang.Object[]
        result = androidx.recyclerview.widget.SortedList.copyArray(v1, v2);
        v0 = result;
        androidx.recyclerview.widget.SortedList.replaceAllInternal(v1, v0);
        return;
    }

    public void method_32208() {
        v1 = this;
        v0 = v1.mSize; // int
        return v0;
    }

    public void method_32211() {
        v6 = this;
        v7 = v13;
        v8 = v14;
        androidx.recyclerview.widget.SortedList.throwIfInMutationOperation(v6);
        // virtual: androidx.recyclerview.widget.SortedList.get -> java.lang.Object
        result = androidx.recyclerview.widget.SortedList.get(v6, v7);
        v0 = result;
        v1 = 0;
        v2 = 1;
        if (v0 == v8) goto L_0038;
        v3 = v6.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        // virtual: androidx.recyclerview.widget.SortedList$Callback.areContentsTheSame -> boolean
        result = androidx.recyclerview.widget.SortedList$Callback.areContentsTheSame(v3, v0, v8);
        v3 = result;
        if (v3 != null) goto L_0034;
        goto L_0038;
        v3 = 0;
        goto L_003a;
        v3 = 1;
        if (v0 == v8) goto L_006e;
        v4 = v6.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        // virtual: androidx.recyclerview.widget.SortedList$Callback.compare -> int
        result = androidx.recyclerview.widget.SortedList$Callback.compare(v4, v0, v8);
        v4 = result;
        if (v4 != null) goto L_006e;
        v1 = v6.mData; // java.lang.Object[]
        v0[v1] = v8;
        if (v3 == null) goto L_006c;
        v1 = v6.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        // virtual: androidx.recyclerview.widget.SortedList$Callback.getChangePayload -> java.lang.Object
        result = androidx.recyclerview.widget.SortedList$Callback.getChangePayload(v1, v0, v8);
        v5 = result;
        androidx.recyclerview.widget.SortedList$Callback.onChanged(v1, v7, v2, v5);
        return;
        if (v3 == null) goto L_0084;
        v4 = v6.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        // virtual: androidx.recyclerview.widget.SortedList$Callback.getChangePayload -> java.lang.Object
        result = androidx.recyclerview.widget.SortedList$Callback.getChangePayload(v4, v0, v8);
        v5 = result;
        androidx.recyclerview.widget.SortedList$Callback.onChanged(v4, v7, v2, v5);
        androidx.recyclerview.widget.SortedList.removeItemAtIndex(v6, v7, v1);
        // direct: androidx.recyclerview.widget.SortedList.add -> int
        result = androidx.recyclerview.widget.SortedList.add(v6, v8, v1);
        v1 = result;
        if (v7 == v1) goto L_00a0;
        v2 = v6.mCallback; // androidx.recyclerview.widget.SortedList$Callback
        androidx.recyclerview.widget.SortedList$Callback.onMoved(v2, v7, v1);
        return;
    }

}
