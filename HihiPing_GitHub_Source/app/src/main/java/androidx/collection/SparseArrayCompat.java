package androidx.collection;

// Decompiled from: Landroidx/collection/SparseArrayCompat;
public class SparseArrayCompat implements java.lang.Cloneable {

    // --- Static Fields ---
    private static final java.lang.Object DELETED;

    // --- Instance Fields ---
    private boolean mGarbage;
    private int[] mKeys;
    private int mSize;
    private java.lang.Object[] mValues;

    static {
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        androidx.collection.SparseArrayCompat.DELETED = v0; // static java.lang.Object
        return;
    }

    public void SparseArrayCompat() {
        v1 = this;
        v0 = 10;
        v1 = /* new androidx.collection.SparseArrayCompat(v0); */ androidx.collection.SparseArrayCompat.<init>(v1, v0);
        return;
    }

    public void SparseArrayCompat(int p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = 0;
        v2.mGarbage = v0; // boolean
        if (v3 != null) goto L_002a;
        v1 = androidx.collection.ContainerHelpers.EMPTY_INTS; // static int[]
        v2.mKeys = v1; // int[]
        v1 = androidx.collection.ContainerHelpers.EMPTY_OBJECTS; // static java.lang.Object[]
        v2.mValues = v1; // java.lang.Object[]
        goto L_0042;
        // static: androidx.collection.ContainerHelpers.idealIntArraySize -> int
        result = androidx.collection.ContainerHelpers.idealIntArraySize(v3);
        v3 = result;
        v1 = new int[v3];
        v2.mKeys = v1; // int[]
        v1 = new java.lang.Object[v3];
        v2.mValues = v1; // java.lang.Object[]
        v2.mSize = v0; // int
        return;
    }

    private void gc() {
        v7 = this;
        v0 = v7.mSize; // int
        v1 = 0;
        v2 = v7.mKeys; // int[]
        v3 = v7.mValues; // java.lang.Object[]
        v4 = 0;
        if (v4 >= v0) goto L_0044;
        v5 = v0[v3];
        v6 = androidx.collection.SparseArrayCompat.DELETED; // static java.lang.Object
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
        v7.mGarbage = v4; // boolean
        v7.mSize = v1; // int
        return;
    }

    public boolean isColorType(int p0) {
        v7 = this;
        v8 = p0;
        v9 = v15;
        v0 = v7.mSize; // int
        if (v0 == null) goto L_002c;
        v1 = v7.mKeys; // int[]
        v2 = v0 + -1;
        v1 = v0[v1];
        if (v8 > v1) goto L_002c;
        androidx.collection.SparseArrayCompat.put(v7, v8, v9);
        return;
        v1 = v7.mGarbage; // boolean
        if (v1 == null) goto L_0044;
        v1 = v7.mKeys; // int[]
        v1 = v1.length;
        if (v0 < v1) goto L_0044;
        androidx.collection.SparseArrayCompat.gc(v7);
        v0 = v7.mSize; // int
        v1 = v7.mKeys; // int[]
        v1 = v1.length;
        if (v0 < v1) goto L_0088;
        v1 = v0 + 1;
        // static: androidx.collection.ContainerHelpers.idealIntArraySize -> int
        result = androidx.collection.ContainerHelpers.idealIntArraySize(v1);
        v1 = result;
        v2 = new int[v1];
        v3 = new java.lang.Object[v1];
        v4 = v7.mKeys; // int[]
        v5 = v4.length;
        v6 = 0;
        java.lang.System.arraycopy(v4, v6, v2, v6, v5);
        v4 = v7.mValues; // java.lang.Object[]
        v5 = v4.length;
        java.lang.System.arraycopy(v4, v6, v3, v6, v5);
        v7.mKeys = v2; // int[]
        v7.mValues = v3; // java.lang.Object[]
        v1 = v7.mKeys; // int[]
        v0[v1] = v8;
        v1 = v7.mValues; // java.lang.Object[]
        v0[v1] = v9;
        v1 = v0 + 1;
        v7.mSize = v1; // int
        return;
    }

