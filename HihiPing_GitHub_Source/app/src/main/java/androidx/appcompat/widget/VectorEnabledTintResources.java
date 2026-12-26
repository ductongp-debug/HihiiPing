package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/VectorEnabledTintResources;
public class VectorEnabledTintResources extends android.content.res.Resources {

    // --- Static Fields ---
    public static final int MAX_SDK_WHERE_REQUIRED;
    private static boolean sCompatVectorFromResourcesEnabled;

    // --- Instance Fields ---
    private final java.lang.ref.WeakReference mContextRef;

    static {
        v0 = 0;
        androidx.appcompat.widget.VectorEnabledTintResources.sCompatVectorFromResourcesEnabled = v0; // static boolean
        return;
    }

    public void VectorEnabledTintResources(android.content.Context p0, android.content.res.Resources p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        // virtual: android.content.res.Resources.getAssets -> android.content.res.AssetManager
        result = android.content.res.Resources.getAssets(v5);
        v0 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v5);
        v1 = result;
        // virtual: android.content.res.Resources.getConfiguration -> android.content.res.Configuration
        result = android.content.res.Resources.getConfiguration(v5);
        v2 = result;
        v3 = /* new android.content.res.Resources(v0, v1, v2); */ android.content.res.Resources.<init>(v3, v0, v1, v2);
        v0 = new java.lang.ref.WeakReference();
        v0 = /* new java.lang.ref.WeakReference(v4); */ java.lang.ref.WeakReference.<init>(v0, v4);
        v3.mContextRef = v0; // java.lang.ref.WeakReference
        return;
    }

    public static boolean isCompatVectorFromResourcesEnabled() {
        v0 = androidx.appcompat.widget.VectorEnabledTintResources.sCompatVectorFromResourcesEnabled; // static boolean
        return v0;
    }

    public static void setCompatVectorFromResourcesEnabled(boolean p0) {
        v0 = p0;
        androidx.appcompat.widget.VectorEnabledTintResources.sCompatVectorFromResourcesEnabled = v0; // static boolean
        return;
    }

    public static boolean shouldBeUsed() {
        // static: androidx.appcompat.widget.VectorEnabledTintResources.isCompatVectorFromResourcesEnabled -> boolean
        result = androidx.appcompat.widget.VectorEnabledTintResources.isCompatVectorFromResourcesEnabled();
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 20;
        if (v0 > v1) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

    public boolean smoothSlideTo(float p0, int p1) {
        v2 = this;
        v3 = p0;
        v0 = v2.mContextRef; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.content.Context) v0;
        if (v0 == null) goto L_002e;
        // static: androidx.appcompat.widget.AppCompatDrawableManager.get -> androidx.appcompat.widget.AppCompatDrawableManager
        result = androidx.appcompat.widget.AppCompatDrawableManager.get();
        v1 = result;
        // virtual: androidx.appcompat.widget.AppCompatDrawableManager.onDrawableLoadedFromResources -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.AppCompatDrawableManager.onDrawableLoadedFromResources(v1, v0, v2, v3);
        v1 = result;
        return v1;
        // super: android.content.res.Resources.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.Resources.getDrawable(v2, v3);
        v1 = result;
        return v1;
    }

    final void VectorEnabledTintResources() {
        v1 = this;
        v2 = v7;
        // super: android.content.res.Resources.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.Resources.getDrawable(v1, v2);
        v0 = result;
        return v0;
    }

}
