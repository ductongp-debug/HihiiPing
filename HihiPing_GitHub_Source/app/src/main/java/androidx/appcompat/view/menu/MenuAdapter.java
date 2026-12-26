package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/MenuAdapter;
public class MenuAdapter extends android.widget.BaseAdapter {


    // --- Instance Fields ---
     androidx.appcompat.view.menu.MenuBuilder mAdapterMenu;
    private int mExpandedIndex;
    private boolean mForceShowIcon;
    private final android.view.LayoutInflater mInflater;
    private final int mItemLayoutRes;
    private final boolean mOverflowOnly;

    public void MenuAdapter(androidx.appcompat.view.menu.MenuBuilder p0, android.view.LayoutInflater p1, boolean p2, int p3) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v1 = /* new android.widget.BaseAdapter(); */ android.widget.BaseAdapter.<init>(v1);
        v0 = -1;
        v1.mExpandedIndex = v0; // int
        v1.mOverflowOnly = v4; // boolean
        v1.mInflater = v3; // android.view.LayoutInflater
        v1.mAdapterMenu = v2; // androidx.appcompat.view.menu.MenuBuilder
        v1.mItemLayoutRes = v5; // int
        androidx.appcompat.view.menu.MenuAdapter.findExpandedIndex(v1);
        return;
    }

     android.content.pm.ProviderInfo getProvider(android.content.pm.PackageManager p0, androidx.core.provider.FontRequest p1, android.content.res.Resources p2) {
        v5 = this;
        v0 = v5.mAdapterMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getExpandedItem -> androidx.appcompat.view.menu.MenuItemImpl
        result = androidx.appcompat.view.menu.MenuBuilder.getExpandedItem(v0);
        v0 = result;
        if (v0 == null) goto L_004a;
        v1 = v5.mAdapterMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getNonActionItems -> java.util.ArrayList
        result = androidx.appcompat.view.menu.MenuBuilder.getNonActionItems(v1);
        v1 = result;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_004a;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v1, v3);
        v4 = result;
        v4 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        if (v4 != v0) goto L_0044;
        v5.mExpandedIndex = v3; // int
        return;
        v3 = v3 + 1;
        goto L_002a;
        v1 = -1;
        v5.mExpandedIndex = v1; // int
        return;
    }

    public java.util.Map prepareFontData(android.content.Context p0, androidx.core.provider.FontsContractCompat$FontInfo[] p1, android.os.CancellationSignal p2) {
        v1 = this;
        v0 = v1.mAdapterMenu; // androidx.appcompat.view.menu.MenuBuilder
        return v0;
    }

    public void requestFont(android.content.Context p0, androidx.core.provider.FontRequest p1, androidx.core.provider.FontsContractCompat$FontRequestCallback p2, android.os.Handler p3) {
        v2 = this;
        v0 = v2.mOverflowOnly; // boolean
        if (v0 == null) goto L_001a;
        v0 = v2.mAdapterMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getNonActionItems -> java.util.ArrayList
        result = androidx.appcompat.view.menu.MenuBuilder.getNonActionItems(v0);
        v0 = result;
        goto L_0026;
        v0 = v2.mAdapterMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getVisibleItems -> java.util.ArrayList
        result = androidx.appcompat.view.menu.MenuBuilder.getVisibleItems(v0);
        v0 = result;
        v1 = v2.mExpandedIndex; // int
        if (v1 >= 0) goto L_0038;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v1 = result;
        return v1;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v1 = result;
        v1 = v1 + -1;
        return v1;
    }

    public void resetCache() {
        v1 = this;
        v0 = v1.mForceShowIcon; // boolean
        return v0;
    }

    public void MenuAdapter(androidx.core.provider.SelfDestructiveThread p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mOverflowOnly; // boolean
        if (v0 == null) goto L_001e;
        v0 = v2.mAdapterMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getNonActionItems -> java.util.ArrayList
        result = androidx.appcompat.view.menu.MenuBuilder.getNonActionItems(v0);
        v0 = result;
        goto L_002a;
        v0 = v2.mAdapterMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getVisibleItems -> java.util.ArrayList
        result = androidx.appcompat.view.menu.MenuBuilder.getVisibleItems(v0);
        v0 = result;
        v1 = v2.mExpandedIndex; // int
        if (v1 < 0) goto L_003a;
        if (v3 < v1) goto L_003a;
        v3 = v3 + 1;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v3);
        v1 = result;
        v1 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        return v1;
    }

    public boolean handleMessage(android.os.Message p0) {
        v0 = this;
        v1 = p0;
        // virtual: androidx.appcompat.view.menu.MenuAdapter.getItem -> androidx.appcompat.view.menu.MenuItemImpl
        result = androidx.appcompat.view.menu.MenuAdapter.getItem(v0, v1);
        v1 = result;
        return v1;
    }

    public void MenuAdapter(androidx.core.provider.SelfDestructiveThread$2 p0, java.lang.Object p1) {
        v2 = this;
        v3 = p0;
        v0 = (long) v3;
        return v0;
    }

    public void run() {
        v6 = this;
        v7 = v14;
        v8 = v15;
        v9 = v16;
        v0 = 0;
        if (v8 != null) goto L_0026;
        v1 = v6.mInflater; // android.view.LayoutInflater
        v2 = v6.mItemLayoutRes; // int
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v1, v2, v9, v0);
        v8 = result;
        // virtual: androidx.appcompat.view.menu.MenuAdapter.getItem -> androidx.appcompat.view.menu.MenuItemImpl
        result = androidx.appcompat.view.menu.MenuAdapter.getItem(v6, v7);
        v1 = result;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getGroupId -> int
        result = androidx.appcompat.view.menu.MenuItemImpl.getGroupId(v1);
        v1 = result;
        v2 = v7 + -1;
        if (v2 < 0) goto L_0054;
        v2 = v7 + -1;
        // virtual: androidx.appcompat.view.menu.MenuAdapter.getItem -> androidx.appcompat.view.menu.MenuItemImpl
        result = androidx.appcompat.view.menu.MenuAdapter.getItem(v6, v2);
        v2 = result;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getGroupId -> int
        result = androidx.appcompat.view.menu.MenuItemImpl.getGroupId(v2);
        v2 = result;
        goto L_0056;
        v2 = v1;
        v3 = v8;
        v3 = (androidx.appcompat.view.menu.ListMenuItemView) v0;
        v4 = v6.mAdapterMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.isGroupDividerEnabled -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.isGroupDividerEnabled(v4);
        v4 = result;
        v5 = 1;
        if (v4 == null) goto L_0076;
        if (v1 == v2) goto L_0076;
        v4 = 1;
        goto L_0078;
        v4 = 0;
        androidx.appcompat.view.menu.ListMenuItemView.setGroupDividerEnabled(v3, v4);
        v3 = v8;
        v3 = (androidx.appcompat.view.menu.MenuView$ItemView) v0;
        v4 = v6.mForceShowIcon; // boolean
        if (v4 == null) goto L_0098;
        v4 = v8;
        v4 = (androidx.appcompat.view.menu.ListMenuItemView) v0;
        androidx.appcompat.view.menu.ListMenuItemView.setForceShowIcon(v4, v5);
        // virtual: androidx.appcompat.view.menu.MenuAdapter.getItem -> androidx.appcompat.view.menu.MenuItemImpl
        result = androidx.appcompat.view.menu.MenuAdapter.getItem(v6, v7);
        v4 = result;
        androidx.appcompat.view.menu.MenuView$ItemView.initialize(v3, v4, v0);
        return v8;
    }

    public void MenuAdapter(androidx.core.provider.SelfDestructiveThread p0, java.util.concurrent.Callable p1, android.os.Handler p2, androidx.core.provider.SelfDestructiveThread$ReplyCallback p3) {
        v0 = this;
        androidx.appcompat.view.menu.MenuAdapter.findExpandedIndex(v0);
        android.widget.BaseAdapter.notifyDataSetChanged(v0);
        return;
    }

    public void run() {
        v0 = this;
        v1 = v6;
        v0.mForceShowIcon = v1; // boolean
        return;
    }

}
