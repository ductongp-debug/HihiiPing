package com.google.android.material.internal;

// Decompiled from: Lcom/google/android/material/internal/NavigationSubMenu;
public class NavigationSubMenu extends androidx.appcompat.view.menu.SubMenuBuilder {


    public void NavigationSubMenu(android.content.Context p0, com.google.android.material.internal.NavigationMenu p1, androidx.appcompat.view.menu.MenuItemImpl p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = /* new androidx.appcompat.view.menu.SubMenuBuilder(v1, v2, v3); */ androidx.appcompat.view.menu.SubMenuBuilder.<init>(v0, v1, v2, v3);
        return;
    }

    public void method_41136() {
        v1 = this;
        v2 = v7;
        androidx.appcompat.view.menu.SubMenuBuilder.onItemsChanged(v1, v2);
        // virtual: com.google.android.material.internal.NavigationSubMenu.getParentMenu -> android.view.Menu
        result = com.google.android.material.internal.NavigationSubMenu.getParentMenu(v1);
        v0 = result;
        v0 = (androidx.appcompat.view.menu.MenuBuilder) v0;
        androidx.appcompat.view.menu.MenuBuilder.onItemsChanged(v0, v2);
        return;
    }

}
