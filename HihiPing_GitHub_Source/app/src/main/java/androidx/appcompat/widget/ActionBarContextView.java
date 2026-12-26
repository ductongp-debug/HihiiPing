package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/ActionBarContextView;
public class ActionBarContextView extends androidx.appcompat.widget.AbsActionBarView {

    // --- Static Fields ---
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private android.view.View mClose;
    private int mCloseItemLayout;
    private android.view.View mCustomView;
    private java.lang.CharSequence mSubtitle;
    private int mSubtitleStyleRes;
    private android.widget.TextView mSubtitleView;
    private java.lang.CharSequence mTitle;
    private android.widget.LinearLayout mTitleLayout;
    private boolean mTitleOptional;
    private int mTitleStyleRes;
    private android.widget.TextView mTitleView;

    static {
        v0 = "ActionBarContextView";
        androidx.appcompat.widget.ActionBarContextView.TAG = v0; // static java.lang.String
        return;
    }

    public void ActionBarContextView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.ActionBarContextView(v2, v0); */ androidx.appcompat.widget.ActionBarContextView.<init>(v1, v2, v0);
        return;
    }

    public void ActionBarContextView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = androidx.appcompat.R$attr.actionModeStyle; // static int
        v1 = /* new androidx.appcompat.widget.ActionBarContextView(v2, v3, v0); */ androidx.appcompat.widget.ActionBarContextView.<init>(v1, v2, v3, v0);
        return;
    }

    public void ActionBarContextView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v3 = /* new androidx.appcompat.widget.AbsActionBarView(v4, v5, v6); */ androidx.appcompat.widget.AbsActionBarView.<init>(v3, v4, v5, v6);
        v0 = androidx.appcompat.R$styleable.ActionMode; // static int[]
        v1 = 0;
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v4, v5, v0, v6, v1);
        v0 = result;
        v2 = androidx.appcompat.R$styleable.ActionMode_background; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v0, v2);
        v2 = result;
        androidx.core.view.ViewCompat.setBackground(v3, v2);
        v2 = androidx.appcompat.R$styleable.ActionMode_titleTextStyle; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v0, v2, v1);
        v2 = result;
        v3.mTitleStyleRes = v2; // int
        v2 = androidx.appcompat.R$styleable.ActionMode_subtitleTextStyle; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v0, v2, v1);
        v2 = result;
        v3.mSubtitleStyleRes = v2; // int
        v2 = androidx.appcompat.R$styleable.ActionMode_height; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getLayoutDimension -> int
        result = androidx.appcompat.widget.TintTypedArray.getLayoutDimension(v0, v2, v1);
        v1 = result;
        v3.mContentHeight = v1; // int
        v1 = androidx.appcompat.R$styleable.ActionMode_closeItemLayout; // static int
        v2 = androidx.appcompat.R$layout.abc_action_mode_close_item_material; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v0, v1, v2);
        v1 = result;
        v3.mCloseItemLayout = v1; // int
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        return;
    }

    private void initTitle() {
        v6 = this;
        v0 = v6.mTitleLayout; // android.widget.LinearLayout
        if (v0 != null) goto L_00aa;
        // virtual: androidx.appcompat.widget.ActionBarContextView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActionBarContextView.getContext(v6);
        v0 = result;
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v0);
        v0 = result;
        v1 = androidx.appcompat.R$layout.abc_action_bar_title_item; // static int
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v0, v1, v6);
        // virtual: androidx.appcompat.widget.ActionBarContextView.getChildCount -> int
        result = androidx.appcompat.widget.ActionBarContextView.getChildCount(v6);
        v1 = result;
        v1 = v1 + -1;
        // virtual: androidx.appcompat.widget.ActionBarContextView.getChildAt -> android.view.View
        result = androidx.appcompat.widget.ActionBarContextView.getChildAt(v6, v1);
        v1 = result;
        v1 = (android.widget.LinearLayout) v0;
        v6.mTitleLayout = v1; // android.widget.LinearLayout
        v2 = androidx.appcompat.R$id.action_bar_title; // static int
        // virtual: android.widget.LinearLayout.findViewById -> android.view.View
        result = android.widget.LinearLayout.findViewById(v1, v2);
        v1 = result;
        v1 = (android.widget.TextView) v0;
        v6.mTitleView = v1; // android.widget.TextView
        v1 = v6.mTitleLayout; // android.widget.LinearLayout
        v2 = androidx.appcompat.R$id.action_bar_subtitle; // static int
        // virtual: android.widget.LinearLayout.findViewById -> android.view.View
        result = android.widget.LinearLayout.findViewById(v1, v2);
        v1 = result;
        v1 = (android.widget.TextView) v0;
        v6.mSubtitleView = v1; // android.widget.TextView
        v1 = v6.mTitleStyleRes; // int
        if (v1 == null) goto L_008c;
        v1 = v6.mTitleView; // android.widget.TextView
        // virtual: androidx.appcompat.widget.ActionBarContextView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActionBarContextView.getContext(v6);
        v2 = result;
        v3 = v6.mTitleStyleRes; // int
        android.widget.TextView.setTextAppearance(v1, v2, v3);
        v1 = v6.mSubtitleStyleRes; // int
        if (v1 == null) goto L_00aa;
        v1 = v6.mSubtitleView; // android.widget.TextView
        // virtual: androidx.appcompat.widget.ActionBarContextView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActionBarContextView.getContext(v6);
        v2 = result;
        v3 = v6.mSubtitleStyleRes; // int
        android.widget.TextView.setTextAppearance(v1, v2, v3);
        v0 = v6.mTitleView; // android.widget.TextView
        v1 = v6.mTitle; // java.lang.CharSequence
        android.widget.TextView.setText(v0, v1);
        v0 = v6.mSubtitleView; // android.widget.TextView
        v1 = v6.mSubtitle; // java.lang.CharSequence
        android.widget.TextView.setText(v0, v1);
        v0 = v6.mTitle; // java.lang.CharSequence
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v0 = result;
        v0 = v0 ^ 1;
        v1 = v6.mSubtitle; // java.lang.CharSequence
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v1);
        v1 = result;
        v1 = v1 ^ 1;
        v2 = v6.mSubtitleView; // android.widget.TextView
        v3 = 0;
        v4 = 8;
        if (v1 == null) goto L_00f8;
        v5 = 0;
        goto L_00fc;
        v5 = 8;
        android.widget.TextView.setVisibility(v2, v5);
        v2 = v6.mTitleLayout; // android.widget.LinearLayout
        if (v0 != null) goto L_0114;
        if (v1 == null) goto L_0110;
        goto L_0114;
        v3 = 8;
        android.widget.LinearLayout.setVisibility(v2, v3);
        v2 = v6.mTitleLayout; // android.widget.LinearLayout
        // virtual: android.widget.LinearLayout.getParent -> android.view.ViewParent
        result = android.widget.LinearLayout.getParent(v2);
        v2 = result;
        if (v2 != null) goto L_0134;
        v2 = v6.mTitleLayout; // android.widget.LinearLayout
        androidx.appcompat.widget.ActionBarContextView.addView(v6, v2);
        return;
    }

    public int[] getAutoSizeTextAvailableSizes() {
        v0 = this;
        v1 = v6;
        androidx.appcompat.widget.AbsActionBarView.animateToVisibility(v0, v1);
        return;
    }

    public int getAutoSizeTextType() {
        v1 = this;
        // super: androidx.appcompat.widget.AbsActionBarView.canShowOverflowMenu -> boolean
        result = androidx.appcompat.widget.AbsActionBarView.canShowOverflowMenu(v1);
        v0 = result;
        return v0;
    }

    public void setAutoSizeTextTypeUniformWithConfiguration(int p0, int p1, int p2, int p3) {
        v1 = this;
        v0 = v1.mClose; // android.view.View
        if (v0 != null) goto L_0014;
        androidx.appcompat.widget.ActionBarContextView.killMode(v1);
        return;
        return;
    }

    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] p0, int p1) {
        v0 = this;
        androidx.appcompat.widget.AbsActionBarView.dismissPopupMenus(v0);
        return;
    }

    protected void setAutoSizeTextTypeWithDefaults(int p0) {
        v3 = this;
        v0 = new android.view.ViewGroup$MarginLayoutParams();
        v1 = -1;
        v2 = -2;
        v0 = /* new android.view.ViewGroup$MarginLayoutParams(v1, v2); */ android.view.ViewGroup$MarginLayoutParams.<init>(v0, v1, v2);
        return v0;
    }

    static {
        v2 = v7;
        v3 = v8;
        v0 = new android.view.ViewGroup$MarginLayoutParams();
        // virtual: androidx.appcompat.widget.ActionBarContextView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActionBarContextView.getContext(v2);
        v1 = result;
        v0 = /* new android.view.ViewGroup$MarginLayoutParams(v1, v3); */ android.view.ViewGroup$MarginLayoutParams.<init>(v0, v1, v3);
        return v0;
    }

    public void ActionBarContextView() {
        v1 = this;
        // super: androidx.appcompat.widget.AbsActionBarView.getAnimatedVisibility -> int
        result = androidx.appcompat.widget.AbsActionBarView.getAnimatedVisibility(v1);
        v0 = result;
        return v0;
    }

    public android.graphics.PorterDuff$Mode getButtonTintMode(android.widget.CompoundButton p0) {
        v1 = this;
        // super: androidx.appcompat.widget.AbsActionBarView.getContentHeight -> int
        result = androidx.appcompat.widget.AbsActionBarView.getContentHeight(v1);
        v0 = result;
        return v0;
    }

    public void ActionBarContextView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v0 = v1.mSubtitle; // java.lang.CharSequence
        return v0;
    }

    public void hide() {
        v1 = this;
        v0 = v1.mTitle; // java.lang.CharSequence
        return v0;
    }

    public void onAttachedToWindow() {
        v1 = this;
        v0 = v1.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        if (v0 == null) goto L_001a;
        v0 = v1.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.hideOverflowMenu -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.hideOverflowMenu(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void onDetachedFromWindow() {
        v5 = this;
        v6 = v11;
        v0 = v5.mClose; // android.view.View
        if (v0 != null) goto L_003a;
        // virtual: androidx.appcompat.widget.ActionBarContextView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActionBarContextView.getContext(v5);
        v0 = result;
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v0);
        v0 = result;
        v1 = v5.mCloseItemLayout; // int
        v2 = 0;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v0, v1, v5, v2);
        v1 = result;
        v5.mClose = v1; // android.view.View
        androidx.appcompat.widget.ActionBarContextView.addView(v5, v1);
        goto L_0052;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v0 = result;
        if (v0 != null) goto L_0052;
        v0 = v5.mClose; // android.view.View
        androidx.appcompat.widget.ActionBarContextView.addView(v5, v0);
        goto L_0054;
        v0 = v5.mClose; // android.view.View
        v1 = androidx.appcompat.R$id.action_mode_close_button; // static int
        // virtual: android.view.View.findViewById -> android.view.View
        result = android.view.View.findViewById(v0, v1);
        v0 = result;
        v1 = new androidx.appcompat.widget.ActionBarContextView$1();
        v1 = /* new androidx.appcompat.widget.ActionBarContextView$1(v5, v6); */ androidx.appcompat.widget.ActionBarContextView$1.<init>(v1, v5, v6);
        android.view.View.setOnClickListener(v0, v1);
        // virtual: androidx.appcompat.view.ActionMode.getMenu -> android.view.Menu
        result = androidx.appcompat.view.ActionMode.getMenu(v6);
        v1 = result;
        v1 = (androidx.appcompat.view.menu.MenuBuilder) v0;
        v2 = v5.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        if (v2 == null) goto L_0092;
        v2 = v5.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.dismissPopupMenus -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.dismissPopupMenus(v2);
        v2 = new androidx.appcompat.widget.ActionMenuPresenter();
        // virtual: androidx.appcompat.widget.ActionBarContextView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActionBarContextView.getContext(v5);
        v3 = result;
        v2 = /* new androidx.appcompat.widget.ActionMenuPresenter(v3); */ androidx.appcompat.widget.ActionMenuPresenter.<init>(v2, v3);
        v5.mActionMenuPresenter = v2; // androidx.appcompat.widget.ActionMenuPresenter
        v2 = v5.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        v3 = 1;
        androidx.appcompat.widget.ActionMenuPresenter.setReserveOverflow(v2, v3);
        v2 = new android.view.ViewGroup$LayoutParams();
        v3 = -2;
        v4 = -1;
        v2 = /* new android.view.ViewGroup$LayoutParams(v3, v4); */ android.view.ViewGroup$LayoutParams.<init>(v2, v3, v4);
        v3 = v5.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        v4 = v5.mPopupContext; // android.content.Context
        androidx.appcompat.view.menu.MenuBuilder.addMenuPresenter(v1, v3, v4);
        v3 = v5.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.getMenuView -> androidx.appcompat.view.menu.MenuView
        result = androidx.appcompat.widget.ActionMenuPresenter.getMenuView(v3, v5);
        v3 = result;
        v3 = (androidx.appcompat.widget.ActionMenuView) v0;
        v5.mMenuView = v3; // androidx.appcompat.widget.ActionMenuView
        v3 = v5.mMenuView; // androidx.appcompat.widget.ActionMenuView
        v4 = 0;
        androidx.core.view.ViewCompat.setBackground(v3, v4);
        v3 = v5.mMenuView; // androidx.appcompat.widget.ActionMenuView
        androidx.appcompat.widget.ActionBarContextView.addView(v5, v3, v2);
        return;
    }

    public void removeCallbacks() {
        v1 = this;
        // super: androidx.appcompat.widget.AbsActionBarView.isOverflowMenuShowPending -> boolean
        result = androidx.appcompat.widget.AbsActionBarView.isOverflowMenuShowPending(v1);
        v0 = result;
        return v0;
    }

    public boolean removeCallbacks(java.lang.Runnable p0) {
        v1 = this;
        v0 = v1.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        if (v0 == null) goto L_001a;
        v0 = v1.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.isOverflowMenuShowing -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.isOverflowMenuShowing(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public void setVisibility(int p0) {
        v1 = this;
        // super: androidx.appcompat.widget.AbsActionBarView.isOverflowReserved -> boolean
        result = androidx.appcompat.widget.AbsActionBarView.isOverflowReserved(v1);
        v0 = result;
        return v0;
    }

    public void ActionBarContextView(android.content.Context p0) {
        v1 = this;
        v0 = v1.mTitleOptional; // boolean
        return v0;
    }

    public boolean draw(android.graphics.Canvas p0) {
        v1 = this;
        androidx.appcompat.widget.ActionBarContextView.removeAllViews(v1);
        v0 = 0;
        v1.mCustomView = v0; // android.view.View
        v1.mMenuView = v0; // androidx.appcompat.widget.ActionMenuView
        return;
    }

    public boolean onAbsorb(int p0) {
        v1 = this;
        androidx.appcompat.widget.AbsActionBarView.onDetachedFromWindow(v1);
        v0 = v1.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        if (v0 == null) goto L_0026;
        v0 = v1.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.hideOverflowMenu -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.hideOverflowMenu(v0);
        v0 = v1.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.hideSubMenus -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.hideSubMenus(v0);
        return;
    }

    public void onPull(android.widget.EdgeEffect p0, float p1, float p2) {
        v0 = this;
        v1 = p0;
        // super: androidx.appcompat.widget.AbsActionBarView.onHoverEvent -> boolean
        result = androidx.appcompat.widget.AbsActionBarView.onHoverEvent(v0, v1);
        v1 = result;
        return v1;
    }

    public boolean onPull(float p0) {
        v2 = this;
        v3 = p0;
        // virtual: android.view.accessibility.AccessibilityEvent.getEventType -> int
        result = android.view.accessibility.AccessibilityEvent.getEventType(v3);
        v0 = result;
        v1 = 32;
        if (v0 != v1) goto L_0056;
        android.view.accessibility.AccessibilityEvent.setSource(v3, v2);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v2);
        v0 = result;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v0);
        v0 = result;
        android.view.accessibility.AccessibilityEvent.setClassName(v3, v0);
        // virtual: androidx.appcompat.widget.ActionBarContextView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActionBarContextView.getContext(v2);
        v0 = result;
        // virtual: android.content.Context.getPackageName -> java.lang.String
        result = android.content.Context.getPackageName(v0);
        v0 = result;
        android.view.accessibility.AccessibilityEvent.setPackageName(v3, v0);
        v0 = v2.mTitle; // java.lang.CharSequence
        android.view.accessibility.AccessibilityEvent.setContentDescription(v3, v0);
        goto L_005c;
        androidx.appcompat.widget.AbsActionBarView.onInitializeAccessibilityEvent(v2, v3);
        return;
    }

    protected boolean onPull(float p0, float p1) {
        v15 = this;
        v16 = p0;
        v17 = p1;
        v18 = v27;
        v19 = v28;
        v20 = v29;
        v6 = v15;
        // static: androidx.appcompat.widget.ViewUtils.isLayoutRtl -> boolean
        result = androidx.appcompat.widget.ViewUtils.isLayoutRtl(v15);
        v7 = result;
        if (v7 == null) goto L_0036;
        v0 = v19 - v17;
        // virtual: androidx.appcompat.widget.ActionBarContextView.getPaddingRight -> int
        result = androidx.appcompat.widget.ActionBarContextView.getPaddingRight(v15);
        v1 = result;
        v0 -= v1;
        goto L_003e;
        // virtual: androidx.appcompat.widget.ActionBarContextView.getPaddingLeft -> int
        result = androidx.appcompat.widget.ActionBarContextView.getPaddingLeft(v15);
        v0 = result;
        // virtual: androidx.appcompat.widget.ActionBarContextView.getPaddingTop -> int
        result = androidx.appcompat.widget.ActionBarContextView.getPaddingTop(v15);
        v8 = result;
        v1 = v20 - v18;
        // virtual: androidx.appcompat.widget.ActionBarContextView.getPaddingTop -> int
        result = androidx.appcompat.widget.ActionBarContextView.getPaddingTop(v15);
        v2 = result;
        v1 -= v2;
        // virtual: androidx.appcompat.widget.ActionBarContextView.getPaddingBottom -> int
        result = androidx.appcompat.widget.ActionBarContextView.getPaddingBottom(v15);
        v2 = result;
        v9 = v1 - v2;
        v1 = v6.mClose; // android.view.View
        v10 = 8;
        if (v1 == null) goto L_00d6;
        // virtual: android.view.View.getVisibility -> int
        result = android.view.View.getVisibility(v1);
        v1 = result;
        if (v1 == v10) goto L_00d6;
        v1 = v6.mClose; // android.view.View
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v1);
        v1 = result;
        v11 = v1;
        v11 = (android.view.ViewGroup$MarginLayoutParams) v0;
        if (v7 == null) goto L_0094;
        v1 = v11.rightMargin; // int
        goto L_0098;
        v1 = v11.leftMargin; // int
        v12 = v1;
        if (v7 == null) goto L_00a4;
        v1 = v11.leftMargin; // int
        goto L_00a8;
        v1 = v11.rightMargin; // int
        v13 = v1;
        // static: androidx.appcompat.widget.ActionBarContextView.next -> int
        result = androidx.appcompat.widget.ActionBarContextView.next(v0, v12, v7);
        v14 = result;
        v1 = v6.mClose; // android.view.View
        v0 = v15;
        v2 = v14;
        v3 = v8;
        v4 = v9;
        v5 = v7;
        result = androidx.appcompat.widget.ActionBarContextView.positionChild(v0, v1, v2, v3, v4, v5); // int
        v0 = result;
        v14 += v0;
        // static: androidx.appcompat.widget.ActionBarContextView.next -> int
        result = androidx.appcompat.widget.ActionBarContextView.next(v14, v13, v7);
        v0 = result;
        v11 = v0;
        goto L_00d8;
        v11 = v0;
        v0 = v6.mTitleLayout; // android.widget.LinearLayout
        if (v0 == null) goto L_010c;
        v1 = v6.mCustomView; // android.view.View
        if (v1 != null) goto L_010c;
        // virtual: android.widget.LinearLayout.getVisibility -> int
        result = android.widget.LinearLayout.getVisibility(v0);
        v0 = result;
        if (v0 == v10) goto L_010c;
        v1 = v6.mTitleLayout; // android.widget.LinearLayout
        v0 = v15;
        v2 = v11;
        v3 = v8;
        v4 = v9;
        v5 = v7;
        result = androidx.appcompat.widget.ActionBarContextView.positionChild(v0, v1, v2, v3, v4, v5); // int
        v0 = result;
        v11 += v0;
        v1 = v6.mCustomView; // android.view.View
        if (v1 == null) goto L_0128;
        v0 = v15;
        v2 = v11;
        v3 = v8;
        v4 = v9;
        v5 = v7;
        result = androidx.appcompat.widget.ActionBarContextView.positionChild(v0, v1, v2, v3, v4, v5); // int
        v0 = result;
        v11 += v0;
        if (v7 == null) goto L_0136;
        // virtual: androidx.appcompat.widget.ActionBarContextView.getPaddingLeft -> int
        result = androidx.appcompat.widget.ActionBarContextView.getPaddingLeft(v15);
        v0 = result;
        goto L_0144;
        v0 = v19 - v17;
        // virtual: androidx.appcompat.widget.ActionBarContextView.getPaddingRight -> int
        result = androidx.appcompat.widget.ActionBarContextView.getPaddingRight(v15);
        v1 = result;
        v0 -= v1;
        v10 = v0;
        v0 = v6.mMenuView; // androidx.appcompat.widget.ActionMenuView
        if (v0 == null) goto L_0168;
        v1 = v6.mMenuView; // androidx.appcompat.widget.ActionMenuView
        v5 = v7 ^ 1;
        v0 = v15;
        v2 = v10;
        v3 = v8;
        v4 = v9;
        result = androidx.appcompat.widget.ActionBarContextView.positionChild(v0, v1, v2, v3, v4, v5); // int
        v0 = result;
        v10 += v0;
        return;
    }

    protected boolean onRelease() {
        v17 = this;
        v18 = v24;
        v19 = v25;
        v0 = v17;
        result = android.view.View$MeasureSpec.getMode(v18); // int
        v1 = result;
        v2 = " can only be used ";
        v3 = 2.0f; // 0x40000000
        if (v1 != v3) goto L_0256;
        result = android.view.View$MeasureSpec.getMode(v19); // int
        v4 = result;
        if (v4 == null) goto L_020c;
        result = android.view.View$MeasureSpec.getSize(v18); // int
        v2 = result;
        v5 = v0.mContentHeight; // int
        if (v5 <= 0) goto L_0048;
        v5 = v0.mContentHeight; // int
        goto L_0050;
        result = android.view.View$MeasureSpec.getSize(v19); // int
        v5 = result;
        result = androidx.appcompat.widget.ActionBarContextView.getPaddingTop(v17); // int
        v6 = result;
        result = androidx.appcompat.widget.ActionBarContextView.getPaddingBottom(v17); // int
        v7 = result;
        v6 += v7;
        result = androidx.appcompat.widget.ActionBarContextView.getPaddingLeft(v17); // int
        v7 = result;
        v7 = v2 - v7;
        result = androidx.appcompat.widget.ActionBarContextView.getPaddingRight(v17); // int
        v8 = result;
        v7 -= v8;
        v8 = v5 - v6;
        v9 = -0.0f; // 0x80000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v8, v9);
        v10 = result;
        v11 = v0.mClose; // android.view.View
        v12 = 0;
        if (v11 == null) goto L_00b8;
        // virtual: androidx.appcompat.widget.ActionBarContextView.measureChildView -> int
        result = androidx.appcompat.widget.ActionBarContextView.measureChildView(v0, v11, v7, v10, v12);
        v7 = result;
        v11 = v0.mClose; // android.view.View
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v11);
        v11 = result;
        v11 = (android.view.ViewGroup$MarginLayoutParams) v0;
        v13 = v11.leftMargin; // int
        v14 = v11.rightMargin; // int
        v13 += v14;
        v7 -= v13;
        v11 = v0.mMenuView; // androidx.appcompat.widget.ActionMenuView
        if (v11 == null) goto L_00dc;
        v11 = v0.mMenuView; // androidx.appcompat.widget.ActionMenuView
        // virtual: androidx.appcompat.widget.ActionMenuView.getParent -> android.view.ViewParent
        result = androidx.appcompat.widget.ActionMenuView.getParent(v11);
        v11 = result;
        if (v11 != v0) goto L_00dc;
        v11 = v0.mMenuView; // androidx.appcompat.widget.ActionMenuView
        // virtual: androidx.appcompat.widget.ActionBarContextView.measureChildView -> int
        result = androidx.appcompat.widget.ActionBarContextView.measureChildView(v0, v11, v7, v10, v12);
        v7 = result;
        v11 = v0.mTitleLayout; // android.widget.LinearLayout
        if (v11 == null) goto L_0140;
        v13 = v0.mCustomView; // android.view.View
        if (v13 != null) goto L_0140;
        v13 = v0.mTitleOptional; // boolean
        if (v13 == null) goto L_0138;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v12, v12);
        v11 = result;
        v13 = v0.mTitleLayout; // android.widget.LinearLayout
        android.widget.LinearLayout.measure(v13, v11, v10);
        v13 = v0.mTitleLayout; // android.widget.LinearLayout
        // virtual: android.widget.LinearLayout.getMeasuredWidth -> int
        result = android.widget.LinearLayout.getMeasuredWidth(v13);
        v13 = result;
        if (v13 > v7) goto L_011a;
        v14 = 1;
        goto L_011c;
        v14 = 0;
        if (v14 == null) goto L_0122;
        v7 -= v13;
        v15 = v0.mTitleLayout; // android.widget.LinearLayout
        if (v14 == null) goto L_012c;
        goto L_0130;
        v12 = 8;
        android.widget.LinearLayout.setVisibility(v15, v12);
        goto L_0140;
        // virtual: androidx.appcompat.widget.ActionBarContextView.measureChildView -> int
        result = androidx.appcompat.widget.ActionBarContextView.measureChildView(v0, v11, v7, v10, v12);
        v7 = result;
        v11 = v0.mCustomView; // android.view.View
        if (v11 == null) goto L_01c2;
        // virtual: android.view.View.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.view.View.getLayoutParams(v11);
        v11 = result;
        v12 = v11.width; // int
        v13 = -2;
        if (v12 == v13) goto L_0160;
        v12 = 2.0f; // 0x40000000
        goto L_0164;
        v12 = -0.0f; // 0x80000000
        v14 = v11.width; // int
        if (v14 < 0) goto L_017a;
        v14 = v11.width; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v14, v7);
        v14 = result;
        goto L_017c;
        v14 = v7;
        v15 = v11.height; // int
        if (v15 == v13) goto L_0186;
        goto L_018a;
        v3 = -0.0f; // 0x80000000
        v9 = v11.height; // int
        if (v9 < 0) goto L_01a0;
        v9 = v11.height; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v9, v8);
        v9 = result;
        goto L_01a2;
        v9 = v8;
        v13 = v0.mCustomView; // android.view.View
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v14, v12);
        v15 = result;
        v16 = v1;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v9, v3);
        v1 = result;
        android.view.View.measure(v13, v15, v1);
        goto L_01c6;
        v16 = v1;
        v1 = v0.mContentHeight; // int
        if (v1 > 0) goto L_0204;
        v1 = 0;
        result = androidx.appcompat.widget.ActionBarContextView.getChildCount(v17); // int
        v3 = result;
        v9 = 0;
        if (v9 >= v3) goto L_01fc;
        // virtual: androidx.appcompat.widget.ActionBarContextView.getChildAt -> android.view.View
        result = androidx.appcompat.widget.ActionBarContextView.getChildAt(v0, v9);
        v11 = result;
        // virtual: android.view.View.getMeasuredHeight -> int
        result = android.view.View.getMeasuredHeight(v11);
        v12 = result;
        v12 += v6;
        if (v12 <= v1) goto L_01f6;
        v1 = v12;
        v9 = v9 + 1;
        goto L_01da;
        androidx.appcompat.widget.ActionBarContextView.setMeasuredDimension(v0, v2, v1);
        goto L_020a;
        androidx.appcompat.widget.ActionBarContextView.setMeasuredDimension(v0, v2, v5);
        return;
        v16 = v1;
        v1 = new java.lang.IllegalStateException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        result = java.lang.Object.getClass(v17); // java.lang.Class
        v5 = result;
        // virtual: java.lang.Class.getSimpleName -> java.lang.String
        result = java.lang.Class.getSimpleName(v5);
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        v2 = "with android:layout_height=\"wrap_content\"";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v2 = result;
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
        v16 = v1;
        v1 = new java.lang.IllegalStateException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        result = java.lang.Object.getClass(v17); // java.lang.Class
        v4 = result;
        // virtual: java.lang.Class.getSimpleName -> java.lang.String
        result = java.lang.Class.getSimpleName(v4);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        v2 = "with android:layout_width=\"match_parent\" (or fill_parent)";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v2 = result;
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
    }

    public void setSize(int p0, int p1) {
        v0 = this;
        v1 = p0;
        // super: androidx.appcompat.widget.AbsActionBarView.onTouchEvent -> boolean
        result = androidx.appcompat.widget.AbsActionBarView.onTouchEvent(v0, v1);
        v1 = result;
        return v1;
    }

    public android.content.res.ColorStateList getImageTintList(android.widget.ImageView p0) {
        v0 = this;
        androidx.appcompat.widget.AbsActionBarView.postShowOverflowMenu(v0);
        return;
    }

    public android.view.View$OnTouchListener createDragToOpenListener(java.lang.Object p0, android.view.View p1) {
        v0 = this;
        v1 = p0;
        v0.mContentHeight = v1; // int
        return;
    }

    public void ActionBarContextView(android.widget.ListView p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mCustomView; // android.view.View
        if (v0 == null) goto L_0016;
        androidx.appcompat.widget.ActionBarContextView.removeView(v1, v0);
        v1.mCustomView = v2; // android.view.View
        if (v2 == null) goto L_0032;
        v0 = v1.mTitleLayout; // android.widget.LinearLayout
        if (v0 == null) goto L_0032;
        androidx.appcompat.widget.ActionBarContextView.removeView(v1, v0);
        v0 = 0;
        v1.mTitleLayout = v0; // android.widget.LinearLayout
        if (v2 == null) goto L_003c;
        androidx.appcompat.widget.ActionBarContextView.addView(v1, v2);
        androidx.appcompat.widget.ActionBarContextView.requestLayout(v1);
        return;
    }

    public boolean onTouch(android.view.View p0, android.view.MotionEvent p1) {
        v0 = this;
        v1 = p0;
        v0.mSubtitle = v1; // java.lang.CharSequence
        androidx.appcompat.widget.ActionBarContextView.initTitle(v0);
        return;
    }

    public void scrollTargetBy(int p0, int p1) {
        v0 = this;
        v1 = p0;
        v0.mTitle = v1; // java.lang.CharSequence
        androidx.appcompat.widget.ActionBarContextView.initTitle(v0);
        return;
    }

    public androidx.core.widget.AutoScrollHelper setEnabled(boolean p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mTitleOptional; // boolean
        if (v2 == v0) goto L_0016;
        androidx.appcompat.widget.ActionBarContextView.requestLayout(v1);
        v1.mTitleOptional = v2; // boolean
        return;
    }

    public void ActionBarContextView() {
        v0 = this;
        v1 = v6;
        androidx.appcompat.widget.AbsActionBarView.setVisibility(v0, v1);
        return;
    }

    public boolean canScrollList(android.widget.ListView p0, int p1) {
        v0 = this;
        v1 = p0;
        v2 = v0;
        // super: androidx.appcompat.widget.AbsActionBarView.setupAnimatorToVisibility -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.appcompat.widget.AbsActionBarView.setupAnimatorToVisibility(v0, v1, v2, v3);
        v1 = result;
        return v1;
    }

    public void scrollListBy(android.widget.ListView p0, int p1) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void ActionBarContextView() {
        v1 = this;
        v0 = v1.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        if (v0 == null) goto L_001a;
        v0 = v1.mActionMenuPresenter; // androidx.appcompat.widget.ActionMenuPresenter
        // virtual: androidx.appcompat.widget.ActionMenuPresenter.showOverflowMenu -> boolean
        result = androidx.appcompat.widget.ActionMenuPresenter.showOverflowMenu(v0);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

}
