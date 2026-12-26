package androidx.core.content.res;

// Decompiled from: Landroidx/core/content/res/ConfigurationHelper;
public final class ConfigurationHelper {


    private void ConfigurationHelper() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static int getDensityDpi(android.content.res.Resources p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_001e;
        // virtual: android.content.res.Resources.getConfiguration -> android.content.res.Configuration
        result = android.content.res.Resources.getConfiguration(v2);
        v0 = result;
        v0 = v0.densityDpi; // int
        return v0;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v2);
        v0 = result;
        v0 = v0.densityDpi; // int
        return v0;
    }

}
