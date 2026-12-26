package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/ToolbarWidgetWrapper;
public class ToolbarWidgetWrapper implements androidx.appcompat.widget.DecorToolbar {

    // --- Static Fields ---
    private static final int AFFECTS_LOGO_MASK;
    private static final long DEFAULT_FADE_DURATION_MS;
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private androidx.appcompat.widget.ActionMenuPresenter mActionMenuPresenter;
    private android.view.View mCustomView;
    private int mDefaultNavigationContentDescription;
    private android.graphics.drawable.Drawable mDefaultNavigationIcon;
    private int mDisplayOpts;
    private java.lang.CharSequence mHomeDescription;
    private android.graphics.drawable.Drawable mIcon;
    private android.graphics.drawable.Drawable mLogo;
     boolean mMenuPrepared;
    private android.graphics.drawable.Drawable mNavIcon;
    private int mNavigationMode;
    private android.widget.Spinner mSpinner;
    private java.lang.CharSequence mSubtitle;
    private android.view.View mTabView;
     java.lang.CharSequence mTitle;
    private boolean mTitleSet;
     androidx.appcompat.widget.Toolbar mToolbar;
     android.view.Window$Callback mWindowCallback;

    static {
        v0 = "ToolbarWidgetWrapper";
        androidx.appcompat.widget.ToolbarWidgetWrapper.TAG = v0; // static java.lang.String
        return;
    }

    public void ToolbarWidgetWrapper(androidx.appcompat.widget.Toolbar p0, boolean p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = androidx.appcompat.R$string.abc_action_bar_up_description; // static int
        v1 = androidx.appcompat.R$drawable.abc_ic_ab_back_material; // static int
        v2 = /* new androidx.appcompat.widget.ToolbarWidgetWrapper(v3, v4, v0, v1); */ androidx.appcompat.widget.ToolbarWidgetWrapper.<init>(v2, v3, v4, v0, v1);
        return;
    }

