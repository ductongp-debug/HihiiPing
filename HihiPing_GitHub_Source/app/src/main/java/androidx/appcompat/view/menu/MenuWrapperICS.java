package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/MenuWrapperICS;
 class MenuWrapperICS extends androidx.appcompat.view.menu.BaseMenuWrapper implements android.view.Menu {


     void MenuWrapperICS(android.content.Context p0, androidx.core.internal.view.SupportMenu p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new androidx.appcompat.view.menu.BaseMenuWrapper(v1, v2); */ androidx.appcompat.view.menu.BaseMenuWrapper.<init>(v0, v1, v2);
        return;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat yBy(float p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        // interface: androidx.core.internal.view.SupportMenu.add -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenu.add(v0, v2);
        v0 = result;
        // virtual: androidx.appcompat.view.menu.MenuWrapperICS.getMenuItemWrapper -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuWrapperICS.getMenuItemWrapper(v1, v0);
        v0 = result;
        return v0;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat z(float p0) {
        v1 = this;
        v2 = p0;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        // interface: androidx.core.internal.view.SupportMenu.add -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenu.add(v0, v2, v3, v4, v5);
        v0 = result;
        // virtual: androidx.appcompat.view.menu.MenuWrapperICS.getMenuItemWrapper -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuWrapperICS.getMenuItemWrapper(v1, v0);
        v0 = result;
        return v0;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat zBy(float p0) {
        v1 = this;
        v2 = p0;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        // interface: androidx.core.internal.view.SupportMenu.add -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenu.add(v0, v2, v3, v4, v5);
        v0 = result;
        // virtual: androidx.appcompat.view.menu.MenuWrapperICS.getMenuItemWrapper -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuWrapperICS.getMenuItemWrapper(v1, v0);
        v0 = result;
        return v0;
    }

    public void onAnimationCancel(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        // interface: androidx.core.internal.view.SupportMenu.add -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenu.add(v0, v2);
        v0 = result;
        // virtual: androidx.appcompat.view.menu.MenuWrapperICS.getMenuItemWrapper -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuWrapperICS.getMenuItemWrapper(v1, v0);
        v0 = result;
        return v0;
    }

    public void onAnimationEnd(android.view.View p0) {
        v12 = this;
        v13 = p0;
        v14 = v26;
        v15 = v27;
        v16 = v28;
        v17 = v29;
        v18 = v30;
        v19 = v31;
        v20 = v32;
        v0 = v12;
        v1 = v20;
        v2 = 0;
        if (v1 == null) goto L_0036;
        v3 = v1.length;
        v2 = new android.view.MenuItem[v3];
        v3 = v0.mWrappedObject; // java.lang.Object
        v3 = (androidx.core.internal.view.SupportMenu) v0;
        v4 = v13;
        v5 = v14;
        v6 = v15;
        v7 = v16;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        v11 = v2;
        result = androidx.core.internal.view.SupportMenu.addIntentOptions(v3, v4, v5, v6, v7, v8, v9, v10, v11); // int
        v3 = result;
        if (v2 == null) goto L_0080;
        v4 = 0;
        v5 = v2.length;
        if (v4 >= v5) goto L_0080;
        v6 = v0[v2];
        // virtual: androidx.appcompat.view.menu.MenuWrapperICS.getMenuItemWrapper -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuWrapperICS.getMenuItemWrapper(v12, v6);
        v6 = result;
        v0[v1] = v6;
        v4 = v4 + 1;
        goto L_0066;
        return v3;
    }

    public void onAnimationStart(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        // interface: androidx.core.internal.view.SupportMenu.addSubMenu -> android.view.SubMenu
        result = androidx.core.internal.view.SupportMenu.addSubMenu(v0, v2);
        v0 = result;
        // virtual: androidx.appcompat.view.menu.MenuWrapperICS.getSubMenuWrapper -> android.view.SubMenu
        result = androidx.appcompat.view.menu.MenuWrapperICS.getSubMenuWrapper(v1, v0);
        v0 = result;
        return v0;
    }

    public void MenuWrapperICS() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        // interface: androidx.core.internal.view.SupportMenu.addSubMenu -> android.view.SubMenu
        result = androidx.core.internal.view.SupportMenu.addSubMenu(v0, v2, v3, v4, v5);
        v0 = result;
        // virtual: androidx.appcompat.view.menu.MenuWrapperICS.getSubMenuWrapper -> android.view.SubMenu
        result = androidx.appcompat.view.menu.MenuWrapperICS.getSubMenuWrapper(v1, v0);
        v0 = result;
        return v0;
    }

    public void onAnimationCancel(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        // interface: androidx.core.internal.view.SupportMenu.addSubMenu -> android.view.SubMenu
        result = androidx.core.internal.view.SupportMenu.addSubMenu(v0, v2, v3, v4, v5);
        v0 = result;
        // virtual: androidx.appcompat.view.menu.MenuWrapperICS.getSubMenuWrapper -> android.view.SubMenu
        result = androidx.appcompat.view.menu.MenuWrapperICS.getSubMenuWrapper(v1, v0);
        v0 = result;
        return v0;
    }

    public void onAnimationEnd(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        // interface: androidx.core.internal.view.SupportMenu.addSubMenu -> android.view.SubMenu
        result = androidx.core.internal.view.SupportMenu.addSubMenu(v0, v2);
        v0 = result;
        // virtual: androidx.appcompat.view.menu.MenuWrapperICS.getSubMenuWrapper -> android.view.SubMenu
        result = androidx.appcompat.view.menu.MenuWrapperICS.getSubMenuWrapper(v1, v0);
        v0 = result;
        return v0;
    }

    public void onAnimationStart(android.view.View p0) {
        v1 = this;
        androidx.appcompat.view.menu.MenuWrapperICS.internalClear(v1);
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        androidx.core.internal.view.SupportMenu.clear(v0);
        return;
    }

    public void onAnimationUpdate(android.view.View p0) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        androidx.core.internal.view.SupportMenu.close(v0);
        return;
    }

    public void MenuWrapperICS() {
        v1 = this;
        v2 = v7;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        // interface: androidx.core.internal.view.SupportMenu.findItem -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenu.findItem(v0, v2);
        v0 = result;
        // virtual: androidx.appcompat.view.menu.MenuWrapperICS.getMenuItemWrapper -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuWrapperICS.getMenuItemWrapper(v1, v0);
        v0 = result;
        return v0;
    }

    public android.view.View requireViewById(android.view.Window p0, int p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        // interface: androidx.core.internal.view.SupportMenu.getItem -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenu.getItem(v0, v2);
        v0 = result;
        // virtual: androidx.appcompat.view.menu.MenuWrapperICS.getMenuItemWrapper -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuWrapperICS.getMenuItemWrapper(v1, v0);
        v0 = result;
        return v0;
    }

    public androidx.core.view.WindowInsetsCompat consumeDisplayCutout() {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        // interface: androidx.core.internal.view.SupportMenu.hasVisibleItems -> boolean
        result = androidx.core.internal.view.SupportMenu.hasVisibleItems(v0);
        v0 = result;
        return v0;
    }

    public androidx.core.view.DisplayCutoutCompat getDisplayCutout() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        // interface: androidx.core.internal.view.SupportMenu.isShortcutKey -> boolean
        result = androidx.core.internal.view.SupportMenu.isShortcutKey(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public int getStableInsetBottom() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        // interface: androidx.core.internal.view.SupportMenu.performIdentifierAction -> boolean
        result = androidx.core.internal.view.SupportMenu.performIdentifierAction(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public int getStableInsetLeft() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        // interface: androidx.core.internal.view.SupportMenu.performShortcut -> boolean
        result = androidx.core.internal.view.SupportMenu.performShortcut(v0, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public int getStableInsetRight() {
        v1 = this;
        v2 = v7;
        androidx.appcompat.view.menu.MenuWrapperICS.internalRemoveGroup(v1, v2);
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        androidx.core.internal.view.SupportMenu.removeGroup(v0, v2);
        return;
    }

    public int getStableInsetTop() {
        v1 = this;
        v2 = v7;
        androidx.appcompat.view.menu.MenuWrapperICS.internalRemoveItem(v1, v2);
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        androidx.core.internal.view.SupportMenu.removeItem(v0, v2);
        return;
    }

    public int getSystemWindowInsetBottom() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        androidx.core.internal.view.SupportMenu.setGroupCheckable(v0, v2, v3, v4);
        return;
    }

    public int getSystemWindowInsetLeft() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        androidx.core.internal.view.SupportMenu.setGroupEnabled(v0, v2, v3);
        return;
    }

    public int getSystemWindowInsetRight() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        androidx.core.internal.view.SupportMenu.setGroupVisible(v0, v2, v3);
        return;
    }

    public int getSystemWindowInsetTop() {
        v1 = this;
        v2 = v7;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        androidx.core.internal.view.SupportMenu.setQwertyMode(v0, v2);
        return;
    }

    public boolean hasInsets() {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        // interface: androidx.core.internal.view.SupportMenu.size -> int
        result = androidx.core.internal.view.SupportMenu.size(v0);
        v0 = result;
        return v0;
    }

}
