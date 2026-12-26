package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/ScrollingTabContainerView;
public class ScrollingTabContainerView extends android.widget.HorizontalScrollView implements android.widget.AdapterView$OnItemSelectedListener {

    // --- Static Fields ---
    private static final int FADE_DURATION;
    private static java.lang.String TAG;
    private static final android.view.animation.Interpolator sAlphaInterpolator;

    // --- Instance Fields ---
    private boolean mAllowCollapse;
    private int mContentHeight;
     int mMaxTabWidth;
    private int mSelectedTabIndex;
     int mStackedTabMaxWidth;
    private androidx.appcompat.widget.ScrollingTabContainerView$TabClickListener mTabClickListener;
     androidx.appcompat.widget.LinearLayoutCompat mTabLayout;
     java.lang.Runnable mTabSelector;
    private android.widget.Spinner mTabSpinner;
    protected final androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener mVisAnimListener;
    protected android.view.ViewPropertyAnimator mVisibilityAnim;

    static {
        v0 = "ScrollingTabContainerView";
        androidx.appcompat.widget.ScrollingTabContainerView.TAG = v0; // static java.lang.String
        v0 = new android.view.animation.DecelerateInterpolator();
        v0 = /* new android.view.animation.DecelerateInterpolator(); */ android.view.animation.DecelerateInterpolator.<init>(v0);
        androidx.appcompat.widget.ScrollingTabContainerView.sAlphaInterpolator = v0; // static android.view.animation.Interpolator
        return;
    }

    public void ScrollingTabContainerView(android.content.Context p0) {
        v5 = this;
        v6 = p0;
        v5 = /* new android.widget.HorizontalScrollView(v6); */ android.widget.HorizontalScrollView.<init>(v5, v6);
        v0 = new androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener();
        v0 = /* new androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener(v5); */ androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener.<init>(v0, v5);
        v5.mVisAnimListener = v0; // androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener
        v0 = 0;
        androidx.appcompat.widget.ScrollingTabContainerView.setHorizontalScrollBarEnabled(v5, v0);
        // static: androidx.appcompat.view.ActionBarPolicy.get -> androidx.appcompat.view.ActionBarPolicy
        result = androidx.appcompat.view.ActionBarPolicy.get(v6);
        v0 = result;
        // virtual: androidx.appcompat.view.ActionBarPolicy.getTabContainerHeight -> int
        result = androidx.appcompat.view.ActionBarPolicy.getTabContainerHeight(v0);
        v1 = result;
        androidx.appcompat.widget.ScrollingTabContainerView.setContentHeight(v5, v1);
        // virtual: androidx.appcompat.view.ActionBarPolicy.getStackedTabMaxWidth -> int
        result = androidx.appcompat.view.ActionBarPolicy.getStackedTabMaxWidth(v0);
        v1 = result;
        v5.mStackedTabMaxWidth = v1; // int
        // direct: androidx.appcompat.widget.ScrollingTabContainerView.createTabLayout -> androidx.appcompat.widget.LinearLayoutCompat
        result = androidx.appcompat.widget.ScrollingTabContainerView.createTabLayout(v5);
        v1 = result;
        v5.mTabLayout = v1; // androidx.appcompat.widget.LinearLayoutCompat
        v2 = new android.view.ViewGroup$LayoutParams();
        v3 = -2;
        v4 = -1;
        v2 = /* new android.view.ViewGroup$LayoutParams(v3, v4); */ android.view.ViewGroup$LayoutParams.<init>(v2, v3, v4);
        androidx.appcompat.widget.ScrollingTabContainerView.addView(v5, v1, v2);
        return;
    }

    private android.widget.Spinner createSpinner() {
        v4 = this;
        v0 = new androidx.appcompat.widget.AppCompatSpinner();
        // virtual: androidx.appcompat.widget.ScrollingTabContainerView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ScrollingTabContainerView.getContext(v4);
        v1 = result;
        v2 = androidx.appcompat.R$attr.actionDropDownStyle; // static int
        v3 = 0;
        v0 = /* new androidx.appcompat.widget.AppCompatSpinner(v1, v3, v2); */ androidx.appcompat.widget.AppCompatSpinner.<init>(v0, v1, v3, v2);
        v1 = new androidx.appcompat.widget.LinearLayoutCompat$LayoutParams();
        v2 = -2;
        v3 = -1;
        v1 = /* new androidx.appcompat.widget.LinearLayoutCompat$LayoutParams(v2, v3); */ androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.<init>(v1, v2, v3);
        android.widget.Spinner.setLayoutParams(v0, v1);
        android.widget.Spinner.setOnItemSelectedListener(v0, v4);
        return v0;
    }

