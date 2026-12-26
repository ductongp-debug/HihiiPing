package androidx.core.view;

// Decompiled from: Landroidx/core/view/MenuItemCompat;
public final class MenuItemCompat {

    // --- Static Fields ---
    public static final int SHOW_AS_ACTION_ALWAYS;
    public static final int SHOW_AS_ACTION_COLLAPSE_ACTION_VIEW;
    public static final int SHOW_AS_ACTION_IF_ROOM;
    public static final int SHOW_AS_ACTION_NEVER;
    public static final int SHOW_AS_ACTION_WITH_TEXT;
    private static java.lang.String TAG;

    static {
        v0 = "MenuItemCompat";
        androidx.core.view.MenuItemCompat.TAG = v0; // static java.lang.String
        return;
    }

    private void MenuItemCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static boolean collapseActionView(android.view.MenuItem p0) {
        v1 = p0;
        // interface: android.view.MenuItem.collapseActionView -> boolean
        result = android.view.MenuItem.collapseActionView(v1);
        v0 = result;
        return v0;
    }

    public static boolean expandActionView(android.view.MenuItem p0) {
        v1 = p0;
        // interface: android.view.MenuItem.expandActionView -> boolean
        result = android.view.MenuItem.expandActionView(v1);
        v0 = result;
        return v0;
    }

