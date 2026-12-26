package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/BaseMenuWrapper;
 abstract class BaseMenuWrapper extends androidx.appcompat.view.menu.BaseWrapper {


    // --- Instance Fields ---
    final android.content.Context mContext;
    private java.util.Map mMenuItems;
    private java.util.Map mSubMenus;

     void BaseMenuWrapper(android.content.Context p0, java.lang.Object p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new androidx.appcompat.view.menu.BaseWrapper(v2); */ androidx.appcompat.view.menu.BaseWrapper.<init>(v0, v2);
        v0.mContext = v1; // android.content.Context
        return;
    }

    final android.view.MenuItem setCheckable(boolean p0) {
        v3 = this;
        v4 = p0;
        v0 = (v4 instanceof androidx.core.internal.view.SupportMenuItem) ? 1 : 0;
        if (v0 == null) goto L_0058;
        v0 = v4;
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        v1 = v3.mMenuItems; // java.util.Map
        if (v1 != null) goto L_002c;
        v1 = new androidx.collection.ArrayMap();
        v1 = /* new androidx.collection.ArrayMap(); */ androidx.collection.ArrayMap.<init>(v1);
        v3.mMenuItems = v1; // java.util.Map
        v1 = v3.mMenuItems; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v1, v4);
        v1 = result;
        v1 = (android.view.MenuItem) v0;
        if (v1 != null) goto L_0056;
        v2 = v3.mContext; // android.content.Context
        // static: androidx.appcompat.view.menu.MenuWrapperFactory.wrapSupportMenuItem -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuWrapperFactory.wrapSupportMenuItem(v2, v0);
        v1 = result;
        v2 = v3.mMenuItems; // java.util.Map
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v2, v0, v1);
        return v1;
        return v4;
    }

    final android.view.MenuItem setChecked(boolean p0) {
        v3 = this;
        v4 = p0;
        v0 = (v4 instanceof androidx.core.internal.view.SupportSubMenu) ? 1 : 0;
        if (v0 == null) goto L_0058;
        v0 = v4;
        v0 = (androidx.core.internal.view.SupportSubMenu) v0;
        v1 = v3.mSubMenus; // java.util.Map
        if (v1 != null) goto L_002c;
        v1 = new androidx.collection.ArrayMap();
        v1 = /* new androidx.collection.ArrayMap(); */ androidx.collection.ArrayMap.<init>(v1);
        v3.mSubMenus = v1; // java.util.Map
        v1 = v3.mSubMenus; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v1, v0);
        v1 = result;
        v1 = (android.view.SubMenu) v0;
        if (v1 != null) goto L_0056;
        v2 = v3.mContext; // android.content.Context
        // static: androidx.appcompat.view.menu.MenuWrapperFactory.wrapSupportSubMenu -> android.view.SubMenu
        result = androidx.appcompat.view.menu.MenuWrapperFactory.wrapSupportSubMenu(v2, v0);
        v1 = result;
        v2 = v3.mSubMenus; // java.util.Map
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v2, v0, v1);
        return v1;
        return v4;
    }

    final androidx.core.internal.view.SupportMenuItem setContentDescription(java.lang.CharSequence p0) {
        v1 = this;
        v0 = v1.mMenuItems; // java.util.Map
        if (v0 == null) goto L_0012;
        java.util.Map.clear(v0);
        v0 = v1.mSubMenus; // java.util.Map
        if (v0 == null) goto L_0020;
        java.util.Map.clear(v0);
        return;
    }

    final android.view.MenuItem setEnabled(boolean p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mMenuItems; // java.util.Map
        if (v0 != null) goto L_0012;
        return;
        // interface: java.util.Map.keySet -> java.util.Set
        result = java.util.Map.keySet(v0);
        v0 = result;
        // interface: java.util.Set.iterator -> java.util.Iterator
        result = java.util.Set.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_004e;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (android.view.MenuItem) v0;
        // interface: android.view.MenuItem.getGroupId -> int
        result = android.view.MenuItem.getGroupId(v1);
        v2 = result;
        if (v4 != v2) goto L_0022;
        java.util.Iterator.remove(v0);
        goto L_0022;
        return;
    }

    final android.view.MenuItem setIcon(int p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mMenuItems; // java.util.Map
        if (v0 != null) goto L_0012;
        return;
        // interface: java.util.Map.keySet -> java.util.Set
        result = java.util.Map.keySet(v0);
        v0 = result;
        // interface: java.util.Set.iterator -> java.util.Iterator
        result = java.util.Set.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_004c;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (android.view.MenuItem) v0;
        // interface: android.view.MenuItem.getItemId -> int
        result = android.view.MenuItem.getItemId(v1);
        v2 = result;
        if (v4 != v2) goto L_0022;
        java.util.Iterator.remove(v0);
        return;
    }

}
