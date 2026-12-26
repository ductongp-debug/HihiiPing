package androidx.appcompat.app;

// Decompiled from: Landroidx/appcompat/app/WindowDecorActionBar;
public class WindowDecorActionBar extends androidx.appcompat.app.ActionBar implements androidx.appcompat.widget.ActionBarOverlayLayout$ActionBarVisibilityCallback {

    // --- Static Fields ---
    static final boolean $assertionsDisabled;
    private static final long FADE_IN_DURATION_MS;
    private static final long FADE_OUT_DURATION_MS;
    private static final int INVALID_POSITION;
    private static java.lang.String TAG;
    private static final android.view.animation.Interpolator sHideInterpolator;
    private static final android.view.animation.Interpolator sShowInterpolator;

    // --- Instance Fields ---
     androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl mActionMode;
    private android.app.Activity mActivity;
     androidx.appcompat.widget.ActionBarContainer mContainerView;
     boolean mContentAnimations;
     android.view.View mContentView;
     android.content.Context mContext;
     androidx.appcompat.widget.ActionBarContextView mContextView;
    private int mCurWindowVisibility;
     androidx.appcompat.view.ViewPropertyAnimatorCompatSet mCurrentShowAnim;
     androidx.appcompat.widget.DecorToolbar mDecorToolbar;
     androidx.appcompat.view.ActionMode mDeferredDestroyActionMode;
     androidx.appcompat.view.ActionMode$Callback mDeferredModeDestroyCallback;
    private android.app.Dialog mDialog;
    private boolean mDisplayHomeAsUpSet;
    private boolean mHasEmbeddedTabs;
     boolean mHiddenByApp;
     boolean mHiddenBySystem;
    final androidx.core.view.ViewPropertyAnimatorListener mHideListener;
     boolean mHideOnContentScroll;
    private boolean mLastMenuVisibility;
    private java.util.ArrayList mMenuVisibilityListeners;
    private boolean mNowShowing;
     androidx.appcompat.widget.ActionBarOverlayLayout mOverlayLayout;
    private int mSavedTabPosition;
    private androidx.appcompat.app.WindowDecorActionBar$TabImpl mSelectedTab;
    private boolean mShowHideAnimationEnabled;
    final androidx.core.view.ViewPropertyAnimatorListener mShowListener;
    private boolean mShowingForMode;
     androidx.appcompat.widget.ScrollingTabContainerView mTabScrollView;
    private java.util.ArrayList mTabs;
    private android.content.Context mThemedContext;
    final androidx.core.view.ViewPropertyAnimatorUpdateListener mUpdateListener;

    static {
        v0 = "WindowDecorActionBar";
        androidx.appcompat.app.WindowDecorActionBar.TAG = v0; // static java.lang.String
        v0 = new android.view.animation.AccelerateInterpolator();
        v0 = /* new android.view.animation.AccelerateInterpolator(); */ android.view.animation.AccelerateInterpolator.<init>(v0);
        androidx.appcompat.app.WindowDecorActionBar.sHideInterpolator = v0; // static android.view.animation.Interpolator
        v0 = new android.view.animation.DecelerateInterpolator();
        v0 = /* new android.view.animation.DecelerateInterpolator(); */ android.view.animation.DecelerateInterpolator.<init>(v0);
        androidx.appcompat.app.WindowDecorActionBar.sShowInterpolator = v0; // static android.view.animation.Interpolator
        return;
    }

    public void WindowDecorActionBar(android.app.Activity p0, boolean p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v3 = /* new androidx.appcompat.app.ActionBar(); */ androidx.appcompat.app.ActionBar.<init>(v3);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v3.mTabs = v0; // java.util.ArrayList
        v0 = -1;
        v3.mSavedTabPosition = v0; // int
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v3.mMenuVisibilityListeners = v0; // java.util.ArrayList
        v0 = 0;
        v3.mCurWindowVisibility = v0; // int
        v0 = 1;
        v3.mContentAnimations = v0; // boolean
        v3.mNowShowing = v0; // boolean
        v0 = new androidx.appcompat.app.WindowDecorActionBar$1();
        v0 = /* new androidx.appcompat.app.WindowDecorActionBar$1(v3); */ androidx.appcompat.app.WindowDecorActionBar$1.<init>(v0, v3);
        v3.mHideListener = v0; // androidx.core.view.ViewPropertyAnimatorListener
        v0 = new androidx.appcompat.app.WindowDecorActionBar$2();
        v0 = /* new androidx.appcompat.app.WindowDecorActionBar$2(v3); */ androidx.appcompat.app.WindowDecorActionBar$2.<init>(v0, v3);
        v3.mShowListener = v0; // androidx.core.view.ViewPropertyAnimatorListener
        v0 = new androidx.appcompat.app.WindowDecorActionBar$3();
        v0 = /* new androidx.appcompat.app.WindowDecorActionBar$3(v3); */ androidx.appcompat.app.WindowDecorActionBar$3.<init>(v0, v3);
        v3.mUpdateListener = v0; // androidx.core.view.ViewPropertyAnimatorUpdateListener
        v3.mActivity = v4; // android.app.Activity
        // virtual: android.app.Activity.getWindow -> android.view.Window
        result = android.app.Activity.getWindow(v4);
        v0 = result;
        // virtual: android.view.Window.getDecorView -> android.view.View
        result = android.view.Window.getDecorView(v0);
        v1 = result;
        androidx.appcompat.app.WindowDecorActionBar.init(v3, v1);
        if (v5 != null) goto L_009e;
        v2 = 16908290;
        // virtual: android.view.View.findViewById -> android.view.View
        result = android.view.View.findViewById(v1, v2);
        v2 = result;
        v3.mContentView = v2; // android.view.View
        return;
    }

    public void WindowDecorActionBar(android.app.Dialog p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new androidx.appcompat.app.ActionBar(); */ androidx.appcompat.app.ActionBar.<init>(v1);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mTabs = v0; // java.util.ArrayList
        v0 = -1;
        v1.mSavedTabPosition = v0; // int
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mMenuVisibilityListeners = v0; // java.util.ArrayList
        v0 = 0;
        v1.mCurWindowVisibility = v0; // int
        v0 = 1;
        v1.mContentAnimations = v0; // boolean
        v1.mNowShowing = v0; // boolean
        v0 = new androidx.appcompat.app.WindowDecorActionBar$1();
        v0 = /* new androidx.appcompat.app.WindowDecorActionBar$1(v1); */ androidx.appcompat.app.WindowDecorActionBar$1.<init>(v0, v1);
        v1.mHideListener = v0; // androidx.core.view.ViewPropertyAnimatorListener
        v0 = new androidx.appcompat.app.WindowDecorActionBar$2();
        v0 = /* new androidx.appcompat.app.WindowDecorActionBar$2(v1); */ androidx.appcompat.app.WindowDecorActionBar$2.<init>(v0, v1);
        v1.mShowListener = v0; // androidx.core.view.ViewPropertyAnimatorListener
        v0 = new androidx.appcompat.app.WindowDecorActionBar$3();
        v0 = /* new androidx.appcompat.app.WindowDecorActionBar$3(v1); */ androidx.appcompat.app.WindowDecorActionBar$3.<init>(v0, v1);
        v1.mUpdateListener = v0; // androidx.core.view.ViewPropertyAnimatorUpdateListener
        v1.mDialog = v2; // android.app.Dialog
        // virtual: android.app.Dialog.getWindow -> android.view.Window
        result = android.app.Dialog.getWindow(v2);
        v0 = result;
        // virtual: android.view.Window.getDecorView -> android.view.View
        result = android.view.Window.getDecorView(v0);
        v0 = result;
        androidx.appcompat.app.WindowDecorActionBar.init(v1, v0);
        return;
    }

    public void WindowDecorActionBar(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new androidx.appcompat.app.ActionBar(); */ androidx.appcompat.app.ActionBar.<init>(v1);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mTabs = v0; // java.util.ArrayList
        v0 = -1;
        v1.mSavedTabPosition = v0; // int
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mMenuVisibilityListeners = v0; // java.util.ArrayList
        v0 = 0;
        v1.mCurWindowVisibility = v0; // int
        v0 = 1;
        v1.mContentAnimations = v0; // boolean
        v1.mNowShowing = v0; // boolean
        v0 = new androidx.appcompat.app.WindowDecorActionBar$1();
        v0 = /* new androidx.appcompat.app.WindowDecorActionBar$1(v1); */ androidx.appcompat.app.WindowDecorActionBar$1.<init>(v0, v1);
        v1.mHideListener = v0; // androidx.core.view.ViewPropertyAnimatorListener
        v0 = new androidx.appcompat.app.WindowDecorActionBar$2();
        v0 = /* new androidx.appcompat.app.WindowDecorActionBar$2(v1); */ androidx.appcompat.app.WindowDecorActionBar$2.<init>(v0, v1);
        v1.mShowListener = v0; // androidx.core.view.ViewPropertyAnimatorListener
        v0 = new androidx.appcompat.app.WindowDecorActionBar$3();
        v0 = /* new androidx.appcompat.app.WindowDecorActionBar$3(v1); */ androidx.appcompat.app.WindowDecorActionBar$3.<init>(v0, v1);
        v1.mUpdateListener = v0; // androidx.core.view.ViewPropertyAnimatorUpdateListener
        // virtual: android.view.View.isInEditMode -> boolean
        result = android.view.View.isInEditMode(v2);
        v0 = result;
        if (v0 == null) goto L_007e;
        androidx.appcompat.app.WindowDecorActionBar.init(v1, v2);
        return;
        v0 = new java.lang.AssertionError();
        v0 = /* new java.lang.AssertionError(); */ java.lang.AssertionError.<init>(v0);
        throw v0;
    }

    static boolean checkShowingFlags(boolean p0, boolean p1, boolean p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = 1;
        if (v3 == null) goto L_0014;
        return v0;
        if (v1 != null) goto L_0020;
        if (v2 == null) goto L_001e;
        goto L_0020;
        return v0;
        v0 = 0;
        return v0;
    }

