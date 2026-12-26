package androidx.appcompat.content.res;

// Decompiled from: Landroidx/appcompat/content/res/AppCompatResources;
public final class AppCompatResources {

    // --- Static Fields ---
    private static java.lang.String LOG_TAG;
    private static final java.lang.ThreadLocal TL_TYPED_VALUE;
    private static final java.lang.Object sColorStateCacheLock;
    private static final java.util.WeakHashMap sColorStateCaches;

    static {
        v0 = "AppCompatResources";
        androidx.appcompat.content.res.AppCompatResources.LOG_TAG = v0; // static java.lang.String
        v0 = new java.lang.ThreadLocal();
        v0 = /* new java.lang.ThreadLocal(); */ java.lang.ThreadLocal.<init>(v0);
        androidx.appcompat.content.res.AppCompatResources.TL_TYPED_VALUE = v0; // static java.lang.ThreadLocal
        v0 = new java.util.WeakHashMap();
        v1 = 0;
        v0 = /* new java.util.WeakHashMap(v1); */ java.util.WeakHashMap.<init>(v0, v1);
        androidx.appcompat.content.res.AppCompatResources.sColorStateCaches = v0; // static java.util.WeakHashMap
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        androidx.appcompat.content.res.AppCompatResources.sColorStateCacheLock = v0; // static java.lang.Object
        return;
    }

