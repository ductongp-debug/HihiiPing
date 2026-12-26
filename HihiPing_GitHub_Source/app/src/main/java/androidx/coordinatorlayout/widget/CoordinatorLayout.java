package androidx.coordinatorlayout.widget;

// Decompiled from: Landroidx/coordinatorlayout/widget/CoordinatorLayout;
public class CoordinatorLayout extends android.view.ViewGroup implements androidx.core.view.NestedScrollingParent2 {

    // --- Static Fields ---
    static final java.lang.Class[] CONSTRUCTOR_PARAMS;
    static final int EVENT_NESTED_SCROLL;
    static final int EVENT_PRE_DRAW;
    static final int EVENT_VIEW_REMOVED;
    static java.lang.String TAG;
    static final java.util.Comparator TOP_SORTED_CHILDREN_COMPARATOR;
    private static final int TYPE_ON_INTERCEPT;
    private static final int TYPE_ON_TOUCH;
    static final java.lang.String WIDGET_PACKAGE_NAME;
    static final java.lang.ThreadLocal sConstructors;
    private static final androidx.core.util.Pools$Pool sRectPool;

    // --- Instance Fields ---
    private androidx.core.view.OnApplyWindowInsetsListener mApplyWindowInsetsListener;
    private android.view.View mBehaviorTouchView;
    private final androidx.coordinatorlayout.widget.DirectedAcyclicGraph mChildDag;
    private final java.util.List mDependencySortedChildren;
    private boolean mDisallowInterceptReset;
    private boolean mDrawStatusBarBackground;
    private boolean mIsAttachedToWindow;
    private int[] mKeylines;
    private androidx.core.view.WindowInsetsCompat mLastInsets;
    private boolean mNeedsPreDrawListener;
    private final androidx.core.view.NestedScrollingParentHelper mNestedScrollingParentHelper;
    private android.view.View mNestedScrollingTarget;
     android.view.ViewGroup$OnHierarchyChangeListener mOnHierarchyChangeListener;
    private androidx.coordinatorlayout.widget.CoordinatorLayout$OnPreDrawListener mOnPreDrawListener;
    private android.graphics.Paint mScrimPaint;
    private android.graphics.drawable.Drawable mStatusBarBackground;
    private final java.util.List mTempDependenciesList;
    private final int[] mTempIntPair;
    private final java.util.List mTempList1;

    static {
        v0 = "CoordinatorLayout";
        androidx.coordinatorlayout.widget.CoordinatorLayout.TAG = v0; // static java.lang.String
        v0 = androidx.coordinatorlayout.widget.CoordinatorLayout.class;
        // virtual: java.lang.Class.getPackage -> java.lang.Package
        result = java.lang.Class.getPackage(v0);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_0026;
        // virtual: java.lang.Package.getName -> java.lang.String
        result = java.lang.Package.getName(v0);
        v2 = result;
        goto L_0028;
        v2 = v1;
        androidx.coordinatorlayout.widget.CoordinatorLayout.WIDGET_PACKAGE_NAME = v2; // static java.lang.String
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 21;
        if (v0 < v2) goto L_0048;
        v0 = new androidx.coordinatorlayout.widget.CoordinatorLayout$ViewElevationComparator();
        v0 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout$ViewElevationComparator(); */ androidx.coordinatorlayout.widget.CoordinatorLayout$ViewElevationComparator.<init>(v0);
        androidx.coordinatorlayout.widget.CoordinatorLayout.TOP_SORTED_CHILDREN_COMPARATOR = v0; // static java.util.Comparator
        goto L_004c;
        androidx.coordinatorlayout.widget.CoordinatorLayout.TOP_SORTED_CHILDREN_COMPARATOR = v1; // static java.util.Comparator
        v0 = 2;
        v0 = new java.lang.Class[v0];
        v1 = 0;
        v2 = android.content.Context.class;
        v0[v0] = v2;
        v1 = 1;
        v2 = android.util.AttributeSet.class;
        v0[v0] = v2;
        androidx.coordinatorlayout.widget.CoordinatorLayout.CONSTRUCTOR_PARAMS = v0; // static java.lang.Class[]
        v0 = new java.lang.ThreadLocal();
        v0 = /* new java.lang.ThreadLocal(); */ java.lang.ThreadLocal.<init>(v0);
        androidx.coordinatorlayout.widget.CoordinatorLayout.sConstructors = v0; // static java.lang.ThreadLocal
        v0 = new androidx.core.util.Pools$SynchronizedPool();
        v1 = 12;
        v0 = /* new androidx.core.util.Pools$SynchronizedPool(v1); */ androidx.core.util.Pools$SynchronizedPool.<init>(v0, v1);
        androidx.coordinatorlayout.widget.CoordinatorLayout.sRectPool = v0; // static androidx.core.util.Pools$Pool
        return;
    }

    public void CoordinatorLayout(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout(v2, v0); */ androidx.coordinatorlayout.widget.CoordinatorLayout.<init>(v1, v2, v0);
        return;
    }

    public void CoordinatorLayout(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = androidx.coordinatorlayout.R$attr.coordinatorLayoutStyle; // static int
        v1 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout(v2, v3, v0); */ androidx.coordinatorlayout.widget.CoordinatorLayout.<init>(v1, v2, v3, v0);
        return;
    }

