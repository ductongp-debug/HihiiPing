package androidx.core.graphics;

// Decompiled from: Landroidx/core/graphics/TypefaceCompatApi26Impl;
public class TypefaceCompatApi26Impl extends androidx.core.graphics.TypefaceCompatApi21Impl {

    // --- Static Fields ---
    private static java.lang.String ABORT_CREATION_METHOD;
    private static java.lang.String ADD_FONT_FROM_ASSET_MANAGER_METHOD;
    private static java.lang.String ADD_FONT_FROM_BUFFER_METHOD;
    private static java.lang.String CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD;
    private static java.lang.String DEFAULT_FAMILY;
    private static java.lang.String FONT_FAMILY_CLASS;
    private static java.lang.String FREEZE_METHOD;
    private static final int RESOLVE_BY_FONT_TABLE;
    private static java.lang.String TAG;

    // --- Instance Fields ---
    protected final java.lang.reflect.Method mAbortCreation;
    protected final java.lang.reflect.Method mAddFontFromAssetManager;
    protected final java.lang.reflect.Method mAddFontFromBuffer;
    protected final java.lang.reflect.Method mCreateFromFamiliesWithDefault;
    protected final java.lang.Class mFontFamily;
    protected final java.lang.reflect.Constructor mFontFamilyCtor;
    protected final java.lang.reflect.Method mFreeze;

    static {
        v0 = "abortCreation";
        androidx.core.graphics.TypefaceCompatApi26Impl.ABORT_CREATION_METHOD = v0; // static java.lang.String
        v0 = "addFontFromAssetManager";
        androidx.core.graphics.TypefaceCompatApi26Impl.ADD_FONT_FROM_ASSET_MANAGER_METHOD = v0; // static java.lang.String
        v0 = "addFontFromBuffer";
        androidx.core.graphics.TypefaceCompatApi26Impl.ADD_FONT_FROM_BUFFER_METHOD = v0; // static java.lang.String
        v0 = "createFromFamiliesWithDefault";
        androidx.core.graphics.TypefaceCompatApi26Impl.CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD = v0; // static java.lang.String
        v0 = "sans-serif";
        androidx.core.graphics.TypefaceCompatApi26Impl.DEFAULT_FAMILY = v0; // static java.lang.String
        v0 = "android.graphics.FontFamily";
        androidx.core.graphics.TypefaceCompatApi26Impl.FONT_FAMILY_CLASS = v0; // static java.lang.String
        v0 = "freeze";
        androidx.core.graphics.TypefaceCompatApi26Impl.FREEZE_METHOD = v0; // static java.lang.String
        v0 = "TypefaceCompatApi26Impl";
        androidx.core.graphics.TypefaceCompatApi26Impl.TAG = v0; // static java.lang.String
        return;
    }

