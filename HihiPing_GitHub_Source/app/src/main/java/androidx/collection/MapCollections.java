package androidx.collection;

// Decompiled from: Landroidx/collection/MapCollections;
 abstract class MapCollections {


    // --- Instance Fields ---
     androidx.collection.MapCollections$EntrySet mEntrySet;
     androidx.collection.MapCollections$KeySet mKeySet;
     androidx.collection.MapCollections$ValuesCollection mValues;

     void MapCollections() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static boolean containsAllHelper(java.util.Map p0, java.util.Collection p1) {
        v2 = p0;
        v3 = p1;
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
        // interface: java.util.Map.containsKey -> boolean
        result = java.util.Map.containsKey(v2, v1);
        v1 = result;
        if (v1 != null) goto L_0010;
        v1 = 0;
        return v1;
        v1 = 1;
        return v1;
    }

    public static boolean equalsSetHelper(java.util.Set p0, java.lang.Object p1) {
        v5 = p0;
        v6 = p1;
        v0 = 1;
        if (v5 != v6) goto L_0010;
        return v0;
        v1 = (v6 instanceof java.util.Set) ? 1 : 0;
        v2 = 0;
        if (v1 == null) goto L_004e;
        v1 = v6;
        v1 = (java.util.Set) v0;
        // interface: java.util.Set.size -> int
        result = java.util.Set.size(v5);
        v3 = result;
        // interface: java.util.Set.size -> int
        result = java.util.Set.size(v1);
        v4 = result;
        if (v3 != v4) goto L_0042;
        // interface: java.util.Set.containsAll -> boolean
        result = java.util.Set.containsAll(v5, v1);
        v3 = result;
        if (v3 == null) goto L_0042;
        goto L_0044;
        v0 = 0;
        return v0;
        v0 = exception;
        return v2;
        v0 = exception;
        return v2;
        return v2;
    }

    public static boolean removeAllHelper(java.util.Map p0, java.util.Collection p1) {
        v3 = p0;
        v4 = p1;
        // interface: java.util.Map.size -> int
        result = java.util.Map.size(v3);
        v0 = result;
        // interface: java.util.Collection.iterator -> java.util.Iterator
        result = java.util.Collection.iterator(v4);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_0034;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        // interface: java.util.Map.remove -> java.lang.Object
        result = java.util.Map.remove(v3, v2);
        goto L_0018;
        // interface: java.util.Map.size -> int
        result = java.util.Map.size(v3);
        v2 = result;
        if (v0 == v2) goto L_0044;
        v2 = 1;
        goto L_0046;
        v2 = 0;
        return v2;
    }

    public static boolean retainAllHelper(java.util.Map p0, java.util.Collection p1) {
        v3 = p0;
        v4 = p1;
        // interface: java.util.Map.size -> int
        result = java.util.Map.size(v3);
        v0 = result;
        // interface: java.util.Map.keySet -> java.util.Set
        result = java.util.Map.keySet(v3);
        v1 = result;
        // interface: java.util.Set.iterator -> java.util.Iterator
        result = java.util.Set.iterator(v1);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_0048;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        // interface: java.util.Collection.contains -> boolean
        result = java.util.Collection.contains(v4, v2);
        v2 = result;
        if (v2 != null) goto L_0020;
        java.util.Iterator.remove(v1);
        goto L_0020;
        // interface: java.util.Map.size -> int
        result = java.util.Map.size(v3);
        v2 = result;
        if (v0 == v2) goto L_0058;
        v2 = 1;
        goto L_005a;
        v2 = 0;
        return v2;
    }

    protected abstract void MapCollections(android.content.Context p0, androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState p1, android.graphics.drawable.Drawable$Callback p2, android.content.res.Resources p3);

    protected abstract int getChangingConfigurations();

    protected abstract android.graphics.drawable.Drawable newDrawable();

    protected abstract android.graphics.drawable.Drawable newDrawable(android.content.res.Resources p0);

    protected abstract void setupAnimatorSet();

    protected abstract void MapCollections(android.graphics.drawable.Drawable$ConstantState p0);

    protected abstract boolean canApplyTheme();

    protected abstract int getChangingConfigurations();

    protected abstract android.graphics.drawable.Drawable newDrawable();

    static {
        v1 = v5;
        v0 = v1.mEntrySet; // androidx.collection.MapCollections$EntrySet
        if (v0 != null) goto L_001a;
        v0 = new androidx.collection.MapCollections$EntrySet();
        v0 = /* new androidx.collection.MapCollections$EntrySet(v1); */ androidx.collection.MapCollections$EntrySet.<init>(v0, v1);
        v1.mEntrySet = v0; // androidx.collection.MapCollections$EntrySet
        v0 = v1.mEntrySet; // androidx.collection.MapCollections$EntrySet
        return v0;
    }

    public void MapCollections() {
        v1 = this;
        v0 = v1.mKeySet; // androidx.collection.MapCollections$KeySet
        if (v0 != null) goto L_001a;
        v0 = new androidx.collection.MapCollections$KeySet();
        v0 = /* new androidx.collection.MapCollections$KeySet(v1); */ androidx.collection.MapCollections$KeySet.<init>(v0, v1);
        v1.mKeySet = v0; // androidx.collection.MapCollections$KeySet
        v0 = v1.mKeySet; // androidx.collection.MapCollections$KeySet
        return v0;
    }

    public void MapCollections(android.content.Context p0) {
        v1 = this;
        v0 = v1.mValues; // androidx.collection.MapCollections$ValuesCollection
        if (v0 != null) goto L_001a;
        v0 = new androidx.collection.MapCollections$ValuesCollection();
        v0 = /* new androidx.collection.MapCollections$ValuesCollection(v1); */ androidx.collection.MapCollections$ValuesCollection.<init>(v0, v1);
        v1.mValues = v0; // androidx.collection.MapCollections$ValuesCollection
        v0 = v1.mValues; // androidx.collection.MapCollections$ValuesCollection
        return v0;
    }

    public boolean canApplyTheme() {
        v4 = this;
        v5 = v10;
        // virtual: androidx.collection.MapCollections.colGetSize -> int
        result = androidx.collection.MapCollections.colGetSize(v4);
        v0 = result;
        v1 = new java.lang.Object[v0];
        v2 = 0;
        if (v2 >= v0) goto L_002c;
        // virtual: androidx.collection.MapCollections.colGetEntry -> java.lang.Object
        result = androidx.collection.MapCollections.colGetEntry(v4, v2, v5);
        v3 = result;
        v0[v1] = v3;
        v2 = v2 + 1;
        goto L_0016;
        return v1;
    }

    public void clearAnimationCallbacks() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        // virtual: androidx.collection.MapCollections.colGetSize -> int
        result = androidx.collection.MapCollections.colGetSize(v3);
        v0 = result;
        v1 = v4.length;
        if (v1 >= v0) goto L_003e;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v4);
        v1 = result;
        // virtual: java.lang.Class.getComponentType -> java.lang.Class
        result = java.lang.Class.getComponentType(v1);
        v1 = result;
        // static: java.lang.reflect.Array.newInstance -> java.lang.Object
        result = java.lang.reflect.Array.newInstance(v1, v0);
        v1 = result;
        v1 = (java.lang.Object[]) v0;
        v1 = (java.lang.Object[]) v0;
        v4 = v1;
        v1 = 0;
        if (v1 >= v0) goto L_0056;
        // virtual: androidx.collection.MapCollections.colGetEntry -> java.lang.Object
        result = androidx.collection.MapCollections.colGetEntry(v3, v1, v5);
        v2 = result;
        v0[v4] = v2;
        v1 = v1 + 1;
        goto L_0040;
        v1 = v4.length;
        if (v1 <= v0) goto L_0062;
        v1 = 0;
        v0[v4] = v1;
        return v4;
    }

}

