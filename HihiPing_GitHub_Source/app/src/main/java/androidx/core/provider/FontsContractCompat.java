package androidx.core.provider;

// Decompiled from: Landroidx/core/provider/FontsContractCompat;
public class FontsContractCompat {

    // --- Static Fields ---
    private static final int BACKGROUND_THREAD_KEEP_ALIVE_DURATION_MS;
    public static java.lang.String PARCEL_FONT_RESULTS;
    static final int RESULT_CODE_PROVIDER_NOT_FOUND;
    static final int RESULT_CODE_WRONG_CERTIFICATES;
    private static java.lang.String TAG;
    private static final androidx.core.provider.SelfDestructiveThread sBackgroundThread;
    private static final java.util.Comparator sByteArrayComparator;
    static final java.lang.Object sLock;
    static final androidx.collection.SimpleArrayMap sPendingReplies;
    static final androidx.collection.LruCache sTypefaceCache;

    static {
        v0 = "font_results";
        androidx.core.provider.FontsContractCompat.PARCEL_FONT_RESULTS = v0; // static java.lang.String
        v0 = "FontsContractCompat";
        androidx.core.provider.FontsContractCompat.TAG = v0; // static java.lang.String
        v0 = new androidx.collection.LruCache();
        v1 = 16;
        v0 = /* new androidx.collection.LruCache(v1); */ androidx.collection.LruCache.<init>(v0, v1);
        androidx.core.provider.FontsContractCompat.sTypefaceCache = v0; // static androidx.collection.LruCache
        v0 = new androidx.core.provider.SelfDestructiveThread();
        v1 = "fonts";
        v2 = 10;
        v3 = 10000;
        v0 = /* new androidx.core.provider.SelfDestructiveThread(v1, v2, v3); */ androidx.core.provider.SelfDestructiveThread.<init>(v0, v1, v2, v3);
        androidx.core.provider.FontsContractCompat.sBackgroundThread = v0; // static androidx.core.provider.SelfDestructiveThread
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        androidx.core.provider.FontsContractCompat.sLock = v0; // static java.lang.Object
        v0 = new androidx.collection.SimpleArrayMap();
        v0 = /* new androidx.collection.SimpleArrayMap(); */ androidx.collection.SimpleArrayMap.<init>(v0);
        androidx.core.provider.FontsContractCompat.sPendingReplies = v0; // static androidx.collection.SimpleArrayMap
        v0 = new androidx.core.provider.FontsContractCompat$5();
        v0 = /* new androidx.core.provider.FontsContractCompat$5(); */ androidx.core.provider.FontsContractCompat$5.<init>(v0);
        androidx.core.provider.FontsContractCompat.sByteArrayComparator = v0; // static java.util.Comparator
        return;
    }

    private void FontsContractCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.graphics.Typeface buildTypeface(android.content.Context p0, android.os.CancellationSignal p1, androidx.core.provider.FontsContractCompat$FontInfo[] p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = 0;
        // static: androidx.core.graphics.TypefaceCompat.createFromFontInfo -> android.graphics.Typeface
        result = androidx.core.graphics.TypefaceCompat.createFromFontInfo(v1, v2, v3, v0);
        v0 = result;
        return v0;
    }

