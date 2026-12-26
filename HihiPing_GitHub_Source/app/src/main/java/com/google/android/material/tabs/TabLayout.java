package com.google.android.material.tabs;

// Decompiled from: Lcom/google/android/material/tabs/TabLayout;
public class TabLayout extends android.widget.HorizontalScrollView {

    // --- Static Fields ---
    private static final int ANIMATION_DURATION;
    static final int DEFAULT_GAP_TEXT_ICON;
    private static final int DEFAULT_HEIGHT;
    private static final int DEFAULT_HEIGHT_WITH_TEXT_ICON;
    static final int FIXED_WRAP_GUTTER_MIN;
    public static final int GRAVITY_CENTER;
    public static final int GRAVITY_FILL;
    public static final int INDICATOR_GRAVITY_BOTTOM;
    public static final int INDICATOR_GRAVITY_CENTER;
    public static final int INDICATOR_GRAVITY_STRETCH;
    public static final int INDICATOR_GRAVITY_TOP;
    private static final int INVALID_WIDTH;
    private static final int MIN_INDICATOR_WIDTH;
    public static final int MODE_FIXED;
    public static final int MODE_SCROLLABLE;
    private static final int TAB_MIN_WIDTH_MARGIN;
    private static final androidx.core.util.Pools$Pool tabPool;

    // --- Instance Fields ---
    private com.google.android.material.tabs.TabLayout$AdapterChangeListener adapterChangeListener;
    private int contentInsetStart;
    private com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener currentVpSelectedListener;
     boolean inlineLabel;
     int mode;
    private com.google.android.material.tabs.TabLayout$TabLayoutOnPageChangeListener pageChangeListener;
    private androidx.viewpager.widget.PagerAdapter pagerAdapter;
    private android.database.DataSetObserver pagerAdapterObserver;
    private final int requestedTabMaxWidth;
    private final int requestedTabMinWidth;
    private android.animation.ValueAnimator scrollAnimator;
    private final int scrollableTabMinWidth;
    private com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener selectedListener;
    private final java.util.ArrayList selectedListeners;
    private com.google.android.material.tabs.TabLayout$Tab selectedTab;
    private boolean setupViewPagerImplicitly;
    private final com.google.android.material.tabs.TabLayout$SlidingTabIndicator slidingTabIndicator;
    final int tabBackgroundResId;
     int tabGravity;
     android.content.res.ColorStateList tabIconTint;
     android.graphics.PorterDuff$Mode tabIconTintMode;
     int tabIndicatorAnimationDuration;
     boolean tabIndicatorFullWidth;
     int tabIndicatorGravity;
     int tabMaxWidth;
     int tabPaddingBottom;
     int tabPaddingEnd;
     int tabPaddingStart;
     int tabPaddingTop;
     android.content.res.ColorStateList tabRippleColorStateList;
     android.graphics.drawable.Drawable tabSelectedIndicator;
     int tabTextAppearance;
     android.content.res.ColorStateList tabTextColors;
     float tabTextMultiLineSize;
     float tabTextSize;
    private final android.graphics.RectF tabViewContentBounds;
    private final androidx.core.util.Pools$Pool tabViewPool;
    private final java.util.ArrayList tabs;
     boolean unboundedRipple;
     androidx.viewpager.widget.ViewPager viewPager;

    static {
        v0 = new androidx.core.util.Pools$SynchronizedPool();
        v1 = 16;
        v0 = /* new androidx.core.util.Pools$SynchronizedPool(v1); */ androidx.core.util.Pools$SynchronizedPool.<init>(v0, v1);
        com.google.android.material.tabs.TabLayout.tabPool = v0; // static androidx.core.util.Pools$Pool
        return;
    }

    public void TabLayout(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.tabs.TabLayout(v2, v0); */ com.google.android.material.tabs.TabLayout.<init>(v1, v2, v0);
        return;
    }

    public void TabLayout(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = com.google.android.material.R$attr.tabStyle; // static int
        v1 = /* new com.google.android.material.tabs.TabLayout(v2, v3, v0); */ com.google.android.material.tabs.TabLayout.<init>(v1, v2, v3, v0);
        return;
    }

