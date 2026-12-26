package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/MenuItemImpl;
public final class MenuItemImpl implements androidx.core.internal.view.SupportMenuItem {

    // --- Static Fields ---
    private static final int CHECKABLE;
    private static final int CHECKED;
    private static final int ENABLED;
    private static final int EXCLUSIVE;
    private static final int HIDDEN;
    private static final int IS_ACTION;
    static final int NO_ICON;
    private static final int SHOW_AS_ACTION_MASK;
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private androidx.core.view.ActionProvider mActionProvider;
    private android.view.View mActionView;
    private final int mCategoryOrder;
    private android.view.MenuItem$OnMenuItemClickListener mClickListener;
    private java.lang.CharSequence mContentDescription;
    private int mFlags;
    private final int mGroup;
    private boolean mHasIconTint;
    private boolean mHasIconTintMode;
    private android.graphics.drawable.Drawable mIconDrawable;
    private int mIconResId;
    private android.content.res.ColorStateList mIconTintList;
    private android.graphics.PorterDuff$Mode mIconTintMode;
    private final int mId;
    private android.content.Intent mIntent;
    private boolean mIsActionViewExpanded;
    private java.lang.Runnable mItemCallback;
     androidx.appcompat.view.menu.MenuBuilder mMenu;
    private android.view.ContextMenu$ContextMenuInfo mMenuInfo;
    private boolean mNeedToApplyIconTint;
    private android.view.MenuItem$OnActionExpandListener mOnActionExpandListener;
    private final int mOrdering;
    private char mShortcutAlphabeticChar;
    private int mShortcutAlphabeticModifiers;
    private char mShortcutNumericChar;
    private int mShortcutNumericModifiers;
    private int mShowAsAction;
    private androidx.appcompat.view.menu.SubMenuBuilder mSubMenu;
    private java.lang.CharSequence mTitle;
    private java.lang.CharSequence mTitleCondensed;
    private java.lang.CharSequence mTooltipText;

    static {
        v0 = "MenuItemImpl";
        androidx.appcompat.view.menu.MenuItemImpl.TAG = v0; // static java.lang.String
        return;
    }