    private void AppCompatResources() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static void addColorStateListToCache(android.content.Context p0, int p1, android.content.res.ColorStateList p2) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v0 = androidx.appcompat.content.res.AppCompatResources.sColorStateCacheLock; // static java.lang.Object
        synchronized (v0) {
        v1 = androidx.appcompat.content.res.AppCompatResources.sColorStateCaches; // static java.util.WeakHashMap
        // virtual: java.util.WeakHashMap.get -> java.lang.Object
        result = java.util.WeakHashMap.get(v1, v4);
        v2 = result;
        v2 = (android.util.SparseArray) v0;
        if (v2 != null) goto L_0038;
        v3 = new android.util.SparseArray();
        v3 = /* new android.util.SparseArray(); */ android.util.SparseArray.<init>(v3);
        v2 = v3;
        // virtual: java.util.WeakHashMap.put -> java.lang.Object
        result = java.util.WeakHashMap.put(v1, v4, v2);
        v1 = new androidx.appcompat.content.res.AppCompatResources$ColorStateListCacheEntry();
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v4);
        v3 = result;
        // virtual: android.content.res.Resources.getConfiguration -> android.content.res.Configuration
        result = android.content.res.Resources.getConfiguration(v3);
        v3 = result;
        v1 = /* new androidx.appcompat.content.res.AppCompatResources$ColorStateListCacheEntry(v6, v3); */ androidx.appcompat.content.res.AppCompatResources$ColorStateListCacheEntry.<init>(v1, v6, v3);
        android.util.SparseArray.append(v2, v5, v1);
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    private static android.content.res.ColorStateList getCachedColorStateList(android.content.Context p0, int p1) {
        v5 = p0;
        v6 = p1;
        v0 = androidx.appcompat.content.res.AppCompatResources.sColorStateCacheLock; // static java.lang.Object
        synchronized (v0) {
        v1 = androidx.appcompat.content.res.AppCompatResources.sColorStateCaches; // static java.util.WeakHashMap
        // virtual: java.util.WeakHashMap.get -> java.lang.Object
        result = java.util.WeakHashMap.get(v1, v5);
        v1 = result;
        v1 = (android.util.SparseArray) v0;
        if (v1 == null) goto L_006c;
        // virtual: android.util.SparseArray.size -> int
        result = android.util.SparseArray.size(v1);
        v2 = result;
        if (v2 <= 0) goto L_006c;
        // virtual: android.util.SparseArray.get -> java.lang.Object
        result = android.util.SparseArray.get(v1, v6);
        v2 = result;
        v2 = (androidx.appcompat.content.res.AppCompatResources$ColorStateListCacheEntry) v0;
        if (v2 == null) goto L_006c;
        v3 = v2.configuration; // android.content.res.Configuration
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v5);
        v4 = result;
        // virtual: android.content.res.Resources.getConfiguration -> android.content.res.Configuration
        result = android.content.res.Resources.getConfiguration(v4);
        v4 = result;
        // virtual: android.content.res.Configuration.equals -> boolean
        result = android.content.res.Configuration.equals(v3, v4);
        v3 = result;
        if (v3 == null) goto L_0066;
        v3 = v2.value; // android.content.res.ColorStateList
        } // end synchronized v0
        return v3;
        android.util.SparseArray.remove(v1, v6);
        } // end synchronized v0
        v0 = 0;
        return v0;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public static android.content.res.ColorStateList getColorStateList(android.content.Context p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001e;
        // virtual: android.content.Context.getColorStateList -> android.content.res.ColorStateList
        result = android.content.Context.getColorStateList(v2, v3);
        v0 = result;
        return v0;
        // static: androidx.appcompat.content.res.AppCompatResources.getCachedColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.content.res.AppCompatResources.getCachedColorStateList(v2, v3);
        v0 = result;
        if (v0 == null) goto L_002c;
        return v0;
        // static: androidx.appcompat.content.res.AppCompatResources.inflateColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.content.res.AppCompatResources.inflateColorStateList(v2, v3);
        v0 = result;
        if (v0 == null) goto L_0040;
        androidx.appcompat.content.res.AppCompatResources.addColorStateListToCache(v2, v3, v0);
        return v0;
        // static: androidx.core.content.ContextCompat.getColorStateList -> android.content.res.ColorStateList
        result = androidx.core.content.ContextCompat.getColorStateList(v2, v3);
        v1 = result;
        return v1;
    }

    public static android.graphics.drawable.Drawable getDrawable(android.content.Context p0, int p1) {
        v1 = p0;
        v2 = p1;
        // static: androidx.appcompat.widget.AppCompatDrawableManager.get -> androidx.appcompat.widget.AppCompatDrawableManager
        result = androidx.appcompat.widget.AppCompatDrawableManager.get();
        v0 = result;
        // virtual: androidx.appcompat.widget.AppCompatDrawableManager.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.AppCompatDrawableManager.getDrawable(v0, v1, v2);
        v0 = result;
        return v0;
    }

    private static android.util.TypedValue getTypedValue() {
        v0 = androidx.appcompat.content.res.AppCompatResources.TL_TYPED_VALUE; // static java.lang.ThreadLocal
        // virtual: java.lang.ThreadLocal.get -> java.lang.Object
        result = java.lang.ThreadLocal.get(v0);
        v1 = result;
        v1 = (android.util.TypedValue) v0;
        if (v1 != null) goto L_0026;
        v2 = new android.util.TypedValue();
        v2 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v2);
        v1 = v2;
        java.lang.ThreadLocal.set(v0, v1);
        return v1;
    }

    private static android.content.res.ColorStateList inflateColorStateList(android.content.Context p0, int p1) {
        v6 = p0;
        v7 = p1;
        // static: androidx.appcompat.content.res.AppCompatResources.isColorInt -> boolean
        result = androidx.appcompat.content.res.AppCompatResources.isColorInt(v6, v7);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_0018;
        return v1;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v6);
        v0 = result;
        // virtual: android.content.res.Resources.getXml -> android.content.res.XmlResourceParser
        result = android.content.res.Resources.getXml(v0, v7);
        v2 = result;
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v6);
        v3 = result;
        // static: androidx.core.content.res.ColorStateListInflaterCompat.createFromXml -> android.content.res.ColorStateList
        result = androidx.core.content.res.ColorStateListInflaterCompat.createFromXml(v0, v2, v3);
        v1 = result;
        return v1;
        v3 = exception;
        v4 = "AppCompatResources";
        v5 = "Failed to inflate ColorStateList, leaving it to the framework";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v4, v5, v3);
        return v1;
    }

    private static boolean isColorInt(android.content.Context p0, int p1) {
        v5 = p0;
        v6 = p1;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v5);
        v0 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getTypedValue -> android.util.TypedValue
        result = androidx.appcompat.content.res.AppCompatResources.getTypedValue();
        v1 = result;
        v2 = 1;
        android.content.res.Resources.getValue(v0, v6, v1, v2);
        v3 = v1.type; // int
        v4 = 28;
        if (v3 < v4) goto L_003a;
        v3 = v1.type; // int
        v4 = 31;
        if (v3 > v4) goto L_003a;
        goto L_003c;
        v2 = 0;
        return v2;
    }

}
