package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/RecyclerView;
public class RecyclerView extends android.view.ViewGroup implements androidx.core.view.ScrollingView, androidx.core.view.NestedScrollingChild2 {

    // --- Static Fields ---
    static final boolean ALLOW_SIZE_IN_UNSPECIFIED_SPEC;
    static final boolean ALLOW_THREAD_GAP_WORK;
    private static final int[] CLIP_TO_PADDING_ATTR;
    static final boolean DEBUG;
    static final int DEFAULT_ORIENTATION;
    static final boolean DISPATCH_TEMP_DETACH;
    private static final boolean FORCE_ABS_FOCUS_SEARCH_DIRECTION;
    static final boolean FORCE_INVALIDATE_DISPLAY_LIST;
    static final long FOREVER_NS;
    public static final int HORIZONTAL;
    private static final boolean IGNORE_DETACHED_FOCUSED_CHILD;
    private static final int INVALID_POINTER;
    public static final int INVALID_TYPE;
    private static final java.lang.Class[] LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE;
    static final int MAX_SCROLL_DURATION;
    private static final int[] NESTED_SCROLLING_ATTRS;
    public static final long NO_ID;
    public static final int NO_POSITION;
    static final boolean POST_UPDATES_ON_ANIMATION;
    public static final int SCROLL_STATE_DRAGGING;
    public static final int SCROLL_STATE_IDLE;
    public static final int SCROLL_STATE_SETTLING;
    static java.lang.String TAG;
    public static final int TOUCH_SLOP_DEFAULT;
    public static final int TOUCH_SLOP_PAGING;
    static java.lang.String TRACE_BIND_VIEW_TAG;
    static java.lang.String TRACE_CREATE_VIEW_TAG;
    private static java.lang.String TRACE_HANDLE_ADAPTER_UPDATES_TAG;
    static java.lang.String TRACE_NESTED_PREFETCH_TAG;
    private static java.lang.String TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG;
    private static java.lang.String TRACE_ON_LAYOUT_TAG;
    static java.lang.String TRACE_PREFETCH_TAG;
    static java.lang.String TRACE_SCROLL_TAG;
    static final boolean VERBOSE_TRACING;
    public static final int VERTICAL;
    static final android.view.animation.Interpolator sQuinticInterpolator;

    // --- Instance Fields ---
     androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate mAccessibilityDelegate;
    private final android.view.accessibility.AccessibilityManager mAccessibilityManager;
    private androidx.recyclerview.widget.RecyclerView$OnItemTouchListener mActiveOnItemTouchListener;
     androidx.recyclerview.widget.RecyclerView$Adapter mAdapter;
     androidx.recyclerview.widget.AdapterHelper mAdapterHelper;
     boolean mAdapterUpdateDuringMeasure;
    private android.widget.EdgeEffect mBottomGlow;
    private androidx.recyclerview.widget.RecyclerView$ChildDrawingOrderCallback mChildDrawingOrderCallback;
     androidx.recyclerview.widget.ChildHelper mChildHelper;
     boolean mClipToPadding;
     boolean mDataSetHasChangedAfterLayout;
     boolean mDispatchItemsChangedEvent;
    private int mDispatchScrollCounter;
    private int mEatenAccessibilityChangeFlags;
    private androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory mEdgeEffectFactory;
     boolean mEnableFastScroller;
     boolean mFirstLayoutComplete;
     androidx.recyclerview.widget.GapWorker mGapWorker;
     boolean mHasFixedSize;
    private boolean mIgnoreMotionEventTillDown;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private int mInterceptRequestLayoutDepth;
     boolean mIsAttached;
     androidx.recyclerview.widget.RecyclerView$ItemAnimator mItemAnimator;
    private androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemAnimatorListener mItemAnimatorListener;
    private java.lang.Runnable mItemAnimatorRunner;
    final java.util.ArrayList mItemDecorations;
     boolean mItemsAddedOrRemoved;
     boolean mItemsChanged;
    private int mLastTouchX;
    private int mLastTouchY;
     androidx.recyclerview.widget.RecyclerView$LayoutManager mLayout;
     boolean mLayoutFrozen;
    private int mLayoutOrScrollCounter;
     boolean mLayoutWasDefered;
    private android.widget.EdgeEffect mLeftGlow;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private final int[] mMinMaxLayoutPositions;
    private final int[] mNestedOffsets;
    private final androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver mObserver;
    private java.util.List mOnChildAttachStateListeners;
    private androidx.recyclerview.widget.RecyclerView$OnFlingListener mOnFlingListener;
    private final java.util.ArrayList mOnItemTouchListeners;
    final java.util.List mPendingAccessibilityImportanceChange;
    private androidx.recyclerview.widget.RecyclerView$SavedState mPendingSavedState;
     boolean mPostedAnimatorRunner;
     androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl mPrefetchRegistry;
    private boolean mPreserveFocusAfterLayout;
    final androidx.recyclerview.widget.RecyclerView$Recycler mRecycler;
     androidx.recyclerview.widget.RecyclerView$RecyclerListener mRecyclerListener;
    private android.widget.EdgeEffect mRightGlow;
    private float mScaledHorizontalScrollFactor;
    private float mScaledVerticalScrollFactor;
    final int[] mScrollConsumed;
    private androidx.recyclerview.widget.RecyclerView$OnScrollListener mScrollListener;
    private java.util.List mScrollListeners;
    private final int[] mScrollOffset;
    private int mScrollPointerId;
    private int mScrollState;
    final int[] mScrollStepConsumed;
    private androidx.core.view.NestedScrollingChildHelper mScrollingChildHelper;
    final androidx.recyclerview.widget.RecyclerView$State mState;
    final android.graphics.Rect mTempRect;
    private final android.graphics.Rect mTempRect2;
    final android.graphics.RectF mTempRectF;
    private android.widget.EdgeEffect mTopGlow;
    private int mTouchSlop;
    final java.lang.Runnable mUpdateChildViewsRunnable;
    private android.view.VelocityTracker mVelocityTracker;
    final androidx.recyclerview.widget.RecyclerView$ViewFlinger mViewFlinger;
    private final androidx.recyclerview.widget.ViewInfoStore$ProcessCallback mViewInfoProcessCallback;
    final androidx.recyclerview.widget.ViewInfoStore mViewInfoStore;

    static {
        v0 = "RecyclerView";
        androidx.recyclerview.widget.RecyclerView.TAG = v0; // static java.lang.String
        v0 = "RV OnBindView";
        androidx.recyclerview.widget.RecyclerView.TRACE_BIND_VIEW_TAG = v0; // static java.lang.String
        v0 = "RV CreateView";
        androidx.recyclerview.widget.RecyclerView.TRACE_CREATE_VIEW_TAG = v0; // static java.lang.String
        v0 = "RV PartialInvalidate";
        androidx.recyclerview.widget.RecyclerView.TRACE_HANDLE_ADAPTER_UPDATES_TAG = v0; // static java.lang.String
        v0 = "RV Nested Prefetch";
        androidx.recyclerview.widget.RecyclerView.TRACE_NESTED_PREFETCH_TAG = v0; // static java.lang.String
        v0 = "RV FullInvalidate";
        androidx.recyclerview.widget.RecyclerView.TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG = v0; // static java.lang.String
        v0 = "RV OnLayout";
        androidx.recyclerview.widget.RecyclerView.TRACE_ON_LAYOUT_TAG = v0; // static java.lang.String
        v0 = "RV Prefetch";
        androidx.recyclerview.widget.RecyclerView.TRACE_PREFETCH_TAG = v0; // static java.lang.String
        v0 = "RV Scroll";
        androidx.recyclerview.widget.RecyclerView.TRACE_SCROLL_TAG = v0; // static java.lang.String
        v0 = 1;
        v1 = new int[v0];
        v2 = 16843830;
        v3 = 0;
        v0[v1] = v2;
        androidx.recyclerview.widget.RecyclerView.NESTED_SCROLLING_ATTRS = v1; // static int[]
        v1 = new int[v0];
        v2 = 16842987;
        v0[v1] = v2;
        androidx.recyclerview.widget.RecyclerView.CLIP_TO_PADDING_ATTR = v1; // static int[]
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 18;
        if (v1 == v2) goto L_00ac;
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 19;
        if (v1 == v2) goto L_00ac;
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 20;
        if (v1 != v2) goto L_00a8;
        goto L_00ac;
        v1 = 0;
        goto L_00ae;
        v1 = 1;
        androidx.recyclerview.widget.RecyclerView.FORCE_INVALIDATE_DISPLAY_LIST = v1; // static boolean
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 23;
        if (v1 < v2) goto L_00c2;
        v1 = 1;
        goto L_00c4;
        v1 = 0;
        androidx.recyclerview.widget.RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC = v1; // static boolean
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 16;
        if (v1 < v2) goto L_00d8;
        v1 = 1;
        goto L_00da;
        v1 = 0;
        androidx.recyclerview.widget.RecyclerView.POST_UPDATES_ON_ANIMATION = v1; // static boolean
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 21;
        if (v1 < v2) goto L_00ee;
        v1 = 1;
        goto L_00f0;
        v1 = 0;
        androidx.recyclerview.widget.RecyclerView.ALLOW_THREAD_GAP_WORK = v1; // static boolean
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 15;
        if (v1 > v2) goto L_0104;
        v1 = 1;
        goto L_0106;
        v1 = 0;
        androidx.recyclerview.widget.RecyclerView.FORCE_ABS_FOCUS_SEARCH_DIRECTION = v1; // static boolean
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        if (v1 > v2) goto L_0116;
        v1 = 1;
        goto L_0118;
        v1 = 0;
        androidx.recyclerview.widget.RecyclerView.IGNORE_DETACHED_FOCUSED_CHILD = v1; // static boolean
        v1 = 4;
        v1 = new java.lang.Class[v1];
        v2 = android.content.Context.class;
        v0[v1] = v2;
        v2 = android.util.AttributeSet.class;
        v0[v1] = v2;
        v0 = 2;
        v2 = java.lang.Integer.TYPE; // static java.lang.Class
        v0[v1] = v2;
        v0 = 3;
        v2 = java.lang.Integer.TYPE; // static java.lang.Class
        v0[v1] = v2;
        androidx.recyclerview.widget.RecyclerView.LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = v1; // static java.lang.Class[]
        v0 = new androidx.recyclerview.widget.RecyclerView$3();
        v0 = /* new androidx.recyclerview.widget.RecyclerView$3(); */ androidx.recyclerview.widget.RecyclerView$3.<init>(v0);
        androidx.recyclerview.widget.RecyclerView.sQuinticInterpolator = v0; // static android.view.animation.Interpolator
        return;
    }

