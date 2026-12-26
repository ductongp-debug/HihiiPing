package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/SubMenuWrapperICS;
 class SubMenuWrapperICS extends androidx.appcompat.view.menu.MenuWrapperICS implements android.view.SubMenu {


     void SubMenuWrapperICS(android.content.Context p0, androidx.core.internal.view.SupportSubMenu p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new androidx.appcompat.view.menu.MenuWrapperICS(v1, v2); */ androidx.appcompat.view.menu.MenuWrapperICS.<init>(v0, v1, v2);
        return;
    }

    public void setClickable(boolean p0) {
        v1 = this;
        // virtual: androidx.appcompat.view.menu.SubMenuWrapperICS.getWrappedObject -> androidx.core.internal.view.SupportSubMenu
        result = androidx.appcompat.view.menu.SubMenuWrapperICS.getWrappedObject(v1);
        v0 = result;
        androidx.core.internal.view.SupportSubMenu.clearHeader(v0);
        return;
    }

    public void setCollectionInfo(java.lang.Object p0) {
        v1 = this;
        // virtual: androidx.appcompat.view.menu.SubMenuWrapperICS.getWrappedObject -> androidx.core.internal.view.SupportSubMenu
        result = androidx.appcompat.view.menu.SubMenuWrapperICS.getWrappedObject(v1);
        v0 = result;
        // interface: androidx.core.internal.view.SupportSubMenu.getItem -> android.view.MenuItem
        result = androidx.core.internal.view.SupportSubMenu.getItem(v0);
        v0 = result;
        // virtual: androidx.appcompat.view.menu.SubMenuWrapperICS.getMenuItemWrapper -> android.view.MenuItem
        result = androidx.appcompat.view.menu.SubMenuWrapperICS.getMenuItemWrapper(v1, v0);
        v0 = result;
        return v0;
    }

    public void setContentDescription(java.lang.CharSequence p0) {
        v1 = this;
        v0 = v1.mWrappedObject; // java.lang.Object
        v0 = (androidx.core.internal.view.SupportSubMenu) v0;
        return v0;
    }

    public void setContentInvalid(boolean p0) {
        v1 = this;
        // virtual: androidx.appcompat.view.menu.SubMenuWrapperICS.getWrappedObject -> androidx.core.internal.view.SupportSubMenu
        result = androidx.appcompat.view.menu.SubMenuWrapperICS.getWrappedObject(v1);
        v0 = result;
        return v0;
    }

    public void setContextClickable(boolean p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.view.menu.SubMenuWrapperICS.getWrappedObject -> androidx.core.internal.view.SupportSubMenu
        result = androidx.appcompat.view.menu.SubMenuWrapperICS.getWrappedObject(v1);
        v0 = result;
        // interface: androidx.core.internal.view.SupportSubMenu.setHeaderIcon -> android.view.SubMenu
        result = androidx.core.internal.view.SupportSubMenu.setHeaderIcon(v0, v2);
        return v1;
    }

    public void setDismissable(boolean p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.view.menu.SubMenuWrapperICS.getWrappedObject -> androidx.core.internal.view.SupportSubMenu
        result = androidx.appcompat.view.menu.SubMenuWrapperICS.getWrappedObject(v1);
        v0 = result;
        // interface: androidx.core.internal.view.SupportSubMenu.setHeaderIcon -> android.view.SubMenu
        result = androidx.core.internal.view.SupportSubMenu.setHeaderIcon(v0, v2);
        return v1;
    }

    public void setDrawingOrder(int p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.view.menu.SubMenuWrapperICS.getWrappedObject -> androidx.core.internal.view.SupportSubMenu
        result = androidx.appcompat.view.menu.SubMenuWrapperICS.getWrappedObject(v1);
        v0 = result;
        // interface: androidx.core.internal.view.SupportSubMenu.setHeaderTitle -> android.view.SubMenu
        result = androidx.core.internal.view.SupportSubMenu.setHeaderTitle(v0, v2);
        return v1;
    }

    public void setEditable(boolean p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.view.menu.SubMenuWrapperICS.getWrappedObject -> androidx.core.internal.view.SupportSubMenu
        result = androidx.appcompat.view.menu.SubMenuWrapperICS.getWrappedObject(v1);
        v0 = result;
        // interface: androidx.core.internal.view.SupportSubMenu.setHeaderTitle -> android.view.SubMenu
        result = androidx.core.internal.view.SupportSubMenu.setHeaderTitle(v0, v2);
        return v1;
    }

    public void setEnabled(boolean p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.view.menu.SubMenuWrapperICS.getWrappedObject -> androidx.core.internal.view.SupportSubMenu
        result = androidx.appcompat.view.menu.SubMenuWrapperICS.getWrappedObject(v1);
        v0 = result;
        // interface: androidx.core.internal.view.SupportSubMenu.setHeaderView -> android.view.SubMenu
        result = androidx.core.internal.view.SupportSubMenu.setHeaderView(v0, v2);
        return v1;
    }

    public void setError(java.lang.CharSequence p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.view.menu.SubMenuWrapperICS.getWrappedObject -> androidx.core.internal.view.SupportSubMenu
        result = androidx.appcompat.view.menu.SubMenuWrapperICS.getWrappedObject(v1);
        v0 = result;
        // interface: androidx.core.internal.view.SupportSubMenu.setIcon -> android.view.SubMenu
        result = androidx.core.internal.view.SupportSubMenu.setIcon(v0, v2);
        return v1;
    }

    public void setFocusable(boolean p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.view.menu.SubMenuWrapperICS.getWrappedObject -> androidx.core.internal.view.SupportSubMenu
        result = androidx.appcompat.view.menu.SubMenuWrapperICS.getWrappedObject(v1);
        v0 = result;
        // interface: androidx.core.internal.view.SupportSubMenu.setIcon -> android.view.SubMenu
        result = androidx.core.internal.view.SupportSubMenu.setIcon(v0, v2);
        return v1;
    }

}
