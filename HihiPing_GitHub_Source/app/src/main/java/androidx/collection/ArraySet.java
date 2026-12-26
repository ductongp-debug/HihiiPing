package androidx.collection;

// Decompiled from: Landroidx/collection/ArraySet;
public final class ArraySet implements java.util.Collection, java.util.Set {

    // --- Static Fields ---
    private static final int BASE_SIZE;
    private static final int CACHE_SIZE;
    private static final boolean DEBUG;
    private static final int[] INT;
    private static final java.lang.Object[] OBJECT;
    private static java.lang.String TAG;
    private static java.lang.Object[] sBaseCache;
    private static int sBaseCacheSize;
    private static java.lang.Object[] sTwiceBaseCache;
    private static int sTwiceBaseCacheSize;

    // --- Instance Fields ---
     java.lang.Object[] mArray;
    private androidx.collection.MapCollections mCollections;
    private int[] mHashes;
     int mSize;

    static {
        v0 = "ArraySet";
        androidx.collection.ArraySet.TAG = v0; // static java.lang.String
        v0 = 0;
        v1 = new int[v0];
        androidx.collection.ArraySet.INT = v1; // static int[]
        v0 = new java.lang.Object[v0];
        androidx.collection.ArraySet.OBJECT = v0; // static java.lang.Object[]
        return;
    }

    public void ArraySet() {
        v1 = this;
        v0 = 0;
        v1 = /* new androidx.collection.ArraySet(v0); */ androidx.collection.ArraySet.<init>(v1, v0);
        return;
    }

    public void ArraySet(int p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        if (v2 != null) goto L_0024;
        v0 = androidx.collection.ArraySet.INT; // static int[]
        v1.mHashes = v0; // int[]
        v0 = androidx.collection.ArraySet.OBJECT; // static java.lang.Object[]
        v1.mArray = v0; // java.lang.Object[]
        goto L_002a;
        androidx.collection.ArraySet.allocArrays(v1, v2);
        v0 = 0;
        v1.mSize = v0; // int
        return;
    }

    public void ArraySet(androidx.collection.ArraySet p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new androidx.collection.ArraySet(); */ androidx.collection.ArraySet.<init>(v0);
        if (v1 == null) goto L_0018;
        androidx.collection.ArraySet.addAll(v0, v1);
        return;
    }

    public void ArraySet(java.util.Collection p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new androidx.collection.ArraySet(); */ androidx.collection.ArraySet.<init>(v0);
        if (v1 == null) goto L_0018;
        // virtual: androidx.collection.ArraySet.addAll -> boolean
        result = androidx.collection.ArraySet.addAll(v0, v1);
        return;
    }