    public void CoordinatorLayout(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v8 = /* new android.view.ViewGroup(v9, v10, v11); */ android.view.ViewGroup.<init>(v8, v9, v10, v11);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v8.mDependencySortedChildren = v0; // java.util.List
        v0 = new androidx.coordinatorlayout.widget.DirectedAcyclicGraph();
        v0 = /* new androidx.coordinatorlayout.widget.DirectedAcyclicGraph(); */ androidx.coordinatorlayout.widget.DirectedAcyclicGraph.<init>(v0);
        v8.mChildDag = v0; // androidx.coordinatorlayout.widget.DirectedAcyclicGraph
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v8.mTempList1 = v0; // java.util.List
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v8.mTempDependenciesList = v0; // java.util.List
        v0 = 2;
        v0 = new int[v0];
        v8.mTempIntPair = v0; // int[]
        v0 = new androidx.core.view.NestedScrollingParentHelper();
        v0 = /* new androidx.core.view.NestedScrollingParentHelper(v8); */ androidx.core.view.NestedScrollingParentHelper.<init>(v0, v8);
        v8.mNestedScrollingParentHelper = v0; // androidx.core.view.NestedScrollingParentHelper
        v0 = 0;
        if (v11 != null) goto L_007e;
        v1 = androidx.coordinatorlayout.R$styleable.CoordinatorLayout; // static int[]
        v2 = androidx.coordinatorlayout.R$style.Widget_Support_CoordinatorLayout; // static int
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v9, v10, v1, v0, v2);
        v1 = result;
        goto L_008a;
        v1 = androidx.coordinatorlayout.R$styleable.CoordinatorLayout; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v9, v10, v1, v11, v0);
        v1 = result;
        v2 = androidx.coordinatorlayout.R$styleable.CoordinatorLayout_keylines; // static int
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v1, v2, v0);
        v0 = result;
        if (v0 == null) goto L_00e2;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v9);
        v2 = result;
        // virtual: android.content.res.Resources.getIntArray -> int[]
        result = android.content.res.Resources.getIntArray(v2, v0);
        v3 = result;
        v8.mKeylines = v3; // int[]
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v2);
        v3 = result;
        v3 = v3.density; // float
        v4 = v8.mKeylines; // int[]
        v4 = v4.length;
        v5 = 0;
        if (v5 >= v4) goto L_00e2;
        v6 = v8.mKeylines; // int[]
        v7 = v0[v6];
        v7 = (float) v7;
        v7 = v7 * v3;
        v7 = (int) v7;
        v0[v6] = v7;
        v5 = v5 + 1;
        goto L_00c4;
        v2 = androidx.coordinatorlayout.R$styleable.CoordinatorLayout_statusBarBackground; // static int
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v1, v2);
        v2 = result;
        v8.mStatusBarBackground = v2; // android.graphics.drawable.Drawable
        android.content.res.TypedArray.recycle(v1);
        androidx.coordinatorlayout.widget.CoordinatorLayout.setupForInsets(v8);
        v2 = new androidx.coordinatorlayout.widget.CoordinatorLayout$HierarchyChangeListener();
        v2 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout$HierarchyChangeListener(v8); */ androidx.coordinatorlayout.widget.CoordinatorLayout$HierarchyChangeListener.<init>(v2, v8);
        android.view.ViewGroup.setOnHierarchyChangeListener(v8, v2);
        return;
    }

    private static android.graphics.Rect acquireTempRect() {
        v0 = androidx.coordinatorlayout.widget.CoordinatorLayout.sRectPool; // static androidx.core.util.Pools$Pool
        // interface: androidx.core.util.Pools$Pool.acquire -> java.lang.Object
        result = androidx.core.util.Pools$Pool.acquire(v0);
        v0 = result;
        v0 = (android.graphics.Rect) v0;
        if (v0 != null) goto L_0020;
        v1 = new android.graphics.Rect();
        v1 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v1);
        v0 = v1;
        return v0;
    }

    private static int clamp(int p0, int p1, int p2) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        if (v0 >= v1) goto L_0012;
        return v1;
        if (v0 <= v2) goto L_0018;
        return v2;
        return v0;
    }

    private void constrainChildRect(androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams p0, android.graphics.Rect p1, int p2, int p3) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getWidth -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getWidth(v7);
        v0 = result;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getHeight -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getHeight(v7);
        v1 = result;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingLeft -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingLeft(v7);
        v2 = result;
        v3 = v8.leftMargin; // int
        v2 += v3;
        v3 = v9.left; // int
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingRight -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingRight(v7);
        v4 = result;
        v4 = v0 - v4;
        v4 -= v10;
        v5 = v8.rightMargin; // int
        v4 -= v5;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v3, v4);
        v3 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v3);
        v2 = result;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingTop -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingTop(v7);
        v3 = result;
        v4 = v8.topMargin; // int
        v3 += v4;
        v4 = v9.top; // int
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingBottom -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingBottom(v7);
        v5 = result;
        v5 = v1 - v5;
        v5 -= v11;
        v6 = v8.bottomMargin; // int
        v5 -= v6;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v4, v5);
        v4 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v4);
        v3 = result;
        v4 = v2 + v10;
        v5 = v3 + v11;
        android.graphics.Rect.set(v9, v2, v3, v4, v5);
        return;
    }

    private androidx.core.view.WindowInsetsCompat dispatchApplyWindowInsetsToBehaviors(androidx.core.view.WindowInsetsCompat p0) {
        v6 = this;
        v7 = p0;
        // virtual: androidx.core.view.WindowInsetsCompat.isConsumed -> boolean
        result = androidx.core.view.WindowInsetsCompat.isConsumed(v7);
        v0 = result;
        if (v0 == null) goto L_0016;
        return v7;
        v0 = 0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount(v6);
        v1 = result;
        if (v0 >= v1) goto L_006c;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt -> android.view.View
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt(v6, v0);
        v2 = result;
        // static: androidx.core.view.ViewCompat.getFitsSystemWindows -> boolean
        result = androidx.core.view.ViewCompat.getFitsSystemWindows(v2);
        v3 = result;
        if (v3 == null) goto L_0066;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v3 = result;
        v3 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v3);
        v4 = result;
        if (v4 == null) goto L_0066;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onApplyWindowInsets -> androidx.core.view.WindowInsetsCompat
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onApplyWindowInsets(v4, v6, v2, v7);
        v7 = result;
        // virtual: androidx.core.view.WindowInsetsCompat.isConsumed -> boolean
        result = androidx.core.view.WindowInsetsCompat.isConsumed(v7);
        v5 = result;
        if (v5 == null) goto L_0066;
        goto L_006c;
        v0 = v0 + 1;
        goto L_0020;
        return v7;
    }

    private void getDesiredAnchoredChildRectWithoutConstraints(android.view.View p0, int p1, android.graphics.Rect p2, android.graphics.Rect p3, androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams p4, int p5, int p6) {
        v14 = this;
        v15 = p0;
        v16 = p1;
        v17 = p2;
        v18 = p3;
        v19 = p4;
        v20 = p5;
        v21 = p6;
        v0 = v16;
        v1 = v17;
        v2 = v19;
        v3 = v2.gravity; // int
        // static: androidx.coordinatorlayout.widget.CoordinatorLayout.resolveAnchoredChildGravity -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.resolveAnchoredChildGravity(v3);
        v3 = result;
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v3, v0);
        v3 = result;
        v4 = v2.anchorGravity; // int
        // static: androidx.coordinatorlayout.widget.CoordinatorLayout.resolveGravity -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.resolveGravity(v4);
        v4 = result;
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v4, v0);
        v4 = result;
        v5 = v3 & 7;
        v6 = v3 & 112;
        v7 = v4 & 7;
        v8 = v4 & 112;
        v9 = 0;
        switch (v7) { /* packed/sparse-switch */ }
        v10 = v1.left; // int
        goto L_0090;
        v10 = v9;
        v10 = v1.right; // int
        goto L_0090;
        v10 = v9;
        v11 = v1.left; // int
        result = android.graphics.Rect.width(v17); // int
        v12 = result;
        v12 = v12 / 2;
        v10 = v11 + v12;
        switch (v8) { /* packed/sparse-switch */ }
        v9 = v1.top; // int
        goto L_00b6;
        v9 = v1.bottom; // int
        goto L_00b6;
        v11 = v1.top; // int
        result = android.graphics.Rect.height(v17); // int
        v12 = result;
        v12 = v12 / 2;
        v9 = v11 + v12;
        switch (v5) { /* packed/sparse-switch */ }
        v10 = v10 - v20;
        goto L_00ca;
        goto L_00ca;
        v11 = v20 / 2;
        v10 -= v11;
        switch (v6) { /* packed/sparse-switch */ }
        v9 = v9 - v21;
        goto L_00de;
        goto L_00de;
        v11 = v21 / 2;
        v9 -= v11;
        v11 = v10 + v20;
        v12 = v9 + v21;
        v13 = v18;
        android.graphics.Rect.set(v13, v10, v9, v11, v12);
        return;
        v0 = v1;
        v0 = v0;
        v0 = result;
        v0 = v0;
        v0 = v16;
        v0[v0] = v0;
        v0 = v6;
        v0 = v1;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v16;
        v0[v0] = v0;
        v0 = v0;
        v0 = v0;
    }

    private int getKeyline(int p0) {
        v4 = this;
        v5 = p0;
        v0 = v4.mKeylines; // int[]
        v1 = 0;
        v2 = "CoordinatorLayout";
        if (v0 != null) goto L_0056;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v3 = "No keylines defined for ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v4);
        v3 = " - attempted index lookup ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v0);
        return v1;
        if (v5 < 0) goto L_0068;
        v3 = v0.length;
        if (v5 < v3) goto L_0062;
        goto L_0068;
        v0 = v0[v0];
        return v0;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v3 = "Keyline index ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v5);
        v3 = " out of range for ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v0);
        return v1;
    }

    private void getTopSortedChildren(java.util.List p0) {
        v5 = this;
        v6 = p0;
        java.util.List.clear(v6);
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.isChildrenDrawingOrderEnabled -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.isChildrenDrawingOrderEnabled(v5);
        v0 = result;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount(v5);
        v1 = result;
        v2 = v1 + -1;
        if (v2 < 0) goto L_004a;
        if (v0 == null) goto L_0034;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildDrawingOrder -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildDrawingOrder(v5, v1, v2);
        v3 = result;
        goto L_0036;
        v3 = v2;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt -> android.view.View
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt(v5, v3);
        v4 = result;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v6, v4);
        v2 = v2 + -1;
        goto L_0022;
        v2 = androidx.coordinatorlayout.widget.CoordinatorLayout.TOP_SORTED_CHILDREN_COMPARATOR; // static java.util.Comparator
        if (v2 == null) goto L_0058;
        java.util.Collections.sort(v6, v2);
        return;
    }

    private boolean hasDependencies(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mChildDag; // androidx.coordinatorlayout.widget.DirectedAcyclicGraph
        // virtual: androidx.coordinatorlayout.widget.DirectedAcyclicGraph.hasOutgoingEdges -> boolean
        result = androidx.coordinatorlayout.widget.DirectedAcyclicGraph.hasOutgoingEdges(v0, v2);
        v0 = result;
        return v0;
    }

    private void layoutChild(android.view.View p0, int p1) {
        v9 = this;
        v10 = p0;
        v11 = p1;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v10);
        v0 = result;
        v0 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        // static: androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect -> android.graphics.Rect
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
        v7 = result;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingLeft -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingLeft(v9);
        v1 = result;
        v2 = v0.leftMargin; // int
        v1 += v2;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingTop -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingTop(v9);
        v2 = result;
        v3 = v0.topMargin; // int
        v2 += v3;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getWidth -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getWidth(v9);
        v3 = result;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingRight -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingRight(v9);
        v4 = result;
        v3 -= v4;
        v4 = v0.rightMargin; // int
        v3 -= v4;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getHeight -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getHeight(v9);
        v4 = result;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingBottom -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingBottom(v9);
        v5 = result;
        v4 -= v5;
        v5 = v0.bottomMargin; // int
        v4 -= v5;
        android.graphics.Rect.set(v7, v1, v2, v3, v4);
        v1 = v9.mLastInsets; // androidx.core.view.WindowInsetsCompat
        if (v1 == null) goto L_00ea;
        // static: androidx.core.view.ViewCompat.getFitsSystemWindows -> boolean
        result = androidx.core.view.ViewCompat.getFitsSystemWindows(v9);
        v1 = result;
        if (v1 == null) goto L_00ea;
        // static: androidx.core.view.ViewCompat.getFitsSystemWindows -> boolean
        result = androidx.core.view.ViewCompat.getFitsSystemWindows(v10);
        v1 = result;
        if (v1 != null) goto L_00ea;
        v1 = v7.left; // int
        v2 = v9.mLastInsets; // androidx.core.view.WindowInsetsCompat
        // virtual: androidx.core.view.WindowInsetsCompat.getSystemWindowInsetLeft -> int
        result = androidx.core.view.WindowInsetsCompat.getSystemWindowInsetLeft(v2);
        v2 = result;
        v1 += v2;
        v7.left = v1; // int
        v1 = v7.top; // int
        v2 = v9.mLastInsets; // androidx.core.view.WindowInsetsCompat
        // virtual: androidx.core.view.WindowInsetsCompat.getSystemWindowInsetTop -> int
        result = androidx.core.view.WindowInsetsCompat.getSystemWindowInsetTop(v2);
        v2 = result;
        v1 += v2;
        v7.top = v1; // int
        v1 = v7.right; // int
        v2 = v9.mLastInsets; // androidx.core.view.WindowInsetsCompat
        // virtual: androidx.core.view.WindowInsetsCompat.getSystemWindowInsetRight -> int
        result = androidx.core.view.WindowInsetsCompat.getSystemWindowInsetRight(v2);
        v2 = result;
        v1 -= v2;
        v7.right = v1; // int
        v1 = v7.bottom; // int
        v2 = v9.mLastInsets; // androidx.core.view.WindowInsetsCompat
        // virtual: androidx.core.view.WindowInsetsCompat.getSystemWindowInsetBottom -> int
        result = androidx.core.view.WindowInsetsCompat.getSystemWindowInsetBottom(v2);
        v2 = result;
        v1 -= v2;
        v7.bottom = v1; // int
        // static: androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect -> android.graphics.Rect
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
        v8 = result;
        v1 = v0.gravity; // int
        // static: androidx.coordinatorlayout.widget.CoordinatorLayout.resolveGravity -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.resolveGravity(v1);
        v1 = result;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v10);
        v2 = result;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v10);
        v3 = result;
        v4 = v7;
        v5 = v8;
        v6 = v11;
        androidx.core.view.GravityCompat.apply(v1, v2, v3, v4, v5, v6);
        v1 = v8.left; // int
        v2 = v8.top; // int
        v3 = v8.right; // int
        v4 = v8.bottom; // int
        android.view.View.layout(v10, v1, v2, v3, v4);
        androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(v7);
        androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(v8);
        return;
    }

    private void layoutChildWithAnchor(android.view.View p0, android.view.View p1, int p2) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        // static: androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect -> android.graphics.Rect
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
        v0 = result;
        // static: androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect -> android.graphics.Rect
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
        v1 = result;
        androidx.coordinatorlayout.widget.CoordinatorLayout.getDescendantRect(v6, v8, v0);
        androidx.coordinatorlayout.widget.CoordinatorLayout.getDesiredAnchoredChildRect(v6, v7, v9, v0, v1);
        v2 = v1.left; // int
        v3 = v1.top; // int
        v4 = v1.right; // int
        v5 = v1.bottom; // int
        android.view.View.layout(v7, v2, v3, v4, v5);
        androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(v0);
        androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(v1);
        return;
        v2 = exception;
        androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(v0);
        androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(v1);
        throw v2;
    }

    private void layoutChildWithKeyline(android.view.View p0, int p1, int p2) {
        v16 = this;
        v17 = p0;
        v18 = p1;
        v19 = p2;
        v0 = v19;
        result = android.view.View.getLayoutParams(v17); // android.view.ViewGroup$LayoutParams
        v1 = result;
        v1 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        v2 = v1.gravity; // int
        // static: androidx.coordinatorlayout.widget.CoordinatorLayout.resolveKeylineGravity -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.resolveKeylineGravity(v2);
        v2 = result;
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v2, v0);
        v2 = result;
        v3 = v2 & 7;
        v4 = v2 & 112;
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getWidth(v16); // int
        v5 = result;
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getHeight(v16); // int
        v6 = result;
        result = android.view.View.getMeasuredWidth(v17); // int
        v7 = result;
        result = android.view.View.getMeasuredHeight(v17); // int
        v8 = result;
        v9 = 1;
        if (v0 != v9) goto L_0068;
        v9 = v5 - v18;
        goto L_006c;
        v9 = v18;
        v10 = v16;
        // direct: androidx.coordinatorlayout.widget.CoordinatorLayout.getKeyline -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getKeyline(v10, v9);
        v11 = result;
        v11 -= v7;
        v12 = 0;
        switch (v3) { /* packed/sparse-switch */ }
        goto L_008e;
        v11 += v7;
        goto L_008e;
        v13 = v7 / 2;
        v11 += v13;
        switch (v4) { /* packed/sparse-switch */ }
        goto L_00a0;
        v12 += v8;
        goto L_00a0;
        v13 = v8 / 2;
        v12 += v13;
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingLeft(v16); // int
        v13 = result;
        v14 = v1.leftMargin; // int
        v13 += v14;
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingRight(v16); // int
        v14 = result;
        v14 = v5 - v14;
        v14 -= v7;
        v15 = v1.rightMargin; // int
        v14 -= v15;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v11, v14);
        v14 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v13, v14);
        v11 = result;
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingTop(v16); // int
        v13 = result;
        v14 = v1.topMargin; // int
        v13 += v14;
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingBottom(v16); // int
        v14 = result;
        v14 = v6 - v14;
        v14 -= v8;
        v15 = v1.bottomMargin; // int
        v14 -= v15;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v12, v14);
        v14 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v13, v14);
        v12 = result;
        v13 = v11 + v7;
        v14 = v12 + v8;
        v15 = v17;
        android.view.View.layout(v15, v11, v12, v13, v14);
        return;
        v0 = v1;
        v0 = v0;
        v0 = v0;
        v0 = v16;
        v0[v0] = v0;
        v0 = v0;
    }

    private void offsetChildByInset(android.view.View p0, android.graphics.Rect p1, int p2) {
        v10 = this;
        v11 = p0;
        v12 = p1;
        v13 = p2;
        // static: androidx.core.view.ViewCompat.isLaidOut -> boolean
        result = androidx.core.view.ViewCompat.isLaidOut(v11);
        v0 = result;
        if (v0 != null) goto L_001e;
        return;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v11);
        v0 = result;
        if (v0 <= 0) goto L_021e;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v11);
        v0 = result;
        if (v0 > 0) goto L_003a;
        goto L_021e;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v11);
        v0 = result;
        v0 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v0);
        v1 = result;
        // static: androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect -> android.graphics.Rect
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
        v2 = result;
        // static: androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect -> android.graphics.Rect
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
        v3 = result;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v11);
        v4 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v11);
        v5 = result;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v11);
        v6 = result;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v11);
        v7 = result;
        android.graphics.Rect.set(v3, v4, v5, v6, v7);
        if (v1 == null) goto L_00f4;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.getInsetDodgeRect -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.getInsetDodgeRect(v1, v10, v11, v2);
        v4 = result;
        if (v4 == null) goto L_00f4;
        // virtual: android.graphics.Rect.contains -> boolean
        result = android.graphics.Rect.contains(v3, v2);
        v4 = result;
        if (v4 == null) goto L_00a2;
        goto L_00fa;
        v4 = new java.lang.IllegalArgumentException();
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "Rect should be within the child's bounds. Rect:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: android.graphics.Rect.toShortString -> java.lang.String
        result = android.graphics.Rect.toShortString(v2);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v6 = " | Bounds:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: android.graphics.Rect.toShortString -> java.lang.String
        result = android.graphics.Rect.toShortString(v3);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        v4 = /* new java.lang.IllegalArgumentException(v5); */ java.lang.IllegalArgumentException.<init>(v4, v5);
        throw v4;
        android.graphics.Rect.set(v2, v3);
        androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(v3);
        // virtual: android.graphics.Rect.isEmpty -> boolean
        result = android.graphics.Rect.isEmpty(v2);
        v4 = result;
        if (v4 == null) goto L_0114;
        androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(v2);
        return;
        v4 = v0.dodgeInsetEdges; // int
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v4, v13);
        v4 = result;
        v5 = 0;
        v6 = v4 & 48;
        v7 = 48;
        if (v6 != v7) goto L_0154;
        v6 = v2.top; // int
        v7 = v0.topMargin; // int
        v6 -= v7;
        v7 = v0.mInsetOffsetY; // int
        v6 -= v7;
        v7 = v12.top; // int
        if (v6 >= v7) goto L_0154;
        v7 = v12.top; // int
        v7 -= v6;
        androidx.coordinatorlayout.widget.CoordinatorLayout.setInsetOffsetY(v10, v11, v7);
        v5 = 1;
        v6 = v4 & 80;
        v7 = 80;
        if (v6 != v7) goto L_0192;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getHeight -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getHeight(v10);
        v6 = result;
        v7 = v2.bottom; // int
        v6 -= v7;
        v7 = v0.bottomMargin; // int
        v6 -= v7;
        v7 = v0.mInsetOffsetY; // int
        v6 += v7;
        v7 = v12.bottom; // int
        if (v6 >= v7) goto L_0192;
        v7 = v12.bottom; // int
        v7 = v6 - v7;
        androidx.coordinatorlayout.widget.CoordinatorLayout.setInsetOffsetY(v10, v11, v7);
        v5 = 1;
        v6 = 0;
        if (v5 != null) goto L_019e;
        androidx.coordinatorlayout.widget.CoordinatorLayout.setInsetOffsetY(v10, v11, v6);
        v7 = 0;
        v8 = v4 & 3;
        v9 = 3;
        if (v8 != v9) goto L_01d0;
        v8 = v2.left; // int
        v9 = v0.leftMargin; // int
        v8 -= v9;
        v9 = v0.mInsetOffsetX; // int
        v8 -= v9;
        v9 = v12.left; // int
        if (v8 >= v9) goto L_01d0;
        v9 = v12.left; // int
        v9 -= v8;
        androidx.coordinatorlayout.widget.CoordinatorLayout.setInsetOffsetX(v10, v11, v9);
        v7 = 1;
        v8 = v4 & 5;
        v9 = 5;
        if (v8 != v9) goto L_020c;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getWidth -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getWidth(v10);
        v8 = result;
        v9 = v2.right; // int
        v8 -= v9;
        v9 = v0.rightMargin; // int
        v8 -= v9;
        v9 = v0.mInsetOffsetX; // int
        v8 += v9;
        v9 = v12.right; // int
        if (v8 >= v9) goto L_020c;
        v9 = v12.right; // int
        v9 = v8 - v9;
        androidx.coordinatorlayout.widget.CoordinatorLayout.setInsetOffsetX(v10, v11, v9);
        v7 = 1;
        if (v7 != null) goto L_0216;
        androidx.coordinatorlayout.widget.CoordinatorLayout.setInsetOffsetX(v10, v11, v6);
        androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(v2);
        return;
        return;
    }

    static androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior parseBehavior(android.content.Context p0, android.util.AttributeSet p1, java.lang.String p2) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v8);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 0;
        return v0;
        v0 = ".";
        // virtual: java.lang.String.startsWith -> boolean
        result = java.lang.String.startsWith(v8, v0);
        v0 = result;
        if (v0 == null) goto L_0056;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        // virtual: android.content.Context.getPackageName -> java.lang.String
        result = android.content.Context.getPackageName(v6);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        goto L_00a2;
        v0 = 46;
        // virtual: java.lang.String.indexOf -> int
        result = java.lang.String.indexOf(v8, v0);
        v1 = result;
        if (v1 < 0) goto L_006a;
        v0 = v8;
        goto L_00a2;
        v1 = androidx.coordinatorlayout.widget.CoordinatorLayout.WIDGET_PACKAGE_NAME; // static java.lang.String
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v1);
        v2 = result;
        if (v2 != null) goto L_00a0;
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v0 = result;
        goto L_00a2;
        v0 = v8;
        v1 = androidx.coordinatorlayout.widget.CoordinatorLayout.sConstructors; // static java.lang.ThreadLocal
        // virtual: java.lang.ThreadLocal.get -> java.lang.Object
        result = java.lang.ThreadLocal.get(v1);
        v2 = result;
        v2 = (java.util.Map) v0;
        if (v2 != null) goto L_00c8;
        v3 = new java.util.HashMap();
        v3 = /* new java.util.HashMap(); */ java.util.HashMap.<init>(v3);
        v2 = v3;
        java.lang.ThreadLocal.set(v1, v2);
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v2, v0);
        v1 = result;
        v1 = (java.lang.reflect.Constructor) v0;
        v3 = 1;
        if (v1 != null) goto L_0104;
        // virtual: android.content.Context.getClassLoader -> java.lang.ClassLoader
        result = android.content.Context.getClassLoader(v6);
        v4 = result;
        // virtual: java.lang.ClassLoader.loadClass -> java.lang.Class
        result = java.lang.ClassLoader.loadClass(v4, v0);
        v4 = result;
        v5 = androidx.coordinatorlayout.widget.CoordinatorLayout.CONSTRUCTOR_PARAMS; // static java.lang.Class[]
        // virtual: java.lang.Class.getConstructor -> java.lang.reflect.Constructor
        result = java.lang.Class.getConstructor(v4, v5);
        v5 = result;
        v1 = v5;
        java.lang.reflect.Constructor.setAccessible(v1, v3);
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v2, v0, v1);
        v4 = 2;
        v4 = new java.lang.Object[v4];
        v5 = 0;
        v0[v4] = v6;
        v0[v4] = v7;
        // virtual: java.lang.reflect.Constructor.newInstance -> java.lang.Object
        result = java.lang.reflect.Constructor.newInstance(v1, v4);
        v3 = result;
        v3 = (androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) v0;
        return v3;
        v1 = exception;
        v2 = new java.lang.RuntimeException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "Could not inflate Behavior subclass ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v2 = /* new java.lang.RuntimeException(v3, v1); */ java.lang.RuntimeException.<init>(v2, v3, v1);
        throw v2;
    }

    private boolean performIntercept(android.view.MotionEvent p0, int p1) {
        v22 = this;
        v23 = p0;
        v24 = p1;
        v0 = v22;
        v1 = v23;
        v2 = 0;
        v3 = 0;
        v4 = 0;
        result = android.view.MotionEvent.getActionMasked(v23); // int
        v5 = result;
        v6 = v0.mTempList1; // java.util.List
        androidx.coordinatorlayout.widget.CoordinatorLayout.getTopSortedChildren(v0, v6);
        // interface: java.util.List.size -> int
        result = java.util.List.size(v6);
        v7 = result;
        v8 = 0;
        if (v8 >= v7) goto L_010c;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v6, v8);
        v9 = result;
        v9 = (android.view.View) v0;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v9);
        v10 = result;
        v10 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v10);
        v11 = result;
        if (v2 != null) goto L_0062;
        if (v3 == null) goto L_00b0;
        if (v5 == null) goto L_00b0;
        if (v11 == null) goto L_0106;
        if (v4 != null) goto L_0096;
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v20 = result;
        v16 = 3;
        v17 = 0;
        v18 = 0;
        v19 = 0;
        v12 = v0;
        v14 = v0;
        result = android.view.MotionEvent.obtain(v12, v13, v14, v15, v16, v17, v18, v19); // android.view.MotionEvent
        v4 = result;
        switch (v24) { /* packed/sparse-switch */ }
        goto L_00ae;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onTouchEvent -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onTouchEvent(v11, v0, v9, v4);
        goto L_00ae;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onInterceptTouchEvent -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onInterceptTouchEvent(v11, v0, v9, v4);
        goto L_0106;
        if (v2 != null) goto L_00dc;
        if (v11 == null) goto L_00dc;
        switch (v24) { /* packed/sparse-switch */ }
        goto L_00d4;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onTouchEvent -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onTouchEvent(v11, v0, v9, v1);
        v2 = result;
        goto L_00d4;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onInterceptTouchEvent -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onInterceptTouchEvent(v11, v0, v9, v1);
        v2 = result;
        if (v2 == null) goto L_00dc;
        v0.mBehaviorTouchView = v9; // android.view.View
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.didBlockInteraction -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.didBlockInteraction(v10);
        v12 = result;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.isBlockingInteractionBelow -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.isBlockingInteractionBelow(v10, v0, v9);
        v13 = result;
        if (v13 == null) goto L_00f8;
        if (v12 != null) goto L_00f8;
        v14 = 1;
        goto L_00fa;
        v14 = 0;
        v3 = v14;
        if (v13 == null) goto L_0106;
        if (v3 != null) goto L_0106;
        goto L_010c;
        v8 = v8 + 1;
        goto L_0036;
        java.util.List.clear(v6);
        return v2;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v4;
    }

    private void prepareChildren() {
        v7 = this;
        v0 = v7.mDependencySortedChildren; // java.util.List
        java.util.List.clear(v0);
        v0 = v7.mChildDag; // androidx.coordinatorlayout.widget.DirectedAcyclicGraph
        androidx.coordinatorlayout.widget.DirectedAcyclicGraph.clear(v0);
        v0 = 0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount(v7);
        v1 = result;
        if (v0 >= v1) goto L_0096;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt -> android.view.View
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt(v7, v0);
        v2 = result;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getResolvedLayoutParams -> androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getResolvedLayoutParams(v7, v2);
        v3 = result;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.findAnchorView -> android.view.View
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.findAnchorView(v3, v7, v2);
        v4 = v7.mChildDag; // androidx.coordinatorlayout.widget.DirectedAcyclicGraph
        androidx.coordinatorlayout.widget.DirectedAcyclicGraph.addNode(v4, v2);
        v4 = 0;
        if (v4 >= v1) goto L_0090;
        if (v4 != v0) goto L_0052;
        goto L_008a;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt -> android.view.View
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt(v7, v4);
        v5 = result;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.dependsOn -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.dependsOn(v3, v7, v2, v5);
        v6 = result;
        if (v6 == null) goto L_008a;
        v6 = v7.mChildDag; // androidx.coordinatorlayout.widget.DirectedAcyclicGraph
        // virtual: androidx.coordinatorlayout.widget.DirectedAcyclicGraph.contains -> boolean
        result = androidx.coordinatorlayout.widget.DirectedAcyclicGraph.contains(v6, v5);
        v6 = result;
        if (v6 != null) goto L_0080;
        v6 = v7.mChildDag; // androidx.coordinatorlayout.widget.DirectedAcyclicGraph
        androidx.coordinatorlayout.widget.DirectedAcyclicGraph.addNode(v6, v5);
        v6 = v7.mChildDag; // androidx.coordinatorlayout.widget.DirectedAcyclicGraph
        androidx.coordinatorlayout.widget.DirectedAcyclicGraph.addEdge(v6, v5, v2);
        v4 = v4 + 1;
        goto L_0048;
        v0 = v0 + 1;
        goto L_0022;
        v0 = v7.mDependencySortedChildren; // java.util.List
        v1 = v7.mChildDag; // androidx.coordinatorlayout.widget.DirectedAcyclicGraph
        // virtual: androidx.coordinatorlayout.widget.DirectedAcyclicGraph.getSortedList -> java.util.ArrayList
        result = androidx.coordinatorlayout.widget.DirectedAcyclicGraph.getSortedList(v1);
        v1 = result;
        // interface: java.util.List.addAll -> boolean
        result = java.util.List.addAll(v0, v1);
        v0 = v7.mDependencySortedChildren; // java.util.List
        java.util.Collections.reverse(v0);
        return;
    }

    private static void releaseTempRect(android.graphics.Rect p0) {
        v1 = p0;
        android.graphics.Rect.setEmpty(v1);
        v0 = androidx.coordinatorlayout.widget.CoordinatorLayout.sRectPool; // static androidx.core.util.Pools$Pool
        // interface: androidx.core.util.Pools$Pool.release -> boolean
        result = androidx.core.util.Pools$Pool.release(v0, v1);
        return;
    }

    private void resetTouchBehaviors(boolean p0) {
        v16 = this;
        v17 = p0;
        v0 = v16;
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount(v16); // int
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_0074;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt -> android.view.View
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt(v0, v2);
        v3 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v3);
        v4 = result;
        v4 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v4);
        v5 = result;
        if (v5 == null) goto L_006e;
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v14 = result;
        v10 = 3;
        v11 = 0;
        v12 = 0;
        v13 = 0;
        v6 = v14;
        v8 = v14;
        result = android.view.MotionEvent.obtain(v6, v7, v8, v9, v10, v11, v12, v13); // android.view.MotionEvent
        v6 = result;
        if (v17 == null) goto L_0062;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onInterceptTouchEvent -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onInterceptTouchEvent(v5, v0, v3, v6);
        goto L_0068;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onTouchEvent -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onTouchEvent(v5, v0, v3, v6);
        android.view.MotionEvent.recycle(v6);
        v2 = v2 + 1;
        goto L_0016;
        v2 = 0;
        if (v2 >= v1) goto L_009a;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt -> android.view.View
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt(v0, v2);
        v3 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v3);
        v4 = result;
        v4 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.resetTouchBehaviorTracking(v4);
        v2 = v2 + 1;
        goto L_0076;
        v2 = 0;
        v0.mBehaviorTouchView = v2; // android.view.View
        v2 = 0;
        v0.mDisallowInterceptReset = v2; // boolean
        return;
    }

    private static int resolveAnchoredChildGravity(int p0) {
        v1 = p0;
        if (v1 != null) goto L_000e;
        v0 = 17;
        goto L_0010;
        v0 = v1;
        return v0;
    }

    private static int resolveGravity(int p0) {
        v1 = p0;
        v0 = v1 & 7;
        if (v0 != null) goto L_0014;
        v0 = 8388611;
        v1 |= v0;
        v0 = v1 & 112;
        if (v0 != null) goto L_0020;
        v1 = v1 | 48;
        return v1;
    }

    private static int resolveKeylineGravity(int p0) {
        v1 = p0;
        if (v1 != null) goto L_0010;
        v0 = 8388661;
        goto L_0012;
        v0 = v1;
        return v0;
    }

    private void setInsetOffsetX(android.view.View p0, int p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v3);
        v0 = result;
        v0 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        v1 = v0.mInsetOffsetX; // int
        if (v1 == v4) goto L_0032;
        v1 = v0.mInsetOffsetX; // int
        v1 = v4 - v1;
        androidx.core.view.ViewCompat.offsetLeftAndRight(v3, v1);
        v0.mInsetOffsetX = v4; // int
        return;
    }

    private void setInsetOffsetY(android.view.View p0, int p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v3);
        v0 = result;
        v0 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        v1 = v0.mInsetOffsetY; // int
        if (v1 == v4) goto L_0032;
        v1 = v0.mInsetOffsetY; // int
        v1 = v4 - v1;
        androidx.core.view.ViewCompat.offsetTopAndBottom(v3, v1);
        v0.mInsetOffsetY = v4; // int
        return;
    }

    private void setupForInsets() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 >= v1) goto L_0012;
        return;
        // static: androidx.core.view.ViewCompat.getFitsSystemWindows -> boolean
        result = androidx.core.view.ViewCompat.getFitsSystemWindows(v2);
        v0 = result;
        if (v0 == null) goto L_004a;
        v0 = v2.mApplyWindowInsetsListener; // androidx.core.view.OnApplyWindowInsetsListener
        if (v0 != null) goto L_0034;
        v0 = new androidx.coordinatorlayout.widget.CoordinatorLayout$1();
        v0 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout$1(v2); */ androidx.coordinatorlayout.widget.CoordinatorLayout$1.<init>(v0, v2);
        v2.mApplyWindowInsetsListener = v0; // androidx.core.view.OnApplyWindowInsetsListener
        v0 = v2.mApplyWindowInsetsListener; // androidx.core.view.OnApplyWindowInsetsListener
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(v2, v0);
        v0 = 1280;
        androidx.coordinatorlayout.widget.CoordinatorLayout.setSystemUiVisibility(v2, v0);
        goto L_0052;
        v0 = 0;
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(v2, v0);
        return;
    }

     void writeVersionedParcelableCreator(androidx.versionedparcelable.VersionedParcelable p0) {
        v2 = this;
        v0 = v2.mIsAttachedToWindow; // boolean
        if (v0 == null) goto L_0034;
        v0 = v2.mOnPreDrawListener; // androidx.coordinatorlayout.widget.CoordinatorLayout$OnPreDrawListener
        if (v0 != null) goto L_0022;
        v0 = new androidx.coordinatorlayout.widget.CoordinatorLayout$OnPreDrawListener();
        v0 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout$OnPreDrawListener(v2); */ androidx.coordinatorlayout.widget.CoordinatorLayout$OnPreDrawListener.<init>(v0, v2);
        v2.mOnPreDrawListener = v0; // androidx.coordinatorlayout.widget.CoordinatorLayout$OnPreDrawListener
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getViewTreeObserver -> android.view.ViewTreeObserver
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getViewTreeObserver(v2);
        v0 = result;
        v1 = v2.mOnPreDrawListener; // androidx.coordinatorlayout.widget.CoordinatorLayout$OnPreDrawListener
        android.view.ViewTreeObserver.addOnPreDrawListener(v0, v1);
        v0 = 1;
        v2.mNeedsPreDrawListener = v0; // boolean
        return;
    }

    static {
        v1 = v6;
        v2 = v7;
        v0 = (v2 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) ? 1 : 0;
        if (v0 == null) goto L_0020;
        // super: android.view.ViewGroup.checkLayoutParams -> boolean
        result = android.view.ViewGroup.checkLayoutParams(v1, v2);
        v0 = result;
        if (v0 == null) goto L_0020;
        v0 = 1;
        goto L_0022;
        v0 = 0;
        return v0;
    }

    public androidx.versionedparcelable.VersionedParcel createSubParcel() {
        v5 = this;
        v6 = v11;
        v0 = v5.mChildDag; // androidx.coordinatorlayout.widget.DirectedAcyclicGraph
        // virtual: androidx.coordinatorlayout.widget.DirectedAcyclicGraph.getIncomingEdges -> java.util.List
        result = androidx.coordinatorlayout.widget.DirectedAcyclicGraph.getIncomingEdges(v0, v6);
        v0 = result;
        if (v0 == null) goto L_0064;
        // interface: java.util.List.isEmpty -> boolean
        result = java.util.List.isEmpty(v0);
        v1 = result;
        if (v1 != null) goto L_0064;
        v1 = 0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v2 = result;
        if (v1 >= v2) goto L_0064;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v0, v1);
        v2 = result;
        v2 = (android.view.View) v0;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v3 = result;
        v3 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v3);
        v4 = result;
        if (v4 == null) goto L_005e;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onDependentViewChanged -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onDependentViewChanged(v4, v5, v2, v6);
        v1 = v1 + 1;
        goto L_0026;
        return;
    }

    public boolean readBoolean() {
        v6 = this;
        v7 = v13;
        v8 = v14;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v7);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_00b8;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v8);
        v0 = result;
        if (v0 != null) goto L_00b8;
        // static: androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect -> android.graphics.Rect
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
        v0 = result;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v7);
        v2 = result;
        v3 = 1;
        if (v2 == v6) goto L_0040;
        v2 = 1;
        goto L_0042;
        v2 = 0;
        androidx.coordinatorlayout.widget.CoordinatorLayout.getChildRect(v6, v7, v2, v0);
        // static: androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect -> android.graphics.Rect
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
        v2 = result;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v8);
        v4 = result;
        if (v4 == v6) goto L_0060;
        v4 = 1;
        goto L_0062;
        v4 = 0;
        androidx.coordinatorlayout.widget.CoordinatorLayout.getChildRect(v6, v8, v4, v2);
        v4 = v0.left; // int
        v5 = v2.right; // int
        if (v4 > v5) goto L_009a;
        v4 = v0.top; // int
        v5 = v2.bottom; // int
        if (v4 > v5) goto L_009a;
        v4 = v0.right; // int
        v5 = v2.left; // int
        if (v4 < v5) goto L_009a;
        v4 = v0.bottom; // int
        v5 = v2.top; // int
        if (v4 < v5) goto L_009a;
        v1 = 1;
        androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(v0);
        androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(v2);
        return v1;
        v1 = exception;
        androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(v0);
        androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(v2);
        throw v1;
        return v1;
    }

    protected byte[] readByteArray() {
        v10 = this;
        v11 = v19;
        v12 = v20;
        v13 = v0;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v12);
        v0 = result;
        v0 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        v1 = v0.mBehavior; // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        if (v1 == null) goto L_0124;
        v1 = v0.mBehavior; // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.getScrimOpacity -> float
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.getScrimOpacity(v1, v10, v12);
        v1 = result;
        v2 = 0;
        v2 = cmpl-float(v1, v2);
        if (v2 <= 0) goto L_0124;
        v2 = v10.mScrimPaint; // android.graphics.Paint
        if (v2 != null) goto L_0050;
        v2 = new android.graphics.Paint();
        v2 = /* new android.graphics.Paint(); */ android.graphics.Paint.<init>(v2);
        v10.mScrimPaint = v2; // android.graphics.Paint
        v2 = v10.mScrimPaint; // android.graphics.Paint
        v3 = v0.mBehavior; // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.getScrimColor -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.getScrimColor(v3, v10, v12);
        v3 = result;
        android.graphics.Paint.setColor(v2, v3);
        v2 = v10.mScrimPaint; // android.graphics.Paint
        v3 = 255.0f; // 0x437f0000
        v3 = v3 * v1;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v3);
        v3 = result;
        v4 = 0;
        v5 = 255;
        // static: androidx.coordinatorlayout.widget.CoordinatorLayout.clamp -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.clamp(v3, v4, v5);
        v3 = result;
        android.graphics.Paint.setAlpha(v2, v3);
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v11);
        v2 = result;
        // virtual: android.view.View.isOpaque -> boolean
        result = android.view.View.isOpaque(v12);
        v3 = result;
        if (v3 == null) goto L_00d6;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v12);
        v3 = result;
        v5 = (float) v3;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v12);
        v3 = result;
        v6 = (float) v3;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v12);
        v3 = result;
        v7 = (float) v3;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v12);
        v3 = result;
        v8 = (float) v3;
        v9 = android.graphics.Region$Op.DIFFERENCE; // static android.graphics.Region$Op
        v4 = v11;
        result = android.graphics.Canvas.clipRect(v4, v5, v6, v7, v8, v9); // boolean
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingLeft -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingLeft(v10);
        v3 = result;
        v5 = (float) v3;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingTop -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingTop(v10);
        v3 = result;
        v6 = (float) v3;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getWidth -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getWidth(v10);
        v3 = result;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingRight -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingRight(v10);
        v4 = result;
        v3 -= v4;
        v7 = (float) v3;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getHeight -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getHeight(v10);
        v3 = result;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingBottom -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingBottom(v10);
        v4 = result;
        v3 -= v4;
        v8 = (float) v3;
        v9 = v10.mScrimPaint; // android.graphics.Paint
        v4 = v11;
        android.graphics.Canvas.drawRect(v4, v5, v6, v7, v8, v9);
        android.graphics.Canvas.restoreToCount(v11, v2);
        // super: android.view.ViewGroup.drawChild -> boolean
        result = android.view.ViewGroup.drawChild(v10, v11, v12, v13, v14);
        v1 = result;
        return v1;
    }

    protected double readDouble() {
        v4 = this;
        android.view.ViewGroup.drawableStateChanged(v4);
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getDrawableState -> int[]
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getDrawableState(v4);
        v0 = result;
        v1 = 0;
        v2 = v4.mStatusBarBackground; // android.graphics.drawable.Drawable
        if (v2 == null) goto L_0032;
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v2);
        v3 = result;
        if (v3 == null) goto L_0032;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v2, v0);
        v3 = result;
        v1 |= v3;
        if (v1 == null) goto L_003c;
        androidx.coordinatorlayout.widget.CoordinatorLayout.invalidate(v4);
        return;
    }

     boolean readField(int p0) {
        v5 = this;
        v0 = 0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount(v5);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_0032;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt -> android.view.View
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt(v5, v2);
        v3 = result;
        // direct: androidx.coordinatorlayout.widget.CoordinatorLayout.hasDependencies -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.hasDependencies(v5, v3);
        v4 = result;
        if (v4 == null) goto L_002c;
        v0 = 1;
        goto L_0032;
        v2 = v2 + 1;
        goto L_0010;
        v2 = v5.mNeedsPreDrawListener; // boolean
        if (v0 == v2) goto L_004c;
        if (v0 == null) goto L_0046;
        androidx.coordinatorlayout.widget.CoordinatorLayout.addPreDrawListener(v5);
        goto L_004c;
        androidx.coordinatorlayout.widget.CoordinatorLayout.removePreDrawListener(v5);
        return;
    }

    protected int readInt() {
        v1 = this;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.generateDefaultLayoutParams -> androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.generateDefaultLayoutParams(v1);
        v0 = result;
        return v0;
    }

    protected long readLong() {
        v2 = this;
        v0 = new androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams();
        v1 = -2;
        v0 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams(v1, v1); */ androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.<init>(v0, v1, v1);
        return v0;
    }

    public android.os.Parcelable readParcelable() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.generateLayoutParams -> androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.generateLayoutParams(v0, v1);
        v1 = result;
        return v1;
    }

    protected java.lang.String readString() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.generateLayoutParams -> androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.generateLayoutParams(v0, v1);
        v1 = result;
        return v1;
    }

    public android.os.IBinder readStrongBinder() {
        v2 = this;
        v3 = v8;
        v0 = new androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams();
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getContext -> android.content.Context
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getContext(v2);
        v1 = result;
        v0 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams(v1, v3); */ androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.<init>(v0, v1, v3);
        return v0;
    }

    protected int readUntilField(int p0) {
        v2 = this;
        v3 = p0;
        v0 = (v3 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) ? 1 : 0;
        if (v0 == null) goto L_0022;
        v0 = new androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams();
        v1 = v3;
        v1 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        v0 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams(v1); */ androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.<init>(v0, v1);
        return v0;
        v0 = (v3 instanceof android.view.ViewGroup$MarginLayoutParams) ? 1 : 0;
        if (v0 == null) goto L_003c;
        v0 = new androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams();
        v1 = v3;
        v1 = (android.view.ViewGroup$MarginLayoutParams) v0;
        v0 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams(v1); */ androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.<init>(v0, v1);
        return v0;
        v0 = new androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams();
        v0 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams(v3); */ androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.<init>(v0, v3);
        return v0;
    }

     void writeByteArray(byte[] p0) {
        v4 = this;
        v5 = p0;
        v6 = v13;
        v7 = v14;
        // virtual: android.view.View.isLayoutRequested -> boolean
        result = android.view.View.isLayoutRequested(v5);
        v0 = result;
        if (v0 != null) goto L_0062;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v5);
        v0 = result;
        v1 = 8;
        if (v0 != v1) goto L_002e;
        goto L_0062;
        if (v6 == null) goto L_003a;
        androidx.coordinatorlayout.widget.CoordinatorLayout.getDescendantRect(v4, v5, v7);
        goto L_0060;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v5);
        v0 = result;
        // virtual: android.view.View.getTop -> int
        result = android.view.View.getTop(v5);
        v1 = result;
        // virtual: android.view.View.getRight -> int
        result = android.view.View.getRight(v5);
        v2 = result;
        // virtual: android.view.View.getBottom -> int
        result = android.view.View.getBottom(v5);
        v3 = result;
        android.graphics.Rect.set(v7, v0, v1, v2, v3);
        return;
        android.graphics.Rect.setEmpty(v7);
        return;
    }

    public void writeDouble(double p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mChildDag; // androidx.coordinatorlayout.widget.DirectedAcyclicGraph
        // virtual: androidx.coordinatorlayout.widget.DirectedAcyclicGraph.getOutgoingEdges -> java.util.List
        result = androidx.coordinatorlayout.widget.DirectedAcyclicGraph.getOutgoingEdges(v0, v3);
        v0 = result;
        v1 = v2.mTempDependenciesList; // java.util.List
        java.util.List.clear(v1);
        if (v0 == null) goto L_002c;
        v1 = v2.mTempDependenciesList; // java.util.List
        // interface: java.util.List.addAll -> boolean
        result = java.util.List.addAll(v1, v0);
        v1 = v2.mTempDependenciesList; // java.util.List
        return v1;
    }

    final void writeFloat(float p0) {
        v1 = this;
        androidx.coordinatorlayout.widget.CoordinatorLayout.prepareChildren(v1);
        v0 = v1.mDependencySortedChildren; // java.util.List
        // static: java.util.Collections.unmodifiableList -> java.util.List
        result = java.util.Collections.unmodifiableList(v0);
        v0 = result;
        return v0;
    }

    public void writeInt(int p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mChildDag; // androidx.coordinatorlayout.widget.DirectedAcyclicGraph
        // virtual: androidx.coordinatorlayout.widget.DirectedAcyclicGraph.getIncomingEdges -> java.util.List
        result = androidx.coordinatorlayout.widget.DirectedAcyclicGraph.getIncomingEdges(v0, v3);
        v0 = result;
        v1 = v2.mTempDependenciesList; // java.util.List
        java.util.List.clear(v1);
        if (v0 == null) goto L_002c;
        v1 = v2.mTempDependenciesList; // java.util.List
        // interface: java.util.List.addAll -> boolean
        result = java.util.List.addAll(v1, v0);
        v1 = v2.mTempDependenciesList; // java.util.List
        return v1;
    }

     void writeLong(long p0) {
        v0 = this;
        v1 = p0;
        v2 = v8;
        androidx.coordinatorlayout.widget.ViewGroupUtils.getDescendantRect(v0, v1, v2);
        return;
    }

     void writeParcelable(android.os.Parcelable p0) {
        v11 = this;
        v12 = p0;
        v13 = v21;
        v14 = v22;
        v15 = v23;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v12);
        v0 = result;
        v0 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v12);
        v9 = result;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v12);
        v10 = result;
        v1 = v11;
        v2 = v12;
        v3 = v13;
        v4 = v14;
        v5 = v15;
        v6 = v0;
        v7 = v9;
        v8 = v10;
        androidx.coordinatorlayout.widget.CoordinatorLayout.getDesiredAnchoredChildRectWithoutConstraints(v1, v2, v3, v4, v5, v6, v7, v8);
        androidx.coordinatorlayout.widget.CoordinatorLayout.constrainChildRect(v11, v0, v15, v9, v10);
        return;
    }

     void CoordinatorLayout(int p0, java.io.DataOutputStream p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v3);
        v0 = result;
        v0 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getLastChildRect -> android.graphics.Rect
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getLastChildRect(v0);
        v1 = result;
        android.graphics.Rect.set(v4, v1);
        return;
    }

    public final void flushField() {
        v1 = this;
        v0 = v1.mLastInsets; // androidx.core.view.WindowInsetsCompat
        return v0;
    }

    public void CoordinatorLayout(int p0, int p1, java.io.DataInputStream p2) {
        v1 = this;
        v0 = v1.mNestedScrollingParentHelper; // androidx.core.view.NestedScrollingParentHelper
        // virtual: androidx.core.view.NestedScrollingParentHelper.getNestedScrollAxes -> int
        result = androidx.core.view.NestedScrollingParentHelper.getNestedScrollAxes(v0);
        v0 = result;
        return v0;
    }

     boolean isStream() {
        v8 = this;
        v9 = v14;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v9);
        v0 = result;
        v0 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        v1 = v0.mBehaviorResolved; // boolean
        if (v1 != null) goto L_0110;
        v1 = (v9 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout$AttachedBehavior) ? 1 : 0;
        v2 = "CoordinatorLayout";
        v3 = 1;
        if (v1 == null) goto L_0056;
        v1 = v9;
        v1 = (androidx.coordinatorlayout.widget.CoordinatorLayout$AttachedBehavior) v0;
        // interface: androidx.coordinatorlayout.widget.CoordinatorLayout$AttachedBehavior.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$AttachedBehavior.getBehavior(v1);
        v1 = result;
        if (v1 != null) goto L_004a;
        v4 = "Attached behavior class is null";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v4);
        androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.setBehavior(v0, v1);
        v0.mBehaviorResolved = v3; // boolean
        goto L_0110;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v9);
        v1 = result;
        v4 = 0;
        if (v1 == null) goto L_0084;
        v5 = androidx.coordinatorlayout.widget.CoordinatorLayout$DefaultBehavior.class;
        // virtual: java.lang.Class.getAnnotation -> java.lang.annotation.Annotation
        result = java.lang.Class.getAnnotation(v1, v5);
        v5 = result;
        v5 = (androidx.coordinatorlayout.widget.CoordinatorLayout$DefaultBehavior) v0;
        v4 = v5;
        if (v5 != null) goto L_0084;
        // virtual: java.lang.Class.getSuperclass -> java.lang.Class
        result = java.lang.Class.getSuperclass(v1);
        v1 = result;
        goto L_0060;
        if (v4 == null) goto L_010c;
        // interface: androidx.coordinatorlayout.widget.CoordinatorLayout$DefaultBehavior.value -> java.lang.Class
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$DefaultBehavior.value(v4);
        v5 = result;
        v6 = 0;
        v7 = new java.lang.Class[v6];
        // virtual: java.lang.Class.getDeclaredConstructor -> java.lang.reflect.Constructor
        result = java.lang.Class.getDeclaredConstructor(v5, v7);
        v5 = result;
        v6 = new java.lang.Object[v6];
        // virtual: java.lang.reflect.Constructor.newInstance -> java.lang.Object
        result = java.lang.reflect.Constructor.newInstance(v5, v6);
        v5 = result;
        v5 = (androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) v0;
        androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.setBehavior(v0, v5);
        goto L_010c;
        v5 = exception;
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        v7 = "Default behavior class ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // interface: androidx.coordinatorlayout.widget.CoordinatorLayout$DefaultBehavior.value -> java.lang.Class
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$DefaultBehavior.value(v4);
        v7 = result;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v7);
        v7 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        v7 = " could not be instantiated. Did you forget";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        v7 = " a default constructor?";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v6 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v6, v5);
        v0.mBehaviorResolved = v3; // boolean
        return v0;
    }

    public boolean readBoolean() {
        v1 = this;
        v0 = v1.mStatusBarBackground; // android.graphics.drawable.Drawable
        return v0;
    }

    protected boolean[] readBooleanArray() {
        v3 = this;
        // super: android.view.ViewGroup.getSuggestedMinimumHeight -> int
        result = android.view.ViewGroup.getSuggestedMinimumHeight(v3);
        v0 = result;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingTop -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingTop(v3);
        v1 = result;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingBottom -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingBottom(v3);
        v2 = result;
        v1 += v2;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v1);
        v0 = result;
        return v0;
    }

    protected android.os.Bundle readBundle() {
        v3 = this;
        // super: android.view.ViewGroup.getSuggestedMinimumWidth -> int
        result = android.view.ViewGroup.getSuggestedMinimumWidth(v3);
        v0 = result;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingLeft -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingLeft(v3);
        v1 = result;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingRight -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingRight(v3);
        v2 = result;
        v1 += v2;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v1);
        v0 = result;
        return v0;
    }

    public long[] readLongArray() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        // static: androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect -> android.graphics.Rect
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
        v0 = result;
        androidx.coordinatorlayout.widget.CoordinatorLayout.getDescendantRect(v2, v3, v0);
        // virtual: android.graphics.Rect.contains -> boolean
        result = android.graphics.Rect.contains(v0, v4, v5);
        v1 = result;
        androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(v0);
        return v1;
        v1 = exception;
        androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(v0);
        throw v1;
    }

     void setOutputField(int p0) {
        v17 = this;
        v18 = p0;
        v19 = v25;
        v8 = v17;
        v9 = v18;
        result = android.view.View.getLayoutParams(v18); // android.view.ViewGroup$LayoutParams
        v0 = result;
        v10 = v0;
        v10 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        v0 = v10.mAnchorView; // android.view.View
        if (v0 == null) goto L_00fc;
        // static: androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect -> android.graphics.Rect
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
        v11 = result;
        // static: androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect -> android.graphics.Rect
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
        v12 = result;
        // static: androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect -> android.graphics.Rect
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
        v13 = result;
        v0 = v10.mAnchorView; // android.view.View
        androidx.coordinatorlayout.widget.CoordinatorLayout.getDescendantRect(v8, v0, v11);
        v14 = 0;
        androidx.coordinatorlayout.widget.CoordinatorLayout.getChildRect(v8, v9, v14, v12);
        result = android.view.View.getMeasuredWidth(v18); // int
        v15 = result;
        result = android.view.View.getMeasuredHeight(v18); // int
        v7 = result;
        v0 = v17;
        v1 = v18;
        v2 = v19;
        v3 = v11;
        v4 = v13;
        v5 = v10;
        v6 = v15;
        v16 = v7;
        androidx.coordinatorlayout.widget.CoordinatorLayout.getDesiredAnchoredChildRectWithoutConstraints(v0, v1, v2, v3, v4, v5, v6, v7);
        v0 = v13.left; // int
        v1 = v12.left; // int
        if (v0 != v1) goto L_009a;
        v0 = v13.top; // int
        v1 = v12.top; // int
        if (v0 == v1) goto L_009c;
        v14 = 1;
        v0 = v14;
        v1 = v16;
        androidx.coordinatorlayout.widget.CoordinatorLayout.constrainChildRect(v8, v10, v13, v15, v1);
        v2 = v13.left; // int
        v3 = v12.left; // int
        v2 -= v3;
        v3 = v13.top; // int
        v4 = v12.top; // int
        v3 -= v4;
        if (v2 == null) goto L_00c6;
        androidx.core.view.ViewCompat.offsetLeftAndRight(v9, v2);
        if (v3 == null) goto L_00d0;
        androidx.core.view.ViewCompat.offsetTopAndBottom(v9, v3);
        if (v0 == null) goto L_00ea;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v10);
        v4 = result;
        if (v4 == null) goto L_00ea;
        v5 = v10.mAnchorView; // android.view.View
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onDependentViewChanged -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onDependentViewChanged(v4, v8, v9, v5);
        androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(v11);
        androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(v12);
        androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(v13);
        return;
    }

    public void setSerializationFlags(boolean p0, boolean p1) {
        v2 = this;
        android.view.ViewGroup.onAttachedToWindow(v2);
        v0 = 0;
        androidx.coordinatorlayout.widget.CoordinatorLayout.resetTouchBehaviors(v2, v0);
        v0 = v2.mNeedsPreDrawListener; // boolean
        if (v0 == null) goto L_0042;
        v0 = v2.mOnPreDrawListener; // androidx.coordinatorlayout.widget.CoordinatorLayout$OnPreDrawListener
        if (v0 != null) goto L_0030;
        v0 = new androidx.coordinatorlayout.widget.CoordinatorLayout$OnPreDrawListener();
        v0 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout$OnPreDrawListener(v2); */ androidx.coordinatorlayout.widget.CoordinatorLayout$OnPreDrawListener.<init>(v0, v2);
        v2.mOnPreDrawListener = v0; // androidx.coordinatorlayout.widget.CoordinatorLayout$OnPreDrawListener
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getViewTreeObserver -> android.view.ViewTreeObserver
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getViewTreeObserver(v2);
        v0 = result;
        v1 = v2.mOnPreDrawListener; // androidx.coordinatorlayout.widget.CoordinatorLayout$OnPreDrawListener
        android.view.ViewTreeObserver.addOnPreDrawListener(v0, v1);
        v0 = v2.mLastInsets; // androidx.core.view.WindowInsetsCompat
        if (v0 != null) goto L_005c;
        // static: androidx.core.view.ViewCompat.getFitsSystemWindows -> boolean
        result = androidx.core.view.ViewCompat.getFitsSystemWindows(v2);
        v0 = result;
        if (v0 == null) goto L_005c;
        androidx.core.view.ViewCompat.requestApplyInsets(v2);
        v0 = 1;
        v2.mIsAttachedToWindow = v0; // boolean
        return;
    }

    final void writeArray(java.lang.Object[] p0) {
        v14 = this;
        v15 = p0;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v14);
        v0 = result;
        v1 = v14.mDependencySortedChildren; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v1);
        v1 = result;
        // static: androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect -> android.graphics.Rect
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
        v2 = result;
        // static: androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect -> android.graphics.Rect
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
        v3 = result;
        // static: androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect -> android.graphics.Rect
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
        v4 = result;
        v5 = 0;
        if (v5 >= v1) goto L_0202;
        v6 = v14.mDependencySortedChildren; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v6, v5);
        v6 = result;
        v6 = (android.view.View) v0;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v6);
        v7 = result;
        v7 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        if (v15 != null) goto L_006e;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v6);
        v8 = result;
        v9 = 8;
        if (v8 != v9) goto L_006e;
        goto L_01fa;
        v8 = 0;
        if (v8 >= v5) goto L_0098;
        v9 = v14.mDependencySortedChildren; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v9, v8);
        v9 = result;
        v9 = (android.view.View) v0;
        v10 = v7.mAnchorDirectChild; // android.view.View
        if (v10 != v9) goto L_0092;
        androidx.coordinatorlayout.widget.CoordinatorLayout.offsetChildToAnchor(v14, v6, v0);
        v8 = v8 + 1;
        goto L_0070;
        v8 = 1;
        androidx.coordinatorlayout.widget.CoordinatorLayout.getChildRect(v14, v6, v8, v3);
        v9 = v7.insetEdge; // int
        if (v9 == null) goto L_0142;
        // virtual: android.graphics.Rect.isEmpty -> boolean
        result = android.graphics.Rect.isEmpty(v3);
        v9 = result;
        if (v9 != null) goto L_0142;
        v9 = v7.insetEdge; // int
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v9, v0);
        v9 = result;
        v10 = v9 & 112;
        switch (v10) { /* packed/sparse-switch */ }
        goto L_0102;
        v10 = v2.bottom; // int
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getHeight -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getHeight(v14);
        v11 = result;
        v12 = v3.top; // int
        v11 -= v12;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v10, v11);
        v10 = result;
        v2.bottom = v10; // int
        goto L_0102;
        v10 = v2.top; // int
        v11 = v3.bottom; // int
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v10, v11);
        v10 = result;
        v2.top = v10; // int
        v10 = v9 & 7;
        switch (v10) { /* packed/sparse-switch */ }
        goto L_0142;
        v10 = v2.right; // int
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getWidth -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getWidth(v14);
        v11 = result;
        v12 = v3.left; // int
        v11 -= v12;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v10, v11);
        v10 = result;
        v2.right = v10; // int
        goto L_0142;
        v10 = v2.left; // int
        v11 = v3.right; // int
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v10, v11);
        v10 = result;
        v2.left = v10; // int
        v9 = v7.dodgeInsetEdges; // int
        if (v9 == null) goto L_015c;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v6);
        v9 = result;
        if (v9 != null) goto L_015c;
        androidx.coordinatorlayout.widget.CoordinatorLayout.offsetChildByInset(v14, v6, v2, v0);
        v9 = 2;
        if (v15 == v9) goto L_017c;
        androidx.coordinatorlayout.widget.CoordinatorLayout.getLastChildRect(v14, v6, v4);
        // virtual: android.graphics.Rect.equals -> boolean
        result = android.graphics.Rect.equals(v4, v3);
        v9 = result;
        if (v9 == null) goto L_0176;
        goto L_01fa;
        androidx.coordinatorlayout.widget.CoordinatorLayout.recordLastChildRect(v14, v6, v3);
        v9 = v5 + 1;
        if (v9 >= v1) goto L_01fa;
        v10 = v14.mDependencySortedChildren; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v10, v9);
        v10 = result;
        v10 = (android.view.View) v0;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v10);
        v11 = result;
        v11 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v11);
        v12 = result;
        if (v12 == null) goto L_01f4;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.layoutDependsOn -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.layoutDependsOn(v12, v14, v10, v6);
        v13 = result;
        if (v13 == null) goto L_01f4;
        if (v15 != null) goto L_01d0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getChangedAfterNestedScroll -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getChangedAfterNestedScroll(v11);
        v13 = result;
        if (v13 == null) goto L_01d0;
        androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.resetChangedAfterNestedScroll(v11);
        goto L_01f4;
        switch (v15) { /* packed/sparse-switch */ }
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onDependentViewChanged -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onDependentViewChanged(v12, v14, v10, v6);
        v13 = result;
        goto L_01ea;
        androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onDependentViewRemoved(v12, v14, v10, v6);
        v13 = 1;
        if (v15 != v8) goto L_01f4;
        androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.setChangedAfterNestedScroll(v11, v13);
        v9 = v9 + 1;
        goto L_0180;
        v5 = v5 + 1;
        goto L_0036;
        androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(v2);
        androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(v3);
        androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(v4);
        return;
        v0 = v48;
        v0[v0] = v0;
        v0 = 262144;
        v3 = v0;
        v0 = 196608;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
    }

    public void writeBoolean(boolean p0) {
        v3 = this;
        android.view.ViewGroup.onDetachedFromWindow(v3);
        v0 = 0;
        androidx.coordinatorlayout.widget.CoordinatorLayout.resetTouchBehaviors(v3, v0);
        v1 = v3.mNeedsPreDrawListener; // boolean
        if (v1 == null) goto L_0034;
        v1 = v3.mOnPreDrawListener; // androidx.coordinatorlayout.widget.CoordinatorLayout$OnPreDrawListener
        if (v1 == null) goto L_0034;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getViewTreeObserver -> android.view.ViewTreeObserver
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getViewTreeObserver(v3);
        v1 = result;
        v2 = v3.mOnPreDrawListener; // androidx.coordinatorlayout.widget.CoordinatorLayout$OnPreDrawListener
        android.view.ViewTreeObserver.removeOnPreDrawListener(v1, v2);
        v1 = v3.mNestedScrollingTarget; // android.view.View
        if (v1 == null) goto L_0042;
        androidx.coordinatorlayout.widget.CoordinatorLayout.onStopNestedScroll(v3, v1);
        v3.mIsAttachedToWindow = v0; // boolean
        return;
    }

    public void writeBooleanArray(boolean[] p0) {
        v4 = this;
        v5 = p0;
        android.view.ViewGroup.onDraw(v4, v5);
        v0 = v4.mDrawStatusBarBackground; // boolean
        if (v0 == null) goto L_0054;
        v0 = v4.mStatusBarBackground; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0054;
        v0 = v4.mLastInsets; // androidx.core.view.WindowInsetsCompat
        v1 = 0;
        if (v0 == null) goto L_0032;
        // virtual: androidx.core.view.WindowInsetsCompat.getSystemWindowInsetTop -> int
        result = androidx.core.view.WindowInsetsCompat.getSystemWindowInsetTop(v0);
        v0 = result;
        goto L_0034;
        v0 = 0;
        if (v0 <= 0) goto L_0054;
        v2 = v4.mStatusBarBackground; // android.graphics.drawable.Drawable
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getWidth -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getWidth(v4);
        v3 = result;
        android.graphics.drawable.Drawable.setBounds(v2, v1, v1, v3, v0);
        v1 = v4.mStatusBarBackground; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v1, v5);
        return;
    }

    public void writeBundle(android.os.Bundle p0) {
        v4 = this;
        v5 = p0;
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v5);
        v0 = result;
        v1 = 1;
        if (v0 != null) goto L_001c;
        androidx.coordinatorlayout.widget.CoordinatorLayout.resetTouchBehaviors(v4, v1);
        v2 = 0;
        // direct: androidx.coordinatorlayout.widget.CoordinatorLayout.performIntercept -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.performIntercept(v4, v5, v2);
        v2 = result;
        if (v0 == v1) goto L_0030;
        v3 = 3;
        if (v0 != v3) goto L_0036;
        androidx.coordinatorlayout.widget.CoordinatorLayout.resetTouchBehaviors(v4, v1);
        return v2;
    }

    protected void writeByteArray(byte[] p0) {
        v7 = this;
        v8 = p0;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        v12 = v21;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v7);
        v0 = result;
        v1 = v7.mDependencySortedChildren; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v1);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_0084;
        v3 = v7.mDependencySortedChildren; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v3, v2);
        v3 = result;
        v3 = (android.view.View) v0;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v3);
        v4 = result;
        v5 = 8;
        if (v4 != v5) goto L_0054;
        goto L_007e;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v3);
        v4 = result;
        v4 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v4);
        v5 = result;
        if (v5 == null) goto L_0078;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onLayoutChild -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onLayoutChild(v5, v7, v3, v0);
        v6 = result;
        if (v6 != null) goto L_007e;
        androidx.coordinatorlayout.widget.CoordinatorLayout.onLayoutChild(v7, v3, v0);
        v2 = v2 + 1;
        goto L_002e;
        return;
    }

    public void writeByteArray(byte[] p0, int p1, int p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        v0 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.checkAnchorChanged -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.checkAnchorChanged(v0);
        v1 = result;
        if (v1 != null) goto L_0054;
        v1 = v0.mAnchorView; // android.view.View
        if (v1 == null) goto L_0038;
        v1 = v0.mAnchorView; // android.view.View
        androidx.coordinatorlayout.widget.CoordinatorLayout.layoutChildWithAnchor(v3, v4, v1, v5);
        goto L_0052;
        v1 = v0.keyline; // int
        if (v1 < 0) goto L_004c;
        v1 = v0.keyline; // int
        androidx.coordinatorlayout.widget.CoordinatorLayout.layoutChildWithKeyline(v3, v4, v1, v5);
        goto L_0052;
        androidx.coordinatorlayout.widget.CoordinatorLayout.layoutChild(v3, v4, v5);
        return;
        v1 = new java.lang.IllegalStateException();
        v2 = "An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.";
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
    }

    protected void writeDouble(double p0) {
        v35 = this;
        v36 = p0;
        v37 = v43;
        v7 = v35;
        androidx.coordinatorlayout.widget.CoordinatorLayout.prepareChildren(v35);
        androidx.coordinatorlayout.widget.CoordinatorLayout.ensurePreDrawListener(v35);
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingLeft(v35); // int
        v8 = result;
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingTop(v35); // int
        v9 = result;
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingRight(v35); // int
        v10 = result;
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getPaddingBottom(v35); // int
        v11 = result;
        result = androidx.core.view.ViewCompat.getLayoutDirection(v35); // int
        v12 = result;
        v0 = 1;
        if (v12 != v0) goto L_004e;
        v1 = 1;
        goto L_0050;
        v1 = 0;
        v14 = v1;
        result = android.view.View$MeasureSpec.getMode(v36); // int
        v15 = result;
        result = android.view.View$MeasureSpec.getSize(v36); // int
        v16 = result;
        result = android.view.View$MeasureSpec.getMode(v37); // int
        v6 = result;
        result = android.view.View$MeasureSpec.getSize(v37); // int
        v17 = result;
        v18 = v8 + v10;
        v19 = v9 + v11;
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getSuggestedMinimumWidth(v35); // int
        v1 = result;
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getSuggestedMinimumHeight(v35); // int
        v2 = result;
        v3 = 0;
        v4 = v7.mLastInsets; // androidx.core.view.WindowInsetsCompat
        if (v4 == null) goto L_00a2;
        result = androidx.core.view.ViewCompat.getFitsSystemWindows(v35); // boolean
        v4 = result;
        if (v4 == null) goto L_00a2;
        goto L_00a4;
        v0 = 0;
        v20 = v0;
        v0 = v7.mDependencySortedChildren; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v5 = result;
        v0 = 0;
        v4 = v0;
        v34 = v3;
        v3 = v1;
        v1 = v34;
        if (v4 >= v5) goto L_0338;
        v0 = v7.mDependencySortedChildren; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v0, v4);
        v0 = result;
        v21 = v0;
        v5 = (android.view.View) v1;
        result = android.view.View.getVisibility(v21); // int
        v0 = result;
        v13 = 8;
        if (v0 != v13) goto L_00fe;
        v24 = v4;
        v25 = v5;
        v27 = v6;
        v22 = 0;
        goto L_0328;
        result = android.view.View.getLayoutParams(v21); // android.view.ViewGroup$LayoutParams
        v0 = result;
        v13 = v0;
        v13 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        v0 = 0;
        v23 = v0;
        v0 = v13.keyline; // int
        if (v0 < 0) goto L_01a6;
        if (v15 == null) goto L_01a6;
        v0 = v13.keyline; // int
        // direct: androidx.coordinatorlayout.widget.CoordinatorLayout.getKeyline -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getKeyline(v7, v0);
        v0 = result;
        v24 = v1;
        v1 = v13.gravity; // int
        // static: androidx.coordinatorlayout.widget.CoordinatorLayout.resolveKeylineGravity -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.resolveKeylineGravity(v1);
        v1 = result;
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v1, v12);
        v1 = result;
        v1 = v1 & 7;
        v25 = v2;
        v2 = 3;
        if (v1 != v2) goto L_0154;
        if (v14 == null) goto L_015e;
        v2 = 5;
        if (v1 != v2) goto L_0178;
        if (v14 == null) goto L_0178;
        v2 = v16 - v10;
        v2 -= v0;
        v27 = v3;
        v3 = 0;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v2);
        v2 = result;
        v23 = v2;
        goto L_01b4;
        v27 = v3;
        if (v1 != v2) goto L_0184;
        if (v14 == null) goto L_018e;
        v2 = 3;
        if (v1 != v2) goto L_01a2;
        if (v14 == null) goto L_01a2;
        v2 = v0 - v8;
        v3 = 0;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v2);
        v2 = result;
        v23 = v2;
        goto L_01b4;
        v3 = 0;
        goto L_01b4;
        v24 = v1;
        v25 = v2;
        v27 = v3;
        v3 = 0;
        v0 = v36;
        v1 = v37;
        if (v20 == null) goto L_0226;
        result = androidx.core.view.ViewCompat.getFitsSystemWindows(v21); // boolean
        v2 = result;
        if (v2 != null) goto L_0226;
        v2 = v7.mLastInsets; // androidx.core.view.WindowInsetsCompat
        // virtual: androidx.core.view.WindowInsetsCompat.getSystemWindowInsetLeft -> int
        result = androidx.core.view.WindowInsetsCompat.getSystemWindowInsetLeft(v2);
        v2 = result;
        v3 = v7.mLastInsets; // androidx.core.view.WindowInsetsCompat
        // virtual: androidx.core.view.WindowInsetsCompat.getSystemWindowInsetRight -> int
        result = androidx.core.view.WindowInsetsCompat.getSystemWindowInsetRight(v3);
        v3 = result;
        v2 += v3;
        v3 = v7.mLastInsets; // androidx.core.view.WindowInsetsCompat
        // virtual: androidx.core.view.WindowInsetsCompat.getSystemWindowInsetTop -> int
        result = androidx.core.view.WindowInsetsCompat.getSystemWindowInsetTop(v3);
        v3 = result;
        v26 = v0;
        v0 = v7.mLastInsets; // androidx.core.view.WindowInsetsCompat
        // virtual: androidx.core.view.WindowInsetsCompat.getSystemWindowInsetBottom -> int
        result = androidx.core.view.WindowInsetsCompat.getSystemWindowInsetBottom(v0);
        v0 = result;
        v3 += v0;
        v0 = v16 - v2;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v0, v15);
        v0 = result;
        v26 = v0;
        v0 = v17 - v3;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v0, v6);
        v1 = result;
        v28 = v1;
        goto L_022e;
        v26 = v0;
        v28 = v1;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v13);
        v29 = result;
        if (v29 == null) goto L_0288;
        v30 = 0;
        v0 = v29;
        v3 = v24;
        v1 = v35;
        v31 = v25;
        v2 = v21;
        v33 = v3;
        v32 = v27;
        v22 = 0;
        v3 = v26;
        v24 = v4;
        v4 = v23;
        v25 = v5;
        v5 = v28;
        v27 = v6;
        v6 = v30;
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onMeasureChild(v0, v1, v2, v3, v4, v5, v6); // boolean
        v0 = result;
        if (v0 != null) goto L_02c0;
        goto L_02a4;
        v33 = v24;
        v31 = v25;
        v32 = v27;
        v22 = 0;
        v24 = v4;
        v25 = v5;
        v27 = v6;
        v5 = 0;
        v0 = v35;
        v1 = v21;
        v2 = v26;
        v3 = v23;
        v4 = v28;
        androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasureChild(v0, v1, v2, v3, v4, v5);
        result = android.view.View.getMeasuredWidth(v21); // int
        v0 = result;
        v0 = v18 + v0;
        v1 = v13.leftMargin; // int
        v0 += v1;
        v1 = v13.rightMargin; // int
        v0 += v1;
        v1 = v32;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v0);
        v0 = result;
        result = android.view.View.getMeasuredHeight(v21); // int
        v1 = result;
        v1 = v19 + v1;
        v2 = v13.topMargin; // int
        v1 += v2;
        v2 = v13.bottomMargin; // int
        v1 += v2;
        v2 = v31;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v1);
        v1 = result;
        result = android.view.View.getMeasuredState(v21); // int
        v2 = result;
        v3 = v33;
        // static: android.view.View.combineMeasuredStates -> int
        result = android.view.View.combineMeasuredStates(v3, v2);
        v2 = result;
        v3 = v0;
        v34 = v2;
        v2 = v1;
        v1 = v34;
        v4 = v24 + 1;
        v5 = v25;
        v6 = v27;
        goto L_00c2;
        v24 = v4;
        v25 = v5;
        v27 = v6;
        v34 = v3;
        v3 = v1;
        v1 = v34;
        v0 = -1.7014118346046923e+38f; // 0xff000000
        v0 &= v3;
        v4 = v36;
        // static: android.view.View.resolveSizeAndState -> int
        result = android.view.View.resolveSizeAndState(v1, v4, v0);
        v0 = result;
        v5 = v3 << 16;
        v6 = v37;
        // static: android.view.View.resolveSizeAndState -> int
        result = android.view.View.resolveSizeAndState(v2, v6, v5);
        v5 = result;
        androidx.coordinatorlayout.widget.CoordinatorLayout.setMeasuredDimension(v7, v0, v5);
        return;
    }

    public void writeDoubleArray(double[] p0) {
        v0 = this;
        v1 = p0;
        v2 = v11;
        v3 = v12;
        v4 = v13;
        v5 = v14;
        androidx.coordinatorlayout.widget.CoordinatorLayout.measureChildWithMargins(v0, v1, v2, v3, v4, v5);
        return;
    }

    public void writeFloat(float p0) {
        v14 = this;
        v15 = p0;
        v16 = v24;
        v17 = v25;
        v18 = v26;
        v7 = v14;
        v0 = 0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount(v14);
        v8 = result;
        v1 = 0;
        v9 = v0;
        v10 = v1;
        if (v10 >= v8) goto L_0094;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt -> android.view.View
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt(v14, v10);
        v11 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v11);
        v0 = result;
        v1 = 8;
        if (v0 != v1) goto L_0044;
        goto L_008e;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v11);
        v0 = result;
        v12 = v0;
        v12 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        v0 = 0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.isNestedScrollAccepted -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.isNestedScrollAccepted(v12, v0);
        v0 = result;
        if (v0 != null) goto L_0062;
        goto L_008e;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v12);
        v13 = result;
        if (v13 == null) goto L_008e;
        v0 = v13;
        v1 = v14;
        v2 = v11;
        v3 = v15;
        v4 = v16;
        v5 = v17;
        v6 = v18;
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onNestedFling(v0, v1, v2, v3, v4, v5, v6); // boolean
        v0 = result;
        v0 |= v9;
        v9 = v0;
        v10 = v10 + 1;
        goto L_0026;
        if (v9 == null) goto L_00a0;
        v0 = 1;
        androidx.coordinatorlayout.widget.CoordinatorLayout.onChildViewsChanged(v14, v0);
        return v9;
    }

    public void writeFloatArray(float[] p0) {
        v12 = this;
        v13 = p0;
        v14 = v21;
        v15 = v22;
        v0 = 0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount(v12);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_0080;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt -> android.view.View
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt(v12, v2);
        v9 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v9);
        v3 = result;
        v4 = 8;
        if (v3 != v4) goto L_003a;
        goto L_007a;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v9);
        v3 = result;
        v10 = v3;
        v10 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        v3 = 0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.isNestedScrollAccepted -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.isNestedScrollAccepted(v10, v3);
        v3 = result;
        if (v3 != null) goto L_0058;
        goto L_007a;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v10);
        v11 = result;
        if (v11 == null) goto L_007a;
        v3 = v11;
        v4 = v12;
        v5 = v9;
        v6 = v13;
        v7 = v14;
        v8 = v15;
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onNestedPreFling(v3, v4, v5, v6, v7, v8); // boolean
        v3 = result;
        v0 |= v3;
        v2 = v2 + 1;
        goto L_001c;
        return v0;
    }

    public void writeInt(int p0) {
        v6 = this;
        v7 = p0;
        v8 = v16;
        v9 = v17;
        v10 = v18;
        v5 = 0;
        v0 = v6;
        v1 = v7;
        v2 = v8;
        v3 = v9;
        v4 = v10;
        androidx.coordinatorlayout.widget.CoordinatorLayout.onNestedPreScroll(v0, v1, v2, v3, v4, v5);
        return;
    }

    public void writeIntArray(int[] p0) {
        v19 = this;
        v20 = p0;
        v21 = v30;
        v22 = v31;
        v23 = v32;
        v24 = v33;
        v8 = v19;
        v0 = 0;
        v1 = 0;
        v2 = 0;
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount(v19); // int
        v9 = result;
        v3 = 0;
        v10 = v0;
        v11 = v1;
        v12 = v2;
        v13 = v3;
        v14 = 0;
        v15 = 1;
        if (v13 >= v9) goto L_0118;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt -> android.view.View
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt(v8, v13);
        v16 = result;
        result = android.view.View.getVisibility(v16); // int
        v0 = result;
        v1 = 8;
        if (v0 != v1) goto L_0056;
        goto L_0112;
        result = android.view.View.getLayoutParams(v16); // android.view.ViewGroup$LayoutParams
        v0 = result;
        v7 = v0;
        v7 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        v6 = v24;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.isNestedScrollAccepted -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.isNestedScrollAccepted(v7, v6);
        v0 = result;
        if (v0 != null) goto L_0076;
        goto L_0112;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v7);
        v17 = result;
        if (v17 == null) goto L_010e;
        v5 = v8.mTempIntPair; // int[]
        v0[v5] = v14;
        v0[v5] = v14;
        v0 = v17;
        v1 = v19;
        v2 = v16;
        v3 = v20;
        v4 = v21;
        v18 = v5;
        v5 = v22;
        v6 = v18;
        v18 = v7;
        v7 = v24;
        androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onNestedPreScroll(v0, v1, v2, v3, v4, v5, v6, v7);
        v0 = v8.mTempIntPair; // int[]
        if (v21 <= 0) goto L_00d2;
        v0 = v0[v0];
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v10, v0);
        v0 = result;
        goto L_00de;
        v0 = v0[v0];
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v10, v0);
        v0 = result;
        v1 = v8.mTempIntPair; // int[]
        if (v22 <= 0) goto L_00f6;
        v1 = v0[v1];
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v11, v1);
        v1 = result;
        goto L_0102;
        v1 = v0[v1];
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v11, v1);
        v1 = result;
        v2 = 1;
        v10 = v0;
        v11 = v1;
        v12 = v2;
        goto L_0112;
        v18 = v7;
        v13 = v13 + 1;
        goto L_0034;
        v0[v23] = v10;
        v0[v23] = v11;
        if (v12 == null) goto L_012a;
        androidx.coordinatorlayout.widget.CoordinatorLayout.onChildViewsChanged(v8, v15);
        return;
    }

    public void writeLong(long p0) {
        v7 = this;
        v8 = p0;
        v9 = v18;
        v10 = v19;
        v11 = v20;
        v12 = v21;
        v6 = 0;
        v0 = v7;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        androidx.coordinatorlayout.widget.CoordinatorLayout.onNestedScroll(v0, v1, v2, v3, v4, v5, v6);
        return;
    }

    public void writeLongArray(long[] p0) {
        v17 = this;
        v18 = p0;
        v19 = v29;
        v20 = v30;
        v21 = v31;
        v22 = v32;
        v23 = v33;
        v9 = v17;
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount(v17); // int
        v10 = result;
        v0 = 0;
        v1 = 0;
        v11 = v0;
        v12 = v1;
        if (v12 >= v10) goto L_00b0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt -> android.view.View
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt(v9, v12);
        v13 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v13);
        v0 = result;
        v1 = 8;
        if (v0 != v1) goto L_0052;
        v15 = v23;
        goto L_00aa;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v13);
        v0 = result;
        v14 = v0;
        v14 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        v15 = v23;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.isNestedScrollAccepted -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.isNestedScrollAccepted(v14, v15);
        v0 = result;
        if (v0 != null) goto L_0072;
        goto L_00aa;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v14);
        v16 = result;
        if (v16 == null) goto L_00aa;
        v0 = v16;
        v1 = v17;
        v2 = v13;
        v3 = v18;
        v4 = v19;
        v5 = v20;
        v6 = v21;
        v7 = v22;
        v8 = v23;
        androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onNestedScroll(v0, v1, v2, v3, v4, v5, v6, v7, v8);
        v0 = 1;
        v11 = v0;
        v12 = v12 + 1;
        goto L_0030;
        v15 = v23;
        if (v11 == null) goto L_00c0;
        v0 = 1;
        androidx.coordinatorlayout.widget.CoordinatorLayout.onChildViewsChanged(v9, v0);
        return;
    }

    public void writeObject(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v3 = v10;
        v4 = v11;
        v0 = 0;
        androidx.coordinatorlayout.widget.CoordinatorLayout.onNestedScrollAccepted(v1, v2, v3, v4, v0);
        return;
    }

    public void writeParcelable(android.os.Parcelable p0) {
        v17 = this;
        v18 = p0;
        v19 = v27;
        v20 = v28;
        v21 = v29;
        v7 = v17;
        v8 = v19;
        v9 = v21;
        v0 = v7.mNestedScrollingParentHelper; // androidx.core.view.NestedScrollingParentHelper
        v10 = v18;
        v11 = v20;
        androidx.core.view.NestedScrollingParentHelper.onNestedScrollAccepted(v0, v10, v8, v11, v9);
        v7.mNestedScrollingTarget = v8; // android.view.View
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount(v17); // int
        v12 = result;
        v0 = 0;
        v13 = v0;
        if (v13 >= v12) goto L_009c;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt -> android.view.View
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt(v7, v13);
        v14 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v14);
        v0 = result;
        v15 = v0;
        v15 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.isNestedScrollAccepted -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.isNestedScrollAccepted(v15, v9);
        v0 = result;
        if (v0 != null) goto L_006a;
        goto L_0096;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v15);
        v16 = result;
        if (v16 == null) goto L_0096;
        v0 = v16;
        v1 = v17;
        v2 = v14;
        v3 = v18;
        v4 = v19;
        v5 = v20;
        v6 = v21;
        androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onNestedScrollAccepted(v0, v1, v2, v3, v4, v5, v6);
        v13 = v13 + 1;
        goto L_0042;
        return;
    }

    protected void writeString(java.lang.String p0) {
        v9 = this;
        v10 = p0;
        v0 = (v10 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState) ? 1 : 0;
        if (v0 != null) goto L_0018;
        android.view.ViewGroup.onRestoreInstanceState(v9, v10);
        return;
        v0 = v10;
        v0 = (androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState) v0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState.getSuperState -> android.os.Parcelable
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState.getSuperState(v0);
        v1 = result;
        android.view.ViewGroup.onRestoreInstanceState(v9, v1);
        v1 = v0.behaviorStates; // android.util.SparseArray
        v2 = 0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount(v9);
        v3 = result;
        if (v2 >= v3) goto L_0084;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt -> android.view.View
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt(v9, v2);
        v4 = result;
        // virtual: android.view.View.getId -> int
        result = android.view.View.getId(v4);
        v5 = result;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getResolvedLayoutParams -> androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getResolvedLayoutParams(v9, v4);
        v6 = result;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v6);
        v7 = result;
        v8 = -1;
        if (v5 == v8) goto L_007e;
        if (v7 == null) goto L_007e;
        // virtual: android.util.SparseArray.get -> java.lang.Object
        result = android.util.SparseArray.get(v1, v5);
        v8 = result;
        v8 = (android.os.Parcelable) v0;
        if (v8 == null) goto L_007e;
        androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onRestoreInstanceState(v7, v9, v4, v8);
        v2 = v2 + 1;
        goto L_003a;
        return;
    }

    protected void writeStrongBinder(android.os.IBinder p0) {
        v9 = this;
        v0 = new androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState();
        // super: android.view.ViewGroup.onSaveInstanceState -> android.os.Parcelable
        result = android.view.ViewGroup.onSaveInstanceState(v9);
        v1 = result;
        v0 = /* new androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState(v1); */ androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState.<init>(v0, v1);
        v1 = new android.util.SparseArray();
        v1 = /* new android.util.SparseArray(); */ android.util.SparseArray.<init>(v1);
        v2 = 0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount(v9);
        v3 = result;
        if (v2 >= v3) goto L_0074;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt -> android.view.View
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt(v9, v2);
        v4 = result;
        // virtual: android.view.View.getId -> int
        result = android.view.View.getId(v4);
        v5 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v6 = result;
        v6 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v6);
        v7 = result;
        v8 = -1;
        if (v5 == v8) goto L_006e;
        if (v7 == null) goto L_006e;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onSaveInstanceState -> android.os.Parcelable
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onSaveInstanceState(v7, v9, v4);
        v8 = result;
        if (v8 == null) goto L_006e;
        android.util.SparseArray.append(v1, v5, v8);
        v2 = v2 + 1;
        goto L_002a;
        v0.behaviorStates = v1; // android.util.SparseArray
        return v0;
    }

    public void writeStrongInterface(android.os.IInterface p0) {
        v1 = this;
        v2 = p0;
        v3 = v10;
        v4 = v11;
        v0 = 0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.onStartNestedScroll -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.onStartNestedScroll(v1, v2, v3, v4, v0);
        v0 = result;
        return v0;
    }

    public void writeVersionedParcelable(androidx.versionedparcelable.VersionedParcelable p0) {
        v15 = this;
        v16 = p0;
        v17 = v25;
        v18 = v26;
        v19 = v27;
        v7 = v19;
        v0 = 0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount(v15);
        v8 = result;
        v1 = 0;
        v9 = v0;
        v10 = v1;
        if (v10 >= v8) goto L_009c;
        v11 = v15;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt -> android.view.View
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt(v15, v10);
        v12 = result;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v12);
        v0 = result;
        v1 = 8;
        if (v0 != v1) goto L_0048;
        goto L_0096;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v12);
        v0 = result;
        v13 = v0;
        v13 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v13);
        v14 = result;
        if (v14 == null) goto L_008e;
        v0 = v14;
        v1 = v15;
        v2 = v12;
        v3 = v16;
        v4 = v17;
        v5 = v18;
        v6 = v19;
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onStartNestedScroll(v0, v1, v2, v3, v4, v5, v6); // boolean
        v0 = result;
        v1 = v9 | v0;
        androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.setNestedScrollAccepted(v13, v7, v0);
        v9 = v1;
        goto L_0096;
        v0 = 0;
        androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.setNestedScrollAccepted(v13, v7, v0);
        v10 = v10 + 1;
        goto L_0028;
        v11 = v15;
        return v9;
    }

    public boolean allowSerialization() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        androidx.coordinatorlayout.widget.CoordinatorLayout.onStopNestedScroll(v1, v2, v0);
        return;
    }

    public int[] deprecatedIds() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = v5.mNestedScrollingParentHelper; // androidx.core.view.NestedScrollingParentHelper
        androidx.core.view.NestedScrollingParentHelper.onStopNestedScroll(v0, v6, v7);
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildCount(v5);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_006a;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt -> android.view.View
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getChildAt(v5, v1);
        v2 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v3 = result;
        v3 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.isNestedScrollAccepted -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.isNestedScrollAccepted(v3, v7);
        v4 = result;
        if (v4 != null) goto L_0046;
        goto L_0064;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v3);
        v4 = result;
        if (v4 == null) goto L_0058;
        androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onStopNestedScroll(v4, v5, v2, v6, v7);
        androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.resetNestedScroll(v3, v7);
        androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.resetChangedAfterNestedScroll(v3);
        v1 = v1 + 1;
        goto L_0020;
        v1 = 0;
        v5.mNestedScrollingTarget = v1; // android.view.View
        return;
    }

    public boolean ignoreParcelables() {
        v18 = this;
        v19 = v24;
        v0 = v18;
        v1 = v19;
        v2 = 0;
        v3 = 0;
        v4 = 0;
        result = android.view.MotionEvent.getActionMasked(v19); // int
        v5 = result;
        v6 = v0.mBehaviorTouchView; // android.view.View
        v7 = 1;
        if (v6 != null) goto L_0036;
        // direct: androidx.coordinatorlayout.widget.CoordinatorLayout.performIntercept -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.performIntercept(v0, v1, v7);
        v6 = result;
        v3 = v6;
        if (v6 == null) goto L_005e;
        v6 = v0.mBehaviorTouchView; // android.view.View
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v6);
        v6 = result;
        v6 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v6);
        v8 = result;
        if (v8 == null) goto L_005e;
        v9 = v0.mBehaviorTouchView; // android.view.View
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onTouchEvent -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onTouchEvent(v8, v0, v9, v1);
        v2 = result;
        v6 = v0.mBehaviorTouchView; // android.view.View
        if (v6 != null) goto L_0072;
        result = android.view.ViewGroup.onTouchEvent(v18, v19); // boolean
        v6 = result;
        v2 |= v6;
        goto L_00a0;
        if (v3 == null) goto L_00a0;
        if (v4 != null) goto L_009a;
        // static: android.os.SystemClock.uptimeMillis -> long
        result = android.os.SystemClock.uptimeMillis();
        v16 = result;
        v12 = 3;
        v13 = 0;
        v14 = 0;
        v15 = 0;
        v8 = v0;
        v10 = v0;
        result = android.view.MotionEvent.obtain(v8, v9, v10, v11, v12, v13, v14, v15); // android.view.MotionEvent
        v4 = result;
        // super: android.view.ViewGroup.onTouchEvent -> boolean
        result = android.view.ViewGroup.onTouchEvent(v0, v4);
        if (v4 == null) goto L_00ac;
        android.view.MotionEvent.recycle(v4);
        if (v5 == v7) goto L_00b6;
        v6 = 3;
        if (v5 != v6) goto L_00be;
        v6 = 0;
        androidx.coordinatorlayout.widget.CoordinatorLayout.resetTouchBehaviors(v0, v6);
        return v2;
    }

     void CoordinatorLayout() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v0 = result;
        v0 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.setLastChildRect(v0, v3);
        return;
    }

     void CoordinatorLayout() {
        v2 = this;
        v0 = v2.mIsAttachedToWindow; // boolean
        if (v0 == null) goto L_0026;
        v0 = v2.mOnPreDrawListener; // androidx.coordinatorlayout.widget.CoordinatorLayout$OnPreDrawListener
        if (v0 == null) goto L_0026;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getViewTreeObserver -> android.view.ViewTreeObserver
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getViewTreeObserver(v2);
        v0 = result;
        v1 = v2.mOnPreDrawListener; // androidx.coordinatorlayout.widget.CoordinatorLayout$OnPreDrawListener
        android.view.ViewTreeObserver.removeOnPreDrawListener(v0, v1);
        v0 = 0;
        v2.mNeedsPreDrawListener = v0; // boolean
        return;
    }

    public void CoordinatorLayout() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        v0 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) v0;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior -> androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.getBehavior(v0);
        v1 = result;
        if (v1 == null) goto L_0038;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onRequestChildRectangleOnScreen -> boolean
        result = androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.onRequestChildRectangleOnScreen(v1, v3, v4, v5, v6);
        v2 = result;
        if (v2 == null) goto L_0038;
        v2 = 1;
        return v2;
        // super: android.view.ViewGroup.requestChildRectangleOnScreen -> boolean
        result = android.view.ViewGroup.requestChildRectangleOnScreen(v3, v4, v5, v6);
        v2 = result;
        return v2;
    }

    public void CoordinatorLayout() {
        v1 = this;
        v2 = v7;
        android.view.ViewGroup.requestDisallowInterceptTouchEvent(v1, v2);
        if (v2 == null) goto L_0028;
        v0 = v1.mDisallowInterceptReset; // boolean
        if (v0 != null) goto L_0028;
        v0 = 0;
        androidx.coordinatorlayout.widget.CoordinatorLayout.resetTouchBehaviors(v1, v0);
        v0 = 1;
        v1.mDisallowInterceptReset = v0; // boolean
        return;
    }

    public void CoordinatorLayout() {
        v0 = this;
        v1 = v6;
        android.view.ViewGroup.setFitsSystemWindows(v0, v1);
        androidx.coordinatorlayout.widget.CoordinatorLayout.setupForInsets(v0);
        return;
    }

    public void finishUpdate(android.view.View p0) {
        v0 = this;
        v1 = p0;
        v0.mOnHierarchyChangeListener = v1; // android.view.ViewGroup$OnHierarchyChangeListener
        return;
    }

    public void finishUpdate(android.view.ViewGroup p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mStatusBarBackground; // android.graphics.drawable.Drawable
        if (v0 == v4) goto L_008e;
        v1 = 0;
        if (v0 == null) goto L_001c;
        android.graphics.drawable.Drawable.setCallback(v0, v1);
        if (v4 == null) goto L_0028;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v4);
        v1 = result;
        v3.mStatusBarBackground = v1; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_0088;
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v1);
        v0 = result;
        if (v0 == null) goto L_004e;
        v0 = v3.mStatusBarBackground; // android.graphics.drawable.Drawable
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getDrawableState -> int[]
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getDrawableState(v3);
        v1 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v1);
        v0 = v3.mStatusBarBackground; // android.graphics.drawable.Drawable
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v3);
        v1 = result;
        // static: androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection -> boolean
        result = androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection(v0, v1);
        v0 = v3.mStatusBarBackground; // android.graphics.drawable.Drawable
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getVisibility -> int
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getVisibility(v3);
        v1 = result;
        v2 = 0;
        if (v1 != null) goto L_0076;
        v1 = 1;
        goto L_0078;
        v1 = 0;
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v0, v1, v2);
        v0 = v3.mStatusBarBackground; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setCallback(v0, v3);
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v3);
        return;
    }

    public int getCount() {
        v1 = this;
        v2 = v7;
        v0 = new android.graphics.drawable.ColorDrawable();
        v0 = /* new android.graphics.drawable.ColorDrawable(v2); */ android.graphics.drawable.ColorDrawable.<init>(v0, v2);
        androidx.coordinatorlayout.widget.CoordinatorLayout.setStatusBarBackground(v1, v0);
        return;
    }

    public int getItemPosition(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        if (v2 == null) goto L_001e;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getContext -> android.content.Context
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getContext(v1);
        v0 = result;
        // static: androidx.core.content.ContextCompat.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.content.ContextCompat.getDrawable(v0, v2);
        v0 = result;
        goto L_0020;
        v0 = 0;
        androidx.coordinatorlayout.widget.CoordinatorLayout.setStatusBarBackground(v1, v0);
        return;
    }

    public float getPageWidth(int p0) {
        v3 = this;
        v4 = p0;
        android.view.ViewGroup.setVisibility(v3, v4);
        v0 = 0;
        if (v4 != null) goto L_0018;
        v1 = 1;
        goto L_001a;
        v1 = 0;
        v2 = v3.mStatusBarBackground; // android.graphics.drawable.Drawable
        if (v2 == null) goto L_0038;
        // virtual: android.graphics.drawable.Drawable.isVisible -> boolean
        result = android.graphics.drawable.Drawable.isVisible(v2);
        v2 = result;
        if (v2 == v1) goto L_0038;
        v2 = v3.mStatusBarBackground; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v2, v1, v0);
        return;
    }

    final java.lang.Object instantiateItem(android.view.ViewGroup p0, int p1) {
        v3 = this;
        v4 = p0;
        v0 = v3.mLastInsets; // androidx.core.view.WindowInsetsCompat
        // static: androidx.core.util.ObjectsCompat.equals -> boolean
        result = androidx.core.util.ObjectsCompat.equals(v0, v4);
        v0 = result;
        if (v0 != null) goto L_0062;
        v3.mLastInsets = v4; // androidx.core.view.WindowInsetsCompat
        v0 = 1;
        v1 = 0;
        if (v4 == null) goto L_0034;
        // virtual: androidx.core.view.WindowInsetsCompat.getSystemWindowInsetTop -> int
        result = androidx.core.view.WindowInsetsCompat.getSystemWindowInsetTop(v4);
        v2 = result;
        if (v2 <= 0) goto L_0034;
        v2 = 1;
        goto L_0036;
        v2 = 0;
        v3.mDrawStatusBarBackground = v2; // boolean
        if (v2 != null) goto L_004c;
        // virtual: androidx.coordinatorlayout.widget.CoordinatorLayout.getBackground -> android.graphics.drawable.Drawable
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.getBackground(v3);
        v2 = result;
        if (v2 != null) goto L_004c;
        goto L_004e;
        v0 = 0;
        androidx.coordinatorlayout.widget.CoordinatorLayout.setWillNotDraw(v3, v0);
        // direct: androidx.coordinatorlayout.widget.CoordinatorLayout.dispatchApplyWindowInsetsToBehaviors -> androidx.core.view.WindowInsetsCompat
        result = androidx.coordinatorlayout.widget.CoordinatorLayout.dispatchApplyWindowInsetsToBehaviors(v3, v4);
        v4 = result;
        androidx.coordinatorlayout.widget.CoordinatorLayout.requestLayout(v3);
        return v4;
    }

    protected void notifyDataSetChanged() {
        v1 = this;
        v2 = v7;
        // super: android.view.ViewGroup.verifyDrawable -> boolean
        result = android.view.ViewGroup.verifyDrawable(v1, v2);
        v0 = result;
        if (v0 != null) goto L_0022;
        v0 = v1.mStatusBarBackground; // android.graphics.drawable.Drawable
        if (v2 != v0) goto L_001e;
        goto L_0022;
        v0 = 0;
        goto L_0024;
        v0 = 1;
        return v0;
    }

}
