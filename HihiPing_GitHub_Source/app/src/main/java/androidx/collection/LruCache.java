package androidx.collection;

// Decompiled from: Landroidx/collection/LruCache;
public class LruCache {


    // --- Instance Fields ---
    private int createCount;
    private int evictionCount;
    private int hitCount;
    private final java.util.LinkedHashMap map;
    private int maxSize;
    private int missCount;
    private int putCount;
    private int size;

    public void LruCache(int p0) {
        v4 = this;
        v5 = p0;
        v4 = /* new java.lang.Object(); */ java.lang.Object.<init>(v4);
        if (v5 <= 0) goto L_002e;
        v4.maxSize = v5; // int
        v0 = new java.util.LinkedHashMap();
        v1 = 0;
        v2 = 0.75f; // 0x3f400000
        v3 = 1;
        v0 = /* new java.util.LinkedHashMap(v1, v2, v3); */ java.util.LinkedHashMap.<init>(v0, v1, v2, v3);
        v4.map = v0; // java.util.LinkedHashMap
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "maxSize <= 0";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    private int safeSizeOf(java.lang.Object p0, java.lang.Object p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        // virtual: androidx.collection.LruCache.sizeOf -> int
        result = androidx.collection.LruCache.sizeOf(v4, v5, v6);
        v0 = result;
        if (v0 < 0) goto L_001a;
        return v0;
        v1 = new java.lang.IllegalStateException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Negative size: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v5);
        v3 = "=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
    }

