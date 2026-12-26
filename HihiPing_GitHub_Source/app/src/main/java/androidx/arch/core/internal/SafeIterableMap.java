package androidx.arch.core.internal;

// Decompiled from: Landroidx/arch/core/internal/SafeIterableMap;
public class SafeIterableMap implements java.lang.Iterable {


    // --- Instance Fields ---
    private androidx.arch.core.internal.SafeIterableMap$Entry mEnd;
    private java.util.WeakHashMap mIterators;
    private int mSize;
     androidx.arch.core.internal.SafeIterableMap$Entry mStart;

    public void SafeIterableMap() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new java.util.WeakHashMap();
        v0 = /* new java.util.WeakHashMap(); */ java.util.WeakHashMap.<init>(v0);
        v1.mIterators = v0; // java.util.WeakHashMap
        v0 = 0;
        v1.mSize = v0; // int
        return;
    }

    public boolean isEnabled() {
        v3 = this;
        v0 = new androidx.arch.core.internal.SafeIterableMap$DescendingIterator();
        v1 = v3.mEnd; // androidx.arch.core.internal.SafeIterableMap$Entry
        v2 = v3.mStart; // androidx.arch.core.internal.SafeIterableMap$Entry
        v0 = /* new androidx.arch.core.internal.SafeIterableMap$DescendingIterator(v1, v2); */ androidx.arch.core.internal.SafeIterableMap$DescendingIterator.<init>(v0, v1, v2);
        v1 = v3.mIterators; // java.util.WeakHashMap
        v2 = 0;
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v2);
        v2 = result;
        // virtual: java.util.WeakHashMap.put -> java.lang.Object
        result = java.util.WeakHashMap.put(v1, v0, v2);
        return v0;
    }

    public boolean isNestedScrollingEnabled() {
        v1 = this;
        v0 = v1.mStart; // androidx.arch.core.internal.SafeIterableMap$Entry
        return v0;
    }

    public boolean isRefreshing() {
        v8 = this;
        v9 = v14;
        v0 = 1;
        if (v9 != v8) goto L_0010;
        return v0;
        v1 = (v9 instanceof androidx.arch.core.internal.SafeIterableMap) ? 1 : 0;
        v2 = 0;
        if (v1 != null) goto L_001c;
        return v2;
        v1 = v9;
        v1 = (androidx.arch.core.internal.SafeIterableMap) v0;
        // virtual: androidx.arch.core.internal.SafeIterableMap.size -> int
        result = androidx.arch.core.internal.SafeIterableMap.size(v8);
        v3 = result;
        // virtual: androidx.arch.core.internal.SafeIterableMap.size -> int
        result = androidx.arch.core.internal.SafeIterableMap.size(v1);
        v4 = result;
        if (v3 == v4) goto L_0038;
        return v2;
        // virtual: androidx.arch.core.internal.SafeIterableMap.iterator -> java.util.Iterator
        result = androidx.arch.core.internal.SafeIterableMap.iterator(v8);
        v3 = result;
        // virtual: androidx.arch.core.internal.SafeIterableMap.iterator -> java.util.Iterator
        result = androidx.arch.core.internal.SafeIterableMap.iterator(v1);
        v4 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v3);
        v5 = result;
        if (v5 == null) goto L_0090;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v4);
        v5 = result;
        if (v5 == null) goto L_0090;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v3);
        v5 = result;
        v5 = (java.util.Map$Entry) v0;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v4);
        v6 = result;
        if (v5 != null) goto L_007c;
        if (v6 != null) goto L_008c;
        if (v5 == null) goto L_008e;
        // interface: java.util.Map$Entry.equals -> boolean
        result = java.util.Map$Entry.equals(v5, v6);
        v7 = result;
        if (v7 != null) goto L_008e;
        return v2;
        goto L_0048;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v3);
        v5 = result;
        if (v5 != null) goto L_00aa;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v4);
        v5 = result;
        if (v5 != null) goto L_00aa;
        goto L_00ac;
        v0 = 0;
        return v0;
    }

    protected void moveSpinner(float p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mStart; // androidx.arch.core.internal.SafeIterableMap$Entry
        if (v0 == null) goto L_0028;
        v1 = v0.mKey; // java.lang.Object
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v1, v3);
        v1 = result;
        if (v1 == null) goto L_0022;
        goto L_0028;
        v0 = v0.mNext; // androidx.arch.core.internal.SafeIterableMap$Entry
        goto L_000c;
        return v0;
    }

    public void moveToStart(float p0) {
        v3 = this;
        v0 = 0;
        // virtual: androidx.arch.core.internal.SafeIterableMap.iterator -> java.util.Iterator
        result = androidx.arch.core.internal.SafeIterableMap.iterator(v3);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_0032;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        v2 = (java.util.Map$Entry) v0;
        // interface: java.util.Map$Entry.hashCode -> int
        result = java.util.Map$Entry.hashCode(v2);
        v2 = result;
        v0 += v2;
        goto L_000e;
        return v0;
    }

    public void onDetachedFromWindow() {
        v3 = this;
        v0 = new androidx.arch.core.internal.SafeIterableMap$AscendingIterator();
        v1 = v3.mStart; // androidx.arch.core.internal.SafeIterableMap$Entry
        v2 = v3.mEnd; // androidx.arch.core.internal.SafeIterableMap$Entry
        v0 = /* new androidx.arch.core.internal.SafeIterableMap$AscendingIterator(v1, v2); */ androidx.arch.core.internal.SafeIterableMap$AscendingIterator.<init>(v0, v1, v2);
        v1 = v3.mIterators; // java.util.WeakHashMap
        v2 = 0;
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v2);
        v2 = result;
        // virtual: java.util.WeakHashMap.put -> java.lang.Object
        result = java.util.WeakHashMap.put(v1, v0, v2);
        return v0;
    }

    public boolean onInterceptTouchEvent(android.view.MotionEvent p0) {
        v3 = this;
        v0 = new androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions();
        v0 = /* new androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions(v3); */ androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions.<init>(v0, v3);
        v1 = v3.mIterators; // java.util.WeakHashMap
        v2 = 0;
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v2);
        v2 = result;
        // virtual: java.util.WeakHashMap.put -> java.lang.Object
        result = java.util.WeakHashMap.put(v1, v0, v2);
        return v0;
    }

    public void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
        v1 = this;
        v0 = v1.mEnd; // androidx.arch.core.internal.SafeIterableMap$Entry
        return v0;
    }

    protected void onMeasure(int p0, int p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = new androidx.arch.core.internal.SafeIterableMap$Entry();
        v0 = /* new androidx.arch.core.internal.SafeIterableMap$Entry(v3, v4); */ androidx.arch.core.internal.SafeIterableMap$Entry.<init>(v0, v3, v4);
        v1 = v2.mSize; // int
        v1 = v1 + 1;
        v2.mSize = v1; // int
        v1 = v2.mEnd; // androidx.arch.core.internal.SafeIterableMap$Entry
        if (v1 != null) goto L_0034;
        v2.mStart = v0; // androidx.arch.core.internal.SafeIterableMap$Entry
        v2.mEnd = v0; // androidx.arch.core.internal.SafeIterableMap$Entry
        return v0;
        v1.mNext = v0; // androidx.arch.core.internal.SafeIterableMap$Entry
        v1 = v2.mEnd; // androidx.arch.core.internal.SafeIterableMap$Entry
        v0.mPrevious = v1; // androidx.arch.core.internal.SafeIterableMap$Entry
        v2.mEnd = v0; // androidx.arch.core.internal.SafeIterableMap$Entry
        return v0;
    }

    public boolean onNestedFling(android.view.View p0, float p1, float p2, boolean p3) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        // virtual: androidx.arch.core.internal.SafeIterableMap.get -> androidx.arch.core.internal.SafeIterableMap$Entry
        result = androidx.arch.core.internal.SafeIterableMap.get(v2, v3);
        v0 = result;
        if (v0 == null) goto L_001e;
        v1 = v0.mValue; // java.lang.Object
        return v1;
        // virtual: androidx.arch.core.internal.SafeIterableMap.put -> androidx.arch.core.internal.SafeIterableMap$Entry
        result = androidx.arch.core.internal.SafeIterableMap.put(v2, v3, v4);
        v1 = 0;
        return v1;
    }

    public boolean onNestedPreFling(android.view.View p0, float p1, float p2) {
        v4 = this;
        v5 = p0;
        // virtual: androidx.arch.core.internal.SafeIterableMap.get -> androidx.arch.core.internal.SafeIterableMap$Entry
        result = androidx.arch.core.internal.SafeIterableMap.get(v4, v5);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0018;
        return v1;
        v2 = v4.mSize; // int
        v2 = v2 + -1;
        v4.mSize = v2; // int
        v2 = v4.mIterators; // java.util.WeakHashMap
        // virtual: java.util.WeakHashMap.isEmpty -> boolean
        result = java.util.WeakHashMap.isEmpty(v2);
        v2 = result;
        if (v2 != null) goto L_0068;
        v2 = v4.mIterators; // java.util.WeakHashMap
        // virtual: java.util.WeakHashMap.keySet -> java.util.Set
        result = java.util.WeakHashMap.keySet(v2);
        v2 = result;
        // interface: java.util.Set.iterator -> java.util.Iterator
        result = java.util.Set.iterator(v2);
        v2 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v2);
        v3 = result;
        if (v3 == null) goto L_0068;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v2);
        v3 = result;
        v3 = (androidx.arch.core.internal.SafeIterableMap$SupportRemove) v0;
        androidx.arch.core.internal.SafeIterableMap$SupportRemove.supportRemove(v3, v0);
        goto L_0048;
        v2 = v0.mPrevious; // androidx.arch.core.internal.SafeIterableMap$Entry
        if (v2 == null) goto L_007e;
        v2 = v0.mPrevious; // androidx.arch.core.internal.SafeIterableMap$Entry
        v3 = v0.mNext; // androidx.arch.core.internal.SafeIterableMap$Entry
        v2.mNext = v3; // androidx.arch.core.internal.SafeIterableMap$Entry
        goto L_0086;
        v2 = v0.mNext; // androidx.arch.core.internal.SafeIterableMap$Entry
        v4.mStart = v2; // androidx.arch.core.internal.SafeIterableMap$Entry
        v2 = v0.mNext; // androidx.arch.core.internal.SafeIterableMap$Entry
        if (v2 == null) goto L_009c;
        v2 = v0.mNext; // androidx.arch.core.internal.SafeIterableMap$Entry
        v3 = v0.mPrevious; // androidx.arch.core.internal.SafeIterableMap$Entry
        v2.mPrevious = v3; // androidx.arch.core.internal.SafeIterableMap$Entry
        goto L_00a4;
        v2 = v0.mPrevious; // androidx.arch.core.internal.SafeIterableMap$Entry
        v4.mEnd = v2; // androidx.arch.core.internal.SafeIterableMap$Entry
        v0.mNext = v1; // androidx.arch.core.internal.SafeIterableMap$Entry
        v0.mPrevious = v1; // androidx.arch.core.internal.SafeIterableMap$Entry
        v1 = v0.mValue; // java.lang.Object
        return v1;
    }

    public void onNestedPreScroll(android.view.View p0, int p1, int p2, int[] p3) {
        v1 = this;
        v0 = v1.mSize; // int
        return v0;
    }

    public void onNestedScroll(android.view.View p0, int p1, int p2, int p3, int p4) {
        v3 = this;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "[";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: androidx.arch.core.internal.SafeIterableMap.iterator -> java.util.Iterator
        result = androidx.arch.core.internal.SafeIterableMap.iterator(v3);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_0062;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        v2 = (java.util.Map$Entry) v0;
        // virtual: java.lang.Object.toString -> java.lang.String
        result = java.lang.Object.toString(v2);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_0022;
        v2 = ", ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        goto L_0022;
        v2 = "]";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v2 = result;
        return v2;
    }

}

