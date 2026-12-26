package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/GapWorker;
final class GapWorker implements java.lang.Runnable {

    // --- Static Fields ---
    static final java.lang.ThreadLocal sGapWorker;
    static java.util.Comparator sTaskComparator;

    // --- Instance Fields ---
     long mFrameIntervalNs;
     long mPostTimeNs;
     java.util.ArrayList mRecyclerViews;
    private java.util.ArrayList mTasks;

    static {
        v0 = new java.lang.ThreadLocal();
        v0 = /* new java.lang.ThreadLocal(); */ java.lang.ThreadLocal.<init>(v0);
        androidx.recyclerview.widget.GapWorker.sGapWorker = v0; // static java.lang.ThreadLocal
        v0 = new androidx.recyclerview.widget.GapWorker$1();
        v0 = /* new androidx.recyclerview.widget.GapWorker$1(); */ androidx.recyclerview.widget.GapWorker$1.<init>(v0);
        androidx.recyclerview.widget.GapWorker.sTaskComparator = v0; // static java.util.Comparator
        return;
    }

     void GapWorker() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mRecyclerViews = v0; // java.util.ArrayList
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mTasks = v0; // java.util.ArrayList
        return;
    }

    private void buildTaskList() {
        v12 = this;
        v0 = v12.mRecyclerViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        v2 = 0;
        v3 = 0;
        if (v2 >= v0) goto L_0050;
        v4 = v12.mRecyclerViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v2);
        v4 = result;
        v4 = (androidx.recyclerview.widget.RecyclerView) v0;
        // virtual: androidx.recyclerview.widget.RecyclerView.getWindowVisibility -> int
        result = androidx.recyclerview.widget.RecyclerView.getWindowVisibility(v4);
        v5 = result;
        if (v5 != null) goto L_004a;
        v5 = v4.mPrefetchRegistry; // androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl
        androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl.collectPrefetchPositionsFromView(v5, v4, v3);
        v3 = v4.mPrefetchRegistry; // androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl
        v3 = v3.mCount; // int
        v1 += v3;
        v2 = v2 + 1;
        goto L_0014;
        v2 = v12.mTasks; // java.util.ArrayList
        java.util.ArrayList.ensureCapacity(v2, v1);
        v2 = 0;
        v4 = 0;
        if (v4 >= v0) goto L_0126;
        v5 = v12.mRecyclerViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v5, v4);
        v5 = result;
        v5 = (androidx.recyclerview.widget.RecyclerView) v0;
        // virtual: androidx.recyclerview.widget.RecyclerView.getWindowVisibility -> int
        result = androidx.recyclerview.widget.RecyclerView.getWindowVisibility(v5);
        v6 = result;
        if (v6 == null) goto L_0080;
        goto L_0120;
        v6 = v5.mPrefetchRegistry; // androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl
        v7 = v6.mPrefetchDx; // int
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v7);
        v7 = result;
        v8 = v6.mPrefetchDy; // int
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v8);
        v8 = result;
        v7 += v8;
        v8 = 0;
        v9 = v6.mCount; // int
        v9 = v9 * 2;
        if (v8 >= v9) goto L_0120;
        v9 = v12.mTasks; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v9);
        v9 = result;
        if (v2 < v9) goto L_00d2;
        v9 = new androidx.recyclerview.widget.GapWorker$Task();
        v9 = /* new androidx.recyclerview.widget.GapWorker$Task(); */ androidx.recyclerview.widget.GapWorker$Task.<init>(v9);
        v10 = v12.mTasks; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v10, v9);
        goto L_00e2;
        v9 = v12.mTasks; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v9, v2);
        v9 = result;
        v9 = (androidx.recyclerview.widget.GapWorker$Task) v0;
        v10 = v6.mPrefetchArray; // int[]
        v11 = v8 + 1;
        v10 = v0[v10];
        if (v10 > v7) goto L_00f6;
        v11 = 1;
        goto L_00f8;
        v11 = 0;
        v9.immediate = v11; // boolean
        v9.viewVelocity = v7; // int
        v9.distanceToItem = v10; // int
        v9.view = v5; // androidx.recyclerview.widget.RecyclerView
        v11 = v6.mPrefetchArray; // int[]
        v11 = v0[v11];
        v9.position = v11; // int
        v2 = v2 + 1;
        v8 = v8 + 2;
        goto L_00a0;
        v4 = v4 + 1;
        goto L_005e;
        v3 = v12.mTasks; // java.util.ArrayList
        v4 = androidx.recyclerview.widget.GapWorker.sTaskComparator; // static java.util.Comparator
        java.util.Collections.sort(v3, v4);
        return;
    }

    private void flushTaskWithDeadline(androidx.recyclerview.widget.GapWorker$Task p0, long p1) {
        v4 = this;
        v5 = p0;
        v6 = v0;
        v0 = v5.immediate; // boolean
        if (v0 == null) goto L_0020;
        v0 = 9223372036854775807L;
        goto L_0022;
        v0 = v6;
        v2 = v5.view; // androidx.recyclerview.widget.RecyclerView
        v3 = v5.position; // int
        // direct: androidx.recyclerview.widget.GapWorker.prefetchPositionWithDeadline -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.GapWorker.prefetchPositionWithDeadline(v4, v2, v3, v0, v1);
        v2 = result;
        if (v2 == null) goto L_006c;
        v3 = v2.mNestedRecyclerView; // java.lang.ref.WeakReference
        if (v3 == null) goto L_006c;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isBound -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isBound(v2);
        v3 = result;
        if (v3 == null) goto L_006c;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isInvalid -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isInvalid(v2);
        v3 = result;
        if (v3 != null) goto L_006c;
        v3 = v2.mNestedRecyclerView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v3);
        v3 = result;
        v3 = (androidx.recyclerview.widget.RecyclerView) v0;
        androidx.recyclerview.widget.GapWorker.prefetchInnerRecyclerViewWithDeadline(v4, v3, v6, v7);
        return;
    }

    private void flushTasksWithDeadline(long p0) {
        v3 = this;
        v4 = v0;
        v0 = 0;
        v1 = v3.mTasks; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_0046;
        v1 = v3.mTasks; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (androidx.recyclerview.widget.GapWorker$Task) v0;
        v2 = v1.view; // androidx.recyclerview.widget.RecyclerView
        if (v2 != null) goto L_0034;
        goto L_0046;
        androidx.recyclerview.widget.GapWorker.flushTaskWithDeadline(v3, v1, v4, v5);
        androidx.recyclerview.widget.GapWorker$Task.clear(v1);
        v0 = v0 + 1;
        goto L_000a;
        return;
    }

    static boolean isPrefetchPositionAttached(androidx.recyclerview.widget.RecyclerView p0, int p1) {
        v5 = p0;
        v6 = p1;
        v0 = v5.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_004c;
        v2 = v5.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt(v2, v1);
        v2 = result;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v2);
        v3 = result;
        v4 = v3.mPosition; // int
        if (v4 != v6) goto L_0046;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isInvalid -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isInvalid(v3);
        v4 = result;
        if (v4 != null) goto L_0046;
        v4 = 1;
        return v4;
        v1 = v1 + 1;
        goto L_0016;
        v1 = 0;
        return v1;
    }

    private void prefetchInnerRecyclerViewWithDeadline(androidx.recyclerview.widget.RecyclerView p0, long p1) {
        v3 = this;
        v4 = p0;
        v5 = v0;
        if (v4 != null) goto L_0012;
        return;
        v0 = v4.mDataSetHasChangedAfterLayout; // boolean
        if (v0 == null) goto L_0030;
        v0 = v4.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount(v0);
        v0 = result;
        if (v0 == null) goto L_0030;
        androidx.recyclerview.widget.RecyclerView.removeAndRecycleViews(v4);
        v0 = v4.mPrefetchRegistry; // androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl
        v1 = 1;
        androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl.collectPrefetchPositionsFromView(v0, v4, v1);
        v1 = v0.mCount; // int
        if (v1 == null) goto L_0094;
        v1 = "RV Nested Prefetch";
        androidx.core.os.TraceCompat.beginSection(v1);
        v1 = v4.mState; // androidx.recyclerview.widget.RecyclerView$State
        v2 = v4.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        androidx.recyclerview.widget.RecyclerView$State.prepareForNestedPrefetch(v1, v2);
        v1 = 0;
        v2 = v0.mCount; // int
        v2 = v2 * 2;
        if (v1 >= v2) goto L_0082;
        v2 = v0.mPrefetchArray; // int[]
        v2 = v0[v2];
        // direct: androidx.recyclerview.widget.GapWorker.prefetchPositionWithDeadline -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.GapWorker.prefetchPositionWithDeadline(v3, v4, v2, v5, v6);
        v1 = v1 + 2;
        goto L_0060;
        androidx.core.os.TraceCompat.endSection();
        goto L_0094;
        v1 = exception;
        androidx.core.os.TraceCompat.endSection();
        throw v1;
        return;
    }

    private androidx.recyclerview.widget.RecyclerView$ViewHolder prefetchPositionWithDeadline(androidx.recyclerview.widget.RecyclerView p0, int p1, long p2) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = v0;
        // static: androidx.recyclerview.widget.GapWorker.isPrefetchPositionAttached -> boolean
        result = androidx.recyclerview.widget.GapWorker.isPrefetchPositionAttached(v5, v6);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_0020;
        return v1;
        v0 = v5.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        v2 = 0;
        androidx.recyclerview.widget.RecyclerView.onEnterLayoutOrScroll(v5);
        // virtual: androidx.recyclerview.widget.RecyclerView$Recycler.tryGetViewHolderForPositionByDeadline -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView$Recycler.tryGetViewHolderForPositionByDeadline(v0, v6, v2, v7, v8);
        v1 = result;
        if (v1 == null) goto L_0068;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isBound -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isBound(v1);
        v3 = result;
        if (v3 == null) goto L_005c;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isInvalid -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isInvalid(v1);
        v3 = result;
        if (v3 != null) goto L_005c;
        v3 = v1.itemView; // android.view.View
        androidx.recyclerview.widget.RecyclerView$Recycler.recycleView(v0, v3);
        goto L_0068;
        androidx.recyclerview.widget.RecyclerView$Recycler.addViewHolderToRecycledViewPool(v0, v1, v2);
        goto L_0068;
        v3 = exception;
        goto L_0074;
        androidx.recyclerview.widget.RecyclerView.onExitLayoutOrScroll(v5, v2);
        return v1;
        v3 = exception;
        androidx.recyclerview.widget.RecyclerView.onExitLayoutOrScroll(v5, v2);
        throw v3;
    }

    public void method_29286() {
        v1 = this;
        v2 = v7;
        v0 = v1.mRecyclerViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        return;
    }

     void method_29291() {
        v5 = this;
        v6 = v13;
        v7 = v14;
        v8 = v15;
        // virtual: androidx.recyclerview.widget.RecyclerView.isAttachedToWindow -> boolean
        result = androidx.recyclerview.widget.RecyclerView.isAttachedToWindow(v6);
        v0 = result;
        if (v0 == null) goto L_003e;
        v0 = v5.mPostTimeNs; // long
        v2 = 0L;
        v4 = cmp-long(v0, v2);
        if (v4 != null) goto L_003e;
        // virtual: androidx.recyclerview.widget.RecyclerView.getNanoTime -> long
        result = androidx.recyclerview.widget.RecyclerView.getNanoTime(v6);
        v0 = result;
        v5.mPostTimeNs = v0; // long
        // virtual: androidx.recyclerview.widget.RecyclerView.post -> boolean
        result = androidx.recyclerview.widget.RecyclerView.post(v6, v5);
        v0 = v6.mPrefetchRegistry; // androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl
        androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl.setPrefetchVector(v0, v7, v8);
        return;
    }

     void method_29292() {
        v0 = this;
        v1 = v0;
        androidx.recyclerview.widget.GapWorker.buildTaskList(v0);
        androidx.recyclerview.widget.GapWorker.flushTasksWithDeadline(v0, v1, v2);
        return;
    }

    public void method_29295() {
        v1 = this;
        v2 = v7;
        v0 = v1.mRecyclerViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v2);
        v0 = result;
        return;
    }

    public void method_29296() {
        v9 = this;
        v0 = 0L;
        v2 = "RV Prefetch";
        androidx.core.os.TraceCompat.beginSection(v2);
        v2 = v9.mRecyclerViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v2);
        v2 = result;
        if (v2 == null) goto L_0030;
        v9.mPostTimeNs = v0; // long
        androidx.core.os.TraceCompat.endSection();
        return;
        v2 = v9.mRecyclerViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        v3 = 0L;
        v5 = 0;
        if (v5 >= v2) goto L_007a;
        v6 = v9.mRecyclerViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v6, v5);
        v6 = result;
        v6 = (androidx.recyclerview.widget.RecyclerView) v0;
        // virtual: androidx.recyclerview.widget.RecyclerView.getWindowVisibility -> int
        result = androidx.recyclerview.widget.RecyclerView.getWindowVisibility(v6);
        v7 = result;
        if (v7 != null) goto L_0074;
        // virtual: androidx.recyclerview.widget.RecyclerView.getDrawingTime -> long
        result = androidx.recyclerview.widget.RecyclerView.getDrawingTime(v6);
        v7 = result;
        // static: java.lang.Math.max -> long
        result = java.lang.Math.max(v7, v8, v3, v4);
        v7 = result;
        v3 = v7;
        v5 = v5 + 1;
        goto L_0042;
        v5 = cmp-long(v3, v0);
        if (v5 != null) goto L_008e;
        v9.mPostTimeNs = v0; // long
        androidx.core.os.TraceCompat.endSection();
        return;
        v5 = java.util.concurrent.TimeUnit.MILLISECONDS; // static java.util.concurrent.TimeUnit
        // virtual: java.util.concurrent.TimeUnit.toNanos -> long
        result = java.util.concurrent.TimeUnit.toNanos(v5, v3, v4);
        v5 = result;
        v7 = v9.mFrameIntervalNs; // long
        v5 += v7;
        androidx.recyclerview.widget.GapWorker.prefetch(v9, v5, v6);
        v9.mPostTimeNs = v0; // long
        androidx.core.os.TraceCompat.endSection();
        return;
        v2 = exception;
        v9.mPostTimeNs = v0; // long
        androidx.core.os.TraceCompat.endSection();
        throw v2;
    }

}
