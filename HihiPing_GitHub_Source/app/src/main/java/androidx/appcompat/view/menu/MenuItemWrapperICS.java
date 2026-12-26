package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/MenuItemWrapperICS;
public class MenuItemWrapperICS extends androidx.appcompat.view.menu.BaseMenuWrapper implements android.view.MenuItem {

    // --- Static Fields ---
    static java.lang.String LOG_TAG;

    // --- Instance Fields ---
    private java.lang.reflect.Method mSetExclusiveCheckableMethod;

    static {
        v0 = "MenuItemWrapper";
        androidx.appcompat.view.menu.MenuItemWrapperICS.LOG_TAG = v0; // static java.lang.String
        return;
    }

     void MenuItemWrapperICS(android.content.Context p0, androidx.core.internal.view.SupportMenuItem p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new androidx.appcompat.view.menu.BaseMenuWrapper(v1, v2); */ androidx.appcompat.view.menu.BaseMenuWrapper.<init>(v0, v1, v2);
        return;
    }

    public void stopNestedScroll(int p0) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.collapseActionView -> boolean
        result = androidx.core.internal.view.SupportMenuItem.collapseActionView(v0);
        v0 = result;
        return v0;
    }

     void onNestedPreScroll(android.view.View p0, int p1, int p2, int[] p3, int p4) {
        v2 = this;
        v3 = p0;
        v0 = new androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper();
        v1 = v2.mContext; // android.content.Context
        v0 = /* new androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper(v2, v1, v3); */ androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper.<init>(v0, v2, v1, v3);
        return v0;
    }

    public void onNestedScroll(android.view.View p0, int p1, int p2, int p3, int p4, int p5) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.expandActionView -> boolean
        result = androidx.core.internal.view.SupportMenuItem.expandActionView(v0);
        v0 = result;
        return v0;
    }

    public void onNestedScrollAccepted(android.view.View p0, android.view.View p1, int p2, int p3) {
        v2 = this;
        v0 = v2.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getSupportActionProvider -> androidx.core.view.ActionProvider
        result = androidx.core.internal.view.SupportMenuItem.getSupportActionProvider(v0);
        v0 = result;
        v1 = (v0 instanceof androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper) ? 1 : 0;
        if (v1 == null) goto L_0028;
        v1 = v0;
        v1 = (androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper) v0;
        v1 = v1.mInner; // android.view.ActionProvider
        return v1;
        v1 = 0;
        return v1;
    }

    public boolean onStartNestedScroll(android.view.View p0, android.view.View p1, int p2, int p3) {
        v2 = this;
        v0 = v2.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getActionView -> android.view.View
        result = androidx.core.internal.view.SupportMenuItem.getActionView(v0);
        v0 = result;
        v1 = (v0 instanceof androidx.appcompat.view.menu.MenuItemWrapperICS$CollapsibleActionViewWrapper) ? 1 : 0;
        if (v1 == null) goto L_002c;
        v1 = v0;
        v1 = (androidx.appcompat.view.menu.MenuItemWrapperICS$CollapsibleActionViewWrapper) v0;
        // virtual: androidx.appcompat.view.menu.MenuItemWrapperICS$CollapsibleActionViewWrapper.getWrappedView -> android.view.View
        result = androidx.appcompat.view.menu.MenuItemWrapperICS$CollapsibleActionViewWrapper.getWrappedView(v1);
        v1 = result;
        return v1;
        return v0;
    }

    public void onStopNestedScroll(android.view.View p0, int p1) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getAlphabeticModifiers -> int
        result = androidx.core.internal.view.SupportMenuItem.getAlphabeticModifiers(v0);
        v0 = result;
        return v0;
    }

    public int getNestedScrollAxes() {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getAlphabeticShortcut -> char
        result = androidx.core.internal.view.SupportMenuItem.getAlphabeticShortcut(v0);
        v0 = result;
        return v0;
    }

    public boolean onNestedFling(android.view.View p0, float p1, float p2, boolean p3) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getContentDescription -> java.lang.CharSequence
        result = androidx.core.internal.view.SupportMenuItem.getContentDescription(v0);
        v0 = result;
        return v0;
    }

    public boolean onNestedPreFling(android.view.View p0, float p1, float p2) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getGroupId -> int
        result = androidx.core.internal.view.SupportMenuItem.getGroupId(v0);
        v0 = result;
        return v0;
    }

    public void onNestedPreScroll(android.view.View p0, int p1, int p2, int[] p3) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getIcon -> android.graphics.drawable.Drawable
        result = androidx.core.internal.view.SupportMenuItem.getIcon(v0);
        v0 = result;
        return v0;
    }

    public void onNestedScroll(android.view.View p0, int p1, int p2, int p3, int p4) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getIconTintList -> android.content.res.ColorStateList
        result = androidx.core.internal.view.SupportMenuItem.getIconTintList(v0);
        v0 = result;
        return v0;
    }

    public void onNestedScrollAccepted(android.view.View p0, android.view.View p1, int p2) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getIconTintMode -> android.graphics.PorterDuff$Mode
        result = androidx.core.internal.view.SupportMenuItem.getIconTintMode(v0);
        v0 = result;
        return v0;
    }

    public boolean onStartNestedScroll(android.view.View p0, android.view.View p1, int p2) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getIntent -> android.content.Intent
        result = androidx.core.internal.view.SupportMenuItem.getIntent(v0);
        v0 = result;
        return v0;
    }

    public void onStopNestedScroll(android.view.View p0) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getItemId -> int
        result = androidx.core.internal.view.SupportMenuItem.getItemId(v0);
        v0 = result;
        return v0;
    }

    public void MenuItemWrapperICS(android.view.ViewGroup p0) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getMenuInfo -> android.view.ContextMenu$ContextMenuInfo
        result = androidx.core.internal.view.SupportMenuItem.getMenuInfo(v0);
        v0 = result;
        return v0;
    }

    public void onNestedScrollAccepted(android.view.View p0, android.view.View p1, int p2) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getNumericModifiers -> int
        result = androidx.core.internal.view.SupportMenuItem.getNumericModifiers(v0);
        v0 = result;
        return v0;
    }

    public void onNestedScrollAccepted(android.view.View p0, android.view.View p1, int p2, int p3) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getNumericShortcut -> char
        result = androidx.core.internal.view.SupportMenuItem.getNumericShortcut(v0);
        v0 = result;
        return v0;
    }

    public void onStopNestedScroll(android.view.View p0) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getOrder -> int
        result = androidx.core.internal.view.SupportMenuItem.getOrder(v0);
        v0 = result;
        return v0;
    }

    public void onStopNestedScroll(android.view.View p0, int p1) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getSubMenu -> android.view.SubMenu
        result = androidx.core.internal.view.SupportMenuItem.getSubMenu(v0);
        v0 = result;
        // virtual: androidx.appcompat.view.menu.MenuItemWrapperICS.getSubMenuWrapper -> android.view.SubMenu
        result = androidx.appcompat.view.menu.MenuItemWrapperICS.getSubMenuWrapper(v1, v0);
        v0 = result;
        return v0;
    }

    public void MenuItemWrapperICS(java.lang.Object p0) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getTitle -> java.lang.CharSequence
        result = androidx.core.internal.view.SupportMenuItem.getTitle(v0);
        v0 = result;
        return v0;
    }

    public androidx.core.view.PointerIconCompat create(android.graphics.Bitmap p0, float p1, float p2) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getTitleCondensed -> java.lang.CharSequence
        result = androidx.core.internal.view.SupportMenuItem.getTitleCondensed(v0);
        v0 = result;
        return v0;
    }

    public java.lang.Object getPointerIcon() {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getTooltipText -> java.lang.CharSequence
        result = androidx.core.internal.view.SupportMenuItem.getTooltipText(v0);
        v0 = result;
        return v0;
    }

    public androidx.core.view.PointerIconCompat getSystemIcon(android.content.Context p0, int p1) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.hasSubMenu -> boolean
        result = androidx.core.internal.view.SupportMenuItem.hasSubMenu(v0);
        v0 = result;
        return v0;
    }

    public androidx.core.view.PointerIconCompat load(android.content.res.Resources p0, int p1) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.isActionViewExpanded -> boolean
        result = androidx.core.internal.view.SupportMenuItem.isActionViewExpanded(v0);
        v0 = result;
        return v0;
    }

    public void MenuItemWrapperICS() {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.isCheckable -> boolean
        result = androidx.core.internal.view.SupportMenuItem.isCheckable(v0);
        v0 = result;
        return v0;
    }

    public boolean isQuickScaleEnabled(android.view.ScaleGestureDetector p0) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.isChecked -> boolean
        result = androidx.core.internal.view.SupportMenuItem.isChecked(v0);
        v0 = result;
        return v0;
    }

    public boolean isQuickScaleEnabled(java.lang.Object p0) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.isEnabled -> boolean
        result = androidx.core.internal.view.SupportMenuItem.isEnabled(v0);
        v0 = result;
        return v0;
    }

    public void setQuickScaleEnabled(android.view.ScaleGestureDetector p0, boolean p1) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.isVisible -> boolean
        result = androidx.core.internal.view.SupportMenuItem.isVisible(v0);
        v0 = result;
        return v0;
    }

    public void setQuickScaleEnabled(java.lang.Object p0, boolean p1) {
        v2 = this;
        v3 = p0;
        v0 = v2.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        if (v3 == null) goto L_001e;
        // virtual: androidx.appcompat.view.menu.MenuItemWrapperICS.createActionProviderWrapper -> androidx.appcompat.view.menu.MenuItemWrapperICS$ActionProviderWrapper
        result = androidx.appcompat.view.menu.MenuItemWrapperICS.createActionProviderWrapper(v2, v3);
        v1 = result;
        goto L_0020;
        v1 = 0;
        // interface: androidx.core.internal.view.SupportMenuItem.setSupportActionProvider -> androidx.core.internal.view.SupportMenuItem
        result = androidx.core.internal.view.SupportMenuItem.setSupportActionProvider(v0, v1);
        return v2;
    }

    public int computeHorizontalScrollExtent() {
        v3 = this;
        v4 = v9;
        v0 = v3.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setActionView -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setActionView(v0, v4);
        v0 = v3.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getActionView -> android.view.View
        result = androidx.core.internal.view.SupportMenuItem.getActionView(v0);
        v0 = result;
        v1 = (v0 instanceof android.view.CollapsibleActionView) ? 1 : 0;
        if (v1 == null) goto L_0046;
        v1 = v3.mWrappedObject; // java.lang.Object
        v1 = (androidx.core.internal.view.SupportMenuItem) v0;
        v2 = new androidx.appcompat.view.menu.MenuItemWrapperICS$CollapsibleActionViewWrapper();
        v2 = /* new androidx.appcompat.view.menu.MenuItemWrapperICS$CollapsibleActionViewWrapper(v0); */ androidx.appcompat.view.menu.MenuItemWrapperICS$CollapsibleActionViewWrapper.<init>(v2, v0);
        // interface: androidx.core.internal.view.SupportMenuItem.setActionView -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setActionView(v1, v2);
        return v3;
    }

    public int computeHorizontalScrollOffset() {
        v1 = this;
        v2 = v7;
        v0 = (v2 instanceof android.view.CollapsibleActionView) ? 1 : 0;
        if (v0 == null) goto L_001c;
        v0 = new androidx.appcompat.view.menu.MenuItemWrapperICS$CollapsibleActionViewWrapper();
        v0 = /* new androidx.appcompat.view.menu.MenuItemWrapperICS$CollapsibleActionViewWrapper(v2); */ androidx.appcompat.view.menu.MenuItemWrapperICS$CollapsibleActionViewWrapper.<init>(v0, v2);
        v2 = v0;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setActionView -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setActionView(v0, v2);
        return v1;
    }

    public int computeHorizontalScrollRange() {
        v1 = this;
        v2 = v7;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setAlphabeticShortcut -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setAlphabeticShortcut(v0, v2);
        return v1;
    }

    public int computeVerticalScrollExtent() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setAlphabeticShortcut -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setAlphabeticShortcut(v0, v2, v3);
        return v1;
    }

    public int computeVerticalScrollOffset() {
        v1 = this;
        v2 = v7;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setCheckable -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setCheckable(v0, v2);
        return v1;
    }

    public int computeVerticalScrollRange() {
        v1 = this;
        v2 = v7;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setChecked -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setChecked(v0, v2);
        return v1;
    }

    public android.content.res.ColorStateList getSupportBackgroundTintList() {
        v1 = this;
        v2 = v7;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setContentDescription -> androidx.core.internal.view.SupportMenuItem
        result = androidx.core.internal.view.SupportMenuItem.setContentDescription(v0, v2);
        return v1;
    }

    public android.graphics.PorterDuff$Mode getSupportBackgroundTintMode() {
        v1 = this;
        v2 = v7;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setEnabled -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setEnabled(v0, v2);
        return v1;
    }

    public void setSupportBackgroundTintList(android.content.res.ColorStateList p0) {
        v6 = this;
        v7 = p0;
        v0 = v6.mSetExclusiveCheckableMethod; // java.lang.reflect.Method
        v1 = 0;
        v2 = 1;
        if (v0 != null) goto L_0042;
        v0 = v6.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v0);
        v0 = result;
        v3 = "setExclusiveCheckable";
        v4 = new java.lang.Class[v2];
        v5 = java.lang.Boolean.TYPE; // static java.lang.Class
        v0[v4] = v5;
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v0, v3, v4);
        v0 = result;
        v6.mSetExclusiveCheckableMethod = v0; // java.lang.reflect.Method
        v0 = v6.mSetExclusiveCheckableMethod; // java.lang.reflect.Method
        v3 = v6.mWrappedObject; // java.lang.Object
        v2 = new java.lang.Object[v2];
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v7);
        v4 = result;
        v0[v2] = v4;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v3, v2);
        goto L_0076;
        v0 = exception;
        v1 = "MenuItemWrapper";
        v2 = "Error while calling setExclusiveCheckable";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2, v0);
        return;
    }

    public void setSupportBackgroundTintMode(android.graphics.PorterDuff$Mode p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setIcon -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setIcon(v0, v2);
        return v1;
    }

    public void MenuItemWrapperICS() {
        v1 = this;
        v2 = v7;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setIcon -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setIcon(v0, v2);
        return v1;
    }

    public float getXVelocity(android.view.VelocityTracker p0, int p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setIconTintList -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setIconTintList(v0, v2);
        return v1;
    }

    public float getYVelocity(android.view.VelocityTracker p0, int p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setIconTintMode -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setIconTintMode(v0, v2);
        return v1;
    }

    public void MenuItemWrapperICS(androidx.core.view.OnApplyWindowInsetsListener p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setIntent -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setIntent(v0, v2);
        return v1;
    }

    public android.view.WindowInsets onApplyWindowInsets(android.view.View p0, android.view.WindowInsets p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setNumericShortcut -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setNumericShortcut(v0, v2);
        return v1;
    }

    public boolean onUnhandledKeyEvent(android.view.View p0, android.view.KeyEvent p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setNumericShortcut -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setNumericShortcut(v0, v2, v3);
        return v1;
    }

    public void MenuItemWrapperICS(androidx.core.view.ViewCompat$OnUnhandledKeyEventListenerCompat p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        if (v3 == null) goto L_0020;
        v1 = new androidx.appcompat.view.menu.MenuItemWrapperICS$OnActionExpandListenerWrapper();
        v1 = /* new androidx.appcompat.view.menu.MenuItemWrapperICS$OnActionExpandListenerWrapper(v2, v3); */ androidx.appcompat.view.menu.MenuItemWrapperICS$OnActionExpandListenerWrapper.<init>(v1, v2, v3);
        goto L_0022;
        v1 = 0;
        // interface: androidx.core.internal.view.SupportMenuItem.setOnActionExpandListener -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setOnActionExpandListener(v0, v1);
        return v2;
    }

    public boolean onUnhandledKeyEvent(android.view.View p0, android.view.KeyEvent p1) {
        v2 = this;
        v3 = p0;
        v0 = v2.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        if (v3 == null) goto L_0020;
        v1 = new androidx.appcompat.view.menu.MenuItemWrapperICS$OnMenuItemClickListenerWrapper();
        v1 = /* new androidx.appcompat.view.menu.MenuItemWrapperICS$OnMenuItemClickListenerWrapper(v2, v3); */ androidx.appcompat.view.menu.MenuItemWrapperICS$OnMenuItemClickListenerWrapper.<init>(v1, v2, v3);
        goto L_0022;
        v1 = 0;
        // interface: androidx.core.internal.view.SupportMenuItem.setOnMenuItemClickListener -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setOnMenuItemClickListener(v0, v1);
        return v2;
    }

    static {
        v1 = v7;
        v2 = v8;
        v3 = v9;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setShortcut -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setShortcut(v0, v2, v3);
        return v1;
    }

    public void MenuItemWrapperICS() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setShortcut -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setShortcut(v0, v2, v3, v4, v5);
        return v1;
    }

    public androidx.core.view.ViewCompat$UnhandledKeyEventManager at(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        androidx.core.internal.view.SupportMenuItem.setShowAsAction(v0, v2);
        return;
    }

    public boolean dispatch(android.view.View p0, android.view.KeyEvent p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setShowAsActionFlags -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setShowAsActionFlags(v0, v2);
        return v1;
    }

    public android.view.View dispatchInOrder(android.view.View p0, android.view.KeyEvent p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setTitle -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setTitle(v0, v2);
        return v1;
    }

    public android.util.SparseArray getCapturedKeys() {
        v1 = this;
        v2 = v7;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setTitle -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setTitle(v0, v2);
        return v1;
    }

    public boolean onUnhandledKeyEvent(android.view.View p0, android.view.KeyEvent p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setTitleCondensed -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setTitleCondensed(v0, v2);
        return v1;
    }

    public boolean preDispatch(android.view.KeyEvent p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setTooltipText -> androidx.core.internal.view.SupportMenuItem
        result = androidx.core.internal.view.SupportMenuItem.setTooltipText(v0, v2);
        return v1;
    }

    public void recalcViewsWithUnhandled() {
        v1 = this;
        v2 = v7;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setVisible -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setVisible(v0, v2);
        v0 = result;
        return v0;
    }

}
