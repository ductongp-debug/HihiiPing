package androidx.core.view;

// Decompiled from: Landroidx/core/view/MenuCompat;
public final class MenuCompat {


    private void MenuCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void setGroupDividerEnabled(android.view.Menu p0, boolean p1) {
        v2 = p0;
        v3 = p1;
        v0 = (v2 instanceof androidx.core.internal.view.SupportMenu) ? 1 : 0;
        if (v0 == null) goto L_001e;
        v0 = v2;
        v0 = (androidx.core.internal.view.SupportMenu) v0;
        androidx.core.internal.view.SupportMenu.setGroupDividerEnabled(v0, v3);
        goto L_0030;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0030;
        android.view.Menu.setGroupDividerEnabled(v2, v3);
        return;
    }

    public static void setShowAsAction(android.view.MenuItem p0, int p1) {
        v0 = p0;
        v1 = p1;
        android.view.MenuItem.setShowAsAction(v0, v1);
        return;
    }

}
