package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/GridLayoutManager;
public class GridLayoutManager extends androidx.recyclerview.widget.LinearLayoutManager {

    // --- Static Fields ---
    private static final boolean DEBUG;
    public static final int DEFAULT_SPAN_COUNT;
    private static java.lang.String TAG;

    // --- Instance Fields ---
     int[] mCachedBorders;
    final android.graphics.Rect mDecorInsets;
     boolean mPendingSpanCountChange;
    final android.util.SparseIntArray mPreLayoutSpanIndexCache;
    final android.util.SparseIntArray mPreLayoutSpanSizeCache;
     android.view.View[] mSet;
     int mSpanCount;
     androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup mSpanSizeLookup;

    static {
        v0 = "GridLayoutManager";
        androidx.recyclerview.widget.GridLayoutManager.TAG = v0; // static java.lang.String
        return;
    }

    public void GridLayoutManager(android.content.Context p0, int p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new androidx.recyclerview.widget.LinearLayoutManager(v2); */ androidx.recyclerview.widget.LinearLayoutManager.<init>(v1, v2);
        v0 = 0;
        v1.mPendingSpanCountChange = v0; // boolean
        v0 = -1;
        v1.mSpanCount = v0; // int
        v0 = new android.util.SparseIntArray();
        v0 = /* new android.util.SparseIntArray(); */ android.util.SparseIntArray.<init>(v0);
        v1.mPreLayoutSpanSizeCache = v0; // android.util.SparseIntArray
        v0 = new android.util.SparseIntArray();
        v0 = /* new android.util.SparseIntArray(); */ android.util.SparseIntArray.<init>(v0);
        v1.mPreLayoutSpanIndexCache = v0; // android.util.SparseIntArray
        v0 = new androidx.recyclerview.widget.GridLayoutManager$DefaultSpanSizeLookup();
        v0 = /* new androidx.recyclerview.widget.GridLayoutManager$DefaultSpanSizeLookup(); */ androidx.recyclerview.widget.GridLayoutManager$DefaultSpanSizeLookup.<init>(v0);
        v1.mSpanSizeLookup = v0; // androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v1.mDecorInsets = v0; // android.graphics.Rect
        androidx.recyclerview.widget.GridLayoutManager.setSpanCount(v1, v3);
        return;
    }

