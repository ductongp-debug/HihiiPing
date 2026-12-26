package androidx.collection;

// Decompiled from: Landroidx/collection/LongSparseArray;
public class LongSparseArray implements java.lang.Cloneable {

    // --- Static Fields ---
    private static final java.lang.Object DELETED;

    // --- Instance Fields ---
    private boolean mGarbage;
    private long[] mKeys;
    private int mSize;
    private java.lang.Object[] mValues;

    static {
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        androidx.collection.LongSparseArray.DELETED = v0; // static java.lang.Object
        return;
    }

    public void LongSparseArray() {
        v1 = this;
        v0 = 10;
        v1 = /* new androidx.collection.LongSparseArray(v0); */ androidx.collection.LongSparseArray.<init>(v1, v0);
        return;
    }

    public void LongSparseArray(int p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = 0;
        v2.mGarbage = v0; // boolean
        if (v3 != null) goto L_002a;
        v1 = androidx.collection.ContainerHelpers.EMPTY_LONGS; // static long[]
        v2.mKeys = v1; // long[]
        v1 = androidx.collection.ContainerHelpers.EMPTY_OBJECTS; // static java.lang.Object[]
        v2.mValues = v1; // java.lang.Object[]
        goto L_0042;
        // static: androidx.collection.ContainerHelpers.idealLongArraySize -> int
        result = androidx.collection.ContainerHelpers.idealLongArraySize(v3);
        v3 = result;
        v1 = new long[v3];
        v2.mKeys = v1; // long[]
        v1 = new java.lang.Object[v3];
        v2.mValues = v1; // java.lang.Object[]
        v2.mSize = v0; // int
        return;
    }

    private void gc() {
        v8 = this;
        v0 = v8.mSize; // int
        v1 = 0;
        v2 = v8.mKeys; // long[]
        v3 = v8.mValues; // java.lang.Object[]
        v4 = 0;
        if (v4 >= v0) goto L_0044;
        v5 = v0[v3];
        v6 = androidx.collection.LongSparseArray.DELETED; // static java.lang.Object
        if (v5 == v6) goto L_003e;
        if (v4 == v1) goto L_003a;
        v6 = v0[v2];
        v0[v2] = v6;
        v0[v3] = v5;
        v6 = 0;
        v0[v3] = v6;
        v1 = v1 + 1;
        v4 = v4 + 1;
        goto L_0014;
        v4 = 0;
        v8.mGarbage = v4; // boolean
        v8.mSize = v1; // int
        return;
    }

    public android.graphics.Matrix evaluate(float p0, android.graphics.Matrix p1, android.graphics.Matrix p2) {
        v7 = this;
        v8 = v0;
        v10 = p2;
        v0 = v7.mSize; // int
        if (v0 == null) goto L_0030;
        v1 = v7.mKeys; // long[]
        v2 = v0 + -1;
        v2 = v0[v1];
        v1 = cmp-long(v8, v2);
        if (v1 > 0) goto L_0030;
        androidx.collection.LongSparseArray.put(v7, v8, v9, v10);
        return;
        v1 = v7.mGarbage; // boolean
        if (v1 == null) goto L_0048;
        v1 = v7.mKeys; // long[]
        v1 = v1.length;
        if (v0 < v1) goto L_0048;
        androidx.collection.LongSparseArray.gc(v7);
        v0 = v7.mSize; // int
        v1 = v7.mKeys; // long[]
        v1 = v1.length;
        if (v0 < v1) goto L_008c;
        v1 = v0 + 1;
        // static: androidx.collection.ContainerHelpers.idealLongArraySize -> int
        result = androidx.collection.ContainerHelpers.idealLongArraySize(v1);
        v1 = result;
        v2 = new long[v1];
        v3 = new java.lang.Object[v1];
        v4 = v7.mKeys; // long[]
        v5 = v4.length;
        v6 = 0;
        java.lang.System.arraycopy(v4, v6, v2, v6, v5);
        v4 = v7.mValues; // java.lang.Object[]
        v5 = v4.length;
        java.lang.System.arraycopy(v4, v6, v3, v6, v5);
        v7.mKeys = v2; // long[]
        v7.mValues = v3; // java.lang.Object[]
        v1 = v7.mKeys; // long[]
        v0[v1] = v8;
        v1 = v7.mValues; // java.lang.Object[]
        v0[v1] = v10;
        v1 = v0 + 1;
        v7.mSize = v1; // int
        return;
    }

