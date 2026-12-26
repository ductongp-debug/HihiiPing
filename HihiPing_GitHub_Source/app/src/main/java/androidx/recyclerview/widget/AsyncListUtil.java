package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/AsyncListUtil;
public class AsyncListUtil {

    // --- Static Fields ---
    static final boolean DEBUG;
    static java.lang.String TAG;

    // --- Instance Fields ---
     boolean mAllowScrollHints;
    private final androidx.recyclerview.widget.ThreadUtil$BackgroundCallback mBackgroundCallback;
    final androidx.recyclerview.widget.ThreadUtil$BackgroundCallback mBackgroundProxy;
    final androidx.recyclerview.widget.AsyncListUtil$DataCallback mDataCallback;
     int mDisplayedGeneration;
     int mItemCount;
    private final androidx.recyclerview.widget.ThreadUtil$MainThreadCallback mMainThreadCallback;
    final androidx.recyclerview.widget.ThreadUtil$MainThreadCallback mMainThreadProxy;
    final android.util.SparseIntArray mMissingPositions;
    final int[] mPrevRange;
     int mRequestedGeneration;
    private int mScrollHint;
    final java.lang.Class mTClass;
    final androidx.recyclerview.widget.TileList mTileList;
    final int mTileSize;
    final int[] mTmpRange;
    final int[] mTmpRangeExtended;
    final androidx.recyclerview.widget.AsyncListUtil$ViewCallback mViewCallback;

    static {
        v0 = "AsyncListUtil";
        androidx.recyclerview.widget.AsyncListUtil.TAG = v0; // static java.lang.String
        return;
    }

