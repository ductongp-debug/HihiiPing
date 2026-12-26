package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/BaseMenuPresenter;
public abstract class BaseMenuPresenter implements androidx.appcompat.view.menu.MenuPresenter {


    // --- Instance Fields ---
    private androidx.appcompat.view.menu.MenuPresenter$Callback mCallback;
    protected android.content.Context mContext;
    private int mId;
    protected android.view.LayoutInflater mInflater;
    private int mItemLayoutRes;
    protected androidx.appcompat.view.menu.MenuBuilder mMenu;
    private int mMenuLayoutRes;
    protected androidx.appcompat.view.menu.MenuView mMenuView;
    protected android.content.Context mSystemContext;
    protected android.view.LayoutInflater mSystemInflater;

    public void BaseMenuPresenter(android.content.Context p0, int p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v1.mSystemContext = v2; // android.content.Context
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v2);
        v0 = result;
        v1.mSystemInflater = v0; // android.view.LayoutInflater
        v1.mMenuLayoutRes = v3; // int
        v1.mItemLayoutRes = v4; // int
        return;
    }

    protected void removeItem(int p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v3);
        v0 = result;
        v0 = (android.view.ViewGroup) v0;
        if (v0 == null) goto L_0022;
        android.view.ViewGroup.removeView(v0, v3);
        v1 = v2.mMenuView; // androidx.appcompat.view.menu.MenuView
        v1 = (android.view.ViewGroup) v0;
        android.view.ViewGroup.addView(v1, v3, v4);
        return;
    }

    public abstract void setGroupCheckable(int p0, boolean p1, boolean p2);

    public void setGroupDividerEnabled(boolean p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = 0;
        return v0;
    }

    public void setGroupEnabled(int p0, boolean p1) {
        v3 = this;
        v4 = p0;
        v0 = v3.mSystemInflater; // android.view.LayoutInflater
        v1 = v3.mItemLayoutRes; // int
        v2 = 0;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v0, v1, v4, v2);
        v0 = result;
        v0 = (androidx.appcompat.view.menu.MenuView$ItemView) v0;
        return v0;
    }

    public void setGroupVisible(int p0, boolean p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        return v0;
    }

    protected void setQwertyMode(boolean p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        android.view.ViewGroup.removeViewAt(v2, v3);
        v0 = 1;
        return v0;
    }

    public int size() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public boolean collapseActionView() {
        v1 = this;
        v0 = v1.mCallback; // androidx.appcompat.view.menu.MenuPresenter$Callback
        return v0;
    }

    public boolean expandActionView() {
        v1 = this;
        v0 = v1.mId; // int
        return v0;
    }

    public android.view.View getActionView() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = (v4 instanceof androidx.appcompat.view.menu.MenuView$ItemView) ? 1 : 0;
        if (v0 == null) goto L_0020;
        v0 = v4;
        v0 = (androidx.appcompat.view.menu.MenuView$ItemView) v0;
        goto L_0028;
        // virtual: androidx.appcompat.view.menu.BaseMenuPresenter.createItemView -> androidx.appcompat.view.menu.MenuView$ItemView
        result = androidx.appcompat.view.menu.BaseMenuPresenter.createItemView(v2, v5);
        v0 = result;
        androidx.appcompat.view.menu.BaseMenuPresenter.bindItemView(v2, v3, v0);
        v1 = v0;
        v1 = (android.view.View) v0;
        return v1;
    }

    public int getAlphabeticModifiers() {
        v3 = this;
        v4 = v9;
        v0 = v3.mMenuView; // androidx.appcompat.view.menu.MenuView
        if (v0 != null) goto L_003c;
        v0 = v3.mSystemInflater; // android.view.LayoutInflater
        v1 = v3.mMenuLayoutRes; // int
        v2 = 0;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v0, v1, v4, v2);
        v0 = result;
        v0 = (androidx.appcompat.view.menu.MenuView) v0;
        v3.mMenuView = v0; // androidx.appcompat.view.menu.MenuView
        v1 = v3.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuView.initialize(v0, v1);
        v0 = 1;
        androidx.appcompat.view.menu.BaseMenuPresenter.updateMenuView(v3, v0);
        v0 = v3.mMenuView; // androidx.appcompat.view.menu.MenuView
        return v0;
    }

    public char getAlphabeticShortcut() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v1.mContext = v2; // android.content.Context
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v2);
        v0 = result;
        v1.mInflater = v0; // android.view.LayoutInflater
        v1.mMenu = v3; // androidx.appcompat.view.menu.MenuBuilder
        return;
    }

    public java.lang.CharSequence getContentDescription() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mCallback; // androidx.appcompat.view.menu.MenuPresenter$Callback
        if (v0 == null) goto L_001a;
        androidx.appcompat.view.menu.MenuPresenter$Callback.onCloseMenu(v0, v2, v3);
        return;
    }

    public int getGroupId() {
        v1 = this;
        v2 = v7;
        v0 = v1.mCallback; // androidx.appcompat.view.menu.MenuPresenter$Callback
        if (v0 == null) goto L_001a;
        // interface: androidx.appcompat.view.menu.MenuPresenter$Callback.onOpenSubMenu -> boolean
        result = androidx.appcompat.view.menu.MenuPresenter$Callback.onOpenSubMenu(v0, v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public android.graphics.drawable.Drawable getIcon() {
        v0 = this;
        v1 = v6;
        v0.mCallback = v1; // androidx.appcompat.view.menu.MenuPresenter$Callback
        return;
    }

    public android.content.res.ColorStateList getIconTintList() {
        v0 = this;
        v1 = v6;
        v0.mId = v1; // int
        return;
    }

    public android.graphics.PorterDuff$Mode getIconTintMode() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 1;
        return v0;
    }

    public android.content.Intent getIntent() {
        v10 = this;
        v11 = v16;
        v0 = v10.mMenuView; // androidx.appcompat.view.menu.MenuView
        v0 = (android.view.ViewGroup) v0;
        if (v0 != null) goto L_0016;
        return;
        v1 = 0;
        v2 = v10.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        if (v2 == null) goto L_00a8;
        androidx.appcompat.view.menu.MenuBuilder.flagActionItems(v2);
        v2 = v10.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getVisibleItems -> java.util.ArrayList
        result = androidx.appcompat.view.menu.MenuBuilder.getVisibleItems(v2);
        v2 = result;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v3 = result;
        v4 = 0;
        if (v4 >= v3) goto L_00a8;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v4);
        v5 = result;
        v5 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        // virtual: androidx.appcompat.view.menu.BaseMenuPresenter.shouldIncludeItem -> boolean
        result = androidx.appcompat.view.menu.BaseMenuPresenter.shouldIncludeItem(v10, v1, v5);
        v6 = result;
        if (v6 == null) goto L_00a2;
        // virtual: android.view.ViewGroup.getChildAt -> android.view.View
        result = android.view.ViewGroup.getChildAt(v0, v1);
        v6 = result;
        v7 = (v6 instanceof androidx.appcompat.view.menu.MenuView$ItemView) ? 1 : 0;
        if (v7 == null) goto L_0078;
        v7 = v6;
        v7 = (androidx.appcompat.view.menu.MenuView$ItemView) v0;
        // interface: androidx.appcompat.view.menu.MenuView$ItemView.getItemData -> androidx.appcompat.view.menu.MenuItemImpl
        result = androidx.appcompat.view.menu.MenuView$ItemView.getItemData(v7);
        v7 = result;
        goto L_007a;
        v7 = 0;
        // virtual: androidx.appcompat.view.menu.BaseMenuPresenter.getItemView -> android.view.View
        result = androidx.appcompat.view.menu.BaseMenuPresenter.getItemView(v10, v5, v6, v0);
        v8 = result;
        if (v5 == v7) goto L_0094;
        v9 = 0;
        android.view.View.setPressed(v8, v9);
        android.view.View.jumpDrawablesToCurrentState(v8);
        if (v8 == v6) goto L_009e;
        androidx.appcompat.view.menu.BaseMenuPresenter.addItemView(v10, v8, v1);
        v1 = v1 + 1;
        v4 = v4 + 1;
        goto L_003c;
        // virtual: android.view.ViewGroup.getChildCount -> int
        result = android.view.ViewGroup.getChildCount(v0);
        v2 = result;
        if (v1 >= v2) goto L_00c6;
        // virtual: androidx.appcompat.view.menu.BaseMenuPresenter.filterLeftoverView -> boolean
        result = androidx.appcompat.view.menu.BaseMenuPresenter.filterLeftoverView(v10, v0, v1);
        v2 = result;
        if (v2 != null) goto L_00a8;
        v1 = v1 + 1;
        goto L_00a8;
        return;
    }

}
