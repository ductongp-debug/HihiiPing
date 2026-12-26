package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/ListMenuPresenter;
public class ListMenuPresenter implements androidx.appcompat.view.menu.MenuPresenter, android.widget.AdapterView$OnItemClickListener {

    // --- Static Fields ---
    private static java.lang.String TAG;
    public static java.lang.String VIEWS_TAG;

    // --- Instance Fields ---
     androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter mAdapter;
    private androidx.appcompat.view.menu.MenuPresenter$Callback mCallback;
     android.content.Context mContext;
    private int mId;
     android.view.LayoutInflater mInflater;
     int mItemIndexOffset;
     int mItemLayoutRes;
     androidx.appcompat.view.menu.MenuBuilder mMenu;
     androidx.appcompat.view.menu.ExpandedMenuView mMenuView;
     int mThemeRes;

    static {
        v0 = "ListMenuPresenter";
        androidx.appcompat.view.menu.ListMenuPresenter.TAG = v0; // static java.lang.String
        v0 = "android:menu:list";
        androidx.appcompat.view.menu.ListMenuPresenter.VIEWS_TAG = v0; // static java.lang.String
        return;
    }

    public void ListMenuPresenter(int p0, int p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mItemLayoutRes = v1; // int
        v0.mThemeRes = v2; // int
        return;
    }