    private androidx.appcompat.widget.LinearLayoutCompat createTabLayout() {
        v4 = this;
        v0 = new androidx.appcompat.widget.LinearLayoutCompat();
        // virtual: androidx.appcompat.widget.ScrollingTabContainerView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ScrollingTabContainerView.getContext(v4);
        v1 = result;
        v2 = androidx.appcompat.R$attr.actionBarTabBarStyle; // static int
        v3 = 0;
        v0 = /* new androidx.appcompat.widget.LinearLayoutCompat(v1, v3, v2); */ androidx.appcompat.widget.LinearLayoutCompat.<init>(v0, v1, v3, v2);
        v1 = 1;
        androidx.appcompat.widget.LinearLayoutCompat.setMeasureWithLargestChildEnabled(v0, v1);
        v1 = 17;
        androidx.appcompat.widget.LinearLayoutCompat.setGravity(v0, v1);
        v1 = new androidx.appcompat.widget.LinearLayoutCompat$LayoutParams();
        v2 = -2;
        v3 = -1;
        v1 = /* new androidx.appcompat.widget.LinearLayoutCompat$LayoutParams(v2, v3); */ androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.<init>(v1, v2, v3);
        androidx.appcompat.widget.LinearLayoutCompat.setLayoutParams(v0, v1);
        return v0;
    }