    public android.animation.Animator loadAnimator(android.content.Context p0, int p1) {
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

    public android.animation.Animator loadAnimator(android.content.Context p0, android.content.res.Resources p1, android.content.res.Resources$Theme p2, int p3) {
        v2 = this;
        // super: java.lang.Object.clone -> java.lang.Object
        result = java.lang.Object.clone(v2);
        v0 = result;
        v0 = (androidx.collection.SparseArrayCompat) v0;
        v1 = v2.mKeys; // int[]
        // virtual: int[].clone -> java.lang.Object
        result = int[].clone(v1);
        v1 = result;
        v1 = (int[]) v0;
        v0.mKeys = v1; // int[]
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

    public android.animation.Animator loadAnimator(android.content.Context p0, android.content.res.Resources p1, android.content.res.Resources$Theme p2, int p3, float p4) {
        v1 = this;
        // virtual: androidx.collection.SparseArrayCompat.clone -> androidx.collection.SparseArrayCompat
        result = androidx.collection.SparseArrayCompat.clone(v1);
        v0 = result;
        return v0;
    }

    public android.animation.ValueAnimator loadAnimator(android.content.Context p0, android.content.res.Resources p1, android.content.res.Resources$Theme p2, android.util.AttributeSet p3, android.animation.ValueAnimator p4, float p5, org.xmlpull.v1.XmlPullParser p6) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.collection.SparseArrayCompat.indexOfKey -> int
        result = androidx.collection.SparseArrayCompat.indexOfKey(v1, v2);
        v0 = result;
        if (v0 < 0) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public android.animation.Keyframe loadKeyframe(android.content.Context p0, android.content.res.Resources p1, android.content.res.Resources$Theme p2, android.util.AttributeSet p3, int p4, org.xmlpull.v1.XmlPullParser p5) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.collection.SparseArrayCompat.indexOfValue -> int
        result = androidx.collection.SparseArrayCompat.indexOfValue(v1, v2);
        v0 = result;
        if (v0 < 0) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public android.animation.ObjectAnimator loadObjectAnimator(android.content.Context p0, android.content.res.Resources p1, android.content.res.Resources$Theme p2, android.util.AttributeSet p3, float p4, org.xmlpull.v1.XmlPullParser p5) {
        v4 = this;
        v5 = p0;
        v0 = v4.mKeys; // int[]
        v1 = v4.mSize; // int
        // static: androidx.collection.ContainerHelpers.binarySearch -> int
        result = androidx.collection.ContainerHelpers.binarySearch(v0, v1, v5);
        v0 = result;
        if (v0 < 0) goto L_0036;
        v1 = v4.mValues; // java.lang.Object[]
        v2 = v0[v1];
        v3 = androidx.collection.SparseArrayCompat.DELETED; // static java.lang.Object
        if (v2 == v3) goto L_0036;
        v0[v1] = v3;
        v1 = 1;
        v4.mGarbage = v1; // boolean
        return;
    }

    public android.animation.PropertyValuesHolder[] loadValues(android.content.Context p0, android.content.res.Resources p1, android.content.res.Resources$Theme p2, org.xmlpull.v1.XmlPullParser p3, android.util.AttributeSet p4) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        // virtual: androidx.collection.SparseArrayCompat.get -> java.lang.Object
        result = androidx.collection.SparseArrayCompat.get(v1, v2, v0);
        v0 = result;
        return v0;
    }

    public void parseAnimatorFromTypeArray(android.animation.ValueAnimator p0, android.content.res.TypedArray p1, android.content.res.TypedArray p2, float p3, org.xmlpull.v1.XmlPullParser p4) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v0 = v4.mKeys; // int[]
        v1 = v4.mSize; // int
        // static: androidx.collection.ContainerHelpers.binarySearch -> int
        result = androidx.collection.ContainerHelpers.binarySearch(v0, v1, v5);
        v0 = result;
        if (v0 < 0) goto L_0038;
        v1 = v4.mValues; // java.lang.Object[]
        v2 = v0[v1];
        v3 = androidx.collection.SparseArrayCompat.DELETED; // static java.lang.Object
        if (v2 != v3) goto L_0032;
        goto L_0038;
        v1 = v0[v1];
        return v1;
        return v6;
    }

    public void setupObjectAnimator(android.animation.ValueAnimator p0, android.content.res.TypedArray p1, int p2, float p3, org.xmlpull.v1.XmlPullParser p4) {
        v2 = this;
        v3 = p0;
        v0 = v2.mGarbage; // boolean
        if (v0 == null) goto L_0016;
        androidx.collection.SparseArrayCompat.gc(v2);
        v0 = v2.mKeys; // int[]
        v1 = v2.mSize; // int
        // static: androidx.collection.ContainerHelpers.binarySearch -> int
        result = androidx.collection.ContainerHelpers.binarySearch(v0, v1, v3);
        v0 = result;
        return v0;
    }