// --- Inner/Anonymous class: MapCollections$ArrayIterator ---
// Decompiled from: Landroidx/collection/MapCollections$ArrayIterator;
final class MapCollections$ArrayIterator implements java.util.Iterator {


    // --- Instance Fields ---
     boolean mCanRemove;
     int mIndex;
    final int mOffset;
     int mSize;
    final androidx.collection.MapCollections this$0;

     void ArrayIterator(androidx.collection.MapCollections p0, int p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1.this$0 = v2; // androidx.collection.MapCollections
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = 0;
        v1.mCanRemove = v0; // boolean
        v1.mOffset = v3; // int
        // virtual: androidx.collection.MapCollections.colGetSize -> int
        result = androidx.collection.MapCollections.colGetSize(v2);
        v0 = result;
        v1.mSize = v0; // int
        return;
    }

    public void clear() {
        v2 = this;
        v0 = v2.mIndex; // int
        v1 = v2.mSize; // int
        if (v0 >= v1) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    public void remove(android.graphics.drawable.Drawable p0) {
        v3 = this;
        // virtual: androidx.collection.MapCollections$ArrayIterator.hasNext -> boolean
        result = androidx.collection.MapCollections$ArrayIterator.hasNext(v3);
        v0 = result;
        if (v0 == null) goto L_0036;
        v0 = v3.this$0; // androidx.collection.MapCollections
        v1 = v3.mIndex; // int
        v2 = v3.mOffset; // int
        // virtual: androidx.collection.MapCollections.colGetEntry -> java.lang.Object
        result = androidx.collection.MapCollections.colGetEntry(v0, v1, v2);
        v0 = result;
        v1 = v3.mIndex; // int
        v2 = 1;
        v1 += v2;
        v3.mIndex = v1; // int
        v3.mCanRemove = v2; // boolean
        return v0;
        v0 = new java.util.NoSuchElementException();
        v0 = /* new java.util.NoSuchElementException(); */ java.util.NoSuchElementException.<init>(v0);
        throw v0;
    }

    public void add(android.graphics.drawable.Drawable p0) {
        v2 = this;
        v0 = v2.mCanRemove; // boolean
        if (v0 == null) goto L_0036;
        v0 = v2.mIndex; // int
        v0 = v0 + -1;
        v2.mIndex = v0; // int
        v1 = v2.mSize; // int
        v1 = v1 + -1;
        v2.mSize = v1; // int
        v1 = 0;
        v2.mCanRemove = v1; // boolean
        v1 = v2.this$0; // androidx.collection.MapCollections
        androidx.collection.MapCollections.colRemoveAt(v1, v0);
        return;
        v0 = new java.lang.IllegalStateException();
        v0 = /* new java.lang.IllegalStateException(); */ java.lang.IllegalStateException.<init>(v0);
        throw v0;
    }

}

// --- Inner/Anonymous class: MapCollections$EntrySet ---
// Decompiled from: Landroidx/collection/MapCollections$EntrySet;
final class MapCollections$EntrySet implements java.util.Set {