    public static androidx.core.view.ActionProvider getActionProvider(android.view.MenuItem p0) {
        v2 = p0;
        v0 = (v2 instanceof androidx.core.internal.view.SupportMenuItem) ? 1 : 0;
        if (v0 == null) goto L_001c;
        v0 = v2;
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getSupportActionProvider -> androidx.core.view.ActionProvider
        result = androidx.core.internal.view.SupportMenuItem.getSupportActionProvider(v0);
        v0 = result;
        return v0;
        v0 = "MenuItemCompat";
        v1 = "getActionProvider: item does not implement SupportMenuItem; returning null";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v0, v1);
        v0 = 0;
        return v0;
    }

    public static android.view.View getActionView(android.view.MenuItem p0) {
        v1 = p0;
        // interface: android.view.MenuItem.getActionView -> android.view.View
        result = android.view.MenuItem.getActionView(v1);
        v0 = result;
        return v0;
    }

    public static int getAlphabeticModifiers(android.view.MenuItem p0) {
        v2 = p0;
        v0 = (v2 instanceof androidx.core.internal.view.SupportMenuItem) ? 1 : 0;
        if (v0 == null) goto L_001c;
        v0 = v2;
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getAlphabeticModifiers -> int
        result = androidx.core.internal.view.SupportMenuItem.getAlphabeticModifiers(v0);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_0032;
        // interface: android.view.MenuItem.getAlphabeticModifiers -> int
        result = android.view.MenuItem.getAlphabeticModifiers(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static java.lang.CharSequence getContentDescription(android.view.MenuItem p0) {
        v2 = p0;
        v0 = (v2 instanceof androidx.core.internal.view.SupportMenuItem) ? 1 : 0;
        if (v0 == null) goto L_001c;
        v0 = v2;
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getContentDescription -> java.lang.CharSequence
        result = androidx.core.internal.view.SupportMenuItem.getContentDescription(v0);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_0032;
        // interface: android.view.MenuItem.getContentDescription -> java.lang.CharSequence
        result = android.view.MenuItem.getContentDescription(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static android.content.res.ColorStateList getIconTintList(android.view.MenuItem p0) {
        v2 = p0;
        v0 = (v2 instanceof androidx.core.internal.view.SupportMenuItem) ? 1 : 0;
        if (v0 == null) goto L_001c;
        v0 = v2;
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getIconTintList -> android.content.res.ColorStateList
        result = androidx.core.internal.view.SupportMenuItem.getIconTintList(v0);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_0032;
        // interface: android.view.MenuItem.getIconTintList -> android.content.res.ColorStateList
        result = android.view.MenuItem.getIconTintList(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static android.graphics.PorterDuff$Mode getIconTintMode(android.view.MenuItem p0) {
        v2 = p0;
        v0 = (v2 instanceof androidx.core.internal.view.SupportMenuItem) ? 1 : 0;
        if (v0 == null) goto L_001c;
        v0 = v2;
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getIconTintMode -> android.graphics.PorterDuff$Mode
        result = androidx.core.internal.view.SupportMenuItem.getIconTintMode(v0);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_0032;
        // interface: android.view.MenuItem.getIconTintMode -> android.graphics.PorterDuff$Mode
        result = android.view.MenuItem.getIconTintMode(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static int getNumericModifiers(android.view.MenuItem p0) {
        v2 = p0;
        v0 = (v2 instanceof androidx.core.internal.view.SupportMenuItem) ? 1 : 0;
        if (v0 == null) goto L_001c;
        v0 = v2;
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getNumericModifiers -> int
        result = androidx.core.internal.view.SupportMenuItem.getNumericModifiers(v0);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_0032;
        // interface: android.view.MenuItem.getNumericModifiers -> int
        result = android.view.MenuItem.getNumericModifiers(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static java.lang.CharSequence getTooltipText(android.view.MenuItem p0) {
        v2 = p0;
        v0 = (v2 instanceof androidx.core.internal.view.SupportMenuItem) ? 1 : 0;
        if (v0 == null) goto L_001c;
        v0 = v2;
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.getTooltipText -> java.lang.CharSequence
        result = androidx.core.internal.view.SupportMenuItem.getTooltipText(v0);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_0032;
        // interface: android.view.MenuItem.getTooltipText -> java.lang.CharSequence
        result = android.view.MenuItem.getTooltipText(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static boolean isActionViewExpanded(android.view.MenuItem p0) {
        v1 = p0;
        // interface: android.view.MenuItem.isActionViewExpanded -> boolean
        result = android.view.MenuItem.isActionViewExpanded(v1);
        v0 = result;
        return v0;
    }

    public static android.view.MenuItem setActionProvider(android.view.MenuItem p0, androidx.core.view.ActionProvider p1) {
        v2 = p0;
        v3 = p1;
        v0 = (v2 instanceof androidx.core.internal.view.SupportMenuItem) ? 1 : 0;
        if (v0 == null) goto L_0020;
        v0 = v2;
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setSupportActionProvider -> androidx.core.internal.view.SupportMenuItem
        result = androidx.core.internal.view.SupportMenuItem.setSupportActionProvider(v0, v3);
        v0 = result;
        return v0;
        v0 = "MenuItemCompat";
        v1 = "setActionProvider: item does not implement SupportMenuItem; ignoring";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v0, v1);
        return v2;
    }

    public static android.view.MenuItem setActionView(android.view.MenuItem p0, int p1) {
        v1 = p0;
        v2 = p1;
        // interface: android.view.MenuItem.setActionView -> android.view.MenuItem
        result = android.view.MenuItem.setActionView(v1, v2);
        v0 = result;
        return v0;
    }

    public static android.view.MenuItem setActionView(android.view.MenuItem p0, android.view.View p1) {
        v1 = p0;
        v2 = p1;
        // interface: android.view.MenuItem.setActionView -> android.view.MenuItem
        result = android.view.MenuItem.setActionView(v1, v2);
        v0 = result;
        return v0;
    }

    public static void setAlphabeticShortcut(android.view.MenuItem p0, char p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = (v2 instanceof androidx.core.internal.view.SupportMenuItem) ? 1 : 0;
        if (v0 == null) goto L_0022;
        v0 = v2;
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setAlphabeticShortcut -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setAlphabeticShortcut(v0, v3, v4);
        goto L_0034;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_0034;
        // interface: android.view.MenuItem.setAlphabeticShortcut -> android.view.MenuItem
        result = android.view.MenuItem.setAlphabeticShortcut(v2, v3, v4);
        return;
    }

    public static void setContentDescription(android.view.MenuItem p0, java.lang.CharSequence p1) {
        v2 = p0;
        v3 = p1;
        v0 = (v2 instanceof androidx.core.internal.view.SupportMenuItem) ? 1 : 0;
        if (v0 == null) goto L_001e;
        v0 = v2;
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setContentDescription -> androidx.core.internal.view.SupportMenuItem
        result = androidx.core.internal.view.SupportMenuItem.setContentDescription(v0, v3);
        goto L_0030;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_0030;
        // interface: android.view.MenuItem.setContentDescription -> android.view.MenuItem
        result = android.view.MenuItem.setContentDescription(v2, v3);
        return;
    }

    public static void setIconTintList(android.view.MenuItem p0, android.content.res.ColorStateList p1) {
        v2 = p0;
        v3 = p1;
        v0 = (v2 instanceof androidx.core.internal.view.SupportMenuItem) ? 1 : 0;
        if (v0 == null) goto L_001e;
        v0 = v2;
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setIconTintList -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setIconTintList(v0, v3);
        goto L_0030;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_0030;
        // interface: android.view.MenuItem.setIconTintList -> android.view.MenuItem
        result = android.view.MenuItem.setIconTintList(v2, v3);
        return;
    }

    public static void setIconTintMode(android.view.MenuItem p0, android.graphics.PorterDuff$Mode p1) {
        v2 = p0;
        v3 = p1;
        v0 = (v2 instanceof androidx.core.internal.view.SupportMenuItem) ? 1 : 0;
        if (v0 == null) goto L_001e;
        v0 = v2;
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setIconTintMode -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setIconTintMode(v0, v3);
        goto L_0030;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_0030;
        // interface: android.view.MenuItem.setIconTintMode -> android.view.MenuItem
        result = android.view.MenuItem.setIconTintMode(v2, v3);
        return;
    }

    public static void setNumericShortcut(android.view.MenuItem p0, char p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = (v2 instanceof androidx.core.internal.view.SupportMenuItem) ? 1 : 0;
        if (v0 == null) goto L_0022;
        v0 = v2;
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setNumericShortcut -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setNumericShortcut(v0, v3, v4);
        goto L_0034;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_0034;
        // interface: android.view.MenuItem.setNumericShortcut -> android.view.MenuItem
        result = android.view.MenuItem.setNumericShortcut(v2, v3, v4);
        return;
    }

    public static android.view.MenuItem setOnActionExpandListener(android.view.MenuItem p0, androidx.core.view.MenuItemCompat$OnActionExpandListener p1) {
        v1 = p0;
        v2 = p1;
        v0 = new androidx.core.view.MenuItemCompat$1();
        v0 = /* new androidx.core.view.MenuItemCompat$1(v2); */ androidx.core.view.MenuItemCompat$1.<init>(v0, v2);
        // interface: android.view.MenuItem.setOnActionExpandListener -> android.view.MenuItem
        result = android.view.MenuItem.setOnActionExpandListener(v1, v0);
        v0 = result;
        return v0;
    }

    public static void setShortcut(android.view.MenuItem p0, char p1, char p2, int p3, int p4) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v0 = (v2 instanceof androidx.core.internal.view.SupportMenuItem) ? 1 : 0;
        if (v0 == null) goto L_002a;
        v0 = v2;
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setShortcut -> android.view.MenuItem
        result = androidx.core.internal.view.SupportMenuItem.setShortcut(v0, v3, v4, v5, v6);
        goto L_003c;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_003c;
        // interface: android.view.MenuItem.setShortcut -> android.view.MenuItem
        result = android.view.MenuItem.setShortcut(v2, v3, v4, v5, v6);
        return;
    }

    public static void setShowAsAction(android.view.MenuItem p0, int p1) {
        v0 = p0;
        v1 = p1;
        android.view.MenuItem.setShowAsAction(v0, v1);
        return;
    }

    public static void setTooltipText(android.view.MenuItem p0, java.lang.CharSequence p1) {
        v2 = p0;
        v3 = p1;
        v0 = (v2 instanceof androidx.core.internal.view.SupportMenuItem) ? 1 : 0;
        if (v0 == null) goto L_001e;
        v0 = v2;
        v0 = (androidx.core.internal.view.SupportMenuItem) v0;
        // interface: androidx.core.internal.view.SupportMenuItem.setTooltipText -> androidx.core.internal.view.SupportMenuItem
        result = androidx.core.internal.view.SupportMenuItem.setTooltipText(v0, v3);
        goto L_0030;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_0030;
        // interface: android.view.MenuItem.setTooltipText -> android.view.MenuItem
        result = android.view.MenuItem.setTooltipText(v2, v3);
        return;
    }

}