    public void TabLayout(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v11 = this;
        v12 = p0;
        v13 = p1;
        v14 = p2;
        v11 = /* new android.widget.HorizontalScrollView(v12, v13, v14); */ android.widget.HorizontalScrollView.<init>(v11, v12, v13, v14);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v11.tabs = v0; // java.util.ArrayList
        v0 = new android.graphics.RectF();
        v0 = /* new android.graphics.RectF(); */ android.graphics.RectF.<init>(v0);
        v11.tabViewContentBounds = v0; // android.graphics.RectF
        v0 = 2147483647;
        v11.tabMaxWidth = v0; // int
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v11.selectedListeners = v0; // java.util.ArrayList
        v0 = new androidx.core.util.Pools$SimplePool();
        v1 = 12;
        v0 = /* new androidx.core.util.Pools$SimplePool(v1); */ androidx.core.util.Pools$SimplePool.<init>(v0, v1);
        v11.tabViewPool = v0; // androidx.core.util.Pools$Pool
        v0 = 0;
        com.google.android.material.tabs.TabLayout.setHorizontalScrollBarEnabled(v11, v0);
        v1 = new com.google.android.material.tabs.TabLayout$SlidingTabIndicator();
        v1 = /* new com.google.android.material.tabs.TabLayout$SlidingTabIndicator(v11, v12); */ com.google.android.material.tabs.TabLayout$SlidingTabIndicator.<init>(v1, v11, v12);
        v11.slidingTabIndicator = v1; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        v2 = new android.widget.FrameLayout$LayoutParams();
        v3 = -2;
        v4 = -1;
        v2 = /* new android.widget.FrameLayout$LayoutParams(v3, v4); */ android.widget.FrameLayout$LayoutParams.<init>(v2, v3, v4);
        android.widget.HorizontalScrollView.addView(v11, v1, v0, v2);
        v7 = com.google.android.material.R$styleable.TabLayout; // static int[]
        v9 = com.google.android.material.R$style.Widget_Design_TabLayout; // static int
        v2 = 1;
        v10 = new int[v2];
        v3 = com.google.android.material.R$styleable.TabLayout_tabTextAppearance; // static int
        v0[v10] = v3;
        v5 = v12;
        v6 = v13;
        v8 = v14;
        result = com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(v5, v6, v7, v8, v9, v10); // android.content.res.TypedArray
        v3 = result;
        v5 = com.google.android.material.R$styleable.TabLayout_tabIndicatorHeight; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v3, v5, v4);
        v5 = result;
        com.google.android.material.tabs.TabLayout$SlidingTabIndicator.setSelectedIndicatorHeight(v1, v5);
        v5 = com.google.android.material.R$styleable.TabLayout_tabIndicatorColor; // static int
        // virtual: android.content.res.TypedArray.getColor -> int
        result = android.content.res.TypedArray.getColor(v3, v5, v0);
        v5 = result;
        com.google.android.material.tabs.TabLayout$SlidingTabIndicator.setSelectedIndicatorColor(v1, v5);
        v1 = com.google.android.material.R$styleable.TabLayout_tabIndicator; // static int
        // static: com.google.android.material.resources.MaterialResources.getDrawable -> android.graphics.drawable.Drawable
        result = com.google.android.material.resources.MaterialResources.getDrawable(v12, v3, v1);
        v1 = result;
        com.google.android.material.tabs.TabLayout.setSelectedTabIndicator(v11, v1);
        v1 = com.google.android.material.R$styleable.TabLayout_tabIndicatorGravity; // static int
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v3, v1, v0);
        v1 = result;
        com.google.android.material.tabs.TabLayout.setSelectedTabIndicatorGravity(v11, v1);
        v1 = com.google.android.material.R$styleable.TabLayout_tabIndicatorFullWidth; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v3, v1, v2);
        v1 = result;
        com.google.android.material.tabs.TabLayout.setTabIndicatorFullWidth(v11, v1);
        v1 = com.google.android.material.R$styleable.TabLayout_tabPadding; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v3, v1, v0);
        v1 = result;
        v11.tabPaddingBottom = v1; // int
        v11.tabPaddingEnd = v1; // int
        v11.tabPaddingTop = v1; // int
        v11.tabPaddingStart = v1; // int
        v1 = com.google.android.material.R$styleable.TabLayout_tabPaddingStart; // static int
        v5 = v11.tabPaddingStart; // int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v3, v1, v5);
        v1 = result;
        v11.tabPaddingStart = v1; // int
        v1 = com.google.android.material.R$styleable.TabLayout_tabPaddingTop; // static int
        v5 = v11.tabPaddingTop; // int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v3, v1, v5);
        v1 = result;
        v11.tabPaddingTop = v1; // int
        v1 = com.google.android.material.R$styleable.TabLayout_tabPaddingEnd; // static int
        v5 = v11.tabPaddingEnd; // int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v3, v1, v5);
        v1 = result;
        v11.tabPaddingEnd = v1; // int
        v1 = com.google.android.material.R$styleable.TabLayout_tabPaddingBottom; // static int
        v5 = v11.tabPaddingBottom; // int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v3, v1, v5);
        v1 = result;
        v11.tabPaddingBottom = v1; // int
        v1 = com.google.android.material.R$styleable.TabLayout_tabTextAppearance; // static int
        v5 = com.google.android.material.R$style.TextAppearance_Design_Tab; // static int
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v3, v1, v5);
        v1 = result;
        v11.tabTextAppearance = v1; // int
        v5 = androidx.appcompat.R$styleable.TextAppearance; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v12, v1, v5);
        v1 = result;
        v5 = androidx.appcompat.R$styleable.TextAppearance_android_textSize; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v1, v5, v0);
        v5 = result;
        v5 = (float) v5;
        v11.tabTextSize = v5; // float
        v5 = androidx.appcompat.R$styleable.TextAppearance_android_textColor; // static int
        // static: com.google.android.material.resources.MaterialResources.getColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.resources.MaterialResources.getColorStateList(v12, v1, v5);
        v5 = result;
        v11.tabTextColors = v5; // android.content.res.ColorStateList
        android.content.res.TypedArray.recycle(v1);
        v5 = com.google.android.material.R$styleable.TabLayout_tabTextColor; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v3, v5);
        v5 = result;
        if (v5 == null) goto L_01da;
        v5 = com.google.android.material.R$styleable.TabLayout_tabTextColor; // static int
        // static: com.google.android.material.resources.MaterialResources.getColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.resources.MaterialResources.getColorStateList(v12, v3, v5);
        v5 = result;
        v11.tabTextColors = v5; // android.content.res.ColorStateList
        v5 = com.google.android.material.R$styleable.TabLayout_tabSelectedTextColor; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v3, v5);
        v5 = result;
        if (v5 == null) goto L_020e;
        v5 = com.google.android.material.R$styleable.TabLayout_tabSelectedTextColor; // static int
        // virtual: android.content.res.TypedArray.getColor -> int
        result = android.content.res.TypedArray.getColor(v3, v5, v0);
        v5 = result;
        v6 = v11.tabTextColors; // android.content.res.ColorStateList
        // virtual: android.content.res.ColorStateList.getDefaultColor -> int
        result = android.content.res.ColorStateList.getDefaultColor(v6);
        v6 = result;
        // static: com.google.android.material.tabs.TabLayout.createColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.tabs.TabLayout.createColorStateList(v6, v5);
        v6 = result;
        v11.tabTextColors = v6; // android.content.res.ColorStateList
        v5 = com.google.android.material.R$styleable.TabLayout_tabIconTint; // static int
        // static: com.google.android.material.resources.MaterialResources.getColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.resources.MaterialResources.getColorStateList(v12, v3, v5);
        v5 = result;
        v11.tabIconTint = v5; // android.content.res.ColorStateList
        v5 = com.google.android.material.R$styleable.TabLayout_tabIconTintMode; // static int
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v3, v5, v4);
        v5 = result;
        v6 = 0;
        // static: com.google.android.material.internal.ViewUtils.parseTintMode -> android.graphics.PorterDuff$Mode
        result = com.google.android.material.internal.ViewUtils.parseTintMode(v5, v6);
        v5 = result;
        v11.tabIconTintMode = v5; // android.graphics.PorterDuff$Mode
        v5 = com.google.android.material.R$styleable.TabLayout_tabRippleColor; // static int
        // static: com.google.android.material.resources.MaterialResources.getColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.resources.MaterialResources.getColorStateList(v12, v3, v5);
        v5 = result;
        v11.tabRippleColorStateList = v5; // android.content.res.ColorStateList
        v5 = com.google.android.material.R$styleable.TabLayout_tabIndicatorAnimationDuration; // static int
        v6 = 300;
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v3, v5, v6);
        v5 = result;
        v11.tabIndicatorAnimationDuration = v5; // int
        v5 = com.google.android.material.R$styleable.TabLayout_tabMinWidth; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v3, v5, v4);
        v5 = result;
        v11.requestedTabMinWidth = v5; // int
        v5 = com.google.android.material.R$styleable.TabLayout_tabMaxWidth; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v3, v5, v4);
        v4 = result;
        v11.requestedTabMaxWidth = v4; // int
        v4 = com.google.android.material.R$styleable.TabLayout_tabBackground; // static int
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v3, v4, v0);
        v4 = result;
        v11.tabBackgroundResId = v4; // int
        v4 = com.google.android.material.R$styleable.TabLayout_tabContentStart; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v3, v4, v0);
        v4 = result;
        v11.contentInsetStart = v4; // int
        v4 = com.google.android.material.R$styleable.TabLayout_tabMode; // static int
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v3, v4, v2);
        v2 = result;
        v11.mode = v2; // int
        v2 = com.google.android.material.R$styleable.TabLayout_tabGravity; // static int
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v3, v2, v0);
        v2 = result;
        v11.tabGravity = v2; // int
        v2 = com.google.android.material.R$styleable.TabLayout_tabInlineLabel; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v3, v2, v0);
        v2 = result;
        v11.inlineLabel = v2; // boolean
        v2 = com.google.android.material.R$styleable.TabLayout_tabUnboundedRipple; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v3, v2, v0);
        v0 = result;
        v11.unboundedRipple = v0; // boolean
        android.content.res.TypedArray.recycle(v3);
        // virtual: com.google.android.material.tabs.TabLayout.getResources -> android.content.res.Resources
        result = com.google.android.material.tabs.TabLayout.getResources(v11);
        v0 = result;
        v2 = com.google.android.material.R$dimen.design_tab_text_size_2line; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v0, v2);
        v2 = result;
        v2 = (float) v2;
        v11.tabTextMultiLineSize = v2; // float
        v2 = com.google.android.material.R$dimen.design_tab_scrollable_min_width; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v0, v2);
        v2 = result;
        v11.scrollableTabMinWidth = v2; // int
        com.google.android.material.tabs.TabLayout.applyModeAndGravity(v11);
        return;
        v0 = exception;
        android.content.res.TypedArray.recycle(v1);
        throw v0;
    }

    static android.graphics.RectF access$400(com.google.android.material.tabs.TabLayout p0) {
        v1 = p0;
        v0 = v1.tabViewContentBounds; // android.graphics.RectF
        return v0;
    }

    private void addTabFromItemView(com.google.android.material.tabs.TabItem p0) {
        v2 = this;
        v3 = p0;
        // virtual: com.google.android.material.tabs.TabLayout.newTab -> com.google.android.material.tabs.TabLayout$Tab
        result = com.google.android.material.tabs.TabLayout.newTab(v2);
        v0 = result;
        v1 = v3.text; // java.lang.CharSequence
        if (v1 == null) goto L_0022;
        v1 = v3.text; // java.lang.CharSequence
        // virtual: com.google.android.material.tabs.TabLayout$Tab.setText -> com.google.android.material.tabs.TabLayout$Tab
        result = com.google.android.material.tabs.TabLayout$Tab.setText(v0, v1);
        v1 = v3.icon; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_0034;
        v1 = v3.icon; // android.graphics.drawable.Drawable
        // virtual: com.google.android.material.tabs.TabLayout$Tab.setIcon -> com.google.android.material.tabs.TabLayout$Tab
        result = com.google.android.material.tabs.TabLayout$Tab.setIcon(v0, v1);
        v1 = v3.customLayout; // int
        if (v1 == null) goto L_0046;
        v1 = v3.customLayout; // int
        // virtual: com.google.android.material.tabs.TabLayout$Tab.setCustomView -> com.google.android.material.tabs.TabLayout$Tab
        result = com.google.android.material.tabs.TabLayout$Tab.setCustomView(v0, v1);
        // virtual: com.google.android.material.tabs.TabItem.getContentDescription -> java.lang.CharSequence
        result = com.google.android.material.tabs.TabItem.getContentDescription(v3);
        v1 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v1);
        v1 = result;
        if (v1 != null) goto L_0068;
        // virtual: com.google.android.material.tabs.TabItem.getContentDescription -> java.lang.CharSequence
        result = com.google.android.material.tabs.TabItem.getContentDescription(v3);
        v1 = result;
        // virtual: com.google.android.material.tabs.TabLayout$Tab.setContentDescription -> com.google.android.material.tabs.TabLayout$Tab
        result = com.google.android.material.tabs.TabLayout$Tab.setContentDescription(v0, v1);
        com.google.android.material.tabs.TabLayout.addTab(v2, v0);
        return;
    }

    private void addTabView(com.google.android.material.tabs.TabLayout$Tab p0) {
        v4 = this;
        v5 = p0;
        v0 = v5.view; // com.google.android.material.tabs.TabLayout$TabView
        v1 = v4.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        // virtual: com.google.android.material.tabs.TabLayout$Tab.getPosition -> int
        result = com.google.android.material.tabs.TabLayout$Tab.getPosition(v5);
        v2 = result;
        // direct: com.google.android.material.tabs.TabLayout.createLayoutParamsForTabs -> android.widget.LinearLayout$LayoutParams
        result = com.google.android.material.tabs.TabLayout.createLayoutParamsForTabs(v4);
        v3 = result;
        com.google.android.material.tabs.TabLayout$SlidingTabIndicator.addView(v1, v0, v2, v3);
        return;
    }

    private void addViewInternal(android.view.View p0) {
        v2 = this;
        v3 = p0;
        v0 = (v3 instanceof com.google.android.material.tabs.TabItem) ? 1 : 0;
        if (v0 == null) goto L_001e;
        v0 = v3;
        v0 = (com.google.android.material.tabs.TabItem) v0;
        com.google.android.material.tabs.TabLayout.addTabFromItemView(v2, v0);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Only TabItem instances can be added to TabLayout";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    private void animateToTab(int p0) {
        v6 = this;
        v7 = p0;
        v0 = -1;
        if (v7 != v0) goto L_0010;
        return;
        // virtual: com.google.android.material.tabs.TabLayout.getWindowToken -> android.os.IBinder
        result = com.google.android.material.tabs.TabLayout.getWindowToken(v6);
        v0 = result;
        v1 = 1;
        v2 = 0;
        if (v0 == null) goto L_008e;
        // static: androidx.core.view.ViewCompat.isLaidOut -> boolean
        result = androidx.core.view.ViewCompat.isLaidOut(v6);
        v0 = result;
        if (v0 == null) goto L_008e;
        v0 = v6.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        // virtual: com.google.android.material.tabs.TabLayout$SlidingTabIndicator.childrenNeedLayout -> boolean
        result = com.google.android.material.tabs.TabLayout$SlidingTabIndicator.childrenNeedLayout(v0);
        v0 = result;
        if (v0 == null) goto L_0040;
        goto L_008e;
        // virtual: com.google.android.material.tabs.TabLayout.getScrollX -> int
        result = com.google.android.material.tabs.TabLayout.getScrollX(v6);
        v0 = result;
        // direct: com.google.android.material.tabs.TabLayout.calculateScrollXForTab -> int
        result = com.google.android.material.tabs.TabLayout.calculateScrollXForTab(v6, v7, v2);
        v2 = result;
        if (v0 == v2) goto L_007e;
        com.google.android.material.tabs.TabLayout.ensureScrollAnimator(v6);
        v3 = v6.scrollAnimator; // android.animation.ValueAnimator
        v4 = 2;
        v4 = new int[v4];
        v5 = 0;
        v0[v4] = v0;
        v0[v4] = v2;
        android.animation.ValueAnimator.setIntValues(v3, v4);
        v1 = v6.scrollAnimator; // android.animation.ValueAnimator
        android.animation.ValueAnimator.start(v1);
        v1 = v6.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        v3 = v6.tabIndicatorAnimationDuration; // int
        com.google.android.material.tabs.TabLayout$SlidingTabIndicator.animateIndicatorToPosition(v1, v7, v3);
        return;
        com.google.android.material.tabs.TabLayout.setScrollPosition(v6, v7, v2, v1);
        return;
    }

    private void applyModeAndGravity() {
        v4 = this;
        v0 = 0;
        v1 = v4.mode; // int
        v2 = 0;
        if (v1 != null) goto L_0022;
        v1 = v4.contentInsetStart; // int
        v3 = v4.tabPaddingStart; // int
        v1 -= v3;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v1);
        v0 = result;
        v1 = v4.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        androidx.core.view.ViewCompat.setPaddingRelative(v1, v0, v2, v2, v2);
        v1 = v4.mode; // int
        v2 = 1;
        switch (v1) { /* packed/sparse-switch */ }
        goto L_005a;
        v1 = v4.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        com.google.android.material.tabs.TabLayout$SlidingTabIndicator.setGravity(v1, v2);
        goto L_005a;
        v1 = v4.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        v3 = 8388611;
        com.google.android.material.tabs.TabLayout$SlidingTabIndicator.setGravity(v1, v3);
        com.google.android.material.tabs.TabLayout.updateTabViews(v4, v2);
        return;
        v0 = v0;
        v0 = result;
        v0 = v0;
    }

    private int calculateScrollXForTab(int p0, float p1) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v0 = v7.mode; // int
        v1 = 0;
        if (v0 != null) goto L_00b4;
        v0 = v7.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        // virtual: com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildAt -> android.view.View
        result = com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildAt(v0, v8);
        v0 = result;
        v2 = v8 + 1;
        v3 = v7.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        // virtual: com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildCount -> int
        result = com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildCount(v3);
        v3 = result;
        if (v2 >= v3) goto L_004a;
        v2 = v7.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        v3 = v8 + 1;
        // virtual: com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildAt -> android.view.View
        result = com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildAt(v2, v3);
        v2 = result;
        goto L_004c;
        v2 = 0;
        if (v0 == null) goto L_005c;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v0);
        v3 = result;
        goto L_005e;
        v3 = 0;
        if (v2 == null) goto L_006a;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v2);
        v1 = result;
        // virtual: android.view.View.getLeft -> int
        result = android.view.View.getLeft(v0);
        v4 = result;
        v5 = v3 / 2;
        v4 += v5;
        // virtual: com.google.android.material.tabs.TabLayout.getWidth -> int
        result = com.google.android.material.tabs.TabLayout.getWidth(v7);
        v5 = result;
        v5 = v5 / 2;
        v4 -= v5;
        v5 = v3 + v1;
        v5 = (float) v5;
        v6 = 0.5f; // 0x3f000000
        v5 = v5 * v6;
        v5 = v5 * v9;
        v5 = (int) v5;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v7);
        v6 = result;
        if (v6 != null) goto L_00ae;
        v6 = v4 + v5;
        goto L_00b2;
        v6 = v4 - v5;
        return v6;
        return v1;
    }

    private void configureTab(com.google.android.material.tabs.TabLayout$Tab p0, int p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        com.google.android.material.tabs.TabLayout$Tab.setPosition(v4, v5);
        v0 = v3.tabs; // java.util.ArrayList
        java.util.ArrayList.add(v0, v5, v4);
        v0 = v3.tabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = v5 + 1;
        if (v1 >= v0) goto L_004e;
        v2 = v3.tabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (com.google.android.material.tabs.TabLayout$Tab) v0;
        com.google.android.material.tabs.TabLayout$Tab.setPosition(v2, v1);
        v1 = v1 + 1;
        goto L_002c;
        return;
    }

    private static android.content.res.ColorStateList createColorStateList(int p0, int p1) {
        v4 = p0;
        v5 = p1;
        v0 = 2;
        v1 = new int[v0];
        v0 = new int[v0];
        v2 = 0;
        v3 = com.google.android.material.tabs.TabLayout.SELECTED_STATE_SET; // static int[]
        v0[v1] = v3;
        v0[v0] = v5;
        v2 = v2 + 1;
        v3 = com.google.android.material.tabs.TabLayout.EMPTY_STATE_SET; // static int[]
        v0[v1] = v3;
        v0[v0] = v4;
        v2 = v2 + 1;
        v3 = new android.content.res.ColorStateList();
        v3 = /* new android.content.res.ColorStateList(v1, v0); */ android.content.res.ColorStateList.<init>(v3, v1, v0);
        return v3;
    }

    private android.widget.LinearLayout$LayoutParams createLayoutParamsForTabs() {
        v3 = this;
        v0 = new android.widget.LinearLayout$LayoutParams();
        v1 = -2;
        v2 = -1;
        v0 = /* new android.widget.LinearLayout$LayoutParams(v1, v2); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v1, v2);
        com.google.android.material.tabs.TabLayout.updateTabViewLayoutParams(v3, v0);
        return v0;
    }

    private com.google.android.material.tabs.TabLayout$TabView createTabView(com.google.android.material.tabs.TabLayout$Tab p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.tabViewPool; // androidx.core.util.Pools$Pool
        if (v0 == null) goto L_0020;
        // interface: androidx.core.util.Pools$Pool.acquire -> java.lang.Object
        result = androidx.core.util.Pools$Pool.acquire(v0);
        v0 = result;
        v0 = (com.google.android.material.tabs.TabLayout$TabView) v0;
        goto L_0022;
        v0 = 0;
        if (v0 != null) goto L_003a;
        v1 = new com.google.android.material.tabs.TabLayout$TabView();
        // virtual: com.google.android.material.tabs.TabLayout.getContext -> android.content.Context
        result = com.google.android.material.tabs.TabLayout.getContext(v3);
        v2 = result;
        v1 = /* new com.google.android.material.tabs.TabLayout$TabView(v3, v2); */ com.google.android.material.tabs.TabLayout$TabView.<init>(v1, v3, v2);
        v0 = v1;
        com.google.android.material.tabs.TabLayout$TabView.setTab(v0, v4);
        v1 = 1;
        com.google.android.material.tabs.TabLayout$TabView.setFocusable(v0, v1);
        // direct: com.google.android.material.tabs.TabLayout.getTabMinWidth -> int
        result = com.google.android.material.tabs.TabLayout.getTabMinWidth(v3);
        v1 = result;
        com.google.android.material.tabs.TabLayout$TabView.setMinimumWidth(v0, v1);
        // static: com.google.android.material.tabs.TabLayout$Tab.access$100 -> java.lang.CharSequence
        result = com.google.android.material.tabs.TabLayout$Tab.access$100(v4);
        v1 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v1);
        v1 = result;
        if (v1 == null) goto L_007c;
        // static: com.google.android.material.tabs.TabLayout$Tab.access$200 -> java.lang.CharSequence
        result = com.google.android.material.tabs.TabLayout$Tab.access$200(v4);
        v1 = result;
        com.google.android.material.tabs.TabLayout$TabView.setContentDescription(v0, v1);
        goto L_008a;
        // static: com.google.android.material.tabs.TabLayout$Tab.access$100 -> java.lang.CharSequence
        result = com.google.android.material.tabs.TabLayout$Tab.access$100(v4);
        v1 = result;
        com.google.android.material.tabs.TabLayout$TabView.setContentDescription(v0, v1);
        return v0;
    }

    private void dispatchTabReselected(com.google.android.material.tabs.TabLayout$Tab p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.selectedListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_003a;
        v1 = v2.selectedListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener) v0;
        com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener.onTabReselected(v1, v3);
        v0 = v0 + -1;
        goto L_0018;
        return;
    }

    private void dispatchTabSelected(com.google.android.material.tabs.TabLayout$Tab p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.selectedListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_003a;
        v1 = v2.selectedListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener) v0;
        com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener.onTabSelected(v1, v3);
        v0 = v0 + -1;
        goto L_0018;
        return;
    }

    private void dispatchTabUnselected(com.google.android.material.tabs.TabLayout$Tab p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.selectedListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_003a;
        v1 = v2.selectedListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v0);
        v1 = result;
        v1 = (com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener) v0;
        com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener.onTabUnselected(v1, v3);
        v0 = v0 + -1;
        goto L_0018;
        return;
    }

    private void ensureScrollAnimator() {
        v3 = this;
        v0 = v3.scrollAnimator; // android.animation.ValueAnimator
        if (v0 != null) goto L_0048;
        v0 = new android.animation.ValueAnimator();
        v0 = /* new android.animation.ValueAnimator(); */ android.animation.ValueAnimator.<init>(v0);
        v3.scrollAnimator = v0; // android.animation.ValueAnimator
        v1 = com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR; // static android.animation.TimeInterpolator
        android.animation.ValueAnimator.setInterpolator(v0, v1);
        v0 = v3.scrollAnimator; // android.animation.ValueAnimator
        v1 = v3.tabIndicatorAnimationDuration; // int
        v1 = (long) v1;
        // virtual: android.animation.ValueAnimator.setDuration -> android.animation.ValueAnimator
        result = android.animation.ValueAnimator.setDuration(v0, v1, v2);
        v0 = v3.scrollAnimator; // android.animation.ValueAnimator
        v1 = new com.google.android.material.tabs.TabLayout$1();
        v1 = /* new com.google.android.material.tabs.TabLayout$1(v3); */ com.google.android.material.tabs.TabLayout$1.<init>(v1, v3);
        android.animation.ValueAnimator.addUpdateListener(v0, v1);
        return;
    }

    private int getDefaultHeight() {
        v5 = this;
        v0 = 0;
        v1 = 0;
        v2 = v5.tabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        if (v1 >= v2) goto L_005a;
        v3 = v5.tabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v1);
        v3 = result;
        v3 = (com.google.android.material.tabs.TabLayout$Tab) v0;
        if (v3 == null) goto L_0052;
        // virtual: com.google.android.material.tabs.TabLayout$Tab.getIcon -> android.graphics.drawable.Drawable
        result = com.google.android.material.tabs.TabLayout$Tab.getIcon(v3);
        v4 = result;
        if (v4 == null) goto L_0052;
        // virtual: com.google.android.material.tabs.TabLayout$Tab.getText -> java.lang.CharSequence
        result = com.google.android.material.tabs.TabLayout$Tab.getText(v3);
        v4 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v4);
        v4 = result;
        if (v4 != null) goto L_0052;
        v0 = 1;
        goto L_005a;
        v1 = v1 + 1;
        goto L_0014;
        if (v0 == null) goto L_006e;
        v1 = v5.inlineLabel; // boolean
        if (v1 != null) goto L_006e;
        v1 = 72;
        goto L_0072;
        v1 = 48;
        return v1;
    }

    private int getTabMinWidth() {
        v2 = this;
        v0 = v2.requestedTabMinWidth; // int
        v1 = -1;
        if (v0 == v1) goto L_0010;
        return v0;
        v0 = v2.mode; // int
        if (v0 != null) goto L_0020;
        v0 = v2.scrollableTabMinWidth; // int
        goto L_0022;
        v0 = 0;
        return v0;
    }

    private int getTabScrollRange() {
        v2 = this;
        v0 = v2.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        // virtual: com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getWidth -> int
        result = com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getWidth(v0);
        v0 = result;
        // virtual: com.google.android.material.tabs.TabLayout.getWidth -> int
        result = com.google.android.material.tabs.TabLayout.getWidth(v2);
        v1 = result;
        v0 -= v1;
        // virtual: com.google.android.material.tabs.TabLayout.getPaddingLeft -> int
        result = com.google.android.material.tabs.TabLayout.getPaddingLeft(v2);
        v1 = result;
        v0 -= v1;
        // virtual: com.google.android.material.tabs.TabLayout.getPaddingRight -> int
        result = com.google.android.material.tabs.TabLayout.getPaddingRight(v2);
        v1 = result;
        v0 -= v1;
        v1 = 0;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v0);
        v0 = result;
        return v0;
    }

    private void removeTabViewAt(int p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        // virtual: com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildAt -> android.view.View
        result = com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildAt(v0, v3);
        v0 = result;
        v0 = (com.google.android.material.tabs.TabLayout$TabView) v0;
        v1 = v2.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        com.google.android.material.tabs.TabLayout$SlidingTabIndicator.removeViewAt(v1, v3);
        if (v0 == null) goto L_0036;
        com.google.android.material.tabs.TabLayout$TabView.reset(v0);
        v1 = v2.tabViewPool; // androidx.core.util.Pools$Pool
        // interface: androidx.core.util.Pools$Pool.release -> boolean
        result = androidx.core.util.Pools$Pool.release(v1, v0);
        com.google.android.material.tabs.TabLayout.requestLayout(v2);
        return;
    }

    private void setSelectedTabView(int p0) {
        v6 = this;
        v7 = p0;
        v0 = v6.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        // virtual: com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildCount -> int
        result = com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildCount(v0);
        v0 = result;
        if (v7 >= v0) goto L_0054;
        v1 = 0;
        if (v1 >= v0) goto L_0054;
        v2 = v6.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        // virtual: com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildAt -> android.view.View
        result = com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildAt(v2, v1);
        v2 = result;
        v3 = 0;
        v4 = 1;
        if (v1 != v7) goto L_0038;
        v5 = 1;
        goto L_003a;
        v5 = 0;
        android.view.View.setSelected(v2, v5);
        if (v1 != v7) goto L_0046;
        v3 = 1;
        android.view.View.setActivated(v2, v3);
        v1 = v1 + 1;
        goto L_001a;
        return;
    }

    private void setupWithViewPager(androidx.viewpager.widget.ViewPager p0, boolean p1, boolean p2) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v0 = v4.viewPager; // androidx.viewpager.widget.ViewPager
        if (v0 == null) goto L_0038;
        v1 = v4.pageChangeListener; // com.google.android.material.tabs.TabLayout$TabLayoutOnPageChangeListener
        if (v1 == null) goto L_0026;
        androidx.viewpager.widget.ViewPager.removeOnPageChangeListener(v0, v1);
        v0 = v4.adapterChangeListener; // com.google.android.material.tabs.TabLayout$AdapterChangeListener
        if (v0 == null) goto L_0038;
        v1 = v4.viewPager; // androidx.viewpager.widget.ViewPager
        androidx.viewpager.widget.ViewPager.removeOnAdapterChangeListener(v1, v0);
        v0 = v4.currentVpSelectedListener; // com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener
        v1 = 0;
        if (v0 == null) goto L_004c;
        com.google.android.material.tabs.TabLayout.removeOnTabSelectedListener(v4, v0);
        v4.currentVpSelectedListener = v1; // com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener
        if (v5 == null) goto L_00e4;
        v4.viewPager = v5; // androidx.viewpager.widget.ViewPager
        v0 = v4.pageChangeListener; // com.google.android.material.tabs.TabLayout$TabLayoutOnPageChangeListener
        if (v0 != null) goto L_006a;
        v0 = new com.google.android.material.tabs.TabLayout$TabLayoutOnPageChangeListener();
        v0 = /* new com.google.android.material.tabs.TabLayout$TabLayoutOnPageChangeListener(v4); */ com.google.android.material.tabs.TabLayout$TabLayoutOnPageChangeListener.<init>(v0, v4);
        v4.pageChangeListener = v0; // com.google.android.material.tabs.TabLayout$TabLayoutOnPageChangeListener
        v0 = v4.pageChangeListener; // com.google.android.material.tabs.TabLayout$TabLayoutOnPageChangeListener
        com.google.android.material.tabs.TabLayout$TabLayoutOnPageChangeListener.reset(v0);
        v0 = v4.pageChangeListener; // com.google.android.material.tabs.TabLayout$TabLayoutOnPageChangeListener
        androidx.viewpager.widget.ViewPager.addOnPageChangeListener(v5, v0);
        v0 = new com.google.android.material.tabs.TabLayout$ViewPagerOnTabSelectedListener();
        v0 = /* new com.google.android.material.tabs.TabLayout$ViewPagerOnTabSelectedListener(v5); */ com.google.android.material.tabs.TabLayout$ViewPagerOnTabSelectedListener.<init>(v0, v5);
        v4.currentVpSelectedListener = v0; // com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener
        com.google.android.material.tabs.TabLayout.addOnTabSelectedListener(v4, v0);
        // virtual: androidx.viewpager.widget.ViewPager.getAdapter -> androidx.viewpager.widget.PagerAdapter
        result = androidx.viewpager.widget.ViewPager.getAdapter(v5);
        v0 = result;
        if (v0 == null) goto L_00a4;
        com.google.android.material.tabs.TabLayout.setPagerAdapter(v4, v0, v6);
        v1 = v4.adapterChangeListener; // com.google.android.material.tabs.TabLayout$AdapterChangeListener
        if (v1 != null) goto L_00ba;
        v1 = new com.google.android.material.tabs.TabLayout$AdapterChangeListener();
        v1 = /* new com.google.android.material.tabs.TabLayout$AdapterChangeListener(v4); */ com.google.android.material.tabs.TabLayout$AdapterChangeListener.<init>(v1, v4);
        v4.adapterChangeListener = v1; // com.google.android.material.tabs.TabLayout$AdapterChangeListener
        v1 = v4.adapterChangeListener; // com.google.android.material.tabs.TabLayout$AdapterChangeListener
        com.google.android.material.tabs.TabLayout$AdapterChangeListener.setAutoRefresh(v1, v6);
        v1 = v4.adapterChangeListener; // com.google.android.material.tabs.TabLayout$AdapterChangeListener
        androidx.viewpager.widget.ViewPager.addOnAdapterChangeListener(v5, v1);
        // virtual: androidx.viewpager.widget.ViewPager.getCurrentItem -> int
        result = androidx.viewpager.widget.ViewPager.getCurrentItem(v5);
        v1 = result;
        v2 = 0;
        v3 = 1;
        com.google.android.material.tabs.TabLayout.setScrollPosition(v4, v1, v2, v3);
        goto L_00f0;
        v4.viewPager = v1; // androidx.viewpager.widget.ViewPager
        v0 = 0;
        com.google.android.material.tabs.TabLayout.setPagerAdapter(v4, v1, v0);
        v4.setupViewPagerImplicitly = v7; // boolean
        return;
    }

    private void updateAllTabs() {
        v3 = this;
        v0 = 0;
        v1 = v3.tabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        if (v0 >= v1) goto L_0034;
        v2 = v3.tabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v0);
        v2 = result;
        v2 = (com.google.android.material.tabs.TabLayout$Tab) v0;
        com.google.android.material.tabs.TabLayout$Tab.updateView(v2);
        v0 = v0 + 1;
        goto L_0012;
        return;
    }

    private void updateTabViewLayoutParams(android.widget.LinearLayout$LayoutParams p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mode; // int
        v1 = 1;
        if (v0 != v1) goto L_002c;
        v0 = v2.tabGravity; // int
        if (v0 != null) goto L_002c;
        v0 = 0;
        v3.width = v0; // int
        v0 = 1.0f; // 0x3f800000
        v3.weight = v0; // float
        goto L_0038;
        v0 = -2;
        v3.width = v0; // int
        v0 = 0;
        v3.weight = v0; // float
        return;
    }

    public void method_42512() {
        v1 = this;
        v2 = v7;
        v0 = v1.selectedListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v0, v2);
        v0 = result;
        if (v0 != null) goto L_0022;
        v0 = v1.selectedListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        return;
    }

    public void method_42513() {
        v1 = this;
        v2 = v7;
        v0 = v1.tabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        com.google.android.material.tabs.TabLayout.addTab(v1, v2, v0);
        return;
    }

    public void method_42514() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.tabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        com.google.android.material.tabs.TabLayout.addTab(v1, v2, v3, v0);
        return;
    }

    public void method_42515() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = v3.parent; // com.google.android.material.tabs.TabLayout
        if (v0 != v2) goto L_0030;
        com.google.android.material.tabs.TabLayout.configureTab(v2, v3, v4);
        com.google.android.material.tabs.TabLayout.addTabView(v2, v3);
        if (v5 == null) goto L_002e;
        com.google.android.material.tabs.TabLayout$Tab.select(v3);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Tab belongs to a different TabLayout.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_42516() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.tabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        com.google.android.material.tabs.TabLayout.addTab(v1, v2, v0, v3);
        return;
    }

    public void method_42519() {
        v0 = this;
        v1 = v6;
        com.google.android.material.tabs.TabLayout.addViewInternal(v0, v1);
        return;
    }

    public void method_42520() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        com.google.android.material.tabs.TabLayout.addViewInternal(v0, v1);
        return;
    }

    public void method_42521() {
        v0 = this;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        com.google.android.material.tabs.TabLayout.addViewInternal(v0, v1);
        return;
    }

    public void method_42522() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        com.google.android.material.tabs.TabLayout.addViewInternal(v0, v1);
        return;
    }

    public void method_42527() {
        v1 = this;
        v0 = v1.selectedListeners; // java.util.ArrayList
        java.util.ArrayList.clear(v0);
        return;
    }

    protected void method_42531() {
        v2 = this;
        v0 = com.google.android.material.tabs.TabLayout.tabPool; // static androidx.core.util.Pools$Pool
        // interface: androidx.core.util.Pools$Pool.acquire -> java.lang.Object
        result = androidx.core.util.Pools$Pool.acquire(v0);
        v0 = result;
        v0 = (com.google.android.material.tabs.TabLayout$Tab) v0;
        if (v0 != null) goto L_0024;
        v1 = new com.google.android.material.tabs.TabLayout$Tab();
        v1 = /* new com.google.android.material.tabs.TabLayout$Tab(); */ com.google.android.material.tabs.TabLayout$Tab.<init>(v1);
        v0 = v1;
        return v0;
    }

     void method_42536() {
        v2 = this;
        v3 = v8;
        // virtual: com.google.android.material.tabs.TabLayout.getResources -> android.content.res.Resources
        result = com.google.android.material.tabs.TabLayout.getResources(v2);
        v0 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v0 = result;
        v0 = v0.density; // float
        v1 = (float) v3;
        v0 = v0 * v1;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v0);
        v0 = result;
        return v0;
    }

    public void method_42539() {
        v0 = this;
        v1 = v6;
        // virtual: com.google.android.material.tabs.TabLayout.generateLayoutParams -> android.widget.FrameLayout$LayoutParams
        result = com.google.android.material.tabs.TabLayout.generateLayoutParams(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_42540() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.tabs.TabLayout.generateDefaultLayoutParams -> android.widget.FrameLayout$LayoutParams
        result = com.google.android.material.tabs.TabLayout.generateDefaultLayoutParams(v1);
        v0 = result;
        return v0;
    }

    public void method_42554() {
        v1 = this;
        v0 = v1.selectedTab; // com.google.android.material.tabs.TabLayout$Tab
        if (v0 == null) goto L_0018;
        // virtual: com.google.android.material.tabs.TabLayout$Tab.getPosition -> int
        result = com.google.android.material.tabs.TabLayout$Tab.getPosition(v0);
        v0 = result;
        goto L_001a;
        v0 = -1;
        return v0;
    }

    public void method_42555() {
        v1 = this;
        v2 = v7;
        if (v2 < 0) goto L_0030;
        // virtual: com.google.android.material.tabs.TabLayout.getTabCount -> int
        result = com.google.android.material.tabs.TabLayout.getTabCount(v1);
        v0 = result;
        if (v2 < v0) goto L_001c;
        goto L_0030;
        v0 = v1.tabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v2);
        v0 = result;
        v0 = (com.google.android.material.tabs.TabLayout$Tab) v0;
        goto L_0032;
        v0 = 0;
        return v0;
    }

    public void method_42556() {
        v1 = this;
        v0 = v1.tabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        return v0;
    }

    public void method_42557() {
        v1 = this;
        v0 = v1.tabGravity; // int
        return v0;
    }

    public void method_42558() {
        v1 = this;
        v0 = v1.tabIconTint; // android.content.res.ColorStateList
        return v0;
    }

    public void method_42559() {
        v1 = this;
        v0 = v1.tabIndicatorGravity; // int
        return v0;
    }

     void method_42560() {
        v1 = this;
        v0 = v1.tabMaxWidth; // int
        return v0;
    }

    public void method_42562() {
        v1 = this;
        v0 = v1.mode; // int
        return v0;
    }

    public void method_42563() {
        v1 = this;
        v0 = v1.tabRippleColorStateList; // android.content.res.ColorStateList
        return v0;
    }

    public void method_42565() {
        v1 = this;
        v0 = v1.tabSelectedIndicator; // android.graphics.drawable.Drawable
        return v0;
    }

    public void method_42566() {
        v1 = this;
        v0 = v1.tabTextColors; // android.content.res.ColorStateList
        return v0;
    }

    public void method_42569() {
        v1 = this;
        v0 = v1.unboundedRipple; // boolean
        return v0;
    }

    public void method_42571() {
        v1 = this;
        v0 = v1.inlineLabel; // boolean
        return v0;
    }

    public void method_42572() {
        v1 = this;
        v0 = v1.tabIndicatorFullWidth; // boolean
        return v0;
    }

    public void method_42573() {
        v2 = this;
        // virtual: com.google.android.material.tabs.TabLayout.createTabFromPool -> com.google.android.material.tabs.TabLayout$Tab
        result = com.google.android.material.tabs.TabLayout.createTabFromPool(v2);
        v0 = result;
        v0.parent = v2; // com.google.android.material.tabs.TabLayout
        // direct: com.google.android.material.tabs.TabLayout.createTabView -> com.google.android.material.tabs.TabLayout$TabView
        result = com.google.android.material.tabs.TabLayout.createTabView(v2, v0);
        v1 = result;
        v0.view = v1; // com.google.android.material.tabs.TabLayout$TabView
        return v0;
    }

    protected void method_42574() {
        v3 = this;
        android.widget.HorizontalScrollView.onAttachedToWindow(v3);
        v0 = v3.viewPager; // androidx.viewpager.widget.ViewPager
        if (v0 != null) goto L_0030;
        // virtual: com.google.android.material.tabs.TabLayout.getParent -> android.view.ViewParent
        result = com.google.android.material.tabs.TabLayout.getParent(v3);
        v0 = result;
        v1 = (v0 instanceof androidx.viewpager.widget.ViewPager) ? 1 : 0;
        if (v1 == null) goto L_0030;
        v1 = v0;
        v1 = (androidx.viewpager.widget.ViewPager) v0;
        v2 = 1;
        com.google.android.material.tabs.TabLayout.setupWithViewPager(v3, v1, v2, v2);
        return;
    }

    protected void method_42575() {
        v1 = this;
        android.widget.HorizontalScrollView.onDetachedFromWindow(v1);
        v0 = v1.setupViewPagerImplicitly; // boolean
        if (v0 == null) goto L_0020;
        v0 = 0;
        com.google.android.material.tabs.TabLayout.setupWithViewPager(v1, v0);
        v0 = 0;
        v1.setupViewPagerImplicitly = v0; // boolean
        return;
    }

    protected void method_42576() {
        v3 = this;
        v4 = v9;
        v0 = 0;
        v1 = v3.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        // virtual: com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildCount -> int
        result = com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildCount(v1);
        v1 = result;
        if (v0 >= v1) goto L_0042;
        v1 = v3.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        // virtual: com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildAt -> android.view.View
        result = com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildAt(v1, v0);
        v1 = result;
        v2 = (v1 instanceof com.google.android.material.tabs.TabLayout$TabView) ? 1 : 0;
        if (v2 == null) goto L_003a;
        v2 = v1;
        v2 = (com.google.android.material.tabs.TabLayout$TabView) v0;
        com.google.android.material.tabs.TabLayout$TabView.access$300(v2, v4);
        v0 = v0 + 1;
        goto L_000a;
        android.widget.HorizontalScrollView.onDraw(v3, v4);
        return;
    }

    protected void method_42577() {
        v9 = this;
        v10 = v16;
        v11 = v17;
        // direct: com.google.android.material.tabs.TabLayout.getDefaultHeight -> int
        result = com.google.android.material.tabs.TabLayout.getDefaultHeight(v9);
        v0 = result;
        // virtual: com.google.android.material.tabs.TabLayout.dpToPx -> int
        result = com.google.android.material.tabs.TabLayout.dpToPx(v9, v0);
        v0 = result;
        // virtual: com.google.android.material.tabs.TabLayout.getPaddingTop -> int
        result = com.google.android.material.tabs.TabLayout.getPaddingTop(v9);
        v1 = result;
        v0 += v1;
        // virtual: com.google.android.material.tabs.TabLayout.getPaddingBottom -> int
        result = com.google.android.material.tabs.TabLayout.getPaddingBottom(v9);
        v1 = result;
        v0 += v1;
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v11);
        v1 = result;
        v2 = 2.0f; // 0x40000000
        switch (v1) { /* packed/sparse-switch */ }
        goto L_006e;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v0, v2);
        v11 = result;
        goto L_006e;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v11);
        v1 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v0, v1);
        v1 = result;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v1, v2);
        v11 = result;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v10);
        v1 = result;
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v10);
        v3 = result;
        if (v3 == null) goto L_00a2;
        v3 = v9.requestedTabMaxWidth; // int
        if (v3 <= 0) goto L_008e;
        goto L_009e;
        v3 = 56;
        // virtual: com.google.android.material.tabs.TabLayout.dpToPx -> int
        result = com.google.android.material.tabs.TabLayout.dpToPx(v9, v3);
        v3 = result;
        v3 = v1 - v3;
        v9.tabMaxWidth = v3; // int
        android.widget.HorizontalScrollView.onMeasure(v9, v10, v11);
        // virtual: com.google.android.material.tabs.TabLayout.getChildCount -> int
        result = com.google.android.material.tabs.TabLayout.getChildCount(v9);
        v3 = result;
        v4 = 1;
        if (v3 != v4) goto L_0152;
        v3 = 0;
        // virtual: com.google.android.material.tabs.TabLayout.getChildAt -> android.view.View
        result = com.google.android.material.tabs.TabLayout.getChildAt(v9, v3);
        v5 = result;
        v6 = 0;
        v7 = v9.mode; // int
        switch (v7) { /* packed/sparse-switch */ }
        goto L_010e;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v5);
        v7 = result;
        // virtual: com.google.android.material.tabs.TabLayout.getMeasuredWidth -> int
        result = com.google.android.material.tabs.TabLayout.getMeasuredWidth(v9);
        v8 = result;
        if (v7 == v8) goto L_00e8;
        goto L_00ea;
        v4 = 0;
        v6 = v4;
        goto L_010e;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v5);
        v7 = result;
        // virtual: com.google.android.material.tabs.TabLayout.getMeasuredWidth -> int
        result = com.google.android.material.tabs.TabLayout.getMeasuredWidth(v9);
        v8 = result;
        if (v7 >= v8) goto L_0108;
        goto L_010a;
        v4 = 0;
        v6 = v4;
        if (v6 == null) goto L_0152;
        // virtual: com.google.android.material.tabs.TabLayout.getPaddingTop -> int
        result = com.google.android.material.tabs.TabLayout.getPaddingTop(v9);
        v3 = result;
        // virtual: com.google.android.material.tabs.TabLayout.getPaddingBottom -> int
        result = com.google.android.material.tabs.TabLayout.getPaddingBottom(v9);
        v4 = result;
        v3 += v4;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v5);
        v4 = result;
        v4 = v4.height; // int
        // static: com.google.android.material.tabs.TabLayout.getChildMeasureSpec -> int
        result = com.google.android.material.tabs.TabLayout.getChildMeasureSpec(v11, v3, v4);
        v3 = result;
        // virtual: com.google.android.material.tabs.TabLayout.getMeasuredWidth -> int
        result = com.google.android.material.tabs.TabLayout.getMeasuredWidth(v9);
        v4 = result;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v4, v2);
        v2 = result;
        android.view.View.measure(v5, v2, v3);
        return;
        v0 = v0;
        v0 = result;
        v0 = v0;
        v0 = v0;
        v0 = 0.0f; // 0x00000000
        v0 = v0;
    }

     void method_42578() {
        v4 = this;
        com.google.android.material.tabs.TabLayout.removeAllTabs(v4);
        v0 = v4.pagerAdapter; // androidx.viewpager.widget.PagerAdapter
        if (v0 == null) goto L_0086;
        // virtual: androidx.viewpager.widget.PagerAdapter.getCount -> int
        result = androidx.viewpager.widget.PagerAdapter.getCount(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_004c;
        // virtual: com.google.android.material.tabs.TabLayout.newTab -> com.google.android.material.tabs.TabLayout$Tab
        result = com.google.android.material.tabs.TabLayout.newTab(v4);
        v2 = result;
        v3 = v4.pagerAdapter; // androidx.viewpager.widget.PagerAdapter
        // virtual: androidx.viewpager.widget.PagerAdapter.getPageTitle -> java.lang.CharSequence
        result = androidx.viewpager.widget.PagerAdapter.getPageTitle(v3, v1);
        v3 = result;
        // virtual: com.google.android.material.tabs.TabLayout$Tab.setText -> com.google.android.material.tabs.TabLayout$Tab
        result = com.google.android.material.tabs.TabLayout$Tab.setText(v2, v3);
        v2 = result;
        v3 = 0;
        com.google.android.material.tabs.TabLayout.addTab(v4, v2, v3);
        v1 = v1 + 1;
        goto L_001c;
        v1 = v4.viewPager; // androidx.viewpager.widget.ViewPager
        if (v1 == null) goto L_0086;
        if (v0 <= 0) goto L_0086;
        // virtual: androidx.viewpager.widget.ViewPager.getCurrentItem -> int
        result = androidx.viewpager.widget.ViewPager.getCurrentItem(v1);
        v1 = result;
        // virtual: com.google.android.material.tabs.TabLayout.getSelectedTabPosition -> int
        result = com.google.android.material.tabs.TabLayout.getSelectedTabPosition(v4);
        v2 = result;
        if (v1 == v2) goto L_0086;
        // virtual: com.google.android.material.tabs.TabLayout.getTabCount -> int
        result = com.google.android.material.tabs.TabLayout.getTabCount(v4);
        v2 = result;
        if (v1 >= v2) goto L_0086;
        // virtual: com.google.android.material.tabs.TabLayout.getTabAt -> com.google.android.material.tabs.TabLayout$Tab
        result = com.google.android.material.tabs.TabLayout.getTabAt(v4, v1);
        v2 = result;
        com.google.android.material.tabs.TabLayout.selectTab(v4, v2);
        return;
    }

    protected void method_42579() {
        v1 = this;
        v2 = v7;
        v0 = com.google.android.material.tabs.TabLayout.tabPool; // static androidx.core.util.Pools$Pool
        // interface: androidx.core.util.Pools$Pool.release -> boolean
        result = androidx.core.util.Pools$Pool.release(v0, v2);
        v0 = result;
        return v0;
    }

    public void method_42580() {
        v2 = this;
        v0 = v2.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        // virtual: com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildCount -> int
        result = com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildCount(v0);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_0026;
        com.google.android.material.tabs.TabLayout.removeTabViewAt(v2, v0);
        v0 = v0 + -1;
        goto L_0014;
        v0 = v2.tabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.iterator -> java.util.Iterator
        result = java.util.ArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_0060;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (com.google.android.material.tabs.TabLayout$Tab) v0;
        java.util.Iterator.remove(v0);
        com.google.android.material.tabs.TabLayout$Tab.reset(v1);
        // virtual: com.google.android.material.tabs.TabLayout.releaseFromTabPool -> boolean
        result = com.google.android.material.tabs.TabLayout.releaseFromTabPool(v2, v1);
        goto L_0032;
        v0 = 0;
        v2.selectedTab = v0; // com.google.android.material.tabs.TabLayout$Tab
        return;
    }

    public void method_42581() {
        v1 = this;
        v2 = v7;
        v0 = v1.selectedListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v2);
        return;
    }

    public void method_42582() {
        v2 = this;
        v3 = v8;
        v0 = v3.parent; // com.google.android.material.tabs.TabLayout
        if (v0 != v2) goto L_0020;
        // virtual: com.google.android.material.tabs.TabLayout$Tab.getPosition -> int
        result = com.google.android.material.tabs.TabLayout$Tab.getPosition(v3);
        v0 = result;
        com.google.android.material.tabs.TabLayout.removeTabAt(v2, v0);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Tab does not belong to this TabLayout.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_42583() {
        v6 = this;
        v7 = v12;
        v0 = v6.selectedTab; // com.google.android.material.tabs.TabLayout$Tab
        v1 = 0;
        if (v0 == null) goto L_001e;
        // virtual: com.google.android.material.tabs.TabLayout$Tab.getPosition -> int
        result = com.google.android.material.tabs.TabLayout$Tab.getPosition(v0);
        v0 = result;
        goto L_0020;
        v0 = 0;
        com.google.android.material.tabs.TabLayout.removeTabViewAt(v6, v7);
        v2 = v6.tabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v2, v7);
        v2 = result;
        v2 = (com.google.android.material.tabs.TabLayout$Tab) v0;
        if (v2 == null) goto L_0046;
        com.google.android.material.tabs.TabLayout$Tab.reset(v2);
        // virtual: com.google.android.material.tabs.TabLayout.releaseFromTabPool -> boolean
        result = com.google.android.material.tabs.TabLayout.releaseFromTabPool(v6, v2);
        v3 = v6.tabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        v4 = v7;
        if (v4 >= v3) goto L_0076;
        v5 = v6.tabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v5, v4);
        v5 = result;
        v5 = (com.google.android.material.tabs.TabLayout$Tab) v0;
        com.google.android.material.tabs.TabLayout$Tab.setPosition(v5, v4);
        v4 = v4 + 1;
        goto L_0054;
        if (v0 != v7) goto L_00b2;
        v4 = v6.tabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v4);
        v4 = result;
        if (v4 == null) goto L_0090;
        v1 = 0;
        goto L_00ac;
        v4 = v6.tabs; // java.util.ArrayList
        v5 = v7 + -1;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v5);
        v1 = result;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v1);
        v1 = result;
        v1 = (com.google.android.material.tabs.TabLayout$Tab) v0;
        com.google.android.material.tabs.TabLayout.selectTab(v6, v1);
        return;
    }

     void method_42587() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        com.google.android.material.tabs.TabLayout.selectTab(v1, v2, v0);
        return;
    }

     void method_42588() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = v5.selectedTab; // com.google.android.material.tabs.TabLayout$Tab
        if (v0 != v6) goto L_0030;
        if (v0 == null) goto L_0092;
        com.google.android.material.tabs.TabLayout.dispatchTabReselected(v5, v6);
        // virtual: com.google.android.material.tabs.TabLayout$Tab.getPosition -> int
        result = com.google.android.material.tabs.TabLayout$Tab.getPosition(v6);
        v1 = result;
        com.google.android.material.tabs.TabLayout.animateToTab(v5, v1);
        goto L_0092;
        v1 = -1;
        if (v6 == null) goto L_0042;
        // virtual: com.google.android.material.tabs.TabLayout$Tab.getPosition -> int
        result = com.google.android.material.tabs.TabLayout$Tab.getPosition(v6);
        v2 = result;
        goto L_0044;
        v2 = -1;
        if (v7 == null) goto L_007a;
        if (v0 == null) goto L_0058;
        // virtual: com.google.android.material.tabs.TabLayout$Tab.getPosition -> int
        result = com.google.android.material.tabs.TabLayout$Tab.getPosition(v0);
        v3 = result;
        if (v3 != v1) goto L_006a;
        if (v2 == v1) goto L_006a;
        v3 = 0;
        v4 = 1;
        com.google.android.material.tabs.TabLayout.setScrollPosition(v5, v2, v3, v4);
        goto L_0070;
        com.google.android.material.tabs.TabLayout.animateToTab(v5, v2);
        if (v2 == v1) goto L_007a;
        com.google.android.material.tabs.TabLayout.setSelectedTabView(v5, v2);
        v5.selectedTab = v6; // com.google.android.material.tabs.TabLayout$Tab
        if (v0 == null) goto L_0088;
        com.google.android.material.tabs.TabLayout.dispatchTabUnselected(v5, v0);
        if (v6 == null) goto L_0092;
        com.google.android.material.tabs.TabLayout.dispatchTabSelected(v5, v6);
        return;
    }

    public void method_42590() {
        v3 = this;
        v4 = v9;
        v0 = v3.inlineLabel; // boolean
        if (v0 == v4) goto L_0054;
        v3.inlineLabel = v4; // boolean
        v0 = 0;
        v1 = v3.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        // virtual: com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildCount -> int
        result = com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildCount(v1);
        v1 = result;
        if (v0 >= v1) goto L_004e;
        v1 = v3.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        // virtual: com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildAt -> android.view.View
        result = com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildAt(v1, v0);
        v1 = result;
        v2 = (v1 instanceof com.google.android.material.tabs.TabLayout$TabView) ? 1 : 0;
        if (v2 == null) goto L_0046;
        v2 = v1;
        v2 = (com.google.android.material.tabs.TabLayout$TabView) v0;
        com.google.android.material.tabs.TabLayout$TabView.updateOrientation(v2);
        v0 = v0 + 1;
        goto L_0016;
        com.google.android.material.tabs.TabLayout.applyModeAndGravity(v3);
        return;
    }

    public void method_42591() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.tabs.TabLayout.getResources -> android.content.res.Resources
        result = com.google.android.material.tabs.TabLayout.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getBoolean -> boolean
        result = android.content.res.Resources.getBoolean(v0, v2);
        v0 = result;
        com.google.android.material.tabs.TabLayout.setInlineLabel(v1, v0);
        return;
    }

    public void method_42592() {
        v1 = this;
        v2 = v7;
        v0 = v1.selectedListener; // com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener
        if (v0 == null) goto L_0016;
        com.google.android.material.tabs.TabLayout.removeOnTabSelectedListener(v1, v0);
        v1.selectedListener = v2; // com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener
        if (v2 == null) goto L_0024;
        com.google.android.material.tabs.TabLayout.addOnTabSelectedListener(v1, v2);
        return;
    }

     void method_42593() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.pagerAdapter; // androidx.viewpager.widget.PagerAdapter
        if (v0 == null) goto L_0022;
        v1 = v2.pagerAdapterObserver; // android.database.DataSetObserver
        if (v1 == null) goto L_0022;
        androidx.viewpager.widget.PagerAdapter.unregisterDataSetObserver(v0, v1);
        v2.pagerAdapter = v3; // androidx.viewpager.widget.PagerAdapter
        if (v4 == null) goto L_004e;
        if (v3 == null) goto L_004e;
        v0 = v2.pagerAdapterObserver; // android.database.DataSetObserver
        if (v0 != null) goto L_0044;
        v0 = new com.google.android.material.tabs.TabLayout$PagerAdapterObserver();
        v0 = /* new com.google.android.material.tabs.TabLayout$PagerAdapterObserver(v2); */ com.google.android.material.tabs.TabLayout$PagerAdapterObserver.<init>(v0, v2);
        v2.pagerAdapterObserver = v0; // android.database.DataSetObserver
        v0 = v2.pagerAdapterObserver; // android.database.DataSetObserver
        androidx.viewpager.widget.PagerAdapter.registerDataSetObserver(v3, v0);
        com.google.android.material.tabs.TabLayout.populateFromPagerAdapter(v2);
        return;
    }

     void method_42594() {
        v1 = this;
        v2 = v7;
        com.google.android.material.tabs.TabLayout.ensureScrollAnimator(v1);
        v0 = v1.scrollAnimator; // android.animation.ValueAnimator
        android.animation.ValueAnimator.addListener(v0, v2);
        return;
    }

    public void method_42595() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = 1;
        com.google.android.material.tabs.TabLayout.setScrollPosition(v1, v2, v3, v4, v0);
        return;
    }

     void method_42596() {
        v3 = this;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        v7 = v15;
        v0 = (float) v4;
        v0 += v5;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v0);
        v0 = result;
        if (v0 < 0) goto L_0080;
        v1 = v3.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        // virtual: com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildCount -> int
        result = com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildCount(v1);
        v1 = result;
        if (v0 < v1) goto L_0038;
        goto L_0080;
        if (v7 == null) goto L_0046;
        v1 = v3.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        com.google.android.material.tabs.TabLayout$SlidingTabIndicator.setIndicatorPositionFromTabPosition(v1, v4, v5);
        v1 = v3.scrollAnimator; // android.animation.ValueAnimator
        if (v1 == null) goto L_0064;
        // virtual: android.animation.ValueAnimator.isRunning -> boolean
        result = android.animation.ValueAnimator.isRunning(v1);
        v1 = result;
        if (v1 == null) goto L_0064;
        v1 = v3.scrollAnimator; // android.animation.ValueAnimator
        android.animation.ValueAnimator.cancel(v1);
        // direct: com.google.android.material.tabs.TabLayout.calculateScrollXForTab -> int
        result = com.google.android.material.tabs.TabLayout.calculateScrollXForTab(v3, v4, v5);
        v1 = result;
        v2 = 0;
        com.google.android.material.tabs.TabLayout.scrollTo(v3, v1, v2);
        if (v6 == null) goto L_007e;
        com.google.android.material.tabs.TabLayout.setSelectedTabView(v3, v0);
        return;
        return;
    }

    public void method_42597() {
        v1 = this;
        v2 = v7;
        if (v2 == null) goto L_0028;
        // virtual: com.google.android.material.tabs.TabLayout.getContext -> android.content.Context
        result = com.google.android.material.tabs.TabLayout.getContext(v1);
        v0 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v0, v2);
        v0 = result;
        com.google.android.material.tabs.TabLayout.setSelectedTabIndicator(v1, v0);
        goto L_0030;
        v0 = 0;
        com.google.android.material.tabs.TabLayout.setSelectedTabIndicator(v1, v0);
        return;
    }

    public void method_42598() {
        v1 = this;
        v2 = v7;
        v0 = v1.tabSelectedIndicator; // android.graphics.drawable.Drawable
        if (v0 == v2) goto L_001e;
        v1.tabSelectedIndicator = v2; // android.graphics.drawable.Drawable
        v0 = v1.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v0);
        return;
    }

    public void method_42599() {
        v1 = this;
        v2 = v7;
        v0 = v1.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        com.google.android.material.tabs.TabLayout$SlidingTabIndicator.setSelectedIndicatorColor(v0, v2);
        return;
    }

    public void method_42600() {
        v1 = this;
        v2 = v7;
        v0 = v1.tabIndicatorGravity; // int
        if (v0 == v2) goto L_001e;
        v1.tabIndicatorGravity = v2; // int
        v0 = v1.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v0);
        return;
    }

    public void method_42601() {
        v1 = this;
        v2 = v7;
        v0 = v1.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        com.google.android.material.tabs.TabLayout$SlidingTabIndicator.setSelectedIndicatorHeight(v0, v2);
        return;
    }

    public void method_42603() {
        v1 = this;
        v2 = v7;
        v0 = v1.tabGravity; // int
        if (v0 == v2) goto L_001a;
        v1.tabGravity = v2; // int
        com.google.android.material.tabs.TabLayout.applyModeAndGravity(v1);
        return;
    }

    public void method_42604() {
        v1 = this;
        v2 = v7;
        v0 = v1.tabIconTint; // android.content.res.ColorStateList
        if (v0 == v2) goto L_001a;
        v1.tabIconTint = v2; // android.content.res.ColorStateList
        com.google.android.material.tabs.TabLayout.updateAllTabs(v1);
        return;
    }

    public void method_42605() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.tabs.TabLayout.getContext -> android.content.Context
        result = com.google.android.material.tabs.TabLayout.getContext(v1);
        v0 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.content.res.AppCompatResources.getColorStateList(v0, v2);
        v0 = result;
        com.google.android.material.tabs.TabLayout.setTabIconTint(v1, v0);
        return;
    }

    public void method_42606() {
        v1 = this;
        v2 = v7;
        v1.tabIndicatorFullWidth = v2; // boolean
        v0 = v1.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        androidx.core.view.ViewCompat.postInvalidateOnAnimation(v0);
        return;
    }

    public void method_42607() {
        v1 = this;
        v2 = v7;
        v0 = v1.mode; // int
        if (v2 == v0) goto L_001a;
        v1.mode = v2; // int
        com.google.android.material.tabs.TabLayout.applyModeAndGravity(v1);
        return;
    }

    public void method_42608() {
        v4 = this;
        v5 = v10;
        v0 = v4.tabRippleColorStateList; // android.content.res.ColorStateList
        if (v0 == v5) goto L_0056;
        v4.tabRippleColorStateList = v5; // android.content.res.ColorStateList
        v0 = 0;
        v1 = v4.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        // virtual: com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildCount -> int
        result = com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildCount(v1);
        v1 = result;
        if (v0 >= v1) goto L_0056;
        v1 = v4.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        // virtual: com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildAt -> android.view.View
        result = com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildAt(v1, v0);
        v1 = result;
        v2 = (v1 instanceof com.google.android.material.tabs.TabLayout$TabView) ? 1 : 0;
        if (v2 == null) goto L_004e;
        v2 = v1;
        v2 = (com.google.android.material.tabs.TabLayout$TabView) v0;
        // virtual: com.google.android.material.tabs.TabLayout.getContext -> android.content.Context
        result = com.google.android.material.tabs.TabLayout.getContext(v4);
        v3 = result;
        com.google.android.material.tabs.TabLayout$TabView.access$000(v2, v3);
        v0 = v0 + 1;
        goto L_0016;
        return;
    }

    public void method_42609() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.tabs.TabLayout.getContext -> android.content.Context
        result = com.google.android.material.tabs.TabLayout.getContext(v1);
        v0 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.content.res.AppCompatResources.getColorStateList(v0, v2);
        v0 = result;
        com.google.android.material.tabs.TabLayout.setTabRippleColor(v1, v0);
        return;
    }

    public void method_42610() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // static: com.google.android.material.tabs.TabLayout.createColorStateList -> android.content.res.ColorStateList
        result = com.google.android.material.tabs.TabLayout.createColorStateList(v2, v3);
        v0 = result;
        com.google.android.material.tabs.TabLayout.setTabTextColors(v1, v0);
        return;
    }

    public void method_42611() {
        v1 = this;
        v2 = v7;
        v0 = v1.tabTextColors; // android.content.res.ColorStateList
        if (v0 == v2) goto L_001a;
        v1.tabTextColors = v2; // android.content.res.ColorStateList
        com.google.android.material.tabs.TabLayout.updateAllTabs(v1);
        return;
    }

    public void method_42612() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        com.google.android.material.tabs.TabLayout.setPagerAdapter(v1, v2, v0);
        return;
    }

    public void method_42613() {
        v4 = this;
        v5 = v10;
        v0 = v4.unboundedRipple; // boolean
        if (v0 == v5) goto L_0056;
        v4.unboundedRipple = v5; // boolean
        v0 = 0;
        v1 = v4.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        // virtual: com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildCount -> int
        result = com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildCount(v1);
        v1 = result;
        if (v0 >= v1) goto L_0056;
        v1 = v4.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        // virtual: com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildAt -> android.view.View
        result = com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildAt(v1, v0);
        v1 = result;
        v2 = (v1 instanceof com.google.android.material.tabs.TabLayout$TabView) ? 1 : 0;
        if (v2 == null) goto L_004e;
        v2 = v1;
        v2 = (com.google.android.material.tabs.TabLayout$TabView) v0;
        // virtual: com.google.android.material.tabs.TabLayout.getContext -> android.content.Context
        result = com.google.android.material.tabs.TabLayout.getContext(v4);
        v3 = result;
        com.google.android.material.tabs.TabLayout$TabView.access$000(v2, v3);
        v0 = v0 + 1;
        goto L_0016;
        return;
    }

    public void method_42614() {
        v1 = this;
        v2 = v7;
        // virtual: com.google.android.material.tabs.TabLayout.getResources -> android.content.res.Resources
        result = com.google.android.material.tabs.TabLayout.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getBoolean -> boolean
        result = android.content.res.Resources.getBoolean(v0, v2);
        v0 = result;
        com.google.android.material.tabs.TabLayout.setUnboundedRipple(v1, v0);
        return;
    }

    public void method_42615() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        com.google.android.material.tabs.TabLayout.setupWithViewPager(v1, v2, v0);
        return;
    }

    public void method_42616() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        com.google.android.material.tabs.TabLayout.setupWithViewPager(v1, v2, v3, v0);
        return;
    }

    public void method_42618() {
        v1 = this;
        // direct: com.google.android.material.tabs.TabLayout.getTabScrollRange -> int
        result = com.google.android.material.tabs.TabLayout.getTabScrollRange(v1);
        v0 = result;
        if (v0 <= 0) goto L_0016;
        v0 = 1;
        goto L_0018;
        v0 = 0;
        return v0;
    }

     void method_42621() {
        v3 = this;
        v4 = v9;
        v0 = 0;
        v1 = v3.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        // virtual: com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildCount -> int
        result = com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildCount(v1);
        v1 = result;
        if (v0 >= v1) goto L_0058;
        v1 = v3.slidingTabIndicator; // com.google.android.material.tabs.TabLayout$SlidingTabIndicator
        // virtual: com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildAt -> android.view.View
        result = com.google.android.material.tabs.TabLayout$SlidingTabIndicator.getChildAt(v1, v0);
        v1 = result;
        // direct: com.google.android.material.tabs.TabLayout.getTabMinWidth -> int
        result = com.google.android.material.tabs.TabLayout.getTabMinWidth(v3);
        v2 = result;
        android.view.View.setMinimumWidth(v1, v2);
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v1);
        v2 = result;
        v2 = (android.widget.LinearLayout$LayoutParams) v0;
        com.google.android.material.tabs.TabLayout.updateTabViewLayoutParams(v3, v2);
        if (v4 == null) goto L_0050;
        android.view.View.requestLayout(v1);
        v0 = v0 + 1;
        goto L_000a;
        return;
    }

}