    public void RecyclerView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.recyclerview.widget.RecyclerView(v2, v0); */ androidx.recyclerview.widget.RecyclerView.<init>(v1, v2, v0);
        return;
    }

    public void RecyclerView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new androidx.recyclerview.widget.RecyclerView(v2, v3, v0); */ androidx.recyclerview.widget.RecyclerView.<init>(v1, v2, v3, v0);
        return;
    }

    public void RecyclerView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v18 = this;
        v19 = p0;
        v20 = p1;
        v21 = p2;
        v6 = v18;
        v7 = v19;
        v8 = v20;
        v9 = v21;
        android.view.ViewGroup.<init>(v18, v19, v20, v21);
        v0 = new androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver();
        v0 = /* new androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver(v6); */ androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver.<init>(v0, v6);
        v6.mObserver = v0; // androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver
        v0 = new androidx.recyclerview.widget.RecyclerView$Recycler();
        v0 = /* new androidx.recyclerview.widget.RecyclerView$Recycler(v6); */ androidx.recyclerview.widget.RecyclerView$Recycler.<init>(v0, v6);
        v6.mRecycler = v0; // androidx.recyclerview.widget.RecyclerView$Recycler
        v0 = new androidx.recyclerview.widget.ViewInfoStore();
        v0 = /* new androidx.recyclerview.widget.ViewInfoStore(); */ androidx.recyclerview.widget.ViewInfoStore.<init>(v0);
        v6.mViewInfoStore = v0; // androidx.recyclerview.widget.ViewInfoStore
        v0 = new androidx.recyclerview.widget.RecyclerView$1();
        v0 = /* new androidx.recyclerview.widget.RecyclerView$1(v6); */ androidx.recyclerview.widget.RecyclerView$1.<init>(v0, v6);
        v6.mUpdateChildViewsRunnable = v0; // java.lang.Runnable
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v6.mTempRect = v0; // android.graphics.Rect
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v6.mTempRect2 = v0; // android.graphics.Rect
        v0 = new android.graphics.RectF();
        v0 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v0);
        v6.mTempRectF = v0; // android.graphics.RectF
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v6.mItemDecorations = v0; // java.util.ArrayList
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v6.mOnItemTouchListeners = v0; // java.util.ArrayList
        v10 = 0;
        v6.mInterceptRequestLayoutDepth = v10; // int
        v6.mDataSetHasChangedAfterLayout = v10; // boolean
        v6.mDispatchItemsChangedEvent = v10; // boolean
        v6.mLayoutOrScrollCounter = v10; // int
        v6.mDispatchScrollCounter = v10; // int
        v0 = new androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory();
        v0 = /* new androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory(); */ androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory.<init>(v0);
        v6.mEdgeEffectFactory = v0; // androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory
        v0 = new androidx.recyclerview.widget.DefaultItemAnimator();
        v0 = /* new androidx.recyclerview.widget.DefaultItemAnimator(); */ androidx.recyclerview.widget.DefaultItemAnimator.<init>(v0);
        v6.mItemAnimator = v0; // androidx.recyclerview.widget.RecyclerView$ItemAnimator
        v6.mScrollState = v10; // int
        v0 = -1;
        v6.mScrollPointerId = v0; // int
        v1 = 1;
        v6.mScaledHorizontalScrollFactor = v1; // float
        v6.mScaledVerticalScrollFactor = v1; // float
        v11 = 1;
        v6.mPreserveFocusAfterLayout = v11; // boolean
        v1 = new androidx.recyclerview.widget.RecyclerView$ViewFlinger();
        v1 = /* new androidx.recyclerview.widget.RecyclerView$ViewFlinger(v6); */ androidx.recyclerview.widget.RecyclerView$ViewFlinger.<init>(v1, v6);
        v6.mViewFlinger = v1; // androidx.recyclerview.widget.RecyclerView$ViewFlinger
        v1 = androidx.recyclerview.widget.RecyclerView.ALLOW_THREAD_GAP_WORK; // static boolean
        if (v1 == null) goto L_0112;
        v1 = new androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl();
        v1 = /* new androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl(); */ androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl.<init>(v1);
        goto L_0114;
        v1 = 0;
        v6.mPrefetchRegistry = v1; // androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl
        v1 = new androidx.recyclerview.widget.RecyclerView$State();
        v1 = /* new androidx.recyclerview.widget.RecyclerView$State(); */ androidx.recyclerview.widget.RecyclerView$State.<init>(v1);
        v6.mState = v1; // androidx.recyclerview.widget.RecyclerView$State
        v6.mItemsAddedOrRemoved = v10; // boolean
        v6.mItemsChanged = v10; // boolean
        v1 = new androidx.recyclerview.widget.RecyclerView$ItemAnimatorRestoreListener();
        v1 = /* new androidx.recyclerview.widget.RecyclerView$ItemAnimatorRestoreListener(v6); */ androidx.recyclerview.widget.RecyclerView$ItemAnimatorRestoreListener.<init>(v1, v6);
        v6.mItemAnimatorListener = v1; // androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemAnimatorListener
        v6.mPostedAnimatorRunner = v10; // boolean
        v1 = 2;
        v2 = new int[v1];
        v6.mMinMaxLayoutPositions = v2; // int[]
        v2 = new int[v1];
        v6.mScrollOffset = v2; // int[]
        v2 = new int[v1];
        v6.mScrollConsumed = v2; // int[]
        v2 = new int[v1];
        v6.mNestedOffsets = v2; // int[]
        v2 = new int[v1];
        v6.mScrollStepConsumed = v2; // int[]
        v2 = new java.util.ArrayList();
        v2 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v2);
        v6.mPendingAccessibilityImportanceChange = v2; // java.util.List
        v2 = new androidx.recyclerview.widget.RecyclerView$2();
        v2 = /* new androidx.recyclerview.widget.RecyclerView$2(v6); */ androidx.recyclerview.widget.RecyclerView$2.<init>(v2, v6);
        v6.mItemAnimatorRunner = v2; // java.lang.Runnable
        v2 = new androidx.recyclerview.widget.RecyclerView$4();
        v2 = /* new androidx.recyclerview.widget.RecyclerView$4(v6); */ androidx.recyclerview.widget.RecyclerView$4.<init>(v2, v6);
        v6.mViewInfoProcessCallback = v2; // androidx.recyclerview.widget.ViewInfoStore$ProcessCallback
        if (v8 == null) goto L_01b8;
        v2 = androidx.recyclerview.widget.RecyclerView.CLIP_TO_PADDING_ATTR; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v7, v8, v2, v9, v10);
        v2 = result;
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v2, v10, v11);
        v3 = result;
        v6.mClipToPadding = v3; // boolean
        android.content.res.TypedArray.recycle(v2);
        goto L_01bc;
        v6.mClipToPadding = v11; // boolean
        androidx.recyclerview.widget.RecyclerView.setScrollContainer(v6, v11);
        androidx.recyclerview.widget.RecyclerView.setFocusableInTouchMode(v6, v11);
        result = android.view.ViewConfiguration.get(v19); // android.view.ViewConfiguration
        v12 = result;
        // virtual: android.view.ViewConfiguration.getScaledTouchSlop -> int
        result = android.view.ViewConfiguration.getScaledTouchSlop(v12);
        v2 = result;
        v6.mTouchSlop = v2; // int
        // static: androidx.core.view.ViewConfigurationCompat.getScaledHorizontalScrollFactor -> float
        result = androidx.core.view.ViewConfigurationCompat.getScaledHorizontalScrollFactor(v12, v7);
        v2 = result;
        v6.mScaledHorizontalScrollFactor = v2; // float
        // static: androidx.core.view.ViewConfigurationCompat.getScaledVerticalScrollFactor -> float
        result = androidx.core.view.ViewConfigurationCompat.getScaledVerticalScrollFactor(v12, v7);
        v2 = result;
        v6.mScaledVerticalScrollFactor = v2; // float
        // virtual: android.view.ViewConfiguration.getScaledMinimumFlingVelocity -> int
        result = android.view.ViewConfiguration.getScaledMinimumFlingVelocity(v12);
        v2 = result;
        v6.mMinFlingVelocity = v2; // int
        // virtual: android.view.ViewConfiguration.getScaledMaximumFlingVelocity -> int
        result = android.view.ViewConfiguration.getScaledMaximumFlingVelocity(v12);
        v2 = result;
        v6.mMaxFlingVelocity = v2; // int
        result = androidx.recyclerview.widget.RecyclerView.getOverScrollMode(v18); // int
        v2 = result;
        if (v2 != v1) goto L_0220;
        v1 = 1;
        goto L_0222;
        v1 = 0;
        androidx.recyclerview.widget.RecyclerView.setWillNotDraw(v6, v1);
        v1 = v6.mItemAnimator; // androidx.recyclerview.widget.RecyclerView$ItemAnimator
        v2 = v6.mItemAnimatorListener; // androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemAnimatorListener
        androidx.recyclerview.widget.RecyclerView$ItemAnimator.setListener(v1, v2);
        androidx.recyclerview.widget.RecyclerView.initAdapterManager(v18);
        androidx.recyclerview.widget.RecyclerView.initChildrenHelper(v18);
        androidx.recyclerview.widget.RecyclerView.initAutofill(v18);
        result = androidx.core.view.ViewCompat.getImportantForAccessibility(v18); // int
        v1 = result;
        if (v1 != null) goto L_025a;
        androidx.core.view.ViewCompat.setImportantForAccessibility(v6, v11);
        result = androidx.recyclerview.widget.RecyclerView.getContext(v18); // android.content.Context
        v1 = result;
        v2 = "accessibility";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v1, v2);
        v1 = result;
        v1 = (android.view.accessibility.AccessibilityManager) v0;
        v6.mAccessibilityManager = v1; // android.view.accessibility.AccessibilityManager
        v1 = new androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate();
        v1 = /* new androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate(v6); */ androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate.<init>(v1, v6);
        androidx.recyclerview.widget.RecyclerView.setAccessibilityDelegateCompat(v6, v1);
        v13 = 1;
        v1 = 3.6734198463196485e-40f; // 0x00040000
        if (v8 == null) goto L_0364;
        v14 = 0;
        v2 = androidx.recyclerview.R$styleable.RecyclerView; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v7, v8, v2, v9, v14);
        v15 = result;
        v2 = androidx.recyclerview.R$styleable.RecyclerView_layoutManager; // static int
        // virtual: android.content.res.TypedArray.getString -> java.lang.String
        result = android.content.res.TypedArray.getString(v15, v2);
        v16 = result;
        v2 = androidx.recyclerview.R$styleable.RecyclerView_android_descendantFocusability; // static int
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v15, v2, v0);
        v5 = result;
        if (v5 != v0) goto L_02c2;
        androidx.recyclerview.widget.RecyclerView.setDescendantFocusability(v6, v1);
        v0 = androidx.recyclerview.R$styleable.RecyclerView_fastScrollEnabled; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v15, v0, v10);
        v0 = result;
        v6.mEnableFastScroller = v0; // boolean
        if (v0 == null) goto L_0314;
        v0 = androidx.recyclerview.R$styleable.RecyclerView_fastScrollVerticalThumbDrawable; // static int
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v15, v0);
        v0 = result;
        v0 = (android.graphics.drawable.StateListDrawable) v0;
        v1 = androidx.recyclerview.R$styleable.RecyclerView_fastScrollVerticalTrackDrawable; // static int
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v15, v1);
        v1 = result;
        v2 = androidx.recyclerview.R$styleable.RecyclerView_fastScrollHorizontalThumbDrawable; // static int
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v15, v2);
        v2 = result;
        v2 = (android.graphics.drawable.StateListDrawable) v0;
        v3 = androidx.recyclerview.R$styleable.RecyclerView_fastScrollHorizontalTrackDrawable; // static int
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v15, v3);
        v3 = result;
        androidx.recyclerview.widget.RecyclerView.initFastScroller(v6, v0, v1, v2, v3);
        android.content.res.TypedArray.recycle(v15);
        v0 = v18;
        v1 = v19;
        v2 = v16;
        v3 = v20;
        v4 = v21;
        v17 = v5;
        v5 = v14;
        androidx.recyclerview.widget.RecyclerView.createLayoutManager(v0, v1, v2, v3, v4, v5);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0362;
        v0 = androidx.recyclerview.widget.RecyclerView.NESTED_SCROLLING_ATTRS; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v7, v8, v0, v9, v14);
        v0 = result;
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v0, v10, v11);
        v1 = result;
        android.content.res.TypedArray.recycle(v0);
        v13 = v1;
        goto L_036a;
        androidx.recyclerview.widget.RecyclerView.setDescendantFocusability(v6, v1);
        androidx.recyclerview.widget.RecyclerView.setNestedScrollingEnabled(v6, v13);
        return;
    }

    static void access$000(androidx.recyclerview.widget.RecyclerView p0, android.view.View p1, int p2, android.view.ViewGroup$LayoutParams p3) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        v3 = p3;
        androidx.recyclerview.widget.RecyclerView.attachViewToParent(v0, v1, v2, v3);
        return;
    }

    static void access$100(androidx.recyclerview.widget.RecyclerView p0, int p1) {
        v0 = p0;
        v1 = p1;
        androidx.recyclerview.widget.RecyclerView.detachViewFromParent(v0, v1);
        return;
    }

    static boolean access$200(androidx.recyclerview.widget.RecyclerView p0) {
        v1 = p0;
        // virtual: androidx.recyclerview.widget.RecyclerView.awakenScrollBars -> boolean
        result = androidx.recyclerview.widget.RecyclerView.awakenScrollBars(v1);
        v0 = result;
        return v0;
    }

    static void access$300(androidx.recyclerview.widget.RecyclerView p0, int p1, int p2) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        androidx.recyclerview.widget.RecyclerView.setMeasuredDimension(v0, v1, v2);
        return;
    }

    private void addAnimatingView(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        v6 = this;
        v7 = p0;
        v0 = v7.itemView; // android.view.View
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v1 = result;
        v2 = 1;
        if (v1 != v6) goto L_001e;
        v1 = 1;
        goto L_0020;
        v1 = 0;
        v3 = v6.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        // virtual: androidx.recyclerview.widget.RecyclerView.getChildViewHolder -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolder(v6, v0);
        v4 = result;
        androidx.recyclerview.widget.RecyclerView$Recycler.unscrapView(v3, v4);
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isTmpDetached -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isTmpDetached(v7);
        v3 = result;
        if (v3 == null) goto L_0054;
        v3 = v6.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        v4 = -1;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v0);
        v5 = result;
        androidx.recyclerview.widget.ChildHelper.attachViewToParent(v3, v0, v4, v5, v2);
        goto L_006e;
        if (v1 != null) goto L_0064;
        v3 = v6.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        androidx.recyclerview.widget.ChildHelper.addView(v3, v0, v2);
        goto L_006e;
        v2 = v6.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        androidx.recyclerview.widget.ChildHelper.hide(v2, v0);
        return;
    }

    private void animateChange(androidx.recyclerview.widget.RecyclerView$ViewHolder p0, androidx.recyclerview.widget.RecyclerView$ViewHolder p1, androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo p2, androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo p3, boolean p4, boolean p5) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v7 = p4;
        v8 = p5;
        v0 = 0;
        androidx.recyclerview.widget.RecyclerView$ViewHolder.setIsRecyclable(v3, v0);
        if (v7 == null) goto L_002e;
        androidx.recyclerview.widget.RecyclerView.addAnimatingView(v2, v3);
        if (v3 == v4) goto L_005a;
        if (v8 == null) goto L_003c;
        androidx.recyclerview.widget.RecyclerView.addAnimatingView(v2, v4);
        v3.mShadowedHolder = v4; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        androidx.recyclerview.widget.RecyclerView.addAnimatingView(v2, v3);
        v1 = v2.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$Recycler.unscrapView(v1, v3);
        androidx.recyclerview.widget.RecyclerView$ViewHolder.setIsRecyclable(v4, v0);
        v4.mShadowingHolder = v3; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v0 = v2.mItemAnimator; // androidx.recyclerview.widget.RecyclerView$ItemAnimator
        // virtual: androidx.recyclerview.widget.RecyclerView$ItemAnimator.animateChange -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ItemAnimator.animateChange(v0, v3, v4, v5, v6);
        v0 = result;
        if (v0 == null) goto L_0070;
        androidx.recyclerview.widget.RecyclerView.postAnimationRunner(v2);
        return;
    }

    private void cancelTouch() {
        v1 = this;
        androidx.recyclerview.widget.RecyclerView.resetTouch(v1);
        v0 = 0;
        androidx.recyclerview.widget.RecyclerView.setScrollState(v1, v0);
        return;
    }

    static void clearNestedRecyclerViewIfNotNested(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        v3 = p0;
        v0 = v3.mNestedRecyclerView; // java.lang.ref.WeakReference
        if (v0 == null) goto L_004c;
        v0 = v3.mNestedRecyclerView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        if (v0 == null) goto L_0046;
        v1 = v3.itemView; // android.view.View
        if (v0 != v1) goto L_002a;
        return;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v1 = result;
        v2 = (v1 instanceof android.view.View) ? 1 : 0;
        if (v2 == null) goto L_0042;
        v0 = v1;
        v0 = (android.view.View) v0;
        goto L_0044;
        v0 = 0;
        goto L_001c;
        v1 = 0;
        v3.mNestedRecyclerView = v1; // java.lang.ref.WeakReference
        return;
    }

    private void createLayoutManager(android.content.Context p0, java.lang.String p1, android.util.AttributeSet p2, int p3, int p4) {
        v10 = this;
        v11 = p0;
        v12 = p1;
        v13 = p2;
        v14 = p3;
        v15 = p4;
        v0 = ": Could not instantiate the LayoutManager: ";
        if (v12 == null) goto L_0260;
        // virtual: java.lang.String.trim -> java.lang.String
        result = java.lang.String.trim(v12);
        v12 = result;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v12);
        v1 = result;
        if (v1 != null) goto L_0260;
        // direct: androidx.recyclerview.widget.RecyclerView.getFullClassName -> java.lang.String
        result = androidx.recyclerview.widget.RecyclerView.getFullClassName(v10, v11, v12);
        v12 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.isInEditMode -> boolean
        result = androidx.recyclerview.widget.RecyclerView.isInEditMode(v10);
        v1 = result;
        if (v1 == null) goto L_005c;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v10);
        v1 = result;
        // virtual: java.lang.Class.getClassLoader -> java.lang.ClassLoader
        result = java.lang.Class.getClassLoader(v1);
        v1 = result;
        goto L_0064;
        // virtual: android.content.Context.getClassLoader -> java.lang.ClassLoader
        result = android.content.Context.getClassLoader(v11);
        v1 = result;
        // virtual: java.lang.ClassLoader.loadClass -> java.lang.Class
        result = java.lang.ClassLoader.loadClass(v1, v12);
        v2 = result;
        v3 = androidx.recyclerview.widget.RecyclerView$LayoutManager.class;
        // virtual: java.lang.Class.asSubclass -> java.lang.Class
        result = java.lang.Class.asSubclass(v2, v3);
        v2 = result;
        v3 = 0;
        v4 = 1;
        v5 = 0;
        v6 = androidx.recyclerview.widget.RecyclerView.LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE; // static java.lang.Class[]
        // virtual: java.lang.Class.getConstructor -> java.lang.reflect.Constructor
        result = java.lang.Class.getConstructor(v2, v6);
        v6 = result;
        v7 = 4;
        v7 = new java.lang.Object[v7];
        v0[v7] = v11;
        v0[v7] = v13;
        v8 = 2;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v14);
        v9 = result;
        v0[v7] = v9;
        v8 = 3;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v15);
        v9 = result;
        v0[v7] = v9;
        v3 = v7;
        goto L_00ca;
        v6 = exception;
        v5 = new java.lang.Class[v5];
        // virtual: java.lang.Class.getConstructor -> java.lang.reflect.Constructor
        result = java.lang.Class.getConstructor(v2, v5);
        v5 = result;
        v6 = v5;
        java.lang.reflect.Constructor.setAccessible(v6, v4);
        // virtual: java.lang.reflect.Constructor.newInstance -> java.lang.Object
        result = java.lang.reflect.Constructor.newInstance(v6, v3);
        v4 = result;
        v4 = (androidx.recyclerview.widget.RecyclerView$LayoutManager) v0;
        androidx.recyclerview.widget.RecyclerView.setLayoutManager(v10, v4);
        goto L_0260;
        v4 = exception;
        // virtual: java.lang.NoSuchMethodException.initCause -> java.lang.Throwable
        result = java.lang.NoSuchMethodException.initCause(v4, v6);
        v5 = new java.lang.IllegalStateException();
        v7 = new java.lang.StringBuilder();
        v7 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v7);
        // interface: android.util.AttributeSet.getPositionDescription -> java.lang.String
        result = android.util.AttributeSet.getPositionDescription(v13);
        v8 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v8);
        v8 = ": Error creating LayoutManager ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v8);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v12);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v7);
        v7 = result;
        v5 = /* new java.lang.IllegalStateException(v7, v4); */ java.lang.IllegalStateException.<init>(v5, v7, v4);
        throw v5;
        v0 = exception;
        v1 = new java.lang.IllegalStateException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        // interface: android.util.AttributeSet.getPositionDescription -> java.lang.String
        result = android.util.AttributeSet.getPositionDescription(v13);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = ": Class is not a LayoutManager ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v12);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IllegalStateException(v2, v0); */ java.lang.IllegalStateException.<init>(v1, v2, v0);
        throw v1;
        v0 = exception;
        v1 = new java.lang.IllegalStateException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        // interface: android.util.AttributeSet.getPositionDescription -> java.lang.String
        result = android.util.AttributeSet.getPositionDescription(v13);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = ": Cannot access non-public constructor ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v12);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IllegalStateException(v2, v0); */ java.lang.IllegalStateException.<init>(v1, v2, v0);
        throw v1;
        v1 = exception;
        v2 = new java.lang.IllegalStateException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        // interface: android.util.AttributeSet.getPositionDescription -> java.lang.String
        result = android.util.AttributeSet.getPositionDescription(v13);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v12);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v0 = result;
        v2 = /* new java.lang.IllegalStateException(v0, v1); */ java.lang.IllegalStateException.<init>(v2, v0, v1);
        throw v2;
        v1 = exception;
        v2 = new java.lang.IllegalStateException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        // interface: android.util.AttributeSet.getPositionDescription -> java.lang.String
        result = android.util.AttributeSet.getPositionDescription(v13);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v12);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v0 = result;
        v2 = /* new java.lang.IllegalStateException(v0, v1); */ java.lang.IllegalStateException.<init>(v2, v0, v1);
        throw v2;
        v0 = exception;
        v1 = new java.lang.IllegalStateException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        // interface: android.util.AttributeSet.getPositionDescription -> java.lang.String
        result = android.util.AttributeSet.getPositionDescription(v13);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = ": Unable to find LayoutManager ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v12);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IllegalStateException(v2, v0); */ java.lang.IllegalStateException.<init>(v1, v2, v0);
        throw v1;
        return;
    }

    private boolean didChildRangeChange(int p0, int p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v0 = v4.mMinMaxLayoutPositions; // int[]
        androidx.recyclerview.widget.RecyclerView.findMinMaxChildLayoutPositions(v4, v0);
        v0 = v4.mMinMaxLayoutPositions; // int[]
        v1 = 0;
        v2 = v0[v0];
        v3 = 1;
        if (v2 != v5) goto L_002e;
        v0 = v0[v0];
        if (v0 == v6) goto L_0030;
        v1 = 1;
        return v1;
    }

    private void dispatchContentChangedIfNecessary() {
        v3 = this;
        v0 = v3.mEatenAccessibilityChangeFlags; // int
        v1 = 0;
        v3.mEatenAccessibilityChangeFlags = v1; // int
        if (v0 == null) goto L_003c;
        // virtual: androidx.recyclerview.widget.RecyclerView.isAccessibilityEnabled -> boolean
        result = androidx.recyclerview.widget.RecyclerView.isAccessibilityEnabled(v3);
        v1 = result;
        if (v1 == null) goto L_003c;
        // static: android.view.accessibility.AccessibilityEvent.obtain -> android.view.accessibility.AccessibilityEvent
        result = android.view.accessibility.AccessibilityEvent.obtain();
        v1 = result;
        v2 = 2048;
        android.view.accessibility.AccessibilityEvent.setEventType(v1, v2);
        androidx.core.view.accessibility.AccessibilityEventCompat.setContentChangeTypes(v1, v0);
        androidx.recyclerview.widget.RecyclerView.sendAccessibilityEventUnchecked(v3, v1);
        return;
    }

    private void dispatchLayoutStep1() {
        v10 = this;
        v0 = v10.mState; // androidx.recyclerview.widget.RecyclerView$State
        v1 = 1;
        androidx.recyclerview.widget.RecyclerView$State.assertLayoutStep(v0, v1);
        v0 = v10.mState; // androidx.recyclerview.widget.RecyclerView$State
        androidx.recyclerview.widget.RecyclerView.fillRemainingScrollValues(v10, v0);
        v0 = v10.mState; // androidx.recyclerview.widget.RecyclerView$State
        v2 = 0;
        v0.mIsMeasuring = v2; // boolean
        androidx.recyclerview.widget.RecyclerView.startInterceptRequestLayout(v10);
        v0 = v10.mViewInfoStore; // androidx.recyclerview.widget.ViewInfoStore
        androidx.recyclerview.widget.ViewInfoStore.clear(v0);
        androidx.recyclerview.widget.RecyclerView.onEnterLayoutOrScroll(v10);
        androidx.recyclerview.widget.RecyclerView.processAdapterUpdatesAndSetAnimationFlags(v10);
        androidx.recyclerview.widget.RecyclerView.saveFocusInfo(v10);
        v0 = v10.mState; // androidx.recyclerview.widget.RecyclerView$State
        v3 = v0.mRunSimpleAnimations; // boolean
        if (v3 == null) goto L_005c;
        v3 = v10.mItemsChanged; // boolean
        if (v3 == null) goto L_005c;
        goto L_005e;
        v1 = 0;
        v0.mTrackOldChangeHolders = v1; // boolean
        v10.mItemsChanged = v2; // boolean
        v10.mItemsAddedOrRemoved = v2; // boolean
        v0 = v10.mState; // androidx.recyclerview.widget.RecyclerView$State
        v1 = v0.mRunPredictiveAnimations; // boolean
        v0.mInPreLayout = v1; // boolean
        v0 = v10.mState; // androidx.recyclerview.widget.RecyclerView$State
        v1 = v10.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        // virtual: androidx.recyclerview.widget.RecyclerView$Adapter.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$Adapter.getItemCount(v1);
        v1 = result;
        v0.mItemCount = v1; // int
        v0 = v10.mMinMaxLayoutPositions; // int[]
        androidx.recyclerview.widget.RecyclerView.findMinMaxChildLayoutPositions(v10, v0);
        v0 = v10.mState; // androidx.recyclerview.widget.RecyclerView$State
        v0 = v0.mRunSimpleAnimations; // boolean
        if (v0 == null) goto L_016e;
        v0 = v10.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getChildCount(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_016e;
        v3 = v10.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper.getChildAt(v3, v1);
        v3 = result;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v3);
        v3 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore(v3);
        v4 = result;
        if (v4 != null) goto L_0168;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isInvalid -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isInvalid(v3);
        v4 = result;
        if (v4 == null) goto L_00f0;
        v4 = v10.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        // virtual: androidx.recyclerview.widget.RecyclerView$Adapter.hasStableIds -> boolean
        result = androidx.recyclerview.widget.RecyclerView$Adapter.hasStableIds(v4);
        v4 = result;
        if (v4 != null) goto L_00f0;
        goto L_0168;
        v4 = v10.mItemAnimator; // androidx.recyclerview.widget.RecyclerView$ItemAnimator
        v5 = v10.mState; // androidx.recyclerview.widget.RecyclerView$State
        // static: androidx.recyclerview.widget.RecyclerView$ItemAnimator.buildAdapterChangeFlagsForAnimations -> int
        result = androidx.recyclerview.widget.RecyclerView$ItemAnimator.buildAdapterChangeFlagsForAnimations(v3);
        v6 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.getUnmodifiedPayloads -> java.util.List
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.getUnmodifiedPayloads(v3);
        v7 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$ItemAnimator.recordPreLayoutInformation -> androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo
        result = androidx.recyclerview.widget.RecyclerView$ItemAnimator.recordPreLayoutInformation(v4, v5, v3, v6, v7);
        v4 = result;
        v5 = v10.mViewInfoStore; // androidx.recyclerview.widget.ViewInfoStore
        androidx.recyclerview.widget.ViewInfoStore.addToPreLayout(v5, v3, v4);
        v5 = v10.mState; // androidx.recyclerview.widget.RecyclerView$State
        v5 = v5.mTrackOldChangeHolders; // boolean
        if (v5 == null) goto L_0168;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isUpdated -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isUpdated(v3);
        v5 = result;
        if (v5 == null) goto L_0168;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isRemoved -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isRemoved(v3);
        v5 = result;
        if (v5 != null) goto L_0168;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore(v3);
        v5 = result;
        if (v5 != null) goto L_0168;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isInvalid -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isInvalid(v3);
        v5 = result;
        if (v5 != null) goto L_0168;
        // virtual: androidx.recyclerview.widget.RecyclerView.getChangedHolderKey -> long
        result = androidx.recyclerview.widget.RecyclerView.getChangedHolderKey(v10, v3);
        v5 = result;
        v7 = v10.mViewInfoStore; // androidx.recyclerview.widget.ViewInfoStore
        androidx.recyclerview.widget.ViewInfoStore.addToOldChangeHolders(v7, v5, v6, v3);
        v1 = v1 + 1;
        goto L_00ae;
        v0 = v10.mState; // androidx.recyclerview.widget.RecyclerView$State
        v0 = v0.mRunPredictiveAnimations; // boolean
        if (v0 == null) goto L_0246;
        androidx.recyclerview.widget.RecyclerView.saveOldPositions(v10);
        v0 = v10.mState; // androidx.recyclerview.widget.RecyclerView$State
        v0 = v0.mStructureChanged; // boolean
        v1 = v10.mState; // androidx.recyclerview.widget.RecyclerView$State
        v1.mStructureChanged = v2; // boolean
        v1 = v10.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v3 = v10.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        v4 = v10.mState; // androidx.recyclerview.widget.RecyclerView$State
        androidx.recyclerview.widget.RecyclerView$LayoutManager.onLayoutChildren(v1, v3, v4);
        v1 = v10.mState; // androidx.recyclerview.widget.RecyclerView$State
        v1.mStructureChanged = v0; // boolean
        v1 = 0;
        v3 = v10.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getChildCount(v3);
        v3 = result;
        if (v1 >= v3) goto L_023e;
        v3 = v10.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper.getChildAt(v3, v1);
        v3 = result;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v3);
        v4 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore(v4);
        v5 = result;
        if (v5 == null) goto L_01de;
        goto L_0238;
        v5 = v10.mViewInfoStore; // androidx.recyclerview.widget.ViewInfoStore
        // virtual: androidx.recyclerview.widget.ViewInfoStore.isInPreLayout -> boolean
        result = androidx.recyclerview.widget.ViewInfoStore.isInPreLayout(v5, v4);
        v5 = result;
        if (v5 != null) goto L_0238;
        // static: androidx.recyclerview.widget.RecyclerView$ItemAnimator.buildAdapterChangeFlagsForAnimations -> int
        result = androidx.recyclerview.widget.RecyclerView$ItemAnimator.buildAdapterChangeFlagsForAnimations(v4);
        v5 = result;
        v6 = 8192;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.hasAnyOfTheFlags -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.hasAnyOfTheFlags(v4, v6);
        v6 = result;
        if (v6 != null) goto L_020a;
        v5 = v5 | 4096;
        v7 = v10.mItemAnimator; // androidx.recyclerview.widget.RecyclerView$ItemAnimator
        v8 = v10.mState; // androidx.recyclerview.widget.RecyclerView$State
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.getUnmodifiedPayloads -> java.util.List
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.getUnmodifiedPayloads(v4);
        v9 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$ItemAnimator.recordPreLayoutInformation -> androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo
        result = androidx.recyclerview.widget.RecyclerView$ItemAnimator.recordPreLayoutInformation(v7, v8, v4, v5, v9);
        v7 = result;
        if (v6 == null) goto L_022e;
        androidx.recyclerview.widget.RecyclerView.recordAnimationInfoIfBouncedHiddenView(v10, v4, v7);
        goto L_0238;
        v8 = v10.mViewInfoStore; // androidx.recyclerview.widget.ViewInfoStore
        androidx.recyclerview.widget.ViewInfoStore.addToAppearedInPreLayoutHolders(v8, v4, v7);
        v1 = v1 + 1;
        goto L_01ac;
        androidx.recyclerview.widget.RecyclerView.clearOldPositions(v10);
        goto L_024c;
        androidx.recyclerview.widget.RecyclerView.clearOldPositions(v10);
        androidx.recyclerview.widget.RecyclerView.onExitLayoutOrScroll(v10);
        androidx.recyclerview.widget.RecyclerView.stopInterceptRequestLayout(v10, v2);
        v0 = v10.mState; // androidx.recyclerview.widget.RecyclerView$State
        v1 = 2;
        v0.mLayoutStep = v1; // int
        return;
    }

    private void dispatchLayoutStep2() {
        v4 = this;
        androidx.recyclerview.widget.RecyclerView.startInterceptRequestLayout(v4);
        androidx.recyclerview.widget.RecyclerView.onEnterLayoutOrScroll(v4);
        v0 = v4.mState; // androidx.recyclerview.widget.RecyclerView$State
        v1 = 6;
        androidx.recyclerview.widget.RecyclerView$State.assertLayoutStep(v0, v1);
        v0 = v4.mAdapterHelper; // androidx.recyclerview.widget.AdapterHelper
        androidx.recyclerview.widget.AdapterHelper.consumeUpdatesInOnePass(v0);
        v0 = v4.mState; // androidx.recyclerview.widget.RecyclerView$State
        v1 = v4.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        // virtual: androidx.recyclerview.widget.RecyclerView$Adapter.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$Adapter.getItemCount(v1);
        v1 = result;
        v0.mItemCount = v1; // int
        v0 = v4.mState; // androidx.recyclerview.widget.RecyclerView$State
        v1 = 0;
        v0.mDeletedInvisibleItemCountSincePreviousLayout = v1; // int
        v0 = v4.mState; // androidx.recyclerview.widget.RecyclerView$State
        v0.mInPreLayout = v1; // boolean
        v0 = v4.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v2 = v4.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        v3 = v4.mState; // androidx.recyclerview.widget.RecyclerView$State
        androidx.recyclerview.widget.RecyclerView$LayoutManager.onLayoutChildren(v0, v2, v3);
        v0 = v4.mState; // androidx.recyclerview.widget.RecyclerView$State
        v0.mStructureChanged = v1; // boolean
        v0 = 0;
        v4.mPendingSavedState = v0; // androidx.recyclerview.widget.RecyclerView$SavedState
        v0 = v4.mState; // androidx.recyclerview.widget.RecyclerView$State
        v2 = v0.mRunSimpleAnimations; // boolean
        if (v2 == null) goto L_0084;
        v2 = v4.mItemAnimator; // androidx.recyclerview.widget.RecyclerView$ItemAnimator
        if (v2 == null) goto L_0084;
        v2 = 1;
        goto L_0086;
        v2 = 0;
        v0.mRunSimpleAnimations = v2; // boolean
        v0 = v4.mState; // androidx.recyclerview.widget.RecyclerView$State
        v2 = 4;
        v0.mLayoutStep = v2; // int
        androidx.recyclerview.widget.RecyclerView.onExitLayoutOrScroll(v4);
        androidx.recyclerview.widget.RecyclerView.stopInterceptRequestLayout(v4, v1);
        return;
    }

    private void dispatchLayoutStep3() {
        v19 = this;
        v7 = v19;
        v0 = v7.mState; // androidx.recyclerview.widget.RecyclerView$State
        v1 = 4;
        androidx.recyclerview.widget.RecyclerView$State.assertLayoutStep(v0, v1);
        androidx.recyclerview.widget.RecyclerView.startInterceptRequestLayout(v19);
        androidx.recyclerview.widget.RecyclerView.onEnterLayoutOrScroll(v19);
        v0 = v7.mState; // androidx.recyclerview.widget.RecyclerView$State
        v8 = 1;
        v0.mLayoutStep = v8; // int
        v0 = v7.mState; // androidx.recyclerview.widget.RecyclerView$State
        v0 = v0.mRunSimpleAnimations; // boolean
        if (v0 == null) goto L_0136;
        v0 = v7.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getChildCount(v0);
        v0 = result;
        v0 -= v8;
        v9 = v0;
        if (v9 < 0) goto L_0128;
        v0 = v7.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper.getChildAt(v0, v9);
        v0 = result;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v0);
        v10 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore(v10);
        v0 = result;
        if (v0 == null) goto L_006c;
        goto L_0122;
        // virtual: androidx.recyclerview.widget.RecyclerView.getChangedHolderKey -> long
        result = androidx.recyclerview.widget.RecyclerView.getChangedHolderKey(v7, v10);
        v11 = result;
        v0 = v7.mItemAnimator; // androidx.recyclerview.widget.RecyclerView$ItemAnimator
        v1 = v7.mState; // androidx.recyclerview.widget.RecyclerView$State
        // virtual: androidx.recyclerview.widget.RecyclerView$ItemAnimator.recordPostLayoutInformation -> androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo
        result = androidx.recyclerview.widget.RecyclerView$ItemAnimator.recordPostLayoutInformation(v0, v1, v10);
        v13 = result;
        v0 = v7.mViewInfoStore; // androidx.recyclerview.widget.ViewInfoStore
        // virtual: androidx.recyclerview.widget.ViewInfoStore.getFromOldChangeHolders -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.ViewInfoStore.getFromOldChangeHolders(v0, v11, v12);
        v14 = result;
        if (v14 == null) goto L_0118;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore(v14);
        v0 = result;
        if (v0 != null) goto L_0118;
        v0 = v7.mViewInfoStore; // androidx.recyclerview.widget.ViewInfoStore
        // virtual: androidx.recyclerview.widget.ViewInfoStore.isDisappearing -> boolean
        result = androidx.recyclerview.widget.ViewInfoStore.isDisappearing(v0, v14);
        v15 = result;
        v0 = v7.mViewInfoStore; // androidx.recyclerview.widget.ViewInfoStore
        // virtual: androidx.recyclerview.widget.ViewInfoStore.isDisappearing -> boolean
        result = androidx.recyclerview.widget.ViewInfoStore.isDisappearing(v0, v10);
        v16 = result;
        if (v15 == null) goto L_00cc;
        if (v14 != v10) goto L_00cc;
        v0 = v7.mViewInfoStore; // androidx.recyclerview.widget.ViewInfoStore
        androidx.recyclerview.widget.ViewInfoStore.addToPostLayout(v0, v10, v13);
        goto L_0116;
        v0 = v7.mViewInfoStore; // androidx.recyclerview.widget.ViewInfoStore
        // virtual: androidx.recyclerview.widget.ViewInfoStore.popFromPreLayout -> androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo
        result = androidx.recyclerview.widget.ViewInfoStore.popFromPreLayout(v0, v14);
        v17 = result;
        v0 = v7.mViewInfoStore; // androidx.recyclerview.widget.ViewInfoStore
        androidx.recyclerview.widget.ViewInfoStore.addToPostLayout(v0, v10, v13);
        v0 = v7.mViewInfoStore; // androidx.recyclerview.widget.ViewInfoStore
        // virtual: androidx.recyclerview.widget.ViewInfoStore.popFromPostLayout -> androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo
        result = androidx.recyclerview.widget.ViewInfoStore.popFromPostLayout(v0, v10);
        v18 = result;
        if (v17 != null) goto L_00fa;
        androidx.recyclerview.widget.RecyclerView.handleMissingPreInfoForChangeError(v7, v11, v12, v10, v14);
        goto L_0116;
        v0 = v19;
        v1 = v14;
        v2 = v10;
        v3 = v17;
        v4 = v18;
        v5 = v15;
        v6 = v16;
        androidx.recyclerview.widget.RecyclerView.animateChange(v0, v1, v2, v3, v4, v5, v6);
        goto L_0122;
        v0 = v7.mViewInfoStore; // androidx.recyclerview.widget.ViewInfoStore
        androidx.recyclerview.widget.ViewInfoStore.addToPostLayout(v0, v10, v13);
        v9 = v9 + -1;
        goto L_0046;
        v0 = v7.mViewInfoStore; // androidx.recyclerview.widget.ViewInfoStore
        v1 = v7.mViewInfoProcessCallback; // androidx.recyclerview.widget.ViewInfoStore$ProcessCallback
        androidx.recyclerview.widget.ViewInfoStore.process(v0, v1);
        v0 = v7.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = v7.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$LayoutManager.removeAndRecycleScrapInt(v0, v1);
        v0 = v7.mState; // androidx.recyclerview.widget.RecyclerView$State
        v1 = v0.mItemCount; // int
        v0.mPreviousLayoutItemCount = v1; // int
        v0 = 0;
        v7.mDataSetHasChangedAfterLayout = v0; // boolean
        v7.mDispatchItemsChangedEvent = v0; // boolean
        v1 = v7.mState; // androidx.recyclerview.widget.RecyclerView$State
        v1.mRunSimpleAnimations = v0; // boolean
        v1 = v7.mState; // androidx.recyclerview.widget.RecyclerView$State
        v1.mRunPredictiveAnimations = v0; // boolean
        v1 = v7.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1.mRequestedSimpleAnimations = v0; // boolean
        v1 = v7.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        v1 = v1.mChangedScrap; // java.util.ArrayList
        if (v1 == null) goto L_018c;
        v1 = v7.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        v1 = v1.mChangedScrap; // java.util.ArrayList
        java.util.ArrayList.clear(v1);
        v1 = v7.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = v1.mPrefetchMaxObservedInInitialPrefetch; // boolean
        if (v1 == null) goto L_01b2;
        v1 = v7.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1.mPrefetchMaxCountObserved = v0; // int
        v1 = v7.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1.mPrefetchMaxObservedInInitialPrefetch = v0; // boolean
        v1 = v7.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$Recycler.updateViewCacheSize(v1);
        v1 = v7.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v2 = v7.mState; // androidx.recyclerview.widget.RecyclerView$State
        androidx.recyclerview.widget.RecyclerView$LayoutManager.onLayoutCompleted(v1, v2);
        androidx.recyclerview.widget.RecyclerView.onExitLayoutOrScroll(v19);
        androidx.recyclerview.widget.RecyclerView.stopInterceptRequestLayout(v7, v0);
        v1 = v7.mViewInfoStore; // androidx.recyclerview.widget.ViewInfoStore
        androidx.recyclerview.widget.ViewInfoStore.clear(v1);
        v1 = v7.mMinMaxLayoutPositions; // int[]
        v2 = v0[v1];
        v1 = v0[v1];
        // direct: androidx.recyclerview.widget.RecyclerView.didChildRangeChange -> boolean
        result = androidx.recyclerview.widget.RecyclerView.didChildRangeChange(v7, v2, v1);
        v1 = result;
        if (v1 == null) goto L_01f4;
        androidx.recyclerview.widget.RecyclerView.dispatchOnScrolled(v7, v0, v0);
        androidx.recyclerview.widget.RecyclerView.recoverFocusFromState(v19);
        androidx.recyclerview.widget.RecyclerView.resetFocusInfo(v19);
        return;
    }

    private boolean dispatchOnItemTouch(android.view.MotionEvent p0) {
        v6 = this;
        v7 = p0;
        // virtual: android.view.MotionEvent.getAction -> int
        result = android.view.MotionEvent.getAction(v7);
        v0 = result;
        v1 = v6.mActiveOnItemTouchListener; // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
        v2 = 1;
        if (v1 == null) goto L_003c;
        v3 = 0;
        if (v0 != null) goto L_0026;
        v6.mActiveOnItemTouchListener = v3; // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
        goto L_003c;
        androidx.recyclerview.widget.RecyclerView$OnItemTouchListener.onTouchEvent(v1, v6, v7);
        v1 = 3;
        if (v0 == v1) goto L_0036;
        if (v0 != v2) goto L_003a;
        v6.mActiveOnItemTouchListener = v3; // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
        return v2;
        if (v0 == null) goto L_007a;
        v1 = v6.mOnItemTouchListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v3 = 0;
        if (v3 >= v1) goto L_007a;
        v4 = v6.mOnItemTouchListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v3);
        v4 = result;
        v4 = (androidx.recyclerview.widget.RecyclerView$OnItemTouchListener) v0;
        // interface: androidx.recyclerview.widget.RecyclerView$OnItemTouchListener.onInterceptTouchEvent -> boolean
        result = androidx.recyclerview.widget.RecyclerView$OnItemTouchListener.onInterceptTouchEvent(v4, v6, v7);
        v5 = result;
        if (v5 == null) goto L_0074;
        v6.mActiveOnItemTouchListener = v4; // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
        return v2;
        v3 = v3 + 1;
        goto L_004e;
        v1 = 0;
        return v1;
    }

    private boolean dispatchOnItemTouchIntercept(android.view.MotionEvent p0) {
        v6 = this;
        v7 = p0;
        // virtual: android.view.MotionEvent.getAction -> int
        result = android.view.MotionEvent.getAction(v7);
        v0 = result;
        v1 = 3;
        if (v0 == v1) goto L_001a;
        if (v0 != null) goto L_0020;
        v2 = 0;
        v6.mActiveOnItemTouchListener = v2; // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
        v2 = v6.mOnItemTouchListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_0060;
        v4 = v6.mOnItemTouchListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v3);
        v4 = result;
        v4 = (androidx.recyclerview.widget.RecyclerView$OnItemTouchListener) v0;
        // interface: androidx.recyclerview.widget.RecyclerView$OnItemTouchListener.onInterceptTouchEvent -> boolean
        result = androidx.recyclerview.widget.RecyclerView$OnItemTouchListener.onInterceptTouchEvent(v4, v6, v7);
        v5 = result;
        if (v5 == null) goto L_005a;
        if (v0 == v1) goto L_005a;
        v6.mActiveOnItemTouchListener = v4; // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
        v1 = 1;
        return v1;
        v3 = v3 + 1;
        goto L_002e;
        v1 = 0;
        return v1;
    }

    private void findMinMaxChildLayoutPositions(int[] p0) {
        v8 = this;
        v9 = p0;
        v0 = v8.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getChildCount(v0);
        v0 = result;
        v1 = 0;
        v2 = 1;
        if (v0 != null) goto L_0028;
        v3 = -1;
        v0[v9] = v3;
        v0[v9] = v3;
        return;
        v3 = 2147483647;
        v4 = -0.0f; // 0x80000000
        v5 = 0;
        if (v5 >= v0) goto L_0074;
        v6 = v8.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper.getChildAt(v6, v5);
        v6 = result;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v6);
        v6 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore(v6);
        v7 = result;
        if (v7 == null) goto L_005a;
        goto L_006e;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.getLayoutPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.getLayoutPosition(v6);
        v7 = result;
        if (v7 >= v3) goto L_0068;
        v3 = v7;
        if (v7 <= v4) goto L_006e;
        v4 = v7;
        v5 = v5 + 1;
        goto L_0034;
        v0[v9] = v3;
        v0[v9] = v4;
        return;
    }

    static androidx.recyclerview.widget.RecyclerView findNestedRecyclerView(android.view.View p0) {
        v6 = p0;
        v0 = (v6 instanceof android.view.ViewGroup) ? 1 : 0;
        v1 = 0;
        if (v0 != null) goto L_0010;
        return v1;
        v0 = (v6 instanceof androidx.recyclerview.widget.RecyclerView) ? 1 : 0;
        if (v0 == null) goto L_0020;
        v0 = v6;
        v0 = (androidx.recyclerview.widget.RecyclerView) v0;
        return v0;
        v0 = v6;
        v0 = (android.view.ViewGroup) v0;
        // virtual: android.view.ViewGroup.getChildCount -> int
        result = android.view.ViewGroup.getChildCount(v0);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_0050;
        // virtual: android.view.ViewGroup.getChildAt -> android.view.View
        result = android.view.ViewGroup.getChildAt(v0, v3);
        v4 = result;
        // static: androidx.recyclerview.widget.RecyclerView.findNestedRecyclerView -> androidx.recyclerview.widget.RecyclerView
        result = androidx.recyclerview.widget.RecyclerView.findNestedRecyclerView(v4);
        v5 = result;
        if (v5 == null) goto L_004a;
        return v5;
        v3 = v3 + 1;
        goto L_0030;
        return v1;
    }

    private android.view.View findNextViewToFocus() {
        v6 = this;
        v0 = v6.mState; // androidx.recyclerview.widget.RecyclerView$State
        v0 = v0.mFocusedItemPosition; // int
        v1 = -1;
        if (v0 == v1) goto L_001c;
        v0 = v6.mState; // androidx.recyclerview.widget.RecyclerView$State
        v0 = v0.mFocusedItemPosition; // int
        goto L_001e;
        v0 = 0;
        v1 = v6.mState; // androidx.recyclerview.widget.RecyclerView$State
        // virtual: androidx.recyclerview.widget.RecyclerView$State.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$State.getItemCount(v1);
        v1 = result;
        v2 = v0;
        if (v2 >= v1) goto L_005c;
        // virtual: androidx.recyclerview.widget.RecyclerView.findViewHolderForAdapterPosition -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.findViewHolderForAdapterPosition(v6, v2);
        v3 = result;
        if (v3 != null) goto L_003e;
        goto L_005c;
        v4 = v3.itemView; // android.view.View
        // virtual: android.view.View.hasFocusable -> boolean
        result = android.view.View.hasFocusable(v4);
        v4 = result;
        if (v4 == null) goto L_0054;
        v4 = v3.itemView; // android.view.View
        return v4;
        v2 = v2 + 1;
        goto L_002c;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v1, v0);
        v2 = result;
        v3 = v2 + -1;
        v4 = 0;
        if (v3 < 0) goto L_009a;
        // virtual: androidx.recyclerview.widget.RecyclerView.findViewHolderForAdapterPosition -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.findViewHolderForAdapterPosition(v6, v3);
        v5 = result;
        if (v5 != null) goto L_007c;
        return v4;
        v4 = v5.itemView; // android.view.View
        // virtual: android.view.View.hasFocusable -> boolean
        result = android.view.View.hasFocusable(v4);
        v4 = result;
        if (v4 == null) goto L_0092;
        v4 = v5.itemView; // android.view.View
        return v4;
        v3 = v3 + -1;
        goto L_0068;
        return v4;
    }

    static androidx.recyclerview.widget.RecyclerView$ViewHolder getChildViewHolderInt(android.view.View p0) {
        v1 = p0;
        if (v1 != null) goto L_000c;
        v0 = 0;
        return v0;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v1);
        v0 = result;
        v0 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        v0 = v0.mViewHolder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        return v0;
    }

    static void getDecoratedBoundsWithMarginsInt(android.view.View p0, android.graphics.Rect p1) {
        v7 = p0;
        v8 = p1;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v7);
        v0 = result;
        v0 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        v1 = v0.mDecorInsets; // android.graphics.Rect
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v7);
        v2 = result;
        v3 = v1.left; // int
        v2 -= v3;
        v3 = v0.leftMargin; // int
        v2 -= v3;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v7);
        v3 = result;
        v4 = v1.top; // int
        v3 -= v4;
        v4 = v0.topMargin; // int
        v3 -= v4;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v7);
        v4 = result;
        v5 = v1.right; // int
        v4 += v5;
        v5 = v0.rightMargin; // int
        v4 += v5;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v7);
        v5 = result;
        v6 = v1.bottom; // int
        v5 += v6;
        v6 = v0.bottomMargin; // int
        v5 += v6;
        android.graphics.Rect.set(v8, v2, v3, v4, v5);
        return;
    }

    private int getDeepestFocusedViewWithId(android.view.View p0) {
        v3 = this;
        v4 = p0;
        // virtual: android.view.View.getId -> int
        result = android.view.View.getId(v4);
        v0 = result;
        // virtual: android.view.View.isFocused -> boolean
        result = android.view.View.isFocused(v4);
        v1 = result;
        if (v1 != null) goto L_0056;
        v1 = (v4 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v1 == null) goto L_0056;
        // virtual: android.view.View.hasFocus -> boolean
        result = android.view.View.hasFocus(v4);
        v1 = result;
        if (v1 == null) goto L_0056;
        v1 = v4;
        v1 = (android.view.ViewGroup) v0;
        // virtual: android.view.ViewGroup.getFocusedChild -> android.view.View
        result = android.view.ViewGroup.getFocusedChild(v1);
        v4 = result;
        // virtual: android.view.View.getId -> int
        result = android.view.View.getId(v4);
        v1 = result;
        v2 = -1;
        if (v1 == v2) goto L_0054;
        // virtual: android.view.View.getId -> int
        result = android.view.View.getId(v4);
        v0 = result;
        goto L_0010;
        return v0;
    }

    private java.lang.String getFullClassName(android.content.Context p0, java.lang.String p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v0 = 0;
        // virtual: java.lang.String.charAt -> char
        result = java.lang.String.charAt(v5, v0);
        v0 = result;
        v1 = 46;
        if (v0 != v1) goto L_0046;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        // virtual: android.content.Context.getPackageName -> java.lang.String
        result = android.content.Context.getPackageName(v4);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        return v0;
        v0 = ".";
        // virtual: java.lang.String.contains -> boolean
        result = java.lang.String.contains(v5, v0);
        v0 = result;
        if (v0 == null) goto L_005a;
        return v5;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v2 = androidx.recyclerview.widget.RecyclerView.class;
        // virtual: java.lang.Class.getPackage -> java.lang.Package
        result = java.lang.Class.getPackage(v2);
        v2 = result;
        // virtual: java.lang.Package.getName -> java.lang.String
        result = java.lang.Package.getName(v2);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        return v0;
    }

    private androidx.core.view.NestedScrollingChildHelper getScrollingChildHelper() {
        v1 = this;
        v0 = v1.mScrollingChildHelper; // androidx.core.view.NestedScrollingChildHelper
        if (v0 != null) goto L_001a;
        v0 = new androidx.core.view.NestedScrollingChildHelper();
        v0 = /* new androidx.core.view.NestedScrollingChildHelper(v1); */ androidx.core.view.NestedScrollingChildHelper.<init>(v0, v1);
        v1.mScrollingChildHelper = v0; // androidx.core.view.NestedScrollingChildHelper
        v0 = v1.mScrollingChildHelper; // androidx.core.view.NestedScrollingChildHelper
        return v0;
    }

    private void handleMissingPreInfoForChangeError(long p0, androidx.recyclerview.widget.RecyclerView$ViewHolder p1, androidx.recyclerview.widget.RecyclerView$ViewHolder p2) {
        v10 = this;
        v11 = v0;
        v13 = p1;
        v14 = p2;
        v0 = v10.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getChildCount(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0102;
        v2 = v10.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper.getChildAt(v2, v1);
        v2 = result;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v2);
        v3 = result;
        if (v3 != v13) goto L_003c;
        goto L_00fa;
        // virtual: androidx.recyclerview.widget.RecyclerView.getChangedHolderKey -> long
        result = androidx.recyclerview.widget.RecyclerView.getChangedHolderKey(v10, v3);
        v4 = result;
        v6 = cmp-long(v4, v11);
        if (v6 != null) goto L_00fa;
        v6 = v10.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        v7 = " \n View Holder 2:";
        if (v6 == null) goto L_00b0;
        // virtual: androidx.recyclerview.widget.RecyclerView$Adapter.hasStableIds -> boolean
        result = androidx.recyclerview.widget.RecyclerView$Adapter.hasStableIds(v6);
        v6 = result;
        if (v6 == null) goto L_00b0;
        v6 = new java.lang.IllegalStateException();
        v8 = new java.lang.StringBuilder();
        v8 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v8);
        v9 = "Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v13);
        // virtual: androidx.recyclerview.widget.RecyclerView.exceptionLabel -> java.lang.String
        result = androidx.recyclerview.widget.RecyclerView.exceptionLabel(v10);
        v7 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v8);
        v7 = result;
        v6 = /* new java.lang.IllegalStateException(v7); */ java.lang.IllegalStateException.<init>(v6, v7);
        throw v6;
        v6 = new java.lang.IllegalStateException();
        v8 = new java.lang.StringBuilder();
        v8 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v8);
        v9 = "Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v13);
        // virtual: androidx.recyclerview.widget.RecyclerView.exceptionLabel -> java.lang.String
        result = androidx.recyclerview.widget.RecyclerView.exceptionLabel(v10);
        v7 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v8);
        v7 = result;
        v6 = /* new java.lang.IllegalStateException(v7); */ java.lang.IllegalStateException.<init>(v6, v7);
        throw v6;
        v1 = v1 + 1;
        goto L_001e;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Problem while matching changed view holders with the newones. The pre-layout information for the change holder ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v14);
        v2 = " cannot be found but it is necessary for ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v13);
        // virtual: androidx.recyclerview.widget.RecyclerView.exceptionLabel -> java.lang.String
        result = androidx.recyclerview.widget.RecyclerView.exceptionLabel(v10);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "RecyclerView";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v1);
        return;
    }

    private boolean hasUpdatedView() {
        v4 = this;
        v0 = v4.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getChildCount(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0052;
        v2 = v4.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper.getChildAt(v2, v1);
        v2 = result;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v2);
        v2 = result;
        if (v2 == null) goto L_004c;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore(v2);
        v3 = result;
        if (v3 == null) goto L_003c;
        goto L_004c;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isUpdated -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isUpdated(v2);
        v3 = result;
        if (v3 == null) goto L_004c;
        v3 = 1;
        return v3;
        v1 = v1 + 1;
        goto L_0012;
        v1 = 0;
        return v1;
    }

    private void initAutofill() {
        v1 = this;
        // static: androidx.core.view.ViewCompat.getImportantForAutofill -> int
        result = androidx.core.view.ViewCompat.getImportantForAutofill(v1);
        v0 = result;
        if (v0 != null) goto L_001a;
        v0 = 8;
        androidx.core.view.ViewCompat.setImportantForAutofill(v1, v0);
        return;
    }

    private void initChildrenHelper() {
        v2 = this;
        v0 = new androidx.recyclerview.widget.ChildHelper();
        v1 = new androidx.recyclerview.widget.RecyclerView$5();
        v1 = /* new androidx.recyclerview.widget.RecyclerView$5(v2); */ androidx.recyclerview.widget.RecyclerView$5.<init>(v1, v2);
        v0 = /* new androidx.recyclerview.widget.ChildHelper(v1); */ androidx.recyclerview.widget.ChildHelper.<init>(v0, v1);
        v2.mChildHelper = v0; // androidx.recyclerview.widget.ChildHelper
        return;
    }

    private boolean isPreferredNextFocus(android.view.View p0, android.view.View p1, int p2) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v0 = 0;
        if (v9 == null) goto L_022c;
        if (v9 != v7) goto L_001e;
        goto L_022c;
        // virtual: androidx.recyclerview.widget.RecyclerView.findContainingItemView -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView.findContainingItemView(v7, v9);
        v1 = result;
        if (v1 != null) goto L_002c;
        return v0;
        v1 = 1;
        if (v8 != null) goto L_0034;
        return v1;
        // virtual: androidx.recyclerview.widget.RecyclerView.findContainingItemView -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView.findContainingItemView(v7, v8);
        v2 = result;
        if (v2 != null) goto L_0042;
        return v1;
        v2 = v7.mTempRect; // android.graphics.Rect
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v8);
        v3 = result;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v8);
        v4 = result;
        android.graphics.Rect.set(v2, v0, v0, v3, v4);
        v2 = v7.mTempRect2; // android.graphics.Rect
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v9);
        v3 = result;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v9);
        v4 = result;
        android.graphics.Rect.set(v2, v0, v0, v3, v4);
        v2 = v7.mTempRect; // android.graphics.Rect
        androidx.recyclerview.widget.RecyclerView.offsetDescendantRectToMyCoords(v7, v8, v2);
        v2 = v7.mTempRect2; // android.graphics.Rect
        androidx.recyclerview.widget.RecyclerView.offsetDescendantRectToMyCoords(v7, v9, v2);
        v2 = v7.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getLayoutDirection -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getLayoutDirection(v2);
        v2 = result;
        if (v2 != v1) goto L_009e;
        v2 = -1;
        goto L_00a0;
        v2 = 1;
        v3 = 0;
        v4 = v7.mTempRect; // android.graphics.Rect
        v4 = v4.left; // int
        v5 = v7.mTempRect2; // android.graphics.Rect
        v5 = v5.left; // int
        if (v4 < v5) goto L_00ca;
        v4 = v7.mTempRect; // android.graphics.Rect
        v4 = v4.right; // int
        v5 = v7.mTempRect2; // android.graphics.Rect
        v5 = v5.left; // int
        if (v4 > v5) goto L_00e2;
        v4 = v7.mTempRect; // android.graphics.Rect
        v4 = v4.right; // int
        v5 = v7.mTempRect2; // android.graphics.Rect
        v5 = v5.right; // int
        if (v4 >= v5) goto L_00e2;
        v3 = 1;
        goto L_0120;
        v4 = v7.mTempRect; // android.graphics.Rect
        v4 = v4.right; // int
        v5 = v7.mTempRect2; // android.graphics.Rect
        v5 = v5.right; // int
        if (v4 > v5) goto L_010a;
        v4 = v7.mTempRect; // android.graphics.Rect
        v4 = v4.left; // int
        v5 = v7.mTempRect2; // android.graphics.Rect
        v5 = v5.right; // int
        if (v4 < v5) goto L_0120;
        v4 = v7.mTempRect; // android.graphics.Rect
        v4 = v4.left; // int
        v5 = v7.mTempRect2; // android.graphics.Rect
        v5 = v5.left; // int
        if (v4 <= v5) goto L_0120;
        v3 = -1;
        v4 = 0;
        v5 = v7.mTempRect; // android.graphics.Rect
        v5 = v5.top; // int
        v6 = v7.mTempRect2; // android.graphics.Rect
        v6 = v6.top; // int
        if (v5 < v6) goto L_014a;
        v5 = v7.mTempRect; // android.graphics.Rect
        v5 = v5.bottom; // int
        v6 = v7.mTempRect2; // android.graphics.Rect
        v6 = v6.top; // int
        if (v5 > v6) goto L_0162;
        v5 = v7.mTempRect; // android.graphics.Rect
        v5 = v5.bottom; // int
        v6 = v7.mTempRect2; // android.graphics.Rect
        v6 = v6.bottom; // int
        if (v5 >= v6) goto L_0162;
        v4 = 1;
        goto L_01a0;
        v5 = v7.mTempRect; // android.graphics.Rect
        v5 = v5.bottom; // int
        v6 = v7.mTempRect2; // android.graphics.Rect
        v6 = v6.bottom; // int
        if (v5 > v6) goto L_018a;
        v5 = v7.mTempRect; // android.graphics.Rect
        v5 = v5.top; // int
        v6 = v7.mTempRect2; // android.graphics.Rect
        v6 = v6.bottom; // int
        if (v5 < v6) goto L_01a0;
        v5 = v7.mTempRect; // android.graphics.Rect
        v5 = v5.top; // int
        v6 = v7.mTempRect2; // android.graphics.Rect
        v6 = v6.top; // int
        if (v5 <= v6) goto L_01a0;
        v4 = -1;
        switch (v10) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v5 = "Invalid direction: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v10);
        // virtual: androidx.recyclerview.widget.RecyclerView.exceptionLabel -> java.lang.String
        result = androidx.recyclerview.widget.RecyclerView.exceptionLabel(v7);
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        if (v4 <= 0) goto L_01ea;
        v0 = 1;
        return v0;
        if (v3 <= 0) goto L_01f2;
        v0 = 1;
        return v0;
        if (v4 >= 0) goto L_01fa;
        v0 = 1;
        return v0;
        if (v3 >= 0) goto L_0202;
        v0 = 1;
        return v0;
        if (v4 > 0) goto L_0214;
        if (v4 != null) goto L_0216;
        v5 = v3 * v2;
        if (v5 < 0) goto L_0216;
        v0 = 1;
        return v0;
        if (v4 < 0) goto L_0228;
        if (v4 != null) goto L_022a;
        v5 = v3 * v2;
        if (v5 > 0) goto L_022a;
        v0 = 1;
        return v0;
        return v0;
        v0 = v0;
        v0 = v0;
        return v0;
        v0 = v0.length;
        // op_0x42
        v0 = (float) v0;
        if (v0 > 0) goto L_024c;
        if (v0 == v0) goto L_0250;
        v0 = cmpg-float(v0, v0);
        goto L_4c0258;
        v0 = new byte();
    }

    private void onPointerUp(android.view.MotionEvent p0) {
        v4 = this;
        v5 = p0;
        // virtual: android.view.MotionEvent.getActionIndex -> int
        result = android.view.MotionEvent.getActionIndex(v5);
        v0 = result;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v5, v0);
        v1 = result;
        v2 = v4.mScrollPointerId; // int
        if (v1 != v2) goto L_0062;
        if (v0 != null) goto L_0028;
        v1 = 1;
        goto L_002a;
        v1 = 0;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v5, v1);
        v2 = result;
        v4.mScrollPointerId = v2; // int
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v5, v1);
        v2 = result;
        v3 = 0.5f; // 0x3f000000
        v2 += v3;
        v2 = (int) v2;
        v4.mLastTouchX = v2; // int
        v4.mInitialTouchX = v2; // int
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v5, v1);
        v2 = result;
        v2 += v3;
        v2 = (int) v2;
        v4.mLastTouchY = v2; // int
        v4.mInitialTouchY = v2; // int
        return;
    }

    private boolean predictiveItemAnimationsEnabled() {
        v1 = this;
        v0 = v1.mItemAnimator; // androidx.recyclerview.widget.RecyclerView$ItemAnimator
        if (v0 == null) goto L_0020;
        v0 = v1.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.supportsPredictiveItemAnimations -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.supportsPredictiveItemAnimations(v0);
        v0 = result;
        if (v0 == null) goto L_0020;
        v0 = 1;
        goto L_0022;
        v0 = 0;
        return v0;
    }

    private void processAdapterUpdatesAndSetAnimationFlags() {
        v5 = this;
        v0 = v5.mDataSetHasChangedAfterLayout; // boolean
        if (v0 == null) goto L_0028;
        v0 = v5.mAdapterHelper; // androidx.recyclerview.widget.AdapterHelper
        androidx.recyclerview.widget.AdapterHelper.reset(v0);
        v0 = v5.mDispatchItemsChangedEvent; // boolean
        if (v0 == null) goto L_0028;
        v0 = v5.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        androidx.recyclerview.widget.RecyclerView$LayoutManager.onItemsChanged(v0, v5);
        // direct: androidx.recyclerview.widget.RecyclerView.predictiveItemAnimationsEnabled -> boolean
        result = androidx.recyclerview.widget.RecyclerView.predictiveItemAnimationsEnabled(v5);
        v0 = result;
        if (v0 == null) goto L_0040;
        v0 = v5.mAdapterHelper; // androidx.recyclerview.widget.AdapterHelper
        androidx.recyclerview.widget.AdapterHelper.preProcess(v0);
        goto L_004a;
        v0 = v5.mAdapterHelper; // androidx.recyclerview.widget.AdapterHelper
        androidx.recyclerview.widget.AdapterHelper.consumeUpdatesInOnePass(v0);
        v0 = v5.mItemsAddedOrRemoved; // boolean
        v1 = 0;
        v2 = 1;
        if (v0 != null) goto L_0064;
        v0 = v5.mItemsChanged; // boolean
        if (v0 == null) goto L_0060;
        goto L_0064;
        v0 = 0;
        goto L_0066;
        v0 = 1;
        v3 = v5.mState; // androidx.recyclerview.widget.RecyclerView$State
        v4 = v5.mFirstLayoutComplete; // boolean
        if (v4 == null) goto L_00ae;
        v4 = v5.mItemAnimator; // androidx.recyclerview.widget.RecyclerView$ItemAnimator
        if (v4 == null) goto L_00ae;
        v4 = v5.mDataSetHasChangedAfterLayout; // boolean
        if (v4 != null) goto L_0092;
        if (v0 != null) goto L_0092;
        v4 = v5.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v4 = v4.mRequestedSimpleAnimations; // boolean
        if (v4 == null) goto L_00ae;
        v4 = v5.mDataSetHasChangedAfterLayout; // boolean
        if (v4 == null) goto L_00aa;
        v4 = v5.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        // virtual: androidx.recyclerview.widget.RecyclerView$Adapter.hasStableIds -> boolean
        result = androidx.recyclerview.widget.RecyclerView$Adapter.hasStableIds(v4);
        v4 = result;
        if (v4 == null) goto L_00ae;
        v4 = 1;
        goto L_00b0;
        v4 = 0;
        v3.mRunSimpleAnimations = v4; // boolean
        v3 = v5.mState; // androidx.recyclerview.widget.RecyclerView$State
        v4 = v3.mRunSimpleAnimations; // boolean
        if (v4 == null) goto L_00dc;
        if (v0 == null) goto L_00dc;
        v4 = v5.mDataSetHasChangedAfterLayout; // boolean
        if (v4 != null) goto L_00dc;
        // direct: androidx.recyclerview.widget.RecyclerView.predictiveItemAnimationsEnabled -> boolean
        result = androidx.recyclerview.widget.RecyclerView.predictiveItemAnimationsEnabled(v5);
        v4 = result;
        if (v4 == null) goto L_00dc;
        v1 = 1;
        goto L_00de;
        v3.mRunPredictiveAnimations = v1; // boolean
        return;
    }

    private void pullGlows(float p0, float p1, float p2, float p3) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v0 = 0;
        v1 = 1.0f; // 0x3f800000
        v2 = 0;
        v3 = cmpg-float(v8, v2);
        if (v3 >= 0) goto L_0058;
        androidx.recyclerview.widget.RecyclerView.ensureLeftGlow(v6);
        v3 = v6.mLeftGlow; // android.widget.EdgeEffect
        v4 = -v8;
        // virtual: androidx.recyclerview.widget.RecyclerView.getWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getWidth(v6);
        v5 = result;
        v5 = (float) v5;
        v4 /= v5;
        // virtual: androidx.recyclerview.widget.RecyclerView.getHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getHeight(v6);
        v5 = result;
        v5 = (float) v5;
        v5 = v9 / v5;
        v5 = v1 - v5;
        androidx.core.widget.EdgeEffectCompat.onPull(v3, v4, v5);
        v0 = 1;
        goto L_008e;
        v3 = cmpl-float(v8, v2);
        if (v3 <= 0) goto L_008e;
        androidx.recyclerview.widget.RecyclerView.ensureRightGlow(v6);
        v3 = v6.mRightGlow; // android.widget.EdgeEffect
        // virtual: androidx.recyclerview.widget.RecyclerView.getWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getWidth(v6);
        v4 = result;
        v4 = (float) v4;
        v4 = v8 / v4;
        // virtual: androidx.recyclerview.widget.RecyclerView.getHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getHeight(v6);
        v5 = result;
        v5 = (float) v5;
        v5 = v9 / v5;
        androidx.core.widget.EdgeEffectCompat.onPull(v3, v4, v5);
        v0 = 1;
        v3 = cmpg-float(v10, v2);
        if (v3 >= 0) goto L_00c6;
        androidx.recyclerview.widget.RecyclerView.ensureTopGlow(v6);
        v1 = v6.mTopGlow; // android.widget.EdgeEffect
        v3 = -v10;
        // virtual: androidx.recyclerview.widget.RecyclerView.getHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getHeight(v6);
        v4 = result;
        v4 = (float) v4;
        v3 /= v4;
        // virtual: androidx.recyclerview.widget.RecyclerView.getWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getWidth(v6);
        v4 = result;
        v4 = (float) v4;
        v4 = v7 / v4;
        androidx.core.widget.EdgeEffectCompat.onPull(v1, v3, v4);
        v0 = 1;
        goto L_00fe;
        v3 = cmpl-float(v10, v2);
        if (v3 <= 0) goto L_00fe;
        androidx.recyclerview.widget.RecyclerView.ensureBottomGlow(v6);
        v3 = v6.mBottomGlow; // android.widget.EdgeEffect
        // virtual: androidx.recyclerview.widget.RecyclerView.getHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getHeight(v6);
        v4 = result;
        v4 = (float) v4;
        v4 = v10 / v4;
        // virtual: androidx.recyclerview.widget.RecyclerView.getWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getWidth(v6);
        v5 = result;
        v5 = (float) v5;
        v5 = v7 / v5;
        v1 -= v5;
        androidx.core.widget.EdgeEffectCompat.onPull(v3, v4, v1);
        v0 = 1;
        if (v0 != null) goto L_0112;
        v1 = cmpl-float(v8, v2);
        if (v1 != null) goto L_0112;
        v1 = cmpl-float(v10, v2);
        if (v1 == null) goto L_0118;
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v6);
        return;
    }

    private void recoverFocusFromState() {
        v7 = this;
        v0 = v7.mPreserveFocusAfterLayout; // boolean
        if (v0 == null) goto L_016e;
        v0 = v7.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        if (v0 == null) goto L_016e;
        // virtual: androidx.recyclerview.widget.RecyclerView.hasFocus -> boolean
        result = androidx.recyclerview.widget.RecyclerView.hasFocus(v7);
        v0 = result;
        if (v0 == null) goto L_016e;
        // virtual: androidx.recyclerview.widget.RecyclerView.getDescendantFocusability -> int
        result = androidx.recyclerview.widget.RecyclerView.getDescendantFocusability(v7);
        v0 = result;
        v1 = 5.510129769479473e-40f; // 0x00060000
        if (v0 == v1) goto L_016e;
        // virtual: androidx.recyclerview.widget.RecyclerView.getDescendantFocusability -> int
        result = androidx.recyclerview.widget.RecyclerView.getDescendantFocusability(v7);
        v0 = result;
        v1 = 1.8367099231598242e-40f; // 0x00020000
        if (v0 != v1) goto L_0050;
        // virtual: androidx.recyclerview.widget.RecyclerView.isFocused -> boolean
        result = androidx.recyclerview.widget.RecyclerView.isFocused(v7);
        v0 = result;
        if (v0 == null) goto L_0050;
        goto L_016e;
        // virtual: androidx.recyclerview.widget.RecyclerView.isFocused -> boolean
        result = androidx.recyclerview.widget.RecyclerView.isFocused(v7);
        v0 = result;
        if (v0 != null) goto L_00ae;
        // virtual: androidx.recyclerview.widget.RecyclerView.getFocusedChild -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView.getFocusedChild(v7);
        v0 = result;
        v1 = androidx.recyclerview.widget.RecyclerView.IGNORE_DETACHED_FOCUSED_CHILD; // static boolean
        if (v1 == null) goto L_009c;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v1 = result;
        if (v1 == null) goto L_0084;
        // virtual: android.view.View.hasFocus -> boolean
        result = android.view.View.hasFocus(v0);
        v1 = result;
        if (v1 != null) goto L_009c;
        v1 = v7.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getChildCount(v1);
        v1 = result;
        if (v1 != null) goto L_00ae;
        // virtual: androidx.recyclerview.widget.RecyclerView.requestFocus -> boolean
        result = androidx.recyclerview.widget.RecyclerView.requestFocus(v7);
        return;
        v1 = v7.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.isHidden -> boolean
        result = androidx.recyclerview.widget.ChildHelper.isHidden(v1, v0);
        v1 = result;
        if (v1 != null) goto L_00ae;
        return;
        v0 = 0;
        v1 = v7.mState; // androidx.recyclerview.widget.RecyclerView$State
        v1 = v1.mFocusedItemId; // long
        v3 = -1L;
        v5 = cmp-long(v1, v3);
        if (v5 == null) goto L_00e4;
        v1 = v7.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        // virtual: androidx.recyclerview.widget.RecyclerView$Adapter.hasStableIds -> boolean
        result = androidx.recyclerview.widget.RecyclerView$Adapter.hasStableIds(v1);
        v1 = result;
        if (v1 == null) goto L_00e4;
        v1 = v7.mState; // androidx.recyclerview.widget.RecyclerView$State
        v1 = v1.mFocusedItemId; // long
        // virtual: androidx.recyclerview.widget.RecyclerView.findViewHolderForItemId -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.findViewHolderForItemId(v7, v1, v2);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_0116;
        v2 = v7.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        v5 = v0.itemView; // android.view.View
        // virtual: androidx.recyclerview.widget.ChildHelper.isHidden -> boolean
        result = androidx.recyclerview.widget.ChildHelper.isHidden(v2, v5);
        v2 = result;
        if (v2 != null) goto L_0116;
        v2 = v0.itemView; // android.view.View
        // virtual: android.view.View.hasFocusable -> boolean
        result = android.view.View.hasFocusable(v2);
        v2 = result;
        if (v2 != null) goto L_0110;
        goto L_0116;
        v1 = v0.itemView; // android.view.View
        goto L_012e;
        v2 = v7.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getChildCount(v2);
        v2 = result;
        if (v2 <= 0) goto L_012e;
        // direct: androidx.recyclerview.widget.RecyclerView.findNextViewToFocus -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView.findNextViewToFocus(v7);
        v1 = result;
        if (v1 == null) goto L_016c;
        v2 = v7.mState; // androidx.recyclerview.widget.RecyclerView$State
        v2 = v2.mFocusedSubChildId; // int
        v5 = (long) v2;
        v2 = cmp-long(v5, v3);
        if (v2 == null) goto L_0166;
        v2 = v7.mState; // androidx.recyclerview.widget.RecyclerView$State
        v2 = v2.mFocusedSubChildId; // int
        // virtual: android.view.View.findViewById -> android.view.View
        result = android.view.View.findViewById(v1, v2);
        v2 = result;
        if (v2 == null) goto L_0166;
        // virtual: android.view.View.isFocusable -> boolean
        result = android.view.View.isFocusable(v2);
        v3 = result;
        if (v3 == null) goto L_0166;
        v1 = v2;
        // virtual: android.view.View.requestFocus -> boolean
        result = android.view.View.requestFocus(v1);
        return;
        return;
    }

    private void releaseGlows() {
        v2 = this;
        v0 = 0;
        v1 = v2.mLeftGlow; // android.widget.EdgeEffect
        if (v1 == null) goto L_0020;
        android.widget.EdgeEffect.onRelease(v1);
        v1 = v2.mLeftGlow; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v1);
        v0 = result;
        v1 = v2.mTopGlow; // android.widget.EdgeEffect
        if (v1 == null) goto L_003c;
        android.widget.EdgeEffect.onRelease(v1);
        v1 = v2.mTopGlow; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v1);
        v1 = result;
        v0 |= v1;
        v1 = v2.mRightGlow; // android.widget.EdgeEffect
        if (v1 == null) goto L_0058;
        android.widget.EdgeEffect.onRelease(v1);
        v1 = v2.mRightGlow; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v1);
        v1 = result;
        v0 |= v1;
        v1 = v2.mBottomGlow; // android.widget.EdgeEffect
        if (v1 == null) goto L_0074;
        android.widget.EdgeEffect.onRelease(v1);
        v1 = v2.mBottomGlow; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v1);
        v1 = result;
        v0 |= v1;
        if (v0 == null) goto L_007e;
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v2);
        return;
    }

    private void requestChildOnScreen(android.view.View p0, android.view.View p1) {
        v11 = this;
        v12 = p0;
        v13 = p1;
        if (v13 == null) goto L_0014;
        v0 = v13;
        goto L_0016;
        v0 = v12;
        v1 = v11.mTempRect; // android.graphics.Rect
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v0);
        v2 = result;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v0);
        v3 = result;
        v4 = 0;
        android.graphics.Rect.set(v1, v4, v4, v2, v3);
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v0);
        v1 = result;
        v2 = (v1 instanceof androidx.recyclerview.widget.RecyclerView$LayoutParams) ? 1 : 0;
        if (v2 == null) goto L_009c;
        v2 = v1;
        v2 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        v3 = v2.mInsetsDirty; // boolean
        if (v3 != null) goto L_009c;
        v3 = v2.mDecorInsets; // android.graphics.Rect
        v5 = v11.mTempRect; // android.graphics.Rect
        v6 = v5.left; // int
        v7 = v3.left; // int
        v6 -= v7;
        v5.left = v6; // int
        v5 = v11.mTempRect; // android.graphics.Rect
        v6 = v5.right; // int
        v7 = v3.right; // int
        v6 += v7;
        v5.right = v6; // int
        v5 = v11.mTempRect; // android.graphics.Rect
        v6 = v5.top; // int
        v7 = v3.top; // int
        v6 -= v7;
        v5.top = v6; // int
        v5 = v11.mTempRect; // android.graphics.Rect
        v6 = v5.bottom; // int
        v7 = v3.bottom; // int
        v6 += v7;
        v5.bottom = v6; // int
        if (v13 == null) goto L_00b4;
        v2 = v11.mTempRect; // android.graphics.Rect
        androidx.recyclerview.widget.RecyclerView.offsetDescendantRectToMyCoords(v11, v13, v2);
        v2 = v11.mTempRect; // android.graphics.Rect
        androidx.recyclerview.widget.RecyclerView.offsetRectIntoDescendantCoords(v11, v12, v2);
        v5 = v11.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v8 = v11.mTempRect; // android.graphics.Rect
        v2 = v11.mFirstLayoutComplete; // boolean
        v3 = 1;
        v9 = v2 ^ 1;
        if (v13 != null) goto L_00ce;
        v10 = 1;
        goto L_00d0;
        v10 = 0;
        v6 = v11;
        v7 = v12;
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.requestChildRectangleOnScreen(v5, v6, v7, v8, v9, v10); // boolean
        return;
    }

    private void resetFocusInfo() {
        v3 = this;
        v0 = v3.mState; // androidx.recyclerview.widget.RecyclerView$State
        v1 = -1L;
        v0.mFocusedItemId = v1; // long
        v0 = v3.mState; // androidx.recyclerview.widget.RecyclerView$State
        v1 = -1;
        v0.mFocusedItemPosition = v1; // int
        v0 = v3.mState; // androidx.recyclerview.widget.RecyclerView$State
        v0.mFocusedSubChildId = v1; // int
        return;
    }

    private void resetTouch() {
        v1 = this;
        v0 = v1.mVelocityTracker; // android.view.VelocityTracker
        if (v0 == null) goto L_0012;
        android.view.VelocityTracker.clear(v0);
        v0 = 0;
        androidx.recyclerview.widget.RecyclerView.stopNestedScroll(v1, v0);
        androidx.recyclerview.widget.RecyclerView.releaseGlows(v1);
        return;
    }

    private void saveFocusInfo() {
        v5 = this;
        v0 = 0;
        v1 = v5.mPreserveFocusAfterLayout; // boolean
        if (v1 == null) goto L_002a;
        // virtual: androidx.recyclerview.widget.RecyclerView.hasFocus -> boolean
        result = androidx.recyclerview.widget.RecyclerView.hasFocus(v5);
        v1 = result;
        if (v1 == null) goto L_002a;
        v1 = v5.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        if (v1 == null) goto L_002a;
        // virtual: androidx.recyclerview.widget.RecyclerView.getFocusedChild -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView.getFocusedChild(v5);
        v0 = result;
        if (v0 != null) goto L_0032;
        v1 = 0;
        goto L_003a;
        // virtual: androidx.recyclerview.widget.RecyclerView.findContainingViewHolder -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.findContainingViewHolder(v5, v0);
        v1 = result;
        if (v1 != null) goto L_0046;
        androidx.recyclerview.widget.RecyclerView.resetFocusInfo(v5);
        goto L_00ae;
        v2 = v5.mState; // androidx.recyclerview.widget.RecyclerView$State
        v3 = v5.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        // virtual: androidx.recyclerview.widget.RecyclerView$Adapter.hasStableIds -> boolean
        result = androidx.recyclerview.widget.RecyclerView$Adapter.hasStableIds(v3);
        v3 = result;
        if (v3 == null) goto L_0064;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.getItemId -> long
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.getItemId(v1);
        v3 = result;
        goto L_0068;
        v3 = -1L;
        v2.mFocusedItemId = v3; // long
        v2 = v5.mState; // androidx.recyclerview.widget.RecyclerView$State
        v3 = v5.mDataSetHasChangedAfterLayout; // boolean
        if (v3 == null) goto L_007c;
        v3 = -1;
        goto L_0096;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isRemoved -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isRemoved(v1);
        v3 = result;
        if (v3 == null) goto L_008e;
        v3 = v1.mOldPosition; // int
        goto L_0096;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.getAdapterPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.getAdapterPosition(v1);
        v3 = result;
        v2.mFocusedItemPosition = v3; // int
        v2 = v5.mState; // androidx.recyclerview.widget.RecyclerView$State
        v3 = v1.itemView; // android.view.View
        // direct: androidx.recyclerview.widget.RecyclerView.getDeepestFocusedViewWithId -> int
        result = androidx.recyclerview.widget.RecyclerView.getDeepestFocusedViewWithId(v5, v3);
        v3 = result;
        v2.mFocusedSubChildId = v3; // int
        return;
    }

    private void setAdapterInternal(androidx.recyclerview.widget.RecyclerView$Adapter p0, boolean p1, boolean p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v0 = v3.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        if (v0 == null) goto L_002c;
        v1 = v3.mObserver; // androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver
        androidx.recyclerview.widget.RecyclerView$Adapter.unregisterAdapterDataObserver(v0, v1);
        v0 = v3.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        androidx.recyclerview.widget.RecyclerView$Adapter.onDetachedFromRecyclerView(v0, v3);
        if (v5 == null) goto L_0034;
        if (v6 == null) goto L_003a;
        androidx.recyclerview.widget.RecyclerView.removeAndRecycleViews(v3);
        v0 = v3.mAdapterHelper; // androidx.recyclerview.widget.AdapterHelper
        androidx.recyclerview.widget.AdapterHelper.reset(v0);
        v0 = v3.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        v3.mAdapter = v4; // androidx.recyclerview.widget.RecyclerView$Adapter
        if (v4 == null) goto L_0060;
        v1 = v3.mObserver; // androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver
        androidx.recyclerview.widget.RecyclerView$Adapter.registerAdapterDataObserver(v4, v1);
        androidx.recyclerview.widget.RecyclerView$Adapter.onAttachedToRecyclerView(v4, v3);
        v1 = v3.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v1 == null) goto L_0072;
        v2 = v3.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        androidx.recyclerview.widget.RecyclerView$LayoutManager.onAdapterChanged(v1, v0, v2);
        v1 = v3.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        v2 = v3.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        androidx.recyclerview.widget.RecyclerView$Recycler.onAdapterChanged(v1, v0, v2, v5);
        v1 = v3.mState; // androidx.recyclerview.widget.RecyclerView$State
        v2 = 1;
        v1.mStructureChanged = v2; // boolean
        return;
    }

    private void stopScrollersInternal() {
        v1 = this;
        v0 = v1.mViewFlinger; // androidx.recyclerview.widget.RecyclerView$ViewFlinger
        androidx.recyclerview.widget.RecyclerView$ViewFlinger.stop(v0);
        v0 = v1.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 == null) goto L_001c;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.stopSmoothScroller(v0);
        return;
    }

     void method_31698() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        if (v3 >= 0) goto L_0024;
        androidx.recyclerview.widget.RecyclerView.ensureLeftGlow(v2);
        v0 = v2.mLeftGlow; // android.widget.EdgeEffect
        v1 = -v3;
        android.widget.EdgeEffect.onAbsorb(v0, v1);
        goto L_0038;
        if (v3 <= 0) goto L_0038;
        androidx.recyclerview.widget.RecyclerView.ensureRightGlow(v2);
        v0 = v2.mRightGlow; // android.widget.EdgeEffect
        android.widget.EdgeEffect.onAbsorb(v0, v3);
        if (v4 >= 0) goto L_0050;
        androidx.recyclerview.widget.RecyclerView.ensureTopGlow(v2);
        v0 = v2.mTopGlow; // android.widget.EdgeEffect
        v1 = -v4;
        android.widget.EdgeEffect.onAbsorb(v0, v1);
        goto L_0064;
        if (v4 <= 0) goto L_0064;
        androidx.recyclerview.widget.RecyclerView.ensureBottomGlow(v2);
        v0 = v2.mBottomGlow; // android.widget.EdgeEffect
        android.widget.EdgeEffect.onAbsorb(v0, v4);
        if (v3 != null) goto L_006c;
        if (v4 == null) goto L_0072;
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v2);
        return;
    }

    public void method_31704() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 == null) goto L_0024;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.onAddFocusables -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.onAddFocusables(v0, v1, v2, v3, v4);
        v0 = result;
        if (v0 != null) goto L_002a;
        android.view.ViewGroup.addFocusables(v1, v2, v3, v4);
        return;
    }

    public void method_31705() {
        v1 = this;
        v2 = v7;
        v0 = -1;
        androidx.recyclerview.widget.RecyclerView.addItemDecoration(v1, v2, v0);
        return;
    }

    public void method_31706() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 == null) goto L_0020;
        v1 = "Cannot add item decoration during a scroll  or layout";
        androidx.recyclerview.widget.RecyclerView$LayoutManager.assertNotInLayoutOrScroll(v0, v1);
        v0 = v2.mItemDecorations; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_0038;
        v0 = 0;
        androidx.recyclerview.widget.RecyclerView.setWillNotDraw(v2, v0);
        if (v4 >= 0) goto L_0048;
        v0 = v2.mItemDecorations; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v3);
        goto L_0052;
        v0 = v2.mItemDecorations; // java.util.ArrayList
        java.util.ArrayList.add(v0, v4, v3);
        androidx.recyclerview.widget.RecyclerView.markItemDecorInsetsDirty(v2);
        androidx.recyclerview.widget.RecyclerView.requestLayout(v2);
        return;
    }

    public void method_31707() {
        v1 = this;
        v2 = v7;
        v0 = v1.mOnChildAttachStateListeners; // java.util.List
        if (v0 != null) goto L_001e;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mOnChildAttachStateListeners = v0; // java.util.List
        v0 = v1.mOnChildAttachStateListeners; // java.util.List
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v2);
        return;
    }

    public void method_31708() {
        v1 = this;
        v2 = v7;
        v0 = v1.mOnItemTouchListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        return;
    }

    public void method_31709() {
        v1 = this;
        v2 = v7;
        v0 = v1.mScrollListeners; // java.util.List
        if (v0 != null) goto L_001e;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mScrollListeners = v0; // java.util.List
        v0 = v1.mScrollListeners; // java.util.List
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v2);
        return;
    }

     void method_31711() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = 0;
        androidx.recyclerview.widget.RecyclerView$ViewHolder.setIsRecyclable(v2, v0);
        v0 = v1.mItemAnimator; // androidx.recyclerview.widget.RecyclerView$ItemAnimator
        // virtual: androidx.recyclerview.widget.RecyclerView$ItemAnimator.animateAppearance -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ItemAnimator.animateAppearance(v0, v2, v3, v4);
        v0 = result;
        if (v0 == null) goto L_002e;
        androidx.recyclerview.widget.RecyclerView.postAnimationRunner(v1);
        return;
    }

     void method_31713() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        androidx.recyclerview.widget.RecyclerView.addAnimatingView(v1, v2);
        v0 = 0;
        androidx.recyclerview.widget.RecyclerView$ViewHolder.setIsRecyclable(v2, v0);
        v0 = v1.mItemAnimator; // androidx.recyclerview.widget.RecyclerView$ItemAnimator
        // virtual: androidx.recyclerview.widget.RecyclerView$ItemAnimator.animateDisappearance -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ItemAnimator.animateDisappearance(v0, v2, v3, v4);
        v0 = result;
        if (v0 == null) goto L_0034;
        androidx.recyclerview.widget.RecyclerView.postAnimationRunner(v1);
        return;
    }

     void method_31714() {
        v3 = this;
        v4 = v9;
        // virtual: androidx.recyclerview.widget.RecyclerView.isComputingLayout -> boolean
        result = androidx.recyclerview.widget.RecyclerView.isComputingLayout(v3);
        v0 = result;
        if (v0 != null) goto L_0082;
        if (v4 != null) goto L_0050;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Cannot call this method unless RecyclerView is computing a layout or scrolling";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: androidx.recyclerview.widget.RecyclerView.exceptionLabel -> java.lang.String
        result = androidx.recyclerview.widget.RecyclerView.exceptionLabel(v3);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: androidx.recyclerview.widget.RecyclerView.exceptionLabel -> java.lang.String
        result = androidx.recyclerview.widget.RecyclerView.exceptionLabel(v3);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        return;
    }

     void method_31715() {
        v3 = this;
        v4 = v9;
        // virtual: androidx.recyclerview.widget.RecyclerView.isComputingLayout -> boolean
        result = androidx.recyclerview.widget.RecyclerView.isComputingLayout(v3);
        v0 = result;
        if (v0 == null) goto L_005c;
        if (v4 != null) goto L_0050;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Cannot call this method while RecyclerView is computing a layout or scrolling";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: androidx.recyclerview.widget.RecyclerView.exceptionLabel -> java.lang.String
        result = androidx.recyclerview.widget.RecyclerView.exceptionLabel(v3);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalStateException();
        v0 = /* new java.lang.IllegalStateException(v4); */ java.lang.IllegalStateException.<init>(v0, v4);
        throw v0;
        v0 = v3.mDispatchScrollCounter; // int
        if (v0 <= 0) goto L_00aa;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: androidx.recyclerview.widget.RecyclerView.exceptionLabel -> java.lang.String
        result = androidx.recyclerview.widget.RecyclerView.exceptionLabel(v3);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        v1 = "RecyclerView";
        v2 = "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2, v0);
        return;
    }

     void method_31718() {
        v2 = this;
        v3 = v8;
        v0 = v2.mItemAnimator; // androidx.recyclerview.widget.RecyclerView$ItemAnimator
        if (v0 == null) goto L_002a;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.getUnmodifiedPayloads -> java.util.List
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.getUnmodifiedPayloads(v3);
        v1 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$ItemAnimator.canReuseUpdatedViewHolder -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ItemAnimator.canReuseUpdatedViewHolder(v0, v3, v1);
        v0 = result;
        if (v0 == null) goto L_0026;
        goto L_002a;
        v0 = 0;
        goto L_002c;
        v0 = 1;
        return v0;
    }

    protected void method_31722() {
        v2 = this;
        v3 = v8;
        v0 = (v3 instanceof androidx.recyclerview.widget.RecyclerView$LayoutParams) ? 1 : 0;
        if (v0 == null) goto L_002a;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = v3;
        v1 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.checkLayoutParams -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.checkLayoutParams(v0, v1);
        v0 = result;
        if (v0 == null) goto L_002a;
        v0 = 1;
        goto L_002c;
        v0 = 0;
        return v0;
    }

     void method_31724() {
        v4 = this;
        v0 = v4.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0042;
        v2 = v4.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt(v2, v1);
        v2 = result;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v2);
        v2 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore(v2);
        v3 = result;
        if (v3 != null) goto L_003c;
        androidx.recyclerview.widget.RecyclerView$ViewHolder.clearOldPosition(v2);
        v1 = v1 + 1;
        goto L_0012;
        v1 = v4.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$Recycler.clearOldPositions(v1);
        return;
    }

    public void method_31725() {
        v1 = this;
        v0 = v1.mOnChildAttachStateListeners; // java.util.List
        if (v0 == null) goto L_0012;
        java.util.List.clear(v0);
        return;
    }

    public void method_31726() {
        v1 = this;
        v0 = v1.mScrollListeners; // java.util.List
        if (v0 == null) goto L_0012;
        java.util.List.clear(v0);
        return;
    }

    public void method_31727() {
        v2 = this;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = 0;
        if (v0 != null) goto L_0010;
        return v1;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally(v0);
        v0 = result;
        if (v0 == null) goto L_002c;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = v2.mState; // androidx.recyclerview.widget.RecyclerView$State
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.computeHorizontalScrollExtent -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.computeHorizontalScrollExtent(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_31728() {
        v2 = this;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = 0;
        if (v0 != null) goto L_0010;
        return v1;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally(v0);
        v0 = result;
        if (v0 == null) goto L_002c;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = v2.mState; // androidx.recyclerview.widget.RecyclerView$State
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.computeHorizontalScrollOffset -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.computeHorizontalScrollOffset(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_31729() {
        v2 = this;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = 0;
        if (v0 != null) goto L_0010;
        return v1;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally(v0);
        v0 = result;
        if (v0 == null) goto L_002c;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = v2.mState; // androidx.recyclerview.widget.RecyclerView$State
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.computeHorizontalScrollRange -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.computeHorizontalScrollRange(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_31730() {
        v2 = this;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = 0;
        if (v0 != null) goto L_0010;
        return v1;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically(v0);
        v0 = result;
        if (v0 == null) goto L_002c;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = v2.mState; // androidx.recyclerview.widget.RecyclerView$State
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.computeVerticalScrollExtent -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.computeVerticalScrollExtent(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_31731() {
        v2 = this;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = 0;
        if (v0 != null) goto L_0010;
        return v1;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically(v0);
        v0 = result;
        if (v0 == null) goto L_002c;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = v2.mState; // androidx.recyclerview.widget.RecyclerView$State
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.computeVerticalScrollOffset -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.computeVerticalScrollOffset(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_31732() {
        v2 = this;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = 0;
        if (v0 != null) goto L_0010;
        return v1;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically(v0);
        v0 = result;
        if (v0 == null) goto L_002c;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = v2.mState; // androidx.recyclerview.widget.RecyclerView$State
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.computeVerticalScrollRange -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.computeVerticalScrollRange(v0, v1);
        v1 = result;
        return v1;
    }

     void method_31733() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = 0;
        v1 = v2.mLeftGlow; // android.widget.EdgeEffect
        if (v1 == null) goto L_003c;
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v1);
        v1 = result;
        if (v1 != null) goto L_003c;
        if (v3 <= 0) goto L_003c;
        v1 = v2.mLeftGlow; // android.widget.EdgeEffect
        android.widget.EdgeEffect.onRelease(v1);
        v1 = v2.mLeftGlow; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v1);
        v0 = result;
        v1 = v2.mRightGlow; // android.widget.EdgeEffect
        if (v1 == null) goto L_006c;
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v1);
        v1 = result;
        if (v1 != null) goto L_006c;
        if (v3 >= 0) goto L_006c;
        v1 = v2.mRightGlow; // android.widget.EdgeEffect
        android.widget.EdgeEffect.onRelease(v1);
        v1 = v2.mRightGlow; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v1);
        v1 = result;
        v0 |= v1;
        v1 = v2.mTopGlow; // android.widget.EdgeEffect
        if (v1 == null) goto L_009c;
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v1);
        v1 = result;
        if (v1 != null) goto L_009c;
        if (v4 <= 0) goto L_009c;
        v1 = v2.mTopGlow; // android.widget.EdgeEffect
        android.widget.EdgeEffect.onRelease(v1);
        v1 = v2.mTopGlow; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v1);
        v1 = result;
        v0 |= v1;
        v1 = v2.mBottomGlow; // android.widget.EdgeEffect
        if (v1 == null) goto L_00cc;
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v1);
        v1 = result;
        if (v1 != null) goto L_00cc;
        if (v4 >= 0) goto L_00cc;
        v1 = v2.mBottomGlow; // android.widget.EdgeEffect
        android.widget.EdgeEffect.onRelease(v1);
        v1 = v2.mBottomGlow; // android.widget.EdgeEffect
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v1);
        v1 = result;
        v0 |= v1;
        if (v0 == null) goto L_00d6;
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v2);
        return;
    }

     void method_31734() {
        v3 = this;
        v0 = v3.mFirstLayoutComplete; // boolean
        v1 = "RV FullInvalidate";
        if (v0 == null) goto L_00d6;
        v0 = v3.mDataSetHasChangedAfterLayout; // boolean
        if (v0 == null) goto L_001c;
        goto L_00d6;
        v0 = v3.mAdapterHelper; // androidx.recyclerview.widget.AdapterHelper
        // virtual: androidx.recyclerview.widget.AdapterHelper.hasPendingUpdates -> boolean
        result = androidx.recyclerview.widget.AdapterHelper.hasPendingUpdates(v0);
        v0 = result;
        if (v0 != null) goto L_002e;
        return;
        v0 = v3.mAdapterHelper; // androidx.recyclerview.widget.AdapterHelper
        v2 = 4;
        // virtual: androidx.recyclerview.widget.AdapterHelper.hasAnyUpdateTypes -> boolean
        result = androidx.recyclerview.widget.AdapterHelper.hasAnyUpdateTypes(v0, v2);
        v0 = result;
        if (v0 == null) goto L_00b2;
        v0 = v3.mAdapterHelper; // androidx.recyclerview.widget.AdapterHelper
        v2 = 11;
        // virtual: androidx.recyclerview.widget.AdapterHelper.hasAnyUpdateTypes -> boolean
        result = androidx.recyclerview.widget.AdapterHelper.hasAnyUpdateTypes(v0, v2);
        v0 = result;
        if (v0 != null) goto L_00b2;
        v0 = "RV PartialInvalidate";
        androidx.core.os.TraceCompat.beginSection(v0);
        androidx.recyclerview.widget.RecyclerView.startInterceptRequestLayout(v3);
        androidx.recyclerview.widget.RecyclerView.onEnterLayoutOrScroll(v3);
        v0 = v3.mAdapterHelper; // androidx.recyclerview.widget.AdapterHelper
        androidx.recyclerview.widget.AdapterHelper.preProcess(v0);
        v0 = v3.mLayoutWasDefered; // boolean
        if (v0 != null) goto L_009c;
        // direct: androidx.recyclerview.widget.RecyclerView.hasUpdatedView -> boolean
        result = androidx.recyclerview.widget.RecyclerView.hasUpdatedView(v3);
        v0 = result;
        if (v0 == null) goto L_0092;
        androidx.recyclerview.widget.RecyclerView.dispatchLayout(v3);
        goto L_009c;
        v0 = v3.mAdapterHelper; // androidx.recyclerview.widget.AdapterHelper
        androidx.recyclerview.widget.AdapterHelper.consumePostponedUpdates(v0);
        v0 = 1;
        androidx.recyclerview.widget.RecyclerView.stopInterceptRequestLayout(v3, v0);
        androidx.recyclerview.widget.RecyclerView.onExitLayoutOrScroll(v3);
        androidx.core.os.TraceCompat.endSection();
        goto L_00d4;
        v0 = v3.mAdapterHelper; // androidx.recyclerview.widget.AdapterHelper
        // virtual: androidx.recyclerview.widget.AdapterHelper.hasPendingUpdates -> boolean
        result = androidx.recyclerview.widget.AdapterHelper.hasPendingUpdates(v0);
        v0 = result;
        if (v0 == null) goto L_00d4;
        androidx.core.os.TraceCompat.beginSection(v1);
        androidx.recyclerview.widget.RecyclerView.dispatchLayout(v3);
        androidx.core.os.TraceCompat.endSection();
        return;
        androidx.core.os.TraceCompat.beginSection(v1);
        androidx.recyclerview.widget.RecyclerView.dispatchLayout(v3);
        androidx.core.os.TraceCompat.endSection();
        return;
    }

     void method_31736() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingLeft -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingLeft(v3);
        v0 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingRight -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingRight(v3);
        v1 = result;
        v0 += v1;
        // static: androidx.core.view.ViewCompat.getMinimumWidth -> int
        result = androidx.core.view.ViewCompat.getMinimumWidth(v3);
        v1 = result;
        // static: androidx.recyclerview.widget.RecyclerView$LayoutManager.chooseSize -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.chooseSize(v4, v0, v1);
        v0 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingTop -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingTop(v3);
        v1 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingBottom -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingBottom(v3);
        v2 = result;
        v1 += v2;
        // static: androidx.core.view.ViewCompat.getMinimumHeight -> int
        result = androidx.core.view.ViewCompat.getMinimumHeight(v3);
        v2 = result;
        // static: androidx.recyclerview.widget.RecyclerView$LayoutManager.chooseSize -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.chooseSize(v5, v1, v2);
        v1 = result;
        androidx.recyclerview.widget.RecyclerView.setMeasuredDimension(v3, v0, v1);
        return;
    }

     void method_31739() {
        v4 = this;
        v5 = v10;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v5);
        v0 = result;
        androidx.recyclerview.widget.RecyclerView.onChildAttachedToWindow(v4, v5);
        v1 = v4.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        if (v1 == null) goto L_0028;
        if (v0 == null) goto L_0028;
        androidx.recyclerview.widget.RecyclerView$Adapter.onViewAttachedToWindow(v1, v0);
        v1 = v4.mOnChildAttachStateListeners; // java.util.List
        if (v1 == null) goto L_005c;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v1);
        v1 = result;
        v2 = v1 + -1;
        if (v2 < 0) goto L_005c;
        v3 = v4.mOnChildAttachStateListeners; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v3, v2);
        v3 = result;
        v3 = (androidx.recyclerview.widget.RecyclerView$OnChildAttachStateChangeListener) v0;
        androidx.recyclerview.widget.RecyclerView$OnChildAttachStateChangeListener.onChildViewAttachedToWindow(v3, v5);
        v2 = v2 + -1;
        goto L_003c;
        return;
    }

     void method_31740() {
        v4 = this;
        v5 = v10;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v5);
        v0 = result;
        androidx.recyclerview.widget.RecyclerView.onChildDetachedFromWindow(v4, v5);
        v1 = v4.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        if (v1 == null) goto L_0028;
        if (v0 == null) goto L_0028;
        androidx.recyclerview.widget.RecyclerView$Adapter.onViewDetachedFromWindow(v1, v0);
        v1 = v4.mOnChildAttachStateListeners; // java.util.List
        if (v1 == null) goto L_005c;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v1);
        v1 = result;
        v2 = v1 + -1;
        if (v2 < 0) goto L_005c;
        v3 = v4.mOnChildAttachStateListeners; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v3, v2);
        v3 = result;
        v3 = (androidx.recyclerview.widget.RecyclerView$OnChildAttachStateChangeListener) v0;
        androidx.recyclerview.widget.RecyclerView$OnChildAttachStateChangeListener.onChildViewDetachedFromWindow(v3, v5);
        v2 = v2 + -1;
        goto L_003c;
        return;
    }

     void method_31743() {
        v2 = this;
        v0 = v2.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        v1 = "RecyclerView";
        if (v0 != null) goto L_0020;
        v0 = "No adapter attached; skipping layout";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0);
        return;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 != null) goto L_0036;
        v0 = "No layout manager attached; skipping layout";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0);
        return;
        v0 = v2.mState; // androidx.recyclerview.widget.RecyclerView$State
        v1 = 0;
        v0.mIsMeasuring = v1; // boolean
        v0 = v2.mState; // androidx.recyclerview.widget.RecyclerView$State
        v0 = v0.mLayoutStep; // int
        v1 = 1;
        if (v0 != v1) goto L_0066;
        androidx.recyclerview.widget.RecyclerView.dispatchLayoutStep1(v2);
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        androidx.recyclerview.widget.RecyclerView$LayoutManager.setExactMeasureSpecsFrom(v0, v2);
        androidx.recyclerview.widget.RecyclerView.dispatchLayoutStep2(v2);
        goto L_00c4;
        v0 = v2.mAdapterHelper; // androidx.recyclerview.widget.AdapterHelper
        // virtual: androidx.recyclerview.widget.AdapterHelper.hasUpdates -> boolean
        result = androidx.recyclerview.widget.AdapterHelper.hasUpdates(v0);
        v0 = result;
        if (v0 != null) goto L_00b4;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getWidth -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getWidth(v0);
        v0 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getWidth(v2);
        v1 = result;
        if (v0 != v1) goto L_00b4;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getHeight -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getHeight(v0);
        v0 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getHeight(v2);
        v1 = result;
        if (v0 == v1) goto L_00a8;
        goto L_00b4;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        androidx.recyclerview.widget.RecyclerView$LayoutManager.setExactMeasureSpecsFrom(v0, v2);
        goto L_00c4;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        androidx.recyclerview.widget.RecyclerView$LayoutManager.setExactMeasureSpecsFrom(v0, v2);
        androidx.recyclerview.widget.RecyclerView.dispatchLayoutStep2(v2);
        androidx.recyclerview.widget.RecyclerView.dispatchLayoutStep3(v2);
        return;
    }

    public void method_31747() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        // direct: androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper -> androidx.core.view.NestedScrollingChildHelper
        result = androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper(v1);
        v0 = result;
        // virtual: androidx.core.view.NestedScrollingChildHelper.dispatchNestedFling -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.dispatchNestedFling(v0, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public void method_31748() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // direct: androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper -> androidx.core.view.NestedScrollingChildHelper
        result = androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper(v1);
        v0 = result;
        // virtual: androidx.core.view.NestedScrollingChildHelper.dispatchNestedPreFling -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.dispatchNestedPreFling(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public void method_31749() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        // direct: androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper -> androidx.core.view.NestedScrollingChildHelper
        result = androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper(v1);
        v0 = result;
        // virtual: androidx.core.view.NestedScrollingChildHelper.dispatchNestedPreScroll -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.dispatchNestedPreScroll(v0, v2, v3, v4, v5);
        v0 = result;
        return v0;
    }

    public void method_31750() {
        v6 = this;
        v7 = v16;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        // direct: androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper -> androidx.core.view.NestedScrollingChildHelper
        result = androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper(v6);
        v0 = result;
        v1 = v7;
        v2 = v8;
        v3 = v9;
        v4 = v10;
        v5 = v11;
        result = androidx.core.view.NestedScrollingChildHelper.dispatchNestedPreScroll(v0, v1, v2, v3, v4, v5); // boolean
        v0 = result;
        return v0;
    }

    public void method_31751() {
        v6 = this;
        v7 = v16;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        // direct: androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper -> androidx.core.view.NestedScrollingChildHelper
        result = androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper(v6);
        v0 = result;
        v1 = v7;
        v2 = v8;
        v3 = v9;
        v4 = v10;
        v5 = v11;
        result = androidx.core.view.NestedScrollingChildHelper.dispatchNestedScroll(v0, v1, v2, v3, v4, v5); // boolean
        v0 = result;
        return v0;
    }

    public void method_31752() {
        v7 = this;
        v8 = v18;
        v9 = v19;
        v10 = v20;
        v11 = v21;
        v12 = v22;
        v13 = v23;
        // direct: androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper -> androidx.core.view.NestedScrollingChildHelper
        result = androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper(v7);
        v0 = result;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        result = androidx.core.view.NestedScrollingChildHelper.dispatchNestedScroll(v0, v1, v2, v3, v4, v5, v6); // boolean
        v0 = result;
        return v0;
    }

     void method_31755() {
        v2 = this;
        v3 = v8;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 == null) goto L_0016;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.onScrollStateChanged(v0, v3);
        androidx.recyclerview.widget.RecyclerView.onScrollStateChanged(v2, v3);
        v0 = v2.mScrollListener; // androidx.recyclerview.widget.RecyclerView$OnScrollListener
        if (v0 == null) goto L_002a;
        androidx.recyclerview.widget.RecyclerView$OnScrollListener.onScrollStateChanged(v0, v2, v3);
        v0 = v2.mScrollListeners; // java.util.List
        if (v0 == null) goto L_005e;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_005e;
        v1 = v2.mScrollListeners; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v1, v0);
        v1 = result;
        v1 = (androidx.recyclerview.widget.RecyclerView$OnScrollListener) v0;
        androidx.recyclerview.widget.RecyclerView$OnScrollListener.onScrollStateChanged(v1, v2, v3);
        v0 = v0 + -1;
        goto L_003e;
        return;
    }

     void method_31756() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        v0 = v4.mDispatchScrollCounter; // int
        v0 = v0 + 1;
        v4.mDispatchScrollCounter = v0; // int
        // virtual: androidx.recyclerview.widget.RecyclerView.getScrollX -> int
        result = androidx.recyclerview.widget.RecyclerView.getScrollX(v4);
        v0 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getScrollY -> int
        result = androidx.recyclerview.widget.RecyclerView.getScrollY(v4);
        v1 = result;
        androidx.recyclerview.widget.RecyclerView.onScrollChanged(v4, v0, v1, v0, v1);
        androidx.recyclerview.widget.RecyclerView.onScrolled(v4, v5, v6);
        v2 = v4.mScrollListener; // androidx.recyclerview.widget.RecyclerView$OnScrollListener
        if (v2 == null) goto L_0042;
        androidx.recyclerview.widget.RecyclerView$OnScrollListener.onScrolled(v2, v4, v5, v6);
        v2 = v4.mScrollListeners; // java.util.List
        if (v2 == null) goto L_0076;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v2);
        v2 = result;
        v2 = v2 + -1;
        if (v2 < 0) goto L_0076;
        v3 = v4.mScrollListeners; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v3, v2);
        v3 = result;
        v3 = (androidx.recyclerview.widget.RecyclerView$OnScrollListener) v0;
        androidx.recyclerview.widget.RecyclerView$OnScrollListener.onScrolled(v3, v4, v5, v6);
        v2 = v2 + -1;
        goto L_0056;
        v2 = v4.mDispatchScrollCounter; // int
        v2 = v2 + -1;
        v4.mDispatchScrollCounter = v2; // int
        return;
    }

     void method_31757() {
        v5 = this;
        v0 = v5.mPendingAccessibilityImportanceChange; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_0064;
        v1 = v5.mPendingAccessibilityImportanceChange; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v1, v0);
        v1 = result;
        v1 = (androidx.recyclerview.widget.RecyclerView$ViewHolder) v0;
        v2 = v1.itemView; // android.view.View
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v2);
        v2 = result;
        if (v2 != v5) goto L_005e;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore(v1);
        v2 = result;
        if (v2 == null) goto L_0046;
        goto L_005e;
        v2 = v1.mPendingAccessibilityState; // int
        v3 = -1;
        if (v2 == v3) goto L_005e;
        v4 = v1.itemView; // android.view.View
        androidx.core.view.ViewCompat.setImportantForAccessibility(v4, v2);
        v1.mPendingAccessibilityState = v3; // int
        v0 = v0 + -1;
        goto L_0014;
        v0 = v5.mPendingAccessibilityImportanceChange; // java.util.List
        java.util.List.clear(v0);
        return;
    }

    protected void method_31758() {
        v0 = this;
        v1 = v6;
        androidx.recyclerview.widget.RecyclerView.dispatchThawSelfOnly(v0, v1);
        return;
    }

    protected void method_31759() {
        v0 = this;
        v1 = v6;
        androidx.recyclerview.widget.RecyclerView.dispatchFreezeSelfOnly(v0, v1);
        return;
    }

    public void method_31761() {
        v9 = this;
        v10 = v15;
        android.view.ViewGroup.draw(v9, v10);
        v0 = v9.mItemDecorations; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0040;
        v2 = v9.mItemDecorations; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.recyclerview.widget.RecyclerView$ItemDecoration) v0;
        v3 = v9.mState; // androidx.recyclerview.widget.RecyclerView$State
        androidx.recyclerview.widget.RecyclerView$ItemDecoration.onDrawOver(v2, v10, v9, v3);
        v1 = v1 + 1;
        goto L_001c;
        v1 = 0;
        v2 = v9.mLeftGlow; // android.widget.EdgeEffect
        v3 = 1;
        v4 = 0;
        if (v2 == null) goto L_00b8;
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v2);
        v2 = result;
        if (v2 != null) goto L_00b8;
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v10);
        v2 = result;
        v5 = v9.mClipToPadding; // boolean
        if (v5 == null) goto L_0074;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingBottom -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingBottom(v9);
        v5 = result;
        goto L_0076;
        v5 = 0;
        v6 = 270.0f; // 0x43870000
        android.graphics.Canvas.rotate(v10, v6);
        // virtual: androidx.recyclerview.widget.RecyclerView.getHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getHeight(v9);
        v6 = result;
        v6 = -v6;
        v6 += v5;
        v6 = (float) v6;
        v7 = 0;
        android.graphics.Canvas.translate(v10, v6, v7);
        v6 = v9.mLeftGlow; // android.widget.EdgeEffect
        if (v6 == null) goto L_00ae;
        // virtual: android.widget.EdgeEffect.draw -> boolean
        result = android.widget.EdgeEffect.draw(v6, v10);
        v6 = result;
        if (v6 == null) goto L_00ae;
        v6 = 1;
        goto L_00b0;
        v6 = 0;
        v1 = v6;
        android.graphics.Canvas.restoreToCount(v10, v2);
        v2 = v9.mTopGlow; // android.widget.EdgeEffect
        if (v2 == null) goto L_0118;
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v2);
        v2 = result;
        if (v2 != null) goto L_0118;
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v10);
        v2 = result;
        v5 = v9.mClipToPadding; // boolean
        if (v5 == null) goto L_00f6;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingLeft -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingLeft(v9);
        v5 = result;
        v5 = (float) v5;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingTop -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingTop(v9);
        v6 = result;
        v6 = (float) v6;
        android.graphics.Canvas.translate(v10, v5, v6);
        v5 = v9.mTopGlow; // android.widget.EdgeEffect
        if (v5 == null) goto L_010e;
        // virtual: android.widget.EdgeEffect.draw -> boolean
        result = android.widget.EdgeEffect.draw(v5, v10);
        v5 = result;
        if (v5 == null) goto L_010e;
        v5 = 1;
        goto L_0110;
        v5 = 0;
        v1 |= v5;
        android.graphics.Canvas.restoreToCount(v10, v2);
        v2 = v9.mRightGlow; // android.widget.EdgeEffect
        if (v2 == null) goto L_018a;
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v2);
        v2 = result;
        if (v2 != null) goto L_018a;
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v10);
        v2 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getWidth(v9);
        v5 = result;
        v6 = v9.mClipToPadding; // boolean
        if (v6 == null) goto L_014e;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingTop -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingTop(v9);
        v6 = result;
        goto L_0150;
        v6 = 0;
        v7 = 90.0f; // 0x42b40000
        android.graphics.Canvas.rotate(v10, v7);
        v7 = -v6;
        v7 = (float) v7;
        v8 = -v5;
        v8 = (float) v8;
        android.graphics.Canvas.translate(v10, v7, v8);
        v7 = v9.mRightGlow; // android.widget.EdgeEffect
        if (v7 == null) goto L_0180;
        // virtual: android.widget.EdgeEffect.draw -> boolean
        result = android.widget.EdgeEffect.draw(v7, v10);
        v7 = result;
        if (v7 == null) goto L_0180;
        v7 = 1;
        goto L_0182;
        v7 = 0;
        v1 |= v7;
        android.graphics.Canvas.restoreToCount(v10, v2);
        v2 = v9.mBottomGlow; // android.widget.EdgeEffect
        if (v2 == null) goto L_022a;
        // virtual: android.widget.EdgeEffect.isFinished -> boolean
        result = android.widget.EdgeEffect.isFinished(v2);
        v2 = result;
        if (v2 != null) goto L_022a;
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v10);
        v2 = result;
        v5 = 180.0f; // 0x43340000
        android.graphics.Canvas.rotate(v10, v5);
        v5 = v9.mClipToPadding; // boolean
        if (v5 == null) goto L_01ec;
        // virtual: androidx.recyclerview.widget.RecyclerView.getWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getWidth(v9);
        v5 = result;
        v5 = -v5;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingRight -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingRight(v9);
        v6 = result;
        v5 += v6;
        v5 = (float) v5;
        // virtual: androidx.recyclerview.widget.RecyclerView.getHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getHeight(v9);
        v6 = result;
        v6 = -v6;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingBottom -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingBottom(v9);
        v7 = result;
        v6 += v7;
        v6 = (float) v6;
        android.graphics.Canvas.translate(v10, v5, v6);
        goto L_020a;
        // virtual: androidx.recyclerview.widget.RecyclerView.getWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getWidth(v9);
        v5 = result;
        v5 = -v5;
        v5 = (float) v5;
        // virtual: androidx.recyclerview.widget.RecyclerView.getHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getHeight(v9);
        v6 = result;
        v6 = -v6;
        v6 = (float) v6;
        android.graphics.Canvas.translate(v10, v5, v6);
        v5 = v9.mBottomGlow; // android.widget.EdgeEffect
        if (v5 == null) goto L_0220;
        // virtual: android.widget.EdgeEffect.draw -> boolean
        result = android.widget.EdgeEffect.draw(v5, v10);
        v5 = result;
        if (v5 == null) goto L_0220;
        goto L_0222;
        v3 = 0;
        v1 |= v3;
        android.graphics.Canvas.restoreToCount(v10, v2);
        if (v1 != null) goto L_0258;
        v2 = v9.mItemAnimator; // androidx.recyclerview.widget.RecyclerView$ItemAnimator
        if (v2 == null) goto L_0258;
        v2 = v9.mItemDecorations; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        if (v2 <= 0) goto L_0258;
        v2 = v9.mItemAnimator; // androidx.recyclerview.widget.RecyclerView$ItemAnimator
        // virtual: androidx.recyclerview.widget.RecyclerView$ItemAnimator.isRunning -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ItemAnimator.isRunning(v2);
        v2 = result;
        if (v2 == null) goto L_0258;
        v1 = 1;
        if (v1 == null) goto L_0262;
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v9);
        return;
    }

    public void method_31762() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v0;
        // super: android.view.ViewGroup.drawChild -> boolean
        result = android.view.ViewGroup.drawChild(v1, v2, v3, v4, v5);
        v0 = result;
        return v0;
    }

     void method_31763() {
        v4 = this;
        v0 = v4.mBottomGlow; // android.widget.EdgeEffect
        if (v0 == null) goto L_000e;
        return;
        v0 = v4.mEdgeEffectFactory; // androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory
        v1 = 3;
        // virtual: androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory.createEdgeEffect -> android.widget.EdgeEffect
        result = androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory.createEdgeEffect(v0, v4, v1);
        v0 = result;
        v4.mBottomGlow = v0; // android.widget.EdgeEffect
        v1 = v4.mClipToPadding; // boolean
        if (v1 == null) goto L_0068;
        // virtual: androidx.recyclerview.widget.RecyclerView.getMeasuredWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getMeasuredWidth(v4);
        v1 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingLeft -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingLeft(v4);
        v2 = result;
        v1 -= v2;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingRight -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingRight(v4);
        v2 = result;
        v1 -= v2;
        // virtual: androidx.recyclerview.widget.RecyclerView.getMeasuredHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getMeasuredHeight(v4);
        v2 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingTop -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingTop(v4);
        v3 = result;
        v2 -= v3;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingBottom -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingBottom(v4);
        v3 = result;
        v2 -= v3;
        android.widget.EdgeEffect.setSize(v0, v1, v2);
        goto L_007e;
        // virtual: androidx.recyclerview.widget.RecyclerView.getMeasuredWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getMeasuredWidth(v4);
        v1 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getMeasuredHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getMeasuredHeight(v4);
        v2 = result;
        android.widget.EdgeEffect.setSize(v0, v1, v2);
        return;
    }

     void method_31764() {
        v4 = this;
        v0 = v4.mLeftGlow; // android.widget.EdgeEffect
        if (v0 == null) goto L_000e;
        return;
        v0 = v4.mEdgeEffectFactory; // androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory
        v1 = 0;
        // virtual: androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory.createEdgeEffect -> android.widget.EdgeEffect
        result = androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory.createEdgeEffect(v0, v4, v1);
        v0 = result;
        v4.mLeftGlow = v0; // android.widget.EdgeEffect
        v1 = v4.mClipToPadding; // boolean
        if (v1 == null) goto L_0068;
        // virtual: androidx.recyclerview.widget.RecyclerView.getMeasuredHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getMeasuredHeight(v4);
        v1 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingTop -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingTop(v4);
        v2 = result;
        v1 -= v2;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingBottom -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingBottom(v4);
        v2 = result;
        v1 -= v2;
        // virtual: androidx.recyclerview.widget.RecyclerView.getMeasuredWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getMeasuredWidth(v4);
        v2 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingLeft -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingLeft(v4);
        v3 = result;
        v2 -= v3;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingRight -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingRight(v4);
        v3 = result;
        v2 -= v3;
        android.widget.EdgeEffect.setSize(v0, v1, v2);
        goto L_007e;
        // virtual: androidx.recyclerview.widget.RecyclerView.getMeasuredHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getMeasuredHeight(v4);
        v1 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getMeasuredWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getMeasuredWidth(v4);
        v2 = result;
        android.widget.EdgeEffect.setSize(v0, v1, v2);
        return;
    }

     void method_31765() {
        v4 = this;
        v0 = v4.mRightGlow; // android.widget.EdgeEffect
        if (v0 == null) goto L_000e;
        return;
        v0 = v4.mEdgeEffectFactory; // androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory
        v1 = 2;
        // virtual: androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory.createEdgeEffect -> android.widget.EdgeEffect
        result = androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory.createEdgeEffect(v0, v4, v1);
        v0 = result;
        v4.mRightGlow = v0; // android.widget.EdgeEffect
        v1 = v4.mClipToPadding; // boolean
        if (v1 == null) goto L_0068;
        // virtual: androidx.recyclerview.widget.RecyclerView.getMeasuredHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getMeasuredHeight(v4);
        v1 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingTop -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingTop(v4);
        v2 = result;
        v1 -= v2;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingBottom -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingBottom(v4);
        v2 = result;
        v1 -= v2;
        // virtual: androidx.recyclerview.widget.RecyclerView.getMeasuredWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getMeasuredWidth(v4);
        v2 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingLeft -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingLeft(v4);
        v3 = result;
        v2 -= v3;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingRight -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingRight(v4);
        v3 = result;
        v2 -= v3;
        android.widget.EdgeEffect.setSize(v0, v1, v2);
        goto L_007e;
        // virtual: androidx.recyclerview.widget.RecyclerView.getMeasuredHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getMeasuredHeight(v4);
        v1 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getMeasuredWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getMeasuredWidth(v4);
        v2 = result;
        android.widget.EdgeEffect.setSize(v0, v1, v2);
        return;
    }

     void method_31766() {
        v4 = this;
        v0 = v4.mTopGlow; // android.widget.EdgeEffect
        if (v0 == null) goto L_000e;
        return;
        v0 = v4.mEdgeEffectFactory; // androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory
        v1 = 1;
        // virtual: androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory.createEdgeEffect -> android.widget.EdgeEffect
        result = androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory.createEdgeEffect(v0, v4, v1);
        v0 = result;
        v4.mTopGlow = v0; // android.widget.EdgeEffect
        v1 = v4.mClipToPadding; // boolean
        if (v1 == null) goto L_0068;
        // virtual: androidx.recyclerview.widget.RecyclerView.getMeasuredWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getMeasuredWidth(v4);
        v1 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingLeft -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingLeft(v4);
        v2 = result;
        v1 -= v2;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingRight -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingRight(v4);
        v2 = result;
        v1 -= v2;
        // virtual: androidx.recyclerview.widget.RecyclerView.getMeasuredHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getMeasuredHeight(v4);
        v2 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingTop -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingTop(v4);
        v3 = result;
        v2 -= v3;
        // virtual: androidx.recyclerview.widget.RecyclerView.getPaddingBottom -> int
        result = androidx.recyclerview.widget.RecyclerView.getPaddingBottom(v4);
        v3 = result;
        v2 -= v3;
        android.widget.EdgeEffect.setSize(v0, v1, v2);
        goto L_007e;
        // virtual: androidx.recyclerview.widget.RecyclerView.getMeasuredWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getMeasuredWidth(v4);
        v1 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getMeasuredHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getMeasuredHeight(v4);
        v2 = result;
        android.widget.EdgeEffect.setSize(v0, v1, v2);
        return;
    }

     void method_31767() {
        v2 = this;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = " ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // super: android.view.ViewGroup.toString -> java.lang.String
        result = android.view.ViewGroup.toString(v2);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ", adapter:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ", layout:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = ", context:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: androidx.recyclerview.widget.RecyclerView.getContext -> android.content.Context
        result = androidx.recyclerview.widget.RecyclerView.getContext(v2);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        return v0;
    }

    final void method_31768() {
        v3 = this;
        v4 = v9;
        // virtual: androidx.recyclerview.widget.RecyclerView.getScrollState -> int
        result = androidx.recyclerview.widget.RecyclerView.getScrollState(v3);
        v0 = result;
        v1 = 2;
        if (v0 != v1) goto L_004c;
        v0 = v3.mViewFlinger; // androidx.recyclerview.widget.RecyclerView$ViewFlinger
        v0 = v0.mScroller; // android.widget.OverScroller
        // virtual: android.widget.OverScroller.getFinalX -> int
        result = android.widget.OverScroller.getFinalX(v0);
        v1 = result;
        // virtual: android.widget.OverScroller.getCurrX -> int
        result = android.widget.OverScroller.getCurrX(v0);
        v2 = result;
        v1 -= v2;
        v4.mRemainingScrollHorizontal = v1; // int
        // virtual: android.widget.OverScroller.getFinalY -> int
        result = android.widget.OverScroller.getFinalY(v0);
        v1 = result;
        // virtual: android.widget.OverScroller.getCurrY -> int
        result = android.widget.OverScroller.getCurrY(v0);
        v2 = result;
        v1 -= v2;
        v4.mRemainingScrollVertical = v1; // int
        goto L_0056;
        v0 = 0;
        v4.mRemainingScrollHorizontal = v0; // int
        v4.mRemainingScrollVertical = v0; // int
        return;
    }

    public void method_31769() {
        v6 = this;
        v7 = v13;
        v8 = v14;
        v0 = v6.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getChildCount(v0);
        v0 = result;
        v1 = v0 + -1;
        if (v1 < 0) goto L_0094;
        v2 = v6.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper.getChildAt(v2, v1);
        v2 = result;
        // virtual: android.view.View.getTranslationX -> float
        result = android.view.View.getTranslationX(v2);
        v3 = result;
        // virtual: android.view.View.getTranslationY -> float
        result = android.view.View.getTranslationY(v2);
        v4 = result;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v2);
        v5 = result;
        v5 = (float) v5;
        v5 += v3;
        v5 = cmpl-float(v7, v5);
        if (v5 < 0) goto L_008e;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v2);
        v5 = result;
        v5 = (float) v5;
        v5 += v3;
        v5 = cmpg-float(v7, v5);
        if (v5 > 0) goto L_008e;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v2);
        v5 = result;
        v5 = (float) v5;
        v5 += v4;
        v5 = cmpl-float(v8, v5);
        if (v5 < 0) goto L_008e;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v2);
        v5 = result;
        v5 = (float) v5;
        v5 += v4;
        v5 = cmpg-float(v8, v5);
        if (v5 > 0) goto L_008e;
        return v2;
        v1 = v1 + -1;
        goto L_001c;
        v1 = 0;
        return v1;
    }

    public void method_31770() {
        v2 = this;
        v3 = v8;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v3);
        v0 = result;
        if (v0 == null) goto L_0030;
        if (v0 == v2) goto L_0030;
        v1 = (v0 instanceof android.view.View) ? 1 : 0;
        if (v1 == null) goto L_0030;
        v3 = v0;
        v3 = (android.view.View) v0;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v3);
        v0 = result;
        goto L_0010;
        if (v0 != v2) goto L_0038;
        v1 = v3;
        goto L_003a;
        v1 = 0;
        return v1;
    }

    public void method_31771() {
        v2 = this;
        v3 = v8;
        // virtual: androidx.recyclerview.widget.RecyclerView.findContainingItemView -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView.findContainingItemView(v2, v3);
        v0 = result;
        if (v0 != null) goto L_0018;
        v1 = 0;
        goto L_0020;
        // virtual: androidx.recyclerview.widget.RecyclerView.getChildViewHolder -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolder(v2, v0);
        v1 = result;
        return v1;
    }

    public void method_31775() {
        v6 = this;
        v7 = v12;
        v0 = v6.mDataSetHasChangedAfterLayout; // boolean
        if (v0 == null) goto L_0014;
        v0 = 0;
        return v0;
        v0 = v6.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount(v0);
        v0 = result;
        v1 = 0;
        v2 = 0;
        if (v2 >= v0) goto L_0078;
        v3 = v6.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt(v3, v2);
        v3 = result;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v3);
        v3 = result;
        if (v3 == null) goto L_0072;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isRemoved -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isRemoved(v3);
        v4 = result;
        if (v4 != null) goto L_0072;
        // virtual: androidx.recyclerview.widget.RecyclerView.getAdapterPositionFor -> int
        result = androidx.recyclerview.widget.RecyclerView.getAdapterPositionFor(v6, v3);
        v4 = result;
        if (v4 != v7) goto L_0072;
        v4 = v6.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        v5 = v3.itemView; // android.view.View
        // virtual: androidx.recyclerview.widget.ChildHelper.isHidden -> boolean
        result = androidx.recyclerview.widget.ChildHelper.isHidden(v4, v5);
        v4 = result;
        if (v4 == null) goto L_0070;
        v1 = v3;
        goto L_0072;
        return v3;
        v2 = v2 + 1;
        goto L_0024;
        return v1;
    }

    public void method_31776() {
        v7 = this;
        v8 = v0;
        v0 = v7.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        if (v0 == null) goto L_0088;
        // virtual: androidx.recyclerview.widget.RecyclerView$Adapter.hasStableIds -> boolean
        result = androidx.recyclerview.widget.RecyclerView$Adapter.hasStableIds(v0);
        v0 = result;
        if (v0 != null) goto L_001e;
        goto L_0088;
        v0 = v7.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount(v0);
        v0 = result;
        v1 = 0;
        v2 = 0;
        if (v2 >= v0) goto L_0086;
        v3 = v7.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt(v3, v2);
        v3 = result;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v3);
        v3 = result;
        if (v3 == null) goto L_0080;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isRemoved -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isRemoved(v3);
        v4 = result;
        if (v4 != null) goto L_0080;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.getItemId -> long
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.getItemId(v3);
        v4 = result;
        v6 = cmp-long(v4, v8);
        if (v6 != null) goto L_0080;
        v4 = v7.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        v5 = v3.itemView; // android.view.View
        // virtual: androidx.recyclerview.widget.ChildHelper.isHidden -> boolean
        result = androidx.recyclerview.widget.ChildHelper.isHidden(v4, v5);
        v4 = result;
        if (v4 == null) goto L_007e;
        v1 = v3;
        goto L_0080;
        return v3;
        v2 = v2 + 1;
        goto L_002e;
        return v1;
        v0 = 0;
        return v0;
    }

    public void method_31777() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        // virtual: androidx.recyclerview.widget.RecyclerView.findViewHolderForPosition -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.findViewHolderForPosition(v1, v2, v0);
        v0 = result;
        return v0;
    }

    public void method_31778() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        // virtual: androidx.recyclerview.widget.RecyclerView.findViewHolderForPosition -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.findViewHolderForPosition(v1, v2, v0);
        v0 = result;
        return v0;
    }

     void method_31779() {
        v6 = this;
        v7 = v13;
        v8 = v14;
        v0 = v6.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount(v0);
        v0 = result;
        v1 = 0;
        v2 = 0;
        if (v2 >= v0) goto L_0080;
        v3 = v6.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt(v3, v2);
        v3 = result;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v3);
        v3 = result;
        if (v3 == null) goto L_007a;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isRemoved -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isRemoved(v3);
        v4 = result;
        if (v4 != null) goto L_007a;
        if (v8 == null) goto L_0052;
        v4 = v3.mPosition; // int
        if (v4 == v7) goto L_0060;
        goto L_007a;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.getLayoutPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.getLayoutPosition(v3);
        v4 = result;
        if (v4 == v7) goto L_0060;
        goto L_007a;
        v4 = v6.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        v5 = v3.itemView; // android.view.View
        // virtual: androidx.recyclerview.widget.ChildHelper.isHidden -> boolean
        result = androidx.recyclerview.widget.ChildHelper.isHidden(v4, v5);
        v4 = result;
        if (v4 == null) goto L_0078;
        v1 = v3;
        goto L_007a;
        return v3;
        v2 = v2 + 1;
        goto L_001c;
        return v1;
    }

    public void method_31780() {
        v7 = this;
        v8 = v14;
        v9 = v15;
        v0 = v7.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = 0;
        if (v0 != null) goto L_002a;
        v0 = "RecyclerView";
        v2 = "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v0, v2);
        return v1;
        v2 = v7.mLayoutFrozen; // boolean
        if (v2 == null) goto L_0034;
        return v1;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally(v0);
        v0 = result;
        v2 = v7.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically(v2);
        v2 = result;
        if (v0 == null) goto L_005c;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v8);
        v3 = result;
        v4 = v7.mMinFlingVelocity; // int
        if (v3 >= v4) goto L_005e;
        v8 = 0;
        if (v2 == null) goto L_0072;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v9);
        v3 = result;
        v4 = v7.mMinFlingVelocity; // int
        if (v3 >= v4) goto L_0074;
        v9 = 0;
        if (v8 != null) goto L_007e;
        if (v9 != null) goto L_007e;
        return v1;
        v3 = (float) v8;
        v4 = (float) v9;
        // virtual: androidx.recyclerview.widget.RecyclerView.dispatchNestedPreFling -> boolean
        result = androidx.recyclerview.widget.RecyclerView.dispatchNestedPreFling(v7, v3, v4);
        v3 = result;
        if (v3 != null) goto L_0114;
        v3 = 1;
        if (v0 != null) goto L_009e;
        if (v2 == null) goto L_009a;
        goto L_009e;
        v4 = 0;
        goto L_00a0;
        v4 = 1;
        v5 = (float) v8;
        v6 = (float) v9;
        // virtual: androidx.recyclerview.widget.RecyclerView.dispatchNestedFling -> boolean
        result = androidx.recyclerview.widget.RecyclerView.dispatchNestedFling(v7, v5, v6, v4);
        v5 = v7.mOnFlingListener; // androidx.recyclerview.widget.RecyclerView$OnFlingListener
        if (v5 == null) goto L_00c0;
        // virtual: androidx.recyclerview.widget.RecyclerView$OnFlingListener.onFling -> boolean
        result = androidx.recyclerview.widget.RecyclerView$OnFlingListener.onFling(v5, v8, v9);
        v5 = result;
        if (v5 == null) goto L_00c0;
        return v3;
        if (v4 == null) goto L_0114;
        v1 = 0;
        if (v0 == null) goto L_00ce;
        v1 = v1 | 1;
        if (v2 == null) goto L_00d6;
        v1 = v1 | 2;
        // virtual: androidx.recyclerview.widget.RecyclerView.startNestedScroll -> boolean
        result = androidx.recyclerview.widget.RecyclerView.startNestedScroll(v7, v1, v3);
        v5 = v7.mMaxFlingVelocity; // int
        v6 = -v5;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v8, v5);
        v5 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v6, v5);
        v8 = result;
        v5 = v7.mMaxFlingVelocity; // int
        v6 = -v5;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v9, v5);
        v5 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v6, v5);
        v9 = result;
        v5 = v7.mViewFlinger; // androidx.recyclerview.widget.RecyclerView$ViewFlinger
        androidx.recyclerview.widget.RecyclerView$ViewFlinger.fling(v5, v8, v9);
        return v3;
        return v1;
    }

    public void method_31781() {
        v11 = this;
        v12 = v18;
        v13 = v19;
        v0 = v11.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.onInterceptFocusSearch -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.onInterceptFocusSearch(v0, v12, v13);
        v0 = result;
        if (v0 == null) goto L_001e;
        return v0;
        v1 = v11.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        v2 = 1;
        v3 = 0;
        if (v1 == null) goto L_004a;
        v1 = v11.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v1 == null) goto L_004a;
        // virtual: androidx.recyclerview.widget.RecyclerView.isComputingLayout -> boolean
        result = androidx.recyclerview.widget.RecyclerView.isComputingLayout(v11);
        v1 = result;
        if (v1 != null) goto L_004a;
        v1 = v11.mLayoutFrozen; // boolean
        if (v1 != null) goto L_004a;
        v1 = 1;
        goto L_004c;
        v1 = 0;
        // static: android.view.FocusFinder.getInstance -> android.view.FocusFinder
        result = android.view.FocusFinder.getInstance();
        v4 = result;
        v5 = 0;
        if (v1 == null) goto L_0142;
        v6 = 2;
        if (v13 == v6) goto L_0064;
        if (v13 != v2) goto L_0142;
        v7 = 0;
        v8 = v11.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically(v8);
        v8 = result;
        if (v8 == null) goto L_00a2;
        if (v13 != v6) goto L_0080;
        v8 = 130;
        goto L_0084;
        v8 = 33;
        // virtual: android.view.FocusFinder.findNextFocus -> android.view.View
        result = android.view.FocusFinder.findNextFocus(v4, v11, v12, v8);
        v9 = result;
        if (v9 != null) goto L_0094;
        v10 = 1;
        goto L_0096;
        v10 = 0;
        v7 = v10;
        v10 = androidx.recyclerview.widget.RecyclerView.FORCE_ABS_FOCUS_SEARCH_DIRECTION; // static boolean
        if (v10 == null) goto L_00a2;
        v13 = v8;
        if (v7 != null) goto L_0102;
        v8 = v11.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally(v8);
        v8 = result;
        if (v8 == null) goto L_0102;
        v8 = v11.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getLayoutDirection -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getLayoutDirection(v8);
        v8 = result;
        if (v8 != v2) goto L_00ca;
        v8 = 1;
        goto L_00cc;
        v8 = 0;
        if (v13 != v6) goto L_00d4;
        v6 = 1;
        goto L_00d6;
        v6 = 0;
        v6 ^= v8;
        if (v6 == null) goto L_00e2;
        v6 = 66;
        goto L_00e6;
        v6 = 17;
        // virtual: android.view.FocusFinder.findNextFocus -> android.view.View
        result = android.view.FocusFinder.findNextFocus(v4, v11, v12, v6);
        v9 = result;
        if (v9 != null) goto L_00f4;
        goto L_00f6;
        v2 = 0;
        v7 = v2;
        v2 = androidx.recyclerview.widget.RecyclerView.FORCE_ABS_FOCUS_SEARCH_DIRECTION; // static boolean
        if (v2 == null) goto L_0102;
        v13 = v6;
        if (v7 == null) goto L_0138;
        androidx.recyclerview.widget.RecyclerView.consumePendingUpdateOperations(v11);
        // virtual: androidx.recyclerview.widget.RecyclerView.findContainingItemView -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView.findContainingItemView(v11, v12);
        v2 = result;
        if (v2 != null) goto L_011a;
        return v5;
        androidx.recyclerview.widget.RecyclerView.startInterceptRequestLayout(v11);
        v6 = v11.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v8 = v11.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        v9 = v11.mState; // androidx.recyclerview.widget.RecyclerView$State
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.onFocusSearchFailed -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.onFocusSearchFailed(v6, v12, v13, v8, v9);
        androidx.recyclerview.widget.RecyclerView.stopInterceptRequestLayout(v11, v3);
        // virtual: android.view.FocusFinder.findNextFocus -> android.view.View
        result = android.view.FocusFinder.findNextFocus(v4, v11, v12, v13);
        v0 = result;
        goto L_0186;
        // virtual: android.view.FocusFinder.findNextFocus -> android.view.View
        result = android.view.FocusFinder.findNextFocus(v4, v11, v12, v13);
        v0 = result;
        if (v0 != null) goto L_0186;
        if (v1 == null) goto L_0186;
        androidx.recyclerview.widget.RecyclerView.consumePendingUpdateOperations(v11);
        // virtual: androidx.recyclerview.widget.RecyclerView.findContainingItemView -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView.findContainingItemView(v11, v12);
        v2 = result;
        if (v2 != null) goto L_0166;
        return v5;
        androidx.recyclerview.widget.RecyclerView.startInterceptRequestLayout(v11);
        v6 = v11.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v7 = v11.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        v8 = v11.mState; // androidx.recyclerview.widget.RecyclerView$State
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.onFocusSearchFailed -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.onFocusSearchFailed(v6, v12, v13, v7, v8);
        v0 = result;
        androidx.recyclerview.widget.RecyclerView.stopInterceptRequestLayout(v11, v3);
        if (v0 == null) goto L_01b4;
        // virtual: android.view.View.hasFocusable -> boolean
        result = android.view.View.hasFocusable(v0);
        v2 = result;
        if (v2 != null) goto L_01b4;
        // virtual: androidx.recyclerview.widget.RecyclerView.getFocusedChild -> android.view.View
        result = androidx.recyclerview.widget.RecyclerView.getFocusedChild(v11);
        v2 = result;
        if (v2 != null) goto L_01ac;
        // super: android.view.ViewGroup.focusSearch -> android.view.View
        result = android.view.ViewGroup.focusSearch(v11, v12, v13);
        v2 = result;
        return v2;
        androidx.recyclerview.widget.RecyclerView.requestChildOnScreen(v11, v0, v5);
        return v12;
        // direct: androidx.recyclerview.widget.RecyclerView.isPreferredNextFocus -> boolean
        result = androidx.recyclerview.widget.RecyclerView.isPreferredNextFocus(v11, v12, v0, v13);
        v2 = result;
        if (v2 == null) goto L_01c4;
        v2 = v0;
        goto L_01cc;
        // super: android.view.ViewGroup.focusSearch -> android.view.View
        result = android.view.ViewGroup.focusSearch(v11, v12, v13);
        v2 = result;
        return v2;
    }

    protected void method_31782() {
        v3 = this;
        v0 = v3.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 == null) goto L_0016;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.generateDefaultLayoutParams -> androidx.recyclerview.widget.RecyclerView$LayoutParams
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.generateDefaultLayoutParams(v0);
        v0 = result;
        return v0;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "RecyclerView has no LayoutManager";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: androidx.recyclerview.widget.RecyclerView.exceptionLabel -> java.lang.String
        result = androidx.recyclerview.widget.RecyclerView.exceptionLabel(v3);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_31783() {
        v3 = this;
        v4 = v9;
        v0 = v3.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 == null) goto L_0022;
        // virtual: androidx.recyclerview.widget.RecyclerView.getContext -> android.content.Context
        result = androidx.recyclerview.widget.RecyclerView.getContext(v3);
        v1 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.generateLayoutParams -> androidx.recyclerview.widget.RecyclerView$LayoutParams
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.generateLayoutParams(v0, v1, v4);
        v0 = result;
        return v0;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "RecyclerView has no LayoutManager";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: androidx.recyclerview.widget.RecyclerView.exceptionLabel -> java.lang.String
        result = androidx.recyclerview.widget.RecyclerView.exceptionLabel(v3);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    protected void method_31784() {
        v3 = this;
        v4 = v9;
        v0 = v3.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 == null) goto L_001a;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.generateLayoutParams -> androidx.recyclerview.widget.RecyclerView$LayoutParams
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.generateLayoutParams(v0, v4);
        v0 = result;
        return v0;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "RecyclerView has no LayoutManager";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: androidx.recyclerview.widget.RecyclerView.exceptionLabel -> java.lang.String
        result = androidx.recyclerview.widget.RecyclerView.exceptionLabel(v3);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_31785() {
        v1 = this;
        v0 = v1.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        return v0;
    }

     void method_31786() {
        v2 = this;
        v3 = v8;
        v0 = 524;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.hasAnyOfTheFlags -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.hasAnyOfTheFlags(v3, v0);
        v0 = result;
        if (v0 != null) goto L_0038;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isBound -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isBound(v3);
        v0 = result;
        if (v0 != null) goto L_0026;
        goto L_0038;
        v0 = v2.mAdapterHelper; // androidx.recyclerview.widget.AdapterHelper
        v1 = v3.mPosition; // int
        // virtual: androidx.recyclerview.widget.AdapterHelper.applyPendingUpdatesToPosition -> int
        result = androidx.recyclerview.widget.AdapterHelper.applyPendingUpdatesToPosition(v0, v1);
        v0 = result;
        return v0;
        v0 = -1;
        return v0;
    }

    public void method_31787() {
        v1 = this;
        v0 = v1.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 == null) goto L_0016;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.getBaseline -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.getBaseline(v0);
        v0 = result;
        return v0;
        // super: android.view.ViewGroup.getBaseline -> int
        result = android.view.ViewGroup.getBaseline(v1);
        v0 = result;
        return v0;
    }

     void method_31788() {
        v2 = this;
        v3 = v8;
        v0 = v2.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        // virtual: androidx.recyclerview.widget.RecyclerView$Adapter.hasStableIds -> boolean
        result = androidx.recyclerview.widget.RecyclerView$Adapter.hasStableIds(v0);
        v0 = result;
        if (v0 == null) goto L_0022;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.getItemId -> long
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.getItemId(v3);
        v0 = result;
        goto L_0028;
        v0 = v3.mPosition; // int
        v0 = (long) v0;
        return v0;
    }

    public void method_31789() {
        v2 = this;
        v3 = v8;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v3);
        v0 = result;
        if (v0 == null) goto L_001e;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.getAdapterPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.getAdapterPosition(v0);
        v1 = result;
        goto L_0020;
        v1 = -1;
        return v1;
    }

    protected void method_31792() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mChildDrawingOrderCallback; // androidx.recyclerview.widget.RecyclerView$ChildDrawingOrderCallback
        if (v0 != null) goto L_001e;
        // super: android.view.ViewGroup.getChildDrawingOrder -> int
        result = android.view.ViewGroup.getChildDrawingOrder(v1, v2, v3);
        v0 = result;
        return v0;
        // interface: androidx.recyclerview.widget.RecyclerView$ChildDrawingOrderCallback.onGetChildDrawingOrder -> int
        result = androidx.recyclerview.widget.RecyclerView$ChildDrawingOrderCallback.onGetChildDrawingOrder(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public void method_31793() {
        v3 = this;
        v4 = v9;
        v0 = v3.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        v1 = -1L;
        if (v0 == null) goto L_0038;
        // virtual: androidx.recyclerview.widget.RecyclerView$Adapter.hasStableIds -> boolean
        result = androidx.recyclerview.widget.RecyclerView$Adapter.hasStableIds(v0);
        v0 = result;
        if (v0 != null) goto L_0022;
        goto L_0038;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v4);
        v0 = result;
        if (v0 == null) goto L_0036;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.getItemId -> long
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.getItemId(v0);
        v1 = result;
        return v1;
        return v1;
    }

    public void method_31794() {
        v2 = this;
        v3 = v8;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v3);
        v0 = result;
        if (v0 == null) goto L_001e;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.getLayoutPosition -> int
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.getLayoutPosition(v0);
        v1 = result;
        goto L_0020;
        v1 = -1;
        return v1;
    }

    public void method_31795() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.recyclerview.widget.RecyclerView.getChildAdapterPosition -> int
        result = androidx.recyclerview.widget.RecyclerView.getChildAdapterPosition(v1, v2);
        v0 = result;
        return v0;
    }

    public void method_31796() {
        v4 = this;
        v5 = v10;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v5);
        v0 = result;
        if (v0 == null) goto L_005c;
        if (v0 != v4) goto L_001a;
        goto L_005c;
        v1 = new java.lang.IllegalArgumentException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "View ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v5);
        v3 = " is not a direct child of ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v5);
        v1 = result;
        return v1;
    }

    public void method_31798() {
        v1 = this;
        v0 = v1.mClipToPadding; // boolean
        return v0;
    }

    public void method_31799() {
        v1 = this;
        v0 = v1.mAccessibilityDelegate; // androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate
        return v0;
    }

    public void method_31801() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.recyclerview.widget.RecyclerView.getDecoratedBoundsWithMarginsInt(v1, v2);
        return;
    }

    public void method_31806() {
        v1 = this;
        v0 = v1.mEdgeEffectFactory; // androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory
        return v0;
    }

    public void method_31810() {
        v1 = this;
        v0 = v1.mItemAnimator; // androidx.recyclerview.widget.RecyclerView$ItemAnimator
        return v0;
    }

     void method_31811() {
        v8 = this;
        v9 = v14;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v9);
        v0 = result;
        v0 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        v1 = v0.mInsetsDirty; // boolean
        if (v1 != null) goto L_0022;
        v1 = v0.mDecorInsets; // android.graphics.Rect
        return v1;
        v1 = v8.mState; // androidx.recyclerview.widget.RecyclerView$State
        // virtual: androidx.recyclerview.widget.RecyclerView$State.isPreLayout -> boolean
        result = androidx.recyclerview.widget.RecyclerView$State.isPreLayout(v1);
        v1 = result;
        if (v1 == null) goto L_0050;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutParams.isItemChanged -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutParams.isItemChanged(v0);
        v1 = result;
        if (v1 != null) goto L_004a;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutParams.isViewInvalid -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutParams.isViewInvalid(v0);
        v1 = result;
        if (v1 == null) goto L_0050;
        v1 = v0.mDecorInsets; // android.graphics.Rect
        return v1;
        v1 = v0.mDecorInsets; // android.graphics.Rect
        v2 = 0;
        android.graphics.Rect.set(v1, v2, v2, v2, v2);
        v3 = v8.mItemDecorations; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        v4 = 0;
        if (v4 >= v3) goto L_00e4;
        v5 = v8.mTempRect; // android.graphics.Rect
        android.graphics.Rect.set(v5, v2, v2, v2, v2);
        v5 = v8.mItemDecorations; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v5, v4);
        v5 = result;
        v5 = (androidx.recyclerview.widget.RecyclerView$ItemDecoration) v0;
        v6 = v8.mTempRect; // android.graphics.Rect
        v7 = v8.mState; // androidx.recyclerview.widget.RecyclerView$State
        androidx.recyclerview.widget.RecyclerView$ItemDecoration.getItemOffsets(v5, v6, v9, v8, v7);
        v5 = v1.left; // int
        v6 = v8.mTempRect; // android.graphics.Rect
        v6 = v6.left; // int
        v5 += v6;
        v1.left = v5; // int
        v5 = v1.top; // int
        v6 = v8.mTempRect; // android.graphics.Rect
        v6 = v6.top; // int
        v5 += v6;
        v1.top = v5; // int
        v5 = v1.right; // int
        v6 = v8.mTempRect; // android.graphics.Rect
        v6 = v6.right; // int
        v5 += v6;
        v1.right = v5; // int
        v5 = v1.bottom; // int
        v6 = v8.mTempRect; // android.graphics.Rect
        v6 = v6.bottom; // int
        v5 += v6;
        v1.bottom = v5; // int
        v4 = v4 + 1;
        goto L_006a;
        v0.mInsetsDirty = v2; // boolean
        return v1;
    }

    public void method_31812() {
        v4 = this;
        v5 = v10;
        // virtual: androidx.recyclerview.widget.RecyclerView.getItemDecorationCount -> int
        result = androidx.recyclerview.widget.RecyclerView.getItemDecorationCount(v4);
        v0 = result;
        if (v5 < 0) goto L_002a;
        if (v5 >= v0) goto L_002a;
        v1 = v4.mItemDecorations; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v5);
        v1 = result;
        v1 = (androidx.recyclerview.widget.RecyclerView$ItemDecoration) v0;
        return v1;
        v1 = new java.lang.IndexOutOfBoundsException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v5);
        v3 = " is an invalid index for size ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IndexOutOfBoundsException(v2); */ java.lang.IndexOutOfBoundsException.<init>(v1, v2);
        throw v1;
    }

    public void method_31813() {
        v1 = this;
        v0 = v1.mItemDecorations; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        return v0;
    }

    public void method_31814() {
        v1 = this;
        v0 = v1.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        return v0;
    }

    public void method_31815() {
        v1 = this;
        v0 = v1.mMaxFlingVelocity; // int
        return v0;
    }

    public void method_31818() {
        v1 = this;
        v0 = v1.mMinFlingVelocity; // int
        return v0;
    }

     void method_31819() {
        v2 = this;
        v0 = androidx.recyclerview.widget.RecyclerView.ALLOW_THREAD_GAP_WORK; // static boolean
        if (v0 == null) goto L_0016;
        // static: java.lang.System.nanoTime -> long
        result = java.lang.System.nanoTime();
        v0 = result;
        return v0;
        v0 = 0L;
        return v0;
    }

    public void method_31820() {
        v1 = this;
        v0 = v1.mOnFlingListener; // androidx.recyclerview.widget.RecyclerView$OnFlingListener
        return v0;
    }

    public void method_31827() {
        v1 = this;
        v0 = v1.mPreserveFocusAfterLayout; // boolean
        return v0;
    }

    public void method_31828() {
        v1 = this;
        v0 = v1.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        // virtual: androidx.recyclerview.widget.RecyclerView$Recycler.getRecycledViewPool -> androidx.recyclerview.widget.RecyclerView$RecycledViewPool
        result = androidx.recyclerview.widget.RecyclerView$Recycler.getRecycledViewPool(v0);
        v0 = result;
        return v0;
    }

    public void method_31830() {
        v1 = this;
        v0 = v1.mScrollState; // int
        return v0;
    }

    public void method_31837() {
        v1 = this;
        v0 = v1.mHasFixedSize; // boolean
        return v0;
    }

    public void method_31839() {
        v1 = this;
        // direct: androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper -> androidx.core.view.NestedScrollingChildHelper
        result = androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper(v1);
        v0 = result;
        // virtual: androidx.core.view.NestedScrollingChildHelper.hasNestedScrollingParent -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.hasNestedScrollingParent(v0);
        v0 = result;
        return v0;
    }

    public void method_31840() {
        v1 = this;
        v2 = v7;
        // direct: androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper -> androidx.core.view.NestedScrollingChildHelper
        result = androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper(v1);
        v0 = result;
        // virtual: androidx.core.view.NestedScrollingChildHelper.hasNestedScrollingParent -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.hasNestedScrollingParent(v0, v2);
        v0 = result;
        return v0;
    }

    public void method_31841() {
        v1 = this;
        v0 = v1.mFirstLayoutComplete; // boolean
        if (v0 == null) goto L_002a;
        v0 = v1.mDataSetHasChangedAfterLayout; // boolean
        if (v0 != null) goto L_002a;
        v0 = v1.mAdapterHelper; // androidx.recyclerview.widget.AdapterHelper
        // virtual: androidx.recyclerview.widget.AdapterHelper.hasPendingUpdates -> boolean
        result = androidx.recyclerview.widget.AdapterHelper.hasPendingUpdates(v0);
        v0 = result;
        if (v0 == null) goto L_0026;
        goto L_002a;
        v0 = 0;
        goto L_002c;
        v0 = 1;
        return v0;
    }

     void method_31844() {
        v2 = this;
        v0 = new androidx.recyclerview.widget.AdapterHelper();
        v1 = new androidx.recyclerview.widget.RecyclerView$6();
        v1 = /* new androidx.recyclerview.widget.RecyclerView$6(v2); */ androidx.recyclerview.widget.RecyclerView$6.<init>(v1, v2);
        v0 = /* new androidx.recyclerview.widget.AdapterHelper(v1); */ androidx.recyclerview.widget.AdapterHelper.<init>(v0, v1);
        v2.mAdapterHelper = v0; // androidx.recyclerview.widget.AdapterHelper
        return;
    }

     void method_31847() {
        v10 = this;
        v11 = v19;
        v12 = v20;
        v13 = v21;
        v14 = v22;
        if (v11 == null) goto L_006e;
        if (v12 == null) goto L_006e;
        if (v13 == null) goto L_006e;
        if (v14 == null) goto L_006e;
        // virtual: androidx.recyclerview.widget.RecyclerView.getContext -> android.content.Context
        result = androidx.recyclerview.widget.RecyclerView.getContext(v10);
        v0 = result;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        v1 = new androidx.recyclerview.widget.FastScroller();
        v2 = androidx.recyclerview.R$dimen.fastscroll_default_thickness; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v0, v2);
        v7 = result;
        v2 = androidx.recyclerview.R$dimen.fastscroll_minimum_range; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v0, v2);
        v8 = result;
        v2 = androidx.recyclerview.R$dimen.fastscroll_margin; // static int
        // virtual: android.content.res.Resources.getDimensionPixelOffset -> int
        result = android.content.res.Resources.getDimensionPixelOffset(v0, v2);
        v9 = result;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        androidx.recyclerview.widget.FastScroller.<init>(v1, v2, v3, v4, v5, v6, v7, v8, v9);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Trying to set fast scroller without both required drawables.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: androidx.recyclerview.widget.RecyclerView.exceptionLabel -> java.lang.String
        result = androidx.recyclerview.widget.RecyclerView.exceptionLabel(v10);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

     void method_31849() {
        v1 = this;
        v0 = 0;
        v1.mBottomGlow = v0; // android.widget.EdgeEffect
        v1.mTopGlow = v0; // android.widget.EdgeEffect
        v1.mRightGlow = v0; // android.widget.EdgeEffect
        v1.mLeftGlow = v0; // android.widget.EdgeEffect
        return;
    }

    public void method_31850() {
        v2 = this;
        v0 = v2.mItemDecorations; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        if (v0 != null) goto L_0016;
        return;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 == null) goto L_002a;
        v1 = "Cannot invalidate item decorations during a scroll or layout";
        androidx.recyclerview.widget.RecyclerView$LayoutManager.assertNotInLayoutOrScroll(v0, v1);
        androidx.recyclerview.widget.RecyclerView.markItemDecorInsetsDirty(v2);
        androidx.recyclerview.widget.RecyclerView.requestLayout(v2);
        return;
    }

     void method_31851() {
        v1 = this;
        v0 = v1.mAccessibilityManager; // android.view.accessibility.AccessibilityManager
        if (v0 == null) goto L_001c;
        // virtual: android.view.accessibility.AccessibilityManager.isEnabled -> boolean
        result = android.view.accessibility.AccessibilityManager.isEnabled(v0);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

    public void method_31852() {
        v1 = this;
        v0 = v1.mItemAnimator; // androidx.recyclerview.widget.RecyclerView$ItemAnimator
        if (v0 == null) goto L_001c;
        // virtual: androidx.recyclerview.widget.RecyclerView$ItemAnimator.isRunning -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ItemAnimator.isRunning(v0);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

    public void method_31853() {
        v1 = this;
        v0 = v1.mIsAttached; // boolean
        return v0;
    }

    public void method_31854() {
        v1 = this;
        v0 = v1.mLayoutOrScrollCounter; // int
        if (v0 <= 0) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

    public void method_31857() {
        v1 = this;
        v0 = v1.mLayoutFrozen; // boolean
        return v0;
    }

    public void method_31859() {
        v1 = this;
        // direct: androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper -> androidx.core.view.NestedScrollingChildHelper
        result = androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper(v1);
        v0 = result;
        // virtual: androidx.core.view.NestedScrollingChildHelper.isNestedScrollingEnabled -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.isNestedScrollingEnabled(v0);
        v0 = result;
        return v0;
    }

     void method_31861() {
        v1 = this;
        v2 = v7;
        v0 = v1.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 != null) goto L_0012;
        return;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.scrollToPosition(v0, v2);
        // virtual: androidx.recyclerview.widget.RecyclerView.awakenScrollBars -> boolean
        result = androidx.recyclerview.widget.RecyclerView.awakenScrollBars(v1);
        return;
    }

     void method_31862() {
        v5 = this;
        v0 = v5.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_003a;
        v2 = v5.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt(v2, v1);
        v2 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v3 = result;
        v3 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        v4 = 1;
        v3.mInsetsDirty = v4; // boolean
        v1 = v1 + 1;
        goto L_0012;
        v1 = v5.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$Recycler.markItemDecorInsetsDirty(v1);
        return;
    }

     void method_31863() {
        v4 = this;
        v0 = v4.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0048;
        v2 = v4.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt(v2, v1);
        v2 = result;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v2);
        v2 = result;
        if (v2 == null) goto L_0042;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore(v2);
        v3 = result;
        if (v3 != null) goto L_0042;
        v3 = 6;
        androidx.recyclerview.widget.RecyclerView$ViewHolder.addFlags(v2, v3);
        v1 = v1 + 1;
        goto L_0012;
        androidx.recyclerview.widget.RecyclerView.markItemDecorInsetsDirty(v4);
        v1 = v4.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$Recycler.markKnownViewsInvalid(v1);
        return;
    }

    public void method_31864() {
        v3 = this;
        v4 = v9;
        v0 = v3.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getChildCount(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0032;
        v2 = v3.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper.getChildAt(v2, v1);
        v2 = result;
        android.view.View.offsetLeftAndRight(v2, v4);
        v1 = v1 + 1;
        goto L_0016;
        return;
    }

    public void method_31865() {
        v3 = this;
        v4 = v9;
        v0 = v3.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getChildCount(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0032;
        v2 = v3.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper.getChildAt(v2, v1);
        v2 = result;
        android.view.View.offsetTopAndBottom(v2, v4);
        v1 = v1 + 1;
        goto L_0016;
        return;
    }

     void method_31867() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = v5.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0062;
        v2 = v5.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt(v2, v1);
        v2 = result;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v2);
        v2 = result;
        if (v2 == null) goto L_005c;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore(v2);
        v3 = result;
        if (v3 != null) goto L_005c;
        v3 = v2.mPosition; // int
        if (v3 < v6) goto L_005c;
        v3 = 0;
        androidx.recyclerview.widget.RecyclerView$ViewHolder.offsetPosition(v2, v7, v3);
        v3 = v5.mState; // androidx.recyclerview.widget.RecyclerView$State
        v4 = 1;
        v3.mStructureChanged = v4; // boolean
        v1 = v1 + 1;
        goto L_001a;
        v1 = v5.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$Recycler.offsetPositionRecordsForInsert(v1, v6, v7);
        androidx.recyclerview.widget.RecyclerView.requestLayout(v5);
        return;
    }

     void method_31868() {
        v8 = this;
        v9 = v15;
        v10 = v16;
        v0 = v8.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount(v0);
        v0 = result;
        if (v9 >= v10) goto L_0024;
        v1 = v9;
        v2 = v10;
        v3 = -1;
        goto L_002a;
        v1 = v10;
        v2 = v9;
        v3 = 1;
        v4 = 0;
        if (v4 >= v0) goto L_0086;
        v5 = v8.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt(v5, v4);
        v5 = result;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v5);
        v5 = result;
        if (v5 == null) goto L_0080;
        v6 = v5.mPosition; // int
        if (v6 < v1) goto L_0080;
        v6 = v5.mPosition; // int
        if (v6 <= v2) goto L_005a;
        goto L_0080;
        v6 = v5.mPosition; // int
        v7 = 0;
        if (v6 != v9) goto L_0070;
        v6 = v10 - v9;
        androidx.recyclerview.widget.RecyclerView$ViewHolder.offsetPosition(v5, v6, v7);
        goto L_0076;
        androidx.recyclerview.widget.RecyclerView$ViewHolder.offsetPosition(v5, v3, v7);
        v6 = v8.mState; // androidx.recyclerview.widget.RecyclerView$State
        v7 = 1;
        v6.mStructureChanged = v7; // boolean
        v4 = v4 + 1;
        goto L_002c;
        v4 = v8.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$Recycler.offsetPositionRecordsForMove(v4, v9, v10);
        androidx.recyclerview.widget.RecyclerView.requestLayout(v8);
        return;
    }

     void method_31869() {
        v7 = this;
        v8 = v15;
        v9 = v16;
        v10 = v17;
        v0 = v8 + v9;
        v1 = v7.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount(v1);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_0088;
        v3 = v7.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt(v3, v2);
        v3 = result;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v3);
        v3 = result;
        if (v3 == null) goto L_0082;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore(v3);
        v4 = result;
        if (v4 != null) goto L_0082;
        v4 = v3.mPosition; // int
        v5 = 1;
        if (v4 < v0) goto L_0066;
        v4 = -v9;
        androidx.recyclerview.widget.RecyclerView$ViewHolder.offsetPosition(v3, v4, v10);
        v4 = v7.mState; // androidx.recyclerview.widget.RecyclerView$State
        v4.mStructureChanged = v5; // boolean
        goto L_0082;
        v4 = v3.mPosition; // int
        if (v4 < v8) goto L_0082;
        v4 = v8 + -1;
        v6 = -v9;
        androidx.recyclerview.widget.RecyclerView$ViewHolder.flagRemovedAndOffsetPosition(v3, v4, v6, v10);
        v4 = v7.mState; // androidx.recyclerview.widget.RecyclerView$State
        v4.mStructureChanged = v5; // boolean
        v2 = v2 + 1;
        goto L_0022;
        v2 = v7.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$Recycler.offsetPositionRecordsForRemove(v2, v8, v9, v10);
        androidx.recyclerview.widget.RecyclerView.requestLayout(v7);
        return;
    }

    protected void method_31871() {
        v5 = this;
        android.view.ViewGroup.onAttachedToWindow(v5);
        v0 = 0;
        v5.mLayoutOrScrollCounter = v0; // int
        v1 = 1;
        v5.mIsAttached = v1; // boolean
        v2 = v5.mFirstLayoutComplete; // boolean
        if (v2 == null) goto L_002c;
        // virtual: androidx.recyclerview.widget.RecyclerView.isLayoutRequested -> boolean
        result = androidx.recyclerview.widget.RecyclerView.isLayoutRequested(v5);
        v2 = result;
        if (v2 != null) goto L_002c;
        goto L_002e;
        v1 = 0;
        v5.mFirstLayoutComplete = v1; // boolean
        v1 = v5.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v1 == null) goto L_0040;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.dispatchAttachedToWindow(v1, v5);
        v5.mPostedAnimatorRunner = v0; // boolean
        v0 = androidx.recyclerview.widget.RecyclerView.ALLOW_THREAD_GAP_WORK; // static boolean
        if (v0 == null) goto L_00ce;
        v0 = androidx.recyclerview.widget.GapWorker.sGapWorker; // static java.lang.ThreadLocal
        // virtual: java.lang.ThreadLocal.get -> java.lang.Object
        result = java.lang.ThreadLocal.get(v0);
        v0 = result;
        v0 = (androidx.recyclerview.widget.GapWorker) v0;
        v5.mGapWorker = v0; // androidx.recyclerview.widget.GapWorker
        if (v0 != null) goto L_00c4;
        v0 = new androidx.recyclerview.widget.GapWorker();
        v0 = /* new androidx.recyclerview.widget.GapWorker(); */ androidx.recyclerview.widget.GapWorker.<init>(v0);
        v5.mGapWorker = v0; // androidx.recyclerview.widget.GapWorker
        // static: androidx.core.view.ViewCompat.getDisplay -> android.view.Display
        result = androidx.core.view.ViewCompat.getDisplay(v5);
        v0 = result;
        v1 = 60.0f; // 0x42700000
        // virtual: androidx.recyclerview.widget.RecyclerView.isInEditMode -> boolean
        result = androidx.recyclerview.widget.RecyclerView.isInEditMode(v5);
        v2 = result;
        if (v2 != null) goto L_00a4;
        if (v0 == null) goto L_00a4;
        // virtual: android.view.Display.getRefreshRate -> float
        result = android.view.Display.getRefreshRate(v0);
        v2 = result;
        v3 = 30.0f; // 0x41f00000
        v3 = cmpl-float(v2, v3);
        if (v3 < 0) goto L_00a4;
        v1 = v2;
        v2 = v5.mGapWorker; // androidx.recyclerview.widget.GapWorker
        v3 = 1315859240;
        v3 /= v1;
        v3 = (long) v3;
        v2.mFrameIntervalNs = v3; // long
        v2 = androidx.recyclerview.widget.GapWorker.sGapWorker; // static java.lang.ThreadLocal
        v3 = v5.mGapWorker; // androidx.recyclerview.widget.GapWorker
        java.lang.ThreadLocal.set(v2, v3);
        v0 = v5.mGapWorker; // androidx.recyclerview.widget.GapWorker
        androidx.recyclerview.widget.GapWorker.add(v0, v5);
        return;
    }

    public void method_31872() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_31873() {
        v0 = this;
        v1 = v6;
        return;
    }

    protected void method_31874() {
        v2 = this;
        android.view.ViewGroup.onDetachedFromWindow(v2);
        v0 = v2.mItemAnimator; // androidx.recyclerview.widget.RecyclerView$ItemAnimator
        if (v0 == null) goto L_0018;
        androidx.recyclerview.widget.RecyclerView$ItemAnimator.endAnimations(v0);
        androidx.recyclerview.widget.RecyclerView.stopScroll(v2);
        v0 = 0;
        v2.mIsAttached = v0; // boolean
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 == null) goto L_0036;
        v1 = v2.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$LayoutManager.dispatchDetachedFromWindow(v0, v2, v1);
        v0 = v2.mPendingAccessibilityImportanceChange; // java.util.List
        java.util.List.clear(v0);
        v0 = v2.mItemAnimatorRunner; // java.lang.Runnable
        // virtual: androidx.recyclerview.widget.RecyclerView.removeCallbacks -> boolean
        result = androidx.recyclerview.widget.RecyclerView.removeCallbacks(v2, v0);
        v0 = v2.mViewInfoStore; // androidx.recyclerview.widget.ViewInfoStore
        androidx.recyclerview.widget.ViewInfoStore.onDetach(v0);
        v0 = androidx.recyclerview.widget.RecyclerView.ALLOW_THREAD_GAP_WORK; // static boolean
        if (v0 == null) goto L_0070;
        v0 = v2.mGapWorker; // androidx.recyclerview.widget.GapWorker
        if (v0 == null) goto L_0070;
        androidx.recyclerview.widget.GapWorker.remove(v0, v2);
        v0 = 0;
        v2.mGapWorker = v0; // androidx.recyclerview.widget.GapWorker
        return;
    }

    public void method_31875() {
        v4 = this;
        v5 = v10;
        android.view.ViewGroup.onDraw(v4, v5);
        v0 = v4.mItemDecorations; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0040;
        v2 = v4.mItemDecorations; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.recyclerview.widget.RecyclerView$ItemDecoration) v0;
        v3 = v4.mState; // androidx.recyclerview.widget.RecyclerView$State
        androidx.recyclerview.widget.RecyclerView$ItemDecoration.onDraw(v2, v5, v4, v3);
        v1 = v1 + 1;
        goto L_001c;
        return;
    }

     void method_31876() {
        v1 = this;
        v0 = v1.mLayoutOrScrollCounter; // int
        v0 = v0 + 1;
        v1.mLayoutOrScrollCounter = v0; // int
        return;
    }

     void method_31877() {
        v1 = this;
        v0 = 1;
        androidx.recyclerview.widget.RecyclerView.onExitLayoutOrScroll(v1, v0);
        return;
    }

     void method_31878() {
        v2 = this;
        v3 = v8;
        v0 = v2.mLayoutOrScrollCounter; // int
        v1 = 1;
        v0 -= v1;
        v2.mLayoutOrScrollCounter = v0; // int
        if (v0 >= v1) goto L_002e;
        v0 = 0;
        v2.mLayoutOrScrollCounter = v0; // int
        if (v3 == null) goto L_002e;
        androidx.recyclerview.widget.RecyclerView.dispatchContentChangedIfNecessary(v2);
        androidx.recyclerview.widget.RecyclerView.dispatchPendingImportantForAccessibilityChanges(v2);
        return;
    }

    public void method_31879() {
        v5 = this;
        v6 = v11;
        v0 = v5.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = 0;
        if (v0 != null) goto L_0014;
        return v1;
        v0 = v5.mLayoutFrozen; // boolean
        if (v0 == null) goto L_001e;
        return v1;
        // virtual: android.view.MotionEvent.getAction -> int
        result = android.view.MotionEvent.getAction(v6);
        v0 = result;
        v2 = 8;
        if (v0 != v2) goto L_010e;
        // virtual: android.view.MotionEvent.getSource -> int
        result = android.view.MotionEvent.getSource(v6);
        v0 = result;
        v0 = v0 & 2;
        if (v0 == null) goto L_0082;
        v0 = v5.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically(v0);
        v0 = result;
        if (v0 == null) goto L_005e;
        v0 = 9;
        // virtual: android.view.MotionEvent.getAxisValue -> float
        result = android.view.MotionEvent.getAxisValue(v6, v0);
        v0 = result;
        v0 = -v0;
        goto L_0060;
        v0 = 0;
        v2 = v5.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally(v2);
        v2 = result;
        if (v2 == null) goto L_007e;
        v2 = 10;
        // virtual: android.view.MotionEvent.getAxisValue -> float
        result = android.view.MotionEvent.getAxisValue(v6, v2);
        v2 = result;
        goto L_00e2;
        v2 = 0;
        goto L_00e2;
        // virtual: android.view.MotionEvent.getSource -> int
        result = android.view.MotionEvent.getSource(v6);
        v0 = result;
        v2 = 5.877471754111438e-39f; // 0x00400000
        v0 &= v2;
        if (v0 == null) goto L_00de;
        v0 = 26;
        // virtual: android.view.MotionEvent.getAxisValue -> float
        result = android.view.MotionEvent.getAxisValue(v6, v0);
        v0 = result;
        v2 = v5.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically(v2);
        v2 = result;
        if (v2 == null) goto L_00ba;
        v2 = -v0;
        v3 = 0;
        v0 = v2;
        v2 = v3;
        goto L_00dc;
        v2 = v5.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally(v2);
        v2 = result;
        if (v2 == null) goto L_00d4;
        v2 = 0;
        v3 = v0;
        v0 = v2;
        v2 = v3;
        goto L_00dc;
        v2 = 0;
        v3 = 0;
        v0 = v2;
        v2 = v3;
        goto L_00e2;
        v0 = 0;
        v2 = 0;
        v3 = 0;
        v4 = cmpl-float(v0, v3);
        if (v4 != null) goto L_00f4;
        v3 = cmpl-float(v2, v3);
        if (v3 == null) goto L_010e;
        v3 = v5.mScaledHorizontalScrollFactor; // float
        v3 = v3 * v2;
        v3 = (int) v3;
        v4 = v5.mScaledVerticalScrollFactor; // float
        v4 = v4 * v0;
        v4 = (int) v4;
        // virtual: androidx.recyclerview.widget.RecyclerView.scrollByInternal -> boolean
        result = androidx.recyclerview.widget.RecyclerView.scrollByInternal(v5, v3, v4, v6);
        return v1;
    }

    public void method_31880() {
        v14 = this;
        v15 = v20;
        v0 = v14.mLayoutFrozen; // boolean
        v1 = 0;
        if (v0 == null) goto L_0014;
        return v1;
        // direct: androidx.recyclerview.widget.RecyclerView.dispatchOnItemTouchIntercept -> boolean
        result = androidx.recyclerview.widget.RecyclerView.dispatchOnItemTouchIntercept(v14, v15);
        v0 = result;
        v2 = 1;
        if (v0 == null) goto L_002a;
        androidx.recyclerview.widget.RecyclerView.cancelTouch(v14);
        return v2;
        v0 = v14.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 != null) goto L_0034;
        return v1;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally(v0);
        v0 = result;
        v3 = v14.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically(v3);
        v3 = result;
        v4 = v14.mVelocityTracker; // android.view.VelocityTracker
        if (v4 != null) goto L_005c;
        // static: android.view.VelocityTracker.obtain -> android.view.VelocityTracker
        result = android.view.VelocityTracker.obtain();
        v4 = result;
        v14.mVelocityTracker = v4; // android.view.VelocityTracker
        v4 = v14.mVelocityTracker; // android.view.VelocityTracker
        android.view.VelocityTracker.addMovement(v4, v15);
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v15);
        v4 = result;
        // virtual: android.view.MotionEvent.getActionIndex -> int
        result = android.view.MotionEvent.getActionIndex(v15);
        v5 = result;
        v6 = 0.5f; // 0x3f000000
        switch (v4) { /* packed/sparse-switch */ }
        goto L_022a;
        androidx.recyclerview.widget.RecyclerView.onPointerUp(v14, v15);
        goto L_022a;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v15, v5);
        v7 = result;
        v14.mScrollPointerId = v7; // int
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v15, v5);
        v7 = result;
        v7 += v6;
        v7 = (int) v7;
        v14.mLastTouchX = v7; // int
        v14.mInitialTouchX = v7; // int
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v15, v5);
        v7 = result;
        v7 += v6;
        v6 = (int) v7;
        v14.mLastTouchY = v6; // int
        v14.mInitialTouchY = v6; // int
        goto L_022a;
        androidx.recyclerview.widget.RecyclerView.cancelTouch(v14);
        goto L_022a;
        v7 = v14.mScrollPointerId; // int
        // virtual: android.view.MotionEvent.findPointerIndex -> int
        result = android.view.MotionEvent.findPointerIndex(v15, v7);
        v7 = result;
        if (v7 >= 0) goto L_0122;
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v6 = "Error processing scroll; pointer index for id ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v6);
        v6 = v14.mScrollPointerId; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v6);
        v6 = " not found. Did any MotionEvents get skipped?";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v6 = "RecyclerView";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v6, v2);
        return v1;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v15, v7);
        v8 = result;
        v8 += v6;
        v8 = (int) v8;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v15, v7);
        v9 = result;
        v9 += v6;
        v6 = (int) v9;
        v9 = v14.mScrollState; // int
        if (v9 == v2) goto L_0192;
        v9 = v14.mInitialTouchX; // int
        v9 = v8 - v9;
        v10 = v14.mInitialTouchY; // int
        v10 = v6 - v10;
        v11 = 0;
        if (v0 == null) goto L_016e;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v9);
        v12 = result;
        v13 = v14.mTouchSlop; // int
        if (v12 <= v13) goto L_016e;
        v14.mLastTouchX = v8; // int
        v11 = 1;
        if (v3 == null) goto L_0188;
        // static: java.lang.Math.abs -> int
        result = java.lang.Math.abs(v10);
        v12 = result;
        v13 = v14.mTouchSlop; // int
        if (v12 <= v13) goto L_0188;
        v14.mLastTouchY = v6; // int
        v11 = 1;
        if (v11 == null) goto L_0192;
        androidx.recyclerview.widget.RecyclerView.setScrollState(v14, v2);
        goto L_022a;
        v6 = v14.mVelocityTracker; // android.view.VelocityTracker
        android.view.VelocityTracker.clear(v6);
        androidx.recyclerview.widget.RecyclerView.stopNestedScroll(v14, v1);
        goto L_022a;
        v7 = v14.mIgnoreMotionEventTillDown; // boolean
        if (v7 == null) goto L_01b2;
        v14.mIgnoreMotionEventTillDown = v1; // boolean
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v15, v1);
        v7 = result;
        v14.mScrollPointerId = v7; // int
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v15);
        v7 = result;
        v7 += v6;
        v7 = (int) v7;
        v14.mLastTouchX = v7; // int
        v14.mInitialTouchX = v7; // int
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v15);
        v7 = result;
        v7 += v6;
        v6 = (int) v7;
        v14.mLastTouchY = v6; // int
        v14.mInitialTouchY = v6; // int
        v6 = v14.mScrollState; // int
        v7 = 2;
        if (v6 != v7) goto L_0204;
        // virtual: androidx.recyclerview.widget.RecyclerView.getParent -> android.view.ViewParent
        result = androidx.recyclerview.widget.RecyclerView.getParent(v14);
        v6 = result;
        android.view.ViewParent.requestDisallowInterceptTouchEvent(v6, v2);
        androidx.recyclerview.widget.RecyclerView.setScrollState(v14, v2);
        v6 = v14.mNestedOffsets; // int[]
        v0[v6] = v1;
        v0[v6] = v1;
        v6 = 0;
        if (v0 == null) goto L_021a;
        v6 = v6 | 1;
        if (v3 == null) goto L_0222;
        v6 = v6 | 2;
        // virtual: androidx.recyclerview.widget.RecyclerView.startNestedScroll -> boolean
        result = androidx.recyclerview.widget.RecyclerView.startNestedScroll(v14, v6, v1);
        v6 = v14.mScrollState; // int
        if (v6 != v2) goto L_0234;
        v1 = 1;
        return v1;
        v0 = v0;
        v0 = v0 | v0;
        v0 = (byte) v0;
        switch (v0) { /* packed/sparse-switch */ }
        v0 = v10;
        v0 = v0;
    }

    protected void method_31881() {
        v1 = this;
        v2 = v11;
        v3 = v12;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v0 = "RV OnLayout";
        androidx.core.os.TraceCompat.beginSection(v0);
        androidx.recyclerview.widget.RecyclerView.dispatchLayout(v1);
        androidx.core.os.TraceCompat.endSection();
        v0 = 1;
        v1.mFirstLayoutComplete = v0; // boolean
        return;
    }

    protected void method_31882() {
        v8 = this;
        v9 = v15;
        v10 = v16;
        v0 = v8.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 != null) goto L_001c;
        androidx.recyclerview.widget.RecyclerView.defaultOnMeasure(v8, v9, v10);
        return;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.isAutoMeasureEnabled -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.isAutoMeasureEnabled(v0);
        v0 = result;
        v1 = 1;
        v2 = 0;
        if (v0 == null) goto L_00f4;
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v9);
        v0 = result;
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v10);
        v3 = result;
        v4 = v8.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v5 = v8.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        v6 = v8.mState; // androidx.recyclerview.widget.RecyclerView$State
        androidx.recyclerview.widget.RecyclerView$LayoutManager.onMeasure(v4, v5, v6, v9, v10);
        v4 = 2.0f; // 0x40000000
        if (v0 != v4) goto L_005c;
        if (v3 != v4) goto L_005c;
        v2 = 1;
        if (v2 != null) goto L_00f2;
        v5 = v8.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        if (v5 != null) goto L_006a;
        goto L_00f2;
        v5 = v8.mState; // androidx.recyclerview.widget.RecyclerView$State
        v5 = v5.mLayoutStep; // int
        if (v5 != v1) goto L_007c;
        androidx.recyclerview.widget.RecyclerView.dispatchLayoutStep1(v8);
        v5 = v8.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        androidx.recyclerview.widget.RecyclerView$LayoutManager.setMeasureSpecs(v5, v9, v10);
        v5 = v8.mState; // androidx.recyclerview.widget.RecyclerView$State
        v5.mIsMeasuring = v1; // boolean
        androidx.recyclerview.widget.RecyclerView.dispatchLayoutStep2(v8);
        v5 = v8.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        androidx.recyclerview.widget.RecyclerView$LayoutManager.setMeasuredDimensionFromChildren(v5, v9, v10);
        v5 = v8.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.shouldMeasureTwice -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.shouldMeasureTwice(v5);
        v5 = result;
        if (v5 == null) goto L_00f0;
        v5 = v8.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView.getMeasuredWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getMeasuredWidth(v8);
        v6 = result;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v6, v4);
        v6 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getMeasuredHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getMeasuredHeight(v8);
        v7 = result;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v7, v4);
        v4 = result;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.setMeasureSpecs(v5, v6, v4);
        v4 = v8.mState; // androidx.recyclerview.widget.RecyclerView$State
        v4.mIsMeasuring = v1; // boolean
        androidx.recyclerview.widget.RecyclerView.dispatchLayoutStep2(v8);
        v1 = v8.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        androidx.recyclerview.widget.RecyclerView$LayoutManager.setMeasuredDimensionFromChildren(v1, v9, v10);
        goto L_01d0;
        return;
        v0 = v8.mHasFixedSize; // boolean
        if (v0 == null) goto L_0110;
        v0 = v8.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = v8.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        v2 = v8.mState; // androidx.recyclerview.widget.RecyclerView$State
        androidx.recyclerview.widget.RecyclerView$LayoutManager.onMeasure(v0, v1, v2, v9, v10);
        return;
        v0 = v8.mAdapterUpdateDuringMeasure; // boolean
        if (v0 == null) goto L_0164;
        androidx.recyclerview.widget.RecyclerView.startInterceptRequestLayout(v8);
        androidx.recyclerview.widget.RecyclerView.onEnterLayoutOrScroll(v8);
        androidx.recyclerview.widget.RecyclerView.processAdapterUpdatesAndSetAnimationFlags(v8);
        androidx.recyclerview.widget.RecyclerView.onExitLayoutOrScroll(v8);
        v0 = v8.mState; // androidx.recyclerview.widget.RecyclerView$State
        v0 = v0.mRunPredictiveAnimations; // boolean
        if (v0 == null) goto L_0146;
        v0 = v8.mState; // androidx.recyclerview.widget.RecyclerView$State
        v0.mInPreLayout = v1; // boolean
        goto L_0158;
        v0 = v8.mAdapterHelper; // androidx.recyclerview.widget.AdapterHelper
        androidx.recyclerview.widget.AdapterHelper.consumeUpdatesInOnePass(v0);
        v0 = v8.mState; // androidx.recyclerview.widget.RecyclerView$State
        v0.mInPreLayout = v2; // boolean
        v8.mAdapterUpdateDuringMeasure = v2; // boolean
        androidx.recyclerview.widget.RecyclerView.stopInterceptRequestLayout(v8, v2);
        goto L_0188;
        v0 = v8.mState; // androidx.recyclerview.widget.RecyclerView$State
        v0 = v0.mRunPredictiveAnimations; // boolean
        if (v0 == null) goto L_0188;
        // virtual: androidx.recyclerview.widget.RecyclerView.getMeasuredWidth -> int
        result = androidx.recyclerview.widget.RecyclerView.getMeasuredWidth(v8);
        v0 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getMeasuredHeight -> int
        result = androidx.recyclerview.widget.RecyclerView.getMeasuredHeight(v8);
        v1 = result;
        androidx.recyclerview.widget.RecyclerView.setMeasuredDimension(v8, v0, v1);
        return;
        v0 = v8.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        if (v0 == null) goto L_01a2;
        v1 = v8.mState; // androidx.recyclerview.widget.RecyclerView$State
        // virtual: androidx.recyclerview.widget.RecyclerView$Adapter.getItemCount -> int
        result = androidx.recyclerview.widget.RecyclerView$Adapter.getItemCount(v0);
        v0 = result;
        v1.mItemCount = v0; // int
        goto L_01aa;
        v0 = v8.mState; // androidx.recyclerview.widget.RecyclerView$State
        v0.mItemCount = v2; // int
        androidx.recyclerview.widget.RecyclerView.startInterceptRequestLayout(v8);
        v0 = v8.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = v8.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        v3 = v8.mState; // androidx.recyclerview.widget.RecyclerView$State
        androidx.recyclerview.widget.RecyclerView$LayoutManager.onMeasure(v0, v1, v3, v9, v10);
        androidx.recyclerview.widget.RecyclerView.stopInterceptRequestLayout(v8, v2);
        v0 = v8.mState; // androidx.recyclerview.widget.RecyclerView$State
        v0.mInPreLayout = v2; // boolean
        return;
    }

    protected void method_31884() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.recyclerview.widget.RecyclerView.isComputingLayout -> boolean
        result = androidx.recyclerview.widget.RecyclerView.isComputingLayout(v1);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 0;
        return v0;
        // super: android.view.ViewGroup.onRequestFocusInDescendants -> boolean
        result = android.view.ViewGroup.onRequestFocusInDescendants(v1, v2, v3);
        v0 = result;
        return v0;
    }

    protected void method_31885() {
        v2 = this;
        v3 = v8;
        v0 = (v3 instanceof androidx.recyclerview.widget.RecyclerView$SavedState) ? 1 : 0;
        if (v0 != null) goto L_0018;
        android.view.ViewGroup.onRestoreInstanceState(v2, v3);
        return;
        v0 = v3;
        v0 = (androidx.recyclerview.widget.RecyclerView$SavedState) v0;
        v2.mPendingSavedState = v0; // androidx.recyclerview.widget.RecyclerView$SavedState
        // virtual: androidx.recyclerview.widget.RecyclerView$SavedState.getSuperState -> android.os.Parcelable
        result = androidx.recyclerview.widget.RecyclerView$SavedState.getSuperState(v0);
        v0 = result;
        android.view.ViewGroup.onRestoreInstanceState(v2, v0);
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 == null) goto L_0056;
        v0 = v2.mPendingSavedState; // androidx.recyclerview.widget.RecyclerView$SavedState
        v0 = v0.mLayoutState; // android.os.Parcelable
        if (v0 == null) goto L_0056;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = v2.mPendingSavedState; // androidx.recyclerview.widget.RecyclerView$SavedState
        v1 = v1.mLayoutState; // android.os.Parcelable
        androidx.recyclerview.widget.RecyclerView$LayoutManager.onRestoreInstanceState(v0, v1);
        return;
    }

    protected void method_31886() {
        v2 = this;
        v0 = new androidx.recyclerview.widget.RecyclerView$SavedState();
        // super: android.view.ViewGroup.onSaveInstanceState -> android.os.Parcelable
        result = android.view.ViewGroup.onSaveInstanceState(v2);
        v1 = result;
        v0 = /* new androidx.recyclerview.widget.RecyclerView$SavedState(v1); */ androidx.recyclerview.widget.RecyclerView$SavedState.<init>(v0, v1);
        v1 = v2.mPendingSavedState; // androidx.recyclerview.widget.RecyclerView$SavedState
        if (v1 == null) goto L_0026;
        androidx.recyclerview.widget.RecyclerView$SavedState.copyFrom(v0, v1);
        goto L_0042;
        v1 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v1 == null) goto L_003c;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.onSaveInstanceState -> android.os.Parcelable
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.onSaveInstanceState(v1);
        v1 = result;
        v0.mLayoutState = v1; // android.os.Parcelable
        goto L_0042;
        v1 = 0;
        v0.mLayoutState = v1; // android.os.Parcelable
        return v0;
    }

    public void method_31888() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_31889() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        return;
    }

    protected void method_31890() {
        v0 = this;
        v1 = v9;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        android.view.ViewGroup.onSizeChanged(v0, v1, v2, v3, v4);
        if (v1 != v3) goto L_0022;
        if (v2 == v4) goto L_0028;
        androidx.recyclerview.widget.RecyclerView.invalidateGlows(v0);
        return;
    }

    public void method_31891() {
        v22 = this;
        v23 = v28;
        v6 = v22;
        v7 = v23;
        v0 = v6.mLayoutFrozen; // boolean
        v8 = 0;
        if (v0 != null) goto L_03d0;
        v0 = v6.mIgnoreMotionEventTillDown; // boolean
        if (v0 == null) goto L_0026;
        goto L_03d0;
        result = androidx.recyclerview.widget.RecyclerView.dispatchOnItemTouch(v22, v23); // boolean
        v0 = result;
        v9 = 1;
        if (v0 == null) goto L_003c;
        androidx.recyclerview.widget.RecyclerView.cancelTouch(v22);
        return v9;
        v0 = v6.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 != null) goto L_0046;
        return v8;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally(v0);
        v10 = result;
        v0 = v6.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically(v0);
        v11 = result;
        v0 = v6.mVelocityTracker; // android.view.VelocityTracker
        if (v0 != null) goto L_006e;
        // static: android.view.VelocityTracker.obtain -> android.view.VelocityTracker
        result = android.view.VelocityTracker.obtain();
        v0 = result;
        v6.mVelocityTracker = v0; // android.view.VelocityTracker
        v12 = 0;
        result = android.view.MotionEvent.obtain(v23); // android.view.MotionEvent
        v13 = result;
        result = android.view.MotionEvent.getActionMasked(v23); // int
        v14 = result;
        result = android.view.MotionEvent.getActionIndex(v23); // int
        v15 = result;
        if (v14 != null) goto L_0098;
        v0 = v6.mNestedOffsets; // int[]
        v0[v0] = v8;
        v0[v0] = v8;
        v0 = v6.mNestedOffsets; // int[]
        v1 = v0[v0];
        v1 = (float) v1;
        v0 = v0[v0];
        v0 = (float) v0;
        android.view.MotionEvent.offsetLocation(v13, v1, v0);
        v0 = 0.5f; // 0x3f000000
        switch (v14) { /* packed/sparse-switch */ }
        goto L_03ba;
        androidx.recyclerview.widget.RecyclerView.onPointerUp(v22, v23);
        goto L_03ba;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v7, v15);
        v1 = result;
        v6.mScrollPointerId = v1; // int
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v7, v15);
        v1 = result;
        v1 += v0;
        v1 = (int) v1;
        v6.mLastTouchX = v1; // int
        v6.mInitialTouchX = v1; // int
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v7, v15);
        v1 = result;
        v1 += v0;
        v0 = (int) v1;
        v6.mLastTouchY = v0; // int
        v6.mInitialTouchY = v0; // int
        goto L_03ba;
        androidx.recyclerview.widget.RecyclerView.cancelTouch(v22);
        goto L_03ba;
        v1 = v6.mScrollPointerId; // int
        // virtual: android.view.MotionEvent.findPointerIndex -> int
        result = android.view.MotionEvent.findPointerIndex(v7, v1);
        v5 = result;
        if (v5 >= 0) goto L_015a;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "Error processing scroll; pointer index for id ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = v6.mScrollPointerId; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = " not found. Did any MotionEvents get skipped?";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = "RecyclerView";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0);
        return v8;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v7, v5);
        v1 = result;
        v1 += v0;
        v4 = (int) v1;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v7, v5);
        v1 = result;
        v1 += v0;
        v3 = (int) v1;
        v0 = v6.mLastTouchX; // int
        v16 = v0 - v4;
        v0 = v6.mLastTouchY; // int
        v17 = v0 - v3;
        v2 = v6.mScrollConsumed; // int[]
        v1 = v6.mScrollOffset; // int[]
        v18 = 0;
        v0 = v22;
        v19 = v1;
        v1 = v16;
        v20 = v2;
        v2 = v17;
        v21 = v3;
        v3 = v20;
        v20 = v4;
        v4 = v19;
        v19 = v5;
        v5 = v18;
        result = androidx.recyclerview.widget.RecyclerView.dispatchNestedPreScroll(v0, v1, v2, v3, v4, v5); // boolean
        v0 = result;
        if (v0 == null) goto L_0214;
        v0 = v6.mScrollConsumed; // int[]
        v1 = v0[v0];
        v16 = v16 - v1;
        v0 = v0[v0];
        v17 = v17 - v0;
        v0 = v6.mScrollOffset; // int[]
        v1 = v0[v0];
        v1 = (float) v1;
        v0 = v0[v0];
        v0 = (float) v0;
        android.view.MotionEvent.offsetLocation(v13, v1, v0);
        v0 = v6.mNestedOffsets; // int[]
        v1 = v0[v0];
        v2 = v6.mScrollOffset; // int[]
        v3 = v0[v2];
        v1 += v3;
        v0[v0] = v1;
        v1 = v0[v0];
        v2 = v0[v2];
        v1 += v2;
        v0[v0] = v1;
        v0 = v6.mScrollState; // int
        if (v0 == v9) goto L_027a;
        v0 = 0;
        if (v10 == null) goto L_0242;
        result = java.lang.Math.abs(v16); // int
        v1 = result;
        v2 = v6.mTouchSlop; // int
        if (v1 <= v2) goto L_0242;
        if (v16 <= 0) goto L_023c;
        v16 = v16 - v2;
        goto L_0240;
        v16 = v16 + v2;
        v0 = 1;
        if (v11 == null) goto L_0266;
        result = java.lang.Math.abs(v17); // int
        v1 = result;
        v2 = v6.mTouchSlop; // int
        if (v1 <= v2) goto L_0266;
        if (v17 <= 0) goto L_0260;
        v17 = v17 - v2;
        goto L_0264;
        v17 = v17 + v2;
        v0 = 1;
        if (v0 == null) goto L_0270;
        androidx.recyclerview.widget.RecyclerView.setScrollState(v6, v9);
        v0 = v16;
        v1 = v17;
        goto L_0282;
        v0 = v16;
        v1 = v17;
        v2 = v6.mScrollState; // int
        if (v2 != v9) goto L_02e6;
        v2 = v6.mScrollOffset; // int[]
        v3 = v0[v2];
        v4 = v20 - v3;
        v6.mLastTouchX = v4; // int
        v2 = v0[v2];
        v3 = v21 - v2;
        v6.mLastTouchY = v3; // int
        if (v10 == null) goto L_02ae;
        v2 = v0;
        goto L_02b0;
        v2 = 0;
        if (v11 == null) goto L_02b6;
        v8 = v1;
        // virtual: androidx.recyclerview.widget.RecyclerView.scrollByInternal -> boolean
        result = androidx.recyclerview.widget.RecyclerView.scrollByInternal(v6, v2, v8, v13);
        v2 = result;
        if (v2 == null) goto L_02d0;
        result = androidx.recyclerview.widget.RecyclerView.getParent(v22); // android.view.ViewParent
        v2 = result;
        android.view.ViewParent.requestDisallowInterceptTouchEvent(v2, v9);
        v2 = v6.mGapWorker; // androidx.recyclerview.widget.GapWorker
        if (v2 == null) goto L_02e6;
        if (v0 != null) goto L_02e0;
        if (v1 == null) goto L_02e6;
        androidx.recyclerview.widget.GapWorker.postFromTraversal(v2, v6, v0, v1);
        goto L_03ba;
        v0 = v6.mVelocityTracker; // android.view.VelocityTracker
        android.view.VelocityTracker.addMovement(v0, v13);
        v12 = 1;
        v0 = v6.mVelocityTracker; // android.view.VelocityTracker
        v1 = 1000;
        v2 = v6.mMaxFlingVelocity; // int
        v2 = (float) v2;
        android.view.VelocityTracker.computeCurrentVelocity(v0, v1, v2);
        v0 = 0;
        if (v10 == null) goto L_0322;
        v1 = v6.mVelocityTracker; // android.view.VelocityTracker
        v2 = v6.mScrollPointerId; // int
        // virtual: android.view.VelocityTracker.getXVelocity -> float
        result = android.view.VelocityTracker.getXVelocity(v1, v2);
        v1 = result;
        v1 = -v1;
        goto L_0324;
        v1 = 0;
        if (v11 == null) goto L_033c;
        v2 = v6.mVelocityTracker; // android.view.VelocityTracker
        v3 = v6.mScrollPointerId; // int
        // virtual: android.view.VelocityTracker.getYVelocity -> float
        result = android.view.VelocityTracker.getYVelocity(v2, v3);
        v2 = result;
        v2 = -v2;
        goto L_033e;
        v2 = 0;
        v3 = cmpl-float(v1, v0);
        if (v3 != null) goto L_034e;
        v0 = cmpl-float(v2, v0);
        if (v0 == null) goto L_035e;
        v0 = (int) v1;
        v3 = (int) v2;
        // virtual: androidx.recyclerview.widget.RecyclerView.fling -> boolean
        result = androidx.recyclerview.widget.RecyclerView.fling(v6, v0, v3);
        v0 = result;
        if (v0 != null) goto L_0364;
        androidx.recyclerview.widget.RecyclerView.setScrollState(v6, v8);
        androidx.recyclerview.widget.RecyclerView.resetTouch(v22);
        goto L_03ba;
        // virtual: android.view.MotionEvent.getPointerId -> int
        result = android.view.MotionEvent.getPointerId(v7, v8);
        v1 = result;
        v6.mScrollPointerId = v1; // int
        result = android.view.MotionEvent.getX(v23); // float
        v1 = result;
        v1 += v0;
        v1 = (int) v1;
        v6.mLastTouchX = v1; // int
        v6.mInitialTouchX = v1; // int
        result = android.view.MotionEvent.getY(v23); // float
        v1 = result;
        v1 += v0;
        v0 = (int) v1;
        v6.mLastTouchY = v0; // int
        v6.mInitialTouchY = v0; // int
        v0 = 0;
        if (v10 == null) goto L_03aa;
        v0 = v0 | 1;
        if (v11 == null) goto L_03b2;
        v0 = v0 | 2;
        // virtual: androidx.recyclerview.widget.RecyclerView.startNestedScroll -> boolean
        result = androidx.recyclerview.widget.RecyclerView.startNestedScroll(v6, v0, v8);
        if (v12 != null) goto L_03c8;
        v0 = v6.mVelocityTracker; // android.view.VelocityTracker
        android.view.VelocityTracker.addMovement(v0, v13);
        android.view.MotionEvent.recycle(v13);
        return v9;
        return v8;
        v0 = v0;
        v0.availMem = v1; // long
        v1 = "str_2818048";
        // fill-array-data v0
        v0 = result;
        v0 = v0;
    }

     void method_31893() {
        v1 = this;
        v0 = v1.mPostedAnimatorRunner; // boolean
        if (v0 != null) goto L_0024;
        v0 = v1.mIsAttached; // boolean
        if (v0 == null) goto L_0024;
        v0 = v1.mItemAnimatorRunner; // java.lang.Runnable
        androidx.core.view.ViewCompat.postOnAnimation(v1, v0);
        v0 = 1;
        v1.mPostedAnimatorRunner = v0; // boolean
        return;
    }

     void method_31897() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDispatchItemsChangedEvent; // boolean
        v0 |= v2;
        v1.mDispatchItemsChangedEvent = v0; // boolean
        v0 = 1;
        v1.mDataSetHasChangedAfterLayout = v0; // boolean
        androidx.recyclerview.widget.RecyclerView.markKnownViewsInvalid(v1);
        return;
    }

     void method_31899() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = 0;
        v1 = 8192;
        androidx.recyclerview.widget.RecyclerView$ViewHolder.setFlags(v4, v0, v1);
        v0 = v3.mState; // androidx.recyclerview.widget.RecyclerView$State
        v0 = v0.mTrackOldChangeHolders; // boolean
        if (v0 == null) goto L_005a;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isUpdated -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isUpdated(v4);
        v0 = result;
        if (v0 == null) goto L_005a;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isRemoved -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isRemoved(v4);
        v0 = result;
        if (v0 != null) goto L_005a;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore(v4);
        v0 = result;
        if (v0 != null) goto L_005a;
        // virtual: androidx.recyclerview.widget.RecyclerView.getChangedHolderKey -> long
        result = androidx.recyclerview.widget.RecyclerView.getChangedHolderKey(v3, v4);
        v0 = result;
        v2 = v3.mViewInfoStore; // androidx.recyclerview.widget.ViewInfoStore
        androidx.recyclerview.widget.ViewInfoStore.addToOldChangeHolders(v2, v0, v1, v4);
        v0 = v3.mViewInfoStore; // androidx.recyclerview.widget.ViewInfoStore
        androidx.recyclerview.widget.ViewInfoStore.addToPreLayout(v0, v4, v5);
        return;
    }

     void method_31903() {
        v2 = this;
        v0 = v2.mItemAnimator; // androidx.recyclerview.widget.RecyclerView$ItemAnimator
        if (v0 == null) goto L_0012;
        androidx.recyclerview.widget.RecyclerView$ItemAnimator.endAnimations(v0);
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 == null) goto L_0032;
        v1 = v2.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$LayoutManager.removeAndRecycleAllViews(v0, v1);
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = v2.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$LayoutManager.removeAndRecycleScrapInt(v0, v1);
        v0 = v2.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$Recycler.clear(v0);
        return;
    }

     void method_31904() {
        v3 = this;
        v4 = v9;
        androidx.recyclerview.widget.RecyclerView.startInterceptRequestLayout(v3);
        v0 = v3.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.removeViewIfHidden -> boolean
        result = androidx.recyclerview.widget.ChildHelper.removeViewIfHidden(v0, v4);
        v0 = result;
        if (v0 == null) goto L_003a;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v4);
        v1 = result;
        v2 = v3.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$Recycler.unscrapView(v2, v1);
        v2 = v3.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$Recycler.recycleViewHolderInternal(v2, v1);
        v1 = v0 ^ 1;
        androidx.recyclerview.widget.RecyclerView.stopInterceptRequestLayout(v3, v1);
        return v0;
    }

    protected void method_31906() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v5);
        v0 = result;
        if (v0 == null) goto L_0078;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.isTmpDetached -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.isTmpDetached(v0);
        v1 = result;
        if (v1 == null) goto L_002c;
        androidx.recyclerview.widget.RecyclerView$ViewHolder.clearTmpDetachFlag(v0);
        goto L_0078;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore(v0);
        v1 = result;
        if (v1 == null) goto L_003a;
        goto L_0078;
        v1 = new java.lang.IllegalArgumentException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Called removeDetachedView with a view which is not flagged as tmp detached.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        // virtual: androidx.recyclerview.widget.RecyclerView.exceptionLabel -> java.lang.String
        result = androidx.recyclerview.widget.RecyclerView.exceptionLabel(v4);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
        android.view.View.clearAnimation(v5);
        androidx.recyclerview.widget.RecyclerView.dispatchChildDetached(v4, v5);
        android.view.ViewGroup.removeDetachedView(v4, v5, v6);
        return;
    }

    public void method_31907() {
        v2 = this;
        v3 = v8;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 == null) goto L_001c;
        v1 = "Cannot remove item decoration during a scroll  or layout";
        androidx.recyclerview.widget.RecyclerView$LayoutManager.assertNotInLayoutOrScroll(v0, v1);
        v0 = v2.mItemDecorations; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v3);
        v0 = v2.mItemDecorations; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_0050;
        // virtual: androidx.recyclerview.widget.RecyclerView.getOverScrollMode -> int
        result = androidx.recyclerview.widget.RecyclerView.getOverScrollMode(v2);
        v0 = result;
        v1 = 2;
        if (v0 != v1) goto L_0048;
        v0 = 1;
        goto L_004a;
        v0 = 0;
        androidx.recyclerview.widget.RecyclerView.setWillNotDraw(v2, v0);
        androidx.recyclerview.widget.RecyclerView.markItemDecorInsetsDirty(v2);
        androidx.recyclerview.widget.RecyclerView.requestLayout(v2);
        return;
    }

    public void method_31908() {
        v4 = this;
        v5 = v10;
        // virtual: androidx.recyclerview.widget.RecyclerView.getItemDecorationCount -> int
        result = androidx.recyclerview.widget.RecyclerView.getItemDecorationCount(v4);
        v0 = result;
        if (v5 < 0) goto L_0028;
        if (v5 >= v0) goto L_0028;
        // virtual: androidx.recyclerview.widget.RecyclerView.getItemDecorationAt -> androidx.recyclerview.widget.RecyclerView$ItemDecoration
        result = androidx.recyclerview.widget.RecyclerView.getItemDecorationAt(v4, v5);
        v1 = result;
        androidx.recyclerview.widget.RecyclerView.removeItemDecoration(v4, v1);
        return;
        v1 = new java.lang.IndexOutOfBoundsException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v5);
        v3 = " is an invalid index for size ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IndexOutOfBoundsException(v2); */ java.lang.IndexOutOfBoundsException.<init>(v1, v2);
        throw v1;
    }

    public void method_31909() {
        v1 = this;
        v2 = v7;
        v0 = v1.mOnChildAttachStateListeners; // java.util.List
        if (v0 != null) goto L_0012;
        return;
        // interface: java.util.List.remove -> boolean
        result = java.util.List.remove(v0, v2);
        return;
    }

    public void method_31910() {
        v1 = this;
        v2 = v7;
        v0 = v1.mOnItemTouchListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v2);
        v0 = v1.mActiveOnItemTouchListener; // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
        if (v0 != v2) goto L_0020;
        v0 = 0;
        v1.mActiveOnItemTouchListener = v0; // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
        return;
    }

    public void method_31911() {
        v1 = this;
        v2 = v7;
        v0 = v1.mScrollListeners; // java.util.List
        if (v0 == null) goto L_0016;
        // interface: java.util.List.remove -> boolean
        result = java.util.List.remove(v0, v2);
        return;
    }

     void method_31913() {
        v9 = this;
        v0 = v9.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getChildCount(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0088;
        v2 = v9.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper.getChildAt(v2, v1);
        v2 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.getChildViewHolder -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolder(v9, v2);
        v3 = result;
        if (v3 == null) goto L_0082;
        v4 = v3.mShadowingHolder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        if (v4 == null) goto L_0082;
        v4 = v3.mShadowingHolder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v4 = v4.itemView; // android.view.View
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v2);
        v5 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v2);
        v6 = result;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v4);
        v7 = result;
        if (v5 != v7) goto L_0066;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v4);
        v7 = result;
        if (v6 == v7) goto L_0082;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v4);
        v7 = result;
        v7 += v5;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v4);
        v8 = result;
        v8 += v6;
        android.view.View.layout(v4, v5, v6, v7, v8);
        v1 = v1 + 1;
        goto L_0012;
        return;
    }

    public void method_31914() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = v2.mState; // androidx.recyclerview.widget.RecyclerView$State
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.onRequestChildFocus -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.onRequestChildFocus(v0, v2, v1, v3, v4);
        v0 = result;
        if (v0 != null) goto L_002a;
        if (v4 == null) goto L_002a;
        androidx.recyclerview.widget.RecyclerView.requestChildOnScreen(v2, v3, v4);
        android.view.ViewGroup.requestChildFocus(v2, v3, v4);
        return;
    }

    public void method_31916() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.requestChildRectangleOnScreen -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.requestChildRectangleOnScreen(v0, v1, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public void method_31917() {
        v3 = this;
        v4 = v9;
        v0 = v3.mOnItemTouchListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0036;
        v2 = v3.mOnItemTouchListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.recyclerview.widget.RecyclerView$OnItemTouchListener) v0;
        androidx.recyclerview.widget.RecyclerView$OnItemTouchListener.onRequestDisallowInterceptTouchEvent(v2, v4);
        v1 = v1 + 1;
        goto L_0016;
        android.view.ViewGroup.requestDisallowInterceptTouchEvent(v3, v4);
        return;
    }

    public void method_31919() {
        v1 = this;
        v0 = v1.mInterceptRequestLayoutDepth; // int
        if (v0 != null) goto L_001c;
        v0 = v1.mLayoutFrozen; // boolean
        if (v0 != null) goto L_001c;
        android.view.ViewGroup.requestLayout(v1);
        goto L_0022;
        v0 = 1;
        v1.mLayoutWasDefered = v0; // boolean
        return;
    }

     void method_31923() {
        v4 = this;
        v0 = v4.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0042;
        v2 = v4.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt(v2, v1);
        v2 = result;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v2);
        v2 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore(v2);
        v3 = result;
        if (v3 != null) goto L_003c;
        androidx.recyclerview.widget.RecyclerView$ViewHolder.saveOldPosition(v2);
        v1 = v1 + 1;
        goto L_0012;
        return;
    }

    public void method_31924() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = v5.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 != null) goto L_0028;
        v0 = "RecyclerView";
        v1 = "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v0, v1);
        return;
        v1 = v5.mLayoutFrozen; // boolean
        if (v1 == null) goto L_0032;
        return;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally(v0);
        v0 = result;
        v1 = v5.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically(v1);
        v1 = result;
        if (v0 != null) goto L_004e;
        if (v1 == null) goto L_0068;
        v2 = 0;
        if (v0 == null) goto L_0058;
        v3 = v6;
        goto L_005a;
        v3 = 0;
        if (v1 == null) goto L_0060;
        v2 = v7;
        v4 = 0;
        // virtual: androidx.recyclerview.widget.RecyclerView.scrollByInternal -> boolean
        result = androidx.recyclerview.widget.RecyclerView.scrollByInternal(v5, v3, v2, v4);
        return;
    }

     void method_31925() {
        v18 = this;
        v19 = v26;
        v20 = v27;
        v21 = v28;
        v7 = v18;
        v8 = v19;
        v9 = v20;
        v10 = v21;
        v0 = 0;
        v1 = 0;
        v2 = 0;
        v3 = 0;
        androidx.recyclerview.widget.RecyclerView.consumePendingUpdateOperations(v18);
        v4 = v7.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        v11 = 1;
        v12 = 0;
        if (v4 == null) goto L_0062;
        v4 = v7.mScrollStepConsumed; // int[]
        androidx.recyclerview.widget.RecyclerView.scrollStep(v7, v8, v9, v4);
        v4 = v7.mScrollStepConsumed; // int[]
        v2 = v0[v4];
        v3 = v0[v4];
        v0 = v8 - v2;
        v1 = v9 - v3;
        v13 = v0;
        v14 = v1;
        v15 = v2;
        v6 = v3;
        goto L_006a;
        v13 = v0;
        v14 = v1;
        v15 = v2;
        v6 = v3;
        v0 = v7.mItemDecorations; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_0080;
        androidx.recyclerview.widget.RecyclerView.invalidate(v18);
        v5 = v7.mScrollOffset; // int[]
        v16 = 0;
        v0 = v18;
        v1 = v15;
        v2 = v6;
        v3 = v13;
        v4 = v14;
        v17 = v6;
        v6 = v16;
        result = androidx.recyclerview.widget.RecyclerView.dispatchNestedScroll(v0, v1, v2, v3, v4, v5, v6); // boolean
        v0 = result;
        if (v0 == null) goto L_0104;
        v0 = v7.mLastTouchX; // int
        v1 = v7.mScrollOffset; // int[]
        v2 = v0[v1];
        v0 -= v2;
        v7.mLastTouchX = v0; // int
        v0 = v7.mLastTouchY; // int
        v2 = v0[v1];
        v0 -= v2;
        v7.mLastTouchY = v0; // int
        if (v10 == null) goto L_00de;
        v0 = v0[v1];
        v0 = (float) v0;
        v1 = v0[v1];
        v1 = (float) v1;
        android.view.MotionEvent.offsetLocation(v10, v0, v1);
        v0 = v7.mNestedOffsets; // int[]
        v1 = v0[v0];
        v2 = v7.mScrollOffset; // int[]
        v3 = v0[v2];
        v1 += v3;
        v0[v0] = v1;
        v1 = v0[v0];
        v2 = v0[v2];
        v1 += v2;
        v0[v0] = v1;
        goto L_0146;
        result = androidx.recyclerview.widget.RecyclerView.getOverScrollMode(v18); // int
        v0 = result;
        v1 = 2;
        if (v0 == v1) goto L_0146;
        if (v10 == null) goto L_0140;
        v0 = 8194;
        // static: androidx.core.view.MotionEventCompat.isFromSource -> boolean
        result = androidx.core.view.MotionEventCompat.isFromSource(v10, v0);
        v0 = result;
        if (v0 != null) goto L_0140;
        result = android.view.MotionEvent.getX(v21); // float
        v0 = result;
        v1 = (float) v13;
        result = android.view.MotionEvent.getY(v21); // float
        v2 = result;
        v3 = (float) v14;
        androidx.recyclerview.widget.RecyclerView.pullGlows(v7, v0, v1, v2, v3);
        androidx.recyclerview.widget.RecyclerView.considerReleasingGlowsOnScroll(v18, v19, v20);
        if (v15 != null) goto L_0154;
        v3 = v17;
        if (v3 == null) goto L_015e;
        goto L_0158;
        v3 = v17;
        androidx.recyclerview.widget.RecyclerView.dispatchOnScrolled(v7, v15, v3);
        result = androidx.recyclerview.widget.RecyclerView.awakenScrollBars(v18); // boolean
        v0 = result;
        if (v0 != null) goto L_0170;
        androidx.recyclerview.widget.RecyclerView.invalidate(v18);
        if (v15 != null) goto L_017c;
        if (v3 == null) goto L_017a;
        goto L_017c;
        v11 = 0;
        return v11;
    }

     void method_31926() {
        v5 = this;
        v6 = v13;
        v7 = v14;
        v8 = v15;
        androidx.recyclerview.widget.RecyclerView.startInterceptRequestLayout(v5);
        androidx.recyclerview.widget.RecyclerView.onEnterLayoutOrScroll(v5);
        v0 = "RV Scroll";
        androidx.core.os.TraceCompat.beginSection(v0);
        v0 = v5.mState; // androidx.recyclerview.widget.RecyclerView$State
        androidx.recyclerview.widget.RecyclerView.fillRemainingScrollValues(v5, v0);
        v0 = 0;
        v1 = 0;
        if (v6 == null) goto L_004e;
        v2 = v5.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v3 = v5.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        v4 = v5.mState; // androidx.recyclerview.widget.RecyclerView$State
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.scrollHorizontallyBy -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.scrollHorizontallyBy(v2, v6, v3, v4);
        v0 = result;
        if (v7 == null) goto L_0066;
        v2 = v5.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v3 = v5.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        v4 = v5.mState; // androidx.recyclerview.widget.RecyclerView$State
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.scrollVerticallyBy -> int
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.scrollVerticallyBy(v2, v7, v3, v4);
        v1 = result;
        androidx.core.os.TraceCompat.endSection();
        androidx.recyclerview.widget.RecyclerView.repositionShadowingViews(v5);
        androidx.recyclerview.widget.RecyclerView.onExitLayoutOrScroll(v5);
        v2 = 0;
        androidx.recyclerview.widget.RecyclerView.stopInterceptRequestLayout(v5, v2);
        if (v8 == null) goto L_008e;
        v0[v8] = v0;
        v2 = 1;
        v0[v8] = v1;
        return;
    }

    public void method_31927() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = "RecyclerView";
        v1 = "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v0, v1);
        return;
    }

    public void method_31928() {
        v2 = this;
        v3 = v8;
        v0 = v2.mLayoutFrozen; // boolean
        if (v0 == null) goto L_0012;
        return;
        androidx.recyclerview.widget.RecyclerView.stopScroll(v2);
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 != null) goto L_0034;
        v0 = "RecyclerView";
        v1 = "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v0, v1);
        return;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.scrollToPosition(v0, v3);
        // virtual: androidx.recyclerview.widget.RecyclerView.awakenScrollBars -> boolean
        result = androidx.recyclerview.widget.RecyclerView.awakenScrollBars(v2);
        return;
    }

    public void method_31929() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.recyclerview.widget.RecyclerView.shouldDeferAccessibilityEvent -> boolean
        result = androidx.recyclerview.widget.RecyclerView.shouldDeferAccessibilityEvent(v1, v2);
        v0 = result;
        if (v0 == null) goto L_0016;
        return;
        android.view.ViewGroup.sendAccessibilityEventUnchecked(v1, v2);
        return;
    }

    public void method_31930() {
        v0 = this;
        v1 = v6;
        v0.mAccessibilityDelegate = v1; // androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate
        androidx.core.view.ViewCompat.setAccessibilityDelegate(v0, v1);
        return;
    }

    public void method_31931() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        androidx.recyclerview.widget.RecyclerView.setLayoutFrozen(v2, v0);
        v1 = 1;
        androidx.recyclerview.widget.RecyclerView.setAdapterInternal(v2, v3, v0, v1);
        androidx.recyclerview.widget.RecyclerView.processDataSetCompletelyChanged(v2, v0);
        androidx.recyclerview.widget.RecyclerView.requestLayout(v2);
        return;
    }

    public void method_31933() {
        v1 = this;
        v2 = v7;
        v0 = v1.mChildDrawingOrderCallback; // androidx.recyclerview.widget.RecyclerView$ChildDrawingOrderCallback
        if (v2 != v0) goto L_0012;
        return;
        v1.mChildDrawingOrderCallback = v2; // androidx.recyclerview.widget.RecyclerView$ChildDrawingOrderCallback
        if (v2 == null) goto L_001e;
        v0 = 1;
        goto L_0020;
        v0 = 0;
        androidx.recyclerview.widget.RecyclerView.setChildrenDrawingOrderEnabled(v1, v0);
        return;
    }

     void method_31934() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.recyclerview.widget.RecyclerView.isComputingLayout -> boolean
        result = androidx.recyclerview.widget.RecyclerView.isComputingLayout(v1);
        v0 = result;
        if (v0 == null) goto L_002a;
        v2.mPendingAccessibilityState = v3; // int
        v0 = v1.mPendingAccessibilityImportanceChange; // java.util.List
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v2);
        v0 = 0;
        return v0;
        v0 = v2.itemView; // android.view.View
        androidx.core.view.ViewCompat.setImportantForAccessibility(v0, v3);
        v0 = 1;
        return v0;
    }

    public void method_31936() {
        v1 = this;
        v2 = v7;
        v0 = v1.mClipToPadding; // boolean
        if (v2 == v0) goto L_0016;
        androidx.recyclerview.widget.RecyclerView.invalidateGlows(v1);
        v1.mClipToPadding = v2; // boolean
        android.view.ViewGroup.setClipToPadding(v1, v2);
        v0 = v1.mFirstLayoutComplete; // boolean
        if (v0 == null) goto L_002e;
        androidx.recyclerview.widget.RecyclerView.requestLayout(v1);
        return;
    }

    public void method_31938() {
        v0 = this;
        v1 = v6;
        // static: androidx.core.util.Preconditions.checkNotNull -> java.lang.Object
        result = androidx.core.util.Preconditions.checkNotNull(v1);
        v0.mEdgeEffectFactory = v1; // androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory
        androidx.recyclerview.widget.RecyclerView.invalidateGlows(v0);
        return;
    }

    public void method_31940() {
        v0 = this;
        v1 = v6;
        v0.mHasFixedSize = v1; // boolean
        return;
    }

    public void method_31941() {
        v2 = this;
        v3 = v8;
        v0 = v2.mItemAnimator; // androidx.recyclerview.widget.RecyclerView$ItemAnimator
        if (v0 == null) goto L_0022;
        androidx.recyclerview.widget.RecyclerView$ItemAnimator.endAnimations(v0);
        v0 = v2.mItemAnimator; // androidx.recyclerview.widget.RecyclerView$ItemAnimator
        v1 = 0;
        androidx.recyclerview.widget.RecyclerView$ItemAnimator.setListener(v0, v1);
        v2.mItemAnimator = v3; // androidx.recyclerview.widget.RecyclerView$ItemAnimator
        if (v3 == null) goto L_0034;
        v0 = v2.mItemAnimatorListener; // androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemAnimatorListener
        androidx.recyclerview.widget.RecyclerView$ItemAnimator.setListener(v3, v0);
        return;
    }

    public void method_31942() {
        v1 = this;
        v2 = v7;
        v0 = v1.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$Recycler.setViewCacheSize(v0, v2);
        return;
    }

    public void method_31943() {
        v10 = this;
        v11 = v16;
        v0 = v10.mLayoutFrozen; // boolean
        if (v11 == v0) goto L_007c;
        v0 = "Do not setLayoutFrozen in layout or scroll";
        androidx.recyclerview.widget.RecyclerView.assertNotInLayoutOrScroll(v10, v0);
        if (v11 != null) goto L_004a;
        v0 = 0;
        v10.mLayoutFrozen = v0; // boolean
        v1 = v10.mLayoutWasDefered; // boolean
        if (v1 == null) goto L_0044;
        v1 = v10.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v1 == null) goto L_0044;
        v1 = v10.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        if (v1 == null) goto L_0044;
        androidx.recyclerview.widget.RecyclerView.requestLayout(v10);
        v10.mLayoutWasDefered = v0; // boolean
        goto L_007c;
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v0 = result;
        v6 = 3;
        v7 = 0;
        v8 = 0;
        v9 = 0;
        v2 = v0;
        v4 = v0;
        result = android.view.MotionEvent.obtain(v2, v3, v4, v5, v6, v7, v8, v9); // android.view.MotionEvent
        v2 = result;
        // virtual: androidx.recyclerview.widget.RecyclerView.onTouchEvent -> boolean
        result = androidx.recyclerview.widget.RecyclerView.onTouchEvent(v10, v2);
        v3 = 1;
        v10.mLayoutFrozen = v3; // boolean
        v10.mIgnoreMotionEventTillDown = v3; // boolean
        androidx.recyclerview.widget.RecyclerView.stopScroll(v10);
        return;
    }

    public void method_31944() {
        v3 = this;
        v4 = v9;
        v0 = v3.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v4 != v0) goto L_0012;
        return;
        androidx.recyclerview.widget.RecyclerView.stopScroll(v3);
        v0 = v3.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 == null) goto L_007c;
        v0 = v3.mItemAnimator; // androidx.recyclerview.widget.RecyclerView$ItemAnimator
        if (v0 == null) goto L_002e;
        androidx.recyclerview.widget.RecyclerView$ItemAnimator.endAnimations(v0);
        v0 = v3.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = v3.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$LayoutManager.removeAndRecycleAllViews(v0, v1);
        v0 = v3.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = v3.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$LayoutManager.removeAndRecycleScrapInt(v0, v1);
        v0 = v3.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$Recycler.clear(v0);
        v0 = v3.mIsAttached; // boolean
        if (v0 == null) goto L_006a;
        v0 = v3.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = v3.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$LayoutManager.dispatchDetachedFromWindow(v0, v3, v1);
        v0 = v3.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        v1 = 0;
        androidx.recyclerview.widget.RecyclerView$LayoutManager.setRecyclerView(v0, v1);
        v3.mLayout = v1; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        goto L_0086;
        v0 = v3.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$Recycler.clear(v0);
        v0 = v3.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        androidx.recyclerview.widget.ChildHelper.removeAllViewsUnfiltered(v0);
        v3.mLayout = v4; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v4 == null) goto L_010c;
        v0 = v4.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        if (v0 != null) goto L_00be;
        v0 = v3.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        androidx.recyclerview.widget.RecyclerView$LayoutManager.setRecyclerView(v0, v3);
        v0 = v3.mIsAttached; // boolean
        if (v0 == null) goto L_010c;
        v0 = v3.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        androidx.recyclerview.widget.RecyclerView$LayoutManager.dispatchAttachedToWindow(v0, v3);
        goto L_010c;
        v0 = new java.lang.IllegalArgumentException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "LayoutManager ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v2 = " is already attached to a RecyclerView:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v4.mRecyclerView; // androidx.recyclerview.widget.RecyclerView
        // virtual: androidx.recyclerview.widget.RecyclerView.exceptionLabel -> java.lang.String
        result = androidx.recyclerview.widget.RecyclerView.exceptionLabel(v2);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = v3.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$Recycler.updateViewCacheSize(v0);
        androidx.recyclerview.widget.RecyclerView.requestLayout(v3);
        return;
    }

    public void method_31946() {
        v1 = this;
        v2 = v7;
        // direct: androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper -> androidx.core.view.NestedScrollingChildHelper
        result = androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper(v1);
        v0 = result;
        androidx.core.view.NestedScrollingChildHelper.setNestedScrollingEnabled(v0, v2);
        return;
    }

    public void method_31947() {
        v0 = this;
        v1 = v6;
        v0.mOnFlingListener = v1; // androidx.recyclerview.widget.RecyclerView$OnFlingListener
        return;
    }

    public void method_31948() {
        v0 = this;
        v1 = v6;
        v0.mScrollListener = v1; // androidx.recyclerview.widget.RecyclerView$OnScrollListener
        return;
    }

    public void method_31949() {
        v0 = this;
        v1 = v6;
        v0.mPreserveFocusAfterLayout = v1; // boolean
        return;
    }

    public void method_31950() {
        v1 = this;
        v2 = v7;
        v0 = v1.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$Recycler.setRecycledViewPool(v0, v2);
        return;
    }

    public void method_31951() {
        v0 = this;
        v1 = v6;
        v0.mRecyclerListener = v1; // androidx.recyclerview.widget.RecyclerView$RecyclerListener
        return;
    }

     void method_31953() {
        v1 = this;
        v2 = v7;
        v0 = v1.mScrollState; // int
        if (v2 != v0) goto L_0012;
        return;
        v1.mScrollState = v2; // int
        v0 = 2;
        if (v2 == v0) goto L_0022;
        androidx.recyclerview.widget.RecyclerView.stopScrollersInternal(v1);
        androidx.recyclerview.widget.RecyclerView.dispatchOnScrollStateChanged(v1, v2);
        return;
    }

    public void method_31954() {
        v3 = this;
        v4 = v9;
        // virtual: androidx.recyclerview.widget.RecyclerView.getContext -> android.content.Context
        result = androidx.recyclerview.widget.RecyclerView.getContext(v3);
        v0 = result;
        // static: android.view.ViewConfiguration.get -> android.view.ViewConfiguration
        result = android.view.ViewConfiguration.get(v0);
        v0 = result;
        switch (v4) { /* packed/sparse-switch */ }
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "setScrollingTouchSlop(): bad argument constant ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        v2 = "; using default value";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "RecyclerView";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v2, v1);
        goto L_006a;
        // virtual: android.view.ViewConfiguration.getScaledPagingTouchSlop -> int
        result = android.view.ViewConfiguration.getScaledPagingTouchSlop(v0);
        v1 = result;
        v3.mTouchSlop = v1; // int
        goto L_0078;
        // virtual: android.view.ViewConfiguration.getScaledTouchSlop -> int
        result = android.view.ViewConfiguration.getScaledTouchSlop(v0);
        v1 = result;
        v3.mTouchSlop = v1; // int
        return;
        v0 = v0;
        goto L_0084;
        v0 = new byte();
    }

    public void method_31955() {
        v1 = this;
        v2 = v7;
        v0 = v1.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$Recycler.setViewCacheExtension(v0, v2);
        return;
    }

     void method_31957() {
        v2 = this;
        v3 = v8;
        // virtual: androidx.recyclerview.widget.RecyclerView.isComputingLayout -> boolean
        result = androidx.recyclerview.widget.RecyclerView.isComputingLayout(v2);
        v0 = result;
        if (v0 == null) goto L_0036;
        v0 = 0;
        if (v3 == null) goto L_0022;
        // static: androidx.core.view.accessibility.AccessibilityEventCompat.getContentChangeTypes -> int
        result = androidx.core.view.accessibility.AccessibilityEventCompat.getContentChangeTypes(v3);
        v0 = result;
        if (v0 != null) goto L_0028;
        v0 = 0;
        v1 = v2.mEatenAccessibilityChangeFlags; // int
        v1 |= v0;
        v2.mEatenAccessibilityChangeFlags = v1; // int
        v1 = 1;
        return v1;
        v0 = 0;
        return v0;
    }

    public void method_31958() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        androidx.recyclerview.widget.RecyclerView.smoothScrollBy(v1, v2, v3, v0);
        return;
    }

    public void method_31959() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 != null) goto L_002c;
        v0 = "RecyclerView";
        v1 = "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v0, v1);
        return;
        v1 = v2.mLayoutFrozen; // boolean
        if (v1 == null) goto L_0036;
        return;
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollHorizontally(v0);
        v0 = result;
        if (v0 != null) goto L_0044;
        v3 = 0;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        // virtual: androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically -> boolean
        result = androidx.recyclerview.widget.RecyclerView$LayoutManager.canScrollVertically(v0);
        v0 = result;
        if (v0 != null) goto L_0056;
        v4 = 0;
        if (v3 != null) goto L_005e;
        if (v4 == null) goto L_0068;
        v0 = v2.mViewFlinger; // androidx.recyclerview.widget.RecyclerView$ViewFlinger
        androidx.recyclerview.widget.RecyclerView$ViewFlinger.smoothScrollBy(v0, v3, v4, v5);
        return;
    }

    public void method_31960() {
        v2 = this;
        v3 = v8;
        v0 = v2.mLayoutFrozen; // boolean
        if (v0 == null) goto L_0012;
        return;
        v0 = v2.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v0 != null) goto L_002e;
        v0 = "RecyclerView";
        v1 = "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v0, v1);
        return;
        v1 = v2.mState; // androidx.recyclerview.widget.RecyclerView$State
        androidx.recyclerview.widget.RecyclerView$LayoutManager.smoothScrollToPosition(v0, v2, v1, v3);
        return;
    }

     void method_31961() {
        v2 = this;
        v0 = v2.mInterceptRequestLayoutDepth; // int
        v1 = 1;
        v0 += v1;
        v2.mInterceptRequestLayoutDepth = v0; // int
        if (v0 != v1) goto L_0022;
        v0 = v2.mLayoutFrozen; // boolean
        if (v0 != null) goto L_0022;
        v0 = 0;
        v2.mLayoutWasDefered = v0; // boolean
        return;
    }

    public void method_31962() {
        v1 = this;
        v2 = v7;
        // direct: androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper -> androidx.core.view.NestedScrollingChildHelper
        result = androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper(v1);
        v0 = result;
        // virtual: androidx.core.view.NestedScrollingChildHelper.startNestedScroll -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.startNestedScroll(v0, v2);
        v0 = result;
        return v0;
    }

    public void method_31963() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // direct: androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper -> androidx.core.view.NestedScrollingChildHelper
        result = androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper(v1);
        v0 = result;
        // virtual: androidx.core.view.NestedScrollingChildHelper.startNestedScroll -> boolean
        result = androidx.core.view.NestedScrollingChildHelper.startNestedScroll(v0, v2, v3);
        v0 = result;
        return v0;
    }

     void method_31964() {
        v3 = this;
        v4 = v9;
        v0 = v3.mInterceptRequestLayoutDepth; // int
        v1 = 1;
        if (v0 >= v1) goto L_0016;
        v3.mInterceptRequestLayoutDepth = v1; // int
        v0 = 0;
        if (v4 != null) goto L_0028;
        v2 = v3.mLayoutFrozen; // boolean
        if (v2 != null) goto L_0028;
        v3.mLayoutWasDefered = v0; // boolean
        v2 = v3.mInterceptRequestLayoutDepth; // int
        if (v2 != v1) goto L_0066;
        if (v4 == null) goto L_005a;
        v2 = v3.mLayoutWasDefered; // boolean
        if (v2 == null) goto L_005a;
        v2 = v3.mLayoutFrozen; // boolean
        if (v2 != null) goto L_005a;
        v2 = v3.mLayout; // androidx.recyclerview.widget.RecyclerView$LayoutManager
        if (v2 == null) goto L_005a;
        v2 = v3.mAdapter; // androidx.recyclerview.widget.RecyclerView$Adapter
        if (v2 == null) goto L_005a;
        androidx.recyclerview.widget.RecyclerView.dispatchLayout(v3);
        v2 = v3.mLayoutFrozen; // boolean
        if (v2 != null) goto L_0066;
        v3.mLayoutWasDefered = v0; // boolean
        v0 = v3.mInterceptRequestLayoutDepth; // int
        v0 -= v1;
        v3.mInterceptRequestLayoutDepth = v0; // int
        return;
    }

    public void method_31965() {
        v1 = this;
        // direct: androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper -> androidx.core.view.NestedScrollingChildHelper
        result = androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper(v1);
        v0 = result;
        androidx.core.view.NestedScrollingChildHelper.stopNestedScroll(v0);
        return;
    }

    public void method_31966() {
        v1 = this;
        v2 = v7;
        // direct: androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper -> androidx.core.view.NestedScrollingChildHelper
        result = androidx.recyclerview.widget.RecyclerView.getScrollingChildHelper(v1);
        v0 = result;
        androidx.core.view.NestedScrollingChildHelper.stopNestedScroll(v0, v2);
        return;
    }

    public void method_31967() {
        v1 = this;
        v0 = 0;
        androidx.recyclerview.widget.RecyclerView.setScrollState(v1, v0);
        androidx.recyclerview.widget.RecyclerView.stopScrollersInternal(v1);
        return;
    }

    public void method_31969() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        androidx.recyclerview.widget.RecyclerView.setLayoutFrozen(v1, v0);
        v0 = 1;
        androidx.recyclerview.widget.RecyclerView.setAdapterInternal(v1, v2, v0, v3);
        androidx.recyclerview.widget.RecyclerView.processDataSetCompletelyChanged(v1, v0);
        androidx.recyclerview.widget.RecyclerView.requestLayout(v1);
        return;
    }

     void method_31971() {
        v7 = this;
        v8 = v15;
        v9 = v16;
        v10 = v17;
        v0 = v7.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount -> int
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildCount(v0);
        v0 = result;
        v1 = v8 + v9;
        v2 = 0;
        if (v2 >= v0) goto L_0082;
        v3 = v7.mChildHelper; // androidx.recyclerview.widget.ChildHelper
        // virtual: androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt -> android.view.View
        result = androidx.recyclerview.widget.ChildHelper.getUnfilteredChildAt(v3, v2);
        v3 = result;
        // static: androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt -> androidx.recyclerview.widget.RecyclerView$ViewHolder
        result = androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(v3);
        v4 = result;
        if (v4 == null) goto L_007c;
        // virtual: androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore -> boolean
        result = androidx.recyclerview.widget.RecyclerView$ViewHolder.shouldIgnore(v4);
        v5 = result;
        if (v5 == null) goto L_004c;
        goto L_007c;
        v5 = v4.mPosition; // int
        if (v5 < v8) goto L_007c;
        v5 = v4.mPosition; // int
        if (v5 >= v1) goto L_007c;
        v5 = 2;
        androidx.recyclerview.widget.RecyclerView$ViewHolder.addFlags(v4, v5);
        androidx.recyclerview.widget.RecyclerView$ViewHolder.addChangePayload(v4, v10);
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v3);
        v5 = result;
        v5 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) v0;
        v6 = 1;
        v5.mInsetsDirty = v6; // boolean
        v2 = v2 + 1;
        goto L_0022;
        v2 = v7.mRecycler; // androidx.recyclerview.widget.RecyclerView$Recycler
        androidx.recyclerview.widget.RecyclerView$Recycler.viewRangeUpdate(v2, v8, v9);
        return;
    }

}
