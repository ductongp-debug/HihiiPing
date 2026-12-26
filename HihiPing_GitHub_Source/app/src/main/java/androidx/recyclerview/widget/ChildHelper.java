package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/ChildHelper;
 class ChildHelper {

    // --- Static Fields ---
    private static final boolean DEBUG;
    private static java.lang.String TAG;

    // --- Instance Fields ---
    final androidx.recyclerview.widget.ChildHelper$Bucket mBucket;
    final androidx.recyclerview.widget.ChildHelper$Callback mCallback;
    final java.util.List mHiddenViews;

    static {
        v0 = "ChildrenHelper";
        androidx.recyclerview.widget.ChildHelper.TAG = v0; // static java.lang.String
        return;
    }

     void ChildHelper(androidx.recyclerview.widget.ChildHelper$Callback p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v1.mCallback = v2; // androidx.recyclerview.widget.ChildHelper$Callback
        v0 = new androidx.recyclerview.widget.ChildHelper$Bucket();
        v0 = /* new androidx.recyclerview.widget.ChildHelper$Bucket(); */ androidx.recyclerview.widget.ChildHelper$Bucket.<init>(v0);
        v1.mBucket = v0; // androidx.recyclerview.widget.ChildHelper$Bucket
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mHiddenViews = v0; // java.util.List
        return;
    }

    private int getOffset(int p0) {
        v5 = this;
        v6 = p0;
        v0 = -1;
        if (v6 >= 0) goto L_0010;
        return v0;
        v1 = v5.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        // interface: androidx.recyclerview.widget.ChildHelper$Callback.getChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper$Callback.getChildCount(v1);
        v1 = result;
        v2 = v6;
        if (v2 >= v1) goto L_0056;
        v3 = v5.mBucket; // androidx.recyclerview.widget.ChildHelper$Bucket
        // virtual: androidx.recyclerview.widget.ChildHelper$Bucket.countOnesBefore -> int
        result = androidx.recyclerview.widget.ChildHelper$Bucket.countOnesBefore(v3, v2);
        v3 = result;
        v4 = v2 - v3;
        v4 = v6 - v4;
        if (v4 != null) goto L_0052;
        v0 = v5.mBucket; // androidx.recyclerview.widget.ChildHelper$Bucket
        // virtual: androidx.recyclerview.widget.ChildHelper$Bucket.get -> boolean
        result = androidx.recyclerview.widget.ChildHelper$Bucket.get(v0, v2);
        v0 = result;
        if (v0 == null) goto L_0050;
        v2 = v2 + 1;
        goto L_003a;
        return v2;
        v2 += v4;
        goto L_001e;
        return v0;
    }

    private void hideViewInternal(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mHiddenViews; // java.util.List
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v2);
        v0 = v1.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        androidx.recyclerview.widget.ChildHelper$Callback.onEnteredHiddenState(v0, v2);
        return;
    }

    private boolean unhideViewInternal(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mHiddenViews; // java.util.List
        // interface: java.util.List.remove -> boolean
        result = java.util.List.remove(v0, v2);
        v0 = result;
        if (v0 == null) goto L_0026;
        v0 = v1.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        androidx.recyclerview.widget.ChildHelper$Callback.onLeftHiddenState(v0, v2);
        v0 = 1;
        return v0;
        v0 = 0;
        return v0;
    }

     void method_28936() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        if (v4 >= 0) goto L_0022;
        v0 = v2.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        // interface: androidx.recyclerview.widget.ChildHelper$Callback.getChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper$Callback.getChildCount(v0);
        v0 = result;
        goto L_002a;
        // direct: androidx.recyclerview.widget.ChildHelper.getOffset -> int
        result = androidx.recyclerview.widget.ChildHelper.getOffset(v2, v4);
        v0 = result;
        v1 = v2.mBucket; // androidx.recyclerview.widget.ChildHelper$Bucket
        androidx.recyclerview.widget.ChildHelper$Bucket.insert(v1, v0, v5);
        if (v5 == null) goto L_003e;
        androidx.recyclerview.widget.ChildHelper.hideViewInternal(v2, v3);
        v1 = v2.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        androidx.recyclerview.widget.ChildHelper$Callback.addView(v1, v3, v0);
        return;
    }

     void method_28937() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = -1;
        androidx.recyclerview.widget.ChildHelper.addView(v1, v2, v0, v3);
        return;
    }

     void method_28938() {
        v2 = this;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        if (v4 >= 0) goto L_0026;
        v0 = v2.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        // interface: androidx.recyclerview.widget.ChildHelper$Callback.getChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper$Callback.getChildCount(v0);
        v0 = result;
        goto L_002e;
        // direct: androidx.recyclerview.widget.ChildHelper.getOffset -> int
        result = androidx.recyclerview.widget.ChildHelper.getOffset(v2, v4);
        v0 = result;
        v1 = v2.mBucket; // androidx.recyclerview.widget.ChildHelper$Bucket
        androidx.recyclerview.widget.ChildHelper$Bucket.insert(v1, v0, v6);
        if (v6 == null) goto L_0042;
        androidx.recyclerview.widget.ChildHelper.hideViewInternal(v2, v3);
        v1 = v2.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        androidx.recyclerview.widget.ChildHelper$Callback.attachViewToParent(v1, v3, v0, v5);
        return;
    }

     void method_28939() {
        v2 = this;
        v3 = v8;
        // direct: androidx.recyclerview.widget.ChildHelper.getOffset -> int
        result = androidx.recyclerview.widget.ChildHelper.getOffset(v2, v3);
        v0 = result;
        v1 = v2.mBucket; // androidx.recyclerview.widget.ChildHelper$Bucket
        // virtual: androidx.recyclerview.widget.ChildHelper$Bucket.remove -> boolean
        result = androidx.recyclerview.widget.ChildHelper$Bucket.remove(v1, v0);
        v1 = v2.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        androidx.recyclerview.widget.ChildHelper$Callback.detachViewFromParent(v1, v0);
        return;
    }

     void method_28940() {
        v5 = this;
        v6 = v11;
        v0 = v5.mHiddenViews; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0062;
        v2 = v5.mHiddenViews; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v1);
        v2 = result;
        v2 = (android.view.View) v0;
        v3 = v5.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        // interface: androidx.recyclerview.widget.ChildHelper$Callback.getChildViewHolder -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.ChildHelper$Callback.getChildViewHolder(v3, v2);
        v3 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.getLayoutPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.getLayoutPosition(v3);
        v4 = result;
        if (v4 != v6) goto L_005c;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isInvalid -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isInvalid(v3);
        v4 = result;
        if (v4 != null) goto L_005c;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isRemoved -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isRemoved(v3);
        v4 = result;
        if (v4 != null) goto L_005c;
        return v2;
        v1 = v1 + 1;
        goto L_0016;
        v1 = 0;
        return v1;
    }

     void method_28941() {
        v2 = this;
        v3 = v8;
        // direct: androidx.recyclerview.widget.ChildHelper.getOffset -> int
        result = androidx.recyclerview.widget.ChildHelper.getOffset(v2, v3);
        v0 = result;
        v1 = v2.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        // interface: androidx.recyclerview.widget.ChildHelper$Callback.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper$Callback.getChildAt(v1, v0);
        v1 = result;
        return v1;
    }

     void method_28942() {
        v2 = this;
        v0 = v2.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        // interface: androidx.recyclerview.widget.ChildHelper$Callback.getChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper$Callback.getChildCount(v0);
        v0 = result;
        v1 = v2.mHiddenViews; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v1);
        v1 = result;
        v0 -= v1;
        return v0;
    }

     void method_28944() {
        v1 = this;
        v2 = v7;
        v0 = v1.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        // interface: androidx.recyclerview.widget.ChildHelper$Callback.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper$Callback.getChildAt(v0, v2);
        v0 = result;
        return v0;
    }

     void method_28945() {
        v1 = this;
        v0 = v1.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        // interface: androidx.recyclerview.widget.ChildHelper$Callback.getChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper$Callback.getChildCount(v0);
        v0 = result;
        return v0;
    }

     void method_28946() {
        v4 = this;
        v5 = v10;
        v0 = v4.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        // interface: androidx.recyclerview.widget.ChildHelper$Callback.indexOfChild -> int
        result = androidx.recyclerview.widget.ChildHelper$Callback.indexOfChild(v0, v5);
        v0 = result;
        if (v0 < 0) goto L_002a;
        v1 = v4.mBucket; // androidx.recyclerview.widget.ChildHelper$Bucket
        androidx.recyclerview.widget.ChildHelper$Bucket.set(v1, v0);
        androidx.recyclerview.widget.ChildHelper.hideViewInternal(v4, v5);
        return;
        v1 = new java.lang.IllegalArgumentException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "view is not a child, cannot hide ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
    }

     void method_28948() {
        v3 = this;
        v4 = v9;
        v0 = v3.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        // interface: androidx.recyclerview.widget.ChildHelper$Callback.indexOfChild -> int
        result = androidx.recyclerview.widget.ChildHelper$Callback.indexOfChild(v0, v4);
        v0 = result;
        v1 = -1;
        if (v0 != v1) goto L_001c;
        return v1;
        v2 = v3.mBucket; // androidx.recyclerview.widget.ChildHelper$Bucket
        // virtual: androidx.recyclerview.widget.ChildHelper$Bucket.get -> boolean
        result = androidx.recyclerview.widget.ChildHelper$Bucket.get(v2, v0);
        v2 = result;
        if (v2 == null) goto L_002e;
        return v1;
        v1 = v3.mBucket; // androidx.recyclerview.widget.ChildHelper$Bucket
        // virtual: androidx.recyclerview.widget.ChildHelper$Bucket.countOnesBefore -> int
        result = androidx.recyclerview.widget.ChildHelper$Bucket.countOnesBefore(v1, v0);
        v1 = result;
        v1 = v0 - v1;
        return v1;
    }

     void method_28949() {
        v1 = this;
        v2 = v7;
        v0 = v1.mHiddenViews; // java.util.List
        // interface: java.util.List.contains -> boolean
        result = java.util.List.contains(v0, v2);
        v0 = result;
        return v0;
    }

     void method_28950() {
        v3 = this;
        v0 = v3.mBucket; // androidx.recyclerview.widget.ChildHelper$Bucket
        androidx.recyclerview.widget.ChildHelper$Bucket.reset(v0);
        v0 = v3.mHiddenViews; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_004c;
        v1 = v3.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        v2 = v3.mHiddenViews; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v0);
        v2 = result;
        v2 = (android.view.View) v0;
        androidx.recyclerview.widget.ChildHelper$Callback.onLeftHiddenState(v1, v2);
        v1 = v3.mHiddenViews; // java.util.List
        // interface: java.util.List.remove -> java.lang.Object
        result = java.util.List.remove(v1, v0);
        v0 = v0 + -1;
        goto L_001e;
        v0 = v3.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        androidx.recyclerview.widget.ChildHelper$Callback.removeAllViews(v0);
        return;
    }

     void method_28951() {
        v2 = this;
        v3 = v8;
        v0 = v2.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        // interface: androidx.recyclerview.widget.ChildHelper$Callback.indexOfChild -> int
        result = androidx.recyclerview.widget.ChildHelper$Callback.indexOfChild(v0, v3);
        v0 = result;
        if (v0 >= 0) goto L_001a;
        return;
        v1 = v2.mBucket; // androidx.recyclerview.widget.ChildHelper$Bucket
        // virtual: androidx.recyclerview.widget.ChildHelper$Bucket.remove -> boolean
        result = androidx.recyclerview.widget.ChildHelper$Bucket.remove(v1, v0);
        v1 = result;
        if (v1 == null) goto L_0030;
        // direct: androidx.recyclerview.widget.ChildHelper.unhideViewInternal -> boolean
        result = androidx.recyclerview.widget.ChildHelper.unhideViewInternal(v2, v3);
        v1 = v2.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        androidx.recyclerview.widget.ChildHelper$Callback.removeViewAt(v1, v0);
        return;
    }

     void method_28952() {
        v3 = this;
        v4 = v9;
        // direct: androidx.recyclerview.widget.ChildHelper.getOffset -> int
        result = androidx.recyclerview.widget.ChildHelper.getOffset(v3, v4);
        v0 = result;
        v1 = v3.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        // interface: androidx.recyclerview.widget.ChildHelper$Callback.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper$Callback.getChildAt(v1, v0);
        v1 = result;
        if (v1 != null) goto L_0022;
        return;
        v2 = v3.mBucket; // androidx.recyclerview.widget.ChildHelper$Bucket
        // virtual: androidx.recyclerview.widget.ChildHelper$Bucket.remove -> boolean
        result = androidx.recyclerview.widget.ChildHelper$Bucket.remove(v2, v0);
        v2 = result;
        if (v2 == null) goto L_0038;
        // direct: androidx.recyclerview.widget.ChildHelper.unhideViewInternal -> boolean
        result = androidx.recyclerview.widget.ChildHelper.unhideViewInternal(v3, v1);
        v2 = v3.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        androidx.recyclerview.widget.ChildHelper$Callback.removeViewAt(v2, v0);
        return;
    }

     void method_28953() {
        v3 = this;
        v4 = v9;
        v0 = v3.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        // interface: androidx.recyclerview.widget.ChildHelper$Callback.indexOfChild -> int
        result = androidx.recyclerview.widget.ChildHelper$Callback.indexOfChild(v0, v4);
        v0 = result;
        v1 = 1;
        v2 = -1;
        if (v0 != v2) goto L_0024;
        // direct: androidx.recyclerview.widget.ChildHelper.unhideViewInternal -> boolean
        result = androidx.recyclerview.widget.ChildHelper.unhideViewInternal(v3, v4);
        return v1;
        v2 = v3.mBucket; // androidx.recyclerview.widget.ChildHelper$Bucket
        // virtual: androidx.recyclerview.widget.ChildHelper$Bucket.get -> boolean
        result = androidx.recyclerview.widget.ChildHelper$Bucket.get(v2, v0);
        v2 = result;
        if (v2 == null) goto L_0050;
        v2 = v3.mBucket; // androidx.recyclerview.widget.ChildHelper$Bucket
        // virtual: androidx.recyclerview.widget.ChildHelper$Bucket.remove -> boolean
        result = androidx.recyclerview.widget.ChildHelper$Bucket.remove(v2, v0);
        // direct: androidx.recyclerview.widget.ChildHelper.unhideViewInternal -> boolean
        result = androidx.recyclerview.widget.ChildHelper.unhideViewInternal(v3, v4);
        v2 = v3.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        androidx.recyclerview.widget.ChildHelper$Callback.removeViewAt(v2, v0);
        return v1;
        v1 = 0;
        return v1;
    }

    public void method_28954() {
        v2 = this;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = v2.mBucket; // androidx.recyclerview.widget.ChildHelper$Bucket
        // virtual: androidx.recyclerview.widget.ChildHelper$Bucket.toString -> java.lang.String
        result = androidx.recyclerview.widget.ChildHelper$Bucket.toString(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ", hidden list:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mHiddenViews; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        return v0;
    }

     void method_28955() {
        v4 = this;
        v5 = v10;
        v0 = v4.mCallback; // androidx.recyclerview.widget.ChildHelper$Callback
        // interface: androidx.recyclerview.widget.ChildHelper$Callback.indexOfChild -> int
        result = androidx.recyclerview.widget.ChildHelper$Callback.indexOfChild(v0, v5);
        v0 = result;
        if (v0 < 0) goto L_006a;
        v1 = v4.mBucket; // androidx.recyclerview.widget.ChildHelper$Bucket
        // virtual: androidx.recyclerview.widget.ChildHelper$Bucket.get -> boolean
        result = androidx.recyclerview.widget.ChildHelper$Bucket.get(v1, v0);
        v1 = result;
        if (v1 == null) goto L_003a;
        v1 = v4.mBucket; // androidx.recyclerview.widget.ChildHelper$Bucket
        androidx.recyclerview.widget.ChildHelper$Bucket.clear(v1, v0);
        // direct: androidx.recyclerview.widget.ChildHelper.unhideViewInternal -> boolean
        result = androidx.recyclerview.widget.ChildHelper.unhideViewInternal(v4, v5);
        return;
        v1 = new java.lang.RuntimeException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "trying to unhide a view that was not hidden";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.RuntimeException(v2); */ java.lang.RuntimeException.<init>(v1, v2);
        throw v1;
        v1 = new java.lang.IllegalArgumentException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "view is not a child, cannot hide ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
    }

}
