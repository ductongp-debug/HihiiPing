package androidx.appcompat.view;

// Decompiled from: Landroidx/appcompat/view/ActionBarPolicy;
public class ActionBarPolicy {


    // --- Instance Fields ---
    private android.content.Context mContext;

    private void ActionBarPolicy(android.content.Context p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mContext = v1; // android.content.Context
        return;
    }

    public static androidx.appcompat.view.ActionBarPolicy get(android.content.Context p0) {
        v1 = p0;
        v0 = new androidx.appcompat.view.ActionBarPolicy();
        v0 = /* new androidx.appcompat.view.ActionBarPolicy(v1); */ androidx.appcompat.view.ActionBarPolicy.<init>(v0, v1);
        return v0;
    }

    public void ActionBarPolicy() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        // virtual: android.content.Context.getApplicationInfo -> android.content.pm.ApplicationInfo
        result = android.content.Context.getApplicationInfo(v0);
        v0 = result;
        v0 = v0.targetSdkVersion; // int
        v1 = 14;
        if (v0 >= v1) goto L_0020;
        v0 = 1;
        goto L_0022;
        v0 = 0;
        return v0;
    }

    public void ActionBarPolicy() {
        v1 = this;
        v0 = v1.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v0 = result;
        v0 = v0.widthPixels; // int
        v0 = v0 / 2;
        return v0;
    }

    public int getProtection(android.content.pm.PermissionInfo p0) {
        v6 = this;
        v0 = v6.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getConfiguration -> android.content.res.Configuration
        result = android.content.res.Resources.getConfiguration(v0);
        v0 = result;
        v1 = v0.screenWidthDp; // int
        v2 = v0.screenHeightDp; // int
        v3 = v0.smallestScreenWidthDp; // int
        v4 = 600;
        if (v3 > v4) goto L_0080;
        if (v1 > v4) goto L_0080;
        v4 = 720;
        v5 = 960;
        if (v1 <= v5) goto L_0040;
        if (v2 > v4) goto L_0080;
        if (v1 <= v4) goto L_004a;
        if (v2 <= v5) goto L_004a;
        goto L_0080;
        v4 = 500;
        if (v1 >= v4) goto L_007c;
        v4 = 480;
        v5 = 640;
        if (v1 <= v5) goto L_0062;
        if (v2 > v4) goto L_007c;
        if (v1 <= v4) goto L_006c;
        if (v2 <= v5) goto L_006c;
        goto L_007c;
        v4 = 360;
        if (v1 < v4) goto L_0078;
        v4 = 3;
        return v4;
        v4 = 2;
        return v4;
        v4 = 4;
        return v4;
        v4 = 5;
        return v4;
    }

    public int getProtectionFlags(android.content.pm.PermissionInfo p0) {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        v1 = androidx.appcompat.R$dimen.abc_action_bar_stacked_tab_max_width; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v0, v1);
        v0 = result;
        return v0;
    }

    public void ActionBarPolicy(android.content.Context p0, java.lang.String p1) {
        v5 = this;
        v0 = v5.mContext; // android.content.Context
        v1 = androidx.appcompat.R$styleable.ActionBar; // static int[]
        v2 = androidx.appcompat.R$attr.actionBarStyle; // static int
        v3 = 0;
        v4 = 0;
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v0, v3, v1, v2, v4);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.ActionBar_height; // static int
        // virtual: android.content.res.TypedArray.getLayoutDimension -> int
        result = android.content.res.TypedArray.getLayoutDimension(v0, v1, v4);
        v1 = result;
        v2 = v5.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v2);
        v2 = result;
        // virtual: androidx.appcompat.view.ActionBarPolicy.hasEmbeddedTabs -> boolean
        result = androidx.appcompat.view.ActionBarPolicy.hasEmbeddedTabs(v5);
        v3 = result;
        if (v3 != null) goto L_0054;
        v3 = androidx.appcompat.R$dimen.abc_action_bar_stacked_max_height; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v2, v3);
        v3 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v1, v3);
        v1 = result;
        android.content.res.TypedArray.recycle(v0);
        return v1;
    }

    public androidx.core.content.pm.ShortcutInfoCompat build() {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        v1 = androidx.appcompat.R$bool.abc_action_bar_embed_tabs; // static int
        // virtual: android.content.res.Resources.getBoolean -> boolean
        result = android.content.res.Resources.getBoolean(v0, v1);
        v0 = result;
        return v0;
    }

    public androidx.core.content.pm.ShortcutInfoCompat$Builder setActivity(android.content.ComponentName p0) {
        v3 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 1;
        v2 = 19;
        if (v0 < v2) goto L_0014;
        return v1;
        v0 = v3.mContext; // android.content.Context
        // static: android.view.ViewConfiguration.get -> android.view.ViewConfiguration
        result = android.view.ViewConfiguration.get(v0);
        v0 = result;
        // virtual: android.view.ViewConfiguration.hasPermanentMenuKey -> boolean
        result = android.view.ViewConfiguration.hasPermanentMenuKey(v0);
        v0 = result;
        v0 ^= v1;
        return v0;
    }

}