    private boolean isCollapsed() {
        v1 = this;
        v0 = v1.mTabSpinner; // android.widget.Spinner
        if (v0 == null) goto L_001c;
        // virtual: android.widget.Spinner.getParent -> android.view.ViewParent
        result = android.widget.Spinner.getParent(v0);
        v0 = result;
        if (v0 != v1) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

    private void performCollapse() {
        v4 = this;
        // direct: androidx.appcompat.widget.ScrollingTabContainerView.isCollapsed -> boolean
        result = androidx.appcompat.widget.ScrollingTabContainerView.isCollapsed(v4);
        v0 = result;
        if (v0 == null) goto L_0012;
        return;
        v0 = v4.mTabSpinner; // android.widget.Spinner
        if (v0 != null) goto L_0026;
        // direct: androidx.appcompat.widget.ScrollingTabContainerView.createSpinner -> android.widget.Spinner
        result = androidx.appcompat.widget.ScrollingTabContainerView.createSpinner(v4);
        v0 = result;
        v4.mTabSpinner = v0; // android.widget.Spinner
        v0 = v4.mTabLayout; // androidx.appcompat.widget.LinearLayoutCompat
        androidx.appcompat.widget.ScrollingTabContainerView.removeView(v4, v0);
        v0 = v4.mTabSpinner; // android.widget.Spinner
        v1 = new android.view.ViewGroup$LayoutParams();
        v2 = -2;
        v3 = -1;
        v1 = /* new android.view.ViewGroup$LayoutParams(v2, v3); */ android.view.ViewGroup$LayoutParams.<init>(v1, v2, v3);
        androidx.appcompat.widget.ScrollingTabContainerView.addView(v4, v0, v1);
        v0 = v4.mTabSpinner; // android.widget.Spinner
        // virtual: android.widget.Spinner.getAdapter -> android.widget.SpinnerAdapter
        result = android.widget.Spinner.getAdapter(v0);
        v0 = result;
        if (v0 != null) goto L_006c;
        v0 = v4.mTabSpinner; // android.widget.Spinner
        v1 = new androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter();
        v1 = /* new androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter(v4); */ androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter.<init>(v1, v4);
        android.widget.Spinner.setAdapter(v0, v1);
        v0 = v4.mTabSelector; // java.lang.Runnable
        if (v0 == null) goto L_0080;
        // virtual: androidx.appcompat.widget.ScrollingTabContainerView.removeCallbacks -> boolean
        result = androidx.appcompat.widget.ScrollingTabContainerView.removeCallbacks(v4, v0);
        v0 = 0;
        v4.mTabSelector = v0; // java.lang.Runnable
        v0 = v4.mTabSpinner; // android.widget.Spinner
        v1 = v4.mSelectedTabIndex; // int
        android.widget.Spinner.setSelection(v0, v1);
        return;
    }

    private boolean performExpand() {
        v5 = this;
        // direct: androidx.appcompat.widget.ScrollingTabContainerView.isCollapsed -> boolean
        result = androidx.appcompat.widget.ScrollingTabContainerView.isCollapsed(v5);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0014;
        return v1;
        v0 = v5.mTabSpinner; // android.widget.Spinner
        androidx.appcompat.widget.ScrollingTabContainerView.removeView(v5, v0);
        v0 = v5.mTabLayout; // androidx.appcompat.widget.LinearLayoutCompat
        v2 = new android.view.ViewGroup$LayoutParams();
        v3 = -2;
        v4 = -1;
        v2 = /* new android.view.ViewGroup$LayoutParams(v3, v4); */ android.view.ViewGroup$LayoutParams.<init>(v2, v3, v4);
        androidx.appcompat.widget.ScrollingTabContainerView.addView(v5, v0, v2);
        v0 = v5.mTabSpinner; // android.widget.Spinner
        // virtual: android.widget.Spinner.getSelectedItemPosition -> int
        result = android.widget.Spinner.getSelectedItemPosition(v0);
        v0 = result;
        androidx.appcompat.widget.ScrollingTabContainerView.setTabSelected(v5, v0);
        return v1;
    }

    public void sendMessageAtFrontOfQueue(androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem p0) {
        v6 = this;
        v7 = p0;
        v8 = v15;
        v9 = v16;
        v0 = 0;
        // virtual: androidx.appcompat.widget.ScrollingTabContainerView.createTabView -> androidx.appcompat.widget.ScrollingTabContainerView$TabView
        result = androidx.appcompat.widget.ScrollingTabContainerView.createTabView(v6, v7, v0);
        v1 = result;
        v2 = v6.mTabLayout; // androidx.appcompat.widget.LinearLayoutCompat
        v3 = new androidx.appcompat.widget.LinearLayoutCompat$LayoutParams();
        v4 = -1;
        v5 = 1.0f; // 0x3f800000
        v3 = /* new androidx.appcompat.widget.LinearLayoutCompat$LayoutParams(v0, v4, v5); */ androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.<init>(v3, v0, v4, v5);
        androidx.appcompat.widget.LinearLayoutCompat.addView(v2, v1, v8, v3);
        v0 = v6.mTabSpinner; // android.widget.Spinner
        if (v0 == null) goto L_004e;
        // virtual: android.widget.Spinner.getAdapter -> android.widget.SpinnerAdapter
        result = android.widget.Spinner.getAdapter(v0);
        v0 = result;
        v0 = (androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter) v0;
        androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter.notifyDataSetChanged(v0);
        if (v9 == null) goto L_005a;
        v0 = 1;
        androidx.appcompat.widget.ScrollingTabContainerView$TabView.setSelected(v1, v0);
        v0 = v6.mAllowCollapse; // boolean
        if (v0 == null) goto L_0068;
        androidx.appcompat.widget.ScrollingTabContainerView.requestLayout(v6);
        return;
    }

    public void updateRange(int p0, int p1, int p2, int p3, int p4) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v0 = 0;
        // virtual: androidx.appcompat.widget.ScrollingTabContainerView.createTabView -> androidx.appcompat.widget.ScrollingTabContainerView$TabView
        result = androidx.appcompat.widget.ScrollingTabContainerView.createTabView(v6, v7, v0);
        v1 = result;
        v2 = v6.mTabLayout; // androidx.appcompat.widget.LinearLayoutCompat
        v3 = new androidx.appcompat.widget.LinearLayoutCompat$LayoutParams();
        v4 = -1;
        v5 = 1.0f; // 0x3f800000
        v3 = /* new androidx.appcompat.widget.LinearLayoutCompat$LayoutParams(v0, v4, v5); */ androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.<init>(v3, v0, v4, v5);
        androidx.appcompat.widget.LinearLayoutCompat.addView(v2, v1, v3);
        v0 = v6.mTabSpinner; // android.widget.Spinner
        if (v0 == null) goto L_004a;
        // virtual: android.widget.Spinner.getAdapter -> android.widget.SpinnerAdapter
        result = android.widget.Spinner.getAdapter(v0);
        v0 = result;
        v0 = (androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter) v0;
        androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter.notifyDataSetChanged(v0);
        if (v8 == null) goto L_0056;
        v0 = 1;
        androidx.appcompat.widget.ScrollingTabContainerView$TabView.setSelected(v1, v0);
        v0 = v6.mAllowCollapse; // boolean
        if (v0 == null) goto L_0064;
        androidx.appcompat.widget.ScrollingTabContainerView.requestLayout(v6);
        return;
    }