    public void ListMenuPresenter(android.content.Context p0, int p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new androidx.appcompat.view.menu.ListMenuPresenter(v3, v0); */ androidx.appcompat.view.menu.ListMenuPresenter.<init>(v1, v3, v0);
        v1.mContext = v2; // android.content.Context
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v2);
        v0 = result;
        v1.mInflater = v0; // android.view.LayoutInflater
        return;
    }

    public void ListMenuPresenter(androidx.core.provider.FontsContractCompat$4 p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = 0;
        return v0;
    }

    public void run() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        return v0;
    }

    public void ListMenuPresenter(androidx.core.provider.FontsContractCompat$4 p0) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void run() {
        v1 = this;
        v0 = v1.mAdapter; // androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter
        if (v0 != null) goto L_001a;
        v0 = new androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter();
        v0 = /* new androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter(v1); */ androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter.<init>(v0, v1);
        v1.mAdapter = v0; // androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter
        v0 = v1.mAdapter; // androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter
        return v0;
    }

    public void ListMenuPresenter(androidx.core.provider.FontsContractCompat$4 p0, int p1) {
        v1 = this;
        v0 = v1.mId; // int
        return v0;
    }

     void run() {
        v1 = this;
        v0 = v1.mItemIndexOffset; // int
        return v0;
    }

    public void ListMenuPresenter(androidx.core.provider.FontsContractCompat$4 p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mMenuView; // androidx.appcompat.view.menu.ExpandedMenuView
        if (v0 != null) goto L_0058;
        v0 = v3.mInflater; // android.view.LayoutInflater
        v1 = androidx.appcompat.R$layout.abc_expanded_menu_layout; // static int
        v2 = 0;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v0, v1, v4, v2);
        v0 = result;
        v0 = (androidx.appcompat.view.menu.ExpandedMenuView) v0;
        v3.mMenuView = v0; // androidx.appcompat.view.menu.ExpandedMenuView
        v0 = v3.mAdapter; // androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter
        if (v0 != null) goto L_0040;
        v0 = new androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter();
        v0 = /* new androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter(v3); */ androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter.<init>(v0, v3);
        v3.mAdapter = v0; // androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter
        v0 = v3.mMenuView; // androidx.appcompat.view.menu.ExpandedMenuView
        v1 = v3.mAdapter; // androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter
        androidx.appcompat.view.menu.ExpandedMenuView.setAdapter(v0, v1);
        v0 = v3.mMenuView; // androidx.appcompat.view.menu.ExpandedMenuView
        androidx.appcompat.view.menu.ExpandedMenuView.setOnItemClickListener(v0, v3);
        v0 = v3.mMenuView; // androidx.appcompat.view.menu.ExpandedMenuView
        return v0;
    }

    public void run() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mThemeRes; // int
        if (v0 == null) goto L_0034;
        v0 = new android.view.ContextThemeWrapper();
        v1 = v2.mThemeRes; // int
        v0 = /* new android.view.ContextThemeWrapper(v3, v1); */ android.view.ContextThemeWrapper.<init>(v0, v3, v1);
        v2.mContext = v0; // android.content.Context
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v0);
        v0 = result;
        v2.mInflater = v0; // android.view.LayoutInflater
        goto L_0054;
        v0 = v2.mContext; // android.content.Context
        if (v0 == null) goto L_0054;
        v2.mContext = v3; // android.content.Context
        v0 = v2.mInflater; // android.view.LayoutInflater
        if (v0 != null) goto L_0054;
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v3);
        v0 = result;
        v2.mInflater = v0; // android.view.LayoutInflater
        v2.mMenu = v4; // androidx.appcompat.view.menu.MenuBuilder
        v0 = v2.mAdapter; // androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter
        if (v0 == null) goto L_0066;
        androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter.notifyDataSetChanged(v0);
        return;
    }

    public void ListMenuPresenter(androidx.core.provider.FontsContractCompat$4 p0, android.graphics.Typeface p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mCallback; // androidx.appcompat.view.menu.MenuPresenter$Callback
        if (v0 == null) goto L_001a;
        androidx.appcompat.view.menu.MenuPresenter$Callback.onCloseMenu(v0, v2, v3);
        return;
    }

    public void run() {
        v3 = this;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v7 = v0;
        v0 = v3.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        v1 = v3.mAdapter; // androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter
        // virtual: androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter.getItem -> androidx.appcompat.view.menu.MenuItemImpl
        result = androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter.getItem(v1, v6);
        v1 = result;
        v2 = 0;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.performItemAction -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.performItemAction(v0, v1, v3, v2);
        return;
    }

    public void ListMenuPresenter(android.content.Context p0, androidx.core.provider.FontRequest p1, android.os.Handler p2, androidx.core.provider.FontsContractCompat$FontRequestCallback p3) {
        v1 = this;
        v2 = p0;
        v0 = v2;
        v0 = (android.os.Bundle) v0;
        androidx.appcompat.view.menu.ListMenuPresenter.restoreHierarchyState(v1, v0);
        return;
    }

    public void run() {
        v1 = this;
        v0 = v1.mMenuView; // androidx.appcompat.view.menu.ExpandedMenuView
        if (v0 != null) goto L_0010;
        v0 = 0;
        return v0;
        v0 = new android.os.Bundle();
        v0 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v0);
        androidx.appcompat.view.menu.ListMenuPresenter.saveHierarchyState(v1, v0);
        return v0;
    }

    public void ListMenuPresenter() {
        v2 = this;
        v3 = v8;
        // virtual: androidx.appcompat.view.menu.SubMenuBuilder.hasVisibleItems -> boolean
        result = androidx.appcompat.view.menu.SubMenuBuilder.hasVisibleItems(v3);
        v0 = result;
        if (v0 != null) goto L_0018;
        v0 = 0;
        return v0;
        v0 = new androidx.appcompat.view.menu.MenuDialogHelper();
        v0 = /* new androidx.appcompat.view.menu.MenuDialogHelper(v3); */ androidx.appcompat.view.menu.MenuDialogHelper.<init>(v0, v3);
        v1 = 0;
        androidx.appcompat.view.menu.MenuDialogHelper.show(v0, v1);
        v0 = v2.mCallback; // androidx.appcompat.view.menu.MenuPresenter$Callback
        if (v0 == null) goto L_0038;
        // interface: androidx.appcompat.view.menu.MenuPresenter$Callback.onOpenSubMenu -> boolean
        result = androidx.appcompat.view.menu.MenuPresenter$Callback.onOpenSubMenu(v0, v3);
        v0 = 1;
        return v0;
    }

    public int compare(java.lang.Object p0, java.lang.Object p1) {
        v2 = this;
        v3 = p0;
        v0 = "android:menu:list";
        // virtual: android.os.Bundle.getSparseParcelableArray -> android.util.SparseArray
        result = android.os.Bundle.getSparseParcelableArray(v3, v0);
        v0 = result;
        if (v0 == null) goto L_0024;
        v1 = v2.mMenuView; // androidx.appcompat.view.menu.ExpandedMenuView
        android.view.View.restoreHierarchyState(v1, v0);
        return;
    }

    public int compare(byte[] p0, byte[] p1) {
        v2 = this;
        v3 = p0;
        v0 = new android.util.SparseArray();
        v0 = /* new android.util.SparseArray(); */ android.util.SparseArray.<init>(v0);
        v1 = v2.mMenuView; // androidx.appcompat.view.menu.ExpandedMenuView
        if (v1 == null) goto L_0020;
        android.view.View.saveHierarchyState(v1, v0);
        v1 = "android:menu:list";
        android.os.Bundle.putSparseParcelableArray(v3, v1, v0);
        return;
    }

    static {
        v0 = v5;
        v1 = v6;
        v0.mCallback = v1; // androidx.appcompat.view.menu.MenuPresenter$Callback
        return;
    }

    public void ListMenuPresenter() {
        v0 = this;
        v1 = v6;
        v0.mId = v1; // int
        return;
    }

    public void ListMenuPresenter(int p0, androidx.core.provider.FontsContractCompat$FontInfo[] p1) {
        v1 = this;
        v2 = p0;
        v1.mItemIndexOffset = v2; // int
        v0 = v1.mMenuView; // androidx.appcompat.view.menu.ExpandedMenuView
        if (v0 == null) goto L_001c;
        v0 = 0;
        androidx.appcompat.view.menu.ListMenuPresenter.updateMenuView(v1, v0);
        return;
    }

    public androidx.core.provider.FontsContractCompat$FontInfo[] getFonts() {
        v1 = this;
        v2 = v7;
        v0 = v1.mAdapter; // androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter
        if (v0 == null) goto L_0016;
        androidx.appcompat.view.menu.ListMenuPresenter$MenuAdapter.notifyDataSetChanged(v0);
        return;
    }

}
