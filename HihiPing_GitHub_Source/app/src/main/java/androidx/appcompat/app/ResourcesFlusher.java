package androidx.appcompat.app;

// Decompiled from: Landroidx/appcompat/app/ResourcesFlusher;
 class ResourcesFlusher {

    // --- Static Fields ---
    private static java.lang.String TAG;
    private static java.lang.reflect.Field sDrawableCacheField;
    private static boolean sDrawableCacheFieldFetched;
    private static java.lang.reflect.Field sResourcesImplField;
    private static boolean sResourcesImplFieldFetched;
    private static java.lang.Class sThemedResourceCacheClazz;
    private static boolean sThemedResourceCacheClazzFetched;
    private static java.lang.reflect.Field sThemedResourceCache_mUnthemedEntriesField;
    private static boolean sThemedResourceCache_mUnthemedEntriesFieldFetched;

    static {
        v0 = "ResourcesFlusher";
        androidx.appcompat.app.ResourcesFlusher.TAG = v0; // static java.lang.String
        return;
    }

    private void ResourcesFlusher() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    static void flush(android.content.res.Resources p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0012;
        return;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_0026;
        androidx.appcompat.app.ResourcesFlusher.flushNougats(v2);
        goto L_004c;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_003a;
        androidx.appcompat.app.ResourcesFlusher.flushMarshmallows(v2);
        goto L_004c;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_004c;
        androidx.appcompat.app.ResourcesFlusher.flushLollipops(v2);
        return;
    }

    private static void flushLollipops(android.content.res.Resources p0) {
        v4 = p0;
        v0 = androidx.appcompat.app.ResourcesFlusher.sDrawableCacheFieldFetched; // static boolean
        v1 = "ResourcesFlusher";
        if (v0 != null) goto L_0044;
        v0 = 1;
        v2 = android.content.res.Resources.class;
        v3 = "mDrawableCache";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v2, v3);
        v2 = result;
        androidx.appcompat.app.ResourcesFlusher.sDrawableCacheField = v2; // static java.lang.reflect.Field
        java.lang.reflect.Field.setAccessible(v2, v0);
        goto L_0040;
        v2 = exception;
        v3 = "Could not retrieve Resources#mDrawableCache field";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v3, v2);
        androidx.appcompat.app.ResourcesFlusher.sDrawableCacheFieldFetched = v0; // static boolean
        v0 = androidx.appcompat.app.ResourcesFlusher.sDrawableCacheField; // static java.lang.reflect.Field
        if (v0 == null) goto L_0076;
        v2 = 0;
        // virtual: java.lang.reflect.Field.get -> java.lang.Object
        result = java.lang.reflect.Field.get(v0, v4);
        v0 = result;
        v0 = (java.util.Map) v0;
        v2 = v0;
        goto L_006c;
        v0 = exception;
        v3 = "Could not retrieve value from Resources#mDrawableCache";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v3, v0);
        if (v2 == null) goto L_0076;
        java.util.Map.clear(v2);
        return;
    }

    private static void flushMarshmallows(android.content.res.Resources p0) {
        v4 = p0;
        v0 = androidx.appcompat.app.ResourcesFlusher.sDrawableCacheFieldFetched; // static boolean
        v1 = "ResourcesFlusher";
        if (v0 != null) goto L_0044;
        v0 = 1;
        v2 = android.content.res.Resources.class;
        v3 = "mDrawableCache";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v2, v3);
        v2 = result;
        androidx.appcompat.app.ResourcesFlusher.sDrawableCacheField = v2; // static java.lang.reflect.Field
        java.lang.reflect.Field.setAccessible(v2, v0);
        goto L_0040;
        v2 = exception;
        v3 = "Could not retrieve Resources#mDrawableCache field";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v3, v2);
        androidx.appcompat.app.ResourcesFlusher.sDrawableCacheFieldFetched = v0; // static boolean
        v0 = 0;
        v2 = androidx.appcompat.app.ResourcesFlusher.sDrawableCacheField; // static java.lang.reflect.Field
        if (v2 == null) goto L_0068;
        // virtual: java.lang.reflect.Field.get -> java.lang.Object
        result = java.lang.reflect.Field.get(v2, v4);
        v1 = result;
        v0 = v1;
        goto L_0068;
        v2 = exception;
        v3 = "Could not retrieve value from Resources#mDrawableCache";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v3, v2);
        if (v0 != null) goto L_006e;
        return;
        androidx.appcompat.app.ResourcesFlusher.flushThemedResourcesCache(v0);
        return;
    }

    private static void flushNougats(android.content.res.Resources p0) {
        v5 = p0;
        v0 = androidx.appcompat.app.ResourcesFlusher.sResourcesImplFieldFetched; // static boolean
        v1 = 1;
        v2 = "ResourcesFlusher";
        if (v0 != null) goto L_0044;
        v0 = android.content.res.Resources.class;
        v3 = "mResourcesImpl";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v0, v3);
        v0 = result;
        androidx.appcompat.app.ResourcesFlusher.sResourcesImplField = v0; // static java.lang.reflect.Field
        java.lang.reflect.Field.setAccessible(v0, v1);
        goto L_0040;
        v0 = exception;
        v3 = "Could not retrieve Resources#mResourcesImpl field";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v3, v0);
        androidx.appcompat.app.ResourcesFlusher.sResourcesImplFieldFetched = v1; // static boolean
        v0 = androidx.appcompat.app.ResourcesFlusher.sResourcesImplField; // static java.lang.reflect.Field
        if (v0 != null) goto L_004e;
        return;
        v3 = 0;
        // virtual: java.lang.reflect.Field.get -> java.lang.Object
        result = java.lang.reflect.Field.get(v0, v5);
        v0 = result;
        v3 = v0;
        goto L_006a;
        v0 = exception;
        v4 = "Could not retrieve value from Resources#mResourcesImpl";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v4, v0);
        if (v3 != null) goto L_0070;
        return;
        v0 = androidx.appcompat.app.ResourcesFlusher.sDrawableCacheFieldFetched; // static boolean
        if (v0 != null) goto L_00ac;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v3);
        v0 = result;
        v4 = "mDrawableCache";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v0, v4);
        v0 = result;
        androidx.appcompat.app.ResourcesFlusher.sDrawableCacheField = v0; // static java.lang.reflect.Field
        java.lang.reflect.Field.setAccessible(v0, v1);
        goto L_00a8;
        v0 = exception;
        v4 = "Could not retrieve ResourcesImpl#mDrawableCache field";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v4, v0);
        androidx.appcompat.app.ResourcesFlusher.sDrawableCacheFieldFetched = v1; // static boolean
        v0 = 0;
        v1 = androidx.appcompat.app.ResourcesFlusher.sDrawableCacheField; // static java.lang.reflect.Field
        if (v1 == null) goto L_00d0;
        // virtual: java.lang.reflect.Field.get -> java.lang.Object
        result = java.lang.reflect.Field.get(v1, v3);
        v1 = result;
        v0 = v1;
        goto L_00d0;
        v1 = exception;
        v4 = "Could not retrieve value from ResourcesImpl#mDrawableCache";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v4, v1);
        if (v0 == null) goto L_00da;
        androidx.appcompat.app.ResourcesFlusher.flushThemedResourcesCache(v0);
        return;
    }

    private static void flushThemedResourcesCache(java.lang.Object p0) {
        v4 = p0;
        v0 = androidx.appcompat.app.ResourcesFlusher.sThemedResourceCacheClazzFetched; // static boolean
        v1 = 1;
        v2 = "ResourcesFlusher";
        if (v0 != null) goto L_003a;
        v0 = "android.content.res.ThemedResourceCache";
        // static: java.lang.Class.forName -> java.lang.Class
        result = java.lang.Class.forName(v0);
        v0 = result;
        androidx.appcompat.app.ResourcesFlusher.sThemedResourceCacheClazz = v0; // static java.lang.Class
        goto L_0036;
        v0 = exception;
        v3 = "Could not find ThemedResourceCache class";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v3, v0);
        androidx.appcompat.app.ResourcesFlusher.sThemedResourceCacheClazzFetched = v1; // static boolean
        v0 = androidx.appcompat.app.ResourcesFlusher.sThemedResourceCacheClazz; // static java.lang.Class
        if (v0 != null) goto L_0044;
        return;
        v3 = androidx.appcompat.app.ResourcesFlusher.sThemedResourceCache_mUnthemedEntriesFieldFetched; // static boolean
        if (v3 != null) goto L_0078;
        v3 = "mUnthemedEntries";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v0, v3);
        v0 = result;
        androidx.appcompat.app.ResourcesFlusher.sThemedResourceCache_mUnthemedEntriesField = v0; // static java.lang.reflect.Field
        java.lang.reflect.Field.setAccessible(v0, v1);
        goto L_0074;
        v0 = exception;
        v3 = "Could not retrieve ThemedResourceCache#mUnthemedEntries field";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v3, v0);
        androidx.appcompat.app.ResourcesFlusher.sThemedResourceCache_mUnthemedEntriesFieldFetched = v1; // static boolean
        v0 = androidx.appcompat.app.ResourcesFlusher.sThemedResourceCache_mUnthemedEntriesField; // static java.lang.reflect.Field
        if (v0 != null) goto L_0082;
        return;
        v1 = 0;
        // virtual: java.lang.reflect.Field.get -> java.lang.Object
        result = java.lang.reflect.Field.get(v0, v4);
        v0 = result;
        v0 = (android.util.LongSparseArray) v0;
        v1 = v0;
        goto L_00a4;
        v0 = exception;
        v3 = "Could not retrieve value from ThemedResourceCache#mUnthemedEntries";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v3, v0);
        if (v1 == null) goto L_00ae;
        android.util.LongSparseArray.clear(v1);
        return;
    }

}
