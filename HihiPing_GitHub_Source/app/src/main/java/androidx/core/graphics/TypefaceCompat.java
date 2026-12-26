package androidx.core.graphics;

// Decompiled from: Landroidx/core/graphics/TypefaceCompat;
public class TypefaceCompat {

    // --- Static Fields ---
    private static java.lang.String TAG;
    private static final androidx.collection.LruCache sTypefaceCache;
    private static final androidx.core.graphics.TypefaceCompatBaseImpl sTypefaceCompatImpl;

    static {
        v0 = "TypefaceCompat";
        androidx.core.graphics.TypefaceCompat.TAG = v0; // static java.lang.String
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 28;
        if (v0 < v1) goto L_0026;
        v0 = new androidx.core.graphics.TypefaceCompatApi28Impl();
        v0 = /* new androidx.core.graphics.TypefaceCompatApi28Impl(); */ androidx.core.graphics.TypefaceCompatApi28Impl.<init>(v0);
        androidx.core.graphics.TypefaceCompat.sTypefaceCompatImpl = v0; // static androidx.core.graphics.TypefaceCompatBaseImpl
        goto L_0094;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_0042;
        v0 = new androidx.core.graphics.TypefaceCompatApi26Impl();
        v0 = /* new androidx.core.graphics.TypefaceCompatApi26Impl(); */ androidx.core.graphics.TypefaceCompatApi26Impl.<init>(v0);
        androidx.core.graphics.TypefaceCompat.sTypefaceCompatImpl = v0; // static androidx.core.graphics.TypefaceCompatBaseImpl
        goto L_0094;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_006a;
        // static: androidx.core.graphics.TypefaceCompatApi24Impl.isUsable -> boolean
        result = androidx.core.graphics.TypefaceCompatApi24Impl.isUsable();
        v0 = result;
        if (v0 == null) goto L_006a;
        v0 = new androidx.core.graphics.TypefaceCompatApi24Impl();
        v0 = /* new androidx.core.graphics.TypefaceCompatApi24Impl(); */ androidx.core.graphics.TypefaceCompatApi24Impl.<init>(v0);
        androidx.core.graphics.TypefaceCompat.sTypefaceCompatImpl = v0; // static androidx.core.graphics.TypefaceCompatBaseImpl
        goto L_0094;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0086;
        v0 = new androidx.core.graphics.TypefaceCompatApi21Impl();
        v0 = /* new androidx.core.graphics.TypefaceCompatApi21Impl(); */ androidx.core.graphics.TypefaceCompatApi21Impl.<init>(v0);
        androidx.core.graphics.TypefaceCompat.sTypefaceCompatImpl = v0; // static androidx.core.graphics.TypefaceCompatBaseImpl
        goto L_0094;
        v0 = new androidx.core.graphics.TypefaceCompatBaseImpl();
        v0 = /* new androidx.core.graphics.TypefaceCompatBaseImpl(); */ androidx.core.graphics.TypefaceCompatBaseImpl.<init>(v0);
        androidx.core.graphics.TypefaceCompat.sTypefaceCompatImpl = v0; // static androidx.core.graphics.TypefaceCompatBaseImpl
        v0 = new androidx.collection.LruCache();
        v1 = 16;
        v0 = /* new androidx.collection.LruCache(v1); */ androidx.collection.LruCache.<init>(v0, v1);
        androidx.core.graphics.TypefaceCompat.sTypefaceCache = v0; // static androidx.collection.LruCache
        return;
    }

