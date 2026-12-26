package androidx.collection;

// Decompiled from: Landroidx/collection/SimpleArrayMap;
public class SimpleArrayMap {

    // --- Static Fields ---
    private static final int BASE_SIZE;
    private static final int CACHE_SIZE;
    private static final boolean CONCURRENT_MODIFICATION_EXCEPTIONS;
    private static final boolean DEBUG;
    private static java.lang.String TAG;
    static java.lang.Object[] mBaseCache;
    static int mBaseCacheSize;
    static java.lang.Object[] mTwiceBaseCache;
    static int mTwiceBaseCacheSize;

    // --- Instance Fields ---
     java.lang.Object[] mArray;
     int[] mHashes;
     int mSize;

    static {
        v0 = "ArrayMap";
        androidx.collection.SimpleArrayMap.TAG = v0; // static java.lang.String
        return;
    }

    public void SimpleArrayMap() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = androidx.collection.ContainerHelpers.EMPTY_INTS; // static int[]
        v1.mHashes = v0; // int[]
        v0 = androidx.collection.ContainerHelpers.EMPTY_OBJECTS; // static java.lang.Object[]
        v1.mArray = v0; // java.lang.Object[]
        v0 = 0;
        v1.mSize = v0; // int
        return;
    }

    public void SimpleArrayMap(int p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        if (v2 != null) goto L_0024;
        v0 = androidx.collection.ContainerHelpers.EMPTY_INTS; // static int[]
        v1.mHashes = v0; // int[]
        v0 = androidx.collection.ContainerHelpers.EMPTY_OBJECTS; // static java.lang.Object[]
        v1.mArray = v0; // java.lang.Object[]
        goto L_002a;
        androidx.collection.SimpleArrayMap.allocArrays(v1, v2);
        v0 = 0;
        v1.mSize = v0; // int
        return;
    }

    public void SimpleArrayMap(androidx.collection.SimpleArrayMap p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new androidx.collection.SimpleArrayMap(); */ androidx.collection.SimpleArrayMap.<init>(v0);
        if (v1 == null) goto L_0018;
        androidx.collection.SimpleArrayMap.putAll(v0, v1);
        return;
    }

    private void allocArrays(int p0) {
        v6 = this;
        v7 = p0;
        v0 = 0;
        v1 = 0;
        v2 = 1;
        v3 = 8;
        if (v7 != v3) goto L_006a;
        v3 = androidx.collection.ArrayMap.class;
        synchronized (v3) {
        v4 = androidx.collection.SimpleArrayMap.mTwiceBaseCache; // static java.lang.Object[]
        if (v4 == null) goto L_0060;
        v6.mArray = v4; // java.lang.Object[]
        v5 = v0[v4];
        v5 = (java.lang.Object[]) v0;
        v5 = (java.lang.Object[]) v0;
        androidx.collection.SimpleArrayMap.mTwiceBaseCache = v5; // static java.lang.Object[]
        v5 = v0[v4];
        v5 = (int[]) v0;
        v5 = (int[]) v0;
        v6.mHashes = v5; // int[]
        v0[v4] = v0;
        v0[v4] = v0;
        v0 = androidx.collection.SimpleArrayMap.mTwiceBaseCacheSize; // static int
        v0 -= v2;
        androidx.collection.SimpleArrayMap.mTwiceBaseCacheSize = v0; // static int
        } // end synchronized v3
        return;
        } // end synchronized v3
        goto L_00c4;
        v0 = exception;
        } // end synchronized v3
        throw v0;
        v3 = 4;
        if (v7 != v3) goto L_00c4;
        v3 = androidx.collection.ArrayMap.class;
        synchronized (v3) {
        v4 = androidx.collection.SimpleArrayMap.mBaseCache; // static java.lang.Object[]
        if (v4 == null) goto L_00ba;
        v6.mArray = v4; // java.lang.Object[]
        v5 = v0[v4];
        v5 = (java.lang.Object[]) v0;
        v5 = (java.lang.Object[]) v0;
        androidx.collection.SimpleArrayMap.mBaseCache = v5; // static java.lang.Object[]
        v5 = v0[v4];
        v5 = (int[]) v0;
        v5 = (int[]) v0;
        v6.mHashes = v5; // int[]
        v0[v4] = v0;
        v0[v4] = v0;
        v0 = androidx.collection.SimpleArrayMap.mBaseCacheSize; // static int
        v0 -= v2;
        androidx.collection.SimpleArrayMap.mBaseCacheSize = v0; // static int
        } // end synchronized v3
        return;
        } // end synchronized v3
        goto L_00c4;
        v0 = exception;
        } // end synchronized v3
        throw v0;
        v0 = new int[v7];
        v6.mHashes = v0; // int[]
        v0 = v7 << 1;
        v0 = new java.lang.Object[v0];
        v6.mArray = v0; // java.lang.Object[]
        return;
    }

    private static int binarySearchHashes(int[] p0, int p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        // static: androidx.collection.ContainerHelpers.binarySearch -> int
        result = androidx.collection.ContainerHelpers.binarySearch(v2, v3, v4);
        v0 = result;
        return v0;
        v0 = exception;
        v1 = new java.util.ConcurrentModificationException();
        v1 = /* new java.util.ConcurrentModificationException(); */ java.util.ConcurrentModificationException.<init>(v1);
        throw v1;
    }

    private static void freeArrays(int[] p0, java.lang.Object[] p1, int p2) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v0 = v7.length;
        v1 = 0;
        v2 = 2;
        v3 = 0;
        v4 = 10;
        v5 = 1;
        v6 = 8;
        if (v0 != v6) goto L_0068;
        v0 = androidx.collection.ArrayMap.class;
        synchronized (v0) {
        v6 = androidx.collection.SimpleArrayMap.mTwiceBaseCacheSize; // static int
        if (v6 >= v4) goto L_005e;
        v4 = androidx.collection.SimpleArrayMap.mTwiceBaseCache; // static java.lang.Object[]
        v0[v8] = v4;
        v0[v8] = v7;
        v3 = v9 << 1;
        v3 -= v5;
        if (v3 < v2) goto L_0050;
        v0[v8] = v1;
        v3 = v3 + -1;
        goto L_0042;
        androidx.collection.SimpleArrayMap.mTwiceBaseCache = v8; // static java.lang.Object[]
        v1 = androidx.collection.SimpleArrayMap.mTwiceBaseCacheSize; // static int
        v1 += v5;
        androidx.collection.SimpleArrayMap.mTwiceBaseCacheSize = v1; // static int
        } // end synchronized v0
        goto L_00b6;
        v1 = exception;
        } // end synchronized v0
        throw v1;
        v0 = v7.length;
        v6 = 4;
        if (v0 != v6) goto L_00b6;
        v0 = androidx.collection.ArrayMap.class;
        synchronized (v0) {
        v6 = androidx.collection.SimpleArrayMap.mBaseCacheSize; // static int
        if (v6 >= v4) goto L_00ac;
        v4 = androidx.collection.SimpleArrayMap.mBaseCache; // static java.lang.Object[]
        v0[v8] = v4;
        v0[v8] = v7;
        v3 = v9 << 1;
        v3 -= v5;
        if (v3 < v2) goto L_009e;
        v0[v8] = v1;
        v3 = v3 + -1;
        goto L_0090;
        androidx.collection.SimpleArrayMap.mBaseCache = v8; // static java.lang.Object[]
        v1 = androidx.collection.SimpleArrayMap.mBaseCacheSize; // static int
        v1 += v5;
        androidx.collection.SimpleArrayMap.mBaseCacheSize = v1; // static int
        } // end synchronized v0
        goto L_00b6;
        v1 = exception;
        } // end synchronized v0
        throw v1;
        return;
    }

    public void invalidateSelf() {
        v4 = this;
        v0 = v4.mSize; // int
        if (v0 <= 0) goto L_0034;
        v0 = v4.mHashes; // int[]
        v1 = v4.mArray; // java.lang.Object[]
        v2 = v4.mSize; // int
        v3 = androidx.collection.ContainerHelpers.EMPTY_INTS; // static int[]
        v4.mHashes = v3; // int[]
        v3 = androidx.collection.ContainerHelpers.EMPTY_OBJECTS; // static java.lang.Object[]
        v4.mArray = v3; // java.lang.Object[]
        v3 = 0;
        v4.mSize = v3; // int
        androidx.collection.SimpleArrayMap.freeArrays(v0, v1, v2);
        v0 = v4.mSize; // int
        if (v0 > 0) goto L_003e;
        return;
        v0 = new java.util.ConcurrentModificationException();
        v0 = /* new java.util.ConcurrentModificationException(); */ java.util.ConcurrentModificationException.<init>(v0);
        throw v0;
    }

    public boolean isAutoMirrored() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.collection.SimpleArrayMap.indexOfKey -> int
        result = androidx.collection.SimpleArrayMap.indexOfKey(v1, v2);
        v0 = result;
        if (v0 < 0) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public boolean isRunning() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.collection.SimpleArrayMap.indexOfValue -> int
        result = androidx.collection.SimpleArrayMap.indexOfValue(v1, v2);
        v0 = result;
        if (v0 < 0) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public boolean isStateful() {
        v6 = this;
        v7 = v12;
        v0 = v6.mSize; // int
        v1 = v6.mHashes; // int[]
        v1 = v1.length;
        if (v1 >= v7) goto L_004c;
        v1 = v6.mHashes; // int[]
        v2 = v6.mArray; // java.lang.Object[]
        androidx.collection.SimpleArrayMap.allocArrays(v6, v7);
        v3 = v6.mSize; // int
        if (v3 <= 0) goto L_0046;
        v3 = v6.mHashes; // int[]
        v4 = 0;
        java.lang.System.arraycopy(v1, v4, v3, v4, v0);
        v3 = v6.mArray; // java.lang.Object[]
        v5 = v0 << 1;
        java.lang.System.arraycopy(v2, v4, v3, v4, v5);
        androidx.collection.SimpleArrayMap.freeArrays(v1, v2, v0);
        v1 = v6.mSize; // int
        if (v1 != v0) goto L_0056;
        return;
        v1 = new java.util.ConcurrentModificationException();
        v1 = /* new java.util.ConcurrentModificationException(); */ java.util.ConcurrentModificationException.<init>(v1);
        throw v1;
    }

    public void jumpToCurrentState() {
        v8 = this;
        v9 = v14;
        v0 = 1;
        if (v8 != v9) goto L_0010;
        return v0;
        v1 = (v9 instanceof androidx.collection.SimpleArrayMap) ? 1 : 0;
        v2 = 0;
        if (v1 == null) goto L_008e;
        v1 = v9;
        v1 = (androidx.collection.SimpleArrayMap) v0;
        // virtual: androidx.collection.SimpleArrayMap.size -> int
        result = androidx.collection.SimpleArrayMap.size(v8);
        v3 = result;
        // virtual: androidx.collection.SimpleArrayMap.size -> int
        result = androidx.collection.SimpleArrayMap.size(v1);
        v4 = result;
        if (v3 == v4) goto L_0036;
        return v2;
        v3 = 0;
        v4 = v8.mSize; // int
        if (v3 >= v4) goto L_0082;
        // virtual: androidx.collection.SimpleArrayMap.keyAt -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.keyAt(v8, v3);
        v4 = result;
        // virtual: androidx.collection.SimpleArrayMap.valueAt -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.valueAt(v8, v3);
        v5 = result;
        // virtual: androidx.collection.SimpleArrayMap.get -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.get(v1, v4);
        v6 = result;
        if (v5 != null) goto L_006e;
        if (v6 != null) goto L_006c;
        // virtual: androidx.collection.SimpleArrayMap.containsKey -> boolean
        result = androidx.collection.SimpleArrayMap.containsKey(v1, v4);
        v7 = result;
        if (v7 != null) goto L_007c;
        return v2;
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v5, v6);
        v7 = result;
        if (v7 != null) goto L_007c;
        return v2;
        v3 = v3 + 1;
        goto L_0038;
        return v0;
        v0 = exception;
        return v2;
        v0 = exception;
        return v2;
        v1 = (v9 instanceof java.util.Map) ? 1 : 0;
        if (v1 == null) goto L_010a;
        v1 = v9;
        v1 = (java.util.Map) v0;
        // virtual: androidx.collection.SimpleArrayMap.size -> int
        result = androidx.collection.SimpleArrayMap.size(v8);
        v3 = result;
        // interface: java.util.Map.size -> int
        result = java.util.Map.size(v1);
        v4 = result;
        if (v3 == v4) goto L_00b2;
        return v2;
        v3 = 0;
        v4 = v8.mSize; // int
        if (v3 >= v4) goto L_00fe;
        // virtual: androidx.collection.SimpleArrayMap.keyAt -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.keyAt(v8, v3);
        v4 = result;
        // virtual: androidx.collection.SimpleArrayMap.valueAt -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.valueAt(v8, v3);
        v5 = result;
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v1, v4);
        v6 = result;
        if (v5 != null) goto L_00ea;
        if (v6 != null) goto L_00e8;
        // interface: java.util.Map.containsKey -> boolean
        result = java.util.Map.containsKey(v1, v4);
        v7 = result;
        if (v7 != null) goto L_00f8;
        return v2;
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v5, v6);
        v7 = result;
        if (v7 != null) goto L_00f8;
        return v2;
        v3 = v3 + 1;
        goto L_00b4;
        return v0;
        v0 = exception;
        return v2;
        v0 = exception;
        return v2;
        return v2;
    }

    public void onBoundsChange(android.graphics.Rect p0) {
        v3 = this;
        v4 = p0;
        // virtual: androidx.collection.SimpleArrayMap.indexOfKey -> int
        result = androidx.collection.SimpleArrayMap.indexOfKey(v3, v4);
        v0 = result;
        if (v0 < 0) goto L_0026;
        v1 = v3.mArray; // java.lang.Object[]
        v2 = v0 << 1;
        v2 = v2 + 1;
        v1 = v0[v1];
        goto L_0028;
        v1 = 0;
        return v1;
    }

    public boolean onLevelChange(int p0) {
        v9 = this;
        v0 = v9.mHashes; // int[]
        v1 = v9.mArray; // java.lang.Object[]
        v2 = 0;
        v3 = 0;
        v4 = 1;
        v5 = v9.mSize; // int
        if (v3 >= v5) goto L_0040;
        v6 = v0[v1];
        v7 = v0[v0];
        if (v6 != null) goto L_002a;
        v8 = 0;
        goto L_0032;
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v6);
        v8 = result;
        v7 ^= v8;
        v2 += v7;
        v3 = v3 + 1;
        v4 = v4 + 2;
        goto L_0016;
        return v2;
    }

     boolean onStateChange(int[] p0) {
        v6 = this;
        v7 = p0;
        v8 = v14;
        v0 = v6.mSize; // int
        if (v0 != null) goto L_0018;
        v1 = -1;
        return v1;
        v1 = v6.mHashes; // int[]
        // static: androidx.collection.SimpleArrayMap.binarySearchHashes -> int
        result = androidx.collection.SimpleArrayMap.binarySearchHashes(v1, v0, v8);
        v1 = result;
        if (v1 >= 0) goto L_002a;
        return v1;
        v2 = v6.mArray; // java.lang.Object[]
        v3 = v1 << 1;
        v2 = v0[v2];
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v7, v2);
        v2 = result;
        if (v2 == null) goto L_0044;
        return v1;
        v2 = v1 + 1;
        if (v2 >= v0) goto L_0078;
        v3 = v6.mHashes; // int[]
        v3 = v0[v3];
        if (v3 != v8) goto L_0078;
        v3 = v6.mArray; // java.lang.Object[]
        v4 = v2 << 1;
        v3 = v0[v3];
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v7, v3);
        v3 = result;
        if (v3 == null) goto L_0072;
        return v2;
        v2 = v2 + 1;
        goto L_0048;
        v3 = v1 + -1;
        if (v3 < 0) goto L_00ac;
        v4 = v6.mHashes; // int[]
        v4 = v0[v4];
        if (v4 != v8) goto L_00ac;
        v4 = v6.mArray; // java.lang.Object[]
        v5 = v3 << 1;
        v4 = v0[v4];
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v7, v4);
        v4 = result;
        if (v4 == null) goto L_00a6;
        return v3;
        v3 = v3 + -1;
        goto L_007c;
        v3 = ~v2;
        return v3;
    }

    public void registerAnimationCallback(android.graphics.drawable.Drawable p0, androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback p1) {
        v1 = this;
        v2 = p0;
        if (v2 != null) goto L_0016;
        // virtual: androidx.collection.SimpleArrayMap.indexOfNull -> int
        result = androidx.collection.SimpleArrayMap.indexOfNull(v1);
        v0 = result;
        goto L_0026;
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v2);
        v0 = result;
        // virtual: androidx.collection.SimpleArrayMap.indexOf -> int
        result = androidx.collection.SimpleArrayMap.indexOf(v1, v2, v0);
        v0 = result;
        return v0;
    }

     void registerAnimationCallback(androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback p0) {
        v6 = this;
        v0 = v6.mSize; // int
        if (v0 != null) goto L_0010;
        v1 = -1;
        return v1;
        v1 = v6.mHashes; // int[]
        v2 = 0;
        // static: androidx.collection.SimpleArrayMap.binarySearchHashes -> int
        result = androidx.collection.SimpleArrayMap.binarySearchHashes(v1, v0, v2);
        v1 = result;
        if (v1 >= 0) goto L_0024;
        return v1;
        v2 = v6.mArray; // java.lang.Object[]
        v3 = v1 << 1;
        v2 = v0[v2];
        if (v2 != null) goto L_0036;
        return v1;
        v2 = v1 + 1;
        if (v2 >= v0) goto L_0062;
        v3 = v6.mHashes; // int[]
        v3 = v0[v3];
        if (v3 != null) goto L_0062;
        v3 = v6.mArray; // java.lang.Object[]
        v4 = v2 << 1;
        v3 = v0[v3];
        if (v3 != null) goto L_005c;
        return v2;
        v2 = v2 + 1;
        goto L_003a;
        v3 = v1 + -1;
        if (v3 < 0) goto L_008e;
        v4 = v6.mHashes; // int[]
        v4 = v0[v4];
        if (v4 != null) goto L_008e;
        v4 = v6.mArray; // java.lang.Object[]
        v5 = v3 << 1;
        v4 = v0[v4];
        if (v4 != null) goto L_0088;
        return v3;
        v3 = v3 + -1;
        goto L_0066;
        v3 = ~v2;
        return v3;
    }

     void registerPlatformCallback(android.graphics.drawable.AnimatedVectorDrawable p0, androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback p1) {
        v4 = this;
        v5 = p0;
        v0 = v4.mSize; // int
        v0 = v0 * 2;
        v1 = v4.mArray; // java.lang.Object[]
        if (v5 != null) goto L_0034;
        v2 = 1;
        if (v2 >= v0) goto L_0032;
        v3 = v0[v1];
        if (v3 != null) goto L_002c;
        v3 = v2 >> 1;
        return v3;
        v2 = v2 + 2;
        goto L_001a;
        goto L_0056;
        v2 = 1;
        if (v2 >= v0) goto L_0056;
        v3 = v0[v1];
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v5, v3);
        v3 = result;
        if (v3 == null) goto L_0050;
        v3 = v2 >> 1;
        return v3;
        v2 = v2 + 2;
        goto L_0036;
        v2 = -1;
        return v2;
    }

    public void removeAnimatorSetListener() {
        v1 = this;
        v0 = v1.mSize; // int
        if (v0 > 0) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

    public void scheduleSelf(java.lang.Runnable p0, long p1) {
        v2 = this;
        v3 = p0;
        v0 = v2.mArray; // java.lang.Object[]
        v1 = v3 << 1;
        v0 = v0[v0];
        return v0;
    }

    public void setAlpha(int p0) {
        v9 = this;
        v10 = p0;
        v11 = v17;
        v0 = v9.mSize; // int
        if (v10 != null) goto L_0020;
        v1 = 0;
        // virtual: androidx.collection.SimpleArrayMap.indexOfNull -> int
        result = androidx.collection.SimpleArrayMap.indexOfNull(v9);
        v2 = result;
        goto L_0030;
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v10);
        v1 = result;
        // virtual: androidx.collection.SimpleArrayMap.indexOf -> int
        result = androidx.collection.SimpleArrayMap.indexOf(v9, v10, v1);
        v2 = result;
        if (v2 < 0) goto L_004a;
        v3 = v2 << 1;
        v3 = v3 + 1;
        v2 = v9.mArray; // java.lang.Object[]
        v4 = v0[v2];
        v0[v2] = v11;
        return v4;
        v2 = ~v2;
        v3 = v9.mHashes; // int[]
        v3 = v3.length;
        if (v0 < v3) goto L_00ba;
        v3 = 4;
        v4 = 8;
        if (v0 < v4) goto L_0068;
        v3 = v0 >> 1;
        v3 += v0;
        goto L_0070;
        if (v0 < v3) goto L_0070;
        v3 = 8;
        v4 = v9.mHashes; // int[]
        v5 = v9.mArray; // java.lang.Object[]
        androidx.collection.SimpleArrayMap.allocArrays(v9, v3);
        v6 = v9.mSize; // int
        if (v0 != v6) goto L_00ae;
        v6 = v9.mHashes; // int[]
        v7 = v6.length;
        if (v7 <= 0) goto L_00a6;
        v7 = v4.length;
        v8 = 0;
        java.lang.System.arraycopy(v4, v8, v6, v8, v7);
        v6 = v9.mArray; // java.lang.Object[]
        v7 = v5.length;
        java.lang.System.arraycopy(v5, v8, v6, v8, v7);
        androidx.collection.SimpleArrayMap.freeArrays(v4, v5, v0);
        goto L_00ba;
        v6 = new java.util.ConcurrentModificationException();
        v6 = /* new java.util.ConcurrentModificationException(); */ java.util.ConcurrentModificationException.<init>(v6);
        throw v6;
        if (v2 >= v0) goto L_00f0;
        v3 = v9.mHashes; // int[]
        v4 = v2 + 1;
        v5 = v0 - v2;
        java.lang.System.arraycopy(v3, v2, v3, v4, v5);
        v3 = v9.mArray; // java.lang.Object[]
        v4 = v2 << 1;
        v5 = v2 + 1;
        v5 = v5 << 1;
        v6 = v9.mSize; // int
        v6 -= v2;
        v6 = v6 << 1;
        java.lang.System.arraycopy(v3, v4, v3, v5, v6);
        v3 = v9.mSize; // int
        if (v0 != v3) goto L_012a;
        v4 = v9.mHashes; // int[]
        v5 = v4.length;
        if (v2 >= v5) goto L_012a;
        v0[v4] = v1;
        v4 = v9.mArray; // java.lang.Object[]
        v5 = v2 << 1;
        v0[v4] = v10;
        v5 = v2 << 1;
        v5 = v5 + 1;
        v0[v4] = v11;
        v3 = v3 + 1;
        v9.mSize = v3; // int
        v3 = 0;
        return v3;
        v3 = new java.util.ConcurrentModificationException();
        v3 = /* new java.util.ConcurrentModificationException(); */ java.util.ConcurrentModificationException.<init>(v3);
        throw v3;
    }

    public void setAutoMirrored(boolean p0) {
        v5 = this;
        v6 = p0;
        v0 = v6.mSize; // int
        v1 = v5.mSize; // int
        v1 += v0;
        androidx.collection.SimpleArrayMap.ensureCapacity(v5, v1);
        v1 = v5.mSize; // int
        if (v1 != null) goto L_004c;
        if (v0 <= 0) goto L_006e;
        v1 = v6.mHashes; // int[]
        v2 = v5.mHashes; // int[]
        v3 = 0;
        java.lang.System.arraycopy(v1, v3, v2, v3, v0);
        v1 = v6.mArray; // java.lang.Object[]
        v2 = v5.mArray; // java.lang.Object[]
        v4 = v0 << 1;
        java.lang.System.arraycopy(v1, v3, v2, v3, v4);
        v5.mSize = v0; // int
        goto L_006e;
        v1 = 0;
        if (v1 >= v0) goto L_006e;
        // virtual: androidx.collection.SimpleArrayMap.keyAt -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.keyAt(v6, v1);
        v2 = result;
        // virtual: androidx.collection.SimpleArrayMap.valueAt -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.valueAt(v6, v1);
        v3 = result;
        // virtual: androidx.collection.SimpleArrayMap.put -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.put(v5, v2, v3);
        v1 = v1 + 1;
        goto L_004e;
        return;
    }

    public void setChangingConfigurations(int p0) {
        v2 = this;
        v3 = p0;
        // virtual: androidx.collection.SimpleArrayMap.indexOfKey -> int
        result = androidx.collection.SimpleArrayMap.indexOfKey(v2, v3);
        v0 = result;
        if (v0 < 0) goto L_001e;
        // virtual: androidx.collection.SimpleArrayMap.removeAt -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.removeAt(v2, v0);
        v1 = result;
        return v1;
        v1 = 0;
        return v1;
    }

    public void setColorFilter(int p0, android.graphics.PorterDuff$Mode p1) {
        v11 = this;
        v12 = p0;
        v0 = v11.mArray; // java.lang.Object[]
        v1 = v12 << 1;
        v2 = 1;
        v1 += v2;
        v1 = v0[v0];
        v3 = v11.mSize; // int
        if (v3 > v2) goto L_0040;
        v2 = v11.mHashes; // int[]
        androidx.collection.SimpleArrayMap.freeArrays(v2, v0, v3);
        v0 = androidx.collection.ContainerHelpers.EMPTY_INTS; // static int[]
        v11.mHashes = v0; // int[]
        v0 = androidx.collection.ContainerHelpers.EMPTY_OBJECTS; // static java.lang.Object[]
        v11.mArray = v0; // java.lang.Object[]
        v0 = 0;
        goto L_0126;
        v0 = v3 + -1;
        v4 = v11.mHashes; // int[]
        v5 = v4.length;
        v6 = 8;
        if (v5 <= v6) goto L_00e2;
        v5 = v11.mSize; // int
        v7 = v4.length;
        v7 = v7 / 3;
        if (v5 >= v7) goto L_00e2;
        if (v3 <= v6) goto L_006c;
        v4 = v3 >> 1;
        v6 = v3 + v4;
        v4 = v6;
        v5 = v11.mHashes; // int[]
        v6 = v11.mArray; // java.lang.Object[]
        androidx.collection.SimpleArrayMap.allocArrays(v11, v4);
        v7 = v11.mSize; // int
        if (v3 != v7) goto L_00d6;
        if (v12 <= 0) goto L_00a2;
        v7 = v11.mHashes; // int[]
        v8 = 0;
        java.lang.System.arraycopy(v5, v8, v7, v8, v12);
        v7 = v11.mArray; // java.lang.Object[]
        v9 = v12 << 1;
        java.lang.System.arraycopy(v6, v8, v7, v8, v9);
        if (v12 >= v0) goto L_00d4;
        v7 = v12 + 1;
        v8 = v11.mHashes; // int[]
        v9 = v0 - v12;
        java.lang.System.arraycopy(v5, v7, v8, v12, v9);
        v7 = v12 + 1;
        v7 <<= v2;
        v8 = v11.mArray; // java.lang.Object[]
        v9 = v12 << 1;
        v10 = v0 - v12;
        v2 = v10 << 1;
        java.lang.System.arraycopy(v6, v7, v8, v9, v2);
        goto L_0126;
        v2 = new java.util.ConcurrentModificationException();
        v2 = /* new java.util.ConcurrentModificationException(); */ java.util.ConcurrentModificationException.<init>(v2);
        throw v2;
        if (v12 >= v0) goto L_010e;
        v5 = v12 + 1;
        v6 = v0 - v12;
        java.lang.System.arraycopy(v4, v5, v4, v12, v6);
        v4 = v11.mArray; // java.lang.Object[]
        v5 = v12 + 1;
        v5 <<= v2;
        v6 = v12 << 1;
        v7 = v0 - v12;
        v7 <<= v2;
        java.lang.System.arraycopy(v4, v5, v4, v6, v7);
        v4 = v11.mArray; // java.lang.Object[]
        v5 = v0 << 1;
        v6 = 0;
        v0[v4] = v6;
        v5 = v0 << 1;
        v5 += v2;
        v0[v4] = v6;
        v2 = v11.mSize; // int
        if (v3 != v2) goto L_0134;
        v11.mSize = v0; // int
        return v1;
        v2 = new java.util.ConcurrentModificationException();
        v2 = /* new java.util.ConcurrentModificationException(); */ java.util.ConcurrentModificationException.<init>(v2);
        throw v2;
    }

    public void setColorFilter(android.graphics.ColorFilter p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = v3 << 1;
        v0 = v0 + 1;
        v3 = v2.mArray; // java.lang.Object[]
        v1 = v0[v3];
        v0[v3] = v4;
        return v1;
    }

    public void setFilterBitmap(boolean p0) {
        v1 = this;
        v0 = v1.mSize; // int
        return v0;
    }

    public void setHotspot(float p0, float p1) {
        v5 = this;
        // virtual: androidx.collection.SimpleArrayMap.isEmpty -> boolean
        result = androidx.collection.SimpleArrayMap.isEmpty(v5);
        v0 = result;
        if (v0 == null) goto L_0018;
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
        if (v1 >= v2) goto L_0098;
        if (v1 <= 0) goto L_004e;
        v2 = ", ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: androidx.collection.SimpleArrayMap.keyAt -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.keyAt(v5, v1);
        v2 = result;
        v3 = "(this Map)";
        if (v2 == v5) goto L_0068;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        goto L_006e;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        v4 = 61;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v4);
        // virtual: androidx.collection.SimpleArrayMap.valueAt -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.valueAt(v5, v1);
        v4 = result;
        if (v4 == v5) goto L_008c;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v4);
        goto L_0092;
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

    public void setHotspotBounds(int p0, int p1, int p2, int p3) {
        v2 = this;
        v3 = p0;
        v0 = v2.mArray; // java.lang.Object[]
        v1 = v3 << 1;
        v1 = v1 + 1;
        v0 = v0[v0];
        return v0;
    }

}
