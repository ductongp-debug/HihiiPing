package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/TintContextWrapper;
public class TintContextWrapper extends android.content.ContextWrapper {

    // --- Static Fields ---
    private static final java.lang.Object CACHE_LOCK;
    private static java.util.ArrayList sCache;

    // --- Instance Fields ---
    private final android.content.res.Resources mResources;
    private final android.content.res.Resources$Theme mTheme;

    static {
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        androidx.appcompat.widget.TintContextWrapper.CACHE_LOCK = v0; // static java.lang.Object
        return;
    }

    private void TintContextWrapper(android.content.Context p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new android.content.ContextWrapper(v3); */ android.content.ContextWrapper.<init>(v2, v3);
        // static: androidx.appcompat.widget.VectorEnabledTintResources.shouldBeUsed -> boolean
        result = androidx.appcompat.widget.VectorEnabledTintResources.shouldBeUsed();
        v0 = result;
        if (v0 == null) goto L_004c;
        v0 = new androidx.appcompat.widget.VectorEnabledTintResources();
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v3);
        v1 = result;
        v0 = /* new androidx.appcompat.widget.VectorEnabledTintResources(v2, v1); */ androidx.appcompat.widget.VectorEnabledTintResources.<init>(v0, v2, v1);
        v2.mResources = v0; // android.content.res.Resources
        // virtual: android.content.res.Resources.newTheme -> android.content.res.Resources$Theme
        result = android.content.res.Resources.newTheme(v0);
        v0 = result;
        v2.mTheme = v0; // android.content.res.Resources$Theme
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v3);
        v1 = result;
        android.content.res.Resources$Theme.setTo(v0, v1);
        goto L_0068;
        v0 = new androidx.appcompat.widget.TintResources();
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v3);
        v1 = result;
        v0 = /* new androidx.appcompat.widget.TintResources(v2, v1); */ androidx.appcompat.widget.TintResources.<init>(v0, v2, v1);
        v2.mResources = v0; // android.content.res.Resources
        v0 = 0;
        v2.mTheme = v0; // android.content.res.Resources$Theme
        return;
    }

    private static boolean shouldWrap(android.content.Context p0) {
        v3 = p0;
        v0 = (v3 instanceof androidx.appcompat.widget.TintContextWrapper) ? 1 : 0;
        v1 = 0;
        if (v0 != null) goto L_004c;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v3);
        v0 = result;
        v0 = (v0 instanceof androidx.appcompat.widget.TintResources) ? 1 : 0;
        if (v0 != null) goto L_004c;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v3);
        v0 = result;
        v0 = (v0 instanceof androidx.appcompat.widget.VectorEnabledTintResources) ? 1 : 0;
        if (v0 == null) goto L_0030;
        goto L_004c;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 21;
        if (v0 < v2) goto L_0048;
        // static: androidx.appcompat.widget.VectorEnabledTintResources.shouldBeUsed -> boolean
        result = androidx.appcompat.widget.VectorEnabledTintResources.shouldBeUsed();
        v0 = result;
        if (v0 == null) goto L_004a;
        v1 = 1;
        return v1;
        return v1;
    }

    public static android.content.Context wrap(android.content.Context p0) {
        v5 = p0;
        // static: androidx.appcompat.widget.TintContextWrapper.shouldWrap -> boolean
        result = androidx.appcompat.widget.TintContextWrapper.shouldWrap(v5);
        v0 = result;
        if (v0 == null) goto L_00e8;
        v0 = androidx.appcompat.widget.TintContextWrapper.CACHE_LOCK; // static java.lang.Object
        synchronized (v0) {
        v1 = androidx.appcompat.widget.TintContextWrapper.sCache; // static java.util.ArrayList
        if (v1 != null) goto L_002e;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        androidx.appcompat.widget.TintContextWrapper.sCache = v1; // static java.util.ArrayList
        goto L_00c0;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v1 = v1 + -1;
        if (v1 < 0) goto L_006e;
        v2 = androidx.appcompat.widget.TintContextWrapper.sCache; // static java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (java.lang.ref.WeakReference) v0;
        if (v2 == null) goto L_005e;
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v2);
        v3 = result;
        if (v3 != null) goto L_0068;
        v3 = androidx.appcompat.widget.TintContextWrapper.sCache; // static java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v3, v1);
        v1 = v1 + -1;
        goto L_003a;
        v1 = androidx.appcompat.widget.TintContextWrapper.sCache; // static java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v1 = v1 + -1;
        if (v1 < 0) goto L_00c0;
        v2 = androidx.appcompat.widget.TintContextWrapper.sCache; // static java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (java.lang.ref.WeakReference) v0;
        if (v2 == null) goto L_00a4;
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v2);
        v3 = result;
        v3 = (androidx.appcompat.widget.TintContextWrapper) v0;
        goto L_00a6;
        v3 = 0;
        if (v3 == null) goto L_00ba;
        // virtual: androidx.appcompat.widget.TintContextWrapper.getBaseContext -> android.content.Context
        result = androidx.appcompat.widget.TintContextWrapper.getBaseContext(v3);
        v4 = result;
        if (v4 != v5) goto L_00ba;
        } // end synchronized v0
        return v3;
        v1 = v1 + -1;
        goto L_007e;
        v1 = new androidx.appcompat.widget.TintContextWrapper();
        v1 = /* new androidx.appcompat.widget.TintContextWrapper(v5); */ androidx.appcompat.widget.TintContextWrapper.<init>(v1, v5);
        v2 = androidx.appcompat.widget.TintContextWrapper.sCache; // static java.util.ArrayList
        v3 = new java.lang.ref.WeakReference();
        v3 = /* new java.lang.ref.WeakReference(v1); */ java.lang.ref.WeakReference.<init>(v3, v1);
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v3);
        } // end synchronized v0
        return v1;
        v1 = exception;
        } // end synchronized v0
        throw v1;
        return v5;
    }

    public void offsetChildrenHorizontal(int p0) {
        v1 = this;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getAssets -> android.content.res.AssetManager
        result = android.content.res.Resources.getAssets(v0);
        v0 = result;
        return v0;
    }

    public void offsetDescendantRectToMyCoords(android.view.View p0, android.graphics.Rect p1) {
        v1 = this;
        v0 = v1.mResources; // android.content.res.Resources
        return v0;
    }

    public void offsetPositionRecordsForInsert(int p0, int p1) {
        v1 = this;
        v0 = v1.mTheme; // android.content.res.Resources$Theme
        if (v0 != null) goto L_0014;
        // super: android.content.ContextWrapper.getTheme -> android.content.res.Resources$Theme
        result = android.content.ContextWrapper.getTheme(v1);
        v0 = result;
        return v0;
    }

    public void offsetPositionRecordsForMove(int p0, int p1) {
        v2 = this;
        v3 = p0;
        v0 = v2.mTheme; // android.content.res.Resources$Theme
        if (v0 != null) goto L_0018;
        android.content.ContextWrapper.setTheme(v2, v3);
        goto L_0020;
        v1 = 1;
        android.content.res.Resources$Theme.applyStyle(v0, v3, v1);
        return;
    }

}
