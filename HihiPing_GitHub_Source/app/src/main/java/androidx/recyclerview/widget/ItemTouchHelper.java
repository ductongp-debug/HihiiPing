package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/ItemTouchHelper;
public class ItemTouchHelper extends androidx.recyclerview.widget.RecyclerView$ItemDecoration implements androidx.recyclerview.widget.RecyclerView$OnChildAttachStateChangeListener {

    // --- Static Fields ---
    static final int ACTION_MODE_DRAG_MASK;
    private static final int ACTION_MODE_IDLE_MASK;
    static final int ACTION_MODE_SWIPE_MASK;
    public static final int ACTION_STATE_DRAG;
    public static final int ACTION_STATE_IDLE;
    public static final int ACTION_STATE_SWIPE;
    private static final int ACTIVE_POINTER_ID_NONE;
    public static final int ANIMATION_TYPE_DRAG;
    public static final int ANIMATION_TYPE_SWIPE_CANCEL;
    public static final int ANIMATION_TYPE_SWIPE_SUCCESS;
    private static final boolean DEBUG;
    static final int DIRECTION_FLAG_COUNT;
    public static final int DOWN;
    public static final int END;
    public static final int LEFT;
    private static final int PIXELS_PER_SECOND;
    public static final int RIGHT;
    public static final int START;
    private static java.lang.String TAG;
    public static final int UP;

    // --- Instance Fields ---
    private int mActionState;
     int mActivePointerId;
     androidx.recyclerview.widget.ItemTouchHelper$Callback mCallback;
    private androidx.recyclerview.widget.RecyclerView$ChildDrawingOrderCallback mChildDrawingOrderCallback;
    private java.util.List mDistances;
    private long mDragScrollStartTimeInMs;
     float mDx;
     float mDy;
     androidx.core.view.GestureDetectorCompat mGestureDetector;
     float mInitialTouchX;
     float mInitialTouchY;
    private androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener mItemTouchHelperGestureListener;
    private float mMaxSwipeVelocity;
    private final androidx.recyclerview.widget.RecyclerView$OnItemTouchListener mOnItemTouchListener;
     android.view.View mOverdrawChild;
     int mOverdrawChildPosition;
    final java.util.List mPendingCleanup;
     java.util.List mRecoverAnimations;
     androidx.recyclerview.widget.RecyclerView mRecyclerView;
    final java.lang.Runnable mScrollRunnable;
     androidx.recyclerview.widget.RecyclerView$ViewHolder mSelected;
     int mSelectedFlags;
    private float mSelectedStartX;
    private float mSelectedStartY;
    private int mSlop;
    private java.util.List mSwapTargets;
    private float mSwipeEscapeVelocity;
    private final float[] mTmpPosition;
    private android.graphics.Rect mTmpRect;
     android.view.VelocityTracker mVelocityTracker;

    static {
        v0 = "ItemTouchHelper";
        androidx.recyclerview.widget.ItemTouchHelper.TAG = v0; // static java.lang.String
        return;
    }

