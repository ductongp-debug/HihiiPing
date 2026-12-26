package androidx.core.content.pm;

// Decompiled from: Landroidx/core/content/pm/ShortcutManagerCompat;
public class ShortcutManagerCompat {

    // --- Static Fields ---
    static java.lang.String ACTION_INSTALL_SHORTCUT;
    static java.lang.String INSTALL_SHORTCUT_PERMISSION;

    static {
        v0 = "com.android.launcher.action.INSTALL_SHORTCUT";
        androidx.core.content.pm.ShortcutManagerCompat.ACTION_INSTALL_SHORTCUT = v0; // static java.lang.String
        v0 = "com.android.launcher.permission.INSTALL_SHORTCUT";
        androidx.core.content.pm.ShortcutManagerCompat.INSTALL_SHORTCUT_PERMISSION = v0; // static java.lang.String
        return;
    }

    private void ShortcutManagerCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.content.Intent createShortcutResultIntent(android.content.Context p0, androidx.core.content.pm.ShortcutInfoCompat p1) {
        v3 = p0;
        v4 = p1;
        v0 = 0;
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 26;
        if (v1 < v2) goto L_0036;
        v1 = android.content.pm.ShortcutManager.class;
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v3, v1);
        v1 = result;
        v1 = (android.content.pm.ShortcutManager) v0;
        // virtual: androidx.core.content.pm.ShortcutInfoCompat.toShortcutInfo -> android.content.pm.ShortcutInfo
        result = androidx.core.content.pm.ShortcutInfoCompat.toShortcutInfo(v4);
        v2 = result;
        // virtual: android.content.pm.ShortcutManager.createShortcutResultIntent -> android.content.Intent
        result = android.content.pm.ShortcutManager.createShortcutResultIntent(v1, v2);
        v0 = result;
        if (v0 != null) goto L_0046;
        v1 = new android.content.Intent();
        v1 = /* new android.content.Intent(); */ android.content.Intent.<init>(v1);
        v0 = v1;
        // virtual: androidx.core.content.pm.ShortcutInfoCompat.addToIntent -> android.content.Intent
        result = androidx.core.content.pm.ShortcutInfoCompat.addToIntent(v4, v0);
        v1 = result;
        return v1;
    }

    public static boolean isRequestPinShortcutSupported(android.content.Context p0) {
        v6 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_002a;
        v0 = android.content.pm.ShortcutManager.class;
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v6, v0);
        v0 = result;
        v0 = (android.content.pm.ShortcutManager) v0;
        // virtual: android.content.pm.ShortcutManager.isRequestPinShortcutSupported -> boolean
        result = android.content.pm.ShortcutManager.isRequestPinShortcutSupported(v0);
        v0 = result;
        return v0;
        v0 = "com.android.launcher.permission.INSTALL_SHORTCUT";
        // static: androidx.core.content.ContextCompat.checkSelfPermission -> int
        result = androidx.core.content.ContextCompat.checkSelfPermission(v6, v0);
        v1 = result;
        v2 = 0;
        if (v1 == null) goto L_0040;
        return v2;
        // virtual: android.content.Context.getPackageManager -> android.content.pm.PackageManager
        result = android.content.Context.getPackageManager(v6);
        v1 = result;
        v3 = new android.content.Intent();
        v4 = "com.android.launcher.action.INSTALL_SHORTCUT";
        v3 = /* new android.content.Intent(v4); */ android.content.Intent.<init>(v3, v4);
        // virtual: android.content.pm.PackageManager.queryBroadcastReceivers -> java.util.List
        result = android.content.pm.PackageManager.queryBroadcastReceivers(v1, v3, v2);
        v1 = result;
        // interface: java.util.List.iterator -> java.util.Iterator
        result = java.util.List.iterator(v1);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v3 = result;
        if (v3 == null) goto L_00a8;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v3 = result;
        v3 = (android.content.pm.ResolveInfo) v0;
        v4 = v3.activityInfo; // android.content.pm.ActivityInfo
        v4 = v4.permission; // java.lang.String
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v4);
        v5 = result;
        if (v5 != null) goto L_00a4;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v4);
        v5 = result;
        if (v5 == null) goto L_00a2;
        goto L_00a4;
        goto L_0068;
        v0 = 1;
        return v0;
        return v2;
    }

    public static boolean requestPinShortcut(android.content.Context p0, androidx.core.content.pm.ShortcutInfoCompat p1, android.content.IntentSender p2) {
        v10 = p0;
        v11 = p1;
        v12 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_003a;
        v0 = android.content.pm.ShortcutManager.class;
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v10, v0);
        v0 = result;
        v0 = (android.content.pm.ShortcutManager) v0;
        // virtual: androidx.core.content.pm.ShortcutInfoCompat.toShortcutInfo -> android.content.pm.ShortcutInfo
        result = androidx.core.content.pm.ShortcutInfoCompat.toShortcutInfo(v11);
        v1 = result;
        // virtual: android.content.pm.ShortcutManager.requestPinShortcut -> boolean
        result = android.content.pm.ShortcutManager.requestPinShortcut(v0, v1, v12);
        v0 = result;
        return v0;
        // static: androidx.core.content.pm.ShortcutManagerCompat.isRequestPinShortcutSupported -> boolean
        result = androidx.core.content.pm.ShortcutManagerCompat.isRequestPinShortcutSupported(v10);
        v0 = result;
        if (v0 != null) goto L_004a;
        v0 = 0;
        return v0;
        v0 = new android.content.Intent();
        v1 = "com.android.launcher.action.INSTALL_SHORTCUT";
        v0 = /* new android.content.Intent(v1); */ android.content.Intent.<init>(v0, v1);
        // virtual: androidx.core.content.pm.ShortcutInfoCompat.addToIntent -> android.content.Intent
        result = androidx.core.content.pm.ShortcutInfoCompat.addToIntent(v11, v0);
        v0 = result;
        v1 = 1;
        if (v12 != null) goto L_0070;
        android.content.Context.sendBroadcast(v10, v0);
        return v1;
        v4 = 0;
        v5 = new androidx.core.content.pm.ShortcutManagerCompat$1();
        v5 = /* new androidx.core.content.pm.ShortcutManagerCompat$1(v12); */ androidx.core.content.pm.ShortcutManagerCompat$1.<init>(v5, v12);
        v6 = 0;
        v7 = -1;
        v8 = 0;
        v9 = 0;
        v2 = v10;
        v3 = v0;
        android.content.Context.sendOrderedBroadcast(v2, v3, v4, v5, v6, v7, v8, v9);
        return v1;
    }

}