    public void removeMessages(int p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mTabLayout; // androidx.appcompat.widget.LinearLayoutCompat
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getChildAt -> android.view.View
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildAt(v0, v3);
        v0 = result;
        v1 = v2.mTabSelector; // java.lang.Runnable
        if (v1 == null) goto L_0022;
        // virtual: androidx.appcompat.widget.ScrollingTabContainerView.removeCallbacks -> boolean
        result = androidx.appcompat.widget.ScrollingTabContainerView.removeCallbacks(v2, v1);
        v1 = new androidx.appcompat.widget.ScrollingTabContainerView$1();
        v1 = /* new androidx.appcompat.widget.ScrollingTabContainerView$1(v2, v0); */ androidx.appcompat.widget.ScrollingTabContainerView$1.<init>(v1, v2, v0);
        v2.mTabSelector = v1; // java.lang.Runnable
        // virtual: androidx.appcompat.widget.ScrollingTabContainerView.post -> boolean
        result = androidx.appcompat.widget.ScrollingTabContainerView.post(v2, v1);
        return;
    }

    public void sendMessage(androidx.recyclerview.widget.MessageThreadUtil$SyncQueueItem p0) {
        v4 = this;
        v5 = p0;
        v0 = v4.mVisibilityAnim; // android.view.ViewPropertyAnimator
        if (v0 == null) goto L_0016;
        android.view.ViewPropertyAnimator.cancel(v0);
        v0 = 200L;
        v2 = 0;
        if (v5 != null) goto L_0070;
        // virtual: androidx.appcompat.widget.ScrollingTabContainerView.getVisibility -> int
        result = androidx.appcompat.widget.ScrollingTabContainerView.getVisibility(v4);
        v3 = result;
        if (v3 == null) goto L_0032;
        androidx.appcompat.widget.ScrollingTabContainerView.setAlpha(v4, v2);
        // virtual: androidx.appcompat.widget.ScrollingTabContainerView.animate -> android.view.ViewPropertyAnimator
        result = androidx.appcompat.widget.ScrollingTabContainerView.animate(v4);
        v2 = result;
        v3 = 1.0f; // 0x3f800000
        // virtual: android.view.ViewPropertyAnimator.alpha -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.alpha(v2, v3);
        v2 = result;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v2, v0, v1);
        v0 = androidx.appcompat.widget.ScrollingTabContainerView.sAlphaInterpolator; // static android.view.animation.Interpolator
        // virtual: android.view.ViewPropertyAnimator.setInterpolator -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setInterpolator(v2, v0);
        v0 = v4.mVisAnimListener; // androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener
        // virtual: androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener.withFinalVisibility -> androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener
        result = androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener.withFinalVisibility(v0, v2, v5);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.setListener -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setListener(v2, v0);
        android.view.ViewPropertyAnimator.start(v2);
        goto L_00a8;
        // virtual: androidx.appcompat.widget.ScrollingTabContainerView.animate -> android.view.ViewPropertyAnimator
        result = androidx.appcompat.widget.ScrollingTabContainerView.animate(v4);
        v3 = result;
        // virtual: android.view.ViewPropertyAnimator.alpha -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.alpha(v3, v2);
        v2 = result;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v2, v0, v1);
        v0 = androidx.appcompat.widget.ScrollingTabContainerView.sAlphaInterpolator; // static android.view.animation.Interpolator
        // virtual: android.view.ViewPropertyAnimator.setInterpolator -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setInterpolator(v2, v0);
        v0 = v4.mVisAnimListener; // androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener
        // virtual: androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener.withFinalVisibility -> androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener
        result = androidx.appcompat.widget.ScrollingTabContainerView$VisibilityAnimListener.withFinalVisibility(v0, v2, v5);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.setListener -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setListener(v2, v0);
        android.view.ViewPropertyAnimator.start(v2);
        return;
    }

     void ScrollingTabContainerView() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        v0 = new androidx.appcompat.widget.ScrollingTabContainerView$TabView();
        // virtual: androidx.appcompat.widget.ScrollingTabContainerView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ScrollingTabContainerView.getContext(v4);
        v1 = result;
        v0 = /* new androidx.appcompat.widget.ScrollingTabContainerView$TabView(v4, v1, v5, v6); */ androidx.appcompat.widget.ScrollingTabContainerView$TabView.<init>(v0, v4, v1, v5, v6);
        if (v6 == null) goto L_0042;
        v1 = 0;
        androidx.appcompat.widget.ScrollingTabContainerView$TabView.setBackgroundDrawable(v0, v1);
        v1 = new android.widget.AbsListView$LayoutParams();
        v2 = -1;
        v3 = v4.mContentHeight; // int
        v1 = /* new android.widget.AbsListView$LayoutParams(v2, v3); */ android.widget.AbsListView$LayoutParams.<init>(v1, v2, v3);
        androidx.appcompat.widget.ScrollingTabContainerView$TabView.setLayoutParams(v0, v1);
        goto L_006a;
        v1 = 1;
        androidx.appcompat.widget.ScrollingTabContainerView$TabView.setFocusable(v0, v1);
        v1 = v4.mTabClickListener; // androidx.appcompat.widget.ScrollingTabContainerView$TabClickListener
        if (v1 != null) goto L_0060;
        v1 = new androidx.appcompat.widget.ScrollingTabContainerView$TabClickListener();
        v1 = /* new androidx.appcompat.widget.ScrollingTabContainerView$TabClickListener(v4); */ androidx.appcompat.widget.ScrollingTabContainerView$TabClickListener.<init>(v1, v4);
        v4.mTabClickListener = v1; // androidx.appcompat.widget.ScrollingTabContainerView$TabClickListener
        v1 = v4.mTabClickListener; // androidx.appcompat.widget.ScrollingTabContainerView$TabClickListener
        androidx.appcompat.widget.ScrollingTabContainerView$TabView.setOnClickListener(v0, v1);
        return v0;
    }

    public androidx.recyclerview.widget.ThreadUtil$MainThreadCallback getMainThreadProxy(androidx.recyclerview.widget.ThreadUtil$MainThreadCallback p0) {
        v1 = this;
        android.widget.HorizontalScrollView.onAttachedToWindow(v1);
        v0 = v1.mTabSelector; // java.lang.Runnable
        if (v0 == null) goto L_0018;
        // virtual: androidx.appcompat.widget.ScrollingTabContainerView.post -> boolean
        result = androidx.appcompat.widget.ScrollingTabContainerView.post(v1, v0);
        return;
    }

    protected androidx.recyclerview.widget.AdapterHelper$UpdateOp obtainUpdateOp(int p0, int p1, int p2, java.lang.Object p3) {
        v2 = this;
        v3 = p0;
        android.widget.HorizontalScrollView.onConfigurationChanged(v2, v3);
        // virtual: androidx.appcompat.widget.ScrollingTabContainerView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ScrollingTabContainerView.getContext(v2);
        v0 = result;
        // static: androidx.appcompat.view.ActionBarPolicy.get -> androidx.appcompat.view.ActionBarPolicy
        result = androidx.appcompat.view.ActionBarPolicy.get(v0);
        v0 = result;
        // virtual: androidx.appcompat.view.ActionBarPolicy.getTabContainerHeight -> int
        result = androidx.appcompat.view.ActionBarPolicy.getTabContainerHeight(v0);
        v1 = result;
        androidx.appcompat.widget.ScrollingTabContainerView.setContentHeight(v2, v1);
        // virtual: androidx.appcompat.view.ActionBarPolicy.getStackedTabMaxWidth -> int
        result = androidx.appcompat.view.ActionBarPolicy.getStackedTabMaxWidth(v0);
        v1 = result;
        v2.mStackedTabMaxWidth = v1; // int
        return;
    }

    public void recycleUpdateOp(androidx.recyclerview.widget.AdapterHelper$UpdateOp p0) {
        v1 = this;
        android.widget.HorizontalScrollView.onDetachedFromWindow(v1);
        v0 = v1.mTabSelector; // java.lang.Runnable
        if (v0 == null) goto L_0018;
        // virtual: androidx.appcompat.widget.ScrollingTabContainerView.removeCallbacks -> boolean
        result = androidx.appcompat.widget.ScrollingTabContainerView.removeCallbacks(v1, v0);
        return;
    }

    public void ScrollingTabContainerView(androidx.recyclerview.widget.OpReorderer$Callback p0) {
        v2 = this;
        v3 = p0;
        v4 = v13;
        v5 = v14;
        v6 = v0;
        v0 = v4;
        v0 = (androidx.appcompat.widget.ScrollingTabContainerView$TabView) v0;
        // virtual: androidx.appcompat.widget.ScrollingTabContainerView$TabView.getTab -> androidx.appcompat.app.ActionBar$Tab
        result = androidx.appcompat.widget.ScrollingTabContainerView$TabView.getTab(v0);
        v1 = result;
        androidx.appcompat.app.ActionBar$Tab.select(v1);
        return;
    }

    public int getLastMoveOutOfOrder(java.util.List p0) {
        v8 = this;
        v9 = p0;
        v10 = v16;
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v9);
        v0 = result;
        v1 = 1;
        v2 = 0;
        v3 = 2.0f; // 0x40000000
        if (v0 != v3) goto L_0024;
        v4 = 1;
        goto L_0026;
        v4 = 0;
        androidx.appcompat.widget.ScrollingTabContainerView.setFillViewport(v8, v4);
        v5 = v8.mTabLayout; // androidx.appcompat.widget.LinearLayoutCompat
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getChildCount -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildCount(v5);
        v5 = result;
        if (v5 <= v1) goto L_008e;
        if (v0 == v3) goto L_0048;
        v6 = -0.0f; // 0x80000000
        if (v0 != v6) goto L_008e;
        v6 = 2;
        if (v5 <= v6) goto L_006a;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v9);
        v6 = result;
        v6 = (float) v6;
        v7 = 1053609165;
        v6 = v6 * v7;
        v6 = (int) v6;
        v8.mMaxTabWidth = v6; // int
        goto L_0078;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v9);
        v7 = result;
        v7 /= v6;
        v8.mMaxTabWidth = v7; // int
        v6 = v8.mMaxTabWidth; // int
        v7 = v8.mStackedTabMaxWidth; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v6, v7);
        v6 = result;
        v8.mMaxTabWidth = v6; // int
        goto L_0094;
        v6 = -1;
        v8.mMaxTabWidth = v6; // int
        v6 = v8.mContentHeight; // int
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v6, v3);
        v10 = result;
        if (v4 != null) goto L_00ae;
        v3 = v8.mAllowCollapse; // boolean
        if (v3 == null) goto L_00ae;
        goto L_00b0;
        v1 = 0;
        if (v1 == null) goto L_00e6;
        v3 = v8.mTabLayout; // androidx.appcompat.widget.LinearLayoutCompat
        androidx.appcompat.widget.LinearLayoutCompat.measure(v3, v2, v10);
        v2 = v8.mTabLayout; // androidx.appcompat.widget.LinearLayoutCompat
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getMeasuredWidth -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getMeasuredWidth(v2);
        v2 = result;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v9);
        v3 = result;
        if (v2 <= v3) goto L_00de;
        androidx.appcompat.widget.ScrollingTabContainerView.performCollapse(v8);
        goto L_00ec;
        // direct: androidx.appcompat.widget.ScrollingTabContainerView.performExpand -> boolean
        result = androidx.appcompat.widget.ScrollingTabContainerView.performExpand(v8);
        goto L_00ec;
        // direct: androidx.appcompat.widget.ScrollingTabContainerView.performExpand -> boolean
        result = androidx.appcompat.widget.ScrollingTabContainerView.performExpand(v8);
        // virtual: androidx.appcompat.widget.ScrollingTabContainerView.getMeasuredWidth -> int
        result = androidx.appcompat.widget.ScrollingTabContainerView.getMeasuredWidth(v8);
        v2 = result;
        android.widget.HorizontalScrollView.onMeasure(v8, v9, v10);
        // virtual: androidx.appcompat.widget.ScrollingTabContainerView.getMeasuredWidth -> int
        result = androidx.appcompat.widget.ScrollingTabContainerView.getMeasuredWidth(v8);
        v3 = result;
        if (v4 == null) goto L_0114;
        if (v2 == v3) goto L_0114;
        v6 = v8.mSelectedTabIndex; // int
        androidx.appcompat.widget.ScrollingTabContainerView.setTabSelected(v8, v6);
        return;
    }

    public void reorderOps(java.util.List p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public void swapMoveUpdate(java.util.List p0, int p1, androidx.recyclerview.widget.AdapterHelper$UpdateOp p2, int p3, androidx.recyclerview.widget.AdapterHelper$UpdateOp p4) {
        v1 = this;
        v0 = v1.mTabLayout; // androidx.appcompat.widget.LinearLayoutCompat
        androidx.appcompat.widget.LinearLayoutCompat.removeAllViews(v0);
        v0 = v1.mTabSpinner; // android.widget.Spinner
        if (v0 == null) goto L_0028;
        // virtual: android.widget.Spinner.getAdapter -> android.widget.SpinnerAdapter
        result = android.widget.Spinner.getAdapter(v0);
        v0 = result;
        v0 = (androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter) v0;
        androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter.notifyDataSetChanged(v0);
        v0 = v1.mAllowCollapse; // boolean
        if (v0 == null) goto L_0036;
        androidx.appcompat.widget.ScrollingTabContainerView.requestLayout(v1);
        return;
    }

    public int getDecoratedEnd(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mTabLayout; // androidx.appcompat.widget.LinearLayoutCompat
        androidx.appcompat.widget.LinearLayoutCompat.removeViewAt(v0, v2);
        v0 = v1.mTabSpinner; // android.widget.Spinner
        if (v0 == null) goto L_002c;
        // virtual: android.widget.Spinner.getAdapter -> android.widget.SpinnerAdapter
        result = android.widget.Spinner.getAdapter(v0);
        v0 = result;
        v0 = (androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter) v0;
        androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter.notifyDataSetChanged(v0);
        v0 = v1.mAllowCollapse; // boolean
        if (v0 == null) goto L_003a;
        androidx.appcompat.widget.ScrollingTabContainerView.requestLayout(v1);
        return;
    }

    public int getDecoratedStart(android.view.View p0) {
        v0 = this;
        v1 = p0;
        v0.mAllowCollapse = v1; // boolean
        return;
    }

    public int getEndAfterPadding() {
        v0 = this;
        v1 = v6;
        v0.mContentHeight = v1; // int
        androidx.appcompat.widget.ScrollingTabContainerView.requestLayout(v0);
        return;
    }

    public int getModeInOther() {
        v4 = this;
        v5 = v10;
        v4.mSelectedTabIndex = v5; // int
        v0 = v4.mTabLayout; // androidx.appcompat.widget.LinearLayoutCompat
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getChildCount -> int
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildCount(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_004a;
        v2 = v4.mTabLayout; // androidx.appcompat.widget.LinearLayoutCompat
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getChildAt -> android.view.View
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildAt(v2, v1);
        v2 = result;
        if (v1 != v5) goto L_0032;
        v3 = 1;
        goto L_0034;
        v3 = 0;
        android.view.View.setSelected(v2, v3);
        if (v3 == null) goto L_0044;
        androidx.appcompat.widget.ScrollingTabContainerView.animateToTab(v4, v5);
        v1 = v1 + 1;
        goto L_001a;
        v1 = v4.mTabSpinner; // android.widget.Spinner
        if (v1 == null) goto L_005c;
        if (v5 < 0) goto L_005c;
        android.widget.Spinner.setSelection(v1, v5);
        return;
    }

    public int getTransformedEndWithDecoration(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mTabLayout; // androidx.appcompat.widget.LinearLayoutCompat
        // virtual: androidx.appcompat.widget.LinearLayoutCompat.getChildAt -> android.view.View
        result = androidx.appcompat.widget.LinearLayoutCompat.getChildAt(v0, v2);
        v0 = result;
        v0 = (androidx.appcompat.widget.ScrollingTabContainerView$TabView) v0;
        androidx.appcompat.widget.ScrollingTabContainerView$TabView.update(v0);
        v0 = v1.mTabSpinner; // android.widget.Spinner
        if (v0 == null) goto L_0038;
        // virtual: android.widget.Spinner.getAdapter -> android.widget.SpinnerAdapter
        result = android.widget.Spinner.getAdapter(v0);
        v0 = result;
        v0 = (androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter) v0;
        androidx.appcompat.widget.ScrollingTabContainerView$TabAdapter.notifyDataSetChanged(v0);
        v0 = v1.mAllowCollapse; // boolean
        if (v0 == null) goto L_0046;
        androidx.appcompat.widget.ScrollingTabContainerView.requestLayout(v1);
        return;
    }

}