    public void ItemTouchHelper(androidx.recyclerview.widget.ItemTouchHelper$Callback p0) {
        v3 = this;
        v4 = p0;
        v3 = /* new androidx.recyclerview.widget.RecyclerView$ItemDecoration(); */ androidx.recyclerview.widget.RecyclerView$ItemDecoration.<init>(v3);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v3.mPendingCleanup = v0; // java.util.List
        v0 = 2;
        v0 = new float[v0];
        v3.mTmpPosition = v0; // float[]
        v0 = 0;
        v3.mSelected = v0; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v1 = -1;
        v3.mActivePointerId = v1; // int
        v2 = 0;
        v3.mActionState = v2; // int
        v2 = new java.util.ArrayList();
        v2 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v2);
        v3.mRecoverAnimations = v2; // java.util.List
        v2 = new androidx.recyclerview.widget.ItemTouchHelper$1();
        v2 = /* new androidx.recyclerview.widget.ItemTouchHelper$1(v3); */ androidx.recyclerview.widget.ItemTouchHelper$1.<init>(v2, v3);
        v3.mScrollRunnable = v2; // java.lang.Runnable
        v3.mChildDrawingOrderCallback = v0; // androidx.recyclerview.widget.RecyclerView$ChildDrawingOrderCallback
        v3.mOverdrawChild = v0; // android.view.View
        v3.mOverdrawChildPosition = v1; // int
        v0 = new androidx.recyclerview.widget.ItemTouchHelper$2();
        v0 = /* new androidx.recyclerview.widget.ItemTouchHelper$2(v3); */ androidx.recyclerview.widget.ItemTouchHelper$2.<init>(v0, v3);
        v3.mOnItemTouchListener = v0; // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
        v3.mCallback = v4; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        return;
    }

    private void addChildDrawingOrderCallback() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0012;
        return;
        v0 = v2.mChildDrawingOrderCallback; // androidx.recyclerview.widget.RecyclerView$ChildDrawingOrderCallback
        if (v0 != null) goto L_0028;
        v0 = new androidx.recyclerview.widget.ItemTouchHelper$5();
        v0 = /* new androidx.recyclerview.widget.ItemTouchHelper$5(v2); */ androidx.recyclerview.widget.ItemTouchHelper$5.<init>(v0, v2);
        v2.mChildDrawingOrderCallback = v0; // androidx.recyclerview.widget.RecyclerView$ChildDrawingOrderCallback
        v0 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        v1 = v2.mChildDrawingOrderCallback; // androidx.recyclerview.widget.RecyclerView$ChildDrawingOrderCallback
        androidx.recyclerview.widget.RecyclerView.setChildDrawingOrderCallback(v0, v1);
        return;
    }

    private int checkHorizontalSwipe(androidx.recyclerview.widget.RecyclerView$ViewHolder p0, int p1) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v0 = v10 & 12;
        if (v0 == null) goto L_0102;
        v0 = v8.mDx; // float
        v1 = 8;
        v2 = 4;
        v3 = 0;
        v0 = cmpl-float(v0, v3);
        if (v0 <= 0) goto L_002e;
        v0 = 8;
        goto L_0030;
        v0 = 4;
        v4 = v8.mVelocityTracker; // android.view.VelocityTracker
        if (v4 == null) goto L_00c6;
        v5 = v8.mActivePointerId; // int
        v6 = -1;
        if (v5 <= v6) goto L_00c6;
        v5 = 1000;
        v6 = v8.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        v7 = v8.mMaxSwipeVelocity; // float
        // virtual: androidx.recyclerview.widget.ItemTouchHelper$Callback.getSwipeVelocityThreshold -> float
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.getSwipeVelocityThreshold(v6, v7);
        v6 = result;
        android.view.VelocityTracker.computeCurrentVelocity(v4, v5, v6);
        v4 = v8.mVelocityTracker; // android.view.VelocityTracker
        v5 = v8.mActivePointerId; // int
        // virtual: android.view.VelocityTracker.getXVelocity -> float
        result = android.view.VelocityTracker.getXVelocity(v4, v5);
        v4 = result;
        v5 = v8.mVelocityTracker; // android.view.VelocityTracker
        v6 = v8.mActivePointerId; // int
        // virtual: android.view.VelocityTracker.getYVelocity -> float
        result = android.view.VelocityTracker.getYVelocity(v5, v6);
        v5 = result;
        v3 = cmpl-float(v4, v3);
        if (v3 <= 0) goto L_0086;
        goto L_0088;
        v1 = 4;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v4);
        v2 = result;
        v3 = v1 & v10;
        if (v3 == null) goto L_00c6;
        if (v0 != v1) goto L_00c6;
        v3 = v8.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        v6 = v8.mSwipeEscapeVelocity; // float
        // virtual: androidx.recyclerview.widget.ItemTouchHelper$Callback.getSwipeEscapeVelocity -> float
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.getSwipeEscapeVelocity(v3, v6);
        v3 = result;
        v3 = cmpl-float(v2, v3);
        if (v3 < 0) goto L_00c6;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v5);
        v3 = result;
        v3 = cmpl-float(v2, v3);
        if (v3 <= 0) goto L_00c6;
        return v1;
        v1 = v8.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getWidth(v1);
        v1 = result;
        v1 = (float) v1;
        v2 = v8.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        // virtual: androidx.recyclerview.widget.ItemTouchHelper$Callback.getSwipeThreshold -> float
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.getSwipeThreshold(v2, v9);
        v2 = result;
        v1 = v1 * v2;
        v2 = v10 & v0;
        if (v2 == null) goto L_0102;
        v2 = v8.mDx; // float
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v2);
        v2 = result;
        v2 = cmpl-float(v2, v1);
        if (v2 <= 0) goto L_0102;
        return v0;
        v0 = 0;
        return v0;
    }

    private int checkVerticalSwipe(androidx.recyclerview.widget.RecyclerView$ViewHolder p0, int p1) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v0 = v10 & 3;
        if (v0 == null) goto L_00fe;
        v0 = v8.mDy; // float
        v1 = 2;
        v2 = 1;
        v3 = 0;
        v0 = cmpl-float(v0, v3);
        if (v0 <= 0) goto L_002a;
        v0 = 2;
        goto L_002c;
        v0 = 1;
        v4 = v8.mVelocityTracker; // android.view.VelocityTracker
        if (v4 == null) goto L_00c2;
        v5 = v8.mActivePointerId; // int
        v6 = -1;
        if (v5 <= v6) goto L_00c2;
        v5 = 1000;
        v6 = v8.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        v7 = v8.mMaxSwipeVelocity; // float
        // virtual: androidx.recyclerview.widget.ItemTouchHelper$Callback.getSwipeVelocityThreshold -> float
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.getSwipeVelocityThreshold(v6, v7);
        v6 = result;
        android.view.VelocityTracker.computeCurrentVelocity(v4, v5, v6);
        v4 = v8.mVelocityTracker; // android.view.VelocityTracker
        v5 = v8.mActivePointerId; // int
        // virtual: android.view.VelocityTracker.getXVelocity -> float
        result = android.view.VelocityTracker.getXVelocity(v4, v5);
        v4 = result;
        v5 = v8.mVelocityTracker; // android.view.VelocityTracker
        v6 = v8.mActivePointerId; // int
        // virtual: android.view.VelocityTracker.getYVelocity -> float
        result = android.view.VelocityTracker.getYVelocity(v5, v6);
        v5 = result;
        v3 = cmpl-float(v5, v3);
        if (v3 <= 0) goto L_0082;
        goto L_0084;
        v1 = 1;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v5);
        v2 = result;
        v3 = v1 & v10;
        if (v3 == null) goto L_00c2;
        if (v1 != v0) goto L_00c2;
        v3 = v8.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        v6 = v8.mSwipeEscapeVelocity; // float
        // virtual: androidx.recyclerview.widget.ItemTouchHelper$Callback.getSwipeEscapeVelocity -> float
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.getSwipeEscapeVelocity(v3, v6);
        v3 = result;
        v3 = cmpl-float(v2, v3);
        if (v3 < 0) goto L_00c2;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v4);
        v3 = result;
        v3 = cmpl-float(v2, v3);
        if (v3 <= 0) goto L_00c2;
        return v1;
        v1 = v8.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getHeight(v1);
        v1 = result;
        v1 = (float) v1;
        v2 = v8.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        // virtual: androidx.recyclerview.widget.ItemTouchHelper$Callback.getSwipeThreshold -> float
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.getSwipeThreshold(v2, v9);
        v2 = result;
        v1 = v1 * v2;
        v2 = v10 & v0;
        if (v2 == null) goto L_00fe;
        v2 = v8.mDy; // float
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v2);
        v2 = result;
        v2 = cmpl-float(v2, v1);
        if (v2 <= 0) goto L_00fe;
        return v0;
        v0 = 0;
        return v0;
    }

    private void destroyCallbacks() {
        v6 = this;
        v0 = v6.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        androidx.recyclerview.widget.RecyclerView.removeItemDecoration(v0, v6);
        v0 = v6.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        v1 = v6.mOnItemTouchListener; // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
        androidx.recyclerview.widget.RecyclerView.removeOnItemTouchListener(v0, v1);
        v0 = v6.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        androidx.recyclerview.widget.RecyclerView.removeOnChildAttachStateChangeListener(v0, v6);
        v0 = v6.mRecoverAnimations; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v0 = result;
        v1 = v0 + -1;
        if (v1 < 0) goto L_0064;
        v2 = v6.mRecoverAnimations; // java.util.List
        v3 = 0;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v3);
        v2 = result;
        v2 = (androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) v0;
        v3 = v6.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        v4 = v6.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        v5 = v2.mViewHolder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        androidx.recyclerview.widget.ItemTouchHelper$Callback.clearView(v3, v4, v5);
        v1 = v1 + -1;
        goto L_0036;
        v1 = v6.mRecoverAnimations; // java.util.List
        java.util.List.clear(v1);
        v1 = 0;
        v6.mOverdrawChild = v1; // android.view.View
        v1 = -1;
        v6.mOverdrawChildPosition = v1; // int
        androidx.recyclerview.widget.ItemTouchHelper.releaseVelocityTracker(v6);
        androidx.recyclerview.widget.ItemTouchHelper.stopGestureDetection(v6);
        return;
    }

    private java.util.List findSwapTargets(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        v20 = this;
        v21 = p0;
        v0 = v20;
        v1 = v21;
        v2 = v0.mSwapTargets; // java.util.List
        if (v2 != null) goto L_0036;
        v2 = new java.util.ArrayList();
        v2 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v2);
        v0.mSwapTargets = v2; // java.util.List
        v2 = new java.util.ArrayList();
        v2 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v2);
        v0.mDistances = v2; // java.util.List
        goto L_0046;
        java.util.List.clear(v2);
        v2 = v0.mDistances; // java.util.List
        java.util.List.clear(v2);
        v2 = v0.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        // virtual: androidx.recyclerview.widget.ItemTouchHelper$Callback.getBoundingBoxMargin -> int
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.getBoundingBoxMargin(v2);
        v2 = result;
        v3 = v0.mSelectedStartX; // float
        v4 = v0.mDx; // float
        v3 += v4;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v3);
        v3 = result;
        v3 -= v2;
        v4 = v0.mSelectedStartY; // float
        v5 = v0.mDy; // float
        v4 += v5;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v4);
        v4 = result;
        v4 -= v2;
        v5 = v1.itemView; // android.view.View
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v5);
        v5 = result;
        v5 += v3;
        v6 = v2 * 2;
        v5 += v6;
        v6 = v1.itemView; // android.view.View
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v6);
        v6 = result;
        v6 += v4;
        v7 = v2 * 2;
        v6 += v7;
        v7 = v3 + v5;
        v7 = v7 / 2;
        v8 = v4 + v6;
        v8 = v8 / 2;
        v9 = v0.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getLayoutManager -> androidx.recyclerview.widget.RecyclerView$LayoutManager
        result = androidx.recyclerview.widget.RecyclerView.getLayoutManager(v9);
        v9 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildCount -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildCount(v9);
        v10 = result;
        v11 = 0;
        if (v11 >= v10) goto L_0244;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildAt(v9, v11);
        v12 = result;
        v13 = v1.itemView; // android.view.View
        if (v12 != v13) goto L_00e8;
        v19 = v2;
        v16 = v3;
        goto L_0230;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v12);
        v13 = result;
        if (v13 < v4) goto L_0228;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v12);
        v13 = result;
        if (v13 > v6) goto L_0228;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v12);
        v13 = result;
        if (v13 < v3) goto L_021e;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v12);
        v13 = result;
        if (v13 <= v5) goto L_0124;
        v19 = v2;
        v16 = v3;
        goto L_0230;
        v13 = v0.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getChildViewHolder -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolder(v13, v12);
        v13 = result;
        v14 = v0.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        v15 = v0.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        v1 = v0.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        // virtual: androidx.recyclerview.widget.ItemTouchHelper$Callback.canDropOver -> boolean
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.canDropOver(v14, v15, v1, v13);
        v1 = result;
        if (v1 == null) goto L_0214;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v12);
        v1 = result;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v12);
        v14 = result;
        v1 += v14;
        v1 = v1 / 2;
        v1 = v7 - v1;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v1);
        v1 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v12);
        v14 = result;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v12);
        v15 = result;
        v14 += v15;
        v14 = v14 / 2;
        v14 = v8 - v14;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v14);
        v14 = result;
        v15 = v1 * v1;
        v16 = v14 * v14;
        v15 = v15 + v16;
        v16 = 0;
        v17 = v1;
        v1 = v0.mSwapTargets; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v1);
        v1 = result;
        v18 = 0;
        v19 = v2;
        v2 = v16;
        v16 = v3;
        v3 = v18;
        if (v3 >= v1) goto L_01f2;
        v18 = v1;
        v1 = v0.mDistances; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v1, v3);
        v1 = result;
        v1 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v1);
        v1 = result;
        if (v15 <= v1) goto L_01f6;
        v2 = v2 + 1;
        v3 = v3 + 1;
        v1 = v18;
        goto L_01c0;
        v18 = v1;
        v1 = v0.mSwapTargets; // java.util.List
        java.util.List.add(v1, v2, v13);
        v1 = v0.mDistances; // java.util.List
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v15);
        v3 = result;
        java.util.List.add(v1, v2, v3);
        goto L_0230;
        v19 = v2;
        v16 = v3;
        goto L_0230;
        v19 = v2;
        v16 = v3;
        goto L_0230;
        v19 = v2;
        v16 = v3;
        v11 = v11 + 1;
        v1 = v21;
        v3 = v16;
        v2 = v19;
        goto L_00c8;
        v1 = v0.mSwapTargets; // java.util.List
        return v1;
    }

    private androidx.recyclerview.widget.RecyclerView$ViewHolder findSwipedView(android.view.MotionEvent p0) {
        v9 = this;
        v10 = p0;
        v0 = v9.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getLayoutManager -> androidx.recyclerview.widget.RecyclerView$LayoutManager
        result = androidx.recyclerview.widget.RecyclerView.getLayoutManager(v0);
        v0 = result;
        v1 = v9.mActivePointerId; // int
        v2 = 0;
        v3 = -1;
        if (v1 != v3) goto L_0022;
        return v2;
        // virtual: android.view.MotionEvent.findPointerIndex -> int
        result = android.view.MotionEvent.findPointerIndex(v10, v1);
        v1 = result;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v10, v1);
        v3 = result;
        v4 = v9.mInitialTouchX; // float
        v3 -= v4;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v10, v1);
        v4 = result;
        v5 = v9.mInitialTouchY; // float
        v4 -= v5;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v3);
        v5 = result;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v4);
        v6 = result;
        v7 = v9.mSlop; // int
        v8 = (float) v7;
        v8 = cmpg-float(v5, v8);
        if (v8 >= 0) goto L_0070;
        v7 = (float) v7;
        v7 = cmpg-float(v6, v7);
        if (v7 >= 0) goto L_0070;
        return v2;
        v7 = cmpl-float(v5, v6);
        if (v7 <= 0) goto L_0086;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally(v0);
        v7 = result;
        if (v7 == null) goto L_0086;
        return v2;
        v7 = cmpl-float(v6, v5);
        if (v7 <= 0) goto L_009c;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically(v0);
        v7 = result;
        if (v7 == null) goto L_009c;
        return v2;
        // virtual: androidx.recyclerview.widget.ItemTouchHelper.findChildView -> android.view.View
        result = androidx.recyclerview.widget.ItemTouchHelper.findChildView(v9, v10);
        v7 = result;
        if (v7 != null) goto L_00aa;
        return v2;
        v2 = v9.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getChildViewHolder -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolder(v2, v7);
        v2 = result;
        return v2;
    }

    private void getSelectedDxDy(float[] p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mSelectedFlags; // int
        v0 = v0 & 12;
        v1 = 0;
        if (v0 == null) goto L_003a;
        v0 = v3.mSelectedStartX; // float
        v2 = v3.mDx; // float
        v0 += v2;
        v2 = v3.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v2 = v2.itemView; // android.view.View
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v2);
        v2 = result;
        v2 = (float) v2;
        v0 -= v2;
        v0[v4] = v0;
        goto L_004e;
        v0 = v3.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v0 = v0.itemView; // android.view.View
        // virtual: android.view.View.getTranslationX -> float
        result = android.view.View.getTranslationX(v0);
        v0 = result;
        v0[v4] = v0;
        v0 = v3.mSelectedFlags; // int
        v0 = v0 & 3;
        v1 = 1;
        if (v0 == null) goto L_0080;
        v0 = v3.mSelectedStartY; // float
        v2 = v3.mDy; // float
        v0 += v2;
        v2 = v3.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v2 = v2.itemView; // android.view.View
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v2);
        v2 = result;
        v2 = (float) v2;
        v0 -= v2;
        v0[v4] = v0;
        goto L_0094;
        v0 = v3.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v0 = v0.itemView; // android.view.View
        // virtual: android.view.View.getTranslationY -> float
        result = android.view.View.getTranslationY(v0);
        v0 = result;
        v0[v4] = v0;
        return;
    }

    private static boolean hitTest(android.view.View p0, float p1, float p2, float p3, float p4) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v5 = p4;
        v0 = cmpl-float(v2, v4);
        if (v0 < 0) goto L_0050;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v1);
        v0 = result;
        v0 = (float) v0;
        v0 += v4;
        v0 = cmpg-float(v2, v0);
        if (v0 > 0) goto L_0050;
        v0 = cmpl-float(v3, v5);
        if (v0 < 0) goto L_0050;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v1);
        v0 = result;
        v0 = (float) v0;
        v0 += v5;
        v0 = cmpg-float(v3, v0);
        if (v0 > 0) goto L_0050;
        v0 = 1;
        goto L_0052;
        v0 = 0;
        return v0;
    }

    private void releaseVelocityTracker() {
        v1 = this;
        v0 = v1.mVelocityTracker; // android.view.VelocityTracker
        if (v0 == null) goto L_0018;
        android.view.VelocityTracker.recycle(v0);
        v0 = 0;
        v1.mVelocityTracker = v0; // android.view.VelocityTracker
        return;
    }

    private void setupCallbacks() {
        v3 = this;
        v0 = v3.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getContext -> android.content.Context
        result = androidx.recyclerview.widget.RecyclerView.getContext(v0);
        v0 = result;
        // static: android.view.ViewConfiguration.get -> android.view.ViewConfiguration
        result = android.view.ViewConfiguration.get(v0);
        v0 = result;
        // virtual: android.view.ViewConfiguration.getScaledTouchSlop -> int
        result = android.view.ViewConfiguration.getScaledTouchSlop(v0);
        v1 = result;
        v3.mSlop = v1; // int
        v1 = v3.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        androidx.recyclerview.widget.RecyclerView.addItemDecoration(v1, v3);
        v1 = v3.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        v2 = v3.mOnItemTouchListener; // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
        androidx.recyclerview.widget.RecyclerView.addOnItemTouchListener(v1, v2);
        v1 = v3.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        androidx.recyclerview.widget.RecyclerView.addOnChildAttachStateChangeListener(v1, v3);
        androidx.recyclerview.widget.ItemTouchHelper.startGestureDetection(v3);
        return;
    }

    private void startGestureDetection() {
        v3 = this;
        v0 = new androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener();
        v0 = /* new androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener(v3); */ androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener.<init>(v0, v3);
        v3.mItemTouchHelperGestureListener = v0; // androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener
        v0 = new androidx.core.view.GestureDetectorCompat();
        v1 = v3.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getContext -> android.content.Context
        result = androidx.recyclerview.widget.RecyclerView.getContext(v1);
        v1 = result;
        v2 = v3.mItemTouchHelperGestureListener; // androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener
        v0 = /* new androidx.core.view.GestureDetectorCompat(v1, v2); */ androidx.core.view.GestureDetectorCompat.<init>(v0, v1, v2);
        v3.mGestureDetector = v0; // androidx.core.view.GestureDetectorCompat
        return;
    }

    private void stopGestureDetection() {
        v2 = this;
        v0 = v2.mItemTouchHelperGestureListener; // androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener
        v1 = 0;
        if (v0 == null) goto L_0018;
        androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener.doNotReactToLongPress(v0);
        v2.mItemTouchHelperGestureListener = v1; // androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener
        v0 = v2.mGestureDetector; // androidx.core.view.GestureDetectorCompat
        if (v0 == null) goto L_0024;
        v2.mGestureDetector = v1; // androidx.core.view.GestureDetectorCompat
        return;
    }

    private int swipeIfNecessary(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        v7 = this;
        v8 = p0;
        v0 = v7.mActionState; // int
        v1 = 0;
        v2 = 2;
        if (v0 != v2) goto L_0016;
        return v1;
        v0 = v7.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        v2 = v7.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.ItemTouchHelper$Callback.getMovementFlags -> int
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.getMovementFlags(v0, v2, v8);
        v0 = result;
        v2 = v7.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        v3 = v7.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v3);
        v3 = result;
        // virtual: androidx.recyclerview.widget.ItemTouchHelper$Callback.convertToAbsoluteDirection -> int
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.convertToAbsoluteDirection(v2, v0, v3);
        v2 = result;
        v3 = 65280;
        v4 = v2 & v3;
        v4 = v4 >> 8;
        if (v4 != null) goto L_0052;
        return v1;
        v3 &= v0;
        v3 = v3 >> 8;
        v5 = v7.mDx; // float
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v5);
        v5 = result;
        v6 = v7.mDy; // float
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v6);
        v6 = result;
        v5 = cmpl-float(v5, v6);
        if (v5 <= 0) goto L_00b6;
        // direct: androidx.recyclerview.widget.ItemTouchHelper.checkHorizontalSwipe -> int
        result = androidx.recyclerview.widget.ItemTouchHelper.checkHorizontalSwipe(v7, v8, v4);
        v5 = result;
        v6 = v5;
        if (v5 <= 0) goto L_00a6;
        v1 = v3 & v6;
        if (v1 != null) goto L_00a4;
        v1 = v7.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v1);
        v1 = result;
        // static: androidx.recyclerview.widget.ItemTouchHelper$Callback.convertToRelativeDirection -> int
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.convertToRelativeDirection(v6, v1);
        v1 = result;
        return v1;
        return v6;
        // direct: androidx.recyclerview.widget.ItemTouchHelper.checkVerticalSwipe -> int
        result = androidx.recyclerview.widget.ItemTouchHelper.checkVerticalSwipe(v7, v8, v4);
        v5 = result;
        v6 = v5;
        if (v5 <= 0) goto L_00f4;
        return v6;
        // direct: androidx.recyclerview.widget.ItemTouchHelper.checkVerticalSwipe -> int
        result = androidx.recyclerview.widget.ItemTouchHelper.checkVerticalSwipe(v7, v8, v4);
        v5 = result;
        v6 = v5;
        if (v5 <= 0) goto L_00c6;
        return v6;
        // direct: androidx.recyclerview.widget.ItemTouchHelper.checkHorizontalSwipe -> int
        result = androidx.recyclerview.widget.ItemTouchHelper.checkHorizontalSwipe(v7, v8, v4);
        v5 = result;
        v6 = v5;
        if (v5 <= 0) goto L_00f4;
        v1 = v3 & v6;
        if (v1 != null) goto L_00f2;
        v1 = v7.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v1);
        v1 = result;
        // static: androidx.recyclerview.widget.ItemTouchHelper$Callback.convertToRelativeDirection -> int
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.convertToRelativeDirection(v6, v1);
        v1 = result;
        return v1;
        return v6;
        return v1;
    }

    public void method_29682() {
        v2 = this;
        v3 = v8;
        v0 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        if (v0 != v3) goto L_0012;
        return;
        if (v0 == null) goto L_001c;
        androidx.recyclerview.widget.ItemTouchHelper.destroyCallbacks(v2);
        v2.mRecyclerView = v3; // androidx.recyclerview.widget.RecyclerView
        if (v3 == null) goto L_0052;
        // virtual: androidx.recyclerview.widget.RecyclerView.getResources -> android.content.res.Resources
        result = androidx.recyclerview.widget.RecyclerView.getResources(v3);
        v0 = result;
        v1 = androidx.recyclerview.R$dimen.item_touch_helper_swipe_escape_velocity; // static int
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v0, v1);
        v1 = result;
        v2.mSwipeEscapeVelocity = v1; // float
        v1 = androidx.recyclerview.R$dimen.item_touch_helper_swipe_escape_max_velocity; // static int
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v0, v1);
        v1 = result;
        v2.mMaxSwipeVelocity = v1; // float
        androidx.recyclerview.widget.ItemTouchHelper.setupCallbacks(v2);
        return;
    }

     void method_29684() {
        v12 = this;
        v13 = v20;
        v14 = v21;
        v15 = v22;
        v0 = v12.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        if (v0 != null) goto L_0138;
        v0 = 2;
        if (v13 != v0) goto L_0138;
        v1 = v12.mActionState; // int
        if (v1 == v0) goto L_0138;
        v0 = v12.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        // virtual: androidx.recyclerview.widget.ItemTouchHelper$Callback.isItemViewSwipeEnabled -> boolean
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.isItemViewSwipeEnabled(v0);
        v0 = result;
        if (v0 != null) goto L_003a;
        goto L_0138;
        v0 = v12.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getScrollState -> int
        result = androidx.recyclerview.widget.RecyclerView.getScrollState(v0);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_004e;
        return;
        // direct: androidx.recyclerview.widget.ItemTouchHelper.findSwipedView -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.ItemTouchHelper.findSwipedView(v12, v14);
        v0 = result;
        if (v0 != null) goto L_005c;
        return;
        v2 = v12.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        v3 = v12.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.ItemTouchHelper$Callback.getAbsoluteMovementFlags -> int
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.getAbsoluteMovementFlags(v2, v3, v0);
        v2 = result;
        v3 = 65280;
        v3 &= v2;
        v3 = v3 >> 8;
        if (v3 != null) goto L_007e;
        return;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v14, v15);
        v4 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v14, v15);
        v5 = result;
        v6 = v12.mInitialTouchX; // float
        v6 = v4 - v6;
        v7 = v12.mInitialTouchY; // float
        v7 = v5 - v7;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v6);
        v8 = result;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v7);
        v9 = result;
        v10 = v12.mSlop; // int
        v11 = (float) v10;
        v11 = cmpg-float(v8, v11);
        if (v11 >= 0) goto L_00c8;
        v10 = (float) v10;
        v10 = cmpg-float(v9, v10);
        if (v10 >= 0) goto L_00c8;
        return;
        v10 = 0;
        v11 = cmpl-float(v8, v9);
        if (v11 <= 0) goto L_00f6;
        v11 = cmpg-float(v6, v10);
        if (v11 >= 0) goto L_00e4;
        v11 = v3 & 4;
        if (v11 != null) goto L_00e4;
        return;
        v11 = cmpl-float(v6, v10);
        if (v11 <= 0) goto L_011a;
        v11 = v3 & 8;
        if (v11 != null) goto L_011a;
        return;
        v11 = cmpg-float(v7, v10);
        if (v11 >= 0) goto L_0108;
        v11 = v3 & 1;
        if (v11 != null) goto L_0108;
        return;
        v11 = cmpl-float(v7, v10);
        if (v11 <= 0) goto L_011a;
        v11 = v3 & 2;
        if (v11 != null) goto L_011a;
        return;
        v12.mDy = v10; // float
        v12.mDx = v10; // float
        v10 = 0;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v14, v10);
        v10 = result;
        v12.mActivePointerId = v10; // int
        androidx.recyclerview.widget.ItemTouchHelper.select(v12, v0, v1);
        return;
        return;
    }

     void method_29687() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        v0 = v4.mRecoverAnimations; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v0 = result;
        v1 = v0 + -1;
        if (v1 < 0) goto L_0062;
        v2 = v4.mRecoverAnimations; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v1);
        v2 = result;
        v2 = (androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) v0;
        v3 = v2.mViewHolder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        if (v3 != v5) goto L_005c;
        v3 = v2.mOverridden; // boolean
        v3 |= v6;
        v2.mOverridden = v3; // boolean
        v3 = v2.mEnded; // boolean
        if (v3 != null) goto L_0050;
        androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation.cancel(v2);
        v3 = v4.mRecoverAnimations; // java.util.List
        // interface: java.util.List.remove -> java.lang.Object
        result = java.util.List.remove(v3, v1);
        return;
        v1 = v1 + -1;
        goto L_001c;
        return;
    }

     void method_29688() {
        v5 = this;
        v6 = v11;
        v0 = v5.mRecoverAnimations; // java.util.List
        // interface: java.util.List.isEmpty -> boolean
        result = java.util.List.isEmpty(v0);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_001c;
        return v1;
        // virtual: androidx.recyclerview.widget.ItemTouchHelper.findChildView -> android.view.View
        result = androidx.recyclerview.widget.ItemTouchHelper.findChildView(v5, v6);
        v0 = result;
        v2 = v5.mRecoverAnimations; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v2);
        v2 = result;
        v2 = v2 + -1;
        if (v2 < 0) goto L_005c;
        v3 = v5.mRecoverAnimations; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v3, v2);
        v3 = result;
        v3 = (androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) v0;
        v4 = v3.mViewHolder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v4 = v4.itemView; // android.view.View
        if (v4 != v0) goto L_0056;
        return v3;
        v2 = v2 + -1;
        goto L_0034;
        return v1;
    }

     void method_29689() {
        v7 = this;
        v8 = v13;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v8);
        v0 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v8);
        v1 = result;
        v2 = v7.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        if (v2 == null) goto L_0046;
        v2 = v2.itemView; // android.view.View
        v3 = v7.mSelectedStartX; // float
        v4 = v7.mDx; // float
        v3 += v4;
        v4 = v7.mSelectedStartY; // float
        v5 = v7.mDy; // float
        v4 += v5;
        // static: androidx.recyclerview.widget.ItemTouchHelper.hitTest -> boolean
        result = androidx.recyclerview.widget.ItemTouchHelper.hitTest(v2, v0, v1, v3, v4);
        v3 = result;
        if (v3 == null) goto L_0046;
        return v2;
        v2 = v7.mRecoverAnimations; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v2);
        v2 = result;
        v2 = v2 + -1;
        if (v2 < 0) goto L_008e;
        v3 = v7.mRecoverAnimations; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v3, v2);
        v3 = result;
        v3 = (androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) v0;
        v4 = v3.mViewHolder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v4 = v4.itemView; // android.view.View
        v5 = v3.mX; // float
        v6 = v3.mY; // float
        // static: androidx.recyclerview.widget.ItemTouchHelper.hitTest -> boolean
        result = androidx.recyclerview.widget.ItemTouchHelper.hitTest(v4, v0, v1, v5, v6);
        v5 = result;
        if (v5 == null) goto L_0088;
        return v4;
        v2 = v2 + -1;
        goto L_0056;
        v2 = v7.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.findChildViewUnder -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView.findChildViewUnder(v2, v0, v1);
        v2 = result;
        return v2;
    }

    public void method_29692() {
        v0 = this;
        v1 = v9;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        android.graphics.Rect.setEmpty(v1);
        return;
    }

     void method_29694() {
        v3 = this;
        v0 = v3.mRecoverAnimations; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0038;
        v2 = v3.mRecoverAnimations; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v1);
        v2 = result;
        v2 = (androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) v0;
        v2 = v2.mEnded; // boolean
        if (v2 != null) goto L_0032;
        v2 = 1;
        return v2;
        v1 = v1 + 1;
        goto L_0012;
        v1 = 0;
        return v1;
    }

     void method_29696() {
        v17 = this;
        v18 = v23;
        v0 = v17;
        v9 = v18;
        v1 = v0.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.isLayoutRequested -> boolean
        result = androidx.recyclerview.widget.RecyclerView.isLayoutRequested(v1);
        v1 = result;
        if (v1 == null) goto L_0022;
        return;
        v1 = v0.mActionState; // int
        v2 = 2;
        if (v1 == v2) goto L_002e;
        return;
        v1 = v0.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        // virtual: androidx.recyclerview.widget.ItemTouchHelper$Callback.getMoveThreshold -> float
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.getMoveThreshold(v1, v9);
        v10 = result;
        v1 = v0.mSelectedStartX; // float
        v2 = v0.mDx; // float
        v1 += v2;
        v11 = (int) v1;
        v1 = v0.mSelectedStartY; // float
        v2 = v0.mDy; // float
        v1 += v2;
        v12 = (int) v1;
        v1 = v9.itemView; // android.view.View
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v1);
        v1 = result;
        v1 = v12 - v1;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v1);
        v1 = result;
        v1 = (float) v1;
        v2 = v9.itemView; // android.view.View
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v2);
        v2 = result;
        v2 = (float) v2;
        v2 = v2 * v10;
        v1 = cmpg-float(v1, v2);
        if (v1 >= 0) goto L_00bc;
        v1 = v9.itemView; // android.view.View
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v1);
        v1 = result;
        v1 = v11 - v1;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v1);
        v1 = result;
        v1 = (float) v1;
        v2 = v9.itemView; // android.view.View
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v2);
        v2 = result;
        v2 = (float) v2;
        v2 = v2 * v10;
        v1 = cmpg-float(v1, v2);
        if (v1 >= 0) goto L_00bc;
        return;
        result = androidx.recyclerview.widget.ItemTouchHelper.findSwapTargets(v17, v18); // java.util.List
        v13 = result;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v13);
        v1 = result;
        if (v1 != null) goto L_00d2;
        return;
        v1 = v0.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        // virtual: androidx.recyclerview.widget.ItemTouchHelper$Callback.chooseDropTarget -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.chooseDropTarget(v1, v9, v13, v11, v12);
        v14 = result;
        if (v14 != null) goto L_00f8;
        v1 = v0.mSwapTargets; // java.util.List
        java.util.List.clear(v1);
        v1 = v0.mDistances; // java.util.List
        java.util.List.clear(v1);
        return;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.getAdapterPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.getAdapterPosition(v14);
        v15 = result;
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.getAdapterPosition(v18); // int
        v16 = result;
        v1 = v0.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        v2 = v0.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.ItemTouchHelper$Callback.onMove -> boolean
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.onMove(v1, v2, v9, v14);
        v1 = result;
        if (v1 == null) goto L_013a;
        v1 = v0.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        v2 = v0.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        v3 = v18;
        v4 = v16;
        v5 = v14;
        v6 = v15;
        v7 = v11;
        v8 = v12;
        androidx.recyclerview.widget.ItemTouchHelper$Callback.onMoved(v1, v2, v3, v4, v5, v6, v7, v8);
        return;
    }

     void method_29697() {
        v1 = this;
        v0 = v1.mVelocityTracker; // android.view.VelocityTracker
        if (v0 == null) goto L_0012;
        android.view.VelocityTracker.recycle(v0);
        // static: android.view.VelocityTracker.obtain -> android.view.VelocityTracker
        result = android.view.VelocityTracker.obtain();
        v0 = result;
        v1.mVelocityTracker = v0; // android.view.VelocityTracker
        return;
    }

    public void method_29698() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_29699() {
        v3 = this;
        v4 = v9;
        androidx.recyclerview.widget.ItemTouchHelper.removeChildDrawingOrderCallbackIfNecessary(v3, v4);
        v0 = v3.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getChildViewHolder -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolder(v0, v4);
        v0 = result;
        if (v0 != null) goto L_0020;
        return;
        v1 = v3.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v2 = 0;
        if (v1 == null) goto L_0038;
        if (v0 != v1) goto L_0038;
        v1 = 0;
        androidx.recyclerview.widget.ItemTouchHelper.select(v3, v1, v2);
        goto L_0060;
        androidx.recyclerview.widget.ItemTouchHelper.endRecoverAnimation(v3, v0, v2);
        v1 = v3.mPendingCleanup; // java.util.List
        v2 = v0.itemView; // android.view.View
        // interface: java.util.List.remove -> boolean
        result = java.util.List.remove(v1, v2);
        v1 = result;
        if (v1 == null) goto L_0060;
        v1 = v3.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        v2 = v3.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        androidx.recyclerview.widget.ItemTouchHelper$Callback.clearView(v1, v2, v0);
        return;
    }

    public void method_29700() {
        v10 = this;
        v11 = v18;
        v12 = v19;
        v13 = v20;
        v0 = -1;
        v10.mOverdrawChildPosition = v0; // int
        v0 = 0;
        v1 = 0;
        v2 = v10.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        if (v2 == null) goto L_003c;
        v2 = v10.mTmpPosition; // float[]
        androidx.recyclerview.widget.ItemTouchHelper.getSelectedDxDy(v10, v2);
        v2 = v10.mTmpPosition; // float[]
        v3 = 0;
        v0 = v0[v2];
        v3 = 1;
        v1 = v0[v2];
        v2 = v10.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        v5 = v10.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v6 = v10.mRecoverAnimations; // java.util.List
        v7 = v10.mActionState; // int
        v3 = v11;
        v4 = v12;
        v8 = v0;
        v9 = v1;
        androidx.recyclerview.widget.ItemTouchHelper$Callback.onDraw(v2, v3, v4, v5, v6, v7, v8, v9);
        return;
    }

    public void method_29701() {
        v10 = this;
        v11 = v18;
        v12 = v19;
        v13 = v20;
        v0 = 0;
        v1 = 0;
        v2 = v10.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        if (v2 == null) goto L_0036;
        v2 = v10.mTmpPosition; // float[]
        androidx.recyclerview.widget.ItemTouchHelper.getSelectedDxDy(v10, v2);
        v2 = v10.mTmpPosition; // float[]
        v3 = 0;
        v0 = v0[v2];
        v3 = 1;
        v1 = v0[v2];
        v2 = v10.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        v5 = v10.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v6 = v10.mRecoverAnimations; // java.util.List
        v7 = v10.mActionState; // int
        v3 = v11;
        v4 = v12;
        v8 = v0;
        v9 = v1;
        androidx.recyclerview.widget.ItemTouchHelper$Callback.onDrawOver(v2, v3, v4, v5, v6, v7, v8, v9);
        return;
    }

     void method_29702() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        v1 = new androidx.recyclerview.widget.ItemTouchHelper$4();
        v1 = /* new androidx.recyclerview.widget.ItemTouchHelper$4(v2, v3, v4); */ androidx.recyclerview.widget.ItemTouchHelper$4.<init>(v1, v2, v3, v4);
        // virtual: androidx.recyclerview.widget.RecyclerView.post -> boolean
        result = androidx.recyclerview.widget.RecyclerView.post(v0, v1);
        return;
    }

     void method_29704() {
        v2 = this;
        v3 = v8;
        v0 = v2.mOverdrawChild; // android.view.View
        if (v3 != v0) goto L_0028;
        v0 = 0;
        v2.mOverdrawChild = v0; // android.view.View
        v1 = v2.mChildDrawingOrderCallback; // androidx.recyclerview.widget.RecyclerView$ChildDrawingOrderCallback
        if (v1 == null) goto L_0028;
        v1 = v2.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        androidx.recyclerview.widget.RecyclerView.setChildDrawingOrderCallback(v1, v0);
        return;
    }

     void method_29705() {
        v23 = this;
        v0 = v23;
        v1 = v0.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v2 = 0;
        v3 = 9223372036854775808L;
        if (v1 != null) goto L_001c;
        v0.mDragScrollStartTimeInMs = v3; // long
        return v2;
        // static: java.lang.System.currentTimeMillis -> long
        result = java.lang.System.currentTimeMillis();
        v5 = result;
        v7 = v0.mDragScrollStartTimeInMs; // long
        v1 = cmp-long(v7, v3);
        if (v1 != null) goto L_0036;
        v7 = 0L;
        goto L_003a;
        v7 = v5 - v7;
        v14 = v7;
        v1 = v0.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getLayoutManager -> androidx.recyclerview.widget.RecyclerView$LayoutManager
        result = androidx.recyclerview.widget.RecyclerView.getLayoutManager(v1);
        v1 = result;
        v7 = v0.mTmpRect; // android.graphics.Rect
        if (v7 != null) goto L_005e;
        v7 = new android.graphics.Rect();
        v7 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v7);
        v0.mTmpRect = v7; // android.graphics.Rect
        v7 = 0;
        v8 = 0;
        v9 = v0.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v9 = v9.itemView; // android.view.View
        v10 = v0.mTmpRect; // android.graphics.Rect
        androidx.recyclerview.widget.RecyclerView$LayoutManager.calculateItemDecorationsForChild(v1, v9, v10);
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally(v1);
        v9 = result;
        v10 = 0;
        if (v9 == null) goto L_0102;
        v9 = v0.mSelectedStartX; // float
        v11 = v0.mDx; // float
        v9 += v11;
        v9 = (int) v9;
        v11 = v0.mTmpRect; // android.graphics.Rect
        v11 = v11.left; // int
        v11 = v9 - v11;
        v12 = v0.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingLeft -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingLeft(v12);
        v12 = result;
        v11 -= v12;
        v12 = v0.mDx; // float
        v13 = cmpg-float(v12, v10);
        if (v13 >= 0) goto L_00bc;
        if (v11 >= 0) goto L_00bc;
        v7 = v11;
        goto L_0102;
        v12 = cmpl-float(v12, v10);
        if (v12 <= 0) goto L_0102;
        v12 = v0.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v12 = v12.itemView; // android.view.View
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v12);
        v12 = result;
        v12 += v9;
        v13 = v0.mTmpRect; // android.graphics.Rect
        v13 = v13.right; // int
        v12 += v13;
        v13 = v0.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getWidth(v13);
        v13 = result;
        v2 = v0.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingRight -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingRight(v2);
        v2 = result;
        v13 -= v2;
        v12 -= v13;
        if (v12 <= 0) goto L_0102;
        v7 = v12;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically(v1);
        v2 = result;
        if (v2 == null) goto L_018e;
        v2 = v0.mSelectedStartY; // float
        v9 = v0.mDy; // float
        v2 += v9;
        v2 = (int) v2;
        v9 = v0.mTmpRect; // android.graphics.Rect
        v9 = v9.top; // int
        v9 = v2 - v9;
        v11 = v0.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingTop -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingTop(v11);
        v11 = result;
        v9 -= v11;
        v11 = v0.mDy; // float
        v12 = cmpg-float(v11, v10);
        if (v12 >= 0) goto L_0148;
        if (v9 >= 0) goto L_0148;
        v8 = v9;
        goto L_018e;
        v10 = cmpl-float(v11, v10);
        if (v10 <= 0) goto L_018e;
        v10 = v0.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v10 = v10.itemView; // android.view.View
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v10);
        v10 = result;
        v10 += v2;
        v11 = v0.mTmpRect; // android.graphics.Rect
        v11 = v11.bottom; // int
        v10 += v11;
        v11 = v0.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getHeight(v11);
        v11 = result;
        v12 = v0.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingBottom -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingBottom(v12);
        v12 = result;
        v11 -= v12;
        v10 -= v11;
        if (v10 <= 0) goto L_018e;
        v8 = v10;
        if (v7 == null) goto L_01c0;
        v9 = v0.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        v10 = v0.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        v2 = v0.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v2 = v2.itemView; // android.view.View
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v2);
        v11 = result;
        v2 = v0.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getWidth(v2);
        v13 = result;
        v12 = v7;
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.interpolateOutOfBoundsScroll(v9, v10, v11, v12, v13, v14, v15); // int
        v7 = result;
        if (v8 == null) goto L_0200;
        v2 = v0.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        v9 = v0.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        v10 = v0.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v10 = v10.itemView; // android.view.View
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v10);
        v18 = result;
        v10 = v0.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getHeight(v10);
        v20 = result;
        v16 = v2;
        v17 = v9;
        v19 = v8;
        v5 = v1;
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.interpolateOutOfBoundsScroll(v16, v17, v18, v19, v20, v21, v22); // int
        v8 = result;
        if (v7 != null) goto L_0212;
        if (v8 == null) goto L_020a;
        goto L_0212;
        v0.mDragScrollStartTimeInMs = v3; // long
        v2 = 0;
        return v2;
        v9 = v0.mDragScrollStartTimeInMs; // long
        v2 = cmp-long(v9, v3);
        if (v2 != null) goto L_0222;
        v0.mDragScrollStartTimeInMs = v5; // long
        v2 = v0.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        androidx.recyclerview.widget.RecyclerView.scrollBy(v2, v7, v8);
        v2 = 1;
        return v2;
    }

     void method_29706() {
        v26 = this;
        v27 = v33;
        v28 = v34;
        v11 = v26;
        v12 = v27;
        v13 = v28;
        v0 = v11.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        if (v12 != v0) goto L_002a;
        v0 = v11.mActionState; // int
        if (v13 != v0) goto L_002a;
        return;
        v0 = 9223372036854775808L;
        v11.mDragScrollStartTimeInMs = v0; // long
        v14 = v11.mActionState; // int
        v15 = 1;
        androidx.recyclerview.widget.ItemTouchHelper.endRecoverAnimation(v11, v12, v15);
        v11.mActionState = v13; // int
        v10 = 2;
        if (v13 != v10) goto L_006e;
        if (v12 == null) goto L_005c;
        v0 = v12.itemView; // android.view.View
        v11.mOverdrawChild = v0; // android.view.View
        androidx.recyclerview.widget.ItemTouchHelper.addChildDrawingOrderCallback(v26);
        goto L_006e;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Must pass a ViewHolder when dragging";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = v13 * 8;
        v0 = v0 + 8;
        v0 = v15 << v0;
        v16 = v0 + -1;
        v17 = 0;
        v0 = v11.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v9 = 0;
        if (v0 == null) goto L_01f6;
        v8 = v11.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v0 = v8.itemView; // android.view.View
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v0 = result;
        if (v0 == null) goto L_01c8;
        if (v14 != v10) goto L_00a8;
        v0 = 0;
        goto L_00b0;
        // direct: androidx.recyclerview.widget.ItemTouchHelper.swipeIfNecessary -> int
        result = androidx.recyclerview.widget.ItemTouchHelper.swipeIfNecessary(v11, v8);
        v0 = result;
        v18 = v0;
        androidx.recyclerview.widget.ItemTouchHelper.releaseVelocityTracker(v26);
        switch (v18) { /* packed/sparse-switch */ }
        v1 = 0;
        v0 = 0;
        v19 = v0;
        v20 = v1;
        goto L_0120;
        v0 = 0;
        v1 = v11.mDx; // float
        // static: java.lang.Math.signum -> float
        result = java.lang.Math.signum(v1);
        v1 = result;
        v2 = v11.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getWidth(v2);
        v2 = result;
        v2 = (float) v2;
        v1 = v1 * v2;
        v19 = v0;
        v20 = v1;
        goto L_0120;
        v1 = 0;
        v0 = v11.mDy; // float
        // static: java.lang.Math.signum -> float
        result = java.lang.Math.signum(v0);
        v0 = result;
        v2 = v11.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getHeight(v2);
        v2 = result;
        v2 = (float) v2;
        v0 = v0 * v2;
        v19 = v0;
        v20 = v1;
        if (v14 != v10) goto L_012c;
        v0 = 8;
        v7 = v0;
        goto L_013a;
        if (v18 <= 0) goto L_0136;
        v0 = 2;
        v7 = v0;
        goto L_013a;
        v0 = 4;
        v7 = v0;
        v0 = v11.mTmpPosition; // float[]
        androidx.recyclerview.widget.ItemTouchHelper.getSelectedDxDy(v11, v0);
        v0 = v11.mTmpPosition; // float[]
        v5 = v1[v0];
        v6 = v1[v0];
        v23 = new androidx.recyclerview.widget.ItemTouchHelper$3();
        v0 = v23;
        v1 = v26;
        v2 = v8;
        v3 = v7;
        v4 = v14;
        v5 = v21;
        v6 = v22;
        v15 = v7;
        v7 = v20;
        v24 = v8;
        v8 = v19;
        v25 = v14;
        v14 = 0;
        v9 = v18;
        v14 = 2;
        v10 = v24;
        androidx.recyclerview.widget.ItemTouchHelper$3.<init>(v0, v1, v2, v3, v4, v5, v6, v7, v8, v9, v10);
        v1 = v11.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        v2 = v11.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        v3 = v20 - v21;
        v4 = v19 - v22;
        // virtual: androidx.recyclerview.widget.ItemTouchHelper$Callback.getAnimationDuration -> long
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.getAnimationDuration(v1, v2, v15, v3, v4);
        v1 = result;
        androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation.setDuration(v0, v1, v2);
        v3 = v11.mRecoverAnimations; // java.util.List
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v3, v0);
        androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation.start(v0);
        v0 = 1;
        v17 = v0;
        v0 = v24;
        goto L_01ee;
        v24 = v8;
        v25 = v14;
        v14 = 2;
        v0 = v24;
        v1 = v0.itemView; // android.view.View
        androidx.recyclerview.widget.ItemTouchHelper.removeChildDrawingOrderCallbackIfNecessary(v11, v1);
        v1 = v11.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        v2 = v11.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        androidx.recyclerview.widget.ItemTouchHelper$Callback.clearView(v1, v2, v0);
        v1 = 0;
        v11.mSelected = v1; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        goto L_01fc;
        v25 = v14;
        v14 = 2;
        if (v12 == null) goto L_0260;
        v0 = v11.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        v1 = v11.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.ItemTouchHelper$Callback.getAbsoluteMovementFlags -> int
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.getAbsoluteMovementFlags(v0, v1, v12);
        v0 = result;
        v0 = v0 & v16;
        v1 = v11.mActionState; // int
        v1 = v1 * 8;
        v0 >>= v1;
        v11.mSelectedFlags = v0; // int
        v0 = v12.itemView; // android.view.View
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v0);
        v0 = result;
        v0 = (float) v0;
        v11.mSelectedStartX = v0; // float
        v0 = v12.itemView; // android.view.View
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v0);
        v0 = result;
        v0 = (float) v0;
        v11.mSelectedStartY = v0; // float
        v11.mSelected = v12; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        if (v13 != v14) goto L_025c;
        v0 = v12.itemView; // android.view.View
        v1 = 0;
        // virtual: android.view.View.performHapticFeedback -> boolean
        result = android.view.View.performHapticFeedback(v0, v1);
        goto L_0262;
        v1 = 0;
        goto L_0262;
        v1 = 0;
        v0 = v11.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getParent -> android.view.ViewParent
        result = androidx.recyclerview.widget.RecyclerView.getParent(v0);
        v0 = result;
        if (v0 == null) goto L_0286;
        v2 = v11.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        if (v2 == null) goto L_027e;
        v15 = 1;
        goto L_0280;
        v15 = 0;
        android.view.ViewParent.requestDisallowInterceptTouchEvent(v0, v15);
        if (v17 != null) goto L_029c;
        v1 = v11.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.getLayoutManager -> androidx.recyclerview.widget.RecyclerView$LayoutManager
        result = androidx.recyclerview.widget.RecyclerView.getLayoutManager(v1);
        v1 = result;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.requestSimpleAnimationsInNextLayout(v1);
        v1 = v11.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        v2 = v11.mSelected; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v3 = v11.mActionState; // int
        androidx.recyclerview.widget.ItemTouchHelper$Callback.onSelectedChanged(v1, v2, v3);
        v1 = v11.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        androidx.recyclerview.widget.RecyclerView.invalidate(v1);
        return;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        return v0;
        v0 = (v0 instanceof byte) ? 1 : 0;
        v0 = (byte) v0;
        v0 = (byte) v0;
        v0 = result;
        v0 = result;
        v0 = result;
        v0 = result;
    }

    public void method_29708() {
        v3 = this;
        v4 = v9;
        v0 = v3.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        v1 = v3.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.ItemTouchHelper$Callback.hasDragFlag -> boolean
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.hasDragFlag(v0, v1, v4);
        v0 = result;
        v1 = "ItemTouchHelper";
        if (v0 != null) goto L_0030;
        v0 = "Start drag has been called but dragging is not enabled";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0);
        return;
        v0 = v4.itemView; // android.view.View
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v0 = result;
        v2 = v3.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        if (v0 == v2) goto L_0052;
        v0 = "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0);
        return;
        androidx.recyclerview.widget.ItemTouchHelper.obtainVelocityTracker(v3);
        v0 = 0;
        v3.mDy = v0; // float
        v3.mDx = v0; // float
        v0 = 2;
        androidx.recyclerview.widget.ItemTouchHelper.select(v3, v4, v0);
        return;
    }

    public void method_29710() {
        v3 = this;
        v4 = v9;
        v0 = v3.mCallback; // androidx.recyclerview.widget.ItemTouchHelper$Callback
        v1 = v3.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.ItemTouchHelper$Callback.hasSwipeFlag -> boolean
        result = androidx.recyclerview.widget.ItemTouchHelper$Callback.hasSwipeFlag(v0, v1, v4);
        v0 = result;
        v1 = "ItemTouchHelper";
        if (v0 != null) goto L_0030;
        v0 = "Start swipe has been called but swiping is not enabled";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0);
        return;
        v0 = v4.itemView; // android.view.View
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v0 = result;
        v2 = v3.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        if (v0 == v2) goto L_0052;
        v0 = "Start swipe has been called with a view holder which is not a child of the RecyclerView controlled by this ItemTouchHelper.";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0);
        return;
        androidx.recyclerview.widget.ItemTouchHelper.obtainVelocityTracker(v3);
        v0 = 0;
        v3.mDy = v0; // float
        v3.mDx = v0; // float
        v0 = 1;
        androidx.recyclerview.widget.ItemTouchHelper.select(v3, v4, v0);
        return;
    }

     void method_29713() {
        v5 = this;
        v6 = v13;
        v7 = v14;
        v8 = v15;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v6, v8);
        v0 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v6, v8);
        v1 = result;
        v2 = v5.mInitialTouchX; // float
        v2 = v0 - v2;
        v5.mDx = v2; // float
        v3 = v5.mInitialTouchY; // float
        v3 = v1 - v3;
        v5.mDy = v3; // float
        v3 = v7 & 4;
        v4 = 0;
        if (v3 != null) goto L_004e;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v4, v2);
        v2 = result;
        v5.mDx = v2; // float
        v2 = v7 & 8;
        if (v2 != null) goto L_0066;
        v2 = v5.mDx; // float
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v4, v2);
        v2 = result;
        v5.mDx = v2; // float
        v2 = v7 & 1;
        if (v2 != null) goto L_007e;
        v2 = v5.mDy; // float
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v4, v2);
        v2 = result;
        v5.mDy = v2; // float
        v2 = v7 & 2;
        if (v2 != null) goto L_0096;
        v2 = v5.mDy; // float
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v4, v2);
        v2 = result;
        v5.mDy = v2; // float
        return;
    }

}