    // --- Instance Fields ---
    final androidx.collection.MapCollections this$0;

     void EntrySet(androidx.collection.MapCollections p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.collection.MapCollections
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void set(android.view.View p0, java.lang.Float p1) {
        v0 = this;
        v1 = p0;
        v1 = (java.util.Map$Entry) v0;
        // virtual: androidx.collection.MapCollections$EntrySet.add -> boolean
        result = androidx.collection.MapCollections$EntrySet.add(v0, v1);
        v1 = result;
        return v1;
    }

    public void set(java.lang.Object p0, java.lang.Object p1) {
        v1 = this;
        v2 = p0;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

    public void EntrySet(java.lang.Class p0, java.lang.String p1) {
        v6 = this;
        v7 = p0;
        v0 = v6.this$0; // androidx.collection.MapCollections
        // virtual: androidx.collection.MapCollections.colGetSize -> int
        result = androidx.collection.MapCollections.colGetSize(v0);
        v0 = result;
        // interface: java.util.Collection.iterator -> java.util.Iterator
        result = java.util.Collection.iterator(v7);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_0050;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        v2 = (java.util.Map$Entry) v0;
        v3 = v6.this$0; // androidx.collection.MapCollections
        // interface: java.util.Map$Entry.getKey -> java.lang.Object
        result = java.util.Map$Entry.getKey(v2);
        v4 = result;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v2);
        v5 = result;
        androidx.collection.MapCollections.colPut(v3, v4, v5);
        goto L_001c;
        v1 = v6.this$0; // androidx.collection.MapCollections
        // virtual: androidx.collection.MapCollections.colGetSize -> int
        result = androidx.collection.MapCollections.colGetSize(v1);
        v1 = result;
        if (v0 == v1) goto L_0064;
        v1 = 1;
        goto L_0066;
        v1 = 0;
        return v1;
    }

    public android.graphics.Rect get(android.view.View p0) {
        v1 = this;
        v0 = v1.this$0; // androidx.collection.MapCollections
        androidx.collection.MapCollections.colClear(v0);
        return;
    }

    public java.lang.Object get(java.lang.Object p0) {
        v4 = this;
        v5 = p0;
        v0 = (v5 instanceof java.util.Map$Entry) ? 1 : 0;
        v1 = 0;
        if (v0 != null) goto L_0014;
        return v1;
        v0 = v5;
        v0 = (java.util.Map$Entry) v0;
        v2 = v4.this$0; // androidx.collection.MapCollections
        // interface: java.util.Map$Entry.getKey -> java.lang.Object
        result = java.util.Map$Entry.getKey(v0);
        v3 = result;
        // virtual: androidx.collection.MapCollections.colIndexOfKey -> int
        result = androidx.collection.MapCollections.colIndexOfKey(v2, v3);
        v2 = result;
        if (v2 >= 0) goto L_0034;
        return v1;
        v1 = v4.this$0; // androidx.collection.MapCollections
        v3 = 1;
        // virtual: androidx.collection.MapCollections.colGetEntry -> java.lang.Object
        result = androidx.collection.MapCollections.colGetEntry(v1, v2, v3);
        v1 = result;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v0);
        v3 = result;
        // static: androidx.collection.ContainerHelpers.equal -> boolean
        result = androidx.collection.ContainerHelpers.equal(v1, v3);
        v3 = result;
        return v3;
    }

    public void set(android.view.View p0, android.graphics.Rect p1) {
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
        // virtual: androidx.collection.MapCollections$EntrySet.contains -> boolean
        result = androidx.collection.MapCollections$EntrySet.contains(v2, v1);
        v1 = result;
        if (v1 != null) goto L_0010;
        v1 = 0;
        return v1;
        v1 = 1;
        return v1;
    }

