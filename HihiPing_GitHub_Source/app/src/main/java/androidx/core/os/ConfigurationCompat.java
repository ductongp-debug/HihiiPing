package androidx.core.os;

// Decompiled from: Landroidx/core/os/ConfigurationCompat;
public final class ConfigurationCompat {


    private void ConfigurationCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static androidx.core.os.LocaleListCompat getLocales(android.content.res.Configuration p0) {
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_0022;
        // virtual: android.content.res.Configuration.getLocales -> android.os.LocaleList
        result = android.content.res.Configuration.getLocales(v3);
        v0 = result;
        // static: androidx.core.os.LocaleListCompat.wrap -> androidx.core.os.LocaleListCompat
        result = androidx.core.os.LocaleListCompat.wrap(v0);
        v0 = result;
        return v0;
        v0 = 1;
        v0 = new java.util.Locale[v0];
        v1 = 0;
        v2 = v3.locale; // java.util.Locale
        v0[v0] = v2;
        // static: androidx.core.os.LocaleListCompat.create -> androidx.core.os.LocaleListCompat
        result = androidx.core.os.LocaleListCompat.create(v0);
        v0 = result;
        return v0;
    }

}