    public void AsyncListUtil(java.lang.Class p0, int p1, androidx.recyclerview.widget.AsyncListUtil$DataCallback p2, androidx.recyclerview.widget.AsyncListUtil$ViewCallback p3) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v3 = /* new java.lang.Object(); */ java.lang.Object.<init>(v3);
        v0 = 2;
        v1 = new int[v0];
        v3.mTmpRange = v1; // int[]
        v1 = new int[v0];
        v3.mPrevRange = v1; // int[]
        v0 = new int[v0];
        v3.mTmpRangeExtended = v0; // int[]
        v0 = 0;
        v3.mScrollHint = v0; // int
        v3.mItemCount = v0; // int
        v3.mDisplayedGeneration = v0; // int
        v3.mRequestedGeneration = v0; // int
        v0 = new android.util.SparseIntArray();
        v0 = /* new android.util.SparseIntArray(); */ android.util.SparseIntArray.<init>(v0);
        v3.mMissingPositions = v0; // android.util.SparseIntArray
        v0 = new androidx.recyclerview.widget.AsyncListUtil$1();
        v0 = /* new androidx.recyclerview.widget.AsyncListUtil$1(v3); */ androidx.recyclerview.widget.AsyncListUtil$1.<init>(v0, v3);
        v3.mMainThreadCallback = v0; // androidx.recyclerview.widget.ThreadUtil$MainThreadCallback
        v1 = new androidx.recyclerview.widget.AsyncListUtil$2();
        v1 = /* new androidx.recyclerview.widget.AsyncListUtil$2(v3); */ androidx.recyclerview.widget.AsyncListUtil$2.<init>(v1, v3);
        v3.mBackgroundCallback = v1; // androidx.recyclerview.widget.ThreadUtil$BackgroundCallback
        v3.mTClass = v4; // java.lang.Class
        v3.mTileSize = v5; // int
        v3.mDataCallback = v6; // androidx.recyclerview.widget.AsyncListUtil$DataCallback
        v3.mViewCallback = v7; // androidx.recyclerview.widget.AsyncListUtil$ViewCallback
        v2 = new androidx.recyclerview.widget.TileList();
        v2 = /* new androidx.recyclerview.widget.TileList(v5); */ androidx.recyclerview.widget.TileList.<init>(v2, v5);
        v3.mTileList = v2; // androidx.recyclerview.widget.TileList
        v2 = new androidx.recyclerview.widget.MessageThreadUtil();
        v2 = /* new androidx.recyclerview.widget.MessageThreadUtil(); */ androidx.recyclerview.widget.MessageThreadUtil.<init>(v2);
        // interface: androidx.recyclerview.widget.ThreadUtil.getMainThreadProxy -> androidx.recyclerview.widget.ThreadUtil$MainThreadCallback
        result = androidx.recyclerview.widget.ThreadUtil.getMainThreadProxy(v2, v0);
        v0 = result;
        v3.mMainThreadProxy = v0; // androidx.recyclerview.widget.ThreadUtil$MainThreadCallback
        // interface: androidx.recyclerview.widget.ThreadUtil.getBackgroundProxy -> androidx.recyclerview.widget.ThreadUtil$BackgroundCallback
        result = androidx.recyclerview.widget.ThreadUtil.getBackgroundProxy(v2, v1);
        v0 = result;
        v3.mBackgroundProxy = v0; // androidx.recyclerview.widget.ThreadUtil$BackgroundCallback
        androidx.recyclerview.widget.AsyncListUtil.refresh(v3);
        return;
    }

    private boolean isRefreshPending() {
        v2 = this;
        v0 = v2.mRequestedGeneration; // int
        v1 = v2.mDisplayedGeneration; // int
        if (v0 == v1) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    public void method_28846() {
        v3 = this;
        v4 = v9;
        if (v4 < 0) goto L_003e;
        v0 = v3.mItemCount; // int
        if (v4 >= v0) goto L_003e;
        v0 = v3.mTileList; // androidx.recyclerview.widget.TileList
        // virtual: androidx.recyclerview.widget.TileList.getItemAt -> java.lang.Object
        result = androidx.recyclerview.widget.TileList.getItemAt(v0, v4);
        v0 = result;
        if (v0 != null) goto L_003c;
        // direct: androidx.recyclerview.widget.AsyncListUtil.isRefreshPending -> boolean
        result = androidx.recyclerview.widget.AsyncListUtil.isRefreshPending(v3);
        v1 = result;
        if (v1 != null) goto L_003c;
        v1 = v3.mMissingPositions; // android.util.SparseIntArray
        v2 = 0;
        android.util.SparseIntArray.put(v1, v4, v2);
        return v0;
        v0 = new java.lang.IndexOutOfBoundsException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v2 = " is not within 0 and ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v3.mItemCount; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IndexOutOfBoundsException(v1); */ java.lang.IndexOutOfBoundsException.<init>(v0, v1);
        throw v0;
    }

    public void method_28847() {
        v1 = this;
        v0 = v1.mItemCount; // int
        return v0;
    }

     void method_28849() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "[MAIN] ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // static: java.lang.String.format -> java.lang.String
        result = java.lang.String.format(v3, v4);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "AsyncListUtil";
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v1, v0);
        return;
    }

    public void method_28850() {
        v1 = this;
        // direct: androidx.recyclerview.widget.AsyncListUtil.isRefreshPending -> boolean
        result = androidx.recyclerview.widget.AsyncListUtil.isRefreshPending(v1);
        v0 = result;
        if (v0 == null) goto L_0012;
        return;
        androidx.recyclerview.widget.AsyncListUtil.updateRange(v1);
        v0 = 1;
        v1.mAllowScrollHints = v0; // boolean
        return;
    }

    public void method_28851() {
        v2 = this;
        v0 = v2.mMissingPositions; // android.util.SparseIntArray
        android.util.SparseIntArray.clear(v0);
        v0 = v2.mBackgroundProxy; // androidx.recyclerview.widget.ThreadUtil$BackgroundCallback
        v1 = v2.mRequestedGeneration; // int
        v1 = v1 + 1;
        v2.mRequestedGeneration = v1; // int
        androidx.recyclerview.widget.ThreadUtil$BackgroundCallback.refresh(v0, v1);
        return;
    }

     void method_28852() {
        v10 = this;
        v0 = v10.mViewCallback; // androidx.recyclerview.widget.AsyncListUtil$ViewCallback
        v1 = v10.mTmpRange; // int[]
        androidx.recyclerview.widget.AsyncListUtil$ViewCallback.getItemRangeInto(v0, v1);
        v0 = v10.mTmpRange; // int[]
        v1 = 0;
        v2 = v0[v0];
        v3 = 1;
        v4 = v0[v0];
        if (v2 > v4) goto L_0132;
        v2 = v0[v0];
        if (v2 >= 0) goto L_0032;
        goto L_0132;
        v2 = v0[v0];
        v4 = v10.mItemCount; // int
        if (v2 < v4) goto L_0040;
        return;
        v2 = v10.mAllowScrollHints; // boolean
        if (v2 != null) goto L_004e;
        v10.mScrollHint = v1; // int
        goto L_0096;
        v2 = v0[v0];
        v4 = v10.mPrevRange; // int[]
        v5 = v0[v4];
        if (v2 > v5) goto L_0092;
        v2 = v0[v4];
        v5 = v0[v0];
        if (v2 <= v5) goto L_006c;
        goto L_0092;
        v2 = v0[v0];
        v5 = v0[v4];
        if (v2 >= v5) goto L_007e;
        v10.mScrollHint = v3; // int
        goto L_0096;
        v2 = v0[v0];
        v4 = v0[v4];
        if (v2 <= v4) goto L_0096;
        v2 = 2;
        v10.mScrollHint = v2; // int
        goto L_0096;
        v10.mScrollHint = v1; // int
        v2 = v10.mPrevRange; // int[]
        v4 = v0[v0];
        v0[v2] = v4;
        v4 = v0[v0];
        v0[v2] = v4;
        v2 = v10.mViewCallback; // androidx.recyclerview.widget.AsyncListUtil$ViewCallback
        v4 = v10.mTmpRangeExtended; // int[]
        v5 = v10.mScrollHint; // int
        androidx.recyclerview.widget.AsyncListUtil$ViewCallback.extendRangeInto(v2, v0, v4, v5);
        v0 = v10.mTmpRangeExtended; // int[]
        v2 = v10.mTmpRange; // int[]
        v2 = v0[v2];
        v4 = v0[v0];
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v4, v1);
        v4 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v2, v4);
        v2 = result;
        v0[v0] = v2;
        v0 = v10.mTmpRangeExtended; // int[]
        v2 = v10.mTmpRange; // int[]
        v2 = v0[v2];
        v4 = v0[v0];
        v5 = v10.mItemCount; // int
        v5 -= v3;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v4, v5);
        v4 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v4);
        v2 = result;
        v0[v0] = v2;
        v4 = v10.mBackgroundProxy; // androidx.recyclerview.widget.ThreadUtil$BackgroundCallback
        v0 = v10.mTmpRange; // int[]
        v5 = v0[v0];
        v6 = v0[v0];
        v0 = v10.mTmpRangeExtended; // int[]
        v7 = v0[v0];
        v8 = v0[v0];
        v9 = v10.mScrollHint; // int
        androidx.recyclerview.widget.ThreadUtil$BackgroundCallback.updateRange(v4, v5, v6, v7, v8, v9);
        return;
        return;
    }

}
