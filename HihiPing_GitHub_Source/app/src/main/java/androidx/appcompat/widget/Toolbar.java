package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/Toolbar;
public class Toolbar extends android.view.ViewGroup {

    // --- Static Fields ---
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private androidx.appcompat.view.menu.MenuPresenter$Callback mActionMenuPresenterCallback;
     int mButtonGravity;
     android.widget.ImageButton mCollapseButtonView;
    private java.lang.CharSequence mCollapseDescription;
    private android.graphics.drawable.Drawable mCollapseIcon;
    private boolean mCollapsible;
    private int mContentInsetEndWithActions;
    private int mContentInsetStartWithNavigation;
    private androidx.appcompat.widget.RtlSpacingHelper mContentInsets;
    private boolean mEatingHover;
    private boolean mEatingTouch;
     android.view.View mExpandedActionView;
    private androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter mExpandedMenuPresenter;
    private int mGravity;
    private final java.util.ArrayList mHiddenViews;
    private android.widget.ImageView mLogoView;
    private int mMaxButtonHeight;
    private androidx.appcompat.view.menu.MenuBuilder$Callback mMenuBuilderCallback;
    private androidx.appcompat.widget.ActionMenuView mMenuView;
    private final androidx.appcompat.widget.ActionMenuView$OnMenuItemClickListener mMenuViewItemClickListener;
    private android.widget.ImageButton mNavButtonView;
     androidx.appcompat.widget.Toolbar$OnMenuItemClickListener mOnMenuItemClickListener;
    private androidx.appcompat.widget.ActionMenuPresenter mOuterActionMenuPresenter;
    private android.content.Context mPopupContext;
    private int mPopupTheme;
    private final java.lang.Runnable mShowOverflowMenuRunnable;
    private java.lang.CharSequence mSubtitleText;
    private int mSubtitleTextAppearance;
    private int mSubtitleTextColor;
    private android.widget.TextView mSubtitleTextView;
    private final int[] mTempMargins;
    private final java.util.ArrayList mTempViews;
    private int mTitleMarginBottom;
    private int mTitleMarginEnd;
    private int mTitleMarginStart;
    private int mTitleMarginTop;
    private java.lang.CharSequence mTitleText;
    private int mTitleTextAppearance;
    private int mTitleTextColor;
    private android.widget.TextView mTitleTextView;
    private androidx.appcompat.widget.ToolbarWidgetWrapper mWrapper;

    static {
        v0 = "Toolbar";
        androidx.appcompat.widget.Toolbar.TAG = v0; // static java.lang.String
        return;
    }

    public void Toolbar(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.Toolbar(v2, v0); */ androidx.appcompat.widget.Toolbar.<init>(v1, v2, v0);
        return;
    }

    public void Toolbar(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = androidx.appcompat.R$attr.toolbarStyle; // static int
        v1 = /* new androidx.appcompat.widget.Toolbar(v2, v3, v0); */ androidx.appcompat.widget.Toolbar.<init>(v1, v2, v3, v0);
        return;
    }