    private void TypefaceCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.graphics.Typeface createFromFontInfo(android.content.Context p0, android.os.CancellationSignal p1, androidx.core.provider.FontsContractCompat$FontInfo[] p2, int p3) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v0 = androidx.core.graphics.TypefaceCompat.sTypefaceCompatImpl; // static androidx.core.graphics.TypefaceCompatBaseImpl
        // virtual: androidx.core.graphics.TypefaceCompatBaseImpl.createFromFontInfo -> android.graphics.Typeface
        result = androidx.core.graphics.TypefaceCompatBaseImpl.createFromFontInfo(v0, v1, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public static android.graphics.Typeface createFromResourcesFamilyXml(android.content.Context p0, androidx.core.content.res.FontResourcesParserCompat$FamilyResourceEntry p1, android.content.res.Resources p2, int p3, int p4, androidx.core.content.res.ResourcesCompat$FontCallback p5, android.os.Handler p6, boolean p7) {
        v11 = p0;
        v12 = p1;
        v13 = p2;
        v14 = p3;
        v15 = p4;
        v16 = p5;
        v17 = p6;
        v18 = p7;
        v0 = v12;
        v8 = v16;
        v9 = v17;
        v1 = (v0 instanceof androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry) ? 1 : 0;
        if (v1 == null) goto L_0090;
        v10 = v0;
        v10 = (androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry) v0;
        v1 = 1;
        v2 = 0;
        if (v18 == null) goto L_004e;
        // virtual: androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry.getFetchStrategy -> int
        result = androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry.getFetchStrategy(v10);
        v3 = result;
        if (v3 != null) goto L_0056;
        goto L_0052;
        if (v8 != null) goto L_0056;
        v5 = 1;
        goto L_0058;
        v5 = 0;
        if (v18 == null) goto L_0068;
        // virtual: androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry.getTimeout -> int
        result = androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry.getTimeout(v10);
        v1 = result;
        v6 = v1;
        goto L_006c;
        v1 = -1;
        v6 = -1;
        // virtual: androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry.getRequest -> androidx.core.provider.FontRequest
        result = androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry.getRequest(v10);
        v2 = result;
        v1 = v11;
        v3 = v16;
        v4 = v17;
        v7 = v15;
        result = androidx.core.provider.FontsContractCompat.getFontSync(v1, v2, v3, v4, v5, v6, v7); // android.graphics.Typeface
        v1 = result;
        v3 = v11;
        v4 = v13;
        v5 = v15;
        goto L_00c0;
        v1 = androidx.core.graphics.TypefaceCompat.sTypefaceCompatImpl; // static androidx.core.graphics.TypefaceCompatBaseImpl
        v2 = v0;
        v2 = (androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry) v0;
        v3 = v11;
        v4 = v13;
        v5 = v15;
        // virtual: androidx.core.graphics.TypefaceCompatBaseImpl.createFromFontFamilyFilesResourceEntry -> android.graphics.Typeface
        result = androidx.core.graphics.TypefaceCompatBaseImpl.createFromFontFamilyFilesResourceEntry(v1, v11, v2, v13, v15);
        v1 = result;
        if (v8 == null) goto L_00c0;
        if (v1 == null) goto L_00b8;
        androidx.core.content.res.ResourcesCompat$FontCallback.callbackSuccessAsync(v8, v1, v9);
        goto L_00c0;
        v2 = -3;
        androidx.core.content.res.ResourcesCompat$FontCallback.callbackFailAsync(v8, v2, v9);
        if (v1 == null) goto L_00d6;
        v2 = androidx.core.graphics.TypefaceCompat.sTypefaceCache; // static androidx.collection.LruCache
        // static: androidx.core.graphics.TypefaceCompat.createResourceUid -> java.lang.String
        result = androidx.core.graphics.TypefaceCompat.createResourceUid(v13, v14, v15);
        v6 = result;
        // virtual: androidx.collection.LruCache.put -> java.lang.Object
        result = androidx.collection.LruCache.put(v2, v6, v1);
        return v1;
    }

    public static android.graphics.Typeface createFromResourcesFontFile(android.content.Context p0, android.content.res.Resources p1, int p2, java.lang.String p3, int p4) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        v10 = p4;
        v0 = androidx.core.graphics.TypefaceCompat.sTypefaceCompatImpl; // static androidx.core.graphics.TypefaceCompatBaseImpl
        v1 = v6;
        v2 = v7;
        v3 = v8;
        v4 = v9;
        v5 = v10;
        result = androidx.core.graphics.TypefaceCompatBaseImpl.createFromResourcesFontFile(v0, v1, v2, v3, v4, v5); // android.graphics.Typeface
        v0 = result;
        if (v0 == null) goto L_0040;
        // static: androidx.core.graphics.TypefaceCompat.createResourceUid -> java.lang.String
        result = androidx.core.graphics.TypefaceCompat.createResourceUid(v7, v8, v10);
        v1 = result;
        v2 = androidx.core.graphics.TypefaceCompat.sTypefaceCache; // static androidx.collection.LruCache
        // virtual: androidx.collection.LruCache.put -> java.lang.Object
        result = androidx.collection.LruCache.put(v2, v1, v0);
        return v0;
    }

    private static java.lang.String createResourceUid(android.content.res.Resources p0, int p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        // virtual: android.content.res.Resources.getResourcePackageName -> java.lang.String
        result = android.content.res.Resources.getResourcePackageName(v2, v3);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = "-";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        return v0;
    }

    public static android.graphics.Typeface findFromCache(android.content.res.Resources p0, int p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = androidx.core.graphics.TypefaceCompat.sTypefaceCache; // static androidx.collection.LruCache
        // static: androidx.core.graphics.TypefaceCompat.createResourceUid -> java.lang.String
        result = androidx.core.graphics.TypefaceCompat.createResourceUid(v2, v3, v4);
        v1 = result;
        // virtual: androidx.collection.LruCache.get -> java.lang.Object
        result = androidx.collection.LruCache.get(v0, v1);
        v0 = result;
        v0 = (android.graphics.Typeface) v0;
        return v0;
    }

}
