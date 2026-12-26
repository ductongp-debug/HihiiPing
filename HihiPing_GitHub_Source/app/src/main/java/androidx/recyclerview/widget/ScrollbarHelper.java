package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/ScrollbarHelper;
 class ScrollbarHelper {


    private void ScrollbarHelper() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    static int computeScrollExtent(androidx.recyclerview.widget.RecyclerView$State p0, androidx.recyclerview.widget.OrientationHelper p1, android.view.View p2, android.view.View p3, androidx.recyclerview.widget.RecyclerView$LayoutManager p4, boolean p5) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v7 = p5;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildCount(v6);
        v0 = result;
        if (v0 == null) goto L_0082;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v2);
        v0 = result;
        if (v0 == null) goto L_0082;
        if (v4 == null) goto L_0082;
        if (v5 != null) goto L_003a;
        goto L_0082;
        if (v7 != null) goto L_005e;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition(v6, v4);
        v0 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition(v6, v5);
        v1 = result;
        v0 -= v1;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v0);
        v0 = result;
        v0 = v0 + 1;
        return v0;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v3, v5);
        v0 = result;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v3, v4);
        v1 = result;
        v0 -= v1;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTotalSpace -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTotalSpace(v3);
        v1 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v1, v0);
        v1 = result;
        return v1;
        v0 = 0;
        return v0;
    }

    static int computeScrollOffset(androidx.recyclerview.widget.RecyclerView$State p0, androidx.recyclerview.widget.OrientationHelper p1, android.view.View p2, android.view.View p3, androidx.recyclerview.widget.RecyclerView$LayoutManager p4, boolean p5, boolean p6) {
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v12 = p3;
        v13 = p4;
        v14 = p5;
        v15 = p6;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildCount(v13);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_0102;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v9);
        v0 = result;
        if (v0 == null) goto L_0102;
        if (v11 == null) goto L_0102;
        if (v12 != null) goto L_0040;
        goto L_0102;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition(v13, v11);
        v0 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition(v13, v12);
        v2 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v0, v2);
        v0 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition(v13, v11);
        v2 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition(v13, v12);
        v3 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v3);
        v2 = result;
        if (v15 == null) goto L_008c;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v9);
        v3 = result;
        v3 -= v2;
        v3 = v3 + -1;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v3);
        v1 = result;
        goto L_0096;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v0);
        v1 = result;
        if (v14 != null) goto L_009e;
        return v1;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v10, v12);
        v3 = result;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v10, v11);
        v4 = result;
        v3 -= v4;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v3);
        v3 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition(v13, v11);
        v4 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition(v13, v12);
        v5 = result;
        v4 -= v5;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v4);
        v4 = result;
        v4 = v4 + 1;
        v5 = (float) v3;
        v6 = (float) v4;
        v5 /= v6;
        v6 = (float) v1;
        v6 = v6 * v5;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v10);
        v7 = result;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v10, v11);
        v8 = result;
        v7 -= v8;
        v7 = (float) v7;
        v6 += v7;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v6);
        v6 = result;
        return v6;
        return v1;
    }

    static int computeScrollRange(androidx.recyclerview.widget.RecyclerView$State p0, androidx.recyclerview.widget.OrientationHelper p1, android.view.View p2, android.view.View p3, androidx.recyclerview.widget.RecyclerView$LayoutManager p4, boolean p5) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v8 = p4;
        v9 = p5;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildCount(v8);
        v0 = result;
        if (v0 == null) goto L_0090;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v4);
        v0 = result;
        if (v0 == null) goto L_0090;
        if (v6 == null) goto L_0090;
        if (v7 != null) goto L_003a;
        goto L_0090;
        if (v9 != null) goto L_0048;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v4);
        v0 = result;
        return v0;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v5, v7);
        v0 = result;
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v5, v6);
        v1 = result;
        v0 -= v1;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition(v8, v6);
        v1 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getPosition(v8, v7);
        v2 = result;
        v1 -= v2;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v1);
        v1 = result;
        v1 = v1 + 1;
        v2 = (float) v0;
        v3 = (float) v1;
        v2 /= v3;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v4);
        v3 = result;
        v3 = (float) v3;
        v2 = v2 * v3;
        v2 = (int) v2;
        return v2;
        v0 = 0;
        return v0;
    }

}