    public void Toolbar(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v21 = this;
        v22 = p0;
        v23 = p1;
        v24 = p2;
        v0 = v21;
        android.view.ViewGroup.<init>(v21, v22, v23, v24);
        v1 = 8388627;
        v0.mGravity = v1; // int
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v0.mTempViews = v1; // java.util.ArrayList
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v0.mHiddenViews = v1; // java.util.ArrayList
        v1 = 2;
        v1 = new int[v1];
        v0.mTempMargins = v1; // int[]
        v1 = new androidx.appcompat.widget.Toolbar$1();
        v1 = /* new androidx.appcompat.widget.Toolbar$1(v0); */ androidx.appcompat.widget.Toolbar$1.<init>(v1, v0);
        v0.mMenuViewItemClickListener = v1; // androidx.appcompat.widget.ActionMenuView$OnMenuItemClickListener
        v1 = new androidx.appcompat.widget.Toolbar$2();
        v1 = /* new androidx.appcompat.widget.Toolbar$2(v0); */ androidx.appcompat.widget.Toolbar$2.<init>(v1, v0);
        v0.mShowOverflowMenuRunnable = v1; // java.lang.Runnable
        result = androidx.appcompat.widget.Toolbar.getContext(v21); // android.content.Context
        v1 = result;
        v2 = androidx.appcompat.R$styleable.Toolbar; // static int[]
        v3 = 0;
        v4 = v23;
        v5 = v24;
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v1, v4, v2, v5, v3);
        v1 = result;
        v2 = androidx.appcompat.R$styleable.Toolbar_titleTextAppearance; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v1, v2, v3);
        v2 = result;
        v0.mTitleTextAppearance = v2; // int
        v2 = androidx.appcompat.R$styleable.Toolbar_subtitleTextAppearance; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v1, v2, v3);
        v2 = result;
        v0.mSubtitleTextAppearance = v2; // int
        v2 = androidx.appcompat.R$styleable.Toolbar_android_gravity; // static int
        v6 = v0.mGravity; // int
        // virtual: androidx.appcompat.widget.TintTypedArray.getInteger -> int
        result = androidx.appcompat.widget.TintTypedArray.getInteger(v1, v2, v6);
        v2 = result;
        v0.mGravity = v2; // int
        v2 = androidx.appcompat.R$styleable.Toolbar_buttonGravity; // static int
        v6 = 48;
        // virtual: androidx.appcompat.widget.TintTypedArray.getInteger -> int
        result = androidx.appcompat.widget.TintTypedArray.getInteger(v1, v2, v6);
        v2 = result;
        v0.mButtonGravity = v2; // int
        v2 = androidx.appcompat.R$styleable.Toolbar_titleMargin; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset(v1, v2, v3);
        v2 = result;
        v6 = androidx.appcompat.R$styleable.Toolbar_titleMargins; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v1, v6);
        v6 = result;
        if (v6 == null) goto L_00f4;
        v6 = androidx.appcompat.R$styleable.Toolbar_titleMargins; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset(v1, v6, v2);
        v2 = result;
        v0.mTitleMarginBottom = v2; // int
        v0.mTitleMarginTop = v2; // int
        v0.mTitleMarginEnd = v2; // int
        v0.mTitleMarginStart = v2; // int
        v6 = androidx.appcompat.R$styleable.Toolbar_titleMarginStart; // static int
        v7 = -1;
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset(v1, v6, v7);
        v6 = result;
        if (v6 < 0) goto L_011a;
        v0.mTitleMarginStart = v6; // int
        v8 = androidx.appcompat.R$styleable.Toolbar_titleMarginEnd; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset(v1, v8, v7);
        v8 = result;
        if (v8 < 0) goto L_012e;
        v0.mTitleMarginEnd = v8; // int
        v9 = androidx.appcompat.R$styleable.Toolbar_titleMarginTop; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset(v1, v9, v7);
        v9 = result;
        if (v9 < 0) goto L_0142;
        v0.mTitleMarginTop = v9; // int
        v10 = androidx.appcompat.R$styleable.Toolbar_titleMarginBottom; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset(v1, v10, v7);
        v10 = result;
        if (v10 < 0) goto L_0156;
        v0.mTitleMarginBottom = v10; // int
        v11 = androidx.appcompat.R$styleable.Toolbar_maxButtonHeight; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize(v1, v11, v7);
        v11 = result;
        v0.mMaxButtonHeight = v11; // int
        v11 = androidx.appcompat.R$styleable.Toolbar_contentInsetStart; // static int
        v12 = -0.0f; // 0x80000000
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset(v1, v11, v12);
        v11 = result;
        v13 = androidx.appcompat.R$styleable.Toolbar_contentInsetEnd; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset(v1, v13, v12);
        v13 = result;
        v14 = androidx.appcompat.R$styleable.Toolbar_contentInsetLeft; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize(v1, v14, v3);
        v14 = result;
        v15 = androidx.appcompat.R$styleable.Toolbar_contentInsetRight; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize(v1, v15, v3);
        v15 = result;
        androidx.appcompat.widget.Toolbar.ensureContentInsets(v21);
        v7 = v0.mContentInsets; // androidx.appcompat.widget.RtlSpacingHelper
        androidx.appcompat.widget.RtlSpacingHelper.setAbsolute(v7, v14, v15);
        if (v11 != v12) goto L_01b2;
        if (v13 == v12) goto L_01bc;
        v7 = v0.mContentInsets; // androidx.appcompat.widget.RtlSpacingHelper
        androidx.appcompat.widget.RtlSpacingHelper.setRelative(v7, v11, v13);
        v7 = androidx.appcompat.R$styleable.Toolbar_contentInsetStartWithNavigation; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset(v1, v7, v12);
        v7 = result;
        v0.mContentInsetStartWithNavigation = v7; // int
        v7 = androidx.appcompat.R$styleable.Toolbar_contentInsetEndWithActions; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelOffset(v1, v7, v12);
        v7 = result;
        v0.mContentInsetEndWithActions = v7; // int
        v7 = androidx.appcompat.R$styleable.Toolbar_collapseIcon; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v1, v7);
        v7 = result;
        v0.mCollapseIcon = v7; // android.graphics.drawable.Drawable
        v7 = androidx.appcompat.R$styleable.Toolbar_collapseContentDescription; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getText -> java.lang.CharSequence
        result = androidx.appcompat.widget.TintTypedArray.getText(v1, v7);
        v7 = result;
        v0.mCollapseDescription = v7; // java.lang.CharSequence
        v7 = androidx.appcompat.R$styleable.Toolbar_title; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getText -> java.lang.CharSequence
        result = androidx.appcompat.widget.TintTypedArray.getText(v1, v7);
        v7 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v7);
        v12 = result;
        if (v12 != null) goto L_021a;
        androidx.appcompat.widget.Toolbar.setTitle(v0, v7);
        v12 = androidx.appcompat.R$styleable.Toolbar_subtitle; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getText -> java.lang.CharSequence
        result = androidx.appcompat.widget.TintTypedArray.getText(v1, v12);
        v12 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v12);
        v16 = result;
        if (v16 != null) goto L_0238;
        androidx.appcompat.widget.Toolbar.setSubtitle(v0, v12);
        result = androidx.appcompat.widget.Toolbar.getContext(v21); // android.content.Context
        v3 = result;
        v0.mPopupContext = v3; // android.content.Context
        v3 = androidx.appcompat.R$styleable.Toolbar_popupTheme; // static int
        v17 = v2;
        v2 = 0;
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v1, v3, v2);
        v2 = result;
        androidx.appcompat.widget.Toolbar.setPopupTheme(v0, v2);
        v2 = androidx.appcompat.R$styleable.Toolbar_navigationIcon; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v1, v2);
        v2 = result;
        if (v2 == null) goto L_0272;
        androidx.appcompat.widget.Toolbar.setNavigationIcon(v0, v2);
        v3 = androidx.appcompat.R$styleable.Toolbar_navigationContentDescription; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getText -> java.lang.CharSequence
        result = androidx.appcompat.widget.TintTypedArray.getText(v1, v3);
        v3 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v3);
        v16 = result;
        if (v16 != null) goto L_0290;
        androidx.appcompat.widget.Toolbar.setNavigationContentDescription(v0, v3);
        v16 = v2;
        v2 = androidx.appcompat.R$styleable.Toolbar_logo; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v1, v2);
        v2 = result;
        if (v2 == null) goto L_02aa;
        androidx.appcompat.widget.Toolbar.setLogo(v0, v2);
        v18 = v2;
        v2 = androidx.appcompat.R$styleable.Toolbar_logoDescription; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getText -> java.lang.CharSequence
        result = androidx.appcompat.widget.TintTypedArray.getText(v1, v2);
        v2 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v2);
        v19 = result;
        if (v19 != null) goto L_02cc;
        androidx.appcompat.widget.Toolbar.setLogoDescription(v0, v2);
        v19 = v2;
        v2 = androidx.appcompat.R$styleable.Toolbar_titleTextColor; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v1, v2);
        v2 = result;
        if (v2 == null) goto L_02fa;
        v2 = androidx.appcompat.R$styleable.Toolbar_titleTextColor; // static int
        v20 = v3;
        v3 = -1;
        // virtual: androidx.appcompat.widget.TintTypedArray.getColor -> int
        result = androidx.appcompat.widget.TintTypedArray.getColor(v1, v2, v3);
        v2 = result;
        androidx.appcompat.widget.Toolbar.setTitleTextColor(v0, v2);
        goto L_0300;
        v20 = v3;
        v3 = -1;
        v2 = androidx.appcompat.R$styleable.Toolbar_subtitleTextColor; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v1, v2);
        v2 = result;
        if (v2 == null) goto L_0322;
        v2 = androidx.appcompat.R$styleable.Toolbar_subtitleTextColor; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColor -> int
        result = androidx.appcompat.widget.TintTypedArray.getColor(v1, v2, v3);
        v2 = result;
        androidx.appcompat.widget.Toolbar.setSubtitleTextColor(v0, v2);
        androidx.appcompat.widget.TintTypedArray.recycle(v1);
        return;
    }

    private void addCustomViewsWithGravity(java.util.List p0, int p1) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v7);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_001c;
        goto L_001e;
        v1 = 0;
        v0 = v1;
        // virtual: androidx.appcompat.widget.Toolbar.getChildCount -> int
        result = androidx.appcompat.widget.Toolbar.getChildCount(v7);
        v1 = result;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v7);
        v2 = result;
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v9, v2);
        v2 = result;
        java.util.List.clear(v8);
        if (v0 == null) goto L_0092;
        v3 = v1 + -1;
        if (v3 < 0) goto L_0090;
        // virtual: androidx.appcompat.widget.Toolbar.getChildAt -> android.view.View
        result = androidx.appcompat.widget.Toolbar.getChildAt(v7, v3);
        v4 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v5 = result;
        v5 = (androidx.appcompat.widget.Toolbar$LayoutParams) v0;
        v6 = v5.mViewType; // int
        if (v6 != null) goto L_008a;
        // direct: androidx.appcompat.widget.Toolbar.shouldLayout -> boolean
        result = androidx.appcompat.widget.Toolbar.shouldLayout(v7, v4);
        v6 = result;
        if (v6 == null) goto L_008a;
        v6 = v5.gravity; // int
        // direct: androidx.appcompat.widget.Toolbar.getChildHorizontalGravity -> int
        result = androidx.appcompat.widget.Toolbar.getChildHorizontalGravity(v7, v6);
        v6 = result;
        if (v6 != v2) goto L_008a;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v8, v4);
        v3 = v3 + -1;
        goto L_0048;
        goto L_00dc;
        v3 = 0;
        if (v3 >= v1) goto L_00dc;
        // virtual: androidx.appcompat.widget.Toolbar.getChildAt -> android.view.View
        result = androidx.appcompat.widget.Toolbar.getChildAt(v7, v3);
        v4 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v5 = result;
        v5 = (androidx.appcompat.widget.Toolbar$LayoutParams) v0;
        v6 = v5.mViewType; // int
        if (v6 != null) goto L_00d6;
        // direct: androidx.appcompat.widget.Toolbar.shouldLayout -> boolean
        result = androidx.appcompat.widget.Toolbar.shouldLayout(v7, v4);
        v6 = result;
        if (v6 == null) goto L_00d6;
        v6 = v5.gravity; // int
        // direct: androidx.appcompat.widget.Toolbar.getChildHorizontalGravity -> int
        result = androidx.appcompat.widget.Toolbar.getChildHorizontalGravity(v7, v6);
        v6 = result;
        if (v6 != v2) goto L_00d6;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v8, v4);
        v3 = v3 + 1;
        goto L_0094;
        return;
    }

    private void addSystemView(android.view.View p0, boolean p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        if (v0 != null) goto L_0022;
        // virtual: androidx.appcompat.widget.Toolbar.generateDefaultLayoutParams -> androidx.appcompat.widget.Toolbar$LayoutParams
        result = androidx.appcompat.widget.Toolbar.generateDefaultLayoutParams(v3);
        v1 = result;
        goto L_003e;
        // virtual: androidx.appcompat.widget.Toolbar.checkLayoutParams -> boolean
        result = androidx.appcompat.widget.Toolbar.checkLayoutParams(v3, v0);
        v1 = result;
        if (v1 != null) goto L_0038;
        // virtual: androidx.appcompat.widget.Toolbar.generateLayoutParams -> androidx.appcompat.widget.Toolbar$LayoutParams
        result = androidx.appcompat.widget.Toolbar.generateLayoutParams(v3, v0);
        v1 = result;
        goto L_003e;
        v1 = v0;
        v1 = (androidx.appcompat.widget.Toolbar$LayoutParams) v0;
        v2 = 1;
        v1.mViewType = v2; // int
        if (v5 == null) goto L_0062;
        v2 = v3.mExpandedActionView; // android.view.View
        if (v2 == null) goto L_0062;
        android.view.View.setLayoutParams(v4, v1);
        v2 = v3.mHiddenViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v4);
        goto L_0068;
        androidx.appcompat.widget.Toolbar.addView(v3, v4, v1);
        return;
    }

    private void ensureContentInsets() {
        v1 = this;
        v0 = v1.mContentInsets; // androidx.appcompat.widget.RtlSpacingHelper
        if (v0 != null) goto L_001a;
        v0 = new androidx.appcompat.widget.RtlSpacingHelper();
        v0 = /* new androidx.appcompat.widget.RtlSpacingHelper(); */ androidx.appcompat.widget.RtlSpacingHelper.<init>(v0);
        v1.mContentInsets = v0; // androidx.appcompat.widget.RtlSpacingHelper
        return;
    }

    private void ensureLogoView() {
        v2 = this;
        v0 = v2.mLogoView; // android.widget.ImageView
        if (v0 != null) goto L_0022;
        v0 = new androidx.appcompat.widget.AppCompatImageView();
        // virtual: androidx.appcompat.widget.Toolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.Toolbar.getContext(v2);
        v1 = result;
        v0 = /* new androidx.appcompat.widget.AppCompatImageView(v1); */ androidx.appcompat.widget.AppCompatImageView.<init>(v0, v1);
        v2.mLogoView = v0; // android.widget.ImageView
        return;
    }

    private void ensureMenu() {
        v3 = this;
        androidx.appcompat.widget.Toolbar.ensureMenuView(v3);
        v0 = v3.mMenuView; // androidx.appcompat.widget.ActionMenuView
        // virtual: androidx.appcompat.widget.ActionMenuView.peekMenu -> androidx.appcompat.view.menu.MenuBuilder
        result = androidx.appcompat.widget.ActionMenuView.peekMenu(v0);
        v0 = result;
        if (v0 != null) goto L_005a;
        v0 = v3.mMenuView; // androidx.appcompat.widget.ActionMenuView
        // virtual: androidx.appcompat.widget.ActionMenuView.getMenu -> android.view.Menu
        result = androidx.appcompat.widget.ActionMenuView.getMenu(v0);
        v0 = result;
        v0 = (androidx.appcompat.view.menu.MenuBuilder) v0;
        v1 = v3.mExpandedMenuPresenter; // androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter
        if (v1 != null) goto L_0040;
        v1 = new androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter();
        v1 = /* new androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter(v3); */ androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter.<init>(v1, v3);
        v3.mExpandedMenuPresenter = v1; // androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter
        v1 = v3.mMenuView; // androidx.appcompat.widget.ActionMenuView
        v2 = 1;
        androidx.appcompat.widget.ActionMenuView.setExpandedActionViewsExclusive(v1, v2);
        v1 = v3.mExpandedMenuPresenter; // androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter
        v2 = v3.mPopupContext; // android.content.Context
        androidx.appcompat.view.menu.MenuBuilder.addMenuPresenter(v0, v1, v2);
        return;
    }

    private void ensureMenuView() {
        v3 = this;
        v0 = v3.mMenuView; // androidx.appcompat.widget.ActionMenuView
        if (v0 != null) goto L_007e;
        v0 = new androidx.appcompat.widget.ActionMenuView();
        // virtual: androidx.appcompat.widget.Toolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.Toolbar.getContext(v3);
        v1 = result;
        v0 = /* new androidx.appcompat.widget.ActionMenuView(v1); */ androidx.appcompat.widget.ActionMenuView.<init>(v0, v1);
        v3.mMenuView = v0; // androidx.appcompat.widget.ActionMenuView
        v1 = v3.mPopupTheme; // int
        androidx.appcompat.widget.ActionMenuView.setPopupTheme(v0, v1);
        v0 = v3.mMenuView; // androidx.appcompat.widget.ActionMenuView
        v1 = v3.mMenuViewItemClickListener; // androidx.appcompat.widget.ActionMenuView$OnMenuItemClickListener
        androidx.appcompat.widget.ActionMenuView.setOnMenuItemClickListener(v0, v1);
        v0 = v3.mMenuView; // androidx.appcompat.widget.ActionMenuView
        v1 = v3.mActionMenuPresenterCallback; // androidx.appcompat.view.menu.MenuPresenter$Callback
        v2 = v3.mMenuBuilderCallback; // androidx.appcompat.view.menu.MenuBuilder$Callback
        androidx.appcompat.widget.ActionMenuView.setMenuCallbacks(v0, v1, v2);
        // virtual: androidx.appcompat.widget.Toolbar.generateDefaultLayoutParams -> androidx.appcompat.widget.Toolbar$LayoutParams
        result = androidx.appcompat.widget.Toolbar.generateDefaultLayoutParams(v3);
        v0 = result;
        v1 = 8388613;
        v2 = v3.mButtonGravity; // int
        v2 = v2 & 112;
        v1 |= v2;
        v0.gravity = v1; // int
        v1 = v3.mMenuView; // androidx.appcompat.widget.ActionMenuView
        androidx.appcompat.widget.ActionMenuView.setLayoutParams(v1, v0);
        v1 = v3.mMenuView; // androidx.appcompat.widget.ActionMenuView
        v2 = 0;
        androidx.appcompat.widget.Toolbar.addSystemView(v3, v1, v2);
        return;
    }

    private void ensureNavButtonView() {
        v4 = this;
        v0 = v4.mNavButtonView; // android.widget.ImageButton
        if (v0 != null) goto L_004e;
        v0 = new androidx.appcompat.widget.AppCompatImageButton();
        // virtual: androidx.appcompat.widget.Toolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.Toolbar.getContext(v4);
        v1 = result;
        v2 = 0;
        v3 = androidx.appcompat.R$attr.toolbarNavigationButtonStyle; // static int
        v0 = /* new androidx.appcompat.widget.AppCompatImageButton(v1, v2, v3); */ androidx.appcompat.widget.AppCompatImageButton.<init>(v0, v1, v2, v3);
        v4.mNavButtonView = v0; // android.widget.ImageButton
        // virtual: androidx.appcompat.widget.Toolbar.generateDefaultLayoutParams -> androidx.appcompat.widget.Toolbar$LayoutParams
        result = androidx.appcompat.widget.Toolbar.generateDefaultLayoutParams(v4);
        v0 = result;
        v1 = 8388611;
        v2 = v4.mButtonGravity; // int
        v2 = v2 & 112;
        v1 |= v2;
        v0.gravity = v1; // int
        v1 = v4.mNavButtonView; // android.widget.ImageButton
        android.widget.ImageButton.setLayoutParams(v1, v0);
        return;
    }

    private int getChildHorizontalGravity(int p0) {
        v4 = this;
        v5 = p0;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v4);
        v0 = result;
        // static: androidx.core.view.GravityCompat.getAbsoluteGravity -> int
        result = androidx.core.view.GravityCompat.getAbsoluteGravity(v5, v0);
        v1 = result;
        v2 = v1 & 7;
        switch (v2) { /* packed/sparse-switch */ }
        v3 = 1;
        if (v0 != v3) goto L_002e;
        v3 = 5;
        goto L_0030;
        return v2;
        v3 = 3;
        return v3;
        v0 = v0;
        v0 = v0;
        v0 = v8;
        v0 = v8;
    }

    private int getChildTop(android.view.View p0, int p1) {
        v11 = this;
        v12 = p0;
        v13 = p1;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v12);
        v0 = result;
        v0 = (androidx.appcompat.widget.Toolbar$LayoutParams) v0;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v12);
        v1 = result;
        v2 = 0;
        if (v13 <= 0) goto L_0030;
        v3 = v1 - v13;
        v3 = v3 / 2;
        goto L_0032;
        v3 = 0;
        v4 = v0.gravity; // int
        // direct: androidx.appcompat.widget.Toolbar.getChildVerticalGravity -> int
        result = androidx.appcompat.widget.Toolbar.getChildVerticalGravity(v11, v4);
        v4 = result;
        switch (v4) { /* packed/sparse-switch */ }
        // virtual: androidx.appcompat.widget.Toolbar.getPaddingTop -> int
        result = androidx.appcompat.widget.Toolbar.getPaddingTop(v11);
        v4 = result;
        // virtual: androidx.appcompat.widget.Toolbar.getPaddingBottom -> int
        result = androidx.appcompat.widget.Toolbar.getPaddingBottom(v11);
        v5 = result;
        // virtual: androidx.appcompat.widget.Toolbar.getHeight -> int
        result = androidx.appcompat.widget.Toolbar.getHeight(v11);
        v6 = result;
        v7 = v6 - v4;
        v7 -= v5;
        v8 = v7 - v1;
        v8 = v8 / 2;
        v9 = v0.topMargin; // int
        if (v8 >= v9) goto L_00a2;
        v8 = v0.topMargin; // int
        goto L_00c6;
        // virtual: androidx.appcompat.widget.Toolbar.getHeight -> int
        result = androidx.appcompat.widget.Toolbar.getHeight(v11);
        v2 = result;
        // virtual: androidx.appcompat.widget.Toolbar.getPaddingBottom -> int
        result = androidx.appcompat.widget.Toolbar.getPaddingBottom(v11);
        v4 = result;
        v2 -= v4;
        v2 -= v1;
        v4 = v0.bottomMargin; // int
        v2 -= v4;
        v2 -= v3;
        return v2;
        // virtual: androidx.appcompat.widget.Toolbar.getPaddingTop -> int
        result = androidx.appcompat.widget.Toolbar.getPaddingTop(v11);
        v2 = result;
        v2 -= v3;
        return v2;
        v9 = v6 - v5;
        v9 -= v1;
        v9 -= v8;
        v9 -= v4;
        v10 = v0.bottomMargin; // int
        if (v9 >= v10) goto L_00c6;
        v10 = v0.bottomMargin; // int
        v10 -= v9;
        v10 = v8 - v10;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v10);
        v8 = result;
        v2 = v4 + v8;
        return v2;
        v0 = v48;
        v0[v0] = v0;
        switch (v0) { /* packed/sparse-switch */ }
    }

    private int getChildVerticalGravity(int p0) {
        v2 = this;
        v3 = p0;
        v0 = v3 & 112;
        switch (v0) { /* packed/sparse-switch */ }
        v1 = v2.mGravity; // int
        v1 = v1 & 112;
        return v1;
        return v0;
        v16 = v0;
        v0 = cmpg-double(v0, v0);
        v0[v0] = v0;
        v0 = v0;
        v0 = v0;
        v0 = v0;
    }

    private int getHorizontalMargins(android.view.View p0) {
        v3 = this;
        v4 = p0;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        v0 = (android.view.ViewGroup$MarginLayoutParams) v0;
        // static: androidx.core.view.MarginLayoutParamsCompat.getMarginStart -> int
        result = androidx.core.view.MarginLayoutParamsCompat.getMarginStart(v0);
        v1 = result;
        // static: androidx.core.view.MarginLayoutParamsCompat.getMarginEnd -> int
        result = androidx.core.view.MarginLayoutParamsCompat.getMarginEnd(v0);
        v2 = result;
        v1 += v2;
        return v1;
    }

    private android.view.MenuInflater getMenuInflater() {
        v2 = this;
        v0 = new androidx.appcompat.view.SupportMenuInflater();
        // virtual: androidx.appcompat.widget.Toolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.Toolbar.getContext(v2);
        v1 = result;
        v0 = /* new androidx.appcompat.view.SupportMenuInflater(v1); */ androidx.appcompat.view.SupportMenuInflater.<init>(v0, v1);
        return v0;
    }

    private int getVerticalMargins(android.view.View p0) {
        v3 = this;
        v4 = p0;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        v0 = (android.view.ViewGroup$MarginLayoutParams) v0;
        v1 = v0.topMargin; // int
        v2 = v0.bottomMargin; // int
        v1 += v2;
        return v1;
    }

    private int getViewListMeasuredWidth(java.util.List p0, int[] p1) {
        v13 = this;
        v14 = p0;
        v15 = p1;
        v0 = 0;
        v1 = v0[v15];
        v2 = 1;
        v2 = v0[v15];
        v3 = 0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v14);
        v4 = result;
        v5 = 0;
        if (v5 >= v4) goto L_0084;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v14, v5);
        v6 = result;
        v6 = (android.view.View) v0;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v6);
        v7 = result;
        v7 = (androidx.appcompat.widget.Toolbar$LayoutParams) v0;
        v8 = v7.leftMargin; // int
        v8 -= v1;
        v9 = v7.rightMargin; // int
        v9 -= v2;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v8);
        v10 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v9);
        v11 = result;
        v12 = -v8;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v12);
        v1 = result;
        v12 = -v9;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v12);
        v2 = result;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v6);
        v12 = result;
        v12 += v10;
        v12 += v11;
        v3 += v12;
        v5 = v5 + 1;
        goto L_0024;
        return v3;
    }

    private boolean isChildOrHidden(android.view.View p0) {
        v1 = this;
        v2 = p0;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v2);
        v0 = result;
        if (v0 == v1) goto L_002a;
        v0 = v1.mHiddenViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.contains -> boolean
        result = java.util.ArrayList.contains(v0, v2);
        v0 = result;
        if (v0 == null) goto L_0026;
        goto L_002a;
        v0 = 0;
        goto L_002c;
        v0 = 1;
        return v0;
    }

    private static boolean isCustomView(android.view.View p0) {
        v1 = p0;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v1);
        v0 = result;
        v0 = (androidx.appcompat.widget.Toolbar$LayoutParams) v0;
        v0 = v0.mViewType; // int
        if (v0 != null) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

    private int layoutChildLeft(android.view.View p0, int p1, int[] p2, int p3) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v7);
        v0 = result;
        v0 = (androidx.appcompat.widget.Toolbar$LayoutParams) v0;
        v1 = v0.leftMargin; // int
        v2 = 0;
        v3 = v0[v9];
        v1 -= v3;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v1);
        v3 = result;
        v8 += v3;
        v3 = -v1;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v3);
        v3 = result;
        v0[v9] = v3;
        // direct: androidx.appcompat.widget.Toolbar.getChildTop -> int
        result = androidx.appcompat.widget.Toolbar.getChildTop(v6, v7, v10);
        v2 = result;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v7);
        v3 = result;
        v4 = v8 + v3;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v7);
        v5 = result;
        v5 += v2;
        android.view.View.layout(v7, v8, v2, v4, v5);
        v4 = v0.rightMargin; // int
        v4 += v3;
        v8 += v4;
        return v8;
    }

    private int layoutChildRight(android.view.View p0, int p1, int[] p2, int p3) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v7);
        v0 = result;
        v0 = (androidx.appcompat.widget.Toolbar$LayoutParams) v0;
        v1 = v0.rightMargin; // int
        v2 = 1;
        v3 = v0[v9];
        v1 -= v3;
        v3 = 0;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v1);
        v4 = result;
        v8 -= v4;
        v4 = -v1;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v4);
        v3 = result;
        v0[v9] = v3;
        // direct: androidx.appcompat.widget.Toolbar.getChildTop -> int
        result = androidx.appcompat.widget.Toolbar.getChildTop(v6, v7, v10);
        v2 = result;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v7);
        v3 = result;
        v4 = v8 - v3;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v7);
        v5 = result;
        v5 += v2;
        android.view.View.layout(v7, v4, v2, v8, v5);
        v4 = v0.leftMargin; // int
        v4 += v3;
        v8 -= v4;
        return v8;
    }

    private int measureChildCollapseMargins(android.view.View p0, int p1, int p2, int p3, int p4, int[] p5) {
        v9 = this;
        v10 = p0;
        v11 = p1;
        v12 = p2;
        v13 = p3;
        v14 = p4;
        v15 = p5;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v10);
        v0 = result;
        v0 = (android.view.ViewGroup$MarginLayoutParams) v0;
        v1 = v0.leftMargin; // int
        v2 = 0;
        v3 = v0[v15];
        v1 -= v3;
        v3 = v0.rightMargin; // int
        v4 = 1;
        v5 = v0[v15];
        v3 -= v5;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v1);
        v5 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v3);
        v6 = result;
        v7 = v5 + v6;
        v8 = -v1;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v8);
        v8 = result;
        v0[v15] = v8;
        v8 = -v3;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v8);
        v2 = result;
        v0[v15] = v2;
        // virtual: androidx.appcompat.widget.Toolbar.getPaddingLeft -> int
        result = androidx.appcompat.widget.Toolbar.getPaddingLeft(v9);
        v2 = result;
        // virtual: androidx.appcompat.widget.Toolbar.getPaddingRight -> int
        result = androidx.appcompat.widget.Toolbar.getPaddingRight(v9);
        v4 = result;
        v2 += v4;
        v2 += v7;
        v2 += v12;
        v4 = v0.width; // int
        // static: androidx.appcompat.widget.Toolbar.getChildMeasureSpec -> int
        result = androidx.appcompat.widget.Toolbar.getChildMeasureSpec(v11, v2, v4);
        v2 = result;
        // virtual: androidx.appcompat.widget.Toolbar.getPaddingTop -> int
        result = androidx.appcompat.widget.Toolbar.getPaddingTop(v9);
        v4 = result;
        // virtual: androidx.appcompat.widget.Toolbar.getPaddingBottom -> int
        result = androidx.appcompat.widget.Toolbar.getPaddingBottom(v9);
        v8 = result;
        v4 += v8;
        v8 = v0.topMargin; // int
        v4 += v8;
        v8 = v0.bottomMargin; // int
        v4 += v8;
        v4 += v14;
        v8 = v0.height; // int
        // static: androidx.appcompat.widget.Toolbar.getChildMeasureSpec -> int
        result = androidx.appcompat.widget.Toolbar.getChildMeasureSpec(v13, v4, v8);
        v4 = result;
        android.view.View.measure(v10, v2, v4);
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v10);
        v8 = result;
        v8 += v7;
        return v8;
    }

    private void measureChildConstrained(android.view.View p0, int p1, int p2, int p3, int p4, int p5) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v11 = p4;
        v12 = p5;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v7);
        v0 = result;
        v0 = (android.view.ViewGroup$MarginLayoutParams) v0;
        // virtual: androidx.appcompat.widget.Toolbar.getPaddingLeft -> int
        result = androidx.appcompat.widget.Toolbar.getPaddingLeft(v6);
        v1 = result;
        // virtual: androidx.appcompat.widget.Toolbar.getPaddingRight -> int
        result = androidx.appcompat.widget.Toolbar.getPaddingRight(v6);
        v2 = result;
        v1 += v2;
        v2 = v0.leftMargin; // int
        v1 += v2;
        v2 = v0.rightMargin; // int
        v1 += v2;
        v1 += v9;
        v2 = v0.width; // int
        // static: androidx.appcompat.widget.Toolbar.getChildMeasureSpec -> int
        result = androidx.appcompat.widget.Toolbar.getChildMeasureSpec(v8, v1, v2);
        v1 = result;
        // virtual: androidx.appcompat.widget.Toolbar.getPaddingTop -> int
        result = androidx.appcompat.widget.Toolbar.getPaddingTop(v6);
        v2 = result;
        // virtual: androidx.appcompat.widget.Toolbar.getPaddingBottom -> int
        result = androidx.appcompat.widget.Toolbar.getPaddingBottom(v6);
        v3 = result;
        v2 += v3;
        v3 = v0.topMargin; // int
        v2 += v3;
        v3 = v0.bottomMargin; // int
        v2 += v3;
        v2 += v11;
        v3 = v0.height; // int
        // static: androidx.appcompat.widget.Toolbar.getChildMeasureSpec -> int
        result = androidx.appcompat.widget.Toolbar.getChildMeasureSpec(v10, v2, v3);
        v2 = result;
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v2);
        v3 = result;
        v4 = 2.0f; // 0x40000000
        if (v3 == v4) goto L_00b8;
        if (v12 < 0) goto L_00b8;
        if (v3 == null) goto L_00ae;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v2);
        v5 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v5, v12);
        v5 = result;
        goto L_00b0;
        v5 = v12;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v5, v4);
        v2 = result;
        android.view.View.measure(v7, v1, v2);
        return;
    }

    private void postShowOverflowMenu() {
        v1 = this;
        v0 = v1.mShowOverflowMenuRunnable; // java.lang.Runnable
        // virtual: androidx.appcompat.widget.Toolbar.removeCallbacks -> boolean
        result = androidx.appcompat.widget.Toolbar.removeCallbacks(v1, v0);
        v0 = v1.mShowOverflowMenuRunnable; // java.lang.Runnable
        // virtual: androidx.appcompat.widget.Toolbar.post -> boolean
        result = androidx.appcompat.widget.Toolbar.post(v1, v0);
        return;
    }

    private boolean shouldCollapse() {
        v5 = this;
        v0 = v5.mCollapsible; // boolean
        v1 = 0;
        if (v0 != null) goto L_0010;
        return v1;
        // virtual: androidx.appcompat.widget.Toolbar.getChildCount -> int
        result = androidx.appcompat.widget.Toolbar.getChildCount(v5);
        v0 = result;
        v2 = 0;
        if (v2 >= v0) goto L_0052;
        // virtual: androidx.appcompat.widget.Toolbar.getChildAt -> android.view.View
        result = androidx.appcompat.widget.Toolbar.getChildAt(v5, v2);
        v3 = result;
        // direct: androidx.appcompat.widget.Toolbar.shouldLayout -> boolean
        result = androidx.appcompat.widget.Toolbar.shouldLayout(v5, v3);
        v4 = result;
        if (v4 == null) goto L_004c;
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v3);
        v4 = result;
        if (v4 <= 0) goto L_004c;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v3);
        v4 = result;
        if (v4 <= 0) goto L_004c;
        return v1;
        v2 = v2 + 1;
        goto L_001a;
        v1 = 1;
        return v1;
    }

    private boolean shouldLayout(android.view.View p0) {
        v2 = this;
        v3 = p0;
        if (v3 == null) goto L_002c;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v3);
        v0 = result;
        if (v0 != v2) goto L_002c;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v3);
        v0 = result;
        v1 = 8;
        if (v0 == v1) goto L_002c;
        v0 = 1;
        goto L_002e;
        v0 = 0;
        return v0;
    }

     int getStartLine(int p0) {
        v3 = this;
        v0 = v3.mHiddenViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = v0 + -1;
        if (v1 < 0) goto L_0034;
        v2 = v3.mHiddenViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (android.view.View) v0;
        androidx.appcompat.widget.Toolbar.addView(v3, v2);
        v1 = v1 + -1;
        goto L_0014;
        v1 = v3.mHiddenViews; // java.util.ArrayList
        java.util.ArrayList.clear(v1);
        return;
    }

    static {
        v1 = v5;
        // virtual: androidx.appcompat.widget.Toolbar.getVisibility -> int
        result = androidx.appcompat.widget.Toolbar.getVisibility(v1);
        v0 = result;
        if (v0 != null) goto L_0028;
        v0 = v1.mMenuView; // androidx.appcompat.widget.ActionMenuView
        if (v0 == null) goto L_0028;
        // virtual: androidx.appcompat.widget.ActionMenuView.isOverflowReserved -> boolean
        result = androidx.appcompat.widget.ActionMenuView.isOverflowReserved(v0);
        v0 = result;
        if (v0 == null) goto L_0028;
        v0 = 1;
        goto L_002a;
        v0 = 0;
        return v0;
    }

    protected void Toolbar(int p0, int p1) {
        v1 = this;
        v2 = p0;
        // super: android.view.ViewGroup.checkLayoutParams -> boolean
        result = android.view.ViewGroup.checkLayoutParams(v1, v2);
        v0 = result;
        if (v0 == null) goto L_0020;
        v0 = (v2 instanceof androidx.appcompat.widget.Toolbar$LayoutParams) ? 1 : 0;
        if (v0 == null) goto L_0020;
        v0 = 1;
        goto L_0022;
        v0 = 0;
        return v0;
    }

    public void Toolbar(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3) {
        v1 = this;
        v0 = v1.mExpandedMenuPresenter; // androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter
        if (v0 != null) goto L_0010;
        v0 = 0;
        goto L_0014;
        v0 = v0.mCurrentExpandedItem; // androidx.appcompat.view.menu.MenuItemImpl
        if (v0 == null) goto L_001e;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.collapseActionView -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.collapseActionView(v0);
        return;
    }

    public void addView(android.view.View p0) {
        v1 = this;
        v0 = v1.mMenuView; // androidx.appcompat.widget.ActionMenuView
        if (v0 == null) goto L_0012;
        androidx.appcompat.widget.ActionMenuView.dismissPopupMenus(v0);
        return;
    }

     void addView(android.view.View p0, int p1) {
        v4 = this;
        v0 = v4.mCollapseButtonView; // android.widget.ImageButton
        if (v0 != null) goto L_0080;
        v0 = new androidx.appcompat.widget.AppCompatImageButton();
        // virtual: androidx.appcompat.widget.Toolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.Toolbar.getContext(v4);
        v1 = result;
        v2 = 0;
        v3 = androidx.appcompat.R$attr.toolbarNavigationButtonStyle; // static int
        v0 = /* new androidx.appcompat.widget.AppCompatImageButton(v1, v2, v3); */ androidx.appcompat.widget.AppCompatImageButton.<init>(v0, v1, v2, v3);
        v4.mCollapseButtonView = v0; // android.widget.ImageButton
        v1 = v4.mCollapseIcon; // android.graphics.drawable.Drawable
        android.widget.ImageButton.setImageDrawable(v0, v1);
        v0 = v4.mCollapseButtonView; // android.widget.ImageButton
        v1 = v4.mCollapseDescription; // java.lang.CharSequence
        android.widget.ImageButton.setContentDescription(v0, v1);
        // virtual: androidx.appcompat.widget.Toolbar.generateDefaultLayoutParams -> androidx.appcompat.widget.Toolbar$LayoutParams
        result = androidx.appcompat.widget.Toolbar.generateDefaultLayoutParams(v4);
        v0 = result;
        v1 = 8388611;
        v2 = v4.mButtonGravity; // int
        v2 = v2 & 112;
        v1 |= v2;
        v0.gravity = v1; // int
        v1 = 2;
        v0.mViewType = v1; // int
        v1 = v4.mCollapseButtonView; // android.widget.ImageButton
        android.widget.ImageButton.setLayoutParams(v1, v0);
        v1 = v4.mCollapseButtonView; // android.widget.ImageButton
        v2 = new androidx.appcompat.widget.Toolbar$3();
        v2 = /* new androidx.appcompat.widget.Toolbar$3(v4); */ androidx.appcompat.widget.Toolbar$3.<init>(v2, v4);
        android.widget.ImageButton.setOnClickListener(v1, v2);
        return;
    }

    protected void attachViewToSpans(android.view.View p0, androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams p1, androidx.recyclerview.widget.LayoutState p2) {
        v1 = this;
        // virtual: androidx.appcompat.widget.Toolbar.generateDefaultLayoutParams -> androidx.appcompat.widget.Toolbar$LayoutParams
        result = androidx.appcompat.widget.Toolbar.generateDefaultLayoutParams(v1);
        v0 = result;
        return v0;
    }

    protected void calculateItemDecorationsForChild(android.view.View p0, android.graphics.Rect p1) {
        v2 = this;
        v0 = new androidx.appcompat.widget.Toolbar$LayoutParams();
        v1 = -2;
        v0 = /* new androidx.appcompat.widget.Toolbar$LayoutParams(v1, v1); */ androidx.appcompat.widget.Toolbar$LayoutParams.<init>(v0, v1, v1);
        return v0;
    }

    public int calculateScrollDirectionForPosition(int p0) {
        v0 = this;
        v1 = p0;
        // virtual: androidx.appcompat.widget.Toolbar.generateLayoutParams -> androidx.appcompat.widget.Toolbar$LayoutParams
        result = androidx.appcompat.widget.Toolbar.generateLayoutParams(v0, v1);
        v1 = result;
        return v1;
    }

    protected boolean canScrollHorizontally() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.appcompat.widget.Toolbar.generateLayoutParams -> androidx.appcompat.widget.Toolbar$LayoutParams
        result = androidx.appcompat.widget.Toolbar.generateLayoutParams(v0, v1);
        v1 = result;
        return v1;
    }

    public boolean canScrollVertically() {
        v2 = this;
        v3 = v8;
        v0 = new androidx.appcompat.widget.Toolbar$LayoutParams();
        // virtual: androidx.appcompat.widget.Toolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.Toolbar.getContext(v2);
        v1 = result;
        v0 = /* new androidx.appcompat.widget.Toolbar$LayoutParams(v1, v3); */ androidx.appcompat.widget.Toolbar$LayoutParams.<init>(v0, v1, v3);
        return v0;
    }

    protected boolean checkForGaps() {
        v2 = this;
        v3 = v8;
        v0 = (v3 instanceof androidx.appcompat.widget.Toolbar$LayoutParams) ? 1 : 0;
        if (v0 == null) goto L_0022;
        v0 = new androidx.appcompat.widget.Toolbar$LayoutParams();
        v1 = v3;
        v1 = (androidx.appcompat.widget.Toolbar$LayoutParams) v0;
        v0 = /* new androidx.appcompat.widget.Toolbar$LayoutParams(v1); */ androidx.appcompat.widget.Toolbar$LayoutParams.<init>(v0, v1);
        return v0;
        v0 = (v3 instanceof androidx.appcompat.app.ActionBar$LayoutParams) ? 1 : 0;
        if (v0 == null) goto L_003c;
        v0 = new androidx.appcompat.widget.Toolbar$LayoutParams();
        v1 = v3;
        v1 = (androidx.appcompat.app.ActionBar$LayoutParams) v0;
        v0 = /* new androidx.appcompat.widget.Toolbar$LayoutParams(v1); */ androidx.appcompat.widget.Toolbar$LayoutParams.<init>(v0, v1);
        return v0;
        v0 = (v3 instanceof android.view.ViewGroup$MarginLayoutParams) ? 1 : 0;
        if (v0 == null) goto L_0056;
        v0 = new androidx.appcompat.widget.Toolbar$LayoutParams();
        v1 = v3;
        v1 = (android.view.ViewGroup$MarginLayoutParams) v0;
        v0 = /* new androidx.appcompat.widget.Toolbar$LayoutParams(v1); */ androidx.appcompat.widget.Toolbar$LayoutParams.<init>(v0, v1);
        return v0;
        v0 = new androidx.appcompat.widget.Toolbar$LayoutParams();
        v0 = /* new androidx.appcompat.widget.Toolbar$LayoutParams(v3); */ androidx.appcompat.widget.Toolbar$LayoutParams.<init>(v0, v3);
        return v0;
    }

    public int computeHorizontalScrollRange(androidx.recyclerview.widget.RecyclerView$State p0) {
        v1 = this;
        v0 = v1.mContentInsets; // androidx.appcompat.widget.RtlSpacingHelper
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.RtlSpacingHelper.getEnd -> int
        result = androidx.appcompat.widget.RtlSpacingHelper.getEnd(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    public int computeScrollExtent(androidx.recyclerview.widget.RecyclerView$State p0) {
        v2 = this;
        v0 = v2.mContentInsetEndWithActions; // int
        v1 = -0.0f; // 0x80000000
        if (v0 == v1) goto L_0012;
        goto L_001a;
        // virtual: androidx.appcompat.widget.Toolbar.getContentInsetEnd -> int
        result = androidx.appcompat.widget.Toolbar.getContentInsetEnd(v2);
        v0 = result;
        return v0;
    }

    public int computeScrollOffset(androidx.recyclerview.widget.RecyclerView$State p0) {
        v1 = this;
        v0 = v1.mContentInsets; // androidx.appcompat.widget.RtlSpacingHelper
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.RtlSpacingHelper.getLeft -> int
        result = androidx.appcompat.widget.RtlSpacingHelper.getLeft(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    public int computeScrollRange(androidx.recyclerview.widget.RecyclerView$State p0) {
        v1 = this;
        v0 = v1.mContentInsets; // androidx.appcompat.widget.RtlSpacingHelper
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.RtlSpacingHelper.getRight -> int
        result = androidx.appcompat.widget.RtlSpacingHelper.getRight(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    public android.graphics.PointF computeScrollVectorForPosition(int p0) {
        v1 = this;
        v0 = v1.mContentInsets; // androidx.appcompat.widget.RtlSpacingHelper
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.widget.RtlSpacingHelper.getStart -> int
        result = androidx.appcompat.widget.RtlSpacingHelper.getStart(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    public int computeVerticalScrollExtent(androidx.recyclerview.widget.RecyclerView$State p0) {
        v2 = this;
        v0 = v2.mContentInsetStartWithNavigation; // int
        v1 = -0.0f; // 0x80000000
        if (v0 == v1) goto L_0012;
        goto L_001a;
        // virtual: androidx.appcompat.widget.Toolbar.getContentInsetStart -> int
        result = androidx.appcompat.widget.Toolbar.getContentInsetStart(v2);
        v0 = result;
        return v0;
    }

    public int computeVerticalScrollRange(androidx.recyclerview.widget.RecyclerView$State p0) {
        v4 = this;
        v0 = 0;
        v1 = v4.mMenuView; // androidx.appcompat.widget.ActionMenuView
        v2 = 0;
        if (v1 == null) goto L_0030;
        // virtual: androidx.appcompat.widget.ActionMenuView.peekMenu -> androidx.appcompat.view.menu.MenuBuilder
        result = androidx.appcompat.widget.ActionMenuView.peekMenu(v1);
        v1 = result;
        if (v1 == null) goto L_002c;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.hasVisibleItems -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.hasVisibleItems(v1);
        v3 = result;
        if (v3 == null) goto L_002c;
        v3 = 1;
        goto L_002e;
        v3 = 0;
        v0 = v3;
        if (v0 == null) goto L_0052;
        // virtual: androidx.appcompat.widget.Toolbar.getContentInsetEnd -> int
        result = androidx.appcompat.widget.Toolbar.getContentInsetEnd(v4);
        v1 = result;
        v3 = v4.mContentInsetEndWithActions; // int
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v2);
        v2 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v2);
        v1 = result;
        goto L_005a;
        // virtual: androidx.appcompat.widget.Toolbar.getContentInsetEnd -> int
        result = androidx.appcompat.widget.Toolbar.getContentInsetEnd(v4);
        v1 = result;
        return v1;
    }

    public int convertFocusDirectionToLayoutDirection(int p0) {
        v2 = this;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v2);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_001c;
        // virtual: androidx.appcompat.widget.Toolbar.getCurrentContentInsetEnd -> int
        result = androidx.appcompat.widget.Toolbar.getCurrentContentInsetEnd(v2);
        v0 = result;
        goto L_0024;
        // virtual: androidx.appcompat.widget.Toolbar.getCurrentContentInsetStart -> int
        result = androidx.appcompat.widget.Toolbar.getCurrentContentInsetStart(v2);
        v0 = result;
        return v0;
    }

    public androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem createFullSpanItemFromEnd(int p0) {
        v2 = this;
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v2);
        v0 = result;
        v1 = 1;
        if (v0 != v1) goto L_001c;
        // virtual: androidx.appcompat.widget.Toolbar.getCurrentContentInsetStart -> int
        result = androidx.appcompat.widget.Toolbar.getCurrentContentInsetStart(v2);
        v0 = result;
        goto L_0024;
        // virtual: androidx.appcompat.widget.Toolbar.getCurrentContentInsetEnd -> int
        result = androidx.appcompat.widget.Toolbar.getCurrentContentInsetEnd(v2);
        v0 = result;
        return v0;
    }

    public androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem createFullSpanItemFromStart(int p0) {
        v3 = this;
        // virtual: androidx.appcompat.widget.Toolbar.getNavigationIcon -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.Toolbar.getNavigationIcon(v3);
        v0 = result;
        if (v0 == null) goto L_0030;
        // virtual: androidx.appcompat.widget.Toolbar.getContentInsetStart -> int
        result = androidx.appcompat.widget.Toolbar.getContentInsetStart(v3);
        v0 = result;
        v1 = v3.mContentInsetStartWithNavigation; // int
        v2 = 0;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v2);
        v1 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v0, v1);
        v0 = result;
        goto L_0038;
        // virtual: androidx.appcompat.widget.Toolbar.getContentInsetStart -> int
        result = androidx.appcompat.widget.Toolbar.getContentInsetStart(v3);
        v0 = result;
        return v0;
    }

    public android.view.View findContainingItemView(android.view.View p0) {
        v1 = this;
        v0 = v1.mLogoView; // android.widget.ImageView
        if (v0 == null) goto L_0016;
        // virtual: android.widget.ImageView.getDrawable -> android.graphics.drawable.Drawable
        result = android.widget.ImageView.getDrawable(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    public int[] findFirstCompletelyVisibleItemPositions(int[] p0) {
        v1 = this;
        v0 = v1.mLogoView; // android.widget.ImageView
        if (v0 == null) goto L_0016;
        // virtual: android.widget.ImageView.getContentDescription -> java.lang.CharSequence
        result = android.widget.ImageView.getContentDescription(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    public int findFirstReferenceChildPosition(int p0) {
        v1 = this;
        androidx.appcompat.widget.Toolbar.ensureMenu(v1);
        v0 = v1.mMenuView; // androidx.appcompat.widget.ActionMenuView
        // virtual: androidx.appcompat.widget.ActionMenuView.getMenu -> android.view.Menu
        result = androidx.appcompat.widget.ActionMenuView.getMenu(v0);
        v0 = result;
        return v0;
    }

    public android.view.View findFirstVisibleItemClosestToStart(boolean p0) {
        v1 = this;
        v0 = v1.mNavButtonView; // android.widget.ImageButton
        if (v0 == null) goto L_0016;
        // virtual: android.widget.ImageButton.getContentDescription -> java.lang.CharSequence
        result = android.widget.ImageButton.getContentDescription(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    public int findFirstVisibleItemPositionInt() {
        v1 = this;
        v0 = v1.mNavButtonView; // android.widget.ImageButton
        if (v0 == null) goto L_0016;
        // virtual: android.widget.ImageButton.getDrawable -> android.graphics.drawable.Drawable
        result = android.widget.ImageButton.getDrawable(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

     int[] findFirstVisibleItemPositions(int[] p0) {
        v1 = this;
        v0 = v1.mOuterActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        return v0;
    }

    public int[] findLastCompletelyVisibleItemPositions(int[] p0) {
        v1 = this;
        androidx.appcompat.widget.Toolbar.ensureMenu(v1);
        v0 = v1.mMenuView; // androidx.appcompat.widget.ActionMenuView
        // virtual: androidx.appcompat.widget.ActionMenuView.getOverflowIcon -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.ActionMenuView.getOverflowIcon(v0);
        v0 = result;
        return v0;
    }

     void fixStartGap(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, boolean p2) {
        v1 = this;
        v0 = v1.mPopupContext; // android.content.Context
        return v0;
    }

    public androidx.recyclerview.widget.RecyclerView$LayoutParams generateDefaultLayoutParams() {
        v1 = this;
        v0 = v1.mPopupTheme; // int
        return v0;
    }

    public androidx.recyclerview.widget.RecyclerView$LayoutParams generateLayoutParams(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v0 = v1.mSubtitleText; // java.lang.CharSequence
        return v0;
    }

    public int getChildCount() {
        v1 = this;
        v0 = v1.mTitleText; // java.lang.CharSequence
        return v0;
    }

    public int getChildMeasureSpec(int p0, int p1, int p2, int p3, boolean p4) {
        v1 = this;
        v0 = v1.mTitleMarginBottom; // int
        return v0;
    }

    public boolean getClipToPadding() {
        v1 = this;
        v0 = v1.mTitleMarginEnd; // int
        return v0;
    }

    public int getColumnCountForAccessibility(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1) {
        v1 = this;
        v0 = v1.mTitleMarginStart; // int
        return v0;
    }

    public int getFirstChildPosition() {
        v1 = this;
        v0 = v1.mTitleMarginTop; // int
        return v0;
    }

    public int getLayoutDirection() {
        v2 = this;
        v0 = v2.mWrapper; // androidx.appcompat.widget.ToolbarWidgetWrapper
        if (v0 != null) goto L_001c;
        v0 = new androidx.appcompat.widget.ToolbarWidgetWrapper();
        v1 = 1;
        v0 = /* new androidx.appcompat.widget.ToolbarWidgetWrapper(v2, v1); */ androidx.appcompat.widget.ToolbarWidgetWrapper.<init>(v0, v2, v1);
        v2.mWrapper = v0; // androidx.appcompat.widget.ToolbarWidgetWrapper
        v0 = v2.mWrapper; // androidx.appcompat.widget.ToolbarWidgetWrapper
        return v0;
    }

    public int getMaxEnd(int p0) {
        v1 = this;
        v0 = v1.mExpandedMenuPresenter; // androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter
        if (v0 == null) goto L_0018;
        v0 = v0.mCurrentExpandedItem; // androidx.appcompat.view.menu.MenuItemImpl
        if (v0 == null) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public int getMaxStart(int p0) {
        v1 = this;
        v0 = v1.mMenuView; // androidx.appcompat.widget.ActionMenuView
        if (v0 == null) goto L_001c;
        // virtual: androidx.appcompat.widget.ActionMenuView.hideOverflowMenu -> boolean
        result = androidx.appcompat.widget.ActionMenuView.hideOverflowMenu(v0);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

    public int getMinEnd(int p0) {
        v2 = this;
        v3 = p0;
        // direct: androidx.appcompat.widget.Toolbar.getMenuInflater -> android.view.MenuInflater
        result = androidx.appcompat.widget.Toolbar.getMenuInflater(v2);
        v0 = result;
        // virtual: androidx.appcompat.widget.Toolbar.getMenu -> android.view.Menu
        result = androidx.appcompat.widget.Toolbar.getMenu(v2);
        v1 = result;
        android.view.MenuInflater.inflate(v0, v3, v1);
        return;
    }

    public int getMinimumWidth() {
        v1 = this;
        v0 = v1.mMenuView; // androidx.appcompat.widget.ActionMenuView
        if (v0 == null) goto L_001c;
        // virtual: androidx.appcompat.widget.ActionMenuView.isOverflowMenuShowPending -> boolean
        result = androidx.appcompat.widget.ActionMenuView.isOverflowMenuShowPending(v0);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

    public androidx.recyclerview.widget.StaggeredGridLayoutManager$Span getNextSpan(androidx.recyclerview.widget.LayoutState p0) {
        v1 = this;
        v0 = v1.mMenuView; // androidx.appcompat.widget.ActionMenuView
        if (v0 == null) goto L_001c;
        // virtual: androidx.appcompat.widget.ActionMenuView.isOverflowMenuShowing -> boolean
        result = androidx.appcompat.widget.ActionMenuView.isOverflowMenuShowing(v0);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

    public int getOrientation() {
        v5 = this;
        v0 = v5.mTitleTextView; // android.widget.TextView
        v1 = 0;
        if (v0 != null) goto L_0010;
        return v1;
        // virtual: android.widget.TextView.getLayout -> android.text.Layout
        result = android.widget.TextView.getLayout(v0);
        v0 = result;
        if (v0 != null) goto L_001e;
        return v1;
        // virtual: android.text.Layout.getLineCount -> int
        result = android.text.Layout.getLineCount(v0);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_0042;
        // virtual: android.text.Layout.getEllipsisCount -> int
        result = android.text.Layout.getEllipsisCount(v0, v3);
        v4 = result;
        if (v4 <= 0) goto L_003c;
        v1 = 1;
        return v1;
        v3 = v3 + 1;
        goto L_0028;
        return v1;
    }

    protected int getPosition(android.view.View p0) {
        v1 = this;
        android.view.ViewGroup.onDetachedFromWindow(v1);
        v0 = v1.mShowOverflowMenuRunnable; // java.lang.Runnable
        // virtual: androidx.appcompat.widget.Toolbar.removeCallbacks -> boolean
        result = androidx.appcompat.widget.Toolbar.removeCallbacks(v1, v0);
        return;
    }

    public androidx.recyclerview.widget.RecyclerView$LayoutManager$Properties getProperties(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3) {
        v5 = this;
        v6 = p0;
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v6);
        v0 = result;
        v1 = 0;
        v2 = 9;
        if (v0 != v2) goto L_001e;
        v5.mEatingHover = v1; // boolean
        v3 = v5.mEatingHover; // boolean
        v4 = 1;
        if (v3 != null) goto L_003c;
        // super: android.view.ViewGroup.onHoverEvent -> boolean
        result = android.view.ViewGroup.onHoverEvent(v5, v6);
        v3 = result;
        if (v0 != v2) goto L_003c;
        if (v3 != null) goto L_003c;
        v5.mEatingHover = v4; // boolean
        v2 = 10;
        if (v0 == v2) goto L_004a;
        v2 = 3;
        if (v0 != v2) goto L_004e;
        v5.mEatingHover = v1; // boolean
        return v4;
    }

    protected boolean getReverseLayout() {
        v19 = this;
        v20 = v29;
        v21 = v30;
        v22 = v31;
        v23 = v32;
        v24 = v33;
        v0 = v19;
        result = androidx.core.view.ViewCompat.getLayoutDirection(v19); // int
        v1 = result;
        v2 = 1;
        v3 = 0;
        if (v1 != v2) goto L_0030;
        v1 = 1;
        goto L_0032;
        v1 = 0;
        result = androidx.appcompat.widget.Toolbar.getWidth(v19); // int
        v4 = result;
        result = androidx.appcompat.widget.Toolbar.getHeight(v19); // int
        v5 = result;
        result = androidx.appcompat.widget.Toolbar.getPaddingLeft(v19); // int
        v6 = result;
        result = androidx.appcompat.widget.Toolbar.getPaddingRight(v19); // int
        v7 = result;
        result = androidx.appcompat.widget.Toolbar.getPaddingTop(v19); // int
        v8 = result;
        result = androidx.appcompat.widget.Toolbar.getPaddingBottom(v19); // int
        v9 = result;
        v10 = v4 - v7;
        v11 = v0.mTempMargins; // int[]
        v0[v11] = v3;
        v0[v11] = v3;
        result = androidx.core.view.ViewCompat.getMinimumHeight(v19); // int
        v12 = result;
        if (v12 < 0) goto L_008e;
        v13 = v24 - v22;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v12, v13);
        v12 = result;
        goto L_0090;
        v12 = 0;
        v13 = v0.mNavButtonView; // android.widget.ImageButton
        // direct: androidx.appcompat.widget.Toolbar.shouldLayout -> boolean
        result = androidx.appcompat.widget.Toolbar.shouldLayout(v0, v13);
        v13 = result;
        if (v13 == null) goto L_00c6;
        if (v1 == null) goto L_00b6;
        v13 = v0.mNavButtonView; // android.widget.ImageButton
        // direct: androidx.appcompat.widget.Toolbar.layoutChildRight -> int
        result = androidx.appcompat.widget.Toolbar.layoutChildRight(v0, v13, v10, v11, v12);
        v13 = result;
        v14 = v13;
        v13 = v6;
        goto L_00ca;
        v13 = v0.mNavButtonView; // android.widget.ImageButton
        // direct: androidx.appcompat.widget.Toolbar.layoutChildLeft -> int
        result = androidx.appcompat.widget.Toolbar.layoutChildLeft(v0, v13, v6, v11, v12);
        v13 = result;
        v14 = v10;
        goto L_00ca;
        v13 = v6;
        v14 = v10;
        v15 = v0.mCollapseButtonView; // android.widget.ImageButton
        // direct: androidx.appcompat.widget.Toolbar.shouldLayout -> boolean
        result = androidx.appcompat.widget.Toolbar.shouldLayout(v0, v15);
        v15 = result;
        if (v15 == null) goto L_00f8;
        if (v1 == null) goto L_00ec;
        v15 = v0.mCollapseButtonView; // android.widget.ImageButton
        // direct: androidx.appcompat.widget.Toolbar.layoutChildRight -> int
        result = androidx.appcompat.widget.Toolbar.layoutChildRight(v0, v15, v14, v11, v12);
        v14 = result;
        goto L_00f8;
        v15 = v0.mCollapseButtonView; // android.widget.ImageButton
        // direct: androidx.appcompat.widget.Toolbar.layoutChildLeft -> int
        result = androidx.appcompat.widget.Toolbar.layoutChildLeft(v0, v15, v13, v11, v12);
        v13 = result;
        v15 = v0.mMenuView; // androidx.appcompat.widget.ActionMenuView
        // direct: androidx.appcompat.widget.Toolbar.shouldLayout -> boolean
        result = androidx.appcompat.widget.Toolbar.shouldLayout(v0, v15);
        v15 = result;
        if (v15 == null) goto L_0126;
        if (v1 == null) goto L_011a;
        v15 = v0.mMenuView; // androidx.appcompat.widget.ActionMenuView
        // direct: androidx.appcompat.widget.Toolbar.layoutChildLeft -> int
        result = androidx.appcompat.widget.Toolbar.layoutChildLeft(v0, v15, v13, v11, v12);
        v13 = result;
        goto L_0126;
        v15 = v0.mMenuView; // androidx.appcompat.widget.ActionMenuView
        // direct: androidx.appcompat.widget.Toolbar.layoutChildRight -> int
        result = androidx.appcompat.widget.Toolbar.layoutChildRight(v0, v15, v14, v11, v12);
        v14 = result;
        result = androidx.appcompat.widget.Toolbar.getCurrentContentInsetLeft(v19); // int
        v15 = result;
        result = androidx.appcompat.widget.Toolbar.getCurrentContentInsetRight(v19); // int
        v16 = result;
        v2 = v15 - v13;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v2);
        v2 = result;
        v0[v11] = v2;
        v2 = v10 - v14;
        v2 = v16 - v2;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v2);
        v2 = result;
        v17 = 1;
        v0[v11] = v2;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v13, v15);
        v2 = result;
        v10 = v10 - v16;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v14, v10);
        v10 = result;
        v13 = v0.mExpandedActionView; // android.view.View
        // direct: androidx.appcompat.widget.Toolbar.shouldLayout -> boolean
        result = androidx.appcompat.widget.Toolbar.shouldLayout(v0, v13);
        v13 = result;
        if (v13 == null) goto L_01a0;
        if (v1 == null) goto L_0194;
        v13 = v0.mExpandedActionView; // android.view.View
        // direct: androidx.appcompat.widget.Toolbar.layoutChildRight -> int
        result = androidx.appcompat.widget.Toolbar.layoutChildRight(v0, v13, v10, v11, v12);
        v10 = result;
        goto L_01a0;
        v13 = v0.mExpandedActionView; // android.view.View
        // direct: androidx.appcompat.widget.Toolbar.layoutChildLeft -> int
        result = androidx.appcompat.widget.Toolbar.layoutChildLeft(v0, v13, v2, v11, v12);
        v2 = result;
        v13 = v0.mLogoView; // android.widget.ImageView
        // direct: androidx.appcompat.widget.Toolbar.shouldLayout -> boolean
        result = androidx.appcompat.widget.Toolbar.shouldLayout(v0, v13);
        v13 = result;
        if (v13 == null) goto L_01ce;
        if (v1 == null) goto L_01c2;
        v13 = v0.mLogoView; // android.widget.ImageView
        // direct: androidx.appcompat.widget.Toolbar.layoutChildRight -> int
        result = androidx.appcompat.widget.Toolbar.layoutChildRight(v0, v13, v10, v11, v12);
        v10 = result;
        goto L_01ce;
        v13 = v0.mLogoView; // android.widget.ImageView
        // direct: androidx.appcompat.widget.Toolbar.layoutChildLeft -> int
        result = androidx.appcompat.widget.Toolbar.layoutChildLeft(v0, v13, v2, v11, v12);
        v2 = result;
        v13 = v0.mTitleTextView; // android.widget.TextView
        // direct: androidx.appcompat.widget.Toolbar.shouldLayout -> boolean
        result = androidx.appcompat.widget.Toolbar.shouldLayout(v0, v13);
        v13 = result;
        v14 = v0.mSubtitleTextView; // android.widget.TextView
        // direct: androidx.appcompat.widget.Toolbar.shouldLayout -> boolean
        result = androidx.appcompat.widget.Toolbar.shouldLayout(v0, v14);
        v14 = result;
        if (v13 == null) goto L_021e;
        v15 = v0.mTitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.widget.TextView.getLayoutParams(v15);
        v15 = result;
        v15 = (androidx.appcompat.widget.Toolbar$LayoutParams) v0;
        v3 = v15.topMargin; // int
        v23 = v7;
        v7 = v0.mTitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredHeight -> int
        result = android.widget.TextView.getMeasuredHeight(v7);
        v7 = result;
        v3 += v7;
        v7 = v15.bottomMargin; // int
        v3 += v7;
        v7 = 0;
        v3 += v7;
        goto L_0224;
        v23 = v7;
        v3 = 0;
        if (v14 == null) goto L_0258;
        v7 = v0.mSubtitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.widget.TextView.getLayoutParams(v7);
        v7 = result;
        v7 = (androidx.appcompat.widget.Toolbar$LayoutParams) v0;
        v15 = v7.topMargin; // int
        v16 = v4;
        v4 = v0.mSubtitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredHeight -> int
        result = android.widget.TextView.getMeasuredHeight(v4);
        v4 = result;
        v15 += v4;
        v4 = v7.bottomMargin; // int
        v15 += v4;
        v3 += v15;
        goto L_025c;
        v16 = v4;
        if (v13 != null) goto L_0274;
        if (v14 == null) goto L_0266;
        goto L_0274;
        v18 = v6;
        v22 = v12;
        v1 = 0;
        goto L_0544;
        if (v13 == null) goto L_027e;
        v4 = v0.mTitleTextView; // android.widget.TextView
        goto L_0282;
        v4 = v0.mSubtitleTextView; // android.widget.TextView
        if (v14 == null) goto L_028c;
        v7 = v0.mSubtitleTextView; // android.widget.TextView
        goto L_0290;
        v7 = v0.mTitleTextView; // android.widget.TextView
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v4 = result;
        v4 = (androidx.appcompat.widget.Toolbar$LayoutParams) v0;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v7);
        v7 = result;
        v7 = (androidx.appcompat.widget.Toolbar$LayoutParams) v0;
        if (v13 == null) goto L_02bc;
        v15 = v0.mTitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredWidth -> int
        result = android.widget.TextView.getMeasuredWidth(v15);
        v15 = result;
        if (v15 > 0) goto L_02d0;
        if (v14 == null) goto L_02d6;
        v15 = v0.mSubtitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredWidth -> int
        result = android.widget.TextView.getMeasuredWidth(v15);
        v15 = result;
        if (v15 <= 0) goto L_02d6;
        v17 = 1;
        goto L_02da;
        v17 = 0;
        v15 = v0.mGravity; // int
        v15 = v15 & 112;
        switch (v15) { /* packed/sparse-switch */ }
        v15 = v5 - v8;
        v15 -= v9;
        v15 -= v3;
        v15 = v15 / 2;
        v18 = v6;
        v6 = v4.topMargin; // int
        v22 = v12;
        v12 = v0.mTitleMarginTop; // int
        v6 += v12;
        if (v15 >= v6) goto L_0352;
        v3 = v4.topMargin; // int
        v4 = v0.mTitleMarginTop; // int
        v15 = v3 + v4;
        goto L_0380;
        v5 -= v9;
        v4 = v7.bottomMargin; // int
        v5 -= v4;
        v4 = v0.mTitleMarginBottom; // int
        v5 -= v4;
        v5 -= v3;
        v18 = v6;
        v22 = v12;
        goto L_0386;
        result = androidx.appcompat.widget.Toolbar.getPaddingTop(v19); // int
        v3 = result;
        v4 = v4.topMargin; // int
        v3 += v4;
        v4 = v0.mTitleMarginTop; // int
        v5 = v3 + v4;
        v18 = v6;
        v22 = v12;
        goto L_0386;
        v5 -= v9;
        v5 -= v3;
        v5 -= v15;
        v5 -= v8;
        v3 = v4.bottomMargin; // int
        v4 = v0.mTitleMarginBottom; // int
        v3 += v4;
        if (v5 >= v3) goto L_0380;
        v3 = v7.bottomMargin; // int
        v4 = v0.mTitleMarginBottom; // int
        v3 += v4;
        v3 -= v5;
        v15 -= v3;
        v3 = 0;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v15);
        v15 = result;
        v5 = v8 + v15;
        if (v1 == null) goto L_046e;
        if (v17 == null) goto L_0394;
        v1 = v0.mTitleMarginStart; // int
        goto L_0396;
        v1 = 0;
        v3 = 1;
        v4 = v0[v11];
        v1 -= v4;
        v4 = 0;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v4, v1);
        v6 = result;
        v10 -= v6;
        v1 = -v1;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v4, v1);
        v1 = result;
        v0[v11] = v1;
        if (v13 == null) goto L_0408;
        v1 = v0.mTitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.widget.TextView.getLayoutParams(v1);
        v1 = result;
        v1 = (androidx.appcompat.widget.Toolbar$LayoutParams) v0;
        v3 = v0.mTitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredWidth -> int
        result = android.widget.TextView.getMeasuredWidth(v3);
        v3 = result;
        v3 = v10 - v3;
        v4 = v0.mTitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredHeight -> int
        result = android.widget.TextView.getMeasuredHeight(v4);
        v4 = result;
        v4 += v5;
        v6 = v0.mTitleTextView; // android.widget.TextView
        android.widget.TextView.layout(v6, v3, v5, v10, v4);
        v5 = v0.mTitleMarginEnd; // int
        v3 -= v5;
        v1 = v1.bottomMargin; // int
        v5 = v4 + v1;
        goto L_040a;
        v3 = v10;
        if (v14 == null) goto L_045a;
        v1 = v0.mSubtitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.widget.TextView.getLayoutParams(v1);
        v1 = result;
        v1 = (androidx.appcompat.widget.Toolbar$LayoutParams) v0;
        v4 = v1.topMargin; // int
        v5 += v4;
        v4 = v0.mSubtitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredWidth -> int
        result = android.widget.TextView.getMeasuredWidth(v4);
        v4 = result;
        v4 = v10 - v4;
        v6 = v0.mSubtitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredHeight -> int
        result = android.widget.TextView.getMeasuredHeight(v6);
        v6 = result;
        v6 += v5;
        v7 = v0.mSubtitleTextView; // android.widget.TextView
        android.widget.TextView.layout(v7, v4, v5, v10, v6);
        v4 = v0.mTitleMarginEnd; // int
        v4 = v10 - v4;
        v1 = v1.bottomMargin; // int
        goto L_045c;
        v4 = v10;
        if (v17 == null) goto L_046a;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v3, v4);
        v1 = result;
        v10 = v1;
        v1 = 0;
        goto L_0544;
        if (v17 == null) goto L_0478;
        v7 = v0.mTitleMarginStart; // int
        goto L_047a;
        v7 = 0;
        v1 = 0;
        v3 = v0[v11];
        v7 -= v3;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v7);
        v3 = result;
        v2 += v3;
        v3 = -v7;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v3);
        v3 = result;
        v0[v11] = v3;
        if (v13 == null) goto L_04e8;
        v3 = v0.mTitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.widget.TextView.getLayoutParams(v3);
        v3 = result;
        v3 = (androidx.appcompat.widget.Toolbar$LayoutParams) v0;
        v4 = v0.mTitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredWidth -> int
        result = android.widget.TextView.getMeasuredWidth(v4);
        v4 = result;
        v4 += v2;
        v6 = v0.mTitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredHeight -> int
        result = android.widget.TextView.getMeasuredHeight(v6);
        v6 = result;
        v6 += v5;
        v7 = v0.mTitleTextView; // android.widget.TextView
        android.widget.TextView.layout(v7, v2, v5, v4, v6);
        v5 = v0.mTitleMarginEnd; // int
        v4 += v5;
        v3 = v3.bottomMargin; // int
        v5 = v6 + v3;
        goto L_04ea;
        v4 = v2;
        if (v14 == null) goto L_0536;
        v3 = v0.mSubtitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.widget.TextView.getLayoutParams(v3);
        v3 = result;
        v3 = (androidx.appcompat.widget.Toolbar$LayoutParams) v0;
        v6 = v3.topMargin; // int
        v5 += v6;
        v6 = v0.mSubtitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredWidth -> int
        result = android.widget.TextView.getMeasuredWidth(v6);
        v6 = result;
        v6 += v2;
        v7 = v0.mSubtitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredHeight -> int
        result = android.widget.TextView.getMeasuredHeight(v7);
        v7 = result;
        v7 += v5;
        v8 = v0.mSubtitleTextView; // android.widget.TextView
        android.widget.TextView.layout(v8, v2, v5, v6, v7);
        v5 = v0.mTitleMarginEnd; // int
        v6 += v5;
        v3 = v3.bottomMargin; // int
        goto L_0538;
        v6 = v2;
        if (v17 == null) goto L_0544;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v4, v6);
        v2 = result;
        v3 = v0.mTempViews; // java.util.ArrayList
        v4 = 3;
        androidx.appcompat.widget.Toolbar.addCustomViewsWithGravity(v0, v3, v4);
        v3 = v0.mTempViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        v7 = 0;
        if (v7 >= v3) goto L_0584;
        v4 = v0.mTempViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v7);
        v4 = result;
        v4 = (android.view.View) v0;
        v12 = v22;
        // direct: androidx.appcompat.widget.Toolbar.layoutChildLeft -> int
        result = androidx.appcompat.widget.Toolbar.layoutChildLeft(v0, v4, v2, v11, v12);
        v2 = result;
        v7 = v7 + 1;
        goto L_055e;
        v12 = v22;
        v3 = v0.mTempViews; // java.util.ArrayList
        v4 = 5;
        androidx.appcompat.widget.Toolbar.addCustomViewsWithGravity(v0, v3, v4);
        v3 = v0.mTempViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        v7 = 0;
        if (v7 >= v3) goto L_05c4;
        v4 = v0.mTempViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v7);
        v4 = result;
        v4 = (android.view.View) v0;
        // direct: androidx.appcompat.widget.Toolbar.layoutChildRight -> int
        result = androidx.appcompat.widget.Toolbar.layoutChildRight(v0, v4, v10, v11, v12);
        v10 = result;
        v7 = v7 + 1;
        goto L_05a2;
        v3 = v0.mTempViews; // java.util.ArrayList
        v4 = 1;
        androidx.appcompat.widget.Toolbar.addCustomViewsWithGravity(v0, v3, v4);
        v3 = v0.mTempViews; // java.util.ArrayList
        // direct: androidx.appcompat.widget.Toolbar.getViewListMeasuredWidth -> int
        result = androidx.appcompat.widget.Toolbar.getViewListMeasuredWidth(v0, v3, v11);
        v3 = result;
        v4 = v16 - v18;
        v4 = v4 - v23;
        v4 = v4 / 2;
        v6 = v18 + v4;
        v4 = v3 / 2;
        v6 -= v4;
        v3 += v6;
        if (v6 >= v2) goto L_05fa;
        goto L_0608;
        if (v3 <= v10) goto L_0606;
        v3 -= v10;
        v2 = v6 - v3;
        goto L_0608;
        v2 = v6;
        v3 = v0.mTempViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v3 = result;
        if (v1 >= v3) goto L_0638;
        v4 = v0.mTempViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v1);
        v4 = result;
        v4 = (android.view.View) v0;
        // direct: androidx.appcompat.widget.Toolbar.layoutChildLeft -> int
        result = androidx.appcompat.widget.Toolbar.layoutChildLeft(v0, v4, v2, v11, v12);
        v2 = result;
        v1 = v1 + 1;
        goto L_0616;
        v1 = v0.mTempViews; // java.util.ArrayList
        java.util.ArrayList.clear(v1);
        return;
        v0 = v48;
        v0[v0] = v0;
        goto L_0650;
        v0 = "str_2097152";
    }

    protected int getRowCountForAccessibility(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1) {
        v23 = this;
        v24 = p0;
        v25 = p1;
        v7 = v23;
        v8 = 0;
        v9 = 0;
        v10 = 0;
        v11 = v7.mTempMargins; // int[]
        result = androidx.appcompat.widget.ViewUtils.isLayoutRtl(v23); // boolean
        v0 = result;
        if (v0 == null) goto L_0030;
        v0 = 1;
        v1 = 0;
        v12 = v0;
        v13 = v1;
        goto L_0038;
        v0 = 0;
        v1 = 1;
        v12 = v0;
        v13 = v1;
        v14 = 0;
        v0 = v7.mNavButtonView; // android.widget.ImageButton
        // direct: androidx.appcompat.widget.Toolbar.shouldLayout -> boolean
        result = androidx.appcompat.widget.Toolbar.shouldLayout(v7, v0);
        v0 = result;
        if (v0 == null) goto L_00ba;
        v1 = v7.mNavButtonView; // android.widget.ImageButton
        v5 = 0;
        v6 = v7.mMaxButtonHeight; // int
        v0 = v23;
        v2 = v24;
        v3 = v8;
        v4 = v25;
        androidx.appcompat.widget.Toolbar.measureChildConstrained(v0, v1, v2, v3, v4, v5, v6);
        v0 = v7.mNavButtonView; // android.widget.ImageButton
        // virtual: android.widget.ImageButton.getMeasuredWidth -> int
        result = android.widget.ImageButton.getMeasuredWidth(v0);
        v0 = result;
        v1 = v7.mNavButtonView; // android.widget.ImageButton
        // direct: androidx.appcompat.widget.Toolbar.getHorizontalMargins -> int
        result = androidx.appcompat.widget.Toolbar.getHorizontalMargins(v7, v1);
        v1 = result;
        v14 = v0 + v1;
        v0 = v7.mNavButtonView; // android.widget.ImageButton
        // virtual: android.widget.ImageButton.getMeasuredHeight -> int
        result = android.widget.ImageButton.getMeasuredHeight(v0);
        v0 = result;
        v1 = v7.mNavButtonView; // android.widget.ImageButton
        // direct: androidx.appcompat.widget.Toolbar.getVerticalMargins -> int
        result = androidx.appcompat.widget.Toolbar.getVerticalMargins(v7, v1);
        v1 = result;
        v0 += v1;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v9, v0);
        v9 = result;
        v0 = v7.mNavButtonView; // android.widget.ImageButton
        // virtual: android.widget.ImageButton.getMeasuredState -> int
        result = android.widget.ImageButton.getMeasuredState(v0);
        v0 = result;
        // static: android.view.View.combineMeasuredStates -> int
        result = android.view.View.combineMeasuredStates(v10, v0);
        v10 = result;
        v0 = v7.mCollapseButtonView; // android.widget.ImageButton
        // direct: androidx.appcompat.widget.Toolbar.shouldLayout -> boolean
        result = androidx.appcompat.widget.Toolbar.shouldLayout(v7, v0);
        v0 = result;
        if (v0 == null) goto L_013a;
        v1 = v7.mCollapseButtonView; // android.widget.ImageButton
        v5 = 0;
        v6 = v7.mMaxButtonHeight; // int
        v0 = v23;
        v2 = v24;
        v3 = v8;
        v4 = v25;
        androidx.appcompat.widget.Toolbar.measureChildConstrained(v0, v1, v2, v3, v4, v5, v6);
        v0 = v7.mCollapseButtonView; // android.widget.ImageButton
        // virtual: android.widget.ImageButton.getMeasuredWidth -> int
        result = android.widget.ImageButton.getMeasuredWidth(v0);
        v0 = result;
        v1 = v7.mCollapseButtonView; // android.widget.ImageButton
        // direct: androidx.appcompat.widget.Toolbar.getHorizontalMargins -> int
        result = androidx.appcompat.widget.Toolbar.getHorizontalMargins(v7, v1);
        v1 = result;
        v14 = v0 + v1;
        v0 = v7.mCollapseButtonView; // android.widget.ImageButton
        // virtual: android.widget.ImageButton.getMeasuredHeight -> int
        result = android.widget.ImageButton.getMeasuredHeight(v0);
        v0 = result;
        v1 = v7.mCollapseButtonView; // android.widget.ImageButton
        // direct: androidx.appcompat.widget.Toolbar.getVerticalMargins -> int
        result = androidx.appcompat.widget.Toolbar.getVerticalMargins(v7, v1);
        v1 = result;
        v0 += v1;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v9, v0);
        v9 = result;
        v0 = v7.mCollapseButtonView; // android.widget.ImageButton
        // virtual: android.widget.ImageButton.getMeasuredState -> int
        result = android.widget.ImageButton.getMeasuredState(v0);
        v0 = result;
        // static: android.view.View.combineMeasuredStates -> int
        result = android.view.View.combineMeasuredStates(v10, v0);
        v10 = result;
        result = androidx.appcompat.widget.Toolbar.getCurrentContentInsetStart(v23); // int
        v15 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v15, v14);
        v0 = result;
        v8 += v0;
        v0 = v15 - v14;
        v6 = 0;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v6, v0);
        v0 = result;
        v0[v11] = v0;
        v16 = 0;
        v0 = v7.mMenuView; // androidx.appcompat.widget.ActionMenuView
        // direct: androidx.appcompat.widget.Toolbar.shouldLayout -> boolean
        result = androidx.appcompat.widget.Toolbar.shouldLayout(v7, v0);
        v0 = result;
        if (v0 == null) goto L_01f6;
        v1 = v7.mMenuView; // androidx.appcompat.widget.ActionMenuView
        v5 = 0;
        v4 = v7.mMaxButtonHeight; // int
        v0 = v23;
        v2 = v24;
        v3 = v8;
        v17 = v4;
        v4 = v25;
        v18 = v12;
        v12 = 0;
        v6 = v17;
        androidx.appcompat.widget.Toolbar.measureChildConstrained(v0, v1, v2, v3, v4, v5, v6);
        v0 = v7.mMenuView; // androidx.appcompat.widget.ActionMenuView
        // virtual: androidx.appcompat.widget.ActionMenuView.getMeasuredWidth -> int
        result = androidx.appcompat.widget.ActionMenuView.getMeasuredWidth(v0);
        v0 = result;
        v1 = v7.mMenuView; // androidx.appcompat.widget.ActionMenuView
        // direct: androidx.appcompat.widget.Toolbar.getHorizontalMargins -> int
        result = androidx.appcompat.widget.Toolbar.getHorizontalMargins(v7, v1);
        v1 = result;
        v16 = v0 + v1;
        v0 = v7.mMenuView; // androidx.appcompat.widget.ActionMenuView
        // virtual: androidx.appcompat.widget.ActionMenuView.getMeasuredHeight -> int
        result = androidx.appcompat.widget.ActionMenuView.getMeasuredHeight(v0);
        v0 = result;
        v1 = v7.mMenuView; // androidx.appcompat.widget.ActionMenuView
        // direct: androidx.appcompat.widget.Toolbar.getVerticalMargins -> int
        result = androidx.appcompat.widget.Toolbar.getVerticalMargins(v7, v1);
        v1 = result;
        v0 += v1;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v9, v0);
        v9 = result;
        v0 = v7.mMenuView; // androidx.appcompat.widget.ActionMenuView
        // virtual: androidx.appcompat.widget.ActionMenuView.getMeasuredState -> int
        result = androidx.appcompat.widget.ActionMenuView.getMeasuredState(v0);
        v0 = result;
        // static: android.view.View.combineMeasuredStates -> int
        result = android.view.View.combineMeasuredStates(v10, v0);
        v10 = result;
        v6 = v16;
        goto L_0200;
        v18 = v12;
        v12 = 0;
        v6 = v16;
        result = androidx.appcompat.widget.Toolbar.getCurrentContentInsetEnd(v23); // int
        v5 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v5, v6);
        v0 = result;
        v8 += v0;
        v0 = v5 - v6;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v12, v0);
        v0 = result;
        v0[v11] = v0;
        v0 = v7.mExpandedActionView; // android.view.View
        // direct: androidx.appcompat.widget.Toolbar.shouldLayout -> boolean
        result = androidx.appcompat.widget.Toolbar.shouldLayout(v7, v0);
        v0 = result;
        if (v0 == null) goto L_0298;
        v1 = v7.mExpandedActionView; // android.view.View
        v16 = 0;
        v0 = v23;
        v2 = v24;
        v3 = v8;
        v4 = v25;
        v17 = v5;
        v5 = v16;
        v16 = v6;
        v6 = v11;
        result = androidx.appcompat.widget.Toolbar.measureChildCollapseMargins(v0, v1, v2, v3, v4, v5, v6); // int
        v0 = result;
        v8 += v0;
        v0 = v7.mExpandedActionView; // android.view.View
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v0);
        v0 = result;
        v1 = v7.mExpandedActionView; // android.view.View
        // direct: androidx.appcompat.widget.Toolbar.getVerticalMargins -> int
        result = androidx.appcompat.widget.Toolbar.getVerticalMargins(v7, v1);
        v1 = result;
        v0 += v1;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v9, v0);
        v9 = result;
        v0 = v7.mExpandedActionView; // android.view.View
        // virtual: android.view.View.getMeasuredState -> int
        result = android.view.View.getMeasuredState(v0);
        v0 = result;
        // static: android.view.View.combineMeasuredStates -> int
        result = android.view.View.combineMeasuredStates(v10, v0);
        v10 = result;
        goto L_02a0;
        v17 = v5;
        v16 = v6;
        v0 = v7.mLogoView; // android.widget.ImageView
        // direct: androidx.appcompat.widget.Toolbar.shouldLayout -> boolean
        result = androidx.appcompat.widget.Toolbar.shouldLayout(v7, v0);
        v0 = result;
        if (v0 == null) goto L_0306;
        v1 = v7.mLogoView; // android.widget.ImageView
        v5 = 0;
        v0 = v23;
        v2 = v24;
        v3 = v8;
        v4 = v25;
        v6 = v11;
        result = androidx.appcompat.widget.Toolbar.measureChildCollapseMargins(v0, v1, v2, v3, v4, v5, v6); // int
        v0 = result;
        v8 += v0;
        v0 = v7.mLogoView; // android.widget.ImageView
        // virtual: android.widget.ImageView.getMeasuredHeight -> int
        result = android.widget.ImageView.getMeasuredHeight(v0);
        v0 = result;
        v1 = v7.mLogoView; // android.widget.ImageView
        // direct: androidx.appcompat.widget.Toolbar.getVerticalMargins -> int
        result = androidx.appcompat.widget.Toolbar.getVerticalMargins(v7, v1);
        v1 = result;
        v0 += v1;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v9, v0);
        v9 = result;
        v0 = v7.mLogoView; // android.widget.ImageView
        // virtual: android.widget.ImageView.getMeasuredState -> int
        result = android.widget.ImageView.getMeasuredState(v0);
        v0 = result;
        // static: android.view.View.combineMeasuredStates -> int
        result = android.view.View.combineMeasuredStates(v10, v0);
        v10 = result;
        result = androidx.appcompat.widget.Toolbar.getChildCount(v23); // int
        v6 = result;
        v0 = 0;
        v5 = v10;
        v10 = v9;
        v9 = v8;
        v8 = v0;
        if (v8 >= v6) goto L_03ce;
        // virtual: androidx.appcompat.widget.Toolbar.getChildAt -> android.view.View
        result = androidx.appcompat.widget.Toolbar.getChildAt(v7, v8);
        v4 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v4);
        v0 = result;
        v3 = v0;
        v3 = (androidx.appcompat.widget.Toolbar$LayoutParams) v0;
        v0 = v3.mViewType; // int
        if (v0 != null) goto L_03b4;
        // direct: androidx.appcompat.widget.Toolbar.shouldLayout -> boolean
        result = androidx.appcompat.widget.Toolbar.shouldLayout(v7, v4);
        v0 = result;
        if (v0 != null) goto L_034e;
        v12 = v5;
        v19 = v6;
        goto L_03c0;
        v19 = 0;
        v0 = v23;
        v1 = v4;
        v2 = v24;
        v20 = v3;
        v3 = v9;
        v21 = v4;
        v4 = v25;
        v12 = v5;
        v5 = v19;
        v19 = v6;
        v6 = v11;
        result = androidx.appcompat.widget.Toolbar.measureChildCollapseMargins(v0, v1, v2, v3, v4, v5, v6); // int
        v0 = result;
        v9 += v0;
        result = android.view.View.getMeasuredHeight(v21); // int
        v0 = result;
        v1 = v21;
        // direct: androidx.appcompat.widget.Toolbar.getVerticalMargins -> int
        result = androidx.appcompat.widget.Toolbar.getVerticalMargins(v7, v1);
        v2 = result;
        v0 += v2;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v10, v0);
        v0 = result;
        // virtual: android.view.View.getMeasuredState -> int
        result = android.view.View.getMeasuredState(v1);
        v2 = result;
        // static: android.view.View.combineMeasuredStates -> int
        result = android.view.View.combineMeasuredStates(v12, v2);
        v2 = result;
        v10 = v0;
        v5 = v2;
        goto L_03c2;
        v20 = v3;
        v1 = v4;
        v12 = v5;
        v19 = v6;
        v5 = v12;
        v8 = v8 + 1;
        v6 = v19;
        v12 = 0;
        goto L_0318;
        v12 = v5;
        v19 = v6;
        v8 = 0;
        v20 = 0;
        v0 = v7.mTitleMarginTop; // int
        v1 = v7.mTitleMarginBottom; // int
        v21 = v0 + v1;
        v0 = v7.mTitleMarginStart; // int
        v1 = v7.mTitleMarginEnd; // int
        v22 = v0 + v1;
        v0 = v7.mTitleTextView; // android.widget.TextView
        // direct: androidx.appcompat.widget.Toolbar.shouldLayout -> boolean
        result = androidx.appcompat.widget.Toolbar.shouldLayout(v7, v0);
        v0 = result;
        if (v0 == null) goto L_0472;
        v1 = v7.mTitleTextView; // android.widget.TextView
        v3 = v9 + v22;
        v0 = v23;
        v2 = v24;
        v4 = v25;
        v5 = v21;
        v6 = v11;
        result = androidx.appcompat.widget.Toolbar.measureChildCollapseMargins(v0, v1, v2, v3, v4, v5, v6); // int
        v0 = result;
        v1 = v7.mTitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredWidth -> int
        result = android.widget.TextView.getMeasuredWidth(v1);
        v1 = result;
        v2 = v7.mTitleTextView; // android.widget.TextView
        // direct: androidx.appcompat.widget.Toolbar.getHorizontalMargins -> int
        result = androidx.appcompat.widget.Toolbar.getHorizontalMargins(v7, v2);
        v2 = result;
        v8 = v1 + v2;
        v0 = v7.mTitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredHeight -> int
        result = android.widget.TextView.getMeasuredHeight(v0);
        v0 = result;
        v1 = v7.mTitleTextView; // android.widget.TextView
        // direct: androidx.appcompat.widget.Toolbar.getVerticalMargins -> int
        result = androidx.appcompat.widget.Toolbar.getVerticalMargins(v7, v1);
        v1 = result;
        v20 = v0 + v1;
        v0 = v7.mTitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredState -> int
        result = android.widget.TextView.getMeasuredState(v0);
        v0 = result;
        // static: android.view.View.combineMeasuredStates -> int
        result = android.view.View.combineMeasuredStates(v12, v0);
        v5 = result;
        v12 = v5;
        v0 = v7.mSubtitleTextView; // android.widget.TextView
        // direct: androidx.appcompat.widget.Toolbar.shouldLayout -> boolean
        result = androidx.appcompat.widget.Toolbar.shouldLayout(v7, v0);
        v0 = result;
        if (v0 == null) goto L_04e4;
        v1 = v7.mSubtitleTextView; // android.widget.TextView
        v3 = v9 + v22;
        v5 = v20 + v21;
        v0 = v23;
        v2 = v24;
        v4 = v25;
        v6 = v11;
        result = androidx.appcompat.widget.Toolbar.measureChildCollapseMargins(v0, v1, v2, v3, v4, v5, v6); // int
        v0 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v8, v0);
        v8 = result;
        v0 = v7.mSubtitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredHeight -> int
        result = android.widget.TextView.getMeasuredHeight(v0);
        v0 = result;
        v1 = v7.mSubtitleTextView; // android.widget.TextView
        // direct: androidx.appcompat.widget.Toolbar.getVerticalMargins -> int
        result = androidx.appcompat.widget.Toolbar.getVerticalMargins(v7, v1);
        v1 = result;
        v0 += v1;
        v20 = v20 + v0;
        v0 = v7.mSubtitleTextView; // android.widget.TextView
        // virtual: android.widget.TextView.getMeasuredState -> int
        result = android.widget.TextView.getMeasuredState(v0);
        v0 = result;
        // static: android.view.View.combineMeasuredStates -> int
        result = android.view.View.combineMeasuredStates(v12, v0);
        v12 = result;
        v0 = v20;
        goto L_04e8;
        v0 = v20;
        v9 += v8;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v10, v0);
        v1 = result;
        result = androidx.appcompat.widget.Toolbar.getPaddingLeft(v23); // int
        v2 = result;
        result = androidx.appcompat.widget.Toolbar.getPaddingRight(v23); // int
        v3 = result;
        v2 += v3;
        v9 += v2;
        result = androidx.appcompat.widget.Toolbar.getPaddingTop(v23); // int
        v2 = result;
        result = androidx.appcompat.widget.Toolbar.getPaddingBottom(v23); // int
        v3 = result;
        v2 += v3;
        v1 += v2;
        result = androidx.appcompat.widget.Toolbar.getSuggestedMinimumWidth(v23); // int
        v2 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v9, v2);
        v2 = result;
        v3 = -1.7014118346046923e+38f; // 0xff000000
        v3 &= v12;
        v4 = v24;
        // static: android.view.View.resolveSizeAndState -> int
        result = android.view.View.resolveSizeAndState(v2, v4, v3);
        v2 = result;
        result = androidx.appcompat.widget.Toolbar.getSuggestedMinimumHeight(v23); // int
        v3 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v1, v3);
        v3 = result;
        v5 = v12 << 16;
        v6 = v25;
        // static: android.view.View.resolveSizeAndState -> int
        result = android.view.View.resolveSizeAndState(v3, v6, v5);
        v3 = result;
        result = androidx.appcompat.widget.Toolbar.shouldCollapse(v23); // boolean
        v5 = result;
        if (v5 == null) goto L_0570;
        v5 = 0;
        goto L_0572;
        v5 = v3;
        androidx.appcompat.widget.Toolbar.setMeasuredDimension(v7, v2, v5);
        return;
    }

    protected int getSpanCount() {
        v3 = this;
        v4 = v9;
        v0 = (v4 instanceof androidx.appcompat.widget.Toolbar$SavedState) ? 1 : 0;
        if (v0 != null) goto L_0018;
        android.view.ViewGroup.onRestoreInstanceState(v3, v4);
        return;
        v0 = v4;
        v0 = (androidx.appcompat.widget.Toolbar$SavedState) v0;
        // virtual: androidx.appcompat.widget.Toolbar$SavedState.getSuperState -> android.os.Parcelable
        result = androidx.appcompat.widget.Toolbar$SavedState.getSuperState(v0);
        v1 = result;
        android.view.ViewGroup.onRestoreInstanceState(v3, v1);
        v1 = v3.mMenuView; // androidx.appcompat.widget.ActionMenuView
        if (v1 == null) goto L_003e;
        // virtual: androidx.appcompat.widget.ActionMenuView.peekMenu -> androidx.appcompat.view.menu.MenuBuilder
        result = androidx.appcompat.widget.ActionMenuView.peekMenu(v1);
        v1 = result;
        goto L_0040;
        v1 = 0;
        v2 = v0.expandedMenuItemId; // int
        if (v2 == null) goto L_006a;
        v2 = v3.mExpandedMenuPresenter; // androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter
        if (v2 == null) goto L_006a;
        if (v1 == null) goto L_006a;
        v2 = v0.expandedMenuItemId; // int
        // interface: android.view.Menu.findItem -> android.view.MenuItem
        result = android.view.Menu.findItem(v1, v2);
        v2 = result;
        if (v2 == null) goto L_006a;
        // interface: android.view.MenuItem.expandActionView -> boolean
        result = android.view.MenuItem.expandActionView(v2);
        v2 = v0.isOverflowOpen; // boolean
        if (v2 == null) goto L_0078;
        androidx.appcompat.widget.Toolbar.postShowOverflowMenu(v3);
        return;
    }

    public int getWidth() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001a;
        android.view.ViewGroup.onRtlPropertiesChanged(v2, v3);
        androidx.appcompat.widget.Toolbar.ensureContentInsets(v2);
        v0 = v2.mContentInsets; // androidx.appcompat.widget.RtlSpacingHelper
        v1 = 1;
        if (v3 != v1) goto L_002c;
        goto L_002e;
        v1 = 0;
        androidx.appcompat.widget.RtlSpacingHelper.setDirection(v0, v1);
        return;
    }

    protected int getWidthMode() {
        v2 = this;
        v0 = new androidx.appcompat.widget.Toolbar$SavedState();
        // super: android.view.ViewGroup.onSaveInstanceState -> android.os.Parcelable
        result = android.view.ViewGroup.onSaveInstanceState(v2);
        v1 = result;
        v0 = /* new androidx.appcompat.widget.Toolbar$SavedState(v1); */ androidx.appcompat.widget.Toolbar$SavedState.<init>(v0, v1);
        v1 = v2.mExpandedMenuPresenter; // androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter
        if (v1 == null) goto L_003a;
        v1 = v1.mCurrentExpandedItem; // androidx.appcompat.view.menu.MenuItemImpl
        if (v1 == null) goto L_003a;
        v1 = v2.mExpandedMenuPresenter; // androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter
        v1 = v1.mCurrentExpandedItem; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getItemId -> int
        result = androidx.appcompat.view.menu.MenuItemImpl.getItemId(v1);
        v1 = result;
        v0.expandedMenuItemId = v1; // int
        // virtual: androidx.appcompat.widget.Toolbar.isOverflowMenuShowing -> boolean
        result = androidx.appcompat.widget.Toolbar.isOverflowMenuShowing(v2);
        v1 = result;
        v0.isOverflowOpen = v1; // boolean
        return v0;
    }

    public void handleUpdate(int p0, int p1, int p2) {
        v4 = this;
        v5 = p0;
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v5);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_001a;
        v4.mEatingTouch = v1; // boolean
        v2 = v4.mEatingTouch; // boolean
        v3 = 1;
        if (v2 != null) goto L_0038;
        // super: android.view.ViewGroup.onTouchEvent -> boolean
        result = android.view.ViewGroup.onTouchEvent(v4, v5);
        v2 = result;
        if (v0 != null) goto L_0038;
        if (v2 != null) goto L_0038;
        v4.mEatingTouch = v3; // boolean
        if (v0 == v3) goto L_0042;
        v2 = 3;
        if (v0 != v2) goto L_0046;
        v4.mEatingTouch = v1; // boolean
        return v3;
    }

     boolean isAutoMeasureEnabled() {
        v6 = this;
        // virtual: androidx.appcompat.widget.Toolbar.getChildCount -> int
        result = androidx.appcompat.widget.Toolbar.getChildCount(v6);
        v0 = result;
        v1 = v0 + -1;
        if (v1 < 0) goto L_0050;
        // virtual: androidx.appcompat.widget.Toolbar.getChildAt -> android.view.View
        result = androidx.appcompat.widget.Toolbar.getChildAt(v6, v1);
        v2 = result;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v2);
        v3 = result;
        v3 = (androidx.appcompat.widget.Toolbar$LayoutParams) v0;
        v4 = v3.mViewType; // int
        v5 = 2;
        if (v4 == v5) goto L_004a;
        v4 = v6.mMenuView; // androidx.appcompat.widget.ActionMenuView
        if (v2 == v4) goto L_004a;
        androidx.appcompat.widget.Toolbar.removeViewAt(v6, v1);
        v4 = v6.mHiddenViews; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v4, v2);
        v1 = v1 + -1;
        goto L_0010;
        return;
    }

    public void offsetChildrenHorizontal(int p0) {
        v0 = this;
        v1 = p0;
        v0.mCollapsible = v1; // boolean
        androidx.appcompat.widget.Toolbar.requestLayout(v0);
        return;
    }

    public void offsetChildrenVertical(int p0) {
        v1 = this;
        v2 = p0;
        if (v2 >= 0) goto L_0010;
        v2 = -0.0f; // 0x80000000
        v0 = v1.mContentInsetEndWithActions; // int
        if (v2 == v0) goto L_002e;
        v1.mContentInsetEndWithActions = v2; // int
        // virtual: androidx.appcompat.widget.Toolbar.getNavigationIcon -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.Toolbar.getNavigationIcon(v1);
        v0 = result;
        if (v0 == null) goto L_002e;
        androidx.appcompat.widget.Toolbar.requestLayout(v1);
        return;
    }

    public void onDetachedFromWindow(androidx.recyclerview.widget.RecyclerView p0, androidx.recyclerview.widget.RecyclerView$Recycler p1) {
        v1 = this;
        v2 = p0;
        if (v2 >= 0) goto L_0010;
        v2 = -0.0f; // 0x80000000
        v0 = v1.mContentInsetStartWithNavigation; // int
        if (v2 == v0) goto L_002e;
        v1.mContentInsetStartWithNavigation = v2; // int
        // virtual: androidx.appcompat.widget.Toolbar.getNavigationIcon -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.Toolbar.getNavigationIcon(v1);
        v0 = result;
        if (v0 == null) goto L_002e;
        androidx.appcompat.widget.Toolbar.requestLayout(v1);
        return;
    }

    public android.view.View onFocusSearchFailed(android.view.View p0, int p1, androidx.recyclerview.widget.RecyclerView$Recycler p2, androidx.recyclerview.widget.RecyclerView$State p3) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        androidx.appcompat.widget.Toolbar.ensureContentInsets(v1);
        v0 = v1.mContentInsets; // androidx.appcompat.widget.RtlSpacingHelper
        androidx.appcompat.widget.RtlSpacingHelper.setAbsolute(v0, v2, v3);
        return;
    }

    public void onInitializeAccessibilityEvent(android.view.accessibility.AccessibilityEvent p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        androidx.appcompat.widget.Toolbar.ensureContentInsets(v1);
        v0 = v1.mContentInsets; // androidx.appcompat.widget.RtlSpacingHelper
        androidx.appcompat.widget.RtlSpacingHelper.setRelative(v0, v2, v3);
        return;
    }

    public void onItemsAdded(androidx.recyclerview.widget.RecyclerView p0, int p1, int p2) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.widget.Toolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.Toolbar.getContext(v1);
        v0 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v0, v2);
        v0 = result;
        androidx.appcompat.widget.Toolbar.setLogo(v1, v0);
        return;
    }

    public void onItemsChanged(androidx.recyclerview.widget.RecyclerView p0) {
        v2 = this;
        v3 = p0;
        if (v3 == null) goto L_0030;
        androidx.appcompat.widget.Toolbar.ensureLogoView(v2);
        v0 = v2.mLogoView; // android.widget.ImageView
        // direct: androidx.appcompat.widget.Toolbar.isChildOrHidden -> boolean
        result = androidx.appcompat.widget.Toolbar.isChildOrHidden(v2, v0);
        v0 = result;
        if (v0 != null) goto L_005c;
        v0 = v2.mLogoView; // android.widget.ImageView
        v1 = 1;
        androidx.appcompat.widget.Toolbar.addSystemView(v2, v0, v1);
        goto L_005c;
        v0 = v2.mLogoView; // android.widget.ImageView
        if (v0 == null) goto L_005c;
        // direct: androidx.appcompat.widget.Toolbar.isChildOrHidden -> boolean
        result = androidx.appcompat.widget.Toolbar.isChildOrHidden(v2, v0);
        v0 = result;
        if (v0 == null) goto L_005c;
        v0 = v2.mLogoView; // android.widget.ImageView
        androidx.appcompat.widget.Toolbar.removeView(v2, v0);
        v0 = v2.mHiddenViews; // java.util.ArrayList
        v1 = v2.mLogoView; // android.widget.ImageView
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v1);
        v0 = v2.mLogoView; // android.widget.ImageView
        if (v0 == null) goto L_006a;
        android.widget.ImageView.setImageDrawable(v0, v3);
        return;
    }

    public void onItemsMoved(androidx.recyclerview.widget.RecyclerView p0, int p1, int p2, int p3) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.widget.Toolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.Toolbar.getContext(v1);
        v0 = result;
        // virtual: android.content.Context.getText -> java.lang.CharSequence
        result = android.content.Context.getText(v0, v2);
        v0 = result;
        androidx.appcompat.widget.Toolbar.setLogoDescription(v1, v0);
        return;
    }

    public void onItemsRemoved(androidx.recyclerview.widget.RecyclerView p0, int p1, int p2) {
        v1 = this;
        v2 = p0;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v2);
        v0 = result;
        if (v0 != null) goto L_001a;
        androidx.appcompat.widget.Toolbar.ensureLogoView(v1);
        v0 = v1.mLogoView; // android.widget.ImageView
        if (v0 == null) goto L_0028;
        android.widget.ImageView.setContentDescription(v0, v2);
        return;
    }

    public void onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        if (v6 != null) goto L_001a;
        v0 = v5.mMenuView; // androidx.appcompat.widget.ActionMenuView
        if (v0 != null) goto L_001a;
        return;
        androidx.appcompat.widget.Toolbar.ensureMenuView(v5);
        v0 = v5.mMenuView; // androidx.appcompat.widget.ActionMenuView
        // virtual: androidx.appcompat.widget.ActionMenuView.peekMenu -> androidx.appcompat.view.menu.MenuBuilder
        result = androidx.appcompat.widget.ActionMenuView.peekMenu(v0);
        v0 = result;
        if (v0 != v6) goto L_0032;
        return;
        if (v0 == null) goto L_004a;
        v1 = v5.mOuterActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        androidx.appcompat.view.menu.MenuBuilder.removeMenuPresenter(v0, v1);
        v1 = v5.mExpandedMenuPresenter; // androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter
        androidx.appcompat.view.menu.MenuBuilder.removeMenuPresenter(v0, v1);
        v1 = v5.mExpandedMenuPresenter; // androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter
        if (v1 != null) goto L_0060;
        v1 = new androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter();
        v1 = /* new androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter(v5); */ androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter.<init>(v1, v5);
        v5.mExpandedMenuPresenter = v1; // androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter
        v1 = 1;
        androidx.appcompat.widget.ActionMenuPresenter.setExpandedActionViewsExclusive(v7, v1);
        if (v6 == null) goto L_0086;
        v1 = v5.mPopupContext; // android.content.Context
        androidx.appcompat.view.menu.MenuBuilder.addMenuPresenter(v6, v7, v1);
        v1 = v5.mExpandedMenuPresenter; // androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter
        v2 = v5.mPopupContext; // android.content.Context
        androidx.appcompat.view.menu.MenuBuilder.addMenuPresenter(v6, v1, v2);
        goto L_00b0;
        v2 = v5.mPopupContext; // android.content.Context
        v3 = 0;
        androidx.appcompat.widget.ActionMenuPresenter.initForMenu(v7, v2, v3);
        v2 = v5.mExpandedMenuPresenter; // androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter
        v4 = v5.mPopupContext; // android.content.Context
        androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter.initForMenu(v2, v4, v3);
        androidx.appcompat.widget.ActionMenuPresenter.updateMenuView(v7, v1);
        v2 = v5.mExpandedMenuPresenter; // androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter
        androidx.appcompat.widget.Toolbar$ExpandedActionViewMenuPresenter.updateMenuView(v2, v1);
        v1 = v5.mMenuView; // androidx.appcompat.widget.ActionMenuView
        v2 = v5.mPopupTheme; // int
        androidx.appcompat.widget.ActionMenuView.setPopupTheme(v1, v2);
        v1 = v5.mMenuView; // androidx.appcompat.widget.ActionMenuView
        androidx.appcompat.widget.ActionMenuView.setPresenter(v1, v7);
        v5.mOuterActionMenuPresenter = v7; // androidx.appcompat.widget.ActionMenuPresenter
        return;
    }

    public void onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, boolean p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1.mActionMenuPresenterCallback = v2; // androidx.appcompat.view.menu.MenuPresenter$Callback
        v1.mMenuBuilderCallback = v3; // androidx.appcompat.view.menu.MenuBuilder$Callback
        v0 = v1.mMenuView; // androidx.appcompat.widget.ActionMenuView
        if (v0 == null) goto L_0022;
        androidx.appcompat.widget.ActionMenuView.setMenuCallbacks(v0, v2, v3);
        return;
    }

    public void onLayoutCompleted(androidx.recyclerview.widget.RecyclerView$State p0) {
        v1 = this;
        v2 = p0;
        if (v2 == null) goto L_001e;
        // virtual: androidx.appcompat.widget.Toolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.Toolbar.getContext(v1);
        v0 = result;
        // virtual: android.content.Context.getText -> java.lang.CharSequence
        result = android.content.Context.getText(v0, v2);
        v0 = result;
        goto L_0020;
        v0 = 0;
        androidx.appcompat.widget.Toolbar.setNavigationContentDescription(v1, v0);
        return;
    }

    public void onRestoreInstanceState(android.os.Parcelable p0) {
        v1 = this;
        v2 = p0;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v2);
        v0 = result;
        if (v0 != null) goto L_001a;
        androidx.appcompat.widget.Toolbar.ensureNavButtonView(v1);
        v0 = v1.mNavButtonView; // android.widget.ImageButton
        if (v0 == null) goto L_0028;
        android.widget.ImageButton.setContentDescription(v0, v2);
        return;
    }

    public android.os.Parcelable onSaveInstanceState() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.appcompat.widget.Toolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.Toolbar.getContext(v1);
        v0 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v0, v2);
        v0 = result;
        androidx.appcompat.widget.Toolbar.setNavigationIcon(v1, v0);
        return;
    }

    public void onScrollStateChanged(int p0) {
        v2 = this;
        v3 = p0;
        if (v3 == null) goto L_0030;
        androidx.appcompat.widget.Toolbar.ensureNavButtonView(v2);
        v0 = v2.mNavButtonView; // android.widget.ImageButton
        // direct: androidx.appcompat.widget.Toolbar.isChildOrHidden -> boolean
        result = androidx.appcompat.widget.Toolbar.isChildOrHidden(v2, v0);
        v0 = result;
        if (v0 != null) goto L_005c;
        v0 = v2.mNavButtonView; // android.widget.ImageButton
        v1 = 1;
        androidx.appcompat.widget.Toolbar.addSystemView(v2, v0, v1);
        goto L_005c;
        v0 = v2.mNavButtonView; // android.widget.ImageButton
        if (v0 == null) goto L_005c;
        // direct: androidx.appcompat.widget.Toolbar.isChildOrHidden -> boolean
        result = androidx.appcompat.widget.Toolbar.isChildOrHidden(v2, v0);
        v0 = result;
        if (v0 == null) goto L_005c;
        v0 = v2.mNavButtonView; // android.widget.ImageButton
        androidx.appcompat.widget.Toolbar.removeView(v2, v0);
        v0 = v2.mHiddenViews; // java.util.ArrayList
        v1 = v2.mNavButtonView; // android.widget.ImageButton
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v1);
        v0 = v2.mNavButtonView; // android.widget.ImageButton
        if (v0 == null) goto L_006a;
        android.widget.ImageButton.setImageDrawable(v0, v3);
        return;
    }

    public boolean preferLastSpan(int p0) {
        v1 = this;
        v2 = p0;
        androidx.appcompat.widget.Toolbar.ensureNavButtonView(v1);
        v0 = v1.mNavButtonView; // android.widget.ImageButton
        android.widget.ImageButton.setOnClickListener(v0, v2);
        return;
    }

    public void prepareLayoutStateForDelta(int p0, androidx.recyclerview.widget.RecyclerView$State p1) {
        v0 = this;
        v1 = p0;
        v0.mOnMenuItemClickListener = v1; // androidx.appcompat.widget.Toolbar$OnMenuItemClickListener
        return;
    }

    public void prependViewToAllSpans(android.view.View p0) {
        v1 = this;
        v2 = p0;
        androidx.appcompat.widget.Toolbar.ensureMenu(v1);
        v0 = v1.mMenuView; // androidx.appcompat.widget.ActionMenuView
        androidx.appcompat.widget.ActionMenuView.setOverflowIcon(v0, v2);
        return;
    }

    public void recycle(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.LayoutState p1) {
        v2 = this;
        v3 = p0;
        v0 = v2.mPopupTheme; // int
        if (v0 == v3) goto L_003c;
        v2.mPopupTheme = v3; // int
        if (v3 != null) goto L_0026;
        // virtual: androidx.appcompat.widget.Toolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.Toolbar.getContext(v2);
        v0 = result;
        v2.mPopupContext = v0; // android.content.Context
        goto L_003c;
        v0 = new android.view.ContextThemeWrapper();
        // virtual: androidx.appcompat.widget.Toolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.Toolbar.getContext(v2);
        v1 = result;
        v0 = /* new android.view.ContextThemeWrapper(v1, v3); */ android.view.ContextThemeWrapper.<init>(v0, v1, v3);
        v2.mPopupContext = v0; // android.content.Context
        return;
    }

    public void recycleFromEnd(androidx.recyclerview.widget.RecyclerView$Recycler p0, int p1) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.widget.Toolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.Toolbar.getContext(v1);
        v0 = result;
        // virtual: android.content.Context.getText -> java.lang.CharSequence
        result = android.content.Context.getText(v0, v2);
        v0 = result;
        androidx.appcompat.widget.Toolbar.setSubtitle(v1, v0);
        return;
    }

    public void recycleFromStart(androidx.recyclerview.widget.RecyclerView$Recycler p0, int p1) {
        v3 = this;
        v4 = p0;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v4);
        v0 = result;
        if (v0 != null) goto L_0088;
        v0 = v3.mSubtitleTextView; // android.widget.TextView
        if (v0 != null) goto L_006a;
        // virtual: androidx.appcompat.widget.Toolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.Toolbar.getContext(v3);
        v0 = result;
        v1 = new androidx.appcompat.widget.AppCompatTextView();
        v1 = /* new androidx.appcompat.widget.AppCompatTextView(v0); */ androidx.appcompat.widget.AppCompatTextView.<init>(v1, v0);
        v3.mSubtitleTextView = v1; // android.widget.TextView
        android.widget.TextView.setSingleLine(v1);
        v1 = v3.mSubtitleTextView; // android.widget.TextView
        v2 = android.text.TextUtils$TruncateAt.END; // static android.text.TextUtils$TruncateAt
        android.widget.TextView.setEllipsize(v1, v2);
        v1 = v3.mSubtitleTextAppearance; // int
        if (v1 == null) goto L_0058;
        v2 = v3.mSubtitleTextView; // android.widget.TextView
        android.widget.TextView.setTextAppearance(v2, v0, v1);
        v1 = v3.mSubtitleTextColor; // int
        if (v1 == null) goto L_006a;
        v2 = v3.mSubtitleTextView; // android.widget.TextView
        android.widget.TextView.setTextColor(v2, v1);
        v0 = v3.mSubtitleTextView; // android.widget.TextView
        // direct: androidx.appcompat.widget.Toolbar.isChildOrHidden -> boolean
        result = androidx.appcompat.widget.Toolbar.isChildOrHidden(v3, v0);
        v0 = result;
        if (v0 != null) goto L_00b4;
        v0 = v3.mSubtitleTextView; // android.widget.TextView
        v1 = 1;
        androidx.appcompat.widget.Toolbar.addSystemView(v3, v0, v1);
        goto L_00b4;
        v0 = v3.mSubtitleTextView; // android.widget.TextView
        if (v0 == null) goto L_00b4;
        // direct: androidx.appcompat.widget.Toolbar.isChildOrHidden -> boolean
        result = androidx.appcompat.widget.Toolbar.isChildOrHidden(v3, v0);
        v0 = result;
        if (v0 == null) goto L_00b4;
        v0 = v3.mSubtitleTextView; // android.widget.TextView
        androidx.appcompat.widget.Toolbar.removeView(v3, v0);
        v0 = v3.mHiddenViews; // java.util.ArrayList
        v1 = v3.mSubtitleTextView; // android.widget.TextView
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v1);
        v0 = v3.mSubtitleTextView; // android.widget.TextView
        if (v0 == null) goto L_00c2;
        android.widget.TextView.setText(v0, v4);
        v3.mSubtitleText = v4; // java.lang.CharSequence
        return;
    }

    public void removeAndRecycleAllViews(androidx.recyclerview.widget.RecyclerView$Recycler p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v1.mSubtitleTextAppearance = v3; // int
        v0 = v1.mSubtitleTextView; // android.widget.TextView
        if (v0 == null) goto L_001e;
        android.widget.TextView.setTextAppearance(v0, v2, v3);
        return;
    }

    public void removeAndRecycleView(android.view.View p0, androidx.recyclerview.widget.RecyclerView$Recycler p1) {
        v1 = this;
        v2 = p0;
        v1.mSubtitleTextColor = v2; // int
        v0 = v1.mSubtitleTextView; // android.widget.TextView
        if (v0 == null) goto L_001a;
        android.widget.TextView.setTextColor(v0, v2);
        return;
    }

    public boolean removeCallbacks(java.lang.Runnable p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.widget.Toolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.Toolbar.getContext(v1);
        v0 = result;
        // virtual: android.content.Context.getText -> java.lang.CharSequence
        result = android.content.Context.getText(v0, v2);
        v0 = result;
        androidx.appcompat.widget.Toolbar.setTitle(v1, v0);
        return;
    }

    public void repositionToWrapContentIfNecessary() {
        v3 = this;
        v4 = v9;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v4);
        v0 = result;
        if (v0 != null) goto L_0088;
        v0 = v3.mTitleTextView; // android.widget.TextView
        if (v0 != null) goto L_006a;
        // virtual: androidx.appcompat.widget.Toolbar.getContext -> android.content.Context
        result = androidx.appcompat.widget.Toolbar.getContext(v3);
        v0 = result;
        v1 = new androidx.appcompat.widget.AppCompatTextView();
        v1 = /* new androidx.appcompat.widget.AppCompatTextView(v0); */ androidx.appcompat.widget.AppCompatTextView.<init>(v1, v0);
        v3.mTitleTextView = v1; // android.widget.TextView
        android.widget.TextView.setSingleLine(v1);
        v1 = v3.mTitleTextView; // android.widget.TextView
        v2 = android.text.TextUtils$TruncateAt.END; // static android.text.TextUtils$TruncateAt
        android.widget.TextView.setEllipsize(v1, v2);
        v1 = v3.mTitleTextAppearance; // int
        if (v1 == null) goto L_0058;
        v2 = v3.mTitleTextView; // android.widget.TextView
        android.widget.TextView.setTextAppearance(v2, v0, v1);
        v1 = v3.mTitleTextColor; // int
        if (v1 == null) goto L_006a;
        v2 = v3.mTitleTextView; // android.widget.TextView
        android.widget.TextView.setTextColor(v2, v1);
        v0 = v3.mTitleTextView; // android.widget.TextView
        // direct: androidx.appcompat.widget.Toolbar.isChildOrHidden -> boolean
        result = androidx.appcompat.widget.Toolbar.isChildOrHidden(v3, v0);
        v0 = result;
        if (v0 != null) goto L_00b4;
        v0 = v3.mTitleTextView; // android.widget.TextView
        v1 = 1;
        androidx.appcompat.widget.Toolbar.addSystemView(v3, v0, v1);
        goto L_00b4;
        v0 = v3.mTitleTextView; // android.widget.TextView
        if (v0 == null) goto L_00b4;
        // direct: androidx.appcompat.widget.Toolbar.isChildOrHidden -> boolean
        result = androidx.appcompat.widget.Toolbar.isChildOrHidden(v3, v0);
        v0 = result;
        if (v0 == null) goto L_00b4;
        v0 = v3.mTitleTextView; // android.widget.TextView
        androidx.appcompat.widget.Toolbar.removeView(v3, v0);
        v0 = v3.mHiddenViews; // java.util.ArrayList
        v1 = v3.mTitleTextView; // android.widget.TextView
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v0, v1);
        v0 = v3.mTitleTextView; // android.widget.TextView
        if (v0 == null) goto L_00c2;
        android.widget.TextView.setText(v0, v4);
        v3.mTitleText = v4; // java.lang.CharSequence
        return;
    }

    public void requestLayout() {
        v0 = this;
        v1 = v9;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v0.mTitleMarginStart = v1; // int
        v0.mTitleMarginTop = v2; // int
        v0.mTitleMarginEnd = v3; // int
        v0.mTitleMarginBottom = v4; // int
        androidx.appcompat.widget.Toolbar.requestLayout(v0);
        return;
    }

    public void requestSimpleAnimationsInNextLayout() {
        v0 = this;
        v1 = v6;
        v0.mTitleMarginBottom = v1; // int
        androidx.appcompat.widget.Toolbar.requestLayout(v0);
        return;
    }

    public void resolveShouldLayoutReverse() {
        v0 = this;
        v1 = v6;
        v0.mTitleMarginEnd = v1; // int
        androidx.appcompat.widget.Toolbar.requestLayout(v0);
        return;
    }

    public int scrollBy(int p0, androidx.recyclerview.widget.RecyclerView$Recycler p1, androidx.recyclerview.widget.RecyclerView$State p2) {
        v0 = this;
        v1 = p0;
        v0.mTitleMarginStart = v1; // int
        androidx.appcompat.widget.Toolbar.requestLayout(v0);
        return;
    }

    public int scrollHorizontallyBy(int p0, androidx.recyclerview.widget.RecyclerView$Recycler p1, androidx.recyclerview.widget.RecyclerView$State p2) {
        v0 = this;
        v1 = p0;
        v0.mTitleMarginTop = v1; // int
        androidx.appcompat.widget.Toolbar.requestLayout(v0);
        return;
    }

    public void scrollToPosition(int p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v1.mTitleTextAppearance = v3; // int
        v0 = v1.mTitleTextView; // android.widget.TextView
        if (v0 == null) goto L_001e;
        android.widget.TextView.setTextAppearance(v0, v2, v3);
        return;
    }

    public void scrollToPositionWithOffset(int p0, int p1) {
        v1 = this;
        v2 = p0;
        v1.mTitleTextColor = v2; // int
        v0 = v1.mTitleTextView; // android.widget.TextView
        if (v0 == null) goto L_001a;
        android.widget.TextView.setTextColor(v0, v2);
        return;
    }

    public void setMeasuredDimension(int p0, int p1) {
        v1 = this;
        v0 = v1.mMenuView; // androidx.appcompat.widget.ActionMenuView
        if (v0 == null) goto L_001c;
        // virtual: androidx.appcompat.widget.ActionMenuView.showOverflowMenu -> boolean
        result = androidx.appcompat.widget.ActionMenuView.showOverflowMenu(v0);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

}
