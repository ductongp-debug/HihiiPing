package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/MenuPopup;
 abstract class MenuPopup implements androidx.appcompat.view.menu.ShowableListMenu, androidx.appcompat.view.menu.MenuPresenter, android.widget.AdapterView$OnItemClickListener {


    // --- Instance Fields ---
    private android.graphics.Rect mEpicenterBounds;

     void MenuPopup() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    protected static int measureIndividualMenuWidth(android.widget.ListAdapter p0, android.view.ViewGroup p1, android.content.Context p2, int p3) {
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v12 = p3;
        v0 = 0;
        v1 = 0;
        v2 = 0;
        v3 = 0;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v3, v3);
        v4 = result;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v3, v3);
        v3 = result;
        // interface: android.widget.ListAdapter.getCount -> int
        result = android.widget.ListAdapter.getCount(v9);
        v5 = result;
        v6 = 0;
        if (v6 >= v5) goto L_007e;
        // interface: android.widget.ListAdapter.getItemViewType -> int
        result = android.widget.ListAdapter.getItemViewType(v9, v6);
        v7 = result;
        if (v7 == v2) goto L_0046;
        v2 = v7;
        v1 = 0;
        if (v10 != null) goto L_0056;
        v8 = new android.widget.FrameLayout();
        v8 = /* new android.widget.FrameLayout(v11); */ android.widget.FrameLayout.<init>(v8, v11);
        v10 = v8;
        // interface: android.widget.ListAdapter.getView -> android.view.View
        result = android.widget.ListAdapter.getView(v9, v6, v1, v10);
        v1 = result;
        android.view.View.measure(v1, v4, v3);
        // virtual: android.view.View.getMeasuredWidth -> int
        result = android.view.View.getMeasuredWidth(v1);
        v8 = result;
        if (v8 < v12) goto L_0072;
        return v12;
        if (v8 <= v0) goto L_0078;
        v0 = v8;
        v6 = v6 + 1;
        goto L_0032;
        return v0;
    }

    protected static boolean shouldPreserveIconSpacing(androidx.appcompat.view.menu.MenuBuilder p0) {
        v5 = p0;
        v0 = 0;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.size -> int
        result = androidx.appcompat.view.menu.MenuBuilder.size(v5);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_003e;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getItem -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuBuilder.getItem(v5, v2);
        v3 = result;
        // interface: android.view.MenuItem.isVisible -> boolean
        result = android.view.MenuItem.isVisible(v3);
        v4 = result;
        if (v4 == null) goto L_0038;
        // interface: android.view.MenuItem.getIcon -> android.graphics.drawable.Drawable
        result = android.view.MenuItem.getIcon(v3);
        v4 = result;
        if (v4 == null) goto L_0038;
        v0 = 1;
        goto L_003e;
        v2 = v2 + 1;
        goto L_0010;
        return v0;
    }

    protected static androidx.appcompat.view.menu.MenuAdapter toMenuAdapter(android.widget.ListAdapter p0) {
        v1 = p0;
        v0 = (v1 instanceof android.widget.HeaderViewListAdapter) ? 1 : 0;
        if (v0 == null) goto L_0020;
        v0 = v1;
        v0 = (android.widget.HeaderViewListAdapter) v0;
        // virtual: android.widget.HeaderViewListAdapter.getWrappedAdapter -> android.widget.ListAdapter
        result = android.widget.HeaderViewListAdapter.getWrappedAdapter(v0);
        v0 = result;
        v0 = (androidx.appcompat.view.menu.MenuAdapter) v0;
        return v0;
        v0 = v1;
        v0 = (androidx.appcompat.view.menu.MenuAdapter) v0;
        return v0;
    }

    public abstract boolean restoreDefaultFocus(android.view.View p0);

    protected void setAccessibilityDelegate(android.view.View p0, androidx.core.view.AccessibilityDelegateCompat p1) {
        v1 = this;
        v0 = 1;
        return v0;
    }

    public void setAccessibilityLiveRegion(android.view.View p0, int p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        return v0;
    }

    public void setAlpha(android.view.View p0, float p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        return v0;
    }

    public void setAutofillHints(android.view.View p0, java.lang.String[] p1) {
        v1 = this;
        v0 = v1.mEpicenterBounds; // android.graphics.Rect
        return v0;
    }

    public void setBackground(android.view.View p0, android.graphics.drawable.Drawable p1) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void setBackgroundTintMode(android.view.View p0, android.graphics.PorterDuff$Mode p1) {
        v2 = this;
        v3 = p0;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "MenuPopups manage their own views";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void setChildrenDrawingOrderEnabled(android.view.ViewGroup p0, boolean p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        return;
    }

    public void setFitsSystemWindows(android.view.View p0, boolean p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = v17;
        v9 = v0;
        // virtual: android.widget.AdapterView.getAdapter -> android.widget.Adapter
        result = android.widget.AdapterView.getAdapter(v6);
        v0 = result;
        v0 = (android.widget.ListAdapter) v0;
        // static: androidx.appcompat.view.menu.MenuPopup.toMenuAdapter -> androidx.appcompat.view.menu.MenuAdapter
        result = androidx.appcompat.view.menu.MenuPopup.toMenuAdapter(v0);
        v1 = result;
        v2 = v1.mAdapterMenu; // androidx.appcompat.view.menu.MenuBuilder
        // interface: android.widget.ListAdapter.getItem -> java.lang.Object
        result = android.widget.ListAdapter.getItem(v0, v8);
        v3 = result;
        v3 = (android.view.MenuItem) v0;
        // virtual: androidx.appcompat.view.menu.MenuPopup.closeMenuOnSubMenuOpened -> boolean
        result = androidx.appcompat.view.menu.MenuPopup.closeMenuOnSubMenuOpened(v5);
        v4 = result;
        if (v4 == null) goto L_0048;
        v4 = 0;
        goto L_004a;
        v4 = 4;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.performItemAction -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.performItemAction(v2, v3, v5, v4);
        return;
    }

    public abstract void setFocusedByDefault(android.view.View p0, boolean p1);

    public void setImportantForAccessibility(android.view.View p0, int p1) {
        v0 = this;
        v1 = p0;
        v0.mEpicenterBounds = v1; // android.graphics.Rect
        return;
    }

    public abstract void setImportantForAutofill(android.view.View p0, int p1);

    public abstract void setKeyboardNavigationCluster(android.view.View p0, boolean p1);

    public abstract void setLabelFor(android.view.View p0, int p1);

    public abstract void setLayerPaint(android.view.View p0, android.graphics.Paint p1);

    public abstract void setLayerType(android.view.View p0, int p1, android.graphics.Paint p2);

    public abstract void setLayoutDirection(android.view.View p0, int p1);

}