     void MenuItemImpl(androidx.appcompat.view.menu.MenuBuilder p0, int p1, int p2, int p3, int p4, java.lang.CharSequence p5, int p6) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v7 = p4;
        v8 = p5;
        v9 = p6;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = 4096;
        v2.mShortcutNumericModifiers = v0; // int
        v2.mShortcutAlphabeticModifiers = v0; // int
        v0 = 0;
        v2.mIconResId = v0; // int
        v1 = 0;
        v2.mIconTintList = v1; // android.content.res.ColorStateList
        v2.mIconTintMode = v1; // android.graphics.PorterDuff$Mode
        v2.mHasIconTint = v0; // boolean
        v2.mHasIconTintMode = v0; // boolean
        v2.mNeedToApplyIconTint = v0; // boolean
        v1 = 16;
        v2.mFlags = v1; // int
        v2.mShowAsAction = v0; // int
        v2.mIsActionViewExpanded = v0; // boolean
        v2.mMenu = v3; // androidx.appcompat.view.menu.MenuBuilder
        v2.mId = v5; // int
        v2.mGroup = v4; // int
        v2.mCategoryOrder = v6; // int
        v2.mOrdering = v7; // int
        v2.mTitle = v8; // java.lang.CharSequence
        v2.mShowAsAction = v9; // int
        return;
    }

    private static void appendModifier(java.lang.StringBuilder p0, int p1, int p2, java.lang.String p3) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v0 = v2 & v3;
        if (v0 != v3) goto L_001e;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        return;
    }

    private android.graphics.drawable.Drawable applyIconTintIfNecessary(android.graphics.drawable.Drawable p0) {
        v1 = this;
        v2 = p0;
        if (v2 == null) goto L_005e;
        v0 = v1.mNeedToApplyIconTint; // boolean
        if (v0 == null) goto L_005e;
        v0 = v1.mHasIconTint; // boolean
        if (v0 != null) goto L_0024;
        v0 = v1.mHasIconTintMode; // boolean
        if (v0 == null) goto L_005e;
        // static: androidx.core.graphics.drawable.DrawableCompat.wrap -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.DrawableCompat.wrap(v2);
        v2 = result;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v2);
        v2 = result;
        v0 = v1.mHasIconTint; // boolean
        if (v0 == null) goto L_0046;
        v0 = v1.mIconTintList; // android.content.res.ColorStateList
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v2, v0);
        v0 = v1.mHasIconTintMode; // boolean
        if (v0 == null) goto L_0058;
        v0 = v1.mIconTintMode; // android.graphics.PorterDuff$Mode
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(v2, v0);
        v0 = 0;
        v1.mNeedToApplyIconTint = v0; // boolean
        return v2;
    }

    public boolean dispatchPopulateAccessibilityEvent(android.view.View p0, android.view.accessibility.AccessibilityEvent p1) {
        v1 = this;
        v0 = v1.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.onItemActionRequestChanged(v0, v1);
        return;
    }

    public void onInitializeAccessibilityNodeInfo(android.view.View p0, android.view.accessibility.AccessibilityNodeInfo p1) {
        v2 = this;
        v0 = v2.mShowAsAction; // int
        v0 = v0 & 8;
        v1 = 0;
        if (v0 != null) goto L_0014;
        return v1;
        v0 = v2.mActionView; // android.view.View
        if (v0 != null) goto L_0020;
        v0 = 1;
        return v0;
        v0 = v2.mOnActionExpandListener; // android.view.MenuItem$OnActionExpandListener
        if (v0 == null) goto L_0038;
        // interface: android.view.MenuItem$OnActionExpandListener.onMenuItemActionCollapse -> boolean
        result = android.view.MenuItem$OnActionExpandListener.onMenuItemActionCollapse(v0, v2);
        v0 = result;
        if (v0 == null) goto L_0036;
        goto L_0038;
        return v1;
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.collapseItemActionView -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.collapseItemActionView(v0, v2);
        v0 = result;
        return v0;
    }

    public void onPopulateAccessibilityEvent(android.view.View p0, android.view.accessibility.AccessibilityEvent p1) {
        v2 = this;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.hasCollapsibleActionView -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.hasCollapsibleActionView(v2);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0014;
        return v1;
        v0 = v2.mOnActionExpandListener; // android.view.MenuItem$OnActionExpandListener
        if (v0 == null) goto L_002c;
        // interface: android.view.MenuItem$OnActionExpandListener.onMenuItemActionExpand -> boolean
        result = android.view.MenuItem$OnActionExpandListener.onMenuItemActionExpand(v0, v2);
        v0 = result;
        if (v0 == null) goto L_002a;
        goto L_002c;
        return v1;
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.expandItemActionView -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.expandItemActionView(v0, v2);
        v0 = result;
        return v0;
    }

    public boolean onRequestSendAccessibilityEvent(android.view.ViewGroup p0, android.view.View p1, android.view.accessibility.AccessibilityEvent p2) {
        v2 = this;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "This is not supported, use MenuItemCompat.getActionProvider()";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public boolean performAccessibilityAction(android.view.View p0, int p1, android.os.Bundle p2) {
        v1 = this;
        v0 = v1.mActionView; // android.view.View
        if (v0 == null) goto L_000e;
        return v0;
        v0 = v1.mActionProvider; // androidx.core.view.ActionProvider
        if (v0 == null) goto L_0024;
        // virtual: androidx.core.view.ActionProvider.onCreateActionView -> android.view.View
        result = androidx.core.view.ActionProvider.onCreateActionView(v0, v1);
        v0 = result;
        v1.mActionView = v0; // android.view.View
        return v0;
        v0 = 0;
        return v0;
    }

    public void sendAccessibilityEvent(android.view.View p0, int p1) {
        v1 = this;
        v0 = v1.mShortcutAlphabeticModifiers; // int
        return v0;
    }

    public void sendAccessibilityEventUnchecked(android.view.View p0, android.view.accessibility.AccessibilityEvent p1) {
        v1 = this;
        v0 = v1.mShortcutAlphabeticChar; // char
        return v0;
    }

    static {
        v1 = v5;
        v0 = v1.mItemCallback; // java.lang.Runnable
        return v0;
    }

    public void MenuItemImpl() {
        v1 = this;
        v0 = v1.mContentDescription; // java.lang.CharSequence
        return v0;
    }

    public boolean dispatchPopulateAccessibilityEvent(android.view.View p0, android.view.accessibility.AccessibilityEvent p1) {
        v1 = this;
        v0 = v1.mGroup; // int
        return v0;
    }

    public androidx.core.view.accessibility.AccessibilityNodeProviderCompat getAccessibilityNodeProvider(android.view.View p0) {
        v2 = this;
        v0 = v2.mIconDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0016;
        // direct: androidx.appcompat.view.menu.MenuItemImpl.applyIconTintIfNecessary -> android.graphics.drawable.Drawable
        result = androidx.appcompat.view.menu.MenuItemImpl.applyIconTintIfNecessary(v2, v0);
        v0 = result;
        return v0;
        v0 = v2.mIconResId; // int
        if (v0 == null) goto L_004a;
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getContext -> android.content.Context
        result = androidx.appcompat.view.menu.MenuBuilder.getContext(v0);
        v0 = result;
        v1 = v2.mIconResId; // int
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v0, v1);
        v0 = result;
        v1 = 0;
        v2.mIconResId = v1; // int
        v2.mIconDrawable = v0; // android.graphics.drawable.Drawable
        // direct: androidx.appcompat.view.menu.MenuItemImpl.applyIconTintIfNecessary -> android.graphics.drawable.Drawable
        result = androidx.appcompat.view.menu.MenuItemImpl.applyIconTintIfNecessary(v2, v0);
        v1 = result;
        return v1;
        v0 = 0;
        return v0;
    }

    public android.view.View$AccessibilityDelegate getBridge() {
        v1 = this;
        v0 = v1.mIconTintList; // android.content.res.ColorStateList
        return v0;
    }

    public void onInitializeAccessibilityEvent(android.view.View p0, android.view.accessibility.AccessibilityEvent p1) {
        v1 = this;
        v0 = v1.mIconTintMode; // android.graphics.PorterDuff$Mode
        return v0;
    }

    public void onInitializeAccessibilityNodeInfo(android.view.View p0, androidx.core.view.accessibility.AccessibilityNodeInfoCompat p1) {
        v1 = this;
        v0 = v1.mIntent; // android.content.Intent
        return v0;
    }

    public void onPopulateAccessibilityEvent(android.view.View p0, android.view.accessibility.AccessibilityEvent p1) {
        v1 = this;
        v0 = v1.mId; // int
        return v0;
    }

    public boolean onRequestSendAccessibilityEvent(android.view.ViewGroup p0, android.view.View p1, android.view.accessibility.AccessibilityEvent p2) {
        v1 = this;
        v0 = v1.mMenuInfo; // android.view.ContextMenu$ContextMenuInfo
        return v0;
    }

    public boolean performAccessibilityAction(android.view.View p0, int p1, android.os.Bundle p2) {
        v1 = this;
        v0 = v1.mShortcutNumericModifiers; // int
        return v0;
    }

    public void sendAccessibilityEvent(android.view.View p0, int p1) {
        v1 = this;
        v0 = v1.mShortcutNumericChar; // char
        return v0;
    }

    public void sendAccessibilityEventUnchecked(android.view.View p0, android.view.accessibility.AccessibilityEvent p1) {
        v1 = this;
        v0 = v1.mCategoryOrder; // int
        return v0;
    }

    public void onSubUiVisibilityChanged(boolean p0) {
        v1 = this;
        v0 = v1.mOrdering; // int
        return v0;
    }

     void onActionProviderVisibilityChanged(boolean p0) {
        v1 = this;
        v0 = v1.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.isQwertyMode -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.isQwertyMode(v0);
        v0 = result;
        if (v0 == null) goto L_001a;
        v0 = v1.mShortcutAlphabeticChar; // char
        goto L_001e;
        v0 = v1.mShortcutNumericChar; // char
        return v0;
    }

    static {
        v6 = v10;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getShortcut -> char
        result = androidx.appcompat.view.menu.MenuItemImpl.getShortcut(v6);
        v0 = result;
        if (v0 != null) goto L_0016;
        v1 = "";
        return v1;
        v1 = v6.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getContext -> android.content.Context
        result = androidx.appcompat.view.menu.MenuBuilder.getContext(v1);
        v1 = result;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v1);
        v1 = result;
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = v6.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getContext -> android.content.Context
        result = androidx.appcompat.view.menu.MenuBuilder.getContext(v3);
        v3 = result;
        // static: android.view.ViewConfiguration.get -> android.view.ViewConfiguration
        result = android.view.ViewConfiguration.get(v3);
        v3 = result;
        // virtual: android.view.ViewConfiguration.hasPermanentMenuKey -> boolean
        result = android.view.ViewConfiguration.hasPermanentMenuKey(v3);
        v3 = result;
        if (v3 == null) goto L_0066;
        v3 = androidx.appcompat.R$string.abc_prepend_shortcut_label; // static int
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v1, v3);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = v6.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.isQwertyMode -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.isQwertyMode(v3);
        v3 = result;
        if (v3 == null) goto L_007c;
        v3 = v6.mShortcutAlphabeticModifiers; // int
        goto L_0080;
        v3 = v6.mShortcutNumericModifiers; // int
        v4 = 9.183549615799121e-41f; // 0x00010000
        v5 = androidx.appcompat.R$string.abc_menu_meta_shortcut_label; // static int
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v1, v5);
        v5 = result;
        androidx.appcompat.view.menu.MenuItemImpl.appendModifier(v2, v3, v4, v5);
        v4 = 4096;
        v5 = androidx.appcompat.R$string.abc_menu_ctrl_shortcut_label; // static int
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v1, v5);
        v5 = result;
        androidx.appcompat.view.menu.MenuItemImpl.appendModifier(v2, v3, v4, v5);
        v4 = 2;
        v5 = androidx.appcompat.R$string.abc_menu_alt_shortcut_label; // static int
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v1, v5);
        v5 = result;
        androidx.appcompat.view.menu.MenuItemImpl.appendModifier(v2, v3, v4, v5);
        v4 = 1;
        v5 = androidx.appcompat.R$string.abc_menu_shift_shortcut_label; // static int
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v1, v5);
        v5 = result;
        androidx.appcompat.view.menu.MenuItemImpl.appendModifier(v2, v3, v4, v5);
        v4 = 4;
        v5 = androidx.appcompat.R$string.abc_menu_sym_shortcut_label; // static int
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v1, v5);
        v5 = result;
        androidx.appcompat.view.menu.MenuItemImpl.appendModifier(v2, v3, v4, v5);
        v4 = 8;
        v5 = androidx.appcompat.R$string.abc_menu_function_shortcut_label; // static int
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v1, v5);
        v5 = result;
        androidx.appcompat.view.menu.MenuItemImpl.appendModifier(v2, v3, v4, v5);
        switch (v0) { /* packed/sparse-switch */ }
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        goto L_0148;
        v4 = androidx.appcompat.R$string.abc_menu_space_shortcut_label; // static int
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v1, v4);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4);
        goto L_0148;
        v4 = androidx.appcompat.R$string.abc_menu_enter_shortcut_label; // static int
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v1, v4);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4);
        goto L_0148;
        v4 = androidx.appcompat.R$string.abc_menu_delete_shortcut_label; // static int
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v1, v4);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v4 = result;
        return v4;
        v8 = v0;
        v0 = result;
        v0 = (v0 instanceof byte) ? 1 : 0;
        v0 = "str_1114112";
        v0 = v0;
    }

    public void MenuItemImpl(android.content.Context p0) {
        v1 = this;
        v0 = v1.mSubMenu; // androidx.appcompat.view.menu.SubMenuBuilder
        return v0;
    }

    public android.content.Context getContext() {
        v1 = this;
        v0 = v1.mActionProvider; // androidx.core.view.ActionProvider
        return v0;
    }

    public boolean hasSubMenu() {
        v1 = this;
        v0 = v1.mTitle; // java.lang.CharSequence
        return v0;
    }

    public boolean isVisible() {
        v3 = this;
        v0 = v3.mTitleCondensed; // java.lang.CharSequence
        if (v0 == null) goto L_000e;
        goto L_0012;
        v0 = v3.mTitle; // java.lang.CharSequence
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 18;
        if (v1 >= v2) goto L_0034;
        if (v0 == null) goto L_0034;
        v1 = (v0 instanceof java.lang.String) ? 1 : 0;
        if (v1 != null) goto L_0034;
        // interface: java.lang.CharSequence.toString -> java.lang.String
        result = java.lang.CharSequence.toString(v0);
        v1 = result;
        return v1;
        return v0;
    }

     android.view.View onCreateActionView() {
        v1 = this;
        v2 = v7;
        if (v2 == null) goto L_0022;
        // interface: androidx.appcompat.view.menu.MenuView$ItemView.prefersCondensedTitle -> boolean
        result = androidx.appcompat.view.menu.MenuView$ItemView.prefersCondensedTitle(v2);
        v0 = result;
        if (v0 == null) goto L_0022;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getTitleCondensed -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.MenuItemImpl.getTitleCondensed(v1);
        v0 = result;
        goto L_002a;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getTitle -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.MenuItemImpl.getTitle(v1);
        v0 = result;
        return v0;
    }

    public android.view.View onCreateActionView(android.view.MenuItem p0) {
        v1 = this;
        v0 = v1.mTooltipText; // java.lang.CharSequence
        return v0;
    }

    public boolean onPerformDefaultAction() {
        v2 = this;
        v0 = v2.mShowAsAction; // int
        v0 = v0 & 8;
        v1 = 0;
        if (v0 == null) goto L_003a;
        v0 = v2.mActionView; // android.view.View
        if (v0 != null) goto L_002e;
        v0 = v2.mActionProvider; // androidx.core.view.ActionProvider
        if (v0 == null) goto L_002e;
        // virtual: androidx.core.view.ActionProvider.onCreateActionView -> android.view.View
        result = androidx.core.view.ActionProvider.onCreateActionView(v0, v2);
        v0 = result;
        v2.mActionView = v0; // android.view.View
        v0 = v2.mActionView; // android.view.View
        if (v0 == null) goto L_0038;
        v1 = 1;
        return v1;
        return v1;
    }

    public void onPrepareSubMenu(android.view.SubMenu p0) {
        v1 = this;
        v0 = v1.mSubMenu; // androidx.appcompat.view.menu.SubMenuBuilder
        if (v0 == null) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

    public boolean overridesItemVisibility() {
        v4 = this;
        v0 = v4.mClickListener; // android.view.MenuItem$OnMenuItemClickListener
        v1 = 1;
        if (v0 == null) goto L_001c;
        // interface: android.view.MenuItem$OnMenuItemClickListener.onMenuItemClick -> boolean
        result = android.view.MenuItem$OnMenuItemClickListener.onMenuItemClick(v0, v4);
        v0 = result;
        if (v0 == null) goto L_001c;
        return v1;
        v0 = v4.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.dispatchMenuItemSelected -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.dispatchMenuItemSelected(v0, v0, v4);
        v0 = result;
        if (v0 == null) goto L_002e;
        return v1;
        v0 = v4.mItemCallback; // java.lang.Runnable
        if (v0 == null) goto L_003e;
        java.lang.Runnable.run(v0);
        return v1;
        v0 = v4.mIntent; // android.content.Intent
        if (v0 == null) goto L_0072;
        v0 = v4.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getContext -> android.content.Context
        result = androidx.appcompat.view.menu.MenuBuilder.getContext(v0);
        v0 = result;
        v2 = v4.mIntent; // android.content.Intent
        android.content.Context.startActivity(v0, v2);
        return v1;
        v0 = exception;
        v2 = "MenuItemImpl";
        v3 = "Can't find activity to handle intent; ignoring";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v3, v0);
        v0 = v4.mActionProvider; // androidx.core.view.ActionProvider
        if (v0 == null) goto L_0088;
        // virtual: androidx.core.view.ActionProvider.onPerformDefaultAction -> boolean
        result = androidx.core.view.ActionProvider.onPerformDefaultAction(v0);
        v0 = result;
        if (v0 == null) goto L_0088;
        return v1;
        v0 = 0;
        return v0;
    }

    public void refreshVisibility() {
        v2 = this;
        v0 = v2.mFlags; // int
        v1 = 32;
        v0 &= v1;
        if (v0 != v1) goto L_0016;
        v0 = 1;
        goto L_0018;
        v0 = 0;
        return v0;
    }

    public void reset() {
        v1 = this;
        v0 = v1.mIsActionViewExpanded; // boolean
        return v0;
    }

    public void setSubUiVisibilityListener(androidx.core.view.ActionProvider$SubUiVisibilityListener p0) {
        v2 = this;
        v0 = v2.mFlags; // int
        v1 = 1;
        v0 &= v1;
        if (v0 != v1) goto L_0012;
        goto L_0014;
        v1 = 0;
        return v1;
    }

    public void setVisibilityListener(androidx.core.view.ActionProvider$VisibilityListener p0) {
        v2 = this;
        v0 = v2.mFlags; // int
        v1 = 2;
        v0 &= v1;
        if (v0 != v1) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    public void subUiVisibilityChanged(boolean p0) {
        v1 = this;
        v0 = v1.mFlags; // int
        v0 = v0 & 16;
        if (v0 == null) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    public void MenuItemImpl(android.graphics.Rect p0, java.util.List p1) {
        v1 = this;
        v0 = v1.mFlags; // int
        v0 = v0 & 4;
        if (v0 == null) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    public void MenuItemImpl(java.lang.Object p0) {
        v3 = this;
        v0 = v3.mActionProvider; // androidx.core.view.ActionProvider
        v1 = 1;
        v2 = 0;
        if (v0 == null) goto L_003e;
        // virtual: androidx.core.view.ActionProvider.overridesItemVisibility -> boolean
        result = androidx.core.view.ActionProvider.overridesItemVisibility(v0);
        v0 = result;
        if (v0 == null) goto L_003e;
        v0 = v3.mFlags; // int
        v0 = v0 & 8;
        if (v0 != null) goto L_003a;
        v0 = v3.mActionProvider; // androidx.core.view.ActionProvider
        // virtual: androidx.core.view.ActionProvider.isVisible -> boolean
        result = androidx.core.view.ActionProvider.isVisible(v0);
        v0 = result;
        if (v0 == null) goto L_003a;
        goto L_003c;
        v1 = 0;
        return v1;
        v0 = v3.mFlags; // int
        v0 = v0 & 8;
        if (v0 != null) goto L_004c;
        goto L_004e;
        v1 = 0;
        return v1;
    }

    public boolean equals(java.lang.Object p0) {
        v2 = this;
        v0 = v2.mShowAsAction; // int
        v1 = 1;
        v0 &= v1;
        if (v0 != v1) goto L_0012;
        goto L_0014;
        v1 = 0;
        return v1;
    }

    public java.util.List getBoundingRects() {
        v2 = this;
        v0 = v2.mShowAsAction; // int
        v1 = 2;
        v0 &= v1;
        if (v0 != v1) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    public int getSafeInsetBottom() {
        v2 = this;
        v3 = v8;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "This is not supported, use MenuItemCompat.setActionProvider()";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public int getSafeInsetLeft() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.setActionView -> androidx.core.internal.view.SupportMenuItem
        result = androidx.appcompat.view.menu.MenuItemImpl.setActionView(v0, v1);
        v1 = result;
        return v1;
    }

    public int getSafeInsetRight() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.setActionView -> androidx.core.internal.view.SupportMenuItem
        result = androidx.appcompat.view.menu.MenuItemImpl.setActionView(v0, v1);
        v1 = result;
        return v1;
    }

    public int getSafeInsetTop() {
        v4 = this;
        v5 = v10;
        v0 = v4.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getContext -> android.content.Context
        result = androidx.appcompat.view.menu.MenuBuilder.getContext(v0);
        v0 = result;
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v0);
        v1 = result;
        v2 = new android.widget.LinearLayout();
        v2 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v2, v0);
        v3 = 0;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v1, v5, v2, v3);
        v2 = result;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.setActionView -> androidx.core.internal.view.SupportMenuItem
        result = androidx.appcompat.view.menu.MenuItemImpl.setActionView(v4, v2);
        return v4;
    }

    public int hashCode() {
        v2 = this;
        v3 = v8;
        v2.mActionView = v3; // android.view.View
        v0 = 0;
        v2.mActionProvider = v0; // androidx.core.view.ActionProvider
        if (v3 == null) goto L_0032;
        // virtual: android.view.View.getId -> int
        result = android.view.View.getId(v3);
        v0 = result;
        v1 = -1;
        if (v0 != v1) goto L_0032;
        v0 = v2.mId; // int
        if (v0 <= 0) goto L_0032;
        android.view.View.setId(v3, v0);
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.onItemActionRequestChanged(v0, v2);
        return v2;
    }

    public java.lang.String toString() {
        v2 = this;
        v3 = v8;
        v2.mIsActionViewExpanded = v3; // boolean
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = 0;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v0, v1);
        return;
    }

    public androidx.core.view.DisplayCutoutCompat wrap(java.lang.Object p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mShortcutAlphabeticChar; // char
        if (v0 != v3) goto L_0012;
        return v2;
        // static: java.lang.Character.toLowerCase -> char
        result = java.lang.Character.toLowerCase(v3);
        v0 = result;
        v2.mShortcutAlphabeticChar = v0; // char
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = 0;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v0, v1);
        return v2;
    }

    public void MenuItemImpl(java.lang.Object p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = v2.mShortcutAlphabeticChar; // char
        if (v0 != v3) goto L_001e;
        v0 = v2.mShortcutAlphabeticModifiers; // int
        if (v0 != v4) goto L_001e;
        return v2;
        // static: java.lang.Character.toLowerCase -> char
        result = java.lang.Character.toLowerCase(v3);
        v0 = result;
        v2.mShortcutAlphabeticChar = v0; // char
        // static: android.view.KeyEvent.normalizeMetaState -> int
        result = android.view.KeyEvent.normalizeMetaState(v4);
        v0 = result;
        v2.mShortcutAlphabeticModifiers = v0; // int
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = 0;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v0, v1);
        return v2;
    }

    public void release() {
        v0 = this;
        v1 = v6;
        v0.mItemCallback = v1; // java.lang.Runnable
        return v0;
    }

    public androidx.core.view.DragAndDropPermissionsCompat request(android.app.Activity p0, android.view.DragEvent p1) {
        v3 = this;
        v4 = p0;
        v0 = v3.mFlags; // int
        v1 = v3.mFlags; // int
        v1 = v1 & -2;
        v1 |= v4;
        v3.mFlags = v1; // int
        if (v0 == v1) goto L_002a;
        v1 = v3.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v2 = 0;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v1, v2);
        return v3;
    }

    public void MenuItemImpl(androidx.core.view.DragStartHelper p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mFlags; // int
        v0 = v0 & 4;
        if (v0 == null) goto L_0020;
        v0 = v1.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.setExclusiveItemChecked(v0, v1);
        goto L_0026;
        androidx.appcompat.view.menu.MenuItemImpl.setCheckedInt(v1, v2);
        return v1;
    }

     boolean onLongClick(android.view.View p0) {
        v4 = this;
        v5 = p0;
        v0 = v4.mFlags; // int
        v1 = v4.mFlags; // int
        v1 = v1 & -3;
        v2 = 0;
        if (v5 == null) goto L_001e;
        v3 = 2;
        goto L_0020;
        v3 = 0;
        v1 |= v3;
        v4.mFlags = v1; // int
        if (v0 == v1) goto L_0034;
        v1 = v4.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v1, v2);
        return;
    }

    public void MenuItemImpl(androidx.core.view.DragStartHelper p0) {
        v0 = this;
        v1 = p0;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.setContentDescription -> androidx.core.internal.view.SupportMenuItem
        result = androidx.appcompat.view.menu.MenuItemImpl.setContentDescription(v0, v1);
        v1 = result;
        return v1;
    }

    public boolean onTouch(android.view.View p0, android.view.MotionEvent p1) {
        v2 = this;
        v3 = p0;
        v2.mContentDescription = v3; // java.lang.CharSequence
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = 0;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v0, v1);
        return v2;
    }

    public boolean onDragStart(android.view.View p0, androidx.core.view.DragStartHelper p1) {
        v2 = this;
        v3 = p0;
        if (v3 == null) goto L_001a;
        v0 = v2.mFlags; // int
        v0 = v0 | 16;
        v2.mFlags = v0; // int
        goto L_0026;
        v0 = v2.mFlags; // int
        v0 = v0 & -17;
        v2.mFlags = v0; // int
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = 0;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v0, v1);
        return v2;
    }

    public void MenuItemImpl(android.view.View p0, androidx.core.view.DragStartHelper$OnDragStartListener p1) {
        v2 = this;
        v3 = p0;
        v0 = v2.mFlags; // int
        v0 = v0 & -5;
        if (v3 == null) goto L_0018;
        v1 = 4;
        goto L_001a;
        v1 = 0;
        v0 |= v1;
        v2.mFlags = v0; // int
        return;
    }

    public void attach() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        v2.mIconDrawable = v0; // android.graphics.drawable.Drawable
        v2.mIconResId = v3; // int
        v0 = 1;
        v2.mNeedToApplyIconTint = v0; // boolean
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = 0;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v0, v1);
        return v2;
    }

    public void detach() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        v2.mIconResId = v0; // int
        v2.mIconDrawable = v3; // android.graphics.drawable.Drawable
        v1 = 1;
        v2.mNeedToApplyIconTint = v1; // boolean
        v1 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v1, v0);
        return v2;
    }

    public void getTouchPosition(android.graphics.Point p0) {
        v2 = this;
        v3 = p0;
        v2.mIconTintList = v3; // android.content.res.ColorStateList
        v0 = 1;
        v2.mHasIconTint = v0; // boolean
        v2.mNeedToApplyIconTint = v0; // boolean
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = 0;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v0, v1);
        return v2;
    }

    public boolean onLongClick(android.view.View p0) {
        v2 = this;
        v3 = p0;
        v2.mIconTintMode = v3; // android.graphics.PorterDuff$Mode
        v0 = 1;
        v2.mHasIconTintMode = v0; // boolean
        v2.mNeedToApplyIconTint = v0; // boolean
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = 0;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v0, v1);
        return v2;
    }

    public boolean onTouch(android.view.View p0, android.view.MotionEvent p1) {
        v0 = this;
        v1 = p0;
        v0.mIntent = v1; // android.content.Intent
        return v0;
    }

    public boolean isLongpressEnabled() {
        v1 = this;
        v2 = v7;
        if (v2 == null) goto L_001a;
        v0 = v1.mFlags; // int
        v0 = v0 | 32;
        v1.mFlags = v0; // int
        goto L_0026;
        v0 = v1.mFlags; // int
        v0 = v0 & -33;
        v1.mFlags = v0; // int
        return;
    }

     boolean onTouchEvent(android.view.MotionEvent p0) {
        v0 = this;
        v1 = p0;
        v0.mMenuInfo = v1; // android.view.ContextMenu$ContextMenuInfo
        return;
    }

    public void setIsLongpressEnabled(boolean p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mShortcutNumericChar; // char
        if (v0 != v3) goto L_0012;
        return v2;
        v2.mShortcutNumericChar = v3; // char
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = 0;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v0, v1);
        return v2;
    }

    public void setOnDoubleTapListener(android.view.GestureDetector$OnDoubleTapListener p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = v2.mShortcutNumericChar; // char
        if (v0 != v3) goto L_001e;
        v0 = v2.mShortcutNumericModifiers; // int
        if (v0 != v4) goto L_001e;
        return v2;
        v2.mShortcutNumericChar = v3; // char
        // static: android.view.KeyEvent.normalizeMetaState -> int
        result = android.view.KeyEvent.normalizeMetaState(v4);
        v0 = result;
        v2.mShortcutNumericModifiers = v0; // int
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = 0;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v0, v1);
        return v2;
    }

    public void MenuItemImpl(androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImplBase p0) {
        v0 = this;
        v1 = p0;
        v0.mOnActionExpandListener = v1; // android.view.MenuItem$OnActionExpandListener
        return v0;
    }

    public void MenuItemImpl(androidx.core.view.GestureDetectorCompat$GestureDetectorCompatImplBase p0, android.os.Handler p1) {
        v0 = this;
        v1 = p0;
        v0.mClickListener = v1; // android.view.MenuItem$OnMenuItemClickListener
        return v0;
    }

    public void handleMessage(android.os.Message p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v2.mShortcutNumericChar = v3; // char
        // static: java.lang.Character.toLowerCase -> char
        result = java.lang.Character.toLowerCase(v4);
        v0 = result;
        v2.mShortcutAlphabeticChar = v0; // char
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = 0;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v0, v1);
        return v2;
    }

    static {
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        v2.mShortcutNumericChar = v3; // char
        // static: android.view.KeyEvent.normalizeMetaState -> int
        result = android.view.KeyEvent.normalizeMetaState(v5);
        v0 = result;
        v2.mShortcutNumericModifiers = v0; // int
        // static: java.lang.Character.toLowerCase -> char
        result = java.lang.Character.toLowerCase(v4);
        v0 = result;
        v2.mShortcutAlphabeticChar = v0; // char
        // static: android.view.KeyEvent.normalizeMetaState -> int
        result = android.view.KeyEvent.normalizeMetaState(v6);
        v0 = result;
        v2.mShortcutAlphabeticModifiers = v0; // int
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = 0;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v0, v1);
        return v2;
    }

    public void MenuItemImpl(android.content.Context p0, android.view.GestureDetector$OnGestureListener p1, android.os.Handler p2) {
        v2 = this;
        v3 = p0;
        v0 = v3 & 3;
        switch (v0) { /* packed/sparse-switch */ }
        v0 = new java.lang.IllegalArgumentException();
        v1 = "SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v2.mShowAsAction = v3; // int
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.onItemActionRequestChanged(v0, v2);
        return;
        v0 = v0;
        v0 = result;
        v0 = result;
        v0 = result;
    }

    public void cancel() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.setShowAsActionFlags -> androidx.core.internal.view.SupportMenuItem
        result = androidx.appcompat.view.menu.MenuItemImpl.setShowAsActionFlags(v0, v1);
        v1 = result;
        return v1;
    }

    public void cancelTaps() {
        v0 = this;
        v1 = v6;
        androidx.appcompat.view.menu.MenuItemImpl.setShowAsAction(v0, v1);
        return v0;
    }

    public void dispatchLongPress() {
        v1 = this;
        v2 = v7;
        v1.mSubMenu = v2; // androidx.appcompat.view.menu.SubMenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getTitle -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.MenuItemImpl.getTitle(v1);
        v0 = result;
        // virtual: androidx.appcompat.view.menu.SubMenuBuilder.setHeaderTitle -> android.view.SubMenu
        result = androidx.appcompat.view.menu.SubMenuBuilder.setHeaderTitle(v2, v0);
        return;
    }

    public void init(android.content.Context p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mActionProvider; // androidx.core.view.ActionProvider
        if (v0 == null) goto L_0016;
        androidx.core.view.ActionProvider.reset(v0);
        v0 = 0;
        v2.mActionView = v0; // android.view.View
        v2.mActionProvider = v3; // androidx.core.view.ActionProvider
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = 1;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v0, v1);
        v0 = v2.mActionProvider; // androidx.core.view.ActionProvider
        if (v0 == null) goto L_0044;
        v1 = new androidx.appcompat.view.menu.MenuItemImpl$1();
        v1 = /* new androidx.appcompat.view.menu.MenuItemImpl$1(v2); */ androidx.appcompat.view.menu.MenuItemImpl$1.<init>(v1, v2);
        androidx.core.view.ActionProvider.setVisibilityListener(v0, v1);
        return v2;
    }

    public boolean isConsideredDoubleTap(android.view.MotionEvent p0, android.view.MotionEvent p1, android.view.MotionEvent p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getContext -> android.content.Context
        result = androidx.appcompat.view.menu.MenuBuilder.getContext(v0);
        v0 = result;
        // virtual: android.content.Context.getString -> java.lang.String
        result = android.content.Context.getString(v0, v2);
        v0 = result;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.setTitle -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuItemImpl.setTitle(v1, v0);
        v0 = result;
        return v0;
    }

    public boolean isLongpressEnabled() {
        v2 = this;
        v3 = v8;
        v2.mTitle = v3; // java.lang.CharSequence
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = 0;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v0, v1);
        v0 = v2.mSubMenu; // androidx.appcompat.view.menu.SubMenuBuilder
        if (v0 == null) goto L_0026;
        // virtual: androidx.appcompat.view.menu.SubMenuBuilder.setHeaderTitle -> android.view.SubMenu
        result = androidx.appcompat.view.menu.SubMenuBuilder.setHeaderTitle(v0, v3);
        return v2;
    }

    public boolean onTouchEvent(android.view.MotionEvent p0) {
        v2 = this;
        v3 = p0;
        v2.mTitleCondensed = v3; // java.lang.CharSequence
        if (v3 != null) goto L_0014;
        v3 = v2.mTitle; // java.lang.CharSequence
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = 0;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v0, v1);
        return v2;
    }

    public void setIsLongpressEnabled(boolean p0) {
        v0 = this;
        v1 = p0;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.setTooltipText -> androidx.core.internal.view.SupportMenuItem
        result = androidx.appcompat.view.menu.MenuItemImpl.setTooltipText(v0, v1);
        v1 = result;
        return v1;
    }

    public void setOnDoubleTapListener(android.view.GestureDetector$OnDoubleTapListener p0) {
        v2 = this;
        v3 = p0;
        v2.mTooltipText = v3; // java.lang.CharSequence
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = 0;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v0, v1);
        return v2;
    }

    public void MenuItemImpl(android.content.Context p0, android.view.GestureDetector$OnGestureListener p1, android.os.Handler p2) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.setVisibleInt -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.setVisibleInt(v1, v2);
        v0 = result;
        if (v0 == null) goto L_001e;
        v0 = v1.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.onItemVisibleChanged(v0, v1);
        return v1;
    }

     boolean isLongpressEnabled() {
        v4 = this;
        v5 = v10;
        v0 = v4.mFlags; // int
        v1 = v4.mFlags; // int
        v1 = v1 & -9;
        v2 = 0;
        if (v5 == null) goto L_001e;
        v3 = 0;
        goto L_0022;
        v3 = 8;
        v1 |= v3;
        v4.mFlags = v1; // int
        if (v0 == v1) goto L_002e;
        v2 = 1;
        return v2;
    }

    public boolean onTouchEvent(android.view.MotionEvent p0) {
        v1 = this;
        v0 = v1.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getOptionalIconsVisible -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.getOptionalIconsVisible(v0);
        v0 = result;
        return v0;
    }

     void setIsLongpressEnabled(boolean p0) {
        v1 = this;
        v0 = v1.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.isShortcutsVisible -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.isShortcutsVisible(v0);
        v0 = result;
        if (v0 == null) goto L_0024;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getShortcut -> char
        result = androidx.appcompat.view.menu.MenuItemImpl.getShortcut(v1);
        v0 = result;
        if (v0 == null) goto L_0024;
        v0 = 1;
        goto L_0026;
        v0 = 0;
        return v0;
    }

    public void setOnDoubleTapListener(android.view.GestureDetector$OnDoubleTapListener p0) {
        v2 = this;
        v0 = v2.mShowAsAction; // int
        v1 = 4;
        v0 &= v1;
        if (v0 != v1) goto L_0014;
        v0 = 1;
        goto L_0016;
        v0 = 0;
        return v0;
    }

    public void MenuItemImpl(android.content.Context p0, android.view.GestureDetector$OnGestureListener p1) {
        v1 = this;
        v0 = v1.mTitle; // java.lang.CharSequence
        if (v0 == null) goto L_0016;
        // interface: java.lang.CharSequence.toString -> java.lang.String
        result = java.lang.CharSequence.toString(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        return v0;
    }

}