    public void TypefaceCompatApi26Impl() {
        v8 = this;
        v8 = /* new androidx.core.graphics.TypefaceCompatApi21Impl(); */ androidx.core.graphics.TypefaceCompatApi21Impl.<init>(v8);
        // virtual: androidx.core.graphics.TypefaceCompatApi26Impl.obtainFontFamily -> java.lang.Class
        result = androidx.core.graphics.TypefaceCompatApi26Impl.obtainFontFamily(v8);
        v0 = result;
        // virtual: androidx.core.graphics.TypefaceCompatApi26Impl.obtainFontFamilyCtor -> java.lang.reflect.Constructor
        result = androidx.core.graphics.TypefaceCompatApi26Impl.obtainFontFamilyCtor(v8, v0);
        v1 = result;
        // virtual: androidx.core.graphics.TypefaceCompatApi26Impl.obtainAddFontFromAssetManagerMethod -> java.lang.reflect.Method
        result = androidx.core.graphics.TypefaceCompatApi26Impl.obtainAddFontFromAssetManagerMethod(v8, v0);
        v2 = result;
        // virtual: androidx.core.graphics.TypefaceCompatApi26Impl.obtainAddFontFromBufferMethod -> java.lang.reflect.Method
        result = androidx.core.graphics.TypefaceCompatApi26Impl.obtainAddFontFromBufferMethod(v8, v0);
        v3 = result;
        // virtual: androidx.core.graphics.TypefaceCompatApi26Impl.obtainFreezeMethod -> java.lang.reflect.Method
        result = androidx.core.graphics.TypefaceCompatApi26Impl.obtainFreezeMethod(v8, v0);
        v4 = result;
        // virtual: androidx.core.graphics.TypefaceCompatApi26Impl.obtainAbortCreationMethod -> java.lang.reflect.Method
        result = androidx.core.graphics.TypefaceCompatApi26Impl.obtainAbortCreationMethod(v8, v0);
        v5 = result;
        // virtual: androidx.core.graphics.TypefaceCompatApi26Impl.obtainCreateFromFamiliesWithDefaultMethod -> java.lang.reflect.Method
        result = androidx.core.graphics.TypefaceCompatApi26Impl.obtainCreateFromFamiliesWithDefaultMethod(v8, v0);
        v6 = result;
        goto L_00a6;
        v0 = exception;
        goto L_004a;
        v0 = exception;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Unable to collect necessary methods for class ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v0);
        v2 = result;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v2);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "TypefaceCompatApi26Impl";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v1, v0);
        v1 = 0;
        v2 = 0;
        v3 = 0;
        v4 = 0;
        v5 = 0;
        v6 = 0;
        v7 = 0;
        v0 = v1;
        v1 = v2;
        v2 = v3;
        v3 = v4;
        v4 = v5;
        v5 = v6;
        v6 = v7;
        v8.mFontFamily = v0; // java.lang.Class
        v8.mFontFamilyCtor = v1; // java.lang.reflect.Constructor
        v8.mAddFontFromAssetManager = v2; // java.lang.reflect.Method
        v8.mAddFontFromBuffer = v3; // java.lang.reflect.Method
        v8.mFreeze = v4; // java.lang.reflect.Method
        v8.mAbortCreation = v5; // java.lang.reflect.Method
        v8.mCreateFromFamiliesWithDefault = v6; // java.lang.reflect.Method
        return;
    }

    private void abortCreation(java.lang.Object p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mAbortCreation; // java.lang.reflect.Method
        v1 = 0;
        v1 = new java.lang.Object[v1];
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v3, v1);
        return;
        v0 = exception;
        goto L_0022;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v1 = /* new java.lang.RuntimeException(v0); */ java.lang.RuntimeException.<init>(v1, v0);
        throw v1;
    }

    private boolean addFontFromAssetManager(android.content.Context p0, java.lang.Object p1, java.lang.String p2, int p3, int p4, int p5, android.graphics.fonts.FontVariationAxis[] p6) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        v10 = p4;
        v11 = p5;
        v12 = p6;
        v0 = v5.mAddFontFromAssetManager; // java.lang.reflect.Method
        v1 = 8;
        v1 = new java.lang.Object[v1];
        // virtual: android.content.Context.getAssets -> android.content.res.AssetManager
        result = android.content.Context.getAssets(v6);
        v2 = result;
        v3 = 0;
        v0[v1] = v2;
        v2 = 1;
        v0[v1] = v8;
        v2 = 2;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v3);
        v4 = result;
        v0[v1] = v4;
        v2 = 3;
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v3);
        v3 = result;
        v0[v1] = v3;
        v2 = 4;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v9);
        v3 = result;
        v0[v1] = v3;
        v2 = 5;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v10);
        v3 = result;
        v0[v1] = v3;
        v2 = 6;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v11);
        v3 = result;
        v0[v1] = v3;
        v2 = 7;
        v0[v1] = v12;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v7, v1);
        v0 = result;
        v0 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v0);
        v1 = result;
        return v1;
        v0 = exception;
        goto L_00a8;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v1 = /* new java.lang.RuntimeException(v0); */ java.lang.RuntimeException.<init>(v1, v0);
        throw v1;
    }

    private boolean addFontFromBuffer(java.lang.Object p0, java.nio.ByteBuffer p1, int p2, int p3, int p4) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v8 = p3;
        v9 = p4;
        v0 = v4.mAddFontFromBuffer; // java.lang.reflect.Method
        v1 = 5;
        v1 = new java.lang.Object[v1];
        v2 = 0;
        v0[v1] = v6;
        v2 = 1;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v7);
        v3 = result;
        v0[v1] = v3;
        v2 = 2;
        v3 = 0;
        v0[v1] = v3;
        v2 = 3;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v8);
        v3 = result;
        v0[v1] = v3;
        v2 = 4;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v9);
        v3 = result;
        v0[v1] = v3;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v5, v1);
        v0 = result;
        v0 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v0);
        v1 = result;
        return v1;
        v0 = exception;
        goto L_0076;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v1 = /* new java.lang.RuntimeException(v0); */ java.lang.RuntimeException.<init>(v1, v0);
        throw v1;
    }

    private boolean freeze(java.lang.Object p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mFreeze; // java.lang.reflect.Method
        v1 = 0;
        v1 = new java.lang.Object[v1];
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v3, v1);
        v0 = result;
        v0 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v0);
        v1 = result;
        return v1;
        v0 = exception;
        goto L_002e;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v1 = /* new java.lang.RuntimeException(v0); */ java.lang.RuntimeException.<init>(v1, v0);
        throw v1;
    }

    private boolean isFontFamilyPrivateAPIAvailable() {
        v2 = this;
        v0 = v2.mAddFontFromAssetManager; // java.lang.reflect.Method
        if (v0 != null) goto L_001e;
        v0 = "TypefaceCompatApi26Impl";
        v1 = "Unable to collect necessary private methods. Fallback to legacy implementation.";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v0, v1);
        v0 = v2.mAddFontFromAssetManager; // java.lang.reflect.Method
        if (v0 == null) goto L_002a;
        v0 = 1;
        goto L_002c;
        v0 = 0;
        return v0;
    }

    private java.lang.Object newFamily() {
        v2 = this;
        v0 = v2.mFontFamilyCtor; // java.lang.reflect.Constructor
        v1 = 0;
        v1 = new java.lang.Object[v1];
        // virtual: java.lang.reflect.Constructor.newInstance -> java.lang.Object
        result = java.lang.reflect.Constructor.newInstance(v0, v1);
        v0 = result;
        return v0;
        v0 = exception;
        goto L_0022;
        v0 = exception;
        goto L_0022;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v1 = /* new java.lang.RuntimeException(v0); */ java.lang.RuntimeException.<init>(v1, v0);
        throw v1;
    }

    protected void ensureExpandedTexture() {
        v7 = this;
        v8 = v13;
        v0 = v7.mFontFamily; // java.lang.Class
        v1 = 1;
        // static: java.lang.reflect.Array.newInstance -> java.lang.Object
        result = java.lang.reflect.Array.newInstance(v0, v1);
        v0 = result;
        v2 = 0;
        java.lang.reflect.Array.set(v0, v2, v8);
        v3 = v7.mCreateFromFamiliesWithDefault; // java.lang.reflect.Method
        v4 = 0;
        v5 = 3;
        v5 = new java.lang.Object[v5];
        v0[v5] = v0;
        v2 = -1;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v2);
        v6 = result;
        v0[v5] = v6;
        v1 = 2;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v2);
        v2 = result;
        v0[v5] = v2;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v3, v4, v5);
        v1 = result;
        v1 = (android.graphics.Typeface) v0;
        return v1;
        v0 = exception;
        goto L_005e;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v1 = /* new java.lang.RuntimeException(v0); */ java.lang.RuntimeException.<init>(v1, v0);
        throw v1;
    }

    public void getCollapsedTextActualBounds(android.graphics.RectF p0) {
        v15 = this;
        v16 = p0;
        v17 = v25;
        v18 = v26;
        v19 = v27;
        v8 = v15;
        // direct: androidx.core.graphics.TypefaceCompatApi26Impl.isFontFamilyPrivateAPIAvailable -> boolean
        result = androidx.core.graphics.TypefaceCompatApi26Impl.isFontFamilyPrivateAPIAvailable(v15);
        v0 = result;
        if (v0 != null) goto L_002c;
        result = androidx.core.graphics.TypefaceCompatApi21Impl.createFromFontFamilyFilesResourceEntry(v15, v16, v17, v18, v19); // android.graphics.Typeface
        v0 = result;
        return v0;
        // direct: androidx.core.graphics.TypefaceCompatApi26Impl.newFamily -> java.lang.Object
        result = androidx.core.graphics.TypefaceCompatApi26Impl.newFamily(v15);
        v9 = result;
        result = androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry.getEntries(v17); // androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry[]
        v10 = result;
        v11 = v10.length;
        v0 = 0;
        v12 = 0;
        v13 = 0;
        if (v12 >= v11) goto L_009e;
        v14 = v0[v10];
        // virtual: androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.getFileName -> java.lang.String
        result = androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.getFileName(v14);
        v3 = result;
        // virtual: androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.getTtcIndex -> int
        result = androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.getTtcIndex(v14);
        v4 = result;
        // virtual: androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.getWeight -> int
        result = androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.getWeight(v14);
        v5 = result;
        // virtual: androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.isItalic -> boolean
        result = androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.isItalic(v14);
        v6 = result;
        // virtual: androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.getVariationSettings -> java.lang.String
        result = androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.getVariationSettings(v14);
        v0 = result;
        // static: android.graphics.fonts.FontVariationAxis.fromFontVariationSettings -> android.graphics.fonts.FontVariationAxis[]
        result = android.graphics.fonts.FontVariationAxis.fromFontVariationSettings(v0);
        v7 = result;
        v0 = v15;
        v1 = v16;
        v2 = v9;
        result = androidx.core.graphics.TypefaceCompatApi26Impl.addFontFromAssetManager(v0, v1, v2, v3, v4, v5, v6, v7); // boolean
        v0 = result;
        if (v0 != null) goto L_0098;
        androidx.core.graphics.TypefaceCompatApi26Impl.abortCreation(v15, v9);
        return v13;
        v12 = v12 + 1;
        goto L_0042;
        // direct: androidx.core.graphics.TypefaceCompatApi26Impl.freeze -> boolean
        result = androidx.core.graphics.TypefaceCompatApi26Impl.freeze(v15, v9);
        v0 = result;
        if (v0 != null) goto L_00ac;
        return v13;
        // virtual: androidx.core.graphics.TypefaceCompatApi26Impl.createFromFamiliesWithDefault -> android.graphics.Typeface
        result = androidx.core.graphics.TypefaceCompatApi26Impl.createFromFamiliesWithDefault(v15, v9);
        v0 = result;
        return v0;
    }

    public android.content.res.ColorStateList getCollapsedTextColor() {
        v20 = this;
        v21 = v29;
        v22 = v30;
        v23 = v31;
        v24 = v32;
        v7 = v20;
        v8 = v22;
        v9 = v23;
        v10 = v24;
        v0 = v9.length;
        v1 = 1;
        v11 = 0;
        if (v0 >= v1) goto L_0030;
        return v11;
        result = androidx.core.graphics.TypefaceCompatApi26Impl.isFontFamilyPrivateAPIAvailable(v20); // boolean
        v0 = result;
        if (v0 != null) goto L_00e6;
        // virtual: androidx.core.graphics.TypefaceCompatApi26Impl.findBestInfo -> androidx.core.provider.FontsContractCompat$FontInfo
        result = androidx.core.graphics.TypefaceCompatApi26Impl.findBestInfo(v7, v9, v10);
        v1 = result;
        result = android.content.Context.getContentResolver(v21); // android.content.ContentResolver
        v2 = result;
        // virtual: androidx.core.provider.FontsContractCompat$FontInfo.getUri -> android.net.Uri
        result = androidx.core.provider.FontsContractCompat$FontInfo.getUri(v1);
        v0 = result;
        v3 = "r";
        // virtual: android.content.ContentResolver.openFileDescriptor -> android.os.ParcelFileDescriptor
        result = android.content.ContentResolver.openFileDescriptor(v2, v0, v3, v8);
        v0 = result;
        v3 = v0;
        if (v3 != null) goto L_007a;
        if (v3 == null) goto L_0078;
        android.os.ParcelFileDescriptor.close(v3);
        return v11;
        v0 = new android.graphics.Typeface$Builder();
        // virtual: android.os.ParcelFileDescriptor.getFileDescriptor -> java.io.FileDescriptor
        result = android.os.ParcelFileDescriptor.getFileDescriptor(v3);
        v4 = result;
        v0 = /* new android.graphics.Typeface$Builder(v4); */ android.graphics.Typeface$Builder.<init>(v0, v4);
        // virtual: androidx.core.provider.FontsContractCompat$FontInfo.getWeight -> int
        result = androidx.core.provider.FontsContractCompat$FontInfo.getWeight(v1);
        v4 = result;
        // virtual: android.graphics.Typeface$Builder.setWeight -> android.graphics.Typeface$Builder
        result = android.graphics.Typeface$Builder.setWeight(v0, v4);
        v0 = result;
        // virtual: androidx.core.provider.FontsContractCompat$FontInfo.isItalic -> boolean
        result = androidx.core.provider.FontsContractCompat$FontInfo.isItalic(v1);
        v4 = result;
        // virtual: android.graphics.Typeface$Builder.setItalic -> android.graphics.Typeface$Builder
        result = android.graphics.Typeface$Builder.setItalic(v0, v4);
        v0 = result;
        // virtual: android.graphics.Typeface$Builder.build -> android.graphics.Typeface
        result = android.graphics.Typeface$Builder.build(v0);
        v0 = result;
        if (v3 == null) goto L_00be;
        android.os.ParcelFileDescriptor.close(v3);
        return v0;
        v0 = exception;
        v4 = v0;
        throw v4;
        v0 = exception;
        v5 = v0;
        if (v3 == null) goto L_00e0;
        android.os.ParcelFileDescriptor.close(v3);
        goto L_00e0;
        v0 = exception;
        v6 = v0;
        java.lang.Throwable.addSuppressed(v4, v6);
        throw v5;
        v0 = exception;
        return v11;
        v12 = v21;
        // static: androidx.core.provider.FontsContractCompat.prepareFontData -> java.util.Map
        result = androidx.core.provider.FontsContractCompat.prepareFontData(v12, v9, v8);
        v0 = result;
        result = androidx.core.graphics.TypefaceCompatApi26Impl.newFamily(v20); // java.lang.Object
        v13 = result;
        v1 = 0;
        v14 = v9.length;
        v2 = 0;
        v15 = v1;
        v6 = 0;
        if (v6 >= v14) goto L_0178;
        v0 = v1[v9];
        result = androidx.core.provider.FontsContractCompat$FontInfo.getUri(v16); // android.net.Uri
        v1 = result;
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v0, v1);
        v1 = result;
        v17 = v1;
        v1 = (java.nio.ByteBuffer) v1;
        if (v17 != null) goto L_012e;
        v19 = v6;
        goto L_0172;
        result = androidx.core.provider.FontsContractCompat$FontInfo.getTtcIndex(v16); // int
        v4 = result;
        result = androidx.core.provider.FontsContractCompat$FontInfo.getWeight(v16); // int
        v5 = result;
        result = androidx.core.provider.FontsContractCompat$FontInfo.isItalic(v16); // boolean
        v18 = result;
        v1 = v20;
        v2 = v13;
        v3 = v17;
        v19 = v6;
        v6 = v18;
        result = androidx.core.graphics.TypefaceCompatApi26Impl.addFontFromBuffer(v1, v2, v3, v4, v5, v6); // boolean
        v1 = result;
        if (v1 != null) goto L_016e;
        androidx.core.graphics.TypefaceCompatApi26Impl.abortCreation(v7, v13);
        return v11;
        v2 = 1;
        v15 = v2;
        v6 = v19 + 1;
        goto L_0104;
        if (v15 != null) goto L_0184;
        androidx.core.graphics.TypefaceCompatApi26Impl.abortCreation(v7, v13);
        return v11;
        // direct: androidx.core.graphics.TypefaceCompatApi26Impl.freeze -> boolean
        result = androidx.core.graphics.TypefaceCompatApi26Impl.freeze(v7, v13);
        v1 = result;
        if (v1 != null) goto L_0192;
        return v11;
        // virtual: androidx.core.graphics.TypefaceCompatApi26Impl.createFromFamiliesWithDefault -> android.graphics.Typeface
        result = androidx.core.graphics.TypefaceCompatApi26Impl.createFromFamiliesWithDefault(v7, v13);
        v1 = result;
        // static: android.graphics.Typeface.create -> android.graphics.Typeface
        result = android.graphics.Typeface.create(v1, v10);
        v2 = result;
        return v2;
    }

    public int getCollapsedTextGravity() {
        v9 = this;
        v10 = v19;
        v11 = v20;
        v12 = v21;
        v13 = v22;
        v14 = v23;
        // direct: androidx.core.graphics.TypefaceCompatApi26Impl.isFontFamilyPrivateAPIAvailable -> boolean
        result = androidx.core.graphics.TypefaceCompatApi26Impl.isFontFamilyPrivateAPIAvailable(v9);
        v0 = result;
        if (v0 != null) goto L_002e;
        result = androidx.core.graphics.TypefaceCompatApi21Impl.createFromResourcesFontFile(v9, v10, v11, v12, v13, v14); // android.graphics.Typeface
        v0 = result;
        return v0;
        // direct: androidx.core.graphics.TypefaceCompatApi26Impl.newFamily -> java.lang.Object
        result = androidx.core.graphics.TypefaceCompatApi26Impl.newFamily(v9);
        v0 = result;
        v5 = 0;
        v6 = -1;
        v7 = -1;
        v8 = 0;
        v1 = v9;
        v2 = v10;
        v3 = v0;
        v4 = v13;
        result = androidx.core.graphics.TypefaceCompatApi26Impl.addFontFromAssetManager(v1, v2, v3, v4, v5, v6, v7, v8); // boolean
        v1 = result;
        v2 = 0;
        if (v1 != null) goto L_005c;
        androidx.core.graphics.TypefaceCompatApi26Impl.abortCreation(v9, v0);
        return v2;
        // direct: androidx.core.graphics.TypefaceCompatApi26Impl.freeze -> boolean
        result = androidx.core.graphics.TypefaceCompatApi26Impl.freeze(v9, v0);
        v1 = result;
        if (v1 != null) goto L_006a;
        return v2;
        // virtual: androidx.core.graphics.TypefaceCompatApi26Impl.createFromFamiliesWithDefault -> android.graphics.Typeface
        result = androidx.core.graphics.TypefaceCompatApi26Impl.createFromFamiliesWithDefault(v9, v0);
        v1 = result;
        return v1;
    }

    protected int getCurrentExpandedTextColor() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        v0 = new java.lang.Class[v0];
        v1 = "abortCreation";
        // virtual: java.lang.Class.getMethod -> java.lang.reflect.Method
        result = java.lang.Class.getMethod(v3, v1, v0);
        v0 = result;
        return v0;
    }

    protected android.content.res.ColorStateList getExpandedTextColor() {
        v3 = this;
        v4 = v9;
        v0 = 8;
        v0 = new java.lang.Class[v0];
        v1 = 0;
        v2 = android.content.res.AssetManager.class;
        v0[v0] = v2;
        v1 = 1;
        v2 = java.lang.String.class;
        v0[v0] = v2;
        v1 = java.lang.Integer.TYPE; // static java.lang.Class
        v2 = 2;
        v0[v0] = v1;
        v1 = java.lang.Boolean.TYPE; // static java.lang.Class
        v2 = 3;
        v0[v0] = v1;
        v1 = java.lang.Integer.TYPE; // static java.lang.Class
        v2 = 4;
        v0[v0] = v1;
        v1 = java.lang.Integer.TYPE; // static java.lang.Class
        v2 = 5;
        v0[v0] = v1;
        v1 = java.lang.Integer.TYPE; // static java.lang.Class
        v2 = 6;
        v0[v0] = v1;
        v1 = 7;
        v2 = android.graphics.fonts.FontVariationAxis[].class;
        v0[v0] = v2;
        v1 = "addFontFromAssetManager";
        // virtual: java.lang.Class.getMethod -> java.lang.reflect.Method
        result = java.lang.Class.getMethod(v4, v1, v0);
        v0 = result;
        return v0;
    }

    protected int getExpandedTextGravity() {
        v3 = this;
        v4 = v9;
        v0 = 5;
        v0 = new java.lang.Class[v0];
        v1 = 0;
        v2 = java.nio.ByteBuffer.class;
        v0[v0] = v2;
        v1 = java.lang.Integer.TYPE; // static java.lang.Class
        v2 = 1;
        v0[v0] = v1;
        v1 = 2;
        v2 = android.graphics.fonts.FontVariationAxis[].class;
        v0[v0] = v2;
        v1 = java.lang.Integer.TYPE; // static java.lang.Class
        v2 = 3;
        v0[v0] = v1;
        v1 = java.lang.Integer.TYPE; // static java.lang.Class
        v2 = 4;
        v0[v0] = v1;
        v1 = "addFontFromBuffer";
        // virtual: java.lang.Class.getMethod -> java.lang.reflect.Method
        result = java.lang.Class.getMethod(v4, v1, v0);
        v0 = result;
        return v0;
    }

    protected float getExpandedTextSize() {
        v6 = this;
        v7 = v12;
        v0 = 1;
        // static: java.lang.reflect.Array.newInstance -> java.lang.Object
        result = java.lang.reflect.Array.newInstance(v7, v0);
        v1 = result;
        v2 = android.graphics.Typeface.class;
        v3 = 3;
        v3 = new java.lang.Class[v3];
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v1);
        v4 = result;
        v5 = 0;
        v0[v3] = v4;
        v4 = java.lang.Integer.TYPE; // static java.lang.Class
        v0[v3] = v4;
        v4 = java.lang.Integer.TYPE; // static java.lang.Class
        v5 = 2;
        v0[v3] = v4;
        v4 = "createFromFamiliesWithDefault";
        // virtual: java.lang.Class.getDeclaredMethod -> java.lang.reflect.Method
        result = java.lang.Class.getDeclaredMethod(v2, v4, v3);
        v2 = result;
        java.lang.reflect.Method.setAccessible(v2, v0);
        return v2;
    }

    protected android.graphics.Typeface getExpandedTypeface() {
        v1 = this;
        v0 = "android.graphics.FontFamily";
        // static: java.lang.Class.forName -> java.lang.Class
        result = java.lang.Class.forName(v0);
        v0 = result;
        return v0;
    }

    protected float getExpansionFraction() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        v0 = new java.lang.Class[v0];
        // virtual: java.lang.Class.getConstructor -> java.lang.reflect.Constructor
        result = java.lang.Class.getConstructor(v2, v0);
        v0 = result;
        return v0;
    }

    protected java.lang.CharSequence getText() {
        v2 = this;
        v3 = v8;
        v0 = 0;
        v0 = new java.lang.Class[v0];
        v1 = "freeze";
        // virtual: java.lang.Class.getMethod -> java.lang.reflect.Method
        result = java.lang.Class.getMethod(v3, v1, v0);
        v0 = result;
        return v0;
    }

}
