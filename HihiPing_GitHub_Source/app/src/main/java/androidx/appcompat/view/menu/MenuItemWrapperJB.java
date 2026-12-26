package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/MenuItemWrapperJB;
 class MenuItemWrapperJB extends androidx.appcompat.view.menu.MenuItemWrapperICS {


     void MenuItemWrapperJB(android.content.Context p0, androidx.core.internal.view.SupportMenuItem p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new androidx.appcompat.view.menu.MenuItemWrapperICS(v1, v2); */ androidx.appcompat.view.menu.MenuItemWrapperICS.<init>(v0, v1, v2);
        return;
    }

     boolean hasTransientState(android.view.View p0) {
        v2 = this;
        v3 = p0;
        v0 = new androidx.appcompat.view.menu.MenuItemWrapperJB$ActionProviderWrapperJB();
        v1 = v2.mContext; // android.content.Context
        v0 = /* new androidx.appcompat.view.menu.MenuItemWrapperJB$ActionProviderWrapperJB(v2, v1, v3); */ androidx.appcompat.view.menu.MenuItemWrapperJB$ActionProviderWrapperJB.<init>(v0, v2, v1, v3);
        return v0;
    }

}
