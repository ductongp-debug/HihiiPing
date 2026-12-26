package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/MenuWrapperFactory;
public final class MenuWrapperFactory {


    private void MenuWrapperFactory() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.view.Menu wrapSupportMenu(android.content.Context p0, androidx.core.internal.view.SupportMenu p1) {
        v1 = p0;
        v2 = p1;
        v0 = new androidx.appcompat.view.menu.MenuWrapperICS();
        v0 = /* new androidx.appcompat.view.menu.MenuWrapperICS(v1, v2); */ androidx.appcompat.view.menu.MenuWrapperICS.<init>(v0, v1, v2);
        return v0;
    }

    public static android.view.MenuItem wrapSupportMenuItem(android.content.Context p0, androidx.core.internal.view.SupportMenuItem p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0020;
        v0 = new androidx.appcompat.view.menu.MenuItemWrapperJB();
        v0 = /* new androidx.appcompat.view.menu.MenuItemWrapperJB(v2, v3); */ androidx.appcompat.view.menu.MenuItemWrapperJB.<init>(v0, v2, v3);
        return v0;
        v0 = new androidx.appcompat.view.menu.MenuItemWrapperICS();
        v0 = /* new androidx.appcompat.view.menu.MenuItemWrapperICS(v2, v3); */ androidx.appcompat.view.menu.MenuItemWrapperICS.<init>(v0, v2, v3);
        return v0;
    }

    public static android.view.SubMenu wrapSupportSubMenu(android.content.Context p0, androidx.core.internal.view.SupportSubMenu p1) {
        v1 = p0;
        v2 = p1;
        v0 = new androidx.appcompat.view.menu.SubMenuWrapperICS();
        v0 = /* new androidx.appcompat.view.menu.SubMenuWrapperICS(v1, v2); */ androidx.appcompat.view.menu.SubMenuWrapperICS.<init>(v0, v1, v2);
        return v0;
    }

}