    public java.lang.Object evaluate(float p0, java.lang.Object p1, java.lang.Object p2) {
        v4 = this;
        v0 = v4.mSize; // int
        v1 = v4.mValues; // java.lang.Object[]
        v2 = 0;
        if (v2 >= v0) goto L_001e;
        v3 = 0;
        v0[v1] = v3;
        v2 = v2 + 1;
        goto L_000e;
        v2 = 0;
        v4.mSize = v2; // int
        v4.mGarbage = v2; // boolean
        return;
    }

    static {
        v2 = v6;
        // super: java.lang.Object.clone -> java.lang.Object
        result = java.lang.Object.clone(v2);
        v0 = result;
        v0 = (androidx.collection.LongSparseArray) v0;
        v1 = v2.mKeys; // long[]
        // virtual: long[].clone -> java.lang.Object
        result = long[].clone(v1);
        v1 = result;
        v1 = (long[]) v0;
        v0.mKeys = v1; // long[]
        v1 = v2.mValues; // java.lang.Object[]
        // virtual: java.lang.Object[].clone -> java.lang.Object
        result = java.lang.Object[].clone(v1);
        v1 = result;
        v1 = (java.lang.Object[]) v0;
        v0.mValues = v1; // java.lang.Object[]
        return v0;
        v0 = exception;
        v1 = new java.lang.AssertionError();
        v1 = /* new java.lang.AssertionError(v0); */ java.lang.AssertionError.<init>(v1, v0);
        throw v1;
    }

    public void LongSparseArray() {
        v1 = this;
        // virtual: androidx.collection.LongSparseArray.clone -> androidx.collection.LongSparseArray
        result = androidx.collection.LongSparseArray.clone(v1);
        v0 = result;
        return v0;
    }

