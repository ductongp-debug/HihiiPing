package androidx.appcompat.app;

// Decompiled from: Landroidx/appcompat/app/AppCompatDelegateImpl;
 class AppCompatDelegateImpl extends androidx.appcompat.app.AppCompatDelegate implements androidx.appcompat.view.menu.MenuBuilder$Callback, android.view.LayoutInflater$Factory2 {

    // --- Static Fields ---
    private static final boolean DEBUG;
    static java.lang.String EXCEPTION_HANDLER_MESSAGE_SUFFIX;
    private static final boolean IS_PRE_LOLLIPOP;
    private static java.lang.String KEY_LOCAL_NIGHT_MODE;
    private static boolean sInstalledExceptionHandler;
    private static final int[] sWindowBackgroundStyleable;

    // --- Instance Fields ---
     androidx.appcompat.app.ActionBar mActionBar;
    private androidx.appcompat.app.AppCompatDelegateImpl$ActionMenuPresenterCallback mActionMenuPresenterCallback;
     androidx.appcompat.view.ActionMode mActionMode;
     android.widget.PopupWindow mActionModePopup;
     androidx.appcompat.widget.ActionBarContextView mActionModeView;
    final androidx.appcompat.app.AppCompatCallback mAppCompatCallback;
    private androidx.appcompat.app.AppCompatViewInflater mAppCompatViewInflater;
    final android.view.Window$Callback mAppCompatWindowCallback;
    private boolean mApplyDayNightCalled;
    private androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager mAutoNightModeManager;
    private boolean mClosingActionMenu;
    final android.content.Context mContext;
    private androidx.appcompat.widget.DecorContentParent mDecorContentParent;
    private boolean mEnableDefaultActionBarUp;
     androidx.core.view.ViewPropertyAnimatorCompat mFadeAnim;
    private boolean mFeatureIndeterminateProgress;
    private boolean mFeatureProgress;
    private boolean mHandleNativeActionModes;
     boolean mHasActionBar;
     int mInvalidatePanelMenuFeatures;
     boolean mInvalidatePanelMenuPosted;
    private final java.lang.Runnable mInvalidatePanelMenuRunnable;
     boolean mIsDestroyed;
     boolean mIsFloating;
    private int mLocalNightMode;
    private boolean mLongPressBackDown;
     android.view.MenuInflater mMenuInflater;
    final android.view.Window$Callback mOriginalWindowCallback;
     boolean mOverlayActionBar;
     boolean mOverlayActionMode;
    private androidx.appcompat.app.AppCompatDelegateImpl$PanelMenuPresenterCallback mPanelMenuPresenterCallback;
    private androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState[] mPanels;
    private androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState mPreparedPanel;
     java.lang.Runnable mShowActionModePopup;
    private android.view.View mStatusGuard;
    private android.view.ViewGroup mSubDecor;
    private boolean mSubDecorInstalled;
    private android.graphics.Rect mTempRect1;
    private android.graphics.Rect mTempRect2;
    private java.lang.CharSequence mTitle;
    private android.widget.TextView mTitleView;
    final android.view.Window mWindow;
     boolean mWindowNoTitle;

    static {
        v0 = ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.";
        androidx.appcompat.app.AppCompatDelegateImpl.EXCEPTION_HANDLER_MESSAGE_SUFFIX = v0; // static java.lang.String
        v0 = "appcompat:local_night_mode";
        androidx.appcompat.app.AppCompatDelegateImpl.KEY_LOCAL_NIGHT_MODE = v0; // static java.lang.String
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 0;
        v2 = 1;
        v3 = 21;
        if (v0 >= v3) goto L_0028;
        v0 = 1;
        goto L_002a;
        v0 = 0;
        androidx.appcompat.app.AppCompatDelegateImpl.IS_PRE_LOLLIPOP = v0; // static boolean
        v3 = new int[v2];
        v4 = 16842836;
        v0[v3] = v4;
        androidx.appcompat.app.AppCompatDelegateImpl.sWindowBackgroundStyleable = v3; // static int[]
        if (v0 == null) goto L_0068;
        v0 = androidx.appcompat.app.AppCompatDelegateImpl.sInstalledExceptionHandler; // static boolean
        if (v0 != null) goto L_0068;
        // static: java.lang.Thread.getDefaultUncaughtExceptionHandler -> java.lang.Thread$UncaughtExceptionHandler
        result = java.lang.Thread.getDefaultUncaughtExceptionHandler();
        v0 = result;
        v1 = new androidx.appcompat.app.AppCompatDelegateImpl$1();
        v1 = /* new androidx.appcompat.app.AppCompatDelegateImpl$1(v0); */ androidx.appcompat.app.AppCompatDelegateImpl$1.<init>(v1, v0);
        java.lang.Thread.setDefaultUncaughtExceptionHandler(v1);
        androidx.appcompat.app.AppCompatDelegateImpl.sInstalledExceptionHandler = v2; // static boolean
        return;
    }

     void AppCompatDelegateImpl(android.content.Context p0, android.view.Window p1, androidx.appcompat.app.AppCompatCallback p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v3 = /* new androidx.appcompat.app.AppCompatDelegate(); */ androidx.appcompat.app.AppCompatDelegate.<init>(v3);
        v0 = 0;
        v3.mFadeAnim = v0; // androidx.core.view.ViewPropertyAnimatorCompat
        v1 = 1;
        v3.mHandleNativeActionModes = v1; // boolean
        v1 = -100;
        v3.mLocalNightMode = v1; // int
        v1 = new androidx.appcompat.app.AppCompatDelegateImpl$2();
        v1 = /* new androidx.appcompat.app.AppCompatDelegateImpl$2(v3); */ androidx.appcompat.app.AppCompatDelegateImpl$2.<init>(v1, v3);
        v3.mInvalidatePanelMenuRunnable = v1; // java.lang.Runnable
        v3.mContext = v4; // android.content.Context
        v3.mWindow = v5; // android.view.Window
        v3.mAppCompatCallback = v6; // androidx.appcompat.app.AppCompatCallback
        // virtual: android.view.Window.getCallback -> android.view.Window$Callback
        result = android.view.Window.getCallback(v5);
        v1 = result;
        v3.mOriginalWindowCallback = v1; // android.view.Window$Callback
        v2 = (v1 instanceof androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback) ? 1 : 0;
        if (v2 != null) goto L_0094;
        v2 = new androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback();
        v2 = /* new androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback(v3, v1); */ androidx.appcompat.app.AppCompatDelegateImpl$AppCompatWindowCallback.<init>(v2, v3, v1);
        v3.mAppCompatWindowCallback = v2; // android.view.Window$Callback
        android.view.Window.setCallback(v5, v2);
        v1 = androidx.appcompat.app.AppCompatDelegateImpl.sWindowBackgroundStyleable; // static int[]
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v4, v0, v1);
        v0 = result;
        v1 = 0;
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawableIfKnown -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawableIfKnown(v0, v1);
        v1 = result;
        if (v1 == null) goto L_008c;
        android.view.Window.setBackgroundDrawable(v5, v1);
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "AppCompat has already installed itself into the Window";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    private void applyFixedSizeWindow() {
        v6 = this;
        v0 = v6.mSubDecor; // android.view.ViewGroup
        v1 = 16908290;
        // virtual: android.view.ViewGroup.findViewById -> android.view.View
        result = android.view.ViewGroup.findViewById(v0, v1);
        v0 = result;
        v0 = (androidx.appcompat.widget.ContentFrameLayout) v0;
        v1 = v6.mWindow; // android.view.Window
        // virtual: android.view.Window.getDecorView -> android.view.View
        result = android.view.Window.getDecorView(v1);
        v1 = result;
        // virtual: android.view.View.getPaddingLeft -> int
        result = android.view.View.getPaddingLeft(v1);
        v2 = result;
        // virtual: android.view.View.getPaddingTop -> int
        result = android.view.View.getPaddingTop(v1);
        v3 = result;
        // virtual: android.view.View.getPaddingRight -> int
        result = android.view.View.getPaddingRight(v1);
        v4 = result;
        // virtual: android.view.View.getPaddingBottom -> int
        result = android.view.View.getPaddingBottom(v1);
        v5 = result;
        androidx.appcompat.widget.ContentFrameLayout.setDecorPadding(v0, v2, v3, v4, v5);
        v2 = v6.mContext; // android.content.Context
        v3 = androidx.appcompat.R$styleable.AppCompatTheme; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v2, v3);
        v2 = result;
        v3 = androidx.appcompat.R$styleable.AppCompatTheme_windowMinWidthMajor; // static int
        // virtual: androidx.appcompat.widget.ContentFrameLayout.getMinWidthMajor -> android.util.TypedValue
        result = androidx.appcompat.widget.ContentFrameLayout.getMinWidthMajor(v0);
        v4 = result;
        // virtual: android.content.res.TypedArray.getValue -> boolean
        result = android.content.res.TypedArray.getValue(v2, v3, v4);
        v3 = androidx.appcompat.R$styleable.AppCompatTheme_windowMinWidthMinor; // static int
        // virtual: androidx.appcompat.widget.ContentFrameLayout.getMinWidthMinor -> android.util.TypedValue
        result = androidx.appcompat.widget.ContentFrameLayout.getMinWidthMinor(v0);
        v4 = result;
        // virtual: android.content.res.TypedArray.getValue -> boolean
        result = android.content.res.TypedArray.getValue(v2, v3, v4);
        v3 = androidx.appcompat.R$styleable.AppCompatTheme_windowFixedWidthMajor; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v2, v3);
        v3 = result;
        if (v3 == null) goto L_00a2;
        v3 = androidx.appcompat.R$styleable.AppCompatTheme_windowFixedWidthMajor; // static int
        // virtual: androidx.appcompat.widget.ContentFrameLayout.getFixedWidthMajor -> android.util.TypedValue
        result = androidx.appcompat.widget.ContentFrameLayout.getFixedWidthMajor(v0);
        v4 = result;
        // virtual: android.content.res.TypedArray.getValue -> boolean
        result = android.content.res.TypedArray.getValue(v2, v3, v4);
        v3 = androidx.appcompat.R$styleable.AppCompatTheme_windowFixedWidthMinor; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v2, v3);
        v3 = result;
        if (v3 == null) goto L_00c4;
        v3 = androidx.appcompat.R$styleable.AppCompatTheme_windowFixedWidthMinor; // static int
        // virtual: androidx.appcompat.widget.ContentFrameLayout.getFixedWidthMinor -> android.util.TypedValue
        result = androidx.appcompat.widget.ContentFrameLayout.getFixedWidthMinor(v0);
        v4 = result;
        // virtual: android.content.res.TypedArray.getValue -> boolean
        result = android.content.res.TypedArray.getValue(v2, v3, v4);
        v3 = androidx.appcompat.R$styleable.AppCompatTheme_windowFixedHeightMajor; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v2, v3);
        v3 = result;
        if (v3 == null) goto L_00e6;
        v3 = androidx.appcompat.R$styleable.AppCompatTheme_windowFixedHeightMajor; // static int
        // virtual: androidx.appcompat.widget.ContentFrameLayout.getFixedHeightMajor -> android.util.TypedValue
        result = androidx.appcompat.widget.ContentFrameLayout.getFixedHeightMajor(v0);
        v4 = result;
        // virtual: android.content.res.TypedArray.getValue -> boolean
        result = android.content.res.TypedArray.getValue(v2, v3, v4);
        v3 = androidx.appcompat.R$styleable.AppCompatTheme_windowFixedHeightMinor; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v2, v3);
        v3 = result;
        if (v3 == null) goto L_0108;
        v3 = androidx.appcompat.R$styleable.AppCompatTheme_windowFixedHeightMinor; // static int
        // virtual: androidx.appcompat.widget.ContentFrameLayout.getFixedHeightMinor -> android.util.TypedValue
        result = androidx.appcompat.widget.ContentFrameLayout.getFixedHeightMinor(v0);
        v4 = result;
        // virtual: android.content.res.TypedArray.getValue -> boolean
        result = android.content.res.TypedArray.getValue(v2, v3, v4);
        android.content.res.TypedArray.recycle(v2);
        androidx.appcompat.widget.ContentFrameLayout.requestLayout(v0);
        return;
    }

    private android.view.ViewGroup createSubDecor() {
        v10 = this;
        v0 = v10.mContext; // android.content.Context
        v1 = androidx.appcompat.R$styleable.AppCompatTheme; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v0, v1);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.AppCompatTheme_windowActionBar; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v0, v1);
        v1 = result;
        if (v1 == null) goto L_0356;
        v1 = androidx.appcompat.R$styleable.AppCompatTheme_windowNoTitle; // static int
        v2 = 0;
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v0, v1, v2);
        v1 = result;
        v3 = 1;
        if (v1 == null) goto L_0040;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.requestWindowFeature -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.requestWindowFeature(v10, v3);
        goto L_005a;
        v1 = androidx.appcompat.R$styleable.AppCompatTheme_windowActionBar; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v0, v1, v2);
        v1 = result;
        if (v1 == null) goto L_005a;
        v1 = 108;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.requestWindowFeature -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.requestWindowFeature(v10, v1);
        v1 = androidx.appcompat.R$styleable.AppCompatTheme_windowActionBarOverlay; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v0, v1, v2);
        v1 = result;
        v4 = 109;
        if (v1 == null) goto L_0074;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.requestWindowFeature -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.requestWindowFeature(v10, v4);
        v1 = androidx.appcompat.R$styleable.AppCompatTheme_windowActionModeOverlay; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v0, v1, v2);
        v1 = result;
        if (v1 == null) goto L_008e;
        v1 = 10;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.requestWindowFeature -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.requestWindowFeature(v10, v1);
        v1 = androidx.appcompat.R$styleable.AppCompatTheme_android_windowIsFloating; // static int
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v0, v1, v2);
        v1 = result;
        v10.mIsFloating = v1; // boolean
        android.content.res.TypedArray.recycle(v0);
        v1 = v10.mWindow; // android.view.Window
        // virtual: android.view.Window.getDecorView -> android.view.View
        result = android.view.Window.getDecorView(v1);
        v1 = v10.mContext; // android.content.Context
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v1);
        v1 = result;
        v5 = 0;
        v6 = v10.mWindowNoTitle; // boolean
        v7 = 0;
        if (v6 != null) goto L_01ac;
        v6 = v10.mIsFloating; // boolean
        if (v6 == null) goto L_00ec;
        v3 = androidx.appcompat.R$layout.abc_dialog_title_material; // static int
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v1, v3, v7);
        v3 = result;
        v5 = v3;
        v5 = (android.view.ViewGroup) v0;
        v10.mOverlayActionBar = v2; // boolean
        v10.mHasActionBar = v2; // boolean
        goto L_020e;
        v6 = v10.mHasActionBar; // boolean
        if (v6 == null) goto L_020e;
        v6 = new android.util.TypedValue();
        v6 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v6);
        v8 = v10.mContext; // android.content.Context
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v8);
        v8 = result;
        v9 = androidx.appcompat.R$attr.actionBarTheme; // static int
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v8, v9, v6, v3);
        v3 = v6.resourceId; // int
        if (v3 == null) goto L_0130;
        v3 = new androidx.appcompat.view.ContextThemeWrapper();
        v8 = v10.mContext; // android.content.Context
        v9 = v6.resourceId; // int
        v3 = /* new androidx.appcompat.view.ContextThemeWrapper(v8, v9); */ androidx.appcompat.view.ContextThemeWrapper.<init>(v3, v8, v9);
        goto L_0134;
        v3 = v10.mContext; // android.content.Context
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v3);
        v8 = result;
        v9 = androidx.appcompat.R$layout.abc_screen_toolbar; // static int
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v8, v9, v7);
        v8 = result;
        v5 = v8;
        v5 = (android.view.ViewGroup) v0;
        v8 = androidx.appcompat.R$id.decor_content_parent; // static int
        // virtual: android.view.ViewGroup.findViewById -> android.view.View
        result = android.view.ViewGroup.findViewById(v5, v8);
        v8 = result;
        v8 = (androidx.appcompat.widget.DecorContentParent) v0;
        v10.mDecorContentParent = v8; // androidx.appcompat.widget.DecorContentParent
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getWindowCallback -> android.view.Window$Callback
        result = androidx.appcompat.app.AppCompatDelegateImpl.getWindowCallback(v10);
        v9 = result;
        androidx.appcompat.widget.DecorContentParent.setWindowCallback(v8, v9);
        v8 = v10.mOverlayActionBar; // boolean
        if (v8 == null) goto L_0182;
        v8 = v10.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        androidx.appcompat.widget.DecorContentParent.initFeature(v8, v4);
        v4 = v10.mFeatureProgress; // boolean
        if (v4 == null) goto L_0196;
        v4 = v10.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        v8 = 2;
        androidx.appcompat.widget.DecorContentParent.initFeature(v4, v8);
        v4 = v10.mFeatureIndeterminateProgress; // boolean
        if (v4 == null) goto L_01aa;
        v4 = v10.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        v8 = 5;
        androidx.appcompat.widget.DecorContentParent.initFeature(v4, v8);
        goto L_020e;
        v3 = v10.mOverlayActionMode; // boolean
        if (v3 == null) goto L_01c8;
        v3 = androidx.appcompat.R$layout.abc_screen_simple_overlay_action_mode; // static int
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v1, v3, v7);
        v3 = result;
        v3 = (android.view.ViewGroup) v0;
        v5 = v3;
        goto L_01da;
        v3 = androidx.appcompat.R$layout.abc_screen_simple; // static int
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v1, v3, v7);
        v3 = result;
        v3 = (android.view.ViewGroup) v0;
        v5 = v3;
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        v4 = 21;
        if (v3 < v4) goto L_01f8;
        v3 = new androidx.appcompat.app.AppCompatDelegateImpl$3();
        v3 = /* new androidx.appcompat.app.AppCompatDelegateImpl$3(v10); */ androidx.appcompat.app.AppCompatDelegateImpl$3.<init>(v3, v10);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(v5, v3);
        goto L_020e;
        v3 = v5;
        v3 = (androidx.appcompat.widget.FitWindowsViewGroup) v0;
        v4 = new androidx.appcompat.app.AppCompatDelegateImpl$4();
        v4 = /* new androidx.appcompat.app.AppCompatDelegateImpl$4(v10); */ androidx.appcompat.app.AppCompatDelegateImpl$4.<init>(v4, v10);
        androidx.appcompat.widget.FitWindowsViewGroup.setOnFitSystemWindowsListener(v3, v4);
        if (v5 == null) goto L_02be;
        v3 = v10.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        if (v3 != null) goto L_022e;
        v3 = androidx.appcompat.R$id.title; // static int
        // virtual: android.view.ViewGroup.findViewById -> android.view.View
        result = android.view.ViewGroup.findViewById(v5, v3);
        v3 = result;
        v3 = (android.widget.TextView) v0;
        v10.mTitleView = v3; // android.widget.TextView
        androidx.appcompat.widget.ViewUtils.makeOptionalFitsSystemWindows(v5);
        v3 = androidx.appcompat.R$id.action_bar_activity_content; // static int
        // virtual: android.view.ViewGroup.findViewById -> android.view.View
        result = android.view.ViewGroup.findViewById(v5, v3);
        v3 = result;
        v3 = (androidx.appcompat.widget.ContentFrameLayout) v0;
        v4 = v10.mWindow; // android.view.Window
        v6 = 16908290;
        // virtual: android.view.Window.findViewById -> android.view.View
        result = android.view.Window.findViewById(v4, v6);
        v4 = result;
        v4 = (android.view.ViewGroup) v0;
        if (v4 == null) goto L_02a2;
        // virtual: android.view.ViewGroup.getChildCount -> int
        result = android.view.ViewGroup.getChildCount(v4);
        v8 = result;
        if (v8 <= 0) goto L_0280;
        // virtual: android.view.ViewGroup.getChildAt -> android.view.View
        result = android.view.ViewGroup.getChildAt(v4, v2);
        v8 = result;
        android.view.ViewGroup.removeViewAt(v4, v2);
        androidx.appcompat.widget.ContentFrameLayout.addView(v3, v8);
        goto L_025e;
        v2 = -1;
        android.view.ViewGroup.setId(v4, v2);
        androidx.appcompat.widget.ContentFrameLayout.setId(v3, v6);
        v2 = (v4 instanceof android.widget.FrameLayout) ? 1 : 0;
        if (v2 == null) goto L_02a2;
        v2 = v4;
        v2 = (android.widget.FrameLayout) v0;
        android.widget.FrameLayout.setForeground(v2, v7);
        v2 = v10.mWindow; // android.view.Window
        android.view.Window.setContentView(v2, v5);
        v2 = new androidx.appcompat.app.AppCompatDelegateImpl$5();
        v2 = /* new androidx.appcompat.app.AppCompatDelegateImpl$5(v10); */ androidx.appcompat.app.AppCompatDelegateImpl$5.<init>(v2, v10);
        androidx.appcompat.widget.ContentFrameLayout.setAttachListener(v3, v2);
        return v5;
        v2 = new java.lang.IllegalArgumentException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "AppCompat does not support the current theme features: { windowActionBar: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = v10.mHasActionBar; // boolean
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = ", windowActionBarOverlay: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = v10.mOverlayActionBar; // boolean
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = ", android:windowIsFloating: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = v10.mIsFloating; // boolean
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = ", windowActionModeOverlay: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = v10.mOverlayActionMode; // boolean
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = ", windowNoTitle: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = v10.mWindowNoTitle; // boolean
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = " }";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v2 = /* new java.lang.IllegalArgumentException(v3); */ java.lang.IllegalArgumentException.<init>(v2, v3);
        throw v2;
        android.content.res.TypedArray.recycle(v0);
        v1 = new java.lang.IllegalStateException();
        v2 = "You need to use a Theme.AppCompat theme (or descendant) with this activity.";
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
    }

    private void ensureAutoNightModeManager() {
        v2 = this;
        v0 = v2.mAutoNightModeManager; // androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager
        if (v0 != null) goto L_0026;
        v0 = new androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager();
        v1 = v2.mContext; // android.content.Context
        // static: androidx.appcompat.app.TwilightManager.getInstance -> androidx.appcompat.app.TwilightManager
        result = androidx.appcompat.app.TwilightManager.getInstance(v1);
        v1 = result;
        v0 = /* new androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager(v2, v1); */ androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager.<init>(v0, v2, v1);
        v2.mAutoNightModeManager = v0; // androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager
        return;
    }

    private void ensureSubDecor() {
        v3 = this;
        v0 = v3.mSubDecorInstalled; // boolean
        if (v0 != null) goto L_00a4;
        // direct: androidx.appcompat.app.AppCompatDelegateImpl.createSubDecor -> android.view.ViewGroup
        result = androidx.appcompat.app.AppCompatDelegateImpl.createSubDecor(v3);
        v0 = result;
        v3.mSubDecor = v0; // android.view.ViewGroup
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getTitle -> java.lang.CharSequence
        result = androidx.appcompat.app.AppCompatDelegateImpl.getTitle(v3);
        v0 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v1 = result;
        if (v1 != null) goto L_0066;
        v1 = v3.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        if (v1 == null) goto L_003c;
        androidx.appcompat.widget.DecorContentParent.setWindowTitle(v1, v0);
        goto L_0066;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.peekSupportActionBar -> androidx.appcompat.app.ActionBar
        result = androidx.appcompat.app.AppCompatDelegateImpl.peekSupportActionBar(v3);
        v1 = result;
        if (v1 == null) goto L_0058;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.peekSupportActionBar -> androidx.appcompat.app.ActionBar
        result = androidx.appcompat.app.AppCompatDelegateImpl.peekSupportActionBar(v3);
        v1 = result;
        androidx.appcompat.app.ActionBar.setWindowTitle(v1, v0);
        goto L_0066;
        v1 = v3.mTitleView; // android.widget.TextView
        if (v1 == null) goto L_0066;
        android.widget.TextView.setText(v1, v0);
        androidx.appcompat.app.AppCompatDelegateImpl.applyFixedSizeWindow(v3);
        v1 = v3.mSubDecor; // android.view.ViewGroup
        androidx.appcompat.app.AppCompatDelegateImpl.onSubDecorInstalled(v3, v1);
        v1 = 1;
        v3.mSubDecorInstalled = v1; // boolean
        v1 = 0;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getPanelState -> androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState
        result = androidx.appcompat.app.AppCompatDelegateImpl.getPanelState(v3, v1, v1);
        v1 = result;
        v2 = v3.mIsDestroyed; // boolean
        if (v2 != null) goto L_00a4;
        if (v1 == null) goto L_009a;
        v2 = v1.menu; // androidx.appcompat.view.menu.MenuBuilder
        if (v2 != null) goto L_00a4;
        v2 = 108;
        androidx.appcompat.app.AppCompatDelegateImpl.invalidatePanelMenu(v3, v2);
        return;
    }

    private int getNightMode() {
        v2 = this;
        v0 = v2.mLocalNightMode; // int
        v1 = -100;
        if (v0 == v1) goto L_0012;
        goto L_001a;
        // static: androidx.appcompat.app.AppCompatDelegateImpl.getDefaultNightMode -> int
        result = androidx.appcompat.app.AppCompatDelegateImpl.getDefaultNightMode();
        v0 = result;
        return v0;
    }

    private void initWindowDecorActionBar() {
        v3 = this;
        androidx.appcompat.app.AppCompatDelegateImpl.ensureSubDecor(v3);
        v0 = v3.mHasActionBar; // boolean
        if (v0 == null) goto L_0076;
        v0 = v3.mActionBar; // androidx.appcompat.app.ActionBar
        if (v0 == null) goto L_001c;
        goto L_0076;
        v0 = v3.mOriginalWindowCallback; // android.view.Window$Callback
        v1 = (v0 instanceof android.app.Activity) ? 1 : 0;
        if (v1 == null) goto L_0044;
        v0 = new androidx.appcompat.app.WindowDecorActionBar();
        v1 = v3.mOriginalWindowCallback; // android.view.Window$Callback
        v1 = (android.app.Activity) v0;
        v2 = v3.mOverlayActionBar; // boolean
        v0 = /* new androidx.appcompat.app.WindowDecorActionBar(v1, v2); */ androidx.appcompat.app.WindowDecorActionBar.<init>(v0, v1, v2);
        v3.mActionBar = v0; // androidx.appcompat.app.ActionBar
        goto L_0062;
        v0 = (v0 instanceof android.app.Dialog) ? 1 : 0;
        if (v0 == null) goto L_0062;
        v0 = new androidx.appcompat.app.WindowDecorActionBar();
        v1 = v3.mOriginalWindowCallback; // android.view.Window$Callback
        v1 = (android.app.Dialog) v0;
        v0 = /* new androidx.appcompat.app.WindowDecorActionBar(v1); */ androidx.appcompat.app.WindowDecorActionBar.<init>(v0, v1);
        v3.mActionBar = v0; // androidx.appcompat.app.ActionBar
        v0 = v3.mActionBar; // androidx.appcompat.app.ActionBar
        if (v0 == null) goto L_0074;
        v1 = v3.mEnableDefaultActionBarUp; // boolean
        androidx.appcompat.app.ActionBar.setDefaultDisplayHomeAsUpEnabled(v0, v1);
        return;
        return;
    }

    private boolean initializePanelContent(androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState p0) {
        v4 = this;
        v5 = p0;
        v0 = v5.createdPanelView; // android.view.View
        v1 = 1;
        if (v0 == null) goto L_001c;
        v0 = v5.createdPanelView; // android.view.View
        v5.shownPanelView = v0; // android.view.View
        return v1;
        v0 = v5.menu; // androidx.appcompat.view.menu.MenuBuilder
        v2 = 0;
        if (v0 != null) goto L_0028;
        return v2;
        v0 = v4.mPanelMenuPresenterCallback; // androidx.appcompat.app.AppCompatDelegateImpl$PanelMenuPresenterCallback
        if (v0 != null) goto L_003e;
        v0 = new androidx.appcompat.app.AppCompatDelegateImpl$PanelMenuPresenterCallback();
        v0 = /* new androidx.appcompat.app.AppCompatDelegateImpl$PanelMenuPresenterCallback(v4); */ androidx.appcompat.app.AppCompatDelegateImpl$PanelMenuPresenterCallback.<init>(v0, v4);
        v4.mPanelMenuPresenterCallback = v0; // androidx.appcompat.app.AppCompatDelegateImpl$PanelMenuPresenterCallback
        v0 = v4.mPanelMenuPresenterCallback; // androidx.appcompat.app.AppCompatDelegateImpl$PanelMenuPresenterCallback
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState.getListMenuView -> androidx.appcompat.view.menu.MenuView
        result = androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState.getListMenuView(v5, v0);
        v0 = result;
        v3 = v0;
        v3 = (android.view.View) v0;
        v5.shownPanelView = v3; // android.view.View
        v3 = v5.shownPanelView; // android.view.View
        if (v3 == null) goto L_005e;
        goto L_0060;
        v1 = 0;
        return v1;
    }

    private boolean initializePanelDecor(androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState p0) {
        v2 = this;
        v3 = p0;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getActionBarThemedContext -> android.content.Context
        result = androidx.appcompat.app.AppCompatDelegateImpl.getActionBarThemedContext(v2);
        v0 = result;
        androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState.setStyle(v3, v0);
        v0 = new androidx.appcompat.app.AppCompatDelegateImpl$ListMenuDecorView();
        v1 = v3.listPresenterContext; // android.content.Context
        v0 = /* new androidx.appcompat.app.AppCompatDelegateImpl$ListMenuDecorView(v2, v1); */ androidx.appcompat.app.AppCompatDelegateImpl$ListMenuDecorView.<init>(v0, v2, v1);
        v3.decorView = v0; // android.view.ViewGroup
        v0 = 81;
        v3.gravity = v0; // int
        v0 = 1;
        return v0;
    }

    private boolean initializePanelMenu(androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState p0) {
        v7 = this;
        v8 = p0;
        v0 = v7.mContext; // android.content.Context
        v1 = v8.featureId; // int
        v2 = 1;
        if (v1 == null) goto L_0022;
        v1 = v8.featureId; // int
        v3 = 108;
        if (v1 != v3) goto L_00d2;
        v1 = v7.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        if (v1 == null) goto L_00d2;
        v1 = new android.util.TypedValue();
        v1 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v1);
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v0);
        v3 = result;
        v4 = androidx.appcompat.R$attr.actionBarTheme; // static int
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v3, v4, v1, v2);
        v4 = 0;
        v5 = v1.resourceId; // int
        if (v5 == null) goto L_007c;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v5 = result;
        // virtual: android.content.res.Resources.newTheme -> android.content.res.Resources$Theme
        result = android.content.res.Resources.newTheme(v5);
        v4 = result;
        android.content.res.Resources$Theme.setTo(v4, v3);
        v5 = v1.resourceId; // int
        android.content.res.Resources$Theme.applyStyle(v4, v5, v2);
        v5 = androidx.appcompat.R$attr.actionBarWidgetTheme; // static int
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v4, v5, v1, v2);
        goto L_0086;
        v5 = androidx.appcompat.R$attr.actionBarWidgetTheme; // static int
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v3, v5, v1, v2);
        v5 = v1.resourceId; // int
        if (v5 == null) goto L_00b2;
        if (v4 != null) goto L_00a8;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v5 = result;
        // virtual: android.content.res.Resources.newTheme -> android.content.res.Resources$Theme
        result = android.content.res.Resources.newTheme(v5);
        v4 = result;
        android.content.res.Resources$Theme.setTo(v4, v3);
        v5 = v1.resourceId; // int
        android.content.res.Resources$Theme.applyStyle(v4, v5, v2);
        if (v4 == null) goto L_00d2;
        v5 = new androidx.appcompat.view.ContextThemeWrapper();
        v6 = 0;
        v5 = /* new androidx.appcompat.view.ContextThemeWrapper(v0, v6); */ androidx.appcompat.view.ContextThemeWrapper.<init>(v5, v0, v6);
        v0 = v5;
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v0);
        v5 = result;
        android.content.res.Resources$Theme.setTo(v5, v4);
        v1 = new androidx.appcompat.view.menu.MenuBuilder();
        v1 = /* new androidx.appcompat.view.menu.MenuBuilder(v0); */ androidx.appcompat.view.menu.MenuBuilder.<init>(v1, v0);
        androidx.appcompat.view.menu.MenuBuilder.setCallback(v1, v7);
        androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState.setMenu(v8, v1);
        return v2;
    }

    private void invalidatePanelMenu(int p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mInvalidatePanelMenuFeatures; // int
        v1 = 1;
        v2 = v1 << v4;
        v0 |= v2;
        v3.mInvalidatePanelMenuFeatures = v0; // int
        v0 = v3.mInvalidatePanelMenuPosted; // boolean
        if (v0 != null) goto L_003a;
        v0 = v3.mWindow; // android.view.Window
        // virtual: android.view.Window.getDecorView -> android.view.View
        result = android.view.Window.getDecorView(v0);
        v0 = result;
        v2 = v3.mInvalidatePanelMenuRunnable; // java.lang.Runnable
        androidx.core.view.ViewCompat.postOnAnimation(v0, v2);
        v3.mInvalidatePanelMenuPosted = v1; // boolean
        return;
    }

    private boolean onKeyDownPanel(int p0, android.view.KeyEvent p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        // virtual: android.view.KeyEvent.getRepeatCount -> int
        result = android.view.KeyEvent.getRepeatCount(v4);
        v0 = result;
        if (v0 != null) goto L_0034;
        v0 = 1;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getPanelState -> androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState
        result = androidx.appcompat.app.AppCompatDelegateImpl.getPanelState(v2, v3, v0);
        v0 = result;
        v1 = v0.isOpen; // boolean
        if (v1 != null) goto L_0034;
        // direct: androidx.appcompat.app.AppCompatDelegateImpl.preparePanel -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.preparePanel(v2, v0, v4);
        v1 = result;
        return v1;
        v0 = 0;
        return v0;
    }

    private boolean onKeyUpPanel(int p0, android.view.KeyEvent p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v0 = v5.mActionMode; // androidx.appcompat.view.ActionMode
        v1 = 0;
        if (v0 == null) goto L_0018;
        return v1;
        v0 = 0;
        v2 = 1;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getPanelState -> androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState
        result = androidx.appcompat.app.AppCompatDelegateImpl.getPanelState(v5, v6, v2);
        v3 = result;
        if (v6 != null) goto L_0094;
        v4 = v5.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        if (v4 == null) goto L_0094;
        // interface: androidx.appcompat.widget.DecorContentParent.canShowOverflowMenu -> boolean
        result = androidx.appcompat.widget.DecorContentParent.canShowOverflowMenu(v4);
        v4 = result;
        if (v4 == null) goto L_0094;
        v4 = v5.mContext; // android.content.Context
        // static: android.view.ViewConfiguration.get -> android.view.ViewConfiguration
        result = android.view.ViewConfiguration.get(v4);
        v4 = result;
        // virtual: android.view.ViewConfiguration.hasPermanentMenuKey -> boolean
        result = android.view.ViewConfiguration.hasPermanentMenuKey(v4);
        v4 = result;
        if (v4 != null) goto L_0094;
        v2 = v5.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        // interface: androidx.appcompat.widget.DecorContentParent.isOverflowMenuShowing -> boolean
        result = androidx.appcompat.widget.DecorContentParent.isOverflowMenuShowing(v2);
        v2 = result;
        if (v2 != null) goto L_0086;
        v2 = v5.mIsDestroyed; // boolean
        if (v2 != null) goto L_00dc;
        // direct: androidx.appcompat.app.AppCompatDelegateImpl.preparePanel -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.preparePanel(v5, v3, v7);
        v2 = result;
        if (v2 == null) goto L_00dc;
        v2 = v5.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        // interface: androidx.appcompat.widget.DecorContentParent.showOverflowMenu -> boolean
        result = androidx.appcompat.widget.DecorContentParent.showOverflowMenu(v2);
        v0 = result;
        goto L_00dc;
        v2 = v5.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        // interface: androidx.appcompat.widget.DecorContentParent.hideOverflowMenu -> boolean
        result = androidx.appcompat.widget.DecorContentParent.hideOverflowMenu(v2);
        v0 = result;
        goto L_00dc;
        v4 = v3.isOpen; // boolean
        if (v4 != null) goto L_00d2;
        v4 = v3.isHandled; // boolean
        if (v4 == null) goto L_00a6;
        goto L_00d2;
        v2 = v3.isPrepared; // boolean
        if (v2 == null) goto L_00dc;
        v2 = 1;
        v4 = v3.refreshMenuContent; // boolean
        if (v4 == null) goto L_00c4;
        v3.isPrepared = v1; // boolean
        // direct: androidx.appcompat.app.AppCompatDelegateImpl.preparePanel -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.preparePanel(v5, v3, v7);
        v2 = result;
        if (v2 == null) goto L_00dc;
        androidx.appcompat.app.AppCompatDelegateImpl.openPanel(v5, v3, v7);
        v0 = 1;
        goto L_00dc;
        v0 = v3.isOpen; // boolean
        androidx.appcompat.app.AppCompatDelegateImpl.closePanel(v5, v3, v2);
        if (v0 == null) goto L_0114;
        v2 = v5.mContext; // android.content.Context
        v4 = "audio";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v2, v4);
        v2 = result;
        v2 = (android.media.AudioManager) v0;
        if (v2 == null) goto L_0102;
        android.media.AudioManager.playSoundEffect(v2, v1);
        goto L_0114;
        v1 = "AppCompatDelegate";
        v4 = "Couldn't get audio manager";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v4);
        return v0;
    }

    private void openPanel(androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState p0, android.view.KeyEvent p1) {
        v19 = this;
        v20 = p0;
        v21 = p1;
        v0 = v19;
        v1 = v20;
        v2 = v1.isOpen; // boolean
        if (v2 != null) goto L_0216;
        v2 = v0.mIsDestroyed; // boolean
        if (v2 == null) goto L_0028;
        goto L_0216;
        v2 = v1.featureId; // int
        v3 = 0;
        v4 = 1;
        if (v2 != null) goto L_0062;
        v2 = v0.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v2);
        v2 = result;
        // virtual: android.content.res.Resources.getConfiguration -> android.content.res.Configuration
        result = android.content.res.Resources.getConfiguration(v2);
        v2 = result;
        v5 = v2.screenLayout; // int
        v5 = v5 & 15;
        v6 = 4;
        if (v5 != v6) goto L_005a;
        v5 = 1;
        goto L_005c;
        v5 = 0;
        if (v5 == null) goto L_0062;
        return;
        result = androidx.appcompat.app.AppCompatDelegateImpl.getWindowCallback(v19); // android.view.Window$Callback
        v2 = result;
        if (v2 == null) goto L_008a;
        v5 = v1.featureId; // int
        v6 = v1.menu; // androidx.appcompat.view.menu.MenuBuilder
        // interface: android.view.Window$Callback.onMenuOpened -> boolean
        result = android.view.Window$Callback.onMenuOpened(v2, v5, v6);
        v5 = result;
        if (v5 != null) goto L_008a;
        androidx.appcompat.app.AppCompatDelegateImpl.closePanel(v0, v1, v4);
        return;
        v5 = v0.mContext; // android.content.Context
        v6 = "window";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v5, v6);
        v5 = result;
        v5 = (android.view.WindowManager) v0;
        if (v5 != null) goto L_00a6;
        return;
        result = androidx.appcompat.app.AppCompatDelegateImpl.preparePanel(v19, v20, v21); // boolean
        v6 = result;
        if (v6 != null) goto L_00b4;
        return;
        v6 = -2;
        v7 = v1.decorView; // android.view.ViewGroup
        if (v7 == null) goto L_00f4;
        v7 = v1.refreshDecorView; // boolean
        if (v7 == null) goto L_00c8;
        goto L_00f4;
        v7 = v1.createdPanelView; // android.view.View
        if (v7 == null) goto L_00f0;
        v7 = v1.createdPanelView; // android.view.View
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v7);
        v7 = result;
        if (v7 == null) goto L_01cc;
        v8 = v7.width; // int
        v9 = -1;
        if (v8 != v9) goto L_01cc;
        v6 = -1;
        goto L_01cc;
        goto L_01cc;
        v7 = v1.decorView; // android.view.ViewGroup
        if (v7 != null) goto L_0112;
        result = androidx.appcompat.app.AppCompatDelegateImpl.initializePanelDecor(v19, v20); // boolean
        v7 = result;
        if (v7 == null) goto L_0110;
        v7 = v1.decorView; // android.view.ViewGroup
        if (v7 != null) goto L_0134;
        return;
        v7 = v1.refreshDecorView; // boolean
        if (v7 == null) goto L_0134;
        v7 = v1.decorView; // android.view.ViewGroup
        // virtual: android.view.ViewGroup.getChildCount -> int
        result = android.view.ViewGroup.getChildCount(v7);
        v7 = result;
        if (v7 <= 0) goto L_0134;
        v7 = v1.decorView; // android.view.ViewGroup
        android.view.ViewGroup.removeAllViews(v7);
        result = androidx.appcompat.app.AppCompatDelegateImpl.initializePanelContent(v19, v20); // boolean
        v7 = result;
        if (v7 == null) goto L_0214;
        result = androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState.hasPanelItems(v20); // boolean
        v7 = result;
        if (v7 != null) goto L_014e;
        goto L_0214;
        v7 = v1.shownPanelView; // android.view.View
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v7);
        v7 = result;
        if (v7 != null) goto L_016c;
        v8 = new android.view.ViewGroup$LayoutParams();
        v9 = -2;
        v8 = /* new android.view.ViewGroup$LayoutParams(v9, v9); */ android.view.ViewGroup$LayoutParams.<init>(v8, v9, v9);
        v7 = v8;
        v8 = v1.background; // int
        v9 = v1.decorView; // android.view.ViewGroup
        android.view.ViewGroup.setBackgroundResource(v9, v8);
        v9 = v1.shownPanelView; // android.view.View
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v9);
        v9 = result;
        if (v9 == null) goto L_01a2;
        v10 = (v9 instanceof android.view.ViewGroup) ? 1 : 0;
        if (v10 == null) goto L_01a2;
        v10 = v9;
        v10 = (android.view.ViewGroup) v0;
        v11 = v1.shownPanelView; // android.view.View
        android.view.ViewGroup.removeView(v10, v11);
        v10 = v1.decorView; // android.view.ViewGroup
        v11 = v1.shownPanelView; // android.view.View
        android.view.ViewGroup.addView(v10, v11, v7);
        v10 = v1.shownPanelView; // android.view.View
        // virtual: android.view.View.hasFocus -> boolean
        result = android.view.View.hasFocus(v10);
        v10 = result;
        if (v10 != null) goto L_00f0;
        v10 = v1.shownPanelView; // android.view.View
        // virtual: android.view.View.requestFocus -> boolean
        result = android.view.View.requestFocus(v10);
        goto L_00f0;
        v1.isHandled = v3; // boolean
        v3 = new android.view.WindowManager$LayoutParams();
        v13 = -2;
        v14 = v1.x; // int
        v15 = v1.y; // int
        v16 = 1002;
        v17 = 1.1938614500538858e-38f; // 0x00820000
        v18 = -3;
        v11 = v3;
        v12 = v6;
        android.view.WindowManager$LayoutParams.<init>(v11, v12, v13, v14, v15, v16, v17, v18);
        v7 = v1.gravity; // int
        v3.gravity = v7; // int
        v7 = v1.windowAnimations; // int
        v3.windowAnimations = v7; // int
        v7 = v1.decorView; // android.view.ViewGroup
        android.view.WindowManager.addView(v5, v7, v3);
        v1.isOpen = v4; // boolean
        return;
        return;
        return;
    }

    private boolean performPanelShortcut(androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState p0, int p1, android.view.KeyEvent p2, int p3) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        // virtual: android.view.KeyEvent.isSystem -> boolean
        result = android.view.KeyEvent.isSystem(v5);
        v0 = result;
        if (v0 == null) goto L_0024;
        v0 = 0;
        return v0;
        v0 = 0;
        v1 = v3.isPrepared; // boolean
        if (v1 != null) goto L_003a;
        // direct: androidx.appcompat.app.AppCompatDelegateImpl.preparePanel -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.preparePanel(v2, v3, v5);
        v1 = result;
        if (v1 == null) goto L_004e;
        v1 = v3.menu; // androidx.appcompat.view.menu.MenuBuilder
        if (v1 == null) goto L_004e;
        v1 = v3.menu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.performShortcut -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.performShortcut(v1, v4, v5, v6);
        v0 = result;
        if (v0 == null) goto L_006a;
        v1 = v6 & 1;
        if (v1 != null) goto L_006a;
        v1 = v2.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        if (v1 != null) goto L_006a;
        v1 = 1;
        androidx.appcompat.app.AppCompatDelegateImpl.closePanel(v2, v3, v1);
        return v0;
    }

    private boolean preparePanel(androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState p0, android.view.KeyEvent p1) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v0 = v8.mIsDestroyed; // boolean
        v1 = 0;
        if (v0 == null) goto L_0018;
        return v1;
        v0 = v9.isPrepared; // boolean
        v2 = 1;
        if (v0 == null) goto L_0024;
        return v2;
        v0 = v8.mPreparedPanel; // androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState
        if (v0 == null) goto L_0036;
        if (v0 == v9) goto L_0036;
        androidx.appcompat.app.AppCompatDelegateImpl.closePanel(v8, v0, v1);
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getWindowCallback -> android.view.Window$Callback
        result = androidx.appcompat.app.AppCompatDelegateImpl.getWindowCallback(v8);
        v0 = result;
        if (v0 == null) goto L_0052;
        v3 = v9.featureId; // int
        // interface: android.view.Window$Callback.onCreatePanelView -> android.view.View
        result = android.view.Window$Callback.onCreatePanelView(v0, v3);
        v3 = result;
        v9.createdPanelView = v3; // android.view.View
        v3 = v9.featureId; // int
        if (v3 == null) goto L_006c;
        v3 = v9.featureId; // int
        v4 = 108;
        if (v3 != v4) goto L_0068;
        goto L_006c;
        v3 = 0;
        goto L_006e;
        v3 = 1;
        if (v3 == null) goto L_0080;
        v4 = v8.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        if (v4 == null) goto L_0080;
        androidx.appcompat.widget.DecorContentParent.setMenuPrepared(v4);
        v4 = v9.createdPanelView; // android.view.View
        if (v4 != null) goto L_01e0;
        if (v3 == null) goto L_009c;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.peekSupportActionBar -> androidx.appcompat.app.ActionBar
        result = androidx.appcompat.app.AppCompatDelegateImpl.peekSupportActionBar(v8);
        v4 = result;
        v4 = (v4 instanceof androidx.appcompat.app.ToolbarActionBar) ? 1 : 0;
        if (v4 != null) goto L_01e0;
        v4 = v9.menu; // androidx.appcompat.view.menu.MenuBuilder
        v5 = 0;
        if (v4 == null) goto L_00ae;
        v4 = v9.refreshMenuContent; // boolean
        if (v4 == null) goto L_0140;
        v4 = v9.menu; // androidx.appcompat.view.menu.MenuBuilder
        if (v4 != null) goto L_00cc;
        // direct: androidx.appcompat.app.AppCompatDelegateImpl.initializePanelMenu -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.initializePanelMenu(v8, v9);
        v4 = result;
        if (v4 == null) goto L_00ca;
        v4 = v9.menu; // androidx.appcompat.view.menu.MenuBuilder
        if (v4 != null) goto L_00cc;
        return v1;
        if (v3 == null) goto L_0100;
        v4 = v8.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        if (v4 == null) goto L_0100;
        v4 = v8.mActionMenuPresenterCallback; // androidx.appcompat.app.AppCompatDelegateImpl$ActionMenuPresenterCallback
        if (v4 != null) goto L_00ee;
        v4 = new androidx.appcompat.app.AppCompatDelegateImpl$ActionMenuPresenterCallback();
        v4 = /* new androidx.appcompat.app.AppCompatDelegateImpl$ActionMenuPresenterCallback(v8); */ androidx.appcompat.app.AppCompatDelegateImpl$ActionMenuPresenterCallback.<init>(v4, v8);
        v8.mActionMenuPresenterCallback = v4; // androidx.appcompat.app.AppCompatDelegateImpl$ActionMenuPresenterCallback
        v4 = v8.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        v6 = v9.menu; // androidx.appcompat.view.menu.MenuBuilder
        v7 = v8.mActionMenuPresenterCallback; // androidx.appcompat.app.AppCompatDelegateImpl$ActionMenuPresenterCallback
        androidx.appcompat.widget.DecorContentParent.setMenu(v4, v6, v7);
        v4 = v9.menu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.stopDispatchingItemsChanged(v4);
        v4 = v9.featureId; // int
        v6 = v9.menu; // androidx.appcompat.view.menu.MenuBuilder
        // interface: android.view.Window$Callback.onCreatePanelMenu -> boolean
        result = android.view.Window$Callback.onCreatePanelMenu(v0, v4, v6);
        v4 = result;
        if (v4 != null) goto L_013c;
        androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState.setMenu(v9, v5);
        if (v3 == null) goto L_013a;
        v2 = v8.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        if (v2 == null) goto L_013a;
        v4 = v8.mActionMenuPresenterCallback; // androidx.appcompat.app.AppCompatDelegateImpl$ActionMenuPresenterCallback
        androidx.appcompat.widget.DecorContentParent.setMenu(v2, v5, v4);
        return v1;
        v9.refreshMenuContent = v1; // boolean
        v4 = v9.menu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.stopDispatchingItemsChanged(v4);
        v4 = v9.frozenActionViewState; // android.os.Bundle
        if (v4 == null) goto L_0164;
        v4 = v9.menu; // androidx.appcompat.view.menu.MenuBuilder
        v6 = v9.frozenActionViewState; // android.os.Bundle
        androidx.appcompat.view.menu.MenuBuilder.restoreActionViewStates(v4, v6);
        v9.frozenActionViewState = v5; // android.os.Bundle
        v4 = v9.createdPanelView; // android.view.View
        v6 = v9.menu; // androidx.appcompat.view.menu.MenuBuilder
        // interface: android.view.Window$Callback.onPreparePanel -> boolean
        result = android.view.Window$Callback.onPreparePanel(v0, v1, v4, v6);
        v4 = result;
        if (v4 != null) goto L_019a;
        if (v3 == null) goto L_018e;
        v2 = v8.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        if (v2 == null) goto L_018e;
        v4 = v8.mActionMenuPresenterCallback; // androidx.appcompat.app.AppCompatDelegateImpl$ActionMenuPresenterCallback
        androidx.appcompat.widget.DecorContentParent.setMenu(v2, v5, v4);
        v2 = v9.menu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.startDispatchingItemsChanged(v2);
        return v1;
        if (v10 == null) goto L_01a8;
        // virtual: android.view.KeyEvent.getDeviceId -> int
        result = android.view.KeyEvent.getDeviceId(v10);
        v4 = result;
        goto L_01aa;
        v4 = -1;
        // static: android.view.KeyCharacterMap.load -> android.view.KeyCharacterMap
        result = android.view.KeyCharacterMap.load(v4);
        v4 = result;
        // virtual: android.view.KeyCharacterMap.getKeyboardType -> int
        result = android.view.KeyCharacterMap.getKeyboardType(v4);
        v5 = result;
        if (v5 == v2) goto L_01c2;
        v5 = 1;
        goto L_01c4;
        v5 = 0;
        v9.qwertyMode = v5; // boolean
        v5 = v9.menu; // androidx.appcompat.view.menu.MenuBuilder
        v6 = v9.qwertyMode; // boolean
        androidx.appcompat.view.menu.MenuBuilder.setQwertyMode(v5, v6);
        v5 = v9.menu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.startDispatchingItemsChanged(v5);
        v9.isPrepared = v2; // boolean
        v9.isHandled = v1; // boolean
        v8.mPreparedPanel = v9; // androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState
        return v2;
    }

    private void reopenMenu(androidx.appcompat.view.menu.MenuBuilder p0, boolean p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v0 = v6.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        v1 = 1;
        v2 = 0;
        if (v0 == null) goto L_0114;
        // interface: androidx.appcompat.widget.DecorContentParent.canShowOverflowMenu -> boolean
        result = androidx.appcompat.widget.DecorContentParent.canShowOverflowMenu(v0);
        v0 = result;
        if (v0 == null) goto L_0114;
        v0 = v6.mContext; // android.content.Context
        // static: android.view.ViewConfiguration.get -> android.view.ViewConfiguration
        result = android.view.ViewConfiguration.get(v0);
        v0 = result;
        // virtual: android.view.ViewConfiguration.hasPermanentMenuKey -> boolean
        result = android.view.ViewConfiguration.hasPermanentMenuKey(v0);
        v0 = result;
        if (v0 == null) goto L_004c;
        v0 = v6.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        // interface: androidx.appcompat.widget.DecorContentParent.isOverflowMenuShowPending -> boolean
        result = androidx.appcompat.widget.DecorContentParent.isOverflowMenuShowPending(v0);
        v0 = result;
        if (v0 == null) goto L_0114;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getWindowCallback -> android.view.Window$Callback
        result = androidx.appcompat.app.AppCompatDelegateImpl.getWindowCallback(v6);
        v0 = result;
        v3 = v6.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        // interface: androidx.appcompat.widget.DecorContentParent.isOverflowMenuShowing -> boolean
        result = androidx.appcompat.widget.DecorContentParent.isOverflowMenuShowing(v3);
        v3 = result;
        v4 = 108;
        if (v3 == null) goto L_0094;
        if (v8 != null) goto L_006e;
        goto L_0094;
        v3 = v6.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        // interface: androidx.appcompat.widget.DecorContentParent.hideOverflowMenu -> boolean
        result = androidx.appcompat.widget.DecorContentParent.hideOverflowMenu(v3);
        v3 = v6.mIsDestroyed; // boolean
        if (v3 != null) goto L_0112;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getPanelState -> androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState
        result = androidx.appcompat.app.AppCompatDelegateImpl.getPanelState(v6, v2, v1);
        v1 = result;
        v2 = v1.menu; // androidx.appcompat.view.menu.MenuBuilder
        android.view.Window$Callback.onPanelClosed(v0, v4, v2);
        goto L_0112;
        if (v0 == null) goto L_0112;
        v3 = v6.mIsDestroyed; // boolean
        if (v3 != null) goto L_0112;
        v3 = v6.mInvalidatePanelMenuPosted; // boolean
        if (v3 == null) goto L_00d2;
        v3 = v6.mInvalidatePanelMenuFeatures; // int
        v3 &= v1;
        if (v3 == null) goto L_00d2;
        v3 = v6.mWindow; // android.view.Window
        // virtual: android.view.Window.getDecorView -> android.view.View
        result = android.view.Window.getDecorView(v3);
        v3 = result;
        v5 = v6.mInvalidatePanelMenuRunnable; // java.lang.Runnable
        // virtual: android.view.View.removeCallbacks -> boolean
        result = android.view.View.removeCallbacks(v3, v5);
        v3 = v6.mInvalidatePanelMenuRunnable; // java.lang.Runnable
        java.lang.Runnable.run(v3);
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getPanelState -> androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState
        result = androidx.appcompat.app.AppCompatDelegateImpl.getPanelState(v6, v2, v1);
        v1 = result;
        v3 = v1.menu; // androidx.appcompat.view.menu.MenuBuilder
        if (v3 == null) goto L_0112;
        v3 = v1.refreshMenuContent; // boolean
        if (v3 != null) goto L_0112;
        v3 = v1.createdPanelView; // android.view.View
        v5 = v1.menu; // androidx.appcompat.view.menu.MenuBuilder
        // interface: android.view.Window$Callback.onPreparePanel -> boolean
        result = android.view.Window$Callback.onPreparePanel(v0, v2, v3, v5);
        v2 = result;
        if (v2 == null) goto L_0112;
        v2 = v1.menu; // androidx.appcompat.view.menu.MenuBuilder
        // interface: android.view.Window$Callback.onMenuOpened -> boolean
        result = android.view.Window$Callback.onMenuOpened(v0, v4, v2);
        v2 = v6.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        // interface: androidx.appcompat.widget.DecorContentParent.showOverflowMenu -> boolean
        result = androidx.appcompat.widget.DecorContentParent.showOverflowMenu(v2);
        return;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getPanelState -> androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState
        result = androidx.appcompat.app.AppCompatDelegateImpl.getPanelState(v6, v2, v1);
        v0 = result;
        v0.refreshDecorView = v1; // boolean
        androidx.appcompat.app.AppCompatDelegateImpl.closePanel(v6, v0, v2);
        v1 = 0;
        androidx.appcompat.app.AppCompatDelegateImpl.openPanel(v6, v0, v1);
        return;
    }

    private int sanitizeWindowFeatureId(int p0) {
        v2 = this;
        v3 = p0;
        v0 = "AppCompatDelegate";
        v1 = 8;
        if (v3 != v1) goto L_0028;
        v1 = "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v0, v1);
        v0 = 108;
        return v0;
        v1 = 9;
        if (v3 != v1) goto L_0042;
        v1 = "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v0, v1);
        v0 = 109;
        return v0;
        return v3;
    }

    private boolean shouldInheritContext(android.view.ViewParent p0) {
        v3 = this;
        v4 = p0;
        v0 = 0;
        if (v4 != null) goto L_0010;
        return v0;
        v1 = v3.mWindow; // android.view.Window
        // virtual: android.view.Window.getDecorView -> android.view.View
        result = android.view.Window.getDecorView(v1);
        v1 = result;
        if (v4 != null) goto L_0024;
        v0 = 1;
        return v0;
        if (v4 == v1) goto L_004e;
        v2 = (v4 instanceof android.view.View) ? 1 : 0;
        if (v2 == null) goto L_004e;
        v2 = v4;
        v2 = (android.view.View) v0;
        // static: androidx.core.view.ViewCompat.isAttachedToWindow -> boolean
        result = androidx.core.view.ViewCompat.isAttachedToWindow(v2);
        v2 = result;
        if (v2 == null) goto L_0044;
        goto L_004e;
        // interface: android.view.ViewParent.getParent -> android.view.ViewParent
        result = android.view.ViewParent.getParent(v4);
        v4 = result;
        goto L_001c;
        return v0;
    }

    private boolean shouldRecreateOnNightModeChange() {
        v6 = this;
        v0 = v6.mApplyDayNightCalled; // boolean
        v1 = 0;
        if (v0 == null) goto L_0068;
        v0 = v6.mContext; // android.content.Context
        v2 = (v0 instanceof android.app.Activity) ? 1 : 0;
        if (v2 == null) goto L_0068;
        // virtual: android.content.Context.getPackageManager -> android.content.pm.PackageManager
        result = android.content.Context.getPackageManager(v0);
        v0 = result;
        v2 = 1;
        v3 = new android.content.ComponentName();
        v4 = v6.mContext; // android.content.Context
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v4);
        v5 = result;
        v3 = /* new android.content.ComponentName(v4, v5); */ android.content.ComponentName.<init>(v3, v4, v5);
        // virtual: android.content.pm.PackageManager.getActivityInfo -> android.content.pm.ActivityInfo
        result = android.content.pm.PackageManager.getActivityInfo(v0, v3, v1);
        v3 = result;
        v4 = v3.configChanges; // int
        v4 = v4 & 512;
        if (v4 != null) goto L_0050;
        v1 = 1;
        return v1;
        v1 = exception;
        v3 = "AppCompatDelegate";
        v4 = "Exception while getting ActivityInfo";
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v3, v4, v1);
        return v2;
        return v1;
    }

    private void throwFeatureRequestIfSubDecorInstalled() {
        v2 = this;
        v0 = v2.mSubDecorInstalled; // boolean
        if (v0 != null) goto L_000e;
        return;
        v0 = new android.util.AndroidRuntimeException();
        v1 = "Window feature must be requested before adding content";
        v0 = /* new android.util.AndroidRuntimeException(v1); */ android.util.AndroidRuntimeException.<init>(v0, v1);
        throw v0;
    }

    private boolean updateForNightMode(int p0) {
        v8 = this;
        v9 = p0;
        v0 = v8.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getConfiguration -> android.content.res.Configuration
        result = android.content.res.Resources.getConfiguration(v0);
        v1 = result;
        v2 = v1.uiMode; // int
        v2 = v2 & 48;
        v3 = 2;
        if (v9 != v3) goto L_0030;
        v3 = 32;
        goto L_0034;
        v3 = 16;
        if (v2 == v3) goto L_0090;
        // direct: androidx.appcompat.app.AppCompatDelegateImpl.shouldRecreateOnNightModeChange -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.shouldRecreateOnNightModeChange(v8);
        v4 = result;
        if (v4 == null) goto L_0054;
        v4 = v8.mContext; // android.content.Context
        v4 = (android.app.Activity) v0;
        android.app.Activity.recreate(v4);
        goto L_008c;
        v4 = new android.content.res.Configuration();
        v4 = /* new android.content.res.Configuration(v1); */ android.content.res.Configuration.<init>(v4, v1);
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v5 = result;
        v6 = v4.uiMode; // int
        v6 = v6 & -49;
        v6 |= v3;
        v4.uiMode = v6; // int
        android.content.res.Resources.updateConfiguration(v0, v4, v5);
        v6 = android.os.Build$VERSION.SDK_INT; // static int
        v7 = 26;
        if (v6 >= v7) goto L_008c;
        androidx.appcompat.app.ResourcesFlusher.flush(v0);
        v4 = 1;
        return v4;
        v4 = 0;
        return v4;
    }

    public void initStatic() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        androidx.appcompat.app.AppCompatDelegateImpl.ensureSubDecor(v2);
        v0 = v2.mSubDecor; // android.view.ViewGroup
        v1 = 16908290;
        // virtual: android.view.ViewGroup.findViewById -> android.view.View
        result = android.view.ViewGroup.findViewById(v0, v1);
        v0 = result;
        v0 = (android.view.ViewGroup) v0;
        android.view.ViewGroup.addView(v0, v3, v4);
        v1 = v2.mOriginalWindowCallback; // android.view.Window$Callback
        android.view.Window$Callback.onContentChanged(v1);
        return;
    }

    public void initialize(androidx.cardview.widget.CardViewDelegate p0, android.content.Context p1, android.content.res.ColorStateList p2, float p3, float p4, float p5) {
        v4 = this;
        v0 = 0;
        // direct: androidx.appcompat.app.AppCompatDelegateImpl.getNightMode -> int
        result = androidx.appcompat.app.AppCompatDelegateImpl.getNightMode(v4);
        v1 = result;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.mapNightMode -> int
        result = androidx.appcompat.app.AppCompatDelegateImpl.mapNightMode(v4, v1);
        v2 = result;
        v3 = -1;
        if (v2 == v3) goto L_0024;
        // direct: androidx.appcompat.app.AppCompatDelegateImpl.updateForNightMode -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.updateForNightMode(v4, v2);
        v0 = result;
        if (v1 != null) goto L_0038;
        androidx.appcompat.app.AppCompatDelegateImpl.ensureAutoNightModeManager(v4);
        v3 = v4.mAutoNightModeManager; // androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager
        androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager.setup(v3);
        v3 = 1;
        v4.mApplyDayNightCalled = v3; // boolean
        return v0;
    }

     void onPreventCornerOverlapChanged(androidx.cardview.widget.CardViewDelegate p0) {
        v2 = this;
        v3 = p0;
        v4 = v11;
        v5 = v12;
        if (v5 != null) goto L_0032;
        if (v4 != null) goto L_002a;
        if (v3 < 0) goto L_002a;
        v0 = v2.mPanels; // androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState[]
        v1 = v0.length;
        if (v3 >= v1) goto L_002a;
        v4 = v0[v0];
        if (v4 == null) goto L_0032;
        v5 = v4.menu; // androidx.appcompat.view.menu.MenuBuilder
        if (v4 == null) goto L_0040;
        v0 = v4.isOpen; // boolean
        if (v0 != null) goto L_0040;
        return;
        v0 = v2.mIsDestroyed; // boolean
        if (v0 != null) goto L_0052;
        v0 = v2.mOriginalWindowCallback; // android.view.Window$Callback
        android.view.Window$Callback.onPanelClosed(v0, v3, v5);
        return;
    }

     void setBackgroundColor(androidx.cardview.widget.CardViewDelegate p0, android.content.res.ColorStateList p1) {
        v2 = this;
        v3 = p0;
        v0 = v2.mClosingActionMenu; // boolean
        if (v0 == null) goto L_0012;
        return;
        v0 = 1;
        v2.mClosingActionMenu = v0; // boolean
        v0 = v2.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        androidx.appcompat.widget.DecorContentParent.dismissPopups(v0);
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getWindowCallback -> android.view.Window$Callback
        result = androidx.appcompat.app.AppCompatDelegateImpl.getWindowCallback(v2);
        v0 = result;
        if (v0 == null) goto L_0040;
        v1 = v2.mIsDestroyed; // boolean
        if (v1 != null) goto L_0040;
        v1 = 108;
        android.view.Window$Callback.onPanelClosed(v0, v1, v3);
        v1 = 0;
        v2.mClosingActionMenu = v1; // boolean
        return;
    }

     void setElevation(androidx.cardview.widget.CardViewDelegate p0, float p1) {
        v2 = this;
        v3 = p0;
        v0 = 1;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getPanelState -> androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState
        result = androidx.appcompat.app.AppCompatDelegateImpl.getPanelState(v2, v3, v0);
        v1 = result;
        androidx.appcompat.app.AppCompatDelegateImpl.closePanel(v2, v1, v0);
        return;
    }

     void setMaxElevation(androidx.cardview.widget.CardViewDelegate p0, float p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        if (v5 == null) goto L_0038;
        v0 = v4.featureId; // int
        if (v0 != null) goto L_0038;
        v0 = v3.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        if (v0 == null) goto L_0038;
        // interface: androidx.appcompat.widget.DecorContentParent.isOverflowMenuShowing -> boolean
        result = androidx.appcompat.widget.DecorContentParent.isOverflowMenuShowing(v0);
        v0 = result;
        if (v0 == null) goto L_0038;
        v0 = v4.menu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.app.AppCompatDelegateImpl.checkCloseActionMenu(v3, v0);
        return;
        v0 = v3.mContext; // android.content.Context
        v1 = "window";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v0, v1);
        v0 = result;
        v0 = (android.view.WindowManager) v0;
        v1 = 0;
        if (v0 == null) goto L_007c;
        v2 = v4.isOpen; // boolean
        if (v2 == null) goto L_007c;
        v2 = v4.decorView; // android.view.ViewGroup
        if (v2 == null) goto L_007c;
        v2 = v4.decorView; // android.view.ViewGroup
        android.view.WindowManager.removeView(v0, v2);
        if (v5 == null) goto L_007c;
        v2 = v4.featureId; // int
        androidx.appcompat.app.AppCompatDelegateImpl.callOnPanelClosed(v3, v2, v4, v1);
        v2 = 0;
        v4.isPrepared = v2; // boolean
        v4.isHandled = v2; // boolean
        v4.isOpen = v2; // boolean
        v4.shownPanelView = v1; // android.view.View
        v2 = 1;
        v4.refreshDecorView = v2; // boolean
        v2 = v3.mPreparedPanel; // androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState
        if (v2 != v4) goto L_00a0;
        v3.mPreparedPanel = v1; // androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState
        return;
    }

    public void updatePadding(androidx.cardview.widget.CardViewDelegate p0) {
        v11 = this;
        v12 = p0;
        v13 = v21;
        v14 = v22;
        v15 = v23;
        v0 = v11.mAppCompatViewInflater; // androidx.appcompat.app.AppCompatViewInflater
        v1 = 0;
        if (v0 != null) goto L_00de;
        v0 = v11.mContext; // android.content.Context
        v2 = androidx.appcompat.R$styleable.AppCompatTheme; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v0, v2);
        v0 = result;
        v2 = androidx.appcompat.R$styleable.AppCompatTheme_viewInflaterClass; // static int
        // virtual: android.content.res.TypedArray.getString -> java.lang.String
        result = android.content.res.TypedArray.getString(v0, v2);
        v2 = result;
        if (v2 == null) goto L_00d0;
        v3 = androidx.appcompat.app.AppCompatViewInflater.class;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v3);
        v3 = result;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v3, v2);
        v3 = result;
        if (v3 == null) goto L_0058;
        goto L_00d0;
        // static: java.lang.Class.forName -> java.lang.Class
        result = java.lang.Class.forName(v2);
        v3 = result;
        v4 = new java.lang.Class[v1];
        // virtual: java.lang.Class.getDeclaredConstructor -> java.lang.reflect.Constructor
        result = java.lang.Class.getDeclaredConstructor(v3, v4);
        v4 = result;
        v5 = new java.lang.Object[v1];
        // virtual: java.lang.reflect.Constructor.newInstance -> java.lang.Object
        result = java.lang.reflect.Constructor.newInstance(v4, v5);
        v4 = result;
        v4 = (androidx.appcompat.app.AppCompatViewInflater) v0;
        v11.mAppCompatViewInflater = v4; // androidx.appcompat.app.AppCompatViewInflater
        goto L_00de;
        v3 = exception;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "Failed to instantiate custom view inflater ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v2);
        v5 = ". Falling back to default.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v5 = "AppCompatDelegate";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v5, v4, v3);
        v4 = new androidx.appcompat.app.AppCompatViewInflater();
        v4 = /* new androidx.appcompat.app.AppCompatViewInflater(); */ androidx.appcompat.app.AppCompatViewInflater.<init>(v4);
        v11.mAppCompatViewInflater = v4; // androidx.appcompat.app.AppCompatViewInflater
        goto L_00de;
        v3 = new androidx.appcompat.app.AppCompatViewInflater();
        v3 = /* new androidx.appcompat.app.AppCompatViewInflater(); */ androidx.appcompat.app.AppCompatViewInflater.<init>(v3);
        v11.mAppCompatViewInflater = v3; // androidx.appcompat.app.AppCompatViewInflater
        v0 = 0;
        v8 = androidx.appcompat.app.AppCompatDelegateImpl.IS_PRE_LOLLIPOP; // static boolean
        if (v8 == null) goto L_0118;
        v2 = (v15 instanceof org.xmlpull.v1.XmlPullParser) ? 1 : 0;
        v3 = 1;
        if (v2 == null) goto L_0108;
        v2 = v15;
        v2 = (org.xmlpull.v1.XmlPullParser) v0;
        // interface: org.xmlpull.v1.XmlPullParser.getDepth -> int
        result = org.xmlpull.v1.XmlPullParser.getDepth(v2);
        v2 = result;
        if (v2 <= v3) goto L_0116;
        v1 = 1;
        goto L_0116;
        v1 = v12;
        v1 = (android.view.ViewParent) v0;
        // direct: androidx.appcompat.app.AppCompatDelegateImpl.shouldInheritContext -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.shouldInheritContext(v11, v1);
        v1 = result;
        v0 = v1;
        v2 = v11.mAppCompatViewInflater; // androidx.appcompat.app.AppCompatViewInflater
        v9 = 1;
        // static: androidx.appcompat.widget.VectorEnabledTintResources.shouldBeUsed -> boolean
        result = androidx.appcompat.widget.VectorEnabledTintResources.shouldBeUsed();
        v10 = result;
        v3 = v12;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v7 = v0;
        result = androidx.appcompat.app.AppCompatViewInflater.createView(v2, v3, v4, v5, v6, v7, v8, v9, v10); // android.view.View
        v1 = result;
        return v1;
    }

     void AppCompatDelegateImpl(android.content.res.ColorStateList p0, float p1) {
        v2 = this;
        v0 = v2.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        if (v0 == null) goto L_0012;
        androidx.appcompat.widget.DecorContentParent.dismissPopups(v0);
        v0 = v2.mActionModePopup; // android.widget.PopupWindow
        if (v0 == null) goto L_0054;
        v0 = v2.mWindow; // android.view.Window
        // virtual: android.view.Window.getDecorView -> android.view.View
        result = android.view.Window.getDecorView(v0);
        v0 = result;
        v1 = v2.mShowActionModePopup; // java.lang.Runnable
        // virtual: android.view.View.removeCallbacks -> boolean
        result = android.view.View.removeCallbacks(v0, v1);
        v0 = v2.mActionModePopup; // android.widget.PopupWindow
        // virtual: android.widget.PopupWindow.isShowing -> boolean
        result = android.widget.PopupWindow.isShowing(v0);
        v0 = result;
        if (v0 == null) goto L_004e;
        v0 = v2.mActionModePopup; // android.widget.PopupWindow
        android.widget.PopupWindow.dismiss(v0);
        goto L_004e;
        v0 = exception;
        v0 = 0;
        v2.mActionModePopup = v0; // android.widget.PopupWindow
        androidx.appcompat.app.AppCompatDelegateImpl.endOnGoingFadeAnimation(v2);
        v0 = 0;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getPanelState -> androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState
        result = androidx.appcompat.app.AppCompatDelegateImpl.getPanelState(v2, v0, v0);
        v0 = result;
        if (v0 == null) goto L_007a;
        v1 = v0.menu; // androidx.appcompat.view.menu.MenuBuilder
        if (v1 == null) goto L_007a;
        v1 = v0.menu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.close(v1);
        return;
    }

     android.graphics.PorterDuffColorFilter createTintFilter(android.content.res.ColorStateList p0, android.graphics.PorterDuff$Mode p1) {
        v4 = this;
        v5 = p0;
        v0 = v4.mOriginalWindowCallback; // android.view.Window$Callback
        v1 = (v0 instanceof androidx.core.view.KeyEventDispatcher$Component) ? 1 : 0;
        v2 = 1;
        if (v1 != null) goto L_001e;
        v0 = (v0 instanceof androidx.appcompat.app.AppCompatDialog) ? 1 : 0;
        if (v0 == null) goto L_003c;
        v0 = v4.mWindow; // android.view.Window
        // virtual: android.view.Window.getDecorView -> android.view.View
        result = android.view.Window.getDecorView(v0);
        v0 = result;
        if (v0 == null) goto L_003c;
        // static: androidx.core.view.KeyEventDispatcher.dispatchBeforeHierarchy -> boolean
        result = androidx.core.view.KeyEventDispatcher.dispatchBeforeHierarchy(v0, v5);
        v1 = result;
        if (v1 == null) goto L_003c;
        return v2;
        // virtual: android.view.KeyEvent.getKeyCode -> int
        result = android.view.KeyEvent.getKeyCode(v5);
        v0 = result;
        v1 = 82;
        if (v0 != v1) goto L_005e;
        v0 = v4.mOriginalWindowCallback; // android.view.Window$Callback
        // interface: android.view.Window$Callback.dispatchKeyEvent -> boolean
        result = android.view.Window$Callback.dispatchKeyEvent(v0, v5);
        v0 = result;
        if (v0 == null) goto L_005e;
        return v2;
        // virtual: android.view.KeyEvent.getKeyCode -> int
        result = android.view.KeyEvent.getKeyCode(v5);
        v0 = result;
        // virtual: android.view.KeyEvent.getAction -> int
        result = android.view.KeyEvent.getAction(v5);
        v1 = result;
        if (v1 != null) goto L_0074;
        goto L_0076;
        v2 = 0;
        if (v2 == null) goto L_0084;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.onKeyDown -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.onKeyDown(v4, v0, v5);
        v3 = result;
        goto L_008c;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.onKeyUp -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.onKeyUp(v4, v0, v5);
        v3 = result;
        return v3;
    }

     void draw(android.graphics.Canvas p0) {
        v4 = this;
        v5 = p0;
        v0 = 1;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getPanelState -> androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState
        result = androidx.appcompat.app.AppCompatDelegateImpl.getPanelState(v4, v5, v0);
        v1 = result;
        v2 = 0;
        v3 = v1.menu; // androidx.appcompat.view.menu.MenuBuilder
        if (v3 == null) goto L_0056;
        v3 = new android.os.Bundle();
        v3 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v3);
        v2 = v3;
        v3 = v1.menu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.saveActionViewStates(v3, v2);
        // virtual: android.os.Bundle.size -> int
        result = android.os.Bundle.size(v2);
        v3 = result;
        if (v3 <= 0) goto L_0042;
        v1.frozenActionViewState = v2; // android.os.Bundle
        v3 = v1.menu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.stopDispatchingItemsChanged(v3);
        v3 = v1.menu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.clear(v3);
        v1.refreshMenuContent = v0; // boolean
        v1.refreshDecorView = v0; // boolean
        v0 = 108;
        if (v5 == v0) goto L_006a;
        if (v5 != null) goto L_008c;
        v0 = v4.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        if (v0 == null) goto L_008c;
        v0 = 0;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getPanelState -> androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState
        result = androidx.appcompat.app.AppCompatDelegateImpl.getPanelState(v4, v0, v0);
        v1 = result;
        if (v1 == null) goto L_008c;
        v1.isPrepared = v0; // boolean
        v0 = 0;
        // direct: androidx.appcompat.app.AppCompatDelegateImpl.preparePanel -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.preparePanel(v4, v1, v0);
        return;
    }

     android.graphics.Rect getBounds() {
        v1 = this;
        v0 = v1.mFadeAnim; // androidx.core.view.ViewPropertyAnimatorCompat
        if (v0 == null) goto L_0012;
        androidx.core.view.ViewPropertyAnimatorCompat.cancel(v0);
        return;
    }

     void getOutline(android.graphics.Outline p0) {
        v5 = this;
        v6 = p0;
        v0 = v5.mPanels; // androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState[]
        if (v0 == null) goto L_0014;
        v1 = v0.length;
        goto L_0016;
        v1 = 0;
        v2 = 0;
        if (v2 >= v1) goto L_0034;
        v3 = v0[v0];
        if (v3 == null) goto L_002e;
        v4 = v3.menu; // androidx.appcompat.view.menu.MenuBuilder
        if (v4 != v6) goto L_002e;
        return v3;
        v2 = v2 + 1;
        goto L_0018;
        v2 = 0;
        return v2;
    }

    public float getPadding() {
        v1 = this;
        v2 = v7;
        androidx.appcompat.app.AppCompatDelegateImpl.ensureSubDecor(v1);
        v0 = v1.mWindow; // android.view.Window
        // virtual: android.view.Window.findViewById -> android.view.View
        result = android.view.Window.findViewById(v0, v2);
        v0 = result;
        return v0;
    }

    final float getRadius() {
        v2 = this;
        v0 = 0;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getSupportActionBar -> androidx.appcompat.app.ActionBar
        result = androidx.appcompat.app.AppCompatDelegateImpl.getSupportActionBar(v2);
        v1 = result;
        if (v1 == null) goto L_001a;
        // virtual: androidx.appcompat.app.ActionBar.getThemedContext -> android.content.Context
        result = androidx.appcompat.app.ActionBar.getThemedContext(v1);
        v0 = result;
        if (v0 != null) goto L_0022;
        v0 = v2.mContext; // android.content.Context
        return v0;
    }

    final int[] getState() {
        v1 = this;
        androidx.appcompat.app.AppCompatDelegateImpl.ensureAutoNightModeManager(v1);
        v0 = v1.mAutoNightModeManager; // androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager
        return v0;
    }

    public final boolean isStateful() {
        v1 = this;
        v0 = new androidx.appcompat.app.AppCompatDelegateImpl$ActionBarDrawableToggleImpl();
        v0 = /* new androidx.appcompat.app.AppCompatDelegateImpl$ActionBarDrawableToggleImpl(v1); */ androidx.appcompat.app.AppCompatDelegateImpl$ActionBarDrawableToggleImpl.<init>(v0, v1);
        return v0;
    }

    public void onBoundsChange(android.graphics.Rect p0) {
        v2 = this;
        v0 = v2.mMenuInflater; // android.view.MenuInflater
        if (v0 != null) goto L_0036;
        androidx.appcompat.app.AppCompatDelegateImpl.initWindowDecorActionBar(v2);
        v0 = new androidx.appcompat.view.SupportMenuInflater();
        v1 = v2.mActionBar; // androidx.appcompat.app.ActionBar
        if (v1 == null) goto L_0028;
        // virtual: androidx.appcompat.app.ActionBar.getThemedContext -> android.content.Context
        result = androidx.appcompat.app.ActionBar.getThemedContext(v1);
        v1 = result;
        goto L_002c;
        v1 = v2.mContext; // android.content.Context
        v0 = /* new androidx.appcompat.view.SupportMenuInflater(v1); */ androidx.appcompat.view.SupportMenuInflater.<init>(v0, v1);
        v2.mMenuInflater = v0; // android.view.MenuInflater
        v0 = v2.mMenuInflater; // android.view.MenuInflater
        return v0;
    }

    protected void setAlpha(int p0) {
        v4 = this;
        v5 = p0;
        v6 = v12;
        v0 = v4.mPanels; // androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState[]
        v1 = v0;
        if (v0 == null) goto L_001c;
        v0 = v1.length;
        if (v0 > v5) goto L_0038;
        v0 = v5 + 1;
        v0 = new androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState[v0];
        if (v1 == null) goto L_0032;
        v2 = v1.length;
        v3 = 0;
        java.lang.System.arraycopy(v1, v3, v0, v3, v2);
        v1 = v0;
        v4.mPanels = v0; // androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState[]
        v0 = v0[v1];
        if (v0 != null) goto L_0050;
        v2 = new androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState();
        v2 = /* new androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState(v5); */ androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState.<init>(v2, v5);
        v0 = v2;
        v0[v1] = v2;
        return v0;
    }

     void setBackground(android.content.res.ColorStateList p0) {
        v1 = this;
        v0 = v1.mSubDecor; // android.view.ViewGroup
        return v0;
    }

    public void setColor(android.content.res.ColorStateList p0) {
        v1 = this;
        androidx.appcompat.app.AppCompatDelegateImpl.initWindowDecorActionBar(v1);
        v0 = v1.mActionBar; // androidx.appcompat.app.ActionBar
        return v0;
    }

    final void setColorFilter(android.graphics.ColorFilter p0) {
        v2 = this;
        v0 = v2.mOriginalWindowCallback; // android.view.Window$Callback
        v1 = (v0 instanceof android.app.Activity) ? 1 : 0;
        if (v1 == null) goto L_001e;
        v0 = (android.app.Activity) v0;
        // virtual: android.app.Activity.getTitle -> java.lang.CharSequence
        result = android.app.Activity.getTitle(v0);
        v0 = result;
        return v0;
        v0 = v2.mTitle; // java.lang.CharSequence
        return v0;
    }

    final void setPadding(float p0, boolean p1, boolean p2) {
        v1 = this;
        v0 = v1.mWindow; // android.view.Window
        // virtual: android.view.Window.getCallback -> android.view.Window$Callback
        result = android.view.Window.getCallback(v0);
        v0 = result;
        return v0;
    }

    public void setRadius(float p0) {
        v2 = this;
        v3 = p0;
        v0 = 0;
        // direct: androidx.appcompat.app.AppCompatDelegateImpl.sanitizeWindowFeatureId -> int
        result = androidx.appcompat.app.AppCompatDelegateImpl.sanitizeWindowFeatureId(v2, v3);
        v1 = result;
        switch (v1) { /* packed/sparse-switch */ }
        goto L_003c;
        v0 = v2.mOverlayActionBar; // boolean
        goto L_003c;
        v0 = v2.mHasActionBar; // boolean
        goto L_003c;
        v0 = v2.mOverlayActionMode; // boolean
        goto L_003c;
        v0 = v2.mFeatureIndeterminateProgress; // boolean
        goto L_003c;
        v0 = v2.mFeatureProgress; // boolean
        goto L_003c;
        v0 = v2.mWindowNoTitle; // boolean
        if (v0 != null) goto L_0056;
        v1 = v2.mWindow; // android.view.Window
        // virtual: android.view.Window.hasFeature -> boolean
        result = android.view.Window.hasFeature(v1, v3);
        v1 = result;
        if (v1 == null) goto L_0052;
        goto L_0056;
        v1 = 0;
        goto L_0058;
        v1 = 1;
        return v1;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = result;
        android.app.ActivityManager$MemoryInfo.availMem = v0; // static long
        android.app.ActivityManager$MemoryInfo.availMem = v0; // static long
        v0 = 0;
        return v0;
        v0 = exception;
        v0 = result;
        v0 = v0;
        v0 = v0;
    }

    static {
        v3 = v7;
        v0 = v3.mContext; // android.content.Context
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v0);
        v0 = result;
        // virtual: android.view.LayoutInflater.getFactory -> android.view.LayoutInflater$Factory
        result = android.view.LayoutInflater.getFactory(v0);
        v1 = result;
        if (v1 != null) goto L_0024;
        androidx.core.view.LayoutInflaterCompat.setFactory2(v0, v3);
        goto L_0046;
        // virtual: android.view.LayoutInflater.getFactory2 -> android.view.LayoutInflater$Factory2
        result = android.view.LayoutInflater.getFactory2(v0);
        v1 = result;
        v1 = (v1 instanceof androidx.appcompat.app.AppCompatDelegateImpl) ? 1 : 0;
        if (v1 != null) goto L_0046;
        v1 = "AppCompatDelegate";
        v2 = "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v2);
        return;
    }

    public void AppCompatDelegateImpl(android.content.res.Resources p0, android.content.res.ColorStateList p1, float p2, float p3, float p4) {
        v2 = this;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getSupportActionBar -> androidx.appcompat.app.ActionBar
        result = androidx.appcompat.app.AppCompatDelegateImpl.getSupportActionBar(v2);
        v0 = result;
        if (v0 == null) goto L_001e;
        // virtual: androidx.appcompat.app.ActionBar.invalidateOptionsMenu -> boolean
        result = androidx.appcompat.app.ActionBar.invalidateOptionsMenu(v0);
        v1 = result;
        if (v1 == null) goto L_001e;
        return;
        v1 = 0;
        androidx.appcompat.app.AppCompatDelegateImpl.invalidatePanelMenu(v2, v1);
        return;
    }

    public void buildShadowCorners() {
        v1 = this;
        v0 = v1.mHandleNativeActionModes; // boolean
        return v0;
    }

     float calculateHorizontalPadding(float p0, float p1, boolean p2) {
        v3 = this;
        v4 = p0;
        v0 = -1;
        switch (v4) { /* packed/sparse-switch */ }
        return v4;
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 23;
        if (v1 < v2) goto L_0040;
        v1 = v3.mContext; // android.content.Context
        v2 = android.app.UiModeManager.class;
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v1, v2);
        v1 = result;
        v1 = (android.app.UiModeManager) v0;
        // virtual: android.app.UiModeManager.getNightMode -> int
        result = android.app.UiModeManager.getNightMode(v1);
        v2 = result;
        if (v2 != null) goto L_0040;
        return v0;
        androidx.appcompat.app.AppCompatDelegateImpl.ensureAutoNightModeManager(v3);
        v0 = v3.mAutoNightModeManager; // androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager.getApplyableNightMode -> int
        result = androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager.getApplyableNightMode(v0);
        v0 = result;
        return v0;
        return v0;
        v0 = v65436;
        // op_0xff
        // filled-new-array/range byte()
    }

     float calculateVerticalPadding(float p0, float p1, boolean p2) {
        v3 = this;
        v0 = v3.mActionMode; // androidx.appcompat.view.ActionMode
        v1 = 1;
        if (v0 == null) goto L_0016;
        androidx.appcompat.view.ActionMode.finish(v0);
        return v1;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getSupportActionBar -> androidx.appcompat.app.ActionBar
        result = androidx.appcompat.app.AppCompatDelegateImpl.getSupportActionBar(v3);
        v0 = result;
        if (v0 == null) goto L_0030;
        // virtual: androidx.appcompat.app.ActionBar.collapseActionView -> boolean
        result = androidx.appcompat.app.ActionBar.collapseActionView(v0);
        v2 = result;
        if (v2 == null) goto L_0030;
        return v1;
        v1 = 0;
        return v1;
    }

    public void draw(android.graphics.Canvas p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mHasActionBar; // boolean
        if (v0 == null) goto L_002a;
        v0 = v2.mSubDecorInstalled; // boolean
        if (v0 == null) goto L_002a;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getSupportActionBar -> androidx.appcompat.app.ActionBar
        result = androidx.appcompat.app.AppCompatDelegateImpl.getSupportActionBar(v2);
        v0 = result;
        if (v0 == null) goto L_002a;
        androidx.appcompat.app.ActionBar.onConfigurationChanged(v0, v3);
        // static: androidx.appcompat.widget.AppCompatDrawableManager.get -> androidx.appcompat.widget.AppCompatDrawableManager
        result = androidx.appcompat.widget.AppCompatDrawableManager.get();
        v0 = result;
        v1 = v2.mContext; // android.content.Context
        androidx.appcompat.widget.AppCompatDrawableManager.onConfigurationChanged(v0, v1);
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.applyDayNight -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.applyDayNight(v2);
        return;
    }

    public void drawShadow(android.graphics.Canvas p0) {
        v0 = 1248;
        noxid.fox.sckit.VMPPBridge.i_L_V(v0, this, p0);
        return;
    }

    public final android.graphics.Rect getBounds() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.createView -> android.view.View
        result = androidx.appcompat.app.AppCompatDelegateImpl.createView(v1, v2, v3, v4, v5);
        v0 = result;
        return v0;
    }

    public android.content.res.ColorStateList getColor() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = 0;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.onCreateView -> android.view.View
        result = androidx.appcompat.app.AppCompatDelegateImpl.onCreateView(v1, v0, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public float getCornerRadius() {
        v2 = this;
        v0 = v2.mInvalidatePanelMenuPosted; // boolean
        if (v0 == null) goto L_0022;
        v0 = v2.mWindow; // android.view.Window
        // virtual: android.view.Window.getDecorView -> android.view.View
        result = android.view.Window.getDecorView(v0);
        v0 = result;
        v1 = v2.mInvalidatePanelMenuRunnable; // java.lang.Runnable
        // virtual: android.view.View.removeCallbacks -> boolean
        result = android.view.View.removeCallbacks(v0, v1);
        v0 = 1;
        v2.mIsDestroyed = v0; // boolean
        v0 = v2.mActionBar; // androidx.appcompat.app.ActionBar
        if (v0 == null) goto L_0036;
        androidx.appcompat.app.ActionBar.onDestroy(v0);
        v0 = v2.mAutoNightModeManager; // androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager
        if (v0 == null) goto L_0044;
        androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager.cleanup(v0);
        return;
    }

     void getMaxShadowAndCornerPadding(android.graphics.Rect p0) {
        v3 = this;
        v4 = p0;
        v5 = v11;
        v0 = 1;
        v1 = 0;
        switch (v4) { /* packed/sparse-switch */ }
        goto L_0038;
        // direct: androidx.appcompat.app.AppCompatDelegateImpl.onKeyDownPanel -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.onKeyDownPanel(v3, v1, v5);
        return v0;
        // virtual: android.view.KeyEvent.getFlags -> int
        result = android.view.KeyEvent.getFlags(v5);
        v2 = result;
        v2 = v2 & 128;
        if (v2 == null) goto L_0032;
        goto L_0034;
        v0 = 0;
        v3.mLongPressBackDown = v0; // boolean
        return v1;
        v0 = v4;
        v0 = v0.availMem; // long
        v0 = v0;
        v0 = v0;
    }

     float getMinHeight() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getSupportActionBar -> androidx.appcompat.app.ActionBar
        result = androidx.appcompat.app.AppCompatDelegateImpl.getSupportActionBar(v5);
        v0 = result;
        v1 = 1;
        if (v0 == null) goto L_0028;
        // virtual: androidx.appcompat.app.ActionBar.onKeyShortcut -> boolean
        result = androidx.appcompat.app.ActionBar.onKeyShortcut(v0, v6, v7);
        v2 = result;
        if (v2 == null) goto L_0028;
        return v1;
        v2 = v5.mPreparedPanel; // androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState
        if (v2 == null) goto L_0052;
        // virtual: android.view.KeyEvent.getKeyCode -> int
        result = android.view.KeyEvent.getKeyCode(v7);
        v3 = result;
        // direct: androidx.appcompat.app.AppCompatDelegateImpl.performPanelShortcut -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.performPanelShortcut(v5, v2, v3, v7, v1);
        v2 = result;
        if (v2 == null) goto L_0052;
        v3 = v5.mPreparedPanel; // androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState
        if (v3 == null) goto L_0050;
        v3.isHandled = v1; // boolean
        return v1;
        v2 = v5.mPreparedPanel; // androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState
        v3 = 0;
        if (v2 != null) goto L_0084;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getPanelState -> androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState
        result = androidx.appcompat.app.AppCompatDelegateImpl.getPanelState(v5, v3, v1);
        v2 = result;
        // direct: androidx.appcompat.app.AppCompatDelegateImpl.preparePanel -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.preparePanel(v5, v2, v7);
        // virtual: android.view.KeyEvent.getKeyCode -> int
        result = android.view.KeyEvent.getKeyCode(v7);
        v4 = result;
        // direct: androidx.appcompat.app.AppCompatDelegateImpl.performPanelShortcut -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.performPanelShortcut(v5, v2, v4, v7, v1);
        v4 = result;
        v2.isPrepared = v3; // boolean
        if (v4 == null) goto L_0084;
        return v1;
        return v3;
    }

     float getMinWidth() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = 1;
        v1 = 0;
        switch (v6) { /* packed/sparse-switch */ }
        goto L_0056;
        // direct: androidx.appcompat.app.AppCompatDelegateImpl.onKeyUpPanel -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.onKeyUpPanel(v5, v1, v7);
        return v0;
        v2 = v5.mLongPressBackDown; // boolean
        v5.mLongPressBackDown = v1; // boolean
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getPanelState -> androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState
        result = androidx.appcompat.app.AppCompatDelegateImpl.getPanelState(v5, v1, v1);
        v3 = result;
        if (v3 == null) goto L_0048;
        v4 = v3.isOpen; // boolean
        if (v4 == null) goto L_0048;
        if (v2 != null) goto L_0046;
        androidx.appcompat.app.AppCompatDelegateImpl.closePanel(v5, v3, v0);
        return v0;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.onBackPressed -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.onBackPressed(v5);
        v4 = result;
        if (v4 == null) goto L_0056;
        return v0;
        return v1;
        v0 = v4;
        v0 = v0.availMem; // long
        v0 = v0;
        v0 = v0;
    }

    public boolean getPadding(android.graphics.Rect p0) {
        v3 = this;
        v4 = p0;
        v5 = v11;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getWindowCallback -> android.view.Window$Callback
        result = androidx.appcompat.app.AppCompatDelegateImpl.getWindowCallback(v3);
        v0 = result;
        if (v0 == null) goto L_0042;
        v1 = v3.mIsDestroyed; // boolean
        if (v1 != null) goto L_0042;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getRootMenu -> androidx.appcompat.view.menu.MenuBuilder
        result = androidx.appcompat.view.menu.MenuBuilder.getRootMenu(v4);
        v1 = result;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.findMenuPanel -> androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState
        result = androidx.appcompat.app.AppCompatDelegateImpl.findMenuPanel(v3, v1);
        v1 = result;
        if (v1 == null) goto L_0042;
        v2 = v1.featureId; // int
        // interface: android.view.Window$Callback.onMenuItemSelected -> boolean
        result = android.view.Window$Callback.onMenuItemSelected(v0, v2, v5);
        v2 = result;
        return v2;
        v1 = 0;
        return v1;
    }

    public float getShadowSize() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        androidx.appcompat.app.AppCompatDelegateImpl.reopenMenu(v1, v2, v0);
        return;
    }

     int[] getState() {
        v2 = this;
        v3 = v8;
        v0 = 108;
        if (v3 != v0) goto L_0024;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getSupportActionBar -> androidx.appcompat.app.ActionBar
        result = androidx.appcompat.app.AppCompatDelegateImpl.getSupportActionBar(v2);
        v0 = result;
        if (v0 == null) goto L_0024;
        v1 = 1;
        androidx.appcompat.app.ActionBar.dispatchMenuVisibilityChanged(v0, v1);
        return;
    }

     void invalidateSelf() {
        v3 = this;
        v4 = v9;
        v0 = 0;
        v1 = 108;
        if (v4 != v1) goto L_0026;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getSupportActionBar -> androidx.appcompat.app.ActionBar
        result = androidx.appcompat.app.AppCompatDelegateImpl.getSupportActionBar(v3);
        v1 = result;
        if (v1 == null) goto L_0044;
        androidx.appcompat.app.ActionBar.dispatchMenuVisibilityChanged(v1, v0);
        goto L_0044;
        if (v4 != null) goto L_0044;
        v1 = 1;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getPanelState -> androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState
        result = androidx.appcompat.app.AppCompatDelegateImpl.getPanelState(v3, v4, v1);
        v1 = result;
        v2 = v1.isOpen; // boolean
        if (v2 == null) goto L_0046;
        androidx.appcompat.app.AppCompatDelegateImpl.closePanel(v3, v1, v0);
        goto L_0046;
        return;
    }

    public boolean isStateful() {
        v0 = this;
        v1 = v6;
        androidx.appcompat.app.AppCompatDelegateImpl.ensureSubDecor(v0);
        return;
    }

    public void onBoundsChange(android.graphics.Rect p0) {
        v2 = this;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getSupportActionBar -> androidx.appcompat.app.ActionBar
        result = androidx.appcompat.app.AppCompatDelegateImpl.getSupportActionBar(v2);
        v0 = result;
        if (v0 == null) goto L_0018;
        v1 = 1;
        androidx.appcompat.app.ActionBar.setShowHideAnimationEnabled(v0, v1);
        return;
    }

    public boolean onStateChange(int[] p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mLocalNightMode; // int
        v1 = -100;
        if (v0 == v1) goto L_0020;
        v1 = "appcompat:local_night_mode";
        android.os.Bundle.putInt(v3, v1, v0);
        return;
    }

    public void setAddPaddingForCorners(boolean p0) {
        v0 = this;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.applyDayNight -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.applyDayNight(v0);
        return;
    }

    public void setAlpha(int p0) {
        v2 = this;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getSupportActionBar -> androidx.appcompat.app.ActionBar
        result = androidx.appcompat.app.AppCompatDelegateImpl.getSupportActionBar(v2);
        v0 = result;
        if (v0 == null) goto L_0018;
        v1 = 0;
        androidx.appcompat.app.ActionBar.setShowHideAnimationEnabled(v0, v1);
        v1 = v2.mAutoNightModeManager; // androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager
        if (v1 == null) goto L_0026;
        androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager.cleanup(v1);
        return;
    }

     void setBackground(android.content.res.ColorStateList p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    final void setColorFilter(android.graphics.ColorFilter p0) {
        v1 = this;
        v0 = v1.mActionBar; // androidx.appcompat.app.ActionBar
        return v0;
    }

    public void setShadowSize(float p0, float p1) {
        v3 = this;
        v4 = p0;
        // direct: androidx.appcompat.app.AppCompatDelegateImpl.sanitizeWindowFeatureId -> int
        result = androidx.appcompat.app.AppCompatDelegateImpl.sanitizeWindowFeatureId(v3, v4);
        v4 = result;
        v0 = v3.mWindowNoTitle; // boolean
        v1 = 0;
        if (v0 == null) goto L_0024;
        v0 = 108;
        if (v4 != v0) goto L_0024;
        return v1;
        v0 = v3.mHasActionBar; // boolean
        v2 = 1;
        if (v0 == null) goto L_0036;
        if (v4 != v2) goto L_0036;
        v3.mHasActionBar = v1; // boolean
        switch (v4) { /* packed/sparse-switch */ }
        v0 = v3.mWindow; // android.view.Window
        // virtual: android.view.Window.requestFeature -> boolean
        result = android.view.Window.requestFeature(v0, v4);
        v0 = result;
        return v0;
        androidx.appcompat.app.AppCompatDelegateImpl.throwFeatureRequestIfSubDecorInstalled(v3);
        v3.mOverlayActionBar = v2; // boolean
        return v2;
        androidx.appcompat.app.AppCompatDelegateImpl.throwFeatureRequestIfSubDecorInstalled(v3);
        v3.mHasActionBar = v2; // boolean
        return v2;
        androidx.appcompat.app.AppCompatDelegateImpl.throwFeatureRequestIfSubDecorInstalled(v3);
        v3.mOverlayActionMode = v2; // boolean
        return v2;
        androidx.appcompat.app.AppCompatDelegateImpl.throwFeatureRequestIfSubDecorInstalled(v3);
        v3.mFeatureIndeterminateProgress = v2; // boolean
        return v2;
        androidx.appcompat.app.AppCompatDelegateImpl.throwFeatureRequestIfSubDecorInstalled(v3);
        v3.mFeatureProgress = v2; // boolean
        return v2;
        androidx.appcompat.app.AppCompatDelegateImpl.throwFeatureRequestIfSubDecorInstalled(v3);
        v3.mWindowNoTitle = v2; // boolean
        return v2;
        v0 = v0;
        v0 = v0;
        v0 = v0;
        v0 = result;
        android.app.ActivityManager$MemoryInfo.availMem = v0; // static long
        android.app.ActivityManager$MemoryInfo.availMem = v0; // static long
        goto L_00b0;
        v0 = new byte();
        v0 = byte.class;
        v0 = 0L;
        return v0;
        v0 = result;
    }

    public void AppCompatDelegateImpl(androidx.collection.ArrayMap p0) {
        v2 = this;
        v3 = p0;
        androidx.appcompat.app.AppCompatDelegateImpl.ensureSubDecor(v2);
        v0 = v2.mSubDecor; // android.view.ViewGroup
        v1 = 16908290;
        // virtual: android.view.ViewGroup.findViewById -> android.view.View
        result = android.view.ViewGroup.findViewById(v0, v1);
        v0 = result;
        v0 = (android.view.ViewGroup) v0;
        android.view.ViewGroup.removeAllViews(v0);
        v1 = v2.mContext; // android.content.Context
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v1);
        v1 = result;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v1, v3, v0);
        v1 = v2.mOriginalWindowCallback; // android.view.Window$Callback
        android.view.Window$Callback.onContentChanged(v1);
        return;
    }

    public void colClear() {
        v2 = this;
        v3 = v8;
        androidx.appcompat.app.AppCompatDelegateImpl.ensureSubDecor(v2);
        v0 = v2.mSubDecor; // android.view.ViewGroup
        v1 = 16908290;
        // virtual: android.view.ViewGroup.findViewById -> android.view.View
        result = android.view.ViewGroup.findViewById(v0, v1);
        v0 = result;
        v0 = (android.view.ViewGroup) v0;
        android.view.ViewGroup.removeAllViews(v0);
        android.view.ViewGroup.addView(v0, v3);
        v1 = v2.mOriginalWindowCallback; // android.view.Window$Callback
        android.view.Window$Callback.onContentChanged(v1);
        return;
    }

    public java.lang.Object colGetEntry(int p0, int p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        androidx.appcompat.app.AppCompatDelegateImpl.ensureSubDecor(v2);
        v0 = v2.mSubDecor; // android.view.ViewGroup
        v1 = 16908290;
        // virtual: android.view.ViewGroup.findViewById -> android.view.View
        result = android.view.ViewGroup.findViewById(v0, v1);
        v0 = result;
        v0 = (android.view.ViewGroup) v0;
        android.view.ViewGroup.removeAllViews(v0);
        android.view.ViewGroup.addView(v0, v3, v4);
        v1 = v2.mOriginalWindowCallback; // android.view.Window$Callback
        android.view.Window$Callback.onContentChanged(v1);
        return;
    }

    public java.util.Map colGetMap() {
        v0 = this;
        v1 = v6;
        v0.mHandleNativeActionModes = v1; // boolean
        return;
    }

    public int colGetSize() {
        v2 = this;
        v3 = v8;
        switch (v3) { /* packed/sparse-switch */ }
        v0 = "AppCompatDelegate";
        v1 = "setLocalNightMode() called with an unknown mode";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v0, v1);
        goto L_003c;
        v0 = v2.mLocalNightMode; // int
        if (v0 == v3) goto L_003c;
        v2.mLocalNightMode = v3; // int
        v0 = v2.mApplyDayNightCalled; // boolean
        if (v0 == null) goto L_003c;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.applyDayNight -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.applyDayNight(v2);
        return;
        v0 = v0;
        // op_0xff
        // op_0xff
        v0 = exception;
        v0 = exception;
        v0 = exception;
        v0 = exception;
    }

    public int colIndexOfKey(java.lang.Object p0) {
        v4 = this;
        v5 = p0;
        v0 = v4.mOriginalWindowCallback; // android.view.Window$Callback
        v0 = (v0 instanceof android.app.Activity) ? 1 : 0;
        if (v0 != null) goto L_0016;
        return;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getSupportActionBar -> androidx.appcompat.app.ActionBar
        result = androidx.appcompat.app.AppCompatDelegateImpl.getSupportActionBar(v4);
        v0 = result;
        v1 = (v0 instanceof androidx.appcompat.app.WindowDecorActionBar) ? 1 : 0;
        if (v1 != null) goto L_008a;
        v1 = 0;
        v4.mMenuInflater = v1; // android.view.MenuInflater
        if (v0 == null) goto L_0036;
        androidx.appcompat.app.ActionBar.onDestroy(v0);
        if (v5 == null) goto L_0070;
        v1 = new androidx.appcompat.app.ToolbarActionBar();
        v2 = v4.mOriginalWindowCallback; // android.view.Window$Callback
        v2 = (android.app.Activity) v0;
        // virtual: android.app.Activity.getTitle -> java.lang.CharSequence
        result = android.app.Activity.getTitle(v2);
        v2 = result;
        v3 = v4.mAppCompatWindowCallback; // android.view.Window$Callback
        v1 = /* new androidx.appcompat.app.ToolbarActionBar(v5, v2, v3); */ androidx.appcompat.app.ToolbarActionBar.<init>(v1, v5, v2, v3);
        v4.mActionBar = v1; // androidx.appcompat.app.ActionBar
        v2 = v4.mWindow; // android.view.Window
        // virtual: androidx.appcompat.app.ToolbarActionBar.getWrappedWindowCallback -> android.view.Window$Callback
        result = androidx.appcompat.app.ToolbarActionBar.getWrappedWindowCallback(v1);
        v3 = result;
        android.view.Window.setCallback(v2, v3);
        goto L_0082;
        v4.mActionBar = v1; // androidx.appcompat.app.ActionBar
        v1 = v4.mWindow; // android.view.Window
        v2 = v4.mAppCompatWindowCallback; // android.view.Window$Callback
        android.view.Window.setCallback(v1, v2);
        androidx.appcompat.app.AppCompatDelegateImpl.invalidateOptionsMenu(v4);
        return;
        v1 = new java.lang.IllegalStateException();
        v2 = "This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.";
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
    }

    public final int colIndexOfValue(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v1.mTitle = v2; // java.lang.CharSequence
        v0 = v1.mDecorContentParent; // androidx.appcompat.widget.DecorContentParent
        if (v0 == null) goto L_001c;
        androidx.appcompat.widget.DecorContentParent.setWindowTitle(v0, v2);
        goto L_0046;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.peekSupportActionBar -> androidx.appcompat.app.ActionBar
        result = androidx.appcompat.app.AppCompatDelegateImpl.peekSupportActionBar(v1);
        v0 = result;
        if (v0 == null) goto L_0038;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.peekSupportActionBar -> androidx.appcompat.app.ActionBar
        result = androidx.appcompat.app.AppCompatDelegateImpl.peekSupportActionBar(v1);
        v0 = result;
        androidx.appcompat.app.ActionBar.setWindowTitle(v0, v2);
        goto L_0046;
        v0 = v1.mTitleView; // android.widget.TextView
        if (v0 == null) goto L_0046;
        android.widget.TextView.setText(v0, v2);
        return;
    }

    final void colPut(java.lang.Object p0, java.lang.Object p1) {
        v1 = this;
        v0 = v1.mSubDecorInstalled; // boolean
        if (v0 == null) goto L_0024;
        v0 = v1.mSubDecor; // android.view.ViewGroup
        if (v0 == null) goto L_0024;
        // static: androidx.core.view.ViewCompat.isLaidOut -> boolean
        result = androidx.core.view.ViewCompat.isLaidOut(v0);
        v0 = result;
        if (v0 == null) goto L_0024;
        v0 = 1;
        goto L_0026;
        v0 = 0;
        return v0;
    }

    public void AppCompatDelegateImpl() {
        v4 = this;
        v5 = v10;
        if (v5 == null) goto L_0068;
        v0 = v4.mActionMode; // androidx.appcompat.view.ActionMode
        if (v0 == null) goto L_001a;
        androidx.appcompat.view.ActionMode.finish(v0);
        v0 = new androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9();
        v0 = /* new androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9(v4, v5); */ androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9.<init>(v0, v4, v5);
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getSupportActionBar -> androidx.appcompat.app.ActionBar
        result = androidx.appcompat.app.AppCompatDelegateImpl.getSupportActionBar(v4);
        v1 = result;
        if (v1 == null) goto L_004e;
        // virtual: androidx.appcompat.app.ActionBar.startActionMode -> androidx.appcompat.view.ActionMode
        result = androidx.appcompat.app.ActionBar.startActionMode(v1, v0);
        v2 = result;
        v4.mActionMode = v2; // androidx.appcompat.view.ActionMode
        if (v2 == null) goto L_004e;
        v3 = v4.mAppCompatCallback; // androidx.appcompat.app.AppCompatCallback
        if (v3 == null) goto L_004e;
        androidx.appcompat.app.AppCompatCallback.onSupportActionModeStarted(v3, v2);
        v2 = v4.mActionMode; // androidx.appcompat.view.ActionMode
        if (v2 != null) goto L_0062;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.startSupportActionModeFromWindow -> androidx.appcompat.view.ActionMode
        result = androidx.appcompat.app.AppCompatDelegateImpl.startSupportActionModeFromWindow(v4, v0);
        v2 = result;
        v4.mActionMode = v2; // androidx.appcompat.view.ActionMode
        v2 = v4.mActionMode; // androidx.appcompat.view.ActionMode
        return v2;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "ActionMode callback can not be null.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

     void AppCompatDelegateImpl(int p0) {
        v10 = this;
        v11 = p0;
        androidx.appcompat.app.AppCompatDelegateImpl.endOnGoingFadeAnimation(v10);
        v0 = v10.mActionMode; // androidx.appcompat.view.ActionMode
        if (v0 == null) goto L_001c;
        androidx.appcompat.view.ActionMode.finish(v0);
        v0 = (v11 instanceof androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9) ? 1 : 0;
        if (v0 != null) goto L_0030;
        v0 = new androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9();
        v0 = /* new androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9(v10, v11); */ androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9.<init>(v0, v10, v11);
        v11 = v0;
        v0 = 0;
        v1 = v10.mAppCompatCallback; // androidx.appcompat.app.AppCompatCallback
        if (v1 == null) goto L_0050;
        v2 = v10.mIsDestroyed; // boolean
        if (v2 != null) goto L_0050;
        // interface: androidx.appcompat.app.AppCompatCallback.onWindowStartingSupportActionMode -> androidx.appcompat.view.ActionMode
        result = androidx.appcompat.app.AppCompatCallback.onWindowStartingSupportActionMode(v1, v11);
        v1 = result;
        v0 = v1;
        goto L_0050;
        v1 = exception;
        if (v0 == null) goto L_005c;
        v10.mActionMode = v0; // androidx.appcompat.view.ActionMode
        goto L_02d2;
        v1 = v10.mActionModeView; // androidx.appcompat.widget.ActionBarContextView
        v2 = 0;
        v3 = 0;
        v4 = 1;
        if (v1 != null) goto L_01b4;
        v1 = v10.mIsFloating; // boolean
        if (v1 == null) goto L_0176;
        v1 = new android.util.TypedValue();
        v1 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v1);
        v5 = v10.mContext; // android.content.Context
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v5);
        v5 = result;
        v6 = androidx.appcompat.R$attr.actionBarTheme; // static int
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v5, v6, v1, v4);
        v6 = v1.resourceId; // int
        if (v6 == null) goto L_00dc;
        v6 = v10.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v6);
        v6 = result;
        // virtual: android.content.res.Resources.newTheme -> android.content.res.Resources$Theme
        result = android.content.res.Resources.newTheme(v6);
        v6 = result;
        android.content.res.Resources$Theme.setTo(v6, v5);
        v7 = v1.resourceId; // int
        android.content.res.Resources$Theme.applyStyle(v6, v7, v4);
        v7 = new androidx.appcompat.view.ContextThemeWrapper();
        v8 = v10.mContext; // android.content.Context
        v7 = /* new androidx.appcompat.view.ContextThemeWrapper(v8, v3); */ androidx.appcompat.view.ContextThemeWrapper.<init>(v7, v8, v3);
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v7);
        v8 = result;
        android.content.res.Resources$Theme.setTo(v8, v6);
        goto L_00e0;
        v7 = v10.mContext; // android.content.Context
        v6 = new androidx.appcompat.widget.ActionBarContextView();
        v6 = /* new androidx.appcompat.widget.ActionBarContextView(v7); */ androidx.appcompat.widget.ActionBarContextView.<init>(v6, v7);
        v10.mActionModeView = v6; // androidx.appcompat.widget.ActionBarContextView
        v6 = new android.widget.PopupWindow();
        v8 = androidx.appcompat.R$attr.actionModePopupWindowStyle; // static int
        v6 = /* new android.widget.PopupWindow(v7, v2, v8); */ android.widget.PopupWindow.<init>(v6, v7, v2, v8);
        v10.mActionModePopup = v6; // android.widget.PopupWindow
        v8 = 2;
        androidx.core.widget.PopupWindowCompat.setWindowLayoutType(v6, v8);
        v6 = v10.mActionModePopup; // android.widget.PopupWindow
        v8 = v10.mActionModeView; // androidx.appcompat.widget.ActionBarContextView
        android.widget.PopupWindow.setContentView(v6, v8);
        v6 = v10.mActionModePopup; // android.widget.PopupWindow
        v8 = -1;
        android.widget.PopupWindow.setWidth(v6, v8);
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v7);
        v6 = result;
        v8 = androidx.appcompat.R$attr.actionBarSize; // static int
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v6, v8, v1, v4);
        v6 = v1.data; // int
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v7);
        v8 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v8);
        v8 = result;
        // static: android.util.TypedValue.complexToDimensionPixelSize -> int
        result = android.util.TypedValue.complexToDimensionPixelSize(v6, v8);
        v6 = result;
        v8 = v10.mActionModeView; // androidx.appcompat.widget.ActionBarContextView
        androidx.appcompat.widget.ActionBarContextView.setContentHeight(v8, v6);
        v8 = v10.mActionModePopup; // android.widget.PopupWindow
        v9 = -2;
        android.widget.PopupWindow.setHeight(v8, v9);
        v8 = new androidx.appcompat.app.AppCompatDelegateImpl$6();
        v8 = /* new androidx.appcompat.app.AppCompatDelegateImpl$6(v10); */ androidx.appcompat.app.AppCompatDelegateImpl$6.<init>(v8, v10);
        v10.mShowActionModePopup = v8; // java.lang.Runnable
        goto L_01b4;
        v1 = v10.mSubDecor; // android.view.ViewGroup
        v5 = androidx.appcompat.R$id.action_mode_bar_stub; // static int
        // virtual: android.view.ViewGroup.findViewById -> android.view.View
        result = android.view.ViewGroup.findViewById(v1, v5);
        v1 = result;
        v1 = (androidx.appcompat.widget.ViewStubCompat) v0;
        if (v1 == null) goto L_01b4;
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.getActionBarThemedContext -> android.content.Context
        result = androidx.appcompat.app.AppCompatDelegateImpl.getActionBarThemedContext(v10);
        v5 = result;
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v5);
        v5 = result;
        androidx.appcompat.widget.ViewStubCompat.setLayoutInflater(v1, v5);
        // virtual: androidx.appcompat.widget.ViewStubCompat.inflate -> android.view.View
        result = androidx.appcompat.widget.ViewStubCompat.inflate(v1);
        v5 = result;
        v5 = (androidx.appcompat.widget.ActionBarContextView) v0;
        v10.mActionModeView = v5; // androidx.appcompat.widget.ActionBarContextView
        v1 = v10.mActionModeView; // androidx.appcompat.widget.ActionBarContextView
        if (v1 == null) goto L_02d2;
        androidx.appcompat.app.AppCompatDelegateImpl.endOnGoingFadeAnimation(v10);
        v1 = v10.mActionModeView; // androidx.appcompat.widget.ActionBarContextView
        androidx.appcompat.widget.ActionBarContextView.killMode(v1);
        v1 = new androidx.appcompat.view.StandaloneActionMode();
        v5 = v10.mActionModeView; // androidx.appcompat.widget.ActionBarContextView
        // virtual: androidx.appcompat.widget.ActionBarContextView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActionBarContextView.getContext(v5);
        v5 = result;
        v6 = v10.mActionModeView; // androidx.appcompat.widget.ActionBarContextView
        v7 = v10.mActionModePopup; // android.widget.PopupWindow
        if (v7 != null) goto L_01ea;
        goto L_01ec;
        v4 = 0;
        v1 = /* new androidx.appcompat.view.StandaloneActionMode(v5, v6, v11, v4); */ androidx.appcompat.view.StandaloneActionMode.<init>(v1, v5, v6, v11, v4);
        v0 = v1;
        // virtual: androidx.appcompat.view.ActionMode.getMenu -> android.view.Menu
        result = androidx.appcompat.view.ActionMode.getMenu(v0);
        v1 = result;
        // interface: androidx.appcompat.view.ActionMode$Callback.onCreateActionMode -> boolean
        result = androidx.appcompat.view.ActionMode$Callback.onCreateActionMode(v11, v0, v1);
        v1 = result;
        if (v1 == null) goto L_02ce;
        androidx.appcompat.view.ActionMode.invalidate(v0);
        v1 = v10.mActionModeView; // androidx.appcompat.widget.ActionBarContextView
        androidx.appcompat.widget.ActionBarContextView.initForMode(v1, v0);
        v10.mActionMode = v0; // androidx.appcompat.view.ActionMode
        // virtual: androidx.appcompat.app.AppCompatDelegateImpl.shouldAnimateActionModeView -> boolean
        result = androidx.appcompat.app.AppCompatDelegateImpl.shouldAnimateActionModeView(v10);
        v1 = result;
        v2 = 1.0f; // 0x3f800000
        if (v1 == null) goto L_0262;
        v1 = v10.mActionModeView; // androidx.appcompat.widget.ActionBarContextView
        v3 = 0;
        androidx.appcompat.widget.ActionBarContextView.setAlpha(v1, v3);
        v1 = v10.mActionModeView; // androidx.appcompat.widget.ActionBarContextView
        // static: androidx.core.view.ViewCompat.animate -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewCompat.animate(v1);
        v1 = result;
        // virtual: androidx.core.view.ViewPropertyAnimatorCompat.alpha -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewPropertyAnimatorCompat.alpha(v1, v2);
        v1 = result;
        v10.mFadeAnim = v1; // androidx.core.view.ViewPropertyAnimatorCompat
        v2 = new androidx.appcompat.app.AppCompatDelegateImpl$7();
        v2 = /* new androidx.appcompat.app.AppCompatDelegateImpl$7(v10); */ androidx.appcompat.app.AppCompatDelegateImpl$7.<init>(v2, v10);
        // virtual: androidx.core.view.ViewPropertyAnimatorCompat.setListener -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewPropertyAnimatorCompat.setListener(v1, v2);
        goto L_02ae;
        v1 = v10.mActionModeView; // androidx.appcompat.widget.ActionBarContextView
        androidx.appcompat.widget.ActionBarContextView.setAlpha(v1, v2);
        v1 = v10.mActionModeView; // androidx.appcompat.widget.ActionBarContextView
        androidx.appcompat.widget.ActionBarContextView.setVisibility(v1, v3);
        v1 = v10.mActionModeView; // androidx.appcompat.widget.ActionBarContextView
        v2 = 32;
        androidx.appcompat.widget.ActionBarContextView.sendAccessibilityEvent(v1, v2);
        v1 = v10.mActionModeView; // androidx.appcompat.widget.ActionBarContextView
        // virtual: androidx.appcompat.widget.ActionBarContextView.getParent -> android.view.ViewParent
        result = androidx.appcompat.widget.ActionBarContextView.getParent(v1);
        v1 = result;
        v1 = (v1 instanceof android.view.View) ? 1 : 0;
        if (v1 == null) goto L_02ae;
        v1 = v10.mActionModeView; // androidx.appcompat.widget.ActionBarContextView
        // virtual: androidx.appcompat.widget.ActionBarContextView.getParent -> android.view.ViewParent
        result = androidx.appcompat.widget.ActionBarContextView.getParent(v1);
        v1 = result;
        v1 = (android.view.View) v0;
        androidx.core.view.ViewCompat.requestApplyInsets(v1);
        v1 = v10.mActionModePopup; // android.widget.PopupWindow
        if (v1 == null) goto L_02d2;
        v1 = v10.mWindow; // android.view.Window
        // virtual: android.view.Window.getDecorView -> android.view.View
        result = android.view.Window.getDecorView(v1);
        v1 = result;
        v2 = v10.mShowActionModePopup; // java.lang.Runnable
        // virtual: android.view.View.post -> boolean
        result = android.view.View.post(v1, v2);
        goto L_02d2;
        v10.mActionMode = v2; // androidx.appcompat.view.ActionMode
        v1 = v10.mActionMode; // androidx.appcompat.view.ActionMode
        if (v1 == null) goto L_02e8;
        v2 = v10.mAppCompatCallback; // androidx.appcompat.app.AppCompatCallback
        if (v2 == null) goto L_02e8;
        androidx.appcompat.app.AppCompatCallback.onSupportActionModeStarted(v2, v1);
        v1 = v10.mActionMode; // androidx.appcompat.view.ActionMode
        return v1;
    }

     boolean containsAll(java.util.Collection p0) {
        v11 = this;
        v12 = p0;
        v0 = 0;
        v1 = v11.mActionModeView; // androidx.appcompat.widget.ActionBarContextView
        v2 = 0;
        if (v1 == null) goto L_014c;
        // virtual: androidx.appcompat.widget.ActionBarContextView.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = androidx.appcompat.widget.ActionBarContextView.getLayoutParams(v1);
        v1 = result;
        v1 = (v1 instanceof android.view.ViewGroup$MarginLayoutParams) ? 1 : 0;
        if (v1 == null) goto L_014c;
        v1 = v11.mActionModeView; // androidx.appcompat.widget.ActionBarContextView
        // virtual: androidx.appcompat.widget.ActionBarContextView.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = androidx.appcompat.widget.ActionBarContextView.getLayoutParams(v1);
        v1 = result;
        v1 = (android.view.ViewGroup$MarginLayoutParams) v0;
        v3 = 0;
        v4 = v11.mActionModeView; // androidx.appcompat.widget.ActionBarContextView
        // virtual: androidx.appcompat.widget.ActionBarContextView.isShown -> boolean
        result = androidx.appcompat.widget.ActionBarContextView.isShown(v4);
        v4 = result;
        if (v4 == null) goto L_0130;
        v4 = v11.mTempRect1; // android.graphics.Rect
        if (v4 != null) goto L_006a;
        v4 = new android.graphics.Rect();
        v4 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v4);
        v11.mTempRect1 = v4; // android.graphics.Rect
        v4 = new android.graphics.Rect();
        v4 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v4);
        v11.mTempRect2 = v4; // android.graphics.Rect
        v4 = v11.mTempRect1; // android.graphics.Rect
        v5 = v11.mTempRect2; // android.graphics.Rect
        android.graphics.Rect.set(v4, v2, v12, v2, v2);
        v6 = v11.mSubDecor; // android.view.ViewGroup
        androidx.appcompat.widget.ViewUtils.computeFitSystemWindows(v6, v4, v5);
        v6 = v5.top; // int
        if (v6 != null) goto L_008e;
        v6 = v12;
        goto L_0090;
        v6 = 0;
        v7 = v1.topMargin; // int
        if (v7 == v6) goto L_0110;
        v3 = 1;
        v1.topMargin = v12; // int
        v7 = v11.mStatusGuard; // android.view.View
        if (v7 != null) goto L_00f2;
        v7 = new android.view.View();
        v8 = v11.mContext; // android.content.Context
        v7 = /* new android.view.View(v8); */ android.view.View.<init>(v7, v8);
        v11.mStatusGuard = v7; // android.view.View
        v8 = v11.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v8);
        v8 = result;
        v9 = androidx.appcompat.R$color.abc_input_method_navigation_guard; // static int
        // virtual: android.content.res.Resources.getColor -> int
        result = android.content.res.Resources.getColor(v8, v9);
        v8 = result;
        android.view.View.setBackgroundColor(v7, v8);
        v7 = v11.mSubDecor; // android.view.ViewGroup
        v8 = v11.mStatusGuard; // android.view.View
        v9 = new android.view.ViewGroup$LayoutParams();
        v10 = -1;
        v9 = /* new android.view.ViewGroup$LayoutParams(v10, v12); */ android.view.ViewGroup$LayoutParams.<init>(v9, v10, v12);
        android.view.ViewGroup.addView(v7, v8, v10, v9);
        goto L_0110;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v7);
        v7 = result;
        v8 = v7.height; // int
        if (v8 == v12) goto L_0110;
        v7.height = v12; // int
        v8 = v11.mStatusGuard; // android.view.View
        android.view.View.setLayoutParams(v8, v7);
        v7 = v11.mStatusGuard; // android.view.View
        if (v7 == null) goto L_011c;
        v7 = 1;
        goto L_011e;
        v7 = 0;
        v0 = v7;
        v7 = v11.mOverlayActionMode; // boolean
        if (v7 != null) goto L_012e;
        if (v0 == null) goto L_012e;
        v12 = 0;
        goto L_013e;
        v4 = v1.topMargin; // int
        if (v4 == null) goto L_013e;
        v3 = 1;
        v1.topMargin = v2; // int
        if (v3 == null) goto L_014c;
        v4 = v11.mActionModeView; // androidx.appcompat.widget.ActionBarContextView
        androidx.appcompat.widget.ActionBarContextView.setLayoutParams(v4, v1);
        v1 = v11.mStatusGuard; // android.view.View
        if (v1 == null) goto L_0164;
        if (v0 == null) goto L_015a;
        goto L_015e;
        v2 = 8;
        android.view.View.setVisibility(v1, v2);
        return v12;
    }

}