    public void set(java.lang.Object p0, java.lang.Object p1) {
        v1 = this;
        v2 = p0;
        // static: androidx.collection.MapCollections.equalsSetHelper -> boolean
        result = androidx.collection.MapCollections.equalsSetHelper(v1, v2);
        v0 = result;
        return v0;
    }

    static {
        v7 = v11;
        v0 = 0;
        v1 = v7.this$0; // androidx.collection.MapCollections
        // virtual: androidx.collection.MapCollections.colGetSize -> int
        result = androidx.collection.MapCollections.colGetSize(v1);
        v1 = result;
        v2 = 1;
        v1 -= v2;
        if (v1 < 0) goto L_005c;
        v3 = v7.this$0; // androidx.collection.MapCollections
        v4 = 0;
        // virtual: androidx.collection.MapCollections.colGetEntry -> java.lang.Object
        result = androidx.collection.MapCollections.colGetEntry(v3, v1, v4);
        v3 = result;
        v5 = v7.this$0; // androidx.collection.MapCollections
        // virtual: androidx.collection.MapCollections.colGetEntry -> java.lang.Object
        result = androidx.collection.MapCollections.colGetEntry(v5, v1, v2);
        v5 = result;
        if (v3 != null) goto L_003c;
        v6 = 0;
        goto L_0044;
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v3);
        v6 = result;
        if (v5 != null) goto L_004a;
        goto L_0052;
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v5);
        v4 = result;
        v4 ^= v6;
        v0 += v4;
        v1 = v1 + -1;
        goto L_0016;
        return v0;
    }

    public void EntrySet() {
        v1 = this;
        v0 = v1.this$0; // androidx.collection.MapCollections
        // virtual: androidx.collection.MapCollections.colGetSize -> int
        result = androidx.collection.MapCollections.colGetSize(v0);
        v0 = result;
        if (v0 != null) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void clearNonTransitionAlpha(android.view.View p0) {
        v2 = this;
        v0 = new androidx.collection.MapCollections$MapIterator();
        v1 = v2.this$0; // androidx.collection.MapCollections
        v0 = /* new androidx.collection.MapCollections$MapIterator(v1); */ androidx.collection.MapCollections$MapIterator.<init>(v0, v1);
        return v0;
    }

    public void fetchViewFlagsField() {
        v1 = this;
        v2 = v7;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

    public androidx.transition.ViewOverlayImpl getOverlay(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

    public float getTransitionAlpha(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

    public androidx.transition.WindowIdImpl getWindowId(android.view.View p0) {
        v1 = this;
        v0 = v1.this$0; // androidx.collection.MapCollections
        // virtual: androidx.collection.MapCollections.colGetSize -> int
        result = androidx.collection.MapCollections.colGetSize(v0);
        v0 = result;
        return v0;
    }

    public void saveNonTransitionAlpha(android.view.View p0) {
        v1 = this;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

    public void setAnimationMatrix(android.view.View p0, android.graphics.Matrix p1) {
        v1 = this;
        v2 = p0;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

}

// --- Inner/Anonymous class: MapCollections$KeySet ---
// Decompiled from: Landroidx/collection/MapCollections$KeySet;
final class MapCollections$KeySet implements java.util.Set {


    // --- Instance Fields ---
    final androidx.collection.MapCollections this$0;

     void KeySet(androidx.collection.MapCollections p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.collection.MapCollections
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void setAnimationMatrix(android.view.View p0, android.graphics.Matrix p1) {
        v1 = this;
        v2 = p0;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

    public void transformMatrixToGlobal(android.view.View p0, android.graphics.Matrix p1) {
        v1 = this;
        v2 = p0;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

    public void transformMatrixToLocal(android.view.View p0, android.graphics.Matrix p1) {
        v1 = this;
        v0 = v1.this$0; // androidx.collection.MapCollections
        androidx.collection.MapCollections.colClear(v0);
        return;
    }

    static {
        v1 = v6;
        v2 = v7;
        v0 = v1.this$0; // androidx.collection.MapCollections
        // virtual: androidx.collection.MapCollections.colIndexOfKey -> int
        result = androidx.collection.MapCollections.colIndexOfKey(v0, v2);
        v0 = result;
        if (v0 < 0) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

    public void KeySet() {
        v1 = this;
        v2 = v7;
        v0 = v1.this$0; // androidx.collection.MapCollections
        // virtual: androidx.collection.MapCollections.colGetMap -> java.util.Map
        result = androidx.collection.MapCollections.colGetMap(v0);
        v0 = result;
        // static: androidx.collection.MapCollections.containsAllHelper -> boolean
        result = androidx.collection.MapCollections.containsAllHelper(v0, v2);
        v0 = result;
        return v0;
    }

    public void fetchSetLeftTopRightBottomMethod() {
        v1 = this;
        v2 = v7;
        // static: androidx.collection.MapCollections.equalsSetHelper -> boolean
        result = androidx.collection.MapCollections.equalsSetHelper(v1, v2);
        v0 = result;
        return v0;
    }

    public void setLeftTopRightBottom(android.view.View p0, int p1, int p2, int p3, int p4) {
        v4 = this;
        v0 = 0;
        v1 = v4.this$0; // androidx.collection.MapCollections
        // virtual: androidx.collection.MapCollections.colGetSize -> int
        result = androidx.collection.MapCollections.colGetSize(v1);
        v1 = result;
        v1 = v1 + -1;
        if (v1 < 0) goto L_003e;
        v2 = v4.this$0; // androidx.collection.MapCollections
        v3 = 0;
        // virtual: androidx.collection.MapCollections.colGetEntry -> java.lang.Object
        result = androidx.collection.MapCollections.colGetEntry(v2, v1, v3);
        v2 = result;
        if (v2 != null) goto L_002e;
        goto L_0036;
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v2);
        v3 = result;
        v0 += v3;
        v1 = v1 + -1;
        goto L_0016;
        return v0;
    }

    public void KeySet() {
        v1 = this;
        v0 = v1.this$0; // androidx.collection.MapCollections
        // virtual: androidx.collection.MapCollections.colGetSize -> int
        result = androidx.collection.MapCollections.colGetSize(v0);
        v0 = result;
        if (v0 != null) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public void clearNonTransitionAlpha(android.view.View p0) {
        v3 = this;
        v0 = new androidx.collection.MapCollections$ArrayIterator();
        v1 = v3.this$0; // androidx.collection.MapCollections
        v2 = 0;
        v0 = /* new androidx.collection.MapCollections$ArrayIterator(v1, v2); */ androidx.collection.MapCollections$ArrayIterator.<init>(v0, v1, v2);
        return v0;
    }

    public float getTransitionAlpha(android.view.View p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.this$0; // androidx.collection.MapCollections
        // virtual: androidx.collection.MapCollections.colIndexOfKey -> int
        result = androidx.collection.MapCollections.colIndexOfKey(v0, v3);
        v0 = result;
        if (v0 < 0) goto L_0026;
        v1 = v2.this$0; // androidx.collection.MapCollections
        androidx.collection.MapCollections.colRemoveAt(v1, v0);
        v1 = 1;
        return v1;
        v1 = 0;
        return v1;
    }

    public void saveNonTransitionAlpha(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.this$0; // androidx.collection.MapCollections
        // virtual: androidx.collection.MapCollections.colGetMap -> java.util.Map
        result = androidx.collection.MapCollections.colGetMap(v0);
        v0 = result;
        // static: androidx.collection.MapCollections.removeAllHelper -> boolean
        result = androidx.collection.MapCollections.removeAllHelper(v0, v2);
        v0 = result;
        return v0;
    }

    public void setAnimationMatrix(android.view.View p0, android.graphics.Matrix p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.this$0; // androidx.collection.MapCollections
        // virtual: androidx.collection.MapCollections.colGetMap -> java.util.Map
        result = androidx.collection.MapCollections.colGetMap(v0);
        v0 = result;
        // static: androidx.collection.MapCollections.retainAllHelper -> boolean
        result = androidx.collection.MapCollections.retainAllHelper(v0, v2);
        v0 = result;
        return v0;
    }

    public void setLeftTopRightBottom(android.view.View p0, int p1, int p2, int p3, int p4) {
        v1 = this;
        v0 = v1.this$0; // androidx.collection.MapCollections
        // virtual: androidx.collection.MapCollections.colGetSize -> int
        result = androidx.collection.MapCollections.colGetSize(v0);
        v0 = result;
        return v0;
    }

    public void setTransitionAlpha(android.view.View p0, float p1) {
        v2 = this;
        v0 = v2.this$0; // androidx.collection.MapCollections
        v1 = 0;
        // virtual: androidx.collection.MapCollections.toArrayHelper -> java.lang.Object[]
        result = androidx.collection.MapCollections.toArrayHelper(v0, v1);
        v0 = result;
        return v0;
    }

    public void transformMatrixToGlobal(android.view.View p0, android.graphics.Matrix p1) {
        v2 = this;
        v3 = p0;
        v0 = v2.this$0; // androidx.collection.MapCollections
        v1 = 0;
        // virtual: androidx.collection.MapCollections.toArrayHelper -> java.lang.Object[]
        result = androidx.collection.MapCollections.toArrayHelper(v0, v3, v1);
        v0 = result;
        return v0;
    }

}

// --- Inner/Anonymous class: MapCollections$MapIterator ---
// Decompiled from: Landroidx/collection/MapCollections$MapIterator;
final class MapCollections$MapIterator implements java.util.Iterator, java.util.Map$Entry {


    // --- Instance Fields ---
     int mEnd;
     boolean mEntryValid;
     int mIndex;
    final androidx.collection.MapCollections this$0;

     void MapIterator(androidx.collection.MapCollections p0) {
        v1 = this;
        v2 = p0;
        v1.this$0 = v2; // androidx.collection.MapCollections
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = 0;
        v1.mEntryValid = v0; // boolean
        // virtual: androidx.collection.MapCollections.colGetSize -> int
        result = androidx.collection.MapCollections.colGetSize(v2);
        v0 = result;
        v0 = v0 + -1;
        v1.mEnd = v0; // int
        v0 = -1;
        v1.mIndex = v0; // int
        return;
    }

    public void MapIterator() {
        v6 = this;
        v7 = v12;
        v0 = v6.mEntryValid; // boolean
        if (v0 == null) goto L_0074;
        v0 = (v7 instanceof java.util.Map$Entry) ? 1 : 0;
        v1 = 0;
        if (v0 != null) goto L_001c;
        return v1;
        v0 = v7;
        v0 = (java.util.Map$Entry) v0;
        // interface: java.util.Map$Entry.getKey -> java.lang.Object
        result = java.util.Map$Entry.getKey(v0);
        v2 = result;
        v3 = v6.this$0; // androidx.collection.MapCollections
        v4 = v6.mIndex; // int
        // virtual: androidx.collection.MapCollections.colGetEntry -> java.lang.Object
        result = androidx.collection.MapCollections.colGetEntry(v3, v4, v1);
        v3 = result;
        // static: androidx.collection.ContainerHelpers.equal -> boolean
        result = androidx.collection.ContainerHelpers.equal(v2, v3);
        v2 = result;
        v3 = 1;
        if (v2 == null) goto L_0070;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v0);
        v2 = result;
        v4 = v6.this$0; // androidx.collection.MapCollections
        v5 = v6.mIndex; // int
        // virtual: androidx.collection.MapCollections.colGetEntry -> java.lang.Object
        result = androidx.collection.MapCollections.colGetEntry(v4, v5, v3);
        v4 = result;
        // static: androidx.collection.ContainerHelpers.equal -> boolean
        result = androidx.collection.ContainerHelpers.equal(v2, v4);
        v2 = result;
        if (v2 == null) goto L_0070;
        v1 = 1;
        goto L_0072;
        return v1;
        v0 = new java.lang.IllegalStateException();
        v1 = "This container does not support retaining Map.Entry objects";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    static {
        v3 = v7;
        v0 = v3.mEntryValid; // boolean
        if (v0 == null) goto L_0020;
        v0 = v3.this$0; // androidx.collection.MapCollections
        v1 = v3.mIndex; // int
        v2 = 0;
        // virtual: androidx.collection.MapCollections.colGetEntry -> java.lang.Object
        result = androidx.collection.MapCollections.colGetEntry(v0, v1, v2);
        v0 = result;
        return v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "This container does not support retaining Map.Entry objects";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void MapIterator() {
        v3 = this;
        v0 = v3.mEntryValid; // boolean
        if (v0 == null) goto L_0020;
        v0 = v3.this$0; // androidx.collection.MapCollections
        v1 = v3.mIndex; // int
        v2 = 1;
        // virtual: androidx.collection.MapCollections.colGetEntry -> java.lang.Object
        result = androidx.collection.MapCollections.colGetEntry(v0, v1, v2);
        v0 = result;
        return v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "This container does not support retaining Map.Entry objects";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void MapIterator(android.content.Context p0, android.util.AttributeSet p1) {
        v2 = this;
        v0 = v2.mIndex; // int
        v1 = v2.mEnd; // int
        if (v0 >= v1) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    public androidx.transition.Transition addListener(androidx.transition.Transition$TransitionListener p0) {
        v5 = this;
        v0 = v5.mEntryValid; // boolean
        if (v0 == null) goto L_0052;
        v0 = v5.this$0; // androidx.collection.MapCollections
        v1 = v5.mIndex; // int
        v2 = 0;
        // virtual: androidx.collection.MapCollections.colGetEntry -> java.lang.Object
        result = androidx.collection.MapCollections.colGetEntry(v0, v1, v2);
        v0 = result;
        v1 = v5.this$0; // androidx.collection.MapCollections
        v3 = v5.mIndex; // int
        v4 = 1;
        // virtual: androidx.collection.MapCollections.colGetEntry -> java.lang.Object
        result = androidx.collection.MapCollections.colGetEntry(v1, v3, v4);
        v1 = result;
        if (v0 != null) goto L_0038;
        v3 = 0;
        goto L_0040;
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v0);
        v3 = result;
        if (v1 != null) goto L_0046;
        goto L_004e;
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v1);
        v2 = result;
        v2 ^= v3;
        return v2;
        v0 = new java.lang.IllegalStateException();
        v1 = "This container does not support retaining Map.Entry objects";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void captureEndValues(androidx.transition.TransitionValues p0) {
        v1 = this;
        // virtual: androidx.collection.MapCollections$MapIterator.next -> java.util.Map$Entry
        result = androidx.collection.MapCollections$MapIterator.next(v1);
        v0 = result;
        return v0;
    }

    public void captureStartValues(androidx.transition.TransitionValues p0) {
        v2 = this;
        // virtual: androidx.collection.MapCollections$MapIterator.hasNext -> boolean
        result = androidx.collection.MapCollections$MapIterator.hasNext(v2);
        v0 = result;
        if (v0 == null) goto L_0022;
        v0 = v2.mIndex; // int
        v1 = 1;
        v0 += v1;
        v2.mIndex = v0; // int
        v2.mEntryValid = v1; // boolean
        return v2;
        v0 = new java.util.NoSuchElementException();
        v0 = /* new java.util.NoSuchElementException(); */ java.util.NoSuchElementException.<init>(v0);
        throw v0;
    }

    public void captureValues(androidx.transition.TransitionValues p0) {
        v2 = this;
        v0 = v2.mEntryValid; // boolean
        if (v0 == null) goto L_003a;
        v0 = v2.this$0; // androidx.collection.MapCollections
        v1 = v2.mIndex; // int
        androidx.collection.MapCollections.colRemoveAt(v0, v1);
        v0 = v2.mIndex; // int
        v0 = v0 + -1;
        v2.mIndex = v0; // int
        v0 = v2.mEnd; // int
        v0 = v0 + -1;
        v2.mEnd = v0; // int
        v0 = 0;
        v2.mEntryValid = v0; // boolean
        return;
        v0 = new java.lang.IllegalStateException();
        v0 = /* new java.lang.IllegalStateException(); */ java.lang.IllegalStateException.<init>(v0);
        throw v0;
    }

    public android.animation.Animator createAnimator(android.view.ViewGroup p0, androidx.transition.TransitionValues p1, androidx.transition.TransitionValues p2) {
        v2 = this;
        v3 = p0;
        v0 = v2.mEntryValid; // boolean
        if (v0 == null) goto L_0022;
        v0 = v2.this$0; // androidx.collection.MapCollections
        v1 = v2.mIndex; // int
        // virtual: androidx.collection.MapCollections.colSetValue -> java.lang.Object
        result = androidx.collection.MapCollections.colSetValue(v0, v1, v3);
        v0 = result;
        return v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "This container does not support retaining Map.Entry objects";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public androidx.transition.TransitionValues getMatchedTransitionValues(android.view.View p0, boolean p1) {
        v2 = this;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        // virtual: androidx.collection.MapCollections$MapIterator.getKey -> java.lang.Object
        result = androidx.collection.MapCollections$MapIterator.getKey(v2);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = "=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: androidx.collection.MapCollections$MapIterator.getValue -> java.lang.Object
        result = androidx.collection.MapCollections$MapIterator.getValue(v2);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        return v0;
    }

}

// --- Inner/Anonymous class: MapCollections$ValuesCollection ---
// Decompiled from: Landroidx/collection/MapCollections$ValuesCollection;
final class MapCollections$ValuesCollection implements java.util.Collection {


    // --- Instance Fields ---
    final androidx.collection.MapCollections this$0;

     void ValuesCollection(androidx.collection.MapCollections p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.collection.MapCollections
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void ValuesCollection() {
        v1 = this;
        v2 = v7;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

    public void captureValues(androidx.transition.TransitionValues p0) {
        v1 = this;
        v2 = p0;
        v0 = new java.lang.UnsupportedOperationException();
        v0 = /* new java.lang.UnsupportedOperationException(); */ java.lang.UnsupportedOperationException.<init>(v0);
        throw v0;
    }

    public java.lang.String[] getPropagationProperties() {
        v1 = this;
        v0 = v1.this$0; // androidx.collection.MapCollections
        androidx.collection.MapCollections.colClear(v0);
        return;
    }

    public int getViewCoordinate(androidx.transition.TransitionValues p0, int p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.this$0; // androidx.collection.MapCollections
        // virtual: androidx.collection.MapCollections.colIndexOfValue -> int
        result = androidx.collection.MapCollections.colIndexOfValue(v0, v2);
        v0 = result;
        if (v0 < 0) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

    public int getViewVisibility(androidx.transition.TransitionValues p0) {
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
        // virtual: androidx.collection.MapCollections$ValuesCollection.contains -> boolean
        result = androidx.collection.MapCollections$ValuesCollection.contains(v2, v1);
        v1 = result;
        if (v1 != null) goto L_0010;
        v1 = 0;
        return v1;
        v1 = 1;
        return v1;
    }

    public int getViewX(androidx.transition.TransitionValues p0) {
        v1 = this;
        v0 = v1.this$0; // androidx.collection.MapCollections
        // virtual: androidx.collection.MapCollections.colGetSize -> int
        result = androidx.collection.MapCollections.colGetSize(v0);
        v0 = result;
        if (v0 != null) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public int getViewY(androidx.transition.TransitionValues p0) {
        v3 = this;
        v0 = new androidx.collection.MapCollections$ArrayIterator();
        v1 = v3.this$0; // androidx.collection.MapCollections
        v2 = 1;
        v0 = /* new androidx.collection.MapCollections$ArrayIterator(v1, v2); */ androidx.collection.MapCollections$ArrayIterator.<init>(v0, v1, v2);
        return v0;
    }

    public void ValuesCollection(android.os.IBinder p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.this$0; // androidx.collection.MapCollections
        // virtual: androidx.collection.MapCollections.colIndexOfValue -> int
        result = androidx.collection.MapCollections.colIndexOfValue(v0, v3);
        v0 = result;
        if (v0 < 0) goto L_0026;
        v1 = v2.this$0; // androidx.collection.MapCollections
        androidx.collection.MapCollections.colRemoveAt(v1, v0);
        v1 = 1;
        return v1;
        v1 = 0;
        return v1;
    }

    public boolean equals(java.lang.Object p0) {
        v6 = this;
        v7 = p0;
        v0 = v6.this$0; // androidx.collection.MapCollections
        // virtual: androidx.collection.MapCollections.colGetSize -> int
        result = androidx.collection.MapCollections.colGetSize(v0);
        v0 = result;
        v1 = 0;
        v2 = 0;
        if (v2 >= v0) goto L_004e;
        v3 = v6.this$0; // androidx.collection.MapCollections
        v4 = 1;
        // virtual: androidx.collection.MapCollections.colGetEntry -> java.lang.Object
        result = androidx.collection.MapCollections.colGetEntry(v3, v2, v4);
        v3 = result;
        // interface: java.util.Collection.contains -> boolean
        result = java.util.Collection.contains(v7, v3);
        v5 = result;
        if (v5 == null) goto L_004a;
        v5 = v6.this$0; // androidx.collection.MapCollections
        androidx.collection.MapCollections.colRemoveAt(v5, v2);
        v2 = v2 + -1;
        v0 = v0 + -1;
        v1 = 1;
        v2 += v4;
        goto L_0018;
        return v1;
    }

    public int hashCode() {
        v6 = this;
        v7 = v12;
        v0 = v6.this$0; // androidx.collection.MapCollections
        // virtual: androidx.collection.MapCollections.colGetSize -> int
        result = androidx.collection.MapCollections.colGetSize(v0);
        v0 = result;
        v1 = 0;
        v2 = 0;
        if (v2 >= v0) goto L_004e;
        v3 = v6.this$0; // androidx.collection.MapCollections
        v4 = 1;
        // virtual: androidx.collection.MapCollections.colGetEntry -> java.lang.Object
        result = androidx.collection.MapCollections.colGetEntry(v3, v2, v4);
        v3 = result;
        // interface: java.util.Collection.contains -> boolean
        result = java.util.Collection.contains(v7, v3);
        v5 = result;
        if (v5 != null) goto L_004a;
        v5 = v6.this$0; // androidx.collection.MapCollections
        androidx.collection.MapCollections.colRemoveAt(v5, v2);
        v2 = v2 + -1;
        v0 = v0 + -1;
        v1 = 1;
        v2 += v4;
        goto L_0018;
        return v1;
    }

    public void ValuesCollection(android.view.View p0) {
        v1 = this;
        v0 = v1.this$0; // androidx.collection.MapCollections
        // virtual: androidx.collection.MapCollections.colGetSize -> int
        result = androidx.collection.MapCollections.colGetSize(v0);
        v0 = result;
        return v0;
    }

    public boolean equals(java.lang.Object p0) {
        v2 = this;
        v0 = v2.this$0; // androidx.collection.MapCollections
        v1 = 1;
        // virtual: androidx.collection.MapCollections.toArrayHelper -> java.lang.Object[]
        result = androidx.collection.MapCollections.toArrayHelper(v0, v1);
        v0 = result;
        return v0;
    }

    public int hashCode() {
        v2 = this;
        v3 = v8;
        v0 = v2.this$0; // androidx.collection.MapCollections
        v1 = 1;
        // virtual: androidx.collection.MapCollections.toArrayHelper -> java.lang.Object[]
        result = androidx.collection.MapCollections.toArrayHelper(v0, v3, v1);
        v0 = result;
        return v0;
    }

}