    public void GridLayoutManager(android.content.Context p0, int p1, int p2, boolean p3) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v1 = /* new androidx.recyclerview.widget.LinearLayoutManager(v2, v4, v5); */ androidx.recyclerview.widget.LinearLayoutManager.<init>(v1, v2, v4, v5);
        v0 = 0;
        v1.mPendingSpanCountChange = v0; // boolean
        v0 = -1;
        v1.mSpanCount = v0; // int
        v0 = new android.util.SparseIntArray();
        v0 = /* new android.util.SparseIntArray(); */ android.util.SparseIntArray.<init>(v0);
        v1.mPreLayoutSpanSizeCache = v0; // android.util.SparseIntArray
        v0 = new android.util.SparseIntArray();
        v0 = /* new android.util.SparseIntArray(); */ android.util.SparseIntArray.<init>(v0);
        v1.mPreLayoutSpanIndexCache = v0; // android.util.SparseIntArray
        v0 = new androidx.recyclerview.widget.GridLayoutManager$DefaultSpanSizeLookup();
        v0 = /* new androidx.recyclerview.widget.GridLayoutManager$DefaultSpanSizeLookup(); */ androidx.recyclerview.widget.GridLayoutManager$DefaultSpanSizeLookup.<init>(v0);
        v1.mSpanSizeLookup = v0; // androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v1.mDecorInsets = v0; // android.graphics.Rect
        androidx.recyclerview.widget.GridLayoutManager.setSpanCount(v1, v3);
        return;
    }

    public void GridLayoutManager(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v2 = /* new androidx.recyclerview.widget.LinearLayoutManager(v3, v4, v5, v6); */ androidx.recyclerview.widget.LinearLayoutManager.<init>(v2, v3, v4, v5, v6);
        v0 = 0;
        v2.mPendingSpanCountChange = v0; // boolean
        v0 = -1;
        v2.mSpanCount = v0; // int
        v0 = new android.util.SparseIntArray();
        v0 = /* new android.util.SparseIntArray(); */ android.util.SparseIntArray.<init>(v0);
        v2.mPreLayoutSpanSizeCache = v0; // android.util.SparseIntArray
        v0 = new android.util.SparseIntArray();
        v0 = /* new android.util.SparseIntArray(); */ android.util.SparseIntArray.<init>(v0);
        v2.mPreLayoutSpanIndexCache = v0; // android.util.SparseIntArray
        v0 = new androidx.recyclerview.widget.GridLayoutManager$DefaultSpanSizeLookup();
        v0 = /* new androidx.recyclerview.widget.GridLayoutManager$DefaultSpanSizeLookup(); */ androidx.recyclerview.widget.GridLayoutManager$DefaultSpanSizeLookup.<init>(v0);
        v2.mSpanSizeLookup = v0; // androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v2.mDecorInsets = v0; // android.graphics.Rect
        // static: androidx.recyclerview.widget.GridLayoutManager.getProperties -> androidx.recyclerview.widget.RecyclerView$LayoutManager$Properties
        result = androidx.recyclerview.widget.GridLayoutManager.getProperties(v3, v4, v5, v6);
        v0 = result;
        v1 = v0.spanCount; // int
        androidx.recyclerview.widget.GridLayoutManager.setSpanCount(v2, v1);
        return;
    }

    private void assignSpans(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, int p2, int p3, boolean p4) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v12 = p3;
        v13 = p4;
        if (v13 == null) goto L_0024;
        v0 = 0;
        v1 = v11;
        v2 = 1;
        goto L_002c;
        v0 = v11 + -1;
        v1 = -1;
        v2 = -1;
        v3 = 0;
        v4 = v0;
        if (v4 == v1) goto L_006a;
        v5 = v8.mSet; // android.view.View[]
        v5 = v0[v5];
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v5);
        v6 = result;
        v6 = (androidx.recyclerview.widget.GridLayoutManager$LayoutParams) v0;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getPosition(v8, v5);
        v7 = result;
        // direct: androidx.recyclerview.widget.GridLayoutManager.getSpanSize -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getSpanSize(v8, v9, v10, v7);
        v7 = result;
        v6.mSpanSize = v7; // int
        v6.mSpanIndex = v3; // int
        v7 = v6.mSpanSize; // int
        v3 += v7;
        v4 += v2;
        goto L_0030;
        return;
    }

    private void cachePreLayoutSpanMapping() {
        v6 = this;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getChildCount(v6);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0058;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.GridLayoutManager.getChildAt(v6, v1);
        v2 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v2 = result;
        v2 = (androidx.recyclerview.widget.GridLayoutManager$LayoutParams) v0;
        // virtual: androidx.recyclerview.widget.GridLayoutManager$LayoutParams.getViewLayoutPosition -> int
        result = androidx.recyclerview.widget.GridLayoutManager$LayoutParams.getViewLayoutPosition(v2);
        v3 = result;
        v4 = v6.mPreLayoutSpanSizeCache; // android.util.SparseIntArray
        // virtual: androidx.recyclerview.widget.GridLayoutManager$LayoutParams.getSpanSize -> int
        result = androidx.recyclerview.widget.GridLayoutManager$LayoutParams.getSpanSize(v2);
        v5 = result;
        android.util.SparseIntArray.put(v4, v3, v5);
        v4 = v6.mPreLayoutSpanIndexCache; // android.util.SparseIntArray
        // virtual: androidx.recyclerview.widget.GridLayoutManager$LayoutParams.getSpanIndex -> int
        result = androidx.recyclerview.widget.GridLayoutManager$LayoutParams.getSpanIndex(v2);
        v5 = result;
        android.util.SparseIntArray.put(v4, v3, v5);
        v1 = v1 + 1;
        goto L_000e;
        return;
    }

    private void calculateItemBorders(int p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mCachedBorders; // int[]
        v1 = v2.mSpanCount; // int
        // static: androidx.recyclerview.widget.GridLayoutManager.calculateItemBorders -> int[]
        result = androidx.recyclerview.widget.GridLayoutManager.calculateItemBorders(v0, v1, v3);
        v0 = result;
        v2.mCachedBorders = v0; // int[]
        return;
    }

    static int[] calculateItemBorders(int[] p0, int p1, int p2) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        if (v7 == null) goto L_0028;
        v0 = v7.length;
        v1 = v8 + 1;
        if (v0 != v1) goto L_0028;
        v0 = v7.length;
        v0 = v0 + -1;
        v0 = v0[v7];
        if (v0 == v9) goto L_0030;
        v0 = v8 + 1;
        v7 = new int[v0];
        v0 = 0;
        v0[v7] = v0;
        v0 = v9 / v8;
        v1 = v9 % v8;
        v2 = 0;
        v3 = 0;
        v4 = 1;
        if (v4 > v8) goto L_006a;
        v5 = v0;
        v3 += v1;
        if (v3 <= 0) goto L_005e;
        v6 = v8 - v3;
        if (v6 >= v1) goto L_005e;
        v5 = v5 + 1;
        v3 -= v8;
        v2 += v5;
        v0[v7] = v2;
        v4 = v4 + 1;
        goto L_0044;
        return v7;
    }

    private void clearPreLayoutSpanMappingCache() {
        v1 = this;
        v0 = v1.mPreLayoutSpanSizeCache; // android.util.SparseIntArray
        android.util.SparseIntArray.clear(v0);
        v0 = v1.mPreLayoutSpanIndexCache; // android.util.SparseIntArray
        android.util.SparseIntArray.clear(v0);
        return;
    }

    private void ensureAnchorIsInCorrectSpan(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo p2, int p3) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v0 = 1;
        if (v10 != v0) goto L_001e;
        v1 = 1;
        goto L_0020;
        v1 = 0;
        v2 = v9.mPosition; // int
        // direct: androidx.recyclerview.widget.GridLayoutManager.getSpanIndex -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getSpanIndex(v6, v7, v8, v2);
        v2 = result;
        if (v1 == null) goto L_0054;
        if (v2 <= 0) goto L_0084;
        v3 = v9.mPosition; // int
        if (v3 <= 0) goto L_0084;
        v3 = v9.mPosition; // int
        v3 -= v0;
        v9.mPosition = v3; // int
        v3 = v9.mPosition; // int
        // direct: androidx.recyclerview.widget.GridLayoutManager.getSpanIndex -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getSpanIndex(v6, v7, v8, v3);
        v2 = result;
        goto L_0030;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v8);
        v3 = result;
        v3 -= v0;
        v0 = v9.mPosition; // int
        v4 = v2;
        if (v0 >= v3) goto L_0080;
        v5 = v0 + 1;
        // direct: androidx.recyclerview.widget.GridLayoutManager.getSpanIndex -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getSpanIndex(v6, v7, v8, v5);
        v5 = result;
        if (v5 <= v4) goto L_0080;
        v0 = v0 + 1;
        v4 = v5;
        goto L_0064;
        v9.mPosition = v0; // int
        return;
    }

    private void ensureViewSet() {
        v2 = this;
        v0 = v2.mSet; // android.view.View[]
        if (v0 == null) goto L_0016;
        v0 = v0.length;
        v1 = v2.mSpanCount; // int
        if (v0 == v1) goto L_0022;
        v0 = v2.mSpanCount; // int
        v0 = new android.view.View[v0];
        v2.mSet = v0; // android.view.View[]
        return;
    }

    private int getSpanGroupIndex(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, int p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.isPreLayout -> boolean
        result = androidx.recyclerview.widget.RecyclerView$State.isPreLayout(v5);
        v0 = result;
        if (v0 != null) goto L_002e;
        v0 = v3.mSpanSizeLookup; // androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
        v1 = v3.mSpanCount; // int
        // virtual: androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup.getSpanGroupIndex -> int
        result = androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup.getSpanGroupIndex(v0, v6, v1);
        v0 = result;
        return v0;
        // virtual: androidx.recyclerview.widget.RecyclerView$Recycler.convertPreLayoutPositionToPostLayout -> int
        result = androidx.recyclerview.widget.RecyclerView$Recycler.convertPreLayoutPositionToPostLayout(v4, v6);
        v0 = result;
        v1 = -1;
        if (v0 != v1) goto L_0070;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Cannot find span size for pre layout position. ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "GridLayoutManager";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v2, v1);
        v1 = 0;
        return v1;
        v1 = v3.mSpanSizeLookup; // androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
        v2 = v3.mSpanCount; // int
        // virtual: androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup.getSpanGroupIndex -> int
        result = androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup.getSpanGroupIndex(v1, v0, v2);
        v1 = result;
        return v1;
    }

    private int getSpanIndex(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, int p2) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.isPreLayout -> boolean
        result = androidx.recyclerview.widget.RecyclerView$State.isPreLayout(v6);
        v0 = result;
        if (v0 != null) goto L_002e;
        v0 = v4.mSpanSizeLookup; // androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
        v1 = v4.mSpanCount; // int
        // virtual: androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup.getCachedSpanIndex -> int
        result = androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup.getCachedSpanIndex(v0, v7, v1);
        v0 = result;
        return v0;
        v0 = v4.mPreLayoutSpanIndexCache; // android.util.SparseIntArray
        v1 = -1;
        // virtual: android.util.SparseIntArray.get -> int
        result = android.util.SparseIntArray.get(v0, v7, v1);
        v0 = result;
        if (v0 == v1) goto L_0042;
        return v0;
        // virtual: androidx.recyclerview.widget.RecyclerView$Recycler.convertPreLayoutPositionToPostLayout -> int
        result = androidx.recyclerview.widget.RecyclerView$Recycler.convertPreLayoutPositionToPostLayout(v5, v7);
        v2 = result;
        if (v2 != v1) goto L_0082;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v3 = "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v3 = "GridLayoutManager";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v3, v1);
        v1 = 0;
        return v1;
        v1 = v4.mSpanSizeLookup; // androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
        v3 = v4.mSpanCount; // int
        // virtual: androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup.getCachedSpanIndex -> int
        result = androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup.getCachedSpanIndex(v1, v2, v3);
        v1 = result;
        return v1;
    }

    private int getSpanSize(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, int p2) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.isPreLayout -> boolean
        result = androidx.recyclerview.widget.RecyclerView$State.isPreLayout(v6);
        v0 = result;
        if (v0 != null) goto L_002a;
        v0 = v4.mSpanSizeLookup; // androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
        // virtual: androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup.getSpanSize -> int
        result = androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup.getSpanSize(v0, v7);
        v0 = result;
        return v0;
        v0 = v4.mPreLayoutSpanSizeCache; // android.util.SparseIntArray
        v1 = -1;
        // virtual: android.util.SparseIntArray.get -> int
        result = android.util.SparseIntArray.get(v0, v7, v1);
        v0 = result;
        if (v0 == v1) goto L_003e;
        return v0;
        // virtual: androidx.recyclerview.widget.RecyclerView$Recycler.convertPreLayoutPositionToPostLayout -> int
        result = androidx.recyclerview.widget.RecyclerView$Recycler.convertPreLayoutPositionToPostLayout(v5, v7);
        v2 = result;
        if (v2 != v1) goto L_007e;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v3 = "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v3 = "GridLayoutManager";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v3, v1);
        v1 = 1;
        return v1;
        v1 = v4.mSpanSizeLookup; // androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
        // virtual: androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup.getSpanSize -> int
        result = androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup.getSpanSize(v1, v2);
        v1 = result;
        return v1;
    }

    private void guessMeasurement(float p0, int p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = v2.mSpanCount; // int
        v0 = (float) v0;
        v0 = v0 * v3;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v0);
        v0 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v4);
        v1 = result;
        androidx.recyclerview.widget.GridLayoutManager.calculateItemBorders(v2, v1);
        return;
    }

    private void measureChild(android.view.View p0, int p1, boolean p2) {
        v10 = this;
        v11 = p0;
        v12 = p1;
        v13 = p2;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v11);
        v0 = result;
        v0 = (androidx.recyclerview.widget.GridLayoutManager$LayoutParams) v0;
        v1 = v0.mDecorInsets; // android.graphics.Rect
        v2 = v1.top; // int
        v3 = v1.bottom; // int
        v2 += v3;
        v3 = v0.topMargin; // int
        v2 += v3;
        v3 = v0.bottomMargin; // int
        v2 += v3;
        v3 = v1.left; // int
        v4 = v1.right; // int
        v3 += v4;
        v4 = v0.leftMargin; // int
        v3 += v4;
        v4 = v0.rightMargin; // int
        v3 += v4;
        v4 = v0.mSpanIndex; // int
        v5 = v0.mSpanSize; // int
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getSpaceForSpanRange -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getSpaceForSpanRange(v10, v4, v5);
        v4 = result;
        v5 = v10.mOrientation; // int
        v6 = 0;
        v7 = 1;
        if (v5 != v7) goto L_0096;
        v5 = v0.width; // int
        // static: androidx.recyclerview.widget.GridLayoutManager.getChildMeasureSpec -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getChildMeasureSpec(v4, v12, v3, v5, v6);
        v5 = result;
        v6 = v10.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTotalSpace -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTotalSpace(v6);
        v6 = result;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getHeightMode -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getHeightMode(v10);
        v8 = result;
        v9 = v0.height; // int
        // static: androidx.recyclerview.widget.GridLayoutManager.getChildMeasureSpec -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getChildMeasureSpec(v6, v8, v2, v9, v7);
        v6 = result;
        goto L_00c2;
        v5 = v0.height; // int
        // static: androidx.recyclerview.widget.GridLayoutManager.getChildMeasureSpec -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getChildMeasureSpec(v4, v12, v2, v5, v6);
        v6 = result;
        v5 = v10.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getTotalSpace -> int
        result = androidx.recyclerview.widget.OrientationHelper.getTotalSpace(v5);
        v5 = result;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getWidthMode -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getWidthMode(v10);
        v8 = result;
        v9 = v0.width; // int
        // static: androidx.recyclerview.widget.GridLayoutManager.getChildMeasureSpec -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getChildMeasureSpec(v5, v8, v3, v9, v7);
        v5 = result;
        androidx.recyclerview.widget.GridLayoutManager.measureChildWithDecorationsAndMargin(v10, v11, v5, v6, v13);
        return;
    }

    private void measureChildWithDecorationsAndMargin(android.view.View p0, int p1, int p2, boolean p3) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v3);
        v0 = result;
        v0 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        if (v6 == null) goto L_002e;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.shouldReMeasureChild -> boolean
        result = androidx.recyclerview.widget.GridLayoutManager.shouldReMeasureChild(v2, v3, v4, v5, v0);
        v1 = result;
        goto L_0036;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.shouldMeasureChild -> boolean
        result = androidx.recyclerview.widget.GridLayoutManager.shouldMeasureChild(v2, v3, v4, v5, v0);
        v1 = result;
        if (v1 == null) goto L_0040;
        android.view.View.measure(v3, v4, v5);
        return;
    }

    private void updateMeasurements() {
        v2 = this;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getOrientation -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getOrientation(v2);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_0030;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getWidth -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getWidth(v2);
        v0 = result;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getPaddingRight -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getPaddingRight(v2);
        v1 = result;
        v0 -= v1;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getPaddingLeft -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getPaddingLeft(v2);
        v1 = result;
        v0 -= v1;
        goto L_004c;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getHeight -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getHeight(v2);
        v0 = result;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getPaddingBottom -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getPaddingBottom(v2);
        v1 = result;
        v0 -= v1;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getPaddingTop -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getPaddingTop(v2);
        v1 = result;
        v0 -= v1;
        androidx.recyclerview.widget.GridLayoutManager.calculateItemBorders(v2, v0);
        return;
    }

    public void method_29435() {
        v1 = this;
        v2 = v7;
        v0 = (v2 instanceof androidx.recyclerview.widget.GridLayoutManager$LayoutParams) ? 1 : 0;
        return v0;
    }

     void method_29438() {
        v6 = this;
        v7 = v14;
        v8 = v15;
        v9 = v16;
        v0 = v6.mSpanCount; // int
        v1 = 0;
        v2 = v6.mSpanCount; // int
        if (v1 >= v2) goto L_006a;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager$LayoutState.hasMore -> boolean
        result = androidx.recyclerview.widget.LinearLayoutManager$LayoutState.hasMore(v8, v7);
        v2 = result;
        if (v2 == null) goto L_006a;
        if (v0 <= 0) goto L_006a;
        v2 = v8.mCurrentPosition; // int
        v3 = 0;
        v4 = v8.mScrollingOffset; // int
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v4);
        v3 = result;
        androidx.recyclerview.widget.RecyclerView$LayoutManager$LayoutPrefetchRegistry.addPosition(v9, v2, v3);
        v3 = v6.mSpanSizeLookup; // androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
        // virtual: androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup.getSpanSize -> int
        result = androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup.getSpanSize(v3, v2);
        v3 = result;
        v0 -= v3;
        v4 = v8.mCurrentPosition; // int
        v5 = v8.mItemDirection; // int
        v4 += v5;
        v8.mCurrentPosition = v4; // int
        v1 = v1 + 1;
        goto L_0016;
        return;
    }

     void method_29444() {
        v10 = this;
        v11 = v20;
        v12 = v21;
        v13 = v22;
        v14 = v23;
        v15 = v24;
        androidx.recyclerview.widget.GridLayoutManager.ensureLayoutState(v10);
        v0 = 0;
        v1 = 0;
        v2 = v10.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getStartAfterPadding(v2);
        v2 = result;
        v3 = v10.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding -> int
        result = androidx.recyclerview.widget.OrientationHelper.getEndAfterPadding(v3);
        v3 = result;
        if (v14 <= v13) goto L_0042;
        v4 = 1;
        goto L_0044;
        v4 = -1;
        v5 = v13;
        if (v5 == v14) goto L_00be;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.GridLayoutManager.getChildAt(v10, v5);
        v6 = result;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getPosition -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getPosition(v10, v6);
        v7 = result;
        if (v7 < 0) goto L_00ba;
        if (v7 >= v15) goto L_00ba;
        // direct: androidx.recyclerview.widget.GridLayoutManager.getSpanIndex -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getSpanIndex(v10, v11, v12, v7);
        v8 = result;
        if (v8 == null) goto L_0070;
        goto L_00ba;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v6);
        v9 = result;
        v9 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutParams.isItemRemoved -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutParams.isItemRemoved(v9);
        v9 = result;
        if (v9 == null) goto L_0090;
        if (v0 != null) goto L_00ba;
        v0 = v6;
        goto L_00ba;
        v9 = v10.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedStart -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedStart(v9, v6);
        v9 = result;
        if (v9 >= v3) goto L_00b4;
        v9 = v10.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedEnd(v9, v6);
        v9 = result;
        if (v9 >= v2) goto L_00b2;
        goto L_00b4;
        return v6;
        if (v1 != null) goto L_00ba;
        v1 = v6;
        v5 += v4;
        goto L_0046;
        if (v1 == null) goto L_00c6;
        v5 = v1;
        goto L_00c8;
        v5 = v0;
        return v5;
    }

    public void method_29445() {
        v3 = this;
        v0 = v3.mOrientation; // int
        v1 = -2;
        v2 = -1;
        if (v0 != null) goto L_001c;
        v0 = new androidx.recyclerview.widget.GridLayoutManager$LayoutParams();
        v0 = /* new androidx.recyclerview.widget.GridLayoutManager$LayoutParams(v1, v2); */ androidx.recyclerview.widget.GridLayoutManager$LayoutParams.<init>(v0, v1, v2);
        return v0;
        v0 = new androidx.recyclerview.widget.GridLayoutManager$LayoutParams();
        v0 = /* new androidx.recyclerview.widget.GridLayoutManager$LayoutParams(v2, v1); */ androidx.recyclerview.widget.GridLayoutManager$LayoutParams.<init>(v0, v2, v1);
        return v0;
    }

    public void method_29446() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = new androidx.recyclerview.widget.GridLayoutManager$LayoutParams();
        v0 = /* new androidx.recyclerview.widget.GridLayoutManager$LayoutParams(v2, v3); */ androidx.recyclerview.widget.GridLayoutManager$LayoutParams.<init>(v0, v2, v3);
        return v0;
    }

    public void method_29447() {
        v2 = this;
        v3 = v8;
        v0 = (v3 instanceof android.view.ViewGroup$MarginLayoutParams) ? 1 : 0;
        if (v0 == null) goto L_0022;
        v0 = new androidx.recyclerview.widget.GridLayoutManager$LayoutParams();
        v1 = v3;
        v1 = (android.view.ViewGroup$MarginLayoutParams) v0;
        v0 = /* new androidx.recyclerview.widget.GridLayoutManager$LayoutParams(v1); */ androidx.recyclerview.widget.GridLayoutManager$LayoutParams.<init>(v0, v1);
        return v0;
        v0 = new androidx.recyclerview.widget.GridLayoutManager$LayoutParams();
        v0 = /* new androidx.recyclerview.widget.GridLayoutManager$LayoutParams(v3); */ androidx.recyclerview.widget.GridLayoutManager$LayoutParams.<init>(v0, v3);
        return v0;
    }

    public void method_29451() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mOrientation; // int
        v1 = 1;
        if (v0 != v1) goto L_001c;
        v0 = v2.mSpanCount; // int
        return v0;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v4);
        v0 = result;
        if (v0 >= v1) goto L_002c;
        v0 = 0;
        return v0;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v4);
        v0 = result;
        v0 -= v1;
        // direct: androidx.recyclerview.widget.GridLayoutManager.getSpanGroupIndex -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getSpanGroupIndex(v2, v3, v4, v0);
        v0 = result;
        v0 += v1;
        return v0;
    }

    public void method_29463() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mOrientation; // int
        if (v0 != null) goto L_001a;
        v0 = v2.mSpanCount; // int
        return v0;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v4);
        v0 = result;
        v1 = 1;
        if (v0 >= v1) goto L_002c;
        v0 = 0;
        return v0;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v4);
        v0 = result;
        v0 -= v1;
        // direct: androidx.recyclerview.widget.GridLayoutManager.getSpanGroupIndex -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getSpanGroupIndex(v2, v3, v4, v0);
        v0 = result;
        v0 += v1;
        return v0;
    }

     void method_29464() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = v3.mOrientation; // int
        v1 = 1;
        if (v0 != v1) goto L_003e;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.isLayoutRTL -> boolean
        result = androidx.recyclerview.widget.GridLayoutManager.isLayoutRTL(v3);
        v0 = result;
        if (v0 == null) goto L_003e;
        v0 = v3.mCachedBorders; // int[]
        v1 = v3.mSpanCount; // int
        v2 = v1 - v4;
        v2 = v0[v0];
        v1 -= v4;
        v1 -= v5;
        v0 = v0[v0];
        v2 -= v0;
        return v2;
        v0 = v3.mCachedBorders; // int[]
        v1 = v4 + v5;
        v1 = v0[v0];
        v0 = v0[v0];
        v1 -= v0;
        return v1;
    }

    public void method_29465() {
        v1 = this;
        v0 = v1.mSpanCount; // int
        return v0;
    }

    public void method_29469() {
        v1 = this;
        v0 = v1.mSpanSizeLookup; // androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
        return v0;
    }

     void method_29475() {
        v25 = this;
        v26 = v34;
        v27 = v35;
        v28 = v36;
        v29 = v37;
        v6 = v25;
        v7 = v26;
        v8 = v27;
        v9 = v28;
        v10 = v29;
        v0 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getModeInOther -> int
        result = androidx.recyclerview.widget.OrientationHelper.getModeInOther(v0);
        v11 = result;
        v12 = 2.0f; // 0x40000000
        v13 = 0;
        v14 = 1;
        if (v11 == v12) goto L_0044;
        v0 = 1;
        goto L_0046;
        v0 = 0;
        v15 = v0;
        result = androidx.recyclerview.widget.GridLayoutManager.getChildCount(v25); // int
        v0 = result;
        if (v0 <= 0) goto L_0062;
        v0 = v6.mCachedBorders; // int[]
        v1 = v6.mSpanCount; // int
        v0 = v0[v0];
        goto L_0064;
        v0 = 0;
        v5 = v0;
        if (v15 == null) goto L_0070;
        androidx.recyclerview.widget.GridLayoutManager.updateMeasurements(v25);
        v0 = v9.mItemDirection; // int
        if (v0 != v14) goto L_007c;
        v0 = 1;
        goto L_007e;
        v0 = 0;
        v16 = v0;
        v0 = 0;
        v1 = 0;
        v2 = v6.mSpanCount; // int
        if (v16 != null) goto L_00b2;
        v3 = v9.mCurrentPosition; // int
        // direct: androidx.recyclerview.widget.GridLayoutManager.getSpanIndex -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getSpanIndex(v6, v7, v8, v3);
        v3 = result;
        v4 = v9.mCurrentPosition; // int
        // direct: androidx.recyclerview.widget.GridLayoutManager.getSpanSize -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getSpanSize(v6, v7, v8, v4);
        v4 = result;
        v2 = v3 + v4;
        v4 = v0;
        v17 = v1;
        goto L_00b8;
        v4 = v0;
        v17 = v1;
        v0 = v6.mSpanCount; // int
        if (v4 >= v0) goto L_0176;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager$LayoutState.hasMore -> boolean
        result = androidx.recyclerview.widget.LinearLayoutManager$LayoutState.hasMore(v9, v8);
        v0 = result;
        if (v0 == null) goto L_0176;
        if (v2 <= 0) goto L_0176;
        v0 = v9.mCurrentPosition; // int
        // direct: androidx.recyclerview.widget.GridLayoutManager.getSpanSize -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getSpanSize(v6, v7, v8, v0);
        v1 = result;
        v3 = v6.mSpanCount; // int
        if (v1 > v3) goto L_0112;
        v2 -= v1;
        if (v2 >= 0) goto L_00ec;
        goto L_0176;
        // virtual: androidx.recyclerview.widget.LinearLayoutManager$LayoutState.next -> android.view.View
        result = androidx.recyclerview.widget.LinearLayoutManager$LayoutState.next(v9, v7);
        v3 = result;
        if (v3 != null) goto L_00fa;
        goto L_0176;
        v17 = v17 + v1;
        v12 = v6.mSet; // android.view.View[]
        v0[v12] = v3;
        v4 = v4 + 1;
        v12 = 2.0f; // 0x40000000
        goto L_00b8;
        v3 = new java.lang.IllegalArgumentException();
        v12 = new java.lang.StringBuilder();
        v12 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v12);
        v13 = "Item at position ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v13);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v0);
        v13 = " requires ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v13);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v1);
        v13 = " spans but GridLayoutManager has only ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v13);
        v13 = v6.mSpanCount; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v13);
        v13 = " spans.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v13);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v12);
        v12 = result;
        v3 = /* new java.lang.IllegalArgumentException(v12); */ java.lang.IllegalArgumentException.<init>(v3, v12);
        throw v3;
        v12 = v2;
        if (v4 != null) goto L_0182;
        v10.mFinished = v14; // boolean
        return;
        v19 = 0;
        v20 = 0;
        v0 = v25;
        v1 = v26;
        v2 = v27;
        v3 = v4;
        v14 = v4;
        v4 = v17;
        v21 = v5;
        v5 = v16;
        androidx.recyclerview.widget.GridLayoutManager.assignSpans(v0, v1, v2, v3, v4, v5);
        v0 = 0;
        v1 = v19;
        v5 = v20;
        if (v0 >= v14) goto L_0258;
        v2 = v6.mSet; // android.view.View[]
        v2 = v0[v2];
        v3 = v9.mScrapList; // java.util.List
        if (v3 != null) goto L_01de;
        if (v16 == null) goto L_01d6;
        androidx.recyclerview.widget.GridLayoutManager.addView(v6, v2);
        goto L_01f0;
        androidx.recyclerview.widget.GridLayoutManager.addView(v6, v2, v13);
        goto L_01f0;
        if (v16 == null) goto L_01ea;
        androidx.recyclerview.widget.GridLayoutManager.addDisappearingView(v6, v2);
        goto L_01f0;
        androidx.recyclerview.widget.GridLayoutManager.addDisappearingView(v6, v2, v13);
        v3 = v6.mDecorInsets; // android.graphics.Rect
        androidx.recyclerview.widget.GridLayoutManager.calculateItemDecorationsForChild(v6, v2, v3);
        androidx.recyclerview.widget.GridLayoutManager.measureChild(v6, v2, v11, v13);
        v3 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement(v3, v2);
        v3 = result;
        if (v3 <= v1) goto L_0212;
        v1 = v3;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v4 = result;
        v4 = (androidx.recyclerview.widget.GridLayoutManager$LayoutParams) v0;
        v19 = 1.0f; // 0x3f800000
        v13 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurementInOther -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurementInOther(v13, v2);
        v13 = result;
        v13 = (float) v13;
        v13 = v13 * v19;
        v19 = v1;
        v1 = v4.mSpanSize; // int
        v1 = (float) v1;
        v13 /= v1;
        v1 = cmpl-float(v13, v5);
        if (v1 <= 0) goto L_024c;
        v1 = v13;
        v5 = v1;
        v0 = v0 + 1;
        v1 = v19;
        v13 = 0;
        goto L_01b6;
        if (v15 == null) goto L_029e;
        v13 = v21;
        androidx.recyclerview.widget.GridLayoutManager.guessMeasurement(v6, v5, v13);
        v0 = 0;
        v1 = 0;
        if (v1 >= v14) goto L_029a;
        v2 = v6.mSet; // android.view.View[]
        v2 = v0[v2];
        v3 = 2.0f; // 0x40000000
        v4 = 1;
        androidx.recyclerview.widget.GridLayoutManager.measureChild(v6, v2, v3, v4);
        v3 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement(v3, v2);
        v3 = result;
        if (v3 <= v0) goto L_0294;
        v0 = v3;
        v1 = v1 + 1;
        goto L_026a;
        v4 = v0;
        goto L_02a4;
        v13 = v21;
        v4 = v1;
        v0 = 0;
        if (v0 >= v14) goto L_03aa;
        v1 = v6.mSet; // android.view.View[]
        v1 = v0[v1];
        v2 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurement(v2, v1);
        v2 = result;
        if (v2 == v4) goto L_037e;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v1);
        v2 = result;
        v2 = (androidx.recyclerview.widget.GridLayoutManager$LayoutParams) v0;
        v3 = v2.mDecorInsets; // android.graphics.Rect
        v19 = v5;
        v5 = v3.top; // int
        v7 = v3.bottom; // int
        v5 += v7;
        v7 = v2.topMargin; // int
        v5 += v7;
        v7 = v2.bottomMargin; // int
        v5 += v7;
        v7 = v3.left; // int
        v8 = v3.right; // int
        v7 += v8;
        v8 = v2.leftMargin; // int
        v7 += v8;
        v8 = v2.rightMargin; // int
        v7 += v8;
        v8 = v2.mSpanIndex; // int
        v21 = v3;
        v3 = v2.mSpanSize; // int
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getSpaceForSpanRange -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getSpaceForSpanRange(v6, v8, v3);
        v3 = result;
        v8 = v6.mOrientation; // int
        v22 = v11;
        v11 = 1;
        if (v8 != v11) goto L_034e;
        v8 = v2.width; // int
        v18 = v12;
        v11 = 2.0f; // 0x40000000
        v12 = 0;
        // static: androidx.recyclerview.widget.GridLayoutManager.getChildMeasureSpec -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getChildMeasureSpec(v3, v11, v7, v8, v12);
        v8 = result;
        v12 = v4 - v5;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v12, v11);
        v12 = result;
        v23 = v2;
        v2 = 0;
        goto L_0374;
        v18 = v12;
        v11 = 2.0f; // 0x40000000
        v8 = v4 - v7;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v8, v11);
        v8 = result;
        v12 = v2.height; // int
        v23 = v2;
        v2 = 0;
        // static: androidx.recyclerview.widget.GridLayoutManager.getChildMeasureSpec -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getChildMeasureSpec(v3, v11, v5, v12, v2);
        v12 = result;
        v2 = 1;
        androidx.recyclerview.widget.GridLayoutManager.measureChildWithDecorationsAndMargin(v6, v1, v8, v12, v2);
        goto L_038e;
        v19 = v5;
        v22 = v11;
        v18 = v12;
        v11 = 2.0f; // 0x40000000
        v0 = v0 + 1;
        v7 = v26;
        v8 = v27;
        v12 = v18;
        v5 = v19;
        v11 = v22;
        goto L_02a6;
        v19 = v5;
        v22 = v11;
        v18 = v12;
        v10.mConsumed = v4; // int
        v0 = 0;
        v1 = 0;
        v2 = 0;
        v3 = 0;
        v5 = v6.mOrientation; // int
        v7 = -1;
        v8 = 1;
        if (v5 != v8) goto L_03ea;
        v5 = v9.mLayoutDirection; // int
        if (v5 != v7) goto L_03e0;
        v3 = v9.mOffset; // int
        v2 = v3 - v4;
        goto L_0404;
        v2 = v9.mOffset; // int
        v3 = v2 + v4;
        goto L_0404;
        v5 = v9.mLayoutDirection; // int
        if (v5 != v7) goto L_03fc;
        v1 = v9.mOffset; // int
        v0 = v1 - v4;
        goto L_0404;
        v0 = v9.mOffset; // int
        v1 = v0 + v4;
        v5 = 0;
        v7 = v5;
        if (v7 >= v14) goto L_0558;
        v5 = v6.mSet; // android.view.View[]
        v8 = v0[v5];
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v8);
        v5 = result;
        v11 = v5;
        v11 = (androidx.recyclerview.widget.GridLayoutManager$LayoutParams) v0;
        v5 = v6.mOrientation; // int
        v12 = 1;
        if (v5 != v12) goto L_04b8;
        result = androidx.recyclerview.widget.GridLayoutManager.isLayoutRTL(v25); // boolean
        v5 = result;
        if (v5 == null) goto L_047c;
        result = androidx.recyclerview.widget.GridLayoutManager.getPaddingLeft(v25); // int
        v5 = result;
        v12 = v6.mCachedBorders; // int[]
        v20 = v0;
        v0 = v6.mSpanCount; // int
        v21 = v1;
        v1 = v11.mSpanIndex; // int
        v0 -= v1;
        v0 = v0[v12];
        v5 += v0;
        v0 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurementInOther -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurementInOther(v0, v8);
        v0 = result;
        v0 = v5 - v0;
        v20 = v0;
        v12 = v2;
        v23 = v3;
        v21 = v5;
        goto L_04ea;
        v20 = v0;
        v21 = v1;
        result = androidx.recyclerview.widget.GridLayoutManager.getPaddingLeft(v25); // int
        v0 = result;
        v1 = v6.mCachedBorders; // int[]
        v5 = v11.mSpanIndex; // int
        v1 = v0[v1];
        v0 += v1;
        v1 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurementInOther -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurementInOther(v1, v8);
        v1 = result;
        v1 += v0;
        v20 = v0;
        v21 = v1;
        v12 = v2;
        v23 = v3;
        goto L_04ea;
        v20 = v0;
        v21 = v1;
        result = androidx.recyclerview.widget.GridLayoutManager.getPaddingTop(v25); // int
        v0 = result;
        v1 = v6.mCachedBorders; // int[]
        v5 = v11.mSpanIndex; // int
        v1 = v0[v1];
        v0 += v1;
        v1 = v6.mOrientationHelper; // androidx.recyclerview.widget.OrientationHelper
        // virtual: androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurementInOther -> int
        result = androidx.recyclerview.widget.OrientationHelper.getDecoratedMeasurementInOther(v1, v8);
        v1 = result;
        v1 += v0;
        v12 = v0;
        v23 = v1;
        v0 = v25;
        v1 = v8;
        v2 = v20;
        v3 = v12;
        v24 = v4;
        v4 = v21;
        v5 = v23;
        androidx.recyclerview.widget.GridLayoutManager.layoutDecoratedWithMargins(v0, v1, v2, v3, v4, v5);
        // virtual: androidx.recyclerview.widget.GridLayoutManager$LayoutParams.isItemRemoved -> boolean
        result = androidx.recyclerview.widget.GridLayoutManager$LayoutParams.isItemRemoved(v11);
        v0 = result;
        if (v0 != null) goto L_0526;
        // virtual: androidx.recyclerview.widget.GridLayoutManager$LayoutParams.isItemChanged -> boolean
        result = androidx.recyclerview.widget.GridLayoutManager$LayoutParams.isItemChanged(v11);
        v0 = result;
        if (v0 == null) goto L_0522;
        goto L_0526;
        v0 = 1;
        goto L_052c;
        v0 = 1;
        v10.mIgnoreConsumed = v0; // boolean
        v1 = v10.mFocusable; // boolean
        // virtual: android.view.View.hasFocusable -> boolean
        result = android.view.View.hasFocusable(v8);
        v2 = result;
        v1 |= v2;
        v10.mFocusable = v1; // boolean
        v7 = v7 + 1;
        v2 = v12;
        v0 = v20;
        v1 = v21;
        v3 = v23;
        v4 = v24;
        goto L_0408;
        v20 = v0;
        v21 = v1;
        v0 = v6.mSet; // android.view.View[]
        v1 = 0;
        java.util.Arrays.fill(v0, v1);
        return;
    }

     void method_29479() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        androidx.recyclerview.widget.LinearLayoutManager.onAnchorReady(v1, v2, v3, v4, v5);
        androidx.recyclerview.widget.GridLayoutManager.updateMeasurements(v1);
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v3);
        v0 = result;
        if (v0 <= 0) goto L_003e;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.isPreLayout -> boolean
        result = androidx.recyclerview.widget.RecyclerView$State.isPreLayout(v3);
        v0 = result;
        if (v0 != null) goto L_003e;
        androidx.recyclerview.widget.GridLayoutManager.ensureAnchorIsInCorrectSpan(v1, v2, v3, v4, v5);
        androidx.recyclerview.widget.GridLayoutManager.ensureViewSet(v1);
        return;
    }

    public void method_29480() {
        v33 = this;
        v34 = v42;
        v35 = v43;
        v36 = v44;
        v37 = v45;
        v0 = v33;
        v1 = v36;
        v2 = v37;
        result = androidx.recyclerview.widget.GridLayoutManager.findContainingItemView(v33, v34); // android.view.View
        v3 = result;
        v4 = 0;
        if (v3 != null) goto L_0030;
        return v4;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v3);
        v5 = result;
        v5 = (androidx.recyclerview.widget.GridLayoutManager$LayoutParams) v0;
        v6 = v5.mSpanIndex; // int
        v7 = v5.mSpanIndex; // int
        v8 = v5.mSpanSize; // int
        v7 += v8;
        result = androidx.recyclerview.widget.LinearLayoutManager.onFocusSearchFailed(v33, v34, v35, v36, v37); // android.view.View
        v8 = result;
        if (v8 != null) goto L_0058;
        return v4;
        v4 = v35;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.convertFocusDirectionToLayoutDirection -> int
        result = androidx.recyclerview.widget.GridLayoutManager.convertFocusDirectionToLayoutDirection(v0, v4);
        v9 = result;
        v11 = 1;
        if (v9 != v11) goto L_006e;
        v12 = 1;
        goto L_0070;
        v12 = 0;
        v13 = v0.mShouldReverseLayout; // boolean
        if (v12 == v13) goto L_007c;
        v12 = 1;
        goto L_007e;
        v12 = 0;
        if (v12 == null) goto L_0092;
        result = androidx.recyclerview.widget.GridLayoutManager.getChildCount(v33); // int
        v13 = result;
        v13 -= v11;
        v14 = -1;
        v15 = -1;
        goto L_009e;
        v13 = 0;
        v14 = 1;
        result = androidx.recyclerview.widget.GridLayoutManager.getChildCount(v33); // int
        v15 = result;
        v10 = v0.mOrientation; // int
        if (v10 != v11) goto L_00b6;
        result = androidx.recyclerview.widget.GridLayoutManager.isLayoutRTL(v33); // boolean
        v10 = result;
        if (v10 == null) goto L_00b6;
        v10 = 1;
        goto L_00b8;
        v10 = 0;
        v17 = 0;
        v18 = -1;
        v19 = 0;
        v20 = 0;
        v21 = -1;
        v22 = 0;
        // direct: androidx.recyclerview.widget.GridLayoutManager.getSpanGroupIndex -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getSpanGroupIndex(v0, v1, v2, v13);
        v11 = result;
        v24 = v13;
        v4 = v18;
        v18 = v5;
        v5 = v19;
        v19 = v8;
        v8 = v21;
        v21 = v9;
        v9 = v22;
        v22 = v12;
        v12 = v24;
        if (v12 == v15) goto L_0318;
        v24 = v13;
        // direct: androidx.recyclerview.widget.GridLayoutManager.getSpanGroupIndex -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getSpanGroupIndex(v0, v1, v2, v12);
        v13 = result;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.GridLayoutManager.getChildAt(v0, v12);
        v1 = result;
        if (v1 != v3) goto L_0130;
        v25 = v3;
        v31 = v4;
        v16 = v5;
        v26 = v11;
        goto L_032c;
        // virtual: android.view.View.hasFocusable -> boolean
        result = android.view.View.hasFocusable(v1);
        v25 = result;
        if (v25 == null) goto L_016c;
        if (v13 == v11) goto L_016c;
        if (v17 == null) goto L_0158;
        v25 = v3;
        v31 = v4;
        v16 = v5;
        v26 = v11;
        goto L_032c;
        v25 = v3;
        v31 = v4;
        v16 = v5;
        v26 = v11;
        goto L_02f6;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v1);
        v25 = result;
        v2 = v25;
        v2 = (androidx.recyclerview.widget.GridLayoutManager$LayoutParams) v0;
        v25 = v3;
        v3 = v2.mSpanIndex; // int
        v26 = v11;
        v11 = v2.mSpanIndex; // int
        v27 = v13;
        v13 = v2.mSpanSize; // int
        v11 += v13;
        // virtual: android.view.View.hasFocusable -> boolean
        result = android.view.View.hasFocusable(v1);
        v13 = result;
        if (v13 == null) goto L_01ac;
        if (v3 != v6) goto L_01ac;
        if (v11 != v7) goto L_01ac;
        return v1;
        v13 = 0;
        // virtual: android.view.View.hasFocusable -> boolean
        result = android.view.View.hasFocusable(v1);
        v28 = result;
        if (v28 == null) goto L_01be;
        if (v17 == null) goto L_01ce;
        // virtual: android.view.View.hasFocusable -> boolean
        result = android.view.View.hasFocusable(v1);
        v28 = result;
        if (v28 != null) goto L_01de;
        if (v20 != null) goto L_01de;
        v13 = 1;
        v31 = v4;
        v16 = v5;
        v5 = 1;
        goto L_0290;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v6);
        v28 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v11, v7);
        v29 = result;
        v30 = v13;
        v13 = v29 - v28;
        // virtual: android.view.View.hasFocusable -> boolean
        result = android.view.View.hasFocusable(v1);
        v31 = result;
        if (v31 == null) goto L_0248;
        if (v13 <= v5) goto L_021a;
        v30 = 1;
        v31 = v4;
        v16 = v5;
        v13 = v30;
        v5 = 1;
        goto L_0290;
        if (v13 != v5) goto L_023c;
        v31 = v4;
        if (v3 <= v4) goto L_022a;
        v4 = 1;
        goto L_022c;
        v4 = 0;
        if (v10 != v4) goto L_0240;
        v4 = 1;
        v13 = v4;
        v16 = v5;
        v5 = 1;
        goto L_0290;
        v31 = v4;
        v16 = v5;
        v5 = 1;
        goto L_028c;
        v31 = v4;
        if (v17 != null) goto L_0286;
        v16 = v5;
        v4 = 0;
        v5 = 1;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.isViewPartiallyVisible -> boolean
        result = androidx.recyclerview.widget.GridLayoutManager.isViewPartiallyVisible(v0, v1, v4, v5);
        v23 = result;
        if (v23 == null) goto L_028c;
        if (v13 <= v9) goto L_0272;
        v23 = 1;
        v13 = v23;
        goto L_0290;
        if (v13 != v9) goto L_028c;
        if (v3 <= v8) goto L_027c;
        v4 = 1;
        if (v10 != v4) goto L_028c;
        v4 = 1;
        v13 = v4;
        goto L_0290;
        v16 = v5;
        v5 = 1;
        v13 = v30;
        if (v13 == null) goto L_02f6;
        // virtual: android.view.View.hasFocusable -> boolean
        result = android.view.View.hasFocusable(v1);
        v4 = result;
        if (v4 == null) goto L_02ca;
        v4 = v1;
        v5 = v2.mSpanIndex; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v11, v7);
        v17 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v6);
        v29 = result;
        v17 = v17 - v29;
        v32 = v17;
        v17 = v4;
        v4 = v5;
        v5 = v32;
        goto L_02fe;
        v4 = v1;
        v5 = v2.mSpanIndex; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v11, v7);
        v8 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v6);
        v20 = result;
        v8 = v8 - v20;
        v20 = v4;
        v9 = v8;
        v4 = v31;
        v8 = v5;
        v5 = v16;
        goto L_02fe;
        v5 = v16;
        v4 = v31;
        v12 += v14;
        v1 = v36;
        v2 = v37;
        v13 = v24;
        v3 = v25;
        v11 = v26;
        goto L_0100;
        v25 = v3;
        v31 = v4;
        v16 = v5;
        v26 = v11;
        v24 = v13;
        if (v17 == null) goto L_0336;
        v1 = v17;
        goto L_033a;
        v1 = v20;
        return v1;
    }

    public void method_29481() {
        v11 = this;
        v12 = v20;
        v13 = v21;
        v14 = v22;
        v15 = v23;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v14);
        v0 = result;
        v1 = (v0 instanceof androidx.recyclerview.widget.GridLayoutManager$LayoutParams) ? 1 : 0;
        if (v1 != null) goto L_002c;
        androidx.recyclerview.widget.LinearLayoutManager.onInitializeAccessibilityNodeInfoForItem(v11, v14, v15);
        return;
        v1 = v0;
        v1 = (androidx.recyclerview.widget.GridLayoutManager$LayoutParams) v0;
        // virtual: androidx.recyclerview.widget.GridLayoutManager$LayoutParams.getViewLayoutPosition -> int
        result = androidx.recyclerview.widget.GridLayoutManager$LayoutParams.getViewLayoutPosition(v1);
        v2 = result;
        // direct: androidx.recyclerview.widget.GridLayoutManager.getSpanGroupIndex -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getSpanGroupIndex(v11, v12, v13, v2);
        v2 = result;
        v3 = v11.mOrientation; // int
        v4 = 0;
        v5 = 1;
        if (v3 != null) goto L_009c;
        // virtual: androidx.recyclerview.widget.GridLayoutManager$LayoutParams.getSpanIndex -> int
        result = androidx.recyclerview.widget.GridLayoutManager$LayoutParams.getSpanIndex(v1);
        v3 = result;
        // virtual: androidx.recyclerview.widget.GridLayoutManager$LayoutParams.getSpanSize -> int
        result = androidx.recyclerview.widget.GridLayoutManager$LayoutParams.getSpanSize(v1);
        v6 = result;
        v7 = 1;
        v8 = v11.mSpanCount; // int
        if (v8 <= v5) goto L_007e;
        // virtual: androidx.recyclerview.widget.GridLayoutManager$LayoutParams.getSpanSize -> int
        result = androidx.recyclerview.widget.GridLayoutManager$LayoutParams.getSpanSize(v1);
        v8 = result;
        v9 = v11.mSpanCount; // int
        if (v8 != v9) goto L_007e;
        v8 = 1;
        goto L_0080;
        v8 = 0;
        v9 = 0;
        v4 = v6;
        v5 = v2;
        v6 = v7;
        v7 = v8;
        v8 = v9;
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat.obtain(v3, v4, v5, v6, v7, v8); // androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat
        v3 = result;
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setCollectionItemInfo(v15, v3);
        goto L_00e8;
        v6 = 1;
        // virtual: androidx.recyclerview.widget.GridLayoutManager$LayoutParams.getSpanIndex -> int
        result = androidx.recyclerview.widget.GridLayoutManager$LayoutParams.getSpanIndex(v1);
        v7 = result;
        // virtual: androidx.recyclerview.widget.GridLayoutManager$LayoutParams.getSpanSize -> int
        result = androidx.recyclerview.widget.GridLayoutManager$LayoutParams.getSpanSize(v1);
        v8 = result;
        v3 = v11.mSpanCount; // int
        if (v3 <= v5) goto L_00ca;
        // virtual: androidx.recyclerview.widget.GridLayoutManager$LayoutParams.getSpanSize -> int
        result = androidx.recyclerview.widget.GridLayoutManager$LayoutParams.getSpanSize(v1);
        v3 = result;
        v9 = v11.mSpanCount; // int
        if (v3 != v9) goto L_00ca;
        v9 = 1;
        goto L_00cc;
        v9 = 0;
        v10 = 0;
        v3 = v2;
        v4 = v6;
        v5 = v7;
        v6 = v8;
        v7 = v9;
        v8 = v10;
        result = androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat.obtain(v3, v4, v5, v6, v7, v8); // androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat
        v3 = result;
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat.setCollectionItemInfo(v15, v3);
        return;
    }

    public void method_29482() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.mSpanSizeLookup; // androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
        androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup.invalidateSpanIndexCache(v0);
        return;
    }

    public void method_29483() {
        v1 = this;
        v2 = v7;
        v0 = v1.mSpanSizeLookup; // androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
        androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup.invalidateSpanIndexCache(v0);
        return;
    }

    public void method_29484() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.mSpanSizeLookup; // androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
        androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup.invalidateSpanIndexCache(v0);
        return;
    }

    public void method_29485() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.mSpanSizeLookup; // androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
        androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup.invalidateSpanIndexCache(v0);
        return;
    }

    public void method_29486() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.mSpanSizeLookup; // androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
        androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup.invalidateSpanIndexCache(v0);
        return;
    }

    public void method_29487() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.recyclerview.widget.RecyclerView$State.isPreLayout -> boolean
        result = androidx.recyclerview.widget.RecyclerView$State.isPreLayout(v3);
        v0 = result;
        if (v0 == null) goto L_001e;
        androidx.recyclerview.widget.GridLayoutManager.cachePreLayoutSpanMapping(v1);
        androidx.recyclerview.widget.LinearLayoutManager.onLayoutChildren(v1, v2, v3);
        androidx.recyclerview.widget.GridLayoutManager.clearPreLayoutSpanMappingCache(v1);
        return;
    }

    public void method_29488() {
        v1 = this;
        v2 = v7;
        androidx.recyclerview.widget.LinearLayoutManager.onLayoutCompleted(v1, v2);
        v0 = 0;
        v1.mPendingSpanCountChange = v0; // boolean
        return;
    }

    public void method_29490() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        androidx.recyclerview.widget.GridLayoutManager.updateMeasurements(v1);
        androidx.recyclerview.widget.GridLayoutManager.ensureViewSet(v1);
        // super: androidx.recyclerview.widget.LinearLayoutManager.scrollHorizontallyBy -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.scrollHorizontallyBy(v1, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public void method_29491() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        androidx.recyclerview.widget.GridLayoutManager.updateMeasurements(v1);
        androidx.recyclerview.widget.GridLayoutManager.ensureViewSet(v1);
        // super: androidx.recyclerview.widget.LinearLayoutManager.scrollVerticallyBy -> int
        result = androidx.recyclerview.widget.LinearLayoutManager.scrollVerticallyBy(v1, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public void method_29493() {
        v7 = this;
        v8 = v15;
        v9 = v16;
        v10 = v17;
        v0 = v7.mCachedBorders; // int[]
        if (v0 != null) goto L_001e;
        androidx.recyclerview.widget.LinearLayoutManager.setMeasuredDimension(v7, v8, v9, v10);
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getPaddingLeft -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getPaddingLeft(v7);
        v0 = result;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getPaddingRight -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getPaddingRight(v7);
        v1 = result;
        v0 += v1;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getPaddingTop -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getPaddingTop(v7);
        v1 = result;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getPaddingBottom -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getPaddingBottom(v7);
        v2 = result;
        v1 += v2;
        v2 = v7.mOrientation; // int
        v3 = 1;
        if (v2 != v3) goto L_0086;
        // virtual: android.graphics.Rect.height -> int
        result = android.graphics.Rect.height(v8);
        v2 = result;
        v2 += v1;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getMinimumHeight -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getMinimumHeight(v7);
        v4 = result;
        // static: androidx.recyclerview.widget.GridLayoutManager.chooseSize -> int
        result = androidx.recyclerview.widget.GridLayoutManager.chooseSize(v10, v2, v4);
        v4 = result;
        v5 = v7.mCachedBorders; // int[]
        v6 = v5.length;
        v6 -= v3;
        v3 = v0[v5];
        v3 += v0;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getMinimumWidth -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getMinimumWidth(v7);
        v5 = result;
        // static: androidx.recyclerview.widget.GridLayoutManager.chooseSize -> int
        result = androidx.recyclerview.widget.GridLayoutManager.chooseSize(v9, v3, v5);
        v2 = result;
        goto L_00c2;
        // virtual: android.graphics.Rect.width -> int
        result = android.graphics.Rect.width(v8);
        v2 = result;
        v2 += v0;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getMinimumWidth -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getMinimumWidth(v7);
        v4 = result;
        // static: androidx.recyclerview.widget.GridLayoutManager.chooseSize -> int
        result = androidx.recyclerview.widget.GridLayoutManager.chooseSize(v9, v2, v4);
        v4 = result;
        v5 = v7.mCachedBorders; // int[]
        v6 = v5.length;
        v6 -= v3;
        v3 = v0[v5];
        v3 += v1;
        // virtual: androidx.recyclerview.widget.GridLayoutManager.getMinimumHeight -> int
        result = androidx.recyclerview.widget.GridLayoutManager.getMinimumHeight(v7);
        v5 = result;
        // static: androidx.recyclerview.widget.GridLayoutManager.chooseSize -> int
        result = androidx.recyclerview.widget.GridLayoutManager.chooseSize(v10, v3, v5);
        v3 = result;
        v2 = v4;
        v4 = v3;
        androidx.recyclerview.widget.GridLayoutManager.setMeasuredDimension(v7, v2, v4);
        return;
    }

    public void method_29494() {
        v3 = this;
        v4 = v9;
        v0 = v3.mSpanCount; // int
        if (v4 != v0) goto L_0012;
        return;
        v0 = 1;
        v3.mPendingSpanCountChange = v0; // boolean
        if (v4 < v0) goto L_0032;
        v3.mSpanCount = v4; // int
        v0 = v3.mSpanSizeLookup; // androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
        androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup.invalidateSpanIndexCache(v0);
        androidx.recyclerview.widget.GridLayoutManager.requestLayout(v3);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Span count should be at least 1. Provided ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_29495() {
        v0 = this;
        v1 = v6;
        v0.mSpanSizeLookup = v1; // androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup
        return;
    }

    public void method_29496() {
        v2 = this;
        v3 = v8;
        if (v3 != null) goto L_0016;
        v0 = 0;
        androidx.recyclerview.widget.LinearLayoutManager.setStackFromEnd(v2, v0);
        return;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "GridLayoutManager does not support stack from end. Consider using reverse layout";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_29499() {
        v1 = this;
        v0 = v1.mPendingSavedState; // androidx.recyclerview.widget.LinearLayoutManager$SavedState
        if (v0 != null) goto L_0018;
        v0 = v1.mPendingSpanCountChange; // boolean
        if (v0 != null) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

}