    protected int getChildCount() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        return v0;
    }

    public final void getOffset(int[] p0) {
        v1 = this;
        synchronized (v1) {
        v0 = v1.createCount; // int
        } // end synchronized v1
        return v0;
        v0 = exception;
        } // end synchronized v1
        throw v0;
    }

    protected void invalidate(android.graphics.Rect p0) {
        v0 = this;
        v1 = p0;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        return;
    }

    public final void invalidateChildFast(android.view.View p0, android.graphics.Rect p1) {
        v1 = this;
        v0 = -1;
        androidx.collection.LruCache.trimToSize(v1, v0);
        return;
    }

    public final android.view.ViewParent invalidateChildInParent(int[] p0, android.graphics.Rect p1) {
        v1 = this;
        synchronized (v1) {
        v0 = v1.evictionCount; // int
        } // end synchronized v1
        return v0;
        v0 = exception;
        } // end synchronized v1
        throw v0;
    }

    public final android.view.ViewParent invalidateChildInParentFast(int p0, int p1, android.graphics.Rect p2) {
        v5 = this;
        v6 = p0;
        if (v6 == null) goto L_00bc;
        synchronized (v5) {
        v0 = 0;
        v1 = v5.map; // java.util.LinkedHashMap
        // virtual: java.util.LinkedHashMap.get -> java.lang.Object
        result = java.util.LinkedHashMap.get(v1, v6);
        v1 = result;
        if (v1 == null) goto L_0030;
        v0 = v5.hitCount; // int
        v0 = v0 + 1;
        v5.hitCount = v0; // int
        } // end synchronized v5
        return v1;
        v2 = v5.missCount; // int
        v2 = v2 + 1;
        v5.missCount = v2; // int
        } // end synchronized v5
        // virtual: androidx.collection.LruCache.create -> java.lang.Object
        result = androidx.collection.LruCache.create(v5, v6);
        v2 = result;
        if (v2 != null) goto L_004c;
        return v0;
        synchronized (v5) {
        v0 = v5.createCount; // int
        v0 = v0 + 1;
        v5.createCount = v0; // int
        v0 = v5.map; // java.util.LinkedHashMap
        // virtual: java.util.LinkedHashMap.put -> java.lang.Object
        result = java.util.LinkedHashMap.put(v0, v6, v2);
        v0 = result;
        v1 = v0;
        if (v1 == null) goto L_0078;
        v0 = v5.map; // java.util.LinkedHashMap
        // virtual: java.util.LinkedHashMap.put -> java.lang.Object
        result = java.util.LinkedHashMap.put(v0, v6, v1);
        goto L_008a;
        v0 = v5.size; // int
        // direct: androidx.collection.LruCache.safeSizeOf -> int
        result = androidx.collection.LruCache.safeSizeOf(v5, v6, v2);
        v3 = result;
        v0 += v3;
        v5.size = v0; // int
        } // end synchronized v5
        if (v1 == null) goto L_009a;
        v0 = 0;
        androidx.collection.LruCache.entryRemoved(v5, v0, v6, v2, v1);
        return v1;
        v0 = v5.maxSize; // int
        androidx.collection.LruCache.trimToSize(v5, v0);
        return v2;
        v0 = exception;
        } // end synchronized v5
        throw v0;
        v1 = exception;
        v4 = v1;
        v1 = v0;
        v0 = v4;
        } // end synchronized v5
        throw v0;
        v0 = exception;
        goto L_00b4;
        v0 = new java.lang.NullPointerException();
        v1 = "key == null";
        v0 = /* new java.lang.NullPointerException(v1); */ java.lang.NullPointerException.<init>(v0, v1);
        throw v0;
    }

    public final void invalidateDrawable(android.graphics.drawable.Drawable p0) {
        v1 = this;
        synchronized (v1) {
        v0 = v1.hitCount; // int
        } // end synchronized v1
        return v0;
        v0 = exception;
        } // end synchronized v1
        throw v0;
    }

    public final boolean isEmpty() {
        v1 = this;
        synchronized (v1) {
        v0 = v1.maxSize; // int
        } // end synchronized v1
        return v0;
        v0 = exception;
        } // end synchronized v1
        throw v0;
    }

    public final void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
        v1 = this;
        synchronized (v1) {
        v0 = v1.missCount; // int
        } // end synchronized v1
        return v0;
        v0 = exception;
        } // end synchronized v1
        throw v0;
    }

    public final void remove(android.graphics.drawable.Drawable p0) {
        v3 = this;
        v4 = p0;
        v5 = v11;
        if (v4 == null) goto L_007c;
        if (v5 == null) goto L_007c;
        synchronized (v3) {
        v0 = 0;
        v1 = v3.putCount; // int
        v1 = v1 + 1;
        v3.putCount = v1; // int
        v1 = v3.size; // int
        // direct: androidx.collection.LruCache.safeSizeOf -> int
        result = androidx.collection.LruCache.safeSizeOf(v3, v4, v5);
        v2 = result;
        v1 += v2;
        v3.size = v1; // int
        v1 = v3.map; // java.util.LinkedHashMap
        // virtual: java.util.LinkedHashMap.put -> java.lang.Object
        result = java.util.LinkedHashMap.put(v1, v4, v5);
        v0 = result;
        if (v0 == null) goto L_0058;
        v1 = v3.size; // int
        // direct: androidx.collection.LruCache.safeSizeOf -> int
        result = androidx.collection.LruCache.safeSizeOf(v3, v4, v0);
        v2 = result;
        v1 -= v2;
        v3.size = v1; // int
        } // end synchronized v3
        if (v0 == null) goto L_0066;
        v1 = 0;
        androidx.collection.LruCache.entryRemoved(v3, v1, v4, v0, v5);
        v1 = v3.maxSize; // int
        androidx.collection.LruCache.trimToSize(v3, v1);
        return v0;
        v1 = exception;
        } // end synchronized v3
        throw v1;
        v1 = exception;
        goto L_0074;
        v0 = new java.lang.NullPointerException();
        v1 = "key == null || value == null";
        v0 = /* new java.lang.NullPointerException(v1); */ java.lang.NullPointerException.<init>(v0, v1);
        throw v0;
    }

    public final void remove(android.view.View p0) {
        v1 = this;
        synchronized (v1) {
        v0 = v1.putCount; // int
        } // end synchronized v1
        return v0;
        v0 = exception;
        } // end synchronized v1
        throw v0;
    }

    public final void removeAllViews() {
        v5 = this;
        v6 = v11;
        if (v6 == null) goto L_0052;
        synchronized (v5) {
        v0 = 0;
        v1 = v5.map; // java.util.LinkedHashMap
        // virtual: java.util.LinkedHashMap.remove -> java.lang.Object
        result = java.util.LinkedHashMap.remove(v1, v6);
        v1 = result;
        if (v1 == null) goto L_0032;
        v2 = v5.size; // int
        // direct: androidx.collection.LruCache.safeSizeOf -> int
        result = androidx.collection.LruCache.safeSizeOf(v5, v6, v1);
        v3 = result;
        v2 -= v3;
        v5.size = v2; // int
        } // end synchronized v5
        if (v1 == null) goto L_0040;
        v2 = 0;
        androidx.collection.LruCache.entryRemoved(v5, v2, v6, v1, v0);
        return v1;
        v1 = exception;
        v4 = v1;
        v1 = v0;
        v0 = v4;
        } // end synchronized v5
        throw v0;
        v0 = exception;
        goto L_004a;
        v0 = new java.lang.NullPointerException();
        v1 = "key == null";
        v0 = /* new java.lang.NullPointerException(v1); */ java.lang.NullPointerException.<init>(v0, v1);
        throw v0;
    }

    public void setBottom(int p0) {
        v2 = this;
        v3 = p0;
        if (v3 <= 0) goto L_0022;
        synchronized (v2) {
        v2.maxSize = v3; // int
        } // end synchronized v2
        androidx.collection.LruCache.trimToSize(v2, v3);
        return;
        v0 = exception;
        } // end synchronized v2
        throw v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "maxSize <= 0";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public final boolean verifyDrawable(android.graphics.drawable.Drawable p0) {
        v1 = this;
        synchronized (v1) {
        v0 = v1.size; // int
        } // end synchronized v1
        return v0;
        v0 = exception;
        } // end synchronized v1
        throw v0;
    }

    protected void LruCache() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 1;
        return v0;
    }

    public final void LruCache(android.content.Context p0, android.view.ViewGroup p1, android.view.View p2) {
        v2 = this;
        synchronized (v2) {
        v0 = new java.util.LinkedHashMap();
        v1 = v2.map; // java.util.LinkedHashMap
        v0 = /* new java.util.LinkedHashMap(v1); */ java.util.LinkedHashMap.<init>(v0, v1);
        } // end synchronized v2
        return v0;
        v0 = exception;
        } // end synchronized v2
        throw v0;
    }

    public final void add(android.graphics.drawable.Drawable p0) {
        v7 = this;
        synchronized (v7) {
        v0 = v7.hitCount; // int
        v1 = v7.missCount; // int
        v1 += v0;
        v2 = 0;
        if (v1 == null) goto L_001e;
        v0 = v0 * 100;
        v0 /= v1;
        goto L_0020;
        v0 = 0;
        v3 = java.util.Locale.US; // static java.util.Locale
        v4 = "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]";
        v5 = 4;
        v5 = new java.lang.Object[v5];
        v6 = v7.maxSize; // int
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v6);
        v6 = result;
        v0[v5] = v6;
        v2 = 1;
        v6 = v7.hitCount; // int
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v6);
        v6 = result;
        v0[v5] = v6;
        v2 = 2;
        v6 = v7.missCount; // int
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v6);
        v6 = result;
        v0[v5] = v6;
        v2 = 3;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v0);
        v6 = result;
        v0[v5] = v6;
        // static: java.lang.String.format -> java.lang.String
        result = java.lang.String.format(v3, v4, v5);
        v2 = result;
        } // end synchronized v7
        return v2;
        v0 = exception;
        } // end synchronized v7
        throw v0;
    }

    public void clear() {
        v6 = this;
        v7 = v12;
        v0 = 0;
        v1 = v0;
        v2 = v1;
        synchronized (v6) {
        v3 = v6.size; // int
        if (v3 < 0) goto L_00b4;
        v3 = v6.map; // java.util.LinkedHashMap
        // virtual: java.util.LinkedHashMap.isEmpty -> boolean
        result = java.util.LinkedHashMap.isEmpty(v3);
        v3 = result;
        if (v3 == null) goto L_0030;
        v3 = v6.size; // int
        if (v3 != null) goto L_00b4;
        v3 = v6.size; // int
        if (v3 <= v7) goto L_00b0;
        v3 = v6.map; // java.util.LinkedHashMap
        // virtual: java.util.LinkedHashMap.isEmpty -> boolean
        result = java.util.LinkedHashMap.isEmpty(v3);
        v3 = result;
        if (v3 == null) goto L_004a;
        goto L_00b0;
        v3 = v6.map; // java.util.LinkedHashMap
        // virtual: java.util.LinkedHashMap.entrySet -> java.util.Set
        result = java.util.LinkedHashMap.entrySet(v3);
        v3 = result;
        // interface: java.util.Set.iterator -> java.util.Iterator
        result = java.util.Set.iterator(v3);
        v3 = result;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v3);
        v3 = result;
        v3 = (java.util.Map$Entry) v0;
        // interface: java.util.Map$Entry.getKey -> java.lang.Object
        result = java.util.Map$Entry.getKey(v3);
        v1 = result;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v3);
        v2 = result;
        v4 = v6.map; // java.util.LinkedHashMap
        // virtual: java.util.LinkedHashMap.remove -> java.lang.Object
        result = java.util.LinkedHashMap.remove(v4, v1);
        v4 = v6.size; // int
        // direct: androidx.collection.LruCache.safeSizeOf -> int
        result = androidx.collection.LruCache.safeSizeOf(v6, v1, v2);
        v5 = result;
        v4 -= v5;
        v6.size = v4; // int
        v4 = v6.evictionCount; // int
        v5 = 1;
        v4 += v5;
        v6.evictionCount = v4; // int
        } // end synchronized v6
        androidx.collection.LruCache.entryRemoved(v6, v5, v1, v2, v0);
        goto L_000e;
        v0 = exception;
        goto L_00f6;
        } // end synchronized v6
        return;
        v0 = new java.lang.IllegalStateException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v6);
        v4 = result;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v4);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = ".sizeOf() is reporting inconsistent results!";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v0 = /* new java.lang.IllegalStateException(v3); */ java.lang.IllegalStateException.<init>(v0, v3);
        throw v0;
        v0 = exception;
        } // end synchronized v6
        throw v0;
        v0 = exception;
        goto L_00f6;
    }

}
