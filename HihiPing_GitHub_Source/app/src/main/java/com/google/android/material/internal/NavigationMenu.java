package com.google.android.material.internal;

// Decompiled from: Lcom/google/android/material/internal/NavigationMenu;
public class NavigationMenu extends androidx.appcompat.view.menu.MenuBuilder {


    public void NavigationMenu(android.content.Context p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new androidx.appcompat.view.menu.MenuBuilder(v1); */ androidx.appcompat.view.menu.MenuBuilder.<init>(v0, v1);
        return;
    }

    public void method_40885() {
        v3 = this;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        v7 = v15;
        // virtual: com.google.android.material.internal.NavigationMenu.addInternal -> android.view.MenuItem
        result = com.google.android.material.internal.NavigationMenu.addInternal(v3, v4, v5, v6, v7);
        v0 = result;
        v0 = (androidx.appcompat.view.menu.MenuItemImpl) v0;
        v1 = new com.google.android.material.internal.NavigationSubMenu();
        // virtual: com.google.android.material.internal.NavigationMenu.getContext -> android.content.Context
        result = com.google.android.material.internal.NavigationMenu.getContext(v3);
        v2 = result;
        v1 = /* new com.google.android.material.internal.NavigationSubMenu(v2, v3, v0); */ com.google.android.material.internal.NavigationSubMenu.<init>(v1, v2, v3, v0);
        androidx.appcompat.view.menu.MenuItemImpl.setSubMenu(v0, v1);
        return v1;
    }

}