    public void ToolbarWidgetWrapper(androidx.appcompat.widget.Toolbar p0, boolean p1, int p2, int p3) {
        v16 = this;
        v17 = p0;
        v18 = p1;
        v19 = p2;
        v20 = p3;
        v0 = v16;
        java.lang.Object.<init>(v16);
        v1 = 0;
        v0.mNavigationMode = v1; // int
        v0.mDefaultNavigationContentDescription = v1; // int
        v2 = v17;
        v0.mToolbar = v2; // androidx.appcompat.widget.Toolbar
        result = androidx.appcompat.widget.Toolbar.getTitle(v17); // java.lang.CharSequence
        v3 = result;
        v0.mTitle = v3; // java.lang.CharSequence
        result = androidx.appcompat.widget.Toolbar.getSubtitle(v17); // java.lang.CharSequence
        v3 = result;
        v0.mSubtitle = v3; // java.lang.CharSequence
        v3 = v0.mTitle; // java.lang.CharSequence
        if (v3 == null) goto L_0054;
        v3 = 1;
        goto L_0056;
        v3 = 0;
        v0.mTitleSet = v3; // boolean
        result = androidx.appcompat.widget.Toolbar.getNavigationIcon(v17); // android.graphics.drawable.Drawable
        v3 = result;
        v0.mNavIcon = v3; // android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.Toolbar.getContext(v17); // android.content.Context
        v3 = result;
        v4 = 0;
        v5 = androidx.appcompat.R$styleable.ActionBar; // static int[]
        v6 = androidx.appcompat.R$attr.actionBarStyle; // static int
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v3, v4, v5, v6, v1);
        v3 = result;
        v4 = androidx.appcompat.R$styleable.ActionBar_homeAsUpIndicator; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v3, v4);
        v4 = result;
        v0.mDefaultNavigationIcon = v4; // android.graphics.drawable.Drawable
        if (v18 == null) goto L_022e;
        v4 = androidx.appcompat.R$styleable.ActionBar_title; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getText -> java.lang.CharSequence
        result = androidx.appcompat.widget.TintTypedArray.getText(v3, v4);
        v4 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v4);
        v5 = result;
        if (v5 != null) goto L_00b2;
        androidx.appcompat.widget.ToolbarWidgetWrapper.setTitle(v0, v4);
        v5 = androidx.appcompat.R$styleable.ActionBar_subtitle; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getText -> java.lang.CharSequence
        result = androidx.appcompat.widget.TintTypedArray.getText(v3, v5);
        v5 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v5);
        v6 = result;
        if (v6 != null) goto L_00d0;
        androidx.appcompat.widget.ToolbarWidgetWrapper.setSubtitle(v0, v5);
        v6 = androidx.appcompat.R$styleable.ActionBar_logo; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v3, v6);
        v6 = result;
        if (v6 == null) goto L_00e6;
        androidx.appcompat.widget.ToolbarWidgetWrapper.setLogo(v0, v6);
        v7 = androidx.appcompat.R$styleable.ActionBar_icon; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v3, v7);
        v7 = result;
        if (v7 == null) goto L_00fc;
        androidx.appcompat.widget.ToolbarWidgetWrapper.setIcon(v0, v7);
        v8 = v0.mNavIcon; // android.graphics.drawable.Drawable
        if (v8 != null) goto L_0112;
        v8 = v0.mDefaultNavigationIcon; // android.graphics.drawable.Drawable
        if (v8 == null) goto L_0112;
        androidx.appcompat.widget.ToolbarWidgetWrapper.setNavigationIcon(v0, v8);
        v8 = androidx.appcompat.R$styleable.ActionBar_displayOptions; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getInt -> int
        result = androidx.appcompat.widget.TintTypedArray.getInt(v3, v8, v1);
        v8 = result;
        androidx.appcompat.widget.ToolbarWidgetWrapper.setDisplayOptions(v0, v8);
        v8 = androidx.appcompat.R$styleable.ActionBar_customNavigationLayout; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v3, v8, v1);
        v8 = result;
        if (v8 == null) goto L_0168;
        v9 = v0.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.Toolbar.getContext(v9);
        v9 = result;
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v9);
        v9 = result;
        v10 = v0.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v9, v8, v10, v1);
        v9 = result;
        androidx.appcompat.widget.ToolbarWidgetWrapper.setCustomView(v0, v9);
        v9 = v0.mDisplayOpts; // int
        v9 = v9 | 16;
        androidx.appcompat.widget.ToolbarWidgetWrapper.setDisplayOptions(v0, v9);
        v9 = androidx.appcompat.R$styleable.ActionBar_height; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getLayoutDimension -> int
        result = androidx.appcompat.widget.TintTypedArray.getLayoutDimension(v3, v9, v1);
        v9 = result;
        if (v9 <= 0) goto L_0192;
        v10 = v0.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = androidx.appcompat.widget.Toolbar.getLayoutParams(v10);
        v10 = result;
        v10.height = v9; // int
        v11 = v0.mToolbar; // androidx.appcompat.widget.Toolbar
        androidx.appcompat.widget.Toolbar.setLayoutParams(v11, v10);
        v10 = androidx.appcompat.R$styleable.ActionBar_contentInsetStart; // static int
        v11 = -1;
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset(v3, v10, v11);
        v10 = result;
        v12 = androidx.appcompat.R$styleable.ActionBar_contentInsetEnd; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset(v3, v12, v11);
        v11 = result;
        if (v10 >= 0) goto L_01b4;
        if (v11 < 0) goto L_01ce;
        v12 = v0.mToolbar; // androidx.appcompat.widget.Toolbar
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v10, v1);
        v13 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v11, v1);
        v14 = result;
        androidx.appcompat.widget.Toolbar.setContentInsetsRelative(v12, v13, v14);
        v12 = androidx.appcompat.R$styleable.ActionBar_titleTextStyle; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v3, v12, v1);
        v12 = result;
        if (v12 == null) goto L_01f0;
        v13 = v0.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.Toolbar.getContext(v13);
        v14 = result;
        androidx.appcompat.widget.Toolbar.setTitleTextAppearance(v13, v14, v12);
        v13 = androidx.appcompat.R$styleable.ActionBar_subtitleTextStyle; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v3, v13, v1);
        v13 = result;
        if (v13 == null) goto L_0212;
        v14 = v0.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.Toolbar.getContext(v14);
        v15 = result;
        androidx.appcompat.widget.Toolbar.setSubtitleTextAppearance(v14, v15, v13);
        v14 = androidx.appcompat.R$styleable.ActionBar_popupTheme; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v3, v14, v1);
        v1 = result;
        if (v1 == null) goto L_022c;
        v14 = v0.mToolbar; // androidx.appcompat.widget.Toolbar
        androidx.appcompat.widget.Toolbar.setPopupTheme(v14, v1);
        goto L_023a;
        result = androidx.appcompat.widget.ToolbarWidgetWrapper.detectDisplayOptions(v16); // int
        v1 = result;
        v0.mDisplayOpts = v1; // int
        androidx.appcompat.widget.TintTypedArray.recycle(v3);
        v1 = v19;
        androidx.appcompat.widget.ToolbarWidgetWrapper.setDefaultNavigationContentDescription(v0, v1);
        v4 = v0.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.getNavigationContentDescription -> java.lang.CharSequence
        result = androidx.appcompat.widget.Toolbar.getNavigationContentDescription(v4);
        v4 = result;
        v0.mHomeDescription = v4; // java.lang.CharSequence
        v4 = v0.mToolbar; // androidx.appcompat.widget.Toolbar
        v5 = new androidx.appcompat.widget.ToolbarWidgetWrapper$1();
        v5 = /* new androidx.appcompat.widget.ToolbarWidgetWrapper$1(v0); */ androidx.appcompat.widget.ToolbarWidgetWrapper$1.<init>(v5, v0);
        androidx.appcompat.widget.Toolbar.setNavigationOnClickListener(v4, v5);
        return;
    }

    private int detectDisplayOptions() {
        v2 = this;
        v0 = 11;
        v1 = v2.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.getNavigationIcon -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.Toolbar.getNavigationIcon(v1);
        v1 = result;
        if (v1 == null) goto L_002c;
        v0 = v0 | 4;
        v1 = v2.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.getNavigationIcon -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.Toolbar.getNavigationIcon(v1);
        v1 = result;
        v2.mDefaultNavigationIcon = v1; // android.graphics.drawable.Drawable
        return v0;
    }

    private void ensureSpinner() {
        v4 = this;
        v0 = v4.mSpinner; // android.widget.Spinner
        if (v0 != null) goto L_0044;
        v0 = new androidx.appcompat.widget.AppCompatSpinner();
        // virtual: androidx.appcompat.widget.ToolbarWidgetWrapper.getContext -> android.content.Context
        result = androidx.appcompat.widget.ToolbarWidgetWrapper.getContext(v4);
        v1 = result;
        v2 = 0;
        v3 = androidx.appcompat.R$attr.actionDropDownStyle; // static int
        v0 = /* new androidx.appcompat.widget.AppCompatSpinner(v1, v2, v3); */ androidx.appcompat.widget.AppCompatSpinner.<init>(v0, v1, v2, v3);
        v4.mSpinner = v0; // android.widget.Spinner
        v0 = new androidx.appcompat.widget.Toolbar$LayoutParams();
        v1 = 8388627;
        v2 = -2;
        v0 = /* new androidx.appcompat.widget.Toolbar$LayoutParams(v2, v2, v1); */ androidx.appcompat.widget.Toolbar$LayoutParams.<init>(v0, v2, v2, v1);
        v1 = v4.mSpinner; // android.widget.Spinner
        android.widget.Spinner.setLayoutParams(v1, v0);
        return;
    }

    private void setTitleInt(java.lang.CharSequence p0) {
        v1 = this;
        v2 = p0;
        v1.mTitle = v2; // java.lang.CharSequence
        v0 = v1.mDisplayOpts; // int
        v0 = v0 & 8;
        if (v0 == null) goto L_0022;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        androidx.appcompat.widget.Toolbar.setTitle(v0, v2);
        return;
    }

    private void updateHomeAccessibility() {
        v2 = this;
        v0 = v2.mDisplayOpts; // int
        v0 = v0 & 4;
        if (v0 == null) goto L_003e;
        v0 = v2.mHomeDescription; // java.lang.CharSequence
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_0030;
        v0 = v2.mToolbar; // androidx.appcompat.widget.Toolbar
        v1 = v2.mDefaultNavigationContentDescription; // int
        androidx.appcompat.widget.Toolbar.setNavigationContentDescription(v0, v1);
        goto L_003e;
        v0 = v2.mToolbar; // androidx.appcompat.widget.Toolbar
        v1 = v2.mHomeDescription; // java.lang.CharSequence
        androidx.appcompat.widget.Toolbar.setNavigationContentDescription(v0, v1);
        return;
    }

    private void updateNavigationIcon() {
        v2 = this;
        v0 = v2.mDisplayOpts; // int
        v0 = v0 & 4;
        if (v0 == null) goto L_002a;
        v0 = v2.mToolbar; // androidx.appcompat.widget.Toolbar
        v1 = v2.mNavIcon; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_001e;
        goto L_0022;
        v1 = v2.mDefaultNavigationIcon; // android.graphics.drawable.Drawable
        androidx.appcompat.widget.Toolbar.setNavigationIcon(v0, v1);
        goto L_0036;
        v0 = v2.mToolbar; // androidx.appcompat.widget.Toolbar
        v1 = 0;
        androidx.appcompat.widget.Toolbar.setNavigationIcon(v0, v1);
        return;
    }

    private void updateToolbarLogo() {
        v3 = this;
        v0 = 0;
        v1 = v3.mDisplayOpts; // int
        v2 = v1 & 2;
        if (v2 == null) goto L_0030;
        v1 = v1 & 1;
        if (v1 == null) goto L_002c;
        v1 = v3.mLogo; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_0024;
        goto L_0028;
        v1 = v3.mIcon; // android.graphics.drawable.Drawable
        v0 = v1;
        goto L_0030;
        v0 = v3.mIcon; // android.graphics.drawable.Drawable
        v1 = v3.mToolbar; // androidx.appcompat.widget.Toolbar
        androidx.appcompat.widget.Toolbar.setLogo(v1, v0);
        return;
    }

    public void ToolbarWidgetWrapper() {
        v2 = this;
        v3 = v8;
        v0 = 200L;
        // virtual: androidx.appcompat.widget.ToolbarWidgetWrapper.setupAnimatorToVisibility -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.appcompat.widget.ToolbarWidgetWrapper.setupAnimatorToVisibility(v2, v3, v0, v1);
        v0 = result;
        if (v0 == null) goto L_001e;
        androidx.core.view.ViewPropertyAnimatorCompat.start(v0);
        return;
    }

    public void ToolbarWidgetWrapper() {
        v1 = this;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.canShowOverflowMenu -> boolean
        result = androidx.appcompat.widget.Toolbar.canShowOverflowMenu(v0);
        v0 = result;
        return v0;
    }

    public void ToolbarWidgetWrapper() {
        v1 = this;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        androidx.appcompat.widget.Toolbar.collapseActionView(v0);
        return;
    }

    public void ToolbarWidgetWrapper() {
        v1 = this;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        androidx.appcompat.widget.Toolbar.dismissPopupMenus(v0);
        return;
    }

    public void ToolbarWidgetWrapper() {
        v1 = this;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.Toolbar.getContext(v0);
        v0 = result;
        return v0;
    }

    static {
        v1 = v5;
        v0 = v1.mCustomView; // android.view.View
        return v0;
    }

    public void ToolbarWidgetWrapper() {
        v1 = this;
        v0 = v1.mDisplayOpts; // int
        return v0;
    }

    public void ToolbarWidgetWrapper() {
        v1 = this;
        v0 = v1.mSpinner; // android.widget.Spinner
        if (v0 == null) goto L_0016;
        // virtual: android.widget.Spinner.getCount -> int
        result = android.widget.Spinner.getCount(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    public void ToolbarWidgetWrapper(androidx.slidingpanelayout.widget.SlidingPaneLayout p0) {
        v1 = this;
        v0 = v1.mSpinner; // android.widget.Spinner
        if (v0 == null) goto L_0016;
        // virtual: android.widget.Spinner.getSelectedItemPosition -> int
        result = android.widget.Spinner.getSelectedItemPosition(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    public void copyNodeInfoNoChildren(androidx.core.view.accessibility.AccessibilityNodeInfoCompat p0, androidx.core.view.accessibility.AccessibilityNodeInfoCompat p1) {
        v1 = this;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.getHeight -> int
        result = androidx.appcompat.widget.Toolbar.getHeight(v0);
        v0 = result;
        return v0;
    }

    public boolean filter(android.view.View p0) {
        v1 = this;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.getMenu -> android.view.Menu
        result = androidx.appcompat.widget.Toolbar.getMenu(v0);
        v0 = result;
        return v0;
    }

    public void onInitializeAccessibilityEvent(android.view.View p0, android.view.accessibility.AccessibilityEvent p1) {
        v1 = this;
        v0 = v1.mNavigationMode; // int
        return v0;
    }

    public void onInitializeAccessibilityNodeInfo(android.view.View p0, androidx.core.view.accessibility.AccessibilityNodeInfoCompat p1) {
        v1 = this;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.getSubtitle -> java.lang.CharSequence
        result = androidx.appcompat.widget.Toolbar.getSubtitle(v0);
        v0 = result;
        return v0;
    }

    public boolean onRequestSendAccessibilityEvent(android.view.ViewGroup p0, android.view.View p1, android.view.accessibility.AccessibilityEvent p2) {
        v1 = this;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.getTitle -> java.lang.CharSequence
        result = androidx.appcompat.widget.Toolbar.getTitle(v0);
        v0 = result;
        return v0;
    }

    public void ToolbarWidgetWrapper(androidx.slidingpanelayout.widget.SlidingPaneLayout p0, android.view.View p1) {
        v1 = this;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        return v0;
    }

    public void run() {
        v1 = this;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.getVisibility -> int
        result = androidx.appcompat.widget.Toolbar.getVisibility(v0);
        v0 = result;
        return v0;
    }

    public void ToolbarWidgetWrapper(androidx.slidingpanelayout.widget.SlidingPaneLayout p0) {
        v1 = this;
        v0 = v1.mTabView; // android.view.View
        if (v0 == null) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

    public int clampViewPositionHorizontal(android.view.View p0, int p1, int p2) {
        v1 = this;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.hasExpandedActionView -> boolean
        result = androidx.appcompat.widget.Toolbar.hasExpandedActionView(v0);
        v0 = result;
        return v0;
    }

    public int clampViewPositionVertical(android.view.View p0, int p1, int p2) {
        v1 = this;
        v0 = v1.mIcon; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

    public int getViewHorizontalDragRange(android.view.View p0) {
        v1 = this;
        v0 = v1.mLogo; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

    public void onEdgeDragStarted(int p0, int p1) {
        v1 = this;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.hideOverflowMenu -> boolean
        result = androidx.appcompat.widget.Toolbar.hideOverflowMenu(v0);
        v0 = result;
        return v0;
    }

    public void onViewCaptured(android.view.View p0, int p1) {
        v2 = this;
        v0 = "ToolbarWidgetWrapper";
        v1 = "Progress display unsupported";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v0, v1);
        return;
    }

    public void onViewDragStateChanged(int p0) {
        v2 = this;
        v0 = "ToolbarWidgetWrapper";
        v1 = "Progress display unsupported";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v0, v1);
        return;
    }

    public void onViewPositionChanged(android.view.View p0, int p1, int p2, int p3, int p4) {
        v1 = this;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.isOverflowMenuShowPending -> boolean
        result = androidx.appcompat.widget.Toolbar.isOverflowMenuShowPending(v0);
        v0 = result;
        return v0;
    }

    public void onViewReleased(android.view.View p0, float p1, float p2) {
        v1 = this;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.isOverflowMenuShowing -> boolean
        result = androidx.appcompat.widget.Toolbar.isOverflowMenuShowing(v0);
        v0 = result;
        return v0;
    }

    public boolean tryCaptureView(android.view.View p0, int p1) {
        v1 = this;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.isTitleTruncated -> boolean
        result = androidx.appcompat.widget.Toolbar.isTitleTruncated(v0);
        v0 = result;
        return v0;
    }

    static {
        v1 = v6;
        v2 = v7;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        androidx.appcompat.widget.Toolbar.restoreHierarchyState(v0, v2);
        return;
    }

    public void ToolbarWidgetWrapper() {
        v1 = this;
        v2 = v7;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        androidx.appcompat.widget.Toolbar.saveHierarchyState(v0, v2);
        return;
    }

    public void ToolbarWidgetWrapper(int p0, int p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        androidx.core.view.ViewCompat.setBackground(v0, v2);
        return;
    }

    public void ToolbarWidgetWrapper(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        androidx.appcompat.widget.Toolbar.setCollapsible(v0, v2);
        return;
    }

    public void ToolbarWidgetWrapper(android.view.ViewGroup$LayoutParams p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mCustomView; // android.view.View
        if (v0 == null) goto L_0026;
        v1 = v2.mDisplayOpts; // int
        v1 = v1 & 16;
        if (v1 == null) goto L_0026;
        v1 = v2.mToolbar; // androidx.appcompat.widget.Toolbar
        androidx.appcompat.widget.Toolbar.removeView(v1, v0);
        v2.mCustomView = v3; // android.view.View
        if (v3 == null) goto L_0044;
        v0 = v2.mDisplayOpts; // int
        v0 = v0 & 16;
        if (v0 == null) goto L_0044;
        v0 = v2.mToolbar; // androidx.appcompat.widget.Toolbar
        androidx.appcompat.widget.Toolbar.addView(v0, v3);
        return;
    }

    public void ToolbarWidgetWrapper(android.view.ViewGroup$MarginLayoutParams p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDefaultNavigationContentDescription; // int
        if (v2 != v0) goto L_0012;
        return;
        v1.mDefaultNavigationContentDescription = v2; // int
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.getNavigationContentDescription -> java.lang.CharSequence
        result = androidx.appcompat.widget.Toolbar.getNavigationContentDescription(v0);
        v0 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_0038;
        v0 = v1.mDefaultNavigationContentDescription; // int
        androidx.appcompat.widget.ToolbarWidgetWrapper.setNavigationContentDescription(v1, v0);
        return;
    }

    public void ToolbarWidgetWrapper(androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDefaultNavigationIcon; // android.graphics.drawable.Drawable
        if (v0 == v2) goto L_001a;
        v1.mDefaultNavigationIcon = v2; // android.graphics.drawable.Drawable
        androidx.appcompat.widget.ToolbarWidgetWrapper.updateNavigationIcon(v1);
        return;
    }

    public void onPanelClosed(android.view.View p0) {
        v4 = this;
        v5 = p0;
        v0 = v4.mDisplayOpts; // int
        v1 = v0 ^ v5;
        v4.mDisplayOpts = v5; // int
        if (v1 == null) goto L_00b4;
        v2 = v1 & 4;
        if (v2 == null) goto L_0034;
        v2 = v5 & 4;
        if (v2 == null) goto L_002e;
        androidx.appcompat.widget.ToolbarWidgetWrapper.updateHomeAccessibility(v4);
        androidx.appcompat.widget.ToolbarWidgetWrapper.updateNavigationIcon(v4);
        v2 = v1 & 3;
        if (v2 == null) goto L_0042;
        androidx.appcompat.widget.ToolbarWidgetWrapper.updateToolbarLogo(v4);
        v2 = v1 & 8;
        if (v2 == null) goto L_0086;
        v2 = v5 & 8;
        if (v2 == null) goto L_0070;
        v2 = v4.mToolbar; // androidx.appcompat.widget.Toolbar
        v3 = v4.mTitle; // java.lang.CharSequence
        androidx.appcompat.widget.Toolbar.setTitle(v2, v3);
        v2 = v4.mToolbar; // androidx.appcompat.widget.Toolbar
        v3 = v4.mSubtitle; // java.lang.CharSequence
        androidx.appcompat.widget.Toolbar.setSubtitle(v2, v3);
        goto L_0086;
        v2 = v4.mToolbar; // androidx.appcompat.widget.Toolbar
        v3 = 0;
        androidx.appcompat.widget.Toolbar.setTitle(v2, v3);
        v2 = v4.mToolbar; // androidx.appcompat.widget.Toolbar
        androidx.appcompat.widget.Toolbar.setSubtitle(v2, v3);
        v2 = v1 & 16;
        if (v2 == null) goto L_00b4;
        v2 = v4.mCustomView; // android.view.View
        if (v2 == null) goto L_00b4;
        v3 = v5 & 16;
        if (v3 == null) goto L_00aa;
        v3 = v4.mToolbar; // androidx.appcompat.widget.Toolbar
        androidx.appcompat.widget.Toolbar.addView(v3, v2);
        goto L_00b4;
        v3 = v4.mToolbar; // androidx.appcompat.widget.Toolbar
        androidx.appcompat.widget.Toolbar.removeView(v3, v2);
        return;
    }

    public void onPanelOpened(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        androidx.appcompat.widget.ToolbarWidgetWrapper.ensureSpinner(v1);
        v0 = v1.mSpinner; // android.widget.Spinner
        android.widget.Spinner.setAdapter(v0, v2);
        v0 = v1.mSpinner; // android.widget.Spinner
        android.widget.Spinner.setOnItemSelectedListener(v0, v3);
        return;
    }

    public void onPanelSlide(android.view.View p0, float p1) {
        v2 = this;
        v3 = p0;
        v0 = v2.mSpinner; // android.widget.Spinner
        if (v0 == null) goto L_0018;
        android.widget.Spinner.setSelection(v0, v3);
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "Can't set dropdown selected position without an adapter";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void ToolbarWidgetWrapper() {
        v2 = this;
        v3 = v8;
        v0 = v2.mTabView; // android.view.View
        if (v0 == null) goto L_002a;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v0 = result;
        v1 = v2.mToolbar; // androidx.appcompat.widget.Toolbar
        if (v0 != v1) goto L_002a;
        v0 = v2.mTabView; // android.view.View
        androidx.appcompat.widget.Toolbar.removeView(v1, v0);
        v2.mTabView = v3; // android.view.View
        if (v3 == null) goto L_0074;
        v0 = v2.mNavigationMode; // int
        v1 = 2;
        if (v0 != v1) goto L_0074;
        v0 = v2.mToolbar; // androidx.appcompat.widget.Toolbar
        v1 = 0;
        androidx.appcompat.widget.Toolbar.addView(v0, v3, v1);
        v0 = v2.mTabView; // android.view.View
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v0);
        v0 = result;
        v0 = (androidx.appcompat.widget.Toolbar$LayoutParams) v0;
        v1 = -2;
        v0.width = v1; // int
        v0.height = v1; // int
        v1 = 8388691;
        v0.gravity = v1; // int
        v1 = 1;
        androidx.appcompat.widget.ScrollingTabContainerView.setAllowCollapse(v3, v1);
        return;
    }

    public androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState createFromParcel(android.os.Parcel p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState createFromParcel(android.os.Parcel p0, java.lang.ClassLoader p1) {
        v1 = this;
        v2 = p0;
        if (v2 == null) goto L_001e;
        // virtual: androidx.appcompat.widget.ToolbarWidgetWrapper.getContext -> android.content.Context
        result = androidx.appcompat.widget.ToolbarWidgetWrapper.getContext(v1);
        v0 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v0, v2);
        v0 = result;
        goto L_0020;
        v0 = 0;
        androidx.appcompat.widget.ToolbarWidgetWrapper.setIcon(v1, v0);
        return;
    }

    public java.lang.Object createFromParcel(android.os.Parcel p0) {
        v0 = this;
        v1 = p0;
        v0.mIcon = v1; // android.graphics.drawable.Drawable
        androidx.appcompat.widget.ToolbarWidgetWrapper.updateToolbarLogo(v0);
        return;
    }

    public java.lang.Object createFromParcel(android.os.Parcel p0, java.lang.ClassLoader p1) {
        v1 = this;
        v2 = p0;
        if (v2 == null) goto L_001e;
        // virtual: androidx.appcompat.widget.ToolbarWidgetWrapper.getContext -> android.content.Context
        result = androidx.appcompat.widget.ToolbarWidgetWrapper.getContext(v1);
        v0 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v0, v2);
        v0 = result;
        goto L_0020;
        v0 = 0;
        androidx.appcompat.widget.ToolbarWidgetWrapper.setLogo(v1, v0);
        return;
    }

    public androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState[] newArray(int p0) {
        v0 = this;
        v1 = p0;
        v0.mLogo = v1; // android.graphics.drawable.Drawable
        androidx.appcompat.widget.ToolbarWidgetWrapper.updateToolbarLogo(v0);
        return;
    }

    public java.lang.Object[] newArray(int p0) {
        v3 = this;
        v4 = p0;
        v5 = v11;
        v0 = v3.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        if (v0 != null) goto L_0038;
        v0 = new androidx.appcompat.widget.ActionMenuPresenter();
        v1 = v3.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.Toolbar.getContext(v1);
        v1 = result;
        v0 = /* new androidx.appcompat.widget.ActionMenuPresenter(v1); */ androidx.appcompat.widget.ActionMenuPresenter.<init>(v0, v1);
        v3.mActionMenuPresenter = v0; // androidx.appcompat.widget.ActionMenuPresenter
        v1 = androidx.appcompat.R$id.action_menu_presenter; // static int
        androidx.appcompat.widget.ActionMenuPresenter.setId(v0, v1);
        v0 = v3.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        androidx.appcompat.widget.ActionMenuPresenter.setCallback(v0, v5);
        v0 = v3.mToolbar; // androidx.appcompat.widget.Toolbar
        v1 = v4;
        v1 = (androidx.appcompat.view.menu.MenuBuilder) v0;
        v2 = v3.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        androidx.appcompat.widget.Toolbar.setMenu(v0, v1, v2);
        return;
    }

    static {
        v1 = v7;
        v2 = v8;
        v3 = v9;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        androidx.appcompat.widget.Toolbar.setMenuCallbacks(v0, v2, v3);
        return;
    }

    public void ToolbarWidgetWrapper(android.os.Parcel p0, java.lang.ClassLoader p1) {
        v1 = this;
        v0 = 1;
        v1.mMenuPrepared = v0; // boolean
        return;
    }

    public void ToolbarWidgetWrapper(android.os.Parcelable p0) {
        v1 = this;
        v2 = p0;
        if (v2 != null) goto L_0010;
        v0 = 0;
        goto L_0020;
        // virtual: androidx.appcompat.widget.ToolbarWidgetWrapper.getContext -> android.content.Context
        result = androidx.appcompat.widget.ToolbarWidgetWrapper.getContext(v1);
        v0 = result;
        // virtual: android.content.Context.getString -> java.lang.String
        result = android.content.Context.getString(v0, v2);
        v0 = result;
        androidx.appcompat.widget.ToolbarWidgetWrapper.setNavigationContentDescription(v1, v0);
        return;
    }

    public android.os.Parcelable getSuperState() {
        v0 = this;
        v1 = v6;
        v0.mHomeDescription = v1; // java.lang.CharSequence
        androidx.appcompat.widget.ToolbarWidgetWrapper.updateHomeAccessibility(v0);
        return;
    }

    public void writeToParcel(android.os.Parcel p0, int p1) {
        v1 = this;
        v2 = p0;
        if (v2 == null) goto L_001e;
        // virtual: androidx.appcompat.widget.ToolbarWidgetWrapper.getContext -> android.content.Context
        result = androidx.appcompat.widget.ToolbarWidgetWrapper.getContext(v1);
        v0 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v0, v2);
        v0 = result;
        goto L_0020;
        v0 = 0;
        androidx.appcompat.widget.ToolbarWidgetWrapper.setNavigationIcon(v1, v0);
        return;
    }

    public void ToolbarWidgetWrapper() {
        v0 = this;
        v1 = v6;
        v0.mNavIcon = v1; // android.graphics.drawable.Drawable
        androidx.appcompat.widget.ToolbarWidgetWrapper.updateNavigationIcon(v0);
        return;
    }

    public void onPanelClosed(android.view.View p0) {
        v4 = this;
        v5 = p0;
        v0 = v4.mNavigationMode; // int
        if (v5 == v0) goto L_00e8;
        switch (v0) { /* packed/sparse-switch */ }
        goto L_005e;
        v1 = v4.mTabView; // android.view.View
        if (v1 == null) goto L_005e;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v1);
        v1 = result;
        v2 = v4.mToolbar; // androidx.appcompat.widget.Toolbar
        if (v1 != v2) goto L_005e;
        v1 = v4.mTabView; // android.view.View
        androidx.appcompat.widget.Toolbar.removeView(v2, v1);
        goto L_005e;
        v1 = v4.mSpinner; // android.widget.Spinner
        if (v1 == null) goto L_005e;
        // virtual: android.widget.Spinner.getParent -> android.view.ViewParent
        result = android.widget.Spinner.getParent(v1);
        v1 = result;
        v2 = v4.mToolbar; // androidx.appcompat.widget.Toolbar
        if (v1 != v2) goto L_005e;
        v1 = v4.mSpinner; // android.widget.Spinner
        androidx.appcompat.widget.Toolbar.removeView(v2, v1);
        v4.mNavigationMode = v5; // int
        v1 = 0;
        switch (v5) { /* packed/sparse-switch */ }
        v1 = new java.lang.IllegalArgumentException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Invalid navigation mode ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new java.lang.IllegalArgumentException(v2); */ java.lang.IllegalArgumentException.<init>(v1, v2);
        throw v1;
        v2 = v4.mTabView; // android.view.View
        if (v2 == null) goto L_00e8;
        v3 = v4.mToolbar; // androidx.appcompat.widget.Toolbar
        androidx.appcompat.widget.Toolbar.addView(v3, v2, v1);
        v1 = v4.mTabView; // android.view.View
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v1);
        v1 = result;
        v1 = (androidx.appcompat.widget.Toolbar$LayoutParams) v0;
        v2 = -2;
        v1.width = v2; // int
        v1.height = v2; // int
        v2 = 8388691;
        v1.gravity = v2; // int
        goto L_00e8;
        androidx.appcompat.widget.ToolbarWidgetWrapper.ensureSpinner(v4);
        v2 = v4.mToolbar; // androidx.appcompat.widget.Toolbar
        v3 = v4.mSpinner; // android.widget.Spinner
        androidx.appcompat.widget.Toolbar.addView(v2, v3, v1);
        return;
        v0 = v1;
        v0 = 0L;
        v0 = v0;
        v0 = v0;
        // op_0x42
        if (v0 <= v0) goto L_0108;
        v0 = "str_524288";
    }

    public void onPanelOpened(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v1.mSubtitle = v2; // java.lang.CharSequence
        v0 = v1.mDisplayOpts; // int
        v0 = v0 & 8;
        if (v0 == null) goto L_0022;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        androidx.appcompat.widget.Toolbar.setSubtitle(v0, v2);
        return;
    }

    public void onPanelSlide(android.view.View p0, float p1) {
        v1 = this;
        v2 = p0;
        v0 = 1;
        v1.mTitleSet = v0; // boolean
        androidx.appcompat.widget.ToolbarWidgetWrapper.setTitleInt(v1, v2);
        return;
    }

    public void ToolbarWidgetWrapper(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        androidx.appcompat.widget.Toolbar.setVisibility(v0, v2);
        return;
    }

    public void ToolbarWidgetWrapper(android.content.Context p0, android.util.AttributeSet p1) {
        v0 = this;
        v1 = p0;
        v0.mWindowCallback = v1; // android.view.Window$Callback
        return;
    }

    public void ToolbarWidgetWrapper(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mTitleSet; // boolean
        if (v0 != null) goto L_0016;
        androidx.appcompat.widget.ToolbarWidgetWrapper.setTitleInt(v1, v2);
        return;
    }

    public boolean canScroll(android.view.View p0, boolean p1, int p2, int p3, int p4) {
        v2 = this;
        v3 = p0;
        v4 = v0;
        v0 = v2.mToolbar; // androidx.appcompat.widget.Toolbar
        // static: androidx.core.view.ViewCompat.animate -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewCompat.animate(v0);
        v0 = result;
        if (v3 != null) goto L_0022;
        v1 = 1.0f; // 0x3f800000
        goto L_0024;
        v1 = 0;
        // virtual: androidx.core.view.ViewPropertyAnimatorCompat.alpha -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewPropertyAnimatorCompat.alpha(v0, v1);
        v0 = result;
        // virtual: androidx.core.view.ViewPropertyAnimatorCompat.setDuration -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewPropertyAnimatorCompat.setDuration(v0, v4, v5);
        v0 = result;
        v1 = new androidx.appcompat.widget.ToolbarWidgetWrapper$2();
        v1 = /* new androidx.appcompat.widget.ToolbarWidgetWrapper$2(v2, v3); */ androidx.appcompat.widget.ToolbarWidgetWrapper$2.<init>(v1, v2, v3);
        // virtual: androidx.core.view.ViewPropertyAnimatorCompat.setListener -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewPropertyAnimatorCompat.setListener(v0, v1);
        v0 = result;
        return v0;
    }

    public boolean canSlide() {
        v1 = this;
        v0 = v1.mToolbar; // androidx.appcompat.widget.Toolbar
        // virtual: androidx.appcompat.widget.Toolbar.showOverflowMenu -> boolean
        result = androidx.appcompat.widget.Toolbar.showOverflowMenu(v0);
        v0 = result;
        return v0;
    }

}