    private void cleanupTabs() {
        v1 = this;
        v0 = v1.mSelectedTab; // androidx.appcompat.app.WindowDecorActionBar$TabImpl
        if (v0 == null) goto L_0014;
        v0 = 0;
        androidx.appcompat.app.WindowDecorActionBar.selectTab(v1, v0);
        v0 = v1.mTabs; // java.util.ArrayList
        java.util.ArrayList.clear(v0);
        v0 = v1.mTabScrollView; // androidx.appcompat.widget.ScrollingTabContainerView
        if (v0 == null) goto L_002c;
        androidx.appcompat.widget.ScrollingTabContainerView.removeAllTabs(v0);
        v0 = -1;
        v1.mSavedTabPosition = v0; // int
        return;
    }

    private void configureTab(androidx.appcompat.app.ActionBar$Tab p0, int p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v0 = v6;
        v0 = (androidx.appcompat.app.WindowDecorActionBar$TabImpl) v0;
        // virtual: androidx.appcompat.app.WindowDecorActionBar$TabImpl.getCallback -> androidx.appcompat.app.ActionBar$TabListener
        result = androidx.appcompat.app.WindowDecorActionBar$TabImpl.getCallback(v0);
        v1 = result;
        if (v1 == null) goto L_0060;
        androidx.appcompat.app.WindowDecorActionBar$TabImpl.setPosition(v0, v7);
        v2 = v5.mTabs; // java.util.ArrayList
        java.util.ArrayList.add(v2, v7, v0);
        v2 = v5.mTabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        v3 = v7 + 1;
        if (v3 >= v2) goto L_005e;
        v4 = v5.mTabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v3);
        v4 = result;
        v4 = (androidx.appcompat.app.WindowDecorActionBar$TabImpl) v0;
        androidx.appcompat.app.WindowDecorActionBar$TabImpl.setPosition(v4, v3);
        v3 = v3 + 1;
        goto L_003e;
        return;
        v2 = new java.lang.IllegalStateException();
        v3 = "Action Bar Tab must have a Callback";
        v2 = /* new java.lang.IllegalStateException(v3); */ java.lang.IllegalStateException.<init>(v2, v3);
        throw v2;
    }

    private void ensureTabsExist() {
        v4 = this;
        v0 = v4.mTabScrollView; // androidx.appcompat.widget.ScrollingTabContainerView
        if (v0 == null) goto L_000e;
        return;
        v0 = new androidx.appcompat.widget.ScrollingTabContainerView();
        v1 = v4.mContext; // android.content.Context
        v0 = /* new androidx.appcompat.widget.ScrollingTabContainerView(v1); */ androidx.appcompat.widget.ScrollingTabContainerView.<init>(v0, v1);
        v1 = v4.mHasEmbeddedTabs; // boolean
        v2 = 0;
        if (v1 == null) goto L_0038;
        androidx.appcompat.widget.ScrollingTabContainerView.setVisibility(v0, v2);
        v1 = v4.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setEmbeddedTabView(v1, v0);
        goto L_0070;
        // virtual: androidx.appcompat.app.WindowDecorActionBar.getNavigationMode -> int
        result = androidx.appcompat.app.WindowDecorActionBar.getNavigationMode(v4);
        v1 = result;
        v3 = 2;
        if (v1 != v3) goto L_005c;
        androidx.appcompat.widget.ScrollingTabContainerView.setVisibility(v0, v2);
        v1 = v4.mOverlayLayout; // androidx.appcompat.widget.ActionBarOverlayLayout
        if (v1 == null) goto L_0066;
        androidx.core.view.ViewCompat.requestApplyInsets(v1);
        goto L_0066;
        v1 = 8;
        androidx.appcompat.widget.ScrollingTabContainerView.setVisibility(v0, v1);
        v1 = v4.mContainerView; // androidx.appcompat.widget.ActionBarContainer
        androidx.appcompat.widget.ActionBarContainer.setTabContainer(v1, v0);
        v4.mTabScrollView = v0; // androidx.appcompat.widget.ScrollingTabContainerView
        return;
    }

    private androidx.appcompat.widget.DecorToolbar getDecorToolbar(android.view.View p0) {
        v3 = this;
        v4 = p0;
        v0 = (v4 instanceof androidx.appcompat.widget.DecorToolbar) ? 1 : 0;
        if (v0 == null) goto L_0018;
        v0 = v4;
        v0 = (androidx.appcompat.widget.DecorToolbar) v0;
        return v0;
        v0 = (v4 instanceof androidx.appcompat.widget.Toolbar) ? 1 : 0;
        if (v0 == null) goto L_0030;
        v0 = v4;
        v0 = (androidx.appcompat.widget.Toolbar) v0;
        // virtual: androidx.appcompat.widget.Toolbar.getWrapper -> androidx.appcompat.widget.DecorToolbar
        result = androidx.appcompat.widget.Toolbar.getWrapper(v0);
        v0 = result;
        return v0;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Can't make a decor toolbar out of ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        if (v4 == null) goto L_0060;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v4);
        v2 = result;
        // virtual: java.lang.Class.getSimpleName -> java.lang.String
        result = java.lang.Class.getSimpleName(v2);
        v2 = result;
        goto L_0066;
        v2 = "null";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    private void hideForActionMode() {
        v2 = this;
        v0 = v2.mShowingForMode; // boolean
        if (v0 == null) goto L_0026;
        v0 = 0;
        v2.mShowingForMode = v0; // boolean
        v1 = v2.mOverlayLayout; // androidx.appcompat.widget.ActionBarOverlayLayout
        if (v1 == null) goto L_0020;
        androidx.appcompat.widget.ActionBarOverlayLayout.setShowingForActionMode(v1, v0);
        androidx.appcompat.app.WindowDecorActionBar.updateVisibility(v2, v0);
        return;
    }

    private void init(android.view.View p0) {
        v9 = this;
        v10 = p0;
        v0 = androidx.appcompat.R$id.decor_content_parent; // static int
        // virtual: android.view.View.findViewById -> android.view.View
        result = android.view.View.findViewById(v10, v0);
        v0 = result;
        v0 = (androidx.appcompat.widget.ActionBarOverlayLayout) v0;
        v9.mOverlayLayout = v0; // androidx.appcompat.widget.ActionBarOverlayLayout
        if (v0 == null) goto L_0026;
        androidx.appcompat.widget.ActionBarOverlayLayout.setActionBarVisibilityCallback(v0, v9);
        v0 = androidx.appcompat.R$id.action_bar; // static int
        // virtual: android.view.View.findViewById -> android.view.View
        result = android.view.View.findViewById(v10, v0);
        v0 = result;
        // direct: androidx.appcompat.app.WindowDecorActionBar.getDecorToolbar -> androidx.appcompat.widget.DecorToolbar
        result = androidx.appcompat.app.WindowDecorActionBar.getDecorToolbar(v9, v0);
        v0 = result;
        v9.mDecorToolbar = v0; // androidx.appcompat.widget.DecorToolbar
        v0 = androidx.appcompat.R$id.action_context_bar; // static int
        // virtual: android.view.View.findViewById -> android.view.View
        result = android.view.View.findViewById(v10, v0);
        v0 = result;
        v0 = (androidx.appcompat.widget.ActionBarContextView) v0;
        v9.mContextView = v0; // androidx.appcompat.widget.ActionBarContextView
        v0 = androidx.appcompat.R$id.action_bar_container; // static int
        // virtual: android.view.View.findViewById -> android.view.View
        result = android.view.View.findViewById(v10, v0);
        v0 = result;
        v0 = (androidx.appcompat.widget.ActionBarContainer) v0;
        v9.mContainerView = v0; // androidx.appcompat.widget.ActionBarContainer
        v1 = v9.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        if (v1 == null) goto L_0130;
        v2 = v9.mContextView; // androidx.appcompat.widget.ActionBarContextView
        if (v2 == null) goto L_0130;
        if (v0 == null) goto L_0130;
        // interface: androidx.appcompat.widget.DecorToolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.DecorToolbar.getContext(v1);
        v0 = result;
        v9.mContext = v0; // android.content.Context
        v0 = v9.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getDisplayOptions -> int
        result = androidx.appcompat.widget.DecorToolbar.getDisplayOptions(v0);
        v0 = result;
        v1 = v0 & 4;
        v2 = 1;
        v3 = 0;
        if (v1 == null) goto L_00a2;
        v1 = 1;
        goto L_00a4;
        v1 = 0;
        if (v1 == null) goto L_00ac;
        v9.mDisplayHomeAsUpSet = v2; // boolean
        v4 = v9.mContext; // android.content.Context
        // static: androidx.appcompat.view.ActionBarPolicy.get -> androidx.appcompat.view.ActionBarPolicy
        result = androidx.appcompat.view.ActionBarPolicy.get(v4);
        v4 = result;
        // virtual: androidx.appcompat.view.ActionBarPolicy.enableHomeButtonByDefault -> boolean
        result = androidx.appcompat.view.ActionBarPolicy.enableHomeButtonByDefault(v4);
        v5 = result;
        if (v5 != null) goto L_00ce;
        if (v1 == null) goto L_00ca;
        goto L_00ce;
        v5 = 0;
        goto L_00d0;
        v5 = 1;
        androidx.appcompat.app.WindowDecorActionBar.setHomeButtonEnabled(v9, v5);
        // virtual: androidx.appcompat.view.ActionBarPolicy.hasEmbeddedTabs -> boolean
        result = androidx.appcompat.view.ActionBarPolicy.hasEmbeddedTabs(v4);
        v5 = result;
        androidx.appcompat.app.WindowDecorActionBar.setHasEmbeddedTabs(v9, v5);
        v5 = v9.mContext; // android.content.Context
        v6 = 0;
        v7 = androidx.appcompat.R$styleable.ActionBar; // static int[]
        v8 = androidx.appcompat.R$attr.actionBarStyle; // static int
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v5, v6, v7, v8, v3);
        v5 = result;
        v6 = androidx.appcompat.R$styleable.ActionBar_hideOnContentScroll; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v5, v6, v3);
        v6 = result;
        if (v6 == null) goto L_0110;
        androidx.appcompat.app.WindowDecorActionBar.setHideOnContentScrollEnabled(v9, v2);
        v2 = androidx.appcompat.R$styleable.ActionBar_elevation; // static int
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v5, v2, v3);
        v2 = result;
        if (v2 == null) goto L_0128;
        v3 = (float) v2;
        androidx.appcompat.app.WindowDecorActionBar.setElevation(v9, v3);
        android.content.res.TypedArray.recycle(v5);
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v9);
        v2 = result;
        // virtual: java.lang.Class.getSimpleName -> java.lang.String
        result = java.lang.Class.getSimpleName(v2);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = " can only be used ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = "with a compatible window decor layout";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    private void setHasEmbeddedTabs(boolean p0) {
        v5 = this;
        v6 = p0;
        v5.mHasEmbeddedTabs = v6; // boolean
        v0 = 0;
        if (v6 != null) goto L_002c;
        v1 = v5.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setEmbeddedTabView(v1, v0);
        v0 = v5.mContainerView; // androidx.appcompat.widget.ActionBarContainer
        v1 = v5.mTabScrollView; // androidx.appcompat.widget.ScrollingTabContainerView
        androidx.appcompat.widget.ActionBarContainer.setTabContainer(v0, v1);
        goto L_0044;
        v1 = v5.mContainerView; // androidx.appcompat.widget.ActionBarContainer
        androidx.appcompat.widget.ActionBarContainer.setTabContainer(v1, v0);
        v0 = v5.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        v1 = v5.mTabScrollView; // androidx.appcompat.widget.ScrollingTabContainerView
        androidx.appcompat.widget.DecorToolbar.setEmbeddedTabView(v0, v1);
        // virtual: androidx.appcompat.app.WindowDecorActionBar.getNavigationMode -> int
        result = androidx.appcompat.app.WindowDecorActionBar.getNavigationMode(v5);
        v0 = result;
        v1 = 2;
        v2 = 1;
        v3 = 0;
        if (v0 != v1) goto L_005a;
        v0 = 1;
        goto L_005c;
        v0 = 0;
        v1 = v5.mTabScrollView; // androidx.appcompat.widget.ScrollingTabContainerView
        if (v1 == null) goto L_0088;
        if (v0 == null) goto L_007e;
        androidx.appcompat.widget.ScrollingTabContainerView.setVisibility(v1, v3);
        v1 = v5.mOverlayLayout; // androidx.appcompat.widget.ActionBarOverlayLayout
        if (v1 == null) goto L_0088;
        androidx.core.view.ViewCompat.requestApplyInsets(v1);
        goto L_0088;
        v4 = 8;
        androidx.appcompat.widget.ScrollingTabContainerView.setVisibility(v1, v4);
        v1 = v5.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        v4 = v5.mHasEmbeddedTabs; // boolean
        if (v4 != null) goto L_009c;
        if (v0 == null) goto L_009c;
        v4 = 1;
        goto L_009e;
        v4 = 0;
        androidx.appcompat.widget.DecorToolbar.setCollapsible(v1, v4);
        v1 = v5.mOverlayLayout; // androidx.appcompat.widget.ActionBarOverlayLayout
        v4 = v5.mHasEmbeddedTabs; // boolean
        if (v4 != null) goto L_00b6;
        if (v0 == null) goto L_00b6;
        goto L_00b8;
        v2 = 0;
        androidx.appcompat.widget.ActionBarOverlayLayout.setHasNonEmbeddedTabs(v1, v2);
        return;
    }

    private boolean shouldAnimateContextView() {
        v1 = this;
        v0 = v1.mContainerView; // androidx.appcompat.widget.ActionBarContainer
        // static: androidx.core.view.ViewCompat.isLaidOut -> boolean
        result = androidx.core.view.ViewCompat.isLaidOut(v0);
        v0 = result;
        return v0;
    }

    private void showForActionMode() {
        v2 = this;
        v0 = v2.mShowingForMode; // boolean
        if (v0 != null) goto L_0028;
        v0 = 1;
        v2.mShowingForMode = v0; // boolean
        v1 = v2.mOverlayLayout; // androidx.appcompat.widget.ActionBarOverlayLayout
        if (v1 == null) goto L_0020;
        androidx.appcompat.widget.ActionBarOverlayLayout.setShowingForActionMode(v1, v0);
        v0 = 0;
        androidx.appcompat.app.WindowDecorActionBar.updateVisibility(v2, v0);
        return;
    }

    private void updateVisibility(boolean p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mHiddenByApp; // boolean
        v1 = v3.mHiddenBySystem; // boolean
        v2 = v3.mShowingForMode; // boolean
        // static: androidx.appcompat.app.WindowDecorActionBar.checkShowingFlags -> boolean
        result = androidx.appcompat.app.WindowDecorActionBar.checkShowingFlags(v0, v1, v2);
        v0 = result;
        if (v0 == null) goto L_0036;
        v1 = v3.mNowShowing; // boolean
        if (v1 != null) goto L_004a;
        v1 = 1;
        v3.mNowShowing = v1; // boolean
        androidx.appcompat.app.WindowDecorActionBar.doShow(v3, v4);
        goto L_004a;
        v1 = v3.mNowShowing; // boolean
        if (v1 == null) goto L_004a;
        v1 = 0;
        v3.mNowShowing = v1; // boolean
        androidx.appcompat.app.WindowDecorActionBar.doHide(v3, v4);
        return;
    }

    public void onSharedElementEnd(java.util.List p0, java.util.List p1, java.util.List p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mMenuVisibilityListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        return;
    }

    public void onSharedElementStart(java.util.List p0, java.util.List p1, java.util.List p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mTabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        androidx.appcompat.app.WindowDecorActionBar.addTab(v1, v2, v0);
        return;
    }

    public void onSharedElementsArrived(java.util.List p0, java.util.List p1, android.app.SharedElementCallback$OnSharedElementsReadyListener p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mTabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        androidx.appcompat.app.WindowDecorActionBar.addTab(v1, v2, v3, v0);
        return;
    }

    public void WindowDecorActionBar() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        androidx.appcompat.app.WindowDecorActionBar.ensureTabsExist(v1);
        v0 = v1.mTabScrollView; // androidx.appcompat.widget.ScrollingTabContainerView
        androidx.appcompat.widget.ScrollingTabContainerView.addTab(v0, v2, v3, v4);
        androidx.appcompat.app.WindowDecorActionBar.configureTab(v1, v2, v3);
        if (v4 == null) goto L_0030;
        androidx.appcompat.app.WindowDecorActionBar.selectTab(v1, v2);
        return;
    }

    public void finishAffinity(android.app.Activity p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        androidx.appcompat.app.WindowDecorActionBar.ensureTabsExist(v1);
        v0 = v1.mTabScrollView; // androidx.appcompat.widget.ScrollingTabContainerView
        androidx.appcompat.widget.ScrollingTabContainerView.addTab(v0, v2, v3);
        v0 = v1.mTabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        androidx.appcompat.app.WindowDecorActionBar.configureTab(v1, v2, v0);
        if (v3 == null) goto L_0038;
        androidx.appcompat.app.WindowDecorActionBar.selectTab(v1, v2);
        return;
    }

    public void finishAfterTransition(android.app.Activity p0) {
        v8 = this;
        v9 = p0;
        if (v9 == null) goto L_0014;
        androidx.appcompat.app.WindowDecorActionBar.showForActionMode(v8);
        goto L_001a;
        androidx.appcompat.app.WindowDecorActionBar.hideForActionMode(v8);
        // direct: androidx.appcompat.app.WindowDecorActionBar.shouldAnimateContextView -> boolean
        result = androidx.appcompat.app.WindowDecorActionBar.shouldAnimateContextView(v8);
        v0 = result;
        v1 = 4;
        v2 = 8;
        v3 = 0;
        if (v0 == null) goto L_0084;
        v4 = 100L;
        v6 = 200L;
        if (v9 == null) goto L_0054;
        v0 = v8.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.setupAnimatorToVisibility -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.appcompat.widget.DecorToolbar.setupAnimatorToVisibility(v0, v1, v4, v5);
        v0 = result;
        v1 = v8.mContextView; // androidx.appcompat.widget.ActionBarContextView
        // virtual: androidx.appcompat.widget.ActionBarContextView.setupAnimatorToVisibility -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.appcompat.widget.ActionBarContextView.setupAnimatorToVisibility(v1, v3, v6, v7);
        v1 = result;
        goto L_006c;
        v0 = v8.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.setupAnimatorToVisibility -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.appcompat.widget.DecorToolbar.setupAnimatorToVisibility(v0, v3, v6, v7);
        v1 = result;
        v0 = v8.mContextView; // androidx.appcompat.widget.ActionBarContextView
        // virtual: androidx.appcompat.widget.ActionBarContextView.setupAnimatorToVisibility -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.appcompat.widget.ActionBarContextView.setupAnimatorToVisibility(v0, v2, v4, v5);
        v0 = result;
        v2 = new androidx.appcompat.view.ViewPropertyAnimatorCompatSet();
        v2 = /* new androidx.appcompat.view.ViewPropertyAnimatorCompatSet(); */ androidx.appcompat.view.ViewPropertyAnimatorCompatSet.<init>(v2);
        // virtual: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.playSequentially -> androidx.appcompat.view.ViewPropertyAnimatorCompatSet
        result = androidx.appcompat.view.ViewPropertyAnimatorCompatSet.playSequentially(v2, v0, v1);
        androidx.appcompat.view.ViewPropertyAnimatorCompatSet.start(v2);
        goto L_00b2;
        if (v9 == null) goto L_009e;
        v0 = v8.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setVisibility(v0, v1);
        v0 = v8.mContextView; // androidx.appcompat.widget.ActionBarContextView
        androidx.appcompat.widget.ActionBarContextView.setVisibility(v0, v3);
        goto L_00b2;
        v0 = v8.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setVisibility(v0, v3);
        v0 = v8.mContextView; // androidx.appcompat.widget.ActionBarContextView
        androidx.appcompat.widget.ActionBarContextView.setVisibility(v0, v2);
        return;
    }

    public boolean invalidateOptionsMenu(android.app.Activity p0) {
        v1 = this;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        if (v0 == null) goto L_0026;
        // interface: androidx.appcompat.widget.DecorToolbar.hasExpandedActionView -> boolean
        result = androidx.appcompat.widget.DecorToolbar.hasExpandedActionView(v0);
        v0 = result;
        if (v0 == null) goto L_0026;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.collapseActionView(v0);
        v0 = 1;
        return v0;
        v0 = 0;
        return v0;
    }

     void postponeEnterTransition(android.app.Activity p0) {
        v2 = this;
        v0 = v2.mDeferredModeDestroyCallback; // androidx.appcompat.view.ActionMode$Callback
        if (v0 == null) goto L_0020;
        v1 = v2.mDeferredDestroyActionMode; // androidx.appcompat.view.ActionMode
        androidx.appcompat.view.ActionMode$Callback.onDestroyActionMode(v0, v1);
        v0 = 0;
        v2.mDeferredDestroyActionMode = v0; // androidx.appcompat.view.ActionMode
        v2.mDeferredModeDestroyCallback = v0; // androidx.appcompat.view.ActionMode$Callback
        return;
    }

    public void requestPermissions(android.app.Activity p0, java.lang.String[] p1, int p2) {
        v3 = this;
        v4 = p0;
        v0 = v3.mLastMenuVisibility; // boolean
        if (v4 != v0) goto L_0012;
        return;
        v3.mLastMenuVisibility = v4; // boolean
        v0 = v3.mMenuVisibilityListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = 0;
        if (v1 >= v0) goto L_0044;
        v2 = v3.mMenuVisibilityListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.appcompat.app.ActionBar$OnMenuVisibilityListener) v0;
        androidx.appcompat.app.ActionBar$OnMenuVisibilityListener.onMenuVisibilityChanged(v2, v4);
        v1 = v1 + 1;
        goto L_0024;
        return;
    }

    public android.view.View requireViewById(android.app.Activity p0, int p1) {
        v5 = this;
        v6 = p0;
        v0 = v5.mCurrentShowAnim; // androidx.appcompat.view.ViewPropertyAnimatorCompatSet
        if (v0 == null) goto L_0016;
        androidx.appcompat.view.ViewPropertyAnimatorCompatSet.cancel(v0);
        v0 = v5.mCurWindowVisibility; // int
        if (v0 != null) goto L_00f4;
        v0 = v5.mShowHideAnimationEnabled; // boolean
        if (v0 != null) goto L_002a;
        if (v6 == null) goto L_00f4;
        v0 = v5.mContainerView; // androidx.appcompat.widget.ActionBarContainer
        v1 = 1.0f; // 0x3f800000
        androidx.appcompat.widget.ActionBarContainer.setAlpha(v0, v1);
        v0 = v5.mContainerView; // androidx.appcompat.widget.ActionBarContainer
        v1 = 1;
        androidx.appcompat.widget.ActionBarContainer.setTransitioning(v0, v1);
        v0 = new androidx.appcompat.view.ViewPropertyAnimatorCompatSet();
        v0 = /* new androidx.appcompat.view.ViewPropertyAnimatorCompatSet(); */ androidx.appcompat.view.ViewPropertyAnimatorCompatSet.<init>(v0);
        v2 = v5.mContainerView; // androidx.appcompat.widget.ActionBarContainer
        // virtual: androidx.appcompat.widget.ActionBarContainer.getHeight -> int
        result = androidx.appcompat.widget.ActionBarContainer.getHeight(v2);
        v2 = result;
        v2 = -v2;
        v2 = (float) v2;
        if (v6 == null) goto L_0080;
        v3 = 2;
        v3 = new int[v3];
        // fill-array-data v3
        v4 = v5.mContainerView; // androidx.appcompat.widget.ActionBarContainer
        androidx.appcompat.widget.ActionBarContainer.getLocationInWindow(v4, v3);
        v1 = v0[v3];
        v1 = (float) v1;
        v2 -= v1;
        v1 = v5.mContainerView; // androidx.appcompat.widget.ActionBarContainer
        // static: androidx.core.view.ViewCompat.animate -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewCompat.animate(v1);
        v1 = result;
        // virtual: androidx.core.view.ViewPropertyAnimatorCompat.translationY -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewPropertyAnimatorCompat.translationY(v1, v2);
        v1 = result;
        v3 = v5.mUpdateListener; // androidx.core.view.ViewPropertyAnimatorUpdateListener
        // virtual: androidx.core.view.ViewPropertyAnimatorCompat.setUpdateListener -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewPropertyAnimatorCompat.setUpdateListener(v1, v3);
        // virtual: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.play -> androidx.appcompat.view.ViewPropertyAnimatorCompatSet
        result = androidx.appcompat.view.ViewPropertyAnimatorCompatSet.play(v0, v1);
        v3 = v5.mContentAnimations; // boolean
        if (v3 == null) goto L_00ca;
        v3 = v5.mContentView; // android.view.View
        if (v3 == null) goto L_00ca;
        // static: androidx.core.view.ViewCompat.animate -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewCompat.animate(v3);
        v3 = result;
        // virtual: androidx.core.view.ViewPropertyAnimatorCompat.translationY -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewPropertyAnimatorCompat.translationY(v3, v2);
        v3 = result;
        // virtual: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.play -> androidx.appcompat.view.ViewPropertyAnimatorCompatSet
        result = androidx.appcompat.view.ViewPropertyAnimatorCompatSet.play(v0, v3);
        v3 = androidx.appcompat.app.WindowDecorActionBar.sHideInterpolator; // static android.view.animation.Interpolator
        // virtual: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.setInterpolator -> androidx.appcompat.view.ViewPropertyAnimatorCompatSet
        result = androidx.appcompat.view.ViewPropertyAnimatorCompatSet.setInterpolator(v0, v3);
        v3 = 250L;
        // virtual: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.setDuration -> androidx.appcompat.view.ViewPropertyAnimatorCompatSet
        result = androidx.appcompat.view.ViewPropertyAnimatorCompatSet.setDuration(v0, v3, v4);
        v3 = v5.mHideListener; // androidx.core.view.ViewPropertyAnimatorListener
        // virtual: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.setListener -> androidx.appcompat.view.ViewPropertyAnimatorCompatSet
        result = androidx.appcompat.view.ViewPropertyAnimatorCompatSet.setListener(v0, v3);
        v5.mCurrentShowAnim = v0; // androidx.appcompat.view.ViewPropertyAnimatorCompatSet
        androidx.appcompat.view.ViewPropertyAnimatorCompatSet.start(v0);
        goto L_0100;
        v0 = v5.mHideListener; // androidx.core.view.ViewPropertyAnimatorListener
        v1 = 0;
        androidx.core.view.ViewPropertyAnimatorListener.onAnimationEnd(v0, v1);
        return;
        v0 = v0;
        v0 = v0;
    }

    public void setEnterSharedElementCallback(android.app.Activity p0, androidx.core.app.SharedElementCallback p1) {
        v6 = this;
        v7 = p0;
        v0 = v6.mCurrentShowAnim; // androidx.appcompat.view.ViewPropertyAnimatorCompatSet
        if (v0 == null) goto L_0016;
        androidx.appcompat.view.ViewPropertyAnimatorCompatSet.cancel(v0);
        v0 = v6.mContainerView; // androidx.appcompat.widget.ActionBarContainer
        v1 = 0;
        androidx.appcompat.widget.ActionBarContainer.setVisibility(v0, v1);
        v0 = v6.mCurWindowVisibility; // int
        v1 = 0;
        if (v0 != null) goto L_0108;
        v0 = v6.mShowHideAnimationEnabled; // boolean
        if (v0 != null) goto L_0038;
        if (v7 == null) goto L_0108;
        v0 = v6.mContainerView; // androidx.appcompat.widget.ActionBarContainer
        androidx.appcompat.widget.ActionBarContainer.setTranslationY(v0, v1);
        v0 = v6.mContainerView; // androidx.appcompat.widget.ActionBarContainer
        // virtual: androidx.appcompat.widget.ActionBarContainer.getHeight -> int
        result = androidx.appcompat.widget.ActionBarContainer.getHeight(v0);
        v0 = result;
        v0 = -v0;
        v0 = (float) v0;
        if (v7 == null) goto L_0076;
        v2 = 2;
        v2 = new int[v2];
        // fill-array-data v2
        v3 = v6.mContainerView; // androidx.appcompat.widget.ActionBarContainer
        androidx.appcompat.widget.ActionBarContainer.getLocationInWindow(v3, v2);
        v3 = 1;
        v3 = v0[v2];
        v3 = (float) v3;
        v0 -= v3;
        v2 = v6.mContainerView; // androidx.appcompat.widget.ActionBarContainer
        androidx.appcompat.widget.ActionBarContainer.setTranslationY(v2, v0);
        v2 = new androidx.appcompat.view.ViewPropertyAnimatorCompatSet();
        v2 = /* new androidx.appcompat.view.ViewPropertyAnimatorCompatSet(); */ androidx.appcompat.view.ViewPropertyAnimatorCompatSet.<init>(v2);
        v3 = v6.mContainerView; // androidx.appcompat.widget.ActionBarContainer
        // static: androidx.core.view.ViewCompat.animate -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewCompat.animate(v3);
        v3 = result;
        // virtual: androidx.core.view.ViewPropertyAnimatorCompat.translationY -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewPropertyAnimatorCompat.translationY(v3, v1);
        v3 = result;
        v4 = v6.mUpdateListener; // androidx.core.view.ViewPropertyAnimatorUpdateListener
        // virtual: androidx.core.view.ViewPropertyAnimatorCompat.setUpdateListener -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewPropertyAnimatorCompat.setUpdateListener(v3, v4);
        // virtual: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.play -> androidx.appcompat.view.ViewPropertyAnimatorCompatSet
        result = androidx.appcompat.view.ViewPropertyAnimatorCompatSet.play(v2, v3);
        v4 = v6.mContentAnimations; // boolean
        if (v4 == null) goto L_00de;
        v4 = v6.mContentView; // android.view.View
        if (v4 == null) goto L_00de;
        android.view.View.setTranslationY(v4, v0);
        v4 = v6.mContentView; // android.view.View
        // static: androidx.core.view.ViewCompat.animate -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewCompat.animate(v4);
        v4 = result;
        // virtual: androidx.core.view.ViewPropertyAnimatorCompat.translationY -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewPropertyAnimatorCompat.translationY(v4, v1);
        v1 = result;
        // virtual: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.play -> androidx.appcompat.view.ViewPropertyAnimatorCompatSet
        result = androidx.appcompat.view.ViewPropertyAnimatorCompatSet.play(v2, v1);
        v1 = androidx.appcompat.app.WindowDecorActionBar.sShowInterpolator; // static android.view.animation.Interpolator
        // virtual: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.setInterpolator -> androidx.appcompat.view.ViewPropertyAnimatorCompatSet
        result = androidx.appcompat.view.ViewPropertyAnimatorCompatSet.setInterpolator(v2, v1);
        v4 = 250L;
        // virtual: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.setDuration -> androidx.appcompat.view.ViewPropertyAnimatorCompatSet
        result = androidx.appcompat.view.ViewPropertyAnimatorCompatSet.setDuration(v2, v4, v5);
        v1 = v6.mShowListener; // androidx.core.view.ViewPropertyAnimatorListener
        // virtual: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.setListener -> androidx.appcompat.view.ViewPropertyAnimatorCompatSet
        result = androidx.appcompat.view.ViewPropertyAnimatorCompatSet.setListener(v2, v1);
        v6.mCurrentShowAnim = v2; // androidx.appcompat.view.ViewPropertyAnimatorCompatSet
        androidx.appcompat.view.ViewPropertyAnimatorCompatSet.start(v2);
        goto L_0142;
        v0 = v6.mContainerView; // androidx.appcompat.widget.ActionBarContainer
        v2 = 1.0f; // 0x3f800000
        androidx.appcompat.widget.ActionBarContainer.setAlpha(v0, v2);
        v0 = v6.mContainerView; // androidx.appcompat.widget.ActionBarContainer
        androidx.appcompat.widget.ActionBarContainer.setTranslationY(v0, v1);
        v0 = v6.mContentAnimations; // boolean
        if (v0 == null) goto L_0136;
        v0 = v6.mContentView; // android.view.View
        if (v0 == null) goto L_0136;
        android.view.View.setTranslationY(v0, v1);
        v0 = v6.mShowListener; // androidx.core.view.ViewPropertyAnimatorListener
        v1 = 0;
        androidx.core.view.ViewPropertyAnimatorListener.onAnimationEnd(v0, v1);
        v0 = v6.mOverlayLayout; // androidx.appcompat.widget.ActionBarOverlayLayout
        if (v0 == null) goto L_0150;
        androidx.core.view.ViewCompat.requestApplyInsets(v0);
        return;
        v0 = v0;
        v0 = v0;
    }

    public void setExitSharedElementCallback(android.app.Activity p0, androidx.core.app.SharedElementCallback p1) {
        v0 = this;
        v1 = p0;
        v0.mContentAnimations = v1; // boolean
        return;
    }

    public boolean shouldShowRequestPermissionRationale(android.app.Activity p0, java.lang.String p1) {
        v1 = this;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getCustomView -> android.view.View
        result = androidx.appcompat.widget.DecorToolbar.getCustomView(v0);
        v0 = result;
        return v0;
    }

    public void startIntentSenderForResult(android.app.Activity p0, android.content.IntentSender p1, int p2, android.content.Intent p3, int p4, int p5, int p6, android.os.Bundle p7) {
        v1 = this;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getDisplayOptions -> int
        result = androidx.appcompat.widget.DecorToolbar.getDisplayOptions(v0);
        v0 = result;
        return v0;
    }

    public void startPostponedEnterTransition(android.app.Activity p0) {
        v1 = this;
        v0 = v1.mContainerView; // androidx.appcompat.widget.ActionBarContainer
        // static: androidx.core.view.ViewCompat.getElevation -> float
        result = androidx.core.view.ViewCompat.getElevation(v0);
        v0 = result;
        return v0;
    }

    public void WindowDecorActionBar() {
        v1 = this;
        v0 = v1.mContainerView; // androidx.appcompat.widget.ActionBarContainer
        // virtual: androidx.appcompat.widget.ActionBarContainer.getHeight -> int
        result = androidx.appcompat.widget.ActionBarContainer.getHeight(v0);
        v0 = result;
        return v0;
    }

    public boolean isLowRamDevice(android.app.ActivityManager p0) {
        v1 = this;
        v0 = v1.mOverlayLayout; // androidx.appcompat.widget.ActionBarOverlayLayout
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.getActionBarHideOffset -> int
        result = androidx.appcompat.widget.ActionBarOverlayLayout.getActionBarHideOffset(v0);
        v0 = result;
        return v0;
    }

    public void WindowDecorActionBar(android.app.ActivityOptions p0) {
        v1 = this;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getNavigationMode -> int
        result = androidx.appcompat.widget.DecorToolbar.getNavigationMode(v0);
        v0 = result;
        switch (v0) { /* packed/sparse-switch */ }
        v0 = 0;
        return v0;
        v0 = v1.mTabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        return v0;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getDropdownItemCount -> int
        result = androidx.appcompat.widget.DecorToolbar.getDropdownItemCount(v0);
        v0 = result;
        return v0;
        v0 = v1;
        v0 = result;
        v0 = v0;
    }

    public android.graphics.Rect getLaunchBounds() {
        v1 = this;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getNavigationMode -> int
        result = androidx.appcompat.widget.DecorToolbar.getNavigationMode(v0);
        v0 = result;
        return v0;
    }

    public void requestUsageTimeReport(android.app.PendingIntent p0) {
        v2 = this;
        v0 = v2.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getNavigationMode -> int
        result = androidx.appcompat.widget.DecorToolbar.getNavigationMode(v0);
        v0 = result;
        v1 = -1;
        switch (v0) { /* packed/sparse-switch */ }
        return v1;
        v0 = v2.mSelectedTab; // androidx.appcompat.app.WindowDecorActionBar$TabImpl
        if (v0 == null) goto L_002a;
        // virtual: androidx.appcompat.app.WindowDecorActionBar$TabImpl.getPosition -> int
        result = androidx.appcompat.app.WindowDecorActionBar$TabImpl.getPosition(v0);
        v1 = result;
        return v1;
        v0 = v2.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getDropdownSelectedPosition -> int
        result = androidx.appcompat.widget.DecorToolbar.getDropdownSelectedPosition(v0);
        v0 = result;
        return v0;
        v0 = v1;
        v0 = exception;
        v0 = v0;
    }

    public androidx.core.app.ActivityOptionsCompat setLaunchBounds(android.graphics.Rect p0) {
        v1 = this;
        v0 = v1.mSelectedTab; // androidx.appcompat.app.WindowDecorActionBar$TabImpl
        return v0;
    }

    public android.os.Bundle toBundle() {
        v1 = this;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getSubtitle -> java.lang.CharSequence
        result = androidx.appcompat.widget.DecorToolbar.getSubtitle(v0);
        v0 = result;
        return v0;
    }

    public void update(androidx.core.app.ActivityOptionsCompat p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mTabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v2);
        v0 = result;
        v0 = (androidx.appcompat.app.ActionBar$Tab) v0;
        return v0;
    }

    static {
        v1 = v5;
        v0 = v1.mTabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        return v0;
    }

    public void WindowDecorActionBar() {
        v5 = this;
        v0 = v5.mThemedContext; // android.content.Context
        if (v0 != null) goto L_0052;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        v1 = v5.mContext; // android.content.Context
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v1);
        v1 = result;
        v2 = androidx.appcompat.R$attr.actionBarWidgetTheme; // static int
        v3 = 1;
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v1, v2, v0, v3);
        v2 = v0.resourceId; // int
        if (v2 == null) goto L_004a;
        v3 = new android.view.ContextThemeWrapper();
        v4 = v5.mContext; // android.content.Context
        v3 = /* new android.view.ContextThemeWrapper(v4, v2); */ android.view.ContextThemeWrapper.<init>(v3, v4, v2);
        v5.mThemedContext = v3; // android.content.Context
        goto L_0052;
        v3 = v5.mContext; // android.content.Context
        v5.mThemedContext = v3; // android.content.Context
        v0 = v5.mThemedContext; // android.content.Context
        return v0;
    }

    public android.graphics.Rect getLaunchBounds() {
        v1 = this;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getTitle -> java.lang.CharSequence
        result = androidx.appcompat.widget.DecorToolbar.getTitle(v0);
        v0 = result;
        return v0;
    }

    public androidx.core.app.ActivityOptionsCompat makeBasic() {
        v1 = this;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.hasIcon -> boolean
        result = androidx.appcompat.widget.DecorToolbar.hasIcon(v0);
        v0 = result;
        return v0;
    }

    public androidx.core.app.ActivityOptionsCompat makeClipRevealAnimation(android.view.View p0, int p1, int p2, int p3, int p4) {
        v1 = this;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.hasLogo -> boolean
        result = androidx.appcompat.widget.DecorToolbar.hasLogo(v0);
        v0 = result;
        return v0;
    }

    public androidx.core.app.ActivityOptionsCompat makeCustomAnimation(android.content.Context p0, int p1, int p2) {
        v1 = this;
        v0 = v1.mHiddenByApp; // boolean
        if (v0 != null) goto L_001a;
        v0 = 1;
        v1.mHiddenByApp = v0; // boolean
        v0 = 0;
        androidx.appcompat.app.WindowDecorActionBar.updateVisibility(v1, v0);
        return;
    }

    public androidx.core.app.ActivityOptionsCompat makeSceneTransitionAnimation(android.app.Activity p0, android.view.View p1, java.lang.String p2) {
        v1 = this;
        v0 = v1.mHiddenBySystem; // boolean
        if (v0 != null) goto L_0018;
        v0 = 1;
        v1.mHiddenBySystem = v0; // boolean
        androidx.appcompat.app.WindowDecorActionBar.updateVisibility(v1, v0);
        return;
    }

    public androidx.core.app.ActivityOptionsCompat makeTaskLaunchBehind() {
        v1 = this;
        v0 = v1.mOverlayLayout; // androidx.appcompat.widget.ActionBarOverlayLayout
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.isHideOnContentScrollEnabled -> boolean
        result = androidx.appcompat.widget.ActionBarOverlayLayout.isHideOnContentScrollEnabled(v0);
        v0 = result;
        return v0;
    }

    public androidx.core.app.ActivityOptionsCompat makeThumbnailScaleUpAnimation(android.view.View p0, android.graphics.Bitmap p1, int p2, int p3) {
        v2 = this;
        // virtual: androidx.appcompat.app.WindowDecorActionBar.getHeight -> int
        result = androidx.appcompat.app.WindowDecorActionBar.getHeight(v2);
        v0 = result;
        v1 = v2.mNowShowing; // boolean
        if (v1 == null) goto L_0028;
        if (v0 == null) goto L_0024;
        // virtual: androidx.appcompat.app.WindowDecorActionBar.getHideOffset -> int
        result = androidx.appcompat.app.WindowDecorActionBar.getHideOffset(v2);
        v1 = result;
        if (v1 >= v0) goto L_0028;
        v1 = 1;
        goto L_002a;
        v1 = 0;
        return v1;
    }

    public void requestUsageTimeReport(android.app.PendingIntent p0) {
        v1 = this;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        if (v0 == null) goto L_001c;
        // interface: androidx.appcompat.widget.DecorToolbar.isTitleTruncated -> boolean
        result = androidx.appcompat.widget.DecorToolbar.isTitleTruncated(v0);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

    public androidx.core.app.ActivityOptionsCompat setLaunchBounds(android.graphics.Rect p0) {
        v1 = this;
        v0 = new androidx.appcompat.app.WindowDecorActionBar$TabImpl();
        v0 = /* new androidx.appcompat.app.WindowDecorActionBar$TabImpl(v1); */ androidx.appcompat.app.WindowDecorActionBar$TabImpl.<init>(v0, v1);
        return v0;
    }

    public android.os.Bundle toBundle() {
        v1 = this;
        v2 = v7;
        v0 = v1.mContext; // android.content.Context
        // static: androidx.appcompat.view.ActionBarPolicy.get -> androidx.appcompat.view.ActionBarPolicy
        result = androidx.appcompat.view.ActionBarPolicy.get(v0);
        v0 = result;
        // virtual: androidx.appcompat.view.ActionBarPolicy.hasEmbeddedTabs -> boolean
        result = androidx.appcompat.view.ActionBarPolicy.hasEmbeddedTabs(v0);
        v0 = result;
        androidx.appcompat.app.WindowDecorActionBar.setHasEmbeddedTabs(v1, v0);
        return;
    }

    public void update(androidx.core.app.ActivityOptionsCompat p0) {
        v1 = this;
        v0 = v1.mCurrentShowAnim; // androidx.appcompat.view.ViewPropertyAnimatorCompatSet
        if (v0 == null) goto L_0018;
        androidx.appcompat.view.ViewPropertyAnimatorCompatSet.cancel(v0);
        v0 = 0;
        v1.mCurrentShowAnim = v0; // androidx.appcompat.view.ViewPropertyAnimatorCompatSet
        return;
    }

    public void WindowDecorActionBar() {
        v0 = this;
        return;
    }

    public void setAlarmClock(android.app.AlarmManager p0, long p1, android.app.PendingIntent p2, android.app.PendingIntent p3) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v0 = v5.mActionMode; // androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl
        v1 = 0;
        if (v0 != null) goto L_0018;
        return v1;
        // virtual: androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl.getMenu -> android.view.Menu
        result = androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl.getMenu(v0);
        v0 = result;
        if (v0 == null) goto L_005e;
        if (v7 == null) goto L_0032;
        // virtual: android.view.KeyEvent.getDeviceId -> int
        result = android.view.KeyEvent.getDeviceId(v7);
        v2 = result;
        goto L_0034;
        v2 = -1;
        // static: android.view.KeyCharacterMap.load -> android.view.KeyCharacterMap
        result = android.view.KeyCharacterMap.load(v2);
        v2 = result;
        // virtual: android.view.KeyCharacterMap.getKeyboardType -> int
        result = android.view.KeyCharacterMap.getKeyboardType(v2);
        v3 = result;
        v4 = 1;
        if (v3 == v4) goto L_004c;
        goto L_004e;
        v4 = 0;
        android.view.Menu.setQwertyMode(v0, v4);
        // interface: android.view.Menu.performShortcut -> boolean
        result = android.view.Menu.performShortcut(v0, v6, v7, v1);
        v1 = result;
        return v1;
        return v1;
    }

    public void setAndAllowWhileIdle(android.app.AlarmManager p0, int p1, long p2, android.app.PendingIntent p3) {
        v0 = this;
        v1 = p0;
        v0.mCurWindowVisibility = v1; // int
        return;
    }

    public void setExact(android.app.AlarmManager p0, int p1, long p2, android.app.PendingIntent p3) {
        v0 = this;
        androidx.appcompat.app.WindowDecorActionBar.cleanupTabs(v0);
        return;
    }

    public void setExactAndAllowWhileIdle(android.app.AlarmManager p0, int p1, long p2, android.app.PendingIntent p3) {
        v1 = this;
        v2 = p0;
        v0 = v1.mMenuVisibilityListeners; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v2);
        return;
    }

    public void WindowDecorActionBar() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.appcompat.app.ActionBar$Tab.getPosition -> int
        result = androidx.appcompat.app.ActionBar$Tab.getPosition(v2);
        v0 = result;
        androidx.appcompat.app.WindowDecorActionBar.removeTabAt(v1, v0);
        return;
    }

    public android.app.Activity instantiateActivity(java.lang.ClassLoader p0, java.lang.String p1, android.content.Intent p2) {
        v6 = this;
        v7 = p0;
        v0 = v6.mTabScrollView; // androidx.appcompat.widget.ScrollingTabContainerView
        if (v0 != null) goto L_0012;
        return;
        v0 = v6.mSelectedTab; // androidx.appcompat.app.WindowDecorActionBar$TabImpl
        if (v0 == null) goto L_0024;
        // virtual: androidx.appcompat.app.WindowDecorActionBar$TabImpl.getPosition -> int
        result = androidx.appcompat.app.WindowDecorActionBar$TabImpl.getPosition(v0);
        v0 = result;
        goto L_0028;
        v0 = v6.mSavedTabPosition; // int
        v1 = v6.mTabScrollView; // androidx.appcompat.widget.ScrollingTabContainerView
        androidx.appcompat.widget.ScrollingTabContainerView.removeTabAt(v1, v7);
        v1 = v6.mTabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v1, v7);
        v1 = result;
        v1 = (androidx.appcompat.app.WindowDecorActionBar$TabImpl) v0;
        if (v1 == null) goto L_004e;
        v2 = -1;
        androidx.appcompat.app.WindowDecorActionBar$TabImpl.setPosition(v1, v2);
        v2 = v6.mTabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        v3 = v7;
        if (v3 >= v2) goto L_007c;
        v4 = v6.mTabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v3);
        v4 = result;
        v4 = (androidx.appcompat.app.WindowDecorActionBar$TabImpl) v0;
        androidx.appcompat.app.WindowDecorActionBar$TabImpl.setPosition(v4, v3);
        v3 = v3 + 1;
        goto L_005c;
        if (v0 != v7) goto L_00b8;
        v3 = v6.mTabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v3);
        v3 = result;
        if (v3 == null) goto L_0094;
        v3 = 0;
        goto L_00b2;
        v3 = v6.mTabs; // java.util.ArrayList
        v4 = 0;
        v5 = v7 + -1;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v4, v5);
        v4 = result;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v4);
        v3 = result;
        v3 = (androidx.appcompat.app.WindowDecorActionBar$TabImpl) v0;
        androidx.appcompat.app.WindowDecorActionBar.selectTab(v6, v3);
        return;
    }

    public android.app.Activity instantiateActivityCompat(java.lang.ClassLoader p0, java.lang.String p1, android.content.Intent p2) {
        v2 = this;
        v0 = v2.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getViewGroup -> android.view.ViewGroup
        result = androidx.appcompat.widget.DecorToolbar.getViewGroup(v0);
        v0 = result;
        if (v0 == null) goto L_002a;
        // virtual: android.view.ViewGroup.hasFocus -> boolean
        result = android.view.ViewGroup.hasFocus(v0);
        v1 = result;
        if (v1 != null) goto L_002a;
        // virtual: android.view.ViewGroup.requestFocus -> boolean
        result = android.view.ViewGroup.requestFocus(v0);
        v1 = 1;
        return v1;
        v1 = 0;
        return v1;
    }

    public android.app.Application instantiateApplication(java.lang.ClassLoader p0, java.lang.String p1) {
        v3 = this;
        v4 = p0;
        // virtual: androidx.appcompat.app.WindowDecorActionBar.getNavigationMode -> int
        result = androidx.appcompat.app.WindowDecorActionBar.getNavigationMode(v3);
        v0 = result;
        v1 = -1;
        v2 = 2;
        if (v0 == v2) goto L_002a;
        if (v4 == null) goto L_0024;
        // virtual: androidx.appcompat.app.ActionBar$Tab.getPosition -> int
        result = androidx.appcompat.app.ActionBar$Tab.getPosition(v4);
        v1 = result;
        v3.mSavedTabPosition = v1; // int
        return;
        v0 = v3.mActivity; // android.app.Activity
        v0 = (v0 instanceof androidx.fragment.app.FragmentActivity) ? 1 : 0;
        if (v0 == null) goto L_0070;
        v0 = v3.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getViewGroup -> android.view.ViewGroup
        result = androidx.appcompat.widget.DecorToolbar.getViewGroup(v0);
        v0 = result;
        // virtual: android.view.ViewGroup.isInEditMode -> boolean
        result = android.view.ViewGroup.isInEditMode(v0);
        v0 = result;
        if (v0 != null) goto L_0070;
        v0 = v3.mActivity; // android.app.Activity
        v0 = (androidx.fragment.app.FragmentActivity) v0;
        // virtual: androidx.fragment.app.FragmentActivity.getSupportFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.FragmentActivity.getSupportFragmentManager(v0);
        v0 = result;
        // virtual: androidx.fragment.app.FragmentManager.beginTransaction -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentManager.beginTransaction(v0);
        v0 = result;
        // virtual: androidx.fragment.app.FragmentTransaction.disallowAddToBackStack -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentTransaction.disallowAddToBackStack(v0);
        v0 = result;
        goto L_0072;
        v0 = 0;
        v2 = v3.mSelectedTab; // androidx.appcompat.app.WindowDecorActionBar$TabImpl
        if (v2 != v4) goto L_00a4;
        if (v2 == null) goto L_00f4;
        // virtual: androidx.appcompat.app.WindowDecorActionBar$TabImpl.getCallback -> androidx.appcompat.app.ActionBar$TabListener
        result = androidx.appcompat.app.WindowDecorActionBar$TabImpl.getCallback(v2);
        v1 = result;
        v2 = v3.mSelectedTab; // androidx.appcompat.app.WindowDecorActionBar$TabImpl
        androidx.appcompat.app.ActionBar$TabListener.onTabReselected(v1, v2, v0);
        v1 = v3.mTabScrollView; // androidx.appcompat.widget.ScrollingTabContainerView
        // virtual: androidx.appcompat.app.ActionBar$Tab.getPosition -> int
        result = androidx.appcompat.app.ActionBar$Tab.getPosition(v4);
        v2 = result;
        androidx.appcompat.widget.ScrollingTabContainerView.animateToTab(v1, v2);
        goto L_00f4;
        v2 = v3.mTabScrollView; // androidx.appcompat.widget.ScrollingTabContainerView
        if (v4 == null) goto L_00b4;
        // virtual: androidx.appcompat.app.ActionBar$Tab.getPosition -> int
        result = androidx.appcompat.app.ActionBar$Tab.getPosition(v4);
        v1 = result;
        androidx.appcompat.widget.ScrollingTabContainerView.setTabSelected(v2, v1);
        v1 = v3.mSelectedTab; // androidx.appcompat.app.WindowDecorActionBar$TabImpl
        if (v1 == null) goto L_00d4;
        // virtual: androidx.appcompat.app.WindowDecorActionBar$TabImpl.getCallback -> androidx.appcompat.app.ActionBar$TabListener
        result = androidx.appcompat.app.WindowDecorActionBar$TabImpl.getCallback(v1);
        v1 = result;
        v2 = v3.mSelectedTab; // androidx.appcompat.app.WindowDecorActionBar$TabImpl
        androidx.appcompat.app.ActionBar$TabListener.onTabUnselected(v1, v2, v0);
        v1 = v4;
        v1 = (androidx.appcompat.app.WindowDecorActionBar$TabImpl) v0;
        v3.mSelectedTab = v1; // androidx.appcompat.app.WindowDecorActionBar$TabImpl
        if (v1 == null) goto L_00f4;
        // virtual: androidx.appcompat.app.WindowDecorActionBar$TabImpl.getCallback -> androidx.appcompat.app.ActionBar$TabListener
        result = androidx.appcompat.app.WindowDecorActionBar$TabImpl.getCallback(v1);
        v1 = result;
        v2 = v3.mSelectedTab; // androidx.appcompat.app.WindowDecorActionBar$TabImpl
        androidx.appcompat.app.ActionBar$TabListener.onTabSelected(v1, v2, v0);
        if (v0 == null) goto L_010a;
        // virtual: androidx.fragment.app.FragmentTransaction.isEmpty -> boolean
        result = androidx.fragment.app.FragmentTransaction.isEmpty(v0);
        v1 = result;
        if (v1 != null) goto L_010a;
        // virtual: androidx.fragment.app.FragmentTransaction.commit -> int
        result = androidx.fragment.app.FragmentTransaction.commit(v0);
        return;
    }

    public android.app.Application instantiateApplicationCompat(java.lang.ClassLoader p0, java.lang.String p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mContainerView; // androidx.appcompat.widget.ActionBarContainer
        androidx.appcompat.widget.ActionBarContainer.setPrimaryBackground(v0, v2);
        return;
    }

    public android.content.ContentProvider instantiateProvider(java.lang.ClassLoader p0, java.lang.String p1) {
        v3 = this;
        v4 = p0;
        // virtual: androidx.appcompat.app.WindowDecorActionBar.getThemedContext -> android.content.Context
        result = androidx.appcompat.app.WindowDecorActionBar.getThemedContext(v3);
        v0 = result;
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v0);
        v0 = result;
        v1 = v3.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getViewGroup -> android.view.ViewGroup
        result = androidx.appcompat.widget.DecorToolbar.getViewGroup(v1);
        v1 = result;
        v2 = 0;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v0, v4, v1, v2);
        v0 = result;
        androidx.appcompat.app.WindowDecorActionBar.setCustomView(v3, v0);
        return;
    }

    public android.content.ContentProvider instantiateProviderCompat(java.lang.ClassLoader p0, java.lang.String p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setCustomView(v0, v2);
        return;
    }

    public android.content.BroadcastReceiver instantiateReceiver(java.lang.ClassLoader p0, java.lang.String p1, android.content.Intent p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        android.view.View.setLayoutParams(v2, v3);
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setCustomView(v0, v2);
        return;
    }

    public android.content.BroadcastReceiver instantiateReceiverCompat(java.lang.ClassLoader p0, java.lang.String p1, android.content.Intent p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDisplayHomeAsUpSet; // boolean
        if (v0 != null) goto L_0016;
        androidx.appcompat.app.WindowDecorActionBar.setDisplayHomeAsUpEnabled(v1, v2);
        return;
    }

    public android.app.Service instantiateService(java.lang.ClassLoader p0, java.lang.String p1, android.content.Intent p2) {
        v2 = this;
        v3 = p0;
        v0 = 4;
        if (v3 == null) goto L_0012;
        v1 = 4;
        goto L_0014;
        v1 = 0;
        androidx.appcompat.app.WindowDecorActionBar.setDisplayOptions(v2, v1, v0);
        return;
    }

    public android.app.Service instantiateServiceCompat(java.lang.ClassLoader p0, java.lang.String p1, android.content.Intent p2) {
        v1 = this;
        v2 = p0;
        v0 = v2 & 4;
        if (v0 == null) goto L_0016;
        v0 = 1;
        v1.mDisplayHomeAsUpSet = v0; // boolean
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setDisplayOptions(v0, v2);
        return;
    }

    static {
        v4 = v10;
        v5 = v11;
        v6 = v12;
        v0 = v4.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getDisplayOptions -> int
        result = androidx.appcompat.widget.DecorToolbar.getDisplayOptions(v0);
        v0 = result;
        v1 = v6 & 4;
        if (v1 == null) goto L_0026;
        v1 = 1;
        v4.mDisplayHomeAsUpSet = v1; // boolean
        v1 = v4.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        v2 = v5 & v6;
        v3 = ~v6;
        v3 &= v0;
        v2 |= v3;
        androidx.appcompat.widget.DecorToolbar.setDisplayOptions(v1, v2);
        return;
    }

    public void WindowDecorActionBar() {
        v2 = this;
        v3 = v8;
        v0 = 16;
        if (v3 == null) goto L_0016;
        v1 = 16;
        goto L_0018;
        v1 = 0;
        androidx.appcompat.app.WindowDecorActionBar.setDisplayOptions(v2, v1, v0);
        return;
    }

    public boolean hasStartedFromLauncher(android.content.Context p0) {
        v2 = this;
        v3 = p0;
        v0 = 2;
        if (v3 == null) goto L_0012;
        v1 = 2;
        goto L_0014;
        v1 = 0;
        androidx.appcompat.app.WindowDecorActionBar.setDisplayOptions(v2, v1, v0);
        return;
    }

    public void onActivityCreate(android.app.Activity p0) {
        v2 = this;
        v3 = p0;
        v0 = 8;
        if (v3 == null) goto L_0016;
        v1 = 8;
        goto L_0018;
        v1 = 0;
        androidx.appcompat.app.WindowDecorActionBar.setDisplayOptions(v2, v1, v0);
        return;
    }

    public void WindowDecorActionBar() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        androidx.appcompat.app.WindowDecorActionBar.setDisplayOptions(v1, v2, v0);
        return;
    }

    public int noteOp(android.content.Context p0, java.lang.String p1, int p2, java.lang.String p3) {
        v1 = this;
        v2 = p0;
        v0 = v1.mContainerView; // androidx.appcompat.widget.ActionBarContainer
        androidx.core.view.ViewCompat.setElevation(v0, v2);
        return;
    }

    public int noteProxyOp(android.content.Context p0, java.lang.String p1, java.lang.String p2) {
        v2 = this;
        v3 = p0;
        if (v3 == null) goto L_0030;
        v0 = v2.mOverlayLayout; // androidx.appcompat.widget.ActionBarOverlayLayout
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.isInOverlayMode -> boolean
        result = androidx.appcompat.widget.ActionBarOverlayLayout.isInOverlayMode(v0);
        v0 = result;
        if (v0 == null) goto L_001e;
        goto L_0030;
        v0 = new java.lang.IllegalStateException();
        v1 = "Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to set a non-zero hide offset";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        v0 = v2.mOverlayLayout; // androidx.appcompat.widget.ActionBarOverlayLayout
        androidx.appcompat.widget.ActionBarOverlayLayout.setActionBarHideOffset(v0, v3);
        return;
    }

    public int noteProxyOpNoThrow(android.content.Context p0, java.lang.String p1, java.lang.String p2) {
        v2 = this;
        v3 = p0;
        if (v3 == null) goto L_0030;
        v0 = v2.mOverlayLayout; // androidx.appcompat.widget.ActionBarOverlayLayout
        // virtual: androidx.appcompat.widget.ActionBarOverlayLayout.isInOverlayMode -> boolean
        result = androidx.appcompat.widget.ActionBarOverlayLayout.isInOverlayMode(v0);
        v0 = result;
        if (v0 == null) goto L_001e;
        goto L_0030;
        v0 = new java.lang.IllegalStateException();
        v1 = "Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        v2.mHideOnContentScroll = v3; // boolean
        v0 = v2.mOverlayLayout; // androidx.appcompat.widget.ActionBarOverlayLayout
        androidx.appcompat.widget.ActionBarOverlayLayout.setHideOnContentScrollEnabled(v0, v3);
        return;
    }

    public java.lang.String permissionToOp(java.lang.String p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setNavigationContentDescription(v0, v2);
        return;
    }

    static {
        v1 = v6;
        v2 = v7;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setNavigationContentDescription(v0, v2);
        return;
    }

    public void WindowDecorActionBar() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setNavigationIcon(v0, v2);
        return;
    }

    public android.os.IBinder getBinder(android.os.Bundle p0, java.lang.String p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setNavigationIcon(v0, v2);
        return;
    }

    public void putBinder(android.os.Bundle p0, java.lang.String p1, android.os.IBinder p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setHomeButtonEnabled(v0, v2);
        return;
    }

    public void WindowDecorActionBar() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setIcon(v0, v2);
        return;
    }

    public android.os.IBinder getBinder(android.os.Bundle p0, java.lang.String p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setIcon(v0, v2);
        return;
    }

    public void putBinder(android.os.Bundle p0, java.lang.String p1, android.os.IBinder p2) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = v2.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        v1 = new androidx.appcompat.app.NavItemSelectedListener();
        v1 = /* new androidx.appcompat.app.NavItemSelectedListener(v4); */ androidx.appcompat.app.NavItemSelectedListener.<init>(v1, v4);
        androidx.appcompat.widget.DecorToolbar.setDropdownParams(v0, v3, v1);
        return;
    }

    public void WindowDecorActionBar() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setLogo(v0, v2);
        return;
    }

    public void WindowDecorActionBar() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setLogo(v0, v2);
        return;
    }

    public boolean dispatchKeyEvent(android.view.KeyEvent p0) {
        v6 = this;
        v7 = p0;
        v0 = v6.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getNavigationMode -> int
        result = androidx.appcompat.widget.DecorToolbar.getNavigationMode(v0);
        v0 = result;
        switch (v0) { /* packed/sparse-switch */ }
        goto L_003e;
        // virtual: androidx.appcompat.app.WindowDecorActionBar.getSelectedNavigationIndex -> int
        result = androidx.appcompat.app.WindowDecorActionBar.getSelectedNavigationIndex(v6);
        v1 = result;
        v6.mSavedTabPosition = v1; // int
        v1 = 0;
        androidx.appcompat.app.WindowDecorActionBar.selectTab(v6, v1);
        v1 = v6.mTabScrollView; // androidx.appcompat.widget.ScrollingTabContainerView
        v2 = 8;
        androidx.appcompat.widget.ScrollingTabContainerView.setVisibility(v1, v2);
        if (v0 == v7) goto L_0058;
        v1 = v6.mHasEmbeddedTabs; // boolean
        if (v1 != null) goto L_0058;
        v1 = v6.mOverlayLayout; // androidx.appcompat.widget.ActionBarOverlayLayout
        if (v1 == null) goto L_0058;
        androidx.core.view.ViewCompat.requestApplyInsets(v1);
        v1 = v6.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setNavigationMode(v1, v7);
        v1 = 0;
        switch (v7) { /* packed/sparse-switch */ }
        goto L_0090;
        androidx.appcompat.app.WindowDecorActionBar.ensureTabsExist(v6);
        v2 = v6.mTabScrollView; // androidx.appcompat.widget.ScrollingTabContainerView
        androidx.appcompat.widget.ScrollingTabContainerView.setVisibility(v2, v1);
        v2 = v6.mSavedTabPosition; // int
        v3 = -1;
        if (v2 == v3) goto L_0090;
        androidx.appcompat.app.WindowDecorActionBar.setSelectedNavigationItem(v6, v2);
        v6.mSavedTabPosition = v3; // int
        v2 = v6.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        v3 = 1;
        v4 = 2;
        if (v7 != v4) goto L_00a8;
        v5 = v6.mHasEmbeddedTabs; // boolean
        if (v5 != null) goto L_00a8;
        v5 = 1;
        goto L_00aa;
        v5 = 0;
        androidx.appcompat.widget.DecorToolbar.setCollapsible(v2, v5);
        v2 = v6.mOverlayLayout; // androidx.appcompat.widget.ActionBarOverlayLayout
        if (v7 != v4) goto L_00c2;
        v4 = v6.mHasEmbeddedTabs; // boolean
        if (v4 != null) goto L_00c2;
        v1 = 1;
        androidx.appcompat.widget.ActionBarOverlayLayout.setHasNonEmbeddedTabs(v2, v1);
        return;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
    }

    public boolean dispatchKeyShortcutEvent(android.view.KeyEvent p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        // interface: androidx.appcompat.widget.DecorToolbar.getNavigationMode -> int
        result = androidx.appcompat.widget.DecorToolbar.getNavigationMode(v0);
        v0 = result;
        switch (v0) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalStateException();
        v1 = "setSelectedNavigationIndex not valid for current navigation mode";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        v0 = v2.mTabs; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v3);
        v0 = result;
        v0 = (androidx.appcompat.app.ActionBar$Tab) v0;
        androidx.appcompat.app.WindowDecorActionBar.selectTab(v2, v0);
        goto L_0050;
        v0 = v2.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setDropdownSelectedPosition(v0, v3);
        return;
        v0 = v1;
        v0 = 2251799814471680L;
    }

    public void dump(java.lang.String p0, java.io.FileDescriptor p1, java.io.PrintWriter p2, java.lang.String[] p3) {
        v1 = this;
        v2 = p0;
        v1.mShowHideAnimationEnabled = v2; // boolean
        if (v2 != null) goto L_001e;
        v0 = v1.mCurrentShowAnim; // androidx.appcompat.view.ViewPropertyAnimatorCompatSet
        if (v0 == null) goto L_001e;
        androidx.appcompat.view.ViewPropertyAnimatorCompatSet.cancel(v0);
        return;
    }

    public androidx.core.app.ComponentActivity$ExtraData getExtraData(java.lang.Class p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public androidx.lifecycle.Lifecycle getLifecycle() {
        v1 = this;
        v2 = v7;
        v0 = v1.mContainerView; // androidx.appcompat.widget.ActionBarContainer
        androidx.appcompat.widget.ActionBarContainer.setStackedBackground(v0, v2);
        return;
    }

    public android.view.Window getWindow() {
        v1 = this;
        v2 = v7;
        v0 = v1.mContext; // android.content.Context
        // virtual: android.content.Context.getString -> java.lang.String
        result = android.content.Context.getString(v0, v2);
        v0 = result;
        androidx.appcompat.app.WindowDecorActionBar.setSubtitle(v1, v0);
        return;
    }

    public void onActivityResult(int p0, int p1, android.content.Intent p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setSubtitle(v0, v2);
        return;
    }

    public void onBackPressed() {
        v1 = this;
        v2 = v7;
        v0 = v1.mContext; // android.content.Context
        // virtual: android.content.Context.getString -> java.lang.String
        result = android.content.Context.getString(v0, v2);
        v0 = result;
        androidx.appcompat.app.WindowDecorActionBar.setTitle(v1, v0);
        return;
    }

    public void onConfigurationChanged(android.content.res.Configuration p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setTitle(v0, v2);
        return;
    }

    public void onCreate(android.os.Bundle p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDecorToolbar; // androidx.appcompat.widget.DecorToolbar
        androidx.appcompat.widget.DecorToolbar.setWindowTitle(v0, v2);
        return;
    }

    public android.view.View onCreateView(android.view.View p0, java.lang.String p1, android.content.Context p2, android.util.AttributeSet p3) {
        v1 = this;
        v0 = v1.mHiddenByApp; // boolean
        if (v0 == null) goto L_0018;
        v0 = 0;
        v1.mHiddenByApp = v0; // boolean
        androidx.appcompat.app.WindowDecorActionBar.updateVisibility(v1, v0);
        return;
    }

    public void onDestroy() {
        v1 = this;
        v0 = v1.mHiddenBySystem; // boolean
        if (v0 == null) goto L_001a;
        v0 = 0;
        v1.mHiddenBySystem = v0; // boolean
        v0 = 1;
        androidx.appcompat.app.WindowDecorActionBar.updateVisibility(v1, v0);
        return;
    }

    public void onLowMemory() {
        v3 = this;
        v4 = v9;
        v0 = v3.mActionMode; // androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl
        if (v0 == null) goto L_0016;
        androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl.finish(v0);
        v0 = v3.mOverlayLayout; // androidx.appcompat.widget.ActionBarOverlayLayout
        v1 = 0;
        androidx.appcompat.widget.ActionBarOverlayLayout.setHideOnContentScrollEnabled(v0, v1);
        v0 = v3.mContextView; // androidx.appcompat.widget.ActionBarContextView
        androidx.appcompat.widget.ActionBarContextView.killMode(v0);
        v0 = new androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl();
        v1 = v3.mContextView; // androidx.appcompat.widget.ActionBarContextView
        // virtual: androidx.appcompat.widget.ActionBarContextView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActionBarContextView.getContext(v1);
        v1 = result;
        v0 = /* new androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl(v3, v1, v4); */ androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl.<init>(v0, v3, v1, v4);
        // virtual: androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl.dispatchOnCreate -> boolean
        result = androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl.dispatchOnCreate(v0);
        v1 = result;
        if (v1 == null) goto L_007a;
        v3.mActionMode = v0; // androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl
        androidx.appcompat.app.WindowDecorActionBar$ActionModeImpl.invalidate(v0);
        v1 = v3.mContextView; // androidx.appcompat.widget.ActionBarContextView
        androidx.appcompat.widget.ActionBarContextView.initForMode(v1, v0);
        v1 = 1;
        androidx.appcompat.app.WindowDecorActionBar.animateToMode(v3, v1);
        v1 = v3.mContextView; // androidx.appcompat.widget.ActionBarContextView
        v2 = 32;
        androidx.appcompat.widget.ActionBarContextView.sendAccessibilityEvent(v1, v2);
        return v0;
        v1 = 0;
        return v1;
    }

}