    private void allocArrays(int p0) {
        v6 = this;
        v7 = p0;
        v0 = androidx.collection.ArraySet.class;
        v1 = 0;
        v2 = 0;
        v3 = 1;
        v4 = 8;
        if (v7 != v4) goto L_006a;
        synchronized (v0) {
        v4 = androidx.collection.ArraySet.sTwiceBaseCache; // static java.lang.Object[]
        if (v4 == null) goto L_0060;
        v6.mArray = v4; // java.lang.Object[]
        v5 = v0[v4];
        v5 = (java.lang.Object[]) v0;
        v5 = (java.lang.Object[]) v0;
        androidx.collection.ArraySet.sTwiceBaseCache = v5; // static java.lang.Object[]
        v5 = v0[v4];
        v5 = (int[]) v0;
        v5 = (int[]) v0;
        v6.mHashes = v5; // int[]
        v0[v4] = v1;
        v0[v4] = v1;
        v1 = androidx.collection.ArraySet.sTwiceBaseCacheSize; // static int
        v1 -= v3;
        androidx.collection.ArraySet.sTwiceBaseCacheSize = v1; // static int
        } // end synchronized v0
        return;
        } // end synchronized v0
        goto L_00c0;
        v1 = exception;
        } // end synchronized v0
        throw v1;
        v4 = 4;
        if (v7 != v4) goto L_00c0;
        synchronized (v0) {
        v4 = androidx.collection.ArraySet.sBaseCache; // static java.lang.Object[]
        if (v4 == null) goto L_00b6;
        v6.mArray = v4; // java.lang.Object[]
        v5 = v0[v4];
        v5 = (java.lang.Object[]) v0;
        v5 = (java.lang.Object[]) v0;
        androidx.collection.ArraySet.sBaseCache = v5; // static java.lang.Object[]
        v5 = v0[v4];
        v5 = (int[]) v0;
        v5 = (int[]) v0;
        v6.mHashes = v5; // int[]
        v0[v4] = v1;
        v0[v4] = v1;
        v1 = androidx.collection.ArraySet.sBaseCacheSize; // static int
        v1 -= v3;
        androidx.collection.ArraySet.sBaseCacheSize = v1; // static int
        } // end synchronized v0
        return;
        } // end synchronized v0
        goto L_00c0;
        v1 = exception;
        } // end synchronized v0
        throw v1;
        v0 = new int[v7];
        v6.mHashes = v0; // int[]
        v0 = new java.lang.Object[v7];
        v6.mArray = v0; // java.lang.Object[]
        return;
    }

    private static void freeArrays(int[] p0, java.lang.Object[] p1, int p2) {
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v0 = androidx.collection.ArraySet.class;
        v1 = v8.length;
        v2 = 0;
        v3 = 2;
        v4 = 0;
        v5 = 10;
        v6 = 1;
        v7 = 8;
        if (v1 != v7) goto L_0066;
        synchronized (v0) {
        v1 = androidx.collection.ArraySet.sTwiceBaseCacheSize; // static int
        if (v1 >= v5) goto L_005c;
        v1 = androidx.collection.ArraySet.sTwiceBaseCache; // static java.lang.Object[]
        v0[v9] = v1;
        v0[v9] = v8;
        v1 = v10 + -1;
        if (v1 < v3) goto L_004e;
        v0[v9] = v2;
        v1 = v1 + -1;
        goto L_0040;
        androidx.collection.ArraySet.sTwiceBaseCache = v9; // static java.lang.Object[]
        v1 = androidx.collection.ArraySet.sTwiceBaseCacheSize; // static int
        v1 += v6;
        androidx.collection.ArraySet.sTwiceBaseCacheSize = v1; // static int
        } // end synchronized v0
        goto L_00ae;
        v1 = exception;
        } // end synchronized v0
        throw v1;
        v1 = v8.length;
        v7 = 4;
        if (v1 != v7) goto L_00ae;
        synchronized (v0) {
        v1 = androidx.collection.ArraySet.sBaseCacheSize; // static int
        if (v1 >= v5) goto L_00a4;
        v1 = androidx.collection.ArraySet.sBaseCache; // static java.lang.Object[]
        v0[v9] = v1;
        v0[v9] = v8;
        v1 = v10 + -1;
        if (v1 < v3) goto L_0096;
        v0[v9] = v2;
        v1 = v1 + -1;
        goto L_0088;
        androidx.collection.ArraySet.sBaseCache = v9; // static java.lang.Object[]
        v1 = androidx.collection.ArraySet.sBaseCacheSize; // static int
        v1 += v6;
        androidx.collection.ArraySet.sBaseCacheSize = v1; // static int
        } // end synchronized v0
        goto L_00ae;
        v1 = exception;
        } // end synchronized v0
        throw v1;
        return;
    }

    private androidx.collection.MapCollections getCollection() {
        v1 = this;
        v0 = v1.mCollections; // androidx.collection.MapCollections
        if (v0 != null) goto L_001a;
        v0 = new androidx.collection.ArraySet$1();
        v0 = /* new androidx.collection.ArraySet$1(v1); */ androidx.collection.ArraySet$1.<init>(v0, v1);
        v1.mCollections = v0; // androidx.collection.MapCollections
        v0 = v1.mCollections; // androidx.collection.MapCollections
        return v0;
    }

    private int indexOf(java.lang.Object p0, int p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v0 = v5.mSize; // int
        if (v0 != null) goto L_0018;
        v1 = -1;
        return v1;
        v1 = v5.mHashes; // int[]
        // static: androidx.collection.ContainerHelpers.binarySearch -> int
        result = androidx.collection.ContainerHelpers.binarySearch(v1, v0, v7);
        v1 = result;
        if (v1 >= 0) goto L_002a;
        return v1;
        v2 = v5.mArray; // java.lang.Object[]
        v2 = v0[v2];
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v6, v2);
        v2 = result;
        if (v2 == null) goto L_0040;
        return v1;
        v2 = v1 + 1;
        if (v2 >= v0) goto L_0070;
        v3 = v5.mHashes; // int[]
        v3 = v0[v3];
        if (v3 != v7) goto L_0070;
        v3 = v5.mArray; // java.lang.Object[]
        v3 = v0[v3];
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v6, v3);
        v3 = result;
        if (v3 == null) goto L_006a;
        return v2;
        v2 = v2 + 1;
        goto L_0044;
        v3 = v1 + -1;
        if (v3 < 0) goto L_00a0;
        v4 = v5.mHashes; // int[]
        v4 = v0[v4];
        if (v4 != v7) goto L_00a0;
        v4 = v5.mArray; // java.lang.Object[]
        v4 = v0[v4];
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v6, v4);
        v4 = result;
        if (v4 == null) goto L_009a;
        return v3;
        v3 = v3 + -1;
        goto L_0074;
        v3 = ~v2;
        return v3;
    }

    private int indexOfNull() {
        v5 = this;
        v0 = v5.mSize; // int
        if (v0 != null) goto L_0010;
        v1 = -1;
        return v1;
        v1 = v5.mHashes; // int[]
        v2 = 0;
        // static: androidx.collection.ContainerHelpers.binarySearch -> int
        result = androidx.collection.ContainerHelpers.binarySearch(v1, v0, v2);
        v1 = result;
        if (v1 >= 0) goto L_0024;
        return v1;
        v2 = v5.mArray; // java.lang.Object[]
        v2 = v0[v2];
        if (v2 != null) goto L_0032;
        return v1;
        v2 = v1 + 1;
        if (v2 >= v0) goto L_005a;
        v3 = v5.mHashes; // int[]
        v3 = v0[v3];
        if (v3 != null) goto L_005a;
        v3 = v5.mArray; // java.lang.Object[]
        v3 = v0[v3];
        if (v3 != null) goto L_0054;
        return v2;
        v2 = v2 + 1;
        goto L_0036;
        v3 = v1 + -1;
        if (v3 < 0) goto L_0082;
        v4 = v5.mHashes; // int[]
        v4 = v0[v4];
        if (v4 != null) goto L_0082;
        v4 = v5.mArray; // java.lang.Object[]
        v4 = v0[v4];
        if (v4 != null) goto L_007c;
        return v3;
        v3 = v3 + -1;
        goto L_005e;
        v3 = ~v2;
        return v3;
    }

    public void runAnimator(android.animation.Animator p0, androidx.collection.ArrayMap p1) {
        v8 = this;
        v9 = p0;
        if (v9 != null) goto L_0018;
        v0 = 0;
        // direct: androidx.collection.ArraySet.indexOfNull -> int
        result = androidx.collection.ArraySet.indexOfNull(v8);
        v1 = result;
        goto L_0028;
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v9);
        v0 = result;
        // direct: androidx.collection.ArraySet.indexOf -> int
        result = androidx.collection.ArraySet.indexOf(v8, v9, v0);
        v1 = result;
        v2 = 0;
        if (v1 < 0) goto L_0030;
        return v2;
        v1 = ~v1;
        v3 = v8.mSize; // int
        v4 = v8.mHashes; // int[]
        v4 = v4.length;
        if (v3 < v4) goto L_0092;
        v4 = 4;
        v5 = 8;
        if (v3 < v5) goto L_0052;
        v4 = v3 >> 1;
        v4 += v3;
        goto L_005a;
        if (v3 < v4) goto L_005a;
        v4 = 8;
        v3 = v4;
        v4 = v8.mHashes; // int[]
        v5 = v8.mArray; // java.lang.Object[]
        androidx.collection.ArraySet.allocArrays(v8, v3);
        v6 = v8.mHashes; // int[]
        v7 = v6.length;
        if (v7 <= 0) goto L_0088;
        v7 = v4.length;
        java.lang.System.arraycopy(v4, v2, v6, v2, v7);
        v6 = v8.mArray; // java.lang.Object[]
        v7 = v5.length;
        java.lang.System.arraycopy(v5, v2, v6, v2, v7);
        v2 = v8.mSize; // int
        androidx.collection.ArraySet.freeArrays(v4, v5, v2);
        v2 = v8.mSize; // int
        if (v1 >= v2) goto L_00be;
        v3 = v8.mHashes; // int[]
        v4 = v1 + 1;
        v2 -= v1;
        java.lang.System.arraycopy(v3, v1, v3, v4, v2);
        v2 = v8.mArray; // java.lang.Object[]
        v3 = v1 + 1;
        v4 = v8.mSize; // int
        v4 -= v1;
        java.lang.System.arraycopy(v2, v1, v2, v3, v4);
        v2 = v8.mHashes; // int[]
        v0[v2] = v0;
        v2 = v8.mArray; // java.lang.Object[]
        v0[v2] = v9;
        v2 = v8.mSize; // int
        v3 = 1;
        v2 += v3;
        v8.mSize = v2; // int
        return v3;
    }

    public void runAnimators() {
        v4 = this;
        v5 = v10;
        v0 = v5.mSize; // int
        v1 = v4.mSize; // int
        v1 += v0;
        androidx.collection.ArraySet.ensureCapacity(v4, v1);
        v1 = v4.mSize; // int
        if (v1 != null) goto L_0048;
        if (v0 <= 0) goto L_0062;
        v1 = v5.mHashes; // int[]
        v2 = v4.mHashes; // int[]
        v3 = 0;
        java.lang.System.arraycopy(v1, v3, v2, v3, v0);
        v1 = v5.mArray; // java.lang.Object[]
        v2 = v4.mArray; // java.lang.Object[]
        java.lang.System.arraycopy(v1, v3, v2, v3, v0);
        v4.mSize = v0; // int
        goto L_0062;
        v1 = 0;
        if (v1 >= v0) goto L_0062;
        // virtual: androidx.collection.ArraySet.valueAt -> java.lang.Object
        result = androidx.collection.ArraySet.valueAt(v5, v1);
        v2 = result;
        // virtual: androidx.collection.ArraySet.add -> boolean
        result = androidx.collection.ArraySet.add(v4, v2);
        v1 = v1 + 1;
        goto L_004a;
        return;
    }

    public void setCanRemoveViews(boolean p0) {
        v4 = this;
        v5 = p0;
        v0 = v4.mSize; // int
        // interface: java.util.Collection.size -> int
        result = java.util.Collection.size(v5);
        v1 = result;
        v0 += v1;
        androidx.collection.ArraySet.ensureCapacity(v4, v0);
        v0 = 0;
        // interface: java.util.Collection.iterator -> java.util.Iterator
        result = java.util.Collection.iterator(v5);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_0046;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        // virtual: androidx.collection.ArraySet.add -> boolean
        result = androidx.collection.ArraySet.add(v4, v2);
        v3 = result;
        v0 |= v3;
        goto L_0026;
        return v0;
    }

    public void setEpicenterCallback(androidx.transition.Transition$EpicenterCallback p0) {
        v4 = this;
        v5 = p0;
        v0 = v4.mSize; // int
        if (v5 != null) goto L_0014;
        v1 = 0;
        goto L_001c;
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v5);
        v1 = result;
        v2 = v4.mHashes; // int[]
        v3 = v2.length;
        if (v0 >= v3) goto L_0054;
        if (v0 <= 0) goto L_003e;
        v3 = v0 + -1;
        v3 = v0[v2];
        if (v3 <= v1) goto L_003e;
        // virtual: androidx.collection.ArraySet.add -> boolean
        result = androidx.collection.ArraySet.add(v4, v5);
        return;
        v3 = v0 + 1;
        v4.mSize = v3; // int
        v0[v2] = v1;
        v2 = v4.mArray; // java.lang.Object[]
        v0[v2] = v5;
        return;
        v2 = new java.lang.IllegalStateException();
        v3 = "Array is full";
        v2 = /* new java.lang.IllegalStateException(v3); */ java.lang.IllegalStateException.<init>(v2, v3);
        throw v2;
    }

    public androidx.transition.Transition setInterpolator(android.animation.TimeInterpolator p0) {
        v3 = this;
        v0 = v3.mSize; // int
        if (v0 == null) goto L_0030;
        v1 = v3.mHashes; // int[]
        v2 = v3.mArray; // java.lang.Object[]
        androidx.collection.ArraySet.freeArrays(v1, v2, v0);
        v0 = androidx.collection.ArraySet.INT; // static int[]
        v3.mHashes = v0; // int[]
        v0 = androidx.collection.ArraySet.OBJECT; // static java.lang.Object[]
        v3.mArray = v0; // java.lang.Object[]
        v0 = 0;
        v3.mSize = v0; // int
        return;
    }

    public void setMatchOrder(int[] p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.collection.ArraySet.indexOf -> int
        result = androidx.collection.ArraySet.indexOf(v1, v2);
        v0 = result;
        if (v0 < 0) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void setPathMotion(androidx.transition.PathMotion p0) {
        v2 = this;
        v3 = p0;
        // interface: java.util.Collection.iterator -> java.util.Iterator
        result = java.util.Collection.iterator(v3);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_0034;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        // virtual: androidx.collection.ArraySet.contains -> boolean
        result = androidx.collection.ArraySet.contains(v2, v1);
        v1 = result;
        if (v1 != null) goto L_0010;
        v1 = 0;
        return v1;
        v1 = 1;
        return v1;
    }

    public void setPropagation(androidx.transition.TransitionPropagation p0) {
        v5 = this;
        v6 = p0;
        v0 = v5.mHashes; // int[]
        v0 = v0.length;
        if (v0 >= v6) goto L_004c;
        v0 = v5.mHashes; // int[]
        v1 = v5.mArray; // java.lang.Object[]
        androidx.collection.ArraySet.allocArrays(v5, v6);
        v2 = v5.mSize; // int
        if (v2 <= 0) goto L_0042;
        v3 = v5.mHashes; // int[]
        v4 = 0;
        java.lang.System.arraycopy(v0, v4, v3, v4, v2);
        v2 = v5.mArray; // java.lang.Object[]
        v3 = v5.mSize; // int
        java.lang.System.arraycopy(v1, v4, v2, v4, v3);
        v2 = v5.mSize; // int
        androidx.collection.ArraySet.freeArrays(v0, v1, v2);
        return;
    }

    public androidx.transition.Transition setSceneRoot(android.view.ViewGroup p0) {
        v6 = this;
        v7 = p0;
        v0 = 1;
        if (v6 != v7) goto L_0010;
        return v0;
        v1 = (v7 instanceof java.util.Set) ? 1 : 0;
        v2 = 0;
        if (v1 == null) goto L_0068;
        v1 = v7;
        v1 = (java.util.Set) v0;
        // virtual: androidx.collection.ArraySet.size -> int
        result = androidx.collection.ArraySet.size(v6);
        v3 = result;
        // interface: java.util.Set.size -> int
        result = java.util.Set.size(v1);
        v4 = result;
        if (v3 == v4) goto L_0036;
        return v2;
        v3 = 0;
        v4 = v6.mSize; // int
        if (v3 >= v4) goto L_005c;
        // virtual: androidx.collection.ArraySet.valueAt -> java.lang.Object
        result = androidx.collection.ArraySet.valueAt(v6, v3);
        v4 = result;
        // interface: java.util.Set.contains -> boolean
        result = java.util.Set.contains(v1, v4);
        v5 = result;
        if (v5 != null) goto L_0056;
        return v2;
        v3 = v3 + 1;
        goto L_0038;
        return v0;
        v0 = exception;
        return v2;
        v0 = exception;
        return v2;
        return v2;
    }

    public java.lang.String toString() {
        v5 = this;
        v0 = v5.mHashes; // int[]
        v1 = 0;
        v2 = 0;
        v3 = v5.mSize; // int
        if (v2 >= v3) goto L_0020;
        v4 = v0[v0];
        v1 += v4;
        v2 = v2 + 1;
        goto L_0010;
        return v1;
    }

    public java.lang.String toString(java.lang.String p0) {
        v1 = this;
        v2 = p0;
        if (v2 != null) goto L_0016;
        // direct: androidx.collection.ArraySet.indexOfNull -> int
        result = androidx.collection.ArraySet.indexOfNull(v1);
        v0 = result;
        goto L_0026;
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v2);
        v0 = result;
        // direct: androidx.collection.ArraySet.indexOf -> int
        result = androidx.collection.ArraySet.indexOf(v1, v2, v0);
        v0 = result;
        return v0;
    }

    public java.lang.Object createCustom(android.util.AttributeSet p0, java.lang.Class p1, java.lang.String p2) {
        v1 = this;
        v0 = v1.mSize; // int
        if (v0 > 0) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

    public androidx.transition.Transition createTransitionFromXml(org.xmlpull.v1.XmlPullParser p0, android.util.AttributeSet p1, androidx.transition.Transition p2) {
        v1 = this;
        // direct: androidx.collection.ArraySet.getCollection -> androidx.collection.MapCollections
        result = androidx.collection.ArraySet.getCollection(v1);
        v0 = result;
        // virtual: androidx.collection.MapCollections.getKeySet -> java.util.Set
        result = androidx.collection.MapCollections.getKeySet(v0);
        v0 = result;
        // interface: java.util.Set.iterator -> java.util.Iterator
        result = java.util.Set.iterator(v0);
        v0 = result;
        return v0;
    }

    public androidx.transition.TransitionManager createTransitionManagerFromXml(org.xmlpull.v1.XmlPullParser p0, android.util.AttributeSet p1, android.view.ViewGroup p2) {
        v2 = this;
        v3 = p0;
        // virtual: androidx.collection.ArraySet.indexOf -> int
        result = androidx.collection.ArraySet.indexOf(v2, v3);
        v0 = result;
        if (v0 < 0) goto L_001e;
        // virtual: androidx.collection.ArraySet.removeAt -> java.lang.Object
        result = androidx.collection.ArraySet.removeAt(v2, v0);
        v1 = 1;
        return v1;
        v1 = 0;
        return v1;
    }

    public androidx.transition.TransitionInflater from(android.content.Context p0) {
        v4 = this;
        v5 = p0;
        v0 = v5.mSize; // int
        v1 = v4.mSize; // int
        v2 = 0;
        if (v2 >= v0) goto L_002a;
        // virtual: androidx.collection.ArraySet.valueAt -> java.lang.Object
        result = androidx.collection.ArraySet.valueAt(v5, v2);
        v3 = result;
        // virtual: androidx.collection.ArraySet.remove -> boolean
        result = androidx.collection.ArraySet.remove(v4, v3);
        v2 = v2 + 1;
        goto L_0012;
        v2 = v4.mSize; // int
        if (v1 == v2) goto L_0036;
        v2 = 1;
        goto L_0038;
        v2 = 0;
        return v2;
    }

    public void getTargetIds(org.xmlpull.v1.XmlPullParser p0, android.util.AttributeSet p1, androidx.transition.Transition p2) {
        v4 = this;
        v5 = p0;
        v0 = 0;
        // interface: java.util.Collection.iterator -> java.util.Iterator
        result = java.util.Collection.iterator(v5);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_0032;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        // virtual: androidx.collection.ArraySet.remove -> boolean
        result = androidx.collection.ArraySet.remove(v4, v2);
        v3 = result;
        v0 |= v3;
        goto L_0012;
        return v0;
    }

    public androidx.transition.Transition inflateTransition(int p0) {
        v7 = this;
        v8 = p0;
        v0 = v7.mArray; // java.lang.Object[]
        v1 = v0[v0];
        v2 = v7.mSize; // int
        v3 = 0;
        v4 = 1;
        if (v2 > v4) goto L_003c;
        v4 = v7.mHashes; // int[]
        androidx.collection.ArraySet.freeArrays(v4, v0, v2);
        v0 = androidx.collection.ArraySet.INT; // static int[]
        v7.mHashes = v0; // int[]
        v0 = androidx.collection.ArraySet.OBJECT; // static java.lang.Object[]
        v7.mArray = v0; // java.lang.Object[]
        v7.mSize = v3; // int
        goto L_00f8;
        v0 = v7.mHashes; // int[]
        v5 = v0.length;
        v6 = 8;
        if (v5 <= v6) goto L_00c0;
        v5 = v0.length;
        v5 = v5 / 3;
        if (v2 >= v5) goto L_00c0;
        if (v2 <= v6) goto L_0060;
        v0 = v2 >> 1;
        v6 = v2 + v0;
        v0 = v6;
        v2 = v7.mHashes; // int[]
        v5 = v7.mArray; // java.lang.Object[]
        androidx.collection.ArraySet.allocArrays(v7, v0);
        v6 = v7.mSize; // int
        v6 -= v4;
        v7.mSize = v6; // int
        if (v8 <= 0) goto L_0092;
        v4 = v7.mHashes; // int[]
        java.lang.System.arraycopy(v2, v3, v4, v3, v8);
        v4 = v7.mArray; // java.lang.Object[]
        java.lang.System.arraycopy(v5, v3, v4, v3, v8);
        v3 = v7.mSize; // int
        if (v8 >= v3) goto L_00be;
        v4 = v8 + 1;
        v6 = v7.mHashes; // int[]
        v3 -= v8;
        java.lang.System.arraycopy(v2, v4, v6, v8, v3);
        v3 = v8 + 1;
        v4 = v7.mArray; // java.lang.Object[]
        v6 = v7.mSize; // int
        v6 -= v8;
        java.lang.System.arraycopy(v5, v3, v4, v8, v6);
        goto L_00f8;
        v2 -= v4;
        v7.mSize = v2; // int
        if (v8 >= v2) goto L_00ea;
        v3 = v8 + 1;
        v2 -= v8;
        java.lang.System.arraycopy(v0, v3, v0, v8, v2);
        v0 = v7.mArray; // java.lang.Object[]
        v2 = v8 + 1;
        v3 = v7.mSize; // int
        v3 -= v8;
        java.lang.System.arraycopy(v0, v2, v0, v8, v3);
        v0 = v7.mArray; // java.lang.Object[]
        v2 = v7.mSize; // int
        v3 = 0;
        v0[v0] = v3;
        return v1;
    }

    public androidx.transition.TransitionManager inflateTransitionManager(int p0, android.view.ViewGroup p1) {
        v3 = this;
        v4 = p0;
        v0 = 0;
        v1 = v3.mSize; // int
        v1 = v1 + -1;
        if (v1 < 0) goto L_0038;
        v2 = v3.mArray; // java.lang.Object[]
        v2 = v0[v2];
        // interface: java.util.Collection.contains -> boolean
        result = java.util.Collection.contains(v4, v2);
        v2 = result;
        if (v2 != null) goto L_0032;
        // virtual: androidx.collection.ArraySet.removeAt -> java.lang.Object
        result = androidx.collection.ArraySet.removeAt(v3, v1);
        v0 = 1;
        v1 = v1 + -1;
        goto L_0012;
        return v0;
    }

    public void loadTransition(android.util.AttributeSet p0, org.xmlpull.v1.XmlPullParser p1, android.view.ViewGroup p2, androidx.transition.TransitionManager p3) {
        v1 = this;
        v0 = v1.mSize; // int
        return v0;
    }

    public void ArraySet() {
        v4 = this;
        v0 = v4.mSize; // int
        v1 = new java.lang.Object[v0];
        v2 = v4.mArray; // java.lang.Object[]
        v3 = 0;
        java.lang.System.arraycopy(v2, v3, v1, v3, v0);
        return v1;
    }

    public void onTransitionCancel(androidx.transition.Transition p0) {
        v3 = this;
        v4 = p0;
        v0 = v4.length;
        v1 = v3.mSize; // int
        if (v0 >= v1) goto L_003a;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v4);
        v0 = result;
        // virtual: java.lang.Class.getComponentType -> java.lang.Class
        result = java.lang.Class.getComponentType(v0);
        v0 = result;
        v1 = v3.mSize; // int
        // static: java.lang.reflect.Array.newInstance -> java.lang.Object
        result = java.lang.reflect.Array.newInstance(v0, v1);
        v0 = result;
        v0 = (java.lang.Object[]) v0;
        v0 = (java.lang.Object[]) v0;
        v4 = v0;
        v0 = v3.mArray; // java.lang.Object[]
        v1 = v3.mSize; // int
        v2 = 0;
        java.lang.System.arraycopy(v0, v2, v4, v2, v1);
        v0 = v4.length;
        v1 = v3.mSize; // int
        if (v0 <= v1) goto L_005a;
        v0 = 0;
        v0[v4] = v0;
        return v4;
    }

    public void onTransitionEnd(androidx.transition.Transition p0) {
        v4 = this;
        // virtual: androidx.collection.ArraySet.isEmpty -> boolean
        result = androidx.collection.ArraySet.isEmpty(v4);
        v0 = result;
        if (v0 == null) goto L_0018;
        v0 = "{}";
        return v0;
        v0 = new java.lang.StringBuilder();
        v1 = v4.mSize; // int
        v1 = v1 * 14;
        v0 = /* new java.lang.StringBuilder(v1); */ java.lang.StringBuilder.<init>(v0, v1);
        v1 = 123;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = 0;
        v2 = v4.mSize; // int
        if (v1 >= v2) goto L_0074;
        if (v1 <= 0) goto L_004e;
        v2 = ", ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.collection.ArraySet.valueAt -> java.lang.Object
        result = androidx.collection.ArraySet.valueAt(v4, v1);
        v2 = result;
        if (v2 == v4) goto L_0062;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        goto L_006e;
        v3 = "(this Set)";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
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

    public void onTransitionPause(androidx.transition.Transition p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mArray; // java.lang.Object[]
        v0 = v0[v0];
        return v0;
    }

}