    public void setupPathMotion(android.graphics.Path p0, android.animation.ObjectAnimator p1, float p2, java.lang.String p3, java.lang.String p4) {
        v2 = this;
        v3 = p0;
        v0 = v2.mGarbage; // boolean
        if (v0 == null) goto L_0016;
        androidx.collection.SparseArrayCompat.gc(v2);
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

    static {
        v1 = v5;
        // virtual: androidx.collection.SparseArrayCompat.size -> int
        result = androidx.collection.SparseArrayCompat.size(v1);
        v0 = result;
        if (v0 != null) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    public void SparseArrayCompat() {
        v1 = this;
        v2 = v7;
        v0 = v1.mGarbage; // boolean
        if (v0 == null) goto L_0016;
        androidx.collection.SparseArrayCompat.gc(v1);
        v0 = v1.mKeys; // int[]
        v0 = v0[v0];
        return v0;
    }

    public java.lang.Object evaluate(float p0, java.lang.Object p1, java.lang.Object p2) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v0 = v7.mKeys; // int[]
        v1 = v7.mSize; // int
        // static: androidx.collection.ContainerHelpers.binarySearch -> int
        result = androidx.collection.ContainerHelpers.binarySearch(v0, v1, v8);
        v0 = result;
        if (v0 < 0) goto L_002a;
        v1 = v7.mValues; // java.lang.Object[]
        v0[v1] = v9;
        goto L_010c;
        v0 = ~v0;
        v1 = v7.mSize; // int
        if (v0 >= v1) goto L_0052;
        v2 = v7.mValues; // java.lang.Object[]
        v3 = v0[v2];
        v4 = androidx.collection.SparseArrayCompat.DELETED; // static java.lang.Object
        if (v3 != v4) goto L_0052;
        v1 = v7.mKeys; // int[]
        v0[v1] = v8;
        v0[v2] = v9;
        return;
        v2 = v7.mGarbage; // boolean
        if (v2 == null) goto L_007c;
        v2 = v7.mKeys; // int[]
        v2 = v2.length;
        if (v1 < v2) goto L_007c;
        androidx.collection.SparseArrayCompat.gc(v7);
        v1 = v7.mKeys; // int[]
        v2 = v7.mSize; // int
        // static: androidx.collection.ContainerHelpers.binarySearch -> int
        result = androidx.collection.ContainerHelpers.binarySearch(v1, v2, v8);
        v1 = result;
        v0 = ~v1;
        v1 = v7.mSize; // int
        v2 = v7.mKeys; // int[]
        v2 = v2.length;
        if (v1 < v2) goto L_00c0;
        v1 = v1 + 1;
        // static: androidx.collection.ContainerHelpers.idealIntArraySize -> int
        result = androidx.collection.ContainerHelpers.idealIntArraySize(v1);
        v1 = result;
        v2 = new int[v1];
        v3 = new java.lang.Object[v1];
        v4 = v7.mKeys; // int[]
        v5 = v4.length;
        v6 = 0;
        java.lang.System.arraycopy(v4, v6, v2, v6, v5);
        v4 = v7.mValues; // java.lang.Object[]
        v5 = v4.length;
        java.lang.System.arraycopy(v4, v6, v3, v6, v5);
        v7.mKeys = v2; // int[]
        v7.mValues = v3; // java.lang.Object[]
        v1 = v7.mSize; // int
        v2 = v1 - v0;
        if (v2 == null) goto L_00f0;
        v2 = v7.mKeys; // int[]
        v3 = v0 + 1;
        v1 -= v0;
        java.lang.System.arraycopy(v2, v0, v2, v3, v1);
        v1 = v7.mValues; // java.lang.Object[]
        v2 = v0 + 1;
        v3 = v7.mSize; // int
        v3 -= v0;
        java.lang.System.arraycopy(v1, v0, v1, v2, v3);
        v1 = v7.mKeys; // int[]
        v0[v1] = v8;
        v1 = v7.mValues; // java.lang.Object[]
        v0[v1] = v9;
        v1 = v7.mSize; // int
        v1 = v1 + 1;
        v7.mSize = v1; // int
        return;
    }

    public androidx.vectordrawable.graphics.drawable.ArgbEvaluator getInstance() {
        v4 = this;
        v5 = v10;
        v0 = 0;
        // virtual: androidx.collection.SparseArrayCompat.size -> int
        result = androidx.collection.SparseArrayCompat.size(v5);
        v1 = result;
        if (v0 >= v1) goto L_0032;
        // virtual: androidx.collection.SparseArrayCompat.keyAt -> int
        result = androidx.collection.SparseArrayCompat.keyAt(v5, v0);
        v2 = result;
        // virtual: androidx.collection.SparseArrayCompat.valueAt -> java.lang.Object
        result = androidx.collection.SparseArrayCompat.valueAt(v5, v0);
        v3 = result;
        androidx.collection.SparseArrayCompat.put(v4, v2, v3);
        v0 = v0 + 1;
        goto L_0012;
        return;
    }

    public void SparseArrayCompat(android.content.Context p0, android.util.AttributeSet p1, org.xmlpull.v1.XmlPullParser p2) {
        v0 = this;
        v1 = p0;
        androidx.collection.SparseArrayCompat.delete(v0, v1);
        return;
    }

    public void SparseArrayCompat(android.content.res.Resources p0, android.content.res.Resources$Theme p1, android.util.AttributeSet p2, org.xmlpull.v1.XmlPullParser p3) {
        v3 = this;
        v4 = p0;
        v0 = v3.mValues; // java.lang.Object[]
        v1 = v0[v0];
        v2 = androidx.collection.SparseArrayCompat.DELETED; // static java.lang.Object
        if (v1 == v2) goto L_0022;
        v0[v0] = v2;
        v0 = 1;
        v3.mGarbage = v0; // boolean
        return;
    }

    public float getInterpolation(float p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = v2.mSize; // int
        v1 = v3 + v4;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v0, v1);
        v0 = result;
        v1 = v3;
        if (v1 >= v0) goto L_002e;
        androidx.collection.SparseArrayCompat.removeAt(v2, v1);
        v1 = v1 + 1;
        goto L_001e;
        return;
    }

