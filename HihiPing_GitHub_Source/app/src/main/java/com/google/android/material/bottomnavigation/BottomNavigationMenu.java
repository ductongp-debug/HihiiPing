package com.google.android.material.bottomnavigation;

// Decompiled from: Lcom/google/android/material/bottomnavigation/BottomNavigationMenu;
public final class BottomNavigationMenu extends androidx.appcompat.view.menu.MenuBuilder {

    // --- Static Fields ---
    public static final int MAX_ITEM_COUNT;

    public void BottomNavigationMenu(android.content.Context p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new androidx.appcompat.view.menu.MenuBuilder(v1); */ androidx.appcompat.view.menu.MenuBuilder.<init>(v0, v1);
        return;
    }

    protected void method_38143() {
        v3 = this;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        v7 = v15;
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenu.size -> int
        result = com.google.android.material.bottomnavigation.BottomNavigationMenu.size(v3);
        v0 = result;
        v1 = 1;
        v0 += v1;
        v2 = 5;
        if (v0 > v2) goto L_0050;
        com.google.android.material.bottomnavigation.BottomNavigationMenu.stopDispatchingItemsChanged(v3);
        // super: androidx.appcompat.view.menu.MenuBuilder.addInternal -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuBuilder.addInternal(v3, v4, v5, v6, v7);
        v0 = result;
        v2 = (v0 instanceof androidx.appcompat.view.menu.MenuItemImpl) ? 1 : 0;
        if (v2 == null) goto L_0048;
        v2 = v0;
        v2 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        androidx.appcompat.view.menu.MenuItemImpl.setExclusiveCheckable(v2, v1);
        com.google.android.material.bottomnavigation.BottomNavigationMenu.startDispatchingItemsChanged(v3);
        return v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Maximum number of items supported by BottomNavigationView is 5. Limit can be checked with BottomNavigationView#getMaxItemCount()";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_38144() {
        v2 = this;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "BottomNavigationView does not support submenus";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

}