// --- Inner/Anonymous class: SafeIterableMap$SupportRemove ---
// Decompiled from: Landroidx/arch/core/internal/SafeIterableMap$SupportRemove;
 interface SafeIterableMap$SupportRemove {


    public abstract void supportRemove(androidx.arch.core.internal.SafeIterableMap$Entry p0);

}

// --- Inner/Anonymous class: SafeIterableMap$ListIterator ---
// Decompiled from: Landroidx/arch/core/internal/SafeIterableMap$ListIterator;
 abstract class SafeIterableMap$ListIterator implements java.util.Iterator, androidx.arch.core.internal.SafeIterableMap$SupportRemove {


    // --- Instance Fields ---
     androidx.arch.core.internal.SafeIterableMap$Entry mExpectedEnd;
     androidx.arch.core.internal.SafeIterableMap$Entry mNext;

     void ListIterator(androidx.arch.core.internal.SafeIterableMap$Entry p0, androidx.arch.core.internal.SafeIterableMap$Entry p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mExpectedEnd = v2; // androidx.arch.core.internal.SafeIterableMap$Entry
        v0.mNext = v1; // androidx.arch.core.internal.SafeIterableMap$Entry
        return;
    }

    private androidx.arch.core.internal.SafeIterableMap$Entry nextNode() {
        v2 = this;
        v0 = v2.mNext; // androidx.arch.core.internal.SafeIterableMap$Entry
        v1 = v2.mExpectedEnd; // androidx.arch.core.internal.SafeIterableMap$Entry
        if (v0 == v1) goto L_0020;
        if (v1 != null) goto L_0016;
        goto L_0020;
        // virtual: androidx.arch.core.internal.SafeIterableMap$ListIterator.forward -> androidx.arch.core.internal.SafeIterableMap$Entry
        result = androidx.arch.core.internal.SafeIterableMap$ListIterator.forward(v2, v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    abstract int getMeasuredWidth();

    abstract int getNestedScrollAxes();

    public int getPaddingBottom() {
        v1 = this;
        v0 = v1.mNext; // androidx.arch.core.internal.SafeIterableMap$Entry
        if (v0 == null) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

    public int getPaddingLeft() {
        v1 = this;
        // virtual: androidx.arch.core.internal.SafeIterableMap$ListIterator.next -> java.util.Map$Entry
        result = androidx.arch.core.internal.SafeIterableMap$ListIterator.next(v1);
        v0 = result;
        return v0;
    }

    public int getPaddingRight() {
        v2 = this;
        v0 = v2.mNext; // androidx.arch.core.internal.SafeIterableMap$Entry
        // direct: androidx.arch.core.internal.SafeIterableMap$ListIterator.nextNode -> androidx.arch.core.internal.SafeIterableMap$Entry
        result = androidx.arch.core.internal.SafeIterableMap$ListIterator.nextNode(v2);
        v1 = result;
        v2.mNext = v1; // androidx.arch.core.internal.SafeIterableMap$Entry
        return v0;
    }

    public int getProgressCircleDiameter() {
        v1 = this;
        v2 = v7;
        v0 = v1.mExpectedEnd; // androidx.arch.core.internal.SafeIterableMap$Entry
        if (v0 != v2) goto L_0022;
        v0 = v1.mNext; // androidx.arch.core.internal.SafeIterableMap$Entry
        if (v2 != v0) goto L_0022;
        v0 = 0;
        v1.mNext = v0; // androidx.arch.core.internal.SafeIterableMap$Entry
        v1.mExpectedEnd = v0; // androidx.arch.core.internal.SafeIterableMap$Entry
        v0 = v1.mExpectedEnd; // androidx.arch.core.internal.SafeIterableMap$Entry
        if (v0 != v2) goto L_0036;
        // virtual: androidx.arch.core.internal.SafeIterableMap$ListIterator.backward -> androidx.arch.core.internal.SafeIterableMap$Entry
        result = androidx.arch.core.internal.SafeIterableMap$ListIterator.backward(v1, v0);
        v0 = result;
        v1.mExpectedEnd = v0; // androidx.arch.core.internal.SafeIterableMap$Entry
        v0 = v1.mNext; // androidx.arch.core.internal.SafeIterableMap$Entry
        if (v0 != v2) goto L_004a;
        // direct: androidx.arch.core.internal.SafeIterableMap$ListIterator.nextNode -> androidx.arch.core.internal.SafeIterableMap$Entry
        result = androidx.arch.core.internal.SafeIterableMap$ListIterator.nextNode(v1);
        v0 = result;
        v1.mNext = v0; // androidx.arch.core.internal.SafeIterableMap$Entry
        return;
    }

}

// --- Inner/Anonymous class: SafeIterableMap$AscendingIterator ---
// Decompiled from: Landroidx/arch/core/internal/SafeIterableMap$AscendingIterator;
 class SafeIterableMap$AscendingIterator extends androidx.arch.core.internal.SafeIterableMap$ListIterator {


     void AscendingIterator(androidx.arch.core.internal.SafeIterableMap$Entry p0, androidx.arch.core.internal.SafeIterableMap$Entry p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new androidx.arch.core.internal.SafeIterableMap$ListIterator(v1, v2); */ androidx.arch.core.internal.SafeIterableMap$ListIterator.<init>(v0, v1, v2);
        return;
    }

     void updateRingColor(float p0, androidx.swiperefreshlayout.widget.CircularProgressDrawable$Ring p1) {
        v1 = this;
        v2 = p0;
        v0 = v2.mPrevious; // androidx.arch.core.internal.SafeIterableMap$Entry
        return v0;
    }

     void AscendingIterator(androidx.swiperefreshlayout.widget.SwipeRefreshLayout p0) {
        v1 = this;
        v2 = p0;
        v0 = v2.mNext; // androidx.arch.core.internal.SafeIterableMap$Entry
        return v0;
    }

}

// --- Inner/Anonymous class: SafeIterableMap$DescendingIterator ---
// Decompiled from: Landroidx/arch/core/internal/SafeIterableMap$DescendingIterator;
 class SafeIterableMap$DescendingIterator extends androidx.arch.core.internal.SafeIterableMap$ListIterator {


     void DescendingIterator(androidx.arch.core.internal.SafeIterableMap$Entry p0, androidx.arch.core.internal.SafeIterableMap$Entry p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new androidx.arch.core.internal.SafeIterableMap$ListIterator(v1, v2); */ androidx.arch.core.internal.SafeIterableMap$ListIterator.<init>(v0, v1, v2);
        return;
    }

     void applyTransformation(float p0, android.view.animation.Transformation p1) {
        v1 = this;
        v2 = p0;
        v0 = v2.mNext; // androidx.arch.core.internal.SafeIterableMap$Entry
        return v0;
    }

     void DescendingIterator(androidx.swiperefreshlayout.widget.SwipeRefreshLayout p0) {
        v1 = this;
        v2 = p0;
        v0 = v2.mPrevious; // androidx.arch.core.internal.SafeIterableMap$Entry
        return v0;
    }

}

// --- Inner/Anonymous class: SafeIterableMap$Entry ---
// Decompiled from: Landroidx/arch/core/internal/SafeIterableMap$Entry;
 class SafeIterableMap$Entry implements java.util.Map$Entry {


    // --- Instance Fields ---
    final java.lang.Object mKey;
     androidx.arch.core.internal.SafeIterableMap$Entry mNext;
     androidx.arch.core.internal.SafeIterableMap$Entry mPrevious;
    final java.lang.Object mValue;

     void Entry(java.lang.Object p0, java.lang.Object p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mKey = v1; // java.lang.Object
        v0.mValue = v2; // java.lang.Object
        return;
    }

    public void onAnimationEnd(android.view.animation.Animation p0) {
        v5 = this;
        v6 = p0;
        v0 = 1;
        if (v6 != v5) goto L_0010;
        return v0;
        v1 = (v6 instanceof androidx.arch.core.internal.SafeIterableMap$Entry) ? 1 : 0;
        v2 = 0;
        if (v1 != null) goto L_001c;
        return v2;
        v1 = v6;
        v1 = (androidx.arch.core.internal.SafeIterableMap$Entry) v0;
        v3 = v5.mKey; // java.lang.Object
        v4 = v1.mKey; // java.lang.Object
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v3, v4);
        v3 = result;
        if (v3 == null) goto L_004c;
        v3 = v5.mValue; // java.lang.Object
        v4 = v1.mValue; // java.lang.Object
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v3, v4);
        v3 = result;
        if (v3 == null) goto L_004c;
        goto L_004e;
        v0 = 0;
        return v0;
    }

    public void onAnimationRepeat(android.view.animation.Animation p0) {
        v1 = this;
        v0 = v1.mKey; // java.lang.Object
        return v0;
    }

    public void onAnimationStart(android.view.animation.Animation p0) {
        v1 = this;
        v0 = v1.mValue; // java.lang.Object
        return v0;
    }

    public void Entry(androidx.swiperefreshlayout.widget.SwipeRefreshLayout p0) {
        v2 = this;
        v0 = v2.mKey; // java.lang.Object
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v0);
        v0 = result;
        v1 = v2.mValue; // java.lang.Object
        // virtual: java.lang.Object.hashCode -> int
        result = java.lang.Object.hashCode(v1);
        v1 = result;
        v0 ^= v1;
        return v0;
    }

    public void applyTransformation(float p0, android.view.animation.Transformation p1) {
        v2 = this;
        v3 = p0;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "An entry modification is not supported";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void Entry(androidx.swiperefreshlayout.widget.SwipeRefreshLayout p0) {
        v2 = this;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = v2.mKey; // java.lang.Object
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = "=";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mValue; // java.lang.Object
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        return v0;
    }

}

// --- Inner/Anonymous class: SafeIterableMap$IteratorWithAdditions ---
// Decompiled from: Landroidx/arch/core/internal/SafeIterableMap$IteratorWithAdditions;
 class SafeIterableMap$IteratorWithAdditions implements java.util.Iterator, androidx.arch.core.internal.SafeIterableMap$SupportRemove {


    // --- Instance Fields ---
    private boolean mBeforeStart;
    private androidx.arch.core.internal.SafeIterableMap$Entry mCurrent;
    final androidx.arch.core.internal.SafeIterableMap this$0;

     void IteratorWithAdditions(androidx.arch.core.internal.SafeIterableMap p0) {
        v0 = this;
        v1 = p0;
        v0.this$0 = v1; // androidx.arch.core.internal.SafeIterableMap
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v1 = 1;
        v0.mBeforeStart = v1; // boolean
        return;
    }

    public void addView(android.view.View p0) {
        v3 = this;
        v0 = v3.mBeforeStart; // boolean
        v1 = 1;
        v2 = 0;
        if (v0 == null) goto L_0022;
        v0 = v3.this$0; // androidx.arch.core.internal.SafeIterableMap
        v0 = v0.mStart; // androidx.arch.core.internal.SafeIterableMap$Entry
        if (v0 == null) goto L_001e;
        goto L_0020;
        v1 = 0;
        return v1;
        v0 = v3.mCurrent; // androidx.arch.core.internal.SafeIterableMap$Entry
        if (v0 == null) goto L_0034;
        v0 = v0.mNext; // androidx.arch.core.internal.SafeIterableMap$Entry
        if (v0 == null) goto L_0034;
        goto L_0036;
        v1 = 0;
        return v1;
    }

    public void animateOffsetToCorrectPosition(int p0, android.view.animation.Animation$AnimationListener p1) {
        v1 = this;
        // virtual: androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions.next -> java.util.Map$Entry
        result = androidx.arch.core.internal.SafeIterableMap$IteratorWithAdditions.next(v1);
        v0 = result;
        return v0;
    }

    public void animateOffsetToStartPosition(int p0, android.view.animation.Animation$AnimationListener p1) {
        v1 = this;
        v0 = v1.mBeforeStart; // boolean
        if (v0 == null) goto L_0020;
        v0 = 0;
        v1.mBeforeStart = v0; // boolean
        v0 = v1.this$0; // androidx.arch.core.internal.SafeIterableMap
        v0 = v0.mStart; // androidx.arch.core.internal.SafeIterableMap$Entry
        v1.mCurrent = v0; // androidx.arch.core.internal.SafeIterableMap$Entry
        goto L_0034;
        v0 = v1.mCurrent; // androidx.arch.core.internal.SafeIterableMap$Entry
        if (v0 == null) goto L_002e;
        v0 = v0.mNext; // androidx.arch.core.internal.SafeIterableMap$Entry
        goto L_0030;
        v0 = 0;
        v1.mCurrent = v0; // androidx.arch.core.internal.SafeIterableMap$Entry
        v0 = v1.mCurrent; // androidx.arch.core.internal.SafeIterableMap$Entry
        return v0;
    }

    public boolean canChildScrollUp() {
        v1 = this;
        v2 = v7;
        v0 = v1.mCurrent; // androidx.arch.core.internal.SafeIterableMap$Entry
        if (v2 != v0) goto L_0026;
        v0 = v0.mPrevious; // androidx.arch.core.internal.SafeIterableMap$Entry
        v1.mCurrent = v0; // androidx.arch.core.internal.SafeIterableMap$Entry
        if (v0 != null) goto L_0020;
        v0 = 1;
        goto L_0022;
        v0 = 0;
        v1.mBeforeStart = v0; // boolean
        return;
    }

}