    public void initCubic(float p0, float p1, float p2, float p3) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mGarbage; // boolean
        if (v0 == null) goto L_001a;
        androidx.collection.SparseArrayCompat.gc(v1);
        v0 = v1.mValues; // java.lang.Object[]
        v0[v0] = v3;
        return;
    }

    public void initPath(android.graphics.Path p0) {
        v1 = this;
        v0 = v1.mGarbage; // boolean
        if (v0 == null) goto L_0012;
        androidx.collection.SparseArrayCompat.gc(v1);
        v0 = v1.mSize; // int
        return v0;
    }

    public void initQuad(float p0, float p1) {
        v5 = this;
        // virtual: androidx.collection.SparseArrayCompat.size -> int
        result = androidx.collection.SparseArrayCompat.size(v5);
        v0 = result;
        if (v0 > 0) goto L_0018;
        v0 = "{}";
        return v0;
        v0 = new java.lang.StringBuilder();
        v1 = v5.mSize; // int
        v1 = v1 * 28;
        v0 = /* new java.lang.StringBuilder(v1); */ java.lang.StringBuilder.<init>(v0, v1);
        v1 = 123;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = 0;
        v2 = v5.mSize; // int
        if (v1 >= v2) goto L_008c;
        if (v1 <= 0) goto L_004e;
        v2 = ", ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.collection.SparseArrayCompat.keyAt -> int
        result = androidx.collection.SparseArrayCompat.keyAt(v5, v1);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v3 = 61;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        // virtual: androidx.collection.SparseArrayCompat.valueAt -> java.lang.Object
        result = androidx.collection.SparseArrayCompat.valueAt(v5, v1);
        v3 = result;
        if (v3 == v5) goto L_007a;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        goto L_0086;
        v4 = "(this Map)";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v4);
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

    public void parseInterpolatorFromTypeArray(android.content.res.TypedArray p0, org.xmlpull.v1.XmlPullParser p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mGarbage; // boolean
        if (v0 == null) goto L_0016;
        androidx.collection.SparseArrayCompat.gc(v1);
        v0 = v1.mValues; // java.lang.Object[]
        v0 = v0[v0];
        return v0;
    }

}
