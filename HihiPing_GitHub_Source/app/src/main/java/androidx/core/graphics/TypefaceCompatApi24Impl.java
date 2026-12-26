package androidx.core.graphics;

// Decompiled from: Landroidx/core/graphics/TypefaceCompatApi24Impl;
 class TypefaceCompatApi24Impl extends androidx.core.graphics.TypefaceCompatBaseImpl {

    // --- Static Fields ---
    private static java.lang.String ADD_FONT_WEIGHT_STYLE_METHOD;
    private static java.lang.String CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD;
    private static java.lang.String FONT_FAMILY_CLASS;
    private static java.lang.String TAG;
    private static final java.lang.reflect.Method sAddFontWeightStyle;
    private static final java.lang.reflect.Method sCreateFromFamiliesWithDefault;
    private static final java.lang.Class sFontFamily;
    private static final java.lang.reflect.Constructor sFontFamilyCtor;

    static {
        v0 = "addFontWeightStyle";
        androidx.core.graphics.TypefaceCompatApi24Impl.ADD_FONT_WEIGHT_STYLE_METHOD = v0; // static java.lang.String
        v0 = "createFromFamiliesWithDefault";
        androidx.core.graphics.TypefaceCompatApi24Impl.CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD = v0; // static java.lang.String
        v0 = "android.graphics.FontFamily";
        androidx.core.graphics.TypefaceCompatApi24Impl.FONT_FAMILY_CLASS = v0; // static java.lang.String
        v0 = "TypefaceCompatApi24Impl";
        androidx.core.graphics.TypefaceCompatApi24Impl.TAG = v0; // static java.lang.String
        v0 = 0;
        v1 = "android.graphics.FontFamily";
        // static: java.lang.Class.forName -> java.lang.Class
        result = java.lang.Class.forName(v1);
        v1 = result;
        v2 = 0;
        v3 = new java.lang.Class[v2];
        // virtual: java.lang.Class.getConstructor -> java.lang.reflect.Constructor
        result = java.lang.Class.getConstructor(v1, v3);
        v3 = result;
        v4 = "addFontWeightStyle";
        v5 = 5;
        v5 = new java.lang.Class[v5];
        v6 = java.nio.ByteBuffer.class;
        v0[v5] = v6;
        v6 = java.lang.Integer.TYPE; // static java.lang.Class
        v7 = 1;
        v0[v5] = v6;
        v6 = 2;
        v8 = java.util.List.class;
        v0[v5] = v8;
        v6 = 3;
        v8 = java.lang.Integer.TYPE; // static java.lang.Class
        v0[v5] = v8;
        v6 = 4;
        v8 = java.lang.Boolean.TYPE; // static java.lang.Class
        v0[v5] = v8;
        // virtual: java.lang.Class.getMethod -> java.lang.reflect.Method
        result = java.lang.Class.getMethod(v1, v4, v5);
        v4 = result;
        // static: java.lang.reflect.Array.newInstance -> java.lang.Object
        result = java.lang.reflect.Array.newInstance(v1, v7);
        v5 = result;
        v6 = android.graphics.Typeface.class;
        v8 = "createFromFamiliesWithDefault";
        v7 = new java.lang.Class[v7];
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v5);
        v9 = result;
        v0[v7] = v9;
        // virtual: java.lang.Class.getMethod -> java.lang.reflect.Method
        result = java.lang.Class.getMethod(v6, v8, v7);
        v0 = result;
        goto L_0100;
        v2 = exception;
        goto L_00dc;
        v2 = exception;
        goto L_00dc;
        v2 = exception;
        goto L_00c4;
        v2 = exception;
        v4 = v0;
        goto L_00dc;
        v2 = exception;
        goto L_00d8;
        v2 = exception;
        goto L_00d8;
        v2 = exception;
        goto L_00d6;
        v2 = exception;
        v1 = v0;
        v4 = v0;
        v3 = v0;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v2);
        v5 = result;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v5);
        v5 = result;
        v6 = "TypefaceCompatApi24Impl";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v6, v5, v2);
        v1 = 0;
        v3 = 0;
        v4 = 0;
        v0 = 0;
        androidx.core.graphics.TypefaceCompatApi24Impl.sFontFamilyCtor = v3; // static java.lang.reflect.Constructor
        androidx.core.graphics.TypefaceCompatApi24Impl.sFontFamily = v1; // static java.lang.Class
        androidx.core.graphics.TypefaceCompatApi24Impl.sAddFontWeightStyle = v4; // static java.lang.reflect.Method
        androidx.core.graphics.TypefaceCompatApi24Impl.sCreateFromFamiliesWithDefault = v0; // static java.lang.reflect.Method
        return;
    }

     void TypefaceCompatApi24Impl() {
        v0 = this;
        v0 = /* new androidx.core.graphics.TypefaceCompatBaseImpl(); */ androidx.core.graphics.TypefaceCompatBaseImpl.<init>(v0);
        return;
    }

    private static boolean addFontWeightStyle(java.lang.Object p0, java.nio.ByteBuffer p1, int p2, int p3, boolean p4) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v8 = p4;
        v0 = androidx.core.graphics.TypefaceCompatApi24Impl.sAddFontWeightStyle; // static java.lang.reflect.Method
        v1 = 5;
        v1 = new java.lang.Object[v1];
        v2 = 0;
        v0[v1] = v5;
        v2 = 1;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v6);
        v3 = result;
        v0[v1] = v3;
        v2 = 2;
        v3 = 0;
        v0[v1] = v3;
        v2 = 3;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v7);
        v3 = result;
        v0[v1] = v3;
        v2 = 4;
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v8);
        v3 = result;
        v0[v1] = v3;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v4, v1);
        v0 = result;
        v0 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v0);
        v1 = result;
        return v1;
        v0 = exception;
        goto L_0072;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v1 = /* new java.lang.RuntimeException(v0); */ java.lang.RuntimeException.<init>(v1, v0);
        throw v1;
    }

    private static android.graphics.Typeface createFromFamiliesWithDefault(java.lang.Object p0) {
        v5 = p0;
        v0 = androidx.core.graphics.TypefaceCompatApi24Impl.sFontFamily; // static java.lang.Class
        v1 = 1;
        // static: java.lang.reflect.Array.newInstance -> java.lang.Object
        result = java.lang.reflect.Array.newInstance(v0, v1);
        v0 = result;
        v2 = 0;
        java.lang.reflect.Array.set(v0, v2, v5);
        v3 = androidx.core.graphics.TypefaceCompatApi24Impl.sCreateFromFamiliesWithDefault; // static java.lang.reflect.Method
        v4 = 0;
        v1 = new java.lang.Object[v1];
        v0[v1] = v0;
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v3, v4, v1);
        v1 = result;
        v1 = (android.graphics.Typeface) v0;
        return v1;
        v0 = exception;
        goto L_003c;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v1 = /* new java.lang.RuntimeException(v0); */ java.lang.RuntimeException.<init>(v1, v0);
        throw v1;
    }

    public static boolean isUsable() {
        v0 = androidx.core.graphics.TypefaceCompatApi24Impl.sAddFontWeightStyle; // static java.lang.reflect.Method
        if (v0 != null) goto L_001a;
        v1 = "TypefaceCompatApi24Impl";
        v2 = "Unable to collect necessary private methods.Fallback to legacy implementation.";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v2);
        if (v0 == null) goto L_0022;
        v0 = 1;
        goto L_0024;
        v0 = 0;
        return v0;
    }

    private static java.lang.Object newFamily() {
        v0 = androidx.core.graphics.TypefaceCompatApi24Impl.sFontFamilyCtor; // static java.lang.reflect.Constructor
        v1 = 0;
        v1 = new java.lang.Object[v1];
        // virtual: java.lang.reflect.Constructor.newInstance -> java.lang.Object
        result = java.lang.reflect.Constructor.newInstance(v0, v1);
        v0 = result;
        return v0;
        v0 = exception;
        goto L_001e;
        v0 = exception;
        goto L_001e;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v1 = /* new java.lang.RuntimeException(v0); */ java.lang.RuntimeException.<init>(v1, v0);
        throw v1;
    }

    public void onBoundsChange(android.graphics.Rect p0) {
        v10 = this;
        v11 = p0;
        v12 = v20;
        v13 = v21;
        v14 = v22;
        // static: androidx.core.graphics.TypefaceCompatApi24Impl.newFamily -> java.lang.Object
        result = androidx.core.graphics.TypefaceCompatApi24Impl.newFamily();
        v0 = result;
        // virtual: androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry.getEntries -> androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry[]
        result = androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry.getEntries(v12);
        v1 = result;
        v2 = v1.length;
        v3 = 0;
        if (v3 >= v2) goto L_0076;
        v4 = v0[v1];
        // virtual: androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.getResourceId -> int
        result = androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.getResourceId(v4);
        v5 = result;
        // static: androidx.core.graphics.TypefaceCompatUtil.copyToDirectBuffer -> java.nio.ByteBuffer
        result = androidx.core.graphics.TypefaceCompatUtil.copyToDirectBuffer(v11, v13, v5);
        v5 = result;
        v6 = 0;
        if (v5 != null) goto L_004a;
        return v6;
        // virtual: androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.getTtcIndex -> int
        result = androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.getTtcIndex(v4);
        v7 = result;
        // virtual: androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.getWeight -> int
        result = androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.getWeight(v4);
        v8 = result;
        // virtual: androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.isItalic -> boolean
        result = androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.isItalic(v4);
        v9 = result;
        // static: androidx.core.graphics.TypefaceCompatApi24Impl.addFontWeightStyle -> boolean
        result = androidx.core.graphics.TypefaceCompatApi24Impl.addFontWeightStyle(v0, v5, v7, v8, v9);
        v7 = result;
        if (v7 != null) goto L_0070;
        return v6;
        v3 = v3 + 1;
        goto L_0028;
        // static: androidx.core.graphics.TypefaceCompatApi24Impl.createFromFamiliesWithDefault -> android.graphics.Typeface
        result = androidx.core.graphics.TypefaceCompatApi24Impl.createFromFamiliesWithDefault(v0);
        v1 = result;
        return v1;
    }

    public boolean onStateChange(int[] p0) {
        v10 = this;
        v11 = p0;
        v12 = v20;
        v13 = v21;
        v14 = v22;
        // static: androidx.core.graphics.TypefaceCompatApi24Impl.newFamily -> java.lang.Object
        result = androidx.core.graphics.TypefaceCompatApi24Impl.newFamily();
        v0 = result;
        v1 = new androidx.collection.SimpleArrayMap();
        v1 = /* new androidx.collection.SimpleArrayMap(); */ androidx.collection.SimpleArrayMap.<init>(v1);
        v2 = v13.length;
        v3 = 0;
        if (v3 >= v2) goto L_0086;
        v4 = v0[v13];
        // virtual: androidx.core.provider.FontsContractCompat$FontInfo.getUri -> android.net.Uri
        result = androidx.core.provider.FontsContractCompat$FontInfo.getUri(v4);
        v5 = result;
        // virtual: androidx.collection.SimpleArrayMap.get -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.get(v1, v5);
        v6 = result;
        v6 = (java.nio.ByteBuffer) v0;
        if (v6 != null) goto L_0058;
        // static: androidx.core.graphics.TypefaceCompatUtil.mmap -> java.nio.ByteBuffer
        result = androidx.core.graphics.TypefaceCompatUtil.mmap(v11, v12, v5);
        v6 = result;
        // virtual: androidx.collection.SimpleArrayMap.put -> java.lang.Object
        result = androidx.collection.SimpleArrayMap.put(v1, v5, v6);
        // virtual: androidx.core.provider.FontsContractCompat$FontInfo.getTtcIndex -> int
        result = androidx.core.provider.FontsContractCompat$FontInfo.getTtcIndex(v4);
        v7 = result;
        // virtual: androidx.core.provider.FontsContractCompat$FontInfo.getWeight -> int
        result = androidx.core.provider.FontsContractCompat$FontInfo.getWeight(v4);
        v8 = result;
        // virtual: androidx.core.provider.FontsContractCompat$FontInfo.isItalic -> boolean
        result = androidx.core.provider.FontsContractCompat$FontInfo.isItalic(v4);
        v9 = result;
        // static: androidx.core.graphics.TypefaceCompatApi24Impl.addFontWeightStyle -> boolean
        result = androidx.core.graphics.TypefaceCompatApi24Impl.addFontWeightStyle(v0, v6, v7, v8, v9);
        v7 = result;
        if (v7 != null) goto L_0080;
        v2 = 0;
        return v2;
        v3 = v3 + 1;
        goto L_002a;
        // static: androidx.core.graphics.TypefaceCompatApi24Impl.createFromFamiliesWithDefault -> android.graphics.Typeface
        result = androidx.core.graphics.TypefaceCompatApi24Impl.createFromFamiliesWithDefault(v0);
        v2 = result;
        // static: android.graphics.Typeface.create -> android.graphics.Typeface
        result = android.graphics.Typeface.create(v2, v14);
        v3 = result;
        return v3;
    }

}
