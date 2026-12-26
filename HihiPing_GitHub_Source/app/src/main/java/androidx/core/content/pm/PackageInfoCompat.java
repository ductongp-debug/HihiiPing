package androidx.core.content.pm;

// Decompiled from: Landroidx/core/content/pm/PackageInfoCompat;
public final class PackageInfoCompat {


    private void PackageInfoCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static long getLongVersionCode(android.content.pm.PackageInfo p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_001a;
        // virtual: android.content.pm.PackageInfo.getLongVersionCode -> long
        result = android.content.pm.PackageInfo.getLongVersionCode(v2);
        v0 = result;
        return v0;
        v0 = v2.versionCode; // int
        v0 = (long) v0;
        return v0;
    }

}
