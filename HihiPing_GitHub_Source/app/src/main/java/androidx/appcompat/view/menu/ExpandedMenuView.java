package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/ExpandedMenuView;
public final class ExpandedMenuView extends android.widget.ListView implements androidx.appcompat.view.menu.MenuBuilder$ItemInvoker, androidx.appcompat.view.menu.MenuView, android.widget.AdapterView$OnItemClickListener {

    // --- Static Fields ---
    private static final int[] TINT_ATTRS;

    // --- Instance Fields ---
    private int mAnimations;
    private androidx.appcompat.view.menu.MenuBuilder mMenu;

    static {
        v0 = 2;
        v0 = new int[v0];
        // fill-array-data v0
        androidx.appcompat.view.menu.ExpandedMenuView.TINT_ATTRS = v0; // static int[]
        return;
        v0 = v0;
        v0 = v0;
        v0 = v0 % 257;
        goto L_0222;
    }

    public void ExpandedMenuView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 16842868;
        v1 = /* new androidx.appcompat.view.menu.ExpandedMenuView(v2, v3, v0); */ androidx.appcompat.view.menu.ExpandedMenuView.<init>(v1, v2, v3, v0);
        return;
    }

    public void ExpandedMenuView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v3 = /* new android.widget.ListView(v4, v5); */ android.widget.ListView.<init>(v3, v4, v5);
        androidx.appcompat.view.menu.ExpandedMenuView.setOnItemClickListener(v3, v3);
        v0 = androidx.appcompat.view.menu.ExpandedMenuView.TINT_ATTRS; // static int[]
        v1 = 0;
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v4, v5, v0, v6, v1);
        v0 = result;
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v1);
        v2 = result;
        if (v2 == null) goto L_0044;
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v0, v1);
        v1 = result;
        androidx.appcompat.view.menu.ExpandedMenuView.setBackgroundDrawable(v3, v1);
        v1 = 1;
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v1);
        v2 = result;
        if (v2 == null) goto L_0060;
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v0, v1);
        v1 = result;
        androidx.appcompat.view.menu.ExpandedMenuView.setDivider(v3, v1);
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        return;
    }

    public java.lang.String toLanguageTags() {
        v1 = this;
        v0 = v1.mAnimations; // int
        return v0;
    }

    public java.lang.String toString() {
        v0 = this;
        v1 = v6;
        v0.mMenu = v1; // androidx.appcompat.view.menu.MenuBuilder
        return;
    }

    static {
        v2 = v7;
        v3 = v8;
        v0 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = 0;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.performItemAction -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.performItemAction(v0, v3, v1);
        v0 = result;
        return v0;
    }

    protected void ExpandedMenuView() {
        v1 = this;
        android.widget.ListView.onDetachedFromWindow(v1);
        v0 = 0;
        androidx.appcompat.view.menu.ExpandedMenuView.setChildrenDrawingCacheEnabled(v1, v0);
        return;
    }

    public androidx.core.os.LocaleListCompat create(java.util.Locale[] p0) {
        v1 = this;
        v2 = p0;
        v3 = v12;
        v4 = v13;
        v5 = v0;
        // virtual: androidx.appcompat.view.menu.ExpandedMenuView.getAdapter -> android.widget.ListAdapter
        result = androidx.appcompat.view.menu.ExpandedMenuView.getAdapter(v1);
        v0 = result;
        // interface: android.widget.ListAdapter.getItem -> java.lang.Object
        result = android.widget.ListAdapter.getItem(v0, v4);
        v0 = result;
        v0 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        // virtual: androidx.appcompat.view.menu.ExpandedMenuView.invokeItem -> boolean
        result = androidx.appcompat.view.menu.ExpandedMenuView.invokeItem(v1, v0);
        return;
    }

}
