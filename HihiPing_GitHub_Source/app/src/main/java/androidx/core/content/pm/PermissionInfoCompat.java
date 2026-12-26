package androidx.core.content.pm;

// Decompiled from: Landroidx/core/content/pm/PermissionInfoCompat;
public final class PermissionInfoCompat {


    private void PermissionInfoCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static int getProtection(android.content.pm.PermissionInfo p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_001a;
        // virtual: android.content.pm.PermissionInfo.getProtection -> int
        result = android.content.pm.PermissionInfo.getProtection(v2);
        v0 = result;
        return v0;
        v0 = v2.protectionLevel; // int
        v0 = v0 & 15;
        return v0;
    }

    public static int getProtectionFlags(android.content.pm.PermissionInfo p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_001a;
        // virtual: android.content.pm.PermissionInfo.getProtectionFlags -> int
        result = android.content.pm.PermissionInfo.getProtectionFlags(v2);
        v0 = result;
        return v0;
        v0 = v2.protectionLevel; // int
        v0 = v0 & -16;
        return v0;
    }

}
