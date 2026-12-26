package androidx.appcompat.view;

// Decompiled from: Landroidx/appcompat/view/ContextThemeWrapper;
public class ContextThemeWrapper extends android.content.ContextWrapper {


    // --- Instance Fields ---
    private android.view.LayoutInflater mInflater;
    private android.content.res.Configuration mOverrideConfiguration;
    private android.content.res.Resources mResources;
    private android.content.res.Resources$Theme mTheme;
    private int mThemeResource;

    public void ContextThemeWrapper() {
        v1 = this;
        v0 = 0;
        v1 = /* new android.content.ContextWrapper(v0); */ android.content.ContextWrapper.<init>(v1, v0);
        return;
    }

    public void ContextThemeWrapper(android.content.Context p0, int p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new android.content.ContextWrapper(v1); */ android.content.ContextWrapper.<init>(v0, v1);
        v0.mThemeResource = v2; // int
        return;
    }

    public void ContextThemeWrapper(android.content.Context p0, android.content.res.Resources$Theme p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new android.content.ContextWrapper(v1); */ android.content.ContextWrapper.<init>(v0, v1);
        v0.mTheme = v2; // android.content.res.Resources$Theme
        return;
    }

    private android.content.res.Resources getResourcesInternal() {
        v2 = this;
        v0 = v2.mResources; // android.content.res.Resources
        if (v0 != null) goto L_0046;
        v0 = v2.mOverrideConfiguration; // android.content.res.Configuration
        if (v0 != null) goto L_0022;
        // super: android.content.ContextWrapper.getResources -> android.content.res.Resources
        result = android.content.ContextWrapper.getResources(v2);
        v0 = result;
        v2.mResources = v0; // android.content.res.Resources
        goto L_0046;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 < v1) goto L_0046;
        v0 = v2.mOverrideConfiguration; // android.content.res.Configuration
        // virtual: androidx.appcompat.view.ContextThemeWrapper.createConfigurationContext -> android.content.Context
        result = androidx.appcompat.view.ContextThemeWrapper.createConfigurationContext(v2, v0);
        v0 = result;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v1 = result;
        v2.mResources = v1; // android.content.res.Resources
        v0 = v2.mResources; // android.content.res.Resources
        return v0;
    }

    private void initializeTheme() {
        v3 = this;
        v0 = v3.mTheme; // android.content.res.Resources$Theme
        if (v0 != null) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        if (v0 == null) goto L_0048;
        // virtual: androidx.appcompat.view.ContextThemeWrapper.getResources -> android.content.res.Resources
        result = androidx.appcompat.view.ContextThemeWrapper.getResources(v3);
        v1 = result;
        // virtual: android.content.res.Resources.newTheme -> android.content.res.Resources$Theme
        result = android.content.res.Resources.newTheme(v1);
        v1 = result;
        v3.mTheme = v1; // android.content.res.Resources$Theme
        // virtual: androidx.appcompat.view.ContextThemeWrapper.getBaseContext -> android.content.Context
        result = androidx.appcompat.view.ContextThemeWrapper.getBaseContext(v3);
        v1 = result;
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v1);
        v1 = result;
        if (v1 == null) goto L_0048;
        v2 = v3.mTheme; // android.content.res.Resources$Theme
        android.content.res.Resources$Theme.setTo(v2, v1);
        v1 = v3.mTheme; // android.content.res.Resources$Theme
        v2 = v3.mThemeResource; // int
        androidx.appcompat.view.ContextThemeWrapper.onApplyThemeResource(v3, v1, v2, v0);
        return;
    }

    public android.graphics.Shader createFromXml(android.content.res.Resources p0, org.xmlpull.v1.XmlPullParser p1, android.content.res.Resources$Theme p2) {
        v2 = this;
        v3 = p0;
        v0 = v2.mResources; // android.content.res.Resources
        if (v0 != null) goto L_003a;
        v0 = v2.mOverrideConfiguration; // android.content.res.Configuration
        if (v0 != null) goto L_0028;
        v0 = new android.content.res.Configuration();
        v0 = /* new android.content.res.Configuration(v3); */ android.content.res.Configuration.<init>(v0, v3);
        v2.mOverrideConfiguration = v0; // android.content.res.Configuration
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "Override configuration has already been set";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalStateException();
        v1 = "getResources() or getAssets() has already been called";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    protected android.graphics.Shader createFromXmlInner(android.content.res.Resources p0, org.xmlpull.v1.XmlPullParser p1, android.util.AttributeSet p2, android.content.res.Resources$Theme p3) {
        v0 = this;
        v1 = p0;
        android.content.ContextWrapper.attachBaseContext(v0, v1);
        return;
    }

    public android.graphics.Shader$TileMode parseTileMode(int p0) {
        v1 = this;
        // virtual: androidx.appcompat.view.ContextThemeWrapper.getResources -> android.content.res.Resources
        result = androidx.appcompat.view.ContextThemeWrapper.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getAssets -> android.content.res.AssetManager
        result = android.content.res.Resources.getAssets(v0);
        v0 = result;
        return v0;
    }

    public void ContextThemeWrapper() {
        v1 = this;
        // direct: androidx.appcompat.view.ContextThemeWrapper.getResourcesInternal -> android.content.res.Resources
        result = androidx.appcompat.view.ContextThemeWrapper.getResourcesInternal(v1);
        v0 = result;
        return v0;
    }

    public long[] append(long[] p0, int p1, long p2) {
        v1 = this;
        v2 = p0;
        v0 = "layout_inflater";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v2);
        v0 = result;
        if (v0 == null) goto L_0044;
        v0 = v1.mInflater; // android.view.LayoutInflater
        if (v0 != null) goto L_003e;
        // virtual: androidx.appcompat.view.ContextThemeWrapper.getBaseContext -> android.content.Context
        result = androidx.appcompat.view.ContextThemeWrapper.getBaseContext(v1);
        v0 = result;
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v0);
        v0 = result;
        // virtual: android.view.LayoutInflater.cloneInContext -> android.view.LayoutInflater
        result = android.view.LayoutInflater.cloneInContext(v0, v1);
        v0 = result;
        v1.mInflater = v0; // android.view.LayoutInflater
        v0 = v1.mInflater; // android.view.LayoutInflater
        return v0;
        // virtual: androidx.appcompat.view.ContextThemeWrapper.getBaseContext -> android.content.Context
        result = androidx.appcompat.view.ContextThemeWrapper.getBaseContext(v1);
        v0 = result;
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v0, v2);
        v0 = result;
        return v0;
    }

    public java.lang.Object[] append(java.lang.Object[] p0, int p1, java.lang.Object p2) {
        v1 = this;
        v0 = v1.mTheme; // android.content.res.Resources$Theme
        if (v0 == null) goto L_000e;
        return v0;
        v0 = v1.mThemeResource; // int
        if (v0 != null) goto L_001e;
        v0 = androidx.appcompat.R$style.Theme_AppCompat_Light; // static int
        v1.mThemeResource = v0; // int
        androidx.appcompat.view.ContextThemeWrapper.initializeTheme(v1);
        v0 = v1.mTheme; // android.content.res.Resources$Theme
        return v0;
    }

    public boolean[] append(boolean[] p0, int p1, boolean p2) {
        v1 = this;
        v0 = v1.mThemeResource; // int
        return v0;
    }

    protected int[] insert(int[] p0, int p1, int p2, int p3) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = 1;
        android.content.res.Resources$Theme.applyStyle(v2, v3, v0);
        return;
    }

    public long[] insert(long[] p0, int p1, int p2, long p3) {
        v1 = this;
        v2 = p0;
        v0 = v1.mThemeResource; // int
        if (v0 == v2) goto L_001a;
        v1.mThemeResource = v2; // int
        androidx.appcompat.view.ContextThemeWrapper.initializeTheme(v1);
        return;
    }

}