    private static java.util.List convertToByteArrayList(android.content.pm.Signature[] p0) {
        v3 = p0;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1 = 0;
        v2 = v3.length;
        if (v1 >= v2) goto L_002e;
        v2 = v0[v3];
        // virtual: android.content.pm.Signature.toByteArray -> byte[]
        result = android.content.pm.Signature.toByteArray(v2);
        v2 = result;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v2);
        v1 = v1 + 1;
        goto L_0010;
        return v0;
    }

    private static boolean equalsByteArrayList(java.util.List p0, java.util.List p1) {
        v4 = p0;
        v5 = p1;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v4);
        v0 = result;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v5);
        v1 = result;
        v2 = 0;
        if (v0 == v1) goto L_0020;
        return v2;
        v0 = 0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v4);
        v1 = result;
        if (v0 >= v1) goto L_005a;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v4, v0);
        v1 = result;
        v1 = (byte[]) v0;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v5, v0);
        v3 = result;
        v3 = (byte[]) v0;
        // static: java.util.Arrays.equals -> boolean
        result = java.util.Arrays.equals(v1, v3);
        v1 = result;
        if (v1 != null) goto L_0054;
        return v2;
        v0 = v0 + 1;
        goto L_0022;
        v0 = 1;
        return v0;
    }

    public static androidx.core.provider.FontsContractCompat$FontFamilyResult fetchFonts(android.content.Context p0, android.os.CancellationSignal p1, androidx.core.provider.FontRequest p2) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        // virtual: android.content.Context.getPackageManager -> android.content.pm.PackageManager
        result = android.content.Context.getPackageManager(v4);
        v0 = result;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v4);
        v1 = result;
        // static: androidx.core.provider.FontsContractCompat.getProvider -> android.content.pm.ProviderInfo
        result = androidx.core.provider.FontsContractCompat.getProvider(v0, v6, v1);
        v0 = result;
        if (v0 != null) goto L_003a;
        v1 = new androidx.core.provider.FontsContractCompat$FontFamilyResult();
        v2 = 1;
        v3 = 0;
        v1 = /* new androidx.core.provider.FontsContractCompat$FontFamilyResult(v2, v3); */ androidx.core.provider.FontsContractCompat$FontFamilyResult.<init>(v1, v2, v3);
        return v1;
        v1 = v0.authority; // java.lang.String
        // static: androidx.core.provider.FontsContractCompat.getFontFromProvider -> androidx.core.provider.FontsContractCompat$FontInfo[]
        result = androidx.core.provider.FontsContractCompat.getFontFromProvider(v4, v6, v1, v5);
        v1 = result;
        v2 = new androidx.core.provider.FontsContractCompat$FontFamilyResult();
        v3 = 0;
        v2 = /* new androidx.core.provider.FontsContractCompat$FontFamilyResult(v3, v1); */ androidx.core.provider.FontsContractCompat$FontFamilyResult.<init>(v2, v3, v1);
        return v2;
    }

    private static java.util.List getCertificates(androidx.core.provider.FontRequest p0, android.content.res.Resources p1) {
        v2 = p0;
        v3 = p1;
        // virtual: androidx.core.provider.FontRequest.getCertificates -> java.util.List
        result = androidx.core.provider.FontRequest.getCertificates(v2);
        v0 = result;
        if (v0 == null) goto L_001e;
        // virtual: androidx.core.provider.FontRequest.getCertificates -> java.util.List
        result = androidx.core.provider.FontRequest.getCertificates(v2);
        v0 = result;
        return v0;
        // virtual: androidx.core.provider.FontRequest.getCertificatesArrayResId -> int
        result = androidx.core.provider.FontRequest.getCertificatesArrayResId(v2);
        v0 = result;
        // static: androidx.core.content.res.FontResourcesParserCompat.readCerts -> java.util.List
        result = androidx.core.content.res.FontResourcesParserCompat.readCerts(v3, v0);
        v1 = result;
        return v1;
    }

    static androidx.core.provider.FontsContractCompat$FontInfo[] getFontFromProvider(android.content.Context p0, androidx.core.provider.FontRequest p1, java.lang.String p2, android.os.CancellationSignal p3) {
        v22 = p0;
        v23 = p1;
        v24 = p2;
        v25 = p3;
        v1 = v24;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v2 = v0;
        v0 = new android.net.Uri$Builder();
        v0 = /* new android.net.Uri$Builder(); */ android.net.Uri$Builder.<init>(v0);
        v3 = "content";
        // virtual: android.net.Uri$Builder.scheme -> android.net.Uri$Builder
        result = android.net.Uri$Builder.scheme(v0, v3);
        v0 = result;
        // virtual: android.net.Uri$Builder.authority -> android.net.Uri$Builder
        result = android.net.Uri$Builder.authority(v0, v1);
        v0 = result;
        // virtual: android.net.Uri$Builder.build -> android.net.Uri
        result = android.net.Uri$Builder.build(v0);
        v11 = result;
        v0 = new android.net.Uri$Builder();
        v0 = /* new android.net.Uri$Builder(); */ android.net.Uri$Builder.<init>(v0);
        // virtual: android.net.Uri$Builder.scheme -> android.net.Uri$Builder
        result = android.net.Uri$Builder.scheme(v0, v3);
        v0 = result;
        // virtual: android.net.Uri$Builder.authority -> android.net.Uri$Builder
        result = android.net.Uri$Builder.authority(v0, v1);
        v0 = result;
        v3 = "file";
        // virtual: android.net.Uri$Builder.appendPath -> android.net.Uri$Builder
        result = android.net.Uri$Builder.appendPath(v0, v3);
        v0 = result;
        // virtual: android.net.Uri$Builder.build -> android.net.Uri
        result = android.net.Uri$Builder.build(v0);
        v3 = result;
        v12 = 0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v4 = 16;
        v13 = 1;
        v14 = 0;
        if (v0 <= v4) goto L_00e2;
        result = android.content.Context.getContentResolver(v22); // android.content.ContentResolver
        v4 = result;
        v15 = "_id";
        v16 = "file_id";
        v17 = "font_ttc_index";
        v18 = "font_variation_settings";
        v19 = "font_weight";
        v20 = "font_italic";
        v21 = "result_code";
        // filled-new-array/range java.lang.String[](v15, v16, v17, v18, v19, v20, v21)
        v6 = result;
        v7 = "query = ?";
        v8 = new java.lang.String[v13];
        result = androidx.core.provider.FontRequest.getQuery(v23); // java.lang.String
        v0 = result;
        v0[v8] = v0;
        v9 = 0;
        v5 = v11;
        v10 = v25;
        result = android.content.ContentResolver.query(v4, v5, v6, v7, v8, v9, v10); // android.database.Cursor
        v0 = result;
        v12 = v0;
        goto L_0134;
        result = android.content.Context.getContentResolver(v22); // android.content.ContentResolver
        v4 = result;
        v15 = "_id";
        v16 = "file_id";
        v17 = "font_ttc_index";
        v18 = "font_variation_settings";
        v19 = "font_weight";
        v20 = "font_italic";
        v21 = "result_code";
        // filled-new-array/range java.lang.String[](v15, v16, v17, v18, v19, v20, v21)
        v6 = result;
        v7 = "query = ?";
        v8 = new java.lang.String[v13];
        result = androidx.core.provider.FontRequest.getQuery(v23); // java.lang.String
        v0 = result;
        v0[v8] = v0;
        v9 = 0;
        v5 = v11;
        result = android.content.ContentResolver.query(v4, v5, v6, v7, v8, v9); // android.database.Cursor
        v0 = result;
        v12 = v0;
        if (v12 == null) goto L_0262;
        // interface: android.database.Cursor.getCount -> int
        result = android.database.Cursor.getCount(v12);
        v0 = result;
        if (v0 <= 0) goto L_0262;
        v0 = "result_code";
        // interface: android.database.Cursor.getColumnIndex -> int
        result = android.database.Cursor.getColumnIndex(v12, v0);
        v0 = result;
        v4 = new java.util.ArrayList();
        v4 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v4);
        v2 = v4;
        v4 = "_id";
        // interface: android.database.Cursor.getColumnIndex -> int
        result = android.database.Cursor.getColumnIndex(v12, v4);
        v4 = result;
        v5 = "file_id";
        // interface: android.database.Cursor.getColumnIndex -> int
        result = android.database.Cursor.getColumnIndex(v12, v5);
        v5 = result;
        v6 = "font_ttc_index";
        // interface: android.database.Cursor.getColumnIndex -> int
        result = android.database.Cursor.getColumnIndex(v12, v6);
        v6 = result;
        v7 = "font_weight";
        // interface: android.database.Cursor.getColumnIndex -> int
        result = android.database.Cursor.getColumnIndex(v12, v7);
        v7 = result;
        v8 = "font_italic";
        // interface: android.database.Cursor.getColumnIndex -> int
        result = android.database.Cursor.getColumnIndex(v12, v8);
        v8 = result;
        // interface: android.database.Cursor.moveToNext -> boolean
        result = android.database.Cursor.moveToNext(v12);
        v9 = result;
        if (v9 == null) goto L_0262;
        v9 = -1;
        if (v0 == v9) goto L_01c4;
        // interface: android.database.Cursor.getInt -> int
        result = android.database.Cursor.getInt(v12, v0);
        v10 = result;
        v20 = v10;
        goto L_01c8;
        v20 = 0;
        if (v6 == v9) goto L_01da;
        // interface: android.database.Cursor.getInt -> int
        result = android.database.Cursor.getInt(v12, v6);
        v10 = result;
        v17 = v10;
        goto L_01de;
        v17 = 0;
        if (v5 != v9) goto L_0200;
        // interface: android.database.Cursor.getLong -> long
        result = android.database.Cursor.getLong(v12, v4);
        v15 = result;
        v2 = v1;
        v14 = v0;
        // static: android.content.ContentUris.withAppendedId -> android.net.Uri
        result = android.content.ContentUris.withAppendedId(v11, v14, v15);
        v16 = result;
        v14 = v16;
        goto L_0214;
        // interface: android.database.Cursor.getLong -> long
        result = android.database.Cursor.getLong(v12, v5);
        v14 = result;
        // static: android.content.ContentUris.withAppendedId -> android.net.Uri
        result = android.content.ContentUris.withAppendedId(v3, v14, v15);
        v16 = result;
        v14 = v16;
        if (v7 == v9) goto L_0226;
        // interface: android.database.Cursor.getInt -> int
        result = android.database.Cursor.getInt(v12, v7);
        v15 = result;
        v18 = v15;
        goto L_022e;
        v15 = 400;
        v18 = 400;
        if (v8 == v9) goto L_0244;
        // interface: android.database.Cursor.getInt -> int
        result = android.database.Cursor.getInt(v12, v8);
        v9 = result;
        if (v9 != v13) goto L_0244;
        v19 = 1;
        goto L_0248;
        v19 = 0;
        v9 = new androidx.core.provider.FontsContractCompat$FontInfo();
        v15 = v9;
        v16 = v14;
        androidx.core.provider.FontsContractCompat$FontInfo.<init>(v15, v16, v17, v18, v19, v20);
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v9);
        v14 = 0;
        goto L_01a4;
        if (v12 == null) goto L_026c;
        android.database.Cursor.close(v12);
        v0 = 0;
        v0 = new androidx.core.provider.FontsContractCompat$FontInfo[v0];
        // virtual: java.util.ArrayList.toArray -> java.lang.Object[]
        result = java.util.ArrayList.toArray(v2, v0);
        v0 = result;
        v0 = (androidx.core.provider.FontsContractCompat$FontInfo[]) v0;
        return v0;
        v0 = exception;
        if (v12 == null) goto L_028c;
        android.database.Cursor.close(v12);
        throw v0;
    }

    static androidx.core.provider.FontsContractCompat$TypefaceResult getFontInternal(android.content.Context p0, androidx.core.provider.FontRequest p1, int p2) {
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v0 = 0;
        // static: androidx.core.provider.FontsContractCompat.fetchFonts -> androidx.core.provider.FontsContractCompat$FontFamilyResult
        result = androidx.core.provider.FontsContractCompat.fetchFonts(v5, v0, v6);
        v1 = result;
        // virtual: androidx.core.provider.FontsContractCompat$FontFamilyResult.getStatusCode -> int
        result = androidx.core.provider.FontsContractCompat$FontFamilyResult.getStatusCode(v1);
        v2 = result;
        v3 = -3;
        if (v2 != null) goto L_004a;
        // virtual: androidx.core.provider.FontsContractCompat$FontFamilyResult.getFonts -> androidx.core.provider.FontsContractCompat$FontInfo[]
        result = androidx.core.provider.FontsContractCompat$FontFamilyResult.getFonts(v1);
        v2 = result;
        // static: androidx.core.graphics.TypefaceCompat.createFromFontInfo -> android.graphics.Typeface
        result = androidx.core.graphics.TypefaceCompat.createFromFontInfo(v5, v0, v2, v7);
        v0 = result;
        v2 = new androidx.core.provider.FontsContractCompat$TypefaceResult();
        if (v0 == null) goto L_0042;
        v3 = 0;
        v2 = /* new androidx.core.provider.FontsContractCompat$TypefaceResult(v0, v3); */ androidx.core.provider.FontsContractCompat$TypefaceResult.<init>(v2, v0, v3);
        return v2;
        // virtual: androidx.core.provider.FontsContractCompat$FontFamilyResult.getStatusCode -> int
        result = androidx.core.provider.FontsContractCompat$FontFamilyResult.getStatusCode(v1);
        v2 = result;
        v4 = 1;
        if (v2 != v4) goto L_005a;
        v3 = -2;
        v2 = v3;
        v3 = new androidx.core.provider.FontsContractCompat$TypefaceResult();
        v3 = /* new androidx.core.provider.FontsContractCompat$TypefaceResult(v0, v2); */ androidx.core.provider.FontsContractCompat$TypefaceResult.<init>(v3, v0, v2);
        return v3;
        v1 = exception;
        v2 = new androidx.core.provider.FontsContractCompat$TypefaceResult();
        v3 = -1;
        v2 = /* new androidx.core.provider.FontsContractCompat$TypefaceResult(v0, v3); */ androidx.core.provider.FontsContractCompat$TypefaceResult.<init>(v2, v0, v3);
        return v2;
    }

    public static android.graphics.Typeface getFontSync(android.content.Context p0, androidx.core.provider.FontRequest p1, androidx.core.content.res.ResourcesCompat$FontCallback p2, android.os.Handler p3, boolean p4, int p5, int p6) {
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        v12 = p4;
        v13 = p5;
        v14 = p6;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        // virtual: androidx.core.provider.FontRequest.getIdentifier -> java.lang.String
        result = androidx.core.provider.FontRequest.getIdentifier(v9);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = "-";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v14);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        v1 = androidx.core.provider.FontsContractCompat.sTypefaceCache; // static androidx.collection.LruCache
        // virtual: androidx.collection.LruCache.get -> java.lang.Object
        result = androidx.collection.LruCache.get(v1, v0);
        v1 = result;
        v1 = (android.graphics.Typeface) v0;
        if (v1 == null) goto L_006e;
        if (v10 == null) goto L_006c;
        androidx.core.content.res.ResourcesCompat$FontCallback.onFontRetrieved(v10, v1);
        return v1;
        if (v12 == null) goto L_00a8;
        v2 = -1;
        if (v13 != v2) goto L_00a8;
        // static: androidx.core.provider.FontsContractCompat.getFontInternal -> androidx.core.provider.FontsContractCompat$TypefaceResult
        result = androidx.core.provider.FontsContractCompat.getFontInternal(v8, v9, v14);
        v2 = result;
        if (v10 == null) goto L_00a2;
        v3 = v2.mResult; // int
        if (v3 != null) goto L_0098;
        v3 = v2.mTypeface; // android.graphics.Typeface
        androidx.core.content.res.ResourcesCompat$FontCallback.callbackSuccessAsync(v10, v3, v11);
        goto L_00a2;
        v3 = v2.mResult; // int
        androidx.core.content.res.ResourcesCompat$FontCallback.callbackFailAsync(v10, v3, v11);
        v3 = v2.mTypeface; // android.graphics.Typeface
        return v3;
        v2 = new androidx.core.provider.FontsContractCompat$1();
        v2 = /* new androidx.core.provider.FontsContractCompat$1(v8, v9, v14, v0); */ androidx.core.provider.FontsContractCompat$1.<init>(v2, v8, v9, v14, v0);
        v3 = 0;
        if (v12 == null) goto L_00d2;
        v4 = androidx.core.provider.FontsContractCompat.sBackgroundThread; // static androidx.core.provider.SelfDestructiveThread
        // virtual: androidx.core.provider.SelfDestructiveThread.postAndWait -> java.lang.Object
        result = androidx.core.provider.SelfDestructiveThread.postAndWait(v4, v2, v13);
        v4 = result;
        v4 = (androidx.core.provider.FontsContractCompat$TypefaceResult) v0;
        v3 = v4.mTypeface; // android.graphics.Typeface
        return v3;
        v4 = exception;
        return v3;
        if (v10 != null) goto L_00da;
        v4 = v3;
        goto L_00e4;
        v4 = new androidx.core.provider.FontsContractCompat$2();
        v4 = /* new androidx.core.provider.FontsContractCompat$2(v10, v11); */ androidx.core.provider.FontsContractCompat$2.<init>(v4, v10, v11);
        v5 = androidx.core.provider.FontsContractCompat.sLock; // static java.lang.Object
        synchronized (v5) {
        v6 = androidx.core.provider.FontsContractCompat.sPendingReplies; // static androidx.collection.SimpleArrayMap
        // virtual: androidx.collection.SimpleArrayMap.containsKey -> boolean
        result = androidx.collection.SimpleArrayMap.containsKey(v6, v0);
        v7 = result;
        if (v7 == null) goto L_0114;
        if (v4 == null) goto L_0110;
        // virtual: androidx.collection.SimpleArrayMap.get -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.get(v6, v0);
        v6 = result;
        v6 = (java.util.ArrayList) v0;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v6, v4);
        } // end synchronized v5
        return v3;
        if (v4 == null) goto L_012e;
        v7 = new java.util.ArrayList();
        v7 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v7);
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v7, v4);
        // virtual: androidx.collection.SimpleArrayMap.put -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.put(v6, v0, v7);
        } // end synchronized v5
        v5 = androidx.core.provider.FontsContractCompat.sBackgroundThread; // static androidx.core.provider.SelfDestructiveThread
        v6 = new androidx.core.provider.FontsContractCompat$3();
        v6 = /* new androidx.core.provider.FontsContractCompat$3(v0); */ androidx.core.provider.FontsContractCompat$3.<init>(v6, v0);
        androidx.core.provider.SelfDestructiveThread.postAndReply(v5, v2, v6);
        return v3;
        v3 = exception;
        } // end synchronized v5
        throw v3;
    }

    public static android.content.pm.ProviderInfo getProvider(android.content.pm.PackageManager p0, androidx.core.provider.FontRequest p1, android.content.res.Resources p2) {
        v8 = p0;
        v9 = p1;
        v10 = p2;
        // virtual: androidx.core.provider.FontRequest.getProviderAuthority -> java.lang.String
        result = androidx.core.provider.FontRequest.getProviderAuthority(v9);
        v0 = result;
        v1 = 0;
        // virtual: android.content.pm.PackageManager.resolveContentProvider -> android.content.pm.ProviderInfo
        result = android.content.pm.PackageManager.resolveContentProvider(v8, v0, v1);
        v1 = result;
        if (v1 == null) goto L_00f8;
        v2 = v1.packageName; // java.lang.String
        // virtual: androidx.core.provider.FontRequest.getProviderPackage -> java.lang.String
        result = androidx.core.provider.FontRequest.getProviderPackage(v9);
        v3 = result;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v2, v3);
        v2 = result;
        if (v2 == null) goto L_00ae;
        v2 = v1.packageName; // java.lang.String
        v3 = 64;
        // virtual: android.content.pm.PackageManager.getPackageInfo -> android.content.pm.PackageInfo
        result = android.content.pm.PackageManager.getPackageInfo(v8, v2, v3);
        v2 = result;
        v3 = v2.signatures; // android.content.pm.Signature[]
        // static: androidx.core.provider.FontsContractCompat.convertToByteArrayList -> java.util.List
        result = androidx.core.provider.FontsContractCompat.convertToByteArrayList(v3);
        v3 = result;
        v4 = androidx.core.provider.FontsContractCompat.sByteArrayComparator; // static java.util.Comparator
        java.util.Collections.sort(v3, v4);
        // static: androidx.core.provider.FontsContractCompat.getCertificates -> java.util.List
        result = androidx.core.provider.FontsContractCompat.getCertificates(v9, v10);
        v4 = result;
        v5 = 0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v4);
        v6 = result;
        if (v5 >= v6) goto L_00aa;
        v6 = new java.util.ArrayList();
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v4, v5);
        v7 = result;
        v7 = (java.util.Collection) v0;
        v6 = /* new java.util.ArrayList(v7); */ java.util.ArrayList.<init>(v6, v7);
        v7 = androidx.core.provider.FontsContractCompat.sByteArrayComparator; // static java.util.Comparator
        java.util.Collections.sort(v6, v7);
        // static: androidx.core.provider.FontsContractCompat.equalsByteArrayList -> boolean
        result = androidx.core.provider.FontsContractCompat.equalsByteArrayList(v3, v6);
        v7 = result;
        if (v7 == null) goto L_00a4;
        return v1;
        v5 = v5 + 1;
        goto L_006a;
        v5 = 0;
        return v5;
        v2 = new android.content.pm.PackageManager$NameNotFoundException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "Found content provider ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        v4 = ", but package was not ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: androidx.core.provider.FontRequest.getProviderPackage -> java.lang.String
        result = androidx.core.provider.FontRequest.getProviderPackage(v9);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v2 = /* new android.content.pm.PackageManager$NameNotFoundException(v3); */ android.content.pm.PackageManager$NameNotFoundException.<init>(v2, v3);
        throw v2;
        v2 = new android.content.pm.PackageManager$NameNotFoundException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "No package found for authority: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v2 = /* new android.content.pm.PackageManager$NameNotFoundException(v3); */ android.content.pm.PackageManager$NameNotFoundException.<init>(v2, v3);
        throw v2;
    }

    public static java.util.Map prepareFontData(android.content.Context p0, androidx.core.provider.FontsContractCompat$FontInfo[] p1, android.os.CancellationSignal p2) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v0 = new java.util.HashMap();
        v0 = /* new java.util.HashMap(); */ java.util.HashMap.<init>(v0);
        v1 = v7.length;
        v2 = 0;
        if (v2 >= v1) goto L_005a;
        v3 = v0[v7];
        // virtual: androidx.core.provider.FontsContractCompat$FontInfo.getResultCode -> int
        result = androidx.core.provider.FontsContractCompat$FontInfo.getResultCode(v3);
        v4 = result;
        if (v4 == null) goto L_0030;
        goto L_0054;
        // virtual: androidx.core.provider.FontsContractCompat$FontInfo.getUri -> android.net.Uri
        result = androidx.core.provider.FontsContractCompat$FontInfo.getUri(v3);
        v4 = result;
        // virtual: java.util.HashMap.containsKey -> boolean
        result = java.util.HashMap.containsKey(v0, v4);
        v5 = result;
        if (v5 == null) goto L_0046;
        goto L_0054;
        // static: androidx.core.graphics.TypefaceCompatUtil.mmap -> java.nio.ByteBuffer
        result = androidx.core.graphics.TypefaceCompatUtil.mmap(v6, v8, v4);
        v5 = result;
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v0, v4, v5);
        v2 = v2 + 1;
        goto L_001a;
        // static: java.util.Collections.unmodifiableMap -> java.util.Map
        result = java.util.Collections.unmodifiableMap(v0);
        v1 = result;
        return v1;
    }

    public static void requestFont(android.content.Context p0, androidx.core.provider.FontRequest p1, androidx.core.provider.FontsContractCompat$FontRequestCallback p2, android.os.Handler p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v0 = new android.os.Handler();
        v0 = /* new android.os.Handler(); */ android.os.Handler.<init>(v0);
        v1 = new androidx.core.provider.FontsContractCompat$4();
        v1 = /* new androidx.core.provider.FontsContractCompat$4(v2, v3, v0, v4); */ androidx.core.provider.FontsContractCompat$4.<init>(v1, v2, v3, v0, v4);
        // virtual: android.os.Handler.post -> boolean
        result = android.os.Handler.post(v5, v1);
        return;
    }

    public static void resetCache() {
        v0 = androidx.core.provider.FontsContractCompat.sTypefaceCache; // static androidx.collection.LruCache
        androidx.collection.LruCache.evictAll(v0);
        return;
    }

}