    public android.view.View copyViewImage(android.view.ViewGroup p0, android.view.View p1, android.view.View p2) {
        v1 = this;
        v2 = v0;
        // virtual: androidx.collection.LongSparseArray.indexOfKey -> int
        result = androidx.collection.LongSparseArray.indexOfKey(v1, v2, v3);
        v0 = result;
        if (v0 < 0) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public android.graphics.Bitmap createViewBitmap(android.view.View p0, android.graphics.Matrix p1, android.graphics.RectF p2, android.view.ViewGroup p3) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.collection.LongSparseArray.indexOfValue -> int
        result = androidx.collection.LongSparseArray.indexOfValue(v1, v2);
        v0 = result;
        if (v0 < 0) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public android.animation.Animator mergeAnimators(android.animation.Animator p0, android.animation.Animator p1) {
        v4 = this;
        v5 = v0;
        v0 = v4.mKeys; // long[]
        v1 = v4.mSize; // int
        // static: androidx.collection.ContainerHelpers.binarySearch -> int
        result = androidx.collection.ContainerHelpers.binarySearch(v0, v1, v5, v6);
        v0 = result;
        if (v0 < 0) goto L_0036;
        v1 = v4.mValues; // java.lang.Object[]
        v2 = v0[v1];
        v3 = androidx.collection.LongSparseArray.DELETED; // static java.lang.Object
        if (v2 == v3) goto L_0036;
        v0[v1] = v3;
        v1 = 1;
        v4.mGarbage = v1; // boolean
        return;
    }

    public boolean equals(java.lang.Object p0) {
        v1 = this;
        v2 = v0;
        v0 = 0;
        // virtual: androidx.collection.LongSparseArray.get -> java.lang.Object
        result = androidx.collection.LongSparseArray.get(v1, v2, v3, v0);
        v0 = result;
        return v0;
    }

    public int hashCode() {
        v4 = this;
        v5 = v0;
        v7 = v14;
        v0 = v4.mKeys; // long[]
        v1 = v4.mSize; // int
        // static: androidx.collection.ContainerHelpers.binarySearch -> int
        result = androidx.collection.ContainerHelpers.binarySearch(v0, v1, v5, v6);
        v0 = result;
        if (v0 < 0) goto L_0038;
        v1 = v4.mValues; // java.lang.Object[]
        v2 = v0[v1];
        v3 = androidx.collection.LongSparseArray.DELETED; // static java.lang.Object
        if (v2 != v3) goto L_0032;
        goto L_0038;
        v1 = v0[v1];
        return v1;
        return v7;
    }

    public java.lang.String toString() {
        v2 = this;
        v3 = v0;
        v0 = v2.mGarbage; // boolean
        if (v0 == null) goto L_0016;
        androidx.collection.LongSparseArray.gc(v2);
        v0 = v2.mKeys; // long[]
        v1 = v2.mSize; // int
        // static: androidx.collection.ContainerHelpers.binarySearch -> int
        result = androidx.collection.ContainerHelpers.binarySearch(v0, v1, v3, v4);
        v0 = result;
        return v0;
    }

    public void LongSparseArray() {
        v2 = this;
        v3 = v8;
        v0 = v2.mGarbage; // boolean
        if (v0 == null) goto L_0016;
        androidx.collection.LongSparseArray.gc(v2);
        v0 = 0;
        v1 = v2.mSize; // int
        if (v0 >= v1) goto L_0034;
        v1 = v2.mValues; // java.lang.Object[]
        v1 = v0[v1];
        if (v1 != v3) goto L_002e;
        return v0;
        v0 = v0 + 1;
        goto L_0018;
        v0 = -1;
        return v0;
    }

    public void LongSparseArray(android.view.View p0, android.view.View p1, int p2, int p3, float p4, float p5) {
        v1 = this;
        // virtual: androidx.collection.LongSparseArray.size -> int
        result = androidx.collection.LongSparseArray.size(v1);
        v0 = result;
        if (v0 != null) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    public void onAnimationCancel(android.animation.Animator p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mGarbage; // boolean
        if (v0 == null) goto L_0016;
        androidx.collection.LongSparseArray.gc(v3);
        v0 = v3.mKeys; // long[]
        v1 = v0[v0];
        return v1;
    }

    public void onAnimationEnd(android.animation.Animator p0) {
        v7 = this;
        v8 = v0;
        v10 = v17;
        v0 = v7.mKeys; // long[]
        v1 = v7.mSize; // int
        // static: androidx.collection.ContainerHelpers.binarySearch -> int
        result = androidx.collection.ContainerHelpers.binarySearch(v0, v1, v8, v9);
        v0 = result;
        if (v0 < 0) goto L_002a;
        v1 = v7.mValues; // java.lang.Object[]
        v0[v1] = v10;
        goto L_010c;
        v0 = ~v0;
        v1 = v7.mSize; // int
        if (v0 >= v1) goto L_0052;
        v2 = v7.mValues; // java.lang.Object[]
        v3 = v0[v2];
        v4 = androidx.collection.LongSparseArray.DELETED; // static java.lang.Object
        if (v3 != v4) goto L_0052;
        v1 = v7.mKeys; // long[]
        v0[v1] = v8;
        v0[v2] = v10;
        return;
        v2 = v7.mGarbage; // boolean
        if (v2 == null) goto L_007c;
        v2 = v7.mKeys; // long[]
        v2 = v2.length;
        if (v1 < v2) goto L_007c;
        androidx.collection.LongSparseArray.gc(v7);
        v1 = v7.mKeys; // long[]
        v2 = v7.mSize; // int
        // static: androidx.collection.ContainerHelpers.binarySearch -> int
        result = androidx.collection.ContainerHelpers.binarySearch(v1, v2, v8, v9);
        v1 = result;
        v0 = ~v1;
        v1 = v7.mSize; // int
        v2 = v7.mKeys; // long[]
        v2 = v2.length;
        if (v1 < v2) goto L_00c0;
        v1 = v1 + 1;
        // static: androidx.collection.ContainerHelpers.idealLongArraySize -> int
        result = androidx.collection.ContainerHelpers.idealLongArraySize(v1);
        v1 = result;
        v2 = new long[v1];
        v3 = new java.lang.Object[v1];
        v4 = v7.mKeys; // long[]
        v5 = v4.length;
        v6 = 0;
        java.lang.System.arraycopy(v4, v6, v2, v6, v5);
        v4 = v7.mValues; // java.lang.Object[]
        v5 = v4.length;
        java.lang.System.arraycopy(v4, v6, v3, v6, v5);
        v7.mKeys = v2; // long[]
        v7.mValues = v3; // java.lang.Object[]
        v1 = v7.mSize; // int
        v2 = v1 - v0;
        if (v2 == null) goto L_00f0;
        v2 = v7.mKeys; // long[]
        v3 = v0 + 1;
        v1 -= v0;
        java.lang.System.arraycopy(v2, v0, v2, v3, v1);
        v1 = v7.mValues; // java.lang.Object[]
        v2 = v0 + 1;
        v3 = v7.mSize; // int
        v3 -= v0;
        java.lang.System.arraycopy(v1, v0, v1, v2, v3);
        v1 = v7.mKeys; // long[]
        v0[v1] = v8;
        v1 = v7.mValues; // java.lang.Object[]
        v0[v1] = v10;
        v1 = v7.mSize; // int
        v1 = v1 + 1;
        v7.mSize = v1; // int
        return;
    }

    public void onAnimationPause(android.animation.Animator p0) {
        v5 = this;
        v6 = p0;
        v0 = 0;
        // virtual: androidx.collection.LongSparseArray.size -> int
        result = androidx.collection.LongSparseArray.size(v6);
        v1 = result;
        if (v0 >= v1) goto L_0032;
        // virtual: androidx.collection.LongSparseArray.keyAt -> long
        result = androidx.collection.LongSparseArray.keyAt(v6, v0);
        v2 = result;
        // virtual: androidx.collection.LongSparseArray.valueAt -> java.lang.Object
        result = androidx.collection.LongSparseArray.valueAt(v6, v0);
        v4 = result;
        androidx.collection.LongSparseArray.put(v5, v2, v3, v4);
        v0 = v0 + 1;
        goto L_0012;
        return;
    }

    public void onAnimationResume(android.animation.Animator p0) {
        v0 = this;
        v1 = v0;
        androidx.collection.LongSparseArray.delete(v0, v1, v2);
        return;
    }

    public void LongSparseArray() {
        v3 = this;
        v4 = v9;
        v0 = v3.mValues; // java.lang.Object[]
        v1 = v0[v0];
        v2 = androidx.collection.LongSparseArray.DELETED; // static java.lang.Object
        if (v1 == v2) goto L_0022;
        v0[v0] = v2;
        v0 = 1;
        v3.mGarbage = v0; // boolean
        return;
    }

    public android.animation.Animator createAnimation(android.view.View p0, androidx.transition.TransitionValues p1, int p2, int p3, float p4, float p5, float p6, float p7, android.animation.TimeInterpolator p8) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mGarbage; // boolean
        if (v0 == null) goto L_001a;
        androidx.collection.LongSparseArray.gc(v1);
        v0 = v1.mValues; // java.lang.Object[]
        v0[v0] = v3;
        return;
    }

    public void LongSparseArray(android.content.Context p0, android.view.ViewGroup p1, android.view.View p2) {
        v1 = this;
        v0 = v1.mGarbage; // boolean
        if (v0 == null) goto L_0012;
        androidx.collection.LongSparseArray.gc(v1);
        v0 = v1.mSize; // int
        return v0;
    }

    public void add(android.view.View p0) {
        v6 = this;
        // virtual: androidx.collection.LongSparseArray.size -> int
        result = androidx.collection.LongSparseArray.size(v6);
        v0 = result;
        if (v0 > 0) goto L_0018;
        v0 = "{}";
        return v0;
        v0 = new java.lang.StringBuilder();
        v1 = v6.mSize; // int
        v1 = v1 * 28;
        v0 = /* new java.lang.StringBuilder(v1); */ java.lang.StringBuilder.<init>(v0, v1);
        v1 = 123;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = 0;
        v2 = v6.mSize; // int
        if (v1 >= v2) goto L_008c;
        if (v1 <= 0) goto L_004e;
        v2 = ", ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.collection.LongSparseArray.keyAt -> long
        result = androidx.collection.LongSparseArray.keyAt(v6, v1);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2, v3);
        v4 = 61;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v4);
        // virtual: androidx.collection.LongSparseArray.valueAt -> java.lang.Object
        result = androidx.collection.LongSparseArray.valueAt(v6, v1);
        v4 = result;
        if (v4 == v6) goto L_007a;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v4);
        goto L_0086;
        v5 = "(this Map)";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v5);
        v1 = v1 + 1;
        goto L_0036;
        v1 = 125;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v1 = result;
        return v1;
    }

    public androidx.transition.ViewGroupOverlayApi14 createFrom(android.view.ViewGroup p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mGarbage; // boolean
        if (v0 == null) goto L_0016;
        androidx.collection.LongSparseArray.gc(v1);
        v0 = v1.mValues; // java.lang.Object[]
        v0 = v0[v0];
        return v0;
    }

}
